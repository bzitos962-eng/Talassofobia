"""Peixe-pescador abissal: pescador.bbmodel + .png. Frente = -Z.
Animacoes: 'nado' (paira e balanca a isca, loop) e 'ataque' (bote, uma vez)."""
import math
from base_modelo import Modelo, fbm, lerp, mix, noise
from formas import asa, casca, curva

INV = -1                     # Blockbench 5 inverte X/Y das animacoes de arquivos < 5.0
m = Modelo("pescador", tw=1024, res=3, seed=41)
rng = m.rng
CY = 36
pi, sin, cos = math.pi, math.sin, math.cos
ISCA = (0, CY + 26, -61)
LUZ = (150, 246, 232)

# ------------------------------------------------------------ pele
ESC, MED, CLA = (30, 24, 25), (70, 54, 49), (116, 94, 82)
FLESH, DARK = (112, 40, 48), (26, 6, 12)


def pele(x, y, z):
    n = fbm(x * .09, y * .09, z * .09)
    c = mix(ESC, MED, n * 1.5 - .1)
    c = mix(c, CLA, max(0, (CY - 8 - y) / 34) * .45 + (n - .62))
    v = noise(x * .42, y * .42, z * .42) * .6 + noise(x * .9, y * .9, z * .9) * .4   # verrugas
    if v > .66:
        c = mix(c, (138, 114, 98), min(.55, (v - .66) * 3.4))
    elif v > .61:
        c = mix(c, (12, 9, 11), (v - .61) * 6)
    r = abs(noise(x * .13 + 9, y * .3, z * .13) - .5)         # dobras de pele mole
    if r < .03:
        c = mix(c, (8, 6, 8), .55 * (1 - r / .03))
    f = noise(x * 2.2, y * 2.2, z * 2.2)
    c = mix(c, (6, 5, 7), (f - .55) * .8)
    c = mix(c, (140, 122, 110), (.27 - f) * .6)
    d = math.dist((x, y, z), ISCA)                            # luz da isca batendo no rosto
    return mix(c, (70, 150, 146), max(0, 1 - d / 62) * .5)


def fora(x, y, z, f):
    return DARK if f == "dentro" else pele(x, y, z)


def boca(x, y, z, f):
    n = fbm(x * .22, y * .22, z * .22)
    c = mix(FLESH, DARK, .25 + n * .6 + max(0, z + 24) / 30)
    return mix(c, (70, 150, 146), max(0, 1 - math.dist((x, y, z), ISCA) / 50) * .35)


PW = [(-6, 25), (8, 27), (26, 20), (44, 10), (58, 5)]
PH = [(-6, 30), (8, 31), (26, 24), (44, 12.5), (58, 7.5)]
N = 16


def corpo_sec(z, e=1):
    a, b = curva(PW, z) * e, curva(PH, z) * e
    return [(a * sin(2 * pi * (i + .5) / N), CY + b * cos(2 * pi * (i + .5) / N), z) for i in range(N)]


# ------------------------------------------------------------ cabeca
TOPO = [(-32, CY + 9), (-29, CY + 13), (-23, CY + 19), (-15, CY + 25.5), (-6, CY + 30)]
LARG = [(-32, 3), (-29, 11), (-23, 17.5), (-15, 22.5), (-6, 25)]


def labio(z):
    return CY - 8 + 14.5 * min(1, max(0, (-6 - z) / 26)) ** 1.1


def largo(z):
    yl, t = labio(z), curva(TOPO, z)
    cy = yl + (t - yl) * .21
    return cy, curva(LARG, z), t - cy, math.asin((yl - cy) / (t - cy))


def cima(z, n=12):
    cy, a, b, fi = largo(z)
    return [(a * cos(lerp(fi, pi - fi, i / n)), cy + b * sin(lerp(fi, pi - fi, i / n)), z) for i in range(n + 1)]


def ceu(z, n=6):
    cy, a, b, fi = largo(z)
    x, fundo = a * cos(fi), 9 * min(1, max(0, (z + 32) / 14))
    return [(x * lerp(1, -1, i / n), labio(z) + fundo * (1 - lerp(1, -1, i / n) ** 2), z) for i in range(n + 1)]


