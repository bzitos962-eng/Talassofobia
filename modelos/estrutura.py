"""Construcoes em blocos do Minecraft 1.21.1: grava .nbt (estrutura) e .bbmodel (maquete 1:4).
blocos = {(x, y, z): (nome, ((propriedade, valor), ...))}"""
import gzip, math, os, random, struct
from base_modelo import HERE, Modelo, mix, noise

VIZ = ((1, 0, 0), (-1, 0, 0), (0, 1, 0), (0, -1, 0), (0, 0, 1), (0, 0, -1))
LADOS = {"north": (0, 0, -1), "south": (0, 0, 1), "east": (1, 0, 0), "west": (-1, 0, 0)}
PARCIAL = ("stairs", "slab", "fence", "pane", "bars", "chain", "lantern", "ladder", "door", "button", "carpet", "rod", "_bed", "lectern", "chest", "lever")
inteiro = lambda nome: nome == "sea_lantern" or not any(k in nome for k in PARCIAL)
liga = lambda nome: nome.endswith(("_fence", "_pane", "_bars"))


def conectar(B):
    """cercas, grades e vidros se ligam aos vizinhos."""
    for (x, y, z), (nome, pr) in list(B.items()):
        if liga(nome):
            pr = dict(pr)
            for k, (a, _, c) in LADOS.items():
                v = B.get((x + a, y, z + c), ("",))[0]
                pr[k] = "true" if v and (inteiro(v) or liga(v)) else "false"
            B[x, y, z] = (nome, tuple(sorted(pr.items())))


def salvar_nbt(arquivo, B, tam, baus=None, entidades=()):
    """baus = {(x, y, z): [(item, quantidade), ...]}; entidades = [(id, (x, y, z)), ...]"""
    baus = baus or {}
    assert all(B[p][0] == "chest" for p in baus)
    txt = lambda s: struct.pack(">H", len(s.encode())) + s.encode()
    tag = lambda t, n, c: bytes([t]) + txt(n) + c
    lista = lambda t, i: bytes([t]) + struct.pack(">i", len(i)) + b"".join(i)
    num = lambda v: struct.pack(">i", v)

    def conteudo(p):
        if p not in baus:
            return b""
        itens = [tag(1, "Slot", bytes([i])) + tag(8, "id", txt(n if ":" in n else "minecraft:" + n)) + tag(3, "count", num(q)) + b"\0" for i, (n, q) in enumerate(baus[p])]
        return tag(10, "nbt", tag(8, "id", txt("minecraft:chest")) + tag(9, "Items", lista(10, itens)) + b"\0")
    paleta, indice, blocos = [], {}, []
    for p in sorted(B, key=lambda p: (p[1], p[2], p[0])):
        est = B[p]
        if est not in indice:
            indice[est] = len(paleta)
            c = tag(8, "Name", txt("minecraft:" + est[0]))
            if est[1]:
                c += tag(10, "Properties", b"".join(tag(8, k, txt(v)) for k, v in est[1]) + b"\0")
            paleta.append(c + b"\0")
        blocos.append(tag(9, "pos", lista(3, [num(v) for v in p])) + tag(3, "state", num(indice[est])) + conteudo(p) + b"\0")
    dbl = lambda v: struct.pack(">d", v)
    ents = [tag(9, "pos", lista(6, [dbl(v) for v in p])) + tag(9, "blockPos", lista(3, [num(math.floor(v)) for v in p]))
            + tag(10, "nbt", tag(8, "id", txt(i)) + b"\0") + b"\0" for i, p in entidades]
    nbt = tag(10, "", tag(3, "DataVersion", num(3955)) + tag(9, "size", lista(3, [num(v) for v in tam]))
              + tag(9, "palette", lista(10, paleta)) + tag(9, "blocks", lista(10, blocos)) + tag(9, "entities", lista(10 if ents else 0, ents)) + b"\0")
    with open(os.path.join(HERE, arquivo), "wb") as f:
        f.write(gzip.compress(nbt, 9))
    print(arquivo + ":", len(B), "blocos,", len(paleta), "estados")


COR = {"white_concrete": (206, 210, 210), "light_gray_concrete": (142, 144, 138), "red_concrete": (140, 34, 32), "yellow_concrete": (236, 172, 24),
       "black_concrete": (18, 20, 24), "spruce_planks": (114, 84, 48), "dark_oak_planks": (66, 44, 22), "stripped_spruce_log": (116, 90, 52),
       "spruce_log": (60, 40, 20), "dark_oak_log": (58, 44, 28), "copper_block": (192, 108, 80), "exposed_copper": (160, 126, 104),
       "weathered_copper": (108, 154, 110), "oxidized_copper": (84, 162, 134), "weathered_cut_copper": (110, 146, 108), "oxidized_cut_copper": (80, 154, 128),
       "exposed_cut_copper": (154, 122, 102), "weathered_copper_grate": (106, 150, 108), "iron_block": (216, 216, 216), "iron_bars": (130, 132, 130),
       "glass_pane": (150, 196, 206), "glass": (176, 214, 222), "chain": (52, 56, 70), "lantern": (250, 190, 90), "shroomlight": (244, 150, 72), "sea_lantern": (190, 220, 210),
       "barrel": (134, 100, 58), "chest": (160, 112, 38), "jukebox": (104, 70, 50), "crafting_table": (124, 80, 46), "furnace": (112, 112, 112),
       "bookshelf": (130, 100, 60), "lectern": (150, 116, 68), "red_bed": (160, 40, 36), "blue_bed": (52, 62, 160), "ladder": (128, 98, 56),
       "stone_button": (126, 126, 126), "lightning_rod": (196, 112, 82), "moss_carpet": (90, 110, 44), "spruce_door": (106, 80, 48), "lever": (110, 90, 64)}


