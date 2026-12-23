"""Radio da base: bloco com modelo, textura e estados. uso: python gerar_radio.py <assets/talassofobia_mundo>
Frente = -Z (norte). Parte de radio_base (gerar_itens.py), com o dobro de detalhe. Pecas "brilho_" tem luz propria; "_lig" so aparece com o radio chamando, "_des" so parado."""
import json, math, os, shutil, sys
from base_modelo import HERE, fbm, mix, noise
from item import Item

hyp = math.hypot
R = Item("radio_v2", 8, 51)


def gasto(a, k=.62, fer=(126, 68, 36)):
    return lambda x, y, z, f=None: mix(mix(a, (18, 20, 22), noise(x * 4, y * 4, z * 4) * .28), fer, min(.85, max(0, fbm(x * .5, y * .4, z * .5) - k) * 6))


def borracha(x, y, z, f=None):
    return mix((24, 26, 30), (54, 57, 62), noise(x * 2, y * 2, z * 2) * .8)


aco, latao, escuro = gasto((160, 168, 172), .68), gasto((198, 152, 68), .7), gasto((50, 56, 60), .7)
verde, claro = gasto((66, 86, 74), .6), gasto((92, 112, 98), .66)
LET = {c: v for c, v in {"0": "111101101101111", "1": "010110010010111", "2": "111001111100111", "4": "101101111001001", "5": "111100111001111", "6": "111100111101111",
                         "7": "111001010010010", "8": "111101111101111", "9": "111101111001111", "M": "101111111101101", "A": "010101111101101", "R": "110101110101101",
                         "I": "111010010010111", "N": "110101101101101", "H": "101101111101101", "V": "101101101101010", "O": "111101101101111", "L": "100100100100111"}.items()}


