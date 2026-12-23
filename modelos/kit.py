"""Kit de criaturas: tubos/tentaculos com ossos, esferas, espinhos, cabeca com boca, dentes e animacao."""
import math
from base_modelo import Modelo, fbm, lerp, mix, noise
from formas import _cruz, _dot, _sub, _uni, asa, casca, curva

pi, sin, cos = math.pi, math.sin, math.cos
INV = -1            # Blockbench 5 inverte X/Y das animacoes de arquivos de formato < 5.0


def W(p):
    return 2 * pi * p


class Bicho(Modelo):
    def __init__(self, nome, seed):
        super().__init__(nome, tw=1024, res=3, seed=seed)
        self.ossos = {}

    def raiz(self, n):
        self.ossos[n["name"]] = n
        for c in n["children"]:
            if isinstance(c, dict):
                self.raiz(c)
        return n

    def rot(self, an, T, o, f, k=8, aberto=False):
        """graus no sentido real do modelo: X+ ergue a frente (-Z); Z+ ergue o lado +X."""
        self.key(an, T, self.ossos[o], "rotation", lambda p: (INV * f(p)[0], INV * f(p)[1], f(p)[2]), k, aberto)

    def pos(self, an, T, o, f, k=8, aberto=False):
        self.key(an, T, self.ossos[o], "position", lambda p: (INV * f(p)[0], f(p)[1], f(p)[2]), k, aberto)

    def esc(self, an, T, o, f, k=8, aberto=False):
        self.key(an, T, self.ossos[o], "scale", f, k, aberto)

    def uma_vez(self, an, modo="once"):
        self.anims[an]["loop"] = modo


def _mais(p, v, k):
    return (p[0] + v[0] * k, p[1] + v[1] * k, p[2] + v[2] * k)


def cadeia(m, nome, pts, raios, cor, cada=2, n=6, ref=(0, 1, 0), extras=None, sobra=1.5):
    """tubo ao longo de pts, dividido em ossos encadeados (nome1, nome2...) a cada `cada` trechos.
    raios: numero ou (no sentido de ref, lateral). cor(s, ang, x, y, z, face): s = distancia da raiz,
    ang = 0 no lado de ref. extras: {indice_do_osso: [filhos]}."""
    raios = [r if isinstance(r, tuple) else (r, r) for r in raios]
    T = []
    for i in range(len(pts)):
        T.append(_uni(_sub(pts[min(i + 1, len(pts) - 1)], pts[max(0, i - 1)])))
    F, nn = [], ref
    for t in T:
        nn = _uni(_mais(nn, t, -_dot(nn, t)))
        F.append((nn, _cruz(t, nn)))
    comp = [0]
    for a, b in zip(pts, pts[1:]):
        comp.append(comp[-1] + math.dist(a, b))

    def sec(i, volta=0, e=1.0):
        c = _mais(pts[i], T[i], -volta)
        a, b = F[i]
        r0, r1 = raios[i]
        return [_mais(_mais(c, a, r0 * e * cos(2 * pi * (k + .5) / n)), b, r1 * e * sin(2 * pi * (k + .5) / n)) for k in range(n)]
    trechos = []
    for i in range(len(pts) - 1):
        L, (a, b), A, t = comp[i + 1] - comp[i], F[i], pts[i], _uni(_sub(pts[i + 1], pts[i]))

        def sh(x, y, z, f, i=i, a=a, b=b, A=A, t=t):
            d = _sub((x, y, z), A)
            return cor(comp[i] + _dot(d, t), math.atan2(_dot(d, b), _dot(d, a)), x, y, z, f)
        inicio = sec(i, sobra, .97) if i % cada == 0 and i else sec(i)
        trechos.append(casca(m, nome, [inicio, sec(i + 1)], sh))
    grupos = math.ceil(len(trechos) / cada)
    filho = []
    for g in range(grupos - 1, -1, -1):
        kids = [c for tr in trechos[g * cada:(g + 1) * cada] for c in tr] + (extras or {}).get(g, [])
        filho = [m.bone(f"{nome}{g+1}", pts[g * cada], kids + filho)]
    return filho[0]


def esfera(m, nome, c, r, cor, n=8, k=6, eixo="y"):
    rx, ry, rz = r if isinstance(r, tuple) else (r, r, r)
    secs = []
    for j in range(k + 1):
        th = lerp(.03, pi - .03, j / k)
        a, h = sin(th), cos(th)
        if eixo == "x":
            secs.append([(c[0] + rx * h, c[1] + ry * a * cos(2 * pi * i / n), c[2] + rz * a * sin(2 * pi * i / n)) for i in range(n)])
        else:
            secs.append([(c[0] + rx * a * cos(2 * pi * i / n), c[1] + ry * h, c[2] + rz * a * sin(2 * pi * i / n)) for i in range(n)])
    return casca(m, nome, secs, cor)


def espinho(m, nome, base, dirv, r, h, cor, n=4):
    d = _uni(dirv)
    a = _uni(_cruz(d, (0, 0, 1) if abs(d[2]) < .9 else (1, 0, 0)))
    b = _cruz(d, a)
    circ = [_mais(_mais(base, a, r * cos(2 * pi * i / n)), b, r * sin(2 * pi * i / n)) for i in range(n)]
    pt = _mais(base, d, h)
    return casca(m, nome, [circ, [tuple(lerp(pt[j], q[j], .06) for j in range(3)) for q in circ]], cor)


