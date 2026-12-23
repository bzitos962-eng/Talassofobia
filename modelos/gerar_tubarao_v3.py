"""Tubarao abissal: grande, palido e quase cego. tubarao.bbmodel + .png
Animacoes: 'nado' (loop) e 'ataque' (uma vez). Frente = -Z."""
import math
from base_modelo import Modelo, fbm, lerp, mix, noise
from formas import asa, casca, curva
from kit import cadeia

INV = -1      # o Blockbench 5 inverte X/Y das animacoes ao abrir arquivos de formato < 5.0
m = Modelo("tubarao_v3", tw=1024, res=3, seed=17)
rng = m.rng
CY = 34
LIP = CY - 6
pi, sin, cos = math.pi, math.sin, math.cos

# ------------------------------------------------------------ pele
BACK, FLANK, BELLY = (112, 118, 120), (164, 164, 157), (224, 217, 204)
FLESH, DARK = (150, 66, 70), (58, 16, 22)
SCARS = [(rng.choice((-1, 1)), rng.uniform(-8, 14), z, rng.uniform(-10, 14), z + rng.uniform(8, 24))
         for z in [rng.uniform(-50, 130) for _ in range(17)]]
SCARS += [(1, 13, -40, -1, -24), (1, 11, -37, -3, -21)]      # garra que cegou o olho direito
PW = [(-8, 19), (18, 22), (58, 21), (100, 14), (140, 6.5), (172, 4)]
PH = [(-8, 20), (18, 23), (58, 22), (100, 15), (140, 7.5), (172, 5)]


def pele(x, y, z):
    b = curva(PH, z) if z > -8 else 18
    dy = y - CY
    r = dy / b + (fbm(x * .1, y * .1, z * .06) - .5) * .55
    c = mix(FLANK, BACK, (r - .02) / .6) if r > .02 else mix(FLANK, BELLY, (.02 - r) / .22)
    n = fbm(x * .12 + 4, y * .12, z * .12)
    c = mix(c, (84, 88, 92), (n - .56) * 1.7)                 # manchas escuras
    c = mix(c, (206, 176, 166), (.4 - n) * 1.3)               # rosado de pele fina
    veia = abs(noise(x * .11 + 8, y * .16, z * .1) - .5)
    if veia < .018 and r > -.5:
        c = mix(c, (118, 104, 122), .32)
    micro = noise(x * 2.4, y * 2.4, z * 2.4)                  # denticulos
    c = mix(c, (62, 64, 68), (micro - .56) * .6)
    c = mix(c, (238, 236, 228), (.3 - micro) * .5)
    s = 1 if x > 0 else -1
    if abs(x) > 2:
        for sd, y0, z0, y1, z1 in SCARS:
            if sd == s and z0 - 2 < z < z1 + 2:
                ddy, dz = y1 - y0, z1 - z0
                t = max(0, min(1, ((dy - y0) * ddy + (z - z0) * dz) / (ddy * ddy + dz * dz)))
                d = math.hypot(dy - y0 - t * ddy, z - z0 - t * dz)
                w = .6 * sin(pi * min(.97, max(.03, t))) + .1
                if d < w:
                    c = mix(c, (172, 122, 116), .55 * (1 - d / w) + .1)
                elif d < w + .5:
                    c = mix(c, (226, 218, 208), .28)
    return c


def sh_corpo(x, y, z, face):
    if face == "dentro":
        return DARK
    dy = y - CY
    c = pele(x, y, z)
    if -6 < z < 17 and -13 < dy < 8 and abs(x) > 6:           # 5 guelras
        k = (z + 6 + dy * .22 - dy * dy * .012) / 4.5
        q = k % 1
        if 0 < k < 5 and q < .2:
            c = mix(c, (74, 16, 22), .92)
        elif 0 < k < 5 and q < .42:
            c = mix(c, (236, 208, 196), .4)
    if z > 17 and abs(dy - 3 - 2 * sin(z * .03)) < .35 and (z % 3) < 2.2:   # linha lateral
        c = mix(c, (78, 80, 86), .25)
    return c


