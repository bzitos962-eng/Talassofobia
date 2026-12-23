"""Leviatan v6 (corpo bem mais gordo e largo que a v5; feito para escala 1.6 no jogo): gera leviatan_v6.bbmodel + .png.
Frente = -Z, cima = +Y.
- corpo/cabeca: caixas giradas em volta do eixo => secao redonda, sem degraus
- nadadeiras: placas finas recortadas por transparencia => contorno curvo liso
- textura com 3 pixels por unidade, pintada por posicao 3D"""
import base64, json, math, os, random, struct, uuid, zlib

HERE = os.path.dirname(os.path.abspath(__file__))
NAME = "leviatan_v6"
TW, RES = 1024, 3            # largura UV; pixels por unidade
CY = 48
LIP = CY - 1
rng = random.Random(23)
cubes = []


# ------------------------------------------------------------ utilidades
def uid():
    return str(uuid.UUID(int=rng.getrandbits(128), version=4))


def lerp(a, b, t):
    return a + (b - a) * t


def curve(points, t):
    if t <= points[0][0]:
        return points[0][1]
    for (t0, v0), (t1, v1) in zip(points, points[1:]):
        if t <= t1:
            k = (t - t0) / (t1 - t0)
            return lerp(v0, v1, k * k * (3 - 2 * k))
    return points[-1][1]


def mix(a, b, t):
    t = 0.0 if t < 0 else 1.0 if t > 1 else t
    return (a[0] + (b[0] - a[0]) * t, a[1] + (b[1] - a[1]) * t, a[2] + (b[2] - a[2]) * t)


def lat(i, j, k):
    n = (i * 374761393 + j * 668265263 + k * 1440662683) & 0xffffffff
    n = ((n ^ (n >> 13)) * 1274126177) & 0xffffffff
    return ((n ^ (n >> 16)) & 0xffff) / 65535


def noise(x, y, z):
    i, j, k = math.floor(x), math.floor(y), math.floor(z)
    x, y, z = x - i, y - j, z - k
    x, y, z = x * x * (3 - 2 * x), y * y * (3 - 2 * y), z * z * (3 - 2 * z)
    a = lerp(lerp(lat(i, j, k), lat(i + 1, j, k), x), lerp(lat(i, j + 1, k), lat(i + 1, j + 1, k), x), y)
    b = lerp(lerp(lat(i, j, k + 1), lat(i + 1, j, k + 1), x),
             lerp(lat(i, j + 1, k + 1), lat(i + 1, j + 1, k + 1), x), y)
    return lerp(a, b, z)


def fbm(x, y, z):
    return noise(x, y, z) * .55 + noise(x * 2.1, y * 2.1, z * 2.1) * .3 + noise(x * 4.3, y * 4.3, z * 4.3) * .15


# ------------------------------------------------------------ pele
BACK, FLANK, BELLY = (17, 24, 30), (47, 62, 69), (150, 153, 142)
FLESH, DARKFLESH = (112, 38, 42), (34, 8, 12)
# cicatrizes compridas (y,z)->(y,z) relativas ao eixo, lado, e marcas de ventosa
SCARS = [(rng.choice((-1, 1)), rng.uniform(-6, 14), z, rng.uniform(-10, 12), z + rng.uniform(12, 34))
         for z in [rng.uniform(-50, 460) for _ in range(26)]]
RINGS_ = [(rng.choice((-1, 1)), rng.uniform(-10, 12), rng.uniform(-45, 200), rng.uniform(1.2, 2.6)) for _ in range(9)]


def seg_dist(py, pz, y0, z0, y1, z1):
    dy, dz = y1 - y0, z1 - z0
    t = max(0, min(1, ((py - y0) * dy + (pz - z0) * dz) / (dy * dy + dz * dz)))
    return math.hypot(py - y0 - t * dy, pz - z0 - t * dz), t