def cor_bloco(nome, x, y, z, face):
    raiz = nome
    for s in ("_slab", "_stairs", "_fence"):
        if nome.endswith(s):
            raiz = nome[:-len(s)]
    base = next((COR[k] for k in (raiz, raiz + "_planks", raiz + "s") if k in COR), (120, 120, 120))
    u, v = (x + z, y) if face not in ("up", "down") else (x, z)
    c = mix(base, (30, 32, 32), (noise(x * 5.3, y * 5.3, z * 5.3) - .35) * .45)
    if "planks" in nome or "spruce" in nome and "log" not in nome or nome == "barrel":
        if v * 4 % 1 < .24 or (u + .5 * (math.floor(v * 4) % 2)) % 1 < .1:
            c = mix(c, (26, 18, 10), .4)
    elif "cut_copper" in nome:
        if v * 2 % 1 < .2 or u * 2 % 1 < .16:
            c = mix(c, (30, 50, 44), .3)
    elif "log" in nome and u * 4 % 1 < .25:
        c = mix(c, (24, 16, 8), .35)
    elif "concrete" in nome and "yellow" not in nome and "black" not in nome:      # ferrugem escorrida
        n = noise(u * 2.6, v * .35, 7)
        if n > .6:
            c = mix(c, (128, 74, 38), min(.7, (n - .6) * 3.4))
    if "grate" in nome and u * 4 % 1 > .3 and v * 4 % 1 > .3:
        c = mix(c, (16, 24, 22), .75)
    if nome == "bookshelf" and face not in ("up", "down") and .12 < v % .5 < .42:
        c = ((130, 40, 36), (44, 70, 120), (60, 100, 50), (150, 130, 70))[int(u * 8) % 4]
    if nome == "jukebox" and face not in ("up", "down"):                          # vira o radio na maquete
        c = (28, 34, 34) if .2 < u % 1 < .55 and .3 < v % 1 < .75 else (90, 220, 120) if u % 1 > .7 and .5 < v % 1 < .75 else c
    return c


def formas(nome, pr):
    """caixas em unidades (bloco = 4), sempre com lados inteiros."""
    f = pr.get("facing", "north")
    fino = {"north": (0, 0, 3, 4, 4, 1), "south": (0, 0, 0, 4, 4, 1), "west": (3, 0, 0, 1, 4, 4), "east": (0, 0, 0, 1, 4, 4)}
    if "stairs" in nome:
        alto = pr["half"] == "top"
        return [(0, 2 if alto else 0, 0, 4, 2, 4), {"east": (2, 0, 0, 2, 4, 4), "west": (0, 0, 0, 2, 4, 4), "south": (0, 0, 2, 4, 4, 2), "north": (0, 0, 0, 4, 4, 2)}[f]]
    if "slab" in nome:
        return [(0, 2 if pr["type"] == "top" else 0, 0, 4, 2, 4)]
    if liga(nome):
        r, on = [(1.5, 0, 1.5, 1, 4, 1)], lambda k: pr.get(k) == "true"
        ys = ((1, 1), (3, 1)) if nome.endswith("fence") else ((0, 4),)
        for a, h in ys:
            if on("east") or on("west"):
                x0, x1 = 0 if on("west") else 2, 4 if on("east") else 2
                r.append((x0, a, 1.5, x1 - x0, h, 1))
            if on("north") or on("south"):
                z0, z1 = 0 if on("north") else 2, 4 if on("south") else 2
                r.append((1.5, a, z0, 1, h, z1 - z0))
        return r
    if "ladder" in nome or "door" in nome:
        return [fino[f]]
    if "_bed" in nome:
        return [(0, 0, 0, 4, 2, 4)]
    if "carpet" in nome:
        return [(0, 0, 0, 4, 1, 4)]
    if nome == "chest":
        return [(.5, 0, .5, 3, 3, 3)]
    if nome == "lantern":
        return [(1, 1 if pr.get("hanging") == "true" else 0, 1, 2, 2, 2)]
    if nome == "lectern":
        return [(1, 0, 1, 2, 3, 2), (0, 3, 0, 4, 1, 4)]
    if nome == "stone_button":
        return [(1, 0, 1, 2, 1, 2)]
    return [(1.5, 0, 1.5, 1, 4, 1)]                                               # corrente, para-raios


