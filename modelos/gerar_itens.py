"""Itens de mao e o bloco do radio (Java Block/Item). Frente dos itens = +Z (lado que o jogador ve); frente do radio = -Z."""
import math
from base_modelo import fbm, mix, noise
from item import Item

pi, sin, cos, hyp = math.pi, math.sin, math.cos, math.hypot
S2 = 22.5


def fosco(a, b, k=2.0, forca=.8):
    return lambda x, y, z, f=None: mix(a, b, noise(x * k, y * k, z * k) * forca)


def gasto(a, k=.6):
    return lambda x, y, z, f=None: mix(mix(a, (20, 22, 24), noise(x * 3, y * 3, z * 3) * .25), (130, 72, 38), min(.8, max(0, fbm(x * .5, y * .4, z * .5) - k) * 5))


aco, latao, amarelo, escuro = gasto((158, 166, 170), .66), gasto((196, 150, 66), .68), gasto((228, 166, 28)), gasto((58, 64, 72), .68)
borracha, vermelho = fosco((26, 28, 32), (56, 58, 64)), fosco((188, 44, 36), (108, 22, 20))


def mostra(rx=0, ry=0, e=.62, mao=.55, y=3):
    f = {"rotation": [rx, ry, 0], "translation": [0, y, 1], "scale": [mao] * 3}
    p = {"rotation": [0, 8, 0], "translation": [1, 3.2, 1], "scale": [mao * 1.25] * 3}
    return {"thirdperson_righthand": f, "thirdperson_lefthand": f, "firstperson_righthand": p, "firstperson_lefthand": p,
            "ground": {"rotation": [0, 0, 0], "translation": [0, 2, 0], "scale": [.45] * 3},
            "gui": {"rotation": [18, -28, 0], "translation": [0, 0, 0], "scale": [e] * 3},
            "fixed": {"rotation": [0, 180, 0], "translation": [0, 0, 0], "scale": [.8] * 3}}


def folha(it, nome, dentro, x0, x1, y0, y1, cor, camadas=((.5, 1), (1.1, .74)), z=8):
    """peca recortada; dentro(x, y) >= 0 e a distancia ate a borda. camadas = (espessura, encolhe)."""
    for esp, k in camadas:
        corte = (1 - k) * 4
        it.caixa(nome, (x0, y0, z - esp / 2), (x1, y1, z + esp / 2),
                 lambda x, y, zz, f, corte=corte: cor(x, y, zz, f) if f in ("north", "south") and dentro(x, y) >= corte else None)


def cobra(it, nome, x, y, passos, cor, z=8):
    """fio de caixas em sequencia. passos = (angulo multiplo de 22,5 a partir de +Y, comprimento, raio)."""
    for i, (a, c, r) in enumerate(passos):
        dx, dy = -sin(math.radians(a)), cos(math.radians(a))
        cx, cy = x + dx * c / 2, y + dy * c / 2
        b, deitado = (a + 180) % 360 - 180, False
        if abs(b) > 90:
            b -= math.copysign(180, b)
        if abs(b) > 45:
            b, deitado = b - math.copysign(90, b), True
        h = c / 2 + r * .45
        w, t = (h, r) if deitado else (r, h)
        it.caixa(nome, (cx - w, cy - t, z - r), (cx + w, cy + t, z + r), cor(i, cx, cy, r, deitado), "z" if b else None, b)
        x, y = x + dx * c, y + dy * c
    return x, y


FONTE = {"0": "111101101101111", "1": "010110010010111", "7": "111001010010010"}


