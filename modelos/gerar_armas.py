"""Armas do mergulhador: arma_arpao e lanca_mergulho (itens de mao) e arpao (projetil, Modded Entity)."""
import math
from base_modelo import Modelo, fbm, mix, noise
from item import Item

pi, sin, cos = math.pi, math.sin, math.cos


def metal(base, ferrugem=.62):
    def f(x, y, z, face):
        c = mix(base, (255, 255, 255), .16 if face == "up" else 0)
        c = mix(c, (20, 24, 28), (noise(x * 3, y * 3, z * 3) - .4) * .4 + (.14 if face == "down" else 0))
        n = fbm(x * .5 + 3, y * .5, z * .35)
        return mix(c, (134, 72, 36), min(.8, max(0, n - ferrugem) * 5))
    return f


aco, escuro, amarelo, latao = metal((150, 158, 164)), metal((62, 68, 76), .68), metal((226, 164, 28), .64), metal((176, 132, 62), .7)
borracha = lambda x, y, z, f: mix((30, 32, 36), (54, 56, 60), .9 if (y * 1.6 + z * .5) % 1 < .3 else noise(x * 4, y * 4, z * 4) * .3)
corda = lambda x, y, z, f: mix((196, 172, 124), (104, 82, 50), .85 if (y * 1.5 + z * 1.5 + x) % 1 < .35 else noise(x * 3, y * 3, z * 3) * .4)
elastico = lambda x, y, z, f: mix((168, 40, 32), (84, 14, 14), noise(x * 3, y * 3, z * 3) * .8)
lamina = lambda x, y, z, f: mix((196, 206, 210), (112, 124, 132), noise(x * 2, y * 2, z * 2) * .7)

# ------------------------------------------------------------ arma de arpao (cano para -Z)
a = Item("arma_arpao", 4, 11)
a.tubo("cano", "z", (8, 10), 1.25, -7, 19, escuro)
for z in (-7.4, -1, 9, 16.5):                                               # aneis
    a.tubo("anel", "z", (8, 10), 1.6, z, z + 1.1, latao)
a.tubo("tanque_de_ar", "z", (8, 6.9), 1.55, -3, 9.4, amarelo)
a.tubo("tampa_do_tanque", "z", (8, 6.9), 1.05, -4.1, -3, latao)
a.caixa("corpo", (6.7, 7, 9.4), (9.3, 11.4, 20), escuro)
a.caixa("placa_esq", (6.45, 7.7, 10.6), (6.75, 10.7, 18.6), amarelo)
a.caixa("placa_dir", (9.25, 7.7, 10.6), (9.55, 10.7, 18.6), amarelo)
for x in (6.3, 9.4):
    for y, z in ((8.1, 11), (10, 11), (8.1, 17.8), (10, 17.8)):
        a.caixa("parafuso", (x, y, z), (x + .3, y + .5, z + .5), latao)
a.caixa("cabo", (7, 1.6, 15), (9, 8, 17.6), borracha, "x", 22.5, (8, 8, 16.3))
a.caixa("base_do_cabo", (6.8, .9, 14.8), (9.2, 1.7, 17.8), latao, "x", 22.5, (8, 8, 16.3))
a.caixa("guarda_baixo", (7.6, 4.3, 10.9), (8.4, 4.8, 15), aco)
a.caixa("guarda_frente", (7.6, 4.3, 10.4), (8.4, 7.2, 11), aco)
a.caixa("gatilho", (7.7, 5.2, 12.6), (8.3, 7.2, 13.2), latao, "x", -22.5, (8, 7.2, 12.9))
a.caixa("haste_da_coronha", (7.2, 8.4, 20), (8.8, 10, 25), aco)
a.caixa("coronha", (6.8, 5.6, 25), (9.2, 11.4, 27.2), borracha)
a.caixa("apoio_da_mao", (6.9, 4.7, -1.6), (9.1, 5.6, 6), borracha)
a.caixa("mira_tras", (7.7, 11.4, 17), (8.3, 12.8, 17.6), latao)
a.caixa("mira_frente", (7.8, 11.5, -6.9), (8.2, 13, -6.5), latao)
a.tubo("carretel", "x", (6.1, 13.6), 2.1, 9.6, 11.6, corda)                  # carretel do lado direito
a.tubo("aba_de_dentro", "x", (6.1, 13.6), 2.6, 9.3, 9.65, aco)
a.tubo("aba_de_fora", "x", (6.1, 13.6), 2.6, 11.55, 11.9, aco)
a.caixa("manivela", (11.9, 5.8, 13.3), (12.3, 8.8, 13.9), latao)
a.caixa("punho_da_manivela", (12.3, 8.2, 13.3), (13.6, 8.8, 13.9), borracha)
a.caixa("linha", (9.4, 7.9, -7), (9.65, 8.15, 13), corda)
for x in (6.35, 9.25):                                                       # elasticos esticados
    a.caixa("elastico", (x, 10.6, -6.6), (x + .4, 11, 10.6), elastico)
