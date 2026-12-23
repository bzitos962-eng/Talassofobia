"""Cidade afundada (121 x 121) com a catedral no meio, e o farol que sobe do fundo ate fora da agua para marcar o lugar.
A rua fica em y = 7, como na catedral. O norte (-Z) e o lado da base. Gera cidade_afundada.nbt e farol.nbt."""
import math, os
from base_modelo import HERE, fbm, noise
from estrutura import salvar_nbt

fonte = open(os.path.join(HERE, "gerar_ruina.py"), encoding="utf8").read().split("# ------------------------------------------------------------ arquivo de estrutura")[0]
R = {"__name__": "ruina"}
exec(fonte, R)
CAT = dict(R["B"])
rng = R["rng"]
rng.seed(77)
S, H, G, M = 121, 60, 8, 60
C, D = {}, set()
R.update(B=C, DENTRO=D, SX=S, SY=H, SZ=S)
put, paredes, vazio, janela, entulho, quebra = (R[k] for k in ("put", "paredes", "vazio", "janela", "entulho", "quebra"))
CX0 = CZ0 = 37                                             # canto da catedral

# ------------------------------------------------------------ ruas: anel em volta da praca e quatro avenidas
for x in range(S):
    for z in range(S):
        dx, dz = x - M, z - M
        r = math.hypot(dx, dz)
        if r > 57 + 5 * fbm(x * .1, 2, z * .1):
            continue
        n = fbm(x * .15 + 3, 0, z * .15)
        rua = abs(dx) < 4 or abs(dz) < 4 or 33 < max(abs(dx), abs(dz)) < 39 or max(abs(dx), abs(dz)) < 27
        if rua and n < .6:
            put(x, G - 1, z, rng.choice(("cobblestone", "mossy_cobblestone", "stone_bricks", "cracked_stone_bricks", "andesite")))
        else:
            put(x, G - 1, z, "gravel" if n > .5 else "sand" if n > .44 else "clay" if rng.random() < .2 else "mud")


# ------------------------------------------------------------ casas quebradas
def casa(x0, z0, lx, lz, alt, s, porta):
    x1, z1 = x0 + lx, z0 + lz
    lado = rng.choice((-1, 1))
    al = lambda x, z: min(H - 6, max(G + 1, quebra(x, z, G + alt, 6, s) - .45 * (x - x0 if lado > 0 else x1 - x)))
    tijolo = rng.choice((None, None, "bricks", "deepslate_bricks", "mud_bricks"))
    for x in range(x0, x1 + 1):
        for z in range(z0, z1 + 1):
            if x in (x0, x1) or z in (z0, z1):
                quina = x in (x0, x1) and z in (z0, z1)
                for y in range(3, int(al(x, z)) + 1):
                    put(x, y, z, "polished_andesite" if quina else tijolo if tijolo and fbm(x * .2, y * .2, z * .2) < .62 else None)
    for x in range(x0 + 1, x1):
        for z in range(z0 + 1, z1):
            put(x, G - 1, z, "dark_oak_planks" if fbm(x * .3, s, z * .3) < .55 else "gravel")
            for k, andar in enumerate(range(G + 5, G + int(alt), 5)):          # andares com buracos
                if fbm(x * .22 + s, k + 2, z * .22) < .47 and al(x, z) > andar:
                    put(x, andar, z, "dark_oak_planks")
    for k, y in enumerate(range(G + 1, G + int(alt), 5)):
        for x in range(x0 + 3, x1 - 1, 4):
            for z in (z0, z1):
                janela("x", z, x, y, 1, 0, .4)
        for z in range(z0 + 3, z1 - 1, 4):
            for x in (x0, x1):
                janela("z", x, z, y, 1, 0, .4)
    xm, zm = (x0 + x1) // 2, (z0 + z1) // 2
    for dy in range(3):
        for k in (0, 1):
            q = {"n": (xm + k, z0), "s": (xm + k, z1), "o": (x0, zm + k), "l": (x1, zm + k)}[porta]
            C.pop((q[0], G + dy, q[1]), None)
    for y in range(G, int(al(x0, z0)) + 3):
        put(x0 + 1, y, z0 + 1, "bricks")
    if rng.random() < .8:
        entulho(rng.randint(x0, x1), rng.randint(z0, z1), rng.uniform(3, 5), rng.uniform(2, 4))


