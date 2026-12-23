package net.mcreator.talassofobiateste.mecanica;

import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.math.Axis;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.renderer.LightTexture;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.entity.EntityRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.EntityRenderersEvent;

/** O papel do Carlos deitado no lugar e a tela de leitura. */
@EventBusSubscriber(value = Dist.CLIENT, bus = EventBusSubscriber.Bus.MOD)
public class PapelDesenho {
	private static ResourceLocation pagina(int n) {
		return ResourceLocation.fromNamespaceAndPath("talassofobia_mundo", "textures/gui/papel_" + n + ".png");
	}

	@SubscribeEvent
	public static void desenho(EntityRenderersEvent.RegisterRenderers event) {
		event.registerEntityRenderer(Papel.TIPO, Deitado::new);
	}

	private static class Deitado extends EntityRenderer<Papel> {
		Deitado(EntityRendererProvider.Context c) {
			super(c);
		}

		@Override
		public void render(Papel e, float yaw, float parte, PoseStack p, MultiBufferSource b, int luz) {
			p.pushPose();
			p.translate(0, e.inclinado() ? 0.12 : 0.02, 0);
			p.mulPose(Axis.YP.rotationDegrees(-e.getYRot()));                       // +z = para onde a pessoa le
			p.mulPose(Axis.XP.rotationDegrees(e.inclinado() ? 22.5F : 0));
			luz = LightTexture.pack(Math.max(9, LightTexture.block(luz)), LightTexture.sky(luz));   // claro o bastante para ser achado no escuro
			var v = b.getBuffer(RenderType.entityCutoutNoCull(getTextureLocation(e)));
			float[][] cantos = {{-1, 1, 0, 1}, {1, 1, 1, 1}, {1, -1, 1, 0}, {-1, -1, 0, 0}};
			for (float[] c : cantos)
				v.addVertex(p.last(), c[0] * 0.27F, 0, c[1] * 0.36F).setColor(-1).setUv(c[2], c[3]).setOverlay(OverlayTexture.NO_OVERLAY).setLight(luz).setNormal(p.last(), 0, 1, 0);
			p.popPose();
			super.render(e, yaw, parte, p, b, luz);
		}

		@Override
		public ResourceLocation getTextureLocation(Papel e) {
			return pagina(e.numero());
		}
	}

	static void abrir(int n) {
		Minecraft.getInstance().setScreen(new Leitura(n));
	}

	private static class Leitura extends Screen {
		private final int n;

		Leitura(int n) {
			super(Component.translatable("papel.talassofobia.nome", n));
			this.n = n;
		}

		@Override
		public void render(GuiGraphics g, int mx, int my, float parte) {
			super.render(g, mx, my, parte);
			boolean mao = minecraft.getLanguageManager().getSelected().startsWith("pt");      // a letra do Carlos so existe em portugues
			int h = Math.round(height * 0.94F), w = Math.round(h * 512F / 680F), x = (width - w) / 2, y = (height - h) / 2;
			RenderSystem.enableBlend();
			g.blit(pagina(mao ? n : 0), x, y, w, h, 0, 0, 512, 680, 512, 680);
			if (!mao)
				g.drawWordWrap(font, Component.translatable("papel.talassofobia." + n), x + w / 9, y + h / 10, w * 7 / 9, 0xFF1E2440);
		}

		@Override
		public boolean mouseClicked(double x, double y, int b) {
			onClose();
			return true;
		}

		@Override
		public boolean isPauseScreen() {
			return false;
		}
	}
}