"""Acrescenta a animacao 'morte' (6 s, para na ultima pose) nos bichos que podem ser derrotados.
Le <nome>.bbmodel e grava <nome>_morte.bbmodel, com as animacoes antigas junto. Uso: python animar_morte.py [nome ...]
O corpo so se mexe; quem afunda e o jogo (classe MorteLonga)."""
import json, math, os, random, sys, uuid

HERE = os.path.dirname(os.path.abspath(__file__))
T, K = 6.0, 30
sin, cos, pi = math.sin, math.cos, math.pi


def sobe(t, a, b):                       # 0 antes de a, 1 depois de b, suave
    k = max(0, min(1, (t - a) / (b - a)))
    return k * k * (3 - 2 * k)


def treme(t, dur, vel, fase=0):          # espasmo que vai perdendo a forca
    return sin(t * vel + fase) * math.exp(-t / dur) * min(1, t * 6)


class M:
    def __init__(self, nome):
        self.d = json.load(open(os.path.join(HERE, nome + ".bbmodel"), encoding="utf-8"))
        self.nome, self.b, self.an = nome, {}, {}
        self.anda(self.d["outliner"])

    def anda(self, ns):
        for n in ns:
            if isinstance(n, dict):
                self.b[n["name"]] = n
                self.anda(n["children"])

    def _g(self, o, canal, f):
        a = self.an.setdefault(self.b[o]["uuid"], {"name": o, "type": "bone", "keyframes": []})
        for i in range(K + 1):
            t = T * (i / K) ** 1.25              # mais quadros no comeco, onde tudo e rapido
            x, y, z = (round(v, 3) for v in f(t))
            a["keyframes"].append({"channel": canal, "data_points": [{"x": x, "y": y, "z": z}], "uuid": str(uuid.uuid4()),
                                   "time": round(t, 4), "color": -1, "interpolation": "catmullrom"})

    def rot(self, o, f):                 # X+ ergue a frente (-Z); Z+ ergue o lado +X
        self._g(o, "rotation", lambda t: (-f(t)[0], -f(t)[1], f(t)[2]))

    def pos(self, o, f):
        self._g(o, "position", lambda t: (-f(t)[0], f(t)[1], f(t)[2]))

    def esc(self, o, f):
        self._g(o, "scale", f)

    def salva(self):
        self.d["name"] = self.nome + "_morte"
        self.d["animations"] = [a for a in self.d["animations"] if a["name"] != "morte"]
        for a in self.d["animations"]:
            a["selected"] = False
        self.d["animations"].append({"uuid": str(uuid.uuid4()), "name": "morte", "loop": "hold", "override": False, "length": T,
                                     "snapping": 24, "selected": True, "anim_time_update": "", "blend_weight": "",
                                     "start_delay": "", "loop_delay": "", "animators": self.an})
        json.dump(self.d, open(os.path.join(HERE, self.nome + "_morte.bbmodel"), "w", encoding="utf-8"))
        print(self.nome + "_morte", len(self.an), "ossos,", sum(len(a["keyframes"]) for a in self.an.values()), "quadros-chave")


def para(giro, frente, forca):
    """inclina um osso para CIMA do mundo, mesmo com o corpo ja virado `giro` graus. frente=1: osso aponta para -Z."""
    g = math.radians(giro)
    return frente * forca * cos(g), -frente * forca * sin(g)


def tubarao(m):
    vira = lambda t: 172 * sobe(t, 1.3, 4.6)
    m.rot("tubarao", lambda t: (14 * treme(t, .7, 8) - 26 * sobe(t, 1.8, 5.5), 10 * treme(t, .9, 7), vira(t) + 14 * treme(t, .8, 9)))
    m.rot("cabeca", lambda t: (16 * treme(t, .8, 7, 1), 13 * treme(t, .9, 10), 0))
    m.rot("mandibula", lambda t: (-20 * abs(treme(t, 1.0, 6)) - 17 * sobe(t, 1.6, 3.2), 0, 0))
    for k in range(1, 10):
        def f(t, k=k):
            x, y = para(vira(t), -1, 3.2 * sobe(t, 1.5 + k * .12, 4.2 + k * .15))   # a cauda fica para tras, subindo
            return x, y + (4 + 1.5 * k) * treme(t, 1.0, 10, -k * .6), 0
        m.rot(f"corpo{k}", f)
    m.rot("cauda", lambda t: (0, 24 * treme(t, 1.0, 10, -6) + 9 * sobe(t, 2, 5), 0))
    for s, l in ((1, "esq"), (-1, "dir")):
        m.rot(f"peitoral_{l}1", lambda t: (8 * treme(t, .8, 11), 0, s * (18 * treme(t, .9, 12) - 24 * sobe(t, 1.5, 4.5))))
        m.rot(f"peitoral_{l}2", lambda t: (0, 0, s * (10 * treme(t, .9, 12, -1) - 16 * sobe(t, 2, 5))))
        m.rot(f"pelvica_{l}1", lambda t: (0, 0, -s * 18 * sobe(t, 2, 5)))