EZ, EY = -33, CY + 6


def sh_cabeca(x, y, z, face):
    if face == "dentro" and z > -46:                          # no focinho o avesso tambem e pele
        return DARK
    c = pele(x, y, z)
    d = math.hypot(y - EY, z - EZ)
    if abs(x) > 6 and d < 6:
        c = mix(c, (92, 62, 66), .7 * (1 - d / 6))
        if 3.4 < d and d % 1.1 < .35:
            c = mix(c, (100, 84, 86), .5)
    if z < -26 and noise(x * 1.7, y * 1.7, z * 1.7) > .87:     # poros eletricos do focinho
        c = mix(c, (60, 56, 58), .6)
    if abs(x) > 2 and math.hypot(z + 48.5, (y - LIP - 5) * 1.6) < 1.2:    # narinas
        c = (40, 22, 26)
    if y < LIP + 1.2 and z > -40:
        c = mix(c, (170, 92, 92), .7)
    return c


def sh_mand(x, y, z, face):
    if face == "dentro":
        return DARK
    c = pele(x, y - 5, z)
    if y > LIP - 1.7:
        c = mix(c, (170, 92, 92), .75)
    return c


def sh_boca(x, y, z, face):
    n = fbm(x * .3, y * .3, z * .3)
    e = math.hypot(x / 15, (z + 10) / 31)                   # 1 = linha dos dentes
    c = mix(DARK, FLESH, .25 + n * .5 + max(0, -z - 10) / 60)
    if e > .8:
        c = mix(c, (206, 120, 118), min(1, (e - .8) * 5) * .8)
    return c


def sh_olho(x, y, z, face):
    r = math.hypot(y - EY, z - EZ)
    if math.hypot(y - EY - 1, z - EZ + .9) < .5:
        return (255, 255, 255)
    c = mix((122, 134, 144), (206, 214, 214), min(1, r / 2.4))   # cornea leitosa
    c = mix(c, (236, 240, 238), (noise(y * .9, z * .9, x + 3) - .45) * 1.2)
    return mix(c, (70, 40, 44), max(0, r - 2.5) * 1.6)


def sh_dente(cima):
    def f(x, y, z, face):                                    # triangulo serrilhado
        if face not in ("north", "south"):
            return None
        s = (LIP + 1 - y) if cima else (y - LIP + 2)          # 0 na raiz
        t = s / 6
        w = 2.05 * (1 - max(0, t)) ** (.85 if cima else 1.25)
        w -= .18 * ((s * 1.6) % 1)
        if abs(x) > w:
            return None
        return mix((214, 176, 160), (244, 240, 226), min(1, t * 3.2))
    return f


# ------------------------------------------------------------ nadadeiras
def cor_nad(x, y, z, face, s, k, vao):
    t = s / vao
    n = fbm(x * .12, y * .12, z * .12)
    c = mix((126, 130, 130), (172, 168, 160), k * .6 + n - .4)
    c = mix(c, (72, 74, 80), max(0, t - .74) * 2.2)
    raio = (k * 17 + noise(s * .1, 2, 0)) % 1
    if raio < .2 and k > .45:
        c = mix(c, (92, 92, 98), .35)
    if k > .9:
        c = mix(c, (196, 180, 170), .22)
    c = mix(c, (60, 62, 66), (noise(x * 2.4, y * 2.4, z * 2.4) - .56) * .6)
    if face == "down":
        c = mix(c, (226, 220, 208), .6)
    return c


