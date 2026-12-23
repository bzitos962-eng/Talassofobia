"""Caranguejo-aranha gigante, camuflado de ruina: caranguejo.bbmodel. Frente = -Z, chao em y = 0."""
from kit import *

m = Bicho("caranguejo", 97)
rng, CY = m.rng, 62
A, B, C = (150, 78, 48), (92, 46, 34), (214, 164, 122)


def casco(x, y, z, limo=0.0):
    n = fbm(x * .08, y * .08, z * .08)
    c = mix(B, A, n * 1.7 - .25)
    v = noise(x * .35, y * .35, z * .35)
    c = mix(c, C, max(0, v - .62) * 2.6)
    k = noise(x * 1.4, y * 1.4, z * 1.4)
    c = mix(c, (44, 22, 20), (k - .58) * 1.5)
    g = fbm(x * .06 + 5, y * .06, z * .06) + limo * .35       # crosta de alga, pedra e craca
    if g > .55:
        c = mix(c, mix((92, 104, 88), (62, 84, 58), noise(x * .6, y * .6, z * .6)), min(.9, (g - .55) * 5))
        if noise(x * .8 + 3, y * .8, z * .8) > .72:
            c = mix(c, (206, 202, 184), .75)
    return c


def corpo_cor(x, y, z, f):
    return (34, 16, 14) if f == "dentro" else casco(x, y, z, min(1, max(0, (y - CY - 2) / 10)))


def perna_cor(s, a, x, y, z, f):
    if f == "dentro":
        return (34, 16, 14)
    c = casco(x + s * .3, y, z)
    c = mix(c, C, .35) if int(s / 15) % 2 else c
    if noise(s * .7, a * 2, 3) > .8:
        c = mix(c, (60, 28, 22), .6)
    return mix(c, (30, 18, 18), max(0, (12 - y) / 12) * .8) if y < 12 else c


RX = [(-34, 3), (-26, 12), (-10, 23), (12, 29), (28, 21), (37, 3)]
RT = [(-34, 2), (-22, 10), (4, 18), (24, 14), (37, 2)]
corpo = casca(m, "carapaca", [[(curva(RX, z) * cos(2 * pi * i / 14), CY + curva(RT, z) * sin(2 * pi * i / 14) * (1 if i < 7 else .55), z)
                               for i in range(14)] for z in (-34, -28, -20, -10, 1, 12, 22, 31, 37)], corpo_cor)
topo = lambda x, z: CY + curva(RT, z) * math.sqrt(max(0, 1 - (x / curva(RX, z)) ** 2))
for i in range(20):
    z = rng.uniform(-22, 30)
    x = curva(RX, z) * rng.uniform(-.92, .92)
    corpo += espinho(m, "espinho", (x, topo(x, z) - 1, z), (x * .05, 1, z * .012), rng.uniform(1.4, 2.4), rng.uniform(4, 8), corpo_cor)
for s in (1, -1):
    corpo += espinho(m, "chifre", (s * 3, CY + 2, -31), (s * .35, .35, -1), 2.6, 17, corpo_cor, 5)
    corpo += cadeia(m, "haste", [(s * 7, CY + 4, -27), (s * 10, CY + 8, -31)], [1.4, 1.2], perna_cor, 1, 5)["children"]
    corpo += esfera(m, "olho", (s * 10.4, CY + 9, -31.6), 2.3, lambda x, y, z, f:
                    (230, 240, 236) if noise(x * 1.3, y * 1.3, z * 1.3) > .82 else (16, 18, 24), 7, 4)


def tijolo(cx, cy, cz):                                       # restos de ruina nas costas
    def f(x, y, z, face):
        u, v = (x - cx if face in ("north", "south", "up", "down") else z - cz), (y - cy if face not in ("up", "down") else z - cz)
        linha = math.floor(v / 3.2)
        junta = (v % 3.2) < .5 or ((u + (linha % 2) * 3) % 6) < .5
        n = fbm(x * .2, y * .2, z * .2)
        c = mix((112, 116, 110), (150, 150, 138), n)
        c = mix(c, (58, 62, 56), .75) if junta else c
        return mix(c, (70, 96, 58), min(.85, max(0, n - .48) * 5))
    return f


for x, z, w, h, d, r in ((-9, 8, 15, 10, 9, (6, 24, -9)), (9, 15, 11, 8, 12, (-8, -18, 12)), (4, -3, 9, 6, 8, (10, 40, 6)), (-14, 20, 8, 6, 7, (0, 10, -24))):
    y = topo(x, z) - 3
    corpo.append(m.cube("entulho", x - w / 2, y, z - d / 2, w, h, d, tijolo(x, y, z), rot=r, origin=(x, y, z)))
col = [(-2, topo(-2, 14) - 3, 14), (-1, topo(-2, 14) + 9, 15), (1, topo(-2, 14) + 21, 16)]


def coluna(s, a, x, y, z, f):
    if s > 20 + 5 * noise(a * 1.6 + 6, 1, 1):
        return None
    c = mix((168, 166, 150), (118, 122, 112), .6 if (a / (2 * pi) * 12) % 1 < .35 else fbm(x * .2, y * .2, z * .2) * .6)
    return mix(c, (72, 98, 62), max(0, fbm(x * .15, y * .1, z * .15) - .45) * 3)


