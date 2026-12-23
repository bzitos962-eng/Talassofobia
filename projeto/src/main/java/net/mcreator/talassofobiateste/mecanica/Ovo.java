package net.mcreator.talassofobiateste.mecanica;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;

import net.mcreator.talassofobiateste.entity.LeviatanEntity;

import net.minecraft.ChatFormatting;
import net.minecraft.core.registries.Registries;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.Tag;
import net.minecraft.network.chat.Component;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec3;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.BuildCreativeModeTabContentsEvent;
import net.neoforged.neoforge.event.entity.player.PlayerEvent;
import net.neoforged.neoforge.event.tick.ServerTickEvent;
import net.neoforged.neoforge.registries.RegisterEvent;

/**
 * O ovo de ouro (e do Leviata), na cripta, no canto atras da escada: quem desce ve primeiro o Carlos e o papel. E a unica coisa que atrai o ataque: quem chega com ele na superficie e atacado uns 20 segundos depois.
 * O Leviata salta de longe e cai em cima da pessoa: e o final 2 (Final.java). Ela volta para o barco com tudo o que tinha, menos o ovo, que volta para o ninho.
 */
public class Ovo extends Entity {
	public static final ResourceLocation ID = ResourceLocation.fromNamespaceAndPath("talassofobia_mundo", "ovo");
	public static final EntityType<Ovo> TIPO = EntityType.Builder.<Ovo>of(Ovo::new, MobCategory.MISC).sized(1.1F, 1.5F).clientTrackingRange(6).updateInterval(40).fireImmune().build("ovo");
	/** em ticks, na superficie; o aviso do salto leva mais uns 5 s */
	private static final int ESPERA = 290;
	private static final double SUPERFICIE = 312;
	private static final String AVISO = "talasso_avisado_ovo", TEMPO = "talasso_ovo_tempo", MOCHILA = "talasso_mochila";
	/** quem esta sendo atacado e por qual Leviata */
	private static final Map<UUID, LeviatanEntity> ATAQUES = new HashMap<>();
	public static Item ITEM;

	public Ovo(EntityType<Ovo> tipo, Level mundo) {
		super(tipo, mundo);
		noPhysics = true;
	}

	@EventBusSubscriber(bus = EventBusSubscriber.Bus.MOD)
	public static class Registro {
		@SubscribeEvent
		public static void registrar(RegisterEvent event) {
			event.register(Registries.ENTITY_TYPE, ID, () -> TIPO);
			event.register(Registries.ITEM, ResourceLocation.fromNamespaceAndPath("talassofobia_mundo", "ovo_leviata"), () -> ITEM = new Item(new Item.Properties().stacksTo(1)) {
				@Override
				public void appendHoverText(ItemStack p, TooltipContext c, List<Component> linhas, TooltipFlag f) {
					linhas.add(Component.translatable("ovo.talassofobia.dica").withStyle(ChatFormatting.GRAY));
				}
			});
		}

		@SubscribeEvent
		public static void aba(BuildCreativeModeTabContentsEvent event) {
			if (event.getTabKey() == CreativeModeTabs.TOOLS_AND_UTILITIES)
				event.accept(ITEM);
		}
	}

	/** canto da cripta ao lado da escada: quem desce passa de costas para ele e so o ve quando volta do corpo do Carlos */
	private static Vec3 ninho(CompoundTag dele) {
		return new Vec3(dele.getDouble("x") + 4.5, dele.getDouble("y"), dele.getDouble("z") + 13.8);
	}

	/** o personagem so comenta quando ve mesmo o ovo, e nao ao passar de costas pela escada */
	private static boolean ve(ServerPlayer j, Vec3 ovo) {
		Vec3 olho = j.getEyePosition(), ate = ovo.subtract(olho);
		return ate.length() < 7 && ate.normalize().dot(j.getLookAngle()) > 0.7 && j.level().clip(new net.minecraft.world.level.ClipContext(olho, ovo, net.minecraft.world.level.ClipContext.Block.COLLIDER,
				net.minecraft.world.level.ClipContext.Fluid.NONE, j)).getType() == net.minecraft.world.phys.HitResult.Type.MISS;
	}

	/** so poe se o ninho estiver vazio */
	static void noNinho(MinecraftServer s) {
		var d = Eventos.dados(s);
		CompoundTag dele = d.estado.getCompound("_mergulhador");
		if (dele.isEmpty() || d.estado.getBoolean("_ovo"))
			return;
		ServerLevel m = s.overworld();
		Ovo o = new Ovo(TIPO, m);
		o.moveTo(ninho(dele));
		m.getChunk(o.blockPosition());
		m.addFreshEntity(o);
		d.estado.putBoolean("_ovo", true);
		d.setDirty();
	}

	@Override
	public InteractionResult interactAt(Player j, Vec3 ponto, InteractionHand mao) {
		if (mao != InteractionHand.MAIN_HAND || isRemoved())
			return InteractionResult.PASS;
		if (j instanceof ServerPlayer s) {
			s.getInventory().placeItemBackInInventory(new ItemStack(ITEM));
			s.sendSystemMessage(Component.translatable("ovo.talassofobia.pegou"));
			level().playSound(null, blockPosition(), SoundEvents.SLIME_BLOCK_BREAK, SoundSource.PLAYERS, 1, 0.5F);
			s.playNotifySound(SaltoDoLeviata.som("leviatan_chamado"), SoundSource.VOICE, 0.7F, 0.8F);      // ele sentiu
			var d = Eventos.dados(s.server);
			d.estado.putBoolean("_ovo", false);
			d.setDirty();
			discard();
		}
		return InteractionResult.SUCCESS;
	}

