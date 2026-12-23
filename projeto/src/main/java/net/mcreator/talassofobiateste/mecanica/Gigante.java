package net.mcreator.talassofobiateste.mecanica;

import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;

import com.mojang.blaze3d.systems.RenderSystem;

import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.FogRenderer;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.level.material.FogType;
import net.minecraft.world.phys.Vec3;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.EventPriority;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.RenderLivingEvent;
import net.neoforged.neoforge.client.event.ViewportEvent;
import net.neoforged.neoforge.event.entity.EntityLeaveLevelEvent;
import net.neoforged.neoforge.event.entity.player.PlayerEvent;
import net.neoforged.neoforge.event.server.ServerStoppedEvent;
import net.neoforged.neoforge.event.tick.EntityTickEvent;
import net.neoforged.neoforge.event.tick.ServerTickEvent;
import net.neoforged.neoforge.network.PacketDistributor;
import net.neoforged.neoforge.network.event.RegisterPayloadHandlersEvent;
import net.neoforged.neoforge.client.event.RenderLevelStageEvent;

import org.joml.Matrix4f;

import com.mojang.blaze3d.vertex.BufferUploader;
import com.mojang.blaze3d.vertex.DefaultVertexFormat;
import com.mojang.blaze3d.vertex.Tesselator;
import com.mojang.blaze3d.vertex.VertexFormat;
import com.mojang.blaze3d.vertex.VertexSorting;
import net.minecraft.client.renderer.GameRenderer;

/**
 * As criaturas tem de 450 a 2000 blocos, muito mais do que o alcance da vista do jogo, que so mostra um bicho quando o centro dele esta perto.
 * Por isso a entidade fica escondida junto do jogador e o corpo e desenhado no lugar de verdade, que sai desta rota: inicio + passo x tempo.
 */
@EventBusSubscriber
public class Gigante {
	/**
	 * Medidas do modelo, em pontos: frente e tras (a partir do centro), baixo e cima (a partir da base) e nucleo = meia largura do corpo, sem nadadeiras.
	 * blocos = quantos blocos vale um ponto; base = escala que o proprio desenho do bicho ja aplica.
	 */
	public record Medida(double frente, double tras, double baixo, double cima, double nucleo, double blocos, double base) {
		Medida comBlocos(double b) {
			return new Medida(frente, tras, baixo, cima, nucleo, b, base);
		}
	}

	/** Leviata 2000 blocos, lula gigante 1500, os outros 1000. O pescador e o caranguejo sao altos: neles manda a fundura do mar (uns 310 blocos). */
	public static final Map<String, Medida> MEDIDAS = Map.of("leviata", new Medida(88, 507, 21, 95, 28, 2000 / 595.0, 1), "lula_gigante", new Medida(331, 190, 17, 102, 45, 1500 / 521.0, 1),
			"lula", new Medida(334, 190, 17, 99, 45, 1000 / 524.0, 1), "agua_viva", new Medida(53, 482, -24, 133, 60, 1000 / 535.0, 1), "tubarao", new Medida(58, 216, -9, 96, 28, 1000 / 274.0, 3.4),
			"enguia", new Medida(37, 211, -1, 36, 16, 1000 / 248.0, 3.8), "pescador", new Medida(65, 82, -4, 93, 40, 300 / 97.0, 4.1), "caranguejo", new Medida(83, 105, 8, 98, 125, 3.2, 3.6));
	/** a agua esconde os gigantes mais devagar que o resto: sao sombras ao longe */
	private static final float NEBLINA = 3.6F, NEBLINA_MASCARA = 4F;

	/** com a mascara de mergulho os gigantes aparecem de bem mais longe */
	static float neblina(net.minecraft.world.entity.player.Player j) {
		return j != null && j.getItemBySlot(net.minecraft.world.entity.EquipmentSlot.HEAD).is(Mergulho.MASCARA) ? NEBLINA_MASCARA : NEBLINA;
	}

	/** luz minima no corpo dos gigantes, de 0 a 15: aumentar deixa mais facil ver e fotografar */
	public static final int LUZ = 11;

	private record Rota(Vec3 inicio, Vec3 passo, int nasceu, UUID dono, double altura, float blocos) {
	}

	public static boolean tem(Entity b) {
		return (b.level().isClientSide() ? CLIENTE : SERVIDOR).containsKey(b.getId());
	}

