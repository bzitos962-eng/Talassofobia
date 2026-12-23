"""Radinho do barco: radio maritimo pequeno, amarelo e preto, preso em cima do armario de provas. uso: python gerar_radinho.py <assets/talassofobia_mundo>
Frente = -Z. O jogo desenha (BarcoDesenho.java): "_lig" so com o capitao falando, "_des" so parado; "brilho_" tem luz propria."""
import json, math, os, shutil, sys
from base_modelo import HERE, fbm, mix, noise
from item import Item

hyp = math.hypot
R = Item("radinho", 10, 77)


def gasto(a, k=.64, fer=(120, 70, 40)):
    return lambda x, y, z, f=None: mix(mix(a, (18, 20, 22), noise(x * 4, y * 4, z * 4) * .22), fer, min(.8, max(0, fbm(x * .6, y * .5, z * .6) - k) * 6))


preto = lambda x, y, z, f=None: mix((26, 28, 32), (52, 55, 60), noise(x * 2.5, y * 2.5, z * 2.5) * .8)
amarelo, aco = gasto((232, 172, 34), .7), gasto((158, 166, 170), .68)
U = lambda x: 13 - x                                                        # da esquerda para a direita de quem olha


def frente(x, y, z, f):
    u = U(x)
    if f != "north":
        return amarelo(x, y, z)
    b = min(u - .3, 9.7 - u, y - 2.3, 8.7 - y)
    if b < .12 and noise(x * 3, y * 3, z) > .4:                             # tinta gasta nas quinas
        return (70, 66, 58)
    if .8 < u < 4.4 and 3 < y < 8:                                          # alto-falante: frestas
        return (12, 13, 14) if (y - 3) % .8 < .4 else mix(amarelo(x, y, z), (60, 44, 10), .25)
    return amarelo(x, y, z)


R.caixa("corpo", (3, 2, 6), (13, 9, 10), preto)
R.caixa("frente", (3.3, 2.3, 5.6), (12.7, 8.7, 6), frente)
for x in (2.75, 12.25):                                                     # cantos de borracha
    for y in (1.75, 8.25):
        R.caixa("canto", (x, y, 5.45), (x + 1, y + 1, 10.2), preto)
for u in (.95, 4.05):
    for y in (2.55, 8.2):
        R.caixa("parafuso", (13 - u - .15, y, 5.52), (13 - u + .15, y + .3, 5.6), aco)


def visor(ligado):
    def f_(x, y, z, f):
        u, v = U(x) - 5, y - 6
        c = mix((255, 176, 70), (226, 120, 30), abs(v - .95) * .5) if ligado else mix((92, 112, 84), (62, 80, 62), abs(v - .95) * .6)
        if f != "north":
            return c
        t = (40, 18, 4) if ligado else (24, 34, 26)
        if .35 < u < .55 and .45 < v < 1.55:                                 # "1"
            return t
        a, b = u - .8, v - .45                                              # "6"
        if 0 < a < .7 and 0 < b < 1.1 and (a < .2 or b < .2 or .45 < b < .65 or b > .9 or a > .5 and b < .55):
            return t
        for i in range(5):                                                  # barras de sinal
            if 2 + i * .34 < u < 2.2 + i * .34 and .35 < v < .55 + i * .22 and (ligado or i < 1):
                return t
        return c
    return f_


R.caixa("moldura", (4.6, 5.8, 5.45), (8.2, 8.1, 5.6), preto)
R.caixa("visor_des", (4.8, 6, 5.38), (8, 7.9, 5.45), visor(False))
R.caixa("brilho_visor_lig", (4.8, 6, 5.38), (8, 7.9, 5.45), visor(True))
R.caixa("luz_des", (3.7, 7.1, 5.3), (4.2, 7.6, 5.6), lambda *a: (92, 24, 20))
R.caixa("brilho_luz_lig", (3.65, 7.05, 5.25), (4.25, 7.65, 5.6), lambda x, y, z, f: mix((255, 130, 100), (255, 36, 24), hyp(x - 3.95, y - 7.35) * 2.6))
for i in range(3):
    R.caixa("botao", (4.7 + i * 1.2, 4.5, 5.3), (5.6 + i * 1.2, 5.2, 5.6), lambda x, y, z, f, i=i: mix(preto(x, y, z), (200, 60, 40), .7) if i == 2 else preto(x, y, z))
R.tubo("botao_som", "z", (5.4, 3.45), .62, 5.05, 5.6, lambda x, y, z, f: (226, 222, 200) if f == "north" and abs(x - 5.4) < .1 and y > 3.45 else preto(x, y, z))
R.tubo("botao_som", "z", (7.3, 3.45), .62, 5.05, 5.6, lambda x, y, z, f: (226, 222, 200) if f == "north" and abs((x - 7.3) + (y - 3.45)) < .12 and y > 3.45 else preto(x, y, z))
R.caixa("aperte_para_falar", (13, 4, 7), (13.4, 7, 9), gasto((196, 62, 38), .7))
# antena curta de borracha e botao de canal em cima
R.tubo("base_da_antena", "y", (11.6, 8.2), .75, 9, 9.7, aco)
R.tubo("antena", "y", (11.6, 8.2), .5, 9.7, 15, lambda x, y, z, f: preto(x, y, z) if y % .7 < .5 else (14, 15, 17))
R.tubo("ponta", "y", (11.6, 8.2), .4, 15, 15.4, amarelo)
R.tubo("canal", "y", (5, 8.2), .85, 9, 9.9, lambda x, y, z, f: (226, 222, 200) if f == "up" and abs(x - 5) < .12 and z < 8.2 else preto(x, y, z))
# suporte de metal parafusado no armario
R.caixa("suporte", (4.5, 0, 5.8), (11.5, .5, 10.4), aco)
for x in (5.2, 10):
    R.caixa("suporte", (x, .5, 7), (x + .8, 2, 9), aco)
for x in (4.8, 10.8):
    R.caixa("parafuso", (x, .5, 6), (x + .4, .7, 6.4), preto)
R.salvar({"gui": {"rotation": [20, 205, 0], "scale": [.9] * 3}})

# ================================================================ arquivos do jogo
A = sys.argv[1]
q = json.load(open(os.path.join(HERE, "radinho.json"), encoding="utf-8"))
t = "talassofobia_mundo:block/radinho"
for nome, fora in (("radinho", "_lig"), ("radinho_ligado", "_des")):
    es = [dict(e, shade=False, neoforge_data={"block_light": 15, "sky_light": 15}) if p["nome"].startswith("brilho_") else e for p, e in zip(R.pecas, q["elements"]) if not p["nome"].endswith(fora)]
    open(os.path.join(A, "models/block", nome + ".json"), "w", encoding="utf-8", newline="\n").write(
        json.dumps({"parent": "block/block", "ambientocclusion": False, "textures": {"0": t, "particle": t}, "elements": es}, ensure_ascii=False))
shutil.copy(os.path.join(HERE, "radinho.png"), os.path.join(A, "textures/block/radinho.png"))