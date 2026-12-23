package net.mcreator.talassofobiateste.mecanica;

import net.minecraft.client.resources.sounds.AbstractTickableSoundInstance;
import net.minecraft.client.resources.sounds.SoundInstance;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.math.Axis;

import net.mcreator.talassofobiateste.client.model.ModelTubaraoV3Morte;

import net.minecraft.client.Minecraft;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.renderer.LightTexture;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.culling.Frustum;
import net.minecraft.client.renderer.entity.EntityRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.core.registries.Registries;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.util.Mth;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.Marker;
import net.minecraft.world.entity.MobCategory;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.RotatedPillarBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.Vec3;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.ClientPlayerNetworkEvent;
import net.neoforged.neoforge.client.event.ClientTickEvent;
import net.neoforged.neoforge.client.event.EntityRenderersEvent;
import net.neoforged.neoforge.client.event.MovementInputUpdateEvent;
import net.neoforged.neoforge.client.event.RenderGuiEvent;
import net.neoforged.neoforge.client.event.RenderHandEvent;
import net.neoforged.neoforge.client.event.ViewportEvent;
import net.neoforged.neoforge.event.entity.living.LivingIncomingDamageEvent;
import net.neoforged.neoforge.event.server.ServerStartedEvent;
import net.neoforged.neoforge.event.tick.ServerTickEvent;
import net.neoforged.neoforge.network.PacketDistributor;
import net.neoforged.neoforge.registries.RegisterEvent;

/**
 * O tubarao palido pequeno, pendurado desde o comeco num guindaste no cais do outro lado do barco (a esquerda de quem olha para a porta). Sete minutos depois de a pessoa chegar na base,
 * a tela corta para fora e um igual a ele, gigante, sai da agua e o engole. Sobram o gancho e um pedaco de corda. Uma vez por mundo.
 * Ver agora (pode repetir): /talassofobia tubarao. Modelos: gerar_trofeus.py pendurado e tubarao_v3_morte. Conta do caminho: modelo/cena_isca.py.
 */
public class Isca extends Entity {
	public static final ResourceLocation ID = ResourceLocation.fromNamespaceAndPath("talassofobia_mundo", "tubarao_pendurado");
	public static final EntityType<Isca> TIPO = EntityType.Builder.<Isca>of(Isca::new, MobCategory.MISC).sized(2, 7).clientTrackingRange(12).updateInterval(20).fireImmune().build("tubarao_pendurado");
	private static final EntityDataAccessor<Boolean> LEVADO = SynchedEntityData.defineId(Isca.class, EntityDataSerializers.BOOLEAN);
	/** ponta do focinho dele; a corrente acaba no gancho, 7,3 blocos acima */
	static final Vec3 LUGAR = new Vec3(28.5, 326.7, -10.5);
	/** pe do guindaste; antes era 18, 2, bem na frente da porta */
	private static final int PX = 28, PZ = 4;
	/** cena, em ticks: FECHA = a boca se fecha com ele dentro */
	static final int FECHA = 65, DURA = 125;
	/** 7 minutos contados desde que alguem chegou na base; se a pessoa estiver longe na hora, acontece quando ela voltar */
	private static final int ESPERA = 7 * 60 * 20;

	public Isca(EntityType<Isca> tipo, Level mundo) {
		super(tipo, mundo);
		noPhysics = true;
		noCulling = true;
	}

	@EventBusSubscriber(bus = EventBusSubscriber.Bus.MOD)
	public static class Registro {
		@SubscribeEvent
		public static void registrar(RegisterEvent event) {
			event.register(Registries.ENTITY_TYPE, ID, () -> TIPO);
		}
	}

