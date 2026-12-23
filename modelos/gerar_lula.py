"""Lula colossal: lula.bbmodel. Bracos para a frente (-Z), manto para tras."""
from kit import *

m = Bicho("lula", 71)
rng, CY = m.rng, 44
ESC, MED, CLA = (62, 18, 24), (134, 44, 44), (196, 104, 88)


def pele(x, y, z):
    n = fbm(x * .06, y * .06, z * .06)
    c = mix(ESC, MED, n * 1.7 - .25)
    c = mix(c, CLA, max(0, (CY - y) / 40) * .7 + (n - .6))
    k = noise(x * 1.1, y * 1.1, z * 1.1)                      # cromatoforos
    c = mix(c, (44, 8, 16), (k - .6) * 2) if k > .6 else mix(c, (226, 140, 118), max(0, .3 - k) * 1.4)
    r = abs(noise(x * .1 + 4, y * .1, z * .22) - .5)
    if r < .012 and n > .5:
        c = mix(c, (228, 190, 176), .22)                      # arranhoes de cachalote
    return mix(c, (30, 8, 14), (noise(x * 2.3, y * 2.3, z * 2.3) - .56) * .7)


fora = lambda x, y, z, f: (30, 6, 12) if f == "dentro" else pele(x, y, z)
RM = [(-2, 19), (28, 23), (66, 19), (98, 10), (124, .8)]
sec = lambda z, e=1: [(curva(RM, z) * e * cos(2 * pi * i / 14), CY + curva(RM, z) * e * .92 * sin(2 * pi * i / 14), z) for i in range(14)]
manto2 = casca(m, "manto2", [sec(z, .985 if z < 62 else 1) for z in (59, 74, 90, 106, 117, 124)], fora)


def cor_nad(s, k, x, y, z, f):
    c = mix(pele(x, y, z), (212, 122, 104), k * .25)
    if abs(((k * 14) % 1) - .5) < .1:
        c = mix(c, (74, 22, 30), .3)
    return mix(c, (236, 170, 150), max(0, s / 46 - .8) * 2)


fr = lambda t: 62 + 24 * t ** 1.7 - 5 * sin(pi * t)
tr = lambda t: lerp(122, 90, t ** 1.3) + 5 * sin(pi * t)
for s, l in ((1, "esq"), (-1, "dir")):
    ponta = m.bone(f"nadadeira_{l}2", (25 * s, CY, 90), asa(m, "nadadeira", "x", s, 3, CY, 46, fr, tr, 5, cor_nad, (.46, .65, .84, 1)))
    manto2.append(m.bone(f"nadadeira_{l}1", (5 * s, CY, 90),
                         asa(m, "nadadeira", "x", s, 3, CY, 46, fr, tr, 5, cor_nad, (0, .24, .48)) + [ponta]))
manto = casca(m, "manto", [sec(z) for z in (-2, 8, 20, 34, 48, 62)], fora)
manto += casca(m, "gola", [sec(-2), [(x * .8, CY + (y - CY) * .8, 3) for x, y, z in sec(-2)]], fora)
b_manto = m.bone("manto", (0, CY, 10), manto + [m.bone("manto2", (0, CY, 62), manto2)])

# cabeca, olhos gigantes, sifao e bico
RC = [(8, 14), (-4, 15.5), (-14, 13), (-20, 9)]
cab = casca(m, "cabeca", [[(curva(sorted(RC), z) * cos(2 * pi * i / 12), CY + curva(sorted(RC), z) * .95 * sin(2 * pi * i / 12), z)
                           for i in range(12)] for z in (8, 1, -7, -14, -20)], fora)
for s in (1, -1):
    cab += esfera(m, "palpebra", (s * 9.6, CY + 1, -4), (7.4, 9.6, 9.6), lambda x, y, z, f:
                  None if math.hypot(y - CY - 1, z + 4) < 6.2 and abs(x) > 12 else mix(pele(x, y, z), (40, 10, 16), .35), 9, 5, "x")
    cab += olho(m, "olho", (s * 10.4, CY + 1, -4), 7.6, (232, 190, 96), (120, 64, 30), .5, n=10)
sif = cadeia(m, "sifao", [(0, CY - 13, 4), (0, CY - 17, -5), (0, CY - 18, -14)], [5.5, 4.6, 3.6],
             lambda s, a, x, y, z, f: DENTRO if f == "dentro" else mix(pele(x, y, z), CLA, .4), n=7)
DENTRO = (30, 6, 12)
for dy, r in ((1.6, 12), (-1.6, -14)):
    cab += espinho(m, "bico", (0, CY + dy, -17), (0, -dy * .5, -8), 4, 10, lambda x, y, z, f: mix((22, 16, 16), (96, 66, 44), noise(x, y, z) * .6), 6)


