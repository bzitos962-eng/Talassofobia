package net.mcreator.talassofobiateste.mecanica;

import java.util.List;

import net.minecraft.ChatFormatting;
import net.minecraft.core.registries.Registries;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MutableComponent;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.registries.RegisterEvent;

/**
 * Barco parado na vaga da base, com a proa para o norte. Na parte de tras ha um armario com um nicho para cada prova: o vazio mostra a sombra do que falta.
 * So o armario pode ser clicado. O chao do barco sao blocos invisiveis que vem na estrutura da base. Fica salvo no mundo.
 */
public class Barco extends Entity {
	public static final ResourceLocation ID = ResourceLocation.fromNamespaceAndPath("talassofobia_teste", "barco");
	public static final EntityType<Barco> TIPO = EntityType.Builder.<Barco>of(Barco::new, MobCategory.MISC).sized(3, 3).clientTrackingRange(10).updateInterval(20).fireImmune().build("barco");
	private static final EntityDataAccessor<CompoundTag> GUARDADAS = SynchedEntityData.defineId(Barco.class, EntityDataSerializers.COMPOUND_TAG);
	/** copia usada na cena final, que anda e nao se salva; e o de verdade, escondido enquanto isso */
	private static final EntityDataAccessor<Boolean> VIAGEM = SynchedEntityData.defineId(Barco.class, EntityDataSerializers.BOOLEAN), ESCONDIDO = SynchedEntityData.defineId(Barco.class, EntityDataSerializers.BOOLEAN);
	/** o capitao esta falando pelo radinho em cima do armario */
	private static final EntityDataAccessor<Boolean> FALANDO = SynchedEntityData.defineId(Barco.class, EntityDataSerializers.BOOLEAN);
	/** meio do pe do radinho, em pontos, a partir da posicao do barco */
	public static final float RADINHO_X = 16, RADINHO_Y = 50, RADINHO_Z = 26;
	private int falaAte;
	private Vec3 saida;
	private int andou;
	/** medidas do armario no modelo (gerar_barco_v2.py), em pontos: 16 = 1 bloco */
	public static final float Z0 = 22, LARGURA = 12, FRENTE = 13, FUNDO = 23;

	public Barco(EntityType<Barco> tipo, Level mundo) {
		super(tipo, mundo);
		noPhysics = true;
		noCulling = true;
	}

	@EventBusSubscriber(bus = EventBusSubscriber.Bus.MOD)
	public static class Registro {
		@SubscribeEvent
		public static void registrar(RegisterEvent event) {
			event.register(Registries.ENTITY_TYPE, ID, () -> TIPO);
		}
	}

	/** chaves: leviata_foto (com o numero da foto), leviata_radar, leviata_som, mergulhador_placa... */
	CompoundTag guardadas() {
		return entityData.get(GUARDADAS);
	}

	public boolean tem(String bicho, String parte) {
		return guardadas().contains(bicho + "_" + parte);
	}

	public List<String> faltam(String bicho) {
		return Provas.partes(bicho).stream().filter(p -> !tem(bicho, p)).toList();
	}

	/** ??? ate a primeira prova dele ser guardada; so o mergulhador ja se sabe quem e */
	public MutableComponent nome(String bicho) {
		boolean sabe = bicho.equals("mergulhador") || faltam(bicho).size() < Provas.partes(bicho).size();
		return sabe ? Provas.nome(bicho) : t("misterio").withStyle(ChatFormatting.GOLD);
	}

	public int quantas() {
		return Provas.TOTAL - Provas.LISTA.stream().mapToInt(b -> faltam(b).size()).sum();
	}
	/** nicho neste ponto (contado a partir da posicao do barco): 0 a 3 em cima, 4 a 7 embaixo */
	public static int nicho(Vec3 p) {
		int c = (int) Math.floor((p.z * 16 - Z0) / LARGURA);
		return p.y * 16 > 44 ? -1 : Math.max(0, Math.min(3, c)) + (p.y * 16 >= 27.5 ? 0 : 4);
	}

