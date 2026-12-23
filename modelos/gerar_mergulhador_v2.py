"""O Mergulhador: escafandro antigo de cobre. mergulhador.bbmodel. Frente = -Z, chao em y = 0."""
from kit import *

m = Bicho("mergulhador_v2", 151)
rng = m.rng
DENTRO = (12, 10, 10)


def lona(x, y, z, dobra=0.0):
    n = fbm(x * .22, y * .22, z * .22)
    c = mix((74, 66, 48), (136, 122, 90), n * 1.5 - .25)
    c = mix(c, (30, 28, 22), max(0, dobra))
    c = mix(c, (54, 78, 48), min(.7, max(0, fbm(x * .15 + 8, y * .1, z * .15) - .5) * 4))      # limo
    k = noise(x * 1.9, y * 1.9, z * 1.9)
    c = mix(c, (26, 24, 20), max(0, k - .58) * 1.4)
    return mix(c, (196, 190, 168), .7) if noise(x * .9 + 4, y * .9, z * .9) > .8 else c       # cracas


def cobre(x, y, z):
    n = fbm(x * .25 + 3, y * .25, z * .25)
    c = mix((84, 48, 28), (170, 104, 58), n * 1.5 - .2)
    c = mix(c, (74, 146, 126), min(.85, max(0, fbm(x * .3, y * .16, z * .3) - .47) * 5))       # azinhavre
    return mix(c, (28, 18, 14), max(0, noise(x * 1.7, y * 1.7, z * 1.7) - .58) * 1.6)


def latao(x, y, z):
    return mix((128, 98, 46), (196, 164, 86), noise(x * .9, y * .9, z * .9)) if noise(x * .5, y * .5, z * .5) < .62 else cobre(x, y, z)


chumbo = lambda x, y, z: mix((52, 54, 58), (104, 106, 108), fbm(x * .4, y * .4, z * .4))
face = lambda g: (lambda x, y, z, f: DENTRO if f == "dentro" else g(x, y, z))
elip = lambda y, rx, rz, cz=0, n=10: [(rx * cos(2 * pi * i / n), y, cz + rz * sin(2 * pi * i / n)) for i in range(n)]


def cor_tronco(x, y, z, f):
    if f == "dentro":
        return DENTRO
    if 16.2 < y < 18.2:                                        # cinto de couro com fivela
        return latao(x, y, z) if abs(x) < 1.6 and z < 0 else mix((44, 28, 20), (72, 46, 30), noise(x, y, z))
    return lona(x, y, z, .5 * max(0, sin(y * 1.7 + 2.4 * noise(x * .3, 1, z * .3))) ** 3)


tronco = casca(m, "tronco", [elip(13.5, 5.6, 4.2), elip(16, 7, 5), elip(20, 7.2, 5.2), elip(25, 8, 5.4), elip(29, 7.6, 5)], cor_tronco)


def cor_gola(x, y, z, f):
    if f == "dentro":
        return DENTRO
    a = (math.atan2(z, x) / (2 * pi) * 12) % 1                 # parafusos em volta
    if y < 29.4 and math.hypot((a - .5) * 4, y - 28.4) < .7:
        return latao(x, y, z)
    return cobre(x, y, z)


tronco += casca(m, "gola", [elip(27, 9, 6.6), elip(29.6, 8.8, 6.4), elip(31.4, 6.4, 5.6), elip(32.8, 5.2, 5.2)], cor_gola)
FONTE = {"0": "757557", "1": "262227", "7": "711222"}
DIG = {"0": ["111", "101", "101", "101", "111"], "1": ["010", "110", "010", "010", "111"], "7": ["111", "001", "010", "010", "010"]}


def cor_placa(x, y, z, f):                                     # placa de identificacao: 017
    if f != "north":
        return latao(x, y, z)
    c = mix((150, 122, 62), (206, 180, 108), noise(x * .8, y * .8, 2))
    px, py = math.floor((3 - x) * 3), math.floor((25.5 - y) * 3)     # 18 x 9 pixels
    if px in (0, 17) or py in (0, 8):
        return mix(c, (60, 44, 24), .6)
    for i, d in enumerate("017"):
        u, v = px - 3 - i * 4, py - 2
        if 0 <= u < 3 and 0 <= v < 5 and DIG[d][v][u] == "1":
            return (34, 24, 16)
    return mix(c, (74, 146, 126), .6) if noise(x * .7, y * .7, 5) > .7 else c


tronco.append(m.cube("placa", -3, 22.5, -7, 6, 3, 1, cor_placa))
tronco.append(m.cube("peso_costas", -4, 19, 4.6, 8, 8, 2, lambda x, y, z, f: chumbo(x, y, z), infl=-.1))
for s in (1, -1):
    tronco.append(m.cube("alca", s * 5 - 1, 18, -6, 2, 11, 1, lambda x, y, z, f: mix((40, 26, 18), (70, 46, 30), noise(x * 2, y, z))))

