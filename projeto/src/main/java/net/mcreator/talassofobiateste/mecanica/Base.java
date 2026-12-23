package net.mcreator.talassofobiateste.mecanica;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.GameRules;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.LadderBlock;
import net.minecraft.world.level.block.entity.ChestBlockEntity;
import net.minecraft.world.level.dimension.DimensionType;
import net.minecraft.world.level.levelgen.structure.templatesystem.StructurePlaceSettings;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.entity.player.PlayerEvent;
import net.neoforged.neoforge.event.level.LevelEvent;
import net.neoforged.neoforge.event.server.ServerStartedEvent;

/** No mundo Talassofobia a base ja esta no mar quando o jogo comeca, e o jogador nasce (e renasce, se nao tiver cama) no barco, de frente para o armario. */
@EventBusSubscriber
public class Base {
	private static final ResourceKey<DimensionType> MAR = ResourceKey.create(Registries.DIMENSION_TYPE, ResourceLocation.parse("talassofobia_teste:mar"));
	private static final BlockPos CANTO = new BlockPos(0, 305, 0), NASCE = new BlockPos(23, 320, 9);

	private static boolean mar(ServerLevel m) {
		return m.dimensionTypeRegistration().is(MAR);
	}

	@SubscribeEvent
	public static void lugarDeNascer(LevelEvent.CreateSpawnPosition event) {
		if (event.getLevel() instanceof ServerLevel m && mar(m)) {
			event.getSettings().setSpawn(NASCE, -90);
			m.getGameRules().getRule(GameRules.RULE_SPAWN_RADIUS).set(0, m.getServer());
			event.setCanceled(true);
		}
	}

	@SubscribeEvent
	public static void comecou(ServerStartedEvent event) {
		boolean nova = montar(event.getServer());
		fecharPoco(event.getServer());
		limparCais(event.getServer());
		pisoDeDentro(event.getServer());
		escadas(event.getServer());
		noBau(event.getServer(), "_armas", Armas.ARPAO, Armas.LANCA);
		noBau(event.getServer(), "_mergulho", Mergulho.MASCARA, Mergulho.TANQUES);
		if (nova)
			Jogadores.mundoNovo(event.getServer());
		if (mar(event.getServer().overworld())) {
			Radio.trocar(event.getServer().overworld(), CANTO, CANTO.offset(40, 41, 46));
			Cidade.montar(event.getServer());
			Papel.espalhar(event.getServer());
			Papel.noFarol(event.getServer());
			LuzDoFarol.instalar(event.getServer());
			Ovo.noNinho(event.getServer());
			Isca.pendurar(event.getServer());
		}
	}

	/** monta a base uma vez so por mundo; devolve se montou agora */
	public static boolean montar(MinecraftServer s) {
		ServerLevel m = s.overworld();
		var d = Eventos.dados(s);
		if (!mar(m) || d.estado.getBoolean("_base"))
			return false;
		var modelo = m.getStructureManager().get(ResourceLocation.parse("talassofobia_teste:base_flutuante"));
		if (modelo.isEmpty())
			return false;
		d.estado.putBoolean("_base", true);
		d.setDirty();
		for (BlockPos p : BlockPos.betweenClosed(CANTO, CANTO.offset(modelo.get().getSize())))
			if (m.getBlockState(p).is(Blocks.JUKEBOX))                             // mundo antigo, com a base ja posta por comando
				return false;
		return modelo.get().placeInWorld(m, CANTO, CANTO, new StructurePlaceSettings(), m.getRandom(), 2);
	}

	/** uma vez por mundo, novo ou antigo: tira o portal de madeira e o poco de mergulho, e o piso vira vidro inteiro. So mexe nas pecas que vieram com a base. */
	private static void fecharPoco(MinecraftServer s) {
		ServerLevel m = s.overworld();
		var d = Eventos.dados(s);
		if (!mar(m) || d.estado.getBoolean("_poco") || !d.estado.getBoolean("_base"))
			return;
		for (BlockPos p : BlockPos.betweenClosed(13, 322, 19, 23, 332, 21))       // portal
			tirar(m, p, Blocks.STRIPPED_SPRUCE_LOG, Blocks.SPRUCE_STAIRS, Blocks.WEATHERED_COPPER, Blocks.CHAIN, Blocks.LANTERN);
		for (BlockPos p : BlockPos.betweenClosed(18, 313, 22, 18, 321, 23))       // escada do poco
			tirar(m, p, Blocks.STRIPPED_SPRUCE_LOG, Blocks.LADDER);
		for (BlockPos p : BlockPos.betweenClosed(15, 321, 17, 21, 321, 23)) {
			tirar(m, p, Blocks.YELLOW_CONCRETE, Blocks.BLACK_CONCRETE);
			if (m.getBlockState(p).isAir())
				m.setBlock(p, Blocks.GLASS.defaultBlockState(), 3);
		}
		d.estado.putBoolean("_poco", true);
		d.setDirty();
	}

