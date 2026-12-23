"""Radar de mao. Precisa das silhuetas em radar/silhuetas/*.png (feitas com previa_blender.py e RECORTE=128).
Gera radar.bbmodel/.json/.png e, na pasta radar/, uma tela animada (.png em tira + .mcmeta) e um radar_*.json para cada criatura."""
import glob, json, math, os
from PIL import Image
from base_modelo import HERE, mix, noise
from gerar_itens import amarelo, aco, borracha, escuro, mostra, vermelho
from item import Item

P, N, VARRE, PASTA = 96, 40, 26, os.path.join(HERE, "radar")


def silhueta(nome):
    if nome == "vazio":
        return [[0] * P for _ in range(P)]
    a = Image.open(os.path.join(PASTA, "silhuetas", nome + ".png")).convert("RGBA").getchannel("A")
    k = int(P * .84)
    a = a.resize((k, k), Image.LANCZOS)
    t = Image.new("L", (P, P), 0)
    t.paste(a, ((P - k) // 2, (P - k) // 2))
    return [[t.getpixel((x, y)) / 255 for x in range(P)] for y in range(P)]


def quadro(s, q):
    """as linhas verdes descem e pintam a tela; no fim fica so a sombra do bicho."""
    linha = (q + 1) / VARRE * (P + 4)
    im = Image.new("RGB", (P, P))
    px = im.load()
    pulso = .06 * math.sin((q - VARRE) * .9) if q >= VARRE else 0
    for y in range(P):
        for x in range(P):
            grade = x % 24 == 0 or y % 24 == 0
            if y > linha:
                c = (6, 34, 16) if grade else (3, 14, 8)
            else:
                n = noise(x * .35, y * .35, 3) * .25 + (.12 if y % 3 == 0 else 0)
                c = mix((64, 214, 96), (22, 110, 48), n + pulso + .12)
                c = mix(c, (150, 250, 170), .25) if grade else c
                c = mix(c, (2, 24, 12), s[y][x] * .95)
                d = linha - y
                if d < 3:
                    c = (206, 255, 214)
                elif d < 26:
                    c = mix(c, (130, 255, 150), .5 * (1 - d / 26) + (.25 if int(d) % 5 == 0 else 0))
            px[x, y] = tuple(int(v) for v in c)
    return im


nomes = ["vazio"] + sorted(os.path.splitext(os.path.basename(f))[0] for f in glob.glob(os.path.join(PASTA, "silhuetas", "*.png")))
telas = {}
for nome in nomes:
    s = silhueta(nome)
    qs = [quadro(s, q) for q in range(N)]
    tira = Image.new("RGB", (P, P * N))
    for i, q in enumerate(qs):
        tira.paste(q, (0, P * i))
    f = os.path.join(PASTA, f"radar_tela_{nome}.png")
    tira.save(f, optimize=True)
    json.dump({"animation": {"frametime": 2}}, open(f + ".mcmeta", "w"))
    telas[nome] = qs

a = Item("radar", 6, 52)
fim = telas["leviatan"][-1]
a.caixa("corpo", (1.5, 3, 6.6), (14.5, 17, 9.4), lambda x, y, z, f: amarelo(x, y, z))
for x in (1, 13.4):                                                          # protecao de borracha
    a.caixa("protecao", (x, 2.6, 6.3), (x + 1.6, 17.4, 9.7), borracha)
a.caixa("moldura", (2.8, 6.2, 9.4), (13.2, 16.6, 9.8), escuro)
a.caixa("tela", (3.4, 6.8, 9.8), (12.6, 16, 9.9), lambda x, y, z, f: fim.getpixel((min(P - 1, int((x - 3.4) / 9.2 * P)), min(P - 1, int((16 - y) / 9.2 * P))))
        if f == "south" else (10, 14, 12))
for i, c in enumerate((vermelho, aco, aco)):
    a.caixa("botao", (3.4 + i * 1.9, 4, 9.4), (4.8 + i * 1.9, 5.2, 9.8), c)
a.tubo("seletor", "z", (11.4, 4.7), .9, 9.4, 10.1, borracha)
a.tubo("antena", "y", (12.4, 8), .35, 17, 22, borracha)
a.tubo("sensor", "y", (5.4, 8), 1.1, 17, 18.4, aco)
a.tubo("cabo", "y", (8, 8), 1.15, -4, 3, borracha)
d = mostra(e=.62, y=4)
d["firstperson_righthand"] = {"rotation": [0, 0, 0], "translation": [-2, 3.4, 0], "scale": [.85] * 3}
d["firstperson_lefthand"] = d["firstperson_righthand"]
a.salvar(d)
js = json.load(open(os.path.join(HERE, "radar.json"), encoding="utf-8"))
i = next(k for k, p in enumerate(a.pecas) if p["nome"] == "tela")
js["elements"][i]["faces"]["south"] = {"uv": [0, 0, 16, 16], "texture": "#1"}
for nome in nomes:
    js["textures"]["1"] = f"item/radar_tela_{nome}"
    json.dump(js, open(os.path.join(PASTA, f"radar_{nome}.json"), "w", encoding="utf-8"))
print("telas:", ", ".join(nomes))
