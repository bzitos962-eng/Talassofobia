# previa dos raios da isca: mesmas contas do LuzDaIsca.java, camera a 200 blocos
import numpy as np
from PIL import Image
W, H, F = 960, 540, 540 / 2 / np.tan(np.radians(35))
R, N = 17.3, 320
bola = np.array([0, 0, 200.0])
img = np.zeros((H, W, 3)) + np.array([14, 30, 44])
yy, xx = np.mgrid[0:H, 0:W] + .5


def acaso(i, k):
    v = np.sin(i * 12.9898 + k * 78.233) * 43758.5453
    return v - np.floor(v)


def tela(p):
    return np.array([W / 2 + p[0] * F / p[2], H / 2 - p[1] * F / p[2]])


def tri(ps, fs, cor):
    (x0, y0), (x1, y1), (x2, y2) = ps
    a, b = max(0, int(min(x0, x1, x2))), min(W, int(max(x0, x1, x2)) + 2)
    c, d = max(0, int(min(y0, y1, y2))), min(H, int(max(y0, y1, y2)) + 2)
    ar = (x1 - x0) * (y2 - y0) - (x2 - x0) * (y1 - y0)
    if a >= b or c >= d or abs(ar) < 1e-6:
        return
    X, Y = xx[c:d, a:b], yy[c:d, a:b]
    u = ((X - x0) * (y2 - y0) - (x2 - x0) * (Y - y0)) / ar
    v = ((x1 - x0) * (Y - y0) - (X - x0) * (y1 - y0)) / ar
    f = np.where((u >= 0) & (v >= 0) & (u + v <= 1), fs[0] + (fs[1] - fs[0]) * u + (fs[2] - fs[0]) * v, 0)
    img[c:d, a:b] += f[..., None] * np.array(cor)


for i in range(N):
    h = 1 - 2 * (i + .5) / N
    g = i * 2.399963 + acaso(i, 3) * .5
    q = np.sqrt(1 - h * h)
    d = np.array([np.cos(g) * q, h, np.sin(g) * q])
    comp, larg, forca = 110 + 170 * acaso(i, 1), .55 + .9 * acaso(i, 2), .22 + .5 * acaso(i, 4) ** 2
    ant = None
    for k in range(9):
        t = k / 8
        longe = R * .9 + comp * t * t
        m = bola + d * longe
        l = np.cross(d, m)
        l = l / (np.linalg.norm(l) + 1e-9) * (R * .09 + longe * .022) * larg
        a = forca * (1 - t) ** 1.2
        if ant and m[2] > 2 and ant[0][2] > 2:
            for s in (-1, 1):
                p0, p1, f0, f1 = tela(ant[0]), tela(m), tela(ant[0] + ant[1] * s), tela(m + l * s)
                tri((p0, f0, f1), (ant[2], 0, 0), (25, 115, 255))
                tri((p0, f1, p1), (ant[2], 0, a), (25, 115, 255))
        ant = (m, l, a)
dist = np.hypot(xx - W / 2, yy - H / 2) / F * 200 / R
for raios, fs, cor in (((0, .9), (.45, .9), (70, 165, 255)), ((.9, 2), (.9, .5), (45, 140, 255)), ((2, 5), (.5, .18), (25, 110, 255)), ((5, 13), (.18, 0), (20, 95, 255))):
    k = (dist >= raios[0]) & (dist < raios[1])
    f = np.where(k, fs[0] + (fs[1] - fs[0]) * (dist - raios[0]) / (raios[1] - raios[0]), 0)
    img += f[..., None] * np.array(cor)
Image.fromarray(np.clip(img, 0, 255).astype('uint8')).save(__file__.replace('.py', '.png'))
