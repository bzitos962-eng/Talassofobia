"""Lula colossal com bracos bem articulados: lula_v2.bbmodel (de perto).
Com LULA_GIGANTE=1 (ver gerar_lula_gigante.py) gera lula_gigante.bbmodel: mais leve, escura, so passa no fundo."""
import os
from kit import *

GIG = os.environ.get("LULA_GIGANTE") == "1"
m = Bicho("lula_gigante" if GIG else "lula_v2", 71)
if GIG:
    m.res = 2
SEG, LADOS = (8, 5) if GIG else (10, 6)          # articulacoes por braco
rng, CY = m.rng, 44
ESC, MED, CLA = ((36, 14, 24), (84, 32, 42), (136, 80, 80)) if GIG else ((62, 18, 24), (134, 44, 44), (196, 104, 88))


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
    for j in range(SEG + 1):
        t = j / SEG
        rad = 7 + 19 * sin(t * pi * .8) * (1 + .15 * (i % 2)) + 3 * sin(t * 8 + i)
        g = .22 * sin(t * 4 + i * 1.3)
        pts.append((rad * cos(a + g), CY + rad * sin(a + g), -15 - L * t))
        rs.append(lerp(4.6, .5, t ** .85))
    arms.append(cadeia(m, f"braco{i+1}_", pts, rs, braco(7, L, 4.6), 1, LADOS, (-ca, -sa, 0)))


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
    tents.append(cadeia(m, f"tentaculo_{l}", pts, rs, cor_tent, 1, LADOS, (-s, .2, 0)))
b_cab = m.bone("cabeca", (0, CY, 4), cab + [sif] + [m.bone("bracos", (0, CY, -14), arms), m.bone("tentaculos", (0, CY, -14), tents)])
raiz = m.raiz(m.bone("lula", (0, CY, 20), [b_cab, b_manto]))

# ------------------------------------------------------------ animacoes
def pulso(q):                                                 # jato: contrai rapido, enche devagar
    q %= 1
    return sin(q / .28 * pi / 2) ** 2 if q < .28 else cos((q - .28) / .72 * pi / 2) ** 2


def bracos_vivos(an, T, forca, k):
    """cada braco: abre/fecha com o jato (com atraso), ondula em duas direcoes e enrola a ponta."""
    for i in range(8):
        a, ph, sg = 2 * pi * (i + .5) / 8, i * 2.4, (-1 if i % 3 == 0 else 1)
        for j in range(1, SEG + 1):
            J = j * 10 / SEG
            amp = forca * (1.6 + .72 * J) * 10 / SEG

            def f(p):
                jato = (3.2 - 6.4 * pulso(2 * p - .035 * J)) * max(0, 1 - J / 7) * forca
                abre = amp * (.7 * sin(W(p) - .55 * J + ph) + .4 * sin(W(2 * p) - .8 * J + 2.1 * ph))
                lado = amp * (.8 * sin(W(p) - .6 * J + 1.7 * ph + 1) + .3 * sin(W(3 * p) - .9 * J + ph))
                rolo = sg * 2.7 * max(0, J - 4) ** 1.3 * (.55 + .45 * sin(W(p) + 1.3 * ph)) * 10 / SEG
                q = jato + abre + rolo
                return sin(a) * q + cos(a) * lado, -cos(a) * q + sin(a) * lado, 0
            m.rot(an, T, f"braco{i+1}_{j}", f, k)
    for s, l in ((1, "esq"), (-1, "dir")):
        for j in range(1, 11):                                # tentaculos: chicote longo e lento
            m.rot(an, T, f"tentaculo_{l}{j}", lambda p: (
                forca * (1.4 + .5 * j) * sin(W(p) - j * .5 + s), forca * (1.6 + .5 * j) * sin(W(p) - j * .55 + s * 1.9)
                + forca * 1.6 * sin(W(2 * p) - j * .7), forca * 2 * sin(W(p) - j * .4)), k)


def corpo_vivo(an, T, forca, bate, k):
    m.pos(an, T, "lula", lambda p: (3 * sin(W(p)), 3 * sin(W(p) + 1), 7 * pulso(2 * p - .1)), k)
    m.rot(an, T, "lula", lambda p: (2.5 * sin(W(p) + 1), 3 * sin(W(p)), 4 * cos(W(p))), k)
    m.esc(an, T, "manto", lambda p: (1.03 - .13 * pulso(2 * p), 1.03 - .13 * pulso(2 * p), 1 + .04 * pulso(2 * p)), k)
    m.rot(an, T, "manto2", lambda p: (2.5 * sin(W(p) - .8), 3 * sin(W(p) - 1), 0), 8)
    m.rot(an, T, "sifao1", lambda p: (5 * sin(W(2 * p)), 6 * sin(W(p)), 0), 8)
    for s, l in ((1, "esq"), (-1, "dir")):
        m.rot(an, T, f"nadadeira_{l}1", lambda p: (4 * sin(W(bate * p) + 1), 0, s * 14 * sin(W(bate * p))), 8 * bate)
        m.rot(an, T, f"nadadeira_{l}2", lambda p: (5 * sin(W(bate * p)), 0, s * 22 * sin(W(bate * p) - 1.1)), 8 * bate)


if GIG:
    bracos_vivos("passar", 14, .8, 14)
    corpo_vivo("passar", 14, .8, 2, 14)
else:
    bracos_vivos("nado", 8, 1, 16)
    corpo_vivo("nado", 8, 1, 4, 16)
    A = 1.5
    tiro = [(0, 0), (.24, -.14), (.4, .75), (.54, .75), (1, 0)]
    m.esc("ataque", A, "tentaculos", lambda p: (1, 1, 1 + curva(tiro, p)), 14)
    m.pos("ataque", A, "lula", lambda p: (0, 0, -24 * curva(tiro, p)), 14)
    for i in range(8):                                        # abre como flor e fecha em onda, da base para a ponta
        a, ph = 2 * pi * (i + .5) / 8, i * 2.4
        for j in range(1, SEG + 1):
            at = .018 * j + .012 * (i % 3)
            abre = [(at, 0), (at + .26, 1), (at + .4, .8), (at + .56, -.75), (1, 0)]
            g = lerp(13, 5, j / SEG)

            def f(p):
                q = g * curva(abre, p) - 9 * max(0, j - 5) / 5 * sin(pi * p) ** 2
                lado = 4 * sin(W(2 * p) - j * .7 + ph) * sin(pi * p)
                return sin(a) * q + cos(a) * lado, -cos(a) * q + sin(a) * lado, 0
            m.rot("ataque", A, f"braco{i+1}_{j}", f, 14)
    m.uma_vez("ataque")
m.salvar([raiz])