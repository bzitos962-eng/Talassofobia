---
importancia: pouco-importante
tags: [pouco-importante, talassofobia, imagem]
data: 2026-12-22
---
# Imagem em HD — ruínas submersas (upscale 4x)

Pedido do usuário em 2026-12-22: "deixe só a imagem mas melhore a qualidade dela" (em vez do vídeo, a imagem estática em alta qualidade). Parte de [[Mod Minecraft Talassofobia - visão geral]]. Ver também [[Video loop - ruinas submersas]].

## Arquivos gerados (em `C:\Users\PC\Downloads\`)
- `Minecraft-Style Abyssal Ocean Ruins - 4K.png` — **3840×2160**, 5,8 MB (principal).
- `Minecraft-Style Abyssal Ocean Ruins - 4x.png` — **6688×3764** (4x da original), 16,3 MB (qualidade máxima).
- Original preservada: `Minecraft-Style Abyssal Ocean Ruins.png` (1672×941).

## Como foi feito
- Real-ESRGAN 4x via **onnxruntime** (CPU, sem GPU/torch): modelo `realesr-general-x4v3.onnx` (4,9 MB, do HF `Heliosoph/realesrgan-onnx`), processado em tiles de 256 px com sobreposição de 16 px. Tempo: ~22 s.
- Comparei 3 modelos no mesmo recorte: `general-x4v3` (escolhido — mantém textura dos blocos e as cores fiéis à original), `x4plus` (mais liso, perde textura nas áreas escuras, 6 min) e `realesr-animevideov3` (bom, mas suaviza cantos escuros). O `general` foi o melhor equilíbrio.
- Pós-processamento leve: unsharp mask (4x: sigma 1,8 / 30%; 4K: sigma 1,0 / 30% depois de reduzir com Lanczos/área) e gamma 0,95 (levanta um pouco as sombras das ruínas sem perder o clima escuro).
- Scripts em `C:\Users\PC\AppData\Local\Temp\opencode\`: `esr_upscale.py` (tiles + onnxruntime), `esr_full.py`, `esr_final.py` (unsharp + gamma + 4K/4x). Modelos ONNX em `...\Temp\opencode\esr\`.

## Observação
- O vídeo em loop da tarefa anterior foi movido para `C:\Users\PC\AppData\Local\Temp\opencode\video-loop-ruinas-submersas.mp4` para deixar só as imagens na pasta Downloads.
