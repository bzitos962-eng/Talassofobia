package net.mcreator.talassofobiateste.mecanica;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.resources.sounds.AbstractTickableSoundInstance;
import net.minecraft.client.resources.sounds.SoundInstance;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundSource;
import net.minecraft.util.Mth;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.ClientPlayerNetworkEvent;
import net.neoforged.neoforge.client.event.ClientTickEvent;
import net.neoforged.neoforge.client.event.RenderGuiEvent;
import net.neoforged.neoforge.client.event.RenderHandEvent;

/** A parte da cena final que so existe na tela: escurecer, faixas de cinema, legendas, motor e o FIM. Os tempos batem com os de Final. */
@EventBusSubscriber(Dist.CLIENT)
public class CenaFinal {
	private static final int[][] LEGENDAS = {{85, 185}, {215, 315}, {560, 690}};
	private static int t = -1, qual = 1;

	static boolean passando() {
		return t >= 0;
	}

	static void ligar(int q) {
		Seguir.ligar(q == 4);
		if (q == 4)
			return;
		Engolir.Tela.ligar(q == 3);
		Isca.Tela.ligar(q == 5);
		Chegada.Tela.ligar(q == 6);
		if (q == 5 || q == 6) {                                                            // o tubarao pendurado sendo levado, ver Isca
			t = -1;
			return;
		}
		if (q == 3) {                                                            // o preto vem depois, ver Engolir
			Minecraft.getInstance().setScreen(null);
			t = -1;
			return;
		}
		t = q > 0 ? 0 : -1;
		qual = Math.max(1, q);
		if (q > 0)
			Minecraft.getInstance().setScreen(null);
	}

	/** o mesmo que "salvar e sair"; da para entrar de novo no mundo e continuar */
	private static void menuInicial() {
		Minecraft mc = Minecraft.getInstance();
		if (mc.level == null)
			return;
		boolean local = mc.isLocalServer();
		mc.level.disconnect();
		if (local)
			mc.disconnect(new net.minecraft.client.gui.screens.GenericMessageScreen(Component.translatable("menu.savingLevel")));
		else
			mc.disconnect();
		mc.setScreen(new net.minecraft.client.gui.screens.TitleScreen());
	}

	/** quem esta na cena nao anda */
	@SubscribeEvent
	public static void parado(net.neoforged.neoforge.client.event.MovementInputUpdateEvent event) {
		if (t < 0 || qual == 2 && t > Final.SAI)
			return;
		var i = event.getInput();
		i.forwardImpulse = i.leftImpulse = 0;
		i.jumping = i.shiftKeyDown = false;
	}

	@SubscribeEvent
	public static void saiu(ClientPlayerNetworkEvent.LoggingOut event) {
		t = -1;
	}

	@SubscribeEvent
	public static void aCadaTick(ClientTickEvent.Post event) {
		Minecraft mc = Minecraft.getInstance();
		if (t < 0 || mc.isPaused() || mc.player == null)
			return;
		t++;
		if (qual == 2) {
			if (t >= Final.SAI) {
				t = -1;
				mc.tell(CenaFinal::menuInicial);                                 // fora do tick: sair do mundo no meio dele daria erro
			}
			return;
		}
		if (t == 20)
			mc.getSoundManager().play(new Motor());
		if (mc.player.getVehicle() instanceof Barco b) {
			var r = b.level().random;
			for (int i = 0; i < 6; i++)                                            // esteira na popa
				b.level().addParticle(i == 0 && t % 4 == 0 ? ParticleTypes.CLOUD : ParticleTypes.SPLASH, b.getX() + r.nextGaussian() * 0.9, SaltoDoLeviata.SUPERFICIE + 0.15, b.getZ() + 6 + r.nextDouble() * 2, r.nextGaussian() * 0.05, 0.03, 0.08);
		}
		if (t > Final.ACABA + 40)
			t = -1;
	}

	private static float escuro(float a) {
		if (qual == 2)
			return Mth.clamp(a < Final.SAI ? a / 3 : 1 - (a - Final.SAI) / 35, 0, 1);
		if (a < Final.ESCURECE)
			return Mth.clamp(a < 40 ? a / 20 : 1 - (a - 40) / 40, 0, 1);
		return Mth.clamp(a < Final.VOLTA + 15 ? (a - Final.ESCURECE) / 30 : 1 - (a - Final.VOLTA - 15) / 35, 0, 1);
	}

	/** aparece e some devagar */
	private static int forca(float a, float de, float ate) {
		return (int) (255 * Mth.clamp(Math.min((a - de) / 15, (ate - a) / 15), 0, 1));
	}

