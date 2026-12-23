"""Rosto gigante, versao medonha: rosto_v2.bbmodel + .png. Frente = -Z; so a frente existe.
Feito para ser lido de longe: pele quase branca, orbitas e boca pretas, olhos pequenos e claros, cabelo molhado.
Ossos usados pelo jogo: olho_e, olho_d (seguem o jogador) e mandibula (a boca se abre aos poucos)."""
import math
from base_modelo import Modelo, fbm, mix, noise
from formas import curva

m = Modelo("rosto_v2", tw=1024, res=2, seed=23)
exp, sqrt = math.exp, math.sqrt
ALT = 116
LARG = [(0, 5), (4, 10), (10, 14), (20, 18), (32, 22), (46, 26), (58, 30), (72, 31), (88, 31), (100, 26), (110, 16), (116, 5)]
PERF = [(0, 16), (6, 25), (16, 27), (30, 29), (46, 30), (62, 30), (76, 33), (90, 32), (102, 25), (110, 16), (116, 6)]
OX, OY = 13, 66
BX = 20.5                                        # canto da boca


def g(x, y, cx, cy, lx, ly):
    return exp(-((x - cx) / lx) ** 2 - ((y - cy) / ly) ** 2)


def cima(x):                                     # borda de cima da boca: rasga ate a bochecha
    return 35 + 13 * min(1, abs(x) / BX) ** 2.1 + .8 * math.sin(x * 1.1)


def baixo(x):
    return 25 + 22.5 * min(1, abs(x) / BX) ** 2.1 + .6 * math.sin(x * .9 + 2)


def orbita(x, y):                                # < 1 = buraco; caida para fora, uma maior que a outra
    s = 1 if x > 0 else -1
    dx, dy = abs(x) - OX, y - OY - (1.5 if s > 0 else 0)
    dy += dx * .3
    rx, ry = (9.8, 9.6) if s > 0 else (9, 8.4)
    return (dx / rx) ** 2 + (dy / (ry if dy > 0 else ry * 1.15)) ** 2


def nariz(x, y):                                 # duas fendas no lugar das narinas
    return ((abs(x) - 2.6 - (52 - y) * .12) / 1.5) ** 2 + ((y - 51) / 4.2) ** 2


def buraco(x, y):
    return orbita(x, y) < 1 or nariz(x, y) < 1 or (abs(x) < BX and baixo(x) < y < cima(x))


def alto(x, y):
    lw = curva(LARG, min(ALT, max(0, y)))
    u = abs(x) / lw
    if u >= 1 or y < 0 or y > ALT:
        return 0
    h = curva(PERF, y) * (1 - u ** 2.4) ** .55
    a = abs(x)
    h += 5 * g(a, y, 0, 58, 3.2, 9)              # osso do nariz, quase sem nariz
    h += 5 * g(a, y, 13, 78, 12, 3.5)            # sobrancelha ossuda
    h -= 5 * g(a, y, OX, OY, 12, 11)
    h += 5 * g(a, y, 22, 54, 6, 4)               # maca saltada
    h -= 9 * g(a, y, 21, 34, 5, 10)              # bochecha funda
    h += 2.5 * exp(-((y - cima(x) - 1.5) / 1.8) ** 2) * (a < BX) + 3 * exp(-((y - baixo(x) + 1.5) / 1.8) ** 2) * (a < BX)
    h += 6 * g(x, y, 0, 7, 6, 5)                 # queixo pontudo
    h -= 4 * g(a, y, 28, 80, 5, 10)              # tempora
    h -= 2.5 * exp(-((a - 1.5) / 1.6) ** 2) * (84 < y < 104)                             # sulco na testa
    return max(0, h)


PELE, CLARA, SOMBRA, FUNDO = (176, 186, 178), (232, 238, 226), (30, 42, 46), (5, 10, 14)
memo = {}


def ah(x, y):
    k = (round(x), round(y))
    if k not in memo:
        memo[k] = alto(*k)
    return memo[k]


