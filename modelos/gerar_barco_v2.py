"""Lancha do jogador com o armario de provas. barco_v2.bbmodel: 160 x 60 unidades = 10 x 4 blocos na escala 1. Frente = -Z.
Linha d'agua em y = 9. Animacoes: parado, navegar, ligar_falhando."""
from kit import *

m = Bicho("barco_v2", 201)
AGUA = 9
LARG = [(-80, .8), (-74, 7), (-60, 17), (-40, 25), (-10, 29), (40, 29), (76, 26)]
QUILHA = [(-80, 22), (-72, 11), (-55, 3), (-30, 0), (76, 1)]
BORDA = [(-80, 34), (-50, 30), (-10, 27), (76, 26)]


def ferrugem(c, x, y, z, k=.6):
    n = fbm(x * .16 + 3, y * .05, z * .16)
    return mix(c, (128, 70, 36), min(.75, max(0, n - k) * 5))


def cor_casco(x, y, z, f):
    if f == "dentro":
        return mix((112, 116, 112), (70, 74, 72), noise(x * .4, y * .4, z * .4))
    if y < AGUA:
        c = mix((132, 36, 32), (84, 24, 24), fbm(x * .2, y * .2, z * .2))
        c = mix(c, (70, 92, 50), max(0, fbm(x * .3, y * .3 + 4, z * .3) - .5) * 2.4)
    else:
        c = (206, 210, 206)
        if 18 < y - (curva(BORDA, z) - 27) * .8 < 21.5:
            c = (28, 62, 92)
        if noise(z * .25, y * 3, 2) > .8:
            c = mix(c, (150, 154, 150), .5)                       # riscos de doca
    return ferrugem(c, x, y, z)


def secao(z, n=10):
    w, q, b = curva(LARG, z), curva(QUILHA, z), curva(BORDA, z)
    return [(w * abs(cos(pi * i / n)) ** .55 * (1 if i < n / 2 else -1), b - (b - q) * sin(pi * i / n) ** .8, z) for i in range(n + 1)]


ZS = [76, 58, 40, 20, 0, -20, -36, -50, -62, -71, -77, -80]
casco = casca(m, "casco", [secao(z) for z in ZS], cor_casco, fechado=False)
casco.append(m.cube("popa", -27, 0, 75, 54, 27, 1, lambda x, y, z, f: cor_casco(x, y, z, f)
                    if abs(x) < 26 * max(0, 1 - max(0, (12 - y) / 12) ** 2.4) ** .5 + .5 else None))
borracha = lambda s, a, x, y, z, f: mix((34, 36, 40), (62, 64, 68), noise(x * .6, y * .6, z * .6))
for s in (1, -1):
    casco += cadeia(m, "verdugo", [(s * curva(LARG, z), curva(BORDA, z), z) for z in ZS], [1.7] * len(ZS), borracha, 99, 6)["children"]


def tabuas(x, y, z, f):
    c = mix((126, 92, 56), (84, 58, 34), noise(x * .3, y, z * .06))
    return mix(c, (40, 26, 16), .7) if (x + 60) % 5 < .5 else c


def dentro_do_casco(z, y):
    """meia largura do casco na altura y (o piso nao pode atravessar o costado)"""
    b, q = curva(BORDA, z), curva(QUILHA, z)
    k = min(1, max(0, (b - y) / (b - q))) ** 1.25
    return curva(LARG, z) * max(0, 1 - k * k) ** .275


for z0, z1 in ((58, 75), (40, 58), (20, 40), (0, 20), (-20, 0), (-34, -20)):
    w = math.floor(min(dentro_do_casco(z, 9) for z in (z0, z1)) - .6)
    casco.append(m.cube("piso", -w, 9, z0, 2 * w, 1, z1 - z0, tabuas))
for z0, z1 in ((-50, -34), (-62, -50), (-72, -62)):                          # deque da proa
    w = math.floor(min(dentro_do_casco(z, 27) for z in (z0, z1)) + .4)
    casco.append(m.cube("proa", -w, 27, z0, 2 * w, 1, z1 - z0, tabuas))
casco.append(m.cube("antepara", -25, 10, -34, 50, 18, 1, lambda x, y, z, f: ferrugem((186, 190, 186), x, y, z)))

# ------------------------------------------------------------ cabine
def parede(x, y, z, f):
    lateral = f in ("east", "west")
    u = z if lateral else x
    jan = (32 < y < 45) and ((-22 < u < -5 or -1 < u < 14) if lateral else (-17 < u < -1.2 or 1.2 < u < 17))
    if jan:
        borda = y < 33 or y > 44
        if borda:
            return (52, 56, 60)
        q = (u + y) % 23
        return (196, 224, 230) if q < 1.2 or 2.2 < q < 2.8 else None
    c = (210, 212, 206) if y > 14 else (28, 62, 92)
    return ferrugem(c, x, y, z, .57)


