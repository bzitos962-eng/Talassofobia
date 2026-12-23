package net.mcreator.talassofobiateste.mecanica;

import java.util.Arrays;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Vec3i;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.chat.Component;
import net.minecraft.network.protocol.game.ClientboundSetSubtitleTextPacket;
import net.minecraft.network.protocol.game.ClientboundSetTitleTextPacket;
import net.minecraft.network.protocol.game.ClientboundSetTitlesAnimationPacket;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.levelgen.structure.templatesystem.StructurePlaceSettings;

/**
 * Cidade afundada em lugar fixo, ao sul da base, com o farol que sobe do fundo ate fora da agua. Na cripta da catedral esta o mergulhador 017.
 * A placa dele e o objetivo da missao: prova que ele morreu. O que atrai o Leviata e o ovo que esta na mesma cripta (Ovo.java).
 */
public class Cidade {
	private static final int CX = 20, CZ = 190, FX = 20, FZ = 112;               // meio da cidade (121 x 121) e meio do farol (25 x 25)
	private static final int MAR_NO_FAROL = 372;                                // y do farol (dentro do arquivo) que fica na linha da agua
	private static final String PLACA = "talasso_placa";

	private static ResourceLocation id(String n) {
		return ResourceLocation.fromNamespaceAndPath("talassofobia_teste", n);
	}

	/** quanto falta, em blocos, para chegar na parte plana (cidade, farol e o caminho entre os dois) */
	private static double fora(int x, int z) {
		double cidade = Math.hypot(x - CX, z - CZ) - 63, farol = Math.hypot(x - FX, z - FZ) - 14;
		double caminho = Math.hypot(Math.max(0, Math.abs(x - FX) - 5), Math.max(0, Math.max(FZ - z, z - CZ)));
		return Math.max(0, Math.min(cidade, Math.min(farol, caminho)));
	}

	/** monta uma vez so por mundo, tambem nos mundos comecados antes de ela existir */
	static void montar(MinecraftServer s) {
		ServerLevel m = s.overworld();
		var d = Eventos.dados(s);
		if (d.estado.getBoolean("_cidade"))
			return;
		var cidade = m.getStructureManager().get(id("cidade_afundada"));
		var farol = m.getStructureManager().get(id("farol"));
		if (cidade.isEmpty() || farol.isEmpty())
			return;
		int[] alturas = new int[169];
		for (int i = 0; i < 169; i++)
			alturas[i] = Eventos.fundoDoMar(m, CX - 60 + i % 13 * 10, CZ - 60 + i / 13 * 10) - 1;
		Arrays.sort(alturas);
		int rua = Math.max(-40, alturas[84]);                                    // a altura do meio: corta e aterra o menos possivel
		tirarRochas(m);
		aplainar(m, rua);
		StructurePlaceSettings jeito = new StructurePlaceSettings().setKnownShape(true);
		BlockPos canto = new BlockPos(CX - 60, rua - 7, CZ - 60);
		cidade.get().placeInWorld(m, canto, canto, jeito, m.getRandom(), 2 | 16);
		BlockPos pe = new BlockPos(FX - 12, 320 - MAR_NO_FAROL, FZ - 12);
		farol.get().placeInWorld(m, pe, pe, jeito, m.getRandom(), 2 | 16);
		for (int x = -9; x <= 9; x++)                                            // chao de dentro do farol, no nivel da rua
			for (int z = -9; z <= 9; z++)
				if (x * x + z * z < 81)
					for (int y = pe.getY(); y <= rua; y++)
						m.setBlock(new BlockPos(FX + x, y, FZ + z), (y == rua ? Blocks.POLISHED_ANDESITE : Blocks.STONE).defaultBlockState(), 2 | 16);
		for (int x = -1; x <= 1; x++)                                            // porta do farol, virada para a cidade
			for (int z = 4; z <= 11; z++)
				for (int y = 1; y <= (x == 0 ? 4 : 3); y++)
					m.setBlock(new BlockPos(FX + x, rua + y, FZ + z), Blocks.WATER.defaultBlockState(), 2 | 16);
		Mergulhador b = new Mergulhador(Mergulhador.TIPO, m);
		b.moveTo(canto.getX() + 62.5, canto.getY() + 1, canto.getZ() + 52.2, 0, 0);     // sentado no fundo da cripta, de frente para a escada
		m.addFreshEntity(b);
		CompoundTag lugar = new CompoundTag();
		lugar.putDouble("x", b.getX());
		lugar.putDouble("y", b.getY());
		lugar.putDouble("z", b.getZ());
		d.estado.put("_mergulhador", lugar);
		d.estado.putBoolean("_cidade", true);
		d.setDirty();
	}

	/** refaz o alto do farol: nos primeiros mundos a escada acabava embaixo do teto e nao dava para chegar na varanda */
	static void abrirVaranda(ServerLevel m) {
		var farol = m.getStructureManager().get(id("farol"));
		if (farol.isEmpty())
			return;
		BlockPos pe = new BlockPos(FX - 12, 320 - MAR_NO_FAROL, FZ - 12);
		int piso = pe.getY() + 398;
		for (BlockPos p : BlockPos.betweenClosed(FX - 5, piso, FZ - 5, FX + 5, piso + 2, FZ + 5))
			m.setBlock(p, Blocks.AIR.defaultBlockState(), 2 | 16);
		var alto = new net.minecraft.world.level.levelgen.structure.BoundingBox(FX - 12, piso - 4, FZ - 12, FX + 12, piso + 13, FZ + 12);
		farol.get().placeInWorld(m, pe, pe, new StructurePlaceSettings().setKnownShape(true).setBoundingBox(alto), m.getRandom(), 2 | 16);
	}

