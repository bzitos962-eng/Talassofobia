package net.mcreator.talassofobiateste.mecanica;

import java.util.Map;
import java.util.WeakHashMap;
import java.util.concurrent.ConcurrentHashMap;

import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.tags.DamageTypeTags;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.MoverType;
import net.minecraft.world.phys.Vec3;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.entity.living.LivingDeathEvent;
import net.neoforged.neoforge.event.entity.living.LivingIncomingDamageEvent;
import net.neoforged.neoforge.event.tick.EntityTickEvent;

/**
 * Troca a morte padrao (cair de lado e sumir em 1 segundo) pela animacao "morte": o bicho se debate, amolece, afunda e so depois some.
 * Vale para toda entidade com os dados sincronizados "viva" e "morrendo". Quem nao tem esses dados nao muda.
 */
@EventBusSubscriber
public class MorteLonga {
	private static final int DURACAO = 160;
	private static final String TEMPO = "talasso_morte", FIM = "talasso_morte_fim";
	private static final Map<Class<?>, Object> DADOS = new ConcurrentHashMap<>();
	private static final Map<LivingEntity, DamageSource> CAUSA = new WeakHashMap<>();

	@SuppressWarnings("unchecked")
	private static EntityDataAccessor<Boolean>[] dados(LivingEntity e) {
		Object o = DADOS.computeIfAbsent(e.getClass(), c -> {
			try {
				return new EntityDataAccessor[]{(EntityDataAccessor<?>) c.getField("DATA_viva").get(null), (EntityDataAccessor<?>) c.getField("DATA_morrendo").get(null)};
			} catch (ReflectiveOperationException x) {
				return false;
			}
		});
		return o instanceof EntityDataAccessor[] a ? a : null;
	}

	@SubscribeEvent
	public static void aoMorrer(LivingDeathEvent event) {
		LivingEntity e = event.getEntity();
		if (e.level().isClientSide() || dados(e) == null || e.getPersistentData().getBoolean(FIM) || event.getSource().is(DamageTypeTags.BYPASSES_INVULNERABILITY))
			return;
		event.setCanceled(true);
		e.setHealth(1);
		if (e.getPersistentData().contains(TEMPO))
			return;
		e.getPersistentData().putInt(TEMPO, 0);
		CAUSA.put(e, event.getSource());
		e.getEntityData().set(dados(e)[0], false);
		e.getEntityData().set(dados(e)[1], true);
		e.setDeltaMovement(Vec3.ZERO);
		if (e instanceof Mob m) {
			m.setNoAi(true);
			m.setTarget(null);
		}
	}

	@SubscribeEvent
	public static void aoLevarDano(LivingIncomingDamageEvent event) {
		if (event.getEntity().getPersistentData().contains(TEMPO) && !event.getSource().is(DamageTypeTags.BYPASSES_INVULNERABILITY))
			event.setCanceled(true);
	}

	@SubscribeEvent
	public static void aCadaTick(EntityTickEvent.Post event) {
		if (!(event.getEntity() instanceof LivingEntity e) || !(e.level() instanceof ServerLevel mundo) || !e.getPersistentData().contains(TEMPO) || e.isRemoved())
			return;
		int t = e.getPersistentData().getInt(TEMPO) + 1;
		e.getPersistentData().putInt(TEMPO, t);
		if (e instanceof Mob m)
			m.ambientSoundTime = -400;                                      // morrendo nao faz mais o som de vivo
		if (t > 25)
			e.move(MoverType.SELF, new Vec3(0, -0.07 * Math.min(1, (t - 25) / 50.0), 0));
		double l = e.getBbWidth() * 0.5, a = e.getBbHeight();
		if (t % 4 == 0 && t < 110)
			mundo.sendParticles(ParticleTypes.BUBBLE_COLUMN_UP, e.getX(), e.getY() + a * 0.6, e.getZ(), t < 40 ? 10 : 3, l, a * 0.3, l, 0.05);
		if (t < DURACAO)
			return;
		mundo.sendParticles(ParticleTypes.BUBBLE_COLUMN_UP, e.getX(), e.getY() + a * 0.5, e.getZ(), 80, l * 1.6, a * 0.5, l * 1.6, 0.1);
		mundo.sendParticles(ParticleTypes.SQUID_INK, e.getX(), e.getY() + a * 0.5, e.getZ(), 40, l, a * 0.3, l, 0.03);
		e.getPersistentData().putBoolean(FIM, true);
		DamageSource causa = CAUSA.remove(e);
		e.setHealth(0);
		e.die(causa != null ? causa : e.damageSources().generic());      // solta os itens e conta a derrota
		e.discard();
	}
}