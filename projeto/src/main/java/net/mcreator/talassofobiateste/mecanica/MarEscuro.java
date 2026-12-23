package net.mcreator.talassofobiateste.mecanica;

import net.minecraft.client.Minecraft;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.Mth;
import net.minecraft.world.level.dimension.DimensionType;
import net.minecraft.world.level.material.FogType;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.ViewportEvent;

/** Agua do mundo do mod: verde-azulada em cima e quase preta no fundo, sem o clareamento que o jogo faz sozinho. */
@EventBusSubscriber(Dist.CLIENT)
public class MarEscuro {
	private static final ResourceKey<DimensionType> MAR = ResourceKey.create(Registries.DIMENSION_TYPE, ResourceLocation.parse("talassofobia_teste:mar"));
	private static final double SUPERFICIE = 320;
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
		boolean mascara = Minecraft.getInstance().player != null && Minecraft.getInstance().player.getItemBySlot(net.minecraft.world.entity.EquipmentSlot.HEAD).is(Mergulho.MASCARA);
		event.setFarPlaneDistance(f[4] * (mascara ? 1.4F : 1));                  // a mascara deixa ver mais longe
		event.setCanceled(true);
	}
}