package net.mcreator.talassofobiateste.mecanica;

import io.netty.buffer.ByteBuf;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.math.Axis;
import net.minecraft.client.Minecraft;
import net.minecraft.client.resources.sounds.AbstractTickableSoundInstance;
import net.minecraft.client.resources.sounds.SoundInstance;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.network.chat.Component;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundSource;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.Marker;
import net.minecraft.world.phys.Vec3;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.ClientPlayerNetworkEvent;
import net.neoforged.neoforge.client.event.ClientTickEvent;
import net.neoforged.neoforge.client.event.MovementInputUpdateEvent;
import net.neoforged.neoforge.client.event.RenderGuiEvent;
import net.neoforged.neoforge.client.event.RenderHandEvent;
import net.neoforged.neoforge.client.event.RenderNameTagEvent;
import net.neoforged.neoforge.client.event.RenderPlayerEvent;
import net.neoforged.neoforge.client.event.ViewportEvent;
import net.neoforged.neoforge.event.entity.living.LivingIncomingDamageEvent;
import net.neoforged.neoforge.event.server.ServerStartedEvent;
import net.neoforged.neoforge.event.tick.ServerTickEvent;
import net.neoforged.neoforge.network.PacketDistributor;
import net.neoforged.neoforge.network.event.RegisterPayloadHandlersEvent;

/**
 * Comeco do jogo: de longe, sem ninguem mexer, a tela mostra o barco vindo do mar com o jogador em pe no conves, fazendo a curva e entrando de re na vaga.
 * So na tela: no mundo o barco e o jogador ja estao parados na vaga, e aqui eles sao desenhados em outro lugar. Espaco pula. Depois o radio comeca a chamar.
 * Ver de novo: /talassofobia chegada. As mesmas contas estao em modelo/cena_chegada.py.
 */
@EventBusSubscriber
public class Chegada {
	private static final Map<UUID, Integer> VENDO = new HashMap<>();

	/** a tela avisa que a cena acabou (ou foi pulada) */
	public record Acabou(boolean sim) implements CustomPacketPayload {
		public static final Type<Acabou> TIPO = new Type<>(ResourceLocation.fromNamespaceAndPath("talassofobia_teste", "chegada_acabou"));
		static final StreamCodec<ByteBuf, Acabou> CODIGO = StreamCodec.of((b, a) -> b.writeBoolean(a.sim), b -> new Acabou(b.readBoolean()));

		@Override
		public Type<Acabou> type() {
			return TIPO;
		}
	}

	@EventBusSubscriber(bus = EventBusSubscriber.Bus.MOD)
	public static class Registro {
		@SubscribeEvent
		public static void registrar(RegisterPayloadHandlersEvent event) {
			event.registrar("1").playToServer(Acabou.TIPO, Acabou.CODIGO, (a, c) -> VENDO.remove(c.player().getUUID()));
		}
	}

	static boolean comecar(ServerPlayer j) {
		if (vendo(j) || Final.indo(j) || Ovo.Ataque.atacante(j) != null || j.level() != j.server.overworld())
			return false;
		j.closeContainer();
		j.stopRiding();
		Base.noBarco(j);
		VENDO.put(j.getUUID(), ESPERA + DURA + 100);
		PacketDistributor.sendToPlayer(j, new Final.Cena(6));
		return true;
	}

	static boolean vendo(ServerPlayer j) {
		return VENDO.containsKey(j.getUUID());
	}

	@SubscribeEvent
	public static void aCadaTick(ServerTickEvent.Post event) {
		VENDO.replaceAll((q, t) -> t - 1);
		VENDO.values().removeIf(t -> t <= 0);
	}

	@SubscribeEvent
	public static void semDano(LivingIncomingDamageEvent event) {
		if (event.getEntity() instanceof ServerPlayer j && vendo(j))
			event.setCanceled(true);
	}

	@SubscribeEvent
	public static void abriu(ServerStartedEvent event) {
		VENDO.clear();
	}