def pele(x, y, z, f):
    a = abs(x)
    gx, gy = (ah(x + 1, y) - ah(x - 1, y)) / 2, (ah(x, y + 1) - ah(x, y - 1)) / 2
    luz = (1 - gy * .7 + gx * .1) / sqrt(1 + gx * gx + gy * gy)
    volta = sum(ah(x + i, y + j) for i, j in ((6, 0), (-6, 0), (0, 6), (0, -6), (4, 4), (-4, 4), (4, -4), (-4, -4))) / 8
    luz += max(-.7, min(.25, (ah(x, y) - volta) * .07))
    n = fbm(x * .1, y * .1, 3)
    c = mix(PELE, CLARA, luz * .9 - .1 + (n - .5) * .4)
    c = mix(SOMBRA, c, .05 + luz)
    c = mix(c, (74, 86, 78), max(0, n - .55) * 2)
    r = abs(noise(x * .22, y * .1 + 3, 2) - .5)                                          # pele rasgando
    if r < .016:
        c = mix(c, (20, 14, 18), .75 * (1 - r / .016))
    c = mix(c, (6, 5, 8), exp(-max(0, orbita(x, y) - 1) * 1.6))                          # preto em volta dos olhos
    c = mix(c, (6, 5, 8), .9 * exp(-max(0, nariz(x, y) - 1) * .8))
    if y < OY:                                                                            # escorre preto dos olhos
        t = OY - y
        for k, (px, comp, gros) in enumerate(((8, 26, 1.1), (12, 46, 1.9), (15.5, 34, 1.3), (19, 20, 1))):
            q = px + 1.1 * math.sin(y * .16 + k * 2 + (x > 0) * 1.7)
            comp *= .75 if x > 0 and k % 2 else 1
            if t < comp:
                c = mix(c, (8, 6, 10), .95 * max(0, 1 - (abs(a - q) / (gros * (1.25 - .7 * t / comp))) ** 4) if abs(a - q) < gros * 1.4 else 0)
    if a < BX + 3:                                                                        # labio podre e rugas presas na boca
        d = min(abs(y - cima(x)), abs(y - baixo(x)))
        c = mix(c, (38, 16, 20), .95 * exp(-(d / 1.8) ** 2))
        if d < 9 and noise(x * 1.3, 0, 5) < .36:
            c = mix(c, (24, 20, 24), .6 * (1 - d / 9))
    lw = curva(LARG, min(ALT, max(0, y)))
    c = mix(c, FUNDO, min(1, max((a / lw) ** 6, max(0, (4 - y) / 6))))
    return mix(c, (0, 0, 0), (noise(x * 1.7, y * 1.7, 1) - .5) * .25)


def junta(cel):
    feito, r = set(), []
    for i, j in sorted(cel, key=lambda k: (k[1], k[0])):
        if (i, j) in feito:
            continue
        v, li, lj = cel[i, j], 1, 1
        while cel.get((i + li, j)) == v and (i + li, j) not in feito:
            li += 1
        while all(cel.get((i + q, j + lj)) == v and (i + q, j + lj) not in feito for q in range(li)):
            lj += 1
        feito.update((i + p, j + q) for p in range(li) for q in range(lj))
        r.append((i, j, li, lj, v))
    return r


