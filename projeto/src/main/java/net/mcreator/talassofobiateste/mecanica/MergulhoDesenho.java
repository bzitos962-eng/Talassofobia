package net.mcreator.talassofobiateste.mecanica;

import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.vertex.PoseStack;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.model.HierarchicalModel;
import net.minecraft.client.model.PlayerModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.player.AbstractClientPlayer;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.entity.EntityRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.RenderLayerParent;
import net.minecraft.client.renderer.entity.layers.RenderLayer;
import net.minecraft.client.renderer.entity.player.PlayerRenderer;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.AnimationState;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.player.Player;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.EntityRenderersEvent;
import net.neoforged.neoforge.client.event.RegisterGuiLayersEvent;
import net.neoforged.neoforge.client.gui.VanillaGuiLayers;

/** Mascara e tanques no corpo, borda da mascara e mostrador de ar na tela, e o mergulhador 017. */
@EventBusSubscriber(value = Dist.CLIENT, bus = EventBusSubscriber.Bus.MOD)
public class MergulhoDesenho {
	private static ResourceLocation id(String n) {
		return ResourceLocation.fromNamespaceAndPath("talassofobia_mundo", n);
	}

	@SubscribeEvent
	public static void camadas(EntityRenderersEvent.RegisterLayerDefinitions event) {
		event.registerLayerDefinition(ModelMascaraMergulho.LAYER_LOCATION, ModelMascaraMergulho::createBodyLayer);
		event.registerLayerDefinition(ModelTanquesOxigenio.LAYER_LOCATION, ModelTanquesOxigenio::createBodyLayer);
		event.registerLayerDefinition(ModelMergulhadorV2.LAYER_LOCATION, ModelMergulhadorV2::createBodyLayer);
	}

	@SubscribeEvent
	public static void desenhos(EntityRenderersEvent.RegisterRenderers event) {
		event.registerEntityRenderer(Mergulhador.TIPO, Dele::new);
	}

	@SubscribeEvent
	public static void noCorpo(EntityRenderersEvent.AddLayers event) {
		for (var pele : event.getSkins())
			if (event.getSkin(pele) instanceof PlayerRenderer r)
				r.addLayer(new Vestido(r, event.getEntityModels().bakeLayer(ModelMascaraMergulho.LAYER_LOCATION).getChild("Head"), event.getEntityModels().bakeLayer(ModelTanquesOxigenio.LAYER_LOCATION).getChild("Body")));
	}

	private static class Vestido extends RenderLayer<AbstractClientPlayer, PlayerModel<AbstractClientPlayer>> {
		private static final RenderType MASCARA = RenderType.entityCutoutNoCull(id("textures/entity/mascara_mergulho.png")), TANQUES = RenderType.entityCutoutNoCull(id("textures/entity/tanques_oxigenio.png"));
		private final ModelPart mascara, tanques;

		Vestido(RenderLayerParent<AbstractClientPlayer, PlayerModel<AbstractClientPlayer>> r, ModelPart mascara, ModelPart tanques) {
			super(r);
			this.mascara = mascara;
			this.tanques = tanques;
		}

		@Override
		public void render(PoseStack p, MultiBufferSource b, int luz, AbstractClientPlayer j, float passo, float forca, float parte, float idade, float giro, float inclina) {
			if (j.isInvisible())
				return;
			if (j.getItemBySlot(EquipmentSlot.HEAD).is(Mergulho.MASCARA)) {
				mascara.copyFrom(getParentModel().head);
				mascara.render(p, b.getBuffer(MASCARA), luz, OverlayTexture.NO_OVERLAY);
			}
			if (j.getItemBySlot(EquipmentSlot.CHEST).is(Mergulho.TANQUES)) {
				tanques.copyFrom(getParentModel().body);
				tanques.render(p, b.getBuffer(TANQUES), luz, OverlayTexture.NO_OVERLAY);
			}
		}
	}

