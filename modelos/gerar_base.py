"""Base flutuante: estacao de pesquisa velha, com doca e vaga para o barco. Gera base_flutuante_v3.nbt e .bbmodel.
Ultima camada de agua = y 14; piso do deque = bloco y 16. Frente (cais) = norte (-Z)."""
import math, random
from base_modelo import fbm
from estrutura import LADOS, VIZ, andar, conectar, maquete, salvar_nbt

SX, SY, SZ, AGUA, D = 37, 41, 46, 14, 16
rng, B = random.Random(17), {}
MOLHA = ("stairs", "slab", "fence", "pane", "bars", "chain", "lantern", "ladder", "rod", "grate", "chest")


def put(x, y, z, b, **p):
    assert 0 <= x < SX and 0 <= y < SY and 0 <= z < SZ, (x, y, z, b)
    if any(k in b for k in MOLHA) and b != "sea_lantern":
        p["waterlogged"] = "true" if y <= AGUA else "false"
    B[x, y, z] = (b, tuple(sorted(p.items())))


def caixa(x0, x1, y0, y1, z0, z1, b, **p):
    for x in range(x0, x1 + 1):
        for y in range(y0, y1 + 1):
            for z in range(z0, z1 + 1):
                put(x, y, z, b(x, y, z) if callable(b) else b, **p)


def escada(x, y, z, f, b="spruce_stairs", half="bottom"):
    put(x, y, z, b, facing=f, half=half, shape="straight")


laje = lambda x, y, z, b="spruce_slab", t="bottom": put(x, y, z, b, type=t)
tabua = lambda x, y, z: "dark_oak_planks" if fbm(x * .3, y, z * .3) > .57 or rng.random() < .08 else "spruce_planks"
parede = lambda x, y, z: "light_gray_concrete" if fbm(x * .3, y * .3, z * .3) > .56 else "white_concrete"

# ------------------------------------------------------------ flutuadores, vigas e deque
for cx in (8, 28):
    for z in range(13, 44):
        r = 2.7 - (.9 if z in (13, 43) else 0)
        for x in range(cx - 3, cx + 4):
            for y in range(10, 16):
                if math.hypot(x - cx, y - 13) <= r:
                    put(x, y, z, "oxidized_cut_copper" if z % 6 == 1 else "oxidized_copper" if y <= AGUA - 1 or fbm(x * .3, y * .3, z * .3) > .5 else "weathered_copper")
for z in (15, 24, 27, 33, 41):
    for x in range(6, 31):
        if (x, 15, z) not in B:
            put(x, 15, z, "dark_oak_log", axis="x")
corte = lambda x, z: min(x - 5, 31 - x) + min(z - 14, 42 - z)
deque = {(x, z) for x in range(5, 32) for z in range(14, 43) if corte(x, z) >= 3}
# piso de vidro para ver o fundo; madeira so na armacao e em cima dos flutuadores
piso = lambda x, z: tabua(x, D, z) if x in (5, 7, 8, 9, 27, 28, 29, 31) or z in (14, 27, 33, 42) or x in (14, 22) and z > 23 else "glass"
poco = {(x, z) for x in range(16, 21) for z in range(18, 23)}
for x, z in deque - poco:
    borda = 15 <= x <= 21 and 17 <= z <= 23
    put(x, D, z, ("yellow_concrete" if (x + z) % 2 else "black_concrete") if borda else
        piso(x, z))
for y in range(8, D + 1):                                                    # escada do poco de mergulho
    put(18, y, 23, "stripped_spruce_log", axis="y")
    put(18, y, 22, "ladder", facing="north")
for x, z in deque:                                                           # guarda-corpo
    if any((x + a, z + c) not in deque for a, _, c in LADOS.values()) and not (z == 14 and x in (17, 18, 19, 27, 28)) and rng.random() > .07:
        put(x, D + 1, z, "spruce_fence")
for x, z in ((8, 15), (28, 15), (8, 41), (28, 41)):                          # ancoras descendo para o escuro
    for y in range(0, 11):
        if (x, y, z) not in B:
            put(x, y, z, "chain", axis="y")

# ------------------------------------------------------------ guincho do poco, alto para pendurar os trofeus
# gancho em (18, 26, 20); espaco livre x 15..21, y 17..25; trofeus na escala 0,5
for x in (14, 22):
    for y in range(D + 1, D + 11):
        put(x, y, 20, "stripped_spruce_log", axis="y")
    for z, f in ((19, "south"), (21, "north")):                              # pes de apoio
        put(x, D + 1, z, "stripped_spruce_log", axis="y")
        escada(x, D + 2, z, f)
