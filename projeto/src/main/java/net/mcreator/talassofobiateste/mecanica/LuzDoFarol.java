package net.mcreator.talassofobiateste.mecanica;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.mojang.math.Axis;

import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.Sheets;
import net.minecraft.client.renderer.blockentity.BlockEntityRenderer;
import net.minecraft.client.resources.model.ModelResourceLocation;
import net.minecraft.core.BlockPos;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.Mth;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.EntityBlock;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.EntityRenderersEvent;
import net.neoforged.neoforge.client.event.ModelEvent;
import net.neoforged.neoforge.event.BuildCreativeModeTabContentsEvent;
import net.neoforged.neoforge.registries.RegisterEvent;

/**
 * A lampada do alto do farol: a lente gira e dois fachos opostos varrem o mar, passando por cima da base. Modelo: modelo/gerar_farol_luz.py.
 * Os fachos sao so desenho: o Minecraft nao tem luz que anda, entao eles nao clareiam os blocos onde batem.
 */
public class LuzDoFarol extends Block implements EntityBlock {
	private static final ResourceLocation ID = ResourceLocation.fromNamespaceAndPath("talassofobia_mundo", "luz_farol");
	/** ticks de uma volta inteira; como sao dois fachos, um passa a cada metade disso */
	private static final int VOLTA = 280;
	/** meio do farol e altura do piso da varanda (ver Cidade.abrirVaranda) */
	private static final BlockPos LUGAR = new BlockPos(20, 348, 112);
	public static Block BLOCO;
	public static BlockEntityType<Lampada> TIPO;

	private LuzDoFarol(BlockBehaviour.Properties p) {
		super(p);
	}

	@Override
	public BlockEntity newBlockEntity(BlockPos p, BlockState e) {
		return new Lampada(p, e);
	}

	public static class Lampada extends BlockEntity {
		Lampada(BlockPos p, BlockState e) {
			super(TIPO, p, e);
		}
	}

	@EventBusSubscriber(bus = EventBusSubscriber.Bus.MOD)
	public static class Registro {
		@SubscribeEvent
		public static void registrar(RegisterEvent event) {
			event.register(Registries.BLOCK, ID, () -> BLOCO = new LuzDoFarol(BlockBehaviour.Properties.of().strength(-1, 3600000).noLootTable().sound(SoundType.METAL).noOcclusion().lightLevel(e -> 15)));
			event.register(Registries.ITEM, ID, () -> new BlockItem(BLOCO, new Item.Properties()));
			event.register(Registries.BLOCK_ENTITY_TYPE, ID, () -> TIPO = BlockEntityType.Builder.of(Lampada::new, BLOCO).build(null));
		}

		@SubscribeEvent
		public static void aba(BuildCreativeModeTabContentsEvent event) {
			if (event.getTabKey() == CreativeModeTabs.FUNCTIONAL_BLOCKS)
				event.accept(BLOCO);
		}
	}

	/** tira o farol comum do jogo e as lanternas em volta e poe a lampada; uma vez por mundo, depois de Papel.espalhar (que refaz o alto do farol) */
	static void instalar(MinecraftServer s) {
		var d = Eventos.dados(s);
		if (d.estado.getBoolean("_cidade") && !d.estado.getBoolean("_vidrofarol")) {      // o vidro tinha um vao sobrando no sul; a saida da escada e a do leste
			ServerLevel m = s.overworld();
			for (int y = -1; y <= 0; y++) {
				BlockPos p = LUGAR.offset(0, y, 5);
				m.getChunk(p);
				if (m.getBlockState(p).isAir())
					m.setBlock(p, Blocks.GLASS.defaultBlockState(), 3);
			}
			d.estado.putBoolean("_vidrofarol", true);
			d.setDirty();
		}
		if (d.estado.getBoolean("_luzfarol") || !d.estado.getBoolean("_cidade"))
			return;
		ServerLevel m = s.overworld();
		m.getChunk(LUGAR);
		for (BlockPos p : BlockPos.betweenClosed(LUGAR.offset(-1, 0, -1), LUGAR.offset(1, 0, 1)))
			if (m.getBlockState(p).is(Blocks.SEA_LANTERN) || m.getBlockState(p).is(Blocks.BEACON))
				m.setBlock(p, Blocks.AIR.defaultBlockState(), 3);
		m.setBlock(LUGAR, BLOCO.defaultBlockState(), 3);
		m.setBlock(LUGAR.above(5), Blocks.WEATHERED_CUT_COPPER.defaultBlockState(), 3);       // fecha o furo por onde subia o raio de luz
		for (int k = 6; k <= 9; k++)
			m.setBlock(LUGAR.above(k), Blocks.RED_CONCRETE.defaultBlockState(), 3);
		m.setBlock(LUGAR.above(10), Blocks.LIGHTNING_ROD.defaultBlockState(), 3);
		d.estado.putBoolean("_luzfarol", true);
		d.setDirty();
	}

	// ------------------------------------------------------------ desenho
	@EventBusSubscriber(value = Dist.CLIENT, bus = EventBusSubscriber.Bus.MOD)
	public static class Desenho implements BlockEntityRenderer<Lampada> {
		private static final ModelResourceLocation LENTE = ModelResourceLocation.standalone(ResourceLocation.fromNamespaceAndPath("talassofobia_mundo", "block/farol_lente"));
		private static final float MAIOR = 1.5F, MEIO = 1 + 14.5F / 16 * MAIOR;       // altura do meio do vidro acima do bloco
		private static final int LONGE = 230, PARTES = 16, GOMOS = 28;
		private static final double DESCE = Math.toRadians(4.5);                      // os fachos apontam um pouco para baixo
		private static final int R = 255, G = 228, B = 168;

