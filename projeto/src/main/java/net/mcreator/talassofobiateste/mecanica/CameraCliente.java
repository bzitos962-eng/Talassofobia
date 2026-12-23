package net.mcreator.talassofobiateste.mecanica;

import java.awt.image.BufferedImage;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;

import javax.imageio.IIOImage;
import javax.imageio.ImageIO;
import javax.imageio.ImageWriteParam;

import org.joml.Quaternionf;
import org.joml.Vector3f;

import com.mojang.blaze3d.platform.NativeImage;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;

import net.minecraft.client.Minecraft;
import net.minecraft.client.Screenshot;
import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.renderer.BlockEntityWithoutLevelRenderer;
import net.minecraft.client.renderer.LightTexture;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.entity.EntityRenderer;
import net.minecraft.client.renderer.texture.DynamicTexture;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.item.ItemDisplayContext;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.ClipContext;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.Vec3;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.ClientPlayerNetworkEvent;
import net.neoforged.neoforge.client.event.ClientTickEvent;
import net.neoforged.neoforge.client.event.ComputeFovModifierEvent;
import net.neoforged.neoforge.client.event.RegisterGuiLayersEvent;
import net.neoforged.neoforge.client.event.RenderHandEvent;
import net.neoforged.neoforge.client.event.RenderHighlightEvent;
import net.neoforged.neoforge.client.event.RenderLevelStageEvent;
import net.neoforged.neoforge.client.extensions.common.IClientItemExtensions;
import net.neoforged.neoforge.client.extensions.common.RegisterClientExtensionsEvent;
import net.neoforged.neoforge.network.PacketDistributor;

/**
 * Visor, disparo, reconhecimento do bicho e desenho da foto.
 * Reconhecer sem errar: a camera nao adivinha pela imagem. Ela passa o corpo de verdade de cada bicho (com a animacao deste instante) para a grade da
 * foto, onde o que esta na frente cobre o que esta atras, e tira o que some na agua escura ou fica atras de parede. O nome e do bicho que ocupa mais pontos.
 */
@EventBusSubscriber(Dist.CLIENT)
public class CameraCliente {
	private static final float QUADRO = 0.8F;                                  // a foto e um quadrado com 80% da altura da tela
	private static boolean disparou;
	private static int clarao;
	private static float neblina0, neblina1;

	private record Achado(int numero, float nota, String motivo, float x0, float y0, float x1, float y1) {
	}

	private static boolean mirando() {
		var j = Minecraft.getInstance().player;
		return j != null && j.isUsingItem() && j.getUseItem().is(Fotografia.CAMERA);
	}

	// ------------------------------------------------------------ visor
	@SubscribeEvent
	public static void tick(ClientTickEvent.Pre event) {
		Minecraft mc = Minecraft.getInstance();
		if (clarao > 0)
			clarao--;
		if (!mirando() || mc.isPaused())
			return;
		boolean clique = false;
		while (mc.options.keyAttack.consumeClick())
			clique = true;
		if (clique && !mc.player.getCooldowns().isOnCooldown(Fotografia.CAMERA))
			disparou = true;
	}

	@SubscribeEvent
	public static void zoom(ComputeFovModifierEvent event) {
		if (event.getPlayer().isUsingItem() && event.getPlayer().getUseItem().is(Fotografia.CAMERA))
			event.setNewFovModifier(event.getNewFovModifier() * 0.7F);
	}

	@SubscribeEvent
	public static void mao(RenderHandEvent event) {
		if (mirando())
			event.setCanceled(true);
	}

	@SubscribeEvent
	public static void contorno(RenderHighlightEvent.Block event) {
		if (mirando())
			event.setCanceled(true);
	}

	@EventBusSubscriber(value = Dist.CLIENT, bus = EventBusSubscriber.Bus.MOD)
	public static class Registro {
		@SubscribeEvent
		public static void camadas(RegisterGuiLayersEvent event) {
			event.registerAboveAll(Fotografia.id("visor"), (g, t) -> visor(g, t.getGameTimeDeltaPartialTick(false)));
		}