def skin(x, y, z, b):
    dy = y - CY
    r = dy / max(1, b) + (fbm(x * .08, y * .08, z * .05) - .5) * .9
    c = mix(FLANK, BACK, (r + .05) / .65) if r > -.05 else mix(FLANK, BELLY, (-.05 - r) / .5)
    m = fbm(x * .13 + 9, y * .13, z * .13)
    c = mix(c, (7, 11, 15), (m - .5) * 2.0)
    c = mix(c, (104, 120, 120), (.37 - m) * 1.7)
    fine = noise(x * .95, y * .95, z * .95)                       # poros
    c = mix(c, (5, 8, 11), (fine - .62) * .8)
    micro = noise(x * 2.3 + 7, y * 2.3, z * 2.3)                  # couro em alta definicao
    c = mix(c, (4, 7, 10), (micro - .55) * .7)
    c = mix(c, (128, 142, 142), (.3 - micro) * .5)
    tom = noise(x * .035 + 2, y * .035, z * .03)                  # variacao de cor em manchas grandes
    c = mix(c, (66, 60, 44), (tom - .5) * .7)
    c = mix(c, (24, 58, 72), (.5 - tom) * .7)
    wr = abs(noise(x * .12 + 5, y * .5, z * .16) - .5)            # rugas finas
    if wr < .035:
        c = mix(c, (6, 9, 13), .4 * (1 - wr / .035))
    s = 1 if x > 0 else -1
    if abs(x) > 3:
        for sd, y0, z0, y1, z1 in SCARS:
            if sd == s and z0 - 2 < z < z1 + 2:
                d, t = seg_dist(dy, z, y0, z0, y1, z1)
                w = .85 * math.sin(math.pi * min(.97, max(.03, t))) + .15
                if d < w:
                    c = mix(c, (150, 150, 140), (.6 * (1 - d / w) + .1) * min(1, .25 + 1.3 * noise(z * .35, dy * .35, 7)))
        for sd, y0, z0, rad in RINGS_:
            if sd == s and abs(z - z0) < 5:
                d = abs(math.hypot(dy - y0, z - z0) - rad)
                if d < .55:
                    c = mix(c, (140, 146, 138), .5 * noise(z * .7, dy * .7, 5))
    # cracas perto da cabeca e da garganta
    if z < 60 and dy < 4:
        q = noise(x * .06 + 3, y * .06, z * .06)
        if q > .68 and fine > .55:
            c = mix(c, (186, 180, 160), .75)
    return c


PW = [(0, 23), (.10, 31.5), (.28, 37), (.5, 31), (.72, 18), (.88, 10), (1, 6)]
PH = [(0, 20.5), (.10, 27.5), (.28, 32), (.5, 27), (.72, 17), (.88, 10.5), (1, 7)]
BONES, RINGS, RD = 14, 3, 10
LEN = BONES * RINGS * RD


def sh_body(x, y, z, face):
    b = curve(PH, z / LEN)
    dy = y - CY
    if z < 1 and face == "north":
        return mix(DARKFLESH, FLESH, fbm(x * .2, y * .2, 1) * .5)
    c = skin(x, y, z, b)
    if dy < -b * .45 and z < 150:                                 # sulcos da garganta
        g = abs(((x + 200) % 3.4) - 1.7) / 1.7
        c = mix(c, (52, 52, 50), (g - .55) * 1.7 * min(1, (150 - z) / 40))
    if dy < 0:                                                    # sombra suave embaixo
        c = mix(c, (10, 16, 20), .25 * min(1, -dy / b))
    if 4 < z < 31 and -12 < dy < 9:                               # guelras
        k = (z + dy * .3 + dy * dy * .02) % 5.4
        if k < 1:
            c = mix(c, (30, 5, 8), .9)
        elif k < 1.9:
            c = mix(c, (112, 124, 122), .3)
    ph = z % 13
    d = math.hypot(ph - 6.5, (dy - 3 - 2 * math.sin(z * .05)))    # fotoforos
    if z > 34 and abs(x) > 2 and d < 2.4:
        c = mix((150, 240, 228), mix(c, (30, 96, 100), .6), d / 1.2) if d < 1.2 else mix(c, (30, 96, 100), (2.4 - d) * .5)
    return c


EZ, EY = -27, LIP + 7


def sh_head(x, y, z, face):
    c = skin(x, y + 5, z, 17)
    d = math.hypot(y - EY, (z - EZ) * .85)
    if abs(x) > 8 and d < 10:                                     # palpebra enrugada
        c = mix(c, (8, 9, 11), max(0, 1 - d / 9) * .85)
        if 5 < d < 10 and (d % 1.8) < .6:
            c = mix(c, (6, 8, 10), .5)
    dn = math.hypot(z + 64, y - LIP - 6)                          # narina
    if abs(x) > 1.5 and dn < 1.8:
        c = (6, 5, 7)
    if y < LIP + 2.2:
        c = mix(c, (86, 40, 42), .75 - (y - LIP) * .25)           # gengiva
    return c