def par(nome, y, x0, z0, vao, corda, recuo, gros, queda, dobra):
    fr = lambda t: z0 + recuo * t ** 1.2 - 2.5 * sin(t * pi)
    tr = lambda t: lerp(z0 + corda, z0 + recuo + 1.5, t ** .9) - corda * .2 * sin(t * pi)
    out = []
    for s, lado in ((1, "esq"), (-1, "dir")):
        cor = lambda ss, k, x, yy, z, f: cor_nad(x, yy, z, f, ss, k, vao)
        dentro = asa(m, nome, "x", s, x0, y, vao, fr, tr, gros, cor, [0, .17, .34, .52])
        fora = asa(m, nome, "x", s, x0, y, vao, fr, tr, gros, cor, [.49, .64, .78, .9, 1])
        ponta = m.bone(f"{nome}_{lado}2", ((x0 + vao * .5) * s, y, fr(.5) + 5), fora, (0, 0, dobra * s))
        out.append(m.bone(f"{nome}_{lado}1", (x0 * s, y, z0 + corda * .35), dentro + [ponta], (0, 0, queda * s)))
    return out


def vertical(nome, base, z0, vao, corda, recuo, gros, lado=1, entalhe=.25, cortes=(0, .15, .3, .48, .66, .84, 1)):
    fr = lambda t: z0 + recuo * t ** 1.15 - 1.5 * sin(t * pi)
    tr = lambda t: lerp(z0 + corda, z0 + recuo + 3, t ** .8) - corda * entalhe * sin(t * pi) + 4 * (1 - t) ** 8
    return asa(m, nome, "y", lado, base, 0, vao, fr, tr, gros,
               lambda ss, k, x, y, z, f: cor_nad(x, y, z, f, ss, k, vao), cortes)


# ------------------------------------------------------------ corpo
N = 16
BONES, Z0, TRECHO = 9, -8, 20
FIM = Z0 + BONES * TRECHO


def secao(z, esc=1):
    a, b = curva(PW, z) * esc, curva(PH, z) * esc
    out = []
    for i in range(N):
        th = 2 * pi * (i + .5) / N
        s, c = sin(th), cos(th)
        quilha = 1 + max(0, (z - 128) / 44) * .75 * max(0, abs(s) - .8) * 5 if z < 171 else 1   # quilha da cauda
        out.append((a * quilha * s, CY + b * (c if c > 0 else c * .96), z))
    return out


cauda = m.bone("cauda", (0, CY, FIM - 4), [
    m.bone("cauda_cima", (0, CY, FIM), vertical("cauda_cima", CY - 2, FIM - 12, 70, 28, 54, 7, 1, .5)),
    m.bone("cauda_baixo", (0, CY, FIM), vertical("cauda_baixo", CY + 2, FIM - 12, 48, 26, 32, 6, -1, .4))])
corpo, chain = {}, [cauda]
for b in range(BONES - 1, -1, -1):
    oz = Z0 + b * TRECHO
    kids = casca(m, f"corpo{b+1}", [secao(oz - 3, .985) if b else secao(oz), secao(oz + 10), secao(oz + TRECHO)], sh_corpo)
    if b == 0:
        kids += par("peitoral", CY - 11, 14, 8, 76, 34, 42, 9, -16, -5)
    if b == 2:
        kids += vertical("dorsal", CY + 17, 34, 48, 38, 34, 7)
    if b == 5:
        kids += par("pelvica", CY - 10, 6, 100, 26, 17, 15, 5, -30, 0)
    if b == 6:
        kids += vertical("dorsal2", CY + 7, 126, 13, 12, 11, 3, 1, .25, (0, .3, .65, 1))
        kids += vertical("anal", CY - 7, 130, 14, 12, 12, 3, -1, .25, (0, .3, .65, 1))
    corpo[b + 1] = m.bone(f"corpo{b+1}", (0, CY, oz), kids + chain)
    chain = [corpo[b + 1]]