	/** o guindaste e o tubarao, uma vez por mundo; so ocupa lugar vazio, para nao apagar nada que a pessoa construiu. Mundo antigo: muda o guindaste de lugar. */
	static void pendurar(MinecraftServer s) {
		var d = Eventos.dados(s);
		if (d.estado.getBoolean("_guindaste2") || !d.estado.getBoolean("_base"))
			return;
		ServerLevel m = s.overworld();
		boolean antigo = d.estado.getBoolean("_guindaste");
		if (antigo)
			guindaste(18, 2, 13, (p, b) -> {
				BlockState tem = m.getBlockState(p);
				if (tem.is(b.getBlock()) || b.is(Blocks.WEATHERED_CUT_COPPER) && tem.is(Blocks.OXIDIZED_CUT_COPPER))
					m.setBlock(p, Blocks.AIR.defaultBlockState(), 3);
			});
		guindaste(PX, PZ, 15, (p, b) -> {
			if (m.getBlockState(p).isAir())
				m.setBlock(p, b, 3);
		});
		if (!antigo) {                                                           // no mundo antigo o tubarao ja existe: Hora.mostrar leva ele para o gancho novo
			Isca e = new Isca(TIPO, m);
			e.moveTo(LUGAR);
			m.getChunk(e.blockPosition());
			m.addFreshEntity(e);
		}
		d.estado.putBoolean("_guindaste", true);
		d.estado.putBoolean("_guindaste2", true);
		d.setDirty();
	}

	/** todas as pecas do guindaste com o pe em x, z e o braco deste tamanho para o norte */
	private static void guindaste(int x, int z, int braco, java.util.function.BiConsumer<BlockPos, BlockState> faz) {
		BlockState tronco = Blocks.STRIPPED_SPRUCE_LOG.defaultBlockState(), deitado = tronco.setValue(RotatedPillarBlock.AXIS, Direction.Axis.Z);
		for (int y = 321; y <= 340; y++)
			faz.accept(new BlockPos(x, y, z), tronco);
		for (int i = -braco; i <= 4; i++)
			faz.accept(new BlockPos(x, 341, z + i), deitado);
		for (int i = 0; i < 4; i++)                                               // mao-francesa
			faz.accept(new BlockPos(x, 340 - i, z - 4 + i), Blocks.SPRUCE_PLANKS.defaultBlockState());
		for (int y = 339; y <= 340; y++)                                          // contrapeso
			for (int i = 3; i <= 4; i++)
				faz.accept(new BlockPos(x, y, z + i), Blocks.WEATHERED_CUT_COPPER.defaultBlockState());
		for (int y = 340; y >= 334; y--)
			faz.accept(new BlockPos(x, y, z - braco), Blocks.CHAIN.defaultBlockState());
		faz.accept(new BlockPos(x, 342, z), Blocks.LANTERN.defaultBlockState());
	}
	/** separado da entidade: o jogo carrega esta classe cedo demais para criar o tipo dela */
	@EventBusSubscriber
	public static class Hora {
		private static final Map<UUID, Integer> VENDO = new HashMap<>();
		private static int cena = -1;

		static boolean comecar(ServerPlayer j) {
			if (cena >= 0 || j.level() != j.server.overworld() || !Engolir.naBase(j) || !Eventos.dados(j.server).estado.getBoolean("_guindaste"))
				return false;
			var d = Eventos.dados(j.server);
			d.estado.putBoolean("_isca", false);                                  // para o comando poder repetir
			mostrar(j.server);
			cena = 0;
			for (ServerPlayer p : j.serverLevel().players())
				if (Engolir.naBase(p) && !ocupado(p)) {
					p.closeContainer();
					VENDO.put(p.getUUID(), 0);
					PacketDistributor.sendToPlayer(p, new Final.Cena(5));
				}
			d.estado.putBoolean("_isca", true);                                   // ja vale: se o jogo fechar no meio, o gancho fica vazio
			d.setDirty();
			return true;
		}

		private static boolean ocupado(ServerPlayer j) {
			return !j.isAlive() || j.isSpectator() || Final.indo(j) || Ovo.Ataque.atacante(j) != null;
		}