	// ------------------------------------------------------------ caminho (as mesmas contas de modelo/cena_chegada.py)
	/** vem do leste numa reta, vira para o norte numa curva, passa um pouco da vaga e volta de re */
	private static final double RETA = 85, RAIO = 17, SOBRA = 4, VAGA_X = 24, VAGA_Y = 319.326, VAGA_Z = 6.2, LINHA_Z = -17, IDA = RETA + RAIO * Math.PI / 2 + SOBRA;
	private static final int FREIA = 70, VAI = 215, TROCA = 12, VOLTA = 150, PARADO = 34;
	static final int DURA = VAI + TROCA + VOLTA + PARADO, ESPERA = 240;

	/** x, z e para onde a proa aponta em graus (0 = norte, 90 = oeste) */
	static double[] caminho(double t) {
		t = Math.max(0, t);
		if (t >= VAI) {
			double f = Mth.clamp((t - VAI - TROCA) / VOLTA, 0, 1), de = LINHA_Z - RAIO - SOBRA;
			return new double[]{VAGA_X, de + (VAGA_Z - de) * f * f * f * (f * (6 * f - 15) + 10), 0};
		}
		double v = IDA / (VAI - FREIA / 2.0), falta = VAI - t, s = falta > FREIA ? v * t : IDA - v * falta * falta / (2 * FREIA);
		if (s < RETA)
			return new double[]{VAGA_X + RAIO + RETA - s, LINHA_Z, 90};
		double a = Math.min(Math.PI / 2, (s - RETA) / RAIO), resto = Math.max(0, s - RETA - RAIO * Math.PI / 2);
		return new double[]{VAGA_X + RAIO - RAIO * Math.sin(a), LINHA_Z - RAIO + RAIO * Math.cos(a) - resto, 90 - Math.toDegrees(a)};
	}

	// ------------------------------------------------------------ tela
	@EventBusSubscriber(Dist.CLIENT)
	static class Tela {
		private static final Vec3 OLHO = new Vec3(-24, 330, -46);
		private static int t = -1, espera = -1, clareia;
		private static Marker camera;

		static void ligar(boolean sim) {
			Minecraft mc = Minecraft.getInstance();
			if (camera != null && mc.player != null)
				mc.setCameraEntity(mc.player);
			camera = null;
			t = -1;
			clareia = 0;
			espera = sim && mc.level != null ? 0 : -1;
		}

		private static boolean ligada() {
			return t >= 0 || espera >= 0;
		}

		private static float parte() {
			return Minecraft.getInstance().getTimer().getGameTimeDeltaPartialTick(false);
		}

		/** acompanha o barco, sempre um pouco puxada para a base */
		private static float[] angulos(double a) {
			double[] c = caminho(a);
			Vec3 r = new Vec3(Mth.lerp(0.3, c[0], 22), 324, Mth.lerp(0.3, c[1], 12)).subtract(OLHO);
			return new float[]{(float) Math.toDegrees(Math.atan2(-r.x, r.z)), (float) -Math.toDegrees(Math.atan2(r.y, r.horizontalDistance()))};
		}

		private static void olhar() {
			float[] g = angulos(t);
			camera.moveTo(OLHO.x, OLHO.y, OLHO.z, g[0], g[1]);
		}

		/** vira a cada quadro, junto com o barco: virando so a cada tique (20 por segundo) ele parecia travar na tela */
		@SubscribeEvent
		public static void virar(ViewportEvent.ComputeCameraAngles event) {
			if (t < 0 || camera == null)
				return;
			float[] g = angulos(t + event.getPartialTick());
			event.setYaw(g[0]);
			event.setPitch(g[1]);
		}

