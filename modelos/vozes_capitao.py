"""Poe no mod as vozes do capitao Munrow, geradas no Voice Studio (voz "Capitão Munrow", pt-BR).
uso: python vozes_capitao.py pasta_ogg_tratada <src/main> falas_partes.json     (antes: gerar_falas.py e tratar_voz.py com RADIO=1)
Copia os sons, escreve sounds.json, as legendas da abertura e as duracoes em Transmissao.java e Capitao.java."""
import json, math, os, re, shutil, sys
ent, S, P = sys.argv[1:]
partes = json.load(open(P))
A = os.path.join(S, "resources/assets/talassofobia_mundo")
J = os.path.join(S, "java/net/mcreator/talassofobiateste/mecanica")
dur = json.load(open(os.path.join(ent, "duracao.json")))
tick = lambda n: math.ceil(dur[n] * 20)
PT = [["Opa, tá me ouvindo?", "Aqui é o capitão Munrow.", "Que bom que você topou essa missão."],
      ["Essa base aí é de onde a gente vigia o Pacífico."],
      ["Só que o pessoal que ficou aí antes de você sumiu.", "E ninguém sabe como."],
      ["É isso que você vai descobrir pra mim."],
      ["Ah, e tem mais uma coisa:", "um amigo meu também sumiu aí, o Carlos.", "Ele desceu com o traje 017 e não voltou mais.", "Pode ser que ele tenha achado um bolsão de ar, sei lá.", "Eu ainda acho que ele tá vivo."],
      ["Tudo que você achar de prova, guarda no barco e traz pra cá o quanto antes."],
      ["Tem um radar no seu baú.", "Usa ele pra achar os bichos lá embaixo."],
      ["Quando ele pegar alguma coisa, sai um papel com o desenho do que apareceu."],
      ["O resto das suas coisas tá no baú do lado da cama."],
      ["E olha, acontece coisa estranha nesse lugar.", "Então se cuida, tá?"],
      ["Eu não quero perder mais ninguém."]]
EN = [["Hey, can you hear me?", "This is Captain Munrow.", "Glad you took this job."],
      ["That base is where we watch over the Pacific."],
      ["Thing is, the people who were there before you vanished.", "And nobody knows how."],
      ["That's what you're going to find out for me."],
      ["Oh, and one more thing:", "a friend of mine vanished there too, Carlos.", "He went down in suit 017 and never came back.", "Maybe he found an air pocket, I don't know.", "I still think he's alive."],
      ["Any proof you find, put it on the boat and bring it here as soon as you can."],
      ["There's a radar in your chest.", "Use it to find the creatures down there."],
      ["When it picks something up, it prints a drawing of what showed up."],
      ["The rest of your stuff is in the chest next to the bed."],
      ["And look, strange things happen out there.", "So take care, okay?"],
      ["I don't want to lose anyone else."]]
CHAT = {"farol": ("Ah, outra coisa: o último sinal do Carlos veio do farol, ali no sul da base.", "Oh, another thing: Carlos's last signal came from the lighthouse, just south of the base."),
        "farol2": ("Tem uma cidade inteira afundada embaixo dele. Segue as luzes do farol até o fundo e procura na catedral.", "There's a whole city sunk below it. Follow the lighthouse lights to the bottom and search the cathedral."),
        "nada": ("Nada novo ainda? Então continua procurando.", "Nothing new yet? Then keep looking."),
        "fim": ("É isso, você achou todos. Já deu. Guarda tudo no barco e volta pra casa.", "That's it, you found them all. That's enough. Put everything on the boat and come home.")}
for b, pt, en in (("leviata", "É o Leviatã, meu Deus.", "It's the Leviathan, my God."), ("lula_gigante", "Olha o tamanho dessa lula gigante.", "Look at the size of that giant squid."),
                  ("tubarao", "O tubarão pálido, que bicho feio.", "The pale shark, what an ugly thing."), ("lula", "A lula colossal, olha só.", "The colossal squid, look at that."),
                  ("enguia", "Essa é a enguia das ruínas.", "That's the ruins eel."), ("agua_viva", "A água-viva gigante, nossa.", "The giant jellyfish, wow."),
                  ("pescador", "O peixe-pescador, que coisa horrível.", "The anglerfish, what a horrible thing.")):
    CHAT["recebi." + b] = (f"Opa, chegou seu registro aqui. {pt} Então era verdade mesmo...", f"Hey, your report just came in. {en} So it really was true...")
COMECA = [list(range(len(a))) for a in PT]                                  # um pedaco falado (gerar_falas.py) por legenda
assert [len(a) for a in PT] == [len(a) for a in EN] == [len(a) for a in COMECA]
for f in os.listdir(ent):
    if f.endswith(".ogg"):
        shutil.copy(os.path.join(ent, f), os.path.join(A, "sounds", f if f.startswith("radio_") else "capitao_" + f))
p = os.path.join(A, "sounds.json")
sons = json.load(open(p, encoding="utf-8"))
outros = [n for n in dur if not n.startswith("radio_")]
for n in outros:
    sons["capitao_" + n] = {"sounds": [{"name": "talassofobia_mundo:capitao_" + n, "stream": True}]}
open(p, "w", encoding="utf-8", newline="\n").write(json.dumps(sons, ensure_ascii=False, indent=1))
for l, T in (("pt_br", PT), ("en_us", EN)):
    p = os.path.join(A, "lang", l + ".json")
    t = {k: v for k, v in json.load(open(p, encoding="utf-8")).items() if not k.startswith("radio.talassofobia.")}
    t.update({f"radio.talassofobia.{i + 1}.{k + 1}": q for i, a in enumerate(T) for k, q in enumerate(a)})
    t.pop("capitao.talassofobia.recebi", None)
    t.update({"capitao.talassofobia." + k: q[l == "en_us"] for k, q in CHAT.items()})
    open(p, "w", encoding="utf-8", newline="\n").write(json.dumps(t, ensure_ascii=False, indent=1))


def troca(arq, padrao, novo):
    p = os.path.join(J, arq)
    t, n = re.subn(padrao, lambda _: novo, open(p, encoding="utf-8").read(), count=1, flags=re.S)
    assert n == 1, (arq, padrao)
    open(p, "w", encoding="utf-8", newline="\n").write(t)


ds = [tick(f"radio_{i + 1:02d}") for i in range(11)]
fins = []
for i, (d, c) in enumerate(zip(ds, COMECA)):                                # a legenda troca um pouco antes do pedaco seguinte ser falado; .16 = o clique do radio no comeco
    ini = partes[f"radio_{i + 1:02d}"]
    fins.append([round((ini[k] + .16 - .15) * 20) for k in c[1:]] + [d - 2])
troca("Transmissao.java", r"int\[\] DURA = \{.*?\};", "int[] DURA = {" + ", ".join(map(str, ds)) + "};")
troca("Transmissao.java", r"int\[\]\[\] LEGENDAS = \{.*?\};", "int[][] LEGENDAS = {" + ", ".join("{" + ", ".join(map(str, f)) + "}" for f in fins) + "};")
troca("Capitao.java", r"VOZES = Map\.ofEntries\(.*?\);", "VOZES = Map.ofEntries(" + ", ".join(f'Map.entry("{n}", {tick(n)})' for n in outros) + ");")
print("DURA", ds, "LEGENDAS", fins, {n: tick(n) for n in outros})