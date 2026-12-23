package net.mcreator.talassofobiateste.mecanica;

import net.minecraft.core.BlockPos;
import net.minecraft.core.registries.Registries;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.tags.FluidTags;
import net.minecraft.util.RandomSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;
import net.minecraft.world.entity.MobSpawnType;
import net.minecraft.world.entity.SpawnGroupData;
import net.minecraft.world.entity.animal.AbstractSchoolingFish;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.dimension.DimensionType;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.entity.EntityAttributeCreationEvent;
import net.neoforged.neoforge.event.tick.ServerTickEvent;
import net.neoforged.neoforge.registries.RegisterEvent;

/** Peixe pequeno: nada em grupo, foge do jogador e vira comida. E o unico bicho que o arpao e a lanca matam. Aparece sozinho em volta de quem joga. */
public class Peixe extends AbstractSchoolingFish {
	public static final ResourceLocation ID = ResourceLocation.fromNamespaceAndPath("talassofobia_mundo", "peixe");
	public static final EntityType<Peixe> TIPO = EntityType.Builder.<Peixe>of(Peixe::new, MobCategory.WATER_AMBIENT).sized(0.7F, 0.5F).clientTrackingRange(5).build("peixe");
	private static final EntityDataAccessor<Integer> COR = SynchedEntityData.defineId(Peixe.class, EntityDataSerializers.INT);
	private static final ResourceKey<DimensionType> MAR = ResourceKey.create(Registries.DIMENSION_TYPE, ResourceLocation.parse("talassofobia_teste:mar"));
	private static final int MAXIMO = 26;                                       // peixes em volta de cada jogador

	public Peixe(EntityType<Peixe> tipo, Level mundo) {
		super(tipo, mundo);
	}

	@EventBusSubscriber(bus = EventBusSubscriber.Bus.MOD)
	public static class Registro {
		@SubscribeEvent
		public static void registrar(RegisterEvent event) {
			event.register(Registries.ENTITY_TYPE, ID, () -> TIPO);
		}

		@SubscribeEvent
		public static void vida(EntityAttributeCreationEvent event) {
			event.put(TIPO, createAttributes().build());
		}
	}

	@EventBusSubscriber
	public static class Cardumes {
		@SubscribeEvent
		public static void aCadaTick(ServerTickEvent.Post event) {
			if (event.getServer().getTickCount() % 40 != 0)
				return;
			for (ServerPlayer j : event.getServer().getPlayerList().getPlayers()) {
				ServerLevel m = j.serverLevel();
				if (m.dimensionTypeRegistration().is(MAR) && m.getEntitiesOfClass(Peixe.class, j.getBoundingBox().inflate(56)).size() < MAXIMO)
					cardume(j, m);
			}
		}

		/** /talassofobia cardume: poe um cardume bem na frente de quem chamou e avisa no chat; devolve quantos peixes */
		static int agora(ServerPlayer j) {
			ServerLevel m = j.serverLevel();
			int n = 0;
			for (int longe : new int[]{10, 8, 12, 6, 4, 3})
				for (int desce = 0; desce <= 12 && n == 0; desce += 2) {          // quem esta fora da agua olha por cima dela
					var p = j.getEyePosition().add(j.getLookAngle().scale(longe)).subtract(0, desce, 0);
					if (m.getFluidState(BlockPos.containing(p)).is(FluidTags.WATER))
						n = soltar(j, m, p.x, p.y, p.z, 16);
				}
			j.sendSystemMessage(net.minecraft.network.chat.Component.translatable("comando.talassofobia.cardume" + (n == 0 ? ".nada" : ""), n));
			return n;
		}

		private static void cardume(ServerPlayer j, ServerLevel m) {
			RandomSource r = j.getRandom();
			double a = r.nextDouble() * Math.PI * 2, longe = 18 + r.nextInt(22), x = j.getX() + Math.cos(a) * longe, z = j.getZ() + Math.sin(a) * longe;
			double y = Math.min(j.getY() + r.nextInt(25) - 14, SaltoDoLeviata.SUPERFICIE - 3 - r.nextInt(12));
			y = Math.max(y, Eventos.fundoDoMar(m, x, z) + 3);
			soltar(j, m, x, y, z, 4 + r.nextInt(5));
		}

		private static int soltar(ServerPlayer j, ServerLevel m, double x, double y, double z, int quantos) {
			RandomSource r = j.getRandom();
			SpawnGroupData grupo = null;
			int cor = r.nextInt(3), postos = 0;
			for (int i = quantos; i > 0; i--) {
				BlockPos p = BlockPos.containing(x + r.nextGaussian() * 2, y + r.nextGaussian(), z + r.nextGaussian() * 2);
				if (!m.isLoaded(p) || !m.getFluidState(p).is(FluidTags.WATER) || !m.getBlockState(p).getCollisionShape(m, p).isEmpty())
					continue;
				Peixe b = new Peixe(TIPO, m);
				b.moveTo(p.getX() + 0.5, p.getY() + 0.3, p.getZ() + 0.5, r.nextFloat() * 360, 0);
				b.entityData.set(COR, cor);
				grupo = b.finalizeSpawn(m, m.getCurrentDifficultyAt(p), MobSpawnType.EVENT, grupo);
				if (m.addFreshEntity(b))
					postos++;
			}
			return postos;
		}
	}

	public int cor() {
		return entityData.get(COR);
	}

	/** cada um de um tamanho */
	public float tamanho() {
		return 0.62F + (getUUID().hashCode() & 255) / 255F * 0.45F;
	}

	@Override
	protected void defineSynchedData(SynchedEntityData.Builder b) {
		super.defineSynchedData(b);
		b.define(COR, 0);
	}

	@Override
	public void addAdditionalSaveData(CompoundTag t) {
		super.addAdditionalSaveData(t);
		t.putInt("cor", cor());
	}

	@Override
	public void readAdditionalSaveData(CompoundTag t) {
		super.readAdditionalSaveData(t);
		entityData.set(COR, Math.floorMod(t.getInt("cor"), 3));
	}

	/** o peixe pescado vem na direcao de quem acertou */
	@Override
	protected void dropCustomDeathLoot(ServerLevel m, DamageSource f, boolean recente) {
		super.dropCustomDeathLoot(m, f, recente);
		var item = spawnAtLocation(Items.COD);
		if (item != null && f.getEntity() instanceof Player j)
			item.setDeltaMovement(j.getEyePosition().subtract(position()).scale(0.09));
	}

	@Override
	protected InteractionResult mobInteract(Player j, InteractionHand mao) {
		return InteractionResult.PASS;                                         // nao vai para o balde
	}

	@Override
	public ItemStack getBucketItemStack() {
		return new ItemStack(Items.COD_BUCKET);
	}

	@Override
	protected SoundEvent getFlopSound() {
		return SoundEvents.COD_FLOP;
	}

	@Override
	protected SoundEvent getHurtSound(DamageSource f) {
		return SoundEvents.COD_HURT;
	}

	@Override
	protected SoundEvent getDeathSound() {
		return SoundEvents.COD_DEATH;
	}
}