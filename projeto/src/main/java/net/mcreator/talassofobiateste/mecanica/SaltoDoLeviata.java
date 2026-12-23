package net.mcreator.talassofobiateste.mecanica;

import net.mcreator.talassofobiateste.entity.LeviatanEntity;
import net.mcreator.talassofobiateste.init.TalassofobiaTesteModEntities;

import com.mojang.brigadier.arguments.StringArgumentType;

import java.util.ArrayList;
import java.util.List;

import net.minecraft.commands.Commands;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.phys.Vec3;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.PlayLevelSoundEvent;
import net.neoforged.neoforge.event.RegisterCommandsEvent;
import net.neoforged.neoforge.event.tick.EntityTickEvent;
import net.neoforged.neoforge.event.tick.ServerTickEvent;
import net.neoforged.neoforge.network.PacketDistributor;

/** O Leviata pula ao longe, de lado para o jogador. Comando: /talassofobia salto. A animacao "salto" dura 280 ticks. */
@EventBusSubscriber
public class SaltoDoLeviata {
	public static final double SUPERFICIE = 319.9;
	/** longe assim para os 2000 blocos dele caberem na vista */
	public static final double DISTANCIA = 900;
	private static final int FIM = (int) (280 / EfeitosDoSalto.RITMO) + 10;

	public static SoundEvent som(String nome) {
		return BuiltInRegistries.SOUND_EVENT.get(ResourceLocation.fromNamespaceAndPath("talassofobia_teste", nome));
	}

	private static final int FALA = 34, VIRA = 62, MINIMO = 105, DE_NOVO = 190, MAXIMO = 320;                    // ticks de aviso antes do pulo
	private static final List<Aviso> AVISOS = new ArrayList<>();

	public static Vec3 ultimoAlvo = Vec3.ZERO;                                            // so para o teste

	private static class Aviso {
		ServerPlayer quem;
		Vec3 centro, sai;
		float giro;
		int t;
		boolean ataque;                                                                 // cai em cima da pessoa em vez de passar longe
	}

	/** Avisa de que lado vai ser: som forte vindo de la e agua fervendo. So pula quando a pessoa olha (ou depois de 16 s). */
	public static void anunciar(ServerPlayer j, double distancia) {
		double a = Math.toRadians(j.getYRot() + 90 + 180 + j.getRandom().nextInt(61) - 30);        // sempre atras dele
		Aviso v = new Aviso();
		v.quem = j;
		v.centro = new Vec3(j.getX() + Math.cos(a) * distancia, SUPERFICIE, j.getZ() + Math.sin(a) * distancia);
		v.giro = (float) Math.toDegrees(a) + (j.getRandom().nextBoolean() ? 0 : 180);         // atravessa a vista
		v.sai = v.centro.subtract(Vec3.directionFromRotation(0, v.giro).scale(EfeitosDoSalto.MEIO));
		AVISOS.add(v);
		ultimoAlvo = v.sai.add(v.centro).scale(0.5);
	}

	/** o salto de quem levou o ovo: sai da agua longe, vem na direcao da pessoa e cai em cima. Sempre da frente ou dos lados da porta da base (ela da para o norte): por tras a cabana e o farol tapam ele. */
	public static void atacar(ServerPlayer j) {
		Aviso v = new Aviso();
		v.quem = j;
		v.ataque = true;
		v.giro = j.getRandom().nextInt(161) - 80;                                       // 0 = vem do norte, bem de frente para a porta; 80 para cada lado
		mirarNele(v);
		AVISOS.add(v);
		ultimoAlvo = v.sai;
	}

	private static void mirarNele(Aviso v) {
		Vec3 frente = Vec3.directionFromRotation(0, v.giro);
		boolean base = Engolir.naBase(v.quem);                                          // quem esta na base (ou no barco) e levado junto com ela
		v.centro = new Vec3(base ? Engolir.MEIO.x : v.quem.getX(), SUPERFICIE, base ? Engolir.MEIO.z : v.quem.getZ()).subtract(frente.scale(EfeitosDoSalto.MEIO));
		v.sai = v.centro.subtract(frente.scale(EfeitosDoSalto.MEIO));
	}

