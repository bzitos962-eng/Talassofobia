"""Papeis do Carlos (mergulhador 017): desenha cada pagina a mao, o icone do item e escreve os textos nos arquivos de idioma.
uso: python gerar_papeis.py <pasta assets/talassofobia_mundo> [previa.png]"""
import sys, os, json, math, random
import numpy as np
from PIL import Image, ImageDraw, ImageFont, ImageFilter

A = sys.argv[1]
W, H = 512, 680
# (pt, en, quanto molhou)
PAPEIS = [
    ("Dia 3\n\nO sonar achou prédios no fundo. Prédios, aqui!\n\nMarquei o lugar:\nX 20    Z 190\n\nFica ao sul da base. O farol está no caminho, em X 20, Z 112. É só descer por ele.\n\nVou amanhã cedo.\n\nCarlos",
     "Day 3\n\nThe sonar found buildings on the seabed. Buildings, out here!\n\nI marked the spot:\nX 20    Z 190\n\nIt is south of the base. The lighthouse is on the way, at X 20, Z 112. Just follow it down.\n\nI go tomorrow morning.\n\nCarlos", .15),
    ("Dia 2\n\nAlguma coisa passou embaixo do vidro esta noite.\n\nContei os segundos até ela acabar de passar. Parei no cem.\n\nO capitão disse que era uma baleia.\n\nBaleia não apaga as luzes do fundo quando passa.\n\nCarlos",
     "Day 2\n\nSomething went by under the glass last night.\n\nI counted the seconds until it was gone. I stopped at one hundred.\n\nThe captain said it was a whale.\n\nA whale does not put out the lights below when it passes.\n\nCarlos", .1),
    ("Dia 4\n\nSubi aqui para ver a base mais uma vez.\n\nA luz continua acesa, e não tem ninguém cuidando dela.\n\nA cidade lá embaixo não afundou sozinha. Foi puxada.\n\nSe alguém ler isto: leve ar de sobra e não faça barulho.\n\nCarlos",
     "Day 4\n\nI climbed up here to see the base one more time.\n\nThe light is still on, and nobody is tending it.\n\nThe city below did not sink by itself. It was pulled down.\n\nIf anyone reads this: bring plenty of air and stay quiet.\n\nCarlos", .35),
    ("Dia 5\n\nAs portas das casas foram quebradas pelo lado de fora.\n\nTenho pouco ar. Algo me segue desde a praça.\n\nVou me esconder na catedral, embaixo do chão. Ele é grande demais para entrar lá.\n\nCarlos",
     "Day 5\n\nThe doors of the houses were broken from the outside.\n\nI am low on air. Something has followed me since the square.\n\nI will hide in the cathedral, under the floor. It is too big to get in there.\n\nCarlos", .7),
    ("Não tenho mais ar para voltar.\n\nEle está lá em cima, esperando. Eu levei o ovo de ouro para cima, e ele veio buscar. Devolvi tarde demais.\n\nLeve a minha placa. Conte ao capitão que eu fiquei aqui.\n\nNÃO LEVE O OVO DE OURO.\n\nCarlos",
     "I have no air left to go back.\n\nIt is up there, waiting. I took the golden egg up, and it came for it. I put it back too late.\n\nTake my tag. Tell the captain I stayed here.\n\nDO NOT TAKE THE GOLDEN EGG.\n\nCarlos", 1),
    ("Dia 4, de noite\n\nDormi aqui dentro do farol, com a luz girando lá em cima.\n\nAlguma coisa bate na parede, do lado de baixo da água. Três batidas, e para.\n\nBati três vezes de volta.\n\nAgora são quatro.\n\nCarlos",
     "Day 4, night\n\nI slept here inside the lighthouse, with the light turning above me.\n\nSomething knocks on the wall, down below the water. Three knocks, then it stops.\n\nI knocked three times back.\n\nNow there are four.\n\nCarlos", .3)]


def ruido(r, w, h, n):
    o = np.zeros((h, w))
    for k in range(4):
        g = r.random((n * 2 ** k + 2, n * 2 ** k + 2)).astype('f4')
        o += np.asarray(Image.fromarray(g).resize((w, h), Image.BICUBIC)) / 2 ** k
    return (o - o.min()) / (o.max() - o.min())


def quebra(d, t, f, larg):
    for par in t.split('\n'):
        l = ''
        for p in par.split(' '):
            if l and d.textlength(l + ' ' + p, font=f) > larg:
                yield l
                l = p
            else:
                l = (l + ' ' + p) if l else p
        yield l


