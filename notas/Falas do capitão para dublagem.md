---
importancia: importante
tags: [importante, mod-minecraft-talassofobia]
data: 2026-12-22
---
# Falas do capitão Munrow para dublagem

Projeto: [[Mod Minecraft Talassofobia - visão geral]]. O usuário vai gerar as vozes com outra IA (F). Só o capitão tem voz; o personagem principal só tem legenda (F).
**Abertura:** rascunho (C), reescrito a partir do que foi ouvido das gravações do usuário numa chamada de voz. **Falta o usuário conferir.** As outras já estão no jogo como texto.
A abertura vai em um arquivo só; as outras, um arquivo por fala. O texto vai sem número.

## NO JOGO AGORA: só as gravações do usuário (F, 2026-12-22)
- Decisão do usuário: "eu quero que tenha só esses áudios, não quero mais nenhum". São 8 falas na abertura do rádio (`radio_01` a `08`) e `capitao_fim`, quando todas as provas estão no barco. **A voz 1 não é usada.**
- Farol, respostas de cada monstro e "nada novo": só texto no chat, na versão menos formal.
- Instalador: `modelo/vozes_usuario.py`. Sons anteriores guardados em `modelo/mcreator/sons_antigos`.
- **Legendas prontas (2026-12-22):** o usuário mandou o texto exato; está em `modelo/legendas_radio.py`.
- Som do rádio chamando refeito, a pedido ("ficou muito ruim"): `modelo/gerar_chamada.py`. O canal abre com chiado, dois toques de quatro notas e o canal fecha; repete a cada 8 s. Novo também o clique de atender (`radio_atende`).

## Alternativa guardada: voz 1, menos formal (F, 2026-12-22)
- O usuário escolheu a **voz 1** (deixou só ela no Voice Studio), pediu fala **menos formal** e **em partes, com pausas**. Vale o texto de `modelo/gerar_falas.py`; o texto formal abaixo ficou só como histórico.
- Cada pedaço é gerado separado e juntado com silêncio: 0,38 s na vírgula, 0,5 s nos dois-pontos, 0,75 s no ponto. Para refazer um pedaço, apagar o .wav dele e rodar de novo.
- Geradas em 2026-12-22 e mandadas para o usuário ouvir: pasta `Falas do capitão (ouvir)`. Esperando a resposta dele.
- **2026-12-22, 20h20: o usuário mandou 9 gravações próprias** (abertura 1 a 8: capitão, base, sumiço, causa, carlos, itens, carlos 017, perder; e `final 1 - volte para cá`). Tratadas com efeito de rádio em `Falas do capitão (ouvir)/gravadas pelo usuário`. Falta ele confirmar se substituem a voz 1 e passar o texto exato para as legendas.
- (Só se um dia voltar à voz 1:) `tratar_voz.py` com RADIO=1 e `vozes_capitao.py` (põe sons, legendas e os textos do chat iguais à voz).
## Sotaque (F, 2026-12-22)
- Tem que ser **português do Brasil**, sem sotaque de gringo nem de Portugal. Criar a voz com `design_voice` deu sotaque de gringo, porque a amostra dela é em inglês. Idioma em "Auto" deu sotaque de Portugal. Em teste: gerar direto com `language=pt-BR`, sem voz salva; o usuário escolhe entre 4 opções.

## Abertura no rádio: um áudio só (F)
Olá. Aqui quem fala é o capitão Munrow. Quero parabenizar você por aceitar esta missão. Esta base é o nosso posto de comando e monitoramento do Oceano Pacífico. Os últimos profissionais que estiveram no seu lugar sumiram misteriosamente. Você terá a missão de procurar e documentar a causa desses desaparecimentos. Quero também que você procure um amigo meu que sumiu nessa área: o Carlos. Ele saiu com o traje de mergulho número zero dezessete e não voltou à base. Eu ainda tenho esperança de que ele esteja lá no fundo, preso em algum bolsão de ar, e ainda esteja vivo. Coloque no seu barco todas as provas que conseguir e traga para cá, o mais rápido possível. No seu baú tem um radar. Use ele para procurar as criaturas embaixo do mar. Quando o radar captar alguma coisa, ele vai imprimir em papel uma cópia do que apareceu. No baú ao lado da sua cama está tudo o que você precisa para fazer essa busca. Coisas estranhas acontecem nesse lugar. Tome cuidado. Não podemos perder mais ninguém.

## Pistas dos monstros: sem voz, só texto no chat (F)
12. Preciso que você procure outra coisa.
13. O sonar mostrou uma sombra maior que um navio passando debaixo da sua base. Olhe pelo chão de vidro.
14. Achamos uma baleia com marcas de ventosa enormes. Olhe bem para o fundo e procure braços compridos no escuro.
15. Uma das nossas boias voltou partida ao meio. Procure algo grande e pálido, que nada em linha reta e nunca pisca.
16. O último mergulhador falou em algo vermelho, com muitos braços, logo abaixo dele. Depois o rádio ficou mudo.
17. Alguma coisa comprida está saindo das ruínas. Parece um cabo solto na água, até abrir a boca.
18. Se vir uma cúpula clara subindo devagar, não encoste. Os fios dela são mais compridos que a sua base.
19. Desça mais de noventa metros. Se aparecer uma luz sozinha no escuro, não é uma lanterna.

## Farol
20. E mais uma coisa: o último sinal do mergulhador zero dezessete veio do farol, ao sul da base.
21. Embaixo dele há uma cidade afundada. Siga as luzes do farol até o fundo e procure na catedral.

## Respostas aos registros: tocam no radinho do barco, ao guardar as provas (F)
22. Recebi o seu registro: o Leviatã nas profundezas. Então era verdade...
23. Recebi o seu registro: a lula gigante. Então era verdade...
24. Recebi o seu registro: o tubarão pálido. Então era verdade...
25. Recebi o seu registro: a lula colossal. Então era verdade...
26. Recebi o seu registro: a enguia das ruínas. Então era verdade...
27. Recebi o seu registro: a água-viva gigante. Então era verdade...
28. Recebi o seu registro: o peixe-pescador. Então era verdade...
29. Nada de novo? Então continue procurando.

## Fim
30. Você encontrou todos. Já basta. Guarde todas as provas no barco e volte para casa.