	/** so para o teste */
	public static Vec3 focinho(LeviatanEntity l) {
		return EfeitosDoSalto.focinho(l);
	}

	private static void somDoLado(Aviso v, String nome, float tom) {
		Vec3 olho = v.quem.getEyePosition(), lado = v.sai.subtract(olho).normalize();
		Vec3 p = olho.add(lado.scale(32));                                                   // mesmo lado, mais perto: sai mais forte
		v.quem.serverLevel().playSound(null, p.x, p.y, p.z, som(nome), SoundSource.HOSTILE, 10, tom);
	}

	@SubscribeEvent
	public static void avisos(ServerTickEvent.Post event) {
		AVISOS.removeIf(v -> {
			if (v.quem.hasDisconnected() || v.quem.isRemoved())
				return true;
			ServerLevel m = v.quem.serverLevel();
			if (v.t == 0)
				somDoLado(v, "leviatan_aviso", 1);
			if (v.t == FALA && (!v.ataque || Vec3.directionFromRotation(0, v.quem.getYRot()).dot(v.sai.subtract(v.quem.position())) < 0))                                                                 // o personagem principal nao tem voz, so legenda
				v.quem.displayClientMessage(Component.translatable("fala.talassofobia.atras_de_mim"), true);
			if (v.t == VIRA)
				PacketDistributor.sendToPlayer(v.quem, new OlharPara((v.sai.x + v.centro.x) / 2, (v.sai.z + v.centro.z) / 2));
			if (v.t == DE_NOVO)
				somDoLado(v, "leviatan_aviso", 0.88F);
			float forca = Math.min(1, v.t / 60F);
			v.quem.connection.send(new net.minecraft.network.protocol.game.ClientboundLevelParticlesPacket(RegistroDoSalto.ESPUMA, true, v.sai.x, SUPERFICIE + 0.4, v.sai.z, 38 + 30 * forca, 0.2F, 38 + 30 * forca, 0.14F + 0.2F * forca, 6 + (int) (18 * forca)));   // direto: o jogo so manda espuma ate 512 blocos
			Vec3 alvo = v.sai.add(v.centro).scale(0.5).subtract(v.quem.getEyePosition()).multiply(1, 0, 1).normalize();
			Vec3 olhar = Vec3.directionFromRotation(0, v.quem.getYRot());
			boolean olhou = olhar.dot(alvo) > 0.8;                                         // ate uns 37 graus para cada lado
			if (++v.t < MINIMO || !olhou && v.t < MAXIMO)
				return false;
			if (v.ataque)
				mirarNele(v);                                                                  // a pessoa pode ter andado durante o aviso
			LeviatanEntity l = iniciar(v.quem, v.centro, v.giro);
			if (v.ataque && l != null)
				l.setPose(net.minecraft.world.entity.Pose.ROARING);                          // avisa a tela para escancarar a boca
			if (v.ataque && l != null) {
				Ovo.Ataque.comecou(v.quem, l);
				PacketDistributor.sendToPlayer(v.quem, new Final.Cena(4));                 // a camera passa a seguir ele, ver Seguir
			}
			return true;
		});
	}

	/** faz ele pular agora, sem aviso; "centro" e o meio do arco */
	public static LeviatanEntity iniciar(ServerPlayer j, Vec3 centro, float giro) {
		ServerLevel mundo = j.serverLevel();
		LeviatanEntity l = TalassofobiaTesteModEntities.LEVIATAN.get().create(mundo);
		if (l == null)
			return null;
		l.moveTo(centro.x, SUPERFICIE, centro.z, giro, 0);
		l.setYBodyRot(giro);
		l.setYHeadRot(giro);
		l.setNoAi(true);
		l.setNoGravity(true);
		l.setInvulnerable(true);
		l.getEntityData().set(LeviatanEntity.DATA_nadando, false);
		l.getEntityData().set(LeviatanEntity.DATA_saltando, true);
		l.getPersistentData().putString("talasso_nome", "salto");
		Gigante.seguir(l, j, new Vec3(centro.x, SUPERFICIE, centro.z), Vec3.ZERO, 60, Gigante.MEDIDAS.get("leviata").blocos());
		mundo.addFreshEntity(l);
		return l;
	}

