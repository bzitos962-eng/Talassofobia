package net.mcreator.talassofobiateste.mecanica;

import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;

import org.joml.Matrix4f;
import org.joml.Vector3f;
import org.lwjgl.opengl.GL11;

import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.mojang.blaze3d.platform.GlStateManager;
import com.mojang.blaze3d.platform.NativeImage;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.vertex.BufferBuilder;
import com.mojang.blaze3d.vertex.BufferUploader;
import com.mojang.blaze3d.vertex.DefaultVertexFormat;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.Tesselator;
import com.mojang.blaze3d.vertex.VertexBuffer;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.mojang.blaze3d.vertex.VertexFormat;

import net.minecraft.Util;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.TitleScreen;
import net.minecraft.client.renderer.GameRenderer;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.Mth;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.ScreenEvent;

/**
 * Menu principal com a imagem do fundo do mar escolhida pelo usuario, animada num loop de 48 segundos sem emenda: agua, raios de luz, o bicho, peixes, bolhas e algas.
 * As camadas saem de modelo/menu/camadas.py e o Leviata de gerar_leviatan_v8.py; as mesmas contas estao em modelo/menu/previa.py, que grava o video. Vale tambem, mais escuro, nas telas de fora do mundo.
 */
public class MenuMar extends TitleScreen {
	private static final int L = 1672, A = 941, NX = 128, NY = 72;
	private static final double T = 48;
	private static JsonObject cena;
	private static final float[][] peso = new float[NY + 1][NX + 1], fase = new float[NY + 1][NX + 1];
	private static boolean falhou;

	public MenuMar(boolean surgindo) {
		super(surgindo);
	}

	@Override
	protected void renderPanorama(GuiGraphics g, float parcial) {
		desenhar(g, this.width, this.height);
	}

	private static ResourceLocation arquivo(String n) {
		return ResourceLocation.fromNamespaceAndPath("talassofobia_mundo", "textures/gui/menu/" + n);
	}

	private static void carregar() {
		var r = Minecraft.getInstance().getResourceManager();
		try (var e = new InputStreamReader(r.open(arquivo("cena.json")), StandardCharsets.UTF_8); var b = r.open(arquivo("balanco.png")); NativeImage m = NativeImage.read(b)) {
			for (int j = 0; j <= NY; j++)
				for (int i = 0; i <= NX; i++) {
					int c = m.getPixelRGBA(i, j);                              // ordem ABGR
					peso[j][i] = (c & 255) / 255F;
					fase[j][i] = (c >> 8 & 255) / 255F;
				}
			cena = JsonParser.parseReader(e).getAsJsonObject();
		} catch (Exception x) {
			falhou = true;                                                      // sem os arquivos, fica o fundo parado
			com.mojang.logging.LogUtils.getLogger().error("fundo do menu", x);
		}
	}

	/** seno que da um numero inteiro de voltas no loop */
	private static float s(double voltas) {
		return (float) Math.sin(2 * Math.PI * voltas);
	}

	private static BufferBuilder comeca(String textura) {
		RenderSystem.setShaderTexture(0, arquivo(textura));
		return Tesselator.getInstance().begin(VertexFormat.Mode.QUADS, DefaultVertexFormat.POSITION_TEX_COLOR);
	}

	private static void acaba(BufferBuilder b) {
		var m = b.build();
		if (m != null)
			BufferUploader.drawWithShader(m);
	}

	/** um retangulo: canto e tamanho em pontos da imagem, pedaco da textura de 0 a 1 */
	private static void por(BufferBuilder b, Matrix4f m, float x, float y, float l, float a, float u0, float v0, float u1, float v1, float forca) {
		b.addVertex(m, x, y + a, 0).setUv(u0, v1).setColor(1F, 1F, 1F, forca);
		b.addVertex(m, x + l, y + a, 0).setUv(u1, v1).setColor(1F, 1F, 1F, forca);
		b.addVertex(m, x + l, y, 0).setUv(u1, v0).setColor(1F, 1F, 1F, forca);
		b.addVertex(m, x, y, 0).setUv(u0, v0).setColor(1F, 1F, 1F, forca);
	}

