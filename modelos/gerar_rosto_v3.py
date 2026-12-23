"""Rosto gigante, versao 3, com cabelo que flutua: rosto_v3.bbmodel + .png. Frente = -Z; so a frente existe.
Feito para ser lido de longe: pele quase branca, orbitas e boca pretas, olhos pequenos e claros, cabelo molhado.
Ossos usados pelo jogo: olho_e, olho_d (seguem o jogador) e mandibula (a boca se abre aos poucos),
mecha_N_a > mecha_N_b > mecha_N_c (cada mecha de cabelo, da raiz a ponta)."""
import math
from base_modelo import Modelo, fbm, mix, noise
from formas import curva

m = Modelo("rosto_v3", tw=1024, res=2, seed=23)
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
    s = 1 if x > 0 else -1
    raio, ang = sqrt(orbita(x, y)), math.atan2(y - OY, a - OX)
    if 1 < raio < 2.5:                                                                    # veias pretas saindo dos olhos
        v = abs(noise(math.cos(ang) * 3.4 + 7, math.sin(ang) * 3.4 + s * 5, raio * .7) - .5)
        lim = .045 * (2.5 - raio)
        if v < lim:
            c = mix(c, (22, 14, 30), .85 * (1 - v / lim) ** .6)
    for yr in (84, 89, 94.5):                                                             # rugas de raiva na testa
        c = mix(c, (30, 30, 34), .55 * exp(-((y - yr - 2.2 * math.sin(a * .28) + a * .12) / .7) ** 2) * (a < 20))
    c = mix(c, (30, 24, 30), .7 * exp(-((a - 3.6 - (y - 74) * .12) / .8) ** 2) * (72 < y < 86))
    if a > 17 and 28 < y < 54:                                                            # pele repuxada na bochecha
        c = mix(c, (34, 22, 28), .5 * max(0, noise(x * .15, (y + a * .8) * .9, 4) - .5) * 2)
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
for y in range(2, 56, 3):                        # fundo da garganta em faixas, para nao aparecer canto quadrado com a boca aberta
    l = round(min(curva(LARG, y) - 3, BX - 1))
    cabeca.append(m.cube("garganta", -l, y, -9, 2 * l, 3, 1, preto))
carne = lambda x, y, z, f: mix((92, 26, 26), (30, 8, 12), noise(x * 1.5, y * .35, z))
for s in (1, -1):                                # tendoes que seguram a mandibula: escondidos com a boca fechada, esticados com ela aberta
    for x, larg in ((18.5, 1), (20, 1), (21.5, 2), (24, 1)):
        y0 = next(y for y in range(20, 50) if curva(LARG, y) > x + larg + .5)
        cabeca.append(m.cube("garganta", s * x - larg / 2, y0, -8 - (x % 2) * .5, larg, 50 - y0, 1, carne))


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
    x += 2.5


for k in range(13):                              # segunda fileira de dentes, la dentro da boca
    x = -15 + 2.5 * k + m.rng.uniform(-.4, .4)
    y0 = cima(x) + 1
    h = m.rng.randint(5, 9)
    cabeca.append(m.cube("dente", x - .5, y0 - h, -12, 1, h, 1, lambda px, py, pz, f: (112, 92, 78), rot=(0, 0, m.rng.uniform(-9, 9)), origin=(x, y0, -12)))


def olho(s):
    cx, cy, cz = s * OX, OY + (1 if s > 0 else 0), -14
    raio = 5.4 if s > 0 else 4.4

    def cor(x, y, z, f):
        r = sqrt((x - cx) ** 2 + (y - cy) ** 2)
        if r < 1.05:
            return (0, 0, 0)
        c = mix((255, 255, 246), (176, 176, 160), (r / raio) ** 4)
        v = abs(noise(math.atan2(y - cy, x - cx) * 3 + s * 4, r * .4, 3) - .5)            # olho injetado
        return mix(c, (170, 34, 30), .8 * (1 - v / .05) * min(1, max(0, r - 1.6) / 2)) if v < .05 else c
    n = math.ceil(raio)
    cel = {(i, j): max(1, round(sqrt(raio ** 2 - q))) for i in range(-n, n) for j in range(-n, n) if (q := (i + .5) ** 2 + (j + .5) ** 2) < raio ** 2}
    return m.bone("olho_e" if s > 0 else "olho_d", (cx, cy, cz),
                  [m.cube("globo", cx + i, cy + j, cz - v, li, lj, min(v, 3), cor) for i, j, li, lj, v in junta(cel)])


# ------------------------------------------------------------ cabelo: mechas compridas que abrem e flutuam em volta da cabeca
FIO = (9, 11, 14)


def cor_fio(k):
    def cor(x, y, z, f):
        n = noise(x * 1.9 + k, y * .06, k * 3.1)
        c = mix((5, 6, 9), (30, 36, 42), n * .9)
        if noise(x * 2.6, y * .035, k + 9) > .72:                                          # brilho de molhado, em riscos
            c = mix(c, (104, 122, 130), .55)
        return mix(c, (2, 3, 4), .5) if f in ("east", "west") else c
    return cor


