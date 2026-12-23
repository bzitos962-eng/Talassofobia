"""Lampada giratoria do farol: base parada (bloco) e lente que gira (desenhada por LuzDoFarol.java). uso: python gerar_farol_luz.py <assets/talassofobia_mundo>
Pecas "brilho_" tem luz propria. A lente e desenhada 1,5 vez maior no jogo; os fachos saem dos dois vidros, norte e sul."""
import json, math, os, shutil, sys
from base_modelo import HERE, fbm, mix, noise
from item import Item

hyp = math.hypot


def gasto(a, k=.64, fer=(70, 110, 92)):
    return lambda x, y, z, f=None: mix(mix(a, (18, 20, 22), noise(x * 3, y * 3, z * 3) * .3), fer, min(.8, max(0, fbm(x * .4, y * .35, z * .4) - k) * 6))


latao, latao2 = gasto((196, 148, 66)), gasto((148, 106, 46), .6)                # o latao velho fica esverdeado
ferro = gasto((74, 80, 84), .6, (126, 68, 36))
escuro = gasto((38, 42, 46), .7, (110, 60, 34))

# ================================================================ base
B = Item("farol_base", 4, 61)
B.tubo("pe", "y", (8, 8), 8, 0, 2.5, ferro)
B.tubo("corpo", "y", (8, 8), 5.6, 2.5, 11, lambda x, y, z, f: mix(ferro(x, y, z), (14, 16, 18), .6) if f not in ("up", "down") and y % 2 < .5 else ferro(x, y, z))
B.tubo("anel", "y", (8, 8), 6.6, 9.4, 11.2, latao2)
for k in range(4):                                                              # dentes da engrenagem
    for e, a in (("y", 0), ("y", 45)):
        dx, dz = ((6.6, 0), (-6.6, 0), (0, 6.6), (0, -6.6))[k]
        B.caixa("dente", (8 + dx - .8, 11.3, 8 + dz - .8), (8 + dx + .8, 13, 8 + dz + .8), latao, e if a else None, a, (8, 12, 8))
B.tubo("engrenagem", "y", (8, 8), 6.2, 11.3, 13, latao)
B.tubo("eixo", "y", (8, 8), 3, 13, 16, lambda x, y, z, f: (170, 176, 178) if y % 1 < .5 else (120, 126, 130))
B.caixa("motor", (5.6, 2.5, -.2), (10.4, 8, 3), lambda x, y, z, f: mix(escuro(x, y, z), (10, 12, 14), .7) if f == "north" and 3.4 < y < 7 and y % 1 < .45 else escuro(x, y, z))
B.caixa("brilho_painel", (7.2, 7.1, -.4), (8.8, 7.7, -.2), lambda x, y, z, f: (255, 90, 50))
B.caixa("cano", (10.4, 3.4, .8), (12.6, 4.6, 2), latao2)

# ================================================================ lente (gira)
L = Item("farol_lente", 4, 62)
CY = 14.5
L.tubo("prato", "y", (8, 8), 15, 0, 1.4, latao2)
L.tubo("prato_alto", "y", (8, 8), 13.4, 1.4, 2.6, latao)
L.tubo("teto", "y", (8, 8), 14, 26.4, 28, latao)
L.tubo("teto2", "y", (8, 8), 9.5, 28, 29.4, latao2)
L.tubo("ponta", "y", (8, 8), 4, 29.4, 30.6, latao)
for x in (-3.6, 17.8):
    for z in (-3.6, 17.8):
        L.caixa("coluna", (x, 2.6, z), (x + 1.8, 26.4, z + 1.8), latao)
L.tubo("brilho_lampada", "y", (8, 8), 3.6, 7, 22, lambda x, y, z, f: mix((255, 250, 226), (255, 214, 120), abs(y - CY) / 9))
L.tubo("soquete", "y", (8, 8), 4.4, 2.6, 7, escuro)
L.tubo("soquete", "y", (8, 8), 4.4, 22, 26.4, escuro)