	private interface Desvio {
		float em(float x, float y, int i, int j);
	}

	/** a camada inteira numa grade de pontos que se mexem; as beiradas ficam presas */
	private static void grade(String textura, Matrix4f m, Desvio dx, Desvio dy) {
		BufferBuilder b = comeca(textura);
		float[][] px = new float[NY + 1][NX + 1], py = new float[NY + 1][NX + 1];
		for (int j = 0; j <= NY; j++)
			for (int i = 0; i <= NX; i++) {
				float x = L * i / (float) NX, y = A * j / (float) NY;
				px[j][i] = i == 0 || i == NX ? x : x + dx.em(x, y, i, j);
				py[j][i] = j == 0 || j == NY ? y : y + dy.em(x, y, i, j);
			}
		for (int j = 0; j < NY; j++)
			for (int i = 0; i < NX; i++) {
				ponto(b, m, px, py, i, j + 1);
				ponto(b, m, px, py, i + 1, j + 1);
				ponto(b, m, px, py, i + 1, j);
				ponto(b, m, px, py, i, j);
			}
		acaba(b);
	}

	private static void ponto(BufferBuilder b, Matrix4f m, float[][] px, float[][] py, int i, int j) {
		b.addVertex(m, px[j][i], py[j][i], 0).setUv(i / (float) NX, j / (float) NY).setColor(1F, 1F, 1F, 1F);
	}

	/** cobre a tela toda sem esticar */
	static void desenhar(GuiGraphics g, int largura, int altura) {
		if (cena == null && !falhou)
			carregar();
		g.flush();
		float e = Math.max(largura / (float) L, altura / (float) A) * 1.02F;
		g.pose().pushPose();
		g.pose().translate((largura - L * e) / 2, (altura - A * e) / 2, 0);
		g.pose().scale(e, e, 1);
		Matrix4f m = new Matrix4f(g.pose().last().pose());
		g.pose().popPose();
		RenderSystem.setShader(GameRenderer::getPositionTexColorShader);
		RenderSystem.setShaderColor(1, 1, 1, 1);
		RenderSystem.disableDepthTest();
		RenderSystem.disableCull();
		RenderSystem.enableBlend();
		RenderSystem.defaultBlendFunc();
		if (cena == null) {
			BufferBuilder b = comeca("agua.png");
			por(b, m, 0, 0, L, A, 0, 0, 1, 1, 1);
			acaba(b);
			b = comeca("frente.png");
			por(b, m, 0, 0, L, A, 0, 0, 1, 1, 1);
			acaba(b);
		} else
			loop(m, Util.getMillis() / 1000.0 % T / T);
		RenderSystem.defaultBlendFunc();
		RenderSystem.enableCull();
		RenderSystem.enableDepthTest();
	}

