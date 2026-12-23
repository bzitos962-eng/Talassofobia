"""Base comum para gerar criaturas .bbmodel (Blockbench, Modded Entity).
Uso: m = Modelo("nome"); m.cube(...); m.bone(...); m.key(...); m.salvar([raiz]).
Pintor: shader(x, y, z, face) no espaco do cubo SEM rotacao -> None | (r,g,b) | (r,g,b,a)."""
import base64, json, math, os, random, struct, uuid, zlib

HERE = os.path.dirname(os.path.abspath(__file__))


def lerp(a, b, t):
    return a + (b - a) * t


def mix(a, b, t):
    t = 0.0 if t < 0 else 1.0 if t > 1 else t
    return tuple(p + (q - p) * t for p, q in zip(a, b))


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


def rects(u, v, w, h, d):
    return {"east": (u, v + d, d, h), "north": (u + d, v + d, w, h), "west": (u + d + w, v + d, d, h),
            "south": (u + 2 * d + w, v + d, w, h), "up": (u + d, v, w, d), "down": (u + d + w, v, w, d)}


class Modelo:
    def __init__(self, nome, tw=1024, res=3, seed=1):
        self.nome, self.tw, self.res = nome, tw, res
        self.rng = random.Random(seed)
        self.cubes, self.anims = [], {}

    def uid(self):
        return str(uuid.UUID(int=self.rng.getrandbits(128), version=4))

    def cube(self, nome, x, y, z, w, h, d, sh, infl=0.0, rot=None, origin=(0, 0, 0), share=None):
        w, h, d = (max(1, round(v)) for v in (w, h, d))
        c = dict(name=nome, x=x, y=y, z=z, w=w, h=h, d=d, sh=sh, infl=infl, rot=rot,
                 origin=origin, share=share and (share, w, h, d), id=self.uid())
        self.cubes.append(c)
        return c["id"]

    def bone(self, nome, origin, children, rot=(0, 0, 0)):
        return {"name": nome, "origin": list(origin), "rotation": list(rot), "color": 0, "uuid": self.uid(),
                "export": True, "mirror_uv": False, "isOpen": False, "locked": False,
                "visibility": True, "autouv": 0, "children": children}

    def key(self, anim, dur, osso, canal, f, passos=6, aberto=False):
        """f(p) com p de 0 a 1 (fase do ciclo) -> (x, y, z)."""
        a = self.anims.setdefault(anim, {"dur": dur, "ossos": {}})
        b = a["ossos"].setdefault(osso["uuid"], {"name": osso["name"], "type": "bone", "keyframes": []})
        for i in range(passos + 1):
            x, y, z = (round(v, 3) for v in f(i / passos if aberto else (i % passos) / passos))
            b["keyframes"].append({"channel": canal, "data_points": [{"x": x, "y": y, "z": z}],
                                   "uuid": self.uid(), "time": round(dur * i / passos, 4),
                                   "color": -1, "interpolation": "catmullrom"})

    def salvar(self, raiz):
        R, TW = self.res, self.tw
        uvs, todo = {}, []
        for c in self.cubes:
            c["key"] = c["share"] or c["id"]
            if c["key"] not in uvs:
                uvs[c["key"]] = None
                todo.append(c)
        todo.sort(key=lambda c: (-(c["h"] + c["d"]), -(c["w"] + c["d"])))
        shelves, top = [], 0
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
        W, H = TW * R, TH * R
        buf = bytearray(W * H * 4)
        grain = random.Random(3)
        for c in todo:
            x0, y0, z0, w, h, d = (c[k] for k in "xyzwhd")
            x1, y1, z1 = x0 + w, y0 + h, z0 + d
            for f, (rx, ry, rw, rh) in rects(*uvs[c["key"]], w, h, d).items():
                for j in range(rh * R):
                    for i in range(rw * R):
                        a, b = (i + .5) / R, (j + .5) / R
                        if f == "east": p = (x1, y1 - b, z1 - a)
                        elif f == "west": p = (x0, y1 - b, z0 + a)
                        elif f == "north": p = (x1 - a, y1 - b, z0)
                        elif f == "south": p = (x0 + a, y1 - b, z1)
                        elif f == "up": p = (x1 - a, y1, z1 - b)
                        else: p = (x1 - a, y0, z1 - b)
                        col = c["sh"](*p, f)
                        if col is None:
                            continue
                        al = col[3] if len(col) > 3 else 255
                        n = grain.uniform(-3, 3)
                        o = ((ry * R + j) * W + rx * R + i) * 4
                        buf[o:o + 4] = bytes([max(0, min(255, int(q + n))) for q in col[:3]]
                                             + [max(0, min(255, int(al)))])
        raw = b"".join(b"\0" + bytes(buf[r * W * 4:(r + 1) * W * 4]) for r in range(H))

        def chunk(t, dd):
            return struct.pack(">I", len(dd)) + t + dd + struct.pack(">I", zlib.crc32(t + dd))
        png = (b"\x89PNG\r\n\x1a\n" + chunk(b"IHDR", struct.pack(">IIBBBBB", W, H, 8, 6, 0, 0, 0))
               + chunk(b"IDAT", zlib.compress(raw, 9)) + chunk(b"IEND", b""))
        open(os.path.join(HERE, self.nome + ".png"), "wb").write(png)

        els = []
        for c in self.cubes:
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
            e = {"name": c["name"], "box_uv": True, "rescale": False, "locked": False, "from": [x, y, z],
                 "to": [x + w, y + h, z + d], "autouv": 0, "color": 0, "origin": list(c["origin"]),
                 "uv_offset": [u, v], "faces": faces, "type": "cube", "uuid": c["id"]}
            if c["infl"]:
                e["inflate"] = c["infl"]
            if c["rot"]:
                e["rotation"] = list(c["rot"])
            els.append(e)
        model = {
            "meta": {"format_version": "4.10", "model_format": "modded_entity", "box_uv": True},
            "name": self.nome, "model_identifier": self.nome, "modded_entity_entity_class": "",
            "modded_entity_version": "1.17", "modded_entity_flip_y": True, "visible_box": [1, 1, 0],
            "resolution": {"width": TW, "height": TH}, "elements": els, "outliner": raiz,
            "textures": [{"name": self.nome + ".png", "id": "0", "uuid": self.uid(), "width": W, "height": H,
                          "uv_width": TW, "uv_height": TH, "particle": False, "render_mode": "default",
                          "visible": True, "internal": True, "saved": False,
                          "source": "data:image/png;base64," + base64.b64encode(png).decode()}],
            "animations": [{"uuid": self.uid(), "name": n, "loop": a.get("loop", "loop"),"override": False, "length": a["dur"],
                            "snapping": 24, "selected": True, "anim_time_update": "", "blend_weight": "",
                            "start_delay": "", "loop_delay": "", "animators": a["ossos"]}
                           for n, a in self.anims.items()],
        }
        json.dump(model, open(os.path.join(HERE, self.nome + ".bbmodel"), "w", encoding="utf-8"))
        nk = sum(len(b["keyframes"]) for a in self.anims.values() for b in a["ossos"].values())
        print(self.nome, len(els), "cubos; textura", W, "x", H, "; png KB", len(png) // 1024, "; quadros-chave", nk)
