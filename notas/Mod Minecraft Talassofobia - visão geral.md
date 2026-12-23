---
importancia: principal
tags: [principal, mod-minecraft]
data: 2026-12-22
---

# Mod Minecraft — Talassofobia (visão geral)

Conversa por voz de 2026-12-21. Ideia de um mod **pequeno** de terror psicológico para Minecraft, feito no **MCreator**.

## Fundo do menu (F, 2026-12-22)
- O usuário mandou três imagens parecidas e pediu para escolher a melhor. Usada a **terceira**: mais nítida, mais escura e com a silhueta do bicho mais visível.
- **Animado em loop, a pedido:** o bicho passa lá atrás, os cardumes passam, a água e a luz de cima se mexem, sobem bolhas e as algas balançam. 48 segundos, sem emenda. Vídeo: `menu_animado_previa.mp4`.
- Como funciona: `modelo/menu/camadas.py` separa a imagem em camadas (`textures/gui/menu/`), `MenuMar.java` anima ao vivo e `modelo/menu/previa.py` faz as mesmas contas para gravar o vídeo. Mudou uma conta num, mudar no outro.
- **Leviatã do menu em 3D (F):** a sombra antiga era simples demais. Agora é um modelo próprio, com escamas, placas de osso, chifres, gola, velas com espinhos e luzes que brilham, nadando de verdade. **Só no menu:** o Leviatã do jogo (v7) ficou igual, a pedido. Arquivos: `gerar_leviatan_v8.py`, `menu/bicho3d.py` (prévia, mesmas contas de `MenuMar.java`), `leviatan_menu.*`. A imagem `bicho.png` ficou sem uso.
- As outras telas de fora do mundo usam o mesmo fundo, escurecido. Falta o usuário ver no jogo.
## Rosto gigante v5, sem olhos (F, 2026-12-22): no jogo, usar esta
![[rosto_v5_previa.png]]
- Pedido: maior de todos os jeitos, mais largo, muitos dentes e olhar amedrontador. `gerar_rosto_v5.py`: 16% mais largo que o v4 (era 42%, o usuário achou **grosso demais**), boca quase de orelha a orelha, 4 fileiras de dentes. **Sem olhos (F): só os buracos pretos** (`OLHOS = False` no gerador). A boca abre mais (26 em vez de 18).
- No jogo: uns 87 blocos de altura (eram 58) e 54 de largura (o v4 tinha 31). As distâncias em `Rosto.java` aumentaram junto, para ele caber na vista.
- **Mais leve, porque travava:** de 56 mil para 20 mil faces, textura com metade do tamanho, e ele não é mais desenhado na passada de sombras do shader.
- Instalado em 2026-12-22, a pedido; falta o usuário dizer o que achou no jogo. Testar: `/talassofobia rosto base`, `horizonte`, `frente` ou `costas`.
## Tubarão pendurado e o gigante que leva ele (F, 2026-12-22)
![[cena_tubarao_simulacao.png]]
- Pedido: o tubarão pálido já está pendurado na **frente** da base desde o começo, **menor** que o troféu antigo; em algum momento a tela corta para fora, só nessa parte, e a versão grande do mesmo tubarão engole ele. O gancho fica vazio.
- `Isca.java`: guindaste de madeira na ponta do cais (poste em 18, 321 a 340, 2; braço até z = -11), posto uma vez por mundo e só em lugar vazio, então vale também para mundo antigo. Tubarão com uns 5 blocos. O gigante ficou **maior a pedido (F):** de uns 75 para uns 128 blocos, com mais água espirrando.
- **Quando (F): 7 minutos depois de chegar na base.** O tempo conta desde a primeira chegada, mesmo se a pessoa sair; se ela estiver longe ou embaixo d'água na hora, acontece quando voltar. Não precisa mais de prova guardada. Espera a abertura do capitão acabar. Uma vez por mundo; não acontece com o ovo na mochila nem durante os finais. Mudar: `ESPERA` em `Isca.java`.
- **Som da cena (F):** cortava quando a vista voltava para o jogador. Agora os sons continuam e somem aos poucos, em 7 s (`Eco` em `Isca.java`).
- **Base limpa (F):** saíram o portal de madeira do meio do deque (o troféu agora fica no guindaste da frente) e o poço de mergulho com borda listrada; o piso virou vidro inteiro. Vale para mundo novo e antigo, uma vez só (`fecharPoco` em `Base.java`). A volta do mar passa a ser só pela escada na ponta do cais. Nos dois cais saíram as madeiras que ficavam no caminho, duas em cada um (`limparCais`; as que o usuário mostrou em foto eram as do cais principal). Os cais continuam, e o buraco que havia ao lado de uma delas foi fechado com tábua. Cuidado: bloco de cobre envelhece no mundo e muda de tipo; ao tirar peças por código, incluir os quatro tipos (sobrou um bloco do portal flutuando por isso).
- **Piso (F):** dentro da cabine (rádio e quarto) é todo de madeira; vidro só no deque, do lado de fora (`pisoDeDentro` em `Base.java`).
- **Vidro com borda leve (F):** borda completa e meio transparente em volta de cada vidro e vidraça, meio vazio. Sem borda, não dava para saber onde pisar; com cantinhos claros soltos, **parecia neve**. `modelo/gerar_vidro.py` faz textura e modelos (`assets/minecraft`), com `render_type` translúcido; `FORCA` = quanto a borda aparece (72 de 255). Vale para todo vidro comum do jogo.
- **Aprovado no jogo pelo usuário (2026-12-22):** cais sem as madeiras, buraco fechado e portal retirado.
- Sobra o gancho com um pedaço de corda. No final 2 o guindaste some junto com a base.
- Modelo: `gerar_trofeus.py pendurado`. Caminho do gigante: `modelo/cena_isca.py` simula e avisa se ele bate em blocos (não bate em nenhum). A mesma tabela `K` está no Java: mudar nos dois.
- Teste: `/talassofobia tubarao` (estando na base; pode repetir). **Compilado e simulado, ainda não visto no jogo.**
## Radinho no barco (F, 2026-12-22)
- Um **radinho pequeno**, amarelo e preto, fica em cima do armário de provas (não é o mesmo rádio da base). `gerar_radinho.py`, `radinho.*`, prévia `radinho_barco.png`; desenhado por `BarcoDesenho.java`.
- **Quando o jogador guarda no armário todas as provas de um bicho, o capitão responde pelo radinho (F):** "Recebi o seu registro: X. Então era verdade...". O visor e a luz piscam enquanto ele fala. Depois vem a próxima pista, ou a despedida se já foram todos (C).
- Ao guardar provas, o chat só diz o que falta dos bichos que **já têm alguma prova no armário**; dos outros não aparece nada (F).
- O rádio da base continua com a abertura e as pistas. Se há provas prontas fora do barco, o capitão pede para guardar lá (C, só chat).
- Teste: `/talassofobia provas <nome>` dá todas as provas do bicho. **Compilado, ainda não visto no jogo.**
## Dublagem por IA (F, 2026-12-22)
- Programa: **Voice Studio**, que roda no próprio PC (http://127.0.0.1:3900/mcp/, precisa estar aberto). O Claude está conectado a ele pelo .mcp.json da pasta jogo roblox e pode gerar as falas. Sem placa de vídeo, 5 segundos de fala levaram cerca de 75 segundos. Voz que o usuário testou: homem, meia-idade, tom grave.
- O usuário vai gerar as vozes do capitão com outra IA. Roteiro (11 áudios; as pistas dos monstros ficam só no chat, F): [[Falas do capitão para dublagem]]. A abertura espera a conferência dele; depois vira também a legenda do rádio.

## Farol que gira (F, 2026-12-22)
- No alto do farol há uma **lâmpada giratória** de latão com **dois fachos de luz opostos**, que passam por cima da base. Uma volta leva 14 s (C). De noite os fachos são mais fortes. O usuário gostou e pediu os fachos **mais largos** (cerca de 1,6 vez) (F). O vão que sobrava no vidro do lado sul foi fechado; a saída da escada é a do leste. São só desenho: não clareiam os blocos onde batem, porque o Minecraft não tem luz que anda.
- **Anotação nova do Carlos dentro do farol (F):** papel nº 6, "Dia 4, de noite", em cima de um barril na entrada, com uma lanterna. O papel da varanda continua. Agora são 6 papéis.
- Mundos antigos mudam sozinhos ao abrir. Código: `LuzDoFarol.java`, `Papel.noFarol`, `modelo/gerar_farol_luz.py`, `gerar_papeis.py`. Bloco: `talassofobia_mundo:luz_farol`.
- Ideias para enriquecer a base (C, não feitas): gerador com lâmpada fraca, caixas de suprimento, redes de pesca, mastro com bandeira rasgada.
## Rádio de verdade na base (F, 2026-12-22)
- A caixa de música virou um **rádio** com modelo e textura próprios: alto-falante, mostrador que brilha, ponteiro, chaves, botões, telefone e antena. A luz vermelha **pisca quando estão chamando** e fica acesa durante a transmissão (C).
- Troca sozinho ao abrir o mundo, também nos mundos antigos. Não quebra no sobrevivência, porque a história depende dele (C). O baú não foi mexido (F).
- Código: `Radio.java`, `modelo/gerar_radio.py`, `radio_v2.bbmodel`. Bloco: `talassofobia_mundo:radio`. **Ainda não visto no jogo.** Prévia: ![[radio_novo.png]]

## Dois finais, limite do mapa e apagão (F, 2026-12-22)
- **Final 1 de 2, ir embora (F):** com as 16 provas no armário, clicar nele de novo liga o motor. O barco sai para o norte e o jogador vê a base ficar para trás, com o Leviatã saltando atrás dela (C). Fala do personagem (F): **"Tenho que levar essas provas o mais rápido possível."** Depois: FIM, "Final 1 de 2", "Obrigado por jogar".
- **Final 2 de 2, ganância (F):** o Leviatã cai em cima de quem levou o ovo de ouro. Tela preta por 7 segundos: **"Você foi ganancioso. Poderia ter feito o seu trabalho sem fins lucrativos. Agora pessoas continuam sumindo."** O texto some aos poucos e aparece **"Obrigado por jogar"**; depois o jogo vai para o **menu inicial**. Dá para entrar de novo no mesmo mundo. Não há mais tela de morte.
- **A base é levada junto (F):** se a pessoa estiver na base ou no barco, o Leviatã escancara a boca e engole a base inteira. No último instante a tela mostra a cena de longe (C), depois vem o preto. A base some só na tela: no mundo ela fica no lugar, com baú e tudo, e reaparece quando o jogador volta. Código: `Engolir.java`. Fotos: ![[base_engolida_jogo.png]]
- **Ainda sem ver no jogo:** os 7 segundos e a ida para o menu inicial; depois do teste, a câmera foi para o lado norte (o farol tapava a base), mais longe e mais para cima, e a espuma do ataque diminuiu.
- No final 1 o jogador volta para o barco sem sair do mundo (C). No final 2, ao entrar de novo, está no barco com os itens, menos o ovo.
- **O personagem principal não tem voz, só legenda (F).** "Tem algo atrás de mim" não toca mais a gravação; as falas do rádio e do capitão continuam com áudio. Não falta mais gravar nenhuma fala do personagem.
- **Limite do mapa (F):** a 400 blocos do meio (x 20, z 100) uma correnteza empurra de volta e o personagem diz "Que correnteza... Vou voltar."; ninguém passa de 460 (medidas C).
- **Apagão (C):** na primeira vez que alguém fica na cidade, as luzes piscam e se apagam por 75 segundos, e o Leviatã passa logo acima da torre da catedral. É o que o Carlos conta no papel do dia 2.
- Código: `Final.java`, `CenaFinal.java`, `Limite.java`, `Apagao.java`; textos e motor em `modelo/gerar_final.py`.
- **Falta:** textos das 11 falas do rádio, shader próprio. Não testado: Distant Horizons, shader, mais de um jogador.
- Fotos: ![[finais_jogo.png]]

```
/talassofobia final       (final 1)
/talassofobia ataque      (final 2)
/talassofobia apagao      (luzes da cidade)
```

## História do Carlos e ovo de ouro (F, 2026-12-22)
- **Carlos é o mergulhador 017 (F).** Escreveu **5 papéis**, espalhados uma vez por mundo, também em mundos antigos. Clicar abre a leitura e guarda o papel. Textos escritos pelo Claude (C), fáceis de trocar em `modelo/gerar_papeis.py`.
  1. Base, mesa da sala do rádio: lugar da cidade (**X 20, Z 190**) e do farol.
  2. Base, posto de observação: algo passou embaixo do vidro.
  3. Farol, varanda do alto.
  4. Cidade, rua entre o farol e a catedral, com uma lanterna ao lado.
  5. Cripta, junto do corpo: "Leve a minha placa. NÃO LEVE O OVO DE OURO."
- **A placa 017 é o objetivo (F):** prova se ele está vivo ou morto. Pegar a placa **não** atrai mais o Leviatã.
- **Ovo de ouro (F):** fica na mesma cripta, no **canto ao lado da escada**, atrás de quem desce. **O papel vem antes do ovo (F, 2026-12-22):** o ovo está sempre lá (não surge do nada, F), mas quem desce vê primeiro o Carlos e o papel. A frase só aparece quando a pessoa olha para o ovo. Mundos antigos mudam sozinhos. Ainda não visto no jogo. Perto dele aparece "Eu acho melhor não pegar isso". Quem chega com ele à superfície é **atacado**: uns 20 s depois o Leviatã salta de longe, vem na direção da pessoa e cai em cima, uns 20 s depois de sair da água.
- **Câmera presa no ataque (F, 2026-12-22):** quando o Leviatã pula, a câmera segue a cabeça dele sozinha e o mouse não vira a vista, até ele comer a base (`Seguir.java`). Dá para andar (C). Legenda, sem voz: "Eu não deveria ter pegado esse ovo." Ainda não visto no jogo.
- **Detalhes do ataque (C):** é o final 2 (seção acima); o ovo volta para a cripta. Largar o ovo antes de subir evita o ataque; depois que a contagem começou, não adianta.
- A escada do farol agora chega até a varanda (antes acabava embaixo do teto).
- Código: `Papel.java`, `PapelDesenho.java`, `Ovo.java`, `OvoDesenho.java`, `SaltoDoLeviata.atacar`; ovo em `modelo/gerar_ovo.py`.
- **Pitfall:** não pôr `@EventBusSubscriber` numa classe de entidade que guarda o próprio `EntityType`: ela carrega cedo demais e o jogo fecha com "Registry is already frozen". Usar uma classe interna.
- Fotos: ![[papeis_carlos.png]] ![[ovo_ataque_jogo.png]]

```
/tp @s 23 -17 194                             (cripta; altura varia com o mundo)
/give @s talassofobia_mundo:ovo_leviata       (ovo de ouro)
/talassofobia ataque                          (ataque na hora, sem o ovo)
```

## Nado do Leviatã (F, 2026-12-22)
- O usuário achou que, com 2000 blocos, ele "tá só indo". A ondulação antiga levava 33 s e tinha só 60% da curva.
- **Agora:** `Nado.java` move cada osso. A onda sai da cabeça e cresce até a cauda, que balança uns 180 blocos para cada lado; uma ondulada em 14 s; as nadadeiras remam duas vezes por ondulada. Salto e ataque não mudaram.
- As nadadeiras não entram no chão. Quando ele passa ao lado, passa mais longe (150 em vez de 55), para o balanço não atravessar a pessoa. A foto acompanha o corpo curvo.
- Velocidade: `CICLO` em `Nado.java` (menor = mais rápido). Prévia: `modelo/previa_nado.py` tem as mesmas contas; vídeo `leviatan_nado_previa.mp4`. Falta o usuário aprovar no jogo.
## Jogar com amigos (F, 2026-12-22)
- Pedido do usuário: ao criar o mundo, escolher quantas pessoas vão jogar; o baú do quarto vem com um kit e **32 carnes** (cozidas, C) para cada uma. Kit: máscara, tanques, câmera, radar, hidrofone, arpão e lança.
- Botão **Jogadores** (1 a 6, C) na aba "Jogo", embaixo de "Permitir comandos". O número é vermelho e pisca, com um brilho em volta do botão, até a pessoa clicar (F: para ninguém esquecer). Se não couber tudo, o baú vira duplo. Chegou alguém depois: `/talassofobia jogadores 2`. Código: `Jogadores.java`, `MundoPadrao.java`.
- **Como as cenas ficam com mais gente:** eventos, rádio e chegada valem para cada um. No final 1 só vai embora quem liga o motor. No final 2, se for o dono do mundo, o mundo fecha para todos.
- **Não testado com duas pessoas de verdade.**
- Ideia do usuário: um **modpack** com o mod, Distant Horizons e o shader. Falta conferir as licenças e testar juntos.

## Publicação (F, 2026-12-22)
- Pasta `Publicação/`: [[Publicar - copiar e colar]] (nome, resumo, categorias, prompt da logo), [[Descrição do mod (português)]], [[Descrição do mod (inglês)]] (as duas com a lista de comandos), [[Prompt da capa]], 15 prints em `prints/` e o arquivo pronto `Talassofobia-1.0.0.jar`.
- O mod aparece no jogo como "Talassofobia", de Felipe S.V. O id interno continua `talassofobia_teste` (mudar quebraria os mundos). A licença "All Rights Reserved" e a logo provisória (cabeça do Leviatã) foram escolha do Claude. **Falta:** nome final, logo do usuário e enviar para o site.
- **Se o MCreator gerar o código de novo**, a ficha volta a "Talassofobia Teste": copiar de novo `modelo/mcreator/neoforge.mods.toml` e `talassofobia_logo.png`.
- **Logo (F, 2026-12-22):** o usuário pediu uma foto do Leviatã no jogo, de boca aberta. Três versões quadradas em `Publicação/logo`; o mod usa a 1. A água foi clareada e o fundo refeito (`modelo/gerar_logo.py`); no jogo o fundo é mais escuro. ![[logo-1-cabeca.png]]
- **Final 1:** a legenda "O Carlos ficou lá embaixo." saiu a pedido do usuário (o Carlos já estava morto). Agora: "Eles precisam saber o que vive aqui embaixo."
- Os prints saíram de um mundo de teste separado (`modelo/mcreator/TesteVisual.java`). Vistos no jogo: chegada de barco com espuma, mastro no lugar novo, cena do tubarão, salto, farol e base.
- **Com o BSL**, os monstros a mais de 100 blocos quase somem no escuro; sem shader aparecem bem. A descrição avisa.
## Barco liso, mastro de lado e escadas (F, 2026-12-22)
- **Chegada de barco:** o usuário aprovou a animação, mas o barco parecia travar. Causa: a câmera só virava a cada tique (20 por segundo). Agora vira a cada quadro (`Chegada.Tela.virar`). Regra para as próximas cenas com câmera que gira: usar `ViewportEvent.ComputeCameraAngles`, não só `Marker.moveTo`.
- **Mastro do tubarão pendurado:** saiu da frente da porta (18, 2) e foi para o píer do outro lado do barco (28, 4), à **esquerda de quem olha para a porta**. Tubarão em 28.5, 326.7, -10.5. Cena do gigante mudada junto; `modelo/cena_isca.py` não acusou batida na base, no mastro nem no barco. Mundo antigo: muda sozinho ao abrir (marca `_guindaste2`).
- **Escadas:** mais quatro da água para os píeres, duas no principal e duas no outro (marca `_escadas`).
- Falta ver no jogo.
## Ataque pela frente e assinatura (F, 2026-12-22)
- **Ataque do Leviatã (ovo de ouro):** decisão do usuário: ele só aparece na frente ou nos lados da **porta da base** (a porta dá para o norte, em 18, 322, 28), nunca atrás, porque de lá não dá para ver. Até 80 graus para cada lado (`SaltoDoLeviata.atacar`). A fala "atrás de mim" só aparece se ele estiver mesmo nas costas.
- **Assinatura:** "Feito por Felipe S.V" (escrito assim, a pedido do usuário) embaixo de "Obrigado por jogar", nos dois finais (`final.talassofobia.feito`).

## Chegada de barco, som do salto e óculos (F, 2026-12-22)
- **Cena de chegada** (pedido do usuário): num mundo novo, a tela mostra de longe o barco vindo do mar com espuma atrás, fazendo a curva e entrando de ré na vaga. Ele para e o jogador já pode andar; só depois o rádio chama. Dura uns 20 s e espaço pula. Código: `Chegada.java`; simulação: `modelo/cena_chegada.py` (sem batidas) e ![[chegada_barco_simulacao.png]]. Ver de novo: `/talassofobia chegada`. No mundo o barco nunca sai da vaga, só o desenho dele anda.
- **Salto do Leviatã mudo no ar:** o rugido acabava aos 13 s e o próximo som só vinha aos 21 s; o canto contínuo era desligado no salto. Agora ele canta o salto inteiro e ruge de novo no alto do arco.
- **Óculos de mergulho:** o jogo desenhava o ícone do item em cima da cabeça. Escondido no modelo do item (`display.head` com escala 0); os óculos no rosto continuam.
- **Publicação:** o usuário quer postar o mod e recomendar o shader BSL na descrição.
- Falta ver as três coisas no jogo.
## Foto dos gigantes corrigida (F, 2026-12-22)
- O usuário fotografou a lula gigante e a foto dizia "não tem nenhum monstro nela". Causa: `Gigante.antes` pula todo desenho que não seja o dele, e a câmera redesenha o bicho para reconhecê-lo; valia para **todos** os gigantes.
- Correção: `Gigante.Desenho.medir` libera o desenho da câmera, e ela não descarta mais o gigante pelo lugar escondido da entidade. Cada foto escreve uma linha `foto:` no registro do jogo, para achar problemas. Testado: a lula gigante foi reconhecida.
## Canto contínuo do Leviatã (F, 2026-12-22)
- O usuário achou estranho: o som começava e já parava. O canto tinha uns 12 s de som e a passagem dura mais de um minuto e meio.
- **Agora** ele canta sem parar do começo ao fim da passagem: `leviatan_nadando.ogg`, 48 s que emendam neles mesmos (`gerar_canto_continuo.py`). Fica mais alto quando ele chega perto e some devagar quando vai embora (`Canto` em `SonsDoMar.java`). O canto curto continua na fita do hidrofone. Falta o usuário ouvir no jogo.
## Monstros de 1000 a 2000 blocos, cidade e farol (F, 2026-12-22)
- **Vale mais que todas as seções abaixo** (tamanhos, velocidades, modelos).
- **Tamanhos pedidos (F):** Leviatã **2000 blocos**, lula gigante **1500**, tubarão, lula, enguia e água-viva **1000**. O caranguejo vai do fundo até quase a superfície. O peixe-pescador ficou com uns **450**, porque é alto e não caberia no mar com 1000 (C).
- **Modelos lisos** (sem cubos) para Leviatã, as duas lulas, água-viva e rosto gigante: `gerar_leviatan_v7.py`, `gerar_lulas_v3.py`, `gerar_agua_viva_v2.py`, `gerar_rosto_v4.py`, todos por cima de `malha.py`. Não abrem no Blockbench: são arquivos `.malha`, desenhados por `Malha.java` e `BichosLisos.java`.
- **Passam mais devagar (F):** a passagem dura de 1 minuto e meio a 3 minutos.
- **Cidade afundada (F), sempre no mesmo lugar:** centro em **x 20, z 190**, no fundo do mar. Catedral, 18 casas e naufrágio. **Farol (F)** em **x 20, z 112**: sobe do fundo até acima da água e a luz é vista da base. Nascem também em mundos antigos (`Cidade.java`, `gerar_cidade.py`).
- **Carlos** está morto na cripta da catedral; o que atrai o Leviatã é o ovo de ouro (seção acima).
- **Máscara e tanques (F):** `Mergulho.java`. Os tanques dão 10 minutos de ar e enchem na base; a máscara deixa ver 40% mais longe e, desde 2026-12-22, os monstros de umas 2 vezes mais longe que sem ela (`Gigante.neblina`). **Achar os monstros (F, 2026-12-22):** se o bicho está fora da mira, o radar diz a direção e a distância (até 550 blocos), mas só vale como prova apontando para ele. Ficam no baú do quarto.
- **Armário do barco (F):** os nomes dos bichos ficam como **"???"** até a primeira prova; só "Mergulhador 017" aparece desde o começo.
- **Rochas (F):** descem 24 blocos dentro do chão, para não flutuar em ladeira. Só vale em partes do mapa ainda não visitadas.
- **Pitfall:** o Minecraft só desenha um bicho se o pedaço do mapa onde a entidade está já foi desenhado. A entidade dos gigantes fica 45 blocos abaixo do jogador, então eles sumiam para quem olhava reto. `Gigante.Desenho.esquecidos` desenha assim mesmo.
- **Pitfall:** `EntityLeaveLevelEvent` também dispara quando o bicho só muda para um pedaço do mapa não carregado; conferir `isRemoved()`.
- Os gigantes têm luz própria para dar para fotografar: `Gigante.LUZ` (11, de 0 a 15).
- **Testado com Sodium e Iris** (sem shader ligado): 55 a 60 quadros por segundo.
- **Atenção:** em 1 de 9 testes o jogo travou em "Salvando mundo" ao fechar, logo depois de vários teletransportes seguidos para longe. Causa não achada (um pedaço do mapa ficou com a geração pela metade).
- O código das 4 rochas está **travado** no MCreator, para ele não voltar à altura antiga; `gerar_mod.ps1` também devolve as rochas e as texturas.
- Cópias das malhas, texturas e estruturas em `modelo/mcreator`. Fotos: ![[monstros_2000_jogo.png]] ![[cidade_farol_jogo.png]]
- O que falta está na primeira seção.

### Comandos novos
```
/tp @s 20 325 100                (farol)
/tp @s 20 40 190                 (em cima da cidade)
/give @s talassofobia_mundo:mascara_mergulho
/give @s talassofobia_mundo:tanques_oxigenio
/talassofobia evento caranguejo
```

## Antes: Leviatã de 1000 blocos, foto + radar (F, 2026-12-22)
- Vale mais que as seções abaixo desta (armas, provas do armário).
- **Leviatã: 1000 blocos de comprimento** (escala 28,37; pedido de 2026-12-22, antes eram 650). A entidade fica escondida junto do jogador e o corpo é desenhado à parte (`Gigante.java`), porque o jogo só mostra bicho com o centro perto. **Nasce e passa rente ao fundo do mar**: as costas ficam uns 160 blocos abaixo da superfície; a passagem leva uns 40 s.
- **Salto:** a 500 blocos, dura 28 s. O respingo da queda agora cresce junto com a cabeça (tempos medidos no esqueleto: `modelo/medir_salto.py`). Pitfall: o jogo só desenha o mar até a distância de renderização e corta tudo além de 4x ela; por isso o respingo parecia estourar no ar. `Gigante.java` desenha o mar até o horizonte enquanto o Leviatã existe.
- Outros bichos maiores (escalas): água-viva 3,2; lula gigante 4,2; tubarão 3,4; lula 2,6; pescador 4,1; enguia 3,8; caranguejo 3,6. Texturas simplificadas (`preparar_texturas.py`; as originais continuam em `modelo/`).
- **Arpão e lança voltaram (F, 2026-12-22):** ficam no baú do quarto, com a câmera, o radar e o hidrofone. Só servem para os **peixes pequenos**; os monstros não levam dano (`Armas.java`). O arpão recarrega sozinho em 1,5 s.
- **Peixes pequenos (F, 2026-12-22):** `Peixe.java`, 3 cores, nadam em grupo e fogem; até uns 26 em volta do jogador; o peixe pescado vira bacalhau e vem na direção de quem acertou. Modelo: `gerar_peixe.py`.
- **Chegada (F, 2026-12-22):** nasce no barco, o rádio fica chamando e o personagem diz "Acho que tem alguém me chamando no rádio..." (legenda pronta). Só legenda, sem voz (F). O capitão só fala quando o jogador clica no rádio.
- **Provas:** foto + radar de cada bicho; o Leviatã pede também o **som** (`leviatan_canto`, só dele), gravado em fita com o hidrofone. O armário do barco tem 16 partes (7 bichos + placa 017).
- Itens novos: `radar_mergulho` (segurar 3 s), `hidrofone` (segurar 5 s), `leitura_radar`, `prova_som_leviata`. Código: `Aparelhos.java`, `Provas.java`.
- Corrigido: com distância de simulação baixa os bichos dos eventos paravam no caminho (`Eventos.manter`).
- Arquivo para testar: `talassofobia-teste.jar` (Minecraft 1.21.1, NeoForge). Fotos: ![[leviata_1000_base.png]] ![[leviata_1000_salto.png]] ![[leviata_1000_fundo.png]] ![[armario_foto_radar.png]]
- **Falta:** lugar da gravação "base. missão", onde achar a placa 017. Não testado: com Distant Horizons, com shader, com mais de um jogador.

- **Base automática (feita e testada):** no mundo Talassofobia a base já existe quando o jogo começa; o jogador nasce e renasce no barco, de frente para o armário (`Base.java`). Ao criar um mundo, o tipo Talassofobia já vem escolhido (`MundoPadrao.java`). O jogo mostra um aviso de recursos experimentais: é normal, só confirmar.

### Comandos de teste
Criar mundo no **Criativo** (ou com comandos ligados), tipo de mundo **Talassofobia**.
```
/tp @s 23 320 9                  (volta para o barco)
/give @s talassofobia_teste:camera_mergulho
/give @s talassofobia_teste:radar_mergulho
/give @s talassofobia_teste:hidrofone
/give @s talassofobia_teste:prova_placa_017
/talassofobia evento leviata     (ou lula_gigante, tubarao, lula, enguia, agua_viva, pescador, rosto, salto)
/talassofobia evento             (sorteia um)
/talassofobia salto
/talassofobia transmissao        (repete as falas do rádio)
/talassofobia enviar             (conta ao capitão o que foi achado)
/talassofobia achar tubarao      (registra sem prova)
```
## Como chegamos aqui
- Ideia inicial: personagens/criaturas realistas.
- Depois: pegar uma **fobia** e transformar em mod pequeno.
- Fobias sugeridas: tripofobia (criatura/caverna cheia de furinhos que se mexem), megalofobia (gigante no nevoeiro que só caminha no horizonte), manequim que só se mexe quando você não olha, **talassofobia** (medo do fundo do mar).
- **Escolhida: talassofobia** (o usuário tem muito medo disso).

## Conceito do mod
- **Mundo só de oceano**, com **ilhotas pequenas** espalhadas.
- **Atualizado em 2026-12-21:** o jogador nasce numa **base flutuante** em cima da água e explora com máscara e tanques de oxigênio; detalhes em [[Ideias - criaturas, ruínas e provas]].
- Ideia original: o jogador nasce numa ilha sem nada (estilo sobrevivência; Raft foi citado só como exemplo, não é para copiar).
- **História atual:** o jogador é convocado pelo chefe da Marinha e chega de barco à base; monstros aparecem a cada 5 a 10 minutos (ver a nota de ideias).
- História original (substituída): naufrágio. Você acorda na ilha e acha **anotações** de quem esteve ali antes; cada anotação revela um pouco do que vive lá embaixo.
- **Objetivo:** juntar itens indo de ilha em ilha.
- **Regra central:** **barco não funciona** — só dá para ir **nadando**, o que obriga a olhar/explorar o fundo do mar.

## Medo / atmosfera
- O medo vem do **fôlego**: mergulhar, água escurecendo, som abafando.
- Quanto mais fundo, mais perto a "coisa" fica.
- **Monstro principal:** criatura **enorme** que quase nunca ataca, só **passa embaixo de você** — o susto vem da escala.
- **Peixes menores e estranhos** que seguem o jogador de longe.

## Ferramenta
- **MCreator** (visual, por menus e blocos). Claude gera os elementos por script num projeto de teste (ver "Primeiro teste no MCreator") e planeja cada peça (criatura, procedimentos, dimensão, itens).

## Decisões técnicas (2026-12-21)
- **Minecraft 1.21.1 + NeoForge**, última versão do MCreator.
- Começar pelo **monstro** (Leviatã; no MCreator o elemento é **Living Entity**).
- Ele **não dá susto, não ataca e não tem colisão relevante**: só é visto. O efeito é "meu Deus, olha o tamanho disso".
- **Distant Horizons**: ideia de usar junto para dar distância ao mar. Ele desenha terreno distante, não entidades; falta testar até onde o monstro aparece.

## Modelo do Leviatã (feito)
- Pasta `modelo/`: `leviatan.bbmodel` (Blockbench, Modded Entity), `leviatan.png` (textura 512x512) e `gerar_leviatan.py` (gera os dois; mudar medidas/cores nele e rodar de novo sobrescreve edições feitas à mão no .bbmodel).
- 51 cubos, cerca de 18 blocos de comprimento em escala 1. Serpente abissal: boca aberta com dentes, olhos claros, pontos luminosos nas laterais, nadadeiras.
- Ossos encadeados (`corpo1`..`corpo7`, `cabeca`, `mandibula`, nadadeiras) prontos para animar o nado.
- O Blockbench não aceita digitação em segundo plano; gerar o `.bbmodel` por script e abrir funciona melhor.

### Versão 4, a mais realista (atual, falta conferir o visual)
- Pedido: "mais realista, não tenha dó" (pode ficar pesado).
- Arquivos: `leviatan_v4.bbmodel`, `leviatan_v4.png` (3072x2112, 3 pixels por unidade), `gerar_leviatan_v4.py`. A v3 é a mesma forma, com pele menos refinada (2048x1408). Todas as versões foram mantidas.
- 873 cubos. Corpo e cabeça com caixas giradas em volta do eixo (seção redonda, sem degraus). Nadadeiras em placas finas **recortadas por transparência**, com contorno curvo; as da frente têm 4 ossos cada, para ondular.
- Cuidados ao exportar: o Java pode passar do limite de 64 KB por método (se passar, dividir a criação do modelo em métodos menores); a textura precisa de render com transparência (cutout); testar desempenho.

### Animação de nado (aprovada pelo usuário: "ficou perfeito")
- `leviatan_v4_nado.bbmodel` = v4 + animação `nado` (ciclo de 6 s, em loop, 30 ossos). `animar_nado.py` gera em segundos; `T` muda a velocidade.
- Onda lateral que cresce da cabeça até a cauda, nadadeiras batendo devagar, mandíbula respirando. O corpo em repouso ficou reto (a curva vem da animação).

### Versão 2
- Pedido: gostou da v1, mas quer **mais realista** (pode ficar pesado) e **nadadeiras muito grandes**, na frente e atrás.
- Arquivos: `leviatan_v2.bbmodel`, `leviatan_v2.png` (1024x1024), `gerar_leviatan_v2.py`. A v1 foi mantida.
- 577 cubos, cerca de 28 blocos de comprimento em escala 1. Corpo em anéis arredondados, pele pintada por posição 3D (contínua entre cubos), guelras, cicatrizes, dentes cônicos.
- Nadadeiras da frente com cerca de 8 blocos cada, as de trás com 5, cauda em meia-lua com cerca de 10 de altura.
- Ossos: `corpo1`..`corpo10`, `cabeca`, `mandibula`, nadadeiras com braço + ponta, `cauda`.
- Desempenho no jogo ainda **não testado**.

## Modelo da Água-viva gigante (feito, falta o usuário aprovar)
- `agua_viva.bbmodel`, `agua_viva.png` (3072x768), `gerar_agua_viva.py`. 556 cubos, cerca de 6 blocos de largura por 14 de altura em escala 1.
- Cúpula translúcida com faixas vermelhas e borda ciano, órgãos por dentro, 6 braços franzidos, 24 tentáculos, abas na borda.
- Animação `nado` já inclusa: 5 s, contrai rápido e relaxa devagar (usa escala, rotação e posição).
- No jogo precisa de render **translúcido** (com cutout a cúpula fica opaca).
- `base_modelo.py`: base reaproveitável (textura, UV, ossos, animação, exportar .bbmodel) para as próximas criaturas.

## Modelo do Tubarão pálido (feito, falta o usuário aprovar)
- **Usar `tubarao_v2.bbmodel`** + `tubarao_v2.png` (3072x1152), gerados por `gerar_tubarao.py`. O `tubarao.bbmodel` é rascunho (a cabeça ficou quadrada e o usuário pediu para refazer).
- 975 cubos, cerca de 17 blocos de comprimento em escala 1. Pele pálida com cicatrizes, 5 guelras, olhos leitosos, duas fileiras de dentes em cima.
- Animações: `nado` (3,4 s, loop) e `ataque` (1,2 s, uma vez: ergue a cabeça, abre a boca, avança e morde).

## Modelo do Peixe-pescador (feito, falta o usuário aprovar)
- `pescador.bbmodel`, `pescador.png` (3072x768), `gerar_pescador.py`. 912 cubos, cerca de 7 blocos de comprimento em escala 1.
- Corpo redondo e escuro com verrugas e espinhos, boca enorme com dentes de agulha, isca ciano na ponta da vara, macho parasita grudado na barriga (detalhe real da espécie).
- Animações: `nado` (5 s, loop, balança a isca) e `ataque` (1 s, uma vez, bote com a boca escancarada).
- No jogo, a isca deve brilhar no escuro (camada emissiva), a fazer no MCreator.

## Últimas seis criaturas (feitas em 2026-12-21, falta o usuário aprovar)
Cada uma tem `nome.bbmodel`, `nome.png` e `gerar_nome.py` na pasta `modelo`.

| Arquivo | Cubos | Animações | Detalhes |
|---|---|---|---|
| `lula` | 982 | `nado` 5 s, `ataque` 1,3 s | olho dourado enorme, 8 braços com ventosas, 2 tentáculos que esticam, bico |
| `enguia` | 741 | `nado` 3,6 s, `ataque` 0,9 s | moreia malhada com limo; encolhe em S e dá o bote |
| `caranguejo` | 814 | `andar` 3,2 s, `escondido` 4 s, `levantar` 2,6 s (para no fim) | tijolos, coluna quebrada e anêmonas nas costas: parece ruína até levantar |
| `arraia` | 415 | `nado` 4,6 s, `fugir` 1,5 s (loop) | pacífica; barriga clara com manchas |
| `cardume` | 624 | `nado` 6 s, `fugir` 1,6 s (para no fim) | 24 peixes numa entidade só; depois de `fugir`, a entidade deve sumir |
| `mergulhador` | 813 | `parado` 7 s, `andar` 2,4 s, `encarar` 3 s (para no fim), `agarrar` 1,4 s | escafandro de cobre, placa **017** no peito, rosto pálido atrás do vidro |

- `kit.py`: partes prontas (`cadeia` para tentáculos/patas/caudas com ossos, `esfera`, `espinho`, `olho`, `Cabeca` com boca que abre, `agulhas` para dentes, `Bicho` com `rot`/`pos`/`esc`).
- O número 017 foi escolhido na modelagem; dá para trocar em `gerar_mergulhador.py`.
- Nada foi testado no MCreator nem no jogo. O `cardume` tem 2256 quadros-chave: é o mais provável de estourar o limite de tamanho de método do Java.

## Correções pedidas pelo usuário (2026-12-21) — usar estes arquivos
- **`tubarao_v3`** (1127 cubos, `gerar_tubarao_v3.py`): focinho mais curto e redondo, boca e queixo maiores, lábios com volume, sem a bolinha no nariz. Mesmas animações da v2.
- **`mergulhador_v2`** (813 cubos, `gerar_mergulhador_v2.py`): vidro preto, sem rosto, e animação `sentado` (8 s, loop) para a missão do desaparecido. As animações antigas continuam no arquivo, sem uso.
- **`lula_v2`** (1078 cubos, `gerar_lula_v2.py`): 10 articulações por braço; `nado` 8 s e `ataque` 1,5 s refeitos (ondas em duas direções, pontas que enrolam, cada braço no seu ritmo). Tem 3131 quadros-chave: se a exportação reclamar, reduzir `SEG` ou os passos.
- **`lula_gigante`** (898 cubos, `gerar_lula_gigante.py`): versão escura de fundo, animação `passar` 14 s. **Escala no jogo = 0,73 × a escala do Leviatã** para dar metade do comprimento dele (Leviatã 444, lula 304 unidades).
- **`cardume_fundo`** (224 peixes simples, 252 quadros-chave) para ficar longe, e **`cardume_perto_v2`** (45 peixes de detalhe médio, 630 cubos, 1890 quadros-chave, `nado` e `fugir`) para vir até o jogador; o usuário achou poucos os 9 peixes do `cardume_perto`. Substituem o `cardume`. No MCreator: o de fundo nasce longe e não se aproxima; o de perto é mais raro.

## Ruína: catedral afundada (feita em 2026-12-21, falta o usuário aprovar)
- O usuário pediu a ruína "um pouquinho grande": **47 × 48 × 47 blocos**, 11.266 blocos sem contar a água. Desenho (C): catedral sem teto com rosácea, torre do sino em pé e quebrada, outra torre tombada, duas casas, cripta com túmulos e túnel secreto até uma das casas.
- `ruina_catedral.nbt` = estrutura de verdade para o Minecraft 1.21.1 / MCreator. `ruina_catedral.bbmodel` = só maquete para ver no Blockbench (1 bloco = 4 unidades). Gerador: `gerar_ruina.py`.
- Os **7 blocos de baixo ficam enterrados** (cripta e fundação): o chão da rua é a camada y = 6, a contar de 0. Frente = norte.
- Conferido fora do jogo: 53 estados de bloco comparados com os do 1.21.1, e todas as salas são alcançáveis nadando. **Falta testar no jogo.**
- Ideias de uso (C): enguia nas janelas e no túnel, caranguejo na rua.
- **Decidido (F):** o mergulhador desaparecido fica **preso na cripta**.

## Base flutuante (modelada em 2026-12-21, falta o usuário aprovar)
- **Usar a v3:** `base_flutuante_v3.nbt` = estrutura para o Minecraft 1.21.1 / MCreator; `base_flutuante_v3.bbmodel` = maquete. A v3 tem o guincho mais alto, para os troféus, e **comida no baú do quarto** (pão, bacalhau, batata, alga, maçã e carne). A primeira versão (`base_flutuante`) tinha uma lancha fixa, que o usuário pediu para tirar. Geradores: `gerar_base.py` e `estrutura.py` (reaproveitável em outras construções). **37 × 41 × 46 blocos**, 3.689 blocos.
- **Pedido do usuário: chão transparente.** Piso de vidro no deque e dentro da cabine; madeira só na armação e em cima dos dois flutuadores.
- Tem: doca em U com **vaga livre para o barco** (x 21 a 26, z 1 a 12, entrada pelo norte), poço de mergulho com escada e guincho, sala de mergulho (lugar da máscara e dos tanques), cabine com sala do rádio e dormitório, posto de observação, antena, torre do holofote e correntes que descem para o escuro.
- Posição: a **última camada de água é a y = 14** da estrutura, a contar de 0. Frente (cais) = norte.
- O **rádio** está marcado por uma vitrola (`jukebox`) na mesa; o jogo troca pelo bloco do rádio do mod (feito em 2026-12-22). As colunas amarelas da sala de mergulho marcam o lugar dos tanques.
- Conferido fora do jogo: dá para ir andando da doca a todas as áreas e voltar do mar pela escada. **Falta testar no jogo.**

## Troféus e armas (modelados em 2026-12-21, falta o usuário aprovar)
- `tubarao_trofeu` (1307 cubos) e `lula_trofeu` (1258), por `gerar_trofeus.py`: criaturas penduradas pela cauda com corda, sem animação. **Escala 0,5 no jogo.** Ponto zero no nível do deque, no centro do poço: bloco (18, 17, 20) da base.
- `arma_arpao` (72 peças) e `lanca_mergulho` (41), por `gerar_armas.py` e `item.py`: itens de mão no formato **Java Block/Item**. Cada um tem `.json` + `.png` para o MCreator e `.bbmodel` para editar. A posição na mão ainda precisa de ajuste no jogo.
- `arpao` (6 cubos): o projétil disparado, formato Modded Entity.

## Barco, equipamento e itens (modelados em 2026-12-21, falta o usuário aprovar)
| Arquivo | O que é | Formato |
|---|---|---|
| `barco` | 756 cubos; animações `parado` 5 s, `navegar` 2 s, `ligar_falhando` 2,4 s; linha d'água em y = 9 | Modded Entity |
| `mascara_mergulho`, `tanques_oxigenio` | vestidos pelo jogador (ossos `Head` e `Body`); ícones em `icone_*.png` | Modded Entity |
| `radio_base` | bloco do rádio, frente = norte; troca a vitrola da base | Java Block/Item |
| `radar`, `hidrofone`, `lanterna_mergulho` | aparelhos de mão | Java Block/Item |
| `prova_*` (7) | placa 017, dente do tubarão, tentáculo da lula, isca do pescador, pele da enguia, casca do caranguejo, tentáculo da água-viva; pouco detalhe, a pedido do usuário | Java Block/Item |
| `peca_tanque`, `peca_mascara`, `peca_lanterna`, `diario`, `fita_gravacao`, `caixa_preta` | coisas para achar | Java Block/Item |

- **Telas do radar** na pasta `modelo/radar`: `radar_tela_<criatura>.png` + `.mcmeta` (40 quadros, 4 s) e um `radar_<criatura>.json` para cada uma, mais `vazio`. As silhuetas são tiradas dos próprios modelos, vistas de cima, todas ajustadas ao tamanho da tela (não mostram a diferença de tamanho entre os bichos).
- Limite: a textura animada do Minecraft roda sem parar, então a varredura pode já estar no meio quando o jogador abre o radar. Se incomodar, fazer a tela por interface no MCreator.
- Geradores: `gerar_barco.py`, `gerar_equipamento.py`, `gerar_itens.py`, `gerar_radar.py`. **Nada testado no MCreator nem no jogo.**

## Sons e pulo do Leviatã (F, 2026-12-21): feitos e testados no jogo
- Pedido do usuário: **sons colossais, como se coisas enormes estivessem à espreita**, no pulo e debaixo da água, e sons nos outros bichos também.
- **29 áudios em `modelo/sons`**, todos sintetizados por `gerar_sons.py` (nada baixado, sem direitos de terceiros) e convertidos por `converter_sons.py` no Blender. Amostras em mp3 na mesma pasta.
- **Debaixo da água** (`SonsDoMar.java`): zumbido do abismo que cresce com a profundidade e, a cada 1 a 2 minutos em cima e 35 a 80 s no fundo, um de 5 sons "à espreita", quase sempre pelas costas.
- **Leviatã:** chama de tempos em tempos (3 variações) e, no pulo, emerge, ruge, cai e bate a cauda.
- **Pulo no jogo** (`SaltoDoLeviata.java`, `EfeitosDoSalto.java`, `Espuma.java`): `/talassofobia salto` faz ele pular a 95 blocos, com espuma gigante; some sozinho no fim. Já está no sorteio de eventos (seção abaixo).
- Tubarão, lula, pescador, enguia e caranguejo: som de vivo, ferido e morte. Água-viva: só um pulso. Alcance de 48 blocos (o normal do jogo é 16).
- **Faltam sons:** arraia, cardume, lula gigante e mergulhador (ainda não estão no jogo).
- Cuidado no MCreator: `removeSoundElement` apaga os arquivos .ogg.

## Capitão no rádio (F, 2026-12-21): feito e testado
- **O nome do capitão é Munrow (F, 2026-12-22).** Já aparece no chat do rádio: "[Rádio] Capitão Munrow:".
- Pedido do usuário: ao **achar** um dos eventos e **mandar para o capitão**, ele responde no chat com uma **dica do próximo** que se deve procurar. **O que já foi achado não se repete mais**; o que não foi achado pode repetir.
- `Capitao.java`: achar = olhar o bicho por 2 segundos (vale pelo vidro, não pela parede). (Mudou: a resposta agora vem pelo radinho do barco, ao guardar as provas.) Antes, clicar no **rádio da base** enviava tudo e o capitão respondia. Sem nada novo, ele repete a dica atual.
- O bicho da dica tem **3 vezes mais chance** no sorteio (C).
- **(F) O salto do Leviatã não faz parte da história:** é só um susto visual, não vai para o capitão. O mesmo vale para o rosto gigante. Os dois continuam no sorteio, mesmo depois de tudo achado.
- Achou os 7 (Leviatã passando, lula gigante, tubarão, lula, enguia, água-viva, pescador): os bichos param de aparecer e o capitão avisa que o barco está vindo. Falta fazer a cena do barco com os troféus.
- **Provisório:** olhar já conta como achado. Trocar pelas provas já modeladas (dente, tentáculo, isca, radar) quando entrarem no jogo.
- Textos em `assets/lang` (português e inglês). Testar: `/talassofobia achar tubarao` e `/talassofobia enviar`.

## Rosto gigante (F, 2026-12-21): feito e testado
![[rosto_v3_no_jogo.png]]
- (Substituída pela v5, no topo desta nota.) Versão aprovada em 2026-12-21: `rosto_v3.bbmodel` (1399 cubos, `gerar_rosto_v3.py`). Pedido: mais assustador, rosto maior, cabelo melhor. Cabelo comprido em 13 mechas que **flutuam na água**, veias saindo dos olhos, olhos injetados, segunda fileira de dentes, tendões na mandíbula, pescoço comprido. No jogo tem **58 blocos** de altura (eram 43). Testado em 4 situações (base, mar aberto, horizonte e mergulho), 60 FPS.
- As versões 1 e 2 (abaixo) ficam só guardadas.
- Versão 2: `rosto_v2.bbmodel` (1173 cubos, `gerar_rosto_v2.py`), feita para assustar **de longe**: órbitas pretas com olhos pequenos e brancos, boca rasgada com dentes tortos, preto escorrendo dos olhos, cabelo molhado. **A boca abre devagar enquanto a pessoa encara.** A primeira versão (`rosto.bbmodel`) ficou guardada.
- Pedido do usuário: um **rosto humanoide enorme que olha para o jogador**. Aparece embaixo da base olhando para cima e **some quando a pessoa cai na água**. Aparece em outras ocasiões, **sempre olhando, nunca encostando nem fazendo nada**.
- Só a frente existe. No jogo: cerca de **43 blocos de altura**. Cada osso pode ter no máximo uns 300 cubos, senão o Java não compila.
- **Quatro aparições (C):** embaixo da base (escolhe o ponto que o vidro mostra melhor); no **horizonte**, com os olhos acima da água; **à frente** no escuro; e **atrás** de quem mergulha.
- A cabeça vira devagar e os olhos seguem na hora; ele pisca. Some se a pessoa chega perto, depois de ser encarado um pouco, ou quando começa outro evento. Embaixo da base, fica até 1 minuto e meio.
- Som próprio, baixo: `rosto_presenca` (coro grave com respiração, legenda "Algo olha para você").
- Arquivos: `Rosto.java`, `RostoDesenho.java`, `ModelRosto.java`. Testar: `/talassofobia rosto base`, `horizonte`, `frente` ou `costas`.

## Câmera de mergulho e fotos (F, 2026-12-21): feito e testado
![[camera_mergulho_previa.png]]
![[camera_fotos_teste.png]]
- Pedido do usuário: uma **câmera para fotografar os monstros**, que **entrega a foto em papel** e **reconhece qual é o monstro, sem errar**. Isso substitui a decisão antiga de não usar foto.
- **Usar:** segurar o botão direito para mirar, esquerdo para fotografar. A câmera vem no baú de comida da base.
- **Foto em papel:** item com a imagem de verdade, o nome do bicho e o dia. Clicar abre em tela cheia; dá para pendurar em moldura.
- **Reconhecimento:** não adivinha pela imagem. Passa o corpo real de cada bicho para uma grade de 120 x 120 pontos da foto; quem está na frente cobre quem está atrás; tira o que a água escura ou uma parede esconde. Vale o bicho que ocupa mais pontos. Se não der para ver, a foto sai "Sem identificação" e diz o motivo (longe, tapado, cortado, escuro ou nenhum monstro).
- **Agora o bicho só é registrado com foto** (antes era olhar por 2 segundos). A foto certa também entrega, por enquanto, a prova do armário do barco.
- O rosto gigante sai como "???" e não conta para o capitão (escolha minha).
- Arquivos: `gerar_camera.py`, `camera_mergulho.bbmodel`, `Fotografia.java`, `CameraCliente.java`. As imagens ficam na pasta do mundo, em `talassofobia_fotos`.
- **Não testado:** duas pessoas jogando juntas e com shader ligado.

## Armário de provas no barco (F, 2026-12-21): feito e testado
![[barco_provas_no_jogo.png]]
- Pedido do usuário: um **compartimento no barco para guardar as provas**, que **mostre o que a pessoa precisa colocar lá**.
- Armário com **8 nichos** e o letreiro "PROVAS 3/8". O nicho vazio mostra a **sombra do objeto que falta**, com o nome na plaquinha. Olhar um nicho mostra embaixo da tela o que falta e como conseguir. Clicar guarda todas as provas do inventário, cada uma no seu lugar.
- **Nichos:** som do Leviatã (fita), radar da lula gigante (C), dente do tubarão, tentáculo da lula, pele da enguia, fio da água-viva, isca do pescador e placa 017. A casca do caranguejo ficou de fora, porque ele ainda não aparece nos eventos.
- O barco já vem **estacionado na vaga** da base (`base_flutuante_v4.nbt`, com blocos invisíveis no piso para andar dentro dele). O que foi guardado fica salvo no mundo.
- **Provisório:** a prova vai para o inventário quando o bicho é fotografado.
- **Falta:** a placa 017 ainda não tem onde ser achada no jogo (será na cripta da catedral); chegar pilotando e ir embora de barco quando tiver tudo.
- Arquivos: `gerar_barco_v2.py`, `Barco.java`, `BarcoDesenho.java`, `ModelBarco.java`, `Provas.java`. Testar: pegar as provas na aba de ferramentas do criativo.

## Eventos ligados no jogo (F, 2026-12-21): feitos e testados
- `Eventos.java`: um evento a cada **5 a 10 minutos**, com menos chance de repetir; a conta fica salva no mundo. Testar: `/talassofobia evento` ou `/talassofobia evento tubarao`.
- **No sorteio:** salto do Leviatã, rosto gigante, Leviatã passando, lula gigante, tubarão, lula, enguia, água-viva e peixe-pescador (F, 2026-12-22: ele aparece em qualquer fundura; antes precisava descer 90 blocos). Eles passam por baixo do jogador.
- **(F) Quando começa um evento, o bicho do anterior some:** ele mergulha e desaparece em uns 5 segundos. **Menos o Leviatã e a lula gigante**, que não atacam: só passam e vão embora.
- **(F) Aviso do salto:** o Leviatã sempre aparece **atrás** do jogador. Som forte vindo de lá e água fervendo → o personagem diz **"Tem algo atrás de mim..."** → a câmera vira sozinha → ele pula. Se a pessoa olhar para o outro lado, ele avisa de novo e pula após uns 16 s.
- **(F) Dublagem do usuário:** `sons/fala_atras_de_mim.ogg` já é a voz dele.
- **(F) As outras gravações são do rádio.** Ordem dada pelo usuário: 1 saudação, 2 posto de comando, 3 sumiram, 4 causa, 5 busca carlos, 6 provas, 7 radar, 8 radar 2, 9 itens, 10 cuidado, 11 perda.
- **Transmissão de abertura** (`Transmissao.java`, 2026-12-21): na primeira vez que o jogador clica no rádio da base (C), as 11 falas tocam em ordem, saindo do rádio, com efeito de rádio (`tratar_voz.py` com `RADIO=1`; arquivos em `sons/radio`). No fim, o capitão dá a primeira dica. Ouvir de novo: `/talassofobia transmissao`.
- **Legendas das gravações (F, 2026-12-22):** o usuário mandou o texto; 20 partes, no tempo das pausas. Feitas por `modelo/legendas_radio.py` (rodar depois de `vozes_usuario.py`). A fala final aparece no chat. Falta saber onde entra a gravação **"base. missão"**.
- **(F) Todos os bichos bem grandes, mas menores que o Leviatã (64 blocos).** Comprimento aproximado: tubarão 33, lula 30, lula gigante 45, enguia 35, peixe-pescador 24, caranguejo 24 de largura e 13 de altura, água-viva 28 de altura. A arraia ainda não está no jogo: usar escala 2.
- **Desempenho resolvido:** `OssosMemorizadosMixin` faz o jogo guardar onde cada osso está. Lula de perto: de 21 para 58 quadros por segundo.
- **Falta:** o ataque dos bichos (tubarão, lula, enguia, pescador, caranguejo).

## Leviatã v6: maior, mais gordo e mais largo (F, 2026-12-21) — usar esta
- `leviatan_v6_animado.bbmodel` (867 cubos), com `nado` (8 s) e `salto` (14 s) refeitos. O usuário achou a v5 "muito fininha".
- **Escala no jogo: 1,8** → cerca de 64 blocos de comprimento e 8 de largura no corpo (a v5 tinha 43 por 3). Testado no jogo: 54 a 58 quadros por segundo.
- Geradores: `gerar_leviatan_v6.py` (cerca de 5 min) e `animar_leviatan_v6.py`. Com a escala 1,8, o arco do salto passa de 30 blocos de altura e precisa de uns 15 de fundo.

## Mundo de mar fundo (F, 2026-12-21): feito e testado no projeto de teste
- **Tipo de mundo "Talassofobia"**: só oceano. Superfície na altura 320, fundo em média na -12: **cerca de 330 blocos de profundidade**.
- **Nenhuma estrutura do Minecraft nasce** (pedido do usuário, que viu a de cobre no teste): conferido, só as 4 rochas do mod são possíveis. Também não nascem peixes nem lulas do jogo, e não há Nether nem End nesse mundo.
- Fundo de **pedra com elevações pequenas**, mais as montanhas e pedras.
- Água escurece com a profundidade (`MarEscuro.java`). No fundo é preto total: só se vê com luz.
- A base vai na altura y = 305 (`/place template talassofobia_teste:base_flutuante 0 305 0`). Falta ela nascer sozinha e o jogador começar nela.
- Cópias dos arquivos em `modelo/mcreator/mundo` e `modelo/mcreator/mecanica`.

## Morte dos bichos (F, 2026-12-21): feita e testada
- Animação `morte` (6 s) em `tubarao_v3_morte`, `lula_v2_morte`, `pescador_morte`, `enguia_morte` e `caranguejo_morte` (`animar_morte.py`): se debate, amolece, vira e afunda; a isca do pescador apaga; o caranguejo desaba. Depois de 8 s some em bolhas.
- `MorteLonga.java` troca a morte padrão do Minecraft. Vale para toda entidade com os dados `viva` e `morrendo` no MCreator.
- Não morrem: Leviatã, lula gigante, água-viva, arraia, cardume e mergulhador. Falta impedir o dano neles no jogo.
- **Desempenho:** a lula de perto caía para 28 quadros por segundo; resolvido (ver Eventos ligados no jogo).

## Leviatã v5: mais comprido, com o salto (substituída pela v6)
- `leviatan_v5_animado.bbmodel`: corpo 80% mais comprido (540 em vez de 300 unidades; cerca de 42 blocos do focinho à ponta da cauda, na escala 1), 908 cubos (a v4 tem 873). As versões antigas foram mantidas.
- Animações: `nado` (7 s, em loop) e `salto` (14 s, uma vez): sai da água de boca aberta, faz um arco de cerca de 20 blocos de altura e o corpo inteiro passa pelo mesmo ponto até a cauda sumir.
- No `salto`, a origem do modelo é a **superfície da água**: no jogo, colocar a entidade nessa altura. Precisa de uns 10 blocos de fundo.
- `gerar_leviatan_v5.py` faz o corpo (cerca de 2 min) e `animar_leviatan_v5.py` faz as animações (segundos).
- A lula gigante foi medida pela v4: rever a escala dela para continuar com metade do Leviatã.

## Primeiro teste no MCreator e no jogo (2026-12-21): funcionou
- Projeto **só de teste**, separado do projeto do usuário: `C:\Users\PC\MCreatorWorkspaces\talassofobia_teste`. O projeto `claude_ajudaaaa` não foi alterado.
- **Água-viva:** entrou como Living Entity, animada, nada na água. **Base:** monta inteira com `/place template talassofobia_teste:base_flutuante`. **Rochas:** nascem sozinhas no fundo do mar.
- **A resolver:** perto da água-viva o jogo caiu de 60 para cerca de 30 a 40 quadros por segundo (556 cubos). Os bichos maiores vão pesar mais: aliviar antes de levar todos. Ela também nada devagar demais (1 bloco em 10 s) e a água é azul forte demais: falta a cor escura do mar.
- **Como gerar:** `modelo/exportar_java.py` converte o `.bbmodel` em Java (dividido em métodos pequenos, por causa do limite de 64 KB); `modelo/mcreator/gerar_mod.ps1` usa o próprio MCreator, sem janela, para criar os elementos; `gradle_teste.ps1` compila (`build`) e abre o jogo (`runClient`). Com a variável `TALASSO_TESTE=1`, `TesteVisual.java` cria o mundo, tira fotos e fecha.
- Pastas que o MCreator reconhece: modelos em `models/mojmap-1.21.x`, animações em `models/animations`, estruturas em `src/main/resources/data/<mod>/structure`.

## Fundo do mar (modelado em 2026-12-21)
- `gerar_rochas.py`: `rocha_montanha` (47 × 42 × 47 blocos), `rocha_agulhas`, `rocha_arco`, `rocha_pedras`, em `.nbt` e `.bbmodel`.
- Distância média entre elas, em chunks: montanha 14, agulhas 18, arco 24, pedras soltas 6. É só mudar esses números para ter mais ou menos rochas.

## Técnica de modelagem (usar nas próximas criaturas)
- **`casca()` em `formas.py`** é a melhor: painéis finos girados em 3D e recortados por transparência, formando pele lisa. `asa()` faz nadadeiras. Evitar anéis de caixas em partes que afinam rápido (ficam em degraus).
- **`previa_blender.py`** renderiza qualquer `.bbmodel` em segundos, em qualquer ângulo e instante da animação. Conferir sempre antes de mostrar.
- O Blockbench **não recarrega** arquivo já aberto: salvar com nome novo a cada versão.
- Blockbench 5 inverte X/Y das rotações (e X das posições) de animação ao abrir formato < 5.0: compensar com `INV = -1`.

## Próximos passos (em aberto)
- Decisão do usuário: **fazer todas as criaturas primeiro e só depois levar tudo para o MCreator**.
- [x] Criaturas da lista [[Ideias - criaturas, ruínas e provas]] modeladas; ruína feita.
- [x] Base flutuante modelada.
- [x] Barco separado.
- [x] Rádio, máscara, tanques, radar, provas e itens. **Modelagem completa; próximo passo é o MCreator, com o ok do usuário.**
- [x] (feito, cerca de 330 blocos) Mar **o mais profundo possível** (pedido na ligação): do raso quase não se vê o monstro; ele é visto de longe, no escuro. Definir a altura da dimensão própria e a escuridão da água.
- [x] Teste com a água-viva, a base e as rochas no MCreator e no jogo.
- [ ] Aliviar o peso dos modelos no jogo e levar os outros bichos; definir a escala de cada um.
- [ ] Mundo de oceano com ilhas; detalhar a primeira ilha.

## GitHub (2026-12-22)

- Repositório **público** (escolha do usuário): https://github.com/bzitos962-eng/Talassofobia
- Enviado e conferido: 914 arquivos (mod, projeto, modelos, vozes, imagens, publicação, notas e README).
- Cópia local ligada ao GitHub: `C:\Users\PC\Talassofobia-github`. Para atualizar: copiar para lá o que mudou, `git add -A`, `git commit` e `git push`.
- O Git está instalado e com a conta autorizada. A primeira entrada só funcionou pelo Terminal do app (o shell do Claude não abre a janela de login).

## Enxergar na água com o BSL (2026-12-22)

- O BSL usa névoa própria na água: a 150 blocos sobra só 1% da imagem, e a máscara do mod não muda isso. Com a opção **Water Fog Density = 0.25** (Shader Pack Settings, Water) sobram uns 30%.
- Já posto no jogo de teste (`run/shaderpacks/BSLOriginal_v8.3.zip.txt`). O mar tem uns 310 blocos de fundura: de cima, o fundo quase não aparece mesmo assim.
- Distant Horizons 3.4.1 posto no jogo de teste a pedido do usuário.
- Usuário quer ver o fundo ao mergulhar (F): cópia local `run/shaderpacks/BSL agua limpa.zip`, com `waterFogRange` 4 vezes maior em `waterColor.glsl`. Só para uso no PC do usuário; o BSL não é nosso, não distribuir.
- **Máscara clareia a água (F, 2026-12-22):** com ela na cabeça e dentro da água, `MarEscuro.clarear` liga uma visão noturna só na tela da pessoa, sem ícone, e `alcance` leva a vista até uns 390 blocos. Sem a máscara o mar continua escuro. Motivo do escuro: a luz do sol não chega ao fundo.
- Versão em uso da cópia: `BSL agua limpa 2.zip` (também tira os 35% de azul fixos do BSL em `composite.glsl` e escurece a névoa com `WATER_F` 0.80). O usuário quer enxergar **bastante, não tudo**.
- **Decisão do usuário (2026-12-22):** voltar ao **BSL normal** (com Water Fog Density 0.25) e deixar a visão noturna só na máscara, sem símbolo na tela nem no inventário. As cópias `BSL agua limpa` ficam sem uso.
- **Distant Horizons mais fundo (F):** `enableCaveCulling = false` em `run/config/DistantHorizons.toml`. Ligado, ele trata o fundo do mar (altura ~10, sem luz) como caverna e não desenha.
- **Luz da isca do peixe-pescador (F, 2026-12-22):** `LuzDaIsca.java`: a bola brilha forte em azul e solta **320 raios como os do farol, para todos os lados, parados** (F: sem girar), de 110 a 280 blocos. Prévia: `modelo/raios_isca.py`. Desenhada em `AFTER_LEVEL`, depois do shader: antes disso o BSL pinta a neblina da água por cima. **Cuidado com o Iris:** ele troca o `MultiBufferSource` das entidades por um `BufferSourceWrapper`, então `instanceof BufferSource` dá falso; por isso as 4 primeiras versões não desenhavam luz nenhuma com o shader. O registro do jogo escreve "luz da isca acesa" quando ela é desenhada. Não clareia os blocos. `FORCA` ajusta. **Visto no jogo pelo usuário em 2026-12-22: deu certo.**
- **Peixe-pescador nas profundezas (F, 2026-12-22):** a dica do capitão no chat avisa que ele fica no fundo e não aparece na parte de cima. Ele agora passa encostado no fundo do mar (antes a ponta da vara saía da água). O sorteio continua valendo em qualquer fundura do jogador.
- **Comando novo:** `/talassofobia cardume` põe 16 peixes a uns 10 blocos, na frente de quem chamou (só na água), e avisa no chat. Os cardumes também aparecem sozinhos.
