"""Cria todos os sons do mod por sintese (nada gravado nem baixado): grava .wav na pasta dada.
Uso: python gerar_sons.py pasta_wav     (depois: converter_sons.py, no Blender, faz os .ogg)"""
import os, sys, wave, zlib
import numpy as np

SR = 44100
pi2 = 2 * np.pi
SONS = {}


def som(f):
    SONS[f.__name__] = f
    return f


def eixo(dur):
    return np.arange(int(SR * dur)) / SR


def linha(t, *pts):                                  # curva suave por pontos (tempo 0..1, valor)
    x = t / t[-1]
    k = np.array(pts, float)
    i = np.clip(np.searchsorted(k[:, 0], x, "right") - 1, 0, len(k) - 2)
    u = np.clip((x - k[i, 0]) / (k[i + 1, 0] - k[i, 0]), 0, 1)
    u = u * u * (3 - 2 * u)
    return k[i, 1] + (k[i + 1, 1] - k[i, 1]) * u


def lento(rng, n, hz):                               # ruido lento, de -1 a 1
    m = max(4, int(n / SR * hz) + 3)
    return np.interp(np.linspace(0, m - 1, n), np.arange(m), rng.uniform(-1, 1, m))


def filtro(x, baixo=0, alto=20000, ordem=4):         # deixa passar de `baixo` a `alto` Hz
    X = np.fft.rfft(x)
    f = np.fft.rfftfreq(len(x), 1 / SR)
    g = 1 / np.sqrt(1 + (f / alto) ** (2 * ordem))
    if baixo:
        g = g / np.sqrt(1 + (baixo / np.maximum(f, .01)) ** (2 * ordem))
    return np.fft.irfft(X * g, len(x))


def eco(x, rng, dur, alto, mistura, pre=.03):        # caverna: ruido que morre aos poucos
    n = int(SR * dur)
    r = filtro(rng.normal(0, 1, n) * np.exp(-6.2 * np.arange(n) / n), 25, alto, 2)
    r = np.concatenate([np.zeros(int(SR * pre)), r])
    m = len(x) + len(r)
    N = 1 << int(np.ceil(np.log2(m)))
    y = np.fft.irfft(np.fft.rfft(x, N) * np.fft.rfft(r, N), N)[:m]
    y *= np.sqrt(np.mean(x ** 2)) / (np.sqrt(np.mean(y[:len(x)] ** 2)) + 1e-9)
    return np.concatenate([x, np.zeros(len(r))]) * (1 - mistura) + y * mistura


def voz(rng, t, f0, brilho=1.1, formantes=((90, 60, 1), (240, 120, .6), (520, 200, .25)), rouco=.3, harm=40):
    """garganta enorme: harmonicos de f0 realcados pelas cavidades do corpo, com rouquidao."""
    f0 = f0 * (1 + .012 * lento(rng, len(t), 5) + .004 * lento(rng, len(t), 40))
    fase = pi2 * np.cumsum(f0) / SR
    y = np.zeros(len(t))
    for k in range(1, harm + 1):
        f = f0 * k
        g = sum(p * np.exp(-((f - c) / l) ** 2) for c, l, p in formantes) + .05
        y += g * k ** -brilho * np.sin(k * fase + rng.uniform(0, pi2)) * (1 + .3 * lento(rng, len(t), 7))
    aspero = 1 - rouco * (.5 + .5 * np.sin(fase / 2 + 2 * lento(rng, len(t), 9)))
    return y * aspero


