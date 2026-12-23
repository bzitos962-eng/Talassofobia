"""Leviatan v8 (pedido de 2026-12-22: "muito simples, muito normalzinho... algo mais detalhado, mais bonito"):
escamas, placas de osso, chifres, gola de membranas, velas com espinhos e luzes que brilham (leviatan_v8_brilho.png).
Mesmo esqueleto e mesmas medidas da v7, entao o nado (Nado.java), o salto e o ataque continuam valendo."""
import gzip, math, os, struct
import numpy as np
from PIL import Image
from malha import HERE, Malha, curva, fbm, mix, noise, relevo, tubo

CY, LIP, N = 48, 47, 14
LEN = 422
rng = np.random.default_rng(23)
OSSOS = ["leviatan", "cabeca", "mandibula"] + [f"corpo{i+1}" for i in range(N)] + ["cauda"] + [f"nadadeira_{p}_{l}{i+1}" for p in ("frente", "tras") for l in ("esq", "dir") for i in range(4)]
suave = lambda t: np.clip(t, 0, 1) ** 2 * (3 - 2 * np.clip(t, 0, 1))
gauss = lambda v, c, s: np.exp(-((v - c) / s) ** 2)
c01 = lambda v: np.clip(v, 0, 1)
BACK, FLANK, BELLY = (10, 17, 30), (30, 66, 82), (176, 166, 146)
FLESH, DARK = (132, 40, 46), (34, 6, 12)
GLOW, ROXO, AMBAR = (90, 240, 230), (120, 110, 255), (255, 150, 30)
OSSO = (168, 156, 128)


class Bicho(Malha):
    """os pintores podem devolver (cor, luz); a luz vai para outra imagem, desenhada por cima brilhando"""
    def __init__(self, nome, ossos):
        super().__init__(nome, ossos, 3072, 4096)
        self.luz = np.zeros((4096, 3072, 3), np.float32)
        self.x0 = 0

    def lugar(self, w, h):                                    # o corpo ocupa a coluna da esquerda; o resto fica ao lado
        x, y, a = self.livre
        if x + w > self.W:
            x, y, a = self.x0, y + a, 0
        assert y + h <= self.H, f"textura cheia: {y + h}"
        self.livre = [x + w, y, max(a, h)]
        return x, y

    def grade(self, P, pintor=None, *a, **k):
        antes, luz = set(self.feitas), []

        def p(*q):
            r = pintor(*q)
            if isinstance(r, tuple):
                luz.append(r[1])
                r = r[0]
            return r
        super().grade(P, p, *a, **k)
        for c in set(self.feitas) - antes:
            x, y, w, h = self.feitas[c]
            if luz:
                self.luz[y:y + h, x:x + w] = luz[0]

    def salvar(self):
        self.livre = [0, 4096, 0]
        r = super().salvar()
        L = np.clip(self.luz, 0, 255)
        S = np.pad((L.max(2) > 14).astype(np.int64).cumsum(0).cumsum(1), ((1, 0), (1, 0)))
        V, Q = np.concatenate(self.V), np.concatenate(self.Q)
        u, v = np.clip(V[Q][..., 6] * 3072, 0, 3071).astype(int), np.clip(V[Q][..., 7] * 4096, 0, 4095).astype(int)
        a, b, c, d = u.min(1), u.max(1) + 1, v.min(1), v.max(1) + 1
        acesas = np.flatnonzero(S[d, b] - S[c, b] - S[d, a] + S[c, a])
        with open(os.path.join(HERE, self.nome + ".brilho"), "wb") as f:
            f.write(gzip.compress(struct.pack(">i", len(acesas)) + acesas.astype(">i4").tobytes(), 9))
        Image.fromarray(L.astype(np.uint8)).resize((1536, 2048), Image.BOX).quantize(128, Image.Quantize.MEDIANCUT, dither=Image.Dither.NONE).save(os.path.join(HERE, self.nome + "_brilho.png"), optimize=True)
        print("faces com luz:", len(acesas))
        return r


m = Bicho("leviatan_v8", OSSOS)
O = m.osso


def acaso(i, j, s=0):
    n = np.sin(i * 127.1 + j * 311.7 + s * 74.7) * 43758.5453
    return (n - np.floor(n)).astype(np.float32)


def escamas(s, z):
    """escamas de peixe, as da frente por cima das de tras: distancia ao centro (0 a 1) e um numero para cada escama."""
    d, qual, feito = np.ones_like(s), np.zeros_like(s), np.zeros(s.shape, bool)
    k0 = np.floor(z)
    for dk in (-1, 0, 1):
        k = k0 + dk
        desl = (k % 2) * .5
        i = np.round(s / 1.5 - desl)
        ds, dz = s - (i + desl) * 1.5, z - k
        e = np.sqrt((ds / 1.02) ** 2 + (dz / 1.32) ** 2)
        ok = ~feito & (e < 1) & (dz > -.35)
        d, qual, feito = np.where(ok, e, d), np.where(ok, acaso(i, k), qual), feito | ok
    return d, qual


def celulas(a, b):
    """placas irregulares: distancia ate a divisa e um numero para cada placa."""
    i, j = np.floor(a), np.floor(b)
    f1, f2, q = np.full_like(a, 9), np.full_like(a, 9), np.zeros_like(a)
    for di in (-1, 0, 1):
        for dj in (-1, 0, 1):
            x, y = i + di, j + dj
            d = np.hypot(x + .15 + .7 * acaso(x, y, 1) - a, y + .15 + .7 * acaso(x, y, 2) - b)
            perto = d < f1
            f2 = np.where(perto, f1, np.minimum(f2, d))
            q = np.where(perto, acaso(x, y, 3), q)
            f1 = np.minimum(f1, d)
    return f2 - f1, q