def letra(txt, u, v, passo):
    """u para a direita e v para baixo, a partir do canto do texto; passo = tamanho de um ponto."""
    i, j = math.floor(u / passo), math.floor(v / passo)
    return 0 <= j < 5 and 0 <= i < len(txt) * 4 - 1 and i % 4 < 3 and LET.get(txt[i // 4], "0" * 15)[j * 3 + i % 4] == "1"


# ---------------------------------------------------------------- corpo
def corpo(x, y, z, f):
    c = verde(x, y, z)
    if f in ("east", "west"):
        if 3 < y < 9 and 6 < z < 12:
            return mix(c, (12, 16, 15), .85) if y % 1 < .5 else claro(x, y, z)
    if f == "south":
        if 3 < x < 13 and 2.4 < y < 9 and y % 1 < .38:
            return mix(c, (12, 16, 15), .85)
    if f in ("north", "south", "east", "west"):                            # tinta gasta nas quinas
        w = min(x - .5, 15.5 - x) if f in ("north", "south") else min(z - 4.5, 13.5 - z)
        b = min(w, y - .6, 11 - y)
        if b < .3 and noise(x * 3, y * 3, z * 3) > .45:
            return mix(c, (168, 172, 166), .6)
    return c


R.caixa("corpo", (.5, .6, 4.5), (15.5, 11, 13.5), corpo)
U = lambda x: 15.5 - x                                                      # da esquerda para a direita de quem olha


def painel(x, y, z, f):
    u, c = U(x), claro(x, y, z)
    if f != "north":
        return verde(x, y, z)
    if letra("MARINHA", u - .95, 2.6 - y, .125):
        return (226, 222, 200)
    if 7.3 < u < 14.1 and abs(y - 7.02) < .07:
        return mix(c, (20, 26, 24), .7)
    if any(abs(u - k) < .07 and 4.1 < y < 4.4 for k in (8.1, 10.8, 13.2)):   # risco em cima de cada botao
        return (226, 222, 200)
    return c


R.caixa("painel", (.9, 1, 4.25), (15.1, 10.6, 4.5), painel)
for x, y in ((1.25, 1.3), (14.35, 1.3), (1.25, 9.9), (14.35, 9.9)):
    R.caixa("parafuso", (x, y, 4.1), (x + .4, y + .4, 4.25), lambda x, y, z, f, cx=x + .2, cy=y + .2: (52, 54, 54) if f == "north" and abs((x - cx) - (y - cy)) < .07 else aco(x, y, z))
for x in (.35, 14.75):                                                      # cantoneiras
    for z in (4.05, 12.75):
        for y in (.5, 9.9):
            R.caixa("cantoneira", (x, y, z), (x + .9, y + 1.2, z + .9), escuro)
for x in (1.4, 12.6):
    for z in (5.4, 11):
        R.caixa("pe", (x, 0, z), (x + 1.5, .6, z + 1.5), borracha)


# ---------------------------------------------------------------- alto-falante
def tela(x, y, z, f):
    r = hyp(U(x) - 3.9, y - 6.4)
    if f != "north" or r > 2.45:
        return aco(x, y, z)
    if r < .75:
        return mix((60, 64, 66), (30, 32, 34), r)
    return (10, 12, 12) if (int(U(x) * 4) + int(y * 4)) % 2 else mix((112, 118, 114), (60, 66, 64), r / 2.5)


R.tubo("alto_falante", "z", (15.5 - 3.9, 6.4), 2.8, 3.95, 4.25, tela)

# ---------------------------------------------------------------- mostrador
for de, ate in (((1.3, 9.75, 3.85), (8.3, 10.1, 4.25)), ((1.3, 7.3, 3.85), (8.3, 7.65, 4.25)), ((1.3, 7.65, 3.85), (1.65, 9.75, 4.25)), ((7.95, 7.65, 3.85), (8.3, 9.75, 4.25))):
    R.caixa("moldura", de, ate, escuro)


def mostrador(x, y, z, f):
    u = 7.95 - x
    c = mix((206, 240, 150), (120, 190, 96), abs(y - 8.7) * .5 + abs(u - 3.1) * .09)
    if abs(u - 3.6) < .09:
        return (214, 40, 30)
    if y > 9.25 and u % .5 < .125 or y > 8.95 and u % 1 < .125:
        return (30, 52, 32)
    for i, n in enumerate(("4", "6", "8", "10", "12")):
        if letra(n, u - .55 - i * 1.15, 8.75 - y, .125):
            return (30, 52, 32)
    return (30, 52, 32) if abs(y - 7.88) < .07 and u % .25 < .125 else c


R.caixa("brilho_mostrador", (1.65, 7.65, 4.05), (7.95, 9.75, 4.25), mostrador)


# ---------------------------------------------------------------- medidor de sinal, luzes e chaves
def medidor(alto):
    def f_(x, y, z, f):
        dx, dy = 6.9 - x, y - 4.75                                          # eixo embaixo, no meio
        a, r = math.degrees(math.atan2(dx - 0, dy)), hyp(dx, dy)
        if r < 1.5 and abs(a - (38 if alto else -42)) < 5 + 4 / max(.2, r):
            return (24, 22, 20)
        if 1.3 < r < 1.5:
            return (206, 40, 30) if a > 20 else (40, 40, 36)
        return mix((250, 232, 180), (226, 190, 110), r * .4)
    return f_


R.caixa("caixa_medidor", (5.5, 4.45, 3.95), (8.3, 6.75, 4.25), escuro)
R.caixa("brilho_medidor_des", (5.75, 4.7, 3.85), (8.05, 6.5, 3.95), medidor(False))
R.caixa("brilho_medidor_lig", (5.75, 4.7, 3.85), (8.05, 6.5, 3.95), medidor(True))
R.caixa("aro_luz", (3.95, 5.35, 4.05), (4.95, 6.35, 4.25), aco)
R.caixa("luz_des", (4.15, 5.55, 3.75), (4.75, 6.15, 4.05), lambda x, y, z, f: (92, 24, 20))
R.caixa("brilho_luz_lig", (4.1, 5.5, 3.7), (4.8, 6.2, 4.05), lambda x, y, z, f: mix((255, 120, 90), (255, 40, 26), hyp(x - 4.45, y - 5.85) * 2.2))
for x, a in ((3, 22.5), (1.75, -22.5)):
    R.caixa("base_chave", (x - .1, 5.2, 4.1), (x + .8, 6.5, 4.25), escuro)
    R.caixa("chave", (x + .2, 5.7, 3.3), (x + .5, 6, 4.15), aco, "x", a, (x + .35, 5.85, 4.15))

# ---------------------------------------------------------------- botoes
for u, r in ((8.1, 1.05), (10.8, .8), (13.2, .8)):
    x = 15.5 - u
    R.tubo("saia", "z", (x, 2.85), r + .18, 4.02, 4.25, escuro)
    R.tubo("botao", "z", (x, 2.85), r, 3.3, 4.05, lambda x, y, z, f: latao(x, y, z) if f == "north" else mix(latao(x, y, z), (40, 28, 12), .55 if (x * 3 + y * 3) % 1 < .5 else .1))
    R.caixa("risco", (x - .1, 2.85, 3.2), (x + .1, 2.85 + r * .9, 3.32), borracha)

# ---------------------------------------------------------------- alca, antena e telefone
for x in (3, 12.2):
    R.caixa("alca", (x, 11, 8.5), (x + .8, 12.6, 9.3), aco)
R.caixa("alca", (3, 12.4, 8.4), (13, 13.2, 9.4), lambda x, y, z, f: borracha(x, y, z) if x % .75 < .55 else (14, 15, 17))
R.tubo("base_da_antena", "y", (1.8, 12), .6, 11, 12.2, borracha)
R.tubo("antena", "y", (1.8, 12), .26, 12, 19, aco)
R.tubo("antena", "y", (1.8, 12), .19, 19, 25, aco)
R.tubo("ponta", "y", (1.8, 12), .34, 25, 25.7, latao)
R.caixa("gancho", (15.5, 6, 6.6), (16, 9.6, 9.4), aco)
R.caixa("fone", (16, 3.4, 7.2), (17.4, 10.4, 8.8), borracha)
for y in (2.4, 9.4):
    R.caixa("fone_ponta", (15.9, y, 6.8), (18, y + 2, 9.2), lambda x, y, z, f: (8, 9, 10) if f == "west" and int(y * 4) % 2 and int(z * 4) % 2 else borracha(x, y, z))
for i in range(6):
    R.caixa("fio", (16.2, .4 + i * .34, 9.4 + (i % 2) * .5), (16.8, .7 + i * .34, 10.4 + (i % 2) * .5), borracha)

R.salvar({"gui": {"rotation": [20, 205, 0], "translation": [0, -1.5, 0], "scale": [.58] * 3}, "ground": {"translation": [0, 3, 0], "scale": [.3] * 3}, "fixed": {"scale": [.5] * 3},
          "thirdperson_righthand": {"rotation": [75, 45, 0], "translation": [0, 2.5, 0], "scale": [.375] * 3}, "firstperson_righthand": {"rotation": [0, 205, 0], "scale": [.4] * 3}})

# ================================================================ arquivos do jogo
A = sys.argv[1]
q = json.load(open(os.path.join(HERE, "radio_v2.json"), encoding="utf-8"))


def grava(caminho, dado):
    p = os.path.join(A, caminho)
    os.makedirs(os.path.dirname(p), exist_ok=True)
    open(p, "w", encoding="utf-8", newline="\n").write(json.dumps(dado, ensure_ascii=False, indent=None))


for nome, fora in (("radio", "_lig"), ("radio_ligado", "_des")):
    es = []
    for p, e in zip(R.pecas, q["elements"]):
        if p["nome"].endswith(fora):
            continue
        e = dict(e)
        if p["nome"].startswith("brilho_"):
            n = 15 if nome == "radio_ligado" else 12
            e.update(shade=False, neoforge_data={"block_light": n, "sky_light": n})
        es.append(e)
    grava(f"models/block/{nome}.json", {"parent": "block/block", "ambientocclusion": False, "textures": {"0": "talassofobia_mundo:block/radio", "particle": "talassofobia_mundo:block/radio"}, "elements": es, "display": q["display"]})
grava("models/item/radio.json", {"parent": "talassofobia_mundo:block/radio"})
grava("blockstates/radio.json", {"variants": {f"facing={f},ligado={l}": {"model": "talassofobia_mundo:block/radio" + ("_ligado" if l == "true" else ""), **({"y": g} if g else {})}
                                              for f, g in (("north", 0), ("east", 90), ("south", 180), ("west", 270)) for l in ("false", "true")}})
os.makedirs(os.path.join(A, "textures/block"), exist_ok=True)
shutil.copy(os.path.join(HERE, "radio_v2.png"), os.path.join(A, "textures/block/radio.png"))
for l, n in (("pt_br", "Rádio"), ("en_us", "Radio")):
    p = os.path.join(A, "lang", l + ".json")
    t = json.load(open(p, encoding="utf-8"))
    t["block.talassofobia_mundo.radio"] = n
    json.dump(t, open(p, "w", encoding="utf-8", newline="\n"), ensure_ascii=False, indent=1)