		@SubscribeEvent
		public static void itens(RegisterClientExtensionsEvent event) {
			event.registerItem(new IClientItemExtensions() {
				private Papel papel;

				@Override
				public BlockEntityWithoutLevelRenderer getCustomRenderer() {
					return papel == null ? papel = new Papel() : papel;
				}
			}, Fotografia.FOTO, Aparelhos.LEITURA);
		}

		@SubscribeEvent
		public static void telaDoRadar(net.neoforged.fml.event.lifecycle.FMLClientSetupEvent event) {
			event.enqueueWork(() -> net.minecraft.client.renderer.item.ItemProperties.register(Aparelhos.RADAR, Fotografia.id("tela"), (p, m, j, n) -> Fotografia.dados(p).getInt("tela")));
		}
	}

	private static void visor(GuiGraphics g, float parte) {
		int w = g.guiWidth(), h = g.guiHeight();
		if (mirando()) {
			int m = Math.round(h * QUADRO / 2), cx = w / 2, cy = h / 2, x0 = cx - m, x1 = cx + m, y0 = cy - m, y1 = cy + m, fora = 0x90000000, cor = 0xE0E8F0EA, l = m / 5;
			g.fill(0, 0, x0, h, fora);
			g.fill(x1, 0, w, h, fora);
			g.fill(x0, 0, x1, y0, fora);
			g.fill(x0, y1, x1, h, fora);
			for (int i = 0; i < 4; i++) {
				int x = i % 2 == 0 ? x0 : x1, y = i < 2 ? y0 : y1, sx = i % 2 == 0 ? 1 : -1, sy = i < 2 ? 1 : -1;
				g.fill(Math.min(x, x + sx * l), Math.min(y, y + sy * 2), Math.max(x, x + sx * l), Math.max(y, y + sy * 2), cor);
				g.fill(Math.min(x, x + sx * 2), Math.min(y, y + sy * l), Math.max(x, x + sx * 2), Math.max(y, y + sy * l), cor);
			}
			Font f = Minecraft.getInstance().font;
			g.drawCenteredString(f, Fotografia.t("disparar"), cx, y0 + 8, 0xE8F0EA);
			if (Minecraft.getInstance().player.tickCount / 10 % 2 == 0)
				g.fill(x1 - 14, y0 + 8, x1 - 8, y0 + 14, 0xFFD8281E);
		}
		if (clarao > 0)
			g.fill(0, 0, w, h, (int) (230 * Mth.clamp((clarao - parte) / 7F, 0, 1)) << 24 | 0xFFFFFF);
	}

	// ------------------------------------------------------------ disparo: depois do mundo e antes da mao e da tela
	@SubscribeEvent
	public static void desenhou(RenderLevelStageEvent event) {
		if (event.getStage() == RenderLevelStageEvent.Stage.AFTER_ENTITIES) {
			neblina0 = RenderSystem.getShaderFogStart();
			neblina1 = RenderSystem.getShaderFogEnd();
		}
		if (event.getStage() != RenderLevelStageEvent.Stage.AFTER_LEVEL || !disparou)
			return;
		disparou = false;
		clarao = 7;
		Minecraft mc = Minecraft.getInstance();
		List<Vulto> vultos = new ArrayList<>();
		int[] dono = new int[GRADE * GRADE];                                   // de quem e cada ponto da foto: ganha o que esta na frente
		float[] fundo = new float[GRADE * GRADE];
		java.util.Arrays.fill(fundo, Float.MAX_VALUE);
		for (Entity b : mc.level.entitiesForRendering())
			if ((b instanceof Mob || b instanceof Rosto) && BuiltInRegistries.ENTITY_TYPE.getKey(b.getType()).getNamespace().equals("talassofobia_teste")) {
				Vulto v = recortar(event, b, vultos.size() + 1, dono, fundo);
				if (v != null)
					vultos.add(v);
			}
		Achado melhor = null;
		String motivo = "nada";
		for (int i = 0; i < vultos.size(); i++) {
			Achado a = julgar(event, vultos.get(i), i + 1, dono, fundo);
			if (a == null)
				continue;
			if (!a.motivo.isEmpty())
				motivo = a.motivo;
			else if (melhor == null || a.nota > melhor.nota)
				melhor = a;
		}
		try {
			float[][][] foto = copiarTela(mc);
			revelar(foto);
			boolean cheia = melhor != null && melhor.nota > 0.3F && mc.level.getEntity(melhor.numero) instanceof Mob q && Gigante.tem(q);   // tao grande que so cabe um pedaco dele
			if (melhor != null && !cheia && contraste(foto, melhor) < 7) {                // medido na foto pronta: se da para ver nela, vale
				melhor = null;
				motivo = "escuro";
			}
			com.mojang.logging.LogUtils.getLogger().info("foto: bichos {} reconhecido {} motivo {}", vultos.stream().map(v -> v.bicho.getType().toShortString() + " " + v.pontos + " pontos").toList(), melhor == null ? "nenhum" : melhor.nota, motivo);
			mc.player.playSound(SoundEvents.IRON_TRAPDOOR_CLOSE, 0.5F, 2);
			PacketDistributor.sendToServer(new Fotografia.Tirada(jpeg(papel(foto)), melhor == null ? -1 : melhor.numero, melhor == null ? motivo : ""));
		} catch (IOException x) {
			com.mojang.logging.LogUtils.getLogger().warn("foto falhou", x);
		}
	}

