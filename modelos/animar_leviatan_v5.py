"""Le leviatan_v5.bbmodel e grava leviatan_v5_animado.bbmodel com duas animacoes:
nado  = ciclo em loop, onda lateral da cabeca a cauda;
salto = sai da agua, faz um arco e mergulha; cada parte do corpo passa pelo mesmo caminho da cabeca.
No salto, o ponto de origem do modelo (y = AGUA) fica na superficie da agua."""
import json, math, os, re, uuid

HERE = os.path.dirname(os.path.abspath(__file__))
CY, AGUA = 48, 0
m = json.load(open(os.path.join(HERE, "leviatan_v5.bbmodel"), encoding="utf-8"))
bones, sin = {}, math.sin


def walk(nodes):
    for n in nodes:
        if isinstance(n, dict):
            base, k = n["name"], 1
            while n["name"] in bones:          # nomes unicos: o jogo nao aceita ossos repetidos
                k += 1
                n["name"] = f"{base}_{k}"
            bones[n["name"]] = n
            walk(n["children"])


walk(m["outliner"])
for name, b in bones.items():
    if re.fullmatch(r"corpo\d+|cauda", name):
        b["rotation"] = [0, 0, 0]
N = sum(bool(re.fullmatch(r"corpo\d+", n)) for n in bones)
anims = {}


def grava(an, T, name, channel, vals):
    a = anims.setdefault(an, (T, {}))[1].setdefault(bones[name]["uuid"], {"name": name, "type": "bone", "keyframes": []})
    for i, v in enumerate(vals):
        x, y, z = (round(q, 3) for q in v)
        a["keyframes"].append({"channel": channel, "data_points": [{"x": x, "y": y, "z": z}], "uuid": str(uuid.uuid4()),
                               "time": round(T * i / (len(vals) - 1), 4), "color": -1, "interpolation": "catmullrom"})


# ------------------------------------------------------------ nado
T, STEPS, PHASE = 7.0, 12, .42


def key(name, channel, f):
    grava("nado", T, name, channel, [f(2 * math.pi * (i % STEPS) / STEPS) for i in range(STEPS + 1)])


key("leviatan", "position", lambda w: (0, 3 * sin(w), 0))
key("leviatan", "rotation", lambda w: (1.2 * sin(w + 1), 2 * sin(w), 1.8 * sin(w + .6)))
key("cabeca", "rotation", lambda w: (1.5 * sin(w + .8), 3.5 * sin(w + .7), 0))
key("mandibula", "rotation", lambda w: (4 * sin(w), 0, 0))
for k in range(1, N + 1):
    amp = 1 + 5 * ((k - 1) / (N - 1)) ** 1.2
    key(f"corpo{k}", "rotation", lambda w: (0, amp * sin(w - k * PHASE), 0))
key("cauda", "rotation", lambda w: (0, 12 * sin(w - (N + 1.4) * PHASE), 0))
NAD = [(s, "nadadeira_" + p + lado, fl, tw, lag) for s, lado in ((1, "esq"), (-1, "dir"))
       for p, fl, tw, lag in (("frente_", 9, 5, 0), ("tras_", 7, 4, 1.3))]
for s, n, flap, twist, lag in NAD:
    key(n + "1", "rotation", lambda w: (twist * sin(w - lag + 1.4), 0, s * flap * sin(w - lag)))
    for j in (2, 3, 4):
        if n + str(j) in bones:
            key(n + str(j), "rotation", lambda w: (0, 0, s * flap * .62 * sin(w - lag - .6 * (j - 1))))

# ------------------------------------------------------------ salto
TS, KS, ANG = 14.0, 42, 75          # segundos, quadros-chave, inclinacao maxima
CURVA, ARCO = 260, 960              # comprimento das curvas embaixo d'agua e do arco fora dela


def inclina(s):                     # graus; s = distancia no caminho, 0 = ponto em que sai da agua
    if s < -CURVA or s > ARCO + CURVA:
        return 0
    if s < 0:
        k = (s + CURVA) / CURVA
        return ANG * k * k * (3 - 2 * k)
    if s <= ARCO:
        return ANG * math.cos(math.pi * s / ARCO)
    k = (s - ARCO) / CURVA
    return -ANG * (1 - k * k * (3 - 2 * k))