	boolean viajando() {
		return entityData.get(VIAGEM);
	}

	boolean falando() {
		return entityData.get(FALANDO);
	}

	/** acende o radinho por este tempo e toca a voz do capitao, ou so um estalo de radio (som = null) */
	void falar(int ticks, SoundEvent som) {
		falaAte = tickCount + ticks;
		entityData.set(FALANDO, true);
		level().playSound(null, getX() + RADINHO_X / 16, getY() + RADINHO_Y / 16, getZ() + RADINHO_Z / 16, som == null ? SoundEvents.UI_BUTTON_CLICK.value() : som, SoundSource.VOICE, som == null ? 0.6F : 1.5F, som == null ? 0.6F : 1);
	}

	boolean escondido() {
		return entityData.get(ESCONDIDO);
	}

	void esconder(boolean sim) {
		entityData.set(ESCONDIDO, sim);
	}

	Barco copiaQueAnda() {
		Barco b = new Barco(TIPO, level());
		b.moveTo(getX(), getY(), getZ(), 0, 0);
		b.entityData.set(GUARDADAS, guardadas().copy());
		b.entityData.set(VIAGEM, true);
		return b;
	}

	@Override
	public boolean shouldBeSaved() {
		return !viajando() && super.shouldBeSaved();
	}

	@Override
	public boolean saveAsPassenger(CompoundTag t) {
		return !viajando() && super.saveAsPassenger(t);
	}

	/** em pe no conves, no mesmo lugar onde o jogador nasce */
	@Override
	protected void positionRider(Entity e, Entity.MoveFunction mover) {
		mover.accept(e, getX() - 1, getY() + 0.674, getZ() + 2.9);
	}

	@Override
	public void lerpTo(double x, double y, double z, float a, float b, int n) {
		if (!viajando())                                                         // na viagem cada lado faz a mesma conta, para nao dar tranco
			super.lerpTo(x, y, z, a, b, n);
	}

	private static MutableComponent t(String chave, Object... partes) {
		return Component.translatable("barco.talassofobia." + chave, partes);
	}

	/** legenda pequena para quem olha um nicho */
	public Component legenda(Player j, int i) {
		String b = Provas.LISTA.get(i);
		List<String> faltam = faltam(b);
		if (quantas() == Provas.TOTAL)
			return t("ir").withStyle(ChatFormatting.GREEN);
		if (faltam.isEmpty())
			return t("guardada", nome(b)).withStyle(ChatFormatting.GREEN);
		if (j.getInventory().contains(p -> {
			String c = qual(p);
			return c.startsWith(b + "_") && !guardadas().contains(c) && Provas.partes(b).contains(c.substring(b.length() + 1));
		}))
			return t("clique", nome(b));
		return t("falta", nome(b), Provas.lista(faltam));
	}

	/** de que nicho e este item: "tubarao_foto", "leviata_som"... ou vazio */
	private static String qual(ItemStack p) {
		if (p.is(Aparelhos.FITA))
			return "leviata_som";
		if (p.is(Aparelhos.PLACA))
			return "mergulhador_placa";
		String b = p.is(Fotografia.FOTO) || p.is(Aparelhos.LEITURA) ? Fotografia.dados(p).getString("bicho") : "";
		return !Provas.LISTA.contains(b) ? "" : b + (p.is(Fotografia.FOTO) ? "_foto" : "_radar");
	}

