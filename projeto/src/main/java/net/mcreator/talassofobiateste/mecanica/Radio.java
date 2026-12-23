package net.mcreator.talassofobiateste.mecanica;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.Mirror;
import net.minecraft.world.level.block.Rotation;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.level.block.state.properties.BooleanProperty;
import net.minecraft.world.level.block.state.properties.DirectionProperty;
import net.minecraft.world.level.material.MapColor;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.VoxelShape;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.BuildCreativeModeTabContentsEvent;
import net.neoforged.neoforge.registries.RegisterEvent;

/** O radio da base. Modelo e textura: modelo/gerar_radio.py. "ligado" acende a luz vermelha e mexe o ponteiro. Nao quebra, porque a historia depende dele. O clique fica em Capitao. */
public class Radio extends Block {
	public static final DirectionProperty FRENTE = BlockStateProperties.HORIZONTAL_FACING;
	public static final BooleanProperty LIGADO = BooleanProperty.create("ligado");
	private static final ResourceLocation ID = ResourceLocation.fromNamespaceAndPath("talassofobia_mundo", "radio");
	private static final VoxelShape DEITADO = box(0.5, 0, 3.5, 15.5, 13, 13.5), EM_PE = box(2.5, 0, 0.5, 12.5, 13, 15.5);
	public static Block BLOCO;

	private Radio(BlockBehaviour.Properties p) {
		super(p);
		registerDefaultState(stateDefinition.any().setValue(FRENTE, Direction.NORTH).setValue(LIGADO, false));
	}

	@EventBusSubscriber(bus = EventBusSubscriber.Bus.MOD)
	public static class Registro {
		@SubscribeEvent
		public static void registrar(RegisterEvent event) {
			event.register(Registries.BLOCK, ID, () -> BLOCO = new Radio(BlockBehaviour.Properties.of().mapColor(MapColor.COLOR_GREEN).strength(-1, 3600000).noLootTable().sound(SoundType.METAL).noOcclusion()
					.lightLevel(e -> e.getValue(LIGADO) ? 9 : 5)));
			event.register(Registries.ITEM, ID, () -> new BlockItem(BLOCO, new Item.Properties()));
		}

		@SubscribeEvent
		public static void aba(BuildCreativeModeTabContentsEvent event) {
			if (event.getTabKey() == CreativeModeTabs.FUNCTIONAL_BLOCKS)
				event.accept(BLOCO);
		}
	}

	/** a base foi montada com uma caixa de musica marcando o lugar: troca uma vez so, tambem nos mundos antigos */
	static void trocar(ServerLevel m, BlockPos de, BlockPos ate) {
		var d = Eventos.dados(m.getServer());
		if (d.estado.getBoolean("_radio"))
			return;
		for (BlockPos p : BlockPos.betweenClosed(de, ate))
			if (m.getBlockState(p).is(Blocks.JUKEBOX)) {
				m.setBlock(p, BLOCO.defaultBlockState(), 3);
				d.estado.putBoolean("_radio", true);
				d.setDirty();
				return;
			}
	}

	/** acende ou apaga a luz de chamada */
	static void ligar(ServerLevel m, BlockPos p, boolean sim) {
		BlockState e = m.getBlockState(p);
		if (e.is(BLOCO) && e.getValue(LIGADO) != sim)
			m.setBlock(p, e.setValue(LIGADO, sim), 2);
	}

	@Override
	public BlockState getStateForPlacement(BlockPlaceContext c) {
		return defaultBlockState().setValue(FRENTE, c.getHorizontalDirection().getOpposite());
	}

	@Override
	protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> b) {
		b.add(FRENTE, LIGADO);
	}

	@Override
	protected VoxelShape getShape(BlockState e, BlockGetter m, BlockPos p, CollisionContext c) {
		return switch (e.getValue(FRENTE)) {
			case SOUTH -> box(0.5, 0, 2.5, 15.5, 13, 12.5);
			case EAST -> EM_PE;
			case WEST -> box(3.5, 0, 0.5, 13.5, 13, 15.5);
			default -> DEITADO;
		};
	}

	@Override
	protected BlockState rotate(BlockState e, Rotation r) {
		return e.setValue(FRENTE, r.rotate(e.getValue(FRENTE)));
	}

	@Override
	protected BlockState mirror(BlockState e, Mirror r) {
		return e.rotate(r.getRotation(e.getValue(FRENTE)));
	}
}