	/** tira as madeiras (cabecos de amarrar) que ficavam no caminho de quem anda, duas em cada cais */
	private static void limparCais(MinecraftServer s) {
		ServerLevel m = s.overworld();
		var d = Eventos.dados(s);
		if (!mar(m) || d.estado.getBoolean("_cais2") || !d.estado.getBoolean("_base"))
			return;
		for (int x : new int[] { 19, 27 })
			for (int z : new int[] { 5, 10 })
				tirar(m, new BlockPos(x, 321, z), Blocks.STRIPPED_SPRUCE_LOG);
		tirar(m, new BlockPos(18, 332, 20), Blocks.COPPER_BLOCK, Blocks.EXPOSED_COPPER, Blocks.WEATHERED_COPPER, Blocks.OXIDIZED_COPPER);      // meio do portal: o cobre envelhece e muda de tipo
		BlockPos buraco = new BlockPos(19, 320, 11);                              // faltava uma tabua ao lado de uma delas
		if (m.getBlockState(buraco).canBeReplaced())
			m.setBlock(buraco, Blocks.SPRUCE_PLANKS.defaultBlockState(), 3);
		d.estado.putBoolean("_cais2", true);
		d.setDirty();
	}

	/** dentro da cabine (radio e quarto) o piso e todo de madeira; vidro, so no deque */
	private static void pisoDeDentro(MinecraftServer s) {
		ServerLevel m = s.overworld();
		var d = Eventos.dados(s);
		if (!mar(m) || d.estado.getBoolean("_piso") || !d.estado.getBoolean("_base"))
			return;
		for (BlockPos p : BlockPos.betweenClosed(10, 321, 28, 26, 321, 39))
			if (m.getBlockState(p).is(Blocks.GLASS))
				m.setBlock(p, (Math.floorMod(p.getX() * 31 + p.getZ() * 17, 11) == 0 ? Blocks.DARK_OAK_PLANKS : Blocks.SPRUCE_PLANKS).defaultBlockState(), 2 | 16);
		d.estado.putBoolean("_piso", true);
		d.setDirty();
	}

	/** escadas da agua para os dois cais, alem da que ja vem na ponta: cada uma presa numa coluna debaixo da beirada */
	private static void escadas(MinecraftServer s) {
		ServerLevel m = s.overworld();
		var d = Eventos.dados(s);
		if (!mar(m) || d.estado.getBoolean("_escadas") || !d.estado.getBoolean("_base"))
			return;
		escada(m, 17, 6, Direction.WEST);
		escada(m, 17, 10, Direction.WEST);
		escada(m, 28, 7, Direction.EAST);
		escada(m, 27, 4, Direction.NORTH);
		d.estado.putBoolean("_escadas", true);
		d.setDirty();
	}

	/** x, z = beirada do cais; so ocupa agua ou ar */
	private static void escada(ServerLevel m, int x, int z, Direction lado) {
		for (int y = 317; y <= 320; y++) {
			BlockPos coluna = new BlockPos(x, y, z), p = coluna.relative(lado);
			if (m.getBlockState(coluna).canBeReplaced())
				m.setBlock(coluna, Blocks.STRIPPED_SPRUCE_LOG.defaultBlockState(), 3);
			if (m.getBlockState(p).canBeReplaced())
				m.setBlock(p, Blocks.LADDER.defaultBlockState().setValue(LadderBlock.FACING, lado).setValue(LadderBlock.WATERLOGGED, m.getFluidState(p).isSource()), 3);
		}
	}

	private static void tirar(ServerLevel m, BlockPos p, net.minecraft.world.level.block.Block... pecas) {
		var b = m.getBlockState(p);
		for (var peca : pecas)
			if (b.is(peca)) {
				m.setBlock(p, p.getY() < 320 ? Blocks.WATER.defaultBlockState() : Blocks.AIR.defaultBlockState(), 2 | 16);
				return;
			}
	}

	/** poe itens no bau do quarto, junto da camera; vale tambem para mundo comecado antes de eles existirem */
	private static void noBau(MinecraftServer s, String marca, net.minecraft.world.item.Item... itens) {
		ServerLevel m = s.overworld();
		var d = Eventos.dados(s);
		if (!mar(m) || d.estado.getBoolean(marca))
			return;
		ChestBlockEntity bau = null;
		for (BlockPos p : BlockPos.betweenClosed(CANTO, CANTO.offset(40, 41, 46)))
			if (m.getBlockEntity(p) instanceof ChestBlockEntity b && (bau == null || b.hasAnyOf(java.util.Set.of(Fotografia.CAMERA))))
				bau = b;
		if (bau == null)
			return;
		for (var item : itens)
			for (int i = 0; i < bau.getContainerSize(); i++)
				if (bau.getItem(i).isEmpty()) {
					bau.setItem(i, new net.minecraft.world.item.ItemStack(item));
					break;
				}
		d.estado.putBoolean(marca, true);
		d.setDirty();
	}

	static void noBarco(ServerPlayer j) {
		j.teleportTo(j.server.overworld(), NASCE.getX(), NASCE.getY(), NASCE.getZ() + 0.1, -90, 4);
	}

	@SubscribeEvent
	public static void entrou(PlayerEvent.PlayerLoggedInEvent event) {
		if (!(event.getEntity() instanceof ServerPlayer j) || !mar(j.server.overworld()))
			return;
		var antes = j.getPersistentData().getCompound(Player.PERSISTED_NBT_TAG);
		if (antes.getBoolean("talasso_chegou"))
			return;
		antes.putBoolean("talasso_chegou", true);
		j.getPersistentData().put(Player.PERSISTED_NBT_TAG, antes);
		noBarco(j);
		Chegada.comecar(j);
	}

	@SubscribeEvent
	public static void renasceu(PlayerEvent.PlayerRespawnEvent event) {
		if (!event.isEndConquered() && event.getEntity() instanceof ServerPlayer j && mar(j.serverLevel()) && j.getRespawnPosition() == null)
			noBarco(j);
	}
}