def braco(rad_ini, comp, r0):
    def cor(s, a, x, y, z, f):
        if f == "dentro":
            return DENTRO
        c = pele(x, y, z)
        if abs(a) < .75:                                      # ventosas do lado de dentro
            c = mix(c, (232, 188, 170), .75)
            passo = 3.4 - 1.6 * s / comp
            q = math.hypot((s % passo) - passo / 2, (abs(a) - .38) * r0 * 1.4 * (1 - s / comp * .7)) / (passo * .42)
            if q < 1:
                c = mix((250, 232, 214), (120, 48, 48), 1 if q < .4 else .15)
        return c
    return cor


arms = []
for i in range(8):
    a, L = 2 * pi * (i + .5) / 8, 88 + 10 * (i % 3)
    ca, sa, pts, rs = cos(a), sin(a), [], []
    for j in range(9):
        t = j / 8
        rad = 7 + 19 * sin(t * pi * .8) * (1 + .15 * (i % 2)) + 3 * sin(t * 8 + i)
        g = .22 * sin(t * 4 + i * 1.3)
        pts.append((rad * cos(a + g), CY + rad * sin(a + g), -15 - L * t))
        rs.append(lerp(4.6, .5, t ** .85))
    arms.append(cadeia(m, f"braco{i+1}_", pts, rs, braco(7, L, 4.6), 2, 6, (-ca, -sa, 0)))


def cor_tent(s, a, x, y, z, f):
    if f == "dentro":
        return DENTRO
    c = mix(pele(x, y, z), CLA, .3)
    if s > 128 and abs(a) < 1.1:                              # clava com ganchos
        c = mix(c, (238, 204, 188), .7)
        if (s % 4) < 1.6 and .15 < abs(a) < .8:
            c = (44, 28, 24) if (s % 4) < .7 else (250, 236, 220)
    return c


tents = []
for s, l in ((1, "esq"), (-1, "dir")):
    pts = [(s * (5 + 24 * sin(j / 10 * pi * .75) + 3 * sin(j * 1.1)), CY - 3 - 7 * sin(j / 10 * 4), -14 - 16.5 * j) for j in range(11)]
    rs = [2.6, 2.3, 2.1, 2, 1.9, 1.9, 1.9, (2, 2.6), (2.2, 5), (1.8, 4), (.4, .6)]
    tents.append(cadeia(m, f"tentaculo_{l}", pts, rs, cor_tent, 2, 6, (-s, .2, 0)))
b_cab = m.bone("cabeca", (0, CY, 4), cab + [sif] + [m.bone("bracos", (0, CY, -14), arms), m.bone("tentaculos", (0, CY, -14), tents)])
raiz = m.raiz(m.bone("lula", (0, CY, 20), [b_cab, b_manto]))

pulso = lambda p: sin(p / .3 * pi / 2) ** 2 if p < .3 else cos((p - .3) / .7 * pi / 2) ** 2
T = 5
m.pos("nado", T, "lula", lambda p: (0, 2 * sin(W(p)), 4 * sin(W(p) - 1)))
m.rot("nado", T, "lula", lambda p: (2 * sin(W(p) + 1), 1.5 * sin(W(p)), 2 * cos(W(p))))
m.esc("nado", T, "manto", lambda p: (1 - .09 * pulso(p), 1 - .09 * pulso(p), 1 + .03 * pulso(p)))
for s, l in ((1, "esq"), (-1, "dir")):
    m.rot("nado", T, f"nadadeira_{l}1", lambda p: (0, 0, s * 15 * sin(2 * W(p))))
    m.rot("nado", T, f"nadadeira_{l}2", lambda p: (0, 0, s * 20 * sin(2 * W(p) - 1.1)))
    for j in range(1, 6):
        m.rot("nado", T, f"tentaculo_{l}{j}", lambda p: (4 * sin(W(p) - j * .7), 5 * sin(W(p) - j * .7 + s), 0), 6)
for i in range(8):
    a = 2 * pi * (i + .5) / 8
    for j in range(1, 5):
        f = lambda p: (3 + 2.2 * j) * sin(W(p) - .6 * j + i * .8)
        m.rot("nado", T, f"braco{i+1}_{j}", lambda p: (sin(a) * f(p), -cos(a) * f(p), 0), 6)
A = 1.3
abre = [(0, 0), (.3, 1), (.55, .8), (.75, -.25), (1, 0)]
tiro = [(0, 0), (.25, -.12), (.42, .75), (.55, .75), (1, 0)]
m.esc("ataque", A, "tentaculos", lambda p: (1, 1, 1 + curva(tiro, p)), 12)
m.pos("ataque", A, "lula", lambda p: (0, 0, -22 * curva(tiro, p)), 12)
for i in range(8):
    a = 2 * pi * (i + .5) / 8
    for j in range(1, 5):                                     # bracos abrem como flor e fecham
        g = (26, 12, -10, -22)[j - 1]
        m.rot("ataque", A, f"braco{i+1}_{j}", lambda p: (sin(a) * g * curva(abre, p), -cos(a) * g * curva(abre, p), 0), 10)
m.uma_vez("ataque")
m.salvar([raiz])
