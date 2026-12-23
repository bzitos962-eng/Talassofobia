package net.mcreator.talassofobiateste.teste;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import net.minecraft.client.Minecraft;
import net.minecraft.client.Screenshot;
import net.minecraft.client.gui.screens.TitleScreen;
import net.minecraft.core.registries.Registries;
import net.minecraft.server.MinecraftServer;
import net.minecraft.world.Difficulty;
import net.minecraft.world.level.GameRules;
import net.minecraft.world.level.GameType;
import net.minecraft.world.level.LevelSettings;
import net.minecraft.world.level.WorldDataConfiguration;
import net.minecraft.world.level.biome.Biomes;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.levelgen.FlatLevelSource;
import net.minecraft.world.level.levelgen.WorldOptions;
import net.minecraft.world.level.levelgen.flat.FlatLayerInfo;
import net.minecraft.world.level.levelgen.flat.FlatLevelGeneratorSettings;
import net.minecraft.world.level.levelgen.presets.WorldPresets;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.ClientTickEvent;

/** So para teste: com TALASSO_TESTE=1, cria um mundo de mar, monta as cenas, tira fotos e fecha o jogo. */
@EventBusSubscriber(Dist.CLIENT)
public class TesteVisual {
	private record Cena(String foto, int espera, String... comandos) {
	}

	private static final boolean LIGADO = "1".equals(System.getenv("TALASSO_TESTE"));
	private static final String M = "talassofobia_teste:";
	private static final List<Cena> CENAS = new ArrayList<>();
	private static int passo = -2, tempo;
	private static double volumeAntes = 1;

