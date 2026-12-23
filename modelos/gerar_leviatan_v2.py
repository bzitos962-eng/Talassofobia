"""Leviatan v2 (mais realista): gera leviatan_v2.bbmodel + leviatan_v2.png.
Frente = -Z, cima = +Y. Corpo em aneis arredondados; a pele e pintada por
posicao 3D, entao a textura continua de um cubo para o outro."""
import base64, json, math, os, random, struct, uuid, zlib

HERE = os.path.dirname(os.path.abspath(__file__))
NAME = "leviatan_v2"
TEX = 1024
CY = 40            # altura do eixo do corpo
rng = random.Random(11)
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
    t = max(0.0, min(1.0, t))
    return (a[0] + (b[0] - a[0]) * t, a[1] + (b[1] - a[1]) * t, a[2] + (b[2] - a[2]) * t)


lattice = {}


def lat(i, j, k):
    key = (i, j, k)
    if key not in lattice:
        lattice[key] = random.Random(i * 73856093 ^ j * 19349663 ^ k * 83492791).random()
    return lattice[key]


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
BACK, FLANK, BELLY = (15, 23, 31), (38, 56, 66), (134, 142, 134)
SCAR, GLOW, FLESH = (150, 160, 158), (120, 230, 220), (92, 22, 28)


def skin(x, y, z, b, cy=CY):
    """b = meia altura do corpo naquele ponto."""
    r = (y - cy) / max(1, b)                       # -1 barriga .. 1 costas
    r += (fbm(x * .09, y * .09, z * .06) - .5) * .8   # borda irregular
    c = mix(FLANK, BACK, (r + .1) / .7) if r > -.1 else mix(FLANK, BELLY, (-.1 - r) / .45)
    m = fbm(x * .16 + 9, y * .16, z * .16)
    c = mix(c, (6, 10, 15), (m - .52) * 2.2)
    c = mix(c, (92, 112, 114), (.36 - m) * 1.6)
    s = abs(noise(x * .05 + 40, y * .22, z * .045) - .5)   # cicatrizes finas
    if s < .006 and r > -.4:
        c = mix(c, SCAR, .5)
    return c


def sh_body(half_h):
    def f(x, y, z, face, w0):
        if face == "north" and z < 4:
            return mix(FLESH, (30, 6, 10), .6)
        dy = y - CY
        c = skin(x, y, z, half_h)
        if dy < -half_h * .42 and z < 165 and round(x) % 4 == 0:      # sulcos da garganta
            c = mix(c, (40, 48, 50), .65)
        if 5 < z < 32 and -11 < dy < 9 and (z + dy * .35) % 6 < 1.4:  # guelras
            c = mix(c, (26, 6, 9), .85)
        if face in ("east", "west") and z > 36 and abs(dy - 2) < 1 and (z % 14) < 2:
            c = GLOW
        return c
    return f


def sh_head(x, y, z, face, w0):
    if face == "down" and y < CY:
        return mix(FLESH, (40, 8, 14), fbm(x * .2, 0, z * .2))
    c = skin(x, y + 4, z, 16)
    if y < CY + 1:                                            # labio / gengiva
        c = mix(c, (70, 28, 32), .55)
    return c


def sh_jaw(x, y, z, face, w0):
    if face == "up":
        return mix(FLESH, (40, 8, 14), fbm(x * .2, 3, z * .2))
    c = skin(x, y, z, 15)
    if y > CY - 4:
        c = mix(c, (70, 28, 32), .55)
    elif round(x) % 4 == 0:
        c = mix(c, (40, 48, 50), .6)
    return c


def sh_flesh(x, y, z, face, w0):
    return mix(FLESH, (30, 5, 9), .3 + fbm(x * .2, y * .2, z * .2) * .6)


def sh_tooth(x, y, z, face, w0):
    k = fbm(x * .5, y * .4, z * .5)
    return mix((226, 218, 190), (140, 116, 84), k * .8)


def sh_eye(cy, cz):
    def f(x, y, z, face, w0):
        r = math.hypot(y - cy, z - cz)
        if face not in ("east", "west"):
            return (20, 22, 24)
        if abs(z - cz) < .8 and r < 3:
            return (4, 4, 6)
        return mix((248, 240, 170), (150, 120, 40), r / 4.5)
    return f


def sh_fin(ray, along, length):
    """ray: eixo onde os raios se repetem; along: distancia da raiz."""
    def f(x, y, z, face, w0):
        s = along(x, y, z) / length
        c = mix((24, 36, 45), (54, 74, 82), s * .8 + (fbm(x * .1, y * .1, z * .1) - .5))
        k = ray(x, y, z) % 6
        if k < 1.2:
            c = mix(c, (8, 13, 18), .6)
        elif k < 2.2:
            c = mix(c, (96, 116, 118), .25)
        if s > .8:
            c = mix(c, (120, 134, 132), (s - .8) * 2.2)
        if face == "down":
            c = mix(c, (110, 120, 116), .35)
        return c
    return f