	private boolean guardar(ItemStack p) {
		String c = qual(p);
		if (c.isEmpty() || guardadas().contains(c))
			return false;
		CompoundTag d = guardadas().copy();
		if (p.is(Fotografia.FOTO))
			d.put(c, Fotografia.dados(p));                                   // guarda a propria foto, para mostrar no nicho
		else
			d.putBoolean(c, true);
		entityData.set(GUARDADAS, d);
		p.shrink(1);
		return true;
	}
	@Override
	public InteractionResult interactAt(Player j, Vec3 ponto, InteractionHand mao) {
		if (mao != InteractionHand.MAIN_HAND || viajando() || escondido())
			return InteractionResult.PASS;
		if (!(j instanceof ServerPlayer s))
			return InteractionResult.SUCCESS;
		if (quantas() == Provas.TOTAL) {                                          // ja estava completo: vai embora
			Final.comecar(s);
			return InteractionResult.SUCCESS;
		}
		List<String> jaTinha = Provas.LISTA.stream().filter(b -> faltam(b).isEmpty()).toList();
		int novas = 0;
		for (int i = 0; i < s.getInventory().getContainerSize(); i++)          // guarda de uma vez tudo o que ele trouxe, cada prova no seu nicho
			if (guardar(s.getInventory().getItem(i)))
				novas++;
		if (novas > 0) {
			level().playSound(null, getX() + 1.1, getY() + 2, getZ() + 2.9, SoundEvents.ITEM_FRAME_ADD_ITEM, SoundSource.BLOCKS, 1, 0.8F);
			level().playSound(null, getX() + 1.1, getY() + 2, getZ() + 2.9, SoundEvents.IRON_TRAPDOOR_CLOSE, SoundSource.BLOCKS, 0.5F, 0.7F);
		}
		s.sendSystemMessage(t("total", quantas(), Provas.TOTAL));
		if (quantas() == Provas.TOTAL)
			s.sendSystemMessage(t("todas").withStyle(ChatFormatting.GREEN));
		else {
			MutableComponent faltam = Component.empty();
			for (String b : Provas.LISTA)                                        // so os bichos que ja tem alguma prova aqui: dos outros nao se conta nada
				if (!faltam(b).isEmpty() && faltam(b).size() < Provas.partes(b).size())
					faltam.append(faltam.getSiblings().isEmpty() ? "" : "; ").append(nome(b)).append(" (").append(Provas.lista(faltam(b))).append(")");
			if (!faltam.getSiblings().isEmpty())
				s.sendSystemMessage(t("faltam", faltam));
		}
		Capitao.guardou(s, this, Provas.LISTA.stream().filter(b -> faltam(b).isEmpty()).toList(), jaTinha);
		return InteractionResult.SUCCESS;
	}

	@Override
	public void tick() {
		super.tick();
		setDeltaMovement(Vec3.ZERO);
		if (!level().isClientSide && falando() && tickCount >= falaAte)
			entityData.set(FALANDO, false);
		if (viajando()) {
			if (saida == null)
				saida = position();
			andou++;
			double q = andou < 160 ? andou * andou / 320.0 : andou - 80;           // acelera durante 8 segundos
			setPos(saida.x, saida.y + 0.05 * Math.sin(andou * 0.09), saida.z - q * 0.4);
		}
	}

	/** a area de clique e so o armario, e nao um quadrado em volta do barco inteiro */
	@Override
	protected AABB makeBoundingBox() {
		return new AABB(getX() + FRENTE / 16, getY() + 10 / 16.0, getZ() + Z0 / 16, getX() + FUNDO / 16, getY() + 50 / 16.0, getZ() + (Z0 + 4 * LARGURA) / 16);
	}

	@Override
	public boolean isPickable() {
		return !isRemoved() && !viajando() && !escondido();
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
	public boolean shouldRenderAtSqrDistance(double d) {
		return d < 160 * 160;
	}

	@Override
	protected void defineSynchedData(SynchedEntityData.Builder b) {
		b.define(GUARDADAS, new CompoundTag());
		b.define(VIAGEM, false);
		b.define(ESCONDIDO, false);
		b.define(FALANDO, false);
	}

	@Override
	protected void readAdditionalSaveData(CompoundTag t) {
		entityData.set(GUARDADAS, t.getCompound("provas"));
	}

	@Override
	protected void addAdditionalSaveData(CompoundTag t) {
		t.put("provas", guardadas().copy());
	}
}