def sh_jaw(x, y, z, face):
    c = skin(x, y - 1, z, 15)
    if y > LIP - 3.2:
        c = mix(c, (86, 40, 42), .7)
    else:
        g = abs(((x + 200) % 3.4) - 1.7) / 1.7
        c = mix(c, (52, 52, 50), (g - .55) * 1.5)
    return c


def sh_flesh(x, y, z, face):
    n = fbm(x * .22, y * .22, z * .22)
    c = mix(FLESH, DARKFLESH, .15 + n * .7 + (z + 60) / 60 * .5)
    if abs(((z + 200) % 5) - 2.5) < .5:                           # cristas do ceu da boca
        c = mix(c, (150, 74, 74), .35)
    return c


def sh_tooth(x, y, z, face):
    root = max(0, 1 - abs(y - LIP + .5) / 4)
    c = mix((228, 220, 194), (150, 124, 88), root * .9 + (noise(x * 2, y * .5, z * 2) - .5) * .6)
    return c


def sh_eye(x, y, z, face):
    r = math.hypot(y - EY, z - EZ)
    if math.hypot(y - EY - 1.6, z - EZ + 1.4) < .8:
        return (255, 255, 250)
    if abs(z - EZ) < .9 * max(0, 1 - (r / 3.4) ** 2) + .05 and r < 3.4:
        return (3, 3, 4)
    if r > 3.3:
        return mix((60, 40, 14), (10, 9, 9), (r - 3.3) / .8)
    a = math.atan2(y - EY, z - EZ)
    c = mix((236, 186, 62), (120, 66, 14), r / 3.4)
    return mix(c, (60, 30, 6), max(0, noise(a * 5, r * .4, 2) - .5) * 1.4)


# ------------------------------------------------------------ construcao
def cube(name, x, y, z, w, h, d, shader, infl=0.0, rot=None, origin=None, vis=None, share=None, mirror=False):
    w, h, d = max(1, round(w)), max(1, round(h)), max(1, round(d))
    c = dict(name=name, x=x, y=y, z=z, w=w, h=h, d=d, sh=shader, infl=infl, rot=rot,
             origin=origin or (0, 0, 0), vis=vis, share=share and (share, w, h, d), mirror=mirror, id=uid())
    cubes.append(c)
    return c["id"]


def bone(name, origin, children, rot=(0, 0, 0)):
    return {"name": name, "origin": list(origin), "rotation": list(rot), "color": 0, "uuid": uid(),
            "export": True, "mirror_uv": False, "isOpen": False, "locked": False,
            "visibility": True, "autouv": 0, "children": children}


def ell(a, b, th):
    return 1 / math.sqrt((math.sin(th) / a) ** 2 + (math.cos(th) / b) ** 2)


def disc(name, z, d, a, b, cy, oz, shader, n=6):
    """anel redondo: n caixas atravessando o centro, giradas em Z (poligono de 2n lados)."""
    out = []
    for k in range(n):
        ang = 180 / n * k
        r = ell(a, b, math.radians(ang))
        ri = math.floor(r)
        e = round(r - ri, 2)
        w = max(1, round(2 * r * math.tan(math.pi / (2 * n)) * 1.04 - 2 * e))
        out.append(cube(name, -w / 2, cy - ri, z, w, 2 * ri, d, shader, infl=e,
                        rot=(0, 0, ang) if ang else None, origin=(0, cy, oz),
                        vis=lambda x, y, z, a=a, b=b, cy=cy: (x / a) ** 2 + ((y - cy) / b) ** 2 > .62))
    return out


def fan(name, z, d, a, b, cy, oz, shader, angs, up):
    """meia casca redonda (cranio ou mandibula)."""
    out, half = [], math.radians((angs[1] - angs[0]) / 2)
    for ang in angs:
        r = ell(a, b, math.radians(ang))
        ri = math.floor(r)
        e = round(r - ri, 2)
        in_ = math.floor(ri * .35)
        w = max(1, round(2 * r * math.tan(half) * 1.06 - 2 * e))
        y = cy + in_ if up else cy - ri
        out.append(cube(name, -w / 2, y, z, w, ri - in_, d, shader, infl=e,
                        rot=(0, 0, ang) if ang else None, origin=(0, cy, oz),
                        vis=lambda x, y, z, a=a, b=b: (x / a) ** 2 + ((y - cy) / b) ** 2 > .5))
    return out