		/** desenha no caminho o que no mundo esta parado na vaga */
		static void mover(PoseStack p, Vec3 onde) {
			if (t < 0)
				return;
			float a = t + parte();
			double[] c = caminho(a);
			double anda = Mth.clamp(1 - (a - VAI - TROCA - VOLTA + 40) / 40, 0, 1);
			p.translate(c[0] - onde.x, VAGA_Y + 0.05 * Math.sin(a * 0.09) * anda - onde.y, c[1] - onde.z);
			p.mulPose(Axis.YP.rotationDegrees((float) c[2]));
			p.mulPose(Axis.XP.rotationDegrees((float) (0.9 * Math.sin(a * 0.07) * anda)));
			p.translate(onde.x - VAGA_X, onde.y - VAGA_Y, onde.z - VAGA_Z);
		}

		@SubscribeEvent
		public static void aCadaTick(ClientTickEvent.Post event) {
			Minecraft mc = Minecraft.getInstance();
			if (clareia > 0)
				clareia--;
			if (!ligada() || mc.isPaused() || mc.level == null || mc.player == null || mc.screen != null)
				return;
			if (camera == null) {
				camera = new Marker(EntityType.MARKER, mc.level);
				olhar();
				mc.setCameraEntity(camera);
			}
			if (espera >= 0) {                                                       // no preto, ate o mar e a base aparecerem
				boolean barco = false;
				for (var e : mc.level.entitiesForRendering())
					barco |= e instanceof Barco;
				if (++espera < ESPERA && (espera < 50 || !barco || !mc.levelRenderer.hasRenderedAllSections()))
					return;
				espera = -1;
				t = 0;
				mc.getSoundManager().play(new Motor());
			}
			t++;
			olhar();
			agua(mc);
			if (t >= DURA) {
				ligar(false);
				clareia = 24;
				PacketDistributor.sendToServer(new Acabou(true));
			}
		}

		private static void agua(Minecraft mc) {
			double[] c = caminho(t), antes = caminho(t - 1);
			double v = Math.hypot(c[0] - antes[0], c[1] - antes[1]), g = Math.toRadians(c[2]);
			var r = mc.level.random;
			double lado = t > VAI + TROCA ? -1 : 1, anda = Math.min(1, v / 0.5);        // de re, a esteira fica do lado da proa
			for (int i = 0; i < 12 * anda; i++) {
				boolean aba = i % 3 == 0;                                                // tres partes: a faixa atras do barco, o V que abre dos lados e os respingos
				double s = r.nextBoolean() ? 1 : -1, x = aba ? s * (1.7 + r.nextDouble() * 0.5) : r.nextGaussian() * 0.8, z = lado * (aba ? r.nextDouble() * 9 - 4 : 5.6 + r.nextDouble() * 1.5);
				double cos = Math.cos(g), sin = Math.sin(g), wx = c[0] + x * cos + z * sin, wz = c[1] - x * sin + z * cos, abre = aba ? s * 0.09 : r.nextGaussian() * 0.02;
				var e = mc.particleEngine.createParticle(RegistroDoSalto.ESPUMA, wx, SaltoDoLeviata.SUPERFICIE + 0.12, wz, abre * cos, 0, -abre * sin);
				if (e instanceof Espuma q)
					q.rastro(aba ? 0.28F : 0.5F);
				if (i % 2 == 0)
					mc.level.addParticle(ParticleTypes.SPLASH, true, wx, SaltoDoLeviata.SUPERFICIE + 0.2, wz, r.nextGaussian() * 0.05, 0.1, r.nextGaussian() * 0.05);
			}
		}

		@SubscribeEvent
		public static void jogador(RenderPlayerEvent.Pre event) {
			if (t < 0 || event.getEntity() != Minecraft.getInstance().player)
				return;
			PoseStack p = event.getPoseStack();
			p.pushPose();
			mover(p, event.getEntity().getPosition(event.getPartialTick()));
			p.mulPose(Axis.YP.rotationDegrees(Mth.rotLerp(event.getPartialTick(), event.getEntity().yBodyRotO, event.getEntity().yBodyRot) - 180));      // de frente para a proa
		}

