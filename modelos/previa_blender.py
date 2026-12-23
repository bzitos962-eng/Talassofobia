"""Previa de um .bbmodel sem abrir o Blockbench (Workbench, rapido):
blender -b --factory-startup --python previa_blender.py -- modelo.bbmodel pasta_saida [animacao:tempo:azimute:elevacao:zoom ...]"""
import base64, json, math, os, sys
import bpy
from mathutils import Euler, Matrix, Vector

arq, saida, *vistas = sys.argv[sys.argv.index("--") + 1:]
d = json.load(open(arq, encoding="utf-8"))
nome = os.path.splitext(os.path.basename(arq))[0]
os.makedirs(saida, exist_ok=True)
tex = os.path.join(saida, nome + "_tex.png")
open(tex, "wb").write(base64.b64decode(d["textures"][0]["source"].split(",", 1)[1]))
TW, TH = d["resolution"]["width"], d["resolution"]["height"]
els = {e["uuid"]: e for e in d["elements"]}
anims = {a["name"]: a for a in d.get("animations", [])}
YUP = Matrix.Rotation(math.pi / 2, 4, "X")


def euler(r):     # ZYX do Blockbench: Rz * Ry * Rx
    return Euler([math.radians(float(v)) for v in r], "XYZ").to_matrix().to_4x4()


def valor(an, uid, canal, t, padrao):
    b = anims.get(an, {}).get("animators", {}).get(uid)
    ks = sorted((k for k in b["keyframes"] if k["channel"] == canal), key=lambda k: k["time"]) if b else []
    if not ks:
        return padrao
    v = lambda k: Vector([float(k["data_points"][0][c]) for c in "xyz"])
    r = v(ks[-1])
    for a, c in zip(ks, ks[1:]):
        if a["time"] <= t <= c["time"]:
            f = (t - a["time"]) / (c["time"] - a["time"])
            r = v(a).lerp(v(c), f)
            break
    if canal == "position":
        r.x *= -1       # arquivo < 5.0: X (e Y da rotacao) invertidos
    if canal == "rotation":
        r.x *= -1; r.y *= -1
    return r


def montar(an, t):
    vs, fs, uv = [], [], []

    def cubo(e, M):
        if e.get("rotation"):
            o = Vector(e["origin"])
            M = M @ Matrix.Translation(o) @ euler(e["rotation"]) @ Matrix.Translation(-o)
        g = e.get("inflate", 0)
        x0, y0, z0 = (v - g for v in e["from"])
        x1, y1, z1 = (v + g for v in e["to"])
        q = {"north": [(x1, y1, z0), (x0, y1, z0), (x0, y0, z0), (x1, y0, z0)],
             "south": [(x0, y1, z1), (x1, y1, z1), (x1, y0, z1), (x0, y0, z1)],
             "east": [(x1, y1, z1), (x1, y1, z0), (x1, y0, z0), (x1, y0, z1)],
             "west": [(x0, y1, z0), (x0, y1, z1), (x0, y0, z1), (x0, y0, z0)],
             "up": [(x0, y1, z0), (x1, y1, z0), (x1, y1, z1), (x0, y1, z1)],
             "down": [(x0, y0, z1), (x1, y0, z1), (x1, y0, z0), (x0, y0, z0)]}
        for f, pts in q.items():
            a, b, c, dd = e["faces"][f]["uv"]
            i = len(vs)
            vs.extend(YUP @ (M @ Vector(p)) for p in pts)
            fs.append((i, i + 1, i + 2, i + 3))
            uv.extend((x / TW, 1 - y / TH) for x, y in ((a, b), (c, b), (c, dd), (a, dd)))

    def osso(b, M):
        o = Vector(b["origin"])
        r = Vector([float(x) for x in b.get("rotation", (0, 0, 0))]) + valor(an, b["uuid"], "rotation", t, Vector((0, 0, 0)))
        p = valor(an, b["uuid"], "position", t, Vector((0, 0, 0)))
        s = valor(an, b["uuid"], "scale", t, Vector((1, 1, 1)))
        M = M @ Matrix.Translation(o + p) @ euler(r) @ Matrix.Diagonal((*s, 1)) @ Matrix.Translation(-o)
        for c in b["children"]:
            cubo(els[c], M) if isinstance(c, str) else osso(c, M)
    for b in d["outliner"]:
        osso(b, Matrix())
    me = bpy.data.meshes.new("m")
    me.from_pydata(vs, [], fs)
    me.uv_layers.new().data.foreach_set("uv", [c for p in uv for c in p])
    return me, vs


