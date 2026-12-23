"""Agua-viva gigante: agua_viva.bbmodel + .png, com animacao 'nado' (pulsar).
Pecas de dentro sao criadas primeiro para a transparencia desenhar certo."""
import math
from base_modelo import Modelo, fbm, lerp, mix, noise

m = Modelo("agua_viva", tw=1024, res=3, seed=5)
rng = m.rng
BASE = 32                     # altura da borda do sino
R, H = 50, 44                 # raio e altura do sino
T = 5.0
pi, sin, cos = math.pi, math.sin, math.cos
GLOW = (130, 236, 232)


# ------------------------------------------------------------ cupula
def dome(name, rad, hei, n, rows, end, paint, y0=BASE):
    """casca lisa: paineis inclinados, recortados em gomos."""
    pts = [(rad * sin(end * i / rows) ** .92, y0 + hei * cos(end * i / rows)) for i in range(rows + 1)]
    half, wedges = pi / n, []
    total = sum(math.dist(a, b) for a, b in zip(pts, pts[1:]))
    for a in range(n):
        az, kids, run = 2 * pi * a / n, [], 0
        for (r0, y_0), (r1, y_1) in zip(pts, pts[1:]):
            L = math.dist((r0, y_0), (r1, y_1))
            w = math.ceil(2 * max(r0, r1) * math.tan(half)) + 1

            def sh(x, y, z, face, r0=r0, r1=r1, y_0=y_0, y_1=y_1, L=L, run=run, az=az):
                if face not in ("up", "down"):
                    return None
                t = (z - r0) / L
                if t > 1.02:
                    return None
                r = lerp(r0, r1, t)
                if abs(x) > r * math.tan(half) + .17:
                    return None
                th = az + math.atan2(x, max(.01, r))
                return paint(th, r, lerp(y_0, y_1, t), (run + t * L) / total, face)
            kids.append(m.cube(name, -w / 2, y_0 - .5, r0, w, 1, math.ceil(L), sh,
                               rot=(math.degrees(math.atan2(y_0 - y_1, r1 - r0)), 0, 0), origin=(0, y_0, r0)))
            run += L
        wedges.append(m.bone(f"{name}_{a+1}", (0, y0, 0), kids, (0, math.degrees(az), 0)))
    return wedges


def p_outer(th, r, y, s, face):
    x, z = r * sin(th), r * cos(th)
    n = fbm(x * .07, y * .07, z * .07)
    c = mix((150, 176, 196), (92, 104, 140), s + (n - .5))
    al = lerp(118, 172, s) + (n - .5) * 60
    k = (th / (2 * pi) * 16) % 1                                  # 16 faixas em V, como agua-viva bussola
    d = abs(k - .5)
    vw = max(0, (s - .3) * .42) * (1 + .35 * (noise(th * 9, s * 9, 1) - .5))
    if s > .3 and abs(d - vw) < .035 + .05 * s:
        c, al = mix(c, (122, 44, 48), .75), al + 40
    elif s > .3 and d < vw:
        c, al = mix(c, (150, 84, 72), .3), al + 12
    if s < .17:                                                   # disco central
        c, al = mix(c, (118, 52, 58), .5 * (1 - abs(s - .13) * 12)), al + 10
    can = abs(((k * 6 + (noise(th * 7, s * 7, 4) - .5) * 1.6) % 1) - .5)   # canais finos ramificados
    if can < .06 and s > .2:
        c = mix(c, (206, 222, 230), .4)
    if noise(x * .55, y * .55, z * .55) > .76:                    # verrugas claras
        c, al = mix(c, (214, 214, 204), .5), al + 25
    fine = noise(x * 1.5, y * 1.5, z * 1.5)
    c = mix(c, (50, 60, 84), (fine - .6) * .5)
    if s > .93:
        c, al = mix(c, GLOW, (s - .93) * 6), al + 30
    return (*c, al if face == "up" else al * .55)


def p_inner(th, r, y, s, face):
    x, z = r * sin(th), r * cos(th)
    n = fbm(x * .1, y * .1, z * .1)
    c = mix((168, 96, 96), (96, 48, 66), s * .8 + n - .5)
    ring = .5 + .5 * sin(s * 95 + n * 5)                          # musculos em anel
    c = mix(c, (212, 156, 146), ring * .28 * min(1, s * 2))
    rad = abs(((th / (2 * pi) * 32) % 1) - .5)
    if rad < .07:
        c = mix(c, (62, 26, 42), .6)
    return (*c, 205 if face == "down" else 175)


