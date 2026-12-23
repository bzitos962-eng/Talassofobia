"""Simula a cena do tubarao pendurado (Isca.java): desenha os quadros e avisa se o gigante bate em algum bloco da base.
blender -b --factory-startup --python cena_isca.py -- tubarao_v3_morte.bbmodel pasta_saida previa_blender.py (blocos_base.json = blocos da base)"""
import sys, os, json, math
src = open(sys.argv[sys.argv.index("--") + 3], encoding="utf-8").read()
src = src.replace("osso(b, Matrix())", "osso(b, RAIZ)").replace('valor(an, b["uuid"], "rotation", t, Vector((0, 0, 0)))', 'Vector(GIRA.get(b.get("name") or NOMES.get(b["uuid"]), (0, 0, 0)))')
a, b = src.split('for i, v in enumerate(vistas or')
RAIZ, GIRA, NOMES = None, {}, {}
exec(a)
NOMES.update({g["uuid"]: g["name"] for g in d.get("groups", [])})
CX, PX, PZ = 28.5, 28, 4                         # x do tubarao e pe do guindaste (Isca.LUGAR, PX, PZ)
# t, altura e z do canto da boca, inclinacao, boca: iguais a Isca.K
K = [(26, 252, -17.7, 90, 0), (44, 289, -17.7, 90, .7), (54, 308, -17.7, 90, 1), (61, 317, -17.7, 91, 1), (65, 319, -17.5, 92, 0), (74, 313, -17.8, 94, 0), (84, 294, -19, 99, 0), (98, 264, -36, 118, 0), (116, 222, -64, 145, 0)]
def inclina(a, b, c, k):
    p, q = (b[k] - a[k]) / (b[0] - a[0]), (c[k] - b[k]) / (c[0] - b[0])
    return 0 if p * q <= 0 else 2 * p * q / (p + q)
def curva(t):
    t = max(K[0][0], min(K[-1][0], t)); i = 0
    while i < len(K) - 2 and t > K[i + 1][0]: i += 1
    a, b = K[i], K[i + 1]; h = b[0] - a[0]; f = (t - a[0]) / h; r = []
    for c in range(1, 5):
        ma = (b[c] - a[c]) / h if i == 0 else inclina(K[i - 1], a, b, c); mb = (b[c] - a[c]) / h if i == len(K) - 2 else inclina(a, b, K[i + 2], c)
        r.append((2*f**3 - 3*f*f + 1) * a[c] + (f**3 - 2*f*f + f) * h * ma + (3*f*f - 2*f**3) * b[c] + (f**3 - f*f) * h * mb)
    return r
def pose(px, py, pz, ang, k, zp):
    return Matrix.Translation((px, py, pz)) @ Matrix.Rotation(math.pi, 4, "Y") @ Matrix.Rotation(math.radians(ang), 4, "X") @ Matrix.Scale(k, 4) @ Matrix.Translation((0, -34, -zp))
def poe(me, nome):
    me.materials.append(mat); o = bpy.data.objects.new(nome, me); sc.collection.objects.link(o); return o
def caixas(bs, cor, nome):
    vs, fs = [], []
    for x, y, z in bs:
        i = len(vs); vs += [YUP @ Vector((x + a, y + b, z + c)) for a in (0, 1) for b in (0, 1) for c in (0, 1)]
        fs += [tuple(i + q for q in f) for f in ((0, 1, 3, 2), (4, 6, 7, 5), (0, 4, 5, 1), (2, 3, 7, 6), (0, 2, 6, 4), (1, 5, 7, 3))]
    me = bpy.data.meshes.new(nome); me.from_pydata(vs, [], fs); m = bpy.data.materials.new(nome); m.diffuse_color = (*cor, 1); me.materials.append(m)
    sc.collection.objects.link(bpy.data.objects.new(nome, me))
