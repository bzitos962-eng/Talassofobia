package net.mcreator.talassofobiateste.mecanica;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.UUID;

import net.minecraft.ChatFormatting;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MutableComponent;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.Entity;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.entity.player.PlayerInteractEvent;
import net.neoforged.neoforge.event.tick.ServerTickEvent;

/**
 * Achar -> contar no radio -> o capitao responde no chat com a dica do proximo. O que ja foi achado nao volta nem como evento nem como dica.
 * Achar = juntar as provas dele: foto e radar, e o som do Leviata (Provas). Radio = a vitrola da base. Testar: /talassofobia achar tubarao e /talassofobia enviar.
 */
@EventBusSubscriber
public class Capitao {
	/** voz = arquivo capitao_VOZ.ogg, ou vazio quando e so texto; barco = sai do radinho dele; null = radio da base */
	private record Fala(UUID quem, int quando, Component texto, String voz, Barco barco) {
	}

	/** duracao de cada voz em ticks (modelo/vozes_capitao.py); as pistas dos bichos nao tem voz */
	private static final Map<String, Integer> VOZES = Map.ofEntries(Map.entry("fim", 107));

	private static final List<Fala> FALAS = new ArrayList<>();

	/** nome do bicho nas listas do mod, ou vazio */
	static String nome(Entity b) {
		String n = b.getPersistentData().getString("talasso_nome");
		if (!n.isEmpty())
			return n;
		var id = BuiltInRegistries.ENTITY_TYPE.getKey(b.getType());
		return !id.getNamespace().equals("talassofobia_teste") ? "" : id.getPath().equals("leviatan") ? "leviata" : id.getPath();
	}

	@SubscribeEvent
	public static void aCadaTick(ServerTickEvent.Post event) {
		var s = event.getServer();
		int agora = s.getTickCount();
		FALAS.removeIf(f -> {
			if (f.quando > agora)
				return false;
			ServerPlayer j = s.getPlayerList().getPlayer(f.quem);
			if (j != null) {
				j.sendSystemMessage(f.texto);
				int dura = VOZES.getOrDefault(f.voz, 0);
				var som = dura == 0 ? null : net.minecraft.sounds.SoundEvent.createVariableRangeEvent(net.minecraft.resources.ResourceLocation.fromNamespaceAndPath("talassofobia_mundo", "capitao_" + f.voz));
				if (f.barco != null && !f.barco.isRemoved())
					f.barco.falar(dura == 0 ? 50 : dura, som);
				else if (som != null)
					j.playNotifySound(som, SoundSource.VOICE, 1, 1);
				else
					j.playNotifySound(SoundEvents.UI_BUTTON_CLICK.value(), SoundSource.VOICE, 0.4F, 0.6F);
			}
			return true;
		});
	}

	private static MutableComponent t(String chave, Object... partes) {
		return Component.translatable("capitao.talassofobia." + chave, partes);
	}

	private static MutableComponent bicho(String n) {
		return t("nome." + n).withStyle(ChatFormatting.AQUA);
	}

	public static boolean achar(ServerPlayer j, String n) {
		var d = Eventos.dados(j.server);
		if (!Eventos.nomes().contains(n) || d.estado.getInt(n) != 0)
			return false;
		d.estado.putInt(n, 1);
		d.setDirty();
		j.playNotifySound(SoundEvents.EXPERIENCE_ORB_PICKUP, SoundSource.PLAYERS, 0.6F, 0.6F);
		j.sendSystemMessage(t("achou", bicho(n)));
		return true;
	}

	/** pistas pelo radio da base; a resposta sobre cada bicho vem pelo radinho do barco (guardou) */
	public static int enviar(ServerPlayer j) {
		var d = Eventos.dados(j.server);
		if (falando(j))
			return 0;
		int hora = j.server.getTickCount() + 15;
		if (Eventos.nomes().stream().anyMatch(e -> d.estado.getInt(e) == 1)) {              // tem prova pronta que ainda nao foi para o barco
			hora = falar(j, hora, t("guarde"), "", null);
		}
		pista(j, hora, null, true);
		return 1;
	}

