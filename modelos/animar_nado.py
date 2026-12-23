"""Le leviatan_v4.bbmodel e grava leviatan_v4_nado.bbmodel com a animacao 'nado'.
Onda lateral que nasce na cabeca e cresce ate a cauda. Roda em segundos."""
import json, math, os, re, uuid

HERE = os.path.dirname(os.path.abspath(__file__))
T = 6.0            # segundos por ciclo (maior = mais pesado)
STEPS = 12         # quadros-chave por ciclo
PHASE = 0.55       # atraso da onda de um osso para o outro

m = json.load(open(os.path.join(HERE, "leviatan_v4.bbmodel"), encoding="utf-8"))
bones = {}


def walk(nodes):
    for n in nodes:
        if isinstance(n, dict):
            bones.setdefault(n["name"], n)
            walk(n["children"])


walk(m["outliner"])
for name, b in bones.items():        # corpo reto em repouso: a curva vem da animacao
    if re.fullmatch(r"corpo\d+|cauda", name):
        b["rotation"] = [0, 0, 0]

animators = {}


def key(name, channel, f):
    b = bones[name]
    a = animators.setdefault(b["uuid"], {"name": name, "type": "bone", "keyframes": []})
    for i in range(STEPS + 1):
        w = 2 * math.pi * (i % STEPS) / STEPS
        x, y, z = (round(v, 3) for v in f(w))
        a["keyframes"].append({"channel": channel, "data_points": [{"x": x, "y": y, "z": z}],
                               "uuid": str(uuid.uuid4()), "time": round(T * i / STEPS, 4),
                               "color": -1, "interpolation": "catmullrom"})


sin = math.sin
key("leviatan", "position", lambda w: (0, 3 * sin(w), 0))
key("leviatan", "rotation", lambda w: (1.2 * sin(w + 1), 2 * sin(w), 1.8 * sin(w + .6)))
key("cabeca", "rotation", lambda w: (1.5 * sin(w + .8), 3.5 * sin(w + .7), 0))
key("mandibula", "rotation", lambda w: (4 * sin(w), 0, 0))
for k in range(1, 11):
    amp = 1.2 + 6.3 * ((k - 1) / 9) ** 1.3
    key(f"corpo{k}", "rotation", lambda w, k=k, amp=amp: (0, amp * sin(w - k * PHASE), 0))
key("cauda", "rotation", lambda w: (0, 13 * sin(w - 11.4 * PHASE), 0))
for s, side in ((1, "esq"), (-1, "dir")):
    for base, flap, twist, lag in (("nadadeira_frente_", 9, 5, 0), ("nadadeira_tras_", 7, 4, 1.3)):
        n = base + side
        key(n + "1", "rotation", lambda w: (twist * sin(w - lag + 1.4), 0, s * flap * sin(w - lag)))
        for j in (2, 3, 4):
            if n + str(j) in bones:
                key(n + str(j), "rotation", lambda w: (0, 0, s * flap * .62 * sin(w - lag - .6 * (j - 1))))

m["name"] = "leviatan_v4_nado"
m["animations"] = [{"uuid": str(uuid.uuid4()), "name": "nado", "loop": "loop", "override": False,
                    "length": T, "snapping": 24, "selected": True, "anim_time_update": "",
                    "blend_weight": "", "start_delay": "", "loop_delay": "", "animators": animators}]
json.dump(m, open(os.path.join(HERE, "leviatan_v4_nado.bbmodel"), "w", encoding="utf-8"))
print(len(animators), "ossos animados:", ", ".join(a["name"] for a in animators.values()))
