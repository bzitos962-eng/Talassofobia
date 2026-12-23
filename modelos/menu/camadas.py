"""python -B camadas.py original.png pasta_saida [folha.png] : separa a imagem do menu em camadas para animar (MenuMar.java e previa.py usam os mesmos arquivos)
agua.png (so a agua, sem bicho, peixes, bolhas e pedras) | frente.png (ruinas, pedras e algas, com transparencia) | pecas.png (peixes e bolhas) | bicho.png
luz.png (4 desenhos dos raios, lado a lado) | brilho.png (3 grupos de reflexos da superficie) | balanco.png (quanto cada ponto da frente balanca) | cena.json"""
import json, os, sys
import cv2, numpy as np
arq, sai = sys.argv[1:3]
os.makedirs(sai, exist_ok=True)


def ler(p):
    return cv2.imdecode(np.fromfile(p, np.uint8), -1)                     # o caminho tem acento


def gravar(n, a):
    cv2.imencode(".png", a, [cv2.IMWRITE_PNG_COMPRESSION, 9])[1].tofile(os.path.join(sai, n))


I = ler(arq)[..., :3].astype(np.float32)                                  # BGR
H, W = I.shape[:2]
rng = np.random.default_rng(5)
yy, xx = np.mgrid[0:H, 0:W].astype(np.float32)
G = lambda a, s: cv2.GaussianBlur(a, (0, 0), s)