# capacete
HC = (0, 38.2, 0)
cab = esfera(m, "capacete", HC, (6.8, 7, 6.8), face(cobre), 12, 8)
cab += casca(m, "anel", [elip(31.8, 5.9, 5.9), elip(33.4, 5.9, 5.9), elip(33.5, 5, 5)], face(latao))


def janela(nome, d, r, rosto=False):
    """vigia redonda na direcao d, com aro, vidro escuro e grade."""
    d = _u = tuple(k / math.sqrt(sum(q * q for q in d)) for k in d)
    a = (d[2], 0, -d[0]) if abs(d[1]) < .9 else (1, 0, 0)
    L = math.sqrt(sum(q * q for q in a)); a = tuple(k / L for k in a)
    b = (d[1] * a[2] - d[2] * a[1], d[2] * a[0] - d[0] * a[2], d[0] * a[1] - d[1] * a[0])
    if b[1] < 0:
        b = tuple(-k for k in b)
    an = lambda dist, ra: [tuple(HC[k] + d[k] * dist + a[k] * ra * cos(2 * pi * i / 10) + b[k] * ra * sin(2 * pi * i / 10) for k in range(3)) for i in range(10)]

    def f(x, y, z, fc):
        if fc == "dentro":
            return DENTRO
        q = (x - HC[0], y - HC[1], z - HC[2])
        u, v = sum(q[k] * a[k] for k in range(3)), sum(q[k] * b[k] for k in range(3))
        ra = math.hypot(u, v)
        if ra > r * .8:
            return latao(x, y, z)
        if rosto:                                              # vidro preto: nao se ve ninguem
            return mix((4, 5, 7), (34, 46, 50), max(0, 1 - math.hypot(u + 1.1, v - 1.3) / 1.1) * .8)
        return mix((8, 14, 16), (44, 70, 72), max(0, (u + v) / r) * .6)
    pc = casca(m, nome, [an(5.6, r), an(7.6, r), an(8, r * .8)], f)
    pc += casca(m, nome, [an(7.2, r * .84), an(7.7, .1)], f)   # vidro levemente abaulado
    if not rosto:                                              # grade de protecao nas laterais
        pc += [c for j in (-1, 1) for c in cadeia(m, nome + "_grade", [tuple(HC[k] + d[k] * 7.7 + a[k] * j * r * .33 + b[k] * h for k in range(3)) for h in (-r * .85, r * .85)],
                                                  [.3, .3], lambda s, g, x, y, z, fc: latao(x, y, z), 1, 4, d)["children"]]
    return pc


cab += janela("vigia_frente", (0, -.03, -1), 3.5, True)
cab += janela("vigia_dir", (-1, .05, -.25), 2.8) + janela("vigia_esq", (1, .05, -.25), 2.8) + janela("vigia_topo", (0, .72, -.7), 2.2)
cab += cadeia(m, "valvula", [(-3.4, 37, 5.4), (-4.4, 37, 7.6)], [1.3, 1.5], lambda s, a, x, y, z, f: latao(x, y, z), 1, 6)["children"]


def cor_mang(s, a, x, y, z, f):
    if f == "dentro":
        return DENTRO
    c = mix((34, 30, 28), (70, 62, 52), noise(x * .6, y * .6, z * .6))
    c = mix(c, (14, 12, 12), .6) if (s % 1.6) < .5 else c
    if s > 37 + 3 * noise(a * 2 + 9, 2, 2):
        return None                                            # rasgada na ponta
    return mix(c, (58, 88, 52), max(0, fbm(x * .2, y * .2, z * .2) - .46) * 3.5)


pm = [(2, 39, 5.8), (2.6, 41, 9.5), (3.4, 41, 13), (4.4, 38, 16), (5, 33, 17.5), (5.2, 27, 17.6), (4.6, 21, 18.6), (3.4, 16, 20.6), (2, 12, 23)]
mang = cadeia(m, "mangueira", pm, [1.2] * 9, cor_mang, 2, 6, (1, 0, 0))
b_cab = m.bone("cabeca", (0, 32, 0), cab + [mang])


def alga(o, h, sem):
    return m.cube("alga", o[0] - 2, o[1] - h, o[2] - .5, 4, h, 1, lambda x, y, z, f:
                  mix((38, 62, 34), (86, 112, 56), noise(x * 1.5, y * .3, sem)) if f in ("north", "south") and
                  abs(x - o[0] - 1.1 * sin((o[1] - y) * .7 + sem)) < .8 * (1 - (o[1] - y) / h) + .15 else None, origin=o)


