/*
 *    MCreator note: This file will be REGENERATED on each build.
 */
package net.mcreator.talassofobiateste.init;

import net.neoforged.neoforge.registries.DeferredRegister;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.event.entity.RegisterSpawnPlacementsEvent;
import net.neoforged.neoforge.event.entity.EntityAttributeCreationEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.bus.api.SubscribeEvent;

import net.minecraft.world.entity.MobCategory;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.Entity;
import net.minecraft.core.registries.Registries;

import net.mcreator.talassofobiateste.entity.*;
import net.mcreator.talassofobiateste.TalassofobiaTesteMod;

@EventBusSubscriber
public class TalassofobiaTesteModEntities {
	public static final DeferredRegister<EntityType<?>> REGISTRY = DeferredRegister.create(Registries.ENTITY_TYPE, TalassofobiaTesteMod.MODID);
	public static final DeferredHolder<EntityType<?>, EntityType<AguaVivaEntity>> AGUA_VIVA = register("agua_viva",
			EntityType.Builder.<AguaVivaEntity>of(AguaVivaEntity::new, MobCategory.WATER_CREATURE).setShouldReceiveVelocityUpdates(true).setTrackingRange(256).setUpdateInterval(3)

					.sized(12f, 18f));
	public static final DeferredHolder<EntityType<?>, EntityType<LulaGiganteEntity>> LULA_GIGANTE = register("lula_gigante",
			EntityType.Builder.<LulaGiganteEntity>of(LulaGiganteEntity::new, MobCategory.WATER_CREATURE).setShouldReceiveVelocityUpdates(true).setTrackingRange(256).setUpdateInterval(3)

					.sized(10f, 10f));
	public static final DeferredHolder<EntityType<?>, EntityType<LeviatanEntity>> LEVIATAN = register("leviatan",
			EntityType.Builder.<LeviatanEntity>of(LeviatanEntity::new, MobCategory.WATER_CREATURE).setShouldReceiveVelocityUpdates(true).setTrackingRange(256).setUpdateInterval(3)

					.sized(24f, 19f));
	public static final DeferredHolder<EntityType<?>, EntityType<TubaraoEntity>> TUBARAO = register("tubarao",
			EntityType.Builder.<TubaraoEntity>of(TubaraoEntity::new, MobCategory.WATER_CREATURE).setShouldReceiveVelocityUpdates(true).setTrackingRange(256).setUpdateInterval(3)

					.sized(10f, 8.5f));
	public static final DeferredHolder<EntityType<?>, EntityType<LulaEntity>> LULA = register("lula",
			EntityType.Builder.<LulaEntity>of(LulaEntity::new, MobCategory.WATER_CREATURE).setShouldReceiveVelocityUpdates(true).setTrackingRange(256).setUpdateInterval(3)

					.sized(6.5f, 6.5f));
	public static final DeferredHolder<EntityType<?>, EntityType<PescadorEntity>> PESCADOR = register("pescador",
			EntityType.Builder.<PescadorEntity>of(PescadorEntity::new, MobCategory.WATER_CREATURE).setShouldReceiveVelocityUpdates(true).setTrackingRange(256).setUpdateInterval(3)

					.sized(12f, 14f));
	public static final DeferredHolder<EntityType<?>, EntityType<EnguiaEntity>> ENGUIA = register("enguia",
			EntityType.Builder.<EnguiaEntity>of(EnguiaEntity::new, MobCategory.WATER_CREATURE).setShouldReceiveVelocityUpdates(true).setTrackingRange(256).setUpdateInterval(3)

					.sized(5.7f, 5.7f));
	public static final DeferredHolder<EntityType<?>, EntityType<CaranguejoEntity>> CARANGUEJO = register("caranguejo",
			EntityType.Builder.<CaranguejoEntity>of(CaranguejoEntity::new, MobCategory.WATER_CREATURE).setShouldReceiveVelocityUpdates(true).setTrackingRange(256).setUpdateInterval(3)

					.sized(14f, 14f));

	// Start of user code block custom entities
	// End of user code block custom entities
	private static <T extends Entity> DeferredHolder<EntityType<?>, EntityType<T>> register(String registryname, EntityType.Builder<T> entityTypeBuilder) {
		return REGISTRY.register(registryname, () -> (EntityType<T>) entityTypeBuilder.build(registryname));
	}

	@SubscribeEvent
	public static void init(RegisterSpawnPlacementsEvent event) {
		AguaVivaEntity.init(event);
		LulaGiganteEntity.init(event);
		LeviatanEntity.init(event);
		TubaraoEntity.init(event);
		LulaEntity.init(event);
		PescadorEntity.init(event);
		EnguiaEntity.init(event);
		CaranguejoEntity.init(event);
	}

	@SubscribeEvent
	public static void registerAttributes(EntityAttributeCreationEvent event) {
		event.put(AGUA_VIVA.get(), AguaVivaEntity.createAttributes().build());
		event.put(LULA_GIGANTE.get(), LulaGiganteEntity.createAttributes().build());
		event.put(LEVIATAN.get(), LeviatanEntity.createAttributes().build());
		event.put(TUBARAO.get(), TubaraoEntity.createAttributes().build());
		event.put(LULA.get(), LulaEntity.createAttributes().build());
		event.put(PESCADOR.get(), PescadorEntity.createAttributes().build());
		event.put(ENGUIA.get(), EnguiaEntity.createAttributes().build());
		event.put(CARANGUEJO.get(), CaranguejoEntity.createAttributes().build());
	}
}