def base_cor(x, y, z, r):
    """r = altura no corpo, de -1 (barriga) a 1 (costas)"""
    n = fbm(x * .06, y * .06, z * .045)
    r = r + (n - .5) * .7
    c = np.where((r > .1)[..., None], mix(FLANK, BACK, (r - .1) / .55), mix(FLANK, BELLY, (.0 - r) / .42))
    tom = noise(x * .03 + 2, y * .03, z * .02)
    c = mix(c, (24, 84, 92), (tom - .5) * 1.1 * c01(1.2 - np.abs(r)))
    return mix(c, (44, 38, 78), (.45 - tom) * 1.2 * c01(r + .5))


def pele(x, y, z, b, cy=CY, s=None):
    """couro da cabeca: placas de osso irregulares com rachaduras fundas"""
    dy = y - cy
    c = base_cor(x, y, z, dy / np.maximum(b, 1))
    s = y if s is None else s
    tr = (fbm(x * .3, y * .3, z * .3) - .5) * 1.6
    g, q = celulas(s / 5.5 + tr * .5, z / 6.5 + tr * .5)
    g2, q2 = celulas(s / 1.5 + 40 + tr, z / 1.7 + tr)
    c = c * (.72 + .55 * q)[..., None] * (.86 + .28 * q2)[..., None]
    c = mix(c, OSSO, c01(noise(x * .1 + 8, y * .1, z * .1) - .5) * 1.1 * c01(g * 3) * c01(dy / 8 + .6))
    c = mix(c, (3, 5, 9), c01(1 - g / .12) * .85)
    c = mix(c, (4, 7, 11), c01(1 - g2 / .14) * .45)
    h = c01(g / .3) * 6 + c01(g2 / .4) * 2.2 + fbm(x * 1.2, y * 1.2, z * 1.2) * 2.5
    return c, h


# ------------------------------------------------------------ corpo: metade pintada, a outra e o espelho
PW = [(0, 20), (.06, 23.5), (.16, 28), (.3, 27.5), (.5, 20.5), (.7, 12.5), (.88, 6.6), (1, 3.6)]
PH = [(0, 18.5), (.06, 21), (.16, 24.5), (.3, 24), (.5, 19.5), (.7, 13.5), (.88, 8.4), (1, 5.6)]
fino = lambda z: np.clip(curva(PW, np.clip(z / LEN, 0, 1)) / 26, .3, 1)
_z = np.linspace(-12, LEN + 2, 900)
_q = np.concatenate([[0], np.cumsum(np.diff(_z) / fino(_z[1:]))])
passo = lambda z: np.interp(z, _z, _q)                        # as pecas diminuem junto com o corpo
FILAS = ((.42, 11, 2.7, .15), (.86, 9, 1.9, .13), (1.24, 8, 1.1, .1))   # placas das costas: angulo, tamanho, altura, largura


def placas(g, z):
    """altura das placas de osso das costas (de 0 a 1 em cada fila)"""
    r = []
    for an, tam, alto, larg in FILAS:
        f = passo(z) / tam % 1
        forma = np.clip(1 - np.abs(g - an) / (larg * (1.35 - .8 * f)), 0, 1)
        r.append((alto * suave(forma) * (.35 + .65 * f) * c01((1 - f) * 9), forma, f))
    return r


zs = np.linspace(-9, LEN, 288)
g = np.linspace(0, np.pi, 31)
ZZ, G = np.meshgrid(zs, g, indexing="ij")
Tz = c01(ZZ / LEN)
a, b = curva(PW, Tz), curva(PH, Tz)
sx, sy = np.sin(G), np.cos(G)
r = 1 + .05 * (fbm(sx * 2 + 7, sy * 2, ZZ * .045) - .5) * 2
r += .028 * np.sin(ZZ * .36 + sx * 2) * gauss(sy, .0, .45) * (1 - Tz)                          # costelas
r -= .05 * gauss(sy, .33, .1) * (1 - Tz) - .035 * gauss(sy, .1, .12) * (1 - Tz)                  # sulco e musculo do lado
ex = sum(p[0] for p in placas(G, ZZ)) * np.clip(1.1 - Tz, .3, 1) * c01((ZZ + 9) / 14)
ex = ex + gauss(G, 0, .13) * 1.6 * np.clip(1.15 - Tz, .2, 1)
ex = ex + np.where(sy < -.35, np.cos(G * 24) * .5 * c01((150 - ZZ) / 50) * c01((-sy - .35) * 3), 0)
ex = ex + gauss(G, np.pi, .55) * .9 * (passo(ZZ) / 8 % 1) * c01((ZZ - 120) / 40) * (1 - Tz * .6)  # placas da barriga
gx, gy = np.abs(sx) ** .94 * a, np.sign(sy) * np.abs(sy) ** .94 * b
esc = r + ex / np.hypot(gx, gy)
P = np.stack([gx * esc, CY + gy * esc, ZZ], -1)
P[:, (0, -1), 0] = 0
k = np.clip(ZZ / 30, 0, N - .001)
i0 = np.floor(k)
f = k - i0
o0 = np.where(f < .5, np.maximum(i0 - 1, -1), i0)
w = np.where(f < .5, .5 + f, f - .5)
paraosso = lambda i: np.where(i < 0, O("cabeca") * 1.0, np.where(i >= N, O("cauda") * 1.0, O("corpo1") + i))
w = np.where((i0 == 0) & (f < .5), c01((ZZ + 9) / 24), w)


