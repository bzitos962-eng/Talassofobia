package net.mcreator.talassofobiateste.mecanica;

import net.mcreator.talassofobiateste.entity.LeviatanEntity;

import net.minecraft.client.Minecraft;
import net.minecraft.core.BlockPos;
import net.minecraft.network.protocol.game.ClientboundLevelChunkWithLightPacket;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.Marker;
import net.minecraft.world.entity.Pose;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.phys.Vec3;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.ClientPlayerNetworkEvent;
import net.neoforged.neoforge.client.event.ClientTickEvent;
import net.neoforged.neoforge.client.event.MovementInputUpdateEvent;
import net.neoforged.neoforge.client.event.RenderGuiEvent;
import net.neoforged.neoforge.client.event.RenderHandEvent;

/**
 * Final 2 na base: o Leviata escancara a boca, desce em cima da base e leva ela inteira. A tela corta para fora no ultimo instante, mostra a base sendo
 * engolida e so depois fica preta (CenaFinal). A base some apenas na tela: no mundo ela continua no lugar, entao nada do que esta la se perde.
 */
class Engolir {
	/** idade do Leviata, em ticks do jogo, quando a tela corta para fora: focinho uns 120 blocos acima da agua */
	static final int CORTA = 392;
	/** a cena vista de fora, em ticks; SOME = quando a base ja esta escondida dentro da boca */
	static final int DURA = 100, SOME = 56;
	static final Vec3 MEIO = new Vec3(20.5, 320, 23);
	private static final BlockPos DE = new BlockPos(0, 305, -12), ATE = new BlockPos(40, 346, 46);

	/** de 0 a 1, no tempo da animacao do salto (o focinho encosta em 165) */
	static float boca(float t) {
		return suave((t - 108) / 34) * (1 + 0.3F * suave((t - 146) / 34)) * (1 - suave((t - 179) / 9));     // o 0,3 desconta a animacao, que fecha a boca antes da agua
	}

	private static float suave(float x) {
		x = Mth.clamp(x, 0, 1);
		return x * x * (3 - 2 * x);
	}

	static boolean naBase(ServerPlayer j) {
		return j.getY() > 300 && j.position().subtract(MEIO).horizontalDistance() < 60;
	}

	static boolean miraNaBase(LeviatanEntity l) {
		return Gigante.corpo(l, 0).add(Vec3.directionFromRotation(0, l.getYRot()).scale(EfeitosDoSalto.MEIO)).subtract(MEIO).horizontalDistance() < 5;
	}

	/** manda de novo os pedacos do mapa onde fica a base */
	static void devolver(ServerPlayer j) {
		ServerLevel m = j.server.overworld();
		for (int x = DE.getX() >> 4; x <= ATE.getX() >> 4; x++)
			for (int z = DE.getZ() >> 4; z <= ATE.getZ() >> 4; z++)
				j.connection.send(new ClientboundLevelChunkWithLightPacket(m.getChunk(x, z), m.getLightEngine(), null, null));
	}

	@EventBusSubscriber(Dist.CLIENT)
	static class Tela {
		private static int t = -1;
		private static Marker camera;
		private static float giro;

		/** a base (com o guindaste, ver Isca) ja foi levada na tela */
		static boolean sumiu() {
			return t >= SOME;
		}

		static void ligar(boolean sim) {
			Minecraft mc = Minecraft.getInstance();
			if (camera != null && mc.player != null)
				mc.setCameraEntity(mc.player);
			camera = null;
			t = -1;
			if (!sim || mc.level == null)
				return;
			t = 0;
			giro = 0;
			for (var e : mc.level.entitiesForRendering())
				if (e instanceof LeviatanEntity l && l.getPose() == Pose.ROARING)
					giro = l.getYRot();
			camera = new Marker(EntityType.MARKER, mc.level);
			olhar(0);
			mc.setCameraEntity(camera);
		}

		/** de lado, longe o bastante para caber a cabeca, mas dentro da distancia de renderizacao */
		private static void olhar(float treme) {
			Minecraft mc = Minecraft.getInstance();
			double longe = Math.min(230, mc.options.getEffectiveRenderDistance() * 16 * 0.75);
			float lado = Vec3.directionFromRotation(0, giro + 90).z > 0 ? giro - 90 : giro + 90;      // sempre do norte: ao sul o farol tapa a base
			Vec3 p = MEIO.add(Vec3.directionFromRotation(0, lado).scale(longe)).add(0, 14, 0);
			var r = mc.level.random;
			camera.moveTo(p.x, p.y, p.z, lado + 180 + (float) r.nextGaussian() * treme, -20 + (float) r.nextGaussian() * treme);
		}

		@SubscribeEvent
		public static void aCadaTick(ClientTickEvent.Post event) {
			Minecraft mc = Minecraft.getInstance();
			if (t < 0 || mc.isPaused() || mc.level == null)
				return;
			t++;
			olhar(t < 20 ? 0 : 0.5F * Math.max(0.2F, 1 - Math.abs(t - 42) / 40F));
			if (t == 28 || t == 34 || t == 41)                                       // a madeira estalando
				mc.level.playLocalSound(camera.getX(), camera.getY(), camera.getZ(), SoundEvents.ZOMBIE_BREAK_WOODEN_DOOR, SoundSource.BLOCKS, 1.4F, 0.5F, false);
			if (t == SOME)
				for (BlockPos p : BlockPos.betweenClosed(DE, ATE)) {
					var novo = p.getY() < 320 ? Blocks.WATER.defaultBlockState() : Blocks.AIR.defaultBlockState();
					if (mc.level.getBlockState(p) != novo)
						mc.level.setBlock(p, novo, 2 | 16 | 32);
				}
			if (t >= DURA) {
				ligar(false);
				CenaFinal.ligar(2);
			}
		}

		@SubscribeEvent
		public static void parado(MovementInputUpdateEvent event) {
			if (t < 0)
				return;
			var i = event.getInput();
			i.forwardImpulse = i.leftImpulse = 0;
			i.jumping = i.shiftKeyDown = false;
		}

		@SubscribeEvent
		public static void tela(RenderGuiEvent.Pre event) {
			if (t < 0)
				return;
			event.setCanceled(true);
			var g = event.getGuiGraphics();
			int w = g.guiWidth(), h = g.guiHeight(), faixa = (int) (h * 0.11F);
			g.fill(0, 0, w, faixa, 0xFF000000);
			g.fill(0, h - faixa, w, h, 0xFF000000);
		}

		@SubscribeEvent
		public static void mao(RenderHandEvent event) {
			if (t >= 0)
				event.setCanceled(true);
		}

		@SubscribeEvent
		public static void saiu(ClientPlayerNetworkEvent.LoggingOut event) {
			t = -1;
			camera = null;
		}
	}
}