	/** recebe os cantos das faces do modelo em vez de desenhar: de 4 em 4 */
	private static class Pontos implements VertexConsumer {
		final List<Vector3f> lista = new ArrayList<>();

		public VertexConsumer addVertex(float x, float y, float z) {
			lista.add(new Vector3f(x, y, z));
			return this;
		}

		public VertexConsumer setColor(int r, int g, int b, int a) {
			return this;
		}

		public VertexConsumer setUv(float u, float v) {
			return this;
		}

		public VertexConsumer setUv1(int u, int v) {
			return this;
		}

		public VertexConsumer setUv2(int u, int v) {
			return this;
		}

		public VertexConsumer setNormal(float x, float y, float z) {
			return this;
		}
	}

	private static final int GRADE = 120;                                      // a foto e conferida em 120 x 120 pontos

	/** pontos = quantos pontos da foto ele ocuparia sozinho; dentro = que parte do corpo cabe na foto */
	private record Vulto(Entity bicho, int pontos, float dentro) {
	}

	/** passa o corpo do bicho para a grade da foto. null = nao aparece */
	@SuppressWarnings("unchecked")
	private static Vulto recortar(RenderLevelStageEvent event, Entity b, int numero, int[] dono, float[] fundo) {
		Minecraft mc = Minecraft.getInstance();
		Vec3 olho = event.getCamera().getPosition();
		if (!Gigante.tem(b) && !mc.getEntityRenderDispatcher().shouldRender(b, event.getFrustum(), olho.x, olho.y, olho.z))
			return null;
		float parte = event.getPartialTick().getGameTimeDeltaPartialTick(!mc.level.tickRateManager().isEntityFrozen(b));
		Pontos corpo = new Pontos();
		PoseStack p = new PoseStack();
		Vec3 onde = b.getPosition(parte).subtract(olho);
		p.translate(onde.x, onde.y, onde.z);
		Gigante.Desenho.medir(() -> ((EntityRenderer<Entity>) mc.getEntityRenderDispatcher().getRenderer(b)).render(b, Mth.lerp(parte, b.yRotO, b.getYRot()), parte, p, tipo -> corpo, LightTexture.FULL_BRIGHT));
		Quaternionf vira = new Quaternionf(event.getCamera().rotation()).conjugate();
		float lente = event.getProjectionMatrix().m11() / QUADRO;
		int faces = corpo.lista.size() / 4, dentro = 0, pontos = 0;
		boolean[] meu = new boolean[GRADE * GRADE];
		float[][] c = new float[4][3];
		for (int i = 0; i < faces; i++) {
			boolean atras = false;
			for (int n = 0; n < 4; n++) {
				Vector3f q = vira.transform(corpo.lista.get(i * 4 + n));
				atras |= q.z > -0.1F;
				c[n][0] = (q.x * lente / -q.z + 1) / 2 * GRADE;                    // coluna, linha e distancia
				c[n][1] = (1 - q.y * lente / -q.z) / 2 * GRADE;
				c[n][2] = -q.z;
			}
			if (atras)
				continue;
			if (c[0][0] >= 0 && c[0][0] < GRADE && c[0][1] >= 0 && c[0][1] < GRADE)
				dentro++;
			for (int m = 0; m < 2; m++) {                                      // dois triangulos por face
				float[] u = c[0], v = c[m + 1], o = c[m + 2];
				float area = (v[0] - u[0]) * (o[1] - u[1]) - (o[0] - u[0]) * (v[1] - u[1]);
				if (Math.abs(area) < 1e-5F)
					continue;
				int x0 = Math.max(0, Mth.floor(Math.min(u[0], Math.min(v[0], o[0])))), x1 = Math.min(GRADE - 1, Mth.floor(Math.max(u[0], Math.max(v[0], o[0]))));
				int y0 = Math.max(0, Mth.floor(Math.min(u[1], Math.min(v[1], o[1])))), y1 = Math.min(GRADE - 1, Mth.floor(Math.max(u[1], Math.max(v[1], o[1]))));
				for (int y = y0; y <= y1; y++)
					for (int x = x0; x <= x1; x++) {
						float px = x + 0.5F, py = y + 0.5F;
						float k1 = ((px - u[0]) * (o[1] - u[1]) - (o[0] - u[0]) * (py - u[1])) / area, k2 = ((v[0] - u[0]) * (py - u[1]) - (px - u[0]) * (v[1] - u[1])) / area;
						if (k1 < 0 || k2 < 0 || k1 + k2 > 1)
							continue;
						float z = 1 / ((1 - k1 - k2) / u[2] + k1 / v[2] + k2 / o[2]);
						int g = y * GRADE + x;
						if (!meu[g]) {
							meu[g] = true;
							pontos++;
						}
						if (z < fundo[g]) {
							fundo[g] = z;
							dono[g] = numero;
						}
					}
			}
		}
		return pontos == 0 ? null : new Vulto(b, pontos, (float) dentro / faces);
	}