	static {
		boolean cidade = !"0".equals(System.getenv("TALASSO_CIDADE")), gigantes = !"0".equals(System.getenv("TALASSO_GIGANTES"));
		if (cidade) {
			String noite = "effect give @a night_vision infinite 0 true", mun = "talassofobia_mundo:";
			cena("c_barco", 60, "gamerule doDaylightCycle false", "time set 6000");
			cena(null, 20, "gamemode creative @a", "!solta", "tp @a 8 336 60 facing 20 335 112");
			cena("c_farol", 60, "tp @a 8 336 60 facing 20 335 112");
			cena(null, 40, "gamemode spectator @a", noite);
			cena("c_cidade_1", 90, "!cidade 20 45 -62 20 10 10");
			cena("c_cidade_2", 60, "!cidade 60 30 -20 10 5 10");
			cena("c_cidade_3", 60, "!cidade -8 16 -45 20 8 0");
			cena("c_farol_pe", 60, "!cidade 6 14 -48 0 8 -78");
			cena("c_cripta", 50, "effect clear @a", "!mergulhador 6 0.6");
			cena("c_mergulhador", 40, noite, "!mergulhador 3.2 0.4");
			cena(null, 20, "effect clear @a", "gamemode survival @a", "item replace entity @a armor.head with " + mun + "mascara_mergulho", "item replace entity @a armor.chest with " + mun + "tanques_oxigenio", "!mergulhador 2.6 0.1");
			cena("c_ar", 60);
			cena(null, 15, "!mergulhador 2.6 0.1");
			cena("c_mira", 4, "!mirar");
			cena(null, 12, "!usar");
			cena(null, 5, "!provas");
			cena("c_costas", 60, "!terceira 1", "tp @a 20 312 -14 0 0");
			cena("c_rosto", 30, "!terceira 2");
			cena(null, 20, "!terceira 0", "gamemode creative @a", "tp @a 23 320 9 -90 0");
			cena("c_19s", 270);
			cena(null, 120, "!costas2");
			for (int i = 1; i <= 5; i++)
				cena("s_salto_" + i, i == 1 ? 60 : 110, "!costas2");
			cena(null, 100, "kill @e[type=talassofobia_teste:leviatan]", "item replace entity @a armor.head with air", "item replace entity @a armor.chest with air", "tp @a 300 290 -300 0 0", noite);
			cena("r_rosto", 130, "execute as @a run talassofobia rosto frente");
			cena(null, 100, "gamemode spectator @a", "!rocha montanha_submarina 60");
			cena("m_montanha", 80, "!rocha montanha_submarina 60");
			cena(null, 100, "!rocha agulhas_de_pedra 40");
			cena("m_agulhas", 60, "!rocha agulhas_de_pedra 40");
		}
		if (gigantes && String.valueOf(System.getenv("TALASSO_BICHOS")).contains("refaz")) {
			cena(null, 430, "gamerule doDaylightCycle false", "gamerule doWeatherCycle false", "weather clear");
			cena(null, 40, "time set 6000", "gamemode spectator @a", "tp @a -8 338 -16 facing 20 324 18");
			cena("b_base_dia", 60, "tp @a -8 338 -16 facing 20 324 18");
			cena("b_base_dia2", 50, "tp @a 46 332 -24 facing 20 325 14");
			cena("b_base_tarde", 60, "time set 12300", "tp @a 52 334 -14 facing 20 324 18");
			cena("b_base_noite", 60, "time set 18000", "tp @a -8 334 -18 facing 20 325 18");
			cena("b_barco", 60, "time set 6000", "tp @a 33 324 -7 facing 23 321 7");
			cena("b_radio", 40, "tp @a 14 323.5 36.2 facing 20 323 36.2");
			cena("b_quarto", 40, "tp @a 21 323.5 33 facing 25 322.5 37");
			cena("b_mastro", 40, "tp @a 8 326 -20 facing 28 330 0");
			cena(null, 100, "tp @a 23 326 -8 180 -12", "execute as @a run talassofobia evento salto");
			for (int i = 1; i <= 14; i++)
				cena("e_salto_" + (i + 10), 40, "tp @a 23 326 -8 205 -26");
		} else if (gigantes && String.valueOf(System.getenv("TALASSO_BICHOS")).contains("semshader")) {
			cena(null, 430, "gamerule doDaylightCycle false", "gamerule doWeatherCycle false", "weather clear", "time set 6000");
			cena(null, 60, "gamemode spectator @a", "effect give @a night_vision infinite 0 true", "!cidade 20 45 -62 20 10 10");
			cena("d_cidade_1", 60, "!cidade 20 45 -62 20 10 10");
			cena("d_cidade_2", 60, "!cidade 60 30 -20 10 5 10");
			cena("d_cidade_3", 60, "!cidade -8 16 -45 20 8 0");
			cena(null, 100, "!rocha montanha_submarina 60");
			cena("d_montanha", 60, "!rocha montanha_submarina 60");
			cena(null, 60, "gamemode creative @a", "!solta", "tp @a 300 290 -300 0 0");
			cena("f_rosto", 130, "execute as @a run talassofobia rosto frente");
		} else if (gigantes && String.valueOf(System.getenv("TALASSO_BICHOS")).contains("publica")) {
			for (int i = 1; i <= 6; i++)
				cena("a_chegada_" + i, 62, "gamerule doDaylightCycle false", "gamerule doWeatherCycle false", "weather clear");
			cena(null, 260, "time set 6000");
			cena(null, 15, "gamemode creative @a", "!solta", "time set 6000");
			cena("b_base_dia", 80, "tp @a -8 338 -16 facing 20 324 18");
			cena("b_base_tarde", 60, "time set 12300", "tp @a 52 334 -14 facing 20 324 18");
			cena("b_deque", 50, "time set 6000", "tp @a 18.5 322 14.5 facing 18.5 322.5 28");
			cena("b_barco", 50, "tp @a 14 323 -6 facing 24 322 6");
			cena("b_mastro", 50, "tp @a 10 326 -20 facing 28 332 -2");
			cena("b_vidro", 60, "tp @a 18.5 325 20 0 80");
			cena(null, 20, "gamemode survival @a", "tp @a 18.5 322 16 180 0");
			cena(null, 48, "execute as @a run talassofobia tubarao");
			for (int i = 1; i <= 7; i++)
				cena("c_tubarao_" + i, 5);
			cena(null, 90);
			cena(null, 40, "gamemode creative @a", "!solta", "tp @a 8 336 60 facing 20 335 112");
			cena("d_farol", 60, "tp @a 8 336 60 facing 20 335 112");
			cena("d_farol_noite", 60, "time set 18000", "tp @a 8 336 60 facing 20 335 112");
			cena(null, 60, "time set 6000", "gamemode spectator @a", "effect give @a night_vision infinite 0 true", "!cidade 20 45 -62 20 10 10");
			cena("d_cidade_1", 60, "!cidade 20 45 -62 20 10 10");
			cena("d_cidade_2", 60, "!cidade 60 30 -20 10 5 10");
			cena("d_cidade_3", 60, "!cidade -8 16 -45 20 8 0");
			cena(null, 60, "effect clear @a", "gamemode creative @a", "!solta", "tp @a 23 334 -8");
			cena(null, 100, "tp @a 23 334 -8", "execute as @a run talassofobia evento salto");
			for (int i = 1; i <= 9; i++)
				cena("e_salto_" + i, 65, "effect clear @a");
			cena(null, 60, "kill @e[type=talassofobia_teste:leviatan]", "tp @a 300 290 -300 0 0");
			cena("f_rosto", 130, "execute as @a run talassofobia rosto frente");
		}
		if (gigantes) {
		cena(null, 60, "gamemode creative @a", "!solta", "gamerule doDaylightCycle false", "time set 6000", "tp @a 300 200 300");
		String[][] v = {{"leviata", "420 160 40 0", "120 230 20 -60"}, {"lula_gigante", "1150 160 40 300", "120 190 10 0"}, {"lula", "780 120 20 200", "80 130 10 0"}, {"agua_viva", "190 190 20 0", "-250 260 30 300"},
				{"tubarao", "330 160 0 0", "60 260 20 100"}, {"enguia", "260 110 10 0", "0 160 20 200"}, {"pescador", "330 150 0 0", "0 250 0 0"}, {"caranguejo", "420 100 60 0", "150 420 60 0"}};
		String so = System.getenv("TALASSO_BICHOS");
		if (so != null && so.contains("pisca")) {
			cena(null, 5, "gamemode creative @a", "tp @a 23 320 9.1 -90 0", "!luzes");
			cena(null, 3, "execute as @a run talassofobia apagao");
			for (int i = 0; i < 9; i++)
				cena(null, 4, "!luzes");
			cena(null, 5, "!pula 1440");
			for (int i = 0; i < 6; i++)
				cena(null, 12, "!luzes");
		}
		if (so != null && so.contains("engole")) {
			cena(null, 40, "time set 6000", "gamemode survival @a", "tp @a 23 320 9.1 -90 0", "clear @a");
			cena(null, 5, "give @a talassofobia_teste:prova_placa_017", "give @a talassofobia_mundo:ovo_leviata", "execute as @a run talassofobia ataque");
			cena(null, 415);
			cena("e_01boca", 1, "!cabeca");
			cena(null, 30);
			cena("e_02boca", 1, "!cabeca");
			cena(null, 15);
			cena("e_03boca", 1, "!cabeca");
			for (int i = 4; i <= 14; i++)
				cena(String.format("e_%02dfora", i), 11, "!estado fora");
			cena("e_20preto", 60);
			cena(null, 600);
			cena(null, 100, "!estado voltou");
			cena("e_21volta", 10);
			cena("e_22base", 10, "gamemode spectator @a", "tp @a 60 345 -20 45 25");
		}
		if (so != null && so.contains("luz")) {
			cena(null, 5, "time set 6000", "gamemode creative @a", "tp @a 23 320 9.1 -90 0", "!luzes");
			cena(null, 37, "execute as @a run talassofobia salto", "execute as @a run talassofobia apagao");
			cena("n_1atras", 30, "!luzes");
			cena(null, 100, "!luzes");
			cena("n_2fala", 125, "execute as @a run talassofobia final");
			cena(null, 1250);
			cena(null, 30, "!luzes");
		}
		if (so != null && so.contains("fim")) {
			cena(null, 30, "time set 6000", "gamemode creative @a", "effect give @a water_breathing infinite 0 true", "tp @a 20 300 -355 180 0");
			cena("f_1limite", 5, "!estado limite0");
			cena(null, 60);
			cena(null, 2, "!estado limite1", "tp @a 20 300 -480 180 0");
			cena(null, 15, "!estado limite2");
			cena(null, 40, "tp @a 20 -4 160 0 5");
			cena("f_2acesa", 20);
			cena(null, 110);
			cena("f_3apagou", 80, "!estado apagao");
			cena("f_4passa", 160);
			cena("f_5passa", 120);
			cena(null, 20, "kill @e[type=talassofobia_teste:leviatan]", "tp @a 23 320 9.1 -90 0", "clear @a");
			String foto = "give @a talassofobia_teste:foto[custom_data={bicho:\"%s\"}]", radar = "give @a talassofobia_teste:leitura_radar[custom_data={bicho:\"%s\"}]";
			for (String b : new String[]{"leviata", "lula_gigante", "tubarao", "lula", "enguia", "agua_viva", "pescador"})
				cena(null, 2, String.format(foto, b), String.format(radar, b));
			cena(null, 10, "give @a talassofobia_teste:prova_som_leviata", "give @a talassofobia_teste:prova_placa_017");
			cena(null, 20, "!usar");
			cena("f_6cheio", 10);
			cena(null, 10, "!usar");
			cena("f_7viagem", 110);
			cena("f_7viagem2", 140, "!estado viagem");
			for (int i = 3; i <= 6; i++)
				cena("f_7viagem" + i, 105, "!estado viagem");
			cena("f_8fim", 140);
			cena("f_9obrigado", 195);
			cena(null, 60, "!estado voltou");
			cena("f_9volta", 100, "!estado voltou2");
		}
		if (so != null && so.contains("dois")) {
			cena(null, 30, "time set 6000", "gamemode creative @a", "effect give @a water_breathing infinite 0 true", "tp @a 20 300 -355 180 0");
			cena("h_1limite", 5);
			cena(null, 40, "tp @a 20 -6 150 0 -20");
			cena("h_2acesa", 20);
			cena(null, 225, "gamemode spectator @a", "execute as @a run talassofobia apagao");
			for (int i = 3; i <= 6; i++)
				cena("h_" + i + "cima", 130, "tp @a 20 -6 150 " + (i % 2 == 0 ? 90 : 0) + " -65");
			cena(null, 780, "!estado apagao");
			cena("h_7voltou", 20, "tp @a 20 -6 150 0 -20");
			cena(null, 5, "kill @e[type=talassofobia_teste:leviatan]");
			cena(null, 40, "time set 6000", "gamemode survival @a", "tp @a 23 320 9.1 -90 0", "clear @a");
			cena(null, 5, "give @a talassofobia_teste:prova_placa_017", "give @a talassofobia_mundo:ovo_leviata", "execute as @a run talassofobia ataque");
			cena(null, 480);
			cena("g_1cai", 1, "!cabeca");
			cena(null, 80, "!estado antes");
			cena("g_2ganancia", 20, "!estado levado");
			cena("g_3ainda", 270);
			cena("g_4some", 75);
			cena("g_5obrigado", 170);
			cena(null, 90, "!estado preto");
			cena("g_6volta", 40, "!estado voltou");
		}
		if (so != null && so.contains("ovo")) {
			cena(null, 40, "time set 6000", "gamemode creative @a", "effect give @a water_breathing infinite 0 true", "tp @a 24 -16 185");
			cena(null, 80, "!ovo 4.5");
			cena("w_1cripta", 10, "!ovo 4.5");
			cena("w_2perto", 40, "!ovo 2");
			cena(null, 10, "!mergulhador 2.6 0.1");
			cena(null, 4, "!mirar");
			cena(null, 8, "!usar");
			cena("w_3placa", 10, "!provas");
			cena(null, 80, "gamemode survival @a", "tp @a 23 320 9 -90 0");
			cena(null, 330, "!estado placa_sem_ovo");
			cena(null, 20, "!estado placa_sem_ovo_fim", "gamemode creative @a", "!ovo 2");
			cena(null, 10, "!ovo 2");
			cena(null, 10, "!usar");
			cena("w_4mao", 20, "!estado pegou");
			cena(null, 60, "gamemode survival @a", "tp @a 23 320 9 -90 0");
			cena(null, 330, "!estado subiu");
			for (int i = 1; i <= 9; i++) {
				cena(null, 48, "!cabeca");
				cena("w_5ataque_" + i, 7, "!cabeca");
			}
			cena(null, 25, "!cabeca");
			cena("w_6morte", 5, "!estado morte");
			cena(null, 60, "!renasce");
			cena("w_7barco", 30, "!estado renasceu");
		}
		if (so != null && so.contains("papeis")) {
			String[][] l = {{"19.5 322 36.2"}, {"14.5 328 33"}, {"20.5 347 104"}, {"20 -8 150"}, {"24 -16 185"}};
			cena(null, 40, "time set 6000", "gamemode creative @a", "effect give @a water_breathing infinite 0 true");
			for (int i = 1; i <= 5; i++) {
				cena(null, 60, "tp @a " + l[i - 1][0], "!papel " + i);
				cena(null, 40, "!papel " + i);
				cena("q_" + i + "a", 12, "!papel " + i);
				cena(null, 6, "!usar");
				cena("q_" + i + "b", 12);
				cena(null, 4, "!fechar");
			}
			cena("q_fim", 10, "!papel 0");
			cena("q_porta", 80, "tp @a 25.6 347 112.5 90 25");
			cena("q_escada", 20, "tp @a 23.5 343.6 109.5 -30 -10");
			cena("q_torre", 60, "tp @a 38 352 100 facing 21 348 112");
		}		if (so != null && so.contains("salto")) {
			cena(null, 60, "time set 6000", "gamemode creative @a", "effect clear @a", "setblock 300 344 300 glass", "tp @a 300.5 345 300.5");
			cena(null, 100, "setblock 300 344 300 glass", "tp @a 300.5 345 300.5", "execute as @a run talassofobia evento salto");
			for (int i = 1; i <= 9; i++)
				cena("p_salto_" + i, 65);
			cena(null, 160, "effect give @a night_vision infinite 0 true", "!rocha montanha_submarina 60");
			cena("p_montanha", 120, "!rocha montanha_submarina 60");
		}		for (String[] b : v) {
			if (so != null && !so.isEmpty() && !("," + so + ",").contains("," + b[0] + ","))
				continue;
			cena(null, 2, "kill @e[type=!player,type=!item,type=!talassofobia_mundo:barco]");
			cena(null, 25, "tp @a 300 200 300", "execute as @a run talassofobia evento " + b[0]);
			cena(null, 20, "!vista " + b[0] + " " + b[1]);
			cena("g_" + b[0] + "_1", 12, "!vista " + b[0] + " " + b[1]);
			cena(null, 20, "effect give @a night_vision infinite 0 true", "!vista " + b[0] + " " + b[2]);
			cena("g_" + b[0] + "_2", 12, "!vista " + b[0] + " " + b[2]);
			cena(null, 2, "effect clear @a");
		}
		}
	}

