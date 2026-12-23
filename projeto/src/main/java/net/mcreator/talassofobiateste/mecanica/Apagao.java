package net.mcreator.talassofobiateste.mecanica;

import net.minecraft.core.BlockPos;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.ListTag;
import net.minecraft.nbt.NbtUtils;
import net.minecraft.nbt.Tag;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.server.ServerStartedEvent;
import net.neoforged.neoforge.event.tick.ServerTickEvent;

/** Na primeira vez que alguem chega na rua da cidade, as luzes piscam e se apagam por pouco mais de um minuto, e o Leviata passa por cima. E o que o Carlos conta no papel do dia 2. */
@EventBusSubscriber
public class Apagao {
	private static final String JA = "talasso_apagao", NA_RUA = "talasso_na_rua", LUZES = "_luzes";
	private static final int DEMORA = 120, DURA = 1500;
	/** -1 = nada acontecendo; os blocos apagados ficam salvos no mundo, para voltarem mesmo se o jogo for fechado no meio */
	private static int t = -1;
	private static ServerPlayer quem;

	@SubscribeEvent
	public static void abriu(ServerStartedEvent event) {
		t = -1;
		acender(event.getServer());
	}

	@SubscribeEvent
	public static void aCadaTick(ServerTickEvent.Post event) {
		MinecraftServer s = event.getServer();
		if (t < 0) {
			if (s.getTickCount() % 10 == 0)
				for (ServerPlayer j : s.getPlayerList().getPlayers()) {
					CompoundTag g = Cidade.guardado(j);
					if (g.getBoolean(JA) || !j.isAlive() || j.isSpectator() || !Cidade.naRua(j))
						continue;
					g.putInt(NA_RUA, g.getInt(NA_RUA) + 10);
					if (g.getInt(NA_RUA) >= DEMORA) {
						g.putBoolean(JA, true);
						comecar(j);
						return;
					}
				}
			return;
		}
		t++;
		if (t == 1 || t == 13 || t == 26)
			apagar(s);
		if (t == 7 || t == 20)
			acender(s);
		if (t == 60 && !quem.hasDisconnected()) {
			Cidade.frase(quem, "fala.talassofobia.luzes");
			quem.playNotifySound(SaltoDoLeviata.som("espreita"), SoundSource.VOICE, 1, 0.7F);
		}
		if (t >= DURA) {
			acender(s);
			t = -1;
			quem = null;
		}
	}

	public static void comecar(ServerPlayer j) {
		if (t >= 0)
			return;
		t = 0;
		quem = j;
		Eventos.porCima(j, Cidade.naRua(j) ? Cidade.rua(j.serverLevel()) + 60 : j.getY() + 60);      // logo acima da torre da catedral
	}

	private static void apagar(MinecraftServer s) {
		ServerLevel m = s.overworld();
		var d = Eventos.dados(s);
		ListTag l = new ListTag();
		for (BlockPos p : Cidade.luzes(m)) {
			BlockState e = m.getBlockState(p);
			if (e.getLightEmission(m, p) == 0)
				continue;
			CompoundTag c = new CompoundTag();
			c.put("p", NbtUtils.writeBlockPos(p));
			c.put("e", NbtUtils.writeBlockState(e));
			l.add(c);
			m.setBlock(p, apagado(e), Block.UPDATE_CLIENTS | Block.UPDATE_KNOWN_SHAPE);
		}
		if (l.isEmpty())
			return;
		d.estado.put(LUZES, l);
		d.setDirty();
		if (quem != null)
			quem.playNotifySound(SoundEvents.BEACON_DEACTIVATE, SoundSource.AMBIENT, 1, 0.5F);
	}

	/** so para o teste */
	public static int tempo(int pular) {
		return t += t < 0 ? 0 : pular;
	}

	/** so para o teste: quantas luzes da cidade estao acesas */
	public static long acesas(MinecraftServer s) {
		return Cidade.luzes(s.overworld()).stream().filter(p -> s.overworld().getBlockState(p).getLightEmission(s.overworld(), p) > 0).count();
	}

	private static BlockState apagado(BlockState e) {
		return (e.is(Blocks.SEA_LANTERN) ? Blocks.DARK_PRISMARINE : Blocks.WATER).defaultBlockState();
	}

	private static void acender(MinecraftServer s) {
		var d = Eventos.dados(s);
		if (!d.estado.contains(LUZES))
			return;
		ServerLevel m = s.overworld();
		for (Tag q : d.estado.getList(LUZES, Tag.TAG_COMPOUND)) {
			CompoundTag c = (CompoundTag) q;
			BlockState e = NbtUtils.readBlockState(BuiltInRegistries.BLOCK.asLookup(), c.getCompound("e"));
			NbtUtils.readBlockPos(c, "p").ifPresent(p -> {
				if (m.getBlockState(p).is(apagado(e).getBlock()))                       // se construiram ali nesse meio tempo, fica o que esta
					m.setBlock(p, e, Block.UPDATE_CLIENTS | Block.UPDATE_KNOWN_SHAPE);
			});
		}
		d.estado.remove(LUZES);
		d.setDirty();
	}
}