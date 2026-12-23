"""Formas organicas reaproveitaveis (corpo redondo, cabeca, nadadeiras) para base_modelo.Modelo.
Os pintores daqui recebem a posicao 3D ja girada: pintor(x, y, z, face)."""
import math
from base_modelo import fbm, lerp, mix, noise


def curva(points, t):
    if t <= points[0][0]:
        return points[0][1]
    for (t0, v0), (t1, v1) in zip(points, points[1:]):
        if t <= t1:
            k = (t - t0) / (t1 - t0)
            return lerp(v0, v1, k * k * (3 - 2 * k))
    return points[-1][1]


def _elipse(a, b, th):
    return 1 / math.sqrt((math.sin(th) / a) ** 2 + (math.cos(th) / b) ** 2)


def _girado(sh, ang, oy, visivel):
    ca, sa = math.cos(math.radians(ang)), math.sin(math.radians(ang))

    def f(x, y, z, face):
        dy = y - oy
        X, Y = x * ca - dy * sa, oy + x * sa + dy * ca
        if face not in ("north", "south") and not visivel(X, Y):
            return (30, 30, 32)
        return sh(X, Y, z, face)
    return f


def anel(m, nome, z, d, a, b, cy, oz, sh, n=6):
    """fatia redonda completa: n caixas cruzando o centro."""
    out = []
    for k in range(n):
        ang = 180 / n * k
        r = _elipse(a, b, math.radians(ang))
        ri = max(1, math.floor(r))
        e = round(r - ri, 2)
        w = max(1, round(2 * r * math.tan(math.pi / (2 * n)) * 1.04 - 2 * e))
        out.append(m.cube(nome, -w / 2, cy - ri, z, w, 2 * ri, d,
                          _girado(sh, ang, cy, lambda x, y: (x / a) ** 2 + ((y - cy) / b) ** 2 > .6),
                          infl=e, rot=(0, 0, ang) if ang else None, origin=(0, cy, oz)))
    return out


def leque(m, nome, z, d, a, b, cy, oz, sh, angs, cima):
    """meia casca redonda (cranio ou mandibula)."""
    out, half = [], math.radians((angs[1] - angs[0]) / 2)
    for ang in angs:
        r = _elipse(a, b, math.radians(ang))
        ri = max(2, math.floor(r))
        e = round(max(0, r - ri), 2)
        dentro = math.floor(ri * .35)
        w = max(1, round(2 * r * math.tan(half) * 1.06 - 2 * e))
        y = cy + dentro if cima else cy - ri
        out.append(m.cube(nome, -w / 2, y, z, w, ri - dentro, d,
                          _girado(sh, ang, cy, lambda x, y: (x / a) ** 2 + ((y - cy) / b) ** 2 > .45),
                          infl=e, rot=(0, 0, ang) if ang else None, origin=(0, cy, oz)))
    return out


def nadadeira(m, nome, eixo, lado, raiz, plano, vao, passo, frente, tras, grossura, cor, rasgo=1.0, sal=0):
    """eixo 'x' lateral / 'y' vertical; frente(t), tras(t) dao Z; cor(s, k, x, y, z, face) pinta.
    Contorno recortado por transparencia. Devolve uma lista de cubos por faixa."""
    def pintor(fina):
        def f(x, y, z, face):
            s = abs(x) - raiz if eixo == "x" else (y - raiz) * lado
            t = max(0, s / vao)
            if t >= 1:
                return None
            a, b = frente(t), tras(t)
            if fina:
                b2 = b - rasgo * (.3 + 2.2 * noise(s * .25, sal, 3) ** 2)
                if z < a or z > b2:
                    return None
            return cor(s, (z - a) / max(.1, b - a), x, y, z, face)
        return f
    fina, cheia, out = pintor(True), pintor(False), []
    for i in range(math.ceil(vao / passo)):
        s0, s1 = i * passo, (i + 1) * passo
        ts = [min(1, lerp(s0, s1, k / 6) / vao) for k in range(7)]
        a, b = min(map(frente, ts)), max(map(tras, ts))
        ia, ib = max(map(frente, ts)), min(map(tras, ts))
        tm, partes = (s0 + s1) / 2 / vao, []

        def add(z0, z1, th, sh):
            z0i = math.floor(z0)
            d = max(1, math.ceil(z1) - z0i)
            if eixo == "x":
                partes.append(m.cube(nome, raiz + s0 if lado > 0 else -raiz - s1, plano - th / 2, z0i, passo, th, d, sh))
            else:
                partes.append(m.cube(nome, plano - th / 2, raiz + s0 if lado > 0 else raiz - s1, z0i, th, passo, d, sh))
        add(a, b, 1, fina)
        th, ch = grossura * max(0, 1 - tm) ** .8, ib - ia
        if ch > 5 and tm < .93:
            add(ia + .7, ia + ch * .62, max(2, round(th * .55)), cheia)
            if th > 3.4:
                add(ia + 2, ia + ch * .4, round(th), cheia)
        out.append(partes)
    return out


