"""Relevo do fundo do mar: montanha, agulhas, arco e pedras soltas (.nbt para o jogo, .bbmodel como maquete).
As formas encostam no fundo em y = RAIZ; abaixo disso ha uma raiz de pedra, para nunca flutuar em ladeira. A agua em volta nao entra no arquivo, entao a estrutura nao apaga o mar."""
import math, random, sys
import estrutura
from base_modelo import fbm, noise
from estrutura import VIZ, maquete, salvar_nbt

estrutura.COR.update({"stone": (112, 114, 116), "andesite": (128, 130, 130), "tuff": (96, 98, 90), "deepslate": (62, 64, 70), "cobblestone": (104, 106, 106),
                      "gravel": (124, 118, 114), "mossy_cobblestone": (92, 108, 78)})


def pintar(P, semente):
    B = {}
    for (x, y, z) in P:
        veio = fbm(x * .09 + semente, y * .16, z * .09)
        n = noise(x * .8 + semente, y * .8, z * .8)
        nome = "deepslate" if y - RAIZ + veio * 14 < 12 else "tuff" if veio > .58 else "andesite" if veio < .4 else "stone"
        if (x, y + 1, z) not in P:                                    # patamares juntam cascalho e limo
            nome = "gravel" if n > .62 else "mossy_cobblestone" if n < .3 else nome
        elif n > .74:
            nome = "cobblestone"
        B[x, y, z] = (nome, ())
    return B


def limpar(P):
    """tira o que ficou solto do chao."""
    visto, fila = set(), [p for p in P if p[1] == 0]
    visto.update(fila)
    while fila:
        x, y, z = fila.pop()
        for a, b, c in VIZ:
            q = (x + a, y + b, z + c)
            if q in P and q not in visto:
                visto.add(q)
                fila.append(q)
    return visto


def montanha(L=47, H=42):
    P, c = set(), (L - 1) / 2
    for x in range(L):
        for z in range(L):
            dx, dz = (x - c) / c, (z - c) / c
            r = math.hypot(dx * (1 + .25 * dz), dz) * (1 + .5 * (fbm(x * .11, 3, z * .11) - .5))
            crista = 1 - abs(2 * fbm(x * .07 + 9, 1, z * .07) - 1)
            h = H * max(0, 1 - r) ** 1.25 * (.55 + .75 * crista) + 3 * (noise(x * .5, 0, z * .5) - .5)
            h = h - (h % 5) * .45 if h > 6 else h                     # degraus de rocha
            P.update((x, y, z) for y in range(int(min(H, h)) if r < 1 else 0))
    return P, (L, H, L)


def agulhas(L=33, H=38):
    P, rng = set(), random.Random(4)
    for cx, cz, h, r in ((15, 15, 37, 6.4), (24, 10, 25, 4.6), (9, 24, 29, 5), (24, 24, 17, 4.8), (7, 9, 13, 4)):
        ix, iz = rng.uniform(-.09, .09), rng.uniform(-.09, .09)
        for y in range(h):
            raio = r * (1 - y / h) ** .62 * (.82 + .4 * noise(cx, y * .3, cz)) + .5
            mx, mz = cx + ix * y, cz + iz * y
            for x in range(L):
                for z in range(L):
                    if math.hypot(x - mx, z - mz) < raio * (.8 + .45 * noise(x * .45, y * .25, z * .45)):
                        P.add((x, y, z))
    return P, (L, H, L)


def arco(L=37, H=24, W=15):
    P = set()
    for i in range(400):
        a = math.pi * i / 399
        mx, my, mz = 18 - 13 * math.cos(a), 19 * math.sin(a) ** .8 - 1, 7 + 1.6 * math.sin(a * 2)
        raio = 4.6 - 1.7 * math.sin(a)
        for x in range(int(mx - 6), int(mx + 7)):
            for y in range(max(0, int(my - 6)), int(my + 7)):
                for z in range(int(mz - 6), int(mz + 7)):
                    if math.dist((x, y, z), (mx, my, mz)) < raio * (.78 + .45 * noise(x * .4, y * .4, z * .4)) and 0 <= x < L and y < H and 0 <= z < W:
                        P.add((x, y, z))
    return P, (L, H, W)


def pedras(L=25, H=8):
    P = set()
    for cx, cz, r in ((7, 8, 4.6), (16, 6, 2.8), (18, 16, 5.4), (8, 18, 3), (12, 13, 1.8), (22, 9, 1.6), (4, 14, 1.5)):
        for x in range(L):
            for y in range(H):
                for z in range(L):
                    if math.dist((x, y * 1.25, z), (cx, r * .35, cz)) < r * (.8 + .4 * noise(x * .5, y * .5, z * .5)):
                        P.add((x, y, z))
    return P, (L, H, L)


RAIZ = 24                                                     # quanto a pedra desce por baixo do chao (igual ao start_height das estruturas)


def enraizar(P, L, W):
    """desce a base RAIZ blocos, alargando aos poucos, para encostar no chao mesmo em ladeira"""
    base = {(x, z) for x, y, z in P if y == 0}
    dist = {p: 0.0 for p in base}
    fila = sorted(dist)
    while fila:                                               # distancia ate a base
        prox = []
        for x, z in fila:
            for a, c in ((1, 0), (-1, 0), (0, 1), (0, -1)):
                q = (x + a, z + c)
                if q not in dist and 0 <= q[0] < L and 0 <= q[1] < W and dist[x, z] < 10:
                    dist[q] = dist[x, z] + 1
                    prox.append(q)
        fila = prox
    r = {(x, y + RAIZ, z) for x, y, z in P}
    for (x, z), d in dist.items():
        for k in range(1, RAIZ + 1):
            if d <= k * .42 + 2.4 * (noise(x * .35, k * .3, z * .35) - .5):
                r.add((x, RAIZ - k, z))
    return r


FORMAS = {"rocha_montanha": montanha, "rocha_agulhas": agulhas, "rocha_arco": arco, "rocha_pedras": pedras}
for i, nome in enumerate(sys.argv[1:] or FORMAS):
    P, tam = FORMAS[nome]()
    P, tam = limpar(enraizar(limpar(P), tam[0], tam[2])), (tam[0], tam[1] + RAIZ, tam[2])
    B = pintar(P, 11 + 7 * i)
    assert all(0 <= p[k] < tam[k] for p in B for k in range(3))
    salvar_nbt(nome + ".nbt", B, tam)
    maquete(nome, B, tam, RAIZ)
