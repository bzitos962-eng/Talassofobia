"""Rosto gigante v4: malha lisa e anatomia de gente (pedido de 2026-12-22: mais realista, mais liso, sem ficar quadrado).
Frente = -Z. Ossos: cabeca, mandibula (desce ate 18), olho_e, olho_d. O cabelo balanca pela "onda" da malha."""
import math
import numpy as np
from malha import Malha, curva, fbm, mix, noise, relevo, tubo

m = Malha("rosto_v4", ["cabeca", "mandibula", "olho_e", "olho_d"], 2048, 4096)
rng = np.random.default_rng(23)
ALT, BX, OX, OY = 116, 19.0, 12.6, 67.0
LARG = [(-4, 3), (0, 8), (5, 13), (12, 17), (24, 22), (38, 26), (54, 29.5), (70, 31), (86, 31), (98, 27.5), (108, 19.5), (114, 9), (116, .5)]
PERF = [(-4, 14), (0, 20), (8, 25), (20, 27), (36, 28.5), (52, 29), (68, 30), (84, 32), (96, 28.5), (106, 20.5), (113, 10), (116, .6)]
g = lambda x, y, cx, cy, lx, ly: np.exp(-((x - cx) / lx) ** 2 - ((y - cy) / ly) ** 2)
sv = lambda t: np.clip(t, 0, 1) ** 2 * (3 - 2 * np.clip(t, 0, 1))


def linha(x):                                                # entre os labios: canto da boca puxado para cima
    return 33 + 8.5 * np.minimum(1.25, np.abs(x) / BX) ** 2.2


vao = lambda x: 2.9 * np.clip(1 - (np.abs(x) / BX) ** 2.4, 0, 1)


def orbita(x, y):
    a = np.abs(x)
    dy = y - OY + (a - OX) * .22 - np.where(x > 0, .9, 0)
    return np.hypot((a - OX) / 8.6, dy / np.where(dy > 0, 7.4, 8.2))


def alto(x, y):
    a, L = np.abs(x), curva(LARG, y)
    u = np.clip(a / np.maximum(L, .1), 0, 1)
    h = curva(PERF, y) * (1 - u ** 2.5) ** .52
    h += (fbm(x * .06 + 5, y * .06, 2) - .5) * 2.6
    h += 5.2 * g(a, y, 0, 53, 3.3, 4.6) + 4.4 * g(a, y, 0, 62, 2.5, 10) + 2.8 * g(a, y, 4.6, 50.3, 2.1, 2.5)     # nariz fino
    h -= 2.6 * g(a, y, 2.5, 47.7, 1.2, 1)
    h += 5 * g(a, y + a * .12, 11, 79.5, 10, 3.6) - 2 * g(a, y, 0, 78, 2, 6)                                  # sobrancelha
    o = orbita(x, y)
    h -= 11.5 * np.exp(-(o / .93) ** 4)
    h += 1.5 * np.exp(-((o - 1.16) / .16) ** 2)                                                               # palpebra inchada
    h -= 1.3 * np.exp(-((o - 1.5) / .13) ** 2) * (y < OY)
    h += 5.4 * g(a, y, 21.5, 56, 6, 4.6) - 8.5 * g(a, y, 20.5, 38, 6, 9.5) - 4 * g(a, y, 28, 85, 5, 10)
    dl = linha(x)
    b = np.clip(1 - (a / (BX + 1.5)) ** 4, 0, 1)
    h += 2.1 * np.exp(-((y - dl - vao(x) - 1.7) / 1.7) ** 2) * b + 2.5 * np.exp(-((y - dl + vao(x) + 1.9) / 1.9) ** 2) * b     # labios
    h -= 1.8 * g(x, y, 0, 24.5, 9, 2) + .9 * np.exp(-((a - .1) / 1.1) ** 2) * ((y > 40) & (y < 47))
    k = np.clip((50 - y) / 17, 0, 1)                                                                           # sulco do nariz a boca
    h -= 1.7 * np.exp(-((a - 6.5 - 14 * k ** .8) / 1.4) ** 2) * ((y < 51) & (y > 30))
    h += 5.5 * g(a, y, 3, 8, 7, 6)
    return np.maximum(h, 0)


