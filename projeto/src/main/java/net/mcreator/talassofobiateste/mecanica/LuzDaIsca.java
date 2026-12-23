package net.mcreator.talassofobiateste.mecanica;

import java.util.HashMap;
import java.util.Map;

import org.joml.Matrix4f;
import org.joml.Vector3f;

import com.mojang.blaze3d.platform.GlStateManager;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.vertex.BufferUploader;
import com.mojang.blaze3d.vertex.DefaultVertexFormat;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.Tesselator;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.mojang.blaze3d.vertex.VertexFormat;
import com.mojang.blaze3d.vertex.VertexSorting;

import net.mcreator.talassofobiateste.client.model.ModelPescadorMorte;
import net.mcreator.talassofobiateste.entity.PescadorEntity;
import net.mcreator.talassofobiateste.init.TalassofobiaTesteModEntities;

import net.minecraft.client.Minecraft;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.renderer.GameRenderer;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.entity.LivingEntityRenderer;
import net.minecraft.client.renderer.entity.RenderLayerParent;
import net.minecraft.client.renderer.entity.layers.RenderLayer;
import net.minecraft.util.Mth;
import net.minecraft.world.phys.Vec3;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.EventPriority;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.EntityRenderersEvent;
import net.neoforged.neoforge.client.event.RenderLevelStageEvent;

/**
 * A isca do peixe-pescador acesa: a bola brilha em azul e solta centenas de raios como os do farol, para todos os lados, parados (o usuario nao quis girando).
 * A luz e desenhada depois do mundo pronto: antes disso o shader (BSL) pinta a neblina da agua por cima dela e ela some.
 * E so desenho: nao clareia os blocos em volta.
 */
public class LuzDaIsca extends RenderLayer<PescadorEntity, ModelPescadorMorte<PescadorEntity>> {
	/** aumentar deixa a luz mais forte */
	private static final float FORCA = 1;
	private static final String[] CAMINHO = {"cabeca", "vara1", "vara2", "vara3", "vara4", "vara5", "isca"};
	private static final int GOMOS = 48, PARTES = 8;

	/** meio da bola, a partir da camera */
	private record Bola(Vec3 meio, double raio, float tempo) {
	}

	private record Raio(Vec3 rumo, double comprido, double grosso, float forca) {
	}

	/** centenas de raios parados, espalhados por igual para todos os lados; tamanho, grossura e forca variam. Previa: raios_isca.py */
	private static final Raio[] RAIOS = new Raio[320];
	static {
		for (int i = 0; i < RAIOS.length; i++) {
			double h = 1 - 2 * (i + 0.5) / RAIOS.length, q = Math.sqrt(1 - h * h), g = i * 2.399963 + acaso(i, 3) * 0.5, f = acaso(i, 4);
			RAIOS[i] = new Raio(new Vec3(Math.cos(g) * q, h, Math.sin(g) * q), 110 + 170 * acaso(i, 1), 0.55 + 0.9 * acaso(i, 2), (float) (0.22 + 0.5 * f * f));
		}
	}

	private static double acaso(int i, int k) {
		return Mth.frac(Math.sin(i * 12.9898 + k * 78.233) * 43758.5453);
	}

	private static boolean avisou;
	private static final Map<Integer, Bola> ACESAS = new HashMap<>();

	private LuzDaIsca(RenderLayerParent<PescadorEntity, ModelPescadorMorte<PescadorEntity>> r) {
		super(r);
	}

	@EventBusSubscriber(value = Dist.CLIENT, bus = EventBusSubscriber.Bus.MOD)
	public static class Registro {
		@SubscribeEvent
		@SuppressWarnings({"unchecked", "rawtypes"})
		public static void camadas(EntityRenderersEvent.AddLayers event) {
			if (event.getRenderer(TalassofobiaTesteModEntities.PESCADOR.get()) instanceof LivingEntityRenderer r)
				r.addLayer(new LuzDaIsca(r));
		}
	}