for x in range(13, 24):
    put(x, D + 11, 20, "stripped_spruce_log", axis="x")
escada(15, D + 10, 20, "west", half="top")
escada(21, D + 10, 20, "east", half="top")
put(18, D + 11, 20, "weathered_copper")
put(18, D + 10, 20, "chain", axis="y")
for x in (13, 23):
    put(x, D + 10, 20, "lantern", hanging="true")
# ------------------------------------------------------------ cabine principal
X0, X1, Z0, Z1, T = 10, 26, 28, 39, D + 6                                    # T = laje do teto
for x in range(X0, X1 + 1):
    for z in range(Z0, Z1 + 1):
        if x in (X0, X1) or z in (Z0, Z1):
            quina = x in (X0, X1) and z in (Z0, Z1)
            for y in range(D + 1, T):
                if quina:
                    put(x, y, z, "stripped_spruce_log", axis="y")
                else:
                    put(x, y, z, "weathered_cut_copper" if y == D + 1 else parede(x, y, z))
        put(x, T, z, "exposed_cut_copper" if x in (X0, X1) or z in (Z0, Z1) else tabua(x, T, z))
for x in (12, 13, 22, 23, 24):                                               # janelas
    for y in (D + 3, D + 4):
        put(x, y, Z0, "glass_pane")
for x in (12, 13, 16, 17, 23, 24):
    put(x, D + 4, Z1, "glass_pane")
for z in (30, 31, 36, 37):
    for y in (D + 3, D + 4):
        put(X0, y, z, "glass_pane")
        put(X1, y, z, "glass_pane")
for i, h in enumerate(("lower", "upper")):
    put(18, D + 1 + i, Z0, "spruce_door", facing="south", half=h, hinge="left", open="false", powered="false")
for x in (17, 18, 19):                                                       # toldo da porta
    laje(x, D + 4, Z0 - 1, "weathered_cut_copper_slab")
put(20, D + 3, Z0 - 1, "lantern", hanging="false")
put(20, D + 2, Z0 - 1, "spruce_fence")
put(20, D + 1, Z0 - 1, "spruce_fence")
for z in range(Z0 + 1, Z1):                                                  # divisoria do dormitorio
    for y in range(D + 1, T):
        if not (z == 33 and y < D + 3):
            put(20, y, z, "spruce_planks")

# sala do radio
for x in range(12, 18):
    if x != 15:
        laje(x, D + 1, Z1 - 1, t="top")
put(15, D + 1, Z1 - 1, "spruce_planks")
put(15, D + 2, Z1 - 1, "jukebox", has_record="false")                        # lugar do radio do mod
put(13, D + 2, Z1 - 1, "lantern", hanging="false")
escada(15, D + 1, Z1 - 3, "north")
put(19, D + 1, Z1 - 1, "lectern", facing="north", has_book="false", powered="false")
for y in (D + 1, D + 2, D + 3):
    put(19, y, 29, "bookshelf")
    put(19, y, 30, "bookshelf")
put(11, D + 1, 29, "crafting_table")
put(12, D + 1, 29, "furnace", facing="south", lit="false")
put(13, D + 1, 29, "barrel", facing="up", open="false")
# dormitorio
for cor, z in (("red", 30), ("blue", 36)):
    put(24, D + 1, z, cor + "_bed", facing="east", part="foot", occupied="false")
    put(25, D + 1, z, cor + "_bed", facing="east", part="head", occupied="false")
put(25, D + 1, 33, "chest", facing="west", type="single")
put(25, D + 1, 32, "barrel", facing="up", open="false")
put(25, D + 2, 32, "lantern", hanging="false")
put(22, D + 5, 33, "lantern", hanging="true")
put(15, D + 5, 33, "lantern", hanging="true")

# posto de observacao em cima (escada de mao na parede oeste)
PX0, PX1, PZ0, PZ1 = 10, 18, 30, 37
for x in range(PX0, PX1 + 1):
    for z in range(PZ0, PZ1 + 1):
        if x in (PX0, PX1) or z in (PZ0, PZ1):
            for y in range(T + 1, T + 5):
                pilar = x in (PX0, 14, PX1) and z in (PZ0, PZ1) or z == 34 and x in (PX0, PX1)
                put(x, y, z, parede(x, y, z) if y in (T + 1, T + 4) or pilar else "glass_pane")