	@SubscribeEvent
	public static void ouvir(net.neoforged.neoforge.client.event.sound.PlaySoundEvent event) {
		if (LIGADO && event.getOriginalSound().getLocation().getNamespace().startsWith("talassofobia_"))
			System.out.println("[TESTE] som passo=" + passo + " t=" + tempo + " " + event.getOriginalSound().getLocation().getPath() + " hora=" + System.currentTimeMillis() / 100 % 100000);
	}

	@SubscribeEvent
	public static void tocou(net.neoforged.neoforge.client.event.sound.PlaySoundSourceEvent event) {
		if (LIGADO && event.getSound().getLocation().getNamespace().startsWith("talassofobia_"))
			System.out.println("[TESTE] TOCOU " + event.getSound().getSound().getLocation().getPath() + " vol=" + event.getSound().getVolume());
	}
	private static void morte(String bicho, int y, int longe) {
		cena(null, 40, "tp @a " + (400 - longe) + " " + (y + 5) + " " + (400 - longe / 3) + " facing 400 " + (y + 1) + " 402", "summon " + M + bicho + " 400 " + y + " 400 {NoAI:1b,Tags:[alvo]}");
		cena("d_" + bicho + "_1", 14, "damage @e[tag=alvo,limit=1] 1000 minecraft:player_attack");
		cena("d_" + bicho + "_2", 45, "damage @e[tag=alvo,limit=1] 1000 minecraft:player_attack");
		cena("d_" + bicho + "_3", 65);
		cena(null, 60, "execute if entity @e[tag=alvo] run data get entity @e[tag=alvo,limit=1] Pos");
		cena(null, 5, "execute if entity @e[tag=alvo] run say AINDA EXISTE " + bicho, "execute unless entity @e[tag=alvo] run say SUMIU " + bicho, "kill @e[tag=alvo]");
	}