sh.color_type = "TEXTURE"
bl = json.load(open(os.path.join(os.path.dirname(sys.argv[sys.argv.index("--") + 3]), "blocos_base.json")))
base = {(x, y, z) for x, y, z, n in bl}
gr = [(PX, y, PZ) for y in range(321, 341)] + [(PX, 341, PZ + i) for i in range(-15, 5)] + [(PX, 340 - i, PZ - 4 + i) for i in range(4)] + [(PX, y, PZ + i) for y in (339, 340) for i in (3, 4)]
barco = {(x, y, z) for x in range(21, 27) for y in range(318, 326) for z in range(1, 13)}      # caixa em volta do barco parado
caixas([b for b in base], (.35, .22, .12), "base"); caixas(gr, (.62, .45, .25), "guindaste")
caixas([(x, y, z) for x in (23, 24) for y in (320, 321) for z in range(1, 12)], (.8, .8, .8), "barco"); caixas([(PX, y, PZ - 15) for y in range(334, 341)], (.2, .2, .22), "corrente")
ag = bpy.data.meshes.new("agua"); ag.from_pydata([YUP @ Vector(p) for p in ((-400, 319.9, -400), (400, 319.9, -400), (400, 319.9, 400), (-400, 319.9, 400))], [], [(0, 1, 2, 3)])
mm = bpy.data.materials.new("agua"); mm.diffuse_color = (.03, .13, .2, 1); ag.materials.append(mm); sc.collection.objects.link(bpy.data.objects.new("agua", ag))
sc.world.color = (.35, .45, .5); sc.render.resolution_x, sc.render.resolution_y = 800, 450
cam.data.sensor_fit = "VERTICAL"; cam.data.angle = math.radians(62)
def camera(p, alvo):
    cam.location = YUP @ Vector(p); cam.rotation_euler = ((YUP @ Vector(alvo)) - cam.location).to_track_quat("-Z", "Y").to_euler()
GIRA = {"mandibula": (-14, 0, 0)}; RAIZ = pose(CX, 332.0, PZ - 14.5, -90, .02125, 165)
pequeno = poe(montar("-", 0)[0], "pequeno")
solidos = base | set(gr) | barco
VER = (20, 48, 56, 63, 66, 72, 80, 90)
for t in sorted(set(VER) | set(range(48, 92, 6))):
    y, z, ang, boca = curva(t)
    GIRA = {"mandibula": (-40 * boca, 0, 0), "cabeca": (14 * boca, 0, 0)}
    GIRA.update({f"corpo{i}": (0, -.9 * i * math.sin(t * .3 - i * .55), 0) for i in range(1, 10)})
    RAIZ = pose(CX, y, z, ang, .56, -8)
    me, vs = montar("-", 0); o = poe(me, "grande"); pequeno.hide_render = t > 63
    inv = YUP.inverted(); bate = {}
    for f in me.polygons:                                       # amostra as faces e ve se caem dentro de blocos
        q = [inv @ me.vertices[i].co for i in f.vertices]
        for u in (.0, .25, .5, .75, 1):
            for v in (.0, .5, 1):
                p = q[0].lerp(q[1], u).lerp(q[3].lerp(q[2], u), v); c = (math.floor(p.x), math.floor(p.y), math.floor(p.z))
                if c in solidos: bate[c] = bate.get(c, 0) + 1
    print("T", t, "bate em", len(bate), sorted(bate)[:8], flush=True)
    if t not in VER: bpy.data.objects.remove(o); continue
    a = math.radians(-72); e = math.radians(6); camera((-12, 325, -22), (-12 - math.sin(a) * math.cos(e), 325 + math.sin(e), -22 + math.cos(a) * math.cos(e))); sc.render.filepath = os.path.join(saida, "cena_%03d.png" % t); bpy.ops.render.render(write_still=True)
    bpy.data.objects.remove(o)
camera((18.5, 323.6, 26), (22, 327, 0)); sc.render.filepath = os.path.join(saida, "cena_barco.png"); pequeno.hide_render = False; bpy.ops.render.render(write_still=True)