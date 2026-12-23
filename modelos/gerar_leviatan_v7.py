"""Leviatan v7: malha lisa e detalhada, para 2000 blocos (pedido de 2026-12-22: mais detalhado, sem ficar quadrado, sem tantas curvas).
Usa o mesmo esqueleto e as mesmas medidas de coluna da v6 (um osso a cada 30 pontos). Gera leviatan_v7.malha/.png/.obj."""
import math
import numpy as np
from malha import Malha, curva, fbm, mix, noise, relevo, tubo

CY, LIP, N = 48, 47, 14
LEN = 422
rng = np.random.default_rng(23)
OSSOS = ["leviatan", "cabeca", "mandibula"] + [f"corpo{i+1}" for i in range(N)] + ["cauda"] + [f"nadadeira_{p}_{l}{i+1}" for p in ("frente", "tras") for l in ("esq", "dir") for i in range(4)]
m = Malha("leviatan_v7", OSSOS, alt=4608)
O = m.osso
suave = lambda t: np.clip(t, 0, 1) ** 2 * (3 - 2 * np.clip(t, 0, 1))
gauss = lambda v, c, s: np.exp(-((v - c) / s) ** 2)

# ------------------------------------------------------------ cores
BACK, FLANK, BELLY = (15, 23, 30), (50, 67, 74), (164, 164, 150)
FLESH, DARK, GLOW = (124, 44, 46), (34, 8, 12), (150, 240, 228)
SCARS = [(rng.choice((-1, 1)), rng.uniform(-6, 13), z, rng.uniform(-9, 11), z + rng.uniform(12, 38)) for z in rng.uniform(-60, 400, 46)]
MARCAS = [(rng.choice((-1, 1)), rng.uniform(-9, 11), rng.uniform(-50, 260), rng.uniform(1, 2.8)) for _ in range(30)]


def pele(x, y, z, b, cy=CY):
    """cor da pele e mapa de altura das rugas."""
    dy = y - cy
    r = dy / np.maximum(b, 1) + (fbm(x * .08, y * .08, z * .05) - .5) * .9
    c = np.where((r > -.05)[..., None], mix(FLANK, BACK, (r + .05) / .65), mix(FLANK, BELLY, (-.05 - r) / .5))
    q = fbm(x * .13 + 9, y * .13, z * .13)
    c = mix(c, (7, 11, 15), (q - .5) * 1.8)
    c = mix(c, (112, 128, 128), (.37 - q) * 1.6)
    tom = noise(x * .035 + 2, y * .035, z * .03)
    c = mix(c, (70, 62, 44), (tom - .5) * .7)
    c = mix(c, (22, 58, 72), (.5 - tom) * .7)
    lado = np.where(x > 0, 1, -1)
    cic = np.zeros_like(x)
    for sd, y0, z0, y1, z1 in SCARS:                          # cortes compridos, fundos e claros
        ky, kz = y1 - y0, z1 - z0
        t = np.clip(((dy - y0) * ky + (z - z0) * kz) / (ky * ky + kz * kz), 0, 1)
        d = np.hypot(dy - y0 - t * ky, z - z0 - t * kz)
        w = .75 * np.sin(np.pi * np.clip(t, .03, .97)) + .12
        cic = np.maximum(cic, np.where((lado == sd) & (np.abs(x) > 3), np.clip(1 - d / w, 0, 1), 0))
    c = mix(c, (176, 172, 158), cic * .75)
    for sd, y0, z0, rad in MARCAS:                            # marcas de ventosa
        d = np.abs(np.hypot(dy - y0, z - z0) - rad)
        k = np.where((lado == sd) & (np.abs(x) > 3), np.clip(1 - d / .4, 0, 1), 0)
        c = mix(c, (158, 160, 150), k * .55)
    # rugas: linhas finas ao redor do corpo, couro miudo e placas
    rug = np.abs(noise(x * .1 + 5, y * .35, z * .22) - .5)
    couro = noise(x * 1.7, y * 1.7, z * 1.7)
    placa = np.abs(noise(x * .42 + 31, y * .42, z * .3) - .5)
    h = -np.clip(1 - rug / .045, 0, 1) * 1.3 + couro * .7 + fbm(x * .5, y * .5, z * .5) * 1.6 - np.clip(1 - placa / .03, 0, 1) * .8 - cic * 1.6
    c = mix(c, (4, 7, 10), np.clip(1 - rug / .045, 0, 1) * .5)
    c = mix(c, (4, 7, 10), np.clip(1 - placa / .03, 0, 1) * .4)
    c = mix(c, (6, 10, 14), (couro - .55) * .7)
    crac = np.where((z < 90) & (dy < 6), noise(x * .06 + 3, y * .06, z * .06), 0)      # cracas na frente do corpo
    pt = noise(x * .85, y * .85, z * .85)
    k = (crac > .64) & (pt > .6)
    c = np.where(k[..., None], mix((206, 198, 176), (96, 90, 78), (pt - .6) * 2.6), c)
    return c, h + np.where(k, pt * 3, 0)


