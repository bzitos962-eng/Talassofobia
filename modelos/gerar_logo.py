import sys, glob, os
import numpy as np
from PIL import Image, ImageFilter
s, o = sys.argv[1:3]
def logo(nome, foto, caixa):
    im = Image.open(f"{s}/{foto}.png").convert("RGB"); k = im.width / 380; print(nome, im.size)
    im = im.crop([int(c * k) for c in caixa]).resize((1024, 1024), Image.LANCZOS)
    a = np.asarray(im).astype(float) / 255
    fundo = np.array([1, 33, 56]) / 255
    h, w = a.shape[:2]; y, x = np.mgrid[0:h, 0:w] / h
    dist = np.abs(a - fundo).max(2); m = np.clip((dist - 0.02) / 0.06, 0, 1)
    m = np.asarray(Image.fromarray((m * 255).astype("uint8")).filter(ImageFilter.MedianFilter(5)).filter(ImageFilter.GaussianBlur(0.8))).astype(float)[..., None] / 255
    b = np.clip(a * 1.5, 0, 1) ** 0.86                                              # so clareia e da contraste: o bicho e o do jogo
    luz = np.clip(1 - np.hypot(x - 0.55, y + 0.05) / 1.15, 0, 1)[..., None] ** 1.5
    f = np.array([0.0, 0.025, 0.05]) + luz * np.array([0.05, 0.42, 0.55])           # agua clara em cima, preta embaixo
    r = f * (1 - m) + b * m
    r *= (1 - 0.55 * np.clip((y - 0.72) / 0.28, 0, 1))[..., None]
    Image.fromarray((np.clip(r, 0, 1) * 255).astype("uint8")).save(f"{o}/{nome}.png")
logo("logo-1-cabeca", "l_16a", (35, 115, 295, 375))
logo("logo-2-de-perto", "l_17a", (0, 25, 345, 370))
logo("logo-3-de-frente", "l_11a", (55, 80, 305, 330))
im = Image.new("RGB", (1500, 640))
for i, a in enumerate(sorted(glob.glob(o + "/logo-*.png"))):
    q = Image.open(a); im.paste(q.resize((490, 490)), (i * 500, 0)); im.paste(q.resize((128, 128), Image.LANCZOS), (i * 500, 500)); im.paste(q.resize((64, 64), Image.LANCZOS), (i * 500 + 150, 500))
im.save(s.replace("/copia/run/screenshots", "") + "/logos.png")