# ------------------------------------------------------------ construcao
def cube(name, x, y, z, w, h, d, shader, share=None):
    w, h, d = max(1, round(w)), max(1, round(h)), max(1, round(d))
    c = dict(name=name, x=x, y=y, z=z, w=w, h=h, d=d, sh=shader, share=share and (share, w, h, d), id=uid())
    cubes.append(c)
    return c["id"]


def bone(name, origin, children, rot=(0, 0, 0)):
    return {"name": name, "origin": list(origin), "rotation": list(rot), "color": 0, "uuid": uid(),
            "export": True, "mirror_uv": False, "isOpen": False, "locked": False,
            "visibility": True, "autouv": 0, "children": children}


OVAL = [(.96, .30), (.86, .55), (.68, .76), (.42, .94)]
RINGS, RD, BONES = 4, 8, 10
LEN = BONES * RINGS * RD
PW = [(0, 18), (.14, 23), (.32, 22), (.55, 15), (.78, 8), (1, 4)]
PH = [(0, 17), (.14, 23), (.32, 22), (.55, 16), (.78, 10), (1, 6)]


def ring(name, z, d):
    t = (z + d / 2) / LEN
    a, b = curve(PW, t), curve(PH, t)
    out = []
    for k, (fx, fy) in enumerate(OVAL):
        w, h = 2 * round(a * fx), 2 * round(b * fy)
        out.append(cube(name, -w / 2, CY - h / 2, z + k * .25, w, h, d, sh_body(b)))
    return out


def dorsal(z0, n, height, name):
    """nadadeira dorsal: sobe suave e cai rapido, como de tubarao."""
    out = []
    for i in range(n):
        t = (i + .5) / n
        h = height * (t / .72) ** 1.3 if t < .72 else height * (1 - ((t - .72) / .28) ** 1.6 * .75)
        z = z0 + i * 4
        top = CY + curve(PH, z / LEN) * .94
        h = max(3, h)
        out.append(cube(name, -1 if i % 2 else -1.01, top - 3, z, 2, h + 3, 4,
                        sh_fin(lambda x, y, z: z + y * .5, lambda x, y, z, top=top: max(0, y - top), height)))
    return out