	/** so anota onde a bola esta neste instante da animacao */
	@Override
	public void render(PoseStack p, MultiBufferSource b, int luz, PescadorEntity e, float a, float c, float parte, float tempo, float d, float f) {
		if (Gigante.Desenho.medindo || e.isInvisible())                          // a camera de fotos so mede o corpo: a luz nao conta. Nao olhar o tipo de b: o Iris poe um embrulho no lugar
			return;
		p.pushPose();
		ModelPart osso = getParentModel().pescador;
		osso.translateAndRotate(p);
		for (String nome : CAMINHO)
			(osso = osso.getChild(nome)).translateAndRotate(p);
		Matrix4f m = p.last().pose();
		Vec3 meio = new Vec3(m.transformPosition(new Vector3f(0, 5 / 16F, 0)));
		double raio = m.transformDirection(new Vector3f(5.6F / 16, 0, 0)).length();     // a bola tem 5,6 pontos de raio
		p.popPose();
		if (raio > 0.01 && meio.length() > 0.01)                                 // na morte a isca encolhe ate apagar
			ACESAS.put(e.getId(), new Bola(meio, raio, tempo));
	}

	@EventBusSubscriber(Dist.CLIENT)
	public static class Clarao {
		/** antes da camera de fotos, que tira a foto nesta mesma hora */
		@SubscribeEvent(priority = EventPriority.HIGH)
		public static void acender(RenderLevelStageEvent event) {
			if (event.getStage() != RenderLevelStageEvent.Stage.AFTER_LEVEL || ACESAS.isEmpty())
				return;
			Minecraft.getInstance().getMainRenderTarget().bindWrite(false);
			RenderSystem.backupProjectionMatrix();
			RenderSystem.setProjectionMatrix(event.getProjectionMatrix(), VertexSorting.DISTANCE_TO_ORIGIN);
			Gigante.Desenho.verLonge(true);
			var pilha = RenderSystem.getModelViewStack();
			pilha.pushMatrix();
			pilha.set(event.getModelViewMatrix());
			RenderSystem.applyModelViewMatrix();
			RenderSystem.setShader(GameRenderer::getPositionColorShader);
			RenderSystem.setShaderColor(1, 1, 1, 1);
			RenderSystem.enableDepthTest();
			RenderSystem.depthMask(false);
			RenderSystem.disableCull();
			RenderSystem.enableBlend();
			Vec3 x = new Vec3(event.getCamera().getLeftVector()), y = new Vec3(event.getCamera().getUpVector());
			for (Bola q : ACESAS.values()) {
				double perto = q.meio.length(), r = q.raio;
				Vec3 c = q.meio.scale(1 - Math.min(r * 1.2, perto * 0.5) / perto);   // na frente da bola, para nao ser cortado por ela
				float forca = FORCA * (0.92F + 0.08F * Mth.sin(q.tempo * 0.09F)) * Mth.clamp(1.2F - (float) perto / 900, 0.3F, 1);

				RenderSystem.defaultBlendFunc();                                 // pinta a bola de azul
				var v = Tesselator.getInstance().begin(VertexFormat.Mode.TRIANGLES, DefaultVertexFormat.POSITION_COLOR);
				anel(v, c, x, y, 0, 0.88F, r * 0.75, 0.88F, 45, 140, 255);
				anel(v, c, x, y, r * 0.75, 0.88F, r, 0.6F, 45, 140, 255);
				anel(v, c, x, y, r, 0.6F, r * 1.15, 0, 45, 140, 255);
				BufferUploader.drawWithShader(v.buildOrThrow());

				RenderSystem.blendFunc(GlStateManager.SourceFactor.SRC_ALPHA, GlStateManager.DestFactor.ONE);      // o resto e luz somada
				v = Tesselator.getInstance().begin(VertexFormat.Mode.TRIANGLES, DefaultVertexFormat.POSITION_COLOR);
				anel(v, c, x, y, 0, 0.75F * forca, r * 0.9, 0.9F * forca, 70, 165, 255);      // a bola inteira
				anel(v, c, x, y, r * 0.9, 0.9F * forca, r * 2, 0.5F * forca, 45, 140, 255);
				anel(v, c, x, y, r * 2, 0.5F * forca, r * 5, 0.18F * forca, 25, 110, 255);
				anel(v, c, x, y, r * 5, 0.18F * forca, r * 13, 0, 20, 95, 255);
				for (Raio s : RAIOS)
					facho(v, q.meio, s, r, forca);
				BufferUploader.drawWithShader(v.buildOrThrow());
			}
			if (!avisou)                                                         // uma vez por jogo, para conferir no registro que a luz foi desenhada
				com.mojang.logging.LogUtils.getLogger().info("luz da isca acesa: {}", ACESAS.values());
			avisou = true;
			ACESAS.clear();
			RenderSystem.defaultBlendFunc();
			RenderSystem.disableBlend();
			RenderSystem.enableCull();
			RenderSystem.depthMask(true);
			pilha.popMatrix();
			RenderSystem.applyModelViewMatrix();
			Gigante.Desenho.verLonge(false);
			RenderSystem.restoreProjectionMatrix();
		}