	/** texto grande quebrado em linhas; devolve onde ele acaba */
	private static float bloco(GuiGraphics g, String chave, float y, float tam, int cor, int forca) {
		Font f = Minecraft.getInstance().font;
		for (var l : f.split(Component.translatable("final.talassofobia." + chave), (int) (g.guiWidth() * 0.78F / tam))) {
			if (forca >= 8) {
				g.pose().pushPose();
				g.pose().translate(g.guiWidth() / 2F, y, 0);
				g.pose().scale(tam, tam, 1);
				g.drawString(f, l, -f.width(l) / 2, 0, forca << 24 | cor, false);
				g.pose().popPose();
			}
			y += 12 * tam;
		}
		return y;
	}

	private static void linha(GuiGraphics g, String chave, float y, float tam, int cor, int forca) {
		if (forca < 8)                                                           // o jogo trata letra quase transparente como opaca
			return;
		Font f = Minecraft.getInstance().font;
		Component c = Component.translatable("final.talassofobia." + chave);
		g.pose().pushPose();
		g.pose().translate(g.guiWidth() / 2F, y, 0);
		g.pose().scale(tam, tam, 1);
		g.drawString(f, c, -f.width(c) / 2, 0, forca << 24 | cor, true);
		g.pose().popPose();
	}

	@SubscribeEvent
	public static void tela(RenderGuiEvent.Pre event) {
		if (t < 0)
			return;
		event.setCanceled(true);
		GuiGraphics g = event.getGuiGraphics();
		float a = t + event.getPartialTick().getGameTimeDeltaPartialTick(false);
		int w = g.guiWidth(), h = g.guiHeight(), faixa = (int) (h * 0.11F);
		if (qual == 2) {
			g.fill(0, 0, w, h, (int) (255 * escuro(a)) << 24);
			int le = (int) (255 * Mth.clamp(Math.min((a - 25) / 20, 1 - (a - Final.SOME) / 60), 0, 1));
			float y = h * 0.24F;
			for (String c : new String[]{"ganancia1", "ganancia2", "ganancia3"})
				y = bloco(g, c, y, 1.6F, 0xE8E0C8, le) + 7;
			bloco(g, "dois", Math.max(y + 12, h * 0.72F), 1.3F, 0xB23A2E, le);
			linha(g, "obrigado", h * 0.45F, 2.2F, 0xE8E0C8, forca(a, Final.OBRIGADO, Final.SAI));
			linha(g, "feito", h * 0.45F + 32, 1.3F, 0x7FA6AE, forca(a, Final.OBRIGADO + 12, Final.SAI));
			return;
		}
		if (a > 40 && a < Final.VOLTA) {
			g.fill(0, 0, w, faixa, 0xFF000000);
			g.fill(0, h - faixa, w, h, 0xFF000000);
		}
		g.fill(0, 0, w, h, (int) (255 * escuro(a)) << 24);
		for (int i = 0; i < LEGENDAS.length; i++)
			linha(g, "" + (i + 1), h - faixa - 16, 1, 0xF2EBD8, forca(a, LEGENDAS[i][0], LEGENDAS[i][1]));
		int some = Final.VOLTA - 125;
		linha(g, "fim", h * 0.32F, 5, 0xE8E0C8, forca(a, Final.ESCURECE + 35, some));
		linha(g, "mar", h * 0.54F, 1.3F, 0x7FA6AE, forca(a, Final.ESCURECE + 60, some));
		linha(g, "um", h * 0.72F, 1.3F, 0x6FA889, forca(a, Final.ESCURECE + 60, some));
		linha(g, "obrigado", h * 0.45F, 2.2F, 0xE8E0C8, forca(a, some + 15, Final.VOLTA + 5));
		linha(g, "feito", h * 0.45F + 32, 1.3F, 0x7FA6AE, forca(a, some + 27, Final.VOLTA + 5));
	}

	@SubscribeEvent
	public static void mao(RenderHandEvent event) {
		if (t >= 0)
			event.setCanceled(true);
	}

	private static class Motor extends AbstractTickableSoundInstance {
		Motor() {
			super(SoundEvent.createVariableRangeEvent(ResourceLocation.fromNamespaceAndPath("talassofobia_mundo", "motor_barco")), SoundSource.AMBIENT, SoundInstance.createUnseededRandom());
			looping = true;
			delay = 0;
			relative = true;
			attenuation = SoundInstance.Attenuation.NONE;
			volume = 0.02F;
			pitch = 0.7F;
		}

		@Override
		public boolean canStartSilent() {
			return true;
		}

		@Override
		public void tick() {
			boolean vai = t >= 0 && t < Final.ESCURECE + 20;
			volume = Mth.clamp(volume + (vai ? 0.012F : -0.02F), 0, 0.55F);
			pitch = Math.min(1, pitch + 0.002F);
			if (!vai && volume <= 0)
				stop();
		}
	}
}