n = 0
for x0, z0, lx, lz, alt, porta in (
        (8, 38, 12, 12, 12, "l"), (6, 54, 13, 14, 17, "l"), (9, 72, 11, 10, 9, "l"), (17, 16, 13, 14, 15, "s"), (34, 8, 12, 11, 11, "s"),
        (72, 7, 13, 12, 14, "s"), (90, 16, 12, 13, 18, "s"), (101, 35, 12, 13, 12, "o"), (101, 56, 13, 12, 16, "o"), (100, 73, 11, 12, 10, "o"),
        (90, 92, 12, 11, 13, "n"), (71, 101, 14, 12, 17, "n"), (49, 102, 12, 12, 11, "n"), (31, 101, 13, 11, 14, "n"), (17, 90, 12, 11, 12, "n"),
        (25, 27, 7, 7, 8, "s"), (90, 80, 7, 7, 7, "o"), (25, 84, 7, 7, 9, "l")):
    casa(x0, z0, lx, lz, alt, 10 + n * 3.7, porta)
    n += 1

# ------------------------------------------------------------ postes, colunas da praca, barco afundado e muro
for a in range(0, 360, 30):
    x, z = round(M + 31 * math.cos(math.radians(a))), round(M + 31 * math.sin(math.radians(a)))
    alto = rng.randint(3, 10)
    for y in range(G, G + alto):
        put(x, y, z, "chiseled_stone_bricks" if y in (G, G + 9) else "quartz_pillar" if a % 60 else "polished_andesite", **({"axis": "y"} if a % 60 and y not in (G, G + 9) else {}))
    if alto < 7:                                             # o resto da coluna caido no chao
        for k in range(10 - alto):
            put(x + 2 + k if a % 60 else x + 2, G, z if a % 60 else z + 2 + k, "quartz_pillar", axis="x" if a % 60 else "z")
for x, z in ((M - 5, 24), (M + 5, 24), (M - 5, 31), (M + 5, 31), (M - 5, 95), (M + 5, 95), (24, M - 5), (24, M + 5), (97, M - 5), (97, M + 5)):
    for y in range(G, G + 5):
        put(x, y, z, "dark_prismarine" if y == G else "iron_bars", **({} if y == G else dict(north="false", south="false", east="false", west="false", waterlogged="true")))
    put(x, G + 5, z, "soul_lantern" if rng.random() < .5 else "sea_lantern", **({}))
    if C[x, G + 5, z][0] == "soul_lantern":
        put(x, G + 5, z, "soul_lantern", hanging="false", waterlogged="true")
for k in range(24):                                          # barco partido em cima das casas do leste
    w = 4.2 * math.sin(math.pi * min(1, (k + 2) / 25)) ** .6
    zc = 44 + k
    for x in range(80, 92):
        for y in range(G, G + 9):
            d = math.hypot((x - 86) / w, (y - G - 8) / 7.5)
            if .8 < d < 1.12 and y - G - 8 <= -.4 * abs(math.sin(k)) and k not in (11, 12) and fbm(x * .3, y * .3, zc * .3) < .63:
                put(x, y, zc, "dark_oak_planks" if (y + k) % 4 else "stripped_dark_oak_log", **({} if (y + k) % 4 else {"axis": "z"}))
for y in range(G, G + 17):
    put(86, y, 52, "dark_oak_log", axis="y")
for x in range(81, 92):
    put(x, G + 13, 52, "dark_oak_log", axis="x")
for q in ((30, 45, 5, 3), (45, 30, 4, 3), (75, 30, 5, 3), (92, 66, 5, 4), (60, 98, 5, 3), (30, 75, 4, 2), (60, 16, 4, 2)):
    entulho(*q)

# ------------------------------------------------------------ catedral no lugar dela
for x in range(47):
    for z in range(47):
        for y in range(G, 48):
            C.pop((x + CX0, y, z + CZ0), None)
