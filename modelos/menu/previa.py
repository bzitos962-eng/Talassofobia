"""python -B previa.py pasta_camadas saida.mp4 folha.png [quadros por segundo] : desenha o loop do menu com as MESMAS contas de MenuMar.java"""
import json, math, os, sys
import cv2, numpy as np
import bicho3d
c, mp4, folha = sys.argv[1:4]
FPS = int(sys.argv[4]) if len(sys.argv) > 4 else 15
T, K = 48.0, .5                                                           # segundos do loop; tamanho da previa
ler = lambda n: cv2.imdecode(np.fromfile(os.path.join(c, n), np.uint8), -1).astype(np.float32)
agua, frente, pecas, luz, brilho, bal = (ler(n + ".png") for n in "agua frente pecas luz brilho balanco".split())
cena = json.load(open(os.path.join(c, "cena.json")))
H, W = agua.shape[:2]
h, w = int(H * K), int(W * K)
ms = lambda a: cv2.resize(a, (w, h), interpolation=cv2.INTER_AREA)
agua, frente = ms(agua), ms(frente)
yy, xx = (np.mgrid[0:h, 0:w] / K).astype(np.float32)
peso, fase = cv2.resize(bal[..., 2], (w, h)) / 255, cv2.resize(bal[..., 1], (w, h)) / 255
w4 = luz.shape[1] // 4
luz = [cv2.resize(luz[:, k * w4:(k + 1) * w4], (w, h)) for k in range(4)]
brilho = [ms(np.vstack([brilho[k * 200:(k + 1) * 200], np.zeros((H - 200, W, 3), np.float32)])) for k in range(3)]
S = lambda voltas, f=0.0: math.sin(2 * math.pi * (voltas * t / T + f))
P = 2 * math.pi


def por(img, sp, x, y, larg, alt, forca=1.0):
    """cola um pedaco com transparencia; x, y = canto, em pontos da imagem original"""
    lw, lh = max(1, round(larg * K)), max(1, round(alt * K))
    M = np.float32([[larg * K / sp.shape[1], 0, x * K], [0, alt * K / sp.shape[0], y * K]])
    x0, y0 = int(x * K) - 1, int(y * K) - 1
    M[0, 2] -= x0; M[1, 2] -= y0
    r = cv2.warpAffine(sp, M, (lw + 3, lh + 3), flags=cv2.INTER_AREA)
    a0, b0, a1, b1 = max(0, x0), max(0, y0), min(w, x0 + lw + 3), min(h, y0 + lh + 3)
    if a1 <= a0 or b1 <= b0:
        return
    r = r[b0 - y0:b1 - y0, a0 - x0:a1 - x0]
    a = r[..., 3:] / 255 * forca
    img[b0:b1, a0:a1] = img[b0:b1, a0:a1] * (1 - a) + r[..., :3] * a