		@SubscribeEvent
		public static void jogadorDepois(RenderPlayerEvent.Post event) {
			if (t >= 0 && event.getEntity() == Minecraft.getInstance().player)
				event.getPoseStack().popPose();
		}

		@SubscribeEvent
		public static void semNome(RenderNameTagEvent event) {
			if (t >= 0)
				event.setCanRender(net.neoforged.neoforge.common.util.TriState.FALSE);
		}

		@SubscribeEvent
		public static void abertura(ViewportEvent.ComputeFov event) {
			if (t < 0)
				return;
			double[] c = caminho(t + event.getPartialTick());                          // aproxima quando ele esta longe
			event.setFOV(Mth.clamp(2 * Math.toDegrees(Math.atan(15 / Math.hypot(c[0] - OLHO.x, c[1] - OLHO.z))), 20, 45));
		}

		@SubscribeEvent
		public static void parado(MovementInputUpdateEvent event) {
			if (!ligada())
				return;
			var i = event.getInput();
			if (i.jumping && t > 10 && t < DURA - 14)
				t = DURA - 14;
			i.forwardImpulse = i.leftImpulse = 0;
			i.jumping = i.shiftKeyDown = false;
		}

		@SubscribeEvent
		public static void tela(RenderGuiEvent.Pre event) {
			var g = event.getGuiGraphics();
			int w = g.guiWidth(), h = g.guiHeight(), faixa = (int) (h * 0.11F);
			if (!ligada()) {
				if (clareia > 0)
					g.fill(0, 0, w, h, (int) (255 * Mth.clamp((clareia - parte()) / 20, 0, 1)) << 24);
				return;
			}
			event.setCanceled(true);
			float a = t + parte(), escuro = t < 0 ? 1 : Mth.clamp(Math.max(1 - a / 24, (a - DURA + 14) / 12), 0, 1);
			g.fill(0, 0, w, faixa, 0xFF000000);
			g.fill(0, h - faixa, w, h, 0xFF000000);
			if (t > 30 && t < 130) {
				var f = Minecraft.getInstance().font;
				var c = Component.translatable("final.talassofobia.pular");
				g.drawString(f, c, w - f.width(c) - 8, h - faixa / 2 - 4, 0x90C8D0D0, false);
			}
			g.fill(0, 0, w, h, (int) (255 * escuro) << 24);
		}

		@SubscribeEvent
		public static void mao(RenderHandEvent event) {
			if (ligada())
				event.setCanceled(true);
		}

		@SubscribeEvent
		public static void saiu(ClientPlayerNetworkEvent.LoggingOut event) {
			camera = null;
			t = espera = -1;
			clareia = 0;
		}

		private static class Motor extends AbstractTickableSoundInstance {
			Motor() {
				super(SoundEvent.createVariableRangeEvent(ResourceLocation.fromNamespaceAndPath("talassofobia_mundo", "motor_barco")), SoundSource.AMBIENT, SoundInstance.createUnseededRandom());
				looping = true;
				delay = 0;
				relative = true;
				attenuation = SoundInstance.Attenuation.NONE;
				volume = 0.02F;
				pitch = 0.9F;
			}

			@Override
			public boolean canStartSilent() {
				return true;
			}

			@Override
			public void tick() {
				boolean vai = t >= 0 && t < DURA - PARADO + 8;
				float alvo = 0, giro = 0.72F;
				if (vai) {
					double[] c = caminho(t), antes = caminho(t - 1);
					alvo = (float) Mth.clamp(0.75 - Math.hypot(c[0] - OLHO.x, c[1] - OLHO.z) / 260, 0.1, 0.55);
					giro += (float) Math.min(0.4, Math.hypot(c[0] - antes[0], c[1] - antes[1]) * 0.6);
				}
				volume += Mth.clamp(alvo - volume, -0.02F, 0.02F);
				pitch += Mth.clamp(giro - pitch, -0.01F, 0.01F);
				if (!vai && volume <= 0.01F)
					stop();
			}
		}
	}
}