C = 2
topo, queixo = {}, {}
for j in range(ALT // C):
    for i in range(-16, 16):
        x, y = (i + .5) * C, (j + .5) * C
        if abs(x) < curva(LARG, y) and not buraco(x, y):
            (queixo if y < (cima(x) + baixo(x)) / 2 and y < 47 else topo)[i, j] = max(1, round(alto(x, y)))
tudo = {**topo, **queixo}


def placas(cel):
    r = []
    for i, j, li, lj, v in junta(cel):
        viz = [tudo.get((p, q), 12 if abs(p * C) < 24 and 20 < q * C < 80 else 0) for p in range(i - 1, i + li + 1) for q in range(j - 1, j + lj + 1)]
        r.append(m.cube("pele", i * C, j * C, -v, li * C, lj * C, max(2, min(v, v - min(viz) + 1)), pele))
    return r


preto = lambda x, y, z, f: (3, 2, 4)
cabeca, mand = placas(topo), placas(queixo)
for s in (1, -1):
    cabeca.append(m.cube("orbita", s * OX - 11, OY - 13, -11, 22, 25, 1, preto))
cabeca += [m.cube("garganta", -22, 30, -9, 44, 26, 1, preto), m.cube("garganta", -14, 9, -9, 28, 21, 1, preto)]


def dente(x, y0, comp, para_cima, larg):
    """dente comprido e torto, que afina na ponta"""
    ids, z = [], -max(14, alto(x, y0 + (-3 if para_cima else 3)) - 2)
    cor = lambda px, py, pz, f: mix((226, 218, 184), (58, 36, 30), max(0, 1 - abs(py - y0) / (comp * .55)) + .35 * noise(px, py * .5, 3))
    rot = m.rng.uniform(-7, 7)
    y, partes = y0, ((.55, larg), (.45, max(1, larg - 1)))
    for q, l in partes:
        h = max(2, round(comp * q))
        ids.append(m.cube("dente", x - l / 2, y if para_cima else y - h, z, l, h, 2, cor, rot=(0, 0, rot), origin=(x, y0, z)))
        y += h if para_cima else -h
    return ids


x = -18.5
while x <= 18.6:
    vao = cima(x) - baixo(x)
    if m.rng.random() > .08:
        cabeca += dente(x, cima(x) + 1.5, max(4, vao * m.rng.uniform(.6, 1.05) + 2), False, 2 if m.rng.random() < .6 else 3)
    if m.rng.random() > .12:
        mand += dente(x + 1.2, baixo(x + 1.2) - 1.5, max(4, vao * m.rng.uniform(.45, .85) + 2), True, 2)
    x += 2.9


def olho(s):
    cx, cy, cz = s * OX, OY + (1 if s > 0 else 0), -14
    raio = 4.6 if s > 0 else 4

    def cor(x, y, z, f):
        r = sqrt((x - cx) ** 2 + (y - cy) ** 2)
        if r < 1.05:
            return (0, 0, 0)
        return mix((255, 255, 246), (196, 200, 186), (r / raio) ** 4)
    n = math.ceil(raio)
    cel = {(i, j): max(1, round(sqrt(raio ** 2 - q))) for i in range(-n, n) for j in range(-n, n) if (q := (i + .5) ** 2 + (j + .5) ** 2) < raio ** 2}
    return m.bone("olho_e" if s > 0 else "olho_d", (cx, cy, cz),
                  [m.cube("globo", cx + i, cy + j, cz - v, li, lj, min(v, 3), cor) for i, j, li, lj, v in junta(cel)])


def cabelo(x, y0, y1, larg, fase):               # mecha molhada colada no rosto; abaixo dele, cai solta
    y, ids, z = y0, [], 0
    cor = lambda px, py, pz, f: mix((7, 9, 12), (42, 50, 54), max(0, noise(px * 1.6, py * .07, fase) - .45) * 1.2)
    while y > y1:
        h = min(7, y - y1)
        px = x + 1.6 * math.sin(y * .07 + fase) * (y0 - y) / 40
        z = max(alto(px, y - h / 2), alto(px, y), alto(px, y - h), z - 5, 8) + 1
        l = larg if y - y1 > 14 else max(1, larg - 1)
        ids.append(m.cube("cabelo", px - l / 2, y - h, -z, l, h + 1, 3, cor))
        y -= h
    return ids


for k in range(34):
    lado = 1 if k % 2 else -1
    a = 14 + 18 * (k // 2) / 16 + m.rng.uniform(-1, 1)
    y0 = next((y for y in range(114, 60, -1) if curva(LARG, y) > a), 86)
    cabeca += cabelo(lado * a, y0, (84 - m.rng.uniform(0, 8)) if a < 23.5 else m.rng.uniform(-26, 30), m.rng.choice((2, 3, 3)), k)
for k in range(13):                              # franja rala e falhada no alto da testa
    cabeca += cabelo(-13 + k * 2.2, 113, m.rng.uniform(82, 104), m.rng.choice((1, 2, 3)), 50 + k)
cabeca += cabelo(4.5, 112, 38, 2, 71) + cabelo(-22, 108, 40, 2, 72)

boca = m.bone("mandibula", (0, 44, -8), mand)
nome_de = {c["id"]: c["name"] for c in m.cubes}
partes = []                                      # grupos de ate 300 cubos: o compilador do Java nao aguenta uma lista maior
for grupo in ("pele", "dente", "cabelo", "orbita", "garganta"):
    ids = [i for i in cabeca if nome_de[i] == grupo]
    partes += [m.bone(f"{grupo}_{n // 300 + 1}", (0, 56, 0), ids[n:n + 300]) for n in range(0, len(ids), 300)]
raiz = m.bone("rosto", (0, 56, 0), partes + [boca, olho(1), olho(-1)])
m.key("abrir", 8, boca, "position", lambda p: (0, -13 * (.5 - .5 * math.cos(2 * math.pi * p)), 0), 12)
for b in raiz["children"][-2:]:
    m.key("abrir", 8, b, "rotation", lambda p: (0, 22 * math.sin(2 * math.pi * p), 0), 12)
m.salvar([raiz])