# ---------------- nadadeiras: s = distancia da raiz, q = posicao na corda (Z)
def fin_shader(coords, lead, trail, span, salt, thin):
    def f(x, y, z, face):
        s, q = coords(x, y, z)
        t = s / span
        if t >= 1:
            return None
        t = max(0, t)
        a, b = lead(t), trail(t)
        ch = max(.1, b - a)
        k = (q - a) / ch
        ray = (k * 15 + .8 * noise(s * .05, salt, 0)) % 1        # raios em leque
        if thin:
            edge = b - (1.1 + 2.4 * noise(s * .22, salt, 3)) * (1 if abs(ray - .5) < .3 else .2)
            if q < a or q > edge:
                return None
        c = mix((22, 32, 39), (60, 78, 84), k * .75 + (fbm(x * .1, y * .1, z * .1) - .5) * 1.1)
        c = mix(c, (7, 11, 15), (noise(x * .9, y * .9, z * .9) - .6) * .8)
        if thin or k > .3:
            if ray < .16:
                c = mix(c, (9, 13, 17), .55)
            elif ray < .32:
                c = mix(c, (112, 126, 126), .22)
        c = mix(c, (4, 7, 10), (noise(x * 2.3, y * 2.3, z * 2.3) - .55) * .7)
        c = mix(c, (122, 132, 126), (fbm(s * .07, q * .07, salt + 8) - .6) * 1.6)
        c = mix(c, (12, 18, 23), .55 * max(0, 1 - t * 7))          # sombra na raiz
        c = mix(c, (124, 136, 132), max(0, t - .72) * 1.5 + max(0, k - .86) * 2)
        if face == "down":
            c = mix(c, (138, 144, 136), .4)
        return c
    return f


def fin(name, axis, side, root, plane, span, step, lead, trail, thick, salt, share=None):
    """axis 'x' = lateral, 'y' = vertical. Devolve lista de listas (uma por faixa)."""
    coords = (lambda x, y, z: (abs(x) - root, z)) if axis == "x" else \
             (lambda x, y, z: ((y - root) * side, z))
    membrane = fin_shader(coords, lead, trail, span, salt, True)
    solid = fin_shader(coords, lead, trail, span, salt, False)
    out = []
    for i in range(math.ceil(span / step)):
        s0, s1 = i * step, (i + 1) * step
        ts = [min(1, lerp(s0, s1, k / 6) / span) for k in range(7)]
        a, b = min(map(lead, ts)), max(map(trail, ts))
        ia, ib = max(map(lead, ts)), min(map(trail, ts))
        parts, tm = [], (s0 + s1) / 2 / span

        def add(z0, z1, th, sh, tag):
            z0, d = math.floor(z0), max(1, math.ceil(z1) - math.floor(z0))
            sh_id = share and f"{share}{i}{tag}"
            if axis == "x":
                x = root + s0 if side > 0 else -root - s1
                parts.append(cube(name, x, plane - th / 2, z0, step, th, d, sh, share=sh_id, mirror=side < 0))
            else:
                y = root + s0 if side > 0 else root - s1
                parts.append(cube(name, plane - th / 2, y, z0, th, step, d, sh, share=sh_id))
        add(a, b, 1, membrane, "m")
        th = thick * (1 - tm) ** .8
        ch = ib - ia
        if ch > 6 and tm < .93:
            add(ia + .8, ia + ch * .62, max(2, round(th * .55)), solid, "a")
            if th > 3.4:
                add(ia + 2.5, ia + ch * .4, round(th), solid, "b")
        out.append(parts)
    return out


def side_fin(name, side, root, y, z0, span, chord, sweep, thick, rot, bend, salt, share):
    lead = lambda t: z0 + sweep * t ** 1.45 - 3 * math.sin(t * math.pi)
    trail = lambda t: lead(t) + chord * max(0, 1 - t ** 2.4) ** .62 * (1 - .22 * math.sin(t * math.pi))
    strips = fin(name, "x", side, root, y, span, 8, lead, trail, thick, salt, share)
    n = 4
    per = math.ceil(len(strips) / n)
    chain = []
    for j in range(n - 1, -1, -1):
        kids = [c for st in strips[j * per:(j + 1) * per] for c in st]
        s = j * per * 8
        t = min(1, s / span)
        chain = [bone(f"{name}{j+1}", ((root + s) * side, y, lead(t) + 8), kids + chain,
                      (rot[0], rot[1] * side, rot[2] * side) if j == 0 else (0, 0, bend * side))]
    return chain[0]


