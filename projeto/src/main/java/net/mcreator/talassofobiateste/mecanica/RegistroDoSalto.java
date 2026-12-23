package net.mcreator.talassofobiateste.mecanica;

import net.minecraft.core.particles.SimpleParticleType;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceLocation;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.registries.RegisterEvent;

@EventBusSubscriber(bus = EventBusSubscriber.Bus.MOD)
public class RegistroDoSalto {
	public static final SimpleParticleType ESPUMA = new SimpleParticleType(true);

	@SubscribeEvent
	public static void registrar(RegisterEvent event) {
		event.register(Registries.PARTICLE_TYPE, ResourceLocation.parse("talassofobia_teste:espuma"), () -> ESPUMA);
	}
}