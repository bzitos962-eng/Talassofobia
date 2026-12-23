package net.mcreator.talassofobiateste.mecanica;

import java.util.function.BiFunction;

import org.joml.Matrix4f;
import org.joml.Vector3f;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;

import net.mcreator.talassofobiateste.client.model.ModelLeviatanV6Animado;
import net.mcreator.talassofobiateste.client.model.animations.LeviatanV6AnimadoAnimation;
import net.mcreator.talassofobiateste.entity.LeviatanEntity;
import net.mcreator.talassofobiateste.init.TalassofobiaTesteModEntities;

import net.minecraft.client.animation.AnimationDefinition;
import net.minecraft.client.animation.KeyframeAnimations;
import net.minecraft.client.model.EntityModel;
import net.minecraft.client.model.HierarchicalModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.renderer.LightTexture;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.AnimationState;
import net.minecraft.world.entity.Pose;
import net.minecraft.world.entity.Mob;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.EventPriority;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.EntityRenderersEvent;

/** Leviata, lulas e agua-viva desenhados com malha lisa. Entra no lugar do desenho que o MCreator gera, que fica como estava. */
@EventBusSubscriber(value = Dist.CLIENT, bus = EventBusSubscriber.Bus.MOD)
public class BichosLisos {
	@SubscribeEvent(priority = EventPriority.LOWEST)
	public static void registrar(EntityRenderersEvent.RegisterRenderers event) {
		event.registerEntityRenderer(TalassofobiaTesteModEntities.LEVIATAN.get(), c -> {
			Malha corpo = new Malha("leviatan_v7");
			return new Desenho<>(c, corpo, "leviatan_v7", false, 0, leviata(c, corpo.ossos));
		});
		event.registerEntityRenderer(TalassofobiaTesteModEntities.LULA.get(), c -> new Desenho<>(c, "lula_v3", false, 0.05F, (l, t) -> lula(t * 0.05F)));
		event.registerEntityRenderer(TalassofobiaTesteModEntities.LULA_GIGANTE.get(), c -> new Desenho<>(c, "lula_gigante_v2", false, 0.036F, (l, t) -> lula(t * 0.036F)));
		event.registerEntityRenderer(TalassofobiaTesteModEntities.AGUA_VIVA.get(), c -> new Desenho<>(c, "agua_viva_v2", true, 0.04F, (l, t) -> aguaViva(t * 0.045F)));
	}

	/** aperta rapido e solta devagar; de 0 a 1 */
	private static float pulso(float fase) {
		float p = fase / Mth.TWO_PI - Mth.floor(fase / Mth.TWO_PI);
		float s = p < 0.32F ? Mth.sin(p / 0.32F * Mth.HALF_PI) : Mth.cos((p - 0.32F) / 0.68F * Mth.HALF_PI);
		return s * s;
	}

	private static Matrix4f[] lula(float fase) {
		float a = 1.02F - 0.07F * pulso(fase);
		return new Matrix4f[]{new Matrix4f(), Malha.emVolta(0, 60, 0, new Matrix4f().scaling(a, a, 1))};
	}

	private static Matrix4f[] aguaViva(float fase) {
		float p = pulso(fase), r = 1.03F - 0.14F * p, e = 0.98F + 0.1F * p;
		Vector3f cima = new Vector3f(0, -Mth.sin(0.4887F), -Mth.cos(0.4887F));      // para onde aponta o topo do sino (INC em gerar_agua_viva_v2.py)
		Matrix4f m = new Matrix4f().rotationTowards(cima, new Vector3f(1, 0, 0)).scale(r, r, e).mul(new Matrix4f().rotationTowards(cima, new Vector3f(1, 0, 0)).transpose());
		return new Matrix4f[]{new Matrix4f(), Malha.emVolta(0, 60, 0, m)};
	}