for (x, y, z), b in CAT.items():
    if b[0] != "water":
        C[x + CX0, y, z + CZ0] = b
    else:
        C.pop((x + CX0, y, z + CZ0), None)
        D.add((x + CX0, y, z + CZ0))
for x in range(17, 34):                                      # a cripta, por dentro, fica com agua mesmo se o chao subir ate la
    for z in range(13, 35):
        D.update((x + CX0, y, z + CZ0) for y in range(1, 7) if (x, y, z) not in CAT)

for x, y, z in ((22, 1, 16), (28, 1, 16), (19, 1, 31), (31, 1, 31), (23, G, 27), (27, G, 31)):   # luzes fracas levam ate o mergulhador
    q = (x + CX0, y, z + CZ0)
    while q in C and C[q][0] != "water":
        q = (q[0] + (1 if x < 25 else -1), q[1], q[2])
    C[q] = ("soul_lantern", (("hanging", "false"), ("waterlogged", "true")))

# ------------------------------------------------------------ nada flutuando; plantas; agua nos lugares fechados
VIZ = R["VIZ"]
ligado = {p for p in C if p[1] <= G - 1}
fila = list(ligado)
while fila:
    x, y, z = fila.pop()
    for a, b, c in VIZ:
        q = (x + a, y + b, z + c)
        if q in C and q not in ligado:
            ligado.add(q)
            fila.append(q)
for p in [p for p in C if p not in ligado]:
    C.pop(p)
for x, y, z in sorted(C):
    q = (x, y + 1, z)
    if y != G - 1 or q in C or q in D:
        continue
    livre, k = next((k for k in range(1, 16) if (x, y + k, z) in C), 16), rng.random()
    if k < .03 and livre > 7:
        h = rng.randint(4, min(livre - 1, 14))
        for i in range(1, h):
            C[x, y + i, z] = ("kelp_plant", ())
        C[x, y + h, z] = ("kelp", (("age", "20"),))
    elif k < .13 and C[x, y, z][0] in ("gravel", "sand", "mud", "clay"):
        C[q] = ("seagrass", ())
for p in D:
    if p not in C and p[1] < H:
        C[p] = ("water", (("level", "0"),))
salvar_nbt("cidade_afundada.nbt", {p: b for p, b in C.items() if all(0 <= v < t for v, t in zip(p, (S, H, S)))}, (S, H, S))

# ------------------------------------------------------------ farol: a agua fica em y = AGUA; o pe vai abaixo do chao, e Cidade.java faz o piso e a porta na altura da rua
L, AGUA, TOPO = 25, 372, 412
F, c = {}, 12
raio = lambda y: 10.4 - 4.4 * min(1, y / 370) ** .8
fp = lambda x, y, z, b, **p: F.__setitem__((x, y, z), (b, tuple(sorted(p.items()))))
mol = lambda y: "true" if y < AGUA else "false"


def parede(x, y, z):
    n, k = fbm(x * .17, y * .1, z * .17), rng.random()
    if y >= AGUA - 1:                                        # fora da agua: faixas brancas e vermelhas, com ferrugem
        return "red_concrete" if (y - AGUA) // 7 % 2 else "white_concrete" if n < .57 else "light_gray_concrete"
    if y % 40 < 2:
        return "deepslate_bricks"
    if y < AGUA - 60:
        return "mossy_stone_bricks" if n > .55 else "cracked_stone_bricks" if k < .3 else "deepslate_bricks" if n < .38 else "stone_bricks"
    return "prismarine_bricks" if n > .6 else "mossy_stone_bricks" if n > .46 else "stone_bricks" if k < .7 else "cracked_stone_bricks"