def c_corpo(x, y, z, u, v):
    an = u * np.pi
    t = c01(z / LEN)
    dy = y - CY
    fi = fino(z)
    pz = passo(z)
    c = base_cor(x, y, z, np.cos(an))
    # manchas claras de tubarao-baleia e faixas quebradas
    fx = noise(z * .055 + np.sin(an * 2) * .8, an * .7, 3) + (noise(x * .2, y * .2, z * .2) - .5) * .35
    c = mix(c, (86, 136, 140), c01((fx - .6) * 5) * .5 * c01(1 - np.abs(an - 1.3) / .75))
    g, q = celulas(an * 26 / 7 + 9, pz / 7)
    f1 = noise(an * 5, z * .12, 7)
    c = mix(c, (150, 190, 184), c01((f1 - .55) * 4) * c01((g - .55) * 5) * .65 * c01(1.5 - np.abs(an - 1.1)))
    # escamas
    d, qual = escamas(an * 26 / 3.1, pz / 3.1)
    forca = c01((2.05 - an) * 3)                                 # a barriga e lisa
    c = c * (1 + ((.62 + .6 * qual) * (1.12 - .5 * d ** 3) - 1) * forca)[..., None]
    c = mix(c, (96, 176, 182), c01((qual - .8) * 5) * (1 - d) * forca * .5)  # escamas que brilham
    c = mix(c, (3, 6, 11), c01((d - .84) / .14) * forca * .8)
    h = (1 - d ** 3) * 5 * forca + fbm(x * 1.5, y * 1.5, z * 1.5) * 1.6
    # placas de osso
    for alto, forma, ff in placas(an, z):
        k = c01((forma - .12) * 6) * c01((z + 6) / 12)
        cor = mix((40, 46, 52), OSSO, c01(ff * .9 + noise(x * .5, y * .5, z * .5) * .5 - .25))
        cor = cor * (.8 + .4 * noise(x * 2.2, y * .8, z * .7))[..., None]
        cor = mix(cor, (6, 9, 13), c01((.1 - ff) * 12) * .9)
        c = mix(c, cor, k * .92)
        c = mix(c, (3, 5, 8), c01(1 - np.abs(forma - .14) / .1) * .7)
        h = h * (1 - k) + k * (ff * 9 + forma * 7)
    # garganta sanfonada e placas da barriga
    sulco = np.cos(an * 24)
    kk = c01((-np.cos(an) - .35) * 3)
    ga = kk * c01((150 - z) / 45)
    c = mix(c, (70, 22, 34), c01(-sulco) * ga * .85)
    c = mix(c, (206, 192, 166), c01(sulco) * ga * .4)
    pb = pz / 8 % 1
    ba = c01((an - 2.3) * 5) * c01((z - 120) / 40)
    c = mix(c, (212, 198, 168), ba * pb * .45)
    c = mix(c, (52, 30, 34), ba * c01((.12 - pb) * 14) * .85)
    h = h + sulco * 3 * ga + pb * 5 * ba
    # cicatrizes: riscos paralelos de luta
    ci = np.zeros_like(z)
    for z0, a0, inc, comp in ((60, .9, .012, 26), (128, 1.5, -.014, 34), (196, 1.0, .02, 24), (262, 1.35, -.02, 22), (330, 1.1, .025, 18)):
        for j in range(4):
            q = c01((z - z0 - j * 1.5) / comp)
            dd = np.abs(an - a0 - j * .085 - (z - z0) * inc - .02 * np.sin(z * .4 + j)) * 26 * fi
            ci = np.maximum(ci, c01(1 - dd / (.75 * np.sin(np.pi * np.clip(q, .02, .98)) + .02)) * (q > 0) * (q < 1))
    c = mix(c, (196, 150, 140), ci * .8)
    h = h - ci * 5
    # cracas em grupos
    cr = noise(x * .07 + 3, y * .07, z * .05)
    g3, q3 = celulas(an * 26 / 1.3, z / 1.3)
    k = c01((cr - .66) * 14) * (q3 > .35) * c01((an - .5) * 4)
    c = mix(c, mix((190, 184, 162), (60, 54, 50), c01((g3 - .55) * 4)), k * c01(g3 * 6))
    h = h + k * c01(g3 * 4) * (1 - c01((g3 - .6) * 5)) * 5
    # guelras
    gu = (z + dy * .32 + dy * dy * .02) % 6.2
    de = (z > 3) & (z < 34) & (dy > -13) & (dy < 9)
    c = np.where((de & (gu < 1.9))[..., None], mix((120, 22, 26), (14, 2, 6), gu / 1.9), c)
    c = mix(c, (158, 172, 164), np.where(de & (gu >= 1.9) & (gu < 2.8), .7, 0))
    h = h - np.where(de & (gu < 1.9), 6, 0)
    # luzes: linha do lado com nos, ramos que sobem e descem, pontos na barriga
    eixo = 1.42 + .05 * np.sin(z * .045)
    e = (an - eixo) * 26 * fi
    some = c01((z - 34) / 10) * c01((LEN - 2 - z) / 25)
    luz = np.zeros(z.shape + (3,), np.float32)
    lin = c01(1 - np.abs(e) / (.55 * fi)) * .75
    n14 = pz % 14 - 7
    no = c01(1.5 - np.hypot(n14 * fi * .75, e) / (1.7 * fi)) * c01(np.hypot(n14 * fi * .75, e) / (.7 * fi) - .4) + c01(1.2 - np.hypot(n14 * fi, e) / (.6 * fi))
    curvo = n14 - np.sign(e) * 0 - (np.abs(e) / fi) * .55 + np.sin(e * .7) * .4
    ramo = c01(1 - np.abs(curvo) / .42) * (np.abs(e) < 8.5 * fi) * c01(1.1 - np.abs(e) / (8.5 * fi))
    pon = c01(1.3 - np.hypot(curvo * fi, np.abs(e) - 9.3 * fi) / (.75 * fi))
    luz += np.float32(GLOW) * (c01(lin + no + ramo * .8 + pon) * some)[..., None]
    p2 = c01(1.25 - np.hypot((pz % 5 - 2.5) * fi, (an - 2.08) * 26 * fi) / (.6 * fi))
    p3 = c01((q - .72) * 9) * c01(1.2 - (1 - c01(g * 1.35)) * 5) * c01(1 - np.abs(an - .95) / .5) * .8   # estrelas espalhadas nas costas
    luz += np.float32(ROXO) * (c01(p2 + p3) * some)[..., None]
    f = luz.max(-1) / 255
    halo = c01(1 - np.abs(e) / (4.5 * fi)) * some
    c = mix(c, (18, 78, 88), halo * .55)
    c = mix(c, luz * .8 + 30, f)
    return relevo(c, h, .16), luz


