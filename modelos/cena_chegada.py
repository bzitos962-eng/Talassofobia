"""Simula a chegada de barco (Chegada.java): desenha os quadros e avisa se o barco bate em algum bloco da base.
blender -b --factory-startup --python cena_chegada.py -- barco_v2.bbmodel pasta_saida previa_blender.py"""
import sys, os, json, math
arg = sys.argv[sys.argv.index("--") + 1:]
src = open(arg[2], encoding="utf-8").read()
exec(src.split('for i, v in enumerate(vistas or')[0])
RETA, RAIO, SOBRA, VX, VY, VZ, LZ = 85, 17, 4, 24, 319.326, 6.2, -17
IDA, FREIA, VAI, TROCA, VOLTA, PARADO = RETA + RAIO * math.pi / 2 + SOBRA, 70, 215, 12, 150, 34
OLHO = (-24, 330, -46)
def caminho(t):
    t = max(0, t)
    if t >= VAI:
        f = max(0, min(1, (t - VAI - TROCA) / VOLTA)); de = LZ - RAIO - SOBRA
        return VX, de + (VZ - de) * f**3 * (f * (6 * f - 15) + 10), 0
    v = IDA / (VAI - FREIA / 2); falta = VAI - t; s = v * t if falta > FREIA else IDA - v * falta**2 / (2 * FREIA)
    if s < RETA: return VX + RAIO + RETA - s, LZ, 90
    a = min(math.pi / 2, (s - RETA) / RAIO); resto = max(0, s - RETA - RAIO * math.pi / 2)
    return VX + RAIO - RAIO * math.sin(a), LZ - RAIO + RAIO * math.cos(a) - resto, 90 - math.degrees(a)
def lugar(t):
    x, z, g = caminho(t)
    return Matrix.Translation((x, VY, z)) @ Matrix.Rotation(math.radians(g), 4, "Y")
def caixas(bs, cor, nome):
    vs, fs = [], []
    for x, y, z in bs:
        i = len(vs); vs += [YUP @ Vector((x + a, y + b, z + c)) for a in (0, 1) for b in (0, 1) for c in (0, 1)]
        fs += [tuple(i + q for q in f) for f in ((0, 1, 3, 2), (4, 6, 7, 5), (0, 4, 5, 1), (2, 3, 7, 6), (0, 2, 6, 4), (1, 5, 7, 3))]
    me = bpy.data.meshes.new(nome); me.from_pydata(vs, [], fs); mt = bpy.data.materials.new(nome); mt.diffuse_color = (*cor, 1); me.materials.append(mt)
    o = bpy.data.objects.new(nome, me); sc.collection.objects.link(o); return o
sh.color_type = "TEXTURE"
bl = json.load(open(os.path.join(os.path.dirname(arg[2]), "blocos_base.json")))
base = {(x, y, z) for x, y, z, n in bl if not any(q in n for q in ("barrier", "light", "water", "air"))}
caixas(base, (.35, .22, .12), "base")
ag = bpy.data.meshes.new("agua"); ag.from_pydata([YUP @ Vector(p) for p in ((-400, 319.9, -400), (400, 319.9, -400), (400, 319.9, 400), (-400, 319.9, 400))], [], [(0, 1, 2, 3)])
mm = bpy.data.materials.new("agua"); mm.diffuse_color = (.03, .13, .2, 1); ag.materials.append(mm); sc.collection.objects.link(bpy.data.objects.new("agua", ag))
sc.world.color = (.35, .45, .5); sc.render.resolution_x, sc.render.resolution_y = 800, 450
cam.data.sensor_fit = "VERTICAL"; cam.data.angle = math.radians(50); cam.data.clip_end = 2000
r = montar("-", 0); me = r[0] if isinstance(r, tuple) else r; me.materials.append(mat)
bar = bpy.data.objects.new("barco", me); sc.collection.objects.link(bar); inv = YUP.inverted()
pts = []
for f in me.polygons:
    q = [inv @ me.vertices[i].co / 16 for i in f.vertices]
    pts += [q[0].lerp(q[1], a).lerp(q[3].lerp(q[2], a), b) for a in (0, .25, .5, .75, 1) for b in (0, .5, 1)]
cx = [(min(p[i] for p in pts), max(p[i] for p in pts)) for i in range(3)]; print("medidas do barco", cx)
pts = list({(round(p.x, 1), round(p.y, 1), round(p.z, 1)) for p in pts}); print("pontos", len(pts))
gente = caixas([(0, 0, 0)], (.1, .5, .6), "gente")
def toca(t):
    M = lugar(t); r = set()
    for p in pts:
        w = M @ Vector(p); c = (math.floor(w.x), math.floor(w.y), math.floor(w.z))
        if c in base: r.add(c)
    return r
parado = toca(VAI + TROCA + VOLTA); print("ja encosta parado:", len(parado), sorted(parado)[:6])
for t in range(0, 380, 6):
    b = toca(t) - parado
    if b: print("T", t, "bate em", len(b), sorted(b)[:8], flush=True)
print("velocidade maxima", max(math.dist(caminho(t)[:2], caminho(t + 1)[:2]) for t in range(400)) * 20, "blocos/s")
for t in (2, 60, 120, 160, 214, 280, 320, 377):
    M = lugar(t); bar.matrix_world = YUP @ M @ Matrix.Scale(1 / 16, 4) @ inv
    gente.matrix_world = YUP @ M @ Matrix.Translation((-1.3, .674, 2.6)) @ Matrix.Diagonal((.6, 1.8, .6, 1)) @ inv
    x, z, _ = caminho(t); alvo = (x + .3 * (22 - x), 324, z + .3 * (12 - z))
    cam.data.angle = math.radians(max(20, min(45, 2 * math.degrees(math.atan(15 / math.hypot(x - OLHO[0], z - OLHO[2]))))))
    cam.location = YUP @ Vector(OLHO); cam.rotation_euler = ((YUP @ Vector(alvo)) - cam.location).to_track_quat("-Z", "Y").to_euler()
    sc.render.filepath = os.path.join(arg[1], "chegada_%03d.png" % t); bpy.ops.render.render(write_still=True)