	/** motivo vazio = da para reconhecer */
	private static Achado julgar(RenderLevelStageEvent event, Vulto v, int numero, int[] dono, float[] fundo) {
		Minecraft mc = Minecraft.getInstance();
		Vec3 olho = event.getCamera().getPosition();
		Quaternionf vira = event.getCamera().rotation();
		float lente = event.getProjectionMatrix().m11() / QUADRO;
		List<Vector3f> claros = new ArrayList<>();
		int naFrente = 0, x0 = GRADE, x1 = 0, y0 = GRADE, y1 = 0;
		for (int g = 0; g < dono.length; g++) {
			if (dono[g] != numero)
				continue;
			naFrente++;
			int x = g % GRADE, y = g / GRADE;
			float z = fundo[g];
			Vector3f q = vira.transform(new Vector3f(((x + 0.5F) / GRADE * 2 - 1) * z / lente, (1 - (y + 0.5F) / GRADE * 2) * z / lente, -z));
			float f = Mth.clamp((q.length() - neblina0) / (neblina1 * (Gigante.tem(v.bicho) ? Gigante.neblina(Minecraft.getInstance().player) : 1) - neblina0), 0, 1);
			if (f * f * (3 - 2 * f) > 0.93F)                                   // a agua ja escondeu este ponto
				continue;
			claros.add(q);
			x0 = Math.min(x0, x);
			x1 = Math.max(x1, x + 1);
			y0 = Math.min(y0, y);
			y1 = Math.max(y1, y + 1);
		}
		if (naFrente < v.pontos * 0.3F)
			return new Achado(v.bicho.getId(), 0, "tapado", 0, 0, 0, 0);
		if (claros.size() < naFrente * 0.4F || Math.max(x1 - x0, y1 - y0) < GRADE * 0.13F)
			return new Achado(v.bicho.getId(), 0, "longe", 0, 0, 0, 0);
		int livres = 0, provas = Math.min(120, claros.size());
		for (int i = 0; i < provas; i++) {                                     // blocos na frente; vidro e agua deixam ver
			Vector3f q = claros.get((int) ((long) i * claros.size() / provas));
			if (mc.level.clip(new ClipContext(olho, olho.add(q.x * 0.98, q.y * 0.98, q.z * 0.98), ClipContext.Block.VISUAL, ClipContext.Fluid.NONE, mc.player)).getType() == HitResult.Type.MISS)
				livres++;
		}
		float livre = (float) livres / provas, area = claros.size() * livre / dono.length;
		if (livre < 0.3F)
			return new Achado(v.bicho.getId(), 0, "tapado", 0, 0, 0, 0);
		if (v.dentro < 0.3F && area < 0.08F)                                   // so um pedaco: vale se ele ocupa bastante a foto
			return new Achado(v.bicho.getId(), 0, "cortado", 0, 0, 0, 0);
		float m = GRADE / 2F;
		return new Achado(v.bicho.getId(), area, "", x0 / m - 1, 1 - y1 / m, x1 / m - 1, 1 - y0 / m);
	}
	// ------------------------------------------------------------ imagem
	private static float[][][] copiarTela(Minecraft mc) {
		try (NativeImage tela = Screenshot.takeScreenshot(mc.getMainRenderTarget())) {
			int w = tela.getWidth(), h = tela.getHeight(), n = Fotografia.LADO;
			double lado = Math.min(w, h * QUADRO), ox = (w - lado) / 2, oy = (h - lado) / 2;
			float[][][] f = new float[n][n][3];
			for (int y = 0; y < n; y++)
				for (int x = 0; x < n; x++) {
					int a0 = (int) (ox + x * lado / n), a1 = Math.max(a0 + 1, (int) (ox + (x + 1) * lado / n)), b0 = (int) (oy + y * lado / n), b1 = Math.max(b0 + 1, (int) (oy + (y + 1) * lado / n));
					for (int b = b0; b < b1; b++)
						for (int a = a0; a < a1; a++) {
							int c = tela.getPixelRGBA(Math.min(a, w - 1), Math.min(b, h - 1));
							for (int k = 0; k < 3; k++)
								f[y][x][k] += c >> 8 * k & 255;
						}
					for (int k = 0; k < 3; k++)
						f[y][x][k] /= (a1 - a0) * (b1 - b0);
				}
			return f;
		}
	}

