package net.mcreator.talassofobiateste.mecanica;

import java.util.List;

import net.minecraft.ChatFormatting;
import net.minecraft.core.Holder;
import net.minecraft.core.component.DataComponents;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.item.Equipable;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.item.component.CustomData;
import net.minecraft.world.level.Level;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.BuildCreativeModeTabContentsEvent;
import net.neoforged.neoforge.event.tick.PlayerTickEvent;
import net.neoforged.neoforge.registries.RegisterEvent;

/** Mascara (enxerga mais longe na agua) e tanques de oxigenio (10 minutos de ar; enchem sozinhos na base, fora da agua). */
@EventBusSubscriber(bus = EventBusSubscriber.Bus.MOD)
public class Mergulho {
	public static Item MASCARA, TANQUES;
	/** em segundos */
	public static final int CHEIO = 600;

	private static class Vestir extends Item implements Equipable {
		private final EquipmentSlot lugar;
		private final String dica;

		Vestir(EquipmentSlot lugar, String dica) {
			super(new Properties().stacksTo(1));
			this.lugar = lugar;
			this.dica = dica;
		}

		@Override
		public EquipmentSlot getEquipmentSlot() {
			return lugar;
		}

		@Override
		public Holder<SoundEvent> getEquipSound() {
			return SoundEvents.ARMOR_EQUIP_IRON;
		}

		@Override
		public InteractionResultHolder<ItemStack> use(Level m, Player j, InteractionHand mao) {
			return swapWithEquipmentSlot(this, m, j, mao);
		}

		@Override
		public void appendHoverText(ItemStack p, TooltipContext c, List<Component> linhas, TooltipFlag f) {
			linhas.add(Component.translatable("mergulho.talassofobia." + dica).withStyle(ChatFormatting.GRAY));
			if (lugar == EquipmentSlot.CHEST)
				linhas.add(Component.translatable("mergulho.talassofobia.ar", hora(ar(p))).withStyle(ChatFormatting.AQUA));
		}

		@Override
		public boolean isBarVisible(ItemStack p) {
			return lugar == EquipmentSlot.CHEST && ar(p) < CHEIO;
		}

		@Override
		public int getBarWidth(ItemStack p) {
			return Math.round(13F * ar(p) / CHEIO);
		}

		@Override
		public int getBarColor(ItemStack p) {
			return ar(p) > 60 ? 0x4FC3E8 : 0xE84F3A;
		}
	}

	@SubscribeEvent
	public static void registrar(RegisterEvent event) {
		event.register(Registries.ITEM, ResourceLocation.fromNamespaceAndPath("talassofobia_mundo", "mascara_mergulho"), () -> MASCARA = new Vestir(EquipmentSlot.HEAD, "mascara"));
		event.register(Registries.ITEM, ResourceLocation.fromNamespaceAndPath("talassofobia_mundo", "tanques_oxigenio"), () -> TANQUES = new Vestir(EquipmentSlot.CHEST, "tanques"));
	}

	@SubscribeEvent
	public static void aba(BuildCreativeModeTabContentsEvent event) {
		if (event.getTabKey() == CreativeModeTabs.TOOLS_AND_UTILITIES) {
			event.accept(MASCARA);
			event.accept(TANQUES);
		}
	}

	/** segundos de ar que restam */
	public static int ar(ItemStack p) {
		CompoundTag t = Fotografia.dados(p);
		return t.contains("ar") ? t.getInt("ar") : CHEIO;
	}

	public static String hora(int s) {
		return String.format("%d:%02d", s / 60, s % 60);
	}

	private static void por(ItemStack p, int ar) {
		CompoundTag t = Fotografia.dados(p).copy();
		t.putInt("ar", ar);
		p.set(DataComponents.CUSTOM_DATA, CustomData.of(t));
	}

	@EventBusSubscriber
	public static class Respirar {
		@SubscribeEvent
		public static void aCadaTick(PlayerTickEvent.Post event) {
			if (!(event.getEntity() instanceof ServerPlayer j) || !j.isAlive())
				return;
			ItemStack p = j.getItemBySlot(EquipmentSlot.CHEST);
			if (!p.is(TANQUES))
				return;
			int ar = ar(p);
			boolean agua = j.isUnderWater();
			if (agua && ar > 0)
				j.setAirSupply(j.getMaxAirSupply());
			if (j.tickCount % 20 != 0)
				return;
			if (!agua) {
				if (ar < CHEIO && Cidade.naBase(j)) {                                // enche em meio minuto
					por(p, Math.min(CHEIO, ar + 20));
					if (ar + 20 >= CHEIO) {
						j.displayClientMessage(Component.translatable("mergulho.talassofobia.cheio"), true);
						j.playNotifySound(SoundEvents.BREWING_STAND_BREW, SoundSource.PLAYERS, 0.6F, 1.4F);
					}
				}
				return;
			}
			if (ar <= 0 || j.isCreative() || j.isSpectator())
				return;
			por(p, --ar);
			if (ar % 4 == 0)
				j.playNotifySound(SoundEvents.BUBBLE_COLUMN_UPWARDS_AMBIENT, SoundSource.PLAYERS, 0.25F, 0.7F);
			if (ar == 120 || ar == 60 || ar == 30 || ar == 0) {
				j.displayClientMessage(Component.translatable(ar == 0 ? "mergulho.talassofobia.acabou" : "mergulho.talassofobia.pouco", hora(ar)).withStyle(ChatFormatting.RED), true);
				j.playNotifySound(SoundEvents.NOTE_BLOCK_BIT.value(), SoundSource.PLAYERS, 0.7F, 0.6F);
			}
		}
	}
}