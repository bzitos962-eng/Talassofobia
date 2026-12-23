---
importancia: pouco-importante
tags: [pouco-importante, talassofobia, video]
data: 2026-12-22
---
# Vídeo em loop — ruínas submersas (Minecraft-Style Abyssal Ocean Ruins)

Pedido do usuário em 2026-12-22: "faça um video em loop dessa imagem". Parte de [[Mod Minecraft Talassofobia - visão geral]].

## Resultado
- Vídeo: gerado em `C:\Users\PC\Downloads\Minecraft-Style Abyssal Ocean Ruins - loop.mp4`, mas a pedido do usuário em 2026-12-22 foi **movido para backup** em `C:\Users\PC\AppData\Local\Temp\opencode\video-loop-ruinas-submersas.mp4` (a pasta Downloads ficou só com as imagens).
- 10 s, 1920x1080, 30 fps, H.264, sem áudio, 4,6 MB — loop perfeito (todas as animações são funções periódicas do tempo; último→primeiro frame difere o mesmo que dois frames vizinhos).

## Como foi feito
- A geração por IA (`generate_video`) não estava disponível (sem API key; o modelo padrão ainda exige trilha sonora). Então fiz um **cinemagraph procedural** a partir da própria imagem, em Python (numpy + OpenCV + PIL + ffmpeg via `imageio-ffmpeg`).
- Script: `C:\Users\PC\AppData\Local\Temp\opencode\make_loop_video.py` (modo `preview` mostra 4 frames; modo `render` gera o mp4). Se o temp for limpo, recriar a partir das descrições abaixo.
- Efeitos (todos periódicos em `ph = 2π·frame/N`):
  - câmera com respiração: zoom ±1% + pan ±6 px;
  - raios de luz divinos animados (LUT angular senoidal) + cintilação da superfície + cáusticas suaves;
  - bolhas subindo em 9 colunas (fade nas pontas) + ~64 partículas/bokeh flutuando (mais visíveis na água iluminada);
  - algas balançando: deslocamento local por regiões (super-gaussianas) + reforço por máscara de cor verde;
  - cardumes e tubarão gigante deslizando de leve (±7–8 px).
- Overscan de 6% na base para a câmera poder mexer sem borda.

## Observação
- A imagem original tem 1672x941; o vídeo foi feito em 1920x1080 com leve zoom (corte central).
