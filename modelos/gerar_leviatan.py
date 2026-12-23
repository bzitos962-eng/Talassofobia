"""Gera leviatan.bbmodel (Blockbench, Modded Entity) + leviatan.png.
Frente do bicho = -Z. Rode de novo depois de mudar medidas/cores."""
import base64, json, math, os, random, struct, uuid, zlib

HERE = os.path.dirname(os.path.abspath(__file__))
TEX = 512
random.seed(7)
px = [[(0, 0, 0, 0)] * TEX for _ in range(TEX)]
elements, shared = [], {}
shelf = {"x": 0, "y": 0, "h": 0}


def uid():
    return str(uuid.UUID(int=random.getrandbits(128), version=4))


def alloc(w, h, d):
    bw, bh = 2 * (w + d), h + d
    if shelf["x"] + bw > TEX:
        shelf.update(x=0, y=shelf["y"] + shelf["h"], h=0)
    u, v = shelf["x"], shelf["y"]
    assert v + bh <= TEX, "textura cheia"
    shelf["x"] += bw
    shelf["h"] = max(shelf["h"], bh)
    return u, v


def mix(a, b, t):
    t = max(0, min(1, t))
    return tuple(a[i] + (b[i] - a[i]) * t for i in range(3))


BACK, SIDE, BELLY = (12, 20, 30), (28, 46, 58), (112, 124, 120)
GLOW, MOUTH = (120, 235, 225), (74, 16, 22)


def color(kind, face, i, j, w, h):
    n = random.uniform(-6, 6)
    tx, ty = i / max(1, w - 1), j / max(1, h - 1)
    if kind == "tooth":
        c = mix((222, 214, 186), (150, 132, 100), ty)
    elif kind == "eye":
        r = math.hypot(tx - .5, ty - .5)
        c = (8, 8, 10) if r < .22 else (236, 240, 190)
        n = 0
    elif kind == "fin":
        c = mix(BACK, SIDE, .9 if (i % 5 == 0) else .3)
    else:
        if face == "up":
            c = BACK
        elif face == "down":
            c = BELLY
        else:
            c = mix(BACK, SIDE, ty * 1.6) if ty < .65 else mix(SIDE, BELLY, (ty - .65) / .35)
        # placas / dobras da pele
        if kind == "body" and face in ("east", "west", "up") and i % 8 == 0:
            c = mix(c, (4, 8, 12), .45)
        if kind == "body" and face == "down" and j % 6 == 0:
            c = mix(c, (50, 60, 62), .6)
        # linha de pontos luminosos nas laterais
        if kind == "body" and face in ("east", "west"):
            if abs(j - int(h * .5)) <= 0 and i % 8 in (3, 4):
                c, n = GLOW, 0
        if (kind == "skull" and face == "down") or (kind == "jaw" and face == "up"):
            c = MOUTH
        if random.random() < .05:
            c = mix(c, (0, 0, 0), .35)
    return tuple(int(max(0, min(255, x + n))) for x in c) + (255,)


def cube(name, x, y, z, w, h, d, kind="body", share=None):
    """x,y,z = canto minimo; w,h,d = tamanho (inteiros)."""
    if share in shared:
        u, v = shared[share]
        paint = False
    else:
        u, v = alloc(w, h, d)
        paint = True
        if share:
            shared[share] = (u, v)
    rects = {
        "east": (u, v + d, d, h), "north": (u + d, v + d, w, h),
        "west": (u + d + w, v + d, d, h), "south": (u + 2 * d + w, v + d, w, h),
        "up": (u + d, v, w, d), "down": (u + d + w, v, w, d),
    }
    if paint:
        for f, (rx, ry, rw, rh) in rects.items():
            for j in range(rh):
                for i in range(rw):
                    px[ry + j][rx + i] = color(kind, f, i, j, rw, rh)
    faces = {}
    for f, (rx, ry, rw, rh) in rects.items():
        r = [rx, ry, rx + rw, ry + rh]
        if f == "up":
            r = [rx + rw, ry + rh, rx, ry]
        elif f == "down":
            r = [rx + rw, ry, rx, ry + rh]
        faces[f] = {"uv": r, "texture": 0}
    e = {"name": name, "box_uv": True, "rescale": False, "locked": False,
         "from": [x, y, z], "to": [x + w, y + h, z + d], "autouv": 0, "color": 0,
         "origin": [0, 0, 0], "uv_offset": [u, v], "faces": faces,
         "type": "cube", "uuid": uid()}
    elements.append(e)
    return e["uuid"]


def bone(name, origin, children, rot=(0, 0, 0)):
    return {"name": name, "origin": list(origin), "rotation": list(rot), "color": 0,
            "uuid": uid(), "export": True, "mirror_uv": False, "isOpen": False,
            "locked": False, "visibility": True, "autouv": 0, "children": children}


