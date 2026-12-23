package net.mcreator.talassofobiateste.mecanica;

import java.util.List;

import net.minecraft.ChatFormatting;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.component.DataComponents;
import net.minecraft.core.registries.Registries;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.chat.Component;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.item.component.CustomData;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.phys.Vec3;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.BuildCreativeModeTabContentsEvent;
import net.neoforged.neoforge.registries.RegisterEvent;

/** Papeis escritos pelo Carlos, o mergulhador 017: dois na base (o 1 tem o lugar da cidade), dois no farol (varanda e entrada), um na cidade e um junto dele. Clicar abre e guarda. */
public class Papel extends Entity {
	public static final int QUANTOS = 6;
	public static final ResourceLocation ID = ResourceLocation.fromNamespaceAndPath("talassofobia_mundo", "papel");
	public static final EntityType<Papel> TIPO = EntityType.Builder.<Papel>of(Papel::new, MobCategory.MISC).sized(0.7F, 0.3F).clientTrackingRange(6).updateInterval(40).fireImmune().build("papel");
	private static final EntityDataAccessor<Integer> NUMERO = SynchedEntityData.defineId(Papel.class, EntityDataSerializers.INT);
	private static final EntityDataAccessor<Boolean> INCLINADO = SynchedEntityData.defineId(Papel.class, EntityDataSerializers.BOOLEAN);
	private static final String ACHADOS = "talasso_papeis";
	public static Item ITEM;

	public Papel(EntityType<Papel> tipo, Level mundo) {
		super(tipo, mundo);
		noPhysics = true;
	}

	@EventBusSubscriber(bus = EventBusSubscriber.Bus.MOD)
	public static class Registro {
		@SubscribeEvent
		public static void registrar(RegisterEvent event) {
			event.register(Registries.ENTITY_TYPE, ID, () -> TIPO);
			event.register(Registries.ITEM, ResourceLocation.fromNamespaceAndPath("talassofobia_mundo", "papel_carlos"), () -> ITEM = new Folha());
		}

		@SubscribeEvent
		public static void aba(BuildCreativeModeTabContentsEvent event) {
			if (event.getTabKey() == CreativeModeTabs.TOOLS_AND_UTILITIES)
				for (int i = 1; i <= QUANTOS; i++)
					event.accept(folha(i));
		}
	}

	private static class Folha extends Item {
		Folha() {
			super(new Properties().stacksTo(1));
		}

		@Override
		public InteractionResultHolder<ItemStack> use(Level m, Player j, InteractionHand mao) {
			ItemStack p = j.getItemInHand(mao);
			if (m.isClientSide())
				PapelDesenho.abrir(qual(p));
			return InteractionResultHolder.success(p);
		}

		@Override
		public Component getName(ItemStack p) {
			return Component.translatable("papel.talassofobia.nome", qual(p));
		}

		@Override
		public void appendHoverText(ItemStack p, TooltipContext c, List<Component> linhas, TooltipFlag f) {
			linhas.add(Component.translatable("papel.talassofobia.ler").withStyle(ChatFormatting.GRAY));
		}
	}

	public static ItemStack folha(int n) {
		ItemStack p = new ItemStack(ITEM);
		CompoundTag t = new CompoundTag();
		t.putInt("papel", n);
		p.set(DataComponents.CUSTOM_DATA, CustomData.of(t));
		return p;
	}

	private static int qual(ItemStack p) {
		return Math.max(1, Math.min(QUANTOS, Fotografia.dados(p).getInt("papel")));
	}

	public int numero() {
		return entityData.get(NUMERO);
	}

	public boolean inclinado() {
		return entityData.get(INCLINADO);
	}

	@Override
	public InteractionResult interactAt(Player j, Vec3 ponto, InteractionHand mao) {
		if (mao != InteractionHand.MAIN_HAND || isRemoved())
			return InteractionResult.PASS;
		if (!(j instanceof ServerPlayer s)) {
			PapelDesenho.abrir(numero());
			return InteractionResult.SUCCESS;
		}
		s.getInventory().placeItemBackInInventory(folha(numero()));
		CompoundTag g = Cidade.guardado(s);
		g.putInt(ACHADOS, g.getInt(ACHADOS) | 1 << numero());
		int n = Integer.bitCount(g.getInt(ACHADOS));
		s.sendSystemMessage(Component.translatable("papel.talassofobia.guardou", n, QUANTOS).withStyle(ChatFormatting.GRAY));
		if (n == QUANTOS)
			s.sendSystemMessage(Component.translatable("papel.talassofobia.todos").withStyle(ChatFormatting.GRAY));
		level().playSound(null, blockPosition(), SoundEvents.BOOK_PAGE_TURN, SoundSource.PLAYERS, 1, 0.8F);
		discard();
		return InteractionResult.SUCCESS;
	}

	// ------------------------------------------------------------ espalhar pelo mapa

