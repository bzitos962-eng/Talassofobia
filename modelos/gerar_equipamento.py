"""Equipamento vestido pelo jogador (Modded Entity): mascara_mergulho (osso Head) e tanques_oxigenio (osso Body).
Medidas do corpo do jogador: cabeca x -4..4, y 24..32, z -4..4; tronco x -4..4, y 12..24, z -2..2. Frente = -Z."""
import math
from base_modelo import Modelo, fbm, mix, noise

borracha = lambda x, y, z, f: mix((28, 30, 34), (52, 54, 60), noise(x * 2, y * 2, z * 2))
latao = lambda x, y, z, f: mix((190, 146, 66), (112, 78, 34), noise(x * 1.7, y * 1.7, z * 1.7) * .8)
amarelo = lambda x, y, z, f: mix((232, 170, 28), (126, 70, 34), max(0, fbm(x * .8, y * .5, z * .8) - .56) * 5)

m = Modelo("mascara_mergulho", tw=64, res=6, seed=31)


def vidro(x, y, z, f):
    if f not in ("north", "south"):
        return None
    if abs(x) < .3 and y < 27.4:
        return borracha(x, y, z, f)
    q = (x + y * .8) % 6
    return (206, 236, 242) if q < .5 or .9 < q < 1.15 else (120, 190, 206) if (int(x * 6) + int(y * 6)) % 3 == 0 else None


def tira(x, y, z, f):
    return borracha(x, y, z, f) if f in ("east", "west", "south") and 27.6 < y < 29.4 else None


p = [m.cube("vidro", -4, 26, -6, 8, 5, 1, vidro, infl=-.1),
     m.cube("aro_cima", -5, 31, -6, 10, 1, 2, amarelo), m.cube("aro_baixo", -5, 25, -6, 10, 1, 2, amarelo),
     m.cube("aro_esq", 4, 26, -6, 1, 5, 2, amarelo), m.cube("aro_dir", -5, 26, -6, 1, 5, 2, amarelo),
     m.cube("vedacao", -4, 25, -5, 8, 7, 1, lambda x, y, z, f: borracha(x, y, z, f) if abs(x) > 3.3 or not 25.8 < y < 31.2 or f not in ("north", "south") else None, infl=.15),
     m.cube("nariz", -1, 25, -7, 2, 3, 2, borracha, infl=.1), m.cube("tira", -4, 24, -4, 8, 8, 8, tira, infl=.55)]
for s in (1, -1):
    p.append(m.cube("fivela", 4 if s > 0 else -5, 27, -3, 1, 3, 2, latao, infl=.1))
p += [m.cube("bocal", -2, 23, -7, 4, 2, 3, borracha, infl=-.1), m.cube("cano_curvo", 1, 23, -6, 5, 1, 1, borracha, infl=.15),
      m.cube("respirador", 5, 23, -6, 1, 13, 1, lambda x, y, z, f: amarelo(x, y, z, f) if y > 33 else borracha(x, y, z, f), infl=.2, rot=(-14, 0, 0), origin=(5.5, 24, -5.5))]
m.salvar([m.bone("Head", (0, 24, 0), p)])

t = Modelo("tanques_oxigenio", tw=64, res=6, seed=32)


def cilindro(x, y, z, f):
    if f in ("up", "down"):
        return latao(x, y, z, f)
    if 19.2 < y < 20.4:
        return (232, 232, 224)
    return borracha(x, y, z, f) if 14.6 < y < 15.4 or 17.8 < y < 18.4 else amarelo(x, y, z, f)


def arreio(x, y, z, f):
    alca = 1.7 < abs(x) < 3.2 and (f in ("north", "south", "up"))
    cinto = 13 < y < 14.4 and f != "up"
    if f == "north" and cinto and abs(x) < 1.1:
        return latao(x, y, z, f)
    return borracha(x, y, z, f) if alca or cinto or (f == "north" and 19 < y < 20 and abs(x) < 3) else None


q = [t.cube("arreio", -4, 12, -2, 8, 12, 4, arreio, infl=.45), t.cube("placa", -3, 13, 2, 6, 9, 1, borracha, infl=.2)]
for s in (1, -1):
    c = 2.3 * s
    for w, d, a in ((4, 2, 0), (2, 4, 0), (4, 2, 45), (2, 4, 45)):
        q.append(t.cube("cilindro", c - w / 2, 12, 5.2 - d / 2, w, 10, d, cilindro, infl=-.1 if a else -.08, rot=(0, a, 0), origin=(c, 12, 5.2)))
    q += [t.cube("ombro", c - 1, 22, 4.2, 2, 1, 2, amarelo, infl=.3), t.cube("valvula", c - .5, 23, 4.7, 1, 2, 1, latao),
          t.cube("registro", c - 1, 24, 4.2, 2, 1, 2, lambda x, y, z, f: mix((170, 40, 34), (100, 22, 20), noise(x * 2, y * 2, z * 2)), infl=-.15)]
q += [t.cube("ponte", -2, 23, 4.7, 4, 1, 1, latao, infl=-.12), t.cube("mangueira", 1, 23, 2, 1, 1, 3, borracha, infl=-.1),
      t.cube("mangueira", 2, 24, -3, 1, 1, 6, borracha, infl=-.1), t.cube("mangueira", 2, 19, -3.6, 1, 6, 1, borracha, infl=-.1),
      t.cube("manometro", 1.5, 17, -4, 2, 2, 1, lambda x, y, z, f: ((236, 236, 226) if math.hypot(x - 2.5, y - 18) < .75 and not abs(x - 2.5 - (y - 18) * .6) < .14 else (30, 32, 36)) if f == "north" else latao(x, y, z, f))]
t.salvar([t.bone("Body", (0, 24, 0), q)])