cab = [m.cube("parede_frente", -20, 10, -27, 40, 38, 1, parede), m.cube("parede_esq", 19, 10, -26, 1, 38, 44, parede),
       m.cube("parede_dir", -20, 10, -26, 1, 38, 44, parede)]
teto = lambda x, y, z, f: ferrugem((184, 188, 184) if y > 48.5 else (120, 124, 122), x, y, z, .55)
cab += [m.cube("teto", -23, 48, -31, 46, 2, 53, teto), m.cube("teto2", -19, 50, -26, 38, 1, 42, teto)]
for x in (-20, 18):
    cab.append(m.cube("coluna", x, 28, 18, 2, 20, 2, lambda x, y, z, f: (70, 74, 78)))
metal = lambda x, y, z, f=None: ferrugem(mix((150, 156, 160), (96, 102, 108), noise(x * .6, y * .6, z * .6)), x, y, z, .62)
tubo = lambda s, a, x, y, z, f: metal(x, y, z)
farol = lambda x, y, z, f: (255, 244, 190) if f == "north" and math.hypot(x, y - 54) < 2.6 else metal(x, y, z)
cab += [m.cube("farol", -3, 51, -25, 6, 6, 5, farol), m.cube("luz_vermelha", 20, 50, -28, 2, 2, 3, lambda *a: (220, 40, 34)),
        m.cube("luz_verde", -22, 50, -28, 2, 2, 3, lambda *a: (50, 200, 90))]
cab += cadeia(m, "antena", [(12, 50, 10), (12.4, 70, 11), (13.4, 92, 14)], [.9, .6, .4], tubo, 99, 5)["children"]


def painel(x, y, z, f):
    if f == "south" and y > 24:
        for cx, r in ((-13, 2.2), (-8, 2.2), (12, 2.6)):
            d = math.hypot(x - cx, y - 27)
            if d < r:
                return (30, 34, 36) if d > r - .5 else (220, 50, 40) if abs((x - cx) - (y - 27) * .5) < .35 and y > 27 else (228, 226, 206)
        if 3 < x < 8 and int(x) % 2:
            return (190, 60, 40) if y > 27 else (60, 62, 64)
    return mix((92, 64, 40), (58, 38, 24), noise(x * .3, y * 1.4, z * .3))


cab.append(m.cube("painel", -19, 10, -26, 38, 20, 9, painel))
aro = [(8 * cos(2 * pi * i / 10), 28 + 8 * sin(2 * pi * i / 10), -13.5) for i in range(11)]
madeira = lambda s, a, x, y, z, f: mix((124, 80, 42), (78, 46, 24), noise(x, y, z))
leme = cadeia(m, "aro_do_leme", aro, [.9] * 11, madeira, 99, 5)["children"]
for a in (0, 60, 120):
    leme.append(m.cube("raio", -8, 27.5, -14, 16, 1, 1, lambda x, y, z, f: (124, 80, 42), rot=(0, 0, a), origin=(0, 28, -13.5)))
leme.append(m.cube("cubo_do_leme", -1, 27, -18, 2, 2, 5, metal))
b_leme = m.bone("leme", (0, 28, -13.5), leme)
couro = lambda x, y, z, f: mix((92, 38, 32), (58, 22, 20), noise(x * .5, y * .5, z * .5))
cab += [m.cube("banco", -7, 19, 0, 14, 3, 12, couro), m.cube("encosto", -7, 22, 11, 14, 13, 2, couro), m.cube("pe_do_banco", -2, 10, 4, 4, 9, 4, metal)]

# ------------------------------------------------------------ equipamentos
extra = []
boia = [(21.6, 24 + 6.4 * cos(2 * pi * i / 12), 8 + 6.4 * sin(2 * pi * i / 12)) for i in range(13)]
extra += cadeia(m, "boia", boia, [2] * 13, lambda s, a, x, y, z, f: (232, 230, 220) if (s / 40.2 * 4) % 1 < .3 else (212, 74, 34), 99, 6)["children"]
for s in (1, -1):                                                            # guarda da proa
    pts = [(s * (curva(LARG, z) - 1.5), curva(BORDA, z) + 12, z) for z in (-28, -45, -60, -74)]
    extra += cadeia(m, "guarda", pts + [(0, 47, -79)], [.8] * 5, tubo, 99, 5)["children"]
    for x, y, z in pts:
        extra += cadeia(m, "balaustre", [(x, y - 12, z), (x, y, z)], [.7, .7], tubo, 99, 5)["children"]
