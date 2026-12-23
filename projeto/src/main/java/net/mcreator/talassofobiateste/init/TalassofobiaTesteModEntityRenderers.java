/*
 *    MCreator note: This file will be REGENERATED on each build.
 */
package net.mcreator.talassofobiateste.init;

import net.neoforged.neoforge.client.event.EntityRenderersEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.api.distmarker.Dist;

import net.mcreator.talassofobiateste.client.renderer.*;

@EventBusSubscriber(Dist.CLIENT)
public class TalassofobiaTesteModEntityRenderers {
	@SubscribeEvent
	public static void registerEntityRenderers(EntityRenderersEvent.RegisterRenderers event) {
		event.registerEntityRenderer(TalassofobiaTesteModEntities.AGUA_VIVA.get(), AguaVivaRenderer::new);
		event.registerEntityRenderer(TalassofobiaTesteModEntities.LULA_GIGANTE.get(), LulaGiganteRenderer::new);
		event.registerEntityRenderer(TalassofobiaTesteModEntities.LEVIATAN.get(), LeviatanRenderer::new);
		event.registerEntityRenderer(TalassofobiaTesteModEntities.TUBARAO.get(), TubaraoRenderer::new);
		event.registerEntityRenderer(TalassofobiaTesteModEntities.LULA.get(), LulaRenderer::new);
		event.registerEntityRenderer(TalassofobiaTesteModEntities.PESCADOR.get(), PescadorRenderer::new);
		event.registerEntityRenderer(TalassofobiaTesteModEntities.ENGUIA.get(), EnguiaRenderer::new);
		event.registerEntityRenderer(TalassofobiaTesteModEntities.CARANGUEJO.get(), CaranguejoRenderer::new);
	}
}