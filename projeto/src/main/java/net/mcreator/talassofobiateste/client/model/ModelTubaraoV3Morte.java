package net.mcreator.talassofobiateste.client.model;

import net.minecraft.world.entity.Entity;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.client.model.geom.builders.PartDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.CubeDeformation;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.model.EntityModel;

import java.util.Map;
import java.util.HashMap;

import com.mojang.blaze3d.vertex.VertexConsumer;
import com.mojang.blaze3d.vertex.PoseStack;

// Gerado de tubarao_v3_morte.bbmodel por exportar_java.py
public class ModelTubaraoV3Morte<T extends Entity> extends EntityModel<T> {
	public static final ModelLayerLocation LAYER_LOCATION = new ModelLayerLocation(ResourceLocation.fromNamespaceAndPath("talassofobia_teste", "model_tubarao_v_3_morte"), "main");
	public final ModelPart tubarao;

	public ModelTubaraoV3Morte(ModelPart root) {
		this.tubarao = root.getChild("tubarao");
	}

	public static LayerDefinition createBodyLayer() {
		MeshDefinition meshdefinition = new MeshDefinition();
		Map<String, PartDefinition> p = new HashMap<>();
		p.put("", meshdefinition.getRoot());
		parte0(p);
		parte1(p);
		parte2(p);
		parte3(p);
		parte4(p);
		parte5(p);
		parte6(p);
		parte7(p);
		parte8(p);
		parte9(p);
		parte10(p);
		parte11(p);
		parte12(p);
		parte13(p);
		parte14(p);
		parte15(p);
		parte16(p);
		parte17(p);
		parte18(p);
		parte19(p);
		parte20(p);
		parte21(p);
		parte22(p);
		parte23(p);
		parte24(p);
		parte25(p);
		parte26(p);
		parte27(p);
		parte28(p);
		return LayerDefinition.create(meshdefinition, 1024, 448);
	}

	private static void osso(Map<String, PartDefinition> p, String pai, String nome, CubeListBuilder cubos, PartPose pose) {
		p.put(nome, p.get(pai).addOrReplaceChild(nome, cubos, pose));
	}

	private static void parte0(Map<String, PartDefinition> p) {
		osso(p, "", "tubarao", CubeListBuilder.create(), PartPose.offset(0.0F, -10.0F, 20.0F));
		osso(p, "tubarao", "cabeca", CubeListBuilder.create().texOffs(0, 0).addBox(-17.0F, -13.0F, 1.0F, 34.0F, 30.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 0.0F, -28.0F));
		osso(p, "cabeca", "cabeca_r1", CubeListBuilder.create().texOffs(428, 166).addBox(-3.5F, 0.0F, -6.0F, 7.0F, 1.0F, 12.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-18.1876F, 3.0389F, -3.25F, 3.0795F, 0.0F, 1.4284F));
		osso(p, "cabeca", "cabeca_r2", CubeListBuilder.create().texOffs(268, 166).addBox(-4.0F, 0.0F, -6.0F, 8.0F, 1.0F, 12.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-18.136F, -2.8748F, -3.25F, 3.0671F, 0.0F, 1.7307F));
		osso(p, "cabeca", "cabeca_r3", CubeListBuilder.create().texOffs(308, 166).addBox(-4.0F, 0.0F, -6.0F, 8.0F, 1.0F, 12.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-16.3293F, -8.486F, -3.25F, 3.0437F, 0.0F, 2.0349F));
		osso(p, "cabeca", "cabeca_r4", CubeListBuilder.create().texOffs(846, 137).addBox(-4.0F, 0.0F, -6.5F, 8.0F, 1.0F, 13.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-12.9423F, -13.2516F, -3.25F, 3.0146F, 0.0F, 2.344F));
		osso(p, "cabeca", "cabeca_r5", CubeListBuilder.create().texOffs(80, 152).addBox(-3.5F, 0.0F, -6.5F, 7.0F, 1.0F, 13.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-8.3028F, -16.7105F, -3.25F, 2.988F, 0.0F, 2.6595F));
		osso(p, "cabeca", "cabeca_r6", CubeListBuilder.create().texOffs(120, 152).addBox(-3.5F, 0.0F, -6.5F, 7.0F, 1.0F, 13.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.8599F, -18.5279F, -3.25F, 2.972F, 0.0F, 2.9802F));
		osso(p, "cabeca", "cabeca_r7", CubeListBuilder.create().texOffs(160, 152).addBox(-3.5F, 0.0F, -6.5F, 7.0F, 1.0F, 13.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.8599F, -18.5279F, -3.25F, 2.972F, 0.0F, -2.9802F));
		osso(p, "cabeca", "cabeca_r8", CubeListBuilder.create().texOffs(200, 152).addBox(-3.5F, 0.0F, -6.5F, 7.0F, 1.0F, 13.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(8.3028F, -16.7105F, -3.25F, 2.988F, 0.0F, -2.6595F));
		osso(p, "cabeca", "cabeca_r9", CubeListBuilder.create().texOffs(888, 137).addBox(-4.0F, 0.0F, -6.5F, 8.0F, 1.0F, 13.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(12.9423F, -13.2516F, -3.25F, 3.0146F, 0.0F, -2.344F));
		osso(p, "cabeca", "cabeca_r10", CubeListBuilder.create().texOffs(348, 166).addBox(-4.0F, 0.0F, -6.0F, 8.0F, 1.0F, 12.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(16.3293F, -8.486F, -3.25F, 3.0437F, 0.0F, -2.0349F));
		osso(p, "cabeca", "cabeca_r11", CubeListBuilder.create().texOffs(388, 166).addBox(-4.0F, 0.0F, -6.0F, 8.0F, 1.0F, 12.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(18.136F, -2.8748F, -3.25F, 3.0671F, 0.0F, -1.7307F));
		osso(p, "cabeca", "cabeca_r12", CubeListBuilder.create().texOffs(466, 166).addBox(-3.5F, 0.0F, -6.0F, 7.0F, 1.0F, 12.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(18.1876F, 3.0389F, -3.25F, 3.0795F, 0.0F, -1.4284F));
		osso(p, "cabeca", "cabeca_r13", CubeListBuilder.create().texOffs(248, 286).addBox(-3.5F, 0.0F, -5.0F, 7.0F, 1.0F, 10.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-17.3766F, 3.2555F, -13.5F, 3.0499F, 0.0F, 1.4241F));
		osso(p, "cabeca", "cabeca_r14", CubeListBuilder.create().texOffs(282, 286).addBox(-3.5F, 0.0F, -5.0F, 7.0F, 1.0F, 10.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-17.3273F, -2.2257F, -13.5F, 3.0368F, 0.0F, 1.7355F));
		osso(p, "cabeca", "cabeca_r15", CubeListBuilder.create().texOffs(316, 286).addBox(-3.5F, 0.0F, -5.0F, 7.0F, 1.0F, 10.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-15.6011F, -7.4265F, -13.5F, 3.017F, 0.0F, 2.0471F));
		osso(p, "cabeca", "cabeca_r16", CubeListBuilder.create().texOffs(350, 286).addBox(-3.5F, 0.0F, -5.0F, 7.0F, 1.0F, 10.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-12.3652F, -11.8436F, -13.5F, 2.9947F, 0.0F, 2.3592F));
		osso(p, "cabeca", "cabeca_r17", CubeListBuilder.create().texOffs(384, 286).addBox(-3.5F, 0.0F, -5.0F, 7.0F, 1.0F, 10.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-7.9326F, -15.0495F, -13.5F, 2.9754F, 0.0F, 2.6718F));
		osso(p, "cabeca", "cabeca_r18", CubeListBuilder.create().texOffs(418, 286).addBox(-3.5F, 0.0F, -5.0F, 7.0F, 1.0F, 10.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.7323F, -16.7339F, -13.5F, 2.9642F, 0.0F, 2.9849F));
		osso(p, "cabeca", "cabeca_r19", CubeListBuilder.create().texOffs(452, 286).addBox(-3.5F, 0.0F, -5.0F, 7.0F, 1.0F, 10.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.7323F, -16.7339F, -13.5F, 2.9642F, 0.0F, -2.9849F));
		osso(p, "cabeca", "cabeca_r20", CubeListBuilder.create().texOffs(486, 286).addBox(-3.5F, 0.0F, -5.0F, 7.0F, 1.0F, 10.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(7.9326F, -15.0495F, -13.5F, 2.9754F, 0.0F, -2.6718F));
		osso(p, "cabeca", "cabeca_r21", CubeListBuilder.create().texOffs(520, 286).addBox(-3.5F, 0.0F, -5.0F, 7.0F, 1.0F, 10.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(12.3652F, -11.8436F, -13.5F, 2.9947F, 0.0F, -2.3592F));
		osso(p, "cabeca", "cabeca_r22", CubeListBuilder.create().texOffs(554, 286).addBox(-3.5F, 0.0F, -5.0F, 7.0F, 1.0F, 10.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(15.6011F, -7.4265F, -13.5F, 3.017F, 0.0F, -2.0471F));
		osso(p, "cabeca", "cabeca_r23", CubeListBuilder.create().texOffs(588, 286).addBox(-3.5F, 0.0F, -5.0F, 7.0F, 1.0F, 10.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(17.3273F, -2.2257F, -13.5F, 3.0368F, 0.0F, -1.7355F));
		osso(p, "cabeca", "cabeca_r24", CubeListBuilder.create().texOffs(622, 286).addBox(-3.5F, 0.0F, -5.0F, 7.0F, 1.0F, 10.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(17.3766F, 3.2555F, -13.5F, 3.0499F, 0.0F, -1.4241F));
		osso(p, "cabeca", "cabeca_r25", CubeListBuilder.create().texOffs(656, 286).addBox(-3.5F, 0.0F, -5.0F, 7.0F, 1.0F, 10.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-16.2422F, 3.4863F, -22.5F, 2.993F, 0.0F, 1.4211F));
		osso(p, "cabeca", "cabeca_r26", CubeListBuilder.create().texOffs(690, 286).addBox(-3.5F, 0.0F, -5.0F, 7.0F, 1.0F, 10.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-16.1961F, -1.5339F, -22.5F, 2.975F, 0.0F, 1.7388F));
		osso(p, "cabeca", "cabeca_r27", CubeListBuilder.create().texOffs(724, 286).addBox(-3.5F, 0.0F, -5.0F, 7.0F, 1.0F, 10.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-14.5827F, -6.2973F, -22.5F, 2.9524F, 0.0F, 2.0554F));
		osso(p, "cabeca", "cabeca_r28", CubeListBuilder.create().texOffs(758, 286).addBox(-3.5F, 0.0F, -5.0F, 7.0F, 1.0F, 10.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-11.558F, -10.3429F, -22.5F, 2.9293F, 0.0F, 2.3693F));
		osso(p, "cabeca", "cabeca_r29", CubeListBuilder.create().texOffs(792, 286).addBox(-3.5F, 0.0F, -5.0F, 7.0F, 1.0F, 10.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-7.4148F, -13.2791F, -22.5F, 2.9104F, 0.0F, 2.68F));
		osso(p, "cabeca", "cabeca_r30", CubeListBuilder.create().texOffs(676, 297).addBox(-3.0F, 0.0F, -5.0F, 6.0F, 1.0F, 10.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.554F, -14.8219F, -22.5F, 2.8998F, 0.0F, 2.988F));
		osso(p, "cabeca", "cabeca_r31", CubeListBuilder.create().texOffs(708, 297).addBox(-3.0F, 0.0F, -5.0F, 6.0F, 1.0F, 10.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.554F, -14.8219F, -22.5F, 2.8998F, 0.0F, -2.988F));
		osso(p, "cabeca", "cabeca_r32", CubeListBuilder.create().texOffs(826, 286).addBox(-3.5F, 0.0F, -5.0F, 7.0F, 1.0F, 10.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(7.4148F, -13.2791F, -22.5F, 2.9104F, 0.0F, -2.68F));
		osso(p, "cabeca", "cabeca_r33", CubeListBuilder.create().texOffs(860, 286).addBox(-3.5F, 0.0F, -5.0F, 7.0F, 1.0F, 10.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(11.558F, -10.3429F, -22.5F, 2.9293F, 0.0F, -2.3693F));
		osso(p, "cabeca", "cabeca_r34", CubeListBuilder.create().texOffs(894, 286).addBox(-3.5F, 0.0F, -5.0F, 7.0F, 1.0F, 10.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(14.5827F, -6.2973F, -22.5F, 2.9524F, 0.0F, -2.0554F));
		osso(p, "cabeca", "cabeca_r35", CubeListBuilder.create().texOffs(928, 286).addBox(-3.5F, 0.0F, -5.0F, 7.0F, 1.0F, 10.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(16.1961F, -1.5339F, -22.5F, 2.975F, 0.0F, -1.7388F));
		osso(p, "cabeca", "cabeca_r36", CubeListBuilder.create().texOffs(962, 286).addBox(-3.5F, 0.0F, -5.0F, 7.0F, 1.0F, 10.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(16.2422F, 3.4863F, -22.5F, 2.993F, 0.0F, -1.4211F));
		osso(p, "cabeca", "cabeca_r37", CubeListBuilder.create().texOffs(220, 330).addBox(-3.0F, 0.0F, -4.5F, 6.0F, 1.0F, 9.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-14.2195F, 3.8029F, -31.0F, 2.8321F, 0.0F, 1.4209F));
		osso(p, "cabeca", "cabeca_r38", CubeListBuilder.create().texOffs(250, 330).addBox(-3.0F, 0.0F, -4.5F, 6.0F, 1.0F, 9.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-14.1792F, -0.5851F, -31.0F, 2.807F, 0.0F, 1.7391F));
	}

	private static void parte1(Map<String, PartDefinition> p) {
		osso(p, "cabeca", "cabeca_r39", CubeListBuilder.create().texOffs(280, 330).addBox(-3.0F, 0.0F, -4.5F, 6.0F, 1.0F, 9.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-12.7666F, -4.7486F, -31.0F, 2.7901F, 0.0F, 2.0561F));
		osso(p, "cabeca", "cabeca_r40", CubeListBuilder.create().texOffs(310, 330).addBox(-3.0F, 0.0F, -4.5F, 6.0F, 1.0F, 9.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-10.1186F, -8.2847F, -31.0F, 2.7809F, 0.0F, 2.3701F));
		osso(p, "cabeca", "cabeca_r41", CubeListBuilder.create().texOffs(340, 330).addBox(-3.0F, 0.0F, -4.5F, 6.0F, 1.0F, 9.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-6.4914F, -10.8512F, -31.0F, 2.7772F, 0.0F, 2.6806F));
		osso(p, "cabeca", "cabeca_r42", CubeListBuilder.create().texOffs(370, 330).addBox(-3.0F, 0.0F, -4.5F, 6.0F, 1.0F, 9.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.2359F, -12.1997F, -31.0F, 2.7762F, 0.0F, 2.9883F));
		osso(p, "cabeca", "cabeca_r43", CubeListBuilder.create().texOffs(400, 330).addBox(-3.0F, 0.0F, -4.5F, 6.0F, 1.0F, 9.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.2359F, -12.1997F, -31.0F, 2.7762F, 0.0F, -2.9883F));
		osso(p, "cabeca", "cabeca_r44", CubeListBuilder.create().texOffs(430, 330).addBox(-3.0F, 0.0F, -4.5F, 6.0F, 1.0F, 9.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(6.4914F, -10.8512F, -31.0F, 2.7772F, 0.0F, -2.6806F));
		osso(p, "cabeca", "cabeca_r45", CubeListBuilder.create().texOffs(460, 330).addBox(-3.0F, 0.0F, -4.5F, 6.0F, 1.0F, 9.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(10.1186F, -8.2847F, -31.0F, 2.7809F, 0.0F, -2.3701F));
		osso(p, "cabeca", "cabeca_r46", CubeListBuilder.create().texOffs(490, 330).addBox(-3.0F, 0.0F, -4.5F, 6.0F, 1.0F, 9.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(12.7666F, -4.7486F, -31.0F, 2.7901F, 0.0F, -2.0561F));
		osso(p, "cabeca", "cabeca_r47", CubeListBuilder.create().texOffs(520, 330).addBox(-3.0F, 0.0F, -4.5F, 6.0F, 1.0F, 9.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(14.1792F, -0.5851F, -31.0F, 2.807F, 0.0F, -1.7391F));
		osso(p, "cabeca", "cabeca_r48", CubeListBuilder.create().texOffs(550, 330).addBox(-3.0F, 0.0F, -4.5F, 6.0F, 1.0F, 9.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(14.2195F, 3.8029F, -31.0F, 2.8321F, 0.0F, -1.4209F));
		osso(p, "cabeca", "cabeca_r49", CubeListBuilder.create().texOffs(940, 380).addBox(-2.5F, 0.0F, -2.0F, 5.0F, 1.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-12.1167F, 3.699F, -36.5F, 2.6435F, 0.0F, 1.4211F));
		osso(p, "cabeca", "cabeca_r50", CubeListBuilder.create().texOffs(958, 380).addBox(-2.5F, 0.0F, -2.0F, 5.0F, 1.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-12.0823F, -0.0451F, -36.5F, 2.6689F, 0.0F, 1.7389F));
		osso(p, "cabeca", "cabeca_r51", CubeListBuilder.create().texOffs(976, 380).addBox(-2.5F, 0.0F, -2.0F, 5.0F, 1.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-10.8787F, -3.5976F, -36.5F, 2.6833F, 0.0F, 2.0556F));
		osso(p, "cabeca", "cabeca_r52", CubeListBuilder.create().texOffs(994, 380).addBox(-2.5F, 0.0F, -2.0F, 5.0F, 1.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-8.6222F, -6.6148F, -36.5F, 2.6877F, 0.0F, 2.3695F));
		osso(p, "cabeca", "cabeca_r53", CubeListBuilder.create().texOffs(0, 386).addBox(-2.5F, 0.0F, -2.0F, 5.0F, 1.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-5.5314F, -8.8046F, -36.5F, 2.6864F, 0.0F, 2.6801F));
		osso(p, "cabeca", "cabeca_r54", CubeListBuilder.create().texOffs(18, 386).addBox(-2.5F, 0.0F, -2.0F, 5.0F, 1.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.9053F, -9.9552F, -36.5F, 2.6842F, 0.0F, 2.9881F));
		osso(p, "cabeca", "cabeca_r55", CubeListBuilder.create().texOffs(36, 386).addBox(-2.5F, 0.0F, -2.0F, 5.0F, 1.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.9053F, -9.9552F, -36.5F, 2.6842F, 0.0F, -2.9881F));
		osso(p, "cabeca", "cabeca_r56", CubeListBuilder.create().texOffs(54, 386).addBox(-2.5F, 0.0F, -2.0F, 5.0F, 1.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(5.5314F, -8.8046F, -36.5F, 2.6864F, 0.0F, -2.6801F));
		osso(p, "cabeca", "cabeca_r57", CubeListBuilder.create().texOffs(72, 386).addBox(-2.5F, 0.0F, -2.0F, 5.0F, 1.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(8.6222F, -6.6148F, -36.5F, 2.6877F, 0.0F, -2.3695F));
		osso(p, "cabeca", "cabeca_r58", CubeListBuilder.create().texOffs(90, 386).addBox(-2.5F, 0.0F, -2.0F, 5.0F, 1.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(10.8787F, -3.5976F, -36.5F, 2.6833F, 0.0F, -2.0556F));
		osso(p, "cabeca", "cabeca_r59", CubeListBuilder.create().texOffs(108, 386).addBox(-2.5F, 0.0F, -2.0F, 5.0F, 1.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(12.0823F, -0.0451F, -36.5F, 2.6689F, 0.0F, -1.7389F));
		osso(p, "cabeca", "cabeca_r60", CubeListBuilder.create().texOffs(126, 386).addBox(-2.5F, 0.0F, -2.0F, 5.0F, 1.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(12.1167F, 3.699F, -36.5F, 2.6435F, 0.0F, -1.4211F));
		osso(p, "cabeca", "cabeca_r61", CubeListBuilder.create().texOffs(144, 386).addBox(-2.5F, 0.0F, -2.0F, 5.0F, 1.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-10.5533F, 2.885F, -39.5F, 2.6239F, 0.0F, 1.4146F));
		osso(p, "cabeca", "cabeca_r62", CubeListBuilder.create().texOffs(162, 386).addBox(-2.5F, 0.0F, -2.0F, 5.0F, 1.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-10.5233F, -0.2379F, -39.5F, 2.6858F, 0.0F, 1.7461F));
		osso(p, "cabeca", "cabeca_r63", CubeListBuilder.create().texOffs(180, 386).addBox(-2.5F, 0.0F, -2.0F, 5.0F, 1.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-9.475F, -3.2011F, -39.5F, 2.7144F, 0.0F, 2.0736F));
		osso(p, "cabeca", "cabeca_r64", CubeListBuilder.create().texOffs(198, 386).addBox(-2.5F, 0.0F, -2.0F, 5.0F, 1.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-7.5097F, -5.7178F, -39.5F, 2.7135F, 0.0F, 2.3911F));
		osso(p, "cabeca", "cabeca_r65", CubeListBuilder.create().texOffs(216, 386).addBox(-2.5F, 0.0F, -2.0F, 5.0F, 1.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-4.8177F, -7.5444F, -39.5F, 2.6989F, 0.0F, 2.6971F));
		osso(p, "cabeca", "cabeca_r66", CubeListBuilder.create().texOffs(234, 386).addBox(-2.5F, 0.0F, -2.0F, 5.0F, 1.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.6594F, -8.5041F, -39.5F, 2.6869F, 0.0F, 2.9945F));
		osso(p, "cabeca", "cabeca_r67", CubeListBuilder.create().texOffs(252, 386).addBox(-2.5F, 0.0F, -2.0F, 5.0F, 1.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.6594F, -8.5041F, -39.5F, 2.6869F, 0.0F, -2.9945F));
		osso(p, "cabeca", "cabeca_r68", CubeListBuilder.create().texOffs(270, 386).addBox(-2.5F, 0.0F, -2.0F, 5.0F, 1.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(4.8177F, -7.5444F, -39.5F, 2.6989F, 0.0F, -2.6971F));
		osso(p, "cabeca", "cabeca_r69", CubeListBuilder.create().texOffs(288, 386).addBox(-2.5F, 0.0F, -2.0F, 5.0F, 1.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(7.5097F, -5.7178F, -39.5F, 2.7135F, 0.0F, -2.3911F));
		osso(p, "cabeca", "cabeca_r70", CubeListBuilder.create().texOffs(306, 386).addBox(-2.5F, 0.0F, -2.0F, 5.0F, 1.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(9.475F, -3.2011F, -39.5F, 2.7144F, 0.0F, -2.0736F));
		osso(p, "cabeca", "cabeca_r71", CubeListBuilder.create().texOffs(324, 386).addBox(-2.5F, 0.0F, -2.0F, 5.0F, 1.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(10.5233F, -0.2379F, -39.5F, 2.6858F, 0.0F, -1.7461F));
		osso(p, "cabeca", "cabeca_r72", CubeListBuilder.create().texOffs(342, 386).addBox(-2.5F, 0.0F, -2.0F, 5.0F, 1.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(10.5533F, 2.885F, -39.5F, 2.6239F, 0.0F, -1.4146F));
		osso(p, "cabeca", "cabeca_r73", CubeListBuilder.create().texOffs(632, 386).addBox(-2.0F, 0.0F, -2.0F, 4.0F, 1.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-8.6359F, 1.9109F, -42.15F, 2.3373F, 0.0F, 1.4033F));
		osso(p, "cabeca", "cabeca_r74", CubeListBuilder.create().texOffs(648, 386).addBox(-2.0F, 0.0F, -2.0F, 4.0F, 1.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-8.6114F, -0.4702F, -42.15F, 2.3768F, 0.0F, 1.7587F));
		osso(p, "cabeca", "cabeca_r75", CubeListBuilder.create().texOffs(664, 386).addBox(-2.0F, 0.0F, -2.0F, 4.0F, 1.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-7.7536F, -2.7295F, -42.15F, 2.4035F, 0.0F, 2.104F));
		osso(p, "cabeca", "cabeca_r76", CubeListBuilder.create().texOffs(680, 386).addBox(-2.0F, 0.0F, -2.0F, 4.0F, 1.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-6.1453F, -4.6483F, -42.15F, 2.4149F, 0.0F, 2.4262F));
		osso(p, "cabeca", "cabeca_r77", CubeListBuilder.create().texOffs(696, 386).addBox(-2.0F, 0.0F, -2.0F, 4.0F, 1.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-3.9424F, -6.041F, -42.15F, 2.4161F, 0.0F, 2.7239F));
		osso(p, "cabeca", "cabeca_r78", CubeListBuilder.create().texOffs(712, 386).addBox(-2.0F, 0.0F, -2.0F, 4.0F, 1.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.3579F, -6.7727F, -42.15F, 2.4144F, 0.0F, 3.0044F));
	}

	private static void parte2(Map<String, PartDefinition> p) {
		osso(p, "cabeca", "cabeca_r79", CubeListBuilder.create().texOffs(728, 386).addBox(-2.0F, 0.0F, -2.0F, 4.0F, 1.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.3579F, -6.7727F, -42.15F, 2.4144F, 0.0F, -3.0044F));
		osso(p, "cabeca", "cabeca_r80", CubeListBuilder.create().texOffs(744, 386).addBox(-2.0F, 0.0F, -2.0F, 4.0F, 1.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(3.9424F, -6.041F, -42.15F, 2.4161F, 0.0F, -2.7239F));
		osso(p, "cabeca", "cabeca_r81", CubeListBuilder.create().texOffs(760, 386).addBox(-2.0F, 0.0F, -2.0F, 4.0F, 1.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(6.1453F, -4.6483F, -42.15F, 2.4149F, 0.0F, -2.4262F));
		osso(p, "cabeca", "cabeca_r82", CubeListBuilder.create().texOffs(776, 386).addBox(-2.0F, 0.0F, -2.0F, 4.0F, 1.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(7.7536F, -2.7295F, -42.15F, 2.4035F, 0.0F, -2.104F));
		osso(p, "cabeca", "cabeca_r83", CubeListBuilder.create().texOffs(792, 386).addBox(-2.0F, 0.0F, -2.0F, 4.0F, 1.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(8.6114F, -0.4702F, -42.15F, 2.3768F, 0.0F, -1.7587F));
		osso(p, "cabeca", "cabeca_r84", CubeListBuilder.create().texOffs(808, 386).addBox(-2.0F, 0.0F, -2.0F, 4.0F, 1.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(8.6359F, 1.9109F, -42.15F, 2.3373F, 0.0F, -1.4033F));
		osso(p, "cabeca", "cabeca_r85", CubeListBuilder.create().texOffs(1012, 47).addBox(-1.5F, 0.0F, -1.5F, 3.0F, 1.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-6.7793F, 1.0765F, -44.15F, 2.3994F, 0.0F, 1.3871F));
		osso(p, "cabeca", "cabeca_r86", CubeListBuilder.create().texOffs(1012, 77).addBox(-1.5F, 0.0F, -1.5F, 3.0F, 1.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-6.7601F, -0.6243F, -44.15F, 2.4654F, 0.0F, 1.7768F));
		osso(p, "cabeca", "cabeca_r87", CubeListBuilder.create().texOffs(1012, 380).addBox(-1.5F, 0.0F, -1.5F, 3.0F, 1.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-6.0867F, -2.2382F, -44.15F, 2.5034F, 0.0F, 2.1462F));
		osso(p, "cabeca", "cabeca_r88", CubeListBuilder.create().texOffs(302, 391).addBox(-1.5F, 0.0F, -1.5F, 3.0F, 1.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-4.8242F, -3.6088F, -44.15F, 2.5099F, 0.0F, 2.4726F));
		osso(p, "cabeca", "cabeca_r89", CubeListBuilder.create().texOffs(314, 391).addBox(-1.5F, 0.0F, -1.5F, 3.0F, 1.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-3.0948F, -4.6036F, -44.15F, 2.5002F, 0.0F, 2.7578F));
		osso(p, "cabeca", "cabeca_r90", CubeListBuilder.create().texOffs(326, 391).addBox(-1.5F, 0.0F, -1.5F, 3.0F, 1.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.066F, -5.1263F, -44.15F, 2.4908F, 0.0F, 3.0166F));
		osso(p, "cabeca", "cabeca_r91", CubeListBuilder.create().texOffs(338, 391).addBox(-1.5F, 0.0F, -1.5F, 3.0F, 1.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.066F, -5.1263F, -44.15F, 2.4908F, 0.0F, -3.0166F));
		osso(p, "cabeca", "cabeca_r92", CubeListBuilder.create().texOffs(350, 391).addBox(-1.5F, 0.0F, -1.5F, 3.0F, 1.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(3.0948F, -4.6036F, -44.15F, 2.5002F, 0.0F, -2.7578F));
		osso(p, "cabeca", "cabeca_r93", CubeListBuilder.create().texOffs(362, 391).addBox(-1.5F, 0.0F, -1.5F, 3.0F, 1.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(4.8242F, -3.6088F, -44.15F, 2.5099F, 0.0F, -2.4726F));
		osso(p, "cabeca", "cabeca_r94", CubeListBuilder.create().texOffs(374, 391).addBox(-1.5F, 0.0F, -1.5F, 3.0F, 1.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(6.0867F, -2.2382F, -44.15F, 2.5034F, 0.0F, -2.1462F));
		osso(p, "cabeca", "cabeca_r95", CubeListBuilder.create().texOffs(386, 391).addBox(-1.5F, 0.0F, -1.5F, 3.0F, 1.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(6.7601F, -0.6243F, -44.15F, 2.4654F, 0.0F, -1.7768F));
		osso(p, "cabeca", "cabeca_r96", CubeListBuilder.create().texOffs(398, 391).addBox(-1.5F, 0.0F, -1.5F, 3.0F, 1.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(6.7793F, 1.0765F, -44.15F, 2.3994F, 0.0F, -1.3871F));
		osso(p, "cabeca", "cabeca_r97", CubeListBuilder.create().texOffs(708, 380).addBox(-3.0F, 0.0F, -2.0F, 6.0F, 1.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-9.8616F, 5.6987F, -36.5F, 2.9181F, 0.0F, 0.0633F));
		osso(p, "cabeca", "cabeca_r98", CubeListBuilder.create().texOffs(728, 380).addBox(-3.0F, 0.0F, -2.0F, 6.0F, 1.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-5.9169F, 5.8987F, -36.5F, 3.0646F, 0.0F, 0.038F));
		osso(p, "cabeca", "cabeca_r99", CubeListBuilder.create().texOffs(360, 386).addBox(-2.5F, 0.0F, -2.0F, 5.0F, 1.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.9723F, 5.9987F, -36.5F, 3.1397F, 0.0F, 0.0127F));
		osso(p, "cabeca", "cabeca_r100", CubeListBuilder.create().texOffs(378, 386).addBox(-2.5F, 0.0F, -2.0F, 5.0F, 1.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.9723F, 5.9987F, -36.5F, 3.1397F, 0.0F, -0.0127F));
		osso(p, "cabeca", "cabeca_r101", CubeListBuilder.create().texOffs(748, 380).addBox(-3.0F, 0.0F, -2.0F, 6.0F, 1.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(5.9169F, 5.8987F, -36.5F, 3.0646F, 0.0F, -0.038F));
		osso(p, "cabeca", "cabeca_r102", CubeListBuilder.create().texOffs(768, 380).addBox(-3.0F, 0.0F, -2.0F, 6.0F, 1.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(9.8616F, 5.6987F, -36.5F, 2.9181F, 0.0F, -0.0633F));
		osso(p, "cabeca", "cabeca_r103", CubeListBuilder.create().texOffs(788, 380).addBox(-3.0F, 0.0F, -2.0F, 6.0F, 1.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-8.5891F, 4.7404F, -39.5F, 2.6757F, 0.0F, 0.1682F));
		osso(p, "cabeca", "cabeca_r104", CubeListBuilder.create().texOffs(396, 386).addBox(-2.5F, 0.0F, -2.0F, 5.0F, 1.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-5.1535F, 5.2071F, -39.5F, 2.7462F, 0.0F, 0.1015F));
		osso(p, "cabeca", "cabeca_r105", CubeListBuilder.create().texOffs(414, 386).addBox(-2.5F, 0.0F, -2.0F, 5.0F, 1.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.7178F, 5.4404F, -39.5F, 2.7837F, 0.0F, 0.0339F));
		osso(p, "cabeca", "cabeca_r106", CubeListBuilder.create().texOffs(432, 386).addBox(-2.5F, 0.0F, -2.0F, 5.0F, 1.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.7178F, 5.4404F, -39.5F, 2.7837F, 0.0F, -0.0339F));
		osso(p, "cabeca", "cabeca_r107", CubeListBuilder.create().texOffs(450, 386).addBox(-2.5F, 0.0F, -2.0F, 5.0F, 1.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(5.1535F, 5.2071F, -39.5F, 2.7462F, 0.0F, -0.1015F));
		osso(p, "cabeca", "cabeca_r108", CubeListBuilder.create().texOffs(808, 380).addBox(-3.0F, 0.0F, -2.0F, 6.0F, 1.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(8.5891F, 4.7404F, -39.5F, 2.6757F, 0.0F, -0.1682F));
		osso(p, "cabeca", "cabeca_r109", CubeListBuilder.create().texOffs(828, 380).addBox(-3.0F, 0.0F, -2.0F, 6.0F, 1.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-7.0286F, 3.3406F, -42.15F, 2.485F, 0.0F, 0.1674F));
		osso(p, "cabeca", "cabeca_r110", CubeListBuilder.create().texOffs(468, 386).addBox(-2.5F, 0.0F, -2.0F, 5.0F, 1.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-4.2172F, 3.7206F, -42.15F, 2.4525F, 0.0F, 0.101F));
		osso(p, "cabeca", "cabeca_r111", CubeListBuilder.create().texOffs(824, 386).addBox(-2.0F, 0.0F, -2.0F, 4.0F, 1.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.4057F, 3.9106F, -42.15F, 2.4366F, 0.0F, 0.0338F));
		osso(p, "cabeca", "cabeca_r112", CubeListBuilder.create().texOffs(840, 386).addBox(-2.0F, 0.0F, -2.0F, 4.0F, 1.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.4057F, 3.9106F, -42.15F, 2.4366F, 0.0F, -0.0338F));
		osso(p, "cabeca", "cabeca_r113", CubeListBuilder.create().texOffs(486, 386).addBox(-2.5F, 0.0F, -2.0F, 5.0F, 1.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(4.2172F, 3.7206F, -42.15F, 2.4525F, 0.0F, -0.101F));
		osso(p, "cabeca", "cabeca_r114", CubeListBuilder.create().texOffs(848, 380).addBox(-3.0F, 0.0F, -2.0F, 6.0F, 1.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(7.0286F, 3.3406F, -42.15F, 2.485F, 0.0F, -0.1674F));
		osso(p, "cabeca", "cabeca_r115", CubeListBuilder.create().texOffs(134, 391).addBox(-2.0F, 0.0F, -1.5F, 4.0F, 1.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-5.5176F, 1.9989F, -44.15F, 2.4997F, 0.0F, 0.0641F));
		osso(p, "cabeca", "cabeca_r116", CubeListBuilder.create().texOffs(148, 391).addBox(-2.0F, 0.0F, -1.5F, 4.0F, 1.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-3.3106F, 2.1123F, -44.15F, 2.4352F, 0.0F, 0.0385F));
		osso(p, "cabeca", "cabeca_r117", CubeListBuilder.create().texOffs(162, 391).addBox(-2.0F, 0.0F, -1.5F, 4.0F, 1.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.1035F, 2.1689F, -44.15F, 2.4053F, 0.0F, 0.0128F));
		osso(p, "cabeca", "cabeca_r118", CubeListBuilder.create().texOffs(176, 391).addBox(-2.0F, 0.0F, -1.5F, 4.0F, 1.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.1035F, 2.1689F, -44.15F, 2.4053F, 0.0F, -0.0128F));
	}

	private static void parte3(Map<String, PartDefinition> p) {
		osso(p, "cabeca", "cabeca_r119", CubeListBuilder.create().texOffs(190, 391).addBox(-2.0F, 0.0F, -1.5F, 4.0F, 1.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(3.3106F, 2.1123F, -44.15F, 2.4352F, 0.0F, -0.0385F));
		osso(p, "cabeca", "cabeca_r120", CubeListBuilder.create().texOffs(204, 391).addBox(-2.0F, 0.0F, -1.5F, 4.0F, 1.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(5.5176F, 1.9989F, -44.15F, 2.4997F, 0.0F, -0.0641F));
		osso(p, "cabeca", "cabeca_r121", CubeListBuilder.create().texOffs(410, 391).addBox(-1.5F, 0.0F, -1.5F, 3.0F, 1.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-5.2102F, 0.4421F, -45.8F, 2.3086F, 0.0F, 1.3744F));
		osso(p, "cabeca", "cabeca_r122", CubeListBuilder.create().texOffs(422, 391).addBox(-1.5F, 0.0F, -1.5F, 3.0F, 1.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-5.1954F, -0.7788F, -45.8F, 2.347F, 0.0F, 1.7909F));
		osso(p, "cabeca", "cabeca_r123", CubeListBuilder.create().texOffs(434, 391).addBox(-1.5F, 0.0F, -1.5F, 3.0F, 1.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-4.6778F, -1.9373F, -45.8F, 2.4189F, 0.0F, 2.1778F));
		osso(p, "cabeca", "cabeca_r124", CubeListBuilder.create().texOffs(446, 391).addBox(-1.5F, 0.0F, -1.5F, 3.0F, 1.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-3.7076F, -2.9212F, -45.8F, 2.4979F, 0.0F, 2.5055F));
		osso(p, "cabeca", "cabeca_r125", CubeListBuilder.create().texOffs(458, 391).addBox(-1.5F, 0.0F, -1.5F, 3.0F, 1.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.3785F, -3.6353F, -45.8F, 2.5595F, 0.0F, 2.7809F));
		osso(p, "cabeca", "cabeca_r126", CubeListBuilder.create().texOffs(470, 391).addBox(-1.5F, 0.0F, -1.5F, 3.0F, 1.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.8193F, -4.0105F, -45.8F, 2.592F, 0.0F, 3.0248F));
		osso(p, "cabeca", "cabeca_r127", CubeListBuilder.create().texOffs(482, 391).addBox(-1.5F, 0.0F, -1.5F, 3.0F, 1.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.8193F, -4.0105F, -45.8F, 2.592F, 0.0F, -3.0248F));
		osso(p, "cabeca", "cabeca_r128", CubeListBuilder.create().texOffs(494, 391).addBox(-1.5F, 0.0F, -1.5F, 3.0F, 1.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.3785F, -3.6353F, -45.8F, 2.5595F, 0.0F, -2.7809F));
		osso(p, "cabeca", "cabeca_r129", CubeListBuilder.create().texOffs(506, 391).addBox(-1.5F, 0.0F, -1.5F, 3.0F, 1.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(3.7076F, -2.9212F, -45.8F, 2.4979F, 0.0F, -2.5055F));
		osso(p, "cabeca", "cabeca_r130", CubeListBuilder.create().texOffs(518, 391).addBox(-1.5F, 0.0F, -1.5F, 3.0F, 1.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(4.6778F, -1.9373F, -45.8F, 2.4189F, 0.0F, -2.1778F));
		osso(p, "cabeca", "cabeca_r131", CubeListBuilder.create().texOffs(530, 391).addBox(-1.5F, 0.0F, -1.5F, 3.0F, 1.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(5.1954F, -0.7788F, -45.8F, 2.347F, 0.0F, -1.7909F));
		osso(p, "cabeca", "cabeca_r132", CubeListBuilder.create().texOffs(542, 391).addBox(-1.5F, 0.0F, -1.5F, 3.0F, 1.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(5.2102F, 0.4421F, -45.8F, 2.3086F, 0.0F, -1.3744F));
		osso(p, "cabeca", "cabeca_r133", CubeListBuilder.create().texOffs(218, 391).addBox(-2.0F, 0.0F, -1.5F, 4.0F, 1.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(4.2405F, 1.0534F, -45.8F, 2.7328F, 0.0F, 0.0F));
		osso(p, "cabeca", "cabeca_r134", CubeListBuilder.create().texOffs(232, 391).addBox(-2.0F, 0.0F, -1.5F, 4.0F, 1.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.5443F, 1.0534F, -45.8F, 2.7328F, 0.0F, 0.0F));
		osso(p, "cabeca", "cabeca_r135", CubeListBuilder.create().texOffs(554, 391).addBox(-1.5F, 0.0F, -1.5F, 3.0F, 1.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.8481F, 1.0534F, -45.8F, 2.7328F, 0.0F, 0.0F));
		osso(p, "cabeca", "cabeca_r136", CubeListBuilder.create().texOffs(566, 391).addBox(-1.5F, 0.0F, -1.5F, 3.0F, 1.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.8481F, 1.0534F, -45.8F, 2.7328F, 0.0F, 0.0F));
		osso(p, "cabeca", "cabeca_r137", CubeListBuilder.create().texOffs(246, 391).addBox(-2.0F, 0.0F, -1.5F, 4.0F, 1.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.5443F, 1.0534F, -45.8F, 2.7328F, 0.0F, 0.0F));
		osso(p, "cabeca", "cabeca_r138", CubeListBuilder.create().texOffs(260, 391).addBox(-2.0F, 0.0F, -1.5F, 4.0F, 1.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-4.2405F, 1.0534F, -45.8F, 2.7328F, 0.0F, 0.0F));
		osso(p, "cabeca", "cabeca_r139", CubeListBuilder.create().texOffs(600, 380).addBox(-1.0F, 0.0F, -2.5F, 2.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.3325F, -0.3962F, -46.95F, 1.7355F, 0.0F, 1.3744F));
		osso(p, "cabeca", "cabeca_r140", CubeListBuilder.create().texOffs(280, 380).addBox(-1.5F, 0.0F, -2.5F, 3.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.3258F, -0.9428F, -46.95F, 1.7484F, 0.0F, 1.7909F));
		osso(p, "cabeca", "cabeca_r141", CubeListBuilder.create().texOffs(856, 386).addBox(-2.0F, 0.0F, -2.0F, 4.0F, 1.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.0941F, -1.4614F, -46.95F, 1.7752F, 0.0F, 2.1778F));
		osso(p, "cabeca", "cabeca_r142", CubeListBuilder.create().texOffs(872, 386).addBox(-2.0F, 0.0F, -2.0F, 4.0F, 1.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.6598F, -1.9018F, -46.95F, 1.8098F, 0.0F, 2.5055F));
		osso(p, "cabeca", "cabeca_r143", CubeListBuilder.create().texOffs(976, 386).addBox(-1.5F, 0.0F, -2.0F, 3.0F, 1.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.0648F, -2.2215F, -46.95F, 1.8418F, 0.0F, 2.7809F));
		osso(p, "cabeca", "cabeca_r144", CubeListBuilder.create().texOffs(578, 391).addBox(-1.5F, 0.0F, -1.5F, 3.0F, 1.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.3668F, -2.3895F, -46.95F, 1.8609F, 0.0F, 3.0248F));
		osso(p, "cabeca", "cabeca_r145", CubeListBuilder.create().texOffs(590, 391).addBox(-1.5F, 0.0F, -1.5F, 3.0F, 1.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.3668F, -2.3895F, -46.95F, 1.8609F, 0.0F, -3.0248F));
		osso(p, "cabeca", "cabeca_r146", CubeListBuilder.create().texOffs(990, 386).addBox(-1.5F, 0.0F, -2.0F, 3.0F, 1.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.0648F, -2.2215F, -46.95F, 1.8418F, 0.0F, -2.7809F));
		osso(p, "cabeca", "cabeca_r147", CubeListBuilder.create().texOffs(888, 386).addBox(-2.0F, 0.0F, -2.0F, 4.0F, 1.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.6598F, -1.9018F, -46.95F, 1.8098F, 0.0F, -2.5055F));
		osso(p, "cabeca", "cabeca_r148", CubeListBuilder.create().texOffs(904, 386).addBox(-2.0F, 0.0F, -2.0F, 4.0F, 1.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.0941F, -1.4614F, -46.95F, 1.7752F, 0.0F, -2.1778F));
		osso(p, "cabeca", "cabeca_r149", CubeListBuilder.create().texOffs(296, 380).addBox(-1.5F, 0.0F, -2.5F, 3.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.3258F, -0.9428F, -46.95F, 1.7484F, 0.0F, -1.7909F));
		osso(p, "cabeca", "cabeca_r150", CubeListBuilder.create().texOffs(614, 380).addBox(-1.0F, 0.0F, -2.5F, 2.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.3325F, -0.3962F, -46.95F, 1.7355F, 0.0F, -1.3744F));
		osso(p, "cabeca", "cabeca_r151", CubeListBuilder.create().texOffs(98, 391).addBox(-3.0F, 0.0F, -1.5F, 6.0F, 1.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.8984F, -0.1225F, -46.95F, 1.9701F, 0.0F, 0.0F));
		osso(p, "cabeca", "cabeca_r152", CubeListBuilder.create().texOffs(274, 391).addBox(-2.0F, 0.0F, -1.5F, 4.0F, 1.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.139F, -0.1225F, -46.95F, 1.9701F, 0.0F, 0.0F));
		osso(p, "cabeca", "cabeca_r153", CubeListBuilder.create().texOffs(602, 391).addBox(-1.5F, 0.0F, -1.5F, 3.0F, 1.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.3797F, -0.1225F, -46.95F, 1.9701F, 0.0F, 0.0F));
		osso(p, "cabeca", "cabeca_r154", CubeListBuilder.create().texOffs(614, 391).addBox(-1.5F, 0.0F, -1.5F, 3.0F, 1.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.3797F, -0.1225F, -46.95F, 1.9701F, 0.0F, 0.0F));
		osso(p, "cabeca", "cabeca_r155", CubeListBuilder.create().texOffs(288, 391).addBox(-2.0F, 0.0F, -1.5F, 4.0F, 1.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.139F, -0.1225F, -46.95F, 1.9701F, 0.0F, 0.0F));
		osso(p, "cabeca", "cabeca_r156", CubeListBuilder.create().texOffs(116, 391).addBox(-3.0F, 0.0F, -1.5F, 6.0F, 1.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.8984F, -0.1225F, -46.95F, 1.9701F, 0.0F, 0.0F));
		osso(p, "cabeca", "cabeca_r157", CubeListBuilder.create().texOffs(892, 275).addBox(-4.0F, 0.0F, -5.0F, 8.0F, 1.0F, 10.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-14.8026F, 4.6111F, -4.5F, -3.1125F, 0.0F, -0.4387F));
		osso(p, "cabeca", "cabeca_r158", CubeListBuilder.create().texOffs(928, 275).addBox(-4.0F, 0.0F, -5.0F, 8.0F, 1.0F, 10.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-8.8816F, 2.3889F, -4.5F, -3.1305F, 0.0F, -0.2744F));
	}

	private static void parte4(Map<String, PartDefinition> p) {
		osso(p, "cabeca", "cabeca_r159", CubeListBuilder.create().texOffs(0, 297).addBox(-3.5F, 0.0F, -5.0F, 7.0F, 1.0F, 10.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.9605F, 1.2778F, -4.5F, -3.1403F, 0.0F, -0.0936F));
		osso(p, "cabeca", "cabeca_r160", CubeListBuilder.create().texOffs(34, 297).addBox(-3.5F, 0.0F, -5.0F, 7.0F, 1.0F, 10.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.9605F, 1.2778F, -4.5F, -3.1403F, 0.0F, 0.0936F));
		osso(p, "cabeca", "cabeca_r161", CubeListBuilder.create().texOffs(964, 275).addBox(-4.0F, 0.0F, -5.0F, 8.0F, 1.0F, 10.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(8.8816F, 2.3889F, -4.5F, -3.1305F, 0.0F, 0.2744F));
		osso(p, "cabeca", "cabeca_r162", CubeListBuilder.create().texOffs(0, 286).addBox(-4.0F, 0.0F, -5.0F, 8.0F, 1.0F, 10.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(14.8026F, 4.6111F, -4.5F, -3.1125F, 0.0F, 0.4387F));
		osso(p, "cabeca", "cabeca_r163", CubeListBuilder.create().texOffs(36, 286).addBox(-4.0F, 0.0F, -5.0F, 8.0F, 1.0F, 10.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-14.1425F, 4.6111F, -13.5F, -3.1071F, 0.0F, -0.4564F));
		osso(p, "cabeca", "cabeca_r164", CubeListBuilder.create().texOffs(68, 297).addBox(-3.5F, 0.0F, -5.0F, 7.0F, 1.0F, 10.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-8.4855F, 2.3889F, -13.5F, -3.1283F, 0.0F, -0.2865F));
		osso(p, "cabeca", "cabeca_r165", CubeListBuilder.create().texOffs(102, 297).addBox(-3.5F, 0.0F, -5.0F, 7.0F, 1.0F, 10.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.8285F, 1.2778F, -13.5F, -3.1401F, 0.0F, -0.0979F));
		osso(p, "cabeca", "cabeca_r166", CubeListBuilder.create().texOffs(136, 297).addBox(-3.5F, 0.0F, -5.0F, 7.0F, 1.0F, 10.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.8285F, 1.2778F, -13.5F, -3.1401F, 0.0F, 0.0979F));
		osso(p, "cabeca", "cabeca_r167", CubeListBuilder.create().texOffs(170, 297).addBox(-3.5F, 0.0F, -5.0F, 7.0F, 1.0F, 10.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(8.4855F, 2.3889F, -13.5F, -3.1283F, 0.0F, 0.2865F));
		osso(p, "cabeca", "cabeca_r168", CubeListBuilder.create().texOffs(72, 286).addBox(-4.0F, 0.0F, -5.0F, 8.0F, 1.0F, 10.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(14.1425F, 4.6111F, -13.5F, -3.1071F, 0.0F, 0.4564F));
		osso(p, "cabeca", "cabeca_r169", CubeListBuilder.create().texOffs(108, 286).addBox(-4.0F, 0.0F, -5.0F, 8.0F, 1.0F, 10.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-13.2193F, 4.6111F, -22.5F, -3.0826F, 0.0F, -0.4837F));
		osso(p, "cabeca", "cabeca_r170", CubeListBuilder.create().texOffs(204, 297).addBox(-3.5F, 0.0F, -5.0F, 7.0F, 1.0F, 10.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-7.9316F, 2.3889F, -22.5F, -3.1187F, 0.0F, -0.3053F));
		osso(p, "cabeca", "cabeca_r171", CubeListBuilder.create().texOffs(238, 297).addBox(-3.5F, 0.0F, -5.0F, 7.0F, 1.0F, 10.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.6439F, 1.2778F, -22.5F, -3.1389F, 0.0F, -0.1047F));
		osso(p, "cabeca", "cabeca_r172", CubeListBuilder.create().texOffs(272, 297).addBox(-3.5F, 0.0F, -5.0F, 7.0F, 1.0F, 10.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.6439F, 1.2778F, -22.5F, -3.1389F, 0.0F, 0.1047F));
		osso(p, "cabeca", "cabeca_r173", CubeListBuilder.create().texOffs(306, 297).addBox(-3.5F, 0.0F, -5.0F, 7.0F, 1.0F, 10.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(7.9316F, 2.3889F, -22.5F, -3.1187F, 0.0F, 0.3053F));
		osso(p, "cabeca", "cabeca_r174", CubeListBuilder.create().texOffs(144, 286).addBox(-4.0F, 0.0F, -5.0F, 8.0F, 1.0F, 10.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(13.2193F, 4.6111F, -22.5F, -3.0826F, 0.0F, 0.4837F));
		osso(p, "cabeca", "cabeca_r175", CubeListBuilder.create().texOffs(794, 319).addBox(-4.0F, 0.0F, -4.5F, 8.0F, 1.0F, 9.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-11.573F, 5.3056F, -31.0F, -2.9027F, 0.0F, -0.2915F));
		osso(p, "cabeca", "cabeca_r176", CubeListBuilder.create().texOffs(340, 297).addBox(-3.5F, 0.0F, -5.0F, 7.0F, 1.0F, 10.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-6.9438F, 4.1944F, -31.0F, -2.6999F, 0.0F, -0.1781F));
		osso(p, "cabeca", "cabeca_r177", CubeListBuilder.create().texOffs(740, 297).addBox(-3.0F, 0.0F, -5.0F, 6.0F, 1.0F, 10.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.3146F, 3.6389F, -31.0F, -2.6068F, 0.0F, -0.0599F));
		osso(p, "cabeca", "cabeca_r178", CubeListBuilder.create().texOffs(772, 297).addBox(-3.0F, 0.0F, -5.0F, 6.0F, 1.0F, 10.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.3146F, 3.6389F, -31.0F, -2.6068F, 0.0F, 0.0599F));
		osso(p, "cabeca", "cabeca_r179", CubeListBuilder.create().texOffs(374, 297).addBox(-3.5F, 0.0F, -5.0F, 7.0F, 1.0F, 10.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(6.9438F, 4.1944F, -31.0F, -2.6999F, 0.0F, 0.1781F));
		osso(p, "cabeca", "cabeca_r180", CubeListBuilder.create().texOffs(828, 319).addBox(-4.0F, 0.0F, -4.5F, 8.0F, 1.0F, 9.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(11.573F, 5.3056F, -31.0F, -2.9027F, 0.0F, 0.2915F));
		osso(p, "cabeca", "cabeca_r181", CubeListBuilder.create().texOffs(52, 263).addBox(-1.0F, 0.0F, -5.5F, 2.0F, 1.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-18.1705F, 5.267F, -1.0386F, -3.1264F, 0.0258F, 2.0938F));
		osso(p, "cabeca", "cabeca_r182", CubeListBuilder.create().texOffs(78, 263).addBox(-1.0F, 0.0F, -5.5F, 2.0F, 1.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-18.1705F, 6.133F, -1.0386F, -3.1264F, -0.0258F, 1.0478F));
		osso(p, "cabeca", "cabeca_r183", CubeListBuilder.create().texOffs(104, 263).addBox(-1.0F, 0.0F, -5.5F, 2.0F, 1.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-17.4215F, 6.566F, -1.0F, -3.0897F, -0.0515F, 0.0F));
		osso(p, "cabeca", "cabeca_r184", CubeListBuilder.create().texOffs(130, 263).addBox(-1.0F, 0.0F, -5.5F, 2.0F, 1.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-16.6725F, 6.133F, -0.9614F, -3.0531F, -0.0258F, -1.0478F));
		osso(p, "cabeca", "cabeca_r185", CubeListBuilder.create().texOffs(156, 263).addBox(-1.0F, 0.0F, -5.5F, 2.0F, 1.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-16.6725F, 5.267F, -0.9614F, -3.0531F, 0.0258F, -2.0938F));
		osso(p, "cabeca", "cabeca_r186", CubeListBuilder.create().texOffs(182, 263).addBox(-1.0F, 0.0F, -5.5F, 2.0F, 1.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-17.4215F, 4.834F, -1.0F, -3.0897F, 0.0515F, -3.1416F));
		osso(p, "cabeca", "cabeca_r187", CubeListBuilder.create().texOffs(776, 308).addBox(-1.5F, 0.0F, -5.0F, 3.0F, 1.0F, 10.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-17.9654F, 5.0721F, -10.6033F, 3.1071F, 0.0475F, 2.0922F));
		osso(p, "cabeca", "cabeca_r188", CubeListBuilder.create().texOffs(802, 308).addBox(-1.5F, 0.0F, -5.0F, 3.0F, 1.0F, 10.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-17.9654F, 6.3279F, -10.6033F, 3.1071F, -0.0475F, 1.0494F));
		osso(p, "cabeca", "cabeca_r189", CubeListBuilder.create().texOffs(828, 308).addBox(-1.5F, 0.0F, -5.0F, 3.0F, 1.0F, 10.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-16.8835F, 6.9557F, -10.5F, -3.1128F, -0.0952F, 0.0F));
		osso(p, "cabeca", "cabeca_r190", CubeListBuilder.create().texOffs(854, 308).addBox(-1.5F, 0.0F, -5.0F, 3.0F, 1.0F, 10.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-15.8016F, 6.3279F, -10.3967F, -3.0498F, -0.0475F, -1.0494F));
		osso(p, "cabeca", "cabeca_r191", CubeListBuilder.create().texOffs(880, 308).addBox(-1.5F, 0.0F, -5.0F, 3.0F, 1.0F, 10.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-15.8016F, 5.0721F, -10.3967F, -3.0498F, 0.0475F, -2.0922F));
		osso(p, "cabeca", "cabeca_r192", CubeListBuilder.create().texOffs(906, 308).addBox(-1.5F, 0.0F, -5.0F, 3.0F, 1.0F, 10.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-16.8835F, 4.4443F, -10.5F, -3.1128F, 0.0952F, -3.1416F));
		osso(p, "cabeca", "cabeca_r193", CubeListBuilder.create().texOffs(658, 251).addBox(-1.5F, 0.0F, -5.5F, 3.0F, 1.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-16.9227F, 4.9855F, -19.8995F, 2.9939F, 0.1133F, 2.0809F));
		osso(p, "cabeca", "cabeca_r194", CubeListBuilder.create().texOffs(686, 251).addBox(-1.5F, 0.0F, -5.5F, 3.0F, 1.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-16.9227F, 6.4145F, -19.8995F, 2.9939F, -0.1133F, 1.0607F));
		osso(p, "cabeca", "cabeca_r195", CubeListBuilder.create().texOffs(932, 308).addBox(-1.5F, 0.0F, -5.0F, 3.0F, 1.0F, 10.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-15.7235F, 7.1289F, -19.62F, -3.1324F, -0.2289F, 0.0F));
		osso(p, "cabeca", "cabeca_r196", CubeListBuilder.create().texOffs(958, 308).addBox(-1.5F, 0.0F, -5.0F, 3.0F, 1.0F, 10.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-14.5242F, 6.4145F, -19.3405F, -2.9777F, -0.1133F, -1.0607F));
		osso(p, "cabeca", "cabeca_r197", CubeListBuilder.create().texOffs(984, 308).addBox(-1.5F, 0.0F, -5.0F, 3.0F, 1.0F, 10.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-14.5242F, 4.9855F, -19.3405F, -2.9777F, 0.1133F, -2.0809F));
		osso(p, "cabeca", "cabeca_r198", CubeListBuilder.create().texOffs(0, 319).addBox(-1.5F, 0.0F, -5.0F, 3.0F, 1.0F, 10.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-15.7235F, 4.2711F, -19.62F, -3.1324F, 0.2289F, -3.1416F));
	}

	private static void parte5(Map<String, PartDefinition> p) {
		osso(p, "cabeca", "cabeca_r199", CubeListBuilder.create().texOffs(960, 330).addBox(-1.5F, 0.0F, -4.5F, 3.0F, 1.0F, 9.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-14.182F, 4.9639F, -27.9995F, 2.6785F, 0.2549F, 2.0218F));
		osso(p, "cabeca", "cabeca_r200", CubeListBuilder.create().texOffs(984, 330).addBox(-1.5F, 0.0F, -4.5F, 3.0F, 1.0F, 9.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-14.182F, 6.4361F, -27.9995F, 2.6785F, -0.2549F, 1.1198F));
		osso(p, "cabeca", "cabeca_r201", CubeListBuilder.create().texOffs(632, 350).addBox(-1.5F, 0.0F, -4.0F, 3.0F, 1.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-13.1126F, 7.1722F, -27.36F, 3.1416F, -0.5389F, 0.0F));
		osso(p, "cabeca", "cabeca_r202", CubeListBuilder.create().texOffs(654, 350).addBox(-1.5F, 0.0F, -4.0F, 3.0F, 1.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-12.0432F, 6.4361F, -26.7205F, -2.6813F, -0.2549F, -1.1198F));
		osso(p, "cabeca", "cabeca_r203", CubeListBuilder.create().texOffs(676, 350).addBox(-1.5F, 0.0F, -4.0F, 3.0F, 1.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-12.0432F, 4.9639F, -26.7205F, -2.6813F, 0.2549F, -2.0218F));
		osso(p, "cabeca", "cabeca_r204", CubeListBuilder.create().texOffs(698, 350).addBox(-1.5F, 0.0F, -4.0F, 3.0F, 1.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-13.1126F, 4.2278F, -27.36F, -3.1416F, 0.5389F, -3.1416F));
		osso(p, "cabeca", "cabeca_r205", CubeListBuilder.create().texOffs(720, 350).addBox(-1.5F, 0.0F, -4.0F, 3.0F, 1.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-9.1918F, 4.9639F, -33.3565F, 2.2257F, 0.4065F, 1.8995F));
		osso(p, "cabeca", "cabeca_r206", CubeListBuilder.create().texOffs(742, 350).addBox(-1.5F, 0.0F, -4.0F, 3.0F, 1.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-9.1918F, 6.4361F, -33.3565F, 2.2257F, -0.4065F, 1.2421F));
		osso(p, "cabeca", "cabeca_r207", CubeListBuilder.create().texOffs(764, 350).addBox(-1.5F, 0.0F, -4.0F, 3.0F, 1.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-8.4386F, 7.1722F, -32.352F, 3.1416F, -0.9274F, 0.0F));
		osso(p, "cabeca", "cabeca_r208", CubeListBuilder.create().texOffs(456, 359).addBox(-1.5F, 0.0F, -3.5F, 3.0F, 1.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-7.6853F, 6.4361F, -31.3475F, -2.2178F, -0.4065F, -1.2421F));
		osso(p, "cabeca", "cabeca_r209", CubeListBuilder.create().texOffs(476, 359).addBox(-1.5F, 0.0F, -3.5F, 3.0F, 1.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-7.6853F, 4.9639F, -31.3475F, -2.2178F, 0.4065F, -1.8995F));
		osso(p, "cabeca", "cabeca_r210", CubeListBuilder.create().texOffs(786, 350).addBox(-1.5F, 0.0F, -4.0F, 3.0F, 1.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-8.4386F, 4.2278F, -32.352F, -3.1416F, 0.9274F, -3.1416F));
		osso(p, "cabeca", "cabeca_r211", CubeListBuilder.create().texOffs(464, 367).addBox(-1.5F, 0.0F, -3.0F, 3.0F, 1.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-3.7263F, 4.9639F, -36.1433F, 1.9377F, 0.4872F, 1.761F));
		osso(p, "cabeca", "cabeca_r212", CubeListBuilder.create().texOffs(482, 367).addBox(-1.5F, 0.0F, -3.0F, 3.0F, 1.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-3.7263F, 6.4361F, -36.1433F, 1.9377F, -0.4872F, 1.3806F));
		osso(p, "cabeca", "cabeca_r213", CubeListBuilder.create().texOffs(500, 367).addBox(-1.5F, 0.0F, -3.0F, 3.0F, 1.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-3.3011F, 7.1722F, -34.952F, 3.1416F, -1.228F, 0.0F));
		osso(p, "cabeca", "cabeca_r214", CubeListBuilder.create().texOffs(536, 380).addBox(-1.5F, 0.0F, -2.5F, 3.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.8759F, 6.4361F, -33.7607F, -1.9343F, -0.4872F, -1.3806F));
		osso(p, "cabeca", "cabeca_r215", CubeListBuilder.create().texOffs(552, 380).addBox(-1.5F, 0.0F, -2.5F, 3.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.8759F, 4.9639F, -33.7607F, -1.9343F, 0.4872F, -1.761F));
		osso(p, "cabeca", "cabeca_r216", CubeListBuilder.create().texOffs(518, 367).addBox(-1.5F, 0.0F, -3.0F, 3.0F, 1.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-3.3011F, 4.2278F, -34.952F, -3.1416F, 1.228F, -3.1416F));
		osso(p, "cabeca", "cabeca_r217", CubeListBuilder.create().texOffs(70, 391).addBox(-1.5F, 0.0F, -2.0F, 3.0F, 1.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 4.9639F, -36.9251F, 1.5708F, 0.5134F, 1.5708F));
		osso(p, "cabeca", "cabeca_r218", CubeListBuilder.create().texOffs(84, 391).addBox(-1.5F, 0.0F, -2.0F, 3.0F, 1.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 6.4361F, -36.9251F, 1.5708F, -0.5134F, 1.5708F));
		osso(p, "cabeca", "cabeca_r219", CubeListBuilder.create().texOffs(674, 391).addBox(-1.5F, 0.0F, -1.5F, 3.0F, 1.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 7.1722F, -35.68F, 3.1416F, -1.5708F, 0.0F));
		osso(p, "cabeca", "cabeca_r220", CubeListBuilder.create().texOffs(686, 391).addBox(-1.5F, 0.0F, -1.5F, 3.0F, 1.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 6.4361F, -34.4349F, -1.5708F, -0.5134F, -1.5708F));
		osso(p, "cabeca", "cabeca_r221", CubeListBuilder.create().texOffs(698, 391).addBox(-1.5F, 0.0F, -1.5F, 3.0F, 1.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 4.9639F, -34.4349F, -1.5708F, 0.5134F, -1.5708F));
		osso(p, "cabeca", "cabeca_r222", CubeListBuilder.create().texOffs(710, 391).addBox(-1.5F, 0.0F, -1.5F, 3.0F, 1.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 4.2278F, -35.68F, 0.0F, 1.5708F, 0.0F));
		osso(p, "cabeca", "cabeca_r223", CubeListBuilder.create().texOffs(536, 367).addBox(-1.5F, 0.0F, -3.0F, 3.0F, 1.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(3.7263F, 4.9639F, -36.1433F, 1.2039F, 0.4872F, 1.3806F));
		osso(p, "cabeca", "cabeca_r224", CubeListBuilder.create().texOffs(554, 367).addBox(-1.5F, 0.0F, -3.0F, 3.0F, 1.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(3.7263F, 6.4361F, -36.1433F, 1.2039F, -0.4872F, 1.761F));
		osso(p, "cabeca", "cabeca_r225", CubeListBuilder.create().texOffs(572, 367).addBox(-1.5F, 0.0F, -3.0F, 3.0F, 1.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(3.3011F, 7.1722F, -34.952F, 0.0F, -1.228F, -3.1416F));
		osso(p, "cabeca", "cabeca_r226", CubeListBuilder.create().texOffs(568, 380).addBox(-1.5F, 0.0F, -2.5F, 3.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.8759F, 6.4361F, -33.7607F, -1.2073F, -0.4872F, -1.761F));
		osso(p, "cabeca", "cabeca_r227", CubeListBuilder.create().texOffs(584, 380).addBox(-1.5F, 0.0F, -2.5F, 3.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.8759F, 4.9639F, -33.7607F, -1.2073F, 0.4872F, -1.3806F));
		osso(p, "cabeca", "cabeca_r228", CubeListBuilder.create().texOffs(590, 367).addBox(-1.5F, 0.0F, -3.0F, 3.0F, 1.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(3.3011F, 4.2278F, -34.952F, 0.0F, 1.228F, 0.0F));
		osso(p, "cabeca", "cabeca_r229", CubeListBuilder.create().texOffs(808, 350).addBox(-1.5F, 0.0F, -4.0F, 3.0F, 1.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(9.1918F, 4.9639F, -33.3565F, 0.9159F, 0.4065F, 1.2421F));
		osso(p, "cabeca", "cabeca_r230", CubeListBuilder.create().texOffs(830, 350).addBox(-1.5F, 0.0F, -4.0F, 3.0F, 1.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(9.1918F, 6.4361F, -33.3565F, 0.9159F, -0.4065F, 1.8995F));
		osso(p, "cabeca", "cabeca_r231", CubeListBuilder.create().texOffs(852, 350).addBox(-1.5F, 0.0F, -4.0F, 3.0F, 1.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(8.4386F, 7.1722F, -32.352F, 0.0F, -0.9274F, -3.1416F));
		osso(p, "cabeca", "cabeca_r232", CubeListBuilder.create().texOffs(496, 359).addBox(-1.5F, 0.0F, -3.5F, 3.0F, 1.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(7.6853F, 6.4361F, -31.3475F, -0.9238F, -0.4065F, -1.8995F));
		osso(p, "cabeca", "cabeca_r233", CubeListBuilder.create().texOffs(516, 359).addBox(-1.5F, 0.0F, -3.5F, 3.0F, 1.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(7.6853F, 4.9639F, -31.3475F, -0.9238F, 0.4065F, -1.2421F));
		osso(p, "cabeca", "cabeca_r234", CubeListBuilder.create().texOffs(874, 350).addBox(-1.5F, 0.0F, -4.0F, 3.0F, 1.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(8.4386F, 4.2278F, -32.352F, 0.0F, 0.9274F, 0.0F));
		osso(p, "cabeca", "cabeca_r235", CubeListBuilder.create().texOffs(0, 340).addBox(-1.5F, 0.0F, -4.5F, 3.0F, 1.0F, 9.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(14.182F, 4.9639F, -27.9995F, 0.4631F, 0.2549F, 1.1198F));
		osso(p, "cabeca", "cabeca_r236", CubeListBuilder.create().texOffs(24, 340).addBox(-1.5F, 0.0F, -4.5F, 3.0F, 1.0F, 9.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(14.182F, 6.4361F, -27.9995F, 0.4631F, -0.2549F, 2.0218F));
		osso(p, "cabeca", "cabeca_r237", CubeListBuilder.create().texOffs(896, 350).addBox(-1.5F, 0.0F, -4.0F, 3.0F, 1.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(13.1126F, 7.1722F, -27.36F, 0.0F, -0.5389F, -3.1416F));
		osso(p, "cabeca", "cabeca_r238", CubeListBuilder.create().texOffs(918, 350).addBox(-1.5F, 0.0F, -4.0F, 3.0F, 1.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(12.0432F, 6.4361F, -26.7205F, -0.4603F, -0.2549F, -2.0218F));
	}

	private static void parte6(Map<String, PartDefinition> p) {
		osso(p, "cabeca", "cabeca_r239", CubeListBuilder.create().texOffs(940, 350).addBox(-1.5F, 0.0F, -4.0F, 3.0F, 1.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(12.0432F, 4.9639F, -26.7205F, -0.4603F, 0.2549F, -1.1198F));
		osso(p, "cabeca", "cabeca_r240", CubeListBuilder.create().texOffs(962, 350).addBox(-1.5F, 0.0F, -4.0F, 3.0F, 1.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(13.1126F, 4.2278F, -27.36F, 0.0F, 0.5389F, 0.0F));
		osso(p, "cabeca", "cabeca_r241", CubeListBuilder.create().texOffs(714, 251).addBox(-1.5F, 0.0F, -5.5F, 3.0F, 1.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(16.9227F, 4.9855F, -19.8995F, 0.1477F, 0.1133F, 1.0607F));
		osso(p, "cabeca", "cabeca_r242", CubeListBuilder.create().texOffs(742, 251).addBox(-1.5F, 0.0F, -5.5F, 3.0F, 1.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(16.9227F, 6.4145F, -19.8995F, 0.1477F, -0.1133F, 2.0809F));
		osso(p, "cabeca", "cabeca_r243", CubeListBuilder.create().texOffs(26, 319).addBox(-1.5F, 0.0F, -5.0F, 3.0F, 1.0F, 10.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(15.7235F, 7.1289F, -19.62F, -0.0092F, -0.2289F, -3.1416F));
		osso(p, "cabeca", "cabeca_r244", CubeListBuilder.create().texOffs(52, 319).addBox(-1.5F, 0.0F, -5.0F, 3.0F, 1.0F, 10.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(14.5242F, 6.4145F, -19.3405F, -0.1639F, -0.1133F, -2.0809F));
		osso(p, "cabeca", "cabeca_r245", CubeListBuilder.create().texOffs(78, 319).addBox(-1.5F, 0.0F, -5.0F, 3.0F, 1.0F, 10.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(14.5242F, 4.9855F, -19.3405F, -0.1639F, 0.1133F, -1.0607F));
		osso(p, "cabeca", "cabeca_r246", CubeListBuilder.create().texOffs(104, 319).addBox(-1.5F, 0.0F, -5.0F, 3.0F, 1.0F, 10.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(15.7235F, 4.2711F, -19.62F, -0.0092F, 0.2289F, 0.0F));
		osso(p, "cabeca", "cabeca_r247", CubeListBuilder.create().texOffs(130, 319).addBox(-1.5F, 0.0F, -5.0F, 3.0F, 1.0F, 10.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(17.9654F, 5.0721F, -10.6033F, 0.0345F, 0.0475F, 1.0494F));
		osso(p, "cabeca", "cabeca_r248", CubeListBuilder.create().texOffs(156, 319).addBox(-1.5F, 0.0F, -5.0F, 3.0F, 1.0F, 10.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(17.9654F, 6.3279F, -10.6033F, 0.0345F, -0.0475F, 2.0922F));
		osso(p, "cabeca", "cabeca_r249", CubeListBuilder.create().texOffs(182, 319).addBox(-1.5F, 0.0F, -5.0F, 3.0F, 1.0F, 10.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(16.8835F, 6.9557F, -10.5F, -0.0288F, -0.0952F, -3.1416F));
		osso(p, "cabeca", "cabeca_r250", CubeListBuilder.create().texOffs(208, 319).addBox(-1.5F, 0.0F, -5.0F, 3.0F, 1.0F, 10.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(15.8016F, 6.3279F, -10.3967F, -0.0918F, -0.0475F, -2.0922F));
		osso(p, "cabeca", "cabeca_r251", CubeListBuilder.create().texOffs(234, 319).addBox(-1.5F, 0.0F, -5.0F, 3.0F, 1.0F, 10.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(15.8016F, 5.0721F, -10.3967F, -0.0918F, 0.0475F, -1.0494F));
		osso(p, "cabeca", "cabeca_r252", CubeListBuilder.create().texOffs(260, 319).addBox(-1.5F, 0.0F, -5.0F, 3.0F, 1.0F, 10.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(16.8835F, 4.4443F, -10.5F, -0.0288F, 0.0952F, 0.0F));
		osso(p, "cabeca", "cabeca_r253", CubeListBuilder.create().texOffs(208, 263).addBox(-1.0F, 0.0F, -5.5F, 2.0F, 1.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(18.1705F, 5.267F, -1.0386F, -0.0152F, 0.0258F, 1.0478F));
		osso(p, "cabeca", "cabeca_r254", CubeListBuilder.create().texOffs(234, 263).addBox(-1.0F, 0.0F, -5.5F, 2.0F, 1.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(18.1705F, 6.133F, -1.0386F, -0.0152F, -0.0258F, 2.0938F));
		osso(p, "cabeca", "cabeca_r255", CubeListBuilder.create().texOffs(260, 263).addBox(-1.0F, 0.0F, -5.5F, 2.0F, 1.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(17.4215F, 6.566F, -1.0F, -0.0519F, -0.0515F, -3.1416F));
		osso(p, "cabeca", "cabeca_r256", CubeListBuilder.create().texOffs(286, 263).addBox(-1.0F, 0.0F, -5.5F, 2.0F, 1.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(16.6725F, 6.133F, -0.9614F, -0.0885F, -0.0258F, -2.0938F));
		osso(p, "cabeca", "cabeca_r257", CubeListBuilder.create().texOffs(312, 263).addBox(-1.0F, 0.0F, -5.5F, 2.0F, 1.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(16.6725F, 5.267F, -0.9614F, -0.0885F, 0.0258F, -1.0478F));
		osso(p, "cabeca", "cabeca_r258", CubeListBuilder.create().texOffs(338, 263).addBox(-1.0F, 0.0F, -5.5F, 2.0F, 1.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(17.4215F, 4.834F, -1.0F, -0.0519F, 0.0515F, 0.0F));
		osso(p, "cabeca", "cabeca_r259", CubeListBuilder.create().texOffs(1004, 92).addBox(-3.0F, -1.0F, -0.5F, 6.0F, 8.0F, 1.0F, new CubeDeformation(0.01F)), PartPose.offsetAndRotation(-15.9053F, 6.0F, -8.3858F, -0.0582F, -1.7471F, 0.0F));
		osso(p, "cabeca", "cabeca_r260", CubeListBuilder.create().texOffs(1004, 92).addBox(-3.0F, -1.0F, -0.5F, 6.0F, 8.0F, 1.0F, new CubeDeformation(0.26F)), PartPose.offsetAndRotation(-15.156F, 6.0F, -12.9015F, 0.0838F, -1.7471F, 0.0F));
		osso(p, "cabeca", "cabeca_r261", CubeListBuilder.create().texOffs(1008, 122).addBox(-3.0F, -1.0F, -0.5F, 6.0F, 8.0F, 1.0F, new CubeDeformation(0.19F)), PartPose.offsetAndRotation(-14.0903F, 6.0F, -17.5163F, 0.0677F, -1.9076F, 0.0F));
		osso(p, "cabeca", "cabeca_r262", CubeListBuilder.create().texOffs(1008, 122).addBox(-3.0F, -1.0F, -0.5F, 6.0F, 8.0F, 1.0F, new CubeDeformation(-0.14F)), PartPose.offsetAndRotation(-12.6718F, 6.0F, -21.8587F, -0.0855F, -1.9076F, 0.0F));
		osso(p, "cabeca", "cabeca_r263", CubeListBuilder.create().texOffs(1010, 137).addBox(-3.0F, -1.0F, -0.5F, 6.0F, 8.0F, 1.0F, new CubeDeformation(-0.01F)), PartPose.offsetAndRotation(-10.8933F, 6.0F, -25.7579F, -0.0938F, -2.159F, 0.0F));
		osso(p, "cabeca", "cabeca_r264", CubeListBuilder.create().texOffs(1010, 137).addBox(-3.0F, -1.0F, -0.5F, 6.0F, 8.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-8.436F, 6.0F, -29.7071F, 0.0803F, -2.159F, 0.0F));
		osso(p, "cabeca", "cabeca_r265", CubeListBuilder.create().texOffs(1010, 137).addBox(-3.0F, -1.0F, -0.5F, 6.0F, 8.0F, 1.0F, new CubeDeformation(0.11F)), PartPose.offsetAndRotation(-5.5098F, 6.0F, -32.5645F, 0.0138F, -2.4557F, 0.0F));
		osso(p, "cabeca", "cabeca_r266", CubeListBuilder.create().texOffs(1010, 137).addBox(-3.0F, -1.0F, -0.5F, 6.0F, 8.0F, 1.0F, new CubeDeformation(0.14F)), PartPose.offsetAndRotation(-1.5781F, 6.0F, -34.3024F, 0.104F, -3.0665F, 0.0F));
		osso(p, "cabeca", "cabeca_r267", CubeListBuilder.create().texOffs(1010, 137).addBox(-3.0F, -1.0F, -0.5F, 6.0F, 8.0F, 1.0F, new CubeDeformation(0.03F)), PartPose.offsetAndRotation(1.5201F, 6.0F, -34.3071F, 0.0696F, 3.0665F, 0.0F));
		osso(p, "cabeca", "cabeca_r268", CubeListBuilder.create().texOffs(1010, 137).addBox(-3.0F, -1.0F, -0.5F, 6.0F, 8.0F, 1.0F, new CubeDeformation(0.12F)), PartPose.offsetAndRotation(5.4761F, 6.0F, -32.594F, 0.0493F, 2.4557F, 0.0F));
		osso(p, "cabeca", "cabeca_r269", CubeListBuilder.create().texOffs(1010, 137).addBox(-3.0F, -1.0F, -0.5F, 6.0F, 8.0F, 1.0F, new CubeDeformation(-0.04F)), PartPose.offsetAndRotation(8.4579F, 6.0F, -29.672F, -0.0887F, 2.159F, 0.0F));
		osso(p, "cabeca", "cabeca_r270", CubeListBuilder.create().texOffs(1010, 137).addBox(-3.0F, -1.0F, -0.5F, 6.0F, 8.0F, 1.0F, new CubeDeformation(-0.07F)), PartPose.offsetAndRotation(11.0488F, 6.0F, -25.508F, -0.0842F, 2.159F, 0.0F));
		osso(p, "cabeca", "cabeca_r271", CubeListBuilder.create().texOffs(1008, 122).addBox(-3.0F, -1.0F, -0.5F, 6.0F, 8.0F, 1.0F, new CubeDeformation(-0.07F)), PartPose.offsetAndRotation(12.8037F, 6.0F, -21.4549F, 0.0468F, 1.9076F, 0.0F));
		osso(p, "cabeca", "cabeca_r272", CubeListBuilder.create().texOffs(1008, 122).addBox(-3.0F, -1.0F, -0.5F, 6.0F, 8.0F, 1.0F, new CubeDeformation(-0.08F)), PartPose.offsetAndRotation(14.0433F, 6.0F, -17.6602F, 0.0404F, 1.9076F, 0.0F));
		osso(p, "cabeca", "cabeca_r273", CubeListBuilder.create().texOffs(1004, 92).addBox(-3.0F, -1.0F, -0.5F, 6.0F, 8.0F, 1.0F, new CubeDeformation(-0.04F)), PartPose.offsetAndRotation(15.1644F, 6.0F, -12.8513F, -0.0209F, 1.7471F, 0.0F));
		osso(p, "cabeca", "cabeca_r274", CubeListBuilder.create().texOffs(1004, 92).addBox(-3.0F, -1.0F, -0.5F, 6.0F, 8.0F, 1.0F, new CubeDeformation(0.15F)), PartPose.offsetAndRotation(15.8996F, 6.0F, -8.4204F, 0.0968F, 1.7471F, 0.0F));
		osso(p, "cabeca", "cabeca_r275", CubeListBuilder.create().texOffs(1006, 166).addBox(-3.0F, -2.0F, -0.5F, 6.0F, 8.0F, 1.0F, new CubeDeformation(0.21F)), PartPose.offsetAndRotation(-13.4932F, 6.0F, -8.3167F, -0.402F, -1.7471F, 0.0F));
		osso(p, "cabeca", "cabeca_r276", CubeListBuilder.create().texOffs(1006, 166).addBox(-3.0F, -2.0F, -0.5F, 6.0F, 8.0F, 1.0F, new CubeDeformation(-0.11F)), PartPose.offsetAndRotation(-12.74F, 6.0F, -12.8562F, -0.3279F, -1.7471F, 0.0F));
		osso(p, "cabeca", "cabeca_r277", CubeListBuilder.create().texOffs(1004, 191).addBox(-3.0F, -2.0F, -0.5F, 6.0F, 8.0F, 1.0F, new CubeDeformation(-0.01F)), PartPose.offsetAndRotation(-11.3225F, 6.0F, -17.6108F, -0.2922F, -1.9076F, 0.0F));
		osso(p, "cabeca", "cabeca_r278", CubeListBuilder.create().texOffs(1004, 191).addBox(-3.0F, -2.0F, -0.5F, 6.0F, 8.0F, 1.0F, new CubeDeformation(0.12F)), PartPose.offsetAndRotation(-9.7012F, 6.0F, -21.7787F, -0.3725F, -2.159F, 0.0F));
	}

	private static void parte7(Map<String, PartDefinition> p) {
		osso(p, "cabeca", "cabeca_r279", CubeListBuilder.create().texOffs(1004, 251).addBox(-3.0F, -2.0F, -0.5F, 6.0F, 8.0F, 1.0F, new CubeDeformation(0.16F)), PartPose.offsetAndRotation(-7.0909F, 6.0F, -25.974F, -0.2546F, -2.159F, 0.0F));
		osso(p, "cabeca", "cabeca_r280", CubeListBuilder.create().texOffs(1004, 251).addBox(-3.0F, -2.0F, -0.5F, 6.0F, 8.0F, 1.0F, new CubeDeformation(0.1F)), PartPose.offsetAndRotation(-4.0991F, 6.0F, -28.7448F, -0.3616F, -2.4557F, 0.0F));
		osso(p, "cabeca", "cabeca_r281", CubeListBuilder.create().texOffs(1004, 251).addBox(-3.0F, -2.0F, -0.5F, 6.0F, 8.0F, 1.0F, new CubeDeformation(0.05F)), PartPose.offsetAndRotation(0.0338F, 6.0F, -29.7992F, -0.3403F, -3.0665F, 0.0F));
		osso(p, "cabeca", "cabeca_r282", CubeListBuilder.create().texOffs(1004, 251).addBox(-3.0F, -2.0F, -0.5F, 6.0F, 8.0F, 1.0F, new CubeDeformation(0.18F)), PartPose.offsetAndRotation(3.9965F, 6.0F, -28.8348F, -0.4501F, 2.4557F, 0.0F));
		osso(p, "cabeca", "cabeca_r283", CubeListBuilder.create().texOffs(1004, 251).addBox(-3.0F, -2.0F, -0.5F, 6.0F, 8.0F, 1.0F, new CubeDeformation(0.16F)), PartPose.offsetAndRotation(7.2436F, 6.0F, -25.7286F, -0.3732F, 2.159F, 0.0F));
		osso(p, "cabeca", "cabeca_r284", CubeListBuilder.create().texOffs(1004, 191).addBox(-3.0F, -2.0F, -0.5F, 6.0F, 8.0F, 1.0F, new CubeDeformation(0.14F)), PartPose.offsetAndRotation(9.7004F, 6.0F, -21.78F, -0.3267F, 2.159F, 0.0F));
		osso(p, "cabeca", "cabeca_r285", CubeListBuilder.create().texOffs(1004, 191).addBox(-3.0F, -2.0F, -0.5F, 6.0F, 8.0F, 1.0F, new CubeDeformation(0.25F)), PartPose.offsetAndRotation(11.4934F, 6.0F, -17.0876F, -0.4421F, 1.9076F, 0.0F));
		osso(p, "cabeca", "cabeca_r286", CubeListBuilder.create().texOffs(1006, 166).addBox(-3.0F, -2.0F, -0.5F, 6.0F, 8.0F, 1.0F, new CubeDeformation(0.03F)), PartPose.offsetAndRotation(12.779F, 6.0F, -12.6212F, -0.3899F, 1.7471F, 0.0F));
		osso(p, "cabeca", "cabeca_r287", CubeListBuilder.create().texOffs(1006, 166).addBox(-3.0F, -2.0F, -0.5F, 6.0F, 8.0F, 1.0F, new CubeDeformation(0.19F)), PartPose.offsetAndRotation(13.5339F, 6.0F, -8.0716F, -0.3161F, 1.7471F, 0.0F));
		osso(p, "cabeca", "cabeca_r288", CubeListBuilder.create().texOffs(722, 391).addBox(-1.5F, 0.0F, -1.0F, 3.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-12.696F, -7.9779F, -22.993F, -1.7535F, -0.7781F, 1.5708F));
		osso(p, "cabeca", "cabeca_r289", CubeListBuilder.create().texOffs(732, 391).addBox(-1.5F, 0.0F, -1.0F, 3.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-12.696F, -5.9794F, -22.1822F, -1.7535F, 0.0073F, 1.5708F));
		osso(p, "cabeca", "cabeca_r290", CubeListBuilder.create().texOffs(742, 391).addBox(-1.5F, 0.0F, -1.0F, 3.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-12.696F, -3.993F, -23.0221F, -1.7535F, 0.7927F, 1.5708F));
		osso(p, "cabeca", "cabeca_r291", CubeListBuilder.create().texOffs(752, 391).addBox(-1.5F, 0.0F, -1.0F, 3.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-12.696F, -3.1822F, -25.0206F, 1.3881F, 1.5635F, -1.5708F));
		osso(p, "cabeca", "cabeca_r292", CubeListBuilder.create().texOffs(762, 391).addBox(-1.5F, 0.0F, -1.0F, 3.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-12.696F, -4.0221F, -27.007F, 1.3881F, 0.7781F, -1.5708F));
		osso(p, "cabeca", "cabeca_r293", CubeListBuilder.create().texOffs(772, 391).addBox(-1.5F, 0.0F, -1.0F, 3.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-12.696F, -6.0206F, -27.8178F, 1.3881F, -0.0073F, -1.5708F));
		osso(p, "cabeca", "cabeca_r294", CubeListBuilder.create().texOffs(782, 391).addBox(-1.5F, 0.0F, -1.0F, 3.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-12.696F, -8.007F, -26.9779F, 1.3881F, -0.7927F, -1.5708F));
		osso(p, "cabeca", "cabeca_r295", CubeListBuilder.create().texOffs(792, 391).addBox(-1.5F, 0.0F, -1.0F, 3.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-12.696F, -8.8178F, -24.9794F, -1.7535F, -1.5635F, 1.5708F));
		osso(p, "cabeca", "cabeca_r296", CubeListBuilder.create().texOffs(802, 391).addBox(-1.5F, 0.0F, -1.0F, 3.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-13.996F, -7.524F, -23.4536F, -2.3166F, -0.7781F, 1.5708F));
		osso(p, "cabeca", "cabeca_r297", CubeListBuilder.create().texOffs(812, 391).addBox(-1.5F, 0.0F, -1.0F, 3.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-13.996F, -5.9841F, -22.8289F, -2.3166F, 0.0073F, 1.5708F));
		osso(p, "cabeca", "cabeca_r298", CubeListBuilder.create().texOffs(822, 391).addBox(-1.5F, 0.0F, -1.0F, 3.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-13.996F, -4.4536F, -23.476F, -2.3166F, 0.7927F, 1.5708F));
		osso(p, "cabeca", "cabeca_r299", CubeListBuilder.create().texOffs(832, 391).addBox(-1.5F, 0.0F, -1.0F, 3.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-13.996F, -3.8289F, -25.0159F, 0.8249F, 1.5635F, -1.5708F));
		osso(p, "cabeca", "cabeca_r300", CubeListBuilder.create().texOffs(842, 391).addBox(-1.5F, 0.0F, -1.0F, 3.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-13.996F, -4.476F, -26.5464F, 0.8249F, 0.7781F, -1.5708F));
		osso(p, "cabeca", "cabeca_r301", CubeListBuilder.create().texOffs(852, 391).addBox(-1.5F, 0.0F, -1.0F, 3.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-13.996F, -6.0159F, -27.1711F, 0.8249F, -0.0073F, -1.5708F));
		osso(p, "cabeca", "cabeca_r302", CubeListBuilder.create().texOffs(862, 391).addBox(-1.5F, 0.0F, -1.0F, 3.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-13.996F, -7.5464F, -26.524F, 0.8249F, -0.7927F, -1.5708F));
		osso(p, "cabeca", "cabeca_r303", CubeListBuilder.create().texOffs(872, 391).addBox(-1.5F, 0.0F, -1.0F, 3.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-13.996F, -8.1711F, -24.9841F, -2.3166F, -1.5635F, 1.5708F));
		osso(p, "cabeca", "cabeca_r304", CubeListBuilder.create().texOffs(1016, 215).addBox(-1.0F, 0.0F, -1.0F, 2.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-14.746F, -6.6323F, -24.3584F, -2.885F, -0.7781F, 1.5708F));
		osso(p, "cabeca", "cabeca_r305", CubeListBuilder.create().texOffs(20, 396).addBox(-1.0F, 0.0F, -1.0F, 2.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-14.746F, -5.9934F, -24.0992F, -2.885F, 0.0073F, 1.5708F));
		osso(p, "cabeca", "cabeca_r306", CubeListBuilder.create().texOffs(28, 396).addBox(-1.0F, 0.0F, -1.0F, 2.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-14.746F, -5.3584F, -24.3677F, -2.885F, 0.7927F, 1.5708F));
		osso(p, "cabeca", "cabeca_r307", CubeListBuilder.create().texOffs(36, 396).addBox(-1.0F, 0.0F, -1.0F, 2.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-14.746F, -5.0992F, -25.0066F, 0.2566F, 1.5635F, -1.5708F));
		osso(p, "cabeca", "cabeca_r308", CubeListBuilder.create().texOffs(44, 396).addBox(-1.0F, 0.0F, -1.0F, 2.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-14.746F, -5.3677F, -25.6416F, 0.2566F, 0.7781F, -1.5708F));
		osso(p, "cabeca", "cabeca_r309", CubeListBuilder.create().texOffs(52, 396).addBox(-1.0F, 0.0F, -1.0F, 2.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-14.746F, -6.0066F, -25.9008F, 0.2566F, -0.0073F, -1.5708F));
		osso(p, "cabeca", "cabeca_r310", CubeListBuilder.create().texOffs(60, 396).addBox(-1.0F, 0.0F, -1.0F, 2.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-14.746F, -6.6416F, -25.6323F, 0.2566F, -0.7927F, -1.5708F));
		osso(p, "cabeca", "cabeca_r311", CubeListBuilder.create().texOffs(68, 396).addBox(-1.0F, 0.0F, -1.0F, 2.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-14.746F, -6.9008F, -24.9934F, -2.885F, -1.5635F, 1.5708F));
		osso(p, "cabeca", "cabeca_r312", CubeListBuilder.create().texOffs(882, 391).addBox(-1.5F, 0.0F, -1.0F, 3.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(12.696F, -7.9779F, -22.993F, -1.7535F, 0.7781F, -1.5708F));
		osso(p, "cabeca", "cabeca_r313", CubeListBuilder.create().texOffs(892, 391).addBox(-1.5F, 0.0F, -1.0F, 3.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(12.696F, -5.9794F, -22.1822F, -1.7535F, -0.0073F, -1.5708F));
		osso(p, "cabeca", "cabeca_r314", CubeListBuilder.create().texOffs(902, 391).addBox(-1.5F, 0.0F, -1.0F, 3.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(12.696F, -3.993F, -23.0221F, -1.7535F, -0.7927F, -1.5708F));
		osso(p, "cabeca", "cabeca_r315", CubeListBuilder.create().texOffs(912, 391).addBox(-1.5F, 0.0F, -1.0F, 3.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(12.696F, -3.1822F, -25.0206F, 1.3881F, -1.5635F, 1.5708F));
		osso(p, "cabeca", "cabeca_r316", CubeListBuilder.create().texOffs(922, 391).addBox(-1.5F, 0.0F, -1.0F, 3.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(12.696F, -4.0221F, -27.007F, 1.3881F, -0.7781F, 1.5708F));
		osso(p, "cabeca", "cabeca_r317", CubeListBuilder.create().texOffs(932, 391).addBox(-1.5F, 0.0F, -1.0F, 3.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(12.696F, -6.0206F, -27.8178F, 1.3881F, 0.0073F, 1.5708F));
		osso(p, "cabeca", "cabeca_r318", CubeListBuilder.create().texOffs(942, 391).addBox(-1.5F, 0.0F, -1.0F, 3.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(12.696F, -8.007F, -26.9779F, 1.3881F, 0.7927F, 1.5708F));
	}

	private static void parte8(Map<String, PartDefinition> p) {
		osso(p, "cabeca", "cabeca_r319", CubeListBuilder.create().texOffs(952, 391).addBox(-1.5F, 0.0F, -1.0F, 3.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(12.696F, -8.8178F, -24.9794F, -1.7535F, 1.5635F, -1.5708F));
		osso(p, "cabeca", "cabeca_r320", CubeListBuilder.create().texOffs(962, 391).addBox(-1.5F, 0.0F, -1.0F, 3.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(13.996F, -7.524F, -23.4536F, -2.3166F, 0.7781F, -1.5708F));
		osso(p, "cabeca", "cabeca_r321", CubeListBuilder.create().texOffs(972, 391).addBox(-1.5F, 0.0F, -1.0F, 3.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(13.996F, -5.9841F, -22.8289F, -2.3166F, -0.0073F, -1.5708F));
		osso(p, "cabeca", "cabeca_r322", CubeListBuilder.create().texOffs(982, 391).addBox(-1.5F, 0.0F, -1.0F, 3.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(13.996F, -4.4536F, -23.476F, -2.3166F, -0.7927F, -1.5708F));
		osso(p, "cabeca", "cabeca_r323", CubeListBuilder.create().texOffs(992, 391).addBox(-1.5F, 0.0F, -1.0F, 3.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(13.996F, -3.8289F, -25.0159F, 0.8249F, -1.5635F, 1.5708F));
		osso(p, "cabeca", "cabeca_r324", CubeListBuilder.create().texOffs(1002, 391).addBox(-1.5F, 0.0F, -1.0F, 3.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(13.996F, -4.476F, -26.5464F, 0.8249F, -0.7781F, 1.5708F));
		osso(p, "cabeca", "cabeca_r325", CubeListBuilder.create().texOffs(1012, 391).addBox(-1.5F, 0.0F, -1.0F, 3.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(13.996F, -6.0159F, -27.1711F, 0.8249F, 0.0073F, 1.5708F));
		osso(p, "cabeca", "cabeca_r326", CubeListBuilder.create().texOffs(0, 396).addBox(-1.5F, 0.0F, -1.0F, 3.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(13.996F, -7.5464F, -26.524F, 0.8249F, 0.7927F, 1.5708F));
		osso(p, "cabeca", "cabeca_r327", CubeListBuilder.create().texOffs(10, 396).addBox(-1.5F, 0.0F, -1.0F, 3.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(13.996F, -8.1711F, -24.9841F, -2.3166F, 1.5635F, -1.5708F));
		osso(p, "cabeca", "cabeca_r328", CubeListBuilder.create().texOffs(76, 396).addBox(-1.0F, 0.0F, -1.0F, 2.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(14.746F, -6.6323F, -24.3584F, -2.885F, 0.7781F, -1.5708F));
		osso(p, "cabeca", "cabeca_r329", CubeListBuilder.create().texOffs(84, 396).addBox(-1.0F, 0.0F, -1.0F, 2.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(14.746F, -5.9934F, -24.0992F, -2.885F, -0.0073F, -1.5708F));
		osso(p, "cabeca", "cabeca_r330", CubeListBuilder.create().texOffs(92, 396).addBox(-1.0F, 0.0F, -1.0F, 2.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(14.746F, -5.3584F, -24.3677F, -2.885F, -0.7927F, -1.5708F));
		osso(p, "cabeca", "cabeca_r331", CubeListBuilder.create().texOffs(100, 396).addBox(-1.0F, 0.0F, -1.0F, 2.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(14.746F, -5.0992F, -25.0066F, 0.2566F, -1.5635F, 1.5708F));
		osso(p, "cabeca", "cabeca_r332", CubeListBuilder.create().texOffs(108, 396).addBox(-1.0F, 0.0F, -1.0F, 2.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(14.746F, -5.3677F, -25.6416F, 0.2566F, -0.7781F, 1.5708F));
		osso(p, "cabeca", "cabeca_r333", CubeListBuilder.create().texOffs(116, 396).addBox(-1.0F, 0.0F, -1.0F, 2.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(14.746F, -6.0066F, -25.9008F, 0.2566F, 0.0073F, 1.5708F));
		osso(p, "cabeca", "cabeca_r334", CubeListBuilder.create().texOffs(124, 396).addBox(-1.0F, 0.0F, -1.0F, 2.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(14.746F, -6.6416F, -25.6323F, 0.2566F, 0.7927F, 1.5708F));
		osso(p, "cabeca", "cabeca_r335", CubeListBuilder.create().texOffs(132, 396).addBox(-1.0F, 0.0F, -1.0F, 2.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(14.746F, -6.9008F, -24.9934F, -2.885F, 1.5635F, -1.5708F));
		osso(p, "cabeca", "cabeca_r336", CubeListBuilder.create().texOffs(972, 340).addBox(-3.5F, 0.0F, -4.0F, 7.0F, 1.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-15.7269F, 7.9738F, -0.5F, 2.9552F, 0.0F, 1.1222F));
		osso(p, "cabeca", "cabeca_r337", CubeListBuilder.create().texOffs(0, 350).addBox(-3.5F, 0.0F, -4.0F, 7.0F, 1.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-12.5129F, 12.6169F, -0.5F, 2.9538F, 0.0F, 0.8072F));
		osso(p, "cabeca", "cabeca_r338", CubeListBuilder.create().texOffs(30, 350).addBox(-3.5F, 0.0F, -4.0F, 7.0F, 1.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-8.0465F, 15.9971F, -0.5F, 2.9524F, 0.0F, 0.4872F));
		osso(p, "cabeca", "cabeca_r339", CubeListBuilder.create().texOffs(60, 350).addBox(-3.5F, 0.0F, -4.0F, 7.0F, 1.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.7747F, 17.7763F, -0.5F, 2.9515F, 0.0F, 0.163F));
		osso(p, "cabeca", "cabeca_r340", CubeListBuilder.create().texOffs(90, 350).addBox(-3.5F, 0.0F, -4.0F, 7.0F, 1.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.7747F, 17.7763F, -0.5F, 2.9515F, 0.0F, -0.163F));
		osso(p, "cabeca", "cabeca_r341", CubeListBuilder.create().texOffs(120, 350).addBox(-3.5F, 0.0F, -4.0F, 7.0F, 1.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(8.0465F, 15.9971F, -0.5F, 2.9524F, 0.0F, -0.4872F));
		osso(p, "cabeca", "cabeca_r342", CubeListBuilder.create().texOffs(150, 350).addBox(-3.5F, 0.0F, -4.0F, 7.0F, 1.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(12.5129F, 12.6169F, -0.5F, 2.9538F, 0.0F, -0.8072F));
		osso(p, "cabeca", "cabeca_r343", CubeListBuilder.create().texOffs(180, 350).addBox(-3.5F, 0.0F, -4.0F, 7.0F, 1.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(15.7269F, 7.9738F, -0.5F, 2.9552F, 0.0F, -1.1222F));
		osso(p, "cabeca", "cabeca_r344", CubeListBuilder.create().texOffs(868, 297).addBox(-3.0F, 0.0F, -5.0F, 6.0F, 1.0F, 10.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-13.6244F, 6.9078F, -8.0F, 2.7404F, 0.0F, 1.1222F));
		osso(p, "cabeca", "cabeca_r345", CubeListBuilder.create().texOffs(900, 297).addBox(-3.0F, 0.0F, -5.0F, 6.0F, 1.0F, 10.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-10.84F, 10.9301F, -8.0F, 2.7376F, 0.0F, 0.8072F));
		osso(p, "cabeca", "cabeca_r346", CubeListBuilder.create().texOffs(932, 297).addBox(-3.0F, 0.0F, -5.0F, 6.0F, 1.0F, 10.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-6.9707F, 13.8585F, -8.0F, 2.7348F, 0.0F, 0.4872F));
		osso(p, "cabeca", "cabeca_r347", CubeListBuilder.create().texOffs(964, 297).addBox(-3.0F, 0.0F, -5.0F, 6.0F, 1.0F, 10.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.4038F, 15.3998F, -8.0F, 2.733F, 0.0F, 0.163F));
		osso(p, "cabeca", "cabeca_r348", CubeListBuilder.create().texOffs(0, 308).addBox(-3.0F, 0.0F, -5.0F, 6.0F, 1.0F, 10.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.4038F, 15.3998F, -8.0F, 2.733F, 0.0F, -0.163F));
		osso(p, "cabeca", "cabeca_r349", CubeListBuilder.create().texOffs(32, 308).addBox(-3.0F, 0.0F, -5.0F, 6.0F, 1.0F, 10.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(6.9707F, 13.8585F, -8.0F, 2.7348F, 0.0F, -0.4872F));
		osso(p, "cabeca", "cabeca_r350", CubeListBuilder.create().texOffs(64, 308).addBox(-3.0F, 0.0F, -5.0F, 6.0F, 1.0F, 10.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(10.84F, 10.9301F, -8.0F, 2.7376F, 0.0F, -0.8072F));
		osso(p, "cabeca", "cabeca_r351", CubeListBuilder.create().texOffs(96, 308).addBox(-3.0F, 0.0F, -5.0F, 6.0F, 1.0F, 10.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(13.6244F, 6.9078F, -8.0F, 2.7404F, 0.0F, -1.1222F));
		osso(p, "cabeca", "mandibula", CubeListBuilder.create().texOffs(70, 0).addBox(-5.0F, 2.0F, -23.0F, 10.0F, 2.0F, 22.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 7.0F, 0.0F, 0.2269F, 0.0F, 0.0F));
		osso(p, "mandibula", "mandibula_r1", CubeListBuilder.create().texOffs(844, 239).addBox(-2.5F, 0.0F, -5.5F, 5.0F, 1.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-17.8522F, 1.9777F, -1.0F, 3.0494F, 0.0F, 1.3481F));
		osso(p, "mandibula", "mandibula_r2", CubeListBuilder.create().texOffs(136, 239).addBox(-3.0F, 0.0F, -5.5F, 6.0F, 1.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-16.1047F, 5.7395F, -1.0F, 3.0916F, 0.0F, 0.9412F));
		osso(p, "mandibula", "mandibula_r3", CubeListBuilder.create().texOffs(504, 227).addBox(-3.5F, 0.0F, -5.5F, 7.0F, 1.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-12.7807F, 8.9395F, -1.0F, -3.1358F, 0.0F, 0.6104F));
		osso(p, "mandibula", "mandibula_r4", CubeListBuilder.create().texOffs(540, 227).addBox(-3.5F, 0.0F, -5.5F, 7.0F, 1.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-8.2057F, 11.2645F, -1.0F, -3.0904F, 0.0F, 0.3424F));
		osso(p, "mandibula", "mandibula_r5", CubeListBuilder.create().texOffs(576, 227).addBox(-3.5F, 0.0F, -5.5F, 7.0F, 1.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.8275F, 12.4868F, -1.0F, -3.0659F, 0.0F, 0.1103F));
		osso(p, "mandibula", "mandibula_r6", CubeListBuilder.create().texOffs(612, 227).addBox(-3.5F, 0.0F, -5.5F, 7.0F, 1.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.8275F, 12.4868F, -1.0F, -3.0659F, 0.0F, -0.1103F));
	}

	private static void parte9(Map<String, PartDefinition> p) {
		osso(p, "mandibula", "mandibula_r7", CubeListBuilder.create().texOffs(648, 227).addBox(-3.5F, 0.0F, -5.5F, 7.0F, 1.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(8.2057F, 11.2645F, -1.0F, -3.0904F, 0.0F, -0.3424F));
		osso(p, "mandibula", "mandibula_r8", CubeListBuilder.create().texOffs(684, 227).addBox(-3.5F, 0.0F, -5.5F, 7.0F, 1.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(12.7807F, 8.9395F, -1.0F, -3.1358F, 0.0F, -0.6104F));
		osso(p, "mandibula", "mandibula_r9", CubeListBuilder.create().texOffs(170, 239).addBox(-3.0F, 0.0F, -5.5F, 6.0F, 1.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(16.1047F, 5.7395F, -1.0F, 3.0916F, 0.0F, -0.9412F));
		osso(p, "mandibula", "mandibula_r10", CubeListBuilder.create().texOffs(876, 239).addBox(-2.5F, 0.0F, -5.5F, 5.0F, 1.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(17.8522F, 1.9777F, -1.0F, 3.0494F, 0.0F, -1.3481F));
		osso(p, "mandibula", "mandibula_r11", CubeListBuilder.create().texOffs(248, 308).addBox(-2.5F, 0.0F, -5.0F, 5.0F, 1.0F, 10.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-16.584F, 2.0086F, -10.5F, 2.972F, 0.0F, 1.3666F));
		osso(p, "mandibula", "mandibula_r12", CubeListBuilder.create().texOffs(804, 297).addBox(-3.0F, 0.0F, -5.0F, 6.0F, 1.0F, 10.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-14.9606F, 5.8292F, -10.5F, 3.0013F, 0.0F, 0.983F));
		osso(p, "mandibula", "mandibula_r13", CubeListBuilder.create().texOffs(408, 297).addBox(-3.5F, 0.0F, -5.0F, 7.0F, 1.0F, 10.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-11.8728F, 9.0792F, -10.5F, 3.0418F, 0.0F, 0.6528F));
		osso(p, "mandibula", "mandibula_r14", CubeListBuilder.create().texOffs(442, 297).addBox(-3.5F, 0.0F, -5.0F, 7.0F, 1.0F, 10.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-7.6228F, 11.4405F, -10.5F, 3.0763F, 0.0F, 0.3715F));
		osso(p, "mandibula", "mandibula_r15", CubeListBuilder.create().texOffs(476, 297).addBox(-3.5F, 0.0F, -5.0F, 7.0F, 1.0F, 10.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.6266F, 12.6819F, -10.5F, 3.0953F, 0.0F, 0.1205F));
		osso(p, "mandibula", "mandibula_r16", CubeListBuilder.create().texOffs(510, 297).addBox(-3.5F, 0.0F, -5.0F, 7.0F, 1.0F, 10.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.6266F, 12.6819F, -10.5F, 3.0953F, 0.0F, -0.1205F));
		osso(p, "mandibula", "mandibula_r17", CubeListBuilder.create().texOffs(544, 297).addBox(-3.5F, 0.0F, -5.0F, 7.0F, 1.0F, 10.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(7.6228F, 11.4405F, -10.5F, 3.0763F, 0.0F, -0.3715F));
		osso(p, "mandibula", "mandibula_r18", CubeListBuilder.create().texOffs(578, 297).addBox(-3.5F, 0.0F, -5.0F, 7.0F, 1.0F, 10.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(11.8728F, 9.0792F, -10.5F, 3.0418F, 0.0F, -0.6528F));
		osso(p, "mandibula", "mandibula_r19", CubeListBuilder.create().texOffs(836, 297).addBox(-3.0F, 0.0F, -5.0F, 6.0F, 1.0F, 10.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(14.9606F, 5.8292F, -10.5F, 3.0013F, 0.0F, -0.983F));
		osso(p, "mandibula", "mandibula_r20", CubeListBuilder.create().texOffs(278, 308).addBox(-2.5F, 0.0F, -5.0F, 5.0F, 1.0F, 10.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(16.584F, 2.0086F, -10.5F, 2.972F, 0.0F, -1.3666F));
		osso(p, "mandibula", "mandibula_r21", CubeListBuilder.create().texOffs(760, 330).addBox(-2.5F, 0.0F, -4.5F, 5.0F, 1.0F, 9.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-14.4378F, 1.885F, -19.0F, 2.8141F, 0.0F, 1.381F));
		osso(p, "mandibula", "mandibula_r22", CubeListBuilder.create().texOffs(580, 330).addBox(-3.0F, 0.0F, -4.5F, 6.0F, 1.0F, 9.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-13.0245F, 5.4705F, -19.0F, 2.8526F, 0.0F, 1.0172F));
		osso(p, "mandibula", "mandibula_r23", CubeListBuilder.create().texOffs(610, 330).addBox(-3.0F, 0.0F, -4.5F, 6.0F, 1.0F, 9.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-10.3363F, 8.5205F, -19.0F, 2.9095F, 0.0F, 0.6894F));
		osso(p, "mandibula", "mandibula_r24", CubeListBuilder.create().texOffs(96, 330).addBox(-3.5F, 0.0F, -4.5F, 7.0F, 1.0F, 9.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-6.6363F, 10.7364F, -19.0F, 2.9611F, 0.0F, 0.3976F));
		osso(p, "mandibula", "mandibula_r25", CubeListBuilder.create().texOffs(640, 330).addBox(-3.0F, 0.0F, -4.5F, 6.0F, 1.0F, 9.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.2867F, 11.9014F, -19.0F, 2.9907F, 0.0F, 0.1298F));
		osso(p, "mandibula", "mandibula_r26", CubeListBuilder.create().texOffs(670, 330).addBox(-3.0F, 0.0F, -4.5F, 6.0F, 1.0F, 9.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.2867F, 11.9014F, -19.0F, 2.9907F, 0.0F, -0.1298F));
		osso(p, "mandibula", "mandibula_r27", CubeListBuilder.create().texOffs(128, 330).addBox(-3.5F, 0.0F, -4.5F, 7.0F, 1.0F, 9.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(6.6363F, 10.7364F, -19.0F, 2.9611F, 0.0F, -0.3976F));
		osso(p, "mandibula", "mandibula_r28", CubeListBuilder.create().texOffs(700, 330).addBox(-3.0F, 0.0F, -4.5F, 6.0F, 1.0F, 9.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(10.3363F, 8.5205F, -19.0F, 2.9095F, 0.0F, -0.6894F));
		osso(p, "mandibula", "mandibula_r29", CubeListBuilder.create().texOffs(730, 330).addBox(-3.0F, 0.0F, -4.5F, 6.0F, 1.0F, 9.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(13.0245F, 5.4705F, -19.0F, 2.8526F, 0.0F, -1.0172F));
		osso(p, "mandibula", "mandibula_r30", CubeListBuilder.create().texOffs(788, 330).addBox(-2.5F, 0.0F, -4.5F, 5.0F, 1.0F, 9.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(14.4378F, 1.885F, -19.0F, 2.8141F, 0.0F, -1.381F));
		osso(p, "mandibula", "mandibula_r31", CubeListBuilder.create().texOffs(322, 350).addBox(-2.5F, 0.0F, -4.0F, 5.0F, 1.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-11.121F, 1.576F, -26.0F, 2.5631F, 0.0F, 1.3956F));
		osso(p, "mandibula", "mandibula_r32", CubeListBuilder.create().texOffs(348, 350).addBox(-2.5F, 0.0F, -4.0F, 5.0F, 1.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-10.0324F, 4.5737F, -26.0F, 2.5914F, 0.0F, 1.0531F));
		osso(p, "mandibula", "mandibula_r33", CubeListBuilder.create().texOffs(210, 350).addBox(-3.0F, 0.0F, -4.0F, 6.0F, 1.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-7.9618F, 7.1237F, -26.0F, 2.6362F, 0.0F, 0.7299F));
		osso(p, "mandibula", "mandibula_r34", CubeListBuilder.create().texOffs(238, 350).addBox(-3.0F, 0.0F, -4.0F, 6.0F, 1.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-5.1118F, 8.9764F, -26.0F, 2.6798F, 0.0F, 0.4277F));
		osso(p, "mandibula", "mandibula_r35", CubeListBuilder.create().texOffs(374, 350).addBox(-2.5F, 0.0F, -4.0F, 5.0F, 1.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.7614F, 9.9504F, -26.0F, 2.7062F, 0.0F, 0.1408F));
		osso(p, "mandibula", "mandibula_r36", CubeListBuilder.create().texOffs(400, 350).addBox(-2.5F, 0.0F, -4.0F, 5.0F, 1.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.7614F, 9.9504F, -26.0F, 2.7062F, 0.0F, -0.1408F));
		osso(p, "mandibula", "mandibula_r37", CubeListBuilder.create().texOffs(266, 350).addBox(-3.0F, 0.0F, -4.0F, 6.0F, 1.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(5.1118F, 8.9764F, -26.0F, 2.6798F, 0.0F, -0.4277F));
		osso(p, "mandibula", "mandibula_r38", CubeListBuilder.create().texOffs(294, 350).addBox(-3.0F, 0.0F, -4.0F, 6.0F, 1.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(7.9618F, 7.1237F, -26.0F, 2.6362F, 0.0F, -0.7299F));
		osso(p, "mandibula", "mandibula_r39", CubeListBuilder.create().texOffs(426, 350).addBox(-2.5F, 0.0F, -4.0F, 5.0F, 1.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(10.0324F, 4.5737F, -26.0F, 2.5914F, 0.0F, -1.0531F));
		osso(p, "mandibula", "mandibula_r40", CubeListBuilder.create().texOffs(452, 350).addBox(-2.5F, 0.0F, -4.0F, 5.0F, 1.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(11.121F, 1.576F, -26.0F, 2.5631F, 0.0F, -1.3956F));
		osso(p, "mandibula", "mandibula_r41", CubeListBuilder.create().texOffs(252, 359).addBox(-2.0F, 0.0F, -3.5F, 4.0F, 1.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-7.0238F, 1.1588F, -30.8F, 2.2674F, 0.0F, 1.4199F));
		osso(p, "mandibula", "mandibula_r42", CubeListBuilder.create().texOffs(240, 367).addBox(-2.0F, 0.0F, -3.0F, 4.0F, 1.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-6.3363F, 3.363F, -30.8F, 2.3048F, 0.0F, 1.1159F));
		osso(p, "mandibula", "mandibula_r43", CubeListBuilder.create().texOffs(116, 367).addBox(-2.5F, 0.0F, -3.0F, 5.0F, 1.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-5.0285F, 5.238F, -30.8F, 2.374F, 0.0F, 0.8058F));
		osso(p, "mandibula", "mandibula_r44", CubeListBuilder.create().texOffs(260, 367).addBox(-2.0F, 0.0F, -3.0F, 4.0F, 1.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-3.2285F, 6.6003F, -30.8F, 2.4558F, 0.0F, 0.4879F));
		osso(p, "mandibula", "mandibula_r45", CubeListBuilder.create().texOffs(180, 380).addBox(-2.0F, 0.0F, -2.5F, 4.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.1125F, 7.3165F, -30.8F, 2.5137F, 0.0F, 0.1635F));
		osso(p, "mandibula", "mandibula_r46", CubeListBuilder.create().texOffs(198, 380).addBox(-2.0F, 0.0F, -2.5F, 4.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.1125F, 7.3165F, -30.8F, 2.5137F, 0.0F, -0.1635F));
	}

	private static void parte10(Map<String, PartDefinition> p) {
		osso(p, "mandibula", "mandibula_r47", CubeListBuilder.create().texOffs(280, 367).addBox(-2.0F, 0.0F, -3.0F, 4.0F, 1.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(3.2285F, 6.6003F, -30.8F, 2.4558F, 0.0F, -0.4879F));
		osso(p, "mandibula", "mandibula_r48", CubeListBuilder.create().texOffs(138, 367).addBox(-2.5F, 0.0F, -3.0F, 5.0F, 1.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(5.0285F, 5.238F, -30.8F, 2.374F, 0.0F, -0.8058F));
		osso(p, "mandibula", "mandibula_r49", CubeListBuilder.create().texOffs(300, 367).addBox(-2.0F, 0.0F, -3.0F, 4.0F, 1.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(6.3363F, 3.363F, -30.8F, 2.3048F, 0.0F, -1.1159F));
		osso(p, "mandibula", "mandibula_r50", CubeListBuilder.create().texOffs(274, 359).addBox(-2.0F, 0.0F, -3.5F, 4.0F, 1.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(7.0238F, 1.1588F, -30.8F, 2.2674F, 0.0F, -1.4199F));
		osso(p, "mandibula", "mandibula_r51", CubeListBuilder.create().texOffs(312, 380).addBox(-1.5F, 0.0F, -2.5F, 3.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.9266F, 0.788F, -33.3F, 1.9141F, 0.0F, 1.4779F));
		osso(p, "mandibula", "mandibula_r52", CubeListBuilder.create().texOffs(328, 380).addBox(-1.5F, 0.0F, -2.5F, 3.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.6401F, 2.2868F, -33.3F, 1.9366F, 0.0F, 1.2796F));
		osso(p, "mandibula", "mandibula_r53", CubeListBuilder.create().texOffs(344, 380).addBox(-1.5F, 0.0F, -2.5F, 3.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.0952F, 3.5618F, -33.3F, 1.9847F, 0.0F, 1.0391F));
		osso(p, "mandibula", "mandibula_r54", CubeListBuilder.create().texOffs(1004, 386).addBox(-1.5F, 0.0F, -2.0F, 3.0F, 1.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.3452F, 4.4882F, -33.3F, 2.0587F, 0.0F, 0.7138F));
		osso(p, "mandibula", "mandibula_r55", CubeListBuilder.create().texOffs(0, 391).addBox(-1.5F, 0.0F, -2.0F, 3.0F, 1.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.4635F, 4.9752F, -33.3F, 2.1308F, 0.0F, 0.263F));
		osso(p, "mandibula", "mandibula_r56", CubeListBuilder.create().texOffs(14, 391).addBox(-1.5F, 0.0F, -2.0F, 3.0F, 1.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.4635F, 4.9752F, -33.3F, 2.1308F, 0.0F, -0.263F));
		osso(p, "mandibula", "mandibula_r57", CubeListBuilder.create().texOffs(28, 391).addBox(-1.5F, 0.0F, -2.0F, 3.0F, 1.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.3452F, 4.4882F, -33.3F, 2.0587F, 0.0F, -0.7138F));
		osso(p, "mandibula", "mandibula_r58", CubeListBuilder.create().texOffs(360, 380).addBox(-1.5F, 0.0F, -2.5F, 3.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.0952F, 3.5618F, -33.3F, 1.9847F, 0.0F, -1.0391F));
		osso(p, "mandibula", "mandibula_r59", CubeListBuilder.create().texOffs(376, 380).addBox(-1.5F, 0.0F, -2.5F, 3.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.6401F, 2.2868F, -33.3F, 1.9366F, 0.0F, -1.2796F));
		osso(p, "mandibula", "mandibula_r60", CubeListBuilder.create().texOffs(392, 380).addBox(-1.5F, 0.0F, -2.5F, 3.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.9266F, 0.788F, -33.3F, 1.9141F, 0.0F, -1.4779F));
		osso(p, "mandibula", "mandibula_r61", CubeListBuilder.create().texOffs(146, 179).addBox(-5.5F, 0.0F, -5.5F, 11.0F, 1.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-13.725F, 1.5F, -1.0F, -3.1182F, 0.0F, -2.8248F));
		osso(p, "mandibula", "mandibula_r62", CubeListBuilder.create().texOffs(190, 179).addBox(-5.5F, 0.0F, -5.5F, 11.0F, 1.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-4.575F, 3.5F, -1.0F, -3.1389F, 0.0F, -3.0327F));
		osso(p, "mandibula", "mandibula_r63", CubeListBuilder.create().texOffs(234, 179).addBox(-5.5F, 0.0F, -5.5F, 11.0F, 1.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(4.575F, 3.5F, -1.0F, -3.1389F, 0.0F, 3.0327F));
		osso(p, "mandibula", "mandibula_r64", CubeListBuilder.create().texOffs(278, 179).addBox(-5.5F, 0.0F, -5.5F, 11.0F, 1.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(13.725F, 1.5F, -1.0F, -3.1182F, 0.0F, 2.8248F));
		osso(p, "mandibula", "mandibula_r65", CubeListBuilder.create().texOffs(896, 263).addBox(-5.5F, 0.0F, -5.0F, 11.0F, 1.0F, 10.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-12.75F, 1.5F, -10.5F, -3.0972F, 0.0F, -2.8023F));
		osso(p, "mandibula", "mandibula_r66", CubeListBuilder.create().texOffs(360, 275).addBox(-5.0F, 0.0F, -5.0F, 10.0F, 1.0F, 10.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-4.25F, 3.5F, -10.5F, -3.1364F, 0.0F, -3.0245F));
		osso(p, "mandibula", "mandibula_r67", CubeListBuilder.create().texOffs(400, 275).addBox(-5.0F, 0.0F, -5.0F, 10.0F, 1.0F, 10.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(4.25F, 3.5F, -10.5F, -3.1364F, 0.0F, 3.0245F));
		osso(p, "mandibula", "mandibula_r68", CubeListBuilder.create().texOffs(938, 263).addBox(-5.5F, 0.0F, -5.0F, 11.0F, 1.0F, 10.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(12.75F, 1.5F, -10.5F, -3.0972F, 0.0F, 2.8023F));
		osso(p, "mandibula", "mandibula_r69", CubeListBuilder.create().texOffs(286, 319).addBox(-5.5F, 0.0F, -4.5F, 11.0F, 1.0F, 9.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-11.1F, 1.5F, -19.0F, -3.0433F, 0.0F, -2.7564F));
		osso(p, "mandibula", "mandibula_r70", CubeListBuilder.create().texOffs(366, 319).addBox(-5.0F, 0.0F, -4.5F, 10.0F, 1.0F, 9.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-3.7F, 3.5F, -19.0F, -3.1299F, 0.0F, -3.0073F));
		osso(p, "mandibula", "mandibula_r71", CubeListBuilder.create().texOffs(404, 319).addBox(-5.0F, 0.0F, -4.5F, 10.0F, 1.0F, 9.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(3.7F, 3.5F, -19.0F, -3.1299F, 0.0F, 3.0073F));
		osso(p, "mandibula", "mandibula_r72", CubeListBuilder.create().texOffs(326, 319).addBox(-5.5F, 0.0F, -4.5F, 11.0F, 1.0F, 9.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(11.1F, 1.5F, -19.0F, -3.0433F, 0.0F, 2.7564F));
		osso(p, "mandibula", "mandibula_r73", CubeListBuilder.create().texOffs(984, 350).addBox(-5.5F, 0.0F, -3.5F, 11.0F, 1.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-8.55F, 1.5F, -26.0F, -2.9128F, 0.0F, -2.6571F));
		osso(p, "mandibula", "mandibula_r74", CubeListBuilder.create().texOffs(36, 359).addBox(-4.5F, 0.0F, -3.5F, 9.0F, 1.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.85F, 3.5F, -26.0F, -3.1128F, 0.0F, -2.9679F));
		osso(p, "mandibula", "mandibula_r75", CubeListBuilder.create().texOffs(68, 359).addBox(-4.5F, 0.0F, -3.5F, 9.0F, 1.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.85F, 3.5F, -26.0F, -3.1128F, 0.0F, 2.9679F));
		osso(p, "mandibula", "mandibula_r76", CubeListBuilder.create().texOffs(0, 359).addBox(-5.5F, 0.0F, -3.5F, 11.0F, 1.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(8.55F, 1.5F, -26.0F, -2.9128F, 0.0F, 2.6571F));
		osso(p, "mandibula", "mandibula_r77", CubeListBuilder.create().texOffs(0, 374).addBox(-4.5F, 0.0F, -2.5F, 9.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-5.4F, 1.3313F, -30.8F, -2.5863F, 0.0F, -2.5048F));
		osso(p, "mandibula", "mandibula_r78", CubeListBuilder.create().texOffs(360, 374).addBox(-3.5F, 0.0F, -2.5F, 7.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.8F, 3.1062F, -30.8F, -2.8635F, 0.0F, -2.8999F));
		osso(p, "mandibula", "mandibula_r79", CubeListBuilder.create().texOffs(384, 374).addBox(-3.5F, 0.0F, -2.5F, 7.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.8F, 3.1062F, -30.8F, -2.8635F, 0.0F, 2.8999F));
		osso(p, "mandibula", "mandibula_r80", CubeListBuilder.create().texOffs(28, 374).addBox(-4.5F, 0.0F, -2.5F, 9.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(5.4F, 1.3313F, -30.8F, -2.5863F, 0.0F, 2.5048F));
		osso(p, "mandibula", "mandibula_r81", CubeListBuilder.create().texOffs(998, 239).addBox(-1.0F, 0.0F, -5.5F, 2.0F, 1.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-19.1442F, -0.533F, -1.0922F, 3.1066F, 0.0615F, 2.091F));
		osso(p, "mandibula", "mandibula_r82", CubeListBuilder.create().texOffs(770, 251).addBox(-1.0F, 0.0F, -5.5F, 2.0F, 1.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-19.1442F, 0.333F, -1.0922F, 3.1066F, -0.0615F, 1.0506F));
		osso(p, "mandibula", "mandibula_r83", CubeListBuilder.create().texOffs(796, 251).addBox(-1.0F, 0.0F, -5.5F, 2.0F, 1.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-18.4F, 0.766F, -1.0F, -3.0899F, -0.1233F, 0.0F));
		osso(p, "mandibula", "mandibula_r84", CubeListBuilder.create().texOffs(822, 251).addBox(-1.0F, 0.0F, -5.5F, 2.0F, 1.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-17.6558F, 0.333F, -0.9078F, -3.0034F, -0.0615F, -1.0506F));
		osso(p, "mandibula", "mandibula_r85", CubeListBuilder.create().texOffs(848, 251).addBox(-1.0F, 0.0F, -5.5F, 2.0F, 1.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-17.6558F, -0.533F, -0.9078F, -3.0034F, 0.0615F, -2.091F));
		osso(p, "mandibula", "mandibula_r86", CubeListBuilder.create().texOffs(874, 251).addBox(-1.0F, 0.0F, -5.5F, 2.0F, 1.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-18.4F, -0.966F, -1.0F, -3.0899F, 0.1233F, -3.1416F));
	}

	private static void parte11(Map<String, PartDefinition> p) {
		osso(p, "mandibula", "mandibula_r87", CubeListBuilder.create().texOffs(996, 286).addBox(-1.5F, 0.0F, -5.0F, 3.0F, 1.0F, 10.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-18.1639F, -0.7279F, -10.7164F, 3.0163F, 0.0997F, 2.0849F));
		osso(p, "mandibula", "mandibula_r88", CubeListBuilder.create().texOffs(996, 297).addBox(-1.5F, 0.0F, -5.0F, 3.0F, 1.0F, 10.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-18.1639F, 0.5279F, -10.7164F, 3.0163F, -0.0997F, 1.0567F));
		osso(p, "mandibula", "mandibula_r89", CubeListBuilder.create().texOffs(308, 308).addBox(-1.5F, 0.0F, -5.0F, 3.0F, 1.0F, 10.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-17.1F, 1.1557F, -10.5F, -3.1132F, -0.2007F, 0.0F));
		osso(p, "mandibula", "mandibula_r90", CubeListBuilder.create().texOffs(334, 308).addBox(-1.5F, 0.0F, -5.0F, 3.0F, 1.0F, 10.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-16.0361F, 0.5279F, -10.2836F, -2.96F, -0.0997F, -1.0567F));
		osso(p, "mandibula", "mandibula_r91", CubeListBuilder.create().texOffs(360, 308).addBox(-1.5F, 0.0F, -5.0F, 3.0F, 1.0F, 10.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-16.0361F, -0.7279F, -10.2836F, -2.96F, 0.0997F, -2.0849F));
		osso(p, "mandibula", "mandibula_r92", CubeListBuilder.create().texOffs(386, 308).addBox(-1.5F, 0.0F, -5.0F, 3.0F, 1.0F, 10.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-17.1F, -1.3557F, -10.5F, -3.1132F, 0.2007F, -3.1416F));
		osso(p, "mandibula", "mandibula_r93", CubeListBuilder.create().texOffs(412, 308).addBox(-1.5F, 0.0F, -5.0F, 3.0F, 1.0F, 10.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-16.0543F, -0.8145F, -19.4289F, 2.856F, 0.1744F, 2.0648F));
		osso(p, "mandibula", "mandibula_r94", CubeListBuilder.create().texOffs(438, 308).addBox(-1.5F, 0.0F, -5.0F, 3.0F, 1.0F, 10.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-16.0543F, 0.6145F, -19.4289F, 2.856F, -0.1744F, 1.0768F));
		osso(p, "mandibula", "mandibula_r95", CubeListBuilder.create().texOffs(464, 308).addBox(-1.5F, 0.0F, -5.0F, 3.0F, 1.0F, 10.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-14.9F, 1.3289F, -19.0F, -3.1314F, -0.3557F, 0.0F));
		osso(p, "mandibula", "mandibula_r96", CubeListBuilder.create().texOffs(1000, 203).addBox(-1.5F, 0.0F, -4.5F, 3.0F, 1.0F, 9.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-13.7457F, 0.6145F, -18.5711F, -2.8364F, -0.1744F, -1.0768F));
		osso(p, "mandibula", "mandibula_r97", CubeListBuilder.create().texOffs(1000, 275).addBox(-1.5F, 0.0F, -4.5F, 3.0F, 1.0F, 9.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-13.7457F, -0.8145F, -18.5711F, -2.8364F, 0.1744F, -2.0648F));
		osso(p, "mandibula", "mandibula_r98", CubeListBuilder.create().texOffs(490, 308).addBox(-1.5F, 0.0F, -5.0F, 3.0F, 1.0F, 10.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-14.9F, -1.5289F, -19.0F, -3.1314F, 0.3557F, -3.1416F));
		osso(p, "mandibula", "mandibula_r99", CubeListBuilder.create().texOffs(816, 330).addBox(-1.5F, 0.0F, -4.5F, 3.0F, 1.0F, 9.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-12.5532F, -0.8361F, -26.6983F, 2.6173F, 0.278F, 2.0158F));
		osso(p, "mandibula", "mandibula_r100", CubeListBuilder.create().texOffs(840, 330).addBox(-1.5F, 0.0F, -4.5F, 3.0F, 1.0F, 9.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-12.5532F, 0.6361F, -26.6983F, 2.6173F, -0.278F, 1.1258F));
		osso(p, "mandibula", "mandibula_r101", CubeListBuilder.create().texOffs(1002, 340).addBox(-1.5F, 0.0F, -4.0F, 3.0F, 1.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-11.5F, 1.3722F, -26.0F, 3.1416F, -0.5855F, 0.0F));
		osso(p, "mandibula", "mandibula_r102", CubeListBuilder.create().texOffs(478, 350).addBox(-1.5F, 0.0F, -4.0F, 3.0F, 1.0F, 8.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-10.4468F, 0.6361F, -25.3017F, -2.6171F, -0.278F, -1.1258F));
		osso(p, "mandibula", "mandibula_r103", CubeListBuilder.create().texOffs(500, 350).addBox(-1.5F, 0.0F, -4.0F, 3.0F, 1.0F, 8.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-10.4468F, -0.8361F, -25.3017F, -2.6171F, 0.278F, -2.0158F));
		osso(p, "mandibula", "mandibula_r104", CubeListBuilder.create().texOffs(522, 350).addBox(-1.5F, 0.0F, -4.0F, 3.0F, 1.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-11.5F, -1.5722F, -26.0F, -3.1416F, 0.5855F, -3.1416F));
		osso(p, "mandibula", "mandibula_r105", CubeListBuilder.create().texOffs(296, 359).addBox(-1.5F, 0.0F, -3.5F, 3.0F, 1.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-8.1058F, -0.8361F, -31.7676F, 2.328F, 0.3905F, 1.9207F));
		osso(p, "mandibula", "mandibula_r106", CubeListBuilder.create().texOffs(316, 359).addBox(-1.5F, 0.0F, -3.5F, 3.0F, 1.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-8.1058F, 0.6361F, -31.7676F, 2.328F, -0.3905F, 1.2209F));
		osso(p, "mandibula", "mandibula_r107", CubeListBuilder.create().texOffs(336, 359).addBox(-1.5F, 0.0F, -3.5F, 3.0F, 1.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-7.3F, 1.3722F, -30.8F, 3.1416F, -0.8764F, 0.0F));
		osso(p, "mandibula", "mandibula_r108", CubeListBuilder.create().texOffs(320, 367).addBox(-1.5F, 0.0F, -3.0F, 3.0F, 1.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-6.4942F, 0.6361F, -29.8324F, -2.327F, -0.3905F, -1.2209F));
		osso(p, "mandibula", "mandibula_r109", CubeListBuilder.create().texOffs(338, 367).addBox(-1.5F, 0.0F, -3.0F, 3.0F, 1.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-6.4942F, -0.8361F, -29.8324F, -2.327F, 0.3905F, -1.9207F));
		osso(p, "mandibula", "mandibula_r110", CubeListBuilder.create().texOffs(356, 359).addBox(-1.5F, 0.0F, -3.5F, 3.0F, 1.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-7.3F, -1.5722F, -30.8F, -3.1416F, 0.8764F, -3.1416F));
		osso(p, "mandibula", "mandibula_r111", CubeListBuilder.create().texOffs(356, 367).addBox(-1.5F, 0.0F, -3.0F, 3.0F, 1.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-3.5665F, -0.8361F, -34.4696F, 1.9672F, 0.4781F, 1.779F));
		osso(p, "mandibula", "mandibula_r112", CubeListBuilder.create().texOffs(374, 367).addBox(-1.5F, 0.0F, -3.0F, 3.0F, 1.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-3.5665F, 0.6361F, -34.4696F, 1.9672F, -0.4781F, 1.3626F));
		osso(p, "mandibula", "mandibula_r113", CubeListBuilder.create().texOffs(408, 380).addBox(-1.5F, 0.0F, -2.5F, 3.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-3.1F, 1.3722F, -33.3F, 3.1416F, -1.1913F, 0.0F));
		osso(p, "mandibula", "mandibula_r114", CubeListBuilder.create().texOffs(424, 380).addBox(-1.5F, 0.0F, -2.5F, 3.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-2.6335F, 0.6361F, -32.1304F, -1.9601F, -0.4781F, -1.3626F));
		osso(p, "mandibula", "mandibula_r115", CubeListBuilder.create().texOffs(440, 380).addBox(-1.5F, 0.0F, -2.5F, 3.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.6335F, -0.8361F, -32.1304F, -1.9601F, 0.4781F, -1.779F));
		osso(p, "mandibula", "mandibula_r116", CubeListBuilder.create().texOffs(456, 380).addBox(-1.5F, 0.0F, -2.5F, 3.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-3.1F, -1.5722F, -33.3F, -3.1416F, 1.1913F, -3.1416F));
		osso(p, "mandibula", "mandibula_r117", CubeListBuilder.create().texOffs(42, 391).addBox(-1.5F, 0.0F, -2.0F, 3.0F, 1.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -0.8361F, -35.2437F, 1.5708F, 0.5129F, 1.5708F));
		osso(p, "mandibula", "mandibula_r118", CubeListBuilder.create().texOffs(56, 391).addBox(-1.5F, 0.0F, -2.0F, 3.0F, 1.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.6361F, -35.2437F, 1.5708F, -0.5129F, 1.5708F));
		osso(p, "mandibula", "mandibula_r119", CubeListBuilder.create().texOffs(626, 391).addBox(-1.5F, 0.0F, -1.5F, 3.0F, 1.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 1.3722F, -34.0F, 3.1416F, -1.5708F, 0.0F));
		osso(p, "mandibula", "mandibula_r120", CubeListBuilder.create().texOffs(638, 391).addBox(-1.5F, 0.0F, -1.5F, 3.0F, 1.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.6361F, -32.7563F, -1.5708F, -0.5129F, -1.5708F));
		osso(p, "mandibula", "mandibula_r121", CubeListBuilder.create().texOffs(650, 391).addBox(-1.5F, 0.0F, -1.5F, 3.0F, 1.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -0.8361F, -32.7563F, -1.5708F, 0.5129F, -1.5708F));
		osso(p, "mandibula", "mandibula_r122", CubeListBuilder.create().texOffs(662, 391).addBox(-1.5F, 0.0F, -1.5F, 3.0F, 1.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -1.5722F, -34.0F, 0.0F, 1.5708F, 0.0F));
		osso(p, "mandibula", "mandibula_r123", CubeListBuilder.create().texOffs(392, 367).addBox(-1.5F, 0.0F, -3.0F, 3.0F, 1.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(3.5665F, -0.8361F, -34.4696F, 1.1744F, 0.4781F, 1.3626F));
		osso(p, "mandibula", "mandibula_r124", CubeListBuilder.create().texOffs(410, 367).addBox(-1.5F, 0.0F, -3.0F, 3.0F, 1.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(3.5665F, 0.6361F, -34.4696F, 1.1744F, -0.4781F, 1.779F));
		osso(p, "mandibula", "mandibula_r125", CubeListBuilder.create().texOffs(472, 380).addBox(-1.5F, 0.0F, -2.5F, 3.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(3.1F, 1.3722F, -33.3F, 0.0F, -1.1913F, -3.1416F));
		osso(p, "mandibula", "mandibula_r126", CubeListBuilder.create().texOffs(488, 380).addBox(-1.5F, 0.0F, -2.5F, 3.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.6335F, 0.6361F, -32.1304F, -1.1815F, -0.4781F, -1.779F));
	}

	private static void parte12(Map<String, PartDefinition> p) {
		osso(p, "mandibula", "mandibula_r127", CubeListBuilder.create().texOffs(504, 380).addBox(-1.5F, 0.0F, -2.5F, 3.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.6335F, -0.8361F, -32.1304F, -1.1815F, 0.4781F, -1.3626F));
		osso(p, "mandibula", "mandibula_r128", CubeListBuilder.create().texOffs(520, 380).addBox(-1.5F, 0.0F, -2.5F, 3.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(3.1F, -1.5722F, -33.3F, 0.0F, 1.1913F, 0.0F));
		osso(p, "mandibula", "mandibula_r129", CubeListBuilder.create().texOffs(376, 359).addBox(-1.5F, 0.0F, -3.5F, 3.0F, 1.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(8.1058F, -0.8361F, -31.7676F, 0.8135F, 0.3905F, 1.2209F));
		osso(p, "mandibula", "mandibula_r130", CubeListBuilder.create().texOffs(396, 359).addBox(-1.5F, 0.0F, -3.5F, 3.0F, 1.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(8.1058F, 0.6361F, -31.7676F, 0.8135F, -0.3905F, 1.9207F));
		osso(p, "mandibula", "mandibula_r131", CubeListBuilder.create().texOffs(416, 359).addBox(-1.5F, 0.0F, -3.5F, 3.0F, 1.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(7.3F, 1.3722F, -30.8F, 0.0F, -0.8764F, -3.1416F));
		osso(p, "mandibula", "mandibula_r132", CubeListBuilder.create().texOffs(428, 367).addBox(-1.5F, 0.0F, -3.0F, 3.0F, 1.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(6.4942F, 0.6361F, -29.8324F, -0.8146F, -0.3905F, -1.9207F));
		osso(p, "mandibula", "mandibula_r133", CubeListBuilder.create().texOffs(446, 367).addBox(-1.5F, 0.0F, -3.0F, 3.0F, 1.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(6.4942F, -0.8361F, -29.8324F, -0.8146F, 0.3905F, -1.2209F));
		osso(p, "mandibula", "mandibula_r134", CubeListBuilder.create().texOffs(436, 359).addBox(-1.5F, 0.0F, -3.5F, 3.0F, 1.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(7.3F, -1.5722F, -30.8F, 0.0F, 0.8764F, 0.0F));
		osso(p, "mandibula", "mandibula_r135", CubeListBuilder.create().texOffs(864, 330).addBox(-1.5F, 0.0F, -4.5F, 3.0F, 1.0F, 9.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(12.5532F, -0.8361F, -26.6983F, 0.5243F, 0.278F, 1.1258F));
		osso(p, "mandibula", "mandibula_r136", CubeListBuilder.create().texOffs(888, 330).addBox(-1.5F, 0.0F, -4.5F, 3.0F, 1.0F, 9.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(12.5532F, 0.6361F, -26.6983F, 0.5243F, -0.278F, 2.0158F));
		osso(p, "mandibula", "mandibula_r137", CubeListBuilder.create().texOffs(544, 350).addBox(-1.5F, 0.0F, -4.0F, 3.0F, 1.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(11.5F, 1.3722F, -26.0F, 0.0F, -0.5855F, -3.1416F));
		osso(p, "mandibula", "mandibula_r138", CubeListBuilder.create().texOffs(566, 350).addBox(-1.5F, 0.0F, -4.0F, 3.0F, 1.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(10.4468F, 0.6361F, -25.3017F, -0.5245F, -0.278F, -2.0158F));
		osso(p, "mandibula", "mandibula_r139", CubeListBuilder.create().texOffs(588, 350).addBox(-1.5F, 0.0F, -4.0F, 3.0F, 1.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(10.4468F, -0.8361F, -25.3017F, -0.5245F, 0.278F, -1.1258F));
		osso(p, "mandibula", "mandibula_r140", CubeListBuilder.create().texOffs(610, 350).addBox(-1.5F, 0.0F, -4.0F, 3.0F, 1.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(11.5F, -1.5722F, -26.0F, 0.0F, 0.5855F, 0.0F));
		osso(p, "mandibula", "mandibula_r141", CubeListBuilder.create().texOffs(516, 308).addBox(-1.5F, 0.0F, -5.0F, 3.0F, 1.0F, 10.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(16.0543F, -0.8145F, -19.4289F, 0.2856F, 0.1744F, 1.0768F));
		osso(p, "mandibula", "mandibula_r142", CubeListBuilder.create().texOffs(542, 308).addBox(-1.5F, 0.0F, -5.0F, 3.0F, 1.0F, 10.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(16.0543F, 0.6145F, -19.4289F, 0.2856F, -0.1744F, 2.0648F));
		osso(p, "mandibula", "mandibula_r143", CubeListBuilder.create().texOffs(568, 308).addBox(-1.5F, 0.0F, -5.0F, 3.0F, 1.0F, 10.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(14.9F, 1.3289F, -19.0F, -0.0102F, -0.3557F, -3.1416F));
		osso(p, "mandibula", "mandibula_r144", CubeListBuilder.create().texOffs(912, 330).addBox(-1.5F, 0.0F, -4.5F, 3.0F, 1.0F, 9.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(13.7457F, 0.6145F, -18.5711F, -0.3052F, -0.1744F, -2.0648F));
		osso(p, "mandibula", "mandibula_r145", CubeListBuilder.create().texOffs(936, 330).addBox(-1.5F, 0.0F, -4.5F, 3.0F, 1.0F, 9.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(13.7457F, -0.8145F, -18.5711F, -0.3052F, 0.1744F, -1.0768F));
		osso(p, "mandibula", "mandibula_r146", CubeListBuilder.create().texOffs(594, 308).addBox(-1.5F, 0.0F, -5.0F, 3.0F, 1.0F, 10.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(14.9F, -1.5289F, -19.0F, -0.0102F, 0.3557F, 0.0F));
		osso(p, "mandibula", "mandibula_r147", CubeListBuilder.create().texOffs(620, 308).addBox(-1.5F, 0.0F, -5.0F, 3.0F, 1.0F, 10.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(18.1639F, -0.7279F, -10.7164F, 0.1253F, 0.0997F, 1.0567F));
		osso(p, "mandibula", "mandibula_r148", CubeListBuilder.create().texOffs(646, 308).addBox(-1.5F, 0.0F, -5.0F, 3.0F, 1.0F, 10.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(18.1639F, 0.5279F, -10.7164F, 0.1253F, -0.0997F, 2.0849F));
		osso(p, "mandibula", "mandibula_r149", CubeListBuilder.create().texOffs(672, 308).addBox(-1.5F, 0.0F, -5.0F, 3.0F, 1.0F, 10.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(17.1F, 1.1557F, -10.5F, -0.0284F, -0.2007F, -3.1416F));
		osso(p, "mandibula", "mandibula_r150", CubeListBuilder.create().texOffs(698, 308).addBox(-1.5F, 0.0F, -5.0F, 3.0F, 1.0F, 10.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(16.0361F, 0.5279F, -10.2836F, -0.1816F, -0.0997F, -2.0849F));
		osso(p, "mandibula", "mandibula_r151", CubeListBuilder.create().texOffs(724, 308).addBox(-1.5F, 0.0F, -5.0F, 3.0F, 1.0F, 10.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(16.0361F, -0.7279F, -10.2836F, -0.1816F, 0.0997F, -1.0567F));
		osso(p, "mandibula", "mandibula_r152", CubeListBuilder.create().texOffs(750, 308).addBox(-1.5F, 0.0F, -5.0F, 3.0F, 1.0F, 10.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(17.1F, -1.3557F, -10.5F, -0.0284F, 0.2007F, 0.0F));
		osso(p, "mandibula", "mandibula_r153", CubeListBuilder.create().texOffs(900, 251).addBox(-1.0F, 0.0F, -5.5F, 2.0F, 1.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(19.1442F, -0.533F, -1.0922F, 0.035F, 0.0615F, 1.0506F));
		osso(p, "mandibula", "mandibula_r154", CubeListBuilder.create().texOffs(926, 251).addBox(-1.0F, 0.0F, -5.5F, 2.0F, 1.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(19.1442F, 0.333F, -1.0922F, 0.035F, -0.0615F, 2.091F));
		osso(p, "mandibula", "mandibula_r155", CubeListBuilder.create().texOffs(952, 251).addBox(-1.0F, 0.0F, -5.5F, 2.0F, 1.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(18.4F, 0.766F, -1.0F, -0.0517F, -0.1233F, -3.1416F));
		osso(p, "mandibula", "mandibula_r156", CubeListBuilder.create().texOffs(978, 251).addBox(-1.0F, 0.0F, -5.5F, 2.0F, 1.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(17.6558F, 0.333F, -0.9078F, -0.1382F, -0.0615F, -2.091F));
		osso(p, "mandibula", "mandibula_r157", CubeListBuilder.create().texOffs(0, 263).addBox(-1.0F, 0.0F, -5.5F, 2.0F, 1.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(17.6558F, -0.533F, -0.9078F, -0.1382F, 0.0615F, -1.0506F));
		osso(p, "mandibula", "mandibula_r158", CubeListBuilder.create().texOffs(26, 263).addBox(-1.0F, 0.0F, -5.5F, 2.0F, 1.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(18.4F, -0.966F, -1.0F, -0.0517F, 0.1233F, 0.0F));
		osso(p, "mandibula", "mandibula_r159", CubeListBuilder.create().texOffs(1010, 308).addBox(-3.0F, -5.0F, -0.5F, 6.0F, 7.0F, 1.0F, new CubeDeformation(0.1F)), PartPose.offsetAndRotation(-16.2299F, -1.0F, -8.0817F, 0.0725F, -1.7471F, 0.0F));
		osso(p, "mandibula", "mandibula_r160", CubeListBuilder.create().texOffs(1010, 308).addBox(-3.0F, -5.0F, -0.5F, 6.0F, 7.0F, 1.0F, new CubeDeformation(0.13F)), PartPose.offsetAndRotation(-15.4653F, -1.0F, -12.3824F, -0.0143F, -1.7471F, 0.0F));
		osso(p, "mandibula", "mandibula_r161", CubeListBuilder.create().texOffs(1008, 330).addBox(-3.0F, -5.0F, -0.5F, 6.0F, 7.0F, 1.0F, new CubeDeformation(0.24F)), PartPose.offsetAndRotation(-14.3779F, -1.0F, -16.7774F, 0.0345F, -1.9076F, 0.0F));
		osso(p, "mandibula", "mandibula_r162", CubeListBuilder.create().texOffs(1008, 330).addBox(-3.0F, -5.0F, -0.5F, 6.0F, 7.0F, 1.0F, new CubeDeformation(0.09F)), PartPose.offsetAndRotation(-12.9304F, -1.0F, -20.9131F, -0.0447F, -1.9076F, 0.0F));
		osso(p, "mandibula", "mandibula_r163", CubeListBuilder.create().texOffs(1008, 330).addBox(-3.0F, -5.0F, -0.5F, 6.0F, 7.0F, 1.0F, new CubeDeformation(0.19F)), PartPose.offsetAndRotation(-11.1156F, -1.0F, -24.6265F, 0.1195F, -2.159F, 0.0F));
		osso(p, "mandibula", "mandibula_r164", CubeListBuilder.create().texOffs(536, 359).addBox(-3.0F, -5.0F, -0.5F, 6.0F, 7.0F, 1.0F, new CubeDeformation(0.16F)), PartPose.offsetAndRotation(-8.6082F, -1.0F, -28.3877F, -0.0901F, -2.159F, 0.0F));
		osso(p, "mandibula", "mandibula_r165", CubeListBuilder.create().texOffs(536, 359).addBox(-3.0F, -5.0F, -0.5F, 6.0F, 7.0F, 1.0F, new CubeDeformation(0.08F)), PartPose.offsetAndRotation(-5.6222F, -1.0F, -31.1091F, -0.0368F, -2.4557F, 0.0F));
		osso(p, "mandibula", "mandibula_r166", CubeListBuilder.create().texOffs(536, 359).addBox(-3.0F, -5.0F, -0.5F, 6.0F, 7.0F, 1.0F, new CubeDeformation(0.07F)), PartPose.offsetAndRotation(-1.6104F, -1.0F, -32.7642F, 0.1085F, -3.0665F, 0.0F));
	}

	private static void parte13(Map<String, PartDefinition> p) {
		osso(p, "mandibula", "mandibula_r167", CubeListBuilder.create().texOffs(536, 359).addBox(-3.0F, -5.0F, -0.5F, 6.0F, 7.0F, 1.0F, new CubeDeformation(0.26F)), PartPose.offsetAndRotation(1.5511F, -1.0F, -32.7687F, 0.0408F, 3.0665F, 0.0F));
		osso(p, "mandibula", "mandibula_r168", CubeListBuilder.create().texOffs(536, 359).addBox(-3.0F, -5.0F, -0.5F, 6.0F, 7.0F, 1.0F, new CubeDeformation(0.28F)), PartPose.offsetAndRotation(5.5879F, -1.0F, -31.1372F, 0.0697F, 2.4557F, 0.0F));
		osso(p, "mandibula", "mandibula_r169", CubeListBuilder.create().texOffs(536, 359).addBox(-3.0F, -5.0F, -0.5F, 6.0F, 7.0F, 1.0F, new CubeDeformation(-0.02F)), PartPose.offsetAndRotation(8.6305F, -1.0F, -28.3543F, 0.0857F, 2.159F, 0.0F));
		osso(p, "mandibula", "mandibula_r170", CubeListBuilder.create().texOffs(1008, 330).addBox(-3.0F, -5.0F, -0.5F, 6.0F, 7.0F, 1.0F, new CubeDeformation(0.11F)), PartPose.offsetAndRotation(11.2743F, -1.0F, -24.3885F, 0.086F, 2.159F, 0.0F));
		osso(p, "mandibula", "mandibula_r171", CubeListBuilder.create().texOffs(1008, 330).addBox(-3.0F, -5.0F, -0.5F, 6.0F, 7.0F, 1.0F, new CubeDeformation(0.11F)), PartPose.offsetAndRotation(13.065F, -1.0F, -20.5285F, -0.059F, 1.9076F, 0.0F));
		osso(p, "mandibula", "mandibula_r172", CubeListBuilder.create().texOffs(1008, 330).addBox(-3.0F, -5.0F, -0.5F, 6.0F, 7.0F, 1.0F, new CubeDeformation(0.2F)), PartPose.offsetAndRotation(14.3299F, -1.0F, -16.9145F, -0.0852F, 1.9076F, 0.0F));
		osso(p, "mandibula", "mandibula_r173", CubeListBuilder.create().texOffs(1010, 308).addBox(-3.0F, -5.0F, -0.5F, 6.0F, 7.0F, 1.0F, new CubeDeformation(-0.12F)), PartPose.offsetAndRotation(15.4739F, -1.0F, -12.3346F, 0.0094F, 1.7471F, 0.0F));
		osso(p, "mandibula", "mandibula_r174", CubeListBuilder.create().texOffs(1010, 308).addBox(-3.0F, -5.0F, -0.5F, 6.0F, 7.0F, 1.0F, new CubeDeformation(0.15F)), PartPose.offsetAndRotation(16.2241F, -1.0F, -8.1146F, 0.1192F, 1.7471F, 0.0F));
		osso(p, "tubarao", "corpo1", CubeListBuilder.create(), PartPose.offset(0.0F, 0.0F, -28.0F));
		osso(p, "corpo1", "corpo1_r1", CubeListBuilder.create().texOffs(520, 203).addBox(-4.5F, 0.0F, -5.5F, 9.0F, 1.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-7.3171F, -18.5711F, 5.0F, 0.0968F, 0.0F, -0.4107F));
		osso(p, "corpo1", "corpo1_r2", CubeListBuilder.create().texOffs(560, 203).addBox(-4.5F, 0.0F, -5.5F, 9.0F, 1.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-13.5202F, -14.2137F, 5.0F, 0.0968F, 0.0F, -0.8104F));
		osso(p, "corpo1", "corpo1_r3", CubeListBuilder.create().texOffs(600, 203).addBox(-4.5F, 0.0F, -5.5F, 9.0F, 1.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-17.6649F, -7.6924F, 5.0F, 0.0968F, 0.0F, -1.1955F));
		osso(p, "corpo1", "corpo1_r4", CubeListBuilder.create().texOffs(640, 203).addBox(-4.5F, 0.0F, -5.5F, 9.0F, 1.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-19.1204F, -0.08F, 5.0F, 0.0968F, 0.0F, -1.5708F));
		osso(p, "corpo1", "corpo1_r5", CubeListBuilder.create().texOffs(680, 203).addBox(-4.5F, 0.0F, -5.5F, 9.0F, 1.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-17.6649F, 7.3847F, 5.0F, 0.0962F, 0.0F, -1.9603F));
		osso(p, "corpo1", "corpo1_r6", CubeListBuilder.create().texOffs(720, 203).addBox(-4.5F, 0.0F, -5.5F, 9.0F, 1.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-13.5202F, 13.6451F, 5.0F, 0.0949F, 0.0F, -2.3516F));
		osso(p, "corpo1", "corpo1_r7", CubeListBuilder.create().texOffs(760, 203).addBox(-4.5F, 0.0F, -5.5F, 9.0F, 1.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-7.3171F, 17.8282F, 5.0F, 0.0935F, 0.0F, -2.7456F));
		osso(p, "corpo1", "corpo1_r8", CubeListBuilder.create().texOffs(800, 203).addBox(-4.5F, 0.0F, -5.5F, 9.0F, 1.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 19.2971F, 5.0F, 0.0929F, 0.0F, 3.1416F));
		osso(p, "corpo1", "corpo1_r9", CubeListBuilder.create().texOffs(840, 203).addBox(-4.5F, 0.0F, -5.5F, 9.0F, 1.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(7.3171F, 17.8282F, 5.0F, 0.0935F, 0.0F, 2.7456F));
		osso(p, "corpo1", "corpo1_r10", CubeListBuilder.create().texOffs(880, 203).addBox(-4.5F, 0.0F, -5.5F, 9.0F, 1.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(13.5202F, 13.6451F, 5.0F, 0.0949F, 0.0F, 2.3516F));
		osso(p, "corpo1", "corpo1_r11", CubeListBuilder.create().texOffs(920, 203).addBox(-4.5F, 0.0F, -5.5F, 9.0F, 1.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(17.6649F, 7.3847F, 5.0F, 0.0962F, 0.0F, 1.9603F));
		osso(p, "corpo1", "corpo1_r12", CubeListBuilder.create().texOffs(960, 203).addBox(-4.5F, 0.0F, -5.5F, 9.0F, 1.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(19.1204F, -0.08F, 5.0F, 0.0968F, 0.0F, 1.5708F));
		osso(p, "corpo1", "corpo1_r13", CubeListBuilder.create().texOffs(0, 215).addBox(-4.5F, 0.0F, -5.5F, 9.0F, 1.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(17.6649F, -7.6924F, 5.0F, 0.0968F, 0.0F, 1.1955F));
		osso(p, "corpo1", "corpo1_r14", CubeListBuilder.create().texOffs(40, 215).addBox(-4.5F, 0.0F, -5.5F, 9.0F, 1.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(13.5202F, -14.2137F, 5.0F, 0.0968F, 0.0F, 0.8104F));
		osso(p, "corpo1", "corpo1_r15", CubeListBuilder.create().texOffs(80, 215).addBox(-4.5F, 0.0F, -5.5F, 9.0F, 1.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(7.3171F, -18.5711F, 5.0F, 0.0968F, 0.0F, 0.4107F));
		osso(p, "corpo1", "corpo1_r16", CubeListBuilder.create().texOffs(120, 215).addBox(-4.5F, 0.0F, -5.5F, 9.0F, 1.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -20.1012F, 5.0F, 0.0968F, 0.0F, 0.0F));
		osso(p, "corpo1", "corpo1_r17", CubeListBuilder.create().texOffs(160, 215).addBox(-4.5F, 0.0F, -5.5F, 9.0F, 1.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-7.8039F, -19.7465F, 15.0F, 0.1561F, 0.0F, -0.4096F));
		osso(p, "corpo1", "corpo1_r18", CubeListBuilder.create().texOffs(826, 179).addBox(-5.0F, 0.0F, -5.5F, 10.0F, 1.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-14.4198F, -15.1133F, 15.0F, 0.156F, 0.0F, -0.8089F));
		osso(p, "corpo1", "corpo1_r19", CubeListBuilder.create().texOffs(868, 179).addBox(-5.0F, 0.0F, -5.5F, 10.0F, 1.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-18.8404F, -8.1793F, 15.0F, 0.1561F, 0.0F, -1.1944F));
		osso(p, "corpo1", "corpo1_r20", CubeListBuilder.create().texOffs(910, 179).addBox(-5.0F, 0.0F, -5.5F, 10.0F, 1.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-20.3927F, -0.085F, 15.0F, 0.1561F, 0.0F, -1.5708F));
		osso(p, "corpo1", "corpo1_r21", CubeListBuilder.create().texOffs(200, 215).addBox(-4.5F, 0.0F, -5.5F, 9.0F, 1.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-18.8404F, 7.8521F, 15.0F, 0.1552F, 0.0F, -1.9613F));
		osso(p, "corpo1", "corpo1_r22", CubeListBuilder.create().texOffs(240, 215).addBox(-4.5F, 0.0F, -5.5F, 9.0F, 1.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-14.4198F, 14.5088F, 15.0F, 0.153F, 0.0F, -2.3531F));
		osso(p, "corpo1", "corpo1_r23", CubeListBuilder.create().texOffs(280, 215).addBox(-4.5F, 0.0F, -5.5F, 9.0F, 1.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-7.8039F, 18.9567F, 15.0F, 0.1508F, 0.0F, -2.7467F));
		osso(p, "corpo1", "corpo1_r24", CubeListBuilder.create().texOffs(320, 215).addBox(-4.5F, 0.0F, -5.5F, 9.0F, 1.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 20.5185F, 15.0F, 0.1499F, 0.0F, 3.1416F));
		osso(p, "corpo1", "corpo1_r25", CubeListBuilder.create().texOffs(360, 215).addBox(-4.5F, 0.0F, -5.5F, 9.0F, 1.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(7.8039F, 18.9567F, 15.0F, 0.1508F, 0.0F, 2.7467F));
		osso(p, "corpo1", "corpo1_r26", CubeListBuilder.create().texOffs(400, 215).addBox(-4.5F, 0.0F, -5.5F, 9.0F, 1.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(14.4198F, 14.5088F, 15.0F, 0.153F, 0.0F, 2.3531F));
		osso(p, "corpo1", "corpo1_r27", CubeListBuilder.create().texOffs(440, 215).addBox(-4.5F, 0.0F, -5.5F, 9.0F, 1.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(18.8404F, 7.8521F, 15.0F, 0.1552F, 0.0F, 1.9613F));
		osso(p, "corpo1", "corpo1_r28", CubeListBuilder.create().texOffs(952, 179).addBox(-5.0F, 0.0F, -5.5F, 10.0F, 1.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(20.3927F, -0.085F, 15.0F, 0.1561F, 0.0F, 1.5708F));
		osso(p, "corpo1", "corpo1_r29", CubeListBuilder.create().texOffs(0, 191).addBox(-5.0F, 0.0F, -5.5F, 10.0F, 1.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(18.8404F, -8.1793F, 15.0F, 0.1561F, 0.0F, 1.1944F));
		osso(p, "corpo1", "corpo1_r30", CubeListBuilder.create().texOffs(42, 191).addBox(-5.0F, 0.0F, -5.5F, 10.0F, 1.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(14.4198F, -15.1133F, 15.0F, 0.156F, 0.0F, 0.8089F));
		osso(p, "corpo1", "corpo1_r31", CubeListBuilder.create().texOffs(480, 215).addBox(-4.5F, 0.0F, -5.5F, 9.0F, 1.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(7.8039F, -19.7465F, 15.0F, 0.1561F, 0.0F, 0.4096F));
	}

	private static void parte14(Map<String, PartDefinition> p) {
		osso(p, "corpo1", "corpo1_r32", CubeListBuilder.create().texOffs(520, 215).addBox(-4.5F, 0.0F, -5.5F, 9.0F, 1.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -21.3735F, 15.0F, 0.1561F, 0.0F, 0.0F));
		osso(p, "corpo1", "peitoral_esq1", CubeListBuilder.create(), PartPose.offsetAndRotation(-14.0F, 11.0F, 27.9F, 0.0F, 0.0F, -0.2793F));
		osso(p, "peitoral_esq1", "peitoral_esq1_r1", CubeListBuilder.create().texOffs(828, 92).addBox(-4.0F, 0.0F, -7.0F, 8.0F, 1.0F, 14.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-6.46F, -1.6157F, -8.4633F, 1.3681F, -0.7705F, -1.5708F));
		osso(p, "peitoral_esq1", "peitoral_esq1_r2", CubeListBuilder.create().texOffs(880, 31).addBox(-7.0F, 0.0F, -7.0F, 14.0F, 1.0F, 14.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-6.46F, -3.7699F, -2.1904F, 1.5077F, -1.4568F, -1.5708F));
		osso(p, "peitoral_esq1", "peitoral_esq1_r3", CubeListBuilder.create().texOffs(204, 31).addBox(-11.0F, 0.0F, -7.0F, 22.0F, 1.0F, 14.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-6.46F, -2.2404F, 11.9238F, -1.5945F, -1.3545F, 1.5708F));
		osso(p, "peitoral_esq1", "peitoral_esq1_r4", CubeListBuilder.create().texOffs(276, 31).addBox(-11.0F, 0.0F, -7.0F, 22.0F, 1.0F, 14.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-6.46F, 2.068F, 11.9238F, -1.5925F, 1.3371F, 1.5708F));
		osso(p, "peitoral_esq1", "peitoral_esq1_r5", CubeListBuilder.create().texOffs(936, 31).addBox(-7.0F, 0.0F, -7.0F, 14.0F, 1.0F, 14.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-6.46F, 3.7699F, -2.1904F, 1.5077F, 1.4568F, -1.5708F));
		osso(p, "peitoral_esq1", "peitoral_esq1_r6", CubeListBuilder.create().texOffs(872, 92).addBox(-4.0F, 0.0F, -7.0F, 8.0F, 1.0F, 14.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-6.46F, 1.6157F, -8.4633F, 1.3681F, 0.7705F, -1.5708F));
		osso(p, "peitoral_esq1", "peitoral_esq1_r7", CubeListBuilder.create().texOffs(916, 92).addBox(-4.0F, 0.0F, -7.0F, 8.0F, 1.0F, 14.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-19.38F, -1.377F, -4.0964F, 1.2689F, -0.7474F, -1.5708F));
		osso(p, "peitoral_esq1", "peitoral_esq1_r8", CubeListBuilder.create().texOffs(652, 47).addBox(-6.5F, 0.0F, -7.0F, 13.0F, 1.0F, 14.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-19.38F, -3.2131F, 1.0087F, 1.4906F, -1.4515F, -1.5708F));
		osso(p, "peitoral_esq1", "peitoral_esq1_r9", CubeListBuilder.create().texOffs(492, 31).addBox(-10.0F, 0.0F, -7.0F, 20.0F, 1.0F, 14.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-19.38F, -1.9095F, 12.4952F, -1.5773F, -1.3446F, 1.5708F));
		osso(p, "peitoral_esq1", "peitoral_esq1_r10", CubeListBuilder.create().texOffs(560, 31).addBox(-10.0F, 0.0F, -7.0F, 20.0F, 1.0F, 14.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-19.38F, 1.7626F, 12.4952F, -1.5737F, 1.3264F, 1.5708F));
		osso(p, "peitoral_esq1", "peitoral_esq1_r11", CubeListBuilder.create().texOffs(706, 47).addBox(-6.5F, 0.0F, -7.0F, 13.0F, 1.0F, 14.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-19.38F, 3.2131F, 1.0087F, 1.4906F, 1.4515F, -1.5708F));
		osso(p, "peitoral_esq1", "peitoral_esq1_r12", CubeListBuilder.create().texOffs(960, 92).addBox(-4.0F, 0.0F, -7.0F, 8.0F, 1.0F, 14.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-19.38F, 1.377F, -4.0964F, 1.2689F, 0.7474F, -1.5708F));
		osso(p, "peitoral_esq1", "peitoral_esq1_r13", CubeListBuilder.create().texOffs(322, 0).addBox(-4.5F, 0.0F, -8.0F, 9.0F, 1.0F, 16.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-32.68F, -1.1192F, 2.0462F, 1.187F, -0.7057F, -1.5708F));
		osso(p, "peitoral_esq1", "peitoral_esq1_r14", CubeListBuilder.create().texOffs(878, 0).addBox(-6.5F, 0.0F, -7.5F, 13.0F, 1.0F, 15.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-32.68F, -2.6114F, 5.8603F, 1.471F, -1.4411F, -1.5708F));
		osso(p, "peitoral_esq1", "peitoral_esq1_r15", CubeListBuilder.create().texOffs(750, 0).addBox(-8.5F, 0.0F, -7.5F, 17.0F, 1.0F, 15.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-32.68F, -1.5519F, 14.442F, -1.5479F, -1.3254F, 1.5708F));
		osso(p, "peitoral_esq1", "peitoral_esq1_r16", CubeListBuilder.create().texOffs(618, 0).addBox(-9.0F, 0.0F, -7.5F, 18.0F, 1.0F, 15.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-32.68F, 1.4325F, 14.442F, -1.5418F, 1.3059F, 1.5708F));
		osso(p, "peitoral_esq1", "peitoral_esq1_r17", CubeListBuilder.create().texOffs(934, 0).addBox(-6.5F, 0.0F, -7.5F, 13.0F, 1.0F, 15.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-32.68F, 2.6114F, 5.8603F, 1.471F, 1.4411F, -1.5708F));
		osso(p, "peitoral_esq1", "peitoral_esq1_r18", CubeListBuilder.create().texOffs(372, 0).addBox(-4.5F, 0.0F, -8.0F, 9.0F, 1.0F, 16.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-32.68F, 1.1192F, 2.0462F, 1.187F, 0.7057F, -1.5708F));
		osso(p, "peitoral_esq1", "peitoral_esq2", CubeListBuilder.create(), PartPose.offsetAndRotation(-38.0F, 0.0F, 8.8816F, 0.0F, 0.0F, -0.0873F));
		osso(p, "peitoral_esq2", "peitoral_esq2_r1", CubeListBuilder.create().texOffs(0, 107).addBox(-4.0F, 0.0F, -7.0F, 8.0F, 1.0F, 14.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-4.94F, -0.91F, -1.2293F, 1.1263F, -0.6684F, -1.5708F));
		osso(p, "peitoral_esq2", "peitoral_esq2_r2", CubeListBuilder.create().texOffs(802, 152).addBox(-6.0F, 0.0F, -6.0F, 12.0F, 1.0F, 12.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-4.94F, -2.1232F, 1.6447F, 1.4527F, -1.431F, -1.5708F));
		osso(p, "peitoral_esq2", "peitoral_esq2_r3", CubeListBuilder.create().texOffs(240, 152).addBox(-7.5F, 0.0F, -6.0F, 15.0F, 1.0F, 12.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-4.94F, -1.2618F, 8.1111F, -1.519F, -1.3069F, 1.5708F));
		osso(p, "peitoral_esq2", "peitoral_esq2_r4", CubeListBuilder.create().texOffs(294, 152).addBox(-7.5F, 0.0F, -6.0F, 15.0F, 1.0F, 12.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-4.94F, 1.1647F, 8.1111F, -1.5106F, 1.2861F, 1.5708F));
		osso(p, "peitoral_esq2", "peitoral_esq2_r5", CubeListBuilder.create().texOffs(850, 152).addBox(-6.0F, 0.0F, -6.0F, 12.0F, 1.0F, 12.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-4.94F, 2.1232F, 1.6447F, 1.4527F, 1.431F, -1.5708F));
		osso(p, "peitoral_esq2", "peitoral_esq2_r6", CubeListBuilder.create().texOffs(44, 107).addBox(-4.0F, 0.0F, -7.0F, 8.0F, 1.0F, 14.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-4.94F, 0.91F, -1.2293F, 1.1263F, 0.6684F, -1.5708F));
		osso(p, "peitoral_esq2", "peitoral_esq2_r7", CubeListBuilder.create().texOffs(930, 137).addBox(-3.5F, 0.0F, -6.5F, 7.0F, 1.0F, 13.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-15.96F, -0.6689F, 5.6581F, 1.0695F, -0.6314F, -1.5708F));
		osso(p, "peitoral_esq2", "peitoral_esq2_r8", CubeListBuilder.create().texOffs(0, 166).addBox(-5.5F, 0.0F, -6.0F, 11.0F, 1.0F, 12.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-15.96F, -1.5607F, 7.6146F, 1.4315F, -1.42F, -1.5708F));
		osso(p, "peitoral_esq2", "peitoral_esq2_r9", CubeListBuilder.create().texOffs(506, 152).addBox(-6.5F, 0.0F, -6.0F, 13.0F, 1.0F, 12.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-15.96F, -0.9275F, 12.0169F, -1.4877F, -1.2869F, 1.5708F));
		osso(p, "peitoral_esq2", "peitoral_esq2_r10", CubeListBuilder.create().texOffs(556, 152).addBox(-6.5F, 0.0F, -6.0F, 13.0F, 1.0F, 12.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-15.96F, 0.8562F, 12.0169F, -1.4767F, 1.2647F, 1.5708F));
		osso(p, "peitoral_esq2", "peitoral_esq2_r11", CubeListBuilder.create().texOffs(46, 166).addBox(-5.5F, 0.0F, -6.0F, 11.0F, 1.0F, 12.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-15.96F, 1.5607F, 7.6146F, 1.4315F, 1.42F, -1.5708F));
		osso(p, "peitoral_esq2", "peitoral_esq2_r12", CubeListBuilder.create().texOffs(970, 137).addBox(-3.5F, 0.0F, -6.5F, 7.0F, 1.0F, 13.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-15.96F, 0.6689F, 5.6581F, 1.0695F, 0.6314F, -1.5708F));
		osso(p, "peitoral_esq2", "peitoral_esq2_r13", CubeListBuilder.create().texOffs(504, 166).addBox(-3.0F, 0.0F, -6.0F, 6.0F, 1.0F, 12.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-25.84F, -0.43F, 12.4268F, 1.0313F, -0.6085F, -1.5708F));
		osso(p, "peitoral_esq2", "peitoral_esq2_r14", CubeListBuilder.create().texOffs(668, 275).addBox(-4.5F, 0.0F, -5.0F, 9.0F, 1.0F, 10.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-25.84F, -1.0033F, 13.6252F, 1.4123F, -1.4127F, -1.5708F));
		osso(p, "peitoral_esq2", "peitoral_esq2_r15", CubeListBuilder.create().texOffs(200, 275).addBox(-5.0F, 0.0F, -5.0F, 10.0F, 1.0F, 10.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-25.84F, -0.5963F, 16.3215F, -1.4675F, -1.2737F, 1.5708F));
		osso(p, "peitoral_esq2", "peitoral_esq2_r16", CubeListBuilder.create().texOffs(240, 275).addBox(-5.0F, 0.0F, -5.0F, 10.0F, 1.0F, 10.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-25.84F, 0.5504F, 16.3215F, -1.4545F, 1.2505F, 1.5708F));
		osso(p, "peitoral_esq2", "peitoral_esq2_r17", CubeListBuilder.create().texOffs(706, 275).addBox(-4.5F, 0.0F, -5.0F, 9.0F, 1.0F, 10.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-25.84F, 1.0033F, 13.6252F, 1.4123F, 1.4127F, -1.5708F));
		osso(p, "peitoral_esq2", "peitoral_esq2_r18", CubeListBuilder.create().texOffs(540, 166).addBox(-3.0F, 0.0F, -6.0F, 6.0F, 1.0F, 12.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-25.84F, 0.43F, 12.4268F, 1.0313F, 0.6085F, -1.5708F));
		osso(p, "peitoral_esq2", "peitoral_esq2_r19", CubeListBuilder.create().texOffs(128, 308).addBox(-2.5F, 0.0F, -5.0F, 5.0F, 1.0F, 10.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-34.2F, -0.1787F, 18.4831F, 1.033F, -0.6816F, -1.5708F));
	}

	private static void parte15(Map<String, PartDefinition> p) {
		osso(p, "peitoral_esq2", "peitoral_esq2_r20", CubeListBuilder.create().texOffs(862, 319).addBox(-3.5F, 0.0F, -4.5F, 7.0F, 1.0F, 9.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-34.2F, -0.417F, 19.0631F, 1.4007F, -1.4347F, -1.5708F));
		osso(p, "peitoral_esq2", "peitoral_esq2_r21", CubeListBuilder.create().texOffs(894, 319).addBox(-3.5F, 0.0F, -4.5F, 7.0F, 1.0F, 9.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-34.2F, -0.2478F, 20.3681F, -1.491F, -1.3137F, 1.5708F));
		osso(p, "peitoral_esq2", "peitoral_esq2_r22", CubeListBuilder.create().texOffs(926, 319).addBox(-3.5F, 0.0F, -4.5F, 7.0F, 1.0F, 9.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-34.2F, 0.2288F, 20.3681F, -1.4774F, 1.2933F, 1.5708F));
		osso(p, "peitoral_esq2", "peitoral_esq2_r23", CubeListBuilder.create().texOffs(958, 319).addBox(-3.5F, 0.0F, -4.5F, 7.0F, 1.0F, 9.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-34.2F, 0.417F, 19.0631F, 1.4007F, 1.4347F, -1.5708F));
		osso(p, "peitoral_esq2", "peitoral_esq2_r24", CubeListBuilder.create().texOffs(158, 308).addBox(-2.5F, 0.0F, -5.0F, 5.0F, 1.0F, 10.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-34.2F, 0.1787F, 18.4831F, 1.033F, 0.6816F, -1.5708F));
		osso(p, "corpo1", "peitoral_dir1", CubeListBuilder.create(), PartPose.offsetAndRotation(14.0F, 11.0F, 27.9F, 0.0F, 0.0F, 0.2793F));
		osso(p, "peitoral_dir1", "peitoral_dir1_r1", CubeListBuilder.create().texOffs(88, 107).addBox(-4.0F, 0.0F, -7.0F, 8.0F, 1.0F, 14.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(6.46F, -1.6157F, -8.4633F, 1.3681F, 0.7705F, 1.5708F));
		osso(p, "peitoral_dir1", "peitoral_dir1_r2", CubeListBuilder.create().texOffs(0, 47).addBox(-7.0F, 0.0F, -7.0F, 14.0F, 1.0F, 14.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(6.46F, -3.7699F, -2.1904F, 1.5077F, 1.4568F, 1.5708F));
		osso(p, "peitoral_dir1", "peitoral_dir1_r3", CubeListBuilder.create().texOffs(348, 31).addBox(-11.0F, 0.0F, -7.0F, 22.0F, 1.0F, 14.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(6.46F, -2.2404F, 11.9238F, -1.5945F, 1.3545F, -1.5708F));
		osso(p, "peitoral_dir1", "peitoral_dir1_r4", CubeListBuilder.create().texOffs(420, 31).addBox(-11.0F, 0.0F, -7.0F, 22.0F, 1.0F, 14.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(6.46F, 2.068F, 11.9238F, -1.5925F, -1.3371F, -1.5708F));
		osso(p, "peitoral_dir1", "peitoral_dir1_r5", CubeListBuilder.create().texOffs(56, 47).addBox(-7.0F, 0.0F, -7.0F, 14.0F, 1.0F, 14.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(6.46F, 3.7699F, -2.1904F, 1.5077F, -1.4568F, 1.5708F));
		osso(p, "peitoral_dir1", "peitoral_dir1_r6", CubeListBuilder.create().texOffs(132, 107).addBox(-4.0F, 0.0F, -7.0F, 8.0F, 1.0F, 14.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(6.46F, 1.6157F, -8.4633F, 1.3681F, -0.7705F, 1.5708F));
		osso(p, "peitoral_dir1", "peitoral_dir1_r7", CubeListBuilder.create().texOffs(176, 107).addBox(-4.0F, 0.0F, -7.0F, 8.0F, 1.0F, 14.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(19.38F, -1.377F, -4.0964F, 1.2689F, 0.7474F, 1.5708F));
		osso(p, "peitoral_dir1", "peitoral_dir1_r8", CubeListBuilder.create().texOffs(760, 47).addBox(-6.5F, 0.0F, -7.0F, 13.0F, 1.0F, 14.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(19.38F, -3.2131F, 1.0087F, 1.4906F, 1.4515F, 1.5708F));
		osso(p, "peitoral_dir1", "peitoral_dir1_r9", CubeListBuilder.create().texOffs(628, 31).addBox(-10.0F, 0.0F, -7.0F, 20.0F, 1.0F, 14.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(19.38F, -1.9095F, 12.4952F, -1.5773F, 1.3446F, -1.5708F));
		osso(p, "peitoral_dir1", "peitoral_dir1_r10", CubeListBuilder.create().texOffs(696, 31).addBox(-10.0F, 0.0F, -7.0F, 20.0F, 1.0F, 14.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(19.38F, 1.7626F, 12.4952F, -1.5737F, -1.3264F, -1.5708F));
		osso(p, "peitoral_dir1", "peitoral_dir1_r11", CubeListBuilder.create().texOffs(814, 47).addBox(-6.5F, 0.0F, -7.0F, 13.0F, 1.0F, 14.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(19.38F, 3.2131F, 1.0087F, 1.4906F, -1.4515F, 1.5708F));
		osso(p, "peitoral_dir1", "peitoral_dir1_r12", CubeListBuilder.create().texOffs(220, 107).addBox(-4.0F, 0.0F, -7.0F, 8.0F, 1.0F, 14.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(19.38F, 1.377F, -4.0964F, 1.2689F, -0.7474F, 1.5708F));
		osso(p, "peitoral_dir1", "peitoral_dir1_r13", CubeListBuilder.create().texOffs(422, 0).addBox(-4.5F, 0.0F, -8.0F, 9.0F, 1.0F, 16.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(32.68F, -1.1192F, 2.0462F, 1.187F, 0.7057F, 1.5708F));
		osso(p, "peitoral_dir1", "peitoral_dir1_r14", CubeListBuilder.create().texOffs(0, 31).addBox(-6.5F, 0.0F, -7.5F, 13.0F, 1.0F, 15.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(32.68F, -2.6114F, 5.8603F, 1.471F, 1.4411F, 1.5708F));
		osso(p, "peitoral_dir1", "peitoral_dir1_r15", CubeListBuilder.create().texOffs(814, 0).addBox(-8.5F, 0.0F, -7.5F, 17.0F, 1.0F, 15.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(32.68F, -1.5519F, 14.442F, -1.5479F, 1.3254F, -1.5708F));
		osso(p, "peitoral_dir1", "peitoral_dir1_r16", CubeListBuilder.create().texOffs(684, 0).addBox(-9.0F, 0.0F, -7.5F, 18.0F, 1.0F, 15.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(32.68F, 1.4325F, 14.442F, -1.5418F, -1.3059F, -1.5708F));
		osso(p, "peitoral_dir1", "peitoral_dir1_r17", CubeListBuilder.create().texOffs(56, 31).addBox(-6.5F, 0.0F, -7.5F, 13.0F, 1.0F, 15.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(32.68F, 2.6114F, 5.8603F, 1.471F, -1.4411F, 1.5708F));
		osso(p, "peitoral_dir1", "peitoral_dir1_r18", CubeListBuilder.create().texOffs(472, 0).addBox(-4.5F, 0.0F, -8.0F, 9.0F, 1.0F, 16.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(32.68F, 1.1192F, 2.0462F, 1.187F, -0.7057F, 1.5708F));
		osso(p, "peitoral_dir1", "peitoral_dir2", CubeListBuilder.create(), PartPose.offsetAndRotation(38.0F, 0.0F, 8.8816F, 0.0F, 0.0F, 0.0873F));
		osso(p, "peitoral_dir2", "peitoral_dir2_r1", CubeListBuilder.create().texOffs(264, 107).addBox(-4.0F, 0.0F, -7.0F, 8.0F, 1.0F, 14.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(4.94F, -0.91F, -1.2293F, 1.1263F, 0.6684F, 1.5708F));
		osso(p, "peitoral_dir2", "peitoral_dir2_r2", CubeListBuilder.create().texOffs(898, 152).addBox(-6.0F, 0.0F, -6.0F, 12.0F, 1.0F, 12.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(4.94F, -2.1232F, 1.6447F, 1.4527F, 1.431F, 1.5708F));
		osso(p, "peitoral_dir2", "peitoral_dir2_r3", CubeListBuilder.create().texOffs(348, 152).addBox(-7.5F, 0.0F, -6.0F, 15.0F, 1.0F, 12.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(4.94F, -1.2618F, 8.1111F, -1.519F, 1.3069F, -1.5708F));
		osso(p, "peitoral_dir2", "peitoral_dir2_r4", CubeListBuilder.create().texOffs(402, 152).addBox(-7.5F, 0.0F, -6.0F, 15.0F, 1.0F, 12.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(4.94F, 1.1647F, 8.1111F, -1.5106F, -1.2861F, -1.5708F));
		osso(p, "peitoral_dir2", "peitoral_dir2_r5", CubeListBuilder.create().texOffs(946, 152).addBox(-6.0F, 0.0F, -6.0F, 12.0F, 1.0F, 12.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(4.94F, 2.1232F, 1.6447F, 1.4527F, -1.431F, 1.5708F));
		osso(p, "peitoral_dir2", "peitoral_dir2_r6", CubeListBuilder.create().texOffs(308, 107).addBox(-4.0F, 0.0F, -7.0F, 8.0F, 1.0F, 14.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(4.94F, 0.91F, -1.2293F, 1.1263F, -0.6684F, 1.5708F));
		osso(p, "peitoral_dir2", "peitoral_dir2_r7", CubeListBuilder.create().texOffs(0, 152).addBox(-3.5F, 0.0F, -6.5F, 7.0F, 1.0F, 13.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(15.96F, -0.6689F, 5.6581F, 1.0695F, 0.6314F, 1.5708F));
		osso(p, "peitoral_dir2", "peitoral_dir2_r8", CubeListBuilder.create().texOffs(92, 166).addBox(-5.5F, 0.0F, -6.0F, 11.0F, 1.0F, 12.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(15.96F, -1.5607F, 7.6146F, 1.4315F, 1.42F, 1.5708F));
		osso(p, "peitoral_dir2", "peitoral_dir2_r9", CubeListBuilder.create().texOffs(606, 152).addBox(-6.5F, 0.0F, -6.0F, 13.0F, 1.0F, 12.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(15.96F, -0.9275F, 12.0169F, -1.4877F, 1.2869F, -1.5708F));
		osso(p, "peitoral_dir2", "peitoral_dir2_r10", CubeListBuilder.create().texOffs(656, 152).addBox(-6.5F, 0.0F, -6.0F, 13.0F, 1.0F, 12.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(15.96F, 0.8562F, 12.0169F, -1.4767F, -1.2647F, -1.5708F));
		osso(p, "peitoral_dir2", "peitoral_dir2_r11", CubeListBuilder.create().texOffs(138, 166).addBox(-5.5F, 0.0F, -6.0F, 11.0F, 1.0F, 12.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(15.96F, 1.5607F, 7.6146F, 1.4315F, -1.42F, 1.5708F));
		osso(p, "peitoral_dir2", "peitoral_dir2_r12", CubeListBuilder.create().texOffs(40, 152).addBox(-3.5F, 0.0F, -6.5F, 7.0F, 1.0F, 13.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(15.96F, 0.6689F, 5.6581F, 1.0695F, -0.6314F, 1.5708F));
		osso(p, "peitoral_dir2", "peitoral_dir2_r13", CubeListBuilder.create().texOffs(576, 166).addBox(-3.0F, 0.0F, -6.0F, 6.0F, 1.0F, 12.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(25.84F, -0.43F, 12.4268F, 1.0313F, 0.6085F, 1.5708F));
		osso(p, "peitoral_dir2", "peitoral_dir2_r14", CubeListBuilder.create().texOffs(744, 275).addBox(-4.5F, 0.0F, -5.0F, 9.0F, 1.0F, 10.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(25.84F, -1.0033F, 13.6252F, 1.4123F, 1.4127F, 1.5708F));
		osso(p, "peitoral_dir2", "peitoral_dir2_r15", CubeListBuilder.create().texOffs(280, 275).addBox(-5.0F, 0.0F, -5.0F, 10.0F, 1.0F, 10.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(25.84F, -0.5963F, 16.3215F, -1.4675F, 1.2737F, -1.5708F));
	}

	private static void parte16(Map<String, PartDefinition> p) {
		osso(p, "peitoral_dir2", "peitoral_dir2_r16", CubeListBuilder.create().texOffs(320, 275).addBox(-5.0F, 0.0F, -5.0F, 10.0F, 1.0F, 10.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(25.84F, 0.5504F, 16.3215F, -1.4545F, -1.2505F, -1.5708F));
		osso(p, "peitoral_dir2", "peitoral_dir2_r17", CubeListBuilder.create().texOffs(782, 275).addBox(-4.5F, 0.0F, -5.0F, 9.0F, 1.0F, 10.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(25.84F, 1.0033F, 13.6252F, 1.4123F, -1.4127F, 1.5708F));
		osso(p, "peitoral_dir2", "peitoral_dir2_r18", CubeListBuilder.create().texOffs(612, 166).addBox(-3.0F, 0.0F, -6.0F, 6.0F, 1.0F, 12.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(25.84F, 0.43F, 12.4268F, 1.0313F, -0.6085F, 1.5708F));
		osso(p, "peitoral_dir2", "peitoral_dir2_r19", CubeListBuilder.create().texOffs(188, 308).addBox(-2.5F, 0.0F, -5.0F, 5.0F, 1.0F, 10.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(34.2F, -0.1787F, 18.4831F, 1.033F, 0.6816F, 1.5708F));
		osso(p, "peitoral_dir2", "peitoral_dir2_r20", CubeListBuilder.create().texOffs(990, 319).addBox(-3.5F, 0.0F, -4.5F, 7.0F, 1.0F, 9.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(34.2F, -0.417F, 19.0631F, 1.4007F, 1.4347F, 1.5708F));
		osso(p, "peitoral_dir2", "peitoral_dir2_r21", CubeListBuilder.create().texOffs(0, 330).addBox(-3.5F, 0.0F, -4.5F, 7.0F, 1.0F, 9.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(34.2F, -0.2478F, 20.3681F, -1.491F, 1.3137F, -1.5708F));
		osso(p, "peitoral_dir2", "peitoral_dir2_r22", CubeListBuilder.create().texOffs(32, 330).addBox(-3.5F, 0.0F, -4.5F, 7.0F, 1.0F, 9.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(34.2F, 0.2288F, 20.3681F, -1.4774F, -1.2933F, -1.5708F));
		osso(p, "peitoral_dir2", "peitoral_dir2_r23", CubeListBuilder.create().texOffs(64, 330).addBox(-3.5F, 0.0F, -4.5F, 7.0F, 1.0F, 9.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(34.2F, 0.417F, 19.0631F, 1.4007F, -1.4347F, 1.5708F));
		osso(p, "peitoral_dir2", "peitoral_dir2_r24", CubeListBuilder.create().texOffs(218, 308).addBox(-2.5F, 0.0F, -5.0F, 5.0F, 1.0F, 10.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(34.2F, 0.1787F, 18.4831F, 1.033F, -0.6816F, 1.5708F));
		osso(p, "corpo1", "corpo2", CubeListBuilder.create(), PartPose.offset(0.0F, 0.0F, 20.0F));
		osso(p, "corpo2", "corpo2_r1", CubeListBuilder.create().texOffs(964, 47).addBox(-5.0F, 0.0F, -7.0F, 10.0F, 1.0F, 14.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-8.0367F, -20.3017F, 3.5F, 0.0852F, 0.0F, -0.409F));
		osso(p, "corpo2", "corpo2_r2", CubeListBuilder.create().texOffs(0, 62).addBox(-5.0F, 0.0F, -7.0F, 10.0F, 1.0F, 14.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-14.85F, -15.5383F, 3.5F, 0.0848F, 0.0F, -0.808F));
		osso(p, "corpo2", "corpo2_r3", CubeListBuilder.create().texOffs(48, 62).addBox(-5.0F, 0.0F, -7.0F, 10.0F, 1.0F, 14.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-19.4024F, -8.4093F, 3.5F, 0.0844F, 0.0F, -1.1939F));
		osso(p, "corpo2", "corpo2_r4", CubeListBuilder.create().texOffs(96, 62).addBox(-5.0F, 0.0F, -7.0F, 10.0F, 1.0F, 14.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-21.001F, -0.0874F, 3.5F, 0.0842F, 0.0F, -1.5708F));
		osso(p, "corpo2", "corpo2_r5", CubeListBuilder.create().texOffs(144, 62).addBox(-5.0F, 0.0F, -7.0F, 10.0F, 1.0F, 14.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-19.4024F, 8.0729F, 3.5F, 0.0839F, 0.0F, -1.9619F));
		osso(p, "corpo2", "corpo2_r6", CubeListBuilder.create().texOffs(192, 62).addBox(-5.0F, 0.0F, -7.0F, 10.0F, 1.0F, 14.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-14.85F, 14.9167F, 3.5F, 0.0831F, 0.0F, -2.354F));
		osso(p, "corpo2", "corpo2_r7", CubeListBuilder.create().texOffs(644, 92).addBox(-4.5F, 0.0F, -7.0F, 9.0F, 1.0F, 14.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-8.0367F, 19.4897F, 3.5F, 0.0823F, 0.0F, -2.7473F));
		osso(p, "corpo2", "corpo2_r8", CubeListBuilder.create().texOffs(690, 92).addBox(-4.5F, 0.0F, -7.0F, 9.0F, 1.0F, 14.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 21.0955F, 3.5F, 0.082F, 0.0F, 3.1416F));
		osso(p, "corpo2", "corpo2_r9", CubeListBuilder.create().texOffs(736, 92).addBox(-4.5F, 0.0F, -7.0F, 9.0F, 1.0F, 14.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(8.0367F, 19.4897F, 3.5F, 0.0823F, 0.0F, 2.7473F));
		osso(p, "corpo2", "corpo2_r10", CubeListBuilder.create().texOffs(240, 62).addBox(-5.0F, 0.0F, -7.0F, 10.0F, 1.0F, 14.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(14.85F, 14.9167F, 3.5F, 0.0831F, 0.0F, 2.354F));
		osso(p, "corpo2", "corpo2_r11", CubeListBuilder.create().texOffs(288, 62).addBox(-5.0F, 0.0F, -7.0F, 10.0F, 1.0F, 14.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(19.4024F, 8.0729F, 3.5F, 0.0839F, 0.0F, 1.9619F));
		osso(p, "corpo2", "corpo2_r12", CubeListBuilder.create().texOffs(336, 62).addBox(-5.0F, 0.0F, -7.0F, 10.0F, 1.0F, 14.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(21.001F, -0.0874F, 3.5F, 0.0842F, 0.0F, 1.5708F));
		osso(p, "corpo2", "corpo2_r13", CubeListBuilder.create().texOffs(384, 62).addBox(-5.0F, 0.0F, -7.0F, 10.0F, 1.0F, 14.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(19.4024F, -8.4093F, 3.5F, 0.0844F, 0.0F, 1.1939F));
		osso(p, "corpo2", "corpo2_r14", CubeListBuilder.create().texOffs(432, 62).addBox(-5.0F, 0.0F, -7.0F, 10.0F, 1.0F, 14.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(14.85F, -15.5383F, 3.5F, 0.0848F, 0.0F, 0.808F));
		osso(p, "corpo2", "corpo2_r15", CubeListBuilder.create().texOffs(480, 62).addBox(-5.0F, 0.0F, -7.0F, 10.0F, 1.0F, 14.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(8.0367F, -20.3017F, 3.5F, 0.0852F, 0.0F, 0.409F));
		osso(p, "corpo2", "corpo2_r16", CubeListBuilder.create().texOffs(782, 92).addBox(-4.5F, 0.0F, -7.0F, 9.0F, 1.0F, 14.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -21.9744F, 3.5F, 0.0854F, 0.0F, 0.0F));
		osso(p, "corpo2", "corpo2_r17", CubeListBuilder.create().texOffs(406, 179).addBox(-5.0F, 0.0F, -5.5F, 10.0F, 1.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-8.1991F, -20.7006F, 15.0F, -0.0249F, 0.0F, -0.4088F));
		osso(p, "corpo2", "corpo2_r18", CubeListBuilder.create().texOffs(448, 179).addBox(-5.0F, 0.0F, -5.5F, 10.0F, 1.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-15.15F, -15.8435F, 15.0F, -0.0249F, 0.0F, -0.8078F));
		osso(p, "corpo2", "corpo2_r19", CubeListBuilder.create().texOffs(490, 179).addBox(-5.0F, 0.0F, -5.5F, 10.0F, 1.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-19.7945F, -8.5745F, 15.0F, -0.0249F, 0.0F, -1.1937F));
		osso(p, "corpo2", "corpo2_r20", CubeListBuilder.create().texOffs(532, 179).addBox(-5.0F, 0.0F, -5.5F, 10.0F, 1.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-21.4254F, -0.0891F, 15.0F, -0.0249F, 0.0F, -1.5708F));
		osso(p, "corpo2", "corpo2_r21", CubeListBuilder.create().texOffs(574, 179).addBox(-5.0F, 0.0F, -5.5F, 10.0F, 1.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-19.7945F, 8.2315F, 15.0F, -0.0247F, 0.0F, -1.9621F));
		osso(p, "corpo2", "corpo2_r22", CubeListBuilder.create().texOffs(280, 203).addBox(-4.5F, 0.0F, -5.5F, 9.0F, 1.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-15.15F, 15.2098F, 15.0F, -0.0244F, 0.0F, -2.3542F));
		osso(p, "corpo2", "corpo2_r23", CubeListBuilder.create().texOffs(320, 203).addBox(-4.5F, 0.0F, -5.5F, 9.0F, 1.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-8.1991F, 19.8726F, 15.0F, -0.024F, 0.0F, -2.7475F));
		osso(p, "corpo2", "corpo2_r24", CubeListBuilder.create().texOffs(360, 203).addBox(-4.5F, 0.0F, -5.5F, 9.0F, 1.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 21.5099F, 15.0F, -0.0239F, 0.0F, 3.1416F));
		osso(p, "corpo2", "corpo2_r25", CubeListBuilder.create().texOffs(400, 203).addBox(-4.5F, 0.0F, -5.5F, 9.0F, 1.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(8.1991F, 19.8726F, 15.0F, -0.024F, 0.0F, 2.7475F));
		osso(p, "corpo2", "corpo2_r26", CubeListBuilder.create().texOffs(440, 203).addBox(-4.5F, 0.0F, -5.5F, 9.0F, 1.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(15.15F, 15.2098F, 15.0F, -0.0244F, 0.0F, 2.3542F));
		osso(p, "corpo2", "corpo2_r27", CubeListBuilder.create().texOffs(616, 179).addBox(-5.0F, 0.0F, -5.5F, 10.0F, 1.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(19.7945F, 8.2315F, 15.0F, -0.0247F, 0.0F, 1.9621F));
		osso(p, "corpo2", "corpo2_r28", CubeListBuilder.create().texOffs(658, 179).addBox(-5.0F, 0.0F, -5.5F, 10.0F, 1.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(21.4254F, -0.0891F, 15.0F, -0.0249F, 0.0F, 1.5708F));
		osso(p, "corpo2", "corpo2_r29", CubeListBuilder.create().texOffs(700, 179).addBox(-5.0F, 0.0F, -5.5F, 10.0F, 1.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(19.7945F, -8.5745F, 15.0F, -0.0249F, 0.0F, 1.1937F));
		osso(p, "corpo2", "corpo2_r30", CubeListBuilder.create().texOffs(742, 179).addBox(-5.0F, 0.0F, -5.5F, 10.0F, 1.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(15.15F, -15.8435F, 15.0F, -0.0249F, 0.0F, 0.8078F));
	}

	private static void parte17(Map<String, PartDefinition> p) {
		osso(p, "corpo2", "corpo2_r31", CubeListBuilder.create().texOffs(784, 179).addBox(-5.0F, 0.0F, -5.5F, 10.0F, 1.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(8.1991F, -20.7006F, 15.0F, -0.0249F, 0.0F, 0.4088F));
		osso(p, "corpo2", "corpo2_r32", CubeListBuilder.create().texOffs(480, 203).addBox(-4.5F, 0.0F, -5.5F, 9.0F, 1.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -22.4062F, 15.0F, -0.0249F, 0.0F, 0.0F));
		osso(p, "corpo2", "corpo3", CubeListBuilder.create(), PartPose.offset(0.0F, 0.0F, 20.0F));
		osso(p, "corpo3", "corpo3_r1", CubeListBuilder.create().texOffs(0, 92).addBox(-4.5F, 0.0F, -7.0F, 9.0F, 1.0F, 14.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-8.0395F, -20.3084F, 3.5F, -0.0093F, 0.0F, -0.409F));
		osso(p, "corpo3", "corpo3_r2", CubeListBuilder.create().texOffs(46, 92).addBox(-4.5F, 0.0F, -7.0F, 9.0F, 1.0F, 14.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-14.855F, -15.5433F, 3.5F, -0.0097F, 0.0F, -0.808F));
		osso(p, "corpo3", "corpo3_r3", CubeListBuilder.create().texOffs(868, 47).addBox(-5.0F, 0.0F, -7.0F, 10.0F, 1.0F, 14.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-19.409F, -8.412F, 3.5F, -0.0101F, 0.0F, -1.1939F));
		osso(p, "corpo3", "corpo3_r4", CubeListBuilder.create().texOffs(92, 92).addBox(-4.5F, 0.0F, -7.0F, 9.0F, 1.0F, 14.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-21.0082F, -0.0874F, 3.5F, -0.0102F, 0.0F, -1.5708F));
		osso(p, "corpo3", "corpo3_r5", CubeListBuilder.create().texOffs(138, 92).addBox(-4.5F, 0.0F, -7.0F, 9.0F, 1.0F, 14.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-19.409F, 8.0755F, 3.5F, -0.01F, 0.0F, -1.9619F));
		osso(p, "corpo3", "corpo3_r6", CubeListBuilder.create().texOffs(184, 92).addBox(-4.5F, 0.0F, -7.0F, 9.0F, 1.0F, 14.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-14.855F, 14.9216F, 3.5F, -0.0095F, 0.0F, -2.354F));
		osso(p, "corpo3", "corpo3_r7", CubeListBuilder.create().texOffs(230, 92).addBox(-4.5F, 0.0F, -7.0F, 9.0F, 1.0F, 14.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-8.0395F, 19.496F, 3.5F, -0.0089F, 0.0F, -2.7473F));
		osso(p, "corpo3", "corpo3_r8", CubeListBuilder.create().texOffs(276, 92).addBox(-4.5F, 0.0F, -7.0F, 9.0F, 1.0F, 14.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 21.1023F, 3.5F, -0.0087F, 0.0F, 3.1416F));
		osso(p, "corpo3", "corpo3_r9", CubeListBuilder.create().texOffs(322, 92).addBox(-4.5F, 0.0F, -7.0F, 9.0F, 1.0F, 14.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(8.0395F, 19.496F, 3.5F, -0.0089F, 0.0F, 2.7473F));
		osso(p, "corpo3", "corpo3_r10", CubeListBuilder.create().texOffs(368, 92).addBox(-4.5F, 0.0F, -7.0F, 9.0F, 1.0F, 14.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(14.855F, 14.9216F, 3.5F, -0.0095F, 0.0F, 2.354F));
		osso(p, "corpo3", "corpo3_r11", CubeListBuilder.create().texOffs(414, 92).addBox(-4.5F, 0.0F, -7.0F, 9.0F, 1.0F, 14.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(19.409F, 8.0755F, 3.5F, -0.01F, 0.0F, 1.9619F));
		osso(p, "corpo3", "corpo3_r12", CubeListBuilder.create().texOffs(460, 92).addBox(-4.5F, 0.0F, -7.0F, 9.0F, 1.0F, 14.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(21.0082F, -0.0874F, 3.5F, -0.0102F, 0.0F, 1.5708F));
		osso(p, "corpo3", "corpo3_r13", CubeListBuilder.create().texOffs(916, 47).addBox(-5.0F, 0.0F, -7.0F, 10.0F, 1.0F, 14.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(19.409F, -8.412F, 3.5F, -0.0101F, 0.0F, 1.1939F));
		osso(p, "corpo3", "corpo3_r14", CubeListBuilder.create().texOffs(506, 92).addBox(-4.5F, 0.0F, -7.0F, 9.0F, 1.0F, 14.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(14.855F, -15.5433F, 3.5F, -0.0097F, 0.0F, 0.808F));
		osso(p, "corpo3", "corpo3_r15", CubeListBuilder.create().texOffs(552, 92).addBox(-4.5F, 0.0F, -7.0F, 9.0F, 1.0F, 14.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(8.0395F, -20.3084F, 3.5F, -0.0093F, 0.0F, 0.409F));
		osso(p, "corpo3", "corpo3_r16", CubeListBuilder.create().texOffs(598, 92).addBox(-4.5F, 0.0F, -7.0F, 9.0F, 1.0F, 14.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -21.9816F, 3.5F, -0.0091F, 0.0F, 0.0F));
		osso(p, "corpo3", "corpo3_r17", CubeListBuilder.create().texOffs(724, 191).addBox(-4.5F, 0.0F, -5.5F, 9.0F, 1.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-7.9594F, -20.1218F, 15.0F, -0.0286F, 0.0F, -0.4093F));
		osso(p, "corpo3", "corpo3_r18", CubeListBuilder.create().texOffs(764, 191).addBox(-4.5F, 0.0F, -5.5F, 9.0F, 1.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-14.707F, -15.4006F, 15.0F, -0.0286F, 0.0F, -0.8084F));
		osso(p, "corpo3", "corpo3_r19", CubeListBuilder.create().texOffs(322, 179).addBox(-5.0F, 0.0F, -5.5F, 10.0F, 1.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-19.2157F, -8.3347F, 15.0F, -0.0286F, 0.0F, -1.1941F));
		osso(p, "corpo3", "corpo3_r20", CubeListBuilder.create().texOffs(804, 191).addBox(-4.5F, 0.0F, -5.5F, 9.0F, 1.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-20.7989F, -0.0866F, 15.0F, -0.0286F, 0.0F, -1.5708F));
		osso(p, "corpo3", "corpo3_r21", CubeListBuilder.create().texOffs(844, 191).addBox(-4.5F, 0.0F, -5.5F, 9.0F, 1.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-19.2157F, 8.0013F, 15.0F, -0.0284F, 0.0F, -1.9616F));
		osso(p, "corpo3", "corpo3_r22", CubeListBuilder.create().texOffs(884, 191).addBox(-4.5F, 0.0F, -5.5F, 9.0F, 1.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-14.707F, 14.7845F, 15.0F, -0.028F, 0.0F, -2.3536F));
		osso(p, "corpo3", "corpo3_r23", CubeListBuilder.create().texOffs(924, 191).addBox(-4.5F, 0.0F, -5.5F, 9.0F, 1.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-7.9594F, 19.3169F, 15.0F, -0.0276F, 0.0F, -2.747F));
		osso(p, "corpo3", "corpo3_r24", CubeListBuilder.create().texOffs(964, 191).addBox(-4.5F, 0.0F, -5.5F, 9.0F, 1.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 20.9085F, 15.0F, -0.0274F, 0.0F, 3.1416F));
		osso(p, "corpo3", "corpo3_r25", CubeListBuilder.create().texOffs(0, 203).addBox(-4.5F, 0.0F, -5.5F, 9.0F, 1.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(7.9594F, 19.3169F, 15.0F, -0.0276F, 0.0F, 2.747F));
		osso(p, "corpo3", "corpo3_r26", CubeListBuilder.create().texOffs(40, 203).addBox(-4.5F, 0.0F, -5.5F, 9.0F, 1.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(14.707F, 14.7845F, 15.0F, -0.028F, 0.0F, 2.3536F));
		osso(p, "corpo3", "corpo3_r27", CubeListBuilder.create().texOffs(80, 203).addBox(-4.5F, 0.0F, -5.5F, 9.0F, 1.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(19.2157F, 8.0013F, 15.0F, -0.0284F, 0.0F, 1.9616F));
		osso(p, "corpo3", "corpo3_r28", CubeListBuilder.create().texOffs(120, 203).addBox(-4.5F, 0.0F, -5.5F, 9.0F, 1.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(20.7989F, -0.0866F, 15.0F, -0.0286F, 0.0F, 1.5708F));
		osso(p, "corpo3", "corpo3_r29", CubeListBuilder.create().texOffs(364, 179).addBox(-5.0F, 0.0F, -5.5F, 10.0F, 1.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(19.2157F, -8.3347F, 15.0F, -0.0286F, 0.0F, 1.1941F));
		osso(p, "corpo3", "corpo3_r30", CubeListBuilder.create().texOffs(160, 203).addBox(-4.5F, 0.0F, -5.5F, 9.0F, 1.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(14.707F, -15.4006F, 15.0F, -0.0286F, 0.0F, 0.8084F));
		osso(p, "corpo3", "corpo3_r31", CubeListBuilder.create().texOffs(200, 203).addBox(-4.5F, 0.0F, -5.5F, 9.0F, 1.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(7.9594F, -20.1218F, 15.0F, -0.0286F, 0.0F, 0.4093F));
		osso(p, "corpo3", "corpo3_r32", CubeListBuilder.create().texOffs(240, 203).addBox(-4.5F, 0.0F, -5.5F, 9.0F, 1.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -21.7797F, 15.0F, -0.0286F, 0.0F, 0.0F));
		osso(p, "corpo3", "corpo3_r33", CubeListBuilder.create().texOffs(848, 340).addBox(-4.0F, 0.0F, -4.0F, 8.0F, 1.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.2775F, -20.6F, 5.413F, 1.3479F, 0.9627F, 0.0F));
		osso(p, "corpo3", "corpo3_r34", CubeListBuilder.create().texOffs(536, 340).addBox(-7.0F, 0.0F, -4.0F, 14.0F, 1.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.9808F, -20.6F, 12.7532F, 1.5137F, 1.4936F, 0.0F));
		osso(p, "corpo3", "corpo3_r35", CubeListBuilder.create().texOffs(48, 340).addBox(-15.5F, 0.0F, -4.0F, 31.0F, 1.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.7715F, -20.6F, 29.2686F, -1.6877F, 1.4234F, 3.1416F));
		osso(p, "corpo3", "corpo3_r36", CubeListBuilder.create().texOffs(126, 340).addBox(-15.5F, 0.0F, -4.0F, 31.0F, 1.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.6352F, -20.6F, 29.2686F, -1.6923F, -1.4113F, 3.1416F));
		osso(p, "corpo3", "corpo3_r37", CubeListBuilder.create().texOffs(580, 340).addBox(-7.0F, 0.0F, -4.0F, 14.0F, 1.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.9808F, -20.6F, 12.7532F, 1.5137F, -1.4936F, 0.0F));
	}

	private static void parte18(Map<String, PartDefinition> p) {
		osso(p, "corpo3", "corpo3_r38", CubeListBuilder.create().texOffs(880, 340).addBox(-4.0F, 0.0F, -4.0F, 8.0F, 1.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.2775F, -20.6F, 5.413F, 1.3479F, -0.9627F, 0.0F));
		osso(p, "corpo3", "corpo3_r39", CubeListBuilder.create().texOffs(726, 319).addBox(-4.0F, 0.0F, -4.5F, 8.0F, 1.0F, 9.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.1146F, -27.8F, 8.5851F, 1.238F, 0.883F, 0.0F));
		osso(p, "corpo3", "corpo3_r40", CubeListBuilder.create().texOffs(624, 340).addBox(-6.0F, 0.0F, -4.0F, 12.0F, 1.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.6007F, -27.8F, 14.0115F, 1.4921F, 1.4798F, 0.0F));
		osso(p, "corpo3", "corpo3_r41", CubeListBuilder.create().texOffs(324, 340).addBox(-11.0F, 0.0F, -4.0F, 22.0F, 1.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.5456F, -27.8F, 26.2209F, -1.646F, 1.3973F, 3.1416F));
		osso(p, "corpo3", "corpo3_r42", CubeListBuilder.create().texOffs(384, 340).addBox(-11.0F, 0.0F, -4.0F, 22.0F, 1.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.4267F, -27.8F, 26.2209F, -1.6471F, -1.3831F, 3.1416F));
		osso(p, "corpo3", "corpo3_r43", CubeListBuilder.create().texOffs(664, 340).addBox(-6.0F, 0.0F, -4.0F, 12.0F, 1.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.6007F, -27.8F, 14.0115F, 1.4921F, -1.4798F, 0.0F));
		osso(p, "corpo3", "corpo3_r44", CubeListBuilder.create().texOffs(760, 319).addBox(-4.0F, 0.0F, -4.5F, 8.0F, 1.0F, 9.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.1146F, -27.8F, 8.5851F, 1.238F, -0.883F, 0.0F));
		osso(p, "corpo3", "corpo3_r45", CubeListBuilder.create().texOffs(820, 275).addBox(-4.0F, 0.0F, -5.0F, 8.0F, 1.0F, 10.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.9273F, -35.72F, 13.1545F, 1.1421F, 0.7939F, 0.0F));
		osso(p, "corpo3", "corpo3_r46", CubeListBuilder.create().texOffs(556, 263).addBox(-6.0F, 0.0F, -5.0F, 12.0F, 1.0F, 10.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.1636F, -35.72F, 16.927F, 1.4671F, 1.462F, 0.0F));
		osso(p, "corpo3", "corpo3_r47", CubeListBuilder.create().texOffs(364, 263).addBox(-7.5F, 0.0F, -5.0F, 15.0F, 1.0F, 10.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.2858F, -35.72F, 25.415F, -1.5983F, 1.364F, 3.1416F));
		osso(p, "corpo3", "corpo3_r48", CubeListBuilder.create().texOffs(414, 263).addBox(-7.5F, 0.0F, -5.0F, 15.0F, 1.0F, 10.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.1869F, -35.72F, 25.415F, -1.5953F, -1.3474F, 3.1416F));
		osso(p, "corpo3", "corpo3_r49", CubeListBuilder.create().texOffs(600, 263).addBox(-6.0F, 0.0F, -5.0F, 12.0F, 1.0F, 10.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.1636F, -35.72F, 16.927F, 1.4671F, -1.462F, 0.0F));
		osso(p, "corpo3", "corpo3_r50", CubeListBuilder.create().texOffs(856, 275).addBox(-4.0F, 0.0F, -5.0F, 8.0F, 1.0F, 10.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.9273F, -35.72F, 13.1545F, 1.1421F, -0.7939F, 0.0F));
		osso(p, "corpo3", "corpo3_r51", CubeListBuilder.create().texOffs(360, 227).addBox(-3.5F, 0.0F, -5.5F, 7.0F, 1.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.7108F, -44.36F, 19.0469F, 1.0459F, 0.7021F, 0.0F));
		osso(p, "corpo3", "corpo3_r52", CubeListBuilder.create().texOffs(728, 263).addBox(-5.5F, 0.0F, -5.0F, 11.0F, 1.0F, 10.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.6585F, -44.36F, 21.4521F, 1.4328F, 1.4402F, 0.0F));
		osso(p, "corpo3", "corpo3_r53", CubeListBuilder.create().texOffs(464, 263).addBox(-6.5F, 0.0F, -5.0F, 13.0F, 1.0F, 10.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.9856F, -44.36F, 26.8637F, -1.53F, 1.3238F, 3.1416F));
		osso(p, "corpo3", "corpo3_r54", CubeListBuilder.create().texOffs(510, 263).addBox(-6.5F, 0.0F, -5.0F, 13.0F, 1.0F, 10.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.9098F, -44.36F, 26.8637F, -1.5212F, -1.3041F, 3.1416F));
		osso(p, "corpo3", "corpo3_r55", CubeListBuilder.create().texOffs(770, 263).addBox(-5.5F, 0.0F, -5.0F, 11.0F, 1.0F, 10.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.6585F, -44.36F, 21.4521F, 1.4328F, -1.4402F, 0.0F));
		osso(p, "corpo3", "corpo3_r56", CubeListBuilder.create().texOffs(396, 227).addBox(-3.5F, 0.0F, -5.5F, 7.0F, 1.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.7108F, -44.36F, 19.0469F, 1.0459F, -0.7021F, 0.0F));
		osso(p, "corpo3", "corpo3_r57", CubeListBuilder.create().texOffs(432, 227).addBox(-3.5F, 0.0F, -5.5F, 7.0F, 1.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.4733F, -53.0F, 25.8009F, 0.9792F, 0.6583F, 0.0F));
		osso(p, "corpo3", "corpo3_r58", CubeListBuilder.create().texOffs(120, 275).addBox(-5.0F, 0.0F, -5.0F, 10.0F, 1.0F, 10.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.1045F, -53.0F, 27.2652F, 1.4002F, 1.4281F, 0.0F));
		osso(p, "corpo3", "corpo3_r59", CubeListBuilder.create().texOffs(812, 263).addBox(-5.5F, 0.0F, -5.0F, 11.0F, 1.0F, 10.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.6564F, -53.0F, 30.5597F, -1.4649F, 1.3016F, 3.1416F));
		osso(p, "corpo3", "corpo3_r60", CubeListBuilder.create().texOffs(854, 263).addBox(-5.5F, 0.0F, -5.0F, 11.0F, 1.0F, 10.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.6059F, -53.0F, 30.5597F, -1.4507F, -1.2804F, 3.1416F));
		osso(p, "corpo3", "corpo3_r61", CubeListBuilder.create().texOffs(160, 275).addBox(-5.0F, 0.0F, -5.0F, 10.0F, 1.0F, 10.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.1045F, -53.0F, 27.2652F, 1.4002F, -1.4281F, 0.0F));
		osso(p, "corpo3", "corpo3_r62", CubeListBuilder.create().texOffs(468, 227).addBox(-3.5F, 0.0F, -5.5F, 7.0F, 1.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.4733F, -53.0F, 25.8009F, 0.9792F, -0.6583F, 0.0F));
		osso(p, "corpo3", "corpo3_r63", CubeListBuilder.create().texOffs(180, 286).addBox(-3.5F, 0.0F, -5.0F, 7.0F, 1.0F, 10.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.1965F, -61.16F, 32.7614F, 1.0088F, 0.8218F, 0.0F));
		osso(p, "corpo3", "corpo3_r64", CubeListBuilder.create().texOffs(514, 319).addBox(-4.5F, 0.0F, -4.5F, 9.0F, 1.0F, 9.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.4585F, -61.16F, 33.6067F, 1.3969F, 1.4679F, 0.0F));
		osso(p, "corpo3", "corpo3_r65", CubeListBuilder.create().texOffs(550, 319).addBox(-4.5F, 0.0F, -4.5F, 9.0F, 1.0F, 9.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.2725F, -61.16F, 35.5088F, -1.4933F, 1.375F, 3.1416F));
		osso(p, "corpo3", "corpo3_r66", CubeListBuilder.create().texOffs(586, 319).addBox(-4.5F, 0.0F, -4.5F, 9.0F, 1.0F, 9.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.2515F, -61.16F, 35.5088F, -1.4787F, -1.3591F, 3.1416F));
		osso(p, "corpo3", "corpo3_r67", CubeListBuilder.create().texOffs(622, 319).addBox(-4.5F, 0.0F, -4.5F, 9.0F, 1.0F, 9.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.4585F, -61.16F, 33.6067F, 1.3969F, -1.4679F, 0.0F));
		osso(p, "corpo3", "corpo3_r68", CubeListBuilder.create().texOffs(214, 286).addBox(-3.5F, 0.0F, -5.0F, 7.0F, 1.0F, 10.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.1965F, -61.16F, 32.7614F, 1.0088F, -0.8218F, 0.0F));
		osso(p, "corpo3", "corpo4", CubeListBuilder.create(), PartPose.offset(0.0F, 0.0F, 20.0F));
		osso(p, "corpo4", "corpo4_r1", CubeListBuilder.create().texOffs(276, 77).addBox(-4.5F, 0.0F, -7.0F, 9.0F, 1.0F, 14.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-7.8132F, -19.7621F, 3.5F, 0.0017F, 0.0F, -0.4094F));
		osso(p, "corpo4", "corpo4_r2", CubeListBuilder.create().texOffs(322, 77).addBox(-4.5F, 0.0F, -7.0F, 9.0F, 1.0F, 14.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-14.4369F, -15.1252F, 3.5F, 0.0013F, 0.0F, -0.8087F));
		osso(p, "corpo4", "corpo4_r3", CubeListBuilder.create().texOffs(368, 77).addBox(-4.5F, 0.0F, -7.0F, 9.0F, 1.0F, 14.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-18.8628F, -8.1857F, 3.5F, 0.0009F, 0.0F, -1.1943F));
		osso(p, "corpo4", "corpo4_r4", CubeListBuilder.create().texOffs(414, 77).addBox(-4.5F, 0.0F, -7.0F, 9.0F, 1.0F, 14.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-20.4169F, -0.0851F, 3.5F, 0.0007F, 0.0F, -1.5708F));
		osso(p, "corpo4", "corpo4_r5", CubeListBuilder.create().texOffs(460, 77).addBox(-4.5F, 0.0F, -7.0F, 9.0F, 1.0F, 14.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-18.8628F, 7.8583F, 3.5F, 0.0009F, 0.0F, -1.9615F));
		osso(p, "corpo4", "corpo4_r6", CubeListBuilder.create().texOffs(506, 77).addBox(-4.5F, 0.0F, -7.0F, 9.0F, 1.0F, 14.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-14.4369F, 14.5202F, 3.5F, 0.0012F, 0.0F, -2.3533F));
		osso(p, "corpo4", "corpo4_r7", CubeListBuilder.create().texOffs(552, 77).addBox(-4.5F, 0.0F, -7.0F, 9.0F, 1.0F, 14.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-7.8132F, 18.9716F, 3.5F, 0.0016F, 0.0F, -2.7469F));
		osso(p, "corpo4", "corpo4_r8", CubeListBuilder.create().texOffs(598, 77).addBox(-4.5F, 0.0F, -7.0F, 9.0F, 1.0F, 14.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 20.5347F, 3.5F, 0.0018F, 0.0F, 3.1416F));
	}

	private static void parte19(Map<String, PartDefinition> p) {
		osso(p, "corpo4", "corpo4_r9", CubeListBuilder.create().texOffs(644, 77).addBox(-4.5F, 0.0F, -7.0F, 9.0F, 1.0F, 14.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(7.8132F, 18.9716F, 3.5F, 0.0016F, 0.0F, 2.7469F));
		osso(p, "corpo4", "corpo4_r10", CubeListBuilder.create().texOffs(690, 77).addBox(-4.5F, 0.0F, -7.0F, 9.0F, 1.0F, 14.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(14.4369F, 14.5202F, 3.5F, 0.0012F, 0.0F, 2.3533F));
		osso(p, "corpo4", "corpo4_r11", CubeListBuilder.create().texOffs(736, 77).addBox(-4.5F, 0.0F, -7.0F, 9.0F, 1.0F, 14.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(18.8628F, 7.8583F, 3.5F, 0.0009F, 0.0F, 1.9615F));
		osso(p, "corpo4", "corpo4_r12", CubeListBuilder.create().texOffs(782, 77).addBox(-4.5F, 0.0F, -7.0F, 9.0F, 1.0F, 14.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(20.4169F, -0.0851F, 3.5F, 0.0007F, 0.0F, 1.5708F));
		osso(p, "corpo4", "corpo4_r13", CubeListBuilder.create().texOffs(828, 77).addBox(-4.5F, 0.0F, -7.0F, 9.0F, 1.0F, 14.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(18.8628F, -8.1857F, 3.5F, 0.0009F, 0.0F, 1.1943F));
		osso(p, "corpo4", "corpo4_r14", CubeListBuilder.create().texOffs(874, 77).addBox(-4.5F, 0.0F, -7.0F, 9.0F, 1.0F, 14.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(14.4369F, -15.1252F, 3.5F, 0.0013F, 0.0F, 0.8087F));
		osso(p, "corpo4", "corpo4_r15", CubeListBuilder.create().texOffs(920, 77).addBox(-4.5F, 0.0F, -7.0F, 9.0F, 1.0F, 14.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(7.8132F, -19.7621F, 3.5F, 0.0017F, 0.0F, 0.4094F));
		osso(p, "corpo4", "corpo4_r16", CubeListBuilder.create().texOffs(966, 77).addBox(-4.5F, 0.0F, -7.0F, 9.0F, 1.0F, 14.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -21.3903F, 3.5F, 0.0018F, 0.0F, 0.0F));
		osso(p, "corpo4", "corpo4_r17", CubeListBuilder.create().texOffs(84, 191).addBox(-4.5F, 0.0F, -5.5F, 9.0F, 1.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-7.5079F, -19.0318F, 15.0F, -0.1591F, 0.0F, -0.4102F));
		osso(p, "corpo4", "corpo4_r18", CubeListBuilder.create().texOffs(124, 191).addBox(-4.5F, 0.0F, -5.5F, 9.0F, 1.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-13.8728F, -14.5663F, 15.0F, -0.1591F, 0.0F, -0.8098F));
		osso(p, "corpo4", "corpo4_r19", CubeListBuilder.create().texOffs(164, 191).addBox(-4.5F, 0.0F, -5.5F, 9.0F, 1.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-18.1256F, -7.8832F, 15.0F, -0.1591F, 0.0F, -1.195F));
		osso(p, "corpo4", "corpo4_r20", CubeListBuilder.create().texOffs(204, 191).addBox(-4.5F, 0.0F, -5.5F, 9.0F, 1.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-19.619F, -0.082F, 15.0F, -0.1591F, 0.0F, -1.5708F));
		osso(p, "corpo4", "corpo4_r21", CubeListBuilder.create().texOffs(244, 191).addBox(-4.5F, 0.0F, -5.5F, 9.0F, 1.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-18.1256F, 7.5679F, 15.0F, -0.1582F, 0.0F, -1.9607F));
		osso(p, "corpo4", "corpo4_r22", CubeListBuilder.create().texOffs(284, 191).addBox(-4.5F, 0.0F, -5.5F, 9.0F, 1.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-13.8728F, 13.9836F, 15.0F, -0.156F, 0.0F, -2.3522F));
		osso(p, "corpo4", "corpo4_r23", CubeListBuilder.create().texOffs(324, 191).addBox(-4.5F, 0.0F, -5.5F, 9.0F, 1.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-7.5079F, 18.2705F, 15.0F, -0.1538F, 0.0F, -2.7461F));
		osso(p, "corpo4", "corpo4_r24", CubeListBuilder.create().texOffs(364, 191).addBox(-4.5F, 0.0F, -5.5F, 9.0F, 1.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 19.7758F, 15.0F, -0.1529F, 0.0F, 3.1416F));
		osso(p, "corpo4", "corpo4_r25", CubeListBuilder.create().texOffs(404, 191).addBox(-4.5F, 0.0F, -5.5F, 9.0F, 1.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(7.5079F, 18.2705F, 15.0F, -0.1538F, 0.0F, 2.7461F));
		osso(p, "corpo4", "corpo4_r26", CubeListBuilder.create().texOffs(444, 191).addBox(-4.5F, 0.0F, -5.5F, 9.0F, 1.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(13.8728F, 13.9836F, 15.0F, -0.156F, 0.0F, 2.3522F));
		osso(p, "corpo4", "corpo4_r27", CubeListBuilder.create().texOffs(484, 191).addBox(-4.5F, 0.0F, -5.5F, 9.0F, 1.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(18.1256F, 7.5679F, 15.0F, -0.1582F, 0.0F, 1.9607F));
		osso(p, "corpo4", "corpo4_r28", CubeListBuilder.create().texOffs(524, 191).addBox(-4.5F, 0.0F, -5.5F, 9.0F, 1.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(19.619F, -0.082F, 15.0F, -0.1591F, 0.0F, 1.5708F));
		osso(p, "corpo4", "corpo4_r29", CubeListBuilder.create().texOffs(564, 191).addBox(-4.5F, 0.0F, -5.5F, 9.0F, 1.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(18.1256F, -7.8832F, 15.0F, -0.1591F, 0.0F, 1.195F));
		osso(p, "corpo4", "corpo4_r30", CubeListBuilder.create().texOffs(604, 191).addBox(-4.5F, 0.0F, -5.5F, 9.0F, 1.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(13.8728F, -14.5663F, 15.0F, -0.1591F, 0.0F, 0.8098F));
		osso(p, "corpo4", "corpo4_r31", CubeListBuilder.create().texOffs(644, 191).addBox(-4.5F, 0.0F, -5.5F, 9.0F, 1.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(7.5079F, -19.0318F, 15.0F, -0.1591F, 0.0F, 0.4102F));
		osso(p, "corpo4", "corpo4_r32", CubeListBuilder.create().texOffs(684, 191).addBox(-4.5F, 0.0F, -5.5F, 9.0F, 1.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -20.5998F, 15.0F, -0.1591F, 0.0F, 0.0F));
		osso(p, "corpo4", "corpo5", CubeListBuilder.create(), PartPose.offset(0.0F, 0.0F, 20.0F));
		osso(p, "corpo5", "corpo5_r1", CubeListBuilder.create().texOffs(528, 62).addBox(-4.5F, 0.0F, -7.0F, 9.0F, 1.0F, 14.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-6.8064F, -17.3315F, 3.5F, -0.2043F, 0.0F, -0.4119F));
		osso(p, "corpo5", "corpo5_r2", CubeListBuilder.create().texOffs(574, 62).addBox(-4.5F, 0.0F, -7.0F, 9.0F, 1.0F, 14.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-12.5766F, -13.2649F, 3.5F, -0.2046F, 0.0F, -0.812F));
		osso(p, "corpo5", "corpo5_r3", CubeListBuilder.create().texOffs(620, 62).addBox(-4.5F, 0.0F, -7.0F, 9.0F, 1.0F, 14.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-16.4322F, -7.1789F, 3.5F, -0.205F, 0.0F, -1.1966F));
		osso(p, "corpo5", "corpo5_r4", CubeListBuilder.create().texOffs(666, 62).addBox(-4.5F, 0.0F, -7.0F, 9.0F, 1.0F, 14.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-17.786F, -0.0746F, 3.5F, -0.2052F, 0.0F, -1.5708F));
		osso(p, "corpo5", "corpo5_r5", CubeListBuilder.create().texOffs(712, 62).addBox(-4.5F, 0.0F, -7.0F, 9.0F, 1.0F, 14.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-16.4322F, 6.8918F, 3.5F, -0.2039F, 0.0F, -1.9591F));
		osso(p, "corpo5", "corpo5_r6", CubeListBuilder.create().texOffs(758, 62).addBox(-4.5F, 0.0F, -7.0F, 9.0F, 1.0F, 14.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-12.5766F, 12.7343F, 3.5F, -0.2007F, 0.0F, -2.35F));
		osso(p, "corpo5", "corpo5_r7", CubeListBuilder.create().texOffs(804, 62).addBox(-4.5F, 0.0F, -7.0F, 9.0F, 1.0F, 14.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-6.8064F, 16.6382F, 3.5F, -0.1975F, 0.0F, -2.7445F));
		osso(p, "corpo5", "corpo5_r8", CubeListBuilder.create().texOffs(850, 62).addBox(-4.5F, 0.0F, -7.0F, 9.0F, 1.0F, 14.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 18.0091F, 3.5F, -0.1962F, 0.0F, 3.1416F));
		osso(p, "corpo5", "corpo5_r9", CubeListBuilder.create().texOffs(896, 62).addBox(-4.5F, 0.0F, -7.0F, 9.0F, 1.0F, 14.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(6.8064F, 16.6382F, 3.5F, -0.1975F, 0.0F, 2.7445F));
		osso(p, "corpo5", "corpo5_r10", CubeListBuilder.create().texOffs(942, 62).addBox(-4.5F, 0.0F, -7.0F, 9.0F, 1.0F, 14.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(12.5766F, 12.7343F, 3.5F, -0.2007F, 0.0F, 2.35F));
		osso(p, "corpo5", "corpo5_r11", CubeListBuilder.create().texOffs(0, 77).addBox(-4.5F, 0.0F, -7.0F, 9.0F, 1.0F, 14.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(16.4322F, 6.8918F, 3.5F, -0.2039F, 0.0F, 1.9591F));
		osso(p, "corpo5", "corpo5_r12", CubeListBuilder.create().texOffs(46, 77).addBox(-4.5F, 0.0F, -7.0F, 9.0F, 1.0F, 14.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(17.786F, -0.0746F, 3.5F, -0.2052F, 0.0F, 1.5708F));
		osso(p, "corpo5", "corpo5_r13", CubeListBuilder.create().texOffs(92, 77).addBox(-4.5F, 0.0F, -7.0F, 9.0F, 1.0F, 14.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(16.4322F, -7.1789F, 3.5F, -0.205F, 0.0F, 1.1966F));
		osso(p, "corpo5", "corpo5_r14", CubeListBuilder.create().texOffs(138, 77).addBox(-4.5F, 0.0F, -7.0F, 9.0F, 1.0F, 14.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(12.5766F, -13.2649F, 3.5F, -0.2046F, 0.0F, 0.812F));
		osso(p, "corpo5", "corpo5_r15", CubeListBuilder.create().texOffs(184, 77).addBox(-4.5F, 0.0F, -7.0F, 9.0F, 1.0F, 14.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(6.8064F, -17.3315F, 3.5F, -0.2043F, 0.0F, 0.4119F));
	}

	private static void parte20(Map<String, PartDefinition> p) {
		osso(p, "corpo5", "corpo5_r16", CubeListBuilder.create().texOffs(230, 77).addBox(-4.5F, 0.0F, -7.0F, 9.0F, 1.0F, 14.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -18.7595F, 3.5F, -0.2041F, 0.0F, 0.0F));
		osso(p, "corpo5", "corpo5_r17", CubeListBuilder.create().texOffs(560, 215).addBox(-4.0F, 0.0F, -5.5F, 8.0F, 1.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-5.8965F, -15.1415F, 15.0F, -0.2021F, 0.0F, -0.415F));
		osso(p, "corpo5", "corpo5_r18", CubeListBuilder.create().texOffs(598, 215).addBox(-4.0F, 0.0F, -5.5F, 8.0F, 1.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-10.8953F, -11.5888F, 15.0F, -0.2021F, 0.0F, -0.8162F));
		osso(p, "corpo5", "corpo5_r19", CubeListBuilder.create().texOffs(636, 215).addBox(-4.0F, 0.0F, -5.5F, 8.0F, 1.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-14.2354F, -6.2718F, 15.0F, -0.2021F, 0.0F, -1.1994F));
		osso(p, "corpo5", "corpo5_r20", CubeListBuilder.create().texOffs(674, 215).addBox(-4.0F, 0.0F, -5.5F, 8.0F, 1.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-15.4083F, -0.0652F, 15.0F, -0.2022F, 0.0F, -1.5708F));
		osso(p, "corpo5", "corpo5_r21", CubeListBuilder.create().texOffs(712, 215).addBox(-4.0F, 0.0F, -5.5F, 8.0F, 1.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-14.2354F, 6.0209F, 15.0F, -0.201F, 0.0F, -1.9562F));
		osso(p, "corpo5", "corpo5_r22", CubeListBuilder.create().texOffs(750, 215).addBox(-4.0F, 0.0F, -5.5F, 8.0F, 1.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-10.8953F, 11.1253F, 15.0F, -0.1983F, 0.0F, -2.3458F));
		osso(p, "corpo5", "corpo5_r23", CubeListBuilder.create().texOffs(216, 227).addBox(-3.5F, 0.0F, -5.5F, 7.0F, 1.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-5.8965F, 14.5358F, 15.0F, -0.1955F, 0.0F, -2.7415F));
		osso(p, "corpo5", "corpo5_r24", CubeListBuilder.create().texOffs(252, 227).addBox(-3.5F, 0.0F, -5.5F, 7.0F, 1.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 15.7335F, 15.0F, -0.1943F, 0.0F, 3.1416F));
		osso(p, "corpo5", "corpo5_r25", CubeListBuilder.create().texOffs(288, 227).addBox(-3.5F, 0.0F, -5.5F, 7.0F, 1.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(5.8965F, 14.5358F, 15.0F, -0.1955F, 0.0F, 2.7415F));
		osso(p, "corpo5", "corpo5_r26", CubeListBuilder.create().texOffs(788, 215).addBox(-4.0F, 0.0F, -5.5F, 8.0F, 1.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(10.8953F, 11.1253F, 15.0F, -0.1983F, 0.0F, 2.3458F));
		osso(p, "corpo5", "corpo5_r27", CubeListBuilder.create().texOffs(826, 215).addBox(-4.0F, 0.0F, -5.5F, 8.0F, 1.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(14.2354F, 6.0209F, 15.0F, -0.201F, 0.0F, 1.9562F));
		osso(p, "corpo5", "corpo5_r28", CubeListBuilder.create().texOffs(864, 215).addBox(-4.0F, 0.0F, -5.5F, 8.0F, 1.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(15.4083F, -0.0652F, 15.0F, -0.2022F, 0.0F, 1.5708F));
		osso(p, "corpo5", "corpo5_r29", CubeListBuilder.create().texOffs(902, 215).addBox(-4.0F, 0.0F, -5.5F, 8.0F, 1.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(14.2354F, -6.2718F, 15.0F, -0.2021F, 0.0F, 1.1994F));
		osso(p, "corpo5", "corpo5_r30", CubeListBuilder.create().texOffs(940, 215).addBox(-4.0F, 0.0F, -5.5F, 8.0F, 1.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(10.8953F, -11.5888F, 15.0F, -0.2021F, 0.0F, 0.8162F));
		osso(p, "corpo5", "corpo5_r31", CubeListBuilder.create().texOffs(978, 215).addBox(-4.0F, 0.0F, -5.5F, 8.0F, 1.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(5.8965F, -15.1415F, 15.0F, -0.2021F, 0.0F, 0.415F));
		osso(p, "corpo5", "corpo5_r32", CubeListBuilder.create().texOffs(324, 227).addBox(-3.5F, 0.0F, -5.5F, 7.0F, 1.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -16.389F, 15.0F, -0.2022F, 0.0F, 0.0F));
		osso(p, "corpo5", "corpo6", CubeListBuilder.create(), PartPose.offset(0.0F, 0.0F, 20.0F));
		osso(p, "corpo6", "corpo6_r1", CubeListBuilder.create().texOffs(352, 107).addBox(-3.5F, 0.0F, -7.0F, 7.0F, 1.0F, 14.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-5.4248F, -13.9959F, 3.5F, -0.0755F, 0.0F, -0.4167F));
		osso(p, "corpo6", "corpo6_r2", CubeListBuilder.create().texOffs(394, 107).addBox(-3.5F, 0.0F, -7.0F, 7.0F, 1.0F, 14.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-10.0237F, -10.712F, 3.5F, -0.0759F, 0.0F, -0.8186F));
		osso(p, "corpo6", "corpo6_r3", CubeListBuilder.create().texOffs(436, 107).addBox(-3.5F, 0.0F, -7.0F, 7.0F, 1.0F, 14.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-13.0966F, -5.7973F, 3.5F, -0.0763F, 0.0F, -1.201F));
		osso(p, "corpo6", "corpo6_r4", CubeListBuilder.create().texOffs(478, 107).addBox(-3.5F, 0.0F, -7.0F, 7.0F, 1.0F, 14.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-14.1757F, -0.0603F, 3.5F, -0.0765F, 0.0F, -1.5708F));
		osso(p, "corpo6", "corpo6_r5", CubeListBuilder.create().texOffs(520, 107).addBox(-3.5F, 0.0F, -7.0F, 7.0F, 1.0F, 14.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-13.0966F, 5.5654F, 3.5F, -0.0759F, 0.0F, -1.9545F));
		osso(p, "corpo6", "corpo6_r6", CubeListBuilder.create().texOffs(562, 107).addBox(-3.5F, 0.0F, -7.0F, 7.0F, 1.0F, 14.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-10.0237F, 10.2835F, 3.5F, -0.0744F, 0.0F, -2.3434F));
		osso(p, "corpo6", "corpo6_r7", CubeListBuilder.create().texOffs(604, 107).addBox(-3.5F, 0.0F, -7.0F, 7.0F, 1.0F, 14.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-5.4248F, 13.4361F, 3.5F, -0.073F, 0.0F, -2.7398F));
		osso(p, "corpo6", "corpo6_r8", CubeListBuilder.create().texOffs(646, 107).addBox(-3.5F, 0.0F, -7.0F, 7.0F, 1.0F, 14.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 14.5431F, 3.5F, -0.0723F, 0.0F, 3.1416F));
		osso(p, "corpo6", "corpo6_r9", CubeListBuilder.create().texOffs(688, 107).addBox(-3.5F, 0.0F, -7.0F, 7.0F, 1.0F, 14.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(5.4248F, 13.4361F, 3.5F, -0.073F, 0.0F, 2.7398F));
		osso(p, "corpo6", "corpo6_r10", CubeListBuilder.create().texOffs(730, 107).addBox(-3.5F, 0.0F, -7.0F, 7.0F, 1.0F, 14.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(10.0237F, 10.2835F, 3.5F, -0.0744F, 0.0F, 2.3434F));
		osso(p, "corpo6", "corpo6_r11", CubeListBuilder.create().texOffs(772, 107).addBox(-3.5F, 0.0F, -7.0F, 7.0F, 1.0F, 14.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(13.0966F, 5.5654F, 3.5F, -0.0759F, 0.0F, 1.9545F));
		osso(p, "corpo6", "corpo6_r12", CubeListBuilder.create().texOffs(814, 107).addBox(-3.5F, 0.0F, -7.0F, 7.0F, 1.0F, 14.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(14.1757F, -0.0603F, 3.5F, -0.0765F, 0.0F, 1.5708F));
		osso(p, "corpo6", "corpo6_r13", CubeListBuilder.create().texOffs(856, 107).addBox(-3.5F, 0.0F, -7.0F, 7.0F, 1.0F, 14.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(13.0966F, -5.7973F, 3.5F, -0.0763F, 0.0F, 1.201F));
		osso(p, "corpo6", "corpo6_r14", CubeListBuilder.create().texOffs(898, 107).addBox(-3.5F, 0.0F, -7.0F, 7.0F, 1.0F, 14.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(10.0237F, -10.712F, 3.5F, -0.0759F, 0.0F, 0.8186F));
		osso(p, "corpo6", "corpo6_r15", CubeListBuilder.create().texOffs(940, 107).addBox(-3.5F, 0.0F, -7.0F, 7.0F, 1.0F, 14.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(5.4248F, -13.9959F, 3.5F, -0.0755F, 0.0F, 0.4167F));
		osso(p, "corpo6", "corpo6_r16", CubeListBuilder.create().texOffs(982, 107).addBox(-3.5F, 0.0F, -7.0F, 7.0F, 1.0F, 14.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -15.1491F, 3.5F, -0.0753F, 0.0F, 0.0F));
		osso(p, "corpo6", "corpo6_r17", CubeListBuilder.create().texOffs(788, 227).addBox(-3.0F, 0.0F, -5.5F, 6.0F, 1.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-4.9404F, -12.8333F, 15.0F, -0.1523F, 0.0F, -0.4193F));
		osso(p, "corpo6", "corpo6_r18", CubeListBuilder.create().texOffs(0, 227).addBox(-3.5F, 0.0F, -5.5F, 7.0F, 1.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-9.1287F, -9.8222F, 15.0F, -0.1523F, 0.0F, -0.822F));
		osso(p, "corpo6", "corpo6_r19", CubeListBuilder.create().texOffs(36, 227).addBox(-3.5F, 0.0F, -5.5F, 7.0F, 1.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-11.9272F, -5.3157F, 15.0F, -0.1523F, 0.0F, -1.2033F));
		osso(p, "corpo6", "corpo6_r20", CubeListBuilder.create().texOffs(72, 227).addBox(-3.5F, 0.0F, -5.5F, 7.0F, 1.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-12.9099F, -0.0553F, 15.0F, -0.1524F, 0.0F, -1.5708F));
		osso(p, "corpo6", "corpo6_r21", CubeListBuilder.create().texOffs(822, 227).addBox(-3.0F, 0.0F, -5.5F, 6.0F, 1.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-11.9272F, 5.1031F, 15.0F, -0.1515F, 0.0F, -1.9522F));
		osso(p, "corpo6", "corpo6_r22", CubeListBuilder.create().texOffs(856, 227).addBox(-3.0F, 0.0F, -5.5F, 6.0F, 1.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-9.1287F, 9.4293F, 15.0F, -0.1494F, 0.0F, -2.34F));
	}

	private static void parte21(Map<String, PartDefinition> p) {
		osso(p, "corpo6", "corpo6_r23", CubeListBuilder.create().texOffs(890, 227).addBox(-3.0F, 0.0F, -5.5F, 6.0F, 1.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-4.9404F, 12.32F, 15.0F, -0.1473F, 0.0F, -2.7373F));
		osso(p, "corpo6", "corpo6_r24", CubeListBuilder.create().texOffs(924, 227).addBox(-3.0F, 0.0F, -5.5F, 6.0F, 1.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 13.3351F, 15.0F, -0.1464F, 0.0F, 3.1416F));
		osso(p, "corpo6", "corpo6_r25", CubeListBuilder.create().texOffs(958, 227).addBox(-3.0F, 0.0F, -5.5F, 6.0F, 1.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(4.9404F, 12.32F, 15.0F, -0.1473F, 0.0F, 2.7373F));
		osso(p, "corpo6", "corpo6_r26", CubeListBuilder.create().texOffs(0, 239).addBox(-3.0F, 0.0F, -5.5F, 6.0F, 1.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(9.1287F, 9.4293F, 15.0F, -0.1494F, 0.0F, 2.34F));
		osso(p, "corpo6", "corpo6_r27", CubeListBuilder.create().texOffs(34, 239).addBox(-3.0F, 0.0F, -5.5F, 6.0F, 1.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(11.9272F, 5.1031F, 15.0F, -0.1515F, 0.0F, 1.9522F));
		osso(p, "corpo6", "corpo6_r28", CubeListBuilder.create().texOffs(108, 227).addBox(-3.5F, 0.0F, -5.5F, 7.0F, 1.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(12.9099F, -0.0553F, 15.0F, -0.1524F, 0.0F, 1.5708F));
		osso(p, "corpo6", "corpo6_r29", CubeListBuilder.create().texOffs(144, 227).addBox(-3.5F, 0.0F, -5.5F, 7.0F, 1.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(11.9272F, -5.3157F, 15.0F, -0.1523F, 0.0F, 1.2033F));
		osso(p, "corpo6", "corpo6_r30", CubeListBuilder.create().texOffs(180, 227).addBox(-3.5F, 0.0F, -5.5F, 7.0F, 1.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(9.1287F, -9.8222F, 15.0F, -0.1523F, 0.0F, 0.822F));
		osso(p, "corpo6", "corpo6_r31", CubeListBuilder.create().texOffs(68, 239).addBox(-3.0F, 0.0F, -5.5F, 6.0F, 1.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(4.9404F, -12.8333F, 15.0F, -0.1523F, 0.0F, 0.4193F));
		osso(p, "corpo6", "corpo6_r32", CubeListBuilder.create().texOffs(102, 239).addBox(-3.0F, 0.0F, -5.5F, 6.0F, 1.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -13.8907F, 15.0F, -0.1524F, 0.0F, 0.0F));
		osso(p, "corpo6", "pelvica_esq1", CubeListBuilder.create(), PartPose.offsetAndRotation(-6.0F, 10.0F, 13.95F, 0.0F, 0.0F, -0.5236F));
		osso(p, "pelvica_esq1", "pelvica_esq1_r1", CubeListBuilder.create().texOffs(912, 374).addBox(-2.0F, 0.0F, -2.5F, 4.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-2.21F, -0.9176F, -4.9005F, 1.4835F, -0.7116F, -1.5708F));
		osso(p, "pelvica_esq1", "pelvica_esq1_r2", CubeListBuilder.create().texOffs(496, 374).addBox(-3.0F, 0.0F, -2.5F, 6.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.21F, -2.141F, -1.7353F, 1.505F, -1.4427F, -1.5708F));
		osso(p, "pelvica_esq1", "pelvica_esq1_r3", CubeListBuilder.create().texOffs(832, 367).addBox(-6.0F, 0.0F, -2.5F, 12.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-2.21F, -1.2724F, 5.3862F, -1.6713F, -1.3283F, 1.5708F));
		osso(p, "pelvica_esq1", "pelvica_esq1_r4", CubeListBuilder.create().texOffs(760, 367).addBox(-6.5F, 0.0F, -2.5F, 13.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.21F, 1.1745F, 5.3862F, -1.6728F, 1.3089F, 1.5708F));
		osso(p, "pelvica_esq1", "pelvica_esq1_r5", CubeListBuilder.create().texOffs(518, 374).addBox(-3.0F, 0.0F, -2.5F, 6.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.21F, 2.141F, -1.7353F, 1.505F, 1.4427F, -1.5708F));
		osso(p, "pelvica_esq1", "pelvica_esq1_r6", CubeListBuilder.create().texOffs(930, 374).addBox(-2.0F, 0.0F, -2.5F, 4.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.21F, 0.9176F, -4.9005F, 1.4835F, 0.7116F, -1.5708F));
		osso(p, "pelvica_esq1", "pelvica_esq1_r7", CubeListBuilder.create().texOffs(948, 374).addBox(-2.0F, 0.0F, -2.5F, 4.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-6.63F, -0.785F, -4.068F, 1.3367F, -0.7021F, -1.5708F));
		osso(p, "pelvica_esq1", "pelvica_esq1_r8", CubeListBuilder.create().texOffs(540, 374).addBox(-3.0F, 0.0F, -2.5F, 6.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-6.63F, -1.8317F, -1.4117F, 1.4791F, -1.4402F, -1.5708F));
		osso(p, "pelvica_esq1", "pelvica_esq1_r9", CubeListBuilder.create().texOffs(900, 367).addBox(-5.0F, 0.0F, -2.5F, 10.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-6.63F, -1.0886F, 4.565F, -1.6403F, -1.3238F, 1.5708F));
		osso(p, "pelvica_esq1", "pelvica_esq1_r10", CubeListBuilder.create().texOffs(930, 367).addBox(-5.0F, 0.0F, -2.5F, 10.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-6.63F, 1.0048F, 4.565F, -1.6392F, 1.3041F, 1.5708F));
		osso(p, "pelvica_esq1", "pelvica_esq1_r11", CubeListBuilder.create().texOffs(562, 374).addBox(-3.0F, 0.0F, -2.5F, 6.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-6.63F, 1.8317F, -1.4117F, 1.4791F, 1.4402F, -1.5708F));
		osso(p, "pelvica_esq1", "pelvica_esq1_r12", CubeListBuilder.create().texOffs(966, 374).addBox(-2.0F, 0.0F, -2.5F, 4.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-6.63F, 0.785F, -4.068F, 1.3367F, 0.7021F, -1.5708F));
		osso(p, "pelvica_esq1", "pelvica_esq1_r13", CubeListBuilder.create().texOffs(160, 367).addBox(-2.0F, 0.0F, -3.0F, 4.0F, 1.0F, 6.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-11.18F, -0.6418F, -2.2936F, 1.1914F, -0.6831F, -1.5708F));
		osso(p, "pelvica_esq1", "pelvica_esq1_r14", CubeListBuilder.create().texOffs(994, 359).addBox(-3.0F, 0.0F, -3.0F, 6.0F, 1.0F, 6.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-11.18F, -1.4974F, -0.2044F, 1.4477F, -1.4351F, -1.5708F));
		osso(p, "pelvica_esq1", "pelvica_esq1_r15", CubeListBuilder.create().texOffs(610, 359).addBox(-4.5F, 0.0F, -3.0F, 9.0F, 1.0F, 6.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-11.18F, -0.8899F, 4.4963F, -1.5937F, -1.3144F, 1.5708F));
		osso(p, "pelvica_esq1", "pelvica_esq1_r16", CubeListBuilder.create().texOffs(640, 359).addBox(-4.5F, 0.0F, -3.0F, 9.0F, 1.0F, 6.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-11.18F, 0.8215F, 4.4963F, -1.5886F, 1.2941F, 1.5708F));
		osso(p, "pelvica_esq1", "pelvica_esq1_r17", CubeListBuilder.create().texOffs(0, 367).addBox(-3.0F, 0.0F, -3.0F, 6.0F, 1.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-11.18F, 1.4974F, -0.2044F, 1.4477F, 1.4351F, -1.5708F));
		osso(p, "pelvica_esq1", "pelvica_esq1_r18", CubeListBuilder.create().texOffs(180, 367).addBox(-2.0F, 0.0F, -3.0F, 4.0F, 1.0F, 6.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-11.18F, 0.6418F, -2.2936F, 1.1914F, 0.6831F, -1.5708F));
		osso(p, "pelvica_esq1", "pelvica_esq2", CubeListBuilder.create(), PartPose.offset(-13.0F, 0.0F, 3.0791F));
		osso(p, "pelvica_esq2", "pelvica_esq2_r1", CubeListBuilder.create().texOffs(984, 374).addBox(-2.0F, 0.0F, -2.5F, 4.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-1.69F, -0.5255F, -3.4197F, 1.0835F, -0.6665F, -1.5708F));
		osso(p, "pelvica_esq2", "pelvica_esq2_r2", CubeListBuilder.create().texOffs(584, 374).addBox(-3.0F, 0.0F, -2.5F, 6.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-1.69F, -1.2262F, -1.7661F, 1.4198F, -1.4305F, -1.5708F));
		osso(p, "pelvica_esq2", "pelvica_esq2_r3", CubeListBuilder.create().texOffs(160, 374).addBox(-4.0F, 0.0F, -2.5F, 8.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.69F, -0.7287F, 1.9543F, -1.5514F, -1.306F, 1.5708F));
		osso(p, "pelvica_esq2", "pelvica_esq2_r4", CubeListBuilder.create().texOffs(186, 374).addBox(-4.0F, 0.0F, -2.5F, 8.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.69F, 0.6727F, 1.9543F, -1.5427F, 1.285F, 1.5708F));
		osso(p, "pelvica_esq2", "pelvica_esq2_r5", CubeListBuilder.create().texOffs(606, 374).addBox(-3.0F, 0.0F, -2.5F, 6.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.69F, 1.2262F, -1.7661F, 1.4198F, 1.4305F, -1.5708F));
		osso(p, "pelvica_esq2", "pelvica_esq2_r6", CubeListBuilder.create().texOffs(1002, 374).addBox(-2.0F, 0.0F, -2.5F, 4.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-1.69F, 0.5255F, -3.4197F, 1.0835F, 0.6665F, -1.5708F));
		osso(p, "pelvica_esq2", "pelvica_esq2_r7", CubeListBuilder.create().texOffs(0, 380).addBox(-2.0F, 0.0F, -2.5F, 4.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-5.46F, -0.3916F, -0.7013F, 0.9886F, -0.6523F, -1.5708F));
		osso(p, "pelvica_esq2", "pelvica_esq2_r8", CubeListBuilder.create().texOffs(760, 374).addBox(-2.5F, 0.0F, -2.5F, 5.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-5.46F, -0.9137F, 0.4952F, 1.3893F, -1.4263F, -1.5708F));
		osso(p, "pelvica_esq2", "pelvica_esq2_r9", CubeListBuilder.create().texOffs(264, 374).addBox(-3.5F, 0.0F, -2.5F, 7.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-5.46F, -0.543F, 3.1872F, -1.5097F, -1.2984F, 1.5708F));
		osso(p, "pelvica_esq2", "pelvica_esq2_r10", CubeListBuilder.create().texOffs(288, 374).addBox(-3.5F, 0.0F, -2.5F, 7.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-5.46F, 0.5013F, 3.1872F, -1.4972F, 1.277F, 1.5708F));
	}

	private static void parte22(Map<String, PartDefinition> p) {
		osso(p, "pelvica_esq2", "pelvica_esq2_r11", CubeListBuilder.create().texOffs(780, 374).addBox(-2.5F, 0.0F, -2.5F, 5.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-5.46F, 0.9137F, 0.4952F, 1.3893F, 1.4263F, -1.5708F));
		osso(p, "pelvica_esq2", "pelvica_esq2_r12", CubeListBuilder.create().texOffs(18, 380).addBox(-2.0F, 0.0F, -2.5F, 4.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-5.46F, 0.3916F, -0.7013F, 0.9886F, 0.6523F, -1.5708F));
		osso(p, "pelvica_esq2", "pelvica_esq2_r13", CubeListBuilder.create().texOffs(216, 380).addBox(-1.5F, 0.0F, -2.5F, 3.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-8.84F, -0.2589F, 2.162F, 0.9329F, -0.6543F, -1.5708F));
		osso(p, "pelvica_esq2", "pelvica_esq2_r14", CubeListBuilder.create().texOffs(868, 380).addBox(-2.5F, 0.0F, -2.0F, 5.0F, 1.0F, 4.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-8.84F, -0.6041F, 2.9563F, 1.3647F, -1.4269F, -1.5708F));
		osso(p, "pelvica_esq2", "pelvica_esq2_r15", CubeListBuilder.create().texOffs(628, 380).addBox(-3.0F, 0.0F, -2.0F, 6.0F, 1.0F, 4.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-8.84F, -0.359F, 4.7433F, -1.4882F, -1.2995F, 1.5708F));
		osso(p, "pelvica_esq2", "pelvica_esq2_r16", CubeListBuilder.create().texOffs(648, 380).addBox(-3.0F, 0.0F, -2.0F, 6.0F, 1.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-8.84F, 0.3314F, 4.7433F, -1.4731F, 1.2781F, 1.5708F));
		osso(p, "pelvica_esq2", "pelvica_esq2_r17", CubeListBuilder.create().texOffs(886, 380).addBox(-2.5F, 0.0F, -2.0F, 5.0F, 1.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-8.84F, 0.6041F, 2.9563F, 1.3647F, 1.4269F, -1.5708F));
		osso(p, "pelvica_esq2", "pelvica_esq2_r18", CubeListBuilder.create().texOffs(232, 380).addBox(-1.5F, 0.0F, -2.5F, 3.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-8.84F, 0.2589F, 2.162F, 0.9329F, 0.6543F, -1.5708F));
		osso(p, "pelvica_esq2", "pelvica_esq2_r19", CubeListBuilder.create().texOffs(920, 386).addBox(-1.5F, 0.0F, -2.0F, 3.0F, 1.0F, 4.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-11.7F, -0.1193F, 4.8076F, 0.9409F, -0.7615F, -1.5708F));
		osso(p, "pelvica_esq2", "pelvica_esq2_r20", CubeListBuilder.create().texOffs(504, 386).addBox(-2.0F, 0.0F, -2.0F, 4.0F, 1.0F, 4.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-11.7F, -0.2783F, 5.2624F, 1.3457F, -1.4548F, -1.5708F));
		osso(p, "pelvica_esq2", "pelvica_esq2_r21", CubeListBuilder.create().texOffs(520, 386).addBox(-2.0F, 0.0F, -2.0F, 4.0F, 1.0F, 4.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-11.7F, -0.1654F, 6.2859F, -1.5247F, -1.3506F, 1.5708F));
		osso(p, "pelvica_esq2", "pelvica_esq2_r22", CubeListBuilder.create().texOffs(536, 386).addBox(-2.0F, 0.0F, -2.0F, 4.0F, 1.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-11.7F, 0.1527F, 6.2859F, -1.5087F, 1.3329F, 1.5708F));
		osso(p, "pelvica_esq2", "pelvica_esq2_r23", CubeListBuilder.create().texOffs(552, 386).addBox(-2.0F, 0.0F, -2.0F, 4.0F, 1.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-11.7F, 0.2783F, 5.2624F, 1.3457F, 1.4548F, -1.5708F));
		osso(p, "pelvica_esq2", "pelvica_esq2_r24", CubeListBuilder.create().texOffs(934, 386).addBox(-1.5F, 0.0F, -2.0F, 3.0F, 1.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-11.7F, 0.1193F, 4.8076F, 0.9409F, 0.7615F, -1.5708F));
		osso(p, "corpo6", "pelvica_dir1", CubeListBuilder.create(), PartPose.offsetAndRotation(6.0F, 10.0F, 13.95F, 0.0F, 0.0F, 0.5236F));
		osso(p, "pelvica_dir1", "pelvica_dir1_r1", CubeListBuilder.create().texOffs(36, 380).addBox(-2.0F, 0.0F, -2.5F, 4.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.21F, -0.9176F, -4.9005F, 1.4835F, 0.7116F, 1.5708F));
		osso(p, "pelvica_dir1", "pelvica_dir1_r2", CubeListBuilder.create().texOffs(628, 374).addBox(-3.0F, 0.0F, -2.5F, 6.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.21F, -2.141F, -1.7353F, 1.505F, 1.4427F, 1.5708F));
		osso(p, "pelvica_dir1", "pelvica_dir1_r3", CubeListBuilder.create().texOffs(866, 367).addBox(-6.0F, 0.0F, -2.5F, 12.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(2.21F, -1.2724F, 5.3862F, -1.6713F, 1.3283F, -1.5708F));
		osso(p, "pelvica_dir1", "pelvica_dir1_r4", CubeListBuilder.create().texOffs(796, 367).addBox(-6.5F, 0.0F, -2.5F, 13.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(2.21F, 1.1745F, 5.3862F, -1.6728F, -1.3089F, -1.5708F));
		osso(p, "pelvica_dir1", "pelvica_dir1_r5", CubeListBuilder.create().texOffs(650, 374).addBox(-3.0F, 0.0F, -2.5F, 6.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.21F, 2.141F, -1.7353F, 1.505F, -1.4427F, 1.5708F));
		osso(p, "pelvica_dir1", "pelvica_dir1_r6", CubeListBuilder.create().texOffs(54, 380).addBox(-2.0F, 0.0F, -2.5F, 4.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.21F, 0.9176F, -4.9005F, 1.4835F, -0.7116F, 1.5708F));
		osso(p, "pelvica_dir1", "pelvica_dir1_r7", CubeListBuilder.create().texOffs(72, 380).addBox(-2.0F, 0.0F, -2.5F, 4.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(6.63F, -0.785F, -4.068F, 1.3367F, 0.7021F, 1.5708F));
		osso(p, "pelvica_dir1", "pelvica_dir1_r8", CubeListBuilder.create().texOffs(672, 374).addBox(-3.0F, 0.0F, -2.5F, 6.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(6.63F, -1.8317F, -1.4117F, 1.4791F, 1.4402F, 1.5708F));
		osso(p, "pelvica_dir1", "pelvica_dir1_r9", CubeListBuilder.create().texOffs(960, 367).addBox(-5.0F, 0.0F, -2.5F, 10.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(6.63F, -1.0886F, 4.565F, -1.6403F, 1.3238F, -1.5708F));
		osso(p, "pelvica_dir1", "pelvica_dir1_r10", CubeListBuilder.create().texOffs(990, 367).addBox(-5.0F, 0.0F, -2.5F, 10.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(6.63F, 1.0048F, 4.565F, -1.6392F, -1.3041F, -1.5708F));
		osso(p, "pelvica_dir1", "pelvica_dir1_r11", CubeListBuilder.create().texOffs(694, 374).addBox(-3.0F, 0.0F, -2.5F, 6.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(6.63F, 1.8317F, -1.4117F, 1.4791F, -1.4402F, 1.5708F));
		osso(p, "pelvica_dir1", "pelvica_dir1_r12", CubeListBuilder.create().texOffs(90, 380).addBox(-2.0F, 0.0F, -2.5F, 4.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(6.63F, 0.785F, -4.068F, 1.3367F, -0.7021F, 1.5708F));
		osso(p, "pelvica_dir1", "pelvica_dir1_r13", CubeListBuilder.create().texOffs(200, 367).addBox(-2.0F, 0.0F, -3.0F, 4.0F, 1.0F, 6.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(11.18F, -0.6418F, -2.2936F, 1.1914F, 0.6831F, 1.5708F));
		osso(p, "pelvica_dir1", "pelvica_dir1_r14", CubeListBuilder.create().texOffs(24, 367).addBox(-3.0F, 0.0F, -3.0F, 6.0F, 1.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(11.18F, -1.4974F, -0.2044F, 1.4477F, 1.4351F, 1.5708F));
		osso(p, "pelvica_dir1", "pelvica_dir1_r15", CubeListBuilder.create().texOffs(670, 359).addBox(-4.5F, 0.0F, -3.0F, 9.0F, 1.0F, 6.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(11.18F, -0.8899F, 4.4963F, -1.5937F, 1.3144F, -1.5708F));
		osso(p, "pelvica_dir1", "pelvica_dir1_r16", CubeListBuilder.create().texOffs(700, 359).addBox(-4.5F, 0.0F, -3.0F, 9.0F, 1.0F, 6.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(11.18F, 0.8215F, 4.4963F, -1.5886F, -1.2941F, -1.5708F));
		osso(p, "pelvica_dir1", "pelvica_dir1_r17", CubeListBuilder.create().texOffs(48, 367).addBox(-3.0F, 0.0F, -3.0F, 6.0F, 1.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(11.18F, 1.4974F, -0.2044F, 1.4477F, -1.4351F, 1.5708F));
		osso(p, "pelvica_dir1", "pelvica_dir1_r18", CubeListBuilder.create().texOffs(220, 367).addBox(-2.0F, 0.0F, -3.0F, 4.0F, 1.0F, 6.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(11.18F, 0.6418F, -2.2936F, 1.1914F, -0.6831F, 1.5708F));
		osso(p, "pelvica_dir1", "pelvica_dir2", CubeListBuilder.create(), PartPose.offset(13.0F, 0.0F, 3.0791F));
		osso(p, "pelvica_dir2", "pelvica_dir2_r1", CubeListBuilder.create().texOffs(108, 380).addBox(-2.0F, 0.0F, -2.5F, 4.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.69F, -0.5255F, -3.4197F, 1.0835F, 0.6665F, 1.5708F));
		osso(p, "pelvica_dir2", "pelvica_dir2_r2", CubeListBuilder.create().texOffs(716, 374).addBox(-3.0F, 0.0F, -2.5F, 6.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.69F, -1.2262F, -1.7661F, 1.4198F, 1.4305F, 1.5708F));
		osso(p, "pelvica_dir2", "pelvica_dir2_r3", CubeListBuilder.create().texOffs(212, 374).addBox(-4.0F, 0.0F, -2.5F, 8.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.69F, -0.7287F, 1.9543F, -1.5514F, 1.306F, -1.5708F));
		osso(p, "pelvica_dir2", "pelvica_dir2_r4", CubeListBuilder.create().texOffs(238, 374).addBox(-4.0F, 0.0F, -2.5F, 8.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.69F, 0.6727F, 1.9543F, -1.5427F, -1.285F, -1.5708F));
		osso(p, "pelvica_dir2", "pelvica_dir2_r5", CubeListBuilder.create().texOffs(738, 374).addBox(-3.0F, 0.0F, -2.5F, 6.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.69F, 1.2262F, -1.7661F, 1.4198F, -1.4305F, 1.5708F));
		osso(p, "pelvica_dir2", "pelvica_dir2_r6", CubeListBuilder.create().texOffs(126, 380).addBox(-2.0F, 0.0F, -2.5F, 4.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.69F, 0.5255F, -3.4197F, 1.0835F, -0.6665F, 1.5708F));
	}

	private static void parte23(Map<String, PartDefinition> p) {
		osso(p, "pelvica_dir2", "pelvica_dir2_r7", CubeListBuilder.create().texOffs(144, 380).addBox(-2.0F, 0.0F, -2.5F, 4.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(5.46F, -0.3916F, -0.7013F, 0.9886F, 0.6523F, 1.5708F));
		osso(p, "pelvica_dir2", "pelvica_dir2_r8", CubeListBuilder.create().texOffs(800, 374).addBox(-2.5F, 0.0F, -2.5F, 5.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(5.46F, -0.9137F, 0.4952F, 1.3893F, 1.4263F, 1.5708F));
		osso(p, "pelvica_dir2", "pelvica_dir2_r9", CubeListBuilder.create().texOffs(312, 374).addBox(-3.5F, 0.0F, -2.5F, 7.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(5.46F, -0.543F, 3.1872F, -1.5097F, 1.2984F, -1.5708F));
		osso(p, "pelvica_dir2", "pelvica_dir2_r10", CubeListBuilder.create().texOffs(336, 374).addBox(-3.5F, 0.0F, -2.5F, 7.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(5.46F, 0.5013F, 3.1872F, -1.4972F, -1.277F, -1.5708F));
		osso(p, "pelvica_dir2", "pelvica_dir2_r11", CubeListBuilder.create().texOffs(820, 374).addBox(-2.5F, 0.0F, -2.5F, 5.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(5.46F, 0.9137F, 0.4952F, 1.3893F, -1.4263F, 1.5708F));
		osso(p, "pelvica_dir2", "pelvica_dir2_r12", CubeListBuilder.create().texOffs(162, 380).addBox(-2.0F, 0.0F, -2.5F, 4.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(5.46F, 0.3916F, -0.7013F, 0.9886F, -0.6523F, 1.5708F));
		osso(p, "pelvica_dir2", "pelvica_dir2_r13", CubeListBuilder.create().texOffs(248, 380).addBox(-1.5F, 0.0F, -2.5F, 3.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(8.84F, -0.2589F, 2.162F, 0.9329F, 0.6543F, 1.5708F));
		osso(p, "pelvica_dir2", "pelvica_dir2_r14", CubeListBuilder.create().texOffs(904, 380).addBox(-2.5F, 0.0F, -2.0F, 5.0F, 1.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(8.84F, -0.6041F, 2.9563F, 1.3647F, 1.4269F, 1.5708F));
		osso(p, "pelvica_dir2", "pelvica_dir2_r15", CubeListBuilder.create().texOffs(668, 380).addBox(-3.0F, 0.0F, -2.0F, 6.0F, 1.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(8.84F, -0.359F, 4.7433F, -1.4882F, 1.2995F, -1.5708F));
		osso(p, "pelvica_dir2", "pelvica_dir2_r16", CubeListBuilder.create().texOffs(688, 380).addBox(-3.0F, 0.0F, -2.0F, 6.0F, 1.0F, 4.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(8.84F, 0.3314F, 4.7433F, -1.4731F, -1.2781F, -1.5708F));
		osso(p, "pelvica_dir2", "pelvica_dir2_r17", CubeListBuilder.create().texOffs(922, 380).addBox(-2.5F, 0.0F, -2.0F, 5.0F, 1.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(8.84F, 0.6041F, 2.9563F, 1.3647F, -1.4269F, 1.5708F));
		osso(p, "pelvica_dir2", "pelvica_dir2_r18", CubeListBuilder.create().texOffs(264, 380).addBox(-1.5F, 0.0F, -2.5F, 3.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(8.84F, 0.2589F, 2.162F, 0.9329F, -0.6543F, 1.5708F));
		osso(p, "pelvica_dir2", "pelvica_dir2_r19", CubeListBuilder.create().texOffs(948, 386).addBox(-1.5F, 0.0F, -2.0F, 3.0F, 1.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(11.7F, -0.1193F, 4.8076F, 0.9409F, 0.7615F, 1.5708F));
		osso(p, "pelvica_dir2", "pelvica_dir2_r20", CubeListBuilder.create().texOffs(568, 386).addBox(-2.0F, 0.0F, -2.0F, 4.0F, 1.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(11.7F, -0.2783F, 5.2624F, 1.3457F, 1.4548F, 1.5708F));
		osso(p, "pelvica_dir2", "pelvica_dir2_r21", CubeListBuilder.create().texOffs(584, 386).addBox(-2.0F, 0.0F, -2.0F, 4.0F, 1.0F, 4.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(11.7F, -0.1654F, 6.2859F, -1.5247F, 1.3506F, -1.5708F));
		osso(p, "pelvica_dir2", "pelvica_dir2_r22", CubeListBuilder.create().texOffs(600, 386).addBox(-2.0F, 0.0F, -2.0F, 4.0F, 1.0F, 4.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(11.7F, 0.1527F, 6.2859F, -1.5087F, -1.3329F, -1.5708F));
		osso(p, "pelvica_dir2", "pelvica_dir2_r23", CubeListBuilder.create().texOffs(616, 386).addBox(-2.0F, 0.0F, -2.0F, 4.0F, 1.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(11.7F, 0.2783F, 5.2624F, 1.3457F, -1.4548F, 1.5708F));
		osso(p, "pelvica_dir2", "pelvica_dir2_r24", CubeListBuilder.create().texOffs(962, 386).addBox(-1.5F, 0.0F, -2.0F, 3.0F, 1.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(11.7F, 0.1193F, 4.8076F, 0.9409F, -0.7615F, 1.5708F));
		osso(p, "corpo6", "corpo7", CubeListBuilder.create(), PartPose.offset(0.0F, 0.0F, 20.0F));
		osso(p, "corpo7", "corpo7_r1", CubeListBuilder.create().texOffs(0, 122).addBox(-3.0F, 0.0F, -7.0F, 6.0F, 1.0F, 14.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-4.2273F, -11.1049F, 3.5F, -0.2321F, 0.0F, -0.4234F));
		osso(p, "corpo7", "corpo7_r2", CubeListBuilder.create().texOffs(40, 122).addBox(-3.0F, 0.0F, -7.0F, 6.0F, 1.0F, 14.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-7.811F, -8.4993F, 3.5F, -0.2324F, 0.0F, -0.8276F));
		osso(p, "corpo7", "corpo7_r3", CubeListBuilder.create().texOffs(80, 122).addBox(-3.0F, 0.0F, -7.0F, 6.0F, 1.0F, 14.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-10.2056F, -4.5998F, 3.5F, -0.2329F, 0.0F, -1.2071F));
		osso(p, "corpo7", "corpo7_r4", CubeListBuilder.create().texOffs(120, 122).addBox(-3.0F, 0.0F, -7.0F, 6.0F, 1.0F, 14.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-11.0464F, -0.0478F, 3.5F, -0.2331F, 0.0F, -1.5708F));
		osso(p, "corpo7", "corpo7_r5", CubeListBuilder.create().texOffs(160, 122).addBox(-3.0F, 0.0F, -7.0F, 6.0F, 1.0F, 14.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-10.2056F, 4.4158F, 3.5F, -0.2317F, 0.0F, -1.9483F));
		osso(p, "corpo7", "corpo7_r6", CubeListBuilder.create().texOffs(200, 122).addBox(-3.0F, 0.0F, -7.0F, 6.0F, 1.0F, 14.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-7.811F, 8.1594F, 3.5F, -0.2281F, 0.0F, -2.3344F));
		osso(p, "corpo7", "corpo7_r7", CubeListBuilder.create().texOffs(240, 122).addBox(-3.0F, 0.0F, -7.0F, 6.0F, 1.0F, 14.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-4.2273F, 10.6607F, 3.5F, -0.2246F, 0.0F, -2.7332F));
		osso(p, "corpo7", "corpo7_r8", CubeListBuilder.create().texOffs(280, 122).addBox(-3.0F, 0.0F, -7.0F, 6.0F, 1.0F, 14.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 11.5391F, 3.5F, -0.2231F, 0.0F, 3.1416F));
		osso(p, "corpo7", "corpo7_r9", CubeListBuilder.create().texOffs(320, 122).addBox(-3.0F, 0.0F, -7.0F, 6.0F, 1.0F, 14.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(4.2273F, 10.6607F, 3.5F, -0.2246F, 0.0F, 2.7332F));
		osso(p, "corpo7", "corpo7_r10", CubeListBuilder.create().texOffs(360, 122).addBox(-3.0F, 0.0F, -7.0F, 6.0F, 1.0F, 14.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(7.811F, 8.1594F, 3.5F, -0.2281F, 0.0F, 2.3344F));
		osso(p, "corpo7", "corpo7_r11", CubeListBuilder.create().texOffs(400, 122).addBox(-3.0F, 0.0F, -7.0F, 6.0F, 1.0F, 14.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(10.2056F, 4.4158F, 3.5F, -0.2317F, 0.0F, 1.9483F));
		osso(p, "corpo7", "corpo7_r12", CubeListBuilder.create().texOffs(440, 122).addBox(-3.0F, 0.0F, -7.0F, 6.0F, 1.0F, 14.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(11.0464F, -0.0478F, 3.5F, -0.2331F, 0.0F, 1.5708F));
		osso(p, "corpo7", "corpo7_r13", CubeListBuilder.create().texOffs(480, 122).addBox(-3.0F, 0.0F, -7.0F, 6.0F, 1.0F, 14.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(10.2056F, -4.5998F, 3.5F, -0.2329F, 0.0F, 1.2071F));
		osso(p, "corpo7", "corpo7_r14", CubeListBuilder.create().texOffs(520, 122).addBox(-3.0F, 0.0F, -7.0F, 6.0F, 1.0F, 14.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(7.811F, -8.4993F, 3.5F, -0.2324F, 0.0F, 0.8276F));
		osso(p, "corpo7", "corpo7_r15", CubeListBuilder.create().texOffs(560, 122).addBox(-3.0F, 0.0F, -7.0F, 6.0F, 1.0F, 14.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(4.2273F, -11.1049F, 3.5F, -0.2321F, 0.0F, 0.4234F));
		osso(p, "corpo7", "corpo7_r16", CubeListBuilder.create().texOffs(600, 122).addBox(-3.0F, 0.0F, -7.0F, 6.0F, 1.0F, 14.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -12.0199F, 3.5F, -0.232F, 0.0F, 0.0F));
		osso(p, "corpo7", "corpo7_r17", CubeListBuilder.create().texOffs(332, 239).addBox(-2.5F, 0.0F, -5.5F, 5.0F, 1.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-3.1846F, -8.5943F, 15.0F, -0.2319F, 0.0F, -0.4336F));
		osso(p, "corpo7", "corpo7_r18", CubeListBuilder.create().texOffs(364, 239).addBox(-2.5F, 0.0F, -5.5F, 5.0F, 1.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-5.9005F, -6.5778F, 15.0F, -0.2295F, 0.0F, -0.8341F));
		osso(p, "corpo7", "corpo7_r19", CubeListBuilder.create().texOffs(396, 239).addBox(-2.5F, 0.0F, -5.5F, 5.0F, 1.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-7.8145F, -3.5599F, 15.0F, -0.2099F, 0.0F, -1.1686F));
		osso(p, "corpo7", "corpo7_r20", CubeListBuilder.create().texOffs(428, 239).addBox(-2.5F, 0.0F, -5.5F, 5.0F, 1.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-8.5417F, -0.037F, 15.0F, -0.19F, 0.0F, -1.5708F));
		osso(p, "corpo7", "corpo7_r21", CubeListBuilder.create().texOffs(460, 239).addBox(-2.5F, 0.0F, -5.5F, 5.0F, 1.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-7.8145F, 3.4175F, 15.0F, -0.2086F, 0.0F, -1.9879F));
	}

	private static void parte24(Map<String, PartDefinition> p) {
		osso(p, "corpo7", "corpo7_r22", CubeListBuilder.create().texOffs(492, 239).addBox(-2.5F, 0.0F, -5.5F, 5.0F, 1.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-5.9005F, 6.3147F, 15.0F, -0.2254F, 0.0F, -2.3278F));
		osso(p, "corpo7", "corpo7_r23", CubeListBuilder.create().texOffs(524, 239).addBox(-2.5F, 0.0F, -5.5F, 5.0F, 1.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-3.1846F, 8.2506F, 15.0F, -0.2244F, 0.0F, -2.7233F));
		osso(p, "corpo7", "corpo7_r24", CubeListBuilder.create().texOffs(556, 239).addBox(-2.5F, 0.0F, -5.5F, 5.0F, 1.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 8.9303F, 15.0F, -0.2231F, 0.0F, 3.1416F));
		osso(p, "corpo7", "corpo7_r25", CubeListBuilder.create().texOffs(588, 239).addBox(-2.5F, 0.0F, -5.5F, 5.0F, 1.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(3.1846F, 8.2506F, 15.0F, -0.2244F, 0.0F, 2.7233F));
		osso(p, "corpo7", "corpo7_r26", CubeListBuilder.create().texOffs(620, 239).addBox(-2.5F, 0.0F, -5.5F, 5.0F, 1.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(5.9005F, 6.3147F, 15.0F, -0.2254F, 0.0F, 2.3278F));
		osso(p, "corpo7", "corpo7_r27", CubeListBuilder.create().texOffs(652, 239).addBox(-2.5F, 0.0F, -5.5F, 5.0F, 1.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(7.8145F, 3.4175F, 15.0F, -0.2086F, 0.0F, 1.9879F));
		osso(p, "corpo7", "corpo7_r28", CubeListBuilder.create().texOffs(684, 239).addBox(-2.5F, 0.0F, -5.5F, 5.0F, 1.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(8.5417F, -0.037F, 15.0F, -0.19F, 0.0F, 1.5708F));
		osso(p, "corpo7", "corpo7_r29", CubeListBuilder.create().texOffs(716, 239).addBox(-2.5F, 0.0F, -5.5F, 5.0F, 1.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(7.8145F, -3.5599F, 15.0F, -0.2099F, 0.0F, 1.1686F));
		osso(p, "corpo7", "corpo7_r30", CubeListBuilder.create().texOffs(748, 239).addBox(-2.5F, 0.0F, -5.5F, 5.0F, 1.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(5.9005F, -6.5778F, 15.0F, -0.2295F, 0.0F, 0.8341F));
		osso(p, "corpo7", "corpo7_r31", CubeListBuilder.create().texOffs(780, 239).addBox(-2.5F, 0.0F, -5.5F, 5.0F, 1.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(3.1846F, -8.5943F, 15.0F, -0.2319F, 0.0F, 0.4336F));
		osso(p, "corpo7", "corpo7_r32", CubeListBuilder.create().texOffs(812, 239).addBox(-2.5F, 0.0F, -5.5F, 5.0F, 1.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -9.3024F, 15.0F, -0.2321F, 0.0F, 0.0F));
		osso(p, "corpo7", "corpo7_r33", CubeListBuilder.create().texOffs(840, 374).addBox(-2.0F, 0.0F, -2.5F, 4.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.5377F, -8.95F, 15.3963F, 1.3481F, 0.8609F, 0.0F));
		osso(p, "corpo7", "corpo7_r34", CubeListBuilder.create().texOffs(408, 374).addBox(-3.0F, 0.0F, -2.5F, 6.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.2546F, -8.95F, 17.8988F, 1.4927F, 1.4756F, 0.0F));
		osso(p, "corpo7", "corpo7_r35", CubeListBuilder.create().texOffs(608, 367).addBox(-7.0F, 0.0F, -2.5F, 14.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.7456F, -8.95F, 23.5296F, -1.7714F, 1.3895F, 3.1416F));
		osso(p, "corpo7", "corpo7_r36", CubeListBuilder.create().texOffs(646, 367).addBox(-7.0F, 0.0F, -2.5F, 14.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.6882F, -8.95F, 23.5296F, -1.7795F, -1.3747F, 3.1416F));
		osso(p, "corpo7", "corpo7_r37", CubeListBuilder.create().texOffs(430, 374).addBox(-3.0F, 0.0F, -2.5F, 6.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.2546F, -8.95F, 17.8988F, 1.4927F, -1.4756F, 0.0F));
		osso(p, "corpo7", "corpo7_r38", CubeListBuilder.create().texOffs(858, 374).addBox(-2.0F, 0.0F, -2.5F, 4.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.5377F, -8.95F, 15.3963F, 1.3481F, -0.8609F, 0.0F));
		osso(p, "corpo7", "corpo7_r39", CubeListBuilder.create().texOffs(72, 367).addBox(-2.5F, 0.0F, -3.0F, 5.0F, 1.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.3779F, -13.175F, 17.8138F, 1.0254F, 0.7613F, 0.0F));
		osso(p, "corpo7", "corpo7_r40", CubeListBuilder.create().texOffs(946, 359).addBox(-3.0F, 0.0F, -3.0F, 6.0F, 1.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.8817F, -13.175F, 19.2542F, 1.4065F, 1.4547F, 0.0F));
		osso(p, "corpo7", "corpo7_r41", CubeListBuilder.create().texOffs(56, 374).addBox(-4.0F, 0.0F, -2.5F, 8.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.524F, -13.175F, 22.4952F, -1.5633F, 1.3506F, 3.1416F));
		osso(p, "corpo7", "corpo7_r42", CubeListBuilder.create().texOffs(82, 374).addBox(-4.0F, 0.0F, -2.5F, 8.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.4837F, -13.175F, 22.4952F, -1.5541F, -1.3329F, 3.1416F));
		osso(p, "corpo7", "corpo7_r43", CubeListBuilder.create().texOffs(970, 359).addBox(-3.0F, 0.0F, -3.0F, 6.0F, 1.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.8817F, -13.175F, 19.2542F, 1.4065F, -1.4547F, 0.0F));
		osso(p, "corpo7", "corpo7_r44", CubeListBuilder.create().texOffs(94, 367).addBox(-2.5F, 0.0F, -3.0F, 5.0F, 1.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.3779F, -13.175F, 17.8138F, 1.0254F, -0.7613F, 0.0F));
		osso(p, "corpo7", "corpo7_r45", CubeListBuilder.create().texOffs(100, 359).addBox(-3.0F, 0.0F, -3.5F, 6.0F, 1.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.1664F, -17.725F, 22.3925F, 0.8986F, 0.8994F, 0.0F));
		osso(p, "corpo7", "corpo7_r46", CubeListBuilder.create().texOffs(842, 359).addBox(-3.5F, 0.0F, -3.0F, 7.0F, 1.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.3884F, -17.725F, 23.2304F, 1.3528F, 1.4827F, 0.0F));
		osso(p, "corpo7", "corpo7_r47", CubeListBuilder.create().texOffs(108, 374).addBox(-4.0F, 0.0F, -2.5F, 8.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.2308F, -17.725F, 25.1156F, -1.4981F, 1.4029F, 3.1416F));
		osso(p, "corpo7", "corpo7_r48", CubeListBuilder.create().texOffs(134, 374).addBox(-4.0F, 0.0F, -2.5F, 8.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.213F, -17.725F, 25.1156F, -1.4807F, -1.3892F, 3.1416F));
		osso(p, "corpo7", "corpo7_r49", CubeListBuilder.create().texOffs(868, 359).addBox(-3.5F, 0.0F, -3.0F, 7.0F, 1.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.3884F, -17.725F, 23.2304F, 1.3528F, -1.4827F, 0.0F));
		osso(p, "corpo7", "corpo7_r50", CubeListBuilder.create().texOffs(126, 359).addBox(-3.0F, 0.0F, -3.5F, 6.0F, 1.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.1664F, -17.725F, 22.3925F, 0.8986F, -0.8994F, 0.0F));
		osso(p, "corpo7", "corpo7_r51", CubeListBuilder.create().texOffs(876, 374).addBox(-2.0F, 0.0F, -2.5F, 4.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.5377F, 9.1F, 19.5248F, 1.3263F, -0.8634F, -3.1416F));
		osso(p, "corpo7", "corpo7_r52", CubeListBuilder.create().texOffs(452, 374).addBox(-3.0F, 0.0F, -2.5F, 6.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.2546F, 9.1F, 22.0404F, 1.4919F, -1.4761F, -3.1416F));
		osso(p, "corpo7", "corpo7_r53", CubeListBuilder.create().texOffs(684, 367).addBox(-7.0F, 0.0F, -2.5F, 14.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.7456F, 9.1F, 27.7007F, -1.7425F, -1.3904F, 0.0F));
		osso(p, "corpo7", "corpo7_r54", CubeListBuilder.create().texOffs(722, 367).addBox(-7.0F, 0.0F, -2.5F, 14.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.6882F, 9.1F, 27.7007F, -1.749F, 1.3757F, 0.0F));
		osso(p, "corpo7", "corpo7_r55", CubeListBuilder.create().texOffs(474, 374).addBox(-3.0F, 0.0F, -2.5F, 6.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.2546F, 9.1F, 22.0404F, 1.4919F, 1.4761F, -3.1416F));
		osso(p, "corpo7", "corpo7_r56", CubeListBuilder.create().texOffs(894, 374).addBox(-2.0F, 0.0F, -2.5F, 4.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.5377F, 9.1F, 19.5248F, 1.3263F, 0.8634F, -3.1416F));
		osso(p, "corpo7", "corpo7_r57", CubeListBuilder.create().texOffs(204, 359).addBox(-2.5F, 0.0F, -3.5F, 5.0F, 1.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.3779F, 13.65F, 22.2494F, 1.0216F, -0.7693F, -3.1416F));
		osso(p, "corpo7", "corpo7_r58", CubeListBuilder.create().texOffs(894, 359).addBox(-3.5F, 0.0F, -3.0F, 7.0F, 1.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.8817F, 13.65F, 23.7129F, 1.4111F, -1.4565F, -3.1416F));
		osso(p, "corpo7", "corpo7_r59", CubeListBuilder.create().texOffs(730, 359).addBox(-4.0F, 0.0F, -3.0F, 8.0F, 1.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.524F, 13.65F, 27.0057F, -1.5499F, -1.3539F, 0.0F));
		osso(p, "corpo7", "corpo7_r60", CubeListBuilder.create().texOffs(758, 359).addBox(-4.0F, 0.0F, -3.0F, 8.0F, 1.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.4837F, 13.65F, 27.0057F, -1.5403F, 1.3365F, 0.0F));
		osso(p, "corpo7", "corpo7_r61", CubeListBuilder.create().texOffs(920, 359).addBox(-3.5F, 0.0F, -3.0F, 7.0F, 1.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.8817F, 13.65F, 23.7129F, 1.4111F, 1.4565F, -3.1416F));
	}

	private static void parte25(Map<String, PartDefinition> p) {
		osso(p, "corpo7", "corpo7_r62", CubeListBuilder.create().texOffs(228, 359).addBox(-2.5F, 0.0F, -3.5F, 5.0F, 1.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.3779F, 13.65F, 22.2494F, 1.0216F, 0.7693F, -3.1416F));
		osso(p, "corpo7", "corpo7_r63", CubeListBuilder.create().texOffs(152, 359).addBox(-3.0F, 0.0F, -3.5F, 6.0F, 1.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.1664F, 18.55F, 27.1997F, 0.9067F, -0.9051F, -3.1416F));
		osso(p, "corpo7", "corpo7_r64", CubeListBuilder.create().texOffs(786, 359).addBox(-4.0F, 0.0F, -3.0F, 8.0F, 1.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.3884F, 18.55F, 28.0474F, 1.3628F, -1.4838F, -3.1416F));
		osso(p, "corpo7", "corpo7_r65", CubeListBuilder.create().texOffs(550, 359).addBox(-4.5F, 0.0F, -3.0F, 9.0F, 1.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.2308F, 18.55F, 29.955F, -1.4941F, -1.4048F, 0.0F));
		osso(p, "corpo7", "corpo7_r66", CubeListBuilder.create().texOffs(580, 359).addBox(-4.5F, 0.0F, -3.0F, 9.0F, 1.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.213F, 18.55F, 29.955F, -1.4772F, 1.3913F, 0.0F));
		osso(p, "corpo7", "corpo7_r67", CubeListBuilder.create().texOffs(814, 359).addBox(-4.0F, 0.0F, -3.0F, 8.0F, 1.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.3884F, 18.55F, 28.0474F, 1.3628F, 1.4838F, -3.1416F));
		osso(p, "corpo7", "corpo7_r68", CubeListBuilder.create().texOffs(178, 359).addBox(-3.0F, 0.0F, -3.5F, 6.0F, 1.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.1664F, 18.55F, 27.1997F, 0.9067F, 0.9051F, -3.1416F));
		osso(p, "corpo7", "corpo8", CubeListBuilder.create(), PartPose.offset(0.0F, 0.0F, 20.0F));
		osso(p, "corpo8", "corpo8_r1", CubeListBuilder.create().texOffs(972, 122).addBox(-2.0F, 0.0F, -7.0F, 4.0F, 1.0F, 14.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.673F, -7.3524F, 3.5F, -0.0967F, 0.0F, -0.4409F));
		osso(p, "corpo8", "corpo8_r2", CubeListBuilder.create().texOffs(0, 137).addBox(-2.0F, 0.0F, -7.0F, 4.0F, 1.0F, 14.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-4.9938F, -5.6273F, 3.5F, -0.0919F, 0.0F, -0.8234F));
		osso(p, "corpo8", "corpo8_r3", CubeListBuilder.create().texOffs(36, 137).addBox(-2.0F, 0.0F, -7.0F, 4.0F, 1.0F, 14.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-6.8796F, -3.0455F, 3.5F, -0.0491F, 0.0F, -1.0451F));
		osso(p, "corpo8", "corpo8_r4", CubeListBuilder.create().texOffs(72, 137).addBox(-2.0F, 0.0F, -7.0F, 4.0F, 1.0F, 14.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-7.7281F, -0.0317F, 3.5F, -0.0017F, 0.0F, -1.5708F));
		osso(p, "corpo8", "corpo8_r5", CubeListBuilder.create().texOffs(108, 137).addBox(-2.0F, 0.0F, -7.0F, 4.0F, 1.0F, 14.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-6.8796F, 2.9236F, 3.5F, -0.0486F, 0.0F, -2.1144F));
		osso(p, "corpo8", "corpo8_r6", CubeListBuilder.create().texOffs(144, 137).addBox(-2.0F, 0.0F, -7.0F, 4.0F, 1.0F, 14.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-4.9938F, 5.4022F, 3.5F, -0.0902F, 0.0F, -2.3385F));
		osso(p, "corpo8", "corpo8_r7", CubeListBuilder.create().texOffs(180, 137).addBox(-2.0F, 0.0F, -7.0F, 4.0F, 1.0F, 14.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.673F, 7.0583F, 3.5F, -0.0935F, 0.0F, -2.7162F));
		osso(p, "corpo8", "corpo8_r8", CubeListBuilder.create().texOffs(216, 137).addBox(-2.0F, 0.0F, -7.0F, 4.0F, 1.0F, 14.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 7.6399F, 3.5F, -0.0928F, 0.0F, 3.1416F));
		osso(p, "corpo8", "corpo8_r9", CubeListBuilder.create().texOffs(252, 137).addBox(-2.0F, 0.0F, -7.0F, 4.0F, 1.0F, 14.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.673F, 7.0583F, 3.5F, -0.0935F, 0.0F, 2.7162F));
		osso(p, "corpo8", "corpo8_r10", CubeListBuilder.create().texOffs(288, 137).addBox(-2.0F, 0.0F, -7.0F, 4.0F, 1.0F, 14.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(4.9938F, 5.4022F, 3.5F, -0.0902F, 0.0F, 2.3385F));
		osso(p, "corpo8", "corpo8_r11", CubeListBuilder.create().texOffs(324, 137).addBox(-2.0F, 0.0F, -7.0F, 4.0F, 1.0F, 14.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(6.8796F, 2.9236F, 3.5F, -0.0486F, 0.0F, 2.1144F));
		osso(p, "corpo8", "corpo8_r12", CubeListBuilder.create().texOffs(360, 137).addBox(-2.0F, 0.0F, -7.0F, 4.0F, 1.0F, 14.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(7.7281F, -0.0317F, 3.5F, -0.0017F, 0.0F, 1.5708F));
		osso(p, "corpo8", "corpo8_r13", CubeListBuilder.create().texOffs(396, 137).addBox(-2.0F, 0.0F, -7.0F, 4.0F, 1.0F, 14.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(6.8796F, -3.0455F, 3.5F, -0.0491F, 0.0F, 1.0451F));
		osso(p, "corpo8", "corpo8_r14", CubeListBuilder.create().texOffs(432, 137).addBox(-2.0F, 0.0F, -7.0F, 4.0F, 1.0F, 14.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(4.9938F, -5.6273F, 3.5F, -0.0919F, 0.0F, 0.8234F));
		osso(p, "corpo8", "corpo8_r15", CubeListBuilder.create().texOffs(468, 137).addBox(-2.0F, 0.0F, -7.0F, 4.0F, 1.0F, 14.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.673F, -7.3524F, 3.5F, -0.0967F, 0.0F, 0.4409F));
		osso(p, "corpo8", "corpo8_r16", CubeListBuilder.create().texOffs(504, 137).addBox(-2.0F, 0.0F, -7.0F, 4.0F, 1.0F, 14.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -7.9582F, 3.5F, -0.0966F, 0.0F, 0.0F));
		osso(p, "corpo8", "corpo8_r17", CubeListBuilder.create().texOffs(994, 152).addBox(-2.0F, 0.0F, -5.5F, 4.0F, 1.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.2859F, -6.4249F, 15.0F, -0.0746F, 0.0F, -0.4493F));
		osso(p, "corpo8", "corpo8_r18", CubeListBuilder.create().texOffs(994, 179).addBox(-2.0F, 0.0F, -5.5F, 4.0F, 1.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-4.3508F, -4.9174F, 15.0F, -0.071F, 0.0F, -0.7911F));
		osso(p, "corpo8", "corpo8_r19", CubeListBuilder.create().texOffs(908, 239).addBox(-2.0F, 0.0F, -5.5F, 4.0F, 1.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-6.5056F, -2.6613F, 15.0F, -0.0406F, 0.0F, -0.822F));
		osso(p, "corpo8", "corpo8_r20", CubeListBuilder.create().texOffs(938, 239).addBox(-2.0F, 0.0F, -5.5F, 4.0F, 1.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-7.6933F, -0.0277F, 15.0F, -0.0047F, 0.0F, -1.5708F));
		osso(p, "corpo8", "corpo8_r21", CubeListBuilder.create().texOffs(968, 239).addBox(-2.0F, 0.0F, -5.5F, 4.0F, 1.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-6.5056F, 2.5548F, 15.0F, -0.0399F, 0.0F, -2.34F));
		osso(p, "corpo8", "corpo8_r22", CubeListBuilder.create().texOffs(0, 251).addBox(-2.0F, 0.0F, -5.5F, 4.0F, 1.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-4.3508F, 4.7207F, 15.0F, -0.0696F, 0.0F, -2.3709F));
		osso(p, "corpo8", "corpo8_r23", CubeListBuilder.create().texOffs(546, 251).addBox(-1.5F, 0.0F, -5.5F, 3.0F, 1.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.2859F, 6.1679F, 15.0F, -0.0721F, 0.0F, -2.708F));
		osso(p, "corpo8", "corpo8_r24", CubeListBuilder.create().texOffs(574, 251).addBox(-1.5F, 0.0F, -5.5F, 3.0F, 1.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 6.676F, 15.0F, -0.0717F, 0.0F, 3.1416F));
		osso(p, "corpo8", "corpo8_r25", CubeListBuilder.create().texOffs(602, 251).addBox(-1.5F, 0.0F, -5.5F, 3.0F, 1.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.2859F, 6.1679F, 15.0F, -0.0721F, 0.0F, 2.708F));
		osso(p, "corpo8", "corpo8_r26", CubeListBuilder.create().texOffs(30, 251).addBox(-2.0F, 0.0F, -5.5F, 4.0F, 1.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(4.3508F, 4.7207F, 15.0F, -0.0696F, 0.0F, 2.3709F));
		osso(p, "corpo8", "corpo8_r27", CubeListBuilder.create().texOffs(60, 251).addBox(-2.0F, 0.0F, -5.5F, 4.0F, 1.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(6.5056F, 2.5548F, 15.0F, -0.0399F, 0.0F, 2.34F));
		osso(p, "corpo8", "corpo8_r28", CubeListBuilder.create().texOffs(90, 251).addBox(-2.0F, 0.0F, -5.5F, 4.0F, 1.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(7.6933F, -0.0277F, 15.0F, -0.0047F, 0.0F, 1.5708F));
		osso(p, "corpo8", "corpo8_r29", CubeListBuilder.create().texOffs(120, 251).addBox(-2.0F, 0.0F, -5.5F, 4.0F, 1.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(6.5056F, -2.6613F, 15.0F, -0.0406F, 0.0F, 0.822F));
		osso(p, "corpo8", "corpo8_r30", CubeListBuilder.create().texOffs(150, 251).addBox(-2.0F, 0.0F, -5.5F, 4.0F, 1.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(4.3508F, -4.9174F, 15.0F, -0.071F, 0.0F, 0.7911F));
		osso(p, "corpo8", "corpo8_r31", CubeListBuilder.create().texOffs(180, 251).addBox(-2.0F, 0.0F, -5.5F, 4.0F, 1.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.2859F, -6.4249F, 15.0F, -0.0746F, 0.0F, 0.4493F));
		osso(p, "corpo8", "corpo8_r32", CubeListBuilder.create().texOffs(630, 251).addBox(-1.5F, 0.0F, -5.5F, 3.0F, 1.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -6.9542F, 15.0F, -0.0747F, 0.0F, 0.0F));
	}

	private static void parte26(Map<String, PartDefinition> p) {
		osso(p, "corpo8", "corpo9", CubeListBuilder.create(), PartPose.offset(0.0F, 0.0F, 20.0F));
		osso(p, "corpo9", "corpo9_r1", CubeListBuilder.create().texOffs(990, 0).addBox(-1.5F, 0.0F, -7.0F, 3.0F, 1.0F, 14.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.9719F, -5.6599F, 3.5F, -0.1002F, 0.0F, -0.4576F));
		osso(p, "corpo9", "corpo9_r2", CubeListBuilder.create().texOffs(988, 62).addBox(-2.0F, 0.0F, -7.0F, 4.0F, 1.0F, 14.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-3.7998F, -4.3319F, 3.5F, -0.0989F, 0.0F, -0.7743F));
		osso(p, "corpo9", "corpo9_r3", CubeListBuilder.create().texOffs(640, 122).addBox(-2.5F, 0.0F, -7.0F, 5.0F, 1.0F, 14.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-5.9754F, -2.3444F, 3.5F, -0.0769F, 0.0F, -0.7158F));
		osso(p, "corpo9", "corpo9_r4", CubeListBuilder.create().texOffs(792, 122).addBox(-2.0F, 0.0F, -7.0F, 4.0F, 1.0F, 14.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-7.27F, -0.0244F, 3.5F, -0.0653F, 0.0F, -1.5708F));
		osso(p, "corpo9", "corpo9_r5", CubeListBuilder.create().texOffs(678, 122).addBox(-2.5F, 0.0F, -7.0F, 5.0F, 1.0F, 14.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-5.9754F, 2.2506F, 3.5F, -0.0751F, 0.0F, -2.446F));
		osso(p, "corpo9", "corpo9_r6", CubeListBuilder.create().texOffs(828, 122).addBox(-2.0F, 0.0F, -7.0F, 4.0F, 1.0F, 14.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-3.7998F, 4.1586F, 3.5F, -0.0968F, 0.0F, -2.3877F));
		osso(p, "corpo9", "corpo9_r7", CubeListBuilder.create().texOffs(540, 137).addBox(-1.5F, 0.0F, -7.0F, 3.0F, 1.0F, 14.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.9719F, 5.4335F, 3.5F, -0.097F, 0.0F, -2.7F));
		osso(p, "corpo9", "corpo9_r8", CubeListBuilder.create().texOffs(574, 137).addBox(-1.5F, 0.0F, -7.0F, 3.0F, 1.0F, 14.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 5.8812F, 3.5F, -0.0962F, 0.0F, 3.1416F));
		osso(p, "corpo9", "corpo9_r9", CubeListBuilder.create().texOffs(608, 137).addBox(-1.5F, 0.0F, -7.0F, 3.0F, 1.0F, 14.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.9719F, 5.4335F, 3.5F, -0.097F, 0.0F, 2.7F));
		osso(p, "corpo9", "corpo9_r10", CubeListBuilder.create().texOffs(864, 122).addBox(-2.0F, 0.0F, -7.0F, 4.0F, 1.0F, 14.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(3.7998F, 4.1586F, 3.5F, -0.0968F, 0.0F, 2.3877F));
		osso(p, "corpo9", "corpo9_r11", CubeListBuilder.create().texOffs(716, 122).addBox(-2.5F, 0.0F, -7.0F, 5.0F, 1.0F, 14.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(5.9754F, 2.2506F, 3.5F, -0.0751F, 0.0F, 2.446F));
		osso(p, "corpo9", "corpo9_r12", CubeListBuilder.create().texOffs(900, 122).addBox(-2.0F, 0.0F, -7.0F, 4.0F, 1.0F, 14.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(7.27F, -0.0244F, 3.5F, -0.0653F, 0.0F, 1.5708F));
		osso(p, "corpo9", "corpo9_r13", CubeListBuilder.create().texOffs(754, 122).addBox(-2.5F, 0.0F, -7.0F, 5.0F, 1.0F, 14.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(5.9754F, -2.3444F, 3.5F, -0.0769F, 0.0F, 0.7158F));
		osso(p, "corpo9", "corpo9_r14", CubeListBuilder.create().texOffs(936, 122).addBox(-2.0F, 0.0F, -7.0F, 4.0F, 1.0F, 14.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(3.7998F, -4.3319F, 3.5F, -0.0989F, 0.0F, 0.7743F));
		osso(p, "corpo9", "corpo9_r15", CubeListBuilder.create().texOffs(642, 137).addBox(-1.5F, 0.0F, -7.0F, 3.0F, 1.0F, 14.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.9719F, -5.6599F, 3.5F, -0.1002F, 0.0F, 0.4576F));
		osso(p, "corpo9", "corpo9_r16", CubeListBuilder.create().texOffs(676, 137).addBox(-1.5F, 0.0F, -7.0F, 3.0F, 1.0F, 14.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -6.1262F, 3.5F, -0.1002F, 0.0F, 0.0F));
		osso(p, "corpo9", "corpo9_r17", CubeListBuilder.create().texOffs(210, 251).addBox(-1.5F, 0.0F, -5.5F, 3.0F, 1.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.6101F, -4.7933F, 15.0F, -0.0566F, 0.0F, -0.4722F));
		osso(p, "corpo9", "corpo9_r18", CubeListBuilder.create().texOffs(238, 251).addBox(-1.5F, 0.0F, -5.5F, 3.0F, 1.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-3.062F, -3.6687F, 15.0F, -0.0694F, 0.0F, -0.8217F));
		osso(p, "corpo9", "corpo9_r19", CubeListBuilder.create().texOffs(204, 239).addBox(-2.5F, 0.0F, -5.5F, 5.0F, 1.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-4.5623F, -1.9855F, 15.0F, -0.155F, 0.0F, -0.8595F));
		osso(p, "corpo9", "corpo9_r20", CubeListBuilder.create().texOffs(266, 251).addBox(-1.5F, 0.0F, -5.5F, 3.0F, 1.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-5.384F, -0.0206F, 15.0F, -0.2843F, 0.0F, -1.5708F));
		osso(p, "corpo9", "corpo9_r21", CubeListBuilder.create().texOffs(236, 239).addBox(-2.5F, 0.0F, -5.5F, 5.0F, 1.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-4.5623F, 1.906F, 15.0F, -0.1523F, 0.0F, -2.3024F));
		osso(p, "corpo9", "corpo9_r22", CubeListBuilder.create().texOffs(294, 251).addBox(-1.5F, 0.0F, -5.5F, 3.0F, 1.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-3.062F, 3.5219F, 15.0F, -0.0681F, 0.0F, -2.3403F));
		osso(p, "corpo9", "corpo9_r23", CubeListBuilder.create().texOffs(322, 251).addBox(-1.5F, 0.0F, -5.5F, 3.0F, 1.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.6101F, 4.6016F, 15.0F, -0.0548F, 0.0F, -2.6857F));
		osso(p, "corpo9", "corpo9_r24", CubeListBuilder.create().texOffs(350, 251).addBox(-1.5F, 0.0F, -5.5F, 3.0F, 1.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 4.9807F, 15.0F, -0.0545F, 0.0F, 3.1416F));
		osso(p, "corpo9", "corpo9_r25", CubeListBuilder.create().texOffs(378, 251).addBox(-1.5F, 0.0F, -5.5F, 3.0F, 1.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.6101F, 4.6016F, 15.0F, -0.0548F, 0.0F, 2.6857F));
		osso(p, "corpo9", "corpo9_r26", CubeListBuilder.create().texOffs(406, 251).addBox(-1.5F, 0.0F, -5.5F, 3.0F, 1.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(3.062F, 3.5219F, 15.0F, -0.0681F, 0.0F, 2.3403F));
		osso(p, "corpo9", "corpo9_r27", CubeListBuilder.create().texOffs(268, 239).addBox(-2.5F, 0.0F, -5.5F, 5.0F, 1.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(4.5623F, 1.906F, 15.0F, -0.1523F, 0.0F, 2.3024F));
		osso(p, "corpo9", "corpo9_r28", CubeListBuilder.create().texOffs(434, 251).addBox(-1.5F, 0.0F, -5.5F, 3.0F, 1.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(5.384F, -0.0206F, 15.0F, -0.2843F, 0.0F, 1.5708F));
		osso(p, "corpo9", "corpo9_r29", CubeListBuilder.create().texOffs(300, 239).addBox(-2.5F, 0.0F, -5.5F, 5.0F, 1.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(4.5623F, -1.9855F, 15.0F, -0.155F, 0.0F, 0.8595F));
		osso(p, "corpo9", "corpo9_r30", CubeListBuilder.create().texOffs(462, 251).addBox(-1.5F, 0.0F, -5.5F, 3.0F, 1.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(3.062F, -3.6687F, 15.0F, -0.0694F, 0.0F, 0.8217F));
		osso(p, "corpo9", "corpo9_r31", CubeListBuilder.create().texOffs(490, 251).addBox(-1.5F, 0.0F, -5.5F, 3.0F, 1.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.6101F, -4.7933F, 15.0F, -0.0566F, 0.0F, 0.4722F));
		osso(p, "corpo9", "corpo9_r32", CubeListBuilder.create().texOffs(518, 251).addBox(-1.5F, 0.0F, -5.5F, 3.0F, 1.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -5.1883F, 15.0F, -0.0568F, 0.0F, 0.0F));
		osso(p, "corpo9", "cauda", CubeListBuilder.create(), PartPose.offset(0.0F, 0.0F, 16.0F));
		osso(p, "cauda", "cauda_cima", CubeListBuilder.create(), PartPose.offset(0.0F, 0.0F, 4.0F));
		osso(p, "cauda_cima", "cauda_cima_r1", CubeListBuilder.create().texOffs(184, 166).addBox(-4.5F, 0.0F, -6.0F, 9.0F, 1.0F, 12.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.2775F, -3.25F, -7.9016F, 1.2493F, 0.8283F, 0.0F));
		osso(p, "cauda_cima", "cauda_cima_r2", CubeListBuilder.create().texOffs(956, 166).addBox(-7.0F, 0.0F, -5.5F, 14.0F, 1.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.9808F, -3.25F, -2.3337F, 1.5033F, 1.4692F, 0.0F));
		osso(p, "cauda_cima", "cauda_cima_r3", CubeListBuilder.create().texOffs(716, 166).addBox(-10.5F, 0.0F, -5.5F, 21.0F, 1.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.7715F, -3.25F, 10.1939F, -1.5991F, 1.3775F, 3.1416F));
		osso(p, "cauda_cima", "cauda_cima_r4", CubeListBuilder.create().texOffs(780, 166).addBox(-10.5F, 0.0F, -5.5F, 21.0F, 1.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.6352F, -3.25F, 10.1939F, -1.598F, -1.3618F, 3.1416F));
		osso(p, "cauda_cima", "cauda_cima_r5", CubeListBuilder.create().texOffs(0, 179).addBox(-7.0F, 0.0F, -5.5F, 14.0F, 1.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.9808F, -3.25F, -2.3337F, 1.5033F, -1.4692F, 0.0F));
	}

	private static void parte27(Map<String, PartDefinition> p) {
		osso(p, "cauda_cima", "cauda_cima_r6", CubeListBuilder.create().texOffs(226, 166).addBox(-4.5F, 0.0F, -6.0F, 9.0F, 1.0F, 12.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.2775F, -3.25F, -7.9016F, 1.2493F, -0.8283F, 0.0F));
		osso(p, "cauda_cima", "cauda_cima_r7", CubeListBuilder.create().texOffs(762, 137).addBox(-4.0F, 0.0F, -6.5F, 8.0F, 1.0F, 13.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.1146F, -13.75F, -2.1551F, 1.1279F, 0.723F, 0.0F));
		osso(p, "cauda_cima", "cauda_cima_r8", CubeListBuilder.create().texOffs(50, 179).addBox(-6.5F, 0.0F, -5.5F, 13.0F, 1.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.6007F, -13.75F, 1.7791F, 1.4763F, 1.4455F, 0.0F));
		osso(p, "cauda_cima", "cauda_cima_r9", CubeListBuilder.create().texOffs(844, 166).addBox(-8.5F, 0.0F, -5.5F, 17.0F, 1.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.5456F, -13.75F, 10.6309F, -1.5633F, 1.3336F, 3.1416F));
		osso(p, "cauda_cima", "cauda_cima_r10", CubeListBuilder.create().texOffs(900, 166).addBox(-8.5F, 0.0F, -5.5F, 17.0F, 1.0F, 11.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(1.4267F, -13.75F, 10.6309F, -1.5593F, -1.3146F, 3.1416F));
		osso(p, "cauda_cima", "cauda_cima_r11", CubeListBuilder.create().texOffs(98, 179).addBox(-6.5F, 0.0F, -5.5F, 13.0F, 1.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.6007F, -13.75F, 1.7791F, 1.4763F, -1.4455F, 0.0F));
		osso(p, "cauda_cima", "cauda_cima_r12", CubeListBuilder.create().texOffs(804, 137).addBox(-4.0F, 0.0F, -6.5F, 8.0F, 1.0F, 13.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.1146F, -13.75F, -2.1551F, 1.1279F, -0.723F, 0.0F));
		osso(p, "cauda_cima", "cauda_cima_r13", CubeListBuilder.create().texOffs(522, 0).addBox(-4.0F, 0.0F, -8.0F, 8.0F, 1.0F, 16.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.9273F, -25.3F, 5.6181F, 1.0222F, 0.5764F, 0.0F));
		osso(p, "cauda_cima", "cauda_cima_r14", CubeListBuilder.create().texOffs(112, 47).addBox(-6.5F, 0.0F, -7.0F, 13.0F, 1.0F, 14.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.1636F, -25.3F, 8.0293F, 1.4319F, 1.4015F, 0.0F));
		osso(p, "cauda_cima", "cauda_cima_r15", CubeListBuilder.create().texOffs(764, 31).addBox(-7.5F, 0.0F, -7.0F, 15.0F, 1.0F, 14.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.2858F, -25.3F, 13.4546F, -1.4849F, 1.2537F, 3.1416F));
		osso(p, "cauda_cima", "cauda_cima_r16", CubeListBuilder.create().texOffs(822, 31).addBox(-7.5F, 0.0F, -7.0F, 15.0F, 1.0F, 14.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.1869F, -25.3F, 13.4546F, -1.4751F, -1.2292F, 3.1416F));
		osso(p, "cauda_cima", "cauda_cima_r17", CubeListBuilder.create().texOffs(166, 47).addBox(-6.5F, 0.0F, -7.0F, 13.0F, 1.0F, 14.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.1636F, -25.3F, 8.0293F, 1.4319F, -1.4015F, 0.0F));
		osso(p, "cauda_cima", "cauda_cima_r18", CubeListBuilder.create().texOffs(570, 0).addBox(-4.0F, 0.0F, -8.0F, 8.0F, 1.0F, 16.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.9273F, -25.3F, 5.6181F, 1.0222F, -0.5764F, 0.0F));
		osso(p, "cauda_cima", "cauda_cima_r19", CubeListBuilder.create().texOffs(134, 0).addBox(-3.5F, 0.0F, -8.5F, 7.0F, 1.0F, 17.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.7108F, -37.9F, 15.2666F, 0.9281F, 0.4233F, 0.0F));
		osso(p, "cauda_cima", "cauda_cima_r20", CubeListBuilder.create().texOffs(220, 47).addBox(-6.5F, 0.0F, -7.0F, 13.0F, 1.0F, 14.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.6585F, -37.9F, 16.5474F, 1.3547F, 1.329F, 0.0F));
		osso(p, "cauda_cima", "cauda_cima_r21", CubeListBuilder.create().texOffs(274, 47).addBox(-6.5F, 0.0F, -7.0F, 13.0F, 1.0F, 14.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.9856F, -37.9F, 19.4292F, -1.3396F, 1.1285F, 3.1416F));
		osso(p, "cauda_cima", "cauda_cima_r22", CubeListBuilder.create().texOffs(328, 47).addBox(-6.5F, 0.0F, -7.0F, 13.0F, 1.0F, 14.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.9098F, -37.9F, 19.4292F, -1.3215F, -1.0968F, 3.1416F));
		osso(p, "cauda_cima", "cauda_cima_r23", CubeListBuilder.create().texOffs(382, 47).addBox(-6.5F, 0.0F, -7.0F, 13.0F, 1.0F, 14.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.6585F, -37.9F, 16.5474F, 1.3547F, -1.329F, 0.0F));
		osso(p, "cauda_cima", "cauda_cima_r24", CubeListBuilder.create().texOffs(182, 0).addBox(-3.5F, 0.0F, -8.5F, 7.0F, 1.0F, 17.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.7108F, -37.9F, 15.2666F, 0.9281F, -0.4233F, 0.0F));
		osso(p, "cauda_cima", "cauda_cima_r25", CubeListBuilder.create().texOffs(230, 0).addBox(-3.0F, 0.0F, -8.5F, 6.0F, 1.0F, 17.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.4733F, -50.5F, 26.0035F, 0.8736F, 0.3713F, 0.0F));
		osso(p, "cauda_cima", "cauda_cima_r26", CubeListBuilder.create().texOffs(436, 47).addBox(-6.5F, 0.0F, -7.0F, 13.0F, 1.0F, 14.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.1045F, -50.5F, 26.7408F, 1.2947F, 1.2928F, 0.0F));
		osso(p, "cauda_cima", "cauda_cima_r27", CubeListBuilder.create().texOffs(490, 47).addBox(-6.5F, 0.0F, -7.0F, 13.0F, 1.0F, 14.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.6564F, -50.5F, 28.3996F, -1.2159F, 1.0696F, 3.1416F));
		osso(p, "cauda_cima", "cauda_cima_r28", CubeListBuilder.create().texOffs(544, 47).addBox(-6.5F, 0.0F, -7.0F, 13.0F, 1.0F, 14.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.6059F, -50.5F, 28.3996F, -1.1925F, -1.0351F, 3.1416F));
		osso(p, "cauda_cima", "cauda_cima_r29", CubeListBuilder.create().texOffs(598, 47).addBox(-6.5F, 0.0F, -7.0F, 13.0F, 1.0F, 14.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.1045F, -50.5F, 26.7408F, 1.2947F, -1.2928F, 0.0F));
		osso(p, "cauda_cima", "cauda_cima_r30", CubeListBuilder.create().texOffs(276, 0).addBox(-3.0F, 0.0F, -8.5F, 6.0F, 1.0F, 17.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.4733F, -50.5F, 26.0035F, 0.8736F, -0.3713F, 0.0F));
		osso(p, "cauda_cima", "cauda_cima_r31", CubeListBuilder.create().texOffs(112, 31).addBox(-4.0F, 0.0F, -7.5F, 8.0F, 1.0F, 15.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.1965F, -62.4F, 36.8836F, 0.9188F, 0.6531F, 0.0F));
		osso(p, "cauda_cima", "cauda_cima_r32", CubeListBuilder.create().texOffs(706, 152).addBox(-6.0F, 0.0F, -6.0F, 12.0F, 1.0F, 12.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.4585F, -62.4F, 37.4849F, 1.3757F, 1.4266F, 0.0F));
		osso(p, "cauda_cima", "cauda_cima_r33", CubeListBuilder.create().texOffs(456, 152).addBox(-6.5F, 0.0F, -6.0F, 13.0F, 1.0F, 12.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.2725F, -62.4F, 38.8379F, -1.3578F, 1.2989F, 3.1416F));
		osso(p, "cauda_cima", "cauda_cima_r34", CubeListBuilder.create().texOffs(710, 137).addBox(-6.5F, 0.0F, -6.5F, 13.0F, 1.0F, 13.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.2515F, -62.4F, 38.8379F, -1.3366F, -1.2775F, 3.1416F));
		osso(p, "cauda_cima", "cauda_cima_r35", CubeListBuilder.create().texOffs(754, 152).addBox(-6.0F, 0.0F, -6.0F, 12.0F, 1.0F, 12.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.4585F, -62.4F, 37.4849F, 1.3757F, -1.4266F, 0.0F));
		osso(p, "cauda_cima", "cauda_cima_r36", CubeListBuilder.create().texOffs(158, 31).addBox(-4.0F, 0.0F, -7.5F, 8.0F, 1.0F, 15.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.1965F, -62.4F, 36.8836F, 0.9188F, -0.6531F, 0.0F));
		osso(p, "cauda", "cauda_baixo", CubeListBuilder.create(), PartPose.offset(0.0F, 0.0F, 4.0F));
		osso(p, "cauda_baixo", "cauda_baixo_r1", CubeListBuilder.create().texOffs(912, 340).addBox(-3.5F, 0.0F, -4.0F, 7.0F, 1.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.1014F, 1.6F, -9.2496F, 1.3348F, -0.8623F, -3.1416F));
		osso(p, "cauda_baixo", "cauda_baixo_r2", CubeListBuilder.create().texOffs(704, 340).addBox(-5.5F, 0.0F, -4.0F, 11.0F, 1.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.57F, 1.6F, -4.1085F, 1.5163F, -1.4759F, -3.1416F));
		osso(p, "cauda_baixo", "cauda_baixo_r3", CubeListBuilder.create().texOffs(204, 340).addBox(-11.0F, 0.0F, -4.0F, 22.0F, 1.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.5273F, 1.6F, 7.459F, -1.6734F, -1.39F, 0.0F));
		osso(p, "cauda_baixo", "cauda_baixo_r4", CubeListBuilder.create().texOffs(264, 340).addBox(-11.0F, 0.0F, -4.0F, 22.0F, 1.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.4098F, 1.6F, 7.459F, -1.6775F, 1.3753F, 0.0F));
		osso(p, "cauda_baixo", "cauda_baixo_r5", CubeListBuilder.create().texOffs(742, 340).addBox(-5.5F, 0.0F, -4.0F, 11.0F, 1.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.57F, 1.6F, -4.1085F, 1.5163F, 1.4759F, -3.1416F));
		osso(p, "cauda_baixo", "cauda_baixo_r6", CubeListBuilder.create().texOffs(942, 340).addBox(-3.5F, 0.0F, -4.0F, 7.0F, 1.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.1014F, 1.6F, -9.2496F, 1.3348F, 0.8623F, -3.1416F));
		osso(p, "cauda_baixo", "cauda_baixo_r7", CubeListBuilder.create().texOffs(160, 330).addBox(-3.0F, 0.0F, -4.5F, 6.0F, 1.0F, 9.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.9618F, 8.8F, -6.2382F, 1.2153F, -0.7503F, -3.1416F));
		osso(p, "cauda_baixo", "cauda_baixo_r8", CubeListBuilder.create().texOffs(780, 340).addBox(-4.5F, 0.0F, -4.0F, 9.0F, 1.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.2442F, 8.8F, -2.6519F, 1.4902F, -1.4522F, -3.1416F));
	}

	private static void parte28(Map<String, PartDefinition> p) {
		osso(p, "cauda_baixo", "cauda_baixo_r9", CubeListBuilder.create().texOffs(444, 340).addBox(-7.5F, 0.0F, -4.0F, 15.0F, 1.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.3337F, 8.8F, 5.4172F, -1.6284F, -1.3458F, 0.0F));
		osso(p, "cauda_baixo", "cauda_baixo_r10", CubeListBuilder.create().texOffs(490, 340).addBox(-7.5F, 0.0F, -4.0F, 15.0F, 1.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.2311F, 8.8F, 5.4172F, -1.6287F, 1.3278F, 0.0F));
		osso(p, "cauda_baixo", "cauda_baixo_r11", CubeListBuilder.create().texOffs(814, 340).addBox(-4.5F, 0.0F, -4.0F, 9.0F, 1.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.2442F, 8.8F, -2.6519F, 1.4902F, 1.4522F, -3.1416F));
		osso(p, "cauda_baixo", "cauda_baixo_r12", CubeListBuilder.create().texOffs(190, 330).addBox(-3.0F, 0.0F, -4.5F, 6.0F, 1.0F, 9.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.9618F, 8.8F, -6.2382F, 1.2153F, 0.7503F, -3.1416F));
		osso(p, "cauda_baixo", "cauda_baixo_r13", CubeListBuilder.create().texOffs(720, 227).addBox(-3.0F, 0.0F, -5.5F, 6.0F, 1.0F, 11.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-0.8012F, 16.72F, -1.8982F, 1.1086F, -0.6191F, -3.1416F));
		osso(p, "cauda_baixo", "cauda_baixo_r14", CubeListBuilder.create().texOffs(440, 275).addBox(-4.5F, 0.0F, -5.0F, 9.0F, 1.0F, 10.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-1.8695F, 16.72F, 0.3853F, 1.4532F, -1.4161F, -3.1416F));
		osso(p, "cauda_baixo", "cauda_baixo_r15", CubeListBuilder.create().texOffs(644, 263).addBox(-5.5F, 0.0F, -5.0F, 11.0F, 1.0F, 10.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.111F, 16.72F, 5.5232F, -1.558F, -1.2799F, 0.0F));
		osso(p, "cauda_baixo", "cauda_baixo_r16", CubeListBuilder.create().texOffs(686, 263).addBox(-5.5F, 0.0F, -5.0F, 11.0F, 1.0F, 10.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.0256F, 16.72F, 5.5232F, -1.5527F, 1.2571F, 0.0F));
		osso(p, "cauda_baixo", "cauda_baixo_r17", CubeListBuilder.create().texOffs(478, 275).addBox(-4.5F, 0.0F, -5.0F, 9.0F, 1.0F, 10.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.8695F, 16.72F, 0.3853F, 1.4532F, 1.4161F, -3.1416F));
		osso(p, "cauda_baixo", "cauda_baixo_r18", CubeListBuilder.create().texOffs(754, 227).addBox(-3.0F, 0.0F, -5.5F, 6.0F, 1.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.8012F, 16.72F, -1.8982F, 1.1086F, 0.6191F, -3.1416F));
		osso(p, "cauda_baixo", "cauda_baixo_r19", CubeListBuilder.create().texOffs(992, 31).addBox(-2.5F, 0.0F, -5.5F, 5.0F, 1.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.6157F, 25.36F, 3.7254F, 1.0074F, -0.4919F, -3.1416F));
		osso(p, "cauda_baixo", "cauda_baixo_r20", CubeListBuilder.create().texOffs(516, 275).addBox(-4.5F, 0.0F, -5.0F, 9.0F, 1.0F, 10.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.4366F, 25.36F, 5.045F, 1.3955F, -1.3663F, -3.1416F));
		osso(p, "cauda_baixo", "cauda_baixo_r21", CubeListBuilder.create().texOffs(980, 263).addBox(-5.0F, 0.0F, -5.0F, 10.0F, 1.0F, 10.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.8537F, 25.36F, 8.014F, -1.4389F, -1.1919F, 0.0F));
		osso(p, "cauda_baixo", "cauda_baixo_r22", CubeListBuilder.create().texOffs(0, 275).addBox(-5.0F, 0.0F, -5.0F, 10.0F, 1.0F, 10.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.7881F, 25.36F, 8.014F, -1.4252F, 1.1636F, 0.0F));
		osso(p, "cauda_baixo", "cauda_baixo_r23", CubeListBuilder.create().texOffs(554, 275).addBox(-4.5F, 0.0F, -5.0F, 9.0F, 1.0F, 10.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.4366F, 25.36F, 5.045F, 1.3955F, 1.3663F, -3.1416F));
		osso(p, "cauda_baixo", "cauda_baixo_r24", CubeListBuilder.create().texOffs(992, 227).addBox(-2.5F, 0.0F, -5.5F, 5.0F, 1.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.6157F, 25.36F, 3.7254F, 1.0074F, 0.4919F, -3.1416F));
		osso(p, "cauda_baixo", "cauda_baixo_r25", CubeListBuilder.create().texOffs(648, 166).addBox(-2.5F, 0.0F, -6.0F, 5.0F, 1.0F, 12.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.4121F, 34.0F, 10.2006F, 0.945F, -0.46F, -3.1416F));
		osso(p, "cauda_baixo", "cauda_baixo_r26", CubeListBuilder.create().texOffs(592, 275).addBox(-4.5F, 0.0F, -5.0F, 9.0F, 1.0F, 10.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-0.9617F, 34.0F, 11.0173F, 1.3513F, -1.3502F, -3.1416F));
		osso(p, "cauda_baixo", "cauda_baixo_r27", CubeListBuilder.create().texOffs(40, 275).addBox(-5.0F, 0.0F, -5.0F, 10.0F, 1.0F, 10.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.5715F, 34.0F, 12.8549F, -1.3362F, -1.1642F, 0.0F));
		osso(p, "cauda_baixo", "cauda_baixo_r28", CubeListBuilder.create().texOffs(80, 275).addBox(-5.0F, 0.0F, -5.0F, 10.0F, 1.0F, 10.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.5275F, 34.0F, 12.8549F, -1.316F, 1.1343F, 0.0F));
		osso(p, "cauda_baixo", "cauda_baixo_r29", CubeListBuilder.create().texOffs(630, 275).addBox(-4.5F, 0.0F, -5.0F, 9.0F, 1.0F, 10.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.9617F, 34.0F, 11.0173F, 1.3513F, 1.3502F, -3.1416F));
		osso(p, "cauda_baixo", "cauda_baixo_r30", CubeListBuilder.create().texOffs(682, 166).addBox(-2.5F, 0.0F, -6.0F, 5.0F, 1.0F, 12.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.4121F, 34.0F, 10.2006F, 0.945F, 0.46F, -3.1416F));
		osso(p, "cauda_baixo", "cauda_baixo_r31", CubeListBuilder.create().texOffs(612, 297).addBox(-3.0F, 0.0F, -5.0F, 6.0F, 1.0F, 10.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-0.1748F, 42.16F, 16.8906F, 0.9938F, -0.7376F, -3.1416F));
		osso(p, "cauda_baixo", "cauda_baixo_r32", CubeListBuilder.create().texOffs(658, 319).addBox(-4.0F, 0.0F, -4.5F, 8.0F, 1.0F, 9.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.408F, 42.16F, 17.5261F, 1.3925F, -1.4491F, -3.1416F));
		osso(p, "cauda_baixo", "cauda_baixo_r33", CubeListBuilder.create().texOffs(442, 319).addBox(-4.5F, 0.0F, -4.5F, 9.0F, 1.0F, 9.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.2424F, 42.16F, 18.9558F, -1.4302F, -1.3402F, 0.0F));
		osso(p, "cauda_baixo", "cauda_baixo_r34", CubeListBuilder.create().texOffs(478, 319).addBox(-4.5F, 0.0F, -4.5F, 9.0F, 1.0F, 9.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.2238F, 42.16F, 18.9558F, -1.4122F, 1.3217F, 0.0F));
		osso(p, "cauda_baixo", "cauda_baixo_r35", CubeListBuilder.create().texOffs(692, 319).addBox(-4.0F, 0.0F, -4.5F, 8.0F, 1.0F, 9.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.408F, 42.16F, 17.5261F, 1.3925F, 1.4491F, -3.1416F));
		osso(p, "cauda_baixo", "cauda_baixo_r36", CubeListBuilder.create().texOffs(644, 297).addBox(-3.0F, 0.0F, -5.0F, 6.0F, 1.0F, 10.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.1748F, 42.16F, 16.8906F, 0.9938F, 0.7376F, -3.1416F));
	}

	@Override
	public void setupAnim(T entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
	}

	@Override
	public void renderToBuffer(PoseStack poseStack, VertexConsumer vertexConsumer, int packedLight, int packedOverlay, int rgb) {
		tubarao.render(poseStack, vertexConsumer, packedLight, packedOverlay, rgb);
	}
}