# ------------------------------------------------------------ corpo
PW = [(0, 20), (.06, 23), (.16, 27.5), (.3, 28), (.5, 21.5), (.7, 13.5), (.88, 7), (1, 3.6)]
PH = [(0, 18.5), (.06, 20.5), (.16, 23.5), (.3, 24), (.5, 20), (.7, 14), (.88, 8.6), (1, 5.6)]
zs = np.linspace(-9, LEN, 173)
g = np.linspace(0, 2 * np.pi, 49)
ZZ, G = np.meshgrid(zs, g, indexing="ij")
Tz = np.clip(ZZ / LEN, 0, 1)
a, b = curva(PW, Tz), curva(PH, Tz)
sx, sy = np.sin(G), np.cos(G)
r = 1 + .035 * (fbm(sx * 2 + 7, sy * 2, ZZ * .045) - .5) * 2                                # musculos
r += .02 * np.sin(ZZ * .36 + np.abs(sx) * 2) * gauss(sy, .1, .5) * (1 - Tz)                 # costelas
quilha = gauss(np.angle(np.exp(1j * G)), 0, .16) * (1.2 + 1.1 * (1 - ((ZZ / 7.5) % 1)) ** 1.5) * np.clip(1.15 - Tz, .2, 1)  # escamas da coluna
dobra = np.where(sy < -.35, np.cos(G * 22) * .32 * np.clip((150 - ZZ) / 50, 0, 1) * np.clip((-sy - .35) * 3, 0, 1), 0)
linha = gauss(sy, .16, .07) * .7 * np.clip(1 - Tz, .2, 1)                                   # linha lateral saltada
gx, gy = np.sign(sx) * np.abs(sx) ** .94 * a, np.sign(sy) * np.abs(sy) ** .94 * b
esc = r + (quilha + dobra + linha) / np.hypot(gx, gy)
P = np.stack([gx * esc, CY + gy * esc, ZZ], -1)
k = np.clip(ZZ / 30, 0, N - .001)                                                          # osso: junta suave nas divisas
i0 = np.floor(k)
f = k - i0
o0 = np.where(f < .5, np.maximum(i0 - 1, -1), i0)
w = np.where(f < .5, .5 + f, f - .5)
paraosso = lambda i: np.where(i < 0, O("cabeca") * 1.0, np.where(i >= N, O("cauda") * 1.0, O("corpo1") + i))
w = np.where((i0 == 0) & (f < .5), np.clip((ZZ + 9) / 24, 0, 1), w)


def c_corpo(x, y, z, u, v):
    t = np.clip(z / LEN, 0, 1)
    b = curva(PH, t)
    dy = y - CY
    c, h = pele(x, y, z, b)
    s = np.cos(2 * np.pi * u)
    sulco = np.cos(2 * np.pi * u * 22)
    kk = np.clip((-s - .35) * 3, 0, 1) * np.clip((150 - z) / 45, 0, 1)
    c = mix(c, (40, 34, 36), np.clip(-sulco, 0, 1) * kk * .75)
    c = mix(c, (186, 178, 162), np.clip(sulco, 0, 1) * kk * .25)
    c = mix(c, (9, 15, 19), .3 * np.clip(-dy / b, 0, 1))
    gu = (z + dy * .32 + dy * dy * .02) % 6.2                                               # guelras fundas, com beirada clara
    dentro = (z > 3) & (z < 34) & (dy > -13) & (dy < 9)
    c = np.where((dentro & (gu < 1.5))[..., None], mix((58, 8, 12), (10, 2, 4), gu / 1.5), c)
    c = mix(c, (132, 142, 138), np.where(dentro & (gu >= 1.5) & (gu < 2.2), .55, 0))
    h = h - np.where(dentro & (gu < 1.5), 3, 0)
    for passo, alto, tam, forca in ((13, 3, 1.15, 1), (6.5, -5.5, .55, .75)):               # pontos de luz
        d = np.hypot((z % passo) - passo / 2, dy - alto - 2 * np.sin(z * .05))
        d = np.where((z > 36) & (np.abs(x) > 2), d, 99)
        c = mix(c, (30, 104, 108), np.clip((tam * 2.4 - d) / (tam * 1.4), 0, 1) * .6 * forca)
        c = mix(c, GLOW, np.clip((tam - d) / tam * 2.2, 0, 1) * forca)
    esp = np.abs(np.angle(np.exp(2j * np.pi * u)))                                          # placas da coluna
    kk = np.clip(1 - esp / .3, 0, 1)
    c = mix(c, (92, 100, 96), kk * ((z / 7.5) % 1 < .35) * .5)
    c = mix(c, (3, 5, 7), kk * ((z / 7.5) % 1 > .9) * .8)
    return relevo(c, h, .3)


