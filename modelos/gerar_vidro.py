"""python -B gerar_vidro.py <pasta assets/minecraft> <previa.png> : vidro e vidraca transparentes, so com uma linha fina e fraca em volta.
O vidro do jogo so aceita ponto que aparece ou some; os modelos daqui pedem render_type translucent, que aceita meio transparente.
Pontinhos soltos nao: o usuario achou que parecia neve."""
import json, os, sys
from PIL import Image
A = sys.argv[1]
os.makedirs(A + "/textures/block", exist_ok=True); os.makedirs(A + "/models/block", exist_ok=True)
COR, FORCA = (150, 188, 198), 72                              # FORCA de 0 a 255
v = Image.new("RGBA", (16, 16), COR + (0,))
for i in range(16):
    for p in ((i, 0), (i, 15), (0, i), (15, i)):
        v.putpixel(p, COR + (FORCA,))
v.save(A + "/textures/block/glass.png")
Image.new("RGBA", (16, 16), COR + (FORCA // 2,)).save(A + "/textures/block/glass_pane_top.png")
def modelo(nome, pai, **t):
    open(f"{A}/models/block/{nome}.json", "w", newline="\n").write(json.dumps({"parent": pai, "render_type": "minecraft:translucent", "textures": {n: "minecraft:block/" + x for n, x in t.items()}}, indent=1))
modelo("glass", "minecraft:block/cube_all", all="glass")
for p in ("post", "side", "side_alt", "noside", "noside_alt"):
    t = {"pane": "glass"} if p.startswith("noside") else {"pane": "glass", "edge": "glass_pane_top"}
    modelo("glass_pane_" + p, "minecraft:block/template_glass_pane_" + p, **t)
f = Image.new("RGBA", (80, 64), (22, 62, 84, 255))
for x in range(4):                                            # a ultima coluna e agua sem vidro
    for y in range(4):
        f.alpha_composite(v, (x * 16, y * 16))
f.resize((800, 640), Image.NEAREST).save(sys.argv[2])