tronco += [alga((6.4, 29, -6.6), 9, 1), alga((-7.4, 28.4, -5.6), 6, 2.6), alga((-3, 30, 6.8), 11, 4)]

# bracos e pernas
manga = lambda s, a, x, y, z, f: DENTRO if f == "dentro" else lona(x, y, z, .55 * max(0, sin(s * 2.1 + 1.6 * noise(a, s * .3, 2))) ** 3)
couro = lambda x, y, z: mix((40, 26, 20), (88, 58, 38), fbm(x * .5, y * .5, z * .5))
partes = []
for s, l in ((1, "esq"), (-1, "dir")):
    mao = casca(m, "punho", [elip2 for elip2 in [[(s * 12.2 + r * cos(2 * pi * i / 8), y, -1.8 + r * sin(2 * pi * i / 8)) for i in range(8)]
                                                 for y, r in ((14.6, 3.1), (13.2, 3.1), (13, 2.2))]], face(latao))
    mao += esfera(m, "luva", (s * 12.4, 11, -2.2), (2, 2.8, 2.5), face(couro), 8, 5)
    dedos = []
    for j in range(3):
        dedos += cadeia(m, "dedo", [(s * 12.6, 9.6, -4 + j * 1.5), (s * 12.8, 7.6, -4.4 + j * 1.6), (s * 12, 5.8, -4.2 + j * 1.5)], [.95, .85, .5],
                        lambda q, a, x, y, z, f: DENTRO if f == "dentro" else couro(x, y, z), 2, 5, (1, 0, 0))["children"]
    dedos += cadeia(m, "polegar", [(s * 11.4, 11.4, -4), (s * 10.6, 9.6, -5.6), (s * 10.6, 8.4, -5.8)], [.95, .8, .5],
                    lambda q, a, x, y, z, f: DENTRO if f == "dentro" else couro(x, y, z), 2, 5, (1, 0, 0))["children"]
    mao.append(m.bone(f"dedos_{l}", (s * 12.4, 9.8, -2.5), dedos))
    partes.append(cadeia(m, f"braco_{l}", [(s * 7.4, 28, 0), (s * 9.8, 25, 0), (s * 11.2, 21, 0), (s * 12, 17.6, -.8), (s * 12.2, 14, -1.8)],
                         [3.4, 3.5, 3.1, 3.2, 2.7], manga, 2, 8, (0, 0, -1), {1: mao}))
    bota = casca(m, "bota", [[(s * 5 + w * cos(2 * pi * i / 10), max(.9, yc + h * sin(2 * pi * i / 10)), z) for i in range(10)]
                             for z, w, yc, h in ((3.6, .4, 2, .4), (3.2, 2.7, 2.6, 2.6), (0, 3.1, 3, 3), (-4, 3.2, 2.4, 2.3), (-6.6, 2.7, 2, 1.7), (-7.8, .5, 1.6, .5))],
                 lambda x, y, z, f: DENTRO if f == "dentro" else latao(x, y, z) if z < -4.6 else couro(x, y, z))
    bota.append(m.cube("sola", s * 5 - 3, 0, -8, 6, 1, 12, lambda x, y, z, f, s=s: chumbo(x, y, z)
                       if ((x - s * 5) / 3.1) ** 2 < 1 - max(0, abs(z + 2) - 3) ** 2 / 12 else None))
    partes.append(cadeia(m, f"perna_{l}", [(s * 3.8, 16, 0), (s * 4.4, 12.5, -.2), (s * 4.7, 9.4, -.6), (s * 4.9, 6.4, 0), (s * 5, 3.4, .4)],
                         [4, 3.9, 3.4, 3.6, 2.9], manga, 2, 8, (0, 0, -1), {1: [m.bone(f"pe_{l}", (s * 5, 3.4, .4), bota)]}))
b_tronco = m.bone("tronco", (0, 15, 0), tronco + [b_cab] + [p for p in partes if p["name"].startswith("braco")])
raiz = m.raiz(m.bone("mergulhador", (0, 0, 0), [b_tronco] + [p for p in partes if p["name"].startswith("perna")]))

# X+ leva braco/perna para a frente; joelho dobra com X-
T = 7
m.rot("parado", T, "tronco", lambda p: (-3 + 1.4 * sin(W(p)), 1.5 * sin(W(p) + 1), 1.4 * cos(W(p))))
m.rot("parado", T, "cabeca", lambda p: (-9 + 1.5 * sin(W(p) - .7), 0, 5 + 1.5 * sin(W(p))))
for s, l in ((1, "esq"), (-1, "dir")):
    m.rot("parado", T, f"braco_{l}1", lambda p: (3 + 3 * sin(W(p) + s), 0, s * (3 + 2 * sin(W(p)))))
    m.rot("parado", T, f"braco_{l}2", lambda p: (8 + 3 * sin(W(p) + s - .6), 0, 0))
