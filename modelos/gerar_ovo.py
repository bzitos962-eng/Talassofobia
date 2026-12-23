"""Ovo do Leviata: textura do corpo, textura do brilho, icone do item e textos. uso: python gerar_ovo.py <assets/talassofobia_mundo> [previa.png]"""
import sys, os, json
import numpy as np
from PIL import Image
A = sys.argv[1]; N = 256; r = np.random.default_rng(17)
v, u = np.mgrid[0:N, 0:N] / N
# escamas de ouro em fileiras, como as do Leviata, com sujeira do mar nos vaos
FX, FY = 14, 15
lin = v * FY; f0 = np.floor(lin); tom = np.zeros((N, N)); vao = np.zeros((N, N)); feito = np.zeros((N, N), bool)
for k in (1, 0):                                              # cada escama cobre a de baixo
    f = f0 - k + 1; cx = (u * FX + .5 * (f % 2)); i = np.floor(cx); x = cx - i - .5; y = lin - f + 1
    forma = (x / .5) ** 2 + np.clip((y - .75) / .62, 0, 9) ** 2
    ok = ~feito & (forma < 1) & (y > -.2)
    acaso = r.random((FX + 2, FY + 4))[(i % FX).astype(int), (f + 1).astype(int)]
    tom = np.where(ok, .50 + .30 * y / 1.4 + .16 * (acaso - .5) - .34 * abs(x) + .30 * np.exp(-((forma - .80) / .07) ** 2), tom)
    vao = np.where(ok, np.clip((forma - .86) / .14, 0, 1), vao); feito |= ok
tom = np.where(feito, tom, .12); vao = np.where(feito, vao, 1)
n = sum(np.sin(2 * np.pi * (k * u + r.random()) + 5 * k * v + r.random() * 6) / k for k in (1, 2, 3, 5, 8)) / 2
esc, med, cla = (np.array(q, float) for q in ((66, 34, 6), (206, 142, 26), (255, 232, 130)))
q = np.clip(tom + .07 * n, 0, 1)[..., None]
cor = np.where(q < .5, esc + (med - esc) * q * 2, med + (cla - med) * (q - .5) * 2)
musgo = np.clip(vao * .7 + np.clip(n - .75, 0, 1) * .8, 0, .8)[..., None]
cor = cor * (1 - musgo) + np.array([22, 40, 34.]) * musgo
brilho = (vao * .34 + np.clip(tom - .62, 0, 1) * .9)[..., None] * np.array([255, 170, 50.])   # luz quente entre as escamas e nos realces
sal = lambda a, *p: Image.fromarray(np.clip(a, 0, 255).astype('u1')).save(os.path.join(A, 'textures', *p))
sal(np.dstack([cor, np.full((N, N), 255)]), 'entity', 'ovo_leviata.png'); sal(np.dstack([brilho, np.full((N, N), 255)]), 'entity', 'ovo_leviata_brilho.png')
def vista(t):                                                 # o ovo de frente, para o icone
    y, x = np.mgrid[0:t, 0:t] / (t - 1.); a = 1 - (y - .03) / .94
    raio = .37 * np.sqrt(np.clip(1 - (2 * a - 1) ** 2, 0, 1)) * (1.13 - .30 * a)
    k = (x - .5) / np.maximum(raio, 1e-6); ok = (abs(k) < 1) & (a > 0) & (a < 1); k = np.clip(k, -1, 1)
    U = ((.5 + np.arcsin(k) / (2 * np.pi)) * (N - 1)).astype(int); V = (np.clip(1 - a, 0, 1) * (N - 1)).astype(int)
    s = .35 + .85 * np.sqrt(1 - k ** 2) * (.6 + .4 * np.clip(a, 0, 1))
    return Image.fromarray(np.dstack([np.clip(cor[V, U] * 1.15 * s[..., None] + brilho[V, U] * .35, 0, 255), ok * 255]).astype('u1'), 'RGBA')
vista(32 * 6).resize((32, 32), Image.BOX).save(os.path.join(A, 'textures', 'item', 'ovo_leviata.png'))
json.dump({"parent": "minecraft:item/generated", "textures": {"layer0": "talassofobia_mundo:item/ovo_leviata"}}, open(os.path.join(A, 'models', 'item', 'ovo_leviata.json'), 'w'))
T = {'pt_br': {"item.talassofobia_mundo.ovo_leviata": "Ovo de ouro", "entity.talassofobia_mundo.ovo": "Ovo de ouro", "ovo.talassofobia.dica": "Está quente. Algo se mexe lá dentro.", "ovo.talassofobia.pegou": "O ovo de ouro está quente. Algo se mexeu lá dentro.",
               "fala.talassofobia.placa": "Você pegou a placa 017. O Carlos está morto. Leve a placa para o barco, na base."},
     'en_us': {"item.talassofobia_mundo.ovo_leviata": "Golden egg", "entity.talassofobia_mundo.ovo": "Golden egg", "ovo.talassofobia.dica": "It is warm. Something moves inside.", "ovo.talassofobia.pegou": "The golden egg is warm. Something moved inside.",
               "fala.talassofobia.placa": "You took tag 017. Carlos is dead. Take the tag to the boat, at the base."}}
for l, x in T.items():
    p = os.path.join(A, 'lang', l + '.json'); q = json.load(open(p, encoding='utf-8')); q.update(x)
    open(p, 'w', encoding='utf-8', newline='\n').write(json.dumps(q, ensure_ascii=False, indent=1))
if len(sys.argv) > 2:
    vista(420).save(sys.argv[2])