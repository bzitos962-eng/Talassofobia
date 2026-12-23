package net.mcreator.talassofobiateste.mecanica;

import java.util.ArrayList;
import java.util.List;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.network.chat.Component;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.ChestBlock;
import net.minecraft.world.level.block.entity.ChestBlockEntity;
import net.minecraft.world.level.block.state.properties.ChestType;

/**
 * Quantas pessoas vao jogar: escolhido ao criar o mundo (MundoPadrao) e, depois, com /talassofobia jogadores.
 * O bau do quarto recebe um kit de mergulho e 32 carnes para cada um. O primeiro kit ja vem com a base. Se nao couber, vira bau duplo.
 */
public class Jogadores {
	static final int MAX = 6, CARNES = 32;
	/** a tela de criar mundo escreve aqui; o servidor do mesmo jogo le quando monta a base. Num servidor separado vale 1. */
	static volatile int escolhido = 1;
	private static final BlockPos BAU = new BlockPos(25, 322, 33);

	/** mundo novo, com o primeiro kit ja no bau */
	static void mundoNovo(MinecraftServer s) {
		int n = Math.clamp(escolhido, 1, MAX);
		guardar(s, n);
		ChestBlockEntity bau = bau(s.overworld(), BAU);
		int tem = bau == null ? 0 : bau.countItem(Items.COOKED_BEEF);
		por(s.overworld(), kits(n - 1, CARNES * n - tem));
	}

	/** chegou mais gente num mundo ja comecado: poe no bau so o que falta; o que nao couber vai para quem pediu */
	static int mudar(ServerPlayer j, int n) {
		int tem = Math.max(1, Eventos.dados(j.server).estado.getInt("_jogadores"));
		if (n <= tem) {
			j.sendSystemMessage(Component.translatable("jogadores.talassofobia.ja", tem));
			return 0;
		}
		guardar(j.server, n);
		for (ItemStack i : por(j.server.overworld(), kits(n - tem, CARNES * (n - tem))))
			j.getInventory().placeItemBackInInventory(i);
		j.sendSystemMessage(Component.translatable("jogadores.talassofobia.pronto", n));
		return 1;
	}

	private static void guardar(MinecraftServer s, int n) {
		var d = Eventos.dados(s);
		d.estado.putInt("_jogadores", n);
		d.setDirty();
	}

	private static List<ItemStack> kits(int quantos, int carnes) {
		List<ItemStack> l = new ArrayList<>();
		for (int i = 0; i < quantos; i++)
			for (Item q : new Item[] { Mergulho.MASCARA, Mergulho.TANQUES, Fotografia.CAMERA, Aparelhos.RADAR, Aparelhos.HIDROFONE, Armas.ARPAO, Armas.LANCA })
				l.add(new ItemStack(q));
		for (; carnes > 0; carnes -= 64)
			l.add(new ItemStack(Items.COOKED_BEEF, Math.min(64, carnes)));
		return l;
	}

	private static ChestBlockEntity bau(ServerLevel m, BlockPos p) {
		return m.getBlockEntity(p) instanceof ChestBlockEntity b ? b : null;
	}

	/** devolve o que nao coube */
	private static List<ItemStack> por(ServerLevel m, List<ItemStack> itens) {
		List<ItemStack> sobra = encher(bau(m, BAU), itens);
		return sobra.isEmpty() || !dobrar(m) ? sobra : encher(bau(m, BAU.south()), sobra);
	}

	private static List<ItemStack> encher(ChestBlockEntity bau, List<ItemStack> itens) {
		List<ItemStack> sobra = new ArrayList<>();
		for (ItemStack i : itens) {
			for (int v = 0; bau != null && v < bau.getContainerSize() && !i.isEmpty(); v++) {
				ItemStack la = bau.getItem(v);
				if (la.isEmpty()) {
					bau.setItem(v, i);
					i = ItemStack.EMPTY;
				} else if (ItemStack.isSameItemSameComponents(la, i) && la.getCount() < la.getMaxStackSize()) {
					int q = Math.min(i.getCount(), la.getMaxStackSize() - la.getCount());
					la.grow(q);
					i.shrink(q);
					bau.setChanged();
				}
			}
			if (!i.isEmpty())
				sobra.add(i);
		}
		return sobra;
	}

	/** segundo bau encostado no primeiro, do lado sul; ambos virados para o oeste */
	private static boolean dobrar(ServerLevel m) {
		var a = m.getBlockState(BAU);
		var b = m.getBlockState(BAU.south());
		if (!a.is(Blocks.CHEST) || a.getValue(ChestBlock.FACING) != Direction.WEST)
			return false;
		if (b.is(Blocks.CHEST))
			return a.getValue(ChestBlock.TYPE) == ChestType.RIGHT;
		if (a.getValue(ChestBlock.TYPE) != ChestType.SINGLE || !b.canBeReplaced())
			return false;
		m.setBlock(BAU, a.setValue(ChestBlock.TYPE, ChestType.RIGHT), 2 | 16);
		m.setBlock(BAU.south(), a.setValue(ChestBlock.TYPE, ChestType.LEFT), 2 | 16);
		return true;
	}
}