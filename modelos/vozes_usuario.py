"""python -B vozes_usuario.py pasta_ogg pasta_chamada src/main
Poe no mod SO as gravacoes do usuario (abertura 1 a 8 e o final) e os sons novos do radio. As outras respostas do capitao ficam so no chat, com o texto de vozes_capitao.py."""
import json, math, os, re, shutil, sys
ent, cham, dest = sys.argv[1:]
A = os.path.join(dest, "resources/assets/talassofobia_mundo")
J = os.path.join(dest, "java/net/mcreator/talassofobiateste/mecanica")
dur = json.load(open(os.path.join(ent, "duracao.json")))
FALAS = "g1_capitao g2_base g3_sumico g4_causa g5_carlos g6_itens g7_carlos017 g8_perder".split()
aqui = open(os.path.join(os.path.dirname(os.path.abspath(__file__)), "vozes_capitao.py"), encoding="utf-8").read()
amb = {}
exec(aqui[aqui.index("CHAT = {"):aqui.index("COMECA = ")], amb)
CHAT = amb["CHAT"]
for f in os.listdir(A + "/sounds"):
    if re.fullmatch(r"radio_\d\d\.ogg|capitao_.*\.ogg", f):
        os.remove(f"{A}/sounds/{f}")
for i, f in enumerate(FALAS):
    shutil.copy(f"{ent}/{f}.ogg", f"{A}/sounds/radio_{i + 1:02d}.ogg")
shutil.copy(f"{ent}/gfinal.ogg", f"{A}/sounds/capitao_fim.ogg")
for n in ("radio_chamando", "radio_atende"):
    shutil.copy(f"{cham}/{n}.ogg", f"{A}/sounds/{n}.ogg")
p = A + "/sounds.json"
sons = {k: v for k, v in json.load(open(p, encoding="utf-8")).items() if not re.fullmatch(r"radio_\d\d|capitao_.*", k)}
for n in [f"radio_{i + 1:02d}" for i in range(len(FALAS))] + ["capitao_fim"]:
    sons[n] = {"sounds": [{"name": "talassofobia_mundo:" + n, "stream": True}]}
for n in ("radio_chamando", "radio_atende"):
    sons[n] = {"sounds": [{"name": "talassofobia_mundo:" + n}]}
open(p, "w", encoding="utf-8", newline="\n").write(json.dumps(sons, ensure_ascii=False, indent=1))
for l in ("pt_br", "en_us"):
    p = f"{A}/lang/{l}.json"
    t = json.load(open(p, encoding="utf-8"))
    t.pop("capitao.talassofobia.recebi", None)
    t.update({"capitao.talassofobia." + k: q[l == "en_us"] for k, q in CHAT.items()})
    open(p, "w", encoding="utf-8", newline="\n").write(json.dumps(t, ensure_ascii=False, indent=1))


def troca(arq, padrao, novo):
    p = os.path.join(J, arq)
    t, n = re.subn(padrao, lambda _: novo, open(p, encoding="utf-8").read(), count=1, flags=re.S)
    assert n == 1, (arq, padrao)
    open(p, "w", encoding="utf-8", newline="\n").write(t)


ds = [math.ceil(dur[f] * 20) for f in FALAS]
troca("Transmissao.java", r"int\[\] DURA = \{.*?\};", "int[] DURA = {" + ", ".join(map(str, ds)) + "};")
# legendas: rodar legendas_radio.py depois
troca("Capitao.java", r"VOZES = Map\.ofEntries\(.*?\);", f'VOZES = Map.ofEntries(Map.entry("fim", {math.ceil(dur["gfinal"] * 20)}));')
print("DURA", ds, "fim", math.ceil(dur["gfinal"] * 20))