	/** o ponto do corpo que esta mais na direcao do olhar */
	static Vec3 mirado(Entity b, Vec3 olho, Vec3 olhar) {
		Rota r = SERVIDOR.get(b.getId());
		Medida d = MEDIDAS.getOrDefault(Capitao.nome(b), MEDIDAS.get("leviata"));
		Vec3 meio = corpo(b, 0).add(0, (d.baixo + d.cima) / 2 * r.blocos, 0).subtract(olho), tras = Vec3.directionFromRotation(0, b.getYRot()).scale(-1), melhor = meio;
		boolean ondula = b instanceof net.mcreator.talassofobiateste.entity.LeviatanEntity l && l.getEntityData().get(net.mcreator.talassofobiateste.entity.LeviatanEntity.DATA_nadando);
		for (double i = -d.frente * r.blocos; i <= d.tras * r.blocos; i += 15) {
			Vec3 v = meio.add(tras.scale(i)).add(ondula ? new Vec3(-tras.z, 0, tras.x).scale(Nado.lado(b.tickCount, i / r.blocos) * r.blocos) : Vec3.ZERO);
			if (v.normalize().dot(olhar) > melhor.normalize().dot(olhar))
				melhor = v;
		}
		return melhor;
	}

	private static final Map<Integer, Rota> SERVIDOR = new ConcurrentHashMap<>(), CLIENTE = new ConcurrentHashMap<>();
	private static final Map<Integer, Entity> BICHOS = new ConcurrentHashMap<>();

	/** chamar antes de por o bicho no mundo; altura = quanto acima (ou abaixo) do jogador a entidade fica escondida */
	public static void seguir(Entity b, ServerPlayer j, Vec3 inicio, Vec3 passo, double altura, double blocos) {
		SERVIDOR.put(b.getId(), new Rota(inicio, passo, 0, j.getUUID(), altura, (float) blocos));
		BICHOS.put(b.getId(), b);
		b.setInvulnerable(true);
		b.setPos(j.getX(), j.getY() + altura, j.getZ());
		b.noPhysics = true;
	}

	/** onde o corpo esta de verdade */
	public static Vec3 corpo(Entity b, float parte) {
		Rota r = (b.level().isClientSide() ? CLIENTE : SERVIDOR).get(b.getId());
		return r == null ? b.getPosition(parte) : r.inicio.add(r.passo.scale(b.tickCount + parte - r.nasceu));
	}

	public record Aviso(int bicho, Vec3 inicio, Vec3 passo, int idade, float blocos) implements CustomPacketPayload {
		public static final Type<Aviso> TIPO = new Type<>(Fotografia.id("rota_do_gigante"));
		static final StreamCodec<FriendlyByteBuf, Aviso> CODIGO = StreamCodec.of((b, a) -> {
			b.writeVarInt(a.bicho);
			b.writeVec3(a.inicio);
			b.writeVec3(a.passo);
			b.writeVarInt(a.idade);
			b.writeFloat(a.blocos);
		}, b -> new Aviso(b.readVarInt(), b.readVec3(), b.readVec3(), b.readVarInt(), b.readFloat()));

		public Type<Aviso> type() {
			return TIPO;
		}
	}

	@EventBusSubscriber(bus = EventBusSubscriber.Bus.MOD)
	public static class Registro {
		@SubscribeEvent
		public static void registrar(RegisterPayloadHandlersEvent event) {
			event.registrar("1").playToClient(Aviso.TIPO, Aviso.CODIGO, (a, c) -> {
				Entity b = c.player().level().getEntity(a.bicho);                 // se a tela ja conhece o bicho, a idade dele la nao comeca do zero
				CLIENTE.put(a.bicho, new Rota(a.inicio, a.passo, (b == null ? 0 : b.tickCount) - a.idade, null, 0, a.blocos));
			});
		}
	}

	@SubscribeEvent
	public static void comecouAVer(PlayerEvent.StartTracking event) {
		Rota r = SERVIDOR.get(event.getTarget().getId());
		if (r != null && event.getEntity() instanceof ServerPlayer j)
			PacketDistributor.sendToPlayer(j, new Aviso(event.getTarget().getId(), r.inicio, r.passo, event.getTarget().tickCount, r.blocos));
	}

	@SubscribeEvent
	public static void saiu(EntityLeaveLevelEvent event) {
		int id = event.getEntity().getId();
		if (!event.getEntity().isRemoved())                                    // so mudou para um pedaco do mapa ainda nao carregado
			return;
		if (event.getLevel().isClientSide())
			CLIENTE.remove(id);
		else {
			SERVIDOR.remove(id);
			BICHOS.remove(id);
		}
	}
	@SubscribeEvent
	public static void sobrou(EntityTickEvent.Post event) {                      // de quando o mundo foi fechado no meio do evento
		if (event.getEntity() instanceof Mob b && !b.level().isClientSide() && !SERVIDOR.containsKey(b.getId()) && !b.getPersistentData().getString("talasso_nome").isEmpty())
			b.discard();
	}