m.grade(P, c_corpo, (2048, 2048), (paraosso(o0), paraosso(np.where((i0 == 0) & (f < .5), 0, o0 + 1)), w))

# ------------------------------------------------------------ cabeca
HL = 88
HW = [(0, 20.5), (.18, 23.5), (.4, 20.5), (.62, 15.5), (.82, 12), (.94, 10), (1, 8)]
HT = [(0, 19), (.2, 19.5), (.42, 14.5), (.65, 10), (.85, 8), (1, 6)]
JD = [(0, 18.5), (.25, 15), (.5, 11), (.75, 8.2), (.93, 6.4), (1, 5)]
ponta = lambda t: np.sqrt(np.clip(1 - (np.clip((t - .86) / .14, 0, 1)) ** 2, 0, 1)) * .97 + .03
EZ, EA = -33, 1.02                                           # olho: z e angulo a partir do topo


def frente(t):
    return -t * HL


def labio(z):                                                # labio ondulado, como de peixe-dragao
    return LIP + 1.4 * np.sin(z * .12 + .6) * np.clip(-z / 20, 0, 1)


def casca_cima(ts, gs):
    T, G = np.meshgrid(ts, gs, indexing="ij")
    z, p = frente(T), ponta(T)
    A, B = curva(HW, T) * p, curva(HT, T) * p
    ag = np.abs(G)
    e = .05 * (fbm(np.sin(G) * 2 + 3, np.cos(G) * 2, z * .06) - .5) * 2 * A
    e += 3.4 * gauss(z, EZ + 1, 10) * gauss(ag, EA - .42, .2) * (1 - .25 * np.sin(z * .9))   # sobrancelha ossuda
    e -= 2.6 * gauss(z, EZ, 6.5) * gauss(ag, EA, .2)                                        # orbita
    e += 1.8 * gauss(z, EZ, 9) * gauss(ag, EA + .34, .13)                                   # olheira
    e += 2.4 * gauss(z, -12, 13) * gauss(ag, 1.25, .3)                                      # musculo do queixo
    e += 1.3 * gauss(ag, .38, .1) * np.clip((-z - 26) / 12, 0, 1) * p                       # cristas do focinho
    e += (1 + .9 * np.sin(z * .8)) * gauss(ag, 0, .09) * np.clip((z + 74) / 20, 0, 1)
    e -= 1.6 * gauss(z, -76, 1.8) * gauss(ag, .62, .13)                                     # narina
    x, y = np.sin(G) * (A + e), labio(z) + np.cos(np.minimum(ag, np.pi / 2)) * (B + e)
    return np.stack([x, y, z], -1), T, G