def dorsal(name, z0, length, height, salt):
    base = CY + curve(PH, (z0 + length / 2) / LEN) * .86
    lead = lambda t: z0 + length * .95 * t ** 1.25
    trail = lambda t: z0 + length * (.92 + .32 * t ** 2 - .16 * math.sin(t * math.pi))
    return [c for st in fin(name, "y", 1, base, 0, height, 8, lead, trail, 5, salt) for c in st]


def tail(z0):
    out = []
    for sg, size, label in ((1, 120, "cima"), (-1, 92, "baixo")):
        lead = lambda t: z0 - 14 + 78 * t ** 1.3
        trail = lambda t: z0 + 22 + 50 * t ** 2.1 + 10 * (1 - t) ** 6
        lead_, trail_ = lead, lambda t: max(lead(t), trail(t) - 0) if t < 1 else lead(1)
        st = fin("cauda_" + label, "y", sg, CY, 0, size, 8, lead_, trail_, 7, 60 + sg)
        out.append(bone("cauda_" + label, (0, CY, z0), [c for p in st for c in p]))
    return bone("cauda", (0, CY, z0), out, (0, 7, 0))


# ------------------------------------------------------------ corpo
SWAY = [0, 1, 2, 3, 3, 3, 2, 0, -2, -3, -4, -4, -4, -3, -2, 0, 2, 3]
chain = [tail(LEN - 2)]
for b in range(BONES - 1, -1, -1):
    z0, kids = b * RINGS * RD, []
    for r in range(RINGS):
        back = 3 if r == 0 and b else 0
        z = z0 + r * RD
        t = (z + RD / 2) / LEN
        kids += disc(f"corpo{b+1}", z - back, RD + back, curve(PW, t), curve(PH, t), CY, z0, sh_body)
    if b == 2:
        kids += dorsal("dorsal_grande", z0 - 6, 56, 60, 31)
    if b in (5, 8, 11):
        kids += dorsal(f"dorsal{b}", z0, 24, {5: 30, 8: 24, 11: 18}[b], 32 + b)
    if b == 1:
        for s, n in ((1, "esq"), (-1, "dir")):
            kids.append(side_fin("nadadeira_frente_" + n, s, 24, CY - 13, z0 - 2, 150, 66, 78, 13,
                                 (0, -8, -12), -6, 51, "frente"))
    if b == 7:
        for s, n in ((1, "esq"), (-1, "dir")):
            kids.append(side_fin("nadadeira_tras_" + n, s, 22, CY - 10, z0, 100, 48, 56, 9,
                                 (0, -10, -16), -6, 52, "tras"))
    chain = [bone(f"corpo{b+1}", (0, CY, z0), kids + chain, (0, SWAY[b], 0))]