for x in range(PX0 - 1, PX1 + 2):
    for z in range(PZ0 - 1, PZ1 + 2):
        fora = x in (PX0 - 1, PX1 + 1) or z in (PZ0 - 1, PZ1 + 1)
        if fora:
            laje(x, T + 5, z, "weathered_cut_copper_slab")
        else:
            put(x, T + 5, z, "weathered_cut_copper")
for y in range(D + 1, T + 1):
    put(PX0 + 1, y, 33, "ladder", facing="east")
put(PX0, T, 33, "exposed_cut_copper")
put(14, T + 1, PZ0 + 1, "lectern", facing="south", has_book="false", powered="false")
put(16, T + 1, PZ1 - 1, "barrel", facing="up", open="false")
put(14, T + 4, 34, "lantern", hanging="true")

# ------------------------------------------------------------ antena do radio
AX, AZ = 23, 34
caixa(AX - 1, AX + 1, T + 1, T + 1, AZ - 1, AZ + 1, "iron_block")
for y in range(T + 2, SY - 3):
    put(AX, y, AZ, "iron_bars")
    if y < T + 6:
        for a, c in ((1, 0), (-1, 0), (0, 1), (0, -1)):
            put(AX + a, y, AZ + c, "iron_bars")
for y, w in ((T + 9, 3), (T + 12, 2)):
    for d in range(-w, w + 1):
        put(AX + d, y, AZ, "iron_bars")
put(AX, SY - 3, AZ, "shroomlight")
put(AX, SY - 2, AZ, "lightning_rod", facing="up", powered="false")

# ------------------------------------------------------------ torre do holofote
for x in (27, 30):
    for z in (33, 36):
        for y in range(D + 1, D + 12):
            put(x, y, z, "spruce_log", axis="y")
for y in (D + 5, D + 9):
    for k in (28, 29):
        put(k, y, 36, "spruce_fence")
        put(30, y, k + 6, "spruce_fence")
caixa(26, 31, D + 12, D + 12, 32, 37, tabua)
for y in range(D + 1, D + 13):
    put(28, y, 33, "ladder", facing="east")
for x in range(26, 32):
    for z in range(32, 38):
        if x in (26, 31) or z in (32, 37):
            put(x, D + 13, z, "spruce_fence")
for y in range(D + 13, D + 15):
    put(29, y, 35, "iron_block" if y == D + 13 else "sea_lantern")
for x, z in ((26, 32), (31, 32), (26, 37), (31, 37)):
    for y in range(D + 14, D + 16):
        put(x, y, z, "spruce_fence")
for x in range(26, 32):
    for z in range(32, 38):
        laje(x, D + 16, z, "weathered_cut_copper_slab")

# ------------------------------------------------------------ sala de mergulho (aberta), junto ao poco
for x, z in ((24, 17), (29, 17), (24, 24), (29, 24)):
    for y in range(D + 1, D + 5):
        put(x, y, z, "stripped_spruce_log", axis="y")
for z in range(18, 24):
    for y in range(D + 1, D + 5):
        put(29, y, z, "weathered_cut_copper" if y == D + 1 else parede(29, y, z))
caixa(23, 30, D + 5, D + 5, 16, 25, "weathered_cut_copper_slab", type="bottom")
for z in (19, 20, 21):                                                       # lugar dos tanques e da mascara
    put(28, D + 1, z, "yellow_concrete")
    put(28, D + 2, z, "yellow_concrete")
    put(28, D + 3, z, "stone_button", face="floor", facing="west", powered="false")
put(28, D + 1, 18, "chest", facing="west", type="single")
put(28, D + 1, 23, "barrel", facing="up", open="false")
put(28, D + 2, 23, "barrel", facing="west", open="false")
for x in (25, 26):
    escada(x, D + 1, 23, "south")
put(26, D + 4, 20, "lantern", hanging="true")

# ------------------------------------------------------------ carga, caixa de agua e telhado gasto
for x in (7, 8, 9):
    for z in (28, 29, 30):
        for y in range(D + 1, D + 5):
            put(x, y, z, "oxidized_cut_copper" if y in (D + 1, D + 4) else "weathered_copper")
        laje(x, D + 5, z, "oxidized_cut_copper_slab")
