"""Peixe pequeno, sozinho (o mesmo do cardume_perto): peixe.bbmodel. O jogo balanca o osso rabo1. Tres cores: peixe_1, peixe_2 e peixe_3.png"""
from kit import *

m = Bicho("peixe", 131)
rng, CY, NP = m.rng, 5, 1
RH = [(-8, .3), (-6, 1.7), (-2, 2.9), (3, 2.3), (7, .8)]


def cor_peixe(o, tom):
    def f(x, y, z, face):
        if face == "dentro":
            return (60, 70, 80)
        x, y, z = x - o[0], y - o[1], z - o[2]
        c = mix((34, 62, 84), (206, 220, 226), min(1, max(0, (1.7 - y) / 1.8)))
        c = mix(c, (248, 252, 252), .55) if noise(z * 1.7 + tom * 9, y * 2.2, tom * 5) > .62 else c        # escamas que brilham
        if abs(y - .7) < .25 and z > -4.5:
            c = mix(c, (30, 50, 66), .5)
        if abs(z + 4) < .22 and y < 1.4:
            c = mix(c, (70, 74, 84), .55)                                                              # guelra
        d = math.hypot(y - .5, z + 5.6)
        if d < .85:
            c = (8, 10, 14) if d < .5 else (236, 226, 170)
        return mix(c, (24, 40, 56), tom * .25)
    return f


def nad(o, forma):
    def f(x, y, z, face):
        if face not in ("east", "west"):
            return None
        y, z = y - o[1], z - o[2]
        if not forma(y, z):
            return None
        return mix((70, 98, 116), (170, 188, 194), noise(y * 2.4, z * .5, 1))
    return f


peixes, pos = [], []
pos.append((0, 0, 0))
for i, (px, py, pz) in enumerate(pos):
    o = (px, CY + py, pz)
    sec = lambda z: [(o[0] + curva(RH, z) * .48 * cos(2 * pi * (k + .5) / 6), o[1] + curva(RH, z) * sin(2 * pi * (k + .5) / 6), o[2] + z) for k in range(6)]
    c = casca(m, "peixe", [sec(z) for z in (-8, -5.6, -2, 2)], cor_peixe(o, i / NP))
    c.append(m.cube("nadadeira", o[0] - .5, o[1] - 5, o[2] - 3, 1, 10, 7, nad(o, lambda y, z:
             (2 < y < 4.6 - abs(z + .4) * .8) or (-3.9 + abs(z - 1.4) * .9 < y < -1.6))))
    r = casca(m, "rabo", [sec(2), sec(7)], cor_peixe(o, i / NP))
    r.append(m.cube("cauda", o[0] - .5, o[1] - 4, o[2] + 6, 1, 8, 5, nad(o, lambda y, z:
             z > 5.9 and abs(y) < .6 + (z - 6) * .8 and z < 7.8 + abs(y) * .85)))
    peixes.append(m.bone(f"peixe{i+1}", o, c + [m.bone(f"rabo{i+1}", (o[0], o[1], o[2] + 2), r)]))
raiz = m.raiz(m.bone("cardume", (0, CY, 0), peixes))

m.rot("nado", 1, "rabo1", lambda p: (0, 20 * sin(W(p)), 0), 8)
m.salvar([raiz])
