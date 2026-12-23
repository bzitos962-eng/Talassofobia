package net.mcreator.talassofobiateste.mecanica;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.math.Axis;

import net.minecraft.client.model.HierarchicalModel;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.entity.EntityRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.Mth;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.EntityRenderersEvent;

/** Desenha os peixes pequenos (tres cores) e o arpao disparado. */
public class PeixeDesenho extends MobRenderer<Peixe, PeixeDesenho.Modelo> {
	private static final ModelLayerLocation PEIXE = new ModelLayerLocation(Peixe.ID, "main"), ARPAO = new ModelLayerLocation(id("arpao"), "main");
	private static final ResourceLocation[] CORES = {id("textures/entity/peixe_1.png"), id("textures/entity/peixe_2.png"), id("textures/entity/peixe_3.png")};

	private static ResourceLocation id(String n) {
		return ResourceLocation.fromNamespaceAndPath("talassofobia_mundo", n);
	}

	@EventBusSubscriber(value = Dist.CLIENT, bus = EventBusSubscriber.Bus.MOD)
	public static class Registro {
		@SubscribeEvent
		public static void camadas(EntityRenderersEvent.RegisterLayerDefinitions event) {
			event.registerLayerDefinition(PEIXE, ModelPeixe::createBodyLayer);
			event.registerLayerDefinition(ARPAO, ModelArpao::createBodyLayer);
		}

		@SubscribeEvent
		public static void desenhos(EntityRenderersEvent.RegisterRenderers event) {
			event.registerEntityRenderer(Peixe.TIPO, PeixeDesenho::new);
			event.registerEntityRenderer(Armas.Arpao.TIPO, DoArpao::new);
		}
	}

	static class Modelo extends HierarchicalModel<Peixe> {
		private final ModelPart raiz, corpo, rabo;

		Modelo(ModelPart raiz) {
			this.raiz = raiz;
			corpo = raiz.getChild("cardume").getChild("peixe1");
			rabo = corpo.getChild("rabo1");
		}

		@Override
		public ModelPart root() {
			return raiz;
		}

		@Override
		public void setupAnim(Peixe p, float passo, float forca, float idade, float cabeca, float inclina) {
			float t = idade * (p.isInWater() ? 0.55F : 1.3F) + p.getId();
			corpo.yRot = Mth.sin(t) * 0.12F;
			rabo.yRot = Mth.sin(t - 0.9F) * 0.42F;
		}
	}

	public PeixeDesenho(EntityRendererProvider.Context c) {
		super(c, new Modelo(c.bakeLayer(PEIXE)), 0);
	}

	@Override
	protected void setupRotations(Peixe p, PoseStack q, float idade, float corpo, float parte, float escala) {
		super.setupRotations(p, q, idade, corpo, parte, escala);
		if (!p.isInWater()) {                                                  // fora da agua, deitado e se debatendo
			q.translate(0.2F, 0.1F, 0);
			q.mulPose(Axis.ZP.rotationDegrees(90));
		}
	}

	@Override
	protected void scale(Peixe p, PoseStack q, float parte) {
		q.scale(p.tamanho(), p.tamanho(), p.tamanho());
	}

	@Override
	public ResourceLocation getTextureLocation(Peixe p) {
		return CORES[Math.floorMod(p.cor(), 3)];
	}

	private static class DoArpao extends EntityRenderer<Armas.Arpao> {
		private static final ResourceLocation TEXTURA = id("textures/entity/arpao.png");
		private final ModelPart modelo;

		DoArpao(EntityRendererProvider.Context c) {
			super(c);
			modelo = c.bakeLayer(ARPAO);
		}

		@Override
		public void render(Armas.Arpao a, float yaw, float parte, PoseStack p, MultiBufferSource b, int luz) {
			p.pushPose();
			p.mulPose(Axis.YP.rotationDegrees(Mth.lerp(parte, a.yRotO, a.getYRot()) + 180));
			p.mulPose(Axis.XP.rotationDegrees(Mth.lerp(parte, a.xRotO, a.getXRot())));
			p.scale(-1, -1, 1);
			p.translate(0, -20 / 16F, 0);                                      // meio do modelo no meio da entidade; ponta = -Z
			modelo.render(p, b.getBuffer(RenderType.entityCutoutNoCull(TEXTURA)), luz, OverlayTexture.NO_OVERLAY);
			p.popPose();
			super.render(a, yaw, parte, p, b, luz);
		}

		@Override
		public ResourceLocation getTextureLocation(Armas.Arpao a) {
			return TEXTURA;
		}
	}
}