"""Enguia das ruinas (moreia gigante): enguia.bbmodel. Frente = -Z."""
from kit import *

m = Bicho("enguia", 83)
CY, COMP = 16, 216
RY = [(-1, 10), (45, 11), (120, 8.5), (180, 5), (216, .8)]
RX = [(-1, 7.5), (45, 7.8), (120, 5.6), (180, 2.4), (216, .5)]
A, B, C = (150, 132, 70), (54, 44, 28), (206, 190, 128)


def pele(x, y, z):
    n = fbm(x * .1, y * .1, z * .07)
    c = mix(A, C, max(0, (CY - y) / 11) * .6 + (n - .5) * .5)
    v = noise(x * .3, y * .3, z * .3) * .7 + noise(x * .7, y * .7, z * .7) * .3    # malha de leopardo
    if v < .47:
        c = mix(c, B, min(.9, (.47 - v) * 9))
    c = mix(c, (74, 92, 58), max(0, fbm(x * .05 + 7, y * .05, z * .03) - .5) * 1.4)   # limo
    k = noise(x * 2.3, y * 2.3, z * 2.3)
    c = mix(c, (24, 20, 14), (k - .56) * .7)
    if z < -1 and abs(noise(x * .4, y * .5, z * .12 + 3) - .5) < .03:
        c = mix(c, (30, 24, 16), .4)
    if math.hypot(z - 9, y - CY + 1) < 2.6:                   # abertura da guelra
        c = mix((18, 10, 10), c, math.hypot(z - 9, y - CY + 1) / 3.4)
    return c


def boca(x, y, z, f):
    n = fbm(x * .3, y * .3, z * .3)
    return mix((190, 120, 100), (60, 18, 24), .1 + n * .6 + max(0, z + 16) / 24)


N = 36
pts = [(0, CY, -1 + COMP * i / N) for i in range(N + 1)]
extras = {}
for g in range(12):
    z0, z1 = pts[g * 3][2], pts[g * 3 + 3][2]
    lst = []
    for sg, alt in ((1, 8), (-1, 5)):
        if sg < 0 and g < 4:
            continue
        ry = max(curva(RY, z0), curva(RY, z1))
        H = math.ceil(ry + alt + 1)

        def sh(x, y, z, f, sg=sg, alt=alt):
            if f not in ("east", "west"):
                return None
            h = (y - CY) * sg - curva(RY, z)
            lim = alt * min(1, max(0, (z - (12 if sg > 0 else 84)) / 20)) * (1 if z < 200 else max(.3, (222 - z) / 22))
            lim *= .86 + .14 * abs(sin(z * .8)) + .1 * (noise(z * .3, sg, 2) - .5)
            if h > lim:
                return None
            c = mix(pele(x, y, z), (70, 74, 42), .3)
            if z % 3 < .7:
                c = mix(c, (30, 26, 16), .45)
            return mix(c, (214, 200, 130), .7) if h > lim - 1 else c
        lst.append(m.cube("barbatana", -.5, CY if sg > 0 else CY - H, z0, 1, H, z1 - z0 + .01, sh))
    extras[g] = lst
corpo = cadeia(m, "corpo", pts, [(curva(RY, p[2]), curva(RX, p[2])) for p in pts],
               lambda s, a, x, y, z, f: (24, 6, 11) if f == "dentro" else pele(x, y, z), 3, 10, (0, 1, 0), extras)

lab = lambda z: CY - 1.5 + 1.2 * min(1, max(0, -z / 34))
c = Cabeca(m, [1, -6, -13, -20, -26, -31, -35],
           [(-35, CY + 2), (-31, CY + 4.4), (-20, CY + 8), (-9, CY + 11.4), (1, CY + 10)],
           [(-35, 1.4), (-31, 3.4), (-20, 5.6), (-9, 7.6), (1, 7.5)], lab,
           [(2, 7.7, CY - 1.5, 9), (-8, 7.6, CY - 1.4, 8), (-17, 6, CY - 1, 6), (-25, 4.4, CY - .7, 4.6), (-30, 3, CY - .4, 3.4),
            (-32.6, 1.5, CY - .3, 2.4), (-33.4, .4, CY - .3, 1.4)], .13, pele, boca, 10, 2.6)
agulhas(m, c.linha_cima((-8, -13, -20, -26, -31, -34), .8), 18, -1, (3, 5), c.cranio, grossura=.5)
agulhas(m, c.linha_baixo(.8), 18, 1, (3, 5), c.mand, grossura=.5)
agulhas(m, [(0, CY + 1, -30), (0, CY + 1.6, -14)], 4, -1, (3, 4.4), c.cranio, grossura=.7, nome="meio")
for s in (1, -1):
    ex = c.lado(CY + 5, -20)
    c.cranio += olho(m, "olho", (s * (ex - .7), CY + 5, -20), 2.1, (238, 232, 206), (150, 130, 80), .42)
    c.cranio += cadeia(m, f"narina{'e' if s > 0 else 'd'}", [(s * 1.6, CY + 3, -33), (s * 2.4, CY + 5.4, -36)], [.6, .45],
                       lambda q, a, x, y, z, f: mix((214, 170, 70), (40, 28, 18), q / 3.4), 1, 5)["children"]
fundo = m.cube("garganta", -8, CY - 11, 0, 16, 22, 1, lambda x, y, z, f: (30, 8, 12) if (x / 7.3) ** 2 + ((y - CY) / 9.8) ** 2 < 1 else None)
mand = m.bone("mandibula", (0, CY - 1, 1), c.mand, (-12, 0, 0))
cab = m.bone("cabeca", (0, CY, 2), c.cranio + [fundo, mand])
raiz = m.raiz(m.bone("enguia", (0, CY, 30), [cab, corpo]))


def ondula(an, T, amp, voltas, k):
    m.rot(an, T, "cabeca", lambda p: (0, 7 * amp * sin(W(p) * voltas + .9), 0), k)
    for j in range(1, 13):
        m.rot(an, T, f"corpo{j}", lambda p: (0, amp * (5 + 10 * j / 12) * sin(W(p) * voltas - j * .72), 0), k)


ondula("nado", 3.6, 1.15, 1, 8)
m.rot("nado", 3.6, "mandibula", lambda p: (-3 + 5 * sin(W(p)), 0, 0))
m.rot("nado", 3.6, "enguia", lambda p: (0, 3 * sin(W(p)), 3 * sin(W(p) + 1)))
TA = .9
bote = [(0, 0), (.28, -.35), (.5, 1), (.62, 1), (1, 0)]
abre = [(0, 0), (.3, .7), (.48, 1), (.58, -.3), (1, 0)]
for j in range(1, 13):                                        # encolhe em S e estica
    m.rot("ataque", TA, f"corpo{j}", lambda p: (0, 24 * sin(j * 1.05) * max(0, -curva(bote, p)) * 2.6 * (1 if j < 9 else .3), 0), 10)
m.pos("ataque", TA, "enguia", lambda p: (0, 0, -42 * curva(bote, p)), 10)
m.rot("ataque", TA, "cabeca", lambda p: (12 * max(0, curva(abre, p)), 0, 0), 10)
m.rot("ataque", TA, "mandibula", lambda p: (-34 * curva(abre, p), 0, 0), 10)
m.uma_vez("ataque")
m.salvar([raiz])
