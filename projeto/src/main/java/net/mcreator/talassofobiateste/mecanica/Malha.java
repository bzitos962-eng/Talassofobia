package net.mcreator.talassofobiateste.mecanica;

import java.io.BufferedInputStream;
import java.io.DataInputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.zip.GZIPInputStream;

import org.joml.Matrix4f;
import org.lwjgl.opengl.GL11;
import org.lwjgl.opengl.GL12;
import org.lwjgl.opengl.GL30;

import com.mojang.blaze3d.platform.GlStateManager;
import com.mojang.blaze3d.vertex.DefaultVertexFormat;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.mojang.blaze3d.vertex.VertexFormat;

import net.minecraft.client.Minecraft;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.texture.SimpleTexture;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.packs.resources.ResourceManager;
import net.minecraft.util.Mth;

/**
 * Corpo liso (em vez de caixas), feito por modelo/malha.py. Cada ponto segue ate dois ossos e pode balancar sozinho (tentaculos, cabelo).
 * As medidas ja saem no jeito do jogo: x e y invertidos, 16 pontos = 1 bloco.
 */
public class Malha {
	private static final int N = 14;
	public final String[] ossos;
	private final float[] v;
	private final int[] q;
	private final int pontos;
	private final float[] pronto;                                             // posicao e normal de cada ponto neste quadro
	public final RenderType tinta, tintaVidro;
	private int[] acesas = {};                                                  // faces que tem luz na imagem NOME_brilho.png
	public final ResourceLocation imagem, imagemBrilho;

	public Malha(String nome) {
		ResourceLocation arquivo = Fotografia.id("malhas/" + nome + ".malha"), textura = Fotografia.id("textures/entities/" + nome + ".png");
		try (var e = new DataInputStream(new BufferedInputStream(new GZIPInputStream(Minecraft.getInstance().getResourceManager().open(arquivo)), 1 << 16))) {
			ossos = new String[e.readInt()];
			for (int i = 0; i < ossos.length; i++)
				ossos[i] = e.readUTF();
			pontos = e.readInt();
			int faces = e.readInt();
			v = new float[pontos * N];
			for (int i = 0; i < v.length; i++)
				v[i] = e.readFloat();
			q = new int[faces * 4];
			for (int i = 0; i < q.length; i++)
				q[i] = e.readInt();
		} catch (IOException x) {
			throw new RuntimeException("malha " + nome, x);
		}
		for (int i = 0; i < v.length; i += N) {
			v[i] /= -16;
			v[i + 1] = (24 - v[i + 1]) / 16;
			v[i + 2] /= 16;
			v[i + 3] = -v[i + 3];
			v[i + 4] = -v[i + 4];
			v[i + 10] /= 16;
		}
		imagem = textura;
		imagemBrilho = Fotografia.id("textures/entities/" + nome + "_brilho.png");
		var luzes = Minecraft.getInstance().getResourceManager().getResource(Fotografia.id("malhas/" + nome + ".brilho"));
		if (luzes.isPresent())
			try (var e = new DataInputStream(new BufferedInputStream(new GZIPInputStream(luzes.get().open()), 1 << 16))) {
				acesas = new int[e.readInt()];
				for (int i = 0; i < acesas.length; i++)
					acesas[i] = e.readInt();
				Minecraft.getInstance().getTextureManager().register(imagemBrilho, new Lisa(imagemBrilho));
			} catch (IOException x) {
				throw new RuntimeException("brilho " + nome, x);
			}
		pronto = new float[pontos * 6];
		Minecraft.getInstance().getTextureManager().register(textura, new Lisa(textura));
		tinta = Tinta.criar(nome, textura, false);
		tintaVidro = Tinta.criar(nome + "_vidro", textura, true);
	}

	/** onde fica (parado) o ponto (x, y, z) do modelo, ja nas medidas do jogo */
	public static Matrix4f emVolta(double x, double y, double z, Matrix4f giro) {
		float a = (float) -x / 16, b = (float) (24 - y) / 16, c = (float) z / 16;
		return new Matrix4f().translation(a, b, c).mul(giro).translate(-a, -b, -c);
	}

	/** tempo = fase do balanco, em radianos */
	public void desenhar(PoseStack.Pose p, VertexConsumer b, Matrix4f[] osso, float tempo, float forca, int luz, int por, int cor) {
		int n = osso.length;
		float[] m = new float[n * 12];
		for (int i = 0; i < n; i++) {
			Matrix4f o = new Matrix4f(p.pose()).mul(osso[i]);
			int k = i * 12;
			m[k] = o.m00(); m[k + 1] = o.m10(); m[k + 2] = o.m20(); m[k + 3] = o.m30();
			m[k + 4] = o.m01(); m[k + 5] = o.m11(); m[k + 6] = o.m21(); m[k + 7] = o.m31();
			m[k + 8] = o.m02(); m[k + 9] = o.m12(); m[k + 10] = o.m22(); m[k + 11] = o.m32();
		}
		for (int i = 0, a = 0, r = 0; i < pontos; i++, a += N, r += 6) {
			float x = v[a], y = v[a + 1], z = v[a + 2], nx = v[a + 3], ny = v[a + 4], nz = v[a + 5], s = v[a + 10] * forca, w = v[a + 9];
			if (s != 0) {
				float f = v[a + 11];
				x += s * Mth.sin(tempo - f);
				y += s * 0.7F * Mth.cos(tempo * 0.77F - f * 1.3F);
			}
			int k = (int) v[a + 12] * 12, l = (int) v[a + 13] * 12;
			for (int e = 0; e < 3; e++, k += 4, l += 4) {
				float c0 = m[k], c1 = m[k + 1], c2 = m[k + 2], c3 = m[k + 3];
				if (w != 0) {
					c0 += (m[l] - c0) * w;
					c1 += (m[l + 1] - c1) * w;
					c2 += (m[l + 2] - c2) * w;
					c3 += (m[l + 3] - c3) * w;
				}
				pronto[r + e] = c0 * x + c1 * y + c2 * z + c3;
				pronto[r + 3 + e] = c0 * nx + c1 * ny + c2 * nz;
			}
			float d = Mth.invSqrt(pronto[r + 3] * pronto[r + 3] + pronto[r + 4] * pronto[r + 4] + pronto[r + 5] * pronto[r + 5] + 1e-12F);
			pronto[r + 3] *= d;
			pronto[r + 4] *= d;
			pronto[r + 5] *= d;
		}
		int alfa = cor >>> 24;
		for (int i : q) {
			int r = i * 6, a = i * N;
			b.addVertex(pronto[r], pronto[r + 1], pronto[r + 2], (int) (alfa * v[a + 8]) << 24 | cor & 0xFFFFFF, v[a + 6], v[a + 7], por, luz, pronto[r + 3], pronto[r + 4], pronto[r + 5]);
		}
	}

