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

// Gerado de lula_gigante.bbmodel por exportar_java.py
public class ModelLulaGigante<T extends Entity> extends EntityModel<T> {
	public static final ModelLayerLocation LAYER_LOCATION = new ModelLayerLocation(ResourceLocation.fromNamespaceAndPath("talassofobia_teste", "model_lula_gigante"), "main");
	public final ModelPart lula;

	public ModelLulaGigante(ModelPart root) {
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
		return LayerDefinition.create(meshdefinition, 1024, 512);
	}

	private static void osso(Map<String, PartDefinition> p, String pai, String nome, CubeListBuilder cubos, PartPose pose) {
		p.put(nome, p.get(pai).addOrReplaceChild(nome, cubos, pose));
	}

	private static void parte0(Map<String, PartDefinition> p) {
		osso(p, "", "lula", CubeListBuilder.create(), PartPose.offset(0.0F, -20.0F, 20.0F));
		osso(p, "lula", "cabeca", CubeListBuilder.create(), PartPose.offset(0.0F, 0.0F, -16.0F));
		osso(p, "cabeca", "cabeca_r1", CubeListBuilder.create().texOffs(992, 447).addBox(-4.0F, 0.0F, -4.0F, 8.0F, 1.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-13.4987F, -3.4361F, 0.5F, -3.0136F, 0.0F, 1.8457F));
		osso(p, "cabeca", "cabeca_r2", CubeListBuilder.create().texOffs(272, 457).addBox(-4.0F, 0.0F, -4.0F, 8.0F, 1.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-9.8817F, -9.3877F, 0.5F, -3.0165F, 0.0F, 2.3818F));
		osso(p, "cabeca", "cabeca_r3", CubeListBuilder.create().texOffs(856, 447).addBox(-4.5F, 0.0F, -4.0F, 9.0F, 1.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-3.617F, -12.8238F, 0.5F, -3.0191F, 0.0F, 2.8923F));
		osso(p, "cabeca", "cabeca_r4", CubeListBuilder.create().texOffs(890, 447).addBox(-4.5F, 0.0F, -4.0F, 9.0F, 1.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(3.617F, -12.8238F, 0.5F, -3.0191F, 0.0F, -2.8923F));
		osso(p, "cabeca", "cabeca_r5", CubeListBuilder.create().texOffs(304, 457).addBox(-4.0F, 0.0F, -4.0F, 8.0F, 1.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(9.8817F, -9.3877F, 0.5F, -3.0165F, 0.0F, -2.3818F));
		osso(p, "cabeca", "cabeca_r6", CubeListBuilder.create().texOffs(336, 457).addBox(-4.0F, 0.0F, -4.0F, 8.0F, 1.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(13.4987F, -3.4361F, 0.5F, -3.0136F, 0.0F, -1.8457F));
		osso(p, "cabeca", "cabeca_r7", CubeListBuilder.create().texOffs(368, 457).addBox(-4.0F, 0.0F, -4.0F, 8.0F, 1.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(13.4987F, 3.4361F, 0.5F, -3.0136F, 0.0F, -1.2959F));
		osso(p, "cabeca", "cabeca_r8", CubeListBuilder.create().texOffs(400, 457).addBox(-4.0F, 0.0F, -4.0F, 8.0F, 1.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(9.8817F, 9.3877F, 0.5F, -3.0165F, 0.0F, -0.7598F));
		osso(p, "cabeca", "cabeca_r9", CubeListBuilder.create().texOffs(924, 447).addBox(-4.5F, 0.0F, -4.0F, 9.0F, 1.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(3.617F, 12.8238F, 0.5F, -3.0191F, 0.0F, -0.2493F));
		osso(p, "cabeca", "cabeca_r10", CubeListBuilder.create().texOffs(958, 447).addBox(-4.5F, 0.0F, -4.0F, 9.0F, 1.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-3.617F, 12.8238F, 0.5F, -3.0191F, 0.0F, 0.2493F));
		osso(p, "cabeca", "cabeca_r11", CubeListBuilder.create().texOffs(432, 457).addBox(-4.0F, 0.0F, -4.0F, 8.0F, 1.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-9.8817F, 9.3877F, 0.5F, -3.0165F, 0.0F, 0.7598F));
		osso(p, "cabeca", "cabeca_r12", CubeListBuilder.create().texOffs(464, 457).addBox(-4.0F, 0.0F, -4.0F, 8.0F, 1.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-13.4987F, 3.4361F, 0.5F, -3.0136F, 0.0F, 1.2959F));
		osso(p, "cabeca", "cabeca_r13", CubeListBuilder.create().texOffs(224, 447).addBox(-4.0F, 0.0F, -4.5F, 8.0F, 1.0F, 9.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-13.9466F, -3.5501F, -7.0F, -3.1387F, 0.0F, 1.8457F));
		osso(p, "cabeca", "cabeca_r14", CubeListBuilder.create().texOffs(258, 447).addBox(-4.0F, 0.0F, -4.5F, 8.0F, 1.0F, 9.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-10.2096F, -9.6991F, -7.0F, -3.1387F, 0.0F, 2.3818F));
		osso(p, "cabeca", "cabeca_r15", CubeListBuilder.create().texOffs(80, 447).addBox(-4.5F, 0.0F, -4.5F, 9.0F, 1.0F, 9.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-3.737F, -13.2492F, -7.0F, -3.1388F, 0.0F, 2.8923F));
		osso(p, "cabeca", "cabeca_r16", CubeListBuilder.create().texOffs(116, 447).addBox(-4.5F, 0.0F, -4.5F, 9.0F, 1.0F, 9.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(3.737F, -13.2492F, -7.0F, -3.1388F, 0.0F, -2.8923F));
		osso(p, "cabeca", "cabeca_r17", CubeListBuilder.create().texOffs(292, 447).addBox(-4.0F, 0.0F, -4.5F, 8.0F, 1.0F, 9.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(10.2096F, -9.6991F, -7.0F, -3.1387F, 0.0F, -2.3818F));
		osso(p, "cabeca", "cabeca_r18", CubeListBuilder.create().texOffs(326, 447).addBox(-4.0F, 0.0F, -4.5F, 8.0F, 1.0F, 9.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(13.9466F, -3.5501F, -7.0F, -3.1387F, 0.0F, -1.8457F));
		osso(p, "cabeca", "cabeca_r19", CubeListBuilder.create().texOffs(360, 447).addBox(-4.0F, 0.0F, -4.5F, 8.0F, 1.0F, 9.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(13.9466F, 3.5501F, -7.0F, -3.1387F, 0.0F, -1.2959F));
		osso(p, "cabeca", "cabeca_r20", CubeListBuilder.create().texOffs(394, 447).addBox(-4.0F, 0.0F, -4.5F, 8.0F, 1.0F, 9.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(10.2096F, 9.6991F, -7.0F, -3.1387F, 0.0F, -0.7598F));
		osso(p, "cabeca", "cabeca_r21", CubeListBuilder.create().texOffs(152, 447).addBox(-4.5F, 0.0F, -4.5F, 9.0F, 1.0F, 9.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(3.737F, 13.2492F, -7.0F, -3.1388F, 0.0F, -0.2493F));
		osso(p, "cabeca", "cabeca_r22", CubeListBuilder.create().texOffs(188, 447).addBox(-4.5F, 0.0F, -4.5F, 9.0F, 1.0F, 9.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-3.737F, 13.2492F, -7.0F, -3.1388F, 0.0F, 0.2493F));
		osso(p, "cabeca", "cabeca_r23", CubeListBuilder.create().texOffs(428, 447).addBox(-4.0F, 0.0F, -4.5F, 8.0F, 1.0F, 9.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-10.2096F, 9.6991F, -7.0F, -3.1387F, 0.0F, 0.7598F));
		osso(p, "cabeca", "cabeca_r24", CubeListBuilder.create().texOffs(462, 447).addBox(-4.0F, 0.0F, -4.5F, 8.0F, 1.0F, 9.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-13.9466F, 3.5501F, -7.0F, -3.1387F, 0.0F, 1.2959F));
		osso(p, "cabeca", "cabeca_r25", CubeListBuilder.create().texOffs(496, 457).addBox(-4.0F, 0.0F, -4.0F, 8.0F, 1.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-13.0435F, -3.3203F, -14.5F, 2.8784F, 0.0F, 1.8457F));
		osso(p, "cabeca", "cabeca_r26", CubeListBuilder.create().texOffs(0, 457).addBox(-4.5F, 0.0F, -4.0F, 9.0F, 1.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-9.5485F, -9.0711F, -14.5F, 2.884F, 0.0F, 2.3818F));
		osso(p, "cabeca", "cabeca_r27", CubeListBuilder.create().texOffs(34, 457).addBox(-4.5F, 0.0F, -4.0F, 9.0F, 1.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-3.495F, -12.3913F, -14.5F, 2.8893F, 0.0F, 2.8923F));
		osso(p, "cabeca", "cabeca_r28", CubeListBuilder.create().texOffs(68, 457).addBox(-4.5F, 0.0F, -4.0F, 9.0F, 1.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(3.495F, -12.3913F, -14.5F, 2.8893F, 0.0F, -2.8923F));
		osso(p, "cabeca", "cabeca_r29", CubeListBuilder.create().texOffs(102, 457).addBox(-4.5F, 0.0F, -4.0F, 9.0F, 1.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(9.5485F, -9.0711F, -14.5F, 2.884F, 0.0F, -2.3818F));
		osso(p, "cabeca", "cabeca_r30", CubeListBuilder.create().texOffs(528, 457).addBox(-4.0F, 0.0F, -4.0F, 8.0F, 1.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(13.0435F, -3.3203F, -14.5F, 2.8784F, 0.0F, -1.8457F));
		osso(p, "cabeca", "cabeca_r31", CubeListBuilder.create().texOffs(560, 457).addBox(-4.0F, 0.0F, -4.0F, 8.0F, 1.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(13.0435F, 3.3203F, -14.5F, 2.8784F, 0.0F, -1.2959F));
		osso(p, "cabeca", "cabeca_r32", CubeListBuilder.create().texOffs(136, 457).addBox(-4.5F, 0.0F, -4.0F, 9.0F, 1.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(9.5485F, 9.0711F, -14.5F, 2.884F, 0.0F, -0.7598F));
		osso(p, "cabeca", "cabeca_r33", CubeListBuilder.create().texOffs(170, 457).addBox(-4.5F, 0.0F, -4.0F, 9.0F, 1.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(3.495F, 12.3913F, -14.5F, 2.8893F, 0.0F, -0.2493F));
		osso(p, "cabeca", "cabeca_r34", CubeListBuilder.create().texOffs(204, 457).addBox(-4.5F, 0.0F, -4.0F, 9.0F, 1.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-3.495F, 12.3913F, -14.5F, 2.8893F, 0.0F, 0.2493F));
		osso(p, "cabeca", "cabeca_r35", CubeListBuilder.create().texOffs(238, 457).addBox(-4.5F, 0.0F, -4.0F, 9.0F, 1.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-9.5485F, 9.0711F, -14.5F, 2.884F, 0.0F, 0.7598F));
		osso(p, "cabeca", "cabeca_r36", CubeListBuilder.create().texOffs(592, 457).addBox(-4.0F, 0.0F, -4.0F, 8.0F, 1.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-13.0435F, 3.3203F, -14.5F, 2.8784F, 0.0F, 1.2959F));
		osso(p, "cabeca", "cabeca_r37", CubeListBuilder.create().texOffs(994, 194).addBox(-3.5F, 0.0F, -4.0F, 7.0F, 1.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-10.2631F, -2.6125F, -21.0F, 2.5711F, 0.0F, 1.8457F));
		osso(p, "cabeca", "cabeca_r38", CubeListBuilder.create().texOffs(624, 457).addBox(-4.0F, 0.0F, -4.0F, 8.0F, 1.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-7.5131F, -7.1375F, -21.0F, 2.5814F, 0.0F, 2.3818F));
	}

	private static void parte1(Map<String, PartDefinition> p) {
		osso(p, "cabeca", "cabeca_r39", CubeListBuilder.create().texOffs(656, 457).addBox(-4.0F, 0.0F, -4.0F, 8.0F, 1.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.75F, -9.75F, -21.0F, 2.5911F, 0.0F, 2.8923F));
		osso(p, "cabeca", "cabeca_r40", CubeListBuilder.create().texOffs(688, 457).addBox(-4.0F, 0.0F, -4.0F, 8.0F, 1.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.75F, -9.75F, -21.0F, 2.5911F, 0.0F, -2.8923F));
		osso(p, "cabeca", "cabeca_r41", CubeListBuilder.create().texOffs(720, 457).addBox(-4.0F, 0.0F, -4.0F, 8.0F, 1.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(7.5131F, -7.1375F, -21.0F, 2.5814F, 0.0F, -2.3818F));
		osso(p, "cabeca", "cabeca_r42", CubeListBuilder.create().texOffs(880, 457).addBox(-3.5F, 0.0F, -4.0F, 7.0F, 1.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(10.2631F, -2.6125F, -21.0F, 2.5711F, 0.0F, -1.8457F));
		osso(p, "cabeca", "cabeca_r43", CubeListBuilder.create().texOffs(910, 457).addBox(-3.5F, 0.0F, -4.0F, 7.0F, 1.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(10.2631F, 2.6125F, -21.0F, 2.5711F, 0.0F, -1.2959F));
		osso(p, "cabeca", "cabeca_r44", CubeListBuilder.create().texOffs(752, 457).addBox(-4.0F, 0.0F, -4.0F, 8.0F, 1.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(7.5131F, 7.1375F, -21.0F, 2.5814F, 0.0F, -0.7598F));
		osso(p, "cabeca", "cabeca_r45", CubeListBuilder.create().texOffs(784, 457).addBox(-4.0F, 0.0F, -4.0F, 8.0F, 1.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.75F, 9.75F, -21.0F, 2.5911F, 0.0F, -0.2493F));
		osso(p, "cabeca", "cabeca_r46", CubeListBuilder.create().texOffs(816, 457).addBox(-4.0F, 0.0F, -4.0F, 8.0F, 1.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.75F, 9.75F, -21.0F, 2.5911F, 0.0F, 0.2493F));
		osso(p, "cabeca", "cabeca_r47", CubeListBuilder.create().texOffs(848, 457).addBox(-4.0F, 0.0F, -4.0F, 8.0F, 1.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-7.5131F, 7.1375F, -21.0F, 2.5814F, 0.0F, 0.7598F));
		osso(p, "cabeca", "cabeca_r48", CubeListBuilder.create().texOffs(940, 457).addBox(-3.5F, 0.0F, -4.0F, 7.0F, 1.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-10.2631F, 2.6125F, -21.0F, 2.5711F, 0.0F, 1.2959F));
		osso(p, "cabeca", "cabeca_r49", CubeListBuilder.create().texOffs(468, 475).addBox(-2.5F, 0.0F, -3.0F, 5.0F, 1.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-16.2521F, -3.6798F, -7.0246F, -0.2808F, 1.2217F, -1.5708F));
		osso(p, "cabeca", "cabeca_r50", CubeListBuilder.create().texOffs(490, 475).addBox(-2.5F, 0.0F, -3.0F, 5.0F, 1.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-16.2521F, -2.4259F, -5.5303F, -0.2808F, 0.5236F, -1.5708F));
		osso(p, "cabeca", "cabeca_r51", CubeListBuilder.create().texOffs(512, 475).addBox(-2.5F, 0.0F, -3.0F, 5.0F, 1.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-16.2521F, -0.5048F, -5.1916F, -0.2808F, -0.1745F, -1.5708F));
		osso(p, "cabeca", "cabeca_r52", CubeListBuilder.create().texOffs(534, 475).addBox(-2.5F, 0.0F, -3.0F, 5.0F, 1.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-16.2521F, 1.1846F, -6.1669F, -0.2808F, -0.8727F, -1.5708F));
		osso(p, "cabeca", "cabeca_r53", CubeListBuilder.create().texOffs(556, 475).addBox(-2.5F, 0.0F, -3.0F, 5.0F, 1.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-16.2521F, 1.8518F, -8.0F, -1.8516F, -1.5708F, 0.0F));
		osso(p, "cabeca", "cabeca_r54", CubeListBuilder.create().texOffs(578, 475).addBox(-2.5F, 0.0F, -3.0F, 5.0F, 1.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-16.2521F, 1.1846F, -9.8331F, 2.8607F, -0.8727F, 1.5708F));
		osso(p, "cabeca", "cabeca_r55", CubeListBuilder.create().texOffs(600, 475).addBox(-2.5F, 0.0F, -3.0F, 5.0F, 1.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-16.2521F, -0.5048F, -10.8084F, 2.8607F, -0.1745F, 1.5708F));
		osso(p, "cabeca", "cabeca_r56", CubeListBuilder.create().texOffs(622, 475).addBox(-2.5F, 0.0F, -3.0F, 5.0F, 1.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-16.2521F, -2.4259F, -10.4697F, 2.8607F, 0.5236F, 1.5708F));
		osso(p, "cabeca", "cabeca_r57", CubeListBuilder.create().texOffs(644, 475).addBox(-2.5F, 0.0F, -3.0F, 5.0F, 1.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-16.2521F, -3.6798F, -8.9754F, 2.8607F, 1.2217F, 1.5708F));
		osso(p, "cabeca", "cabeca_r58", CubeListBuilder.create().texOffs(548, 466).addBox(-3.5F, 0.0F, -3.0F, 7.0F, 1.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-13.676F, -7.5915F, -5.6009F, -0.8585F, 1.2217F, -1.5708F));
		osso(p, "cabeca", "cabeca_r59", CubeListBuilder.create().texOffs(574, 466).addBox(-3.5F, 0.0F, -3.0F, 7.0F, 1.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-13.676F, -4.5073F, -1.9252F, -0.8585F, 0.5236F, -1.5708F));
		osso(p, "cabeca", "cabeca_r60", CubeListBuilder.create().texOffs(600, 466).addBox(-3.5F, 0.0F, -3.0F, 7.0F, 1.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-13.676F, 0.2181F, -1.092F, -0.8585F, -0.1745F, -1.5708F));
		osso(p, "cabeca", "cabeca_r61", CubeListBuilder.create().texOffs(626, 466).addBox(-3.5F, 0.0F, -3.0F, 7.0F, 1.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-13.676F, 4.3734F, -3.4912F, -0.8585F, -0.8727F, -1.5708F));
		osso(p, "cabeca", "cabeca_r62", CubeListBuilder.create().texOffs(652, 466).addBox(-3.5F, 0.0F, -3.0F, 7.0F, 1.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-13.676F, 6.0145F, -8.0F, -2.4293F, -1.5708F, 0.0F));
		osso(p, "cabeca", "cabeca_r63", CubeListBuilder.create().texOffs(678, 466).addBox(-3.5F, 0.0F, -3.0F, 7.0F, 1.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-13.676F, 4.3734F, -12.5088F, 2.2831F, -0.8727F, 1.5708F));
		osso(p, "cabeca", "cabeca_r64", CubeListBuilder.create().texOffs(704, 466).addBox(-3.5F, 0.0F, -3.0F, 7.0F, 1.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-13.676F, 0.2181F, -14.908F, 2.2831F, -0.1745F, 1.5708F));
		osso(p, "cabeca", "cabeca_r65", CubeListBuilder.create().texOffs(730, 466).addBox(-3.5F, 0.0F, -3.0F, 7.0F, 1.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-13.676F, -4.5073F, -14.0748F, 2.2831F, 0.5236F, 1.5708F));
		osso(p, "cabeca", "cabeca_r66", CubeListBuilder.create().texOffs(756, 466).addBox(-3.5F, 0.0F, -3.0F, 7.0F, 1.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-13.676F, -7.5915F, -10.3991F, 2.2831F, 1.2217F, 1.5708F));
		osso(p, "cabeca", "cabeca_r67", CubeListBuilder.create().texOffs(682, 482).addBox(-3.5F, 0.0F, -2.5F, 7.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-9.6F, -9.0777F, -5.06F, -1.5708F, 1.2217F, -1.5708F));
		osso(p, "cabeca", "cabeca_r68", CubeListBuilder.create().texOffs(706, 482).addBox(-3.5F, 0.0F, -2.5F, 7.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-9.6F, -5.298F, -0.5556F, -1.5708F, 0.5236F, -1.5708F));
		osso(p, "cabeca", "cabeca_r69", CubeListBuilder.create().texOffs(730, 482).addBox(-3.5F, 0.0F, -2.5F, 7.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-9.6F, 0.4927F, 0.4655F, -1.5708F, -0.1745F, -1.5708F));
		osso(p, "cabeca", "cabeca_r70", CubeListBuilder.create().texOffs(754, 482).addBox(-3.5F, 0.0F, -2.5F, 7.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-9.6F, 5.585F, -2.4745F, -1.5708F, -0.8727F, -1.5708F));
		osso(p, "cabeca", "cabeca_r71", CubeListBuilder.create().texOffs(778, 482).addBox(-3.5F, 0.0F, -2.5F, 7.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-9.6F, 7.5961F, -8.0F, 3.1416F, -1.5708F, 0.0F));
		osso(p, "cabeca", "cabeca_r72", CubeListBuilder.create().texOffs(802, 482).addBox(-3.5F, 0.0F, -2.5F, 7.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-9.6F, 5.585F, -13.5255F, 1.5708F, -0.8727F, 1.5708F));
		osso(p, "cabeca", "cabeca_r73", CubeListBuilder.create().texOffs(826, 482).addBox(-3.5F, 0.0F, -2.5F, 7.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-9.6F, 0.4927F, -16.4655F, 1.5708F, -0.1745F, 1.5708F));
		osso(p, "cabeca", "cabeca_r74", CubeListBuilder.create().texOffs(850, 482).addBox(-3.5F, 0.0F, -2.5F, 7.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-9.6F, -5.298F, -15.4444F, 1.5708F, 0.5236F, 1.5708F));
		osso(p, "cabeca", "cabeca_r75", CubeListBuilder.create().texOffs(874, 482).addBox(-3.5F, 0.0F, -2.5F, 7.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-9.6F, -9.0777F, -10.94F, 1.5708F, 1.2217F, 1.5708F));
		osso(p, "cabeca", "cabeca_r76", CubeListBuilder.create().texOffs(782, 466).addBox(-3.5F, 0.0F, -3.0F, 7.0F, 1.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-5.524F, -7.5915F, -5.6009F, -2.2831F, 1.2217F, -1.5708F));
		osso(p, "cabeca", "cabeca_r77", CubeListBuilder.create().texOffs(808, 466).addBox(-3.5F, 0.0F, -3.0F, 7.0F, 1.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-5.524F, -4.5073F, -1.9252F, -2.2831F, 0.5236F, -1.5708F));
		osso(p, "cabeca", "cabeca_r78", CubeListBuilder.create().texOffs(834, 466).addBox(-3.5F, 0.0F, -3.0F, 7.0F, 1.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-5.524F, 0.2181F, -1.092F, -2.2831F, -0.1745F, -1.5708F));
	}

	private static void parte2(Map<String, PartDefinition> p) {
		osso(p, "cabeca", "cabeca_r79", CubeListBuilder.create().texOffs(860, 466).addBox(-3.5F, 0.0F, -3.0F, 7.0F, 1.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-5.524F, 4.3734F, -3.4912F, -2.2831F, -0.8727F, -1.5708F));
		osso(p, "cabeca", "cabeca_r80", CubeListBuilder.create().texOffs(886, 466).addBox(-3.5F, 0.0F, -3.0F, 7.0F, 1.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-5.524F, 6.0145F, -8.0F, 2.4293F, -1.5708F, 0.0F));
		osso(p, "cabeca", "cabeca_r81", CubeListBuilder.create().texOffs(912, 466).addBox(-3.5F, 0.0F, -3.0F, 7.0F, 1.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-5.524F, 4.3734F, -12.5088F, 0.8585F, -0.8727F, 1.5708F));
		osso(p, "cabeca", "cabeca_r82", CubeListBuilder.create().texOffs(938, 466).addBox(-3.5F, 0.0F, -3.0F, 7.0F, 1.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-5.524F, 0.2181F, -14.908F, 0.8585F, -0.1745F, 1.5708F));
		osso(p, "cabeca", "cabeca_r83", CubeListBuilder.create().texOffs(964, 466).addBox(-3.5F, 0.0F, -3.0F, 7.0F, 1.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-5.524F, -4.5073F, -14.0748F, 0.8585F, 0.5236F, 1.5708F));
		osso(p, "cabeca", "cabeca_r84", CubeListBuilder.create().texOffs(990, 466).addBox(-3.5F, 0.0F, -3.0F, 7.0F, 1.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-5.524F, -7.5915F, -10.3991F, 0.8585F, 1.2217F, 1.5708F));
		osso(p, "cabeca", "cabeca_r85", CubeListBuilder.create().texOffs(666, 475).addBox(-2.5F, 0.0F, -3.0F, 5.0F, 1.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.9479F, -3.6798F, -7.0246F, -2.8607F, 1.2217F, -1.5708F));
		osso(p, "cabeca", "cabeca_r86", CubeListBuilder.create().texOffs(688, 475).addBox(-2.5F, 0.0F, -3.0F, 5.0F, 1.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.9479F, -2.4259F, -5.5303F, -2.8607F, 0.5236F, -1.5708F));
		osso(p, "cabeca", "cabeca_r87", CubeListBuilder.create().texOffs(710, 475).addBox(-2.5F, 0.0F, -3.0F, 5.0F, 1.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.9479F, -0.5048F, -5.1916F, -2.8607F, -0.1745F, -1.5708F));
		osso(p, "cabeca", "cabeca_r88", CubeListBuilder.create().texOffs(732, 475).addBox(-2.5F, 0.0F, -3.0F, 5.0F, 1.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.9479F, 1.1846F, -6.1669F, -2.8607F, -0.8727F, -1.5708F));
		osso(p, "cabeca", "cabeca_r89", CubeListBuilder.create().texOffs(754, 475).addBox(-2.5F, 0.0F, -3.0F, 5.0F, 1.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.9479F, 1.8518F, -8.0F, 1.8516F, -1.5708F, 0.0F));
		osso(p, "cabeca", "cabeca_r90", CubeListBuilder.create().texOffs(776, 475).addBox(-2.5F, 0.0F, -3.0F, 5.0F, 1.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.9479F, 1.1846F, -9.8331F, 0.2808F, -0.8727F, 1.5708F));
		osso(p, "cabeca", "cabeca_r91", CubeListBuilder.create().texOffs(798, 475).addBox(-2.5F, 0.0F, -3.0F, 5.0F, 1.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.9479F, -0.5048F, -10.8084F, 0.2808F, -0.1745F, 1.5708F));
		osso(p, "cabeca", "cabeca_r92", CubeListBuilder.create().texOffs(820, 475).addBox(-2.5F, 0.0F, -3.0F, 5.0F, 1.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.9479F, -2.4259F, -10.4697F, 0.2808F, 0.5236F, 1.5708F));
		osso(p, "cabeca", "cabeca_r93", CubeListBuilder.create().texOffs(842, 475).addBox(-2.5F, 0.0F, -3.0F, 5.0F, 1.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.9479F, -3.6798F, -8.9754F, 0.2808F, 1.2217F, 1.5708F));
		osso(p, "cabeca", "cabeca_r94", CubeListBuilder.create().texOffs(1006, 103).addBox(-2.0F, 0.0F, -2.5F, 4.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-17.2319F, -3.1731F, -7.2939F, -0.3542F, 1.2566F, -1.5708F));
		osso(p, "cabeca", "cabeca_r95", CubeListBuilder.create().texOffs(1006, 324).addBox(-2.0F, 0.0F, -2.5F, 4.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-17.2319F, -2.3431F, -6.1514F, -0.3542F, 0.6283F, -1.5708F));
		osso(p, "cabeca", "cabeca_r96", CubeListBuilder.create().texOffs(896, 489).addBox(-2.0F, 0.0F, -2.5F, 4.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-17.2319F, -1.0F, -5.715F, -0.3542F, 0.0F, -1.5708F));
		osso(p, "cabeca", "cabeca_r97", CubeListBuilder.create().texOffs(914, 489).addBox(-2.0F, 0.0F, -2.5F, 4.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-17.2319F, 0.3431F, -6.1514F, -0.3542F, -0.6283F, -1.5708F));
		osso(p, "cabeca", "cabeca_r98", CubeListBuilder.create().texOffs(932, 489).addBox(-2.0F, 0.0F, -2.5F, 4.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-17.2319F, 1.1731F, -7.2939F, -0.3542F, -1.2566F, -1.5708F));
		osso(p, "cabeca", "cabeca_r99", CubeListBuilder.create().texOffs(950, 489).addBox(-2.0F, 0.0F, -2.5F, 4.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-17.2319F, 1.1731F, -8.7061F, 2.7874F, -1.2566F, 1.5708F));
		osso(p, "cabeca", "cabeca_r100", CubeListBuilder.create().texOffs(968, 489).addBox(-2.0F, 0.0F, -2.5F, 4.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-17.2319F, 0.3431F, -9.8486F, 2.7874F, -0.6283F, 1.5708F));
		osso(p, "cabeca", "cabeca_r101", CubeListBuilder.create().texOffs(986, 489).addBox(-2.0F, 0.0F, -2.5F, 4.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-17.2319F, -1.0F, -10.285F, 2.7874F, 0.0F, 1.5708F));
		osso(p, "cabeca", "cabeca_r102", CubeListBuilder.create().texOffs(1004, 489).addBox(-2.0F, 0.0F, -2.5F, 4.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-17.2319F, -2.3431F, -9.8486F, 2.7874F, 0.6283F, 1.5708F));
		osso(p, "cabeca", "cabeca_r103", CubeListBuilder.create().texOffs(0, 495).addBox(-2.0F, 0.0F, -2.5F, 4.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-17.2319F, -3.1731F, -8.7061F, 2.7874F, 1.2566F, 1.5708F));
		osso(p, "cabeca", "cabeca_r104", CubeListBuilder.create().texOffs(96, 489).addBox(-2.5F, 0.0F, -2.5F, 5.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-14.5861F, -6.3452F, -6.2632F, -0.9779F, 1.2566F, -1.5708F));
		osso(p, "cabeca", "cabeca_r105", CubeListBuilder.create().texOffs(116, 489).addBox(-2.5F, 0.0F, -2.5F, 5.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-14.5861F, -4.3035F, -3.4531F, -0.9779F, 0.6283F, -1.5708F));
		osso(p, "cabeca", "cabeca_r106", CubeListBuilder.create().texOffs(136, 489).addBox(-2.5F, 0.0F, -2.5F, 5.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-14.5861F, -1.0F, -2.3797F, -0.9779F, 0.0F, -1.5708F));
		osso(p, "cabeca", "cabeca_r107", CubeListBuilder.create().texOffs(156, 489).addBox(-2.5F, 0.0F, -2.5F, 5.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-14.5861F, 2.3035F, -3.4531F, -0.9779F, -0.6283F, -1.5708F));
		osso(p, "cabeca", "cabeca_r108", CubeListBuilder.create().texOffs(176, 489).addBox(-2.5F, 0.0F, -2.5F, 5.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-14.5861F, 4.3452F, -6.2632F, -0.9779F, -1.2566F, -1.5708F));
		osso(p, "cabeca", "cabeca_r109", CubeListBuilder.create().texOffs(196, 489).addBox(-2.5F, 0.0F, -2.5F, 5.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-14.5861F, 4.3452F, -9.7368F, 2.1636F, -1.2566F, 1.5708F));
		osso(p, "cabeca", "cabeca_r110", CubeListBuilder.create().texOffs(216, 489).addBox(-2.5F, 0.0F, -2.5F, 5.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-14.5861F, 2.3035F, -12.5469F, 2.1636F, -0.6283F, 1.5708F));
		osso(p, "cabeca", "cabeca_r111", CubeListBuilder.create().texOffs(236, 489).addBox(-2.5F, 0.0F, -2.5F, 5.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-14.5861F, -1.0F, -13.6203F, 2.1636F, 0.0F, 1.5708F));
		osso(p, "cabeca", "cabeca_r112", CubeListBuilder.create().texOffs(256, 489).addBox(-2.5F, 0.0F, -2.5F, 5.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-14.5861F, -4.3035F, -12.5469F, 2.1636F, 0.6283F, 1.5708F));
		osso(p, "cabeca", "cabeca_r113", CubeListBuilder.create().texOffs(276, 489).addBox(-2.5F, 0.0F, -2.5F, 5.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-14.5861F, -6.3452F, -9.7368F, 2.1636F, 1.2566F, 1.5708F));
		osso(p, "cabeca", "cabeca_r114", CubeListBuilder.create().texOffs(864, 475).addBox(-2.5F, 0.0F, -3.0F, 5.0F, 1.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-10.4F, -7.5504F, -5.8716F, -1.5708F, 1.2566F, -1.5708F));
		osso(p, "cabeca", "cabeca_r115", CubeListBuilder.create().texOffs(886, 475).addBox(-2.5F, 0.0F, -3.0F, 5.0F, 1.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-10.4F, -5.0484F, -2.4279F, -1.5708F, 0.6283F, -1.5708F));
		osso(p, "cabeca", "cabeca_r116", CubeListBuilder.create().texOffs(908, 475).addBox(-2.5F, 0.0F, -3.0F, 5.0F, 1.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-10.4F, -1.0F, -1.1125F, -1.5708F, 0.0F, -1.5708F));
		osso(p, "cabeca", "cabeca_r117", CubeListBuilder.create().texOffs(930, 475).addBox(-2.5F, 0.0F, -3.0F, 5.0F, 1.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-10.4F, 3.0484F, -2.4279F, -1.5708F, -0.6283F, -1.5708F));
		osso(p, "cabeca", "cabeca_r118", CubeListBuilder.create().texOffs(952, 475).addBox(-2.5F, 0.0F, -3.0F, 5.0F, 1.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-10.4F, 5.5504F, -5.8716F, -1.5708F, -1.2566F, -1.5708F));
	}

	private static void parte3(Map<String, PartDefinition> p) {
		osso(p, "cabeca", "cabeca_r119", CubeListBuilder.create().texOffs(974, 475).addBox(-2.5F, 0.0F, -3.0F, 5.0F, 1.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-10.4F, 5.5504F, -10.1284F, 1.5708F, -1.2566F, 1.5708F));
		osso(p, "cabeca", "cabeca_r120", CubeListBuilder.create().texOffs(996, 475).addBox(-2.5F, 0.0F, -3.0F, 5.0F, 1.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-10.4F, 3.0484F, -13.5721F, 1.5708F, -0.6283F, 1.5708F));
		osso(p, "cabeca", "cabeca_r121", CubeListBuilder.create().texOffs(0, 482).addBox(-2.5F, 0.0F, -3.0F, 5.0F, 1.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-10.4F, -1.0F, -14.8875F, 1.5708F, 0.0F, 1.5708F));
		osso(p, "cabeca", "cabeca_r122", CubeListBuilder.create().texOffs(22, 482).addBox(-2.5F, 0.0F, -3.0F, 5.0F, 1.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-10.4F, -5.0484F, -13.5721F, 1.5708F, 0.6283F, 1.5708F));
		osso(p, "cabeca", "cabeca_r123", CubeListBuilder.create().texOffs(44, 482).addBox(-2.5F, 0.0F, -3.0F, 5.0F, 1.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-10.4F, -7.5504F, -10.1284F, 1.5708F, 1.2566F, 1.5708F));
		osso(p, "cabeca", "cabeca_r124", CubeListBuilder.create().texOffs(296, 489).addBox(-2.5F, 0.0F, -2.5F, 5.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-6.2139F, -6.3452F, -6.2632F, -2.1636F, 1.2566F, -1.5708F));
		osso(p, "cabeca", "cabeca_r125", CubeListBuilder.create().texOffs(316, 489).addBox(-2.5F, 0.0F, -2.5F, 5.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-6.2139F, -4.3035F, -3.4531F, -2.1636F, 0.6283F, -1.5708F));
		osso(p, "cabeca", "cabeca_r126", CubeListBuilder.create().texOffs(336, 489).addBox(-2.5F, 0.0F, -2.5F, 5.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-6.2139F, -1.0F, -2.3797F, -2.1636F, 0.0F, -1.5708F));
		osso(p, "cabeca", "cabeca_r127", CubeListBuilder.create().texOffs(356, 489).addBox(-2.5F, 0.0F, -2.5F, 5.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-6.2139F, 2.3035F, -3.4531F, -2.1636F, -0.6283F, -1.5708F));
		osso(p, "cabeca", "cabeca_r128", CubeListBuilder.create().texOffs(376, 489).addBox(-2.5F, 0.0F, -2.5F, 5.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-6.2139F, 4.3452F, -6.2632F, -2.1636F, -1.2566F, -1.5708F));
		osso(p, "cabeca", "cabeca_r129", CubeListBuilder.create().texOffs(396, 489).addBox(-2.5F, 0.0F, -2.5F, 5.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-6.2139F, 4.3452F, -9.7368F, 0.9779F, -1.2566F, 1.5708F));
		osso(p, "cabeca", "cabeca_r130", CubeListBuilder.create().texOffs(416, 489).addBox(-2.5F, 0.0F, -2.5F, 5.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-6.2139F, 2.3035F, -12.5469F, 0.9779F, -0.6283F, 1.5708F));
		osso(p, "cabeca", "cabeca_r131", CubeListBuilder.create().texOffs(436, 489).addBox(-2.5F, 0.0F, -2.5F, 5.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-6.2139F, -1.0F, -13.6203F, 0.9779F, 0.0F, 1.5708F));
		osso(p, "cabeca", "cabeca_r132", CubeListBuilder.create().texOffs(456, 489).addBox(-2.5F, 0.0F, -2.5F, 5.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-6.2139F, -4.3035F, -12.5469F, 0.9779F, 0.6283F, 1.5708F));
		osso(p, "cabeca", "cabeca_r133", CubeListBuilder.create().texOffs(476, 489).addBox(-2.5F, 0.0F, -2.5F, 5.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-6.2139F, -6.3452F, -9.7368F, 0.9779F, 1.2566F, 1.5708F));
		osso(p, "cabeca", "cabeca_r134", CubeListBuilder.create().texOffs(18, 495).addBox(-2.0F, 0.0F, -2.5F, 4.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-3.5681F, -3.1731F, -7.2939F, -2.7874F, 1.2566F, -1.5708F));
		osso(p, "cabeca", "cabeca_r135", CubeListBuilder.create().texOffs(36, 495).addBox(-2.0F, 0.0F, -2.5F, 4.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-3.5681F, -2.3431F, -6.1514F, -2.7874F, 0.6283F, -1.5708F));
		osso(p, "cabeca", "cabeca_r136", CubeListBuilder.create().texOffs(54, 495).addBox(-2.0F, 0.0F, -2.5F, 4.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-3.5681F, -1.0F, -5.715F, -2.7874F, 0.0F, -1.5708F));
		osso(p, "cabeca", "cabeca_r137", CubeListBuilder.create().texOffs(72, 495).addBox(-2.0F, 0.0F, -2.5F, 4.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-3.5681F, 0.3431F, -6.1514F, -2.7874F, -0.6283F, -1.5708F));
		osso(p, "cabeca", "cabeca_r138", CubeListBuilder.create().texOffs(90, 495).addBox(-2.0F, 0.0F, -2.5F, 4.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-3.5681F, 1.1731F, -7.2939F, -2.7874F, -1.2566F, -1.5708F));
		osso(p, "cabeca", "cabeca_r139", CubeListBuilder.create().texOffs(108, 495).addBox(-2.0F, 0.0F, -2.5F, 4.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-3.5681F, 1.1731F, -8.7061F, 0.3542F, -1.2566F, 1.5708F));
		osso(p, "cabeca", "cabeca_r140", CubeListBuilder.create().texOffs(126, 495).addBox(-2.0F, 0.0F, -2.5F, 4.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-3.5681F, 0.3431F, -9.8486F, 0.3542F, -0.6283F, 1.5708F));
		osso(p, "cabeca", "cabeca_r141", CubeListBuilder.create().texOffs(144, 495).addBox(-2.0F, 0.0F, -2.5F, 4.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-3.5681F, -1.0F, -10.285F, 0.3542F, 0.0F, 1.5708F));
		osso(p, "cabeca", "cabeca_r142", CubeListBuilder.create().texOffs(162, 495).addBox(-2.0F, 0.0F, -2.5F, 4.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-3.5681F, -2.3431F, -9.8486F, 0.3542F, 0.6283F, 1.5708F));
		osso(p, "cabeca", "cabeca_r143", CubeListBuilder.create().texOffs(180, 495).addBox(-2.0F, 0.0F, -2.5F, 4.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-3.5681F, -3.1731F, -8.7061F, 0.3542F, 1.2566F, 1.5708F));
		osso(p, "cabeca", "cabeca_r144", CubeListBuilder.create().texOffs(66, 482).addBox(-2.5F, 0.0F, -3.0F, 5.0F, 1.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.9479F, -3.6798F, -7.0246F, -0.2808F, 1.2217F, -1.5708F));
		osso(p, "cabeca", "cabeca_r145", CubeListBuilder.create().texOffs(88, 482).addBox(-2.5F, 0.0F, -3.0F, 5.0F, 1.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.9479F, -2.4259F, -5.5303F, -0.2808F, 0.5236F, -1.5708F));
		osso(p, "cabeca", "cabeca_r146", CubeListBuilder.create().texOffs(110, 482).addBox(-2.5F, 0.0F, -3.0F, 5.0F, 1.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.9479F, -0.5048F, -5.1916F, -0.2808F, -0.1745F, -1.5708F));
		osso(p, "cabeca", "cabeca_r147", CubeListBuilder.create().texOffs(132, 482).addBox(-2.5F, 0.0F, -3.0F, 5.0F, 1.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.9479F, 1.1846F, -6.1669F, -0.2808F, -0.8727F, -1.5708F));
		osso(p, "cabeca", "cabeca_r148", CubeListBuilder.create().texOffs(154, 482).addBox(-2.5F, 0.0F, -3.0F, 5.0F, 1.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.9479F, 1.8518F, -8.0F, -1.8516F, -1.5708F, 0.0F));
		osso(p, "cabeca", "cabeca_r149", CubeListBuilder.create().texOffs(176, 482).addBox(-2.5F, 0.0F, -3.0F, 5.0F, 1.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.9479F, 1.1846F, -9.8331F, 2.8607F, -0.8727F, 1.5708F));
		osso(p, "cabeca", "cabeca_r150", CubeListBuilder.create().texOffs(198, 482).addBox(-2.5F, 0.0F, -3.0F, 5.0F, 1.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.9479F, -0.5048F, -10.8084F, 2.8607F, -0.1745F, 1.5708F));
		osso(p, "cabeca", "cabeca_r151", CubeListBuilder.create().texOffs(220, 482).addBox(-2.5F, 0.0F, -3.0F, 5.0F, 1.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.9479F, -2.4259F, -10.4697F, 2.8607F, 0.5236F, 1.5708F));
		osso(p, "cabeca", "cabeca_r152", CubeListBuilder.create().texOffs(242, 482).addBox(-2.5F, 0.0F, -3.0F, 5.0F, 1.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.9479F, -3.6798F, -8.9754F, 2.8607F, 1.2217F, 1.5708F));
		osso(p, "cabeca", "cabeca_r153", CubeListBuilder.create().texOffs(0, 475).addBox(-3.5F, 0.0F, -3.0F, 7.0F, 1.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(5.524F, -7.5915F, -5.6009F, -0.8585F, 1.2217F, -1.5708F));
		osso(p, "cabeca", "cabeca_r154", CubeListBuilder.create().texOffs(26, 475).addBox(-3.5F, 0.0F, -3.0F, 7.0F, 1.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(5.524F, -4.5073F, -1.9252F, -0.8585F, 0.5236F, -1.5708F));
		osso(p, "cabeca", "cabeca_r155", CubeListBuilder.create().texOffs(52, 475).addBox(-3.5F, 0.0F, -3.0F, 7.0F, 1.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(5.524F, 0.2181F, -1.092F, -0.8585F, -0.1745F, -1.5708F));
		osso(p, "cabeca", "cabeca_r156", CubeListBuilder.create().texOffs(78, 475).addBox(-3.5F, 0.0F, -3.0F, 7.0F, 1.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(5.524F, 4.3734F, -3.4912F, -0.8585F, -0.8727F, -1.5708F));
		osso(p, "cabeca", "cabeca_r157", CubeListBuilder.create().texOffs(104, 475).addBox(-3.5F, 0.0F, -3.0F, 7.0F, 1.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(5.524F, 6.0145F, -8.0F, -2.4293F, -1.5708F, 0.0F));
		osso(p, "cabeca", "cabeca_r158", CubeListBuilder.create().texOffs(130, 475).addBox(-3.5F, 0.0F, -3.0F, 7.0F, 1.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(5.524F, 4.3734F, -12.5088F, 2.2831F, -0.8727F, 1.5708F));
	}

	private static void parte4(Map<String, PartDefinition> p) {
		osso(p, "cabeca", "cabeca_r159", CubeListBuilder.create().texOffs(156, 475).addBox(-3.5F, 0.0F, -3.0F, 7.0F, 1.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(5.524F, 0.2181F, -14.908F, 2.2831F, -0.1745F, 1.5708F));
		osso(p, "cabeca", "cabeca_r160", CubeListBuilder.create().texOffs(182, 475).addBox(-3.5F, 0.0F, -3.0F, 7.0F, 1.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(5.524F, -4.5073F, -14.0748F, 2.2831F, 0.5236F, 1.5708F));
		osso(p, "cabeca", "cabeca_r161", CubeListBuilder.create().texOffs(208, 475).addBox(-3.5F, 0.0F, -3.0F, 7.0F, 1.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(5.524F, -7.5915F, -10.3991F, 2.2831F, 1.2217F, 1.5708F));
		osso(p, "cabeca", "cabeca_r162", CubeListBuilder.create().texOffs(898, 482).addBox(-3.5F, 0.0F, -2.5F, 7.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(9.6F, -9.0777F, -5.06F, -1.5708F, 1.2217F, -1.5708F));
		osso(p, "cabeca", "cabeca_r163", CubeListBuilder.create().texOffs(922, 482).addBox(-3.5F, 0.0F, -2.5F, 7.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(9.6F, -5.298F, -0.5556F, -1.5708F, 0.5236F, -1.5708F));
		osso(p, "cabeca", "cabeca_r164", CubeListBuilder.create().texOffs(946, 482).addBox(-3.5F, 0.0F, -2.5F, 7.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(9.6F, 0.4927F, 0.4655F, -1.5708F, -0.1745F, -1.5708F));
		osso(p, "cabeca", "cabeca_r165", CubeListBuilder.create().texOffs(970, 482).addBox(-3.5F, 0.0F, -2.5F, 7.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(9.6F, 5.585F, -2.4745F, -1.5708F, -0.8727F, -1.5708F));
		osso(p, "cabeca", "cabeca_r166", CubeListBuilder.create().texOffs(994, 482).addBox(-3.5F, 0.0F, -2.5F, 7.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(9.6F, 7.5961F, -8.0F, 3.1416F, -1.5708F, 0.0F));
		osso(p, "cabeca", "cabeca_r167", CubeListBuilder.create().texOffs(0, 489).addBox(-3.5F, 0.0F, -2.5F, 7.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(9.6F, 5.585F, -13.5255F, 1.5708F, -0.8727F, 1.5708F));
		osso(p, "cabeca", "cabeca_r168", CubeListBuilder.create().texOffs(24, 489).addBox(-3.5F, 0.0F, -2.5F, 7.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(9.6F, 0.4927F, -16.4655F, 1.5708F, -0.1745F, 1.5708F));
		osso(p, "cabeca", "cabeca_r169", CubeListBuilder.create().texOffs(48, 489).addBox(-3.5F, 0.0F, -2.5F, 7.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(9.6F, -5.298F, -15.4444F, 1.5708F, 0.5236F, 1.5708F));
		osso(p, "cabeca", "cabeca_r170", CubeListBuilder.create().texOffs(72, 489).addBox(-3.5F, 0.0F, -2.5F, 7.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(9.6F, -9.0777F, -10.94F, 1.5708F, 1.2217F, 1.5708F));
		osso(p, "cabeca", "cabeca_r171", CubeListBuilder.create().texOffs(234, 475).addBox(-3.5F, 0.0F, -3.0F, 7.0F, 1.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(13.676F, -7.5915F, -5.6009F, -2.2831F, 1.2217F, -1.5708F));
		osso(p, "cabeca", "cabeca_r172", CubeListBuilder.create().texOffs(260, 475).addBox(-3.5F, 0.0F, -3.0F, 7.0F, 1.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(13.676F, -4.5073F, -1.9252F, -2.2831F, 0.5236F, -1.5708F));
		osso(p, "cabeca", "cabeca_r173", CubeListBuilder.create().texOffs(286, 475).addBox(-3.5F, 0.0F, -3.0F, 7.0F, 1.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(13.676F, 0.2181F, -1.092F, -2.2831F, -0.1745F, -1.5708F));
		osso(p, "cabeca", "cabeca_r174", CubeListBuilder.create().texOffs(312, 475).addBox(-3.5F, 0.0F, -3.0F, 7.0F, 1.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(13.676F, 4.3734F, -3.4912F, -2.2831F, -0.8727F, -1.5708F));
		osso(p, "cabeca", "cabeca_r175", CubeListBuilder.create().texOffs(338, 475).addBox(-3.5F, 0.0F, -3.0F, 7.0F, 1.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(13.676F, 6.0145F, -8.0F, 2.4293F, -1.5708F, 0.0F));
		osso(p, "cabeca", "cabeca_r176", CubeListBuilder.create().texOffs(364, 475).addBox(-3.5F, 0.0F, -3.0F, 7.0F, 1.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(13.676F, 4.3734F, -12.5088F, 0.8585F, -0.8727F, 1.5708F));
		osso(p, "cabeca", "cabeca_r177", CubeListBuilder.create().texOffs(390, 475).addBox(-3.5F, 0.0F, -3.0F, 7.0F, 1.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(13.676F, 0.2181F, -14.908F, 0.8585F, -0.1745F, 1.5708F));
		osso(p, "cabeca", "cabeca_r178", CubeListBuilder.create().texOffs(416, 475).addBox(-3.5F, 0.0F, -3.0F, 7.0F, 1.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(13.676F, -4.5073F, -14.0748F, 0.8585F, 0.5236F, 1.5708F));
		osso(p, "cabeca", "cabeca_r179", CubeListBuilder.create().texOffs(442, 475).addBox(-3.5F, 0.0F, -3.0F, 7.0F, 1.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(13.676F, -7.5915F, -10.3991F, 0.8585F, 1.2217F, 1.5708F));
		osso(p, "cabeca", "cabeca_r180", CubeListBuilder.create().texOffs(264, 482).addBox(-2.5F, 0.0F, -3.0F, 5.0F, 1.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(16.2521F, -3.6798F, -7.0246F, -2.8607F, 1.2217F, -1.5708F));
		osso(p, "cabeca", "cabeca_r181", CubeListBuilder.create().texOffs(286, 482).addBox(-2.5F, 0.0F, -3.0F, 5.0F, 1.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(16.2521F, -2.4259F, -5.5303F, -2.8607F, 0.5236F, -1.5708F));
		osso(p, "cabeca", "cabeca_r182", CubeListBuilder.create().texOffs(308, 482).addBox(-2.5F, 0.0F, -3.0F, 5.0F, 1.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(16.2521F, -0.5048F, -5.1916F, -2.8607F, -0.1745F, -1.5708F));
		osso(p, "cabeca", "cabeca_r183", CubeListBuilder.create().texOffs(330, 482).addBox(-2.5F, 0.0F, -3.0F, 5.0F, 1.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(16.2521F, 1.1846F, -6.1669F, -2.8607F, -0.8727F, -1.5708F));
		osso(p, "cabeca", "cabeca_r184", CubeListBuilder.create().texOffs(352, 482).addBox(-2.5F, 0.0F, -3.0F, 5.0F, 1.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(16.2521F, 1.8518F, -8.0F, 1.8516F, -1.5708F, 0.0F));
		osso(p, "cabeca", "cabeca_r185", CubeListBuilder.create().texOffs(374, 482).addBox(-2.5F, 0.0F, -3.0F, 5.0F, 1.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(16.2521F, 1.1846F, -9.8331F, 0.2808F, -0.8727F, 1.5708F));
		osso(p, "cabeca", "cabeca_r186", CubeListBuilder.create().texOffs(396, 482).addBox(-2.5F, 0.0F, -3.0F, 5.0F, 1.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(16.2521F, -0.5048F, -10.8084F, 0.2808F, -0.1745F, 1.5708F));
		osso(p, "cabeca", "cabeca_r187", CubeListBuilder.create().texOffs(418, 482).addBox(-2.5F, 0.0F, -3.0F, 5.0F, 1.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(16.2521F, -2.4259F, -10.4697F, 0.2808F, 0.5236F, 1.5708F));
		osso(p, "cabeca", "cabeca_r188", CubeListBuilder.create().texOffs(440, 482).addBox(-2.5F, 0.0F, -3.0F, 5.0F, 1.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(16.2521F, -3.6798F, -8.9754F, 0.2808F, 1.2217F, 1.5708F));
		osso(p, "cabeca", "cabeca_r189", CubeListBuilder.create().texOffs(198, 495).addBox(-2.0F, 0.0F, -2.5F, 4.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(3.5681F, -3.1731F, -7.2939F, -0.3542F, 1.2566F, -1.5708F));
		osso(p, "cabeca", "cabeca_r190", CubeListBuilder.create().texOffs(216, 495).addBox(-2.0F, 0.0F, -2.5F, 4.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(3.5681F, -2.3431F, -6.1514F, -0.3542F, 0.6283F, -1.5708F));
		osso(p, "cabeca", "cabeca_r191", CubeListBuilder.create().texOffs(234, 495).addBox(-2.0F, 0.0F, -2.5F, 4.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(3.5681F, -1.0F, -5.715F, -0.3542F, 0.0F, -1.5708F));
		osso(p, "cabeca", "cabeca_r192", CubeListBuilder.create().texOffs(252, 495).addBox(-2.0F, 0.0F, -2.5F, 4.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(3.5681F, 0.3431F, -6.1514F, -0.3542F, -0.6283F, -1.5708F));
		osso(p, "cabeca", "cabeca_r193", CubeListBuilder.create().texOffs(270, 495).addBox(-2.0F, 0.0F, -2.5F, 4.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(3.5681F, 1.1731F, -7.2939F, -0.3542F, -1.2566F, -1.5708F));
		osso(p, "cabeca", "cabeca_r194", CubeListBuilder.create().texOffs(288, 495).addBox(-2.0F, 0.0F, -2.5F, 4.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(3.5681F, 1.1731F, -8.7061F, 2.7874F, -1.2566F, 1.5708F));
		osso(p, "cabeca", "cabeca_r195", CubeListBuilder.create().texOffs(306, 495).addBox(-2.0F, 0.0F, -2.5F, 4.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(3.5681F, 0.3431F, -9.8486F, 2.7874F, -0.6283F, 1.5708F));
		osso(p, "cabeca", "cabeca_r196", CubeListBuilder.create().texOffs(324, 495).addBox(-2.0F, 0.0F, -2.5F, 4.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(3.5681F, -1.0F, -10.285F, 2.7874F, 0.0F, 1.5708F));
		osso(p, "cabeca", "cabeca_r197", CubeListBuilder.create().texOffs(342, 495).addBox(-2.0F, 0.0F, -2.5F, 4.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(3.5681F, -2.3431F, -9.8486F, 2.7874F, 0.6283F, 1.5708F));
		osso(p, "cabeca", "cabeca_r198", CubeListBuilder.create().texOffs(360, 495).addBox(-2.0F, 0.0F, -2.5F, 4.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(3.5681F, -3.1731F, -8.7061F, 2.7874F, 1.2566F, 1.5708F));
	}

	private static void parte5(Map<String, PartDefinition> p) {
		osso(p, "cabeca", "cabeca_r199", CubeListBuilder.create().texOffs(496, 489).addBox(-2.5F, 0.0F, -2.5F, 5.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(6.2139F, -6.3452F, -6.2632F, -0.9779F, 1.2566F, -1.5708F));
		osso(p, "cabeca", "cabeca_r200", CubeListBuilder.create().texOffs(516, 489).addBox(-2.5F, 0.0F, -2.5F, 5.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(6.2139F, -4.3035F, -3.4531F, -0.9779F, 0.6283F, -1.5708F));
		osso(p, "cabeca", "cabeca_r201", CubeListBuilder.create().texOffs(536, 489).addBox(-2.5F, 0.0F, -2.5F, 5.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(6.2139F, -1.0F, -2.3797F, -0.9779F, 0.0F, -1.5708F));
		osso(p, "cabeca", "cabeca_r202", CubeListBuilder.create().texOffs(556, 489).addBox(-2.5F, 0.0F, -2.5F, 5.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(6.2139F, 2.3035F, -3.4531F, -0.9779F, -0.6283F, -1.5708F));
		osso(p, "cabeca", "cabeca_r203", CubeListBuilder.create().texOffs(576, 489).addBox(-2.5F, 0.0F, -2.5F, 5.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(6.2139F, 4.3452F, -6.2632F, -0.9779F, -1.2566F, -1.5708F));
		osso(p, "cabeca", "cabeca_r204", CubeListBuilder.create().texOffs(596, 489).addBox(-2.5F, 0.0F, -2.5F, 5.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(6.2139F, 4.3452F, -9.7368F, 2.1636F, -1.2566F, 1.5708F));
		osso(p, "cabeca", "cabeca_r205", CubeListBuilder.create().texOffs(616, 489).addBox(-2.5F, 0.0F, -2.5F, 5.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(6.2139F, 2.3035F, -12.5469F, 2.1636F, -0.6283F, 1.5708F));
		osso(p, "cabeca", "cabeca_r206", CubeListBuilder.create().texOffs(636, 489).addBox(-2.5F, 0.0F, -2.5F, 5.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(6.2139F, -1.0F, -13.6203F, 2.1636F, 0.0F, 1.5708F));
		osso(p, "cabeca", "cabeca_r207", CubeListBuilder.create().texOffs(656, 489).addBox(-2.5F, 0.0F, -2.5F, 5.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(6.2139F, -4.3035F, -12.5469F, 2.1636F, 0.6283F, 1.5708F));
		osso(p, "cabeca", "cabeca_r208", CubeListBuilder.create().texOffs(676, 489).addBox(-2.5F, 0.0F, -2.5F, 5.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(6.2139F, -6.3452F, -9.7368F, 2.1636F, 1.2566F, 1.5708F));
		osso(p, "cabeca", "cabeca_r209", CubeListBuilder.create().texOffs(462, 482).addBox(-2.5F, 0.0F, -3.0F, 5.0F, 1.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(10.4F, -7.5504F, -5.8716F, -1.5708F, 1.2566F, -1.5708F));
		osso(p, "cabeca", "cabeca_r210", CubeListBuilder.create().texOffs(484, 482).addBox(-2.5F, 0.0F, -3.0F, 5.0F, 1.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(10.4F, -5.0484F, -2.4279F, -1.5708F, 0.6283F, -1.5708F));
		osso(p, "cabeca", "cabeca_r211", CubeListBuilder.create().texOffs(506, 482).addBox(-2.5F, 0.0F, -3.0F, 5.0F, 1.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(10.4F, -1.0F, -1.1125F, -1.5708F, 0.0F, -1.5708F));
		osso(p, "cabeca", "cabeca_r212", CubeListBuilder.create().texOffs(528, 482).addBox(-2.5F, 0.0F, -3.0F, 5.0F, 1.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(10.4F, 3.0484F, -2.4279F, -1.5708F, -0.6283F, -1.5708F));
		osso(p, "cabeca", "cabeca_r213", CubeListBuilder.create().texOffs(550, 482).addBox(-2.5F, 0.0F, -3.0F, 5.0F, 1.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(10.4F, 5.5504F, -5.8716F, -1.5708F, -1.2566F, -1.5708F));
		osso(p, "cabeca", "cabeca_r214", CubeListBuilder.create().texOffs(572, 482).addBox(-2.5F, 0.0F, -3.0F, 5.0F, 1.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(10.4F, 5.5504F, -10.1284F, 1.5708F, -1.2566F, 1.5708F));
		osso(p, "cabeca", "cabeca_r215", CubeListBuilder.create().texOffs(594, 482).addBox(-2.5F, 0.0F, -3.0F, 5.0F, 1.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(10.4F, 3.0484F, -13.5721F, 1.5708F, -0.6283F, 1.5708F));
		osso(p, "cabeca", "cabeca_r216", CubeListBuilder.create().texOffs(616, 482).addBox(-2.5F, 0.0F, -3.0F, 5.0F, 1.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(10.4F, -1.0F, -14.8875F, 1.5708F, 0.0F, 1.5708F));
		osso(p, "cabeca", "cabeca_r217", CubeListBuilder.create().texOffs(638, 482).addBox(-2.5F, 0.0F, -3.0F, 5.0F, 1.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(10.4F, -5.0484F, -13.5721F, 1.5708F, 0.6283F, 1.5708F));
		osso(p, "cabeca", "cabeca_r218", CubeListBuilder.create().texOffs(660, 482).addBox(-2.5F, 0.0F, -3.0F, 5.0F, 1.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(10.4F, -7.5504F, -10.1284F, 1.5708F, 1.2566F, 1.5708F));
		osso(p, "cabeca", "cabeca_r219", CubeListBuilder.create().texOffs(696, 489).addBox(-2.5F, 0.0F, -2.5F, 5.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(14.5861F, -6.3452F, -6.2632F, -2.1636F, 1.2566F, -1.5708F));
		osso(p, "cabeca", "cabeca_r220", CubeListBuilder.create().texOffs(716, 489).addBox(-2.5F, 0.0F, -2.5F, 5.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(14.5861F, -4.3035F, -3.4531F, -2.1636F, 0.6283F, -1.5708F));
		osso(p, "cabeca", "cabeca_r221", CubeListBuilder.create().texOffs(736, 489).addBox(-2.5F, 0.0F, -2.5F, 5.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(14.5861F, -1.0F, -2.3797F, -2.1636F, 0.0F, -1.5708F));
		osso(p, "cabeca", "cabeca_r222", CubeListBuilder.create().texOffs(756, 489).addBox(-2.5F, 0.0F, -2.5F, 5.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(14.5861F, 2.3035F, -3.4531F, -2.1636F, -0.6283F, -1.5708F));
		osso(p, "cabeca", "cabeca_r223", CubeListBuilder.create().texOffs(776, 489).addBox(-2.5F, 0.0F, -2.5F, 5.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(14.5861F, 4.3452F, -6.2632F, -2.1636F, -1.2566F, -1.5708F));
		osso(p, "cabeca", "cabeca_r224", CubeListBuilder.create().texOffs(796, 489).addBox(-2.5F, 0.0F, -2.5F, 5.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(14.5861F, 4.3452F, -9.7368F, 0.9779F, -1.2566F, 1.5708F));
		osso(p, "cabeca", "cabeca_r225", CubeListBuilder.create().texOffs(816, 489).addBox(-2.5F, 0.0F, -2.5F, 5.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(14.5861F, 2.3035F, -12.5469F, 0.9779F, -0.6283F, 1.5708F));
		osso(p, "cabeca", "cabeca_r226", CubeListBuilder.create().texOffs(836, 489).addBox(-2.5F, 0.0F, -2.5F, 5.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(14.5861F, -1.0F, -13.6203F, 0.9779F, 0.0F, 1.5708F));
		osso(p, "cabeca", "cabeca_r227", CubeListBuilder.create().texOffs(856, 489).addBox(-2.5F, 0.0F, -2.5F, 5.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(14.5861F, -4.3035F, -12.5469F, 0.9779F, 0.6283F, 1.5708F));
		osso(p, "cabeca", "cabeca_r228", CubeListBuilder.create().texOffs(876, 489).addBox(-2.5F, 0.0F, -2.5F, 5.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(14.5861F, -6.3452F, -9.7368F, 0.9779F, 1.2566F, 1.5708F));
		osso(p, "cabeca", "cabeca_r229", CubeListBuilder.create().texOffs(378, 495).addBox(-2.0F, 0.0F, -2.5F, 4.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(17.2319F, -3.1731F, -7.2939F, -2.7874F, 1.2566F, -1.5708F));
		osso(p, "cabeca", "cabeca_r230", CubeListBuilder.create().texOffs(396, 495).addBox(-2.0F, 0.0F, -2.5F, 4.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(17.2319F, -2.3431F, -6.1514F, -2.7874F, 0.6283F, -1.5708F));
		osso(p, "cabeca", "cabeca_r231", CubeListBuilder.create().texOffs(414, 495).addBox(-2.0F, 0.0F, -2.5F, 4.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(17.2319F, -1.0F, -5.715F, -2.7874F, 0.0F, -1.5708F));
		osso(p, "cabeca", "cabeca_r232", CubeListBuilder.create().texOffs(432, 495).addBox(-2.0F, 0.0F, -2.5F, 4.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(17.2319F, 0.3431F, -6.1514F, -2.7874F, -0.6283F, -1.5708F));
		osso(p, "cabeca", "cabeca_r233", CubeListBuilder.create().texOffs(450, 495).addBox(-2.0F, 0.0F, -2.5F, 4.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(17.2319F, 1.1731F, -7.2939F, -2.7874F, -1.2566F, -1.5708F));
		osso(p, "cabeca", "cabeca_r234", CubeListBuilder.create().texOffs(468, 495).addBox(-2.0F, 0.0F, -2.5F, 4.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(17.2319F, 1.1731F, -8.7061F, 0.3542F, -1.2566F, 1.5708F));
		osso(p, "cabeca", "cabeca_r235", CubeListBuilder.create().texOffs(486, 495).addBox(-2.0F, 0.0F, -2.5F, 4.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(17.2319F, 0.3431F, -9.8486F, 0.3542F, -0.6283F, 1.5708F));
		osso(p, "cabeca", "cabeca_r236", CubeListBuilder.create().texOffs(504, 495).addBox(-2.0F, 0.0F, -2.5F, 4.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(17.2319F, -1.0F, -10.285F, 0.3542F, 0.0F, 1.5708F));
		osso(p, "cabeca", "cabeca_r237", CubeListBuilder.create().texOffs(522, 495).addBox(-2.0F, 0.0F, -2.5F, 4.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(17.2319F, -2.3431F, -9.8486F, 0.3542F, 0.6283F, 1.5708F));
		osso(p, "cabeca", "cabeca_r238", CubeListBuilder.create().texOffs(540, 495).addBox(-2.0F, 0.0F, -2.5F, 4.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(17.2319F, -3.1731F, -8.7061F, 0.3542F, 1.2566F, 1.5708F));
	}

	private static void parte6(Map<String, PartDefinition> p) {
		osso(p, "cabeca", "cabeca_r239", CubeListBuilder.create().texOffs(940, 411).addBox(-2.5F, 0.0F, -5.5F, 5.0F, 1.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.918F, 0.4498F, -25.5185F, 2.8945F, 0.0498F, -0.5214F));
		osso(p, "cabeca", "cabeca_r240", CubeListBuilder.create().texOffs(972, 411).addBox(-2.5F, 0.0F, -5.5F, 5.0F, 1.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.836F, -1.1323F, -25.6767F, 2.8081F, 0.0997F, -1.5708F));
		osso(p, "cabeca", "cabeca_r241", CubeListBuilder.create().texOffs(0, 424).addBox(-2.5F, 0.0F, -5.5F, 5.0F, 1.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.918F, -2.7144F, -25.8349F, 2.7217F, 0.0498F, -2.6201F));
		osso(p, "cabeca", "cabeca_r242", CubeListBuilder.create().texOffs(32, 424).addBox(-2.5F, 0.0F, -5.5F, 5.0F, 1.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.918F, -2.7144F, -25.8349F, 2.7217F, -0.0498F, 2.6201F));
		osso(p, "cabeca", "cabeca_r243", CubeListBuilder.create().texOffs(64, 424).addBox(-2.5F, 0.0F, -5.5F, 5.0F, 1.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.836F, -1.1323F, -25.6767F, 2.8081F, -0.0997F, 1.5708F));
		osso(p, "cabeca", "cabeca_r244", CubeListBuilder.create().texOffs(96, 424).addBox(-2.5F, 0.0F, -5.5F, 5.0F, 1.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.918F, 0.4498F, -25.5185F, 2.8945F, -0.0498F, 0.5214F));
		osso(p, "cabeca", "cabeca_r245", CubeListBuilder.create().texOffs(128, 424).addBox(-2.5F, 0.0F, -5.5F, 5.0F, 1.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.918F, 2.7144F, -25.8349F, 2.7217F, -0.0498F, -0.5214F));
		osso(p, "cabeca", "cabeca_r246", CubeListBuilder.create().texOffs(160, 424).addBox(-2.5F, 0.0F, -5.5F, 5.0F, 1.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.836F, 1.1323F, -25.6767F, 2.8081F, -0.0997F, -1.5708F));
		osso(p, "cabeca", "cabeca_r247", CubeListBuilder.create().texOffs(192, 424).addBox(-2.5F, 0.0F, -5.5F, 5.0F, 1.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.918F, -0.4498F, -25.5185F, 2.8945F, -0.0498F, -2.6201F));
		osso(p, "cabeca", "cabeca_r248", CubeListBuilder.create().texOffs(224, 424).addBox(-2.5F, 0.0F, -5.5F, 5.0F, 1.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.918F, -0.4498F, -25.5185F, 2.8945F, 0.0498F, 2.6201F));
		osso(p, "cabeca", "cabeca_r249", CubeListBuilder.create().texOffs(256, 424).addBox(-2.5F, 0.0F, -5.5F, 5.0F, 1.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.836F, 1.1323F, -25.6767F, 2.8081F, 0.0997F, 1.5708F));
		osso(p, "cabeca", "cabeca_r250", CubeListBuilder.create().texOffs(288, 424).addBox(-2.5F, 0.0F, -5.5F, 5.0F, 1.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.918F, 2.7144F, -25.8349F, 2.7217F, 0.0498F, 0.5214F));
		osso(p, "cabeca", "sifao1", CubeListBuilder.create(), PartPose.offset(0.0F, 13.0F, 0.0F));
		osso(p, "sifao1", "sifao1_r1", CubeListBuilder.create().texOffs(988, 384).addBox(-3.0F, 0.0F, -5.5F, 6.0F, 1.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-3.5572F, -0.6565F, -5.4732F, 2.7874F, -0.272F, 2.2762F));
		osso(p, "sifao1", "sifao1_r2", CubeListBuilder.create().texOffs(988, 398).addBox(-3.0F, 0.0F, -5.5F, 6.0F, 1.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-4.4358F, 2.9481F, -4.1527F, -3.1265F, -0.3419F, 1.3317F));
		osso(p, "sifao1", "sifao1_r3", CubeListBuilder.create().texOffs(740, 411).addBox(-3.0F, 0.0F, -5.5F, 6.0F, 1.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.9741F, 5.8388F, -3.0937F, -2.8435F, -0.1495F, 0.4237F));
		osso(p, "sifao1", "sifao1_r4", CubeListBuilder.create().texOffs(774, 411).addBox(-3.0F, 0.0F, -5.5F, 6.0F, 1.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.9741F, 5.8388F, -3.0937F, -2.8435F, 0.1495F, -0.4237F));
		osso(p, "sifao1", "sifao1_r5", CubeListBuilder.create().texOffs(808, 411).addBox(-3.0F, 0.0F, -5.5F, 6.0F, 1.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(4.4358F, 2.9481F, -4.1527F, -3.1265F, 0.3419F, -1.3317F));
		osso(p, "sifao1", "sifao1_r6", CubeListBuilder.create().texOffs(842, 411).addBox(-3.0F, 0.0F, -5.5F, 6.0F, 1.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(3.5572F, -0.6565F, -5.4732F, 2.7874F, 0.272F, -2.2762F));
		osso(p, "sifao1", "sifao1_r7", CubeListBuilder.create().texOffs(984, 424).addBox(-3.0F, 0.0F, -5.0F, 6.0F, 1.0F, 10.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -2.2607F, -6.0609F, 2.631F, 0.0F, 3.1416F));
		osso(p, "sifao1", "sifao1_r8", CubeListBuilder.create().texOffs(792, 436).addBox(-3.0F, 0.0F, -5.0F, 6.0F, 1.0F, 10.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.8881F, 2.2502F, -13.9575F, 2.9698F, -0.1562F, 2.2554F));
		osso(p, "sifao1", "sifao1_r9", CubeListBuilder.create().texOffs(824, 436).addBox(-3.0F, 0.0F, -5.0F, 6.0F, 1.0F, 10.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-3.6014F, 5.303F, -13.3367F, 3.0691F, -0.1955F, 1.3413F));
		osso(p, "sifao1", "sifao1_r10", CubeListBuilder.create().texOffs(876, 411).addBox(-2.5F, 0.0F, -5.5F, 5.0F, 1.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.6028F, 7.7511F, -12.8389F, -3.1301F, -0.0863F, 0.4397F));
		osso(p, "sifao1", "sifao1_r11", CubeListBuilder.create().texOffs(908, 411).addBox(-2.5F, 0.0F, -5.5F, 5.0F, 1.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.6028F, 7.7511F, -12.8389F, -3.1301F, 0.0863F, -0.4397F));
		osso(p, "sifao1", "sifao1_r12", CubeListBuilder.create().texOffs(856, 436).addBox(-3.0F, 0.0F, -5.0F, 6.0F, 1.0F, 10.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(3.6014F, 5.303F, -13.3367F, 3.0691F, 0.1955F, -1.3413F));
		osso(p, "sifao1", "sifao1_r13", CubeListBuilder.create().texOffs(888, 436).addBox(-3.0F, 0.0F, -5.0F, 6.0F, 1.0F, 10.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.8881F, 2.2502F, -13.9575F, 2.9698F, 0.1562F, -2.2554F));
		osso(p, "sifao1", "sifao1_r14", CubeListBuilder.create().texOffs(994, 0).addBox(-2.5F, 0.0F, -4.5F, 5.0F, 1.0F, 9.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.8915F, -14.2337F, 2.9303F, 0.0F, 3.1416F));
		osso(p, "cabeca", "bracos", CubeListBuilder.create(), PartPose.offset(0.0F, 0.0F, -18.0F));
		osso(p, "bracos", "braco1_1", CubeListBuilder.create(), PartPose.offset(-6.4672F, -2.6788F, -1.0F));
		osso(p, "braco1_1", "braco1_1_r1", CubeListBuilder.create().texOffs(980, 228).addBox(-3.5F, 0.0F, -7.5F, 7.0F, 1.0F, 15.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.4298F, -5.0593F, -5.5868F, 3.0445F, -0.615F, -2.4653F));
		osso(p, "braco1_1", "braco1_1_r2", CubeListBuilder.create().texOffs(900, 244).addBox(-3.5F, 0.0F, -7.5F, 7.0F, 1.0F, 15.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-4.9611F, -4.8497F, -3.6418F, -2.5673F, -0.2037F, 2.4885F));
		osso(p, "braco1_1", "braco1_1_r3", CubeListBuilder.create().texOffs(944, 244).addBox(-3.5F, 0.0F, -7.5F, 7.0F, 1.0F, 15.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-6.5129F, -1.1702F, -4.2647F, -2.725F, 0.4686F, 1.395F));
		osso(p, "braco1_1", "braco1_1_r4", CubeListBuilder.create().texOffs(0, 260).addBox(-3.5F, 0.0F, -7.5F, 7.0F, 1.0F, 15.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-3.9406F, 0.8944F, -6.5948F, 2.725F, 0.5027F, -0.0593F));
		osso(p, "braco1_1", "braco1_1_r5", CubeListBuilder.create().texOffs(660, 260).addBox(-3.0F, 0.0F, -7.5F, 6.0F, 1.0F, 15.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.799F, -1.5093F, -7.4119F, 2.456F, -0.1547F, -1.1717F));
		osso(p, "braco1_1", "braco1_2", CubeListBuilder.create(), PartPose.offset(-7.0573F, -4.6776F, -11.0F));
		osso(p, "braco1_2", "braco1_2_r1", CubeListBuilder.create().texOffs(702, 260).addBox(-3.0F, 0.0F, -7.5F, 6.0F, 1.0F, 15.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.1478F, -4.0076F, -4.8044F, -3.1199F, -0.4583F, -2.4641F));
		osso(p, "braco1_2", "braco1_2_r2", CubeListBuilder.create().texOffs(142, 177).addBox(-3.0F, 0.0F, -8.0F, 6.0F, 1.0F, 16.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-3.0109F, -3.996F, -3.6449F, -2.6906F, -0.1152F, 2.5367F));
		osso(p, "braco1_2", "braco1_2_r3", CubeListBuilder.create().texOffs(186, 177).addBox(-3.0F, 0.0F, -8.0F, 6.0F, 1.0F, 16.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-4.3201F, -0.9187F, -4.1761F, -2.9053F, 0.3786F, 1.3643F));
		osso(p, "braco1_2", "braco1_2_r4", CubeListBuilder.create().texOffs(210, 276).addBox(-2.5F, 0.0F, -7.5F, 5.0F, 1.0F, 15.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.9704F, 0.9716F, -5.6638F, 2.7784F, 0.3518F, -0.0037F));
		osso(p, "braco1_2", "braco1_2_r5", CubeListBuilder.create().texOffs(888, 324).addBox(-3.0F, 0.0F, -7.0F, 6.0F, 1.0F, 14.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.7909F, -0.9374F, -6.0521F, 2.6633F, -0.1575F, -1.1686F));
	}

	private static void parte7(Map<String, PartDefinition> p) {
		osso(p, "braco1_2", "braco1_3", CubeListBuilder.create(), PartPose.offset(-3.979F, -4.0569F, -11.0F));
		osso(p, "braco1_3", "braco1_3_r1", CubeListBuilder.create().texOffs(968, 324).addBox(-2.5F, 0.0F, -7.0F, 5.0F, 1.0F, 14.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.1406F, -2.5515F, -4.7181F, -3.1151F, -0.2185F, -2.4649F));
		osso(p, "braco1_3", "braco1_3_r2", CubeListBuilder.create().texOffs(0, 340).addBox(-2.5F, 0.0F, -7.0F, 5.0F, 1.0F, 14.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.6916F, -2.6568F, -4.268F, -2.9654F, -0.0378F, 2.5615F));
		osso(p, "braco1_3", "braco1_3_r3", CubeListBuilder.create().texOffs(38, 340).addBox(-2.5F, 0.0F, -7.0F, 5.0F, 1.0F, 14.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.754F, 0.0005F, -4.5422F, -3.0935F, 0.1942F, 1.3232F));
		osso(p, "braco1_3", "braco1_3_r4", CubeListBuilder.create().texOffs(954, 370).addBox(-2.5F, 0.0F, -6.5F, 5.0F, 1.0F, 13.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.5783F, 1.7481F, -5.1618F, 2.9552F, 0.1575F, 0.0372F));
		osso(p, "braco1_3", "braco1_3_r5", CubeListBuilder.create().texOffs(0, 384).addBox(-2.5F, 0.0F, -6.5F, 5.0F, 1.0F, 13.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.8287F, 0.1709F, -5.2705F, 2.9451F, -0.0955F, -1.1905F));
		osso(p, "braco1_3", "braco1_4", CubeListBuilder.create(), PartPose.offset(-1.1521F, -1.6851F, -11.0F));
		osso(p, "braco1_4", "braco1_4_r1", CubeListBuilder.create().texOffs(76, 340).addBox(-2.5F, 0.0F, -7.0F, 5.0F, 1.0F, 14.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.1901F, -1.3742F, -4.8318F, 3.081F, -0.0498F, -2.4709F));
		osso(p, "braco1_4", "braco1_4_r2", CubeListBuilder.create().texOffs(342, 340).addBox(-2.0F, 0.0F, -7.0F, 4.0F, 1.0F, 14.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.2089F, -1.476F, -4.6804F, 3.1136F, -0.0521F, 2.5557F));
		osso(p, "braco1_4", "braco1_4_r3", CubeListBuilder.create().texOffs(114, 340).addBox(-2.5F, 0.0F, -7.0F, 5.0F, 1.0F, 14.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.0473F, 0.774F, -4.6292F, -3.1355F, 0.0176F, 1.2991F));
		osso(p, "braco1_4", "braco1_4_r4", CubeListBuilder.create().texOffs(36, 384).addBox(-2.5F, 0.0F, -6.5F, 5.0F, 1.0F, 13.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.1664F, 2.2664F, -4.7489F, 3.1379F, 0.063F, 0.0424F));
		osso(p, "braco1_4", "braco1_4_r5", CubeListBuilder.create().texOffs(242, 384).addBox(-2.0F, 0.0F, -6.5F, 4.0F, 1.0F, 13.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.8345F, 0.9387F, -4.8741F, 3.0966F, 0.0213F, -1.2141F));
		osso(p, "braco1_4", "braco1_5", CubeListBuilder.create(), PartPose.offset(-0.2548F, 0.3616F, -11.0F));
		osso(p, "braco1_5", "braco1_5_r1", CubeListBuilder.create().texOffs(378, 340).addBox(-2.0F, 0.0F, -7.0F, 4.0F, 1.0F, 14.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.5101F, -0.7635F, -4.9759F, 2.978F, -0.0186F, -2.4714F));
		osso(p, "braco1_5", "braco1_5_r2", CubeListBuilder.create().texOffs(414, 340).addBox(-2.0F, 0.0F, -7.0F, 4.0F, 1.0F, 14.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.4303F, -0.8517F, -4.7926F, 3.0848F, -0.1338F, 2.5551F));
		osso(p, "braco1_5", "braco1_5_r3", CubeListBuilder.create().texOffs(276, 384).addBox(-2.0F, 0.0F, -6.5F, 4.0F, 1.0F, 13.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.0946F, 0.9672F, -4.5548F, -3.0488F, -0.0638F, 1.2927F));
		osso(p, "braco1_5", "braco1_5_r4", CubeListBuilder.create().texOffs(450, 340).addBox(-2.0F, 0.0F, -7.0F, 4.0F, 1.0F, 14.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.5648F, 2.1795F, -4.5912F, -3.0632F, 0.0941F, 0.0454F));
		osso(p, "braco1_5", "braco1_5_r5", CubeListBuilder.create().texOffs(486, 340).addBox(-2.0F, 0.0F, -7.0F, 4.0F, 1.0F, 14.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.045F, 1.1099F, -4.8514F, 3.0608F, 0.1222F, -1.2206F));
		osso(p, "braco1_5", "braco1_6", CubeListBuilder.create(), PartPose.offset(-1.1062F, 1.1599F, -11.0F));
		osso(p, "braco1_6", "braco1_6_r1", CubeListBuilder.create().texOffs(954, 340).addBox(-1.5F, 0.0F, -7.0F, 3.0F, 1.0F, 14.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.15F, -0.2772F, -5.0246F, 2.8933F, -0.0188F, -2.4715F));
		osso(p, "braco1_6", "braco1_6_r2", CubeListBuilder.create().texOffs(988, 340).addBox(-1.5F, 0.0F, -7.0F, 3.0F, 1.0F, 14.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.6485F, -0.353F, -4.8211F, 3.097F, -0.2F, 2.5581F));
		osso(p, "braco1_6", "braco1_6_r3", CubeListBuilder.create().texOffs(0, 355).addBox(-1.5F, 0.0F, -7.0F, 3.0F, 1.0F, 14.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.1536F, 1.0456F, -4.5379F, -2.955F, -0.1042F, 1.2873F));
		osso(p, "braco1_6", "braco1_6_r4", CubeListBuilder.create().texOffs(522, 340).addBox(-2.0F, 0.0F, -7.0F, 4.0F, 1.0F, 14.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.9673F, 1.9856F, -4.5663F, -3.0174F, 0.1348F, 0.0505F));
		osso(p, "braco1_6", "braco1_6_r5", CubeListBuilder.create().texOffs(34, 355).addBox(-1.5F, 0.0F, -7.0F, 3.0F, 1.0F, 14.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.271F, 1.1681F, -4.8671F, 2.9955F, 0.1882F, -1.2242F));
		osso(p, "braco1_6", "braco1_7", CubeListBuilder.create(), PartPose.offset(-2.0722F, 1.6133F, -11.0F));
		osso(p, "braco1_7", "braco1_7_r1", CubeListBuilder.create().texOffs(68, 355).addBox(-1.5F, 0.0F, -7.0F, 3.0F, 1.0F, 14.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.1364F, 0.3563F, -4.9473F, 2.8876F, 0.0797F, -2.49F));
		osso(p, "braco1_7", "braco1_7_r2", CubeListBuilder.create().texOffs(102, 355).addBox(-1.5F, 0.0F, -7.0F, 3.0F, 1.0F, 14.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.9439F, 0.3207F, -4.8941F, 2.9967F, -0.1594F, 2.5506F));
		osso(p, "braco1_7", "braco1_7_r3", CubeListBuilder.create().texOffs(136, 355).addBox(-1.5F, 0.0F, -7.0F, 3.0F, 1.0F, 14.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.3033F, 1.3223F, -4.6685F, -3.0126F, -0.1784F, 1.2782F));
		osso(p, "braco1_7", "braco1_7_r4", CubeListBuilder.create().texOffs(170, 355).addBox(-1.5F, 0.0F, -7.0F, 3.0F, 1.0F, 14.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.445F, 1.977F, -4.5823F, -2.9535F, 0.0491F, 0.0329F));
		osso(p, "braco1_7", "braco1_7_r5", CubeListBuilder.create().texOffs(204, 355).addBox(-1.5F, 0.0F, -7.0F, 3.0F, 1.0F, 14.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.4448F, 1.3799F, -4.7545F, 3.0928F, 0.2089F, -1.2263F));
		osso(p, "braco1_7", "braco1_8", CubeListBuilder.create(), PartPose.offset(-1.0519F, 2.4098F, -11.0F));
		osso(p, "braco1_8", "braco1_8_r1", CubeListBuilder.create().texOffs(238, 355).addBox(-1.5F, 0.0F, -7.0F, 3.0F, 1.0F, 14.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.5666F, 0.7838F, -4.8386F, 3.039F, 0.2393F, -2.5146F));
		osso(p, "braco1_8", "braco1_8_r2", CubeListBuilder.create().texOffs(272, 355).addBox(-1.5F, 0.0F, -7.0F, 3.0F, 1.0F, 14.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.9022F, 0.7859F, -4.9209F, 2.7977F, -0.0381F, 2.5289F));
		osso(p, "braco1_8", "braco1_8_r3", CubeListBuilder.create().texOffs(992, 292).addBox(-1.0F, 0.0F, -7.0F, 2.0F, 1.0F, 14.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.68F, 1.407F, -4.7973F, 2.9938F, -0.2632F, 1.2757F));
		osso(p, "braco1_8", "braco1_8_r4", CubeListBuilder.create().texOffs(306, 355).addBox(-1.5F, 0.0F, -7.0F, 3.0F, 1.0F, 14.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.2071F, 1.7889F, -4.6385F, -2.9224F, -0.1233F, -0.0031F));
		osso(p, "braco1_8", "braco1_8_r5", CubeListBuilder.create().texOffs(714, 355).addBox(-1.0F, 0.0F, -7.0F, 2.0F, 1.0F, 14.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.755F, 1.4037F, -4.664F, -2.8925F, 0.1853F, -1.2273F));
		osso(p, "bracos", "braco2_1", CubeListBuilder.create(), PartPose.offset(-1.7119F, -9.3693F, -1.0F));
		osso(p, "braco2_1", "braco2_1_r1", CubeListBuilder.create().texOffs(44, 260).addBox(-3.5F, 0.0F, -7.5F, 7.0F, 1.0F, 15.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.8004F, -3.8564F, -6.2788F, 3.0665F, -0.4665F, -1.6753F));
		osso(p, "braco2_1", "braco2_1_r2", CubeListBuilder.create().texOffs(744, 260).addBox(-3.0F, 0.0F, -7.5F, 6.0F, 1.0F, 15.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.142F, -6.4585F, -4.7038F, -2.6967F, -0.1824F, -2.9837F));
		osso(p, "braco2_1", "braco2_1_r3", CubeListBuilder.create().texOffs(88, 260).addBox(-3.5F, 0.0F, -7.5F, 7.0F, 1.0F, 15.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-3.5511F, -4.8677F, -5.0928F, -2.8398F, 0.3443F, 2.1407F));
	}

	private static void parte8(Map<String, PartDefinition> p) {
		osso(p, "braco2_1", "braco2_1_r4", CubeListBuilder.create().texOffs(132, 260).addBox(-3.5F, 0.0F, -7.5F, 7.0F, 1.0F, 15.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-3.1752F, -1.2824F, -6.9083F, 2.8083F, 0.4005F, 0.7747F));
		osso(p, "braco2_1", "braco2_1_r5", CubeListBuilder.create().texOffs(176, 260).addBox(-3.5F, 0.0F, -7.5F, 7.0F, 1.0F, 15.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.7503F, -0.6574F, -7.6413F, 2.598F, -0.0964F, -0.4067F));
		osso(p, "braco2_1", "braco2_2", CubeListBuilder.create(), PartPose.offset(-1.2134F, -6.8489F, -12.25F));
		osso(p, "braco2_2", "braco2_2_r1", CubeListBuilder.create().texOffs(230, 177).addBox(-3.0F, 0.0F, -8.0F, 6.0F, 1.0F, 16.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.0801F, -1.9009F, -5.7037F, 3.0254F, -0.3223F, -1.6947F));
		osso(p, "braco2_2", "braco2_2_r2", CubeListBuilder.create().texOffs(758, 177).addBox(-2.5F, 0.0F, -8.0F, 5.0F, 1.0F, 16.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.1975F, -4.1703F, -4.6563F, -2.8985F, -0.1862F, -2.9912F));
		osso(p, "braco2_2", "braco2_2_r3", CubeListBuilder.create().texOffs(274, 177).addBox(-3.0F, 0.0F, -8.0F, 6.0F, 1.0F, 16.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-3.2433F, -2.7076F, -4.6897F, -2.9109F, 0.2034F, 2.0902F));
		osso(p, "braco2_2", "braco2_2_r4", CubeListBuilder.create().texOffs(786, 260).addBox(-3.0F, 0.0F, -7.5F, 6.0F, 1.0F, 15.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.8481F, 0.4657F, -5.7577F, 3.0029F, 0.3149F, 0.7836F));
		osso(p, "braco2_2", "braco2_2_r5", CubeListBuilder.create().texOffs(250, 276).addBox(-2.5F, 0.0F, -7.5F, 5.0F, 1.0F, 15.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.4419F, 0.9642F, -6.3844F, 2.7978F, -0.0099F, -0.4477F));
		osso(p, "braco2_2", "braco2_3", CubeListBuilder.create(), PartPose.offset(-1.6682F, -3.5208F, -12.25F));
		osso(p, "braco2_3", "braco2_3_r1", CubeListBuilder.create().texOffs(290, 276).addBox(-2.5F, 0.0F, -7.5F, 5.0F, 1.0F, 15.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.282F, -1.044F, -5.8013F, 2.9479F, -0.1907F, -1.7171F));
		osso(p, "braco2_3", "braco2_3_r2", CubeListBuilder.create().texOffs(330, 276).addBox(-2.5F, 0.0F, -7.5F, 5.0F, 1.0F, 15.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.694F, -3.0122F, -5.0827F, -3.0617F, -0.216F, -3.0029F));
		osso(p, "braco2_3", "braco2_3_r3", CubeListBuilder.create().texOffs(370, 276).addBox(-2.5F, 0.0F, -7.5F, 5.0F, 1.0F, 15.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-3.2248F, -1.673F, -4.8028F, -2.935F, 0.0571F, 2.0443F));
		osso(p, "braco2_3", "braco2_3_r4", CubeListBuilder.create().texOffs(410, 276).addBox(-2.5F, 0.0F, -7.5F, 5.0F, 1.0F, 15.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.8129F, 1.1229F, -5.3485F, -3.124F, 0.2522F, 0.7834F));
		osso(p, "braco2_3", "braco2_3_r5", CubeListBuilder.create().texOffs(450, 276).addBox(-2.5F, 0.0F, -7.5F, 5.0F, 1.0F, 15.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.0275F, 1.5116F, -5.9656F, 2.9119F, 0.0974F, -0.4867F));
		osso(p, "braco2_3", "braco2_4", CubeListBuilder.create(), PartPose.offset(-2.4336F, -1.5372F, -12.25F));
		osso(p, "braco2_4", "braco2_4_r1", CubeListBuilder.create().texOffs(80, 292).addBox(-2.0F, 0.0F, -7.5F, 4.0F, 1.0F, 15.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.4793F, -0.9827F, -5.8613F, 2.8811F, -0.1562F, -1.7238F));
		osso(p, "braco2_4", "braco2_4_r2", CubeListBuilder.create().texOffs(118, 292).addBox(-2.0F, 0.0F, -7.5F, 4.0F, 1.0F, 15.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.1663F, -2.6235F, -5.2394F, -3.0898F, -0.2658F, -3.0094F));
		osso(p, "braco2_4", "braco2_4_r3", CubeListBuilder.create().texOffs(156, 292).addBox(-2.0F, 0.0F, -7.5F, 4.0F, 1.0F, 15.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-3.243F, -1.4777F, -4.8389F, -2.8842F, -0.0067F, 2.0269F));
		osso(p, "braco2_4", "braco2_4_r4", CubeListBuilder.create().texOffs(194, 292).addBox(-2.0F, 0.0F, -7.5F, 4.0F, 1.0F, 15.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.8808F, 0.8712F, -5.2132F, -3.0622F, 0.2615F, 0.7839F));
		osso(p, "braco2_4", "braco2_4_r5", CubeListBuilder.create().texOffs(232, 292).addBox(-2.0F, 0.0F, -7.5F, 4.0F, 1.0F, 15.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.5803F, 1.1771F, -5.8451F, 2.8977F, 0.1673F, -0.5042F));
		osso(p, "braco2_4", "braco2_5", CubeListBuilder.create(), PartPose.offset(-3.2957F, -1.3874F, -12.25F));
		osso(p, "braco2_5", "braco2_5_r1", CubeListBuilder.create().texOffs(270, 292).addBox(-2.0F, 0.0F, -7.5F, 4.0F, 1.0F, 15.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.0985F, -0.9939F, -5.8124F, 2.8469F, -0.1427F, -1.7269F));
		osso(p, "braco2_5", "braco2_5_r2", CubeListBuilder.create().texOffs(308, 292).addBox(-2.0F, 0.0F, -7.5F, 4.0F, 1.0F, 15.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.4343F, -2.3253F, -5.3091F, -3.0843F, -0.2785F, -3.0104F));
		osso(p, "braco2_5", "braco2_5_r3", CubeListBuilder.create().texOffs(346, 292).addBox(-2.0F, 0.0F, -7.5F, 4.0F, 1.0F, 15.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-3.1095F, -1.3912F, -4.944F, -2.8457F, -0.0277F, 2.0212F));
		osso(p, "braco2_5", "braco2_5_r4", CubeListBuilder.create().texOffs(384, 292).addBox(-2.0F, 0.0F, -7.5F, 4.0F, 1.0F, 15.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.809F, 0.5175F, -5.2216F, -3.0432F, 0.2608F, 0.7838F));
		osso(p, "braco2_5", "braco2_5_r5", CubeListBuilder.create().texOffs(422, 292).addBox(-2.0F, 0.0F, -7.5F, 4.0F, 1.0F, 15.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.9482F, 0.7631F, -5.7583F, 2.8706F, 0.1881F, -0.5087F));
		osso(p, "braco2_5", "braco2_6", CubeListBuilder.create(), PartPose.offset(-3.7729F, -1.5432F, -12.25F));
		osso(p, "braco2_6", "braco2_6_r1", CubeListBuilder.create().texOffs(988, 244).addBox(-1.5F, 0.0F, -7.5F, 3.0F, 1.0F, 15.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.1512F, -0.3948F, -5.616F, 2.9163F, -0.0463F, -1.7401F));
		osso(p, "braco2_6", "braco2_6_r2", CubeListBuilder.create().texOffs(460, 292).addBox(-2.0F, 0.0F, -7.5F, 4.0F, 1.0F, 15.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.9145F, -1.4367F, -5.411F, 3.1296F, -0.1746F, -3.0061F));
		osso(p, "braco2_6", "braco2_6_r3", CubeListBuilder.create().texOffs(494, 308).addBox(-1.5F, 0.0F, -7.5F, 3.0F, 1.0F, 15.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.2279F, -0.719F, -5.1924F, -2.9579F, -0.0608F, 2.0191F));
		osso(p, "braco2_6", "braco2_6_r4", CubeListBuilder.create().texOffs(498, 292).addBox(-2.0F, 0.0F, -7.5F, 4.0F, 1.0F, 15.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.974F, 0.7665F, -5.2622F, -3.0468F, 0.1367F, 0.7741F));
		osso(p, "braco2_6", "braco2_6_r5", CubeListBuilder.create().texOffs(530, 308).addBox(-1.5F, 0.0F, -7.5F, 3.0F, 1.0F, 15.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.5036F, 0.9669F, -5.524F, 2.9809F, 0.1451F, -0.5001F));
		osso(p, "braco2_6", "braco2_7", CubeListBuilder.create(), PartPose.offset(-2.5619F, -0.4443F, -12.25F));
		osso(p, "braco2_7", "braco2_7_r1", CubeListBuilder.create().texOffs(566, 308).addBox(-1.5F, 0.0F, -7.5F, 3.0F, 1.0F, 15.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.3475F, 0.7955F, -5.3662F, 3.1398F, 0.1539F, -1.7369F));
		osso(p, "braco2_7", "braco2_7_r2", CubeListBuilder.create().texOffs(602, 308).addBox(-1.5F, 0.0F, -7.5F, 3.0F, 1.0F, 15.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.5803F, 0.06F, -5.5086F, 2.9729F, 0.0604F, -3.0125F));
		osso(p, "braco2_7", "braco2_7_r3", CubeListBuilder.create().texOffs(638, 308).addBox(-1.5F, 0.0F, -7.5F, 3.0F, 1.0F, 15.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.3757F, 0.5719F, -5.4712F, 3.0071F, -0.1156F, 2.0333F));
		osso(p, "braco2_7", "braco2_7_r4", CubeListBuilder.create().texOffs(674, 308).addBox(-1.5F, 0.0F, -7.5F, 3.0F, 1.0F, 15.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.1993F, 1.6237F, -5.3057F, -3.0887F, -0.1332F, 0.7643F));
		osso(p, "braco2_7", "braco2_7_r5", CubeListBuilder.create().texOffs(710, 308).addBox(-1.5F, 0.0F, -7.5F, 3.0F, 1.0F, 15.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.8656F, 1.7619F, -5.2408F, -3.0085F, 0.0344F, -0.4916F));
		osso(p, "braco2_7", "braco2_8", CubeListBuilder.create(), PartPose.offset(0.7787F, 2.0213F, -12.25F));
		osso(p, "braco2_8", "braco2_8_r1", CubeListBuilder.create().texOffs(652, 194).addBox(-1.5F, 0.0F, -8.0F, 3.0F, 1.0F, 16.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.5996F, 2.1588F, -5.3119F, -2.9043F, 0.343F, -1.7061F));
	}

	private static void parte9(Map<String, PartDefinition> p) {
		osso(p, "braco2_8", "braco2_8_r2", CubeListBuilder.create().texOffs(690, 194).addBox(-1.5F, 0.0F, -8.0F, 3.0F, 1.0F, 16.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.1517F, 1.7321F, -5.5677F, 2.799F, 0.2851F, -3.0403F));
		osso(p, "braco2_8", "braco2_8_r3", CubeListBuilder.create().texOffs(988, 83).addBox(-1.0F, 0.0F, -8.0F, 2.0F, 1.0F, 16.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.5648F, 2.0536F, -5.6167F, 2.6737F, -0.1631F, 2.058F));
		osso(p, "braco2_8", "braco2_8_r4", CubeListBuilder.create().texOffs(728, 194).addBox(-1.5F, 0.0F, -8.0F, 3.0F, 1.0F, 16.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.65F, 2.679F, -5.3913F, -3.122F, -0.392F, 0.7612F));
		osso(p, "braco2_8", "braco2_8_r5", CubeListBuilder.create().texOffs(766, 194).addBox(-1.5F, 0.0F, -8.0F, 3.0F, 1.0F, 16.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.2895F, 2.744F, -5.2029F, -2.6946F, -0.0732F, -0.5012F));
		osso(p, "bracos", "braco3_1", CubeListBuilder.create(), PartPose.offset(4.7159F, -8.5084F, -1.0F));
		osso(p, "braco3_1", "braco3_1_r1", CubeListBuilder.create().texOffs(220, 260).addBox(-3.5F, 0.0F, -7.5F, 7.0F, 1.0F, 15.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.8448F, 0.3198F, -7.2784F, 2.949F, -0.2051F, -0.8406F));
		osso(p, "braco3_1", "braco3_1_r2", CubeListBuilder.create().texOffs(828, 260).addBox(-3.0F, 0.0F, -7.5F, 6.0F, 1.0F, 15.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(3.1813F, -3.5735F, -6.2475F, -3.0107F, -0.2106F, -2.1293F));
		osso(p, "braco3_1", "braco3_1_r3", CubeListBuilder.create().texOffs(264, 260).addBox(-3.5F, 0.0F, -7.5F, 7.0F, 1.0F, 15.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.5443F, -5.1038F, -5.9111F, -2.927F, 0.0745F, 2.9225F));
		osso(p, "braco3_1", "braco3_1_r4", CubeListBuilder.create().texOffs(870, 260).addBox(-3.0F, 0.0F, -7.5F, 6.0F, 1.0F, 15.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-3.1833F, -2.1563F, -6.734F, 3.0892F, 0.2579F, 1.657F));
		osso(p, "braco3_1", "braco3_1_r5", CubeListBuilder.create().texOffs(912, 260).addBox(-3.0F, 0.0F, -7.5F, 6.0F, 1.0F, 15.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.0887F, 1.1957F, -7.579F, 2.8385F, 0.0833F, 0.3898F));
		osso(p, "braco3_1", "braco3_2", CubeListBuilder.create(), PartPose.offset(0.4839F, -3.7273F, -13.5F));
		osso(p, "braco3_2", "braco3_2_r1", CubeListBuilder.create().texOffs(318, 177).addBox(-3.0F, 0.0F, -8.0F, 6.0F, 1.0F, 16.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.8968F, 0.5081F, -6.5209F, 2.945F, -0.1721F, -0.8465F));
		osso(p, "braco3_2", "braco3_2_r2", CubeListBuilder.create().texOffs(362, 177).addBox(-3.0F, 0.0F, -8.0F, 6.0F, 1.0F, 16.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.1784F, -2.7668F, -5.7072F, -3.0811F, -0.2194F, -2.1306F));
		osso(p, "braco3_2", "braco3_2_r3", CubeListBuilder.create().texOffs(406, 177).addBox(-3.0F, 0.0F, -8.0F, 6.0F, 1.0F, 16.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.9428F, -4.0231F, -5.3286F, -2.9429F, 0.0367F, 2.9127F));
		osso(p, "braco3_2", "braco3_2_r4", CubeListBuilder.create().texOffs(450, 177).addBox(-3.0F, 0.0F, -8.0F, 6.0F, 1.0F, 16.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-3.1534F, -1.5246F, -5.9084F, -3.1089F, 0.2427F, 1.6566F));
		osso(p, "braco3_2", "braco3_2_r5", CubeListBuilder.create().texOffs(800, 177).addBox(-2.5F, 0.0F, -8.0F, 5.0F, 1.0F, 16.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.3984F, 1.2758F, -6.6453F, 2.9293F, 0.112F, 0.3827F));
		osso(p, "braco3_2", "braco3_3", CubeListBuilder.create(), PartPose.offset(-0.5725F, -2.9735F, -13.5F));
		osso(p, "braco3_3", "braco3_3_r1", CubeListBuilder.create().texOffs(138, 141).addBox(-2.5F, 0.0F, -8.5F, 5.0F, 1.0F, 17.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.6263F, -0.2132F, -6.5105F, 2.9105F, -0.1903F, -0.8424F));
		osso(p, "braco3_3", "braco3_3_r2", CubeListBuilder.create().texOffs(842, 177).addBox(-2.5F, 0.0F, -8.0F, 5.0F, 1.0F, 16.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.8681F, -2.9745F, -5.7335F, -3.0497F, -0.2502F, -2.1344F));
		osso(p, "braco3_3", "braco3_3_r3", CubeListBuilder.create().texOffs(884, 177).addBox(-2.5F, 0.0F, -8.0F, 5.0F, 1.0F, 16.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.7855F, -4.0291F, -5.3571F, -2.8878F, 0.0361F, 2.9131F));
		osso(p, "braco3_3", "braco3_3_r4", CubeListBuilder.create().texOffs(182, 141).addBox(-2.5F, 0.0F, -8.5F, 5.0F, 1.0F, 17.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.6672F, -1.9196F, -5.9015F, -3.1031F, 0.2733F, 1.6581F));
		osso(p, "braco3_3", "braco3_3_r5", CubeListBuilder.create().texOffs(226, 141).addBox(-2.5F, 0.0F, -8.5F, 5.0F, 1.0F, 17.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.1767F, 0.4387F, -6.6144F, 2.8793F, 0.1311F, 0.3783F));
		osso(p, "braco3_3", "braco3_4", CubeListBuilder.create(), PartPose.offset(-0.5124F, -3.8461F, -13.5F));
		osso(p, "braco3_4", "braco3_4_r1", CubeListBuilder.create().texOffs(710, 141).addBox(-2.0F, 0.0F, -8.5F, 4.0F, 1.0F, 17.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.5997F, -0.8949F, -6.4247F, 2.8974F, -0.2369F, -0.8327F));
		osso(p, "braco3_4", "braco3_4_r2", CubeListBuilder.create().texOffs(270, 141).addBox(-2.5F, 0.0F, -8.5F, 5.0F, 1.0F, 17.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.8036F, -3.1798F, -5.6992F, -2.9805F, -0.256F, -2.1345F));
		osso(p, "braco3_4", "braco3_4_r3", CubeListBuilder.create().texOffs(752, 141).addBox(-2.0F, 0.0F, -8.5F, 4.0F, 1.0F, 17.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.4124F, -4.0778F, -5.439F, -2.8323F, 0.0783F, 2.9255F));
		osso(p, "braco3_4", "braco3_4_r4", CubeListBuilder.create().texOffs(314, 141).addBox(-2.5F, 0.0F, -8.5F, 5.0F, 1.0F, 17.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.9859F, -2.3478F, -6.0037F, -3.1366F, 0.3063F, 1.6598F));
		osso(p, "braco3_4", "braco3_4_r5", CubeListBuilder.create().texOffs(794, 141).addBox(-2.0F, 0.0F, -8.5F, 4.0F, 1.0F, 17.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.7424F, -0.3807F, -6.6128F, 2.8057F, 0.1084F, 0.385F));
		osso(p, "braco3_4", "braco3_5", CubeListBuilder.create(), PartPose.offset(0.0823F, -4.8102F, -13.5F));
		osso(p, "braco3_5", "braco3_5_r1", CubeListBuilder.create().texOffs(252, 194).addBox(-2.0F, 0.0F, -8.0F, 4.0F, 1.0F, 16.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.7406F, -0.497F, -6.1888F, 2.9958F, -0.2107F, -0.8292F));
		osso(p, "braco3_5", "braco3_5_r2", CubeListBuilder.create().texOffs(836, 141).addBox(-2.0F, 0.0F, -8.5F, 4.0F, 1.0F, 17.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.9249F, -2.3835F, -5.7522F, -2.9648F, -0.1542F, -2.1123F));
		osso(p, "braco3_5", "braco3_5_r3", CubeListBuilder.create().texOffs(878, 141).addBox(-2.0F, 0.0F, -8.5F, 4.0F, 1.0F, 17.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.1387F, -3.1604F, -5.7058F, -2.9193F, 0.1147F, 2.9396F));
		osso(p, "braco3_5", "braco3_5_r4", CubeListBuilder.create().texOffs(920, 141).addBox(-2.0F, 0.0F, -8.5F, 4.0F, 1.0F, 17.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.1495F, -1.754F, -6.1137F, 3.0741F, 0.2264F, 1.6682F));
		osso(p, "braco3_5", "braco3_5_r5", CubeListBuilder.create().texOffs(292, 194).addBox(-2.0F, 0.0F, -8.0F, 4.0F, 1.0F, 16.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.1595F, -0.1079F, -6.4123F, 2.8477F, 0.0238F, 0.4102F));
		osso(p, "braco3_5", "braco3_6", CubeListBuilder.create(), PartPose.offset(1.0585F, -3.6072F, -13.5F));
		osso(p, "braco3_6", "braco3_6_r1", CubeListBuilder.create().texOffs(804, 194).addBox(-1.5F, 0.0F, -8.0F, 3.0F, 1.0F, 16.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.744F, 1.1296F, -5.8948F, -3.0634F, -0.0621F, -0.81F));
		osso(p, "braco3_6", "braco3_6_r2", CubeListBuilder.create().texOffs(842, 194).addBox(-1.5F, 0.0F, -8.0F, 3.0F, 1.0F, 16.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.9394F, -0.3538F, -5.8985F, -3.0554F, 0.0663F, -2.0722F));
		osso(p, "braco3_6", "braco3_6_r3", CubeListBuilder.create().texOffs(880, 194).addBox(-1.5F, 0.0F, -8.0F, 3.0F, 1.0F, 16.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.5801F, -0.9941F, -6.0555F, 3.0865F, 0.1024F, 2.9569F));
		osso(p, "braco3_6", "braco3_6_r4", CubeListBuilder.create().texOffs(918, 194).addBox(-1.5F, 0.0F, -8.0F, 3.0F, 1.0F, 16.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.4553F, 0.0936F, -6.1489F, 2.991F, -0.0024F, 1.7017F));
		osso(p, "braco3_6", "braco3_6_r5", CubeListBuilder.create().texOffs(956, 194).addBox(-1.5F, 0.0F, -8.0F, 3.0F, 1.0F, 16.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.264F, 1.4061F, -6.0496F, 3.0732F, -0.1041F, 0.4402F));
	}

	private static void parte10(Map<String, PartDefinition> p) {
		osso(p, "braco3_6", "braco3_7", CubeListBuilder.create(), PartPose.offset(1.7848F, 0.333F, -13.5F));
		osso(p, "braco3_7", "braco3_7_r1", CubeListBuilder.create().texOffs(126, 159).addBox(-1.5F, 0.0F, -8.5F, 3.0F, 1.0F, 17.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.1236F, 2.9678F, -5.7876F, -2.8626F, 0.1544F, -0.7601F));
		osso(p, "braco3_7", "braco3_7_r2", CubeListBuilder.create().texOffs(166, 159).addBox(-1.5F, 0.0F, -8.5F, 3.0F, 1.0F, 17.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.3036F, 1.9444F, -6.0814F, 3.0376F, 0.2892F, -2.0541F));
		osso(p, "braco3_7", "braco3_7_r3", CubeListBuilder.create().texOffs(206, 159).addBox(-1.5F, 0.0F, -8.5F, 3.0F, 1.0F, 17.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.3424F, 1.479F, -6.2879F, 2.7751F, 0.0229F, 2.987F));
		osso(p, "braco3_7", "braco3_7_r4", CubeListBuilder.create().texOffs(246, 159).addBox(-1.5F, 0.0F, -8.5F, 3.0F, 1.0F, 17.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.4317F, 2.2149F, -6.1217F, 2.9842F, -0.2756F, 1.7449F));
		osso(p, "braco3_7", "braco3_7_r5", CubeListBuilder.create().texOffs(286, 159).addBox(-1.5F, 0.0F, -8.5F, 3.0F, 1.0F, 17.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0511F, 3.135F, -5.8125F, -2.8955F, -0.191F, 0.4509F));
		osso(p, "braco3_7", "braco3_8", CubeListBuilder.create(), PartPose.offset(1.1127F, 4.9847F, -13.5F));
		osso(p, "braco3_8", "braco3_8_r1", CubeListBuilder.create().texOffs(880, 103).addBox(-1.5F, 0.0F, -9.0F, 3.0F, 1.0F, 18.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.009F, 3.7339F, -5.8917F, -2.8268F, 0.3162F, -0.7103F));
		osso(p, "braco3_8", "braco3_8_r2", CubeListBuilder.create().texOffs(0, 122).addBox(-1.0F, 0.0F, -9.0F, 2.0F, 1.0F, 18.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.1084F, 3.1407F, -6.1821F, 2.8543F, 0.3999F, -2.0652F));
		osso(p, "braco3_8", "braco3_8_r3", CubeListBuilder.create().texOffs(922, 103).addBox(-1.5F, 0.0F, -9.0F, 3.0F, 1.0F, 18.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.4837F, 2.8533F, -6.3146F, 2.6399F, -0.0701F, 3.0228F));
		osso(p, "braco3_8", "braco3_8_r4", CubeListBuilder.create().texOffs(964, 103).addBox(-1.5F, 0.0F, -9.0F, 3.0F, 1.0F, 18.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.9669F, 3.269F, -6.106F, 3.0754F, -0.4477F, 1.7661F));
		osso(p, "braco3_8", "braco3_8_r5", CubeListBuilder.create().texOffs(40, 122).addBox(-1.0F, 0.0F, -9.0F, 2.0F, 1.0F, 18.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.6735F, 3.8132F, -5.8447F, -2.7003F, -0.1986F, 0.4518F));
		osso(p, "bracos", "braco4_1", CubeListBuilder.create(), PartPose.offset(6.3517F, -3.8421F, -1.0F));
		osso(p, "braco4_1", "braco4_1_r1", CubeListBuilder.create().texOffs(472, 370).addBox(-3.5F, 0.0F, -6.5F, 7.0F, 1.0F, 13.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.8651F, 2.0111F, -6.2492F, 2.8707F, -0.306F, -0.0215F));
		osso(p, "braco4_1", "braco4_1_r2", CubeListBuilder.create().texOffs(552, 370).addBox(-3.0F, 0.0F, -6.5F, 6.0F, 1.0F, 13.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(4.7675F, -0.3648F, -4.7469F, -2.9802F, -0.305F, -1.35F));
		osso(p, "braco4_1", "braco4_1_r3", CubeListBuilder.create().texOffs(590, 370).addBox(-3.0F, 0.0F, -6.5F, 6.0F, 1.0F, 13.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(3.2311F, -4.0747F, -4.2853F, -2.8479F, 0.1158F, -2.5491F));
		osso(p, "braco4_1", "braco4_1_r4", CubeListBuilder.create().texOffs(512, 370).addBox(-3.5F, 0.0F, -6.5F, 7.0F, 1.0F, 13.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.6208F, -3.9918F, -5.5024F, 3.101F, 0.381F, 2.4556F));
		osso(p, "braco4_1", "braco4_1_r5", CubeListBuilder.create().texOffs(628, 370).addBox(-3.0F, 0.0F, -6.5F, 6.0F, 1.0F, 13.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.4651F, -0.2306F, -6.7162F, 2.7556F, 0.1144F, 1.1782F));
		osso(p, "braco4_1", "braco4_2", CubeListBuilder.create(), PartPose.offset(3.1111F, -2.6603F, -11.0F));
		osso(p, "braco4_2", "braco4_2_r1", CubeListBuilder.create().texOffs(490, 276).addBox(-2.5F, 0.0F, -7.5F, 5.0F, 1.0F, 15.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.2613F, 1.3751F, -5.4659F, 2.8542F, -0.3884F, -0.001F));
		osso(p, "braco4_2", "braco4_2_r2", CubeListBuilder.create().texOffs(152, 340).addBox(-2.5F, 0.0F, -7.0F, 5.0F, 1.0F, 14.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(4.6056F, -0.5569F, -3.9786F, -2.8684F, -0.3392F, -1.3612F));
		osso(p, "braco4_2", "braco4_2_r3", CubeListBuilder.create().texOffs(954, 260).addBox(-3.0F, 0.0F, -7.5F, 6.0F, 1.0F, 15.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(3.3364F, -3.6778F, -3.6434F, -2.737F, 0.1735F, -2.5249F));
		osso(p, "braco4_2", "braco4_2_r4", CubeListBuilder.create().texOffs(530, 276).addBox(-2.5F, 0.0F, -7.5F, 5.0F, 1.0F, 15.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.2078F, -3.6747F, -4.9235F, 3.088F, 0.4553F, 2.4523F));
		osso(p, "braco4_2", "braco4_2_r5", CubeListBuilder.create().texOffs(0, 276).addBox(-3.0F, 0.0F, -7.5F, 6.0F, 1.0F, 15.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.4566F, -0.5518F, -6.0499F, 2.6731F, 0.0992F, 1.1846F));
		osso(p, "braco4_2", "braco4_3", CubeListBuilder.create(), PartPose.offset(4.4548F, -3.2009F, -11.0F));
		osso(p, "braco4_3", "braco4_3_r1", CubeListBuilder.create().texOffs(570, 276).addBox(-2.5F, 0.0F, -7.5F, 5.0F, 1.0F, 15.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.9906F, 1.0735F, -5.3092F, 2.8715F, -0.4794F, 0.0211F));
		osso(p, "braco4_3", "braco4_3_r2", CubeListBuilder.create().texOffs(610, 276).addBox(-2.5F, 0.0F, -7.5F, 5.0F, 1.0F, 15.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(4.928F, -0.5384F, -3.9151F, -2.7382F, -0.3282F, -1.3558F));
		osso(p, "braco4_3", "braco4_3_r3", CubeListBuilder.create().texOffs(926, 177).addBox(-2.5F, 0.0F, -8.0F, 5.0F, 1.0F, 16.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(3.9312F, -3.2338F, -3.8079F, -2.6701F, 0.2654F, -2.4827F));
		osso(p, "braco4_3", "braco4_3_r4", CubeListBuilder.create().texOffs(968, 177).addBox(-2.5F, 0.0F, -8.0F, 5.0F, 1.0F, 16.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.3777F, -3.2877F, -5.1357F, 2.9938F, 0.5053F, 2.4476F));
		osso(p, "braco4_3", "braco4_3_r5", CubeListBuilder.create().texOffs(0, 194).addBox(-2.5F, 0.0F, -8.0F, 5.0F, 1.0F, 16.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.7964F, -0.6256F, -6.0636F, 2.5645F, 0.0373F, 1.2166F));
		osso(p, "braco4_3", "braco4_4", CubeListBuilder.create(), PartPose.offset(6.2455F, -3.0142F, -11.0F));
		osso(p, "braco4_4", "braco4_4_r1", CubeListBuilder.create().texOffs(650, 276).addBox(-2.5F, 0.0F, -7.5F, 5.0F, 1.0F, 15.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.7908F, 1.7018F, -4.9819F, 3.022F, -0.4665F, 0.0322F));
		osso(p, "braco4_4", "braco4_4_r2", CubeListBuilder.create().texOffs(690, 276).addBox(-2.5F, 0.0F, -7.5F, 5.0F, 1.0F, 15.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(4.519F, 0.354F, -4.0206F, -2.6938F, -0.1999F, -1.289F));
		osso(p, "braco4_4", "braco4_4_r3", CubeListBuilder.create().texOffs(42, 194).addBox(-2.5F, 0.0F, -8.0F, 5.0F, 1.0F, 16.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(3.8448F, -1.9386F, -4.2138F, -2.7779F, 0.3335F, -2.4442F));
		osso(p, "braco4_4", "braco4_4_r4", CubeListBuilder.create().texOffs(84, 194).addBox(-2.5F, 0.0F, -8.0F, 5.0F, 1.0F, 16.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.6999F, -2.0078F, -5.2946F, 2.8735F, 0.4133F, 2.4792F));
		osso(p, "braco4_4", "braco4_4_r5", CubeListBuilder.create().texOffs(536, 292).addBox(-2.0F, 0.0F, -7.5F, 4.0F, 1.0F, 15.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.0485F, 0.2422F, -5.7692F, 2.5962F, -0.0807F, 1.2848F));
		osso(p, "braco4_4", "braco4_5", CubeListBuilder.create(), PartPose.offset(6.2953F, -0.8878F, -11.0F));
		osso(p, "braco4_5", "braco4_5_r1", CubeListBuilder.create().texOffs(558, 340).addBox(-2.0F, 0.0F, -7.0F, 4.0F, 1.0F, 14.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.1776F, 2.6811F, -4.591F, -3.0147F, -0.2704F, 0.0704F));
		osso(p, "braco4_5", "braco4_5_r2", CubeListBuilder.create().texOffs(574, 292).addBox(-2.0F, 0.0F, -7.5F, 4.0F, 1.0F, 15.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.7769F, 1.6616F, -4.3277F, -2.8253F, 0.0461F, -1.1795F));
		osso(p, "braco4_5", "braco4_5_r3", CubeListBuilder.create().texOffs(612, 292).addBox(-2.0F, 0.0F, -7.5F, 4.0F, 1.0F, 15.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.3658F, -0.1993F, -4.7349F, -3.103F, 0.2968F, -2.4202F));
	}

	private static void parte11(Map<String, PartDefinition> p) {
		osso(p, "braco4_5", "braco4_5_r4", CubeListBuilder.create().texOffs(650, 292).addBox(-2.0F, 0.0F, -7.5F, 4.0F, 1.0F, 15.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.5126F, -0.3299F, -5.2498F, 2.8097F, 0.1379F, 2.5741F));
		osso(p, "braco4_5", "braco4_5_r5", CubeListBuilder.create().texOffs(594, 340).addBox(-2.0F, 0.0F, -7.0F, 4.0F, 1.0F, 14.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.2218F, 1.4503F, -5.1609F, 2.8631F, -0.2105F, 1.3534F));
		osso(p, "braco4_5", "braco4_6", CubeListBuilder.create(), PartPose.offset(3.2401F, 2.1867F, -11.0F));
		osso(p, "braco4_6", "braco4_6_r1", CubeListBuilder.create().texOffs(340, 355).addBox(-1.5F, 0.0F, -7.0F, 3.0F, 1.0F, 14.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.058F, 2.9288F, -4.4079F, -2.8277F, 0.0508F, 0.1521F));
		osso(p, "braco4_6", "braco4_6_r2", CubeListBuilder.create().texOffs(688, 292).addBox(-2.0F, 0.0F, -7.5F, 4.0F, 1.0F, 15.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.2418F, 2.2666F, -4.7248F, -3.1352F, 0.2942F, -1.1175F));
		osso(p, "braco4_6", "braco4_6_r3", CubeListBuilder.create().texOffs(746, 308).addBox(-1.5F, 0.0F, -7.5F, 3.0F, 1.0F, 15.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.0357F, 0.8304F, -5.1152F, 2.8F, 0.1297F, -2.3817F));
		osso(p, "braco4_6", "braco4_6_r4", CubeListBuilder.create().texOffs(630, 340).addBox(-2.0F, 0.0F, -7.0F, 4.0F, 1.0F, 14.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.5071F, 0.6049F, -5.0396F, 2.8858F, -0.2139F, 2.6704F));
		osso(p, "braco4_6", "braco4_6_r5", CubeListBuilder.create().texOffs(374, 355).addBox(-1.5F, 0.0F, -7.0F, 3.0F, 1.0F, 14.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.1389F, 1.9018F, -4.6025F, -2.9866F, -0.2608F, 1.3799F));
		osso(p, "braco4_6", "braco4_7", CubeListBuilder.create(), PartPose.offset(-1.6979F, 3.8064F, -11.0F));
		osso(p, "braco4_7", "braco4_7_r1", CubeListBuilder.create().texOffs(782, 308).addBox(-1.5F, 0.0F, -7.5F, 3.0F, 1.0F, 15.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.5879F, 2.2303F, -4.5316F, -2.8166F, 0.3162F, 0.2306F));
		osso(p, "braco4_7", "braco4_7_r2", CubeListBuilder.create().texOffs(818, 308).addBox(-1.5F, 0.0F, -7.5F, 3.0F, 1.0F, 15.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.6994F, 1.8177F, -5.001F, 2.8539F, 0.3989F, -1.1219F));
		osso(p, "braco4_7", "braco4_7_r3", CubeListBuilder.create().texOffs(854, 308).addBox(-1.5F, 0.0F, -7.5F, 3.0F, 1.0F, 15.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.884F, 0.7691F, -5.2153F, 2.6234F, -0.07F, -2.3171F));
		osso(p, "braco4_7", "braco4_7_r4", CubeListBuilder.create().texOffs(890, 308).addBox(-1.5F, 0.0F, -7.5F, 3.0F, 1.0F, 15.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.8865F, 0.5338F, -4.8784F, 3.0621F, -0.4468F, 2.7067F));
		osso(p, "braco4_7", "braco4_7_r5", CubeListBuilder.create().texOffs(926, 308).addBox(-1.5F, 0.0F, -7.5F, 3.0F, 1.0F, 15.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-3.3216F, 1.4369F, -4.4559F, -2.6975F, -0.1986F, 1.3966F));
		osso(p, "braco4_7", "braco4_8", CubeListBuilder.create(), PartPose.offset(-5.3924F, 3.1472F, -11.0F));
		osso(p, "braco4_8", "braco4_8_r1", CubeListBuilder.create().texOffs(396, 324).addBox(-1.0F, 0.0F, -7.5F, 2.0F, 1.0F, 15.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.7487F, 1.1895F, -4.7006F, -2.9117F, 0.4315F, 0.2658F));
		osso(p, "braco4_8", "braco4_8_r2", CubeListBuilder.create().texOffs(430, 324).addBox(-1.0F, 0.0F, -7.5F, 2.0F, 1.0F, 15.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.2177F, 0.9416F, -5.0281F, 2.7392F, 0.3804F, -1.1211F));
		osso(p, "braco4_8", "braco4_8_r3", CubeListBuilder.create().texOffs(464, 324).addBox(-1.0F, 0.0F, -7.5F, 2.0F, 1.0F, 15.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.3104F, 0.2814F, -5.1038F, 2.6532F, -0.19F, -2.2636F));
		osso(p, "braco4_8", "braco4_8_r4", CubeListBuilder.create().texOffs(498, 324).addBox(-1.0F, 0.0F, -7.5F, 2.0F, 1.0F, 15.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.8987F, 0.1212F, -4.8231F, -3.0831F, -0.5096F, 2.7048F));
		osso(p, "braco4_8", "braco4_8_r5", CubeListBuilder.create().texOffs(532, 324).addBox(-1.0F, 0.0F, -7.5F, 2.0F, 1.0F, 15.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-3.1695F, 0.6825F, -4.5739F, -2.6559F, -0.113F, 1.4313F));
		osso(p, "bracos", "braco5_1", CubeListBuilder.create(), PartPose.offset(4.6369F, 0.9319F, -1.0F));
		osso(p, "braco5_1", "braco5_1_r1", CubeListBuilder.create().texOffs(804, 324).addBox(-3.5F, 0.0F, -7.0F, 7.0F, 1.0F, 14.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.3369F, 3.5085F, -6.596F, 2.9401F, -0.4146F, 0.747F));
		osso(p, "braco5_1", "braco5_1_r2", CubeListBuilder.create().texOffs(928, 324).addBox(-3.0F, 0.0F, -7.0F, 6.0F, 1.0F, 14.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(4.0227F, 3.7203F, -4.9543F, -2.8635F, -0.2575F, -0.5882F));
		osso(p, "braco5_1", "braco5_1_r3", CubeListBuilder.create().texOffs(846, 324).addBox(-3.5F, 0.0F, -7.0F, 7.0F, 1.0F, 14.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(5.5983F, -0.0008F, -4.9305F, -2.8326F, 0.2479F, -1.7512F));
		osso(p, "braco5_1", "braco5_1_r4", CubeListBuilder.create().texOffs(308, 260).addBox(-3.5F, 0.0F, -7.5F, 7.0F, 1.0F, 15.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.8862F, -2.5124F, -6.5575F, 2.9897F, 0.4184F, -3.0842F));
		osso(p, "braco5_1", "braco5_1_r5", CubeListBuilder.create().texOffs(352, 260).addBox(-3.5F, 0.0F, -7.5F, 7.0F, 1.0F, 15.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.3655F, -0.3435F, -7.5868F, 2.6925F, 0.0059F, 1.9713F));
		osso(p, "braco5_1", "braco5_2", CubeListBuilder.create(), PartPose.offset(4.9914F, 1.7488F, -12.25F));
		osso(p, "braco5_2", "braco5_2_r1", CubeListBuilder.create().texOffs(772, 122).addBox(-3.0F, 0.0F, -8.5F, 6.0F, 1.0F, 17.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.0788F, 3.8617F, -5.7351F, 2.9905F, -0.495F, 0.7565F));
		osso(p, "braco5_2", "braco5_2_r2", CubeListBuilder.create().texOffs(818, 122).addBox(-3.0F, 0.0F, -8.5F, 6.0F, 1.0F, 17.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(4.1154F, 4.0087F, -4.2441F, -2.6911F, -0.2402F, -0.5814F));
		osso(p, "braco5_2", "braco5_2_r3", CubeListBuilder.create().texOffs(864, 122).addBox(-3.0F, 0.0F, -8.5F, 6.0F, 1.0F, 17.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(5.5249F, 0.9398F, -4.4322F, -2.7434F, 0.3344F, -1.7176F));
		osso(p, "braco5_2", "braco5_2_r4", CubeListBuilder.create().texOffs(910, 122).addBox(-3.0F, 0.0F, -8.5F, 6.0F, 1.0F, 17.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(3.3595F, -1.1038F, -6.0395F, 2.8897F, 0.456F, -3.0932F));
		osso(p, "braco5_2", "braco5_2_r5", CubeListBuilder.create().texOffs(358, 141).addBox(-2.5F, 0.0F, -8.5F, 5.0F, 1.0F, 17.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.6117F, 0.7021F, -6.8448F, 2.5808F, -0.0556F, 2.0014F));
		osso(p, "braco5_2", "braco5_3", CubeListBuilder.create(), PartPose.offset(6.5008F, 3.6572F, -12.25F));
		osso(p, "braco5_3", "braco5_3_r1", CubeListBuilder.create().texOffs(402, 141).addBox(-2.5F, 0.0F, -8.5F, 5.0F, 1.0F, 17.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.7392F, 4.033F, -5.5187F, 3.1013F, -0.4907F, 0.762F));
		osso(p, "braco5_3", "braco5_3_r2", CubeListBuilder.create().texOffs(446, 141).addBox(-2.5F, 0.0F, -8.5F, 5.0F, 1.0F, 17.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(3.3772F, 4.2144F, -4.3967F, -2.6504F, -0.1607F, -0.5399F));
		osso(p, "braco5_3", "braco5_3_r3", CubeListBuilder.create().texOffs(490, 141).addBox(-2.5F, 0.0F, -8.5F, 5.0F, 1.0F, 17.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(4.6756F, 1.6739F, -4.7746F, -2.817F, 0.3812F, -1.6953F));
		osso(p, "braco5_3", "braco5_3_r4", CubeListBuilder.create().texOffs(534, 141).addBox(-2.5F, 0.0F, -8.5F, 5.0F, 1.0F, 17.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.84F, -0.0777F, -6.1303F, 2.8002F, 0.4013F, -3.0729F));
		osso(p, "braco5_3", "braco5_3_r5", CubeListBuilder.create().texOffs(578, 141).addBox(-2.5F, 0.0F, -8.5F, 5.0F, 1.0F, 17.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.4072F, 1.3804F, -6.5901F, 2.5975F, -0.1317F, 2.0433F));
		osso(p, "braco5_3", "braco5_4", CubeListBuilder.create(), PartPose.offset(5.4425F, 4.9409F, -12.25F));
		osso(p, "braco5_4", "braco5_4_r1", CubeListBuilder.create().texOffs(126, 194).addBox(-2.5F, 0.0F, -8.0F, 5.0F, 1.0F, 16.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.6183F, 3.0913F, -5.3104F, -3.0731F, -0.3033F, 0.7724F));
	}

	private static void parte12(Map<String, PartDefinition> p) {
		osso(p, "braco5_4", "braco5_4_r2", CubeListBuilder.create().texOffs(332, 194).addBox(-2.0F, 0.0F, -8.0F, 4.0F, 1.0F, 16.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.698F, 3.3794F, -4.8291F, -2.8169F, -0.0283F, -0.4856F));
		osso(p, "braco5_4", "braco5_4_r3", CubeListBuilder.create().texOffs(168, 194).addBox(-2.5F, 0.0F, -8.0F, 5.0F, 1.0F, 16.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.8133F, 1.2804F, -5.2006F, -3.0336F, 0.2832F, -1.7088F));
		osso(p, "braco5_4", "braco5_4_r4", CubeListBuilder.create().texOffs(372, 194).addBox(-2.0F, 0.0F, -8.0F, 4.0F, 1.0F, 16.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.1863F, -0.305F, -5.9117F, 2.8427F, 0.2034F, -3.0178F));
		osso(p, "braco5_4", "braco5_4_r5", CubeListBuilder.create().texOffs(730, 276).addBox(-2.5F, 0.0F, -7.5F, 5.0F, 1.0F, 15.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.9345F, 0.8142F, -5.9795F, 2.8217F, -0.1551F, 2.0592F));
		osso(p, "braco5_4", "braco5_5", CubeListBuilder.create(), PartPose.offset(2.0744F, 3.7878F, -12.25F));
		osso(p, "braco5_5", "braco5_5_r1", CubeListBuilder.create().texOffs(726, 292).addBox(-2.0F, 0.0F, -7.5F, 4.0F, 1.0F, 15.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.857F, 1.3057F, -5.2426F, -3.0587F, -0.001F, 0.7853F));
		osso(p, "braco5_5", "braco5_5_r2", CubeListBuilder.create().texOffs(764, 292).addBox(-2.0F, 0.0F, -7.5F, 4.0F, 1.0F, 15.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0562F, 1.6021F, -5.3407F, 3.1286F, 0.0824F, -0.4715F));
		osso(p, "braco5_5", "braco5_5_r3", CubeListBuilder.create().texOffs(802, 292).addBox(-2.0F, 0.0F, -7.5F, 4.0F, 1.0F, 15.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.9461F, -0.1237F, -5.5024F, 3.0184F, 0.0523F, -1.7229F));
		osso(p, "braco5_5", "braco5_5_r4", CubeListBuilder.create().texOffs(840, 292).addBox(-2.0F, 0.0F, -7.5F, 4.0F, 1.0F, 15.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.4171F, -1.4867F, -5.5043F, 3.0456F, -0.0506F, -2.9879F));
		osso(p, "braco5_5", "braco5_5_r5", CubeListBuilder.create().texOffs(666, 340).addBox(-2.0F, 0.0F, -7.0F, 4.0F, 1.0F, 14.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.1496F, -0.6033F, -5.3438F, -3.1096F, -0.0831F, 2.0469F));
		osso(p, "braco5_5", "braco5_6", CubeListBuilder.create(), PartPose.offset(-1.3233F, 0.5383F, -12.25F));
		osso(p, "braco5_6", "braco5_6_r1", CubeListBuilder.create().texOffs(878, 292).addBox(-2.0F, 0.0F, -7.5F, 4.0F, 1.0F, 15.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.2645F, -0.2211F, -5.337F, -3.1264F, 0.2369F, 0.7895F));
		osso(p, "braco5_6", "braco5_6_r2", CubeListBuilder.create().texOffs(962, 308).addBox(-1.5F, 0.0F, -7.5F, 3.0F, 1.0F, 15.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.8015F, -0.0081F, -5.6592F, 2.858F, 0.1105F, -0.4822F));
		osso(p, "braco5_6", "braco5_6_r3", CubeListBuilder.create().texOffs(916, 292).addBox(-2.0F, 0.0F, -7.5F, 4.0F, 1.0F, 15.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.1072F, -1.3503F, -5.607F, 2.9183F, -0.1672F, -1.7123F));
		osso(p, "braco5_6", "braco5_6_r4", CubeListBuilder.create().texOffs(954, 292).addBox(-2.0F, 0.0F, -7.5F, 4.0F, 1.0F, 15.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.1412F, -2.3927F, -5.2526F, -3.0245F, -0.2146F, -2.997F));
		osso(p, "braco5_6", "braco5_6_r5", CubeListBuilder.create().texOffs(0, 324).addBox(-1.5F, 0.0F, -7.5F, 3.0F, 1.0F, 15.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.4744F, -1.6949F, -5.0857F, -2.8801F, 0.0345F, 2.0482F));
		osso(p, "braco5_6", "braco5_7", CubeListBuilder.create(), PartPose.offset(-2.974F, -2.3775F, -12.25F));
		osso(p, "braco5_7", "braco5_7_r1", CubeListBuilder.create().texOffs(36, 324).addBox(-1.5F, 0.0F, -7.5F, 3.0F, 1.0F, 15.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.8542F, -0.8332F, -5.4287F, 3.0923F, 0.308F, 0.7894F));
		osso(p, "braco5_7", "braco5_7_r2", CubeListBuilder.create().texOffs(566, 324).addBox(-1.0F, 0.0F, -7.5F, 2.0F, 1.0F, 15.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.8075F, -0.6855F, -5.6842F, 2.7941F, 0.077F, -0.4761F));
		osso(p, "braco5_7", "braco5_7_r3", CubeListBuilder.create().texOffs(72, 324).addBox(-1.5F, 0.0F, -7.5F, 3.0F, 1.0F, 15.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.295F, -1.6373F, -5.564F, 2.9406F, -0.2585F, -1.699F));
		osso(p, "braco5_7", "braco5_7_r4", CubeListBuilder.create().texOffs(108, 324).addBox(-1.5F, 0.0F, -7.5F, 3.0F, 1.0F, 15.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.025F, -2.3732F, -5.2342F, -2.9442F, -0.2371F, -3.0014F));
		osso(p, "braco5_7", "braco5_7_r5", CubeListBuilder.create().texOffs(144, 324).addBox(-1.5F, 0.0F, -7.5F, 3.0F, 1.0F, 15.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.9887F, -1.8763F, -5.1506F, -2.8552F, 0.1107F, 2.0647F));
		osso(p, "braco5_7", "braco5_8", CubeListBuilder.create(), PartPose.offset(-2.7193F, -3.2921F, -12.25F));
		osso(p, "braco5_8", "braco5_8_r1", CubeListBuilder.create().texOffs(600, 324).addBox(-1.0F, 0.0F, -7.5F, 2.0F, 1.0F, 15.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.1135F, -0.8535F, -5.4377F, 3.0547F, 0.2812F, 0.791F));
		osso(p, "braco5_8", "braco5_8_r2", CubeListBuilder.create().texOffs(634, 324).addBox(-1.0F, 0.0F, -7.5F, 2.0F, 1.0F, 15.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.4625F, -0.7555F, -5.568F, 2.8517F, 0.0368F, -0.4635F));
		osso(p, "braco5_8", "braco5_8_r3", CubeListBuilder.create().texOffs(668, 324).addBox(-1.0F, 0.0F, -7.5F, 2.0F, 1.0F, 15.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.1427F, -1.3387F, -5.4776F, 3.0127F, -0.2576F, -1.6983F));
		osso(p, "braco5_8", "braco5_8_r4", CubeListBuilder.create().texOffs(702, 324).addBox(-1.0F, 0.0F, -7.5F, 2.0F, 1.0F, 15.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.596F, -1.7972F, -5.2913F, -2.9595F, -0.1954F, -2.9921F));
		osso(p, "braco5_8", "braco5_8_r5", CubeListBuilder.create().texOffs(736, 324).addBox(-1.0F, 0.0F, -7.5F, 2.0F, 1.0F, 15.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.1961F, -1.4974F, -5.2667F, -2.9355F, 0.1351F, 2.0724F));
		osso(p, "bracos", "braco6_1", CubeListBuilder.create(), PartPose.offset(1.3959F, 3.8797F, -1.0F));
		osso(p, "braco6_1", "braco6_1_r1", CubeListBuilder.create().texOffs(956, 122).addBox(-3.0F, 0.0F, -8.5F, 6.0F, 1.0F, 17.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.5223F, 4.7352F, -6.878F, 3.0485F, -0.5784F, 1.4737F));
		osso(p, "braco6_1", "braco6_1_r2", CubeListBuilder.create().texOffs(0, 141).addBox(-3.0F, 0.0F, -8.5F, 6.0F, 1.0F, 17.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0996F, 7.173F, -5.0019F, -2.637F, -0.2058F, 0.1461F));
		osso(p, "braco6_1", "braco6_1_r3", CubeListBuilder.create().texOffs(46, 141).addBox(-3.0F, 0.0F, -8.5F, 6.0F, 1.0F, 17.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(3.811F, 5.6669F, -5.5416F, -2.7695F, 0.4339F, -0.9641F));
		osso(p, "braco6_1", "braco6_1_r4", CubeListBuilder.create().texOffs(92, 141).addBox(-3.0F, 0.0F, -8.5F, 6.0F, 1.0F, 17.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(3.4829F, 2.2984F, -7.7512F, 2.7837F, 0.4827F, -2.3926F));
		osso(p, "braco6_1", "braco6_1_r5", CubeListBuilder.create().texOffs(80, 122).addBox(-3.5F, 0.0F, -8.5F, 7.0F, 1.0F, 17.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.4313F, 1.7225F, -8.5772F, 2.5386F, -0.1339F, 2.7561F));
		osso(p, "braco6_1", "braco6_2", CubeListBuilder.create(), PartPose.offset(1.776F, 8.6384F, -13.5F));
		osso(p, "braco6_2", "braco6_2_r1", CubeListBuilder.create().texOffs(864, 42).addBox(-3.0F, 0.0F, -9.5F, 6.0F, 1.0F, 19.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.49F, 4.3608F, -6.1674F, 3.1191F, -0.5437F, 1.473F));
		osso(p, "braco6_2", "braco6_2_r2", CubeListBuilder.create().texOffs(0, 63).addBox(-2.5F, 0.0F, -9.5F, 5.0F, 1.0F, 19.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.2828F, 6.4787F, -4.721F, -2.5997F, -0.1752F, 0.1642F));
		osso(p, "braco6_2", "braco6_2_r3", CubeListBuilder.create().texOffs(914, 42).addBox(-3.0F, 0.0F, -9.5F, 6.0F, 1.0F, 19.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.8312F, 5.2425F, -5.2126F, -2.7957F, 0.4217F, -0.9685F));
		osso(p, "braco6_2", "braco6_2_r4", CubeListBuilder.create().texOffs(964, 42).addBox(-3.0F, 0.0F, -9.5F, 6.0F, 1.0F, 19.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.5484F, 2.3606F, -6.9628F, 2.7549F, 0.4417F, -2.3769F));
		osso(p, "braco6_2", "braco6_2_r5", CubeListBuilder.create().texOffs(694, 103).addBox(-3.0F, 0.0F, -9.0F, 6.0F, 1.0F, 18.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.7402F, 1.8157F, -7.5529F, 2.5597F, -0.1457F, 2.7637F));
	}

	private static void parte13(Map<String, PartDefinition> p) {
		osso(p, "braco6_2", "braco6_3", CubeListBuilder.create(), PartPose.offset(0.8694F, 8.9183F, -13.5F));
		osso(p, "braco6_3", "braco6_3_r1", CubeListBuilder.create().texOffs(742, 103).addBox(-2.5F, 0.0F, -9.0F, 5.0F, 1.0F, 18.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.0854F, 2.8185F, -6.1529F, 3.1121F, -0.388F, 1.4615F));
		osso(p, "braco6_3", "braco6_3_r2", CubeListBuilder.create().texOffs(788, 103).addBox(-2.5F, 0.0F, -9.0F, 5.0F, 1.0F, 18.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.1715F, 4.7507F, -5.2361F, -2.7667F, -0.14F, 0.1747F));
		osso(p, "braco6_3", "braco6_3_r3", CubeListBuilder.create().texOffs(834, 103).addBox(-2.5F, 0.0F, -9.0F, 5.0F, 1.0F, 18.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.4583F, 3.6207F, -5.5025F, -2.9024F, 0.2954F, -1.014F));
		osso(p, "braco6_3", "braco6_3_r4", CubeListBuilder.create().texOffs(622, 141).addBox(-2.5F, 0.0F, -8.5F, 5.0F, 1.0F, 17.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.1696F, 0.9902F, -6.5839F, 2.8716F, 0.3251F, -2.3515F));
		osso(p, "braco6_3", "braco6_3_r5", CubeListBuilder.create().texOffs(666, 141).addBox(-2.5F, 0.0F, -8.5F, 5.0F, 1.0F, 17.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.6386F, 0.4944F, -6.9859F, 2.7188F, -0.0928F, 2.7358F));
		osso(p, "braco6_3", "braco6_4", CubeListBuilder.create(), PartPose.offset(0.773F, 5.7862F, -13.5F));
		osso(p, "braco6_4", "braco6_4_r1", CubeListBuilder.create().texOffs(962, 141).addBox(-2.0F, 0.0F, -8.5F, 4.0F, 1.0F, 17.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.358F, 0.6693F, -6.1966F, 3.032F, -0.1278F, 1.429F));
		osso(p, "braco6_4", "braco6_4_r2", CubeListBuilder.create().texOffs(0, 159).addBox(-2.0F, 0.0F, -8.5F, 4.0F, 1.0F, 17.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.3048F, 2.3555F, -5.8328F, -3.082F, -0.1187F, 0.1639F));
		osso(p, "braco6_4", "braco6_4_r3", CubeListBuilder.create().texOffs(42, 159).addBox(-2.0F, 0.0F, -8.5F, 4.0F, 1.0F, 17.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.4555F, 1.3001F, -5.7355F, -3.0257F, 0.0535F, -1.0793F));
		osso(p, "braco6_4", "braco6_4_r4", CubeListBuilder.create().texOffs(412, 194).addBox(-2.0F, 0.0F, -8.0F, 4.0F, 1.0F, 16.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.1217F, -1.0383F, -6.0391F, 3.1235F, 0.1524F, -2.3492F));
		osso(p, "braco6_4", "braco6_4_r5", CubeListBuilder.create().texOffs(452, 194).addBox(-2.0F, 0.0F, -8.0F, 4.0F, 1.0F, 16.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.2352F, -1.4282F, -6.3241F, 2.9853F, 0.0406F, 2.6854F));
		osso(p, "braco6_4", "braco6_5", CubeListBuilder.create(), PartPose.offset(1.4339F, 1.1136F, -13.5F));
		osso(p, "braco6_5", "braco6_5_r1", CubeListBuilder.create().texOffs(492, 194).addBox(-2.0F, 0.0F, -8.0F, 4.0F, 1.0F, 16.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.7879F, -0.8732F, -6.2441F, 2.9611F, 0.093F, 1.3921F));
		osso(p, "braco6_5", "braco6_5_r2", CubeListBuilder.create().texOffs(84, 159).addBox(-2.0F, 0.0F, -8.5F, 4.0F, 1.0F, 17.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.6113F, 0.4849F, -6.2261F, 2.9444F, -0.1078F, 0.1499F));
		osso(p, "braco6_5", "braco6_5_r3", CubeListBuilder.create().texOffs(532, 194).addBox(-2.0F, 0.0F, -8.0F, 4.0F, 1.0F, 16.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.3177F, -0.4041F, -5.9043F, -3.1128F, -0.1602F, -1.1176F));
		osso(p, "braco6_5", "braco6_5_r4", CubeListBuilder.create().texOffs(572, 194).addBox(-2.0F, 0.0F, -8.0F, 4.0F, 1.0F, 16.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.9732F, -2.3116F, -5.7234F, -2.9558F, 0.0092F, -2.3711F));
		osso(p, "braco6_5", "braco6_5_r5", CubeListBuilder.create().texOffs(612, 194).addBox(-2.0F, 0.0F, -8.0F, 4.0F, 1.0F, 16.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0538F, -2.6015F, -5.9334F, -3.0839F, 0.1657F, 2.6613F));
		osso(p, "braco6_5", "braco6_6", CubeListBuilder.create(), PartPose.offset(1.848F, -2.3503F, -13.5F));
		osso(p, "braco6_6", "braco6_6_r1", CubeListBuilder.create().texOffs(0, 211).addBox(-1.5F, 0.0F, -8.0F, 3.0F, 1.0F, 16.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.4697F, -1.2649F, -6.226F, 2.9511F, 0.1813F, 1.3757F));
		osso(p, "braco6_6", "braco6_6_r2", CubeListBuilder.create().texOffs(38, 211).addBox(-1.5F, 0.0F, -8.0F, 3.0F, 1.0F, 16.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.6306F, -0.2278F, -6.3058F, 2.8728F, -0.0952F, 0.1445F));
		osso(p, "braco6_6", "braco6_6_r3", CubeListBuilder.create().texOffs(76, 211).addBox(-1.5F, 0.0F, -8.0F, 3.0F, 1.0F, 16.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.9437F, -0.9138F, -5.9932F, 3.1358F, -0.2414F, -1.1256F));
		osso(p, "braco6_6", "braco6_6_r4", CubeListBuilder.create().texOffs(114, 211).addBox(-1.5F, 0.0F, -8.0F, 3.0F, 1.0F, 16.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.655F, -2.3749F, -5.7202F, -2.9064F, -0.0527F, -2.3857F));
		osso(p, "braco6_6", "braco6_6_r5", CubeListBuilder.create().texOffs(152, 211).addBox(-1.5F, 0.0F, -8.0F, 3.0F, 1.0F, 16.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.1634F, -2.5919F, -5.8641F, -3.0175F, 0.208F, 2.6602F));
		osso(p, "braco6_6", "braco6_7", CubeListBuilder.create(), PartPose.offset(1.764F, -3.2515F, -13.5F));
		osso(p, "braco6_7", "braco6_7_r1", CubeListBuilder.create().texOffs(190, 211).addBox(-1.5F, 0.0F, -8.0F, 3.0F, 1.0F, 16.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.2661F, -1.0001F, -6.1425F, 2.9784F, 0.1818F, 1.3755F));
		osso(p, "braco6_7", "braco6_7_r2", CubeListBuilder.create().texOffs(228, 211).addBox(-1.5F, 0.0F, -8.0F, 3.0F, 1.0F, 16.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.5264F, -0.2589F, -6.2184F, 2.9136F, -0.068F, 0.1386F));
		osso(p, "braco6_7", "braco6_7_r3", CubeListBuilder.create().texOffs(266, 211).addBox(-1.5F, 0.0F, -8.0F, 3.0F, 1.0F, 16.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.4727F, -0.7576F, -6.023F, 3.1328F, -0.2247F, -1.1257F));
		osso(p, "braco6_7", "braco6_7_r4", CubeListBuilder.create().texOffs(304, 211).addBox(-1.5F, 0.0F, -8.0F, 3.0F, 1.0F, 16.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.265F, -1.8072F, -5.8263F, -2.9488F, -0.0698F, -2.3896F));
		osso(p, "braco6_7", "braco6_7_r5", CubeListBuilder.create().texOffs(342, 211).addBox(-1.5F, 0.0F, -8.0F, 3.0F, 1.0F, 16.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.1904F, -1.957F, -5.9002F, -3.0421F, 0.1807F, 2.6565F));
		osso(p, "braco6_7", "braco6_8", CubeListBuilder.create(), PartPose.offset(1.4486F, -2.6294F, -13.5F));
		osso(p, "braco6_8", "braco6_8_r1", CubeListBuilder.create().texOffs(532, 211).addBox(-1.0F, 0.0F, -8.0F, 2.0F, 1.0F, 16.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.4261F, -1.0209F, -6.0638F, 3.0542F, 0.174F, 1.3767F));
		osso(p, "braco6_8", "braco6_8_r2", CubeListBuilder.create().texOffs(568, 211).addBox(-1.0F, 0.0F, -8.0F, 2.0F, 1.0F, 16.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0639F, -0.566F, -6.124F, 2.9321F, -0.0279F, 0.1304F));
		osso(p, "braco6_8", "braco6_8_r3", CubeListBuilder.create().texOffs(604, 211).addBox(-1.0F, 0.0F, -8.0F, 2.0F, 1.0F, 16.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.6503F, -0.8797F, -6.0335F, 3.0681F, -0.1915F, -1.1259F));
		osso(p, "braco6_8", "braco6_8_r4", CubeListBuilder.create().texOffs(640, 211).addBox(-1.0F, 0.0F, -8.0F, 2.0F, 1.0F, 16.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.5228F, -1.5285F, -5.9173F, -3.0071F, -0.0899F, -2.3933F));
		osso(p, "braco6_8", "braco6_8_r5", CubeListBuilder.create().texOffs(676, 211).addBox(-1.0F, 0.0F, -8.0F, 2.0F, 1.0F, 16.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.1425F, -1.6157F, -5.936F, -3.0149F, 0.1353F, 2.6503F));
		osso(p, "bracos", "braco7_1", CubeListBuilder.create(), PartPose.offset(-3.5419F, 5.0421F, -1.0F));
		osso(p, "braco7_1", "braco7_1_r1", CubeListBuilder.create().texOffs(396, 260).addBox(-3.5F, 0.0F, -7.5F, 7.0F, 1.0F, 15.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-5.1415F, 1.6271F, -5.7312F, 3.0397F, -0.6312F, 2.2465F));
		osso(p, "braco7_1", "braco7_1_r2", CubeListBuilder.create().texOffs(42, 276).addBox(-3.0F, 0.0F, -7.5F, 6.0F, 1.0F, 15.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-4.8731F, 5.0768F, -3.6432F, -2.5512F, -0.2488F, 0.8873F));
		osso(p, "braco7_1", "braco7_1_r3", CubeListBuilder.create().texOffs(440, 260).addBox(-3.5F, 0.0F, -7.5F, 7.0F, 1.0F, 15.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.1388F, 6.5418F, -4.1212F, -2.7162F, 0.4533F, -0.1848F));
	}

	private static void parte14(Map<String, PartDefinition> p) {
		osso(p, "braco7_1", "braco7_1_r4", CubeListBuilder.create().texOffs(484, 260).addBox(-3.5F, 0.0F, -7.5F, 7.0F, 1.0F, 15.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.9007F, 3.9974F, -6.5047F, 2.7133F, 0.543F, -1.6484F));
		osso(p, "braco7_1", "braco7_1_r5", CubeListBuilder.create().texOffs(528, 260).addBox(-3.5F, 0.0F, -7.5F, 7.0F, 1.0F, 15.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.5731F, 0.96F, -7.4998F, 2.4477F, -0.1186F, -2.7677F));
		osso(p, "braco7_1", "braco7_2", CubeListBuilder.create(), PartPose.offset(-4.7303F, 7.2813F, -11.0F));
		osso(p, "braco7_2", "braco7_2_r1", CubeListBuilder.create().texOffs(494, 177).addBox(-3.0F, 0.0F, -8.0F, 6.0F, 1.0F, 16.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-3.3125F, 1.0537F, -5.2364F, 2.9806F, -0.4834F, 2.2139F));
		osso(p, "braco7_2", "braco7_2_r2", CubeListBuilder.create().texOffs(538, 177).addBox(-3.0F, 0.0F, -8.0F, 6.0F, 1.0F, 16.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-3.1114F, 4.0694F, -3.7257F, -2.7023F, -0.2632F, 0.8689F));
		osso(p, "braco7_2", "braco7_2_r3", CubeListBuilder.create().texOffs(582, 177).addBox(-3.0F, 0.0F, -8.0F, 6.0F, 1.0F, 16.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.103F, 5.0932F, -3.8109F, -2.7451F, 0.308F, -0.2654F));
		osso(p, "braco7_2", "braco7_2_r4", CubeListBuilder.create().texOffs(84, 276).addBox(-3.0F, 0.0F, -7.5F, 6.0F, 1.0F, 15.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.8887F, 2.7102F, -5.3742F, 2.8949F, 0.4635F, -1.6374F));
		osso(p, "braco7_2", "braco7_2_r5", CubeListBuilder.create().texOffs(126, 276).addBox(-3.0F, 0.0F, -7.5F, 6.0F, 1.0F, 15.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.2222F, 0.2137F, -6.2551F, 2.5801F, -0.0252F, -2.8333F));
		osso(p, "braco7_2", "braco7_3", CubeListBuilder.create(), PartPose.offset(-2.2552F, 6.0044F, -11.0F));
		osso(p, "braco7_3", "braco7_3_r1", CubeListBuilder.create().texOffs(770, 276).addBox(-2.5F, 0.0F, -7.5F, 5.0F, 1.0F, 15.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.5734F, 0.0928F, -5.2725F, 2.9015F, -0.2296F, 2.1489F));
		osso(p, "braco7_3", "braco7_3_r2", CubeListBuilder.create().texOffs(810, 276).addBox(-2.5F, 0.0F, -7.5F, 5.0F, 1.0F, 15.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.3726F, 2.8234F, -4.4279F, -3.0186F, -0.252F, 0.8497F));
		osso(p, "braco7_3", "braco7_3_r3", CubeListBuilder.create().texOffs(850, 276).addBox(-2.5F, 0.0F, -7.5F, 5.0F, 1.0F, 15.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.4054F, 3.4818F, -4.1107F, -2.8667F, 0.0718F, -0.3699F));
		osso(p, "braco7_3", "braco7_3_r4", CubeListBuilder.create().texOffs(190, 340).addBox(-2.5F, 0.0F, -7.0F, 5.0F, 1.0F, 14.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.9214F, 1.1582F, -4.7593F, -3.1269F, 0.2992F, -1.6442F));
		osso(p, "braco7_3", "braco7_3_r5", CubeListBuilder.create().texOffs(228, 340).addBox(-2.5F, 0.0F, -7.0F, 5.0F, 1.0F, 14.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.0805F, -0.9363F, -5.4773F, 2.8396F, 0.1106F, -2.9089F));
		osso(p, "braco7_3", "braco7_4", CubeListBuilder.create(), PartPose.offset(0.8994F, 3.2274F, -11.0F));
		osso(p, "braco7_4", "braco7_4_r1", CubeListBuilder.create().texOffs(266, 340).addBox(-2.5F, 0.0F, -7.0F, 5.0F, 1.0F, 14.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.6329F, -0.751F, -5.1919F, 2.894F, -0.0121F, 2.0938F));
		osso(p, "braco7_4", "braco7_4_r2", CubeListBuilder.create().texOffs(702, 340).addBox(-2.0F, 0.0F, -7.0F, 4.0F, 1.0F, 14.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.4014F, 1.6178F, -4.8768F, 3.0156F, -0.2012F, 0.8398F));
		osso(p, "braco7_4", "braco7_4_r3", CubeListBuilder.create().texOffs(304, 340).addBox(-2.5F, 0.0F, -7.0F, 5.0F, 1.0F, 14.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.9124F, 2.0872F, -4.4142F, -3.0073F, -0.1117F, -0.4296F));
		osso(p, "braco7_4", "braco7_4_r4", CubeListBuilder.create().texOffs(738, 340).addBox(-2.0F, 0.0F, -7.0F, 4.0F, 1.0F, 14.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(3.1109F, 0.0085F, -4.4433F, -2.9671F, 0.1316F, -1.6682F));
		osso(p, "braco7_4", "braco7_4_r5", CubeListBuilder.create().texOffs(310, 384).addBox(-2.0F, 0.0F, -6.5F, 4.0F, 1.0F, 13.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.5378F, -1.7456F, -4.9239F, 3.0794F, 0.1935F, -2.9414F));
		osso(p, "braco7_4", "braco7_5", CubeListBuilder.create(), PartPose.offset(2.4317F, 0.7508F, -11.0F));
		osso(p, "braco7_5", "braco7_5_r1", CubeListBuilder.create().texOffs(774, 340).addBox(-2.0F, 0.0F, -7.0F, 4.0F, 1.0F, 14.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.5275F, -0.778F, -5.0463F, 2.9431F, 0.0522F, 2.0787F));
		osso(p, "braco7_5", "braco7_5_r2", CubeListBuilder.create().texOffs(810, 340).addBox(-2.0F, 0.0F, -7.0F, 4.0F, 1.0F, 14.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.3118F, 1.1593F, -4.9351F, 2.9849F, -0.145F, 0.8344F));
		osso(p, "braco7_5", "braco7_5_r3", CubeListBuilder.create().texOffs(846, 340).addBox(-2.0F, 0.0F, -7.0F, 4.0F, 1.0F, 14.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.5714F, 1.5376F, -4.59F, -3.0744F, -0.142F, -0.4378F));
		osso(p, "braco7_5", "braco7_5_r4", CubeListBuilder.create().texOffs(882, 340).addBox(-2.0F, 0.0F, -7.0F, 4.0F, 1.0F, 14.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.5196F, -0.166F, -4.4881F, -2.9805F, 0.057F, -1.6817F));
		osso(p, "braco7_5", "braco7_5_r5", CubeListBuilder.create().texOffs(918, 340).addBox(-2.0F, 0.0F, -7.0F, 4.0F, 1.0F, 14.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.2224F, -1.5971F, -4.7701F, 3.1391F, 0.1777F, -2.9434F));
		osso(p, "braco7_5", "braco7_6", CubeListBuilder.create(), PartPose.offset(2.0915F, 0.1205F, -11.0F));
		osso(p, "braco7_6", "braco7_6_r1", CubeListBuilder.create().texOffs(344, 384).addBox(-1.5F, 0.0F, -6.5F, 3.0F, 1.0F, 13.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.73F, -0.3228F, -4.8857F, 3.0046F, 0.0146F, 2.0827F));
		osso(p, "braco7_6", "braco7_6_r2", CubeListBuilder.create().texOffs(376, 384).addBox(-1.5F, 0.0F, -6.5F, 3.0F, 1.0F, 13.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.5596F, 1.1801F, -4.8152F, 3.0846F, -0.0902F, 0.8301F));
		osso(p, "braco7_6", "braco7_6_r3", CubeListBuilder.create().texOffs(408, 355).addBox(-1.5F, 0.0F, -7.0F, 3.0F, 1.0F, 14.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.9157F, 1.4769F, -4.6651F, -3.076F, -0.0704F, -0.4323F));
		osso(p, "braco7_6", "braco7_6_r4", CubeListBuilder.create().texOffs(442, 355).addBox(-1.5F, 0.0F, -7.0F, 3.0F, 1.0F, 14.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.6572F, 0.1574F, -4.643F, -3.0802F, 0.0466F, -1.6837F));
		osso(p, "braco7_6", "braco7_6_r5", CubeListBuilder.create().texOffs(476, 355).addBox(-1.5F, 0.0F, -7.0F, 3.0F, 1.0F, 14.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.6401F, -0.9549F, -4.7793F, 3.0779F, 0.0994F, -2.9431F));
		osso(p, "braco7_6", "braco7_7", CubeListBuilder.create(), PartPose.offset(0.9764F, 0.6679F, -11.0F));
		osso(p, "braco7_7", "braco7_7_r1", CubeListBuilder.create().texOffs(408, 384).addBox(-1.5F, 0.0F, -6.5F, 3.0F, 1.0F, 13.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.9151F, -0.4099F, -4.7431F, 3.1147F, 0.0247F, 2.0886F));
		osso(p, "braco7_7", "braco7_7_r2", CubeListBuilder.create().texOffs(510, 355).addBox(-1.5F, 0.0F, -7.0F, 3.0F, 1.0F, 14.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.7948F, 0.6676F, -4.7703F, 3.1326F, 0.0158F, 0.8292F));
		osso(p, "braco7_7", "braco7_7_r3", CubeListBuilder.create().texOffs(544, 355).addBox(-1.5F, 0.0F, -7.0F, 3.0F, 1.0F, 14.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.2698F, 0.8836F, -4.7708F, 3.1258F, -0.0149F, -0.4264F));
		osso(p, "braco7_7", "braco7_7_r4", CubeListBuilder.create().texOffs(578, 355).addBox(-1.5F, 0.0F, -7.0F, 3.0F, 1.0F, 14.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.8076F, -0.0603F, -4.744F, 3.1046F, -0.025F, -1.682F));
		osso(p, "braco7_7", "braco7_7_r5", CubeListBuilder.create().texOffs(440, 384).addBox(-1.5F, 0.0F, -6.5F, 3.0F, 1.0F, 13.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0752F, -0.8597F, -4.7269F, 3.0971F, -0.0005F, -2.9414F));
		osso(p, "braco7_7", "braco7_8", CubeListBuilder.create(), PartPose.offset(-0.1679F, 0.1438F, -11.0F));
		osso(p, "braco7_8", "braco7_8_r1", CubeListBuilder.create().texOffs(612, 355).addBox(-1.5F, 0.0F, -7.0F, 3.0F, 1.0F, 14.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.8287F, -1.5437F, -4.6861F, -3.0002F, 0.1138F, 2.0997F));
	}

	private static void parte15(Map<String, PartDefinition> p) {
		osso(p, "braco7_8", "braco7_8_r2", CubeListBuilder.create().texOffs(646, 355).addBox(-1.5F, 0.0F, -7.0F, 3.0F, 1.0F, 14.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.7597F, -0.8863F, -4.7958F, 3.0094F, 0.1516F, 0.8288F));
		osso(p, "braco7_8", "braco7_8_r3", CubeListBuilder.create().texOffs(746, 355).addBox(-1.0F, 0.0F, -7.0F, 2.0F, 1.0F, 14.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.1041F, -0.7533F, -4.85F, 2.8842F, -0.0202F, -0.4195F));
		osso(p, "braco7_8", "braco7_8_r4", CubeListBuilder.create().texOffs(680, 355).addBox(-1.5F, 0.0F, -7.0F, 3.0F, 1.0F, 14.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.2321F, -1.3285F, -4.7738F, 3.0776F, -0.1644F, -1.6754F));
		osso(p, "braco7_8", "braco7_8_r5", CubeListBuilder.create().texOffs(778, 355).addBox(-1.0F, 0.0F, -7.0F, 2.0F, 1.0F, 14.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.2157F, -1.817F, -4.6725F, -2.9584F, -0.0808F, -2.9415F));
		osso(p, "bracos", "braco8_1", CubeListBuilder.create(), PartPose.offset(-8.5085F, 2.8432F, -1.0F));
		osso(p, "braco8_1", "braco8_1_r1", CubeListBuilder.create().texOffs(976, 159).addBox(-3.5F, 0.0F, -8.0F, 7.0F, 1.0F, 16.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-3.7352F, -1.224F, -7.023F, 2.8093F, -0.4404F, -3.1327F));
		osso(p, "braco8_1", "braco8_1_r2", CubeListBuilder.create().texOffs(50, 177).addBox(-3.5F, 0.0F, -8.0F, 7.0F, 1.0F, 16.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-6.4156F, 1.0268F, -5.0108F, -2.7705F, -0.3898F, 1.7557F));
		osso(p, "braco8_1", "braco8_1_r3", CubeListBuilder.create().texOffs(96, 177).addBox(-3.5F, 0.0F, -8.0F, 7.0F, 1.0F, 16.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-4.8471F, 4.7213F, -4.5384F, -2.6581F, 0.1922F, 0.6202F));
		osso(p, "braco8_1", "braco8_1_r4", CubeListBuilder.create().texOffs(572, 260).addBox(-3.5F, 0.0F, -7.5F, 7.0F, 1.0F, 15.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.1974F, 4.7537F, -6.2586F, 3.0241F, 0.5218F, -0.6985F));
		osso(p, "braco8_1", "braco8_1_r5", CubeListBuilder.create().texOffs(616, 260).addBox(-3.5F, 0.0F, -7.5F, 7.0F, 1.0F, 15.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.5102F, 1.0793F, -7.7942F, 2.5372F, 0.1172F, -1.9723F));
		osso(p, "braco8_1", "braco8_2", CubeListBuilder.create(), PartPose.offset(-6.6822F, 4.1429F, -12.25F));
		osso(p, "braco8_2", "braco8_2_r1", CubeListBuilder.create().texOffs(626, 177).addBox(-3.0F, 0.0F, -8.0F, 6.0F, 1.0F, 16.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.5538F, -1.1529F, -6.1495F, 2.8426F, -0.283F, 3.1014F));
		osso(p, "braco8_2", "braco8_2_r2", CubeListBuilder.create().texOffs(670, 177).addBox(-3.0F, 0.0F, -8.0F, 6.0F, 1.0F, 16.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-3.9457F, 0.8709F, -4.9098F, -2.9834F, -0.3206F, 1.7715F));
		osso(p, "braco8_2", "braco8_2_r3", CubeListBuilder.create().texOffs(714, 177).addBox(-3.0F, 0.0F, -8.0F, 6.0F, 1.0F, 16.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.589F, 3.9351F, -4.4253F, -2.7908F, 0.0835F, 0.5691F));
		osso(p, "braco8_2", "braco8_2_r4", CubeListBuilder.create().texOffs(210, 194).addBox(-2.5F, 0.0F, -8.0F, 5.0F, 1.0F, 16.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.6415F, 3.8051F, -5.3656F, -3.1077F, 0.3768F, -0.7022F));
		osso(p, "braco8_2", "braco8_2_r5", CubeListBuilder.create().texOffs(168, 276).addBox(-3.0F, 0.0F, -7.5F, 6.0F, 1.0F, 15.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.2813F, 0.6605F, -6.4312F, 2.7758F, 0.1436F, -1.9876F));
		osso(p, "braco8_2", "braco8_3", CubeListBuilder.create(), PartPose.offset(-2.9946F, 3.6742F, -12.25F));
		osso(p, "braco8_3", "braco8_3_r1", CubeListBuilder.create().texOffs(890, 276).addBox(-2.5F, 0.0F, -7.5F, 5.0F, 1.0F, 15.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.5775F, -1.4348F, -5.8453F, 2.935F, -0.1379F, 3.0661F));
		osso(p, "braco8_3", "braco8_3_r2", CubeListBuilder.create().texOffs(930, 276).addBox(-2.5F, 0.0F, -7.5F, 5.0F, 1.0F, 15.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.7068F, 0.3941F, -5.2206F, -3.1273F, -0.2155F, 1.787F));
		osso(p, "braco8_3", "braco8_3_r3", CubeListBuilder.create().texOffs(970, 276).addBox(-2.5F, 0.0F, -7.5F, 5.0F, 1.0F, 15.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.5527F, 3.0055F, -4.8503F, -2.9616F, 0.0055F, 0.5401F));
		osso(p, "braco8_3", "braco8_3_r4", CubeListBuilder.create().texOffs(0, 292).addBox(-2.5F, 0.0F, -7.5F, 5.0F, 1.0F, 15.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.2899F, 2.7905F, -5.2461F, -3.0757F, 0.219F, -0.7097F));
		osso(p, "braco8_3", "braco8_3_r5", CubeListBuilder.create().texOffs(40, 292).addBox(-2.5F, 0.0F, -7.5F, 5.0F, 1.0F, 15.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.8926F, 0.0462F, -5.861F, 2.9681F, 0.129F, -1.9869F));
		osso(p, "braco8_3", "braco8_4", CubeListBuilder.create(), PartPose.offset(-0.8903F, 2.2702F, -12.25F));
		osso(p, "braco8_4", "braco8_4_r1", CubeListBuilder.create().texOffs(0, 308).addBox(-2.0F, 0.0F, -7.5F, 4.0F, 1.0F, 15.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.7287F, -1.4858F, -5.5936F, 3.0164F, -0.1257F, 3.0623F));
		osso(p, "braco8_4", "braco8_4_r2", CubeListBuilder.create().texOffs(38, 308).addBox(-2.0F, 0.0F, -7.5F, 4.0F, 1.0F, 15.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.5251F, 0.0671F, -5.2059F, -3.0957F, -0.1359F, 1.7943F));
		osso(p, "braco8_4", "braco8_4_r3", CubeListBuilder.create().texOffs(76, 308).addBox(-2.0F, 0.0F, -7.5F, 4.0F, 1.0F, 15.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.5833F, 2.2741F, -5.0664F, -3.0215F, 0.0417F, 0.5462F));
		osso(p, "braco8_4", "braco8_4_r4", CubeListBuilder.create().texOffs(114, 308).addBox(-2.0F, 0.0F, -7.5F, 4.0F, 1.0F, 15.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.7951F, 2.0851F, -5.3679F, 3.1371F, 0.1618F, -0.7129F));
		osso(p, "braco8_4", "braco8_4_r5", CubeListBuilder.create().texOffs(152, 308).addBox(-2.0F, 0.0F, -7.5F, 4.0F, 1.0F, 15.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.3232F, -0.2386F, -5.6937F, 2.9857F, 0.0581F, -1.9741F));
		osso(p, "braco8_4", "braco8_5", CubeListBuilder.create(), PartPose.offset(-1.2146F, 1.296F, -12.25F));
		osso(p, "braco8_5", "braco8_5_r1", CubeListBuilder.create().texOffs(190, 308).addBox(-2.0F, 0.0F, -7.5F, 4.0F, 1.0F, 15.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.3104F, -1.4301F, -5.4154F, 3.0855F, -0.1827F, 3.0646F));
		osso(p, "braco8_5", "braco8_5_r2", CubeListBuilder.create().texOffs(228, 308).addBox(-2.0F, 0.0F, -7.5F, 4.0F, 1.0F, 15.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.7682F, -0.1683F, -5.1081F, -2.9793F, -0.0731F, 1.8016F));
		osso(p, "braco8_5", "braco8_5_r3", CubeListBuilder.create().texOffs(266, 308).addBox(-2.0F, 0.0F, -7.5F, 4.0F, 1.0F, 15.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.0307F, 1.6347F, -5.1848F, -3.0175F, 0.1371F, 0.5582F));
		osso(p, "braco8_5", "braco8_5_r4", CubeListBuilder.create().texOffs(304, 308).addBox(-2.0F, 0.0F, -7.5F, 4.0F, 1.0F, 15.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.117F, 1.4872F, -5.5395F, 3.023F, 0.158F, -0.7135F));
		osso(p, "braco8_5", "braco8_5_r5", CubeListBuilder.create().texOffs(342, 308).addBox(-2.0F, 0.0F, -7.5F, 4.0F, 1.0F, 15.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.3282F, -0.407F, -5.6819F, 2.9129F, -0.0393F, -1.9591F));
		osso(p, "braco8_5", "braco8_6", CubeListBuilder.create(), PartPose.offset(-2.5887F, 0.5585F, -12.25F));
		osso(p, "braco8_6", "braco8_6_r1", CubeListBuilder.create().texOffs(380, 308).addBox(-2.0F, 0.0F, -7.5F, 4.0F, 1.0F, 15.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.2739F, -1.7987F, -5.2646F, -3.0721F, -0.1633F, 3.0735F));
		osso(p, "braco8_6", "braco8_6_r2", CubeListBuilder.create().texOffs(180, 324).addBox(-1.5F, 0.0F, -7.5F, 3.0F, 1.0F, 15.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.4287F, -0.8347F, -5.1539F, -2.9343F, 0.0442F, 1.8258F));
		osso(p, "braco8_6", "braco8_6_r3", CubeListBuilder.create().texOffs(418, 308).addBox(-2.0F, 0.0F, -7.5F, 4.0F, 1.0F, 15.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.889F, 0.5607F, -5.3725F, -3.1153F, 0.1907F, 0.5679F));
		osso(p, "braco8_6", "braco8_6_r4", CubeListBuilder.create().texOffs(456, 308).addBox(-2.0F, 0.0F, -7.5F, 4.0F, 1.0F, 15.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.4008F, 0.4592F, -5.6183F, 2.9184F, 0.0735F, -0.6956F));
		osso(p, "braco8_6", "braco8_6_r5", CubeListBuilder.create().texOffs(216, 324).addBox(-1.5F, 0.0F, -7.5F, 3.0F, 1.0F, 15.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.0206F, -0.999F, -5.5516F, 2.9435F, -0.1451F, -1.9398F));
	}

	private static void parte16(Map<String, PartDefinition> p) {
		osso(p, "braco8_6", "braco8_7", CubeListBuilder.create(), PartPose.offset(-2.723F, -1.076F, -12.25F));
		osso(p, "braco8_7", "braco8_7_r1", CubeListBuilder.create().texOffs(252, 324).addBox(-1.5F, 0.0F, -7.5F, 3.0F, 1.0F, 15.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0372F, -2.4264F, -5.1819F, -2.9092F, 0.0154F, 3.1148F));
		osso(p, "braco8_7", "braco8_7_r2", CubeListBuilder.create().texOffs(288, 324).addBox(-1.5F, 0.0F, -7.5F, 3.0F, 1.0F, 15.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.8092F, -1.7817F, -5.3399F, -3.0823F, 0.2228F, 1.8524F));
		osso(p, "braco8_7", "braco8_7_r3", CubeListBuilder.create().texOffs(324, 324).addBox(-1.5F, 0.0F, -7.5F, 3.0F, 1.0F, 15.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.4376F, -0.7853F, -5.5689F, 2.9144F, 0.1214F, 0.5892F));
		osso(p, "braco8_7", "braco8_7_r4", CubeListBuilder.create().texOffs(770, 324).addBox(-1.0F, 0.0F, -7.5F, 2.0F, 1.0F, 15.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.6384F, -0.8142F, -5.5523F, 2.9077F, -0.1475F, -0.651F));
		osso(p, "braco8_7", "braco8_7_r5", CubeListBuilder.create().texOffs(360, 324).addBox(-1.5F, 0.0F, -7.5F, 3.0F, 1.0F, 15.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.9318F, -1.8284F, -5.3131F, -3.0897F, -0.212F, -1.9277F));
		osso(p, "braco8_7", "braco8_8", CubeListBuilder.create(), PartPose.offset(-0.0201F, -3.3175F, -12.25F));
		osso(p, "braco8_8", "braco8_8_r1", CubeListBuilder.create().texOffs(380, 211).addBox(-1.5F, 0.0F, -8.0F, 3.0F, 1.0F, 16.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.1828F, -2.4995F, -5.2488F, -2.8317F, 0.2396F, -3.107F));
		osso(p, "braco8_8", "braco8_8_r2", CubeListBuilder.create().texOffs(418, 211).addBox(-1.5F, 0.0F, -8.0F, 3.0F, 1.0F, 16.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.6737F, -2.1418F, -5.4961F, 2.8946F, 0.368F, 1.8527F));
		osso(p, "braco8_8", "braco8_8_r3", CubeListBuilder.create().texOffs(456, 211).addBox(-1.5F, 0.0F, -8.0F, 3.0F, 1.0F, 16.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.9011F, -1.5267F, -5.6393F, 2.6595F, -0.0144F, 0.6286F));
		osso(p, "braco8_8", "braco8_8_r4", CubeListBuilder.create().texOffs(494, 211).addBox(-1.5F, 0.0F, -8.0F, 3.0F, 1.0F, 16.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.5508F, -1.5042F, -5.4805F, 3.0491F, -0.3783F, -0.6124F));
		osso(p, "braco8_8", "braco8_8_r5", CubeListBuilder.create().texOffs(712, 211).addBox(-1.0F, 0.0F, -8.0F, 2.0F, 1.0F, 16.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.7249F, -2.1054F, -5.2392F, -2.7382F, -0.215F, -1.9249F));
		osso(p, "cabeca", "tentaculos", CubeListBuilder.create(), PartPose.offset(0.0F, 0.0F, -18.0F));
		osso(p, "tentaculos", "tentaculo_esq1", CubeListBuilder.create(), PartPose.offset(-5.0F, 3.0F, 0.0F));
		osso(p, "tentaculo_esq1", "tentaculo_esq1_r1", CubeListBuilder.create().texOffs(844, 0).addBox(-2.5F, 0.0F, -10.0F, 5.0F, 1.0F, 20.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-3.9643F, -0.5731F, -8.6368F, 2.906F, -0.398F, -2.9679F));
		osso(p, "tentaculo_esq1", "tentaculo_esq1_r2", CubeListBuilder.create().texOffs(350, 21).addBox(-2.0F, 0.0F, -10.0F, 4.0F, 1.0F, 20.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-5.7947F, 0.4645F, -7.6396F, -2.7928F, -0.3103F, 1.9629F));
		osso(p, "tentaculo_esq1", "tentaculo_esq1_r3", CubeListBuilder.create().texOffs(398, 21).addBox(-2.0F, 0.0F, -10.0F, 4.0F, 1.0F, 20.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-5.3358F, 2.7438F, -7.4859F, -2.7211F, 0.2F, 0.8002F));
		osso(p, "tentaculo_esq1", "tentaculo_esq1_r4", CubeListBuilder.create().texOffs(894, 0).addBox(-2.5F, 0.0F, -10.0F, 5.0F, 1.0F, 20.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-3.2218F, 3.1148F, -8.3882F, 3.0367F, 0.4426F, -0.5157F));
		osso(p, "tentaculo_esq1", "tentaculo_esq1_r5", CubeListBuilder.create().texOffs(144, 63).addBox(-2.0F, 0.0F, -9.5F, 4.0F, 1.0F, 19.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-2.3741F, 1.0648F, -9.0995F, 2.646F, 0.066F, -1.7695F));
		osso(p, "tentaculo_esq1", "tentaculo_esq2", CubeListBuilder.create(), PartPose.offset(-8.2763F, 2.7259F, -16.5F));
		osso(p, "tentaculo_esq2", "tentaculo_esq2_r1", CubeListBuilder.create().texOffs(446, 21).addBox(-2.0F, 0.0F, -10.0F, 4.0F, 1.0F, 20.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-2.071F, -0.6766F, -7.8442F, 2.9599F, -0.2751F, -2.9924F));
		osso(p, "tentaculo_esq2", "tentaculo_esq2_r2", CubeListBuilder.create().texOffs(494, 21).addBox(-2.0F, 0.0F, -10.0F, 4.0F, 1.0F, 20.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-3.7707F, 0.2742F, -7.1978F, -2.9266F, -0.2398F, 1.9814F));
		osso(p, "tentaculo_esq2", "tentaculo_esq2_r3", CubeListBuilder.create().texOffs(542, 21).addBox(-2.0F, 0.0F, -10.0F, 4.0F, 1.0F, 20.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-3.3612F, 2.2874F, -7.0538F, -2.8406F, 0.1246F, 0.7735F));
		osso(p, "tentaculo_esq2", "tentaculo_esq2_r4", CubeListBuilder.create().texOffs(590, 21).addBox(-2.0F, 0.0F, -10.0F, 4.0F, 1.0F, 20.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-1.4085F, 2.5809F, -7.6112F, 3.107F, 0.3205F, -0.51F));
		osso(p, "tentaculo_esq2", "tentaculo_esq2_r5", CubeListBuilder.create().texOffs(190, 63).addBox(-2.0F, 0.0F, -9.5F, 4.0F, 1.0F, 19.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-0.611F, 0.7491F, -8.0997F, 2.8134F, 0.07F, -1.7714F));
		osso(p, "tentaculo_esq2", "tentaculo_esq3", CubeListBuilder.create(), PartPose.offset(-5.045F, 2.2956F, -16.5F));
		osso(p, "tentaculo_esq3", "tentaculo_esq3_r1", CubeListBuilder.create().texOffs(236, 63).addBox(-2.0F, 0.0F, -9.5F, 4.0F, 1.0F, 19.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-0.5611F, -0.9455F, -7.6892F, 3.0335F, -0.1392F, -3.0119F));
		osso(p, "tentaculo_esq3", "tentaculo_esq3_r2", CubeListBuilder.create().texOffs(230, 83).addBox(-1.5F, 0.0F, -9.5F, 3.0F, 1.0F, 19.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-2.2114F, -0.0297F, -7.3573F, -3.0761F, -0.1419F, 1.9984F));
		osso(p, "tentaculo_esq3", "tentaculo_esq3_r3", CubeListBuilder.create().texOffs(282, 63).addBox(-2.0F, 0.0F, -9.5F, 4.0F, 1.0F, 19.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-1.8351F, 1.8495F, -7.2505F, -2.9964F, 0.0513F, 0.7547F));
		osso(p, "tentaculo_esq3", "tentaculo_esq3_r4", CubeListBuilder.create().texOffs(328, 63).addBox(-2.0F, 0.0F, -9.5F, 4.0F, 1.0F, 19.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(0.0478F, 2.095F, -7.5165F, -3.1187F, 0.1741F, -0.5066F));
		osso(p, "tentaculo_esq3", "tentaculo_esq3_r5", CubeListBuilder.create().texOffs(374, 63).addBox(-2.0F, 0.0F, -9.5F, 4.0F, 1.0F, 19.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(0.8352F, 0.3676F, -7.7876F, 3.0087F, 0.0557F, -1.7685F));
		osso(p, "tentaculo_esq3", "tentaculo_esq4", CubeListBuilder.create(), PartPose.offset(-1.7923F, 1.5028F, -16.5F));
		osso(p, "tentaculo_esq4", "tentaculo_esq4_r1", CubeListBuilder.create().texOffs(420, 63).addBox(-2.0F, 0.0F, -9.5F, 4.0F, 1.0F, 19.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-0.4625F, -1.348F, -7.5712F, 3.0978F, -0.1186F, -3.0156F));
		osso(p, "tentaculo_esq4", "tentaculo_esq4_r2", CubeListBuilder.create().texOffs(274, 83).addBox(-1.5F, 0.0F, -9.5F, 3.0F, 1.0F, 19.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-2.0474F, -0.4683F, -7.3507F, -3.0766F, -0.0772F, 2.0053F));
		osso(p, "tentaculo_esq4", "tentaculo_esq4_r3", CubeListBuilder.create().texOffs(466, 63).addBox(-2.0F, 0.0F, -9.5F, 4.0F, 1.0F, 19.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-1.7023F, 1.3236F, -7.3433F, -3.0601F, 0.0707F, 0.7557F));
		osso(p, "tentaculo_esq4", "tentaculo_esq4_r4", CubeListBuilder.create().texOffs(512, 63).addBox(-2.0F, 0.0F, -9.5F, 4.0F, 1.0F, 19.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(0.0958F, 1.5513F, -7.5593F, 3.124F, 0.1211F, -0.5068F));
		osso(p, "tentaculo_esq4", "tentaculo_esq4_r5", CubeListBuilder.create().texOffs(318, 83).addBox(-1.5F, 0.0F, -9.5F, 3.0F, 1.0F, 19.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(0.862F, -0.0999F, -7.7001F, 3.047F, 0.004F, -1.761F));
		osso(p, "tentaculo_esq4", "tentaculo_esq5", CubeListBuilder.create(), PartPose.offset(-1.4481F, 0.4727F, -16.5F));
		osso(p, "tentaculo_esq5", "tentaculo_esq5_r1", CubeListBuilder.create().texOffs(362, 83).addBox(-1.5F, 0.0F, -9.5F, 3.0F, 1.0F, 19.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-1.4432F, -1.8135F, -7.4908F, -3.1297F, -0.1979F, -3.0172F));
		osso(p, "tentaculo_esq5", "tentaculo_esq5_r2", CubeListBuilder.create().texOffs(406, 83).addBox(-1.5F, 0.0F, -9.5F, 3.0F, 1.0F, 19.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-2.9759F, -0.9512F, -7.2201F, -2.9396F, -0.0498F, 2.0066F));
	}

	private static void parte17(Map<String, PartDefinition> p) {
		osso(p, "tentaculo_esq5", "tentaculo_esq5_r3", CubeListBuilder.create().texOffs(450, 83).addBox(-1.5F, 0.0F, -9.5F, 3.0F, 1.0F, 19.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-2.6574F, 0.7939F, -7.3476F, -3.024F, 0.1667F, 0.7638F));
		osso(p, "tentaculo_esq5", "tentaculo_esq5_r4", CubeListBuilder.create().texOffs(494, 83).addBox(-1.5F, 0.0F, -9.5F, 3.0F, 1.0F, 19.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-0.9278F, 1.0102F, -7.6972F, 3.0142F, 0.1528F, -0.5125F));
		osso(p, "tentaculo_esq5", "tentaculo_esq5_r5", CubeListBuilder.create().texOffs(538, 83).addBox(-1.5F, 0.0F, -9.5F, 3.0F, 1.0F, 19.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-0.1774F, -0.6013F, -7.7857F, 2.9502F, -0.0718F, -1.7513F));
		osso(p, "tentaculo_esq5", "tentaculo_esq6", CubeListBuilder.create(), PartPose.offset(-3.4949F, -0.6319F, -16.5F));
		osso(p, "tentaculo_esq6", "tentaculo_esq6_r1", CubeListBuilder.create().texOffs(638, 21).addBox(-2.0F, 0.0F, -10.0F, 4.0F, 1.0F, 20.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-1.9051F, -2.2644F, -7.4269F, -3.0795F, -0.2315F, -3.0178F));
		osso(p, "tentaculo_esq6", "tentaculo_esq6_r2", CubeListBuilder.create().texOffs(576, 42).addBox(-1.5F, 0.0F, -10.0F, 3.0F, 1.0F, 20.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-3.4397F, -1.4037F, -7.163F, -2.857F, -0.0105F, 2.0148F));
		osso(p, "tentaculo_esq6", "tentaculo_esq6_r3", CubeListBuilder.create().texOffs(686, 21).addBox(-2.0F, 0.0F, -10.0F, 4.0F, 1.0F, 20.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-3.1414F, 0.3349F, -7.3968F, -3.022F, 0.2248F, 0.7691F));
		osso(p, "tentaculo_esq6", "tentaculo_esq6_r4", CubeListBuilder.create().texOffs(734, 21).addBox(-2.0F, 0.0F, -10.0F, 4.0F, 1.0F, 20.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-1.4225F, 0.5488F, -7.8051F, 2.9322F, 0.1488F, -0.5111F));
		osso(p, "tentaculo_esq6", "tentaculo_esq6_r5", CubeListBuilder.create().texOffs(622, 42).addBox(-1.5F, 0.0F, -10.0F, 3.0F, 1.0F, 20.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-0.6583F, -1.0577F, -7.8237F, 2.8968F, -0.1317F, -1.7407F));
		osso(p, "tentaculo_esq6", "tentaculo_esq7", CubeListBuilder.create(), PartPose.offset(-4.5827F, -1.6368F, -16.5F));
		osso(p, "tentaculo_esq7", "tentaculo_esq7_r1", CubeListBuilder.create().texOffs(558, 63).addBox(-2.0F, 0.0F, -9.5F, 4.0F, 1.0F, 19.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-0.7831F, -2.8528F, -7.2953F, -2.9985F, -0.1207F, -2.9583F));
		osso(p, "tentaculo_esq7", "tentaculo_esq7_r2", CubeListBuilder.create().texOffs(782, 21).addBox(-2.0F, 0.0F, -10.0F, 4.0F, 1.0F, 20.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-2.3747F, -1.9141F, -7.271F, -2.9438F, 0.0911F, 1.9653F));
		osso(p, "tentaculo_esq7", "tentaculo_esq7_r3", CubeListBuilder.create().texOffs(830, 21).addBox(-2.0F, 0.0F, -10.0F, 4.0F, 1.0F, 20.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-2.0315F, 0.1458F, -7.5919F, -3.1166F, 0.1674F, 0.8398F));
		osso(p, "tentaculo_esq7", "tentaculo_esq7_r4", CubeListBuilder.create().texOffs(604, 63).addBox(-2.0F, 0.0F, -9.5F, 4.0F, 1.0F, 19.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-0.2278F, 0.4801F, -7.8144F, 2.9796F, 0.0131F, -0.5329F));
		osso(p, "tentaculo_esq7", "tentaculo_esq7_r5", CubeListBuilder.create().texOffs(650, 63).addBox(-2.0F, 0.0F, -9.5F, 4.0F, 1.0F, 19.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(0.5437F, -1.3731F, -7.6311F, 3.0332F, -0.1524F, -1.7359F));
		osso(p, "tentaculo_esq7", "tentaculo_esq8", CubeListBuilder.create(), PartPose.offset(-2.2514F, -2.3833F, -16.5F));
		osso(p, "tentaculo_esq8", "tentaculo_esq8_r1", CubeListBuilder.create().texOffs(944, 0).addBox(-2.5F, 0.0F, -10.0F, 5.0F, 1.0F, 20.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(1.1871F, -4.1647F, -7.0505F, -2.8516F, 0.0572F, -2.7558F));
		osso(p, "tentaculo_esq8", "tentaculo_esq8_r2", CubeListBuilder.create().texOffs(0, 0).addBox(-3.5F, 0.0F, -10.0F, 7.0F, 1.0F, 20.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-0.4544F, -2.8159F, -7.4673F, 3.0852F, 0.1778F, 1.7862F));
		osso(p, "tentaculo_esq8", "tentaculo_esq8_r3", CubeListBuilder.create().texOffs(54, 0).addBox(-3.5F, 0.0F, -10.0F, 7.0F, 1.0F, 20.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(0.1266F, 0.6811F, -7.9417F, 2.9807F, 0.0697F, 1.0311F));
		osso(p, "tentaculo_esq8", "tentaculo_esq8_r4", CubeListBuilder.create().texOffs(48, 63).addBox(-2.5F, 0.0F, -9.5F, 5.0F, 1.0F, 19.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(2.1273F, 1.4937F, -7.8179F, -3.0953F, -0.1937F, -0.6878F));
		osso(p, "tentaculo_esq8", "tentaculo_esq8_r5", CubeListBuilder.create().texOffs(760, 42).addBox(-3.5F, 0.0F, -9.5F, 7.0F, 1.0F, 19.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(2.7827F, -1.5012F, -7.2672F, -2.9784F, -0.133F, -1.7354F));
		osso(p, "tentaculo_esq8", "tentaculo_esq9", CubeListBuilder.create(), PartPose.offset(2.3104F, -2.7535F, -16.5F));
		osso(p, "tentaculo_esq9", "tentaculo_esq9_r1", CubeListBuilder.create().texOffs(0, 21).addBox(-2.5F, 0.0F, -10.0F, 5.0F, 1.0F, 20.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(2.4992F, -4.626F, -7.0145F, -2.8854F, 0.1623F, -2.6342F));
		osso(p, "tentaculo_esq9", "tentaculo_esq9_r2", CubeListBuilder.create().texOffs(324, 0).addBox(-3.0F, 0.0F, -10.0F, 6.0F, 1.0F, 20.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(1.0145F, -3.1307F, -7.6581F, 2.8407F, 0.1928F, 1.7145F));
		osso(p, "tentaculo_esq9", "tentaculo_esq9_r3", CubeListBuilder.create().texOffs(376, 0).addBox(-3.0F, 0.0F, -10.0F, 6.0F, 1.0F, 20.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(1.6855F, 0.9973F, -8.1237F, 2.7755F, 0.019F, 1.1105F));
		osso(p, "tentaculo_esq9", "tentaculo_esq9_r4", CubeListBuilder.create().texOffs(50, 21).addBox(-2.5F, 0.0F, -10.0F, 5.0F, 1.0F, 20.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(3.5849F, 2.0532F, -7.7679F, -3.0628F, -0.2964F, -0.7889F));
		osso(p, "tentaculo_esq9", "tentaculo_esq9_r5", CubeListBuilder.create().texOffs(108, 0).addBox(-3.5F, 0.0F, -10.0F, 7.0F, 1.0F, 20.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(4.0878F, -1.4221F, -7.0824F, -2.8235F, -0.1109F, -1.7319F));
		osso(p, "tentaculo_esq9", "tentaculo_esq10", CubeListBuilder.create(), PartPose.offset(5.4894F, -2.689F, -16.5F));
		osso(p, "tentaculo_esq10", "tentaculo_esq10_r1", CubeListBuilder.create().texOffs(878, 21).addBox(-2.0F, 0.0F, -10.0F, 4.0F, 1.0F, 20.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(2.3174F, -2.7218F, -7.2957F, -3.0088F, 0.2117F, -2.6585F));
		osso(p, "tentaculo_esq10", "tentaculo_esq10_r2", CubeListBuilder.create().texOffs(428, 0).addBox(-3.0F, 0.0F, -10.0F, 6.0F, 1.0F, 20.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(1.5066F, -1.9597F, -7.666F, 2.7977F, 0.1944F, 1.7372F));
		osso(p, "tentaculo_esq10", "tentaculo_esq10_r3", CubeListBuilder.create().texOffs(480, 0).addBox(-3.0F, 0.0F, -10.0F, 6.0F, 1.0F, 20.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(1.8376F, 0.1353F, -7.8662F, 2.7444F, -0.0156F, 1.0973F));
		osso(p, "tentaculo_esq10", "tentaculo_esq10_r4", CubeListBuilder.create().texOffs(926, 21).addBox(-2.0F, 0.0F, -10.0F, 4.0F, 1.0F, 20.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(2.8529F, 0.6679F, -7.6198F, 3.1309F, -0.3212F, -0.7545F));
		osso(p, "tentaculo_esq10", "tentaculo_esq10_r5", CubeListBuilder.create().texOffs(532, 0).addBox(-3.0F, 0.0F, -10.0F, 6.0F, 1.0F, 20.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(3.1495F, -1.0979F, -7.2672F, -2.8828F, -0.0942F, -1.7275F));
		osso(p, "tentaculos", "tentaculo_dir1", CubeListBuilder.create(), PartPose.offset(5.0F, 3.0F, 0.0F));
		osso(p, "tentaculo_dir1", "tentaculo_dir1_r1", CubeListBuilder.create().texOffs(100, 21).addBox(-2.5F, 0.0F, -10.0F, 5.0F, 1.0F, 20.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(3.2218F, 3.1148F, -8.3882F, 3.0367F, -0.4426F, 0.5157F));
		osso(p, "tentaculo_dir1", "tentaculo_dir1_r2", CubeListBuilder.create().texOffs(974, 21).addBox(-2.0F, 0.0F, -10.0F, 4.0F, 1.0F, 20.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(5.3358F, 2.7438F, -7.4859F, -2.7211F, -0.2F, -0.8002F));
		osso(p, "tentaculo_dir1", "tentaculo_dir1_r3", CubeListBuilder.create().texOffs(0, 42).addBox(-2.0F, 0.0F, -10.0F, 4.0F, 1.0F, 20.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(5.7947F, 0.4645F, -7.6396F, -2.7928F, 0.3103F, -1.9629F));
		osso(p, "tentaculo_dir1", "tentaculo_dir1_r4", CubeListBuilder.create().texOffs(150, 21).addBox(-2.5F, 0.0F, -10.0F, 5.0F, 1.0F, 20.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(3.9643F, -0.5731F, -8.6368F, 2.906F, 0.398F, 2.9679F));
		osso(p, "tentaculo_dir1", "tentaculo_dir1_r5", CubeListBuilder.create().texOffs(696, 63).addBox(-2.0F, 0.0F, -9.5F, 4.0F, 1.0F, 19.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(2.3741F, 1.0648F, -9.0995F, 2.646F, -0.066F, 1.7695F));
		osso(p, "tentaculo_dir1", "tentaculo_dir2", CubeListBuilder.create(), PartPose.offset(8.2763F, 2.7259F, -16.5F));
	}

	private static void parte18(Map<String, PartDefinition> p) {
		osso(p, "tentaculo_dir2", "tentaculo_dir2_r1", CubeListBuilder.create().texOffs(48, 42).addBox(-2.0F, 0.0F, -10.0F, 4.0F, 1.0F, 20.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(1.4085F, 2.5809F, -7.6112F, 3.107F, -0.3205F, 0.51F));
		osso(p, "tentaculo_dir2", "tentaculo_dir2_r2", CubeListBuilder.create().texOffs(96, 42).addBox(-2.0F, 0.0F, -10.0F, 4.0F, 1.0F, 20.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(3.3612F, 2.2874F, -7.0538F, -2.8406F, -0.1246F, -0.7735F));
		osso(p, "tentaculo_dir2", "tentaculo_dir2_r3", CubeListBuilder.create().texOffs(144, 42).addBox(-2.0F, 0.0F, -10.0F, 4.0F, 1.0F, 20.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(3.7707F, 0.2742F, -7.1978F, -2.9266F, 0.2398F, -1.9814F));
		osso(p, "tentaculo_dir2", "tentaculo_dir2_r4", CubeListBuilder.create().texOffs(192, 42).addBox(-2.0F, 0.0F, -10.0F, 4.0F, 1.0F, 20.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(2.071F, -0.6766F, -7.8442F, 2.9599F, 0.2751F, 2.9924F));
		osso(p, "tentaculo_dir2", "tentaculo_dir2_r5", CubeListBuilder.create().texOffs(742, 63).addBox(-2.0F, 0.0F, -9.5F, 4.0F, 1.0F, 19.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(0.611F, 0.7491F, -8.0997F, 2.8134F, -0.07F, 1.7714F));
		osso(p, "tentaculo_dir2", "tentaculo_dir3", CubeListBuilder.create(), PartPose.offset(5.045F, 2.2956F, -16.5F));
		osso(p, "tentaculo_dir3", "tentaculo_dir3_r1", CubeListBuilder.create().texOffs(788, 63).addBox(-2.0F, 0.0F, -9.5F, 4.0F, 1.0F, 19.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-0.0478F, 2.095F, -7.5165F, -3.1187F, -0.1741F, 0.5066F));
		osso(p, "tentaculo_dir3", "tentaculo_dir3_r2", CubeListBuilder.create().texOffs(834, 63).addBox(-2.0F, 0.0F, -9.5F, 4.0F, 1.0F, 19.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(1.8351F, 1.8495F, -7.2505F, -2.9964F, -0.0513F, -0.7547F));
		osso(p, "tentaculo_dir3", "tentaculo_dir3_r3", CubeListBuilder.create().texOffs(582, 83).addBox(-1.5F, 0.0F, -9.5F, 3.0F, 1.0F, 19.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(2.2114F, -0.0297F, -7.3573F, -3.0761F, 0.1419F, -1.9984F));
		osso(p, "tentaculo_dir3", "tentaculo_dir3_r4", CubeListBuilder.create().texOffs(880, 63).addBox(-2.0F, 0.0F, -9.5F, 4.0F, 1.0F, 19.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(0.5611F, -0.9455F, -7.6892F, 3.0335F, 0.1392F, 3.0119F));
		osso(p, "tentaculo_dir3", "tentaculo_dir3_r5", CubeListBuilder.create().texOffs(926, 63).addBox(-2.0F, 0.0F, -9.5F, 4.0F, 1.0F, 19.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-0.8352F, 0.3676F, -7.7876F, 3.0087F, -0.0557F, 1.7685F));
		osso(p, "tentaculo_dir3", "tentaculo_dir4", CubeListBuilder.create(), PartPose.offset(1.7923F, 1.5028F, -16.5F));
		osso(p, "tentaculo_dir4", "tentaculo_dir4_r1", CubeListBuilder.create().texOffs(972, 63).addBox(-2.0F, 0.0F, -9.5F, 4.0F, 1.0F, 19.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-0.0958F, 1.5513F, -7.5593F, 3.124F, -0.1211F, 0.5068F));
		osso(p, "tentaculo_dir4", "tentaculo_dir4_r2", CubeListBuilder.create().texOffs(0, 83).addBox(-2.0F, 0.0F, -9.5F, 4.0F, 1.0F, 19.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(1.7023F, 1.3236F, -7.3433F, -3.0601F, -0.0707F, -0.7557F));
		osso(p, "tentaculo_dir4", "tentaculo_dir4_r3", CubeListBuilder.create().texOffs(626, 83).addBox(-1.5F, 0.0F, -9.5F, 3.0F, 1.0F, 19.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(2.0474F, -0.4683F, -7.3507F, -3.0766F, 0.0772F, -2.0053F));
		osso(p, "tentaculo_dir4", "tentaculo_dir4_r4", CubeListBuilder.create().texOffs(46, 83).addBox(-2.0F, 0.0F, -9.5F, 4.0F, 1.0F, 19.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(0.4625F, -1.348F, -7.5712F, 3.0978F, 0.1186F, 3.0156F));
		osso(p, "tentaculo_dir4", "tentaculo_dir4_r5", CubeListBuilder.create().texOffs(670, 83).addBox(-1.5F, 0.0F, -9.5F, 3.0F, 1.0F, 19.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-0.862F, -0.0999F, -7.7001F, 3.047F, -0.004F, 1.761F));
		osso(p, "tentaculo_dir4", "tentaculo_dir5", CubeListBuilder.create(), PartPose.offset(1.4481F, 0.4727F, -16.5F));
		osso(p, "tentaculo_dir5", "tentaculo_dir5_r1", CubeListBuilder.create().texOffs(714, 83).addBox(-1.5F, 0.0F, -9.5F, 3.0F, 1.0F, 19.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(0.9278F, 1.0102F, -7.6972F, 3.0142F, -0.1528F, 0.5125F));
		osso(p, "tentaculo_dir5", "tentaculo_dir5_r2", CubeListBuilder.create().texOffs(758, 83).addBox(-1.5F, 0.0F, -9.5F, 3.0F, 1.0F, 19.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(2.6574F, 0.7939F, -7.3476F, -3.024F, -0.1667F, -0.7638F));
		osso(p, "tentaculo_dir5", "tentaculo_dir5_r3", CubeListBuilder.create().texOffs(802, 83).addBox(-1.5F, 0.0F, -9.5F, 3.0F, 1.0F, 19.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(2.9759F, -0.9512F, -7.2201F, -2.9396F, 0.0498F, -2.0066F));
		osso(p, "tentaculo_dir5", "tentaculo_dir5_r4", CubeListBuilder.create().texOffs(846, 83).addBox(-1.5F, 0.0F, -9.5F, 3.0F, 1.0F, 19.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(1.4432F, -1.8135F, -7.4908F, -3.1297F, 0.1979F, 3.0172F));
		osso(p, "tentaculo_dir5", "tentaculo_dir5_r5", CubeListBuilder.create().texOffs(890, 83).addBox(-1.5F, 0.0F, -9.5F, 3.0F, 1.0F, 19.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(0.1774F, -0.6013F, -7.7857F, 2.9502F, 0.0718F, 1.7513F));
		osso(p, "tentaculo_dir5", "tentaculo_dir6", CubeListBuilder.create(), PartPose.offset(3.4949F, -0.6319F, -16.5F));
		osso(p, "tentaculo_dir6", "tentaculo_dir6_r1", CubeListBuilder.create().texOffs(240, 42).addBox(-2.0F, 0.0F, -10.0F, 4.0F, 1.0F, 20.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(1.4225F, 0.5488F, -7.8051F, 2.9322F, -0.1488F, 0.5111F));
		osso(p, "tentaculo_dir6", "tentaculo_dir6_r2", CubeListBuilder.create().texOffs(288, 42).addBox(-2.0F, 0.0F, -10.0F, 4.0F, 1.0F, 20.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(3.1414F, 0.3349F, -7.3968F, -3.022F, -0.2248F, -0.7691F));
		osso(p, "tentaculo_dir6", "tentaculo_dir6_r3", CubeListBuilder.create().texOffs(668, 42).addBox(-1.5F, 0.0F, -10.0F, 3.0F, 1.0F, 20.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(3.4397F, -1.4037F, -7.163F, -2.857F, 0.0105F, -2.0148F));
		osso(p, "tentaculo_dir6", "tentaculo_dir6_r4", CubeListBuilder.create().texOffs(336, 42).addBox(-2.0F, 0.0F, -10.0F, 4.0F, 1.0F, 20.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(1.9051F, -2.2644F, -7.4269F, -3.0795F, 0.2315F, 3.0178F));
		osso(p, "tentaculo_dir6", "tentaculo_dir6_r5", CubeListBuilder.create().texOffs(714, 42).addBox(-1.5F, 0.0F, -10.0F, 3.0F, 1.0F, 20.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(0.6583F, -1.0577F, -7.8237F, 2.8968F, 0.1317F, 1.7407F));
		osso(p, "tentaculo_dir6", "tentaculo_dir7", CubeListBuilder.create(), PartPose.offset(4.5827F, -1.6368F, -16.5F));
		osso(p, "tentaculo_dir7", "tentaculo_dir7_r1", CubeListBuilder.create().texOffs(92, 83).addBox(-2.0F, 0.0F, -9.5F, 4.0F, 1.0F, 19.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(0.2278F, 0.4801F, -7.8144F, 2.9796F, -0.0131F, 0.5329F));
		osso(p, "tentaculo_dir7", "tentaculo_dir7_r2", CubeListBuilder.create().texOffs(384, 42).addBox(-2.0F, 0.0F, -10.0F, 4.0F, 1.0F, 20.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(2.0315F, 0.1458F, -7.5919F, -3.1166F, -0.1674F, -0.8398F));
		osso(p, "tentaculo_dir7", "tentaculo_dir7_r3", CubeListBuilder.create().texOffs(432, 42).addBox(-2.0F, 0.0F, -10.0F, 4.0F, 1.0F, 20.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(2.3747F, -1.9141F, -7.271F, -2.9438F, -0.0911F, -1.9653F));
		osso(p, "tentaculo_dir7", "tentaculo_dir7_r4", CubeListBuilder.create().texOffs(138, 83).addBox(-2.0F, 0.0F, -9.5F, 4.0F, 1.0F, 19.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(0.7831F, -2.8528F, -7.2953F, -2.9985F, 0.1207F, 2.9583F));
		osso(p, "tentaculo_dir7", "tentaculo_dir7_r5", CubeListBuilder.create().texOffs(184, 83).addBox(-2.0F, 0.0F, -9.5F, 4.0F, 1.0F, 19.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-0.5437F, -1.3731F, -7.6311F, 3.0332F, 0.1524F, 1.7359F));
		osso(p, "tentaculo_dir7", "tentaculo_dir8", CubeListBuilder.create(), PartPose.offset(2.2514F, -2.3833F, -16.5F));
		osso(p, "tentaculo_dir8", "tentaculo_dir8_r1", CubeListBuilder.create().texOffs(96, 63).addBox(-2.5F, 0.0F, -9.5F, 5.0F, 1.0F, 19.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-2.1273F, 1.4937F, -7.8179F, -3.0953F, 0.1937F, 0.6878F));
		osso(p, "tentaculo_dir8", "tentaculo_dir8_r2", CubeListBuilder.create().texOffs(162, 0).addBox(-3.5F, 0.0F, -10.0F, 7.0F, 1.0F, 20.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-0.1266F, 0.6811F, -7.9417F, 2.9807F, -0.0697F, -1.0311F));
		osso(p, "tentaculo_dir8", "tentaculo_dir8_r3", CubeListBuilder.create().texOffs(216, 0).addBox(-3.5F, 0.0F, -10.0F, 7.0F, 1.0F, 20.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(0.4544F, -2.8159F, -7.4673F, 3.0852F, -0.1778F, -1.7862F));
		osso(p, "tentaculo_dir8", "tentaculo_dir8_r4", CubeListBuilder.create().texOffs(200, 21).addBox(-2.5F, 0.0F, -10.0F, 5.0F, 1.0F, 20.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-1.1871F, -4.1647F, -7.0505F, -2.8516F, -0.0572F, 2.7558F));
	}

	private static void parte19(Map<String, PartDefinition> p) {
		osso(p, "tentaculo_dir8", "tentaculo_dir8_r5", CubeListBuilder.create().texOffs(812, 42).addBox(-3.5F, 0.0F, -9.5F, 7.0F, 1.0F, 19.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-2.7827F, -1.5012F, -7.2672F, -2.9784F, 0.133F, 1.7354F));
		osso(p, "tentaculo_dir8", "tentaculo_dir9", CubeListBuilder.create(), PartPose.offset(-2.3104F, -2.7535F, -16.5F));
		osso(p, "tentaculo_dir9", "tentaculo_dir9_r1", CubeListBuilder.create().texOffs(250, 21).addBox(-2.5F, 0.0F, -10.0F, 5.0F, 1.0F, 20.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-3.5849F, 2.0532F, -7.7679F, -3.0628F, 0.2964F, 0.7889F));
		osso(p, "tentaculo_dir9", "tentaculo_dir9_r2", CubeListBuilder.create().texOffs(584, 0).addBox(-3.0F, 0.0F, -10.0F, 6.0F, 1.0F, 20.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-1.6855F, 0.9973F, -8.1237F, 2.7755F, -0.019F, -1.1105F));
		osso(p, "tentaculo_dir9", "tentaculo_dir9_r3", CubeListBuilder.create().texOffs(636, 0).addBox(-3.0F, 0.0F, -10.0F, 6.0F, 1.0F, 20.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-1.0145F, -3.1307F, -7.6581F, 2.8407F, -0.1928F, -1.7145F));
		osso(p, "tentaculo_dir9", "tentaculo_dir9_r4", CubeListBuilder.create().texOffs(300, 21).addBox(-2.5F, 0.0F, -10.0F, 5.0F, 1.0F, 20.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-2.4992F, -4.626F, -7.0145F, -2.8854F, -0.1623F, 2.6342F));
		osso(p, "tentaculo_dir9", "tentaculo_dir9_r5", CubeListBuilder.create().texOffs(270, 0).addBox(-3.5F, 0.0F, -10.0F, 7.0F, 1.0F, 20.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-4.0878F, -1.4221F, -7.0824F, -2.8235F, 0.1109F, 1.7319F));
		osso(p, "tentaculo_dir9", "tentaculo_dir10", CubeListBuilder.create(), PartPose.offset(-5.4894F, -2.689F, -16.5F));
		osso(p, "tentaculo_dir10", "tentaculo_dir10_r1", CubeListBuilder.create().texOffs(480, 42).addBox(-2.0F, 0.0F, -10.0F, 4.0F, 1.0F, 20.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-2.8529F, 0.6679F, -7.6198F, 3.1309F, 0.3212F, 0.7545F));
		osso(p, "tentaculo_dir10", "tentaculo_dir10_r2", CubeListBuilder.create().texOffs(688, 0).addBox(-3.0F, 0.0F, -10.0F, 6.0F, 1.0F, 20.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-1.8376F, 0.1353F, -7.8662F, 2.7444F, 0.0156F, -1.0973F));
		osso(p, "tentaculo_dir10", "tentaculo_dir10_r3", CubeListBuilder.create().texOffs(740, 0).addBox(-3.0F, 0.0F, -10.0F, 6.0F, 1.0F, 20.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-1.5066F, -1.9597F, -7.666F, 2.7977F, -0.1944F, -1.7372F));
		osso(p, "tentaculo_dir10", "tentaculo_dir10_r4", CubeListBuilder.create().texOffs(528, 42).addBox(-2.0F, 0.0F, -10.0F, 4.0F, 1.0F, 20.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-2.3174F, -2.7218F, -7.2957F, -3.0088F, -0.2117F, 2.6585F));
		osso(p, "tentaculo_dir10", "tentaculo_dir10_r5", CubeListBuilder.create().texOffs(792, 0).addBox(-3.0F, 0.0F, -10.0F, 6.0F, 1.0F, 20.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-3.1495F, -1.0979F, -7.2672F, -2.8828F, 0.0942F, 1.7275F));
		osso(p, "lula", "manto", CubeListBuilder.create(), PartPose.offset(0.0F, 0.0F, -10.0F));
		osso(p, "manto", "manto_r1", CubeListBuilder.create().texOffs(420, 411).addBox(-4.5F, 0.0F, -5.5F, 9.0F, 1.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-18.552F, -3.8956F, -7.0F, 0.1003F, 0.0F, -1.3276F));
		osso(p, "manto", "manto_r2", CubeListBuilder.create().texOffs(460, 411).addBox(-4.5F, 0.0F, -5.5F, 9.0F, 1.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-14.8776F, -10.9153F, -7.0F, 0.0974F, 0.0F, -0.8566F));
		osso(p, "manto", "manto_r3", CubeListBuilder.create().texOffs(168, 411).addBox(-5.0F, 0.0F, -5.5F, 10.0F, 1.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-8.2564F, -15.7731F, -7.0F, 0.0941F, 0.0F, -0.4171F));
		osso(p, "manto", "manto_r4", CubeListBuilder.create().texOffs(210, 411).addBox(-5.0F, 0.0F, -5.5F, 10.0F, 1.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -17.5068F, -7.0F, 0.0927F, 0.0F, 0.0F));
		osso(p, "manto", "manto_r5", CubeListBuilder.create().texOffs(252, 411).addBox(-5.0F, 0.0F, -5.5F, 10.0F, 1.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(8.2564F, -15.7731F, -7.0F, 0.0941F, 0.0F, 0.4171F));
		osso(p, "manto", "manto_r6", CubeListBuilder.create().texOffs(500, 411).addBox(-4.5F, 0.0F, -5.5F, 9.0F, 1.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(14.8776F, -10.9153F, -7.0F, 0.0974F, 0.0F, 0.8566F));
		osso(p, "manto", "manto_r7", CubeListBuilder.create().texOffs(540, 411).addBox(-4.5F, 0.0F, -5.5F, 9.0F, 1.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(18.552F, -3.8956F, -7.0F, 0.1003F, 0.0F, 1.3276F));
		osso(p, "manto", "manto_r8", CubeListBuilder.create().texOffs(580, 411).addBox(-4.5F, 0.0F, -5.5F, 9.0F, 1.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(18.552F, 3.8956F, -7.0F, 0.1003F, 0.0F, 1.814F));
		osso(p, "manto", "manto_r9", CubeListBuilder.create().texOffs(620, 411).addBox(-4.5F, 0.0F, -5.5F, 9.0F, 1.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(14.8776F, 10.9153F, -7.0F, 0.0974F, 0.0F, 2.285F));
		osso(p, "manto", "manto_r10", CubeListBuilder.create().texOffs(294, 411).addBox(-5.0F, 0.0F, -5.5F, 10.0F, 1.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(8.2564F, 15.7731F, -7.0F, 0.0941F, 0.0F, 2.7245F));
		osso(p, "manto", "manto_r11", CubeListBuilder.create().texOffs(336, 411).addBox(-5.0F, 0.0F, -5.5F, 10.0F, 1.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 17.5068F, -7.0F, 0.0927F, 0.0F, 3.1416F));
		osso(p, "manto", "manto_r12", CubeListBuilder.create().texOffs(378, 411).addBox(-5.0F, 0.0F, -5.5F, 10.0F, 1.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-8.2564F, 15.7731F, -7.0F, 0.0941F, 0.0F, -2.7245F));
		osso(p, "manto", "manto_r13", CubeListBuilder.create().texOffs(660, 411).addBox(-4.5F, 0.0F, -5.5F, 9.0F, 1.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-14.8776F, 10.9153F, -7.0F, 0.0974F, 0.0F, -2.285F));
		osso(p, "manto", "manto_r14", CubeListBuilder.create().texOffs(700, 411).addBox(-4.5F, 0.0F, -5.5F, 9.0F, 1.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-18.552F, 3.8956F, -7.0F, 0.1003F, 0.0F, -1.814F));
		osso(p, "manto", "manto_r15", CubeListBuilder.create().texOffs(288, 370).addBox(-5.0F, 0.0F, -6.5F, 10.0F, 1.0F, 13.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-20.1196F, -4.2248F, 4.0F, 0.1809F, 0.0F, -1.3276F));
		osso(p, "manto", "manto_r16", CubeListBuilder.create().texOffs(810, 355).addBox(-5.5F, 0.0F, -6.5F, 11.0F, 1.0F, 13.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-16.1346F, -11.8376F, 4.0F, 0.1757F, 0.0F, -0.8566F));
		osso(p, "manto", "manto_r17", CubeListBuilder.create().texOffs(858, 355).addBox(-5.5F, 0.0F, -6.5F, 11.0F, 1.0F, 13.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-8.9541F, -17.1058F, 4.0F, 0.1699F, 0.0F, -0.4171F));
		osso(p, "manto", "manto_r18", CubeListBuilder.create().texOffs(906, 355).addBox(-5.5F, 0.0F, -6.5F, 11.0F, 1.0F, 13.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -18.986F, 4.0F, 0.1674F, 0.0F, 0.0F));
		osso(p, "manto", "manto_r19", CubeListBuilder.create().texOffs(954, 355).addBox(-5.5F, 0.0F, -6.5F, 11.0F, 1.0F, 13.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(8.9541F, -17.1058F, 4.0F, 0.1699F, 0.0F, 0.4171F));
		osso(p, "manto", "manto_r20", CubeListBuilder.create().texOffs(0, 370).addBox(-5.5F, 0.0F, -6.5F, 11.0F, 1.0F, 13.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(16.1346F, -11.8376F, 4.0F, 0.1757F, 0.0F, 0.8566F));
		osso(p, "manto", "manto_r21", CubeListBuilder.create().texOffs(334, 370).addBox(-5.0F, 0.0F, -6.5F, 10.0F, 1.0F, 13.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(20.1196F, -4.2248F, 4.0F, 0.1809F, 0.0F, 1.3276F));
		osso(p, "manto", "manto_r22", CubeListBuilder.create().texOffs(380, 370).addBox(-5.0F, 0.0F, -6.5F, 10.0F, 1.0F, 13.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(20.1196F, 4.2248F, 4.0F, 0.1809F, 0.0F, 1.814F));
		osso(p, "manto", "manto_r23", CubeListBuilder.create().texOffs(48, 370).addBox(-5.5F, 0.0F, -6.5F, 11.0F, 1.0F, 13.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(16.1346F, 11.8376F, 4.0F, 0.1757F, 0.0F, 2.285F));
		osso(p, "manto", "manto_r24", CubeListBuilder.create().texOffs(96, 370).addBox(-5.5F, 0.0F, -6.5F, 11.0F, 1.0F, 13.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(8.9541F, 17.1058F, 4.0F, 0.1699F, 0.0F, 2.7245F));
		osso(p, "manto", "manto_r25", CubeListBuilder.create().texOffs(144, 370).addBox(-5.5F, 0.0F, -6.5F, 11.0F, 1.0F, 13.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 18.986F, 4.0F, 0.1674F, 0.0F, 3.1416F));
		osso(p, "manto", "manto_r26", CubeListBuilder.create().texOffs(192, 370).addBox(-5.5F, 0.0F, -6.5F, 11.0F, 1.0F, 13.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-8.9541F, 17.1058F, 4.0F, 0.1699F, 0.0F, -2.7245F));
	}

	private static void parte20(Map<String, PartDefinition> p) {
		osso(p, "manto", "manto_r27", CubeListBuilder.create().texOffs(240, 370).addBox(-5.5F, 0.0F, -6.5F, 11.0F, 1.0F, 13.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-16.1346F, 11.8376F, 4.0F, 0.1757F, 0.0F, -2.285F));
		osso(p, "manto", "manto_r28", CubeListBuilder.create().texOffs(426, 370).addBox(-5.0F, 0.0F, -6.5F, 10.0F, 1.0F, 13.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-20.1196F, 4.2248F, 4.0F, 0.1809F, 0.0F, -1.814F));
		osso(p, "manto", "manto_r29", CubeListBuilder.create().texOffs(780, 228).addBox(-5.0F, 0.0F, -7.5F, 10.0F, 1.0F, 15.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-21.4005F, -4.4938F, 17.0F, 0.0301F, 0.0F, -1.3276F));
		osso(p, "manto", "manto_r30", CubeListBuilder.create().texOffs(748, 211).addBox(-5.5F, 0.0F, -7.5F, 11.0F, 1.0F, 15.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-17.1619F, -12.5912F, 17.0F, 0.0292F, 0.0F, -0.8566F));
		osso(p, "manto", "manto_r31", CubeListBuilder.create().texOffs(800, 211).addBox(-5.5F, 0.0F, -7.5F, 11.0F, 1.0F, 15.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-9.5241F, -18.1949F, 17.0F, 0.0282F, 0.0F, -0.4171F));
		osso(p, "manto", "manto_r32", CubeListBuilder.create().texOffs(852, 211).addBox(-5.5F, 0.0F, -7.5F, 11.0F, 1.0F, 15.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -20.1948F, 17.0F, 0.0278F, 0.0F, 0.0F));
		osso(p, "manto", "manto_r33", CubeListBuilder.create().texOffs(904, 211).addBox(-5.5F, 0.0F, -7.5F, 11.0F, 1.0F, 15.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(9.5241F, -18.1949F, 17.0F, 0.0282F, 0.0F, 0.4171F));
		osso(p, "manto", "manto_r34", CubeListBuilder.create().texOffs(956, 211).addBox(-5.5F, 0.0F, -7.5F, 11.0F, 1.0F, 15.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(17.1619F, -12.5912F, 17.0F, 0.0292F, 0.0F, 0.8566F));
		osso(p, "manto", "manto_r35", CubeListBuilder.create().texOffs(830, 228).addBox(-5.0F, 0.0F, -7.5F, 10.0F, 1.0F, 15.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(21.4005F, -4.4938F, 17.0F, 0.0301F, 0.0F, 1.3276F));
		osso(p, "manto", "manto_r36", CubeListBuilder.create().texOffs(880, 228).addBox(-5.0F, 0.0F, -7.5F, 10.0F, 1.0F, 15.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(21.4005F, 4.4938F, 17.0F, 0.0301F, 0.0F, 1.814F));
		osso(p, "manto", "manto_r37", CubeListBuilder.create().texOffs(0, 228).addBox(-5.5F, 0.0F, -7.5F, 11.0F, 1.0F, 15.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(17.1619F, 12.5912F, 17.0F, 0.0292F, 0.0F, 2.285F));
		osso(p, "manto", "manto_r38", CubeListBuilder.create().texOffs(52, 228).addBox(-5.5F, 0.0F, -7.5F, 11.0F, 1.0F, 15.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(9.5241F, 18.1949F, 17.0F, 0.0282F, 0.0F, 2.7245F));
		osso(p, "manto", "manto_r39", CubeListBuilder.create().texOffs(104, 228).addBox(-5.5F, 0.0F, -7.5F, 11.0F, 1.0F, 15.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 20.1948F, 17.0F, 0.0278F, 0.0F, 3.1416F));
		osso(p, "manto", "manto_r40", CubeListBuilder.create().texOffs(156, 228).addBox(-5.5F, 0.0F, -7.5F, 11.0F, 1.0F, 15.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-9.5241F, 18.1949F, 17.0F, 0.0282F, 0.0F, -2.7245F));
		osso(p, "manto", "manto_r41", CubeListBuilder.create().texOffs(208, 228).addBox(-5.5F, 0.0F, -7.5F, 11.0F, 1.0F, 15.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-17.1619F, 12.5912F, 17.0F, 0.0292F, 0.0F, -2.285F));
		osso(p, "manto", "manto_r42", CubeListBuilder.create().texOffs(930, 228).addBox(-5.0F, 0.0F, -7.5F, 10.0F, 1.0F, 15.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-21.4005F, 4.4938F, 17.0F, 0.0301F, 0.0F, -1.814F));
		osso(p, "manto", "manto_r43", CubeListBuilder.create().texOffs(0, 244).addBox(-5.0F, 0.0F, -7.5F, 10.0F, 1.0F, 15.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-20.7085F, -4.3484F, 31.0F, -0.1303F, 0.0F, -1.3276F));
		osso(p, "manto", "manto_r44", CubeListBuilder.create().texOffs(260, 228).addBox(-5.5F, 0.0F, -7.5F, 11.0F, 1.0F, 15.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-16.6069F, -12.1841F, 31.0F, -0.1265F, 0.0F, -0.8566F));
		osso(p, "manto", "manto_r45", CubeListBuilder.create().texOffs(312, 228).addBox(-5.5F, 0.0F, -7.5F, 11.0F, 1.0F, 15.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-9.2161F, -17.6065F, 31.0F, -0.1223F, 0.0F, -0.4171F));
		osso(p, "manto", "manto_r46", CubeListBuilder.create().texOffs(364, 228).addBox(-5.5F, 0.0F, -7.5F, 11.0F, 1.0F, 15.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -19.5418F, 31.0F, -0.1205F, 0.0F, 0.0F));
		osso(p, "manto", "manto_r47", CubeListBuilder.create().texOffs(416, 228).addBox(-5.5F, 0.0F, -7.5F, 11.0F, 1.0F, 15.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(9.2161F, -17.6065F, 31.0F, -0.1223F, 0.0F, 0.4171F));
		osso(p, "manto", "manto_r48", CubeListBuilder.create().texOffs(468, 228).addBox(-5.5F, 0.0F, -7.5F, 11.0F, 1.0F, 15.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(16.6069F, -12.1841F, 31.0F, -0.1265F, 0.0F, 0.8566F));
		osso(p, "manto", "manto_r49", CubeListBuilder.create().texOffs(50, 244).addBox(-5.0F, 0.0F, -7.5F, 10.0F, 1.0F, 15.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(20.7085F, -4.3484F, 31.0F, -0.1303F, 0.0F, 1.3276F));
		osso(p, "manto", "manto_r50", CubeListBuilder.create().texOffs(100, 244).addBox(-5.0F, 0.0F, -7.5F, 10.0F, 1.0F, 15.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(20.7085F, 4.3484F, 31.0F, -0.1303F, 0.0F, 1.814F));
		osso(p, "manto", "manto_r51", CubeListBuilder.create().texOffs(520, 228).addBox(-5.5F, 0.0F, -7.5F, 11.0F, 1.0F, 15.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(16.6069F, 12.1841F, 31.0F, -0.1265F, 0.0F, 2.285F));
		osso(p, "manto", "manto_r52", CubeListBuilder.create().texOffs(572, 228).addBox(-5.5F, 0.0F, -7.5F, 11.0F, 1.0F, 15.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(9.2161F, 17.6065F, 31.0F, -0.1223F, 0.0F, 2.7245F));
		osso(p, "manto", "manto_r53", CubeListBuilder.create().texOffs(624, 228).addBox(-5.5F, 0.0F, -7.5F, 11.0F, 1.0F, 15.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 19.5418F, 31.0F, -0.1205F, 0.0F, 3.1416F));
		osso(p, "manto", "manto_r54", CubeListBuilder.create().texOffs(676, 228).addBox(-5.5F, 0.0F, -7.5F, 11.0F, 1.0F, 15.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-9.2161F, 17.6065F, 31.0F, -0.1223F, 0.0F, -2.7245F));
		osso(p, "manto", "manto_r55", CubeListBuilder.create().texOffs(728, 228).addBox(-5.5F, 0.0F, -7.5F, 11.0F, 1.0F, 15.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-16.6069F, 12.1841F, 31.0F, -0.1265F, 0.0F, -2.285F));
		osso(p, "manto", "manto_r56", CubeListBuilder.create().texOffs(150, 244).addBox(-5.0F, 0.0F, -7.5F, 10.0F, 1.0F, 15.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-20.7085F, 4.3484F, 31.0F, -0.1303F, 0.0F, -1.814F));
		osso(p, "manto", "manto_r57", CubeListBuilder.create().texOffs(200, 244).addBox(-5.0F, 0.0F, -7.5F, 10.0F, 1.0F, 15.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-18.9935F, -3.9883F, 45.0F, -0.1186F, 0.0F, -1.3276F));
		osso(p, "manto", "manto_r58", CubeListBuilder.create().texOffs(250, 244).addBox(-5.0F, 0.0F, -7.5F, 10.0F, 1.0F, 15.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-15.2316F, -11.175F, 45.0F, -0.1152F, 0.0F, -0.8566F));
		osso(p, "manto", "manto_r59", CubeListBuilder.create().texOffs(300, 244).addBox(-5.0F, 0.0F, -7.5F, 10.0F, 1.0F, 15.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-8.4529F, -16.1484F, 45.0F, -0.1113F, 0.0F, -0.4171F));
		osso(p, "manto", "manto_r60", CubeListBuilder.create().texOffs(350, 244).addBox(-5.0F, 0.0F, -7.5F, 10.0F, 1.0F, 15.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -17.9234F, 45.0F, -0.1097F, 0.0F, 0.0F));
		osso(p, "manto", "manto_r61", CubeListBuilder.create().texOffs(400, 244).addBox(-5.0F, 0.0F, -7.5F, 10.0F, 1.0F, 15.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(8.4529F, -16.1484F, 45.0F, -0.1113F, 0.0F, 0.4171F));
		osso(p, "manto", "manto_r62", CubeListBuilder.create().texOffs(450, 244).addBox(-5.0F, 0.0F, -7.5F, 10.0F, 1.0F, 15.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(15.2316F, -11.175F, 45.0F, -0.1152F, 0.0F, 0.8566F));
		osso(p, "manto", "manto_r63", CubeListBuilder.create().texOffs(500, 244).addBox(-5.0F, 0.0F, -7.5F, 10.0F, 1.0F, 15.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(18.9935F, -3.9883F, 45.0F, -0.1186F, 0.0F, 1.3276F));
		osso(p, "manto", "manto_r64", CubeListBuilder.create().texOffs(550, 244).addBox(-5.0F, 0.0F, -7.5F, 10.0F, 1.0F, 15.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(18.9935F, 3.9883F, 45.0F, -0.1186F, 0.0F, 1.814F));
		osso(p, "manto", "manto_r65", CubeListBuilder.create().texOffs(600, 244).addBox(-5.0F, 0.0F, -7.5F, 10.0F, 1.0F, 15.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(15.2316F, 11.175F, 45.0F, -0.1152F, 0.0F, 2.285F));
		osso(p, "manto", "manto_r66", CubeListBuilder.create().texOffs(650, 244).addBox(-5.0F, 0.0F, -7.5F, 10.0F, 1.0F, 15.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(8.4529F, 16.1484F, 45.0F, -0.1113F, 0.0F, 2.7245F));
	}

	private static void parte21(Map<String, PartDefinition> p) {
		osso(p, "manto", "manto_r67", CubeListBuilder.create().texOffs(700, 244).addBox(-5.0F, 0.0F, -7.5F, 10.0F, 1.0F, 15.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 17.9234F, 45.0F, -0.1097F, 0.0F, 3.1416F));
		osso(p, "manto", "manto_r68", CubeListBuilder.create().texOffs(750, 244).addBox(-5.0F, 0.0F, -7.5F, 10.0F, 1.0F, 15.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-8.4529F, 16.1484F, 45.0F, -0.1113F, 0.0F, -2.7245F));
		osso(p, "manto", "manto_r69", CubeListBuilder.create().texOffs(800, 244).addBox(-5.0F, 0.0F, -7.5F, 10.0F, 1.0F, 15.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-15.2316F, 11.175F, 45.0F, -0.1152F, 0.0F, -2.285F));
		osso(p, "manto", "manto_r70", CubeListBuilder.create().texOffs(850, 244).addBox(-5.0F, 0.0F, -7.5F, 10.0F, 1.0F, 15.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-18.9935F, 3.9883F, 45.0F, -0.1186F, 0.0F, -1.814F));
		osso(p, "manto", "manto_r71", CubeListBuilder.create().texOffs(100, 466).addBox(-4.5F, 0.0F, -3.5F, 9.0F, 1.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-16.2533F, -3.4129F, -9.5F, -0.6355F, 0.0F, -1.3276F));
		osso(p, "manto", "manto_r72", CubeListBuilder.create().texOffs(132, 466).addBox(-4.5F, 0.0F, -3.5F, 9.0F, 1.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-13.0341F, -9.5628F, -9.5F, -0.6215F, 0.0F, -0.8566F));
		osso(p, "manto", "manto_r73", CubeListBuilder.create().texOffs(164, 466).addBox(-4.5F, 0.0F, -3.5F, 9.0F, 1.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-7.2334F, -13.8187F, -9.5F, -0.6052F, 0.0F, -0.4171F));
		osso(p, "manto", "manto_r74", CubeListBuilder.create().texOffs(196, 466).addBox(-4.5F, 0.0F, -3.5F, 9.0F, 1.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -15.3376F, -9.5F, -0.5983F, 0.0F, 0.0F));
		osso(p, "manto", "manto_r75", CubeListBuilder.create().texOffs(228, 466).addBox(-4.5F, 0.0F, -3.5F, 9.0F, 1.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(7.2334F, -13.8187F, -9.5F, -0.6052F, 0.0F, 0.4171F));
		osso(p, "manto", "manto_r76", CubeListBuilder.create().texOffs(260, 466).addBox(-4.5F, 0.0F, -3.5F, 9.0F, 1.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(13.0341F, -9.5628F, -9.5F, -0.6215F, 0.0F, 0.8566F));
		osso(p, "manto", "manto_r77", CubeListBuilder.create().texOffs(292, 466).addBox(-4.5F, 0.0F, -3.5F, 9.0F, 1.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(16.2533F, -3.4129F, -9.5F, -0.6355F, 0.0F, 1.3276F));
		osso(p, "manto", "manto_r78", CubeListBuilder.create().texOffs(324, 466).addBox(-4.5F, 0.0F, -3.5F, 9.0F, 1.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(16.2533F, 3.4129F, -9.5F, -0.6355F, 0.0F, 1.814F));
		osso(p, "manto", "manto_r79", CubeListBuilder.create().texOffs(356, 466).addBox(-4.5F, 0.0F, -3.5F, 9.0F, 1.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(13.0341F, 9.5628F, -9.5F, -0.6215F, 0.0F, 2.285F));
		osso(p, "manto", "manto_r80", CubeListBuilder.create().texOffs(388, 466).addBox(-4.5F, 0.0F, -3.5F, 9.0F, 1.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(7.2334F, 13.8187F, -9.5F, -0.6052F, 0.0F, 2.7245F));
		osso(p, "manto", "manto_r81", CubeListBuilder.create().texOffs(420, 466).addBox(-4.5F, 0.0F, -3.5F, 9.0F, 1.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 15.3376F, -9.5F, -0.5983F, 0.0F, 3.1416F));
		osso(p, "manto", "manto_r82", CubeListBuilder.create().texOffs(452, 466).addBox(-4.5F, 0.0F, -3.5F, 9.0F, 1.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-7.2334F, 13.8187F, -9.5F, -0.6052F, 0.0F, -2.7245F));
		osso(p, "manto", "manto_r83", CubeListBuilder.create().texOffs(484, 466).addBox(-4.5F, 0.0F, -3.5F, 9.0F, 1.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-13.0341F, 9.5628F, -9.5F, -0.6215F, 0.0F, -2.285F));
		osso(p, "manto", "manto_r84", CubeListBuilder.create().texOffs(516, 466).addBox(-4.5F, 0.0F, -3.5F, 9.0F, 1.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-16.2533F, 3.4129F, -9.5F, -0.6355F, 0.0F, -1.814F));
		osso(p, "manto", "manto2", CubeListBuilder.create(), PartPose.offset(0.0F, 0.0F, 52.0F));
		osso(p, "manto2", "manto2_r1", CubeListBuilder.create().texOffs(326, 159).addBox(-4.5F, 0.0F, -8.0F, 9.0F, 1.0F, 16.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-17.4227F, -3.6585F, 4.5F, -0.095F, 0.0F, -1.3276F));
		osso(p, "manto2", "manto2_r2", CubeListBuilder.create().texOffs(376, 159).addBox(-4.5F, 0.0F, -8.0F, 9.0F, 1.0F, 16.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-13.9719F, -10.2508F, 4.5F, -0.0923F, 0.0F, -0.8566F));
		osso(p, "manto2", "manto2_r3", CubeListBuilder.create().texOffs(426, 159).addBox(-4.5F, 0.0F, -8.0F, 9.0F, 1.0F, 16.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-7.7538F, -14.8129F, 4.5F, -0.0891F, 0.0F, -0.4171F));
		osso(p, "manto2", "manto2_r4", CubeListBuilder.create().texOffs(476, 159).addBox(-4.5F, 0.0F, -8.0F, 9.0F, 1.0F, 16.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -16.4411F, 4.5F, -0.0879F, 0.0F, 0.0F));
		osso(p, "manto2", "manto2_r5", CubeListBuilder.create().texOffs(526, 159).addBox(-4.5F, 0.0F, -8.0F, 9.0F, 1.0F, 16.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(7.7538F, -14.8129F, 4.5F, -0.0891F, 0.0F, 0.4171F));
		osso(p, "manto2", "manto2_r6", CubeListBuilder.create().texOffs(576, 159).addBox(-4.5F, 0.0F, -8.0F, 9.0F, 1.0F, 16.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(13.9719F, -10.2508F, 4.5F, -0.0923F, 0.0F, 0.8566F));
		osso(p, "manto2", "manto2_r7", CubeListBuilder.create().texOffs(626, 159).addBox(-4.5F, 0.0F, -8.0F, 9.0F, 1.0F, 16.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(17.4227F, -3.6585F, 4.5F, -0.095F, 0.0F, 1.3276F));
		osso(p, "manto2", "manto2_r8", CubeListBuilder.create().texOffs(676, 159).addBox(-4.5F, 0.0F, -8.0F, 9.0F, 1.0F, 16.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(17.4227F, 3.6585F, 4.5F, -0.095F, 0.0F, 1.814F));
		osso(p, "manto2", "manto2_r9", CubeListBuilder.create().texOffs(726, 159).addBox(-4.5F, 0.0F, -8.0F, 9.0F, 1.0F, 16.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(13.9719F, 10.2508F, 4.5F, -0.0923F, 0.0F, 2.285F));
		osso(p, "manto2", "manto2_r10", CubeListBuilder.create().texOffs(776, 159).addBox(-4.5F, 0.0F, -8.0F, 9.0F, 1.0F, 16.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(7.7538F, 14.8129F, 4.5F, -0.0891F, 0.0F, 2.7245F));
		osso(p, "manto2", "manto2_r11", CubeListBuilder.create().texOffs(826, 159).addBox(-4.5F, 0.0F, -8.0F, 9.0F, 1.0F, 16.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 16.4411F, 4.5F, -0.0879F, 0.0F, 3.1416F));
		osso(p, "manto2", "manto2_r12", CubeListBuilder.create().texOffs(876, 159).addBox(-4.5F, 0.0F, -8.0F, 9.0F, 1.0F, 16.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-7.7538F, 14.8129F, 4.5F, -0.0891F, 0.0F, -2.7245F));
		osso(p, "manto2", "manto2_r13", CubeListBuilder.create().texOffs(926, 159).addBox(-4.5F, 0.0F, -8.0F, 9.0F, 1.0F, 16.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-13.9719F, 10.2508F, 4.5F, -0.0923F, 0.0F, -2.285F));
		osso(p, "manto2", "manto2_r14", CubeListBuilder.create().texOffs(0, 177).addBox(-4.5F, 0.0F, -8.0F, 9.0F, 1.0F, 16.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-17.4227F, 3.6585F, 4.5F, -0.095F, 0.0F, -1.814F));
		osso(p, "manto2", "manto2_r15", CubeListBuilder.create().texOffs(486, 103).addBox(-4.0F, 0.0F, -9.0F, 8.0F, 1.0F, 18.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-13.782F, -2.894F, 20.0F, -0.3591F, 0.0F, -1.3276F));
		osso(p, "manto2", "manto2_r16", CubeListBuilder.create().texOffs(934, 83).addBox(-4.5F, 0.0F, -9.0F, 9.0F, 1.0F, 18.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-11.0523F, -8.1088F, 20.0F, -0.3494F, 0.0F, -0.8566F));
		osso(p, "manto2", "manto2_r17", CubeListBuilder.create().texOffs(0, 103).addBox(-4.5F, 0.0F, -9.0F, 9.0F, 1.0F, 18.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-6.1336F, -11.7176F, 20.0F, -0.3384F, 0.0F, -0.4171F));
		osso(p, "manto2", "manto2_r18", CubeListBuilder.create().texOffs(54, 103).addBox(-4.5F, 0.0F, -9.0F, 9.0F, 1.0F, 18.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -13.0055F, 20.0F, -0.3339F, 0.0F, 0.0F));
		osso(p, "manto2", "manto2_r19", CubeListBuilder.create().texOffs(108, 103).addBox(-4.5F, 0.0F, -9.0F, 9.0F, 1.0F, 18.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(6.1336F, -11.7176F, 20.0F, -0.3384F, 0.0F, 0.4171F));
		osso(p, "manto2", "manto2_r20", CubeListBuilder.create().texOffs(162, 103).addBox(-4.5F, 0.0F, -9.0F, 9.0F, 1.0F, 18.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(11.0523F, -8.1088F, 20.0F, -0.3494F, 0.0F, 0.8566F));
		osso(p, "manto2", "manto2_r21", CubeListBuilder.create().texOffs(538, 103).addBox(-4.0F, 0.0F, -9.0F, 8.0F, 1.0F, 18.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(13.782F, -2.894F, 20.0F, -0.3591F, 0.0F, 1.3276F));
	}

	private static void parte22(Map<String, PartDefinition> p) {
		osso(p, "manto2", "manto2_r22", CubeListBuilder.create().texOffs(590, 103).addBox(-4.0F, 0.0F, -9.0F, 8.0F, 1.0F, 18.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(13.782F, 2.894F, 20.0F, -0.3591F, 0.0F, 1.814F));
		osso(p, "manto2", "manto2_r23", CubeListBuilder.create().texOffs(216, 103).addBox(-4.5F, 0.0F, -9.0F, 9.0F, 1.0F, 18.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(11.0523F, 8.1088F, 20.0F, -0.3494F, 0.0F, 2.285F));
		osso(p, "manto2", "manto2_r24", CubeListBuilder.create().texOffs(270, 103).addBox(-4.5F, 0.0F, -9.0F, 9.0F, 1.0F, 18.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(6.1336F, 11.7176F, 20.0F, -0.3384F, 0.0F, 2.7245F));
		osso(p, "manto2", "manto2_r25", CubeListBuilder.create().texOffs(324, 103).addBox(-4.5F, 0.0F, -9.0F, 9.0F, 1.0F, 18.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 13.0055F, 20.0F, -0.3339F, 0.0F, -3.1416F));
		osso(p, "manto2", "manto2_r26", CubeListBuilder.create().texOffs(378, 103).addBox(-4.5F, 0.0F, -9.0F, 9.0F, 1.0F, 18.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-6.1336F, 11.7176F, 20.0F, -0.3384F, 0.0F, -2.7245F));
		osso(p, "manto2", "manto2_r27", CubeListBuilder.create().texOffs(432, 103).addBox(-4.5F, 0.0F, -9.0F, 9.0F, 1.0F, 18.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-11.0523F, 8.1088F, 20.0F, -0.3494F, 0.0F, -2.285F));
		osso(p, "manto2", "manto2_r28", CubeListBuilder.create().texOffs(642, 103).addBox(-4.0F, 0.0F, -9.0F, 8.0F, 1.0F, 18.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-13.782F, 2.894F, 20.0F, -0.3591F, 0.0F, -1.814F));
		osso(p, "manto2", "manto2_r29", CubeListBuilder.create().texOffs(128, 122).addBox(-3.0F, 0.0F, -8.5F, 6.0F, 1.0F, 17.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-9.1861F, -1.9289F, 36.0F, -0.2082F, 0.0F, -1.3276F));
		osso(p, "manto2", "manto2_r30", CubeListBuilder.create().texOffs(174, 122).addBox(-3.0F, 0.0F, -8.5F, 6.0F, 1.0F, 17.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-7.3667F, -5.4047F, 36.0F, -0.2023F, 0.0F, -0.8566F));
		osso(p, "manto2", "manto2_r31", CubeListBuilder.create().texOffs(220, 122).addBox(-3.0F, 0.0F, -8.5F, 6.0F, 1.0F, 17.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-4.0882F, -7.8101F, 36.0F, -0.1956F, 0.0F, -0.4171F));
		osso(p, "manto2", "manto2_r32", CubeListBuilder.create().texOffs(266, 122).addBox(-3.0F, 0.0F, -8.5F, 6.0F, 1.0F, 17.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -8.6685F, 36.0F, -0.1928F, 0.0F, 0.0F));
		osso(p, "manto2", "manto2_r33", CubeListBuilder.create().texOffs(312, 122).addBox(-3.0F, 0.0F, -8.5F, 6.0F, 1.0F, 17.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(4.0882F, -7.8101F, 36.0F, -0.1956F, 0.0F, 0.4171F));
		osso(p, "manto2", "manto2_r34", CubeListBuilder.create().texOffs(358, 122).addBox(-3.0F, 0.0F, -8.5F, 6.0F, 1.0F, 17.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(7.3667F, -5.4047F, 36.0F, -0.2023F, 0.0F, 0.8566F));
		osso(p, "manto2", "manto2_r35", CubeListBuilder.create().texOffs(404, 122).addBox(-3.0F, 0.0F, -8.5F, 6.0F, 1.0F, 17.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(9.1861F, -1.9289F, 36.0F, -0.2082F, 0.0F, 1.3276F));
		osso(p, "manto2", "manto2_r36", CubeListBuilder.create().texOffs(450, 122).addBox(-3.0F, 0.0F, -8.5F, 6.0F, 1.0F, 17.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(9.1861F, 1.9289F, 36.0F, -0.2082F, 0.0F, 1.814F));
		osso(p, "manto2", "manto2_r37", CubeListBuilder.create().texOffs(496, 122).addBox(-3.0F, 0.0F, -8.5F, 6.0F, 1.0F, 17.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(7.3667F, 5.4047F, 36.0F, -0.2023F, 0.0F, 2.285F));
		osso(p, "manto2", "manto2_r38", CubeListBuilder.create().texOffs(542, 122).addBox(-3.0F, 0.0F, -8.5F, 6.0F, 1.0F, 17.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(4.0882F, 7.8101F, 36.0F, -0.1956F, 0.0F, 2.7245F));
		osso(p, "manto2", "manto2_r39", CubeListBuilder.create().texOffs(588, 122).addBox(-3.0F, 0.0F, -8.5F, 6.0F, 1.0F, 17.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 8.6685F, 36.0F, -0.1928F, 0.0F, -3.1416F));
		osso(p, "manto2", "manto2_r40", CubeListBuilder.create().texOffs(634, 122).addBox(-3.0F, 0.0F, -8.5F, 6.0F, 1.0F, 17.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-4.0882F, 7.8101F, 36.0F, -0.1956F, 0.0F, -2.7245F));
		osso(p, "manto2", "manto2_r41", CubeListBuilder.create().texOffs(680, 122).addBox(-3.0F, 0.0F, -8.5F, 6.0F, 1.0F, 17.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-7.3667F, 5.4047F, 36.0F, -0.2023F, 0.0F, -2.285F));
		osso(p, "manto2", "manto2_r42", CubeListBuilder.create().texOffs(726, 122).addBox(-3.0F, 0.0F, -8.5F, 6.0F, 1.0F, 17.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-9.1861F, 1.9289F, 36.0F, -0.2082F, 0.0F, -1.814F));
		osso(p, "manto2", "manto2_r43", CubeListBuilder.create().texOffs(990, 370).addBox(-2.0F, 0.0F, -6.5F, 4.0F, 1.0F, 13.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-4.9256F, -1.0343F, 49.5F, -0.4505F, 0.0F, -1.3276F));
		osso(p, "manto2", "manto2_r44", CubeListBuilder.create().texOffs(666, 370).addBox(-2.5F, 0.0F, -6.5F, 5.0F, 1.0F, 13.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-3.9501F, -2.8981F, 49.5F, -0.439F, 0.0F, -0.8566F));
		osso(p, "manto2", "manto2_r45", CubeListBuilder.create().texOffs(702, 370).addBox(-2.5F, 0.0F, -6.5F, 5.0F, 1.0F, 13.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.1921F, -4.1878F, 49.5F, -0.4258F, 0.0F, -0.4171F));
		osso(p, "manto2", "manto2_r46", CubeListBuilder.create().texOffs(72, 384).addBox(-2.0F, 0.0F, -6.5F, 4.0F, 1.0F, 13.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -4.6481F, 49.5F, -0.4203F, 0.0F, 0.0F));
		osso(p, "manto2", "manto2_r47", CubeListBuilder.create().texOffs(738, 370).addBox(-2.5F, 0.0F, -6.5F, 5.0F, 1.0F, 13.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.1921F, -4.1878F, 49.5F, -0.4258F, 0.0F, 0.4171F));
		osso(p, "manto2", "manto2_r48", CubeListBuilder.create().texOffs(774, 370).addBox(-2.5F, 0.0F, -6.5F, 5.0F, 1.0F, 13.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(3.9501F, -2.8981F, 49.5F, -0.439F, 0.0F, 0.8566F));
		osso(p, "manto2", "manto2_r49", CubeListBuilder.create().texOffs(106, 384).addBox(-2.0F, 0.0F, -6.5F, 4.0F, 1.0F, 13.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(4.9256F, -1.0343F, 49.5F, -0.4505F, 0.0F, 1.3276F));
		osso(p, "manto2", "manto2_r50", CubeListBuilder.create().texOffs(140, 384).addBox(-2.0F, 0.0F, -6.5F, 4.0F, 1.0F, 13.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(4.9256F, 1.0343F, 49.5F, -0.4505F, 0.0F, 1.814F));
		osso(p, "manto2", "manto2_r51", CubeListBuilder.create().texOffs(810, 370).addBox(-2.5F, 0.0F, -6.5F, 5.0F, 1.0F, 13.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(3.9501F, 2.8981F, 49.5F, -0.439F, 0.0F, 2.285F));
		osso(p, "manto2", "manto2_r52", CubeListBuilder.create().texOffs(846, 370).addBox(-2.5F, 0.0F, -6.5F, 5.0F, 1.0F, 13.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.1921F, 4.1878F, 49.5F, -0.4258F, 0.0F, 2.7245F));
		osso(p, "manto2", "manto2_r53", CubeListBuilder.create().texOffs(174, 384).addBox(-2.0F, 0.0F, -6.5F, 4.0F, 1.0F, 13.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 4.6481F, 49.5F, -0.4203F, 0.0F, -3.1416F));
		osso(p, "manto2", "manto2_r54", CubeListBuilder.create().texOffs(882, 370).addBox(-2.5F, 0.0F, -6.5F, 5.0F, 1.0F, 13.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.1921F, 4.1878F, 49.5F, -0.4258F, 0.0F, -2.7245F));
		osso(p, "manto2", "manto2_r55", CubeListBuilder.create().texOffs(918, 370).addBox(-2.5F, 0.0F, -6.5F, 5.0F, 1.0F, 13.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-3.9501F, 2.8981F, 49.5F, -0.439F, 0.0F, -2.285F));
		osso(p, "manto2", "manto2_r56", CubeListBuilder.create().texOffs(208, 384).addBox(-2.0F, 0.0F, -6.5F, 4.0F, 1.0F, 13.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-4.9256F, 1.0343F, 49.5F, -0.4505F, 0.0F, -1.814F));
		osso(p, "manto2", "manto2_r57", CubeListBuilder.create().texOffs(1002, 122).addBox(-1.0F, 0.0F, -4.0F, 2.0F, 1.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.5405F, -0.3235F, 58.5F, -0.2238F, 0.0F, -1.3276F));
		osso(p, "manto2", "manto2_r58", CubeListBuilder.create().texOffs(1004, 141).addBox(-1.0F, 0.0F, -4.0F, 2.0F, 1.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.2354F, -0.9064F, 58.5F, -0.2175F, 0.0F, -0.8566F));
		osso(p, "manto2", "manto2_r59", CubeListBuilder.create().texOffs(996, 260).addBox(-1.0F, 0.0F, -4.0F, 2.0F, 1.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.6856F, -1.3097F, 58.5F, -0.2103F, 0.0F, -0.4171F));
		osso(p, "manto2", "manto2_r60", CubeListBuilder.create().texOffs(998, 308).addBox(-1.0F, 0.0F, -4.0F, 2.0F, 1.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -1.4537F, 58.5F, -0.2073F, 0.0F, 0.0F));
		osso(p, "manto2", "manto2_r61", CubeListBuilder.create().texOffs(1002, 355).addBox(-1.0F, 0.0F, -4.0F, 2.0F, 1.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.6856F, -1.3097F, 58.5F, -0.2103F, 0.0F, 0.4171F));
	}

	private static void parte23(Map<String, PartDefinition> p) {
		osso(p, "manto2", "manto2_r62", CubeListBuilder.create().texOffs(1004, 411).addBox(-1.0F, 0.0F, -4.0F, 2.0F, 1.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.2354F, -0.9064F, 58.5F, -0.2175F, 0.0F, 0.8566F));
		osso(p, "manto2", "manto2_r63", CubeListBuilder.create().texOffs(1000, 436).addBox(-1.0F, 0.0F, -4.0F, 2.0F, 1.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.5405F, -0.3235F, 58.5F, -0.2238F, 0.0F, 1.3276F));
		osso(p, "manto2", "manto2_r64", CubeListBuilder.create().texOffs(970, 457).addBox(-1.0F, 0.0F, -4.0F, 2.0F, 1.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.5405F, 0.3235F, 58.5F, -0.2238F, 0.0F, 1.814F));
		osso(p, "manto2", "manto2_r65", CubeListBuilder.create().texOffs(990, 457).addBox(-1.0F, 0.0F, -4.0F, 2.0F, 1.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.2354F, 0.9064F, 58.5F, -0.2175F, 0.0F, 2.285F));
		osso(p, "manto2", "manto2_r66", CubeListBuilder.create().texOffs(0, 466).addBox(-1.0F, 0.0F, -4.0F, 2.0F, 1.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.6856F, 1.3097F, 58.5F, -0.2103F, 0.0F, 2.7245F));
		osso(p, "manto2", "manto2_r67", CubeListBuilder.create().texOffs(20, 466).addBox(-1.0F, 0.0F, -4.0F, 2.0F, 1.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 1.4537F, 58.5F, -0.2073F, 0.0F, -3.1416F));
		osso(p, "manto2", "manto2_r68", CubeListBuilder.create().texOffs(40, 466).addBox(-1.0F, 0.0F, -4.0F, 2.0F, 1.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.6856F, 1.3097F, 58.5F, -0.2103F, 0.0F, -2.7245F));
		osso(p, "manto2", "manto2_r69", CubeListBuilder.create().texOffs(60, 466).addBox(-1.0F, 0.0F, -4.0F, 2.0F, 1.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.2354F, 0.9064F, 58.5F, -0.2175F, 0.0F, -2.285F));
		osso(p, "manto2", "manto2_r70", CubeListBuilder.create().texOffs(80, 466).addBox(-1.0F, 0.0F, -4.0F, 2.0F, 1.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.5405F, 0.3235F, 58.5F, -0.2238F, 0.0F, -1.814F));
		osso(p, "manto2", "nadadeira_esq1", CubeListBuilder.create(), PartPose.offset(-5.0F, 0.0F, 28.0F));
		osso(p, "nadadeira_esq1", "nadadeira_esq1_r1", CubeListBuilder.create().texOffs(0, 411).addBox(-4.5F, 0.0F, -6.0F, 9.0F, 1.0F, 12.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-3.52F, -0.8901F, -25.6578F, 1.5887F, -1.2817F, -1.5708F));
		osso(p, "nadadeira_esq1", "nadadeira_esq1_r2", CubeListBuilder.create().texOffs(300, 398).addBox(-10.0F, 0.0F, -6.0F, 20.0F, 1.0F, 12.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-3.52F, -2.0769F, -13.6859F, 1.5359F, -1.5378F, -1.5708F));
		osso(p, "nadadeira_esq1", "nadadeira_esq1_r3", CubeListBuilder.create().texOffs(888, 384).addBox(-19.0F, 0.0F, -6.0F, 38.0F, 1.0F, 12.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-3.52F, -1.2343F, 13.2509F, -1.6025F, -1.5074F, 1.5708F));
		osso(p, "nadadeira_esq1", "nadadeira_esq1_r4", CubeListBuilder.create().texOffs(0, 398).addBox(-19.0F, 0.0F, -6.0F, 38.0F, 1.0F, 12.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-3.52F, 1.1393F, 13.2509F, -1.6015F, 1.5022F, 1.5708F));
		osso(p, "nadadeira_esq1", "nadadeira_esq1_r5", CubeListBuilder.create().texOffs(364, 398).addBox(-10.0F, 0.0F, -6.0F, 20.0F, 1.0F, 12.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-3.52F, 2.0769F, -13.6859F, 1.5359F, 1.5378F, -1.5708F));
		osso(p, "nadadeira_esq1", "nadadeira_esq1_r6", CubeListBuilder.create().texOffs(42, 411).addBox(-4.5F, 0.0F, -6.0F, 9.0F, 1.0F, 12.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-3.52F, 0.8901F, -25.6578F, 1.5887F, 1.2817F, -1.5708F));
		osso(p, "nadadeira_esq1", "nadadeira_esq1_r7", CubeListBuilder.create().texOffs(812, 398).addBox(-5.0F, 0.0F, -6.0F, 10.0F, 1.0F, 12.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-14.56F, -0.6992F, -24.938F, 1.4924F, -1.3229F, -1.5708F));
		osso(p, "nadadeira_esq1", "nadadeira_esq1_r8", CubeListBuilder.create().texOffs(428, 398).addBox(-10.0F, 0.0F, -6.0F, 20.0F, 1.0F, 12.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-14.56F, -1.6314F, -13.8896F, 1.5267F, -1.5427F, -1.5708F));
		osso(p, "nadadeira_esq1", "nadadeira_esq1_r9", CubeListBuilder.create().texOffs(472, 384).addBox(-20.0F, 0.0F, -6.0F, 40.0F, 1.0F, 12.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-14.56F, -0.9695F, 10.9691F, -1.6105F, -1.5168F, 1.5708F));
		osso(p, "nadadeira_esq1", "nadadeira_esq1_r10", CubeListBuilder.create().texOffs(576, 384).addBox(-20.0F, 0.0F, -6.0F, 40.0F, 1.0F, 12.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-14.56F, 0.8949F, 10.9691F, -1.6098F, 1.5124F, 1.5708F));
		osso(p, "nadadeira_esq1", "nadadeira_esq1_r11", CubeListBuilder.create().texOffs(492, 398).addBox(-10.0F, 0.0F, -6.0F, 20.0F, 1.0F, 12.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-14.56F, 1.6314F, -13.8896F, 1.5267F, 1.5427F, -1.5708F));
		osso(p, "nadadeira_esq1", "nadadeira_esq1_r12", CubeListBuilder.create().texOffs(856, 398).addBox(-5.0F, 0.0F, -6.0F, 10.0F, 1.0F, 12.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-14.56F, 0.6992F, -24.938F, 1.4924F, 1.3229F, -1.5708F));
		osso(p, "nadadeira_esq1", "nadadeira_esq2", CubeListBuilder.create(), PartPose.offset(-20.0F, 0.0F, 0.0F));
		osso(p, "nadadeira_esq2", "nadadeira_esq2_r1", CubeListBuilder.create().texOffs(624, 436).addBox(-5.5F, 0.0F, -5.0F, 11.0F, 1.0F, 10.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-3.53F, -0.5337F, -21.4595F, 1.4226F, -1.3402F, -1.5708F));
		osso(p, "nadadeira_esq2", "nadadeira_esq2_r2", CubeListBuilder.create().texOffs(0, 436).addBox(-9.5F, 0.0F, -5.0F, 19.0F, 1.0F, 10.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-3.53F, -1.2453F, -12.3653F, 1.5188F, -1.5447F, -1.5708F));
		osso(p, "nadadeira_esq2", "nadadeira_esq2_r3", CubeListBuilder.create().texOffs(320, 424).addBox(-17.5F, 0.0F, -5.0F, 35.0F, 1.0F, 10.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-3.53F, -0.7401F, 8.0968F, -1.6162F, -1.5208F, 1.5708F));
		osso(p, "nadadeira_esq2", "nadadeira_esq2_r4", CubeListBuilder.create().texOffs(410, 424).addBox(-17.5F, 0.0F, -5.0F, 35.0F, 1.0F, 10.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-3.53F, 0.6832F, 8.0968F, -1.6157F, 1.5166F, 1.5708F));
		osso(p, "nadadeira_esq2", "nadadeira_esq2_r5", CubeListBuilder.create().texOffs(58, 436).addBox(-9.5F, 0.0F, -5.0F, 19.0F, 1.0F, 10.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-3.53F, 1.2453F, -12.3653F, 1.5188F, 1.5447F, -1.5708F));
		osso(p, "nadadeira_esq2", "nadadeira_esq2_r6", CubeListBuilder.create().texOffs(666, 436).addBox(-5.5F, 0.0F, -5.0F, 11.0F, 1.0F, 10.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-3.53F, 0.5337F, -21.4595F, 1.4226F, 1.3402F, -1.5708F));
		osso(p, "nadadeira_esq2", "nadadeira_esq2_r7", CubeListBuilder.create().texOffs(448, 436).addBox(-6.0F, 0.0F, -5.0F, 12.0F, 1.0F, 10.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-12.27F, -0.3556F, -15.2267F, 1.3577F, -1.3401F, -1.5708F));
		osso(p, "nadadeira_esq2", "nadadeira_esq2_r8", CubeListBuilder.create().texOffs(232, 436).addBox(-8.5F, 0.0F, -5.0F, 17.0F, 1.0F, 10.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-12.27F, -0.8297F, -9.171F, 1.5088F, -1.5447F, -1.5708F));
		osso(p, "nadadeira_esq2", "nadadeira_esq2_r9", CubeListBuilder.create().texOffs(680, 424).addBox(-14.0F, 0.0F, -5.0F, 28.0F, 1.0F, 10.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-12.27F, -0.4931F, 4.4542F, -1.6234F, -1.5207F, 1.5708F));
		osso(p, "nadadeira_esq2", "nadadeira_esq2_r10", CubeListBuilder.create().texOffs(756, 424).addBox(-14.0F, 0.0F, -5.0F, 28.0F, 1.0F, 10.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-12.27F, 0.4552F, 4.4542F, -1.623F, 1.5166F, 1.5708F));
		osso(p, "nadadeira_esq2", "nadadeira_esq2_r11", CubeListBuilder.create().texOffs(286, 436).addBox(-8.5F, 0.0F, -5.0F, 17.0F, 1.0F, 10.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-12.27F, 0.8297F, -9.171F, 1.5088F, 1.5447F, -1.5708F));
		osso(p, "nadadeira_esq2", "nadadeira_esq2_r12", CubeListBuilder.create().texOffs(492, 436).addBox(-6.0F, 0.0F, -5.0F, 12.0F, 1.0F, 10.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-12.27F, 0.3556F, -15.2267F, 1.3577F, 1.3401F, -1.5708F));
		osso(p, "nadadeira_esq2", "nadadeira_esq2_r13", CubeListBuilder.create().texOffs(920, 436).addBox(-5.5F, 0.0F, -4.5F, 11.0F, 1.0F, 9.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-20.32F, -0.1532F, -7.6459F, 1.3042F, -1.3346F, -1.5708F));
		osso(p, "nadadeira_esq2", "nadadeira_esq2_r14", CubeListBuilder.create().texOffs(696, 447).addBox(-6.0F, 0.0F, -4.0F, 12.0F, 1.0F, 8.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-20.32F, -0.3575F, -5.0996F, 1.4872F, -1.5441F, -1.5708F));
		osso(p, "nadadeira_esq2", "nadadeira_esq2_r15", CubeListBuilder.create().texOffs(496, 447).addBox(-8.5F, 0.0F, -4.0F, 17.0F, 1.0F, 8.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-20.32F, -0.2124F, 0.6298F, -1.6369F, -1.5195F, 1.5708F));
		osso(p, "nadadeira_esq2", "nadadeira_esq2_r16", CubeListBuilder.create().texOffs(546, 447).addBox(-8.5F, 0.0F, -4.0F, 17.0F, 1.0F, 8.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-20.32F, 0.1961F, 0.6298F, -1.6359F, 1.5152F, 1.5708F));
		osso(p, "nadadeira_esq2", "nadadeira_esq2_r17", CubeListBuilder.create().texOffs(736, 447).addBox(-6.0F, 0.0F, -4.0F, 12.0F, 1.0F, 8.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-20.32F, 0.3575F, -5.0996F, 1.4872F, 1.5441F, -1.5708F));
	}

	private static void parte24(Map<String, PartDefinition> p) {
		osso(p, "nadadeira_esq2", "nadadeira_esq2_r18", CubeListBuilder.create().texOffs(960, 436).addBox(-5.5F, 0.0F, -4.5F, 11.0F, 1.0F, 9.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-20.32F, 0.1532F, -7.6459F, 1.3042F, 1.3346F, -1.5708F));
		osso(p, "manto2", "nadadeira_dir1", CubeListBuilder.create(), PartPose.offset(5.0F, 0.0F, 28.0F));
		osso(p, "nadadeira_dir1", "nadadeira_dir1_r1", CubeListBuilder.create().texOffs(84, 411).addBox(-4.5F, 0.0F, -6.0F, 9.0F, 1.0F, 12.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(3.52F, -0.8901F, -25.6578F, 1.5887F, 1.2817F, 1.5708F));
		osso(p, "nadadeira_dir1", "nadadeira_dir1_r2", CubeListBuilder.create().texOffs(556, 398).addBox(-10.0F, 0.0F, -6.0F, 20.0F, 1.0F, 12.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(3.52F, -2.0769F, -13.6859F, 1.5359F, 1.5378F, 1.5708F));
		osso(p, "nadadeira_dir1", "nadadeira_dir1_r3", CubeListBuilder.create().texOffs(100, 398).addBox(-19.0F, 0.0F, -6.0F, 38.0F, 1.0F, 12.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(3.52F, -1.2343F, 13.2509F, -1.6025F, 1.5074F, -1.5708F));
		osso(p, "nadadeira_dir1", "nadadeira_dir1_r4", CubeListBuilder.create().texOffs(200, 398).addBox(-19.0F, 0.0F, -6.0F, 38.0F, 1.0F, 12.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(3.52F, 1.1393F, 13.2509F, -1.6015F, -1.5022F, -1.5708F));
		osso(p, "nadadeira_dir1", "nadadeira_dir1_r5", CubeListBuilder.create().texOffs(620, 398).addBox(-10.0F, 0.0F, -6.0F, 20.0F, 1.0F, 12.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(3.52F, 2.0769F, -13.6859F, 1.5359F, -1.5378F, 1.5708F));
		osso(p, "nadadeira_dir1", "nadadeira_dir1_r6", CubeListBuilder.create().texOffs(126, 411).addBox(-4.5F, 0.0F, -6.0F, 9.0F, 1.0F, 12.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(3.52F, 0.8901F, -25.6578F, 1.5887F, -1.2817F, 1.5708F));
		osso(p, "nadadeira_dir1", "nadadeira_dir1_r7", CubeListBuilder.create().texOffs(900, 398).addBox(-5.0F, 0.0F, -6.0F, 10.0F, 1.0F, 12.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(14.56F, -0.6992F, -24.938F, 1.4924F, 1.3229F, 1.5708F));
		osso(p, "nadadeira_dir1", "nadadeira_dir1_r8", CubeListBuilder.create().texOffs(684, 398).addBox(-10.0F, 0.0F, -6.0F, 20.0F, 1.0F, 12.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(14.56F, -1.6314F, -13.8896F, 1.5267F, 1.5427F, 1.5708F));
		osso(p, "nadadeira_dir1", "nadadeira_dir1_r9", CubeListBuilder.create().texOffs(680, 384).addBox(-20.0F, 0.0F, -6.0F, 40.0F, 1.0F, 12.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(14.56F, -0.9695F, 10.9691F, -1.6105F, 1.5168F, -1.5708F));
		osso(p, "nadadeira_dir1", "nadadeira_dir1_r10", CubeListBuilder.create().texOffs(784, 384).addBox(-20.0F, 0.0F, -6.0F, 40.0F, 1.0F, 12.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(14.56F, 0.8949F, 10.9691F, -1.6098F, -1.5124F, -1.5708F));
		osso(p, "nadadeira_dir1", "nadadeira_dir1_r11", CubeListBuilder.create().texOffs(748, 398).addBox(-10.0F, 0.0F, -6.0F, 20.0F, 1.0F, 12.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(14.56F, 1.6314F, -13.8896F, 1.5267F, -1.5427F, 1.5708F));
		osso(p, "nadadeira_dir1", "nadadeira_dir1_r12", CubeListBuilder.create().texOffs(944, 398).addBox(-5.0F, 0.0F, -6.0F, 10.0F, 1.0F, 12.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(14.56F, 0.6992F, -24.938F, 1.4924F, -1.3229F, 1.5708F));
		osso(p, "nadadeira_dir1", "nadadeira_dir2", CubeListBuilder.create(), PartPose.offset(20.0F, 0.0F, 0.0F));
		osso(p, "nadadeira_dir2", "nadadeira_dir2_r1", CubeListBuilder.create().texOffs(708, 436).addBox(-5.5F, 0.0F, -5.0F, 11.0F, 1.0F, 10.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(3.53F, -0.5337F, -21.4595F, 1.4226F, 1.3402F, 1.5708F));
		osso(p, "nadadeira_dir2", "nadadeira_dir2_r2", CubeListBuilder.create().texOffs(116, 436).addBox(-9.5F, 0.0F, -5.0F, 19.0F, 1.0F, 10.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(3.53F, -1.2453F, -12.3653F, 1.5188F, 1.5447F, 1.5708F));
		osso(p, "nadadeira_dir2", "nadadeira_dir2_r3", CubeListBuilder.create().texOffs(500, 424).addBox(-17.5F, 0.0F, -5.0F, 35.0F, 1.0F, 10.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(3.53F, -0.7401F, 8.0968F, -1.6162F, 1.5208F, -1.5708F));
		osso(p, "nadadeira_dir2", "nadadeira_dir2_r4", CubeListBuilder.create().texOffs(590, 424).addBox(-17.5F, 0.0F, -5.0F, 35.0F, 1.0F, 10.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(3.53F, 0.6832F, 8.0968F, -1.6157F, -1.5166F, -1.5708F));
		osso(p, "nadadeira_dir2", "nadadeira_dir2_r5", CubeListBuilder.create().texOffs(174, 436).addBox(-9.5F, 0.0F, -5.0F, 19.0F, 1.0F, 10.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(3.53F, 1.2453F, -12.3653F, 1.5188F, -1.5447F, 1.5708F));
		osso(p, "nadadeira_dir2", "nadadeira_dir2_r6", CubeListBuilder.create().texOffs(750, 436).addBox(-5.5F, 0.0F, -5.0F, 11.0F, 1.0F, 10.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(3.53F, 0.5337F, -21.4595F, 1.4226F, -1.3402F, 1.5708F));
		osso(p, "nadadeira_dir2", "nadadeira_dir2_r7", CubeListBuilder.create().texOffs(536, 436).addBox(-6.0F, 0.0F, -5.0F, 12.0F, 1.0F, 10.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(12.27F, -0.3556F, -15.2267F, 1.3577F, 1.3401F, 1.5708F));
		osso(p, "nadadeira_dir2", "nadadeira_dir2_r8", CubeListBuilder.create().texOffs(340, 436).addBox(-8.5F, 0.0F, -5.0F, 17.0F, 1.0F, 10.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(12.27F, -0.8297F, -9.171F, 1.5088F, 1.5447F, 1.5708F));
		osso(p, "nadadeira_dir2", "nadadeira_dir2_r9", CubeListBuilder.create().texOffs(832, 424).addBox(-14.0F, 0.0F, -5.0F, 28.0F, 1.0F, 10.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(12.27F, -0.4931F, 4.4542F, -1.6234F, 1.5207F, -1.5708F));
		osso(p, "nadadeira_dir2", "nadadeira_dir2_r10", CubeListBuilder.create().texOffs(908, 424).addBox(-14.0F, 0.0F, -5.0F, 28.0F, 1.0F, 10.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(12.27F, 0.4552F, 4.4542F, -1.623F, -1.5166F, -1.5708F));
		osso(p, "nadadeira_dir2", "nadadeira_dir2_r11", CubeListBuilder.create().texOffs(394, 436).addBox(-8.5F, 0.0F, -5.0F, 17.0F, 1.0F, 10.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(12.27F, 0.8297F, -9.171F, 1.5088F, -1.5447F, 1.5708F));
		osso(p, "nadadeira_dir2", "nadadeira_dir2_r12", CubeListBuilder.create().texOffs(580, 436).addBox(-6.0F, 0.0F, -5.0F, 12.0F, 1.0F, 10.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(12.27F, 0.3556F, -15.2267F, 1.3577F, -1.3401F, 1.5708F));
		osso(p, "nadadeira_dir2", "nadadeira_dir2_r13", CubeListBuilder.create().texOffs(0, 447).addBox(-5.5F, 0.0F, -4.5F, 11.0F, 1.0F, 9.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(20.32F, -0.1532F, -7.6459F, 1.3042F, 1.3346F, 1.5708F));
		osso(p, "nadadeira_dir2", "nadadeira_dir2_r14", CubeListBuilder.create().texOffs(776, 447).addBox(-6.0F, 0.0F, -4.0F, 12.0F, 1.0F, 8.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(20.32F, -0.3575F, -5.0996F, 1.4872F, 1.5441F, 1.5708F));
		osso(p, "nadadeira_dir2", "nadadeira_dir2_r15", CubeListBuilder.create().texOffs(596, 447).addBox(-8.5F, 0.0F, -4.0F, 17.0F, 1.0F, 8.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(20.32F, -0.2124F, 0.6298F, -1.6369F, 1.5195F, -1.5708F));
		osso(p, "nadadeira_dir2", "nadadeira_dir2_r16", CubeListBuilder.create().texOffs(646, 447).addBox(-8.5F, 0.0F, -4.0F, 17.0F, 1.0F, 8.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(20.32F, 0.1961F, 0.6298F, -1.6359F, -1.5152F, -1.5708F));
		osso(p, "nadadeira_dir2", "nadadeira_dir2_r17", CubeListBuilder.create().texOffs(816, 447).addBox(-6.0F, 0.0F, -4.0F, 12.0F, 1.0F, 8.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(20.32F, 0.3575F, -5.0996F, 1.4872F, -1.5441F, 1.5708F));
		osso(p, "nadadeira_dir2", "nadadeira_dir2_r18", CubeListBuilder.create().texOffs(40, 447).addBox(-5.5F, 0.0F, -4.5F, 11.0F, 1.0F, 9.0F, new CubeDeformation(0.0F)),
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