package net.mcreator.talassofobiateste.mecanica;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

import io.netty.buffer.ByteBuf;

import net.mcreator.talassofobiateste.entity.LeviatanEntity;

import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.phys.Vec3;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.entity.EntityMountEvent;
import net.neoforged.neoforge.event.entity.living.LivingIncomingDamageEvent;
import net.neoforged.neoforge.event.entity.player.PlayerEvent;
import net.neoforged.neoforge.event.server.ServerStartedEvent;
import net.neoforged.neoforge.event.tick.ServerTickEvent;
import net.neoforged.neoforge.network.PacketDistributor;
import net.neoforged.neoforge.network.event.RegisterPayloadHandlersEvent;

/**
 * Os dois finais. Final 2: quem levou o ovo de ouro e apanhado pelo Leviata (Ovo.java); a tela fica preta com o recado e o jogo volta para o menu inicial. Quem entra de novo no mundo esta no barco.
 * Final 1: com todas as provas no armario, clicar de novo liga o motor e o barco vai embora para o norte. O jogador vai em pe, olhando a base ficar para tras,
 * e o Leviata salta atras dela. Depois do FIM ele volta para o barco parado e pode continuar. Testar: /talassofobia final.
 * Quem anda e uma copia do barco, que nao se salva; o de verdade fica escondido na vaga.
 */
@EventBusSubscriber
public class Final {
	/** em ticks */
	static final int EMBARCA = 25, SALTA = 150, OLHA = 175, ESCURECE = 735, VOLTA = 1075, ACABA = 1130;
	/** final 2: some no preto, le por 7 segundos, "obrigado por jogar" e menu inicial */
	static final int LE = 45, SOME = LE + 140, OBRIGADO = SOME + 80, SAI = OBRIGADO + 130;
	private static final String INDO = "talasso_indo_embora";
	private static final Map<UUID, Viagem> VIAGENS = new HashMap<>();

	private static class Viagem {
		ServerPlayer quem;
		Barco parado, copia;
		LeviatanEntity leviata;
		int t, qual = 1;
	}

	/** o servidor manda a tela comecar (ou parar) a cena */
	public record Cena(int qual) implements CustomPacketPayload {
		public static final Type<Cena> TIPO = new Type<>(ResourceLocation.fromNamespaceAndPath("talassofobia_teste", "cena_final"));
		static final StreamCodec<ByteBuf, Cena> CODIGO = StreamCodec.composite(ByteBufCodecs.VAR_INT, Cena::qual, Cena::new);

		@Override
		public Type<Cena> type() {
			return TIPO;
		}
	}

	@EventBusSubscriber(bus = EventBusSubscriber.Bus.MOD)
	public static class Registro {
		@SubscribeEvent
		public static void registrar(RegisterPayloadHandlersEvent event) {
			event.registrar("1").playToClient(Cena.TIPO, Cena.CODIGO, (p, c) -> CenaFinal.ligar(p.qual));
		}
	}

	public static boolean indo(ServerPlayer j) {
		return VIAGENS.containsKey(j.getUUID());
	}

	private static Barco barco(ServerLevel m) {
		for (var e : m.getAllEntities())
			if (e instanceof Barco b && !b.viajando() && b.distanceToSqr(24, 319, 6) < 400)
				return b;
		return null;
	}

	public static boolean comecar(ServerPlayer j) {
		if (!VIAGENS.isEmpty() || Ovo.Ataque.atacante(j) != null || j.level() != j.server.overworld())
			return false;
		Viagem v = new Viagem();
		v.parado = barco(j.serverLevel());
		if (v.parado == null)
			return false;
		v.quem = j;
		VIAGENS.put(j.getUUID(), v);
		Cidade.guardado(j).putBoolean(INDO, true);
		PacketDistributor.sendToPlayer(j, new Cena(1));
		return true;
	}

	/** o Leviata caiu em cima de quem levou o ovo */
	static void levado(ServerPlayer j, LeviatanEntity l, boolean base) {
		if (indo(j)) {
			l.discard();
			return;
		}
		Viagem v = new Viagem();
		v.quem = j;
		v.qual = 2;
		v.leviata = l;
		if (base) {                                                             // antes do preto, a tela mostra de longe a base sendo engolida
			v.t = -Engolir.DURA;
			v.parado = barco(j.serverLevel());
		}
		VIAGENS.put(j.getUUID(), v);
		Cidade.guardado(j).putBoolean(INDO, true);
		j.closeContainer();
		PacketDistributor.sendToPlayer(j, new Cena(base ? 3 : 2));
	}