def c_cabeca(x, y, z, u, v):
    c, h = pele(x, y + 4, z, 16.0)
    ex = np.hypot(y - (LIP + 9.5), (z - EZ) * .85)
    lat = np.abs(x) > 8
    c = mix(c, (9, 8, 10), np.where(lat, np.clip(1 - ex / 10, 0, 1) * .9, 0))
    an = np.where(lat & (ex > 4.5) & (ex < 12), np.clip(np.sin(ex * 3.2 + noise(z * .3, y * .3, 1) * 3), 0, 1), 0)
    c = mix(c, (4, 6, 8), an * .6)
    h = h - an * 1.5
    c = mix(c, (5, 4, 6), np.clip(1.4 - np.hypot(z + 76, (np.abs(x) - 5.8) * .9) / 1.6, 0, 1))
    gy = y - labio(z)
    c = mix(c, (110, 48, 48), .9 - gy * .35)                                                # gengiva
    veia = np.abs(noise(x * .18 + 4, y * .18, z * .18) - .5)
    c = mix(c, (70, 24, 34), np.clip(1 - veia / .02, 0, 1) * .35)
    poro = np.hypot((z % 5) - 2.5, gy - 4.6)                                                # poros de sentir a presa
    c = mix(c, (4, 5, 7), np.where(z > -80, np.clip(1.2 - poro, 0, 1), 0) * .8)
    return relevo(c, h, .3)


gs = np.linspace(-np.pi / 2, np.pi / 2, 53)
P, T, _ = casca_cima(np.concatenate([[-.06], np.linspace(0, .84, 48), .84 + .16 * np.sin(np.linspace(.08, np.pi / 2, 14))]), gs)
cab = np.full(T.shape, O("cabeca"))
m.grade(P, c_cabeca, (1024, 1024), (cab, cab, 0 * T))


def casca_baixo(ts, gs):
    T, G = np.meshgrid(ts, gs, indexing="ij")
    z, p = frente(T), ponta(T)
    A, B = curva(HW, T) * p * .95, curva(JD, T) * p
    e = .04 * (fbm(np.sin(G) * 2 + 9, np.cos(G) * 2, z * .06) - .5) * 2 * A + .3 * np.cos(G * 26) * np.clip((z + 70) / 30, 0, 1)
    e += 1.2 * gauss(np.abs(G), 0, .1) * np.clip(-z / 30, 0, 1)
    return np.stack([np.sin(G) * (A + e), labio(z) - .6 - np.cos(G) * (B + e), z], -1), T, G


def c_mandibula(x, y, z, u, v):
    c, h = pele(x, y - 2, z, 15.0, LIP + 4)
    gy = labio(z) - y
    s = np.cos((u - .5) * np.pi * 26)
    k = np.clip((gy - 4) / 4, 0, 1)
    c = mix(c, (40, 32, 34), np.clip(-s, 0, 1) * k * .7)
    c = mix(c, (112, 48, 48), .9 - gy * .3)
    return relevo(c, h, .3)


P, T, _ = casca_baixo(np.concatenate([[-.06], np.linspace(0, .84, 40), .84 + .16 * np.sin(np.linspace(.08, np.pi / 2, 12))]), gs[::2])
man = np.full(T.shape, O("mandibula"))
m.grade(P, c_mandibula, (1024, 1024), (np.full(T.shape, O("cabeca")), man, suave(T / .1)), vira=True)


def c_boca(x, y, z, u, v):
    n = fbm(x * .22, y * .22, z * .22)
    c = mix(FLESH, DARK, .1 + n * .6 + (z + 70) / 60 * .8)
    crista = np.clip(np.sin((z + np.abs(x) * .5) * 1.25), 0, 1)
    c = mix(c, (176, 92, 90), crista * .4 * np.clip(-z / 60, 0, 1))
    return relevo(c, crista * 2 + n * 3, .25)


for cima in (True, False):                                   # ceu da boca e assoalho
    ts = np.linspace(-.04, .985, 40)
    T, X = np.meshgrid(ts, np.linspace(-1, 1, 17), indexing="ij")
    z, hw = frente(T), curva(HW, T) * ponta(T) * (.985 if cima else .935)
    y = labio(z) + (5.5 * (1 - X ** 2) * np.clip((1 - T) * 3, 0, 1) if cima else -.6 - 5 * (1 - X ** 2) * np.clip((1 - T) * 3, 0, 1))
    o = np.full(T.shape, O("cabeca" if cima else "mandibula"))
    m.grade(np.stack([X * hw, y, z], -1), c_boca, (512, 512), (np.full(T.shape, O("cabeca")), o, suave(T / .1)), vira=cima)