	private static float brilho(float[] c) {
		return c[0] * 0.3F + c[1] * 0.59F + c[2] * 0.11F;
	}

	/** quanto o brilho varia no pedaco da foto onde o bicho esta: quase nada = nao se ve bicho nenhum */
	private static float contraste(float[][][] f, Achado a) {
		int n = Fotografia.LADO, q = 0;
		double soma = 0, soma2 = 0;
		for (int y = Mth.floor((1 - a.y1) / 2 * n); y < (1 - a.y0) / 2 * n; y++)
			for (int x = Mth.floor((1 + a.x0) / 2 * n); x < (1 + a.x1) / 2 * n; x++) {
				float b = brilho(f[Mth.clamp(y, 0, n - 1)][Mth.clamp(x, 0, n - 1)]);
				soma += b;
				soma2 += b * b;
				q++;
			}
		return q == 0 ? 0 : (float) Math.sqrt(Math.max(0, soma2 / q - soma / q * (soma / q)));
	}

	/** clareia fotos escuras, escurece os cantos e poe um pouco de grao de filme */
	private static void revelar(float[][][] f) {
		int n = Fotografia.LADO;
		float[] todos = new float[n * n];
		for (int i = 0; i < todos.length; i++)
			todos[i] = brilho(f[i / n][i % n]);
		java.util.Arrays.sort(todos);
		float preto = todos[n * n / 100] * 0.7F, branco = Math.max(45, todos[n * n * 99 / 100] - preto) * 1.1F;      // escuro de verdade continua escuro
		for (float[][] linha : f)
			for (float[] c : linha)
				for (int i = 0; i < 3; i++)
					c[i] = (float) Math.pow(Math.max(0, c[i] - preto) / branco, 0.62) * 235;
	}

	private static BufferedImage papel(float[][][] f) {
		int n = Fotografia.LADO;
		BufferedImage im = new BufferedImage(n, n, BufferedImage.TYPE_INT_RGB);
		var r = new java.util.Random();
		for (int y = 0; y < n; y++)
			for (int x = 0; x < n; x++) {
				double dx = 2.0 * x / n - 1, dy = 2.0 * y / n - 1, canto = 1 - 0.22 * (dx * dx + dy * dy), grao = r.nextGaussian() * 3;
				int c = 0;
				for (int k = 0; k < 3; k++)
					c = c << 8 | Mth.clamp((int) (f[y][x][k] * canto + grao), 0, 255);
				im.setRGB(x, y, c);
			}
		return im;
	}

