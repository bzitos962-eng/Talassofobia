package net.mcreator.talassofobiateste.mecanica;

import java.util.Set;

import net.minecraft.core.registries.BuiltInRegistries;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.entity.EntityJoinLevelEvent;

/** O jogo esconde o bicho quando o centro dele sai da tela. Nos muito compridos isso faria o corpo sumir de repente. */
@EventBusSubscriber(Dist.CLIENT)
public class BichoEnorme {
	private static final Set<String> NOMES = Set.of("leviatan", "lula", "tubarao", "enguia", "agua_viva", "pescador", "caranguejo", "lula_gigante");

	@SubscribeEvent
	public static void aoEntrar(EntityJoinLevelEvent event) {
		var id = BuiltInRegistries.ENTITY_TYPE.getKey(event.getEntity().getType());
		if (event.getLevel().isClientSide() && id.getNamespace().equals("talassofobia_teste") && NOMES.contains(id.getPath()))
			event.getEntity().noCulling = true;
	}
}