		/** acerta o que esta no gancho com o que o mundo lembra */
		private static void mostrar(MinecraftServer s) {
			boolean levado = Eventos.dados(s).estado.getBoolean("_isca");
			for (var e : s.overworld().getEntities(TIPO, e -> true)) {
				if (e.position().distanceToSqr(LUGAR) > 0.1)                             // o guindaste mudou de lugar
					e.moveTo(LUGAR);
				e.getEntityData().set(LEVADO, levado);
			}
		}

		@SubscribeEvent
		public static void aCadaTick(ServerTickEvent.Post event) {
			MinecraftServer s = event.getServer();
			if (cena >= 0) {
				if (++cena == FECHA + 2)
					mostrar(s);
				if (cena > DURA + 5) {
					cena = -1;
					VENDO.clear();
				}
				return;
			}
			if (s.getTickCount() % 20 != 0)
				return;
			var d = Eventos.dados(s);
			if (!d.estado.getBoolean("_guindaste"))
				return;
			mostrar(s);
			if (d.estado.getBoolean("_isca"))
				return;
			int t = d.estado.getInt("_iscatempo");
			if (t > 0 || s.overworld().players().stream().anyMatch(Engolir::naBase)) {
				d.estado.putInt("_iscatempo", t += 20);
				d.setDirty();
			}
			if (t < ESPERA || !d.estado.getBoolean("_abertura"))                      // nao corta a fala do capitao
				return;
			for (ServerPlayer j : s.overworld().players())
				if (Engolir.naBase(j) && !j.isUnderWater() && !ocupado(j) && j.containerMenu == j.inventoryMenu && !j.getInventory().contains(p -> p.is(Ovo.ITEM))) {
					comecar(j);
					return;
				}
		}
		@SubscribeEvent
		public static void semDano(LivingIncomingDamageEvent event) {
			if (event.getEntity() instanceof ServerPlayer j && VENDO.containsKey(j.getUUID()))
				event.setCanceled(true);
		}

		@SubscribeEvent
		public static void abriu(ServerStartedEvent event) {
			cena = -1;
			VENDO.clear();
		}
	}

	// ------------------------------------------------------------ caminho do gigante (as mesmas contas de modelo/cena_isca.py)
	/** tick, altura e z do canto da boca, inclinacao (90 = de pe) e quanto a boca abre */
	private static final double[][] K = {{26, 252, -17.7, 90, 0}, {44, 289, -17.7, 90, 0.7}, {54, 308, -17.7, 90, 1}, {61, 317, -17.7, 91, 1}, {65, 319, -17.5, 92, 0}, {74, 313, -17.8, 94, 0}, {84, 294, -19, 99, 0}, {98, 264, -36, 118, 0}, {116, 222, -64, 145, 0}};
	static final float GIGANTE = 0.56F * 16;

	/** curva suave que passa por todos os pontos */
	static double[] caminho(double t) {
		int n = K.length, i = 0;
		t = Mth.clamp(t, K[0][0], K[n - 1][0]);
		while (i < n - 2 && t > K[i + 1][0])
			i++;
		double[] a = K[i], b = K[i + 1], r = new double[4];
		double h = b[0] - a[0], f = (t - a[0]) / h, f2 = f * f, f3 = f2 * f;
		for (int c = 1; c <= 4; c++) {
			double ma = i == 0 ? (b[c] - a[c]) / h : inclina(K[i - 1], a, b, c), mb = i == n - 2 ? (b[c] - a[c]) / h : inclina(a, b, K[i + 2], c);
			r[c - 1] = (2 * f3 - 3 * f2 + 1) * a[c] + (f3 - 2 * f2 + f) * h * ma + (3 * f2 - 2 * f3) * b[c] + (f3 - f2) * h * mb;
		}
		return r;
	}

	/** zero onde a curva muda de sentido: assim ela nunca passa do ponto */
	private static double inclina(double[] a, double[] b, double[] c, int k) {
		double p = (b[k] - a[k]) / (b[0] - a[0]), q = (c[k] - b[k]) / (c[0] - b[0]);
		return p * q <= 0 ? 0 : 2 * p * q / (p + q);
	}