a.tubo("haste_do_arpao", "z", (8, 10), .5, -13, -7, aco)                      # arpao carregado
P = -15.9


def ponta(plano):
    def f(x, y, z, face):
        lado = abs((y - 10) if plano == "yz" else (x - 8))
        if face not in (("east", "west") if plano == "yz" else ("up", "down")):
            return None
        t = z - P                                                            # 0 na ponta
        if lado < .52 * t if t < 3.4 else (t - 3.4) * .9 + .3 < lado < 1.8 - (t - 3.4) * .1 or lado < .35:
            return mix(lamina(x, y, z, face), (240, 246, 248), .5 if lado > .4 * t else 0)
        return None
    return f


a.caixa("ponta_v", (7.85, 8.1, P), (8.15, 11.9, P + 5), ponta("yz"))
a.caixa("ponta_h", (6.1, 9.85, P), (9.9, 10.15, P + 5), ponta("xz"))
a.salvar({"thirdperson_righthand": {"rotation": [0, 0, 0], "translation": [0, 2, -3], "scale": [.7, .7, .7]},
          "thirdperson_lefthand": {"rotation": [0, 0, 0], "translation": [0, 2, -3], "scale": [.7, .7, .7]},
          "firstperson_righthand": {"rotation": [0, 2, 0], "translation": [1, 2.5, -2], "scale": [.75, .75, .75]},
          "firstperson_lefthand": {"rotation": [0, 2, 0], "translation": [1, 2.5, -2], "scale": [.75, .75, .75]},
          "ground": {"rotation": [0, 0, 0], "translation": [0, 3, 0], "scale": [.5, .5, .5]},
          "gui": {"rotation": [25, -125, 0], "translation": [-.5, -.5, 0], "scale": [.45, .45, .45]},
          "fixed": {"rotation": [0, 90, 0], "translation": [0, 0, 0], "scale": [.6, .6, .6]}})

# ------------------------------------------------------------ lanca de mergulho (corpo a corpo, em pe no eixo Y)
l = Item("lanca_mergulho", 4, 12)
madeira = lambda x, y, z, f: mix((104, 72, 42), (52, 32, 18), .7 if noise(x * 5, y * .5, z * 5) > .6 else noise(x * 3, y * .8, z * 3) * .5)
l.tubo("cabo", "y", (8, 8), .75, -13, 15, madeira)
l.tubo("punho", "y", (8, 8), 1, -3, 5, corda)
for y in (-3.6, 5):
    l.tubo("anel", "y", (8, 8), 1.15, y, y + .6, latao)
l.tubo("contrapeso", "y", (8, 8), 1.2, -15.2, -12.6, latao)
l.tubo("ponteira", "y", (8, 8), .6, -16, -15.2, aco)
l.tubo("encaixe", "y", (8, 8), 1.2, 12.6, 16.6, aco)
l.tubo("anel_amarelo", "y", (8, 8), 1.32, 13.4, 14.4, amarelo)
l.tubo("amarra", "y", (8, 8), 1.05, 10.6, 12.6, corda)


