package net.mcreator.talassofobiateste.mecanica;

import org.joml.Matrix4f;
import org.joml.Quaternionf;
import org.joml.Vector3f;

import com.mojang.blaze3d.vertex.PoseStack;

import net.minecraft.client.renderer.LightTexture;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.entity.EntityRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.Mth;
import net.minecraft.world.phys.Vec3;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.EntityRenderersEvent;

/** Desenha o rosto virado para quem olha, com os olhos seguindo na hora e a cabeca vindo devagar atras. */
public class RostoDesenho extends EntityRenderer<Rosto> {
	private static final float ESCALA = 12;                                    // 116 pontos = 7,25 blocos; vezes 12 = 87 blocos de altura e uns 54 de largura, sem contar o cabelo
	/** centro dos olhos no modelo, impresso por gerar_rosto_v5.py */
	private static final double[][] OLHOS = {{14.62, 67.9, -12.75}, {-14.62, 67, -13.35}};
	private final Malha malha = new Malha("rosto_v5");

	public RostoDesenho(EntityRendererProvider.Context c) {
		super(c);
	}
	@EventBusSubscriber(value = Dist.CLIENT, bus = EventBusSubscriber.Bus.MOD)
	public static class Registro {
		@SubscribeEvent
		public static void desenho(EntityRenderersEvent.RegisterRenderers event) {
			event.registerEntityRenderer(Rosto.TIPO, RostoDesenho::new);
		}
	}

	private static java.util.function.BooleanSupplier sombra;

	/** com shader o jogo desenha tudo de novo para fazer as sombras; o rosto nao faz sombra, entao pula essa parte e fica mais leve */
	private static boolean naSombra() {
		if (sombra == null) {
			sombra = () -> false;
			try {
				Class<?> c = Class.forName("net.irisshaders.iris.api.v0.IrisApi");
				Object api = c.getMethod("getInstance").invoke(null);
				var m = c.getMethod("isRenderingShadowPass");
				sombra = () -> {
					try {
						return (boolean) m.invoke(api);
					} catch (ReflectiveOperationException x) {
						return false;
					}
				};
			} catch (ReflectiveOperationException | LinkageError x) {
				// sem o mod de shader: nao ha o que pular
			}
		}
		return sombra.getAsBoolean();
	}

	@Override
	public void render(Rosto r, float yaw, float parte, PoseStack p, MultiBufferSource b, int luz) {
		float forca = Mth.lerp(parte, r.forcaAntes, r.forca);
		if (forca <= 0.01F || naSombra())
			return;
		Quaternionf giro = new Quaternionf(r.giroAntes).slerp(r.giro, parte);
		Vec3 olho = entityRenderDispatcher.camera.getPosition();
		Vector3f para = new Quaternionf(giro).conjugate().transform(olho.subtract(r.getPosition(parte)).toVector3f().normalize());
		// "para" no espaco do rosto: +z = frente, +x e +y = lados
		float lado = Mth.clamp((float) Math.atan2(para.x, para.z), -0.6F, 0.6F), cima = Mth.clamp((float) Math.asin(Mth.clamp(para.y, -1, 1)), -0.5F, 0.5F);
		float t = r.pisca - parte, fecha = t > 0 || t < -7 ? 0 : 1 - Math.abs(t + 3.5F) / 3.5F;     // pisca em um terco de segundo
		float abre = Mth.lerp(parte, r.bocaAntes, r.boca);
		float desce = 26 * abre * abre * (3 - 2 * abre) + (abre > 0.9F ? Mth.sin((r.tickCount + parte) * 1.7F) * 0.25F : 0);
		Matrix4f[] ossos = {new Matrix4f(), new Matrix4f().translation(0, desce / 16, 0), null, null};
		Matrix4f vira = new Matrix4f().scaling(1, Math.max(0.04F, 1 - fecha), 1).rotateY(-lado).rotateX(-cima);   // no escuro, os olhos apagam e acendem
		for (int i = 0; i < 2; i++)
			ossos[2 + i] = Malha.emVolta(OLHOS[i][0], OLHOS[i][1], OLHOS[i][2], vira);		p.pushPose();
		p.translate(0, (1 - forca) * -5, 0);                                    // vem subindo do escuro
		p.mulPose(giro);
		p.scale(-ESCALA, -ESCALA, ESCALA);
		p.mulPose(new Quaternionf().rotationY((float) Math.PI));                 // a frente do modelo e -Z
		p.translate(0, 32 / 16F, 0);                                            // centro do rosto no lugar da entidade
		int cor = (int) (forca * 255) << 24 | (olho.y > SaltoDoLeviata.SUPERFICIE && r.getY() < SaltoDoLeviata.SUPERFICIE ? 0xFFFFFF : 0x93ABB0);     // palidez fria; mais claro quando visto atraves da superficie
		malha.desenhar(p.last(), b.getBuffer(forca > 0.99F ? malha.tinta : malha.tintaVidro), ossos, (r.tickCount + parte) * 0.045F, 1, LightTexture.FULL_BRIGHT, OverlayTexture.NO_OVERLAY, cor);		p.popPose();
	}

	@Override
	public ResourceLocation getTextureLocation(Rosto r) {
		return Fotografia.id("textures/entities/rosto_v5.png");
	}
}