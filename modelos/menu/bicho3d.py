"""O Leviata do menu em 3D, com as MESMAS contas de MenuMar.java (caminho, camera, luz) e de Nado.java (nado).
python -B bicho3d.py folha.png : mostra oito momentos da passagem. previa.py usa a funcao bicho()."""
import gzip, math, os, struct, sys
import cv2, numpy as np
AQUI = os.path.dirname(os.path.abspath(__file__))
MOD = os.path.dirname(AQUI)
src = open(os.path.join(MOD, "previa_nado.py"), encoding="utf-8").read()
_g = {"sys": sys, "math": math, "np": np, "gzip": gzip, "struct": struct, "cv2": cv2}
_a = sys.argv
sys.argv = ["", os.path.join(MOD, "leviatan_v8.malha"), "", "", "0"]
exec(src[src.index("arq, mp4"):src.index("def pose(t)")], _g)              # le a malha e as contas do nado
sys.argv = _a
V, Q, X, o1, o2, w = (_g[k] for k in ("V", "Q", "X", "o1", "o2", "w"))
Nm = np.column_stack([-V[:, 3], -V[:, 4], V[:, 5]])
ler = lambda n: cv2.imdecode(np.fromfile(os.path.join(MOD, n), np.uint8), 1).astype(np.float32)
_t, _b = ler("leviatan_v8.png"), ler("leviatan_v8_brilho.png")
_t = np.minimum(cv2.resize(_t, (1536, 2048), interpolation=cv2.INTER_AREA), 125) * (1., .78, .46)      # a agua come o vermelho e a barriga nao fica clara
uv = V[Q][:, :, 6:8].mean(1)


def cores(t, k):                                              # cor media de cada face
    t = cv2.resize(t, (t.shape[1] // k, t.shape[0] // k), interpolation=cv2.INTER_AREA)
    return t[np.clip(uv[:, 1] * t.shape[0], 0, t.shape[0] - 1).astype(int), np.clip(uv[:, 0] * t.shape[1], 0, t.shape[1] - 1).astype(int)]


COR, BRILHO = cores(_t, 3), cores(_b, 4)
FOCO, CX, CY_ = 1500., 836., 470.


def lugar(p):
    return np.array([47 - 106 * p, -3.6 - 2.0 * math.sin(2 * math.pi * p), 60 - 30 * p + 4 * math.sin(2 * math.pi * p)])


def pose(p):
    z = lugar(p - .004) - lugar(p + .004)                     # o eixo z do modelo aponta para a cauda
    z /= np.linalg.norm(z)
    x = np.cross([0, 1., 0], z); x /= np.linalg.norm(x)
    y = np.cross(z, x)
    r = -.42                                                  # tomba um pouco, para a onda do corpo aparecer
    R = np.column_stack([x, y, z]) @ np.array([[math.cos(r), -math.sin(r), 0], [math.sin(r), math.cos(r), 0], [0, 0, 1]])
    M = _g["ossos"](p * 1440)
    f = lambda A, v: np.einsum("nij,nj->ni", M[o1][:, :3, :A], v[:, :A]) * (1 - w) + np.einsum("nij,nj->ni", M[o2][:, :3, :A], v[:, :A]) * w
    return f(4, X) @ R.T + lugar(p), f(3, Nm) @ R.T


def bicho(img, p, K):
    """desenha em cima de img (BGR, float); K = tamanho da previa"""
    P, n = pose(p)
    n /= np.maximum(np.linalg.norm(n, axis=1, keepdims=True), 1e-6)
    s = np.column_stack([(CX + FOCO * P[:, 0] / P[:, 2]) * K, (CY_ + FOCO * P[:, 1] / P[:, 2]) * K])
    if s[:, 0].min() > img.shape[1] or s[:, 0].max() < 0:
        return
    c, nf = P[Q].mean(1), n[Q].mean(1)
    cima = np.clip(-nf[:, 1], 0, 1)
    borda = (1 - np.abs((nf * c).sum(1)) / np.linalg.norm(c, axis=1)) ** 3
    luz = .13 + 1.1 * cima + .30 * borda
    cor = np.clip(COR * luz[:, None], 0, 255)
    a = np.clip(.86 - (c[:, 2] - 26) * .014, .25, .86)
    h, l = img.shape[:2]
    d, al = np.zeros((h, l, 3), np.float32), np.zeros((h, l), np.float32)
    bri = np.zeros((h, l, 3), np.float32)
    pts = (np.clip(s, -4000, 6000) * 16).astype(np.int32)[Q]
    g = BRILHO * (a * (.7 + .3 * np.sin(p * 150 - c[:, 0] * .35)))[:, None]      # a luz corre pelo corpo
    for i in np.argsort(-c[:, 2]):
        cv2.fillConvexPoly(d, pts[i], cor[i].tolist(), cv2.LINE_8, 4)
        cv2.fillConvexPoly(al, pts[i], float(a[i]), cv2.LINE_8, 4)
        cv2.fillConvexPoly(bri, pts[i], g[i].tolist(), cv2.LINE_8, 4)
    al = al[..., None]
    img[:] = img * (1 - al) + d * al + bri * .8


if __name__ == "__main__":
    I = cv2.imdecode(np.fromfile(os.path.join(AQUI, "original.png"), np.uint8), 1).astype(np.float32)
    I = cv2.GaussianBlur(cv2.resize(I, (1254, 706)), (0, 0), 3)
    fs = []
    for p in (.22, .34, .44, .52, .6, .7):
        f = I.copy(); bicho(f, p, .75); fs.append(f)
    cv2.imencode(".png", np.clip(np.vstack([np.hstack(fs[i:i + 2]) for i in (0, 2, 4)]), 0, 255).astype(np.uint8))[1].tofile(sys.argv[1])
    for p in (0, .02, .98, 1):
        q = pose(p)[0]; x = CX + FOCO * q[:, 0] / q[:, 2]; print("p", p, "na tela de", int(x.min()), "a", int(x.max()), "(tela: 0 a 1672)")
    if len(sys.argv) > 2:                                     # grava os arquivos do jogo
        import shutil
        r = sys.argv[2]
        from PIL import Image
        Image.fromarray(np.clip(_t[..., ::-1], 0, 255).astype(np.uint8)).quantize(256, Image.Quantize.MEDIANCUT, dither=Image.Dither.FLOYDSTEINBERG).save(r + "/textures/entities/leviatan_menu.png", optimize=True)
        shutil.copy(os.path.join(MOD, "leviatan_v8_brilho.png"), r + "/textures/entities/leviatan_menu_brilho.png")
        for e in ("malha", "brilho"):
            shutil.copy(os.path.join(MOD, "leviatan_v8." + e), r + "/malhas/leviatan_menu." + e)
    print("faces", len(Q), "pontos", len(V))
