package net.mcreator.talassofobiateste.mecanica;

import net.minecraft.client.Minecraft;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.FluidTags;
import net.minecraft.util.Mth;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.level.dimension.DimensionType;
import net.minecraft.world.level.material.FogType;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.ClientTickEvent;
import net.neoforged.neoforge.client.event.ViewportEvent;
import net.neoforged.neoforge.client.extensions.common.IClientMobEffectExtensions;
import net.neoforged.neoforge.client.extensions.common.RegisterClientExtensionsEvent;

/** Agua do mundo do mod: verde-azulada em cima e quase preta no fundo, sem o clareamento que o jogo faz sozinho. */
@EventBusSubscriber(Dist.CLIENT)
public class MarEscuro {
	private static final ResourceKey<DimensionType> MAR = ResourceKey.create(Registries.DIMENSION_TYPE, ResourceLocation.parse("talassofobia_teste:mar"));
	private static final double SUPERFICIE = 320;
	/** nivel que marca a visao da mascara, para nao tirar a de uma pocao */
	private static final int NOSSO = 17;
	/** profundidade em blocos, vermelho, verde, azul, alcance da vista em blocos */
	private static final float[][] FAIXAS = {{0, 0.035F, 0.20F, 0.25F, 150}, {40, 0.012F, 0.10F, 0.15F, 135}, {110, 0.005F, 0.035F, 0.06F, 110}, {220, 0.004F, 0.016F, 0.028F, 90}};

	private static float[] faixa(ViewportEvent event) {
		var mundo = Minecraft.getInstance().level;
		if (mundo == null || event.getCamera().getFluidInCamera() != FogType.WATER || !mundo.dimensionTypeRegistration().is(MAR))
			return null;
		float p = (float) Math.max(0, SUPERFICIE - event.getCamera().getPosition().y);
		for (int i = 1; i < FAIXAS.length; i++)
			if (p < FAIXAS[i][0]) {
				float[] a = FAIXAS[i - 1], b = FAIXAS[i], r = new float[5];
				for (int c = 0; c < 5; c++)
					r[c] = Mth.lerp((p - a[0]) / (b[0] - a[0]), a[c], b[c]);
				return r;
			}
		return FAIXAS[FAIXAS.length - 1];
	}

	@SubscribeEvent
	public static void cor(ViewportEvent.ComputeFogColor event) {
		float[] f = faixa(event);
		if (f == null)
			return;
		event.setRed(f[1]);
		event.setGreen(f[2]);
		event.setBlue(f[3]);
	}

	@SubscribeEvent
	public static void alcance(ViewportEvent.RenderFog event) {
		float[] f = faixa(event);
		if (f == null)
			return;
		event.setNearPlaneDistance(2);
		Minecraft mc = Minecraft.getInstance();                                  // a mascara mostra ate o fundo, mas nao muito alem do que o jogo desenha
		event.setFarPlaneDistance(deMascara(mc.player) ? Math.max(f[4] * 1.4F, Math.min(f[4] * 2.6F, mc.options.getEffectiveRenderDistance() * 20)) : f[4]);
		event.setCanceled(true);
	}

	/** a visao da mascara tambem nao aparece na lista de efeitos do inventario */
	@EventBusSubscriber(value = Dist.CLIENT, bus = EventBusSubscriber.Bus.MOD)
	public static class SemSimbolo {
		@SubscribeEvent
		public static void registrar(RegisterClientExtensionsEvent event) {
			event.registerMobEffect(new IClientMobEffectExtensions() {
				@Override
				public boolean isVisibleInInventory(MobEffectInstance e) {
					return e.getAmplifier() != NOSSO;
				}
			}, MobEffects.NIGHT_VISION.value());
		}
	}

	private static boolean deMascara(LocalPlayer j) {
		return j != null && j.getItemBySlot(EquipmentSlot.HEAD).is(Mergulho.MASCARA);
	}

	/** com a mascara, dentro da agua, tudo fica claro como na visao noturna; so na tela da pessoa, e vale tambem com shader */
	@SubscribeEvent
	public static void clarear(ClientTickEvent.Post event) {
		LocalPlayer j = Minecraft.getInstance().player;
		if (j == null)
			return;
		boolean quer = deMascara(j) && j.isEyeInFluid(FluidTags.WATER) && j.level().dimensionTypeRegistration().is(MAR);
		MobEffectInstance tem = j.getEffect(MobEffects.NIGHT_VISION);
		if (quer && tem == null)
			j.forceAddEffect(new MobEffectInstance(MobEffects.NIGHT_VISION, MobEffectInstance.INFINITE_DURATION, NOSSO, false, false, false), null);
		else if (!quer && tem != null && tem.getAmplifier() == NOSSO)            // a de pocao ou comando fica
			j.removeEffectNoUpdate(MobEffects.NIGHT_VISION);
	}
}