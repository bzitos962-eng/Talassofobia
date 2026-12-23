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

// Gerado de enguia_morte.bbmodel por exportar_java.py
public class ModelEnguiaMorte<T extends Entity> extends EntityModel<T> {
	public static final ModelLayerLocation LAYER_LOCATION = new ModelLayerLocation(ResourceLocation.fromNamespaceAndPath("talassofobia_teste", "model_enguia_morte"), "main");
	public final ModelPart enguia;

	public ModelEnguiaMorte(ModelPart root) {
		this.enguia = root.getChild("enguia");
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
		return LayerDefinition.create(meshdefinition, 1024, 192);
	}

	private static void osso(Map<String, PartDefinition> p, String pai, String nome, CubeListBuilder cubos, PartPose pose) {
		p.put(nome, p.get(pai).addOrReplaceChild(nome, cubos, pose));
	}

	private static void parte0(Map<String, PartDefinition> p) {
		osso(p, "", "enguia", CubeListBuilder.create(), PartPose.offset(0.0F, 8.0F, 30.0F));
		osso(p, "enguia", "cabeca", CubeListBuilder.create().texOffs(760, 0).addBox(-8.0F, -11.0F, -2.0F, 16.0F, 22.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 0.0F, -28.0F));
		osso(p, "cabeca", "cabeca_r1", CubeListBuilder.create().texOffs(884, 59).addBox(-2.5F, 0.0F, -4.0F, 5.0F, 1.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-7.426F, -0.3846F, -4.5F, -3.1298F, 0.0F, 1.5868F));
		osso(p, "cabeca", "cabeca_r2", CubeListBuilder.create().texOffs(910, 59).addBox(-2.5F, 0.0F, -4.0F, 5.0F, 1.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-6.9352F, -3.8244F, -4.5F, -3.1087F, 0.0F, 1.8422F));
		osso(p, "cabeca", "cabeca_r3", CubeListBuilder.create().texOffs(936, 59).addBox(-2.5F, 0.0F, -4.0F, 5.0F, 1.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-5.631F, -6.8343F, -4.5F, -3.0724F, 0.0F, 2.1288F));
		osso(p, "cabeca", "cabeca_r4", CubeListBuilder.create().texOffs(710, 68).addBox(-2.0F, 0.0F, -4.0F, 4.0F, 1.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-3.6665F, -9.0613F, -4.5F, -3.0276F, 0.0F, 2.4778F));
		osso(p, "cabeca", "cabeca_r5", CubeListBuilder.create().texOffs(734, 68).addBox(-2.0F, 0.0F, -4.0F, 4.0F, 1.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.2719F, -10.2442F, -4.5F, -2.9929F, 0.0F, 2.9065F));
		osso(p, "cabeca", "cabeca_r6", CubeListBuilder.create().texOffs(758, 68).addBox(-2.0F, 0.0F, -4.0F, 4.0F, 1.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.2719F, -10.2442F, -4.5F, -2.9929F, 0.0F, -2.9065F));
		osso(p, "cabeca", "cabeca_r7", CubeListBuilder.create().texOffs(782, 68).addBox(-2.0F, 0.0F, -4.0F, 4.0F, 1.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(3.6665F, -9.0613F, -4.5F, -3.0276F, 0.0F, -2.4778F));
		osso(p, "cabeca", "cabeca_r8", CubeListBuilder.create().texOffs(962, 59).addBox(-2.5F, 0.0F, -4.0F, 5.0F, 1.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(5.631F, -6.8343F, -4.5F, -3.0724F, 0.0F, -2.1288F));
		osso(p, "cabeca", "cabeca_r9", CubeListBuilder.create().texOffs(988, 59).addBox(-2.5F, 0.0F, -4.0F, 5.0F, 1.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(6.9352F, -3.8244F, -4.5F, -3.1087F, 0.0F, -1.8422F));
		osso(p, "cabeca", "cabeca_r10", CubeListBuilder.create().texOffs(0, 68).addBox(-2.5F, 0.0F, -4.0F, 5.0F, 1.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(7.426F, -0.3846F, -4.5F, -3.1298F, 0.0F, -1.5868F));
		osso(p, "cabeca", "cabeca_r11", CubeListBuilder.create().texOffs(26, 68).addBox(-2.5F, 0.0F, -4.0F, 5.0F, 1.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-7.1793F, -0.608F, -11.5F, 3.0605F, 0.0F, 1.5863F));
		osso(p, "cabeca", "cabeca_r12", CubeListBuilder.create().texOffs(806, 68).addBox(-2.0F, 0.0F, -4.0F, 4.0F, 1.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-6.7048F, -4.0362F, -11.5F, 3.0617F, 0.0F, 1.8345F));
		osso(p, "cabeca", "cabeca_r13", CubeListBuilder.create().texOffs(830, 68).addBox(-2.0F, 0.0F, -4.0F, 4.0F, 1.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-5.4439F, -7.036F, -11.5F, 3.0579F, 0.0F, 2.1152F));
		osso(p, "cabeca", "cabeca_r14", CubeListBuilder.create().texOffs(854, 68).addBox(-2.0F, 0.0F, -4.0F, 4.0F, 1.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-3.5446F, -9.2554F, -11.5F, 3.05F, 0.0F, 2.463F));
		osso(p, "cabeca", "cabeca_r15", CubeListBuilder.create().texOffs(878, 68).addBox(-2.0F, 0.0F, -4.0F, 4.0F, 1.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.2296F, -10.4343F, -11.5F, 3.0422F, 0.0F, 2.8995F));
		osso(p, "cabeca", "cabeca_r16", CubeListBuilder.create().texOffs(902, 68).addBox(-2.0F, 0.0F, -4.0F, 4.0F, 1.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.2296F, -10.4343F, -11.5F, 3.0422F, 0.0F, -2.8995F));
		osso(p, "cabeca", "cabeca_r17", CubeListBuilder.create().texOffs(926, 68).addBox(-2.0F, 0.0F, -4.0F, 4.0F, 1.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(3.5446F, -9.2554F, -11.5F, 3.05F, 0.0F, -2.463F));
		osso(p, "cabeca", "cabeca_r18", CubeListBuilder.create().texOffs(950, 68).addBox(-2.0F, 0.0F, -4.0F, 4.0F, 1.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(5.4439F, -7.036F, -11.5F, 3.0579F, 0.0F, -2.1152F));
		osso(p, "cabeca", "cabeca_r19", CubeListBuilder.create().texOffs(974, 68).addBox(-2.0F, 0.0F, -4.0F, 4.0F, 1.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(6.7048F, -4.0362F, -11.5F, 3.0617F, 0.0F, -1.8345F));
		osso(p, "cabeca", "cabeca_r20", CubeListBuilder.create().texOffs(52, 68).addBox(-2.5F, 0.0F, -4.0F, 5.0F, 1.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(7.1793F, -0.608F, -11.5F, 3.0605F, 0.0F, -1.5863F));
		osso(p, "cabeca", "cabeca_r21", CubeListBuilder.create().texOffs(998, 68).addBox(-2.0F, 0.0F, -4.0F, 4.0F, 1.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-6.2049F, -0.5876F, -18.5F, 2.9469F, 0.0F, 1.5866F));
		osso(p, "cabeca", "cabeca_r22", CubeListBuilder.create().texOffs(78, 68).addBox(-2.5F, 0.0F, -4.0F, 5.0F, 1.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-5.7948F, -3.4986F, -18.5F, 2.9333F, 0.0F, 1.839F));
		osso(p, "cabeca", "cabeca_r23", CubeListBuilder.create().texOffs(104, 68).addBox(-2.5F, 0.0F, -4.0F, 5.0F, 1.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-4.7051F, -6.0457F, -18.5F, 2.9022F, 0.0F, 2.1231F));
		osso(p, "cabeca", "cabeca_r24", CubeListBuilder.create().texOffs(0, 77).addBox(-2.0F, 0.0F, -4.0F, 4.0F, 1.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-3.0636F, -7.9303F, -18.5F, 2.8593F, 0.0F, 2.4716F));
		osso(p, "cabeca", "cabeca_r25", CubeListBuilder.create().texOffs(24, 77).addBox(-2.0F, 0.0F, -4.0F, 4.0F, 1.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.0627F, -8.9313F, -18.5F, 2.8239F, 0.0F, 2.9036F));
		osso(p, "cabeca", "cabeca_r26", CubeListBuilder.create().texOffs(48, 77).addBox(-2.0F, 0.0F, -4.0F, 4.0F, 1.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.0627F, -8.9313F, -18.5F, 2.8239F, 0.0F, -2.9036F));
		osso(p, "cabeca", "cabeca_r27", CubeListBuilder.create().texOffs(72, 77).addBox(-2.0F, 0.0F, -4.0F, 4.0F, 1.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(3.0636F, -7.9303F, -18.5F, 2.8593F, 0.0F, -2.4716F));
		osso(p, "cabeca", "cabeca_r28", CubeListBuilder.create().texOffs(130, 68).addBox(-2.5F, 0.0F, -4.0F, 5.0F, 1.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(4.7051F, -6.0457F, -18.5F, 2.9022F, 0.0F, -2.1231F));
		osso(p, "cabeca", "cabeca_r29", CubeListBuilder.create().texOffs(156, 68).addBox(-2.5F, 0.0F, -4.0F, 5.0F, 1.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(5.7948F, -3.4986F, -18.5F, 2.9333F, 0.0F, -1.839F));
		osso(p, "cabeca", "cabeca_r30", CubeListBuilder.create().texOffs(96, 77).addBox(-2.0F, 0.0F, -4.0F, 4.0F, 1.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(6.2049F, -0.5876F, -18.5F, 2.9469F, 0.0F, -1.5866F));
		osso(p, "cabeca", "cabeca_r31", CubeListBuilder.create().texOffs(0, 126).addBox(-2.0F, 0.0F, -3.5F, 4.0F, 1.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-4.9005F, -0.4535F, -25.0F, 2.939F, 0.0F, 1.5873F));
		osso(p, "cabeca", "cabeca_r32", CubeListBuilder.create().texOffs(22, 126).addBox(-2.0F, 0.0F, -3.5F, 4.0F, 1.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-4.5766F, -2.6614F, -25.0F, 2.9253F, 0.0F, 1.8495F));
		osso(p, "cabeca", "cabeca_r33", CubeListBuilder.create().texOffs(44, 126).addBox(-2.0F, 0.0F, -3.5F, 4.0F, 1.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-3.716F, -4.5934F, -25.0F, 2.8949F, 0.0F, 2.1413F));
		osso(p, "cabeca", "cabeca_r34", CubeListBuilder.create().texOffs(66, 126).addBox(-2.0F, 0.0F, -3.5F, 4.0F, 1.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.4195F, -6.0228F, -25.0F, 2.8545F, 0.0F, 2.4912F));
		osso(p, "cabeca", "cabeca_r35", CubeListBuilder.create().texOffs(660, 126).addBox(-1.5F, 0.0F, -3.5F, 3.0F, 1.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.8393F, -6.7821F, -25.0F, 2.8224F, 0.0F, 2.9127F));
		osso(p, "cabeca", "cabeca_r36", CubeListBuilder.create().texOffs(680, 126).addBox(-1.5F, 0.0F, -3.5F, 3.0F, 1.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.8393F, -6.7821F, -25.0F, 2.8224F, 0.0F, -2.9127F));
		osso(p, "cabeca", "cabeca_r37", CubeListBuilder.create().texOffs(88, 126).addBox(-2.0F, 0.0F, -3.5F, 4.0F, 1.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.4195F, -6.0228F, -25.0F, 2.8545F, 0.0F, -2.4912F));
		osso(p, "cabeca", "cabeca_r38", CubeListBuilder.create().texOffs(110, 126).addBox(-2.0F, 0.0F, -3.5F, 4.0F, 1.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(3.716F, -4.5934F, -25.0F, 2.8949F, 0.0F, -2.1413F));
	}

	private static void parte1(Map<String, PartDefinition> p) {
		osso(p, "cabeca", "cabeca_r39", CubeListBuilder.create().texOffs(132, 126).addBox(-2.0F, 0.0F, -3.5F, 4.0F, 1.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(4.5766F, -2.6614F, -25.0F, 2.9253F, 0.0F, -1.8495F));
		osso(p, "cabeca", "cabeca_r40", CubeListBuilder.create().texOffs(154, 126).addBox(-2.0F, 0.0F, -3.5F, 4.0F, 1.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(4.9005F, -0.4535F, -25.0F, 2.939F, 0.0F, -1.5873F));
		osso(p, "cabeca", "cabeca_r41", CubeListBuilder.create().texOffs(236, 134).addBox(-1.5F, 0.0F, -3.0F, 3.0F, 1.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-3.817F, -0.3506F, -30.5F, 2.9563F, 0.0F, 1.5881F));
		osso(p, "cabeca", "cabeca_r42", CubeListBuilder.create().texOffs(254, 134).addBox(-1.5F, 0.0F, -3.0F, 3.0F, 1.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-3.5648F, -1.9842F, -30.5F, 2.9433F, 0.0F, 1.8634F));
		osso(p, "cabeca", "cabeca_r43", CubeListBuilder.create().texOffs(272, 134).addBox(-1.5F, 0.0F, -3.0F, 3.0F, 1.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.8944F, -3.4136F, -30.5F, 2.9141F, 0.0F, 2.1649F));
		osso(p, "cabeca", "cabeca_r44", CubeListBuilder.create().texOffs(290, 134).addBox(-1.5F, 0.0F, -3.0F, 3.0F, 1.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.8846F, -4.4712F, -30.5F, 2.8767F, 0.0F, 2.5158F));
		osso(p, "cabeca", "cabeca_r45", CubeListBuilder.create().texOffs(308, 134).addBox(-1.5F, 0.0F, -3.0F, 3.0F, 1.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.6538F, -5.0329F, -30.5F, 2.8483F, 0.0F, 2.9238F));
		osso(p, "cabeca", "cabeca_r46", CubeListBuilder.create().texOffs(326, 134).addBox(-1.5F, 0.0F, -3.0F, 3.0F, 1.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.6538F, -5.0329F, -30.5F, 2.8483F, 0.0F, -2.9238F));
		osso(p, "cabeca", "cabeca_r47", CubeListBuilder.create().texOffs(344, 134).addBox(-1.5F, 0.0F, -3.0F, 3.0F, 1.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.8846F, -4.4712F, -30.5F, 2.8767F, 0.0F, -2.5158F));
		osso(p, "cabeca", "cabeca_r48", CubeListBuilder.create().texOffs(362, 134).addBox(-1.5F, 0.0F, -3.0F, 3.0F, 1.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.8944F, -3.4136F, -30.5F, 2.9141F, 0.0F, -2.1649F));
		osso(p, "cabeca", "cabeca_r49", CubeListBuilder.create().texOffs(380, 134).addBox(-1.5F, 0.0F, -3.0F, 3.0F, 1.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(3.5648F, -1.9842F, -30.5F, 2.9433F, 0.0F, -1.8634F));
		osso(p, "cabeca", "cabeca_r50", CubeListBuilder.create().texOffs(398, 134).addBox(-1.5F, 0.0F, -3.0F, 3.0F, 1.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(3.817F, -0.3506F, -30.5F, 2.9563F, 0.0F, -1.5881F));
		osso(p, "cabeca", "cabeca_r51", CubeListBuilder.create().texOffs(822, 134).addBox(-1.5F, 0.0F, -2.5F, 3.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.364F, -0.1762F, -35.0F, 2.6831F, 0.0F, 1.5879F));
		osso(p, "cabeca", "cabeca_r52", CubeListBuilder.create().texOffs(838, 134).addBox(-1.5F, 0.0F, -2.5F, 3.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.2077F, -1.1995F, -35.0F, 2.6689F, 0.0F, 1.8602F));
		osso(p, "cabeca", "cabeca_r53", CubeListBuilder.create().texOffs(854, 134).addBox(-1.5F, 0.0F, -2.5F, 3.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.7926F, -2.095F, -35.0F, 2.6499F, 0.0F, 2.1597F));
		osso(p, "cabeca", "cabeca_r54", CubeListBuilder.create().texOffs(416, 134).addBox(-1.5F, 0.0F, -3.0F, 3.0F, 1.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.1672F, -2.7575F, -35.0F, 2.6274F, 0.0F, 2.5104F));
		osso(p, "cabeca", "cabeca_r55", CubeListBuilder.create().texOffs(596, 134).addBox(-1.0F, 0.0F, -3.0F, 2.0F, 1.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.4049F, -3.1094F, -35.0F, 2.6098F, 0.0F, 2.9214F));
		osso(p, "cabeca", "cabeca_r56", CubeListBuilder.create().texOffs(612, 134).addBox(-1.0F, 0.0F, -3.0F, 2.0F, 1.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.4049F, -3.1094F, -35.0F, 2.6098F, 0.0F, -2.9214F));
		osso(p, "cabeca", "cabeca_r57", CubeListBuilder.create().texOffs(434, 134).addBox(-1.5F, 0.0F, -3.0F, 3.0F, 1.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.1672F, -2.7575F, -35.0F, 2.6274F, 0.0F, -2.5104F));
		osso(p, "cabeca", "cabeca_r58", CubeListBuilder.create().texOffs(870, 134).addBox(-1.5F, 0.0F, -2.5F, 3.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.7926F, -2.095F, -35.0F, 2.6499F, 0.0F, -2.1597F));
		osso(p, "cabeca", "cabeca_r59", CubeListBuilder.create().texOffs(886, 134).addBox(-1.5F, 0.0F, -2.5F, 3.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.2077F, -1.1995F, -35.0F, 2.6689F, 0.0F, -1.8602F));
		osso(p, "cabeca", "cabeca_r60", CubeListBuilder.create().texOffs(902, 134).addBox(-1.5F, 0.0F, -2.5F, 3.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.364F, -0.1762F, -35.0F, 2.6831F, 0.0F, -1.5879F));
		osso(p, "cabeca", "cabeca_r61", CubeListBuilder.create().texOffs(410, 142).addBox(-1.0F, 0.0F, -1.0F, 2.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.2411F, 0.1287F, -37.3F, 2.6978F, 0.0F, 1.5986F));
		osso(p, "cabeca", "cabeca_r62", CubeListBuilder.create().texOffs(418, 142).addBox(-1.0F, 0.0F, -1.0F, 2.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.1591F, -0.2025F, -37.3F, 2.3018F, 0.0F, 2.0208F));
		osso(p, "cabeca", "cabeca_r63", CubeListBuilder.create().texOffs(426, 142).addBox(-1.0F, 0.0F, -1.0F, 2.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.9411F, -0.4923F, -37.3F, 2.0014F, 0.0F, 2.3962F));
		osso(p, "cabeca", "cabeca_r64", CubeListBuilder.create().texOffs(352, 142).addBox(-1.0F, 0.0F, -1.5F, 2.0F, 1.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.6128F, -0.7068F, -37.3F, 1.8779F, 0.0F, 2.7182F));
		osso(p, "cabeca", "cabeca_r65", CubeListBuilder.create().texOffs(362, 142).addBox(-1.0F, 0.0F, -1.5F, 2.0F, 1.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.2126F, -0.8207F, -37.3F, 1.834F, 0.0F, 3.0045F));
		osso(p, "cabeca", "cabeca_r66", CubeListBuilder.create().texOffs(372, 142).addBox(-1.0F, 0.0F, -1.5F, 2.0F, 1.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.2126F, -0.8207F, -37.3F, 1.834F, 0.0F, -3.0045F));
		osso(p, "cabeca", "cabeca_r67", CubeListBuilder.create().texOffs(382, 142).addBox(-1.0F, 0.0F, -1.5F, 2.0F, 1.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.6128F, -0.7068F, -37.3F, 1.8779F, 0.0F, -2.7182F));
		osso(p, "cabeca", "cabeca_r68", CubeListBuilder.create().texOffs(434, 142).addBox(-1.0F, 0.0F, -1.0F, 2.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.9411F, -0.4923F, -37.3F, 2.0014F, 0.0F, -2.3962F));
		osso(p, "cabeca", "cabeca_r69", CubeListBuilder.create().texOffs(442, 142).addBox(-1.0F, 0.0F, -1.0F, 2.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.1591F, -0.2025F, -37.3F, 2.3018F, 0.0F, -2.0208F));
		osso(p, "cabeca", "cabeca_r70", CubeListBuilder.create().texOffs(450, 142).addBox(-1.0F, 0.0F, -1.0F, 2.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.2411F, 0.1287F, -37.3F, 2.6978F, 0.0F, -1.5986F));
		osso(p, "cabeca", "cabeca_r71", CubeListBuilder.create().texOffs(120, 77).addBox(-2.0F, 0.0F, -4.0F, 4.0F, 1.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-5.5455F, 0.6719F, -4.5F, 3.1112F, 0.0F, -0.5772F));
		osso(p, "cabeca", "cabeca_r72", CubeListBuilder.create().texOffs(668, 77).addBox(-1.5F, 0.0F, -4.0F, 3.0F, 1.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-3.3273F, -0.4837F, -4.5F, 3.1114F, 0.0F, -0.3725F));
		osso(p, "cabeca", "cabeca_r73", CubeListBuilder.create().texOffs(690, 77).addBox(-1.5F, 0.0F, -4.0F, 3.0F, 1.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.1091F, -1.0614F, -4.5F, 3.1114F, 0.0F, -0.1295F));
		osso(p, "cabeca", "cabeca_r74", CubeListBuilder.create().texOffs(712, 77).addBox(-1.5F, 0.0F, -4.0F, 3.0F, 1.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.1091F, -1.0614F, -4.5F, 3.1114F, 0.0F, 0.1295F));
		osso(p, "cabeca", "cabeca_r75", CubeListBuilder.create().texOffs(734, 77).addBox(-1.5F, 0.0F, -4.0F, 3.0F, 1.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(3.3273F, -0.4837F, -4.5F, 3.1114F, 0.0F, 0.3725F));
		osso(p, "cabeca", "cabeca_r76", CubeListBuilder.create().texOffs(144, 77).addBox(-2.0F, 0.0F, -4.0F, 4.0F, 1.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(5.5455F, 0.6719F, -4.5F, 3.1112F, 0.0F, 0.5772F));
		osso(p, "cabeca", "cabeca_r77", CubeListBuilder.create().texOffs(168, 77).addBox(-2.0F, 0.0F, -4.0F, 4.0F, 1.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-5.339F, 0.4425F, -11.5F, -3.1326F, 0.0F, -0.5947F));
		osso(p, "cabeca", "cabeca_r78", CubeListBuilder.create().texOffs(192, 77).addBox(-2.0F, 0.0F, -4.0F, 4.0F, 1.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-3.2034F, -0.7131F, -11.5F, 3.1243F, 0.0F, -0.3855F));
	}

	private static void parte2(Map<String, PartDefinition> p) {
		osso(p, "cabeca", "cabeca_r79", CubeListBuilder.create().texOffs(756, 77).addBox(-1.5F, 0.0F, -4.0F, 3.0F, 1.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.0678F, -1.2908F, -11.5F, 3.1085F, 0.0F, -0.1345F));
		osso(p, "cabeca", "cabeca_r80", CubeListBuilder.create().texOffs(778, 77).addBox(-1.5F, 0.0F, -4.0F, 3.0F, 1.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.0678F, -1.2908F, -11.5F, 3.1085F, 0.0F, 0.1345F));
		osso(p, "cabeca", "cabeca_r81", CubeListBuilder.create().texOffs(216, 77).addBox(-2.0F, 0.0F, -4.0F, 4.0F, 1.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(3.2034F, -0.7131F, -11.5F, 3.1243F, 0.0F, 0.3855F));
		osso(p, "cabeca", "cabeca_r82", CubeListBuilder.create().texOffs(240, 77).addBox(-2.0F, 0.0F, -4.0F, 4.0F, 1.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(5.339F, 0.4425F, -11.5F, -3.1326F, 0.0F, 0.5947F));
		osso(p, "cabeca", "cabeca_r83", CubeListBuilder.create().texOffs(264, 77).addBox(-2.0F, 0.0F, -4.0F, 4.0F, 1.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-4.524F, 0.1954F, -18.5F, -3.0666F, 0.0F, -0.6737F));
		osso(p, "cabeca", "cabeca_r84", CubeListBuilder.create().texOffs(288, 77).addBox(-2.0F, 0.0F, -4.0F, 4.0F, 1.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.7144F, -0.9601F, -18.5F, -3.1307F, 0.0F, -0.4467F));
		osso(p, "cabeca", "cabeca_r85", CubeListBuilder.create().texOffs(800, 77).addBox(-1.5F, 0.0F, -4.0F, 3.0F, 1.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.9048F, -1.5379F, -18.5F, 3.1119F, 0.0F, -0.1583F));
		osso(p, "cabeca", "cabeca_r86", CubeListBuilder.create().texOffs(822, 77).addBox(-1.5F, 0.0F, -4.0F, 3.0F, 1.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.9048F, -1.5379F, -18.5F, 3.1119F, 0.0F, 0.1583F));
		osso(p, "cabeca", "cabeca_r87", CubeListBuilder.create().texOffs(312, 77).addBox(-2.0F, 0.0F, -4.0F, 4.0F, 1.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.7144F, -0.9601F, -18.5F, -3.1307F, 0.0F, 0.4467F));
		osso(p, "cabeca", "cabeca_r88", CubeListBuilder.create().texOffs(336, 77).addBox(-2.0F, 0.0F, -4.0F, 4.0F, 1.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(4.524F, 0.1954F, -18.5F, -3.0666F, 0.0F, 0.6737F));
		osso(p, "cabeca", "cabeca_r89", CubeListBuilder.create().texOffs(176, 126).addBox(-2.0F, 0.0F, -3.5F, 4.0F, 1.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-3.4328F, 0.0563F, -25.0F, -3.0297F, 0.0F, -0.744F));
		osso(p, "cabeca", "cabeca_r90", CubeListBuilder.create().texOffs(700, 126).addBox(-1.5F, 0.0F, -3.5F, 3.0F, 1.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.0597F, -0.9548F, -25.0F, -3.0544F, 0.0F, -0.5046F));
		osso(p, "cabeca", "cabeca_r91", CubeListBuilder.create().texOffs(720, 126).addBox(-1.5F, 0.0F, -3.5F, 3.0F, 1.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.6866F, -1.4604F, -25.0F, -3.0696F, 0.0F, -0.1821F));
		osso(p, "cabeca", "cabeca_r92", CubeListBuilder.create().texOffs(740, 126).addBox(-1.5F, 0.0F, -3.5F, 3.0F, 1.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.6866F, -1.4604F, -25.0F, -3.0696F, 0.0F, 0.1821F));
		osso(p, "cabeca", "cabeca_r93", CubeListBuilder.create().texOffs(760, 126).addBox(-1.5F, 0.0F, -3.5F, 3.0F, 1.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.0597F, -0.9548F, -25.0F, -3.0544F, 0.0F, 0.5046F));
		osso(p, "cabeca", "cabeca_r94", CubeListBuilder.create().texOffs(198, 126).addBox(-2.0F, 0.0F, -3.5F, 4.0F, 1.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(3.4328F, 0.0563F, -25.0F, -3.0297F, 0.0F, 0.744F));
		osso(p, "cabeca", "cabeca_r95", CubeListBuilder.create().texOffs(452, 134).addBox(-1.5F, 0.0F, -3.0F, 3.0F, 1.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.5264F, 0.1029F, -30.5F, -3.0265F, 0.0F, -0.6588F));
		osso(p, "cabeca", "cabeca_r96", CubeListBuilder.create().texOffs(628, 134).addBox(-1.0F, 0.0F, -3.0F, 2.0F, 1.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.5158F, -0.523F, -30.5F, -2.9932F, 0.0F, -0.4349F));
		osso(p, "cabeca", "cabeca_r97", CubeListBuilder.create().texOffs(644, 134).addBox(-1.0F, 0.0F, -3.0F, 2.0F, 1.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.5053F, -0.836F, -30.5F, -2.9711F, 0.0F, -0.1536F));
		osso(p, "cabeca", "cabeca_r98", CubeListBuilder.create().texOffs(660, 134).addBox(-1.0F, 0.0F, -3.0F, 2.0F, 1.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.5053F, -0.836F, -30.5F, -2.9711F, 0.0F, 0.1536F));
		osso(p, "cabeca", "cabeca_r99", CubeListBuilder.create().texOffs(676, 134).addBox(-1.0F, 0.0F, -3.0F, 2.0F, 1.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.5158F, -0.523F, -30.5F, -2.9932F, 0.0F, 0.4349F));
		osso(p, "cabeca", "cabeca_r100", CubeListBuilder.create().texOffs(470, 134).addBox(-1.5F, 0.0F, -3.0F, 3.0F, 1.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.5264F, 0.1029F, -30.5F, -3.0265F, 0.0F, 0.6588F));
		osso(p, "cabeca", "cabeca_r101", CubeListBuilder.create().texOffs(918, 134).addBox(-1.5F, 0.0F, -2.5F, 3.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.3109F, 0.2326F, -35.0F, -2.9418F, 0.0F, -0.4304F));
		osso(p, "cabeca", "cabeca_r102", CubeListBuilder.create().texOffs(934, 134).addBox(-1.5F, 0.0F, -2.5F, 3.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.7865F, 0.04F, -35.0F, -2.9529F, 0.0F, -0.2688F));
		osso(p, "cabeca", "cabeca_r103", CubeListBuilder.create().texOffs(982, 134).addBox(-1.0F, 0.0F, -2.5F, 2.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.2622F, -0.0563F, -35.0F, -2.9587F, 0.0F, -0.0916F));
		osso(p, "cabeca", "cabeca_r104", CubeListBuilder.create().texOffs(996, 134).addBox(-1.0F, 0.0F, -2.5F, 2.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.2622F, -0.0563F, -35.0F, -2.9587F, 0.0F, 0.0916F));
		osso(p, "cabeca", "cabeca_r105", CubeListBuilder.create().texOffs(950, 134).addBox(-1.5F, 0.0F, -2.5F, 3.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.7865F, 0.04F, -35.0F, -2.9529F, 0.0F, 0.2688F));
		osso(p, "cabeca", "cabeca_r106", CubeListBuilder.create().texOffs(966, 134).addBox(-1.5F, 0.0F, -2.5F, 3.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.3109F, 0.2326F, -35.0F, -2.9418F, 0.0F, 0.4304F));
		osso(p, "cabeca", "cabeca_r107", CubeListBuilder.create().texOffs(392, 142).addBox(-1.0F, -1.0F, -0.5F, 2.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)).texOffs(126, 142).addBox(-0.5F, -1.0F, -1.5F, 1.0F, 3.0F, 3.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-6.5121F, 1.158F, -11.6891F, -0.0102F, -1.6877F, 0.1111F));
		osso(p, "cabeca", "cabeca_r108", CubeListBuilder.create().texOffs(804, 134).addBox(-1.0F, -1.0F, -0.5F, 2.0F, 6.0F, 1.0F, new CubeDeformation(0.0F)).texOffs(1014, 38).addBox(-0.5F, -1.0F, -1.5F, 1.0F, 6.0F, 3.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-6.2276F, 1.0732F, -14.094F, -0.0487F, -1.6877F, 0.1343F));
		osso(p, "cabeca", "cabeca_r109", CubeListBuilder.create().texOffs(150, 142).addBox(-1.0F, -1.0F, -0.5F, 2.0F, 5.0F, 1.0F, new CubeDeformation(0.0F)).texOffs(1014, 102).addBox(-0.5F, -1.0F, -1.5F, 1.0F, 5.0F, 3.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-5.5605F, 0.9412F, -17.8334F, -0.0885F, -1.7663F, -0.0276F));
		osso(p, "cabeca", "cabeca_r110", CubeListBuilder.create().texOffs(392, 142).addBox(-1.0F, -1.0F, -0.5F, 2.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)).texOffs(126, 142).addBox(-0.5F, -1.0F, -1.5F, 1.0F, 3.0F, 3.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-5.0577F, 0.8514F, -20.3777F, 0.1201F, -1.7663F, -0.0682F));
		osso(p, "cabeca", "cabeca_r111", CubeListBuilder.create().texOffs(150, 142).addBox(-1.0F, -1.0F, -0.5F, 2.0F, 5.0F, 1.0F, new CubeDeformation(0.0F)).texOffs(1014, 102).addBox(-0.5F, -1.0F, -1.5F, 1.0F, 5.0F, 3.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-4.2783F, 0.7155F, -24.228F, -0.0634F, -1.7733F, -0.0747F));
		osso(p, "cabeca", "cabeca_r112", CubeListBuilder.create().texOffs(150, 142).addBox(-1.0F, -1.0F, -0.5F, 2.0F, 5.0F, 1.0F, new CubeDeformation(0.0F)).texOffs(1014, 102).addBox(-0.5F, -1.0F, -1.5F, 1.0F, 5.0F, 3.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-3.8364F, 0.6397F, -26.3738F, 0.0661F, -1.7733F, -0.0152F));
		osso(p, "cabeca", "cabeca_r113", CubeListBuilder.create().texOffs(334, 142).addBox(-1.0F, -1.0F, -0.5F, 2.0F, 4.0F, 1.0F, new CubeDeformation(0.0F)).texOffs(1014, 126).addBox(-0.5F, -1.0F, -1.5F, 1.0F, 4.0F, 3.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-3.0769F, 0.5026F, -30.2595F, -0.1334F, -1.7558F, -0.0513F));
		osso(p, "cabeca", "cabeca_r114", CubeListBuilder.create().texOffs(392, 142).addBox(-1.0F, -1.0F, -0.5F, 2.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)).texOffs(126, 142).addBox(-0.5F, -1.0F, -1.5F, 1.0F, 3.0F, 3.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-2.7164F, 0.4349F, -32.1775F, 0.1273F, -1.7558F, -0.134F));
		osso(p, "cabeca", "cabeca_r115", CubeListBuilder.create().texOffs(334, 142).addBox(-1.0F, -1.0F, -0.5F, 2.0F, 4.0F, 1.0F, new CubeDeformation(0.0F)).texOffs(1014, 126).addBox(-0.5F, -1.0F, -1.5F, 1.0F, 4.0F, 3.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-1.3454F, 0.3287F, -35.1872F, 0.0631F, -2.0787F, -0.0851F));
		osso(p, "cabeca", "cabeca_r116", CubeListBuilder.create().texOffs(334, 142).addBox(-1.0F, -1.0F, -0.5F, 2.0F, 4.0F, 1.0F, new CubeDeformation(0.0F)).texOffs(1014, 126).addBox(-0.5F, -1.0F, -1.5F, 1.0F, 4.0F, 3.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(1.0889F, 0.3124F, -35.6483F, -0.0585F, 2.0787F, 0.0398F));
		osso(p, "cabeca", "cabeca_r117", CubeListBuilder.create().texOffs(334, 142).addBox(-1.0F, -1.0F, -0.5F, 2.0F, 4.0F, 1.0F, new CubeDeformation(0.0F)).texOffs(1014, 126).addBox(-0.5F, -1.0F, -1.5F, 1.0F, 4.0F, 3.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(2.588F, 0.4108F, -32.8606F, -0.0462F, 1.7558F, -0.031F));
		osso(p, "cabeca", "cabeca_r118", CubeListBuilder.create().texOffs(150, 142).addBox(-1.0F, -1.0F, -0.5F, 2.0F, 5.0F, 1.0F, new CubeDeformation(0.0F)).texOffs(1014, 102).addBox(-0.5F, -1.0F, -1.5F, 1.0F, 5.0F, 3.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(3.0785F, 0.5029F, -30.2513F, 0.0389F, 1.7558F, -0.0676F));
	}

	private static void parte3(Map<String, PartDefinition> p) {
		osso(p, "cabeca", "cabeca_r119", CubeListBuilder.create().texOffs(334, 142).addBox(-1.0F, -1.0F, -0.5F, 2.0F, 4.0F, 1.0F, new CubeDeformation(0.0F)).texOffs(1014, 126).addBox(-0.5F, -1.0F, -1.5F, 1.0F, 4.0F, 3.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(3.7181F, 0.6195F, -26.9486F, 0.0075F, 1.7733F, -0.0883F));
		osso(p, "cabeca", "cabeca_r120", CubeListBuilder.create().texOffs(804, 134).addBox(-1.0F, -1.0F, -0.5F, 2.0F, 6.0F, 1.0F, new CubeDeformation(0.0F)).texOffs(1014, 38).addBox(-0.5F, -1.0F, -1.5F, 1.0F, 6.0F, 3.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(4.3583F, 0.7292F, -23.8398F, 0.0707F, 1.7733F, -0.0884F));
		osso(p, "cabeca", "cabeca_r121", CubeListBuilder.create().texOffs(334, 142).addBox(-1.0F, -1.0F, -0.5F, 2.0F, 4.0F, 1.0F, new CubeDeformation(0.0F)).texOffs(1014, 126).addBox(-0.5F, -1.0F, -1.5F, 1.0F, 4.0F, 3.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(5.1098F, 0.8607F, -20.1142F, 0.1256F, 1.7663F, 0.0091F));
		osso(p, "cabeca", "cabeca_r122", CubeListBuilder.create().texOffs(334, 142).addBox(-1.0F, -1.0F, -0.5F, 2.0F, 4.0F, 1.0F, new CubeDeformation(0.0F)).texOffs(1014, 126).addBox(-0.5F, -1.0F, -1.5F, 1.0F, 4.0F, 3.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(5.6174F, 0.9513F, -17.5455F, -0.1058F, 1.7663F, -0.1253F));
		osso(p, "cabeca", "cabeca_r123", CubeListBuilder.create().texOffs(392, 142).addBox(-1.0F, -1.0F, -0.5F, 2.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)).texOffs(126, 142).addBox(-0.5F, -1.0F, -1.5F, 1.0F, 3.0F, 3.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(6.1733F, 1.057F, -14.5524F, 0.0265F, 1.6877F, 0.0515F));
		osso(p, "cabeca", "cabeca_r124", CubeListBuilder.create().texOffs(150, 142).addBox(-1.0F, -1.0F, -0.5F, 2.0F, 5.0F, 1.0F, new CubeDeformation(0.0F)).texOffs(1014, 102).addBox(-0.5F, -1.0F, -1.5F, 1.0F, 5.0F, 3.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(6.5756F, 1.177F, -11.1524F, -0.1071F, 1.6877F, 0.1306F));
		osso(p, "cabeca", "cabeca_r125", CubeListBuilder.create().texOffs(346, 142).addBox(-1.0F, -1.0F, -0.5F, 2.0F, 4.0F, 1.0F, new CubeDeformation(0.0F)).texOffs(796, 134).addBox(-0.5F, -1.0F, -1.5F, 1.0F, 4.0F, 3.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(0.0F, -1.0884F, -29.642F, 0.0662F, 1.5708F, 0.0329F));
		osso(p, "cabeca", "cabeca_r126", CubeListBuilder.create().texOffs(816, 134).addBox(-1.0F, -1.0F, -0.5F, 2.0F, 6.0F, 1.0F, new CubeDeformation(0.0F)).texOffs(924, 77).addBox(-0.5F, -1.0F, -1.5F, 1.0F, 6.0F, 3.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(0.0F, -1.2463F, -25.4315F, -0.1025F, 1.5708F, 0.0397F));
		osso(p, "cabeca", "cabeca_r127", CubeListBuilder.create().texOffs(346, 142).addBox(-1.0F, -1.0F, -0.5F, 2.0F, 4.0F, 1.0F, new CubeDeformation(0.0F)).texOffs(796, 134).addBox(-0.5F, -1.0F, -1.5F, 1.0F, 4.0F, 3.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(0.0F, -1.403F, -21.2535F, 0.1059F, 1.5708F, 0.0361F));
		osso(p, "cabeca", "cabeca_r128", CubeListBuilder.create().texOffs(404, 142).addBox(-1.0F, -1.0F, -0.5F, 2.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)).texOffs(142, 142).addBox(-0.5F, -1.0F, -1.5F, 1.0F, 3.0F, 3.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(0.0F, -1.5399F, -17.6024F, -0.1084F, 1.5708F, -0.0059F));
		osso(p, "cabeca", "cabeca_r129", CubeListBuilder.create().texOffs(554, 142).addBox(-1.0F, 0.0F, -1.0F, 2.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-5.6343F, -5.5666F, -21.7653F, -0.3637F, 1.1781F, -1.5708F));
		osso(p, "cabeca", "cabeca_r130", CubeListBuilder.create().texOffs(562, 142).addBox(-1.0F, 0.0F, -1.0F, 2.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-5.6343F, -5.2347F, -21.4334F, -0.3637F, 0.3927F, -1.5708F));
		osso(p, "cabeca", "cabeca_r131", CubeListBuilder.create().texOffs(570, 142).addBox(-1.0F, 0.0F, -1.0F, 2.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-5.6343F, -4.7653F, -21.4334F, -0.3637F, -0.3927F, -1.5708F));
		osso(p, "cabeca", "cabeca_r132", CubeListBuilder.create().texOffs(578, 142).addBox(-1.0F, 0.0F, -1.0F, 2.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-5.6343F, -4.4334F, -21.7653F, -0.3637F, -1.1781F, -1.5708F));
		osso(p, "cabeca", "cabeca_r133", CubeListBuilder.create().texOffs(586, 142).addBox(-1.0F, 0.0F, -1.0F, 2.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-5.6343F, -4.4334F, -22.2347F, 2.7779F, -1.1781F, 1.5708F));
		osso(p, "cabeca", "cabeca_r134", CubeListBuilder.create().texOffs(594, 142).addBox(-1.0F, 0.0F, -1.0F, 2.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-5.6343F, -4.7653F, -22.5666F, 2.7779F, -0.3927F, 1.5708F));
		osso(p, "cabeca", "cabeca_r135", CubeListBuilder.create().texOffs(602, 142).addBox(-1.0F, 0.0F, -1.0F, 2.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-5.6343F, -5.2347F, -22.5666F, 2.7779F, 0.3927F, 1.5708F));
		osso(p, "cabeca", "cabeca_r136", CubeListBuilder.create().texOffs(610, 142).addBox(-1.0F, 0.0F, -1.0F, 2.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-5.6343F, -5.5666F, -22.2347F, 2.7779F, 1.1781F, 1.5708F));
		osso(p, "cabeca", "cabeca_r137", CubeListBuilder.create().texOffs(618, 142).addBox(-1.0F, 0.0F, -1.0F, 2.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-4.9032F, -6.3938F, -21.4227F, -0.9913F, 1.1781F, -1.5708F));
		osso(p, "cabeca", "cabeca_r138", CubeListBuilder.create().texOffs(626, 142).addBox(-1.0F, 0.0F, -1.0F, 2.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-4.9032F, -5.5773F, -20.6062F, -0.9913F, 0.3927F, -1.5708F));
		osso(p, "cabeca", "cabeca_r139", CubeListBuilder.create().texOffs(634, 142).addBox(-1.0F, 0.0F, -1.0F, 2.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-4.9032F, -4.4227F, -20.6062F, -0.9913F, -0.3927F, -1.5708F));
		osso(p, "cabeca", "cabeca_r140", CubeListBuilder.create().texOffs(642, 142).addBox(-1.0F, 0.0F, -1.0F, 2.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-4.9032F, -3.6062F, -21.4227F, -0.9913F, -1.1781F, -1.5708F));
		osso(p, "cabeca", "cabeca_r141", CubeListBuilder.create().texOffs(650, 142).addBox(-1.0F, 0.0F, -1.0F, 2.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-4.9032F, -3.6062F, -22.5773F, 2.1503F, -1.1781F, 1.5708F));
		osso(p, "cabeca", "cabeca_r142", CubeListBuilder.create().texOffs(658, 142).addBox(-1.0F, 0.0F, -1.0F, 2.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-4.9032F, -4.4227F, -23.3938F, 2.1503F, -0.3927F, 1.5708F));
		osso(p, "cabeca", "cabeca_r143", CubeListBuilder.create().texOffs(666, 142).addBox(-1.0F, 0.0F, -1.0F, 2.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-4.9032F, -5.5773F, -23.3938F, 2.1503F, 0.3927F, 1.5708F));
		osso(p, "cabeca", "cabeca_r144", CubeListBuilder.create().texOffs(674, 142).addBox(-1.0F, 0.0F, -1.0F, 2.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-4.9032F, -6.3938F, -22.5773F, 2.1503F, 1.1781F, 1.5708F));
		osso(p, "cabeca", "cabeca_r145", CubeListBuilder.create().texOffs(682, 142).addBox(-1.0F, 0.0F, -1.0F, 2.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-3.7465F, -6.708F, -21.2925F, -1.5708F, 1.1781F, -1.5708F));
		osso(p, "cabeca", "cabeca_r146", CubeListBuilder.create().texOffs(690, 142).addBox(-1.0F, 0.0F, -1.0F, 2.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-3.7465F, -5.7075F, -20.292F, -1.5708F, 0.3927F, -1.5708F));
		osso(p, "cabeca", "cabeca_r147", CubeListBuilder.create().texOffs(698, 142).addBox(-1.0F, 0.0F, -1.0F, 2.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-3.7465F, -4.2925F, -20.292F, -1.5708F, -0.3927F, -1.5708F));
		osso(p, "cabeca", "cabeca_r148", CubeListBuilder.create().texOffs(706, 142).addBox(-1.0F, 0.0F, -1.0F, 2.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-3.7465F, -3.292F, -21.2925F, -1.5708F, -1.1781F, -1.5708F));
		osso(p, "cabeca", "cabeca_r149", CubeListBuilder.create().texOffs(714, 142).addBox(-1.0F, 0.0F, -1.0F, 2.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-3.7465F, -3.292F, -22.7075F, 1.5708F, -1.1781F, 1.5708F));
		osso(p, "cabeca", "cabeca_r150", CubeListBuilder.create().texOffs(722, 142).addBox(-1.0F, 0.0F, -1.0F, 2.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-3.7465F, -4.2925F, -23.708F, 1.5708F, -0.3927F, 1.5708F));
		osso(p, "cabeca", "cabeca_r151", CubeListBuilder.create().texOffs(730, 142).addBox(-1.0F, 0.0F, -1.0F, 2.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-3.7465F, -5.7075F, -23.708F, 1.5708F, 0.3927F, 1.5708F));
		osso(p, "cabeca", "cabeca_r152", CubeListBuilder.create().texOffs(738, 142).addBox(-1.0F, 0.0F, -1.0F, 2.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-3.7465F, -6.708F, -22.7075F, 1.5708F, 1.1781F, 1.5708F));
		osso(p, "cabeca", "cabeca_r153", CubeListBuilder.create().texOffs(746, 142).addBox(-1.0F, 0.0F, -1.0F, 2.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.5898F, -6.3938F, -21.4227F, -2.1503F, 1.1781F, -1.5708F));
		osso(p, "cabeca", "cabeca_r154", CubeListBuilder.create().texOffs(754, 142).addBox(-1.0F, 0.0F, -1.0F, 2.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.5898F, -5.5773F, -20.6062F, -2.1503F, 0.3927F, -1.5708F));
		osso(p, "cabeca", "cabeca_r155", CubeListBuilder.create().texOffs(762, 142).addBox(-1.0F, 0.0F, -1.0F, 2.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.5898F, -4.4227F, -20.6062F, -2.1503F, -0.3927F, -1.5708F));
		osso(p, "cabeca", "cabeca_r156", CubeListBuilder.create().texOffs(770, 142).addBox(-1.0F, 0.0F, -1.0F, 2.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.5898F, -3.6062F, -21.4227F, -2.1503F, -1.1781F, -1.5708F));
		osso(p, "cabeca", "cabeca_r157", CubeListBuilder.create().texOffs(778, 142).addBox(-1.0F, 0.0F, -1.0F, 2.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.5898F, -3.6062F, -22.5773F, 0.9913F, -1.1781F, 1.5708F));
		osso(p, "cabeca", "cabeca_r158", CubeListBuilder.create().texOffs(786, 142).addBox(-1.0F, 0.0F, -1.0F, 2.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.5898F, -4.4227F, -23.3938F, 0.9913F, -0.3927F, 1.5708F));
	}

	private static void parte4(Map<String, PartDefinition> p) {
		osso(p, "cabeca", "cabeca_r159", CubeListBuilder.create().texOffs(794, 142).addBox(-1.0F, 0.0F, -1.0F, 2.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.5898F, -5.5773F, -23.3938F, 0.9913F, 0.3927F, 1.5708F));
		osso(p, "cabeca", "cabeca_r160", CubeListBuilder.create().texOffs(802, 142).addBox(-1.0F, 0.0F, -1.0F, 2.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.5898F, -6.3938F, -22.5773F, 0.9913F, 1.1781F, 1.5708F));
		osso(p, "cabeca", "cabeca_r161", CubeListBuilder.create().texOffs(810, 142).addBox(-1.0F, 0.0F, -1.0F, 2.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.8588F, -5.5666F, -21.7653F, -2.7779F, 1.1781F, -1.5708F));
		osso(p, "cabeca", "cabeca_r162", CubeListBuilder.create().texOffs(818, 142).addBox(-1.0F, 0.0F, -1.0F, 2.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.8588F, -5.2347F, -21.4334F, -2.7779F, 0.3927F, -1.5708F));
		osso(p, "cabeca", "cabeca_r163", CubeListBuilder.create().texOffs(826, 142).addBox(-1.0F, 0.0F, -1.0F, 2.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.8588F, -4.7653F, -21.4334F, -2.7779F, -0.3927F, -1.5708F));
		osso(p, "cabeca", "cabeca_r164", CubeListBuilder.create().texOffs(834, 142).addBox(-1.0F, 0.0F, -1.0F, 2.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.8588F, -4.4334F, -21.7653F, -2.7779F, -1.1781F, -1.5708F));
		osso(p, "cabeca", "cabeca_r165", CubeListBuilder.create().texOffs(842, 142).addBox(-1.0F, 0.0F, -1.0F, 2.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.8588F, -4.4334F, -22.2347F, 0.3637F, -1.1781F, 1.5708F));
		osso(p, "cabeca", "cabeca_r166", CubeListBuilder.create().texOffs(850, 142).addBox(-1.0F, 0.0F, -1.0F, 2.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.8588F, -4.7653F, -22.5666F, 0.3637F, -0.3927F, 1.5708F));
		osso(p, "cabeca", "cabeca_r167", CubeListBuilder.create().texOffs(858, 142).addBox(-1.0F, 0.0F, -1.0F, 2.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.8588F, -5.2347F, -22.5666F, 0.3637F, 0.3927F, 1.5708F));
		osso(p, "cabeca", "cabeca_r168", CubeListBuilder.create().texOffs(866, 142).addBox(-1.0F, 0.0F, -1.0F, 2.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.8588F, -5.5666F, -22.2347F, 0.3637F, 1.1781F, 1.5708F));
		osso(p, "cabeca", "cabeca_r169", CubeListBuilder.create().texOffs(1010, 134).addBox(-1.0F, 0.0F, -2.5F, 2.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.3696F, -4.3038F, -36.3184F, -2.6625F, 0.5034F, 2.1083F));
		osso(p, "cabeca", "cabeca_r170", CubeListBuilder.create().texOffs(0, 142).addBox(-1.0F, 0.0F, -2.5F, 2.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.2954F, -3.9281F, -36.6387F, 2.7069F, 0.5893F, 0.5937F));
		osso(p, "cabeca", "cabeca_r171", CubeListBuilder.create().texOffs(14, 142).addBox(-1.0F, 0.0F, -2.5F, 2.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.8129F, -3.9281F, -36.7674F, 2.4218F, -0.1393F, -0.4888F));
		osso(p, "cabeca", "cabeca_r172", CubeListBuilder.create().texOffs(28, 142).addBox(-1.0F, 0.0F, -2.5F, 2.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.589F, -4.3038F, -36.5265F, 3.0292F, -0.6966F, -1.7659F));
		osso(p, "cabeca", "cabeca_r173", CubeListBuilder.create().texOffs(42, 142).addBox(-1.0F, 0.0F, -2.5F, 2.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.9331F, -4.536F, -36.249F, -2.5145F, -0.2606F, -3.1416F));
		osso(p, "cabeca", "cabeca_r174", CubeListBuilder.create().texOffs(874, 142).addBox(-1.0F, 0.0F, -1.0F, 2.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.8588F, -5.5666F, -21.7653F, -0.3637F, 1.1781F, -1.5708F));
		osso(p, "cabeca", "cabeca_r175", CubeListBuilder.create().texOffs(882, 142).addBox(-1.0F, 0.0F, -1.0F, 2.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.8588F, -5.2347F, -21.4334F, -0.3637F, 0.3927F, -1.5708F));
		osso(p, "cabeca", "cabeca_r176", CubeListBuilder.create().texOffs(890, 142).addBox(-1.0F, 0.0F, -1.0F, 2.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.8588F, -4.7653F, -21.4334F, -0.3637F, -0.3927F, -1.5708F));
		osso(p, "cabeca", "cabeca_r177", CubeListBuilder.create().texOffs(898, 142).addBox(-1.0F, 0.0F, -1.0F, 2.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.8588F, -4.4334F, -21.7653F, -0.3637F, -1.1781F, -1.5708F));
		osso(p, "cabeca", "cabeca_r178", CubeListBuilder.create().texOffs(906, 142).addBox(-1.0F, 0.0F, -1.0F, 2.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.8588F, -4.4334F, -22.2347F, 2.7779F, -1.1781F, 1.5708F));
		osso(p, "cabeca", "cabeca_r179", CubeListBuilder.create().texOffs(914, 142).addBox(-1.0F, 0.0F, -1.0F, 2.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.8588F, -4.7653F, -22.5666F, 2.7779F, -0.3927F, 1.5708F));
		osso(p, "cabeca", "cabeca_r180", CubeListBuilder.create().texOffs(922, 142).addBox(-1.0F, 0.0F, -1.0F, 2.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.8588F, -5.2347F, -22.5666F, 2.7779F, 0.3927F, 1.5708F));
		osso(p, "cabeca", "cabeca_r181", CubeListBuilder.create().texOffs(930, 142).addBox(-1.0F, 0.0F, -1.0F, 2.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.8588F, -5.5666F, -22.2347F, 2.7779F, 1.1781F, 1.5708F));
		osso(p, "cabeca", "cabeca_r182", CubeListBuilder.create().texOffs(938, 142).addBox(-1.0F, 0.0F, -1.0F, 2.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.5898F, -6.3938F, -21.4227F, -0.9913F, 1.1781F, -1.5708F));
		osso(p, "cabeca", "cabeca_r183", CubeListBuilder.create().texOffs(946, 142).addBox(-1.0F, 0.0F, -1.0F, 2.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.5898F, -5.5773F, -20.6062F, -0.9913F, 0.3927F, -1.5708F));
		osso(p, "cabeca", "cabeca_r184", CubeListBuilder.create().texOffs(954, 142).addBox(-1.0F, 0.0F, -1.0F, 2.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.5898F, -4.4227F, -20.6062F, -0.9913F, -0.3927F, -1.5708F));
		osso(p, "cabeca", "cabeca_r185", CubeListBuilder.create().texOffs(962, 142).addBox(-1.0F, 0.0F, -1.0F, 2.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.5898F, -3.6062F, -21.4227F, -0.9913F, -1.1781F, -1.5708F));
		osso(p, "cabeca", "cabeca_r186", CubeListBuilder.create().texOffs(970, 142).addBox(-1.0F, 0.0F, -1.0F, 2.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.5898F, -3.6062F, -22.5773F, 2.1503F, -1.1781F, 1.5708F));
		osso(p, "cabeca", "cabeca_r187", CubeListBuilder.create().texOffs(978, 142).addBox(-1.0F, 0.0F, -1.0F, 2.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.5898F, -4.4227F, -23.3938F, 2.1503F, -0.3927F, 1.5708F));
		osso(p, "cabeca", "cabeca_r188", CubeListBuilder.create().texOffs(986, 142).addBox(-1.0F, 0.0F, -1.0F, 2.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.5898F, -5.5773F, -23.3938F, 2.1503F, 0.3927F, 1.5708F));
		osso(p, "cabeca", "cabeca_r189", CubeListBuilder.create().texOffs(994, 142).addBox(-1.0F, 0.0F, -1.0F, 2.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.5898F, -6.3938F, -22.5773F, 2.1503F, 1.1781F, 1.5708F));
		osso(p, "cabeca", "cabeca_r190", CubeListBuilder.create().texOffs(1002, 142).addBox(-1.0F, 0.0F, -1.0F, 2.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(3.7465F, -6.708F, -21.2925F, -1.5708F, 1.1781F, -1.5708F));
		osso(p, "cabeca", "cabeca_r191", CubeListBuilder.create().texOffs(1010, 142).addBox(-1.0F, 0.0F, -1.0F, 2.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(3.7465F, -5.7075F, -20.292F, -1.5708F, 0.3927F, -1.5708F));
		osso(p, "cabeca", "cabeca_r192", CubeListBuilder.create().texOffs(0, 148).addBox(-1.0F, 0.0F, -1.0F, 2.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(3.7465F, -4.2925F, -20.292F, -1.5708F, -0.3927F, -1.5708F));
		osso(p, "cabeca", "cabeca_r193", CubeListBuilder.create().texOffs(8, 148).addBox(-1.0F, 0.0F, -1.0F, 2.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(3.7465F, -3.292F, -21.2925F, -1.5708F, -1.1781F, -1.5708F));
		osso(p, "cabeca", "cabeca_r194", CubeListBuilder.create().texOffs(16, 148).addBox(-1.0F, 0.0F, -1.0F, 2.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(3.7465F, -3.292F, -22.7075F, 1.5708F, -1.1781F, 1.5708F));
		osso(p, "cabeca", "cabeca_r195", CubeListBuilder.create().texOffs(24, 148).addBox(-1.0F, 0.0F, -1.0F, 2.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(3.7465F, -4.2925F, -23.708F, 1.5708F, -0.3927F, 1.5708F));
		osso(p, "cabeca", "cabeca_r196", CubeListBuilder.create().texOffs(32, 148).addBox(-1.0F, 0.0F, -1.0F, 2.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(3.7465F, -5.7075F, -23.708F, 1.5708F, 0.3927F, 1.5708F));
		osso(p, "cabeca", "cabeca_r197", CubeListBuilder.create().texOffs(40, 148).addBox(-1.0F, 0.0F, -1.0F, 2.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(3.7465F, -6.708F, -22.7075F, 1.5708F, 1.1781F, 1.5708F));
		osso(p, "cabeca", "cabeca_r198", CubeListBuilder.create().texOffs(48, 148).addBox(-1.0F, 0.0F, -1.0F, 2.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(4.9032F, -6.3938F, -21.4227F, -2.1503F, 1.1781F, -1.5708F));
	}

	private static void parte5(Map<String, PartDefinition> p) {
		osso(p, "cabeca", "cabeca_r199", CubeListBuilder.create().texOffs(56, 148).addBox(-1.0F, 0.0F, -1.0F, 2.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(4.9032F, -5.5773F, -20.6062F, -2.1503F, 0.3927F, -1.5708F));
		osso(p, "cabeca", "cabeca_r200", CubeListBuilder.create().texOffs(64, 148).addBox(-1.0F, 0.0F, -1.0F, 2.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(4.9032F, -4.4227F, -20.6062F, -2.1503F, -0.3927F, -1.5708F));
		osso(p, "cabeca", "cabeca_r201", CubeListBuilder.create().texOffs(72, 148).addBox(-1.0F, 0.0F, -1.0F, 2.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(4.9032F, -3.6062F, -21.4227F, -2.1503F, -1.1781F, -1.5708F));
		osso(p, "cabeca", "cabeca_r202", CubeListBuilder.create().texOffs(80, 148).addBox(-1.0F, 0.0F, -1.0F, 2.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(4.9032F, -3.6062F, -22.5773F, 0.9913F, -1.1781F, 1.5708F));
		osso(p, "cabeca", "cabeca_r203", CubeListBuilder.create().texOffs(88, 148).addBox(-1.0F, 0.0F, -1.0F, 2.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(4.9032F, -4.4227F, -23.3938F, 0.9913F, -0.3927F, 1.5708F));
		osso(p, "cabeca", "cabeca_r204", CubeListBuilder.create().texOffs(96, 148).addBox(-1.0F, 0.0F, -1.0F, 2.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(4.9032F, -5.5773F, -23.3938F, 0.9913F, 0.3927F, 1.5708F));
		osso(p, "cabeca", "cabeca_r205", CubeListBuilder.create().texOffs(104, 148).addBox(-1.0F, 0.0F, -1.0F, 2.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(4.9032F, -6.3938F, -22.5773F, 0.9913F, 1.1781F, 1.5708F));
		osso(p, "cabeca", "cabeca_r206", CubeListBuilder.create().texOffs(112, 148).addBox(-1.0F, 0.0F, -1.0F, 2.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(5.6343F, -5.5666F, -21.7653F, -2.7779F, 1.1781F, -1.5708F));
		osso(p, "cabeca", "cabeca_r207", CubeListBuilder.create().texOffs(120, 148).addBox(-1.0F, 0.0F, -1.0F, 2.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(5.6343F, -5.2347F, -21.4334F, -2.7779F, 0.3927F, -1.5708F));
		osso(p, "cabeca", "cabeca_r208", CubeListBuilder.create().texOffs(128, 148).addBox(-1.0F, 0.0F, -1.0F, 2.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(5.6343F, -4.7653F, -21.4334F, -2.7779F, -0.3927F, -1.5708F));
		osso(p, "cabeca", "cabeca_r209", CubeListBuilder.create().texOffs(136, 148).addBox(-1.0F, 0.0F, -1.0F, 2.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(5.6343F, -4.4334F, -21.7653F, -2.7779F, -1.1781F, -1.5708F));
		osso(p, "cabeca", "cabeca_r210", CubeListBuilder.create().texOffs(144, 148).addBox(-1.0F, 0.0F, -1.0F, 2.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(5.6343F, -4.4334F, -22.2347F, 0.3637F, -1.1781F, 1.5708F));
		osso(p, "cabeca", "cabeca_r211", CubeListBuilder.create().texOffs(152, 148).addBox(-1.0F, 0.0F, -1.0F, 2.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(5.6343F, -4.7653F, -22.5666F, 0.3637F, -0.3927F, 1.5708F));
		osso(p, "cabeca", "cabeca_r212", CubeListBuilder.create().texOffs(160, 148).addBox(-1.0F, 0.0F, -1.0F, 2.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(5.6343F, -5.2347F, -22.5666F, 0.3637F, 0.3927F, 1.5708F));
		osso(p, "cabeca", "cabeca_r213", CubeListBuilder.create().texOffs(168, 148).addBox(-1.0F, 0.0F, -1.0F, 2.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(5.6343F, -5.5666F, -22.2347F, 0.3637F, 1.1781F, 1.5708F));
		osso(p, "cabeca", "cabeca_r214", CubeListBuilder.create().texOffs(56, 142).addBox(-1.0F, 0.0F, -2.5F, 2.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.589F, -4.3038F, -36.5265F, 3.0292F, 0.6966F, 1.7659F));
		osso(p, "cabeca", "cabeca_r215", CubeListBuilder.create().texOffs(70, 142).addBox(-1.0F, 0.0F, -2.5F, 2.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.8129F, -3.9281F, -36.7674F, 2.4218F, 0.1393F, 0.4888F));
		osso(p, "cabeca", "cabeca_r216", CubeListBuilder.create().texOffs(84, 142).addBox(-1.0F, 0.0F, -2.5F, 2.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.2954F, -3.9281F, -36.6387F, 2.7069F, -0.5893F, -0.5937F));
		osso(p, "cabeca", "cabeca_r217", CubeListBuilder.create().texOffs(98, 142).addBox(-1.0F, 0.0F, -2.5F, 2.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.3696F, -4.3038F, -36.3184F, -2.6625F, -0.5034F, -2.1083F));
		osso(p, "cabeca", "cabeca_r218", CubeListBuilder.create().texOffs(112, 142).addBox(-1.0F, 0.0F, -2.5F, 2.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.9331F, -4.536F, -36.249F, -2.5145F, 0.2606F, -3.1416F));
		osso(p, "cabeca", "mandibula", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, 1.0F, -1.0F, 0.2094F, 0.0F, 0.0F));
		osso(p, "mandibula", "mandibula_r1", CubeListBuilder.create().texOffs(926, 0).addBox(-2.0F, 0.0F, -5.5F, 4.0F, 1.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-7.4628F, 1.927F, -4.0F, 3.1285F, 0.0F, 1.4447F));
		osso(p, "mandibula", "mandibula_r2", CubeListBuilder.create().texOffs(956, 0).addBox(-2.0F, 0.0F, -5.5F, 4.0F, 1.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-6.7323F, 4.5614F, -4.0F, 3.1088F, 0.0F, 1.1319F));
		osso(p, "mandibula", "mandibula_r3", CubeListBuilder.create().texOffs(986, 0).addBox(-2.0F, 0.0F, -5.5F, 4.0F, 1.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-5.3428F, 6.5964F, -4.0F, 3.0795F, 0.0F, 0.8036F));
		osso(p, "mandibula", "mandibula_r4", CubeListBuilder.create().texOffs(0, 38).addBox(-2.0F, 0.0F, -5.5F, 4.0F, 1.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-3.4303F, 8.0243F, -4.0F, 3.0517F, 0.0F, 0.4765F));
		osso(p, "mandibula", "mandibula_r5", CubeListBuilder.create().texOffs(150, 38).addBox(-1.5F, 0.0F, -5.5F, 3.0F, 1.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.182F, 8.7623F, -4.0F, 3.0353F, 0.0F, 0.1575F));
		osso(p, "mandibula", "mandibula_r6", CubeListBuilder.create().texOffs(178, 38).addBox(-1.5F, 0.0F, -5.5F, 3.0F, 1.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.182F, 8.7623F, -4.0F, 3.0353F, 0.0F, -0.1575F));
		osso(p, "mandibula", "mandibula_r7", CubeListBuilder.create().texOffs(30, 38).addBox(-2.0F, 0.0F, -5.5F, 4.0F, 1.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(3.4303F, 8.0243F, -4.0F, 3.0517F, 0.0F, -0.4765F));
		osso(p, "mandibula", "mandibula_r8", CubeListBuilder.create().texOffs(60, 38).addBox(-2.0F, 0.0F, -5.5F, 4.0F, 1.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(5.3428F, 6.5964F, -4.0F, 3.0795F, 0.0F, -0.8036F));
		osso(p, "mandibula", "mandibula_r9", CubeListBuilder.create().texOffs(90, 38).addBox(-2.0F, 0.0F, -5.5F, 4.0F, 1.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(6.7323F, 4.5614F, -4.0F, 3.1088F, 0.0F, -1.1319F));
		osso(p, "mandibula", "mandibula_r10", CubeListBuilder.create().texOffs(120, 38).addBox(-2.0F, 0.0F, -5.5F, 4.0F, 1.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(7.4628F, 1.927F, -4.0F, 3.1285F, 0.0F, -1.4447F));
		osso(p, "mandibula", "mandibula_r11", CubeListBuilder.create().texOffs(270, 38).addBox(-2.0F, 0.0F, -5.0F, 4.0F, 1.0F, 10.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-6.6336F, 1.4163F, -13.5F, 2.9605F, 0.0F, 1.4348F));
		osso(p, "mandibula", "mandibula_r12", CubeListBuilder.create().texOffs(298, 38).addBox(-2.0F, 0.0F, -5.0F, 4.0F, 1.0F, 10.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-5.9842F, 3.5859F, -13.5F, 2.9363F, 0.0F, 1.1018F));
		osso(p, "mandibula", "mandibula_r13", CubeListBuilder.create().texOffs(326, 38).addBox(-2.0F, 0.0F, -5.0F, 4.0F, 1.0F, 10.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-4.7491F, 5.2617F, -13.5F, 2.9118F, 0.0F, 0.7654F));
		osso(p, "mandibula", "mandibula_r14", CubeListBuilder.create().texOffs(354, 38).addBox(-2.0F, 0.0F, -5.0F, 4.0F, 1.0F, 10.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-3.0491F, 6.4377F, -13.5F, 2.8937F, 0.0F, 0.446F));
		osso(p, "mandibula", "mandibula_r15", CubeListBuilder.create().texOffs(550, 38).addBox(-1.5F, 0.0F, -5.0F, 3.0F, 1.0F, 10.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.0507F, 7.0454F, -13.5F, 2.8844F, 0.0F, 0.1461F));
		osso(p, "mandibula", "mandibula_r16", CubeListBuilder.create().texOffs(576, 38).addBox(-1.5F, 0.0F, -5.0F, 3.0F, 1.0F, 10.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.0507F, 7.0454F, -13.5F, 2.8844F, 0.0F, -0.1461F));
		osso(p, "mandibula", "mandibula_r17", CubeListBuilder.create().texOffs(382, 38).addBox(-2.0F, 0.0F, -5.0F, 4.0F, 1.0F, 10.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(3.0491F, 6.4377F, -13.5F, 2.8937F, 0.0F, -0.446F));
		osso(p, "mandibula", "mandibula_r18", CubeListBuilder.create().texOffs(410, 38).addBox(-2.0F, 0.0F, -5.0F, 4.0F, 1.0F, 10.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(4.7491F, 5.2617F, -13.5F, 2.9118F, 0.0F, -0.7654F));
		osso(p, "mandibula", "mandibula_r19", CubeListBuilder.create().texOffs(438, 38).addBox(-2.0F, 0.0F, -5.0F, 4.0F, 1.0F, 10.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(5.9842F, 3.5859F, -13.5F, 2.9363F, 0.0F, -1.1018F));
	}

	private static void parte6(Map<String, PartDefinition> p) {
		osso(p, "mandibula", "mandibula_r20", CubeListBuilder.create().texOffs(466, 38).addBox(-2.0F, 0.0F, -5.0F, 4.0F, 1.0F, 10.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(6.6336F, 1.4163F, -13.5F, 2.9605F, 0.0F, -1.4348F));
		osso(p, "mandibula", "mandibula_r21", CubeListBuilder.create().texOffs(710, 38).addBox(-1.5F, 0.0F, -4.5F, 3.0F, 1.0F, 9.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-5.0727F, 0.7709F, -22.0F, 2.9417F, 0.0F, 1.4335F));
		osso(p, "mandibula", "mandibula_r22", CubeListBuilder.create().texOffs(734, 38).addBox(-1.5F, 0.0F, -4.5F, 3.0F, 1.0F, 9.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-4.5762F, 2.4136F, -22.0F, 2.9324F, 0.0F, 1.0978F));
		osso(p, "mandibula", "mandibula_r23", CubeListBuilder.create().texOffs(758, 38).addBox(-1.5F, 0.0F, -4.5F, 3.0F, 1.0F, 9.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-3.6317F, 3.6825F, -22.0F, 2.9297F, 0.0F, 0.7604F));
		osso(p, "mandibula", "mandibula_r24", CubeListBuilder.create().texOffs(782, 38).addBox(-1.5F, 0.0F, -4.5F, 3.0F, 1.0F, 9.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.3317F, 4.5728F, -22.0F, 2.9315F, 0.0F, 0.4422F));
		osso(p, "mandibula", "mandibula_r25", CubeListBuilder.create().texOffs(806, 38).addBox(-1.5F, 0.0F, -4.5F, 3.0F, 1.0F, 9.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.8034F, 5.033F, -22.0F, 2.9337F, 0.0F, 0.1446F));
		osso(p, "mandibula", "mandibula_r26", CubeListBuilder.create().texOffs(830, 38).addBox(-1.5F, 0.0F, -4.5F, 3.0F, 1.0F, 9.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.8034F, 5.033F, -22.0F, 2.9337F, 0.0F, -0.1446F));
		osso(p, "mandibula", "mandibula_r27", CubeListBuilder.create().texOffs(854, 38).addBox(-1.5F, 0.0F, -4.5F, 3.0F, 1.0F, 9.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.3317F, 4.5728F, -22.0F, 2.9315F, 0.0F, -0.4422F));
		osso(p, "mandibula", "mandibula_r28", CubeListBuilder.create().texOffs(878, 38).addBox(-1.5F, 0.0F, -4.5F, 3.0F, 1.0F, 9.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(3.6317F, 3.6825F, -22.0F, 2.9297F, 0.0F, -0.7604F));
		osso(p, "mandibula", "mandibula_r29", CubeListBuilder.create().texOffs(902, 38).addBox(-1.5F, 0.0F, -4.5F, 3.0F, 1.0F, 9.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(4.5762F, 2.4136F, -22.0F, 2.9324F, 0.0F, -1.0978F));
		osso(p, "mandibula", "mandibula_r30", CubeListBuilder.create().texOffs(926, 38).addBox(-1.5F, 0.0F, -4.5F, 3.0F, 1.0F, 9.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(5.0727F, 0.7709F, -22.0F, 2.9417F, 0.0F, -1.4335F));
		osso(p, "mandibula", "mandibula_r31", CubeListBuilder.create().texOffs(488, 134).addBox(-1.5F, 0.0F, -3.0F, 3.0F, 1.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-3.6095F, 0.245F, -28.5F, 2.8649F, 0.0F, 1.4413F));
		osso(p, "mandibula", "mandibula_r32", CubeListBuilder.create().texOffs(506, 134).addBox(-1.5F, 0.0F, -3.0F, 3.0F, 1.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-3.2561F, 1.4848F, -28.5F, 2.8516F, 0.0F, 1.1213F));
		osso(p, "mandibula", "mandibula_r33", CubeListBuilder.create().texOffs(692, 134).addBox(-1.0F, 0.0F, -3.0F, 2.0F, 1.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.5841F, 2.4424F, -28.5F, 2.8471F, 0.0F, 0.7899F));
		osso(p, "mandibula", "mandibula_r34", CubeListBuilder.create().texOffs(708, 134).addBox(-1.0F, 0.0F, -3.0F, 2.0F, 1.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.6591F, 3.1144F, -28.5F, 2.8491F, 0.0F, 0.4654F));
		osso(p, "mandibula", "mandibula_r35", CubeListBuilder.create().texOffs(724, 134).addBox(-1.0F, 0.0F, -3.0F, 2.0F, 1.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.5717F, 3.4617F, -28.5F, 2.8521F, 0.0F, 0.1533F));
		osso(p, "mandibula", "mandibula_r36", CubeListBuilder.create().texOffs(740, 134).addBox(-1.0F, 0.0F, -3.0F, 2.0F, 1.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.5717F, 3.4617F, -28.5F, 2.8521F, 0.0F, -0.1533F));
		osso(p, "mandibula", "mandibula_r37", CubeListBuilder.create().texOffs(756, 134).addBox(-1.0F, 0.0F, -3.0F, 2.0F, 1.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.6591F, 3.1144F, -28.5F, 2.8491F, 0.0F, -0.4654F));
		osso(p, "mandibula", "mandibula_r38", CubeListBuilder.create().texOffs(772, 134).addBox(-1.0F, 0.0F, -3.0F, 2.0F, 1.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.5841F, 2.4424F, -28.5F, 2.8471F, 0.0F, -0.7899F));
		osso(p, "mandibula", "mandibula_r39", CubeListBuilder.create().texOffs(524, 134).addBox(-1.5F, 0.0F, -3.0F, 3.0F, 1.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(3.2561F, 1.4848F, -28.5F, 2.8516F, 0.0F, -1.1213F));
		osso(p, "mandibula", "mandibula_r40", CubeListBuilder.create().texOffs(542, 134).addBox(-1.5F, 0.0F, -3.0F, 3.0F, 1.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(3.6095F, 0.245F, -28.5F, 2.8649F, 0.0F, -1.4413F));
		osso(p, "mandibula", "mandibula_r41", CubeListBuilder.create().texOffs(190, 142).addBox(-1.0F, 0.0F, -2.0F, 2.0F, 1.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.1949F, -0.1461F, -32.3F, 2.6228F, 0.0F, 1.462F));
		osso(p, "mandibula", "mandibula_r42", CubeListBuilder.create().texOffs(202, 142).addBox(-1.0F, 0.0F, -2.0F, 2.0F, 1.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.9801F, 0.7527F, -32.3F, 2.635F, 0.0F, 1.1863F));
		osso(p, "mandibula", "mandibula_r43", CubeListBuilder.create().texOffs(214, 142).addBox(-1.0F, 0.0F, -2.0F, 2.0F, 1.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.5714F, 1.447F, -32.3F, 2.6682F, 0.0F, 0.8773F));
		osso(p, "mandibula", "mandibula_r44", CubeListBuilder.create().texOffs(226, 142).addBox(-1.0F, 0.0F, -2.0F, 2.0F, 1.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.0089F, 1.9342F, -32.3F, 2.7105F, 0.0F, 0.5395F));
		osso(p, "mandibula", "mandibula_r45", CubeListBuilder.create().texOffs(238, 142).addBox(-1.0F, 0.0F, -2.0F, 2.0F, 1.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.3476F, 2.186F, -32.3F, 2.7407F, 0.0F, 0.1821F));
		osso(p, "mandibula", "mandibula_r46", CubeListBuilder.create().texOffs(250, 142).addBox(-1.0F, 0.0F, -2.0F, 2.0F, 1.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.3476F, 2.186F, -32.3F, 2.7407F, 0.0F, -0.1821F));
		osso(p, "mandibula", "mandibula_r47", CubeListBuilder.create().texOffs(262, 142).addBox(-1.0F, 0.0F, -2.0F, 2.0F, 1.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.0089F, 1.9342F, -32.3F, 2.7105F, 0.0F, -0.5395F));
		osso(p, "mandibula", "mandibula_r48", CubeListBuilder.create().texOffs(274, 142).addBox(-1.0F, 0.0F, -2.0F, 2.0F, 1.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.5714F, 1.447F, -32.3F, 2.6682F, 0.0F, -0.8773F));
		osso(p, "mandibula", "mandibula_r49", CubeListBuilder.create().texOffs(286, 142).addBox(-1.0F, 0.0F, -2.0F, 2.0F, 1.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.9801F, 0.7527F, -32.3F, 2.635F, 0.0F, -1.1863F));
		osso(p, "mandibula", "mandibula_r50", CubeListBuilder.create().texOffs(298, 142).addBox(-1.0F, 0.0F, -2.0F, 2.0F, 1.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.1949F, -0.1461F, -32.3F, 2.6228F, 0.0F, -1.462F));
		osso(p, "mandibula", "mandibula_r51", CubeListBuilder.create().texOffs(458, 142).addBox(-1.0F, 0.0F, -1.0F, 2.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.9268F, -0.3699F, -34.0F, 2.2072F, 0.0F, 1.5005F));
		osso(p, "mandibula", "mandibula_r52", CubeListBuilder.create().texOffs(466, 142).addBox(-1.0F, 0.0F, -1.0F, 2.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.836F, 0.219F, -34.0F, 2.2179F, 0.0F, 1.3157F));
		osso(p, "mandibula", "mandibula_r53", CubeListBuilder.create().texOffs(474, 142).addBox(-1.0F, 0.0F, -1.0F, 2.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.6635F, 0.6739F, -34.0F, 2.2365F, 0.0F, 1.079F));
		osso(p, "mandibula", "mandibula_r54", CubeListBuilder.create().texOffs(482, 142).addBox(-1.0F, 0.0F, -1.0F, 2.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.426F, 0.9931F, -34.0F, 2.2512F, 0.0F, 0.7486F));
		osso(p, "mandibula", "mandibula_r55", CubeListBuilder.create().texOffs(1018, 142).addBox(-0.5F, 0.0F, -1.0F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.1468F, 1.158F, -34.0F, 2.2519F, 0.0F, 0.2784F));
		osso(p, "mandibula", "mandibula_r56", CubeListBuilder.create().texOffs(176, 148).addBox(-0.5F, 0.0F, -1.0F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.1468F, 1.158F, -34.0F, 2.2519F, 0.0F, -0.2784F));
		osso(p, "mandibula", "mandibula_r57", CubeListBuilder.create().texOffs(490, 142).addBox(-1.0F, 0.0F, -1.0F, 2.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.426F, 0.9931F, -34.0F, 2.2512F, 0.0F, -0.7486F));
		osso(p, "mandibula", "mandibula_r58", CubeListBuilder.create().texOffs(498, 142).addBox(-1.0F, 0.0F, -1.0F, 2.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.6635F, 0.6739F, -34.0F, 2.2365F, 0.0F, -1.079F));
		osso(p, "mandibula", "mandibula_r59", CubeListBuilder.create().texOffs(506, 142).addBox(-1.0F, 0.0F, -1.0F, 2.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.836F, 0.219F, -34.0F, 2.2179F, 0.0F, -1.3157F));
	}

	private static void parte7(Map<String, PartDefinition> p) {
		osso(p, "mandibula", "mandibula_r60", CubeListBuilder.create().texOffs(514, 142).addBox(-1.0F, 0.0F, -1.0F, 2.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.9268F, -0.3699F, -34.0F, 2.2072F, 0.0F, -1.5005F));
		osso(p, "mandibula", "mandibula_r61", CubeListBuilder.create().texOffs(794, 0).addBox(-3.0F, 0.0F, -5.5F, 6.0F, 1.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-5.1375F, 2.0437F, -4.0F, -3.1154F, 0.0F, -2.3921F));
		osso(p, "mandibula", "mandibula_r62", CubeListBuilder.create().texOffs(862, 0).addBox(-2.5F, 0.0F, -5.5F, 5.0F, 1.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.7125F, 4.1687F, -4.0F, -3.0896F, 0.0F, -2.8408F));
		osso(p, "mandibula", "mandibula_r63", CubeListBuilder.create().texOffs(894, 0).addBox(-2.5F, 0.0F, -5.5F, 5.0F, 1.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.7125F, 4.1687F, -4.0F, -3.0896F, 0.0F, 2.8408F));
		osso(p, "mandibula", "mandibula_r64", CubeListBuilder.create().texOffs(828, 0).addBox(-3.0F, 0.0F, -5.5F, 6.0F, 1.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(5.1375F, 2.0437F, -4.0F, -3.1154F, 0.0F, 2.3921F));
		osso(p, "mandibula", "mandibula_r65", CubeListBuilder.create().texOffs(206, 38).addBox(-3.0F, 0.0F, -5.0F, 6.0F, 1.0F, 10.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-4.5F, 1.5125F, -13.5F, -2.9902F, 0.0F, -2.4228F));
		osso(p, "mandibula", "mandibula_r66", CubeListBuilder.create().texOffs(494, 38).addBox(-2.0F, 0.0F, -5.0F, 4.0F, 1.0F, 10.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.5F, 3.2625F, -13.5F, -2.9942F, 0.0F, -2.8578F));
		osso(p, "mandibula", "mandibula_r67", CubeListBuilder.create().texOffs(522, 38).addBox(-2.0F, 0.0F, -5.0F, 4.0F, 1.0F, 10.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.5F, 3.2625F, -13.5F, -2.9942F, 0.0F, 2.8578F));
		osso(p, "mandibula", "mandibula_r68", CubeListBuilder.create().texOffs(238, 38).addBox(-3.0F, 0.0F, -5.0F, 6.0F, 1.0F, 10.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(4.5F, 1.5125F, -13.5F, -2.9902F, 0.0F, 2.4228F));
		osso(p, "mandibula", "mandibula_r69", CubeListBuilder.create().texOffs(602, 38).addBox(-2.5F, 0.0F, -4.5F, 5.0F, 1.0F, 9.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-3.3F, 0.8438F, -22.0F, -2.99F, 0.0F, -2.4069F));
		osso(p, "mandibula", "mandibula_r70", CubeListBuilder.create().texOffs(658, 38).addBox(-2.0F, 0.0F, -4.5F, 4.0F, 1.0F, 9.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.1F, 2.1687F, -22.0F, -3.0186F, 0.0F, -2.8491F));
		osso(p, "mandibula", "mandibula_r71", CubeListBuilder.create().texOffs(684, 38).addBox(-2.0F, 0.0F, -4.5F, 4.0F, 1.0F, 9.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.1F, 2.1687F, -22.0F, -3.0186F, 0.0F, 2.8491F));
		osso(p, "mandibula", "mandibula_r72", CubeListBuilder.create().texOffs(630, 38).addBox(-2.5F, 0.0F, -4.5F, 5.0F, 1.0F, 9.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(3.3F, 0.8438F, -22.0F, -2.99F, 0.0F, 2.4069F));
		osso(p, "mandibula", "mandibula_r73", CubeListBuilder.create().texOffs(196, 134).addBox(-2.0F, 0.0F, -3.0F, 4.0F, 1.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.175F, 0.3F, -28.5F, -2.9213F, 0.0F, -2.3392F));
		osso(p, "mandibula", "mandibula_r74", CubeListBuilder.create().texOffs(560, 134).addBox(-1.5F, 0.0F, -3.0F, 3.0F, 1.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.725F, 1.3F, -28.5F, -2.9647F, 0.0F, -2.8095F));
		osso(p, "mandibula", "mandibula_r75", CubeListBuilder.create().texOffs(578, 134).addBox(-1.5F, 0.0F, -3.0F, 3.0F, 1.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.725F, 1.3F, -28.5F, -2.9647F, 0.0F, 2.8095F));
		osso(p, "mandibula", "mandibula_r76", CubeListBuilder.create().texOffs(216, 134).addBox(-2.0F, 0.0F, -3.0F, 4.0F, 1.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.175F, 0.3F, -28.5F, -2.9213F, 0.0F, 2.3392F));
		osso(p, "mandibula", "mandibula_r77", CubeListBuilder.create().texOffs(162, 142).addBox(-1.5F, 0.0F, -2.0F, 3.0F, 1.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.0875F, -0.1062F, -32.3F, -2.7428F, 0.0F, -2.1588F));
		osso(p, "mandibula", "mandibula_r78", CubeListBuilder.create().texOffs(310, 142).addBox(-1.0F, 0.0F, -2.0F, 2.0F, 1.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.3625F, 0.6188F, -32.3F, -2.8972F, 0.0F, -2.6779F));
		osso(p, "mandibula", "mandibula_r79", CubeListBuilder.create().texOffs(322, 142).addBox(-1.0F, 0.0F, -2.0F, 2.0F, 1.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.3625F, 0.6188F, -32.3F, -2.8972F, 0.0F, 2.6779F));
		osso(p, "mandibula", "mandibula_r80", CubeListBuilder.create().texOffs(176, 142).addBox(-1.5F, 0.0F, -2.0F, 3.0F, 1.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.0875F, -0.1062F, -32.3F, -2.7428F, 0.0F, 2.1588F));
		osso(p, "mandibula", "mandibula_r81", CubeListBuilder.create().texOffs(522, 142).addBox(-1.0F, 0.0F, -1.0F, 2.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.3375F, -0.3438F, -34.0F, -2.664F, 0.0F, -1.8767F));
		osso(p, "mandibula", "mandibula_r82", CubeListBuilder.create().texOffs(530, 142).addBox(-1.0F, 0.0F, -1.0F, 2.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.1125F, 0.1313F, -34.0F, -2.6863F, 0.0F, -2.3292F));
		osso(p, "mandibula", "mandibula_r83", CubeListBuilder.create().texOffs(538, 142).addBox(-1.0F, 0.0F, -1.0F, 2.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.1125F, 0.1313F, -34.0F, -2.6863F, 0.0F, 2.3292F));
		osso(p, "mandibula", "mandibula_r84", CubeListBuilder.create().texOffs(546, 142).addBox(-1.0F, 0.0F, -1.0F, 2.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.3375F, -0.3438F, -34.0F, -2.664F, 0.0F, 1.8767F));
		osso(p, "mandibula", "mandibula_r85",
				CubeListBuilder.create().texOffs(340, 142).addBox(-1.0F, -3.0F, -0.5F, 2.0F, 4.0F, 1.0F, new CubeDeformation(0.0F)).texOffs(788, 134).addBox(-0.5F, -3.0F, -1.5F, 1.0F, 4.0F, 3.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-6.6177F, 0.3544F, -10.0253F, 0.0658F, -1.7471F, 0.0165F));
		osso(p, "mandibula", "mandibula_r86",
				CubeListBuilder.create().texOffs(1018, 86).addBox(-1.0F, -6.0F, -0.5F, 2.0F, 7.0F, 1.0F, new CubeDeformation(0.0F)).texOffs(1016, 0).addBox(-0.5F, -6.0F, -1.5F, 1.0F, 7.0F, 3.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-5.9911F, 0.1978F, -13.5499F, -0.0212F, -1.7471F, -0.0877F));
		osso(p, "mandibula", "mandibula_r87",
				CubeListBuilder.create().texOffs(340, 142).addBox(-1.0F, -3.0F, -0.5F, 2.0F, 4.0F, 1.0F, new CubeDeformation(0.0F)).texOffs(788, 134).addBox(-0.5F, -3.0F, -1.5F, 1.0F, 4.0F, 3.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-5.6081F, 0.102F, -15.7045F, 0.1375F, -1.7471F, -0.1107F));
		osso(p, "mandibula", "mandibula_r88",
				CubeListBuilder.create().texOffs(340, 142).addBox(-1.0F, -3.0F, -0.5F, 2.0F, 4.0F, 1.0F, new CubeDeformation(0.0F)).texOffs(788, 134).addBox(-0.5F, -3.0F, -1.5F, 1.0F, 4.0F, 3.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-5.0206F, -0.0336F, -18.8971F, -0.0484F, -1.768F, -0.1251F));
		osso(p, "mandibula", "mandibula_r89",
				CubeListBuilder.create().texOffs(340, 142).addBox(-1.0F, -3.0F, -0.5F, 2.0F, 4.0F, 1.0F, new CubeDeformation(0.0F)).texOffs(788, 134).addBox(-0.5F, -3.0F, -1.5F, 1.0F, 4.0F, 3.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-4.5325F, -0.1252F, -21.3376F, -0.0373F, -1.768F, 0.1239F));
		osso(p, "mandibula", "mandibula_r90",
				CubeListBuilder.create().texOffs(156, 142).addBox(-1.0F, -4.0F, -0.5F, 2.0F, 5.0F, 1.0F, new CubeDeformation(0.0F)).texOffs(1016, 118).addBox(-0.5F, -4.0F, -1.5F, 1.0F, 5.0F, 3.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-3.9288F, -0.2383F, -24.3558F, -0.0238F, -1.768F, 0.0797F));
		osso(p, "mandibula", "mandibula_r91",
				CubeListBuilder.create().texOffs(340, 142).addBox(-1.0F, -3.0F, -0.5F, 2.0F, 4.0F, 1.0F, new CubeDeformation(0.0F)).texOffs(788, 134).addBox(-0.5F, -3.0F, -1.5F, 1.0F, 4.0F, 3.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-3.2066F, -0.3843F, -27.4049F, 0.0323F, -1.8431F, 0.0794F));
		osso(p, "mandibula", "mandibula_r92",
				CubeListBuilder.create().texOffs(156, 142).addBox(-1.0F, -4.0F, -0.5F, 2.0F, 5.0F, 1.0F, new CubeDeformation(0.0F)).texOffs(1016, 118).addBox(-0.5F, -4.0F, -1.5F, 1.0F, 5.0F, 3.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-2.4466F, -0.5471F, -30.1192F, -0.0364F, -1.8431F, -0.0664F));
		osso(p, "mandibula", "mandibula_r93",
				CubeListBuilder.create().texOffs(156, 142).addBox(-1.0F, -4.0F, -0.5F, 2.0F, 5.0F, 1.0F, new CubeDeformation(0.0F)).texOffs(1016, 118).addBox(-0.5F, -4.0F, -1.5F, 1.0F, 5.0F, 3.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-1.0461F, -0.6769F, -33.0001F, -0.0457F, -2.0944F, 0.1112F));
		osso(p, "mandibula", "mandibula_r94",
				CubeListBuilder.create().texOffs(810, 134).addBox(-1.0F, -5.0F, -0.5F, 2.0F, 6.0F, 1.0F, new CubeDeformation(0.0F)).texOffs(1014, 59).addBox(-0.5F, -5.0F, -1.5F, 1.0F, 6.0F, 3.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(0.8735F, -0.6884F, -33.2992F, 0.128F, 2.0944F, -0.014F));
		osso(p, "mandibula", "mandibula_r95",
				CubeListBuilder.create().texOffs(398, 142).addBox(-1.0F, -2.0F, -0.5F, 2.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)).texOffs(134, 142).addBox(-0.5F, -2.0F, -1.5F, 1.0F, 3.0F, 3.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(2.2565F, -0.5879F, -30.7981F, 0.1116F, 1.8431F, -0.0858F));
		osso(p, "mandibula", "mandibula_r96",
				CubeListBuilder.create().texOffs(340, 142).addBox(-1.0F, -3.0F, -0.5F, 2.0F, 4.0F, 1.0F, new CubeDeformation(0.0F)).texOffs(788, 134).addBox(-0.5F, -3.0F, -1.5F, 1.0F, 4.0F, 3.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(3.2126F, -0.383F, -27.3835F, 0.1107F, 1.8431F, 0.0818F));
		osso(p, "mandibula", "mandibula_r97",
				CubeListBuilder.create().texOffs(340, 142).addBox(-1.0F, -3.0F, -0.5F, 2.0F, 4.0F, 1.0F, new CubeDeformation(0.0F)).texOffs(788, 134).addBox(-0.5F, -3.0F, -1.5F, 1.0F, 4.0F, 3.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(3.8325F, -0.2564F, -24.8375F, -0.1365F, 1.768F, 0.0667F));
		osso(p, "mandibula", "mandibula_r98",
				CubeListBuilder.create().texOffs(156, 142).addBox(-1.0F, -4.0F, -0.5F, 2.0F, 5.0F, 1.0F, new CubeDeformation(0.0F)).texOffs(1016, 118).addBox(-0.5F, -4.0F, -1.5F, 1.0F, 5.0F, 3.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(4.4242F, -0.1455F, -21.879F, -0.0204F, 1.768F, 0.0846F));
		osso(p, "mandibula", "mandibula_r99",
				CubeListBuilder.create().texOffs(340, 142).addBox(-1.0F, -3.0F, -0.5F, 2.0F, 4.0F, 1.0F, new CubeDeformation(0.0F)).texOffs(788, 134).addBox(-0.5F, -3.0F, -1.5F, 1.0F, 4.0F, 3.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(4.9458F, -0.0477F, -19.2708F, 0.1263F, 1.768F, 0.0854F));
	}

	private static void parte8(Map<String, PartDefinition> p) {
		osso(p, "mandibula", "mandibula_r100",
				CubeListBuilder.create().texOffs(340, 142).addBox(-1.0F, -3.0F, -0.5F, 2.0F, 4.0F, 1.0F, new CubeDeformation(0.0F)).texOffs(788, 134).addBox(-0.5F, -3.0F, -1.5F, 1.0F, 4.0F, 3.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(5.6029F, 0.1007F, -15.7335F, 0.1109F, 1.7471F, 0.1114F));
		osso(p, "mandibula", "mandibula_r101",
				CubeListBuilder.create().texOffs(340, 142).addBox(-1.0F, -3.0F, -0.5F, 2.0F, 4.0F, 1.0F, new CubeDeformation(0.0F)).texOffs(788, 134).addBox(-0.5F, -3.0F, -1.5F, 1.0F, 4.0F, 3.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(6.0067F, 0.2017F, -13.4623F, 0.0696F, 1.7471F, 0.0926F));
		osso(p, "mandibula", "mandibula_r102",
				CubeListBuilder.create().texOffs(340, 142).addBox(-1.0F, -3.0F, -0.5F, 2.0F, 4.0F, 1.0F, new CubeDeformation(0.0F)).texOffs(788, 134).addBox(-0.5F, -3.0F, -1.5F, 1.0F, 4.0F, 3.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(6.4534F, 0.3134F, -10.9496F, -0.0381F, 1.7471F, 0.1367F));
		osso(p, "enguia", "corpo1", CubeListBuilder.create().texOffs(0, 0).addBox(-0.5F, -20.0F, 0.0F, 1.0F, 20.0F, 18.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 0.0F, -31.0F));
		osso(p, "corpo1", "corpo1_r1", CubeListBuilder.create().texOffs(252, 94).addBox(-3.0F, 0.0F, -3.5F, 6.0F, 1.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(4.1965F, -7.7121F, 3.0F, 0.0052F, 0.0F, 0.7702F));
		osso(p, "corpo1", "corpo1_r2", CubeListBuilder.create().texOffs(150, 86).addBox(-3.5F, 0.0F, -3.5F, 7.0F, 1.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(6.7901F, -2.9458F, 3.0F, 0.0026F, 0.0F, 1.3321F));
		osso(p, "corpo1", "corpo1_r3", CubeListBuilder.create().texOffs(178, 86).addBox(-3.5F, 0.0F, -3.5F, 7.0F, 1.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(6.7901F, 2.9458F, 3.0F, 0.0026F, 0.0F, 1.8095F));
		osso(p, "corpo1", "corpo1_r4", CubeListBuilder.create().texOffs(278, 94).addBox(-3.0F, 0.0F, -3.5F, 6.0F, 1.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(4.1965F, 7.7121F, 3.0F, 0.0052F, 0.0F, 2.3714F));
		osso(p, "corpo1", "corpo1_r5", CubeListBuilder.create().texOffs(304, 94).addBox(-3.0F, 0.0F, -3.5F, 6.0F, 1.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 9.5327F, 3.0F, 0.0074F, 0.0F, 3.1416F));
		osso(p, "corpo1", "corpo1_r6", CubeListBuilder.create().texOffs(330, 94).addBox(-3.0F, 0.0F, -3.5F, 6.0F, 1.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-4.1965F, 7.7121F, 3.0F, 0.0052F, 0.0F, -2.3714F));
		osso(p, "corpo1", "corpo1_r7", CubeListBuilder.create().texOffs(206, 86).addBox(-3.5F, 0.0F, -3.5F, 7.0F, 1.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-6.7901F, 2.9458F, 3.0F, 0.0026F, 0.0F, -1.8095F));
		osso(p, "corpo1", "corpo1_r8", CubeListBuilder.create().texOffs(234, 86).addBox(-3.5F, 0.0F, -3.5F, 7.0F, 1.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-6.7901F, -2.9458F, 3.0F, 0.0026F, 0.0F, -1.3321F));
		osso(p, "corpo1", "corpo1_r9", CubeListBuilder.create().texOffs(356, 94).addBox(-3.0F, 0.0F, -3.5F, 6.0F, 1.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-4.1965F, -7.7121F, 3.0F, 0.0052F, 0.0F, -0.7702F));
		osso(p, "corpo1", "corpo1_r10", CubeListBuilder.create().texOffs(382, 94).addBox(-3.0F, 0.0F, -3.5F, 6.0F, 1.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -9.5327F, 3.0F, 0.0074F, 0.0F, 0.0F));
		osso(p, "corpo1", "corpo1_r11", CubeListBuilder.create().texOffs(408, 94).addBox(-3.0F, 0.0F, -3.5F, 6.0F, 1.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(4.2107F, -7.777F, 9.0F, 0.0136F, 0.0F, 0.7727F));
		osso(p, "corpo1", "corpo1_r12", CubeListBuilder.create().texOffs(262, 86).addBox(-3.5F, 0.0F, -3.5F, 7.0F, 1.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(6.813F, -2.9706F, 9.0F, 0.0068F, 0.0F, 1.3332F));
		osso(p, "corpo1", "corpo1_r13", CubeListBuilder.create().texOffs(290, 86).addBox(-3.5F, 0.0F, -3.5F, 7.0F, 1.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(6.813F, 2.9706F, 9.0F, 0.0068F, 0.0F, 1.8084F));
		osso(p, "corpo1", "corpo1_r14", CubeListBuilder.create().texOffs(434, 94).addBox(-3.0F, 0.0F, -3.5F, 6.0F, 1.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(4.2107F, 7.777F, 9.0F, 0.0136F, 0.0F, 2.3689F));
		osso(p, "corpo1", "corpo1_r15", CubeListBuilder.create().texOffs(460, 94).addBox(-3.0F, 0.0F, -3.5F, 6.0F, 1.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 9.6129F, 9.0F, 0.0193F, 0.0F, 3.1416F));
		osso(p, "corpo1", "corpo1_r16", CubeListBuilder.create().texOffs(486, 94).addBox(-3.0F, 0.0F, -3.5F, 6.0F, 1.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-4.2107F, 7.777F, 9.0F, 0.0136F, 0.0F, -2.3689F));
		osso(p, "corpo1", "corpo1_r17", CubeListBuilder.create().texOffs(318, 86).addBox(-3.5F, 0.0F, -3.5F, 7.0F, 1.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-6.813F, 2.9706F, 9.0F, 0.0068F, 0.0F, -1.8084F));
		osso(p, "corpo1", "corpo1_r18", CubeListBuilder.create().texOffs(346, 86).addBox(-3.5F, 0.0F, -3.5F, 7.0F, 1.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-6.813F, -2.9706F, 9.0F, 0.0068F, 0.0F, -1.3332F));
		osso(p, "corpo1", "corpo1_r19", CubeListBuilder.create().texOffs(512, 94).addBox(-3.0F, 0.0F, -3.5F, 6.0F, 1.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-4.2107F, -7.777F, 9.0F, 0.0136F, 0.0F, -0.7727F));
		osso(p, "corpo1", "corpo1_r20", CubeListBuilder.create().texOffs(538, 94).addBox(-3.0F, 0.0F, -3.5F, 6.0F, 1.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -9.6129F, 9.0F, 0.0193F, 0.0F, 0.0F));
		osso(p, "corpo1", "corpo1_r21", CubeListBuilder.create().texOffs(564, 94).addBox(-3.0F, 0.0F, -3.5F, 6.0F, 1.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(4.2352F, -7.8897F, 15.0F, 0.019F, 0.0F, 0.777F));
		osso(p, "corpo1", "corpo1_r22", CubeListBuilder.create().texOffs(374, 86).addBox(-3.5F, 0.0F, -3.5F, 7.0F, 1.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(6.8528F, -3.0136F, 15.0F, 0.0095F, 0.0F, 1.3352F));
		osso(p, "corpo1", "corpo1_r23", CubeListBuilder.create().texOffs(402, 86).addBox(-3.5F, 0.0F, -3.5F, 7.0F, 1.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(6.8528F, 3.0136F, 15.0F, 0.0095F, 0.0F, 1.8064F));
		osso(p, "corpo1", "corpo1_r24", CubeListBuilder.create().texOffs(590, 94).addBox(-3.0F, 0.0F, -3.5F, 6.0F, 1.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(4.2352F, 7.8897F, 15.0F, 0.019F, 0.0F, 2.3646F));
		osso(p, "corpo1", "corpo1_r25", CubeListBuilder.create().texOffs(616, 94).addBox(-3.0F, 0.0F, -3.5F, 6.0F, 1.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 9.7522F, 15.0F, 0.0271F, 0.0F, 3.1416F));
		osso(p, "corpo1", "corpo1_r26", CubeListBuilder.create().texOffs(642, 94).addBox(-3.0F, 0.0F, -3.5F, 6.0F, 1.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-4.2352F, 7.8897F, 15.0F, 0.019F, 0.0F, -2.3646F));
		osso(p, "corpo1", "corpo1_r27", CubeListBuilder.create().texOffs(430, 86).addBox(-3.5F, 0.0F, -3.5F, 7.0F, 1.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-6.8528F, 3.0136F, 15.0F, 0.0095F, 0.0F, -1.8064F));
		osso(p, "corpo1", "corpo1_r28", CubeListBuilder.create().texOffs(458, 86).addBox(-3.5F, 0.0F, -3.5F, 7.0F, 1.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-6.8528F, -3.0136F, 15.0F, 0.0095F, 0.0F, -1.3352F));
		osso(p, "corpo1", "corpo1_r29", CubeListBuilder.create().texOffs(668, 94).addBox(-3.0F, 0.0F, -3.5F, 6.0F, 1.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-4.2352F, -7.8897F, 15.0F, 0.019F, 0.0F, -0.777F));
		osso(p, "corpo1", "corpo1_r30", CubeListBuilder.create().texOffs(694, 94).addBox(-3.0F, 0.0F, -3.5F, 6.0F, 1.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -9.7522F, 15.0F, 0.0271F, 0.0F, 0.0F));
		osso(p, "corpo1", "corpo2", CubeListBuilder.create().texOffs(38, 0).addBox(-0.5F, -20.0F, 0.0F, 1.0F, 20.0F, 18.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 0.0F, 18.0F));
		osso(p, "corpo2", "corpo2_r1", CubeListBuilder.create().texOffs(544, 50).addBox(-3.0F, 0.0F, -4.0F, 6.0F, 1.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(4.202F, -7.9104F, 2.25F, 0.0516F, 0.0F, 0.7822F));
		osso(p, "corpo2", "corpo2_r2", CubeListBuilder.create().texOffs(64, 50).addBox(-3.5F, 0.0F, -4.0F, 7.0F, 1.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(6.799F, -3.0215F, 2.25F, 0.0381F, 0.0F, 1.3376F));
		osso(p, "corpo2", "corpo2_r3", CubeListBuilder.create().texOffs(94, 50).addBox(-3.5F, 0.0F, -4.0F, 7.0F, 1.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(6.799F, 3.0215F, 2.25F, 0.0381F, 0.0F, 1.804F));
		osso(p, "corpo2", "corpo2_r4", CubeListBuilder.create().texOffs(572, 50).addBox(-3.0F, 0.0F, -4.0F, 6.0F, 1.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(4.202F, 7.9104F, 2.25F, 0.0516F, 0.0F, 2.3593F));
		osso(p, "corpo2", "corpo2_r5", CubeListBuilder.create().texOffs(600, 50).addBox(-3.0F, 0.0F, -4.0F, 6.0F, 1.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 9.7778F, 2.25F, 0.0637F, 0.0F, 3.1416F));
	}

	private static void parte9(Map<String, PartDefinition> p) {
		osso(p, "corpo2", "corpo2_r6", CubeListBuilder.create().texOffs(628, 50).addBox(-3.0F, 0.0F, -4.0F, 6.0F, 1.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-4.202F, 7.9104F, 2.25F, 0.0516F, 0.0F, -2.3593F));
		osso(p, "corpo2", "corpo2_r7", CubeListBuilder.create().texOffs(124, 50).addBox(-3.5F, 0.0F, -4.0F, 7.0F, 1.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-6.799F, 3.0215F, 2.25F, 0.0381F, 0.0F, -1.804F));
		osso(p, "corpo2", "corpo2_r8", CubeListBuilder.create().texOffs(154, 50).addBox(-3.5F, 0.0F, -4.0F, 7.0F, 1.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-6.799F, -3.0215F, 2.25F, 0.0381F, 0.0F, -1.3376F));
		osso(p, "corpo2", "corpo2_r9", CubeListBuilder.create().texOffs(656, 50).addBox(-3.0F, 0.0F, -4.0F, 6.0F, 1.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-4.202F, -7.9104F, 2.25F, 0.0516F, 0.0F, -0.7822F));
		osso(p, "corpo2", "corpo2_r10", CubeListBuilder.create().texOffs(684, 50).addBox(-3.0F, 0.0F, -4.0F, 6.0F, 1.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -9.7778F, 2.25F, 0.0637F, 0.0F, 0.0F));
		osso(p, "corpo2", "corpo2_r11", CubeListBuilder.create().texOffs(720, 94).addBox(-3.0F, 0.0F, -3.5F, 6.0F, 1.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(4.2978F, -8.1766F, 9.0F, 0.0208F, 0.0F, 0.7875F));
		osso(p, "corpo2", "corpo2_r12", CubeListBuilder.create().texOffs(486, 86).addBox(-3.5F, 0.0F, -3.5F, 7.0F, 1.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(6.9539F, -3.1232F, 9.0F, 0.0104F, 0.0F, 1.3399F));
		osso(p, "corpo2", "corpo2_r13", CubeListBuilder.create().texOffs(514, 86).addBox(-3.5F, 0.0F, -3.5F, 7.0F, 1.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(6.9539F, 3.1232F, 9.0F, 0.0104F, 0.0F, 1.8017F));
		osso(p, "corpo2", "corpo2_r14", CubeListBuilder.create().texOffs(746, 94).addBox(-3.0F, 0.0F, -3.5F, 6.0F, 1.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(4.2978F, 8.1766F, 9.0F, 0.0208F, 0.0F, 2.3541F));
		osso(p, "corpo2", "corpo2_r15", CubeListBuilder.create().texOffs(772, 94).addBox(-3.0F, 0.0F, -3.5F, 6.0F, 1.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 10.1068F, 9.0F, 0.0299F, 0.0F, 3.1416F));
		osso(p, "corpo2", "corpo2_r16", CubeListBuilder.create().texOffs(798, 94).addBox(-3.0F, 0.0F, -3.5F, 6.0F, 1.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-4.2978F, 8.1766F, 9.0F, 0.0208F, 0.0F, -2.3541F));
		osso(p, "corpo2", "corpo2_r17", CubeListBuilder.create().texOffs(542, 86).addBox(-3.5F, 0.0F, -3.5F, 7.0F, 1.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-6.9539F, 3.1232F, 9.0F, 0.0104F, 0.0F, -1.8017F));
		osso(p, "corpo2", "corpo2_r18", CubeListBuilder.create().texOffs(570, 86).addBox(-3.5F, 0.0F, -3.5F, 7.0F, 1.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-6.9539F, -3.1232F, 9.0F, 0.0104F, 0.0F, -1.3399F));
		osso(p, "corpo2", "corpo2_r19", CubeListBuilder.create().texOffs(824, 94).addBox(-3.0F, 0.0F, -3.5F, 6.0F, 1.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-4.2978F, -8.1766F, 9.0F, 0.0208F, 0.0F, -0.7875F));
		osso(p, "corpo2", "corpo2_r20", CubeListBuilder.create().texOffs(850, 94).addBox(-3.0F, 0.0F, -3.5F, 6.0F, 1.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -10.1068F, 9.0F, 0.0299F, 0.0F, 0.0F));
		osso(p, "corpo2", "corpo2_r21", CubeListBuilder.create().texOffs(598, 86).addBox(-3.5F, 0.0F, -3.5F, 7.0F, 1.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(4.3268F, -8.3097F, 15.0F, 0.0173F, 0.0F, 0.7922F));
		osso(p, "corpo2", "corpo2_r22", CubeListBuilder.create().texOffs(626, 86).addBox(-3.5F, 0.0F, -3.5F, 7.0F, 1.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(7.0009F, -3.174F, 15.0F, 0.0087F, 0.0F, 1.342F));
		osso(p, "corpo2", "corpo2_r23", CubeListBuilder.create().texOffs(654, 86).addBox(-3.5F, 0.0F, -3.5F, 7.0F, 1.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(7.0009F, 3.174F, 15.0F, 0.0087F, 0.0F, 1.7996F));
		osso(p, "corpo2", "corpo2_r24", CubeListBuilder.create().texOffs(682, 86).addBox(-3.5F, 0.0F, -3.5F, 7.0F, 1.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(4.3268F, 8.3097F, 15.0F, 0.0173F, 0.0F, 2.3494F));
		osso(p, "corpo2", "corpo2_r25", CubeListBuilder.create().texOffs(876, 94).addBox(-3.0F, 0.0F, -3.5F, 6.0F, 1.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 10.2714F, 15.0F, 0.025F, 0.0F, 3.1416F));
		osso(p, "corpo2", "corpo2_r26", CubeListBuilder.create().texOffs(710, 86).addBox(-3.5F, 0.0F, -3.5F, 7.0F, 1.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-4.3268F, 8.3097F, 15.0F, 0.0173F, 0.0F, -2.3494F));
		osso(p, "corpo2", "corpo2_r27", CubeListBuilder.create().texOffs(738, 86).addBox(-3.5F, 0.0F, -3.5F, 7.0F, 1.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-7.0009F, 3.174F, 15.0F, 0.0087F, 0.0F, -1.7996F));
		osso(p, "corpo2", "corpo2_r28", CubeListBuilder.create().texOffs(766, 86).addBox(-3.5F, 0.0F, -3.5F, 7.0F, 1.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-7.0009F, -3.174F, 15.0F, 0.0087F, 0.0F, -1.342F));
		osso(p, "corpo2", "corpo2_r29", CubeListBuilder.create().texOffs(794, 86).addBox(-3.5F, 0.0F, -3.5F, 7.0F, 1.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-4.3268F, -8.3097F, 15.0F, 0.0173F, 0.0F, -0.7922F));
		osso(p, "corpo2", "corpo2_r30", CubeListBuilder.create().texOffs(902, 94).addBox(-3.0F, 0.0F, -3.5F, 6.0F, 1.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -10.2714F, 15.0F, 0.025F, 0.0F, 0.0F));
		osso(p, "corpo2", "corpo3", CubeListBuilder.create().texOffs(76, 0).addBox(-0.5F, -20.0F, 0.0F, 1.0F, 20.0F, 18.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 0.0F, 18.0F));
		osso(p, "corpo3", "corpo3_r1", CubeListBuilder.create().texOffs(184, 50).addBox(-3.5F, 0.0F, -4.0F, 7.0F, 1.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(4.2833F, -8.2832F, 2.25F, 0.0446F, 0.0F, 0.7957F));
		osso(p, "corpo3", "corpo3_r2", CubeListBuilder.create().texOffs(950, 38).addBox(-4.0F, 0.0F, -4.0F, 8.0F, 1.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(6.9305F, -3.1639F, 2.25F, 0.0346F, 0.0F, 1.3435F));
		osso(p, "corpo3", "corpo3_r3", CubeListBuilder.create().texOffs(982, 38).addBox(-4.0F, 0.0F, -4.0F, 8.0F, 1.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(6.9305F, 3.1639F, 2.25F, 0.0346F, 0.0F, 1.7981F));
		osso(p, "corpo3", "corpo3_r4", CubeListBuilder.create().texOffs(214, 50).addBox(-3.5F, 0.0F, -4.0F, 7.0F, 1.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(4.2833F, 8.2832F, 2.25F, 0.0446F, 0.0F, 2.3459F));
		osso(p, "corpo3", "corpo3_r5", CubeListBuilder.create().texOffs(712, 50).addBox(-3.0F, 0.0F, -4.0F, 6.0F, 1.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 10.2386F, 2.25F, 0.054F, 0.0F, 3.1416F));
		osso(p, "corpo3", "corpo3_r6", CubeListBuilder.create().texOffs(244, 50).addBox(-3.5F, 0.0F, -4.0F, 7.0F, 1.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-4.2833F, 8.2832F, 2.25F, 0.0446F, 0.0F, -2.3459F));
		osso(p, "corpo3", "corpo3_r7", CubeListBuilder.create().texOffs(0, 50).addBox(-4.0F, 0.0F, -4.0F, 8.0F, 1.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-6.9305F, 3.1639F, 2.25F, 0.0346F, 0.0F, -1.7981F));
		osso(p, "corpo3", "corpo3_r8", CubeListBuilder.create().texOffs(32, 50).addBox(-4.0F, 0.0F, -4.0F, 8.0F, 1.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-6.9305F, -3.1639F, 2.25F, 0.0346F, 0.0F, -1.3435F));
		osso(p, "corpo3", "corpo3_r9", CubeListBuilder.create().texOffs(274, 50).addBox(-3.5F, 0.0F, -4.0F, 7.0F, 1.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-4.2833F, -8.2832F, 2.25F, 0.0446F, 0.0F, -0.7957F));
		osso(p, "corpo3", "corpo3_r10", CubeListBuilder.create().texOffs(740, 50).addBox(-3.0F, 0.0F, -4.0F, 6.0F, 1.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -10.2386F, 2.25F, 0.054F, 0.0F, 0.0F));
		osso(p, "corpo3", "corpo3_r11", CubeListBuilder.create().texOffs(928, 94).addBox(-3.0F, 0.0F, -3.5F, 6.0F, 1.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(4.3573F, -8.4534F, 9.0F, 0.0016F, 0.0F, 0.7973F));
		osso(p, "corpo3", "corpo3_r12", CubeListBuilder.create().texOffs(932, 77).addBox(-4.0F, 0.0F, -3.5F, 8.0F, 1.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(7.0502F, -3.2289F, 9.0F, 0.0004F, 0.0F, 1.3442F));
		osso(p, "corpo3", "corpo3_r13", CubeListBuilder.create().texOffs(962, 77).addBox(-4.0F, 0.0F, -3.5F, 8.0F, 1.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(7.0502F, 3.2289F, 9.0F, 0.0004F, 0.0F, 1.7974F));
		osso(p, "corpo3", "corpo3_r14", CubeListBuilder.create().texOffs(954, 94).addBox(-3.0F, 0.0F, -3.5F, 6.0F, 1.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(4.3573F, 8.4534F, 9.0F, 0.0016F, 0.0F, 2.3443F));
	}

	private static void parte10(Map<String, PartDefinition> p) {
		osso(p, "corpo3", "corpo3_r15", CubeListBuilder.create().texOffs(980, 94).addBox(-3.0F, 0.0F, -3.5F, 6.0F, 1.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 10.449F, 9.0F, 0.0026F, 0.0F, 3.1416F));
		osso(p, "corpo3", "corpo3_r16", CubeListBuilder.create().texOffs(0, 102).addBox(-3.0F, 0.0F, -3.5F, 6.0F, 1.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-4.3573F, 8.4534F, 9.0F, 0.0016F, 0.0F, -2.3443F));
		osso(p, "corpo3", "corpo3_r17", CubeListBuilder.create().texOffs(992, 77).addBox(-4.0F, 0.0F, -3.5F, 8.0F, 1.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-7.0502F, 3.2289F, 9.0F, 0.0004F, 0.0F, -1.7974F));
		osso(p, "corpo3", "corpo3_r18", CubeListBuilder.create().texOffs(0, 86).addBox(-4.0F, 0.0F, -3.5F, 8.0F, 1.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-7.0502F, -3.2289F, 9.0F, 0.0004F, 0.0F, -1.3442F));
		osso(p, "corpo3", "corpo3_r19", CubeListBuilder.create().texOffs(26, 102).addBox(-3.0F, 0.0F, -3.5F, 6.0F, 1.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-4.3573F, -8.4534F, 9.0F, 0.0016F, 0.0F, -0.7973F));
		osso(p, "corpo3", "corpo3_r20", CubeListBuilder.create().texOffs(52, 102).addBox(-3.0F, 0.0F, -3.5F, 6.0F, 1.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -10.449F, 9.0F, 0.0026F, 0.0F, 0.0F));
		osso(p, "corpo3", "corpo3_r21", CubeListBuilder.create().texOffs(78, 102).addBox(-3.0F, 0.0F, -3.5F, 6.0F, 1.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(4.3395F, -8.4311F, 15.0F, -0.011F, 0.0F, 0.798F));
		osso(p, "corpo3", "corpo3_r22", CubeListBuilder.create().texOffs(30, 86).addBox(-4.0F, 0.0F, -3.5F, 8.0F, 1.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(7.0215F, -3.2204F, 15.0F, -0.0104F, 0.0F, 1.3446F));
		osso(p, "corpo3", "corpo3_r23", CubeListBuilder.create().texOffs(60, 86).addBox(-4.0F, 0.0F, -3.5F, 8.0F, 1.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(7.0215F, 3.2204F, 15.0F, -0.0104F, 0.0F, 1.797F));
		osso(p, "corpo3", "corpo3_r24", CubeListBuilder.create().texOffs(104, 102).addBox(-3.0F, 0.0F, -3.5F, 6.0F, 1.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(4.3395F, 8.4311F, 15.0F, -0.011F, 0.0F, 2.3436F));
		osso(p, "corpo3", "corpo3_r25", CubeListBuilder.create().texOffs(130, 102).addBox(-3.0F, 0.0F, -3.5F, 6.0F, 1.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 10.4214F, 15.0F, -0.0117F, 0.0F, 3.1416F));
		osso(p, "corpo3", "corpo3_r26", CubeListBuilder.create().texOffs(156, 102).addBox(-3.0F, 0.0F, -3.5F, 6.0F, 1.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-4.3395F, 8.4311F, 15.0F, -0.011F, 0.0F, -2.3436F));
		osso(p, "corpo3", "corpo3_r27", CubeListBuilder.create().texOffs(90, 86).addBox(-4.0F, 0.0F, -3.5F, 8.0F, 1.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-7.0215F, 3.2204F, 15.0F, -0.0104F, 0.0F, -1.797F));
		osso(p, "corpo3", "corpo3_r28", CubeListBuilder.create().texOffs(120, 86).addBox(-4.0F, 0.0F, -3.5F, 8.0F, 1.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-7.0215F, -3.2204F, 15.0F, -0.0104F, 0.0F, -1.3446F));
		osso(p, "corpo3", "corpo3_r29", CubeListBuilder.create().texOffs(182, 102).addBox(-3.0F, 0.0F, -3.5F, 6.0F, 1.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-4.3395F, -8.4311F, 15.0F, -0.011F, 0.0F, -0.798F));
		osso(p, "corpo3", "corpo3_r30", CubeListBuilder.create().texOffs(208, 102).addBox(-3.0F, 0.0F, -3.5F, 6.0F, 1.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -10.4214F, 15.0F, -0.0117F, 0.0F, 0.0F));
		osso(p, "corpo3", "corpo4", CubeListBuilder.create().texOffs(114, 0).addBox(-0.5F, -20.0F, 0.0F, 1.0F, 20.0F, 18.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 0.0F, 18.0F));
		osso(p, "corpo4", "corpo4_r1", CubeListBuilder.create().texOffs(768, 50).addBox(-3.0F, 0.0F, -4.0F, 6.0F, 1.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(4.2197F, -8.2191F, 2.25F, 0.0181F, 0.0F, 0.7993F));
		osso(p, "corpo4", "corpo4_r2", CubeListBuilder.create().texOffs(304, 50).addBox(-3.5F, 0.0F, -4.0F, 7.0F, 1.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(6.8277F, -3.1394F, 2.25F, 0.0134F, 0.0F, 1.3451F));
		osso(p, "corpo4", "corpo4_r3", CubeListBuilder.create().texOffs(334, 50).addBox(-3.5F, 0.0F, -4.0F, 7.0F, 1.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(6.8277F, 3.1394F, 2.25F, 0.0134F, 0.0F, 1.7965F));
		osso(p, "corpo4", "corpo4_r4", CubeListBuilder.create().texOffs(796, 50).addBox(-3.0F, 0.0F, -4.0F, 6.0F, 1.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(4.2197F, 8.2191F, 2.25F, 0.0181F, 0.0F, 2.3423F));
		osso(p, "corpo4", "corpo4_r5", CubeListBuilder.create().texOffs(824, 50).addBox(-3.0F, 0.0F, -4.0F, 6.0F, 1.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 10.1593F, 2.25F, 0.0226F, 0.0F, 3.1416F));
		osso(p, "corpo4", "corpo4_r6", CubeListBuilder.create().texOffs(852, 50).addBox(-3.0F, 0.0F, -4.0F, 6.0F, 1.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-4.2197F, 8.2191F, 2.25F, 0.0181F, 0.0F, -2.3423F));
		osso(p, "corpo4", "corpo4_r7", CubeListBuilder.create().texOffs(364, 50).addBox(-3.5F, 0.0F, -4.0F, 7.0F, 1.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-6.8277F, 3.1394F, 2.25F, 0.0134F, 0.0F, -1.7965F));
		osso(p, "corpo4", "corpo4_r8", CubeListBuilder.create().texOffs(394, 50).addBox(-3.5F, 0.0F, -4.0F, 7.0F, 1.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-6.8277F, -3.1394F, 2.25F, 0.0134F, 0.0F, -1.3451F));
		osso(p, "corpo4", "corpo4_r9", CubeListBuilder.create().texOffs(880, 50).addBox(-3.0F, 0.0F, -4.0F, 6.0F, 1.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-4.2197F, -8.2191F, 2.25F, 0.0181F, 0.0F, -0.7993F));
		osso(p, "corpo4", "corpo4_r10", CubeListBuilder.create().texOffs(908, 50).addBox(-3.0F, 0.0F, -4.0F, 6.0F, 1.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -10.1593F, 2.25F, 0.0226F, 0.0F, 0.0F));
		osso(p, "corpo4", "corpo4_r11", CubeListBuilder.create().texOffs(234, 102).addBox(-3.0F, 0.0F, -3.5F, 6.0F, 1.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(4.1962F, -8.2069F, 9.0F, -0.0311F, 0.0F, 0.8013F));
		osso(p, "corpo4", "corpo4_r12", CubeListBuilder.create().texOffs(822, 86).addBox(-3.5F, 0.0F, -3.5F, 7.0F, 1.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(6.7896F, -3.1348F, 9.0F, -0.0294F, 0.0F, 1.346F));
		osso(p, "corpo4", "corpo4_r13", CubeListBuilder.create().texOffs(850, 86).addBox(-3.5F, 0.0F, -3.5F, 7.0F, 1.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(6.7896F, 3.1348F, 9.0F, -0.0294F, 0.0F, 1.7956F));
		osso(p, "corpo4", "corpo4_r14", CubeListBuilder.create().texOffs(260, 102).addBox(-3.0F, 0.0F, -3.5F, 6.0F, 1.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(4.1962F, 8.2069F, 9.0F, -0.0311F, 0.0F, 2.3403F));
		osso(p, "corpo4", "corpo4_r15", CubeListBuilder.create().texOffs(286, 102).addBox(-3.0F, 0.0F, -3.5F, 6.0F, 1.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 10.1443F, 9.0F, -0.0332F, 0.0F, 3.1416F));
		osso(p, "corpo4", "corpo4_r16", CubeListBuilder.create().texOffs(312, 102).addBox(-3.0F, 0.0F, -3.5F, 6.0F, 1.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-4.1962F, 8.2069F, 9.0F, -0.0311F, 0.0F, -2.3403F));
		osso(p, "corpo4", "corpo4_r17", CubeListBuilder.create().texOffs(878, 86).addBox(-3.5F, 0.0F, -3.5F, 7.0F, 1.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-6.7896F, 3.1348F, 9.0F, -0.0294F, 0.0F, -1.7956F));
		osso(p, "corpo4", "corpo4_r18", CubeListBuilder.create().texOffs(906, 86).addBox(-3.5F, 0.0F, -3.5F, 7.0F, 1.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-6.7896F, -3.1348F, 9.0F, -0.0294F, 0.0F, -1.346F));
		osso(p, "corpo4", "corpo4_r19", CubeListBuilder.create().texOffs(338, 102).addBox(-3.0F, 0.0F, -3.5F, 6.0F, 1.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-4.1962F, -8.2069F, 9.0F, -0.0311F, 0.0F, -0.8013F));
		osso(p, "corpo4", "corpo4_r20", CubeListBuilder.create().texOffs(364, 102).addBox(-3.0F, 0.0F, -3.5F, 6.0F, 1.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -10.1443F, 9.0F, -0.0332F, 0.0F, 0.0F));
		osso(p, "corpo4", "corpo4_r21", CubeListBuilder.create().texOffs(390, 102).addBox(-3.0F, 0.0F, -3.5F, 6.0F, 1.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(4.082F, -8.0283F, 15.0F, -0.0377F, 0.0F, 0.8041F));
		osso(p, "corpo4", "corpo4_r22", CubeListBuilder.create().texOffs(934, 86).addBox(-3.5F, 0.0F, -3.5F, 7.0F, 1.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(6.6048F, -3.0665F, 15.0F, -0.0357F, 0.0F, 1.3472F));
		osso(p, "corpo4", "corpo4_r23", CubeListBuilder.create().texOffs(962, 86).addBox(-3.5F, 0.0F, -3.5F, 7.0F, 1.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(6.6048F, 3.0665F, 15.0F, -0.0357F, 0.0F, 1.7944F));
	}

	private static void parte11(Map<String, PartDefinition> p) {
		osso(p, "corpo4", "corpo4_r24", CubeListBuilder.create().texOffs(416, 102).addBox(-3.0F, 0.0F, -3.5F, 6.0F, 1.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(4.082F, 8.0283F, 15.0F, -0.0377F, 0.0F, 2.3375F));
		osso(p, "corpo4", "corpo4_r25", CubeListBuilder.create().texOffs(312, 110).addBox(-2.5F, 0.0F, -3.5F, 5.0F, 1.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 9.9235F, 15.0F, -0.0403F, 0.0F, 3.1416F));
		osso(p, "corpo4", "corpo4_r26", CubeListBuilder.create().texOffs(442, 102).addBox(-3.0F, 0.0F, -3.5F, 6.0F, 1.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-4.082F, 8.0283F, 15.0F, -0.0377F, 0.0F, -2.3375F));
		osso(p, "corpo4", "corpo4_r27", CubeListBuilder.create().texOffs(990, 86).addBox(-3.5F, 0.0F, -3.5F, 7.0F, 1.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-6.6048F, 3.0665F, 15.0F, -0.0357F, 0.0F, -1.7944F));
		osso(p, "corpo4", "corpo4_r28", CubeListBuilder.create().texOffs(0, 94).addBox(-3.5F, 0.0F, -3.5F, 7.0F, 1.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-6.6048F, -3.0665F, 15.0F, -0.0357F, 0.0F, -1.3472F));
		osso(p, "corpo4", "corpo4_r29", CubeListBuilder.create().texOffs(468, 102).addBox(-3.0F, 0.0F, -3.5F, 6.0F, 1.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-4.082F, -8.0283F, 15.0F, -0.0377F, 0.0F, -0.8041F));
		osso(p, "corpo4", "corpo4_r30", CubeListBuilder.create().texOffs(336, 110).addBox(-2.5F, 0.0F, -3.5F, 5.0F, 1.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -9.9235F, 15.0F, -0.0403F, 0.0F, 0.0F));
		osso(p, "corpo4", "corpo5", CubeListBuilder.create().texOffs(152, 0).addBox(-0.5F, -20.0F, 0.0F, 1.0F, 20.0F, 18.0F, new CubeDeformation(0.0F)).texOffs(304, 0).addBox(-0.5F, 0.0F, 0.0F, 1.0F, 17.0F, 18.0F, new CubeDeformation(0.0F)),
				PartPose.offset(0.0F, 0.0F, 18.0F));
		osso(p, "corpo5", "corpo5_r1", CubeListBuilder.create().texOffs(936, 50).addBox(-3.0F, 0.0F, -4.0F, 6.0F, 1.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(3.8893F, -7.7022F, 2.25F, 0.0F, 0.0F, 0.8076F));
		osso(p, "corpo5", "corpo5_r2", CubeListBuilder.create().texOffs(424, 50).addBox(-3.5F, 0.0F, -4.0F, 7.0F, 1.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(6.293F, -2.942F, 2.25F, -0.0038F, 0.0F, 1.3487F));
		osso(p, "corpo5", "corpo5_r3", CubeListBuilder.create().texOffs(454, 50).addBox(-3.5F, 0.0F, -4.0F, 7.0F, 1.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(6.293F, 2.942F, 2.25F, -0.0038F, 0.0F, 1.7929F));
		osso(p, "corpo5", "corpo5_r4", CubeListBuilder.create().texOffs(964, 50).addBox(-3.0F, 0.0F, -4.0F, 6.0F, 1.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(3.8893F, 7.7022F, 2.25F, 0.0F, 0.0F, 2.334F));
		osso(p, "corpo5", "corpo5_r5", CubeListBuilder.create().texOffs(364, 59).addBox(-2.5F, 0.0F, -4.0F, 5.0F, 1.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 9.5205F, 2.25F, 0.0032F, 0.0F, 3.1416F));
		osso(p, "corpo5", "corpo5_r6", CubeListBuilder.create().texOffs(992, 50).addBox(-3.0F, 0.0F, -4.0F, 6.0F, 1.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-3.8893F, 7.7022F, 2.25F, 0.0F, 0.0F, -2.334F));
		osso(p, "corpo5", "corpo5_r7", CubeListBuilder.create().texOffs(484, 50).addBox(-3.5F, 0.0F, -4.0F, 7.0F, 1.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-6.293F, 2.942F, 2.25F, -0.0038F, 0.0F, -1.7929F));
		osso(p, "corpo5", "corpo5_r8", CubeListBuilder.create().texOffs(514, 50).addBox(-3.5F, 0.0F, -4.0F, 7.0F, 1.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-6.293F, -2.942F, 2.25F, -0.0038F, 0.0F, -1.3487F));
		osso(p, "corpo5", "corpo5_r9", CubeListBuilder.create().texOffs(0, 59).addBox(-3.0F, 0.0F, -4.0F, 6.0F, 1.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-3.8893F, -7.7022F, 2.25F, 0.0F, 0.0F, -0.8076F));
		osso(p, "corpo5", "corpo5_r10", CubeListBuilder.create().texOffs(390, 59).addBox(-2.5F, 0.0F, -4.0F, 5.0F, 1.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -9.5205F, 2.25F, 0.0032F, 0.0F, 0.0F));
		osso(p, "corpo5", "corpo5_r11", CubeListBuilder.create().texOffs(494, 102).addBox(-3.0F, 0.0F, -3.5F, 6.0F, 1.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(3.8064F, -7.5973F, 9.0F, -0.044F, 0.0F, 0.8115F));
		osso(p, "corpo5", "corpo5_r12", CubeListBuilder.create().texOffs(28, 94).addBox(-3.5F, 0.0F, -3.5F, 7.0F, 1.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(6.1589F, -2.9019F, 9.0F, -0.0417F, 0.0F, 1.3504F));
		osso(p, "corpo5", "corpo5_r13", CubeListBuilder.create().texOffs(56, 94).addBox(-3.5F, 0.0F, -3.5F, 7.0F, 1.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(6.1589F, 2.9019F, 9.0F, -0.0417F, 0.0F, 1.7912F));
		osso(p, "corpo5", "corpo5_r14", CubeListBuilder.create().texOffs(520, 102).addBox(-3.0F, 0.0F, -3.5F, 6.0F, 1.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(3.8064F, 7.5973F, 9.0F, -0.044F, 0.0F, 2.3301F));
		osso(p, "corpo5", "corpo5_r15", CubeListBuilder.create().texOffs(360, 110).addBox(-2.5F, 0.0F, -3.5F, 5.0F, 1.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 9.3907F, 9.0F, -0.0472F, 0.0F, 3.1416F));
		osso(p, "corpo5", "corpo5_r16", CubeListBuilder.create().texOffs(546, 102).addBox(-3.0F, 0.0F, -3.5F, 6.0F, 1.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-3.8064F, 7.5973F, 9.0F, -0.044F, 0.0F, -2.3301F));
		osso(p, "corpo5", "corpo5_r17", CubeListBuilder.create().texOffs(84, 94).addBox(-3.5F, 0.0F, -3.5F, 7.0F, 1.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-6.1589F, 2.9019F, 9.0F, -0.0417F, 0.0F, -1.7912F));
		osso(p, "corpo5", "corpo5_r18", CubeListBuilder.create().texOffs(112, 94).addBox(-3.5F, 0.0F, -3.5F, 7.0F, 1.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-6.1589F, -2.9019F, 9.0F, -0.0417F, 0.0F, -1.3504F));
		osso(p, "corpo5", "corpo5_r19", CubeListBuilder.create().texOffs(572, 102).addBox(-3.0F, 0.0F, -3.5F, 6.0F, 1.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-3.8064F, -7.5973F, 9.0F, -0.044F, 0.0F, -0.8115F));
		osso(p, "corpo5", "corpo5_r20", CubeListBuilder.create().texOffs(384, 110).addBox(-2.5F, 0.0F, -3.5F, 5.0F, 1.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -9.3907F, 9.0F, -0.0472F, 0.0F, 0.0F));
		osso(p, "corpo5", "corpo5_r21", CubeListBuilder.create().texOffs(598, 102).addBox(-3.0F, 0.0F, -3.5F, 6.0F, 1.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(3.6601F, -7.3685F, 15.0F, -0.0438F, 0.0F, 0.8158F));
		osso(p, "corpo5", "corpo5_r22", CubeListBuilder.create().texOffs(140, 94).addBox(-3.5F, 0.0F, -3.5F, 7.0F, 1.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(5.9222F, -2.8145F, 15.0F, -0.0416F, 0.0F, 1.3522F));
		osso(p, "corpo5", "corpo5_r23", CubeListBuilder.create().texOffs(168, 94).addBox(-3.5F, 0.0F, -3.5F, 7.0F, 1.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(5.9222F, 2.8145F, 15.0F, -0.0416F, 0.0F, 1.7894F));
		osso(p, "corpo5", "corpo5_r24", CubeListBuilder.create().texOffs(624, 102).addBox(-3.0F, 0.0F, -3.5F, 6.0F, 1.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(3.6601F, 7.3685F, 15.0F, -0.0438F, 0.0F, 2.3258F));
		osso(p, "corpo5", "corpo5_r25", CubeListBuilder.create().texOffs(408, 110).addBox(-2.5F, 0.0F, -3.5F, 5.0F, 1.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 9.1079F, 15.0F, -0.047F, 0.0F, 3.1416F));
		osso(p, "corpo5", "corpo5_r26", CubeListBuilder.create().texOffs(650, 102).addBox(-3.0F, 0.0F, -3.5F, 6.0F, 1.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-3.6601F, 7.3685F, 15.0F, -0.0438F, 0.0F, -2.3258F));
		osso(p, "corpo5", "corpo5_r27", CubeListBuilder.create().texOffs(196, 94).addBox(-3.5F, 0.0F, -3.5F, 7.0F, 1.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-5.9222F, 2.8145F, 15.0F, -0.0416F, 0.0F, -1.7894F));
		osso(p, "corpo5", "corpo5_r28", CubeListBuilder.create().texOffs(224, 94).addBox(-3.5F, 0.0F, -3.5F, 7.0F, 1.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-5.9222F, -2.8145F, 15.0F, -0.0416F, 0.0F, -1.3522F));
		osso(p, "corpo5", "corpo5_r29", CubeListBuilder.create().texOffs(676, 102).addBox(-3.0F, 0.0F, -3.5F, 6.0F, 1.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-3.6601F, -7.3685F, 15.0F, -0.0438F, 0.0F, -0.8158F));
		osso(p, "corpo5", "corpo5_r30", CubeListBuilder.create().texOffs(432, 110).addBox(-2.5F, 0.0F, -3.5F, 5.0F, 1.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -9.1079F, 15.0F, -0.047F, 0.0F, 0.0F));
		osso(p, "corpo5", "corpo6", CubeListBuilder.create().texOffs(190, 0).addBox(-0.5F, -19.0F, 0.0F, 1.0F, 19.0F, 18.0F, new CubeDeformation(0.0F)).texOffs(380, 0).addBox(-0.5F, 0.0F, 0.0F, 1.0F, 16.0F, 18.0F, new CubeDeformation(0.0F)),
				PartPose.offset(0.0F, 0.0F, 18.0F));
		osso(p, "corpo6", "corpo6_r1", CubeListBuilder.create().texOffs(416, 59).addBox(-2.5F, 0.0F, -4.0F, 5.0F, 1.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(3.4644F, -7.0377F, 2.25F, -0.0028F, 0.0F, 0.8203F));
	}

	private static void parte12(Map<String, PartDefinition> p) {
		osso(p, "corpo6", "corpo6_r2", CubeListBuilder.create().texOffs(28, 59).addBox(-3.0F, 0.0F, -4.0F, 6.0F, 1.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(5.6056F, -2.6882F, 2.25F, -0.0063F, 0.0F, 1.3541F));
		osso(p, "corpo6", "corpo6_r3", CubeListBuilder.create().texOffs(56, 59).addBox(-3.0F, 0.0F, -4.0F, 6.0F, 1.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(5.6056F, 2.6882F, 2.25F, -0.0063F, 0.0F, 1.7875F));
		osso(p, "corpo6", "corpo6_r4", CubeListBuilder.create().texOffs(442, 59).addBox(-2.5F, 0.0F, -4.0F, 5.0F, 1.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(3.4644F, 7.0377F, 2.25F, -0.0028F, 0.0F, 2.3213F));
		osso(p, "corpo6", "corpo6_r5", CubeListBuilder.create().texOffs(468, 59).addBox(-2.5F, 0.0F, -4.0F, 5.0F, 1.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 8.6991F, 2.25F, 0.0003F, 0.0F, 3.1416F));
		osso(p, "corpo6", "corpo6_r6", CubeListBuilder.create().texOffs(494, 59).addBox(-2.5F, 0.0F, -4.0F, 5.0F, 1.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-3.4644F, 7.0377F, 2.25F, -0.0028F, 0.0F, -2.3213F));
		osso(p, "corpo6", "corpo6_r7", CubeListBuilder.create().texOffs(84, 59).addBox(-3.0F, 0.0F, -4.0F, 6.0F, 1.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-5.6056F, 2.6882F, 2.25F, -0.0063F, 0.0F, -1.7875F));
		osso(p, "corpo6", "corpo6_r8", CubeListBuilder.create().texOffs(112, 59).addBox(-3.0F, 0.0F, -4.0F, 6.0F, 1.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-5.6056F, -2.6882F, 2.25F, -0.0063F, 0.0F, -1.3541F));
		osso(p, "corpo6", "corpo6_r9", CubeListBuilder.create().texOffs(520, 59).addBox(-2.5F, 0.0F, -4.0F, 5.0F, 1.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-3.4644F, -7.0377F, 2.25F, -0.0028F, 0.0F, -0.8203F));
		osso(p, "corpo6", "corpo6_r10", CubeListBuilder.create().texOffs(546, 59).addBox(-2.5F, 0.0F, -4.0F, 5.0F, 1.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -8.6991F, 2.25F, 0.0003F, 0.0F, 0.0F));
		osso(p, "corpo6", "corpo6_r11", CubeListBuilder.create().texOffs(456, 110).addBox(-2.5F, 0.0F, -3.5F, 5.0F, 1.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(3.3883F, -6.9433F, 9.0F, -0.0365F, 0.0F, 0.8246F));
		osso(p, "corpo6", "corpo6_r12", CubeListBuilder.create().texOffs(702, 102).addBox(-3.0F, 0.0F, -3.5F, 6.0F, 1.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(5.4824F, -2.6521F, 9.0F, -0.0347F, 0.0F, 1.3559F));
		osso(p, "corpo6", "corpo6_r13", CubeListBuilder.create().texOffs(728, 102).addBox(-3.0F, 0.0F, -3.5F, 6.0F, 1.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(5.4824F, 2.6521F, 9.0F, -0.0347F, 0.0F, 1.7857F));
		osso(p, "corpo6", "corpo6_r14", CubeListBuilder.create().texOffs(480, 110).addBox(-2.5F, 0.0F, -3.5F, 5.0F, 1.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(3.3883F, 6.9433F, 9.0F, -0.0365F, 0.0F, 2.317F));
		osso(p, "corpo6", "corpo6_r15", CubeListBuilder.create().texOffs(504, 110).addBox(-2.5F, 0.0F, -3.5F, 5.0F, 1.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 8.5824F, 9.0F, -0.0393F, 0.0F, 3.1416F));
		osso(p, "corpo6", "corpo6_r16", CubeListBuilder.create().texOffs(528, 110).addBox(-2.5F, 0.0F, -3.5F, 5.0F, 1.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-3.3883F, 6.9433F, 9.0F, -0.0365F, 0.0F, -2.317F));
		osso(p, "corpo6", "corpo6_r17", CubeListBuilder.create().texOffs(754, 102).addBox(-3.0F, 0.0F, -3.5F, 6.0F, 1.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-5.4824F, 2.6521F, 9.0F, -0.0347F, 0.0F, -1.7857F));
		osso(p, "corpo6", "corpo6_r18", CubeListBuilder.create().texOffs(780, 102).addBox(-3.0F, 0.0F, -3.5F, 6.0F, 1.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-5.4824F, -2.6521F, 9.0F, -0.0347F, 0.0F, -1.3559F));
		osso(p, "corpo6", "corpo6_r19", CubeListBuilder.create().texOffs(552, 110).addBox(-2.5F, 0.0F, -3.5F, 5.0F, 1.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-3.3883F, -6.9433F, 9.0F, -0.0365F, 0.0F, -0.8246F));
		osso(p, "corpo6", "corpo6_r20", CubeListBuilder.create().texOffs(576, 110).addBox(-2.5F, 0.0F, -3.5F, 5.0F, 1.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -8.5824F, 9.0F, -0.0393F, 0.0F, 0.0F));
		osso(p, "corpo6", "corpo6_r21", CubeListBuilder.create().texOffs(600, 110).addBox(-2.5F, 0.0F, -3.5F, 5.0F, 1.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(3.2779F, -6.7706F, 15.0F, -0.0295F, 0.0F, 0.8286F));
		osso(p, "corpo6", "corpo6_r22", CubeListBuilder.create().texOffs(806, 102).addBox(-3.0F, 0.0F, -3.5F, 6.0F, 1.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(5.3038F, -2.5862F, 15.0F, -0.0281F, 0.0F, 1.3576F));
		osso(p, "corpo6", "corpo6_r23", CubeListBuilder.create().texOffs(832, 102).addBox(-3.0F, 0.0F, -3.5F, 6.0F, 1.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(5.3038F, 2.5862F, 15.0F, -0.0281F, 0.0F, 1.784F));
		osso(p, "corpo6", "corpo6_r24", CubeListBuilder.create().texOffs(624, 110).addBox(-2.5F, 0.0F, -3.5F, 5.0F, 1.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(3.2779F, 6.7706F, 15.0F, -0.0295F, 0.0F, 2.313F));
		osso(p, "corpo6", "corpo6_r25", CubeListBuilder.create().texOffs(648, 110).addBox(-2.5F, 0.0F, -3.5F, 5.0F, 1.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 8.369F, 15.0F, -0.0318F, 0.0F, 3.1416F));
		osso(p, "corpo6", "corpo6_r26", CubeListBuilder.create().texOffs(672, 110).addBox(-2.5F, 0.0F, -3.5F, 5.0F, 1.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-3.2779F, 6.7706F, 15.0F, -0.0295F, 0.0F, -2.313F));
		osso(p, "corpo6", "corpo6_r27", CubeListBuilder.create().texOffs(858, 102).addBox(-3.0F, 0.0F, -3.5F, 6.0F, 1.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-5.3038F, 2.5862F, 15.0F, -0.0281F, 0.0F, -1.784F));
		osso(p, "corpo6", "corpo6_r28", CubeListBuilder.create().texOffs(884, 102).addBox(-3.0F, 0.0F, -3.5F, 6.0F, 1.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-5.3038F, -2.5862F, 15.0F, -0.0281F, 0.0F, -1.3576F));
		osso(p, "corpo6", "corpo6_r29", CubeListBuilder.create().texOffs(696, 110).addBox(-2.5F, 0.0F, -3.5F, 5.0F, 1.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-3.2779F, -6.7706F, 15.0F, -0.0295F, 0.0F, -0.8286F));
		osso(p, "corpo6", "corpo6_r30", CubeListBuilder.create().texOffs(720, 110).addBox(-2.5F, 0.0F, -3.5F, 5.0F, 1.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -8.369F, 15.0F, -0.0318F, 0.0F, 0.0F));
		osso(p, "corpo6", "corpo7", CubeListBuilder.create().texOffs(228, 0).addBox(-0.5F, -18.0F, 0.0F, 1.0F, 18.0F, 18.0F, new CubeDeformation(0.0F)).texOffs(418, 0).addBox(-0.5F, 0.0F, 0.0F, 1.0F, 15.0F, 18.0F, new CubeDeformation(0.0F)),
				PartPose.offset(0.0F, 0.0F, 18.0F));
		osso(p, "corpo7", "corpo7_r1", CubeListBuilder.create().texOffs(572, 59).addBox(-2.5F, 0.0F, -4.0F, 5.0F, 1.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(3.1462F, -6.5399F, 2.25F, 0.0113F, 0.0F, 0.8317F));
		osso(p, "corpo7", "corpo7_r2", CubeListBuilder.create().texOffs(140, 59).addBox(-3.0F, 0.0F, -4.0F, 6.0F, 1.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(5.0906F, -2.498F, 2.25F, 0.0071F, 0.0F, 1.3589F));
		osso(p, "corpo7", "corpo7_r3", CubeListBuilder.create().texOffs(168, 59).addBox(-3.0F, 0.0F, -4.0F, 6.0F, 1.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(5.0906F, 2.498F, 2.25F, 0.0071F, 0.0F, 1.7827F));
		osso(p, "corpo7", "corpo7_r4", CubeListBuilder.create().texOffs(598, 59).addBox(-2.5F, 0.0F, -4.0F, 5.0F, 1.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(3.1462F, 6.5399F, 2.25F, 0.0113F, 0.0F, 2.3098F));
		osso(p, "corpo7", "corpo7_r5", CubeListBuilder.create().texOffs(182, 68).addBox(-2.0F, 0.0F, -4.0F, 4.0F, 1.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 8.0838F, 2.25F, 0.0156F, 0.0F, 3.1416F));
		osso(p, "corpo7", "corpo7_r6", CubeListBuilder.create().texOffs(624, 59).addBox(-2.5F, 0.0F, -4.0F, 5.0F, 1.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-3.1462F, 6.5399F, 2.25F, 0.0113F, 0.0F, -2.3098F));
		osso(p, "corpo7", "corpo7_r7", CubeListBuilder.create().texOffs(196, 59).addBox(-3.0F, 0.0F, -4.0F, 6.0F, 1.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-5.0906F, 2.498F, 2.25F, 0.0071F, 0.0F, -1.7827F));
		osso(p, "corpo7", "corpo7_r8", CubeListBuilder.create().texOffs(224, 59).addBox(-3.0F, 0.0F, -4.0F, 6.0F, 1.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-5.0906F, -2.498F, 2.25F, 0.0071F, 0.0F, -1.3589F));
		osso(p, "corpo7", "corpo7_r9", CubeListBuilder.create().texOffs(650, 59).addBox(-2.5F, 0.0F, -4.0F, 5.0F, 1.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-3.1462F, -6.5399F, 2.25F, 0.0113F, 0.0F, -0.8317F));
		osso(p, "corpo7", "corpo7_r10", CubeListBuilder.create().texOffs(206, 68).addBox(-2.0F, 0.0F, -4.0F, 4.0F, 1.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -8.0838F, 2.25F, 0.0156F, 0.0F, 0.0F));
	}

	private static void parte13(Map<String, PartDefinition> p) {
		osso(p, "corpo7", "corpo7_r11", CubeListBuilder.create().texOffs(744, 110).addBox(-2.5F, 0.0F, -3.5F, 5.0F, 1.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(3.1459F, -6.5642F, 9.0F, -0.0088F, 0.0F, 0.8336F));
		osso(p, "corpo7", "corpo7_r12", CubeListBuilder.create().texOffs(910, 102).addBox(-3.0F, 0.0F, -3.5F, 6.0F, 1.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(5.0902F, -2.5073F, 9.0F, -0.0084F, 0.0F, 1.3597F));
		osso(p, "corpo7", "corpo7_r13", CubeListBuilder.create().texOffs(936, 102).addBox(-3.0F, 0.0F, -3.5F, 6.0F, 1.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(5.0902F, 2.5073F, 9.0F, -0.0084F, 0.0F, 1.7819F));
		osso(p, "corpo7", "corpo7_r14", CubeListBuilder.create().texOffs(768, 110).addBox(-2.5F, 0.0F, -3.5F, 5.0F, 1.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(3.1459F, 6.5642F, 9.0F, -0.0088F, 0.0F, 2.308F));
		osso(p, "corpo7", "corpo7_r15", CubeListBuilder.create().texOffs(312, 118).addBox(-2.0F, 0.0F, -3.5F, 4.0F, 1.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 8.1137F, 9.0F, -0.0095F, 0.0F, 3.1416F));
		osso(p, "corpo7", "corpo7_r16", CubeListBuilder.create().texOffs(792, 110).addBox(-2.5F, 0.0F, -3.5F, 5.0F, 1.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-3.1459F, 6.5642F, 9.0F, -0.0088F, 0.0F, -2.308F));
		osso(p, "corpo7", "corpo7_r17", CubeListBuilder.create().texOffs(962, 102).addBox(-3.0F, 0.0F, -3.5F, 6.0F, 1.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-5.0902F, 2.5073F, 9.0F, -0.0084F, 0.0F, -1.7819F));
		osso(p, "corpo7", "corpo7_r18", CubeListBuilder.create().texOffs(988, 102).addBox(-3.0F, 0.0F, -3.5F, 6.0F, 1.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-5.0902F, -2.5073F, 9.0F, -0.0084F, 0.0F, -1.3597F));
		osso(p, "corpo7", "corpo7_r19", CubeListBuilder.create().texOffs(816, 110).addBox(-2.5F, 0.0F, -3.5F, 5.0F, 1.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-3.1459F, -6.5642F, 9.0F, -0.0088F, 0.0F, -0.8336F));
		osso(p, "corpo7", "corpo7_r20", CubeListBuilder.create().texOffs(334, 118).addBox(-2.0F, 0.0F, -3.5F, 4.0F, 1.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -8.1137F, 9.0F, -0.0095F, 0.0F, 0.0F));
		osso(p, "corpo7", "corpo7_r21", CubeListBuilder.create().texOffs(840, 110).addBox(-2.5F, 0.0F, -3.5F, 5.0F, 1.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(3.1132F, -6.5141F, 15.0F, -0.0105F, 0.0F, 0.835F));
		osso(p, "corpo7", "corpo7_r22", CubeListBuilder.create().texOffs(0, 110).addBox(-3.0F, 0.0F, -3.5F, 6.0F, 1.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(5.0373F, -2.4882F, 15.0F, -0.0102F, 0.0F, 1.3602F));
		osso(p, "corpo7", "corpo7_r23", CubeListBuilder.create().texOffs(26, 110).addBox(-3.0F, 0.0F, -3.5F, 6.0F, 1.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(5.0373F, 2.4882F, 15.0F, -0.0102F, 0.0F, 1.7814F));
		osso(p, "corpo7", "corpo7_r24", CubeListBuilder.create().texOffs(864, 110).addBox(-2.5F, 0.0F, -3.5F, 5.0F, 1.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(3.1132F, 6.5141F, 15.0F, -0.0105F, 0.0F, 2.3066F));
		osso(p, "corpo7", "corpo7_r25", CubeListBuilder.create().texOffs(356, 118).addBox(-2.0F, 0.0F, -3.5F, 4.0F, 1.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 8.0519F, 15.0F, -0.0111F, 0.0F, 3.1416F));
		osso(p, "corpo7", "corpo7_r26", CubeListBuilder.create().texOffs(888, 110).addBox(-2.5F, 0.0F, -3.5F, 5.0F, 1.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-3.1132F, 6.5141F, 15.0F, -0.0105F, 0.0F, -2.3066F));
		osso(p, "corpo7", "corpo7_r27", CubeListBuilder.create().texOffs(52, 110).addBox(-3.0F, 0.0F, -3.5F, 6.0F, 1.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-5.0373F, 2.4882F, 15.0F, -0.0102F, 0.0F, -1.7814F));
		osso(p, "corpo7", "corpo7_r28", CubeListBuilder.create().texOffs(78, 110).addBox(-3.0F, 0.0F, -3.5F, 6.0F, 1.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-5.0373F, -2.4882F, 15.0F, -0.0102F, 0.0F, -1.3602F));
		osso(p, "corpo7", "corpo7_r29", CubeListBuilder.create().texOffs(912, 110).addBox(-2.5F, 0.0F, -3.5F, 5.0F, 1.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-3.1132F, -6.5141F, 15.0F, -0.0105F, 0.0F, -0.835F));
		osso(p, "corpo7", "corpo7_r30", CubeListBuilder.create().texOffs(378, 118).addBox(-2.0F, 0.0F, -3.5F, 4.0F, 1.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -8.0519F, 15.0F, -0.0111F, 0.0F, 0.0F));
		osso(p, "corpo7", "corpo8", CubeListBuilder.create().texOffs(266, 0).addBox(-0.5F, -18.0F, 0.0F, 1.0F, 18.0F, 18.0F, new CubeDeformation(0.0F)).texOffs(456, 0).addBox(-0.5F, 0.0F, 0.0F, 1.0F, 15.0F, 18.0F, new CubeDeformation(0.0F)),
				PartPose.offset(0.0F, 0.0F, 18.0F));
		osso(p, "corpo8", "corpo8_r1", CubeListBuilder.create().texOffs(676, 59).addBox(-2.5F, 0.0F, -4.0F, 5.0F, 1.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.9873F, -6.2971F, 2.25F, -0.0022F, 0.0F, 0.8387F));
		osso(p, "corpo8", "corpo8_r2", CubeListBuilder.create().texOffs(252, 59).addBox(-3.0F, 0.0F, -4.0F, 6.0F, 1.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(4.8336F, -2.4053F, 2.25F, -0.0063F, 0.0F, 1.3617F));
		osso(p, "corpo8", "corpo8_r3", CubeListBuilder.create().texOffs(280, 59).addBox(-3.0F, 0.0F, -4.0F, 6.0F, 1.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(4.8336F, 2.4053F, 2.25F, -0.0063F, 0.0F, 1.7799F));
		osso(p, "corpo8", "corpo8_r4", CubeListBuilder.create().texOffs(702, 59).addBox(-2.5F, 0.0F, -4.0F, 5.0F, 1.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.9873F, 6.2971F, 2.25F, -0.0022F, 0.0F, 2.3029F));
		osso(p, "corpo8", "corpo8_r5", CubeListBuilder.create().texOffs(230, 68).addBox(-2.0F, 0.0F, -4.0F, 4.0F, 1.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 7.7836F, 2.25F, 0.0015F, 0.0F, 3.1416F));
		osso(p, "corpo8", "corpo8_r6", CubeListBuilder.create().texOffs(728, 59).addBox(-2.5F, 0.0F, -4.0F, 5.0F, 1.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.9873F, 6.2971F, 2.25F, -0.0022F, 0.0F, -2.3029F));
		osso(p, "corpo8", "corpo8_r7", CubeListBuilder.create().texOffs(308, 59).addBox(-3.0F, 0.0F, -4.0F, 6.0F, 1.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-4.8336F, 2.4053F, 2.25F, -0.0063F, 0.0F, -1.7799F));
		osso(p, "corpo8", "corpo8_r8", CubeListBuilder.create().texOffs(336, 59).addBox(-3.0F, 0.0F, -4.0F, 6.0F, 1.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-4.8336F, -2.4053F, 2.25F, -0.0063F, 0.0F, -1.3617F));
		osso(p, "corpo8", "corpo8_r9", CubeListBuilder.create().texOffs(754, 59).addBox(-2.5F, 0.0F, -4.0F, 5.0F, 1.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.9873F, -6.2971F, 2.25F, -0.0022F, 0.0F, -0.8387F));
		osso(p, "corpo8", "corpo8_r10", CubeListBuilder.create().texOffs(254, 68).addBox(-2.0F, 0.0F, -4.0F, 4.0F, 1.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -7.7836F, 2.25F, 0.0015F, 0.0F, 0.0F));
		osso(p, "corpo8", "corpo8_r11", CubeListBuilder.create().texOffs(936, 110).addBox(-2.5F, 0.0F, -3.5F, 5.0F, 1.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.8766F, -6.1579F, 9.0F, -0.0556F, 0.0F, 0.8463F));
		osso(p, "corpo8", "corpo8_r12", CubeListBuilder.create().texOffs(104, 110).addBox(-3.0F, 0.0F, -3.5F, 6.0F, 1.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(4.6545F, -2.3521F, 9.0F, -0.0541F, 0.0F, 1.3648F));
		osso(p, "corpo8", "corpo8_r13", CubeListBuilder.create().texOffs(130, 110).addBox(-3.0F, 0.0F, -3.5F, 6.0F, 1.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(4.6545F, 2.3521F, 9.0F, -0.0541F, 0.0F, 1.7767F));
		osso(p, "corpo8", "corpo8_r14", CubeListBuilder.create().texOffs(960, 110).addBox(-2.5F, 0.0F, -3.5F, 5.0F, 1.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.8766F, 6.1579F, 9.0F, -0.0556F, 0.0F, 2.2952F));
		osso(p, "corpo8", "corpo8_r15", CubeListBuilder.create().texOffs(400, 118).addBox(-2.0F, 0.0F, -3.5F, 4.0F, 1.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 7.6116F, 9.0F, -0.0592F, 0.0F, 3.1416F));
		osso(p, "corpo8", "corpo8_r16", CubeListBuilder.create().texOffs(984, 110).addBox(-2.5F, 0.0F, -3.5F, 5.0F, 1.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.8766F, 6.1579F, 9.0F, -0.0556F, 0.0F, -2.2952F));
		osso(p, "corpo8", "corpo8_r17", CubeListBuilder.create().texOffs(156, 110).addBox(-3.0F, 0.0F, -3.5F, 6.0F, 1.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-4.6545F, 2.3521F, 9.0F, -0.0541F, 0.0F, -1.7767F));
		osso(p, "corpo8", "corpo8_r18", CubeListBuilder.create().texOffs(182, 110).addBox(-3.0F, 0.0F, -3.5F, 6.0F, 1.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-4.6545F, -2.3521F, 9.0F, -0.0541F, 0.0F, -1.3648F));
		osso(p, "corpo8", "corpo8_r19", CubeListBuilder.create().texOffs(0, 118).addBox(-2.5F, 0.0F, -3.5F, 5.0F, 1.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.8766F, -6.1579F, 9.0F, -0.0556F, 0.0F, -0.8463F));
	}

	private static void parte14(Map<String, PartDefinition> p) {
		osso(p, "corpo8", "corpo8_r20", CubeListBuilder.create().texOffs(422, 118).addBox(-2.0F, 0.0F, -3.5F, 4.0F, 1.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -7.6116F, 9.0F, -0.0592F, 0.0F, 0.0F));
		osso(p, "corpo8", "corpo8_r21", CubeListBuilder.create().texOffs(24, 118).addBox(-2.5F, 0.0F, -3.5F, 5.0F, 1.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.6622F, -5.8352F, 15.0F, -0.0688F, 0.0F, 0.858F));
		osso(p, "corpo8", "corpo8_r22", CubeListBuilder.create().texOffs(208, 110).addBox(-3.0F, 0.0F, -3.5F, 6.0F, 1.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(4.3076F, -2.2288F, 15.0F, -0.0672F, 0.0F, 1.3695F));
		osso(p, "corpo8", "corpo8_r23", CubeListBuilder.create().texOffs(234, 110).addBox(-3.0F, 0.0F, -3.5F, 6.0F, 1.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(4.3076F, 2.2288F, 15.0F, -0.0672F, 0.0F, 1.7721F));
		osso(p, "corpo8", "corpo8_r24", CubeListBuilder.create().texOffs(48, 118).addBox(-2.5F, 0.0F, -3.5F, 5.0F, 1.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.6622F, 5.8352F, 15.0F, -0.0688F, 0.0F, 2.2835F));
		osso(p, "corpo8", "corpo8_r25", CubeListBuilder.create().texOffs(444, 118).addBox(-2.0F, 0.0F, -3.5F, 4.0F, 1.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 7.2127F, 15.0F, -0.0736F, 0.0F, 3.1416F));
		osso(p, "corpo8", "corpo8_r26", CubeListBuilder.create().texOffs(72, 118).addBox(-2.5F, 0.0F, -3.5F, 5.0F, 1.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.6622F, 5.8352F, 15.0F, -0.0688F, 0.0F, -2.2835F));
		osso(p, "corpo8", "corpo8_r27", CubeListBuilder.create().texOffs(260, 110).addBox(-3.0F, 0.0F, -3.5F, 6.0F, 1.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-4.3076F, 2.2288F, 15.0F, -0.0672F, 0.0F, -1.7721F));
		osso(p, "corpo8", "corpo8_r28", CubeListBuilder.create().texOffs(286, 110).addBox(-3.0F, 0.0F, -3.5F, 6.0F, 1.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-4.3076F, -2.2288F, 15.0F, -0.0672F, 0.0F, -1.3695F));
		osso(p, "corpo8", "corpo8_r29", CubeListBuilder.create().texOffs(96, 118).addBox(-2.5F, 0.0F, -3.5F, 5.0F, 1.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.6622F, -5.8352F, 15.0F, -0.0688F, 0.0F, -0.858F));
		osso(p, "corpo8", "corpo8_r30", CubeListBuilder.create().texOffs(466, 118).addBox(-2.0F, 0.0F, -3.5F, 4.0F, 1.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -7.2127F, 15.0F, -0.0736F, 0.0F, 0.0F));
		osso(p, "corpo8", "corpo9", CubeListBuilder.create().texOffs(342, 0).addBox(-0.5F, -17.0F, 0.0F, 1.0F, 17.0F, 18.0F, new CubeDeformation(0.0F)).texOffs(570, 0).addBox(-0.5F, 0.0F, 0.0F, 1.0F, 14.0F, 18.0F, new CubeDeformation(0.0F)),
				PartPose.offset(0.0F, 0.0F, 18.0F));
		osso(p, "corpo9", "corpo9_r1", CubeListBuilder.create().texOffs(278, 68).addBox(-2.0F, 0.0F, -4.0F, 4.0F, 1.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.374F, -5.3738F, 2.25F, -0.0384F, 0.0F, 0.874F));
		osso(p, "corpo9", "corpo9_r2", CubeListBuilder.create().texOffs(780, 59).addBox(-2.5F, 0.0F, -4.0F, 5.0F, 1.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(3.8411F, -2.0526F, 2.25F, -0.0416F, 0.0F, 1.3757F));
		osso(p, "corpo9", "corpo9_r3", CubeListBuilder.create().texOffs(806, 59).addBox(-2.5F, 0.0F, -4.0F, 5.0F, 1.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(3.8411F, 2.0526F, 2.25F, -0.0416F, 0.0F, 1.7658F));
		osso(p, "corpo9", "corpo9_r4", CubeListBuilder.create().texOffs(302, 68).addBox(-2.0F, 0.0F, -4.0F, 4.0F, 1.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.374F, 5.3738F, 2.25F, -0.0384F, 0.0F, 2.2676F));
		osso(p, "corpo9", "corpo9_r5", CubeListBuilder.create().texOffs(326, 68).addBox(-2.0F, 0.0F, -4.0F, 4.0F, 1.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 6.6423F, 2.25F, -0.0372F, 0.0F, 3.1416F));
		osso(p, "corpo9", "corpo9_r6", CubeListBuilder.create().texOffs(350, 68).addBox(-2.0F, 0.0F, -4.0F, 4.0F, 1.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.374F, 5.3738F, 2.25F, -0.0384F, 0.0F, -2.2676F));
		osso(p, "corpo9", "corpo9_r7", CubeListBuilder.create().texOffs(832, 59).addBox(-2.5F, 0.0F, -4.0F, 5.0F, 1.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-3.8411F, 2.0526F, 2.25F, -0.0416F, 0.0F, -1.7658F));
		osso(p, "corpo9", "corpo9_r8", CubeListBuilder.create().texOffs(858, 59).addBox(-2.5F, 0.0F, -4.0F, 5.0F, 1.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-3.8411F, -2.0526F, 2.25F, -0.0416F, 0.0F, -1.3757F));
		osso(p, "corpo9", "corpo9_r9", CubeListBuilder.create().texOffs(374, 68).addBox(-2.0F, 0.0F, -4.0F, 4.0F, 1.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.374F, -5.3738F, 2.25F, -0.0384F, 0.0F, -0.874F));
		osso(p, "corpo9", "corpo9_r10", CubeListBuilder.create().texOffs(398, 68).addBox(-2.0F, 0.0F, -4.0F, 4.0F, 1.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -6.6423F, 2.25F, -0.0372F, 0.0F, 0.0F));
		osso(p, "corpo9", "corpo9_r11", CubeListBuilder.create().texOffs(488, 118).addBox(-2.0F, 0.0F, -3.5F, 4.0F, 1.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.1477F, -5.0605F, 9.0F, -0.0763F, 0.0F, 0.8936F));
		osso(p, "corpo9", "corpo9_r12", CubeListBuilder.create().texOffs(120, 118).addBox(-2.5F, 0.0F, -3.5F, 5.0F, 1.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(3.475F, -1.9329F, 9.0F, -0.0752F, 0.0F, 1.3832F));
		osso(p, "corpo9", "corpo9_r13", CubeListBuilder.create().texOffs(144, 118).addBox(-2.5F, 0.0F, -3.5F, 5.0F, 1.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(3.475F, 1.9329F, 9.0F, -0.0752F, 0.0F, 1.7584F));
		osso(p, "corpo9", "corpo9_r14", CubeListBuilder.create().texOffs(510, 118).addBox(-2.0F, 0.0F, -3.5F, 4.0F, 1.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.1477F, 5.0605F, 9.0F, -0.0763F, 0.0F, 2.248F));
		osso(p, "corpo9", "corpo9_r15", CubeListBuilder.create().texOffs(220, 126).addBox(-1.5F, 0.0F, -3.5F, 3.0F, 1.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 6.2551F, 9.0F, -0.0824F, 0.0F, 3.1416F));
		osso(p, "corpo9", "corpo9_r16", CubeListBuilder.create().texOffs(532, 118).addBox(-2.0F, 0.0F, -3.5F, 4.0F, 1.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.1477F, 5.0605F, 9.0F, -0.0763F, 0.0F, -2.248F));
		osso(p, "corpo9", "corpo9_r17", CubeListBuilder.create().texOffs(168, 118).addBox(-2.5F, 0.0F, -3.5F, 5.0F, 1.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-3.475F, 1.9329F, 9.0F, -0.0752F, 0.0F, -1.7584F));
		osso(p, "corpo9", "corpo9_r18", CubeListBuilder.create().texOffs(192, 118).addBox(-2.5F, 0.0F, -3.5F, 5.0F, 1.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-3.475F, -1.9329F, 9.0F, -0.0752F, 0.0F, -1.3832F));
		osso(p, "corpo9", "corpo9_r19", CubeListBuilder.create().texOffs(554, 118).addBox(-2.0F, 0.0F, -3.5F, 4.0F, 1.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.1477F, -5.0605F, 9.0F, -0.0763F, 0.0F, -0.8936F));
		osso(p, "corpo9", "corpo9_r20", CubeListBuilder.create().texOffs(240, 126).addBox(-1.5F, 0.0F, -3.5F, 3.0F, 1.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -6.2551F, 9.0F, -0.0824F, 0.0F, 0.0F));
		osso(p, "corpo9", "corpo9_r21", CubeListBuilder.create().texOffs(576, 118).addBox(-2.0F, 0.0F, -3.5F, 4.0F, 1.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.8904F, -4.6731F, 15.0F, -0.0706F, 0.0F, 0.9169F));
		osso(p, "corpo9", "corpo9_r22", CubeListBuilder.create().texOffs(216, 118).addBox(-2.5F, 0.0F, -3.5F, 5.0F, 1.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(3.0587F, -1.785F, 15.0F, -0.07F, 0.0F, 1.3918F));
		osso(p, "corpo9", "corpo9_r23", CubeListBuilder.create().texOffs(240, 118).addBox(-2.5F, 0.0F, -3.5F, 5.0F, 1.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(3.0587F, 1.785F, 15.0F, -0.07F, 0.0F, 1.7498F));
		osso(p, "corpo9", "corpo9_r24", CubeListBuilder.create().texOffs(598, 118).addBox(-2.0F, 0.0F, -3.5F, 4.0F, 1.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.8904F, 4.6731F, 15.0F, -0.0706F, 0.0F, 2.2247F));
		osso(p, "corpo9", "corpo9_r25", CubeListBuilder.create().texOffs(260, 126).addBox(-1.5F, 0.0F, -3.5F, 3.0F, 1.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 5.7763F, 15.0F, -0.0769F, 0.0F, 3.1416F));
		osso(p, "corpo9", "corpo9_r26", CubeListBuilder.create().texOffs(620, 118).addBox(-2.0F, 0.0F, -3.5F, 4.0F, 1.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.8904F, 4.6731F, 15.0F, -0.0706F, 0.0F, -2.2247F));
		osso(p, "corpo9", "corpo9_r27", CubeListBuilder.create().texOffs(264, 118).addBox(-2.5F, 0.0F, -3.5F, 5.0F, 1.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-3.0587F, 1.785F, 15.0F, -0.07F, 0.0F, -1.7498F));
		osso(p, "corpo9", "corpo9_r28", CubeListBuilder.create().texOffs(288, 118).addBox(-2.5F, 0.0F, -3.5F, 5.0F, 1.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-3.0587F, -1.785F, 15.0F, -0.07F, 0.0F, -1.3918F));
	}

	private static void parte15(Map<String, PartDefinition> p) {
		osso(p, "corpo9", "corpo9_r29", CubeListBuilder.create().texOffs(642, 118).addBox(-2.0F, 0.0F, -3.5F, 4.0F, 1.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.8904F, -4.6731F, 15.0F, -0.0706F, 0.0F, -0.9169F));
		osso(p, "corpo9", "corpo9_r30", CubeListBuilder.create().texOffs(280, 126).addBox(-1.5F, 0.0F, -3.5F, 3.0F, 1.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -5.7763F, 15.0F, -0.0769F, 0.0F, 0.0F));
		osso(p, "corpo9", "corpo10", CubeListBuilder.create().texOffs(494, 0).addBox(-0.5F, -15.0F, 0.0F, 1.0F, 15.0F, 18.0F, new CubeDeformation(0.0F)).texOffs(646, 0).addBox(-0.5F, 0.0F, 0.0F, 1.0F, 12.0F, 18.0F, new CubeDeformation(0.0F)),
				PartPose.offset(0.0F, 0.0F, 18.0F));
		osso(p, "corpo10", "corpo10_r1", CubeListBuilder.create().texOffs(422, 68).addBox(-2.0F, 0.0F, -4.0F, 4.0F, 1.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.6352F, -4.2616F, 2.25F, -0.0309F, 0.0F, 0.9422F));
		osso(p, "corpo10", "corpo10_r2", CubeListBuilder.create().texOffs(446, 68).addBox(-2.0F, 0.0F, -4.0F, 4.0F, 1.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.6458F, -1.6278F, 2.25F, -0.0347F, 0.0F, 1.4009F));
		osso(p, "corpo10", "corpo10_r3", CubeListBuilder.create().texOffs(470, 68).addBox(-2.0F, 0.0F, -4.0F, 4.0F, 1.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.6458F, 1.6278F, 2.25F, -0.0347F, 0.0F, 1.7407F));
		osso(p, "corpo10", "corpo10_r4", CubeListBuilder.create().texOffs(494, 68).addBox(-2.0F, 0.0F, -4.0F, 4.0F, 1.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.6352F, 4.2616F, 2.25F, -0.0309F, 0.0F, 2.1993F));
		osso(p, "corpo10", "corpo10_r5", CubeListBuilder.create().texOffs(360, 77).addBox(-1.5F, 0.0F, -4.0F, 3.0F, 1.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 5.2676F, 2.25F, -0.0297F, 0.0F, 3.1416F));
		osso(p, "corpo10", "corpo10_r6", CubeListBuilder.create().texOffs(518, 68).addBox(-2.0F, 0.0F, -4.0F, 4.0F, 1.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.6352F, 4.2616F, 2.25F, -0.0309F, 0.0F, -2.1993F));
		osso(p, "corpo10", "corpo10_r7", CubeListBuilder.create().texOffs(542, 68).addBox(-2.0F, 0.0F, -4.0F, 4.0F, 1.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.6458F, 1.6278F, 2.25F, -0.0347F, 0.0F, -1.7407F));
		osso(p, "corpo10", "corpo10_r8", CubeListBuilder.create().texOffs(566, 68).addBox(-2.0F, 0.0F, -4.0F, 4.0F, 1.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.6458F, -1.6278F, 2.25F, -0.0347F, 0.0F, -1.4009F));
		osso(p, "corpo10", "corpo10_r9", CubeListBuilder.create().texOffs(590, 68).addBox(-2.0F, 0.0F, -4.0F, 4.0F, 1.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.6352F, -4.2616F, 2.25F, -0.0309F, 0.0F, -0.9422F));
		osso(p, "corpo10", "corpo10_r10", CubeListBuilder.create().texOffs(382, 77).addBox(-1.5F, 0.0F, -4.0F, 3.0F, 1.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -5.2676F, 2.25F, -0.0297F, 0.0F, 0.0F));
		osso(p, "corpo10", "corpo10_r11", CubeListBuilder.create().texOffs(300, 126).addBox(-1.5F, 0.0F, -3.5F, 3.0F, 1.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.4831F, -4.06F, 9.0F, -0.0414F, 0.0F, 0.9655F));
		osso(p, "corpo10", "corpo10_r12", CubeListBuilder.create().texOffs(664, 118).addBox(-2.0F, 0.0F, -3.5F, 4.0F, 1.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.3997F, -1.5508F, 9.0F, -0.0417F, 0.0F, 1.4089F));
		osso(p, "corpo10", "corpo10_r13", CubeListBuilder.create().texOffs(686, 118).addBox(-2.0F, 0.0F, -3.5F, 4.0F, 1.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.3997F, 1.5508F, 9.0F, -0.0417F, 0.0F, 1.7327F));
		osso(p, "corpo10", "corpo10_r14", CubeListBuilder.create().texOffs(320, 126).addBox(-1.5F, 0.0F, -3.5F, 3.0F, 1.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.4831F, 4.06F, 9.0F, -0.0414F, 0.0F, 2.1761F));
		osso(p, "corpo10", "corpo10_r15", CubeListBuilder.create().texOffs(340, 126).addBox(-1.5F, 0.0F, -3.5F, 3.0F, 1.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 5.0185F, 9.0F, -0.0459F, 0.0F, 3.1416F));
		osso(p, "corpo10", "corpo10_r16", CubeListBuilder.create().texOffs(360, 126).addBox(-1.5F, 0.0F, -3.5F, 3.0F, 1.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.4831F, 4.06F, 9.0F, -0.0414F, 0.0F, -2.1761F));
		osso(p, "corpo10", "corpo10_r17", CubeListBuilder.create().texOffs(708, 118).addBox(-2.0F, 0.0F, -3.5F, 4.0F, 1.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.3997F, 1.5508F, 9.0F, -0.0417F, 0.0F, -1.7327F));
		osso(p, "corpo10", "corpo10_r18", CubeListBuilder.create().texOffs(730, 118).addBox(-2.0F, 0.0F, -3.5F, 4.0F, 1.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.3997F, -1.5508F, 9.0F, -0.0417F, 0.0F, -1.4089F));
		osso(p, "corpo10", "corpo10_r19", CubeListBuilder.create().texOffs(380, 126).addBox(-1.5F, 0.0F, -3.5F, 3.0F, 1.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.4831F, -4.06F, 9.0F, -0.0414F, 0.0F, -0.9655F));
		osso(p, "corpo10", "corpo10_r20", CubeListBuilder.create().texOffs(400, 126).addBox(-1.5F, 0.0F, -3.5F, 3.0F, 1.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -5.0185F, 9.0F, -0.0459F, 0.0F, 0.0F));
		osso(p, "corpo10", "corpo10_r21", CubeListBuilder.create().texOffs(420, 126).addBox(-1.5F, 0.0F, -3.5F, 3.0F, 1.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.3761F, -3.8989F, 15.0F, -0.0183F, 0.0F, 0.9815F));
		osso(p, "corpo10", "corpo10_r22", CubeListBuilder.create().texOffs(752, 118).addBox(-2.0F, 0.0F, -3.5F, 4.0F, 1.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.2265F, -1.4893F, 15.0F, -0.0185F, 0.0F, 1.4143F));
		osso(p, "corpo10", "corpo10_r23", CubeListBuilder.create().texOffs(774, 118).addBox(-2.0F, 0.0F, -3.5F, 4.0F, 1.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.2265F, 1.4893F, 15.0F, -0.0185F, 0.0F, 1.7273F));
		osso(p, "corpo10", "corpo10_r24", CubeListBuilder.create().texOffs(440, 126).addBox(-1.5F, 0.0F, -3.5F, 3.0F, 1.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.3761F, 3.8989F, 15.0F, -0.0183F, 0.0F, 2.1601F));
		osso(p, "corpo10", "corpo10_r25", CubeListBuilder.create().texOffs(1006, 94).addBox(-1.0F, 0.0F, -3.5F, 2.0F, 1.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 4.8193F, 15.0F, -0.0204F, 0.0F, 3.1416F));
		osso(p, "corpo10", "corpo10_r26", CubeListBuilder.create().texOffs(460, 126).addBox(-1.5F, 0.0F, -3.5F, 3.0F, 1.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.3761F, 3.8989F, 15.0F, -0.0183F, 0.0F, -2.1601F));
		osso(p, "corpo10", "corpo10_r27", CubeListBuilder.create().texOffs(796, 118).addBox(-2.0F, 0.0F, -3.5F, 4.0F, 1.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.2265F, 1.4893F, 15.0F, -0.0185F, 0.0F, -1.7273F));
		osso(p, "corpo10", "corpo10_r28", CubeListBuilder.create().texOffs(818, 118).addBox(-2.0F, 0.0F, -3.5F, 4.0F, 1.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.2265F, -1.4893F, 15.0F, -0.0185F, 0.0F, -1.4143F));
		osso(p, "corpo10", "corpo10_r29", CubeListBuilder.create().texOffs(480, 126).addBox(-1.5F, 0.0F, -3.5F, 3.0F, 1.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.3761F, -3.8989F, 15.0F, -0.0183F, 0.0F, -0.9815F));
		osso(p, "corpo10", "corpo10_r30", CubeListBuilder.create().texOffs(780, 126).addBox(-1.0F, 0.0F, -3.5F, 2.0F, 1.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -4.8193F, 15.0F, -0.0204F, 0.0F, 0.0F));
		osso(p, "corpo10", "corpo11", CubeListBuilder.create().texOffs(532, 0).addBox(-0.5F, -15.0F, 0.0F, 1.0F, 15.0F, 18.0F, new CubeDeformation(0.0F)).texOffs(684, 0).addBox(-0.5F, 0.0F, 0.0F, 1.0F, 12.0F, 18.0F, new CubeDeformation(0.0F)),
				PartPose.offset(0.0F, 0.0F, 18.0F));
		osso(p, "corpo11", "corpo11_r1", CubeListBuilder.create().texOffs(404, 77).addBox(-1.5F, 0.0F, -4.0F, 3.0F, 1.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.2943F, -3.7056F, 2.25F, -0.006F, 0.0F, 0.9862F));
		osso(p, "corpo11", "corpo11_r2", CubeListBuilder.create().texOffs(614, 68).addBox(-2.0F, 0.0F, -4.0F, 4.0F, 1.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.0943F, -1.4154F, 2.25F, -0.0041F, 0.0F, 1.4158F));
		osso(p, "corpo11", "corpo11_r3", CubeListBuilder.create().texOffs(638, 68).addBox(-2.0F, 0.0F, -4.0F, 4.0F, 1.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.0943F, 1.4154F, 2.25F, -0.0041F, 0.0F, 1.7258F));
		osso(p, "corpo11", "corpo11_r4", CubeListBuilder.create().texOffs(426, 77).addBox(-1.5F, 0.0F, -4.0F, 3.0F, 1.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.2943F, 3.7056F, 2.25F, -0.006F, 0.0F, 2.1554F));
		osso(p, "corpo11", "corpo11_r5", CubeListBuilder.create().texOffs(844, 77).addBox(-1.0F, 0.0F, -4.0F, 2.0F, 1.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 4.5804F, 2.25F, -0.0093F, 0.0F, 3.1416F));
		osso(p, "corpo11", "corpo11_r6", CubeListBuilder.create().texOffs(448, 77).addBox(-1.5F, 0.0F, -4.0F, 3.0F, 1.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.2943F, 3.7056F, 2.25F, -0.006F, 0.0F, -2.1554F));
	}

	private static void parte16(Map<String, PartDefinition> p) {
		osso(p, "corpo11", "corpo11_r7", CubeListBuilder.create().texOffs(662, 68).addBox(-2.0F, 0.0F, -4.0F, 4.0F, 1.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.0943F, 1.4154F, 2.25F, -0.0041F, 0.0F, -1.7258F));
		osso(p, "corpo11", "corpo11_r8", CubeListBuilder.create().texOffs(686, 68).addBox(-2.0F, 0.0F, -4.0F, 4.0F, 1.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.0943F, -1.4154F, 2.25F, -0.0041F, 0.0F, -1.4158F));
		osso(p, "corpo11", "corpo11_r9", CubeListBuilder.create().texOffs(470, 77).addBox(-1.5F, 0.0F, -4.0F, 3.0F, 1.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.2943F, -3.7056F, 2.25F, -0.006F, 0.0F, -0.9862F));
		osso(p, "corpo11", "corpo11_r10", CubeListBuilder.create().texOffs(864, 77).addBox(-1.0F, 0.0F, -4.0F, 2.0F, 1.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -4.5804F, 2.25F, -0.0093F, 0.0F, 0.0F));
		osso(p, "corpo11", "corpo11_r11", CubeListBuilder.create().texOffs(500, 126).addBox(-1.5F, 0.0F, -3.5F, 3.0F, 1.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.1953F, -3.4019F, 9.0F, -0.0759F, 0.0F, 0.9835F));
		osso(p, "corpo11", "corpo11_r12", CubeListBuilder.create().texOffs(840, 118).addBox(-2.0F, 0.0F, -3.5F, 4.0F, 1.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.934F, -1.2994F, 9.0F, -0.0536F, 0.0F, 1.4149F));
		osso(p, "corpo11", "corpo11_r13", CubeListBuilder.create().texOffs(862, 118).addBox(-2.0F, 0.0F, -3.5F, 4.0F, 1.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.934F, 1.2994F, 9.0F, -0.0536F, 0.0F, 1.7267F));
		osso(p, "corpo11", "corpo11_r14", CubeListBuilder.create().texOffs(520, 126).addBox(-1.5F, 0.0F, -3.5F, 3.0F, 1.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.1953F, 3.4019F, 9.0F, -0.0759F, 0.0F, 2.1581F));
		osso(p, "corpo11", "corpo11_r15", CubeListBuilder.create().texOffs(798, 126).addBox(-1.0F, 0.0F, -3.5F, 2.0F, 1.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 4.205F, 9.0F, -0.113F, 0.0F, 3.1416F));
		osso(p, "corpo11", "corpo11_r16", CubeListBuilder.create().texOffs(540, 126).addBox(-1.5F, 0.0F, -3.5F, 3.0F, 1.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.1953F, 3.4019F, 9.0F, -0.0759F, 0.0F, -2.1581F));
		osso(p, "corpo11", "corpo11_r17", CubeListBuilder.create().texOffs(884, 118).addBox(-2.0F, 0.0F, -3.5F, 4.0F, 1.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.934F, 1.2994F, 9.0F, -0.0536F, 0.0F, -1.7267F));
		osso(p, "corpo11", "corpo11_r18", CubeListBuilder.create().texOffs(906, 118).addBox(-2.0F, 0.0F, -3.5F, 4.0F, 1.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.934F, -1.2994F, 9.0F, -0.0536F, 0.0F, -1.4149F));
		osso(p, "corpo11", "corpo11_r19", CubeListBuilder.create().texOffs(560, 126).addBox(-1.5F, 0.0F, -3.5F, 3.0F, 1.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.1953F, -3.4019F, 9.0F, -0.0759F, 0.0F, -0.9835F));
		osso(p, "corpo11", "corpo11_r20", CubeListBuilder.create().texOffs(816, 126).addBox(-1.0F, 0.0F, -3.5F, 2.0F, 1.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -4.205F, 9.0F, -0.113F, 0.0F, 0.0F));
		osso(p, "corpo11", "corpo11_r21", CubeListBuilder.create().texOffs(580, 126).addBox(-1.5F, 0.0F, -3.5F, 3.0F, 1.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.9798F, -2.7461F, 15.0F, -0.1051F, 0.0F, 0.9764F));
		osso(p, "corpo11", "corpo11_r22", CubeListBuilder.create().texOffs(928, 118).addBox(-2.0F, 0.0F, -3.5F, 4.0F, 1.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.5853F, -1.0489F, 15.0F, -0.0741F, 0.0F, 1.4126F));
		osso(p, "corpo11", "corpo11_r23", CubeListBuilder.create().texOffs(950, 118).addBox(-2.0F, 0.0F, -3.5F, 4.0F, 1.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.5853F, 1.0489F, 15.0F, -0.0741F, 0.0F, 1.729F));
		osso(p, "corpo11", "corpo11_r24", CubeListBuilder.create().texOffs(600, 126).addBox(-1.5F, 0.0F, -3.5F, 3.0F, 1.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.9798F, 2.7461F, 15.0F, -0.1051F, 0.0F, 2.1652F));
		osso(p, "corpo11", "corpo11_r25", CubeListBuilder.create().texOffs(834, 126).addBox(-1.0F, 0.0F, -3.5F, 2.0F, 1.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 3.3944F, 15.0F, -0.1554F, 0.0F, -3.1416F));
		osso(p, "corpo11", "corpo11_r26", CubeListBuilder.create().texOffs(620, 126).addBox(-1.5F, 0.0F, -3.5F, 3.0F, 1.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.9798F, 2.7461F, 15.0F, -0.1051F, 0.0F, -2.1652F));
		osso(p, "corpo11", "corpo11_r27", CubeListBuilder.create().texOffs(972, 118).addBox(-2.0F, 0.0F, -3.5F, 4.0F, 1.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.5853F, 1.0489F, 15.0F, -0.0741F, 0.0F, -1.729F));
		osso(p, "corpo11", "corpo11_r28", CubeListBuilder.create().texOffs(994, 118).addBox(-2.0F, 0.0F, -3.5F, 4.0F, 1.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.5853F, -1.0489F, 15.0F, -0.0741F, 0.0F, -1.4126F));
		osso(p, "corpo11", "corpo11_r29", CubeListBuilder.create().texOffs(640, 126).addBox(-1.5F, 0.0F, -3.5F, 3.0F, 1.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.9798F, -2.7461F, 15.0F, -0.1051F, 0.0F, -0.9764F));
		osso(p, "corpo11", "corpo11_r30", CubeListBuilder.create().texOffs(852, 126).addBox(-1.0F, 0.0F, -3.5F, 2.0F, 1.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -3.3944F, 15.0F, -0.1554F, 0.0F, 0.0F));
		osso(p, "corpo11", "corpo12", CubeListBuilder.create().texOffs(608, 0).addBox(-0.5F, -13.0F, 0.0F, 1.0F, 13.0F, 18.0F, new CubeDeformation(0.0F)).texOffs(722, 0).addBox(-0.5F, 0.0F, 0.0F, 1.0F, 10.0F, 18.0F, new CubeDeformation(0.0F)),
				PartPose.offset(0.0F, 0.0F, 18.0F));
		osso(p, "corpo12", "corpo12_r1", CubeListBuilder.create().texOffs(492, 77).addBox(-1.5F, 0.0F, -4.0F, 3.0F, 1.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.7121F, -1.9351F, 2.25F, -0.0803F, 0.0F, 0.962F));
		osso(p, "corpo12", "corpo12_r2", CubeListBuilder.create().texOffs(514, 77).addBox(-1.5F, 0.0F, -4.0F, 3.0F, 1.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.1521F, -0.7392F, 2.25F, -0.0557F, 0.0F, 1.4077F));
		osso(p, "corpo12", "corpo12_r3", CubeListBuilder.create().texOffs(536, 77).addBox(-1.5F, 0.0F, -4.0F, 3.0F, 1.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.1521F, 0.7392F, 2.25F, -0.0557F, 0.0F, 1.7339F));
		osso(p, "corpo12", "corpo12_r4", CubeListBuilder.create().texOffs(558, 77).addBox(-1.5F, 0.0F, -4.0F, 3.0F, 1.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.7121F, 1.9351F, 2.25F, -0.0803F, 0.0F, 2.1796F));
		osso(p, "corpo12", "corpo12_r5", CubeListBuilder.create().texOffs(884, 77).addBox(-1.0F, 0.0F, -4.0F, 2.0F, 1.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 2.3919F, 2.25F, -0.118F, 0.0F, 3.1416F));
		osso(p, "corpo12", "corpo12_r6", CubeListBuilder.create().texOffs(580, 77).addBox(-1.5F, 0.0F, -4.0F, 3.0F, 1.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.7121F, 1.9351F, 2.25F, -0.0803F, 0.0F, -2.1796F));
		osso(p, "corpo12", "corpo12_r7", CubeListBuilder.create().texOffs(602, 77).addBox(-1.5F, 0.0F, -4.0F, 3.0F, 1.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.1521F, 0.7392F, 2.25F, -0.0557F, 0.0F, -1.7339F));
		osso(p, "corpo12", "corpo12_r8", CubeListBuilder.create().texOffs(624, 77).addBox(-1.5F, 0.0F, -4.0F, 3.0F, 1.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.1521F, -0.7392F, 2.25F, -0.0557F, 0.0F, -1.4077F));
		osso(p, "corpo12", "corpo12_r9", CubeListBuilder.create().texOffs(646, 77).addBox(-1.5F, 0.0F, -4.0F, 3.0F, 1.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.7121F, -1.9351F, 2.25F, -0.0803F, 0.0F, -0.962F));
		osso(p, "corpo12", "corpo12_r10", CubeListBuilder.create().texOffs(904, 77).addBox(-1.0F, 0.0F, -4.0F, 2.0F, 1.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -2.3919F, 2.25F, -0.118F, 0.0F, 0.0F));
		osso(p, "corpo12", "corpo12_r11", CubeListBuilder.create().texOffs(870, 126).addBox(-1.0F, 0.0F, -3.5F, 2.0F, 1.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.4897F, -1.255F, 9.0F, -0.0915F, 0.0F, 0.9343F));
		osso(p, "corpo12", "corpo12_r12", CubeListBuilder.create().texOffs(888, 126).addBox(-1.0F, 0.0F, -3.5F, 2.0F, 1.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.7923F, -0.4794F, 9.0F, -0.0629F, 0.0F, 1.398F));
		osso(p, "corpo12", "corpo12_r13", CubeListBuilder.create().texOffs(906, 126).addBox(-1.0F, 0.0F, -3.5F, 2.0F, 1.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.7923F, 0.4794F, 9.0F, -0.0629F, 0.0F, 1.7436F));
		osso(p, "corpo12", "corpo12_r14", CubeListBuilder.create().texOffs(924, 126).addBox(-1.0F, 0.0F, -3.5F, 2.0F, 1.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.4897F, 1.255F, 9.0F, -0.0915F, 0.0F, 2.2073F));
		osso(p, "corpo12", "corpo12_r15", CubeListBuilder.create().texOffs(942, 126).addBox(-1.0F, 0.0F, -3.5F, 2.0F, 1.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 1.5512F, 9.0F, -0.1313F, 0.0F, 3.1416F));
	}

	private static void parte17(Map<String, PartDefinition> p) {
		osso(p, "corpo12", "corpo12_r16", CubeListBuilder.create().texOffs(960, 126).addBox(-1.0F, 0.0F, -3.5F, 2.0F, 1.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.4897F, 1.255F, 9.0F, -0.0915F, 0.0F, -2.2073F));
		osso(p, "corpo12", "corpo12_r17", CubeListBuilder.create().texOffs(978, 126).addBox(-1.0F, 0.0F, -3.5F, 2.0F, 1.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.7923F, 0.4794F, 9.0F, -0.0629F, 0.0F, -1.7436F));
		osso(p, "corpo12", "corpo12_r18", CubeListBuilder.create().texOffs(996, 126).addBox(-1.0F, 0.0F, -3.5F, 2.0F, 1.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.7923F, -0.4794F, 9.0F, -0.0629F, 0.0F, -1.398F));
		osso(p, "corpo12", "corpo12_r19", CubeListBuilder.create().texOffs(0, 134).addBox(-1.0F, 0.0F, -3.5F, 2.0F, 1.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.4897F, -1.255F, 9.0F, -0.0915F, 0.0F, -0.9343F));
		osso(p, "corpo12", "corpo12_r20", CubeListBuilder.create().texOffs(18, 134).addBox(-1.0F, 0.0F, -3.5F, 2.0F, 1.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -1.5512F, 9.0F, -0.1313F, 0.0F, 0.0F));
		osso(p, "corpo12", "corpo12_r21", CubeListBuilder.create().texOffs(36, 134).addBox(-1.0F, 0.0F, -3.5F, 2.0F, 1.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.3331F, -0.7787F, 15.0F, -0.0459F, 0.0F, 0.8897F));
		osso(p, "corpo12", "corpo12_r22", CubeListBuilder.create().texOffs(54, 134).addBox(-1.0F, 0.0F, -3.5F, 2.0F, 1.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.539F, -0.2974F, 15.0F, -0.0309F, 0.0F, 1.3818F));
		osso(p, "corpo12", "corpo12_r23", CubeListBuilder.create().texOffs(72, 134).addBox(-1.0F, 0.0F, -3.5F, 2.0F, 1.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.539F, 0.2974F, 15.0F, -0.0309F, 0.0F, 1.7598F));
		osso(p, "corpo12", "corpo12_r24", CubeListBuilder.create().texOffs(90, 134).addBox(-1.0F, 0.0F, -3.5F, 2.0F, 1.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.3331F, 0.7787F, 15.0F, -0.0459F, 0.0F, 2.2519F));
		osso(p, "corpo12", "corpo12_r25", CubeListBuilder.create().texOffs(1008, 110).addBox(-0.5F, 0.0F, -3.5F, 1.0F, 1.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.9626F, 15.0F, -0.0641F, 0.0F, 3.1416F));
		osso(p, "corpo12", "corpo12_r26", CubeListBuilder.create().texOffs(108, 134).addBox(-1.0F, 0.0F, -3.5F, 2.0F, 1.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.3331F, 0.7787F, 15.0F, -0.0459F, 0.0F, -2.2519F));
		osso(p, "corpo12", "corpo12_r27", CubeListBuilder.create().texOffs(126, 134).addBox(-1.0F, 0.0F, -3.5F, 2.0F, 1.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.539F, 0.2974F, 15.0F, -0.0309F, 0.0F, -1.7598F));
		osso(p, "corpo12", "corpo12_r28", CubeListBuilder.create().texOffs(144, 134).addBox(-1.0F, 0.0F, -3.5F, 2.0F, 1.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.539F, -0.2974F, 15.0F, -0.0309F, 0.0F, -1.3818F));
		osso(p, "corpo12", "corpo12_r29", CubeListBuilder.create().texOffs(162, 134).addBox(-1.0F, 0.0F, -3.5F, 2.0F, 1.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.3331F, -0.7787F, 15.0F, -0.0459F, 0.0F, -0.8897F));
		osso(p, "corpo12", "corpo12_r30", CubeListBuilder.create().texOffs(180, 134).addBox(-0.5F, 0.0F, -3.5F, 1.0F, 1.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -0.9626F, 15.0F, -0.0641F, 0.0F, 0.0F));
	}

	@Override
	public void setupAnim(T entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
	}

	@Override
	public void renderToBuffer(PoseStack poseStack, VertexConsumer vertexConsumer, int packedLight, int packedOverlay, int rgb) {
		enguia.render(poseStack, vertexConsumer, packedLight, packedOverlay, rgb);
	}
}