	/** montanhas e agulhas que cairam em cima do lugar saem inteiras, para nao ficarem cortadas ao meio */
	private static void tirarRochas(ServerLevel m) {
		var caixas = new java.util.HashSet<net.minecraft.world.level.levelgen.structure.BoundingBox>();
		for (int x = CX - 90 >> 4; x <= CX + 90 >> 4; x++)
			for (int z = FZ - 40 >> 4; z <= CZ + 90 >> 4; z++) {
				m.getChunk(x, z);
				for (var r : m.structureManager().startsForStructure(new net.minecraft.world.level.ChunkPos(x, z), e -> true))
					caixas.add(r.getBoundingBox());
			}
		BlockPos.MutableBlockPos p = new BlockPos.MutableBlockPos();
		for (var c : caixas)
			for (int x = c.minX(); x <= c.maxX(); x++)
				for (int z = c.minZ(); z <= c.maxZ(); z++)
					for (int y = Eventos.fundoDoMar(m, x, z); y <= c.maxY(); y++)
						if (!m.getBlockState(p.set(x, y, z)).is(Blocks.WATER))
							m.setBlock(p, Blocks.WATER.defaultBlockState(), 2 | 16);
	}

	/** deixa o chao natural na altura da rua, com rampa em volta, e tira pedras e plantas que estiverem no lugar */
	private static void aplainar(ServerLevel m, int rua) {
		BlockState agua = Blocks.WATER.defaultBlockState(), pedra = Blocks.STONE.defaultBlockState(), cascalho = Blocks.GRAVEL.defaultBlockState();
		BlockPos.MutableBlockPos p = new BlockPos.MutableBlockPos();
		for (int x = CX - 90; x <= CX + 90; x++)
			for (int z = FZ - 40; z <= CZ + 90; z++) {
				double longe = fora(x, z);
				if (longe > 26)
					continue;
				int chao = Eventos.fundoDoMar(m, x, z) - 1, folga = (int) (longe * 0.9), alvo = Math.max(rua - folga, Math.min(rua + folga, chao));
				for (int y = chao; y <= alvo; y++)
					m.setBlock(p.set(x, y, z), y == alvo ? cascalho : pedra, 2 | 16);
				for (int y = longe == 0 ? rua + 70 : chao + 4; y > alvo; y--)
					if (!m.getBlockState(p.set(x, y, z)).is(Blocks.WATER))
						m.setBlock(p, agua, 2 | 16);
			}
	}

	static CompoundTag guardado(Player j) {
		var t = j.getPersistentData();
		if (!t.contains(Player.PERSISTED_NBT_TAG))
			t.put(Player.PERSISTED_NBT_TAG, new CompoundTag());
		return t.getCompound(Player.PERSISTED_NBT_TAG);
	}

	/** clicou no mergulhador: pega a placa 017 */
	static boolean pegar(ServerPlayer j) {
		if (j.getInventory().contains(p -> p.is(Aparelhos.PLACA)))
			return false;
		CompoundTag g = guardado(j);
		j.getInventory().placeItemBackInInventory(new ItemStack(Aparelhos.PLACA));
		j.serverLevel().playSound(null, j.blockPosition(), SoundEvents.CHAIN_BREAK, SoundSource.PLAYERS, 0.8F, 0.6F);
		j.playNotifySound(SaltoDoLeviata.som("abismo_fundo"), SoundSource.VOICE, 1, 0.8F);
		if (g.getInt(PLACA) == 0) {
			g.putInt(PLACA, 1);
			j.sendSystemMessage(Component.translatable("fala.talassofobia.placa"));
		}
		return true;
	}

	/** frase grande no meio da tela */
	static void frase(ServerPlayer j, String chave) {
		j.connection.send(new ClientboundSetTitlesAnimationPacket(12, 80, 25));
		j.connection.send(new ClientboundSetSubtitleTextPacket(Component.translatable(chave)));
		j.connection.send(new ClientboundSetTitleTextPacket(Component.empty()));
	}

	static int rua(ServerLevel m) {
		return (int) Eventos.dados(m.getServer()).estado.getCompound("_mergulhador").getDouble("y") + 6;
	}

	/** perto da praca, na altura das ruas */
	static boolean naRua(ServerPlayer j) {
		return j.level() == j.server.overworld() && Math.hypot(j.getX() - CX, j.getZ() - CZ) < 48 && Eventos.dados(j.server).estado.contains("_mergulhador") && Math.abs(j.getY() - rua(j.serverLevel()) - 6) < 16;
	}

	/** onde ficam as luzes da cidade, contando a que esta ao lado do papel */
	static java.util.List<BlockPos> luzes(ServerLevel m) {
		var l = new java.util.ArrayList<BlockPos>();
		int rua = rua(m);
		BlockPos canto = new BlockPos(CX - 60, rua - 7, CZ - 60);
		var cidade = m.getStructureManager().get(id("cidade_afundada"));
		if (cidade.isPresent())
			for (var b : new net.minecraft.world.level.block.Block[]{Blocks.SOUL_LANTERN, Blocks.SEA_LANTERN, Blocks.SEA_PICKLE})
				for (var i : cidade.get().filterBlocks(canto, new StructurePlaceSettings(), b))
					l.add(i.pos());
		for (BlockPos p : BlockPos.betweenClosed(CX - 15, rua - 1, 139, CX + 15, rua + 4, 169))
			if (m.getBlockState(p).is(Blocks.SOUL_LANTERN) && !l.contains(p))
				l.add(p.immutable());
		return l;
	}

	/** na base ou no barco, fora da agua */
	static boolean naBase(ServerPlayer j) {
		return j.getX() > -3 && j.getX() < 44 && j.getZ() > -3 && j.getZ() < 50 && j.getY() > 316 && j.getY() < 350 && !j.isUnderWater();
	}
}