	private static boolean falando(ServerPlayer j) {
		return FALAS.stream().anyMatch(f -> f.quem.equals(j.getUUID()));
	}

	/** provas guardadas no armario: para cada bicho que ficou completo, o capitao responde pelo radinho do barco */
	static void guardou(ServerPlayer j, Barco barco, List<String> completos, List<String> jaTinha) {
		var d = Eventos.dados(j.server);
		int hora = Math.max(j.server.getTickCount() + 25, FALAS.stream().filter(f -> f.quem.equals(j.getUUID())).mapToInt(f -> f.quando + espera(f.voz)).max().orElse(0));
		boolean falou = false;
		for (String e : completos)
			if (Eventos.nomes().contains(e) && (!jaTinha.contains(e) || d.estado.getInt(e) == 1)) {
				d.estado.putInt(e, 2);
				hora = falar(j, hora, t("recebi." + e), "recebi_" + e, barco);
				falou = true;
			}
		if (falou) {
			d.setDirty();
			if (d.estado.getInt(d.alvo) != 0 || Eventos.nomes().stream().noneMatch(e -> d.estado.getInt(e) == 0))
				pista(j, hora, barco, false);
		}
	}

	/** a proxima pista, ou a despedida quando todos ja foram contados */
	private static void pista(ServerPlayer j, int hora, Barco barco, boolean pediu) {
		var d = Eventos.dados(j.server);
		List<String> faltam = new ArrayList<>(Eventos.nomes().stream().filter(e -> d.estado.getInt(e) == 0).toList());
		if (faltam.isEmpty()) {
			if (Eventos.nomes().stream().allMatch(e -> d.estado.getInt(e) == 2))
				falar(j, hora, t("fim"), "fim", barco);
		} else if (pediu && faltam.contains(d.alvo)) {                                      // nada novo: repete a dica atual
			if (Eventos.nomes().stream().noneMatch(e -> d.estado.getInt(e) == 1))
				hora = falar(j, hora, t("nada"), "nada", barco);
			falar(j, hora, t("dica." + d.alvo), "", barco);
		} else {
			// a dica menos usada primeiro: so repete quando todas as que faltam ja foram dadas
			java.util.Collections.shuffle(faltam, new java.util.Random(j.getRandom().nextLong()));
			faltam.sort(Comparator.comparingInt(e -> d.dicas.getInt(e)));
			d.alvo = faltam.get(0);
			d.dicas.putInt(d.alvo, d.dicas.getInt(d.alvo) + 1);
			hora = falar(j, hora, t("proximo"), "", barco);
			hora = falar(j, hora, t("dica." + d.alvo), "", barco);
			if (!d.estado.getBoolean("_farol")) {                                   // uma vez so: onde fica a cidade
				d.estado.putBoolean("_farol", true);
				hora = falar(j, hora + 30, t("farol"), "farol", barco);
				falar(j, hora, t("farol2"), "farol2", barco);
			}
		}
		d.setDirty();
	}

	/** marca a fala e devolve a hora em que a seguinte pode comecar */
	private static int falar(ServerPlayer j, int quando, MutableComponent texto, String voz, Barco barco) {
		FALAS.add(new Fala(j.getUUID(), quando, t("quem").withStyle(ChatFormatting.GOLD).append(texto.withStyle(ChatFormatting.WHITE)), voz, barco));
		return quando + espera(voz);
	}

	private static int espera(String voz) {
		return VOZES.getOrDefault(voz, 38) + 12;
	}

	/** clique no radio da base */
	@SubscribeEvent
	public static void radio(PlayerInteractEvent.RightClickBlock event) {
		if (!event.getLevel().getBlockState(event.getPos()).is(Radio.BLOCO) || !event.getLevel().dimensionTypeRegistration().is(net.minecraft.resources.ResourceLocation.parse("talassofobia_teste:mar")))
			return;
		event.setCanceled(true);
		event.setCancellationResult(InteractionResult.SUCCESS);
		if (event.getEntity() instanceof ServerPlayer j && event.getHand() == InteractionHand.MAIN_HAND && !Transmissao.usar(j, event.getPos()))
			enviar(j);
	}
}