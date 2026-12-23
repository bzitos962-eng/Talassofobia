package net.mcreator.talassofobiateste.mecanica;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;

import net.minecraft.client.renderer.LightTexture;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.entity.EntityRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.resources.ResourceLocation;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.EntityRenderersEvent;

/** O ovo de ouro: escamas de ouro e uma luz quente que pulsa devagar, como um coracao. */
@EventBusSubscriber(value = Dist.CLIENT, bus = EventBusSubscriber.Bus.MOD)
public class OvoDesenho extends EntityRenderer<Ovo> {
	private static final ResourceLocation CASCA = ResourceLocation.fromNamespaceAndPath("talassofobia_mundo", "textures/entity/ovo_leviata.png"), BRILHO = ResourceLocation.fromNamespaceAndPath("talassofobia_mundo", "textures/entity/ovo_leviata_brilho.png");
	private static final int VOLTA = 28, ALTO = 18;
	private static final float ALTURA = 1.5F;

	@SubscribeEvent
	public static void desenho(EntityRenderersEvent.RegisterRenderers event) {
		event.registerEntityRenderer(Ovo.TIPO, OvoDesenho::new);
	}

	private OvoDesenho(EntityRendererProvider.Context c) {
		super(c);
	}

	@Override
	public void render(Ovo e, float yaw, float parte, PoseStack p, MultiBufferSource b, int luz) {
		float t = (e.tickCount + parte) % 50 / 50F;                              // duas batidas e uma pausa
		float bate = Math.max((float) Math.exp(-Math.pow((t - 0.15) / 0.07, 2)), 0.7F * (float) Math.exp(-Math.pow((t - 0.38) / 0.09, 2)));
		p.pushPose();
		p.scale(1 + 0.025F * bate, 1 + 0.01F * bate, 1 + 0.025F * bate);
		corpo(p, b.getBuffer(RenderType.entitySolid(CASCA)), LightTexture.pack(Math.max(11, LightTexture.block(luz)), LightTexture.sky(luz)), 255, 1);
		corpo(p, b.getBuffer(RenderType.eyes(BRILHO)), LightTexture.FULL_BRIGHT, (int) (60 + 150 * bate), 1.004F);
		p.popPose();
		super.render(e, yaw, parte, p, b, luz);
	}

	private static float raio(float a) {
		return 0.56F * (float) Math.sqrt(Math.max(0, 1 - (2 * a - 1) * (2 * a - 1))) * (1.13F - 0.30F * a);
	}

	private static void corpo(PoseStack p, VertexConsumer v, int luz, int cor, float mais) {
		for (int i = 0; i < ALTO; i++)
			for (int k = 0; k < VOLTA; k++)
				for (int[] q : new int[][]{{0, 0}, {0, 1}, {1, 1}, {1, 0}}) {
					float c = (i + q[0]) / (float) ALTO, a = (1 - (float) Math.cos(c * Math.PI)) / 2, u = (k + q[1]) / (float) VOLTA, r = raio(a);
					double g = (u - 0.5) * Math.PI * 2;
					float x = (float) Math.sin(g), z = (float) Math.cos(g), cima = (2 * a - 1), lado = (float) Math.sqrt(Math.max(0, 1 - cima * cima));
					v.addVertex(p.last(), x * r * mais, a * ALTURA * mais - 0.05F, z * r * mais).setColor(cor, cor, cor, 255).setUv(u, 1 - a).setOverlay(OverlayTexture.NO_OVERLAY).setLight(luz).setNormal(p.last(), x * lado, cima, z * lado);
				}
	}

	@Override
	public ResourceLocation getTextureLocation(Ovo e) {
		return CASCA;
	}
}