def preencher(img, bom):
    """preenche o que nao e bom com a cor suave do que esta em volta (piramide)"""
    p = [(img * bom[..., None], bom.astype(np.float32))]
    while min(p[-1][1].shape) > 3:
        a, b = p[-1]
        t = (max(1, a.shape[1] // 2), max(1, a.shape[0] // 2))
        a, b = cv2.resize(a, t, interpolation=cv2.INTER_AREA), cv2.resize(b, t, interpolation=cv2.INTER_AREA)
        k = np.where(b > 0, np.minimum(1, b * 4) / np.maximum(b, 1e-6), 0)  # ponto com pouca informacao ja vale bastante no nivel de cima
        p.append((a * k[..., None], b * k))
    r = p[-1][0] / np.maximum(p[-1][1], 1e-6)[..., None]
    for a, b in p[-2::-1]:
        r = cv2.resize(r, (a.shape[1], a.shape[0]), interpolation=cv2.INTER_LINEAR)
        r = a + r * (1 - np.clip(b, 0, 1)[..., None])
    return r


# ---- frente: mais escura que a agua da mesma altura, ou verde
B, V = I[..., 0], I[..., 1]
meio = np.array([np.median(B[y, 640:1400]) for y in range(H)], np.float32)
meio = np.convolve(np.pad(meio, 20, "edge"), np.ones(41) / 41, "valid").astype(np.float32)
agua_b = meio[:, None] * (1 - .42 * np.clip(np.abs(xx - 870) / 870, 0, 1) ** 1.6)     # a agua escurece para os lados
verde = np.clip((V - .74 * B - 3) / 8, 0, 1) * (yy > 60) * (V > 14)
raz = V / np.maximum(B, 1)
longe = ((raz - cv2.medianBlur(np.clip(raz * 180, 0, 255).astype(np.uint8), 81) / 180.) > .035) & (V > 12)      # algas ja meio apagadas pela agua
for x0, y0, x1, y1 in ((490, 335, 616, 660), (1165, 575, 1245, 760), (1558, 80, 1672, 300)):
    verde[y0:y1, x0:x1] = np.maximum(verde, G(longe.astype(np.float32), 1) > .45)[y0:y1, x0:x1]
corte = np.where((xx < 492) & (yy > 280), .80, .70)
escuro = np.clip((corte * agua_b - B) / (.10 * agua_b), 0, 1)
lado = (xx < 500) | (xx > 1480) | (yy > 560)
f = np.maximum(escuro, verde) * np.maximum(lado, verde > .3)
f[:85] = 0
f[:136, :1550] = 0                                                        # sombras da superficie nao sao pedra
f[:295, 1480:] = np.where(verde[:295, 1480:] > .3, f[:295, 1480:], 0)
f[80:300, 1558:] = np.maximum(f[80:300, 1558:], (escuro * (yy > 88))[80:300, 1558:] * (G(longe.astype(np.float32), 5) > .15)[80:300, 1558:])
f[130:240, 370:580] = 0                                                   # cardume
m = cv2.morphologyEx((f > .5).astype(np.uint8), cv2.MORPH_CLOSE, np.ones((5, 5), np.uint8))
n, rot, est, _ = cv2.connectedComponentsWithStats(m, connectivity=8)
for k in range(1, n):
    if est[k, 4] < 260:
        m[rot == k] = 0
n, rot, est, _ = cv2.connectedComponentsWithStats(1 - m, connectivity=4)  # buracos pequenos dentro das pedras somem; as janelas ficam
for k in range(1, n):
    if est[k, 4] < 700:
        m[rot == k] = 1
frente = np.maximum(G(m.astype(np.float32), .8), np.clip((yy - np.interp(xx, [380, 560, 1440, 1540], [500, 600, 600, 540])) / 110, 0, 1))     # embaixo, na neblina, a frente vira a imagem inteira aos poucos

# ---- peixes e bolhas
med = cv2.medianBlur(B.astype(np.uint8), 41).astype(np.float32)
zona = np.zeros((H, W), np.uint8)
for x0, y0, x1, y1 in ((376, 138, 574, 234), (1208, 430, 1470, 568)):
    zona[y0:y1, x0:x1] = 1
px = cv2.morphologyEx(((med - B > 9) & (zona > 0)).astype(np.uint8), cv2.MORPH_CLOSE, np.ones((3, 3), np.uint8))
n, rotp, estp, _ = cv2.connectedComponentsWithStats(px, connectivity=8)
peixes = [k for k in range(1, n) if estp[k, 4] > 60 and (V / B)[rotp == k].mean() < .60]
mp = np.isin(rotp, peixes).astype(np.uint8)
bolha = ((B - med > 7) & (yy > 45) & (m == 0)).astype(np.uint8)
bolha[:175, 200:1500] = 0
bicho = np.zeros((H, W), np.uint8)
cv2.fillPoly(bicho, [np.array([(836, 330), (900, 296), (1100, 262), (1250, 212), (1392, 208), (1470, 300), (1478, 430), (1440, 600), (1130, 610), (1010, 470), (850, 420)])], 1)
q7 = np.ones((7, 7), np.uint8)
bom = 1 - np.clip(cv2.dilate(m, np.ones((15, 15), np.uint8)) + cv2.dilate(mp, q7) + cv2.dilate(bolha, q7) + bicho, 0, 1).astype(np.float32)
bom *= yy <= 640
agua = G(preencher(I, bom), 5)
borda = np.clip(G(bom, 5) * 2 - 1, 0, 1)[..., None]                       # a emenda some aos poucos, por dentro do que e bom
agua = I * borda + (agua + G(rng.normal(0, 1, (H, W)).astype(np.float32), 1.2)[..., None] * 1.5) * (1 - borda)
agua = np.clip(agua, 0, 255)
gravar("agua.png", agua.astype(np.uint8))
fixas = ((B - med > 14) & (yy > 560) & (xx > 940) & (xx < 1030)).astype(np.uint8)
lim = cv2.inpaint(I.astype(np.uint8), cv2.dilate(fixas, np.ones((5, 5), np.uint8)), 4, cv2.INPAINT_TELEA)
fr = np.dstack([lim, (np.clip(frente, 0, 1) * 255).astype(np.uint8)])
gravar("frente.png", fr)

# ---- pecas: um atlas com cada peixe (olhando para a direita) e as bolhas
at = np.zeros((256, 512, 4), np.uint8)
cena = {"peixes": [], "bolhas": [], "neve": []}
cx = cy = alt = 0
for k in peixes:
    x, y, w, h = estp[k][:4] + [-3, -3, 6, 6]
    a = G((rotp[y:y + h, x:x + w] == k).astype(np.float32), .7)
    c = np.dstack([lim[y:y + h, x:x + w], np.clip((a - .4) * 2.2, 0, 1) * 235]).astype(np.uint8)
    grupo = 0 if x < 700 else 1 if y > 495 else 2
    if grupo:
        c = c[:, ::-1]
    if cx + w > 512:
        cx, cy, alt = 0, cy + alt + 1, 0
    at[cy:cy + h, cx:cx + w] = c
    cena["peixes"].append([grupo, int(cx), int(cy), int(w), int(h), int(x + w / 2), int(y + h / 2)])
    cx += w + 1
    alt = max(alt, h)
yb, xb = np.mgrid[0:32, 0:32]
for k, (r, esp) in enumerate(((13, 3.2), (9, 5), (15, 1.9))):            # tres bolhas de 32: anel, cheia, anel fino
    q = np.hypot(yb - 15.5, xb - 15.5)
    a = np.exp(-((q - r + 2) / esp) ** 2) * (q < r + 2) + .14 * (q < r) + .9 * np.exp(-((xb - 11) ** 2 + (yb - 10) ** 2) / 9)
    at[220:252, 4 + 36 * k:36 + 36 * k] = np.dstack([np.full((32, 32), v) for v in (255, 226, 176)] + [np.clip(a, 0, 1) * 255]).astype(np.uint8)
gravar("pecas.png", at)

# ---- bicho: silhueta comprida, cabeca para a esquerda, dorso com serrilha e barriga que some no escuro
bw, bh = 1024, 360
u = np.linspace(0, 1, bw)
corpo = np.interp(u, [0, .012, .05, .14, .30, .45, .62, .78, .90, .955, 1], [0, .34, .60, .86, .98, .88, .66, .42, .22, .12, .05])
eixo = 165 - 10 * np.sin(u * 3)
cima, baixo = eixo - 60 * corpo, eixo + 74 * corpo * np.interp(u, [0, .1, .3, 1], [.7, .95, 1, .8])
cima = cima - (2.5 + 2 * np.sin(u * 23)) * np.abs(((u * 31 + .4 * np.sin(u * 17)) % 1) - .5) * 2 * np.interp(u, [0, .3, .45, .85, .95], [0, 0, 1, 1, 0])
yb, xb = np.mgrid[0:bh, 0:bw].astype(np.float32)


def forma(pts):
    t = np.zeros((bh, bw), np.uint8)
    cv2.fillPoly(t, [np.array(pts)], 1)
    return t.astype(np.float32)


s = ((yb > cima) & (yb < baixo)).astype(np.float32)
for pts in ([(985, 172), (1022, 60), (1000, 52), (950, 128), (930, 168)], [(985, 172), (1016, 262), (994, 268), (948, 206), (930, 172)],
            [(235, 215), (310, 222), (400, 318), (378, 330), (290, 285)], [(560, 112), (668, 122), (690, 84), (664, 84)], [(690, 188), (735, 182), (770, 222), (756, 228)]):
    s = np.maximum(s, forma(pts))
s = np.clip(G(s * (1 - forma([(0, 180), (120, 196), (5, 189)])), 2.2), 0, 1) * np.interp(yb, [40, 170, 300, 345], [1, .92, .55, .4])
b = np.dstack([np.full((bh, bw), v) for v in (44, 19, 3)] + [s * 255]).astype(np.uint8)
gravar("bicho.png", b)

# ---- raios de luz: saem do brilho da superficie; quatro desenhos que se alternam
h4, w4 = H // 4, W // 4
ya, xa = np.mgrid[0:h4, 0:w4].astype(np.float32) * 4
ang, dist = np.arctan2(xa - 870, ya + 150), np.hypot(xa - 870, ya + 150)
luz = np.zeros((h4, w4 * 4), np.float32)
for k in range(4):
    r = np.zeros_like(ang)
    for _ in range(11):
        c, l = rng.uniform(-1.02, 1.02), rng.uniform(.016, .055)
        r += np.exp(-((ang - c) / l) ** 2) * rng.uniform(.4, 1) * np.exp(-(c / .75) ** 2)
    r *= np.clip((ya - 20) / 110, 0, 1) * np.exp(-np.maximum(dist - 260, 0) / 235)
    luz[:, k * w4:(k + 1) * w4] = np.clip(G(r.astype(np.float32), 1.2) * 190, 0, 255)
gravar("luz.png", np.dstack([luz, luz * .8, luz * .42]).astype(np.uint8))

# ---- reflexos da superficie, em tres grupos que piscam fora de hora
hs = 200
sup = np.clip(I[:hs] - G(I[:hs], 14), 0, 255) * 1.5 * np.clip((hs - yy[:hs]) / 70, 0, 1)[..., None]
e = np.exp(3.2 * np.array([G(cv2.resize(rng.normal(0, 1, (hs // 8, W // 22)).astype(np.float32), (W, hs), interpolation=cv2.INTER_CUBIC), 3) for _ in range(3)]))
e /= e.sum(0)
gravar("brilho.png", np.clip(np.vstack([sup * e[k][..., None] for k in range(3)]), 0, 255).astype(np.uint8))

# ---- balanco das algas: 0 no pe, 1 na ponta; vermelho = quanto, verde = hora de cada uma
NX, NY = 128, 72
mv = cv2.morphologyEx((verde * (m > 0) > .4).astype(np.uint8), cv2.MORPH_CLOSE, np.ones((13, 9), np.uint8))
n, rot, est, _ = cv2.connectedComponentsWithStats(mv, connectivity=8)
peso, fase, soma = np.zeros((H, W), np.float32), np.zeros((H, W), np.float32), np.full((H, W), 1e-4, np.float32)
for k in range(1, n):
    x, y, w, h, a = est[k]
    if a < 300 or h < 40:
        continue
    z = (rot == k).astype(np.float32)
    peso += z * np.clip((y + h - yy) / h, 0, 1) ** 1.25 * min(1, h / 170)
    z = G(cv2.dilate(z, np.ones((9, 9), np.uint8)), 6)
    fase += z * ((x * .0123) % 1)
    soma += z
peso = G(cv2.dilate(peso, np.ones((9, 9), np.uint8)), 7)
gx = np.tile(np.linspace(0, W - 1, NX + 1, dtype=np.float32), (NY + 1, 1))
gy = np.tile(np.linspace(0, H - 1, NY + 1, dtype=np.float32)[:, None], (1, NX + 1))
pt = lambda a: np.clip(cv2.remap(a.astype(np.float32), gx, gy, cv2.INTER_LINEAR), 0, 1) * 255
gravar("balanco.png", np.dstack([np.zeros((NY + 1, NX + 1)), pt(fase / soma), pt(peso)]).astype(np.uint8))

# ---- bolhas: colunas onde ja havia bolhas; [x, y de baixo, y de cima, tamanho, voltas no loop, atraso, desenho, balanco]
for x, y0, y1, qtd in ((985, 860, 480, 16), (1000, 780, 330, 7), (700, 560, 180, 8), (612, 400, 250, 5), (1212, 580, 400, 6), (1432, 380, 150, 9),
                       (1476, 400, 240, 6), (176, 160, 40, 6), (1128, 640, 520, 5), (668, 560, 200, 5), (1330, 900, 560, 6)):
    voltas = int(rng.choice([3, 4, 5]))
    for k in range(qtd):
        cena["bolhas"].append([round(float(x + rng.normal(0, 6)), 1), y0, y1, round(float(rng.choice([2.6, 3.4, 4.5, 6, 8.5], p=[.3, .3, .2, .13, .07])), 1),
                               voltas, round((k + float(rng.uniform(0, .7))) / qtd, 3), int(rng.integers(0, 3)), round(float(rng.uniform(2, 6)), 1)])
for k in range(70):                                                       # ciscos na agua: [x, y, tamanho, atraso, brilho]
    cena["neve"].append([int(rng.uniform(0, W)), int(rng.uniform(150, 900)), round(float(rng.uniform(1.2, 2.8)), 1), round(float(rng.uniform(0, 1)), 3), round(float(rng.uniform(.12, .4)), 2)])
json.dump(cena, open(os.path.join(sai, "cena.json"), "w"), separators=(",", ":"))
print("peixes", len(peixes), "bolhas", len(cena["bolhas"]), {f: os.path.getsize(os.path.join(sai, f)) // 1024 for f in os.listdir(sai)})
if len(sys.argv) > 3:                                                     # folha para conferir as camadas
    x = np.tile(np.array([90, 30, 200], np.float32), (H, W, 1))
    al, aa, ab = fr[..., 3:] / 255., at[..., 3:] / 255., b[..., 3:] / 255.
    folha = np.vstack([np.hstack([agua * 1.6, fr[..., :3] * al * 1.4 + x * (1 - al)]),
                       np.hstack([cv2.resize(at[..., :3] * aa * 2 + 90 * (1 - aa), (W, 836)), cv2.resize(b[..., :3] * ab + 130 * (1 - ab), (W, 836))])])
    cv2.imencode(".png", cv2.resize(np.clip(folha, 0, 255).astype(np.uint8), (1800, 957), interpolation=cv2.INTER_AREA))[1].tofile(sys.argv[3])
