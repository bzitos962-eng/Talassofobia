package net.mcreator.talassofobiateste.mecanica;

import net.minecraft.core.BlockPos;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundSource;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.server.ServerStoppedEvent;
import net.neoforged.neoforge.event.tick.ServerTickEvent;

/**
 * Abertura da historia: o jogador nasce no barco, o radio chama e ele comenta. Quando ele clica no radio, tocam as falas do capitao gravadas pelo usuario, em ordem.
 * Depois o capitao da a primeira dica. Se o jogo fechar no meio, comeca de novo no proximo clique. Ouvir outra vez: /talassofobia transmissao
 */
@EventBusSubscriber
public class Transmissao {
	/** duracao de cada fala em ticks: capitao, base, sumico, causa, carlos, itens, carlos 017, perder; escrito por modelo/vozes_usuario.py */
	private static final int[] DURA = {48, 118, 144, 88, 229, 99, 148, 226};
	/** tick em que termina cada legenda de cada fala (textos em lang: radio.talassofobia.FALA.PARTE); escrito por modelo/legendas_radio.py, com o texto que o usuario mandou */
	private static final int[][] LEGENDAS = {{48}, {48, 118}, {74, 144}, {40, 88}, {70, 110, 158, 229}, {46, 99}, {26, 105, 148}, {60, 97, 145, 226}};
	private static final int PAUSA = 14;
	private static final String FEITA = "_abertura";

	private static ServerPlayer quem;
	private static ServerLevel mundo;
	private static BlockPos radio, lugar;
	private static int fala, tempo, chamando;

	/** true = o radio esta ocupado com a transmissao */
	public static boolean usar(ServerPlayer j, BlockPos pos) {
		if (radio != null)
			return true;
		if (Eventos.dados(j.server).estado.getBoolean(FEITA))
			return false;
		quem = j;
		mundo = j.serverLevel();
		radio = pos.immutable();
		fala = 0;
		tempo = -22;                                                             // da tempo do clique de atender
		j.server.getPlayerList().broadcastAll(new net.minecraft.network.protocol.game.ClientboundStopSoundPacket(ResourceLocation.fromNamespaceAndPath("talassofobia_mundo", "radio_chamando"), SoundSource.VOICE));
		mundo.playSound(null, radio, som("radio_atende"), SoundSource.VOICE, 3, 1);
		return true;
	}

	public static int repetir(ServerPlayer j) {
		radio = null;
		Eventos.dados(j.server).estado.remove(FEITA);
		return usar(j, j.blockPosition()) ? 1 : 0;
	}

	/** chegada: o radio fica chamando e o personagem comenta. A transmissao so comeca quando ele clica no radio. */
	private static void chegou(net.minecraft.server.MinecraftServer s) {
		var estado = Eventos.dados(s).estado;
		if (s.getTickCount() % 20 != 0 || estado.getBoolean(FEITA) || !estado.getBoolean("_base"))
			return;
		for (ServerPlayer j : s.getPlayerList().getPlayers()) {
			if (j.tickCount < 60 || Chegada.vendo(j) || !j.isAlive() || j.level() != s.overworld() || !j.blockPosition().closerThan(new BlockPos(20, 320, 20), 45))
				continue;
			boolean achou = achar(j.serverLevel());
			if (achou)
				Radio.ligar(j.serverLevel(), lugar, chamando % 2 == 0);                 // a luz pisca enquanto chama
			if (chamando % 8 == 0 && achou)
				j.serverLevel().playSound(null, lugar, som("radio_chamando"), SoundSource.VOICE, 3, 1);
			if (chamando >= 4 && chamando < 9)                                  // o personagem principal nao tem voz, so legenda
				j.displayClientMessage(Component.translatable("fala.talassofobia.radio"), true);
			chamando++;
			return;
		}
	}

	private static SoundEvent som(String n) {
		return SoundEvent.createVariableRangeEvent(ResourceLocation.fromNamespaceAndPath("talassofobia_mundo", n));
	}

	private static boolean achar(ServerLevel m) {
		if (lugar != null && m.getBlockState(lugar).is(Radio.BLOCO))
			return true;
		lugar = null;
		for (BlockPos p : BlockPos.betweenClosed(0, 305, 0, 40, 346, 46))
			if (m.getBlockState(p).is(Radio.BLOCO)) {
				lugar = p.immutable();
				return true;
			}
		return false;
	}

	@SubscribeEvent
	public static void aCadaTick(ServerTickEvent.Post event) {
		if (radio == null)
			chegou(event.getServer());
		if (radio == null || ++tempo < 0)
			return;
		if (fala == DURA.length) {
			var d = Eventos.dados(event.getServer());
			d.estado.putBoolean(FEITA, true);
			d.setDirty();
			Radio.ligar(mundo, radio, false);
			radio = null;
			if (!quem.hasDisconnected())
				Capitao.enviar(quem);
			return;
		}
		if (tempo == 0)
			Radio.ligar(mundo, radio, true);
		if (tempo == 0)
			mundo.playSound(null, radio, SoundEvent.createVariableRangeEvent(ResourceLocation.fromNamespaceAndPath("talassofobia_mundo", String.format("radio_%02d", fala + 1))), SoundSource.VOICE, 5, 1);                       // 5 = da para ouvir do barco
		int parte = 0;
		while (parte < LEGENDAS[fala].length - 1 && tempo >= LEGENDAS[fala][parte])
			parte++;
		if (LEGENDAS[fala].length > 0 && tempo < DURA[fala] && (tempo % 10 == 0 || parte > 0 && tempo == LEGENDAS[fala][parte - 1]))                  // legenda pequena, embaixo, para quem esta perto do radio
			for (ServerPlayer p : mundo.players())
				if (p.blockPosition().closerThan(radio, 32))
					p.displayClientMessage(Component.translatable("radio.talassofobia." + (fala + 1) + "." + (parte + 1)), true);
		if (tempo >= DURA[fala] + PAUSA) {
			fala++;
			tempo = -1;
		}
	}

	@SubscribeEvent
	public static void fechou(ServerStoppedEvent event) {
		radio = lugar = null;
		chamando = 0;
		quem = null;
		mundo = null;
	}
}