def folha(y, e):
    """meia largura da lamina; serrilhada embaixo, em ponta em cima."""
    t = (y - 16) / 15.8
    if not 0 <= t <= 1:
        return 0
    w = (1.1 + 1.9 * min(1, t / .22)) if t < .22 else 3 * (1 - ((t - .22) / .78) ** 1.7)
    return max(0, w * e - (.42 * ((y * 1.25) % 1) if .2 < t < .62 and e == 1 else 0))


def sh_folha(e):
    def f(x, y, z, face):
        w, d = folha(y, e), abs(x - 8)
        if face not in ("north", "south") or d > w:
            return None
        c = lamina(x, y, z, face)
        if e == 1:
            return mix(c, (244, 250, 252), .75) if d > w - .5 else c
        return mix(c, (70, 80, 88), .45 if d < .3 else .12)
    return f


l.caixa("fio", (4.8, 16, 7.85), (11.2, 31.9, 8.15), sh_folha(1))
l.caixa("lamina", (5.5, 16, 7.65), (10.5, 30, 8.35), sh_folha(.68))
l.caixa("nervura", (7.7, 16, 7.45), (8.3, 27, 8.55), aco)
for s in (-1, 1):                                                            # farpas laterais
    de, ate = sorted((8 + s * 1.1, 8 + s * 3.6))
    l.caixa("farpa", (de, 15.2, 7.7), (ate, 16.1, 8.3), aco, "z", s * -22.5 if s < 0 else -22.5, (8 + s * 1.1, 15.6, 8))
l.salvar({"thirdperson_righthand": {"rotation": [0, 90, 0], "translation": [0, 5, 1], "scale": [.9, .9, .9]},
          "thirdperson_lefthand": {"rotation": [0, 90, 0], "translation": [0, 5, 1], "scale": [.9, .9, .9]},
          "firstperson_righthand": {"rotation": [-20, 75, 0], "translation": [1, 3, 0], "scale": [.75, .75, .75]},
          "firstperson_lefthand": {"rotation": [-20, 75, 0], "translation": [1, 3, 0], "scale": [.75, .75, .75]},
          "ground": {"rotation": [0, 0, 90], "translation": [0, 2, 0], "scale": [.5, .5, .5]},
          "gui": {"rotation": [0, 0, -45], "translation": [0, 0, 0], "scale": [.46, .46, .46]},
          "fixed": {"rotation": [0, 180, -45], "translation": [0, 0, 0], "scale": [.6, .6, .6]}})

# ------------------------------------------------------------ arpao disparado (projetil, ponta para -Z)
m = Modelo("arpao", tw=64, res=4, seed=13)
haste = [m.cube("haste", -.5, 3.5, -8, 1, 1, 22, aco), m.cube("anel", -1, 3, 11, 2, 2, 1, latao), m.cube("anel", -1, 3, -8, 2, 2, 1, latao)]


def pt(plano):
    def f(x, y, z, face):
        lado, t = abs((y - 4) if plano == "yz" else x), z + 15
        if face not in (("east", "west") if plano == "yz" else ("up", "down")):
            return None
        if (lado < .5 * t) if t < 4 else (lado < .5 or (t - 4) * .8 + .4 < lado < 2.2):
            return mix(lamina(x, y, z, face), (240, 246, 248), .5 if lado > .36 * t else 0)
        return None
    return f


def argola(x, y, z, face):
    return corda(x, y, z, face) if face in ("east", "west") and .8 < math.hypot(y - 4, z - 15.5) < 1.5 else None


haste += [m.cube("ponta_v", -.5, 1, -15, 1, 6, 7, pt("yz"), infl=-.3), m.cube("ponta_h", -3, 3.5, -15, 6, 1, 7, pt("xz"), infl=-.3),
          m.cube("argola", -.5, 2, 14, 1, 4, 3, argola, infl=-.2)]
m.salvar([m.bone("arpao", (0, 4, 0), haste)])