	private static byte[] jpeg(BufferedImage im) throws IOException {
		for (float q = 0.9F;; q -= 0.15F) {
			var saida = new ByteArrayOutputStream();
			var w = ImageIO.getImageWritersByFormatName("jpg").next();
			var como = w.getDefaultWriteParam();
			como.setCompressionMode(ImageWriteParam.MODE_EXPLICIT);
			como.setCompressionQuality(q);
			try (var o = ImageIO.createImageOutputStream(saida)) {
				w.setOutput(o);
				w.write(null, new IIOImage(im, null, null), como);
			}
			w.dispose();
			if (saida.size() <= Fotografia.MAXIMO || q < 0.3F)
				return saida.toByteArray();
		}
	}

	// ------------------------------------------------------------ fotos que ja chegaram do servidor
	private static final Map<UUID, ResourceLocation> FOTOS = new HashMap<>();
	private static final Map<UUID, Long> PEDIDAS = new HashMap<>();

	private static ResourceLocation textura(ItemStack p) {
		if (p.is(Aparelhos.LEITURA)) {
			String n = Fotografia.dados(p).getString("bicho");
			return n.isEmpty() ? null : Fotografia.id("textures/item/leitura_" + n + ".png");
		}
		UUID u = Fotografia.qual(p);
		if (u == null)
			return null;
		ResourceLocation t = FOTOS.get(u);
		long agora = System.currentTimeMillis();
		if (t == null && Minecraft.getInstance().getConnection() != null && agora - PEDIDAS.getOrDefault(u, 0L) > 5000) {
			PEDIDAS.put(u, agora);
			PacketDistributor.sendToServer(new Fotografia.Pedido(u));
		}
		return t;
	}

	static void chegou(UUID u, byte[] dados) {
		try {
			BufferedImage im = ImageIO.read(new ByteArrayInputStream(dados));
			if (im == null || FOTOS.containsKey(u))
				return;
			NativeImage n = new NativeImage(im.getWidth(), im.getHeight(), false);
			for (int y = 0; y < im.getHeight(); y++)
				for (int x = 0; x < im.getWidth(); x++) {
					int c = im.getRGB(x, y);
					n.setPixelRGBA(x, y, 0xFF000000 | (c & 255) << 16 | c & 0xFF00 | c >> 16 & 255);
				}
			ResourceLocation id = Fotografia.id("foto/" + u);
			Minecraft.getInstance().getTextureManager().register(id, new DynamicTexture(n));
			FOTOS.put(u, id);
		} catch (IOException x) {
			com.mojang.logging.LogUtils.getLogger().warn("foto {} estragada", u, x);
		}
	}

	@SubscribeEvent
	public static void saiu(ClientPlayerNetworkEvent.LoggingOut event) {
		FOTOS.values().forEach(Minecraft.getInstance().getTextureManager()::release);
		FOTOS.clear();
		PEDIDAS.clear();
	}

	// ------------------------------------------------------------ papel na mao, no inventario, na moldura e em tela cheia
	private static final ResourceLocation PAPEL = Fotografia.id("textures/item/foto_papel.png");

	private static class Papel extends BlockEntityWithoutLevelRenderer {
		Papel() {
			super(Minecraft.getInstance().getBlockEntityRenderDispatcher(), Minecraft.getInstance().getEntityModels());
		}

		private static void folha(PoseStack p, VertexConsumer b, float x0, float y0, float x1, float y1, float z, boolean costas, int luz, int por) {
			float n = costas ? -1 : 1;
			float[][] c = {{x0, y0, 0, 1}, {x1, y0, 1, 1}, {x1, y1, 1, 0}, {x0, y1, 0, 0}};
			for (int i = 0; i < 4; i++) {
				float[] v = c[costas ? 3 - i : i];
				b.addVertex(p.last(), v[0], v[1], z).setColor(-1).setUv(v[2], v[3]).setOverlay(por).setLight(luz).setNormal(p.last(), 0, 0, n);
			}
		}