def quadro():
    # 1 agua: a superficie ondula mais, o fundo quase nada
    f = np.clip((330 - yy) / 330, 0, 1) ** 1.5
    dx = f * (7 * np.sin(P * (yy / 95 + 6 * t / T)) + 5 * np.sin(P * (xx / 240 - 9 * t / T)))
    dy = f * np.clip(yy / 40, 0, 1) * (4 * np.sin(P * (xx / 170 + 8 * t / T)) + 3 * np.sin(P * (xx / 77 + yy / 60 - 11 * t / T)))
    img = cv2.remap(agua, (xx - dx).astype(np.float32) * K, (yy - dy).astype(np.float32) * K, cv2.INTER_LINEAR, borderMode=cv2.BORDER_REPLICATE)
    # 2 o Leviata em 3D
    img = img.copy()
    bicho3d.bicho(img, (t / T + .30) % 1, K)
    # 3 cardumes
    for g, cx, cy, pw, ph, ox, oy in cena["peixes"]:
        if g == 0:
            q = (t / T + .28) % 1; x = -170 + q * (W + 340) + (ox - 475); y = 190 + 30 * math.sin(P * q) + (oy - 186); d, vb = 1, 48
        else:
            q = (t / T + (.62 if g == 1 else .55)) % 1; x = W + 170 - q * (W + 340) + (ox - (1290 if g == 1 else 1410)) * 1.15; y = (505 if g == 1 else 440) - 60 * q + 18 * math.sin(P * (q + .3 * g)) + (oy - (528 if g == 1 else 462)) * 1.15; d, vb = -1, 60
        fs = (ox * .37 + oy * .11) % 1
        x += 5 * S(5, fs); y += 4 * S(7, fs)
        sp = pecas[cy:cy + ph, cx:cx + pw]
        for k in range(5):                                                # rabo (k = 0) balanca mais
            a = sp[:, int(k * pw / 5):int((k + 1) * pw / 5)]
            v = 2.4 * (1 - k / 4) ** 1.5 * S(vb, fs)
            por(img, a if d > 0 else a[:, ::-1], x + d * (pw * (k + .5) / 5 - pw / 2) - pw / 10, y - ph / 2 + v, pw / 5 + .4, ph)
    # 4 raios de luz e reflexos da superficie (somam)
    for k in range(4):
        img += luz[k] * (.05 + .30 * max(0, S(2 + k % 2, k * .25)) ** 1.5)
    for k in range(3):
        img += brilho[k] * (.55 + .55 * S(10 + 3 * k, k / 3))
    # 5 frente: ruinas paradas, algas balancando
    dx = peso * (11 * np.sin(P * (6 * t / T + fase + yy / 520)) + 3 * np.sin(P * (13 * t / T + fase * 2)))
    r = cv2.remap(frente, (xx - dx).astype(np.float32) * K, yy * K, cv2.INTER_LINEAR, borderMode=cv2.BORDER_REPLICATE)
    a = r[..., 3:] / 255
    img = img * (1 - a) + r[..., :3] * a
    # 6 bolhas e ciscos
    for x, y0, y1, tam, n, at, des, bl in cena["bolhas"]:
        q = (n * t / T + at) % 1
        por(img, pecas[220:252, 4 + 36 * des:36 + 36 * des], x + bl * math.sin(P * (q * 3 + at)) - tam * (.7 + .5 * q), y0 + (y1 - y0) * q, 2 * tam * (.7 + .5 * q), 2 * tam * (.7 + .5 * q), .8 * min(1, q * 8, (1 - q) * 5))
    for x, y, tam, at, br in cena["neve"]:
        q = (t / T + at) % 1
        por(img, pecas[220:252, 40:72], (x + 60 * q + 9 * S(3, at)) % W, y + 46 * q, tam * 2, tam * 2, br * math.sin(math.pi * q))
    return np.clip(img, 0, 255).astype(np.uint8)


t = 0.0
a = quadro(); t = T
b = quadro()
print("emenda do loop: diferenca maxima", int(np.abs(a.astype(int) - b).max()))
fs = []
for k in range(6):
    t = T * k / 6
    fs.append(quadro())
cv2.imencode(".png", np.vstack([np.hstack(fs[i:i + 2]) for i in (0, 2, 4)]))[1].tofile(folha)
if FPS:
    import imageio_ffmpeg, subprocess
    pr = subprocess.Popen([imageio_ffmpeg.get_ffmpeg_exe(), "-y", "-loglevel", "error", "-f", "rawvideo", "-pix_fmt", "bgr24", "-s", f"{w - w % 2}x{h - h % 2}", "-r", str(FPS), "-i", "-", "-c:v", "libx264", "-crf", "20", "-pix_fmt", "yuv420p", "-movflags", "+faststart", mp4], stdin=subprocess.PIPE)
    pt, de = map(int, os.environ.get("PARTE", "0/1").split("/"))          # PARTE=2/5 grava so um pedaco, para rodar varios juntos
    for i in range(int(T * FPS * pt / de), int(T * FPS * (pt + 1) / de)):
        t = i / FPS
        pr.stdin.write(quadro()[:h - h % 2, :w - w % 2].tobytes())
    pr.stdin.close(); pr.wait()
    print("VIDEO", os.path.getsize(mp4) // 1024, "KB")
