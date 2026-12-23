package net.mcreator.talassofobiateste.mecanica;

import java.util.List;

import net.minecraft.ChatFormatting;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.EquipmentSlotGroup;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.MobCategory;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.projectile.AbstractArrow;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.item.component.ItemAttributeModifiers;
import net.minecraft.world.level.Level;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.BuildCreativeModeTabContentsEvent;
import net.neoforged.neoforge.event.entity.living.LivingIncomingDamageEvent;
import net.neoforged.neoforge.registries.RegisterEvent;

/** Arma de arpao (atira, recarrega sozinha) e lanca de mergulho. So servem para os peixes pequenos: os monstros nem sentem. */
public class Armas {
	public static Item ARPAO, LANCA;
	private static final int RECARGA = 30;                                      // 1,5 s

	private static ResourceLocation id(String n) {
		return ResourceLocation.fromNamespaceAndPath("talassofobia_mundo", n);
	}

	private static Component uso() {
		return Component.translatable("arma.talassofobia.uso").withStyle(ChatFormatting.GRAY);
	}

	@EventBusSubscriber(bus = EventBusSubscriber.Bus.MOD)
	public static class Registro {
		@SubscribeEvent
		public static void registrar(RegisterEvent event) {
			event.register(Registries.ITEM, id("arma_arpao"), () -> ARPAO = new Atirador());
			event.register(Registries.ITEM, id("lanca_mergulho"), () -> LANCA = new Lanca());
			event.register(Registries.ENTITY_TYPE, id("arpao"), () -> Arpao.TIPO);
		}

		@SubscribeEvent
		public static void aba(BuildCreativeModeTabContentsEvent event) {
			if (event.getTabKey() == CreativeModeTabs.COMBAT) {
				event.accept(ARPAO);
				event.accept(LANCA);
			}
		}
	}

	private static class Atirador extends Item {
		Atirador() {
			super(new Properties().stacksTo(1));
		}

		@Override
		public InteractionResultHolder<ItemStack> use(Level m, Player j, InteractionHand mao) {
			ItemStack p = j.getItemInHand(mao);
			if (!m.isClientSide()) {
				Arpao a = new Arpao(j, m);
				a.shootFromRotation(j, j.getXRot(), j.getYRot(), 0, 2.6F, 0.3F);
				m.addFreshEntity(a);
			}
			m.playSound(null, j.getX(), j.getY(), j.getZ(), SoundEvents.CROSSBOW_SHOOT, SoundSource.PLAYERS, 0.8F, 0.7F);
			j.getCooldowns().addCooldown(this, RECARGA);
			return InteractionResultHolder.consume(p);                             // sem balancar a mao
		}

		@Override
		public void appendHoverText(ItemStack p, TooltipContext c, List<Component> linhas, TooltipFlag f) {
			linhas.add(uso());
		}
	}

	private static class Lanca extends Item {
		Lanca() {
			super(new Properties().stacksTo(1).attributes(ItemAttributeModifiers.builder()
					.add(Attributes.ATTACK_DAMAGE, new AttributeModifier(BASE_ATTACK_DAMAGE_ID, 6, AttributeModifier.Operation.ADD_VALUE), EquipmentSlotGroup.MAINHAND)
					.add(Attributes.ATTACK_SPEED, new AttributeModifier(BASE_ATTACK_SPEED_ID, -2.6, AttributeModifier.Operation.ADD_VALUE), EquipmentSlotGroup.MAINHAND)
					.add(Attributes.ENTITY_INTERACTION_RANGE, new AttributeModifier(id("lanca_alcance"), 1.5, AttributeModifier.Operation.ADD_VALUE), EquipmentSlotGroup.MAINHAND).build()));
		}

		@Override
		public void appendHoverText(ItemStack p, TooltipContext c, List<Component> linhas, TooltipFlag f) {
			linhas.add(uso());
		}
	}

	/** o arpao disparado: anda reto na agua e some logo depois */
	public static class Arpao extends AbstractArrow {
		public static final EntityType<Arpao> TIPO = EntityType.Builder.<Arpao>of(Arpao::new, MobCategory.MISC).sized(0.4F, 0.4F).clientTrackingRange(5).updateInterval(10).noSave().build("arpao");

		public Arpao(EntityType<Arpao> tipo, Level m) {
			super(tipo, m);
		}

		Arpao(LivingEntity j, Level m) {
			super(TIPO, j, m, new ItemStack(Items.ARROW), null);
			pickup = Pickup.DISALLOWED;
			setBaseDamage(3);
		}

		@Override
		protected ItemStack getDefaultPickupItem() {
			return new ItemStack(Items.ARROW);
		}

		@Override
		protected float getWaterInertia() {
			return 0.98F;
		}

		@Override
		protected SoundEvent getDefaultHitGroundSoundEvent() {
			return SoundEvents.TRIDENT_HIT_GROUND;
		}

		@Override
		public void tick() {
			super.tick();
			if (!level().isClientSide() && (tickCount > 100 || inGroundTime > 40))
				discard();
		}
	}

	@EventBusSubscriber
	public static class SemEfeito {
		@SubscribeEvent
		public static void machucar(LivingIncomingDamageEvent event) {
			if (Capitao.nome(event.getEntity()).isEmpty() || !(event.getSource().getEntity() instanceof Player j))
				return;
			if (event.getSource().getDirectEntity() instanceof Arpao || event.getSource().getDirectEntity() == j && j.getMainHandItem().is(LANCA)) {
				event.setCanceled(true);
				j.displayClientMessage(Component.translatable("arma.talassofobia.grande"), true);
			}
		}
	}
}