	/** nadando usa Nado.java; o salto e o ataque continuam sendo os do esqueleto da versao 6 */
	private static BiFunction<LeviatanEntity, Float, Matrix4f[]> leviata(EntityRendererProvider.Context c, String[] nomes) {
		ModelPart raiz = c.bakeLayer(ModelLeviatanV6Animado.LAYER_LOCATION);
		HierarchicalModel<LeviatanEntity> anima = new HierarchicalModel<>() {
			private final Vector3f conta = new Vector3f();

			@Override
			public ModelPart root() {
				return raiz;
			}

			@Override
			public void setupAnim(LeviatanEntity l, float a, float b, float tempo, float d, float f) {
				raiz.getAllParts().forEach(ModelPart::resetPose);
				mexer(l.animationState0, LeviatanV6AnimadoAnimation.nado, tempo, 0.24F, 0.6F);              // menos curva: ele e comprido demais para se dobrar tanto
				mexer(l.animationState1, LeviatanV6AnimadoAnimation.salto, tempo, EfeitosDoSalto.RITMO, 1);
				if (l.getPose() == Pose.ROARING) {                                                  // ataque: boca escancarada
					float abre = Engolir.boca(tempo * EfeitosDoSalto.RITMO);
					raiz.getChild("leviatan").getChild("cabeca").xRot -= 0.45F * abre;
					raiz.getChild("leviatan").getChild("cabeca").getChild("mandibula").xRot += 1.05F * abre;
				}
			}

			private void mexer(AnimationState s, AnimationDefinition qual, float tempo, float ritmo, float forca) {
				s.updateTime(tempo, ritmo);
				s.ifStarted(q -> KeyframeAnimations.animate(this, qual, q.getAccumulatedTime(), forca, conta));
			}
		};
		Malha.Esqueleto e = new Malha.Esqueleto(raiz, nomes);
		return (l, t) -> {
			if (l.animationState0.isStarted() && !l.animationState1.isStarted() && l.getPose() != Pose.ROARING)
				return Nado.ossos(nomes, t);
			anima.setupAnim(l, 0, 0, t, 0, 0);
			return e.ossos();
		};
	}

	private static class Corpo<T extends Mob> extends EntityModel<T> {
		final Malha malha;
		private final float ritmo;
		private final BiFunction<T, Float, Matrix4f[]> ossos;
		private Matrix4f[] agora;
		private float tempo;

		Corpo(Malha malha, boolean vidro, float ritmo, BiFunction<T, Float, Matrix4f[]> ossos) {
			super(t -> vidro ? malha.tintaVidro : malha.tinta);
			this.malha = malha;
			this.ritmo = ritmo;
			this.ossos = ossos;
		}

		@Override
		public void setupAnim(T b, float a, float c, float tempo, float d, float e) {
			this.tempo = tempo * ritmo;
			agora = ossos.apply(b, tempo);
		}

		@Override
		public void renderToBuffer(PoseStack p, VertexConsumer b, int luz, int por, int cor) {
			malha.desenhar(p.last(), b, agora, tempo, 1, luz, por, cor);
		}
	}

	private static class Desenho<T extends Mob> extends MobRenderer<T, Corpo<T>> {
		private final ResourceLocation textura;

		Desenho(EntityRendererProvider.Context c, String nome, boolean vidro, float ritmo, BiFunction<T, Float, Matrix4f[]> ossos) {
			this(c, new Malha(nome), nome, vidro, ritmo, ossos);
		}

		Desenho(EntityRendererProvider.Context c, Malha malha, String nome, boolean vidro, float ritmo, BiFunction<T, Float, Matrix4f[]> ossos) {
			super(c, new Corpo<>(malha, vidro, ritmo, ossos), 0);
			textura = Fotografia.id("textures/entities/" + nome + ".png");
		}

		@Override
		public ResourceLocation getTextureLocation(T b) {
			return textura;
		}

		@Override
		protected RenderType getRenderType(T b, boolean visivel, boolean fantasma, boolean contorno) {
			return visivel ? model.renderType(textura) : super.getRenderType(b, visivel, fantasma, contorno);
		}

		@Override
		public void render(T b, float giro, float parte, PoseStack p, MultiBufferSource s, int luz) {
			super.render(b, giro, parte, p, s, Gigante.tem(b) ? LightTexture.pack(Math.max(8, LightTexture.block(luz)), Math.max(13, LightTexture.sky(luz))) : luz);     // a luz do lugar escondido nao vale para o corpo
		}
	}
}