# ------------------------------------------------------------ pele
def cor(x, y, z, u, v):
    a = np.abs(x)
    n, f = fbm(x * .1, y * .1, z * .1), noise(x * 1.6, y * 1.6, z * 1.6)
    c = mix((168, 180, 172), (232, 236, 224), .25 + n * .8)
    c = mix(c, (112, 128, 120), (n - .55) * 2.2)
    c = mix(c, (150, 150, 168), (noise(x * .05 + 9, y * .05, z * .05) - .5) * 1.2)                             # manchas de afogado
    h0 = alto(x, y)
    volta = sum(alto(x + i, y + j) for i, j in ((5, 0), (-5, 0), (0, 5), (0, -5))) / 4
    c = c * np.clip(1 + (h0 - volta) * .1, .3, 1.15)[..., None]
    veia = np.abs(noise(x * .13, y * .1 + 3, z * .13 + 2) - .5)
    c = mix(c, (74, 84, 112), np.clip(1 - veia / .022, 0, 1) * .5)
    o = orbita(x, y)
    an = np.arctan2(y - OY, a - OX)
    r2 = np.abs(noise(np.cos(an) * 3.6 + 7, np.sin(an) * 3.6 + np.where(x > 0, 5, 0), o * .9) - .5)
    c = mix(c, (26, 14, 30), np.where(o < 2.7, np.clip(1 - r2 / (.05 * np.clip(2.7 - o, 0, 1.6)+1e-4), 0, 1), 0) * .8)     # veias pretas dos olhos
    c = mix(c, (10, 7, 11), np.exp(-np.maximum(0, o - .92) * 2.6) * .97)
    c = mix(c, (112, 34, 36), np.exp(-((o - .97) / .06) ** 2) * .55)                                            # beirada vermelha
    c = mix(c, (4, 3, 5), np.clip(1.5 - np.hypot((a - 2.7) / 1.25, (y - 47.9) / 1.05), 0, 1))
    t = OY - y                                                                                                 # preto que escorre dos olhos
    for k, (px, comp, gr) in enumerate(((7.5, 24, .8), (11.5, 47, 1.5), (14.8, 33, 1), (18, 20, .7))):
        q = px + 1.1 * np.sin(y * .16 + k * 2 + np.where(x > 0, 1.7, 0))
        larg = gr * np.clip(1.3 - .8 * t / comp, .1, 2)
        c = mix(c, (9, 6, 11), np.where((t > 4) & (t < comp), np.clip(1.5 - np.abs(a - q) / larg, 0, 1), 0) * .85)
    for yr in (86.5, 91, 95.5, 100):                                                                           # rugas da testa
        d = np.abs(y - yr - 1.8 * np.sin(a * .24 + yr) + a * .1)
        c = mix(c, (66, 70, 72), np.clip(1 - d / .55, 0, 1) * np.clip((23 - a) / 6, 0, 1) * .75)
    c = mix(c, (52, 50, 56), np.clip(1 - np.abs(a - 2.6 - (y - 76) * .1) / .55, 0, 1) * ((y > 74) & (y < 85)) * .8)
    dl = np.abs(np.abs(y - linha(x)) - vao(x))
    dentro = a < BX + 2
    c = mix(c, (84, 34, 42), np.where(dentro, np.exp(-(dl / 2.3) ** 2), 0) * .85)                               # labios roxos e rachados
    rug = np.abs((x * .62 + .8 * noise(x * .3, y * .2, 5)) % 1 - .5)
    c = mix(c, (38, 20, 26), np.where(dentro & (dl < 8), np.clip(1 - rug / .1, 0, 1) * np.clip(1 - dl / 8, 0, 1), 0) * .75)
    rs = np.abs(noise(x * .2 + 40, y * .12, z * .2) - .5)                                                       # pele descolando
    c = mix(c, (92, 40, 42), np.where((n > .56), np.clip(1 - rs / .016, 0, 1), 0) * .8)
    c = mix(c, (14, 15, 18), np.clip((z + 2) / 9, 0, 1))                                                        # couro cabeludo: some no cabelo
    c = mix(c, (12, 13, 16), np.clip((y - 101 + a * .55 + 5 * (noise(x * .7, 1, 1) - .5)) / 5, 0, 1))
    poros = noise(x * 3.1, y * 3.1, z * 3.1)
    return relevo(c, f * .9 + poros * .9 - np.clip(1 - veia / .022, 0, 1) * .5 - np.clip(1 - rug / .1, 0, 1) * np.where(dentro & (dl < 6), 1, 0), .16)