sc = bpy.context.scene
for o in list(bpy.data.objects):
    bpy.data.objects.remove(o)
mat = bpy.data.materials.new("t")
mat.use_nodes = True
nt = mat.node_tree
im = nt.nodes.new("ShaderNodeTexImage")
im.image, im.interpolation = bpy.data.images.load(tex), "Closest"
nt.nodes.active = im
sc.render.engine = "BLENDER_WORKBENCH"
sh = sc.display.shading
sh.show_specular_highlight = False
sh.light, sh.color_type, sh.show_cavity = "STUDIO", "TEXTURE", False
sc.render.resolution_x, sc.render.resolution_y = 1100, 700
sc.view_settings.view_transform = "Standard"
sc.world = sc.world or bpy.data.worlds.new("w")
sc.world.color = (.02, .04, .06)
cam = bpy.data.objects.new("c", bpy.data.cameras.new("c"))
cam.data.clip_end = 5000
sc.collection.objects.link(cam)
sc.camera = cam
if os.environ.get("AGUA"):              # superficie da agua na altura dada (coordenadas do modelo)
    h = float(os.environ["AGUA"])
    ag = bpy.data.meshes.new("agua")
    ag.from_pydata([(-6000, -6000, h), (6000, -6000, h), (6000, 6000, h), (-6000, 6000, h)], [], [(0, 1, 2, 3)])
    ma = bpy.data.materials.new("agua")
    ma.diffuse_color = (.02, .09, .14, 1)
    ag.materials.append(ma)
    sc.collection.objects.link(bpy.data.objects.new("agua", ag))
for i, v in enumerate(vistas or ["-:0:-50:15:1"]):
    an, t, az, el, zoom, *foco = v.split(":")
    me, vs = montar(an, float(t))
    me.materials.append(mat)
    ob = bpy.data.objects.new("o", me)
    sc.collection.objects.link(ob)
    lo = Vector([min(p[k] for p in vs) for k in range(3)])
    hi = Vector([max(p[k] for p in vs) for k in range(3)])
    alvo = (lo + hi) / 2
    if foco:            # foco em coordenadas do modelo: x,y,z
        alvo = YUP @ Vector([float(q) for q in foco[0].split(",")])
    a, e = math.radians(float(az)), math.radians(float(el))
    dirv = Vector((math.sin(a) * math.cos(e), math.cos(a) * math.cos(e), math.sin(e)))   # az 0 = de frente (-Z)
    cam.location = alvo + dirv * (float(os.environ.get("DIST") or (hi - lo).length * 1.15) / float(zoom))
    cam.rotation_euler = (-dirv).to_track_quat("-Z", "Y").to_euler()
    if os.environ.get("RECORTE"):       # fundo transparente, sem perspectiva e enquadrado: icones e silhuetas
        sc.render.film_transparent = True
        sc.render.resolution_x = sc.render.resolution_y = int(os.environ["RECORTE"])
        eixo = [cam.rotation_euler.to_matrix() @ Vector(q) for q in ((1, 0, 0), (0, 1, 0))]
        lim = [(min(v.dot(q) for v in vs), max(v.dot(q) for v in vs)) for q in eixo]
        cam.data.type, cam.data.ortho_scale = "ORTHO", max(b - a for a, b in lim) * 1.04
        cam.location = sum((q * ((a + b) / 2) for q, (a, b) in zip(eixo, lim)), Vector()) + dirv * (alvo.dot(dirv) + (hi - lo).length * 1.2)
    sc.render.filepath = os.path.join(saida, f"{nome}_{i}.png")
    bpy.ops.render.render(write_still=True)
    bpy.data.objects.remove(ob)
