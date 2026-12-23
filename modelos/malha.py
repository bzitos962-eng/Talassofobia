"""Malha lisa para os bichos gigantes (em vez de caixas): grades de pontos com ossos, pintadas com numpy.
Coordenadas do modelo como nos outros geradores: frente = -Z, cima = +Y, 16 pontos = 1 bloco na escala 1.
Salva <nome>.malha (lida por mecanica/Malha.java), <nome>.png e <nome>.obj (para ver no Blender)."""
import gzip, math, os, struct
from concurrent.futures import ThreadPoolExecutor
import numpy as np
from PIL import Image

HERE = os.path.dirname(os.path.abspath(__file__))
FILA = ThreadPoolExecutor(6)


def _lat(i, j, k):
    n = (i * 374761393 + j * 668265263 + k * 1440662683).astype(np.int64) & 0xffffffff
    n = ((n ^ (n >> 13)) * 1274126177) & 0xffffffff
    return (((n ^ (n >> 16)) & 0xffff) / 65535).astype(np.float32)


def noise(x, y, z):
    x, y, z = np.broadcast_arrays(np.asarray(x, np.float32), np.asarray(y, np.float32), np.asarray(z, np.float32))
    if x.ndim and x.size > 60000:                             # imagens grandes: em pedacos, com varios nucleos
        return np.concatenate(list(FILA.map(lambda q: _noise(*q), zip(*(np.array_split(v, 24) for v in (x, y, z))))))
    return _noise(x, y, z)


def _noise(x, y, z):
    i, j, k = (np.floor(v).astype(np.int64) for v in (x, y, z))
    f = [v - w for v, w in ((x, i), (y, j), (z, k))]
    a, b, c = (v * v * (3 - 2 * v) for v in f)
    L = lambda p, q, t: p + (q - p) * t
    g = lambda dk: L(L(_lat(i, j, k + dk), _lat(i + 1, j, k + dk), a), L(_lat(i, j + 1, k + dk), _lat(i + 1, j + 1, k + dk), a), b)
    return L(g(0), g(1), c)


def fbm(x, y, z):
    return noise(x, y, z) * .55 + noise(x * 2.1, y * 2.1, z * 2.1) * .3 + noise(x * 4.3, y * 4.3, z * 4.3) * .15


def curva(pts, t):
    """passa pelos pontos com curva suave (Hermite), sem quina."""
    X, Y = np.array([p[0] for p in pts], float), np.array([p[1] for p in pts], float)
    d = np.diff(Y) / np.diff(X)
    meio = [2 * a * b / (a + b) if a * b > 0 else 0 for a, b in zip(d, d[1:])]
    m = np.array([d[0], *meio, d[-1]])
    t = np.clip(np.asarray(t, float), X[0], X[-1])
    i = np.clip(np.searchsorted(X, t, "right") - 1, 0, len(X) - 2)
    h = X[i + 1] - X[i]
    u = (t - X[i]) / h
    return (2 * u ** 3 - 3 * u ** 2 + 1) * Y[i] + (u ** 3 - 2 * u ** 2 + u) * h * m[i] + (3 * u ** 2 - 2 * u ** 3) * Y[i + 1] + (u ** 3 - u ** 2) * h * m[i + 1]


def mix(a, b, t):
    t = np.clip(t, 0, 1)[..., None]
    return np.asarray(a, np.float32) * (1 - t) + np.asarray(b, np.float32) * t


def relevo(cor, h, forca):
    """sombra pintada a partir de um mapa de altura: da volume sem gastar pontos."""
    gy, gx = np.gradient(h)
    return cor * np.clip(1 + forca * (gy + .5 * gx), .35, 1.7)[..., None]