CY = 24  # altura do centro do corpo

# ---- corpo: segmentos encadeados, afinando ate a cauda
SEGS = [(28, 28), (32, 32), (30, 30), (26, 26), (20, 22), (14, 18), (8, 12)]
D = 32
z_tail = D * len(SEGS)
chain = [bone("cauda_nadadeira", (0, CY, z_tail - 4), [
    cube("nadadeira_cima", -1, CY, z_tail - 4, 2, 26, 26, "fin"),
    cube("nadadeira_baixo", -1, CY - 20, z_tail - 4, 2, 20, 22, "fin")])]
for idx in range(len(SEGS) - 1, -1, -1):
    w, h = SEGS[idx]
    z = idx * D
    kids = [cube(f"corpo{idx+1}", -w // 2, CY - h // 2, z, w, h, D)]
    if idx < 6:
        sh = [8, 14, 12, 10, 8, 6][idx]
        kids.append(cube(f"espinho{idx+1}", -1, CY + h // 2, z + 8, 2, sh, 16, "fin"))
    if idx == 1:
        for s, side in ((1, "esq"), (-1, "dir")):
            x0 = 16 if s > 0 else -16 - 40
            kids.append(bone(f"nadadeira_{side}", (16 * s, CY - 8, z + 6),
                             [cube(f"nadadeira_{side}", x0, CY - 10, z + 6, 40, 3, 20, "fin", "peitoral")],
                             (0, -28 * s, -18 * s)))
    chain = [bone(f"corpo{idx+1}", (0, CY, z), kids + chain)]

# ---- cabeca
teeth_up = [cube("dente", x, CY - 9, -44, 2, 6, 2, "tooth", "dente") for x in range(-13, 13, 6)]
teeth_dn = [cube("dente", x, CY - 6, -41, 2, 6, 2, "tooth", "dente") for x in range(-10, 10, 6)]
for z in range(-37, -8, 7):
    for x in (-14, 12):
        teeth_up.append(cube("dente", x, CY - 9, z, 2, 6, 2, "tooth", "dente"))
    for x in (-12, 10):
        teeth_dn.append(cube("dente", x, CY - 6, z + 3, 2, 6, 2, "tooth", "dente"))

jaw = bone("mandibula", (0, CY - 6, 0),
           [cube("mandibula", -13, CY - 13, -43, 26, 7, 43, "jaw")] + teeth_dn, (-24, 0, 0))
head = bone("cabeca", (0, CY, 0), [
    cube("cranio", -15, CY - 3, -46, 30, 16, 46, "skull"),
    cube("testa", -10, CY + 13, -30, 20, 4, 28, "skull"),
    cube("olho_esq", 15, CY + 3, -34, 1, 5, 5, "eye", "olho"),
    cube("olho_dir", -16, CY + 3, -34, 1, 5, 5, "eye", "olho"),
] + teeth_up + [jaw])

outliner = [bone("leviatan", (0, CY, 0), [head] + chain)]

raw = b"".join(b"\0" + b"".join(bytes(p) for p in row) for row in px)


def chunk(t, d):
    return struct.pack(">I", len(d)) + t + d + struct.pack(">I", zlib.crc32(t + d))


png = (b"\x89PNG\r\n\x1a\n" + chunk(b"IHDR", struct.pack(">IIBBBBB", TEX, TEX, 8, 6, 0, 0, 0))
       + chunk(b"IDAT", zlib.compress(raw, 9)) + chunk(b"IEND", b""))
with open(os.path.join(HERE, "leviatan.png"), "wb") as f:
    f.write(png)

model = {
    "meta": {"format_version": "4.10", "model_format": "modded_entity", "box_uv": True},
    "name": "leviatan", "model_identifier": "leviatan",
    "modded_entity_entity_class": "", "modded_entity_version": "1.17",
    "modded_entity_flip_y": True, "visible_box": [1, 1, 0],
    "resolution": {"width": TEX, "height": TEX},
    "elements": elements, "outliner": outliner,
    "textures": [{"name": "leviatan.png", "id": "0", "uuid": uid(), "width": TEX, "height": TEX,
                  "uv_width": TEX, "uv_height": TEX, "particle": False, "render_mode": "default",
                  "visible": True, "internal": True, "saved": False,
                  "source": "data:image/png;base64," + base64.b64encode(png).decode()}],
}
with open(os.path.join(HERE, "leviatan.bbmodel"), "w", encoding="utf-8") as f:
    json.dump(model, f)
print(len(elements), "cubos; textura usada ate y =", shelf["y"] + shelf["h"])