ZS = [-3, -10, -16, -22, -27, -30, -32]
cranio = casca(m, "cranio", [cima(z) for z in ZS], fora, fechado=False)
cranio += casca(m, "labio_frente", [cima(-32), [(x * .9, labio(-32) - .2, -32.6) for x, _, _ in cima(-32)]], fora, fechado=False)
cranio += casca(m, "ceu_da_boca", [ceu(z) for z in ZS], boca, fechado=False, vira=True)
cranio.append(m.cube("fundo_da_garganta", -25, CY - 30, -4, 50, 60, 1, lambda x, y, z, f:
              mix(DARK, (4, 1, 3), .3 + .6 * fbm(x * .15, y * .15, 0))
              if (x / 24.4) ** 2 + ((y - CY) / 29.4) ** 2 < 1 else None))

JAW = [(-3, 25.2, CY - 9, 20.5), (-13, 24.6, CY - 7, 21.5), (-22, 21.6, CY - 4.4, 19.5), (-29.5, 16, CY - 1.8, 15.5),
       (-34.5, 9.6, CY, 10.5), (-37.4, 4.4, CY + 1, 6.5), (-38.4, .7, CY + 1.4, 3.6)]


def mand_cor(x, y, z, f):
    return DARK if f == "dentro" else pele(x, y, z)


mand = casca(m, "mandibula", [[(w * cos(pi * i / 12), y - d * sin(pi * i / 12) ** .9, z) for i in range(13)]
                              for z, w, y, d in JAW], mand_cor, fechado=False)
mand += casca(m, "assoalho", [[(w * lerp(1, -1, i / 6), y - min(7, d * .55) * (1 - lerp(1, -1, i / 6) ** 2), z)
                               for i in range(7)] for z, w, y, d in JAW], boca, fechado=False, vira=True)


# dentes: agulhas curvas e translucidas, de tamanhos bem diferentes
def cor_dente(cx, cz, y0, h, sg, eixo):
    def f(x, y, z, face):
        if face not in (("north", "south") if eixo == "x" else ("east", "west")):
            return None
        t = (y - y0) * sg / h
        if t < 0 or t > 1:
            return None
        u = (x - cx) if eixo == "x" else (z - cz) - 1.0 * t * t
        if abs(u) > .95 * (1 - t) ** .75 + .12:
            return None
        c = mix((150, 104, 92), (222, 222, 200), t * 2.4)
        return mix(c, (170, 236, 226), max(0, t - .6) * .9)
    return f


def dentes(linha, n, sg, tam, lista, seed):
    comp = [0]
    for p, q in zip(linha, linha[1:]):
        comp.append(comp[-1] + math.dist(p, q))
    for i in range(n):
        s = comp[-1] * (i + .5 + rng.uniform(-.22, .22)) / n
        k = max(j for j in range(len(linha) - 1) if comp[j] <= s)
        t = (s - comp[k]) / (comp[k + 1] - comp[k])
        p, q = linha[k], linha[k + 1]
        x, y, z = (lerp(p[j], q[j], t) for j in range(3))
        frente = max(0, min(1, (-z - 6) / 26))
        h = round(rng.uniform(*tam) * lerp(.5, 1, frente) * (1.45 if (i + seed) % 4 == 0 else 1))
        giro = math.degrees(math.atan2(-(q[2] - p[2]), q[0] - p[0]))
        rot = (rng.uniform(-9, 9), round(giro, 1), rng.uniform(-9, 9))
        y0 = y - 1.2 * sg
        for eixo, w, d in (("x", 3, 1), ("z", 1, 4)):
            lista.append(m.cube("dente", x - w / 2, y0 if sg > 0 else y0 - h, z - d / 2, w, h, d,
                                cor_dente(x, z, y0, h, sg, eixo), rot=rot, origin=(x, y, z), share=f"d{sg}{eixo}"))


def volta(pts):
    return pts + [(-x, y, z) for x, y, z in reversed(pts)]