	/** uma vez so por mundo, tambem nos mundos antigos; chamar depois da base e da cidade */
	static void espalhar(MinecraftServer s) {
		ServerLevel m = s.overworld();
		var d = Eventos.dados(s);
		CompoundTag dele = d.estado.getCompound("_mergulhador");
		if (d.estado.getBoolean("_papeis") || dele.isEmpty())
			return;
		naMesa(m, 1, new BlockPos(19, 322, 38), Direction.NORTH);                   // mesa de leitura da sala do radio
		naMesa(m, 2, new BlockPos(14, 328, 31), Direction.SOUTH);                   // posto de observacao
		Cidade.abrirVaranda(m);
		por(m, 3, 20.5, 347, 105.8, 170, false);                                    // varanda do farol, do lado que da para a base
		int rua = (int) dele.getDouble("y") + 6;
		BlockPos praca = chao(m, 20, rua, 154);
		por(m, 4, praca.getX() + 0.5, praca.getY(), praca.getZ() + 0.5, 25, false);  // no caminho entre o farol e a catedral
		m.setBlock(praca.east(), Blocks.SOUL_LANTERN.defaultBlockState().setValue(net.minecraft.world.level.block.LanternBlock.WATERLOGGED, true), 2);
		por(m, 5, dele.getDouble("x") + 1.3, dele.getDouble("y"), dele.getDouble("z") + 1.1, -20, false);
		d.estado.putBoolean("_papeis", true);
		d.setDirty();
	}

	/** a anotacao de dentro do farol veio depois: vale uma vez por mundo, tambem nos antigos */
	static void noFarol(MinecraftServer s) {
		var d = Eventos.dados(s);
		if (d.estado.getBoolean("_papel6") || !d.estado.getBoolean("_cidade"))
			return;
		ServerLevel m = s.overworld();
		BlockPos p = new BlockPos(20, 320, 112);                                   // no meio do piso de madeira, na altura da agua
		m.getChunk(p);
		m.setBlock(p, Blocks.BARREL.defaultBlockState().setValue(net.minecraft.world.level.block.BarrelBlock.FACING, Direction.UP), 2);
		if (m.getBlockState(p.east()).isAir() && m.getBlockState(p.east().below()).isFaceSturdy(m, p.east().below(), Direction.UP))
			m.setBlock(p.east(), Blocks.LANTERN.defaultBlockState(), 2);
		por(m, 6, p.getX() + 0.5, p.getY() + 1, p.getZ() + 0.5, 180, false);       // de frente para quem entra pela porta do norte
		d.estado.putBoolean("_papel6", true);
		d.setDirty();
	}

	private static void naMesa(ServerLevel m, int n, BlockPos p, Direction frente) {
		boolean mesa = m.getBlockState(p).is(Blocks.LECTERN);                       // se tiraram a mesa, o papel fica no chao
		por(m, n, p.getX() + 0.5, p.getY() + (mesa ? 1.02 : 0), p.getZ() + 0.5, frente.toYRot(), mesa);
	}

	/** o lugar com chao firme, plano e livre mais perto dali */
	private static BlockPos chao(ServerLevel m, int x, int rua, int z) {
		for (int longe = 0; longe < 14; longe++)
			for (int a = -longe; a <= longe; a++)
				for (int b = -longe; b <= longe; b++)
					if (Math.max(Math.abs(a), Math.abs(b)) == longe)
						for (int y = rua + 2; y >= rua - 1; y--) {
							BlockPos p = new BlockPos(x + a, y, z + b);
							if (livre(m, p) && livre(m, p.east()))
								return p;
						}
		return new BlockPos(x, rua + 1, z);
	}

	private static boolean livre(ServerLevel m, BlockPos p) {
		return m.getBlockState(p.below()).isFaceSturdy(m, p.below(), Direction.UP) && m.getBlockState(p).is(Blocks.WATER) && m.getBlockState(p.above()).is(Blocks.WATER);
	}

	private static void por(ServerLevel m, int n, double x, double y, double z, float giro, boolean inclinado) {
		Papel p = new Papel(TIPO, m);
		p.moveTo(x, y, z, giro, 0);
		p.entityData.set(NUMERO, n);
		p.entityData.set(INCLINADO, inclinado);
		m.addFreshEntity(p);
	}

	// ------------------------------------------------------------ resto da entidade
	@Override
	public void tick() {
		super.tick();
		setDeltaMovement(Vec3.ZERO);
	}

	@Override
	public boolean isPickable() {
		return !isRemoved();
	}

	@Override
	public boolean hurt(DamageSource d, float n) {
		return false;
	}

	@Override
	public boolean isPushedByFluid() {
		return false;
	}

	@Override
	protected void defineSynchedData(SynchedEntityData.Builder b) {
		b.define(NUMERO, 1);
		b.define(INCLINADO, false);
	}

	@Override
	protected void readAdditionalSaveData(CompoundTag t) {
		entityData.set(NUMERO, Math.max(1, Math.min(QUANTOS, t.getInt("numero"))));
		entityData.set(INCLINADO, t.getBoolean("inclinado"));
	}

	@Override
	protected void addAdditionalSaveData(CompoundTag t) {
		t.putInt("numero", numero());
		t.putBoolean("inclinado", inclinado());
	}
}