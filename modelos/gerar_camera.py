"""Camera de mergulho (item de mao): caixa estanque amarela, lente atras de vidro, dois flashes nos bracos e telinha atras.
Frente (lente) = norte; costas (tela) = sul, virada para quem segura. Gera camera_mergulho.bbmodel/.json/.png"""
import math
from base_modelo import mix, noise
from gerar_itens import amarelo, aco, borracha, escuro, mostra, vermelho
from item import Item

LX, LY = 7.4, 8.2                                                            # centro da lente
a = Item("camera_mergulho", 8, 77)


def corpo(x, y, z, f):
    c = amarelo(x, y, z)
    if f == "north" and 12 < x < 14.4 and 4.4 < y < 5.6:                     # etiqueta 017
        return (34, 32, 28) if int((x - 12) * 4) % 3 and 4.7 < y < 5.3 else (214, 206, 180)
    if abs(z - 8.2) < .16 and f in ("up", "east", "west", "down"):           # emenda das duas metades da caixa
        return (46, 40, 22)
    return c


def lente(x, y, z, f):
    r = math.hypot(x - LX, y - LY)
    if f != "north":
        return (18, 20, 22)
    if r > 2.75:
        return (30, 33, 36) if int(math.atan2(y - LY, x - LX) * 14) % 2 else (54, 58, 62)
    if math.hypot(x - LX + 1, y - LY - 1.1) < .55:                           # reflexo
        return (226, 240, 246)
    if math.hypot(x - LX - .9, y - LY + 1) < .3:
        return (128, 160, 190)
    c = mix((8, 8, 14), (44, 30, 86), min(1, r / 1.7) ** 2)
    c = mix(c, (22, 96, 112), max(0, 1 - abs(r - 1.9) / .35))
    return mix(c, (96, 60, 140), max(0, 1 - abs(r - 2.5) / .25) * .7)


def luz(x, y, z, f, cx):
    if f != "north":
        return borracha(x, y, z, f)
    r = max(abs(x - cx) / 1.5, abs(y - 16) / 1.5)
    if r > .82:
        return (190, 194, 198)
    c = mix((250, 248, 226), (206, 214, 214), r)
    return mix(c, (150, 158, 164), .45) if int(x * 8) % 4 == 0 or int(y * 8) % 4 == 0 else c


def tela(x, y, z, f):
    if f != "south":
        return (12, 14, 16)
    u, v = (x - 4) / 5.6, (y - 5.6) / 4.6
    c = mix((8, 26, 40), (24, 74, 92), v)
    if min(u, 1 - u) < .16 and min(v, 1 - v) < .1 or min(u, 1 - u) < .08 and min(v, 1 - v) < .2:
        return (222, 232, 226)                                               # cantos do enquadramento
    if abs(u - .5) < .02 and abs(v - .5) < .1 or abs(v - .5) < .025 and abs(u - .5) < .08:
        return (222, 232, 226)
    return (216, 40, 34) if math.hypot(u - .84, v - .78) < .05 else c


a.caixa("caixa", (1.6, 3.6, 5.8), (14.6, 12.6, 10.6), corpo)
a.caixa("tampa", (2.2, 12.6, 6.4), (14, 13.2, 10), lambda x, y, z, f: amarelo(x, y, z))
a.caixa("friso", (1.3, 3.3, 7.9), (14.9, 12.9, 8.5), borracha)
for x in (1.3, 13.9):
    for y in (3.3, 11.9):                                                    # cantos de borracha
        a.caixa("canto", (x, y, 5.5), (x + 1, y + 1, 10.9), borracha)
a.tubo("aro", "z", (LX, LY), 4, 4.6, 5.8, aco)
a.tubo("porta_da_lente", "z", (LX, LY), 3.6, 2.4, 4.6, borracha)
a.tubo("lente", "z", (LX, LY), 3.2, 2.1, 2.4, lente)
for i in range(4):                                                           # parafusos do aro
    q = math.pi / 4 + i * math.pi / 2
    px, py = LX + 3.75 * math.cos(q), LY + 3.75 * math.sin(q)
    a.caixa("parafuso", (px - .3, py - .3, 4.3), (px + .3, py + .3, 4.6), lambda x, y, z, f: (196, 200, 204))
a.caixa("visor", (5.6, 13.2, 7), (9.2, 14.8, 10.9), escuro)
a.caixa("vidro_do_visor", (6.1, 13.6, 10.9), (8.7, 14.5, 11), lambda x, y, z, f: (70, 104, 120) if x + y < 21.6 else (150, 184, 196))
a.tubo("disparador", "y", (12.4, 7.4), .8, 13.2, 14, aco)
a.tubo("botao_disparador", "y", (12.4, 7.4), .6, 14, 14.5, vermelho)
a.tubo("seletor", "y", (3.8, 7.6), 1, 13.2, 13.9, borracha)
for x0, x1 in ((-1.6, .4), (15.8, 17.8)):                                    # punhos e bracos de luz
    cx = (x0 + x1) / 2
    a.caixa("punho", (x0, 4.4, 7.2), (x1, 11.6, 9.4), lambda x, y, z, f: mix(borracha(x, y, z, f), (8, 8, 9), .5 if int(y * 2) % 2 else 0))
    b0, b1 = (x1, 1.8) if x0 < 0 else (14.4, x0)
    for y in (4.6, 10.2):
        a.caixa("suporte", (min(b0, b1), y, 7.7), (max(b0, b1), y + 1, 8.9), aco)
    a.tubo("braco", "y", (cx, 8.3), .45, 11.6, 14.6, aco)
    a.caixa("junta", (cx - .7, 13.9, 7.6), (cx + .7, 15.1, 9), borracha)
    a.caixa("flash", (cx - 1.9, 14.1, 5.2), (cx + 1.9, 17.9, 8), borracha)
    a.caixa("luz", (cx - 1.5, 14.5, 4.9), (cx + 1.5, 17.5, 5.2), lambda x, y, z, f, cx=cx: luz(x, y, z, f, cx))
a.caixa("moldura_tela", (3.4, 5, 10.6), (10.2, 10.8, 11), escuro)
a.caixa("tela", (4, 5.6, 11), (9.6, 10.2, 11.1), tela)
for i in range(3):
    a.caixa("botao", (11.4, 5.4 + i * 1.8, 10.6), (12.8, 6.5 + i * 1.8, 11), vermelho if i == 2 else aco)
d = mostra(e=.62, y=3)
for m in ("firstperson_righthand", "firstperson_lefthand"):
    d[m] = {"rotation": [0, 0, 0], "translation": [-1.5, 2.2, 0], "scale": [.72] * 3}
d["gui"] = {"rotation": [22, 205, 0], "translation": [0, -1, 0], "scale": [.72] * 3}      # icone mostra a frente, com a lente
a.salvar(d)