for s in (1, -1):                                            # pele esticada no canto da boca
    T, K = np.meshgrid(np.linspace(-.02, .3, 14), np.linspace(0, 1, 9), indexing="ij")
    z = frente(T)
    x = curva(HW, T) * (1 - .05 * K) - 3.4 * np.sin(np.pi * K) * np.clip(T / .3, 0, 1)
    y = labio(z) - .6 * K
    m.grade(np.stack([s * x, y, z], -1), lambda x, y, z, u, v: relevo(mix(mix((96, 40, 42), (40, 14, 18), noise(z * .8, u * 6, 1)), (150, 80, 76), np.clip(np.sin(u * 40), 0, 1) * .3), noise(z * .8, u * 9, 1) * 3, .3),
            (128, 128), (np.full(T.shape, O("cabeca")), np.full(T.shape, O("mandibula")), K * suave(T / .1)), chave="canto", vira=s < 0)


# lingua
zt = np.linspace(-4, -62, 24)
P = tubo(np.stack([0 * zt, LIP - 3.4 + 1.6 * np.sin((zt + 4) * .06), zt], 1), np.stack([1.9 * np.sqrt(np.clip((zt + 63) / 30, .02, 1)), 7.5 * np.sqrt(np.clip((zt + 63) / 45, .02, 1))], 1), 14)
o = np.full(P.shape[:2], O("mandibula"))
m.grade(P, c_boca, (256, 256), (o, o, 0 * o))


# dentes: curvos, finos, de tamanhos bem diferentes
def c_dente(x, y, z, u, v):
    c = mix((236, 228, 202), (150, 116, 82), np.clip(1 - v * 2.2, 0, 1) * .9 + (noise(u * 9, v * 3, 2) - .5) * .5)
    return relevo(mix(c, (96, 70, 52), np.clip(np.sin(u * 50) * .5, 0, 1) * (1 - v) * .5), noise(u * 14, v * 2, 4) * 2, .2)


def dente(x, z, tam, cima, fora):
    n = 7
    k = np.linspace(0, 1, n)
    sg = -1 if cima else 1
    y0 = labio(z) + (.9 if cima else -1.4)
    lin = np.stack([x + fora * tam * .16 * np.sin(k * np.pi * .8), y0 + sg * tam * k, z - tam * .1 * np.sin(k * np.pi) + tam * .34 * k ** 2], 1)
    P = tubo(lin, (.13 * tam + .35) * (1 - k) ** .75 + .03, 8, (0, 0, 1))
    o = np.full(P.shape[:2], O("cabeca" if cima else "mandibula"))
    m.grade(P, c_dente, (64, 128), (o, o, 0 * o), chave="dente")


for cima, n, lista in ((True, 21, (3, 7, 12, 17)), (False, 20, (2, 9, 14, 18))):
    for i in range(n):
        t = .17 + .76 * i / (n - 1)
        hw = float(curva(HW, t) * ponta(t)) * (1 if cima else .95) - 1.2
        for s in (1, -1):
            tam = rng.uniform(9.5, 13.5) if i in lista else rng.uniform(3, 7)
            dente(s * hw, -t * HL + rng.uniform(-.5, .5), tam, cima, s)
            if i % 2:
                dente(s * (hw - 2.4), -t * HL - 1.4, rng.uniform(2, 4), cima, s * .5)       # segunda fileira
    for x in (-5, -2, 1.6, 4.8):
        dente(x * (1 if cima else .85), -HL * .965 + abs(x) * .55, rng.uniform(5, 9), cima, 0)


# olhos
def c_olho(x, y, z, u, v):
    d = v                                                    # 0 = centro, 1 = borda
    an = u * 2 * np.pi
    px, py = np.cos(an) * d, np.sin(an) * d
    c = mix((250, 204, 74), (112, 56, 12), d * 1.5)
    c = mix(c, (60, 26, 4), np.clip(noise(np.cos(an) * 9, np.sin(an) * 9, d * 2) - .45, 0, 1) * 1.6)
    c = mix(c, (14, 10, 10), (d - .62) * 6)
    c = np.where((np.abs(px) < .13 * np.clip(1 - (py / .58) ** 2, 0, 1) ** .7)[..., None], (2, 2, 3), c)
    return mix(c, (255, 255, 250), np.clip(1.6 - np.hypot(px - .2, py - .26) / .07, 0, 1))