	/** comandos que comecam com ! sao feitos aqui: lista as estruturas possiveis neste mundo, mede o fundo e vai ate uma rocha. */
	private static float lado(boolean costas) {
		var c = net.mcreator.talassofobiateste.mecanica.SaltoDoLeviata.ultimoAlvo;
		return (float) Math.toDegrees(Math.atan2(c.z, c.x)) - 90 + (costas ? 180 : 0);
	}

	private static void especial(MinecraftServer s, String c) {
		var mundo = s.overworld();
		var j = s.getPlayerList().getPlayers().get(0);
		var ev = net.mcreator.talassofobiateste.mecanica.Eventos.dados(s);
		if (c.equals("!simular")) {
			System.out.println("[TESTE] sorteios: " + net.mcreator.talassofobiateste.mecanica.Eventos.simular(j, 24) + " falta=" + ev.falta);
			return;
		}
		if (c.equals("!anunciar")) {
			net.mcreator.talassofobiateste.mecanica.SaltoDoLeviata.anunciar(j, net.mcreator.talassofobiateste.mecanica.SaltoDoLeviata.DISTANCIA);
			return;
		}
		if (c.equals("!costas")) {                    // teimoso: vira de novo para o lado errado
			j.teleportTo(mundo, 0, 330, 0, lado(true), 5);
			return;
		}
		if (c.equals("!radio")) {
			for (var pos : net.minecraft.core.BlockPos.betweenClosed(0, 305, 0, 40, 346, 46))
				if (mundo.getBlockState(pos).is(net.mcreator.talassofobiateste.mecanica.Radio.BLOCO)) {
					for (var l : net.minecraft.core.Direction.Plane.HORIZONTAL) {                 // para na frente, do lado livre
						var p = pos.relative(l);
						if (mundo.getBlockState(p).isAir() && mundo.getBlockState(p.below()).isAir()) {
							j.teleportTo(mundo, p.getX() + 0.5, p.getY() - 1, p.getZ() + 0.5, l.getOpposite().toYRot(), 25);
							System.out.println("[TESTE] radio em " + pos.toShortString() + " jogador em " + p.toShortString());
							break;
						}
					}
				}
			return;
		}
		if (c.equals("!estado")) {
			System.out.println("[TESTE] guardado: " + ev.save(new net.minecraft.nbt.CompoundTag(), s.registryAccess()));
			return;
		}
		if (c.equals("!perto")) {                     // tenta chegar perto do rosto
			for (var b : mundo.getAllEntities())
				if (b instanceof net.mcreator.talassofobiateste.mecanica.Rosto) {
					var v = b.position().add(j.position().subtract(b.position()).normalize().scale(30));
					j.teleportTo(v.x, v.y, v.z);
				}
			return;
		}
		if (c.equals("!usar")) {                      // clique de verdade com o botao direito
			Minecraft.getInstance().execute(() -> net.minecraft.client.KeyMapping.click(Minecraft.getInstance().options.keyUse.getKey()));
			return;
		}
		if (c.equals("!barco")) {
			for (var b : mundo.getAllEntities())
				if (b instanceof net.mcreator.talassofobiateste.mecanica.Barco)
					System.out.println("[TESTE] barco salvo como " + b.saveWithoutId(new net.minecraft.nbt.CompoundTag()).get("provas") + " grava=" + b.getType().canSerialize() + " na mao=" + j.getInventory().items.stream().filter(i -> !i.isEmpty()).toList() + " pes em y=" + j.getY());
			return;
		}
		if (c.equals("!mira") || c.equals("!solta")) {
			j.getAbilities().flying = true;
			j.onUpdateAbilities();
			Minecraft.getInstance().execute(() -> Minecraft.getInstance().options.keyUse.setDown(c.equals("!mira")));
			return;
		}
		if (c.equals("!clique")) {
			Minecraft.getInstance().execute(() -> net.minecraft.client.KeyMapping.click(Minecraft.getInstance().options.keyAttack.getKey()));
			return;
		}
		if (c.startsWith("!foto ")) {                 // poe na mao a foto do tubarao
			for (int i = 0; i < 36; i++)
				if (j.getInventory().getItem(i).getHoverName().getString().contains("pálido")) {
					var foto = j.getInventory().getItem(i).copy();
					for (int n = 0; n < 9; n++)
						if (j.getInventory().selected == n)
							j.getInventory().setItem(n, foto);
					break;
				}
			return;
		}
		if (c.startsWith("!longe ")) {               // alcance da vista, so nesta foto
			Minecraft.getInstance().execute(() -> Minecraft.getInstance().options.renderDistance().set(Integer.parseInt(c.substring(7))));
			return;
		}
		if (c.startsWith("!vista ")) {               // !vista bicho frente lado cima alvo: em blocos, a partir do meio do corpo; alvo = para onde olha, para tras
			String[] v = c.split(" ");
			double fr = Double.parseDouble(v[2]), la = Double.parseDouble(v[3]), ci = Double.parseDouble(v[4]), al = Double.parseDouble(v[5]);
			for (var b : net.mcreator.talassofobiateste.mecanica.Gigante.todos())
				if (net.mcreator.talassofobiateste.mecanica.Gigante.tem(b) && b.getPersistentData().getString("talasso_nome").equals(v[1])) {
					var m = net.mcreator.talassofobiateste.mecanica.Gigante.MEDIDAS.get(v[1]);
					var rumo = net.minecraft.world.phys.Vec3.directionFromRotation(0, b.getYRot());
					var o = net.mcreator.talassofobiateste.mecanica.Gigante.corpo(b, 0);
					var meio = o.add(0, (m.baixo() + m.cima()) / 2 * m.blocos(), 0);
					var p = meio.add(rumo.scale(fr)).add(rumo.yRot((float) Math.PI / 2).scale(la)).add(0, ci, 0);
					var q = meio.subtract(rumo.scale(al)).subtract(p);
					var leva = new net.minecraft.world.phys.Vec3(300 - p.x, 0, 300 - p.z);
					net.mcreator.talassofobiateste.mecanica.Gigante.empurrar(b, leva);
					p = p.add(leva);
					j.teleportTo(mundo, p.x, p.y, p.z, (float) Math.toDegrees(Math.atan2(q.z, q.x)) - 90, (float) -Math.toDegrees(Math.atan2(q.y, q.horizontalDistance())));
					System.out.println("[TESTE] " + v[1] + " origem " + o + " de y=" + (int) (o.y + m.baixo() * m.blocos()) + " a " + (int) (o.y + m.cima() * m.blocos()) + " chao=" + net.mcreator.talassofobiateste.mecanica.Eventos.fundo(mundo, o.x, o.z) + " jogador y=" + (int) p.y + " tempo=" + b.getPersistentData().getInt("talasso_passa"));
					return;
				}
			System.out.println("[TESTE] SEM " + v[1]);
			return;
		}		if (c.startsWith("!cidade ")) {              // posicao e alvo, contados do meio da cidade, na altura da rua
			String[] v = c.split(" ");
			var g = ev.save(new net.minecraft.nbt.CompoundTag(), s.registryAccess()).getCompound("estado").getCompound("_mergulhador");
			double ry = g.getDouble("y") + 6;
			System.out.println("[TESTE] mergulhador " + g + " rua=" + ry);
			s.getCommands().performPrefixedCommand(s.createCommandSourceStack(), "tp @a " + (20 + Double.parseDouble(v[1])) + " " + (ry + Double.parseDouble(v[2])) + " " + (190 + Double.parseDouble(v[3])) + " facing " + (20 + Double.parseDouble(v[4])) + " " + (ry + Double.parseDouble(v[5])) + " " + (190 + Double.parseDouble(v[6])));
			return;
		}
		if (c.startsWith("!mergulhador ")) {
			String[] v = c.split(" ");
			var g = ev.save(new net.minecraft.nbt.CompoundTag(), s.registryAccess()).getCompound("estado").getCompound("_mergulhador");
			s.getCommands().performPrefixedCommand(s.createCommandSourceStack(), "tp @a " + g.getDouble("x") + " " + (g.getDouble("y") + Double.parseDouble(v[2])) + " " + (g.getDouble("z") + Double.parseDouble(v[1])) + " facing " + g.getDouble("x") + " " + (g.getDouble("y") + 0.9) + " " + g.getDouble("z"));
			return;
		}
		if (c.equals("!renasce")) {
			Minecraft.getInstance().execute(() -> {
				Minecraft.getInstance().player.respawn();
				Minecraft.getInstance().setScreen(null);
			});
			return;
		}
		if (c.startsWith("!ovo ")) {
			for (var b : mundo.getAllEntities())
				if (b instanceof net.mcreator.talassofobiateste.mecanica.Ovo) {
					double r = Double.parseDouble(c.substring(5));
					j.teleportTo(mundo, b.getX() + 0.3 * r, b.getY(), b.getZ() + r, 0, 0);
					j.lookAt(net.minecraft.commands.arguments.EntityAnchorArgument.Anchor.EYES, b.position().add(0, 0.8, 0));
					System.out.println("[TESTE] ovo em " + b.position() + " bloco=" + mundo.getBlockState(b.blockPosition()).getBlock());
				}
			return;
		}
		if (c.equals("!cabeca") || c.startsWith("!estado")) {
			var l = net.mcreator.talassofobiateste.mecanica.Ovo.Ataque.atacante(j);
			var p = l == null ? null : net.mcreator.talassofobiateste.mecanica.SaltoDoLeviata.focinho(l);
			if (p != null && j.isAlive() && c.equals("!cabeca"))
				j.lookAt(net.minecraft.commands.arguments.EntityAnchorArgument.Anchor.EYES, p);
			int ovos = 0;
			for (var b : mundo.getAllEntities())
				if (b instanceof net.mcreator.talassofobiateste.mecanica.Ovo)
					ovos++;
			System.out.println("[TESTE] " + c + " idade=" + (l == null ? -1 : l.tickCount) + " longe=" + (p == null ? -1 : (int) p.distanceTo(j.position())) + " vivo=" + j.isAlive() + " vida=" + j.getHealth() + " em " + j.blockPosition() + " ovos=" + ovos + " inventario=" + j.getInventory().items.stream().filter(q -> !q.isEmpty()).map(q -> q.getItem().toString()).toList());
			return;
		}
		if (c.startsWith("!pula ")) {
			net.mcreator.talassofobiateste.mecanica.Apagao.tempo(Integer.parseInt(c.substring(6)));
			return;
		}
		if (c.equals("!luzes")) {
			System.out.println("[TESTE] luzes tempo=" + net.mcreator.talassofobiateste.mecanica.Apagao.tempo(0) + " acesas=" + net.mcreator.talassofobiateste.mecanica.Apagao.acesas(j.server));
			return;
		}
		if (c.equals("!fechar")) {
			Minecraft.getInstance().execute(() -> Minecraft.getInstance().setScreen(null));
			return;
		}
		if (c.startsWith("!papel ")) {
			int n = Integer.parseInt(c.substring(7)), quantos = 0;
			for (var b : mundo.getAllEntities())
				if (b instanceof net.mcreator.talassofobiateste.mecanica.Papel p) {
					quantos++;
					if (p.numero() != n)
						continue;
					var frente = net.minecraft.world.phys.Vec3.directionFromRotation(0, p.getYRot()).scale(p.inclinado() ? 1.3 : 1.6);
					double y = p.inclinado() ? p.getY() - 1.02 : p.getY();
					j.teleportTo(mundo, p.getX() + frente.x, y, p.getZ() + frente.z, 0, 0);
					j.lookAt(net.minecraft.commands.arguments.EntityAnchorArgument.Anchor.EYES, p.position().add(0, 0.15, 0));
					System.out.println("[TESTE] papel " + n + " em " + p.position() + " embaixo=" + mundo.getBlockState(p.blockPosition().below()).getBlock());
				}
			System.out.println("[TESTE] papeis soltos por perto=" + quantos + " inventario=" + j.getInventory().items.stream().filter(p -> !p.isEmpty()).map(p -> p.getHoverName().getString()).toList());
			return;
		}		if (c.equals("!mirar")) {
			for (var b : mundo.getAllEntities())
				if (b instanceof net.mcreator.talassofobiateste.mecanica.Mergulhador)
					j.lookAt(net.minecraft.commands.arguments.EntityAnchorArgument.Anchor.EYES, b.position().add(0, 0.9, 0));
			return;
		}
		if (c.equals("!provas")) {
			System.out.println("[TESTE] inventario=" + j.getInventory().items.stream().filter(i -> !i.isEmpty()).toList() + " dados=" + j.getPersistentData() + " ar=" + j.getAirSupply() + " tanque=" + net.mcreator.talassofobiateste.mecanica.Mergulho.ar(j.getItemBySlot(net.minecraft.world.entity.EquipmentSlot.CHEST)));
			return;
		}
		if (c.startsWith("!terceira ")) {
			Minecraft.getInstance().execute(() -> Minecraft.getInstance().options.setCameraType(net.minecraft.client.CameraType.values()[Integer.parseInt(c.substring(10))]));
			return;
		}
		if (c.equals("!costas2")) {                  // olha para onde ele vai pular
			var o = net.mcreator.talassofobiateste.mecanica.SaltoDoLeviata.ultimoAlvo.subtract(j.position());
			j.teleportTo(mundo, 23, 366, 9, (float) Math.toDegrees(Math.atan2(o.z, o.x)) - 90, -6);
			System.out.println("[TESTE] dados=" + j.getPersistentData() + " bichos=" + net.mcreator.talassofobiateste.mecanica.Gigante.todos().size());
			return;
		}		if (c.equals("!pular")) {
			net.mcreator.talassofobiateste.mecanica.SaltoDoLeviata.iniciar(j, new net.minecraft.world.phys.Vec3(0, 0, 500), -90);
			return;
		}
		if (c.equals("!bau")) {                      // o que tem no bau, na mao e quantos peixes em volta
			for (var p : net.minecraft.core.BlockPos.betweenClosed(0, 305, 0, 40, 346, 46))
				if (mundo.getBlockEntity(p) instanceof net.minecraft.world.level.block.entity.ChestBlockEntity b)
					System.out.println("[TESTE] bau em " + p.toShortString() + ": " + java.util.stream.IntStream.range(0, 27).mapToObj(b::getItem).filter(i -> !i.isEmpty()).toList());
			var perto = mundo.getEntitiesOfClass(net.mcreator.talassofobiateste.mecanica.Peixe.class, j.getBoundingBox().inflate(60));
			System.out.println("[TESTE] peixes=" + perto.size() + " na agua=" + perto.stream().filter(b -> b.isInWater()).count() + " mais perto=" + perto.stream().mapToDouble(b -> b.distanceTo(j)).min().orElse(-1) + " inventario=" + j.getInventory().items.stream().filter(i -> !i.isEmpty()).toList());
			if (!perto.isEmpty() && j.isSpectator())
				j.lookAt(net.minecraft.commands.arguments.EntityAnchorArgument.Anchor.EYES, perto.get(0).position());
			return;
		}
		if (c.equals("!montar")) {                   // como se o mundo fosse aberto de novo
			System.out.println("[TESTE] montou de novo? " + net.mcreator.talassofobiateste.mecanica.Base.montar(s));
			return;
		}
		if (c.equals("!onde")) {
			int n = 0;
			for (var b : mundo.getAllEntities())
				if (b instanceof net.mcreator.talassofobiateste.mecanica.Barco)
					n++;
			System.out.println("[TESTE] jogador em " + j.position() + " chao=" + j.onGround() + " vida=" + j.getHealth() + " barcos=" + n + " nascer=" + mundo.getSharedSpawnPos());
			return;
		}
		if (c.equals("!abrir")) {
			Minecraft.getInstance().execute(() -> net.minecraft.client.KeyMapping.click(Minecraft.getInstance().options.keyUse.getKey()));
			return;
		}
		if (c.equals("!inventario")) {
			Minecraft.getInstance().execute(() -> Minecraft.getInstance().setScreen(new net.minecraft.client.gui.screens.inventory.InventoryScreen(Minecraft.getInstance().player)));
			return;
		}
		if (c.equals("!clicar")) {                    // clica no armario do barco
			for (var b : mundo.getAllEntities())
				if (b instanceof net.mcreator.talassofobiateste.mecanica.Barco x) {
					x.interactAt(j, new net.minecraft.world.phys.Vec3(0.8, 2, 2.9), net.minecraft.world.InteractionHand.MAIN_HAND);
					System.out.println("[TESTE] clicou no barco em " + x.position() + ": " + x.quantas() + " provas");
				}
			return;
		}
		if (c.equals("!ja")) {
			ev.falta = 3;
			return;
		}
		if (c.equals("!quem")) {
			System.out.println("[TESTE] tick " + s.getTickCount() + " falta=" + ev.falta + " olhar=" + Math.round(j.getYRot()) + " certo=" + Math.round(lado(false)) + " bichos:");
			for (var b : mundo.getAllEntities())
				if (b instanceof net.minecraft.world.entity.Mob || b instanceof net.mcreator.talassofobiateste.mecanica.Rosto)
					System.out.println("[TESTE]   " + b.getType().toShortString() + " idade=" + b.tickCount + " em " + b.blockPosition().toShortString());
			return;
		}
		var ger = mundo.getChunkSource().getGenerator();
		var rs = mundo.getChunkSource().randomState();
		if (c.equals("!estruturas")) {
			var reg = s.registryAccess().registryOrThrow(Registries.STRUCTURE);
			var biomas = ger.getBiomeSource().possibleBiomes();
			var ok = reg.entrySet().stream().filter(x -> x.getValue().biomes().stream().anyMatch(biomas::contains)).map(x -> x.getKey().location().toString()).sorted().toList();
			System.out.println("[TESTE] estruturas existentes=" + reg.size() + " possiveis neste mundo=" + ok);
			int min = 999, max = -999, soma = 0, n = 0;
			for (int x = -2000; x <= 2000; x += 80)
				for (int z = -2000; z <= 2000; z += 80) {
					int h = ger.getBaseHeight(x, z, net.minecraft.world.level.levelgen.Heightmap.Types.OCEAN_FLOOR_WG, mundo, rs);
					min = Math.min(min, h); max = Math.max(max, h); soma += h; n++;
				}
			System.out.println("[TESTE] fundo do mar: min=" + min + " max=" + max + " media=" + soma / n + " mar=" + mundo.getSeaLevel() + " dimensoes=" + s.levelKeys().stream().map(q -> q.location().toString()).toList());
			return;
		}
		String[] q = c.split(" ");
		var chave = net.minecraft.resources.ResourceKey.create(Registries.STRUCTURE, net.minecraft.resources.ResourceLocation.parse(M + q[1]));
		var r = ger.findNearestMapStructure(mundo, net.minecraft.core.HolderSet.direct(s.registryAccess().registryOrThrow(Registries.STRUCTURE).getHolderOrThrow(chave)), new net.minecraft.core.BlockPos(1500, 0, 1500), 100, false);
		if (r == null) {
			System.out.println("[TESTE] ROCHA NAO ACHADA " + q[1]);
			return;
		}
		int x = 0, z = 0, h = -999, base = 999, longe = Integer.parseInt(q[2]);
		for (int i = -48; i <= 64; i += 2)
			for (int l = -48; l <= 64; l += 2) {
				int px = r.getFirst().getX() + i, pz = r.getFirst().getZ() + l;
				mundo.getChunk(px >> 4, pz >> 4);
				int y = mundo.getHeight(net.minecraft.world.level.levelgen.Heightmap.Types.OCEAN_FLOOR, px, pz);
				base = Math.min(base, y);
				if (y > h) { h = y; x = px; z = pz; }
			}
		System.out.println("[TESTE] " + q[1] + ": topo em " + x + " " + h + " " + z + ", ponto mais baixo em volta " + base);
		h -= 14;		s.getCommands().performPrefixedCommand(s.createCommandSourceStack(), "tp @a " + (x - longe) + " " + (h + 24) + " " + (z - longe / 3) + " facing " + x + " " + (h + 14) + " " + z);
	}
	private static void cena(String foto, int espera, String... comandos) {
		CENAS.add(new Cena(foto, espera, comandos));
	}

