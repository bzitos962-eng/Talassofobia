"""Arraia-manto gigante: arraia.bbmodel. Frente = -Z."""
from kit import *

m = Bicho("arraia", 113)
CY = 24
DORSO, DORSO2, VENTRE = (22, 28, 38), (52, 62, 76), (206, 208, 202)


def pele(x, y, z, baixo):
    n = fbm(x * .05, y * .05, z * .05)
    g = noise(x * 1.9, y * 1.9, z * 1.9)
    if baixo:
        c = mix(VENTRE, (150, 156, 160), n * .7)
        if noise(x * .22 + 5, 1, z * .22) > .74 and z > -8:          # manchas unicas de cada manta
            c = mix(c, (34, 38, 46), .85)
        c = mix(c, (60, 66, 76), max(0, abs(x) - 62) / 60)
        for k in range(5):                                          # fendas das guelras
            zz = -12 + k * 5 + abs(abs(x) - 11) * .25
            if 5 < abs(x) < 17 - k and abs(z - zz) < .8:
                c = (52, 24, 30)
    else:
        c = mix(DORSO, DORSO2, n * 1.3 - .25)
        ombro = math.hypot((abs(x) - 21) / 15, (z + 10 + abs(x) * .15) / 6)   # faixas claras nos ombros
        c = mix(c, (176, 184, 188), max(0, 1 - ombro) * 1.1 * (.6 + n * .5))
        if noise(x * .5, 3, z * .5) > .8:
            c = mix(c, (96, 108, 120), .35)
    return mix(c, (8, 10, 14), max(0, g - .58) * .8)


fora = lambda x, y, z, f: (26, 12, 18) if f == "dentro" else pele(x, y, z, y < CY - .5)
RX = [(-31, 13), (-20, 17), (4, 18), (30, 10), (46, 3), (52, 1.5)]
RT = [(-31, 3.2), (-16, 8), (6, 9.5), (30, 5.5), (46, 2.4), (52, 1.4)]
sec = lambda z, e=1: [(curva(RX, z) * e * cos(2 * pi * i / 14), CY + curva(RT, z) * e * sin(2 * pi * i / 14) * (1 if i < 7 else .75), z) for i in range(14)]
corpo = casca(m, "corpo", [sec(z) for z in (-31, -25, -17, -7, 5, 17, 30, 42, 52)], fora)
corpo += casca(m, "labio", [sec(-31), [(x * .9, CY + (y - CY) * .62, -32.4) for x, y, z in sec(-31)]], fora)
corpo += casca(m, "boca", [[(x * .9, CY + (y - CY) * .62, -32.2) for x, y, z in sec(-31)], [(x * .8, CY + (y - CY) * .5, -20) for x, y, z in sec(-31)]],
               lambda x, y, z, f: mix((92, 52, 58), (14, 6, 10), (z + 32) / 9 + (.35 if int(x * .9) % 2 else 0)), vira=True)
corpo.append(m.cube("garganta", -11, CY - 3, -21, 22, 6, 1, lambda x, y, z, f: (12, 5, 8) if (x / 10.6) ** 2 + ((y - CY) / 2.4) ** 2 < 1 else None))
for s in (1, -1):
    corpo += olho(m, "olho", (s * 14.6, CY + 1, -24), 2.6, (92, 78, 52), (30, 26, 24), .5)
corpo += asa(m, "dorsal", "y", 1, CY + 4, 0, 10, lambda t: 34 + 9 * t, lambda t: 46 + 4 * t, 2.4,
             lambda s, k, x, y, z, f: pele(x, y, z, False), (0, .5, 1))

VAO = 98
fr = lambda t: -27 + 6 * t + 40 * t ** 2.4
tr = lambda t: lerp(36, 24, min(1, t * 1.6)) - 6 * sin(pi * t) + 14 * t ** 3 + 1.2
cor = lambda s, k, x, y, z, f: mix(pele(x, y, z, f == "down"), (12, 14, 20), max(0, .06 - min(k, 1 - k)) * 8)
CORTES = [(0, .12, .24), (.23, .36, .48), (.47, .6, .72), (.71, .85, 1)]
for s, l in ((1, "esq"), (-1, "dir")):
    filho = []
    for j in range(3, -1, -1):
        filho = [m.bone(f"asa_{l}{j+1}", (s * (12 + VAO * CORTES[j][0]), CY, 0), asa(m, "asa", "x", s, 12, CY, VAO, fr, tr, 9, cor, CORTES[j]) + filho)]
    corpo += filho
    pts = [(s * 13, CY, -28), (s * 14.5, CY - .5, -36), (s * 13, CY - 2, -43), (s * 9.5, CY - 3.5, -48)]      # chifres (nadadeiras da cabeca)
    corpo.append(cadeia(m, f"chifre_{l}", pts, [(4.4, 1.3), (4.2, 1.2), (3.2, 1), (1, .5)],
                        lambda q, a, x, y, z, f, s=s: (26, 12, 18) if f == "dentro" else pele(x, y, z, x * s < 13 - q * .12), 1, 6, (0, 1, 0)))
corpo.append(cadeia(m, "cauda", [(0, CY, 49 + 11 * i) for i in range(11)], [lerp(1.7, .3, i / 10) for i in range(11)],
                    lambda q, a, x, y, z, f: mix(pele(x, y, z, False), (120, 128, 134), .4 if (q % 9) < .8 else 0), 2, 5))
raiz = m.raiz(m.bone("arraia", (0, CY, 5), corpo))


def voo(an, T, amp, k=8):
    m.pos(an, T, "arraia", lambda p: (0, -4 * amp * sin(W(p) - .3), 0), k)
    m.rot(an, T, "arraia", lambda p: (3 * amp * sin(W(p) - 1.2), 0, 0), k)
    for s, l in ((1, "esq"), (-1, "dir")):
        for j in range(1, 5):
            m.rot(an, T, f"asa_{l}{j}", lambda p: (2 * sin(W(p) - j * .6), 0, s * amp * (9 + 2.6 * j) * sin(W(p) - (j - 1) * .62)), k)
        for j in range(1, 4):
            m.rot(an, T, f"chifre_{l}{j}", lambda p: (4 * sin(W(p) - j * .5), s * 4 * sin(W(p) + j), 0), 6)
    for j in range(1, 6):
        m.rot(an, T, f"cauda{j}", lambda p: (3 * amp * sin(W(p) - 1 - j * .6), 4 * sin(W(p) - j * .6), 0), 6)


voo("nado", 4.6, 1)
voo("fugir", 1.5, 1.55)
m.salvar([raiz])
