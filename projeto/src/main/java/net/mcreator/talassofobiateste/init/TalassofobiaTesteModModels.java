/*
 *    MCreator note: This file will be REGENERATED on each build.
 */
package net.mcreator.talassofobiateste.init;

import net.neoforged.neoforge.client.event.EntityRenderersEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.api.distmarker.Dist;

import net.mcreator.talassofobiateste.client.model.*;

@EventBusSubscriber(Dist.CLIENT)
public class TalassofobiaTesteModModels {
	@SubscribeEvent
	public static void registerLayerDefinitions(EntityRenderersEvent.RegisterLayerDefinitions event) {
		event.registerLayerDefinition(ModelAguaViva.LAYER_LOCATION, ModelAguaViva::createBodyLayer);
		event.registerLayerDefinition(ModelLeviatanV6Animado.LAYER_LOCATION, ModelLeviatanV6Animado::createBodyLayer);
		event.registerLayerDefinition(ModelLulaGigante.LAYER_LOCATION, ModelLulaGigante::createBodyLayer);
		event.registerLayerDefinition(ModelPescadorMorte.LAYER_LOCATION, ModelPescadorMorte::createBodyLayer);
		event.registerLayerDefinition(ModelCaranguejoMorte.LAYER_LOCATION, ModelCaranguejoMorte::createBodyLayer);
		event.registerLayerDefinition(ModelTubaraoV3Morte.LAYER_LOCATION, ModelTubaraoV3Morte::createBodyLayer);
		event.registerLayerDefinition(ModelLulaV2Morte.LAYER_LOCATION, ModelLulaV2Morte::createBodyLayer);
		event.registerLayerDefinition(ModelEnguiaMorte.LAYER_LOCATION, ModelEnguiaMorte::createBodyLayer);
	}
}