	@SubscribeEvent
	public static void tick(ClientTickEvent.Post event) {
		if (!LIGADO)
			return;
		Minecraft mc = Minecraft.getInstance();
		if (passo == -2 && mc.screen instanceof TitleScreen && mc.getOverlay() == null && ++titulo % 60 == 0)
			Screenshot.grab(mc.gameDirectory, "z_menu_" + titulo / 60 + ".png", mc.getMainRenderTarget(), m -> {
			});
		if (passo == -2 && mc.screen instanceof TitleScreen && mc.getOverlay() == null && titulo > 370) {
			passo = -1;
			var v = mc.options.getSoundSourceOptionInstance(net.minecraft.sounds.SoundSource.MASTER);
			volumeAntes = v.get();
			v.set(0.03);
			net.minecraft.client.gui.screens.worldselection.CreateWorldScreen.openFresh(mc, mc.screen);
		}
		if (passo == -1 && mc.player == null && ++telas % 30 == 0) {              // cria o mundo pelos botoes do menu, como o jogador
			if (mc.screen instanceof net.minecraft.client.gui.screens.worldselection.CreateWorldScreen c) {
				System.out.println("[TESTE] tipo de mundo: " + c.getUiState().getWorldType().describePreset().getString());
				Screenshot.grab(mc.gameDirectory, "b_menu.png", mc.getMainRenderTarget(), m -> {
				});
				c.getUiState().setAllowCommands(true);
				apertar(c, net.minecraft.network.chat.Component.translatable("selectWorld.create").getString());
			} else if (mc.screen instanceof net.minecraft.client.gui.screens.ConfirmScreen c) {
				System.out.println("[TESTE] aviso: " + c.getTitle().getString());
				apertar(c, null);
			}
		}
		MinecraftServer s = mc.getSingleplayerServer();
		if (mc.player == null || s == null)
			return;
		mc.options.hideGui = String.valueOf(System.getenv("TALASSO_BICHOS")).contains("publica"); mc.gui.getChat().clearMessages(true);
		if (passo == -1 && ++tempo > 40)
			avancar(s);
		else if (passo >= 0 && passo < CENAS.size() && ++tempo > CENAS.get(passo).espera) {
			String foto = CENAS.get(passo).foto;
			if (foto != null) {
				Screenshot.grab(mc.gameDirectory, foto + ".png", mc.getMainRenderTarget(), c -> {
				});
				System.out.println("[TESTE] foto " + foto + " fps=" + mc.getFps());
				for (var b : mc.level.entitiesForRendering())
					if (net.mcreator.talassofobiateste.mecanica.Gigante.tem(b))
						System.out.println("[TESTE]   na tela " + b.getType().toShortString() + " a " + net.mcreator.talassofobiateste.mecanica.Gigante.corpo(b, 0).subtract(mc.player.position()) + " giro=" + b.getYRot());
				for (var b : mc.level.entitiesForRendering())
					if (b instanceof net.mcreator.talassofobiateste.mecanica.Rosto r)
						System.out.println("[TESTE]   rosto forca=" + r.forca + " idade=" + r.tickCount + " erro da mira=" + Math.toDegrees(r.giro.transform(new org.joml.Vector3f(0, 0, 1)).angle(mc.player.getEyePosition().subtract(r.position()).toVector3f())) + " em " + r.position());
			}
			avancar(s);
		}
	}