class Malha:
    def __init__(self, nome, ossos, larg=2048, alt=4096):
        self.nome, self.ossos, self.W, self.H = nome, list(ossos), larg, alt
        self.tex = np.zeros((alt, larg, 3), np.float32)
        self.V, self.Q, self.n = [], [], 0
        self.livre = [0, 0, 0]                                # x, y, altura da prateleira
        self.feitas = {}

    def lugar(self, w, h):
        x, y, a = self.livre
        if x + w > self.W:
            x, y, a = 0, y + a, 0
        assert y + h <= self.H, f"textura cheia: precisa de {y + h}"
        self.livre = [x + w, y, max(a, h)]
        return x, y

    def grade(self, P, pintor=None, tam=None, pesos=None, alfa=1.0, onda=None, chave=None, uv=None, vira=False):
        """P[n, m, 3]. pintor(x, y, z, u, v) recebe mapas do tamanho da imagem (u = colunas, v = linhas, 0 a 1).
        pesos = (osso0, osso1, w) em mapas [n, m]; w = quanto vale o osso1. chave = repete a mesma imagem em varias pecas."""
        P = np.asarray(P, np.float32)
        n, m = P.shape[:2]
        if chave is not None and chave in self.feitas:
            x0, y0, w, h = self.feitas[chave]
        else:
            w, h = tam
            x0, y0 = self.lugar(w, h)
            u, v = np.meshgrid((np.arange(w) + .5) / w, (np.arange(h) + .5) / h)
            a, b = v * (n - 1), u * (m - 1)
            i, j = np.minimum(a.astype(int), n - 2), np.minimum(b.astype(int), m - 2)
            s, t = (a - i)[..., None], (b - j)[..., None]
            q = P[i, j] * (1 - s) * (1 - t) + P[i + 1, j] * s * (1 - t) + P[i, j + 1] * (1 - s) * t + P[i + 1, j + 1] * s * t
            self.tex[y0:y0 + h, x0:x0 + w] = pintor(*(k.astype(np.float32) for k in (q[..., 0], q[..., 1], q[..., 2], u, v)))
            self.feitas[chave if chave is not None else len(self.feitas)] = (x0, y0, w, h)
        U, V = uv if uv is not None else np.meshgrid(np.linspace(0, 1, m), np.linspace(0, 1, n))
        U, V = (x0 + .5 + U * (w - 1)) / self.W, (y0 + .5 + V * (h - 1)) / self.H
        du, dv = np.gradient(P, axis=1), np.gradient(P, axis=0)
        if np.allclose(P[:, 0], P[:, -1], atol=1e-3):             # tubo fechado: sem emenda na luz
            du[:, 0] = du[:, -1] = (P[:, 1] - P[:, -2]) / 2
        N = np.cross(du, dv)
        N /= np.maximum(np.linalg.norm(N, axis=2, keepdims=True), 1e-6)
        if vira:
            N = -N
        z = np.zeros((n, m), np.float32)
        o0, o1, pw = pesos if pesos is not None else (z, z, z)
        s, f = onda if onda is not None else (z, z)
        c = lambda q: np.broadcast_to(np.asarray(q, np.float32), (n, m))[..., None]
        self.V.append(np.concatenate([P, N, c(U), c(V), c(alfa), c(pw), c(s), c(f), c(o0), c(o1)], 2).reshape(-1, 14).astype(np.float32))
        k = np.arange(n * m).reshape(n, m) + self.n
        q = np.stack([k[:-1, :-1], k[:-1, 1:], k[1:, 1:], k[1:, :-1]], -1).reshape(-1, 4)
        self.Q.append(q[:, ::-1] if vira else q)
        self.n += n * m

    def osso(self, nome):
        return self.ossos.index(nome)

    def salvar(self, cores=256):
        V, Q = np.concatenate(self.V), np.concatenate(self.Q)
        usado = min(self.H, int(math.ceil((self.livre[1] + self.livre[2]) / 256) * 256))
        V[:, 7] *= self.H / usado
        im = Image.fromarray(np.clip(self.tex[:usado], 0, 255).astype(np.uint8))
        im.quantize(cores, Image.Quantize.MEDIANCUT, dither=Image.Dither.FLOYDSTEINBERG).save(os.path.join(HERE, self.nome + ".png"), optimize=True)
        nomes = b"".join(struct.pack(">H", len(o.encode())) + o.encode() for o in self.ossos)
        dados = struct.pack(">i", len(self.ossos)) + nomes + struct.pack(">ii", len(V), len(Q)) + V.astype(">f4").tobytes() + Q.astype(">i4").tobytes()
        with open(os.path.join(HERE, self.nome + ".malha"), "wb") as a:
            a.write(gzip.compress(dados, 9))
        with open(os.path.join(HERE, self.nome + ".obj"), "w") as a:
            a.write("".join(f"v {p[0]:.3f} {p[1]:.3f} {p[2]:.3f}\nvt {p[6]:.5f} {1 - p[7]:.5f}\n" for p in V))
            a.write("s 1\n" + "".join("f " + " ".join(f"{i + 1}/{i + 1}" for i in q) + "\n" for q in Q))
        lo, hi = V[:, :3].min(0), V[:, :3].max(0)
        kb = lambda x: os.path.getsize(os.path.join(HERE, self.nome + x)) // 1024
        print(self.nome, len(V), "pontos", len(Q), "faces; textura", im.size, kb(".png"), "KB; malha", kb(".malha"), "KB; min", lo.round(1), "max", hi.round(1))
        return lo, hi


def tubo(pts, raios, lados, ref=(0, 1, 0)):
    """P[n, lados + 1, 3] em volta de uma linha."""
    p, r = np.asarray(pts, float), np.broadcast_to(np.asarray(raios, float).reshape(len(pts), -1), (len(pts), 2))
    t = np.gradient(p, axis=0)
    t /= np.linalg.norm(t, axis=1, keepdims=True)
    a, u = np.empty_like(p), np.asarray(ref, float)
    for i in range(len(p)):
        u = u - t[i] * (u @ t[i])
        u = u / max(1e-9, np.linalg.norm(u))
        a[i] = u
    b = np.cross(t, a)
    g = np.linspace(0, 2 * math.pi, lados + 1)[None, :, None]
    return p[:, None] + a[:, None] * np.cos(g) * r[:, None, :1] + b[:, None] * np.sin(g) * r[:, None, 1:]