		@Override
		public void renderByItem(ItemStack s, ItemDisplayContext como, PoseStack p, MultiBufferSource b, int luz, int por) {
			if (como != ItemDisplayContext.GUI)                                // no escuro da agua ainda da para ver a foto na mao
				luz = LightTexture.pack(Math.max(LightTexture.block(luz), 9), LightTexture.sky(luz));
			var papel = b.getBuffer(RenderType.entityCutout(PAPEL));
			folha(p, papel, 0.12F, 0.04F, 0.88F, 0.96F, 0.505F, false, luz, por);
			folha(p, papel, 0.12F, 0.04F, 0.88F, 0.96F, 0.495F, true, luz, por);
			ResourceLocation t = textura(s);
			if (t != null)
				folha(p, b.getBuffer(RenderType.entityCutout(t)), 0.18F, 0.26F, 0.82F, 0.9F, 0.51F, false, luz, por);
			if (como == ItemDisplayContext.GUI)                                // no quadradinho do inventario a letra nao daria para ler
				return;
			Font f = Minecraft.getInstance().font;
			Component n = Fotografia.nome(s);
			float tam = Math.min(0.0095F, 0.66F / f.width(n));
			p.pushPose();
			p.translate(0.5F, 0.15F, 0.512F);
			p.scale(tam, -tam, tam);
			f.drawInBatch(n, -f.width(n) / 2F, -4, 0xFF26282C, false, p.last().pose(), b, Font.DisplayMode.POLYGON_OFFSET, 0, luz);
			p.popPose();
		}
	}

	/** papel meio transparente com o nome do que falta */
	static void fantasma(PoseStack p, MultiBufferSource b, int forca, Component nome) {
		p.pushPose();
		p.translate(-0.5F, -0.5F, -0.5F);
		VertexConsumer v = b.getBuffer(RenderType.entityTranslucent(PAPEL));
		float[][] c = {{0.12F, 0.04F, 0, 1}, {0.88F, 0.04F, 1, 1}, {0.88F, 0.96F, 1, 0}, {0.12F, 0.96F, 0, 0}};
		for (float[] q : c)
			v.addVertex(p.last(), q[0], q[1], 0.5F).setColor(70, 150, 170, forca).setUv(q[2], q[3]).setOverlay(net.minecraft.client.renderer.texture.OverlayTexture.NO_OVERLAY).setLight(LightTexture.FULL_BRIGHT).setNormal(p.last(), 0, 0, 1);
		Font f = Minecraft.getInstance().font;
		p.translate(0.5F, 0.55F, 0.52F);
		p.scale(0.02F, -0.02F, 0.02F);
		f.drawInBatch(nome, -f.width(nome) / 2F, -4, 0xFF9FD4E0, false, p.last().pose(), b, Font.DisplayMode.POLYGON_OFFSET, 0, LightTexture.FULL_BRIGHT);
		p.popPose();
	}

	static void abrir(ItemStack p) {
		Minecraft.getInstance().setScreen(new Tela(p.copy()));
	}

	private static class Tela extends Screen {
		private final ItemStack foto;

		Tela(ItemStack foto) {
			super(foto.getHoverName());
			this.foto = foto;
		}

		@Override
		public void render(GuiGraphics g, int mx, int my, float parte) {
			super.render(g, mx, my, parte);
			int h = Math.round(height * 0.88F), w = Math.round(h * 0.76F / 0.92F), x = (width - w) / 2, y = (height - h) / 2, lado = Math.round(w * 0.64F / 0.76F), m = (w - lado) / 2;
			g.blit(PAPEL, x, y, w, h, 0, 0, 76, 92, 76, 92);
			ResourceLocation t = textura(foto);
			if (t == null)
				g.fill(x + m, y + m, x + m + lado, y + m + lado, 0xFF14181C);
			else
				g.blit(t, x + m, y + m, lado, lado, 0, 0, 1, 1, 1, 1);
			Component n = Fotografia.nome(foto), dia = Fotografia.t("dia", Fotografia.dados(foto).getInt("dia"));
			int base = y + m + lado, sobra = y + h - base;
			g.drawString(font, n, width / 2 - font.width(n) / 2, base + sobra / 2 - 10, 0xFF26282C, false);
			g.drawString(font, dia, width / 2 - font.width(dia) / 2, base + sobra / 2 + 2, 0xFF77746A, false);
		}

		@Override
		public boolean isPauseScreen() {
			return false;
		}
	}
}