for s in (1, -1):
    m.grade(P * (s, 1, 1), c_corpo, (1024, 4096), (paraosso(o0), paraosso(np.where((i0 == 0) & (f < .5), 0, o0 + 1)), w), chave="corpo", vira=s < 0)
    n = m.V[-1][:, 3:6].reshape(P.shape)                      # sem emenda na luz das costas e da barriga
    n[:, (0, -1), 0] = 0
    n /= np.maximum(np.linalg.norm(n, axis=2, keepdims=True), 1e-6)
    m.V[-1][:, 3:6] = n.reshape(-1, 3)
    m.x0 = 1024
    m.livre = [1024, 0, 0]


def c_chifre(x, y, z, u, v):
    an = c01(.5 + .5 * np.sin(v * 70 + noise(u * 6, v * 8, 1) * 2)) * (1 - v)
    c = mix(mix((30, 32, 36), (120, 106, 82), v * 1.3), (226, 214, 184), (v - .6) * 2.4)
    c = c * (.75 + .5 * noise(u * 16, v * 5, 3))[..., None]
    return relevo(mix(c, (12, 12, 14), an * .55), an * -5 + noise(u * 22, v * 6, 5) * 3, .2)


def chifre(p, dirs, comp, grosso, osso, n=9, lados=7, pesos=None):
    """p = base; dirs = direcao no comeco e no fim (curva para la)"""
    k = np.linspace(0, 1, n)[:, None]
    d = np.float32(dirs[0]) * (1 - k) + np.float32(dirs[1]) * k
    d /= np.linalg.norm(d, axis=1, keepdims=True)
    lin = np.float32(p) + np.concatenate([[[0, 0, 0]], np.cumsum((d[1:] + d[:-1]) / 2 * comp / (n - 1), 0)])
    P = tubo(lin, grosso * (1 - k[:, 0] ** 1.3) + .06, lados, (.3, 1, .2))
    o = np.full(P.shape[:2], O(osso) * 1.0)
    m.grade(P, c_chifre, (128, 256), pesos(P) if pesos else (o, o, 0 * o), chave="chifre")


# ------------------------------------------------------------ cabeca
HL = 88
HW = [(0, 20.5), (.18, 23.5), (.4, 20.5), (.62, 15.5), (.82, 12), (.94, 10), (1, 8)]
HT = [(0, 19), (.2, 19.5), (.42, 14.5), (.65, 10), (.85, 8), (1, 6)]
JD = [(0, 18.5), (.25, 15), (.5, 11), (.75, 8.2), (.93, 6.4), (1, 5)]
ponta = lambda t: np.sqrt(np.clip(1 - (np.clip((t - .86) / .14, 0, 1)) ** 2, 0, 1)) * .97 + .03
EZ, EA = -33, 1.02                                           # olho: z e angulo a partir do topo


def frente(t):
    return -t * HL


def labio(z):                                                # labio ondulado, como de peixe-dragao
    return LIP + 1.4 * np.sin(z * .12 + .6) * np.clip(-z / 20, 0, 1)


def casca_cima(ts, gs):
    T, G = np.meshgrid(ts, gs, indexing="ij")
    z, p = frente(T), ponta(T)
    A, B = curva(HW, T) * p, curva(HT, T) * p
    ag = np.abs(G)
    e = .05 * (fbm(np.sin(G) * 2 + 3, np.cos(G) * 2, z * .06) - .5) * 2 * A
    e += 3.4 * gauss(z, EZ + 1, 10) * gauss(ag, EA - .42, .2) * (1 - .25 * np.sin(z * .9))   # sobrancelha ossuda
    e -= 2.6 * gauss(z, EZ, 6.5) * gauss(ag, EA, .2)                                        # orbita
    e += 1.8 * gauss(z, EZ, 9) * gauss(ag, EA + .34, .13)                                   # olheira
    e += 2.4 * gauss(z, -12, 13) * gauss(ag, 1.25, .3)                                      # musculo do queixo
    e += 1.3 * gauss(ag, .38, .1) * np.clip((-z - 26) / 12, 0, 1) * p                       # cristas do focinho
    e += (1 + .9 * np.sin(z * .8)) * gauss(ag, 0, .09) * np.clip((z + 74) / 20, 0, 1)
    e -= 1.6 * gauss(z, -76, 1.8) * gauss(ag, .62, .13)                                     # narina
    pl, _ = celulas(np.sin(G) * 3.2 + 5, z / 8)                                             # placas do cranio
    e += 1.1 * c01(pl * 2.5) * c01((B - 2) / 6) * gauss(ag, .2, .8)
    x, y = np.sin(G) * (A + e), labio(z) + np.cos(np.minimum(ag, np.pi / 2)) * (B + e)
    return np.stack([x, y, z], -1), T, G


def c_cabeca(x, y, z, u, v):
    c, h = pele(x, y + 4, z, 16.0, s=(u - .5) * np.pi * 20)
    ex = np.hypot(y - (LIP + 9.5), (z - EZ) * .85)
    lat = np.abs(x) > 8
    c = mix(c, (9, 8, 10), np.where(lat, np.clip(1 - ex / 10, 0, 1) * .9, 0))
    an = np.where(lat & (ex > 4.5) & (ex < 12), np.clip(np.sin(ex * 3.2 + noise(z * .3, y * .3, 1) * 3), 0, 1), 0)
    c = mix(c, (4, 6, 8), an * .6)
    h = h - an * 1.5
    c = mix(c, (5, 4, 6), np.clip(1.4 - np.hypot(z + 76, (np.abs(x) - 5.8) * .9) / 1.6, 0, 1))
    gy = y - labio(z)
    c = mix(c, (110, 48, 48), .9 - gy * .35)                                                # gengiva
    poro = np.hypot((z % 5) - 2.5, gy - 4.6)                                                # poros de sentir a presa
    c = mix(c, (4, 5, 7), np.where(z > -80, np.clip(1.6 - poro, 0, 1), 0) * .8)
    luz = np.float32(GLOW) * (np.where((z > -80) & (z < 0), c01(1.05 - poro / .8), 0) * .9)[..., None]
    ri = np.hypot((ex - 10.5) * 1.0, 0)                                                    # risco de luz em volta do olho
    arco = c01(1 - ri / .45) * lat * c01(np.sin(np.arctan2(y - LIP - 9.5, z - EZ) * 9) * 3 + .8)
    cri = np.abs(x) + 0 * z                                                                 # duas fileiras no focinho
    pt = c01(1.15 - np.hypot(z % 4.5 - 2.25, cri - 4.6 - (z + 88) * .05) / .6) * (y > LIP + 5) * (z < -42) * (z > -82)
    luz = luz + np.float32(GLOW) * c01(arco + pt)[..., None]
    return relevo(c + luz * .5, h, .16), luz