def pagina(n, texto, molhou):
    r = np.random.default_rng(170 + n); rd = random.Random(170 + n)
    a, b = ruido(r, W, H, 3), ruido(r, W, H, 24)
    cor = np.array([224, 212, 180.]) * (1 - .10 * b[..., None]) * (1 - .16 * a[..., None])
    for k in range(3 + int(4 * molhou)):                       # manchas de agua, com a borda mais escura
        cx, cy, q = rd.uniform(0, W), rd.uniform(0, H), rd.uniform(50, 130) * (.6 + .7 * molhou)
        y, x = np.mgrid[0:H, 0:W]
        e = np.hypot(x - cx, y - cy) / q + (a - .5) * .7
        cor *= (1 - .10 * (e < 1) - .20 * np.exp(-((e - 1) / .035) ** 2))[..., None]
    y, x = np.mgrid[0:H, 0:W]
    for v in (H / 2, ):                                        # dobra no meio
        cor *= (1 - .13 * np.exp(-((y - v - 2) / 2.2) ** 2) + .05 * np.exp(-((y - v + 3) / 3) ** 2))[..., None]
    beira = np.minimum.reduce([x, W - 1 - x, y, H - 1 - y]) - 5 - 9 * b - 9 * ruido(r, W, H, 9)
    cor *= (.72 + .28 * np.clip(beira / 26, 0, 1))[..., None]
    tinta = Image.new('L', (W * 2, H * 2), 0)
    d = ImageDraw.Draw(tinta)
    tam = 74
    while True:                                                # a maior letra que cabe
        f = ImageFont.truetype(r'C:\Windows\Fonts\Inkfree.ttf', tam)
        ls = list(quebra(d, texto, f, W * 2 - 170))
        alt = sum(tam * (1.12 if l else .55) for l in ls)
        if alt < H * 2 - 150:
            break
        tam -= 2
    yy = (H * 2 - alt) / 2
    for l in ls:
        if not l:
            yy += tam * .55
            continue
        assina, forte = l == 'Carlos', l.isupper() or l.startswith('X 20  ')
        px = W * 2 - 100 - d.textlength(l, font=f) if assina else 88 + rd.uniform(-7, 7)
        for p in l.split(' '):                                 # cada palavra um pouco torta
            d.text((px, yy + rd.uniform(-3, 3)), p, font=f, fill=255, stroke_width=3 if forte else 1, stroke_fill=255)
            px += d.textlength((p + ' '), font=f)
        if forte:
            d.line([(90, yy + tam * 1.12), (px - 10, yy + tam * 1.08)], fill=230, width=5)
        yy += tam * 1.12
    t = np.asarray(tinta.resize((W, H), Image.LANCZOS)) / 255.
    borrao = np.asarray(tinta.resize((W, H)).filter(ImageFilter.GaussianBlur(5))) / 255.
    onde = np.clip((a - .5) * 4, 0, 1) * molhou                # so borra onde molhou, e continua legivel
    t = np.clip(t * (1 - .30 * onde) + borrao * .75 * onde, 0, 1)[..., None]
    cor = cor * (1 - t * .93) + np.array([26, 32, 58.]) * t * .93
    im = Image.fromarray(np.dstack([np.clip(cor, 0, 255), np.where(beira > 0, 255, 0)]).astype('u1'), 'RGBA')
    return im


gui, it, mo = (os.path.join(A, *p) for p in (('textures', 'gui'), ('textures', 'item'), ('models', 'item')))
ims = [pagina(i + 1, p[0], p[2]) for i, p in enumerate(PAPEIS)]
for i, im in enumerate(ims):
    im.save(os.path.join(gui, f'papel_{i + 1}.png'))
branco = pagina(9, '', .5); branco.save(os.path.join(gui, 'papel_0.png'))
ic = Image.new('RGBA', (32, 32)); ic.paste(ims[1].resize((23, 30), Image.BOX), (4, 1)); ic.save(os.path.join(it, 'papel_carlos.png'))
json.dump({"parent": "minecraft:item/generated", "textures": {"layer0": "talassofobia_mundo:item/papel_carlos"}}, open(os.path.join(mo, 'papel_carlos.json'), 'w'))
for lingua, k, nomes in (('pt_br', 0, ("Papel do Carlos", "Papel do Carlos nº %s", "Botão direito: ler", "Papel do Carlos guardado. Você tem %s de %s.", "Você achou todos os papéis do Carlos.")),
                         ('en_us', 1, ("Carlos's note", "Carlos's note no. %s", "Right click: read", "Carlos's note taken. You have %s of %s.", "You found all of Carlos's notes."))):
    c = os.path.join(A, 'lang', lingua + '.json'); j = json.load(open(c, encoding='utf-8'))
    j.update(zip(("item.talassofobia_mundo.papel_carlos", "papel.talassofobia.nome", "papel.talassofobia.ler", "papel.talassofobia.guardou", "papel.talassofobia.todos"), nomes))
    j["entity.talassofobia_mundo.papel"] = nomes[0]
    j.update({f"papel.talassofobia.{i + 1}": p[k] for i, p in enumerate(PAPEIS)})
    open(c, 'w', encoding='utf-8', newline='\n').write(json.dumps(j, ensure_ascii=False, indent=1))
if len(sys.argv) > 2:
    o = Image.new('RGB', (W * len(ims), H), (30, 34, 40))
    for i, im in enumerate(ims):
        o.paste(im, (W * i, 0), im)
    o.resize((W * len(ims) * 3 // 4, H * 3 // 4)).save(sys.argv[2])