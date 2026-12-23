package net.mcreator.talassofobiateste.mecanica;

import java.util.List;

import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundSource;
import net.minecraft.util.RandomSource;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.MobSpawnType;
import net.minecraft.world.level.levelgen.Heightmap;
import net.minecraft.world.level.saveddata.SavedData;
import net.minecraft.world.phys.Vec3;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.entity.living.FinalizeSpawnEvent;
import net.neoforged.neoforge.event.tick.EntityTickEvent;
import net.neoforged.neoforge.event.tick.ServerTickEvent;

/**
 * Um evento a cada 5 a 10 minutos. Quem ja apareceu perde chance: base / (1 + vezes)^2, e o ultimo que saiu ainda cai para 1/5.
 * Testar: /talassofobia evento (sorteia agora) ou /talassofobia evento tubarao.
 */
@EventBusSubscriber
public class Eventos {
	/** bicho que atravessa perto do jogador; bicho null = salto do Leviata ou rosto. passo = blocos por tick: a passagem inteira leva de 1 minuto e meio a 3 minutos */
	private record Evento(String nome, String bicho, double base, double passo) {
	}

	private static final List<Evento> LISTA = List.of(new Evento("salto", null, 1, 0), new Evento("rosto", null, 1, 0), new Evento("leviata", "leviatan", 1, 1.3), new Evento("lula_gigante", "lula_gigante", 1, 1),
			new Evento("tubarao", "tubarao", 1, 0.75), new Evento("lula", "lula", 1, 0.7), new Evento("enguia", "enguia", 1, 0.75), new Evento("agua_viva", "agua_viva", 1, 0.5),
			new Evento("pescador", "pescador", 1, 0.4), new Evento("caranguejo", "caranguejo", 1, 0.35));
	/** distancia a que ele comeca a aparecer, na frente do focinho */
	private static final int LONGE = 330;
	private static final String NUMERO = "talasso_evento", FALTA = "talasso_passa";

	/** guardado no mundo, para nao recomecar a conta quando o jogador sai */
	public static class Dados extends SavedData {
		public int falta = -1, numero;
		private String ultimo = "";
		private final CompoundTag vezes = new CompoundTag();
		/** por evento: 1 = achado, falta enviar; 2 = enviado ao capitao. dicas = quantas vezes o capitao ja deu cada dica */
		final CompoundTag estado = new CompoundTag(), dicas = new CompoundTag();
		String alvo = "";

		static Dados ler(CompoundTag t, HolderLookup.Provider p) {
			Dados d = new Dados();
			d.falta = t.getInt("falta");
			d.numero = t.getInt("numero");
			d.ultimo = t.getString("ultimo");
			d.vezes.merge(t.getCompound("vezes"));
			d.estado.merge(t.getCompound("estado"));
			d.dicas.merge(t.getCompound("dicas"));
			d.alvo = t.getString("alvo");
			return d;
		}

		@Override
		public CompoundTag save(CompoundTag t, HolderLookup.Provider p) {
			t.putInt("falta", falta);
			t.putInt("numero", numero);
			t.putString("ultimo", ultimo);
			t.put("vezes", vezes.copy());
			t.put("estado", estado.copy());
			t.put("dicas", dicas.copy());
			t.putString("alvo", alvo);
			return t;
		}
	}

	public static Dados dados(MinecraftServer s) {
		return s.overworld().getDataStorage().computeIfAbsent(new SavedData.Factory<>(Dados::new, Dados::ler), "talassofobia_eventos");
	}

	@SubscribeEvent
	public static void aCadaTick(ServerTickEvent.Post event) {
		MinecraftServer s = event.getServer();
		var jogadores = s.getPlayerList().getPlayers();
		if (jogadores.isEmpty())
			return;
		Dados d = dados(s);
		RandomSource r = s.overworld().random;
		if (d.falta < 0)
			d.falta = 6000 + r.nextInt(6001);
		d.falta--;
		d.setDirty();
		if (d.falta <= 0) {
			boolean saiu = sortearAgora(jogadores.get(r.nextInt(jogadores.size())));
			d.falta = saiu ? 6000 + r.nextInt(6001) : 1200;                  // nada possivel onde ele esta agora: tenta de novo em 1 minuto
		}
	}

