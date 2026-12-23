package net.mcreator.talassofobiateste.mecanica;

import net.minecraft.world.phys.Vec3;
import net.minecraft.sounds.SoundEvent;
import net.mcreator.talassofobiateste.entity.LeviatanEntity;
import net.minecraft.client.Minecraft;
import net.minecraft.client.resources.sounds.AbstractTickableSoundInstance;
import net.minecraft.client.resources.sounds.SimpleSoundInstance;
import net.minecraft.client.resources.sounds.SoundInstance;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.sounds.SoundSource;
import net.minecraft.util.Mth;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.dimension.DimensionType;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.ClientTickEvent;

/** Debaixo d'agua: zumbido do abismo e, de tempos em tempos, algo enorme a espreita. Quanto mais fundo, mais perto e mais vezes. */
@EventBusSubscriber(Dist.CLIENT)
public class SonsDoMar {
	private static final ResourceKey<DimensionType> MAR = ResourceKey.create(Registries.DIMENSION_TYPE, ResourceLocation.parse("talassofobia_teste:mar"));
	private static Zumbido zumbido;
	private static int falta = 300;

	/** 0 = fora d'agua; de 0.01 na superficie a 1 em 200 blocos de fundo */
	private static float fundo() {
		var j = Minecraft.getInstance().player;
		if (j == null || !j.isEyeInFluidType(net.neoforged.neoforge.common.NeoForgeMod.WATER_TYPE.value()) || !j.level().dimensionTypeRegistration().is(MAR))
			return 0;
		return Mth.clamp((float) (SaltoDoLeviata.SUPERFICIE - j.getEyeY()) / 200, 0.01F, 1);
	}

	private static Canto canto;

	@SubscribeEvent
	public static void aCadaTick(ClientTickEvent.Post event) {
		Minecraft mc = Minecraft.getInstance();
		if (mc.level != null && mc.player != null && mc.player.tickCount % 10 == 0 && (canto == null || canto.isStopped() || !mc.getSoundManager().isActive(canto)))
			for (var e : mc.level.entitiesForRendering())
				if (e instanceof LeviatanEntity l && Canto.passando(l)) {
					mc.getSoundManager().play(canto = new Canto(l));
					break;
				}
		float f = mc.isPaused() ? 0 : fundo();
		if (f == 0)
			return;
		if (mc.player.tickCount % 40 == 0 && (zumbido == null || zumbido.isStopped() || !mc.getSoundManager().isActive(zumbido)))
			mc.getSoundManager().play(zumbido = new Zumbido());
		if (--falta > 0)
			return;
		RandomSource r = mc.player.getRandom();
		falta = (int) Mth.lerp(f, 1500, 700) + r.nextInt(900);                 // de 75 a 120 s em cima; de 35 a 80 s no fundo
		double a = Math.toRadians(mc.player.getYRot() + 90 + 180 + r.nextInt(200) - 100), d = Mth.lerp(f, 44, 24);      // quase sempre pelas costas
		mc.getSoundManager().play(new SimpleSoundInstance(SaltoDoLeviata.som("espreita"), SoundSource.AMBIENT, 4, 0.85F + r.nextFloat() * 0.25F, r,
				mc.player.getX() + Math.cos(a) * d, mc.player.getY() - r.nextInt(18), mc.player.getZ() + Math.sin(a) * d));
	}

	/** o canto do Leviata, sem parar do comeco ao fim da passagem: aumenta quando ele chega perto e some aos poucos quando ele vai embora */
	private static class Canto extends AbstractTickableSoundInstance {
		private final LeviatanEntity ele;

		Canto(LeviatanEntity ele) {
			super(SoundEvent.createVariableRangeEvent(ResourceLocation.fromNamespaceAndPath("talassofobia_mundo", "leviatan_nadando")), SoundSource.HOSTILE, SoundInstance.createUnseededRandom());
			this.ele = ele;
			looping = true;
			delay = 0;
			attenuation = SoundInstance.Attenuation.NONE;                            // o volume pela distancia e feito aqui: ele tem 2000 blocos
			volume = 0.01F;
			tick();
		}

		static boolean passando(LeviatanEntity l) {
			return !l.isRemoved() && Gigante.tem(l) && (l.getEntityData().get(LeviatanEntity.DATA_saltando) ? EfeitosDoSalto.canta(l) : l.getEntityData().get(LeviatanEntity.DATA_nadando));
		}

		@Override
		public boolean canStartSilent() {
			return true;
		}

		@Override
		public void tick() {
			var j = Minecraft.getInstance().player;
			float alvo = 0;
			boolean salta = ele.getEntityData().get(LeviatanEntity.DATA_saltando);
			if (j != null && salta && passando(ele)) {                               // no ar ele canta alto, e o som acompanha a cabeca
				Vec3 olho = Minecraft.getInstance().gameRenderer.getMainCamera().getPosition(), p = olho.add(EfeitosDoSalto.cabeca(ele, 0).subtract(olho).normalize().scale(6));
				alvo = 0.9F;
				x = p.x;
				y = p.y;
				z = p.z;
			} else if (j != null && passando(ele)) {
				var d = Gigante.MEDIDAS.get("leviata");
				Vec3 olho = j.getEyePosition(), meio = Gigante.corpo(ele, 0).add(0, (d.baixo() + d.cima()) / 2 * d.blocos(), 0), tras = Vec3.directionFromRotation(0, ele.getYRot()).scale(-1);
				double onde = Mth.clamp(olho.subtract(meio).dot(tras), -d.frente() * d.blocos(), d.tras() * d.blocos());
				Vec3 rumo = meio.add(tras.scale(onde)).subtract(olho);                  // o ponto do corpo mais perto de quem ouve
				alvo = (float) Mth.clamp(1.15 - rumo.length() / 420, 0.12, 1) * (j.isUnderWater() ? 1 : 0.6F);
				Vec3 p = olho.add(rumo.normalize().scale(6));
				x = p.x;
				y = p.y;
				z = p.z;
			}
			volume += Mth.clamp(alvo - volume, -0.012F, salta ? 0.03F : 0.012F);                       // muda devagar: nunca corta de uma vez
			if (alvo == 0 && volume <= 0.012F)
				stop();
		}
	}

	private static class Zumbido extends AbstractTickableSoundInstance {
		Zumbido() {
			super(SaltoDoLeviata.som("abismo_fundo"), SoundSource.AMBIENT, SoundInstance.createUnseededRandom());
			looping = true;
			delay = 0;
			relative = true;
			attenuation = SoundInstance.Attenuation.NONE;
			volume = 0.01F;
		}

		@Override
		public boolean canStartSilent() {
			return true;
		}

		@Override
		public void tick() {
			float f = fundo(), alvo = f == 0 ? 0 : 0.18F + 0.62F * f;
			volume += Mth.clamp(alvo - volume, -0.03F, 0.006F);
			if (f == 0 && volume <= 0.01F)
				stop();
		}
	}
}