sup = [(largo(z)[1] * cos(largo(z)[3]) - 1.1, labio(z), z + (.9 if z < -30 else 0)) for z in (-9, -16, -22, -27, -30, -31.6)]
inf = [(w - 1.2, y, z + (1.2 if z < -36 else 0)) for z, w, y, d in JAW[1:]]
dentes(volta(sup), 15, -1, (6, 12), cranio, 1)
dentes(volta(inf), 16, 1, (7, 14), mand, 2)

# olhos pequenos
EZ, EY = -19, CY + 15
cy_, a_, b_, _ = largo(EZ)
EX = a_ * math.sqrt(1 - ((EY - cy_) / b_) ** 2)


def olho(x, y, z, f):
    r = math.hypot(y - EY, z - EZ)
    if math.hypot(y - EY - .9, z - EZ + .9) < .55:
        return (235, 255, 252)
    if r < 1.3:
        return (4, 6, 10)
    return mix((64, 128, 132), (18, 20, 24), (r - 1.3) / 1.5)


def palpebra(x, y, z, f):
    return mix(pele(x, y, z), (8, 6, 8), .35)


for s in (1, -1):
    anel = lambda dx, ro: [(s * (EX + dx), EY + ro * cos(pi * i / 4 + .4), EZ + ro * sin(pi * i / 4 + .4)) for i in range(8)]
    cranio += casca(m, "olho", [anel(-1.6, 2.8), anel(.2, 2.6), anel(1.2, 1.6), anel(1.6, .1)], olho)
    cranio += casca(m, "palpebra", [anel(-3.4, 5.6), anel(-.1, 3.9), anel(.4, 2.7)], palpebra)


# ------------------------------------------------------------ vara e isca luminosa
def bez(t):
    P = [(CY + 27, -13), (CY + 62, -16), (CY + 60, -56), (CY + 31, -61)]
    k = [(1 - t) ** 3, 3 * t * (1 - t) ** 2, 3 * t * t * (1 - t), t ** 3]
    return tuple(sum(k[i] * P[i][j] for i in range(4)) for j in (0, 1))


def tubo_sec(t, n=6):
    (y, z), (y1, z1), (y0, z0) = bez(t), bez(min(1, t + .01)), bez(max(0, t - .01))
    L = math.hypot(y1 - y0, z1 - z0)
    ny, nz = (z1 - z0) / L, -(y1 - y0) / L
    r = lerp(2.3, .75, t ** .7)
    return [(r * cos(2 * pi * i / n), y + ny * r * sin(2 * pi * i / n), z + nz * r * sin(2 * pi * i / n)) for i in range(n)]


def cor_vara(x, y, z, f):
    d = math.dist((x, y, z), ISCA)
    c = mix(pele(x, y, z), LUZ, max(0, 1 - d / 26) ** 2 * .8)
    return mix(c, (10, 8, 10), .4) if (d % 4) < 1 else c


def cor_isca(x, y, z, f):
    n = fbm(x * .4, y * .4, z * .4)
    c = mix((236, 255, 250), LUZ, n * 1.3)
    if n > .6:
        c = mix(c, (40, 120, 130), (n - .6) * 3)
    return c


ix, iy, iz = ISCA
bulbo = casca(m, "isca", [[(5.2 * sin(pi * k / 6 + .02) * cos(pi * i / 4), iy + 5.6 * cos(pi * k / 6 + .02),
                            iz + 5.2 * sin(pi * k / 6 + .02) * sin(pi * i / 4)) for i in range(8)] for k in range(7)], cor_isca)
fios = []
for i in range(7):
    a, h = 2 * pi * i / 7, rng.randint(9, 17)
    x, z = 2.6 * cos(a), iz + 2.6 * sin(a)

    def cf(px, py, pz, f, h=h, x=x):
        t = (iy - 3 - py) / h
        if f not in ("north", "south") or abs(px - x - .8 * sin(t * 7 + i)) > .75 * (1 - t) + .18:
            return None
        return mix(LUZ, (60, 96, 110), t * 1.2) if t < .86 else (230, 255, 250)
    fios.append(m.cube("fio_da_isca", x - 2, iy - 3 - h, z - .5, 4, h, 1, cf,
                       rot=(rng.uniform(-16, 16), round(math.degrees(-a), 1), rng.uniform(-16, 16)), origin=(x, iy - 3, z)))