	/** leva junto do dono mesmo se ele se teletransportou: num pedaco do mapa que parou, o bicho nao andaria sozinho */
	@SubscribeEvent
	public static void acompanhar(ServerTickEvent.Post event) {
		for (Entity b : BICHOS.values()) {
			Rota r = SERVIDOR.get(b.getId());
			ServerPlayer dono = r == null ? null : event.getServer().getPlayerList().getPlayer(r.dono);
			if (dono == null || dono.level() != b.level())
				b.discard();
			else
				b.setPos(dono.getX(), dono.getY() + r.altura, dono.getZ());
		}
	}

	/** so para teste: empurra o corpo inteiro para outro lugar */
	public static void empurrar(Entity b, Vec3 quanto) {
		Rota r = SERVIDOR.get(b.getId()), n = new Rota(r.inicio.add(quanto), r.passo, r.nasceu, r.dono, r.altura, r.blocos);
		SERVIDOR.put(b.getId(), n);
		PacketDistributor.sendToAllPlayers(new Aviso(b.getId(), n.inicio, n.passo, b.tickCount, n.blocos));
	}

	public static java.util.Collection<Entity> todos() {
		return BICHOS.values();
	}

	@SubscribeEvent
	public static void fechou(ServerStoppedEvent event) {
		BICHOS.clear();
		SERVIDOR.clear();
	}
	@EventBusSubscriber(Dist.CLIENT)
	public static class Desenho {
		private static float antes0, antes1;
		private static Matrix4f visao;
		private static boolean agora;
		/** a camera de fotos esta so medindo o corpo, sem desenhar na tela */
		static boolean medindo;

		/** a camera refaz o desenho para saber que bicho esta na foto: sem isto o corpo do gigante seria pulado, como nas passadas comuns do jogo */
		static void medir(Runnable desenho) {
			agora = medindo = true;
			try {
				desenho.run();
			} finally {
				agora = medindo = false;
			}
		}

		/** o jogo pula o bicho quando o pedaco do mapa onde ele se esconde ainda nao foi desenhado (por exemplo, atras ou embaixo de quem olha); por isso todos sao desenhados aqui, com luz propria */
		@SubscribeEvent
		public static void esquecidos(RenderLevelStageEvent event) {
			if (event.getStage() != RenderLevelStageEvent.Stage.AFTER_ENTITIES)
				return;
			Minecraft mc = Minecraft.getInstance();
			Vec3 olho = event.getCamera().getPosition();
			for (int id : CLIENTE.keySet()) {
				Entity b = mc.level == null ? null : mc.level.getEntity(id);
				if (b == null || b.tickCount < 1)
					continue;
				float parte = event.getPartialTick().getGameTimeDeltaPartialTick(false);
				Vec3 p = b.getPosition(parte).subtract(olho);
				var fila = mc.renderBuffers().bufferSource();
				int luz = mc.getEntityRenderDispatcher().getPackedLightCoords(b, parte);
				luz = net.minecraft.client.renderer.LightTexture.pack(Math.max(LUZ, net.minecraft.client.renderer.LightTexture.block(luz)), 15);
				agora = true;
				mc.getEntityRenderDispatcher().render(b, p.x, p.y, p.z, net.minecraft.util.Mth.lerp(parte, b.yRotO, b.getYRot()), parte, new com.mojang.blaze3d.vertex.PoseStack(), fila, luz);
				agora = false;
				fila.endBatch();
			}
		}

		/** o jogo corta tudo que passa de 4x a distancia de renderizacao; isto leva o corte para 8000 blocos, so para ele e para a espuma */
		static void verLonge(boolean liga) {
			if (!liga) {
				if (visao != null)
					RenderSystem.setProjectionMatrix(visao, VertexSorting.DISTANCE_TO_ORIGIN);
				visao = null;
				return;
			}
			float n = 0.05F, f = Minecraft.getInstance().gameRenderer.getDepthFar(), g = 8000;
			if (visao != null || f >= g)
				return;
			float a = -(f + n) / (f - n), b = -2 * f * n / (f - n), a2 = -(g + n) / (g - n), b2 = -2 * g * n / (g - n), q = b2 / b;
			visao = new Matrix4f(RenderSystem.getProjectionMatrix());
			RenderSystem.setProjectionMatrix(new Matrix4f().m22(q).m32(q * a - a2).mul(visao), VertexSorting.DISTANCE_TO_ORIGIN);
		}

