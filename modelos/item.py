"""Itens de mao (formato Java Block/Item): gera nome.bbmodel, nome.json e nome.png.
Regras do Minecraft: coordenadas de -16 a 32 e giro so de 22,5 em 22,5 graus, em um eixo por peca.
Pintor: sh(x, y, z, face) no espaco da peca sem giro -> None (transparente) | (r, g, b)."""
import base64, json, math, os, random, struct, uuid, zlib
from base_modelo import HERE


class Item:
    def __init__(self, nome, res=4, seed=1):
        self.nome, self.res, self.rng, self.pecas = nome, res, random.Random(seed), []

    def caixa(self, nome, de, ate, sh, eixo=None, ang=0, origem=None):
        assert all(-16 <= a < b <= 32 for a, b in zip(de, ate)), (nome, de, ate)
        assert ang in (-45, -22.5, 0, 22.5, 45)
        self.pecas.append(dict(nome=nome, de=[round(v, 3) for v in de], ate=[round(v, 3) for v in ate], sh=sh, eixo=eixo, ang=ang,
                               origem=[round(v, 3) for v in origem or [(a + b) / 2 for a, b in zip(de, ate)]]))

    def tubo(self, nome, eixo, c, r, a0, a1, sh):
        """cilindro de 8 lados: duas caixas retas e duas giradas 45 graus. c = centro nos outros dois eixos."""
        k, q = "xyz".index(eixo), r * math.tan(math.pi / 8)
        o1, o2 = [i for i in range(3) if i != k]
        for i, (l1, l2, ang) in enumerate(((r, q, 0), (q, r, 0), (r, q, 45), (q, r, 45))):
            de, ate, f = [0] * 3, [0] * 3, .012 * i
            de[k], ate[k] = a0 + f, a1 - f
            de[o1], ate[o1], de[o2], ate[o2] = c[0] - l1, c[0] + l1, c[1] - l2, c[1] + l2
            self.caixa(nome, de, ate, sh, eixo if ang else None, ang)

    def salvar(self, display):
        R, fs = self.res, []
        for p in self.pecas:
            w, h, d = (b - a for a, b in zip(p["de"], p["ate"]))
            for f, (fw, fh) in {"north": (w, h), "south": (w, h), "east": (d, h), "west": (d, h), "up": (w, d), "down": (w, d)}.items():
                fs.append((p, f, fw, fh, max(1, math.ceil(fw * R - .01)), max(1, math.ceil(fh * R - .01))))
        fs.sort(key=lambda q: (-q[5], -q[4]))
        T = 64
        while True:
            x = y = alto = 0
            lugar = []
            for q in fs:
                if x + q[4] > T:
                    x, y, alto = 0, y + alto, 0
                lugar.append((x, y))
                x, alto = x + q[4], max(alto, q[5])
            if y + alto <= T:
                break
            T *= 2
        buf, grao, uv = bytearray(T * T * 4), random.Random(3), {}
        for (p, f, fw, fh, pw, ph), (ox, oy) in zip(fs, lugar):
            (x0, y0, z0), (x1, y1, z1) = p["de"], p["ate"]
            uv[id(p), f] = [ox, oy, ox + pw, oy + ph]
            for j in range(ph):
                for i in range(pw):
                    a, b = (i + .5) / pw * fw, (j + .5) / ph * fh
                    pt = {"north": (x1 - a, y1 - b, z0), "south": (x0 + a, y1 - b, z1), "east": (x1, y1 - b, z1 - a),
                          "west": (x0, y1 - b, z0 + a), "up": (x0 + a, y1, z0 + b), "down": (x0 + a, y0, z1 - b)}[f]
                    c = p["sh"](*pt, f)
                    if c:
                        n, o = grao.uniform(-4, 4), ((oy + j) * T + ox + i) * 4
                        buf[o:o + 4] = bytes([max(0, min(255, int(v + n))) for v in c[:3]] + [255])
        chunk = lambda t, d: struct.pack(">I", len(d)) + t + d + struct.pack(">I", zlib.crc32(t + d))
        png = (b"\x89PNG\r\n\x1a\n" + chunk(b"IHDR", struct.pack(">IIBBBBB", T, T, 8, 6, 0, 0, 0))
               + chunk(b"IDAT", zlib.compress(b"".join(b"\0" + bytes(buf[r * T * 4:(r + 1) * T * 4]) for r in range(T)), 9)) + chunk(b"IEND", b""))
        uid = lambda: str(uuid.UUID(int=self.rng.getrandbits(128), version=4))
        els, js = [], []
        for p in self.pecas:
            faces = {f: uv[id(p), f] for f in ("north", "east", "south", "west", "up", "down")}
            e = {"name": p["nome"], "box_uv": False, "rescale": False, "locked": False, "from": p["de"], "to": p["ate"], "autouv": 0, "color": 0,
                 "origin": p["origem"], "faces": {f: {"uv": u, "texture": 0} for f, u in faces.items()}, "type": "cube", "uuid": uid()}
            k = {"from": p["de"], "to": p["ate"], "faces": {f: {"uv": [round(v * 16 / T, 4) for v in u], "texture": "#0"} for f, u in faces.items()}}
            if p["eixo"]:
                e["rotation"] = [p["ang"] if a == p["eixo"] else 0 for a in "xyz"]
                k["rotation"] = {"angle": p["ang"], "axis": p["eixo"], "origin": p["origem"]}
            els.append(e)
            js.append(k)
        grupo = {"name": self.nome, "origin": [8, 8, 8], "rotation": [0, 0, 0], "color": 0, "uuid": uid(), "export": True, "isOpen": False,
                 "locked": False, "visibility": True, "autouv": 0, "children": [e["uuid"] for e in els]}
        bb = {"meta": {"format_version": "4.10", "model_format": "java_block", "box_uv": False}, "name": self.nome, "parent": "",
              "ambientocclusion": True, "front_gui_light": False, "visible_box": [1, 1, 0], "resolution": {"width": T, "height": T},
              "elements": els, "outliner": [grupo], "display": display,
              "textures": [{"name": self.nome + ".png", "folder": "item", "namespace": "", "id": "0", "uuid": uid(), "width": T, "height": T,
                            "uv_width": T, "uv_height": T, "particle": True, "render_mode": "default", "visible": True, "internal": True, "saved": False,
                            "source": "data:image/png;base64," + base64.b64encode(png).decode()}]}
        cam = os.path.join(HERE, self.nome)
        open(cam + ".png", "wb").write(png)
        json.dump(bb, open(cam + ".bbmodel", "w", encoding="utf-8"))
        json.dump({"textures": {"0": "item/" + self.nome, "particle": "item/" + self.nome}, "elements": js, "display": display},
                  open(cam + ".json", "w", encoding="utf-8"))
        print(self.nome, len(els), "pecas; textura", T, "x", T)