NT = 129
th = np.linspace(-np.pi, np.pi, NT)
xm = curva(LARG, 38.0) * np.sin(th)
xm = np.where(np.abs(th) > np.pi / 2, np.sign(th) * 30, xm)
YM, W0 = linha(xm), vao(xm)


def ponto(y, TH):
    x = curva(LARG, y) * np.sin(TH)
    frente = np.abs(TH) <= np.pi / 2
    tras = curva([(-4, 2), (6, 8), (30, 22), (60, 34), (90, 34), (108, 21), (116, .6)], y) * np.maximum(0, -np.cos(TH)) ** .8
    return np.stack([x, y, np.where(frente, -alto(x, y), tras)], -1)


canto = sv(np.abs(xm) / BX)
fora = np.clip((np.abs(xm) - BX) / 10, 0, 1)
base_w = .5 * canto * (1 - .6 * fora)                        # peso da mandibula em cima, na linha da boca
for cima in (True, False):
    n = 96 if cima else 40
    v = np.linspace(0, 1, n) ** (1.15 if cima else 1)
    V, TH = np.meshgrid(v, th, indexing="ij")
    if cima:
        Y = (YM + W0) + V * (ALT - YM - W0)
        w = base_w * (1 - sv((Y - YM) / 20))
    else:
        Y = (YM - W0) + V * (-4 - YM + W0)
        w0 = np.where(np.abs(xm) < BX, 1 - .5 * canto, base_w)
        w = w0 + (1 - w0) * sv((YM - Y) / 16) * np.clip(1.2 - np.abs(TH) / 2.2, 0, 1)
    P = ponto(Y, TH)
    b = np.where(np.abs(xm) < BX + 1, 1, 0)                   # labio virado para dentro
    dentro = P[0] + np.stack([0 * xm, (-.5 if cima else .5) * b, 5.5 * b], -1)
    P, w = np.concatenate([dentro[None], P]), np.concatenate([w[:1], w])
    o = 0 * w
    m.grade(P, cor, (2048, 1536) if cima else (2048, 768), (o, o + 1, w), vira=cima)

# ------------------------------------------------------------ dentro da boca
X, V = np.meshgrid(np.linspace(-1, 1, 21), np.linspace(0, 1, 12))
x = X * (BX - .5)
z = -13 + 7 * np.sin(np.pi * V) - 6 * (np.abs(X) ** 3)
m.grade(np.stack([x, linha(x) + 5 - 10 * V, z], -1), lambda x, y, z, u, v: mix((36, 8, 12), (3, 2, 3), 1.6 * np.sin(np.pi * v) * (1 - .4 * np.abs(u * 2 - 1)) + noise(u * 20, v * 8, 1) * .3), (256, 128), (0 * V, 0 * V + 1, V))
for s in (1, -1):                                            # tendoes que esticam quando a boca abre
    for k in range(5):
        x0 = s * (BX - 1.5 - 1.7 * k)
        P = tubo([(x0 + s * .3 * math.sin(t * 3), linha(x0) + 3.2 - 6.4 * t, -15 + k * .8) for t in np.linspace(0, 1, 6)], [.8, .5, .4, .35, .5, .8], 5, (0, 0, 1))
        w = np.broadcast_to(np.linspace(0, 1, 6)[:, None], P.shape[:2])
        m.grade(P, lambda x, y, z, u, v: mix((120, 40, 42), (54, 12, 18), noise(u * 6, v * 9, 1)), (32, 64), (0 * w, 0 * w + 1, w), chave="tendao")