	/** t = parte do loop, de 0 a 1 */
	private static void loop(Matrix4f m, double t) {
		// 1 agua: a superficie ondula mais, o fundo quase nada
		grade("agua.png", m, (x, y, i, j) -> raso(y) * (7 * s(y / 95 + 6 * t) + 5 * s(x / 240 - 9 * t)),
				(x, y, i, j) -> raso(y) * Math.min(1, y / 40) * (4 * s(x / 170 + 8 * t) + 3 * s(x / 77 + y / 60 - 11 * t)));

		// 2 o Leviata, em 3D: vem de longe, da direita, e passa grande pela esquerda
		leviata(m, (t + 0.30) % 1);
		RenderSystem.setShader(GameRenderer::getPositionTexColorShader);
		BufferBuilder b;

		// 3 cardumes: [grupo, x e y no atlas, largura, altura, lugar no cardume]; o rabo balanca mais
		b = comeca("pecas.png");
		for (var o : cena.getAsJsonArray("peixes")) {
			JsonArray c = o.getAsJsonArray();
			int grupo = c.get(0).getAsInt(), cx = c.get(1).getAsInt(), cy = c.get(2).getAsInt(), l = c.get(3).getAsInt(), a = c.get(4).getAsInt(), ox = c.get(5).getAsInt(), oy = c.get(6).getAsInt();
			double q, x, y, hora = (ox * 0.37 + oy * 0.11) % 1;
			int d = grupo == 0 ? 1 : -1, bate = grupo == 0 ? 48 : 60;
			if (grupo == 0) {
				q = (t + 0.28) % 1;
				x = -170 + q * (L + 340) + ox - 475;
				y = 190 + 30 * s(q) + oy - 186;
			} else {
				boolean um = grupo == 1;
				q = (t + (um ? 0.62 : 0.55)) % 1;
				x = L + 170 - q * (L + 340) + (ox - (um ? 1290 : 1410)) * 1.15;
				y = (um ? 505 : 440) - 60 * q + 18 * s(q + 0.3 * grupo) + (oy - (um ? 528 : 462)) * 1.15;
			}
			x += 5 * s(5 * t + hora);
			y += 4 * s(7 * t + hora);
			for (int k = 0; k < 5; k++) {
				float v0 = rabo(k, bate * t + hora), v1 = rabo(k + 1, bate * t + hora), x0 = (float) (x + d * (l * k / 5F - l / 2F)), x1 = (float) (x + d * (l * (k + 1) / 5F - l / 2F)), y0 = (float) (y - a / 2F);
				float u0 = (cx + l * k / 5F) / 512, u1 = (cx + l * (k + 1) / 5F) / 512, w0 = cy / 256F, w1 = (cy + a) / 256F;
				b.addVertex(m, x0, y0 + a + v0, 0).setUv(u0, w1).setColor(1F, 1F, 1F, 1F);
				b.addVertex(m, x1, y0 + a + v1, 0).setUv(u1, w1).setColor(1F, 1F, 1F, 1F);
				b.addVertex(m, x1, y0 + v1, 0).setUv(u1, w0).setColor(1F, 1F, 1F, 1F);
				b.addVertex(m, x0, y0 + v0, 0).setUv(u0, w0).setColor(1F, 1F, 1F, 1F);
			}
		}
		acaba(b);

		// 4 raios de luz e reflexos da superficie: somam na imagem
		RenderSystem.blendFunc(GlStateManager.SourceFactor.SRC_ALPHA, GlStateManager.DestFactor.ONE);
		b = comeca("luz.png");
		for (int k = 0; k < 4; k++)
			por(b, m, 0, 0, L, A, (k + 0.002F) / 4, 0, (k + 0.998F) / 4, 1, 0.05F + 0.30F * (float) Math.pow(Math.max(0, s((2 + k % 2) * t + k * 0.25)), 1.5));
		acaba(b);
		b = comeca("brilho.png");
		for (int k = 0; k < 3; k++)
			por(b, m, 0, 0, L, 200, 0, (k + 0.003F) / 3, 1, (k + 0.997F) / 3, Math.clamp(0.5F + 0.5F * s((10 + 3 * k) * t + k / 3.0), 0F, 1F));
		acaba(b);
		RenderSystem.defaultBlendFunc();

		// 5 frente: ruinas paradas, algas balancando
		grade("frente.png", m, (x, y, i, j) -> peso[j][i] == 0 ? 0 : peso[j][i] * (11 * s(6 * t + fase[j][i] + y / 520) + 3 * s(13 * t + fase[j][i] * 2)), (x, y, i, j) -> 0);

		// 6 bolhas [x, y de baixo, y de cima, tamanho, voltas, atraso, desenho, balanco] e ciscos [x, y, tamanho, atraso, brilho]
		b = comeca("pecas.png");
		for (var o : cena.getAsJsonArray("bolhas")) {
			JsonArray c = o.getAsJsonArray();
			double at = c.get(5).getAsDouble(), q = (c.get(4).getAsInt() * t + at) % 1;
			float y0 = c.get(1).getAsFloat(), y1 = c.get(2).getAsFloat(), r = c.get(3).getAsFloat() * (float) (0.7 + 0.5 * q);
			int des = c.get(6).getAsInt();
			por(b, m, c.get(0).getAsFloat() + c.get(7).getAsFloat() * s(q * 3 + at) - r, (float) (y0 + (y1 - y0) * q), 2 * r, 2 * r, (4 + 36 * des) / 512F, 220 / 256F, (36 + 36 * des) / 512F, 252 / 256F,
					0.8F * (float) Math.min(1, Math.min(q * 8, (1 - q) * 5)));
		}
		for (var o : cena.getAsJsonArray("neve")) {
			JsonArray c = o.getAsJsonArray();
			double at = c.get(3).getAsDouble(), q = (t + at) % 1;
			float r = c.get(2).getAsFloat() * 2;
			por(b, m, (float) ((c.get(0).getAsFloat() + 60 * q + 9 * s(3 * t + at) + L) % L), (float) (c.get(1).getAsFloat() + 46 * q), r, r, 40 / 512F, 220 / 256F, 72 / 512F, 252 / 256F, c.get(4).getAsFloat() * (float) Math.sin(Math.PI * q));
		}
		acaba(b);
	}

