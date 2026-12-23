package net.mcreator.talassofobiateste.mecanica;

import org.joml.Matrix4f;

/**
 * Nado do Leviata, feito para 2000 blocos: uma onda nasce na cabeca, cresce pelo corpo e acaba na batida da cauda. Cada osso segue a curva da espinha.
 * Medidas em pontos do modelo: focinho em z = -88, ponta da cauda em z = 507. As mesmas contas estao em modelo/previa_nado.py.
 */
public class Nado {
	/** quantos ticks dura uma ondulada completa: menor = nada mais rapido */
	private static final double CICLO = 280;
	private static final double COMP = 595, FRENTE = 88, ONDAS = 0.95, MEIO = 100;
	private static final int PASSOS = 61;                                      // espinha medida de 10 em 10 pontos

	private static double fase(double tempo, double s) {
		return 2 * Math.PI * (tempo / CICLO - ONDAS * (s + FRENTE) / COMP);
	}

	/** quanto o corpo sai do eixo, para o lado, no ponto s */
	public static double lado(double tempo, double s) {
		double u = Math.max(0, Math.min(1, (s + FRENTE) / COMP)), forca = 0.86 + 0.14 * Math.sin(2 * Math.PI * tempo / (CICLO * 3.7));   // umas batidas mais fortes que outras
		return COMP * forca * (0.018 + 0.075 * Math.pow(u, 1.5)) * Math.sin(fase(tempo, s));
	}

	/** direcao da espinha no ponto s, em radianos */
	private static double giro(double tempo, double s) {
		return Math.asin(Math.max(-0.8, Math.min(0.8, (lado(tempo, s + 4) - lado(tempo, s - 4)) / 8)));
	}

	private final double tempo;
	private final double[] z = new double[PASSOS];                             // o corpo curvo fica um pouco mais curto, sem esticar

	private Nado(double tempo) {
		this.tempo = tempo;
		for (int i = 1; i < PASSOS; i++)
			z[i] = z[i - 1] + 10 * Math.cos(giro(tempo, i * 10 - FRENTE - 5));
		double p = 2 * Math.PI * tempo / CICLO, base = MEIO - em(MEIO) - COMP * 0.008 * Math.sin(2 * p);          // cada batida da um impulso para a frente
		for (int i = 0; i < PASSOS; i++)
			z[i] += base;
	}

	private double em(double s) {
		double k = Math.max(0, Math.min(PASSOS - 1.001, (s + FRENTE) / 10));
		int i = (int) k;
		return z[i] + (z[i + 1] - z[i]) * (k - i);
	}

	/** leva o que esta em volta do ponto s da espinha parada para o lugar dele na espinha curva */
	private Matrix4f quadro(double s, double gira) {
		double p = 2 * Math.PI * tempo / CICLO, u = (s + FRENTE) / COMP, sobe = COMP * 0.004 * (1 + Math.sin(p * 0.5 - 3 * u));
		float tomba = (float) (0.13 * Math.cos(fase(tempo, s))), aponta = (float) (0.035 * Math.cos(p * 0.5 - 3 * u));
		return new Matrix4f().translation((float) (lado(tempo, s) / 16), (float) (-sobe / 16), (float) ((em(s) - s) / 16)).mul(Malha.emVolta(0, 48, s, new Matrix4f().rotateY((float) gira).rotateX(aponta).rotateZ(tomba)));
	}

	private Matrix4f osso(String n) {
		double p = 2 * Math.PI * tempo / CICLO;
		if (n.startsWith("corpo")) {
			double s = 1 + 30 * Integer.parseInt(n.substring(5));                 // meio do pedaco
			return quadro(s, giro(tempo, s));
		}
		if (n.equals("cauda"))                                                  // a cauda chega depois e chicoteia
			return quadro(412, giro(tempo, 470) + 0.26 * Math.cos(fase(tempo, 470) - 0.9));
		if (n.startsWith("nadadeira")) {
			boolean frente = n.contains("frente");
			int lado = n.contains("esq") ? 1 : -1, ate = n.charAt(n.length() - 1) - '0';
			double s = frente ? 48 : 222, atraso = frente ? 0 : 1.3, forca = frente ? 0.27 : 0.22;
			double[] x = frente ? new double[]{20, 60, 86, 114} : new double[]{16, 42, 57, 74};
			double[] zs = frente ? new double[]{50, 68, 84, 104} : new double[]{224, 233, 244, 256};
			Matrix4f m = quadro(s, giro(tempo, s));
			for (int k = 0; k < ate; k++) {                                       // a ponta dobra atrasada, como uma asa mole
				double q = 2 * p - atraso - 0.75 * k;                              // duas remadas por ondulada
				Matrix4f r = new Matrix4f().rotateZ((float) (lado * (k == 0 ? 0.3 + forca * Math.sin(q) : forca * 0.55 * Math.sin(q))));
				if (k == 0)
					r.rotateX((float) (0.2 * Math.cos(q)));
				m.mul(Malha.emVolta(lado * x[k], frente ? 34 : 38, zs[k], r));
			}
			return m;
		}
		Matrix4f cabeca = quadro(14, giro(tempo, 14) * 0.55);                    // a cabeca aponta para onde ele vai
		return n.equals("mandibula") ? cabeca.mul(Malha.emVolta(0, 44, 6, new Matrix4f().rotateX((float) (0.05 + 0.05 * Math.sin(p * 0.5))))) : cabeca;
	}

	public static Matrix4f[] ossos(String[] nomes, double tempo) {
		Nado n = new Nado(tempo);
		Matrix4f[] m = new Matrix4f[nomes.length];
		for (int i = 0; i < m.length; i++)
			m[i] = n.osso(nomes[i]);
		return m;
	}
}