def c_dente(x, y, z, u, v):
    c = mix((222, 214, 184), (92, 62, 44), np.clip(1 - v * 2, 0, 1) * .9 + (noise(u * 8, v * 4, 2) - .45) * .7)
    return relevo(mix(c, (40, 24, 20), np.clip(np.abs(noise(u * 6, v * 9, 7) - .5) < .02, 0, 1) * .6), noise(u * 14, v * 3, 4) * 2, .2)


def dente(x, sobe, comp, larg, recuo=0.0):
    y0 = float(linha(x) + (-vao(x) - 1.6 if sobe else vao(x) + 1.6))
    z0 = -float(alto(np.array(x), np.array(y0 + (-1.5 if sobe else 1.5)))) + 2.6 + recuo
    t = np.linspace(0, 1, 7)
    torto = rng.uniform(-.12, .12)
    pts = np.stack([x + torto * comp * t, y0 + (comp if sobe else -comp) * t, z0 + .7 * np.sin(t * 2.4)], 1)
    P = tubo(pts, np.stack([larg * .75 * (1 - t ** 2.4) ** .7 + .06, larg * (1 - t ** 2.2) ** .8 + .06], 1), 8, (0, 0, 1))
    o = np.full(P.shape[:2], 1.0 if sobe else 0.0)
    m.grade(P, c_dente, (64, 128), (o, o, 0 * o), chave="dente")


for sobe in (False, True):
    x = -BX + 1.6
    while x < BX - 1.4:
        k = 1 - abs(x) / BX
        if rng.random() > .07:
            dente(x, sobe, (2.6 + 5.2 * k ** .6) * rng.uniform(.7, 1.25), rng.uniform(.62, .95))
        if rng.random() > .3:
            dente(x + .8, sobe, (2 + 3.4 * k) * rng.uniform(.7, 1.2), .55, 2.4)
        x += rng.uniform(1.5, 2.1)


# ------------------------------------------------------------ olhos: pequenos, claros, abertos demais
def c_olho(x, y, z, u, v):
    a = u * 2 * np.pi
    px, py = np.cos(a) * v, np.sin(a) * v
    c = mix((250, 250, 240), (196, 186, 166), (v - .3) * 1.4)
    ve = np.abs(noise(np.cos(a) * 5, np.sin(a) * 5, v * 2.2) - .5)
    c = mix(c, (172, 30, 28), np.clip(1 - ve / .035, 0, 1) * np.clip((v - .3) * 2.4, 0, .85))
    c = mix(c, mix((176, 196, 200), (92, 118, 128), noise(a * 9, v * 4, 2)), np.clip((.27 - v) * 24, 0, 1))
    c = mix(c, (40, 50, 58), np.clip(1 - np.abs(v - .265) / .025, 0, 1) * .8)
    c = mix(c, (0, 0, 0), np.clip((.105 - v) * 50, 0, 1))
    return mix(c, (255, 255, 255), np.clip(1.6 - np.hypot(px + .13, py - .15) / .045, 0, 1))


for i, s in enumerate((1, -1)):
    cx, cy = s * OX, OY + (.9 if s > 0 else 0)
    r = 6.1 if s > 0 else 5.5
    cz = -float(alto(np.array(cx), np.array(cy))) + r * .5
    K, A = np.meshgrid(np.linspace(.001, 2, 20), np.linspace(0, 2 * np.pi, 33), indexing="ij")
    o = 0 * K + 2 + i
    m.grade(np.stack([cx + r * np.sin(K) * np.cos(A), cy + r * np.sin(K) * np.sin(A), cz - r * np.cos(K)], -1), c_olho, (512, 256), (o, o, 0 * K), chave="olho", vira=True)
    print(f"olho {'e' if s > 0 else 'd'}: centro", cx, cy, round(cz, 2))


# ------------------------------------------------------------ pescoco com tendoes, que some no escuro
def c_pes(x, y, z, u, v):
    c = mix((150, 162, 156), (92, 104, 102), fbm(x * .15, y * .1, z * .15) * 1.3)
    return relevo(mix(c, (3, 5, 8), .15 + v * 1.15), np.cos(u * 2 * np.pi * 9) * 2 + noise(x, y, z), .25)