# ------------------------------------------------------------ cabeca
TOPO = [(-53, CY + 4.6), (-49, CY + 8), (-43, CY + 11), (-34, CY + 14.2), (-21, CY + 17.4), (-8, CY + 20)]
LARG = [(-53, 6.2), (-49, 10), (-43, 13.2), (-34, 16), (-21, 18), (-8, 19)]
BOCA_F = -43                                               # frente da boca


def labio(z):
    return LIP + 4.6 * (min(1, max(0, (BOCA_F - z) / 10)) ** 1.4)


def largo(z):
    """(centro y, a, b, angulo do labio) da secao da cabeca."""
    yl, topo = labio(z), curva(TOPO, z)
    cy = yl + (topo - yl) * .23
    return cy, curva(LARG, z), topo - cy, math.asin((yl - cy) / (topo - cy))


def cima(z, n=12):
    cy, a, b, fi = largo(z)
    return [(a * cos(lerp(fi, pi - fi, i / n)), cy + b * sin(lerp(fi, pi - fi, i / n)), z) for i in range(n + 1)]


def ceu(z, n=6):
    cy, a, b, fi = largo(z)
    x = a * cos(fi)
    fundo = 5 * min(1, max(0, (z - BOCA_F) / 8)) - 1.8 * min(1, max(0, (BOCA_F - z) / 6)) * min(1, (z + 53) / 6)
    return [(x * lerp(1, -1, i / n), labio(z) + fundo * (1 - lerp(1, -1, i / n) ** 2), z) for i in range(n + 1)]


def sh_baixo(x, y, z, f):
    return sh_cabeca(x, y, z, f) if z < BOCA_F else sh_boca(x, y, z, f)


ZS = [-8, -17, -26, -35, -43, -46, -49, -51.3, -53]
cranio = casca(m, "cranio", [cima(z) for z in [-5.5] + ZS[1:]], sh_cabeca, fechado=False)
cranio += casca(m, "focinho_baixo", [ceu(z) for z in ZS[4:]], sh_baixo, fechado=False)
aro = cima(-53) + ceu(-53)[::-1][1:-1]                        # ponta arredondada e fechada
mx, my = 0, sum(p[1] for p in aro) / len(aro)
cranio += casca(m, "ponta", [[(x * k, my + (y - my) * k, z) for x, y, _ in aro] for z, k in ((-53, 1), (-54.6, .72), (-55.3, .05))],
                lambda x, y, z, f: sh_cabeca(x, y, z, "fora"))
cranio += casca(m, "ceu_da_boca", [ceu(z) for z in ZS[:5]], sh_boca, fechado=False, vira=True)

JAW = [(-4, 18.8, 12.4), (-14, 17.8, 13.2), (-23, 16.2, 12.8), (-31, 13.4, 11.6), (-37, 9.4, 8.8), (-40.6, 5, 6.2), (-42, 1, 4)]
jw = sorted((z, w) for z, w, _ in JAW)
meia_l = lambda z: next(lerp(a[1], b[1], (z - a[0]) / (b[0] - a[0])) for a, b in zip(jw, jw[1:]) if z <= b[0])
mand = casca(m, "mandibula", [[(w * cos(pi * i / 10), LIP - 1 - d * sin(pi * i / 10), z) for i in range(11)]
                              for z, w, d in JAW], sh_mand, fechado=False)
mand += casca(m, "assoalho", [[(w * lerp(1, -1, i / 4), LIP - 1 - min(4, d * .5) * (1 - lerp(1, -1, i / 4) ** 2), z)
                               for i in range(5)] for z, w, d in JAW[:-1]], sh_boca, fechado=False, vira=True)


# labios com volume, em cima e embaixo
def sh_labio(s, a, x, y, z, f):
    c = mix(pele(x, y, z), (158, 84, 86), .62)
    return mix(c, (96, 44, 50), .5) if noise(x * .5, y * 1.4, z * .5) > .66 else c


def volta(p):
    return p + [(-x, y, z) for x, y, z in reversed(p)]


def borda(z):
    cy, a, b, fi = largo(z)
    return a * cos(fi)


