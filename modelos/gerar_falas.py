"""Falas do capitao Munrow no Voice Studio, frase por frase, juntadas com pausas de verdade.
uso: python gerar_falas.py pasta_trabalho [so_juntar]      (Voice Studio aberto; voz_1.wav em pasta_trabalho/opcoes)
Cada frase fica em partes/, cada fala pronta em bruto/, e falas_partes.json guarda onde comeca cada pedaco (para as legendas).
Para refazer uma frase: apagar o .wav dela em partes/ e rodar de novo. Depois: tratar_voz.py com RADIO=1 e vozes_capitao.py."""
import base64, hashlib, json, os, sys, time, urllib.request, wave
import numpy as np
R, REC, FIM = 24000, "Opa, chegou seu registro aqui.", "Então era verdade mesmo..."
F = {                                                         # jeito de falar solto, a pedido (2026-12-22)
    "radio_01": ["Opa, tá me ouvindo?", "Aqui é o capitão Munrow.", "Que bom que você topou essa missão."],
    "radio_02": ["Essa base aí, é de onde a gente vigia o Pacífico."],
    "radio_03": ["Só que o pessoal que ficou aí antes de você, sumiu.", "E ninguém sabe como."],
    "radio_04": ["É isso que você vai descobrir pra mim."],
    "radio_05": ["Ah, e tem mais uma coisa:", "um amigo meu também sumiu aí, o Carlos.", "Ele desceu com o traje zero dezessete, e não voltou mais.", "Pode ser que ele tenha achado um bolsão de ar, sei lá.", "Eu ainda acho que ele tá vivo."],
    "radio_06": ["Tudo que você achar de prova, guarda no barco, e traz pra cá o quanto antes."],
    "radio_07": ["Tem um radar no seu baú.", "Usa ele, pra achar os bichos lá embaixo."],
    "radio_08": ["Quando ele pegar alguma coisa, sai um papel, com o desenho do que apareceu."],
    "radio_09": ["O resto das suas coisas, tá no baú do lado da cama."],
    "radio_10": ["E olha, acontece coisa estranha nesse lugar.", "Então se cuida, tá?"],
    "radio_11": ["Eu não quero perder mais ninguém."],
    "farol": ["Ah, outra coisa:", "o último sinal do Carlos veio do farol, ali no sul da base."],
    "farol2": ["Tem uma cidade inteira, afundada embaixo dele.", "Segue as luzes do farol até o fundo, e procura na catedral."],
    "recebi_leviata": [REC, "É o Leviatã, meu Deus.", FIM],
    "recebi_lula_gigante": [REC, "Olha o tamanho dessa lula gigante.", FIM],
    "recebi_tubarao": [REC, "O tubarão pálido, que bicho feio.", FIM],
    "recebi_lula": [REC, "A lula colossal, olha só.", FIM],
    "recebi_enguia": [REC, "Essa é a enguia das ruínas.", FIM],
    "recebi_agua_viva": [REC, "A água-viva gigante, nossa.", FIM],
    "recebi_pescador": [REC, "O peixe-pescador, que coisa horrível.", FIM],
    "nada": ["Nada novo ainda?", "Então continua procurando."],
    "fim": ["É isso, você achou todos.", "Já deu.", "Guarda tudo no barco, e volta pra casa."],
}
PAUSA = {",": .38, ":": .5, ".": .75, "?": .75}
T = "Olá. Aqui quem fala é o capitão Munrow. Você tem que descobrir o que está acontecendo de verdade nesse lugar. Tome cuidado."
U, H = "http://127.0.0.1:3900/mcp/", {"Accept": "application/json, text/event-stream", "Content-Type": "application/json", "X-OmniVoice-Client-Id": "claude"}
os.chdir(sys.argv[1]); os.makedirs("partes", exist_ok=True); os.makedirs("bruto", exist_ok=True)