		/** um raio como o do farol, parado: fita que sai da borda da bola, sempre virada para a camera, clara no meio e sumindo nas bordas e no fim */
		private static void facho(VertexConsumer v, Vec3 bola, Raio q, double r, float forca) {
			Vec3 meio0 = null, lado0 = null;
			float a0 = 0;
			for (int i = 0; i <= PARTES; i++) {
				double t = i / (double) PARTES, longe = r * 0.9 + q.comprido * t * t;
				Vec3 meio = bola.add(q.rumo.scale(longe)), lado = q.rumo.cross(meio);
				lado = (lado.lengthSqr() < 1e-6 ? new Vec3(0, 1, 0) : lado.normalize()).scale((r * 0.09 + longe * 0.022) * q.grosso);
				float a = (float) (q.forca * forca * Math.pow(1 - t, 1.2));
				if (i > 0)
					for (int s = -1; s <= 1; s += 2) {
						Vec3 fora0 = meio0.add(lado0.scale(s)), fora = meio.add(lado.scale(s));
						tres(v, meio0, a0, fora0, 0, fora, 0, 25, 115, 255);
						tres(v, meio0, a0, fora, 0, meio, a, 25, 115, 255);
					}
				meio0 = meio;
				lado0 = lado;
				a0 = a;
			}
		}
		private static void anel(VertexConsumer v, Vec3 c, Vec3 x, Vec3 y, double r0, float a0, double r1, float a1, int cr, int cg, int cb) {
			for (int i = 0; i < GOMOS; i++) {
				double g = Math.PI * 2 * i / GOMOS, h = Math.PI * 2 * (i + 1) / GOMOS;
				Vec3 q = x.scale(Math.cos(g)).add(y.scale(Math.sin(g))), s = x.scale(Math.cos(h)).add(y.scale(Math.sin(h)));
				tres(v, c.add(q.scale(r0)), a0, c.add(q.scale(r1)), a1, c.add(s.scale(r1)), a1, cr, cg, cb);
				tres(v, c.add(q.scale(r0)), a0, c.add(s.scale(r1)), a1, c.add(s.scale(r0)), a0, cr, cg, cb);
			}
		}

		private static void tres(VertexConsumer v, Vec3 a, float fa, Vec3 b, float fb, Vec3 c, float fc, int cr, int cg, int cb) {
			ponto(v, a, fa, cr, cg, cb);
			ponto(v, b, fb, cr, cg, cb);
			ponto(v, c, fc, cr, cg, cb);
		}

		private static void ponto(VertexConsumer v, Vec3 q, float forca, int cr, int cg, int cb) {
			v.addVertex((float) q.x, (float) q.y, (float) q.z).setColor(cr, cg, cb, (int) (255 * Math.min(1, forca)));
		}
	}
}