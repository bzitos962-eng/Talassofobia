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

// Gerado de lula_v2_morte.bbmodel por exportar_java.py
public class ModelLulaV2Morte<T extends Entity> extends EntityModel<T> {
	public static final ModelLayerLocation LAYER_LOCATION = new ModelLayerLocation(ResourceLocation.fromNamespaceAndPath("talassofobia_teste", "model_lula_v_2_morte"), "main");
	public final ModelPart lula;

	public ModelLulaV2Morte(ModelPart root) {
		this.lula = root.getChild("lula");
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
		parte29(p);
		return LayerDefinition.create(meshdefinition, 1024, 576);
	}

	private static void osso(Map<String, PartDefinition> p, String pai, String nome, CubeListBuilder cubos, PartPose pose) {
		p.put(nome, p.get(pai).addOrReplaceChild(nome, cubos, pose));
	}

	private static void parte0(Map<String, PartDefinition> p) {
		osso(p, "", "lula", CubeListBuilder.create(), PartPose.offset(0.0F, -20.0F, 20.0F));
		osso(p, "lula", "cabeca", CubeListBuilder.create(), PartPose.offset(0.0F, 0.0F, -16.0F));
		osso(p, "cabeca", "cabeca_r1", CubeListBuilder.create().texOffs(170, 486).addBox(-4.0F, 0.0F, -4.0F, 8.0F, 1.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-13.4987F, -3.4361F, 0.5F, -3.0136F, 0.0F, 1.8457F));
		osso(p, "cabeca", "cabeca_r2", CubeListBuilder.create().texOffs(202, 486).addBox(-4.0F, 0.0F, -4.0F, 8.0F, 1.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-9.8817F, -9.3877F, 0.5F, -3.0165F, 0.0F, 2.3818F));
		osso(p, "cabeca", "cabeca_r3", CubeListBuilder.create().texOffs(768, 476).addBox(-4.5F, 0.0F, -4.0F, 9.0F, 1.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-3.617F, -12.8238F, 0.5F, -3.0191F, 0.0F, 2.8923F));
		osso(p, "cabeca", "cabeca_r4", CubeListBuilder.create().texOffs(802, 476).addBox(-4.5F, 0.0F, -4.0F, 9.0F, 1.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(3.617F, -12.8238F, 0.5F, -3.0191F, 0.0F, -2.8923F));
		osso(p, "cabeca", "cabeca_r5", CubeListBuilder.create().texOffs(234, 486).addBox(-4.0F, 0.0F, -4.0F, 8.0F, 1.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(9.8817F, -9.3877F, 0.5F, -3.0165F, 0.0F, -2.3818F));
		osso(p, "cabeca", "cabeca_r6", CubeListBuilder.create().texOffs(266, 486).addBox(-4.0F, 0.0F, -4.0F, 8.0F, 1.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(13.4987F, -3.4361F, 0.5F, -3.0136F, 0.0F, -1.8457F));
		osso(p, "cabeca", "cabeca_r7", CubeListBuilder.create().texOffs(298, 486).addBox(-4.0F, 0.0F, -4.0F, 8.0F, 1.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(13.4987F, 3.4361F, 0.5F, -3.0136F, 0.0F, -1.2959F));
		osso(p, "cabeca", "cabeca_r8", CubeListBuilder.create().texOffs(330, 486).addBox(-4.0F, 0.0F, -4.0F, 8.0F, 1.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(9.8817F, 9.3877F, 0.5F, -3.0165F, 0.0F, -0.7598F));
		osso(p, "cabeca", "cabeca_r9", CubeListBuilder.create().texOffs(836, 476).addBox(-4.5F, 0.0F, -4.0F, 9.0F, 1.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(3.617F, 12.8238F, 0.5F, -3.0191F, 0.0F, -0.2493F));
		osso(p, "cabeca", "cabeca_r10", CubeListBuilder.create().texOffs(870, 476).addBox(-4.5F, 0.0F, -4.0F, 9.0F, 1.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-3.617F, 12.8238F, 0.5F, -3.0191F, 0.0F, 0.2493F));
		osso(p, "cabeca", "cabeca_r11", CubeListBuilder.create().texOffs(362, 486).addBox(-4.0F, 0.0F, -4.0F, 8.0F, 1.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-9.8817F, 9.3877F, 0.5F, -3.0165F, 0.0F, 0.7598F));
		osso(p, "cabeca", "cabeca_r12", CubeListBuilder.create().texOffs(394, 486).addBox(-4.0F, 0.0F, -4.0F, 8.0F, 1.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-13.4987F, 3.4361F, 0.5F, -3.0136F, 0.0F, 1.2959F));
		osso(p, "cabeca", "cabeca_r13", CubeListBuilder.create().texOffs(108, 476).addBox(-4.0F, 0.0F, -4.5F, 8.0F, 1.0F, 9.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-13.9466F, -3.5501F, -7.0F, -3.1387F, 0.0F, 1.8457F));
		osso(p, "cabeca", "cabeca_r14", CubeListBuilder.create().texOffs(142, 476).addBox(-4.0F, 0.0F, -4.5F, 8.0F, 1.0F, 9.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-10.2096F, -9.6991F, -7.0F, -3.1387F, 0.0F, 2.3818F));
		osso(p, "cabeca", "cabeca_r15", CubeListBuilder.create().texOffs(974, 465).addBox(-4.5F, 0.0F, -4.5F, 9.0F, 1.0F, 9.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-3.737F, -13.2492F, -7.0F, -3.1388F, 0.0F, 2.8923F));
		osso(p, "cabeca", "cabeca_r16", CubeListBuilder.create().texOffs(0, 476).addBox(-4.5F, 0.0F, -4.5F, 9.0F, 1.0F, 9.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(3.737F, -13.2492F, -7.0F, -3.1388F, 0.0F, -2.8923F));
		osso(p, "cabeca", "cabeca_r17", CubeListBuilder.create().texOffs(176, 476).addBox(-4.0F, 0.0F, -4.5F, 8.0F, 1.0F, 9.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(10.2096F, -9.6991F, -7.0F, -3.1387F, 0.0F, -2.3818F));
		osso(p, "cabeca", "cabeca_r18", CubeListBuilder.create().texOffs(210, 476).addBox(-4.0F, 0.0F, -4.5F, 8.0F, 1.0F, 9.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(13.9466F, -3.5501F, -7.0F, -3.1387F, 0.0F, -1.8457F));
		osso(p, "cabeca", "cabeca_r19", CubeListBuilder.create().texOffs(244, 476).addBox(-4.0F, 0.0F, -4.5F, 8.0F, 1.0F, 9.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(13.9466F, 3.5501F, -7.0F, -3.1387F, 0.0F, -1.2959F));
		osso(p, "cabeca", "cabeca_r20", CubeListBuilder.create().texOffs(278, 476).addBox(-4.0F, 0.0F, -4.5F, 8.0F, 1.0F, 9.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(10.2096F, 9.6991F, -7.0F, -3.1387F, 0.0F, -0.7598F));
		osso(p, "cabeca", "cabeca_r21", CubeListBuilder.create().texOffs(36, 476).addBox(-4.5F, 0.0F, -4.5F, 9.0F, 1.0F, 9.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(3.737F, 13.2492F, -7.0F, -3.1388F, 0.0F, -0.2493F));
		osso(p, "cabeca", "cabeca_r22", CubeListBuilder.create().texOffs(72, 476).addBox(-4.5F, 0.0F, -4.5F, 9.0F, 1.0F, 9.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-3.737F, 13.2492F, -7.0F, -3.1388F, 0.0F, 0.2493F));
		osso(p, "cabeca", "cabeca_r23", CubeListBuilder.create().texOffs(312, 476).addBox(-4.0F, 0.0F, -4.5F, 8.0F, 1.0F, 9.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-10.2096F, 9.6991F, -7.0F, -3.1387F, 0.0F, 0.7598F));
		osso(p, "cabeca", "cabeca_r24", CubeListBuilder.create().texOffs(346, 476).addBox(-4.0F, 0.0F, -4.5F, 8.0F, 1.0F, 9.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-13.9466F, 3.5501F, -7.0F, -3.1387F, 0.0F, 1.2959F));
		osso(p, "cabeca", "cabeca_r25", CubeListBuilder.create().texOffs(426, 486).addBox(-4.0F, 0.0F, -4.0F, 8.0F, 1.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-13.0435F, -3.3203F, -14.5F, 2.8784F, 0.0F, 1.8457F));
		osso(p, "cabeca", "cabeca_r26", CubeListBuilder.create().texOffs(904, 476).addBox(-4.5F, 0.0F, -4.0F, 9.0F, 1.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-9.5485F, -9.0711F, -14.5F, 2.884F, 0.0F, 2.3818F));
		osso(p, "cabeca", "cabeca_r27", CubeListBuilder.create().texOffs(938, 476).addBox(-4.5F, 0.0F, -4.0F, 9.0F, 1.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-3.495F, -12.3913F, -14.5F, 2.8893F, 0.0F, 2.8923F));
		osso(p, "cabeca", "cabeca_r28", CubeListBuilder.create().texOffs(972, 476).addBox(-4.5F, 0.0F, -4.0F, 9.0F, 1.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(3.495F, -12.3913F, -14.5F, 2.8893F, 0.0F, -2.8923F));
		osso(p, "cabeca", "cabeca_r29", CubeListBuilder.create().texOffs(0, 486).addBox(-4.5F, 0.0F, -4.0F, 9.0F, 1.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(9.5485F, -9.0711F, -14.5F, 2.884F, 0.0F, -2.3818F));
		osso(p, "cabeca", "cabeca_r30", CubeListBuilder.create().texOffs(458, 486).addBox(-4.0F, 0.0F, -4.0F, 8.0F, 1.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(13.0435F, -3.3203F, -14.5F, 2.8784F, 0.0F, -1.8457F));
		osso(p, "cabeca", "cabeca_r31", CubeListBuilder.create().texOffs(490, 486).addBox(-4.0F, 0.0F, -4.0F, 8.0F, 1.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(13.0435F, 3.3203F, -14.5F, 2.8784F, 0.0F, -1.2959F));
		osso(p, "cabeca", "cabeca_r32", CubeListBuilder.create().texOffs(34, 486).addBox(-4.5F, 0.0F, -4.0F, 9.0F, 1.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(9.5485F, 9.0711F, -14.5F, 2.884F, 0.0F, -0.7598F));
		osso(p, "cabeca", "cabeca_r33", CubeListBuilder.create().texOffs(68, 486).addBox(-4.5F, 0.0F, -4.0F, 9.0F, 1.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(3.495F, 12.3913F, -14.5F, 2.8893F, 0.0F, -0.2493F));
		osso(p, "cabeca", "cabeca_r34", CubeListBuilder.create().texOffs(102, 486).addBox(-4.5F, 0.0F, -4.0F, 9.0F, 1.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-3.495F, 12.3913F, -14.5F, 2.8893F, 0.0F, 0.2493F));
		osso(p, "cabeca", "cabeca_r35", CubeListBuilder.create().texOffs(136, 486).addBox(-4.5F, 0.0F, -4.0F, 9.0F, 1.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-9.5485F, 9.0711F, -14.5F, 2.884F, 0.0F, 0.7598F));
		osso(p, "cabeca", "cabeca_r36", CubeListBuilder.create().texOffs(522, 486).addBox(-4.0F, 0.0F, -4.0F, 8.0F, 1.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-13.0435F, 3.3203F, -14.5F, 2.8784F, 0.0F, 1.2959F));
		osso(p, "cabeca", "cabeca_r37", CubeListBuilder.create().texOffs(810, 486).addBox(-3.5F, 0.0F, -4.0F, 7.0F, 1.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-10.2631F, -2.6125F, -21.0F, 2.5711F, 0.0F, 1.8457F));
		osso(p, "cabeca", "cabeca_r38", CubeListBuilder.create().texOffs(554, 486).addBox(-4.0F, 0.0F, -4.0F, 8.0F, 1.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-7.5131F, -7.1375F, -21.0F, 2.5814F, 0.0F, 2.3818F));
	}

	private static void parte1(Map<String, PartDefinition> p) {
		osso(p, "cabeca", "cabeca_r39", CubeListBuilder.create().texOffs(586, 486).addBox(-4.0F, 0.0F, -4.0F, 8.0F, 1.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.75F, -9.75F, -21.0F, 2.5911F, 0.0F, 2.8923F));
		osso(p, "cabeca", "cabeca_r40", CubeListBuilder.create().texOffs(618, 486).addBox(-4.0F, 0.0F, -4.0F, 8.0F, 1.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.75F, -9.75F, -21.0F, 2.5911F, 0.0F, -2.8923F));
		osso(p, "cabeca", "cabeca_r41", CubeListBuilder.create().texOffs(650, 486).addBox(-4.0F, 0.0F, -4.0F, 8.0F, 1.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(7.5131F, -7.1375F, -21.0F, 2.5814F, 0.0F, -2.3818F));
		osso(p, "cabeca", "cabeca_r42", CubeListBuilder.create().texOffs(840, 486).addBox(-3.5F, 0.0F, -4.0F, 7.0F, 1.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(10.2631F, -2.6125F, -21.0F, 2.5711F, 0.0F, -1.8457F));
		osso(p, "cabeca", "cabeca_r43", CubeListBuilder.create().texOffs(870, 486).addBox(-3.5F, 0.0F, -4.0F, 7.0F, 1.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(10.2631F, 2.6125F, -21.0F, 2.5711F, 0.0F, -1.2959F));
		osso(p, "cabeca", "cabeca_r44", CubeListBuilder.create().texOffs(682, 486).addBox(-4.0F, 0.0F, -4.0F, 8.0F, 1.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(7.5131F, 7.1375F, -21.0F, 2.5814F, 0.0F, -0.7598F));
		osso(p, "cabeca", "cabeca_r45", CubeListBuilder.create().texOffs(714, 486).addBox(-4.0F, 0.0F, -4.0F, 8.0F, 1.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.75F, 9.75F, -21.0F, 2.5911F, 0.0F, -0.2493F));
		osso(p, "cabeca", "cabeca_r46", CubeListBuilder.create().texOffs(746, 486).addBox(-4.0F, 0.0F, -4.0F, 8.0F, 1.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.75F, 9.75F, -21.0F, 2.5911F, 0.0F, 0.2493F));
		osso(p, "cabeca", "cabeca_r47", CubeListBuilder.create().texOffs(778, 486).addBox(-4.0F, 0.0F, -4.0F, 8.0F, 1.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-7.5131F, 7.1375F, -21.0F, 2.5814F, 0.0F, 0.7598F));
		osso(p, "cabeca", "cabeca_r48", CubeListBuilder.create().texOffs(900, 486).addBox(-3.5F, 0.0F, -4.0F, 7.0F, 1.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-10.2631F, 2.6125F, -21.0F, 2.5711F, 0.0F, 1.2959F));
		osso(p, "cabeca", "cabeca_r49", CubeListBuilder.create().texOffs(1002, 495).addBox(-2.5F, 0.0F, -3.0F, 5.0F, 1.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-16.2521F, -3.6798F, -7.0246F, -0.2808F, 1.2217F, -1.5708F));
		osso(p, "cabeca", "cabeca_r50", CubeListBuilder.create().texOffs(442, 504).addBox(-2.5F, 0.0F, -3.0F, 5.0F, 1.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-16.2521F, -2.4259F, -5.5303F, -0.2808F, 0.5236F, -1.5708F));
		osso(p, "cabeca", "cabeca_r51", CubeListBuilder.create().texOffs(464, 504).addBox(-2.5F, 0.0F, -3.0F, 5.0F, 1.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-16.2521F, -0.5048F, -5.1916F, -0.2808F, -0.1745F, -1.5708F));
		osso(p, "cabeca", "cabeca_r52", CubeListBuilder.create().texOffs(486, 504).addBox(-2.5F, 0.0F, -3.0F, 5.0F, 1.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-16.2521F, 1.1846F, -6.1669F, -0.2808F, -0.8727F, -1.5708F));
		osso(p, "cabeca", "cabeca_r53", CubeListBuilder.create().texOffs(508, 504).addBox(-2.5F, 0.0F, -3.0F, 5.0F, 1.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-16.2521F, 1.8518F, -8.0F, -1.8516F, -1.5708F, 0.0F));
		osso(p, "cabeca", "cabeca_r54", CubeListBuilder.create().texOffs(530, 504).addBox(-2.5F, 0.0F, -3.0F, 5.0F, 1.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-16.2521F, 1.1846F, -9.8331F, 2.8607F, -0.8727F, 1.5708F));
		osso(p, "cabeca", "cabeca_r55", CubeListBuilder.create().texOffs(552, 504).addBox(-2.5F, 0.0F, -3.0F, 5.0F, 1.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-16.2521F, -0.5048F, -10.8084F, 2.8607F, -0.1745F, 1.5708F));
		osso(p, "cabeca", "cabeca_r56", CubeListBuilder.create().texOffs(574, 504).addBox(-2.5F, 0.0F, -3.0F, 5.0F, 1.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-16.2521F, -2.4259F, -10.4697F, 2.8607F, 0.5236F, 1.5708F));
		osso(p, "cabeca", "cabeca_r57", CubeListBuilder.create().texOffs(596, 504).addBox(-2.5F, 0.0F, -3.0F, 5.0F, 1.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-16.2521F, -3.6798F, -8.9754F, 2.8607F, 1.2217F, 1.5708F));
		osso(p, "cabeca", "cabeca_r58", CubeListBuilder.create().texOffs(508, 495).addBox(-3.5F, 0.0F, -3.0F, 7.0F, 1.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-13.676F, -7.5915F, -5.6009F, -0.8585F, 1.2217F, -1.5708F));
		osso(p, "cabeca", "cabeca_r59", CubeListBuilder.create().texOffs(534, 495).addBox(-3.5F, 0.0F, -3.0F, 7.0F, 1.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-13.676F, -4.5073F, -1.9252F, -0.8585F, 0.5236F, -1.5708F));
		osso(p, "cabeca", "cabeca_r60", CubeListBuilder.create().texOffs(560, 495).addBox(-3.5F, 0.0F, -3.0F, 7.0F, 1.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-13.676F, 0.2181F, -1.092F, -0.8585F, -0.1745F, -1.5708F));
		osso(p, "cabeca", "cabeca_r61", CubeListBuilder.create().texOffs(586, 495).addBox(-3.5F, 0.0F, -3.0F, 7.0F, 1.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-13.676F, 4.3734F, -3.4912F, -0.8585F, -0.8727F, -1.5708F));
		osso(p, "cabeca", "cabeca_r62", CubeListBuilder.create().texOffs(612, 495).addBox(-3.5F, 0.0F, -3.0F, 7.0F, 1.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-13.676F, 6.0145F, -8.0F, -2.4293F, -1.5708F, 0.0F));
		osso(p, "cabeca", "cabeca_r63", CubeListBuilder.create().texOffs(638, 495).addBox(-3.5F, 0.0F, -3.0F, 7.0F, 1.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-13.676F, 4.3734F, -12.5088F, 2.2831F, -0.8727F, 1.5708F));
		osso(p, "cabeca", "cabeca_r64", CubeListBuilder.create().texOffs(664, 495).addBox(-3.5F, 0.0F, -3.0F, 7.0F, 1.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-13.676F, 0.2181F, -14.908F, 2.2831F, -0.1745F, 1.5708F));
		osso(p, "cabeca", "cabeca_r65", CubeListBuilder.create().texOffs(690, 495).addBox(-3.5F, 0.0F, -3.0F, 7.0F, 1.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-13.676F, -4.5073F, -14.0748F, 2.2831F, 0.5236F, 1.5708F));
		osso(p, "cabeca", "cabeca_r66", CubeListBuilder.create().texOffs(716, 495).addBox(-3.5F, 0.0F, -3.0F, 7.0F, 1.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-13.676F, -7.5915F, -10.3991F, 2.2831F, 1.2217F, 1.5708F));
		osso(p, "cabeca", "cabeca_r67", CubeListBuilder.create().texOffs(638, 511).addBox(-3.5F, 0.0F, -2.5F, 7.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-9.6F, -9.0777F, -5.06F, -1.5708F, 1.2217F, -1.5708F));
		osso(p, "cabeca", "cabeca_r68", CubeListBuilder.create().texOffs(662, 511).addBox(-3.5F, 0.0F, -2.5F, 7.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-9.6F, -5.298F, -0.5556F, -1.5708F, 0.5236F, -1.5708F));
		osso(p, "cabeca", "cabeca_r69", CubeListBuilder.create().texOffs(686, 511).addBox(-3.5F, 0.0F, -2.5F, 7.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-9.6F, 0.4927F, 0.4655F, -1.5708F, -0.1745F, -1.5708F));
		osso(p, "cabeca", "cabeca_r70", CubeListBuilder.create().texOffs(710, 511).addBox(-3.5F, 0.0F, -2.5F, 7.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-9.6F, 5.585F, -2.4745F, -1.5708F, -0.8727F, -1.5708F));
		osso(p, "cabeca", "cabeca_r71", CubeListBuilder.create().texOffs(734, 511).addBox(-3.5F, 0.0F, -2.5F, 7.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-9.6F, 7.5961F, -8.0F, 3.1416F, -1.5708F, 0.0F));
		osso(p, "cabeca", "cabeca_r72", CubeListBuilder.create().texOffs(758, 511).addBox(-3.5F, 0.0F, -2.5F, 7.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-9.6F, 5.585F, -13.5255F, 1.5708F, -0.8727F, 1.5708F));
		osso(p, "cabeca", "cabeca_r73", CubeListBuilder.create().texOffs(782, 511).addBox(-3.5F, 0.0F, -2.5F, 7.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-9.6F, 0.4927F, -16.4655F, 1.5708F, -0.1745F, 1.5708F));
		osso(p, "cabeca", "cabeca_r74", CubeListBuilder.create().texOffs(806, 511).addBox(-3.5F, 0.0F, -2.5F, 7.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-9.6F, -5.298F, -15.4444F, 1.5708F, 0.5236F, 1.5708F));
		osso(p, "cabeca", "cabeca_r75", CubeListBuilder.create().texOffs(830, 511).addBox(-3.5F, 0.0F, -2.5F, 7.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-9.6F, -9.0777F, -10.94F, 1.5708F, 1.2217F, 1.5708F));
		osso(p, "cabeca", "cabeca_r76", CubeListBuilder.create().texOffs(742, 495).addBox(-3.5F, 0.0F, -3.0F, 7.0F, 1.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-5.524F, -7.5915F, -5.6009F, -2.2831F, 1.2217F, -1.5708F));
		osso(p, "cabeca", "cabeca_r77", CubeListBuilder.create().texOffs(768, 495).addBox(-3.5F, 0.0F, -3.0F, 7.0F, 1.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-5.524F, -4.5073F, -1.9252F, -2.2831F, 0.5236F, -1.5708F));
		osso(p, "cabeca", "cabeca_r78", CubeListBuilder.create().texOffs(794, 495).addBox(-3.5F, 0.0F, -3.0F, 7.0F, 1.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-5.524F, 0.2181F, -1.092F, -2.2831F, -0.1745F, -1.5708F));
	}

	private static void parte2(Map<String, PartDefinition> p) {
		osso(p, "cabeca", "cabeca_r79", CubeListBuilder.create().texOffs(820, 495).addBox(-3.5F, 0.0F, -3.0F, 7.0F, 1.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-5.524F, 4.3734F, -3.4912F, -2.2831F, -0.8727F, -1.5708F));
		osso(p, "cabeca", "cabeca_r80", CubeListBuilder.create().texOffs(846, 495).addBox(-3.5F, 0.0F, -3.0F, 7.0F, 1.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-5.524F, 6.0145F, -8.0F, 2.4293F, -1.5708F, 0.0F));
		osso(p, "cabeca", "cabeca_r81", CubeListBuilder.create().texOffs(872, 495).addBox(-3.5F, 0.0F, -3.0F, 7.0F, 1.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-5.524F, 4.3734F, -12.5088F, 0.8585F, -0.8727F, 1.5708F));
		osso(p, "cabeca", "cabeca_r82", CubeListBuilder.create().texOffs(898, 495).addBox(-3.5F, 0.0F, -3.0F, 7.0F, 1.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-5.524F, 0.2181F, -14.908F, 0.8585F, -0.1745F, 1.5708F));
		osso(p, "cabeca", "cabeca_r83", CubeListBuilder.create().texOffs(924, 495).addBox(-3.5F, 0.0F, -3.0F, 7.0F, 1.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-5.524F, -4.5073F, -14.0748F, 0.8585F, 0.5236F, 1.5708F));
		osso(p, "cabeca", "cabeca_r84", CubeListBuilder.create().texOffs(950, 495).addBox(-3.5F, 0.0F, -3.0F, 7.0F, 1.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-5.524F, -7.5915F, -10.3991F, 0.8585F, 1.2217F, 1.5708F));
		osso(p, "cabeca", "cabeca_r85", CubeListBuilder.create().texOffs(618, 504).addBox(-2.5F, 0.0F, -3.0F, 5.0F, 1.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.9479F, -3.6798F, -7.0246F, -2.8607F, 1.2217F, -1.5708F));
		osso(p, "cabeca", "cabeca_r86", CubeListBuilder.create().texOffs(640, 504).addBox(-2.5F, 0.0F, -3.0F, 5.0F, 1.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.9479F, -2.4259F, -5.5303F, -2.8607F, 0.5236F, -1.5708F));
		osso(p, "cabeca", "cabeca_r87", CubeListBuilder.create().texOffs(662, 504).addBox(-2.5F, 0.0F, -3.0F, 5.0F, 1.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.9479F, -0.5048F, -5.1916F, -2.8607F, -0.1745F, -1.5708F));
		osso(p, "cabeca", "cabeca_r88", CubeListBuilder.create().texOffs(684, 504).addBox(-2.5F, 0.0F, -3.0F, 5.0F, 1.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.9479F, 1.1846F, -6.1669F, -2.8607F, -0.8727F, -1.5708F));
		osso(p, "cabeca", "cabeca_r89", CubeListBuilder.create().texOffs(706, 504).addBox(-2.5F, 0.0F, -3.0F, 5.0F, 1.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.9479F, 1.8518F, -8.0F, 1.8516F, -1.5708F, 0.0F));
		osso(p, "cabeca", "cabeca_r90", CubeListBuilder.create().texOffs(728, 504).addBox(-2.5F, 0.0F, -3.0F, 5.0F, 1.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.9479F, 1.1846F, -9.8331F, 0.2808F, -0.8727F, 1.5708F));
		osso(p, "cabeca", "cabeca_r91", CubeListBuilder.create().texOffs(750, 504).addBox(-2.5F, 0.0F, -3.0F, 5.0F, 1.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.9479F, -0.5048F, -10.8084F, 0.2808F, -0.1745F, 1.5708F));
		osso(p, "cabeca", "cabeca_r92", CubeListBuilder.create().texOffs(772, 504).addBox(-2.5F, 0.0F, -3.0F, 5.0F, 1.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.9479F, -2.4259F, -10.4697F, 0.2808F, 0.5236F, 1.5708F));
		osso(p, "cabeca", "cabeca_r93", CubeListBuilder.create().texOffs(794, 504).addBox(-2.5F, 0.0F, -3.0F, 5.0F, 1.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.9479F, -3.6798F, -8.9754F, 0.2808F, 1.2217F, 1.5708F));
		osso(p, "cabeca", "cabeca_r94", CubeListBuilder.create().texOffs(1006, 476).addBox(-2.0F, 0.0F, -2.5F, 4.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-17.2319F, -3.1731F, -7.2939F, -0.3542F, 1.2566F, -1.5708F));
		osso(p, "cabeca", "cabeca_r95", CubeListBuilder.create().texOffs(848, 518).addBox(-2.0F, 0.0F, -2.5F, 4.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-17.2319F, -2.3431F, -6.1514F, -0.3542F, 0.6283F, -1.5708F));
		osso(p, "cabeca", "cabeca_r96", CubeListBuilder.create().texOffs(866, 518).addBox(-2.0F, 0.0F, -2.5F, 4.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-17.2319F, -1.0F, -5.715F, -0.3542F, 0.0F, -1.5708F));
		osso(p, "cabeca", "cabeca_r97", CubeListBuilder.create().texOffs(884, 518).addBox(-2.0F, 0.0F, -2.5F, 4.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-17.2319F, 0.3431F, -6.1514F, -0.3542F, -0.6283F, -1.5708F));
		osso(p, "cabeca", "cabeca_r98", CubeListBuilder.create().texOffs(902, 518).addBox(-2.0F, 0.0F, -2.5F, 4.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-17.2319F, 1.1731F, -7.2939F, -0.3542F, -1.2566F, -1.5708F));
		osso(p, "cabeca", "cabeca_r99", CubeListBuilder.create().texOffs(920, 518).addBox(-2.0F, 0.0F, -2.5F, 4.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-17.2319F, 1.1731F, -8.7061F, 2.7874F, -1.2566F, 1.5708F));
		osso(p, "cabeca", "cabeca_r100", CubeListBuilder.create().texOffs(938, 518).addBox(-2.0F, 0.0F, -2.5F, 4.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-17.2319F, 0.3431F, -9.8486F, 2.7874F, -0.6283F, 1.5708F));
		osso(p, "cabeca", "cabeca_r101", CubeListBuilder.create().texOffs(956, 518).addBox(-2.0F, 0.0F, -2.5F, 4.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-17.2319F, -1.0F, -10.285F, 2.7874F, 0.0F, 1.5708F));
		osso(p, "cabeca", "cabeca_r102", CubeListBuilder.create().texOffs(974, 518).addBox(-2.0F, 0.0F, -2.5F, 4.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-17.2319F, -2.3431F, -9.8486F, 2.7874F, 0.6283F, 1.5708F));
		osso(p, "cabeca", "cabeca_r103", CubeListBuilder.create().texOffs(992, 518).addBox(-2.0F, 0.0F, -2.5F, 4.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-17.2319F, -3.1731F, -8.7061F, 2.7874F, 1.2566F, 1.5708F));
		osso(p, "cabeca", "cabeca_r104", CubeListBuilder.create().texOffs(48, 518).addBox(-2.5F, 0.0F, -2.5F, 5.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-14.5861F, -6.3452F, -6.2632F, -0.9779F, 1.2566F, -1.5708F));
		osso(p, "cabeca", "cabeca_r105", CubeListBuilder.create().texOffs(68, 518).addBox(-2.5F, 0.0F, -2.5F, 5.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-14.5861F, -4.3035F, -3.4531F, -0.9779F, 0.6283F, -1.5708F));
		osso(p, "cabeca", "cabeca_r106", CubeListBuilder.create().texOffs(88, 518).addBox(-2.5F, 0.0F, -2.5F, 5.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-14.5861F, -1.0F, -2.3797F, -0.9779F, 0.0F, -1.5708F));
		osso(p, "cabeca", "cabeca_r107", CubeListBuilder.create().texOffs(108, 518).addBox(-2.5F, 0.0F, -2.5F, 5.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-14.5861F, 2.3035F, -3.4531F, -0.9779F, -0.6283F, -1.5708F));
		osso(p, "cabeca", "cabeca_r108", CubeListBuilder.create().texOffs(128, 518).addBox(-2.5F, 0.0F, -2.5F, 5.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-14.5861F, 4.3452F, -6.2632F, -0.9779F, -1.2566F, -1.5708F));
		osso(p, "cabeca", "cabeca_r109", CubeListBuilder.create().texOffs(148, 518).addBox(-2.5F, 0.0F, -2.5F, 5.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-14.5861F, 4.3452F, -9.7368F, 2.1636F, -1.2566F, 1.5708F));
		osso(p, "cabeca", "cabeca_r110", CubeListBuilder.create().texOffs(168, 518).addBox(-2.5F, 0.0F, -2.5F, 5.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-14.5861F, 2.3035F, -12.5469F, 2.1636F, -0.6283F, 1.5708F));
		osso(p, "cabeca", "cabeca_r111", CubeListBuilder.create().texOffs(188, 518).addBox(-2.5F, 0.0F, -2.5F, 5.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-14.5861F, -1.0F, -13.6203F, 2.1636F, 0.0F, 1.5708F));
		osso(p, "cabeca", "cabeca_r112", CubeListBuilder.create().texOffs(208, 518).addBox(-2.5F, 0.0F, -2.5F, 5.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-14.5861F, -4.3035F, -12.5469F, 2.1636F, 0.6283F, 1.5708F));
		osso(p, "cabeca", "cabeca_r113", CubeListBuilder.create().texOffs(228, 518).addBox(-2.5F, 0.0F, -2.5F, 5.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-14.5861F, -6.3452F, -9.7368F, 2.1636F, 1.2566F, 1.5708F));
		osso(p, "cabeca", "cabeca_r114", CubeListBuilder.create().texOffs(816, 504).addBox(-2.5F, 0.0F, -3.0F, 5.0F, 1.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-10.4F, -7.5504F, -5.8716F, -1.5708F, 1.2566F, -1.5708F));
		osso(p, "cabeca", "cabeca_r115", CubeListBuilder.create().texOffs(838, 504).addBox(-2.5F, 0.0F, -3.0F, 5.0F, 1.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-10.4F, -5.0484F, -2.4279F, -1.5708F, 0.6283F, -1.5708F));
		osso(p, "cabeca", "cabeca_r116", CubeListBuilder.create().texOffs(860, 504).addBox(-2.5F, 0.0F, -3.0F, 5.0F, 1.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-10.4F, -1.0F, -1.1125F, -1.5708F, 0.0F, -1.5708F));
		osso(p, "cabeca", "cabeca_r117", CubeListBuilder.create().texOffs(882, 504).addBox(-2.5F, 0.0F, -3.0F, 5.0F, 1.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-10.4F, 3.0484F, -2.4279F, -1.5708F, -0.6283F, -1.5708F));
		osso(p, "cabeca", "cabeca_r118", CubeListBuilder.create().texOffs(904, 504).addBox(-2.5F, 0.0F, -3.0F, 5.0F, 1.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-10.4F, 5.5504F, -5.8716F, -1.5708F, -1.2566F, -1.5708F));
	}

	private static void parte3(Map<String, PartDefinition> p) {
		osso(p, "cabeca", "cabeca_r119", CubeListBuilder.create().texOffs(926, 504).addBox(-2.5F, 0.0F, -3.0F, 5.0F, 1.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-10.4F, 5.5504F, -10.1284F, 1.5708F, -1.2566F, 1.5708F));
		osso(p, "cabeca", "cabeca_r120", CubeListBuilder.create().texOffs(948, 504).addBox(-2.5F, 0.0F, -3.0F, 5.0F, 1.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-10.4F, 3.0484F, -13.5721F, 1.5708F, -0.6283F, 1.5708F));
		osso(p, "cabeca", "cabeca_r121", CubeListBuilder.create().texOffs(970, 504).addBox(-2.5F, 0.0F, -3.0F, 5.0F, 1.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-10.4F, -1.0F, -14.8875F, 1.5708F, 0.0F, 1.5708F));
		osso(p, "cabeca", "cabeca_r122", CubeListBuilder.create().texOffs(992, 504).addBox(-2.5F, 0.0F, -3.0F, 5.0F, 1.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-10.4F, -5.0484F, -13.5721F, 1.5708F, 0.6283F, 1.5708F));
		osso(p, "cabeca", "cabeca_r123", CubeListBuilder.create().texOffs(0, 511).addBox(-2.5F, 0.0F, -3.0F, 5.0F, 1.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-10.4F, -7.5504F, -10.1284F, 1.5708F, 1.2566F, 1.5708F));
		osso(p, "cabeca", "cabeca_r124", CubeListBuilder.create().texOffs(248, 518).addBox(-2.5F, 0.0F, -2.5F, 5.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-6.2139F, -6.3452F, -6.2632F, -2.1636F, 1.2566F, -1.5708F));
		osso(p, "cabeca", "cabeca_r125", CubeListBuilder.create().texOffs(268, 518).addBox(-2.5F, 0.0F, -2.5F, 5.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-6.2139F, -4.3035F, -3.4531F, -2.1636F, 0.6283F, -1.5708F));
		osso(p, "cabeca", "cabeca_r126", CubeListBuilder.create().texOffs(288, 518).addBox(-2.5F, 0.0F, -2.5F, 5.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-6.2139F, -1.0F, -2.3797F, -2.1636F, 0.0F, -1.5708F));
		osso(p, "cabeca", "cabeca_r127", CubeListBuilder.create().texOffs(308, 518).addBox(-2.5F, 0.0F, -2.5F, 5.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-6.2139F, 2.3035F, -3.4531F, -2.1636F, -0.6283F, -1.5708F));
		osso(p, "cabeca", "cabeca_r128", CubeListBuilder.create().texOffs(328, 518).addBox(-2.5F, 0.0F, -2.5F, 5.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-6.2139F, 4.3452F, -6.2632F, -2.1636F, -1.2566F, -1.5708F));
		osso(p, "cabeca", "cabeca_r129", CubeListBuilder.create().texOffs(348, 518).addBox(-2.5F, 0.0F, -2.5F, 5.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-6.2139F, 4.3452F, -9.7368F, 0.9779F, -1.2566F, 1.5708F));
		osso(p, "cabeca", "cabeca_r130", CubeListBuilder.create().texOffs(368, 518).addBox(-2.5F, 0.0F, -2.5F, 5.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-6.2139F, 2.3035F, -12.5469F, 0.9779F, -0.6283F, 1.5708F));
		osso(p, "cabeca", "cabeca_r131", CubeListBuilder.create().texOffs(388, 518).addBox(-2.5F, 0.0F, -2.5F, 5.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-6.2139F, -1.0F, -13.6203F, 0.9779F, 0.0F, 1.5708F));
		osso(p, "cabeca", "cabeca_r132", CubeListBuilder.create().texOffs(408, 518).addBox(-2.5F, 0.0F, -2.5F, 5.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-6.2139F, -4.3035F, -12.5469F, 0.9779F, 0.6283F, 1.5708F));
		osso(p, "cabeca", "cabeca_r133", CubeListBuilder.create().texOffs(428, 518).addBox(-2.5F, 0.0F, -2.5F, 5.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-6.2139F, -6.3452F, -9.7368F, 0.9779F, 1.2566F, 1.5708F));
		osso(p, "cabeca", "cabeca_r134", CubeListBuilder.create().texOffs(0, 524).addBox(-2.0F, 0.0F, -2.5F, 4.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-3.5681F, -3.1731F, -7.2939F, -2.7874F, 1.2566F, -1.5708F));
		osso(p, "cabeca", "cabeca_r135", CubeListBuilder.create().texOffs(18, 524).addBox(-2.0F, 0.0F, -2.5F, 4.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-3.5681F, -2.3431F, -6.1514F, -2.7874F, 0.6283F, -1.5708F));
		osso(p, "cabeca", "cabeca_r136", CubeListBuilder.create().texOffs(36, 524).addBox(-2.0F, 0.0F, -2.5F, 4.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-3.5681F, -1.0F, -5.715F, -2.7874F, 0.0F, -1.5708F));
		osso(p, "cabeca", "cabeca_r137", CubeListBuilder.create().texOffs(54, 524).addBox(-2.0F, 0.0F, -2.5F, 4.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-3.5681F, 0.3431F, -6.1514F, -2.7874F, -0.6283F, -1.5708F));
		osso(p, "cabeca", "cabeca_r138", CubeListBuilder.create().texOffs(72, 524).addBox(-2.0F, 0.0F, -2.5F, 4.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-3.5681F, 1.1731F, -7.2939F, -2.7874F, -1.2566F, -1.5708F));
		osso(p, "cabeca", "cabeca_r139", CubeListBuilder.create().texOffs(90, 524).addBox(-2.0F, 0.0F, -2.5F, 4.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-3.5681F, 1.1731F, -8.7061F, 0.3542F, -1.2566F, 1.5708F));
		osso(p, "cabeca", "cabeca_r140", CubeListBuilder.create().texOffs(108, 524).addBox(-2.0F, 0.0F, -2.5F, 4.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-3.5681F, 0.3431F, -9.8486F, 0.3542F, -0.6283F, 1.5708F));
		osso(p, "cabeca", "cabeca_r141", CubeListBuilder.create().texOffs(126, 524).addBox(-2.0F, 0.0F, -2.5F, 4.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-3.5681F, -1.0F, -10.285F, 0.3542F, 0.0F, 1.5708F));
		osso(p, "cabeca", "cabeca_r142", CubeListBuilder.create().texOffs(144, 524).addBox(-2.0F, 0.0F, -2.5F, 4.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-3.5681F, -2.3431F, -9.8486F, 0.3542F, 0.6283F, 1.5708F));
		osso(p, "cabeca", "cabeca_r143", CubeListBuilder.create().texOffs(162, 524).addBox(-2.0F, 0.0F, -2.5F, 4.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-3.5681F, -3.1731F, -8.7061F, 0.3542F, 1.2566F, 1.5708F));
		osso(p, "cabeca", "cabeca_r144", CubeListBuilder.create().texOffs(22, 511).addBox(-2.5F, 0.0F, -3.0F, 5.0F, 1.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.9479F, -3.6798F, -7.0246F, -0.2808F, 1.2217F, -1.5708F));
		osso(p, "cabeca", "cabeca_r145", CubeListBuilder.create().texOffs(44, 511).addBox(-2.5F, 0.0F, -3.0F, 5.0F, 1.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.9479F, -2.4259F, -5.5303F, -0.2808F, 0.5236F, -1.5708F));
		osso(p, "cabeca", "cabeca_r146", CubeListBuilder.create().texOffs(66, 511).addBox(-2.5F, 0.0F, -3.0F, 5.0F, 1.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.9479F, -0.5048F, -5.1916F, -0.2808F, -0.1745F, -1.5708F));
		osso(p, "cabeca", "cabeca_r147", CubeListBuilder.create().texOffs(88, 511).addBox(-2.5F, 0.0F, -3.0F, 5.0F, 1.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.9479F, 1.1846F, -6.1669F, -0.2808F, -0.8727F, -1.5708F));
		osso(p, "cabeca", "cabeca_r148", CubeListBuilder.create().texOffs(110, 511).addBox(-2.5F, 0.0F, -3.0F, 5.0F, 1.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.9479F, 1.8518F, -8.0F, -1.8516F, -1.5708F, 0.0F));
		osso(p, "cabeca", "cabeca_r149", CubeListBuilder.create().texOffs(132, 511).addBox(-2.5F, 0.0F, -3.0F, 5.0F, 1.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.9479F, 1.1846F, -9.8331F, 2.8607F, -0.8727F, 1.5708F));
		osso(p, "cabeca", "cabeca_r150", CubeListBuilder.create().texOffs(154, 511).addBox(-2.5F, 0.0F, -3.0F, 5.0F, 1.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.9479F, -0.5048F, -10.8084F, 2.8607F, -0.1745F, 1.5708F));
		osso(p, "cabeca", "cabeca_r151", CubeListBuilder.create().texOffs(176, 511).addBox(-2.5F, 0.0F, -3.0F, 5.0F, 1.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.9479F, -2.4259F, -10.4697F, 2.8607F, 0.5236F, 1.5708F));
		osso(p, "cabeca", "cabeca_r152", CubeListBuilder.create().texOffs(198, 511).addBox(-2.5F, 0.0F, -3.0F, 5.0F, 1.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.9479F, -3.6798F, -8.9754F, 2.8607F, 1.2217F, 1.5708F));
		osso(p, "cabeca", "cabeca_r153", CubeListBuilder.create().texOffs(976, 495).addBox(-3.5F, 0.0F, -3.0F, 7.0F, 1.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(5.524F, -7.5915F, -5.6009F, -0.8585F, 1.2217F, -1.5708F));
		osso(p, "cabeca", "cabeca_r154", CubeListBuilder.create().texOffs(0, 504).addBox(-3.5F, 0.0F, -3.0F, 7.0F, 1.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(5.524F, -4.5073F, -1.9252F, -0.8585F, 0.5236F, -1.5708F));
		osso(p, "cabeca", "cabeca_r155", CubeListBuilder.create().texOffs(26, 504).addBox(-3.5F, 0.0F, -3.0F, 7.0F, 1.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(5.524F, 0.2181F, -1.092F, -0.8585F, -0.1745F, -1.5708F));
		osso(p, "cabeca", "cabeca_r156", CubeListBuilder.create().texOffs(52, 504).addBox(-3.5F, 0.0F, -3.0F, 7.0F, 1.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(5.524F, 4.3734F, -3.4912F, -0.8585F, -0.8727F, -1.5708F));
		osso(p, "cabeca", "cabeca_r157", CubeListBuilder.create().texOffs(78, 504).addBox(-3.5F, 0.0F, -3.0F, 7.0F, 1.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(5.524F, 6.0145F, -8.0F, -2.4293F, -1.5708F, 0.0F));
		osso(p, "cabeca", "cabeca_r158", CubeListBuilder.create().texOffs(104, 504).addBox(-3.5F, 0.0F, -3.0F, 7.0F, 1.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(5.524F, 4.3734F, -12.5088F, 2.2831F, -0.8727F, 1.5708F));
	}

	private static void parte4(Map<String, PartDefinition> p) {
		osso(p, "cabeca", "cabeca_r159", CubeListBuilder.create().texOffs(130, 504).addBox(-3.5F, 0.0F, -3.0F, 7.0F, 1.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(5.524F, 0.2181F, -14.908F, 2.2831F, -0.1745F, 1.5708F));
		osso(p, "cabeca", "cabeca_r160", CubeListBuilder.create().texOffs(156, 504).addBox(-3.5F, 0.0F, -3.0F, 7.0F, 1.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(5.524F, -4.5073F, -14.0748F, 2.2831F, 0.5236F, 1.5708F));
		osso(p, "cabeca", "cabeca_r161", CubeListBuilder.create().texOffs(182, 504).addBox(-3.5F, 0.0F, -3.0F, 7.0F, 1.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(5.524F, -7.5915F, -10.3991F, 2.2831F, 1.2217F, 1.5708F));
		osso(p, "cabeca", "cabeca_r162", CubeListBuilder.create().texOffs(854, 511).addBox(-3.5F, 0.0F, -2.5F, 7.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(9.6F, -9.0777F, -5.06F, -1.5708F, 1.2217F, -1.5708F));
		osso(p, "cabeca", "cabeca_r163", CubeListBuilder.create().texOffs(878, 511).addBox(-3.5F, 0.0F, -2.5F, 7.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(9.6F, -5.298F, -0.5556F, -1.5708F, 0.5236F, -1.5708F));
		osso(p, "cabeca", "cabeca_r164", CubeListBuilder.create().texOffs(902, 511).addBox(-3.5F, 0.0F, -2.5F, 7.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(9.6F, 0.4927F, 0.4655F, -1.5708F, -0.1745F, -1.5708F));
		osso(p, "cabeca", "cabeca_r165", CubeListBuilder.create().texOffs(926, 511).addBox(-3.5F, 0.0F, -2.5F, 7.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(9.6F, 5.585F, -2.4745F, -1.5708F, -0.8727F, -1.5708F));
		osso(p, "cabeca", "cabeca_r166", CubeListBuilder.create().texOffs(950, 511).addBox(-3.5F, 0.0F, -2.5F, 7.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(9.6F, 7.5961F, -8.0F, 3.1416F, -1.5708F, 0.0F));
		osso(p, "cabeca", "cabeca_r167", CubeListBuilder.create().texOffs(974, 511).addBox(-3.5F, 0.0F, -2.5F, 7.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(9.6F, 5.585F, -13.5255F, 1.5708F, -0.8727F, 1.5708F));
		osso(p, "cabeca", "cabeca_r168", CubeListBuilder.create().texOffs(998, 511).addBox(-3.5F, 0.0F, -2.5F, 7.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(9.6F, 0.4927F, -16.4655F, 1.5708F, -0.1745F, 1.5708F));
		osso(p, "cabeca", "cabeca_r169", CubeListBuilder.create().texOffs(0, 518).addBox(-3.5F, 0.0F, -2.5F, 7.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(9.6F, -5.298F, -15.4444F, 1.5708F, 0.5236F, 1.5708F));
		osso(p, "cabeca", "cabeca_r170", CubeListBuilder.create().texOffs(24, 518).addBox(-3.5F, 0.0F, -2.5F, 7.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(9.6F, -9.0777F, -10.94F, 1.5708F, 1.2217F, 1.5708F));
		osso(p, "cabeca", "cabeca_r171", CubeListBuilder.create().texOffs(208, 504).addBox(-3.5F, 0.0F, -3.0F, 7.0F, 1.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(13.676F, -7.5915F, -5.6009F, -2.2831F, 1.2217F, -1.5708F));
		osso(p, "cabeca", "cabeca_r172", CubeListBuilder.create().texOffs(234, 504).addBox(-3.5F, 0.0F, -3.0F, 7.0F, 1.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(13.676F, -4.5073F, -1.9252F, -2.2831F, 0.5236F, -1.5708F));
		osso(p, "cabeca", "cabeca_r173", CubeListBuilder.create().texOffs(260, 504).addBox(-3.5F, 0.0F, -3.0F, 7.0F, 1.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(13.676F, 0.2181F, -1.092F, -2.2831F, -0.1745F, -1.5708F));
		osso(p, "cabeca", "cabeca_r174", CubeListBuilder.create().texOffs(286, 504).addBox(-3.5F, 0.0F, -3.0F, 7.0F, 1.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(13.676F, 4.3734F, -3.4912F, -2.2831F, -0.8727F, -1.5708F));
		osso(p, "cabeca", "cabeca_r175", CubeListBuilder.create().texOffs(312, 504).addBox(-3.5F, 0.0F, -3.0F, 7.0F, 1.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(13.676F, 6.0145F, -8.0F, 2.4293F, -1.5708F, 0.0F));
		osso(p, "cabeca", "cabeca_r176", CubeListBuilder.create().texOffs(338, 504).addBox(-3.5F, 0.0F, -3.0F, 7.0F, 1.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(13.676F, 4.3734F, -12.5088F, 0.8585F, -0.8727F, 1.5708F));
		osso(p, "cabeca", "cabeca_r177", CubeListBuilder.create().texOffs(364, 504).addBox(-3.5F, 0.0F, -3.0F, 7.0F, 1.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(13.676F, 0.2181F, -14.908F, 0.8585F, -0.1745F, 1.5708F));
		osso(p, "cabeca", "cabeca_r178", CubeListBuilder.create().texOffs(390, 504).addBox(-3.5F, 0.0F, -3.0F, 7.0F, 1.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(13.676F, -4.5073F, -14.0748F, 0.8585F, 0.5236F, 1.5708F));
		osso(p, "cabeca", "cabeca_r179", CubeListBuilder.create().texOffs(416, 504).addBox(-3.5F, 0.0F, -3.0F, 7.0F, 1.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(13.676F, -7.5915F, -10.3991F, 0.8585F, 1.2217F, 1.5708F));
		osso(p, "cabeca", "cabeca_r180", CubeListBuilder.create().texOffs(220, 511).addBox(-2.5F, 0.0F, -3.0F, 5.0F, 1.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(16.2521F, -3.6798F, -7.0246F, -2.8607F, 1.2217F, -1.5708F));
		osso(p, "cabeca", "cabeca_r181", CubeListBuilder.create().texOffs(242, 511).addBox(-2.5F, 0.0F, -3.0F, 5.0F, 1.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(16.2521F, -2.4259F, -5.5303F, -2.8607F, 0.5236F, -1.5708F));
		osso(p, "cabeca", "cabeca_r182", CubeListBuilder.create().texOffs(264, 511).addBox(-2.5F, 0.0F, -3.0F, 5.0F, 1.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(16.2521F, -0.5048F, -5.1916F, -2.8607F, -0.1745F, -1.5708F));
		osso(p, "cabeca", "cabeca_r183", CubeListBuilder.create().texOffs(286, 511).addBox(-2.5F, 0.0F, -3.0F, 5.0F, 1.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(16.2521F, 1.1846F, -6.1669F, -2.8607F, -0.8727F, -1.5708F));
		osso(p, "cabeca", "cabeca_r184", CubeListBuilder.create().texOffs(308, 511).addBox(-2.5F, 0.0F, -3.0F, 5.0F, 1.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(16.2521F, 1.8518F, -8.0F, 1.8516F, -1.5708F, 0.0F));
		osso(p, "cabeca", "cabeca_r185", CubeListBuilder.create().texOffs(330, 511).addBox(-2.5F, 0.0F, -3.0F, 5.0F, 1.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(16.2521F, 1.1846F, -9.8331F, 0.2808F, -0.8727F, 1.5708F));
		osso(p, "cabeca", "cabeca_r186", CubeListBuilder.create().texOffs(352, 511).addBox(-2.5F, 0.0F, -3.0F, 5.0F, 1.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(16.2521F, -0.5048F, -10.8084F, 0.2808F, -0.1745F, 1.5708F));
		osso(p, "cabeca", "cabeca_r187", CubeListBuilder.create().texOffs(374, 511).addBox(-2.5F, 0.0F, -3.0F, 5.0F, 1.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(16.2521F, -2.4259F, -10.4697F, 0.2808F, 0.5236F, 1.5708F));
		osso(p, "cabeca", "cabeca_r188", CubeListBuilder.create().texOffs(396, 511).addBox(-2.5F, 0.0F, -3.0F, 5.0F, 1.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(16.2521F, -3.6798F, -8.9754F, 0.2808F, 1.2217F, 1.5708F));
		osso(p, "cabeca", "cabeca_r189", CubeListBuilder.create().texOffs(180, 524).addBox(-2.0F, 0.0F, -2.5F, 4.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(3.5681F, -3.1731F, -7.2939F, -0.3542F, 1.2566F, -1.5708F));
		osso(p, "cabeca", "cabeca_r190", CubeListBuilder.create().texOffs(198, 524).addBox(-2.0F, 0.0F, -2.5F, 4.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(3.5681F, -2.3431F, -6.1514F, -0.3542F, 0.6283F, -1.5708F));
		osso(p, "cabeca", "cabeca_r191", CubeListBuilder.create().texOffs(216, 524).addBox(-2.0F, 0.0F, -2.5F, 4.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(3.5681F, -1.0F, -5.715F, -0.3542F, 0.0F, -1.5708F));
		osso(p, "cabeca", "cabeca_r192", CubeListBuilder.create().texOffs(234, 524).addBox(-2.0F, 0.0F, -2.5F, 4.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(3.5681F, 0.3431F, -6.1514F, -0.3542F, -0.6283F, -1.5708F));
		osso(p, "cabeca", "cabeca_r193", CubeListBuilder.create().texOffs(252, 524).addBox(-2.0F, 0.0F, -2.5F, 4.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(3.5681F, 1.1731F, -7.2939F, -0.3542F, -1.2566F, -1.5708F));
		osso(p, "cabeca", "cabeca_r194", CubeListBuilder.create().texOffs(270, 524).addBox(-2.0F, 0.0F, -2.5F, 4.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(3.5681F, 1.1731F, -8.7061F, 2.7874F, -1.2566F, 1.5708F));
		osso(p, "cabeca", "cabeca_r195", CubeListBuilder.create().texOffs(288, 524).addBox(-2.0F, 0.0F, -2.5F, 4.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(3.5681F, 0.3431F, -9.8486F, 2.7874F, -0.6283F, 1.5708F));
		osso(p, "cabeca", "cabeca_r196", CubeListBuilder.create().texOffs(306, 524).addBox(-2.0F, 0.0F, -2.5F, 4.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(3.5681F, -1.0F, -10.285F, 2.7874F, 0.0F, 1.5708F));
		osso(p, "cabeca", "cabeca_r197", CubeListBuilder.create().texOffs(324, 524).addBox(-2.0F, 0.0F, -2.5F, 4.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(3.5681F, -2.3431F, -9.8486F, 2.7874F, 0.6283F, 1.5708F));
		osso(p, "cabeca", "cabeca_r198", CubeListBuilder.create().texOffs(342, 524).addBox(-2.0F, 0.0F, -2.5F, 4.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(3.5681F, -3.1731F, -8.7061F, 2.7874F, 1.2566F, 1.5708F));
	}

	private static void parte5(Map<String, PartDefinition> p) {
		osso(p, "cabeca", "cabeca_r199", CubeListBuilder.create().texOffs(448, 518).addBox(-2.5F, 0.0F, -2.5F, 5.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(6.2139F, -6.3452F, -6.2632F, -0.9779F, 1.2566F, -1.5708F));
		osso(p, "cabeca", "cabeca_r200", CubeListBuilder.create().texOffs(468, 518).addBox(-2.5F, 0.0F, -2.5F, 5.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(6.2139F, -4.3035F, -3.4531F, -0.9779F, 0.6283F, -1.5708F));
		osso(p, "cabeca", "cabeca_r201", CubeListBuilder.create().texOffs(488, 518).addBox(-2.5F, 0.0F, -2.5F, 5.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(6.2139F, -1.0F, -2.3797F, -0.9779F, 0.0F, -1.5708F));
		osso(p, "cabeca", "cabeca_r202", CubeListBuilder.create().texOffs(508, 518).addBox(-2.5F, 0.0F, -2.5F, 5.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(6.2139F, 2.3035F, -3.4531F, -0.9779F, -0.6283F, -1.5708F));
		osso(p, "cabeca", "cabeca_r203", CubeListBuilder.create().texOffs(528, 518).addBox(-2.5F, 0.0F, -2.5F, 5.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(6.2139F, 4.3452F, -6.2632F, -0.9779F, -1.2566F, -1.5708F));
		osso(p, "cabeca", "cabeca_r204", CubeListBuilder.create().texOffs(548, 518).addBox(-2.5F, 0.0F, -2.5F, 5.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(6.2139F, 4.3452F, -9.7368F, 2.1636F, -1.2566F, 1.5708F));
		osso(p, "cabeca", "cabeca_r205", CubeListBuilder.create().texOffs(568, 518).addBox(-2.5F, 0.0F, -2.5F, 5.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(6.2139F, 2.3035F, -12.5469F, 2.1636F, -0.6283F, 1.5708F));
		osso(p, "cabeca", "cabeca_r206", CubeListBuilder.create().texOffs(588, 518).addBox(-2.5F, 0.0F, -2.5F, 5.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(6.2139F, -1.0F, -13.6203F, 2.1636F, 0.0F, 1.5708F));
		osso(p, "cabeca", "cabeca_r207", CubeListBuilder.create().texOffs(608, 518).addBox(-2.5F, 0.0F, -2.5F, 5.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(6.2139F, -4.3035F, -12.5469F, 2.1636F, 0.6283F, 1.5708F));
		osso(p, "cabeca", "cabeca_r208", CubeListBuilder.create().texOffs(628, 518).addBox(-2.5F, 0.0F, -2.5F, 5.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(6.2139F, -6.3452F, -9.7368F, 2.1636F, 1.2566F, 1.5708F));
		osso(p, "cabeca", "cabeca_r209", CubeListBuilder.create().texOffs(418, 511).addBox(-2.5F, 0.0F, -3.0F, 5.0F, 1.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(10.4F, -7.5504F, -5.8716F, -1.5708F, 1.2566F, -1.5708F));
		osso(p, "cabeca", "cabeca_r210", CubeListBuilder.create().texOffs(440, 511).addBox(-2.5F, 0.0F, -3.0F, 5.0F, 1.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(10.4F, -5.0484F, -2.4279F, -1.5708F, 0.6283F, -1.5708F));
		osso(p, "cabeca", "cabeca_r211", CubeListBuilder.create().texOffs(462, 511).addBox(-2.5F, 0.0F, -3.0F, 5.0F, 1.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(10.4F, -1.0F, -1.1125F, -1.5708F, 0.0F, -1.5708F));
		osso(p, "cabeca", "cabeca_r212", CubeListBuilder.create().texOffs(484, 511).addBox(-2.5F, 0.0F, -3.0F, 5.0F, 1.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(10.4F, 3.0484F, -2.4279F, -1.5708F, -0.6283F, -1.5708F));
		osso(p, "cabeca", "cabeca_r213", CubeListBuilder.create().texOffs(506, 511).addBox(-2.5F, 0.0F, -3.0F, 5.0F, 1.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(10.4F, 5.5504F, -5.8716F, -1.5708F, -1.2566F, -1.5708F));
		osso(p, "cabeca", "cabeca_r214", CubeListBuilder.create().texOffs(528, 511).addBox(-2.5F, 0.0F, -3.0F, 5.0F, 1.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(10.4F, 5.5504F, -10.1284F, 1.5708F, -1.2566F, 1.5708F));
		osso(p, "cabeca", "cabeca_r215", CubeListBuilder.create().texOffs(550, 511).addBox(-2.5F, 0.0F, -3.0F, 5.0F, 1.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(10.4F, 3.0484F, -13.5721F, 1.5708F, -0.6283F, 1.5708F));
		osso(p, "cabeca", "cabeca_r216", CubeListBuilder.create().texOffs(572, 511).addBox(-2.5F, 0.0F, -3.0F, 5.0F, 1.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(10.4F, -1.0F, -14.8875F, 1.5708F, 0.0F, 1.5708F));
		osso(p, "cabeca", "cabeca_r217", CubeListBuilder.create().texOffs(594, 511).addBox(-2.5F, 0.0F, -3.0F, 5.0F, 1.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(10.4F, -5.0484F, -13.5721F, 1.5708F, 0.6283F, 1.5708F));
		osso(p, "cabeca", "cabeca_r218", CubeListBuilder.create().texOffs(616, 511).addBox(-2.5F, 0.0F, -3.0F, 5.0F, 1.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(10.4F, -7.5504F, -10.1284F, 1.5708F, 1.2566F, 1.5708F));
		osso(p, "cabeca", "cabeca_r219", CubeListBuilder.create().texOffs(648, 518).addBox(-2.5F, 0.0F, -2.5F, 5.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(14.5861F, -6.3452F, -6.2632F, -2.1636F, 1.2566F, -1.5708F));
		osso(p, "cabeca", "cabeca_r220", CubeListBuilder.create().texOffs(668, 518).addBox(-2.5F, 0.0F, -2.5F, 5.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(14.5861F, -4.3035F, -3.4531F, -2.1636F, 0.6283F, -1.5708F));
		osso(p, "cabeca", "cabeca_r221", CubeListBuilder.create().texOffs(688, 518).addBox(-2.5F, 0.0F, -2.5F, 5.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(14.5861F, -1.0F, -2.3797F, -2.1636F, 0.0F, -1.5708F));
		osso(p, "cabeca", "cabeca_r222", CubeListBuilder.create().texOffs(708, 518).addBox(-2.5F, 0.0F, -2.5F, 5.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(14.5861F, 2.3035F, -3.4531F, -2.1636F, -0.6283F, -1.5708F));
		osso(p, "cabeca", "cabeca_r223", CubeListBuilder.create().texOffs(728, 518).addBox(-2.5F, 0.0F, -2.5F, 5.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(14.5861F, 4.3452F, -6.2632F, -2.1636F, -1.2566F, -1.5708F));
		osso(p, "cabeca", "cabeca_r224", CubeListBuilder.create().texOffs(748, 518).addBox(-2.5F, 0.0F, -2.5F, 5.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(14.5861F, 4.3452F, -9.7368F, 0.9779F, -1.2566F, 1.5708F));
		osso(p, "cabeca", "cabeca_r225", CubeListBuilder.create().texOffs(768, 518).addBox(-2.5F, 0.0F, -2.5F, 5.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(14.5861F, 2.3035F, -12.5469F, 0.9779F, -0.6283F, 1.5708F));
		osso(p, "cabeca", "cabeca_r226", CubeListBuilder.create().texOffs(788, 518).addBox(-2.5F, 0.0F, -2.5F, 5.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(14.5861F, -1.0F, -13.6203F, 0.9779F, 0.0F, 1.5708F));
		osso(p, "cabeca", "cabeca_r227", CubeListBuilder.create().texOffs(808, 518).addBox(-2.5F, 0.0F, -2.5F, 5.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(14.5861F, -4.3035F, -12.5469F, 0.9779F, 0.6283F, 1.5708F));
		osso(p, "cabeca", "cabeca_r228", CubeListBuilder.create().texOffs(828, 518).addBox(-2.5F, 0.0F, -2.5F, 5.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(14.5861F, -6.3452F, -9.7368F, 0.9779F, 1.2566F, 1.5708F));
		osso(p, "cabeca", "cabeca_r229", CubeListBuilder.create().texOffs(360, 524).addBox(-2.0F, 0.0F, -2.5F, 4.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(17.2319F, -3.1731F, -7.2939F, -2.7874F, 1.2566F, -1.5708F));
		osso(p, "cabeca", "cabeca_r230", CubeListBuilder.create().texOffs(378, 524).addBox(-2.0F, 0.0F, -2.5F, 4.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(17.2319F, -2.3431F, -6.1514F, -2.7874F, 0.6283F, -1.5708F));
		osso(p, "cabeca", "cabeca_r231", CubeListBuilder.create().texOffs(396, 524).addBox(-2.0F, 0.0F, -2.5F, 4.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(17.2319F, -1.0F, -5.715F, -2.7874F, 0.0F, -1.5708F));
		osso(p, "cabeca", "cabeca_r232", CubeListBuilder.create().texOffs(414, 524).addBox(-2.0F, 0.0F, -2.5F, 4.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(17.2319F, 0.3431F, -6.1514F, -2.7874F, -0.6283F, -1.5708F));
		osso(p, "cabeca", "cabeca_r233", CubeListBuilder.create().texOffs(432, 524).addBox(-2.0F, 0.0F, -2.5F, 4.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(17.2319F, 1.1731F, -7.2939F, -2.7874F, -1.2566F, -1.5708F));
		osso(p, "cabeca", "cabeca_r234", CubeListBuilder.create().texOffs(450, 524).addBox(-2.0F, 0.0F, -2.5F, 4.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(17.2319F, 1.1731F, -8.7061F, 0.3542F, -1.2566F, 1.5708F));
		osso(p, "cabeca", "cabeca_r235", CubeListBuilder.create().texOffs(468, 524).addBox(-2.0F, 0.0F, -2.5F, 4.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(17.2319F, 0.3431F, -9.8486F, 0.3542F, -0.6283F, 1.5708F));
		osso(p, "cabeca", "cabeca_r236", CubeListBuilder.create().texOffs(486, 524).addBox(-2.0F, 0.0F, -2.5F, 4.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(17.2319F, -1.0F, -10.285F, 0.3542F, 0.0F, 1.5708F));
		osso(p, "cabeca", "cabeca_r237", CubeListBuilder.create().texOffs(504, 524).addBox(-2.0F, 0.0F, -2.5F, 4.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(17.2319F, -2.3431F, -9.8486F, 0.3542F, 0.6283F, 1.5708F));
		osso(p, "cabeca", "cabeca_r238", CubeListBuilder.create().texOffs(522, 524).addBox(-2.0F, 0.0F, -2.5F, 4.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(17.2319F, -3.1731F, -8.7061F, 0.3542F, 1.2566F, 1.5708F));
	}

	private static void parte6(Map<String, PartDefinition> p) {
		osso(p, "cabeca", "cabeca_r239", CubeListBuilder.create().texOffs(936, 416).addBox(-2.5F, 0.0F, -5.5F, 5.0F, 1.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.918F, 0.4498F, -25.5185F, 2.8945F, 0.0498F, -0.5214F));
		osso(p, "cabeca", "cabeca_r240", CubeListBuilder.create().texOffs(968, 416).addBox(-2.5F, 0.0F, -5.5F, 5.0F, 1.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.836F, -1.1323F, -25.6767F, 2.8081F, 0.0997F, -1.5708F));
		osso(p, "cabeca", "cabeca_r241", CubeListBuilder.create().texOffs(0, 429).addBox(-2.5F, 0.0F, -5.5F, 5.0F, 1.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.918F, -2.7144F, -25.8349F, 2.7217F, 0.0498F, -2.6201F));
		osso(p, "cabeca", "cabeca_r242", CubeListBuilder.create().texOffs(32, 429).addBox(-2.5F, 0.0F, -5.5F, 5.0F, 1.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.918F, -2.7144F, -25.8349F, 2.7217F, -0.0498F, 2.6201F));
		osso(p, "cabeca", "cabeca_r243", CubeListBuilder.create().texOffs(64, 429).addBox(-2.5F, 0.0F, -5.5F, 5.0F, 1.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.836F, -1.1323F, -25.6767F, 2.8081F, -0.0997F, 1.5708F));
		osso(p, "cabeca", "cabeca_r244", CubeListBuilder.create().texOffs(96, 429).addBox(-2.5F, 0.0F, -5.5F, 5.0F, 1.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.918F, 0.4498F, -25.5185F, 2.8945F, -0.0498F, 0.5214F));
		osso(p, "cabeca", "cabeca_r245", CubeListBuilder.create().texOffs(128, 429).addBox(-2.5F, 0.0F, -5.5F, 5.0F, 1.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.918F, 2.7144F, -25.8349F, 2.7217F, -0.0498F, -0.5214F));
		osso(p, "cabeca", "cabeca_r246", CubeListBuilder.create().texOffs(160, 429).addBox(-2.5F, 0.0F, -5.5F, 5.0F, 1.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.836F, 1.1323F, -25.6767F, 2.8081F, -0.0997F, -1.5708F));
		osso(p, "cabeca", "cabeca_r247", CubeListBuilder.create().texOffs(192, 429).addBox(-2.5F, 0.0F, -5.5F, 5.0F, 1.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.918F, -0.4498F, -25.5185F, 2.8945F, -0.0498F, -2.6201F));
		osso(p, "cabeca", "cabeca_r248", CubeListBuilder.create().texOffs(224, 429).addBox(-2.5F, 0.0F, -5.5F, 5.0F, 1.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.918F, -0.4498F, -25.5185F, 2.8945F, 0.0498F, 2.6201F));
		osso(p, "cabeca", "cabeca_r249", CubeListBuilder.create().texOffs(256, 429).addBox(-2.5F, 0.0F, -5.5F, 5.0F, 1.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.836F, 1.1323F, -25.6767F, 2.8081F, 0.0997F, 1.5708F));
		osso(p, "cabeca", "cabeca_r250", CubeListBuilder.create().texOffs(288, 429).addBox(-2.5F, 0.0F, -5.5F, 5.0F, 1.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.918F, 2.7144F, -25.8349F, 2.7217F, 0.0498F, 0.5214F));
		osso(p, "cabeca", "sifao1", CubeListBuilder.create(), PartPose.offset(0.0F, 13.0F, 0.0F));
		osso(p, "sifao1", "sifao1_r1", CubeListBuilder.create().texOffs(600, 416).addBox(-3.0F, 0.0F, -5.5F, 6.0F, 1.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-3.5572F, -0.6565F, -5.4732F, 2.7874F, -0.272F, 2.2762F));
		osso(p, "sifao1", "sifao1_r2", CubeListBuilder.create().texOffs(634, 416).addBox(-3.0F, 0.0F, -5.5F, 6.0F, 1.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-4.4358F, 2.9481F, -4.1527F, -3.1265F, -0.3419F, 1.3317F));
		osso(p, "sifao1", "sifao1_r3", CubeListBuilder.create().texOffs(668, 416).addBox(-3.0F, 0.0F, -5.5F, 6.0F, 1.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.9741F, 5.8388F, -3.0937F, -2.8435F, -0.1495F, 0.4237F));
		osso(p, "sifao1", "sifao1_r4", CubeListBuilder.create().texOffs(702, 416).addBox(-3.0F, 0.0F, -5.5F, 6.0F, 1.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.9741F, 5.8388F, -3.0937F, -2.8435F, 0.1495F, -0.4237F));
		osso(p, "sifao1", "sifao1_r5", CubeListBuilder.create().texOffs(736, 416).addBox(-3.0F, 0.0F, -5.5F, 6.0F, 1.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(4.4358F, 2.9481F, -4.1527F, -3.1265F, 0.3419F, -1.3317F));
		osso(p, "sifao1", "sifao1_r6", CubeListBuilder.create().texOffs(770, 416).addBox(-3.0F, 0.0F, -5.5F, 6.0F, 1.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(3.5572F, -0.6565F, -5.4732F, 2.7874F, 0.272F, -2.2762F));
		osso(p, "sifao1", "sifao1_r7", CubeListBuilder.create().texOffs(462, 465).addBox(-3.0F, 0.0F, -5.0F, 6.0F, 1.0F, 10.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -2.2607F, -6.0609F, 2.631F, 0.0F, 3.1416F));
		osso(p, "sifao1", "sifao1_r8", CubeListBuilder.create().texOffs(494, 465).addBox(-3.0F, 0.0F, -5.0F, 6.0F, 1.0F, 10.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.8881F, 2.2502F, -13.9575F, 2.9698F, -0.1562F, 2.2554F));
		osso(p, "sifao1", "sifao1_r9", CubeListBuilder.create().texOffs(526, 465).addBox(-3.0F, 0.0F, -5.0F, 6.0F, 1.0F, 10.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-3.6014F, 5.303F, -13.3367F, 3.0691F, -0.1955F, 1.3413F));
		osso(p, "sifao1", "sifao1_r10", CubeListBuilder.create().texOffs(872, 416).addBox(-2.5F, 0.0F, -5.5F, 5.0F, 1.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.6028F, 7.7511F, -12.8389F, -3.1301F, -0.0863F, 0.4397F));
		osso(p, "sifao1", "sifao1_r11", CubeListBuilder.create().texOffs(904, 416).addBox(-2.5F, 0.0F, -5.5F, 5.0F, 1.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.6028F, 7.7511F, -12.8389F, -3.1301F, 0.0863F, -0.4397F));
		osso(p, "sifao1", "sifao1_r12", CubeListBuilder.create().texOffs(558, 465).addBox(-3.0F, 0.0F, -5.0F, 6.0F, 1.0F, 10.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(3.6014F, 5.303F, -13.3367F, 3.0691F, 0.1955F, -1.3413F));
		osso(p, "sifao1", "sifao1_r13", CubeListBuilder.create().texOffs(590, 465).addBox(-3.0F, 0.0F, -5.0F, 6.0F, 1.0F, 10.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.8881F, 2.2502F, -13.9575F, 2.9698F, 0.1562F, -2.2554F));
		osso(p, "sifao1", "sifao1_r14", CubeListBuilder.create().texOffs(380, 476).addBox(-2.5F, 0.0F, -4.5F, 5.0F, 1.0F, 9.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.8915F, -14.2337F, 2.9303F, 0.0F, 3.1416F));
		osso(p, "cabeca", "bracos", CubeListBuilder.create(), PartPose.offset(0.0F, 0.0F, -18.0F));
		osso(p, "bracos", "braco1_1", CubeListBuilder.create(), PartPose.offset(-6.4672F, -2.6788F, -1.0F));
		osso(p, "braco1_1", "braco1_1_r1", CubeListBuilder.create().texOffs(0, 364).addBox(-3.0F, 0.0F, -6.0F, 6.0F, 1.0F, 12.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.2237F, -4.3533F, -5.0138F, 2.8653F, -0.6112F, -2.1991F));
		osso(p, "braco1_1", "braco1_1_r2", CubeListBuilder.create().texOffs(36, 364).addBox(-3.0F, 0.0F, -6.0F, 6.0F, 1.0F, 12.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-3.1307F, -5.2454F, -2.8521F, -2.7055F, -0.444F, 2.8627F));
		osso(p, "braco1_1", "braco1_1_r3", CubeListBuilder.create().texOffs(72, 364).addBox(-3.0F, 0.0F, -6.0F, 6.0F, 1.0F, 12.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-5.8331F, -2.7468F, -2.2383F, -2.5295F, 0.145F, 1.9719F));
		osso(p, "braco1_1", "braco1_1_r4", CubeListBuilder.create().texOffs(108, 364).addBox(-3.0F, 0.0F, -6.0F, 6.0F, 1.0F, 12.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-5.6286F, 0.6439F, -3.7862F, -2.9559F, 0.6112F, 0.9425F));
		osso(p, "braco1_1", "braco1_1_r5", CubeListBuilder.create().texOffs(144, 364).addBox(-3.0F, 0.0F, -6.0F, 6.0F, 1.0F, 12.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.7216F, 1.536F, -5.9479F, 2.6159F, 0.444F, -0.2789F));
		osso(p, "braco1_1", "braco1_1_r6", CubeListBuilder.create().texOffs(180, 364).addBox(-3.0F, 0.0F, -6.0F, 6.0F, 1.0F, 12.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.0191F, -0.9626F, -6.5617F, 2.4386F, -0.145F, -1.1697F));
		osso(p, "braco1_1", "braco1_2", CubeListBuilder.create(), PartPose.offset(-5.8522F, -3.7093F, -8.8F));
		osso(p, "braco1_2", "braco1_2_r1", CubeListBuilder.create().texOffs(216, 267).addBox(-2.5F, 0.0F, -6.5F, 5.0F, 1.0F, 13.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.7944F, -3.6298F, -4.0959F, 3.0073F, -0.5192F, -2.2123F));
		osso(p, "braco1_2", "braco1_2_r2", CubeListBuilder.create().texOffs(252, 267).addBox(-2.5F, 0.0F, -6.5F, 5.0F, 1.0F, 13.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.8802F, -4.5341F, -2.5567F, -2.7226F, -0.3384F, 2.9179F));
		osso(p, "braco1_2", "braco1_2_r3", CubeListBuilder.create().texOffs(288, 267).addBox(-2.5F, 0.0F, -6.5F, 5.0F, 1.0F, 13.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-4.3318F, -2.4633F, -2.2459F, -2.6378F, 0.1648F, 1.9867F));
		osso(p, "braco1_2", "braco1_2_r4", CubeListBuilder.create().texOffs(324, 267).addBox(-2.5F, 0.0F, -6.5F, 5.0F, 1.0F, 13.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-4.1088F, 0.5119F, -3.4742F, -3.0575F, 0.5192F, 0.9293F));
	}

	private static void parte7(Map<String, PartDefinition> p) {
		osso(p, "braco1_2", "braco1_2_r5", CubeListBuilder.create().texOffs(360, 267).addBox(-2.5F, 0.0F, -6.5F, 5.0F, 1.0F, 13.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.4341F, 1.4162F, -5.0134F, 2.671F, 0.3384F, -0.2237F));
		osso(p, "braco1_2", "braco1_2_r6", CubeListBuilder.create().texOffs(936, 364).addBox(-2.5F, 0.0F, -6.0F, 5.0F, 1.0F, 12.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.0175F, -0.6546F, -5.3242F, 2.5848F, -0.1648F, -1.1549F));
		osso(p, "braco1_2", "braco1_3", CubeListBuilder.create(), PartPose.offset(-4.003F, -3.6308F, -8.8F));
		osso(p, "braco1_3", "braco1_3_r1", CubeListBuilder.create().texOffs(992, 351).addBox(-2.0F, 0.0F, -6.0F, 4.0F, 1.0F, 12.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.5149F, -2.7227F, -3.7928F, 3.1044F, -0.337F, -2.2276F));
		osso(p, "braco1_3", "braco1_3_r2", CubeListBuilder.create().texOffs(408, 377).addBox(-2.0F, 0.0F, -6.0F, 4.0F, 1.0F, 12.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.0139F, -3.6726F, -2.9477F, -2.8667F, -0.1871F, 2.9724F));
		osso(p, "braco1_3", "braco1_3_r3", CubeListBuilder.create().texOffs(970, 364).addBox(-2.5F, 0.0F, -6.0F, 5.0F, 1.0F, 12.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-3.2472F, -1.9092F, -2.8783F, -2.8577F, 0.1438F, 1.9793F));
		osso(p, "braco1_3", "braco1_3_r4", CubeListBuilder.create().texOffs(440, 377).addBox(-2.0F, 0.0F, -6.0F, 4.0F, 1.0F, 12.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.9518F, 0.8042F, -3.6541F, 3.1274F, 0.337F, 0.914F));
		osso(p, "braco1_3", "braco1_3_r5", CubeListBuilder.create().texOffs(352, 429).addBox(-2.0F, 0.0F, -5.5F, 4.0F, 1.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.4231F, 1.7542F, -4.4991F, 2.8132F, 0.1871F, -0.1692F));
		osso(p, "braco1_3", "braco1_3_r6", CubeListBuilder.create().texOffs(320, 429).addBox(-2.5F, 0.0F, -5.5F, 5.0F, 1.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.8103F, -0.0093F, -4.5685F, 2.8053F, -0.1438F, -1.1623F));
		osso(p, "braco1_3", "braco1_4", CubeListBuilder.create(), PartPose.offset(-1.89F, -2.3807F, -8.8F));
		osso(p, "braco1_4", "braco1_4_r1", CubeListBuilder.create().texOffs(472, 377).addBox(-2.0F, 0.0F, -6.0F, 4.0F, 1.0F, 12.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.8055F, -1.7873F, -3.687F, 3.123F, -0.1348F, -2.2391F));
		osso(p, "braco1_4", "braco1_4_r2", CubeListBuilder.create().texOffs(504, 377).addBox(-2.0F, 0.0F, -6.0F, 4.0F, 1.0F, 12.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.4906F, -2.6864F, -3.3889F, -3.0599F, -0.0736F, 2.9913F));
		osso(p, "braco1_4", "braco1_4_r3", CubeListBuilder.create().texOffs(536, 377).addBox(-2.0F, 0.0F, -6.0F, 4.0F, 1.0F, 12.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.445F, -1.1434F, -3.37F, -3.0673F, 0.0604F, 1.9554F));
		osso(p, "braco1_4", "braco1_4_r4", CubeListBuilder.create().texOffs(382, 429).addBox(-2.0F, 0.0F, -5.5F, 4.0F, 1.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.1034F, 1.2986F, -3.6491F, 3.1073F, 0.1348F, 0.9025F));
		osso(p, "braco1_4", "braco1_4_r5", CubeListBuilder.create().texOffs(412, 429).addBox(-2.0F, 0.0F, -5.5F, 4.0F, 1.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.1927F, 2.1977F, -3.9472F, 3.0075F, 0.0736F, -0.1503F));
		osso(p, "braco1_4", "braco1_4_r6", CubeListBuilder.create().texOffs(442, 429).addBox(-2.0F, 0.0F, -5.5F, 4.0F, 1.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.1471F, 0.6548F, -3.9662F, 3.0159F, -0.0604F, -1.1862F));
		osso(p, "braco1_4", "braco1_5", CubeListBuilder.create(), PartPose.offset(-0.4964F, -0.749F, -8.8F));
		osso(p, "braco1_5", "braco1_5_r1", CubeListBuilder.create().texOffs(472, 429).addBox(-2.0F, 0.0F, -5.5F, 4.0F, 1.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.6035F, -1.1193F, -3.7628F, 3.0726F, -0.0103F, -2.2461F));
		osso(p, "braco1_5", "braco1_5_r2", CubeListBuilder.create().texOffs(502, 429).addBox(-2.0F, 0.0F, -5.5F, 4.0F, 1.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.3964F, -1.9012F, -3.6877F, 3.0832F, -0.0503F, 2.991F));
		osso(p, "braco1_5", "braco1_5_r3", CubeListBuilder.create().texOffs(532, 429).addBox(-2.0F, 0.0F, -5.5F, 4.0F, 1.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.0709F, -0.5616F, -3.5756F, 3.1257F, -0.0401F, 1.9425F));
		osso(p, "braco1_5", "braco1_5_r4", CubeListBuilder.create().texOffs(562, 429).addBox(-2.0F, 0.0F, -5.5F, 4.0F, 1.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.7456F, 1.5598F, -3.5387F, -3.1253F, 0.0103F, 0.8955F));
		osso(p, "braco1_5", "braco1_5_r5", CubeListBuilder.create().texOffs(592, 429).addBox(-2.0F, 0.0F, -5.5F, 4.0F, 1.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.2543F, 2.3417F, -3.6138F, -3.135F, 0.0503F, -0.1506F));
		osso(p, "braco1_5", "braco1_5_r6", CubeListBuilder.create().texOffs(622, 429).addBox(-2.0F, 0.0F, -5.5F, 4.0F, 1.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.9288F, 1.0021F, -3.7258F, 3.1053F, 0.0401F, -1.1991F));
		osso(p, "braco1_5", "braco1_6", CubeListBuilder.create(), PartPose.offset(-0.2015F, 0.4118F, -8.8F));
		osso(p, "braco1_6", "braco1_6_r1", CubeListBuilder.create().texOffs(832, 429).addBox(-1.5F, 0.0F, -5.5F, 3.0F, 1.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.0598F, -0.7306F, -3.8865F, 2.9898F, 0.0164F, -2.2466F));
		osso(p, "braco1_6", "braco1_6_r2", CubeListBuilder.create().texOffs(860, 429).addBox(-1.5F, 0.0F, -5.5F, 3.0F, 1.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.6292F, -1.3968F, -3.7957F, 3.0315F, -0.1031F, 2.9946F));
		osso(p, "braco1_6", "braco1_6_r3", CubeListBuilder.create().texOffs(888, 429).addBox(-1.5F, 0.0F, -5.5F, 3.0F, 1.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.037F, -0.2721F, -3.5625F, -3.1255F, -0.1196F, 1.9396F));
		osso(p, "braco1_6", "braco1_6_r4", CubeListBuilder.create().texOffs(916, 429).addBox(-1.5F, 0.0F, -5.5F, 3.0F, 1.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.7559F, 1.5187F, -3.42F, -3.0419F, -0.0164F, 0.895F));
		osso(p, "braco1_6", "braco1_6_r5", CubeListBuilder.create().texOffs(944, 429).addBox(-1.5F, 0.0F, -5.5F, 3.0F, 1.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.067F, 2.1849F, -3.5107F, -3.0834F, 0.1031F, -0.147F));
		osso(p, "braco1_6", "braco1_6_r6", CubeListBuilder.create().texOffs(972, 429).addBox(-1.5F, 0.0F, -5.5F, 3.0F, 1.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.3409F, 1.0602F, -3.744F, 3.0733F, 0.1196F, -1.202F));
		osso(p, "braco1_6", "braco1_7", CubeListBuilder.create(), PartPose.offset(-0.7793F, 0.8994F, -8.8F));
		osso(p, "braco1_7", "braco1_7_r1", CubeListBuilder.create().texOffs(0, 441).addBox(-1.5F, 0.0F, -5.5F, 3.0F, 1.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.4751F, -0.4245F, -3.9582F, 2.9069F, 0.01F, -2.2446F));
		osso(p, "braco1_7", "braco1_7_r2", CubeListBuilder.create().texOffs(28, 441).addBox(-1.5F, 0.0F, -5.5F, 3.0F, 1.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.9082F, -0.9813F, -3.8227F, 3.0142F, -0.1675F, 3.0018F));
		osso(p, "braco1_7", "braco1_7_r3", CubeListBuilder.create().texOffs(56, 441).addBox(-1.5F, 0.0F, -5.5F, 3.0F, 1.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.0565F, -0.0683F, -3.5259F, -3.0579F, -0.1777F, 1.9368F));
		osso(p, "braco1_7", "braco1_7_r4", CubeListBuilder.create().texOffs(84, 441).addBox(-1.5F, 0.0F, -5.5F, 3.0F, 1.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.8216F, 1.4015F, -3.3645F, -2.9585F, -0.01F, 0.897F));
		osso(p, "braco1_7", "braco1_7_r5", CubeListBuilder.create().texOffs(112, 441).addBox(-1.5F, 0.0F, -5.5F, 3.0F, 1.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.4383F, 1.9583F, -3.4999F, -3.0659F, 0.1675F, -0.1398F));
		osso(p, "braco1_7", "braco1_7_r6", CubeListBuilder.create().texOffs(140, 441).addBox(-1.5F, 0.0F, -5.5F, 3.0F, 1.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.71F, 1.0453F, -3.7968F, 3.0064F, 0.1777F, -1.2048F));
		osso(p, "braco1_7", "braco1_8", CubeListBuilder.create(), PartPose.offset(-1.5413F, 1.1489F, -8.8F));
		osso(p, "braco1_8", "braco1_8_r1", CubeListBuilder.create().texOffs(448, 390).addBox(-1.5F, 0.0F, -6.0F, 3.0F, 1.0F, 12.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.252F, -0.0384F, -3.9277F, 2.8713F, 0.0496F, -2.2535F));
		osso(p, "braco1_8", "braco1_8_r2", CubeListBuilder.create().texOffs(478, 390).addBox(-1.5F, 0.0F, -6.0F, 3.0F, 1.0F, 12.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.8452F, -0.4723F, -3.8496F, 2.9694F, -0.1647F, 3.0F));
	}

	private static void parte8(Map<String, PartDefinition> p) {
		osso(p, "braco1_8", "braco1_8_r3", CubeListBuilder.create().texOffs(508, 390).addBox(-1.5F, 0.0F, -6.0F, 3.0F, 1.0F, 12.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.749F, 0.2469F, -3.5917F, -3.0676F, -0.2151F, 1.9335F));
		osso(p, "braco1_8", "braco1_8_r4", CubeListBuilder.create().texOffs(538, 390).addBox(-1.5F, 0.0F, -6.0F, 3.0F, 1.0F, 12.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.5557F, 1.4001F, -3.4121F, -2.9233F, -0.0496F, 0.8881F));
		osso(p, "braco1_8", "braco1_8_r5", CubeListBuilder.create().texOffs(168, 441).addBox(-1.5F, 0.0F, -5.5F, 3.0F, 1.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.4585F, 1.8341F, -3.4902F, -3.0215F, 0.1647F, -0.1416F));
		osso(p, "braco1_8", "braco1_8_r6", CubeListBuilder.create().texOffs(196, 441).addBox(-1.5F, 0.0F, -5.5F, 3.0F, 1.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.4453F, 1.1148F, -3.7481F, 3.0151F, 0.2151F, -1.2081F));
		osso(p, "braco1_8", "braco1_9", CubeListBuilder.create(), PartPose.offset(-1.5611F, 1.5889F, -8.8F));
		osso(p, "braco1_9", "braco1_9_r1", CubeListBuilder.create().texOffs(728, 441).addBox(-1.0F, 0.0F, -5.5F, 2.0F, 1.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.6491F, 0.355F, -3.7963F, 2.9418F, 0.167F, -2.2723F));
		osso(p, "braco1_9", "braco1_9_r2", CubeListBuilder.create().texOffs(450, 403).addBox(-1.0F, 0.0F, -6.0F, 2.0F, 1.0F, 12.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.1675F, 0.0581F, -3.8586F, 2.8929F, -0.0428F, 2.9759F));
		osso(p, "braco1_9", "braco1_9_r3", CubeListBuilder.create().texOffs(478, 403).addBox(-1.0F, 0.0F, -6.0F, 2.0F, 1.0F, 12.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.8383F, 0.6037F, -3.7318F, 3.0638F, -0.2098F, 1.9324F));
		osso(p, "braco1_9", "braco1_9_r4", CubeListBuilder.create().texOffs(506, 403).addBox(-1.0F, 0.0F, -6.0F, 2.0F, 1.0F, 12.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.6925F, 1.446F, -3.5426F, -2.9952F, -0.167F, 0.8693F));
		osso(p, "braco1_9", "braco1_9_r5", CubeListBuilder.create().texOffs(754, 441).addBox(-1.0F, 0.0F, -5.5F, 2.0F, 1.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.1241F, 1.7429F, -3.4803F, -2.9456F, 0.0428F, -0.1657F));
		osso(p, "braco1_9", "braco1_9_r6", CubeListBuilder.create().texOffs(780, 441).addBox(-1.0F, 0.0F, -5.5F, 2.0F, 1.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.7949F, 1.1974F, -3.6072F, -3.1175F, 0.2098F, -1.2092F));
		osso(p, "braco1_9", "braco1_10", CubeListBuilder.create(), PartPose.offset(-0.1887F, 2.1079F, -8.8F));
		osso(p, "braco1_10", "braco1_10_r1", CubeListBuilder.create().texOffs(534, 403).addBox(-1.0F, 0.0F, -6.0F, 2.0F, 1.0F, 12.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.5377F, 0.5749F, -3.6924F, 3.1375F, 0.2975F, -2.2825F));
		osso(p, "braco1_10", "braco1_10_r2", CubeListBuilder.create().texOffs(562, 403).addBox(-1.0F, 0.0F, -6.0F, 2.0F, 1.0F, 12.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.0095F, 0.4012F, -3.8304F, 2.8288F, 0.1241F, 2.939F));
		osso(p, "braco1_10", "braco1_10_r3", CubeListBuilder.create().texOffs(590, 403).addBox(-1.0F, 0.0F, -6.0F, 2.0F, 1.0F, 12.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.5732F, 0.773F, -3.8153F, 2.8064F, -0.1701F, 1.9298F));
		osso(p, "braco1_10", "braco1_10_r4", CubeListBuilder.create().texOffs(618, 403).addBox(-1.0F, 0.0F, -6.0F, 2.0F, 1.0F, 12.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.6652F, 1.3185F, -3.6621F, 3.0942F, -0.2975F, 0.8591F));
		osso(p, "braco1_10", "braco1_10_r5", CubeListBuilder.create().texOffs(646, 403).addBox(-1.0F, 0.0F, -6.0F, 2.0F, 1.0F, 12.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.1935F, 1.4921F, -3.5241F, -2.8807F, -0.1241F, -0.2026F));
		osso(p, "braco1_10", "braco1_10_r6", CubeListBuilder.create().texOffs(674, 403).addBox(-1.0F, 0.0F, -6.0F, 2.0F, 1.0F, 12.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.6297F, 1.1203F, -3.5393F, -2.8574F, 0.1701F, -1.2118F));
		osso(p, "bracos", "braco2_1", CubeListBuilder.create(), PartPose.offset(-1.7119F, -9.3693F, -1.0F));
		osso(p, "braco2_1", "braco2_1_r1", CubeListBuilder.create().texOffs(980, 238).addBox(-3.0F, 0.0F, -6.5F, 6.0F, 1.0F, 13.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(3.2164F, -2.6608F, -5.3949F, 2.9499F, -0.4765F, -1.4435F));
		osso(p, "braco2_1", "braco2_1_r2", CubeListBuilder.create().texOffs(664, 253).addBox(-3.0F, 0.0F, -6.5F, 6.0F, 1.0F, 13.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.7339F, -5.6152F, -3.6659F, -2.7886F, -0.3512F, -2.5921F));
		osso(p, "braco2_1", "braco2_1_r3", CubeListBuilder.create().texOffs(702, 253).addBox(-3.0F, 0.0F, -6.5F, 6.0F, 1.0F, 13.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.9598F, -5.8309F, -3.1711F, -2.6654F, 0.1146F, 2.7378F));
		osso(p, "braco2_1", "braco2_1_r4", CubeListBuilder.create().texOffs(216, 364).addBox(-3.0F, 0.0F, -6.0F, 6.0F, 1.0F, 12.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-4.171F, -3.0921F, -4.4051F, -3.0379F, 0.4765F, 1.6981F));
		osso(p, "braco2_1", "braco2_1_r5", CubeListBuilder.create().texOffs(252, 364).addBox(-3.0F, 0.0F, -6.0F, 6.0F, 1.0F, 12.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.6885F, -0.1376F, -6.1341F, 2.6987F, 0.3512F, 0.5495F));
		osso(p, "braco2_1", "braco2_1_r6", CubeListBuilder.create().texOffs(288, 364).addBox(-3.0F, 0.0F, -6.0F, 6.0F, 1.0F, 12.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.0052F, 0.0781F, -6.6289F, 2.5757F, -0.1146F, -0.4038F));
		osso(p, "braco2_1", "braco2_2", CubeListBuilder.create(), PartPose.offset(-0.9546F, -5.7528F, -9.8F));
		osso(p, "braco2_2", "braco2_2_r1", CubeListBuilder.create().texOffs(396, 267).addBox(-2.5F, 0.0F, -6.5F, 5.0F, 1.0F, 13.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.6773F, -1.3023F, -4.6868F, 2.9715F, -0.3466F, -1.4705F));
		osso(p, "braco2_2", "braco2_2_r2", CubeListBuilder.create().texOffs(606, 192).addBox(-2.5F, 0.0F, -7.0F, 5.0F, 1.0F, 14.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.3438F, -3.9871F, -3.5101F, -2.9252F, -0.2974F, -2.5808F));
		osso(p, "braco2_2", "braco2_2_r3", CubeListBuilder.create().texOffs(644, 192).addBox(-2.5F, 0.0F, -7.0F, 5.0F, 1.0F, 14.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.8477F, -4.1444F, -3.0491F, -2.7929F, 0.0456F, 2.7027F));
		osso(p, "braco2_2", "braco2_2_r4", CubeListBuilder.create().texOffs(432, 267).addBox(-2.5F, 0.0F, -6.5F, 5.0F, 1.0F, 13.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-3.7057F, -1.6169F, -3.7648F, -3.0213F, 0.3466F, 1.6711F));
		osso(p, "braco2_2", "braco2_2_r5", CubeListBuilder.create().texOffs(0, 377).addBox(-2.5F, 0.0F, -6.0F, 5.0F, 1.0F, 12.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.3723F, 1.0679F, -4.9415F, 2.8748F, 0.2974F, 0.5608F));
		osso(p, "braco2_2", "braco2_2_r6", CubeListBuilder.create().texOffs(468, 267).addBox(-2.5F, 0.0F, -6.5F, 5.0F, 1.0F, 13.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.8192F, 1.2252F, -5.4025F, 2.7431F, -0.0456F, -0.4389F));
		osso(p, "braco2_2", "braco2_3", CubeListBuilder.create(), PartPose.offset(-1.1749F, -3.5598F, -9.8F));
		osso(p, "braco2_3", "braco2_3_r1", CubeListBuilder.create().texOffs(504, 267).addBox(-2.5F, 0.0F, -6.5F, 5.0F, 1.0F, 13.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.0915F, -0.6009F, -4.672F, 2.9461F, -0.1972F, -1.5021F));
		osso(p, "braco2_3", "braco2_3_r2", CubeListBuilder.create().texOffs(348, 281).addBox(-2.0F, 0.0F, -6.5F, 4.0F, 1.0F, 13.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.8558F, -3.0582F, -3.9456F, -3.09F, -0.249F, -2.5773F));
		osso(p, "braco2_3", "braco2_3_r3", CubeListBuilder.create().texOffs(382, 281).addBox(-2.0F, 0.0F, -6.5F, 4.0F, 1.0F, 13.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.947F, -3.1571F, -3.4568F, -2.9226F, -0.051F, 2.6644F));
		osso(p, "braco2_3", "braco2_3_r4", CubeListBuilder.create().texOffs(540, 267).addBox(-2.5F, 0.0F, -6.5F, 5.0F, 1.0F, 13.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-3.5141F, -0.7987F, -3.6945F, -2.9945F, 0.1972F, 1.6395F));
		osso(p, "braco2_3", "braco2_3_r5", CubeListBuilder.create().texOffs(568, 377).addBox(-2.0F, 0.0F, -6.0F, 4.0F, 1.0F, 12.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.2784F, 1.6586F, -4.421F, 3.0424F, 0.249F, 0.5643F));
		osso(p, "braco2_3", "braco2_3_r6", CubeListBuilder.create().texOffs(600, 377).addBox(-2.0F, 0.0F, -6.0F, 4.0F, 1.0F, 12.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.5244F, 1.7576F, -4.9098F, 2.875F, 0.051F, -0.4772F));
		osso(p, "braco2_3", "braco2_4", CubeListBuilder.create(), PartPose.offset(-1.6275F, -1.7909F, -9.8F));
	}

	private static void parte9(Map<String, PartDefinition> p) {
		osso(p, "braco2_4", "braco2_4_r1", CubeListBuilder.create().texOffs(416, 281).addBox(-2.0F, 0.0F, -6.5F, 4.0F, 1.0F, 13.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.4965F, -0.3588F, -4.7099F, 2.9017F, -0.1175F, -1.5195F));
		osso(p, "braco2_4", "braco2_4_r2", CubeListBuilder.create().texOffs(450, 281).addBox(-2.0F, 0.0F, -6.5F, 4.0F, 1.0F, 13.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.3914F, -2.5285F, -4.1876F, 3.099F, -0.2486F, -2.5784F));
		osso(p, "braco2_4", "braco2_4_r3", CubeListBuilder.create().texOffs(484, 281).addBox(-2.0F, 0.0F, -6.5F, 4.0F, 1.0F, 13.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.0383F, -2.5906F, -3.6486F, -2.9676F, -0.1292F, 2.6427F));
		osso(p, "braco2_4", "braco2_4_r4", CubeListBuilder.create().texOffs(632, 377).addBox(-2.0F, 0.0F, -6.0F, 4.0F, 1.0F, 12.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-3.3629F, -0.483F, -3.6319F, -2.9488F, 0.1175F, 1.6221F));
		osso(p, "braco2_4", "braco2_4_r5", CubeListBuilder.create().texOffs(664, 377).addBox(-2.0F, 0.0F, -6.0F, 4.0F, 1.0F, 12.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.2578F, 1.6867F, -4.1542F, 3.1375F, 0.2486F, 0.5632F));
		osso(p, "braco2_4", "braco2_4_r6", CubeListBuilder.create().texOffs(518, 281).addBox(-2.0F, 0.0F, -6.5F, 4.0F, 1.0F, 13.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.1719F, 1.7488F, -4.6932F, 2.9207F, 0.1292F, -0.4989F));
		osso(p, "braco2_4", "braco2_5", CubeListBuilder.create(), PartPose.offset(-2.1473F, -1.0534F, -9.8F));
		osso(p, "braco2_5", "braco2_5_r1", CubeListBuilder.create().texOffs(552, 281).addBox(-2.0F, 0.0F, -6.5F, 4.0F, 1.0F, 13.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.8988F, -0.4459F, -4.7385F, 2.8492F, -0.1034F, -1.5224F));
		osso(p, "braco2_5", "braco2_5_r2", CubeListBuilder.create().texOffs(586, 281).addBox(-2.0F, 0.0F, -6.5F, 4.0F, 1.0F, 13.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.0481F, -2.3156F, -4.2653F, 3.0725F, -0.282F, -2.5773F));
		osso(p, "braco2_5", "braco2_5_r3", CubeListBuilder.create().texOffs(620, 281).addBox(-2.0F, 0.0F, -6.5F, 4.0F, 1.0F, 13.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.1209F, -2.3574F, -3.703F, -2.9387F, -0.1759F, 2.6324F));
		osso(p, "braco2_5", "braco2_5_r4", CubeListBuilder.create().texOffs(654, 281).addBox(-2.0F, 0.0F, -6.5F, 4.0F, 1.0F, 13.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-3.247F, -0.5296F, -3.6139F, -2.8951F, 0.1034F, 1.6192F));
		osso(p, "braco2_5", "braco2_5_r5", CubeListBuilder.create().texOffs(688, 281).addBox(-2.0F, 0.0F, -6.5F, 4.0F, 1.0F, 13.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.3002F, 1.34F, -4.0872F, -3.1184F, 0.282F, 0.5643F));
		osso(p, "braco2_5", "braco2_5_r6", CubeListBuilder.create().texOffs(722, 281).addBox(-2.0F, 0.0F, -6.5F, 4.0F, 1.0F, 13.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.2273F, 1.3818F, -4.6495F, 2.8927F, 0.1759F, -0.5092F));
		osso(p, "braco2_5", "braco2_6", CubeListBuilder.create(), PartPose.offset(-2.7067F, -1.1374F, -9.8F));
		osso(p, "braco2_6", "braco2_6_r1", CubeListBuilder.create().texOffs(748, 295).addBox(-1.5F, 0.0F, -6.5F, 3.0F, 1.0F, 13.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.434F, -0.5158F, -4.695F, 2.8163F, -0.1F, -1.5232F));
		osso(p, "braco2_6", "braco2_6_r2", CubeListBuilder.create().texOffs(780, 295).addBox(-1.5F, 0.0F, -6.5F, 3.0F, 1.0F, 13.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.3642F, -2.0969F, -4.283F, 3.0654F, -0.297F, -2.5764F));
		osso(p, "braco2_6", "braco2_6_r3", CubeListBuilder.create().texOffs(812, 295).addBox(-1.5F, 0.0F, -6.5F, 3.0F, 1.0F, 13.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.1095F, -2.1287F, -3.7732F, -2.9117F, -0.1941F, 2.6284F));
		osso(p, "braco2_6", "braco2_6_r4", CubeListBuilder.create().texOffs(844, 295).addBox(-1.5F, 0.0F, -6.5F, 3.0F, 1.0F, 13.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-3.0567F, -0.5795F, -3.6755F, -2.8619F, 0.1F, 1.6184F));
		osso(p, "braco2_6", "braco2_6_r5", CubeListBuilder.create().texOffs(876, 295).addBox(-1.5F, 0.0F, -6.5F, 3.0F, 1.0F, 13.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.2585F, 1.0017F, -4.0876F, -3.111F, 0.297F, 0.5652F));
		osso(p, "braco2_6", "braco2_6_r6", CubeListBuilder.create().texOffs(908, 295).addBox(-1.5F, 0.0F, -6.5F, 3.0F, 1.0F, 13.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.5132F, 1.0335F, -4.5973F, 2.866F, 0.1941F, -0.5132F));
		osso(p, "braco2_6", "braco2_7", CubeListBuilder.create(), PartPose.offset(-3.042F, -1.2709F, -9.8F));
		osso(p, "braco2_7", "braco2_7_r1", CubeListBuilder.create().texOffs(568, 390).addBox(-1.5F, 0.0F, -6.0F, 3.0F, 1.0F, 12.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.3768F, -0.2783F, -4.5271F, 2.8565F, -0.0533F, -1.5332F));
		osso(p, "braco2_7", "braco2_7_r2", CubeListBuilder.create().texOffs(940, 295).addBox(-1.5F, 0.0F, -6.5F, 3.0F, 1.0F, 13.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.3019F, -1.5877F, -4.2859F, 3.0492F, -0.2284F, -2.58F));
		osso(p, "braco2_7", "braco2_7_r3", CubeListBuilder.create().texOffs(972, 295).addBox(-1.5F, 0.0F, -6.5F, 3.0F, 1.0F, 13.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.7566F, -1.6206F, -3.9413F, -2.9704F, -0.1736F, 2.6331F));
		osso(p, "braco2_7", "braco2_7_r4", CubeListBuilder.create().texOffs(0, 309).addBox(-1.5F, 0.0F, -6.5F, 3.0F, 1.0F, 13.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.5326F, -0.3443F, -3.8379F, -2.9039F, 0.0533F, 1.6084F));
		osso(p, "braco2_7", "braco2_7_r5", CubeListBuilder.create().texOffs(32, 309).addBox(-1.5F, 0.0F, -6.5F, 3.0F, 1.0F, 13.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.8538F, 0.9651F, -4.0792F, -3.0958F, 0.2284F, 0.5616F));
		osso(p, "braco2_7", "braco2_7_r6", CubeListBuilder.create().texOffs(598, 390).addBox(-1.5F, 0.0F, -6.0F, 3.0F, 1.0F, 12.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.3991F, 0.9981F, -4.4238F, 2.9228F, 0.1736F, -0.5085F));
		osso(p, "braco2_7", "braco2_8", CubeListBuilder.create(), PartPose.offset(-2.5663F, -0.7722F, -9.8F));
		osso(p, "braco2_8", "braco2_8_r1", CubeListBuilder.create().texOffs(628, 390).addBox(-1.5F, 0.0F, -6.0F, 3.0F, 1.0F, 12.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.8556F, 0.2994F, -4.2563F, 3.0156F, 0.0586F, -1.5408F));
		osso(p, "braco2_8", "braco2_8_r2", CubeListBuilder.create().texOffs(658, 390).addBox(-1.5F, 0.0F, -6.0F, 3.0F, 1.0F, 12.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.2999F, -0.7363F, -4.2688F, 3.0265F, -0.0405F, -2.5885F));
		osso(p, "braco2_8", "braco2_8_r3", CubeListBuilder.create().texOffs(64, 309).addBox(-1.5F, 0.0F, -6.5F, 3.0F, 1.0F, 13.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.8728F, -0.7678F, -4.174F, 3.1275F, -0.0989F, 2.6437F));
		osso(p, "braco2_8", "braco2_8_r4", CubeListBuilder.create().texOffs(96, 309).addBox(-1.5F, 0.0F, -6.5F, 3.0F, 1.0F, 13.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.4898F, 0.2365F, -4.0667F, -3.0651F, -0.0586F, 1.6008F));
		osso(p, "braco2_8", "braco2_8_r5", CubeListBuilder.create().texOffs(688, 390).addBox(-1.5F, 0.0F, -6.0F, 3.0F, 1.0F, 12.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.9341F, 1.2722F, -4.0542F, -3.0749F, 0.0405F, 0.5531F));
		osso(p, "braco2_8", "braco2_8_r6", CubeListBuilder.create().texOffs(718, 390).addBox(-1.5F, 0.0F, -6.0F, 3.0F, 1.0F, 12.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.2386F, 1.3036F, -4.149F, 3.106F, 0.0989F, -0.4979F));
		osso(p, "braco2_8", "braco2_9", CubeListBuilder.create(), PartPose.offset(-0.8951F, 0.5166F, -9.8F));
		osso(p, "braco2_9", "braco2_9_r1", CubeListBuilder.create().texOffs(702, 403).addBox(-1.0F, 0.0F, -6.0F, 2.0F, 1.0F, 12.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.627F, 1.0629F, -4.0428F, -3.015F, 0.2097F, -1.5222F));
		osso(p, "braco2_9", "braco2_9_r2", CubeListBuilder.create().texOffs(994, 208).addBox(-1.0F, 0.0F, -6.5F, 2.0F, 1.0F, 13.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.2315F, 0.3195F, -4.2579F, 3.0029F, 0.2217F, -2.6025F));
		osso(p, "braco2_9", "braco2_9_r3", CubeListBuilder.create().texOffs(994, 281).addBox(-1.0F, 0.0F, -6.5F, 2.0F, 1.0F, 13.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.3686F, 0.3102F, -4.3733F, 2.8577F, 0.0104F, 2.6426F));
		osso(p, "braco2_9", "braco2_9_r4", CubeListBuilder.create().texOffs(160, 323).addBox(-1.0F, 0.0F, -6.5F, 2.0F, 1.0F, 13.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.0987F, 1.0444F, -4.2736F, 2.9676F, -0.2097F, 1.6194F));
		osso(p, "braco2_9", "braco2_9_r5", CubeListBuilder.create().texOffs(190, 323).addBox(-1.0F, 0.0F, -6.5F, 2.0F, 1.0F, 13.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.2968F, 1.7879F, -4.0585F, -3.0505F, -0.2217F, 0.539F));
	}

	private static void parte10(Map<String, PartDefinition> p) {
		osso(p, "braco2_9", "braco2_9_r6", CubeListBuilder.create().texOffs(730, 403).addBox(-1.0F, 0.0F, -6.0F, 2.0F, 1.0F, 12.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.1597F, 1.7971F, -3.9431F, -2.9053F, -0.0104F, -0.499F));
		osso(p, "braco2_9", "braco2_10", CubeListBuilder.create(), PartPose.offset(1.5801F, 2.3222F, -9.8F));
		osso(p, "braco2_10", "braco2_10_r1", CubeListBuilder.create().texOffs(340, 238).addBox(-1.0F, 0.0F, -7.0F, 2.0F, 1.0F, 14.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.2444F, 1.8523F, -4.0436F, -2.8028F, 0.3273F, -1.4881F));
		osso(p, "braco2_10", "braco2_10_r2", CubeListBuilder.create().texOffs(372, 238).addBox(-1.0F, 0.0F, -7.0F, 2.0F, 1.0F, 14.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.0091F, 1.3897F, -4.287F, 2.9652F, 0.4266F, -2.6202F));
		osso(p, "braco2_10", "braco2_10_r3", CubeListBuilder.create().texOffs(404, 238).addBox(-1.0F, 0.0F, -7.0F, 2.0F, 1.0F, 14.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.4608F, 1.4022F, -4.4543F, 2.6243F, 0.092F, 2.6265F));
		osso(p, "braco2_10", "braco2_10_r4", CubeListBuilder.create().texOffs(436, 238).addBox(-1.0F, 0.0F, -7.0F, 2.0F, 1.0F, 14.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.1477F, 1.8773F, -4.3783F, 2.759F, -0.3273F, 1.6535F));
		osso(p, "braco2_10", "braco2_10_r5", CubeListBuilder.create().texOffs(468, 238).addBox(-1.0F, 0.0F, -7.0F, 2.0F, 1.0F, 14.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.383F, 2.3399F, -4.1349F, -3.0093F, -0.4266F, 0.5214F));
		osso(p, "braco2_10", "braco2_10_r6", CubeListBuilder.create().texOffs(500, 238).addBox(-1.0F, 0.0F, -7.0F, 2.0F, 1.0F, 14.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.9314F, 2.3274F, -3.9676F, -2.6678F, -0.092F, -0.5151F));
		osso(p, "bracos", "braco3_1", CubeListBuilder.create(), PartPose.offset(4.7159F, -8.5084F, -1.0F));
		osso(p, "braco3_1", "braco3_1_r1", CubeListBuilder.create().texOffs(324, 364).addBox(-3.0F, 0.0F, -6.0F, 6.0F, 1.0F, 12.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.5223F, 1.3334F, -6.1153F, 2.9004F, -0.1816F, -0.6299F));
		osso(p, "braco3_1", "braco3_1_r2", CubeListBuilder.create().texOffs(360, 364).addBox(-3.0F, 0.0F, -6.0F, 6.0F, 1.0F, 12.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(3.9594F, -1.9799F, -5.1741F, -3.1037F, -0.2591F, -1.7034F));
		osso(p, "braco3_1", "braco3_1_r3", CubeListBuilder.create().texOffs(396, 364).addBox(-3.0F, 0.0F, -6.0F, 6.0F, 1.0F, 12.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.6963F, -4.8611F, -4.4588F, -2.9102F, -0.0758F, -2.7519F));
		osso(p, "braco3_1", "braco3_1_r4", CubeListBuilder.create().texOffs(432, 364).addBox(-3.0F, 0.0F, -6.0F, 6.0F, 1.0F, 12.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.0039F, -4.4291F, -4.6847F, -2.9896F, 0.1816F, 2.5116F));
		osso(p, "braco3_1", "braco3_1_r5", CubeListBuilder.create().texOffs(468, 364).addBox(-3.0F, 0.0F, -6.0F, 6.0F, 1.0F, 12.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-3.4409F, -1.1159F, -5.6259F, 3.014F, 0.2591F, 1.4382F));
		osso(p, "braco3_1", "braco3_1_r6", CubeListBuilder.create().texOffs(504, 364).addBox(-3.0F, 0.0F, -6.0F, 6.0F, 1.0F, 12.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.1778F, 1.7653F, -6.3412F, 2.8205F, 0.0758F, 0.3897F));
		osso(p, "braco3_1", "braco3_2", CubeListBuilder.create(), PartPose.offset(0.5185F, -3.0958F, -10.8F));
		osso(p, "braco3_2", "braco3_2_r1", CubeListBuilder.create().texOffs(682, 192).addBox(-2.5F, 0.0F, -7.0F, 5.0F, 1.0F, 14.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.7829F, 1.4771F, -5.3057F, 2.925F, -0.1326F, -0.6405F));
		osso(p, "braco3_2", "braco3_2_r2", CubeListBuilder.create().texOffs(720, 192).addBox(-2.5F, 0.0F, -7.0F, 5.0F, 1.0F, 14.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(3.0252F, -1.4224F, -4.6199F, 3.1215F, -0.238F, -1.703F));
		osso(p, "braco3_2", "braco3_2_r3", CubeListBuilder.create().texOffs(758, 192).addBox(-2.5F, 0.0F, -7.0F, 5.0F, 1.0F, 14.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.0666F, -3.91F, -3.9874F, -2.9696F, -0.1038F, -2.7591F));
		osso(p, "braco3_2", "braco3_2_r4", CubeListBuilder.create().texOffs(796, 192).addBox(-2.5F, 0.0F, -7.0F, 5.0F, 1.0F, 14.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.1343F, -3.498F, -4.0405F, -2.9725F, 0.1326F, 2.5011F));
		osso(p, "braco3_2", "braco3_2_r5", CubeListBuilder.create().texOffs(576, 267).addBox(-2.5F, 0.0F, -6.5F, 5.0F, 1.0F, 13.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-3.3766F, -0.5985F, -4.7263F, 3.1146F, 0.238F, 1.4386F));
		osso(p, "braco3_2", "braco3_2_r6", CubeListBuilder.create().texOffs(612, 267).addBox(-2.5F, 0.0F, -6.5F, 5.0F, 1.0F, 13.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.418F, 1.889F, -5.3588F, 2.9226F, 0.1038F, 0.3825F));
		osso(p, "braco3_2", "braco3_3", CubeListBuilder.create(), PartPose.offset(-0.3393F, -2.3902F, -10.8F));
		osso(p, "braco3_3", "braco3_3_r1", CubeListBuilder.create().texOffs(834, 192).addBox(-2.5F, 0.0F, -7.0F, 5.0F, 1.0F, 14.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.4961F, 1.0523F, -5.2872F, 2.905F, -0.1197F, -0.643F));
		osso(p, "braco3_3", "braco3_3_r2", CubeListBuilder.create().texOffs(872, 192).addBox(-2.5F, 0.0F, -7.0F, 5.0F, 1.0F, 14.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.5925F, -1.5048F, -4.684F, 3.1048F, -0.2502F, -1.7029F));
		osso(p, "braco3_3", "braco3_3_r3", CubeListBuilder.create().texOffs(756, 281).addBox(-2.0F, 0.0F, -6.5F, 4.0F, 1.0F, 13.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.8666F, -3.6834F, -4.0665F, -2.9639F, -0.1285F, -2.7647F));
		osso(p, "braco3_3", "braco3_3_r4", CubeListBuilder.create().texOffs(648, 267).addBox(-2.5F, 0.0F, -6.5F, 5.0F, 1.0F, 13.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.9555F, -3.3048F, -4.0522F, -2.9494F, 0.1197F, 2.4986F));
		osso(p, "braco3_3", "braco3_3_r5", CubeListBuilder.create().texOffs(418, 208).addBox(-2.0F, 0.0F, -7.0F, 4.0F, 1.0F, 14.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-3.0518F, -0.7476F, -4.6554F, 3.1341F, 0.2502F, 1.4386F));
		osso(p, "braco3_3", "braco3_3_r6", CubeListBuilder.create().texOffs(454, 208).addBox(-2.0F, 0.0F, -7.0F, 4.0F, 1.0F, 14.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.326F, 1.4309F, -5.2729F, 2.9193F, 0.1285F, 0.3769F));
		osso(p, "braco3_3", "braco3_4", CubeListBuilder.create(), PartPose.offset(-0.5173F, -2.5891F, -10.8F));
		osso(p, "braco3_4", "braco3_4_r1", CubeListBuilder.create().texOffs(490, 208).addBox(-2.0F, 0.0F, -7.0F, 4.0F, 1.0F, 14.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.3807F, 0.3868F, -5.2898F, 2.8621F, -0.1597F, -0.633F));
		osso(p, "braco3_4", "braco3_4_r2", CubeListBuilder.create().texOffs(526, 208).addBox(-2.0F, 0.0F, -7.0F, 4.0F, 1.0F, 14.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.3433F, -1.8151F, -4.641F, 3.1313F, -0.2968F, -1.7032F));
		osso(p, "braco3_4", "braco3_4_r3", CubeListBuilder.create().texOffs(562, 208).addBox(-2.0F, 0.0F, -7.0F, 4.0F, 1.0F, 14.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.8365F, -3.7006F, -4.0289F, -2.8947F, -0.1338F, -2.7657F));
		osso(p, "braco3_4", "braco3_4_r4", CubeListBuilder.create().texOffs(598, 208).addBox(-2.0F, 0.0F, -7.0F, 4.0F, 1.0F, 14.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.633F, -3.3844F, -4.0657F, -2.9045F, 0.1597F, 2.5086F));
		osso(p, "braco3_4", "braco3_4_r5", CubeListBuilder.create().texOffs(634, 208).addBox(-2.0F, 0.0F, -7.0F, 4.0F, 1.0F, 14.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.5956F, -1.1825F, -4.7145F, 3.1094F, 0.2968F, 1.4384F));
		osso(p, "braco3_4", "braco3_4_r6", CubeListBuilder.create().texOffs(670, 208).addBox(-2.0F, 0.0F, -7.0F, 4.0F, 1.0F, 14.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.0888F, 0.703F, -5.3266F, 2.8523F, 0.1338F, 0.3759F));
		osso(p, "braco3_4", "braco3_5", CubeListBuilder.create(), PartPose.offset(-0.3074F, -3.398F, -10.8F));
		osso(p, "braco3_5", "braco3_5_r1", CubeListBuilder.create().texOffs(706, 208).addBox(-2.0F, 0.0F, -7.0F, 4.0F, 1.0F, 14.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.3686F, -0.0726F, -5.2098F, 2.8491F, -0.2023F, -0.622F));
		osso(p, "braco3_5", "braco3_5_r2", CubeListBuilder.create().texOffs(742, 208).addBox(-2.0F, 0.0F, -7.0F, 4.0F, 1.0F, 14.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.2003F, -1.9495F, -4.5757F, -3.1093F, -0.3155F, -1.7033F));
		osso(p, "braco3_5", "braco3_5_r3", CubeListBuilder.create().texOffs(778, 208).addBox(-2.0F, 0.0F, -7.0F, 4.0F, 1.0F, 14.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.9011F, -3.5794F, -4.0552F, -2.8417F, -0.1096F, -2.7584F));
	}

	private static void parte11(Map<String, PartDefinition> p) {
		osso(p, "braco3_5", "braco3_5_r4", CubeListBuilder.create().texOffs(814, 208).addBox(-2.0F, 0.0F, -7.0F, 4.0F, 1.0F, 14.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.2298F, -3.3323F, -4.1688F, -2.891F, 0.2023F, 2.5196F));
		osso(p, "braco3_5", "braco3_5_r5", CubeListBuilder.create().texOffs(850, 208).addBox(-2.0F, 0.0F, -7.0F, 4.0F, 1.0F, 14.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.0615F, -1.4553F, -4.8029F, 3.0677F, 0.3155F, 1.4383F));
		osso(p, "braco3_5", "braco3_5_r6", CubeListBuilder.create().texOffs(886, 208).addBox(-2.0F, 0.0F, -7.0F, 4.0F, 1.0F, 14.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.7623F, 0.1745F, -5.3235F, 2.8002F, 0.1096F, 0.3832F));
		osso(p, "braco3_5", "braco3_6", CubeListBuilder.create(), PartPose.offset(0.1269F, -3.884F, -10.8F));
		osso(p, "braco3_6", "braco3_6_r1", CubeListBuilder.create().texOffs(128, 309).addBox(-1.5F, 0.0F, -6.5F, 3.0F, 1.0F, 13.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.44F, 0.0894F, -4.9815F, 2.9264F, -0.2027F, -0.6182F));
		osso(p, "braco3_6", "braco3_6_r2", CubeListBuilder.create().texOffs(922, 208).addBox(-2.0F, 0.0F, -7.0F, 4.0F, 1.0F, 14.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.1531F, -1.5153F, -4.5173F, -3.0642F, -0.2438F, -1.694F));
		osso(p, "braco3_6", "braco3_6_r3", CubeListBuilder.create().texOffs(504, 223).addBox(-1.5F, 0.0F, -7.0F, 3.0F, 1.0F, 14.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.0653F, -2.937F, -4.223F, -2.8751F, -0.0396F, -2.7365F));
		osso(p, "braco3_6", "braco3_6_r4", CubeListBuilder.create().texOffs(538, 223).addBox(-1.5F, 0.0F, -7.0F, 3.0F, 1.0F, 14.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.7356F, -2.754F, -4.3929F, -2.9698F, 0.2027F, 2.5234F));
		osso(p, "braco3_6", "braco3_6_r5", CubeListBuilder.create().texOffs(958, 208).addBox(-2.0F, 0.0F, -7.0F, 4.0F, 1.0F, 14.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.4487F, -1.1492F, -4.857F, 3.0219F, 0.2438F, 1.4476F));
		osso(p, "braco3_6", "braco3_6_r6", CubeListBuilder.create().texOffs(572, 223).addBox(-1.5F, 0.0F, -7.0F, 3.0F, 1.0F, 14.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.3609F, 0.2725F, -5.1514F, 2.832F, 0.0396F, 0.4051F));
		osso(p, "braco3_6", "braco3_7", CubeListBuilder.create(), PartPose.offset(0.7631F, -3.1273F, -10.8F));
		osso(p, "braco3_7", "braco3_7_r1", CubeListBuilder.create().texOffs(160, 309).addBox(-1.5F, 0.0F, -6.5F, 3.0F, 1.0F, 13.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.4639F, 0.9156F, -4.6572F, 3.1125F, -0.1314F, -0.6113F));
		osso(p, "braco3_7", "braco3_7_r2", CubeListBuilder.create().texOffs(606, 223).addBox(-1.5F, 0.0F, -7.0F, 3.0F, 1.0F, 14.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.0842F, -0.4281F, -4.492F, -3.0348F, -0.0609F, -1.6647F));
		osso(p, "braco3_7", "braco3_7_r3", CubeListBuilder.create().texOffs(640, 223).addBox(-1.5F, 0.0F, -7.0F, 3.0F, 1.0F, 14.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.223F, -1.6423F, -4.5007F, -3.0293F, 0.0706F, -2.7079F));
		osso(p, "braco3_7", "braco3_7_r4", CubeListBuilder.create().texOffs(674, 223).addBox(-1.5F, 0.0F, -7.0F, 3.0F, 1.0F, 14.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.2586F, -1.5129F, -4.6746F, 3.1261F, 0.1314F, 2.5303F));
		osso(p, "braco3_7", "braco3_7_r5", CubeListBuilder.create().texOffs(708, 223).addBox(-1.5F, 0.0F, -7.0F, 3.0F, 1.0F, 14.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.8789F, -0.1692F, -4.8398F, 2.991F, 0.0609F, 1.4769F));
		osso(p, "braco3_7", "braco3_7_r6", CubeListBuilder.create().texOffs(192, 309).addBox(-1.5F, 0.0F, -6.5F, 3.0F, 1.0F, 13.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.0177F, 1.0451F, -4.8312F, 2.9841F, -0.0706F, 0.4337F));
		osso(p, "braco3_7", "braco3_8", CubeListBuilder.create(), PartPose.offset(1.3489F, -0.8689F, -10.8F));
		osso(p, "braco3_8", "braco3_8_r1", CubeListBuilder.create().texOffs(224, 309).addBox(-1.5F, 0.0F, -6.5F, 3.0F, 1.0F, 13.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.228F, 2.0242F, -4.4173F, -2.9406F, 0.0069F, -0.5824F));
		osso(p, "braco3_8", "braco3_8_r2", CubeListBuilder.create().texOffs(742, 223).addBox(-1.5F, 0.0F, -7.0F, 3.0F, 1.0F, 14.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.7589F, 0.9838F, -4.5443F, -3.0515F, 0.1814F, -1.6274F));
		osso(p, "braco3_8", "braco3_8_r3", CubeListBuilder.create().texOffs(776, 223).addBox(-1.5F, 0.0F, -7.0F, 3.0F, 1.0F, 14.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.1149F, 0.0266F, -4.7842F, 3.0069F, 0.1732F, -2.6935F));
		osso(p, "braco3_8", "braco3_8_r4", CubeListBuilder.create().texOffs(810, 223).addBox(-1.5F, 0.0F, -7.0F, 3.0F, 1.0F, 14.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.0599F, 0.1096F, -4.8972F, 2.8975F, -0.0069F, 2.5592F));
		osso(p, "braco3_8", "braco3_8_r5", CubeListBuilder.create().texOffs(844, 223).addBox(-1.5F, 0.0F, -7.0F, 3.0F, 1.0F, 14.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.5907F, 1.15F, -4.7702F, 3.0077F, -0.1814F, 1.5142F));
		osso(p, "braco3_8", "braco3_8_r6", CubeListBuilder.create().texOffs(256, 309).addBox(-1.5F, 0.0F, -6.5F, 3.0F, 1.0F, 13.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0532F, 2.1073F, -4.5303F, -3.0506F, -0.1732F, 0.4481F));
		osso(p, "braco3_8", "braco3_9", CubeListBuilder.create(), PartPose.offset(1.3541F, 2.2272F, -10.8F));
		osso(p, "braco3_9", "braco3_9_r1", CubeListBuilder.create().texOffs(532, 238).addBox(-1.0F, 0.0F, -7.0F, 2.0F, 1.0F, 14.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.6497F, 2.8854F, -4.3966F, -2.7857F, 0.1627F, -0.5339F));
		osso(p, "braco3_9", "braco3_9_r2", CubeListBuilder.create().texOffs(878, 223).addBox(-1.5F, 0.0F, -7.0F, 3.0F, 1.0F, 14.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.0609F, 2.1641F, -4.6658F, -3.1307F, 0.3807F, -1.6074F));
		osso(p, "braco3_9", "braco3_9_r3", CubeListBuilder.create().texOffs(564, 238).addBox(-1.0F, 0.0F, -7.0F, 2.0F, 1.0F, 14.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.5982F, 1.4811F, -4.959F, 2.7741F, 0.2106F, -2.6922F));
		osso(p, "braco3_9", "braco3_9_r4", CubeListBuilder.create().texOffs(596, 238).addBox(-1.0F, 0.0F, -7.0F, 2.0F, 1.0F, 14.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.2757F, 1.5195F, -4.9831F, 2.7444F, -0.1627F, 2.6077F));
		osso(p, "braco3_9", "braco3_9_r5", CubeListBuilder.create().texOffs(912, 223).addBox(-1.5F, 0.0F, -7.0F, 3.0F, 1.0F, 14.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.6869F, 2.2408F, -4.7139F, 3.089F, -0.3807F, 1.5342F));
		osso(p, "braco3_9", "braco3_9_r6", CubeListBuilder.create().texOffs(628, 238).addBox(-1.0F, 0.0F, -7.0F, 2.0F, 1.0F, 14.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.2242F, 2.9238F, -4.4207F, -2.8153F, -0.2106F, 0.4494F));
		osso(p, "braco3_9", "braco3_10", CubeListBuilder.create(), PartPose.offset(0.4956F, 4.8717F, -10.8F));
		osso(p, "braco3_10", "braco3_10_r1", CubeListBuilder.create().texOffs(990, 176).addBox(-1.0F, 0.0F, -7.5F, 2.0F, 1.0F, 15.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.0875F, 3.0786F, -4.5133F, -2.7573F, 0.271F, -0.4925F));
		osso(p, "braco3_10", "braco3_10_r2", CubeListBuilder.create().texOffs(196, 192).addBox(-1.0F, 0.0F, -7.5F, 2.0F, 1.0F, 15.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.1829F, 2.6336F, -4.7545F, 3.0447F, 0.4781F, -1.6075F));
		osso(p, "braco3_10", "braco3_10_r3", CubeListBuilder.create().texOffs(230, 192).addBox(-1.0F, 0.0F, -7.5F, 2.0F, 1.0F, 15.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.1199F, 2.1965F, -4.9707F, 2.6484F, 0.1936F, -2.686F));
		osso(p, "braco3_10", "braco3_10_r4", CubeListBuilder.create().texOffs(264, 192).addBox(-1.0F, 0.0F, -7.5F, 2.0F, 1.0F, 15.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.6931F, 2.2043F, -4.9458F, 2.7166F, -0.271F, 2.6491F));
		osso(p, "braco3_10", "braco3_10_r5", CubeListBuilder.create().texOffs(298, 192).addBox(-1.0F, 0.0F, -7.5F, 2.0F, 1.0F, 15.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.9636F, 2.6493F, -4.7046F, -3.0853F, -0.4781F, 1.5341F));
		osso(p, "braco3_10", "braco3_10_r6", CubeListBuilder.create().texOffs(332, 192).addBox(-1.0F, 0.0F, -7.5F, 2.0F, 1.0F, 15.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.6608F, 3.0864F, -4.4884F, -2.689F, -0.1936F, 0.4556F));
		osso(p, "bracos", "braco4_1", CubeListBuilder.create(), PartPose.offset(6.3517F, -3.8421F, -1.0F));
		osso(p, "braco4_1", "braco4_1_r1", CubeListBuilder.create().texOffs(622, 465).addBox(-3.0F, 0.0F, -5.0F, 6.0F, 1.0F, 10.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.7971F, 2.5251F, -5.4035F, 2.8179F, -0.2392F, 0.1847F));
	}

	private static void parte12(Map<String, PartDefinition> p) {
		osso(p, "braco4_1", "braco4_1_r2", CubeListBuilder.create().texOffs(654, 465).addBox(-3.0F, 0.0F, -5.0F, 6.0F, 1.0F, 10.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(4.0929F, 1.3165F, -4.1358F, -3.1276F, -0.359F, -0.9103F));
		osso(p, "braco4_1", "braco4_1_r3", CubeListBuilder.create().texOffs(686, 465).addBox(-3.0F, 0.0F, -5.0F, 6.0F, 1.0F, 10.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(4.5106F, -2.2545F, -3.1323F, -2.8649F, -0.1146F, -1.9639F));
		osso(p, "braco4_1", "braco4_1_r4", CubeListBuilder.create().texOffs(718, 465).addBox(-3.0F, 0.0F, -5.0F, 6.0F, 1.0F, 10.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.6325F, -4.6169F, -3.3965F, -2.9251F, 0.2392F, -2.9568F));
		osso(p, "braco4_1", "braco4_1_r5", CubeListBuilder.create().texOffs(750, 465).addBox(-3.0F, 0.0F, -5.0F, 6.0F, 1.0F, 10.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.6633F, -3.4083F, -4.6642F, 3.0205F, 0.359F, 2.2313F));
		osso(p, "braco4_1", "braco4_1_r6", CubeListBuilder.create().texOffs(782, 465).addBox(-3.0F, 0.0F, -5.0F, 6.0F, 1.0F, 10.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.0809F, 0.1627F, -5.6677F, 2.7574F, 0.1146F, 1.1777F));
		osso(p, "braco4_1", "braco4_2", CubeListBuilder.create(), PartPose.offset(2.4297F, -2.0918F, -8.8F));
		osso(p, "braco4_2", "braco4_2_r1", CubeListBuilder.create().texOffs(34, 377).addBox(-2.5F, 0.0F, -6.0F, 5.0F, 1.0F, 12.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.0093F, 2.0289F, -4.6607F, 2.8008F, -0.295F, 0.2027F));
		osso(p, "braco4_2", "braco4_2_r2", CubeListBuilder.create().texOffs(68, 377).addBox(-2.5F, 0.0F, -6.0F, 5.0F, 1.0F, 12.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(3.7928F, 1.0341F, -3.3709F, -3.0678F, -0.4135F, -0.9165F));
		osso(p, "braco4_2", "braco4_2_r3", CubeListBuilder.create().texOffs(102, 377).addBox(-2.5F, 0.0F, -6.0F, 5.0F, 1.0F, 12.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(4.1236F, -2.0315F, -2.4154F, -2.7684F, -0.1113F, -1.9625F));
		osso(p, "braco4_2", "braco4_2_r4", CubeListBuilder.create().texOffs(136, 377).addBox(-2.5F, 0.0F, -6.0F, 5.0F, 1.0F, 12.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.6709F, -4.1024F, -2.7498F, -2.8543F, 0.295F, -2.9389F));
		osso(p, "braco4_2", "braco4_2_r5", CubeListBuilder.create().texOffs(170, 377).addBox(-2.5F, 0.0F, -6.0F, 5.0F, 1.0F, 12.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.1126F, -3.1077F, -4.0397F, 3.0139F, 0.4135F, 2.2251F));
		osso(p, "braco4_2", "braco4_2_r6", CubeListBuilder.create().texOffs(204, 377).addBox(-2.5F, 0.0F, -6.0F, 5.0F, 1.0F, 12.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.4434F, -0.042F, -4.9951F, 2.7142F, 0.1113F, 1.179F));
		osso(p, "braco4_2", "braco4_3", CubeListBuilder.create(), PartPose.offset(3.1182F, -2.4305F, -8.8F));
		osso(p, "braco4_3", "braco4_3_r1", CubeListBuilder.create().texOffs(790, 281).addBox(-2.0F, 0.0F, -6.5F, 4.0F, 1.0F, 13.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.6192F, 1.5524F, -4.6195F, 2.7581F, -0.3832F, 0.2331F));
		osso(p, "braco4_3", "braco4_3_r2", CubeListBuilder.create().texOffs(238, 377).addBox(-2.5F, 0.0F, -6.0F, 5.0F, 1.0F, 12.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(3.978F, 0.7341F, -3.2554F, -2.9851F, -0.474F, -0.9276F));
		osso(p, "braco4_3", "braco4_3_r3", CubeListBuilder.create().texOffs(272, 377).addBox(-2.5F, 0.0F, -6.0F, 5.0F, 1.0F, 12.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(4.2503F, -1.9581F, -2.3688F, -2.656F, -0.0831F, -1.949F));
		osso(p, "braco4_3", "braco4_3_r4", CubeListBuilder.create().texOffs(824, 281).addBox(-2.0F, 0.0F, -6.5F, 4.0F, 1.0F, 13.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.1639F, -3.8319F, -2.8463F, -2.8061F, 0.3832F, -2.9085F));
		osso(p, "braco4_3", "braco4_3_r5", CubeListBuilder.create().texOffs(684, 267).addBox(-2.5F, 0.0F, -6.5F, 5.0F, 1.0F, 13.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.1948F, -3.0135F, -4.2104F, 2.9367F, 0.474F, 2.214F));
		osso(p, "braco4_3", "braco4_3_r6", CubeListBuilder.create().texOffs(720, 267).addBox(-2.5F, 0.0F, -6.5F, 5.0F, 1.0F, 13.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.4672F, -0.3214F, -5.097F, 2.6084F, 0.0831F, 1.1926F));
		osso(p, "braco4_3", "braco4_4", CubeListBuilder.create(), PartPose.offset(4.3493F, -2.6658F, -8.8F));
		osso(p, "braco4_4", "braco4_4_r1", CubeListBuilder.create().texOffs(858, 281).addBox(-2.0F, 0.0F, -6.5F, 4.0F, 1.0F, 13.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.9863F, 1.5026F, -4.4285F, 2.7867F, -0.455F, 0.259F));
		osso(p, "braco4_4", "braco4_4_r2", CubeListBuilder.create().texOffs(892, 281).addBox(-2.0F, 0.0F, -6.5F, 4.0F, 1.0F, 13.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(4.0057F, 0.8098F, -3.1466F, -2.8861F, -0.4696F, -0.9249F));
		osso(p, "braco4_4", "braco4_4_r3", CubeListBuilder.create().texOffs(926, 281).addBox(-2.0F, 0.0F, -6.5F, 4.0F, 1.0F, 13.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(4.3005F, -1.5677F, -2.4776F, -2.5965F, -0.013F, -1.9093F));
		osso(p, "braco4_4", "braco4_4_r4", CubeListBuilder.create().texOffs(960, 281).addBox(-2.0F, 0.0F, -6.5F, 4.0F, 1.0F, 13.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.5758F, -3.2523F, -3.0906F, -2.8334F, 0.455F, -2.8826F));
		osso(p, "braco4_4", "braco4_4_r5", CubeListBuilder.create().texOffs(0, 295).addBox(-2.0F, 0.0F, -6.5F, 4.0F, 1.0F, 13.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.5563F, -2.5595F, -4.3726F, 2.8405F, 0.4696F, 2.2167F));
		osso(p, "braco4_4", "braco4_4_r6", CubeListBuilder.create().texOffs(34, 295).addBox(-2.0F, 0.0F, -6.5F, 4.0F, 1.0F, 13.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.2616F, -0.1821F, -5.0415F, 2.5509F, 0.013F, 1.2323F));
		osso(p, "braco4_4", "braco4_5", CubeListBuilder.create(), PartPose.offset(5.2615F, -2.0963F, -8.8F));
		osso(p, "braco4_5", "braco4_5_r1", CubeListBuilder.create().texOffs(696, 377).addBox(-2.0F, 0.0F, -6.0F, 4.0F, 1.0F, 12.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.6909F, 1.9305F, -4.0641F, 2.9294F, -0.4531F, 0.269F));
		osso(p, "braco4_5", "braco4_5_r2", CubeListBuilder.create().texOffs(68, 295).addBox(-2.0F, 0.0F, -6.5F, 4.0F, 1.0F, 13.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(3.5081F, 1.337F, -3.096F, -2.8177F, -0.3517F, -0.8755F));
		osso(p, "braco4_5", "braco4_5_r3", CubeListBuilder.create().texOffs(102, 295).addBox(-2.0F, 0.0F, -6.5F, 4.0F, 1.0F, 13.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(3.9178F, -0.7386F, -2.7883F, -2.6554F, 0.0952F, -1.8442F));
		osso(p, "braco4_5", "braco4_5_r4", CubeListBuilder.create().texOffs(136, 295).addBox(-2.0F, 0.0F, -6.5F, 4.0F, 1.0F, 13.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.5105F, -2.2208F, -3.4487F, -2.978F, 0.4531F, -2.8726F));
		osso(p, "braco4_5", "braco4_5_r5", CubeListBuilder.create().texOffs(170, 295).addBox(-2.0F, 0.0F, -6.5F, 4.0F, 1.0F, 13.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.6933F, -1.6274F, -4.4168F, 2.7715F, 0.3517F, 2.2661F));
		osso(p, "braco4_5", "braco4_5_r6", CubeListBuilder.create().texOffs(728, 377).addBox(-2.0F, 0.0F, -6.0F, 4.0F, 1.0F, 12.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.2836F, 0.4482F, -4.7245F, 2.6066F, -0.0952F, 1.2974F));
		osso(p, "braco4_5", "braco4_6", CubeListBuilder.create(), PartPose.offset(4.9481F, -0.4787F, -8.8F));
		osso(p, "braco4_6", "braco4_6_r1", CubeListBuilder.create().texOffs(760, 377).addBox(-2.0F, 0.0F, -6.0F, 4.0F, 1.0F, 12.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.6589F, 2.4558F, -3.6151F, -3.1172F, -0.3304F, 0.2856F));
		osso(p, "braco4_6", "braco4_6_r2", CubeListBuilder.create().texOffs(748, 390).addBox(-1.5F, 0.0F, -6.0F, 3.0F, 1.0F, 12.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.34F, 2.0108F, -3.1577F, -2.8225F, -0.1146F, -0.7788F));
		osso(p, "braco4_6", "braco4_6_r3", CubeListBuilder.create().texOffs(778, 390).addBox(-1.5F, 0.0F, -6.0F, 3.0F, 1.0F, 12.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.8579F, 0.2855F, -3.2596F, -2.8728F, 0.2119F, -1.7823F));
		osso(p, "braco4_6", "braco4_6_r4", CubeListBuilder.create().texOffs(792, 377).addBox(-2.0F, 0.0F, -6.0F, 4.0F, 1.0F, 12.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.6947F, -0.9947F, -3.8189F, 3.0669F, 0.3304F, -2.856F));
		osso(p, "braco4_6", "braco4_6_r5", CubeListBuilder.create().texOffs(808, 390).addBox(-1.5F, 0.0F, -6.0F, 3.0F, 1.0F, 12.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0136F, -0.5497F, -4.2764F, 2.7726F, 0.1146F, 2.3628F));
		osso(p, "braco4_6", "braco4_6_r6", CubeListBuilder.create().texOffs(224, 441).addBox(-1.5F, 0.0F, -5.5F, 3.0F, 1.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.5043F, 1.1756F, -4.1745F, 2.8193F, -0.2119F, 1.3593F));
	}

	private static void parte13(Map<String, PartDefinition> p) {
		osso(p, "braco4_6", "braco4_7", CubeListBuilder.create(), PartPose.offset(2.968F, 1.5437F, -8.8F));
		osso(p, "braco4_7", "braco4_7_r1", CubeListBuilder.create().texOffs(838, 390).addBox(-1.5F, 0.0F, -6.0F, 3.0F, 1.0F, 12.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.6933F, 2.6163F, -3.2926F, -2.8793F, -0.0995F, 0.3391F));
		osso(p, "braco4_7", "braco4_7_r2", CubeListBuilder.create().texOffs(868, 390).addBox(-1.5F, 0.0F, -6.0F, 3.0F, 1.0F, 12.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.76F, 2.3657F, -3.3594F, -2.9265F, 0.1786F, -0.6875F));
		osso(p, "braco4_7", "braco4_7_r3", CubeListBuilder.create().texOffs(898, 390).addBox(-1.5F, 0.0F, -6.0F, 3.0F, 1.0F, 12.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.2572F, 1.0146F, -3.7481F, 3.0674F, 0.2775F, -1.7558F));
		osso(p, "braco4_7", "braco4_7_r4", CubeListBuilder.create().texOffs(928, 390).addBox(-1.5F, 0.0F, -6.0F, 3.0F, 1.0F, 12.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.3011F, -0.0859F, -4.07F, 2.8298F, 0.0995F, -2.8025F));
		osso(p, "braco4_7", "braco4_7_r5", CubeListBuilder.create().texOffs(958, 390).addBox(-1.5F, 0.0F, -6.0F, 3.0F, 1.0F, 12.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.1522F, 0.1647F, -4.0031F, 2.8748F, -0.1786F, 2.4541F));
		osso(p, "braco4_7", "braco4_7_r6", CubeListBuilder.create().texOffs(252, 441).addBox(-1.5F, 0.0F, -5.5F, 3.0F, 1.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.6494F, 1.5158F, -3.6144F, -3.1186F, -0.2775F, 1.3858F));
		osso(p, "braco4_7", "braco4_8", CubeListBuilder.create(), PartPose.offset(-0.1631F, 2.8927F, -8.8F));
		osso(p, "braco4_8", "braco4_8_r1", CubeListBuilder.create().texOffs(988, 390).addBox(-1.5F, 0.0F, -6.0F, 3.0F, 1.0F, 12.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.8212F, 2.2898F, -3.2601F, -2.7523F, 0.1449F, 0.417F));
		osso(p, "braco4_8", "braco4_8_r2", CubeListBuilder.create().texOffs(288, 309).addBox(-1.5F, 0.0F, -6.5F, 3.0F, 1.0F, 13.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.7085F, 2.183F, -3.6269F, -3.1041F, 0.4055F, -0.6499F));
		osso(p, "braco4_8", "braco4_8_r3", CubeListBuilder.create().texOffs(320, 309).addBox(-1.5F, 0.0F, -6.5F, 3.0F, 1.0F, 13.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.3257F, 1.1532F, -4.0665F, 2.7606F, 0.2528F, -1.7468F));
		osso(p, "braco4_8", "braco4_8_r4", CubeListBuilder.create().texOffs(0, 403).addBox(-1.5F, 0.0F, -6.0F, 3.0F, 1.0F, 12.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.0557F, 0.2302F, -4.1393F, 2.704F, -0.1449F, -2.7246F));
		osso(p, "braco4_8", "braco4_8_r5", CubeListBuilder.create().texOffs(30, 403).addBox(-1.5F, 0.0F, -6.0F, 3.0F, 1.0F, 12.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.1685F, 0.337F, -3.7724F, 3.0554F, -0.4055F, 2.4917F));
		osso(p, "braco4_8", "braco4_8_r6", CubeListBuilder.create().texOffs(60, 403).addBox(-1.5F, 0.0F, -6.0F, 3.0F, 1.0F, 12.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.5512F, 1.3668F, -3.3328F, -2.8081F, -0.2528F, 1.3948F));
		osso(p, "braco4_8", "braco4_9", CubeListBuilder.create(), PartPose.offset(-3.1398F, 2.988F, -8.8F));
		osso(p, "braco4_9", "braco4_9_r1", CubeListBuilder.create().texOffs(220, 323).addBox(-1.0F, 0.0F, -6.5F, 2.0F, 1.0F, 13.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.3661F, 1.6464F, -3.4127F, -2.7505F, 0.308F, 0.4795F));
		osso(p, "braco4_9", "braco4_9_r2", CubeListBuilder.create().texOffs(250, 323).addBox(-1.0F, 0.0F, -6.5F, 2.0F, 1.0F, 13.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.585F, 1.5982F, -3.8055F, 3.013F, 0.4936F, -0.652F));
		osso(p, "braco4_9", "braco4_9_r3", CubeListBuilder.create().texOffs(280, 323).addBox(-1.0F, 0.0F, -6.5F, 2.0F, 1.0F, 13.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.3039F, 0.8356F, -4.1317F, 2.6135F, 0.1721F, -1.7179F));
		osso(p, "braco4_9", "braco4_9_r4", CubeListBuilder.create().texOffs(310, 323).addBox(-1.0F, 0.0F, -6.5F, 2.0F, 1.0F, 13.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.8039F, 0.1212F, -4.0651F, 2.703F, -0.308F, -2.6621F));
		osso(p, "braco4_9", "braco4_9_r5", CubeListBuilder.create().texOffs(340, 323).addBox(-1.0F, 0.0F, -6.5F, 2.0F, 1.0F, 13.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.585F, 0.1694F, -3.6723F, -3.0601F, -0.4936F, 2.4896F));
		osso(p, "braco4_9", "braco4_9_r6", CubeListBuilder.create().texOffs(370, 323).addBox(-1.0F, 0.0F, -6.5F, 2.0F, 1.0F, 13.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.8661F, 0.932F, -3.3461F, -2.6606F, -0.1721F, 1.4236F));
		osso(p, "braco4_9", "braco4_10", CubeListBuilder.create(), PartPose.offset(-4.7638F, 2.1539F, -8.8F));
		osso(p, "braco4_10", "braco4_10_r1", CubeListBuilder.create().texOffs(400, 323).addBox(-1.0F, 0.0F, -6.5F, 2.0F, 1.0F, 13.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.2271F, 0.9483F, -3.5601F, -2.8261F, 0.3751F, 0.5069F));
		osso(p, "braco4_10", "braco4_10_r2", CubeListBuilder.create().texOffs(430, 323).addBox(-1.0F, 0.0F, -6.5F, 2.0F, 1.0F, 13.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.725F, 0.9202F, -3.8368F, 2.923F, 0.4875F, -0.6526F));
		osso(p, "braco4_10", "braco4_10_r3", CubeListBuilder.create().texOffs(758, 403).addBox(-1.0F, 0.0F, -6.0F, 2.0F, 1.0F, 12.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.5293F, 0.4149F, -4.0258F, 2.6126F, 0.1023F, -1.6832F));
		osso(p, "braco4_10", "braco4_10_r4", CubeListBuilder.create().texOffs(786, 403).addBox(-1.0F, 0.0F, -6.0F, 2.0F, 1.0F, 12.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.8358F, -0.0624F, -3.9383F, 2.7774F, -0.3751F, -2.6346F));
		osso(p, "braco4_10", "braco4_10_r5", CubeListBuilder.create().texOffs(814, 403).addBox(-1.0F, 0.0F, -6.0F, 2.0F, 1.0F, 12.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.338F, -0.0343F, -3.6616F, -2.9717F, -0.4875F, 2.489F));
		osso(p, "braco4_10", "braco4_10_r6", CubeListBuilder.create().texOffs(842, 403).addBox(-1.0F, 0.0F, -6.0F, 2.0F, 1.0F, 12.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.5337F, 0.471F, -3.4726F, -2.6614F, -0.1023F, 1.4584F));
		osso(p, "bracos", "braco5_1", CubeListBuilder.create(), PartPose.offset(4.6369F, 0.9319F, -1.0F));
		osso(p, "braco5_1", "braco5_1_r1", CubeListBuilder.create().texOffs(540, 364).addBox(-3.0F, 0.0F, -6.0F, 6.0F, 1.0F, 12.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.9079F, 2.939F, -5.7169F, 2.863F, -0.351F, 0.9669F));
		osso(p, "braco5_1", "braco5_1_r2", CubeListBuilder.create().texOffs(804, 416).addBox(-3.0F, 0.0F, -5.5F, 6.0F, 1.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.2237F, 4.2821F, -4.1976F, -3.0142F, -0.3698F, -0.1608F));
		osso(p, "braco5_1", "braco5_1_r3", CubeListBuilder.create().texOffs(838, 416).addBox(-3.0F, 0.0F, -5.5F, 6.0F, 1.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(5.0415F, 1.9741F, -3.3807F, -2.8024F, -0.0177F, -1.173F));
		osso(p, "braco5_1", "braco5_1_r4", CubeListBuilder.create().texOffs(576, 364).addBox(-3.0F, 0.0F, -6.0F, 6.0F, 1.0F, 12.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(4.7278F, -1.6771F, -4.0831F, -2.9577F, 0.351F, -2.1747F));
		osso(p, "braco5_1", "braco5_1_r5", CubeListBuilder.create().texOffs(612, 364).addBox(-3.0F, 0.0F, -6.0F, 6.0F, 1.0F, 12.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.5962F, -3.0203F, -5.6024F, 2.9184F, 0.3698F, 2.9808F));
		osso(p, "braco5_1", "braco5_1_r6", CubeListBuilder.create().texOffs(648, 364).addBox(-3.0F, 0.0F, -6.0F, 6.0F, 1.0F, 12.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.2217F, -0.7122F, -6.4193F, 2.7063F, 0.0177F, 1.9686F));
		osso(p, "braco5_1", "braco5_2", CubeListBuilder.create(), PartPose.offset(3.8198F, 1.2619F, -9.8F));
		osso(p, "braco5_2", "braco5_2_r1", CubeListBuilder.create().texOffs(910, 192).addBox(-2.5F, 0.0F, -7.0F, 5.0F, 1.0F, 14.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.2328F, 3.0903F, -4.9142F, 2.8634F, -0.4395F, 0.9878F));
		osso(p, "braco5_2", "braco5_2_r2", CubeListBuilder.create().texOffs(756, 267).addBox(-2.5F, 0.0F, -6.5F, 5.0F, 1.0F, 13.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.3795F, 4.2015F, -3.3823F, -2.8776F, -0.4083F, -0.1733F));
		osso(p, "braco5_2", "braco5_2_r3", CubeListBuilder.create().texOffs(948, 192).addBox(-2.5F, 0.0F, -7.0F, 5.0F, 1.0F, 14.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(4.8222F, 2.2056F, -2.6944F, -2.6544F, 0.028F, -1.1518F));
		osso(p, "braco5_2", "braco5_2_r4", CubeListBuilder.create().texOffs(986, 192).addBox(-2.5F, 0.0F, -7.0F, 5.0F, 1.0F, 14.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(4.6524F, -0.9015F, -3.5385F, -2.9102F, 0.4395F, -2.1538F));
	}

	private static void parte14(Map<String, PartDefinition> p) {
		osso(p, "braco5_2", "braco5_2_r5", CubeListBuilder.create().texOffs(0, 208).addBox(-2.5F, 0.0F, -7.0F, 5.0F, 1.0F, 14.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.04F, -2.0128F, -5.0704F, 2.8308F, 0.4083F, 2.9683F));
		osso(p, "braco5_2", "braco5_2_r6", CubeListBuilder.create().texOffs(38, 208).addBox(-2.5F, 0.0F, -7.0F, 5.0F, 1.0F, 14.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.4026F, -0.0169F, -5.7583F, 2.6083F, -0.028F, 1.9898F));
		osso(p, "braco5_2", "braco5_3", CubeListBuilder.create(), PartPose.offset(5.0277F, 2.4435F, -9.8F));
		osso(p, "braco5_3", "braco5_3_r1", CubeListBuilder.create().texOffs(76, 208).addBox(-2.5F, 0.0F, -7.0F, 5.0F, 1.0F, 14.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0114F, 3.3381F, -4.7355F, 2.9116F, -0.5051F, 1.0039F));
		osso(p, "braco5_3", "braco5_3_r2", CubeListBuilder.create().texOffs(114, 208).addBox(-2.5F, 0.0F, -7.0F, 5.0F, 1.0F, 14.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.2774F, 4.2979F, -3.3034F, -2.7771F, -0.3978F, -0.1683F));
		osso(p, "braco5_3", "braco5_3_r3", CubeListBuilder.create().texOffs(0, 223).addBox(-2.0F, 0.0F, -7.0F, 4.0F, 1.0F, 14.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(4.4918F, 2.5769F, -2.8258F, -2.6039F, 0.0969F, -1.1141F));
		osso(p, "braco5_3", "braco5_3_r4", CubeListBuilder.create().texOffs(152, 208).addBox(-2.5F, 0.0F, -7.0F, 5.0F, 1.0F, 14.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(4.4401F, -0.1039F, -3.7802F, -2.9547F, 0.5051F, -2.1377F));
		osso(p, "braco5_3", "braco5_3_r5", CubeListBuilder.create().texOffs(190, 208).addBox(-2.5F, 0.0F, -7.0F, 5.0F, 1.0F, 14.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.1741F, -1.0638F, -5.2122F, 2.7349F, 0.3978F, 2.9733F));
		osso(p, "braco5_3", "braco5_3_r6", CubeListBuilder.create().texOffs(36, 223).addBox(-2.0F, 0.0F, -7.0F, 4.0F, 1.0F, 14.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.0403F, 0.6572F, -5.6898F, 2.5611F, -0.0969F, 2.0275F));
		osso(p, "braco5_3", "braco5_4", CubeListBuilder.create(), PartPose.offset(5.1162F, 3.6323F, -9.8F));
		osso(p, "braco5_4", "braco5_4_r1", CubeListBuilder.create().texOffs(204, 295).addBox(-2.0F, 0.0F, -6.5F, 4.0F, 1.0F, 13.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.4729F, 3.1471F, -4.4542F, 3.0236F, -0.4644F, 1.0038F));
		osso(p, "braco5_4", "braco5_4_r2", CubeListBuilder.create().texOffs(72, 223).addBox(-2.0F, 0.0F, -7.0F, 4.0F, 1.0F, 14.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.5761F, 4.0604F, -3.3901F, -2.7629F, -0.2982F, -0.124F));
		osso(p, "braco5_4", "braco5_4_r3", CubeListBuilder.create().texOffs(108, 223).addBox(-2.0F, 0.0F, -7.0F, 4.0F, 1.0F, 14.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(3.6057F, 2.6389F, -3.1908F, -2.6828F, 0.155F, -1.0794F));
		osso(p, "braco5_4", "braco5_4_r4", CubeListBuilder.create().texOffs(144, 223).addBox(-2.0F, 0.0F, -7.0F, 4.0F, 1.0F, 14.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(3.5862F, 0.3041F, -4.0556F, -3.0668F, 0.4644F, -2.1378F));
		osso(p, "braco5_4", "braco5_4_r5", CubeListBuilder.create().texOffs(180, 223).addBox(-2.0F, 0.0F, -7.0F, 4.0F, 1.0F, 14.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.5372F, -0.6092F, -5.1197F, 2.7196F, 0.2982F, 3.0176F));
		osso(p, "braco5_4", "braco5_4_r6", CubeListBuilder.create().texOffs(238, 295).addBox(-2.0F, 0.0F, -6.5F, 4.0F, 1.0F, 13.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.4923F, 0.8123F, -5.319F, 2.6378F, -0.155F, 2.0622F));
		osso(p, "braco5_4", "braco5_5", CubeListBuilder.create(), PartPose.offset(3.6932F, 3.9503F, -9.8F));
		osso(p, "braco5_5", "braco5_5_r1", CubeListBuilder.create().texOffs(272, 295).addBox(-2.0F, 0.0F, -6.5F, 4.0F, 1.0F, 13.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.308F, 2.3414F, -4.165F, -3.1346F, -0.2936F, 1.0012F));
		osso(p, "braco5_5", "braco5_5_r2", CubeListBuilder.create().texOffs(306, 295).addBox(-2.0F, 0.0F, -6.5F, 4.0F, 1.0F, 13.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.549F, 3.2521F, -3.6537F, -2.8693F, -0.1259F, -0.0671F));
		osso(p, "braco5_5", "braco5_5_r3", CubeListBuilder.create().texOffs(340, 295).addBox(-2.0F, 0.0F, -6.5F, 4.0F, 1.0F, 13.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.3558F, 2.0953F, -3.7002F, -2.8992F, 0.1631F, -1.072F));
		osso(p, "braco5_5", "braco5_5_r4", CubeListBuilder.create().texOffs(374, 295).addBox(-2.0F, 0.0F, -6.5F, 4.0F, 1.0F, 13.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.3056F, 0.0278F, -4.258F, 3.0891F, 0.2936F, -2.1404F));
		osso(p, "braco5_5", "braco5_5_r5", CubeListBuilder.create().texOffs(408, 295).addBox(-2.0F, 0.0F, -6.5F, 4.0F, 1.0F, 13.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.4487F, -0.8829F, -4.7693F, 2.8217F, 0.1259F, 3.0745F));
		osso(p, "braco5_5", "braco5_5_r6", CubeListBuilder.create().texOffs(824, 377).addBox(-2.0F, 0.0F, -6.0F, 4.0F, 1.0F, 12.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.3581F, 0.2739F, -4.7228F, 2.8512F, -0.1631F, 2.0696F));
		osso(p, "braco5_5", "braco5_6", CubeListBuilder.create(), PartPose.offset(1.3522F, 2.8468F, -9.8F));
		osso(p, "braco5_6", "braco5_6_r1", CubeListBuilder.create().texOffs(90, 403).addBox(-1.5F, 0.0F, -6.0F, 3.0F, 1.0F, 12.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.9798F, 1.1872F, -3.9953F, -3.0579F, -0.0378F, 1.0078F));
		osso(p, "braco5_6", "braco5_6_r2", CubeListBuilder.create().texOffs(352, 309).addBox(-1.5F, 0.0F, -6.5F, 3.0F, 1.0F, 13.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.3818F, 2.0231F, -4.0199F, -3.0814F, 0.0611F, -0.0412F));
		osso(p, "braco5_6", "braco5_6_r3", CubeListBuilder.create().texOffs(384, 309).addBox(-1.5F, 0.0F, -6.5F, 3.0F, 1.0F, 13.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.1501F, 1.0582F, -4.1869F, 3.0955F, 0.0985F, -1.0834F));
		osso(p, "braco5_6", "braco5_6_r4", CubeListBuilder.create().texOffs(416, 309).addBox(-1.5F, 0.0F, -6.5F, 3.0F, 1.0F, 13.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.084F, -0.7426F, -4.3292F, 3.0105F, 0.0378F, -2.1338F));
		osso(p, "braco5_6", "braco5_6_r5", CubeListBuilder.create().texOffs(120, 403).addBox(-1.5F, 0.0F, -6.0F, 3.0F, 1.0F, 12.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.514F, -1.5785F, -4.3047F, 3.0332F, -0.0611F, 3.1004F));
		osso(p, "braco5_6", "braco5_6_r6", CubeListBuilder.create().texOffs(150, 403).addBox(-1.5F, 0.0F, -6.0F, 3.0F, 1.0F, 12.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.0459F, -0.6136F, -4.1377F, 3.1405F, -0.0985F, 2.0582F));
		osso(p, "braco5_6", "braco5_7", CubeListBuilder.create(), PartPose.offset(-0.8586F, 0.7125F, -9.8F));
		osso(p, "braco5_7", "braco5_7_r1", CubeListBuilder.create().texOffs(448, 309).addBox(-1.5F, 0.0F, -6.5F, 3.0F, 1.0F, 13.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.2316F, 0.1442F, -4.0054F, -3.0516F, 0.189F, 1.0193F));
		osso(p, "braco5_7", "braco5_7_r2", CubeListBuilder.create().texOffs(480, 309).addBox(-1.5F, 0.0F, -6.5F, 3.0F, 1.0F, 13.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.94F, 0.8229F, -4.325F, 2.9864F, 0.1838F, -0.0493F));
		osso(p, "braco5_7", "braco5_7_r3", CubeListBuilder.create().texOffs(512, 309).addBox(-1.5F, 0.0F, -6.5F, 3.0F, 1.0F, 13.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.3136F, 0.0187F, -4.479F, 2.8758F, -0.0046F, -1.0823F));
		osso(p, "braco5_7", "braco5_7_r4", CubeListBuilder.create().texOffs(544, 309).addBox(-1.5F, 0.0F, -6.5F, 3.0F, 1.0F, 13.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.2756F, -1.4641F, -4.3132F, 3.0048F, -0.189F, -2.1223F));
		osso(p, "braco5_7", "braco5_7_r5", CubeListBuilder.create().texOffs(180, 403).addBox(-1.5F, 0.0F, -6.0F, 3.0F, 1.0F, 12.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.0161F, -2.1429F, -3.9936F, -3.0325F, -0.1838F, 3.0923F));
		osso(p, "braco5_7", "braco5_7_r6", CubeListBuilder.create().texOffs(210, 403).addBox(-1.5F, 0.0F, -6.0F, 3.0F, 1.0F, 12.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.2697F, -1.3387F, -3.8396F, -2.9217F, 0.0046F, 2.0593F));
		osso(p, "braco5_7", "braco5_8", CubeListBuilder.create(), PartPose.offset(-2.1862F, -1.3696F, -9.8F));
		osso(p, "braco5_8", "braco5_8_r1", CubeListBuilder.create().texOffs(576, 309).addBox(-1.5F, 0.0F, -6.5F, 3.0F, 1.0F, 13.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.0518F, -0.4749F, -4.0959F, -3.0849F, 0.3024F, 1.0267F));
		osso(p, "braco5_8", "braco5_8_r2", CubeListBuilder.create().texOffs(608, 309).addBox(-1.5F, 0.0F, -6.5F, 3.0F, 1.0F, 13.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.0475F, 0.0453F, -4.4447F, 2.8695F, 0.2145F, -0.0566F));
	}

	private static void parte15(Map<String, PartDefinition> p) {
		osso(p, "braco5_8", "braco5_8_r3", CubeListBuilder.create().texOffs(640, 309).addBox(-1.5F, 0.0F, -6.5F, 3.0F, 1.0F, 13.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.0519F, -0.5883F, -4.5322F, 2.7948F, -0.085F, -1.0663F));
		osso(p, "braco5_8", "braco5_8_r4", CubeListBuilder.create().texOffs(672, 309).addBox(-1.5F, 0.0F, -6.5F, 3.0F, 1.0F, 13.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.0606F, -1.7421F, -4.2707F, 3.0388F, -0.3024F, -2.1149F));
		osso(p, "braco5_8", "braco5_8_r5", CubeListBuilder.create().texOffs(704, 309).addBox(-1.5F, 0.0F, -6.5F, 3.0F, 1.0F, 13.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.0648F, -2.2623F, -3.9218F, -2.9154F, -0.2145F, 3.085F));
		osso(p, "braco5_8", "braco5_8_r6", CubeListBuilder.create().texOffs(736, 309).addBox(-1.5F, 0.0F, -6.5F, 3.0F, 1.0F, 13.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.0604F, -1.6287F, -3.8344F, -2.8408F, 0.085F, 2.0753F));
		osso(p, "braco5_8", "braco5_9", CubeListBuilder.create(), PartPose.offset(-2.4515F, -2.5F, -9.8F));
		osso(p, "braco5_9", "braco5_9_r1", CubeListBuilder.create().texOffs(460, 323).addBox(-1.0F, 0.0F, -6.5F, 2.0F, 1.0F, 13.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.5519F, -0.6521F, -4.1606F, -3.1316F, 0.3095F, 1.0279F));
		osso(p, "braco5_9", "braco5_9_r2", CubeListBuilder.create().texOffs(490, 323).addBox(-1.0F, 0.0F, -6.5F, 2.0F, 1.0F, 13.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.8064F, -0.2637F, -4.4066F, 2.8554F, 0.183F, -0.0486F));
		osso(p, "braco5_9", "braco5_9_r3", CubeListBuilder.create().texOffs(520, 323).addBox(-1.0F, 0.0F, -6.5F, 2.0F, 1.0F, 13.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.0621F, -0.7245F, -4.4366F, 2.8245F, -0.1229F, -1.0546F));
		osso(p, "braco5_9", "braco5_9_r4", CubeListBuilder.create().texOffs(550, 323).addBox(-1.0F, 0.0F, -6.5F, 2.0F, 1.0F, 13.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.0631F, -1.5735F, -4.2205F, 3.0845F, -0.3095F, -2.1137F));
		osso(p, "braco5_9", "braco5_9_r5", CubeListBuilder.create().texOffs(580, 323).addBox(-1.0F, 0.0F, -6.5F, 2.0F, 1.0F, 13.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.8086F, -1.9618F, -3.9745F, -2.9024F, -0.183F, 3.093F));
		osso(p, "braco5_9", "braco5_9_r6", CubeListBuilder.create().texOffs(610, 323).addBox(-1.0F, 0.0F, -6.5F, 2.0F, 1.0F, 13.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.553F, -1.5011F, -3.9445F, -2.8716F, 0.1229F, 2.087F));
		osso(p, "braco5_9", "braco5_10", CubeListBuilder.create(), PartPose.offset(-1.9324F, -2.5944F, -9.8F));
		osso(p, "braco5_10", "braco5_10_r1", CubeListBuilder.create().texOffs(640, 323).addBox(-1.0F, 0.0F, -6.5F, 2.0F, 1.0F, 13.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.9985F, -0.6436F, -4.1787F, 3.1113F, 0.275F, 1.0274F));
		osso(p, "braco5_10", "braco5_10_r2", CubeListBuilder.create().texOffs(670, 323).addBox(-1.0F, 0.0F, -6.5F, 2.0F, 1.0F, 13.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.5057F, -0.3827F, -4.3146F, 2.8879F, 0.1392F, -0.037F));
		osso(p, "braco5_10", "braco5_10_r3", CubeListBuilder.create().texOffs(700, 323).addBox(-1.0F, 0.0F, -6.5F, 2.0F, 1.0F, 13.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.0147F, -0.6801F, -4.3166F, 2.8942F, -0.1332F, -1.0514F));
		osso(p, "braco5_10", "braco5_10_r4", CubeListBuilder.create().texOffs(730, 323).addBox(-1.0F, 0.0F, -6.5F, 2.0F, 1.0F, 13.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.0165F, -1.2382F, -4.1826F, 3.1234F, -0.275F, -2.1141F));
		osso(p, "braco5_10", "braco5_10_r5", CubeListBuilder.create().texOffs(760, 323).addBox(-1.0F, 0.0F, -6.5F, 2.0F, 1.0F, 13.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.5093F, -1.4991F, -4.0467F, -2.9364F, -0.1392F, 3.1045F));
		osso(p, "braco5_10", "braco5_10_r6", CubeListBuilder.create().texOffs(790, 323).addBox(-1.0F, 0.0F, -6.5F, 2.0F, 1.0F, 13.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.0003F, -1.2018F, -4.0447F, -2.9427F, 0.1332F, 2.0902F));
		osso(p, "bracos", "braco6_1", CubeListBuilder.create(), PartPose.offset(1.3959F, 3.8797F, -1.0F));
		osso(p, "braco6_1", "braco6_1_r1", CubeListBuilder.create().texOffs(366, 192).addBox(-3.0F, 0.0F, -7.0F, 6.0F, 1.0F, 14.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.9288F, 3.1778F, -5.9955F, 2.9035F, -0.5505F, 1.7267F));
		osso(p, "braco6_1", "braco6_1_r2", CubeListBuilder.create().texOffs(406, 192).addBox(-3.0F, 0.0F, -7.0F, 6.0F, 1.0F, 14.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.5172F, 6.0039F, -4.0068F, -2.7768F, -0.4112F, 0.5376F));
		osso(p, "braco6_1", "braco6_1_r3", CubeListBuilder.create().texOffs(446, 192).addBox(-3.0F, 0.0F, -7.0F, 6.0F, 1.0F, 14.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.1617F, 6.2129F, -3.4113F, -2.6186F, 0.1237F, -0.3848F));
		osso(p, "braco6_1", "braco6_1_r4", CubeListBuilder.create().texOffs(486, 192).addBox(-3.0F, 0.0F, -7.0F, 6.0F, 1.0F, 14.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(4.4291F, 3.5959F, -4.8045F, -2.9817F, 0.5505F, -1.4149F));
		osso(p, "braco6_1", "braco6_1_r5", CubeListBuilder.create().texOffs(526, 192).addBox(-3.0F, 0.0F, -7.0F, 6.0F, 1.0F, 14.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(3.0175F, 0.7697F, -6.7932F, 2.6984F, 0.4112F, -2.6039F));
		osso(p, "braco6_1", "braco6_1_r6", CubeListBuilder.create().texOffs(566, 192).addBox(-3.0F, 0.0F, -7.0F, 6.0F, 1.0F, 14.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.6614F, 0.5607F, -7.3887F, 2.5404F, -0.1237F, 2.7568F));
		osso(p, "braco6_1", "braco6_2", CubeListBuilder.create(), PartPose.offset(1.5003F, 6.7737F, -10.8F));
		osso(p, "braco6_2", "braco6_2_r1", CubeListBuilder.create().texOffs(984, 143).addBox(-2.5F, 0.0F, -7.5F, 5.0F, 1.0F, 15.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.8226F, 3.065F, -5.2084F, 2.9637F, -0.5568F, 1.7285F));
		osso(p, "braco6_2", "braco6_2_r2", CubeListBuilder.create().texOffs(982, 63).addBox(-2.5F, 0.0F, -8.0F, 5.0F, 1.0F, 16.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.6003F, 5.5264F, -3.5145F, -2.7012F, -0.3902F, 0.5484F));
		osso(p, "braco6_2", "braco6_2_r3", CubeListBuilder.create().texOffs(650, 143).addBox(-2.5F, 0.0F, -8.0F, 5.0F, 1.0F, 16.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.5901F, 5.7606F, -3.0819F, -2.5794F, 0.1488F, -0.3687F));
		osso(p, "braco6_2", "braco6_2_r4", CubeListBuilder.create().texOffs(692, 143).addBox(-2.5F, 0.0F, -8.0F, 5.0F, 1.0F, 16.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(3.5582F, 3.5335F, -4.3432F, -3.0045F, 0.5568F, -1.4131F));
		osso(p, "braco6_2", "braco6_2_r5", CubeListBuilder.create().texOffs(734, 143).addBox(-2.5F, 0.0F, -8.0F, 5.0F, 1.0F, 16.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.3358F, 1.0721F, -6.0372F, 2.6606F, 0.3902F, -2.5932F));
		osso(p, "braco6_2", "braco6_2_r6", CubeListBuilder.create().texOffs(982, 160).addBox(-2.5F, 0.0F, -7.5F, 5.0F, 1.0F, 15.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.8545F, 0.8379F, -6.4698F, 2.5383F, -0.1488F, 2.7729F));
		osso(p, "braco6_2", "braco6_3", CubeListBuilder.create(), PartPose.offset(0.8727F, 7.4187F, -10.8F));
		osso(p, "braco6_3", "braco6_3_r1", CubeListBuilder.create().texOffs(950, 176).addBox(-2.5F, 0.0F, -7.5F, 5.0F, 1.0F, 15.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.5956F, 2.4558F, -5.0753F, 3.0051F, -0.4852F, 1.7163F));
		osso(p, "braco6_3", "braco6_3_r2", CubeListBuilder.create().texOffs(120, 192).addBox(-2.0F, 0.0F, -7.5F, 4.0F, 1.0F, 15.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.5011F, 4.7323F, -3.7736F, -2.7528F, -0.333F, 0.5725F));
		osso(p, "braco6_3", "braco6_3_r3", CubeListBuilder.create().texOffs(0, 192).addBox(-2.5F, 0.0F, -7.5F, 5.0F, 1.0F, 15.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.3187F, 4.9788F, -3.4648F, -2.6577F, 0.1392F, -0.374F));
		osso(p, "braco6_3", "braco6_3_r4", CubeListBuilder.create().texOffs(40, 192).addBox(-2.5F, 0.0F, -7.5F, 5.0F, 1.0F, 15.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(3.044F, 2.9487F, -4.4578F, -3.0451F, 0.4852F, -1.4253F));
		osso(p, "braco6_3", "braco6_3_r5", CubeListBuilder.create().texOffs(158, 192).addBox(-2.0F, 0.0F, -7.5F, 4.0F, 1.0F, 15.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.9496F, 0.6722F, -5.7596F, 2.7114F, 0.333F, -2.5691F));
		osso(p, "braco6_3", "braco6_3_r6", CubeListBuilder.create().texOffs(80, 192).addBox(-2.5F, 0.0F, -7.5F, 5.0F, 1.0F, 15.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.8702F, 0.4258F, -6.0684F, 2.6164F, -0.1392F, 2.7676F));
		osso(p, "braco6_3", "braco6_4", CubeListBuilder.create(), PartPose.offset(0.5308F, 6.2035F, -10.8F));
	}

	private static void parte16(Map<String, PartDefinition> p) {
		osso(p, "braco6_4", "braco6_4_r1", CubeListBuilder.create().texOffs(216, 223).addBox(-2.0F, 0.0F, -7.0F, 4.0F, 1.0F, 14.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.1378F, 1.2572F, -4.9691F, 3.02F, -0.3019F, 1.685F));
		osso(p, "braco6_4", "braco6_4_r2", CubeListBuilder.create().texOffs(252, 223).addBox(-2.0F, 0.0F, -7.0F, 4.0F, 1.0F, 14.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.1363F, 3.3911F, -4.2065F, -2.9287F, -0.2378F, 0.5932F));
		osso(p, "braco6_4", "braco6_4_r3", CubeListBuilder.create().texOffs(288, 223).addBox(-2.0F, 0.0F, -7.0F, 4.0F, 1.0F, 14.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.3326F, 3.5968F, -3.9548F, -2.8354F, 0.0602F, -0.4125F));
		osso(p, "braco6_4", "braco6_4_r4", CubeListBuilder.create().texOffs(324, 223).addBox(-2.0F, 0.0F, -7.0F, 4.0F, 1.0F, 14.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.8001F, 1.6686F, -4.4656F, -3.0623F, 0.3019F, -1.4566F));
		osso(p, "braco6_4", "braco6_4_r5", CubeListBuilder.create().texOffs(442, 295).addBox(-2.0F, 0.0F, -6.5F, 4.0F, 1.0F, 13.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.7986F, -0.4653F, -5.2282F, 2.8847F, 0.2378F, -2.5484F));
		osso(p, "braco6_4", "braco6_4_r6", CubeListBuilder.create().texOffs(476, 295).addBox(-2.0F, 0.0F, -6.5F, 4.0F, 1.0F, 13.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.6703F, -0.671F, -5.4799F, 2.7918F, -0.0602F, 2.7291F));
		osso(p, "braco6_4", "braco6_5", CubeListBuilder.create(), PartPose.offset(0.7428F, 3.5418F, -10.8F));
		osso(p, "braco6_5", "braco6_5_r1", CubeListBuilder.create().texOffs(360, 223).addBox(-2.0F, 0.0F, -7.0F, 4.0F, 1.0F, 14.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.5936F, -0.0243F, -4.9044F, 3.0069F, -0.0648F, 1.6453F));
		osso(p, "braco6_5", "braco6_5_r2", CubeListBuilder.create().texOffs(396, 223).addBox(-2.0F, 0.0F, -7.0F, 4.0F, 1.0F, 14.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.6656F, 1.8868F, -4.6655F, 3.1137F, -0.1289F, 0.592F));
		osso(p, "braco6_5", "braco6_5_r3", CubeListBuilder.create().texOffs(432, 223).addBox(-2.0F, 0.0F, -7.0F, 4.0F, 1.0F, 14.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.4647F, 2.0324F, -4.4268F, -3.0573F, -0.0642F, -0.4524F));
		osso(p, "braco6_5", "braco6_5_r4", CubeListBuilder.create().texOffs(468, 223).addBox(-2.0F, 0.0F, -7.0F, 4.0F, 1.0F, 14.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.667F, 0.267F, -4.4271F, -3.0505F, 0.0648F, -1.4963F));
		osso(p, "braco6_5", "braco6_5_r5", CubeListBuilder.create().texOffs(510, 295).addBox(-2.0F, 0.0F, -6.5F, 4.0F, 1.0F, 13.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.739F, -1.644F, -4.6661F, 3.1262F, 0.1289F, -2.5496F));
		osso(p, "braco6_5", "braco6_5_r6", CubeListBuilder.create().texOffs(544, 295).addBox(-2.0F, 0.0F, -6.5F, 4.0F, 1.0F, 13.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.3913F, -1.7897F, -4.9048F, 3.0138F, 0.0642F, 2.6892F));
		osso(p, "braco6_5", "braco6_6", CubeListBuilder.create(), PartPose.offset(1.2058F, 0.5188F, -10.8F));
		osso(p, "braco6_6", "braco6_6_r1", CubeListBuilder.create().texOffs(946, 223).addBox(-1.5F, 0.0F, -7.0F, 3.0F, 1.0F, 14.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.1569F, -0.9275F, -4.8774F, 2.9936F, 0.127F, 1.6136F));
		osso(p, "braco6_6", "braco6_6_r2", CubeListBuilder.create().texOffs(980, 223).addBox(-1.5F, 0.0F, -7.0F, 3.0F, 1.0F, 14.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.3226F, 0.6822F, -4.9662F, 2.9263F, -0.0419F, 0.5768F));
		osso(p, "braco6_6", "braco6_6_r3", CubeListBuilder.create().texOffs(0, 238).addBox(-1.5F, 0.0F, -7.0F, 3.0F, 1.0F, 14.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.4794F, 0.7878F, -4.7456F, 3.0514F, -0.1691F, -0.4676F));
		osso(p, "braco6_6", "braco6_6_r4", CubeListBuilder.create().texOffs(34, 238).addBox(-1.5F, 0.0F, -7.0F, 3.0F, 1.0F, 14.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.4471F, -0.7162F, -4.4363F, -3.0366F, -0.127F, -1.528F));
		osso(p, "braco6_6", "braco6_6_r5", CubeListBuilder.create().texOffs(768, 309).addBox(-1.5F, 0.0F, -6.5F, 3.0F, 1.0F, 13.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.6129F, -2.3259F, -4.3475F, -2.9686F, 0.0419F, -2.5647F));
		osso(p, "braco6_6", "braco6_6_r6", CubeListBuilder.create().texOffs(800, 309).addBox(-1.5F, 0.0F, -6.5F, 3.0F, 1.0F, 13.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.1891F, -2.4316F, -4.5681F, -3.0939F, 0.1691F, 2.674F));
		osso(p, "braco6_6", "braco6_7", CubeListBuilder.create(), PartPose.offset(1.4747F, -1.7269F, -10.8F));
		osso(p, "braco6_7", "braco6_7_r1", CubeListBuilder.create().texOffs(68, 238).addBox(-1.5F, 0.0F, -7.0F, 3.0F, 1.0F, 14.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.8551F, -1.2412F, -4.8499F, 2.9964F, 0.2154F, 1.6F));
		osso(p, "braco6_7", "braco6_7_r2", CubeListBuilder.create().texOffs(102, 238).addBox(-1.5F, 0.0F, -7.0F, 3.0F, 1.0F, 14.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.1499F, 0.0661F, -5.0376F, 2.8545F, 0.0034F, 0.5656F));
		osso(p, "braco6_7", "braco6_7_r3", CubeListBuilder.create().texOffs(136, 238).addBox(-1.5F, 0.0F, -7.0F, 3.0F, 1.0F, 14.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.3344F, 0.1486F, -4.8588F, 2.9745F, -0.2119F, -0.4674F));
		osso(p, "braco6_7", "braco6_7_r4", CubeListBuilder.create().texOffs(170, 238).addBox(-1.5F, 0.0F, -7.0F, 3.0F, 1.0F, 14.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.1136F, -1.0763F, -4.4923F, -3.0391F, -0.2154F, -1.5416F));
		osso(p, "braco6_7", "braco6_7_r5", CubeListBuilder.create().texOffs(204, 238).addBox(-1.5F, 0.0F, -7.0F, 3.0F, 1.0F, 14.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.4085F, -2.3837F, -4.3046F, -2.8972F, -0.0034F, -2.576F));
		osso(p, "braco6_7", "braco6_7_r6", CubeListBuilder.create().texOffs(238, 238).addBox(-1.5F, 0.0F, -7.0F, 3.0F, 1.0F, 14.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.0759F, -2.4661F, -4.4834F, -3.0171F, 0.2119F, 2.6742F));
		osso(p, "braco6_7", "braco6_8", CubeListBuilder.create(), PartPose.offset(1.4564F, -2.6103F, -10.8F));
		osso(p, "braco6_8", "braco6_8_r1", CubeListBuilder.create().texOffs(660, 238).addBox(-1.0F, 0.0F, -7.0F, 2.0F, 1.0F, 14.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.6088F, -1.0951F, -4.8018F, 3.0068F, 0.2185F, 1.5993F));
		osso(p, "braco6_8", "braco6_8_r2", CubeListBuilder.create().texOffs(692, 238).addBox(-1.0F, 0.0F, -7.0F, 2.0F, 1.0F, 14.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.0497F, -0.064F, -4.9606F, 2.8704F, 0.0156F, 0.5623F));
		osso(p, "braco6_8", "braco6_8_r3", CubeListBuilder.create().texOffs(724, 238).addBox(-1.0F, 0.0F, -7.0F, 2.0F, 1.0F, 14.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.1254F, -0.0022F, -4.8339F, 2.9799F, -0.2025F, -0.4689F));
		osso(p, "braco6_8", "braco6_8_r4", CubeListBuilder.create().texOffs(756, 238).addBox(-1.0F, 0.0F, -7.0F, 2.0F, 1.0F, 14.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.7415F, -0.9715F, -4.5483F, -3.0502F, -0.2185F, -1.5423F));
		osso(p, "braco6_8", "braco6_8_r5", CubeListBuilder.create().texOffs(788, 238).addBox(-1.0F, 0.0F, -7.0F, 2.0F, 1.0F, 14.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.1824F, -2.0026F, -4.3895F, -2.9139F, -0.0156F, -2.5793F));
		osso(p, "braco6_8", "braco6_8_r6", CubeListBuilder.create().texOffs(820, 238).addBox(-1.0F, 0.0F, -7.0F, 2.0F, 1.0F, 14.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0073F, -2.0644F, -4.5163F, -3.0233F, 0.2025F, 2.6727F));
		osso(p, "braco6_8", "braco6_9", CubeListBuilder.create(), PartPose.offset(1.319F, -2.4031F, -10.8F));
		osso(p, "braco6_9", "braco6_9_r1", CubeListBuilder.create().texOffs(820, 323).addBox(-1.0F, 0.0F, -6.5F, 2.0F, 1.0F, 13.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.4451F, -0.8726F, -4.7355F, 3.0313F, 0.1952F, 1.6016F));
		osso(p, "braco6_9", "braco6_9_r2", CubeListBuilder.create().texOffs(850, 323).addBox(-1.0F, 0.0F, -6.5F, 2.0F, 1.0F, 13.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.0319F, -0.1085F, -4.8494F, 2.9157F, 0.0312F, 0.5591F));
		osso(p, "braco6_9", "braco6_9_r3", CubeListBuilder.create().texOffs(880, 323).addBox(-1.0F, 0.0F, -6.5F, 2.0F, 1.0F, 13.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.8405F, -0.0683F, -4.7828F, 3.0016F, -0.1636F, -0.4743F));
		osso(p, "braco6_9", "braco6_9_r4", CubeListBuilder.create().texOffs(910, 323).addBox(-1.0F, 0.0F, -6.5F, 2.0F, 1.0F, 13.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.2996F, -0.7921F, -4.6023F, -3.0758F, -0.1952F, -1.54F));
		osso(p, "braco6_9", "braco6_9_r5", CubeListBuilder.create().texOffs(940, 323).addBox(-1.0F, 0.0F, -6.5F, 2.0F, 1.0F, 13.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.8864F, -1.5562F, -4.4884F, -2.96F, -0.0312F, -2.5825F));
	}

	private static void parte17(Map<String, PartDefinition> p) {
		osso(p, "braco6_9", "braco6_9_r6", CubeListBuilder.create().texOffs(970, 323).addBox(-1.0F, 0.0F, -6.5F, 2.0F, 1.0F, 13.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.014F, -1.5964F, -4.555F, -3.046F, 0.1636F, 2.6673F));
		osso(p, "braco6_9", "braco6_10", CubeListBuilder.create(), PartPose.offset(1.0123F, -1.96F, -10.8F));
		osso(p, "braco6_10", "braco6_10_r1", CubeListBuilder.create().texOffs(0, 337).addBox(-1.0F, 0.0F, -6.5F, 2.0F, 1.0F, 13.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.5311F, -0.9128F, -4.6823F, 3.1054F, 0.1866F, 1.6026F));
		osso(p, "braco6_10", "braco6_10_r2", CubeListBuilder.create().texOffs(30, 337).addBox(-1.0F, 0.0F, -6.5F, 2.0F, 1.0F, 13.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.2601F, -0.4137F, -4.7652F, 2.9492F, 0.0647F, 0.5528F));
		osso(p, "braco6_10", "braco6_10_r3", CubeListBuilder.create().texOffs(60, 337).addBox(-1.0F, 0.0F, -6.5F, 2.0F, 1.0F, 13.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.3132F, -0.3919F, -4.7466F, 2.962F, -0.1212F, -0.4799F));
		osso(p, "braco6_10", "braco6_10_r4", CubeListBuilder.create().texOffs(90, 337).addBox(-1.0F, 0.0F, -6.5F, 2.0F, 1.0F, 13.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.6153F, -0.8693F, -4.645F, 3.1327F, -0.1866F, -1.539F));
		osso(p, "braco6_10", "braco6_10_r5", CubeListBuilder.create().texOffs(120, 337).addBox(-1.0F, 0.0F, -6.5F, 2.0F, 1.0F, 13.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.3442F, -1.3685F, -4.5622F, -2.9943F, -0.0647F, -2.5888F));
		osso(p, "braco6_10", "braco6_10_r6", CubeListBuilder.create().texOffs(150, 337).addBox(-1.0F, 0.0F, -6.5F, 2.0F, 1.0F, 13.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.229F, -1.3902F, -4.5808F, -3.0072F, 0.1212F, 2.6617F));
		osso(p, "bracos", "braco7_1", CubeListBuilder.create(), PartPose.offset(-3.5419F, 5.0421F, -1.0F));
		osso(p, "braco7_1", "braco7_1_r1", CubeListBuilder.create().texOffs(684, 364).addBox(-3.0F, 0.0F, -6.0F, 6.0F, 1.0F, 12.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-4.5197F, 0.3003F, -5.0648F, 2.8876F, -0.6222F, 2.4988F));
		osso(p, "braco7_1", "braco7_1_r2", CubeListBuilder.create().texOffs(720, 364).addBox(-3.0F, 0.0F, -6.0F, 6.0F, 1.0F, 12.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-5.3399F, 3.1896F, -2.8489F, -2.6766F, -0.4618F, 1.2648F));
		osso(p, "braco7_1", "braco7_1_r3", CubeListBuilder.create().texOffs(756, 364).addBox(-3.0F, 0.0F, -6.0F, 6.0F, 1.0F, 12.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.7761F, 5.8199F, -2.1841F, -2.5277F, 0.1375F, 0.3794F));
		osso(p, "braco7_1", "braco7_1_r4", CubeListBuilder.create().texOffs(792, 364).addBox(-3.0F, 0.0F, -6.0F, 6.0F, 1.0F, 12.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.6078F, 5.5608F, -3.7352F, -2.9768F, 0.6222F, -0.6428F));
		osso(p, "braco7_1", "braco7_1_r5", CubeListBuilder.create().texOffs(828, 364).addBox(-3.0F, 0.0F, -6.0F, 6.0F, 1.0F, 12.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.428F, 2.6714F, -5.9511F, 2.5866F, 0.4618F, -1.8768F));
		osso(p, "braco7_1", "braco7_1_r6", CubeListBuilder.create().texOffs(864, 364).addBox(-3.0F, 0.0F, -6.0F, 6.0F, 1.0F, 12.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.1358F, 0.0412F, -6.6159F, 2.4385F, -0.1375F, -2.7622F));
		osso(p, "braco7_1", "braco7_2", CubeListBuilder.create(), PartPose.offset(-3.9119F, 5.8611F, -8.8F));
		osso(p, "braco7_2", "braco7_2_r1", CubeListBuilder.create().texOffs(792, 267).addBox(-2.5F, 0.0F, -6.5F, 5.0F, 1.0F, 13.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-3.3208F, 0.0552F, -4.4578F, 2.8805F, -0.5194F, 2.4642F));
		osso(p, "braco7_2", "braco7_2_r2", CubeListBuilder.create().texOffs(228, 208).addBox(-2.5F, 0.0F, -7.0F, 5.0F, 1.0F, 14.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-4.078F, 2.6771F, -2.7434F, -2.7686F, -0.4391F, 1.2702F));
		osso(p, "braco7_2", "braco7_2_r3", CubeListBuilder.create().texOffs(266, 208).addBox(-2.5F, 0.0F, -7.0F, 5.0F, 1.0F, 14.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.8224F, 4.8888F, -2.0809F, -2.5769F, 0.0698F, 0.3295F));
		osso(p, "braco7_2", "braco7_2_r4", CubeListBuilder.create().texOffs(828, 267).addBox(-2.5F, 0.0F, -6.5F, 5.0F, 1.0F, 13.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.1904F, 4.4786F, -3.1327F, -2.9298F, 0.5194F, -0.6773F));
		osso(p, "braco7_2", "braco7_2_r5", CubeListBuilder.create().texOffs(864, 267).addBox(-2.5F, 0.0F, -6.5F, 5.0F, 1.0F, 13.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.9475F, 1.8567F, -4.8471F, 2.7166F, 0.4391F, -1.8714F));
		osso(p, "braco7_2", "braco7_2_r6", CubeListBuilder.create().texOffs(900, 267).addBox(-2.5F, 0.0F, -6.5F, 5.0F, 1.0F, 13.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.3081F, -0.355F, -5.5096F, 2.5258F, -0.0698F, -2.8121F));
		osso(p, "braco7_2", "braco7_3", CubeListBuilder.create(), PartPose.offset(-2.5763F, 5.3009F, -8.8F));
		osso(p, "braco7_3", "braco7_3_r1", CubeListBuilder.create().texOffs(306, 377).addBox(-2.5F, 0.0F, -6.0F, 5.0F, 1.0F, 12.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.1456F, -0.3329F, -4.4054F, 2.8598F, -0.3198F, 2.3966F));
		osso(p, "braco7_3", "braco7_3_r2", CubeListBuilder.create().texOffs(936, 267).addBox(-2.5F, 0.0F, -6.5F, 5.0F, 1.0F, 13.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.8376F, 2.1829F, -3.3043F, -2.9886F, -0.3666F, 1.2756F));
		osso(p, "braco7_3", "braco7_3_r3", CubeListBuilder.create().texOffs(578, 295).addBox(-2.0F, 0.0F, -6.5F, 4.0F, 1.0F, 13.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.8081F, 4.066F, -2.6401F, -2.7495F, -0.0462F, 0.2574F));
		osso(p, "braco7_3", "braco7_3_r4", CubeListBuilder.create().texOffs(856, 377).addBox(-2.0F, 0.0F, -6.0F, 4.0F, 1.0F, 12.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.9133F, 3.4335F, -3.077F, -2.9102F, 0.3198F, -0.745F));
		osso(p, "braco7_3", "braco7_3_r5", CubeListBuilder.create().texOffs(652, 429).addBox(-2.0F, 0.0F, -5.5F, 4.0F, 1.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.6052F, 0.9177F, -4.1781F, 2.9366F, 0.3666F, -1.866F));
		osso(p, "braco7_3", "braco7_3_r6", CubeListBuilder.create().texOffs(888, 377).addBox(-2.0F, 0.0F, -6.0F, 4.0F, 1.0F, 12.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.5757F, -0.9654F, -4.8423F, 2.6967F, 0.0462F, -2.8842F));
		osso(p, "braco7_3", "braco7_4", CubeListBuilder.create(), PartPose.offset(-0.4596F, 3.7805F, -8.8F));
		osso(p, "braco7_4", "braco7_4_r1", CubeListBuilder.create().texOffs(920, 377).addBox(-2.0F, 0.0F, -6.0F, 4.0F, 1.0F, 12.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.1872F, -0.9112F, -4.2671F, 2.8683F, -0.0894F, 2.3252F));
		osso(p, "braco7_4", "braco7_4_r2", CubeListBuilder.create().texOffs(952, 377).addBox(-2.0F, 0.0F, -6.0F, 4.0F, 1.0F, 12.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.7483F, 1.4532F, -3.7857F, 3.0599F, -0.2493F, 1.2688F));
		osso(p, "braco7_4", "braco7_4_r3", CubeListBuilder.create().texOffs(984, 377).addBox(-2.0F, 0.0F, -6.0F, 4.0F, 1.0F, 12.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0534F, 3.0711F, -3.2052F, -2.9756F, -0.1584F, 0.2063F));
		osso(p, "braco7_4", "braco7_4_r4", CubeListBuilder.create().texOffs(0, 390).addBox(-2.0F, 0.0F, -6.0F, 4.0F, 1.0F, 12.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.4161F, 2.3248F, -3.1062F, -2.9199F, 0.0894F, -0.8164F));
		osso(p, "braco7_4", "braco7_4_r5", CubeListBuilder.create().texOffs(682, 429).addBox(-2.0F, 0.0F, -5.5F, 4.0F, 1.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.9772F, -0.0396F, -3.5876F, -3.1101F, 0.2493F, -1.8728F));
		osso(p, "braco7_4", "braco7_4_r6", CubeListBuilder.create().texOffs(712, 429).addBox(-2.0F, 0.0F, -5.5F, 4.0F, 1.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.1755F, -1.6575F, -4.1681F, 2.9244F, 0.1584F, -2.9353F));
		osso(p, "braco7_4", "braco7_5", CubeListBuilder.create(), PartPose.offset(1.2967F, 1.8718F, -8.8F));
		osso(p, "braco7_5", "braco7_5_r1", CubeListBuilder.create().texOffs(742, 429).addBox(-2.0F, 0.0F, -5.5F, 4.0F, 1.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.7126F, -1.2684F, -4.0994F, 2.9112F, 0.0671F, 2.2839F));
		osso(p, "braco7_5", "braco7_5_r2", CubeListBuilder.create().texOffs(32, 390).addBox(-2.0F, 0.0F, -6.0F, 4.0F, 1.0F, 12.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.1388F, 0.8327F, -4.0087F, 2.9297F, -0.1407F, 1.2537F));
		osso(p, "braco7_5", "braco7_5_r3", CubeListBuilder.create().texOffs(64, 390).addBox(-2.0F, 0.0F, -6.0F, 4.0F, 1.0F, 12.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.4353F, 2.2295F, -3.5782F, 3.1359F, -0.2085F, 0.1914F));
	}

	private static void parte18(Map<String, PartDefinition> p) {
		osso(p, "braco7_5", "braco7_5_r4", CubeListBuilder.create().texOffs(96, 390).addBox(-2.0F, 0.0F, -6.0F, 4.0F, 1.0F, 12.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.4357F, 1.5252F, -3.2384F, -2.9625F, -0.0671F, -0.8577F));
		osso(p, "braco7_5", "braco7_5_r5", CubeListBuilder.create().texOffs(772, 429).addBox(-2.0F, 0.0F, -5.5F, 4.0F, 1.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.862F, -0.5759F, -3.3291F, -2.9803F, 0.1407F, -1.8879F));
		osso(p, "braco7_5", "braco7_5_r6", CubeListBuilder.create().texOffs(802, 429).addBox(-2.0F, 0.0F, -5.5F, 4.0F, 1.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.2879F, -1.9727F, -3.7596F, 3.097F, 0.2085F, -2.9502F));
		osso(p, "braco7_5", "braco7_6", CubeListBuilder.create(), PartPose.offset(1.9968F, 0.4497F, -8.8F));
		osso(p, "braco7_6", "braco7_6_r1", CubeListBuilder.create().texOffs(280, 441).addBox(-1.5F, 0.0F, -5.5F, 3.0F, 1.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.6273F, -1.1771F, -3.9541F, 2.9584F, 0.1006F, 2.2762F));
		osso(p, "braco7_6", "braco7_6_r2", CubeListBuilder.create().texOffs(308, 441).addBox(-1.5F, 0.0F, -5.5F, 3.0F, 1.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.9693F, 0.6089F, -3.9685F, 2.9308F, -0.0867F, 1.2446F));
		osso(p, "braco7_6", "braco7_6_r3", CubeListBuilder.create().texOffs(336, 441).addBox(-1.5F, 0.0F, -5.5F, 3.0F, 1.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.3782F, 1.7952F, -3.6812F, 3.0881F, -0.1882F, 0.1908F));
		osso(p, "braco7_6", "braco7_6_r4", CubeListBuilder.create().texOffs(364, 441).addBox(-1.5F, 0.0F, -5.5F, 3.0F, 1.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.0678F, 1.1955F, -3.3795F, -3.0099F, -0.1006F, -0.8654F));
		osso(p, "braco7_6", "braco7_6_r5", CubeListBuilder.create().texOffs(392, 441).addBox(-1.5F, 0.0F, -5.5F, 3.0F, 1.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.4098F, -0.5905F, -3.365F, -2.9826F, 0.0867F, -1.897F));
		osso(p, "braco7_6", "braco7_6_r6", CubeListBuilder.create().texOffs(420, 441).addBox(-1.5F, 0.0F, -5.5F, 3.0F, 1.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.0622F, -1.7768F, -3.6523F, -3.1396F, 0.1882F, -2.9508F));
		osso(p, "braco7_6", "braco7_7", CubeListBuilder.create(), PartPose.offset(1.7529F, 0.0609F, -8.8F));
		osso(p, "braco7_7", "braco7_7_r1", CubeListBuilder.create().texOffs(448, 441).addBox(-1.5F, 0.0F, -5.5F, 3.0F, 1.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.7035F, -0.7918F, -3.8361F, 2.991F, 0.0498F, 2.282F));
		osso(p, "braco7_7", "braco7_7_r2", CubeListBuilder.create().texOffs(476, 441).addBox(-1.5F, 0.0F, -5.5F, 3.0F, 1.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.9884F, 0.6777F, -3.8125F, 3.0096F, -0.0772F, 1.2421F));
		osso(p, "braco7_7", "braco7_7_r3", CubeListBuilder.create().texOffs(504, 441).addBox(-1.5F, 0.0F, -5.5F, 3.0F, 1.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.1312F, 1.6556F, -3.6361F, 3.1342F, -0.1273F, 0.1904F));
		osso(p, "braco7_7", "braco7_7_r4", CubeListBuilder.create().texOffs(532, 441).addBox(-1.5F, 0.0F, -5.5F, 3.0F, 1.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.5359F, 1.1641F, -3.4833F, -3.0434F, -0.0498F, -0.8596F));
		osso(p, "braco7_7", "braco7_7_r5", CubeListBuilder.create().texOffs(560, 441).addBox(-1.5F, 0.0F, -5.5F, 3.0F, 1.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.8209F, -0.3054F, -3.507F, -3.0621F, 0.0772F, -1.8995F));
		osso(p, "braco7_7", "braco7_7_r6", CubeListBuilder.create().texOffs(588, 441).addBox(-1.5F, 0.0F, -5.5F, 3.0F, 1.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.7012F, -1.2833F, -3.6834F, 3.0967F, 0.1273F, -2.9512F));
		osso(p, "braco7_7", "braco7_8", CubeListBuilder.create(), PartPose.offset(1.0699F, 0.4121F, -8.8F));
		osso(p, "braco7_8", "braco7_8_r1", CubeListBuilder.create().texOffs(616, 441).addBox(-1.5F, 0.0F, -5.5F, 3.0F, 1.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.7977F, -0.535F, -3.7188F, 3.0428F, 0.0001F, 2.2868F));
		osso(p, "braco7_8", "braco7_8_r2", CubeListBuilder.create().texOffs(644, 441).addBox(-1.5F, 0.0F, -5.5F, 3.0F, 1.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.0253F, 0.6259F, -3.6863F, 3.0968F, -0.0478F, 1.2411F));
		osso(p, "braco7_8", "braco7_8_r3", CubeListBuilder.create().texOffs(806, 441).addBox(-1.0F, 0.0F, -5.5F, 2.0F, 1.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.135F, 1.4013F, -3.6208F, -3.1144F, -0.048F, 0.1917F));
		osso(p, "braco7_8", "braco7_8_r4", CubeListBuilder.create().texOffs(672, 441).addBox(-1.5F, 0.0F, -5.5F, 3.0F, 1.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.983F, 1.0158F, -3.588F, -3.0964F, -0.0001F, -0.8547F));
		osso(p, "braco7_8", "braco7_8_r5", CubeListBuilder.create().texOffs(700, 441).addBox(-1.5F, 0.0F, -5.5F, 3.0F, 1.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.2106F, -0.1452F, -3.6206F, 3.1333F, 0.0478F, -1.9005F));
		osso(p, "braco7_8", "braco7_8_r6", CubeListBuilder.create().texOffs(832, 441).addBox(-1.0F, 0.0F, -5.5F, 2.0F, 1.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.3203F, -0.9206F, -3.686F, 3.0611F, 0.048F, -2.9499F));
		osso(p, "braco7_8", "braco7_9", CubeListBuilder.create(), PartPose.offset(0.3017F, 0.5635F, -8.8F));
		osso(p, "braco7_9", "braco7_9_r1", CubeListBuilder.create().texOffs(858, 441).addBox(-1.0F, 0.0F, -5.5F, 2.0F, 1.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.835F, -0.7576F, -3.5996F, -3.1212F, 0.0281F, 2.2936F));
		osso(p, "braco7_9", "braco7_9_r2", CubeListBuilder.create().texOffs(884, 441).addBox(-1.0F, 0.0F, -5.5F, 2.0F, 1.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.0076F, 0.0974F, -3.6461F, 3.1379F, 0.0642F, 1.2438F));
		osso(p, "braco7_9", "braco7_9_r3", CubeListBuilder.create().texOffs(910, 441).addBox(-1.0F, 0.0F, -5.5F, 2.0F, 1.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.3505F, 0.671F, -3.6966F, 3.0898F, 0.0359F, 0.1941F));
		osso(p, "braco7_9", "braco7_9_r4", CubeListBuilder.create().texOffs(936, 441).addBox(-1.0F, 0.0F, -5.5F, 2.0F, 1.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.4792F, 0.3896F, -3.7005F, 3.0669F, -0.0281F, -0.848F));
		osso(p, "braco7_9", "braco7_9_r5", CubeListBuilder.create().texOffs(962, 441).addBox(-1.0F, 0.0F, -5.5F, 2.0F, 1.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.6518F, -0.4654F, -3.654F, 3.0914F, -0.0642F, -1.8978F));
		osso(p, "braco7_9", "braco7_9_r6", CubeListBuilder.create().texOffs(988, 441).addBox(-1.0F, 0.0F, -5.5F, 2.0F, 1.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.0053F, -1.039F, -3.6035F, 3.1386F, -0.0359F, -2.9475F));
		osso(p, "braco7_9", "braco7_10", CubeListBuilder.create(), PartPose.offset(-0.3608F, -0.3498F, -8.8F));
		osso(p, "braco7_10", "braco7_10_r1", CubeListBuilder.create().texOffs(870, 403).addBox(-1.0F, 0.0F, -6.0F, 2.0F, 1.0F, 12.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.6836F, -1.4819F, -3.5596F, -2.9491F, 0.1109F, 2.3074F));
		osso(p, "braco7_10", "braco7_10_r2", CubeListBuilder.create().texOffs(898, 403).addBox(-1.0F, 0.0F, -6.0F, 2.0F, 1.0F, 12.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.8021F, -0.931F, -3.665F, 3.095F, 0.2093F, 1.2483F));
		osso(p, "braco7_10", "braco7_10_r3", CubeListBuilder.create().texOffs(926, 403).addBox(-1.0F, 0.0F, -6.0F, 2.0F, 1.0F, 12.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.3758F, -0.5608F, -3.7658F, 2.877F, 0.097F, 0.1928F));
		osso(p, "braco7_10", "braco7_10_r4", CubeListBuilder.create().texOffs(954, 403).addBox(-1.0F, 0.0F, -6.0F, 2.0F, 1.0F, 12.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.169F, -0.7414F, -3.7613F, 2.8965F, -0.1109F, -0.8342F));
		osso(p, "braco7_10", "braco7_10_r5", CubeListBuilder.create().texOffs(982, 403).addBox(-1.0F, 0.0F, -6.0F, 2.0F, 1.0F, 12.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.2875F, -1.2923F, -3.6559F, 3.1352F, -0.2093F, -1.8933F));
		osso(p, "braco7_10", "braco7_10_r6", CubeListBuilder.create().texOffs(0, 453).addBox(-1.0F, 0.0F, -5.5F, 2.0F, 1.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.1388F, -1.6625F, -3.555F, -2.9294F, -0.097F, -2.9488F));
		osso(p, "bracos", "braco8_1", CubeListBuilder.create(), PartPose.offset(-8.5085F, 2.8432F, -1.0F));
		osso(p, "braco8_1", "braco8_1_r1", CubeListBuilder.create().texOffs(740, 253).addBox(-3.0F, 0.0F, -6.5F, 6.0F, 1.0F, 13.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.5744F, -1.8438F, -6.1956F, 2.7067F, -0.4037F, -2.9113F));
	}

	private static void parte19(Map<String, PartDefinition> p) {
		osso(p, "braco8_1", "braco8_1_r2", CubeListBuilder.create().texOffs(778, 253).addBox(-3.0F, 0.0F, -6.5F, 6.0F, 1.0F, 13.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-5.5903F, -0.7756F, -4.2793F, -2.9551F, -0.5201F, 2.1922F));
		osso(p, "braco8_1", "braco8_1_r3", CubeListBuilder.create().texOffs(816, 253).addBox(-3.0F, 0.0F, -6.5F, 6.0F, 1.0F, 13.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-5.8394F, 2.7163F, -2.9837F, -2.601F, -0.1046F, 1.1684F));
		osso(p, "braco8_1", "braco8_1_r4", CubeListBuilder.create().texOffs(854, 253).addBox(-3.0F, 0.0F, -6.5F, 6.0F, 1.0F, 13.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-3.0726F, 5.1401F, -3.6044F, -2.7919F, 0.4037F, 0.2303F));
		osso(p, "braco8_1", "braco8_1_r5", CubeListBuilder.create().texOffs(892, 253).addBox(-3.0F, 0.0F, -6.5F, 6.0F, 1.0F, 13.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.0567F, 4.0719F, -5.5207F, 2.8683F, 0.5201F, -0.9494F));
		osso(p, "braco8_1", "braco8_1_r6", CubeListBuilder.create().texOffs(900, 364).addBox(-3.0F, 0.0F, -6.0F, 6.0F, 1.0F, 12.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.1924F, 0.5799F, -6.8163F, 2.5136F, 0.1046F, -1.9732F));
		osso(p, "braco8_1", "braco8_2", CubeListBuilder.create(), PartPose.offset(-5.647F, 3.2963F, -9.8F));
		osso(p, "braco8_2", "braco8_2_r1", CubeListBuilder.create().texOffs(972, 267).addBox(-2.5F, 0.0F, -6.5F, 5.0F, 1.0F, 13.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.0738F, -1.6658F, -5.2708F, 2.7638F, -0.2752F, -2.9653F));
		osso(p, "braco8_2", "braco8_2_r2", CubeListBuilder.create().texOffs(304, 208).addBox(-2.5F, 0.0F, -7.0F, 5.0F, 1.0F, 14.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-3.8322F, -0.6102F, -4.0018F, -3.0887F, -0.4238F, 2.2016F));
		osso(p, "braco8_2", "braco8_2_r3", CubeListBuilder.create().texOffs(342, 208).addBox(-2.5F, 0.0F, -7.0F, 5.0F, 1.0F, 14.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-4.073F, 2.4407F, -2.9769F, -2.7488F, -0.1401F, 1.147F));
		osso(p, "braco8_2", "braco8_2_r4", CubeListBuilder.create().texOffs(380, 208).addBox(-2.5F, 0.0F, -7.0F, 5.0F, 1.0F, 14.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.5556F, 4.436F, -3.221F, -2.8127F, 0.2752F, 0.1763F));
		osso(p, "braco8_2", "braco8_2_r5", CubeListBuilder.create().texOffs(0, 281).addBox(-2.5F, 0.0F, -6.5F, 5.0F, 1.0F, 13.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.2028F, 3.3805F, -4.49F, 3.0407F, 0.4238F, -0.94F));
		osso(p, "braco8_2", "braco8_2_r6", CubeListBuilder.create().texOffs(36, 281).addBox(-2.5F, 0.0F, -6.5F, 5.0F, 1.0F, 13.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.4437F, 0.3296F, -5.5149F, 2.6993F, 0.1401F, -1.9946F));
		osso(p, "braco8_2", "braco8_3", CubeListBuilder.create(), PartPose.offset(-3.2213F, 3.2041F, -9.8F));
		osso(p, "braco8_3", "braco8_3_r1", CubeListBuilder.create().texOffs(340, 377).addBox(-2.5F, 0.0F, -6.0F, 5.0F, 1.0F, 12.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.2214F, -1.7496F, -4.9048F, 2.8592F, -0.1306F, -3.0131F));
		osso(p, "braco8_3", "braco8_3_r2", CubeListBuilder.create().texOffs(612, 295).addBox(-2.0F, 0.0F, -6.5F, 4.0F, 1.0F, 13.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.7685F, -0.6907F, -4.2297F, 3.0863F, -0.2852F, 2.2055F));
		osso(p, "braco8_3", "braco8_3_r3", CubeListBuilder.create().texOffs(72, 281).addBox(-2.5F, 0.0F, -6.5F, 5.0F, 1.0F, 13.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-3.0212F, 2.0524F, -3.5205F, -2.9379F, -0.1513F, 1.1387F));
		osso(p, "braco8_3", "braco8_3_r4", CubeListBuilder.create().texOffs(108, 281).addBox(-2.5F, 0.0F, -6.5F, 5.0F, 1.0F, 13.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.7268F, 3.7366F, -3.4866F, -2.9074F, 0.1306F, 0.1285F));
		osso(p, "braco8_3", "braco8_3_r5", CubeListBuilder.create().texOffs(646, 295).addBox(-2.0F, 0.0F, -6.5F, 4.0F, 1.0F, 13.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.8203F, 2.6777F, -4.1617F, -3.1338F, 0.2852F, -0.9361F));
		osso(p, "braco8_3", "braco8_3_r6", CubeListBuilder.create().texOffs(374, 377).addBox(-2.5F, 0.0F, -6.0F, 5.0F, 1.0F, 12.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.073F, -0.0654F, -4.8708F, 2.891F, 0.1513F, -2.0029F));
		osso(p, "braco8_3", "braco8_4", CubeListBuilder.create(), PartPose.offset(-1.2711F, 2.389F, -9.8F));
		osso(p, "braco8_4", "braco8_4_r1", CubeListBuilder.create().texOffs(128, 390).addBox(-2.0F, 0.0F, -6.0F, 4.0F, 1.0F, 12.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0286F, -1.8293F, -4.5921F, 2.9528F, -0.0699F, -3.0273F));
		osso(p, "braco8_4", "braco8_4_r2", CubeListBuilder.create().texOffs(160, 390).addBox(-2.0F, 0.0F, -6.0F, 4.0F, 1.0F, 12.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.2338F, -0.8548F, -4.2292F, 3.0747F, -0.1837F, 2.2052F));
		osso(p, "braco8_4", "braco8_4_r3", CubeListBuilder.create().texOffs(680, 295).addBox(-2.0F, 0.0F, -6.5F, 4.0F, 1.0F, 13.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.4837F, 1.5847F, -3.8046F, -3.0424F, -0.113F, 1.1468F));
		osso(p, "braco8_4", "braco8_4_r4", CubeListBuilder.create().texOffs(714, 295).addBox(-2.0F, 0.0F, -6.5F, 4.0F, 1.0F, 13.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.4713F, 3.0498F, -3.743F, -3.0002F, 0.0699F, 0.1143F));
		osso(p, "braco8_4", "braco8_4_r5", CubeListBuilder.create().texOffs(192, 390).addBox(-2.0F, 0.0F, -6.0F, 4.0F, 1.0F, 12.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.791F, 2.0753F, -4.106F, -3.1225F, 0.1837F, -0.9364F));
		osso(p, "braco8_4", "braco8_4_r6", CubeListBuilder.create().texOffs(224, 390).addBox(-2.0F, 0.0F, -6.0F, 4.0F, 1.0F, 12.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.041F, -0.3642F, -4.5305F, 2.9952F, 0.113F, -1.9948F));
		osso(p, "braco8_4", "braco8_5", CubeListBuilder.create(), PartPose.offset(-0.5811F, 1.512F, -9.8F));
		osso(p, "braco8_5", "braco8_5_r1", CubeListBuilder.create().texOffs(256, 390).addBox(-2.0F, 0.0F, -6.0F, 4.0F, 1.0F, 12.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.2413F, -1.7253F, -4.4058F, 3.0034F, -0.1039F, -3.0237F));
		osso(p, "braco8_5", "braco8_5_r2", CubeListBuilder.create().texOffs(288, 390).addBox(-2.0F, 0.0F, -6.0F, 4.0F, 1.0F, 12.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.1915F, -0.8819F, -4.0893F, 3.1404F, -0.1521F, 2.2042F));
		osso(p, "braco8_5", "braco8_5_r3", CubeListBuilder.create().texOffs(320, 390).addBox(-2.0F, 0.0F, -6.0F, 4.0F, 1.0F, 12.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.4186F, 1.2399F, -3.8421F, -3.0286F, -0.0479F, 1.1563F));
		osso(p, "braco8_5", "braco8_5_r4", CubeListBuilder.create().texOffs(352, 390).addBox(-2.0F, 0.0F, -6.0F, 4.0F, 1.0F, 12.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.6955F, 2.5184F, -3.9113F, -3.0506F, 0.1039F, 0.1179F));
		osso(p, "braco8_5", "braco8_5_r5", CubeListBuilder.create().texOffs(384, 390).addBox(-2.0F, 0.0F, -6.0F, 4.0F, 1.0F, 12.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.2547F, 1.6751F, -4.2278F, 3.0951F, 0.1521F, -0.9374F));
		osso(p, "braco8_5", "braco8_5_r6", CubeListBuilder.create().texOffs(416, 390).addBox(-2.0F, 0.0F, -6.0F, 4.0F, 1.0F, 12.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.4817F, -0.4468F, -4.4751F, 2.9812F, 0.0479F, -1.9853F));
		osso(p, "braco8_5", "braco8_6", CubeListBuilder.create(), PartPose.offset(-1.0611F, 0.9819F, -9.8F));
		osso(p, "braco8_6", "braco8_6_r1", CubeListBuilder.create().texOffs(240, 403).addBox(-1.5F, 0.0F, -6.0F, 3.0F, 1.0F, 12.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.6755F, -1.5904F, -4.2821F, 3.0378F, -0.1777F, -3.0184F));
		osso(p, "braco8_6", "braco8_6_r2", CubeListBuilder.create().texOffs(270, 403).addBox(-1.5F, 0.0F, -6.0F, 3.0F, 1.0F, 12.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.3145F, -0.8796F, -3.9434F, -3.0433F, -0.1465F, 2.2034F));
		osso(p, "braco8_6", "braco8_6_r3", CubeListBuilder.create().texOffs(300, 403).addBox(-1.5F, 0.0F, -6.0F, 3.0F, 1.0F, 12.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.5178F, 0.9226F, -3.8224F, -2.9643F, 0.0307F, 1.1682F));
		osso(p, "braco8_6", "braco8_6_r4", CubeListBuilder.create().texOffs(832, 309).addBox(-1.5F, 0.0F, -6.5F, 3.0F, 1.0F, 13.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.0822F, 2.0142F, -4.0401F, -3.0849F, 0.1777F, 0.1232F));
		osso(p, "braco8_6", "braco8_6_r5", CubeListBuilder.create().texOffs(864, 309).addBox(-1.5F, 0.0F, -6.5F, 3.0F, 1.0F, 13.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.5568F, 1.3034F, -4.3788F, 2.9964F, 0.1465F, -0.9382F));
		osso(p, "braco8_6", "braco8_6_r6", CubeListBuilder.create().texOffs(896, 309).addBox(-1.5F, 0.0F, -6.5F, 3.0F, 1.0F, 13.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.7601F, -0.4988F, -4.4998F, 2.9176F, -0.0307F, -1.9734F));
	}

	private static void parte20(Map<String, PartDefinition> p) {
		osso(p, "braco8_6", "braco8_7", CubeListBuilder.create(), PartPose.offset(-1.9876F, 0.5384F, -9.8F));
		osso(p, "braco8_7", "braco8_7_r1", CubeListBuilder.create().texOffs(330, 403).addBox(-1.5F, 0.0F, -6.0F, 3.0F, 1.0F, 12.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.8361F, -1.6673F, -4.1427F, 3.1173F, -0.2112F, -3.0149F));
		osso(p, "braco8_7", "braco8_7_r2", CubeListBuilder.create().texOffs(928, 309).addBox(-1.5F, 0.0F, -6.5F, 3.0F, 1.0F, 13.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.1907F, -1.0866F, -3.8836F, -2.9585F, -0.0904F, 2.2147F));
		osso(p, "braco8_7", "braco8_7_r3", CubeListBuilder.create().texOffs(960, 309).addBox(-1.5F, 0.0F, -6.5F, 3.0F, 1.0F, 13.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.3845F, 0.3953F, -3.9089F, -2.9579F, 0.1199F, 1.1853F));
		osso(p, "braco8_7", "braco8_7_r4", CubeListBuilder.create().texOffs(992, 309).addBox(-1.5F, 0.0F, -6.5F, 3.0F, 1.0F, 13.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.2236F, 1.2966F, -4.1934F, 3.1184F, 0.2112F, 0.1267F));
		osso(p, "braco8_7", "braco8_7_r5", CubeListBuilder.create().texOffs(0, 323).addBox(-1.5F, 0.0F, -6.5F, 3.0F, 1.0F, 13.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.1311F, 0.7158F, -4.4525F, 2.9119F, 0.0904F, -0.9269F));
		osso(p, "braco8_7", "braco8_7_r6", CubeListBuilder.create().texOffs(360, 403).addBox(-1.5F, 0.0F, -6.0F, 3.0F, 1.0F, 12.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.3248F, -0.7661F, -4.4272F, 2.9105F, -0.1199F, -1.9563F));
		osso(p, "braco8_7", "braco8_8", CubeListBuilder.create(), PartPose.offset(-2.3864F, -0.3572F, -9.8F));
		osso(p, "braco8_8", "braco8_8_r1", CubeListBuilder.create().texOffs(390, 403).addBox(-1.5F, 0.0F, -6.0F, 3.0F, 1.0F, 12.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.3911F, -1.9632F, -3.9929F, -3.0201F, -0.1406F, -2.9994F));
		osso(p, "braco8_8", "braco8_8_r2", CubeListBuilder.create().texOffs(32, 323).addBox(-1.5F, 0.0F, -6.5F, 3.0F, 1.0F, 13.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.4846F, -1.5305F, -3.9371F, -2.9423F, 0.0586F, 2.2488F));
		osso(p, "braco8_8", "braco8_8_r3", CubeListBuilder.create().texOffs(64, 323).addBox(-1.5F, 0.0F, -6.5F, 3.0F, 1.0F, 13.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.6677F, -0.3781F, -4.1123F, -3.0877F, 0.1995F, 1.2002F));
		osso(p, "braco8_8", "braco8_8_r4", CubeListBuilder.create().texOffs(96, 323).addBox(-1.5F, 0.0F, -6.5F, 3.0F, 1.0F, 13.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.7573F, 0.3416F, -4.3432F, 2.9723F, 0.1406F, 0.1422F));
		osso(p, "braco8_8", "braco8_8_r5", CubeListBuilder.create().texOffs(128, 323).addBox(-1.5F, 0.0F, -6.5F, 3.0F, 1.0F, 13.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.3362F, -0.0911F, -4.3989F, 2.8946F, -0.0586F, -0.8928F));
		osso(p, "braco8_8", "braco8_8_r6", CubeListBuilder.create().texOffs(420, 403).addBox(-1.5F, 0.0F, -6.0F, 3.0F, 1.0F, 12.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.5193F, -1.2435F, -4.2238F, 3.0387F, -0.1995F, -1.9414F));
		osso(p, "braco8_8", "braco8_9", CubeListBuilder.create(), PartPose.offset(-1.4337F, -1.7814F, -9.8F));
		osso(p, "braco8_9", "braco8_9_r1", CubeListBuilder.create().texOffs(180, 337).addBox(-1.0F, 0.0F, -6.5F, 2.0F, 1.0F, 13.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.6664F, -2.1907F, -3.9241F, -2.8577F, 0.0399F, -2.953F));
		osso(p, "braco8_9", "braco8_9_r2", CubeListBuilder.create().texOffs(210, 337).addBox(-1.0F, 0.0F, -6.5F, 2.0F, 1.0F, 13.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.1433F, -1.9184F, -4.0782F, -3.037F, 0.2701F, 2.284F));
		osso(p, "braco8_9", "braco8_9_r3", CubeListBuilder.create().texOffs(240, 337).addBox(-1.0F, 0.0F, -6.5F, 2.0F, 1.0F, 13.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.2843F, -1.0918F, -4.3264F, 2.9348F, 0.2275F, 1.2059F));
		osso(p, "braco8_9", "braco8_9_r4", CubeListBuilder.create().texOffs(270, 337).addBox(-1.0F, 0.0F, -6.5F, 2.0F, 1.0F, 13.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.3843F, -0.5374F, -4.4205F, 2.8109F, -0.0399F, 0.1886F));
		osso(p, "braco8_9", "braco8_9_r5", CubeListBuilder.create().texOffs(300, 337).addBox(-1.0F, 0.0F, -6.5F, 2.0F, 1.0F, 13.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.1939F, -0.8097F, -4.2664F, 2.9894F, -0.2701F, -0.8576F));
		osso(p, "braco8_9", "braco8_9_r6", CubeListBuilder.create().texOffs(0, 416).addBox(-1.0F, 0.0F, -6.0F, 2.0F, 1.0F, 12.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.335F, -1.6363F, -4.0182F, -2.9823F, -0.2275F, -1.9357F));
		osso(p, "braco8_9", "braco8_10", CubeListBuilder.create(), PartPose.offset(1.0199F, -3.0898F, -9.8F));
		osso(p, "braco8_10", "braco8_10_r1", CubeListBuilder.create().texOffs(272, 238).addBox(-1.5F, 0.0F, -7.0F, 3.0F, 1.0F, 14.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.9713F, -2.0448F, -4.0017F, -2.7626F, 0.2234F, -2.8937F));
		osso(p, "braco8_10", "braco8_10_r2", CubeListBuilder.create().texOffs(852, 238).addBox(-1.0F, 0.0F, -7.0F, 2.0F, 1.0F, 14.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.4602F, -1.8994F, -4.2159F, 3.0605F, 0.4395F, 2.2946F));
		osso(p, "braco8_10", "braco8_10_r3", CubeListBuilder.create().texOffs(884, 238).addBox(-1.0F, 0.0F, -7.0F, 2.0F, 1.0F, 14.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.3761F, -1.3713F, -4.4243F, 2.662F, 0.2054F, 1.2108F));
		osso(p, "braco8_10", "braco8_10_r4", CubeListBuilder.create().texOffs(306, 238).addBox(-1.5F, 0.0F, -7.0F, 3.0F, 1.0F, 14.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.803F, -0.9886F, -4.4187F, 2.7182F, -0.2234F, 0.2479F));
		osso(p, "braco8_10", "braco8_10_r5", CubeListBuilder.create().texOffs(916, 238).addBox(-1.0F, 0.0F, -7.0F, 2.0F, 1.0F, 14.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.3141F, -1.1339F, -4.2045F, -3.1046F, -0.4395F, -0.847F));
		osso(p, "braco8_10", "braco8_10_r6", CubeListBuilder.create().texOffs(948, 238).addBox(-1.0F, 0.0F, -7.0F, 2.0F, 1.0F, 14.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.3983F, -1.662F, -3.9961F, -2.7057F, -0.2054F, -1.9308F));
		osso(p, "cabeca", "tentaculos", CubeListBuilder.create(), PartPose.offset(0.0F, 0.0F, -18.0F));
		osso(p, "tentaculos", "tentaculo_esq1", CubeListBuilder.create(), PartPose.offset(-5.0F, 3.0F, 0.0F));
		osso(p, "tentaculo_esq1", "tentaculo_esq1_r1", CubeListBuilder.create().texOffs(300, 21).addBox(-2.0F, 0.0F, -10.0F, 4.0F, 1.0F, 20.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-3.5559F, -0.594F, -8.8259F, 2.8182F, -0.3452F, -2.7501F));
		osso(p, "tentaculo_esq1", "tentaculo_esq1_r2", CubeListBuilder.create().texOffs(348, 21).addBox(-2.0F, 0.0F, -10.0F, 4.0F, 1.0F, 20.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-5.4442F, -0.2749F, -7.9165F, -2.9612F, -0.4163F, 2.3971F));
		osso(p, "tentaculo_esq1", "tentaculo_esq1_r3", CubeListBuilder.create().texOffs(396, 21).addBox(-2.0F, 0.0F, -10.0F, 4.0F, 1.0F, 20.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-6.0265F, 1.6821F, -7.3406F, -2.6736F, -0.066F, 1.3721F));
		osso(p, "tentaculo_esq1", "tentaculo_esq1_r4", CubeListBuilder.create().texOffs(444, 21).addBox(-2.0F, 0.0F, -10.0F, 4.0F, 1.0F, 20.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-4.7204F, 3.32F, -7.6741F, -2.8462F, 0.3452F, 0.3915F));
		osso(p, "tentaculo_esq1", "tentaculo_esq1_r5", CubeListBuilder.create().texOffs(492, 21).addBox(-2.0F, 0.0F, -10.0F, 4.0F, 1.0F, 20.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-2.8321F, 3.0008F, -8.5835F, 2.9331F, 0.4163F, -0.7445F));
		osso(p, "tentaculo_esq1", "tentaculo_esq1_r6", CubeListBuilder.create().texOffs(568, 63).addBox(-2.0F, 0.0F, -9.5F, 4.0F, 1.0F, 19.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-2.2498F, 1.0438F, -9.1594F, 2.6451F, 0.066F, -1.7695F));
		osso(p, "tentaculo_esq1", "tentaculo_esq2", CubeListBuilder.create(), PartPose.offset(-8.2763F, 2.7259F, -16.5F));
		osso(p, "tentaculo_esq2", "tentaculo_esq2_r1", CubeListBuilder.create().texOffs(336, 42).addBox(-1.5F, 0.0F, -10.0F, 3.0F, 1.0F, 20.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-1.6931F, -0.702F, -7.9631F, 2.9045F, -0.234F, -2.7795F));
		osso(p, "tentaculo_esq2", "tentaculo_esq2_r2", CubeListBuilder.create().texOffs(382, 42).addBox(-1.5F, 0.0F, -10.0F, 3.0F, 1.0F, 20.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-3.4417F, -0.3873F, -7.3867F, -3.0484F, -0.3068F, 2.4113F));
		osso(p, "tentaculo_esq2", "tentaculo_esq2_r3", CubeListBuilder.create().texOffs(428, 42).addBox(-1.5F, 0.0F, -10.0F, 3.0F, 1.0F, 20.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-3.993F, 1.3576F, -6.985F, -2.8253F, -0.07F, 1.3701F));
	}

	private static void parte21(Map<String, PartDefinition> p) {
		osso(p, "tentaculo_esq2", "tentaculo_esq2_r4", CubeListBuilder.create().texOffs(474, 42).addBox(-1.5F, 0.0F, -10.0F, 3.0F, 1.0F, 20.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-2.7959F, 2.788F, -7.1596F, -2.9167F, 0.234F, 0.362F));
		osso(p, "tentaculo_esq2", "tentaculo_esq2_r5", CubeListBuilder.create().texOffs(520, 42).addBox(-1.5F, 0.0F, -10.0F, 3.0F, 1.0F, 20.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-1.0473F, 2.4733F, -7.736F, 3.0364F, 0.3068F, -0.7303F));
		osso(p, "tentaculo_esq2", "tentaculo_esq2_r6", CubeListBuilder.create().texOffs(980, 42).addBox(-1.5F, 0.0F, -9.5F, 3.0F, 1.0F, 19.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-0.4959F, 0.7283F, -8.1377F, 2.813F, 0.07F, -1.7714F));
		osso(p, "tentaculo_esq2", "tentaculo_esq3", CubeListBuilder.create(), PartPose.offset(-5.045F, 2.2956F, -16.5F));
		osso(p, "tentaculo_esq3", "tentaculo_esq3_r1", CubeListBuilder.create().texOffs(614, 63).addBox(-2.0F, 0.0F, -9.5F, 4.0F, 1.0F, 19.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-0.196F, -0.9749F, -7.7475F, 3.0143F, -0.1143F, -2.8022F));
		osso(p, "tentaculo_esq3", "tentaculo_esq3_r2", CubeListBuilder.create().texOffs(138, 84).addBox(-1.5F, 0.0F, -9.5F, 3.0F, 1.0F, 19.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-1.8875F, -0.6541F, -7.4613F, -3.1364F, -0.1707F, 2.422F));
		osso(p, "tentaculo_esq3", "tentaculo_esq3_r3", CubeListBuilder.create().texOffs(182, 84).addBox(-1.5F, 0.0F, -9.5F, 3.0F, 1.0F, 19.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-2.4364F, 0.9883F, -7.234F, -3.0114F, -0.0557F, 1.3731F));
		osso(p, "tentaculo_esq3", "tentaculo_esq3_r4", CubeListBuilder.create().texOffs(660, 63).addBox(-2.0F, 0.0F, -9.5F, 4.0F, 1.0F, 19.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-1.2938F, 2.3097F, -7.2929F, -3.0177F, 0.1143F, 0.3394F));
		osso(p, "tentaculo_esq3", "tentaculo_esq3_r5", CubeListBuilder.create().texOffs(226, 84).addBox(-1.5F, 0.0F, -9.5F, 3.0F, 1.0F, 19.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(0.3976F, 1.9889F, -7.5791F, 3.1331F, 0.1707F, -0.7196F));
		osso(p, "tentaculo_esq3", "tentaculo_esq3_r6", CubeListBuilder.create().texOffs(270, 84).addBox(-1.5F, 0.0F, -9.5F, 3.0F, 1.0F, 19.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(0.9465F, 0.3465F, -7.8065F, 3.0086F, 0.0557F, -1.7685F));
		osso(p, "tentaculo_esq3", "tentaculo_esq4", CubeListBuilder.create(), PartPose.offset(-1.7923F, 1.5028F, -16.5F));
		osso(p, "tentaculo_esq4", "tentaculo_esq4_r1", CubeListBuilder.create().texOffs(314, 84).addBox(-1.5F, 0.0F, -9.5F, 3.0F, 1.0F, 19.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-0.1133F, -1.3774F, -7.6152F, 3.0811F, -0.1071F, -2.8051F));
		osso(p, "tentaculo_esq4", "tentaculo_esq4_r2", CubeListBuilder.create().texOffs(358, 84).addBox(-1.5F, 0.0F, -9.5F, 3.0F, 1.0F, 19.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-1.7327F, -1.0652F, -7.4062F, -3.1091F, -0.1111F, 2.4244F));
		osso(p, "tentaculo_esq4", "tentaculo_esq4_r3", CubeListBuilder.create().texOffs(402, 84).addBox(-1.5F, 0.0F, -9.5F, 3.0F, 1.0F, 19.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-2.2704F, 0.5039F, -7.296F, -3.051F, -0.004F, 1.3806F));
		osso(p, "tentaculo_esq4", "tentaculo_esq4_r4", CubeListBuilder.create().texOffs(446, 84).addBox(-1.5F, 0.0F, -9.5F, 3.0F, 1.0F, 19.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-1.1885F, 1.7609F, -7.3946F, -3.0849F, 0.1071F, 0.3365F));
		osso(p, "tentaculo_esq4", "tentaculo_esq4_r5", CubeListBuilder.create().texOffs(490, 84).addBox(-1.5F, 0.0F, -9.5F, 3.0F, 1.0F, 19.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(0.431F, 1.4488F, -7.6036F, 3.1049F, 0.1111F, -0.7172F));
		osso(p, "tentaculo_esq4", "tentaculo_esq4_r6", CubeListBuilder.create().texOffs(534, 84).addBox(-1.5F, 0.0F, -9.5F, 3.0F, 1.0F, 19.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(0.9686F, -0.1204F, -7.7139F, 3.0469F, 0.004F, -1.761F));
		osso(p, "tentaculo_esq4", "tentaculo_esq5", CubeListBuilder.create(), PartPose.offset(-1.4481F, 0.4727F, -16.5F));
		osso(p, "tentaculo_esq5", "tentaculo_esq5_r1", CubeListBuilder.create().texOffs(578, 84).addBox(-1.5F, 0.0F, -9.5F, 3.0F, 1.0F, 19.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-1.1067F, -1.8432F, -7.5562F, 3.11F, -0.196F, -2.8034F));
		osso(p, "tentaculo_esq5", "tentaculo_esq5_r2", CubeListBuilder.create().texOffs(622, 84).addBox(-1.5F, 0.0F, -9.5F, 3.0F, 1.0F, 19.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-2.6684F, -1.5339F, -7.2592F, -2.9784F, -0.1232F, 2.42F));
		osso(p, "tentaculo_esq5", "tentaculo_esq5_r3", CubeListBuilder.create().texOffs(666, 84).addBox(-1.5F, 0.0F, -9.5F, 3.0F, 1.0F, 19.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-3.1981F, -0.0031F, -7.2113F, -2.9449F, 0.0718F, 1.3902F));
		osso(p, "tentaculo_esq5", "tentaculo_esq5_r4", CubeListBuilder.create().texOffs(710, 84).addBox(-1.5F, 0.0F, -9.5F, 3.0F, 1.0F, 19.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-2.166F, 1.2185F, -7.4604F, -3.1046F, 0.196F, 0.3382F));
		osso(p, "tentaculo_esq5", "tentaculo_esq5_r5", CubeListBuilder.create().texOffs(754, 84).addBox(-1.5F, 0.0F, -9.5F, 3.0F, 1.0F, 19.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-0.6043F, 0.9092F, -7.7573F, 2.9839F, 0.1232F, -0.7216F));
		osso(p, "tentaculo_esq5", "tentaculo_esq5_r6", CubeListBuilder.create().texOffs(798, 84).addBox(-1.5F, 0.0F, -9.5F, 3.0F, 1.0F, 19.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-0.0746F, -0.6217F, -7.8052F, 2.9503F, -0.0718F, -1.7513F));
		osso(p, "tentaculo_esq5", "tentaculo_esq6", CubeListBuilder.create(), PartPose.offset(-3.4949F, -0.6319F, -16.5F));
		osso(p, "tentaculo_esq6", "tentaculo_esq6_r1", CubeListBuilder.create().texOffs(540, 21).addBox(-2.0F, 0.0F, -10.0F, 4.0F, 1.0F, 20.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-1.5698F, -2.2944F, -7.4997F, -3.1392F, -0.2399F, -2.8027F));
		osso(p, "tentaculo_esq6", "tentaculo_esq6_r2", CubeListBuilder.create().texOffs(566, 42).addBox(-1.5F, 0.0F, -10.0F, 3.0F, 1.0F, 20.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-3.1274F, -1.9847F, -7.1779F, -2.8926F, -0.1065F, 2.4236F));
		osso(p, "tentaculo_esq6", "tentaculo_esq6_r3", CubeListBuilder.create().texOffs(612, 42).addBox(-1.5F, 0.0F, -10.0F, 3.0F, 1.0F, 20.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-3.671F, -0.4588F, -7.2013F, -2.8921F, 0.1317F, 1.4009F));
		osso(p, "tentaculo_esq6", "tentaculo_esq6_r4", CubeListBuilder.create().texOffs(588, 21).addBox(-2.0F, 0.0F, -10.0F, 4.0F, 1.0F, 20.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-2.657F, 0.7575F, -7.5466F, -3.1388F, 0.2399F, 0.3389F));
		osso(p, "tentaculo_esq6", "tentaculo_esq6_r5", CubeListBuilder.create().texOffs(658, 42).addBox(-1.5F, 0.0F, -10.0F, 3.0F, 1.0F, 20.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-1.0994F, 0.4478F, -7.8684F, 2.898F, 0.1065F, -0.718F));
		osso(p, "tentaculo_esq6", "tentaculo_esq6_r6", CubeListBuilder.create().texOffs(704, 42).addBox(-1.5F, 0.0F, -10.0F, 3.0F, 1.0F, 20.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-0.5558F, -1.0781F, -7.8449F, 2.897F, -0.1317F, -1.7407F));
		osso(p, "tentaculo_esq6", "tentaculo_esq7", CubeListBuilder.create(), PartPose.offset(-4.5827F, -1.6368F, -16.5F));
		osso(p, "tentaculo_esq7", "tentaculo_esq7_r1", CubeListBuilder.create().texOffs(706, 63).addBox(-2.0F, 0.0F, -9.5F, 4.0F, 1.0F, 19.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-0.4326F, -2.8719F, -7.3268F, -3.0416F, -0.1444F, -2.7275F));
		osso(p, "tentaculo_esq7", "tentaculo_esq7_r2", CubeListBuilder.create().texOffs(750, 42).addBox(-1.5F, 0.0F, -10.0F, 3.0F, 1.0F, 20.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-2.058F, -2.5826F, -7.2087F, -2.9156F, 0.0253F, 2.382F));
		osso(p, "tentaculo_esq7", "tentaculo_esq7_r3", CubeListBuilder.create().texOffs(636, 21).addBox(-2.0F, 0.0F, -10.0F, 4.0F, 1.0F, 20.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-2.6001F, -0.8135F, -7.4026F, -3.0203F, 0.1524F, 1.4057F));
		osso(p, "tentaculo_esq7", "tentaculo_esq7_r4", CubeListBuilder.create().texOffs(684, 21).addBox(-2.0F, 0.0F, -10.0F, 4.0F, 1.0F, 20.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-1.5167F, 0.6662F, -7.7147F, 3.097F, 0.1444F, 0.4141F));
		osso(p, "tentaculo_esq7", "tentaculo_esq7_r5", CubeListBuilder.create().texOffs(752, 63).addBox(-2.0F, 0.0F, -9.5F, 4.0F, 1.0F, 19.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(0.1087F, 0.3769F, -7.8329F, 2.9706F, -0.0253F, -0.7596F));
		osso(p, "tentaculo_esq7", "tentaculo_esq7_r6", CubeListBuilder.create().texOffs(798, 63).addBox(-2.0F, 0.0F, -9.5F, 4.0F, 1.0F, 19.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(0.6507F, -1.3921F, -7.6389F, 3.0336F, -0.1524F, -1.7359F));
		osso(p, "tentaculo_esq7", "tentaculo_esq8", CubeListBuilder.create(), PartPose.offset(-2.2514F, -2.3833F, -16.5F));
		osso(p, "tentaculo_esq8", "tentaculo_esq8_r1", CubeListBuilder.create().texOffs(376, 63).addBox(-2.5F, 0.0F, -9.5F, 5.0F, 1.0F, 19.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(1.5675F, -4.1475F, -7.0055F, -2.8604F, 0.0036F, -2.4842F));
	}

	private static void parte22(Map<String, PartDefinition> p) {
		osso(p, "tentaculo_esq8", "tentaculo_esq8_r2", CubeListBuilder.create().texOffs(312, 0).addBox(-2.5F, 0.0F, -10.0F, 5.0F, 1.0F, 20.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-0.1761F, -3.8908F, -7.2643F, -3.0805F, 0.1973F, 2.1723F));
		osso(p, "tentaculo_esq8", "tentaculo_esq8_r3", CubeListBuilder.create().texOffs(0, 0).addBox(-3.0F, 0.0F, -10.0F, 6.0F, 1.0F, 20.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-0.5897F, -1.0047F, -7.7677F, 3.0024F, 0.133F, 1.4061F));
		osso(p, "tentaculo_esq8", "tentaculo_esq8_r4", CubeListBuilder.create().texOffs(362, 0).addBox(-2.5F, 0.0F, -10.0F, 5.0F, 1.0F, 20.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(0.7403F, 1.6247F, -8.0124F, 3.0079F, -0.0036F, 0.6574F));
		osso(p, "tentaculo_esq8", "tentaculo_esq8_r5", CubeListBuilder.create().texOffs(424, 63).addBox(-2.5F, 0.0F, -9.5F, 5.0F, 1.0F, 19.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(2.4839F, 1.368F, -7.7536F, -3.0545F, -0.1973F, -0.9693F));
		osso(p, "tentaculo_esq8", "tentaculo_esq8_r6", CubeListBuilder.create().texOffs(276, 63).addBox(-3.0F, 0.0F, -9.5F, 6.0F, 1.0F, 19.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(2.8975F, -1.5181F, -7.2501F, -2.9775F, -0.133F, -1.7354F));
		osso(p, "tentaculo_esq8", "tentaculo_esq9", CubeListBuilder.create(), PartPose.offset(2.3104F, -2.7535F, -16.5F));
		osso(p, "tentaculo_esq9", "tentaculo_esq9_r1", CubeListBuilder.create().texOffs(412, 0).addBox(-2.5F, 0.0F, -10.0F, 5.0F, 1.0F, 20.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(2.8552F, -4.5861F, -6.9229F, -2.838F, 0.0838F, -2.3595F));
		osso(p, "tentaculo_esq9", "tentaculo_esq9_r2", CubeListBuilder.create().texOffs(732, 21).addBox(-2.0F, 0.0F, -10.0F, 4.0F, 1.0F, 20.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(1.2352F, -4.3758F, -7.4014F, 2.917F, 0.262F, 2.06F));
		osso(p, "tentaculo_esq9", "tentaculo_esq9_r3", CubeListBuilder.create().texOffs(52, 0).addBox(-3.0F, 0.0F, -10.0F, 6.0F, 1.0F, 20.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(0.9543F, -1.0153F, -8.0078F, 2.7948F, 0.1109F, 1.4097F));
		osso(p, "tentaculo_esq9", "tentaculo_esq9_r4", CubeListBuilder.create().texOffs(780, 21).addBox(-2.0F, 0.0F, -10.0F, 4.0F, 1.0F, 20.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(2.2935F, 2.1348F, -8.1357F, 2.7849F, -0.0838F, 0.7821F));
		osso(p, "tentaculo_esq9", "tentaculo_esq9_r5", CubeListBuilder.create().texOffs(462, 0).addBox(-2.5F, 0.0F, -10.0F, 5.0F, 1.0F, 20.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(3.9135F, 1.9245F, -7.6573F, -2.9689F, -0.262F, -1.0816F));
		osso(p, "tentaculo_esq9", "tentaculo_esq9_r6", CubeListBuilder.create().texOffs(104, 0).addBox(-3.0F, 0.0F, -10.0F, 6.0F, 1.0F, 20.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(4.1944F, -1.436F, -7.0509F, -2.8244F, -0.1109F, -1.7319F));
		osso(p, "tentaculo_esq9", "tentaculo_esq10", CubeListBuilder.create(), PartPose.offset(5.4894F, -2.689F, -16.5F));
		osso(p, "tentaculo_esq10", "tentaculo_esq10_r1", CubeListBuilder.create().texOffs(512, 0).addBox(-2.5F, 0.0F, -10.0F, 5.0F, 1.0F, 20.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(2.5089F, -2.7022F, -7.2374F, -2.9482F, 0.1309F, -2.384F));
		osso(p, "tentaculo_esq10", "tentaculo_esq10_r2", CubeListBuilder.create().texOffs(562, 0).addBox(-2.5F, 0.0F, -10.0F, 5.0F, 1.0F, 20.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(1.6347F, -2.5924F, -7.5326F, 2.8427F, 0.2788F, 2.095F));
		osso(p, "tentaculo_esq10", "tentaculo_esq10_r3", CubeListBuilder.create().texOffs(612, 0).addBox(-2.5F, 0.0F, -10.0F, 5.0F, 1.0F, 20.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(1.4586F, -0.8854F, -7.8382F, 2.7637F, 0.0942F, 1.4141F));
		osso(p, "tentaculo_esq10", "tentaculo_esq10_r4", CubeListBuilder.create().texOffs(662, 0).addBox(-2.5F, 0.0F, -10.0F, 5.0F, 1.0F, 20.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(2.1567F, 0.7117F, -7.8485F, 2.7355F, -0.1309F, 0.7576F));
		osso(p, "tentaculo_esq10", "tentaculo_esq10_r5", CubeListBuilder.create().texOffs(712, 0).addBox(-2.5F, 0.0F, -10.0F, 5.0F, 1.0F, 20.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(3.0309F, 0.6019F, -7.5533F, -3.0554F, -0.2788F, -1.0466F));
		osso(p, "tentaculo_esq10", "tentaculo_esq10_r6", CubeListBuilder.create().texOffs(762, 0).addBox(-2.5F, 0.0F, -10.0F, 5.0F, 1.0F, 20.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(3.207F, -1.1051F, -7.2478F, -2.8868F, -0.0942F, -1.7275F));
		osso(p, "tentaculos", "tentaculo_dir1", CubeListBuilder.create(), PartPose.offset(5.0F, 3.0F, 0.0F));
		osso(p, "tentaculo_dir1", "tentaculo_dir1_r1", CubeListBuilder.create().texOffs(828, 21).addBox(-2.0F, 0.0F, -10.0F, 4.0F, 1.0F, 20.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(2.8321F, 3.0008F, -8.5835F, 2.9331F, -0.4163F, 0.7445F));
		osso(p, "tentaculo_dir1", "tentaculo_dir1_r2", CubeListBuilder.create().texOffs(876, 21).addBox(-2.0F, 0.0F, -10.0F, 4.0F, 1.0F, 20.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(4.7204F, 3.32F, -7.6741F, -2.8462F, -0.3452F, -0.3915F));
		osso(p, "tentaculo_dir1", "tentaculo_dir1_r3", CubeListBuilder.create().texOffs(924, 21).addBox(-2.0F, 0.0F, -10.0F, 4.0F, 1.0F, 20.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(6.0265F, 1.6821F, -7.3406F, -2.6736F, 0.066F, -1.3721F));
		osso(p, "tentaculo_dir1", "tentaculo_dir1_r4", CubeListBuilder.create().texOffs(972, 21).addBox(-2.0F, 0.0F, -10.0F, 4.0F, 1.0F, 20.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(5.4442F, -0.2749F, -7.9165F, -2.9612F, 0.4163F, -2.3971F));
		osso(p, "tentaculo_dir1", "tentaculo_dir1_r5", CubeListBuilder.create().texOffs(0, 42).addBox(-2.0F, 0.0F, -10.0F, 4.0F, 1.0F, 20.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(3.5559F, -0.594F, -8.8259F, 2.8182F, 0.3452F, 2.7501F));
		osso(p, "tentaculo_dir1", "tentaculo_dir1_r6", CubeListBuilder.create().texOffs(844, 63).addBox(-2.0F, 0.0F, -9.5F, 4.0F, 1.0F, 19.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(2.2498F, 1.0438F, -9.1594F, 2.6451F, -0.066F, 1.7695F));
		osso(p, "tentaculo_dir1", "tentaculo_dir2", CubeListBuilder.create(), PartPose.offset(8.2763F, 2.7259F, -16.5F));
		osso(p, "tentaculo_dir2", "tentaculo_dir2_r1", CubeListBuilder.create().texOffs(796, 42).addBox(-1.5F, 0.0F, -10.0F, 3.0F, 1.0F, 20.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(1.0473F, 2.4733F, -7.736F, 3.0364F, -0.3068F, 0.7303F));
		osso(p, "tentaculo_dir2", "tentaculo_dir2_r2", CubeListBuilder.create().texOffs(842, 42).addBox(-1.5F, 0.0F, -10.0F, 3.0F, 1.0F, 20.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(2.7959F, 2.788F, -7.1596F, -2.9167F, -0.234F, -0.362F));
		osso(p, "tentaculo_dir2", "tentaculo_dir2_r3", CubeListBuilder.create().texOffs(888, 42).addBox(-1.5F, 0.0F, -10.0F, 3.0F, 1.0F, 20.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(3.993F, 1.3576F, -6.985F, -2.8253F, 0.07F, -1.3701F));
		osso(p, "tentaculo_dir2", "tentaculo_dir2_r4", CubeListBuilder.create().texOffs(934, 42).addBox(-1.5F, 0.0F, -10.0F, 3.0F, 1.0F, 20.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(3.4417F, -0.3873F, -7.3867F, -3.0484F, 0.3068F, -2.4113F));
		osso(p, "tentaculo_dir2", "tentaculo_dir2_r5", CubeListBuilder.create().texOffs(0, 63).addBox(-1.5F, 0.0F, -10.0F, 3.0F, 1.0F, 20.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(1.6931F, -0.702F, -7.9631F, 2.9045F, 0.234F, 2.7795F));
		osso(p, "tentaculo_dir2", "tentaculo_dir2_r6", CubeListBuilder.create().texOffs(842, 84).addBox(-1.5F, 0.0F, -9.5F, 3.0F, 1.0F, 19.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(0.4959F, 0.7283F, -8.1377F, 2.813F, -0.07F, 1.7714F));
		osso(p, "tentaculo_dir2", "tentaculo_dir3", CubeListBuilder.create(), PartPose.offset(5.045F, 2.2956F, -16.5F));
		osso(p, "tentaculo_dir3", "tentaculo_dir3_r1", CubeListBuilder.create().texOffs(886, 84).addBox(-1.5F, 0.0F, -9.5F, 3.0F, 1.0F, 19.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-0.3976F, 1.9889F, -7.5791F, 3.1331F, -0.1707F, 0.7196F));
		osso(p, "tentaculo_dir3", "tentaculo_dir3_r2", CubeListBuilder.create().texOffs(890, 63).addBox(-2.0F, 0.0F, -9.5F, 4.0F, 1.0F, 19.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(1.2938F, 2.3097F, -7.2929F, -3.0177F, -0.1143F, -0.3394F));
		osso(p, "tentaculo_dir3", "tentaculo_dir3_r3", CubeListBuilder.create().texOffs(930, 84).addBox(-1.5F, 0.0F, -9.5F, 3.0F, 1.0F, 19.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(2.4364F, 0.9883F, -7.234F, -3.0114F, 0.0557F, -1.3731F));
		osso(p, "tentaculo_dir3", "tentaculo_dir3_r4", CubeListBuilder.create().texOffs(974, 84).addBox(-1.5F, 0.0F, -9.5F, 3.0F, 1.0F, 19.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(1.8875F, -0.6541F, -7.4613F, -3.1364F, 0.1707F, -2.422F));
		osso(p, "tentaculo_dir3", "tentaculo_dir3_r5", CubeListBuilder.create().texOffs(936, 63).addBox(-2.0F, 0.0F, -9.5F, 4.0F, 1.0F, 19.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(0.196F, -0.9749F, -7.7475F, 3.0143F, 0.1143F, 2.8022F));
		osso(p, "tentaculo_dir3", "tentaculo_dir3_r6", CubeListBuilder.create().texOffs(0, 104).addBox(-1.5F, 0.0F, -9.5F, 3.0F, 1.0F, 19.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-0.9465F, 0.3465F, -7.8065F, 3.0086F, -0.0557F, 1.7685F));
	}

	private static void parte23(Map<String, PartDefinition> p) {
		osso(p, "tentaculo_dir3", "tentaculo_dir4", CubeListBuilder.create(), PartPose.offset(1.7923F, 1.5028F, -16.5F));
		osso(p, "tentaculo_dir4", "tentaculo_dir4_r1", CubeListBuilder.create().texOffs(44, 104).addBox(-1.5F, 0.0F, -9.5F, 3.0F, 1.0F, 19.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-0.431F, 1.4488F, -7.6036F, 3.1049F, -0.1111F, 0.7172F));
		osso(p, "tentaculo_dir4", "tentaculo_dir4_r2", CubeListBuilder.create().texOffs(88, 104).addBox(-1.5F, 0.0F, -9.5F, 3.0F, 1.0F, 19.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(1.1885F, 1.7609F, -7.3946F, -3.0849F, -0.1071F, -0.3365F));
		osso(p, "tentaculo_dir4", "tentaculo_dir4_r3", CubeListBuilder.create().texOffs(132, 104).addBox(-1.5F, 0.0F, -9.5F, 3.0F, 1.0F, 19.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(2.2704F, 0.5039F, -7.296F, -3.051F, 0.004F, -1.3806F));
		osso(p, "tentaculo_dir4", "tentaculo_dir4_r4", CubeListBuilder.create().texOffs(176, 104).addBox(-1.5F, 0.0F, -9.5F, 3.0F, 1.0F, 19.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(1.7327F, -1.0652F, -7.4062F, -3.1091F, 0.1111F, -2.4244F));
		osso(p, "tentaculo_dir4", "tentaculo_dir4_r5", CubeListBuilder.create().texOffs(220, 104).addBox(-1.5F, 0.0F, -9.5F, 3.0F, 1.0F, 19.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(0.1133F, -1.3774F, -7.6152F, 3.0811F, 0.1071F, 2.8051F));
		osso(p, "tentaculo_dir4", "tentaculo_dir4_r6", CubeListBuilder.create().texOffs(264, 104).addBox(-1.5F, 0.0F, -9.5F, 3.0F, 1.0F, 19.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-0.9686F, -0.1204F, -7.7139F, 3.0469F, -0.004F, 1.761F));
		osso(p, "tentaculo_dir4", "tentaculo_dir5", CubeListBuilder.create(), PartPose.offset(1.4481F, 0.4727F, -16.5F));
		osso(p, "tentaculo_dir5", "tentaculo_dir5_r1", CubeListBuilder.create().texOffs(308, 104).addBox(-1.5F, 0.0F, -9.5F, 3.0F, 1.0F, 19.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(0.6043F, 0.9092F, -7.7573F, 2.9839F, -0.1232F, 0.7216F));
		osso(p, "tentaculo_dir5", "tentaculo_dir5_r2", CubeListBuilder.create().texOffs(352, 104).addBox(-1.5F, 0.0F, -9.5F, 3.0F, 1.0F, 19.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(2.166F, 1.2185F, -7.4604F, -3.1046F, -0.196F, -0.3382F));
		osso(p, "tentaculo_dir5", "tentaculo_dir5_r3", CubeListBuilder.create().texOffs(396, 104).addBox(-1.5F, 0.0F, -9.5F, 3.0F, 1.0F, 19.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(3.1981F, -0.0031F, -7.2113F, -2.9449F, -0.0718F, -1.3902F));
		osso(p, "tentaculo_dir5", "tentaculo_dir5_r4", CubeListBuilder.create().texOffs(440, 104).addBox(-1.5F, 0.0F, -9.5F, 3.0F, 1.0F, 19.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(2.6684F, -1.5339F, -7.2592F, -2.9784F, 0.1232F, -2.42F));
		osso(p, "tentaculo_dir5", "tentaculo_dir5_r5", CubeListBuilder.create().texOffs(484, 104).addBox(-1.5F, 0.0F, -9.5F, 3.0F, 1.0F, 19.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(1.1067F, -1.8432F, -7.5562F, 3.11F, 0.196F, 2.8034F));
		osso(p, "tentaculo_dir5", "tentaculo_dir5_r6", CubeListBuilder.create().texOffs(528, 104).addBox(-1.5F, 0.0F, -9.5F, 3.0F, 1.0F, 19.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(0.0746F, -0.6217F, -7.8052F, 2.9503F, 0.0718F, 1.7513F));
		osso(p, "tentaculo_dir5", "tentaculo_dir6", CubeListBuilder.create(), PartPose.offset(3.4949F, -0.6319F, -16.5F));
		osso(p, "tentaculo_dir6", "tentaculo_dir6_r1", CubeListBuilder.create().texOffs(46, 63).addBox(-1.5F, 0.0F, -10.0F, 3.0F, 1.0F, 20.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(1.0994F, 0.4478F, -7.8684F, 2.898F, -0.1065F, 0.718F));
		osso(p, "tentaculo_dir6", "tentaculo_dir6_r2", CubeListBuilder.create().texOffs(48, 42).addBox(-2.0F, 0.0F, -10.0F, 4.0F, 1.0F, 20.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(2.657F, 0.7575F, -7.5466F, -3.1388F, -0.2399F, -0.3389F));
		osso(p, "tentaculo_dir6", "tentaculo_dir6_r3", CubeListBuilder.create().texOffs(92, 63).addBox(-1.5F, 0.0F, -10.0F, 3.0F, 1.0F, 20.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(3.671F, -0.4588F, -7.2013F, -2.8921F, -0.1317F, -1.4009F));
		osso(p, "tentaculo_dir6", "tentaculo_dir6_r4", CubeListBuilder.create().texOffs(138, 63).addBox(-1.5F, 0.0F, -10.0F, 3.0F, 1.0F, 20.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(3.1274F, -1.9847F, -7.1779F, -2.8926F, 0.1065F, -2.4236F));
		osso(p, "tentaculo_dir6", "tentaculo_dir6_r5", CubeListBuilder.create().texOffs(96, 42).addBox(-2.0F, 0.0F, -10.0F, 4.0F, 1.0F, 20.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(1.5698F, -2.2944F, -7.4997F, -3.1392F, 0.2399F, 2.8027F));
		osso(p, "tentaculo_dir6", "tentaculo_dir6_r6", CubeListBuilder.create().texOffs(184, 63).addBox(-1.5F, 0.0F, -10.0F, 3.0F, 1.0F, 20.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(0.5558F, -1.0781F, -7.8449F, 2.897F, 0.1317F, 1.7407F));
		osso(p, "tentaculo_dir6", "tentaculo_dir7", CubeListBuilder.create(), PartPose.offset(4.5827F, -1.6368F, -16.5F));
		osso(p, "tentaculo_dir7", "tentaculo_dir7_r1", CubeListBuilder.create().texOffs(0, 84).addBox(-2.0F, 0.0F, -9.5F, 4.0F, 1.0F, 19.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-0.1087F, 0.3769F, -7.8329F, 2.9706F, 0.0253F, 0.7596F));
		osso(p, "tentaculo_dir7", "tentaculo_dir7_r2", CubeListBuilder.create().texOffs(144, 42).addBox(-2.0F, 0.0F, -10.0F, 4.0F, 1.0F, 20.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(1.5167F, 0.6662F, -7.7147F, 3.097F, -0.1444F, -0.4141F));
		osso(p, "tentaculo_dir7", "tentaculo_dir7_r3", CubeListBuilder.create().texOffs(192, 42).addBox(-2.0F, 0.0F, -10.0F, 4.0F, 1.0F, 20.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(2.6001F, -0.8135F, -7.4026F, -3.0203F, -0.1524F, -1.4057F));
		osso(p, "tentaculo_dir7", "tentaculo_dir7_r4", CubeListBuilder.create().texOffs(230, 63).addBox(-1.5F, 0.0F, -10.0F, 3.0F, 1.0F, 20.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(2.058F, -2.5826F, -7.2087F, -2.9156F, -0.0253F, -2.382F));
		osso(p, "tentaculo_dir7", "tentaculo_dir7_r5", CubeListBuilder.create().texOffs(46, 84).addBox(-2.0F, 0.0F, -9.5F, 4.0F, 1.0F, 19.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(0.4326F, -2.8719F, -7.3268F, -3.0416F, 0.1444F, 2.7275F));
		osso(p, "tentaculo_dir7", "tentaculo_dir7_r6", CubeListBuilder.create().texOffs(92, 84).addBox(-2.0F, 0.0F, -9.5F, 4.0F, 1.0F, 19.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-0.6507F, -1.3921F, -7.6389F, 3.0336F, 0.1524F, 1.7359F));
		osso(p, "tentaculo_dir7", "tentaculo_dir8", CubeListBuilder.create(), PartPose.offset(2.2514F, -2.3833F, -16.5F));
		osso(p, "tentaculo_dir8", "tentaculo_dir8_r1", CubeListBuilder.create().texOffs(472, 63).addBox(-2.5F, 0.0F, -9.5F, 5.0F, 1.0F, 19.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-2.4839F, 1.368F, -7.7536F, -3.0545F, 0.1973F, 0.9693F));
		osso(p, "tentaculo_dir8", "tentaculo_dir8_r2", CubeListBuilder.create().texOffs(812, 0).addBox(-2.5F, 0.0F, -10.0F, 5.0F, 1.0F, 20.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-0.7403F, 1.6247F, -8.0124F, 3.0079F, 0.0036F, -0.6574F));
		osso(p, "tentaculo_dir8", "tentaculo_dir8_r3", CubeListBuilder.create().texOffs(156, 0).addBox(-3.0F, 0.0F, -10.0F, 6.0F, 1.0F, 20.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(0.5897F, -1.0047F, -7.7677F, 3.0024F, -0.133F, -1.4061F));
		osso(p, "tentaculo_dir8", "tentaculo_dir8_r4", CubeListBuilder.create().texOffs(862, 0).addBox(-2.5F, 0.0F, -10.0F, 5.0F, 1.0F, 20.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(0.1761F, -3.8908F, -7.2643F, -3.0805F, -0.1973F, -2.1723F));
		osso(p, "tentaculo_dir8", "tentaculo_dir8_r5", CubeListBuilder.create().texOffs(520, 63).addBox(-2.5F, 0.0F, -9.5F, 5.0F, 1.0F, 19.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-1.5675F, -4.1475F, -7.0055F, -2.8604F, -0.0036F, 2.4842F));
		osso(p, "tentaculo_dir8", "tentaculo_dir8_r6", CubeListBuilder.create().texOffs(326, 63).addBox(-3.0F, 0.0F, -9.5F, 6.0F, 1.0F, 19.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-2.8975F, -1.5181F, -7.2501F, -2.9775F, 0.133F, 1.7354F));
		osso(p, "tentaculo_dir8", "tentaculo_dir9", CubeListBuilder.create(), PartPose.offset(-2.3104F, -2.7535F, -16.5F));
		osso(p, "tentaculo_dir9", "tentaculo_dir9_r1", CubeListBuilder.create().texOffs(912, 0).addBox(-2.5F, 0.0F, -10.0F, 5.0F, 1.0F, 20.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-3.9135F, 1.9245F, -7.6573F, -2.9689F, 0.262F, 1.0816F));
		osso(p, "tentaculo_dir9", "tentaculo_dir9_r2", CubeListBuilder.create().texOffs(240, 42).addBox(-2.0F, 0.0F, -10.0F, 4.0F, 1.0F, 20.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-2.2935F, 2.1348F, -8.1357F, 2.7849F, 0.0838F, -0.7821F));
		osso(p, "tentaculo_dir9", "tentaculo_dir9_r3", CubeListBuilder.create().texOffs(208, 0).addBox(-3.0F, 0.0F, -10.0F, 6.0F, 1.0F, 20.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-0.9543F, -1.0153F, -8.0078F, 2.7948F, -0.1109F, -1.4097F));
		osso(p, "tentaculo_dir9", "tentaculo_dir9_r4", CubeListBuilder.create().texOffs(288, 42).addBox(-2.0F, 0.0F, -10.0F, 4.0F, 1.0F, 20.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-1.2352F, -4.3758F, -7.4014F, 2.917F, -0.262F, -2.06F));
	}

	private static void parte24(Map<String, PartDefinition> p) {
		osso(p, "tentaculo_dir9", "tentaculo_dir9_r5", CubeListBuilder.create().texOffs(962, 0).addBox(-2.5F, 0.0F, -10.0F, 5.0F, 1.0F, 20.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-2.8552F, -4.5861F, -6.9229F, -2.838F, -0.0838F, 2.3595F));
		osso(p, "tentaculo_dir9", "tentaculo_dir9_r6", CubeListBuilder.create().texOffs(260, 0).addBox(-3.0F, 0.0F, -10.0F, 6.0F, 1.0F, 20.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-4.1944F, -1.436F, -7.0509F, -2.8244F, 0.1109F, 1.7319F));
		osso(p, "tentaculo_dir9", "tentaculo_dir10", CubeListBuilder.create(), PartPose.offset(-5.4894F, -2.689F, -16.5F));
		osso(p, "tentaculo_dir10", "tentaculo_dir10_r1", CubeListBuilder.create().texOffs(0, 21).addBox(-2.5F, 0.0F, -10.0F, 5.0F, 1.0F, 20.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-3.0309F, 0.6019F, -7.5533F, -3.0554F, 0.2788F, 1.0466F));
		osso(p, "tentaculo_dir10", "tentaculo_dir10_r2", CubeListBuilder.create().texOffs(50, 21).addBox(-2.5F, 0.0F, -10.0F, 5.0F, 1.0F, 20.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-2.1567F, 0.7117F, -7.8485F, 2.7355F, 0.1309F, -0.7576F));
		osso(p, "tentaculo_dir10", "tentaculo_dir10_r3", CubeListBuilder.create().texOffs(100, 21).addBox(-2.5F, 0.0F, -10.0F, 5.0F, 1.0F, 20.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-1.4586F, -0.8854F, -7.8382F, 2.7637F, -0.0942F, -1.4141F));
		osso(p, "tentaculo_dir10", "tentaculo_dir10_r4", CubeListBuilder.create().texOffs(150, 21).addBox(-2.5F, 0.0F, -10.0F, 5.0F, 1.0F, 20.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-1.6347F, -2.5924F, -7.5326F, 2.8427F, -0.2788F, -2.095F));
		osso(p, "tentaculo_dir10", "tentaculo_dir10_r5", CubeListBuilder.create().texOffs(200, 21).addBox(-2.5F, 0.0F, -10.0F, 5.0F, 1.0F, 20.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-2.5089F, -2.7022F, -7.2374F, -2.9482F, -0.1309F, 2.384F));
		osso(p, "tentaculo_dir10", "tentaculo_dir10_r6", CubeListBuilder.create().texOffs(250, 21).addBox(-2.5F, 0.0F, -10.0F, 5.0F, 1.0F, 20.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-3.207F, -1.1051F, -7.2478F, -2.8868F, 0.0942F, 1.7275F));
		osso(p, "lula", "manto", CubeListBuilder.create(), PartPose.offset(0.0F, 0.0F, -10.0F));
		osso(p, "manto", "manto_r1", CubeListBuilder.create().texOffs(280, 416).addBox(-4.5F, 0.0F, -5.5F, 9.0F, 1.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-18.552F, -3.8956F, -7.0F, 0.1003F, 0.0F, -1.3276F));
		osso(p, "manto", "manto_r2", CubeListBuilder.create().texOffs(320, 416).addBox(-4.5F, 0.0F, -5.5F, 9.0F, 1.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-14.8776F, -10.9153F, -7.0F, 0.0974F, 0.0F, -0.8566F));
		osso(p, "manto", "manto_r3", CubeListBuilder.create().texOffs(28, 416).addBox(-5.0F, 0.0F, -5.5F, 10.0F, 1.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-8.2564F, -15.7731F, -7.0F, 0.0941F, 0.0F, -0.4171F));
		osso(p, "manto", "manto_r4", CubeListBuilder.create().texOffs(70, 416).addBox(-5.0F, 0.0F, -5.5F, 10.0F, 1.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -17.5068F, -7.0F, 0.0927F, 0.0F, 0.0F));
		osso(p, "manto", "manto_r5", CubeListBuilder.create().texOffs(112, 416).addBox(-5.0F, 0.0F, -5.5F, 10.0F, 1.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(8.2564F, -15.7731F, -7.0F, 0.0941F, 0.0F, 0.4171F));
		osso(p, "manto", "manto_r6", CubeListBuilder.create().texOffs(360, 416).addBox(-4.5F, 0.0F, -5.5F, 9.0F, 1.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(14.8776F, -10.9153F, -7.0F, 0.0974F, 0.0F, 0.8566F));
		osso(p, "manto", "manto_r7", CubeListBuilder.create().texOffs(400, 416).addBox(-4.5F, 0.0F, -5.5F, 9.0F, 1.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(18.552F, -3.8956F, -7.0F, 0.1003F, 0.0F, 1.3276F));
		osso(p, "manto", "manto_r8", CubeListBuilder.create().texOffs(440, 416).addBox(-4.5F, 0.0F, -5.5F, 9.0F, 1.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(18.552F, 3.8956F, -7.0F, 0.1003F, 0.0F, 1.814F));
		osso(p, "manto", "manto_r9", CubeListBuilder.create().texOffs(480, 416).addBox(-4.5F, 0.0F, -5.5F, 9.0F, 1.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(14.8776F, 10.9153F, -7.0F, 0.0974F, 0.0F, 2.285F));
		osso(p, "manto", "manto_r10", CubeListBuilder.create().texOffs(154, 416).addBox(-5.0F, 0.0F, -5.5F, 10.0F, 1.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(8.2564F, 15.7731F, -7.0F, 0.0941F, 0.0F, 2.7245F));
		osso(p, "manto", "manto_r11", CubeListBuilder.create().texOffs(196, 416).addBox(-5.0F, 0.0F, -5.5F, 10.0F, 1.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 17.5068F, -7.0F, 0.0927F, 0.0F, 3.1416F));
		osso(p, "manto", "manto_r12", CubeListBuilder.create().texOffs(238, 416).addBox(-5.0F, 0.0F, -5.5F, 10.0F, 1.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-8.2564F, 15.7731F, -7.0F, 0.0941F, 0.0F, -2.7245F));
		osso(p, "manto", "manto_r13", CubeListBuilder.create().texOffs(520, 416).addBox(-4.5F, 0.0F, -5.5F, 9.0F, 1.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-14.8776F, 10.9153F, -7.0F, 0.0974F, 0.0F, -2.285F));
		osso(p, "manto", "manto_r14", CubeListBuilder.create().texOffs(560, 416).addBox(-4.5F, 0.0F, -5.5F, 9.0F, 1.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-18.552F, 3.8956F, -7.0F, 0.1003F, 0.0F, -1.814F));
		osso(p, "manto", "manto_r15", CubeListBuilder.create().texOffs(480, 253).addBox(-5.0F, 0.0F, -6.5F, 10.0F, 1.0F, 13.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-20.1196F, -4.2248F, 4.0F, 0.1809F, 0.0F, -1.3276F));
		osso(p, "manto", "manto_r16", CubeListBuilder.create().texOffs(0, 253).addBox(-5.5F, 0.0F, -6.5F, 11.0F, 1.0F, 13.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-16.1346F, -11.8376F, 4.0F, 0.1757F, 0.0F, -0.8566F));
		osso(p, "manto", "manto_r17", CubeListBuilder.create().texOffs(48, 253).addBox(-5.5F, 0.0F, -6.5F, 11.0F, 1.0F, 13.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-8.9541F, -17.1058F, 4.0F, 0.1699F, 0.0F, -0.4171F));
		osso(p, "manto", "manto_r18", CubeListBuilder.create().texOffs(96, 253).addBox(-5.5F, 0.0F, -6.5F, 11.0F, 1.0F, 13.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -18.986F, 4.0F, 0.1674F, 0.0F, 0.0F));
		osso(p, "manto", "manto_r19", CubeListBuilder.create().texOffs(144, 253).addBox(-5.5F, 0.0F, -6.5F, 11.0F, 1.0F, 13.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(8.9541F, -17.1058F, 4.0F, 0.1699F, 0.0F, 0.4171F));
		osso(p, "manto", "manto_r20", CubeListBuilder.create().texOffs(192, 253).addBox(-5.5F, 0.0F, -6.5F, 11.0F, 1.0F, 13.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(16.1346F, -11.8376F, 4.0F, 0.1757F, 0.0F, 0.8566F));
		osso(p, "manto", "manto_r21", CubeListBuilder.create().texOffs(526, 253).addBox(-5.0F, 0.0F, -6.5F, 10.0F, 1.0F, 13.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(20.1196F, -4.2248F, 4.0F, 0.1809F, 0.0F, 1.3276F));
		osso(p, "manto", "manto_r22", CubeListBuilder.create().texOffs(572, 253).addBox(-5.0F, 0.0F, -6.5F, 10.0F, 1.0F, 13.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(20.1196F, 4.2248F, 4.0F, 0.1809F, 0.0F, 1.814F));
		osso(p, "manto", "manto_r23", CubeListBuilder.create().texOffs(240, 253).addBox(-5.5F, 0.0F, -6.5F, 11.0F, 1.0F, 13.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(16.1346F, 11.8376F, 4.0F, 0.1757F, 0.0F, 2.285F));
		osso(p, "manto", "manto_r24", CubeListBuilder.create().texOffs(288, 253).addBox(-5.5F, 0.0F, -6.5F, 11.0F, 1.0F, 13.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(8.9541F, 17.1058F, 4.0F, 0.1699F, 0.0F, 2.7245F));
		osso(p, "manto", "manto_r25", CubeListBuilder.create().texOffs(336, 253).addBox(-5.5F, 0.0F, -6.5F, 11.0F, 1.0F, 13.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 18.986F, 4.0F, 0.1674F, 0.0F, 3.1416F));
		osso(p, "manto", "manto_r26", CubeListBuilder.create().texOffs(384, 253).addBox(-5.5F, 0.0F, -6.5F, 11.0F, 1.0F, 13.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-8.9541F, 17.1058F, 4.0F, 0.1699F, 0.0F, -2.7245F));
		osso(p, "manto", "manto_r27", CubeListBuilder.create().texOffs(432, 253).addBox(-5.5F, 0.0F, -6.5F, 11.0F, 1.0F, 13.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-16.1346F, 11.8376F, 4.0F, 0.1757F, 0.0F, -2.285F));
		osso(p, "manto", "manto_r28", CubeListBuilder.create().texOffs(618, 253).addBox(-5.0F, 0.0F, -6.5F, 10.0F, 1.0F, 13.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-20.1196F, 4.2248F, 4.0F, 0.1809F, 0.0F, -1.814F));
		osso(p, "manto", "manto_r29", CubeListBuilder.create().texOffs(832, 160).addBox(-5.0F, 0.0F, -7.5F, 10.0F, 1.0F, 15.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-21.4005F, -4.4938F, 17.0F, 0.0301F, 0.0F, -1.3276F));
		osso(p, "manto", "manto_r30", CubeListBuilder.create().texOffs(776, 143).addBox(-5.5F, 0.0F, -7.5F, 11.0F, 1.0F, 15.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-17.1619F, -12.5912F, 17.0F, 0.0292F, 0.0F, -0.8566F));
	}

	private static void parte25(Map<String, PartDefinition> p) {
		osso(p, "manto", "manto_r31", CubeListBuilder.create().texOffs(828, 143).addBox(-5.5F, 0.0F, -7.5F, 11.0F, 1.0F, 15.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-9.5241F, -18.1949F, 17.0F, 0.0282F, 0.0F, -0.4171F));
		osso(p, "manto", "manto_r32", CubeListBuilder.create().texOffs(880, 143).addBox(-5.5F, 0.0F, -7.5F, 11.0F, 1.0F, 15.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -20.1948F, 17.0F, 0.0278F, 0.0F, 0.0F));
		osso(p, "manto", "manto_r33", CubeListBuilder.create().texOffs(932, 143).addBox(-5.5F, 0.0F, -7.5F, 11.0F, 1.0F, 15.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(9.5241F, -18.1949F, 17.0F, 0.0282F, 0.0F, 0.4171F));
		osso(p, "manto", "manto_r34", CubeListBuilder.create().texOffs(0, 160).addBox(-5.5F, 0.0F, -7.5F, 11.0F, 1.0F, 15.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(17.1619F, -12.5912F, 17.0F, 0.0292F, 0.0F, 0.8566F));
		osso(p, "manto", "manto_r35", CubeListBuilder.create().texOffs(882, 160).addBox(-5.0F, 0.0F, -7.5F, 10.0F, 1.0F, 15.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(21.4005F, -4.4938F, 17.0F, 0.0301F, 0.0F, 1.3276F));
		osso(p, "manto", "manto_r36", CubeListBuilder.create().texOffs(932, 160).addBox(-5.0F, 0.0F, -7.5F, 10.0F, 1.0F, 15.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(21.4005F, 4.4938F, 17.0F, 0.0301F, 0.0F, 1.814F));
		osso(p, "manto", "manto_r37", CubeListBuilder.create().texOffs(52, 160).addBox(-5.5F, 0.0F, -7.5F, 11.0F, 1.0F, 15.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(17.1619F, 12.5912F, 17.0F, 0.0292F, 0.0F, 2.285F));
		osso(p, "manto", "manto_r38", CubeListBuilder.create().texOffs(104, 160).addBox(-5.5F, 0.0F, -7.5F, 11.0F, 1.0F, 15.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(9.5241F, 18.1949F, 17.0F, 0.0282F, 0.0F, 2.7245F));
		osso(p, "manto", "manto_r39", CubeListBuilder.create().texOffs(156, 160).addBox(-5.5F, 0.0F, -7.5F, 11.0F, 1.0F, 15.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 20.1948F, 17.0F, 0.0278F, 0.0F, 3.1416F));
		osso(p, "manto", "manto_r40", CubeListBuilder.create().texOffs(208, 160).addBox(-5.5F, 0.0F, -7.5F, 11.0F, 1.0F, 15.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-9.5241F, 18.1949F, 17.0F, 0.0282F, 0.0F, -2.7245F));
		osso(p, "manto", "manto_r41", CubeListBuilder.create().texOffs(260, 160).addBox(-5.5F, 0.0F, -7.5F, 11.0F, 1.0F, 15.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-17.1619F, 12.5912F, 17.0F, 0.0292F, 0.0F, -2.285F));
		osso(p, "manto", "manto_r42", CubeListBuilder.create().texOffs(0, 176).addBox(-5.0F, 0.0F, -7.5F, 10.0F, 1.0F, 15.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-21.4005F, 4.4938F, 17.0F, 0.0301F, 0.0F, -1.814F));
		osso(p, "manto", "manto_r43", CubeListBuilder.create().texOffs(50, 176).addBox(-5.0F, 0.0F, -7.5F, 10.0F, 1.0F, 15.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-20.7085F, -4.3484F, 31.0F, -0.1303F, 0.0F, -1.3276F));
		osso(p, "manto", "manto_r44", CubeListBuilder.create().texOffs(312, 160).addBox(-5.5F, 0.0F, -7.5F, 11.0F, 1.0F, 15.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-16.6069F, -12.1841F, 31.0F, -0.1265F, 0.0F, -0.8566F));
		osso(p, "manto", "manto_r45", CubeListBuilder.create().texOffs(364, 160).addBox(-5.5F, 0.0F, -7.5F, 11.0F, 1.0F, 15.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-9.2161F, -17.6065F, 31.0F, -0.1223F, 0.0F, -0.4171F));
		osso(p, "manto", "manto_r46", CubeListBuilder.create().texOffs(416, 160).addBox(-5.5F, 0.0F, -7.5F, 11.0F, 1.0F, 15.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -19.5418F, 31.0F, -0.1205F, 0.0F, 0.0F));
		osso(p, "manto", "manto_r47", CubeListBuilder.create().texOffs(468, 160).addBox(-5.5F, 0.0F, -7.5F, 11.0F, 1.0F, 15.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(9.2161F, -17.6065F, 31.0F, -0.1223F, 0.0F, 0.4171F));
		osso(p, "manto", "manto_r48", CubeListBuilder.create().texOffs(520, 160).addBox(-5.5F, 0.0F, -7.5F, 11.0F, 1.0F, 15.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(16.6069F, -12.1841F, 31.0F, -0.1265F, 0.0F, 0.8566F));
		osso(p, "manto", "manto_r49", CubeListBuilder.create().texOffs(100, 176).addBox(-5.0F, 0.0F, -7.5F, 10.0F, 1.0F, 15.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(20.7085F, -4.3484F, 31.0F, -0.1303F, 0.0F, 1.3276F));
		osso(p, "manto", "manto_r50", CubeListBuilder.create().texOffs(150, 176).addBox(-5.0F, 0.0F, -7.5F, 10.0F, 1.0F, 15.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(20.7085F, 4.3484F, 31.0F, -0.1303F, 0.0F, 1.814F));
		osso(p, "manto", "manto_r51", CubeListBuilder.create().texOffs(572, 160).addBox(-5.5F, 0.0F, -7.5F, 11.0F, 1.0F, 15.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(16.6069F, 12.1841F, 31.0F, -0.1265F, 0.0F, 2.285F));
		osso(p, "manto", "manto_r52", CubeListBuilder.create().texOffs(624, 160).addBox(-5.5F, 0.0F, -7.5F, 11.0F, 1.0F, 15.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(9.2161F, 17.6065F, 31.0F, -0.1223F, 0.0F, 2.7245F));
		osso(p, "manto", "manto_r53", CubeListBuilder.create().texOffs(676, 160).addBox(-5.5F, 0.0F, -7.5F, 11.0F, 1.0F, 15.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 19.5418F, 31.0F, -0.1205F, 0.0F, 3.1416F));
		osso(p, "manto", "manto_r54", CubeListBuilder.create().texOffs(728, 160).addBox(-5.5F, 0.0F, -7.5F, 11.0F, 1.0F, 15.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-9.2161F, 17.6065F, 31.0F, -0.1223F, 0.0F, -2.7245F));
		osso(p, "manto", "manto_r55", CubeListBuilder.create().texOffs(780, 160).addBox(-5.5F, 0.0F, -7.5F, 11.0F, 1.0F, 15.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-16.6069F, 12.1841F, 31.0F, -0.1265F, 0.0F, -2.285F));
		osso(p, "manto", "manto_r56", CubeListBuilder.create().texOffs(200, 176).addBox(-5.0F, 0.0F, -7.5F, 10.0F, 1.0F, 15.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-20.7085F, 4.3484F, 31.0F, -0.1303F, 0.0F, -1.814F));
		osso(p, "manto", "manto_r57", CubeListBuilder.create().texOffs(250, 176).addBox(-5.0F, 0.0F, -7.5F, 10.0F, 1.0F, 15.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-18.9935F, -3.9883F, 45.0F, -0.1186F, 0.0F, -1.3276F));
		osso(p, "manto", "manto_r58", CubeListBuilder.create().texOffs(300, 176).addBox(-5.0F, 0.0F, -7.5F, 10.0F, 1.0F, 15.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-15.2316F, -11.175F, 45.0F, -0.1152F, 0.0F, -0.8566F));
		osso(p, "manto", "manto_r59", CubeListBuilder.create().texOffs(350, 176).addBox(-5.0F, 0.0F, -7.5F, 10.0F, 1.0F, 15.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-8.4529F, -16.1484F, 45.0F, -0.1113F, 0.0F, -0.4171F));
		osso(p, "manto", "manto_r60", CubeListBuilder.create().texOffs(400, 176).addBox(-5.0F, 0.0F, -7.5F, 10.0F, 1.0F, 15.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -17.9234F, 45.0F, -0.1097F, 0.0F, 0.0F));
		osso(p, "manto", "manto_r61", CubeListBuilder.create().texOffs(450, 176).addBox(-5.0F, 0.0F, -7.5F, 10.0F, 1.0F, 15.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(8.4529F, -16.1484F, 45.0F, -0.1113F, 0.0F, 0.4171F));
		osso(p, "manto", "manto_r62", CubeListBuilder.create().texOffs(500, 176).addBox(-5.0F, 0.0F, -7.5F, 10.0F, 1.0F, 15.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(15.2316F, -11.175F, 45.0F, -0.1152F, 0.0F, 0.8566F));
		osso(p, "manto", "manto_r63", CubeListBuilder.create().texOffs(550, 176).addBox(-5.0F, 0.0F, -7.5F, 10.0F, 1.0F, 15.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(18.9935F, -3.9883F, 45.0F, -0.1186F, 0.0F, 1.3276F));
		osso(p, "manto", "manto_r64", CubeListBuilder.create().texOffs(600, 176).addBox(-5.0F, 0.0F, -7.5F, 10.0F, 1.0F, 15.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(18.9935F, 3.9883F, 45.0F, -0.1186F, 0.0F, 1.814F));
		osso(p, "manto", "manto_r65", CubeListBuilder.create().texOffs(650, 176).addBox(-5.0F, 0.0F, -7.5F, 10.0F, 1.0F, 15.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(15.2316F, 11.175F, 45.0F, -0.1152F, 0.0F, 2.285F));
		osso(p, "manto", "manto_r66", CubeListBuilder.create().texOffs(700, 176).addBox(-5.0F, 0.0F, -7.5F, 10.0F, 1.0F, 15.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(8.4529F, 16.1484F, 45.0F, -0.1113F, 0.0F, 2.7245F));
		osso(p, "manto", "manto_r67", CubeListBuilder.create().texOffs(750, 176).addBox(-5.0F, 0.0F, -7.5F, 10.0F, 1.0F, 15.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 17.9234F, 45.0F, -0.1097F, 0.0F, 3.1416F));
		osso(p, "manto", "manto_r68", CubeListBuilder.create().texOffs(800, 176).addBox(-5.0F, 0.0F, -7.5F, 10.0F, 1.0F, 15.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-8.4529F, 16.1484F, 45.0F, -0.1113F, 0.0F, -2.7245F));
		osso(p, "manto", "manto_r69", CubeListBuilder.create().texOffs(850, 176).addBox(-5.0F, 0.0F, -7.5F, 10.0F, 1.0F, 15.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-15.2316F, 11.175F, 45.0F, -0.1152F, 0.0F, -2.285F));
		osso(p, "manto", "manto_r70", CubeListBuilder.create().texOffs(900, 176).addBox(-5.0F, 0.0F, -7.5F, 10.0F, 1.0F, 15.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-18.9935F, 3.9883F, 45.0F, -0.1186F, 0.0F, -1.814F));
	}

	private static void parte26(Map<String, PartDefinition> p) {
		osso(p, "manto", "manto_r71", CubeListBuilder.create().texOffs(60, 495).addBox(-4.5F, 0.0F, -3.5F, 9.0F, 1.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-16.2533F, -3.4129F, -9.5F, -0.6355F, 0.0F, -1.3276F));
		osso(p, "manto", "manto_r72", CubeListBuilder.create().texOffs(92, 495).addBox(-4.5F, 0.0F, -3.5F, 9.0F, 1.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-13.0341F, -9.5628F, -9.5F, -0.6215F, 0.0F, -0.8566F));
		osso(p, "manto", "manto_r73", CubeListBuilder.create().texOffs(124, 495).addBox(-4.5F, 0.0F, -3.5F, 9.0F, 1.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-7.2334F, -13.8187F, -9.5F, -0.6052F, 0.0F, -0.4171F));
		osso(p, "manto", "manto_r74", CubeListBuilder.create().texOffs(156, 495).addBox(-4.5F, 0.0F, -3.5F, 9.0F, 1.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -15.3376F, -9.5F, -0.5983F, 0.0F, 0.0F));
		osso(p, "manto", "manto_r75", CubeListBuilder.create().texOffs(188, 495).addBox(-4.5F, 0.0F, -3.5F, 9.0F, 1.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(7.2334F, -13.8187F, -9.5F, -0.6052F, 0.0F, 0.4171F));
		osso(p, "manto", "manto_r76", CubeListBuilder.create().texOffs(220, 495).addBox(-4.5F, 0.0F, -3.5F, 9.0F, 1.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(13.0341F, -9.5628F, -9.5F, -0.6215F, 0.0F, 0.8566F));
		osso(p, "manto", "manto_r77", CubeListBuilder.create().texOffs(252, 495).addBox(-4.5F, 0.0F, -3.5F, 9.0F, 1.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(16.2533F, -3.4129F, -9.5F, -0.6355F, 0.0F, 1.3276F));
		osso(p, "manto", "manto_r78", CubeListBuilder.create().texOffs(284, 495).addBox(-4.5F, 0.0F, -3.5F, 9.0F, 1.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(16.2533F, 3.4129F, -9.5F, -0.6355F, 0.0F, 1.814F));
		osso(p, "manto", "manto_r79", CubeListBuilder.create().texOffs(316, 495).addBox(-4.5F, 0.0F, -3.5F, 9.0F, 1.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(13.0341F, 9.5628F, -9.5F, -0.6215F, 0.0F, 2.285F));
		osso(p, "manto", "manto_r80", CubeListBuilder.create().texOffs(348, 495).addBox(-4.5F, 0.0F, -3.5F, 9.0F, 1.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(7.2334F, 13.8187F, -9.5F, -0.6052F, 0.0F, 2.7245F));
		osso(p, "manto", "manto_r81", CubeListBuilder.create().texOffs(380, 495).addBox(-4.5F, 0.0F, -3.5F, 9.0F, 1.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 15.3376F, -9.5F, -0.5983F, 0.0F, 3.1416F));
		osso(p, "manto", "manto_r82", CubeListBuilder.create().texOffs(412, 495).addBox(-4.5F, 0.0F, -3.5F, 9.0F, 1.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-7.2334F, 13.8187F, -9.5F, -0.6052F, 0.0F, -2.7245F));
		osso(p, "manto", "manto_r83", CubeListBuilder.create().texOffs(444, 495).addBox(-4.5F, 0.0F, -3.5F, 9.0F, 1.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-13.0341F, 9.5628F, -9.5F, -0.6215F, 0.0F, -2.285F));
		osso(p, "manto", "manto_r84", CubeListBuilder.create().texOffs(476, 495).addBox(-4.5F, 0.0F, -3.5F, 9.0F, 1.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-16.2533F, 3.4129F, -9.5F, -0.6355F, 0.0F, -1.814F));
		osso(p, "manto", "manto2", CubeListBuilder.create(), PartPose.offset(0.0F, 0.0F, 52.0F));
		osso(p, "manto2", "manto2_r1", CubeListBuilder.create().texOffs(960, 124).addBox(-4.5F, 0.0F, -8.0F, 9.0F, 1.0F, 16.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-17.4227F, -3.6585F, 4.5F, -0.095F, 0.0F, -1.3276F));
		osso(p, "manto2", "manto2_r2", CubeListBuilder.create().texOffs(0, 143).addBox(-4.5F, 0.0F, -8.0F, 9.0F, 1.0F, 16.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-13.9719F, -10.2508F, 4.5F, -0.0923F, 0.0F, -0.8566F));
		osso(p, "manto2", "manto2_r3", CubeListBuilder.create().texOffs(50, 143).addBox(-4.5F, 0.0F, -8.0F, 9.0F, 1.0F, 16.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-7.7538F, -14.8129F, 4.5F, -0.0891F, 0.0F, -0.4171F));
		osso(p, "manto2", "manto2_r4", CubeListBuilder.create().texOffs(100, 143).addBox(-4.5F, 0.0F, -8.0F, 9.0F, 1.0F, 16.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -16.4411F, 4.5F, -0.0879F, 0.0F, 0.0F));
		osso(p, "manto2", "manto2_r5", CubeListBuilder.create().texOffs(150, 143).addBox(-4.5F, 0.0F, -8.0F, 9.0F, 1.0F, 16.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(7.7538F, -14.8129F, 4.5F, -0.0891F, 0.0F, 0.4171F));
		osso(p, "manto2", "manto2_r6", CubeListBuilder.create().texOffs(200, 143).addBox(-4.5F, 0.0F, -8.0F, 9.0F, 1.0F, 16.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(13.9719F, -10.2508F, 4.5F, -0.0923F, 0.0F, 0.8566F));
		osso(p, "manto2", "manto2_r7", CubeListBuilder.create().texOffs(250, 143).addBox(-4.5F, 0.0F, -8.0F, 9.0F, 1.0F, 16.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(17.4227F, -3.6585F, 4.5F, -0.095F, 0.0F, 1.3276F));
		osso(p, "manto2", "manto2_r8", CubeListBuilder.create().texOffs(300, 143).addBox(-4.5F, 0.0F, -8.0F, 9.0F, 1.0F, 16.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(17.4227F, 3.6585F, 4.5F, -0.095F, 0.0F, 1.814F));
		osso(p, "manto2", "manto2_r9", CubeListBuilder.create().texOffs(350, 143).addBox(-4.5F, 0.0F, -8.0F, 9.0F, 1.0F, 16.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(13.9719F, 10.2508F, 4.5F, -0.0923F, 0.0F, 2.285F));
		osso(p, "manto2", "manto2_r10", CubeListBuilder.create().texOffs(400, 143).addBox(-4.5F, 0.0F, -8.0F, 9.0F, 1.0F, 16.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(7.7538F, 14.8129F, 4.5F, -0.0891F, 0.0F, 2.7245F));
		osso(p, "manto2", "manto2_r11", CubeListBuilder.create().texOffs(450, 143).addBox(-4.5F, 0.0F, -8.0F, 9.0F, 1.0F, 16.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 16.4411F, 4.5F, -0.0879F, 0.0F, 3.1416F));
		osso(p, "manto2", "manto2_r12", CubeListBuilder.create().texOffs(500, 143).addBox(-4.5F, 0.0F, -8.0F, 9.0F, 1.0F, 16.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-7.7538F, 14.8129F, 4.5F, -0.0891F, 0.0F, -2.7245F));
		osso(p, "manto2", "manto2_r13", CubeListBuilder.create().texOffs(550, 143).addBox(-4.5F, 0.0F, -8.0F, 9.0F, 1.0F, 16.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-13.9719F, 10.2508F, 4.5F, -0.0923F, 0.0F, -2.285F));
		osso(p, "manto2", "manto2_r14", CubeListBuilder.create().texOffs(600, 143).addBox(-4.5F, 0.0F, -8.0F, 9.0F, 1.0F, 16.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-17.4227F, 3.6585F, 4.5F, -0.095F, 0.0F, -1.814F));
		osso(p, "manto2", "manto2_r15", CubeListBuilder.create().texOffs(108, 124).addBox(-4.0F, 0.0F, -9.0F, 8.0F, 1.0F, 18.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-13.782F, -2.894F, 20.0F, -0.3591F, 0.0F, -1.3276F));
		osso(p, "manto2", "manto2_r16", CubeListBuilder.create().texOffs(572, 104).addBox(-4.5F, 0.0F, -9.0F, 9.0F, 1.0F, 18.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-11.0523F, -8.1088F, 20.0F, -0.3494F, 0.0F, -0.8566F));
		osso(p, "manto2", "manto2_r17", CubeListBuilder.create().texOffs(626, 104).addBox(-4.5F, 0.0F, -9.0F, 9.0F, 1.0F, 18.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-6.1336F, -11.7176F, 20.0F, -0.3384F, 0.0F, -0.4171F));
		osso(p, "manto2", "manto2_r18", CubeListBuilder.create().texOffs(680, 104).addBox(-4.5F, 0.0F, -9.0F, 9.0F, 1.0F, 18.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -13.0055F, 20.0F, -0.3339F, 0.0F, 0.0F));
		osso(p, "manto2", "manto2_r19", CubeListBuilder.create().texOffs(734, 104).addBox(-4.5F, 0.0F, -9.0F, 9.0F, 1.0F, 18.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(6.1336F, -11.7176F, 20.0F, -0.3384F, 0.0F, 0.4171F));
		osso(p, "manto2", "manto2_r20", CubeListBuilder.create().texOffs(788, 104).addBox(-4.5F, 0.0F, -9.0F, 9.0F, 1.0F, 18.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(11.0523F, -8.1088F, 20.0F, -0.3494F, 0.0F, 0.8566F));
		osso(p, "manto2", "manto2_r21", CubeListBuilder.create().texOffs(160, 124).addBox(-4.0F, 0.0F, -9.0F, 8.0F, 1.0F, 18.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(13.782F, -2.894F, 20.0F, -0.3591F, 0.0F, 1.3276F));
		osso(p, "manto2", "manto2_r22", CubeListBuilder.create().texOffs(212, 124).addBox(-4.0F, 0.0F, -9.0F, 8.0F, 1.0F, 18.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(13.782F, 2.894F, 20.0F, -0.3591F, 0.0F, 1.814F));
		osso(p, "manto2", "manto2_r23", CubeListBuilder.create().texOffs(842, 104).addBox(-4.5F, 0.0F, -9.0F, 9.0F, 1.0F, 18.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(11.0523F, 8.1088F, 20.0F, -0.3494F, 0.0F, 2.285F));
		osso(p, "manto2", "manto2_r24", CubeListBuilder.create().texOffs(896, 104).addBox(-4.5F, 0.0F, -9.0F, 9.0F, 1.0F, 18.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(6.1336F, 11.7176F, 20.0F, -0.3384F, 0.0F, 2.7245F));
		osso(p, "manto2", "manto2_r25", CubeListBuilder.create().texOffs(950, 104).addBox(-4.5F, 0.0F, -9.0F, 9.0F, 1.0F, 18.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 13.0055F, 20.0F, -0.3339F, 0.0F, -3.1416F));
	}

	private static void parte27(Map<String, PartDefinition> p) {
		osso(p, "manto2", "manto2_r26", CubeListBuilder.create().texOffs(0, 124).addBox(-4.5F, 0.0F, -9.0F, 9.0F, 1.0F, 18.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-6.1336F, 11.7176F, 20.0F, -0.3384F, 0.0F, -2.7245F));
		osso(p, "manto2", "manto2_r27", CubeListBuilder.create().texOffs(54, 124).addBox(-4.5F, 0.0F, -9.0F, 9.0F, 1.0F, 18.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-11.0523F, 8.1088F, 20.0F, -0.3494F, 0.0F, -2.285F));
		osso(p, "manto2", "manto2_r28", CubeListBuilder.create().texOffs(264, 124).addBox(-4.0F, 0.0F, -9.0F, 8.0F, 1.0F, 18.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-13.782F, 2.894F, 20.0F, -0.3591F, 0.0F, -1.814F));
		osso(p, "manto2", "manto2_r29", CubeListBuilder.create().texOffs(316, 124).addBox(-3.0F, 0.0F, -8.5F, 6.0F, 1.0F, 17.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-9.1861F, -1.9289F, 36.0F, -0.2082F, 0.0F, -1.3276F));
		osso(p, "manto2", "manto2_r30", CubeListBuilder.create().texOffs(362, 124).addBox(-3.0F, 0.0F, -8.5F, 6.0F, 1.0F, 17.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-7.3667F, -5.4047F, 36.0F, -0.2023F, 0.0F, -0.8566F));
		osso(p, "manto2", "manto2_r31", CubeListBuilder.create().texOffs(408, 124).addBox(-3.0F, 0.0F, -8.5F, 6.0F, 1.0F, 17.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-4.0882F, -7.8101F, 36.0F, -0.1956F, 0.0F, -0.4171F));
		osso(p, "manto2", "manto2_r32", CubeListBuilder.create().texOffs(454, 124).addBox(-3.0F, 0.0F, -8.5F, 6.0F, 1.0F, 17.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -8.6685F, 36.0F, -0.1928F, 0.0F, 0.0F));
		osso(p, "manto2", "manto2_r33", CubeListBuilder.create().texOffs(500, 124).addBox(-3.0F, 0.0F, -8.5F, 6.0F, 1.0F, 17.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(4.0882F, -7.8101F, 36.0F, -0.1956F, 0.0F, 0.4171F));
		osso(p, "manto2", "manto2_r34", CubeListBuilder.create().texOffs(546, 124).addBox(-3.0F, 0.0F, -8.5F, 6.0F, 1.0F, 17.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(7.3667F, -5.4047F, 36.0F, -0.2023F, 0.0F, 0.8566F));
		osso(p, "manto2", "manto2_r35", CubeListBuilder.create().texOffs(592, 124).addBox(-3.0F, 0.0F, -8.5F, 6.0F, 1.0F, 17.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(9.1861F, -1.9289F, 36.0F, -0.2082F, 0.0F, 1.3276F));
		osso(p, "manto2", "manto2_r36", CubeListBuilder.create().texOffs(638, 124).addBox(-3.0F, 0.0F, -8.5F, 6.0F, 1.0F, 17.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(9.1861F, 1.9289F, 36.0F, -0.2082F, 0.0F, 1.814F));
		osso(p, "manto2", "manto2_r37", CubeListBuilder.create().texOffs(684, 124).addBox(-3.0F, 0.0F, -8.5F, 6.0F, 1.0F, 17.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(7.3667F, 5.4047F, 36.0F, -0.2023F, 0.0F, 2.285F));
		osso(p, "manto2", "manto2_r38", CubeListBuilder.create().texOffs(730, 124).addBox(-3.0F, 0.0F, -8.5F, 6.0F, 1.0F, 17.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(4.0882F, 7.8101F, 36.0F, -0.1956F, 0.0F, 2.7245F));
		osso(p, "manto2", "manto2_r39", CubeListBuilder.create().texOffs(776, 124).addBox(-3.0F, 0.0F, -8.5F, 6.0F, 1.0F, 17.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 8.6685F, 36.0F, -0.1928F, 0.0F, -3.1416F));
		osso(p, "manto2", "manto2_r40", CubeListBuilder.create().texOffs(822, 124).addBox(-3.0F, 0.0F, -8.5F, 6.0F, 1.0F, 17.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-4.0882F, 7.8101F, 36.0F, -0.1956F, 0.0F, -2.7245F));
		osso(p, "manto2", "manto2_r41", CubeListBuilder.create().texOffs(868, 124).addBox(-3.0F, 0.0F, -8.5F, 6.0F, 1.0F, 17.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-7.3667F, 5.4047F, 36.0F, -0.2023F, 0.0F, -2.285F));
		osso(p, "manto2", "manto2_r42", CubeListBuilder.create().texOffs(914, 124).addBox(-3.0F, 0.0F, -8.5F, 6.0F, 1.0F, 17.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-9.1861F, 1.9289F, 36.0F, -0.2082F, 0.0F, -1.814F));
		osso(p, "manto2", "manto2_r43", CubeListBuilder.create().texOffs(144, 281).addBox(-2.0F, 0.0F, -6.5F, 4.0F, 1.0F, 13.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-4.9256F, -1.0343F, 49.5F, -0.4505F, 0.0F, -1.3276F));
		osso(p, "manto2", "manto2_r44", CubeListBuilder.create().texOffs(930, 253).addBox(-2.5F, 0.0F, -6.5F, 5.0F, 1.0F, 13.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-3.9501F, -2.8981F, 49.5F, -0.439F, 0.0F, -0.8566F));
		osso(p, "manto2", "manto2_r45", CubeListBuilder.create().texOffs(966, 253).addBox(-2.5F, 0.0F, -6.5F, 5.0F, 1.0F, 13.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.1921F, -4.1878F, 49.5F, -0.4258F, 0.0F, -0.4171F));
		osso(p, "manto2", "manto2_r46", CubeListBuilder.create().texOffs(178, 281).addBox(-2.0F, 0.0F, -6.5F, 4.0F, 1.0F, 13.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -4.6481F, 49.5F, -0.4203F, 0.0F, 0.0F));
		osso(p, "manto2", "manto2_r47", CubeListBuilder.create().texOffs(0, 267).addBox(-2.5F, 0.0F, -6.5F, 5.0F, 1.0F, 13.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.1921F, -4.1878F, 49.5F, -0.4258F, 0.0F, 0.4171F));
		osso(p, "manto2", "manto2_r48", CubeListBuilder.create().texOffs(36, 267).addBox(-2.5F, 0.0F, -6.5F, 5.0F, 1.0F, 13.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(3.9501F, -2.8981F, 49.5F, -0.439F, 0.0F, 0.8566F));
		osso(p, "manto2", "manto2_r49", CubeListBuilder.create().texOffs(212, 281).addBox(-2.0F, 0.0F, -6.5F, 4.0F, 1.0F, 13.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(4.9256F, -1.0343F, 49.5F, -0.4505F, 0.0F, 1.3276F));
		osso(p, "manto2", "manto2_r50", CubeListBuilder.create().texOffs(246, 281).addBox(-2.0F, 0.0F, -6.5F, 4.0F, 1.0F, 13.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(4.9256F, 1.0343F, 49.5F, -0.4505F, 0.0F, 1.814F));
		osso(p, "manto2", "manto2_r51", CubeListBuilder.create().texOffs(72, 267).addBox(-2.5F, 0.0F, -6.5F, 5.0F, 1.0F, 13.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(3.9501F, 2.8981F, 49.5F, -0.439F, 0.0F, 2.285F));
		osso(p, "manto2", "manto2_r52", CubeListBuilder.create().texOffs(108, 267).addBox(-2.5F, 0.0F, -6.5F, 5.0F, 1.0F, 13.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.1921F, 4.1878F, 49.5F, -0.4258F, 0.0F, 2.7245F));
		osso(p, "manto2", "manto2_r53", CubeListBuilder.create().texOffs(280, 281).addBox(-2.0F, 0.0F, -6.5F, 4.0F, 1.0F, 13.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 4.6481F, 49.5F, -0.4203F, 0.0F, -3.1416F));
		osso(p, "manto2", "manto2_r54", CubeListBuilder.create().texOffs(144, 267).addBox(-2.5F, 0.0F, -6.5F, 5.0F, 1.0F, 13.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.1921F, 4.1878F, 49.5F, -0.4258F, 0.0F, -2.7245F));
		osso(p, "manto2", "manto2_r55", CubeListBuilder.create().texOffs(180, 267).addBox(-2.5F, 0.0F, -6.5F, 5.0F, 1.0F, 13.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-3.9501F, 2.8981F, 49.5F, -0.439F, 0.0F, -2.285F));
		osso(p, "manto2", "manto2_r56", CubeListBuilder.create().texOffs(314, 281).addBox(-2.0F, 0.0F, -6.5F, 4.0F, 1.0F, 13.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-4.9256F, 1.0343F, 49.5F, -0.4505F, 0.0F, -1.814F));
		osso(p, "manto2", "manto2_r57", CubeListBuilder.create().texOffs(1004, 104).addBox(-1.0F, 0.0F, -4.0F, 2.0F, 1.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.5405F, -0.3235F, 58.5F, -0.2238F, 0.0F, -1.3276F));
		osso(p, "manto2", "manto2_r58", CubeListBuilder.create().texOffs(1002, 253).addBox(-1.0F, 0.0F, -4.0F, 2.0F, 1.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.2354F, -0.9064F, 58.5F, -0.2175F, 0.0F, -0.8566F));
		osso(p, "manto2", "manto2_r59", CubeListBuilder.create().texOffs(1004, 295).addBox(-1.0F, 0.0F, -4.0F, 2.0F, 1.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.6856F, -1.3097F, 58.5F, -0.2103F, 0.0F, -0.4171F));
		osso(p, "manto2", "manto2_r60", CubeListBuilder.create().texOffs(1000, 323).addBox(-1.0F, 0.0F, -4.0F, 2.0F, 1.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -1.4537F, 58.5F, -0.2073F, 0.0F, 0.0F));
		osso(p, "manto2", "manto2_r61", CubeListBuilder.create().texOffs(1004, 364).addBox(-1.0F, 0.0F, -4.0F, 2.0F, 1.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.6856F, -1.3097F, 58.5F, -0.2103F, 0.0F, 0.4171F));
		osso(p, "manto2", "manto2_r62", CubeListBuilder.create().texOffs(1000, 416).addBox(-1.0F, 0.0F, -4.0F, 2.0F, 1.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.2354F, -0.9064F, 58.5F, -0.2175F, 0.0F, 0.8566F));
		osso(p, "manto2", "manto2_r63", CubeListBuilder.create().texOffs(1000, 429).addBox(-1.0F, 0.0F, -4.0F, 2.0F, 1.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.5405F, -0.3235F, 58.5F, -0.2238F, 0.0F, 1.3276F));
		osso(p, "manto2", "manto2_r64", CubeListBuilder.create().texOffs(930, 486).addBox(-1.0F, 0.0F, -4.0F, 2.0F, 1.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.5405F, 0.3235F, 58.5F, -0.2238F, 0.0F, 1.814F));
		osso(p, "manto2", "manto2_r65", CubeListBuilder.create().texOffs(950, 486).addBox(-1.0F, 0.0F, -4.0F, 2.0F, 1.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.2354F, 0.9064F, 58.5F, -0.2175F, 0.0F, 2.285F));
	}

	private static void parte28(Map<String, PartDefinition> p) {
		osso(p, "manto2", "manto2_r66", CubeListBuilder.create().texOffs(970, 486).addBox(-1.0F, 0.0F, -4.0F, 2.0F, 1.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.6856F, 1.3097F, 58.5F, -0.2103F, 0.0F, 2.7245F));
		osso(p, "manto2", "manto2_r67", CubeListBuilder.create().texOffs(990, 486).addBox(-1.0F, 0.0F, -4.0F, 2.0F, 1.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 1.4537F, 58.5F, -0.2073F, 0.0F, -3.1416F));
		osso(p, "manto2", "manto2_r68", CubeListBuilder.create().texOffs(0, 495).addBox(-1.0F, 0.0F, -4.0F, 2.0F, 1.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.6856F, 1.3097F, 58.5F, -0.2103F, 0.0F, -2.7245F));
		osso(p, "manto2", "manto2_r69", CubeListBuilder.create().texOffs(20, 495).addBox(-1.0F, 0.0F, -4.0F, 2.0F, 1.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.2354F, 0.9064F, 58.5F, -0.2175F, 0.0F, -2.285F));
		osso(p, "manto2", "manto2_r70", CubeListBuilder.create().texOffs(40, 495).addBox(-1.0F, 0.0F, -4.0F, 2.0F, 1.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.5405F, 0.3235F, 58.5F, -0.2238F, 0.0F, -1.814F));
		osso(p, "manto2", "nadadeira_esq1", CubeListBuilder.create(), PartPose.offset(-5.0F, 0.0F, 28.0F));
		osso(p, "nadadeira_esq1", "nadadeira_esq1_r1", CubeListBuilder.create().texOffs(824, 351).addBox(-4.5F, 0.0F, -6.0F, 9.0F, 1.0F, 12.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-3.52F, -0.8901F, -25.6578F, 1.5887F, -1.2817F, -1.5708F));
		osso(p, "nadadeira_esq1", "nadadeira_esq1_r2", CubeListBuilder.create().texOffs(946, 337).addBox(-10.0F, 0.0F, -6.0F, 20.0F, 1.0F, 12.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-3.52F, -2.0769F, -13.6859F, 1.5359F, -1.5378F, -1.5708F));
		osso(p, "nadadeira_esq1", "nadadeira_esq1_r3", CubeListBuilder.create().texOffs(746, 337).addBox(-19.0F, 0.0F, -6.0F, 38.0F, 1.0F, 12.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-3.52F, -1.2343F, 13.2509F, -1.6025F, -1.5074F, 1.5708F));
		osso(p, "nadadeira_esq1", "nadadeira_esq1_r4", CubeListBuilder.create().texOffs(846, 337).addBox(-19.0F, 0.0F, -6.0F, 38.0F, 1.0F, 12.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-3.52F, 1.1393F, 13.2509F, -1.6015F, 1.5022F, 1.5708F));
		osso(p, "nadadeira_esq1", "nadadeira_esq1_r5", CubeListBuilder.create().texOffs(200, 351).addBox(-10.0F, 0.0F, -6.0F, 20.0F, 1.0F, 12.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-3.52F, 2.0769F, -13.6859F, 1.5359F, 1.5378F, -1.5708F));
		osso(p, "nadadeira_esq1", "nadadeira_esq1_r6", CubeListBuilder.create().texOffs(866, 351).addBox(-4.5F, 0.0F, -6.0F, 9.0F, 1.0F, 12.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-3.52F, 0.8901F, -25.6578F, 1.5887F, 1.2817F, -1.5708F));
		osso(p, "nadadeira_esq1", "nadadeira_esq1_r7", CubeListBuilder.create().texOffs(648, 351).addBox(-5.0F, 0.0F, -6.0F, 10.0F, 1.0F, 12.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-14.56F, -0.6992F, -24.938F, 1.4924F, -1.3229F, -1.5708F));
		osso(p, "nadadeira_esq1", "nadadeira_esq1_r8", CubeListBuilder.create().texOffs(264, 351).addBox(-10.0F, 0.0F, -6.0F, 20.0F, 1.0F, 12.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-14.56F, -1.6314F, -13.8896F, 1.5267F, -1.5427F, -1.5708F));
		osso(p, "nadadeira_esq1", "nadadeira_esq1_r9", CubeListBuilder.create().texOffs(330, 337).addBox(-20.0F, 0.0F, -6.0F, 40.0F, 1.0F, 12.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-14.56F, -0.9695F, 10.9691F, -1.6105F, -1.5168F, 1.5708F));
		osso(p, "nadadeira_esq1", "nadadeira_esq1_r10", CubeListBuilder.create().texOffs(434, 337).addBox(-20.0F, 0.0F, -6.0F, 40.0F, 1.0F, 12.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-14.56F, 0.8949F, 10.9691F, -1.6098F, 1.5124F, 1.5708F));
		osso(p, "nadadeira_esq1", "nadadeira_esq1_r11", CubeListBuilder.create().texOffs(328, 351).addBox(-10.0F, 0.0F, -6.0F, 20.0F, 1.0F, 12.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-14.56F, 1.6314F, -13.8896F, 1.5267F, 1.5427F, -1.5708F));
		osso(p, "nadadeira_esq1", "nadadeira_esq1_r12", CubeListBuilder.create().texOffs(692, 351).addBox(-5.0F, 0.0F, -6.0F, 10.0F, 1.0F, 12.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-14.56F, 0.6992F, -24.938F, 1.4924F, 1.3229F, -1.5708F));
		osso(p, "nadadeira_esq1", "nadadeira_esq2", CubeListBuilder.create(), PartPose.offset(-20.0F, 0.0F, 0.0F));
		osso(p, "nadadeira_esq2", "nadadeira_esq2_r1", CubeListBuilder.create().texOffs(294, 465).addBox(-5.5F, 0.0F, -5.0F, 11.0F, 1.0F, 10.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-3.53F, -0.5337F, -21.4595F, 1.4226F, -1.3402F, -1.5708F));
		osso(p, "nadadeira_esq2", "nadadeira_esq2_r2", CubeListBuilder.create().texOffs(690, 453).addBox(-9.5F, 0.0F, -5.0F, 19.0F, 1.0F, 10.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-3.53F, -1.2453F, -12.3653F, 1.5188F, -1.5447F, -1.5708F));
		osso(p, "nadadeira_esq2", "nadadeira_esq2_r3", CubeListBuilder.create().texOffs(26, 453).addBox(-17.5F, 0.0F, -5.0F, 35.0F, 1.0F, 10.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-3.53F, -0.7401F, 8.0968F, -1.6162F, -1.5208F, 1.5708F));
		osso(p, "nadadeira_esq2", "nadadeira_esq2_r4", CubeListBuilder.create().texOffs(116, 453).addBox(-17.5F, 0.0F, -5.0F, 35.0F, 1.0F, 10.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-3.53F, 0.6832F, 8.0968F, -1.6157F, 1.5166F, 1.5708F));
		osso(p, "nadadeira_esq2", "nadadeira_esq2_r5", CubeListBuilder.create().texOffs(748, 453).addBox(-9.5F, 0.0F, -5.0F, 19.0F, 1.0F, 10.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-3.53F, 1.2453F, -12.3653F, 1.5188F, 1.5447F, -1.5708F));
		osso(p, "nadadeira_esq2", "nadadeira_esq2_r6", CubeListBuilder.create().texOffs(336, 465).addBox(-5.5F, 0.0F, -5.0F, 11.0F, 1.0F, 10.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-3.53F, 0.5337F, -21.4595F, 1.4226F, 1.3402F, -1.5708F));
		osso(p, "nadadeira_esq2", "nadadeira_esq2_r7", CubeListBuilder.create().texOffs(976, 453).addBox(-6.0F, 0.0F, -5.0F, 12.0F, 1.0F, 10.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-12.27F, -0.3556F, -15.2267F, 1.3577F, -1.3401F, -1.5708F));
		osso(p, "nadadeira_esq2", "nadadeira_esq2_r8", CubeListBuilder.create().texOffs(922, 453).addBox(-8.5F, 0.0F, -5.0F, 17.0F, 1.0F, 10.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-12.27F, -0.8297F, -9.171F, 1.5088F, -1.5447F, -1.5708F));
		osso(p, "nadadeira_esq2", "nadadeira_esq2_r9", CubeListBuilder.create().texOffs(386, 453).addBox(-14.0F, 0.0F, -5.0F, 28.0F, 1.0F, 10.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-12.27F, -0.4931F, 4.4542F, -1.6234F, -1.5207F, 1.5708F));
		osso(p, "nadadeira_esq2", "nadadeira_esq2_r10", CubeListBuilder.create().texOffs(462, 453).addBox(-14.0F, 0.0F, -5.0F, 28.0F, 1.0F, 10.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-12.27F, 0.4552F, 4.4542F, -1.623F, 1.5166F, 1.5708F));
		osso(p, "nadadeira_esq2", "nadadeira_esq2_r11", CubeListBuilder.create().texOffs(0, 465).addBox(-8.5F, 0.0F, -5.0F, 17.0F, 1.0F, 10.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-12.27F, 0.8297F, -9.171F, 1.5088F, 1.5447F, -1.5708F));
		osso(p, "nadadeira_esq2", "nadadeira_esq2_r12", CubeListBuilder.create().texOffs(162, 465).addBox(-6.0F, 0.0F, -5.0F, 12.0F, 1.0F, 10.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-12.27F, 0.3556F, -15.2267F, 1.3577F, 1.3401F, -1.5708F));
		osso(p, "nadadeira_esq2", "nadadeira_esq2_r13", CubeListBuilder.create().texOffs(814, 465).addBox(-5.5F, 0.0F, -4.5F, 11.0F, 1.0F, 9.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-20.32F, -0.1532F, -7.6459F, 1.3042F, -1.3346F, -1.5708F));
		osso(p, "nadadeira_esq2", "nadadeira_esq2_r14", CubeListBuilder.create().texOffs(608, 476).addBox(-6.0F, 0.0F, -4.0F, 12.0F, 1.0F, 8.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-20.32F, -0.3575F, -5.0996F, 1.4872F, -1.5441F, -1.5708F));
		osso(p, "nadadeira_esq2", "nadadeira_esq2_r15", CubeListBuilder.create().texOffs(408, 476).addBox(-8.5F, 0.0F, -4.0F, 17.0F, 1.0F, 8.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-20.32F, -0.2124F, 0.6298F, -1.6369F, -1.5195F, 1.5708F));
		osso(p, "nadadeira_esq2", "nadadeira_esq2_r16", CubeListBuilder.create().texOffs(458, 476).addBox(-8.5F, 0.0F, -4.0F, 17.0F, 1.0F, 8.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-20.32F, 0.1961F, 0.6298F, -1.6359F, 1.5152F, 1.5708F));
		osso(p, "nadadeira_esq2", "nadadeira_esq2_r17", CubeListBuilder.create().texOffs(648, 476).addBox(-6.0F, 0.0F, -4.0F, 12.0F, 1.0F, 8.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-20.32F, 0.3575F, -5.0996F, 1.4872F, 1.5441F, -1.5708F));
		osso(p, "nadadeira_esq2", "nadadeira_esq2_r18", CubeListBuilder.create().texOffs(854, 465).addBox(-5.5F, 0.0F, -4.5F, 11.0F, 1.0F, 9.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-20.32F, 0.1532F, -7.6459F, 1.3042F, 1.3346F, -1.5708F));
		osso(p, "manto2", "nadadeira_dir1", CubeListBuilder.create(), PartPose.offset(5.0F, 0.0F, 28.0F));
		osso(p, "nadadeira_dir1", "nadadeira_dir1_r1", CubeListBuilder.create().texOffs(908, 351).addBox(-4.5F, 0.0F, -6.0F, 9.0F, 1.0F, 12.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(3.52F, -0.8901F, -25.6578F, 1.5887F, 1.2817F, 1.5708F));
		osso(p, "nadadeira_dir1", "nadadeira_dir1_r2", CubeListBuilder.create().texOffs(392, 351).addBox(-10.0F, 0.0F, -6.0F, 20.0F, 1.0F, 12.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(3.52F, -2.0769F, -13.6859F, 1.5359F, 1.5378F, 1.5708F));
	}

	private static void parte29(Map<String, PartDefinition> p) {
		osso(p, "nadadeira_dir1", "nadadeira_dir1_r3", CubeListBuilder.create().texOffs(0, 351).addBox(-19.0F, 0.0F, -6.0F, 38.0F, 1.0F, 12.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(3.52F, -1.2343F, 13.2509F, -1.6025F, 1.5074F, -1.5708F));
		osso(p, "nadadeira_dir1", "nadadeira_dir1_r4", CubeListBuilder.create().texOffs(100, 351).addBox(-19.0F, 0.0F, -6.0F, 38.0F, 1.0F, 12.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(3.52F, 1.1393F, 13.2509F, -1.6015F, -1.5022F, -1.5708F));
		osso(p, "nadadeira_dir1", "nadadeira_dir1_r5", CubeListBuilder.create().texOffs(456, 351).addBox(-10.0F, 0.0F, -6.0F, 20.0F, 1.0F, 12.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(3.52F, 2.0769F, -13.6859F, 1.5359F, -1.5378F, 1.5708F));
		osso(p, "nadadeira_dir1", "nadadeira_dir1_r6", CubeListBuilder.create().texOffs(950, 351).addBox(-4.5F, 0.0F, -6.0F, 9.0F, 1.0F, 12.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(3.52F, 0.8901F, -25.6578F, 1.5887F, -1.2817F, 1.5708F));
		osso(p, "nadadeira_dir1", "nadadeira_dir1_r7", CubeListBuilder.create().texOffs(736, 351).addBox(-5.0F, 0.0F, -6.0F, 10.0F, 1.0F, 12.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(14.56F, -0.6992F, -24.938F, 1.4924F, 1.3229F, 1.5708F));
		osso(p, "nadadeira_dir1", "nadadeira_dir1_r8", CubeListBuilder.create().texOffs(520, 351).addBox(-10.0F, 0.0F, -6.0F, 20.0F, 1.0F, 12.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(14.56F, -1.6314F, -13.8896F, 1.5267F, 1.5427F, 1.5708F));
		osso(p, "nadadeira_dir1", "nadadeira_dir1_r9", CubeListBuilder.create().texOffs(538, 337).addBox(-20.0F, 0.0F, -6.0F, 40.0F, 1.0F, 12.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(14.56F, -0.9695F, 10.9691F, -1.6105F, 1.5168F, -1.5708F));
		osso(p, "nadadeira_dir1", "nadadeira_dir1_r10", CubeListBuilder.create().texOffs(642, 337).addBox(-20.0F, 0.0F, -6.0F, 40.0F, 1.0F, 12.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(14.56F, 0.8949F, 10.9691F, -1.6098F, -1.5124F, -1.5708F));
		osso(p, "nadadeira_dir1", "nadadeira_dir1_r11", CubeListBuilder.create().texOffs(584, 351).addBox(-10.0F, 0.0F, -6.0F, 20.0F, 1.0F, 12.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(14.56F, 1.6314F, -13.8896F, 1.5267F, -1.5427F, 1.5708F));
		osso(p, "nadadeira_dir1", "nadadeira_dir1_r12", CubeListBuilder.create().texOffs(780, 351).addBox(-5.0F, 0.0F, -6.0F, 10.0F, 1.0F, 12.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(14.56F, 0.6992F, -24.938F, 1.4924F, -1.3229F, 1.5708F));
		osso(p, "nadadeira_dir1", "nadadeira_dir2", CubeListBuilder.create(), PartPose.offset(20.0F, 0.0F, 0.0F));
		osso(p, "nadadeira_dir2", "nadadeira_dir2_r1", CubeListBuilder.create().texOffs(378, 465).addBox(-5.5F, 0.0F, -5.0F, 11.0F, 1.0F, 10.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(3.53F, -0.5337F, -21.4595F, 1.4226F, 1.3402F, 1.5708F));
		osso(p, "nadadeira_dir2", "nadadeira_dir2_r2", CubeListBuilder.create().texOffs(806, 453).addBox(-9.5F, 0.0F, -5.0F, 19.0F, 1.0F, 10.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(3.53F, -1.2453F, -12.3653F, 1.5188F, 1.5447F, 1.5708F));
		osso(p, "nadadeira_dir2", "nadadeira_dir2_r3", CubeListBuilder.create().texOffs(206, 453).addBox(-17.5F, 0.0F, -5.0F, 35.0F, 1.0F, 10.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(3.53F, -0.7401F, 8.0968F, -1.6162F, 1.5208F, -1.5708F));
		osso(p, "nadadeira_dir2", "nadadeira_dir2_r4", CubeListBuilder.create().texOffs(296, 453).addBox(-17.5F, 0.0F, -5.0F, 35.0F, 1.0F, 10.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(3.53F, 0.6832F, 8.0968F, -1.6157F, -1.5166F, -1.5708F));
		osso(p, "nadadeira_dir2", "nadadeira_dir2_r5", CubeListBuilder.create().texOffs(864, 453).addBox(-9.5F, 0.0F, -5.0F, 19.0F, 1.0F, 10.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(3.53F, 1.2453F, -12.3653F, 1.5188F, -1.5447F, 1.5708F));
		osso(p, "nadadeira_dir2", "nadadeira_dir2_r6", CubeListBuilder.create().texOffs(420, 465).addBox(-5.5F, 0.0F, -5.0F, 11.0F, 1.0F, 10.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(3.53F, 0.5337F, -21.4595F, 1.4226F, -1.3402F, 1.5708F));
		osso(p, "nadadeira_dir2", "nadadeira_dir2_r7", CubeListBuilder.create().texOffs(206, 465).addBox(-6.0F, 0.0F, -5.0F, 12.0F, 1.0F, 10.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(12.27F, -0.3556F, -15.2267F, 1.3577F, 1.3401F, 1.5708F));
		osso(p, "nadadeira_dir2", "nadadeira_dir2_r8", CubeListBuilder.create().texOffs(54, 465).addBox(-8.5F, 0.0F, -5.0F, 17.0F, 1.0F, 10.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(12.27F, -0.8297F, -9.171F, 1.5088F, 1.5447F, 1.5708F));
		osso(p, "nadadeira_dir2", "nadadeira_dir2_r9", CubeListBuilder.create().texOffs(538, 453).addBox(-14.0F, 0.0F, -5.0F, 28.0F, 1.0F, 10.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(12.27F, -0.4931F, 4.4542F, -1.6234F, 1.5207F, -1.5708F));
		osso(p, "nadadeira_dir2", "nadadeira_dir2_r10", CubeListBuilder.create().texOffs(614, 453).addBox(-14.0F, 0.0F, -5.0F, 28.0F, 1.0F, 10.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(12.27F, 0.4552F, 4.4542F, -1.623F, -1.5166F, -1.5708F));
		osso(p, "nadadeira_dir2", "nadadeira_dir2_r11", CubeListBuilder.create().texOffs(108, 465).addBox(-8.5F, 0.0F, -5.0F, 17.0F, 1.0F, 10.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(12.27F, 0.8297F, -9.171F, 1.5088F, -1.5447F, 1.5708F));
		osso(p, "nadadeira_dir2", "nadadeira_dir2_r12", CubeListBuilder.create().texOffs(250, 465).addBox(-6.0F, 0.0F, -5.0F, 12.0F, 1.0F, 10.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(12.27F, 0.3556F, -15.2267F, 1.3577F, -1.3401F, 1.5708F));
		osso(p, "nadadeira_dir2", "nadadeira_dir2_r13", CubeListBuilder.create().texOffs(894, 465).addBox(-5.5F, 0.0F, -4.5F, 11.0F, 1.0F, 9.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(20.32F, -0.1532F, -7.6459F, 1.3042F, 1.3346F, 1.5708F));
		osso(p, "nadadeira_dir2", "nadadeira_dir2_r14", CubeListBuilder.create().texOffs(688, 476).addBox(-6.0F, 0.0F, -4.0F, 12.0F, 1.0F, 8.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(20.32F, -0.3575F, -5.0996F, 1.4872F, 1.5441F, 1.5708F));
		osso(p, "nadadeira_dir2", "nadadeira_dir2_r15", CubeListBuilder.create().texOffs(508, 476).addBox(-8.5F, 0.0F, -4.0F, 17.0F, 1.0F, 8.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(20.32F, -0.2124F, 0.6298F, -1.6369F, 1.5195F, -1.5708F));
		osso(p, "nadadeira_dir2", "nadadeira_dir2_r16", CubeListBuilder.create().texOffs(558, 476).addBox(-8.5F, 0.0F, -4.0F, 17.0F, 1.0F, 8.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(20.32F, 0.1961F, 0.6298F, -1.6359F, -1.5152F, -1.5708F));
		osso(p, "nadadeira_dir2", "nadadeira_dir2_r17", CubeListBuilder.create().texOffs(728, 476).addBox(-6.0F, 0.0F, -4.0F, 12.0F, 1.0F, 8.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(20.32F, 0.3575F, -5.0996F, 1.4872F, -1.5441F, 1.5708F));
		osso(p, "nadadeira_dir2", "nadadeira_dir2_r18", CubeListBuilder.create().texOffs(934, 465).addBox(-5.5F, 0.0F, -4.5F, 11.0F, 1.0F, 9.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(20.32F, 0.1532F, -7.6459F, 1.3042F, -1.3346F, 1.5708F));
	}

	@Override
	public void setupAnim(T entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
	}

	@Override
	public void renderToBuffer(PoseStack poseStack, VertexConsumer vertexConsumer, int packedLight, int packedOverlay, int rgb) {
		lula.render(poseStack, vertexConsumer, packedLight, packedOverlay, rgb);
	}
}