"""Catedral afundada da cidade alagada, em blocos de verdade (Minecraft 1.21.1).
Gera ruina_catedral.nbt (estrutura para o MCreator / bloco de estrutura) e ruina_catedral.bbmodel (maquete 1:4).
Chao da rua em y = 7: os 8 blocos de baixo ficam enterrados. Frente = norte (-Z)."""
import gzip, math, os, random, struct
from base_modelo import HERE, Modelo, fbm, mix, noise

SX, SY, SZ, G = 47, 48, 47, 8
rng = random.Random(23)
B, DENTRO = {}, set()                      # blocos; celulas internas que precisam ser agua
PEDRA = ("stone_bricks", "mossy_stone_bricks", "cracked_stone_bricks", "cobblestone", "mossy_cobblestone")


def pedra(x, y, z):
    n, r = fbm(x * .16, y * .16, z * .16), rng.random()
    if n > .56:
        return "mossy_stone_bricks" if r < .8 else "mossy_cobblestone"
    if n < .4:
        return "cracked_stone_bricks" if r < .5 else "stone_bricks" if r < .85 else "cobblestone"
    return "stone_bricks" if r < .72 else "cracked_stone_bricks" if r < .85 else "mossy_stone_bricks"


def put(x, y, z, b=None, **p):
    if 0 <= x < SX and 0 <= y < SY and 0 <= z < SZ:
        B[x, y, z] = (b or pedra(x, y, z), tuple(sorted(p.items())))


def tira(x, y, z):
    B.pop((x, y, z), None)


def vazio(x0, x1, y0, y1, z0, z1):
    for x in range(x0, x1 + 1):
        for y in range(y0, y1 + 1):
            for z in range(z0, z1 + 1):
                tira(x, y, z)
                DENTRO.add((x, y, z))


def quebra(x, z, base, amp, s=0.0):
    """altura irregular onde a parede quebrou."""
    return base + amp * (fbm(x * .13 + s, 3 + s, z * .13) - .5) * 2 + rng.uniform(-.8, .8)


def paredes(x0, x1, z0, z1, y0, alt, b=None):
    for x in range(x0, x1 + 1):
        for z in range(z0, z1 + 1):
            if x in (x0, x1) or z in (z0, z1):
                for y in range(y0, int(alt(x, z)) + 1):
                    put(x, y, z, b)


def janela(eixo, fixo, c, y0, h, larg=1, vidro=.3, fundo=(0,)):
    """janela ogival; eixo 'x' = parede ao longo de X (z fixo)."""
    for dy in range(h + larg + 1):
        w = larg if dy <= h else larg - (dy - h)
        for d in range(-w, w + 1):
            for f in fundo:
                p = (c + d, y0 + dy, fixo + f) if eixo == "x" else (fixo + f, y0 + dy, c + d)
                if p in B:
                    tira(*p)
                    if f == 0 and rng.random() < vidro:
                        a, b = ("east", "west") if eixo == "x" else ("north", "south")
                        put(*p, rng.choice(("cyan_stained_glass_pane", "blue_stained_glass_pane", "iron_bars")),
                            **{k: "true" if k in (a, b) else "false" for k in ("north", "south", "east", "west")}, waterlogged="true")
    for d in range(-larg - 1, larg + 2):                       # peitoril
        p = (c + d, y0 - 1, fixo) if eixo == "x" else (fixo, y0 - 1, c + d)
        if p in B:
            put(*p, "chiseled_stone_bricks")


def entulho(cx, cz, r, h, y0=G):
    for x in range(int(cx - r), int(cx + r) + 1):
        for z in range(int(cz - r), int(cz + r) + 1):
            a = h * (1 - math.hypot(x - cx, z - cz) / r) + rng.uniform(-.9, .9)
            for y in range(y0, y0 + max(0, round(a))):
                if (x, y, z) not in B:
                    put(x, y, z, rng.choice(PEDRA + ("cobblestone", "gravel")) if y > y0 or rng.random() < .8 else "gravel")
            t = y0 + max(0, round(a))
            if (x, t - 1, z) in B and (x, t, z) not in B and a > .3 and rng.random() < .3:
                if rng.random() < .5:
                    put(x, t, z, "stone_brick_slab", type="bottom", waterlogged="true")
                else:
                    put(x, t, z, "stone_brick_stairs", facing=rng.choice(("north", "south", "east", "west")), half="bottom",
                        shape="straight", waterlogged="true")