	private static Malha corpo;
	private static VertexBuffer memoria;

	private static Vector3f lugar(double p) {
		return new Vector3f((float) (47 - 106 * p), (float) (-3.6 - 2 * Math.sin(2 * Math.PI * p)), (float) (60 - 30 * p + 4 * Math.sin(2 * Math.PI * p)));
	}

	/** as mesmas contas de modelo/menu/bicho3d.py */
	private static void leviata(Matrix4f m, double p) {
		if (corpo == null) {
			corpo = new Malha("leviatan_menu");
			memoria = new VertexBuffer(VertexBuffer.Usage.DYNAMIC);
		}
		Vector3f z = lugar(p - 0.004).sub(lugar(p + 0.004)).normalize(), x = new Vector3f(0, 1, 0).cross(z).normalize(), y = new Vector3f(z).cross(x), o = lugar(p);
		PoseStack pilha = new PoseStack();
		pilha.last().pose().set(new Matrix4f(x.x, x.y, x.z, 0, y.x, y.y, y.z, 0, z.x, z.y, z.z, 0, o.x, o.y, o.z, 1).rotateZ(-0.42F));       // tomba um pouco, para a onda do corpo aparecer
		RenderSystem.clear(GL11.GL_DEPTH_BUFFER_BIT, Minecraft.ON_OSX);
		RenderSystem.enableDepthTest();
		RenderSystem.depthFunc(GL11.GL_LEQUAL);
		RenderSystem.depthMask(true);
		// primeiro so a distancia, depois a cor: assim uma parte do corpo nao aparece atraves da outra
		BufferBuilder b = Tesselator.getInstance().begin(VertexFormat.Mode.QUADS, DefaultVertexFormat.POSITION_TEX_COLOR);
		corpo.desenhar(pilha.last(), new Camera(b, m, -1), Nado.ossos(corpo.ossos, p * 1440), 0, 1, 0, 0, -1);
		RenderSystem.setShaderTexture(0, corpo.imagem);
		memoria.bind();
		memoria.upload(b.buildOrThrow());
		RenderSystem.colorMask(false, false, false, false);
		memoria.drawWithShader(RenderSystem.getModelViewMatrix(), RenderSystem.getProjectionMatrix(), GameRenderer.getPositionTexColorShader());
		RenderSystem.colorMask(true, true, true, true);
		memoria.drawWithShader(RenderSystem.getModelViewMatrix(), RenderSystem.getProjectionMatrix(), GameRenderer.getPositionTexColorShader());
		VertexBuffer.unbind();
		RenderSystem.blendFunc(GlStateManager.SourceFactor.SRC_ALPHA, GlStateManager.DestFactor.ONE);
		RenderSystem.depthMask(false);
		RenderSystem.setShaderTexture(0, corpo.imagemBrilho);
		b = Tesselator.getInstance().begin(VertexFormat.Mode.QUADS, DefaultVertexFormat.POSITION_TEX_COLOR);
		corpo.brilhar(new Camera(b, m, (float) p * 150), -1);
		acaba(b);
		RenderSystem.depthMask(true);
		RenderSystem.defaultBlendFunc();
		RenderSystem.disableDepthTest();
		RenderSystem.clear(GL11.GL_DEPTH_BUFFER_BIT, Minecraft.ON_OSX);                 // o que vem por cima nao se esconde atras dele
	}