def manda(q, t=60):
    r = urllib.request.urlopen(urllib.request.Request(U, json.dumps(q).encode(), H), timeout=t)
    if r.headers.get("mcp-session-id"):
        H["mcp-session-id"] = r.headers["mcp-session-id"]
    return r.read().decode("utf8")


def abre():
    H.pop("mcp-session-id", None)
    manda({"jsonrpc": "2.0", "id": 1, "method": "initialize", "params": {"protocolVersion": "2025-03-26", "capabilities": {}, "clientInfo": {"name": "claude", "version": "1"}}})
    manda({"jsonrpc": "2.0", "method": "notifications/initialized"})


def usa(nome, **a):
    x = manda({"jsonrpc": "2.0", "id": 2, "method": "tools/call", "params": {"name": nome, "arguments": a}}, 600)
    t = json.loads([q for q in x.splitlines() if q.startswith("data: ")][-1][6:])["result"]["content"][0]["text"]
    return json.loads(t) if t[:1] in "{[" else {"erro": t}


def arquivo(f):
    return "partes/" + hashlib.md5(f.encode()).hexdigest()[:8] + ".wav"


def ler(p):
    w = wave.open(p); assert w.getframerate() == R and w.getnchannels() == 1
    y = np.frombuffer(w.readframes(w.getnframes()), "<i2").astype(float) / 32768
    j = R // 100
    e = 20 * np.log10(np.sqrt((y[:len(y) // j * j].reshape(-1, j) ** 2).mean(1)) + 1e-6)
    v = np.where(np.convolve(e > e.max() - 34, np.ones(4), "same") >= 3)[0]
    y = y[max(0, v[0] * j - R // 25):v[-1] * j + R // 12].copy()
    q = R // 100
    y[:q] *= np.linspace(0, 1, q); y[-q * 4:] *= np.linspace(1, 0, q * 4)
    return y * .1 / np.sqrt((y ** 2).mean())


frases = list(dict.fromkeys(f for a in F.values() for f in a))
if len(sys.argv) < 3:
    abre()
    if not os.path.exists("perfil_voz1.txt"):
        r = usa("clone_voice", name="Capitão Munrow BR", ref_audio_base64=base64.b64encode(open("opcoes/voz_1.wav", "rb").read()).decode(), ref_text=T, language="pt-BR")
        print(r, flush=True)
        open("perfil_voz1.txt", "w").write(r.get("id") or r["profile_id"])
    pid = open("perfil_voz1.txt").read()
    for i, f in enumerate(frases):
        for vez in range(3):
            if os.path.exists(arquivo(f)):
                break
            try:
                t0 = time.time()
                r = usa("generate_speech", text=f, language="pt-BR", profile_id=pid, steps=16, speed=.95)
                open(arquivo(f), "wb").write(base64.b64decode(r["wav_base64"]))
                print(f"OK {i + 1}/{len(frases)} {r['audio_duration_s']}s em {time.time() - t0:.0f}s | {f}", flush=True)
            except Exception as e:
                print("falhou", f, repr(e)[:200], flush=True); time.sleep(3); abre()
partes = {}
for n, a in F.items():
    if not all(os.path.exists(arquivo(f)) for f in a):
        continue
    tudo, onde, k = [], [], 0
    for i, f in enumerate(a):
        y = ler(arquivo(f)); onde.append(round(k / R, 3)); tudo.append(y); k += len(y)
        if i < len(a) - 1:
            z = int(R * PAUSA[f[-1]]); tudo.append(np.zeros(z)); k += z
    y = np.concatenate(tudo); y *= min(1, .95 / abs(y).max())
    w = wave.open(f"bruto/{n}.wav", "wb"); w.setnchannels(1); w.setsampwidth(2); w.setframerate(R); w.writeframes((y * 32767).astype("<i2").tobytes()); w.close()
    partes[n] = onde
json.dump(partes, open("falas_partes.json", "w"))
print("ACABOU", len(partes), "de", len(F), flush=True)