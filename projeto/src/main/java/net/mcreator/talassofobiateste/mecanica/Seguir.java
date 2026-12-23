package net.mcreator.talassofobiateste.mecanica;

import net.mcreator.talassofobiateste.entity.LeviatanEntity;

import net.minecraft.client.Minecraft;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.Pose;
import net.minecraft.world.phys.Vec3;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.CalculatePlayerTurnEvent;
import net.neoforged.neoforge.client.event.ClientPlayerNetworkEvent;
import net.neoforged.neoforge.client.event.RenderFrameEvent;

/**
 * Ataque do Leviata: do momento em que ele pula ate a tela cortar para a base sendo engolida (Engolir), a camera segue a cabeca dele sozinha e o mouse nao vira a vista.
 * So a camera fica presa: a pessoa ainda anda.
 */
@EventBusSubscriber(Dist.CLIENT)
class Seguir {
	/** se nenhuma cena comecou ate aqui, a pessoa fugiu: devolve a camera */
	private static final int LARGA = (int) (EfeitosDoSalto.TOCA / EfeitosDoSalto.RITMO) + 20;
	private static boolean preso;
	private static float passou;
	private static LeviatanEntity ele;

	static void ligar(boolean sim) {
		preso = sim;
		passou = 0;
		ele = null;
		if (sim)
			Minecraft.getInstance().setScreen(null);
	}

	private static LeviatanEntity achar(Minecraft mc) {
		LeviatanEntity perto = null;
		double menor = Double.MAX_VALUE;
		for (var e : mc.level.entitiesForRendering())
			if (e instanceof LeviatanEntity l && l.getPose() == Pose.ROARING) {
				double d = Gigante.corpo(l, 0).add(Vec3.directionFromRotation(0, l.getYRot()).scale(EfeitosDoSalto.MEIO)).distanceToSqr(mc.player.position());      // com mais gente no mundo: o que vai cair aqui
				if (d < menor) {
					menor = d;
					perto = l;
				}
			}
		return perto;
	}

	@SubscribeEvent
	public static void aCadaQuadro(RenderFrameEvent.Pre event) {
		Minecraft mc = Minecraft.getInstance();
		if (!preso || mc.level == null || mc.player == null || mc.isPaused())
			return;
		float dt = Math.min(4, event.getPartialTick().getRealtimeDeltaTicks());
		passou += dt;
		if (ele == null)
			ele = achar(mc);
		if (ele == null ? passou > 60 : ele.isRemoved() || ele.tickCount > LARGA || !mc.player.isAlive()) {
			soltar();
			return;
		}
		if (ele == null)
			return;
		var j = mc.player;
		float parte = event.getPartialTick().getGameTimeDeltaPartialTick(true);
		Vec3 d = EfeitosDoSalto.cabeca(ele, parte).subtract(j.getEyePosition(parte));
		double longe = d.horizontalDistance();
		float giro = longe < 60 ? ele.getYRot() + 180 : (float) Math.toDegrees(Math.atan2(d.z, d.x)) - 90;      // em cima da cabeca o lado muda depressa demais
		float cima = (float) -Math.toDegrees(Math.atan2(d.y, longe));
		float k = 1 - (float) Math.exp(-dt * Mth.lerp(Math.min(1, passou / 30), 0.05F, 0.3F));                     // comeca devagar e gruda nele
		float y = j.getYRot() + Mth.wrapDegrees(giro - j.getYRot()) * k, x = Mth.clamp(j.getXRot() + (cima - j.getXRot()) * k, -90, 90);
		j.setYRot(y);
		j.setXRot(x);
		j.yRotO = y;
		j.xRotO = x;
	}

	private static void soltar() {
		preso = false;
		ele = null;
	}

	/** o jogo calcula o giro com (sensibilidade * 0,6 + 0,2) ao cubo: assim ele da zero */
	@SubscribeEvent
	public static void mouse(CalculatePlayerTurnEvent event) {
		if (preso)
			event.setMouseSensitivity(-0.20000000298023224 / 0.6000000238418579);
	}

	@SubscribeEvent
	public static void saiu(ClientPlayerNetworkEvent.LoggingOut event) {
		soltar();
	}
}