# ------------------------------------------------------------ rua e fundacao
for x in range(SX):
    for z in range(SZ):
        beira = min(x, z, SX - 1 - x, SZ - 1 - z)
        if beira + 5 * fbm(x * .2, 1, z * .2) < 2.6:
            continue
        n = fbm(x * .18 + 9, 0, z * .18)
        put(x, G - 1, z, "gravel" if n > .6 else "sand" if n > .55 else rng.choice(("cobblestone", "mossy_cobblestone", "stone_bricks", "andesite")))
        put(x, G - 2, z, "gravel" if n > .55 else "stone")

# ------------------------------------------------------------ nave
NX0, NX1, NZ0, NZ1 = 16, 34, 8, 36
buraco = lambda x, z: math.hypot((x - 34) / 5, (z - 24) / 6)                 # rombo onde a outra torre caiu
alt_nave = lambda x, z: min(quebra(x, z, G + 15, 6), G + 1 + 16 * max(0, buraco(x, z) - .55))
paredes(NX0, NX1, NZ0, NZ1, 3, alt_nave)
for x in range(NX0 + 1, NX1):                                                # piso xadrez gasto
    for z in range(NZ0 + 1, NZ1):
        n = fbm(x * .25, 5, z * .25)
        put(x, G - 1, z, pedra(x, 0, z) if n > .57 else ("polished_andesite" if (x // 2 + z // 2) % 2 else "polished_diorite"))
PILARES = (12, 17, 22, 27, 32)
for z in PILARES:                                                            # contrafortes
    for x, s in ((NX0, -1), (NX1, 1)):
        h = alt_nave(x, z) - 2
        for k, corta in ((1, 0), (2, 5)):
            for y in range(4, int(h - corta) + 1):
                put(x + s * k, y, z)
            y = int(h - corta) + 1
            if y > G + 2:
                put(x + s * k, y, z, "stone_brick_stairs", facing="east" if s < 0 else "west", half="bottom", shape="straight", waterlogged="true")
vazio(NX0 + 1, NX1 - 1, G, G + 14, NZ0 + 1, NZ1 - 1)
for z in (14, 19, 24, 29, 34):
    for x in (NX0, NX1):
        janela("z", x, z if z < 34 else 34, G + 3, 7, 1)
for z in PILARES:                                                            # colunas e arcos do teto
    for x in (20, 30):
        toco = rng.random() < .3
        topo = G + (rng.randint(2, 5) if toco else 10)
        for y in range(G, topo + 1):
            put(x, y, z, "chiseled_stone_bricks" if y in (G, G + 10) else "polished_andesite")
        if not toco:
            for dx, f in ((-1, "east"), (1, "west")):
                put(x + dx, G + 10, z, "stone_brick_stairs", facing=f, half="top", shape="straight", waterlogged="true")
    if z in (12, 17, 32):
        for x in range(NX0 + 1, NX1):
            u = (x - 25) / 8.6
            yb = G + 11 + 6.5 * math.sqrt(max(0, 1 - u * u))
            if z == 17 and 23 < x < 28:
                continue                                                      # arco partido
            for y in range(int(yb), int(yb) + 2):
                put(x, y, z, "deepslate_bricks" if y == int(yb) else None)

# fachada: portal, rosacea e empena
for x in range(NX0, NX1 + 1):
    for y in range(G, G + 21):
        if y - G < 21 - abs(x - 25) * 1.1 + rng.uniform(-1, .6) and (x < 30 or y < G + 13 + rng.uniform(-1, 1)):
            put(x, y, NZ0)
for dy in range(8):
    w = 2 if dy < 5 else 7 - dy
    for d in range(-w, w + 1):
        tira(25 + d, G + dy, NZ0)
        DENTRO.add((25 + d, G + dy, NZ0))
for d in (-3, 3):                                                             # moldura do portal
    for y in range(G, G + 6):
        put(25 + d, y, NZ0 - 1, "dark_prismarine" if y % 2 else "prismarine_bricks")
for k, y in ((3, 6), (2, 7), (1, 8), (0, 9)):
    for d in {-k, k}:
        put(25 + d, G + y, NZ0 - 1, "prismarine_bricks")
for x in range(20, 31):
    for y in range(G + 9, G + 18):
        r = math.hypot(x - 25, y - (G + 13))
        if r < 3.4 and (x, y, NZ0) in B:
            raio = x == 25 or y == G + 13 or abs(x - 25) == abs(y - G - 13)
            if raio and r > .5:
                put(x, y, NZ0, "stone_brick_wall", up="true", north="none", south="none", east="low", west="low", waterlogged="true")
            else:
                tira(x, y, NZ0)
                if rng.random() < .55:
                    put(x, y, NZ0, "cyan_stained_glass_pane", north="false", south="false", east="true", west="true", waterlogged="true")
        elif 3.4 <= r < 4.4 and (x, y, NZ0) in B:
            put(x, y, NZ0, "prismarine_bricks")
for i, z in enumerate((7, 6, 5)):                                            # degraus da entrada
    for x in range(21, 30):
        if i == 0:
            continue
        put(x, G - 1, z, "stone_bricks")

# abside redonda com altar
for x in range(NX0, NX1 + 1):
    for z in range(NZ1, NZ1 + 10):
        r = math.hypot(x - 25, z - NZ1)
        if r <= 9.5:
            if r > 8.4:
                for y in range(3, int(quebra(x, z, G + 13, 5, 2)) + 1):
                    put(x, y, z)
            else:
                put(x, G - 1, z, "polished_andesite")
                put(x, G, z, "stone_bricks" if r > 6.8 or z > NZ1 else "stone_bricks")
                DENTRO.update((x, y, z) for y in range(G + 1, G + 12))
for x in range(19, 32):                                                       # arco triunfal entre nave e abside
    for y in range(G, G + 13):
        w = 5 if y < G + 8 else 5 - (y - G - 8) * 1.2
        if abs(x - 25) <= w:
            tira(x, y, NZ1)
            DENTRO.add((x, y, NZ1))
for a in (-52, 0, 52):
    cx, cz = 25 + 9 * math.sin(math.radians(a)), NZ1 + 9 * math.cos(math.radians(a))
    for y in range(G + 4, G + 11):
        for dx in (-1, 0, 1):
            for dz in (-1, 0, 1):
                q = (round(cx + (dx if not a else 0)), y, round(cz + (dz if a else 0)))
                if y < G + 10 or not (dx or dz):
                    tira(*q)
for x in range(23, 28):
    put(x, G + 1, 41, "dark_prismarine")
    put(x, G + 2, 41, "dark_prismarine_slab", type="bottom", waterlogged="true")
for x, h in ((22, 5), (28, 3)):
    for y in range(G + 1, G + h):
        put(x, y, 42, "prismarine_wall", up="true", north="none", south="none", east="none", west="none", waterlogged="true")

# ------------------------------------------------------------ torre do sino (em pe, quebrada)
TX0, TX1, TZ0, TZ1 = 5, 15, 2, 12
alt_t = lambda x, z: G + 34 - max(0, (x - 6) * .9 + (z - 3) * .8) + rng.uniform(-1.4, 1.4)
paredes(TX0, TX1, TZ0, TZ1, 2, alt_t)
for x, sx in ((TX0, -1), (TX1, 1)):                                          # quinas reforcadas
    for z, sz in ((TZ0, -1), (TZ1, 1)):
        for y in range(3, int(alt_t(x, z)) - 5):
            for q in ((x + sx, z), (x, z + sz)):
                put(q[0], y, q[1], "deepslate_bricks" if y % 6 == 0 else None)
vazio(TX0 + 1, TX1 - 1, G, G + 38, TZ0 + 1, TZ1 - 1)
for x in range(TX0 + 1, TX1):
    for z in range(TZ0 + 1, TZ1):
        put(x, G - 1, z, "polished_andesite")
for y in (G + 9, G + 18, G + 24):                                            # andares furados
    for x in range(TX0 + 1, TX1):
        for z in range(TZ0 + 1, TZ1):
            if math.hypot(x - 11, z - 8) > 2.6 + 1.5 * fbm(x * .3, y, z * .3) and y < alt_t(x, z) - 1:
                put(x, y, z, "dark_oak_planks" if rng.random() < .7 else None)
for y in range(G, G + 24):                                                   # escada em caracol encostada na parede
    a = y * .42
    x, z = round(10 + 3.6 * math.cos(a)), round(7 + 3.6 * math.sin(a))
    if rng.random() < .85 and (x, y, z) not in B:
        put(x, y, z, "stone_brick_slab", type="bottom", waterlogged="true")
for dy in range(5):
    for d in (-1, 0, 1):
        if dy < 4 or d == 0:
            for q in ((TX1, G + dy, 9 + d), (10 + d, G + dy, TZ0)):
                tira(*q)
                DENTRO.add(q)
for y0, h in ((G + 4, 3), (G + 12, 3)):
    janela("x", TZ0, 10, y0 + 2, h, 0 if y0 < G + 10 else 1, .3)
    janela("z", TX0, 7, y0, h, 0 if y0 < G + 10 else 1, .3)
for fixo, eixo, c in ((TZ0, "x", 10), (TZ1, "x", 10), (TX0, "z", 7), (TX1, "z", 7)):
    janela(eixo, fixo, c, G + 20, 4, 1, 0)                                   # campanario aberto
for x in range(TX0 + 1, TX1):                                                # viga e sino
    put(x, G + 24, 5, "dark_oak_log", axis="x")
put(9, G + 23, 5, "chain", axis="y", waterlogged="true")
put(9, G + 22, 5, "bell", attachment="ceiling", facing="north", powered="false")
for x in range(TX0 - 1, TX1 + 2):                                            # cornija
    for z in range(TZ0 - 1, TZ1 + 2):
        if (x in (TX0 - 1, TX1 + 1) or z in (TZ0 - 1, TZ1 + 1)) and alt_t(x, z) > G + 20:
            put(x, G + 18, z, "prismarine_bricks")

# ------------------------------------------------------------ outra torre: base partida e corpo tombado
paredes(35, 45, 2, 12, 2, lambda x, z: quebra(x, z, G + 9, 6, 5) - (z - 2) * .5)
vazio(36, 44, G, G + 12, 3, 11)
for d in (-1, 0, 1):
    for dy in range(4):
        tira(40 + d, G + dy, 2)
janela("z", 45, 7, G + 3, 2, 1, .2)
CX, CYT, R = 41, G + 3, 4                                                    # tubo 9x9 deitado em Z, meio enterrado
for z in range(14, 40):
    for x in range(CX - R, CX + R + 1):
        for y in range(CYT - R, CYT + R + 1):
            casca_ = abs(x - CX) == R or abs(y - CYT) == R
            if casca_:
                if z < 14 + 4 * fbm(x * .4, y * .4, 2) or (y == CYT + R and fbm(x * .22, 8, z * .22) > .55):
                    continue                                                 # boca rasgada e teto furado
                put(x, y, z, "deepslate_bricks" if z % 8 == 0 else None)
            elif z % 8 == 0 and math.hypot(x - CX, y - CYT) > 2.3:
                put(x, y, z, "dark_oak_planks")                              # antigos andares, agora de pe
            else:
                tira(x, y, z)
                DENTRO.add((x, y, z))
for z in (20, 28, 35):
    for x in (CX - R, CX + R):
        for dz in (-1, 0, 1):
            for dy in ((-1, 0, 1) if dz == 0 else (0,)):
                tira(x, CYT + dy, z + dz)
for k in range(7):                                                           # telhado de cobre em ponta
    r, z = 5 - k * .8, 40 + k
    for x in range(CX - 5, CX + 6):
        for y in range(CYT - 5, CYT + 6):
            d = max(abs(x - CX), abs(y - CYT))
            if d <= r and (d > r - 1.3 or k == 0 and d > 2) and fbm(x * .3, y * .3, z * .3) < .64:
                put(x, y, z, "oxidized_cut_copper" if (x + y + z) % 3 else "oxidized_copper")

# ------------------------------------------------------------ casas
for x0, x1, z0, z1, h, s in ((2, 11, 17, 26, 9, 7), (1, 10, 31, 42, 11, 11)):
    alt = lambda x, z: quebra(x, z, G + h - 1, 5, s) - (.55 * (x1 - x) if s == 7 else .5 * (z - z0))
    paredes(x0, x1, z0, z1, 4, alt)
    vazio(x0 + 1, x1 - 1, G, G + h, z0 + 1, z1 - 1)
    for x in range(x0 + 1, x1):
        for z in range(z0 + 1, z1):
            put(x, G - 1, z, "dark_oak_planks" if fbm(x * .3, s, z * .3) < .55 else "gravel")
            if fbm(x * .22 + s, 2, z * .22) < .47 and alt(x, z) > G + 3:
                put(x, G + 4, z, "dark_oak_planks")
    zc, xc = (z0 + z1) // 2, (x0 + x1) // 2
    for dy in range(3):
        tira(x1, G + dy, zc)
        tira(x1, G + dy, zc + 1)
    for z in (z0 + 2, z1 - 2):
        for x in (x0, x1):
            janela("z", x, z, G + 1, 1, 0, .4)
            janela("z", x, z, G + 6, 1, 0, .2)
    for z in (z0, z1):
        janela("x", z, xc, G + 1, 1, 1, .4)
    for y in range(G, int(alt(x0, z0)) + 2):                                 # chamine
        put(x0 + 1, y, z0 + 1, "bricks")

# ------------------------------------------------------------ cripta e tunel secreto
for x in range(18, 33):
    for z in range(13, 35):
        for y in range(0, G - 1):
            if x in (18, 32) or z in (13, 34) or y == 0:
                put(x, y, z, "deepslate_bricks" if rng.random() < .7 else "cracked_deepslate_bricks")
vazio(19, 31, 1, G - 2, 14, 33)
for x in (22, 28):
    for z in (17, 22, 27, 32):
        for y in range(1, G - 1):
            put(x, y, z, "polished_deepslate")
        for dx, f in ((-1, "east"), (1, "west")):
            put(x + dx, G - 2, z, "deepslate_brick_stairs", facing=f, half="top", shape="straight", waterlogged="true")
for z in (16, 20, 24):                                                       # tumulos
    for x in (20, 30):
        for dz in (0, 1):
            put(x, 1, z + dz, "chiseled_deepslate")
            if rng.random() < .75:
                put(x, 2, z + dz, "deepslate_brick_slab", type="bottom", waterlogged="true")
for x in range(24, 27):                                                      # abertura no piso da nave, com escada
    for z in range(26, 33):
        tira(x, G - 1, z)
        DENTRO.add((x, G - 1, z))
    for k in range(6):
        for y in range(1, G - 2 - k + 1):
            put(x, y, 32 - k, "deepslate_bricks")
        put(x, G - 2 - k + 0, 32 - k, "deepslate_brick_stairs", facing="south", half="bottom", shape="straight", waterlogged="true")
for x in range(6, 19):                                                       # tunel ate a primeira casa
    for z in range(20, 25):
        for y in range(0, 5):
            if (z in (20, 24) or y in (0, 4)) and (x, y, z) not in DENTRO:
                put(x, y, z, "deepslate_bricks" if rng.random() < .6 else "cobbled_deepslate")
vazio(7, 18, 1, 3, 21, 23)
for x in range(6, 10):
    for z in range(20, 25):
        for y in range(4, G):
            put(x, y, z, "cobbled_deepslate")
vazio(7, 8, 1, G - 1, 21, 23)

# ------------------------------------------------------------ entulho, fissuras e limpeza
for c in ((32, 23, 6, 5), (24, 21, 4, 2.4), (13, 15, 4, 3), (40, 13, 4, 3), (21, 34, 3, 2), (8, 28, 4, 3), (14, 40, 4, 2.5), (31, 5, 4, 2.4)):
    entulho(*c)
for p in [p for p in B if p[1] > G + 1]:
    if fbm(p[0] * .3 + 2, p[1] * .3, p[2] * .3) > .74:
        tira(*p)
for x in range(24, 27):                                                      # a entrada da cripta fica livre
    for z in range(26, 33):
        for y in range(G - 1, G + 4):
            if B.get((x, y, z), ("",))[0] != "deepslate_brick_stairs":
                tira(x, y, z)
VIZ = ((1, 0, 0), (-1, 0, 0), (0, 1, 0), (0, -1, 0), (0, 0, 1), (0, 0, -1))
ligado = {p for p in B if p[1] <= G - 1}                                      # nada flutuando
fila = list(ligado)
while fila:
    x, y, z = fila.pop()
    for a, b, c in VIZ:
        q = (x + a, y + b, z + c)
        if q in B and q not in ligado:
            ligado.add(q)
            fila.append(q)
for p in [p for p in B if p not in ligado]:
    tira(*p)

# plantas e pouca luz
INTEIRO = lambda b: b and not any(k in b[0] for k in ("stairs", "slab", "wall", "pane", "bars", "chain", "bell", "pickle", "kelp", "grass"))
for x, y, z in sorted(B):
    q = (x, y + 1, z)
    if y < G - 1 and q not in DENTRO or not INTEIRO(B[x, y, z]) or q in B or y + 1 >= SY:
        continue
    r, livre = rng.random(), next((k for k in range(1, 12) if (x, y + k, z) in B), 12)
    if y >= G - 1 and r < .035 and livre > 6 and q not in DENTRO:
        h = rng.randint(3, min(livre - 1, 9))
        for k in range(1, h):
            put(x, y + k, z, "kelp_plant")
        put(x, y + h, z, "kelp", age="20")
    elif y >= G - 1 and r < .16 and B[x, y, z][0] in ("gravel", "sand", "cobblestone", "mossy_cobblestone"):
        put(*q, "seagrass")
    elif r > (.965 if y < G - 1 else .994):
        put(*q, "sea_pickle", pickles=str(rng.randint(1, 3)), waterlogged="true")
for p in DENTRO:
    if p not in B and p[1] < SY:
        B[p] = ("water", (("level", "0"),))


# ------------------------------------------------------------ arquivo de estrutura (NBT)
def texto(s):
    b = s.encode()
    return struct.pack(">H", len(b)) + b


def tag(t, nome, corpo):
    return bytes([t]) + texto(nome) + corpo


def lista(t, itens):
    return bytes([t]) + struct.pack(">i", len(itens)) + b"".join(itens)


inteiro = lambda v: struct.pack(">i", v)
paleta, indice, blocos = [], {}, []
for p in sorted(B, key=lambda p: (p[1], p[2], p[0])):
    est = B[p]
    if est not in indice:
        indice[est] = len(paleta)
        c = tag(8, "Name", texto("minecraft:" + est[0]))
        if est[1]:
            c += tag(10, "Properties", b"".join(tag(8, k, texto(v)) for k, v in est[1]) + b"\0")
        paleta.append(c + b"\0")
    blocos.append(tag(9, "pos", lista(3, [inteiro(v) for v in p])) + tag(3, "state", inteiro(indice[est])) + b"\0")
nbt = tag(10, "", tag(3, "DataVersion", inteiro(3955)) + tag(9, "size", lista(3, [inteiro(v) for v in (SX, SY, SZ)]))
          + tag(9, "palette", lista(10, paleta)) + tag(9, "blocks", lista(10, blocos)) + tag(9, "entities", lista(0, [])) + b"\0")
open(os.path.join(HERE, "ruina_catedral.nbt"), "wb").write(gzip.compress(nbt, 9))
print("ruina_catedral.nbt:", sum(b[0] != "water" for b in B.values()), "blocos,", len(paleta), "estados")

# ------------------------------------------------------------ maquete para o Blockbench (1 bloco = 4 unidades)
U = 4
COR = {"stone_bricks": (122, 122, 122), "mossy_stone_bricks": (104, 118, 92), "cracked_stone_bricks": (112, 111, 111), "cobblestone": (118, 116, 116),
       "mossy_cobblestone": (98, 116, 84), "stone": (120, 120, 120), "andesite": (132, 132, 134), "polished_andesite": (134, 138, 136),
       "polished_diorite": (186, 186, 188), "gravel": (128, 122, 118), "sand": (206, 194, 150), "chiseled_stone_bricks": (118, 118, 116),
       "deepslate_bricks": (72, 72, 76), "cracked_deepslate_bricks": (64, 64, 68), "cobbled_deepslate": (78, 78, 82), "polished_deepslate": (74, 74, 80),
       "chiseled_deepslate": (56, 56, 60), "prismarine_bricks": (96, 170, 156), "dark_prismarine": (50, 92, 76), "oxidized_copper": (84, 162, 134),
       "oxidized_cut_copper": (80, 154, 128), "dark_oak_planks": (66, 44, 22), "dark_oak_log": (58, 44, 28), "bricks": (150, 96, 82), "bell": (236, 190, 60),
       "cyan_stained_glass_pane": (40, 140, 150), "blue_stained_glass_pane": (50, 74, 170), "iron_bars": (120, 122, 120), "chain": (52, 56, 70),
       "kelp": (84, 122, 40), "kelp_plant": (70, 108, 36), "seagrass": (52, 122, 40), "sea_pickle": (122, 142, 52), "prismarine_wall": (96, 160, 148)}


def cor_bloco(nome, x, y, z, face):
    """x, y, z em blocos."""
    base = COR.get(nome) or COR.get(nome.replace("_slab", "s").replace("_stairs", "s").replace("_wall", "s")) or COR.get(nome.replace("_slab", "")) or (120, 120, 120)
    u, v = (x + z, y) if face not in ("up", "down") else (x, z)
    n = noise(x * 5.3, y * 5.3, z * 5.3)
    c = mix(base, (28, 32, 32), (n - .35) * .5)
    if "brick" in nome or "planks" in nome or "cut" in nome:
        f = v * (4 if "planks" in nome else 2)
        if f % 1 < .24 or ("planks" not in nome and (u + .5 * (math.floor(f) % 2)) % 1 < .12):
            c = mix(c, (30, 32, 34), .42)
    elif "polished" in nome and (u % 1 < .12 or v % 1 < .12):
        c = mix(c, (50, 52, 54), .35)
    elif "cobble" in nome or nome == "gravel":
        c = mix(c, (40, 42, 42), max(0, noise(x * 3, y * 3, z * 3) - .55) * 1.6)
    if "mossy" in nome and noise(x * 2.2, y * 2.2, z * 2.2) > .5:
        c = mix(c, (74, 104, 50), .6)
    return c


m = Modelo("ruina_catedral", tw=1024, res=2, seed=5)
OX, OZ, OY = SX / 2, SZ / 2, G
cheio = {p for p in B if INTEIRO(B[p]) and B[p][0] != "water"}
ocluso = {p for p in cheio if all((p[0] + a, p[1] + b, p[2] + c) in cheio for a, b, c in VIZ)}
falta, partes = set(cheio), {"enterrado": [], "ruina": [], "detalhes": []}
N = {"east": (-.02, 0, 0), "west": (.02, 0, 0), "up": (0, -.02, 0), "down": (0, .02, 0), "north": (0, 0, .02), "south": (0, 0, -.02)}


def pintor(x, y, z, face):
    d = N[face]
    x, y, z = x / U + OX + d[0], y / U + OY + d[1], z / U + OZ + d[2]
    b = B.get((math.floor(x), math.floor(y), math.floor(z)))
    return cor_bloco(b[0], x, y, z, face) if b else None


for p in sorted(cheio, key=lambda p: (p[1], p[2], p[0])):
    if p not in falta:
        continue
    x, y, z = p
    ok = lambda q: q in falta and (q[1] < G) == (y < G)
    x1 = x
    while x1 - x < 40 and ok((x1 + 1, y, z)):
        x1 += 1
    y1 = y
    while all(ok((i, y1 + 1, z)) for i in range(x, x1 + 1)):
        y1 += 1
    z1 = z
    while all(ok((i, j, z1 + 1)) for i in range(x, x1 + 1) for j in range(y, y1 + 1)):
        z1 += 1
    cel = [(i, j, k) for i in range(x, x1 + 1) for j in range(y, y1 + 1) for k in range(z, z1 + 1)]
    falta.difference_update(cel)
    if all(c in ocluso for c in cel):
        continue
    partes["enterrado" if y < G else "ruina"].append(m.cube("bloco", (x - OX) * U, (y - OY) * U, (z - OZ) * U,
                                                            (x1 - x + 1) * U, (y1 - y + 1) * U, (z1 - z + 1) * U, pintor))
for (x, y, z), (nome, pr) in sorted(B.items()):
    if (x, y, z) in cheio or nome == "water":
        continue
    pr = dict(pr)
    if "stairs" in nome:
        alto = pr["half"] == "top"
        f = pr["facing"]
        cx = [(0, 2 if alto else 0, 0, 4, 2, 4),
              {"east": (2, 0, 0, 2, 4, 4), "west": (0, 0, 0, 2, 4, 4), "south": (0, 0, 2, 4, 4, 2), "north": (0, 0, 0, 4, 4, 2)}[f]]
    elif "slab" in nome:
        cx = [(0, 0, 0, 4, 2, 4)]
    elif "wall" in nome:
        cx = [(1, 0, 1, 2, 4, 2)]
    elif "pane" in nome or "bars" in nome:
        cx = [(0, 0, 1.5, 4, 4, 1) if pr["east"] == "true" else (1.5, 0, 0, 1, 4, 4)]
    elif nome == "chain":
        cx = [(1.5, 0, 1.5, 1, 4, 1)]
    elif nome == "bell":
        cx = [(.5, 0, .5, 3, 3, 3)]
    elif nome == "sea_pickle":
        cx = [(1.5, 0, 1.5, 1, 2, 1)]
    else:
        cx = [(0, 0, 1.5, 4, 4, 1)]
    planta = nome in ("kelp", "kelp_plant", "seagrass")

    def sh(a, b, c, face, nome=nome, planta=planta, x=x, y=y, z=z):
        a, b, c = a / U + OX, b / U + OY, c / U + OZ
        if planta and (face not in ("north", "south") or abs((a - x) - .5 - .18 * math.sin(b * 5)) > (.16 if "kelp" in nome else .3 * (1 - (b - y)) + .08)):
            return None
        return cor_bloco(nome, a, b, c, face)
    for i, (a, b, c, w, h, d) in enumerate(cx):
        partes["enterrado" if y < G - 1 else "detalhes"].append(
            m.cube(nome, (x - OX) * U + a, (y - OY) * U + b, (z - OZ) * U + c, w, h, d, sh,
                   rot=(0, rng.choice((20, 65, 110, 155)), 0) if planta else None,
                   origin=((x - OX + .5) * U, 0, (z - OZ + .5) * U), share=f"{nome}{i}{y % 2 if planta else 0}"))
m.salvar([m.bone(k, (0, 0, 0), v) for k, v in partes.items()])
