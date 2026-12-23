"""Cardume de perto: 45 peixes de detalhe medio (corpo 3D simples) em 9 grupos. cardume_perto_v2.bbmodel."""
from kit import *

m = Bicho("cardume_perto_v2", 149)
rng, CY, GRUPOS, POR = m.rng, 44, 9, 5
RH = [(-7.6, .35), (-5, 1.9), (-1, 2.8), (3, 2), (7, .6)]


def cor_peixe(o, tom):
    def f(x, y, z, face):
        x, y, z = x - o[0], y - o[1], z - o[2]
        c = mix((34, 62, 84), (206, 220, 226), min(1, max(0, (1.5 - y) / 1.8)))
        if noise(z * 1.4 + tom * 9, y * 1.8, tom * 5) > .66:
            c = mix(c, (248, 252, 252), .5)
        if abs(z + 3.4) < .25 and y < 1.3:
            c = mix(c, (70, 74, 84), .5)
        d = math.hypot(y - .4, z + 5)
        if d < .85:
            c = (8, 10, 14) if d < .5 else (236, 226, 170)
        return mix(c, (24, 40, 56), tom * .3)
    return f


def nad(o, forma):
    def f(x, y, z, face):
        y, z = y - o[1], z - o[2]
        if face not in ("east", "west") or not forma(y, z):
            return None
        return mix((70, 98, 116), (170, 188, 194), noise(y * 2.4, z * .5, 1))
    return f


pos = []
while len(pos) < GRUPOS * POR:                                        # sem encostar um no outro
    p = (rng.uniform(-42, 42), rng.uniform(-25, 25), rng.uniform(-60, 60))
    if (p[0] / 42) ** 2 + (p[1] / 25) ** 2 + (p[2] / 60) ** 2 < 1 and all(math.dist(p, q) > 9.5 for q in pos):
        pos.append(p)
pos.sort(key=lambda p: p[2])                                          # grupos por faixa, da frente para tras
grupos, centros = [], []
for g in range(GRUPOS):
    ps = pos[g * POR:(g + 1) * POR]
    c = tuple(sum(p[k] for p in ps) / POR for k in range(3))
    centros.append(c)
    fs = []
    for i, (px, py, pz) in enumerate(ps):
        n, o = g * POR + i, (px, CY + py, pz)
        sec = lambda z: [(o[0] + curva(RH, z) * .5 * cos(pi * k / 2), o[1] + curva(RH, z) * sin(pi * k / 2), o[2] + z) for k in range(4)]
        corpo = casca(m, "peixe", [sec(z) for z in (-7.6, -4.6, 1)], cor_peixe(o, n / 45))
        corpo.append(m.cube("nadadeira", o[0] - .5, o[1] - 5, o[2] - 3, 1, 10, 6, nad(o, lambda y, z:
                     (1.8 < y < 4.4 - abs(z + .4) * .8) or (-3.8 + abs(z - 1) * .9 < y < -1.5)), share="nad"))
        rabo = casca(m, "rabo", [sec(1), sec(7)], cor_peixe(o, n / 45))
        rabo.append(m.cube("cauda", o[0] - .5, o[1] - 4, o[2] + 6, 1, 8, 5, nad(o, lambda y, z:
                    z > 5.9 and abs(y) < .6 + (z - 6) * .8 and z < 7.8 + abs(y) * .85), share="cauda"))
        fs.append(m.bone(f"peixe{n+1}", o, corpo + [m.bone(f"rabo{n+1}", (o[0], o[1], o[2] + 1), rabo)], (0, rng.uniform(-7, 7), 0)))
    grupos.append(m.bone(f"grupo{g+1}", (c[0], CY + c[1], c[2]), fs))
raiz = m.raiz(m.bone("cardume_perto", (0, CY, 0), grupos))

T, F = 6, 1.6
for g, (cx, cy, cz) in enumerate(centros):
    f = cz * .045                                                     # onda da frente para tras
    m.pos("nado", T, f"grupo{g+1}", lambda p: (7 * sin(W(p) - f), 4 * sin(W(p) * 2 - f), 4 * sin(W(p) + g)))
    m.rot("nado", T, f"grupo{g+1}", lambda p: (4 * cos(W(p) * 2 - f), -10 * cos(W(p) - f), 6 * sin(W(p) - f)))
    at, alvo = .06 + .02 * g, 12 + g * 5 + cx * .8                    # fuga em leque
    foi = lambda p: max(0, (p - at) / (1 - at)) ** 1.7
    vira = lambda p: min(1, max(0, (p - at + .06) / .15))
    m.pos("fugir", F, f"grupo{g+1}", lambda p: (foi(p) * 280 * sin(math.radians(alvo)), foi(p) * (cy * 3 - 10), -foi(p) * 280 * cos(math.radians(alvo))), 10, True)
    m.rot("fugir", F, f"grupo{g+1}", lambda p: (vira(p) * (cy * .6 - 3), -alvo * vira(p), -12 * sin(pi * vira(p))), 10, True)
for n in range(45):
    m.rot("nado", T, f"rabo{n+1}", lambda p: (0, 22 * sin(W(p) * 4 + n * 1.3), 0), 16)
    m.rot("fugir", F, f"rabo{n+1}", lambda p: (0, 30 * sin(W(p) * 4 + n * 1.3), 0), 16, True)
m.uma_vez("fugir", "hold")
m.salvar([raiz])
