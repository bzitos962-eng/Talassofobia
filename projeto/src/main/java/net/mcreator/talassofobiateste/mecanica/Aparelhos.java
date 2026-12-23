package net.mcreator.talassofobiateste.mecanica;

import java.util.List;

import net.minecraft.ChatFormatting;
import net.minecraft.core.component.DataComponents;
import net.minecraft.core.registries.Registries;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.chat.Component;
import net.minecraft.network.protocol.game.ClientboundStopSoundPacket;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.util.Mth;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.item.component.CustomData;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec3;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.BuildCreativeModeTabContentsEvent;
import net.neoforged.neoforge.registries.RegisterEvent;

/**
 * Radar: segurar o botao direito 3 s, apontado para o bicho; a tela mostra a silhueta e sai uma leitura em papel.
 * Hidrofone: segurar 5 s perto do Leviata; grava o canto dele em uma fita, que pode ser ouvida depois.
 */
@EventBusSubscriber(bus = EventBusSubscriber.Bus.MOD)
public class Aparelhos {
	public static Item RADAR, LEITURA, HIDROFONE, FITA, PLACA;
	/** ordem das telas do radar (models/item/radar_mergulho.json) */
	static final List<String> TELAS = List.of("", "leviata", "lula_gigante", "tubarao", "lula", "enguia", "agua_viva", "pescador", "caranguejo");
	private static final double ALCANCE = 900;

	/** do olho do jogador ate a parte do bicho que ele esta mirando */
	static Vec3 ate(ServerPlayer j, Entity b) {
		return Gigante.tem(b) ? Gigante.mirado(b, j.getEyePosition(), j.getLookAngle()) : b.getBoundingBox().getCenter().subtract(j.getEyePosition());
	}

	@SubscribeEvent
	public static void registrar(RegisterEvent event) {
		event.register(Registries.ITEM, Fotografia.id("radar_mergulho"), () -> RADAR = new Radar());
		event.register(Registries.ITEM, Fotografia.id("leitura_radar"), () -> LEITURA = new Leitura());
		event.register(Registries.ITEM, Fotografia.id("hidrofone"), () -> HIDROFONE = new Hidrofone());
		event.register(Registries.ITEM, Fotografia.id("prova_som_leviata"), () -> FITA = new Fita());
		event.register(Registries.ITEM, Fotografia.id("prova_placa_017"), () -> PLACA = new Item(new Item.Properties().stacksTo(1)));
	}

	@SubscribeEvent
	public static void aba(BuildCreativeModeTabContentsEvent event) {
		if (event.getTabKey() == CreativeModeTabs.TOOLS_AND_UTILITIES)
			for (Item i : new Item[]{RADAR, HIDROFONE, FITA, PLACA})
				event.accept(i);
	}

	/** o canto que so o Leviata faz */
	public static SoundEvent canto() {
		return SoundEvent.createVariableRangeEvent(ResourceLocation.fromNamespaceAndPath("talassofobia_mundo", "leviatan_canto"));
	}

	private static Component t(String chave, Object... partes) {
		return Component.translatable("aparelho.talassofobia." + chave, partes);
	}

	/** bicho mais perto; olhando = so para onde o jogador aponta (ou colado nele) */
	private static Entity procurar(ServerPlayer j, String so, boolean olhando) {
		Entity melhor = null;
		double perto = ALCANCE;
		for (Entity b : ((ServerLevel) j.level()).getAllEntities()) {
			if (!(b instanceof Mob) || !b.isAlive())
				continue;
			String n = Capitao.nome(b);
			if (so.isEmpty() ? !TELAS.contains(n) || n.isEmpty() : !n.equals(so))
				continue;
			Vec3 reta = ate(j, b);
			double longe = reta.length();
			if (longe < perto && (longe < 140 || Gigante.tem(b) && longe < 550) && (!olhando || longe < 20 || reta.normalize().dot(j.getLookAngle()) > 0.6)) {
				perto = longe;
				melhor = b;
			}
		}
		return melhor;
	}

