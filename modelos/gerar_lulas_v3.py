"""Lulas v3 em malha lisa: lula_v3 (1000 blocos) e lula_gigante_v2 (1500 blocos, escura, com pontos de luz).
Pedido de 2026-12-22: bem maiores e com muito mais tentaculos. Os bracos vao na frente (-Z), a cauda fica atras."""
import math, sys
import numpy as np
from malha import Malha, curva, fbm, mix, noise, relevo, tubo

CY = 60
GLOW = (140, 236, 255)


def gerar(nome, gig, semente):
    m = Malha(nome, ["corpo", "manto"], 2048, 4096)
    rng = np.random.default_rng(semente)
    ESC, MED, CLA = ((26, 12, 22), (74, 28, 42), (128, 78, 84)) if gig else ((70, 16, 22), (152, 46, 42), (222, 128, 104))
    ventosas = [(rng.uniform(0, 1), rng.uniform(.05, .8), rng.uniform(1.4, 3.6)) for _ in range(26)]

    def pele(x, y, z):
        n = fbm(x * .06, y * .06, z * .045)
        c = mix(ESC, MED, n * 1.8 - .3)
        c = mix(c, CLA, np.clip((CY - 6 - y) / 40, 0, 1) * .8 + (n - .6))
        k = noise(x * .8, y * .8, z * .8)
        c = mix(c, (36, 6, 14), (k - .6) * 2.2)
        c = mix(c, (240, 160, 134) if not gig else (150, 96, 104), (.3 - k) * 1.8)
        r = np.abs(noise(x * .1 + 4, y * .1, z * .2) - .5)
        c = mix(c, (236, 204, 192), np.clip(1 - r / .014, 0, 1) * .4)
        return c, k * 1.4 + n * 4 - np.clip(1 - r / .014, 0, 1) * 2

    def c_manto(x, y, z, u, v):
        c, h = pele(x, y, z)
        for a, b, r in ventosas:                              # marcas de cachalote
            d = np.hypot(((u - a + .5) % 1 - .5) * 190, (v - b) * 190)
            c = mix(c, (214, 176, 166), np.clip(1 - np.abs(d - r) / .5, 0, 1) * .55)
        c = mix(c, (20, 6, 12), np.clip(1 - v * 24, 0, 1) * .8)
        if gig:
            d = np.hypot((u * 24) % 1 - .5, ((v * 22 + .5 * np.floor(u * 24)) % 1 - .5) * 1.2)
            c = mix(c, (24, 92, 120), np.clip(1 - d / .34, 0, 1) * .8)
            c = mix(c, GLOW, np.clip(1.5 - d / .1, 0, 1))
        return relevo(c, h, .28)

    # manto
    Z, G = np.meshgrid(np.concatenate([[-3, -4, -2], np.linspace(1, 190, 60)]), np.linspace(0, 2 * np.pi, 41), indexing="ij")
    r = curva([(-4, 25), (6, 28), (45, 31), (95, 27), (145, 15), (180, 4.5), (190, .3)], Z)
    r[0] *= .72
    r = r * (1 + .04 * (fbm(np.sin(G) * 2, np.cos(G) * 2, Z * .03) - .5) * 2)
    uns = lambda T: (0 * T + 1, 0 * T + 1, 0 * T)
    m.grade(np.stack([np.sin(G) * r, CY + np.cos(G) * r * .93, Z], -1), c_manto, (1024, 1024), uns(Z))

    # nadadeiras da cauda, largas e onduladas
    def c_nad(x, y, z, u, v):
        c, h = pele(x, y, z)
        rr = np.sin(v * 150 + 3 * noise(v * 9, u * 3, 1))
        c = mix(c, (50, 12, 22), np.clip(rr, 0, 1) * .35)
        c = mix(c, CLA, np.clip(u - .75, 0, 1) * 2.4)
        return relevo(c, h + rr * 1.5, .25)
    S, C = np.meshgrid(np.linspace(0, 1, 16), np.linspace(0, 1, 34), indexing="ij")
    fr, tr = 92 + 32 * S ** 1.6 - 9 * np.sin(np.pi * S), 188 - 36 * S ** 1.4 + 6 * np.sin(np.pi * S)
    for s in (1, -1):
        for cima in (1, -1):
            esp = (3.2 * (1 - S) ** 1.3 * np.sin(np.pi * np.clip(C, .02, .98)) + .15) * cima
            P = np.stack([s * (2 + 64 * S), CY + esp + 3 * np.sin(C * 9) * S, fr + (tr - fr) * C], -1)
            m.grade(np.swapaxes(P, 0, 1), c_nad, (512, 512), uns(S.T), onda=((9 * S ** 1.4).T, (C * 5).T), chave="nad", vira=s * cima > 0)

    # cabeca
    Z, G = np.meshgrid(np.linspace(8, -40, 26), np.linspace(0, 2 * np.pi, 37), indexing="ij")
    r = curva([(-40, 9), (-32, 17), (-18, 22), (-4, 21), (8, 18)], Z) * (1 + .1 * np.abs(np.sin(G)) ** 4 * np.exp(-((Z + 17) / 9) ** 2) * 2)
    z0 = lambda T: (0 * T, 0 * T, 0 * T)

    def c_cab(x, y, z, u, v):
        c, h = pele(x, y, z)
        d = np.hypot(y - CY - 1, z + 17)
        an = np.clip(np.sin(d * 1.9), 0, 1) * (np.abs(x) > 8) * (d < 19) * (d > 10)
        c = mix(c, (16, 5, 10), np.where(np.abs(x) > 8, np.clip(1 - (d - 9) / 5, 0, 1), 0) + an * .35)
        return relevo(c, h - an * 2, .28)
    m.grade(np.stack([np.sin(G) * r, CY + np.cos(G) * r * .95, Z], -1), c_cab, (1024, 512), z0(Z), vira=True)

    def c_olho(x, y, z, u, v):
        a = u * 2 * np.pi
        px, py = np.cos(a) * v, np.sin(a) * v
        iris = mix((255, 226, 140), (150, 74, 22), v * 1.5) if not gig else mix((190, 246, 255), (26, 84, 110), v * 1.5)
        c = mix(iris, (40, 20, 10), np.clip(noise(np.cos(a) * 11, np.sin(a) * 11, v * 3) - .5, 0, 1) * 1.4)
        c = mix(c, (228, 214, 200), (v - .62) * 7)
        c = mix(c, (30, 8, 14), (v - .84) * 8)
        c = np.where(((np.abs(py + .05 * np.cos(px * 9)) < .15) & (np.abs(px) < .5) | (np.hypot(px, py) < .24))[..., None], (2, 2, 4), c)
        return mix(c, (255, 255, 255), np.clip(1.6 - np.hypot(px + .24, py - .26) / .08, 0, 1))
    for s in (1, -1):
        K, A = np.meshgrid(np.linspace(.001, 1.65, 14), np.linspace(0, 2 * np.pi, 29), indexing="ij")
        ro = 11.5 if gig else 10
        P = np.stack([s * (18.5 + ro * .82 * np.cos(K)), CY + 1 + ro * np.sin(K) * np.sin(A), -17 - ro * np.sin(K) * np.cos(A)], -1)
        m.grade(P, c_olho, (512, 256), z0(K), chave="olho", vira=s < 0)

    # sifao e bico
    def c_liso(x, y, z, u, v):
        c, h = pele(x, y, z)
        return relevo(mix(mix(c, CLA, .4), (18, 6, 10), np.clip((v - .9) * 10, 0, 1)), h, .28)
    P = tubo([(0, CY - 17, 12), (0, CY - 21, 0), (0, CY - 24, -12), (0, CY - 24, -22)], [8, 8.5, 6.5, 6], 16)
    m.grade(P, c_liso, (256, 128), z0(P[..., 0]))
    for sg in (1, -1):
        k = np.linspace(0, 1, 10)
        P = tubo(np.stack([0 * k, CY + sg * (6 - 5 * k ** 2), -36 - 17 * k], 1), np.stack([(6 * (1 - k) ** .7 + .1), 7 * (1 - k) ** .7 + .1], 1), 12)
        m.grade(P, lambda x, y, z, u, v: relevo(mix((14, 10, 12), (120, 84, 58), v * .8 * noise(u * 8, v * 20, 1) * 1.6), noise(u * 20, v * 8, 1) * 3, .3), (128, 128), z0(P[..., 0]), chave="bico")

    # bracos com ventosas
    def c_braco(x, y, z, u, v):
        n = fbm(u * 6, v * 70, 2)
        c = mix(ESC, MED, n * 1.8 - .2)
        c = mix(c, CLA, np.clip(noise(u * 9, v * 120, 4) - .62, 0, 1) * 2)
        lado = np.abs((u + .5) % 1 - .5)                      # 0 = lado de dentro
        c = mix(c, mix(CLA, (244, 206, 188), .5), np.clip((.17 - lado) * 14, 0, 1) * .8)
        q = np.hypot((lado - .075) / .055, ((v * 78) % 1 - .5) / .42)
        c = mix(c, (252, 236, 218), np.clip((1.05 - q) * 6, 0, 1))
        c = mix(c, (96, 34, 40), np.clip((.55 - q) * 6, 0, 1))
        c = mix(c, (14, 4, 8), np.clip(1 - v * 30, 0, 1) * .8)
        if gig:
            c = mix(c, GLOW, np.clip(1.4 - np.hypot((u - .5) * 14, ((v * 26) % 1 - .5) * 2.6) / .34, 0, 1))
        return relevo(c, np.clip(1 - q, 0, 1) * 5 + n * 3, .25)

    def c_tent(x, y, z, u, v):
        n = fbm(u * 5, v * 90, 5)
        c = mix(MED, CLA, n * 1.3 - .1)
        lado = np.abs((u + .5) % 1 - .5)
        q = np.hypot((lado - .1) / .07, ((v * 110) % 1 - .5) / .42)
        k = v > .83                                           # clava com ganchos
        c = mix(c, (250, 230, 214), np.where(k, np.clip((1 - q) * 5, 0, 1), 0))
        c = mix(c, (20, 10, 12), np.where(k, np.clip((.45 - q) * 6, 0, 1), 0))
        if gig:
            c = mix(c, GLOW, np.clip(1 - np.abs((v * 16) % 1 - .5) / .04, 0, 1) * .8)
        return relevo(c, n * 3, .25)

    n1, n2 = (22, 16) if gig else (18, 10)
    for i in range(n1):
        a = 2 * math.pi * (i + .5) / n1 + rng.uniform(-.08, .08)
        grosso = i % 2 == 0
        comp = rng.uniform(190, 265) if grosso else rng.uniform(130, 215)
        t = np.linspace(0, 1, 44)
        r0 = 12 if grosso else 7
        rad = r0 + (30 if grosso else 20) * np.sin(t * math.pi * .72) * rng.uniform(.75, 1.15) + 3 * np.sin(t * 9 + i)
        g = a + .3 * np.sin(t * 4.2 + i * 1.3) * t
        pts = np.stack([rad * np.sin(g), CY + rad * np.cos(g) * .92, -33 - comp * t], 1)
        P = tubo(pts, (6.2 if grosso else 4) * (1 - t) ** .8 + .25, 9, (-math.sin(a), -math.cos(a), 0))
        S = np.broadcast_to(t[:, None], P.shape[:2])
        m.grade(P, c_braco, (128, 1024), z0(S), onda=(17 * S ** 1.5 * comp / 230, S * comp * .035 + i * 1.7), chave="braco")
    for i in range(n2):
        a = 2 * math.pi * (i + .25) / n2
        comp = rng.uniform(255, 300)
        t = np.linspace(0, 1, 56)
        rad = 5 + 38 * np.sin(t * math.pi * .62) * rng.uniform(.6, 1.1)
        g = a + .5 * np.sin(t * 5 + i * 2.1) * t
        pts = np.stack([rad * np.sin(g), CY + rad * np.cos(g) * .9, -34 - comp * t], 1)
        rr = 2.1 - .7 * t + np.clip((t - .8) / .06, 0, 1) * np.clip((1 - t) / .1, 0, 1) ** .7 * 2.6
        P = tubo(pts, np.stack([rr * .8, rr], 1), 6, (-math.sin(a), -math.cos(a), 0))
        S = np.broadcast_to(t[:, None], P.shape[:2])
        m.grade(P, c_tent, (64, 1024), z0(S), onda=(22 * S ** 1.4, S * comp * .03 + i * 2.3), chave="tent")
    m.salvar()


if __name__ == "__main__":
    if sys.argv[1] == "gigante":
        gerar("lula_gigante_v2", True, 9)
    else:
        gerar("lula_v3", False, 71)