	private static boolean pode(ServerPlayer j, Evento e) {
		if (e.nome.equals("salto"))                                          // o pulo so vale para quem esta perto da superficie
			return j.getEyeY() > SaltoDoLeviata.SUPERFICIE - 6;
		return true;
	}

	private static Evento sortear(ServerPlayer j, Dados d) {
		double total = 0;
		double[] peso = new double[LISTA.size()];
		for (int i = 0; i < peso.length; i++) {
			Evento e = LISTA.get(i);
			int v = d.vezes.getInt(e.nome);
			peso[i] = pode(j, e) && d.estado.getInt(e.nome) == 0 ? e.base / ((1.0 + v) * (1.0 + v)) * (e.nome.equals(d.ultimo) ? 0.2 : 1) * (e.nome.equals(d.alvo) ? 3 : 1) : 0;   // achado nao volta; o da dica vem mais
			total += peso[i];
		}
		if (total == 0)
			return null;
		double x = j.getRandom().nextDouble() * total;
		for (int i = 0; i < peso.length; i++)
			if ((x -= peso[i]) < 0)
				return LISTA.get(i);
		return null;
	}

	private static String contar(ServerPlayer j, Dados d) {
		Evento e = sortear(j, d);
		if (e == null)
			return "";
		d.vezes.putInt(e.nome, d.vezes.getInt(e.nome) + 1);
		d.ultimo = e.nome;
		return e.nome;
	}

	public static List<String> nomes() {
		return LISTA.stream().filter(e -> e.bicho != null && !e.nome.equals("caranguejo")).map(Evento::nome).toList();      // salto, rosto e caranguejo sao so susto: nao vao para o capitao
	}

	public static boolean sortearAgora(ServerPlayer j) {
		return fazer(j, contar(j, dados(j.server)));
	}

	/** so para conferir a conta: n sorteios seguidos, sem soltar bicho nenhum e sem mexer no que esta guardado */
	public static String simular(ServerPlayer j, int n) {
		Dados d = new Dados();
		d.estado.merge(dados(j.server).estado);
		d.alvo = dados(j.server).alvo;
		StringBuilder b = new StringBuilder();
		for (int i = 0; i < n; i++)
			b.append(contar(j, d)).append(' ');
		return b + "=> " + d.vezes;
	}

	public static boolean fazer(ServerPlayer j, String nome) {
		for (Evento e : LISTA)
			if (e.nome.equals(nome)) {
				dados(j.server).numero++;                                    // quem veio em evento anterior vai embora
				if (nome.equals("rosto"))
					Rosto.aparecer(j, null);
				else if (e.bicho == null)
					SaltoDoLeviata.anunciar(j, SaltoDoLeviata.DISTANCIA);
				else
					passar(j, e, Double.NaN);
				return true;
			}
		return false;
	}

	/** altura do chao natural; nao conta a base nem nada construido em cima */
	static int fundoDoMar(ServerLevel m, double x, double z) {
		var c = m.getChunkSource();
		return c.getGenerator().getBaseHeight((int) x, (int) z, Heightmap.Types.OCEAN_FLOOR_WG, m, c.randomState());
	}

	public static int fundo(ServerLevel m, double x, double z) {
		return fundoDoMar(m, x, z);
	}

	/** o Leviata passando por cima da pessoa, com a barriga nesta altura */
	static void porCima(ServerPlayer j, double barriga) {
		dados(j.server).numero++;
		passar(j, LISTA.stream().filter(e -> e.nome.equals("leviata")).findFirst().orElseThrow(), barriga);
	}