		@SubscribeEvent
		public static void modelo(ModelEvent.RegisterAdditional event) {
			event.register(LENTE);
		}

		@SubscribeEvent
		public static void desenho(EntityRenderersEvent.RegisterRenderers event) {
			event.registerBlockEntityRenderer(TIPO, c -> new Desenho());
		}

		@Override
		public void render(Lampada e, float parte, PoseStack p, MultiBufferSource b, int luz, int por) {
			Minecraft mc = Minecraft.getInstance();
			float giro = (e.getLevel().getGameTime() % VOLTA + parte) / VOLTA * Mth.TWO_PI;
			p.pushPose();
			p.translate(0.5, 1, 0.5);
			p.mulPose(Axis.YP.rotation(giro));
			p.scale(MAIOR, MAIOR, MAIOR);
			p.translate(-0.5, 0, -0.5);
			mc.getBlockRenderer().getModelRenderer().renderModel(p.last(), b.getBuffer(Sheets.cutoutBlockSheet()), e.getBlockState(), mc.getModelManager().getModel(LENTE), 1, 1, 1, luz, por);
			p.popPose();

			float sol = Mth.clamp(1 - (Mth.cos(e.getLevel().getTimeOfDay(parte) * Mth.TWO_PI) * 2 + 0.25F), 0, 1);      // 0 de dia, 1 de noite
			float forca = 0.35F + 0.65F * sol;
			p.pushPose();
			p.translate(0.5, MEIO, 0.5);
			var camera = mc.gameRenderer.getMainCamera();
			Vec3 olho = camera.getPosition().subtract(Vec3.atLowerCornerOf(e.getBlockPos()).add(0.5, MEIO, 0.5));
			VertexConsumer v = b.getBuffer(RenderType.dragonRays());
			double clarao = 0;
			for (int lado = -1; lado <= 1; lado += 2) {
				Vec3 d = new Vec3(Math.sin(giro) * lado * Math.cos(DESCE), -Math.sin(DESCE), Math.cos(giro) * lado * Math.cos(DESCE));
				facho(p, v, olho, d, 1, 0.13F * forca);
				facho(p, v, olho, d, 0.45, 0.17F * forca);
				clarao = Math.max(clarao, Math.pow(Math.max(0, d.dot(olho.normalize())), 90));       // o facho virado para quem olha
			}
			double perto = olho.length();
			Vec3 c = olho.scale(Math.min(7, perto * 0.3) / Math.max(0.01, perto));                 // na frente do vidro, para nao ser cortado por ele
			Vec3 x = new Vec3(camera.getLeftVector()), y = new Vec3(camera.getUpVector());
			disco(p, v, c, x, y, 2.6, 0.5F * forca);
			disco(p, v, c, x, y, 5 + Math.min(16, perto * 0.13) * clarao, (float) (0.12 + 0.75 * clarao) * forca);
			p.popPose();
		}

		/** fita sempre virada para a camera, clara no meio e sumindo nas bordas e no fim: de qualquer lado parece um cone de luz */
		private static void facho(PoseStack p, VertexConsumer v, Vec3 olho, Vec3 d, double grosso, float forca) {
			Vec3 meio0 = null, lado0 = null;
			int a0 = 0;
			for (int i = 0; i <= PARTES; i++) {
				double u = i / (double) PARTES, longe = 2 + LONGE * u * u;
				Vec3 meio = d.scale(longe), lado = d.cross(meio.subtract(olho));
				lado = (lado.lengthSqr() < 1e-6 ? new Vec3(0, 1, 0) : lado.normalize()).scale((1.8 + longe * 0.085) * grosso);
				int a = (int) (255 * forca * Math.pow(1 - u, 1.3));
				if (i > 0)
					for (int s = -1; s <= 1; s += 2) {
						Vec3 fora0 = meio0.add(lado0.scale(s)), fora = meio.add(lado.scale(s));
						dois(p, v, meio0, a0, fora0, 0, fora, 0);
						dois(p, v, meio0, a0, fora, 0, meio, a);
					}
				meio0 = meio;
				lado0 = lado;
				a0 = a;
			}
		}

		private static void disco(PoseStack p, VertexConsumer v, Vec3 c, Vec3 x, Vec3 y, double raio, float forca) {
			int a = Math.min(255, (int) (255 * forca));
			for (int i = 0; i < GOMOS; i++) {
				double g = Math.PI * 2 * i / GOMOS, h = Math.PI * 2 * (i + 1) / GOMOS;
				Vec3 q = c.add(x.scale(Math.cos(g) * raio)).add(y.scale(Math.sin(g) * raio)), r = c.add(x.scale(Math.cos(h) * raio)).add(y.scale(Math.sin(h) * raio));
				dois(p, v, c, a, q, 0, r, 0);
			}
		}

		/** o jogo so desenha um lado do triangulo; aqui vale para os dois */
		private static void dois(PoseStack p, VertexConsumer v, Vec3 a, int fa, Vec3 b, int fb, Vec3 c, int fc) {
			ponto(p, v, a, fa);
			ponto(p, v, b, fb);
			ponto(p, v, c, fc);
			ponto(p, v, a, fa);
			ponto(p, v, c, fc);
			ponto(p, v, b, fb);
		}

		private static void ponto(PoseStack p, VertexConsumer v, Vec3 q, int forca) {
			v.addVertex(p.last(), (float) q.x, (float) q.y, (float) q.z).setColor(R, G, B, forca);
		}

		@Override
		public boolean shouldRenderOffScreen(Lampada e) {
			return true;
		}

		@Override
		public int getViewDistance() {
			return 1024;
		}

		@Override
		public AABB getRenderBoundingBox(Lampada e) {
			return AABB.INFINITE;
		}
	}
}
