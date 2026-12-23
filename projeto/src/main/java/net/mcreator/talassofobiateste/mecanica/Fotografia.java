package net.mcreator.talassofobiateste.mecanica;

import java.awt.image.BufferedImage;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import java.util.UUID;

import javax.imageio.ImageIO;

import net.minecraft.ChatFormatting;
import net.minecraft.core.UUIDUtil;
import net.minecraft.core.component.DataComponents;
import net.minecraft.core.registries.Registries;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MutableComponent;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.item.UseAnim;
import net.minecraft.world.item.component.CustomData;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.storage.LevelResource;
import net.minecraft.world.phys.Vec3;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.BuildCreativeModeTabContentsEvent;
import net.neoforged.neoforge.network.PacketDistributor;
import net.neoforged.neoforge.network.event.RegisterPayloadHandlersEvent;
import net.neoforged.neoforge.network.handling.IPayloadContext;
import net.neoforged.neoforge.registries.RegisterEvent;

/**
 * Camera de mergulho e a foto em papel. Segurar o botao direito = olhar pelo visor; botao esquerdo = tirar a foto.
 * O jogo de quem fotografou diz qual bicho aparece mesmo na imagem (CameraCliente); aqui o servidor confere, guarda a foto na pasta do mundo e entrega o papel.
 * Foto certa de um bicho que ainda faltava = bicho registrado (Capitao.achar).
 */
@EventBusSubscriber(bus = EventBusSubscriber.Bus.MOD)
public class Fotografia {
	public static final int LADO = 160, MAXIMO = 30000;                        // pontos da foto; bytes que cabem em um pacote
	public static Item CAMERA, FOTO;

	static ResourceLocation id(String n) {
		return ResourceLocation.fromNamespaceAndPath("talassofobia_teste", n);
	}

	static MutableComponent t(String chave, Object... partes) {
		return Component.translatable("foto.talassofobia." + chave, partes);
	}

	@SubscribeEvent
	public static void registrar(RegisterEvent event) {
		event.register(Registries.ITEM, id("camera_mergulho"), () -> CAMERA = new ItemCamera());
		event.register(Registries.ITEM, id("foto"), () -> FOTO = new ItemFoto());
	}

	@SubscribeEvent
	public static void aba(BuildCreativeModeTabContentsEvent event) {
		if (event.getTabKey() == CreativeModeTabs.TOOLS_AND_UTILITIES)
			event.accept(CAMERA);
	}

	public static class ItemCamera extends Item {
		ItemCamera() {
			super(new Properties().stacksTo(1));
		}

		@Override
		public InteractionResultHolder<ItemStack> use(Level mundo, Player j, InteractionHand mao) {
			j.playSound(SoundEvents.SPYGLASS_USE, 0.7F, 0.8F);
			j.startUsingItem(mao);
			return InteractionResultHolder.consume(j.getItemInHand(mao));
		}

		@Override
		public int getUseDuration(ItemStack p, LivingEntity j) {
			return 72000;
		}

		@Override
		public UseAnim getUseAnimation(ItemStack p) {
			return UseAnim.SPYGLASS;
		}

		@Override
		public void appendHoverText(ItemStack p, TooltipContext c, List<Component> linhas, TooltipFlag f) {
			linhas.add(t("como_usar").withStyle(ChatFormatting.GRAY));
		}
	}

	public static class ItemFoto extends Item {
		ItemFoto() {
			super(new Properties().stacksTo(1));
		}

		@Override
		public InteractionResultHolder<ItemStack> use(Level mundo, Player j, InteractionHand mao) {
			ItemStack p = j.getItemInHand(mao);
			if (mundo.isClientSide())
				CameraCliente.abrir(p);
			return InteractionResultHolder.success(p);
		}

		@Override
		public Component getName(ItemStack p) {
			return t("foto_de", nome(p));
		}

		@Override
		public void appendHoverText(ItemStack p, TooltipContext c, List<Component> linhas, TooltipFlag f) {
			linhas.add(t("dia", dados(p).getInt("dia")).withStyle(ChatFormatting.GRAY));
		}
	}

	static CompoundTag dados(ItemStack p) {
		return p.getOrDefault(DataComponents.CUSTOM_DATA, CustomData.EMPTY).copyTag();
	}

	/** qual foto esta neste papel, ou null */
	static UUID qual(ItemStack p) {
		CompoundTag d = dados(p);
		return d.hasUUID("foto") ? d.getUUID("foto") : null;
	}

	static Component nome(ItemStack p) {
		String n = dados(p).getString("bicho");
		return t("nome." + (n.isEmpty() ? "nada" : n));
	}

