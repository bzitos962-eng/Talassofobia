package net.mcreator.talassofobiateste.mecanica;

import net.minecraft.core.registries.Registries;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec3;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.registries.RegisterEvent;

/** O mergulhador 017, ja morto, sentado na cripta. So serve para ser achado: clicar nele entrega a placa. */
public class Mergulhador extends Entity {
	public static final ResourceLocation ID = ResourceLocation.fromNamespaceAndPath("talassofobia_mundo", "mergulhador");
	public static final EntityType<Mergulhador> TIPO = EntityType.Builder.<Mergulhador>of(Mergulhador::new, MobCategory.MISC).sized(1.5F, 1.8F).clientTrackingRange(6).updateInterval(40).fireImmune().build("mergulhador");

	public Mergulhador(EntityType<Mergulhador> tipo, Level mundo) {
		super(tipo, mundo);
		noPhysics = true;
	}

	@EventBusSubscriber(bus = EventBusSubscriber.Bus.MOD)
	public static class Registro {
		@SubscribeEvent
		public static void registrar(RegisterEvent event) {
			event.register(Registries.ENTITY_TYPE, ID, () -> TIPO);
		}
	}

	@Override
	public InteractionResult interactAt(Player j, Vec3 ponto, InteractionHand mao) {
		if (mao != InteractionHand.MAIN_HAND)
			return InteractionResult.PASS;
		if (j instanceof ServerPlayer s)
			Cidade.pegar(s);
		return InteractionResult.SUCCESS;
	}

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
	public boolean isPushable() {
		return false;
	}

	@Override
	public boolean isPushedByFluid() {
		return false;
	}

	@Override
	protected void defineSynchedData(SynchedEntityData.Builder b) {
	}

	@Override
	protected void readAdditionalSaveData(CompoundTag t) {
	}

	@Override
	protected void addAdditionalSaveData(CompoundTag t) {
	}
}