lb = volta([(w + .1, LIP - .9, z) for z, w, d in JAW])
lc = volta([(lerp(w * 1.06, borda(z) - .5, min(1, max(0, (z + 41) / 12))), LIP + .3, z * 1.04 if z < -30 else z) for z, w, d in JAW])
fino = [.7, 1.3, 1.6, 1.7, 1.7, 1.7, 1.7]
mand += cadeia(m, "labio_baixo", lb, fino + fino[::-1], sh_labio, 99, 6)["children"]
cranio += cadeia(m, "labio_cima", lc, fino + fino[::-1], sh_labio, 99, 6)["children"]


def sh_garg(x, y, z, f):
    return mix(DARK, FLESH, fbm(x * .3, y * .3, z * .3) * .7)


garganta = casca(m, "garganta", [[(e * 19 * cos(fi), CY - e * 19.5 * sin(fi), z) for fi in
                                  [lerp(.3, pi - .3, i / 8) for i in range(9)]]
                                 for z, e in ((-5, .97), (-12, .9), (-20, .72))], sh_garg, fechado=False)
fundo = m.cube("fundo_da_garganta", -17, CY - 17, -7, 34, 30, 1, lambda x, y, z, f:
               mix(DARK, (12, 3, 5), .4 + .4 * fbm(x * .2, y * .2, 0)) if (x / 18) ** 2 + ((y - CY) / 18.5) ** 2 < 1 else None)

# linha dos dentes: segue a borda da mandibula, da direita para a esquerda
linha = [(w - 1.2, z + (1.1 if z < -41 else 0)) for z, w, _ in JAW[1:]]
linha = linha + [(-x, z) for x, z in reversed(linha)]
comp = [0]
for p, q in zip(linha, linha[1:]):
    comp.append(comp[-1] + math.dist(p, q))


def na_linha(s):
    for i in range(len(linha) - 1):
        if s <= comp[i + 1] or i == len(linha) - 2:
            k = (s - comp[i]) / max(.01, comp[i + 1] - comp[i])
            p, q = linha[i], linha[i + 1]
            return lerp(p[0], q[0], k), lerp(p[1], q[1], k), q[0] - p[0], q[1] - p[1]


def sh_dente(cima_, cx, k=1):
    def f(x, y, z, face):                                    # triangulo serrilhado
        if face not in ("north", "south"):
            return None
        s = (LIP + 1 - y) if cima_ else (y - LIP + 2)         # 0 na raiz
        t = max(0, s / ((8 if cima_ else 7) * k))
        if t > 1:
            return None
        w = (2.5 if cima_ else 1.9) * (.4 + .6 * k) * (1 - t) ** (.95 if cima_ else 1.15) - .14 * ((s * 1.6) % 1)
        if abs(x - cx) > w:
            return None
        return mix((206, 158, 146), (246, 242, 228), min(1, t * 3))
    return f


for fila, n in ((0, 16), (1, 13)):
    for i in range(n):
        s = comp[-1] * (i + .5 + rng.uniform(-.08, .08)) / n
        for cm, lista in ((True, cranio), (False, mand)):
            if fila and not cm:
                continue
            x, z, tx, tz = na_linha(s)
            if cm:                                           # em cima: arco um pouco maior
                x, z = x * (.98 if not fila else .84), (z + 10) * (1.05 if not fila else .9) - 10
            y = LIP - 7 if cm else LIP - 2
            sobe = 1 if fila else 0
            k = 1 if z < -33 else .8 if z < -24 else .55            # dentes menores no fundo da boca
            lista.append(m.cube("dente", x - 3, y + sobe, z - .5, 6, 8 if cm else 7, 1, sh_dente(cm, x, k),
                                infl=round(rng.uniform(-.15, .3), 2),
                                rot=(rng.uniform(-7, 7) + (20 if fila else 0), round(math.degrees(math.atan2(-tz, tx)), 1), 0),
                                origin=(x, LIP, z), share=f"dente{cm}{fila}{k}"))