gs = np.linspace(-np.pi / 2, np.pi / 2, 57)
P, T, _ = casca_cima(np.concatenate([[-.06], np.linspace(0, .84, 48), .84 + .16 * np.sin(np.linspace(.08, np.pi / 2, 14))]), gs)
cab = np.full(T.shape, O("cabeca"))
m.grade(P, c_cabeca, (1024, 1024), (cab, cab, 0 * T))


def casca_baixo(ts, gs):
    T, G = np.meshgrid(ts, gs, indexing="ij")
    z, p = frente(T), ponta(T)
    A, B = curva(HW, T) * p * .95, curva(JD, T) * p
    e = .04 * (fbm(np.sin(G) * 2 + 9, np.cos(G) * 2, z * .06) - .5) * 2 * A + .3 * np.cos(G * 26) * np.clip((z + 70) / 30, 0, 1)
    e += 1.2 * gauss(np.abs(G), 0, .1) * np.clip(-z / 30, 0, 1)
    return np.stack([np.sin(G) * (A + e), labio(z) - .6 - np.cos(G) * (B + e), z], -1), T, G


def c_mandibula(x, y, z, u, v):
    c, h = pele(x, y - 2, z, 15.0, LIP + 4, s=(u - .5) * np.pi * 19)
    gy = labio(z) - y
    s = np.cos((u - .5) * np.pi * 26)
    k = np.clip((gy - 4) / 4, 0, 1)
    c = mix(c, (40, 32, 34), np.clip(-s, 0, 1) * k * .7)
    c = mix(c, (112, 48, 48), .9 - gy * .3)
    luz = np.float32(ROXO) * (c01(1.2 - np.hypot(z % 5 - 2.5, gy - 6) / .7) * (z < 0) * (z > -78))[..., None]
    return relevo(c + luz * .5, h + s * k * 3, .16), luz


P, T, _ = casca_baixo(np.concatenate([[-.06], np.linspace(0, .84, 40), .84 + .16 * np.sin(np.linspace(.08, np.pi / 2, 12))]), gs[::2])
man = np.full(T.shape, O("mandibula"))
m.grade(P, c_mandibula, (1024, 1024), (np.full(T.shape, O("cabeca")), man, suave(T / .1)), vira=True)


def c_boca(x, y, z, u, v):
    n = fbm(x * .22, y * .22, z * .22)
    c = mix(FLESH, DARK, .1 + n * .6 + (z + 70) / 60 * .8)
    crista = np.clip(np.sin((z + np.abs(x) * .5) * 1.25), 0, 1)
    c = mix(c, (190, 92, 90), crista * .5 * np.clip(-z / 60, 0, 1))
    return relevo(c, crista * 4 + n * 5, .2), np.float32((255, 60, 30)) * (c01((z + 34) / 34) ** 1.5 * (.45 + .55 * n) * .8)[..., None]


for cima in (True, False):                                   # ceu da boca e assoalho
    ts = np.linspace(-.04, .985, 40)
    T, X = np.meshgrid(ts, np.linspace(-1, 1, 17), indexing="ij")
    z, hw = frente(T), curva(HW, T) * ponta(T) * (.985 if cima else .935)
    y = labio(z) + (5.5 * (1 - X ** 2) * np.clip((1 - T) * 3, 0, 1) if cima else -.6 - 5 * (1 - X ** 2) * np.clip((1 - T) * 3, 0, 1))
    o = np.full(T.shape, O("cabeca" if cima else "mandibula"))
    m.grade(np.stack([X * hw, y, z], -1), c_boca, (512, 512), (np.full(T.shape, O("cabeca")), o, suave(T / .1)), vira=cima)

for s in (1, -1):                                            # pele esticada no canto da boca
    T, K = np.meshgrid(np.linspace(-.02, .3, 14), np.linspace(0, 1, 9), indexing="ij")
    z = frente(T)
    x = curva(HW, T) * (1 - .05 * K) - 3.4 * np.sin(np.pi * K) * np.clip(T / .3, 0, 1)
    y = labio(z) - .6 * K
    m.grade(np.stack([s * x, y, z], -1), lambda x, y, z, u, v: relevo(mix(mix((96, 40, 42), (40, 14, 18), noise(z * .8, u * 6, 1)), (150, 80, 76), np.clip(np.sin(u * 40), 0, 1) * .3), noise(z * .8, u * 9, 1) * 3, .3),
            (128, 128), (np.full(T.shape, O("cabeca")), np.full(T.shape, O("mandibula")), K * suave(T / .1)), chave="canto", vira=s < 0)


# lingua
zt = np.linspace(-4, -62, 24)
P = tubo(np.stack([0 * zt, LIP - 3.4 + 1.6 * np.sin((zt + 4) * .06), zt], 1), np.stack([1.9 * np.sqrt(np.clip((zt + 63) / 30, .02, 1)), 7.5 * np.sqrt(np.clip((zt + 63) / 45, .02, 1))], 1), 14)
o = np.full(P.shape[:2], O("mandibula"))
m.grade(P, c_boca, (256, 256), (o, o, 0 * o))


# dentes: curvos, finos, de tamanhos bem diferentes
def c_dente(x, y, z, u, v):
    c = mix((236, 228, 202), (150, 116, 82), np.clip(1 - v * 2.2, 0, 1) * .9 + (noise(u * 9, v * 3, 2) - .5) * .5)
    return relevo(mix(c, (96, 70, 52), np.clip(np.sin(u * 50) * .5, 0, 1) * (1 - v) * .5), noise(u * 14, v * 2, 4) * 2, .2)