for y in range(TOPO - 14):
    r = raio(y)
    for x in range(L):
        for z in range(L):
            d = math.hypot(x - c, z - c)
            if r - 1.5 < d <= r:
                buraco = 90 < y < AGUA - 12 and fbm(x * .16, y * .09, z * .16) > .73
                if not buraco:
                    fp(x, y, z, parede(x, y, z))
    a = y * .3                                               # escada em caracol encostada na parede
    for k in range(3):
        q = r - 2.2 - k * .9
        x, z = round(c + q * math.cos(a)), round(c + q * math.sin(a))
        if y > 8 and (x, y, z) not in F and (y > AGUA - 30 or fbm(x * .2, y * .1, z * .2) < .6):
            fp(x, y, z, "stone_brick_slab", type="bottom", waterlogged=mol(y))
    if y > 20 and y % 24 == 0:                               # janela dos quatro lados e uma luz fraca
        for s, t in ((1, 0), (-1, 0), (0, 1), (0, -1)):
            for dy in range(3):
                for q in range(int(r) - 2, int(r) + 1):
                    F.pop((c + s * q, y + dy, c + t * q), None)
        fp(c, y, c, "sea_lantern")
        for q in range(-int(r), int(r) + 1):
            if (c + q, y, c) not in F:
                fp(c + q, y, c, "dark_oak_log", axis="x")
for z in range(0, 5):                                        # porta na altura da agua, virada para a base (norte)
    for dx in (-1, 0, 1):
        for dy in range(4):
            F.pop((c + dx, AGUA + dy, z + 4), None)
for x in range(c - 4, c + 5):                                # cais de madeira na altura da agua
    for z in range(0, 7):
        if (x, AGUA - 1, z) not in F and math.hypot(x - c, z - c) > raio(AGUA) - 1.6:
            fp(x, AGUA - 1, z, "spruce_planks" if rng.random() < .9 else "stripped_spruce_log", **({}))
for x in range(L):                                           # piso na altura da agua, com o buraco da escada
    for z in range(L):
        d = math.hypot(x - c, z - c)
        if d < raio(AGUA) - 3.6 and (x, AGUA - 1, z) not in F:
            fp(x, AGUA - 1, z, "spruce_planks")
for k, b in list(F.items()):
    if b[0] == "stripped_spruce_log":
        F[k] = (b[0], (("axis", "x"),))
Y = TOPO - 14                                                # varanda, sala da luz e teto
degrau = lambda y: {(round(c + q * math.cos(y * .3)), round(c + q * math.sin(y * .3))) for q in (raio(y) - 2.2, raio(y) - 3.1, raio(y) - 4)}
vao = set().union(*(degrau(y) for y in range(Y - 4, Y + 1)))  # a escada atravessa o piso e sai na porta do leste
for x in range(L):
    for z in range(L):
        d = math.hypot(x - c, z - c)
        if d <= 8.4:
            if (x, z) not in vao:
                fp(x, Y, z, "dark_oak_planks" if d < 7.4 else "iron_block")
            if d > 7.4:
                fp(x, Y + 1, z, "iron_bars", north="false", south="false", east="false", west="false", waterlogged="false")
        if 4.3 < d <= 5.4:
            for dy in range(1, 7):
                if not (dy < 3 and (x == c and z > c or z == c and x > c)):
                    fp(x, Y + dy, z, "iron_block" if dy == 6 else "glass")
        for k in range(5):
            if d <= 6.2 - k * 1.4:
                fp(x, Y + 7 + k, z, "red_concrete" if k else "weathered_cut_copper")
for x, z in degrau(Y):
    fp(x, Y, z, "stone_brick_slab", type="bottom", waterlogged="false")
for x in (c - 1, c, c + 1):                                  # a luz: farol do jogo (beacon) em cima de ferro, com lanternas do mar em volta
    for z in (c - 1, c, c + 1):
        fp(x, Y + 1, z, "iron_block")
        fp(x, Y + 2, z, "sea_lantern")
fp(c, Y + 2, c, "beacon")
for k in range(3, 12):                                       # o raio de luz precisa de ceu aberto
    F.pop((c, Y + k, c), None)
fp(c, Y + 7, c, "glass")
from estrutura import conectar
conectar(F)
F = {p: (b, tuple(sorted({**dict(q), "waterlogged": mol(p[1])}.items())) if b == "iron_bars" else q) for p, (b, q) in F.items()}
salvar_nbt("farol.nbt", F, (L, TOPO, L))
print("agua em", AGUA, "altura", TOPO, "luz em", Y + 2)