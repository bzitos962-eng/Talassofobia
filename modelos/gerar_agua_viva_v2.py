"""Agua-viva v2: malha lisa, 1000 blocos com os tentaculos, que saem para tras (o mar so tem uns 310 de fundo).
Pedido de 2026-12-22: bem maior e com muito mais tentaculos, que podem ser simples."""
import math
import numpy as np
from malha import Malha, curva, fbm, mix, noise, relevo, tubo

m = Malha("agua_viva_v2", ["corpo", "sino"], 2048, 4096)
rng = np.random.default_rng(5)
R, H, INC = 58, 50, math.radians(28)                         # raio e altura do sino; quanto o topo aponta para cima
EY, EZ = np.array([0, math.sin(INC), -math.cos(INC)]), np.array([0, math.cos(INC), math.sin(INC)])
EX = np.array([1.0, 0, 0])
CEN = np.array([0, 60.0, 0])
GLOW = (150, 246, 240)
mundo = lambda x, y, z: CEN + np.asarray(x)[..., None] * EX + np.asarray(y)[..., None] * EY + np.asarray(z)[..., None] * EZ
SINO = lambda T: (np.ones(T.shape), np.ones(T.shape), 0 * T)

N, L = 96, 30
gomo = lambda A, s: 1 + .035 * np.cos(A * 32) * np.clip(s * 1.4 - .3, 0, 1)


def cupula(rad, hei, fim, linhas, k=1.0):
    S, A = np.meshgrid(np.linspace(0, 1, linhas), np.linspace(0, 2 * np.pi, N + 1), indexing="ij")
    r = rad * np.sin(fim * S) ** .9 * gomo(A, S) * k
    y = hei * np.cos(fim * S) - 5 * np.clip(S - .9, 0, 1) * 10 * .5 * (1 - np.cos(A * 32)) * .5
    return S, A, r, y


# ------------------------------------------------------------ tentaculos da borda: 190 fios
def c_tent(x, y, z, u, v):
    c = mix((196, 112, 128), (112, 150, 190), v * 1.2)
    conta = np.clip(1 - np.abs((v * 90) % 1 - .5) / .2, 0, 1)
    c = mix(c, (236, 226, 226), conta * .5)
    return mix(c, GLOW, np.clip(1 - np.abs((v * 9) % 1 - .5) / .05, 0, 1) * .9 + np.clip((v - .97) * 40, 0, 1))


FIM = math.pi * .54
RB, YB = R * math.sin(FIM) ** .9, H * math.cos(FIM)
for i in range(190):
    a = 2 * math.pi * (i + rng.uniform(-.3, .3)) / 190
    comp = rng.uniform(210, 445) if i % 3 else rng.uniform(120, 230)
    t = np.linspace(0, 1, 30) ** 1.15
    p0 = mundo(np.array(RB * .985 * math.sin(a)), np.array(YB - 2.0), np.array(RB * .985 * math.cos(a)))
    rad = math.sin(a) * EX + math.cos(a) * EZ
    solto = rng.uniform(.1, .5) * rad + np.array([rng.uniform(-.1, .1), rng.uniform(-.16, .02), 0])
    f0 = rng.uniform(0, 6.28)
    pts = p0 + (t * comp)[:, None] * np.array([0, 0, 1.0]) + (28 * np.sin(t * 2.2))[:, None] * solto * 2 - (12 * np.minimum(1, t * 9) ** .7 * (1 - t))[:, None] * EY * .5
    pts[:, 0] += 5 * t * np.sin(t * 8 + f0)
    pts[:, 1] += 5 * t * np.cos(t * 7 + f0)
    P = tubo(pts, (1.15 if i % 3 else .8) * (1 - t) ** .5 + .22, 3)
    S = np.broadcast_to(t[:, None], P.shape[:2])
    m.grade(P, c_tent, (16, 1024), SINO(S), onda=(15 * S ** 1.2 * comp / 330, S * comp * .034 + f0 * .35 + a), chave="tent")


# ------------------------------------------------------------ bracos franzidos do meio: 14
def c_braco(x, y, z, u, v):
    q = np.abs(u - .5) * 2
    n = noise(v * 60, u * 5, 3)
    c = mix((236, 182, 160), (160, 78, 92), .5 + .5 * np.sin(v * 260 + 6 * n) * .8)
    c = mix(c, (250, 232, 214), np.clip(q - .7, 0, 1) * 2.6)
    c = mix(c, (120, 140, 184), v * .6)
    return relevo(c, np.sin(v * 260 + 6 * n) * 1.5 + fbm(v * 90, u * 9, 2) * 3, .25)


