package net.mcreator.talassofobiateste.mecanica;

import net.mcreator.talassofobiateste.entity.LeviatanEntity;

import net.minecraft.sounds.SoundSource;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec3;

/**
 * Agua e barulho do salto, no tempo certo da animacao. So roda no computador do jogador.
 * Os tempos foram medidos no esqueleto (Obsidian: modelo/medir_salto.py): na queda, a ponta do focinho encosta em 164,
 * mas a cabeca so entra inteira em 179. O espirro cresce junto com ela, em vez de estourar no primeiro toque.
 */
class EfeitosDoSalto {
	static final int ARCO = 860;                                               // comprimento do arco fora da agua, em pontos do modelo
	private static final double BLOCO = Gigante.MEDIDAS.get("leviata").blocos();
	/** velocidade da animacao do salto: devagar, porque ele e enorme */
	static final float RITMO = 0.4F;
	private static final double[] X = new double[ARCO + 1], Y = new double[ARCO + 1];
	/** do meio do arco ate onde ele sai (e entra), em blocos */
	static final double MEIO;
	static final int TOCA = 165;
	private static final int BICO_SAI = 14, CAUDA_SAI = 118, CABECA_ENTRA = 173, CABECA_SOME = 180, CAUDA_ENTRA = 268;

	static {                                                                   // a mesma curva de animar_leviatan_v6.py
		for (int s = 0; s < ARCO; s++) {
			double a = Math.toRadians(75 * Math.cos(Math.PI * (s + 0.5) / ARCO));
			X[s + 1] = X[s] + Math.cos(a) * BLOCO;
			Y[s + 1] = Y[s] + Math.sin(a) * BLOCO;
		}
		MEIO = X[ARCO] / 2;
	}

	/** o canto dele nao para enquanto ele esta fora da agua, ver SonsDoMar */
	static boolean canta(LeviatanEntity l) {
		int t = (int) (l.tickCount * RITMO);
		return t >= 8 && t < CAUDA_ENTRA;
	}

	/** onde esta a ponta do focinho */
	static Vec3 focinho(LeviatanEntity l) {
		int s = Math.max(0, Math.min(ARCO, (int) (l.tickCount * RITMO / 20 * 113.9 - 80)));
		return Gigante.corpo(l, 0).add(Vec3.directionFromRotation(0, l.getYRot()).scale(X[s] - MEIO)).add(0, Y[s], 0);
	}

	/** meio da cabeca, sem pulos entre um quadro e outro: e para onde a camera olha no ataque */
	static Vec3 cabeca(LeviatanEntity l, float parte) {
		double s = Math.max(0, Math.min(ARCO - 0.001, (l.tickCount + parte) * RITMO / 20 * 113.9 - 105));
		int i = (int) s;
		double f = s - i, x = X[i] + (X[i + 1] - X[i]) * f, y = Y[i] + (Y[i + 1] - Y[i]) * f;
		return Gigante.corpo(l, parte).add(Vec3.directionFromRotation(0, l.getYRot()).scale(x - MEIO)).add(0, y, 0);
	}

	static void tick(LeviatanEntity l) {
		int t = (int) (l.tickCount * RITMO);
		if (t == (int) ((l.tickCount - 1) * RITMO))                            // a animacao roda mais devagar que o jogo
			return;
		Vec3 frente = Vec3.directionFromRotation(0, l.yBodyRot), p = Gigante.corpo(l, 0);
		Vec3 sai = p.subtract(frente.scale(MEIO)), entra = p.add(frente.scale(MEIO));
		Level m = l.level();
		RandomSource r = m.random;
		pouca = l.getPose() == net.minecraft.world.entity.Pose.ROARING;
		if (t == 8) som(m, sai, "leviatan_emerge", 1);
		if (t == 28) som(m, sai.add(0, 400, 0), "leviatan_rugido", 0.95F);
		if (t == 96) som(m, focinho(l), "leviatan_rugido", 0.85F);                 // no alto do arco: o primeiro rugido ja acabou e a queda ainda demora
		if (t == CABECA_ENTRA - 3) som(m, entra, "leviatan_queda", 1);
		if (t == CAUDA_ENTRA - 8) som(m, entra, "leviatan_cauda", 0.85F);
		if (t == BICO_SAI) coroa(m, r, sai, 380, 5, 1);
		if (t > BICO_SAI - 6 && t < CAUDA_SAI) coroa(m, r, sai, 34, 3, 1);
		if (t >= TOCA && t < CABECA_ENTRA) {                                   // so o focinho: agua baixa e junto dele
			double f = (t - TOCA + 1) / (double) (CABECA_ENTRA - TOCA);
			coroa(m, r, entra, (int) (16 + 40 * f), 0.8 + 1.8 * f, 0.35 + 0.4 * f);
		}
		if (t == CABECA_ENTRA || t == CABECA_ENTRA + 4 || t == CABECA_SOME) coroa(m, r, entra, 380, 6.5, 1);
		if (t > CABECA_ENTRA && t < CAUDA_ENTRA) coroa(m, r, entra, 40, 3.6, 1);
		if (t == CAUDA_ENTRA) coroa(m, r, entra, 320, 4.5, 1);
		for (int i = 0; i < (pouca ? 14 : 44); i++) {                                       // agua que escorre do corpo no ar, sempre atras da cabeca
			int s = (int) (t / 20.0 * 113.9 - 180 - r.nextDouble() * 420);
			if (s > 45 && s < (t < CABECA_ENTRA ? ARCO * 0.72 : ARCO * 0.95)) {
				Vec3 c = sai.add(frente.scale(X[s])).add(r.nextGaussian() * 62, Y[s] - 123, r.nextGaussian() * 62);
				if (c.y > SaltoDoLeviata.SUPERFICIE + 5)
					m.addParticle(RegistroDoSalto.ESPUMA, true, c.x, c.y, c.z, r.nextGaussian() * 0.05, -0.1, r.nextGaussian() * 0.05);
			}
		}
	}

	/** no ataque, menos espuma: senao ela tapa a boca e a base */
	private static boolean pouca;

	/** abre = largura do anel: 1 = em volta do corpo inteiro */
	private static void coroa(Level m, RandomSource r, Vec3 c, int n, double forca, double abre) {
		n = pouca ? n / 2 : n * 8 / 5;
		forca *= pouca ? 0.9 : 1.5;
		if (pouca)
			abre *= 0.6;
		for (int i = 0; i < n; i++) {
			double a = r.nextDouble() * Math.PI * 2, raio = (80 + r.nextDouble() * 140) * abre, fora = (0.15 + r.nextDouble() * 0.6) * forca, cima = r.nextInt(3) == 0 ? 0.2 : (0.45 + r.nextDouble()) * forca;
			m.addParticle(RegistroDoSalto.ESPUMA, true, c.x + Math.cos(a) * raio, SaltoDoLeviata.SUPERFICIE + 0.3, c.z + Math.sin(a) * raio, Math.cos(a) * fora, cima, Math.sin(a) * fora);
		}
	}

	private static void som(Level m, Vec3 c, String nome, float tom) {
		Vec3 olho = net.minecraft.client.Minecraft.getInstance().gameRenderer.getMainCamera().getPosition(), lado = c.subtract(olho);
		c = olho.add(lado.scale(Math.min(1, 60 / lado.length())));           // vem do lado certo, mas perto o bastante para se ouvir
		m.playLocalSound(c.x, c.y, c.z, SaltoDoLeviata.som(nome), SoundSource.HOSTILE, 14, tom, false);
	}
}