def olho(m, nome, c, r, iris, borda, pupila=.45, fenda=False, n=8):
    """globo ocular voltado para o lado de fora (+-X)."""
    def cor(x, y, z, f):
        dy, dz = y - c[1], z - c[2]
        d = math.hypot(dy, dz) / r
        if math.hypot(dy - .3 * r, dz + .3 * r) < .2 * r:
            return (250, 255, 252)
        if (abs(dz) < pupila * .4 * r * max(0, 1 - (dy / r) ** 2) if fenda else d < pupila):
            return (4, 5, 8)
        q = noise(math.atan2(dy, dz) * 5 + 20, d * 2, 1)
        return mix(mix(iris, borda, (d - pupila) / (1.02 - pupila)), (10, 10, 12), max(0, q - .55) * 1.2 + max(0, d - .88) * 5)
    return esfera(m, nome, c, r, cor, n, 5, "x")


class Cabeca:
    """cabeca com boca que abre. zs vai da nuca (maior z) ao focinho; topo/larg = curvas em z;
    labio(z) = altura do labio de cima; jaw = [(z, meia largura, altura da borda, profundidade)]."""

    def __init__(self, m, zs, topo, larg, labio, jaw, frac, pele, boca, n=12, abobada=5):
        self.m, self.topo, self.larg, self.labio, self.jaw, self.frac = m, topo, larg, labio, jaw, frac
        escuro = lambda x, y, z, f: (24, 6, 11) if f == "dentro" else pele(x, y, z)

        def cima(z):
            cy, a, b, fi = self.largo(z)
            return [(a * cos(lerp(fi, pi - fi, i / n)), cy + b * sin(lerp(fi, pi - fi, i / n)), z) for i in range(n + 1)]

        def ceu(z):
            cy, a, b, fi = self.largo(z)
            h = abobada * min(1, max(0, (z - zs[-1]) / 12))
            return [(max(.2, a * cos(fi) - .8) * lerp(1, -1, i / 6), labio(z) + h * (1 - lerp(1, -1, i / 6) ** 2), z) for i in range(7)]
        self.cranio = casca(m, "cranio", [cima(z) for z in zs], escuro, fechado=False)
        zf = zs[-1]
        self.cranio += casca(m, "focinho", [cima(zf), [(x * .8, labio(zf), zf - .6) for x, _, _ in cima(zf)]], escuro, fechado=False)
        self.cranio += casca(m, "ceu_da_boca", [ceu(z) for z in zs], boca, fechado=False, vira=True)
        self.mand = casca(m, "mandibula", [[(w * cos(pi * i / 10), y - d * sin(pi * i / 10) ** .9, z) for i in range(11)]
                                           for z, w, y, d in jaw], escuro, fechado=False)
        self.mand += casca(m, "assoalho", [[(max(.2, w - .8) * lerp(1, -1, i / 4), y - min(5, d * .5) * (1 - lerp(1, -1, i / 4) ** 2), z)
                                            for i in range(5)] for z, w, y, d in jaw], boca, fechado=False, vira=True)

    def largo(self, z):
        yl, t = self.labio(z), curva(self.topo, z)
        cy = yl + (t - yl) * self.frac
        return cy, curva(self.larg, z), t - cy, math.asin((yl - cy) / (t - cy))

    def lado(self, y, z):
        cy, a, b, _ = self.largo(z)
        return a * math.sqrt(max(0, 1 - ((y - cy) / b) ** 2))

    def linha_cima(self, zs, dentro=1):
        p = [(self.largo(z)[1] * cos(self.largo(z)[3]) - dentro, self.labio(z), z) for z in zs]
        return p + [(-x, y, z) for x, y, z in reversed(p)]

    def linha_baixo(self, dentro=1):
        p = [(max(.3, w - dentro), y, z + (dentro if i == len(self.jaw) - 2 else 0)) for i, (z, w, y, d) in enumerate(self.jaw[1:])]
        return p + [(-x, y, z) for x, y, z in reversed(p)]


def agulhas(m, linha, n, sg, tam, lista, raiz=(150, 104, 92), ponta=(228, 226, 206), grossura=.9, nome="d"):
    """dentes finos e curvos ao longo de uma linha 3D (sg=-1 pendurados, +1 para cima)."""
    rng, comp = m.rng, [0]
    for p, q in zip(linha, linha[1:]):
        comp.append(comp[-1] + math.dist(p, q))
    for i in range(n):
        s = comp[-1] * (i + .5 + rng.uniform(-.2, .2)) / n
        k = max(j for j in range(len(linha) - 1) if comp[j] <= s)
        t = (s - comp[k]) / (comp[k + 1] - comp[k])
        p, q = linha[k], linha[k + 1]
        x, y, z = (lerp(p[j], q[j], t) for j in range(3))
        h = max(2, round(rng.uniform(*tam) * (1.4 if i % 4 == 1 else 1)))
        rot = (rng.uniform(-8, 8), round(math.degrees(math.atan2(-(q[2] - p[2]), q[0] - p[0])), 1), rng.uniform(-8, 8))
        y0 = y - 1 * sg
        for ex, w, d in (("x", 2, 1), ("z", 1, 3)):
            def f(px, py, pz, face, ex=ex, x=x, z=z, y0=y0, h=h):
                if face not in (("north", "south") if ex == "x" else ("east", "west")):
                    return None
                t = (py - y0) * sg / h
                u = (px - x) if ex == "x" else (pz - z) - .8 * t * t
                if not 0 <= t <= 1 or abs(u) > grossura * (1 - t) ** .75 + .12:
                    return None
                return mix(raiz, ponta, t * 2.4)
            lista.append(m.cube("dente", x - w / 2, y0 if sg > 0 else y0 - h, z - d / 2, w, h, d, f,
                                rot=rot, origin=(x, y, z), share=f"{nome}{sg}{ex}"))