ocy, oa, ob, _ = largo(EZ)
OX = oa * math.sqrt(1 - ((EY - ocy) / ob) ** 2) - 2.2
for s in (1, -1):
    cranio += casca(m, "olho", [[(s * (OX + dx), EY + ro * cos(pi * i / 4 + .4), EZ + ro * sin(pi * i / 4 + .4)) for i in range(8)]
                                for dx, ro in ((0, 3.2), (1.5, 2.9), (2.6, 1.8), (3, .15))], sh_olho)
mandibula = m.bone("mandibula", (0, LIP - 1, -8), mand + [
    m.cube("lingua", -5, LIP - 5, -31, 10, 2, 22, sh_boca)], (-13, 0, 0))
cabeca = m.bone("cabeca", (0, CY, -8), cranio + garganta + [fundo, mandibula])
raiz = m.bone("tubarao", (0, CY, 20), [cabeca, corpo[1]])
# ------------------------------------------------------------ animacoes
ossos = {}


def junta(n):
    ossos[n["name"]] = n
    for c in n["children"]:
        if isinstance(c, dict):
            junta(c)


junta(raiz)
W = lambda p: 2 * pi * p
rot = lambda an, T, o, f, k: m.key(an, T, ossos[o], "rotation",
                                   lambda p: (INV * f(p)[0], INV * f(p)[1], f(p)[2]), k)


def nadar(an, T, forca, ciclos, passos):
    w = lambda p: W(p) * ciclos
    rot(an, T, "tubarao", lambda p: (0, 2.2 * forca * sin(w(p)), 1.5 * sin(w(p) + .8)), passos)
    for k in range(1, BONES + 1):
        amp = forca * (.6 + 5.6 * ((k - 1) / (BONES - 1)) ** 1.6)
        rot(an, T, f"corpo{k}", lambda p, k=k, amp=amp: (0, amp * sin(w(p) - k * .42), 0), passos)
    rot(an, T, "cauda", lambda p: (0, 15 * forca * sin(w(p) - 4.5), 0), passos)
    rot(an, T, "cauda_cima", lambda p: (0, 6 * forca * sin(w(p) - 5.3), 0), passos)
    rot(an, T, "cauda_baixo", lambda p: (0, 6 * forca * sin(w(p) - 5.1), 0), passos)
    for s, l in ((1, "esq"), (-1, "dir")):
        rot(an, T, f"peitoral_{l}1", lambda p: (3 * sin(w(p) + s), 0, s * 3.5 * sin(w(p) + s * .8)), passos)
        rot(an, T, f"peitoral_{l}2", lambda p: (0, 0, s * 3 * sin(w(p) + s * .8 - .7)), passos)


nadar("nado", 3.4, 1, 1, 8)
rot("nado", 3.4, "cabeca", lambda p: (0, 3 * sin(W(p) + .5), 0), 8)
rot("nado", 3.4, "mandibula", lambda p: (2 * sin(W(p)), 0, 0), 8)

A = 1.2                                                       # ataque: abre, avanca, fecha
abre = [(0, 0), (.3, 1), (.5, 1), (.62, -.32), (.8, -.1), (1, 0)]
nadar("ataque", A, 1.25, 2, 12)
rot("ataque", A, "cabeca", lambda p: (17 * max(0, curva(abre, p)), 7 * sin(W(p) * 3) * max(0, p - .55) * 2 * (1 - p) * 2, 0), 12)
rot("ataque", A, "mandibula", lambda p: (-27 * curva(abre, p), 0, 0), 12)
m.key("ataque", A, raiz, "position", lambda p: (0, 0, -26 * sin(pi * min(1, p * 1.05)) ** 2), 12)
m.anims["ataque"]["loop"] = "once"
m.salvar([raiz])
