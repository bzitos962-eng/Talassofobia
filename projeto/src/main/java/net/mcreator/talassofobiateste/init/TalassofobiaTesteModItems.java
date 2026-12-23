/*
 *    MCreator note: This file will be REGENERATED on each build.
 */
package net.mcreator.talassofobiateste.init;

import net.neoforged.neoforge.registries.DeferredRegister;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.common.DeferredSpawnEggItem;

import net.minecraft.world.item.Item;

import net.mcreator.talassofobiateste.TalassofobiaTesteMod;

public class TalassofobiaTesteModItems {
	public static final DeferredRegister.Items REGISTRY = DeferredRegister.createItems(TalassofobiaTesteMod.MODID);
	public static final DeferredItem<Item> AGUA_VIVA_SPAWN_EGG;
	public static final DeferredItem<Item> LULA_GIGANTE_SPAWN_EGG;
	public static final DeferredItem<Item> LEVIATAN_SPAWN_EGG;
	public static final DeferredItem<Item> TUBARAO_SPAWN_EGG;
	public static final DeferredItem<Item> LULA_SPAWN_EGG;
	public static final DeferredItem<Item> PESCADOR_SPAWN_EGG;
	public static final DeferredItem<Item> ENGUIA_SPAWN_EGG;
	public static final DeferredItem<Item> CARANGUEJO_SPAWN_EGG;
	static {
		AGUA_VIVA_SPAWN_EGG = REGISTRY.register("agua_viva_spawn_egg", () -> new DeferredSpawnEggItem(TalassofobiaTesteModEntities.AGUA_VIVA, -6931346, -6887696, new Item.Properties()));
		LULA_GIGANTE_SPAWN_EGG = REGISTRY.register("lula_gigante_spawn_egg", () -> new DeferredSpawnEggItem(TalassofobiaTesteModEntities.LULA_GIGANTE, -6931346, -6887696, new Item.Properties()));
		LEVIATAN_SPAWN_EGG = REGISTRY.register("leviatan_spawn_egg", () -> new DeferredSpawnEggItem(TalassofobiaTesteModEntities.LEVIATAN, -6931346, -6887696, new Item.Properties()));
		TUBARAO_SPAWN_EGG = REGISTRY.register("tubarao_spawn_egg", () -> new DeferredSpawnEggItem(TalassofobiaTesteModEntities.TUBARAO, -6931346, -6887696, new Item.Properties()));
		LULA_SPAWN_EGG = REGISTRY.register("lula_spawn_egg", () -> new DeferredSpawnEggItem(TalassofobiaTesteModEntities.LULA, -6931346, -6887696, new Item.Properties()));
		PESCADOR_SPAWN_EGG = REGISTRY.register("pescador_spawn_egg", () -> new DeferredSpawnEggItem(TalassofobiaTesteModEntities.PESCADOR, -6931346, -6887696, new Item.Properties()));
		ENGUIA_SPAWN_EGG = REGISTRY.register("enguia_spawn_egg", () -> new DeferredSpawnEggItem(TalassofobiaTesteModEntities.ENGUIA, -6931346, -6887696, new Item.Properties()));
		CARANGUEJO_SPAWN_EGG = REGISTRY.register("caranguejo_spawn_egg", () -> new DeferredSpawnEggItem(TalassofobiaTesteModEntities.CARANGUEJO, -6931346, -6887696, new Item.Properties()));
	}
	// Start of user code block custom items
	// End of user code block custom items
}