"""Rosto humanoide gigante que observa o jogador: rosto.bbmodel + .png. Frente = -Z. So a frente existe: ele esta sempre virado para quem olha.
Ossos usados pelo jogo: olho_e, olho_d (giram para seguir o jogador) e palpebra_e, palpebra_d (fecham quando ele pisca)."""
import math
from base_modelo import Modelo, fbm, mix, noise
from formas import curva

m = Modelo("rosto", tw=768, res=3, seed=17)
exp, sqrt = math.exp, math.sqrt
ALT = 92
LARG = [(0, 6), (3, 12), (8, 17), (16, 21), (26, 25), (40, 29), (58, 31), (70, 30), (80, 25), (87, 16), (92, 5)]
PERF = [(0, 14), (5, 25), (12, 26), (22, 28), (34, 29), (48, 29), (58, 32), (70, 31), (80, 25), (87, 16), (92, 6)]
OX, OY, RO = 12.5, 49, 7.5                      # olho: centro e raio


def g(x, y, cx, cy, lx, ly):
    return exp(-((x - cx) / lx) ** 2 - ((y - cy) / ly) ** 2)


def linha_boca(x):
    return 19.5 + 4.2 * (abs(x) / 14) ** 2.2       # cantos para cima: sorriso quase parado


def abertura(x, y):                              # < 1 = buraco do olho
    dx, dy = abs(x) - OX, y - OY
    return (dx / 8.3) ** 2 + (dy / (5.9 if dy > 0 else 5.0)) ** 2


def alto(x, y):
    """quanto o rosto avanca para a frente em cada ponto"""
    lw = curva(LARG, min(ALT, max(0, y)))
    u = abs(x) / lw
    if u >= 1 or y < 0 or y > ALT:
        return 0
    h = curva(PERF, y) * (1 - u ** 2.5) ** .55
    a = abs(x)
    if 31 < y < 60:                              # nariz comprido e fino
        k = (y - 31) / 29
        h += (13.5 * (1 - k) ** .8 * min(1, (y - 31) / 3.5) + 1.5) * exp(-(x / (2.6 + 2.6 * (1 - k))) ** 2)
    h += 2.8 * g(a, y, 3.8, 35, 2, 2.4)
    h += 3.2 * g(a, y, 12, 58.5, 10, 3)          # sobrancelha
    h -= 6 * g(a, y, OX, OY, 9.5, 7)             # orbita funda
    h += 3 * g(a, y, 20.5, 40, 6, 4)             # maca do rosto
    h -= 5.5 * g(a, y, 18, 27, 6, 8)             # bochecha chupada
    if a < 17:
        dy = y - linha_boca(x)
        f = max(0, 1 - (a / 16.5) ** 4)
        h += f * (1.6 * exp(-((dy - 2) / 1.3) ** 2) + 2 * exp(-((dy + 2.2) / 1.5) ** 2) - 5 * exp(-(dy / 1.1) ** 2))
    h += 4.5 * g(x, y, 0, 6, 7, 4.5)             # queixo
    h -= 2.2 * exp(-((a - (7 + (36 - y) * .75)) / 1.3) ** 2) if 19 < y < 37 else 0      # dobra do sorriso
    h -= 2 * g(a, y, 25, 62, 5, 9)               # tempora
    return max(0, h)


PELE, CLARA, SOMBRA, FUNDO = (158, 170, 160), (204, 212, 198), (46, 62, 66), (7, 15, 20)
memo = {}


def ah(x, y):
    k = (round(x * 2), round(y * 2))
    if k not in memo:
        memo[k] = alto(k[0] / 2, k[1] / 2)
    return memo[k]


def pele(x, y, z, f):
    a = abs(x)
    gx, gy = (ah(x + 1, y) - ah(x - 1, y)) / 2, (ah(x, y + 1) - ah(x, y - 1)) / 2
    luz = (1 + gy * -.75 * -1 * -1 + gx * .12) / sqrt(1 + gx * gx + gy * gy)           # luz vindo de cima, um pouco de lado
    volta = sum(ah(x + i, y + j) for i, j in ((5, 0), (-5, 0), (0, 5), (0, -5), (3.5, 3.5), (-3.5, 3.5), (3.5, -3.5), (-3.5, -3.5))) / 8
    luz += max(-.5, min(.25, (ah(x, y) - volta) * .055))
    n = fbm(x * .11, y * .11, 3)
    c = mix(PELE, CLARA, luz * .8 - .15 + (n - .5) * .5)
    c = mix(SOMBRA, c, .1 + luz * .95)
    c = mix(c, (86, 104, 84), max(0, n - .56) * 1.6)                                   # manchas de afogado
    v = abs(noise(x * .16 + 5, y * .13, 7) - .5)                                        # veias
    if v < .012:
        c = mix(c, (74, 90, 108), .32 * (1 - v / .012))
    r = abs(noise(x * .5, y * .07 + 3, 2) - .5)                                         # pele rachada na vertical
    if r < .008:
        c = mix(c, (40, 48, 50), .3)
    c = mix(c, (24, 18, 26), .95 * exp(-max(0, abertura(x, y) - 1) * 1.5))              # olheira
    dy = y - linha_boca(x)
    if a < 16.5:
        k = max(0, 1 - (a / 16) ** 6)
        c = mix(c, (84, 74, 80), .6 * k * max(exp(-((dy - 1.5) / 1.1) ** 2), exp(-((dy + 1.8) / 1.3) ** 2)))
        c = mix(c, (4, 3, 5), k * exp(-(dy / .85) ** 4))
    if 32.4 < y < 34.2 and 1.6 < a < 4.2:                                                # narinas
        c = (8, 8, 10)
    lw = curva(LARG, min(ALT, max(0, y)))
    borda = max((a / lw) ** 5, max(0, (y - 74) / 18) ** 1.6, max(0, (5 - y) / 7))
    c = mix(c, FUNDO, min(1, borda * 1.05))                                             # some no escuro da agua
    gr = noise(x * 1.7, y * 1.7, 1)
    return mix(c, (0, 0, 0), (gr - .5) * .22)


