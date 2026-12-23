import java.io.*;
import java.lang.reflect.*;
import java.util.*;
import java.util.regex.Pattern;
import net.mcreator.element.*;
import net.mcreator.element.parts.*;
import net.mcreator.element.parts.procedure.*;
import net.mcreator.element.types.*;
import net.mcreator.generator.*;
import net.mcreator.workspace.Workspace;
import net.mcreator.workspace.elements.ModElement;

/** Usa o proprio MCreator, sem janela, para gravar elementos num projeto e gerar o codigo. */
public class GerarMod {
	static void passo(String s) { System.out.println(">> " + s); }

	public static void main(String[] a) {
		try { roda(a); } catch (Throwable t) { t.printStackTrace(); System.exit(1); }
	}

	static void roda(String[] a) throws Exception {
		System.setProperty("java.awt.headless", "true");
		System.setProperty("jdk.xml.maxElementDepth", "0");
		net.mcreator.util.TerribleModuleHacks.openAllFor(ClassLoader.getSystemClassLoader().getUnnamedModule());
		net.mcreator.util.TerribleModuleHacks.openMCreatorRequirements();
		net.mcreator.util.UTF8Forcer.forceGlobalUTF8();
		Properties p = new Properties();
		p.load(net.mcreator.Launcher.class.getResourceAsStream("/mcreator.conf"));
		net.mcreator.Launcher.version = new net.mcreator.util.MCreatorVersionNumber(p);
		net.mcreator.preferences.PreferencesManager.init();
		net.mcreator.plugin.PluginLoader.initInstance();
		net.mcreator.preferences.PreferencesManager.initNonCore();
		try { net.mcreator.ui.laf.themes.ThemeManager.loadThemes(); } catch (Throwable t) { passo("temas: " + t); }
		net.mcreator.ui.init.L10N.initTranslations();
		net.mcreator.ui.init.UIRES.preloadImages();
		net.mcreator.ui.init.BlockItemIcons.init();
		net.mcreator.minecraft.DataListLoader.preloadCache();
		net.mcreator.plugin.modapis.ModAPIManager.initAPIs();
		net.mcreator.workspace.elements.VariableTypeLoader.loadVariableTypes();
		net.mcreator.blockly.data.BlocklyLoader.init();
		net.mcreator.ui.init.EntityAnimationsLoader.init();
		net.mcreator.element.ModElementTypeLoader.loadModElements();
		Generator.GENERATOR_CACHE.put("neoforge-1.21.1", new GeneratorConfiguration("neoforge-1.21.1"));
		passo("MCreator carregado");

		Workspace w = Workspace.readFromFSUnsafe(new File(a[0]), Generator.GENERATOR_CACHE.get("neoforge-1.21.1"));
		passo("projeto aberto: " + w);
		passo("pastas: " + w.getFolderManager().getModelsDir() + " | " + w.getFolderManager().getModelAnimationsDir() + " | " + w.getFolderManager().getStructuresDir());
		w.getGenerator().loadOrCreateGradleCaches();
		passo("modelos: " + net.mcreator.workspace.resources.Model.getJavaModels(w));
		for (var x : net.mcreator.workspace.resources.Animation.getAnimations(w)) passo("animacao: " + x.getName() + " " + x.getSubanimations());

		w.getGenerator().generateBase(true);
		w.getGenerator().refreshWorkspaceSourceInfo();
		// args: nome;rotulo;modelo;textura;animacao;escala;largura;altura
		for (int i = 1; i < a.length; i++) {
			String[] q = a[i].split(";");
			if (q[0].equals("SOM")) {                        // SOM;nome;categoria;legenda;arquivo,arquivo
				// nunca usar removeSoundElement: ele apaga os .ogg da pasta sounds
				boolean ja = false;
				for (var x : w.getSoundElements()) if (x.getName().equals(q[1])) { x.setFiles(new ArrayList<>(List.of(q[4].split(",")))); x.setCategory(q[2]); x.setSubtitle(q[3]); ja = true; }
				if (!ja) w.addSoundElement(new net.mcreator.workspace.elements.SoundElement(q[1], new ArrayList<>(List.of(q[4].split(","))), q[2], q[3]));
				continue;
			}
			ModElement velho = w.getModElementByName(q[0]);
			if (velho != null) w.removeModElement(velho);
			if (q[1].equals("ESTRUTURA")) {                  // nome;ESTRUTURA;arquivo;espacamento;separacao
				ModElement ms = new ModElement(w, q[0], ModElementType.STRUCTURE);
				Structure r = new Structure(ms);
				r.structure = q[2]; r.projection = "rigid"; r.spacing = Integer.parseInt(q[3]); r.separation = Integer.parseInt(q[4]);
				r.surfaceDetectionType = "OCEAN_FLOOR_WG"; r.terrainAdaptation = "none"; r.generationStep = new GenerationStep(w, "SURFACE_STRUCTURES");
				r.useStartHeight = false; r.startHeightProviderType = "UNIFORM"; r.size = 1; r.maxDistanceFromCenter = 64;
				r.restrictionBiomes = new ArrayList<>();
				r.restrictionBiomes.add(new BiomeEntry(w, "#talassofobia_teste:mar"));
				preenche(w, r);
				w.addModElement(ms);
				w.getModElementManager().storeModElement(r);
				passo("estrutura " + q[0] + ": gerou=" + w.getGenerator().generateElement(r) + " arquivos=" + ms.getAssociatedFiles().size());
				continue;
			}
			ModElement me = new ModElement(w, q[0], ModElementType.LIVINGENTITY);
			LivingEntity e = new LivingEntity(me);     // extras: morte;chao
			preenche(w, e);
			e.mobName = q[1]; e.mobLabel = "";
			e.mobModelName = q[2]; e.mobModelTexture = q[3];
			LivingEntity.AnimationEntry an = new LivingEntity.AnimationEntry();
			an.animation = new net.mcreator.element.parts.Animation(w, "CUSTOM:" + q[4]);
			an.speed = 1; an.amplitude = 1; an.walking = false;
			e.animations = new ArrayList<>(List.of(an));
			for (var x : w.getSoundElements()) {
				Sound so = new Sound(w, "CUSTOM:" + x.getName());
				if (x.getName().equals(me.getRegistryName() + "_vivo")) e.livingSound = so;
				if (x.getName().equals(me.getRegistryName() + "_ferido")) e.hurtSound = so;
				if (x.getName().equals(me.getRegistryName() + "_morte")) e.deathSound = so;
			}
			if (q.length > 8 && q[8].equals("salto")) {      // Leviata: usa a animacao "salto" (classe SaltoDoLeviata)
				e.entityDataEntries = new ArrayList<>();
				e.entityDataEntries.add(new net.mcreator.ui.minecraft.states.PropertyDataWithValue<>(new net.mcreator.ui.minecraft.states.PropertyData.LogicType("nadando"), true));
				e.entityDataEntries.add(new net.mcreator.ui.minecraft.states.PropertyDataWithValue<>(new net.mcreator.ui.minecraft.states.PropertyData.LogicType("saltando"), false));
				an.syncedDataCondition = "nadando";
				LivingEntity.AnimationEntry sa = new LivingEntity.AnimationEntry();
				sa.animation = new net.mcreator.element.parts.Animation(w, "CUSTOM:" + q[4].substring(0, q[4].indexOf('.')) + ".salto");
				an.speed = 0.45; sa.speed = 0.5; sa.amplitude = 1; sa.walking = false; sa.syncedDataCondition = "saltando";
				e.animations.add(sa);
			}
			boolean chao = q.length > 9 && q[9].equals("chao");
			if (q.length > 8 && q[8].equals("morte")) {      // usa a animacao "morte" (classe MorteLonga)
				e.entityDataEntries = new ArrayList<>();
				e.entityDataEntries.add(new net.mcreator.ui.minecraft.states.PropertyDataWithValue<>(new net.mcreator.ui.minecraft.states.PropertyData.LogicType("viva"), true));
				e.entityDataEntries.add(new net.mcreator.ui.minecraft.states.PropertyDataWithValue<>(new net.mcreator.ui.minecraft.states.PropertyData.LogicType("morrendo"), false));
				an.syncedDataCondition = "viva";
				LivingEntity.AnimationEntry mo = new LivingEntity.AnimationEntry();
				mo.animation = new net.mcreator.element.parts.Animation(w, "CUSTOM:" + q[4].substring(0, q[4].indexOf('.')) + ".morte");
				mo.speed = 1; mo.amplitude = 1; mo.walking = false; mo.syncedDataCondition = "morrendo";
				e.animations.add(mo);
			}
			e.visualScale = new NumberProcedure(null, Double.parseDouble(q[5]));
			e.modelWidth = Double.parseDouble(q[6]); e.modelHeight = Double.parseDouble(q[7]);
			e.boundingBoxScale = new NumberProcedure(null, 1);
			e.breatheUnderwater = new LogicProcedure(null, true);
			e.pushedByFluids = new LogicProcedure(null, false);
			e.hasSpawnEgg = true; e.spawnEggBaseColor = new java.awt.Color(150, 60, 110); e.spawnEggDotColor = new java.awt.Color(150, 230, 240);
			e.mobBehaviourType = "Creature"; e.mobCreatureType = "WATER"; e.aiBase = "(none)";
			e.waterMob = !chao; e.hasAI = true; e.health = 60; e.movementSpeed = 0.4; e.attackStrength = 3;
			e.trackingRange = 256; e.followRange = 32; e.xpAmount = 0; e.stepHeight = 0.6; e.modelShadowSize = 0;
			e.immuneToDrowning = true; e.doesDespawnWhenIdle = false; e.spawnThisMob = false;
			e.spawningProbability = 20; e.minNumberOfMobsPerGroup = 1; e.maxNumberOfMobsPerGroup = 1;
			e.mobSpawningType = new MobSpawnType(w, "waterCreature");
			e.bossBarColor = "PINK"; e.bossBarType = "PROGRESS"; e.guiBoundTo = null; e.inventorySize = 9; e.inventoryStackSize = 64;
			e.rangedItemType = "Default item"; e.rangedAttackInterval = 20; e.rangedAttackRadius = 10; e.raidSpawnsCount = new int[] { 4, 3, 3, 4, 4, 4, 2 };
			e.aixml = "<xml xmlns=\"https://developers.google.com/blockly/xml\"><block type=\"aitasks_container\" deletable=\"false\" x=\"40\" y=\"40\"><next>"
					+ "<block type=\"swim\"><field name=\"speed\">1</field><field name=\"condition\">null,null</field></block></next></block></xml>";
			w.addModElement(me);
			w.getModElementManager().storeModElement(e);
			passo("elemento " + q[0] + ": gerou=" + w.getGenerator().generateElement(e) + " arquivos=" + me.getAssociatedFiles().size());
		}
		w.getGenerator().generateBase(true);
		w.getGenerator().runResourceSetupTasks();
		w.markDirty();
		w.getFileManager().saveWorkspaceDirectlyAndWait();
		passo("base gerada e projeto salvo");
		System.exit(0);
	}

	/** Troca todo campo vazio por um valor neutro, como faz a tela do MCreator. */
	static void preenche(Workspace w, GeneratableElement e) throws Exception {
		for (Field f : e.getClass().getFields()) {
			if (Modifier.isStatic(f.getModifiers()) || f.get(e) != null) continue;
			Class<?> t = f.getType();
			if (t == MItemBlock.class) f.set(e, new MItemBlock(w, ""));
			else if (t == Sound.class) f.set(e, new Sound(w, ""));
			else if (t == List.class) f.set(e, new ArrayList<>());
			else if (t == TextureHolder.class) f.set(e, new TextureHolder(w, ""));
			else if (t == String.class) f.set(e, "");
			else if (t == LogicProcedure.class) f.set(e, new LogicProcedure(null, false));
			else if (t == NumberProcedure.class) f.set(e, new NumberProcedure(null, f.getName().equals("vibrationSensitivityRadius") ? 16 : 1));
		}
	}
}
