"""python -B legendas_radio.py <pasta src/main> : legendas das gravacoes do usuario (texto mandado por ele em 2026-12-22)
Cada parte = (tick em que termina, portugues, ingles). Os tempos seguem as pausas dos audios. Rodar depois de vozes_usuario.py."""
import json, os, re, sys
R = sys.argv[1]
F = [
    [(48, "Olá, aqui quem fala é o capitão Munrow.", "Hello, this is Captain Munrow speaking.")],
    [(48, "Quero te parabenizar por aceitar essa missão.", "I want to congratulate you for taking this mission."),
     (118, "Essa base é nosso posto de comando no Oceano Pacífico.", "This base is our command post in the Pacific Ocean.")],
    [(74, "Os últimos profissionais que estavam no seu lugar desapareceram misteriosamente,", "The last professionals in your place disappeared mysteriously,"),
     (144, "juntamente com banhistas e pescadores da região.", "along with swimmers and fishermen from the area.")],
    [(40, "Você terá a missão de procurar e documentar", "Your mission is to find and document"),
     (88, "a causa do desaparecimento dessas pessoas.", "what caused these people to disappear.")],
    [(70, "O meu amigo Carlos foi o último a ficar nesse local antes de você.", "My friend Carlos was the last one to stay here before you."),
     (110, "Eu quero que você procure ele,", "I want you to look for him,"),
     (158, "pois ainda tenho esperança de que ele está vivo", "because I still have hope that he is alive"),
     (229, "em algum bolsão de ar no meio da água.", "in some air pocket out in the water.")],
    [(46, "Dentro do baú, na base, tem os equipamentos", "Inside the chest, in the base, is the equipment"),
     (99, "que serão necessários para você fazer essa busca.", "you will need for this search.")],
    [(26, "Ah, mais uma coisa.", "Oh, one more thing."),
     (105, "O Carlos estava usando o equipamento 017 na última missão dele.", "Carlos was using equipment 017 on his last mission."),
     (148, "Então, fique atento com isso.", "So keep an eye out for that.")],
    [(60, "Ah, e coisas grandes apareceram nesse lugar.", "Oh, and big things have shown up in this place."),
     (97, "Coisas gigantescas,", "Gigantic things,"),
     (145, "colossais assim pra se dizer.", "colossal, so to speak."),
     (226, "Então tome cuidado, eu não quero perder outro homem.", "So be careful, I don't want to lose another man.")],
]
FIM = ("Você achou todos! Volte pra cá o mais rápido possível, antes que eles te peguem!", "You found them all! Get back here as fast as you can, before they get you!")
for k, l in enumerate(("pt_br", "en_us")):
    p = f"{R}/resources/assets/talassofobia_mundo/lang/{l}.json"
    d = {c: v for c, v in json.load(open(p, encoding="utf-8")).items() if not c.startswith("radio.talassofobia.")}
    for i, f in enumerate(F, 1):
        for j, q in enumerate(f, 1):
            d[f"radio.talassofobia.{i}.{j}"] = q[k + 1]
    d["capitao.talassofobia.fim"] = FIM[k]
    open(p, "w", encoding="utf-8", newline="\n").write(json.dumps(d, ensure_ascii=False, indent=1) + "\n")
for p in [f"{R}/java/net/mcreator/talassofobiateste/mecanica/Transmissao.java"]:
    t = open(p, encoding="utf-8").read()
    dura = [int(x) for x in re.search(r"int\[\] DURA = \{(.*?)\}", t)[1].split(",")]
    assert dura == [f[-1][0] for f in F], dura
    t, n = re.subn(r"int\[\]\[\] LEGENDAS = \{.*\};", "int[][] LEGENDAS = {" + ", ".join("{" + ", ".join(str(q[0]) for q in f) + "}" for f in F) + "};", t)
    t = t.replace("; vazio = sem legenda, ate o usuario passar o texto do que gravou", "; escrito por modelo/legendas_radio.py, com o texto que o usuario mandou")
    assert n == 1
    open(p, "w", encoding="utf-8", newline="\n").write(t)
print("ok", sum(map(len, F)), "partes")
