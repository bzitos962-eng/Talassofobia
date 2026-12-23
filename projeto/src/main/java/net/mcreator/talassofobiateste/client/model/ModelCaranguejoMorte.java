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

// Gerado de caranguejo_morte.bbmodel por exportar_java.py
public class ModelCaranguejoMorte<T extends Entity> extends EntityModel<T> {
	public static final ModelLayerLocation LAYER_LOCATION = new ModelLayerLocation(ResourceLocation.fromNamespaceAndPath("talassofobia_teste", "model_caranguejo_morte"), "main");
	public final ModelPart caranguejo;

	public ModelCaranguejoMorte(ModelPart root) {
		this.caranguejo = root.getChild("caranguejo");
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
		return LayerDefinition.create(meshdefinition, 1024, 960);
	}

	private static void osso(Map<String, PartDefinition> p, String pai, String nome, CubeListBuilder cubos, PartPose pose) {
		p.put(nome, p.get(pai).addOrReplaceChild(nome, cubos, pose));
	}

	private static void parte0(Map<String, PartDefinition> p) {
		osso(p, "", "caranguejo", CubeListBuilder.create(), PartPose.offset(0.0F, -38.0F, 0.0F));
		osso(p, "caranguejo", "corpo", CubeListBuilder.create(), PartPose.offset(0.0F, 0.0F, 0.0F));
		osso(p, "corpo", "corpo_r1", CubeListBuilder.create().texOffs(214, 862).addBox(-3.0F, 0.0F, -5.0F, 6.0F, 1.0F, 10.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-6.4603F, -0.8678F, -31.0F, 0.8652F, 0.0F, -1.2008F));
		osso(p, "corpo", "corpo_r2", CubeListBuilder.create().texOffs(722, 862).addBox(-4.0F, 0.0F, -4.5F, 8.0F, 1.0F, 9.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-5.1808F, -2.4314F, -31.0F, 0.7322F, 0.0F, -0.6358F));
		osso(p, "corpo", "corpo_r3", CubeListBuilder.create().texOffs(994, 388).addBox(-3.5F, 0.0F, -4.0F, 7.0F, 1.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.8751F, -3.5135F, -31.0F, 0.617F, 0.0F, -0.2762F));
		osso(p, "corpo", "corpo_r4", CubeListBuilder.create().texOffs(130, 874).addBox(-3.0F, 0.0F, -4.0F, 6.0F, 1.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -3.8997F, -31.0F, 0.5763F, 0.0F, 0.0F));
		osso(p, "corpo", "corpo_r5", CubeListBuilder.create().texOffs(100, 874).addBox(-3.5F, 0.0F, -4.0F, 7.0F, 1.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.8751F, -3.5135F, -31.0F, 0.617F, 0.0F, 0.2762F));
		osso(p, "corpo", "corpo_r6", CubeListBuilder.create().texOffs(756, 862).addBox(-4.0F, 0.0F, -4.5F, 8.0F, 1.0F, 9.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(5.1808F, -2.4314F, -31.0F, 0.7322F, 0.0F, 0.6358F));
		osso(p, "corpo", "corpo_r7", CubeListBuilder.create().texOffs(246, 862).addBox(-3.0F, 0.0F, -5.0F, 6.0F, 1.0F, 10.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(6.4603F, -0.8678F, -31.0F, 0.8652F, 0.0F, 1.2008F));
		osso(p, "corpo", "corpo_r8", CubeListBuilder.create().texOffs(278, 862).addBox(-3.0F, 0.0F, -5.0F, 6.0F, 1.0F, 10.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(6.4603F, 0.4773F, -31.0F, 0.7997F, 0.0F, 2.185F));
		osso(p, "corpo", "corpo_r9", CubeListBuilder.create().texOffs(0, 874).addBox(-4.5F, 0.0F, -4.0F, 9.0F, 1.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(5.1808F, 1.3373F, -31.0F, 0.5176F, 0.0F, 2.756F));
		osso(p, "corpo", "corpo_r10", CubeListBuilder.create().texOffs(488, 874).addBox(-4.0F, 0.0F, -3.5F, 8.0F, 1.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.8751F, 1.9324F, -31.0F, 0.3811F, 0.0F, 2.987F));
		osso(p, "corpo", "corpo_r11", CubeListBuilder.create().texOffs(548, 874).addBox(-3.0F, 0.0F, -3.5F, 6.0F, 1.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 2.1448F, -31.0F, 0.3433F, 0.0F, -3.1416F));
		osso(p, "corpo", "corpo_r12", CubeListBuilder.create().texOffs(518, 874).addBox(-4.0F, 0.0F, -3.5F, 8.0F, 1.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.8751F, 1.9324F, -31.0F, 0.3811F, 0.0F, -2.987F));
		osso(p, "corpo", "corpo_r13", CubeListBuilder.create().texOffs(34, 874).addBox(-4.5F, 0.0F, -4.0F, 9.0F, 1.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-5.1808F, 1.3373F, -31.0F, 0.5176F, 0.0F, -2.756F));
		osso(p, "corpo", "corpo_r14", CubeListBuilder.create().texOffs(310, 862).addBox(-3.0F, 0.0F, -5.0F, 6.0F, 1.0F, 10.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-6.4603F, 0.4773F, -31.0F, 0.7997F, 0.0F, -2.185F));
		osso(p, "corpo", "corpo_r15", CubeListBuilder.create().texOffs(342, 862).addBox(-3.0F, 0.0F, -5.0F, 6.0F, 1.0F, 10.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-12.3916F, -1.7501F, -24.0F, 0.5282F, 0.0F, -1.2174F));
		osso(p, "corpo", "corpo_r16", CubeListBuilder.create().texOffs(34, 862).addBox(-4.0F, 0.0F, -5.0F, 8.0F, 1.0F, 10.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-9.9373F, -4.9038F, -24.0F, 0.4902F, 0.0F, -0.6599F));
		osso(p, "corpo", "corpo_r17", CubeListBuilder.create().texOffs(70, 862).addBox(-4.0F, 0.0F, -5.0F, 8.0F, 1.0F, 10.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-5.5148F, -7.0862F, -24.0F, 0.4707F, 0.0F, -0.2896F));
		osso(p, "corpo", "corpo_r18", CubeListBuilder.create().texOffs(106, 862).addBox(-4.0F, 0.0F, -5.0F, 8.0F, 1.0F, 10.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -7.8651F, -24.0F, 0.4667F, 0.0F, 0.0F));
		osso(p, "corpo", "corpo_r19", CubeListBuilder.create().texOffs(142, 862).addBox(-4.0F, 0.0F, -5.0F, 8.0F, 1.0F, 10.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(5.5148F, -7.0862F, -24.0F, 0.4707F, 0.0F, 0.2896F));
		osso(p, "corpo", "corpo_r20", CubeListBuilder.create().texOffs(178, 862).addBox(-4.0F, 0.0F, -5.0F, 8.0F, 1.0F, 10.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(9.9373F, -4.9038F, -24.0F, 0.4902F, 0.0F, 0.6599F));
		osso(p, "corpo", "corpo_r21", CubeListBuilder.create().texOffs(374, 862).addBox(-3.0F, 0.0F, -5.0F, 6.0F, 1.0F, 10.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(12.3916F, -1.7501F, -24.0F, 0.5282F, 0.0F, 1.2174F));
		osso(p, "corpo", "corpo_r22", CubeListBuilder.create().texOffs(406, 862).addBox(-3.0F, 0.0F, -5.0F, 6.0F, 1.0F, 10.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(12.3916F, 0.9626F, -24.0F, 0.4768F, 0.0F, 2.1615F));
		osso(p, "corpo", "corpo_r23", CubeListBuilder.create().texOffs(790, 862).addBox(-4.0F, 0.0F, -4.5F, 8.0F, 1.0F, 9.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(9.9373F, 2.6971F, -24.0F, 0.3292F, 0.0F, 2.7382F));
		osso(p, "corpo", "corpo_r24", CubeListBuilder.create().texOffs(650, 862).addBox(-4.5F, 0.0F, -4.5F, 9.0F, 1.0F, 9.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(5.5148F, 3.8974F, -24.0F, 0.2806F, 0.0F, 2.9791F));
		osso(p, "corpo", "corpo_r25", CubeListBuilder.create().texOffs(824, 862).addBox(-4.0F, 0.0F, -4.5F, 8.0F, 1.0F, 9.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 4.3258F, -24.0F, 0.2704F, 0.0F, -3.1416F));
		osso(p, "corpo", "corpo_r26", CubeListBuilder.create().texOffs(686, 862).addBox(-4.5F, 0.0F, -4.5F, 9.0F, 1.0F, 9.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-5.5148F, 3.8974F, -24.0F, 0.2806F, 0.0F, -2.9791F));
		osso(p, "corpo", "corpo_r27", CubeListBuilder.create().texOffs(858, 862).addBox(-4.0F, 0.0F, -4.5F, 8.0F, 1.0F, 9.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-9.9373F, 2.6971F, -24.0F, 0.3292F, 0.0F, -2.7382F));
		osso(p, "corpo", "corpo_r28", CubeListBuilder.create().texOffs(438, 862).addBox(-3.0F, 0.0F, -5.0F, 6.0F, 1.0F, 10.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-12.3916F, 0.9626F, -24.0F, 0.4768F, 0.0F, -2.1615F));
		osso(p, "corpo", "corpo_r29", CubeListBuilder.create().texOffs(0, 796).addBox(-4.5F, 0.0F, -6.5F, 9.0F, 1.0F, 13.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-18.2875F, -2.568F, -15.0F, 0.6079F, 0.0F, -1.2155F));
		osso(p, "corpo", "corpo_r30", CubeListBuilder.create().texOffs(300, 824).addBox(-6.0F, 0.0F, -6.0F, 12.0F, 1.0F, 12.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-14.6655F, -7.1952F, -15.0F, 0.4748F, 0.0F, -0.6571F));
		osso(p, "corpo", "corpo_r31", CubeListBuilder.create().texOffs(0, 824).addBox(-6.5F, 0.0F, -6.0F, 13.0F, 1.0F, 12.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-8.1387F, -10.3974F, -15.0F, 0.3606F, 0.0F, -0.288F));
		osso(p, "corpo", "corpo_r32", CubeListBuilder.create().texOffs(776, 850).addBox(-5.5F, 0.0F, -5.5F, 11.0F, 1.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -11.5403F, -15.0F, 0.3205F, 0.0F, 0.0F));
		osso(p, "corpo", "corpo_r33", CubeListBuilder.create().texOffs(50, 824).addBox(-6.5F, 0.0F, -6.0F, 13.0F, 1.0F, 12.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(8.1387F, -10.3974F, -15.0F, 0.3606F, 0.0F, 0.288F));
		osso(p, "corpo", "corpo_r34", CubeListBuilder.create().texOffs(348, 824).addBox(-6.0F, 0.0F, -6.0F, 12.0F, 1.0F, 12.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(14.6655F, -7.1952F, -15.0F, 0.4748F, 0.0F, 0.6571F));
		osso(p, "corpo", "corpo_r35", CubeListBuilder.create().texOffs(44, 796).addBox(-4.5F, 0.0F, -6.5F, 9.0F, 1.0F, 13.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(18.2875F, -2.568F, -15.0F, 0.6079F, 0.0F, 1.2155F));
		osso(p, "corpo", "corpo_r36", CubeListBuilder.create().texOffs(88, 796).addBox(-4.5F, 0.0F, -6.5F, 9.0F, 1.0F, 13.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(18.2875F, 1.4124F, -15.0F, 0.5516F, 0.0F, 2.1642F));
		osso(p, "corpo", "corpo_r37", CubeListBuilder.create().texOffs(204, 850).addBox(-6.5F, 0.0F, -5.5F, 13.0F, 1.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(14.6655F, 3.9574F, -15.0F, 0.3175F, 0.0F, 2.7403F));
		osso(p, "corpo", "corpo_r38", CubeListBuilder.create().texOffs(252, 850).addBox(-6.5F, 0.0F, -5.5F, 13.0F, 1.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(8.1387F, 5.7186F, -15.0F, 0.2103F, 0.0F, 2.9801F));
	}

	private static void parte1(Map<String, PartDefinition> p) {
		osso(p, "corpo", "corpo_r39", CubeListBuilder.create().texOffs(820, 850).addBox(-5.5F, 0.0F, -5.5F, 11.0F, 1.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 6.3471F, -15.0F, 0.1806F, 0.0F, 3.1416F));
		osso(p, "corpo", "corpo_r40", CubeListBuilder.create().texOffs(300, 850).addBox(-6.5F, 0.0F, -5.5F, 13.0F, 1.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-8.1387F, 5.7186F, -15.0F, 0.2103F, 0.0F, -2.9801F));
		osso(p, "corpo", "corpo_r41", CubeListBuilder.create().texOffs(348, 850).addBox(-6.5F, 0.0F, -5.5F, 13.0F, 1.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-14.6655F, 3.9574F, -15.0F, 0.3175F, 0.0F, -2.7403F));
		osso(p, "corpo", "corpo_r42", CubeListBuilder.create().texOffs(132, 796).addBox(-4.5F, 0.0F, -6.5F, 9.0F, 1.0F, 13.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-18.2875F, 1.4124F, -15.0F, 0.5516F, 0.0F, -2.1642F));
		osso(p, "corpo", "corpo_r43", CubeListBuilder.create().texOffs(132, 837).addBox(-4.5F, 0.0F, -6.0F, 9.0F, 1.0F, 12.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-23.2869F, -3.3891F, -4.5F, 0.2653F, 0.0F, -1.2271F));
		osso(p, "corpo", "corpo_r44", CubeListBuilder.create().texOffs(806, 780).addBox(-5.5F, 0.0F, -6.5F, 11.0F, 1.0F, 13.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-18.6746F, -9.4961F, -4.5F, 0.3002F, 0.0F, -0.6745F));
		osso(p, "corpo", "corpo_r45", CubeListBuilder.create().texOffs(656, 780).addBox(-6.0F, 0.0F, -6.5F, 12.0F, 1.0F, 13.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-10.3636F, -13.7222F, -4.5F, 0.3383F, 0.0F, -0.2979F));
		osso(p, "corpo", "corpo_r46", CubeListBuilder.create().texOffs(706, 780).addBox(-6.0F, 0.0F, -6.5F, 12.0F, 1.0F, 13.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -15.2305F, -4.5F, 0.3537F, 0.0F, 0.0F));
		osso(p, "corpo", "corpo_r47", CubeListBuilder.create().texOffs(756, 780).addBox(-6.0F, 0.0F, -6.5F, 12.0F, 1.0F, 13.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(10.3636F, -13.7222F, -4.5F, 0.3383F, 0.0F, 0.2979F));
		osso(p, "corpo", "corpo_r48", CubeListBuilder.create().texOffs(854, 780).addBox(-5.5F, 0.0F, -6.5F, 11.0F, 1.0F, 13.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(18.6746F, -9.4961F, -4.5F, 0.3002F, 0.0F, 0.6745F));
		osso(p, "corpo", "corpo_r49", CubeListBuilder.create().texOffs(174, 837).addBox(-4.5F, 0.0F, -6.0F, 9.0F, 1.0F, 12.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(23.2869F, -3.3891F, -4.5F, 0.2653F, 0.0F, 1.2271F));
		osso(p, "corpo", "corpo_r50", CubeListBuilder.create().texOffs(548, 837).addBox(-3.5F, 0.0F, -6.0F, 7.0F, 1.0F, 12.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(23.2869F, 1.864F, -4.5F, 0.2374F, 0.0F, 2.1477F));
		osso(p, "corpo", "corpo_r51", CubeListBuilder.create().texOffs(870, 824).addBox(-5.0F, 0.0F, -6.0F, 10.0F, 1.0F, 12.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(18.6746F, 5.2228F, -4.5F, 0.197F, 0.0F, 2.7273F));
		osso(p, "corpo", "corpo_r52", CubeListBuilder.create().texOffs(396, 824).addBox(-6.0F, 0.0F, -6.0F, 12.0F, 1.0F, 12.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(10.3636F, 7.5472F, -4.5F, 0.197F, 0.0F, 2.9743F));
		osso(p, "corpo", "corpo_r53", CubeListBuilder.create().texOffs(444, 824).addBox(-6.0F, 0.0F, -6.0F, 12.0F, 1.0F, 12.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 8.3768F, -4.5F, 0.2003F, 0.0F, 3.1416F));
		osso(p, "corpo", "corpo_r54", CubeListBuilder.create().texOffs(492, 824).addBox(-6.0F, 0.0F, -6.0F, 12.0F, 1.0F, 12.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-10.3636F, 7.5472F, -4.5F, 0.197F, 0.0F, -2.9743F));
		osso(p, "corpo", "corpo_r55", CubeListBuilder.create().texOffs(914, 824).addBox(-5.0F, 0.0F, -6.0F, 10.0F, 1.0F, 12.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-18.6746F, 5.2228F, -4.5F, 0.197F, 0.0F, -2.7273F));
		osso(p, "corpo", "corpo_r56", CubeListBuilder.create().texOffs(586, 837).addBox(-3.5F, 0.0F, -6.0F, 7.0F, 1.0F, 12.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-23.2869F, 1.864F, -4.5F, 0.2374F, 0.0F, -2.1477F));
		osso(p, "corpo", "corpo_r57", CubeListBuilder.create().texOffs(958, 824).addBox(-5.0F, 0.0F, -6.0F, 10.0F, 1.0F, 12.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-26.1383F, -3.7202F, 6.5F, 0.2316F, 0.0F, -1.2199F));
		osso(p, "corpo", "corpo_r58", CubeListBuilder.create().texOffs(100, 824).addBox(-6.5F, 0.0F, -6.0F, 13.0F, 1.0F, 12.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-20.9613F, -10.4239F, 6.5F, 0.0794F, 0.0F, -0.6636F));
		osso(p, "corpo", "corpo_r59", CubeListBuilder.create().texOffs(680, 810).addBox(-7.0F, 0.0F, -6.0F, 14.0F, 1.0F, 12.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-11.6326F, -15.0629F, 6.5F, -0.0519F, 0.0F, -0.2917F));
		osso(p, "corpo", "corpo_r60", CubeListBuilder.create().texOffs(732, 810).addBox(-7.0F, 0.0F, -6.0F, 14.0F, 1.0F, 12.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -16.7186F, 6.5F, -0.0983F, 0.0F, 0.0F));
		osso(p, "corpo", "corpo_r61", CubeListBuilder.create().texOffs(784, 810).addBox(-7.0F, 0.0F, -6.0F, 14.0F, 1.0F, 12.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(11.6326F, -15.0629F, 6.5F, -0.0519F, 0.0F, 0.2917F));
		osso(p, "corpo", "corpo_r62", CubeListBuilder.create().texOffs(150, 824).addBox(-6.5F, 0.0F, -6.0F, 13.0F, 1.0F, 12.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(20.9613F, -10.4239F, 6.5F, 0.0794F, 0.0F, 0.6636F));
		osso(p, "corpo", "corpo_r63", CubeListBuilder.create().texOffs(0, 837).addBox(-5.0F, 0.0F, -6.0F, 10.0F, 1.0F, 12.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(26.1383F, -3.7202F, 6.5F, 0.2316F, 0.0F, 1.2199F));
		osso(p, "corpo", "corpo_r64", CubeListBuilder.create().texOffs(468, 837).addBox(-4.0F, 0.0F, -6.0F, 8.0F, 1.0F, 12.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(26.1383F, 2.0461F, 6.5F, 0.2061F, 0.0F, 2.158F));
		osso(p, "corpo", "corpo_r65", CubeListBuilder.create().texOffs(540, 824).addBox(-6.0F, 0.0F, -6.0F, 12.0F, 1.0F, 12.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(20.9613F, 5.7331F, 6.5F, 0.051F, 0.0F, 2.7354F));
		osso(p, "corpo", "corpo_r66", CubeListBuilder.create().texOffs(836, 810).addBox(-7.0F, 0.0F, -6.0F, 14.0F, 1.0F, 12.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(11.6326F, 8.2846F, 6.5F, -0.0294F, 0.0F, 2.9779F));
		osso(p, "corpo", "corpo_r67", CubeListBuilder.create().texOffs(888, 810).addBox(-7.0F, 0.0F, -6.0F, 14.0F, 1.0F, 12.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 9.1952F, 6.5F, -0.0542F, 0.0F, -3.1416F));
		osso(p, "corpo", "corpo_r68", CubeListBuilder.create().texOffs(940, 810).addBox(-7.0F, 0.0F, -6.0F, 14.0F, 1.0F, 12.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-11.6326F, 8.2846F, 6.5F, -0.0294F, 0.0F, -2.9779F));
		osso(p, "corpo", "corpo_r69", CubeListBuilder.create().texOffs(588, 824).addBox(-6.0F, 0.0F, -6.0F, 12.0F, 1.0F, 12.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-20.9613F, 5.7331F, 6.5F, 0.051F, 0.0F, -2.7354F));
		osso(p, "corpo", "corpo_r70", CubeListBuilder.create().texOffs(508, 837).addBox(-4.0F, 0.0F, -6.0F, 8.0F, 1.0F, 12.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-26.1383F, 2.0461F, 6.5F, 0.2061F, 0.0F, -2.158F));
		osso(p, "corpo", "corpo_r71", CubeListBuilder.create().texOffs(44, 837).addBox(-5.0F, 0.0F, -6.0F, 10.0F, 1.0F, 12.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-24.9651F, -3.3305F, 17.0F, -0.4667F, 0.0F, -1.1985F));
		osso(p, "corpo", "corpo_r72", CubeListBuilder.create().texOffs(200, 824).addBox(-6.5F, 0.0F, -6.0F, 13.0F, 1.0F, 12.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-20.0204F, -9.3318F, 17.0F, -0.3526F, 0.0F, -0.6325F));
		osso(p, "corpo", "corpo_r73", CubeListBuilder.create().texOffs(904, 837).addBox(-7.5F, 0.0F, -5.5F, 15.0F, 1.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-11.1105F, -13.4849F, 17.0F, -0.2659F, 0.0F, -0.2744F));
		osso(p, "corpo", "corpo_r74", CubeListBuilder.create().texOffs(104, 850).addBox(-7.0F, 0.0F, -5.5F, 14.0F, 1.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -14.9671F, 17.0F, -0.2372F, 0.0F, 0.0F));
		osso(p, "corpo", "corpo_r75", CubeListBuilder.create().texOffs(956, 837).addBox(-7.5F, 0.0F, -5.5F, 15.0F, 1.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(11.1105F, -13.4849F, 17.0F, -0.2659F, 0.0F, 0.2744F));
		osso(p, "corpo", "corpo_r76", CubeListBuilder.create().texOffs(250, 824).addBox(-6.5F, 0.0F, -6.0F, 13.0F, 1.0F, 12.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(20.0204F, -9.3318F, 17.0F, -0.3526F, 0.0F, 0.6325F));
		osso(p, "corpo", "corpo_r77", CubeListBuilder.create().texOffs(88, 837).addBox(-5.0F, 0.0F, -6.0F, 10.0F, 1.0F, 12.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(24.9651F, -3.3305F, 17.0F, -0.4667F, 0.0F, 1.1985F));
		osso(p, "corpo", "corpo_r78", CubeListBuilder.create().texOffs(216, 837).addBox(-4.5F, 0.0F, -6.0F, 9.0F, 1.0F, 12.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(24.9651F, 1.8318F, 17.0F, -0.4153F, 0.0F, 2.1882F));
	}

	private static void parte2(Map<String, PartDefinition> p) {
		osso(p, "corpo", "corpo_r79", CubeListBuilder.create().texOffs(396, 850).addBox(-6.5F, 0.0F, -5.5F, 13.0F, 1.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(20.0204F, 5.1325F, 17.0F, -0.2287F, 0.0F, 2.7584F));
		osso(p, "corpo", "corpo_r80", CubeListBuilder.create().texOffs(0, 850).addBox(-7.5F, 0.0F, -5.5F, 15.0F, 1.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(11.1105F, 7.4167F, 17.0F, -0.1526F, 0.0F, 2.988F));
		osso(p, "corpo", "corpo_r81", CubeListBuilder.create().texOffs(154, 850).addBox(-7.0F, 0.0F, -5.5F, 14.0F, 1.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 8.2319F, 17.0F, -0.1322F, 0.0F, -3.1416F));
		osso(p, "corpo", "corpo_r82", CubeListBuilder.create().texOffs(52, 850).addBox(-7.5F, 0.0F, -5.5F, 15.0F, 1.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-11.1105F, 7.4167F, 17.0F, -0.1526F, 0.0F, -2.988F));
		osso(p, "corpo", "corpo_r83", CubeListBuilder.create().texOffs(444, 850).addBox(-6.5F, 0.0F, -5.5F, 13.0F, 1.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-20.0204F, 5.1325F, 17.0F, -0.2287F, 0.0F, -2.7584F));
		osso(p, "corpo", "corpo_r84", CubeListBuilder.create().texOffs(258, 837).addBox(-4.5F, 0.0F, -6.0F, 9.0F, 1.0F, 12.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-24.9651F, 1.8318F, 17.0F, -0.4153F, 0.0F, -2.1882F));
		osso(p, "corpo", "corpo_r85", CubeListBuilder.create().texOffs(300, 837).addBox(-4.5F, 0.0F, -6.0F, 9.0F, 1.0F, 12.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-18.9453F, -2.3236F, 26.5F, -0.6523F, 0.0F, -1.1691F));
		osso(p, "corpo", "corpo_r86", CubeListBuilder.create().texOffs(732, 824).addBox(-5.5F, 0.0F, -6.0F, 11.0F, 1.0F, 12.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-15.193F, -6.5105F, 26.5F, -0.6251F, 0.0F, -0.5929F));
		osso(p, "corpo", "corpo_r87", CubeListBuilder.create().texOffs(636, 824).addBox(-6.0F, 0.0F, -6.0F, 12.0F, 1.0F, 12.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-8.4315F, -9.4079F, 26.5F, -0.629F, 0.0F, -0.2532F));
		osso(p, "corpo", "corpo_r88", CubeListBuilder.create().texOffs(778, 824).addBox(-5.5F, 0.0F, -6.0F, 11.0F, 1.0F, 12.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -10.442F, 26.5F, -0.6351F, 0.0F, 0.0F));
		osso(p, "corpo", "corpo_r89", CubeListBuilder.create().texOffs(684, 824).addBox(-6.0F, 0.0F, -6.0F, 12.0F, 1.0F, 12.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(8.4315F, -9.4079F, 26.5F, -0.629F, 0.0F, 0.2532F));
		osso(p, "corpo", "corpo_r90", CubeListBuilder.create().texOffs(824, 824).addBox(-5.5F, 0.0F, -6.0F, 11.0F, 1.0F, 12.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(15.193F, -6.5105F, 26.5F, -0.6251F, 0.0F, 0.5929F));
		osso(p, "corpo", "corpo_r91", CubeListBuilder.create().texOffs(342, 837).addBox(-4.5F, 0.0F, -6.0F, 9.0F, 1.0F, 12.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(18.9453F, -2.3236F, 26.5F, -0.6523F, 0.0F, 1.1691F));
		osso(p, "corpo", "corpo_r92", CubeListBuilder.create().texOffs(384, 837).addBox(-4.5F, 0.0F, -6.0F, 9.0F, 1.0F, 12.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(18.9453F, 1.278F, 26.5F, -0.5811F, 0.0F, 2.2284F));
		osso(p, "corpo", "corpo_r93", CubeListBuilder.create().texOffs(684, 850).addBox(-6.0F, 0.0F, -5.5F, 12.0F, 1.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(15.193F, 3.5808F, 26.5F, -0.4219F, 0.0F, 2.7867F));
		osso(p, "corpo", "corpo_r94", CubeListBuilder.create().texOffs(492, 850).addBox(-6.5F, 0.0F, -5.5F, 13.0F, 1.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(8.4315F, 5.1744F, 26.5F, -0.3884F, 0.0F, 3.0002F));
		osso(p, "corpo", "corpo_r95", CubeListBuilder.create().texOffs(864, 850).addBox(-5.5F, 0.0F, -5.5F, 11.0F, 1.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 5.7431F, 26.5F, -0.3851F, 0.0F, -3.1416F));
		osso(p, "corpo", "corpo_r96", CubeListBuilder.create().texOffs(540, 850).addBox(-6.5F, 0.0F, -5.5F, 13.0F, 1.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-8.4315F, 5.1744F, 26.5F, -0.3884F, 0.0F, -3.0002F));
		osso(p, "corpo", "corpo_r97", CubeListBuilder.create().texOffs(730, 850).addBox(-6.0F, 0.0F, -5.5F, 12.0F, 1.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-15.193F, 3.5808F, 26.5F, -0.4219F, 0.0F, -2.7867F));
		osso(p, "corpo", "corpo_r98", CubeListBuilder.create().texOffs(426, 837).addBox(-4.5F, 0.0F, -6.0F, 9.0F, 1.0F, 12.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-18.9453F, 1.278F, 26.5F, -0.5811F, 0.0F, -2.2284F));
		osso(p, "corpo", "corpo_r99", CubeListBuilder.create().texOffs(412, 780).addBox(-4.5F, 0.0F, -7.0F, 9.0F, 1.0F, 14.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-9.188F, -1.0098F, 34.0F, -1.1053F, 0.0F, -1.1281F));
		osso(p, "corpo", "corpo_r100", CubeListBuilder.create().texOffs(588, 850).addBox(-6.5F, 0.0F, -5.5F, 13.0F, 1.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-7.3682F, -2.8293F, 34.0F, -0.9282F, 0.0F, -0.5432F));
		osso(p, "corpo", "corpo_r101", CubeListBuilder.create().texOffs(566, 862).addBox(-6.0F, 0.0F, -4.5F, 12.0F, 1.0F, 9.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-4.0891F, -4.0884F, 34.0F, -0.7699F, 0.0F, -0.2279F));
		osso(p, "corpo", "corpo_r102", CubeListBuilder.create().texOffs(892, 862).addBox(-4.0F, 0.0F, -4.5F, 8.0F, 1.0F, 9.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -4.5378F, 34.0F, -0.7118F, 0.0F, 0.0F));
		osso(p, "corpo", "corpo_r103", CubeListBuilder.create().texOffs(608, 862).addBox(-6.0F, 0.0F, -4.5F, 12.0F, 1.0F, 9.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(4.0891F, -4.0884F, 34.0F, -0.7699F, 0.0F, 0.2279F));
		osso(p, "corpo", "corpo_r104", CubeListBuilder.create().texOffs(636, 850).addBox(-6.5F, 0.0F, -5.5F, 13.0F, 1.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(7.3682F, -2.8293F, 34.0F, -0.9282F, 0.0F, 0.5432F));
		osso(p, "corpo", "corpo_r105", CubeListBuilder.create().texOffs(458, 780).addBox(-4.5F, 0.0F, -7.0F, 9.0F, 1.0F, 14.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(9.188F, -1.0098F, 34.0F, -1.1053F, 0.0F, 1.1281F));
		osso(p, "corpo", "corpo_r106", CubeListBuilder.create().texOffs(902, 780).addBox(-5.5F, 0.0F, -6.5F, 11.0F, 1.0F, 13.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(9.188F, 0.5554F, 34.0F, -1.031F, 0.0F, 2.2821F));
		osso(p, "corpo", "corpo_r107", CubeListBuilder.create().texOffs(470, 862).addBox(-7.5F, 0.0F, -4.5F, 15.0F, 1.0F, 9.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(7.3682F, 1.5561F, 34.0F, -0.6836F, 0.0F, 2.821F));
		osso(p, "corpo", "corpo_r108", CubeListBuilder.create().texOffs(926, 862).addBox(-6.5F, 0.0F, -4.0F, 13.0F, 1.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(4.0891F, 2.2486F, 34.0F, -0.4974F, 0.0F, 3.0147F));
		osso(p, "corpo", "corpo_r109", CubeListBuilder.create().texOffs(68, 874).addBox(-4.0F, 0.0F, -4.0F, 8.0F, 1.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 2.4958F, 34.0F, -0.443F, 0.0F, -3.1416F));
		osso(p, "corpo", "corpo_r110", CubeListBuilder.create().texOffs(968, 862).addBox(-6.5F, 0.0F, -4.0F, 13.0F, 1.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-4.0891F, 2.2486F, 34.0F, -0.4974F, 0.0F, -3.0147F));
		osso(p, "corpo", "corpo_r111", CubeListBuilder.create().texOffs(518, 862).addBox(-7.5F, 0.0F, -4.5F, 15.0F, 1.0F, 9.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-7.3682F, 1.5561F, 34.0F, -0.6836F, 0.0F, -2.821F));
		osso(p, "corpo", "corpo_r112", CubeListBuilder.create().texOffs(950, 780).addBox(-5.5F, 0.0F, -6.5F, 11.0F, 1.0F, 13.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-9.188F, 0.5554F, 34.0F, -1.031F, 0.0F, -2.2821F));
		osso(p, "corpo", "corpo_r113", CubeListBuilder.create().texOffs(1004, 154).addBox(-1.5F, 0.0F, -3.5F, 3.0F, 1.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-27.3348F, -8.4016F, 5.3301F, 1.3202F, 0.7845F, -0.9361F));
		osso(p, "corpo", "corpo_r114", CubeListBuilder.create().texOffs(750, 874).addBox(-1.5F, 0.0F, -3.5F, 3.0F, 1.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-26.7971F, -9.0706F, 5.3301F, 1.3202F, -0.7845F, -0.8514F));
		osso(p, "corpo", "corpo_r115", CubeListBuilder.create().texOffs(770, 874).addBox(-1.5F, 0.0F, -3.5F, 3.0F, 1.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-26.7687F, -9.0478F, 6.1876F, -1.7016F, -0.7845F, 2.2055F));
		osso(p, "corpo", "corpo_r116", CubeListBuilder.create().texOffs(790, 874).addBox(-1.5F, 0.0F, -3.5F, 3.0F, 1.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-27.3065F, -8.3788F, 6.1876F, -1.7016F, 0.7845F, 2.2902F));
		osso(p, "corpo", "corpo_r117", CubeListBuilder.create().texOffs(714, 883).addBox(-2.0F, 0.0F, -2.5F, 4.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.6679F, -15.5969F, 19.3921F, 0.9411F, 0.7596F, -0.2748F));
		osso(p, "corpo", "corpo_r118", CubeListBuilder.create().texOffs(732, 883).addBox(-2.0F, 0.0F, -2.5F, 4.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.62F, -15.6512F, 19.3921F, 0.9411F, -0.7596F, 0.1714F));
	}

	private static void parte3(Map<String, PartDefinition> p) {
		osso(p, "corpo", "corpo_r119", CubeListBuilder.create().texOffs(750, 883).addBox(-2.0F, 0.0F, -2.5F, 4.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.6077F, -15.4134F, 20.4139F, -1.5639F, -0.7596F, 2.8668F));
		osso(p, "corpo", "corpo_r120", CubeListBuilder.create().texOffs(768, 883).addBox(-2.0F, 0.0F, -2.5F, 4.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.6556F, -15.3592F, 20.4139F, -1.5639F, 0.7596F, -2.9702F));
		osso(p, "corpo", "corpo_r121", CubeListBuilder.create().texOffs(1002, 824).addBox(-1.5F, 0.0F, -4.0F, 3.0F, 1.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-15.7314F, -11.3927F, 27.5064F, 1.062F, 0.7516F, -0.8431F));
		osso(p, "corpo", "corpo_r122", CubeListBuilder.create().texOffs(422, 874).addBox(-1.5F, 0.0F, -4.0F, 3.0F, 1.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-15.0234F, -11.8655F, 27.5064F, 1.062F, -0.7516F, -0.3346F));
		osso(p, "corpo", "corpo_r123", CubeListBuilder.create().texOffs(444, 874).addBox(-1.5F, 0.0F, -4.0F, 3.0F, 1.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-14.9005F, -11.6815F, 28.3286F, -1.3523F, -0.7516F, 2.2985F));
		osso(p, "corpo", "corpo_r124", CubeListBuilder.create().texOffs(466, 874).addBox(-1.5F, 0.0F, -4.0F, 3.0F, 1.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-15.6085F, -11.2087F, 28.3286F, -1.3523F, 0.7516F, 2.807F));
		osso(p, "corpo", "corpo_r125", CubeListBuilder.create().texOffs(810, 874).addBox(-1.5F, 0.0F, -3.5F, 3.0F, 1.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-12.4817F, -9.4259F, 29.8352F, 0.9843F, 0.7414F, -0.7811F));
		osso(p, "corpo", "corpo_r126", CubeListBuilder.create().texOffs(830, 874).addBox(-1.5F, 0.0F, -3.5F, 3.0F, 1.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-11.7642F, -9.8113F, 29.8352F, 0.9843F, -0.7414F, -0.2048F));
		osso(p, "corpo", "corpo_r127", CubeListBuilder.create().texOffs(850, 874).addBox(-1.5F, 0.0F, -3.5F, 3.0F, 1.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-11.6499F, -9.5987F, 30.6131F, -1.3301F, -0.7414F, 2.3605F));
		osso(p, "corpo", "corpo_r128", CubeListBuilder.create().texOffs(870, 874).addBox(-1.5F, 0.0F, -3.5F, 3.0F, 1.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-12.3675F, -9.2132F, 30.6131F, -1.3301F, 0.7414F, 2.9368F));
		osso(p, "corpo", "corpo_r129", CubeListBuilder.create().texOffs(890, 874).addBox(-1.5F, 0.0F, -3.5F, 3.0F, 1.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(16.9489F, -11.7755F, -10.7463F, 1.5241F, 0.7809F, 0.7511F));
		osso(p, "corpo", "corpo_r130", CubeListBuilder.create().texOffs(910, 874).addBox(-1.5F, 0.0F, -3.5F, 3.0F, 1.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(17.6737F, -11.2167F, -10.7463F, 1.5241F, -0.7809F, 0.5626F));
		osso(p, "corpo", "corpo_r131", CubeListBuilder.create().texOffs(930, 874).addBox(-1.5F, 0.0F, -3.5F, 3.0F, 1.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(17.7265F, -11.2852F, -9.8353F, -1.8845F, -0.7809F, -2.3904F));
		osso(p, "corpo", "corpo_r132", CubeListBuilder.create().texOffs(950, 874).addBox(-1.5F, 0.0F, -3.5F, 3.0F, 1.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(17.0018F, -11.844F, -9.8353F, -1.8845F, 0.7809F, -2.579F));
		osso(p, "corpo", "corpo_r133", CubeListBuilder.create().texOffs(570, 883).addBox(-1.5F, 0.0F, -3.0F, 3.0F, 1.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(4.7678F, -11.3584F, -20.1945F, 1.6562F, 0.7615F, 0.4443F));
		osso(p, "corpo", "corpo_r134", CubeListBuilder.create().texOffs(588, 883).addBox(-1.5F, 0.0F, -3.0F, 3.0F, 1.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(5.6913F, -11.1429F, -20.1945F, 1.6562F, -0.7615F, 0.0142F));
		osso(p, "corpo", "corpo_r135", CubeListBuilder.create().texOffs(606, 883).addBox(-1.5F, 0.0F, -3.0F, 3.0F, 1.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(5.7383F, -11.3446F, -19.2691F, -2.0985F, -0.7615F, -2.6973F));
		osso(p, "corpo", "corpo_r136", CubeListBuilder.create().texOffs(624, 883).addBox(-1.5F, 0.0F, -3.0F, 3.0F, 1.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(4.8148F, -11.5601F, -19.2691F, -2.0985F, 0.7615F, -3.1274F));
		osso(p, "corpo", "corpo_r137", CubeListBuilder.create().texOffs(574, 874).addBox(-2.0F, 0.0F, -3.5F, 4.0F, 1.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(3.3071F, -16.0384F, 21.673F, 0.9636F, 0.7549F, -0.073F));
		osso(p, "corpo", "corpo_r138", CubeListBuilder.create().texOffs(596, 874).addBox(-2.0F, 0.0F, -3.5F, 4.0F, 1.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(4.5235F, -15.8306F, 21.673F, 0.9636F, -0.7549F, 0.4114F));
		osso(p, "corpo", "corpo_r139", CubeListBuilder.create().texOffs(618, 874).addBox(-2.0F, 0.0F, -3.5F, 4.0F, 1.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(4.4722F, -15.5301F, 22.8688F, -1.4859F, -0.7549F, 3.0686F));
		osso(p, "corpo", "corpo_r140", CubeListBuilder.create().texOffs(640, 874).addBox(-2.0F, 0.0F, -3.5F, 4.0F, 1.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(3.2557F, -15.7379F, 22.8688F, -1.4859F, 0.7549F, -2.7302F));
		osso(p, "corpo", "corpo_r141", CubeListBuilder.create().texOffs(998, 780).addBox(-2.0F, 0.0F, -4.0F, 4.0F, 1.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(19.2331F, -15.8267F, 10.2805F, 1.2227F, 0.7808F, 0.6178F));
		osso(p, "corpo", "corpo_r142", CubeListBuilder.create().texOffs(158, 874).addBox(-2.0F, 0.0F, -4.0F, 4.0F, 1.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(20.1872F, -15.0016F, 10.2805F, 1.2227F, -0.7808F, 0.8081F));
		osso(p, "corpo", "corpo_r143", CubeListBuilder.create().texOffs(182, 874).addBox(-2.0F, 0.0F, -4.0F, 4.0F, 1.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(20.1085F, -14.9106F, 11.536F, -1.6494F, -0.7808F, -2.5238F));
		osso(p, "corpo", "corpo_r144", CubeListBuilder.create().texOffs(206, 874).addBox(-2.0F, 0.0F, -4.0F, 4.0F, 1.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(19.1544F, -15.7356F, 11.536F, -1.6494F, 0.7808F, -2.3335F));
		osso(p, "corpo", "corpo_r145", CubeListBuilder.create().texOffs(330, 883).addBox(-2.0F, 0.0F, -3.0F, 4.0F, 1.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.2712F, -19.2187F, 0.4936F, 1.2927F, 0.7853F, 0.068F));
		osso(p, "corpo", "corpo_r146", CubeListBuilder.create().texOffs(350, 883).addBox(-2.0F, 0.0F, -3.0F, 4.0F, 1.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.3366F, -19.1333F, 0.4936F, 1.2927F, -0.7853F, 0.0919F));
		osso(p, "corpo", "corpo_r147", CubeListBuilder.create().texOffs(370, 883).addBox(-2.0F, 0.0F, -3.0F, 4.0F, 1.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.3356F, -19.1206F, 1.5623F, -1.8152F, -0.7853F, -3.0735F));
		osso(p, "corpo", "corpo_r148", CubeListBuilder.create().texOffs(390, 883).addBox(-2.0F, 0.0F, -3.0F, 4.0F, 1.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.2701F, -19.206F, 1.5623F, -1.8152F, 0.7853F, -3.0497F));
		osso(p, "corpo", "corpo_r149", CubeListBuilder.create().texOffs(642, 883).addBox(-1.5F, 0.0F, -3.0F, 3.0F, 1.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-5.0243F, -15.9123F, -7.5295F, 1.4341F, 0.7822F, -0.1215F));
		osso(p, "corpo", "corpo_r150", CubeListBuilder.create().texOffs(660, 883).addBox(-1.5F, 0.0F, -3.0F, 3.0F, 1.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-4.0834F, -16.1048F, -7.5295F, 1.4341F, -0.7822F, -0.282F));
		osso(p, "corpo", "corpo_r151", CubeListBuilder.create().texOffs(678, 883).addBox(-1.5F, 0.0F, -3.0F, 3.0F, 1.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-4.0989F, -16.1804F, -6.5723F, -1.9347F, -0.7822F, 3.0201F));
		osso(p, "corpo", "corpo_r152", CubeListBuilder.create().texOffs(696, 883).addBox(-1.5F, 0.0F, -3.0F, 3.0F, 1.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-5.0397F, -15.988F, -6.5723F, -1.9347F, 0.7822F, 2.8596F));
		osso(p, "corpo", "corpo_r153", CubeListBuilder.create().texOffs(410, 883).addBox(-2.0F, 0.0F, -3.0F, 4.0F, 1.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-11.1723F, -16.2725F, -3.2253F, 1.324F, 0.785F, -0.4209F));
		osso(p, "corpo", "corpo_r154", CubeListBuilder.create().texOffs(430, 883).addBox(-2.0F, 0.0F, -3.0F, 4.0F, 1.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-10.1608F, -16.7599F, -3.2253F, 1.324F, -0.785F, -0.4771F));
		osso(p, "corpo", "corpo_r155", CubeListBuilder.create().texOffs(450, 883).addBox(-2.0F, 0.0F, -3.0F, 4.0F, 1.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-10.1745F, -16.7883F, -2.103F, -1.897F, -0.785F, 2.7207F));
		osso(p, "corpo", "corpo_r156", CubeListBuilder.create().texOffs(470, 883).addBox(-2.0F, 0.0F, -3.0F, 4.0F, 1.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-11.186F, -16.3009F, -2.103F, -1.897F, 0.785F, 2.6645F));
		osso(p, "corpo", "corpo_r157", CubeListBuilder.create().texOffs(490, 883).addBox(-2.0F, 0.0F, -3.0F, 4.0F, 1.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(14.296F, -16.8771F, 2.8876F, 1.2705F, 0.7849F, 0.5564F));
		osso(p, "corpo", "corpo_r158", CubeListBuilder.create().texOffs(510, 883).addBox(-2.0F, 0.0F, -3.0F, 4.0F, 1.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(15.1156F, -16.3291F, 2.8876F, 1.2705F, -0.7849F, 0.6223F));
	}

	private static void parte4(Map<String, PartDefinition> p) {
		osso(p, "corpo", "corpo_r159", CubeListBuilder.create().texOffs(530, 883).addBox(-2.0F, 0.0F, -3.0F, 4.0F, 1.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(15.0976F, -16.3022F, 3.873F, -1.778F, -0.7849F, -2.5851F));
		osso(p, "corpo", "corpo_r160", CubeListBuilder.create().texOffs(550, 883).addBox(-2.0F, 0.0F, -3.0F, 4.0F, 1.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(14.278F, -16.8501F, 3.873F, -1.778F, 0.7849F, -2.5193F));
		osso(p, "corpo", "corpo_r161", CubeListBuilder.create().texOffs(662, 874).addBox(-2.0F, 0.0F, -3.5F, 4.0F, 1.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-18.7522F, -12.436F, 18.2194F, 1.0876F, 0.7714F, -0.8536F));
		osso(p, "corpo", "corpo_r162", CubeListBuilder.create().texOffs(684, 874).addBox(-2.0F, 0.0F, -3.5F, 4.0F, 1.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-17.8531F, -13.1748F, 18.2194F, 1.0876F, -0.7714F, -0.522F));
		osso(p, "corpo", "corpo_r163", CubeListBuilder.create().texOffs(706, 874).addBox(-2.0F, 0.0F, -3.5F, 4.0F, 1.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-17.7294F, -13.0243F, 19.3668F, -1.5827F, -0.7714F, 2.2879F));
		osso(p, "corpo", "corpo_r164", CubeListBuilder.create().texOffs(728, 874).addBox(-2.0F, 0.0F, -3.5F, 4.0F, 1.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-18.6286F, -12.2855F, 19.3668F, -1.5827F, 0.7714F, 2.6196F));
		osso(p, "corpo", "corpo_r165", CubeListBuilder.create().texOffs(970, 874).addBox(-1.5F, 0.0F, -3.5F, 3.0F, 1.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-13.7423F, -13.5448F, 23.8638F, 1.0902F, 0.7575F, -0.7635F));
		osso(p, "corpo", "corpo_r166", CubeListBuilder.create().texOffs(990, 874).addBox(-1.5F, 0.0F, -3.5F, 3.0F, 1.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-13.0707F, -13.9399F, 23.8638F, 1.0902F, -0.7575F, -0.3F));
		osso(p, "corpo", "corpo_r167", CubeListBuilder.create().texOffs(0, 883).addBox(-1.5F, 0.0F, -3.5F, 3.0F, 1.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-12.9775F, -13.7814F, 24.621F, -1.3898F, -0.7575F, 2.3781F));
		osso(p, "corpo", "corpo_r168", CubeListBuilder.create().texOffs(20, 883).addBox(-1.5F, 0.0F, -3.5F, 3.0F, 1.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-13.6491F, -13.3864F, 24.621F, -1.3898F, 0.7575F, 2.8416F));
		osso(p, "corpo", "corpo_r169", CubeListBuilder.create().texOffs(1008, 662).addBox(-1.5F, 0.0F, -2.5F, 3.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(12.9744F, -13.5382F, 20.5225F, 1.0379F, 0.7643F, 0.345F));
		osso(p, "corpo", "corpo_r170", CubeListBuilder.create().texOffs(1008, 704).addBox(-1.5F, 0.0F, -2.5F, 3.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(13.7038F, -13.0933F, 20.5225F, 1.0379F, -0.7643F, 0.7504F));
		osso(p, "corpo", "corpo_r171", CubeListBuilder.create().texOffs(1008, 837).addBox(-1.5F, 0.0F, -2.5F, 3.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(13.6124F, -12.9434F, 21.3586F, -1.5263F, -0.7643F, -2.7966F));
		osso(p, "corpo", "corpo_r172", CubeListBuilder.create().texOffs(1002, 883).addBox(-1.5F, 0.0F, -2.5F, 3.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(12.883F, -13.3882F, 21.3586F, -1.5263F, 0.7643F, -2.3912F));
		osso(p, "corpo", "corpo_r173", CubeListBuilder.create().texOffs(786, 883).addBox(-2.0F, 0.0F, -2.5F, 4.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-15.8201F, -15.9104F, 6.0853F, 1.1773F, 0.7834F, -0.6775F));
		osso(p, "corpo", "corpo_r174", CubeListBuilder.create().texOffs(804, 883).addBox(-2.0F, 0.0F, -2.5F, 4.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-14.9282F, -16.5391F, 6.0853F, 1.1773F, -0.7834F, -0.5506F));
		osso(p, "corpo", "corpo_r175", CubeListBuilder.create().texOffs(822, 883).addBox(-2.0F, 0.0F, -2.5F, 4.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-14.8883F, -16.4824F, 7.1743F, -1.7847F, -0.7834F, 2.4641F));
		osso(p, "corpo", "corpo_r176", CubeListBuilder.create().texOffs(840, 883).addBox(-2.0F, 0.0F, -2.5F, 4.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-15.7802F, -15.8537F, 7.1743F, -1.7847F, 0.7834F, 2.591F));
		osso(p, "corpo", "corpo_r177", CubeListBuilder.create().texOffs(230, 874).addBox(-2.0F, 0.0F, -4.0F, 4.0F, 1.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(12.4335F, -18.0815F, -0.6034F, 1.386F, 0.7854F, 0.5099F));
		osso(p, "corpo", "corpo_r178", CubeListBuilder.create().texOffs(254, 874).addBox(-2.0F, 0.0F, -4.0F, 4.0F, 1.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(13.3638F, -17.5621F, -0.6034F, 1.386F, -0.7854F, 0.5085F));
		osso(p, "corpo", "corpo_r179", CubeListBuilder.create().texOffs(278, 874).addBox(-2.0F, 0.0F, -4.0F, 4.0F, 1.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(13.3642F, -17.5627F, 0.462F, -1.7576F, -0.7854F, -2.6317F));
		osso(p, "corpo", "corpo_r180", CubeListBuilder.create().texOffs(302, 874).addBox(-2.0F, 0.0F, -4.0F, 4.0F, 1.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(12.4339F, -18.0821F, 0.462F, -1.7576F, 0.7854F, -2.6331F));
		osso(p, "corpo", "corpo_r181", CubeListBuilder.create().texOffs(858, 883).addBox(-2.0F, 0.0F, -2.5F, 4.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.5389F, -15.8463F, 17.8565F, 0.9216F, 0.7631F, -0.2519F));
		osso(p, "corpo", "corpo_r182", CubeListBuilder.create().texOffs(876, 883).addBox(-2.0F, 0.0F, -2.5F, 4.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.3993F, -15.8965F, 17.8565F, 0.9216F, -0.7631F, 0.1639F));
		osso(p, "corpo", "corpo_r183", CubeListBuilder.create().texOffs(894, 883).addBox(-2.0F, 0.0F, -2.5F, 4.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.3887F, -15.656F, 18.9715F, -1.6274F, -0.7631F, 2.8897F));
		osso(p, "corpo", "corpo_r184", CubeListBuilder.create().texOffs(912, 883).addBox(-2.0F, 0.0F, -2.5F, 4.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.5283F, -15.6059F, 18.9715F, -1.6274F, 0.7631F, -2.9776F));
		osso(p, "corpo", "corpo_r185", CubeListBuilder.create().texOffs(326, 874).addBox(-2.0F, 0.0F, -4.0F, 4.0F, 1.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-16.1532F, -5.5608F, -21.5237F, 1.6393F, 0.7661F, -0.411F));
		osso(p, "corpo", "corpo_r186", CubeListBuilder.create().texOffs(350, 874).addBox(-2.0F, 0.0F, -4.0F, 4.0F, 1.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-15.2042F, -6.2168F, -21.5237F, 1.6393F, -0.7661F, -0.7987F));
		osso(p, "corpo", "corpo_r187", CubeListBuilder.create().texOffs(374, 874).addBox(-2.0F, 0.0F, -4.0F, 4.0F, 1.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-15.333F, -6.4031F, -20.3925F, -2.0541F, -0.7661F, 2.7306F));
		osso(p, "corpo", "corpo_r188", CubeListBuilder.create().texOffs(398, 874).addBox(-2.0F, 0.0F, -4.0F, 4.0F, 1.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-16.282F, -5.7471F, -20.3925F, -2.0541F, 0.7661F, 2.3429F));
		osso(p, "corpo", "corpo_r189", CubeListBuilder.create().texOffs(930, 883).addBox(-2.0F, 0.0F, -2.5F, 4.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-16.8485F, -14.2521F, 12.9257F, 1.0801F, 0.7775F, -0.7713F));
		osso(p, "corpo", "corpo_r190", CubeListBuilder.create().texOffs(948, 883).addBox(-2.0F, 0.0F, -2.5F, 4.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-15.9688F, -14.916F, 12.9257F, 1.0801F, -0.7775F, -0.5217F));
		osso(p, "corpo", "corpo_r191", CubeListBuilder.create().texOffs(966, 883).addBox(-2.0F, 0.0F, -2.5F, 4.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-15.8855F, -14.8056F, 14.0191F, -1.7075F, -0.7775F, 2.3703F));
		osso(p, "corpo", "corpo_r192", CubeListBuilder.create().texOffs(984, 883).addBox(-2.0F, 0.0F, -2.5F, 4.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-16.7652F, -14.1417F, 14.0191F, -1.7075F, 0.7775F, 2.6199F));
		osso(p, "corpo", "corpo_r193", CubeListBuilder.create().texOffs(982, 305).addBox(-2.0F, 0.0F, -8.5F, 4.0F, 1.0F, 17.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-5.7288F, -3.4533F, -38.4515F, 2.7354F, 0.3671F, 0.1042F));
		osso(p, "corpo", "corpo_r194", CubeListBuilder.create().texOffs(982, 724).addBox(-2.0F, 0.0F, -8.5F, 4.0F, 1.0F, 17.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-4.5908F, -4.078F, -38.6311F, 2.5785F, -0.1375F, -1.0688F));
		osso(p, "corpo", "corpo_r195", CubeListBuilder.create().texOffs(138, 744).addBox(-2.0F, 0.0F, -8.5F, 4.0F, 1.0F, 17.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-4.718F, -5.2946F, -38.1608F, 3.0185F, -0.4596F, -2.3562F));
		osso(p, "corpo", "corpo_r196", CubeListBuilder.create().texOffs(180, 744).addBox(-2.0F, 0.0F, -8.5F, 4.0F, 1.0F, 17.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-5.9346F, -5.4218F, -37.6905F, -2.8247F, -0.1375F, 2.6396F));
		osso(p, "corpo", "corpo_r197", CubeListBuilder.create().texOffs(222, 744).addBox(-2.0F, 0.0F, -8.5F, 4.0F, 1.0F, 17.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-6.5593F, -4.2838F, -37.8701F, -2.9816F, 0.3671F, 1.4666F));
		osso(p, "corpo", "corpo_r198", CubeListBuilder.create().texOffs(40, 883).addBox(-1.5F, 0.0F, -3.5F, 3.0F, 1.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-9.1784F, -6.2538F, -28.2374F, -2.3072F, 0.2941F, 2.2533F));
	}

	private static void parte5(Map<String, PartDefinition> p) {
		osso(p, "corpo", "corpo_r199", CubeListBuilder.create().texOffs(60, 883).addBox(-1.5F, 0.0F, -3.5F, 3.0F, 1.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-9.3135F, -5.3356F, -29.0543F, 3.0339F, 0.8933F, 0.8216F));
		osso(p, "corpo", "corpo_r200", CubeListBuilder.create().texOffs(80, 883).addBox(-1.5F, 0.0F, -3.5F, 3.0F, 1.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-8.3244F, -5.3356F, -29.7961F, 2.2355F, 0.1929F, -0.4866F));
		osso(p, "corpo", "corpo_r201", CubeListBuilder.create().texOffs(100, 883).addBox(-1.5F, 0.0F, -3.5F, 3.0F, 1.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-7.578F, -6.2538F, -29.4377F, 2.5286F, -0.7218F, -1.4247F));
		osso(p, "corpo", "corpo_r202", CubeListBuilder.create().texOffs(120, 883).addBox(-1.5F, 0.0F, -3.5F, 3.0F, 1.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-8.1058F, -6.8213F, -28.4744F, -2.4921F, -0.6435F, -3.1416F));
		osso(p, "corpo", "corpo_r203", CubeListBuilder.create().texOffs(1014, 255).addBox(-1.0F, 0.0F, -1.0F, 2.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-11.0979F, -10.9504F, -31.2639F, -0.455F, -1.122F, 0.0F));
		osso(p, "corpo", "corpo_r204", CubeListBuilder.create().texOffs(1014, 744).addBox(-1.0F, 0.0F, -1.0F, 2.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-10.5724F, -10.9504F, -30.8448F, -0.455F, -0.2244F, 0.0F));
		osso(p, "corpo", "corpo_r205", CubeListBuilder.create().texOffs(1014, 897).addBox(-1.0F, 0.0F, -1.0F, 2.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-9.917F, -10.9504F, -30.9944F, -0.455F, 0.6732F, 0.0F));
		osso(p, "corpo", "corpo_r206", CubeListBuilder.create().texOffs(36, 903).addBox(-1.0F, 0.0F, -1.0F, 2.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-9.6254F, -10.9504F, -31.6F, -0.455F, 1.5708F, 0.0F));
		osso(p, "corpo", "corpo_r207", CubeListBuilder.create().texOffs(44, 903).addBox(-1.0F, 0.0F, -1.0F, 2.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-9.917F, -10.9504F, -32.2056F, 2.6866F, 0.6732F, -3.1416F));
		osso(p, "corpo", "corpo_r208", CubeListBuilder.create().texOffs(52, 903).addBox(-1.0F, 0.0F, -1.0F, 2.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-10.5724F, -10.9504F, -32.3552F, 2.6866F, -0.2244F, -3.1416F));
		osso(p, "corpo", "corpo_r209", CubeListBuilder.create().texOffs(60, 903).addBox(-1.0F, 0.0F, -1.0F, 2.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-11.0979F, -10.9504F, -31.9361F, 2.6866F, -1.122F, -3.1416F));
		osso(p, "corpo", "corpo_r210", CubeListBuilder.create().texOffs(714, 897).addBox(-1.5F, 0.0F, -1.5F, 3.0F, 1.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-12.0034F, -9.8009F, -30.8278F, -1.2206F, -1.122F, 0.0F));
		osso(p, "corpo", "corpo_r211", CubeListBuilder.create().texOffs(726, 897).addBox(-1.5F, 0.0F, -1.5F, 3.0F, 1.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-10.796F, -9.8009F, -29.865F, -1.2206F, -0.2244F, 0.0F));
		osso(p, "corpo", "corpo_r212", CubeListBuilder.create().texOffs(738, 897).addBox(-1.5F, 0.0F, -1.5F, 3.0F, 1.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-9.2904F, -9.8009F, -30.2086F, -1.2206F, 0.6732F, 0.0F));
		osso(p, "corpo", "corpo_r213", CubeListBuilder.create().texOffs(750, 897).addBox(-1.5F, 0.0F, -1.5F, 3.0F, 1.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-8.6203F, -9.8009F, -31.6F, -1.2206F, 1.5708F, 0.0F));
		osso(p, "corpo", "corpo_r214", CubeListBuilder.create().texOffs(762, 897).addBox(-1.5F, 0.0F, -1.5F, 3.0F, 1.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-9.2904F, -9.8009F, -32.9914F, 1.921F, 0.6732F, -3.1416F));
		osso(p, "corpo", "corpo_r215", CubeListBuilder.create().texOffs(774, 897).addBox(-1.5F, 0.0F, -1.5F, 3.0F, 1.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-10.796F, -9.8009F, -33.335F, 1.921F, -0.2244F, -3.1416F));
		osso(p, "corpo", "corpo_r216", CubeListBuilder.create().texOffs(786, 897).addBox(-1.5F, 0.0F, -1.5F, 3.0F, 1.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-12.0034F, -9.8009F, -32.3722F, 1.921F, -1.122F, -3.1416F));
		osso(p, "corpo", "corpo_r217", CubeListBuilder.create().texOffs(798, 897).addBox(-1.5F, 0.0F, -1.5F, 3.0F, 1.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-12.0034F, -8.1991F, -30.8278F, -1.921F, -1.122F, 0.0F));
		osso(p, "corpo", "corpo_r218", CubeListBuilder.create().texOffs(810, 897).addBox(-1.5F, 0.0F, -1.5F, 3.0F, 1.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-10.796F, -8.1991F, -29.865F, -1.921F, -0.2244F, 0.0F));
		osso(p, "corpo", "corpo_r219", CubeListBuilder.create().texOffs(822, 897).addBox(-1.5F, 0.0F, -1.5F, 3.0F, 1.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-9.2904F, -8.1991F, -30.2086F, -1.921F, 0.6732F, 0.0F));
		osso(p, "corpo", "corpo_r220", CubeListBuilder.create().texOffs(834, 897).addBox(-1.5F, 0.0F, -1.5F, 3.0F, 1.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-8.6203F, -8.1991F, -31.6F, -1.921F, 1.5708F, 0.0F));
		osso(p, "corpo", "corpo_r221", CubeListBuilder.create().texOffs(846, 897).addBox(-1.5F, 0.0F, -1.5F, 3.0F, 1.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-9.2904F, -8.1991F, -32.9914F, 1.2206F, 0.6732F, -3.1416F));
		osso(p, "corpo", "corpo_r222", CubeListBuilder.create().texOffs(858, 897).addBox(-1.5F, 0.0F, -1.5F, 3.0F, 1.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-10.796F, -8.1991F, -33.335F, 1.2206F, -0.2244F, -3.1416F));
		osso(p, "corpo", "corpo_r223", CubeListBuilder.create().texOffs(870, 897).addBox(-1.5F, 0.0F, -1.5F, 3.0F, 1.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-12.0034F, -8.1991F, -32.3722F, 1.2206F, -1.122F, -3.1416F));
		osso(p, "corpo", "corpo_r224", CubeListBuilder.create().texOffs(68, 903).addBox(-1.0F, 0.0F, -1.0F, 2.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-11.0979F, -7.0496F, -31.2639F, -2.6866F, -1.122F, 0.0F));
		osso(p, "corpo", "corpo_r225", CubeListBuilder.create().texOffs(76, 903).addBox(-1.0F, 0.0F, -1.0F, 2.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-10.5724F, -7.0496F, -30.8448F, -2.6866F, -0.2244F, 0.0F));
		osso(p, "corpo", "corpo_r226", CubeListBuilder.create().texOffs(84, 903).addBox(-1.0F, 0.0F, -1.0F, 2.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-9.917F, -7.0496F, -30.9944F, -2.6866F, 0.6732F, 0.0F));
		osso(p, "corpo", "corpo_r227", CubeListBuilder.create().texOffs(92, 903).addBox(-1.0F, 0.0F, -1.0F, 2.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-9.6254F, -7.0496F, -31.6F, -2.6866F, 1.5708F, 0.0F));
		osso(p, "corpo", "corpo_r228", CubeListBuilder.create().texOffs(100, 903).addBox(-1.0F, 0.0F, -1.0F, 2.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-9.917F, -7.0496F, -32.2056F, 0.455F, 0.6732F, -3.1416F));
		osso(p, "corpo", "corpo_r229", CubeListBuilder.create().texOffs(108, 903).addBox(-1.0F, 0.0F, -1.0F, 2.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-10.5724F, -7.0496F, -32.3552F, 0.455F, -0.2244F, -3.1416F));
		osso(p, "corpo", "corpo_r230", CubeListBuilder.create().texOffs(116, 903).addBox(-1.0F, 0.0F, -1.0F, 2.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-11.0979F, -7.0496F, -31.9361F, 0.455F, -1.122F, -3.1416F));
		osso(p, "corpo", "corpo_r231", CubeListBuilder.create().texOffs(264, 744).addBox(-2.0F, 0.0F, -8.5F, 4.0F, 1.0F, 17.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(4.4533F, -4.7288F, -38.4515F, 2.7354F, 0.3671F, 1.675F));
		osso(p, "corpo", "corpo_r232", CubeListBuilder.create().texOffs(306, 744).addBox(-2.0F, 0.0F, -8.5F, 4.0F, 1.0F, 17.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(5.078F, -3.5908F, -38.6311F, 2.5785F, -0.1375F, 0.502F));
		osso(p, "corpo", "corpo_r233", CubeListBuilder.create().texOffs(348, 744).addBox(-2.0F, 0.0F, -8.5F, 4.0F, 1.0F, 17.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(6.2946F, -3.718F, -38.1608F, 3.0185F, -0.4596F, -0.7854F));
		osso(p, "corpo", "corpo_r234", CubeListBuilder.create().texOffs(390, 744).addBox(-2.0F, 0.0F, -8.5F, 4.0F, 1.0F, 17.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(6.4218F, -4.9346F, -37.6905F, -2.8247F, -0.1375F, -2.0728F));
		osso(p, "corpo", "corpo_r235", CubeListBuilder.create().texOffs(432, 744).addBox(-2.0F, 0.0F, -8.5F, 4.0F, 1.0F, 17.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(5.2838F, -5.5593F, -37.8701F, -2.9816F, 0.3671F, 3.0374F));
		osso(p, "corpo", "corpo_r236", CubeListBuilder.create().texOffs(140, 883).addBox(-1.5F, 0.0F, -3.5F, 3.0F, 1.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(7.578F, -6.2538F, -29.4377F, 2.5286F, 0.7218F, 1.4247F));
		osso(p, "corpo", "corpo_r237", CubeListBuilder.create().texOffs(160, 883).addBox(-1.5F, 0.0F, -3.5F, 3.0F, 1.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(8.3244F, -5.3356F, -29.7961F, 2.2355F, -0.1929F, 0.4866F));
		osso(p, "corpo", "corpo_r238", CubeListBuilder.create().texOffs(180, 883).addBox(-1.5F, 0.0F, -3.5F, 3.0F, 1.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(9.3135F, -5.3356F, -29.0543F, 3.0339F, -0.8933F, -0.8216F));
	}

	private static void parte6(Map<String, PartDefinition> p) {
		osso(p, "corpo", "corpo_r239", CubeListBuilder.create().texOffs(200, 883).addBox(-1.5F, 0.0F, -3.5F, 3.0F, 1.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(9.1784F, -6.2538F, -28.2374F, -2.3072F, -0.2941F, -2.2533F));
		osso(p, "corpo", "corpo_r240", CubeListBuilder.create().texOffs(220, 883).addBox(-1.5F, 0.0F, -3.5F, 3.0F, 1.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(8.1058F, -6.8213F, -28.4744F, -2.4921F, 0.6435F, -3.1416F));
		osso(p, "corpo", "corpo_r241", CubeListBuilder.create().texOffs(124, 903).addBox(-1.0F, 0.0F, -1.0F, 2.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(9.7021F, -10.9504F, -31.2639F, -0.455F, -1.122F, 0.0F));
		osso(p, "corpo", "corpo_r242", CubeListBuilder.create().texOffs(132, 903).addBox(-1.0F, 0.0F, -1.0F, 2.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(10.2276F, -10.9504F, -30.8448F, -0.455F, -0.2244F, 0.0F));
		osso(p, "corpo", "corpo_r243", CubeListBuilder.create().texOffs(140, 903).addBox(-1.0F, 0.0F, -1.0F, 2.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(10.883F, -10.9504F, -30.9944F, -0.455F, 0.6732F, 0.0F));
		osso(p, "corpo", "corpo_r244", CubeListBuilder.create().texOffs(148, 903).addBox(-1.0F, 0.0F, -1.0F, 2.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(11.1746F, -10.9504F, -31.6F, -0.455F, 1.5708F, 0.0F));
		osso(p, "corpo", "corpo_r245", CubeListBuilder.create().texOffs(156, 903).addBox(-1.0F, 0.0F, -1.0F, 2.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(10.883F, -10.9504F, -32.2056F, 2.6866F, 0.6732F, -3.1416F));
		osso(p, "corpo", "corpo_r246", CubeListBuilder.create().texOffs(164, 903).addBox(-1.0F, 0.0F, -1.0F, 2.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(10.2276F, -10.9504F, -32.3552F, 2.6866F, -0.2244F, -3.1416F));
		osso(p, "corpo", "corpo_r247", CubeListBuilder.create().texOffs(172, 903).addBox(-1.0F, 0.0F, -1.0F, 2.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(9.7021F, -10.9504F, -31.9361F, 2.6866F, -1.122F, -3.1416F));
		osso(p, "corpo", "corpo_r248", CubeListBuilder.create().texOffs(882, 897).addBox(-1.5F, 0.0F, -1.5F, 3.0F, 1.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(8.7966F, -9.8009F, -30.8278F, -1.2206F, -1.122F, 0.0F));
		osso(p, "corpo", "corpo_r249", CubeListBuilder.create().texOffs(894, 897).addBox(-1.5F, 0.0F, -1.5F, 3.0F, 1.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(10.004F, -9.8009F, -29.865F, -1.2206F, -0.2244F, 0.0F));
		osso(p, "corpo", "corpo_r250", CubeListBuilder.create().texOffs(906, 897).addBox(-1.5F, 0.0F, -1.5F, 3.0F, 1.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(11.5096F, -9.8009F, -30.2086F, -1.2206F, 0.6732F, 0.0F));
		osso(p, "corpo", "corpo_r251", CubeListBuilder.create().texOffs(918, 897).addBox(-1.5F, 0.0F, -1.5F, 3.0F, 1.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(12.1797F, -9.8009F, -31.6F, -1.2206F, 1.5708F, 0.0F));
		osso(p, "corpo", "corpo_r252", CubeListBuilder.create().texOffs(930, 897).addBox(-1.5F, 0.0F, -1.5F, 3.0F, 1.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(11.5096F, -9.8009F, -32.9914F, 1.921F, 0.6732F, -3.1416F));
		osso(p, "corpo", "corpo_r253", CubeListBuilder.create().texOffs(942, 897).addBox(-1.5F, 0.0F, -1.5F, 3.0F, 1.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(10.004F, -9.8009F, -33.335F, 1.921F, -0.2244F, -3.1416F));
		osso(p, "corpo", "corpo_r254", CubeListBuilder.create().texOffs(954, 897).addBox(-1.5F, 0.0F, -1.5F, 3.0F, 1.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(8.7966F, -9.8009F, -32.3722F, 1.921F, -1.122F, -3.1416F));
		osso(p, "corpo", "corpo_r255", CubeListBuilder.create().texOffs(966, 897).addBox(-1.5F, 0.0F, -1.5F, 3.0F, 1.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(8.7966F, -8.1991F, -30.8278F, -1.921F, -1.122F, 0.0F));
		osso(p, "corpo", "corpo_r256", CubeListBuilder.create().texOffs(978, 897).addBox(-1.5F, 0.0F, -1.5F, 3.0F, 1.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(10.004F, -8.1991F, -29.865F, -1.921F, -0.2244F, 0.0F));
		osso(p, "corpo", "corpo_r257", CubeListBuilder.create().texOffs(990, 897).addBox(-1.5F, 0.0F, -1.5F, 3.0F, 1.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(11.5096F, -8.1991F, -30.2086F, -1.921F, 0.6732F, 0.0F));
		osso(p, "corpo", "corpo_r258", CubeListBuilder.create().texOffs(1002, 897).addBox(-1.5F, 0.0F, -1.5F, 3.0F, 1.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(12.1797F, -8.1991F, -31.6F, -1.921F, 1.5708F, 0.0F));
		osso(p, "corpo", "corpo_r259", CubeListBuilder.create().texOffs(0, 903).addBox(-1.5F, 0.0F, -1.5F, 3.0F, 1.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(11.5096F, -8.1991F, -32.9914F, 1.2206F, 0.6732F, -3.1416F));
		osso(p, "corpo", "corpo_r260", CubeListBuilder.create().texOffs(12, 903).addBox(-1.5F, 0.0F, -1.5F, 3.0F, 1.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(10.004F, -8.1991F, -33.335F, 1.2206F, -0.2244F, -3.1416F));
		osso(p, "corpo", "corpo_r261", CubeListBuilder.create().texOffs(24, 903).addBox(-1.5F, 0.0F, -1.5F, 3.0F, 1.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(8.7966F, -8.1991F, -32.3722F, 1.2206F, -1.122F, -3.1416F));
		osso(p, "corpo", "corpo_r262", CubeListBuilder.create().texOffs(180, 903).addBox(-1.0F, 0.0F, -1.0F, 2.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(9.7021F, -7.0496F, -31.2639F, -2.6866F, -1.122F, 0.0F));
		osso(p, "corpo", "corpo_r263", CubeListBuilder.create().texOffs(188, 903).addBox(-1.0F, 0.0F, -1.0F, 2.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(10.2276F, -7.0496F, -30.8448F, -2.6866F, -0.2244F, 0.0F));
		osso(p, "corpo", "corpo_r264", CubeListBuilder.create().texOffs(196, 903).addBox(-1.0F, 0.0F, -1.0F, 2.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(10.883F, -7.0496F, -30.9944F, -2.6866F, 0.6732F, 0.0F));
		osso(p, "corpo", "corpo_r265", CubeListBuilder.create().texOffs(204, 903).addBox(-1.0F, 0.0F, -1.0F, 2.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(11.1746F, -7.0496F, -31.6F, -2.6866F, 1.5708F, 0.0F));
		osso(p, "corpo", "corpo_r266", CubeListBuilder.create().texOffs(212, 903).addBox(-1.0F, 0.0F, -1.0F, 2.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(10.883F, -7.0496F, -32.2056F, 0.455F, 0.6732F, -3.1416F));
		osso(p, "corpo", "corpo_r267", CubeListBuilder.create().texOffs(220, 903).addBox(-1.0F, 0.0F, -1.0F, 2.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(10.2276F, -7.0496F, -32.3552F, 0.455F, -0.2244F, -3.1416F));
		osso(p, "corpo", "corpo_r268", CubeListBuilder.create().texOffs(228, 903).addBox(-1.0F, 0.0F, -1.0F, 2.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(9.7021F, -7.0496F, -31.9361F, 0.455F, -1.122F, -3.1416F));
		osso(p, "corpo", "corpo_r269", CubeListBuilder.create().texOffs(704, 724).addBox(-7.5F, -10.0F, -4.5F, 15.0F, 10.0F, 9.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(9.0F, -13.6827F, 8.0F, -0.1047F, -0.4189F, -0.1571F));
		osso(p, "corpo", "corpo_r270", CubeListBuilder.create().texOffs(978, 464).addBox(-5.5F, -8.0F, -6.0F, 11.0F, 8.0F, 12.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-9.0F, -11.8836F, 15.0F, 0.1396F, 0.3142F, 0.2094F));
		osso(p, "corpo", "corpo_r271", CubeListBuilder.create().texOffs(990, 103).addBox(-4.5F, -6.0F, -4.0F, 9.0F, 6.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-4.0F, -13.3491F, -3.0F, -0.1745F, -0.6981F, 0.1047F));
		osso(p, "corpo", "corpo_r272", CubeListBuilder.create().texOffs(994, 205).addBox(-4.0F, -6.0F, -3.5F, 8.0F, 6.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(14.0F, -8.9435F, 20.0F, 0.0F, -0.1745F, -0.4189F));
		osso(p, "corpo", "corpo_r273", CubeListBuilder.create().texOffs(788, 796).addBox(-2.0F, 0.0F, -6.5F, 4.0F, 1.0F, 13.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.5558F, -18.7924F, 11.5129F, 1.3686F, 0.9295F, -0.2138F));
		osso(p, "corpo", "corpo_r274", CubeListBuilder.create().texOffs(988, 638).addBox(-2.5F, 0.0F, -6.5F, 5.0F, 1.0F, 13.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.0492F, -19.2007F, 9.7095F, 1.4306F, 0.3046F, -0.1286F));
		osso(p, "corpo", "corpo_r275", CubeListBuilder.create().texOffs(176, 796).addBox(-2.5F, 0.0F, -6.5F, 5.0F, 1.0F, 13.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(3.0492F, -19.5175F, 9.7359F, 1.4426F, -0.3216F, -0.075F));
		osso(p, "corpo", "corpo_r276", CubeListBuilder.create().texOffs(822, 796).addBox(-2.0F, 0.0F, -6.5F, 4.0F, 1.0F, 13.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(5.5558F, -19.6217F, 11.582F, 1.3979F, -0.9463F, 0.0127F));
		osso(p, "corpo", "corpo_r277", CubeListBuilder.create().texOffs(856, 796).addBox(-2.0F, 0.0F, -6.5F, 4.0F, 1.0F, 13.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(6.5132F, -19.4735F, 14.5427F, -0.1296F, -1.4877F, 1.5708F));
		osso(p, "corpo", "corpo_r278", CubeListBuilder.create().texOffs(890, 796).addBox(-2.0F, 0.0F, -6.5F, 4.0F, 1.0F, 13.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(5.5558F, -19.1296F, 17.4871F, -1.4634F, -0.9295F, 2.9278F));
	}

	private static void parte7(Map<String, PartDefinition> p) {
		osso(p, "corpo", "corpo_r279", CubeListBuilder.create().texOffs(212, 796).addBox(-2.5F, 0.0F, -6.5F, 5.0F, 1.0F, 13.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(3.0492F, -18.7212F, 19.2905F, -1.5251F, -0.3046F, 3.0129F));
		osso(p, "corpo", "corpo_r280", CubeListBuilder.create().texOffs(248, 796).addBox(-2.5F, 0.0F, -6.5F, 5.0F, 1.0F, 13.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.0492F, -18.4045F, 19.2641F, -1.5371F, 0.3216F, 3.0666F));
		osso(p, "corpo", "corpo_r281", CubeListBuilder.create().texOffs(924, 796).addBox(-2.0F, 0.0F, -6.5F, 4.0F, 1.0F, 13.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.5558F, -18.3003F, 17.418F, -1.4927F, 0.9463F, -3.1289F));
		osso(p, "corpo", "corpo_r282", CubeListBuilder.create().texOffs(958, 796).addBox(-2.0F, 0.0F, -6.5F, 4.0F, 1.0F, 13.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-3.5132F, -18.4485F, 14.4573F, 0.0346F, 1.4877F, -1.5708F));
		osso(p, "corpo", "corpo_r283", CubeListBuilder.create().texOffs(0, 810).addBox(-2.0F, 0.0F, -6.5F, 4.0F, 1.0F, 13.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-3.8064F, -30.6421F, 12.6687F, 1.4503F, 0.9261F, -0.2546F));
		osso(p, "corpo", "corpo_r284", CubeListBuilder.create().texOffs(34, 810).addBox(-2.0F, 0.0F, -6.5F, 4.0F, 1.0F, 13.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.4539F, -31.1261F, 10.9755F, 1.4909F, 0.3012F, -0.1704F));
		osso(p, "corpo", "corpo_r285", CubeListBuilder.create().texOffs(68, 810).addBox(-2.0F, 0.0F, -6.5F, 4.0F, 1.0F, 13.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.4539F, -31.547F, 11.0106F, 1.4777F, -0.3251F, -0.117F));
		osso(p, "corpo", "corpo_r286", CubeListBuilder.create().texOffs(102, 810).addBox(-2.0F, 0.0F, -6.5F, 4.0F, 1.0F, 13.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(3.8064F, -31.7441F, 12.7605F, 1.4128F, -0.9498F, -0.0292F));
		osso(p, "corpo", "corpo_r287", CubeListBuilder.create().texOffs(136, 810).addBox(-2.0F, 0.0F, -6.5F, 4.0F, 1.0F, 13.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(4.7049F, -31.6421F, 15.5568F, -0.1643F, -1.4877F, 1.5708F));
		osso(p, "corpo", "corpo_r288", CubeListBuilder.create().texOffs(170, 810).addBox(-2.0F, 0.0F, -6.5F, 4.0F, 1.0F, 13.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(3.8064F, -31.2799F, 18.3313F, -1.4499F, -0.9261F, 2.887F));
		osso(p, "corpo", "corpo_r289", CubeListBuilder.create().texOffs(204, 810).addBox(-2.0F, 0.0F, -6.5F, 4.0F, 1.0F, 13.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.4539F, -30.7959F, 20.0245F, -1.4909F, -0.3012F, 2.9712F));
		osso(p, "corpo", "corpo_r290", CubeListBuilder.create().texOffs(238, 810).addBox(-2.0F, 0.0F, -6.5F, 4.0F, 1.0F, 13.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.4539F, -30.3749F, 19.9894F, -1.4776F, 0.3251F, 3.0246F));
		osso(p, "corpo", "corpo_r291", CubeListBuilder.create().texOffs(272, 810).addBox(-2.0F, 0.0F, -6.5F, 4.0F, 1.0F, 13.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-3.8064F, -30.1778F, 18.2395F, -1.4124F, 0.9498F, 3.1124F));
		osso(p, "corpo", "corpo_r292", CubeListBuilder.create().texOffs(306, 810).addBox(-2.0F, 0.0F, -6.5F, 4.0F, 1.0F, 13.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-4.7049F, -30.2799F, 15.4432F, 0.1649F, 1.4877F, -1.5708F));
		osso(p, "corpo", "corpo_r293", CubeListBuilder.create().texOffs(1006, 528).addBox(-4.0F, -6.0F, -0.5F, 8.0F, 7.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.5316F, -15.9273F, -4.5834F, 0.0F, -1.6514F, 0.0F));
		osso(p, "corpo", "corpo_r294", CubeListBuilder.create().texOffs(240, 883).addBox(-4.0F, -6.0F, -0.5F, 8.0F, 7.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.3505F, -15.8822F, -4.5847F, 0.0F, -2.6207F, 0.0F));
		osso(p, "corpo", "corpo_r295", CubeListBuilder.create().texOffs(258, 883).addBox(-4.0F, -6.0F, -0.5F, 8.0F, 7.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.0523F, -13.8555F, 24.7925F, 0.0F, -3.1048F, 0.0F));
		osso(p, "corpo", "corpo_r296", CubeListBuilder.create().texOffs(276, 883).addBox(-4.0F, -6.0F, -0.5F, 8.0F, 7.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-4.3711F, -14.6642F, -6.9707F, 0.0F, -2.7655F, 0.0F));
		osso(p, "corpo", "corpo_r297", CubeListBuilder.create().texOffs(294, 883).addBox(-4.0F, -6.0F, -0.5F, 8.0F, 7.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.6327F, -17.3623F, 8.723F, 0.0F, -1.3407F, 0.0F));
		osso(p, "corpo", "corpo_r298", CubeListBuilder.create().texOffs(312, 883).addBox(-4.0F, -6.0F, -0.5F, 8.0F, 7.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-5.7073F, -11.4171F, -13.8945F, 0.0F, -1.3504F, 0.0F));
		osso(p, "caranguejo", "pernas", CubeListBuilder.create(), PartPose.offset(0.0F, 0.0F, 0.0F));
		osso(p, "pernas", "perna_esq1_giro", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, -0.6283F, 0.0F));
		osso(p, "perna_esq1_giro", "perna_esq1_1", CubeListBuilder.create(), PartPose.offset(-20.0F, 5.0F, 0.0F));
		osso(p, "perna_esq1_1", "perna_esq1_1_r1", CubeListBuilder.create().texOffs(608, 662).addBox(-3.0F, 0.0F, -9.5F, 6.0F, 1.0F, 19.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-5.8293F, -6.9476F, 3.225F, -1.5876F, -0.5236F, 2.2508F));
		osso(p, "perna_esq1_1", "perna_esq1_1_r2", CubeListBuilder.create().texOffs(658, 662).addBox(-3.0F, 0.0F, -9.5F, 6.0F, 1.0F, 19.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-8.1707F, -4.0524F, 3.225F, -1.5735F, 0.5236F, 2.2508F));
		osso(p, "perna_esq1_1", "perna_esq1_1_r3", CubeListBuilder.create().texOffs(976, 427).addBox(-2.5F, 0.0F, -9.5F, 5.0F, 1.0F, 19.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-9.3414F, -2.6047F, 0.0F, 2.4659F, 1.5708F, 0.0F));
		osso(p, "perna_esq1_1", "perna_esq1_1_r4", CubeListBuilder.create().texOffs(708, 662).addBox(-3.0F, 0.0F, -9.5F, 6.0F, 1.0F, 19.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-8.1707F, -4.0524F, -3.225F, 1.5681F, 0.5236F, -0.8908F));
		osso(p, "perna_esq1_1", "perna_esq1_1_r5", CubeListBuilder.create().texOffs(758, 662).addBox(-3.0F, 0.0F, -9.5F, 6.0F, 1.0F, 19.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-5.8293F, -6.9476F, -3.225F, 1.554F, -0.5236F, -0.8908F));
		osso(p, "perna_esq1_1", "perna_esq1_1_r6", CubeListBuilder.create().texOffs(400, 684).addBox(-2.5F, 0.0F, -9.5F, 5.0F, 1.0F, 19.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-4.6586F, -8.3953F, 0.0F, 0.6561F, -1.5708F, 0.0F));
		osso(p, "perna_esq1_1", "perna_esq1_1_r7", CubeListBuilder.create().texOffs(654, 347).addBox(-4.5F, 0.0F, -19.0F, 9.0F, 1.0F, 38.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-27.1513F, -24.2909F, 2.7F, -1.5354F, -0.5275F, 2.1524F));
		osso(p, "perna_esq1_1", "perna_esq1_1_r8", CubeListBuilder.create().texOffs(748, 347).addBox(-4.5F, 0.0F, -19.0F, 9.0F, 1.0F, 38.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-28.8487F, -21.7091F, 2.7F, -1.6643F, 0.5275F, 2.1524F));
		osso(p, "perna_esq1_1", "perna_esq1_1_r9", CubeListBuilder.create().texOffs(556, 388).addBox(-2.5F, 0.0F, -18.5F, 5.0F, 1.0F, 37.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-29.6974F, -20.4183F, 0.0F, 2.4014F, 1.5708F, 0.0F));
		osso(p, "perna_esq1_1", "perna_esq1_1_r10", CubeListBuilder.create().texOffs(842, 347).addBox(-4.5F, 0.0F, -19.0F, 9.0F, 1.0F, 38.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-28.8487F, -21.7091F, -2.7F, 1.4772F, 0.5275F, -0.9892F));
		osso(p, "perna_esq1_1", "perna_esq1_1_r11", CubeListBuilder.create().texOffs(0, 388).addBox(-4.5F, 0.0F, -19.0F, 9.0F, 1.0F, 38.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-27.1513F, -24.2909F, -2.7F, 1.6062F, -0.5275F, -0.9892F));
		osso(p, "perna_esq1_1", "perna_esq1_1_r12", CubeListBuilder.create().texOffs(936, 347).addBox(-2.5F, 0.0F, -19.0F, 5.0F, 1.0F, 38.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-26.3026F, -25.5817F, 0.0F, 0.6782F, -1.5708F, 0.0F));
		osso(p, "perna_esq1_1", "perna_esq1_1_r13", CubeListBuilder.create().texOffs(1010, 614).addBox(-1.0F, 0.0F, -2.5F, 2.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-17.3134F, -18.025F, 0.2666F, 1.037F, 0.7518F, 0.2101F));
		osso(p, "perna_esq1_1", "perna_esq1_1_r14", CubeListBuilder.create().texOffs(1010, 850).addBox(-1.0F, 0.0F, -2.5F, 2.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-16.7919F, -17.7643F, 0.2666F, 1.037F, -0.7518F, 0.7172F));
		osso(p, "perna_esq1_1", "perna_esq1_1_r15", CubeListBuilder.create().texOffs(1010, 862).addBox(-1.0F, 0.0F, -2.5F, 2.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-16.8595F, -17.6291F, 0.8297F, -1.3793F, -0.7518F, -2.9315F));
		osso(p, "perna_esq1_1", "perna_esq1_1_r16", CubeListBuilder.create().texOffs(1010, 874).addBox(-1.0F, 0.0F, -2.5F, 2.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-17.381F, -17.8899F, 0.8297F, -1.3793F, 0.7518F, -2.4244F));
		osso(p, "perna_esq1_1", "perna_esq1_1_r17", CubeListBuilder.create().texOffs(0, 891).addBox(-1.0F, 0.0F, -2.5F, 2.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-23.381F, -22.4899F, -0.8297F, 1.7623F, 0.7518F, 0.7172F));
	}

	private static void parte8(Map<String, PartDefinition> p) {
		osso(p, "perna_esq1_1", "perna_esq1_1_r18", CubeListBuilder.create().texOffs(14, 891).addBox(-1.0F, 0.0F, -2.5F, 2.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-22.8595F, -22.2291F, -0.8297F, 1.7623F, -0.7518F, 0.2101F));
		osso(p, "perna_esq1_1", "perna_esq1_1_r19", CubeListBuilder.create().texOffs(28, 891).addBox(-1.0F, 0.0F, -2.5F, 2.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-22.7919F, -22.3643F, -0.2666F, -2.1046F, -0.7518F, -2.4244F));
		osso(p, "perna_esq1_1", "perna_esq1_1_r20", CubeListBuilder.create().texOffs(42, 891).addBox(-1.0F, 0.0F, -2.5F, 2.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-23.3134F, -22.625F, -0.2666F, -2.1046F, 0.7518F, -2.9315F));
		osso(p, "perna_esq1_1", "perna_esq1_1_r21", CubeListBuilder.create().texOffs(56, 891).addBox(-1.0F, 0.0F, -2.5F, 2.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-29.3134F, -27.225F, 0.2666F, 1.037F, 0.7518F, 0.2101F));
		osso(p, "perna_esq1_1", "perna_esq1_1_r22", CubeListBuilder.create().texOffs(70, 891).addBox(-1.0F, 0.0F, -2.5F, 2.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-28.7919F, -26.9643F, 0.2666F, 1.037F, -0.7518F, 0.7172F));
		osso(p, "perna_esq1_1", "perna_esq1_1_r23", CubeListBuilder.create().texOffs(84, 891).addBox(-1.0F, 0.0F, -2.5F, 2.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-28.8595F, -26.8291F, 0.8297F, -1.3793F, -0.7518F, -2.9315F));
		osso(p, "perna_esq1_1", "perna_esq1_1_r24", CubeListBuilder.create().texOffs(98, 891).addBox(-1.0F, 0.0F, -2.5F, 2.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-29.381F, -27.0899F, 0.8297F, -1.3793F, 0.7518F, -2.4244F));
		osso(p, "perna_esq1_1", "perna_esq1_1_r25", CubeListBuilder.create().texOffs(112, 891).addBox(-1.0F, 0.0F, -2.5F, 2.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-35.381F, -31.6899F, -0.8297F, 1.7623F, 0.7518F, 0.7172F));
		osso(p, "perna_esq1_1", "perna_esq1_1_r26", CubeListBuilder.create().texOffs(126, 891).addBox(-1.0F, 0.0F, -2.5F, 2.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-34.8595F, -31.4291F, -0.8297F, 1.7623F, -0.7518F, 0.2101F));
		osso(p, "perna_esq1_1", "perna_esq1_1_r27", CubeListBuilder.create().texOffs(140, 891).addBox(-1.0F, 0.0F, -2.5F, 2.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-34.7919F, -31.5643F, -0.2666F, -2.1046F, -0.7518F, -2.4244F));
		osso(p, "perna_esq1_1", "perna_esq1_1_r28", CubeListBuilder.create().texOffs(154, 891).addBox(-1.0F, 0.0F, -2.5F, 2.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-35.3134F, -31.825F, -0.2666F, -2.1046F, 0.7518F, -2.9315F));
		osso(p, "perna_esq1_1", "perna_esq1_2", CubeListBuilder.create(), PartPose.offset(-42.0F, -35.0F, 0.0F));
		osso(p, "perna_esq1_2", "perna_esq1_2_r1", CubeListBuilder.create().texOffs(448, 684).addBox(-2.5F, 0.0F, -9.5F, 5.0F, 1.0F, 19.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-5.5413F, 2.3436F, 2.3781F, -1.5767F, -0.5933F, 1.2482F));
		osso(p, "perna_esq1_2", "perna_esq1_2_r2", CubeListBuilder.create().texOffs(984, 763).addBox(-2.5F, 0.0F, -7.5F, 5.0F, 1.0F, 15.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-4.9194F, 4.3491F, 2.2722F, -1.4696F, 0.6774F, 1.2929F));
		osso(p, "perna_esq1_2", "perna_esq1_2_r3", CubeListBuilder.create().texOffs(768, 837).addBox(-2.5F, 0.0F, -6.0F, 5.0F, 1.0F, 12.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-4.6942F, 5.3133F, -0.1059F, 0.8691F, 1.5304F, -2.7187F));
		osso(p, "perna_esq1_2", "perna_esq1_2_r4", CubeListBuilder.create().texOffs(260, 780).addBox(-2.0F, 0.0F, -7.5F, 4.0F, 1.0F, 15.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-5.0908F, 4.272F, -2.3781F, 1.6389F, 0.5933F, -1.8934F));
		osso(p, "perna_esq1_2", "perna_esq1_2_r5", CubeListBuilder.create().texOffs(496, 684).addBox(-2.5F, 0.0F, -9.5F, 5.0F, 1.0F, 19.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-5.7127F, 2.2665F, -2.2722F, 1.5322F, -0.6774F, -1.8487F));
		osso(p, "perna_esq1_2", "perna_esq1_2_r6", CubeListBuilder.create().texOffs(544, 684).addBox(-2.5F, 0.0F, -9.5F, 5.0F, 1.0F, 19.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-5.9379F, 1.3023F, 0.1059F, -0.7666F, -1.5304F, 0.4229F));
		osso(p, "perna_esq1_2", "perna_esq1_2_r7", CubeListBuilder.create().texOffs(108, 154).addBox(-3.5F, 0.0F, -24.5F, 7.0F, 1.0F, 49.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-24.8754F, 26.3553F, 2.7633F, -1.5933F, -0.4485F, 0.5813F));
		osso(p, "perna_esq1_2", "perna_esq1_2_r8", CubeListBuilder.create().texOffs(220, 154).addBox(-3.5F, 0.0F, -24.5F, 7.0F, 1.0F, 49.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-22.8023F, 27.7521F, 2.5732F, -1.5191F, 0.6F, 0.6056F));
		osso(p, "perna_esq1_2", "perna_esq1_2_r9", CubeListBuilder.create().texOffs(888, 205).addBox(-2.0F, 0.0F, -24.5F, 4.0F, 1.0F, 49.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-21.9268F, 28.3968F, 0.3099F, 1.3583F, 1.4926F, -2.82F));
		osso(p, "perna_esq1_2", "perna_esq1_2_r10", CubeListBuilder.create().texOffs(332, 154).addBox(-3.5F, 0.0F, -24.5F, 7.0F, 1.0F, 49.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-23.1246F, 27.6447F, -1.7633F, 1.5648F, 0.4485F, -2.5603F));
		osso(p, "perna_esq1_2", "perna_esq1_2_r11", CubeListBuilder.create().texOffs(220, 0).addBox(-3.5F, 0.0F, -25.0F, 7.0F, 1.0F, 50.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-25.1977F, 26.2479F, -1.5732F, 1.4907F, -0.6F, -2.536F));
		osso(p, "perna_esq1_2", "perna_esq1_2_r12", CubeListBuilder.create().texOffs(912, 52).addBox(-2.0F, 0.0F, -25.0F, 4.0F, 1.0F, 50.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-26.0732F, 25.6032F, 0.6901F, -1.386F, -1.4926F, 0.3216F));
		osso(p, "perna_esq1_2", "perna_esq1_3", CubeListBuilder.create(), PartPose.offset(-36.0F, 48.0F, 1.0F));
		osso(p, "perna_esq1_3", "perna_esq1_3_r1", CubeListBuilder.create().texOffs(476, 496).addBox(-2.0F, 0.0F, -15.0F, 4.0F, 1.0F, 30.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-7.3209F, 10.9026F, 2.2089F, -1.5344F, -0.4448F, 0.4885F));
		osso(p, "perna_esq1_3", "perna_esq1_3_r2", CubeListBuilder.create().texOffs(544, 496).addBox(-2.0F, 0.0F, -15.0F, 4.0F, 1.0F, 30.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-5.651F, 11.8292F, 2.0584F, -1.5549F, 0.6019F, 0.5264F));
		osso(p, "perna_esq1_3", "perna_esq1_3_r3", CubeListBuilder.create().texOffs(544, 528).addBox(-1.5F, 0.0F, -15.0F, 3.0F, 1.0F, 30.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-4.956F, 12.2768F, 0.3298F, 1.1402F, 1.4858F, -3.0304F));
		osso(p, "perna_esq1_3", "perna_esq1_3_r4", CubeListBuilder.create().texOffs(612, 496).addBox(-2.0F, 0.0F, -15.0F, 4.0F, 1.0F, 30.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-5.9309F, 11.7979F, -1.2482F, 1.5093F, 0.4448F, -2.6531F));
		osso(p, "perna_esq1_3", "perna_esq1_3_r5", CubeListBuilder.create().texOffs(680, 496).addBox(-2.0F, 0.0F, -15.0F, 4.0F, 1.0F, 30.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-7.6009F, 10.8713F, -1.0978F, 1.5298F, -0.6019F, -2.6152F));
		osso(p, "perna_esq1_3", "perna_esq1_3_r6", CubeListBuilder.create().texOffs(610, 528).addBox(-1.5F, 0.0F, -15.0F, 3.0F, 1.0F, 30.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-8.2959F, 10.4237F, 0.6308F, -1.1654F, -1.4858F, 0.1112F));
		osso(p, "perna_esq1_3", "perna_esq1_3_r7", CubeListBuilder.create().texOffs(858, 559).addBox(-2.0F, 0.0F, -11.5F, 4.0F, 1.0F, 23.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-18.8958F, 33.7537F, 2.477F, -1.6004F, -0.4432F, 0.4503F));
		osso(p, "perna_esq1_3", "perna_esq1_3_r8", CubeListBuilder.create().texOffs(912, 559).addBox(-2.0F, 0.0F, -11.5F, 4.0F, 1.0F, 23.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-17.9355F, 34.2454F, 2.3904F, -1.5496F, 0.6033F, 0.4984F));
		osso(p, "perna_esq1_3", "perna_esq1_3_r9", CubeListBuilder.create().texOffs(972, 590).addBox(-1.5F, 0.0F, -11.5F, 3.0F, 1.0F, 23.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-17.5398F, 34.4917F, 1.4134F, 1.0809F, 1.4807F, 3.1359F));
		osso(p, "perna_esq1_3", "perna_esq1_3_r10", CubeListBuilder.create().texOffs(966, 559).addBox(-2.0F, 0.0F, -11.5F, 4.0F, 1.0F, 23.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-18.1042F, 34.2463F, 0.523F, 1.4821F, 0.4432F, -2.6913F));
		osso(p, "perna_esq1_3", "perna_esq1_3_r11", CubeListBuilder.create().texOffs(0, 590).addBox(-2.0F, 0.0F, -11.5F, 4.0F, 1.0F, 23.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-19.0645F, 33.7546F, 0.6096F, 1.4315F, -0.6033F, -2.6432F));
		osso(p, "perna_esq1_3", "perna_esq1_3_r12", CubeListBuilder.create().texOffs(594, 614).addBox(-1.5F, 0.0F, -11.5F, 3.0F, 1.0F, 23.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-19.4602F, 33.5083F, 1.5866F, -1.1988F, -1.4807F, -0.0056F));
		osso(p, "pernas", "perna_esq2_giro", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, -0.2269F, 0.0F));
		osso(p, "perna_esq2_giro", "perna_esq2_1", CubeListBuilder.create(), PartPose.offset(-20.0F, 5.0F, 0.0F));
		osso(p, "perna_esq2_1", "perna_esq2_1_r1", CubeListBuilder.create().texOffs(592, 684).addBox(-2.5F, 0.0F, -9.5F, 5.0F, 1.0F, 19.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-5.8634F, -6.9747F, 3.225F, -1.5759F, -0.5236F, 2.2274F));
	}

	private static void parte9(Map<String, PartDefinition> p) {
		osso(p, "perna_esq2_1", "perna_esq2_1_r2", CubeListBuilder.create().texOffs(640, 684).addBox(-2.5F, 0.0F, -9.5F, 5.0F, 1.0F, 19.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-8.1366F, -4.0253F, 3.225F, -1.5852F, 0.5236F, 2.2274F));
		osso(p, "perna_esq2_1", "perna_esq2_1_r3", CubeListBuilder.create().texOffs(688, 684).addBox(-2.5F, 0.0F, -9.5F, 5.0F, 1.0F, 19.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-9.2732F, -2.5506F, 0.0F, 2.4658F, 1.5708F, 0.0F));
		osso(p, "perna_esq2_1", "perna_esq2_1_r4", CubeListBuilder.create().texOffs(736, 684).addBox(-2.5F, 0.0F, -9.5F, 5.0F, 1.0F, 19.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-8.1366F, -4.0253F, -3.225F, 1.5564F, 0.5236F, -0.9142F));
		osso(p, "perna_esq2_1", "perna_esq2_1_r5", CubeListBuilder.create().texOffs(784, 684).addBox(-2.5F, 0.0F, -9.5F, 5.0F, 1.0F, 19.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-5.8634F, -6.9747F, -3.225F, 1.5657F, -0.5236F, -0.9142F));
		osso(p, "perna_esq2_1", "perna_esq2_1_r6", CubeListBuilder.create().texOffs(832, 684).addBox(-2.5F, 0.0F, -9.5F, 5.0F, 1.0F, 19.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-4.7268F, -8.4494F, 0.0F, 0.6562F, -1.5708F, 0.0F));
		osso(p, "perna_esq2_1", "perna_esq2_1_r7", CubeListBuilder.create().texOffs(318, 255).addBox(-4.5F, 0.0F, -21.0F, 9.0F, 1.0F, 42.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-29.3816F, -24.329F, 2.7F, -1.545F, -0.5274F, 2.1062F));
		osso(p, "perna_esq2_1", "perna_esq2_1_r8", CubeListBuilder.create().texOffs(914, 255).addBox(-4.5F, 0.0F, -20.5F, 9.0F, 1.0F, 41.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-30.9584F, -21.671F, 2.7F, -1.6494F, 0.5274F, 2.1062F));
		osso(p, "perna_esq2_1", "perna_esq2_1_r9", CubeListBuilder.create().texOffs(294, 347).addBox(-2.5F, 0.0F, -20.0F, 5.0F, 1.0F, 40.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-31.7469F, -20.342F, 0.0F, 2.4747F, 1.5708F, 0.0F));
		osso(p, "perna_esq2_1", "perna_esq2_1_r10", CubeListBuilder.create().texOffs(0, 305).addBox(-4.5F, 0.0F, -20.5F, 9.0F, 1.0F, 41.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-30.9584F, -21.671F, -2.7F, 1.4921F, 0.5274F, -1.0353F));
		osso(p, "perna_esq2_1", "perna_esq2_1_r11", CubeListBuilder.create().texOffs(420, 255).addBox(-4.5F, 0.0F, -21.0F, 9.0F, 1.0F, 42.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-29.3816F, -24.329F, -2.7F, 1.5965F, -0.5274F, -1.0353F));
		osso(p, "perna_esq2_1", "perna_esq2_1_r12", CubeListBuilder.create().texOffs(726, 255).addBox(-2.5F, 0.0F, -21.0F, 5.0F, 1.0F, 42.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-28.5931F, -25.658F, 0.0F, 0.611F, -1.5708F, 0.0F));
		osso(p, "perna_esq2_1", "perna_esq2_1_r13", CubeListBuilder.create().texOffs(168, 891).addBox(-1.0F, 0.0F, -2.5F, 2.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-17.3134F, -18.025F, 0.2666F, 1.037F, 0.7518F, 0.2101F));
		osso(p, "perna_esq2_1", "perna_esq2_1_r14", CubeListBuilder.create().texOffs(182, 891).addBox(-1.0F, 0.0F, -2.5F, 2.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-16.7919F, -17.7643F, 0.2666F, 1.037F, -0.7518F, 0.7172F));
		osso(p, "perna_esq2_1", "perna_esq2_1_r15", CubeListBuilder.create().texOffs(196, 891).addBox(-1.0F, 0.0F, -2.5F, 2.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-16.8595F, -17.6291F, 0.8297F, -1.3793F, -0.7518F, -2.9315F));
		osso(p, "perna_esq2_1", "perna_esq2_1_r16", CubeListBuilder.create().texOffs(210, 891).addBox(-1.0F, 0.0F, -2.5F, 2.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-17.381F, -17.8899F, 0.8297F, -1.3793F, 0.7518F, -2.4244F));
		osso(p, "perna_esq2_1", "perna_esq2_1_r17", CubeListBuilder.create().texOffs(224, 891).addBox(-1.0F, 0.0F, -2.5F, 2.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-23.381F, -22.4899F, -0.8297F, 1.7623F, 0.7518F, 0.7172F));
		osso(p, "perna_esq2_1", "perna_esq2_1_r18", CubeListBuilder.create().texOffs(238, 891).addBox(-1.0F, 0.0F, -2.5F, 2.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-22.8595F, -22.2291F, -0.8297F, 1.7623F, -0.7518F, 0.2101F));
		osso(p, "perna_esq2_1", "perna_esq2_1_r19", CubeListBuilder.create().texOffs(252, 891).addBox(-1.0F, 0.0F, -2.5F, 2.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-22.7919F, -22.3643F, -0.2666F, -2.1046F, -0.7518F, -2.4244F));
		osso(p, "perna_esq2_1", "perna_esq2_1_r20", CubeListBuilder.create().texOffs(266, 891).addBox(-1.0F, 0.0F, -2.5F, 2.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-23.3134F, -22.625F, -0.2666F, -2.1046F, 0.7518F, -2.9315F));
		osso(p, "perna_esq2_1", "perna_esq2_1_r21", CubeListBuilder.create().texOffs(280, 891).addBox(-1.0F, 0.0F, -2.5F, 2.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-29.3134F, -27.225F, 0.2666F, 1.037F, 0.7518F, 0.2101F));
		osso(p, "perna_esq2_1", "perna_esq2_1_r22", CubeListBuilder.create().texOffs(294, 891).addBox(-1.0F, 0.0F, -2.5F, 2.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-28.7919F, -26.9643F, 0.2666F, 1.037F, -0.7518F, 0.7172F));
		osso(p, "perna_esq2_1", "perna_esq2_1_r23", CubeListBuilder.create().texOffs(308, 891).addBox(-1.0F, 0.0F, -2.5F, 2.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-28.8595F, -26.8291F, 0.8297F, -1.3793F, -0.7518F, -2.9315F));
		osso(p, "perna_esq2_1", "perna_esq2_1_r24", CubeListBuilder.create().texOffs(322, 891).addBox(-1.0F, 0.0F, -2.5F, 2.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-29.381F, -27.0899F, 0.8297F, -1.3793F, 0.7518F, -2.4244F));
		osso(p, "perna_esq2_1", "perna_esq2_1_r25", CubeListBuilder.create().texOffs(336, 891).addBox(-1.0F, 0.0F, -2.5F, 2.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-35.381F, -31.6899F, -0.8297F, 1.7623F, 0.7518F, 0.7172F));
		osso(p, "perna_esq2_1", "perna_esq2_1_r26", CubeListBuilder.create().texOffs(350, 891).addBox(-1.0F, 0.0F, -2.5F, 2.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-34.8595F, -31.4291F, -0.8297F, 1.7623F, -0.7518F, 0.2101F));
		osso(p, "perna_esq2_1", "perna_esq2_1_r27", CubeListBuilder.create().texOffs(364, 891).addBox(-1.0F, 0.0F, -2.5F, 2.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-34.7919F, -31.5643F, -0.2666F, -2.1046F, -0.7518F, -2.4244F));
		osso(p, "perna_esq2_1", "perna_esq2_1_r28", CubeListBuilder.create().texOffs(378, 891).addBox(-1.0F, 0.0F, -2.5F, 2.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-35.3134F, -31.825F, -0.2666F, -2.1046F, 0.7518F, -2.9315F));
		osso(p, "perna_esq2_1", "perna_esq2_2", CubeListBuilder.create(), PartPose.offset(-46.34F, -35.0F, 0.0F));
		osso(p, "perna_esq2_2", "perna_esq2_2_r1", CubeListBuilder.create().texOffs(336, 724).addBox(-2.0F, 0.0F, -9.5F, 4.0F, 1.0F, 19.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-5.9824F, 2.2706F, 2.3647F, -1.5713F, -0.5924F, 1.2515F));
		osso(p, "perna_esq2_2", "perna_esq2_2_r2", CubeListBuilder.create().texOffs(88, 763).addBox(-2.5F, 0.0F, -8.0F, 5.0F, 1.0F, 16.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-5.3367F, 4.3353F, 2.289F, -1.4925F, 0.6512F, 1.2843F));
		osso(p, "perna_esq2_2", "perna_esq2_2_r3", CubeListBuilder.create().texOffs(284, 796).addBox(-2.5F, 0.0F, -6.5F, 5.0F, 1.0F, 13.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-5.0775F, 5.3422F, -0.0757F, 0.7955F, 1.5413F, -2.7625F));
		osso(p, "perna_esq2_2", "perna_esq2_2_r4", CubeListBuilder.create().texOffs(340, 763).addBox(-2.0F, 0.0F, -8.0F, 4.0F, 1.0F, 16.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-5.4641F, 4.2845F, -2.3647F, 1.6271F, 0.5924F, -1.8901F));
		osso(p, "perna_esq2_2", "perna_esq2_2_r5", CubeListBuilder.create().texOffs(880, 684).addBox(-2.5F, 0.0F, -9.5F, 5.0F, 1.0F, 19.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-6.1098F, 2.2199F, -2.289F, 1.5473F, -0.6512F, -1.8573F));
		osso(p, "perna_esq2_2", "perna_esq2_2_r6", CubeListBuilder.create().texOffs(382, 724).addBox(-2.0F, 0.0F, -9.5F, 4.0F, 1.0F, 19.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-6.369F, 1.2129F, 0.0757F, -0.7113F, -1.5413F, 0.3791F));
		osso(p, "perna_esq2_2", "perna_esq2_2_r7", CubeListBuilder.create().texOffs(334, 0).addBox(-3.5F, 0.0F, -25.0F, 7.0F, 1.0F, 50.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-26.5742F, 26.3015F, 2.7398F, -1.5955F, -0.4697F, 0.6124F));
		osso(p, "perna_esq2_2", "perna_esq2_2_r8", CubeListBuilder.create().texOffs(448, 0).addBox(-3.5F, 0.0F, -25.0F, 7.0F, 1.0F, 50.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-24.5427F, 27.7638F, 2.6028F, -1.5199F, 0.5788F, 0.6361F));
		osso(p, "perna_esq2_2", "perna_esq2_2_r9", CubeListBuilder.create().texOffs(342, 103).addBox(-2.0F, 0.0F, -25.0F, 4.0F, 1.0F, 50.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-23.6485F, 28.4623F, 0.363F, 1.2701F, 1.5129F, -2.8791F));
		osso(p, "perna_esq2_2", "perna_esq2_2_r10", CubeListBuilder.create().texOffs(562, 0).addBox(-3.5F, 0.0F, -25.0F, 7.0F, 1.0F, 50.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-24.7858F, 27.6985F, -1.7398F, 1.5674F, 0.4697F, -2.5292F));
		osso(p, "perna_esq2_2", "perna_esq2_2_r11", CubeListBuilder.create().texOffs(676, 0).addBox(-3.5F, 0.0F, -25.0F, 7.0F, 1.0F, 50.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-26.8173F, 26.2362F, -1.6028F, 1.492F, -0.5788F, -2.5055F));
		osso(p, "perna_esq2_2", "perna_esq2_2_r12", CubeListBuilder.create().texOffs(0, 0).addBox(-2.0F, 0.0F, -25.5F, 4.0F, 1.0F, 51.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-27.7115F, 25.5377F, 0.637F, -1.2973F, -1.5129F, 0.2625F));
	}

	private static void parte10(Map<String, PartDefinition> p) {
		osso(p, "perna_esq2_2", "perna_esq2_3", CubeListBuilder.create(), PartPose.offset(-38.52F, 48.0F, 1.0F));
		osso(p, "perna_esq2_3", "perna_esq2_3_r1", CubeListBuilder.create().texOffs(766, 427).addBox(-2.0F, 0.0F, -15.5F, 4.0F, 1.0F, 31.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-7.8107F, 10.8767F, 2.1913F, -1.5337F, -0.466F, 0.517F));
		osso(p, "perna_esq2_3", "perna_esq2_3_r2", CubeListBuilder.create().texOffs(836, 427).addBox(-2.0F, 0.0F, -15.5F, 4.0F, 1.0F, 31.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-6.1653F, 11.8517F, 2.0815F, -1.556F, 0.5807F, 0.5541F));
		osso(p, "perna_esq2_3", "perna_esq2_3_r3", CubeListBuilder.create().texOffs(910, 464).addBox(-1.5F, 0.0F, -15.5F, 3.0F, 1.0F, 31.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-5.4514F, 12.3366F, 0.3708F, 1.0227F, 1.5052F, -3.1186F));
		osso(p, "perna_esq2_3", "perna_esq2_3_r4", CubeListBuilder.create().texOffs(906, 427).addBox(-2.0F, 0.0F, -15.5F, 4.0F, 1.0F, 31.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-6.3828F, 11.8466F, -1.23F, 1.509F, 0.466F, -2.6246F));
		osso(p, "perna_esq2_3", "perna_esq2_3_r5", CubeListBuilder.create().texOffs(0, 464).addBox(-2.0F, 0.0F, -15.5F, 4.0F, 1.0F, 31.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-8.0282F, 10.8717F, -1.1202F, 1.5313F, -0.5807F, -2.5875F));
		osso(p, "perna_esq2_3", "perna_esq2_3_r6", CubeListBuilder.create().texOffs(0, 496).addBox(-1.5F, 0.0F, -15.5F, 3.0F, 1.0F, 31.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-8.7421F, 10.3867F, 0.5905F, -1.0475F, -1.5052F, 0.023F));
		osso(p, "perna_esq2_3", "perna_esq2_3_r7", CubeListBuilder.create().texOffs(54, 590).addBox(-2.0F, 0.0F, -11.5F, 4.0F, 1.0F, 23.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-20.2024F, 33.7338F, 2.4669F, -1.6016F, -0.4644F, 0.4773F));
		osso(p, "perna_esq2_3", "perna_esq2_3_r8", CubeListBuilder.create().texOffs(108, 590).addBox(-2.0F, 0.0F, -11.5F, 4.0F, 1.0F, 23.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-19.2543F, 34.2519F, 2.4032F, -1.55F, 0.5821F, 0.5246F));
		osso(p, "perna_esq2_3", "perna_esq2_3_r9", CubeListBuilder.create().texOffs(646, 614).addBox(-1.5F, 0.0F, -11.5F, 3.0F, 1.0F, 23.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-18.847F, 34.5181F, 1.4363F, 0.9548F, 1.4992F, 3.0345F));
		osso(p, "perna_esq2_3", "perna_esq2_3_r10", CubeListBuilder.create().texOffs(162, 590).addBox(-2.0F, 0.0F, -11.5F, 4.0F, 1.0F, 23.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-19.3876F, 34.2662F, 0.5331F, 1.4848F, 0.4644F, -2.6643F));
		osso(p, "perna_esq2_3", "perna_esq2_3_r11", CubeListBuilder.create().texOffs(216, 590).addBox(-2.0F, 0.0F, -11.5F, 4.0F, 1.0F, 23.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-20.3357F, 33.7481F, 0.5968F, 1.4333F, -0.5821F, -2.617F));
		osso(p, "perna_esq2_3", "perna_esq2_3_r12", CubeListBuilder.create().texOffs(698, 614).addBox(-1.5F, 0.0F, -11.5F, 3.0F, 1.0F, 23.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-20.743F, 33.4819F, 1.5637F, -1.0713F, -1.4992F, -0.1071F));
		osso(p, "pernas", "perna_esq3_giro", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.192F, 0.0F));
		osso(p, "perna_esq3_giro", "perna_esq3_1", CubeListBuilder.create(), PartPose.offset(-20.0F, 5.0F, 0.0F));
		osso(p, "perna_esq3_1", "perna_esq3_1_r1", CubeListBuilder.create().texOffs(928, 684).addBox(-2.5F, 0.0F, -9.5F, 5.0F, 1.0F, 19.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-5.8539F, -6.9674F, 3.225F, -1.5791F, -0.5236F, 2.2338F));
		osso(p, "perna_esq3_1", "perna_esq3_1_r2", CubeListBuilder.create().texOffs(976, 684).addBox(-2.5F, 0.0F, -9.5F, 5.0F, 1.0F, 19.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-8.1461F, -4.0326F, 3.225F, -1.582F, 0.5236F, 2.2338F));
		osso(p, "perna_esq3_1", "perna_esq3_1_r3", CubeListBuilder.create().texOffs(0, 704).addBox(-2.5F, 0.0F, -9.5F, 5.0F, 1.0F, 19.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-9.2921F, -2.5651F, 0.0F, 2.4659F, 1.5708F, 0.0F));
		osso(p, "perna_esq3_1", "perna_esq3_1_r4", CubeListBuilder.create().texOffs(48, 704).addBox(-2.5F, 0.0F, -9.5F, 5.0F, 1.0F, 19.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-8.1461F, -4.0326F, -3.225F, 1.5596F, 0.5236F, -0.9078F));
		osso(p, "perna_esq3_1", "perna_esq3_1_r5", CubeListBuilder.create().texOffs(96, 704).addBox(-2.5F, 0.0F, -9.5F, 5.0F, 1.0F, 19.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-5.8539F, -6.9674F, -3.225F, 1.5625F, -0.5236F, -0.9078F));
		osso(p, "perna_esq3_1", "perna_esq3_1_r6", CubeListBuilder.create().texOffs(144, 704).addBox(-2.5F, 0.0F, -9.5F, 5.0F, 1.0F, 19.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-4.7079F, -8.4349F, 0.0F, 0.6562F, -1.5708F, 0.0F));
		osso(p, "perna_esq3_1", "perna_esq3_1_r7", CubeListBuilder.create().texOffs(100, 305).addBox(-4.5F, 0.0F, -20.5F, 9.0F, 1.0F, 41.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-28.7451F, -24.3189F, 2.7F, -1.5425F, -0.5274F, 2.1187F));
		osso(p, "perna_esq3_1", "perna_esq3_1_r8", CubeListBuilder.create().texOffs(884, 305).addBox(-4.5F, 0.0F, -20.0F, 9.0F, 1.0F, 40.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-30.3549F, -21.6811F, 2.7F, -1.6534F, 0.5274F, 2.1187F));
		osso(p, "perna_esq3_1", "perna_esq3_1_r9", CubeListBuilder.create().texOffs(384, 347).addBox(-2.5F, 0.0F, -20.0F, 5.0F, 1.0F, 40.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-31.1597F, -20.3621F, 0.0F, 2.455F, 1.5708F, 0.0F));
		osso(p, "perna_esq3_1", "perna_esq3_1_r10", CubeListBuilder.create().texOffs(0, 347).addBox(-4.5F, 0.0F, -20.0F, 9.0F, 1.0F, 40.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-30.3549F, -21.6811F, -2.7F, 1.4882F, 0.5274F, -1.0229F));
		osso(p, "perna_esq3_1", "perna_esq3_1_r11", CubeListBuilder.create().texOffs(200, 305).addBox(-4.5F, 0.0F, -20.5F, 9.0F, 1.0F, 41.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-28.7451F, -24.3189F, -2.7F, 1.5991F, -0.5274F, -1.0229F));
		osso(p, "perna_esq3_1", "perna_esq3_1_r12", CubeListBuilder.create().texOffs(700, 305).addBox(-2.5F, 0.0F, -20.5F, 5.0F, 1.0F, 41.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-27.9403F, -25.6379F, 0.0F, 0.629F, -1.5708F, 0.0F));
		osso(p, "perna_esq3_1", "perna_esq3_1_r13", CubeListBuilder.create().texOffs(392, 891).addBox(-1.0F, 0.0F, -2.5F, 2.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-17.3134F, -18.025F, 0.2666F, 1.037F, 0.7518F, 0.2101F));
		osso(p, "perna_esq3_1", "perna_esq3_1_r14", CubeListBuilder.create().texOffs(406, 891).addBox(-1.0F, 0.0F, -2.5F, 2.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-16.7919F, -17.7643F, 0.2666F, 1.037F, -0.7518F, 0.7172F));
		osso(p, "perna_esq3_1", "perna_esq3_1_r15", CubeListBuilder.create().texOffs(420, 891).addBox(-1.0F, 0.0F, -2.5F, 2.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-16.8595F, -17.6291F, 0.8297F, -1.3793F, -0.7518F, -2.9315F));
		osso(p, "perna_esq3_1", "perna_esq3_1_r16", CubeListBuilder.create().texOffs(434, 891).addBox(-1.0F, 0.0F, -2.5F, 2.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-17.381F, -17.8899F, 0.8297F, -1.3793F, 0.7518F, -2.4244F));
		osso(p, "perna_esq3_1", "perna_esq3_1_r17", CubeListBuilder.create().texOffs(448, 891).addBox(-1.0F, 0.0F, -2.5F, 2.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-23.381F, -22.4899F, -0.8297F, 1.7623F, 0.7518F, 0.7172F));
		osso(p, "perna_esq3_1", "perna_esq3_1_r18", CubeListBuilder.create().texOffs(462, 891).addBox(-1.0F, 0.0F, -2.5F, 2.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-22.8595F, -22.2291F, -0.8297F, 1.7623F, -0.7518F, 0.2101F));
		osso(p, "perna_esq3_1", "perna_esq3_1_r19", CubeListBuilder.create().texOffs(476, 891).addBox(-1.0F, 0.0F, -2.5F, 2.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-22.7919F, -22.3643F, -0.2666F, -2.1046F, -0.7518F, -2.4244F));
		osso(p, "perna_esq3_1", "perna_esq3_1_r20", CubeListBuilder.create().texOffs(490, 891).addBox(-1.0F, 0.0F, -2.5F, 2.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-23.3134F, -22.625F, -0.2666F, -2.1046F, 0.7518F, -2.9315F));
		osso(p, "perna_esq3_1", "perna_esq3_1_r21", CubeListBuilder.create().texOffs(504, 891).addBox(-1.0F, 0.0F, -2.5F, 2.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-29.3134F, -27.225F, 0.2666F, 1.037F, 0.7518F, 0.2101F));
		osso(p, "perna_esq3_1", "perna_esq3_1_r22", CubeListBuilder.create().texOffs(518, 891).addBox(-1.0F, 0.0F, -2.5F, 2.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-28.7919F, -26.9643F, 0.2666F, 1.037F, -0.7518F, 0.7172F));
		osso(p, "perna_esq3_1", "perna_esq3_1_r23", CubeListBuilder.create().texOffs(532, 891).addBox(-1.0F, 0.0F, -2.5F, 2.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-28.8595F, -26.8291F, 0.8297F, -1.3793F, -0.7518F, -2.9315F));
		osso(p, "perna_esq3_1", "perna_esq3_1_r24", CubeListBuilder.create().texOffs(546, 891).addBox(-1.0F, 0.0F, -2.5F, 2.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-29.381F, -27.0899F, 0.8297F, -1.3793F, 0.7518F, -2.4244F));
		osso(p, "perna_esq3_1", "perna_esq3_1_r25", CubeListBuilder.create().texOffs(560, 891).addBox(-1.0F, 0.0F, -2.5F, 2.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-35.381F, -31.6899F, -0.8297F, 1.7623F, 0.7518F, 0.7172F));
	}

	private static void parte11(Map<String, PartDefinition> p) {
		osso(p, "perna_esq3_1", "perna_esq3_1_r26", CubeListBuilder.create().texOffs(574, 891).addBox(-1.0F, 0.0F, -2.5F, 2.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-34.8595F, -31.4291F, -0.8297F, 1.7623F, -0.7518F, 0.2101F));
		osso(p, "perna_esq3_1", "perna_esq3_1_r27", CubeListBuilder.create().texOffs(588, 891).addBox(-1.0F, 0.0F, -2.5F, 2.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-34.7919F, -31.5643F, -0.2666F, -2.1046F, -0.7518F, -2.4244F));
		osso(p, "perna_esq3_1", "perna_esq3_1_r28", CubeListBuilder.create().texOffs(602, 891).addBox(-1.0F, 0.0F, -2.5F, 2.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-35.3134F, -31.825F, -0.2666F, -2.1046F, 0.7518F, -2.9315F));
		osso(p, "perna_esq3_1", "perna_esq3_2", CubeListBuilder.create(), PartPose.offset(-45.1F, -35.0F, 0.0F));
		osso(p, "perna_esq3_2", "perna_esq3_2_r1", CubeListBuilder.create().texOffs(428, 724).addBox(-2.0F, 0.0F, -9.5F, 4.0F, 1.0F, 19.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-5.858F, 2.2895F, 2.3677F, -1.5729F, -0.5932F, 1.2506F));
		osso(p, "perna_esq3_2", "perna_esq3_2_r2", CubeListBuilder.create().texOffs(130, 763).addBox(-2.5F, 0.0F, -8.0F, 5.0F, 1.0F, 16.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-5.218F, 4.3382F, 2.2854F, -1.4869F, 0.6576F, 1.286F));
		osso(p, "perna_esq3_2", "perna_esq3_2_r3", CubeListBuilder.create().texOffs(320, 796).addBox(-2.5F, 0.0F, -6.5F, 5.0F, 1.0F, 13.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-4.9665F, 5.3344F, -0.0823F, 0.815F, 1.539F, -2.7509F));
		osso(p, "perna_esq3_2", "perna_esq3_2_r4", CubeListBuilder.create().texOffs(380, 763).addBox(-2.0F, 0.0F, -8.0F, 4.0F, 1.0F, 16.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-5.355F, 4.2818F, -2.3677F, 1.6304F, 0.5932F, -1.891F));
		osso(p, "perna_esq3_2", "perna_esq3_2_r5", CubeListBuilder.create().texOffs(192, 704).addBox(-2.5F, 0.0F, -9.5F, 5.0F, 1.0F, 19.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-5.9951F, 2.233F, -2.2854F, 1.5436F, -0.6576F, -1.8556F));
		osso(p, "perna_esq3_2", "perna_esq3_2_r6", CubeListBuilder.create().texOffs(474, 724).addBox(-2.0F, 0.0F, -9.5F, 4.0F, 1.0F, 19.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-6.2466F, 1.2369F, 0.0823F, -0.7262F, -1.539F, 0.3907F));
		osso(p, "perna_esq3_2", "perna_esq3_2_r7", CubeListBuilder.create().texOffs(790, 0).addBox(-3.5F, 0.0F, -25.0F, 7.0F, 1.0F, 50.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-26.0916F, 26.3151F, 2.745F, -1.5949F, -0.4651F, 0.6036F));
		osso(p, "perna_esq3_2", "perna_esq3_2_r8", CubeListBuilder.create().texOffs(904, 0).addBox(-3.5F, 0.0F, -25.0F, 7.0F, 1.0F, 50.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-24.0479F, 27.7592F, 2.5964F, -1.5198F, 0.5834F, 0.6275F));
		osso(p, "perna_esq3_2", "perna_esq3_2_r9", CubeListBuilder.create().texOffs(450, 103).addBox(-2.0F, 0.0F, -25.0F, 4.0F, 1.0F, 50.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-23.1563F, 28.4441F, 0.3514F, 1.2939F, 1.5085F, -2.8635F));
		osso(p, "perna_esq3_2", "perna_esq3_2_r10", CubeListBuilder.create().texOffs(0, 52).addBox(-3.5F, 0.0F, -25.0F, 7.0F, 1.0F, 50.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-24.3084F, 27.6849F, -1.745F, 1.5668F, 0.4651F, -2.538F));
		osso(p, "perna_esq3_2", "perna_esq3_2_r11", CubeListBuilder.create().texOffs(114, 52).addBox(-3.5F, 0.0F, -25.0F, 7.0F, 1.0F, 50.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-26.3521F, 26.2408F, -1.5964F, 1.4917F, -0.5834F, -2.5141F));
		osso(p, "perna_esq3_2", "perna_esq3_2_r12", CubeListBuilder.create().texOffs(558, 103).addBox(-2.0F, 0.0F, -25.0F, 4.0F, 1.0F, 50.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-27.2437F, 25.5559F, 0.6486F, -1.3213F, -1.5085F, 0.2781F));
		osso(p, "perna_esq3_2", "perna_esq3_3", CubeListBuilder.create(), PartPose.offset(-37.8F, 48.0F, 1.0F));
		osso(p, "perna_esq3_3", "perna_esq3_3_r1", CubeListBuilder.create().texOffs(70, 464).addBox(-2.0F, 0.0F, -15.5F, 4.0F, 1.0F, 31.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-7.6729F, 10.8829F, 2.1952F, -1.5338F, -0.4614F, 0.5089F));
		osso(p, "perna_esq3_3", "perna_esq3_3_r2", CubeListBuilder.create().texOffs(140, 464).addBox(-2.0F, 0.0F, -15.5F, 4.0F, 1.0F, 31.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-6.0202F, 11.8444F, 2.0765F, -1.5557F, 0.5854F, 0.5462F));
		osso(p, "perna_esq3_3", "perna_esq3_3_r3", CubeListBuilder.create().texOffs(68, 496).addBox(-1.5F, 0.0F, -15.5F, 3.0F, 1.0F, 31.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-5.3094F, 12.3198F, 0.3618F, 1.0535F, 1.501F, -3.096F));
		osso(p, "perna_esq3_3", "perna_esq3_3_r4", CubeListBuilder.create().texOffs(210, 464).addBox(-2.0F, 0.0F, -15.5F, 4.0F, 1.0F, 31.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-6.2513F, 11.8338F, -1.2341F, 1.509F, 0.4614F, -2.6327F));
		osso(p, "perna_esq3_3", "perna_esq3_3_r5", CubeListBuilder.create().texOffs(280, 464).addBox(-2.0F, 0.0F, -15.5F, 4.0F, 1.0F, 31.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-7.904F, 10.8724F, -1.1153F, 1.5309F, -0.5854F, -2.5954F));
		osso(p, "perna_esq3_3", "perna_esq3_3_r6", CubeListBuilder.create().texOffs(136, 496).addBox(-1.5F, 0.0F, -15.5F, 3.0F, 1.0F, 31.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-8.6148F, 10.397F, 0.5993F, -1.0784F, -1.501F, 0.0456F));
		osso(p, "perna_esq3_3", "perna_esq3_3_r7", CubeListBuilder.create().texOffs(270, 590).addBox(-2.0F, 0.0F, -11.5F, 4.0F, 1.0F, 23.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-19.8304F, 33.7389F, 2.4692F, -1.6013F, -0.4597F, 0.4696F));
		osso(p, "perna_esq3_3", "perna_esq3_3_r8", CubeListBuilder.create().texOffs(324, 590).addBox(-2.0F, 0.0F, -11.5F, 4.0F, 1.0F, 23.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-18.8787F, 34.2495F, 2.4005F, -1.55F, 0.5867F, 0.5171F));
		osso(p, "perna_esq3_3", "perna_esq3_3_r9", CubeListBuilder.create().texOffs(750, 614).addBox(-1.5F, 0.0F, -11.5F, 3.0F, 1.0F, 23.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-18.4733F, 34.5106F, 1.4313F, 0.9872F, 1.4953F, 3.0598F));
		osso(p, "perna_esq3_3", "perna_esq3_3_r10", CubeListBuilder.create().texOffs(378, 590).addBox(-2.0F, 0.0F, -11.5F, 4.0F, 1.0F, 23.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-19.0196F, 34.2611F, 0.5308F, 1.484F, 0.4597F, -2.672F));
		osso(p, "perna_esq3_3", "perna_esq3_3_r11", CubeListBuilder.create().texOffs(432, 590).addBox(-2.0F, 0.0F, -11.5F, 4.0F, 1.0F, 23.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-19.9713F, 33.7505F, 0.5995F, 1.4328F, -0.5867F, -2.6245F));
		osso(p, "perna_esq3_3", "perna_esq3_3_r12", CubeListBuilder.create().texOffs(802, 614).addBox(-1.5F, 0.0F, -11.5F, 3.0F, 1.0F, 23.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-20.3767F, 33.4894F, 1.5687F, -1.1041F, -1.4953F, -0.0818F));
		osso(p, "pernas", "perna_esq4_giro", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.6109F, 0.0F));
		osso(p, "perna_esq4_giro", "perna_esq4_1", CubeListBuilder.create(), PartPose.offset(-20.0F, 5.0F, 0.0F));
		osso(p, "perna_esq4_1", "perna_esq4_1_r1", CubeListBuilder.create().texOffs(808, 662).addBox(-3.0F, 0.0F, -9.5F, 6.0F, 1.0F, 19.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-5.8032F, -6.9251F, 3.225F, -1.597F, -0.5238F, 2.2693F));
		osso(p, "perna_esq4_1", "perna_esq4_1_r2", CubeListBuilder.create().texOffs(858, 662).addBox(-3.0F, 0.0F, -9.5F, 6.0F, 1.0F, 19.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-8.1968F, -4.0749F, 3.225F, -1.5643F, 0.5238F, 2.2693F));
		osso(p, "perna_esq4_1", "perna_esq4_1_r3", CubeListBuilder.create().texOffs(240, 704).addBox(-2.5F, 0.0F, -9.5F, 5.0F, 1.0F, 19.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-9.3935F, -2.6499F, 0.0F, 2.4656F, 1.5708F, 0.0F));
		osso(p, "perna_esq4_1", "perna_esq4_1_r4", CubeListBuilder.create().texOffs(908, 662).addBox(-3.0F, 0.0F, -9.5F, 6.0F, 1.0F, 19.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-8.1968F, -4.0749F, -3.225F, 1.5773F, 0.5238F, -0.8723F));
		osso(p, "perna_esq4_1", "perna_esq4_1_r5", CubeListBuilder.create().texOffs(958, 662).addBox(-3.0F, 0.0F, -9.5F, 6.0F, 1.0F, 19.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-5.8032F, -6.9251F, -3.225F, 1.5446F, -0.5238F, -0.8723F));
		osso(p, "perna_esq4_1", "perna_esq4_1_r6", CubeListBuilder.create().texOffs(752, 724).addBox(-2.5F, 0.0F, -9.0F, 5.0F, 1.0F, 18.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-4.6065F, -8.3501F, 0.0F, 0.6556F, -1.5708F, 0.0F));
		osso(p, "perna_esq4_1", "perna_esq4_1_r7", CubeListBuilder.create().texOffs(724, 388).addBox(-4.5F, 0.0F, -18.0F, 9.0F, 1.0F, 36.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-25.5532F, -24.2579F, 2.7F, -1.5269F, -0.5275F, 2.1901F));
		osso(p, "perna_esq4_1", "perna_esq4_1_r8", CubeListBuilder.create().texOffs(254, 427).addBox(-4.5F, 0.0F, -17.5F, 9.0F, 1.0F, 35.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-27.3468F, -21.7421F, 2.7F, -1.677F, 0.5275F, 2.1901F));
		osso(p, "perna_esq4_1", "perna_esq4_1_r9", CubeListBuilder.create().texOffs(606, 427).addBox(-2.5F, 0.0F, -17.5F, 5.0F, 1.0F, 35.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-28.2435F, -20.4842F, 0.0F, 2.3405F, 1.5708F, 0.0F));
	}

	private static void parte12(Map<String, PartDefinition> p) {
		osso(p, "perna_esq4_1", "perna_esq4_1_r10", CubeListBuilder.create().texOffs(342, 427).addBox(-4.5F, 0.0F, -17.5F, 9.0F, 1.0F, 35.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-27.3468F, -21.7421F, -2.7F, 1.4646F, 0.5275F, -0.9515F));
		osso(p, "perna_esq4_1", "perna_esq4_1_r11", CubeListBuilder.create().texOffs(814, 388).addBox(-4.5F, 0.0F, -18.0F, 9.0F, 1.0F, 36.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-25.5532F, -24.2579F, -2.7F, 1.6147F, -0.5275F, -0.9515F));
		osso(p, "perna_esq4_1", "perna_esq4_1_r12", CubeListBuilder.create().texOffs(90, 427).addBox(-2.5F, 0.0F, -18.0F, 5.0F, 1.0F, 36.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-24.6565F, -25.5158F, 0.0F, 0.7341F, -1.5708F, 0.0F));
		osso(p, "perna_esq4_1", "perna_esq4_1_r13", CubeListBuilder.create().texOffs(616, 891).addBox(-1.0F, 0.0F, -2.5F, 2.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-17.3134F, -18.025F, 0.2666F, 1.037F, 0.7518F, 0.2101F));
		osso(p, "perna_esq4_1", "perna_esq4_1_r14", CubeListBuilder.create().texOffs(630, 891).addBox(-1.0F, 0.0F, -2.5F, 2.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-16.7919F, -17.7643F, 0.2666F, 1.037F, -0.7518F, 0.7172F));
		osso(p, "perna_esq4_1", "perna_esq4_1_r15", CubeListBuilder.create().texOffs(644, 891).addBox(-1.0F, 0.0F, -2.5F, 2.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-16.8595F, -17.6291F, 0.8297F, -1.3793F, -0.7518F, -2.9315F));
		osso(p, "perna_esq4_1", "perna_esq4_1_r16", CubeListBuilder.create().texOffs(658, 891).addBox(-1.0F, 0.0F, -2.5F, 2.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-17.381F, -17.8899F, 0.8297F, -1.3793F, 0.7518F, -2.4244F));
		osso(p, "perna_esq4_1", "perna_esq4_1_r17", CubeListBuilder.create().texOffs(672, 891).addBox(-1.0F, 0.0F, -2.5F, 2.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-23.381F, -22.4899F, -0.8297F, 1.7623F, 0.7518F, 0.7172F));
		osso(p, "perna_esq4_1", "perna_esq4_1_r18", CubeListBuilder.create().texOffs(686, 891).addBox(-1.0F, 0.0F, -2.5F, 2.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-22.8595F, -22.2291F, -0.8297F, 1.7623F, -0.7518F, 0.2101F));
		osso(p, "perna_esq4_1", "perna_esq4_1_r19", CubeListBuilder.create().texOffs(700, 891).addBox(-1.0F, 0.0F, -2.5F, 2.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-22.7919F, -22.3643F, -0.2666F, -2.1046F, -0.7518F, -2.4244F));
		osso(p, "perna_esq4_1", "perna_esq4_1_r20", CubeListBuilder.create().texOffs(714, 891).addBox(-1.0F, 0.0F, -2.5F, 2.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-23.3134F, -22.625F, -0.2666F, -2.1046F, 0.7518F, -2.9315F));
		osso(p, "perna_esq4_1", "perna_esq4_1_r21", CubeListBuilder.create().texOffs(728, 891).addBox(-1.0F, 0.0F, -2.5F, 2.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-29.3134F, -27.225F, 0.2666F, 1.037F, 0.7518F, 0.2101F));
		osso(p, "perna_esq4_1", "perna_esq4_1_r22", CubeListBuilder.create().texOffs(742, 891).addBox(-1.0F, 0.0F, -2.5F, 2.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-28.7919F, -26.9643F, 0.2666F, 1.037F, -0.7518F, 0.7172F));
		osso(p, "perna_esq4_1", "perna_esq4_1_r23", CubeListBuilder.create().texOffs(756, 891).addBox(-1.0F, 0.0F, -2.5F, 2.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-28.8595F, -26.8291F, 0.8297F, -1.3793F, -0.7518F, -2.9315F));
		osso(p, "perna_esq4_1", "perna_esq4_1_r24", CubeListBuilder.create().texOffs(770, 891).addBox(-1.0F, 0.0F, -2.5F, 2.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-29.381F, -27.0899F, 0.8297F, -1.3793F, 0.7518F, -2.4244F));
		osso(p, "perna_esq4_1", "perna_esq4_1_r25", CubeListBuilder.create().texOffs(784, 891).addBox(-1.0F, 0.0F, -2.5F, 2.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-35.381F, -31.6899F, -0.8297F, 1.7623F, 0.7518F, 0.7172F));
		osso(p, "perna_esq4_1", "perna_esq4_1_r26", CubeListBuilder.create().texOffs(798, 891).addBox(-1.0F, 0.0F, -2.5F, 2.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-34.8595F, -31.4291F, -0.8297F, 1.7623F, -0.7518F, 0.2101F));
		osso(p, "perna_esq4_1", "perna_esq4_1_r27", CubeListBuilder.create().texOffs(812, 891).addBox(-1.0F, 0.0F, -2.5F, 2.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-34.7919F, -31.5643F, -0.2666F, -2.1046F, -0.7518F, -2.4244F));
		osso(p, "perna_esq4_1", "perna_esq4_1_r28", CubeListBuilder.create().texOffs(826, 891).addBox(-1.0F, 0.0F, -2.5F, 2.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-35.3134F, -31.825F, -0.2666F, -2.1046F, 0.7518F, -2.9315F));
		osso(p, "perna_esq4_1", "perna_esq4_2", CubeListBuilder.create(), PartPose.offset(-38.9F, -35.0F, 0.0F));
		osso(p, "perna_esq4_2", "perna_esq4_2_r1", CubeListBuilder.create().texOffs(798, 724).addBox(-2.5F, 0.0F, -9.0F, 5.0F, 1.0F, 18.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-5.2077F, 2.4141F, 2.397F, -1.5796F, -0.5858F, 1.2445F));
		osso(p, "perna_esq4_2", "perna_esq4_2_r2", CubeListBuilder.create().texOffs(504, 780).addBox(-2.5F, 0.0F, -7.0F, 5.0F, 1.0F, 14.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-4.6117F, 4.3696F, 2.2464F, -1.4438F, 0.7077F, 1.3072F));
		osso(p, "perna_esq4_2", "perna_esq4_2_r3", CubeListBuilder.create().texOffs(992, 796).addBox(-2.5F, 0.0F, -5.5F, 5.0F, 1.0F, 11.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-4.4321F, 5.2887F, -0.1506F, 0.9323F, 1.514F, -2.6813F));
		osso(p, "perna_esq4_2", "perna_esq4_2_r4", CubeListBuilder.create().texOffs(298, 780).addBox(-2.0F, 0.0F, -7.5F, 4.0F, 1.0F, 15.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-4.8484F, 4.2523F, -2.397F, 1.647F, 0.5858F, -1.8971F));
		osso(p, "perna_esq4_2", "perna_esq4_2_r5", CubeListBuilder.create().texOffs(844, 724).addBox(-2.5F, 0.0F, -9.0F, 5.0F, 1.0F, 18.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-5.4444F, 2.2967F, -2.2464F, 1.5147F, -0.7077F, -1.8344F));
		osso(p, "perna_esq4_2", "perna_esq4_2_r6", CubeListBuilder.create().texOffs(890, 724).addBox(-2.5F, 0.0F, -9.0F, 5.0F, 1.0F, 18.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-5.6241F, 1.3776F, 0.1506F, -0.8123F, -1.514F, 0.4603F));
		osso(p, "perna_esq4_2", "perna_esq4_2_r7", CubeListBuilder.create().texOffs(444, 154).addBox(-3.5F, 0.0F, -24.5F, 7.0F, 1.0F, 49.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-23.6291F, 26.4132F, 2.7964F, -1.5909F, -0.4169F, 0.5586F));
		osso(p, "perna_esq4_2", "perna_esq4_2_r8", CubeListBuilder.create().texOffs(556, 154).addBox(-3.5F, 0.0F, -24.5F, 7.0F, 1.0F, 49.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-21.5308F, 27.759F, 2.5276F, -1.5174F, 0.6314F, 0.5835F));
		osso(p, "perna_esq4_2", "perna_esq4_2_r9", CubeListBuilder.create().texOffs(106, 255).addBox(-2.5F, 0.0F, -24.0F, 5.0F, 1.0F, 48.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-20.7017F, 28.3458F, 0.2312F, 1.4307F, 1.4619F, -2.7687F));
		osso(p, "perna_esq4_2", "perna_esq4_2_r10", CubeListBuilder.create().texOffs(668, 154).addBox(-3.5F, 0.0F, -24.5F, 7.0F, 1.0F, 49.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-21.9709F, 27.5868F, -1.7964F, 1.562F, 0.4169F, -2.583F));
		osso(p, "perna_esq4_2", "perna_esq4_2_r11", CubeListBuilder.create().texOffs(780, 154).addBox(-3.5F, 0.0F, -24.5F, 7.0F, 1.0F, 49.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-24.0692F, 26.241F, -1.5276F, 1.4887F, -0.6314F, -2.5581F));
		osso(p, "perna_esq4_2", "perna_esq4_2_r12", CubeListBuilder.create().texOffs(672, 205).addBox(-2.5F, 0.0F, -24.5F, 5.0F, 1.0F, 49.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-24.8983F, 25.6542F, 0.7688F, -1.4588F, -1.4619F, 0.3729F));
		osso(p, "perna_esq4_2", "perna_esq4_3", CubeListBuilder.create(), PartPose.offset(-34.2F, 48.0F, 1.0F));
		osso(p, "perna_esq4_3", "perna_esq4_3_r1", CubeListBuilder.create().texOffs(748, 496).addBox(-2.0F, 0.0F, -15.0F, 4.0F, 1.0F, 30.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-6.9452F, 10.9337F, 2.2338F, -1.5355F, -0.4132F, 0.4682F));
		osso(p, "perna_esq4_3", "perna_esq4_3_r2", CubeListBuilder.create().texOffs(816, 496).addBox(-2.0F, 0.0F, -15.0F, 4.0F, 1.0F, 30.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-5.2618F, 11.8236F, 2.0231F, -1.554F, 0.6335F, 0.5068F));
		osso(p, "perna_esq4_3", "perna_esq4_3_r3", CubeListBuilder.create().texOffs(676, 528).addBox(-1.5F, 0.0F, -15.0F, 3.0F, 1.0F, 30.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-4.6068F, 12.2321F, 0.2694F, 1.2431F, 1.4559F, -2.9488F));
		osso(p, "perna_esq4_3", "perna_esq4_3_r4", CubeListBuilder.create().texOffs(884, 496).addBox(-2.0F, 0.0F, -15.0F, 4.0F, 1.0F, 30.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-5.6352F, 11.7507F, -1.2736F, 1.5101F, 0.4132F, -2.6734F));
		osso(p, "perna_esq4_3", "perna_esq4_3_r5", CubeListBuilder.create().texOffs(952, 496).addBox(-2.0F, 0.0F, -15.0F, 4.0F, 1.0F, 30.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-7.3186F, 10.8609F, -1.063F, 1.5285F, -0.6335F, -2.6347F));
		osso(p, "perna_esq4_3", "perna_esq4_3_r6", CubeListBuilder.create().texOffs(742, 528).addBox(-1.5F, 0.0F, -15.0F, 3.0F, 1.0F, 30.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-7.9736F, 10.4524F, 0.6907F, -1.2686F, -1.4559F, 0.1928F));
		osso(p, "perna_esq4_3", "perna_esq4_3_r7", CubeListBuilder.create().texOffs(486, 590).addBox(-2.0F, 0.0F, -11.5F, 4.0F, 1.0F, 23.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-17.9473F, 33.7744F, 2.4911F, -1.5991F, -0.4116F, 0.4313F));
	}

	private static void parte13(Map<String, PartDefinition> p) {
		osso(p, "perna_esq4_3", "perna_esq4_3_r8", CubeListBuilder.create().texOffs(540, 590).addBox(-2.0F, 0.0F, -11.5F, 4.0F, 1.0F, 23.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-16.9808F, 34.2463F, 2.3706F, -1.5483F, 0.6348F, 0.4803F));
		osso(p, "perna_esq4_3", "perna_esq4_3_r9", CubeListBuilder.create().texOffs(854, 614).addBox(-1.5F, 0.0F, -11.5F, 3.0F, 1.0F, 23.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-16.6085F, 34.4719F, 1.3794F, 1.197F, 1.4516F, -3.0485F));
		osso(p, "perna_esq4_3", "perna_esq4_3_r10", CubeListBuilder.create().texOffs(594, 590).addBox(-2.0F, 0.0F, -11.5F, 4.0F, 1.0F, 23.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-17.2027F, 34.2256F, 0.5089F, 1.4799F, 0.4116F, -2.7103F));
		osso(p, "perna_esq4_3", "perna_esq4_3_r11", CubeListBuilder.create().texOffs(648, 590).addBox(-2.0F, 0.0F, -11.5F, 4.0F, 1.0F, 23.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-18.1692F, 33.7537F, 0.6294F, 1.4291F, -0.6348F, -2.6613F));
		osso(p, "perna_esq4_3", "perna_esq4_3_r12", CubeListBuilder.create().texOffs(906, 614).addBox(-1.5F, 0.0F, -11.5F, 3.0F, 1.0F, 23.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-18.5415F, 33.5281F, 1.6206F, -1.316F, -1.4516F, 0.0931F));
		osso(p, "pernas", "perna_dir1_giro", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, -2.5133F, 0.0F));
		osso(p, "perna_dir1_giro", "perna_dir1_1", CubeListBuilder.create(), PartPose.offset(-20.0F, 5.0F, 0.0F));
		osso(p, "perna_dir1_1", "perna_dir1_1_r1", CubeListBuilder.create().texOffs(0, 684).addBox(-3.0F, 0.0F, -9.5F, 6.0F, 1.0F, 19.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-5.8293F, -6.9476F, 3.225F, -1.5876F, -0.5236F, 2.2508F));
		osso(p, "perna_dir1_1", "perna_dir1_1_r2", CubeListBuilder.create().texOffs(50, 684).addBox(-3.0F, 0.0F, -9.5F, 6.0F, 1.0F, 19.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-8.1707F, -4.0524F, 3.225F, -1.5735F, 0.5236F, 2.2508F));
		osso(p, "perna_dir1_1", "perna_dir1_1_r3", CubeListBuilder.create().texOffs(288, 704).addBox(-2.5F, 0.0F, -9.5F, 5.0F, 1.0F, 19.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-9.3414F, -2.6047F, 0.0F, 2.4659F, 1.5708F, 0.0F));
		osso(p, "perna_dir1_1", "perna_dir1_1_r4", CubeListBuilder.create().texOffs(100, 684).addBox(-3.0F, 0.0F, -9.5F, 6.0F, 1.0F, 19.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-8.1707F, -4.0524F, -3.225F, 1.5681F, 0.5236F, -0.8908F));
		osso(p, "perna_dir1_1", "perna_dir1_1_r5", CubeListBuilder.create().texOffs(150, 684).addBox(-3.0F, 0.0F, -9.5F, 6.0F, 1.0F, 19.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-5.8293F, -6.9476F, -3.225F, 1.554F, -0.5236F, -0.8908F));
		osso(p, "perna_dir1_1", "perna_dir1_1_r6", CubeListBuilder.create().texOffs(336, 704).addBox(-2.5F, 0.0F, -9.5F, 5.0F, 1.0F, 19.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-4.6586F, -8.3953F, 0.0F, 0.6561F, -1.5708F, 0.0F));
		osso(p, "perna_dir1_1", "perna_dir1_1_r7", CubeListBuilder.create().texOffs(94, 388).addBox(-4.5F, 0.0F, -19.0F, 9.0F, 1.0F, 38.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-27.1513F, -24.2909F, 2.7F, -1.5354F, -0.5275F, 2.1524F));
		osso(p, "perna_dir1_1", "perna_dir1_1_r8", CubeListBuilder.create().texOffs(188, 388).addBox(-4.5F, 0.0F, -19.0F, 9.0F, 1.0F, 38.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-28.8487F, -21.7091F, 2.7F, -1.6643F, 0.5275F, 2.1524F));
		osso(p, "perna_dir1_1", "perna_dir1_1_r9", CubeListBuilder.create().texOffs(640, 388).addBox(-2.5F, 0.0F, -18.5F, 5.0F, 1.0F, 37.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-29.6974F, -20.4183F, 0.0F, 2.4014F, 1.5708F, 0.0F));
		osso(p, "perna_dir1_1", "perna_dir1_1_r10", CubeListBuilder.create().texOffs(282, 388).addBox(-4.5F, 0.0F, -19.0F, 9.0F, 1.0F, 38.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-28.8487F, -21.7091F, -2.7F, 1.4772F, 0.5275F, -0.9892F));
		osso(p, "perna_dir1_1", "perna_dir1_1_r11", CubeListBuilder.create().texOffs(376, 388).addBox(-4.5F, 0.0F, -19.0F, 9.0F, 1.0F, 38.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-27.1513F, -24.2909F, -2.7F, 1.6062F, -0.5275F, -0.9892F));
		osso(p, "perna_dir1_1", "perna_dir1_1_r12", CubeListBuilder.create().texOffs(470, 388).addBox(-2.5F, 0.0F, -19.0F, 5.0F, 1.0F, 38.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-26.3026F, -25.5817F, 0.0F, 0.6782F, -1.5708F, 0.0F));
		osso(p, "perna_dir1_1", "perna_dir1_1_r13", CubeListBuilder.create().texOffs(840, 891).addBox(-1.0F, 0.0F, -2.5F, 2.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-17.3134F, -18.025F, 0.2666F, 1.037F, 0.7518F, 0.2101F));
		osso(p, "perna_dir1_1", "perna_dir1_1_r14", CubeListBuilder.create().texOffs(854, 891).addBox(-1.0F, 0.0F, -2.5F, 2.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-16.7919F, -17.7643F, 0.2666F, 1.037F, -0.7518F, 0.7172F));
		osso(p, "perna_dir1_1", "perna_dir1_1_r15", CubeListBuilder.create().texOffs(868, 891).addBox(-1.0F, 0.0F, -2.5F, 2.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-16.8595F, -17.6291F, 0.8297F, -1.3793F, -0.7518F, -2.9315F));
		osso(p, "perna_dir1_1", "perna_dir1_1_r16", CubeListBuilder.create().texOffs(882, 891).addBox(-1.0F, 0.0F, -2.5F, 2.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-17.381F, -17.8899F, 0.8297F, -1.3793F, 0.7518F, -2.4244F));
		osso(p, "perna_dir1_1", "perna_dir1_1_r17", CubeListBuilder.create().texOffs(896, 891).addBox(-1.0F, 0.0F, -2.5F, 2.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-23.381F, -22.4899F, -0.8297F, 1.7623F, 0.7518F, 0.7172F));
		osso(p, "perna_dir1_1", "perna_dir1_1_r18", CubeListBuilder.create().texOffs(910, 891).addBox(-1.0F, 0.0F, -2.5F, 2.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-22.8595F, -22.2291F, -0.8297F, 1.7623F, -0.7518F, 0.2101F));
		osso(p, "perna_dir1_1", "perna_dir1_1_r19", CubeListBuilder.create().texOffs(924, 891).addBox(-1.0F, 0.0F, -2.5F, 2.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-22.7919F, -22.3643F, -0.2666F, -2.1046F, -0.7518F, -2.4244F));
		osso(p, "perna_dir1_1", "perna_dir1_1_r20", CubeListBuilder.create().texOffs(938, 891).addBox(-1.0F, 0.0F, -2.5F, 2.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-23.3134F, -22.625F, -0.2666F, -2.1046F, 0.7518F, -2.9315F));
		osso(p, "perna_dir1_1", "perna_dir1_1_r21", CubeListBuilder.create().texOffs(952, 891).addBox(-1.0F, 0.0F, -2.5F, 2.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-29.3134F, -27.225F, 0.2666F, 1.037F, 0.7518F, 0.2101F));
		osso(p, "perna_dir1_1", "perna_dir1_1_r22", CubeListBuilder.create().texOffs(966, 891).addBox(-1.0F, 0.0F, -2.5F, 2.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-28.7919F, -26.9643F, 0.2666F, 1.037F, -0.7518F, 0.7172F));
		osso(p, "perna_dir1_1", "perna_dir1_1_r23", CubeListBuilder.create().texOffs(980, 891).addBox(-1.0F, 0.0F, -2.5F, 2.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-28.8595F, -26.8291F, 0.8297F, -1.3793F, -0.7518F, -2.9315F));
		osso(p, "perna_dir1_1", "perna_dir1_1_r24", CubeListBuilder.create().texOffs(994, 891).addBox(-1.0F, 0.0F, -2.5F, 2.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-29.381F, -27.0899F, 0.8297F, -1.3793F, 0.7518F, -2.4244F));
		osso(p, "perna_dir1_1", "perna_dir1_1_r25", CubeListBuilder.create().texOffs(1008, 891).addBox(-1.0F, 0.0F, -2.5F, 2.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-35.381F, -31.6899F, -0.8297F, 1.7623F, 0.7518F, 0.7172F));
		osso(p, "perna_dir1_1", "perna_dir1_1_r26", CubeListBuilder.create().texOffs(0, 897).addBox(-1.0F, 0.0F, -2.5F, 2.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-34.8595F, -31.4291F, -0.8297F, 1.7623F, -0.7518F, 0.2101F));
		osso(p, "perna_dir1_1", "perna_dir1_1_r27", CubeListBuilder.create().texOffs(14, 897).addBox(-1.0F, 0.0F, -2.5F, 2.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-34.7919F, -31.5643F, -0.2666F, -2.1046F, -0.7518F, -2.4244F));
		osso(p, "perna_dir1_1", "perna_dir1_1_r28", CubeListBuilder.create().texOffs(28, 897).addBox(-1.0F, 0.0F, -2.5F, 2.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-35.3134F, -31.825F, -0.2666F, -2.1046F, 0.7518F, -2.9315F));
		osso(p, "perna_dir1_1", "perna_dir1_2", CubeListBuilder.create(), PartPose.offset(-42.0F, -35.0F, 0.0F));
		osso(p, "perna_dir1_2", "perna_dir1_2_r1", CubeListBuilder.create().texOffs(384, 704).addBox(-2.5F, 0.0F, -9.5F, 5.0F, 1.0F, 19.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-5.5413F, 2.3436F, 2.3781F, -1.5767F, -0.5933F, 1.2482F));
		osso(p, "perna_dir1_2", "perna_dir1_2_r2", CubeListBuilder.create().texOffs(220, 780).addBox(-2.5F, 0.0F, -7.5F, 5.0F, 1.0F, 15.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-4.9194F, 4.3491F, 2.2722F, -1.4696F, 0.6774F, 1.2929F));
		osso(p, "perna_dir1_2", "perna_dir1_2_r3", CubeListBuilder.create().texOffs(802, 837).addBox(-2.5F, 0.0F, -6.0F, 5.0F, 1.0F, 12.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-4.6942F, 5.3133F, -0.1059F, 0.8691F, 1.5304F, -2.7187F));
		osso(p, "perna_dir1_2", "perna_dir1_2_r4", CubeListBuilder.create().texOffs(336, 780).addBox(-2.0F, 0.0F, -7.5F, 4.0F, 1.0F, 15.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-5.0908F, 4.272F, -2.3781F, 1.6389F, 0.5933F, -1.8934F));
	}

	private static void parte14(Map<String, PartDefinition> p) {
		osso(p, "perna_dir1_2", "perna_dir1_2_r5", CubeListBuilder.create().texOffs(432, 704).addBox(-2.5F, 0.0F, -9.5F, 5.0F, 1.0F, 19.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-5.7127F, 2.2665F, -2.2722F, 1.5322F, -0.6774F, -1.8487F));
		osso(p, "perna_dir1_2", "perna_dir1_2_r6", CubeListBuilder.create().texOffs(480, 704).addBox(-2.5F, 0.0F, -9.5F, 5.0F, 1.0F, 19.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-5.9379F, 1.3023F, 0.1059F, -0.7666F, -1.5304F, 0.4229F));
		osso(p, "perna_dir1_2", "perna_dir1_2_r7", CubeListBuilder.create().texOffs(892, 154).addBox(-3.5F, 0.0F, -24.5F, 7.0F, 1.0F, 49.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-24.8754F, 26.3553F, 2.7633F, -1.5933F, -0.4485F, 0.5813F));
		osso(p, "perna_dir1_2", "perna_dir1_2_r8", CubeListBuilder.create().texOffs(0, 205).addBox(-3.5F, 0.0F, -24.5F, 7.0F, 1.0F, 49.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-22.8023F, 27.7521F, 2.5732F, -1.5191F, 0.6F, 0.6056F));
		osso(p, "perna_dir1_2", "perna_dir1_2_r9", CubeListBuilder.create().texOffs(0, 255).addBox(-2.0F, 0.0F, -24.5F, 4.0F, 1.0F, 49.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-21.9268F, 28.3968F, 0.3099F, 1.3583F, 1.4926F, -2.82F));
		osso(p, "perna_dir1_2", "perna_dir1_2_r10", CubeListBuilder.create().texOffs(112, 205).addBox(-3.5F, 0.0F, -24.5F, 7.0F, 1.0F, 49.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-23.1246F, 27.6447F, -1.7633F, 1.5648F, 0.4485F, -2.5603F));
		osso(p, "perna_dir1_2", "perna_dir1_2_r11", CubeListBuilder.create().texOffs(228, 52).addBox(-3.5F, 0.0F, -25.0F, 7.0F, 1.0F, 50.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-25.1977F, 26.2479F, -1.5732F, 1.4907F, -0.6F, -2.536F));
		osso(p, "perna_dir1_2", "perna_dir1_2_r12", CubeListBuilder.create().texOffs(666, 103).addBox(-2.0F, 0.0F, -25.0F, 4.0F, 1.0F, 50.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-26.0732F, 25.6032F, 0.6901F, -1.386F, -1.4926F, 0.3216F));
		osso(p, "perna_dir1_2", "perna_dir1_3", CubeListBuilder.create(), PartPose.offset(-36.0F, 48.0F, 1.0F));
		osso(p, "perna_dir1_3", "perna_dir1_3_r1", CubeListBuilder.create().texOffs(0, 528).addBox(-2.0F, 0.0F, -15.0F, 4.0F, 1.0F, 30.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-7.3209F, 10.9026F, 2.2089F, -1.5344F, -0.4448F, 0.4885F));
		osso(p, "perna_dir1_3", "perna_dir1_3_r2", CubeListBuilder.create().texOffs(68, 528).addBox(-2.0F, 0.0F, -15.0F, 4.0F, 1.0F, 30.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-5.651F, 11.8292F, 2.0584F, -1.5549F, 0.6019F, 0.5264F));
		osso(p, "perna_dir1_3", "perna_dir1_3_r3", CubeListBuilder.create().texOffs(808, 528).addBox(-1.5F, 0.0F, -15.0F, 3.0F, 1.0F, 30.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-4.956F, 12.2768F, 0.3298F, 1.1402F, 1.4858F, -3.0304F));
		osso(p, "perna_dir1_3", "perna_dir1_3_r4", CubeListBuilder.create().texOffs(136, 528).addBox(-2.0F, 0.0F, -15.0F, 4.0F, 1.0F, 30.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-5.9309F, 11.7979F, -1.2482F, 1.5093F, 0.4448F, -2.6531F));
		osso(p, "perna_dir1_3", "perna_dir1_3_r5", CubeListBuilder.create().texOffs(204, 528).addBox(-2.0F, 0.0F, -15.0F, 4.0F, 1.0F, 30.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-7.6009F, 10.8713F, -1.0978F, 1.5298F, -0.6019F, -2.6152F));
		osso(p, "perna_dir1_3", "perna_dir1_3_r6", CubeListBuilder.create().texOffs(874, 528).addBox(-1.5F, 0.0F, -15.0F, 3.0F, 1.0F, 30.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-8.2959F, 10.4237F, 0.6308F, -1.1654F, -1.4858F, 0.1112F));
		osso(p, "perna_dir1_3", "perna_dir1_3_r7", CubeListBuilder.create().texOffs(702, 590).addBox(-2.0F, 0.0F, -11.5F, 4.0F, 1.0F, 23.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-18.8958F, 33.7537F, 2.477F, -1.6004F, -0.4432F, 0.4503F));
		osso(p, "perna_dir1_3", "perna_dir1_3_r8", CubeListBuilder.create().texOffs(756, 590).addBox(-2.0F, 0.0F, -11.5F, 4.0F, 1.0F, 23.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-17.9355F, 34.2454F, 2.3904F, -1.5496F, 0.6033F, 0.4984F));
		osso(p, "perna_dir1_3", "perna_dir1_3_r9", CubeListBuilder.create().texOffs(958, 614).addBox(-1.5F, 0.0F, -11.5F, 3.0F, 1.0F, 23.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-17.5398F, 34.4917F, 1.4134F, 1.0809F, 1.4807F, 3.1359F));
		osso(p, "perna_dir1_3", "perna_dir1_3_r10", CubeListBuilder.create().texOffs(810, 590).addBox(-2.0F, 0.0F, -11.5F, 4.0F, 1.0F, 23.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-18.1042F, 34.2463F, 0.523F, 1.4821F, 0.4432F, -2.6913F));
		osso(p, "perna_dir1_3", "perna_dir1_3_r11", CubeListBuilder.create().texOffs(864, 590).addBox(-2.0F, 0.0F, -11.5F, 4.0F, 1.0F, 23.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-19.0645F, 33.7546F, 0.6096F, 1.4315F, -0.6033F, -2.6432F));
		osso(p, "perna_dir1_3", "perna_dir1_3_r12", CubeListBuilder.create().texOffs(0, 638).addBox(-1.5F, 0.0F, -11.5F, 3.0F, 1.0F, 23.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-19.4602F, 33.5083F, 1.5866F, -1.1988F, -1.4807F, -0.0056F));
		osso(p, "pernas", "perna_dir2_giro", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, -2.9147F, 0.0F));
		osso(p, "perna_dir2_giro", "perna_dir2_1", CubeListBuilder.create(), PartPose.offset(-20.0F, 5.0F, 0.0F));
		osso(p, "perna_dir2_1", "perna_dir2_1_r1", CubeListBuilder.create().texOffs(528, 704).addBox(-2.5F, 0.0F, -9.5F, 5.0F, 1.0F, 19.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-5.8634F, -6.9747F, 3.225F, -1.5759F, -0.5236F, 2.2274F));
		osso(p, "perna_dir2_1", "perna_dir2_1_r2", CubeListBuilder.create().texOffs(576, 704).addBox(-2.5F, 0.0F, -9.5F, 5.0F, 1.0F, 19.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-8.1366F, -4.0253F, 3.225F, -1.5852F, 0.5236F, 2.2274F));
		osso(p, "perna_dir2_1", "perna_dir2_1_r3", CubeListBuilder.create().texOffs(624, 704).addBox(-2.5F, 0.0F, -9.5F, 5.0F, 1.0F, 19.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-9.2732F, -2.5506F, 0.0F, 2.4658F, 1.5708F, 0.0F));
		osso(p, "perna_dir2_1", "perna_dir2_1_r4", CubeListBuilder.create().texOffs(672, 704).addBox(-2.5F, 0.0F, -9.5F, 5.0F, 1.0F, 19.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-8.1366F, -4.0253F, -3.225F, 1.5564F, 0.5236F, -0.9142F));
		osso(p, "perna_dir2_1", "perna_dir2_1_r5", CubeListBuilder.create().texOffs(720, 704).addBox(-2.5F, 0.0F, -9.5F, 5.0F, 1.0F, 19.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-5.8634F, -6.9747F, -3.225F, 1.5657F, -0.5236F, -0.9142F));
		osso(p, "perna_dir2_1", "perna_dir2_1_r6", CubeListBuilder.create().texOffs(768, 704).addBox(-2.5F, 0.0F, -9.5F, 5.0F, 1.0F, 19.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-4.7268F, -8.4494F, 0.0F, 0.6562F, -1.5708F, 0.0F));
		osso(p, "perna_dir2_1", "perna_dir2_1_r7", CubeListBuilder.create().texOffs(522, 255).addBox(-4.5F, 0.0F, -21.0F, 9.0F, 1.0F, 42.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-29.3816F, -24.329F, 2.7F, -1.545F, -0.5274F, 2.1062F));
		osso(p, "perna_dir2_1", "perna_dir2_1_r8", CubeListBuilder.create().texOffs(300, 305).addBox(-4.5F, 0.0F, -20.5F, 9.0F, 1.0F, 41.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-30.9584F, -21.671F, 2.7F, -1.6494F, 0.5274F, 2.1062F));
		osso(p, "perna_dir2_1", "perna_dir2_1_r9", CubeListBuilder.create().texOffs(474, 347).addBox(-2.5F, 0.0F, -20.0F, 5.0F, 1.0F, 40.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-31.7469F, -20.342F, 0.0F, 2.4747F, 1.5708F, 0.0F));
		osso(p, "perna_dir2_1", "perna_dir2_1_r10", CubeListBuilder.create().texOffs(400, 305).addBox(-4.5F, 0.0F, -20.5F, 9.0F, 1.0F, 41.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-30.9584F, -21.671F, -2.7F, 1.4921F, 0.5274F, -1.0353F));
		osso(p, "perna_dir2_1", "perna_dir2_1_r11", CubeListBuilder.create().texOffs(624, 255).addBox(-4.5F, 0.0F, -21.0F, 9.0F, 1.0F, 42.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-29.3816F, -24.329F, -2.7F, 1.5965F, -0.5274F, -1.0353F));
		osso(p, "perna_dir2_1", "perna_dir2_1_r12", CubeListBuilder.create().texOffs(820, 255).addBox(-2.5F, 0.0F, -21.0F, 5.0F, 1.0F, 42.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-28.5931F, -25.658F, 0.0F, 0.611F, -1.5708F, 0.0F));
		osso(p, "perna_dir2_1", "perna_dir2_1_r13", CubeListBuilder.create().texOffs(42, 897).addBox(-1.0F, 0.0F, -2.5F, 2.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-17.3134F, -18.025F, 0.2666F, 1.037F, 0.7518F, 0.2101F));
		osso(p, "perna_dir2_1", "perna_dir2_1_r14", CubeListBuilder.create().texOffs(56, 897).addBox(-1.0F, 0.0F, -2.5F, 2.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-16.7919F, -17.7643F, 0.2666F, 1.037F, -0.7518F, 0.7172F));
		osso(p, "perna_dir2_1", "perna_dir2_1_r15", CubeListBuilder.create().texOffs(70, 897).addBox(-1.0F, 0.0F, -2.5F, 2.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-16.8595F, -17.6291F, 0.8297F, -1.3793F, -0.7518F, -2.9315F));
		osso(p, "perna_dir2_1", "perna_dir2_1_r16", CubeListBuilder.create().texOffs(84, 897).addBox(-1.0F, 0.0F, -2.5F, 2.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-17.381F, -17.8899F, 0.8297F, -1.3793F, 0.7518F, -2.4244F));
		osso(p, "perna_dir2_1", "perna_dir2_1_r17", CubeListBuilder.create().texOffs(98, 897).addBox(-1.0F, 0.0F, -2.5F, 2.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-23.381F, -22.4899F, -0.8297F, 1.7623F, 0.7518F, 0.7172F));
	}

	private static void parte15(Map<String, PartDefinition> p) {
		osso(p, "perna_dir2_1", "perna_dir2_1_r18", CubeListBuilder.create().texOffs(112, 897).addBox(-1.0F, 0.0F, -2.5F, 2.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-22.8595F, -22.2291F, -0.8297F, 1.7623F, -0.7518F, 0.2101F));
		osso(p, "perna_dir2_1", "perna_dir2_1_r19", CubeListBuilder.create().texOffs(126, 897).addBox(-1.0F, 0.0F, -2.5F, 2.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-22.7919F, -22.3643F, -0.2666F, -2.1046F, -0.7518F, -2.4244F));
		osso(p, "perna_dir2_1", "perna_dir2_1_r20", CubeListBuilder.create().texOffs(140, 897).addBox(-1.0F, 0.0F, -2.5F, 2.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-23.3134F, -22.625F, -0.2666F, -2.1046F, 0.7518F, -2.9315F));
		osso(p, "perna_dir2_1", "perna_dir2_1_r21", CubeListBuilder.create().texOffs(154, 897).addBox(-1.0F, 0.0F, -2.5F, 2.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-29.3134F, -27.225F, 0.2666F, 1.037F, 0.7518F, 0.2101F));
		osso(p, "perna_dir2_1", "perna_dir2_1_r22", CubeListBuilder.create().texOffs(168, 897).addBox(-1.0F, 0.0F, -2.5F, 2.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-28.7919F, -26.9643F, 0.2666F, 1.037F, -0.7518F, 0.7172F));
		osso(p, "perna_dir2_1", "perna_dir2_1_r23", CubeListBuilder.create().texOffs(182, 897).addBox(-1.0F, 0.0F, -2.5F, 2.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-28.8595F, -26.8291F, 0.8297F, -1.3793F, -0.7518F, -2.9315F));
		osso(p, "perna_dir2_1", "perna_dir2_1_r24", CubeListBuilder.create().texOffs(196, 897).addBox(-1.0F, 0.0F, -2.5F, 2.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-29.381F, -27.0899F, 0.8297F, -1.3793F, 0.7518F, -2.4244F));
		osso(p, "perna_dir2_1", "perna_dir2_1_r25", CubeListBuilder.create().texOffs(210, 897).addBox(-1.0F, 0.0F, -2.5F, 2.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-35.381F, -31.6899F, -0.8297F, 1.7623F, 0.7518F, 0.7172F));
		osso(p, "perna_dir2_1", "perna_dir2_1_r26", CubeListBuilder.create().texOffs(224, 897).addBox(-1.0F, 0.0F, -2.5F, 2.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-34.8595F, -31.4291F, -0.8297F, 1.7623F, -0.7518F, 0.2101F));
		osso(p, "perna_dir2_1", "perna_dir2_1_r27", CubeListBuilder.create().texOffs(238, 897).addBox(-1.0F, 0.0F, -2.5F, 2.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-34.7919F, -31.5643F, -0.2666F, -2.1046F, -0.7518F, -2.4244F));
		osso(p, "perna_dir2_1", "perna_dir2_1_r28", CubeListBuilder.create().texOffs(252, 897).addBox(-1.0F, 0.0F, -2.5F, 2.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-35.3134F, -31.825F, -0.2666F, -2.1046F, 0.7518F, -2.9315F));
		osso(p, "perna_dir2_1", "perna_dir2_2", CubeListBuilder.create(), PartPose.offset(-46.34F, -35.0F, 0.0F));
		osso(p, "perna_dir2_2", "perna_dir2_2_r1", CubeListBuilder.create().texOffs(520, 724).addBox(-2.0F, 0.0F, -9.5F, 4.0F, 1.0F, 19.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-5.9824F, 2.2706F, 2.3647F, -1.5713F, -0.5924F, 1.2515F));
		osso(p, "perna_dir2_2", "perna_dir2_2_r2", CubeListBuilder.create().texOffs(172, 763).addBox(-2.5F, 0.0F, -8.0F, 5.0F, 1.0F, 16.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-5.3367F, 4.3353F, 2.289F, -1.4925F, 0.6512F, 1.2843F));
		osso(p, "perna_dir2_2", "perna_dir2_2_r3", CubeListBuilder.create().texOffs(356, 796).addBox(-2.5F, 0.0F, -6.5F, 5.0F, 1.0F, 13.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-5.0775F, 5.3422F, -0.0757F, 0.7955F, 1.5413F, -2.7625F));
		osso(p, "perna_dir2_2", "perna_dir2_2_r4", CubeListBuilder.create().texOffs(420, 763).addBox(-2.0F, 0.0F, -8.0F, 4.0F, 1.0F, 16.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-5.4641F, 4.2845F, -2.3647F, 1.6271F, 0.5924F, -1.8901F));
		osso(p, "perna_dir2_2", "perna_dir2_2_r5", CubeListBuilder.create().texOffs(816, 704).addBox(-2.5F, 0.0F, -9.5F, 5.0F, 1.0F, 19.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-6.1098F, 2.2199F, -2.289F, 1.5473F, -0.6512F, -1.8573F));
		osso(p, "perna_dir2_2", "perna_dir2_2_r6", CubeListBuilder.create().texOffs(566, 724).addBox(-2.0F, 0.0F, -9.5F, 4.0F, 1.0F, 19.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-6.369F, 1.2129F, 0.0757F, -0.7113F, -1.5413F, 0.3791F));
		osso(p, "perna_dir2_2", "perna_dir2_2_r7", CubeListBuilder.create().texOffs(342, 52).addBox(-3.5F, 0.0F, -25.0F, 7.0F, 1.0F, 50.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-26.5742F, 26.3015F, 2.7398F, -1.5955F, -0.4697F, 0.6124F));
		osso(p, "perna_dir2_2", "perna_dir2_2_r8", CubeListBuilder.create().texOffs(456, 52).addBox(-3.5F, 0.0F, -25.0F, 7.0F, 1.0F, 50.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-24.5427F, 27.7638F, 2.6028F, -1.5199F, 0.5788F, 0.6361F));
		osso(p, "perna_dir2_2", "perna_dir2_2_r9", CubeListBuilder.create().texOffs(774, 103).addBox(-2.0F, 0.0F, -25.0F, 4.0F, 1.0F, 50.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-23.6485F, 28.4623F, 0.363F, 1.2701F, 1.5129F, -2.8791F));
		osso(p, "perna_dir2_2", "perna_dir2_2_r10", CubeListBuilder.create().texOffs(570, 52).addBox(-3.5F, 0.0F, -25.0F, 7.0F, 1.0F, 50.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-24.7858F, 27.6985F, -1.7398F, 1.5674F, 0.4697F, -2.5292F));
		osso(p, "perna_dir2_2", "perna_dir2_2_r11", CubeListBuilder.create().texOffs(684, 52).addBox(-3.5F, 0.0F, -25.0F, 7.0F, 1.0F, 50.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-26.8173F, 26.2362F, -1.6028F, 1.492F, -0.5788F, -2.5055F));
		osso(p, "perna_dir2_2", "perna_dir2_2_r12", CubeListBuilder.create().texOffs(110, 0).addBox(-2.0F, 0.0F, -25.5F, 4.0F, 1.0F, 51.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-27.7115F, 25.5377F, 0.637F, -1.2973F, -1.5129F, 0.2625F));
		osso(p, "perna_dir2_2", "perna_dir2_3", CubeListBuilder.create(), PartPose.offset(-38.52F, 48.0F, 1.0F));
		osso(p, "perna_dir2_3", "perna_dir2_3_r1", CubeListBuilder.create().texOffs(350, 464).addBox(-2.0F, 0.0F, -15.5F, 4.0F, 1.0F, 31.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-7.8107F, 10.8767F, 2.1913F, -1.5337F, -0.466F, 0.517F));
		osso(p, "perna_dir2_3", "perna_dir2_3_r2", CubeListBuilder.create().texOffs(420, 464).addBox(-2.0F, 0.0F, -15.5F, 4.0F, 1.0F, 31.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-6.1653F, 11.8517F, 2.0815F, -1.556F, 0.5807F, 0.5541F));
		osso(p, "perna_dir2_3", "perna_dir2_3_r3", CubeListBuilder.create().texOffs(204, 496).addBox(-1.5F, 0.0F, -15.5F, 3.0F, 1.0F, 31.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-5.4514F, 12.3366F, 0.3708F, 1.0227F, 1.5052F, -3.1186F));
		osso(p, "perna_dir2_3", "perna_dir2_3_r4", CubeListBuilder.create().texOffs(490, 464).addBox(-2.0F, 0.0F, -15.5F, 4.0F, 1.0F, 31.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-6.3828F, 11.8466F, -1.23F, 1.509F, 0.466F, -2.6246F));
		osso(p, "perna_dir2_3", "perna_dir2_3_r5", CubeListBuilder.create().texOffs(560, 464).addBox(-2.0F, 0.0F, -15.5F, 4.0F, 1.0F, 31.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-8.0282F, 10.8717F, -1.1202F, 1.5313F, -0.5807F, -2.5875F));
		osso(p, "perna_dir2_3", "perna_dir2_3_r6", CubeListBuilder.create().texOffs(272, 496).addBox(-1.5F, 0.0F, -15.5F, 3.0F, 1.0F, 31.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-8.7421F, 10.3867F, 0.5905F, -1.0475F, -1.5052F, 0.023F));
		osso(p, "perna_dir2_3", "perna_dir2_3_r7", CubeListBuilder.create().texOffs(918, 590).addBox(-2.0F, 0.0F, -11.5F, 4.0F, 1.0F, 23.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-20.2024F, 33.7338F, 2.4669F, -1.6016F, -0.4644F, 0.4773F));
		osso(p, "perna_dir2_3", "perna_dir2_3_r8", CubeListBuilder.create().texOffs(0, 614).addBox(-2.0F, 0.0F, -11.5F, 4.0F, 1.0F, 23.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-19.2543F, 34.2519F, 2.4032F, -1.55F, 0.5821F, 0.5246F));
		osso(p, "perna_dir2_3", "perna_dir2_3_r9", CubeListBuilder.create().texOffs(52, 638).addBox(-1.5F, 0.0F, -11.5F, 3.0F, 1.0F, 23.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-18.847F, 34.5181F, 1.4363F, 0.9548F, 1.4992F, 3.0345F));
		osso(p, "perna_dir2_3", "perna_dir2_3_r10", CubeListBuilder.create().texOffs(54, 614).addBox(-2.0F, 0.0F, -11.5F, 4.0F, 1.0F, 23.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-19.3876F, 34.2662F, 0.5331F, 1.4848F, 0.4644F, -2.6643F));
		osso(p, "perna_dir2_3", "perna_dir2_3_r11", CubeListBuilder.create().texOffs(108, 614).addBox(-2.0F, 0.0F, -11.5F, 4.0F, 1.0F, 23.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-20.3357F, 33.7481F, 0.5968F, 1.4333F, -0.5821F, -2.617F));
		osso(p, "perna_dir2_3", "perna_dir2_3_r12", CubeListBuilder.create().texOffs(104, 638).addBox(-1.5F, 0.0F, -11.5F, 3.0F, 1.0F, 23.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-20.743F, 33.4819F, 1.5637F, -1.0713F, -1.4992F, -0.1071F));
		osso(p, "pernas", "perna_dir3_giro", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, -3.3336F, 0.0F));
		osso(p, "perna_dir3_giro", "perna_dir3_1", CubeListBuilder.create(), PartPose.offset(-20.0F, 5.0F, 0.0F));
		osso(p, "perna_dir3_1", "perna_dir3_1_r1", CubeListBuilder.create().texOffs(864, 704).addBox(-2.5F, 0.0F, -9.5F, 5.0F, 1.0F, 19.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-5.8539F, -6.9674F, 3.225F, -1.5791F, -0.5236F, 2.2338F));
	}

	private static void parte16(Map<String, PartDefinition> p) {
		osso(p, "perna_dir3_1", "perna_dir3_1_r2", CubeListBuilder.create().texOffs(912, 704).addBox(-2.5F, 0.0F, -9.5F, 5.0F, 1.0F, 19.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-8.1461F, -4.0326F, 3.225F, -1.582F, 0.5236F, 2.2338F));
		osso(p, "perna_dir3_1", "perna_dir3_1_r3", CubeListBuilder.create().texOffs(960, 704).addBox(-2.5F, 0.0F, -9.5F, 5.0F, 1.0F, 19.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-9.2921F, -2.5651F, 0.0F, 2.4659F, 1.5708F, 0.0F));
		osso(p, "perna_dir3_1", "perna_dir3_1_r4", CubeListBuilder.create().texOffs(0, 724).addBox(-2.5F, 0.0F, -9.5F, 5.0F, 1.0F, 19.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-8.1461F, -4.0326F, -3.225F, 1.5596F, 0.5236F, -0.9078F));
		osso(p, "perna_dir3_1", "perna_dir3_1_r5", CubeListBuilder.create().texOffs(48, 724).addBox(-2.5F, 0.0F, -9.5F, 5.0F, 1.0F, 19.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-5.8539F, -6.9674F, -3.225F, 1.5625F, -0.5236F, -0.9078F));
		osso(p, "perna_dir3_1", "perna_dir3_1_r6", CubeListBuilder.create().texOffs(96, 724).addBox(-2.5F, 0.0F, -9.5F, 5.0F, 1.0F, 19.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-4.7079F, -8.4349F, 0.0F, 0.6562F, -1.5708F, 0.0F));
		osso(p, "perna_dir3_1", "perna_dir3_1_r7", CubeListBuilder.create().texOffs(500, 305).addBox(-4.5F, 0.0F, -20.5F, 9.0F, 1.0F, 41.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-28.7451F, -24.3189F, 2.7F, -1.5425F, -0.5274F, 2.1187F));
		osso(p, "perna_dir3_1", "perna_dir3_1_r8", CubeListBuilder.create().texOffs(98, 347).addBox(-4.5F, 0.0F, -20.0F, 9.0F, 1.0F, 40.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-30.3549F, -21.6811F, 2.7F, -1.6534F, 0.5274F, 2.1187F));
		osso(p, "perna_dir3_1", "perna_dir3_1_r9", CubeListBuilder.create().texOffs(564, 347).addBox(-2.5F, 0.0F, -20.0F, 5.0F, 1.0F, 40.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-31.1597F, -20.3621F, 0.0F, 2.455F, 1.5708F, 0.0F));
		osso(p, "perna_dir3_1", "perna_dir3_1_r10", CubeListBuilder.create().texOffs(196, 347).addBox(-4.5F, 0.0F, -20.0F, 9.0F, 1.0F, 40.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-30.3549F, -21.6811F, -2.7F, 1.4882F, 0.5274F, -1.0229F));
		osso(p, "perna_dir3_1", "perna_dir3_1_r11", CubeListBuilder.create().texOffs(600, 305).addBox(-4.5F, 0.0F, -20.5F, 9.0F, 1.0F, 41.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-28.7451F, -24.3189F, -2.7F, 1.5991F, -0.5274F, -1.0229F));
		osso(p, "perna_dir3_1", "perna_dir3_1_r12", CubeListBuilder.create().texOffs(792, 305).addBox(-2.5F, 0.0F, -20.5F, 5.0F, 1.0F, 41.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-27.9403F, -25.6379F, 0.0F, 0.629F, -1.5708F, 0.0F));
		osso(p, "perna_dir3_1", "perna_dir3_1_r13", CubeListBuilder.create().texOffs(266, 897).addBox(-1.0F, 0.0F, -2.5F, 2.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-17.3134F, -18.025F, 0.2666F, 1.037F, 0.7518F, 0.2101F));
		osso(p, "perna_dir3_1", "perna_dir3_1_r14", CubeListBuilder.create().texOffs(280, 897).addBox(-1.0F, 0.0F, -2.5F, 2.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-16.7919F, -17.7643F, 0.2666F, 1.037F, -0.7518F, 0.7172F));
		osso(p, "perna_dir3_1", "perna_dir3_1_r15", CubeListBuilder.create().texOffs(294, 897).addBox(-1.0F, 0.0F, -2.5F, 2.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-16.8595F, -17.6291F, 0.8297F, -1.3793F, -0.7518F, -2.9315F));
		osso(p, "perna_dir3_1", "perna_dir3_1_r16", CubeListBuilder.create().texOffs(308, 897).addBox(-1.0F, 0.0F, -2.5F, 2.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-17.381F, -17.8899F, 0.8297F, -1.3793F, 0.7518F, -2.4244F));
		osso(p, "perna_dir3_1", "perna_dir3_1_r17", CubeListBuilder.create().texOffs(322, 897).addBox(-1.0F, 0.0F, -2.5F, 2.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-23.381F, -22.4899F, -0.8297F, 1.7623F, 0.7518F, 0.7172F));
		osso(p, "perna_dir3_1", "perna_dir3_1_r18", CubeListBuilder.create().texOffs(336, 897).addBox(-1.0F, 0.0F, -2.5F, 2.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-22.8595F, -22.2291F, -0.8297F, 1.7623F, -0.7518F, 0.2101F));
		osso(p, "perna_dir3_1", "perna_dir3_1_r19", CubeListBuilder.create().texOffs(350, 897).addBox(-1.0F, 0.0F, -2.5F, 2.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-22.7919F, -22.3643F, -0.2666F, -2.1046F, -0.7518F, -2.4244F));
		osso(p, "perna_dir3_1", "perna_dir3_1_r20", CubeListBuilder.create().texOffs(364, 897).addBox(-1.0F, 0.0F, -2.5F, 2.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-23.3134F, -22.625F, -0.2666F, -2.1046F, 0.7518F, -2.9315F));
		osso(p, "perna_dir3_1", "perna_dir3_1_r21", CubeListBuilder.create().texOffs(378, 897).addBox(-1.0F, 0.0F, -2.5F, 2.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-29.3134F, -27.225F, 0.2666F, 1.037F, 0.7518F, 0.2101F));
		osso(p, "perna_dir3_1", "perna_dir3_1_r22", CubeListBuilder.create().texOffs(392, 897).addBox(-1.0F, 0.0F, -2.5F, 2.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-28.7919F, -26.9643F, 0.2666F, 1.037F, -0.7518F, 0.7172F));
		osso(p, "perna_dir3_1", "perna_dir3_1_r23", CubeListBuilder.create().texOffs(406, 897).addBox(-1.0F, 0.0F, -2.5F, 2.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-28.8595F, -26.8291F, 0.8297F, -1.3793F, -0.7518F, -2.9315F));
		osso(p, "perna_dir3_1", "perna_dir3_1_r24", CubeListBuilder.create().texOffs(420, 897).addBox(-1.0F, 0.0F, -2.5F, 2.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-29.381F, -27.0899F, 0.8297F, -1.3793F, 0.7518F, -2.4244F));
		osso(p, "perna_dir3_1", "perna_dir3_1_r25", CubeListBuilder.create().texOffs(434, 897).addBox(-1.0F, 0.0F, -2.5F, 2.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-35.381F, -31.6899F, -0.8297F, 1.7623F, 0.7518F, 0.7172F));
		osso(p, "perna_dir3_1", "perna_dir3_1_r26", CubeListBuilder.create().texOffs(448, 897).addBox(-1.0F, 0.0F, -2.5F, 2.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-34.8595F, -31.4291F, -0.8297F, 1.7623F, -0.7518F, 0.2101F));
		osso(p, "perna_dir3_1", "perna_dir3_1_r27", CubeListBuilder.create().texOffs(462, 897).addBox(-1.0F, 0.0F, -2.5F, 2.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-34.7919F, -31.5643F, -0.2666F, -2.1046F, -0.7518F, -2.4244F));
		osso(p, "perna_dir3_1", "perna_dir3_1_r28", CubeListBuilder.create().texOffs(476, 897).addBox(-1.0F, 0.0F, -2.5F, 2.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-35.3134F, -31.825F, -0.2666F, -2.1046F, 0.7518F, -2.9315F));
		osso(p, "perna_dir3_1", "perna_dir3_2", CubeListBuilder.create(), PartPose.offset(-45.1F, -35.0F, 0.0F));
		osso(p, "perna_dir3_2", "perna_dir3_2_r1", CubeListBuilder.create().texOffs(612, 724).addBox(-2.0F, 0.0F, -9.5F, 4.0F, 1.0F, 19.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-5.858F, 2.2895F, 2.3677F, -1.5729F, -0.5932F, 1.2506F));
		osso(p, "perna_dir3_2", "perna_dir3_2_r2", CubeListBuilder.create().texOffs(214, 763).addBox(-2.5F, 0.0F, -8.0F, 5.0F, 1.0F, 16.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-5.218F, 4.3382F, 2.2854F, -1.4869F, 0.6576F, 1.286F));
		osso(p, "perna_dir3_2", "perna_dir3_2_r3", CubeListBuilder.create().texOffs(392, 796).addBox(-2.5F, 0.0F, -6.5F, 5.0F, 1.0F, 13.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-4.9665F, 5.3344F, -0.0823F, 0.815F, 1.539F, -2.7509F));
		osso(p, "perna_dir3_2", "perna_dir3_2_r4", CubeListBuilder.create().texOffs(460, 763).addBox(-2.0F, 0.0F, -8.0F, 4.0F, 1.0F, 16.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-5.355F, 4.2818F, -2.3677F, 1.6304F, 0.5932F, -1.891F));
		osso(p, "perna_dir3_2", "perna_dir3_2_r5", CubeListBuilder.create().texOffs(144, 724).addBox(-2.5F, 0.0F, -9.5F, 5.0F, 1.0F, 19.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-5.9951F, 2.233F, -2.2854F, 1.5436F, -0.6576F, -1.8556F));
		osso(p, "perna_dir3_2", "perna_dir3_2_r6", CubeListBuilder.create().texOffs(658, 724).addBox(-2.0F, 0.0F, -9.5F, 4.0F, 1.0F, 19.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-6.2466F, 1.2369F, 0.0823F, -0.7262F, -1.539F, 0.3907F));
		osso(p, "perna_dir3_2", "perna_dir3_2_r7", CubeListBuilder.create().texOffs(798, 52).addBox(-3.5F, 0.0F, -25.0F, 7.0F, 1.0F, 50.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-26.0916F, 26.3151F, 2.745F, -1.5949F, -0.4651F, 0.6036F));
		osso(p, "perna_dir3_2", "perna_dir3_2_r8", CubeListBuilder.create().texOffs(0, 103).addBox(-3.5F, 0.0F, -25.0F, 7.0F, 1.0F, 50.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-24.0479F, 27.7592F, 2.5964F, -1.5198F, 0.5834F, 0.6275F));
		osso(p, "perna_dir3_2", "perna_dir3_2_r9", CubeListBuilder.create().texOffs(882, 103).addBox(-2.0F, 0.0F, -25.0F, 4.0F, 1.0F, 50.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-23.1563F, 28.4441F, 0.3514F, 1.2939F, 1.5085F, -2.8635F));
		osso(p, "perna_dir3_2", "perna_dir3_2_r10", CubeListBuilder.create().texOffs(114, 103).addBox(-3.5F, 0.0F, -25.0F, 7.0F, 1.0F, 50.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-24.3084F, 27.6849F, -1.745F, 1.5668F, 0.4651F, -2.538F));
		osso(p, "perna_dir3_2", "perna_dir3_2_r11", CubeListBuilder.create().texOffs(228, 103).addBox(-3.5F, 0.0F, -25.0F, 7.0F, 1.0F, 50.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-26.3521F, 26.2408F, -1.5964F, 1.4917F, -0.5834F, -2.5141F));
		osso(p, "perna_dir3_2", "perna_dir3_2_r12", CubeListBuilder.create().texOffs(0, 154).addBox(-2.0F, 0.0F, -25.0F, 4.0F, 1.0F, 50.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-27.2437F, 25.5559F, 0.6486F, -1.3213F, -1.5085F, 0.2781F));
	}

	private static void parte17(Map<String, PartDefinition> p) {
		osso(p, "perna_dir3_2", "perna_dir3_3", CubeListBuilder.create(), PartPose.offset(-37.8F, 48.0F, 1.0F));
		osso(p, "perna_dir3_3", "perna_dir3_3_r1", CubeListBuilder.create().texOffs(630, 464).addBox(-2.0F, 0.0F, -15.5F, 4.0F, 1.0F, 31.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-7.6729F, 10.8829F, 2.1952F, -1.5338F, -0.4614F, 0.5089F));
		osso(p, "perna_dir3_3", "perna_dir3_3_r2", CubeListBuilder.create().texOffs(700, 464).addBox(-2.0F, 0.0F, -15.5F, 4.0F, 1.0F, 31.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-6.0202F, 11.8444F, 2.0765F, -1.5557F, 0.5854F, 0.5462F));
		osso(p, "perna_dir3_3", "perna_dir3_3_r3", CubeListBuilder.create().texOffs(340, 496).addBox(-1.5F, 0.0F, -15.5F, 3.0F, 1.0F, 31.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-5.3094F, 12.3198F, 0.3618F, 1.0535F, 1.501F, -3.096F));
		osso(p, "perna_dir3_3", "perna_dir3_3_r4", CubeListBuilder.create().texOffs(770, 464).addBox(-2.0F, 0.0F, -15.5F, 4.0F, 1.0F, 31.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-6.2513F, 11.8338F, -1.2341F, 1.509F, 0.4614F, -2.6327F));
		osso(p, "perna_dir3_3", "perna_dir3_3_r5", CubeListBuilder.create().texOffs(840, 464).addBox(-2.0F, 0.0F, -15.5F, 4.0F, 1.0F, 31.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-7.904F, 10.8724F, -1.1153F, 1.5309F, -0.5854F, -2.5954F));
		osso(p, "perna_dir3_3", "perna_dir3_3_r6", CubeListBuilder.create().texOffs(408, 496).addBox(-1.5F, 0.0F, -15.5F, 3.0F, 1.0F, 31.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-8.6148F, 10.397F, 0.5993F, -1.0784F, -1.501F, 0.0456F));
		osso(p, "perna_dir3_3", "perna_dir3_3_r7", CubeListBuilder.create().texOffs(162, 614).addBox(-2.0F, 0.0F, -11.5F, 4.0F, 1.0F, 23.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-19.8304F, 33.7389F, 2.4692F, -1.6013F, -0.4597F, 0.4696F));
		osso(p, "perna_dir3_3", "perna_dir3_3_r8", CubeListBuilder.create().texOffs(216, 614).addBox(-2.0F, 0.0F, -11.5F, 4.0F, 1.0F, 23.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-18.8787F, 34.2495F, 2.4005F, -1.55F, 0.5867F, 0.5171F));
		osso(p, "perna_dir3_3", "perna_dir3_3_r9", CubeListBuilder.create().texOffs(156, 638).addBox(-1.5F, 0.0F, -11.5F, 3.0F, 1.0F, 23.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-18.4733F, 34.5106F, 1.4313F, 0.9872F, 1.4953F, 3.0598F));
		osso(p, "perna_dir3_3", "perna_dir3_3_r10", CubeListBuilder.create().texOffs(270, 614).addBox(-2.0F, 0.0F, -11.5F, 4.0F, 1.0F, 23.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-19.0196F, 34.2611F, 0.5308F, 1.484F, 0.4597F, -2.672F));
		osso(p, "perna_dir3_3", "perna_dir3_3_r11", CubeListBuilder.create().texOffs(324, 614).addBox(-2.0F, 0.0F, -11.5F, 4.0F, 1.0F, 23.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-19.9713F, 33.7505F, 0.5995F, 1.4328F, -0.5867F, -2.6245F));
		osso(p, "perna_dir3_3", "perna_dir3_3_r12", CubeListBuilder.create().texOffs(208, 638).addBox(-1.5F, 0.0F, -11.5F, 3.0F, 1.0F, 23.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-20.3767F, 33.4894F, 1.5687F, -1.1041F, -1.4953F, -0.0818F));
		osso(p, "pernas", "perna_dir4_giro", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, -3.7525F, 0.0F));
		osso(p, "perna_dir4_giro", "perna_dir4_1", CubeListBuilder.create(), PartPose.offset(-20.0F, 5.0F, 0.0F));
		osso(p, "perna_dir4_1", "perna_dir4_1_r1", CubeListBuilder.create().texOffs(200, 684).addBox(-3.0F, 0.0F, -9.5F, 6.0F, 1.0F, 19.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-5.8032F, -6.9251F, 3.225F, -1.597F, -0.5238F, 2.2693F));
		osso(p, "perna_dir4_1", "perna_dir4_1_r2", CubeListBuilder.create().texOffs(250, 684).addBox(-3.0F, 0.0F, -9.5F, 6.0F, 1.0F, 19.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-8.1968F, -4.0749F, 3.225F, -1.5643F, 0.5238F, 2.2693F));
		osso(p, "perna_dir4_1", "perna_dir4_1_r3", CubeListBuilder.create().texOffs(192, 724).addBox(-2.5F, 0.0F, -9.5F, 5.0F, 1.0F, 19.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-9.3935F, -2.6499F, 0.0F, 2.4656F, 1.5708F, 0.0F));
		osso(p, "perna_dir4_1", "perna_dir4_1_r4", CubeListBuilder.create().texOffs(300, 684).addBox(-3.0F, 0.0F, -9.5F, 6.0F, 1.0F, 19.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-8.1968F, -4.0749F, -3.225F, 1.5773F, 0.5238F, -0.8723F));
		osso(p, "perna_dir4_1", "perna_dir4_1_r5", CubeListBuilder.create().texOffs(350, 684).addBox(-3.0F, 0.0F, -9.5F, 6.0F, 1.0F, 19.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-5.8032F, -6.9251F, -3.225F, 1.5446F, -0.5238F, -0.8723F));
		osso(p, "perna_dir4_1", "perna_dir4_1_r6", CubeListBuilder.create().texOffs(936, 724).addBox(-2.5F, 0.0F, -9.0F, 5.0F, 1.0F, 18.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-4.6065F, -8.3501F, 0.0F, 0.6556F, -1.5708F, 0.0F));
		osso(p, "perna_dir4_1", "perna_dir4_1_r7", CubeListBuilder.create().texOffs(904, 388).addBox(-4.5F, 0.0F, -18.0F, 9.0F, 1.0F, 36.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-25.5532F, -24.2579F, 2.7F, -1.5269F, -0.5275F, 2.1901F));
		osso(p, "perna_dir4_1", "perna_dir4_1_r8", CubeListBuilder.create().texOffs(430, 427).addBox(-4.5F, 0.0F, -17.5F, 9.0F, 1.0F, 35.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-27.3468F, -21.7421F, 2.7F, -1.677F, 0.5275F, 2.1901F));
		osso(p, "perna_dir4_1", "perna_dir4_1_r9", CubeListBuilder.create().texOffs(686, 427).addBox(-2.5F, 0.0F, -17.5F, 5.0F, 1.0F, 35.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-28.2435F, -20.4842F, 0.0F, 2.3405F, 1.5708F, 0.0F));
		osso(p, "perna_dir4_1", "perna_dir4_1_r10", CubeListBuilder.create().texOffs(518, 427).addBox(-4.5F, 0.0F, -17.5F, 9.0F, 1.0F, 35.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-27.3468F, -21.7421F, -2.7F, 1.4646F, 0.5275F, -0.9515F));
		osso(p, "perna_dir4_1", "perna_dir4_1_r11", CubeListBuilder.create().texOffs(0, 427).addBox(-4.5F, 0.0F, -18.0F, 9.0F, 1.0F, 36.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-25.5532F, -24.2579F, -2.7F, 1.6147F, -0.5275F, -0.9515F));
		osso(p, "perna_dir4_1", "perna_dir4_1_r12", CubeListBuilder.create().texOffs(172, 427).addBox(-2.5F, 0.0F, -18.0F, 5.0F, 1.0F, 36.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-24.6565F, -25.5158F, 0.0F, 0.7341F, -1.5708F, 0.0F));
		osso(p, "perna_dir4_1", "perna_dir4_1_r13", CubeListBuilder.create().texOffs(490, 897).addBox(-1.0F, 0.0F, -2.5F, 2.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-17.3134F, -18.025F, 0.2666F, 1.037F, 0.7518F, 0.2101F));
		osso(p, "perna_dir4_1", "perna_dir4_1_r14", CubeListBuilder.create().texOffs(504, 897).addBox(-1.0F, 0.0F, -2.5F, 2.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-16.7919F, -17.7643F, 0.2666F, 1.037F, -0.7518F, 0.7172F));
		osso(p, "perna_dir4_1", "perna_dir4_1_r15", CubeListBuilder.create().texOffs(518, 897).addBox(-1.0F, 0.0F, -2.5F, 2.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-16.8595F, -17.6291F, 0.8297F, -1.3793F, -0.7518F, -2.9315F));
		osso(p, "perna_dir4_1", "perna_dir4_1_r16", CubeListBuilder.create().texOffs(532, 897).addBox(-1.0F, 0.0F, -2.5F, 2.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-17.381F, -17.8899F, 0.8297F, -1.3793F, 0.7518F, -2.4244F));
		osso(p, "perna_dir4_1", "perna_dir4_1_r17", CubeListBuilder.create().texOffs(546, 897).addBox(-1.0F, 0.0F, -2.5F, 2.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-23.381F, -22.4899F, -0.8297F, 1.7623F, 0.7518F, 0.7172F));
		osso(p, "perna_dir4_1", "perna_dir4_1_r18", CubeListBuilder.create().texOffs(560, 897).addBox(-1.0F, 0.0F, -2.5F, 2.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-22.8595F, -22.2291F, -0.8297F, 1.7623F, -0.7518F, 0.2101F));
		osso(p, "perna_dir4_1", "perna_dir4_1_r19", CubeListBuilder.create().texOffs(574, 897).addBox(-1.0F, 0.0F, -2.5F, 2.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-22.7919F, -22.3643F, -0.2666F, -2.1046F, -0.7518F, -2.4244F));
		osso(p, "perna_dir4_1", "perna_dir4_1_r20", CubeListBuilder.create().texOffs(588, 897).addBox(-1.0F, 0.0F, -2.5F, 2.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-23.3134F, -22.625F, -0.2666F, -2.1046F, 0.7518F, -2.9315F));
		osso(p, "perna_dir4_1", "perna_dir4_1_r21", CubeListBuilder.create().texOffs(602, 897).addBox(-1.0F, 0.0F, -2.5F, 2.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-29.3134F, -27.225F, 0.2666F, 1.037F, 0.7518F, 0.2101F));
		osso(p, "perna_dir4_1", "perna_dir4_1_r22", CubeListBuilder.create().texOffs(616, 897).addBox(-1.0F, 0.0F, -2.5F, 2.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-28.7919F, -26.9643F, 0.2666F, 1.037F, -0.7518F, 0.7172F));
		osso(p, "perna_dir4_1", "perna_dir4_1_r23", CubeListBuilder.create().texOffs(630, 897).addBox(-1.0F, 0.0F, -2.5F, 2.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-28.8595F, -26.8291F, 0.8297F, -1.3793F, -0.7518F, -2.9315F));
		osso(p, "perna_dir4_1", "perna_dir4_1_r24", CubeListBuilder.create().texOffs(644, 897).addBox(-1.0F, 0.0F, -2.5F, 2.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-29.381F, -27.0899F, 0.8297F, -1.3793F, 0.7518F, -2.4244F));
		osso(p, "perna_dir4_1", "perna_dir4_1_r25", CubeListBuilder.create().texOffs(658, 897).addBox(-1.0F, 0.0F, -2.5F, 2.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-35.381F, -31.6899F, -0.8297F, 1.7623F, 0.7518F, 0.7172F));
	}

	private static void parte18(Map<String, PartDefinition> p) {
		osso(p, "perna_dir4_1", "perna_dir4_1_r26", CubeListBuilder.create().texOffs(672, 897).addBox(-1.0F, 0.0F, -2.5F, 2.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-34.8595F, -31.4291F, -0.8297F, 1.7623F, -0.7518F, 0.2101F));
		osso(p, "perna_dir4_1", "perna_dir4_1_r27", CubeListBuilder.create().texOffs(686, 897).addBox(-1.0F, 0.0F, -2.5F, 2.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-34.7919F, -31.5643F, -0.2666F, -2.1046F, -0.7518F, -2.4244F));
		osso(p, "perna_dir4_1", "perna_dir4_1_r28", CubeListBuilder.create().texOffs(700, 897).addBox(-1.0F, 0.0F, -2.5F, 2.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-35.3134F, -31.825F, -0.2666F, -2.1046F, 0.7518F, -2.9315F));
		osso(p, "perna_dir4_1", "perna_dir4_2", CubeListBuilder.create(), PartPose.offset(-38.9F, -35.0F, 0.0F));
		osso(p, "perna_dir4_2", "perna_dir4_2_r1", CubeListBuilder.create().texOffs(0, 744).addBox(-2.5F, 0.0F, -9.0F, 5.0F, 1.0F, 18.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-5.2077F, 2.4141F, 2.397F, -1.5796F, -0.5858F, 1.2445F));
		osso(p, "perna_dir4_2", "perna_dir4_2_r2", CubeListBuilder.create().texOffs(542, 780).addBox(-2.5F, 0.0F, -7.0F, 5.0F, 1.0F, 14.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-4.6117F, 4.3696F, 2.2464F, -1.4438F, 0.7077F, 1.3072F));
		osso(p, "perna_dir4_2", "perna_dir4_2_r3", CubeListBuilder.create().texOffs(992, 810).addBox(-2.5F, 0.0F, -5.5F, 5.0F, 1.0F, 11.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-4.4321F, 5.2887F, -0.1506F, 0.9323F, 1.514F, -2.6813F));
		osso(p, "perna_dir4_2", "perna_dir4_2_r4", CubeListBuilder.create().texOffs(374, 780).addBox(-2.0F, 0.0F, -7.5F, 4.0F, 1.0F, 15.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-4.8484F, 4.2523F, -2.397F, 1.647F, 0.5858F, -1.8971F));
		osso(p, "perna_dir4_2", "perna_dir4_2_r5", CubeListBuilder.create().texOffs(46, 744).addBox(-2.5F, 0.0F, -9.0F, 5.0F, 1.0F, 18.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-5.4444F, 2.2967F, -2.2464F, 1.5147F, -0.7077F, -1.8344F));
		osso(p, "perna_dir4_2", "perna_dir4_2_r6", CubeListBuilder.create().texOffs(92, 744).addBox(-2.5F, 0.0F, -9.0F, 5.0F, 1.0F, 18.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-5.6241F, 1.3776F, 0.1506F, -0.8123F, -1.514F, 0.4603F));
		osso(p, "perna_dir4_2", "perna_dir4_2_r7", CubeListBuilder.create().texOffs(224, 205).addBox(-3.5F, 0.0F, -24.5F, 7.0F, 1.0F, 49.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-23.6291F, 26.4132F, 2.7964F, -1.5909F, -0.4169F, 0.5586F));
		osso(p, "perna_dir4_2", "perna_dir4_2_r8", CubeListBuilder.create().texOffs(336, 205).addBox(-3.5F, 0.0F, -24.5F, 7.0F, 1.0F, 49.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-21.5308F, 27.759F, 2.5276F, -1.5174F, 0.6314F, 0.5835F));
		osso(p, "perna_dir4_2", "perna_dir4_2_r9", CubeListBuilder.create().texOffs(212, 255).addBox(-2.5F, 0.0F, -24.0F, 5.0F, 1.0F, 48.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-20.7017F, 28.3458F, 0.2312F, 1.4307F, 1.4619F, -2.7687F));
		osso(p, "perna_dir4_2", "perna_dir4_2_r10", CubeListBuilder.create().texOffs(448, 205).addBox(-3.5F, 0.0F, -24.5F, 7.0F, 1.0F, 49.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-21.9709F, 27.5868F, -1.7964F, 1.562F, 0.4169F, -2.583F));
		osso(p, "perna_dir4_2", "perna_dir4_2_r11", CubeListBuilder.create().texOffs(560, 205).addBox(-3.5F, 0.0F, -24.5F, 7.0F, 1.0F, 49.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-24.0692F, 26.241F, -1.5276F, 1.4887F, -0.6314F, -2.5581F));
		osso(p, "perna_dir4_2", "perna_dir4_2_r12", CubeListBuilder.create().texOffs(780, 205).addBox(-2.5F, 0.0F, -24.5F, 5.0F, 1.0F, 49.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-24.8983F, 25.6542F, 0.7688F, -1.4588F, -1.4619F, 0.3729F));
		osso(p, "perna_dir4_2", "perna_dir4_3", CubeListBuilder.create(), PartPose.offset(-34.2F, 48.0F, 1.0F));
		osso(p, "perna_dir4_3", "perna_dir4_3_r1", CubeListBuilder.create().texOffs(272, 528).addBox(-2.0F, 0.0F, -15.0F, 4.0F, 1.0F, 30.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-6.9452F, 10.9337F, 2.2338F, -1.5355F, -0.4132F, 0.4682F));
		osso(p, "perna_dir4_3", "perna_dir4_3_r2", CubeListBuilder.create().texOffs(340, 528).addBox(-2.0F, 0.0F, -15.0F, 4.0F, 1.0F, 30.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-5.2618F, 11.8236F, 2.0231F, -1.554F, 0.6335F, 0.5068F));
		osso(p, "perna_dir4_3", "perna_dir4_3_r3", CubeListBuilder.create().texOffs(940, 528).addBox(-1.5F, 0.0F, -15.0F, 3.0F, 1.0F, 30.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-4.6068F, 12.2321F, 0.2694F, 1.2431F, 1.4559F, -2.9488F));
		osso(p, "perna_dir4_3", "perna_dir4_3_r4", CubeListBuilder.create().texOffs(408, 528).addBox(-2.0F, 0.0F, -15.0F, 4.0F, 1.0F, 30.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-5.6352F, 11.7507F, -1.2736F, 1.5101F, 0.4132F, -2.6734F));
		osso(p, "perna_dir4_3", "perna_dir4_3_r5", CubeListBuilder.create().texOffs(476, 528).addBox(-2.0F, 0.0F, -15.0F, 4.0F, 1.0F, 30.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-7.3186F, 10.8609F, -1.063F, 1.5285F, -0.6335F, -2.6347F));
		osso(p, "perna_dir4_3", "perna_dir4_3_r6", CubeListBuilder.create().texOffs(0, 559).addBox(-1.5F, 0.0F, -15.0F, 3.0F, 1.0F, 30.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-7.9736F, 10.4524F, 0.6907F, -1.2686F, -1.4559F, 0.1928F));
		osso(p, "perna_dir4_3", "perna_dir4_3_r7", CubeListBuilder.create().texOffs(378, 614).addBox(-2.0F, 0.0F, -11.5F, 4.0F, 1.0F, 23.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-17.9473F, 33.7744F, 2.4911F, -1.5991F, -0.4116F, 0.4313F));
		osso(p, "perna_dir4_3", "perna_dir4_3_r8", CubeListBuilder.create().texOffs(432, 614).addBox(-2.0F, 0.0F, -11.5F, 4.0F, 1.0F, 23.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-16.9808F, 34.2463F, 2.3706F, -1.5483F, 0.6348F, 0.4803F));
		osso(p, "perna_dir4_3", "perna_dir4_3_r9", CubeListBuilder.create().texOffs(260, 638).addBox(-1.5F, 0.0F, -11.5F, 3.0F, 1.0F, 23.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-16.6085F, 34.4719F, 1.3794F, 1.197F, 1.4516F, -3.0485F));
		osso(p, "perna_dir4_3", "perna_dir4_3_r10", CubeListBuilder.create().texOffs(486, 614).addBox(-2.0F, 0.0F, -11.5F, 4.0F, 1.0F, 23.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-17.2027F, 34.2256F, 0.5089F, 1.4799F, 0.4116F, -2.7103F));
		osso(p, "perna_dir4_3", "perna_dir4_3_r11", CubeListBuilder.create().texOffs(540, 614).addBox(-2.0F, 0.0F, -11.5F, 4.0F, 1.0F, 23.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-18.1692F, 33.7537F, 0.6294F, 1.4291F, -0.6348F, -2.6613F));
		osso(p, "perna_dir4_3", "perna_dir4_3_r12", CubeListBuilder.create().texOffs(312, 638).addBox(-1.5F, 0.0F, -11.5F, 3.0F, 1.0F, 23.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-18.5415F, 33.5281F, 1.6206F, -1.316F, -1.4516F, 0.0931F));
		osso(p, "pernas", "garra_esq_giro", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, -1.1519F, 0.0F));
		osso(p, "garra_esq_giro", "garra_esq1", CubeListBuilder.create(), PartPose.offset(-14.0F, 6.0F, 0.0F));
		osso(p, "garra_esq1", "garra_esq1_r1", CubeListBuilder.create().texOffs(364, 638).addBox(-4.0F, 0.0F, -10.5F, 8.0F, 1.0F, 21.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-7.3871F, -6.5426F, 2.925F, -1.4907F, -0.5311F, 1.949F));
		osso(p, "garra_esq1", "garra_esq1_r2", CubeListBuilder.create().texOffs(384, 662).addBox(-4.0F, 0.0F, -10.0F, 8.0F, 1.0F, 20.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-8.6129F, -3.4574F, 2.925F, -1.6757F, 0.5311F, 1.949F));
		osso(p, "garra_esq1", "garra_esq1_r3", CubeListBuilder.create().texOffs(240, 724).addBox(-2.5F, 0.0F, -9.5F, 5.0F, 1.0F, 19.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-9.2259F, -1.9148F, 0.0F, 2.5606F, 1.5708F, 0.0F));
		osso(p, "garra_esq1", "garra_esq1_r4", CubeListBuilder.create().texOffs(440, 662).addBox(-4.0F, 0.0F, -10.0F, 8.0F, 1.0F, 20.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-8.6129F, -3.4574F, -2.925F, 1.4659F, 0.5311F, -1.1926F));
		osso(p, "garra_esq1", "garra_esq1_r5", CubeListBuilder.create().texOffs(422, 638).addBox(-4.0F, 0.0F, -10.5F, 8.0F, 1.0F, 21.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-7.3871F, -6.5426F, -2.925F, 1.6509F, -0.5311F, -1.1926F));
		osso(p, "garra_esq1", "garra_esq1_r6", CubeListBuilder.create().texOffs(280, 662).addBox(-2.5F, 0.0F, -10.5F, 5.0F, 1.0F, 21.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-6.7741F, -8.0852F, 0.0F, 0.5388F, -1.5708F, 0.0F));
		osso(p, "garra_esq1", "garra_esq1_r7", CubeListBuilder.create().texOffs(66, 559).addBox(-3.0F, 0.0F, -14.0F, 6.0F, 1.0F, 28.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-29.0431F, -10.5175F, 2.7F, -1.6079F, -0.5352F, 1.5424F));
		osso(p, "garra_esq1", "garra_esq1_r8", CubeListBuilder.create().texOffs(470, 559).addBox(-3.0F, 0.0F, -13.5F, 6.0F, 1.0F, 27.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-28.9569F, -7.4825F, 2.7F, -1.5592F, 0.5352F, 1.5424F));
		osso(p, "garra_esq1", "garra_esq1_r9", CubeListBuilder.create().texOffs(734, 559).addBox(-2.5F, 0.0F, -13.0F, 5.0F, 1.0F, 26.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-28.9138F, -5.9651F, 0.0F, -3.0765F, 1.5708F, 0.0F));
	}

	private static void parte19(Map<String, PartDefinition> p) {
		osso(p, "garra_esq1", "garra_esq1_r10", CubeListBuilder.create().texOffs(536, 559).addBox(-3.0F, 0.0F, -13.5F, 6.0F, 1.0F, 27.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-28.9569F, -7.4825F, -2.7F, 1.5824F, 0.5352F, -1.5992F));
		osso(p, "garra_esq1", "garra_esq1_r11", CubeListBuilder.create().texOffs(134, 559).addBox(-3.0F, 0.0F, -14.0F, 6.0F, 1.0F, 28.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-29.0431F, -10.5175F, -2.7F, 1.5337F, -0.5352F, -1.5992F));
		osso(p, "garra_esq1", "garra_esq1_r12", CubeListBuilder.create().texOffs(338, 559).addBox(-2.5F, 0.0F, -14.0F, 5.0F, 1.0F, 28.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-29.0862F, -12.0349F, 0.0F, -0.0872F, -1.5708F, 0.0F));
		osso(p, "garra_esq1", "garra_esq2", CubeListBuilder.create(), PartPose.offset(-42.0F, -8.0F, 0.0F));
		osso(p, "garra_esq2", "garra_esq2_r1", CubeListBuilder.create().texOffs(650, 744).addBox(-3.5F, 0.0F, -8.0F, 7.0F, 1.0F, 16.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-4.9965F, 2.4248F, 2.7367F, -1.6031F, -0.5316F, 1.0887F));
		osso(p, "garra_esq2", "garra_esq2_r2", CubeListBuilder.create().texOffs(500, 763).addBox(-3.5F, 0.0F, -7.5F, 7.0F, 1.0F, 15.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-3.5582F, 5.1737F, 2.7367F, -1.4453F, 0.5316F, 1.0887F));
		osso(p, "garra_esq2", "garra_esq2_r3", CubeListBuilder.create().texOffs(580, 780).addBox(-2.5F, 0.0F, -7.0F, 5.0F, 1.0F, 14.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.8391F, 6.5481F, 0.0F, -2.448F, 1.5708F, 0.0F));
		osso(p, "garra_esq2", "garra_esq2_r4", CubeListBuilder.create().texOffs(544, 763).addBox(-3.5F, 0.0F, -7.5F, 7.0F, 1.0F, 15.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-3.5582F, 5.1737F, -2.7367F, 1.6962F, 0.5316F, -2.0529F));
		osso(p, "garra_esq2", "garra_esq2_r5", CubeListBuilder.create().texOffs(696, 744).addBox(-3.5F, 0.0F, -8.0F, 7.0F, 1.0F, 16.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-4.9965F, 2.4248F, -2.7368F, 1.5385F, -0.5316F, -2.0529F));
		osso(p, "garra_esq2", "garra_esq2_r6", CubeListBuilder.create().texOffs(256, 763).addBox(-2.5F, 0.0F, -8.0F, 5.0F, 1.0F, 16.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-5.7156F, 1.0504F, 0.0F, -0.5814F, -1.5708F, 0.0F));
		osso(p, "garra_esq2", "garra_esq2_r7", CubeListBuilder.create().texOffs(596, 638).addBox(-3.5F, 0.0F, -10.5F, 7.0F, 1.0F, 21.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-19.2689F, 12.2997F, 3.675F, -1.494F, -0.5236F, 0.9297F));
		osso(p, "garra_esq2", "garra_esq2_r8", CubeListBuilder.create().texOffs(652, 638).addBox(-3.5F, 0.0F, -10.5F, 7.0F, 1.0F, 21.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-16.7311F, 15.7003F, 3.675F, -1.492F, 0.5236F, 0.9297F));
		osso(p, "garra_esq2", "garra_esq2_r9", CubeListBuilder.create().texOffs(708, 638).addBox(-3.5F, 0.0F, -10.5F, 7.0F, 1.0F, 21.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-15.4621F, 17.4006F, 0.0F, -2.4207F, 1.5708F, 0.0F));
		osso(p, "garra_esq2", "garra_esq2_r10", CubeListBuilder.create().texOffs(764, 638).addBox(-3.5F, 0.0F, -10.5F, 7.0F, 1.0F, 21.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-16.7311F, 15.7003F, -3.675F, 1.6496F, 0.5236F, -2.2119F));
		osso(p, "garra_esq2", "garra_esq2_r11", CubeListBuilder.create().texOffs(820, 638).addBox(-3.5F, 0.0F, -10.5F, 7.0F, 1.0F, 21.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-19.2689F, 12.2997F, -3.675F, 1.6476F, -0.5236F, -2.2119F));
		osso(p, "garra_esq2", "garra_esq2_r12", CubeListBuilder.create().texOffs(876, 638).addBox(-3.5F, 0.0F, -10.5F, 7.0F, 1.0F, 21.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-20.5379F, 10.5994F, 0.0F, -0.5653F, -1.5708F, 0.0F));
		osso(p, "garra_esq2", "garra_esq3", CubeListBuilder.create(), PartPose.offset(-26.0F, 20.0F, 0.0F));
		osso(p, "garra_esq3", "garra_esq3_r1", CubeListBuilder.create().texOffs(588, 763).addBox(-3.5F, 0.0F, -7.5F, 7.0F, 1.0F, 15.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-5.6843F, 1.2581F, 3.8347F, -1.6313F, -0.5236F, 0.9489F));
		osso(p, "garra_esq3", "garra_esq3_r2", CubeListBuilder.create().texOffs(632, 763).addBox(-3.5F, 0.0F, -7.5F, 7.0F, 1.0F, 15.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-3.1047F, 4.8568F, 3.8347F, -1.6398F, 0.5236F, 0.9489F));
		osso(p, "garra_esq3", "garra_esq3_r3", CubeListBuilder.create().texOffs(676, 763).addBox(-3.5F, 0.0F, -7.5F, 7.0F, 1.0F, 15.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.8148F, 6.6562F, 0.0F, -2.5929F, 1.5708F, 0.0F));
		osso(p, "garra_esq3", "garra_esq3_r4", CubeListBuilder.create().texOffs(720, 763).addBox(-3.5F, 0.0F, -7.5F, 7.0F, 1.0F, 15.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-3.1047F, 4.8568F, -3.8347F, 1.5018F, 0.5236F, -2.1927F));
		osso(p, "garra_esq3", "garra_esq3_r5", CubeListBuilder.create().texOffs(764, 763).addBox(-3.5F, 0.0F, -7.5F, 7.0F, 1.0F, 15.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-5.6843F, 1.2581F, -3.8348F, 1.5103F, -0.5236F, -2.1927F));
		osso(p, "garra_esq3", "garra_esq3_r6", CubeListBuilder.create().texOffs(808, 763).addBox(-3.5F, 0.0F, -7.5F, 7.0F, 1.0F, 15.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-6.9741F, -0.5412F, 0.0F, -0.6781F, -1.5708F, 0.0F));
		osso(p, "garra_esq3", "garra_esq_fixo1", CubeListBuilder.create(), PartPose.offset(-10.0F, 9.0F, 0.0F));
		osso(p, "garra_esq_fixo1", "garra_esq_fixo1_r1", CubeListBuilder.create().texOffs(428, 796).addBox(-2.5F, 0.0F, -6.5F, 5.0F, 1.0F, 13.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-5.3972F, 2.894F, 2.2313F, -1.6467F, -0.3144F, 0.9906F));
		osso(p, "garra_esq_fixo1", "garra_esq_fixo1_r2", CubeListBuilder.create().texOffs(464, 796).addBox(-2.5F, 0.0F, -6.5F, 5.0F, 1.0F, 13.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-3.9602F, 5.0864F, 1.379F, -1.6119F, 0.9428F, 0.9906F));
		osso(p, "garra_esq_fixo1", "garra_esq_fixo1_r3", CubeListBuilder.create().texOffs(500, 796).addBox(-2.5F, 0.0F, -6.5F, 5.0F, 1.0F, 13.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-3.9602F, 5.0864F, -1.379F, 1.5297F, 0.9428F, -2.151F));
		osso(p, "garra_esq_fixo1", "garra_esq_fixo1_r4", CubeListBuilder.create().texOffs(536, 796).addBox(-2.5F, 0.0F, -6.5F, 5.0F, 1.0F, 13.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-5.3972F, 2.894F, -2.2313F, 1.4949F, -0.3144F, -2.151F));
		osso(p, "garra_esq_fixo1", "garra_esq_fixo1_r5", CubeListBuilder.create().texOffs(572, 796).addBox(-2.5F, 0.0F, -6.5F, 5.0F, 1.0F, 13.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-6.2853F, 1.5391F, 0.0F, -0.6781F, -1.5708F, 0.0F));
		osso(p, "garra_esq_fixo1", "garra_esq_fixo1_r6", CubeListBuilder.create().texOffs(340, 810).addBox(-2.0F, 0.0F, -6.5F, 4.0F, 1.0F, 13.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-15.6758F, 9.4475F, 1.0772F, -1.6828F, -0.3143F, 1.0443F));
		osso(p, "garra_esq_fixo1", "garra_esq_fixo1_r7", CubeListBuilder.create().texOffs(374, 810).addBox(-2.0F, 0.0F, -6.5F, 4.0F, 1.0F, 13.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-15.0397F, 10.542F, 0.6657F, -1.7511F, 0.9426F, 1.0443F));
		osso(p, "garra_esq_fixo1", "garra_esq_fixo1_r8", CubeListBuilder.create().texOffs(408, 810).addBox(-2.0F, 0.0F, -6.5F, 4.0F, 1.0F, 13.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-15.0397F, 10.542F, -0.6657F, 1.3905F, 0.9426F, -2.0972F));
		osso(p, "garra_esq_fixo1", "garra_esq_fixo1_r9", CubeListBuilder.create().texOffs(442, 810).addBox(-2.0F, 0.0F, -6.5F, 4.0F, 1.0F, 13.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-15.6758F, 9.4475F, -1.0772F, 1.4588F, -0.3143F, -2.0972F));
		osso(p, "garra_esq_fixo1", "garra_esq_fixo1_r10", CubeListBuilder.create().texOffs(476, 810).addBox(-2.0F, 0.0F, -6.5F, 4.0F, 1.0F, 13.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-16.0689F, 8.7711F, 0.0F, -0.5956F, -1.5708F, 0.0F));
		osso(p, "garra_esq3", "garra_esq_dedo1", CubeListBuilder.create(), PartPose.offset(-10.0F, 5.0F, 0.0F));
		osso(p, "garra_esq_dedo1", "garra_esq_dedo1_r1", CubeListBuilder.create().texOffs(624, 837).addBox(-3.0F, 0.0F, -6.0F, 6.0F, 1.0F, 12.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-5.1839F, -0.1611F, 2.1544F, -1.5815F, -0.32F, 1.2995F));
		osso(p, "garra_esq_dedo1", "garra_esq_dedo1_r2", CubeListBuilder.create().texOffs(908, 850).addBox(-3.0F, 0.0F, -5.5F, 6.0F, 1.0F, 11.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-4.5186F, 2.2309F, 1.3315F, -1.7907F, 0.9519F, 1.2995F));
		osso(p, "garra_esq_dedo1", "garra_esq_dedo1_r3", CubeListBuilder.create().texOffs(942, 850).addBox(-3.0F, 0.0F, -5.5F, 6.0F, 1.0F, 11.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-4.5186F, 2.2309F, -1.3315F, 1.3509F, 0.9519F, -1.8421F));
		osso(p, "garra_esq_dedo1", "garra_esq_dedo1_r4", CubeListBuilder.create().texOffs(660, 837).addBox(-3.0F, 0.0F, -6.0F, 6.0F, 1.0F, 12.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-5.1839F, -0.1611F, -2.1544F, 1.5601F, -0.32F, -1.8421F));
		osso(p, "garra_esq_dedo1", "garra_esq_dedo1_r5", CubeListBuilder.create().texOffs(836, 837).addBox(-2.5F, 0.0F, -6.0F, 5.0F, 1.0F, 12.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-5.5951F, -1.6395F, 0.0F, -0.1737F, -1.5708F, 0.0F));
	}

	private static void parte20(Map<String, PartDefinition> p) {
		osso(p, "garra_esq_dedo1", "garra_esq_dedo1_r6", CubeListBuilder.create().texOffs(558, 744).addBox(-3.5F, 0.0F, -8.0F, 7.0F, 1.0F, 16.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-15.6786F, 5.9507F, 1.0772F, -1.7482F, -0.3154F, 1.0327F));
		osso(p, "garra_esq_dedo1", "garra_esq_dedo1_r7", CubeListBuilder.create().texOffs(926, 744).addBox(-3.0F, 0.0F, -8.0F, 6.0F, 1.0F, 16.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-15.0324F, 7.0336F, 0.6657F, -1.4951F, 0.9445F, 1.0327F));
		osso(p, "garra_esq_dedo1", "garra_esq_dedo1_r8", CubeListBuilder.create().texOffs(970, 744).addBox(-3.0F, 0.0F, -8.0F, 6.0F, 1.0F, 16.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-15.0324F, 7.0336F, -0.6657F, 1.6465F, 0.9445F, -2.1089F));
		osso(p, "garra_esq_dedo1", "garra_esq_dedo1_r9", CubeListBuilder.create().texOffs(604, 744).addBox(-3.5F, 0.0F, -8.0F, 7.0F, 1.0F, 16.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-15.6786F, 5.9507F, -1.0772F, 1.3934F, -0.3154F, -2.1089F));
		osso(p, "garra_esq_dedo1", "garra_esq_dedo1_r10", CubeListBuilder.create().texOffs(474, 744).addBox(-2.0F, 0.0F, -8.5F, 4.0F, 1.0F, 17.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-16.078F, 5.2815F, 0.0F, -0.8606F, -1.5708F, 0.0F));
		osso(p, "pernas", "garra_dir_giro", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, -1.9897F, 0.0F));
		osso(p, "garra_dir_giro", "garra_dir1", CubeListBuilder.create(), PartPose.offset(-14.0F, 6.0F, 0.0F));
		osso(p, "garra_dir1", "garra_dir1_r1", CubeListBuilder.create().texOffs(480, 638).addBox(-4.0F, 0.0F, -10.5F, 8.0F, 1.0F, 21.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-7.3871F, -6.5426F, 2.925F, -1.4907F, -0.5311F, 1.949F));
		osso(p, "garra_dir1", "garra_dir1_r2", CubeListBuilder.create().texOffs(496, 662).addBox(-4.0F, 0.0F, -10.0F, 8.0F, 1.0F, 20.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-8.6129F, -3.4574F, 2.925F, -1.6757F, 0.5311F, 1.949F));
		osso(p, "garra_dir1", "garra_dir1_r3", CubeListBuilder.create().texOffs(288, 724).addBox(-2.5F, 0.0F, -9.5F, 5.0F, 1.0F, 19.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-9.2259F, -1.9148F, 0.0F, 2.5606F, 1.5708F, 0.0F));
		osso(p, "garra_dir1", "garra_dir1_r4", CubeListBuilder.create().texOffs(552, 662).addBox(-4.0F, 0.0F, -10.0F, 8.0F, 1.0F, 20.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-8.6129F, -3.4574F, -2.925F, 1.4659F, 0.5311F, -1.1926F));
		osso(p, "garra_dir1", "garra_dir1_r5", CubeListBuilder.create().texOffs(538, 638).addBox(-4.0F, 0.0F, -10.5F, 8.0F, 1.0F, 21.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-7.3871F, -6.5426F, -2.925F, 1.6509F, -0.5311F, -1.1926F));
		osso(p, "garra_dir1", "garra_dir1_r6", CubeListBuilder.create().texOffs(332, 662).addBox(-2.5F, 0.0F, -10.5F, 5.0F, 1.0F, 21.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-6.7741F, -8.0852F, 0.0F, 0.5388F, -1.5708F, 0.0F));
		osso(p, "garra_dir1", "garra_dir1_r7", CubeListBuilder.create().texOffs(202, 559).addBox(-3.0F, 0.0F, -14.0F, 6.0F, 1.0F, 28.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-29.0431F, -10.5175F, 2.7F, -1.6079F, -0.5352F, 1.5424F));
		osso(p, "garra_dir1", "garra_dir1_r8", CubeListBuilder.create().texOffs(602, 559).addBox(-3.0F, 0.0F, -13.5F, 6.0F, 1.0F, 27.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-28.9569F, -7.4825F, 2.7F, -1.5592F, 0.5352F, 1.5424F));
		osso(p, "garra_dir1", "garra_dir1_r9", CubeListBuilder.create().texOffs(796, 559).addBox(-2.5F, 0.0F, -13.0F, 5.0F, 1.0F, 26.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-28.9138F, -5.9651F, 0.0F, -3.0765F, 1.5708F, 0.0F));
		osso(p, "garra_dir1", "garra_dir1_r10", CubeListBuilder.create().texOffs(668, 559).addBox(-3.0F, 0.0F, -13.5F, 6.0F, 1.0F, 27.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-28.9569F, -7.4825F, -2.7F, 1.5824F, 0.5352F, -1.5992F));
		osso(p, "garra_dir1", "garra_dir1_r11", CubeListBuilder.create().texOffs(270, 559).addBox(-3.0F, 0.0F, -14.0F, 6.0F, 1.0F, 28.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-29.0431F, -10.5175F, -2.7F, 1.5337F, -0.5352F, -1.5992F));
		osso(p, "garra_dir1", "garra_dir1_r12", CubeListBuilder.create().texOffs(404, 559).addBox(-2.5F, 0.0F, -14.0F, 5.0F, 1.0F, 28.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-29.0862F, -12.0349F, 0.0F, -0.0872F, -1.5708F, 0.0F));
		osso(p, "garra_dir1", "garra_dir2", CubeListBuilder.create(), PartPose.offset(-42.0F, -8.0F, 0.0F));
		osso(p, "garra_dir2", "garra_dir2_r1", CubeListBuilder.create().texOffs(834, 744).addBox(-3.5F, 0.0F, -8.0F, 7.0F, 1.0F, 16.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-4.9965F, 2.4248F, 2.7367F, -1.6031F, -0.5316F, 1.0887F));
		osso(p, "garra_dir2", "garra_dir2_r2", CubeListBuilder.create().texOffs(852, 763).addBox(-3.5F, 0.0F, -7.5F, 7.0F, 1.0F, 15.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-3.5582F, 5.1737F, 2.7367F, -1.4453F, 0.5316F, 1.0887F));
		osso(p, "garra_dir2", "garra_dir2_r3", CubeListBuilder.create().texOffs(618, 780).addBox(-2.5F, 0.0F, -7.0F, 5.0F, 1.0F, 14.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.8391F, 6.5481F, 0.0F, -2.448F, 1.5708F, 0.0F));
		osso(p, "garra_dir2", "garra_dir2_r4", CubeListBuilder.create().texOffs(896, 763).addBox(-3.5F, 0.0F, -7.5F, 7.0F, 1.0F, 15.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-3.5582F, 5.1737F, -2.7367F, 1.6962F, 0.5316F, -2.0529F));
		osso(p, "garra_dir2", "garra_dir2_r5", CubeListBuilder.create().texOffs(880, 744).addBox(-3.5F, 0.0F, -8.0F, 7.0F, 1.0F, 16.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-4.9965F, 2.4248F, -2.7368F, 1.5385F, -0.5316F, -2.0529F));
		osso(p, "garra_dir2", "garra_dir2_r6", CubeListBuilder.create().texOffs(298, 763).addBox(-2.5F, 0.0F, -8.0F, 5.0F, 1.0F, 16.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-5.7156F, 1.0504F, 0.0F, -0.5814F, -1.5708F, 0.0F));
		osso(p, "garra_dir2", "garra_dir2_r7", CubeListBuilder.create().texOffs(932, 638).addBox(-3.5F, 0.0F, -10.5F, 7.0F, 1.0F, 21.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-19.2689F, 12.2997F, 3.675F, -1.494F, -0.5236F, 0.9297F));
		osso(p, "garra_dir2", "garra_dir2_r8", CubeListBuilder.create().texOffs(0, 662).addBox(-3.5F, 0.0F, -10.5F, 7.0F, 1.0F, 21.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-16.7311F, 15.7003F, 3.675F, -1.492F, 0.5236F, 0.9297F));
		osso(p, "garra_dir2", "garra_dir2_r9", CubeListBuilder.create().texOffs(56, 662).addBox(-3.5F, 0.0F, -10.5F, 7.0F, 1.0F, 21.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-15.4621F, 17.4006F, 0.0F, -2.4207F, 1.5708F, 0.0F));
		osso(p, "garra_dir2", "garra_dir2_r10", CubeListBuilder.create().texOffs(112, 662).addBox(-3.5F, 0.0F, -10.5F, 7.0F, 1.0F, 21.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-16.7311F, 15.7003F, -3.675F, 1.6496F, 0.5236F, -2.2119F));
		osso(p, "garra_dir2", "garra_dir2_r11", CubeListBuilder.create().texOffs(168, 662).addBox(-3.5F, 0.0F, -10.5F, 7.0F, 1.0F, 21.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-19.2689F, 12.2997F, -3.675F, 1.6476F, -0.5236F, -2.2119F));
		osso(p, "garra_dir2", "garra_dir2_r12", CubeListBuilder.create().texOffs(224, 662).addBox(-3.5F, 0.0F, -10.5F, 7.0F, 1.0F, 21.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-20.5379F, 10.5994F, 0.0F, -0.5653F, -1.5708F, 0.0F));
		osso(p, "garra_dir2", "garra_dir3", CubeListBuilder.create(), PartPose.offset(-26.0F, 20.0F, 0.0F));
		osso(p, "garra_dir3", "garra_dir3_r1", CubeListBuilder.create().texOffs(940, 763).addBox(-3.5F, 0.0F, -7.5F, 7.0F, 1.0F, 15.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-5.6843F, 1.2581F, 3.8347F, -1.6313F, -0.5236F, 0.9489F));
		osso(p, "garra_dir3", "garra_dir3_r2", CubeListBuilder.create().texOffs(0, 780).addBox(-3.5F, 0.0F, -7.5F, 7.0F, 1.0F, 15.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-3.1047F, 4.8568F, 3.8347F, -1.6398F, 0.5236F, 0.9489F));
		osso(p, "garra_dir3", "garra_dir3_r3", CubeListBuilder.create().texOffs(44, 780).addBox(-3.5F, 0.0F, -7.5F, 7.0F, 1.0F, 15.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.8148F, 6.6562F, 0.0F, -2.5929F, 1.5708F, 0.0F));
		osso(p, "garra_dir3", "garra_dir3_r4", CubeListBuilder.create().texOffs(88, 780).addBox(-3.5F, 0.0F, -7.5F, 7.0F, 1.0F, 15.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-3.1047F, 4.8568F, -3.8347F, 1.5018F, 0.5236F, -2.1927F));
		osso(p, "garra_dir3", "garra_dir3_r5", CubeListBuilder.create().texOffs(132, 780).addBox(-3.5F, 0.0F, -7.5F, 7.0F, 1.0F, 15.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-5.6843F, 1.2581F, -3.8348F, 1.5103F, -0.5236F, -2.1927F));
		osso(p, "garra_dir3", "garra_dir3_r6", CubeListBuilder.create().texOffs(176, 780).addBox(-3.5F, 0.0F, -7.5F, 7.0F, 1.0F, 15.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-6.9741F, -0.5412F, 0.0F, -0.6781F, -1.5708F, 0.0F));
		osso(p, "garra_dir3", "garra_dir_fixo1", CubeListBuilder.create(), PartPose.offset(-10.0F, 9.0F, 0.0F));
	}

	private static void parte21(Map<String, PartDefinition> p) {
		osso(p, "garra_dir_fixo1", "garra_dir_fixo1_r1", CubeListBuilder.create().texOffs(608, 796).addBox(-2.5F, 0.0F, -6.5F, 5.0F, 1.0F, 13.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-5.3972F, 2.894F, 2.2313F, -1.6467F, -0.3144F, 0.9906F));
		osso(p, "garra_dir_fixo1", "garra_dir_fixo1_r2", CubeListBuilder.create().texOffs(644, 796).addBox(-2.5F, 0.0F, -6.5F, 5.0F, 1.0F, 13.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-3.9602F, 5.0864F, 1.379F, -1.6119F, 0.9428F, 0.9906F));
		osso(p, "garra_dir_fixo1", "garra_dir_fixo1_r3", CubeListBuilder.create().texOffs(680, 796).addBox(-2.5F, 0.0F, -6.5F, 5.0F, 1.0F, 13.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-3.9602F, 5.0864F, -1.379F, 1.5297F, 0.9428F, -2.151F));
		osso(p, "garra_dir_fixo1", "garra_dir_fixo1_r4", CubeListBuilder.create().texOffs(716, 796).addBox(-2.5F, 0.0F, -6.5F, 5.0F, 1.0F, 13.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-5.3972F, 2.894F, -2.2313F, 1.4949F, -0.3144F, -2.151F));
		osso(p, "garra_dir_fixo1", "garra_dir_fixo1_r5", CubeListBuilder.create().texOffs(752, 796).addBox(-2.5F, 0.0F, -6.5F, 5.0F, 1.0F, 13.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-6.2853F, 1.5391F, 0.0F, -0.6781F, -1.5708F, 0.0F));
		osso(p, "garra_dir_fixo1", "garra_dir_fixo1_r6", CubeListBuilder.create().texOffs(510, 810).addBox(-2.0F, 0.0F, -6.5F, 4.0F, 1.0F, 13.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-15.6758F, 9.4475F, 1.0772F, -1.6828F, -0.3143F, 1.0443F));
		osso(p, "garra_dir_fixo1", "garra_dir_fixo1_r7", CubeListBuilder.create().texOffs(544, 810).addBox(-2.0F, 0.0F, -6.5F, 4.0F, 1.0F, 13.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-15.0397F, 10.542F, 0.6657F, -1.7511F, 0.9426F, 1.0443F));
		osso(p, "garra_dir_fixo1", "garra_dir_fixo1_r8", CubeListBuilder.create().texOffs(578, 810).addBox(-2.0F, 0.0F, -6.5F, 4.0F, 1.0F, 13.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-15.0397F, 10.542F, -0.6657F, 1.3905F, 0.9426F, -2.0972F));
		osso(p, "garra_dir_fixo1", "garra_dir_fixo1_r9", CubeListBuilder.create().texOffs(612, 810).addBox(-2.0F, 0.0F, -6.5F, 4.0F, 1.0F, 13.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-15.6758F, 9.4475F, -1.0772F, 1.4588F, -0.3143F, -2.0972F));
		osso(p, "garra_dir_fixo1", "garra_dir_fixo1_r10", CubeListBuilder.create().texOffs(646, 810).addBox(-2.0F, 0.0F, -6.5F, 4.0F, 1.0F, 13.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-16.0689F, 8.7711F, 0.0F, -0.5956F, -1.5708F, 0.0F));
		osso(p, "garra_dir3", "garra_dir_dedo1", CubeListBuilder.create(), PartPose.offset(-10.0F, 5.0F, 0.0F));
		osso(p, "garra_dir_dedo1", "garra_dir_dedo1_r1", CubeListBuilder.create().texOffs(696, 837).addBox(-3.0F, 0.0F, -6.0F, 6.0F, 1.0F, 12.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-5.1839F, -0.1611F, 2.1544F, -1.5815F, -0.32F, 1.2995F));
		osso(p, "garra_dir_dedo1", "garra_dir_dedo1_r2", CubeListBuilder.create().texOffs(976, 850).addBox(-3.0F, 0.0F, -5.5F, 6.0F, 1.0F, 11.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-4.5186F, 2.2309F, 1.3315F, -1.7907F, 0.9519F, 1.2995F));
		osso(p, "garra_dir_dedo1", "garra_dir_dedo1_r3", CubeListBuilder.create().texOffs(0, 862).addBox(-3.0F, 0.0F, -5.5F, 6.0F, 1.0F, 11.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-4.5186F, 2.2309F, -1.3315F, 1.3509F, 0.9519F, -1.8421F));
		osso(p, "garra_dir_dedo1", "garra_dir_dedo1_r4", CubeListBuilder.create().texOffs(732, 837).addBox(-3.0F, 0.0F, -6.0F, 6.0F, 1.0F, 12.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-5.1839F, -0.1611F, -2.1544F, 1.5601F, -0.32F, -1.8421F));
		osso(p, "garra_dir_dedo1", "garra_dir_dedo1_r5", CubeListBuilder.create().texOffs(870, 837).addBox(-2.5F, 0.0F, -6.0F, 5.0F, 1.0F, 12.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-5.5951F, -1.6395F, 0.0F, -0.1737F, -1.5708F, 0.0F));
		osso(p, "garra_dir_dedo1", "garra_dir_dedo1_r6", CubeListBuilder.create().texOffs(742, 744).addBox(-3.5F, 0.0F, -8.0F, 7.0F, 1.0F, 16.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-15.6786F, 5.9507F, 1.0772F, -1.7482F, -0.3154F, 1.0327F));
		osso(p, "garra_dir_dedo1", "garra_dir_dedo1_r7", CubeListBuilder.create().texOffs(0, 763).addBox(-3.0F, 0.0F, -8.0F, 6.0F, 1.0F, 16.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-15.0324F, 7.0336F, 0.6657F, -1.4951F, 0.9445F, 1.0327F));
		osso(p, "garra_dir_dedo1", "garra_dir_dedo1_r8", CubeListBuilder.create().texOffs(44, 763).addBox(-3.0F, 0.0F, -8.0F, 6.0F, 1.0F, 16.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-15.0324F, 7.0336F, -0.6657F, 1.6465F, 0.9445F, -2.1089F));
		osso(p, "garra_dir_dedo1", "garra_dir_dedo1_r9", CubeListBuilder.create().texOffs(788, 744).addBox(-3.5F, 0.0F, -8.0F, 7.0F, 1.0F, 16.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-15.6786F, 5.9507F, -1.0772F, 1.3934F, -0.3154F, -2.1089F));
		osso(p, "garra_dir_dedo1", "garra_dir_dedo1_r10", CubeListBuilder.create().texOffs(516, 744).addBox(-2.0F, 0.0F, -8.5F, 4.0F, 1.0F, 17.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-16.078F, 5.2815F, 0.0F, -0.8606F, -1.5708F, 0.0F));
	}

	@Override
	public void setupAnim(T entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
	}

	@Override
	public void renderToBuffer(PoseStack poseStack, VertexConsumer vertexConsumer, int packedLight, int packedOverlay, int rgb) {
		caranguejo.render(poseStack, vertexConsumer, packedLight, packedOverlay, rgb);
	}
}