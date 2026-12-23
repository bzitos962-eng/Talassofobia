"""python -B gerar_canto_continuo.py <pasta sounds> <sounds.json> : canto do Leviata sem parar (48 s, emenda nele mesmo).
Os cantos que ja existiam entram um por cima do fim do outro, com um gemido grave continuo por baixo (o proprio canto, esticado)."""
import json, os, subprocess, sys
import numpy as np, imageio_ffmpeg
FF, SR, T = imageio_ffmpeg.get_ffmpeg_exe(), 44100, 48
A, J = sys.argv[1:3]
N = SR * T
ler = lambda n: np.frombuffer(subprocess.run([FF, "-v", "error", "-i", f"{A}/{n}.ogg", "-f", "f32le", "-ac", "1", "-ar", str(SR), "-"], capture_output=True, check=True).stdout, np.float32)
rng = np.random.default_rng(4)


def volta(x, t, g=1.0):                                       # poe o som no tempo t; o que passa do fim continua no comeco
    r = np.zeros(N)
    np.add.at(r, (np.arange(len(x)) + int(t * SR)) % N, x * g)
    return r


def grave(x, k):                                              # mais lento e mais grave
    return np.interp(np.arange(0, len(x) - 1, k), np.arange(len(x)), x)


def espalha(x, seg, corte):                                   # eco enorme, em circulo: nao tem comeco nem fim
    n = int(seg * SR)
    r = np.zeros(N); r[:n] = rng.normal(0, 1, n) * np.sin(np.pi * np.arange(n) / n) ** 2
    F = np.fft.rfft(x) * np.fft.rfft(r) / (1 + (np.fft.rfftfreq(N, 1 / SR) / corte) ** 4)
    y = np.fft.irfft(F, N)
    return y / np.sqrt((y ** 2).mean())


c1, c2, c3, c4 = ler("leviatan_canto"), ler("leviatan_chamado_2"), ler("leviatan_chamado_1"), ler("leviatan_chamado_3")
vozes = volta(c1, 0) + volta(c2, 10, .8) + volta(c3, 19, .85) + volta(grave(c1, .84), 27.5, .85) + volta(c4, 40, .8)
cama = espalha(volta(grave(c1, .5), 0) + volta(grave(c2, .5), 24), 9, 420)
env = np.sqrt(np.convolve(np.r_[cama, cama[:SR]] ** 2, np.ones(SR) / SR, "valid")[:N])     # volume parelho
cama = cama / np.maximum(env, .3)
x = vozes * .75 + cama * .17 + espalha(vozes, 5, 900) * .07
x = np.tanh(x / np.abs(x).max() * 1.7) * .9
ate = f"{A}/leviatan_nadando.ogg"
subprocess.run([FF, "-y", "-v", "error", "-f", "f32le", "-ac", "1", "-ar", str(SR), "-i", "-", "-c:a", "libvorbis", "-q:a", "4", ate], input=x.astype(np.float32).tobytes(), check=True)
s = json.load(open(J, encoding="utf-8"))
s["leviatan_nadando"] = {"subtitle": "som.talassofobia.leviatan_canto", "sounds": [{"name": "talassofobia_mundo:leviatan_nadando", "stream": True}]}
open(J, "w", encoding="utf-8", newline="\n").write(json.dumps(s, ensure_ascii=False, indent=1))
v = [int(1000 * np.sqrt((x[i:i + SR // 2] ** 2).mean())) for i in range(0, N, SR // 2)]
print("volume a cada meio segundo: menor", min(v), "maior", max(v), v)
print("salto na emenda", round(abs(float(x[0] - x[-1])), 4), "salto comum", round(float(np.abs(np.diff(x)).max()), 4), os.path.getsize(ate) // 1024, "KB")