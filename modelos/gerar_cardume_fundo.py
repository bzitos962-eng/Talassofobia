"""Cardume de fundo: 224 peixes bem simples (1 cubo cada, textura repetida) em 14 grupos. So para ver de longe."""
from kit import *

m = Bicho("cardume_fundo", 137)
rng, CY, GRUPOS, POR = m.rng, 70, 14, 16


def peixe(o, tom):
    def f(x, y, z, face):
        if face not in ("east", "west"):
            return None
        y, z = y - o[1], z - o[2]
        corpo = abs(y) < 2.3 * math.sqrt(max(0, 1 - ((z + 1.4) / 4.8) ** 2))
        rabo = 2.6 < z < 5.6 and abs(y) < .5 + (z - 2.8) * .75 and z < 4.4 + abs(y) * .6
        if not (corpo or rabo):
            return None
        if math.hypot(y - .4, z + 4.2) < .6:
            return (10, 14, 18)
        c = mix((30, 56, 76), (170, 190, 200), min(1, max(0, (1.1 - y) / 1.8)))
        return mix(c, (24, 44, 60), tom * .3)
    return f


grupos = []
for g in range(GRUPOS):
    a, r = 2 * pi * g / GRUPOS + rng.uniform(-.2, .2), rng.uniform(.25, .8)
    c = (105 * r * cos(a), CY + rng.uniform(-34, 34), 135 * r * sin(a))
    ps = []
    for i in range(POR):
        o = tuple(c[k] + rng.gauss(0, (17, 10, 24)[k]) for k in range(3))
        v = (i + g) % 4
        ps.append(m.cube("peixe", o[0] - .5, o[1] - 3, o[2] - 7, 1, 6, 13, peixe(o, v / 4), rot=(rng.uniform(-6, 6), rng.uniform(-13, 13), 0),
                         origin=o, share=f"p{v}"))
    grupos.append(m.bone(f"grupo{g+1}", c, ps))
raiz = m.raiz(m.bone("cardume_fundo", (0, CY, 0), grupos))
T = 8
for g in range(GRUPOS):
    f = g * 1.7
    m.pos("nado", T, f"grupo{g+1}", lambda p: (9 * sin(W(p) + f), 5 * sin(W(p) * 2 + f), 8 * cos(W(p) + f)))
    m.rot("nado", T, f"grupo{g+1}", lambda p: (3 * cos(W(p) * 2 + f), 9 * sin(W(p) + f + 1), 0))
m.salvar([raiz])