# ------------------------------------------------------------ casca lisa (melhor tecnica)
def _sub(a, b): return (a[0] - b[0], a[1] - b[1], a[2] - b[2])
def _dot(a, b): return a[0] * b[0] + a[1] * b[1] + a[2] * b[2]
def _cruz(a, b): return (a[1] * b[2] - a[2] * b[1], a[2] * b[0] - a[0] * b[2], a[0] * b[1] - a[1] * b[0])


def _uni(a):
    n = math.sqrt(_dot(a, a)) or 1e-9
    return (a[0] / n, a[1] / n, a[2] / n)


def casca(m, nome, secoes, sh, fechado=True, vira=False, tol=.3):
    """Pele lisa entre secoes (listas de pontos 3D com o mesmo tamanho). Cada quadro vira um painel
    de 1 de espessura, girado em 3D e recortado por transparencia no formato exato.
    sh(x, y, z, 'fora' | 'dentro'). vira=True se o lado de fora sair trocado."""
    out = []
    for A, B in zip(secoes, secoes[1:]):
        n = len(A)
        meio = tuple(sum(p[i] for p in A + B) / (2 * n) for i in range(3))
        for i in range(n if fechado else n - 1):
            q = [A[i], A[(i + 1) % n], B[(i + 1) % n], B[i]]
            c = tuple(sum(p[k] for p in q) / 4 for k in range(3))
            u = _uni(tuple(q[1][k] - q[0][k] + q[2][k] - q[3][k] for k in range(3)))
            v = tuple(q[3][k] - q[0][k] + q[2][k] - q[1][k] for k in range(3))
            uv = _dot(u, v)
            v = _uni(tuple(v[k] - uv * u[k] for k in range(3)))
            nn = _cruz(v, u)
            if (_dot(nn, _sub(c, meio)) < 0) != vira:
                u, nn = tuple(-k for k in u), tuple(-k for k in nn)
            pts = [(_dot(_sub(p, c), u), _dot(_sub(p, c), v)) for p in q]
            area = sum(a[0] * b[1] - b[0] * a[1] for a, b in zip(pts, pts[1:] + pts[:1]))
            if abs(area) < .4:
                continue
            sg = 1 if area > 0 else -1
            w = math.ceil(2 * max(abs(p[0]) for p in pts) + .4)
            d = math.ceil(2 * max(abs(p[1]) for p in pts) + .4)
            arestas = [(a, b, math.dist(a, b)) for a, b in zip(pts, pts[1:] + pts[:1]) if math.dist(a, b) > .05]

            def f(x, y, z, face, c=c, u=u, v=v, arestas=arestas, sg=sg):
                if face not in ("up", "down"):
                    return None
                a, b = x - c[0], z - c[2]
                for p, r, L in arestas:
                    if sg * ((r[0] - p[0]) * (b - p[1]) - (r[1] - p[1]) * (a - p[0])) / L < -tol:
                        return None
                return sh(*(c[k] + a * u[k] + b * v[k] for k in range(3)), "fora" if face == "up" else "dentro")
            rot = (math.degrees(math.atan2(nn[2], v[2])), math.degrees(math.asin(max(-1, min(1, -u[2])))),
                   math.degrees(math.atan2(u[1], u[0])))
            if abs(u[2]) > .99999:      # eixo travado (gimbal): Z = 0 e X sai de v/nn
                rot = (math.degrees(math.atan2(-v[1], nn[1])), -90 if u[2] > 0 else 90, 0)
            out.append(m.cube(nome, c[0] - w / 2, c[1] - 1, c[2] - d / 2, w, 1, d, f, rot=rot, origin=c))
    return out


def asa(m, nome, eixo, lado, raiz, plano, vao, frente, tras, grossura, cor, cortes):
    """nadadeira lisa em perfil de asa. frente(t), tras(t) dao Z; cortes = lista de t (0..1)."""
    perfil = [(0, 0), (.1, .75), (.4, 1), (1, .04), (.4, -1), (.1, -.75)]
    secoes = []
    for t in cortes:
        a, b, s = frente(t), tras(t), raiz + vao * t
        th = grossura / 2 * (1 - t) ** .8 + .12
        ps = [(a + (b - a) * k, h * th) for k, h in perfil]
        secoes.append([(s * lado, plano + h, z) for z, h in ps] if eixo == "x" else
                      [(plano + h, raiz + vao * t * lado, z) for z, h in ps])

    def sh(x, y, z, f):
        s = abs(x) - raiz if eixo == "x" else (y - raiz) * lado
        t = max(0, min(1, s / vao))
        a, b = frente(t), tras(t)
        baixo = eixo == "x" and ((y < plano) != (f == "dentro"))   # avesso aparece do outro lado na borda fina
        return cor(s, max(0, min(1, (z - a) / max(.5, b - a))), x, y, z, "down" if baixo else "up")
    return casca(m, nome, secoes, sh)