	@SubscribeEvent
	public static void tela(RegisterGuiLayersEvent event) {
		event.registerBelow(VanillaGuiLayers.CROSSHAIR, id("mascara"), (g, t) -> borda(g));
		event.registerAbove(VanillaGuiLayers.HOTBAR, id("ar"), (g, t) -> ar(g));
	}

	private static void borda(GuiGraphics g) {
		var mc = Minecraft.getInstance();
		if (mc.player == null || !mc.options.getCameraType().isFirstPerson() || !mc.player.getItemBySlot(EquipmentSlot.HEAD).is(Mergulho.MASCARA) || mc.player.isScoping())
			return;
		RenderSystem.enableBlend();
		RenderSystem.defaultBlendFunc();
		g.blit(id("textures/gui/mascara.png"), 0, 0, -90, 0, 0, g.guiWidth(), g.guiHeight(), g.guiWidth(), g.guiHeight());
		RenderSystem.disableBlend();
	}

	/** mostrador ao lado da barra de itens: quanto ar ainda tem */
	private static void ar(GuiGraphics g) {
		var mc = Minecraft.getInstance();
		if (mc.options.hideGui || !(mc.getCameraEntity() instanceof Player j) || !j.getItemBySlot(EquipmentSlot.CHEST).is(Mergulho.TANQUES))
			return;
		int ar = Mergulho.ar(j.getItemBySlot(EquipmentSlot.CHEST));
		if (!j.isUnderWater() && ar >= Mergulho.CHEIO)
			return;
		int x = g.guiWidth() / 2 + 98, y = g.guiHeight() - 20, larg = 52;
		boolean pouco = ar <= 60;
		int cor = pouco && j.tickCount / 8 % 2 == 0 ? 0xFFFFFFFF : pouco ? 0xFFE84F3A : 0xFF4FC3E8;
		g.fill(x, y, x + larg + 4, y + 17, 0xA0080C10);
		g.fill(x + 2, y + 11, x + 2 + larg, y + 15, 0xFF14202A);
		g.fill(x + 2, y + 11, x + 2 + larg * ar / Mergulho.CHEIO, y + 15, cor);
		g.drawString(mc.font, "O2 " + Mergulho.hora(ar), x + 3, y + 2, cor);
	}

	/** o mergulhador, sempre na pose sentado */
	private static class Dele extends EntityRenderer<Mergulhador> {
		private static final ResourceLocation TEXTURA = id("textures/entity/mergulhador_v2.png");
		private final Corpo corpo;
		private final AnimationState sentado = new AnimationState();

		private static class Corpo extends HierarchicalModel<Mergulhador> {
			private final ModelPart raiz;

			Corpo(ModelPart raiz) {
				this.raiz = raiz;
			}

			@Override
			public ModelPart root() {
				return raiz;
			}

			@Override
			public void setupAnim(Mergulhador b, float passo, float forca, float idade, float giro, float inclina) {
			}

			void pose(AnimationState a, float idade) {
				raiz.getAllParts().forEach(ModelPart::resetPose);
				animate(a, MergulhadorV2Animation.sentado, idade);
			}
		}

		Dele(EntityRendererProvider.Context c) {
			super(c);
			corpo = new Corpo(c.bakeLayer(ModelMergulhadorV2.LAYER_LOCATION));
			sentado.start(0);
		}

		@Override
		public void render(Mergulhador m, float yaw, float parte, PoseStack p, MultiBufferSource b, int luz) {
			p.pushPose();
			p.mulPose(com.mojang.math.Axis.YP.rotationDegrees(180 - yaw));
			p.scale(-1, -1, 1);
			p.translate(0, -1.5F, 0);
			corpo.pose(sentado, m.tickCount + parte);
			corpo.renderToBuffer(p, b.getBuffer(RenderType.entityCutoutNoCull(TEXTURA)), luz, OverlayTexture.NO_OVERLAY, -1);
			p.popPose();
			super.render(m, yaw, parte, p, b, luz);
		}

		@Override
		public ResourceLocation getTextureLocation(Mergulhador m) {
			return TEXTURA;
		}
	}
}