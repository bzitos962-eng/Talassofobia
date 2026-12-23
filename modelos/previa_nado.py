"""python -B previa_nado.py leviatan_v7.malha saida.mp4 folha.png [quadros por segundo] : o nado do Leviata com as MESMAS contas de mecanica/Nado.java
Em cima, visto de lado e um pouco de cima; embaixo, visto de cima."""
import gzip, math, struct, sys
import cv2, numpy as np
arq, mp4, folha = sys.argv[1:4]
FPS = int(sys.argv[4]) if len(sys.argv) > 4 else 15
f = gzip.open(arq)
I = lambda: struct.unpack(">i", f.read(4))[0]
nomes = [f.read(struct.unpack(">H", f.read(2))[0]).decode() for _ in range(I())]
p, q = I(), I()
V = np.frombuffer(f.read(p * 56), ">f4").reshape(-1, 14).astype(np.float64)
Q = np.frombuffer(f.read(q * 16), ">i4").reshape(-1, 4)
X = np.column_stack([-V[:, 0] / 16, (24 - V[:, 1]) / 16, V[:, 2] / 16, np.ones(p)])
o1, o2, w = V[:, 12].astype(int), V[:, 13].astype(int), V[:, 9][:, None]
CICLO, COMP, FRENTE, ONDAS, MEIO, PASSOS = 280., 595., 88., .95, 100., 61
fase = lambda t, s: 2 * math.pi * (t / CICLO - ONDAS * (s + FRENTE) / COMP)


def lado(t, s):
    u = min(1, max(0, (s + FRENTE) / COMP))
    return COMP * (.86 + .14 * math.sin(2 * math.pi * t / (CICLO * 3.7))) * (.018 + .075 * u ** 1.5) * math.sin(fase(t, s))


giro = lambda t, s: math.asin(max(-.8, min(.8, (lado(t, s + 4) - lado(t, s - 4)) / 8)))


def T(x, y, z):
    m = np.eye(4); m[:3, 3] = x, y, z
    return m


def R(e, a):
    c, s, m = math.cos(a), math.sin(a), np.eye(4)
    i, j = {"x": (1, 2), "y": (2, 0), "z": (0, 1)}[e]
    m[i, i] = m[j, j] = c; m[i, j] = -s; m[j, i] = s
    return m


def volta(x, y, z, g):
    a = (-x / 16, (24 - y) / 16, z / 16)
    return T(*a) @ g @ T(*(-k for k in a))


def ossos(t):
    z = [0.]
    for i in range(1, PASSOS):
        z.append(z[-1] + 10 * math.cos(giro(t, i * 10 - FRENTE - 5)))
    P = 2 * math.pi * t / CICLO
    em = lambda s: np.interp((s + FRENTE) / 10, range(PASSOS), z)
    base = MEIO - em(MEIO) - COMP * .008 * math.sin(2 * P)

    def quadro(s, g):
        u = (s + FRENTE) / COMP
        sobe = COMP * .004 * (1 + math.sin(P * .5 - 3 * u))
        return T(lado(t, s) / 16, -sobe / 16, (em(s) + base - s) / 16) @ volta(0, 48, s, R("y", g) @ R("x", .035 * math.cos(P * .5 - 3 * u)) @ R("z", .13 * math.cos(fase(t, s))))

    r = []
    for n in nomes:
        if n.startswith("corpo"):
            s = 1 + 30 * int(n[5:]); m = quadro(s, giro(t, s))
        elif n == "cauda":
            m = quadro(412, giro(t, 470) + .26 * math.cos(fase(t, 470) - .9))
        elif n.startswith("nadadeira"):
            fr, l = "frente" in n, 1 if "esq" in n else -1
            s, atraso, forca = (48, 0, .27) if fr else (222, 1.3, .22)
            x, zs = ((20, 60, 86, 114), (50, 68, 84, 104)) if fr else ((16, 42, 57, 74), (224, 233, 244, 256))
            m = quadro(s, giro(t, s))
            for k in range(int(n[-1])):
                a = 2 * P - atraso - .75 * k
                g = R("z", l * (.3 + forca * math.sin(a) if k == 0 else forca * .55 * math.sin(a)))
                if k == 0:
                    g = g @ R("x", .2 * math.cos(a))
                m = m @ volta(l * x[k], 34 if fr else 38, zs[k], g)
        else:
            m = quadro(14, giro(t, 14) * .55)
            if n == "mandibula":
                m = m @ volta(0, 44, 6, R("x", .05 + .05 * math.sin(P * .5)))
        r.append(m)
    return np.array(r)