	/** so as faces com luz, no lugar em que o ultimo desenhar as deixou */
	public void brilhar(VertexConsumer b, int cor) {
		for (int f : acesas)
			for (int k = f * 4; k < f * 4 + 4; k++) {
				int r = q[k] * 6, a = q[k] * N;
				b.addVertex(pronto[r], pronto[r + 1], pronto[r + 2], cor, v[a + 6], v[a + 7], 0, 0, pronto[r + 3], pronto[r + 4], pronto[r + 5]);
			}
	}

	/** liga os ossos da malha aos de um modelo do jogo que tenha os mesmos nomes; assim as animacoes dele valem para a malha */
	public static class Esqueleto {
		private final List<ModelPart> parte = new ArrayList<>();
		private final List<Integer> pai = new ArrayList<>(), lugar = new ArrayList<>();
		private final Matrix4f[] parado, agora;

		public Esqueleto(ModelPart raiz, String[] nomes) {
			parado = new Matrix4f[nomes.length];
			agora = new Matrix4f[nomes.length];
			raiz.getAllParts().forEach(ModelPart::resetPose);
			procurar(raiz, -1, nomes);
			Matrix4f[] m = soltas();
			for (int i = 0; i < nomes.length; i++)
				parado[i] = new Matrix4f();
			for (int i = 0; i < parte.size(); i++)
				parado[lugar.get(i)] = new Matrix4f(m[i]).invert();
			for (String n : nomes)
				if (lugar.stream().noneMatch(i -> nomes[i].equals(n)))
					throw new IllegalStateException("osso sem dono: " + n);
		}

		private void procurar(ModelPart p, int dono, String[] nomes) {
			for (int i = 0; i < nomes.length; i++)
				if (p.hasChild(nomes[i])) {
					ModelPart f = p.getChild(nomes[i]);
					parte.add(f);
					pai.add(dono);
					lugar.add(i);
					procurar(f, parte.size() - 1, nomes);
				}
		}

		private Matrix4f[] soltas() {
			Matrix4f[] m = new Matrix4f[parte.size()];
			for (int i = 0; i < m.length; i++) {
				PoseStack p = new PoseStack();
				if (pai.get(i) >= 0)
					p.mulPose(m[pai.get(i)]);
				parte.get(i).translateAndRotate(p);
				m[i] = new Matrix4f(p.last().pose());
			}
			return m;
		}

		public Matrix4f[] ossos() {
			Matrix4f[] m = soltas();
			for (int i = 0; i < agora.length; i++)
				agora[i] = new Matrix4f();
			for (int i = 0; i < m.length; i++)
				agora[lugar.get(i)] = m[i].mul(parado[lugar.get(i)]);
			return agora;
		}
	}

	/** textura sem quadradinhos: suave de perto e com copias menores para longe, para nao cintilar */
	private static class Lisa extends SimpleTexture {
		Lisa(ResourceLocation l) {
			super(l);
		}

		@Override
		public void load(ResourceManager r) throws IOException {
			super.load(r);
			bind();
			GlStateManager._texParameter(GL11.GL_TEXTURE_2D, GL12.GL_TEXTURE_MAX_LEVEL, 5);
			GlStateManager._texParameter(GL11.GL_TEXTURE_2D, GL12.GL_TEXTURE_MAX_LOD, 5);
			GL30.glGenerateMipmap(GL11.GL_TEXTURE_2D);
		}
	}

	private static class Tinta extends RenderType {
		private Tinta() {
			super("", DefaultVertexFormat.NEW_ENTITY, VertexFormat.Mode.QUADS, 256, false, false, () -> {
			}, () -> {
			});
		}

		static RenderType criar(String nome, ResourceLocation t, boolean vidro) {
			return create("talassofobia_" + nome, DefaultVertexFormat.NEW_ENTITY, VertexFormat.Mode.QUADS, 1 << 20, false, false,
					CompositeState.builder().setShaderState(vidro ? RENDERTYPE_ENTITY_TRANSLUCENT_SHADER : RENDERTYPE_ENTITY_CUTOUT_NO_CULL_SHADER).setTextureState(new TextureStateShard(t, true, true))
							.setTransparencyState(vidro ? TRANSLUCENT_TRANSPARENCY : NO_TRANSPARENCY).setCullState(NO_CULL).setLightmapState(LIGHTMAP).setOverlayState(OVERLAY).createCompositeState(true));
		}
	}
}