def enguia(m):
    vira = lambda t: 165 * sobe(t, 1.8, 4.6)
    m.rot("enguia", lambda t: (12 * treme(t, .9, 7), 16 * treme(t, 1.1, 8), vira(t) + 30 * treme(t, 1.0, 9)))
    m.rot("cabeca", lambda t: (20 * treme(t, 1.0, 9, 1) - 8 * sobe(t, 2, 4), 18 * treme(t, 1.1, 11), 0))
    m.rot("mandibula", lambda t: (-22 * abs(treme(t, 1.2, 7)) - 20 * sobe(t, 1.8, 3.5), 0, 0))
    for k in range(1, 13):
        def f(t, k=k):
            x, y = para(vira(t), -1, (1 + .75 * k) * sobe(t, 1.8 + k * .1, 4.4 + k * .12))
            return x + 9 * treme(t, 1.2, 8, -k * .9), y + 21 * treme(t, 1.2, 11, -k * .85) + 4 * sin(k * 1.1) * sobe(t, 2, 5), 0
        m.rot(f"corpo{k}", f)


def pescador(m):
    vira = lambda t: 158 * sobe(t, 1.4, 5)
    m.rot("pescador", lambda t: (16 * treme(t, .8, 8) - 16 * sobe(t, 2, 5.5), 14 * treme(t, .9, 9), vira(t) + 12 * treme(t, .7, 10)))
    m.rot("mandibula", lambda t: (-26 * abs(treme(t, 1.1, 5)) - 24 * sobe(t, 1.5, 3), 0, 0))
    m.rot("cabeca", lambda t: (9 * treme(t, .9, 8, 1), 6 * treme(t, .9, 10), 0))
    for k in range(1, 4):
        m.rot(f"corpo{k}", lambda t: (para(vira(t), -1, 5 * sobe(t, 2, 5))[0], 12 * treme(t, 1.0, 11, -k * .6), 0))
    m.rot("cauda", lambda t: (0, 26 * treme(t, 1.0, 11, -2.4) + 14 * sobe(t, 2, 5), 0))
    for k in range(1, 6):                                            # a vara amolece
        def f(t, k=k):
            x, y = para(vira(t), 1, 9 * sobe(t, 1.6 + k * .15, 4.6 + k * .15))
            return x + 10 * treme(t, .9, 9, -k * .5), y, 0
        m.rot(f"vara{k}", f)
    pisca = lambda t: 1 if t < .5 else max(.02, (1 - sobe(t, 1, 3.8)) * (.45 + .55 * abs(sin(t * 7))))
    m.esc("isca", lambda t: (pisca(t),) * 3)                         # a luz falha e apaga
    for s, l in ((1, "esq"), (-1, "dir")):
        m.rot(f"peitoral_{l}", lambda t: (0, s * 20 * treme(t, .9, 14), -s * 34 * sobe(t, 1.6, 4)))