t = -EZ / HL
A, B = float(curva(HW, t)), float(curva(HT, t))
for s in (1, -1):
    cen = np.array([s * np.sin(EA) * (A - 3.4), labio(EZ) + np.cos(EA) * (B - 1.6), EZ])
    d = np.array([s * .93, .3, -.22])
    d /= np.linalg.norm(d)
    e1 = np.array([0, 0, -1.0]) - d * (np.array([0, 0, -1.0]) @ d)
    e1 /= np.linalg.norm(e1)
    e2 = np.array([0, 1.0, 0]) - d * d[1]
    e2 -= e1 * (e1 @ e2)
    e2 /= np.linalg.norm(e2)
    K, An = np.meshgrid(np.linspace(.001, 1.6, 13), np.linspace(0, 2 * np.pi, 25), indexing="ij")
    P = cen + 4.3 * (np.cos(K)[..., None] * d + (np.sin(K) * np.cos(An))[..., None] * e1 + (np.sin(K) * np.sin(An))[..., None] * e2)
    o = np.full(K.shape, O("cabeca"))
    m.grade(P, c_olho, (256, 256), (o, o, 0 * o), chave="olho", vira=s < 0)

# barbas do queixo e bigodes
for i, (x, y, z, comp, osso) in enumerate([(9, -9, -60, 34, "mandibula"), (6, -11, -48, 44, "mandibula"), (10, -11, -34, 38, "mandibula"), (12.5, 2, -80, 40, "cabeca"), (4, -7, -74, 24, "mandibula")]):
    for s in (1, -1):
        k = np.linspace(0, 1, 26)
        lin = np.stack([s * (x + 9 * k + 2 * np.sin(k * 7 + i)), LIP + y - 13 * k + 4 * np.sin(k * 5 + i * 2), z + comp * k], 1)
        P = tubo(lin, .95 * (1 - k) ** .6 + .1, 6)
        o = np.full(P.shape[:2], O(osso))
        m.grade(P, lambda x, y, z, u, v: mix(mix((64, 60, 62), (124, 70, 66), v), GLOW, np.clip((v - .93) * 18, 0, 1)), (32, 256), (o, o, 0 * o), chave="barba")


# ------------------------------------------------------------ nadadeiras
def c_nad(x, y, z, u, v):
    raio = (u * 19 + .7 * noise(v * 5, 3, 1)) % 1
    c = mix((20, 30, 38), (72, 90, 94), u * .8 + (fbm(x * .1, y * .1, z * .1) - .5) * 1.1)
    c = mix(c, (6, 9, 12), np.clip(1 - raio / .16, 0, 1) * .7)
    c = mix(c, (140, 150, 144), np.where((raio > .16) & (raio < .34), .32, 0))
    veia = np.abs(noise(x * .3, y * .3, z * .3) - .5)
    c = mix(c, (92, 40, 46), np.clip(1 - veia / .03, 0, 1) * .4 * u)
    c = mix(c, (150, 156, 146), np.clip(v - .78, 0, 1) * 1.8 + np.clip(u - .9, 0, 1) * 4)
    c = mix(c, (10, 15, 20), .6 * np.clip(1 - v * 6, 0, 1))
    return relevo(c, np.sin(raio * 2 * np.pi) * 1.4 + noise(x * 1.4, y * 1.4, z * 1.4) * 1.3, .3)


def nadadeira(nome, chave, raiz, z0, span, corda, varre, grosso, cai, tam):
    ns, nc = 28, 15
    S, C = np.meshgrid(np.linspace(0, 1, ns), np.linspace(0, 1, nc), indexing="ij")
    lead = z0 + varre * S ** 1.5 - 4 * np.sin(S * np.pi)
    ch = corda * np.clip(1 - S ** 2.6, 0, 1) ** .6 * (1 - .2 * np.sin(S * np.pi)) + .6
    ragged = 1 + C ** 3 * (.16 * np.sin(C * 0 + S * 95) * S + .3 * (noise(S * 26, 2, 5) - .5) * np.clip(S * 3, 0, 1))
    z = lead + ch * C * ragged
    x, y = raiz[0] + span * S, raiz[1] - cai * S ** 1.4 * span
    esp = grosso * (1 - S) ** .7 * np.sqrt(C) * (1 - C) ** 1.1 * 2.6 + .16 * np.sin(C * 19 * 2 * np.pi) * np.clip(1 - S, .25, 1) + .12
    fl = S * 4
    base = np.clip(np.floor(fl - .5), 0, 3)
    pw = np.clip(fl - .5 - base, 0, 1)
    pw = np.where(base >= 3, 0, pw)
    for s, l in ((1, "esq"), (-1, "dir")):
        o = O(f"nadadeira_{nome}_{l}1") + base
        for cima in (1, -1):
            m.grade(np.stack([s * x, y + cima * esp, z], -1), c_nad, tam, (o, np.minimum(o + 1, O(f"nadadeira_{nome}_{l}4")), pw), chave=chave, vira=(s * cima) < 0)


