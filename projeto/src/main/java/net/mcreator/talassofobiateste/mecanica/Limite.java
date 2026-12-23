package net.mcreator.talassofobiateste.mecanica;

import net.minecraft.client.Minecraft;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec3;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.ClientTickEvent;
import net.neoforged.neoforge.event.tick.PlayerTickEvent;
import net.neoforged.neoforge.network.PacketDistributor;

/** O mapa acaba a 460 blocos do meio (entre a base e a cidade): antes disso a correnteza empurra de volta e o personagem olha para a base. */
@EventBusSubscriber
public class Limite {
	private static final double X = 20, Z = 100, COMECA = 400, ACABA = 460;
	private static final ResourceLocation MAR = ResourceLocation.parse("talassofobia_teste:mar");
	private static final String AVISO = "talasso_limite";

	/** quantos blocos ja entrou na correnteza; 0 ou menos = longe dela */
	private static double passou(Entity j) {
		return Math.hypot(j.getX() - X, j.getZ() - Z) - COMECA;
	}

	private static boolean vale(Level m) {
		return m.dimensionTypeRegistration().is(MAR);
	}

	@SubscribeEvent
	public static void aCadaTick(PlayerTickEvent.Post event) {
		if (!(event.getEntity() instanceof ServerPlayer j) || !vale(j.level()) || j.isSpectator() || !j.isAlive() || Final.indo(j))
			return;
		double p = passou(j);
		CompoundTag g = Cidade.guardado(j);
		if (p < -40)
			g.remove(AVISO);
		if (p <= 0)
			return;
		if (!g.getBoolean(AVISO)) {
			g.putBoolean(AVISO, true);
			Cidade.frase(j, "fala.talassofobia.limite");
			j.playNotifySound(SoundEvents.AMBIENT_UNDERWATER_LOOP_ADDITIONS_RARE, SoundSource.AMBIENT, 1, 0.6F);
			PacketDistributor.sendToPlayer(j, new OlharPara(X, 20));
		}
		if (p > ACABA - COMECA + 6) {                                             // passou assim mesmo (comando, elytra): volta para a borda
			double k = ACABA / (p + COMECA);
			j.stopRiding();
			j.teleportTo(X + (j.getX() - X) * k, j.getY(), Z + (j.getZ() - Z) * k);
		}
	}

	@EventBusSubscriber(Dist.CLIENT)
	public static class Correnteza {
		@SubscribeEvent
		public static void empurrar(ClientTickEvent.Post event) {
			Minecraft mc = Minecraft.getInstance();
			var j = mc.player;
			if (j == null || mc.isPaused() || j.isSpectator() || !vale(j.level()) || CenaFinal.passando())
				return;
			double p = passou(j);
			if (p <= 0)
				return;
			double f = Math.min(1, p / (ACABA - COMECA));
			Vec3 volta = new Vec3(X - j.getX(), 0, Z - j.getZ()).normalize();
			Entity quem = j.getRootVehicle();
			quem.setDeltaMovement(quem.getDeltaMovement().add(volta.scale(0.012 + 0.11 * f)));
			if (j.isUnderWater())
				for (int i = 0; i < 3 + 8 * f; i++) {                                // bolhas correndo para o lado da base
					var r = j.getRandom();
					j.level().addParticle(ParticleTypes.BUBBLE, j.getX() + r.nextGaussian() * 4, j.getEyeY() + r.nextGaussian() * 2.5, j.getZ() + r.nextGaussian() * 4, volta.x * (0.5 + f), 0, volta.z * (0.5 + f));
				}
		}
	}
}