	private static void passar(ServerPlayer j, Evento e, double barriga) {
		ServerLevel m = j.serverLevel();
		if (!(BuiltInRegistries.ENTITY_TYPE.get(ResourceLocation.fromNamespaceAndPath("talassofobia_teste", e.bicho)).create(m) instanceof Mob b))
			return;
		RandomSource r = j.getRandom();
		double a = r.nextDouble() * Math.PI * 2, topo = SaltoDoLeviata.SUPERFICIE, chao = fundoDoMar(m, j.getX(), j.getZ());
		Vec3 rumo = new Vec3(Math.cos(a), 0, Math.sin(a));
		Gigante.Medida d = Gigante.MEDIDAS.get(e.nome);
		boolean anda = e.nome.equals("caranguejo");
		for (int i = -300; anda && i <= 300; i += 60)                           // anda no ponto mais baixo do caminho, com as patas enterradas nas pedras
			chao = Math.min(chao, fundoDoMar(m, j.getX() + rumo.x * i, j.getZ() + rumo.z * i));
		if (anda)
			d = d.comBlocos((topo - 14 - (chao - 6)) / (d.cima() - d.baixo()));      // do chao ate quase a superficie
		double alto = (d.cima() - d.baixo()) * d.blocos(), base;
		if (anda)
			base = chao - 6;
		else if (e.nome.equals("pescador"))                                    // vive nas profundezas: encostado no fundo, com a ponta da vara ainda debaixo da agua
			base = Math.min(chao + 2, topo - 8 - alto);
		else if (alto > topo - chao - 30)                                       // so o tubarao: mais alto que o mar, a barbatana corta a superficie
			base = topo + 24 - alto;
		else                                                                    // abaixo do jogador, sem entrar no chao nem sair da agua
			base = Math.max(chao + 8, Math.min(topo - 20, j.getY() - 40) - alto);
		double nucleo = d.nucleo() * d.blocos(), sinal = r.nextBoolean() ? 1 : -1;
		boolean cabe = !anda && base + alto < j.getY() - 25;                      // tem espaco por baixo: passa quase embaixo dele
		double lado = sinal * (cabe ? 25 + r.nextInt(35) : nucleo + (anda ? 25 : e.nome.equals("leviata") ? 150 : 55));
		if (!Double.isNaN(barriga)) {
			base = barriga;
			lado = 0;
		}
		double frente = d.frente() * d.blocos(), tras = d.tras() * d.blocos();
		Vec3 inicio = new Vec3(j.getX() - rumo.x * (LONGE + frente) - rumo.z * lado, base - d.baixo() * d.blocos(), j.getZ() - rumo.z * (LONGE + frente) + rumo.x * lado);
		float giro = (float) Math.toDegrees(Math.atan2(rumo.z, rumo.x)) - 90;
		b.moveTo(j.getX(), j.getY(), j.getZ(), giro, 0);
		b.setYBodyRot(giro);
		b.setYHeadRot(giro);
		b.setNoAi(true);
		b.setNoGravity(true);
		CompoundTag t = b.getPersistentData();
		t.putInt(FALTA, (int) ((LONGE * 2 + frente + tras) / e.passo));
		t.putString("talasso_nome", e.nome);
		if (!e.nome.equals("leviata") && !e.nome.equals("lula_gigante"))        // estes dois nao vao embora quando comeca outro evento
			t.putInt(NUMERO, dados(j.server).numero);
		Gigante.seguir(b, j, inicio, rumo.scale(e.passo), -45, d.blocos());
		m.addFreshEntity(b);
	}

	/** conta o tempo da passagem; quem anda e o corpo (Gigante), a entidade fica escondida junto do jogador */
	@SubscribeEvent
	public static void levar(EntityTickEvent.Post event) {
		if (!(event.getEntity() instanceof Mob b) || b.level().isClientSide())
			return;
		CompoundTag t = b.getPersistentData();
		if (!t.contains(FALTA))
			return;
		int f = t.getInt(FALTA) - 1;
		t.putInt(FALTA, f);
		if (f <= 0 || t.contains(NUMERO) && t.getInt(NUMERO) != dados(b.getServer()).numero)
			b.discard();
	}

	/** /summon ou ovo de um destes bichos vira o evento dele, no tamanho certo */
	@SubscribeEvent
	public static void invocado(FinalizeSpawnEvent event) {
		var id = BuiltInRegistries.ENTITY_TYPE.getKey(event.getEntity().getType());
		if (!id.getNamespace().equals("talassofobia_teste") || event.getSpawnType() != MobSpawnType.COMMAND && event.getSpawnType() != MobSpawnType.SPAWN_EGG)
			return;
		for (Evento e : LISTA)
			if (id.getPath().equals(e.bicho) && event.getLevel().getLevel().getNearestPlayer(event.getEntity(), 300) instanceof ServerPlayer j) {
				event.setSpawnCancelled(true);
				j.server.execute(() -> fazer(j, e.nome));
				return;
			}
	}
}