for x, z, h in ((8, 18, 2), (9, 18, 1), (8, 19, 1), (7, 22, 2), (8, 22, 1), (7, 23, 1), (11, 25, 1), (25, 41, 1), (12, 41, 2), (13, 41, 1)):
    for k in range(h):
        put(x, D + 1 + k, z, "barrel", facing=rng.choice(("up", "north", "east")), open="false")
for x, z in sorted(deque - poco):
    if (x, D + 1, z) not in B and B[x, D, z][0].endswith("planks") and fbm(x * .35, 3, z * .35) > .62:
        put(x, D + 1, z, "moss_carpet")

# ------------------------------------------------------------ cais
for z in range(2, 14):
    for x in (17, 18, 19):
        if not (x == 19 and z == 11):
            put(x, 15, z, tabua(x, 15, z))
for x in (17, 18, 19):
    escada(x, D, 13, "south")
for z in (3, 8, 12):
    for x in (16, 20):
        for y in range(6, D + 2):
            put(x, y, z, "spruce_log", axis="y")
        put(x, D + 2, z, "lantern", hanging="false")
for y in range(12, 16):                                                      # sair da agua pelo cais
    put(17, y, 1, "ladder", facing="north")
    put(17, y, 2, "stripped_spruce_log", axis="y")

# ------------------------------------------------------------ vaga do barco (o barco e uma entidade separada)
# agua livre: x 21..26, z 1..12 (6 x 12 blocos), entrada pelo norte
for z in range(4, 14):                                                       # segundo braco da doca
    for x in (27, 28):
        put(x, 15, z, tabua(x, 15, z))
for x in (27, 28):
    escada(x, D, 13, "south")
for z in (4, 9):
    for y in range(6, D + 2):
        put(29, y, z, "spruce_log", axis="y")
    put(29, D + 2, z, "lantern", hanging="false")
for z in (5, 10):                                                            # cabecos de amarracao
    put(19, D, z, "stripped_spruce_log", axis="y")
    put(27, D, z, "stripped_spruce_log", axis="y")
for x in range(21, 27):                                                      # para-choque no fundo da vaga
    put(x, 15, 13, "black_concrete" if x % 2 else "yellow_concrete")
conectar(B)
ligado = [next(p for p in B if p[1] == D)]
vis = set(ligado)
while ligado:
    x, y, z = ligado.pop()
    for a, b, c in VIZ:
        q = (x + a, y + b, z + c)
        if q in B and q not in vis:
            vis.add(q)
            ligado.append(q)
print("blocos soltos:", sorted((p, B[p][0]) for p in B if p not in vis)[:12])

ok = andar(B, (SX, SY, SZ), (28, 16, 6), AGUA)                               # comeca na doca, ao lado da vaga
for nome, p in {"cais": (18, 16, 7), "deque": (18, 17, 16), "poco (agua)": (18, 13, 20), "sala de mergulho": (27, 17, 20), "sala do radio": (15, 17, 34),
                "dormitorio": (23, 17, 33), "observacao": (14, 23, 34), "holofote": (28, 29, 34)}.items():
    print(nome, "OK" if p in ok else "BLOQUEADO")
# subir de volta: do mar ate o deque
volta = andar(B, (SX, SY, SZ), (18, 5, 20), AGUA)
print("volta do mar:", "OK" if (18, 17, 16) in volta else "BLOQUEADO")
assert not any((x, y, z) in B for x in range(21, 27) for y in range(0, 22) for z in range(0, 13)), "vaga ocupada"
COMIDA = [("bread", 24), ("cooked_cod", 16), ("baked_potato", 16), ("dried_kelp", 32), ("apple", 12), ("cooked_beef", 8)]
salvar_nbt("base_flutuante_v3.nbt", B, (SX, SY, SZ), {(25, D + 1, 33): COMIDA})
maquete("base_flutuante_v3", B, (SX, SY, SZ), AGUA + 1)

# v4: a mesma base com o barco ja parado na vaga. Blocos invisiveis dentro do casco seguram os pes do jogador no piso do barco.
B4 = dict(B)
for x in range(22, 26):
    for z in range(3, 11):
        B4[x, AGUA, z] = ("barrier", (("waterlogged", "true"),))
salvar_nbt("base_flutuante_v4.nbt", B4, (SX, SY, SZ), {(25, D + 1, 33): [("talassofobia_teste:" + n, 1) for n in ("camera_mergulho", "radar_mergulho", "hidrofone")] + COMIDA}, [("talassofobia_teste:barco", (24.0, 14.326, 6.2))])