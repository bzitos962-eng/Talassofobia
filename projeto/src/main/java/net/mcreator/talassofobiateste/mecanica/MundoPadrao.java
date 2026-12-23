package net.mcreator.talassofobiateste.mecanica;

import java.util.stream.IntStream;

import net.minecraft.client.gui.components.CycleButton;
import net.minecraft.client.gui.components.Tooltip;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.gui.screens.worldselection.CreateWorldScreen;
import net.minecraft.core.registries.Registries;
import net.minecraft.Util;
import net.minecraft.network.chat.CommonComponents;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.FastColor;
import net.minecraft.world.level.levelgen.presets.WorldPreset;
import net.minecraft.world.level.levelgen.presets.WorldPresets;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.ScreenEvent;

/** Ao criar um mundo, o tipo Talassofobia ja vem escolhido; da para trocar no botao "Tipo de mundo". */
@EventBusSubscriber(Dist.CLIENT)
public class MundoPadrao {
	private static final ResourceKey<WorldPreset> MAR = ResourceKey.create(Registries.WORLD_PRESET, ResourceLocation.parse("talassofobia_teste:mar"));
	private static Screen feita;
	private static CycleButton<Integer> quantos;
	private static boolean mexeu;

	/** o botao so aparece na aba "Jogo", embaixo de "Permitir comandos", e so no mundo Talassofobia */
	@SubscribeEvent
	public static void lugarDoBotao(ScreenEvent.Render.Pre event) {
		if (!(event.getScreen() instanceof CreateWorldScreen c) || quantos == null)
			return;
		String comandos = Component.translatable("selectWorld.allowCommands.new").getString();
		var tipo = c.getUiState().getWorldType().preset();
		quantos.visible = false;
		if (tipo != null && tipo.is(MAR))
			for (var w : c.children())
				if (w instanceof CycleButton<?> b && b != quantos && b.getMessage().getString().startsWith(comandos)) {
					quantos.setRectangle(b.getWidth(), b.getHeight(), b.getX(), b.getY() + b.getHeight() + 8);
					quantos.visible = true;
					int cor = mexeu ? 0xFF4040 : FastColor.ARGB32.lerp(pulso(), 0xFFFF2020, 0xFFFFD040) & 0xFFFFFF;
					quantos.setMessage(CommonComponents.optionNameValue(Component.translatable("jogadores.talassofobia.botao"), Component.literal(String.valueOf(quantos.getValue())).withStyle(e -> e.withColor(cor).withBold(true))));
					break;
				}
	}

	/** vai e volta de 0 a 1, uma vez por segundo */
	private static float pulso() {
		return 0.5F + 0.5F * (float) Math.sin(Util.getMillis() / 1000.0 * 2 * Math.PI);
	}

	/** brilho vermelho em volta do botao, para ninguem esquecer de escolher; para quando a pessoa clica nele */
	@SubscribeEvent
	public static void brilho(ScreenEvent.Render.Post event) {
		if (!(event.getScreen() instanceof CreateWorldScreen) || quantos == null || !quantos.visible || mexeu)
			return;
		for (int i = 1; i <= 3; i++)
			event.getGuiGraphics().renderOutline(quantos.getX() - i, quantos.getY() - i, quantos.getWidth() + 2 * i, quantos.getHeight() + 2 * i, (int) ((60 + 195 * pulso()) / i) << 24 | 0xFF3030);
	}

	@SubscribeEvent
	public static void abriu(ScreenEvent.Init.Post event) {
		if (!(event.getScreen() instanceof CreateWorldScreen c) || feita == c)
			return;
		Jogadores.escolhido = 1;
		mexeu = false;
		quantos = CycleButton.<Integer>builder(n -> Component.literal(String.valueOf(n))).withValues(IntStream.rangeClosed(1, Jogadores.MAX).boxed().toList()).withInitialValue(1)
				.withTooltip(n -> Tooltip.create(Component.translatable("jogadores.talassofobia.dica")))
				.create(0, 0, 210, 20, Component.translatable("jogadores.talassofobia.botao"), (b, n) -> {
					Jogadores.escolhido = n;
					mexeu = true;
				});
		quantos.visible = false;
		event.addListener(quantos);
		feita = c;                                                             // so uma vez por tela: depois vale o que a pessoa escolher
		var u = c.getUiState();
		if (u.getWorldType().preset() != null && u.getWorldType().preset().is(WorldPresets.NORMAL))
			u.getNormalPresetList().stream().filter(t -> t.preset() != null && t.preset().is(MAR)).findFirst().ifPresent(u::setWorldType);
	}
}