def maquete(nome_arq, B, tam, piso, U=4, tw=1024):
    """piso = y que fica no zero da grade do Blockbench."""
    m, rng = Modelo(nome_arq, tw=tw, res=2, seed=5), random.Random(5)
    OX, OZ = tam[0] / 2, tam[2] / 2
    cheio = {p for p in B if inteiro(B[p][0]) and B[p][0] != "water"}
    oculto = {p for p in cheio if all((p[0] + a, p[1] + b, p[2] + c) in cheio for a, b, c in VIZ)}
    falta, partes = set(cheio), {"submerso": [], "base": [], "detalhes": []}
    N = {"east": (-.02, 0, 0), "west": (.02, 0, 0), "up": (0, -.02, 0), "down": (0, .02, 0), "north": (0, 0, .02), "south": (0, 0, -.02)}

    def pintor(x, y, z, face):
        d = N[face]
        x, y, z = x / U + OX + d[0], y / U + piso + d[1], z / U + OZ + d[2]
        b = B.get((math.floor(x), math.floor(y), math.floor(z)))
        if b and b[0] == "glass":                                              # vidro: so a moldura e um reflexo
            u, v = ((x, z) if face in ("up", "down") else (x + z, y))
            u, v = u % 1, v % 1
            if .13 < u < .87 and .13 < v < .87 and not (.55 < u + v < .7 and u < .5):
                return None
        return cor_bloco(b[0], x, y, z, face) if b else None

    for p in sorted(cheio, key=lambda p: (p[1], p[2], p[0])):
        if p not in falta:
            continue
        x, y, z = p
        ok = lambda q: q in falta and (q[1] < piso) == (y < piso)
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
        if not all(c in oculto for c in cel):
            partes["submerso" if y < piso else "base"].append(m.cube("bloco", (x - OX) * U, (y - piso) * U, (z - OZ) * U,
                                                                      (x1 - x + 1) * U, (y1 - y + 1) * U, (z1 - z + 1) * U, pintor))
    for (x, y, z), (nome, pr) in sorted(B.items()):
        if (x, y, z) in cheio or nome == "water":
            continue
        pr = dict(pr)

        def sh(a, b, c, face, nome=nome, y=y):
            a, b, c = a / U + OX, b / U + piso, c / U + OZ
            if nome == "ladder" and face not in ("up", "down") and b * 4 % 2 > 1 and .2 < (a + c) % 1 < .8:
                return None
            if nome == "glass_pane" and noise(a * 3, b * 3, c * 3) > .5:
                return (190, 222, 228)
            if nome.endswith("_bed") and pr.get("part") == "head" and face == "up":
                return (224, 224, 218)
            return cor_bloco(nome, a, b, c, face)
        for i, (a, b, c, w, h, d) in enumerate(formas(nome, pr)):
            partes["submerso" if y < piso else "detalhes"].append(m.cube(nome, (x - OX) * U + a, (y - piso) * U + b, (z - OZ) * U + c, w, h, d, sh))
    m.salvar([m.bone(k, (0, 0, 0), v) for k, v in partes.items()])


def andar(B, tam, inicio, agua):
    """onde uma pessoa chega andando, pulando 1 bloco, por escadas de mao e nadando."""
    passa = lambda p: p not in B or any(k in B[p][0] for k in ("door", "ladder", "carpet", "button", "water"))
    mao = lambda p: p in B and B[p][0] == "ladder"
    nada = lambda p: p[1] <= agua and passa(p)
    apoio = lambda p: mao(p) or nada(p) or not passa((p[0], p[1] - 1, p[2]))
    cabe = lambda p: 0 <= p[0] < tam[0] and 0 <= p[2] < tam[2] and 0 <= p[1] < tam[1] + 2 and passa(p) and passa((p[0], p[1] + 1, p[2]))
    alto = lambda p: "fence" in B.get((p[0], p[1] - 1, p[2]), ("",))[0]           # nao se pula cerca
    visto, fila = {inicio}, [inicio]
    while fila:
        x, y, z = p = fila.pop()
        prox = [(x + a, y, z + c) for a, _, c in LADOS.values()]
        prox += [(x + a, y + 1, z + c) for a, _, c in LADOS.values() if passa((x, y + 2, z)) and not alto((x + a, y + 1, z + c))]
        prox += [(x + a, y - k, z + c) for a, _, c in LADOS.values() for k in (1, 2, 3) if all(cabe((x + a, y - j, z + c)) for j in range(k))]
        if mao(p) or nada(p):
            prox += [(x, y + 1, z), (x, y - 1, z)]
        elif mao((x, y - 1, z)):
            prox.append((x, y - 1, z))
        for q in prox:
            if q not in visto and cabe(q) and (apoio(q) or mao((q[0], q[1] - 1, q[2]))):
                visto.add(q)
                fila.append(q)
    return visto