	@SubscribeEvent
	public static void aCadaTick(ServerTickEvent.Post event) {
		for (Viagem v : VIAGENS.values().toArray(new Viagem[0])) {
			ServerPlayer j = v.quem;
			ServerLevel m = event.getServer().overworld();
			v.t++;
			if (!j.isAlive() || j.level() != m) {
				terminar(v);
				continue;
			}
			if (v.qual == 2) {
				if (v.t == Engolir.SOME - Engolir.DURA && v.parado != null)
					v.parado.esconder(true);
				if (v.t == 50)
					devolver(v);
				if (v.t == 60) {                                                    // ja no escuro, depois do barulho da queda
					v.leviata.discard();
					j.stopRiding();
					Base.noBarco(j);
				}
				if (v.t >= SAI)
					terminar(v);
				continue;
			}
			if (v.t == EMBARCA) {
				j.closeContainer();
				j.stopRiding();
				v.copia = v.parado.copiaQueAnda();
				j.teleportTo(m, v.copia.getX() - 1, v.copia.getY() + 0.674, v.copia.getZ() + 2.9, 0, 0);
				m.addFreshEntity(v.copia);
				v.parado.esconder(true);
				j.startRiding(v.copia, true);
			}
			if (v.t > EMBARCA && v.t < ESCURECE && j.getVehicle() != v.copia)
				j.startRiding(v.copia, true);
			if (v.t == SALTA)                                                       // cruza a vista, bem atras da base
				v.leviata = SaltoDoLeviata.iniciar(j, new Vec3(j.getX(), SaltoDoLeviata.SUPERFICIE, j.getZ() + 900), -90);
			if (v.t == OLHA)
				PacketDistributor.sendToPlayer(j, new OlharPara(j.getX() - 250, j.getZ() + 900));
			if (v.t == VOLTA)
				desembarcar(v);
			if (v.t >= ACABA)
				terminar(v);
		}
	}

	/** a base so sumiu na tela de quem foi engolido: no mundo ela nunca saiu do lugar, com bau e tudo. Aqui a tela recebe a base de volta. */
	private static void devolver(Viagem v) {
		if (v.parado == null)
			return;
		v.parado.esconder(false);
		v.parado = null;
		if (!v.quem.hasDisconnected())
			Engolir.devolver(v.quem);
	}

	private static void desembarcar(Viagem v) {
		if (v.copia == null)
			return;
		v.quem.stopRiding();
		v.copia.discard();
		v.copia = null;
		v.parado.esconder(false);
		if (v.leviata != null)
			v.leviata.discard();
		Base.noBarco(v.quem);
	}

	private static void terminar(Viagem v) {
		VIAGENS.remove(v.quem.getUUID());                                         // antes: enquanto esta na lista ele nao pode descer
		desembarcar(v);
		if (v.qual == 2) {
			v.leviata.discard();
			devolver(v);
			if (v.t < 60)
				Base.noBarco(v.quem);
		}
		Cidade.guardado(v.quem).remove(INDO);
		if (!v.quem.hasDisconnected() && v.t < ACABA && v.t != SAI)            // no fim normal a tela clareia sozinha
			PacketDistributor.sendToPlayer(v.quem, new Cena(0));
	}

	@SubscribeEvent
	public static void naoDesce(EntityMountEvent event) {
		if (event.isDismounting() && event.getEntityBeingMounted() instanceof Barco && event.getEntityMounting() instanceof ServerPlayer j && j.isAlive()) {
			Viagem v = VIAGENS.get(j.getUUID());
			if (v != null && v.t < VOLTA && !j.hasDisconnected() && j.level() == j.server.overworld())
				event.setCanceled(true);
		}
	}

	@SubscribeEvent
	public static void semDano(LivingIncomingDamageEvent event) {
		if (event.getEntity() instanceof ServerPlayer j && indo(j))
			event.setCanceled(true);
	}

	@SubscribeEvent
	public static void saiu(PlayerEvent.PlayerLoggedOutEvent event) {
		Viagem v = VIAGENS.get(event.getEntity().getUUID());
		if (v != null)
			terminar(v);
	}

	/** o jogo caiu no meio da cena */
	@SubscribeEvent
	public static void entrou(PlayerEvent.PlayerLoggedInEvent event) {
		if (event.getEntity() instanceof ServerPlayer j && Cidade.guardado(j).getBoolean(INDO)) {
			Cidade.guardado(j).remove(INDO);
			Base.noBarco(j);
		}
	}

	@SubscribeEvent
	public static void abriu(ServerStartedEvent event) {
		VIAGENS.clear();
	}
}