def numero(txt, u, v, larg, alt):
    """u, v de 0 a 1 (v para baixo)."""
    n = len(txt) * 4 - 1
    i, j = int(u * n), int(v * 5)
    return 0 <= u < 1 and 0 <= v < 1 and i % 4 < 3 and FONTE[txt[i // 4]][j * 3 + i % 4] == "1"


# ============================================================ provas (pouco detalhe)
def provas():
    a = Item("prova_placa_017", 4, 41)
    a.caixa("placa", (2, 4.5, 7.5), (14, 11.5, 8.5), lambda x, y, z, f: (62, 40, 20) if f == "south" and numero("017", (x - 4) / 8, (10.4 - y) / 4.8, 0, 0)
            else mix(latao(x, y, z), (60, 40, 20), .45) if f == "south" and (min(x - 2, 14 - x, y - 4.5, 11.5 - y) - .55) ** 2 < .03 else latao(x, y, z))
    for x in (2.6, 12.6):
        for y in (5.1, 10.1):
            a.caixa("rebite", (x, y, 8.5), (x + .8, y + .8, 8.8), escuro)
    a.salvar(mostra(e=.95))

    a = Item("prova_dente_tubarao", 4, 42)
    osso = lambda x, y, z, f: mix(mix((240, 236, 220), (196, 184, 156), noise(x, y * .5, z)), (120, 74, 60), max(0, y - 11) / 4)
    borda = lambda x, y: (min(1, (15 - y) / 1.2) * 5.6 - abs(x - 8) + (.8 if y > 14 and 1 < abs(x - 8) else 0)) if y > 11 else 5 * ((y - 1) / 10) ** .8 - abs(x - 8 - .1 * (11 - y)) - .35 * (y * 1.3 % 1) if y > 1 else -1
    folha(a, "dente", borda, 2, 14, 1, 15, osso, ((.6, 1), (1.4, .8), (2.2, .55)))
    a.salvar(mostra(e=.9))

    a = Item("prova_tentaculo_lula", 4, 43)

    def pele(i, cx, cy, r, d):
        def f(x, y, z, face):
            u = (x - cx if d else y - cy) + 40
            if face == "south":
                q = hyp((u % 1.8) - .9, (y - cy if d else x - cx)) if r > .7 else 9
                return (238, 208, 190) if q < .65 and q > .25 else (110, 44, 46) if q < .25 else (206, 140, 126)
            if i == 0 and face == "down":
                return (214, 120, 116)
            return mix((132, 40, 42), (70, 18, 26), noise(x * 1.5, y * 1.5, z * 1.5))
        return f
    cobra(a, "tentaculo", 5, 1, ((-22.5, 3, 1.9), (-22.5, 3, 1.75), (0, 3, 1.55), (22.5, 2.6, 1.35), (45, 2.4, 1.15), (90, 2, .95), (135, 1.8, .75), (180, 1.5, .55), (-135, 1.2, .4)), pele)
    a.salvar(mostra(e=.85))

    a = Item("prova_isca_pescador", 4, 44)
    haste = lambda i, cx, cy, r, d: fosco((70, 54, 48), (34, 26, 28))
    x, y = cobra(a, "vara", 4, 1, ((0, 4, .8), (-22.5, 3, .65), (-45, 3, .5), (-90, 1.6, .4)), haste)
    luz = lambda x, y, z, f: mix((210, 255, 250), (60, 200, 214), min(1, hyp(x - 11, y - 9) / 3) * .8 + noise(x * 2, y * 2, z * 2) * .2)
    for e, r in (("z", 2.1), ("x", 2.1)):
        a.tubo("isca", e, (11, 9) if e == "z" else (9, 8), r, 8 - 1.5 if e == "z" else 9.5, 8 + 1.5 if e == "z" else 12.5, luz)
    for dx, an, c in ((-1.2, 0, 3.4), (0, 0, 4.6), (1.2, 0, 3)):
        a.caixa("filamento", (11 + dx - .2, 7 - c, 7.8), (11 + dx + .2, 7.4, 8.2), luz)
    a.salvar(mostra(e=.9))

    a = Item("prova_pele_enguia", 4, 45)
    mancha = lambda x, y, z, f: mix((118, 116, 60), (44, 40, 26), .85 if fbm(x * .55, y * .55, z + 3) > .52 else noise(x * 2, y * 2, z) * .3)
    pano = lambda x, y: min(5.2 - abs(x - 8 - sin(y * .6)) - 1.4 * noise(x * .1, y * .9, 4), y - 1 - 1.6 * noise(x * 1.1, 2, 0), 15 - y - 1.3 * noise(x * 1.2, 7, 0))
    folha(a, "pele", pano, 2, 14, 1, 15, mancha, ((.35, 1),))
    a.caixa("dobra", (4, 9, 8.2), (12, 14, 8.6), lambda x, y, z, f: mix(mancha(x, y + 5, z, f), (196, 188, 140), .3) if f in ("north", "south") and pano(x, y) > .4 and y > 9.6 + sin(x) * .5 else None, "x", -22.5, (8, 14, 8))
    a.salvar(mostra(e=.9))

    a = Item("prova_casca_caranguejo", 4, 46)
    casco = lambda x, y, z, f: mix((166, 78, 48), (86, 36, 30), noise(x * .9, y * .9, z * .9)) if fbm(x * .6, y, z * .6) < .62 else (206, 196, 172)
    for (rx, rz, y0, y1) in ((6, 4.6, 4, 6), (5.2, 3.9, 6, 7.6), (3.8, 2.8, 7.6, 8.8), (2, 1.5, 8.8, 9.6)):
        a.caixa("casca", (8 - rx, y0, 8 - rz), (8 + rx, y1, 8 + rz), casco)
        a.caixa("casca", (8 - rx + .9, y0 + .02, 8 - rz - .7), (8 + rx - .9, y1 - .25, 8 + rz + .7), casco)
    for x, z in ((3.4, 9), (6, 10.4), (10, 10.4), (12.6, 9), (8, 8), (5, 6), (11, 6)):
        y = 6.8 if abs(x - 8) > 3.5 else 8.6
        a.caixa("espinho", (x - .4, y, z - .4), (x + .4, y + 2.2, z + .4), fosco((214, 160, 120), (140, 70, 50)), "z", S2 if x < 8 else -S2 if x > 8 else 0)
    a.salvar(mostra(e=.9))

    a = Item("prova_tentaculo_agua_viva", 4, 47)
    gel = lambda i, cx, cy, r, d: lambda x, y, z, f: mix((236, 150, 170), (170, 70, 120), noise(x * 2, y * 2, z * 2)) if (x * 1.3 + y * 2) % 1 > .22 else (150, 236, 240)
    for x0, z, ps in ((6, 7, ((22.5, 3, .6), (0, 3, .55), (-22.5, 3, .5), (0, 3, .4), (22.5, 2, .3))), (8, 8.4, ((0, 3, .8), (-22.5, 3, .7), (0, 3, .6), (22.5, 2.6, .5), (0, 2, .35))),
                      (10, 7.4, ((-22.5, 2.6, .6), (0, 3, .5), (22.5, 3, .45), (0, 2.6, .3)))):
        cobra(a, "fio", x0, 14, [(180 + g, c, r) for g, c, r in ps], gel, z)
    a.caixa("base", (4.8, 13.4, 5.8), (11.2, 15, 9.8), lambda x, y, z, f: mix((190, 226, 236), (214, 110, 150), noise(x, y, z)))
    a.salvar(mostra(e=.85))


# ============================================================ aparelhos
def aparelhos():
    # radio da base (bloco, frente -Z)
    a = Item("radio_base", 4, 51)

    def frente(x, y, z, f):
        c = gasto((72, 88, 78), .6)(x, y, z)
        if f != "north":
            return mix(c, (24, 30, 28), .6) if f in ("east", "west") and 3 < y < 9 and int(y * 2) % 2 and 6 < z < 12 else c
        u = 15.5 - x                                                         # da esquerda para a direita de quem olha
        if hyp(u - 4, y - 6.4) < 2.9:
            return (18, 20, 20) if (int(u * 2) + int(y * 2)) % 2 and hyp(u - 4, y - 6.4) < 2.5 else (112, 120, 112)
        if 7.8 < u < 14.2 and 7 < y < 9.8:
            borda = not (8.1 < u < 13.9 and 7.3 < y < 9.5)
            return (30, 34, 32) if borda else (220, 50, 40) if abs(u - 11.7) < .14 else (40, 60, 40) if y > 8.4 and u * 2 % 1 < .3 else (190, 232, 150)
        return mix(c, (214, 210, 190), .7) if 5.9 < y < 6.2 and 8 < u < 14 and int(u * 3) % 2 else c
    a.caixa("corpo", (.5, .6, 4.5), (15.5, 11, 13.5), frente)
    for x in (1.4, 12.6):
        for z in (5.4, 11):
            a.caixa("pe", (x, 0, z), (x + 1.5, .6, z + 1.5), borracha)
    for x, r in ((6.6, 1.05), (4.2, .8), (2, .8)):
        a.tubo("botao", "z", (x, 3.4), r, 3.6, 4.5, latao)
        a.caixa("risco", (x - .12, 3.4, 3.5), (x + .12, 3.4 + r * .9, 3.62), borracha)
    a.caixa("luz", (9.2, 2.9, 4.2), (10, 3.7, 4.5), lambda *q: (255, 90, 60))
    for x in (3, 12.2):
        a.caixa("alca", (x, 11, 8.5), (x + .8, 12.6, 9.3), aco)
    a.caixa("alca", (3, 12.4, 8.4), (13, 13.2, 9.4), borracha)
    a.tubo("antena", "y", (1.8, 12), .22, 11, 27, aco)
    a.tubo("base_da_antena", "y", (1.8, 12), .6, 11, 12.2, borracha)
    a.caixa("gancho", (15.5, 6, 6.6), (16, 9.6, 9.4), aco)                    # fone do lado
    a.caixa("fone", (16, 3.4, 7.2), (17.4, 10.4, 8.8), borracha)
    for y in (2.4, 9.4):
        a.caixa("fone_ponta", (15.9, y, 6.8), (18, y + 2, 9.2), borracha)
    for i in range(6):
        a.caixa("fio", (16.2, .4 + i * .34, 9.4 + (i % 2) * .5), (16.8, .7 + i * .34, 10.4 + (i % 2) * .5), borracha)
    bloco = {"gui": {"rotation": [30, 225, 0], "translation": [0, -1, 0], "scale": [.56] * 3}, "ground": {"rotation": [0, 0, 0], "translation": [0, 3, 0], "scale": [.3] * 3},
             "fixed": {"rotation": [0, 0, 0], "translation": [0, 0, 0], "scale": [.5] * 3},
             "thirdperson_righthand": {"rotation": [75, 45, 0], "translation": [0, 2.5, 0], "scale": [.375] * 3},
             "firstperson_righthand": {"rotation": [0, 225, 0], "translation": [0, 0, 0], "scale": [.4] * 3}}
    a.salvar(bloco)

    # hidrofone: grava o som das criaturas
    a = Item("hidrofone", 4, 53)
    a.tubo("cabo", "y", (8, 8), 1, -4, 5, borracha)
    a.tubo("haste", "y", (8, 8), .5, 5, 13, aco)
    a.tubo("anel", "y", (8, 8), 1.2, 4.6, 5.6, latao)
    grade = lambda x, y, z, f: (30, 32, 34) if (y * 1.7) % 1 < .4 or ((x + z) * 1.7) % 1 < .35 else (170, 176, 178)
    a.tubo("microfone", "y", (8, 8), 1.9, 13, 19, grade)
    a.tubo("tampa", "y", (8, 8), 1.4, 19, 20, amarelo)
    a.tubo("colar", "y", (8, 8), 2.15, 12.2, 13.4, amarelo)
    a.caixa("gravador", (5.4, -1, 9), (10.6, 4.4, 10.8), lambda x, y, z, f: (24, 26, 26) if f == "south" and 2 < y < 3.8 and abs(x - 8) < 2 and hyp(abs(x - 8) - 1, y - 2.9) > .45
            else (228, 226, 214) if f == "south" and 2 < y < 3.8 and abs(x - 8) < 2 else escuro(x, y, z))
    for x, c in ((6.2, vermelho), (7.6, aco), (9, aco)):
        a.caixa("tecla", (x, 0, 10.8), (x + .9, .8, 11.1), c)
    a.salvar(mostra(e=.55, y=4))

    # lanterna
    a = Item("lanterna_mergulho", 4, 54)
    a.tubo("corpo", "z", (8, 8), 1.5, 3, 14, amarelo)
    a.tubo("pega", "z", (8, 8), 1.65, 6, 12.6, borracha)
    a.tubo("cabeca", "z", (8, 8), 2.7, -1.6, 3, escuro)
    a.tubo("aro", "z", (8, 8), 2.9, -2.2, -1.2, latao)
    a.tubo("lente", "z", (8, 8), 2.3, -2.4, -2.1, lambda x, y, z, f: mix((255, 252, 226), (240, 206, 110), hyp(x - 8, y - 8) / 2.6))
    a.tubo("tampa", "z", (8, 8), 1.7, 14, 15, latao)
    a.caixa("botao", (7.4, 9.5, 4.4), (8.6, 10.2, 5.8), vermelho)
    d = mostra(e=.8)
    d["gui"]["rotation"] = [25, 140, 0]
    a.salvar(d)


# ============================================================ coisas para achar
def achados():
    a = Item("peca_tanque", 4, 61)                                           # cilindro extra
    a.tubo("cilindro", "y", (8, 8), 2.7, 1, 11, lambda x, y, z, f: (232, 232, 224) if 7 < y < 8.2 else amarelo(x, y, z))
    a.tubo("ombro", "y", (8, 8), 1.8, 11, 12, amarelo)
    a.tubo("valvula", "y", (8, 8), .7, 12, 14.4, latao)
    a.caixa("registro", (6, 13.2, 7.5), (10, 14, 8.5), vermelho)
    a.salvar(mostra(e=.85))
    a = Item("peca_mascara", 4, 62)                                          # lente nova
    a.tubo("aro", "z", (8, 8), 5.4, 7.2, 8.8, latao)
    a.tubo("lente", "z", (8, 8), 4.4, 7, 9, lambda x, y, z, f: (232, 250, 252) if (x + y) % 6 < .7 else mix((120, 196, 210), (56, 120, 146), hyp(x - 8, y - 8) / 5))
    for k in range(4):
        x, y = 8 + 4.9 * cos(k * pi / 2 + pi / 4), 8 + 4.9 * sin(k * pi / 2 + pi / 4)
        a.caixa("parafuso", (x - .35, y - .35, 8.8), (x + .35, y + .35, 9.2), escuro)
    a.salvar(mostra(e=.9))
    a = Item("peca_lanterna", 4, 63)                                         # bateria
    a.caixa("bateria", (4, 2, 5.5), (12, 11, 10.5), lambda x, y, z, f: (240, 210, 60) if f == "south" and abs(x - 8 - (6.5 - y) * .35 * (1 if abs(y - 6.5) > .5 else -2)) < .75 and 3.4 < y < 9.6
            else vermelho(x, y, z) if y > 9.8 else escuro(x, y, z))
    for x, c in ((5.4, latao), (9.4, latao)):
        a.tubo("polo", "y", (x + .6, 8), .7, 11, 12.4, c)
    a.salvar(mostra(e=.9))

    a = Item("diario", 4, 64)
    couro = fosco((96, 58, 34), (50, 28, 18), 1.2)
    a.caixa("capa", (3, 2, 6.6), (13, 14, 7.2), couro)
    a.caixa("capa", (3, 2, 8.8), (13, 14, 9.4), lambda x, y, z, f: latao(x, y, z) if f == "south" and .9 < hyp(x - 8, y - 9) < 1.4 or f == "south" and abs(x - 8) < .25 and 5 < y < 11.6
            or f == "south" and abs(hyp(x - 8, y - 7) - 2) < .28 and y < 6.6 else couro(x, y, z))                    # ancora
    a.caixa("lombada", (2.6, 2, 6.6), (3.2, 14, 9.4), couro)
    a.caixa("paginas", (3.2, 2.4, 7.2), (12.6, 13.6, 8.8), lambda x, y, z, f: mix((222, 208, 168), (150, 126, 84), .6 if (z * 4) % 1 < .3 else noise(x, y, z) * .4))
    a.caixa("fita", (10, 1.9, 6.5), (10.8, 14.1, 9.5), fosco((120, 30, 30), (70, 16, 18)))
    a.salvar(mostra(e=.85))

    a = Item("fita_gravacao", 4, 65)

    def k7(x, y, z, f):
        if f not in ("south", "north"):
            return escuro(x, y, z)
        if 6 < y < 11 and 3 < x < 13:
            for cx in (5.8, 10.2):
                d = hyp(x - cx, y - 7.6)
                if d < 1.1:
                    return (236, 236, 228) if d > .5 else (20, 20, 22)
            if 6.6 < x < 9.4 and 6.8 < y < 8.4:
                return (70, 44, 30)
            return (190, 60, 44) if 9.2 < y < 9.7 else (90, 90, 96) if 10.1 < y < 10.4 and int(x * 2) % 3 else (226, 216, 186)
        return escuro(x, y, z)
    a.caixa("fita", (2, 4, 7.2), (14, 12, 8.8), k7)
    a.caixa("base", (4, 4, 6.9), (12, 5.6, 9.1), escuro)
    a.salvar(mostra(e=.9))

    a = Item("caixa_preta", 4, 66)
    laranja = gasto((222, 92, 26), .54)
    a.caixa("caixa", (1, 1, 4), (15, 9, 12), lambda x, y, z, f: (236, 236, 226) if f in ("south", "north") and (3.6 < y < 4.4 or 5.4 < y < 6.2) and 3 < x < 13 else laranja(x, y, z))
    for x in (1.6, 13):
        a.caixa("cinta", (x - .1, .8, 3.8), (x + 1.1, 9.2, 12.2), escuro)
    a.tubo("localizador", "x", (10.4, 8), 1.4, 4, 12, aco)
    a.caixa("alca", (6, 4, 12), (10, 5, 13), escuro)
    a.salvar(mostra(e=.8))


if __name__ == "__main__":
    provas(), aparelhos(), achados()
