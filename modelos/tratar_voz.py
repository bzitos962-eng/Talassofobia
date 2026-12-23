"""blender -b --factory-startup --python tratar_voz.py -- pasta_audio pasta_ogg      (RADIO=1: efeito de radio)
Gravacao de voz (.m4a ou .wav) -> .ogg mono pronto para o Minecraft: tira ronco e chiado, corta o silencio das pontas e iguala o volume."""
import glob, json, os, sys, wave
import aud
import numpy as np
ent, sai = sys.argv[sys.argv.index("--") + 1:]
os.makedirs(sai, exist_ok=True)
R, N, P = 44100, 2048, 512


def limpar(y):
    y = np.concatenate([np.zeros(N), y, np.zeros(N)])
    jan = np.hanning(N + 1)[:-1]
    F = np.array([np.fft.rfft(y[i:i + N] * jan) for i in range(0, len(y) - N, P)])
    A = np.abs(F)
    en = A.sum(1)
    vivos = en > en.max() * 1e-5
    lim = np.quantile(en[vivos], .12)
    ruido = np.median(A[vivos & (en <= lim)], axis=0)                 # o som da sala, medido nas pausas
    G = np.clip(1 - 1.6 * ruido / (A + 1e-9), .12, 1)
    G = np.apply_along_axis(lambda v: np.convolve(v, np.ones(3) / 3, "same"), 0, G)
    f = np.fft.rfftfreq(N, 1 / R)
    G = G * np.clip((f - 50) / 40, 0, 1)                             # ronco grave
    s, p = np.zeros(len(y)), np.zeros(len(y))
    for k, i in enumerate(range(0, len(y) - N, P)):
        s[i:i + N] += np.fft.irfft(F[k] * G[k], N) * jan
        p[i:i + N] += jan ** 2
    return (s / np.maximum(p, .1))[N:-N]


duracao = {}
for arq in sorted(glob.glob(os.path.join(ent, "*.m4a")) or glob.glob(os.path.join(ent, "*.wav"))):
    n = os.path.splitext(os.path.basename(arq))[0]
    som = aud.Sound(arq)
    r = som.specs[0]
    y = som.data().mean(axis=1).astype(float)
    if r != R:
        y = np.interp(np.arange(0, len(y) / r, 1 / R), np.arange(len(y)) / r, y)
    bruto = abs(y).max()
    y = limpar(y)
    j = R // 50
    db = 20 * np.log10(np.sqrt((y[:len(y) // j * j].reshape(-1, j) ** 2).mean(1)) + 1e-9)
    voz = db > np.percentile(db, 95) - 28
    firme = np.where(np.convolve(voz, np.ones(5), "same") >= 4)[0]     # ignora cliques curtos do botao de gravar
    a, b = max(0, firme[0] * j - R // 8), min(len(y), firme[-1] * j + R // 4)
    y = y[a:b]
    fala = db[voz]
    y *= 10 ** ((-19 - 10 * np.log10(np.mean(10 ** (fala / 10)))) / 20)
    y = np.where(abs(y) > .6, np.sign(y) * (.6 + .35 * np.tanh((abs(y) - .6) / .35)), y)
    q = R // 40
    y[:q] *= np.linspace(0, 1, q)
    y[-q * 4:] *= np.linspace(1, 0, q * 4)
    if os.environ.get("RADIO"):                                       # voz do capitao: faixa estreita, saturada, com chiado e o clique do botao
        rng = np.random.default_rng(len(y))
        y = np.concatenate([np.zeros(int(R * .16)), y, np.zeros(int(R * .14))])

        def faixa(v, lo, hi):
            f = np.fft.rfftfreq(len(v), 1 / R)
            return np.fft.irfft(np.fft.rfft(v) / np.sqrt((1 + (lo / np.maximum(f, 1)) ** 8) * (1 + (f / hi) ** 8)), len(v))
        t = np.arange(len(y)) / R
        y = np.tanh(faixa(y, 380, 3000) * 4.5) * .42
        chiado = faixa(rng.normal(0, 1, len(y)), 500, 4200)
        y += chiado * .012 * (1 + .5 * np.sin(2 * np.pi * .7 * t))
        for ini, dur in ((0, .1), (len(y) / R - .13, .13)):
            y += chiado * .11 * ((t >= ini) & (t < ini + dur)) * np.exp(-np.maximum(t - ini, 0) * 14)
        y = faixa(y, 300, 3600)
        y *= .8 / abs(y).max()
    w = os.path.join(sai, n + ".tmp.wav")
    with wave.open(w, "wb") as h:
        h.setnchannels(1); h.setsampwidth(2); h.setframerate(R)
        h.writeframes((np.clip(y, -1, 1) * 32767).astype("<i2").tobytes())
    aud.Sound(w).write(os.path.join(sai, n + ".ogg"), R, 1, aud.FORMAT_S16, aud.CONTAINER_OGG, aud.CODEC_VORBIS, 112000)
    os.remove(w)
    duracao[n] = len(y) / R
    print("VOZ %-13s bruto %.1fs pico %.2f | pausa %.0f dB fala %.0f dB | corte %.2f-%.2f -> %.1fs pico %.2f" % (
        n, len(db) * j / R, bruto, np.percentile(db, 10), np.percentile(db, 90), a / R, b / R, len(y) / R, abs(y).max()))
json.dump(duracao, open(os.path.join(sai, "duracao.json"), "w"))