cad = [m.bone("isca", (0, iy + 5, iz), bulbo + [m.bone("fios", (0, iy - 3, iz), fios)])]
VS = 5
for v in range(VS - 1, -1, -1):
    t0, t1 = v / VS, (v + 1) / VS
    p = casca(m, "vara", [tubo_sec(t) for t in (max(0, t0 - .01), (t0 + t1) / 2, t1)], cor_vara)
    cad = [m.bone(f"vara{v+1}", (0, *bez(t0)), p + cad)]


# ------------------------------------------------------------ nadadeiras em leque, rasgadas
def cor_nad(s, k, x, y, z, f, n=9, eixo_raio=None):
    raio = ((eixo_raio if eixo_raio is not None else s * .22) * 1.0) % 1
    corte = .74 + .26 * (1 - min(1, abs(raio - .5) * 2.6)) + (noise(s * .4, 3, 1) - .5) * .1
    if k > corte:
        return None
    c = mix(pele(x, y, z), (92, 72, 66), .35)
    c = mix(c, (136, 108, 94), .38) if abs(raio - .5) < .16 else mix(c, (30, 22, 26), .35)
    return mix(c, (14, 10, 12), k * .3)


def leque_y(nome, base, z0, vao, comp, lado, gros, recuo, foco=14, raios=9):
    """raios abrindo a partir de um ponto atras da raiz."""
    fr = lambda t: z0 + recuo * t ** 1.25
    tr = lambda t: max(fr(t) + 1, z0 + comp * math.sqrt(max(.02, 1 - .72 * t ** 2.2)))
    cor = lambda s, k, x, y, z, f: cor_nad(s, k, x, y, z, f, eixo_raio=math.atan2(s, z - z0 + foco) * raios)
    return asa(m, nome, "y", lado, base, 0, vao, fr, tr, gros, cor, (0, .2, .4, .6, .8, 1))


def espinhos(z0, z1, n, lista):
    for _ in range(n):
        z, a = rng.uniform(z0, z1), rng.uniform(-2.3, 2.3)
        s, c = sin(a), cos(a)
        px, py, r = curva(PW, z), curva(PH, z), rng.uniform(1.1, 2.1)
        base, h = (px * s * .97, CY + py * c * .97, z), rng.uniform(2.6, 5)
        circ = [(base[0] + r * c * cos(q), base[1] - r * s * cos(q), z + r * sin(q)) for q in (0, pi / 2, pi, 3 * pi / 2)]
        pt = (base[0] + s * h, base[1] + c * h, z + h * .5)
        lista += casca(m, "espinho", [circ, [tuple(lerp(pt[j], q[j], .06) for j in range(3)) for q in circ]],
                       lambda x, y, z, f: mix(pele(x, y, z), (150, 128, 110), .5))


rabo = m.bone("cauda", (0, CY, 57), leque_y("cauda", CY - .5, 51, 23, 36, 1, 4, 20, 12, 7) + leque_y("cauda", CY + .5, 51, 23, 36, -1, 4, 20, 12, 7))
c3 = casca(m, "corpo3", [corpo_sec(41, .98), corpo_sec(51), corpo_sec(58), corpo_sec(59, .3)], fora) + [rabo]
b3 = m.bone("corpo3", (0, CY, 44), c3)
c2 = casca(m, "corpo2", [corpo_sec(23, .985), corpo_sec(35), corpo_sec(44)], fora)
c2 += leque_y("dorsal", CY + 13, 25, 21, 21, 1, 3, 13, 6, 5) + leque_y("anal", CY - 12, 29, 17, 18, -1, 3, 11, 6, 5)
espinhos(26, 42, 6, c2)
b2 = m.bone("corpo2", (0, CY, 26), c2 + [b3])
c1 = casca(m, "corpo1", [corpo_sec(z) for z in (-6, 2, 10, 18, 26)], fora)
espinhos(-2, 24, 16, c1)
for s, lado in ((1, "esq"), (-1, "dir")):
    fr = lambda t: 8 + 5 * t
    tr = lambda t: 8 + 5 * t + 17 * math.sqrt(max(.02, 1 - t ** 2.2))
    c1.append(m.bone(f"peitoral_{lado}", (25 * s, CY - 8, 10),
                     asa(m, "peitoral", "x", s, 24, CY - 8, 19, fr, tr, 3, cor_nad, (0, .3, .6, .85, 1)), (0, -22 * s, -14 * s)))