rolo = [((5 - i * .02) * cos(i * pi / 4), 28.6 + i * .16, -56 + (5 - i * .02) * sin(i * pi / 4)) for i in range(21)]
extra += cadeia(m, "corda", rolo, [1] * 21, lambda s, a, x, y, z, f: (190, 164, 114) if (s * .5 + a * .4) % 1 > .4 else (120, 96, 60), 99, 5)["children"]
caixote = lambda x, y, z, f: mix((116, 84, 50), (54, 36, 22), .8 if (y - 10) % 4.6 < .5 else noise(x * .3, y * 1.2, z * .3) * .6)
extra.append(m.cube("caixa_termica", -22, 10, 57, 11, 11, 17, lambda x, y, z, f: (226, 228, 224) if y > 18 else (40, 92, 138)))
# ------------------------------------------------------------ armario de provas: 2 fileiras de 4 nichos, aberto para dentro do barco (-X)
# o jogo desenha dentro dos nichos a prova (ou a sombra dela) e escreve os nomes nas plaquinhas: medidas repetidas em Barco.java
chapa = lambda x, y, z, f: ferrugem(mix((58, 76, 84), (40, 54, 62), noise(x * .4, y * .4, z * .4)), x, y, z, .6)
escuro = lambda x, y, z, f: mix((24, 30, 34), (14, 18, 22), noise(x * .5, y * .5, z * .5)) if f == "west" else chapa(x, y, z, f)
plaquinha = lambda x, y, z, f: mix((206, 186, 132), (170, 146, 96), noise(x, y * 2, z * .4))
AZ, AW = 22, 48
armario = [m.cube("fundo_armario", 22, 10, AZ, 1, 40, AW, escuro), m.cube("base", 14, 10, AZ, 8, 2, AW, chapa), m.cube("prateleira", 14, 27, AZ, 8, 1, AW, chapa),
           m.cube("topo", 14, 43, AZ, 8, 1, AW, chapa), m.cube("letreiro", 14, 44, AZ, 8, 6, AW, chapa)]
for i in range(5):
    armario.append(m.cube("divisoria", 14, 12, AZ + 12 * i - (1 if i == 4 else 0 if i == 0 else .5), 8, 31, 1, chapa))
for y in (12, 28):
    for i in range(4):
        armario.append(m.cube("plaquinha", 13, y, AZ + 12 * i + 1, 1, 4, 10, plaquinha))
b_armario = m.bone("armario", (18, 10, 46), armario)
for s in (1, -1):                                                            # pneus de protecao
    for zz in (30, 56):
        w = curva(LARG, zz) + 2
        pneu = [(s * w, 14 + 5 * cos(2 * pi * i / 10), zz + 5 * sin(2 * pi * i / 10)) for i in range(11)]
        extra += cadeia(m, "pneu", pneu, [2] * 11, borracha, 99, 5)["children"]

# ------------------------------------------------------------ motor de popa
capo = lambda x, y, z, f: ferrugem((40, 44, 50) if not 27 < y < 30 else (196, 40, 34), x, y, z, .64)
helice = [m.cube("cubo_da_helice", -2, -9, 93, 4, 4, 5, metal)]
pa = lambda x, y, z, f: metal(x, y, z) if f in ("north", "south") and abs(x) < 1 + 2.2 * sin(min(pi, max(0, (y + 7) / 9 * pi))) else None
for a in (0, 120, 240):
    helice.append(m.cube("pa", -4, -7, 95, 8, 9, 1, pa, rot=(0, 24, a), origin=(0, -7, 95.5)))
motor = [m.cube("capo", -7, 23, 78, 14, 14, 16, capo), m.cube("capo2", -6, 37, 79, 12, 2, 13, capo), m.cube("coluna", -3, -4, 82, 6, 28, 8, capo),
         m.cube("suporte", -5, 18, 74, 10, 8, 6, metal), m.cube("torpedo", -2, -9, 80, 4, 4, 13, metal), m.cube("quilha", -1, -15, 82, 2, 6, 8, metal),
         m.bone("helice", (0, -7, 95), helice)]
raiz = m.raiz(m.bone("barco", (0, AGUA, 0), casco + [m.bone("cabine", (0, 10, 0), cab + [b_leme]), m.bone("equipamentos", (0, 10, 0), extra), b_armario,
                                                     m.bone("motor", (0, 22, 78), motor)]))
m.rot("parado", 5, "barco", lambda p: (1.4 * sin(W(p)), 0, 2.4 * sin(W(p) + 1)), 8)
m.pos("parado", 5, "barco", lambda p: (0, 1.2 * sin(W(p) + .6), 0), 8)
m.rot("navegar", 2, "barco", lambda p: (5 + 1.6 * sin(W(p)), 0, 1.5 * sin(W(p) + 1)), 8)
m.pos("navegar", 2, "barco", lambda p: (0, 1 + 1.4 * sin(W(p)), 0), 8)
m.rot("navegar", 2, "helice", lambda p: (0, 0, 1440 * p), 16, True)
m.rot("navegar", 2, "leme", lambda p: (0, 0, 8 * sin(W(p))), 8)
m.rot("ligar_falhando", 2.4, "motor", lambda p: (0, 2.5 * sin(W(p) * 12) * sin(pi * p) ** 2, 2 * sin(W(p) * 9) * sin(pi * p) ** 2), 36)
m.rot("ligar_falhando", 2.4, "helice", lambda p: (0, 0, 70 * sin(pi * min(1, p * 1.6)) ** 2), 12)
m.uma_vez("ligar_falhando")
m.salvar([raiz])