# ------------------------------------------------------------ orgaos internos
def sh_gonad(x, y, z, face):
    n = fbm(x * .3, y * .3, z * .3)
    f = abs(((n * 9) % 1) - .5) * 2                               # dobras enroladas
    c = mix((236, 158, 116), (150, 66, 72), f)
    return (*mix(c, GLOW, max(0, .42 - n) * 2.2), 245)


def sh_stalk(x, y, z, face):
    n = fbm(x * .2, y * .12, z * .2)
    return (*mix((198, 140, 130), (112, 56, 68), n + .15), 240)


organs = []
for k in range(8):
    kids = []
    for (rr, yy, a, b, c, t) in ((13, 17, 9, 6, 9, 0), (18, 14, 11, 6, 8, 18), (23, 10, 10, 5, 7, 32)):
        kids.append(m.cube("orgao", -a / 2, BASE + yy - b / 2, rr - c / 2, a, b, c, sh_gonad, rot=(t, 0, 0),
                           origin=(0, BASE + yy, rr), infl=.2, share=f"gon{rr}{k % 2}"))
    organs.append(m.bone(f"orgao_{k+1}", (0, BASE, 0), kids, (0, k * 45 + 22.5, 0)))
stalk = []
for i, rad in enumerate((14, 13, 11, 10, 10)):
    for q in range(4):
        w = max(1, round(2 * rad * math.tan(pi / 8)))
        stalk.append(m.cube("talo", -w / 2, BASE + 16 - i * 6, -rad, w, 6, 2 * rad, sh_stalk,
                            rot=(0, 45 * q, 0) if q else None, origin=(0, BASE, 0), infl=.1))
centro = m.bone("orgaos", (0, BASE, 0), organs + stalk)

# ------------------------------------------------------------ bracos franzidos
ARMS, SEG, SL = 6, 7, 17


def sh_frill(j, k, w):
    def f(x, y, z, face):
        if face not in ("north", "south"):
            return None
        s = j * SL + (BASE - 10 - j * SL - y)                     # distancia desde a base do braco
        t = s / (SEG * SL)
        env = (1 - t) ** .55 * min(1, .45 + t * 5)
        sg = 1 if x > 0 else -1
        edge = 11.5 * env * (.5 + .34 * noise(s * .16, k * 7 + sg, 1) + .34 * noise(s * .55, k * 7 + sg, 2))
        ax = abs(x)
        if ax > edge or t > .995:
            return None
        q = ax / max(.1, edge)
        fold = .5 + .5 * sin(s * .9 + 5 * noise(s * .1, ax * .3, k) + ax * .8)
        c = mix((224, 184, 168), (148, 84, 92), fold * .75 + (1 - q) * .25)
        c = mix(c, (236, 226, 214), max(0, q - .75) * 3)
        c = mix(c, (110, 128, 168), t * .45)
        return (*c, lerp(235, 150, q) - 45 * t)
    return f


def sh_core(x, y, z, face):
    n = fbm(x * .3, y * .15, z * .3)
    return (*mix((206, 150, 140), (124, 66, 78), n + .1), 240)


arm_roots, arm_bones = [], []
for a in range(ARMS):
    chain, bones = [], []
    for j in range(SEG - 1, -1, -1):
        y1 = BASE - 10 - j * SL
        kids = []
        cw = round(lerp(5, 1, j / (SEG - 1)))
        kids.append(m.cube("braco_nucleo", -cw / 2, y1 - SL, 8 - cw / 2, cw, SL, cw, sh_core, share=f"nuc{j}"))
        w = 24 - j * 2
        for k in range(3):
            kids.append(m.cube("braco_babado", -w / 2, y1 - SL, 7.5, w, SL, 1, sh_frill(j, k, w),
                               rot=(0, 60 * k + 8 * j, 0), origin=(0, y1, 8), share=f"bab{j}{k}"))
        rx = -13 if j == 0 else (3.5 + rng.uniform(-3, 3))
        b = m.bone(f"braco{a+1}_{j+1}", (0, y1, 8), kids + chain, (rx, 0, rng.uniform(-4, 4) if j else 0))
        chain = [b]
        bones.append((j, b))
    arm_roots.append(m.bone(f"braco{a+1}", (0, BASE, 0), chain, (0, a * 360 / ARMS, 0)))
    arm_bones.append(bones)

# ------------------------------------------------------------ tentaculos da borda
TENT, TSEG, TL = 24, 6, 30
END = pi * .53
RIM_R, RIM_Y = R * sin(END) ** .92, BASE + H * cos(END)