# macho parasita grudado na barriga (detalhe real da especie)
mac = [(0, 2.4), (4, 3), (9, 2.2), (13, .8), (14, .1)]
c1.append(m.bone("macho", (9, CY - 27, 10), casca(m, "macho", [
    [(9 + r * cos(2 * pi * i / 7), CY - 27 - d, 10 + d * .5 + r * 1.3 * sin(2 * pi * i / 7)) for i in range(7)] for d, r in mac],
    lambda x, y, z, f: mix(pele(x, y, z), (128, 92, 84), .45)), (0, 0, 16)))
mandibula = m.bone("mandibula", (0, CY - 9, -4), mand, (-13, 0, 0))
cabeca = m.bone("cabeca", (0, CY, -4), cranio + cad + [mandibula])
b1 = m.bone("corpo1", (0, CY, 4), c1 + [b2])
raiz = m.bone("pescador", (0, CY, 8), [cabeca, b1])

# ------------------------------------------------------------ animacoes
ossos = {}


def junta(n):
    ossos[n["name"]] = n
    for c in n["children"]:
        if isinstance(c, dict):
            junta(c)


junta(raiz)
W = lambda p: 2 * pi * p


def rot(an, T, o, f, k):
    m.key(an, T, ossos[o], "rotation", lambda p: (INV * f(p)[0], INV * f(p)[1], f(p)[2]), k)


def base(an, T, c, amp, k):
    w = lambda p: W(p) * c
    rot(an, T, "corpo2", lambda p: (0, 5 * amp * sin(w(p) - .8), 0), k)
    rot(an, T, "corpo3", lambda p: (0, 9 * amp * sin(w(p) - 1.6), 0), k)
    rot(an, T, "cauda", lambda p: (0, 14 * amp * sin(w(p) - 2.4), 0), k)
    for s, l in ((1, "esq"), (-1, "dir")):
        rot(an, T, f"peitoral_{l}", lambda p: (12 * sin(2 * w(p) + s), s * 14 * sin(2 * w(p)), s * 8 * sin(2 * w(p) + 1)), k)


base("nado", 5, 1, 1, 12)
m.key("nado", 5, raiz, "position", lambda p: (0, 1.6 * sin(W(p)), 0), 8)
rot("nado", 5, "pescador", lambda p: (1.5 * sin(W(p) + .6), 2 * sin(W(p)), 1.5 * cos(W(p))), 8)
rot("nado", 5, "mandibula", lambda p: (-3.5 + 3.5 * sin(W(p)), 0, 0), 8)
for v in range(1, VS + 1):
    rot("nado", 5, f"vara{v}", lambda p: (2.4 * sin(W(p) - v * .5), 0, 3.4 * sin(W(p) * 2 - v * .6)), 12)
rot("nado", 5, "isca", lambda p: (9 * sin(W(p) * 2 - 3), 0, 13 * sin(W(p) * 2 - 3.6)), 12)
rot("nado", 5, "fios", lambda p: (8 * sin(W(p) * 2 - 4.2), 0, 8 * sin(W(p) * 2 - 4.8)), 12)

A = 1.0
abre = [(0, 0), (.25, 1), (.42, 1), (.52, -.33), (.7, -.12), (1, 0)]
base("ataque", A, 2, 1.4, 12)
rot("ataque", A, "mandibula", lambda p: (-38 * curva(abre, p), 0, 0), 12)
rot("ataque", A, "cabeca", lambda p: (16 * max(0, curva(abre, p)), 0, 0), 12)
m.key("ataque", A, raiz, "position", lambda p: (0, 0, -34 * sin(pi * min(1, p * 1.05)) ** 2), 12)
for v in range(1, VS + 1):
    rot("ataque", A, f"vara{v}", lambda p: (9 * max(0, curva(abre, p)), 0, 0), 12)
m.anims["ataque"]["loop"] = "once"
m.salvar([raiz])