	/** separado da entidade: o jogo carrega esta classe cedo demais para criar o tipo do ovo */
	@EventBusSubscriber
	public static class Ataque {
	@SubscribeEvent
	public static void aCadaTick(ServerTickEvent.Post event) {
		MinecraftServer s = event.getServer();
		ATAQUES.values().removeIf(Entity::isRemoved);
		for (ServerPlayer j : s.getPlayerList().getPlayers()) {
			LeviatanEntity l = ATAQUES.get(j.getUUID());
			if (l != null) {
				if (l.tickCount == 90 || l.tickCount == 135)                        // ja saiu da agua e vem na direcao dele; duas vezes para dar tempo de ler
					j.displayClientMessage(Component.translatable("fala.talassofobia.ovo_erro"), true);
				if (l.tickCount == Engolir.CORTA && Engolir.naBase(j) && Engolir.miraNaBase(l))
					levar(j, l, true);
				else if (l.tickCount == (int) (EfeitosDoSalto.TOCA / EfeitosDoSalto.RITMO))
					levar(j, l, false);
				continue;
			}
			if (s.getTickCount() % 10 != 0 || j.level() != s.overworld() || !j.isAlive() || j.isSpectator() || Final.indo(j))
				continue;
			CompoundTag g = Cidade.guardado(j), dele = Eventos.dados(s).estado.getCompound("_mergulhador");
			if (!dele.isEmpty() && !g.getBoolean(AVISO) && Eventos.dados(s).estado.getBoolean("_ovo") && ve(j, ninho(dele).add(0, 0.8, 0))) {
				g.putBoolean(AVISO, true);
				Cidade.frase(j, "fala.talassofobia.melhor_nao");
				j.playNotifySound(SaltoDoLeviata.som("espreita"), SoundSource.VOICE, 1, 0.8F);
			}
			boolean emCima = j.getY() > SUPERFICIE, tem = j.getInventory().contains(p -> p.is(ITEM));
			int t = g.getInt(TEMPO);
			if (!emCima || !tem && t == 0) {                                      // devolver antes de subir salva; depois que comecou a contar, largar o ovo nao adianta
				if (!tem)
					g.putInt(TEMPO, 0);
				continue;
			}
			if (t >= ESPERA)                                                     // o aviso ja esta correndo
				continue;
			g.putInt(TEMPO, t + 10);
			if (t + 10 >= ESPERA)
				SaltoDoLeviata.atacar(j);
		}
	}

	static void comecou(ServerPlayer j, LeviatanEntity l) {
		ATAQUES.put(j.getUUID(), l);
	}

	/** so para o teste */
	public static LeviatanEntity atacante(ServerPlayer j) {
		return ATAQUES.get(j.getUUID());
	}

	/** o focinho encostou na agua (ou, na base, esta quase em cima dela) */
	private static void levar(ServerPlayer j, LeviatanEntity l, boolean base) {
		CompoundTag g = Cidade.guardado(j);
		g.putInt(TEMPO, 0);
		for (int i = 0; i < j.getInventory().getContainerSize(); i++)
			if (j.getInventory().getItem(i).is(ITEM))
				j.getInventory().setItem(i, ItemStack.EMPTY);
		noNinho(j.server);
		Vec3 cai = Gigante.corpo(l, 0).add(Vec3.directionFromRotation(0, l.getYRot()).scale(EfeitosDoSalto.MEIO));
		if (j.position().subtract(cai).multiply(1, 0, 1).length() > 140 || j.getY() < 250 || !j.isAlive())      // fugiu para longe ou para o fundo
			return;
		ATAQUES.remove(j.getUUID());
		Final.levado(j, l, base);
	}

	@SubscribeEvent
	public static void renasceu(PlayerEvent.PlayerRespawnEvent event) {
		if (!(event.getEntity() instanceof ServerPlayer j) || event.isEndConquered())
			return;
		LeviatanEntity l = ATAQUES.remove(j.getUUID());
		if (l != null)                                                           // senao ele ainda estaria caindo em cima do barco
			l.discard();
		CompoundTag g = Cidade.guardado(j);
		if (g.contains(MOCHILA)) {
			j.getInventory().load(g.getList(MOCHILA, Tag.TAG_COMPOUND));
			g.remove(MOCHILA);
			j.inventoryMenu.broadcastChanges();
		}
	}

	/** saiu do jogo no meio: ao voltar, a contagem recomeca */
	@SubscribeEvent
	public static void entrou(PlayerEvent.PlayerLoggedInEvent event) {
		if (event.getEntity() instanceof ServerPlayer j)
			Cidade.guardado(j).putInt(TEMPO, 0);
	}

	}

	// ------------------------------------------------------------ resto da entidade
	@Override
	public void tick() {
		super.tick();
		setDeltaMovement(Vec3.ZERO);
		if (tickCount == 40 && level() instanceof ServerLevel m)
			mudar(m);
	}

	/** mundo antigo: o ovo ficava no meio da cripta, na frente do papel */
	private void mudar(ServerLevel m) {
		var d = Eventos.dados(m.getServer());
		CompoundTag dele = d.estado.getCompound("_mergulhador");
		if (dele.isEmpty() || distanceToSqr(dele.getDouble("x"), dele.getDouble("y"), dele.getDouble("z") + 6.8) > 1)
			return;
		d.estado.putBoolean("_ovo", false);
		d.setDirty();
		discard();
		noNinho(m.getServer());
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
	}

	@Override
	protected void readAdditionalSaveData(CompoundTag t) {
	}

	@Override
	protected void addAdditionalSaveData(CompoundTag t) {
	}
}