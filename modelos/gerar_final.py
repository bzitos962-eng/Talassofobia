"""Textos do limite, do apagao e do final, e o som do motor do barco (wav). uso: python gerar_final.py <assets/talassofobia_mundo> <motor_barco.wav>"""
import sys, os, json, wave
import numpy as np
A, W = sys.argv[1:3]
T = {'pt_br': {"fala.talassofobia.limite": "Que correnteza... Vou voltar.", "fala.talassofobia.luzes": "As luzes se apagaram...", "final.talassofobia.1": "Tenho que levar essas provas o mais rápido possível.",
               "final.talassofobia.2": "Eles precisam saber o que vive aqui embaixo.", "final.talassofobia.3": "Ele sabe que eu estou indo embora.", "final.talassofobia.fim": "FIM", "final.talassofobia.mar": "O mar continua lá.",
               "final.talassofobia.um": "FINAL 1 DE 2", "final.talassofobia.dois": "FINAL 2 DE 2", "final.talassofobia.obrigado": "Obrigado por jogar", "final.talassofobia.ganancia1": "Você foi ganancioso.",
               "final.talassofobia.ganancia2": "Poderia ter feito o seu trabalho sem fins lucrativos.", "final.talassofobia.ganancia3": "Agora pessoas continuam sumindo.",
               "barco.talassofobia.todas": "Todas as provas estão no barco. Clique no armário de novo para ligar o motor e ir embora.", "barco.talassofobia.ir": "Clique para ligar o motor e ir embora",
               "capitao.talassofobia.fim": "Você encontrou todos. Já basta. Guarde todas as provas no barco e volte para casa."},
     'en_us': {"fala.talassofobia.limite": "Strong current... Going back.", "fala.talassofobia.luzes": "The lights went out...", "final.talassofobia.1": "I have to deliver this evidence as fast as I can.",
               "final.talassofobia.2": "They need to know what lives down here.", "final.talassofobia.3": "It knows I am leaving.", "final.talassofobia.fim": "THE END", "final.talassofobia.mar": "The sea is still there.",
               "final.talassofobia.um": "ENDING 1 OF 2", "final.talassofobia.dois": "ENDING 2 OF 2", "final.talassofobia.obrigado": "Thank you for playing", "final.talassofobia.ganancia1": "You were greedy.",
               "final.talassofobia.ganancia2": "You could have done your job without seeking profit.", "final.talassofobia.ganancia3": "Now people keep disappearing.",
               "barco.talassofobia.todas": "All the evidence is in the boat. Click the cabinet again to start the engine and leave.", "barco.talassofobia.ir": "Click to start the engine and leave",
               "capitao.talassofobia.fim": "You found them all. That is enough. Put all the evidence in the boat and come home."}}
for l, x in T.items():
    p = os.path.join(A, 'lang', l + '.json'); q = json.load(open(p, encoding='utf-8')); q.update(x); q.pop('death.attack.leviata', None); open(p, 'w', encoding='utf-8', newline='\n').write(json.dumps(q, ensure_ascii=False, indent=1))
p = os.path.join(A, 'sounds.json'); q = json.load(open(p, encoding='utf-8')); q.pop("fala_radio", None); q["motor_barco"] = {"sounds": [{"name": "talassofobia_mundo:motor_barco"}]}
open(p, 'w', encoding='utf-8', newline='\n').write(json.dumps(q, ensure_ascii=False, indent=1))
R = 44100; n = R * 4; r = np.random.default_rng(3); t = np.arange(n) / R      # 4 segundos que emendam: tudo com ciclos inteiros
bate = 26; f = (t * bate) % 1; g = 1 + .22 * np.sin(2 * np.pi * t * bate / 2) + .12 * np.sin(2 * np.pi * t * .5)
def ruido(a, b):                                              # ruido entre duas frequencias, que tambem emenda
    F = np.fft.rfft(r.normal(size=n)); k = np.fft.rfftfreq(n, 1 / R); F[(k < a) | (k > b)] = 0; x = np.fft.irfft(F, n); return x / abs(x).max()
s = np.exp(-f * 7) * np.sin(2 * np.pi * f * 2.6) * g + .35 * sum(np.sin(2 * np.pi * bate * k * t + k) / k for k in (1, 2, 3, 4, 6)) + .5 * ruido(60, 420) * (.5 + .5 * np.exp(-f * 4)) + .22 * ruido(500, 3000)
s = np.tanh(s * 1.1); s = s / abs(s).max() * .8
w = wave.open(W, 'wb'); w.setnchannels(1); w.setsampwidth(2); w.setframerate(R); w.writeframes((s * 32767).astype('<i2').tobytes()); w.close()
print('emenda', abs(s[0] - s[-1]))