	/** poe cada ponto na tela com perspectiva; a agua apaga o que esta longe e a luz vem de cima. onda < 0 = corpo; senao, so as luzes, que correm por ele */
	private record Camera(BufferBuilder b, Matrix4f m, float onda) implements VertexConsumer {
		@Override
		public void addVertex(float x, float y, float z, int cor, float u, float v, int por, int luz, float nx, float ny, float nz) {
			float perto = Math.max(z, 2), forca = Math.clamp(0.86F - (z - 26) * 0.014F, 0.25F, 0.86F), c = 1;
			if (onda < 0) {
				float lado = 1 - Math.abs(nx * x + ny * y + nz * z) * Mth.invSqrt(x * x + y * y + z * z);
				c = Math.min(1, 0.13F + 1.1F * Math.max(0, -ny) + 0.3F * lado * lado * lado);
			} else
				forca *= 0.8F * (0.7F + 0.3F * Mth.sin(onda - x * 0.35F));
			b.addVertex(m, 836 + 1500 * x / perto, 470 + 1500 * y / perto, -9 * z).setUv(u, v).setColor(c, c, c, forca);
		}

		@Override
		public VertexConsumer addVertex(float x, float y, float z) {
			return this;
		}

		@Override
		public VertexConsumer setColor(int r, int g, int b, int a) {
			return this;
		}

		@Override
		public VertexConsumer setUv(float u, float v) {
			return this;
		}

		@Override
		public VertexConsumer setUv1(int u, int v) {
			return this;
		}

		@Override
		public VertexConsumer setUv2(int u, int v) {
			return this;
		}

		@Override
		public VertexConsumer setNormal(float x, float y, float z) {
			return this;
		}
	}

	private static float raso(float y) {
		return y >= 330 ? 0 : (float) Math.pow((330 - y) / 330, 1.5);
	}

	private static float rabo(int k, double t) {
		return 2.4F * (float) Math.pow(1 - k / 5F, 1.5) * s(t);
	}

	@EventBusSubscriber(Dist.CLIENT)
	public static class Troca {
		private static boolean primeira = true;

		@SubscribeEvent
		public static void abrindo(ScreenEvent.Opening event) {
			if (event.getNewScreen() == null || event.getNewScreen().getClass() != TitleScreen.class)
				return;                                                         // menu trocado por outro mod: nao mexe
			event.setNewScreen(new MenuMar(primeira));
			primeira = false;
		}

		@SubscribeEvent
		public static void fundo(ScreenEvent.BackgroundRendered event) {
			if (Minecraft.getInstance().level != null)
				return;
			var tela = event.getScreen();
			desenhar(event.getGuiGraphics(), tela.width, tela.height);
			event.getGuiGraphics().fill(0, 0, tela.width, tela.height, 0xA0000A18);       // escurece para dar para ler
		}
	}
}