	// ------------------------------------------------------------ mensagens entre o jogo e o servidor
	public record Tirada(byte[] imagem, int bicho, String motivo) implements CustomPacketPayload {
		public static final Type<Tirada> TIPO = new Type<>(id("foto_tirada"));
		static final StreamCodec<FriendlyByteBuf, Tirada> CODIGO = StreamCodec.composite(ByteBufCodecs.byteArray(MAXIMO), Tirada::imagem, ByteBufCodecs.VAR_INT, Tirada::bicho,
				ByteBufCodecs.stringUtf8(16), Tirada::motivo, Tirada::new);

		public Type<Tirada> type() {
			return TIPO;
		}
	}

	public record Pedido(UUID foto) implements CustomPacketPayload {
		public static final Type<Pedido> TIPO = new Type<>(id("foto_pedido"));
		static final StreamCodec<FriendlyByteBuf, Pedido> CODIGO = StreamCodec.composite(UUIDUtil.STREAM_CODEC, Pedido::foto, Pedido::new);

		public Type<Pedido> type() {
			return TIPO;
		}
	}

	public record Imagem(UUID foto, byte[] imagem) implements CustomPacketPayload {
		public static final Type<Imagem> TIPO = new Type<>(id("foto_imagem"));
		static final StreamCodec<FriendlyByteBuf, Imagem> CODIGO = StreamCodec.composite(UUIDUtil.STREAM_CODEC, Imagem::foto, ByteBufCodecs.byteArray(MAXIMO), Imagem::imagem, Imagem::new);

		public Type<Imagem> type() {
			return TIPO;
		}
	}

	@SubscribeEvent
	public static void mensagens(RegisterPayloadHandlersEvent event) {
		var r = event.registrar("1");
		r.playToServer(Tirada.TIPO, Tirada.CODIGO, Fotografia::revelar);
		r.playToServer(Pedido.TIPO, Pedido.CODIGO, (m, c) -> {
			try {
				Path f = arquivo((ServerPlayer) c.player(), m.foto);
				if (Files.isRegularFile(f))
					PacketDistributor.sendToPlayer((ServerPlayer) c.player(), new Imagem(m.foto, Files.readAllBytes(f)));
			} catch (IOException x) {
				com.mojang.logging.LogUtils.getLogger().warn("foto {} nao abriu", m.foto, x);
			}
		});
		r.playToClient(Imagem.TIPO, Imagem.CODIGO, (m, c) -> CameraCliente.chegou(m.foto, m.imagem));
	}

	private static Path arquivo(ServerPlayer j, UUID foto) {
		return j.server.getWorldPath(LevelResource.ROOT).resolve("talassofobia_fotos").resolve(foto + ".jpg");
	}

	/** o servidor nao confia cegamente: o bicho tem de existir, estar perto e para o lado da camera */
	private static String conferir(ServerPlayer j, int numero) {
		Entity b = numero < 0 ? null : j.serverLevel().getEntity(numero);
		if (b == null || !b.isAlive())
			return "";
		Vec3 reta = Aparelhos.ate(j, b);
		return reta.length() > 900 || reta.length() > 40 && reta.normalize().dot(j.getLookAngle()) < 0.2 ? "" : Capitao.nome(b);
	}

	private static void revelar(Tirada m, IPayloadContext c) {
		if (!(c.player() instanceof ServerPlayer j) || !(j.getMainHandItem().is(CAMERA) || j.getOffhandItem().is(CAMERA)) || j.getCooldowns().isOnCooldown(CAMERA))
			return;
		j.getCooldowns().addCooldown(CAMERA, 20);
		UUID foto = UUID.randomUUID();
		try {
			BufferedImage im = ImageIO.read(new ByteArrayInputStream(m.imagem));
			if (im == null || im.getWidth() != LADO || im.getHeight() != LADO)
				return;
			Path f = arquivo(j, foto);
			Files.createDirectories(f.getParent());
			Files.write(f, m.imagem);
		} catch (IOException x) {
			com.mojang.logging.LogUtils.getLogger().warn("foto nao foi salva", x);
			return;
		}
		String n = conferir(j, m.bicho);
		CompoundTag d = new CompoundTag();
		d.putUUID("foto", foto);
		d.putString("bicho", n);
		d.putInt("dia", (int) (j.level().getDayTime() / 24000) + 1);
		ItemStack p = new ItemStack(FOTO);
		p.set(DataComponents.CUSTOM_DATA, CustomData.of(d));
		j.getInventory().placeItemBackInInventory(p);
		j.level().playSound(null, j.blockPosition(), SoundEvents.UI_CARTOGRAPHY_TABLE_TAKE_RESULT, SoundSource.PLAYERS, 0.8F, 0.9F);
		if (n.isEmpty())
			j.sendSystemMessage(t("falhou", t("motivo." + (List.of("longe", "tapado", "cortado", "escuro").contains(m.motivo) ? m.motivo : "nada"))).withStyle(ChatFormatting.GRAY));
		else {
			j.sendSystemMessage(t("reconheceu", t("nome." + n).withStyle(ChatFormatting.AQUA)));
			Provas.conseguir(j, n, "foto");
		}
	}
}