def sh_tent(j):
    def f(x, y, z, face):
        s = j * TL + (RIM_Y + 1 - j * TL - y)
        c = mix((150, 84, 98), (128, 156, 186), s / (TSEG * TL))
        bead = s % 5                                              # aneis de celulas urticantes
        if bead < 1.4:
            c = mix(c, (226, 222, 222), .55)
        if s % 40 < 1.6:
            c = GLOW
        return (*c, 225 - 60 * s / (TSEG * TL))
    return f


tent_roots, tent_bones = [], []
for a in range(TENT):
    n = TSEG - (a % 3 == 1) - 2 * (a % 4 == 2)
    chain, bones = [], []
    for j in range(n - 1, -1, -1):
        y1 = RIM_Y + 1 - j * TL
        e = round(lerp(.45, -.7, j / (TSEG - 1)), 2)
        c = m.cube("tentaculo", -1, y1 - TL, RIM_R - 3, 2, TL, 2, sh_tent(j), infl=e, share=f"ten{j}")
        rx = rng.uniform(-6, 0) if j == 0 else rng.uniform(-4, 5)
        b = m.bone(f"tent{a+1}_{j+1}", (0, y1, RIM_R - 2), [c] + chain, (rx, 0, rng.uniform(-5, 5)))
        chain = [b]
        bones.append((j, b))
    tent_roots.append(m.bone(f"tent{a+1}", (0, BASE, 0), chain, (0, a * 360 / TENT + 3, 0)))
    tent_bones.append(bones)

# ------------------------------------------------------------ sino + abas da borda
inner = dome("sub", R * .86, H * .72, 12, 5, pi * .5, p_inner, BASE - 1)


def sh_lappet(x, y, z, face):
    if face not in ("north", "south"):
        return None
    d = RIM_Y - y
    if abs(x) > 5.4 * math.sqrt(max(0, 1 - (d / 9.6) ** 2)):
        return None
    c = mix((112, 92, 124), (146, 60, 66), max(0, 1 - abs(abs(x) - 3.2) * .9) * .7)
    c = mix(c, GLOW, max(0, d - 6.6) / 3)
    if abs(x) < .4:
        c = mix(c, (210, 220, 226), .5)
    return (*c, 185)


lappets = []
for a in range(32):
    l = m.cube("aba", -5.5, RIM_Y - 10, RIM_R - .5, 11, 10, 1, sh_lappet, share="aba")
    fl = m.bone(f"aba{a+1}", (0, RIM_Y, RIM_R), [l], (12, 0, 0))
    lappets.append(m.bone(f"aba{a+1}_giro", (0, BASE, 0), [fl], (0, a * 11.25 + 5.6, 0)))
outer = dome("sino", R, H, 16, 8, END, p_outer)
bell = m.bone("sino", (0, BASE, 0), tent_roots + inner + lappets + outer)
corpo = m.bone("bracos", (0, BASE, 0), arm_roots)
root = m.bone("agua_viva", (0, BASE, 0), [centro, corpo, bell])


# ------------------------------------------------------------ animacao: contrai rapido, relaxa devagar
def pulse(p):
    p %= 1
    return sin(p / .32 * pi / 2) ** 2 if p < .32 else cos((p - .32) / .68 * pi / 2) ** 2


w = lambda p: 2 * pi * p
m.key("nado", T, root, "position", lambda p: (0, 7 * sin(w(p - .3)), 0), 8)
m.key("nado", T, root, "rotation", lambda p: (2.5 * sin(w(p)), 0, 2.5 * cos(w(p))), 8)
m.key("nado", T, bell, "scale", lambda p: (1 - .15 * pulse(p), 1 + .11 * pulse(p), 1 - .15 * pulse(p)), 8)
m.key("nado", T, centro, "position", lambda p: (0, 2.5 * pulse(p - .06), 0), 8)
m.key("nado", T, centro, "scale", lambda p: (1 - .1 * pulse(p),) * 3, 8)
for i, bones in enumerate(arm_bones):
    for j, b in bones:
        m.key("nado", T, b, "rotation",
              lambda p: ((2 + j * .8) * sin(w(p - .09 * j)), 0, (1 + j * .5) * sin(w(p - .09 * j) + i * 1.7)))
for i, bones in enumerate(tent_bones):
    for j, b in bones:
        m.key("nado", T, b, "rotation",
              lambda p: ((3.5 + j * .9) * sin(w(p - .1 * j) + .15 * (i % 4)), 0,
                         (1.5 + j * .5) * sin(w(p - .1 * j) + i * 1.3)))
m.salvar([root])