S0, DS = -1500, 1
cam, z, y = [], 0.0, 0.0
for i in range(4200):
    cam.append((z, y))
    a = math.radians(inclina(S0 + i * DS + .5))
    z, y = z - math.cos(a) * DS, y + sin(a) * DS
z0, y0 = cam[-S0]
z1 = cam[-S0 + ARCO // 2][0]        # meio do arco fica em z = 0


def ponto(s):
    i = int(round(s - S0))
    return cam[i][0] - z1, cam[i][1] - y0 + AGUA


def direcao(a, b):
    (za, ya), (zb, yb) = ponto(a), ponto(b)
    return math.degrees(math.atan2(ya - yb, zb - za))


COMP = N * 30 + 75
ini, fim = -150, ARCO + COMP + 90   # pescoco: comeca escondido e termina com a cauda debaixo d'agua
linhas = {}
for i in range(KS + 1):
    p = i / KS
    s = ini + (fim - ini) * p
    t = TS * p
    zz, yy = ponto(s)
    d = [direcao(s - 30 * k, s - 30 * (k + 1)) for k in range(N)] + [direcao(s - 30 * N, s - 30 * N - 60)]
    raiz = d[0]
    fora = max(0, min(1, (s + 60) / 160)) * max(0, min(1, (ARCO + 40 - s) / 200))
    rot = lambda x, y=0, z=0: (-x, -y, z)       # Blockbench inverte X/Y em arquivos < 5.0
    linhas.setdefault(("leviatan", "position"), []).append((0, yy - CY, zz))
    linhas.setdefault(("leviatan", "rotation"), []).append(rot(raiz))
    linhas.setdefault(("cabeca", "rotation"), []).append(rot(.8 * (direcao(s + 60, s) - raiz) + 7 * fora))
    linhas.setdefault(("mandibula", "rotation"), []).append(rot(-13 * fora + 14 * (1 - fora)))
    for k in range(1, N + 1):
        ant = raiz if k == 1 else d[k - 2]
        linhas.setdefault((f"corpo{k}", "rotation"), []).append(rot(d[k - 1] - ant, .9 * sin(t * 1.5 - k * .4)))
    linhas.setdefault(("cauda", "rotation"), []).append(rot(d[N] - d[N - 1], 9 * sin(t * 1.5 - N * .4)))
    for sd, n, flap, twist, lag in NAD:
        atras = s - (30 if "frente" in n else 270)
        ab = max(0, min(1, (atras + 60) / 200)) * max(0, min(1, (ARCO + 60 - atras) / 200))   # abre fora d'agua
        linhas.setdefault((n + "1", "rotation"), []).append(rot(0, 0, sd * (-26 + 40 * ab + 5 * sin(t * 1.8 - lag))))
        for j in (2, 3, 4):
            if n + str(j) in bones:
                linhas.setdefault((n + str(j), "rotation"), []).append(rot(0, 0, sd * (-9 + 12 * ab + 3 * sin(t * 1.8 - lag - .6 * j))))
for (n, c), v in linhas.items():
    grava("salto", TS, n, c, v)

m["name"] = "leviatan_v5_animado"
m["animations"] = [{"uuid": str(uuid.uuid4()), "name": n, "loop": "loop" if n == "nado" else "once", "override": False,
                    "length": T_, "snapping": 24, "selected": n == "nado", "anim_time_update": "", "blend_weight": "",
                    "start_delay": "", "loop_delay": "", "animators": a} for n, (T_, a) in anims.items()]
json.dump(m, open(os.path.join(HERE, "leviatan_v5_animado.bbmodel"), "w", encoding="utf-8"))
v = (fim - ini) / TS
print("ossos do corpo", N, "| comprimento", COMP, "+ cauda | altura do arco", round(max(y for _, y in cam) - y0),
      "| fundo", round(y0 - cam[0][1]), "| bico sai aos", round((-75 - ini) / v, 1), "s | cauda some aos", round((ARCO + COMP - ini) / v, 1), "s")