	/** para onde virar, contando de onde o jogador esta olhando */
	private static Component direcao(ServerPlayer j, Vec3 reta) {
		double altura = Math.toDegrees(Math.asin(reta.normalize().y));
		if (Math.abs(altura) > 65)
			return t(altura < 0 ? "embaixo" : "em_cima");
		float giro = Mth.wrapDegrees((float) Math.toDegrees(Math.atan2(-reta.x, reta.z)) - j.getYRot());
		Component lado = t(Math.abs(giro) < 30 ? "frente" : Math.abs(giro) > 135 ? "atras" : giro > 0 ? "direita" : "esquerda");
		double sobe = altura + j.getXRot();                                     // xRot positivo = olhando para baixo
		return Math.abs(sobe) < 15 ? lado : t(sobe < 0 ? "mais_abaixo" : "mais_acima", lado);
	}

	/** aparelho que se segura ligado por um tempo */
	private abstract static class Ligado extends Item {
		private final int tempo;
		private final String dica;

		Ligado(int tempo, String dica) {
			super(new Properties().stacksTo(1));
			this.tempo = tempo;
			this.dica = dica;
		}

		abstract void pronto(ServerPlayer j, ItemStack p);

		void comecou(ServerPlayer j) {
		}

		@Override
		public InteractionResultHolder<ItemStack> use(Level mundo, Player j, InteractionHand mao) {
			j.startUsingItem(mao);
			if (j instanceof ServerPlayer s)
				comecou(s);
			return InteractionResultHolder.consume(j.getItemInHand(mao));
		}

		@Override
		public int getUseDuration(ItemStack p, LivingEntity j) {
			return tempo;
		}

		@Override
		public ItemStack finishUsingItem(ItemStack p, Level mundo, LivingEntity j) {
			if (j instanceof ServerPlayer s) {
				s.getCooldowns().addCooldown(this, 40);
				pronto(s, p);
			}
			return p;
		}

		@Override
		public void appendHoverText(ItemStack p, TooltipContext c, List<Component> linhas, TooltipFlag f) {
			linhas.add(t(dica).copy().withStyle(ChatFormatting.GRAY));
		}

		@Override
		public boolean shouldCauseReequipAnimation(ItemStack antes, ItemStack depois, boolean trocou) {
			return trocou;
		}
	}

	private static class Radar extends Ligado {
		Radar() {
			super(60, "radar_uso");
		}

		@Override
		public void onUseTick(Level mundo, LivingEntity j, ItemStack p, int falta) {
			if (falta % 10 == 0)
				j.playSound(SoundEvents.NOTE_BLOCK_BIT.value(), 0.25F, 2 - falta / 80F);
		}

		@Override
		void pronto(ServerPlayer j, ItemStack p) {
			Entity b = procurar(j, "", true);
			if (b == null) {
				tela(p, "", 0);
				Entity fora = procurar(j, "", false);
				if (fora == null)
					j.displayClientMessage(t("radar_nada"), true);
				else {                                                           // tem bicho, mas fora da mira: diz para onde virar
					Vec3 reta = ate(j, fora);
					j.playNotifySound(SoundEvents.NOTE_BLOCK_BIT.value(), SoundSource.PLAYERS, 0.6F, 1.4F);
					j.sendSystemMessage(t("radar_sinal", direcao(j, reta), Math.round(reta.length())).copy().withStyle(ChatFormatting.YELLOW));
				}
				return;
			}
			String n = Capitao.nome(b);
			tela(p, n, j.level().getGameTime() + 240);
			j.playNotifySound(SoundEvents.NOTE_BLOCK_BIT.value(), SoundSource.PLAYERS, 0.6F, 0.7F);
			CompoundTag d = new CompoundTag();
			d.putString("bicho", n);
			d.putInt("dia", (int) (j.level().getDayTime() / 24000) + 1);
			if (!j.getInventory().contains(x -> x.is(LEITURA) && Fotografia.dados(x).getString("bicho").equals(n))) {
				ItemStack papel = new ItemStack(LEITURA);
				papel.set(DataComponents.CUSTOM_DATA, CustomData.of(d));
				j.getInventory().placeItemBackInInventory(papel);
			}
			j.sendSystemMessage(t("radar_achou", Fotografia.t("nome." + n).withStyle(ChatFormatting.AQUA), Math.round(ate(j, b).length())));
			Provas.conseguir(j, n, "radar");
		}