def dente(x, z, tam, cima, fora):
    n = 6
    k = np.linspace(0, 1, n)
    sg = -1 if cima else 1
    y0 = labio(z) + (.9 if cima else -1.4)
    lin = np.stack([x + fora * tam * .16 * np.sin(k * np.pi * .8), y0 + sg * tam * k, z - tam * .1 * np.sin(k * np.pi) + tam * .34 * k ** 2], 1)
    P = tubo(lin, (.13 * tam + .35) * (1 - k) ** .75 + .03, 6, (0, 0, 1))
    o = np.full(P.shape[:2], O("cabeca" if cima else "mandibula"))
    m.grade(P, c_dente, (64, 128), (o, o, 0 * o), chave="dente")


for cima, n, lista in ((True, 21, (3, 7, 12, 17)), (False, 20, (2, 9, 14, 18))):
    for i in range(n):
        t = .17 + .76 * i / (n - 1)
        hw = float(curva(HW, t) * ponta(t)) * (1 if cima else .95) - 1.2
        for s in (1, -1):
            tam = rng.uniform(9.5, 13.5) if i in lista else rng.uniform(3, 7)
            dente(s * hw, -t * HL + rng.uniform(-.5, .5), tam, cima, s)
            if i % 2:
                dente(s * (hw - 2.4), -t * HL - 1.4, rng.uniform(2, 4), cima, s * .5)       # segunda fileira
    for x in (-5, -2, 1.6, 4.8):
        dente(x * (1 if cima else .85), -HL * .965 + abs(x) * .55, rng.uniform(5, 9), cima, 0)


# olhos
def c_olho(x, y, z, u, v):
    d = v                                                    # 0 = centro, 1 = borda
    an = u * 2 * np.pi
    px, py = np.cos(an) * d, np.sin(an) * d
    c = mix((250, 204, 74), (112, 56, 12), d * 1.5)
    c = mix(c, (60, 26, 4), np.clip(noise(np.cos(an) * 9, np.sin(an) * 9, d * 2) - .45, 0, 1) * 1.6)
    c = mix(c, (14, 10, 10), (d - .62) * 6)
    c = np.where((np.abs(px) < .13 * np.clip(1 - (py / .58) ** 2, 0, 1) ** .7)[..., None], (2, 2, 3), c)
    luz = np.float32(AMBAR) * (c01((.66 - d) * 8) * c01(c.max(-1) / 120))[..., None]
    return mix(c, (255, 255, 250), np.clip(1.6 - np.hypot(px - .2, py - .26) / .07, 0, 1)), luz


def olho(ez, ea, raio, fundo):
    A, B = float(curva(HW, -ez / HL)), float(curva(HT, -ez / HL))
    for s in (1, -1):
        cen = np.array([s * np.sin(ea) * (A - fundo), labio(ez) + np.cos(ea) * (B - fundo * .5), ez])
        d = np.array([s * .93, .3, -.22])
        d /= np.linalg.norm(d)
        e1 = np.array([0, 0, -1.0]) - d * (np.array([0, 0, -1.0]) @ d)
        e1 /= np.linalg.norm(e1)
        e2 = np.array([0, 1.0, 0]) - d * d[1]
        e2 -= e1 * (e1 @ e2)
        e2 /= np.linalg.norm(e2)
        K, An = np.meshgrid(np.linspace(.001, 1.6, 9), np.linspace(0, 2 * np.pi, 19), indexing="ij")
        P = cen + raio * (np.cos(K)[..., None] * d + (np.sin(K) * np.cos(An))[..., None] * e1 + (np.sin(K) * np.sin(An))[..., None] * e2)
        o = np.full(K.shape, O("cabeca"))
        m.grade(P, c_olho, (256, 256), (o, o, 0 * o), chave="olho", vira=s < 0)


olho(EZ, EA, 4.7, 3.4)
olho(-18.5, 1.08, 2.2, 1.0)                                   # dois olhos menores atras do grande
olho(-9.5, 1.14, 1.6, .8)

# chifres: coroa virada para tras, sobrancelhas, focinho e queixo
for s in (1, -1):
    for ang, z, comp, gr, sobe in ((.42, -9, 46, 3.6, .3), (.8, -7, 38, 3.1, .12), (1.15, -5, 30, 2.6, -.05), (1.5, -4, 22, 2.1, -.2)):
        x, y = s * np.sin(ang) * 19.5, LIP + np.cos(ang) * 18
        chifre((x, y, z), ((s * np.sin(ang) * .9, .55 + sobe, .75), (s * np.sin(ang) * .25, sobe * .4, 1)), comp, gr, "cabeca", 11)
    chifre((s * 13.5, LIP + 14.5, -38), ((s * .7, 1, -.1), (s * .3, .5, 1)), 13, 2.0, "cabeca")
    chifre((s * 14.5, LIP + 14, -28), ((s * .7, 1, .2), (s * .3, .3, 1)), 10, 1.7, "cabeca")
    for q in range(4):
        t_ = .52 + .1 * q
        chifre((s * 3.9, LIP + float(curva(HT, t_)) * .97, -t_ * HL), ((s * .4, 1, .4), (s * .2, .2, 1)), 6 - q * .8, 1.15, "cabeca", 6, 6)
    for q in range(6):                                        # queixo
        t_ = .1 + .13 * q
        chifre((s * float(curva(HW, t_)) * .86, LIP - 1 - float(curva(JD, t_)) * .45, -t_ * HL), ((s, -.7, .5), (s * .3, -.3, 1)), 9.5 - q, 1.5 - q * .1, "mandibula", 7, 6)