nadadeira("frente", "nf", (17, CY - 11), 34, 112, 50, 74, 6, .1, (512, 1024))
nadadeira("tras", "nt", (16, CY - 9), 212, 66, 32, 46, 4, .1, (512, 512))


# ------------------------------------------------------------ vela das costas, vela de baixo e cauda
def c_vela(x, y, z, u, v):
    raio = (z / 5.2 - u * .9) % 1                            # espinhas inclinadas com pele entre elas
    c = mix((16, 25, 33), (66, 84, 88), u * .7 + (fbm(z * .1, y * .1, 3) - .5))
    c = mix(c, (126, 44, 50), np.clip(u - .3, 0, 1) * .55 * np.clip(noise(z * .05, 1, 1) * 1.6, 0, 1))
    c = mix(c, (168, 164, 144), np.clip(1 - np.abs(raio - .5) / .07, 0, 1) * .75)
    veia = np.abs(noise(z * .5, y * .5, 8) - .5)
    c = mix(c, (60, 20, 28), np.clip(1 - veia / .04, 0, 1) * .4)
    c = mix(c, (8, 12, 16), np.clip(1 - u * 5, 0, 1) * .6)
    return relevo(c, -np.abs(raio - .5) * 7 + noise(z * 1.3, y * 1.3, 2) * 1.2, .3)


def vela(z0, z1, altura, lado, tam, chave):
    n, q = int((z1 - z0) / 1.3), 6
    Z, U = np.meshgrid(np.linspace(z0, z1, n), np.linspace(0, 1, q), indexing="ij")
    esp = (Z / 5.2) % 1
    al = curva(altura, Z) * (.8 + .2 * np.clip(1 - np.abs(esp - .5) / .5, 0, 1) ** .6 * 1.3) * (.93 + .14 * noise(Z * .3, 1, 1))
    base = curva(PH, np.clip(Z / LEN, 0, 1)) * .97 + (1 if lado > 0 else -.6)
    y = CY + lado * (base + al * U)
    z = Z + al * U * .9
    x = .5 * np.sin(Z * .21) * U
    e = .55 * (1 - U) ** 1.2 * np.clip(al / 8, 0, 1) + .05
    k = np.clip(Z / 30, 0, N - .001)
    i, f = np.floor(k), k - np.floor(k)
    o0 = np.where(f < .5, np.maximum(i - 1, 0), i)
    pw = np.where(f < .5, .5 + f, f - .5)
    for s in (1, -1):
        m.grade(np.stack([x + s * e, y, z], -1), c_vela, tam, (paraosso(o0), paraosso(o0 + 1), pw), chave=chave, vira=s * lado < 0)


vela(16, LEN - 4, [(16, .5), (60, 13), (110, 20), (170, 12), (215, 9.5), (300, 9), (380, 8), (418, 11)], 1, (256, 1024), "vela")
vela(270, LEN - 4, [(270, .4), (310, 7), (370, 7), (418, 9)], -1, (256, 512), "vela2")

for lado, alt, varre, corda in ((1, 47, 92, 50), (-1, 27, 62, 40)):
    S, C = np.meshgrid(np.linspace(0, 1, 26), np.linspace(0, 1, 16), indexing="ij")
    lead = LEN - 12 + varre * S ** 1.25
    ch = corda * np.clip(1 - S ** 2.2, 0, 1) ** .7 * (1 - .35 * np.sin(S * np.pi)) + .5
    z = lead + ch * C * (1 + C ** 3 * .22 * (noise(S * 30, 1, lado + 3) - .5) * 2)
    y = CY + lado * alt * S
    e = 3.2 * (1 - S) ** 1.1 * np.sqrt(C) * (1 - C) * 2 + .1 + .14 * np.sin(C * 19 * 2 * np.pi) * (1 - S)
    o = np.full(S.shape, O("cauda"))
    for s in (1, -1):
        m.grade(np.stack([s * e, y, z], -1), c_nad, (256, 512), (o, o, 0 * S), chave=f"cauda{lado}", vira=s * lado < 0)
m.salvar()