	private static int telas, titulo;

	private static void apertar(net.minecraft.client.gui.screens.Screen t, String nome) {
		for (var b : List.copyOf(t.children()))
			if (b instanceof net.minecraft.client.gui.components.Button q && (nome == null || q.getMessage().getString().equals(nome))) {
				q.onPress();
				return;
			}
	}
	private static void avancar(MinecraftServer s) {
		tempo = 0;
		if (++passo >= CENAS.size()) {
			System.out.println("[TESTE] FIM");
			Minecraft.getInstance().options.getSoundSourceOptionInstance(net.minecraft.sounds.SoundSource.MASTER).set(volumeAntes);
			Minecraft.getInstance().options.save();
			Minecraft.getInstance().stop();
			return;
		}
		for (String c : CENAS.get(passo).comandos)
			s.execute(() -> {
				if (c.startsWith("!"))
					especial(s, c);
				else
					s.getCommands().performPrefixedCommand(s.createCommandSourceStack(), c);
			});
	}

	private static void criarMundo(Minecraft mc) {
		LevelSettings ls = new LevelSettings("teste", GameType.CREATIVE, false, Difficulty.NORMAL, true, new GameRules(), WorldDataConfiguration.DEFAULT);
		mc.createWorldOpenFlows().createFreshLevel("teste_" + System.currentTimeMillis(), ls, new WorldOptions(17L, true, false), reg -> reg.registryOrThrow(Registries.WORLD_PRESET)
				.getHolderOrThrow(net.minecraft.resources.ResourceKey.create(Registries.WORLD_PRESET, net.minecraft.resources.ResourceLocation.parse(M + "mar"))).value().createWorldDimensions(), mc.screen);
	}
}
