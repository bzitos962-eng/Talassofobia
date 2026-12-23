"""Cardume de perto (uma entidade so, 9 peixes): cardume_perto.bbmodel. 'nado' em loop e 'fugir' uma vez."""
from kit import *

m = Bicho("cardume_perto", 131)
rng, CY, NP = m.rng, 40, 9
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
while len(pos) < NP:                                                  # espalhados numa elipse, sem encostar
    p = (rng.uniform(-30, 30), rng.uniform(-17, 17), rng.uniform(-42, 42))
    if (p[0] / 30) ** 2 + (p[1] / 17) ** 2 + (p[2] / 42) ** 2 < 1 and all(math.dist(p, q) > 9.5 for q in pos):
        pos.append(p)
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

T, F = 6, 1.6
for i, (px, py, pz) in enumerate(pos):
    f = pz * .05 + px * .02                                           # a onda passa pelo cardume da frente para tras
    m.pos("nado", T, f"peixe{i+1}", lambda p: (6 * sin(W(p) - f), 3 * sin(W(p) * 2 - f), 3 * sin(W(p) + i)))
    m.rot("nado", T, f"peixe{i+1}", lambda p: (5 * cos(W(p) * 2 - f), -14 * cos(W(p) - f), 6 * sin(W(p) - f)))
    m.rot("nado", T, f"rabo{i+1}", lambda p: (0, 20 * sin(W(p) * 6 + i), 0), 24)
    # fuga: todos viram para o mesmo lado e disparam, abrindo em leque
    at = .1 + .1 * (pz + 42) / 84
    foi = lambda p: max(0, (p - at) / (1 - at)) ** 1.7
    vira = lambda p: min(1, max(0, (p - at + .08) / .14))
    alvo = 28 + px * .7
    m.pos("fugir", F, f"peixe{i+1}", lambda p: (foi(p) * 260 * sin(math.radians(alvo)), foi(p) * (py * 2 - 12), -foi(p) * 260 * cos(math.radians(alvo))), 12, True)
    m.rot("fugir", F, f"peixe{i+1}", lambda p: (vira(p) * (py * .5 - 3), -alvo * vira(p), -14 * sin(pi * vira(p))), 12, True)
    m.rot("fugir", F, f"rabo{i+1}", lambda p: (0, 30 * sin(W(p) * 7 + i), 0), 24, True)
m.uma_vez("fugir", "hold")
m.salvar([raiz])
