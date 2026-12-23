import sys, os, json
from PIL import Image, ImageEnhance
d, a = sys.argv[1:]
it = a + r'\talassofobia_teste\textures\item'
for n in ['leviatan_v6', 'tubarao_v3', 'lula_v2', 'lula_gigante', 'enguia', 'pescador', 'agua_viva', 'caranguejo']:
    i = Image.open(f'{d}\\{n}.png').convert('RGBA'); q = i.width // 1024
    o = i.convert('RGBa').resize((i.width // q, i.height // q), Image.BOX).convert('RGBA')
    al = o.getchannel('A') if n == 'agua_viva' else o.getchannel('A').point(lambda v: 255 if v >= 128 else 0)
    c = ImageEnhance.Contrast(o.convert('RGB')).enhance(1.12); c.putalpha(al)
    c.save(f'{d}\\texturas_simples\\{n}.png'); c.save(a + rf'\talassofobia_teste\textures\entities\{n}.png'); print(n, i.size, '->', c.size)
ev = {'leviata': 'leviatan', 'lula_gigante': 'lula_gigante', 'tubarao': 'tubarao', 'lula': 'lula', 'enguia': 'enguia', 'agua_viva': 'agua_viva', 'pescador': 'pescador', 'caranguejo': 'caranguejo'}
base = json.load(open(d + r'\radar\radar_vazio.json', encoding='utf-8'))
fix = lambda m: {**m, 'textures': {k: 'talassofobia_teste:' + v for k, v in m['textures'].items()}}
def fix_radar(m):                                    # menor na mao e com a tela acesa, para ler no escuro
    m = fix(m); tela = [k for k, v in m['textures'].items() if 'radar_tela' in v and k != 'particle']
    for el in m['elements']:
        if any(q['texture'].lstrip('#') in tela for q in el['faces'].values()):
            el['neoforge_data'] = {'block_light': 15, 'sky_light': 15}
    for q in ('firstperson_righthand', 'firstperson_lefthand'):
        o = m['display'][q]; o['scale'] = [round(v * .45, 3) for v in o['scale']]; o['translation'] = [-1.5, 3.6, -1]
    return m
mo = a + r'\talassofobia_teste\models\item'
base = fix_radar(base); base['overrides'] = []
for i, (n, arq) in enumerate(ev.items(), 1):
    t = f'radar_tela_{arq}.png'; im = Image.open(f'{d}\\radar\\{t}'); im.save(f'{it}\\{t}'); open(f'{it}\\{t}.mcmeta', 'w').write(open(f'{d}\\radar\\{t}.mcmeta').read())
    im.crop((0, im.height - im.width, im.width, im.height)).save(f'{it}\\leitura_{n}.png')
    m = fix_radar(json.load(open(f'{d}\\radar\\radar_{arq}.json', encoding='utf-8'))); json.dump(m, open(f'{mo}\\radar_{n}.json', 'w'))
    base['overrides'].append({'predicate': {'talassofobia_teste:tela': i}, 'model': f'talassofobia_teste:item/radar_{n}'})
t = 'radar_tela_vazio.png'; Image.open(f'{d}\\radar\\{t}').save(f'{it}\\{t}'); open(f'{it}\\{t}.mcmeta', 'w').write(open(f'{d}\\radar\\{t}.mcmeta').read())
json.dump(base, open(mo + r'\radar_mergulho.json', 'w'))
json.dump(fix(json.load(open(d + r'\hidrofone.json', encoding='utf-8'))), open(mo + r'\hidrofone.json', 'w')); Image.open(d + r'\hidrofone.png').save(it + r'\hidrofone.png')
open(mo + r'\leitura_radar.json', 'w').write(open(mo + r'\foto.json', encoding='utf-8').read())