# gola: leque de membranas com espinhos, atras da cabeca
def c_gola(x, y, z, u, v):
    r_ = (v * 11) % 1
    c = mix((14, 22, 40), (30, 104, 116), u * 1.1 + (fbm(x * .1, y * .1, z * .1) - .5) * .8)
    c = mix(c, (128, 50, 96), c01(u - .45) * 1.3)
    c = mix(c, (4, 8, 14), c01(1 - u * 5) * .7)
    vv = np.abs(noise(v * 40, u * 9, 4) - .5)
    c = mix(c, (8, 14, 24), c01(1 - vv / .06) * .5)
    raio = c01(1 - np.abs(r_ - .5) / .09)
    c = mix(c, OSSO, raio * .85)
    luz = np.float32(GLOW) * (c01(1.2 - np.hypot((r_ - .5) * 5.5, (u - .8) * 13)) + c01(1 - np.abs(u - .93 + .05 * np.cos(r_ * 2 * np.pi)) / .02) * .8)[..., None]
    luz += np.float32(ROXO) * c01(1.15 - np.hypot(((r_ + .5) % 1 - .5) * 5.5, (u - .5) * 13))[..., None]
    return relevo(c + luz * .6, raio * 5 + noise(v * 120, u * 30, 2) * 2, .2), luz


for s in (1, -1):
    A_, U_ = np.meshgrid(np.linspace(.36, 2.25, 56), np.linspace(0, 1, 7), indexing="ij")
    pq = np.linspace(0, 11, 56)[:, None] % 1
    comp = (17 + 21 * np.sin(np.pi * c01((A_ - .2) / 2.4)) ** .8) * (.72 + .36 * np.abs(1 - 2 * np.abs(pq - .5)) ** 1.6)
    fora = .75 - .45 * U_
    x, y, z = np.sin(A_) * 21, CY + np.cos(A_) * 19.5, -3 + 0 * A_
    P = np.stack([s * (x + np.sin(A_) * comp * U_ * fora), y + np.cos(A_) * comp * U_ * fora * .9, z + comp * U_ * .85], -1)
    o = np.full(A_.shape, O("cabeca") * 1.0)
    for lado in (.12, -.12):
        m.grade(P + (0, 0, lado), c_gola, (512, 768), (o, o + O("corpo1") - O("cabeca"), .25 + 0 * o), chave="gola", vira=(s * lado) > 0)

# barbas do queixo e bigodes
for i, (x, y, z, comp, osso) in enumerate([(9, -9, -60, 34, "mandibula"), (6, -11, -48, 44, "mandibula"), (10, -11, -34, 38, "mandibula"), (12.5, 2, -80, 40, "cabeca"), (4, -7, -74, 24, "mandibula")]):
    for s in (1, -1):
        k = np.linspace(0, 1, 26)
        lin = np.stack([s * (x + 9 * k + 2 * np.sin(k * 7 + i)), LIP + y - 13 * k + 4 * np.sin(k * 5 + i * 2), z + comp * k], 1)
        P = tubo(lin, .95 * (1 - k) ** .6 + .1, 6)
        o = np.full(P.shape[:2], O(osso))
        m.grade(P, lambda x, y, z, u, v: (mix(mix((40, 48, 60), (110, 60, 90), v), GLOW, np.clip((v - .9) * 18, 0, 1)), np.float32(GLOW) * (c01((v - .9) * 18) + c01(np.sin(v * 60) * 3 - 2) * .5 * v)[..., None]), (32, 256), (o, o, 0 * o), chave="barba")


# ------------------------------------------------------------ nadadeiras
def c_nad(x, y, z, u, v):
    raio = (u * 15 + .7 * noise(v * 5, 3, 1)) % 1
    n = fbm(x * .1, y * .1, z * .1) - .5
    c = mix((12, 20, 36), (34, 98, 110), u * 1.0 + n * .9)
    c = mix(c, (112, 56, 104), c01(u - .55 + n * .4) * 1.3)
    d, q = escamas(u * 34, v * 46)
    k = c01(1.25 - u * 2.6)                                    # escamas na frente da nadadeira
    c = c * (1 + ((.65 + .6 * q) * (1.1 - .45 * d ** 3) - 1) * k)[..., None]
    c = mix(c, (4, 8, 13), c01((d - .84) / .14) * k * .7)
    ab = c01(u * 2.2 - .5)
    c = mix(c, (5, 9, 16), c01(1 - raio / .14) * .7 * ab)
    c = mix(c, (170, 164, 140), np.where((raio > .14) & (raio < .36), .6, 0) * ab)
    c = mix(c, OSSO, c01(1 - u / .035) * .7)
    ol = noise(u * 9, v * 14, 5)
    c = mix(c, (150, 196, 190), c01((ol - .7) * 9) * .5)
    c = mix(c, (190, 190, 176), c01(u - .93) * 5)
    luz = np.float32(GLOW) * (c01(1.2 - np.hypot((u - .82) * 26, v * 22 % 1 * 2.4 - 1.2)) * (v > .06) + c01(1 - np.abs(u - .06) / .008) * c01(np.sin(v * 80) * 4) * .7)[..., None]
    luz += np.float32(ROXO) * (c01(1.2 - np.hypot((u - .6) * 26, (v * 22 + .5) % 1 * 2.4 - 1.2)) * (v > .1) * .9)[..., None]
    return relevo(c + luz * .6, np.sin(raio * 2 * np.pi) * 2.5 * ab + (1 - d ** 3) * 4 * k + noise(x * 1.4, y * 1.4, z * 1.4) * 1.3, .18), luz


def nadadeira(nome, chave, raiz, z0, span, corda, varre, grosso, cai, tam):
    ns, nc = 40, 13
    S, C = np.meshgrid(np.linspace(0, 1, ns), np.linspace(0, 1, nc), indexing="ij")
    lead = z0 + varre * S ** 1.5 - 4 * np.sin(S * np.pi)
    ch = corda * np.clip(1 - S ** 2.6, 0, 1) ** .6 * (1 - .2 * np.sin(S * np.pi)) + .6
    ragged = 1 + C ** 3 * (.24 * np.sin(S * 60) * c01(S * 4) + .3 * (noise(S * 26, 2, 5) - .5) * np.clip(S * 3, 0, 1))
    z = lead + ch * C * ragged
    x, y = raiz[0] + span * S, raiz[1] - cai * S ** 1.4 * span
    esp = grosso * (1 - S) ** .7 * np.sqrt(C) * (1 - C) ** 1.1 * 2.6 + .16 * np.sin(C * 19 * 2 * np.pi) * np.clip(1 - S, .25, 1) + .12
    fl = S * 4
    base = np.clip(np.floor(fl - .5), 0, 3)
    pw = np.clip(fl - .5 - base, 0, 1)
    pw = np.where(base >= 3, 0, pw)
    for s, l in ((1, "esq"), (-1, "dir")):
        o = O(f"nadadeira_{nome}_{l}1") + base
        for cima in (1, -1):
            m.grade(np.stack([s * x, y + cima * esp, z], -1), c_nad, tam, (o, np.minimum(o + 1, O(f"nadadeira_{nome}_{l}4")), pw), chave=chave, vira=(s * cima) < 0)