def lula(m):
    vira = lambda t: 118 * sobe(t, 1.6, 4.8)
    rng = random.Random(4)
    m.rot("lula", lambda t: (18 * treme(t, .9, 7) + 24 * sobe(t, 1.8, 5.5), 14 * treme(t, .9, 8), vira(t)))
    m.pos("lula", lambda t: (0, 0, 26 * sobe(t, 0, .5) * (1 - sobe(t, .5, 2.5))))
    murcha = lambda t: 1 + .1 * treme(t, .9, 9) - .22 * sobe(t, 1.2, 4)
    m.esc("manto", lambda t: (murcha(t), murcha(t), 1 + .05 * sobe(t, 1.2, 4)))
    m.rot("manto2", lambda t: (8 * treme(t, 1, 8), 10 * sobe(t, 2, 5), 0))
    m.rot("sifao1", lambda t: (22 * treme(t, .9, 9), 0, 0))
    for s, l in ((1, "esq"), (-1, "dir")):
        for k in (1, 2):
            m.rot(f"nadadeira_{l}{k}", lambda t: (0, 0, s * (24 * treme(t, .9, 12, -k) - 18 * sobe(t, 1.8, 4.5))))
    for grupo, n, forca in ([(f"braco{i}_", 10, 7.5) for i in range(1, 9)] + [("tentaculo_esq", 10, 6), ("tentaculo_dir", 10, 6)]):
        fase, jeito, atraso = rng.uniform(0, 6), rng.uniform(-3, 3), rng.uniform(0, .7)
        for j in range(1, n + 1):
            def f(t, j=j, fase=fase, jeito=jeito, atraso=atraso, forca=forca):
                x, y = para(vira(t), 1, forca * (.5 + j / n) * sobe(t, 1.5 + atraso + j * .08, 4.4 + atraso + j * .08))
                c = (3 + 1.6 * j) * treme(t, 1.1, 9, fase - j * .55)     # agarra o vazio e solta
                return x + c * cos(fase), y + c * sin(fase) + jeito * sobe(t, 2, 5.5), 0
            m.rot(f"{grupo}{j}", f)


def caranguejo(m):
    rng = random.Random(7)
    cai = lambda t: .16 * sobe(t, .2, .6) * (1 - .5 * sobe(t, .6, 1.1)) + .06 * treme(t, .9, 8) + 1.0 * sobe(t, 1.5, 2.5) ** 1.7 * (1 - .06 * treme(max(0, t - 2.5), .25, 14))
    tomba = lambda t: 11 * sobe(t, .7, 1.6) + 3 * treme(max(0, t - 2.4), .3, 16)
    m.pos("caranguejo", lambda t: (0, -41 * min(1.04, cai(t)), 0))
    m.rot("corpo", lambda t: (7 * treme(t, .8, 8) - 4 * sobe(t, 1.5, 2.6), 6 * treme(t, 1, 6), tomba(t) * (1 - .35 * sobe(t, 2.2, 2.9))))
    for l, s in (("esq", 1), ("dir", -1)):
        for i in range(1, 5):
            ab, fe, at = rng.uniform(17, 25), rng.uniform(-14, 14), rng.uniform(0, .35)
            m.rot(f"perna_{l}{i}_1", lambda t: (0, fe * sobe(t, 1.3 + at, 2.8 + at), 22.5 * min(1, cai(t)) + (ab - 22.5) * sobe(t, 2.6, 3.4) + 7 * treme(t, .9, 13, i)))
            m.rot(f"perna_{l}{i}_2", lambda t: (0, 0, 8 * treme(t, .9, 13, i + 1) + (3 * sin(t * 15 + i) * sobe(t, 2.8, 3) * (1 - sobe(t, 3.4, 4.8)))))
            m.rot(f"perna_{l}{i}_3", lambda t: (0, 0, -(16 + ab * .4) * sobe(t, 3.6 + at, 5.6)))      # as pontas se fecham
        m.rot(f"garra_{l}1", lambda t: (0, 9 * treme(t, .9, 8), 30 * sobe(t, .1, .7) * (1 - sobe(t, 1.2, 2.3)) + 25 * sobe(t, 1.5, 2.6)))
        m.rot(f"garra_{l}2", lambda t: (0, 0, 14 * sobe(t, .1, .7) * (1 - sobe(t, 1.2, 2.3)) - 20 * sobe(t, 1.5, 2.6)))
        m.rot(f"garra_{l}3", lambda t: (0, 0, 10 * sobe(t, 1.5, 2.6)))
        m.rot(f"garra_{l}_dedo1", lambda t: (0, 0, 16 * abs(treme(t, 1.1, 9)) + 13 * sobe(t, 2.8, 4.6)))


TODOS = {"tubarao_v3": tubarao, "lula_v2": lula, "pescador": pescador, "enguia": enguia, "caranguejo": caranguejo}
if __name__ == "__main__":
    for nome in sys.argv[1:] or TODOS:
        m = M(nome)
        TODOS[nome](m)
        m.salva()