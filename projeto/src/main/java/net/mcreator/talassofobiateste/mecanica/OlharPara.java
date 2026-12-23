package net.mcreator.talassofobiateste.mecanica;

import io.netty.buffer.ByteBuf;

import net.minecraft.client.Minecraft;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.Mth;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.ClientTickEvent;
import net.neoforged.neoforge.network.event.RegisterPayloadHandlersEvent;

/** O servidor manda e o personagem vira a cabeca devagar para um ponto (x, z). */
public record OlharPara(double x, double z) implements CustomPacketPayload {
	public static final Type<OlharPara> TIPO = new Type<>(ResourceLocation.fromNamespaceAndPath("talassofobia_teste", "olhar_para"));
	private static final StreamCodec<ByteBuf, OlharPara> CODEC = StreamCodec.composite(ByteBufCodecs.DOUBLE, OlharPara::x, ByteBufCodecs.DOUBLE, OlharPara::z, OlharPara::new);
	private static final int DURACAO = 26;
	private static OlharPara alvo;
	private static int tempo;

	@Override
	public Type<OlharPara> type() {
		return TIPO;
	}

	@EventBusSubscriber(bus = EventBusSubscriber.Bus.MOD)
	public static class Registro {
		@SubscribeEvent
		public static void registrar(RegisterPayloadHandlersEvent event) {
			event.registrar("1").playToClient(TIPO, CODEC, (p, c) -> {
				alvo = p;
				tempo = 0;
			});
		}
	}

	@EventBusSubscriber(Dist.CLIENT)
	public static class Cabeca {
		@SubscribeEvent
		public static void aCadaTick(ClientTickEvent.Post event) {
			var j = Minecraft.getInstance().player;
			if (alvo == null || j == null || Minecraft.getInstance().isPaused())
				return;
			float quer = (float) Math.toDegrees(Math.atan2(alvo.z - j.getZ(), alvo.x - j.getX())) - 90;
			float parte = 1F / (DURACAO - tempo);                         // chega exatamente no fim
			float suave = Mth.clamp(parte * Math.min(1, 0.35F + tempo / 8F), 0, 1);
			j.turn(Mth.wrapDegrees(quer - j.getYRot()) * suave / 0.15, (2 - j.getXRot()) * suave / 0.15);
			if (++tempo >= DURACAO)
				alvo = null;
		}
	}
}