corpo += cadeia(m, "coluna", col, [5.6, 5, 5], coluna, 2, 10, (1, 0, 0))["children"]
for i in range(6):                                            # anemonas
    x, z = rng.uniform(-16, 16), rng.uniform(-14, 26)
    y = topo(x, z)
    corpo.append(m.cube("anemona", x - 4, y - 1, z - .5, 8, 7, 1, lambda px, py, pz, f, x=x, y=y:
                 mix((196, 92, 120), (240, 200, 190), (py - y) / 6)
                 if f in ("north", "south") and abs(((px - x) * (1 - (py - y) * .06)) % 1.6 - .8) < .42 and py - y < 6 - abs(px - x) * .5 else None,
                 rot=(0, rng.uniform(0, 180), 0), origin=(x, y, z)))

pernas = []
for lado, l in ((0, "esq"), (180, "dir")):
    for i, th in enumerate((36, 13, -11, -35)):
        k = (1, 1.07, 1.05, .95)[i]
        pts = [(20, CY - 5, 0), (34, CY + 6, 0), (62 * k, CY + 30, 0), (74 * k, CY + 24, 0), (98 * k, CY - 18, 1), (112 * k, CY - 42, 2), (121 * k, 0, 3)]
        n = f"perna_{l}{i+1}_"
        ex = [c for j in range(4) for c in espinho(m, "espinho", (38 + j * 6, CY + 11 + j * 4.6, 0), (-.5, 1, .3 * (-1) ** j), 1.1, 4.5,
                                                   lambda x, y, z, f: casco(x, y, z), 4)]
        ch = cadeia(m, n, pts, [4.4, 4.2, 3, 3.3, 2.5, 2, .5], perna_cor, 2, 6, (0, 1, 0), {0: ex})
        pernas.append(m.bone(n + "giro", (0, CY, 0), [ch], (0, th if not lado else 180 - th, 0)))
for lado, l in ((0, "esq"), (180, "dir")):                    # garras
    n = f"garra_{l}"
    pts = [(14, CY - 6, 0), (30, CY + 4, 0), (56, CY + 2, 0), (66, CY - 6, 0), (82, CY - 18, 0), (92, CY - 25, 0)]
    dedo = lambda q: [(92, CY - 25 + q * 2, 0), (102, CY - 29 + q * 5, 0), (113, CY - 37 + q * 2.5, 0)]
    cor_d = lambda s, a, x, y, z, f: (34, 16, 14) if f == "dentro" else mix(casco(x, y, z), (240, 226, 200), min(1, s / 18) * .8)
    fixo = cadeia(m, n + "_fixo", dedo(-1), [3.4, 2.4, .4], cor_d, 2, 5)
    movel = cadeia(m, n + "_dedo", dedo(1), [3.2, 2.4, .4], cor_d, 2, 5)
    ch = cadeia(m, n, pts, [4, 3.8, 3.4, 4, 5.8, 4.6], perna_cor, 2, 6, (0, 1, 0), {2: [fixo, movel]})
    pernas.append(m.bone(n + "_giro", (0, CY, 0), [ch], (0, 66 if not lado else 114, 0)))
raiz = m.raiz(m.bone("caranguejo", (0, CY, 0), [m.bone("corpo", (0, CY, 0), corpo), m.bone("pernas", (0, CY, 0), pernas)]))

T = 3.2
m.pos("andar", T, "caranguejo", lambda p: (0, 1.6 * sin(2 * W(p)), 0))
m.rot("andar", T, "corpo", lambda p: (1.5 * sin(2 * W(p)), 0, 2 * sin(W(p))))
for q, l in enumerate(("esq", "dir")):
    s = 1 if q == 0 else -1
    for i in range(4):
        f = pi * ((i + q) % 2) + i * .35
        m.rot("andar", T, f"perna_{l}{i+1}_1", lambda p: (0, s * 10 * cos(W(p) + f), 13 * max(0, sin(W(p) + f))))
        m.rot("andar", T, f"perna_{l}{i+1}_2", lambda p: (0, 0, -9 * max(0, sin(W(p) + f))))
        m.rot("andar", T, f"perna_{l}{i+1}_3", lambda p: (0, 0, -7 * max(0, sin(W(p) + f))))
    m.rot("andar", T, f"garra_{l}1", lambda p: (0, 4 * sin(W(p) + q), 4 * sin(W(p) + q * 2)))
    m.rot("andar", T, f"garra_{l}_dedo1", lambda p: (0, 0, 7 * max(0, sin(2 * W(p) + q * 2))))


def pose(an, T, h, k, aberto=False):
    """h(p) = 1 escondido (corpo no chao, parece entulho) .. 0 em pe."""
    m.pos(an, T, "caranguejo", lambda p: (0, -44 * h(p) + .5 * sin(W(p)), 0), k, aberto)
    for l in ("esq", "dir"):
        for i in range(4):
            m.rot(an, T, f"perna_{l}{i+1}_1", lambda p: (0, 0, 22.5 * h(p)), k, aberto)
        m.rot(an, T, f"garra_{l}1", lambda p: (0, 0, 27 * h(p)), k, aberto)
        m.rot(an, T, f"garra_{l}2", lambda p: (0, 0, -20 * h(p)), k, aberto)
        m.rot(an, T, f"garra_{l}3", lambda p: (0, 0, 10 * h(p)), k, aberto)


pose("escondido", 4, lambda p: 1, 4)
pose("levantar", 2.6, lambda p: curva([(0, 1), (.2, .96), (.75, -.07), (1, 0)], p), 10, True)
m.uma_vez("levantar", "hold")
m.salvar([raiz])