for i in range(14):
    a = 2 * math.pi * i / 14 + .2
    r0 = 9 if i % 2 else 16
    comp = rng.uniform(200, 330)
    T, U = np.meshgrid(np.linspace(0, 1, 64), np.linspace(-1, 1, 7), indexing="ij")
    for cruz in range(2):
        larg = (15 * (1 - T) ** .5 * np.clip(.35 + T * 6, 0, 1) + .4) * (.7 + .5 * noise(T * 22, i, cruz + .5))
        giro = a + cruz * math.pi / 2 + T * 3
        franja = np.abs(U) ** 1.5 * 4.5 * np.sin(T * comp * .42 + U * 1.5 + i) * (1 - T * .6)
        x = r0 * math.sin(a) * (1 + 1.4 * T) + U * larg * np.cos(giro) - franja * np.sin(giro)
        w = r0 * math.cos(a) * (1 + 1.4 * T) + U * larg * np.sin(giro) + franja * np.cos(giro)
        p = CEN + np.stack([x, w * math.cos(INC) * (1 - T) + w * T, w * math.sin(INC) * (1 - T)], -1) + EY * 12 * (1 - np.clip(T * 6, 0, 1))[..., None]
        p[..., 2] += T * comp
        p[..., 1] -= 14 * np.sin(T * 1.5)
        m.grade(p, c_braco, (64, 1024), (0 * T, 0 * T, 0 * T), onda=(17 * T ** 1.2, T * comp * .034 + i), chave="braco")

# ------------------------------------------------------------ orgaos brilhando por dentro
def c_org(x, y, z, u, v):
    n = fbm(u * 14, v * 9, 1)
    dobra = np.abs(((n * 7) % 1) - .5) * 2
    return relevo(mix(mix((255, 170, 110), (170, 66, 82), dobra), GLOW, np.clip(.45 - n, 0, 1) * 2), dobra * 3, .2)


for i in range(8):
    a = 2 * math.pi * i / 8
    K, A = np.meshgrid(np.linspace(0, np.pi, 11), np.linspace(0, 2 * np.pi, 15), indexing="ij")
    x, y, z = 11 * np.sin(K) * np.cos(A), 6.5 * np.cos(K), 7 * np.sin(K) * np.sin(A)
    z = z + 21
    m.grade(mundo(x * math.cos(a) + z * math.sin(a), y + 17 + 2 * np.sin(A * 3), z * math.cos(a) - x * math.sin(a)), c_org, (256, 128), SINO(K), chave="orgao")


# ------------------------------------------------------------ sino: por dentro e por fora
def c_dentro(x, y, z, u, v):
    anel = .5 + .5 * np.sin(v * 95 + 3 * fbm(u * 20, v * 5, 1))
    c = mix((184, 104, 108), (82, 42, 66), v * .8)
    c = mix(c, (224, 166, 156), anel * .3)
    c = mix(c, (62, 26, 42), np.clip(1 - np.abs((u * 32) % 1 - .5) / .07, 0, 1) * .6)
    return relevo(c, anel * 2, .25)


S, A, r, y = cupula(R * .9, H * .8, math.pi * .52, 14)
m.grade(mundo(r * np.sin(A), y - 1, r * np.cos(A)), c_dentro, (1024, 384), SINO(S), .8)


def c_fora(x, y, z, u, v):
    an = u * 2 * np.pi
    X, Y = np.sin(an) * v * 6, np.cos(an) * v * 6
    n = fbm(X * 1.4, Y * 1.4, 3)
    c = mix((170, 200, 222), (84, 100, 150), v + (n - .5) * 1.1)
    k = np.abs((u * 16) % 1 - .5)
    vw = np.clip((v - .28) * .42, 0, 1) * (1 + .35 * (noise(u * 60, v * 9, 1) - .5))
    faixa = np.clip(1 - np.abs(k - vw) / (.03 + .05 * v), 0, 1) * (v > .28)
    c = mix(c, (140, 40, 54), faixa * .85)
    c = mix(c, (170, 88, 84), np.where((v > .28) & (k < vw), .35, 0))
    c = mix(c, (140, 56, 66), np.clip(1 - np.abs(v - .16) / .09, 0, 1) * .5)
    veia = np.abs(noise(u * 130, v * 12, 7) - .5)
    c = mix(c, (218, 236, 242), np.clip(1 - veia / .05, 0, 1) * .4 * np.clip(v * 3, 0, 1))
    ver = noise(X * 9, Y * 9, 4)
    c = mix(c, (232, 232, 220), np.clip((ver - .74) * 8, 0, 1) * .6)
    c = mix(c, GLOW, np.clip((v - .93) * 14, 0, 1) * .9)
    c = mix(c, GLOW, np.clip(1 - np.hypot(((u * 64) % 1 - .5) * 1.0, (v - .9) * 30) / .3, 0, 1))
    return relevo(c, np.clip((ver - .74) * 8, 0, 1) * 2 + n * 4 - np.clip(1 - veia / .05, 0, 1), .25)


S, A, r, y = cupula(R, H, FIM, L)
m.grade(mundo(r * np.sin(A), y, r * np.cos(A)), c_fora, (2048, 1024), SINO(S), .62 + .3 * S)
m.salvar()