	// ------------------------------------------------------------ tela
	@EventBusSubscriber(Dist.CLIENT)
	static class Tela {
		private static int t = -1;
		private static Marker camera;

		static void ligar(boolean sim) {
			Minecraft mc = Minecraft.getInstance();
			if (camera != null && mc.player != null)
				mc.setCameraEntity(mc.player);
			camera = null;
			t = -1;
			if (!sim || mc.level == null)
				return;
			t = 0;
			mc.setScreen(null);
			camera = new Marker(EntityType.MARKER, mc.level);
			olhar(0);
			mc.setCameraEntity(camera);
		}

		static float tempo(float parte) {
			return t < 0 ? -1 : t + parte;
		}

		private static void olhar(float treme) {
			var r = Minecraft.getInstance().level.random;
			camera.moveTo(-12, 325, -22, -72 + (float) r.nextGaussian() * treme, -6 + (float) r.nextGaussian() * treme);
		}

		@SubscribeEvent
		public static void aCadaTick(ClientTickEvent.Post event) {
			Minecraft mc = Minecraft.getInstance();
			if (t < 0 || mc.isPaused() || mc.level == null)
				return;
			t++;
			olhar(t < 36 ? 0 : 0.45F * Math.max(0, 1 - Math.abs(t - 60) / 34F));
			if (t == 14)
				som(SaltoDoLeviata.som("espreita"), 2, 0.7F);
			if (t == 42) {
				som(SaltoDoLeviata.som("leviatan_emerge"), 1, 1.35F);
				mc.getSoundManager().play(new Eco(SaltoDoLeviata.som("abismo_fundo"), 0.6F, 0.8F, 30));       // o ronco do mar que fica depois da mordida
			}
			if (t == 52)
				som(SaltoDoLeviata.som("tubarao_vivo"), 3, 0.5F);
			if (t == FECHA) {
				som(SoundEvents.EVOKER_FANGS_ATTACK, 2, 0.5F);
				som(SoundEvents.CHAIN_BREAK, 2, 0.6F);
				som(SoundEvents.LEASH_KNOT_BREAK, 2, 0.6F);
			}
			if (t == 82)
				som(SaltoDoLeviata.som("leviatan_queda"), 1, 1.3F);
			agua(mc);
			if (t >= DURA)
				ligar(false);
		}

		private static void som(SoundEvent s, float forca, float tom) {
			Minecraft.getInstance().getSoundManager().play(new Eco(s, 1 - 0.5F / forca, tom, 0));
		}

		/** som da cena: acompanha quem ouve, entao nao corta quando a vista volta para o jogador; dali em diante ele some aos poucos */
		private static class Eco extends AbstractTickableSoundInstance {
			private static final float SOME = 140;                                 // 7 segundos
			private final float cheio, sobe;
			private int idade, depois;

			Eco(SoundEvent s, float cheio, float tom, float sobe) {
				super(s, SoundSource.HOSTILE, SoundInstance.createUnseededRandom());
				this.cheio = cheio;
				this.sobe = sobe;
				pitch = tom;
				looping = sobe > 0;
				delay = 0;
				attenuation = SoundInstance.Attenuation.NONE;
				volume = sobe > 0 ? 0.01F : cheio;
				lugar();
			}

			private void lugar() {
				Vec3 olho = Minecraft.getInstance().gameRenderer.getMainCamera().getPosition(), p = olho.add(LUGAR.subtract(olho).normalize().scale(8));
				x = p.x;
				y = p.y;
				z = p.z;
			}

			@Override
			public void tick() {
				lugar();
				idade++;
				if (t < 0 || depois > 0)
					depois++;
				float resta = Math.max(0, 1 - depois / SOME);
				volume = cheio * (sobe > 0 ? Math.min(1, idade / sobe) : 1) * resta * resta;
				if (resta == 0)
					stop();
			}
		}