def mecha(n, x0, y0, z0, comp, abre, onda, fios, larg):
    """n = numero; sai de (x0, y0) e desce 'comp', abrindo 'abre' para o lado e ondulando; 3 ossos encadeados"""
    SEG, partes, juntas = 6, [[], [], []], []

    def eixo(p):
        return (x0 + abre * p ** 1.7 + onda * math.sin(p * 5.2 + n) * p, y0 - comp * p, z0 + 7 * p * math.sin(n * 1.7))
    for i in (0, 2, 4):
        juntas.append(eixo(i / SEG))
    for k in range(fios):
        lado = (k - (fios - 1) / 2) / max(1, (fios - 1) / 2)
        curto = 1 - .32 * abs(lado) * m.rng.random() - .12 * m.rng.random()
        fase, dz = m.rng.uniform(0, 6), m.rng.uniform(-2.5, 2.5)

        def ponto(p):
            x, y, z = eixo(p * curto)
            junto = 1 - .75 * p ** 1.4                                                    # os fios se juntam na ponta
            return x + lado * larg * junto + 1.3 * math.sin(p * 7 + fase) * p, y, z + dz * junto
        for i in range(SEG):
            (ax, ay, az), (bx, by, bz) = ponto(i / SEG), ponto((i + 1) / SEG)
            L = math.hypot(bx - ax, by - ay)
            w = 3 if i < 2 else 2 if i < 5 else 1
            giro = math.degrees(math.atan2(bx - ax, ay - by))
            partes[i // 2].append(m.cube("fio", ax - w / 2, ay - L - .8, (az + bz) / 2 - 1, w, L + 1.4, 2 if i < 4 else 1, cor_fio(k % 5),
                                         rot=(0, 0, giro) if abs(giro) > 2 else None, origin=(ax, ay, az), share=f"fio{k % 5}{i // 2}"))
    c = m.bone(f"mecha_{n}_c", juntas[2], partes[2])
    b = m.bone(f"mecha_{n}_b", juntas[1], partes[1] + [c])
    return m.bone(f"mecha_{n}_a", juntas[0], partes[0] + [b])


mechas = []
for lado in (1, -1):
    for i, (x0, y0, z0, comp, abre, onda, fios, larg) in enumerate((
            (30, 84, -6, 132, 40, 7, 6, 5), (31, 74, -10, 120, 24, 6, 6, 5), (27, 98, -9, 150, 58, 9, 6, 5), (20, 108, -11, 118, 66, 8, 5, 4),
            (28, 92, -15, 128, 9, 5, 6, 4.5), (24, 101, -18, 104, 5, 4, 5, 3.5))):
        n = len(mechas)
        mechas.append(mecha(n, lado * x0, y0, z0, comp * m.rng.uniform(.9, 1.1), lado * abre * m.rng.uniform(.85, 1.15), onda, fios, larg))
mechas.append(mecha(12, 5, 113, -36, 86, 12, 2, 3, 2.2))         # mecha fina caida por cima do rosto, ao lado do nariz


def raiz_cabelo(x, y0, y1, larg, k):                              # cabelo colado na cabeca, repartido no meio
    y, ids = y0, []
    while y > y1:
        h = min(8, y - y1)
        px = x + (1 if x > 0 else -1) * (y0 - y) * .22
        z = max(alto(px, y - h), alto(px, y - h / 2), alto(px, y), 7) + 1.2
        ids.append(m.cube("cabelo", px - larg / 2, y - h, -z, larg, h + 1, 4, cor_fio(k % 5)))
        y -= h
    return ids


for k in range(30):
    x = -29 + 2 * k
    y0 = min(115, next((y for y in range(116, 60, -1) if curva(LARG, y) > abs(x)), 84) + 1)
    a = abs(x)
    fim = 101 - a * .55 - m.rng.uniform(0, 9) if a < 20 else 80 - m.rng.uniform(0, 10)
    cabeca += raiz_cabelo(x, y0, fim, 3 if k % 3 else 2, k)
for i in range(9):                                                # pescoco comprido que some no escuro
    w = 17 - i * .5
    cabeca.append(m.cube("pescoco", -w / 2 + 2 * math.sin(i * .7), 6 - 9 * i, -7, w, 9, 6,
                         lambda x, y, z, f, i=i: mix((78, 88, 88), (4, 7, 10), min(1, .25 + i * .1 + .35 * abs(math.sin(x * 1.1)) + (.3 if (y % 9) < 1.5 else 0)))))
boca = m.bone("mandibula", (0, 44, -8), mand)
nome_de = {c["id"]: c["name"] for c in m.cubes}
partes = []                                      # grupos de ate 300 cubos: o compilador do Java nao aguenta uma lista maior
for grupo in ("pele", "dente", "cabelo", "pescoco", "orbita", "garganta"):
    ids = [i for i in cabeca if nome_de[i] == grupo]
    partes += [m.bone(f"{grupo}_{n // 300 + 1}", (0, 56, 0), ids[n:n + 300]) for n in range(0, len(ids), 300)]
raiz = m.bone("rosto", (0, 56, 0), partes + mechas + [boca, olho(1), olho(-1)])
m.key("abrir", 8, boca, "position", lambda p: (0, -18 * (.5 - .5 * math.cos(2 * math.pi * p)), 0), 12)
for b in raiz["children"][-2:]:
    m.key("abrir", 8, b, "rotation", lambda p: (0, 22 * math.sin(2 * math.pi * p), 0), 12)
for n, a in enumerate(mechas):                     # o mesmo balanco que o jogo faz
    b = next(q for q in a["children"] if isinstance(q, dict))
    c = next(q for q in b["children"] if isinstance(q, dict))
    for o, amp, atraso in ((a, 3, 0), (b, 6, .9), (c, 10, 1.8)):
        m.key("abrir", 8, o, "rotation", lambda p: (0, 0, amp * math.sin(2 * math.pi * p + n * 1.3 - atraso)), 8)
m.salvar([raiz])