def pose(t):
    M = ossos(t)
    return (np.einsum("nij,nj->ni", M[o1][:, :3], X) * (1 - w) + np.einsum("nij,nj->ni", M[o2][:, :3], X) * w) * 16


def desenha(P, cam, img, cx, cy, esc):
    """cam = matriz 3x3 (direita, baixo, fundo)"""
    c = P @ cam.T
    a, b, d = c[Q[:, 0]], c[Q[:, 1]], c[Q[:, 2]]
    n = np.cross(b - a, d - a); n /= np.maximum(np.linalg.norm(n, axis=1, keepdims=True), 1e-9)
    n *= np.where(n[:, 2:] > 0, -1, 1)
    luz = np.clip(.25 + .75 * (n @ np.array([-.25, -.75, -.6])), .1, 1)
    pts = (np.column_stack([cx + c[:, 0] * esc, cy + c[:, 1] * esc]) * 8).astype(np.int32)[Q]
    cor = np.outer(luz, (142, 128, 96)) + (34, 22, 8)
    for k in np.argsort(-c[Q].mean(1)[:, 2]):
        cv2.fillConvexPoly(img, pts[k], cor[k], cv2.LINE_8, 3)


def quadro(t):
    img = np.zeros((760, 1100, 3), np.uint8)
    img[:] = np.linspace((84, 52, 14), (34, 18, 4), 760)[:, None]
    P = pose(t) - (0, 0, 200)
    a, b = math.radians(52), math.radians(24)                                # de lado, um pouco de cima
    r = np.array([-math.sin(a), 0, math.cos(a)]); fu = np.array([math.cos(b) * math.cos(a), math.sin(b), math.cos(b) * math.sin(a)])
    desenha(P, np.array([r, np.cross(fu, r), fu]), img, 560, 235, 1.9)
    desenha(P, np.array([[0, 0, 1.], [1, 0, 0], [0, 1, 0]]), img, 550, 590, 1.55)
    return img


ts = [CICLO * k / 6 for k in range(6)]
fs = [quadro(t) for t in ts]
cv2.imencode(".png", np.vstack([np.hstack(fs[i:i + 3]) for i in (0, 3)])[::2, ::2])[1].tofile(folha)
ys = np.array([24 - pose(t)[:, 1] for t in range(0, 280, 14)])
print('altura em pontos: parado', V[:, 1].min().round(), V[:, 1].max().round(), '| nadando', ys.min().round(), ys.max().round())
print("de lado, em blocos: cabeca", round(max(abs(lado(t, -88)) for t in range(280)) * 3.36), "meio", round(max(abs(lado(t, 200)) for t in range(280)) * 3.36), "cauda", round(max(abs(lado(t, 507)) for t in range(280)) * 3.36))
if FPS:
    import imageio_ffmpeg, subprocess
    pr = subprocess.Popen([imageio_ffmpeg.get_ffmpeg_exe(), "-y", "-loglevel", "error", "-f", "rawvideo", "-pix_fmt", "bgr24", "-s", "1100x760", "-r", str(FPS), "-i", "-", "-c:v", "libx264", "-crf", "21", "-pix_fmt", "yuv420p", "-movflags", "+faststart", mp4], stdin=subprocess.PIPE)
    for i in range(int(CICLO / 20 * FPS)):
        pr.stdin.write(quadro(i * 20 / FPS).tobytes())
    pr.stdin.close(); pr.wait()
    print("VIDEO")