		private static void agua(Minecraft mc) {
			var r = mc.level.random;
			double y = SaltoDoLeviata.SUPERFICIE + 0.2, z = caminho(t)[1];
			int bolha = t > 20 && t < 46 ? 26 : 0, espuma = t == 46 || t == 80 ? 130 : t > 46 && t < 108 ? 13 : 0;
			for (int i = 0; i < bolha; i++) {                                      // a agua ferve antes de ele sair
				double a = r.nextDouble() * Math.PI * 2, raio = r.nextDouble() * 15;
				mc.level.addParticle(ParticleTypes.SPLASH, true, LUGAR.x + Math.cos(a) * raio, y, z + Math.sin(a) * raio, 0, 0.2, 0);
				mc.level.addParticle(ParticleTypes.CLOUD, true, LUGAR.x + Math.cos(a) * raio, y, z + Math.sin(a) * raio, 0, 0.04, 0);
			}
			double forca = espuma > 20 ? 1 : 0.55;
			for (int i = 0; i < espuma; i++) {
				double a = r.nextDouble() * Math.PI * 2, raio = 13.5 + r.nextDouble() * 5, fora = (0.1 + r.nextDouble() * 0.25) * forca;
				var p = mc.particleEngine.createParticle(RegistroDoSalto.ESPUMA, LUGAR.x + Math.cos(a) * raio, y, z + Math.sin(a) * raio, Math.cos(a) * fora, (0.25 + r.nextDouble() * 0.6) * forca, Math.sin(a) * fora);
				if (p instanceof Espuma e)
					e.menor(0.16F);
			}
			if (t > 54 && t < 90)
				for (int i = 0; i < 20; i++)                                       // escorre dele
					mc.level.addParticle(ParticleTypes.FALLING_WATER, true, LUGAR.x + r.nextGaussian() * 10, y + 4 + r.nextDouble() * 20, z + r.nextGaussian() * 9, 0, 0, 0);
		}