def norma(x, pico=.9, forca=1.0):
    x = x / (np.max(np.abs(x)) + 1e-9)
    x = np.tanh(x * forca) / np.tanh(forca)          # engrossa, para ouvir o grave em caixa pequena
    n = int(SR * .012)
    x[:n] *= np.linspace(0, 1, n)
    m = min(len(x) // 3, int(SR * .5))
    x[-m:] *= np.linspace(1, 0, m) ** 1.5
    return x / np.max(np.abs(x)) * pico


def estrondo(rng, dur, f=(70, 24), alto=900):         # pancada de massa enorme
    t = eixo(dur)
    fr = f[1] + (f[0] - f[1]) * np.exp(-t * 5)
    y = np.sin(pi2 * np.cumsum(fr) / SR) * np.exp(-t * 2.2) * 1.6
    return y + filtro(rng.normal(0, 1, len(t)), 30, alto) * 2.2 * np.exp(-t * 4)


def bolhas(rng, dur, n, f=(180, 900), quando=1.0):
    t, y = eixo(dur), 0
    y = np.zeros(len(t))
    for _ in range(n):
        i = int(rng.uniform(0, 1) ** quando * (len(t) - SR * .15))
        f0 = np.exp(rng.uniform(np.log(f[0]), np.log(f[1])))
        q = np.arange(int(SR * min(.14, 14 / f0))) / SR
        y[i:i + len(q)] += np.sin(pi2 * (f0 * q + f0 * 3.2 * q * q)) * np.exp(-q * f0 / 4.5) * np.minimum(1, q * 900) * rng.uniform(.2, 1)
    return y


def junta(*partes):                                   # (inicio em s, som, volume)
    n = max(int(a * SR) + len(x) for a, x, _ in partes)
    y = np.zeros(n)
    for a, x, v in partes:
        y[int(a * SR):int(a * SR) + len(x)] += x * v
    return y


# ------------------------------------------------------------ Leviata
def chamado(rng, dur, tom, forma):
    t = eixo(dur)
    env = linha(t, (0, 0), (.12, .7), (.4, 1), (.75, .75), (1, 0))
    y = voz(rng, t, tom * linha(t, *forma), 1.0, rouco=.35) * env
    y += .5 * voz(rng, t, tom * .5 * linha(t, *forma), .9, rouco=.6) * env ** 2     # segunda garganta, uma oitava abaixo
    y += .12 * filtro(rng.normal(0, 1, len(t)), 60, 420) * env
    return norma(eco(y / np.max(np.abs(y)), rng, 5, 700, .55), .9, 1.8)


@som
def leviatan_chamado_1(r): return chamado(r, 7, 52, ((0, .8), (.3, 1.25), (.55, 1.1), (1, .62)))


@som
def leviatan_chamado_2(r): return chamado(r, 8.5, 43, ((0, 1), (.25, .85), (.6, 1.5), (.8, 1.35), (1, .7)))


@som
def leviatan_chamado_3(r): return chamado(r, 6, 60, ((0, 1.4), (.35, 1), (1, .5)))


@som
def leviatan_canto(r):                                # a assinatura dele, so dele: tres notas que descem, um silencio, e um lamento comprido que sobe e quebra
    def nota(dur, tom, forma, fino):
        t = eixo(dur)
        env = linha(t, (0, 0), (.1, .9), (.55, 1), (1, 0))
        y = voz(r, t, tom * linha(t, *forma), .85, rouco=.3)
        y = y / np.max(np.abs(y)) * env
        f = tom * 8 * linha(t, *forma) * (1 + .012 * np.sin(pi2 * 5.2 * t))          # voz fina por cima, como baleia: se ouve ate em caixa pequena
        return y + fino * np.sin(pi2 * np.cumsum(f) / SR + .6 * np.sin(pi2 * np.cumsum(f * .5) / SR)) * env ** 2
    t = eixo(5.2)
    lamento = nota(5.2, 47, ((0, .75), (.35, 1), (.62, 1.5), (.72, 1.42), (.8, 1.0), (1, .55)), .34)
    lamento *= 1 - .35 * (.5 + .5 * np.sin(pi2 * 3.1 * t)) * linha(t, (0, 0), (.5, 1), (1, 1))
    y = junta((0, nota(1.5, 78, ((0, 1.05), (1, .97)), .3), .85), (1.55, nota(1.5, 62, ((0, 1.05), (1, .97)), .3), .9), (3.1, nota(1.9, 55, ((0, 1.05), (1, .8)), .3), 1),
              (5.6, lamento, 1.15), (5.5, estrondo(r, 1.6, (52, 26), 260), .25))
    return norma(eco(y / np.max(np.abs(y)), r, 4.5, 1500, .42), .92, 1.6)


@som
def leviatan_rugido(r):
    t = eixo(5.5)
    env = linha(t, (0, 0), (.06, .9), (.35, 1), (.7, .8), (1, 0))
    y = voz(r, t, 74 * linha(t, (0, .7), (.12, 1.35), (.5, 1.1), (1, .5)), .75, ((130, 80, 1), (380, 160, .9), (900, 350, .5), (1700, 600, .2)), .75, 60) * env
    y = y / np.max(np.abs(y)) + .35 * filtro(r.normal(0, 1, len(t)), 150, 1800, 2) * env * (1 + .6 * lento(r, len(t), 28))
    y = np.tanh(y * 1.6)
    return norma(eco(y, r, 4, 1800, .35, .08), .95, 1.7)


@som
def leviatan_emerge(r):
    t = eixo(5)
    agua = filtro(r.normal(0, 1, len(t)), 40, 2600, 2) * linha(t, (0, 0), (.13, 1), (.4, .55), (1, 0)) * (1 + .4 * lento(r, len(t), 12))
    return norma(junta((.15, estrondo(r, 3, (55, 22), 700), .8), (0, agua, .8), (.4, bolhas(r, 4, 260, (250, 1500), 1.4), .12)), .92, 1.5)


@som
def leviatan_queda(r):
    t = eixo(8)
    impacto = filtro(r.normal(0, 1, len(t)), 30, 1500, 2) * linha(t, (0, 0), (.02, 1), (.12, .75), (.4, .3), (1, 0))
    chuva = filtro(r.normal(0, 1, len(t)), 900, 7000, 2) * linha(t, (0, 0), (.1, .1), (.25, .5), (.55, .35), (1, 0)) * (1 + .5 * lento(r, len(t), 30))
    y = junta((0, estrondo(r, 4, (85, 20), 900), 1.5), (.05, impacto, 1.0), (0, chuva, .3), (1.6, estrondo(r, 3, (45, 18), 400), .8), (.8, bolhas(r, 6, 420, (110, 900), 1.6), .14))
    return norma(eco(y, r, 4, 900, .25, .12), .97, 1.9)


@som
def leviatan_cauda(r):
    t = eixo(4)
    y = filtro(r.normal(0, 1, len(t)), 60, 3500, 2) * linha(t, (0, 0), (.015, 1), (.2, .35), (1, 0))
    return norma(junta((0, estrondo(r, 2.5, (110, 32), 1400), .9), (0, y, .8), (.3, bolhas(r, 3, 160, (250, 1400), 1.5), .1)), .9, 1.5)


@som
def leviatan_aviso(r):
    t = eixo(6.5)
    estalo = filtro(r.normal(0, 1, SR), 250, 4500, 2) * np.exp(-np.arange(SR) / SR * 9)
    sobe = linha(t, (0, 0), (.12, .5), (.7, 1), (1, 0))
    ronco = voz(r, t, 48 * linha(t, (0, .7), (.75, 1.7), (1, 1.4)), .8, ((130, 80, 1), (420, 200, .8), (1000, 400, .4)), .7, 50) * sobe
    ferve = filtro(r.normal(0, 1, len(t)), 200, 3000, 2) * linha(t, (0, 0), (.3, .3), (.8, 1), (1, 0)) * (1 + .5 * lento(r, len(t), 18))
    y = junta((0, estalo, 1.0), (0, estrondo(r, 2.5, (95, 28), 1500), .8), (.5, ronco / np.max(np.abs(ronco)), .9), (.6, ferve / np.max(np.abs(ferve)), .4), (1, bolhas(r, 5.5, 380, (180, 1300), .8), .12))
    return norma(eco(y, r, 3, 1600, .25, .1), .95, 1.7)


# ------------------------------------------------------------ algo enorme a espreita, debaixo d'agua
@som
def espreita_1(r):                                    # gemido muito longe
    t = eixo(9)
    y = voz(r, t, 38 * linha(t, (0, 1), (.4, 1.3), (.7, .9), (1, .75)), 1.1, rouco=.4) * linha(t, (0, 0), (.3, 1), (.7, .8), (1, 0))
    return norma(filtro(eco(y, r, 6, 380, .8, .2), 28, 420, 2), .8, 1.8)


@som
def espreita_2(r):                                    # tres pancadas lentas, como se algo batesse no fundo
    y = junta(*[(a, estrondo(r, 3, (60, 26), 260), v) for a, v in ((0, .7), (2.1, .85), (4.4, 1.0))])
    return norma(eco(y, r, 6, 320, .6, .1), .85, 1.9)


@som
def espreita_3(r):                                    # rangido: um corpo enorme se torcendo
    t = eixo(8)
    ritmo = np.cumsum(9 + 7 * lento(r, len(t), 1.4) + 14 * linha(t, (0, 0), (.6, 1), (1, .1))) / SR
    pulso = np.exp(-((ritmo % 1) * 9))
    y = filtro(pulso * r.normal(0, 1, len(t)), 60, 520) + .9 * voz(r, t, 47 * linha(t, (0, .8), (.6, 1.5), (1, .7)), .9, ((150, 60, 1), (330, 80, .8)), .7) * .25
    return norma(eco(y * linha(t, (0, 0), (.25, .8), (.6, 1), (1, 0)), r, 5, 480, .65, .15), .8, 1.7)


@som
def espreita_4(r):                                    # algo passa perto: a agua se desloca
    t = eixo(7)
    y = filtro(r.normal(0, 1, len(t)), 22, 170, 2) * np.exp(-((t - 3.6) / 1.3) ** 2) * (1 + .4 * lento(r, len(t), 3))
    y = y / np.max(np.abs(y)) + .6 * np.sin(pi2 * np.cumsum(31 - 5 * np.tanh((t - 3.6) * 1.5)) / SR) * np.exp(-((t - 3.6) / 1.6) ** 2)
    return norma(eco(y, r, 4, 260, .4), .9, 2.2)


@som
def espreita_5(r):                                    # respiracao funda, que entra e sai
    t = eixo(9)
    e1, e2 = np.exp(-((t - 2.2) / 1.0) ** 2), np.exp(-((t - 5.8) / 1.5) ** 2)
    y = filtro(r.normal(0, 1, len(t)), 90, 520, 2) * e1 * .8 + filtro(r.normal(0, 1, len(t)), 40, 260, 2) * e2 * 1.5
    y = y / np.max(np.abs(y)) + .5 * voz(r, t, np.full(len(t), 34.0), .9, rouco=.8) * e2
    return norma(eco(y, r, 5, 380, .55, .1), .8, 1.7)


@som
def rosto_presenca(r):                                # coro muito baixo, desafinado, com uma respiracao por cima
    t = eixo(14)
    y = np.zeros(len(t))
    for i, f in enumerate((58, 61.4, 87, 116, 122.8, 174)):
        y += voz(r, t, np.full(len(t), float(f)), 1.0, ((300, 120, 1), (650, 180, .5), (1100, 250, .2)), .1, 24) * (.6 + .4 * lento(r, len(t), .5)) / (1 + i * .4)
    y = y / np.max(np.abs(y)) * linha(t, (0, 0), (.35, .8), (.75, 1), (1, 0))
    ar = filtro(r.normal(0, 1, len(t)), 250, 1600, 2) * (np.exp(-((t - 5) / 1.1) ** 2) + 1.2 * np.exp(-((t - 9.5) / 1.6) ** 2))
    return norma(eco(y + .35 * ar / np.max(np.abs(ar)), r, 5, 1200, .5, .1), .75, 1.3)


@som
def abismo_fundo(r):                                  # zumbido do abismo, emenda sozinho (loop)
    n, c = SR * 24, SR * 4
    t = np.arange(n + c) / SR
    y = filtro(r.normal(0, 1, n + c), 24, 120, 2) * (1 + .5 * lento(r, n + c, .4))
    y = y / np.max(np.abs(y)) + .16 * np.sin(pi2 * 36.7 * t + 2 * lento(r, n + c, .3)) + .1 * np.sin(pi2 * 55.1 * t + 2 * lento(r, n + c, .25)) * (1 + lento(r, n + c, .3))
    k = np.sqrt(np.linspace(0, 1, c))
    y[:c] = y[:c] * k + y[n:] * k[::-1]
    y = np.tanh(y[:n] / np.max(np.abs(y[:n])) * 1.8)
    return y / np.max(np.abs(y)) * .7


# ------------------------------------------------------------ outros bichos
def bicho(r, dur, tom, forma, fm, rouco, sopro, cauda=1.6, alto=1500, brilho=.9, forca=1.7):
    t = eixo(dur)
    env = linha(t, (0, 0), (.1, .9), (.45, 1), (.8, .6), (1, 0))
    y = voz(r, t, tom * linha(t, *forma), brilho, fm, rouco) * env
    y = y / np.max(np.abs(y)) + sopro * filtro(r.normal(0, 1, len(t)), 120, alto, 2) * env
    return norma(eco(y, r, cauda, alto, .35), .85, forca)


GR = ((110, 70, 1), (300, 140, .7), (700, 250, .3))
MD = ((260, 120, 1), (620, 220, .8), (1300, 400, .4))


@som
def tubarao_vivo(r): return bicho(r, 2.6, 46, ((0, .9), (.5, 1.15), (1, .7)), GR, .8, .25)


@som
def tubarao_ferido(r): return bicho(r, 1.1, 88, ((0, 1.5), (.3, 1.1), (1, .7)), GR, .8, .4, 1.0)


@som
def tubarao_morte(r): return norma(junta((0, bicho(r, 3.6, 70, ((0, 1.5), (.3, 1.1), (1, .4)), GR, .85, .35), 1), (.8, bolhas(r, 3.2, 150, (130, 700), 1.3), .16)), .9, 1.3)


def cliques(r, dur, taxa, f, dec=90):
    t = eixo(dur)
    y, a = np.zeros(len(t)), .03
    while a < dur - .06:
        q = np.arange(int(SR * .05)) / SR
        i = int(a * SR)
        fr = f * r.uniform(.8, 1.25)
        y[i:i + len(q)] += (np.sin(pi2 * fr * q) + .5 * np.sin(pi2 * fr * 2.7 * q)) * np.exp(-q * dec) * r.uniform(.5, 1)
        a += r.exponential(1 / taxa(a / dur)) * .5 + .5 / taxa(a / dur)
    return y


@som
def lula_vivo(r):
    c = cliques(r, 2.4, lambda p: 5 + 34 * p * p, 420, 70)
    return norma(eco(junta((0, c, 1), (1.1, bicho(r, 1.6, 60, ((0, .8), (1, 1.2)), GR, .6, .3), .5)), r, 2.5, 1300, .4), .85, 1.5)


@som
def lula_ferido(r): return norma(junta((0, bicho(r, 1.2, 150, ((0, 1), (.2, 1.7), (1, .6)), MD, .7, .5, 1.2, 2200), 1), (0, bolhas(r, 1.2, 90, (200, 1100), 1.2), .2)), .88, 1.4)


@som
def lula_morte(r): return norma(junta((0, bicho(r, 3.8, 120, ((0, 1.6), (.2, 1.2), (.6, .8), (1, .3)), MD, .8, .4, 2.5, 1800), 1), (.6, bolhas(r, 4, 260, (110, 900), 1.4), .2), (.2, cliques(r, 3, lambda p: 30 - 26 * p, 360, 60), .3)), .9, 1.3)


@som
def pescador_vivo(r):
    t = eixo(2.8)
    g = bicho(r, 2.8, 39, ((0, 1.1), (.5, .9), (1, 1.2)), GR, .95, .2)
    return norma(junta((0, g, 1), (.2, cliques(r, 2.4, lambda p: 14 + 5 * np.sin(p * 20), 190, 45), .5)), .85, 1.6)


@som
def pescador_ferido(r): return bicho(r, 1.0, 105, ((0, 1.6), (1, .6)), MD, .9, .35, 1.0, 1800)


@som
def pescador_morte(r): return norma(junta((0, bicho(r, 3.4, 82, ((0, 1.4), (.4, .9), (1, .3)), GR, .95, .3), 1), (.5, bolhas(r, 3.6, 200, (110, 600), 1.3), .2)), .9, 1.4)


def silvo(r, dur, a, b):
    t = eixo(dur)
    return filtro(r.normal(0, 1, len(t)), a, b, 2) * linha(t, (0, 0), (.15, 1), (.6, .7), (1, 0)) * (1 + .5 * lento(r, len(t), 22))


@som
def enguia_vivo(r): return norma(eco(junta((0, silvo(r, 1.8, 700, 3200), 1), (.1, bicho(r, 1.6, 95, ((0, .8), (1, 1.1)), MD, .8, .1), .5)), r, 1.6, 2200, .35), .8, 1.3)


@som
def enguia_ferido(r): return norma(junta((0, silvo(r, .9, 900, 4500), .8), (0, bicho(r, .9, 210, ((0, 1.5), (1, .7)), MD, .8, .3, .9, 2800), 1)), .85, 1.4)


@som
def enguia_morte(r): return norma(junta((0, silvo(r, 2.6, 500, 3200), .7), (0, bicho(r, 3, 180, ((0, 1.6), (.4, 1), (1, .35)), MD, .85, .3, 1.8, 2200), 1), (.8, bolhas(r, 2.6, 130, (180, 900), 1.2), .2)), .88, 1.3)


@som
def caranguejo_vivo(r): return norma(eco(cliques(r, 2.2, lambda p: 6 + 12 * abs(np.sin(p * 7)), 760, 130), r, 1.8, 2600, .35), .85, 1.6)


@som
def caranguejo_ferido(r): return norma(junta((0, cliques(r, .5, lambda p: 60, 950, 150), 1), (0, estrondo(r, .8, (190, 80), 2200), .5), (.05, bicho(r, .9, 130, ((0, 1.4), (1, .8)), MD, .9, .3, .9), .6)), .88, 1.5)


@som
def caranguejo_morte(r): return norma(eco(junta((0, bicho(r, 2, 115, ((0, 1.3), (1, .4)), MD, .95, .3), .8), (0, cliques(r, 1.6, lambda p: 32 - 20 * p, 820, 120), .7), (2.1, estrondo(r, 2.2, (75, 30), 900), 1.2), (2.3, cliques(r, 2.6, lambda p: 16 - 13 * p, 620, 110), .5)), r, 2, 1500, .25), .92, 1.4)


@som
def agua_viva_vivo(r):                                # brilho fino e estranho
    t = eixo(4)
    y = sum(np.sin(pi2 * np.cumsum(f * (1 + .01 * lento(r, len(t), 2))) / SR + r.uniform(0, 6)) * (.5 + .5 * np.sin(pi2 * r.uniform(.4, 1.6) * t + r.uniform(0, 6))) / (1 + i * .5) for i, f in enumerate((196, 294, 311, 587, 932)))
    return norma(eco(y * linha(t, (0, 0), (.4, 1), (1, 0)), r, 3.5, 2400, .6), .6, 1.1)


REALCE = {"leviatan_canto": 2.0, "espreita_1": 3, "espreita_2": 9, "espreita_4": 5, "leviatan_queda": 3, "leviatan_emerge": 1.6, "leviatan_chamado_1": 2.2, "leviatan_chamado_2": 2.2, "leviatan_chamado_3": 2.2}


def realce(x, ganho):
    X, f = np.fft.rfft(x), np.fft.rfftfreq(len(x), 1 / SR)
    y = np.fft.irfft(X * (1 + (ganho - 1) / (1 + (110 / np.maximum(f, .01)) ** 4)), len(x))
    return norma(y, float(np.max(np.abs(x))), 1.3)


def grava(pasta, nome, x):
    x = np.nan_to_num(x)
    with wave.open(os.path.join(pasta, nome + ".wav"), "wb") as w:
        w.setnchannels(1); w.setsampwidth(2); w.setframerate(SR)
        w.writeframes((np.clip(x, -1, 1) * 32767).astype("<i2").tobytes())


if __name__ == "__main__":
    os.makedirs(sys.argv[1], exist_ok=True)
    for nome, f in SONS.items():
        if len(sys.argv) > 2 and nome not in sys.argv[2:]:    # python gerar_sons.py pasta [nome...]: so esses
            continue
        x = f(np.random.default_rng(zlib.crc32(nome.encode())))
        if nome in REALCE:                           # sobe o que fica acima do grave: senao some em celular e notebook
            x = realce(x, REALCE[nome])
        grava(sys.argv[1], nome, x)
        P = np.abs(np.fft.rfft(x)) ** 2
        fr = np.fft.rfftfreq(len(x), 1 / SR)
        ac = np.cumsum(P) / P.sum()
        corta = np.mean(np.abs(x) > .985)
        print(f"{nome:20s} {len(x)/SR:5.1f}s pico {np.max(np.abs(x)):.2f} rms {np.sqrt(np.mean(x**2)):.3f} energia 10/50/90%: {fr[np.searchsorted(ac,.1)]:.0f}/{fr[np.searchsorted(ac,.5)]:.0f}/{fr[np.searchsorted(ac,.9)]:.0f} Hz  acima de 120 Hz {100*P[fr>120].sum()/P.sum():.0f}% estouro {100*corta:.1f}%")