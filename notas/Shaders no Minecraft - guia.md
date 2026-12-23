---
importancia: importante
tags: [importante, mod-minecraft, shaders]
status: em andamento
data: 2026-12-21
---
# Shaders no Minecraft — guia

Pergunta do usuário em 2026-12-21: "como eu crio shaders no Minecraft?". Parte de [[Mod Minecraft Talassofobia - visão geral]].

## Shader pack Talassofobia (montado em 2026-12-21, falta testar)
- O usuário baixou o template do GitHub e extraiu em `C:\Users\PC\OneDrive\Desktop\Base-330-main`.
- Pack pronto em `C:\Users\PC\MCreatorWorkspaces\talassofobia_teste\run\shaderpacks\Talassofobia\shaders\` (cópia do Base-330 + `composite.fsh` novo).
- **Efeito:** só embaixo d'água (`isEyeInWater == 1`) — escurece e fica azul-quase-preto conforme a profundidade (`cameraPosition.y` contra `WATER_SURFACE_Y = 320.0`, `MAX_DEPTH = 330.0`), névoa por distância (`depthtex0` + `far`, densidade 1,2 no raso → 7,5 no fundo), dessaturação no fundo. Sempre: vinheta e grão de filme leve. Tudo ajustável nos `#define` no topo do `composite.fsh`.
- **Iris + Sodium para NeoForge 1.21.1** baixados em `talassofobia_teste\run\mods\`: `iris-neoforge-1.8.12+mc1.21.1.jar` e `sodium-neoforge-0.6.13+mc1.21.1.jar` (par oficial: Iris 1.8.12 depende do Sodium 0.6.13; a linha 1.8.14-beta usa Sodium 0.8.13).
- Para testar: rodar o `runClient` do `talassofobia_teste`, abrir Opções de Vídeo → Shader Packs → escolher **Talassofobia**, entrar no mundo e mergulhar.
- **Atenção:** se a superfície do mar do mundo mudar de altura, trocar `WATER_SURFACE_Y`.

## Dois caminhos diferentes
1. **Shader pack** (o que o povo chama de "shader": BSL, Complementary...): arquivos `.vsh`/`.fsh` em GLSL numa pasta `shaders/`, carregados pelo **Iris** (ou OptiFine). Não precisa mexer no mod.
2. **Shader dentro do mod** (Java/NeoForge): core shaders em resource pack (`assets/<mod>/shaders/core/...`) ou pós-processamento via código (`PostChain`/`ShaderInstance`). Avançado e **não dá para fazer no MCreator**.

## Caminho 1 — shader pack (recomendado para começar)
1. **Iris para NeoForge 1.21.1**: existe (Iris 1.8.x para NeoForge 1.21.1, ex.: 1.8.12 / 1.8.14 beta). Sodium é opcional.
2. Baixar o template **Base-330** (shaderLABS, Unlicense, `#version 330`, MC 1.17+): https://github.com/shaderLABS/Base-330
3. Extrair **como pasta** (não zip) em `.minecraft/shaderpacks/minhoshader/`, com a pasta `shaders/` dentro.
4. Editar com VS Code (extensões: "GLSL Syntax" + "Language Server for Minecraft Shaderpacks"). No menu de shaders, `Ctrl+D` liga o modo debug.
5. Selecionar o pacote no jogo; a cada edição, recarregar o pacote.

### Estrutura e ordem dos passes
- **gbuffers** (`gbuffers_terrain`, `_entities`, `_water`, `_sky`...): geometria, roda para cada pedaço do mundo.
- **shadow** → **deferred** → **composite / composite1...** (pós-processamento em tela cheia) → **final**.
- `composite.vsh`: quad de tela cheia (`gl_Position = ftransform(); texcoord = ...`).
- `composite.fsh`: lê `colortex0`, escreve com `/* RENDERTARGETS: 0 */` e `layout(location = 0) out vec4 color;`.

### Exemplo mínimo (tela em preto e branco, do tutorial oficial)
```glsl
// composite.fsh
#version 330 compatibility

uniform sampler2D colortex0;
in vec2 texcoord;

/* RENDERTARGETS: 0 */
layout(location = 0) out vec4 color;

void main() {
    color = texture(colortex0, texcoord);
    float grayscale = dot(color.rgb, vec3(1.0 / 3.0));
    color.rgb = vec3(grayscale);
}
```
Névoa por profundidade (capítulo 5 do tutorial): usar `depthtex0`, `gbufferProjectionInverse`, `far` e `fogColor` num `composite1`.

### Para o clima do Talassofobia (ideia)
- `isEyeInWater == 1` + altura da câmera (`cameraPosition` / `eyeAltitude`) para **escurecer a água conforme a profundidade**.
- Névoa densa, dessaturação, vinheta, grão de filme, raios de luz, distorção/refração na água.
- Tudo isso **sem alterar o mod** — o shader pack roda por cima.

## Documentação e links
- Tutorial oficial "Your First Shaderpack": https://shaders.properties/current/guides/your-first-shaderpack/1_composite
- Código pronto do tutorial: https://github.com/IrisShaders/tutorial-code
- Template: https://github.com/shaderLABS/Base-330
- Pacotes reais para estudar: Complementary, BSL (código no GitHub).

## Pendências
- [x] Montar o shader base "Talassofobia" (água escura por profundidade) em cima do Base-330
- [x] Instalar Iris 1.8.12 + Sodium 0.6.13 no `run\mods` do projeto de teste
- [ ] Testar no jogo e o usuário aprovar o visual (ajustar escuridão/névoa se precisar)
- [ ] Se aprovar, decidir como distribuir (junto do mod ou à parte)