for j in range(1, 5):
    for an, t in (("parado", T), ("andar", 2.4)):
        m.rot(an, t, f"mangueira{j}", lambda p: (3 * sin(W(p) - j * .7), 0, 4 * sin(W(p) - j * .7 + 1)))
A = 2.4
m.pos("andar", A, "mergulhador", lambda p: (0, .7 * abs(sin(W(p))) - .5, 0), 12)
m.rot("andar", A, "tronco", lambda p: (-9 + 2 * sin(2 * W(p)), 5 * sin(W(p)), 4 * sin(W(p))), 12)
m.rot("andar", A, "cabeca", lambda p: (4, -4 * sin(W(p)), -3 * sin(W(p))), 12)
for s, l in ((1, "esq"), (-1, "dir")):
    m.rot("andar", A, f"perna_{l}1", lambda p: (4 + 21 * s * sin(W(p)), 0, 0), 12)
    m.rot("andar", A, f"perna_{l}2", lambda p: (-8 - 26 * max(0, s * cos(W(p))), 0, 0), 12)
    m.rot("andar", A, f"pe_{l}", lambda p: (4 - 8 * s * sin(W(p)), 0, 0), 12)
    m.rot("andar", A, f"braco_{l}1", lambda p: (12 - 14 * s * sin(W(p)), 0, s * 5), 12)
    m.rot("andar", A, f"braco_{l}2", lambda p: (20 - 6 * s * sin(W(p)), 0, 0), 12)
m.rot("encarar", 3, "cabeca", lambda p: (lerp(-9, 5, curva([(0, 0), (.6, 1)], p)), 0, lerp(5, -13, curva([(.25, 0), (1, 1)], p))), 10, True)
m.rot("encarar", 3, "tronco", lambda p: (-3, 0, 0), 2, True)
m.uma_vez("encarar", "hold")
G = 1.4
pega = [(0, 0), (.35, .75), (.5, 1), (.75, 1), (1, 0)]
m.pos("agarrar", G, "mergulhador", lambda p: (0, 0, -9 * curva(pega, p)), 12)
m.rot("agarrar", G, "tronco", lambda p: (-3 - 14 * curva(pega, p), 0, 0), 12)
m.rot("agarrar", G, "cabeca", lambda p: (-9 + 26 * curva(pega, p), 0, 5 * (1 - curva(pega, p))), 12)
for s, l in ((1, "esq"), (-1, "dir")):
    m.rot("agarrar", G, f"braco_{l}1", lambda p: (3 + 92 * curva(pega, p), s * 10 * curva(pega, p), 0), 12)
    m.rot("agarrar", G, f"braco_{l}2", lambda p: (8 + 10 * sin(pi * p), 0, 0), 12)
    m.rot("agarrar", G, f"dedos_{l}", lambda p: (34 * curva([(0, 0), (.3, -.5), (.5, 1), (.75, 1), (1, 0)], p), 0, 0), 12)
m.uma_vez("agarrar")
# pose da missao: sentado, largado, sem vida. So a mangueira e a cabeca balancam com a agua.
S = 8
m.pos("sentado", S, "mergulhador", lambda p: (0, -12, 0), 1)
m.rot("sentado", S, "tronco", lambda p: (13, 0, -11), 1)
m.rot("sentado", S, "cabeca", lambda p: (-34 + .8 * sin(W(p)), 6, -13 + sin(W(p) + 1)))
m.rot("sentado", S, "perna_esq1", lambda p: (86, 17, 0), 1)
m.rot("sentado", S, "perna_esq2", lambda p: (2, 0, 0), 1)
m.rot("sentado", S, "pe_esq", lambda p: (-12, 0, 0), 1)
m.rot("sentado", S, "perna_dir1", lambda p: (122, -12, 0), 1)
m.rot("sentado", S, "perna_dir2", lambda p: (-78, 0, 0), 1)
m.rot("sentado", S, "pe_dir", lambda p: (-44, 0, 0), 1)
m.rot("sentado", S, "braco_esq1", lambda p: (-4, 0, 42), 1)
m.rot("sentado", S, "braco_esq2", lambda p: (8, 0, 8), 1)
m.rot("sentado", S, "braco_dir1", lambda p: (6, 0, -4), 1)
m.rot("sentado", S, "braco_dir2", lambda p: (24, 0, 10), 1)
for j in range(1, 5):
    m.rot("sentado", S, f"mangueira{j}", lambda p: ((4, 6, 4, 2)[j - 1] + 1.6 * sin(W(p) - j * .7), 0, 2 * sin(W(p) - j * .7 + 1)))
m.salvar([raiz])