		/** o jogo so desenha o mar ate a distancia de renderizacao; este anel leva a agua ate o horizonte, para ele cair no mar e nao no ar */
		private static void anel(RenderLevelStageEvent event, Vec3 olho, float dentro, float fora) {
			var pilha = RenderSystem.getModelViewStack();
			pilha.pushMatrix();
			pilha.set(event.getModelViewMatrix());
			RenderSystem.applyModelViewMatrix();
			float[] ceu = RenderSystem.getShaderFogColor();                          // acompanha o dia e a noite
			float y = (float) (SaltoDoLeviata.SUPERFICIE - 0.25 - olho.y), r = ceu[0] * 0.285F, v = ceu[1] * 0.396F, a = ceu[2] * 0.457F;
			RenderSystem.enableBlend();
			RenderSystem.defaultBlendFunc();
			RenderSystem.enableDepthTest();
			RenderSystem.depthMask(true);
			RenderSystem.disableCull();
			RenderSystem.setShader(GameRenderer::getPositionColorShader);
			var b = Tesselator.getInstance().begin(VertexFormat.Mode.QUADS, DefaultVertexFormat.POSITION_COLOR);
			int n = 48;
			for (int i = 0; i < n; i++)
				for (int[] q : new int[][]{{i, 0}, {i + 1, 0}, {i + 1, 1}, {i, 1}}) {
					double g = q[0] * Math.PI * 2 / n;
					float d = q[1] == 0 ? dentro : fora;
					b.addVertex((float) Math.cos(g) * d, y, (float) Math.sin(g) * d).setColor(r, v, a, 0.92F);
				}
			BufferUploader.drawWithShader(b.buildOrThrow());
			RenderSystem.enableCull();
			RenderSystem.disableBlend();
			pilha.popMatrix();
			RenderSystem.applyModelViewMatrix();
		}

		@SubscribeEvent
		public static void espumaLonge(RenderLevelStageEvent event) {
			if (event.getStage() == RenderLevelStageEvent.Stage.AFTER_TRIPWIRE_BLOCKS && !CLIENTE.isEmpty()) {
				Vec3 olho = event.getCamera().getPosition();
				boolean mar = event.getCamera().getFluidInCamera() == FogType.NONE && olho.y > SaltoDoLeviata.SUPERFICIE;
				float borda = Minecraft.getInstance().options.getEffectiveRenderDistance() * 16;
				if (mar)
					anel(event, olho, Math.min(borda * 0.8F, 64), borda * 1.4F);
				verLonge(true);
				if (mar)
					anel(event, olho, borda * 1.4F, 6000);
			}
			else if (event.getStage() == RenderLevelStageEvent.Stage.AFTER_PARTICLES)
				verLonge(false);
		}

		private static void soltar(MultiBufferSource b) {                          // desenha o que ja estava na fila, com a neblina que vale agora
			if (b instanceof MultiBufferSource.BufferSource s)
				s.endBatch();
		}

		@SubscribeEvent(priority = EventPriority.LOWEST)
		public static void antes(RenderLivingEvent.Pre<?, ?> event) {
			Rota r = CLIENTE.get(event.getEntity().getId());
			if (r == null)
				return;
			if (!agora) {
				event.setCanceled(true);
				return;
			}
			Entity b = event.getEntity();
			Medida medida = MEDIDAS.get(BuiltInRegistries.ENTITY_TYPE.getKey(b.getType()).getPath().replace("leviatan", "leviata"));
			float tam = (float) (r.blocos * 16 / medida.base);
			Vec3 d = corpo(b, event.getPartialTick()).subtract(b.getPosition(event.getPartialTick()));
			event.getPoseStack().pushPose();
			event.getPoseStack().translate(d.x, d.y, d.z);
			event.getPoseStack().scale(tam, tam, tam);
			soltar(event.getMultiBufferSource());
			antes0 = RenderSystem.getShaderFogStart();
			antes1 = RenderSystem.getShaderFogEnd();
			RenderSystem.setShaderFogEnd(antes1 * neblina(Minecraft.getInstance().player));
			verLonge(true);
		}

		@SubscribeEvent
		public static void depois(RenderLivingEvent.Post<?, ?> event) {
			if (!CLIENTE.containsKey(event.getEntity().getId()))
				return;
			soltar(event.getMultiBufferSource());
			verLonge(false);
			RenderSystem.setShaderFogStart(antes0);
			RenderSystem.setShaderFogEnd(antes1);
			event.getPoseStack().popPose();
		}

		/** fora da agua, com ele por perto, o ar fica limpo: o salto acontece a 900 blocos */
		@SubscribeEvent
		public static void ar(ViewportEvent.RenderFog event) {
			if (CLIENTE.isEmpty() || event.getMode() != FogRenderer.FogMode.FOG_TERRAIN || event.getType() != FogType.NONE || Minecraft.getInstance().level == null)
				return;
			event.setNearPlaneDistance(Math.max(event.getNearPlaneDistance(), 1900));
			event.setFarPlaneDistance(Math.max(event.getFarPlaneDistance(), 3400));
			event.setCanceled(true);
		}
	}
}