def vidro(x, y, z, f):
    """lente de Fresnel: aneis de vidro em degraus"""
    r = hyp(x - 8, y - CY)
    if f not in ("north", "south"):
        return latao(x, y, z)
    if r > 10.6:
        return latao(x, y, z)
    a = (r % 1.7) / 1.7
    c = mix((255, 244, 196), (244, 178, 84), min(1, r / 11))
    if a < .16:
        return mix(c, (120, 84, 40), .55)
    return mix(c, (255, 255, 244), .55 * (1 - a))


for z0, z1, olho0, olho1 in ((-5.4, -3.8, -6.6, -5.4), (19.8, 21.4, 21.4, 22.6)):
    L.tubo("brilho_vidro", "z", (8, CY), 11.4, z0, z1, vidro)
    L.tubo("brilho_olho", "z", (8, CY), 3.2, olho0, olho1, lambda x, y, z, f: mix((255, 255, 246), (255, 222, 140), hyp(x - 8, y - CY) / 3.4))


def lado(x, y, z, f):
    if f in ("east", "west"):
        if y % 2.4 < .5:
            return mix(latao2(x, y, z), (20, 16, 10), .6)
        if abs(z - 8) < .5 or abs(abs(z - 8) - 6) < .4:
            return latao(x, y, z)
        return mix((236, 206, 140), (150, 112, 58), abs(z - 8) / 8)
    return latao2(x, y, z)


for x0, x1 in ((-4.4, -3.2), (19.2, 20.4)):                                     # chapas que fecham os lados sem luz
    L.caixa("lado", (x0, 3.4, -1.6), (x1, 25.6, 17.6), lado)
for y in (2.6, 25.2):
    for z in (-4.6, 19.6):
        L.caixa("travessa", (-1.8, y, z), (17.8, y + 1.2, z + 1), latao2)

GUI = {"gui": {"rotation": [20, 30, 0], "translation": [0, -2.4, 0], "scale": [.42] * 3}, "ground": {"translation": [0, 3, 0], "scale": [.2] * 3}, "fixed": {"scale": [.35] * 3},
       "thirdperson_righthand": {"rotation": [75, 45, 0], "translation": [0, 2.5, 0], "scale": [.25] * 3}, "firstperson_righthand": {"rotation": [0, 45, 0], "scale": [.25] * 3}}
B.salvar({})
L.salvar(GUI)

# ================================================================ arquivos do jogo
A = sys.argv[1]


def grava(caminho, dado):
    p = os.path.join(A, caminho)
    os.makedirs(os.path.dirname(p), exist_ok=True)
    open(p, "w", encoding="utf-8", newline="\n").write(json.dumps(dado, ensure_ascii=False))


for item, display in ((B, {}), (L, GUI)):
    q = json.load(open(os.path.join(HERE, item.nome + ".json"), encoding="utf-8"))
    es = [dict(e, shade=False, neoforge_data={"block_light": 15, "sky_light": 15}) if p["nome"].startswith("brilho_") else e for p, e in zip(item.pecas, q["elements"])]
    t = "talassofobia_mundo:block/" + item.nome
    grava(f"models/block/{item.nome}.json", {"parent": "block/block", "ambientocclusion": False, "textures": {"0": t, "particle": t}, "elements": es, **({"display": display} if display else {})})
    os.makedirs(os.path.join(A, "textures/block"), exist_ok=True)
    shutil.copy(os.path.join(HERE, item.nome + ".png"), os.path.join(A, "textures/block", item.nome + ".png"))
grava("models/item/luz_farol.json", {"parent": "talassofobia_mundo:block/farol_lente"})
grava("blockstates/luz_farol.json", {"variants": {"": {"model": "talassofobia_mundo:block/farol_base"}}})
for l, n in (("pt_br", "Lâmpada do farol"), ("en_us", "Lighthouse lamp")):
    p = os.path.join(A, "lang", l + ".json")
    t = json.load(open(p, encoding="utf-8"))
    t["block.talassofobia_mundo.luz_farol"] = n
    open(p, "w", encoding="utf-8", newline="\n").write(json.dumps(t, ensure_ascii=False, indent=1))
