"""python -B gerar_chamada.py pasta_wav      (depois: converter_sons.py, no Blender, faz os .ogg)
Sons do radio da base: radio_chamando (o radio chama ate alguem atender) e radio_atende (o clique de atender).
Chamada de radio de navio: o chiado abre, dois toques de quatro notas saindo do alto-falante de metal, com eco da sala, e o chiado fecha."""
import os, sys, wave
import numpy as np
R = 44100
rng = np.random.default_rng(17)


def faixa(v, lo, hi, n=8):
    f = np.fft.rfftfreq(len(v), 1 / R)
    return np.fft.irfft(np.fft.rfft(v) / np.sqrt((1 + (lo / np.maximum(f, 1)) ** n) * (1 + (f / hi) ** n)), len(v))


def ruido(n, lo, hi):
    y = faixa(rng.normal(0, 1, n), lo, hi)
    return y / y.std()


def poe(y, ini, x):
    i = int(ini * R)
    x = x[:len(y) - i]
    y[i:i + len(x)] += x


def nota(f, dur, vol=1.0):
    """tom de campainha eletronica: fundamental e harmonicos, com ataque macio e um resto que some"""
    t = np.arange(int((dur + .25) * R)) / R
    fase = 2 * np.pi * f * t + .05 * np.sin(2 * np.pi * 6 * t)
    x = np.sin(fase) + .28 * np.sin(2 * fase + .4) + .16 * np.sin(3 * fase) + .05 * np.sin(5 * fase)
    e = np.minimum(t / .008, 1) * np.where(t < dur, 1 - .25 * t / dur, .75 * np.exp(-(t - dur) / .045))
    return x * e * vol


def clique(forca=1.0):
    t = np.arange(int(.05 * R)) / R
    return forca * (ruido(len(t), 700, 5000) * np.exp(-t / .004) * .5 + np.sin(2 * np.pi * 190 * t) * np.exp(-t / .012) * .8)


def caixa(y):
    """alto-falante pequeno de metal: faixa estreita, ressonancias, um pouco de saturacao e o eco curto da sala"""
    y = faixa(y, 330, 3400)
    y = y + .5 * faixa(y, 850, 1150, 4) + .3 * faixa(y, 1900, 2400, 4)
    y = np.tanh(y * 1.3) / 1.3
    t = np.arange(int(.7 * R)) / R
    sala = rng.normal(0, 1, len(t)) * np.exp(-t / .13)
    sala = faixa(sala, 250, 2600)
    sala /= np.sqrt((sala ** 2).sum())
    n = len(y) + len(sala)
    return y + .22 * np.fft.irfft(np.fft.rfft(y, n) * np.fft.rfft(sala, n), n)[:len(y)]


def salva(pasta, nome, y, pico):
    q = int(.01 * R)
    y[:q] *= np.linspace(0, 1, q)
    y[-q * 6:] *= np.linspace(1, 0, q * 6)
    y = y / abs(y).max() * pico
    with wave.open(os.path.join(pasta, nome + ".wav"), "wb") as h:
        h.setnchannels(1); h.setsampwidth(2); h.setframerate(R)
        h.writeframes((y * 32767).astype("<i2").tobytes())
    print("SOM", nome, round(len(y) / R, 2), "s  rms", round(float(20 * np.log10(np.sqrt((y ** 2).mean()))), 1), "dB")


def chamando():
    n = int(5.2 * R)
    t = np.arange(n) / R
    y = np.zeros(n)
    abre = np.clip((t - .12) / .05, 0, 1) * np.clip((4.45 - t) / .04, 0, 1)
    ar = ruido(n, 500, 3000) * (.05 + .018 * np.sin(2 * np.pi * .6 * t) + .012 * np.sin(2 * np.pi * 1.7 * t + 1))
    ar *= 1 + 1.6 * np.exp(-np.maximum(t - .12, 0) / .09)                    # o chiado estoura quando o canal abre
    y += ar * abre
    for k in rng.uniform(.3, 4.3, 16):                                       # estalos soltos de estatica
        x = ruido(int(.012 * R), 900, 4500)
        poe(y, k, x * np.exp(-np.arange(len(x)) / (.0022 * R)) * rng.uniform(.05, .16))
    poe(y, .1, clique(.55))
    for ini in (.55, 2.35):                                                  # dois toques iguais: sobe, sobe, volta e fica
        for k, (f, dur) in enumerate(((784, .15), (988, .15), (784, .15), (1175, .42))):
            poe(y, ini + k * .19, nota(f, dur, .5))
    x = ruido(int(.16 * R), 500, 3800)
    poe(y, 4.42, x * np.exp(-np.arange(len(x)) / (.05 * R)) * .22)            # o "psshh" de quando o canal fecha
    poe(y, 4.44, clique(.5))
    return caixa(y)


def atende():
    n = int(.75 * R)
    y = np.zeros(n)
    poe(y, .01, clique(1.0))
    poe(y, .07, clique(.6))
    x = ruido(int(.5 * R), 450, 3600)
    t = np.arange(len(x)) / R
    poe(y, .08, x * np.minimum(t / .01, 1) * (.24 * np.exp(-t / .09) + .035) * np.clip((.5 - t) / .15, 0, 1))
    return caixa(y)


pasta = sys.argv[1]
os.makedirs(pasta, exist_ok=True)
salva(pasta, "radio_chamando", chamando(), .8)
salva(pasta, "radio_atende", atende(), .7)