package net.mcreator.talassofobiateste.mecanica;

import net.minecraft.core.registries.Registries;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundSource;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityDimensions;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.ClipContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.Vec3;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.registries.RegisterEvent;
import org.joml.Quaternionf;
import org.joml.Vector3f;

/**
 * Rosto humanoide gigante. So olha: nao encosta, nao ataca, nao pode ser atingido e some quando chegam perto. Nao conta para o capitao.
 * Lugares: "base" (embaixo do jogador, olhando para cima; some quando ele cai na agua), "horizonte" (metade para fora da agua, longe),
 * "frente" e "costas" (parado no escuro, para quem esta mergulhando). Testar: /talassofobia rosto base
 */
public class Rosto extends Entity {
	public static final ResourceLocation ID = ResourceLocation.fromNamespaceAndPath("talassofobia_teste", "rosto");
	public static final EntityType<Rosto> TIPO = EntityType.Builder.<Rosto>of(Rosto::new, MobCategory.MISC).sized(1, 1).clientTrackingRange(16).updateInterval(2).noSave().noSummon().fireImmune().build("rosto");
	private static final EntityDataAccessor<Boolean> SUMINDO = SynchedEntityData.defineId(Rosto.class, EntityDataSerializers.BOOLEAN);
	private static final EntityDataAccessor<Boolean> RAPIDO = SynchedEntityData.defineId(Rosto.class, EntityDataSerializers.BOOLEAN);

	// servidor
	private ServerPlayer alvo;
	private String lugar = "";
	private int numero, visto, fim;
	// cliente: para onde a cabeca aponta, quanto aparece, e o piscar
	public final Quaternionf giro = new Quaternionf(), giroAntes = new Quaternionf();
	public float forca, forcaAntes, boca, bocaAntes;
	public int pisca = 90;
	private boolean virado;