		@SubscribeEvent
		public static void abertura(ViewportEvent.ComputeFov event) {
			if (t >= 0)                                                            // o mesmo enquadramento para todo mundo
				event.setFOV(62);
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
			float a = tempo(event.getPartialTick().getGameTimeDeltaPartialTick(false)), escuro = Mth.clamp((a - DURA + 14) / 12, 0, 1);
			g.fill(0, 0, w, h, (int) (255 * escuro) << 24);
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

	// ------------------------------------------------------------ desenho
	@EventBusSubscriber(value = Dist.CLIENT, bus = EventBusSubscriber.Bus.MOD)
	public static class Desenho extends EntityRenderer<Isca> {
		private static final ModelLayerLocation CAMADA = new ModelLayerLocation(ResourceLocation.fromNamespaceAndPath("talassofobia_mundo", "tubarao_pendurado"), "main");      // sem usar ID: esta classe e carregada antes da hora de criar o tipo
		private static final ResourceLocation PELE = ResourceLocation.fromNamespaceAndPath("talassofobia_mundo", "textures/entity/tubarao_pendurado.png"), PELE_GIGANTE = ResourceLocation.fromNamespaceAndPath("talassofobia_teste", "textures/entities/tubarao_v3.png");
		private static final float PEQUENO = 0.34F;
		private final ModelTubaraoPendurado<Isca> preso;
		private final ModelPart gigante;

		@SubscribeEvent
		public static void camada(EntityRenderersEvent.RegisterLayerDefinitions event) {
			event.registerLayerDefinition(CAMADA, ModelTubaraoPendurado::createBodyLayer);
		}

		@SubscribeEvent
		public static void desenho(EntityRenderersEvent.RegisterRenderers event) {
			event.registerEntityRenderer(TIPO, Desenho::new);
		}

		private Desenho(EntityRendererProvider.Context c) {
			super(c);
			preso = new ModelTubaraoPendurado<>(c.bakeLayer(CAMADA));
			gigante = new ModelTubaraoV3Morte<Isca>(c.bakeLayer(ModelTubaraoV3Morte.LAYER_LOCATION)).tubarao;
		}

		@Override
		public boolean shouldRender(Isca e, Frustum f, double x, double y, double z) {
			return true;
		}

		@Override
		public void render(Isca e, float yaw, float parte, PoseStack p, MultiBufferSource b, int luz) {
			if (Engolir.Tela.sumiu())                                             // o Leviata levou a base inteira, com o guindaste
				return;
			float t = Tela.tempo(parte), a = e.tickCount + parte;
			boolean levado = t < 0 ? e.getEntityData().get(LEVADO) : t >= FECHA - 1;
			float bate = t < FECHA ? 0 : 16 * (float) Math.exp(-(t - FECHA) / 22);     // o gancho fica balancando depois do puxao
			float topo = 345 * PEQUENO / 16;
			p.pushPose();
			p.translate(0, topo, 0);
			p.mulPose(Axis.XP.rotationDegrees(1.6F * Mth.sin(a * 0.045F) + bate * Mth.sin(a * 0.35F)));
			p.mulPose(Axis.ZP.rotationDegrees(1.2F * Mth.sin(a * 0.037F + 1)));
			p.mulPose(Axis.YP.rotationDegrees(levado ? 0 : 14 * Mth.sin(a * 0.013F)));
			p.translate(0, -topo, 0);
			p.scale(PEQUENO, PEQUENO, PEQUENO);
			virar(p);
			var v = b.getBuffer(RenderType.entityCutoutNoCull(PELE));
			preso.gancho.render(p, v, luz, OverlayTexture.NO_OVERLAY);
			(levado ? preso.resto : preso.tubarao).render(p, v, luz, OverlayTexture.NO_OVERLAY);
			p.popPose();
			if (t > K[0][0] && t < K[K.length - 1][0])
				gigante(e, t, p, b);
			super.render(e, yaw, parte, p, b, luz);
		}

		private void gigante(Isca e, float t, PoseStack p, MultiBufferSource b) {
			double[] c = caminho(t);
			gigante.getAllParts().forEach(ModelPart::resetPose);
			ModelPart cabeca = gigante.getChild("cabeca");
			cabeca.xRot -= Math.toRadians(14 * c[3]);
			cabeca.getChild("mandibula").xRot += Math.toRadians(40 * c[3]);
			ModelPart osso = gigante;
			for (int i = 1; i <= 9; i++) {                                         // a cauda empurra
				osso = osso.getChild("corpo" + i);
				osso.yRot += Math.toRadians(0.9 * i) * Mth.sin(t * 0.3F - i * 0.55F);
			}
			p.pushPose();
			p.translate(0, c[0] - e.getY(), c[1] - e.getZ());
			p.mulPose(Axis.YP.rotationDegrees(180));
			p.mulPose(Axis.XP.rotationDegrees((float) c[2]));
			p.scale(GIGANTE, GIGANTE, GIGANTE);
			p.translate(0, -34 / 16F, 8 / 16F);
			virar(p);
			gigante.render(p, b.getBuffer(RenderType.entityCutoutNoCull(PELE_GIGANTE)), LightTexture.pack(4, 15), OverlayTexture.NO_OVERLAY);
			p.popPose();
		}

		/** do jeito do Blockbench (y para cima) para o do jogo */
		private static void virar(PoseStack p) {
			p.scale(-1, -1, 1);
			p.translate(0, -1.5F, 0);
		}

		@Override
		public ResourceLocation getTextureLocation(Isca e) {
			return PELE;
		}
	}

	// ------------------------------------------------------------ resto da entidade
	@Override
	public void tick() {
		super.tick();
		setDeltaMovement(Vec3.ZERO);
	}

	@Override
	public boolean shouldRenderAtSqrDistance(double d) {
		return d < 200 * 200;
	}

	@Override
	public boolean hurt(DamageSource d, float n) {
		return false;
	}

	@Override
	public boolean isPushedByFluid() {
		return false;
	}

	@Override
	protected void defineSynchedData(SynchedEntityData.Builder b) {
		b.define(LEVADO, false);
	}

	@Override
	protected void readAdditionalSaveData(CompoundTag t) {
	}

	@Override
	protected void addAdditionalSaveData(CompoundTag t) {
	}
}