	@SubscribeEvent
	public static void aCadaTick(EntityTickEvent.Post event) {
		if (!(event.getEntity() instanceof LeviatanEntity l))
			return;
		boolean salta = l.getEntityData().get(LeviatanEntity.DATA_saltando);
		if (l.level().isClientSide()) {
			if (salta)
				EfeitosDoSalto.tick(l);
		} else if (salta) {
			if (l.tickCount >= FIM)
				l.discard();
		} else if (!Gigante.tem(l) && l.tickCount % 20 == 0 && l.getRandom().nextInt(28) == 0)      // o que passa canta sem parar (SonsDoMar); o solto chama a cada meio minuto, mais ou menos
			l.level().playSound(null, l.getX(), l.getY(), l.getZ(), Aparelhos.canto(), SoundSource.HOSTILE, 10, 1);
	}

	/** bicho grande se ouve de mais longe que o normal do jogo (16 blocos) */
	@SubscribeEvent
	public static void alcance(PlayLevelSoundEvent.AtPosition event) {
		if (event.getSound() == null || event.getLevel().isClientSide())        // so no servidor, senao aumenta duas vezes
			return;
		ResourceLocation som = event.getSound().value().getLocation();
		if (som.getNamespace().equals("talassofobia_teste") && som.getPath().matches(".*_(vivo|ferido|morte)"))
			event.setNewVolume(event.getOriginalVolume() * 3);
	}

	@SubscribeEvent
	public static void comando(RegisterCommandsEvent event) {
		event.getDispatcher().register(Commands.literal("talassofobia").requires(c -> c.hasPermission(2)).then(Commands.literal("salto").executes(c -> {
			anunciar(c.getSource().getPlayerOrException(), DISTANCIA);
			return 1;
		})).then(Commands.literal("jogadores").then(Commands.argument("quantos", com.mojang.brigadier.arguments.IntegerArgumentType.integer(1, Jogadores.MAX)).executes(c -> Jogadores.mudar(c.getSource().getPlayerOrException(), com.mojang.brigadier.arguments.IntegerArgumentType.getInteger(c, "quantos"))))).then(Commands.literal("tubarao").executes(c -> Isca.Hora.comecar(c.getSource().getPlayerOrException()) ? 1 : 0)).then(Commands.literal("chegada").executes(c -> Chegada.comecar(c.getSource().getPlayerOrException()) ? 1 : 0)).then(Commands.literal("enviar").executes(c -> Capitao.enviar(c.getSource().getPlayerOrException())))
				.then(Commands.literal("achar").then(Commands.argument("nome", StringArgumentType.word()).executes(c -> Capitao.achar(c.getSource().getPlayerOrException(), StringArgumentType.getString(c, "nome")) ? 1 : 0)))
				.then(Commands.literal("provas").then(Commands.argument("nome", StringArgumentType.word()).executes(c -> Provas.dar(c.getSource().getPlayerOrException(), StringArgumentType.getString(c, "nome")))))
				.then(Commands.literal("ataque").executes(c -> {
					atacar(c.getSource().getPlayerOrException());
					return 1;
				})).then(Commands.literal("final").executes(c -> Final.comecar(c.getSource().getPlayerOrException()) ? 1 : 0)).then(Commands.literal("apagao").executes(c -> {
					Apagao.comecar(c.getSource().getPlayerOrException());
					return 1;
				})).then(Commands.literal("cardume").executes(c -> Peixe.Cardumes.agora(c.getSource().getPlayerOrException()))).then(Commands.literal("transmissao").executes(c -> Transmissao.repetir(c.getSource().getPlayerOrException())))
				.then(Commands.literal("rosto").then(Commands.argument("lugar", StringArgumentType.word()).executes(c -> Rosto.aparecer(c.getSource().getPlayerOrException(), StringArgumentType.getString(c, "lugar")) ? 1 : 0)))
				.then(Commands.literal("evento").executes(c -> Eventos.sortearAgora(c.getSource().getPlayerOrException()) ? 1 : 0)
				.then(Commands.argument("nome", StringArgumentType.word()).executes(c -> Eventos.fazer(c.getSource().getPlayerOrException(), StringArgumentType.getString(c, "nome")) ? 1 : 0))));
	}
}