	public Rosto(EntityType<Rosto> tipo, Level mundo) {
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

	private static boolean naAgua(Player j) {
		return j.isInWater() || j.getEyeY() < SaltoDoLeviata.SUPERFICIE;
	}

	/** procura, embaixo do jogador, o ponto mais livre de vigas e moveis; vidro e agua deixam ver */
	private static Vec3 ondeDaParaVer(ServerPlayer j, double y) {
		Vec3 olho = j.getEyePosition(), melhor = j.position();
		double nota = -99;
		for (int a = -16; a <= 16; a += 4)
			for (int b = -16; b <= 16; b += 4) {
				double n = -Math.hypot(a, b) * 0.12;
				for (int p = -8; p <= 8; p += 4)
					for (int q = -8; q <= 8; q += 4)
						if (j.level().clip(new ClipContext(olho, new Vec3(j.getX() + a + p, y, j.getZ() + b + q), ClipContext.Block.VISUAL, ClipContext.Fluid.NONE, j)).getType() == HitResult.Type.MISS)
							n++;
				if (n > nota) {
					nota = n;
					melhor = new Vec3(j.getX() + a, y, j.getZ() + b);
				}
			}
		return melhor;
	}

	/** lugar null = escolhe conforme onde o jogador esta */
	public static boolean aparecer(ServerPlayer j, String lugar) {
		ServerLevel m = j.serverLevel();
		if (lugar == null)
			lugar = naAgua(j) ? (j.getRandom().nextBoolean() ? "costas" : "frente") : j.getRandom().nextInt(3) < 2 ? "base" : "horizonte";
		double a = Math.toRadians(j.getYRot() + 90), alto = SaltoDoLeviata.SUPERFICIE, x = j.getX(), y, z = j.getZ();
		switch (lugar) {
			case "base" -> {
				y = alto - 58;
				Vec3 l = ondeDaParaVer(j, y + 20);
				x = l.x;
				z = l.z;
			}
			case "horizonte" -> {
				a += (j.getRandom().nextDouble() - 0.5) * 1.2;
				x += Math.cos(a) * 125;
				z += Math.sin(a) * 125;
				y = alto - 1;                                                  // olhos logo acima da agua
			}
			case "frente", "costas" -> {
				a += lugar.equals("costas") ? Math.PI : (j.getRandom().nextDouble() - 0.5) * 0.5;
				x += Math.cos(a) * 68;
				z += Math.sin(a) * 68;
				y = Math.min(j.getEyeY() - 6, alto - 48);                               // rosto inteiro debaixo da agua
			}
			default -> {
				return false;
			}
		}
		if (!lugar.equals("horizonte"))
			y = Math.max(y, Eventos.fundoDoMar(m, x, z) + 28);
		Rosto r = new Rosto(TIPO, m);
		r.alvo = j;
		r.lugar = lugar;
		r.numero = Eventos.dados(j.server).numero;
		r.fim = lugar.equals("base") ? 1800 : 1200;                            // no maximo 1 minuto e meio
		r.setPos(x, y, z);
		m.addFreshEntity(r);
		Vec3 lado = r.position().subtract(j.getEyePosition()).normalize().scale(20);
		m.playSound(null, j.getX() + lado.x, j.getEyeY() + lado.y, j.getZ() + lado.z, SaltoDoLeviata.som("rosto_presenca"), SoundSource.AMBIENT, 2, 1);
		return true;
	}

	private void sumir(boolean rapido) {
		entityData.set(RAPIDO, rapido);
		entityData.set(SUMINDO, true);
		fim = tickCount + (rapido ? 14 : 70);
	}

	@Override
	public void tick() {
		super.tick();
		if (level().isClientSide()) {
			noCliente();
			return;
		}
		if (alvo == null || alvo.hasDisconnected() || alvo.isRemoved() || alvo.level() != level()) {
			discard();
			return;
		}
		if (entityData.get(SUMINDO)) {
			if (tickCount >= fim)
				discard();
			return;
		}
		Vec3 olho = alvo.getEyePosition(), reta = position().subtract(olho);
		double d = reta.length();
		boolean olhando = reta.normalize().dot(alvo.getLookAngle()) > 0.75;
		if (tickCount > 60 && olhando)
			visto++;
		if (lugar.equals("base")) {
			if (naAgua(alvo))                                                 // caiu na agua: nao tem mais nada la
				sumir(true);
			else if (reta.horizontalDistance() > 60)
				sumir(false);
		} else if (d < (lugar.equals("horizonte") ? 85 : 50))                 // nunca deixa chegar perto
			sumir(true);
		else if (d > 180)
			sumir(false);
		else if (visto > (lugar.equals("horizonte") ? 160 : 90))              // sustenta o olhar um pouco e volta para o escuro
			sumir(false);
		if (!entityData.get(SUMINDO) && (tickCount > fim || Eventos.dados(alvo.server).numero != numero))
			sumir(false);
	}

	private void noCliente() {
		forcaAntes = forca;
		giroAntes.set(giro);
		boolean some = entityData.get(SUMINDO);
		forca = Mth.clamp(forca + (some ? entityData.get(RAPIDO) ? -0.1F : -0.016F : 0.011F), 0, 1);
		if (--pisca < -7)
			pisca = 70 + random.nextInt(160);
		Player j = level().players().stream().filter(Player::isLocalPlayer).findFirst().orElse(null);      // cada um ve o rosto olhando para si
		if (j == null)
			return;
		bocaAntes = boca;                                                      // quanto mais a pessoa encara, mais a boca abre
		boolean encara = position().subtract(j.getEyePosition()).normalize().dot(j.getLookAngle()) > 0.75;
		boca = Mth.clamp(boca + (encara && tickCount > 60 ? 0.013F : -0.006F), 0, 1);
		Vector3f para = j.getEyePosition().subtract(position()).toVector3f().normalize();
		if (!virado) {                                                        // comeca de frente e de pe na vista do jogador
			virado = true;
			Vec3 cima = Math.abs(para.y) > 0.8 ? Vec3.directionFromRotation(0, j.getYRot()) : new Vec3(0, 1, 0);
			Vector3f lado = cima.toVector3f().cross(para).normalize();             // x = lado, y = cima, z = frente
			giro.setFromNormalized(new org.joml.Matrix3f(lado, new Vector3f(para).cross(lado), para));
			giroAntes.set(giro);
			return;
		}
		Vector3f agora = giro.transform(new Vector3f(0, 0, 1));
		Quaternionf falta = new Quaternionf().rotationTo(agora, para);
		giro.premul(new Quaternionf().slerp(falta, 0.045F)).normalize();       // a cabeca vem devagar; os olhos chegam antes
	}

	@Override
	protected void defineSynchedData(SynchedEntityData.Builder b) {
		b.define(SUMINDO, false);
		b.define(RAPIDO, false);
	}

	@Override
	protected void readAdditionalSaveData(CompoundTag t) {
	}

	@Override
	protected void addAdditionalSaveData(CompoundTag t) {
	}

	@Override
	public boolean shouldRenderAtSqrDistance(double d) {
		return d < 240 * 240;
	}

	@Override
	public boolean isPickable() {
		return false;
	}

	@Override
	public boolean isInWater() {
		return false;
	}

	@Override
	public EntityDimensions getDimensions(net.minecraft.world.entity.Pose p) {
		return EntityDimensions.fixed(1, 1);
	}
}