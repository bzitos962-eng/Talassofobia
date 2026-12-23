package net.mcreator.talassofobiateste.mecanica;

import net.minecraft.client.renderer.DimensionSpecialEffects;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.phys.Vec3;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.RegisterDimensionSpecialEffectsEvent;

/** Ceu normal, com as nuvens acima do mar (a agua chega na altura 320; as nuvens do jogo ficam em 192). */
@EventBusSubscriber(value = Dist.CLIENT, bus = EventBusSubscriber.Bus.MOD)
public class VisualDoMar {
	@SubscribeEvent
	public static void registrar(RegisterDimensionSpecialEffectsEvent event) {
		event.register(ResourceLocation.parse("talassofobia_teste:mar"), new DimensionSpecialEffects(440, true, DimensionSpecialEffects.SkyType.NORMAL, false, false) {
			@Override
			public Vec3 getBrightnessDependentFogColor(Vec3 cor, float luz) {
				return cor.multiply(luz * 0.94F + 0.06F, luz * 0.94F + 0.06F, luz * 0.91F + 0.09F);
			}

			@Override
			public boolean isFoggyAt(int x, int y) {
				return false;
			}
		});
	}
}