def junta(cel, w, h):
    """junta celulas vizinhas de mesma altura em retangulos grandes"""
    feito, r = set(), []
    for j in range(h):
        for i in range(w):
            if (i, j) in feito or (i, j) not in cel:
                continue
            v, li = cel[i, j], 1
            while (i + li, j) in cel and cel[i + li, j] == v and (i + li, j) not in feito:
                li += 1
            lj = 1
            while all((i + q, j + lj) in cel and cel[i + q, j + lj] == v and (i + q, j + lj) not in feito for q in range(li)):
                lj += 1
            feito.update((i + p, j + q) for p in range(li) for q in range(lj))
            r.append((i, j, li, lj, v))
    return r


C, NX = 2, 32
cel = {}
for j in range(ALT // C):
    for i in range(NX):
        x, y = (i - NX / 2 + .5) * C, (j + .5) * C
        if abs(x) < curva(LARG, y) and abertura(x, y) > 1:
            cel[i, j] = max(1, round(alto(x, y)))
caras = []
for i, j, li, lj, v in junta(cel, NX, ALT // C):
    viz = [cel.get((p, q), 11 if abertura((p - NX / 2 + .5) * C, (q + .5) * C) <= 1 else 0)
           for p in range(i - 1, i + li + 1) for q in range(j - 1, j + lj + 1)]
    fundo = max(2, min(v, v - min(viz) + 1))
    caras.append(m.cube("pele", (i - NX / 2) * C, j * C, -v, li * C, lj * C, fundo, pele))
for s in (1, -1):
    caras.append(m.cube("orbita", s * OX - 11, OY - 9, -13, 22, 18, 1, lambda x, y, z, f: (5, 5, 8)))


def olho(s):
    cx, cz = s * OX, -16.5

    def cor(x, y, z, f):
        dx, dy = x - cx, y - OY
        r = sqrt(dx * dx + dy * dy)
        if r < .8:
            return (2, 2, 3)
        if r < 1.7:
            return mix((36, 46, 48), (150, 172, 168), (r - .8) / .9 * (.6 + .4 * noise(math.atan2(dy, dx) * 4, 0, 1)))
        if r < 2:
            return (20, 26, 28)
        v = abs(noise(math.atan2(dy, dx) * 3.2 + s, r * .32, 9) - .5)
        c = mix((224, 224, 208), (120, 118, 112), (r / RO) ** 4)
        c = mix(c, (30, 30, 36), max(0, (dy - 2.6) / 4) * .8)                          # sombra da palpebra
        return mix(c, (150, 58, 54), .7 * max(0, 1 - v / .035) * min(1, r / 5)) if v < .035 else c

    def lado(nome, raio, sh, dentro):
        n = math.ceil(raio)
        c = {(i, j): max(1, round(sqrt(raio ** 2 - q))) for i in range(2 * n) for j in range(2 * n)
             if (q := (i - n + .5) ** 2 + (j - n + .5) ** 2) < raio ** 2 - .5 and dentro(j - n + .5)}
        return [m.cube(nome, cx - n + i, OY - n + j, cz - v, li, lj, min(v, 3), sh) for i, j, li, lj, v in junta(c, 2 * n, 2 * n)]

    l = "e" if s > 0 else "d"
    tampa = lambda x, y, z, f: mix((92, 100, 98), (40, 40, 48), abs(noise(x * .3, y * 1.1, 4) - .3))
    return [m.bone(f"olho_{l}", (cx, OY, cz), lado("globo", RO, cor, lambda y: True)),
            m.bone(f"palpebra_{l}", (cx, OY, cz), lado("palpebra", 8.6, tampa, lambda y: y > -1), rot=(0, 0, 0))]


raiz = m.bone("rosto", (0, 46, 0), caras + olho(1) + olho(-1))
# so para conferir no Blockbench: olha para os lados e pisca
for l in "ed":
    m.key("olhar", 6, next(b for b in raiz["children"] if isinstance(b, dict) and b["name"] == f"olho_{l}"), "rotation",
          lambda p: (0, 18 * math.sin(2 * math.pi * p), 0), 12)
    m.key("olhar", 6, next(b for b in raiz["children"] if isinstance(b, dict) and b["name"] == f"palpebra_{l}"), "rotation",
          lambda p: (-50 if abs(p - .5) > .05 else 45, 0, 0), 24)
m.salvar([raiz])