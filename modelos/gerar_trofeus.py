"""Trofeus pendurados no guincho da base: tubarao_trofeu e lula_trofeu (.bbmodel), parados, sem animacao.
Reaproveita as criaturas prontas. No jogo usar escala 0,5; o ponto zero fica no nivel do deque, no centro do poco.
Uso: gerar_trofeus.py tubarao|lula (sem argumento gera os dois).
gerar_trofeus.py pendurado: tubarao_pendurado, o que esta no jogo (Isca.java): o mesmo tubarao, com o gancho de ferro e o resto de corda que fica depois."""
import os, subprocess, sys

AQUI = os.path.dirname(os.path.abspath(__file__))
if len(sys.argv) < 2:
    ps = [subprocess.Popen([sys.executable, "-B", os.path.abspath(__file__), n]) for n in ("tubarao", "lula")]
    sys.exit(max(p.wait() for p in ps))

PENDURADO = sys.argv[1] == "pendurado"
QUAL = "tubarao" if PENDURADO else sys.argv[1]
NOME = "tubarao_pendurado" if PENDURADO else QUAL + "_trofeu"
fonte, corte, antigo = {"tubarao": ("gerar_tubarao_v3.py", "# ------------------------------------------------------------ animacoes", '"tubarao_v3"'),
                        "lula": ("gerar_lula_v2.py", "# ------------------------------------------------------------ animacoes", '"lula_v2"')}[QUAL]
src = open(os.path.join(AQUI, fonte), encoding="utf-8").read()
assert src.count(corte) == 1 and src.count(antigo) == 1
os.environ.pop("LULA_GIGANTE", None)
g = {"__name__": "trofeu"}
exec(src.split(corte)[0].replace(antigo, f'"{NOME}"'), g)
from kit import cadeia, cos, mix, noise, pi, sin

m, raiz, CY = g["m"], g["raiz"], g["CY"]
ossos = {}


def junta(n):
    ossos[n["name"]] = n
    for c in n["children"]:
        if isinstance(c, dict):
            junta(c)


junta(raiz)


def gira(o, x=0, y=0, z=0):
    a = ossos[o].get("rotation") or [0, 0, 0]
    ossos[o]["rotation"] = [round(a[0] + x, 2), round(a[1] + y, 2), round(a[2] + z, 2)]


def cor_corda(s, a, x, y, z, f):
    return mix((132, 104, 66), (70, 50, 30), .8 if (s * .5 + a * .5) % 1 < .35 else noise(x, y, z) * .4)


def amarra(z, r, eixo, topo):
    """tres voltas de corda no corpo e duas pernas ate o no de cima. eixo = lado livre das nadadeiras."""
    pecas = []
    for k in range(3):
        aro = [(r * cos(2 * pi * i / 10), CY + r * sin(2 * pi * i / 10), z + 2.4 * k) for i in range(11)]
        pecas += cadeia(m, "corda", aro, [1.3] * 11, cor_corda, 99, 5, ref=(0, 0, 1))["children"]
    for s in (1, -1):
        p = lambda d, zz: (s * d, CY, zz) if eixo == "x" else (0, CY + s * d, zz)
        pecas += cadeia(m, "corda", [p(r, z + 2), p(r + 1, (z + topo) / 2), p(.8, topo - 4), p(.4, topo)], [1.3] * 4, cor_corda, 99, 5)["children"]
    return m.bone("corda", (0, CY, z), pecas)


if QUAL == "tubarao":
    FRENTE, TOPO = -57, 236
    raiz["children"].append(amarra(158, 7.5, "x", TOPO))
    gira("mandibula", x=-14)                                  # boca aberta pelo peso
    gira("cabeca", y=5, z=4)
    for s, l in ((1, "esq"), (-1, "dir")):                    # nadadeiras caidas para baixo (rumo a cabeca)
        gira(f"peitoral_{l}1", y=s * 20)
        gira(f"peitoral_{l}2", y=s * 9)
else:
    FRENTE, TOPO = -182, 130
    raiz["children"].append(amarra(106, 9, "y", TOPO))
    for i in range(8):                                        # bracos moles, juntos, com a ponta torta
        a = 2 * pi * (i + .5) / 8
        for j in range(1, 11):
            q = -9 if j == 1 else 3 * sin(j * .9 + i * 2.1) + (4 * (-1) ** i if j > 7 else 0)
            lado = 3 * sin(j * .7 + i * 1.7)
            gira(f"braco{i+1}_{j}", x=sin(a) * q + cos(a) * lado, y=-cos(a) * q + sin(a) * lado)
    for s, l in ((1, "esq"), (-1, "dir")):
        gira(f"nadadeira_{l}1", y=s * 12)
        gira(f"nadadeira_{l}2", y=s * 3)

# cabeca para baixo: y' = z - FRENTE + 3 e o eixo do corpo cai em x = z = 0
soma, dif = CY, 3 - FRENTE
raiz["origin"] = [0, (soma + dif) / 2, (soma - dif) / 2]
gira(raiz["name"], x=-90)
print(QUAL, "altura", TOPO + dif, "unidades =", round((TOPO + dif) / 32, 2), "blocos na escala 0,5")
raizes = [raiz]
if PENDURADO:                                                 # separados do corpo, para sobrarem quando ele some
    ferro = lambda s, a, x, y, z, f: mix((78, 76, 74), (112, 66, 40), noise(x, y, z) * .7)
    arco = [(0, 345, 0), (0, 322, 0), (-7, 312, 0), (-6, 299, 0), (1, 294, 0), (9, 298, 0), (10, 308, 0)]
    raizes.append(m.bone("gancho", (0, 345, 0), cadeia(m, "gancho", arco, [3, 3, 3, 3, 3, 2.4, 1], ferro, 99, 6, ref=(0, 0, 1))["children"]))
    fios = []
    for pts in ([(1, 300, 0), (2, 284, 1), (0, 268, 0)], [(0, 269, 0), (-3, 261, 1), (-4, 254, 3)], [(0, 269, 0), (3, 262, -1), (3, 257, -3)]):
        fios += cadeia(m, "fio", pts, [1.5, 1.4, .7], cor_corda, 99, 5, ref=(0, 0, 1))["children"]
    raizes.append(m.bone("resto", (0, 300, 0), fios))
m.salvar(raizes)
