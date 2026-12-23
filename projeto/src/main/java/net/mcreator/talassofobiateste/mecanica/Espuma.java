package net.mcreator.talassofobiateste.mecanica;

import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.particle.ParticleRenderType;
import net.minecraft.client.particle.SpriteSet;
import net.minecraft.client.particle.TextureSheetParticle;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.RegisterParticleProvidersEvent;

/** Espuma gigante do salto: cada pedaco tem de 5 a 25 blocos, para aparecer de longe. */
@EventBusSubscriber(value = Dist.CLIENT, bus = EventBusSubscriber.Bus.MOD)
public class Espuma extends TextureSheetParticle {
	private float tamanho;

	private Espuma(ClientLevel mundo, double x, double y, double z, double vx, double vy, double vz, SpriteSet s) {
		super(mundo, x, y, z);
		setParticleSpeed(vx, vy, vz);
		pickSprite(s);
		tamanho = quadSize = 5 + random.nextFloat() * 9;
		lifetime = 130 + random.nextInt(90);
		gravity = 0.9F;
		friction = 0.985F;
		hasPhysics = false;
		alpha = 0.9F;
	}

	/** para respingo de bicho menor que o Leviata */
	void menor(float n) {
		tamanho *= n;
		scale(n);
		lifetime = (int) (lifetime * 0.45F);
	}

	/** esteira de barco: espuma pequena que boia, abre devagar e some */
	void rastro(float tam) {
		tamanho = quadSize = tam * (0.7F + random.nextFloat() * 0.6F);
		lifetime = 55 + random.nextInt(50);
		gravity = 0;
		friction = 0.94F;
		alpha = 0.8F;
	}

	@Override
	public void tick() {
		super.tick();
		float p = (float) age / lifetime;
		quadSize = tamanho * (0.6F + 1.1F * p);
		alpha = 0.9F * Math.min(1, (1 - p) * 2);
		if (yd < 0 && y < SaltoDoLeviata.SUPERFICIE - 0.5)
			remove();
	}

	@Override
	public net.minecraft.world.phys.AABB getRenderBoundingBox(float parte) {
		return net.minecraft.world.phys.AABB.INFINITE;                         // aparece mesmo alem da distancia de renderizacao
	}

	@Override
	public ParticleRenderType getRenderType() {
		return ParticleRenderType.PARTICLE_SHEET_TRANSLUCENT;
	}

	@SubscribeEvent
	public static void registrar(RegisterParticleProvidersEvent event) {
		event.registerSpriteSet(RegistroDoSalto.ESPUMA, s -> (tipo, mundo, x, y, z, vx, vy, vz) -> new Espuma(mundo, x, y, z, vx, vy, vz, s));
	}
}