Y, G = np.meshgrid(np.linspace(12, -86, 30), np.linspace(0, 2 * np.pi, 41), indexing="ij")
r = 12.5 + 2.5 * np.cos((Y + 20) * .05) + 1.3 * np.maximum(0, np.cos(G * 9)) + 2.6 * np.exp(-((np.abs(np.angle(np.exp(1j * G))) - .5) / .13) ** 2)
P = np.stack([r * np.sin(G) + 3 * np.sin(Y * .045), Y, -2 - r * .85 * np.cos(G)], -1)
m.grade(P, c_pes, (512, 512), (0 * Y, 0 * Y, 0 * Y))


# ------------------------------------------------------------ cabelo molhado: fios soltos que flutuam
def c_fio(x, y, z, u, v):
    n = noise(u * 5, v * 14, 3)
    c = mix((7, 8, 11), (38, 44, 50), n)
    c = mix(c, (118, 136, 144), np.clip((noise(u * 7, v * 5, 9) - .66) * 5, 0, 1) * .7)
    return mix(c, (4, 5, 7), v * .5)


NF = 230
for i in range(NF):
    solto = i % 5 == 0
    a = rng.uniform(.62, np.pi) * (1 if i % 2 else -1)       # 0 = testa; so dos lados e atras
    y0 = rng.uniform(74, 108) if abs(a) < 1.5 else rng.uniform(56, 112)
    if abs(a) < 1.15:
        y0 = rng.uniform(100, 112)
    p0 = ponto(np.array(y0), np.array(a))
    out = np.array([p0[0], 0, p0[2] * 1.0])
    out /= max(1e-6, np.linalg.norm(out))
    comp = rng.uniform(80, 175)
    t = np.linspace(0, 1, 26)
    abre = rng.uniform(34, 84) if solto else rng.uniform(3, 24)
    f0 = rng.uniform(0, 6.28)
    d = 1.4 + 5 * np.sin(np.minimum(t * 4, 1) * np.pi / 2)
    desce = comp * (t if not solto else t * (1 - .35 * t))
    pts = p0 + np.outer(d + abre * t ** 1.7, out) + np.outer(3.6 * t * np.sin(t * 6 + f0), (out[2], 0, -out[0]))
    pts[:, 1] = y0 + (2.5 * np.sin(np.minimum(t * 8, 1) * np.pi) * (y0 > 95)) - desce
    lx = curva(LARG, np.clip(pts[:, 1], -4, 116))            # nao atravessa a cabeca
    dentro = np.abs(pts[:, 0]) < lx + 1
    if abs(a) < 1.6:
        pts[:, 0] = np.where(dentro, np.sign(p0[0]) * (lx + 1.2 + rng.uniform(0, 3)), pts[:, 0])
    P = tubo(pts, np.stack([rng.uniform(.9, 1.9) * (1 - t) ** .45 + .12, rng.uniform(.5, .9) * (1 - t) ** .45 + .1], 1), 4, (1, 0, .3))
    S = np.broadcast_to(t[:, None], P.shape[:2])
    m.grade(P, c_fio, (32, 512), (0 * S, 0 * S, 0 * S), onda=((11 if solto else 6) * S ** 1.5, S * comp * .03 + f0 * .4 + a), chave=f"fio{i % 6}")
for x0, x1, comp in ((4, 7.5, 74), (-6, -20, 60), (9, 21, 66), (-3, -4.5, 52)):       # mechas finas coladas na testa e no rosto
    for k in range(4):
        t = np.linspace(0, 1, 34)
        x = x0 + (x1 - x0) * t ** 1.2 + k * .5 * (1 - t) + .8 * np.sin(t * 7 + k)
        y = 111 - comp * rng.uniform(.8, 1) * t
        z = -alto(x, y) - .9 - 9 * np.exp(-(orbita(x, y) / 1) ** 4)
        P = tubo(np.stack([x, y, z], 1), .55 * (1 - t) ** .4 + .08, 4, (1, 0, 0))
        S = np.broadcast_to(t[:, None], P.shape[:2])
        m.grade(P, c_fio, (32, 512), (0 * S, 0 * S, 0 * S), chave=f"fio{k}")
m.salvar()