def side_fin(name, side, x0, y, z0, span, chord, sweep, step, rot, tip_rot):
    """nadadeira lateral em asa, dividida em braco e ponta (2 ossos)."""
    n = span // step
    parts = ([], [])
    for i in range(n):
        t = (i + .5) / n
        c = chord * (1 - t ** 2.2) ** .7 * (1 + .12 * math.sin(t * 9)) + 5
        if i % 2:
            c -= 3
        lead = z0 + sweep * t ** 1.5
        th = max(1, round(lerp(6, 1, t)))
        xa = x0 + i * step
        x = xa if side > 0 else -xa - step
        sh = sh_fin(lambda x, y, z: z - abs(x) * .45, lambda x, y, z: abs(x) - x0, span)
        parts[0 if t < .5 else 1].append(cube(name, x, y - th / 2, lead, step, th, c, sh))
        if t < .85:   # borda da frente mais grossa
            parts[0 if t < .5 else 1].append(
                cube(name, x, y - th / 2 - 1, lead - 2, step, th + 2, 5, sh))
    xm = x0 + (n // 2) * step
    tip = bone(name + "_ponta", (xm * side, y, z0 + sweep * .35 + chord * .4), parts[1], (0, 0, tip_rot * side))
    return bone(name, (x0 * side, y, z0 + chord * .3), parts[0] + [tip],
                (rot[0], rot[1] * side, rot[2] * side))


# cauda: meia-lua vertical gigante
def tail(z0):
    out = []
    for sgn, size, label in ((1, 92, "cima"), (-1, 70, "baixo")):
        kids = []
        n = size // 6
        for i in range(n):
            t = (i + .5) / n
            c = 46 * (1 - t ** 1.8) ** .8 + 6 - (3 if i % 2 else 0)
            lead = z0 - 6 + 62 * t ** 1.35
            th = 2 * max(1, round(lerp(3, 1, t)))
            y = CY + i * 6 if sgn > 0 else CY - (i + 1) * 6
            sh = sh_fin(lambda x, y, z: z - abs(y - CY) * .8, lambda x, y, z: abs(y - CY), size)
            kids.append(cube("cauda_" + label, -th / 2, y, lead, th, 6, c, sh))
        out.append(bone("cauda_" + label, (0, CY, z0), kids))
    return bone("cauda", (0, CY, z0), out, (0, 7, 0))


SWAY = [0, 2, 4, 4, 2, -3, -6, -7, -5, 3]     # leve curva de nado em repouso
chain = [tail(LEN - 6)]
for b in range(BONES - 1, -1, -1):
    z0 = b * RINGS * RD
    kids = []
    for r in range(RINGS):
        back = 3 if (r == 0 and b) else 0
        kids += ring(f"corpo{b+1}", z0 + r * RD - back, RD + back)
    if b == 2:
        kids += dorsal(z0 - 4, 11, 40, "dorsal_grande")
    if b in (4, 6, 8):
        kids += dorsal(z0 + 2, 6, {4: 16, 6: 12, 8: 9}[b], f"dorsal{b}")
    if b == 1:
        for s, n in ((1, "esq"), (-1, "dir")):
            kids.append(side_fin("nadadeira_frente_" + n, s, 18, CY - 10, z0 + 2, 128, 54, 66, 8, (0, -10, -16), -12))
    if b == 5:
        for s, n in ((1, "esq"), (-1, "dir")):
            kids.append(side_fin("nadadeira_tras_" + n, s, 10, CY - 7, z0 + 2, 80, 38, 46, 8, (0, -14, -20), -10))
    chain = [bone(f"corpo{b+1}", (0, CY, z0), kids + chain, (0, SWAY[b], 0))]

# ------------------------------------------------------------ cabeca
HL, SD = 72, 6
HW = [(0, 18), (.22, 20), (.5, 17), (.8, 12), (1, 6)]
HT = [(0, 16), (.25, 18), (.5, 14), (.8, 9), (1, 5)]
JD = [(0, 15), (.3, 13), (.7, 9), (1, 4)]
LIP = CY - 1
skull, jaw = [], []
for i in range(HL // SD):
    z = -(i + 1) * SD
    t = (i + .5) * SD / HL
    hw, ht, jd = curve(HW, t), curve(HT, t), curve(JD, t)
    for k, (fx, fy, lift) in enumerate(((1, .42, 0), (.9, .68, 2), (.72, .87, 2), (.46, 1, 2))):
        w, h = 2 * round(hw * fx), max(lift + 1, round(ht * fy)) - lift
        skull.append(cube("cranio", -w / 2, LIP + lift, z + k * .25, w, h, SD, sh_head))
    for k, (fx, fy, drop) in enumerate(((.94, .45, 0), (.8, .75, 2), (.52, 1, 2))):
        w, h = 2 * round(hw * fx), max(drop + 1, round(jd * fy)) - drop
        jaw.append(cube("mandibula", -w / 2, LIP - 1 - drop - h, z + k * .25, w, h, SD, sh_jaw))


def tooth(x, z, size, up):
    """dente conico em 3 partes."""
    out, y = [], (LIP if up else LIP - 1)
    a, b, c = max(1, round(size * .4)), max(1, round(size * .35)), max(1, round(size * .25))
    off = 0
    for wd, h in ((3, a), (2, b), (1, c)):
        yy = y - off - h if up else y + off
        out.append(cube("dente", x - wd / 2, yy, z - wd / 2, wd, h, wd, sh_tooth, "dente"))
        off += h
    return out


for i in range(13):
    t = .16 + i * .064
    z, hw = -t * HL, curve(HW, t)
    big = 1.35 if i % 4 == 1 else 1
    for s in (1, -1):
        skull += tooth(s * (hw - 2.2), z, rng.uniform(6, 9) * big, True)
        jaw += tooth(s * (hw * .94 - 2.4), z - 2.4, rng.uniform(5, 8) * big, False)
for x in (-3.5, 0, 3.5):
    skull += tooth(x, -HL + 2.2, 8, True)
    jaw += tooth(x + 1, -HL + 3.5, 7, False)

ez, ey = -25, LIP + 6
for s in (1, -1):
    hw = round(curve(HW, 25 / HL))
    x = hw - 1 if s > 0 else -hw - 1
    skull.append(cube("orbita", x - .3 * s, ey - 4.5, ez - 5.5, 2, 9, 11, lambda *a: (10, 14, 18)))
    skull.append(cube("olho", x + .4 * s, ey - 3.5, ez - 3.5, 2, 7, 7, sh_eye(ey, ez)))
    skull.append(bone("sobrancelha", (s * hw, ey + 5, ez),
                      [cube("sobrancelha", s * hw - 2, ey + 3.5, ez - 9, 4, 3, 18, sh_head)], (-10, 0, 0)))
# garganta e lingua
throat = cube("garganta", -14, LIP - 11, -14, 28, 12, 14, sh_flesh)
jaw += [cube("lingua", -6, LIP - 1.5, -46, 12, 3, 40, sh_flesh)]

head = bone("cabeca", (0, CY, 0), skull + [throat, bone("mandibula", (0, LIP - 2, -3), jaw, (-25, 0, 0))], (3, 0, 0))
outliner = [bone("leviatan", (0, CY, 0), [head] + chain)]

# ------------------------------------------------------------ textura
buf = bytearray(TEX * TEX * 4)
uvs, todo = {}, []
for c in cubes:
    key = c["share"] or c["id"]
    c["key"] = key
    if key not in uvs:
        uvs[key] = None
        todo.append(c)
todo.sort(key=lambda c: -(c["h"] + c["d"]))
sx = sy = sh_ = 0
for c in todo:
    bw, bh = 2 * (c["w"] + c["d"]), c["h"] + c["d"]
    if sx + bw > TEX:
        sx, sy, sh_ = 0, sy + sh_, 0
    if sy + bh > TEX:
        raise SystemExit("textura cheia")
    uvs[c["key"]] = (sx, sy)
    sx, sh_ = sx + bw, max(sh_, bh)


def rects(u, v, w, h, d):
    return {"east": (u, v + d, d, h), "north": (u + d, v + d, w, h), "west": (u + d + w, v + d, d, h),
            "south": (u + 2 * d + w, v + d, w, h), "up": (u + d, v, w, d), "down": (u + d + w, v, w, d)}


grain = random.Random(3)
for c in todo:
    x0, y0, z0, w, h, d = (c[k] for k in "xyzwhd")
    x1, y1, z1 = x0 + w, y0 + h, z0 + d
    for f, (rx, ry, rw, rh) in rects(*uvs[c["key"]], w, h, d).items():
        for j in range(rh):
            for i in range(rw):
                a, b = i + .5, j + .5
                p = {"east": (x1, y1 - b, z1 - a), "west": (x0, y1 - b, z0 + a), "north": (x1 - a, y1 - b, z0),
                     "south": (x0 + a, y1 - b, z1), "up": (x1 - a, y1, z1 - b), "down": (x1 - a, y0, z1 - b)}[f]
                n = grain.uniform(-4, 4)
                o = ((ry + j) * TEX + rx + i) * 4
                buf[o:o + 4] = bytes([max(0, min(255, int(q + n))) for q in c["sh"](*p, f, w)] + [255])

raw = b"".join(b"\0" + bytes(buf[r * TEX * 4:(r + 1) * TEX * 4]) for r in range(TEX))


def chunk(t, d):
    return struct.pack(">I", len(d)) + t + d + struct.pack(">I", zlib.crc32(t + d))


png = (b"\x89PNG\r\n\x1a\n" + chunk(b"IHDR", struct.pack(">IIBBBBB", TEX, TEX, 8, 6, 0, 0, 0))
       + chunk(b"IDAT", zlib.compress(raw, 9)) + chunk(b"IEND", b""))
open(os.path.join(HERE, NAME + ".png"), "wb").write(png)

# ------------------------------------------------------------ bbmodel
elements = []
for c in cubes:
    x, y, z, w, h, d = (c[k] for k in "xyzwhd")
    u, v = uvs[c["key"]]
    faces = {}
    for f, (rx, ry, rw, rh) in rects(u, v, w, h, d).items():
        r = [rx, ry, rx + rw, ry + rh]
        if f == "up":
            r = [rx + rw, ry + rh, rx, ry]
        elif f == "down":
            r = [rx + rw, ry, rx, ry + rh]
        faces[f] = {"uv": r, "texture": 0}
    elements.append({"name": c["name"], "box_uv": True, "rescale": False, "locked": False, "from": [x, y, z],
                     "to": [x + w, y + h, z + d], "autouv": 0, "color": 0, "origin": [0, 0, 0],
                     "uv_offset": [u, v], "faces": faces, "type": "cube", "uuid": c["id"]})
model = {
    "meta": {"format_version": "4.10", "model_format": "modded_entity", "box_uv": True},
    "name": NAME, "model_identifier": NAME, "modded_entity_entity_class": "",
    "modded_entity_version": "1.17", "modded_entity_flip_y": True, "visible_box": [1, 1, 0],
    "resolution": {"width": TEX, "height": TEX}, "elements": elements, "outliner": outliner,
    "textures": [{"name": NAME + ".png", "id": "0", "uuid": uid(), "width": TEX, "height": TEX,
                  "uv_width": TEX, "uv_height": TEX, "particle": False, "render_mode": "default",
                  "visible": True, "internal": True, "saved": False,
                  "source": "data:image/png;base64," + base64.b64encode(png).decode()}],
}
json.dump(model, open(os.path.join(HERE, NAME + ".bbmodel"), "w", encoding="utf-8"))
print(len(elements), "cubos; textura ate y =", sy + sh_)