# ------------------------------------------------------------ cabeca
HL, SD = 75, 5
HW = [(0, 24.5), (.25, 26), (.5, 20.5), (.78, 15.5), (.92, 13.5), (1, 8)]
HT = [(0, 22), (.28, 21.5), (.5, 15.5), (.8, 10.5), (.93, 8.7), (1, 5.2)]
JD = [(0, 21), (.3, 16.5), (.7, 10.5), (.93, 8.4), (1, 4.6)]
skull, jaw = [], []
for i in range(HL // SD):
    z, t = -(i + 1) * SD, (i + .5) * SD / HL
    hw, ht, jd = curve(HW, t), curve(HT, t), curve(JD, t)
    skull += fan("cranio", z, SD, hw, ht, LIP, 0, sh_head, [-75, -50, -25, 0, 25, 50, 75], True)
    skull.append(cube("palato", -round(hw - 2), LIP + .2, z, 2 * round(hw - 2), 3, SD, sh_flesh))
    jaw += fan("mandibula", z, SD, hw * .93, jd, LIP - 1, 0, sh_jaw, [-72, -36, 0, 36, 72], False)
    jaw.append(cube("assoalho", -round(hw * .93 - 2), LIP - 4.2, z, 2 * round(hw * .93 - 2), 3, SD, sh_flesh))


def tooth(x, z, size, up):
    y0 = LIP + .8 if up else LIP - 1.8
    big = size > 8
    segs = [(2, .4, .25), (1, .35, .35), (1, .3, -.15)] if big else [(1, .55, .4), (1, .45, -.1)]
    out, off = [], 0
    for w, frac, e in segs:
        h = max(2, round(size * frac))
        y = y0 - off - h if up else y0 + off
        out.append(cube("dente", x - w / 2, y, z - w / 2, w, h, w, sh_tooth, infl=e, share=f"dente{up}{off}"))
        off += h
    return out


groups = {}
for i in range(12):
    t = .2 + i * .064 + rng.uniform(-.008, .008)
    z, hw = -t * HL, curve(HW, t)
    up_size = (11.5 if i in (4, 9) else rng.uniform(5, 8.5))
    dn_size = (10.5 if i in (6, 10) else rng.uniform(4.5, 7.5))
    for s in (1, -1):
        groups.setdefault((True, s), []).extend(tooth(s * (hw - 2), z, up_size, True))
        groups.setdefault((False, s), []).extend(tooth(s * (hw * .93 - 2.2), z - 2.4, dn_size, False))
for (up, s), g in groups.items():
    (skull if up else jaw).append(bone("dentes", (s * 14, LIP, -40), g, (0, 0, (5 if up else -5) * s)))
for x in (-4, -1.4, 1.4, 4):
    skull += tooth(x, -HL + 2, rng.uniform(6, 8), True)
    jaw += tooth(x * .8, -HL + 3, rng.uniform(5, 7), False)

ehw = 22.4
for s in (1, -1):
    ex = s * ehw
    for k, (w, h, d) in enumerate(((5, 8, 6), (5, 6, 8), (6, 6, 6))):
        skull.append(cube("olho", ex - w / 2, EY - h / 2, EZ - d / 2, w, h, d, sh_eye))
    skull.append(bone("sobrancelha", (ex, EY + 5, EZ), [
        cube("sobrancelha", ex - 3, EY + 3.6, EZ - 9, 5, 3, 18, sh_head, infl=.2),
        cube("sobrancelha", ex - 2 - (s < 0), EY + 5.6, EZ - 5, 4, 3, 14, sh_head)], (-9, 0, -14 * s)))
    skull.append(bone("palpebra", (ex, EY - 5, EZ), [
        cube("palpebra", ex - 2, EY - 6, EZ - 6, 4, 2, 12, sh_head)], (8, 0, 0)))

papo = bone("papo", (0, CY - 5, 0), disc("papo", -16, 18, 20, 16, CY - 6, 0, sh_jaw), (-11, 0, 0))
jaw += [cube("lingua", -6, LIP - 2.6, -48, 12, 3, 40, sh_flesh), cube("lingua", -4, LIP - 2.2, -56, 8, 2, 8, sh_flesh)]
head = bone("cabeca", (0, CY, 0),
            skull + [papo, bone("mandibula", (0, LIP - 2, -3), jaw, (-22, 0, 0))], (3, 0, 0))
outliner = [bone("leviatan", (0, CY, 0), [head] + chain)]

# ------------------------------------------------------------ textura
uvs, todo = {}, []
for c in cubes:
    c["key"] = c["share"] or c["id"]
    if c["key"] not in uvs:
        uvs[c["key"]] = None
        todo.append(c)
todo.sort(key=lambda c: (-(c["h"] + c["d"]), -(c["w"] + c["d"])))
shelves, top = [], 0          # [y, altura, x livre]
for c in todo:
    bw, bh = 2 * (c["w"] + c["d"]), c["h"] + c["d"]
    s = next((s for s in shelves if s[1] >= bh and s[2] + bw <= TW), None)
    if not s:
        s = [top, bh, 0]
        shelves.append(s)
        top += bh
    uvs[c["key"]] = (s[2], s[0])
    s[2] += bw
TH = math.ceil(top / 64) * 64
PW_, PH_ = TW * RES, TH * RES
buf = bytearray(PW_ * PH_ * 4)


def rects(u, v, w, h, d):
    return {"east": (u, v + d, d, h), "north": (u + d, v + d, w, h), "west": (u + d + w, v + d, d, h),
            "south": (u + 2 * d + w, v + d, w, h), "up": (u + d, v, w, d), "down": (u + d + w, v, w, d)}


grain = random.Random(3)
for c in todo:
    assert not c["mirror"], "o lado esquerdo precisa ser criado antes"
    x0, y0, z0, w, h, d = (c[k] for k in "xyzwhd")
    x1, y1, z1 = x0 + w, y0 + h, z0 + d
    ang = math.radians(c["rot"][2]) if c["rot"] else 0
    ca, sa = math.cos(ang), math.sin(ang)
    ox, oy = c["origin"][0], c["origin"][1]
    vis, sh = c["vis"], c["sh"]
    for f, (rx, ry, rw, rh) in rects(*uvs[c["key"]], w, h, d).items():
        for j in range(rh * RES):
            for i in range(rw * RES):
                a, b = (i + .5) / RES, (j + .5) / RES
                if f == "east": p = (x1, y1 - b, z1 - a)
                elif f == "west": p = (x0, y1 - b, z0 + a)
                elif f == "north": p = (x1 - a, y1 - b, z0)
                elif f == "south": p = (x0 + a, y1 - b, z1)
                elif f == "up": p = (x1 - a, y1, z1 - b)
                else: p = (x1 - a, y0, z1 - b)
                if ang:
                    dx, dy = p[0] - ox, p[1] - oy
                    p = (ox + dx * ca - dy * sa, oy + dx * sa + dy * ca, p[2])
                inner = vis and not vis(*p)
                if inner and f != "north":
                    col = (24, 30, 34)
                else:
                    col = sh(*p, f)
                o = ((ry * RES + j) * PW_ + rx * RES + i) * 4
                if col is None:
                    continue
                n = grain.uniform(-3, 3)
                buf[o:o + 4] = bytes([max(0, min(255, int(q + n))) for q in col] + [255])

raw = b"".join(b"\0" + bytes(buf[r * PW_ * 4:(r + 1) * PW_ * 4]) for r in range(PH_))


def chunk(t, d):
    return struct.pack(">I", len(d)) + t + d + struct.pack(">I", zlib.crc32(t + d))


png = (b"\x89PNG\r\n\x1a\n" + chunk(b"IHDR", struct.pack(">IIBBBBB", PW_, PH_, 8, 6, 0, 0, 0))
       + chunk(b"IDAT", zlib.compress(raw, 9)) + chunk(b"IEND", b""))
open(os.path.join(HERE, NAME + ".png"), "wb").write(png)

# ------------------------------------------------------------ bbmodel
elements = []
for c in cubes:
    x, y, z, w, h, d = (c[k] for k in "xyzwhd")
    u, v = uvs[c["key"]]
    rc = rects(u, v, w, h, d)
    if c["mirror"]:
        rc["east"], rc["west"] = rc["west"], rc["east"]
    faces = {}
    for f, (rx, ry, rw, rh) in rc.items():
        r = [rx, ry, rx + rw, ry + rh]
        if f == "up":
            r = [rx + rw, ry + rh, rx, ry]
        elif f == "down":
            r = [rx + rw, ry, rx, ry + rh]
        if c["mirror"]:
            r = [r[2], r[1], r[0], r[3]]
        faces[f] = {"uv": r, "texture": 0}
    e = {"name": c["name"], "box_uv": True, "rescale": False, "locked": False, "from": [x, y, z],
         "to": [x + w, y + h, z + d], "autouv": 0, "color": 0, "origin": list(c["origin"]),
         "uv_offset": [u, v], "faces": faces, "type": "cube", "uuid": c["id"]}
    if c["infl"]:
        e["inflate"] = c["infl"]
    if c["rot"]:
        e["rotation"] = list(c["rot"])
    if c["mirror"]:
        e["mirror_uv"] = True
    elements.append(e)
model = {
    "meta": {"format_version": "4.10", "model_format": "modded_entity", "box_uv": True},
    "name": NAME, "model_identifier": NAME, "modded_entity_entity_class": "",
    "modded_entity_version": "1.17", "modded_entity_flip_y": True, "visible_box": [1, 1, 0],
    "resolution": {"width": TW, "height": TH}, "elements": elements, "outliner": outliner,
    "textures": [{"name": NAME + ".png", "id": "0", "uuid": uid(), "width": PW_, "height": PH_,
                  "uv_width": TW, "uv_height": TH, "particle": False, "render_mode": "default",
                  "visible": True, "internal": True, "saved": False,
                  "source": "data:image/png;base64," + base64.b64encode(png).decode()}],
}
json.dump(model, open(os.path.join(HERE, NAME + ".bbmodel"), "w", encoding="utf-8"))
print(len(elements), "cubos; textura", PW_, "x", PH_, "; png KB", len(png) // 1024)