nadadeira("frente", "nf", (17, CY - 11), 34, 112, 50, 74, 6.5, .1, (512, 1024))
nadadeira("tras", "nt", (16, CY - 9), 212, 66, 32, 46, 4, .1, (512, 512))


# ------------------------------------------------------------ vela das costas, vela de baixo e cauda
PV = 8.4                                                      # distancia entre os espinhos da vela


def c_vela(x, y, z, u, v):
    raio = (z / PV - u * .55 * 0) % 1
    c = mix((12, 20, 38), (28, 108, 118), u * .9 + (fbm(z * .1, y * .1, 3) - .5) * .9)
    c = mix(c, (138, 48, 98), c01(u - .35) * 1.2 * c01(noise(z * .05, 1, 1) * 1.7))
    vv = np.abs(noise(z * .7, u * 7, 8) - .5)
    c = mix(c, (6, 12, 22), c01(1 - vv / .06) * .5)
    esp = c01(1 - np.abs(raio - .5) / (.13 - .07 * u))
    c = mix(c, mix((90, 84, 72), (222, 210, 180), u), esp * .95)
    c = mix(c, (5, 9, 14), c01(1 - u * 6) * .6)
    luz = np.float32(GLOW) * (c01(1.2 - np.hypot(((raio + .5) % 1 - .5) * 6, (u - .42) * 9)) + c01((u - .93) * 14) * esp)[..., None]
    luz += np.float32(ROXO) * (c01(1.2 - np.hypot(((raio + .5) % 1 - .5) * 8, (u - .2) * 14)))[..., None]
    return relevo(c + luz * .6, esp * 8 + noise(z * 1.3, y * 1.3, 2) * 1.5, .18), luz


def vela(z0, z1, altura, lado, tam, chave):
    n, q = int((z1 - z0) / PV * 7), 5
    Z, U = np.meshgrid(np.linspace(z0, z1, n), np.linspace(0, 1, q), indexing="ij")
    esp = (Z / PV) % 1
    al = curva(altura, Z) * (.6 + .46 * np.clip(1 - np.abs(esp - .5) / .5, 0, 1) ** 1.8) * (.9 + .2 * noise(Z * .3, 1, 1))
    base = curva(PH, np.clip(Z / LEN, 0, 1)) * .97 + (1 if lado > 0 else -.6)
    y = CY + lado * (base + al * U)
    z = Z + al * U * 1.0
    x = .5 * np.sin(Z * .21) * U
    e = .55 * (1 - U) ** 1.2 * np.clip(al / 8, 0, 1) + .05
    k = np.clip(Z / 30, 0, N - .001)
    i, f = np.floor(k), k - np.floor(k)
    o0 = np.where(f < .5, np.maximum(i - 1, 0), i)
    pw = np.where(f < .5, .5 + f, f - .5)
    for s in (1, -1):
        m.grade(np.stack([x + s * e, y, z], -1), c_vela, tam, (paraosso(o0), paraosso(o0 + 1), pw), chave=chave, vira=s * lado < 0)


vela(16, LEN - 4, [(16, 1), (50, 17), (105, 22), (170, 16), (215, 12), (300, 12), (380, 10), (418, 12)], 1, (256, 1024), "vela")
vela(230, LEN - 4, [(230, .6), (300, 9), (370, 9), (418, 10)], -1, (256, 1024), "vela2")

for lado, alt, varre, corda in ((1, 47, 92, 50), (-1, 27, 62, 40)):
    S, C = np.meshgrid(np.linspace(0, 1, 26), np.linspace(0, 1, 16), indexing="ij")
    lead = LEN - 12 + varre * S ** 1.25
    ch = corda * np.clip(1 - S ** 2.2, 0, 1) ** .7 * (1 - .35 * np.sin(S * np.pi)) + .5
    z = lead + ch * C * (1 + C ** 3 * .22 * (noise(S * 30, 1, lado + 3) - .5) * 2)
    y = CY + lado * alt * S
    e = 3.2 * (1 - S) ** 1.1 * np.sqrt(C) * (1 - C) * 2 + .1 + .14 * np.sin(C * 19 * 2 * np.pi) * (1 - S)
    o = np.full(S.shape, O("cauda"))
    for s in (1, -1):
        m.grade(np.stack([s * e, y, z], -1), c_nad, (256, 512), (o, o, 0 * S), chave="cauda", vira=s * lado < 0)

# espinhos soltos nas placas das costas e fios de luz na cauda
for s in (1, -1):
    for an, tam, alto, larg in FILAS[:2]:
        for q in range(1, 60):
            z = float(np.interp((q + .82) * tam, _q, _z))
            if z < 22 or z > 385 or (q % 2 and an > .5):
                continue
            t_ = z / LEN
            fz = float(fino(z))
            x, y = float(curva(PW, t_)) * np.sin(an) * 1.03, CY + float(curva(PH, t_)) * np.cos(an) * 1.03
            i_ = min(int(z // 30), N - 1)
            chifre((s * x, y, z), ((s * np.sin(an), np.cos(an), .5), (s * np.sin(an) * .3, .2, 1)), (7.5 if an < .5 else 5.5) * fz + 1, 1.5 * fz + .2, f"corpo{i_ + 1}", 5, 5)
m.salvar()