		private static void tela(ItemStack p, String n, long ate) {
			CompoundTag d = new CompoundTag();
			if (!n.isEmpty()) {
				d.putInt("tela", TELAS.indexOf(n));
				d.putLong("ate", ate);
			}
			p.set(DataComponents.CUSTOM_DATA, CustomData.of(d));
		}

		@Override
		public void inventoryTick(ItemStack p, Level mundo, Entity j, int lugar, boolean naMao) {
			if (!mundo.isClientSide() && mundo.getGameTime() % 20 == 0 && Fotografia.dados(p).contains("tela") && Fotografia.dados(p).getLong("ate") < mundo.getGameTime())
				tela(p, "", 0);
		}
	}

	private static class Leitura extends Fotografia.ItemFoto {
		@Override
		public Component getName(ItemStack p) {
			return Fotografia.t("radar_de", Fotografia.nome(p));
		}
	}

	private static class Hidrofone extends Ligado {
		Hidrofone() {
			super(100, "hidrofone_uso");
		}

		@Override
		void comecou(ServerPlayer j) {
			if (procurar(j, "leviata", false) != null)                          // ele ouve no fone o que esta gravando
				j.playNotifySound(canto(), SoundSource.VOICE, 0.8F, 1);
			else
				j.playNotifySound(SaltoDoLeviata.som("abismo_fundo"), SoundSource.VOICE, 0.5F, 1);
		}

		private static void calar(ServerPlayer j) {
			j.connection.send(new ClientboundStopSoundPacket(null, SoundSource.VOICE));
		}

		@Override
		public void releaseUsing(ItemStack p, Level mundo, LivingEntity j, int falta) {
			if (j instanceof ServerPlayer s) {
				calar(s);
				s.displayClientMessage(t("hidrofone_parou"), true);
			}
		}

		@Override
		void pronto(ServerPlayer j, ItemStack p) {
			calar(j);
			if (procurar(j, "leviata", false) == null) {
				j.displayClientMessage(t("hidrofone_nada"), true);
				return;
			}
			j.playNotifySound(SoundEvents.UI_BUTTON_CLICK.value(), SoundSource.PLAYERS, 0.7F, 0.7F);
			if (!j.getInventory().contains(x -> x.is(FITA)))
				j.getInventory().placeItemBackInInventory(new ItemStack(FITA));
			j.sendSystemMessage(t("hidrofone_gravou", Fotografia.t("nome.leviata").withStyle(ChatFormatting.AQUA)));
			Provas.conseguir(j, "leviata", "som");
		}
	}

	private static class Fita extends Item {
		Fita() {
			super(new Properties().stacksTo(1));
		}

		@Override
		public InteractionResultHolder<ItemStack> use(Level mundo, Player j, InteractionHand mao) {
			if (j instanceof ServerPlayer s) {
				s.playNotifySound(canto(), SoundSource.VOICE, 1, 1);
				s.getCooldowns().addCooldown(this, 310);
			}
			return InteractionResultHolder.success(j.getItemInHand(mao));
		}

		@Override
		public void appendHoverText(ItemStack p, TooltipContext c, List<Component> linhas, TooltipFlag f) {
			linhas.add(t("fita_uso").copy().withStyle(ChatFormatting.GRAY));
		}
	}
}