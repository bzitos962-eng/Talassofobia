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

// Gerado de leviatan_v6_animado.bbmodel por exportar_java.py
public class ModelLeviatanV6Animado<T extends Entity> extends EntityModel<T> {
	public static final ModelLayerLocation LAYER_LOCATION = new ModelLayerLocation(ResourceLocation.fromNamespaceAndPath("talassofobia_teste", "model_leviatan_v_6_animado"), "main");
	public final ModelPart leviatan;

	public ModelLeviatanV6Animado(ModelPart root) {
		this.leviatan = root.getChild("leviatan");
	}

	public static LayerDefinition createBodyLayer() {
		MeshDefinition meshdefinition = new MeshDefinition();
		Map<String, PartDefinition> p = new HashMap<>();
		p.put("", meshdefinition.getRoot());
		parte0(p);
		parte1(p);
		parte2(p);
		parte3(p);
		return LayerDefinition.create(meshdefinition, 1024, 1216);
	}

	private static void osso(Map<String, PartDefinition> p, String pai, String nome, CubeListBuilder cubos, PartPose pose) {
		p.put(nome, p.get(pai).addOrReplaceChild(nome, cubos, pose));
	}

	private static void parte0(Map<String, PartDefinition> p) {
		osso(p, "", "leviatan", CubeListBuilder.create(), PartPose.offset(0.0F, -24.0F, 0.0F));
		osso(p, "leviatan", "cabeca",
				CubeListBuilder.create().texOffs(196, 1110).addBox(-4.0F, -20.0F, -5.0F, 8.0F, 14.0F, 5.0F, new CubeDeformation(0.98F)).texOffs(894, 1177).addBox(-23.0F, -2.2F, -5.0F, 46.0F, 3.0F, 5.0F, new CubeDeformation(0.0F)).texOffs(28, 1110)
						.addBox(-4.5F, -20.0F, -10.0F, 9.0F, 14.0F, 5.0F, new CubeDeformation(0.85F)).texOffs(0, 1189).addBox(-23.0F, -2.2F, -10.0F, 46.0F, 3.0F, 5.0F, new CubeDeformation(0.0F)).texOffs(56, 1110)
						.addBox(-4.5F, -20.0F, -15.0F, 9.0F, 14.0F, 5.0F, new CubeDeformation(0.68F)).texOffs(682, 1177).addBox(-24.0F, -2.2F, -15.0F, 48.0F, 3.0F, 5.0F, new CubeDeformation(0.0F)).texOffs(84, 1110)
						.addBox(-4.5F, -20.0F, -20.0F, 9.0F, 14.0F, 5.0F, new CubeDeformation(0.54F)).texOffs(788, 1177).addBox(-24.0F, -2.2F, -20.0F, 48.0F, 3.0F, 5.0F, new CubeDeformation(0.0F)).texOffs(112, 1110)
						.addBox(-4.5F, -20.0F, -25.0F, 9.0F, 14.0F, 5.0F, new CubeDeformation(0.36F)).texOffs(102, 1189).addBox(-23.0F, -2.2F, -25.0F, 46.0F, 3.0F, 5.0F, new CubeDeformation(0.0F)).texOffs(964, 1110)
						.addBox(-4.0F, -18.0F, -30.0F, 8.0F, 13.0F, 5.0F, new CubeDeformation(0.44F)).texOffs(498, 1189).addBox(-22.0F, -2.2F, -30.0F, 44.0F, 3.0F, 5.0F, new CubeDeformation(0.0F)).texOffs(174, 1147)
						.addBox(-3.0F, -15.0F, -35.0F, 6.0F, 11.0F, 5.0F, new CubeDeformation(0.82F)).texOffs(874, 1189).addBox(-19.0F, -2.2F, -35.0F, 38.0F, 3.0F, 5.0F, new CubeDeformation(0.0F)).texOffs(516, 1147)
						.addBox(-3.0F, -14.0F, -40.0F, 6.0F, 10.0F, 5.0F, new CubeDeformation(0.5F)).texOffs(82, 1197).addBox(-18.0F, -2.2F, -40.0F, 36.0F, 3.0F, 5.0F, new CubeDeformation(0.0F)).texOffs(1004, 694)
						.addBox(-2.5F, -13.0F, -45.0F, 5.0F, 10.0F, 5.0F, new CubeDeformation(0.87F)).texOffs(164, 1197).addBox(-18.0F, -2.2F, -45.0F, 36.0F, 3.0F, 5.0F, new CubeDeformation(0.0F)).texOffs(238, 1163)
						.addBox(-2.5F, -12.0F, -50.0F, 5.0F, 9.0F, 5.0F, new CubeDeformation(0.41F)).texOffs(398, 1197).addBox(-16.0F, -2.2F, -50.0F, 32.0F, 3.0F, 5.0F, new CubeDeformation(0.0F)).texOffs(858, 1163)
						.addBox(-2.0F, -10.0F, -55.0F, 4.0F, 8.0F, 5.0F, new CubeDeformation(0.8F)).texOffs(542, 1197).addBox(-14.0F, -2.2F, -55.0F, 28.0F, 3.0F, 5.0F, new CubeDeformation(0.0F)).texOffs(1006, 1163)
						.addBox(-2.0F, -9.0F, -60.0F, 4.0F, 7.0F, 5.0F, new CubeDeformation(0.67F)).texOffs(608, 1197).addBox(-14.0F, -2.2F, -60.0F, 28.0F, 3.0F, 5.0F, new CubeDeformation(0.0F)).texOffs(134, 1177)
						.addBox(-2.0F, -9.0F, -65.0F, 4.0F, 7.0F, 5.0F, new CubeDeformation(0.21F)).texOffs(674, 1197).addBox(-13.0F, -2.2F, -65.0F, 26.0F, 3.0F, 5.0F, new CubeDeformation(0.0F)).texOffs(502, 1177)
						.addBox(-1.0F, -7.0F, -70.0F, 2.0F, 6.0F, 5.0F, new CubeDeformation(0.94F)).texOffs(852, 1197).addBox(-12.0F, -2.2F, -70.0F, 24.0F, 3.0F, 5.0F, new CubeDeformation(0.0F)).texOffs(668, 1177)
						.addBox(-1.0F, -5.0F, -75.0F, 2.0F, 4.0F, 5.0F, new CubeDeformation(0.83F)).texOffs(964, 1197).addBox(-8.0F, -2.2F, -75.0F, 16.0F, 3.0F, 5.0F, new CubeDeformation(0.0F)).texOffs(1018, 383)
						.addBox(3.5F, 0.2F, -73.5F, 1.0F, 4.0F, 1.0F, new CubeDeformation(0.4F)).texOffs(1020, 987).addBox(3.5F, 4.2F, -73.5F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.1F)).texOffs(1018, 383)
						.addBox(0.9F, 0.2F, -73.5F, 1.0F, 4.0F, 1.0F, new CubeDeformation(0.4F)).texOffs(1020, 987).addBox(0.9F, 4.2F, -73.5F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.1F)).texOffs(1018, 383)
						.addBox(-1.9F, 0.2F, -73.5F, 1.0F, 4.0F, 1.0F, new CubeDeformation(0.4F)).texOffs(1020, 987).addBox(-1.9F, 4.2F, -73.5F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.1F)).texOffs(1018, 383)
						.addBox(-4.5F, 0.2F, -73.5F, 1.0F, 4.0F, 1.0F, new CubeDeformation(0.4F)).texOffs(1020, 987).addBox(-4.5F, 4.2F, -73.5F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.1F)).texOffs(174, 1163)
						.addBox(-24.9F, -10.0F, -30.0F, 5.0F, 8.0F, 6.0F, new CubeDeformation(0.0F)).texOffs(78, 1163).addBox(-24.9F, -9.0F, -31.0F, 5.0F, 6.0F, 8.0F, new CubeDeformation(0.0F)).texOffs(24, 1177)
						.addBox(-25.4F, -9.0F, -30.0F, 6.0F, 6.0F, 6.0F, new CubeDeformation(0.0F)).texOffs(196, 1163).addBox(19.9F, -10.0F, -30.0F, 5.0F, 8.0F, 6.0F, new CubeDeformation(0.0F)).texOffs(104, 1163)
						.addBox(19.9F, -9.0F, -31.0F, 5.0F, 6.0F, 8.0F, new CubeDeformation(0.0F)).texOffs(48, 1177).addBox(19.4F, -9.0F, -30.0F, 6.0F, 6.0F, 6.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, -0.0524F, 0.0F, 0.0F));
		osso(p, "cabeca", "cabeca_r1",
				CubeListBuilder.create().texOffs(360, 1068).addBox(-5.5F, -24.0F, -5.0F, 11.0F, 16.0F, 5.0F, new CubeDeformation(0.37F)).texOffs(454, 1068).addBox(-5.0F, -24.0F, -10.0F, 10.0F, 16.0F, 5.0F, new CubeDeformation(0.77F))
						.texOffs(766, 1044).addBox(-5.5F, -25.0F, -15.0F, 11.0F, 17.0F, 5.0F, new CubeDeformation(0.28F)).texOffs(830, 1044).addBox(-5.5F, -25.0F, -20.0F, 11.0F, 17.0F, 5.0F, new CubeDeformation(0.59F)).texOffs(698, 1044)
						.addBox(-6.0F, -25.0F, -25.0F, 12.0F, 17.0F, 5.0F, new CubeDeformation(0.08F)).texOffs(112, 1090).addBox(-5.5F, -23.0F, -30.0F, 11.0F, 15.0F, 5.0F, new CubeDeformation(0.17F)).texOffs(952, 1090)
						.addBox(-5.0F, -21.0F, -35.0F, 10.0F, 14.0F, 5.0F, new CubeDeformation(0.03F)).texOffs(882, 1110).addBox(-4.5F, -20.0F, -40.0F, 9.0F, 13.0F, 5.0F, new CubeDeformation(0.0F)).texOffs(990, 1110)
						.addBox(-4.0F, -19.0F, -45.0F, 8.0F, 13.0F, 5.0F, new CubeDeformation(0.29F)).texOffs(920, 1129).addBox(-3.5F, -17.0F, -50.0F, 7.0F, 12.0F, 5.0F, new CubeDeformation(0.69F)).texOffs(626, 1147)
						.addBox(-3.0F, -15.0F, -55.0F, 6.0F, 10.0F, 5.0F, new CubeDeformation(0.99F)).texOffs(1004, 1017).addBox(-2.5F, -14.0F, -60.0F, 5.0F, 10.0F, 5.0F, new CubeDeformation(0.98F)).texOffs(670, 1147)
						.addBox(-3.0F, -14.0F, -65.0F, 6.0F, 10.0F, 5.0F, new CubeDeformation(0.32F)).texOffs(130, 1163).addBox(-3.0F, -13.0F, -70.0F, 6.0F, 9.0F, 5.0F, new CubeDeformation(0.05F)).texOffs(424, 1177)
						.addBox(-1.5F, -9.0F, -75.0F, 3.0F, 6.0F, 5.0F, new CubeDeformation(0.69F)),
				PartPose.offsetAndRotation(0.0F, 1.0F, 0.0F, 0.0F, 0.0F, -1.309F));
		osso(p, "cabeca", "cabeca_r2",
				CubeListBuilder.create().texOffs(176, 1090).addBox(-5.0F, -23.0F, -5.0F, 10.0F, 15.0F, 5.0F, new CubeDeformation(0.4F)).texOffs(296, 1090).addBox(-5.0F, -23.0F, -10.0F, 10.0F, 15.0F, 5.0F, new CubeDeformation(0.56F))
						.texOffs(416, 1090).addBox(-5.0F, -23.0F, -15.0F, 10.0F, 15.0F, 5.0F, new CubeDeformation(0.74F)).texOffs(536, 1090).addBox(-5.0F, -23.0F, -20.0F, 10.0F, 15.0F, 5.0F, new CubeDeformation(0.84F)).texOffs(656, 1090)
						.addBox(-5.0F, -23.0F, -25.0F, 10.0F, 15.0F, 5.0F, new CubeDeformation(0.48F)).texOffs(140, 1110).addBox(-4.5F, -21.0F, -30.0F, 9.0F, 14.0F, 5.0F, new CubeDeformation(0.55F)).texOffs(826, 1110)
						.addBox(-4.5F, -19.0F, -35.0F, 9.0F, 13.0F, 5.0F, new CubeDeformation(0.12F)).texOffs(872, 1129).addBox(-3.5F, -17.0F, -40.0F, 7.0F, 12.0F, 5.0F, new CubeDeformation(0.91F)).texOffs(772, 1129)
						.addBox(-4.0F, -17.0F, -45.0F, 8.0F, 12.0F, 5.0F, new CubeDeformation(0.23F)).texOffs(582, 1147).addBox(-3.0F, -15.0F, -50.0F, 6.0F, 10.0F, 5.0F, new CubeDeformation(0.67F)).texOffs(278, 1163)
						.addBox(-2.5F, -13.0F, -55.0F, 5.0F, 9.0F, 5.0F, new CubeDeformation(0.97F)).texOffs(876, 1163).addBox(-2.0F, -12.0F, -60.0F, 4.0F, 8.0F, 5.0F, new CubeDeformation(0.85F)).texOffs(800, 1163)
						.addBox(-2.5F, -12.0F, -65.0F, 5.0F, 8.0F, 5.0F, new CubeDeformation(0.28F)).texOffs(234, 1177).addBox(-1.5F, -10.0F, -70.0F, 3.0F, 7.0F, 5.0F, new CubeDeformation(0.95F)).texOffs(440, 1177)
						.addBox(-1.5F, -8.0F, -75.0F, 3.0F, 6.0F, 5.0F, new CubeDeformation(0.26F)),
				PartPose.offsetAndRotation(0.0F, 1.0F, 0.0F, 0.0F, 0.0F, -0.8727F));
		osso(p, "cabeca", "cabeca_r3",
				CubeListBuilder.create().texOffs(206, 1090).addBox(-5.0F, -22.0F, -5.0F, 10.0F, 15.0F, 5.0F, new CubeDeformation(0.38F)).texOffs(326, 1090).addBox(-5.0F, -22.0F, -10.0F, 10.0F, 15.0F, 5.0F, new CubeDeformation(0.33F))
						.texOffs(446, 1090).addBox(-5.0F, -22.0F, -15.0F, 10.0F, 15.0F, 5.0F, new CubeDeformation(0.25F)).texOffs(566, 1090).addBox(-5.0F, -22.0F, -20.0F, 10.0F, 15.0F, 5.0F, new CubeDeformation(0.17F)).texOffs(222, 1110)
						.addBox(-4.0F, -21.0F, -25.0F, 8.0F, 14.0F, 5.0F, new CubeDeformation(0.94F)).texOffs(770, 1110).addBox(-4.5F, -20.0F, -30.0F, 9.0F, 13.0F, 5.0F, new CubeDeformation(0.02F)).texOffs(824, 1129)
						.addBox(-3.5F, -17.0F, -35.0F, 7.0F, 12.0F, 5.0F, new CubeDeformation(0.43F)).texOffs(126, 1147).addBox(-3.5F, -16.0F, -40.0F, 7.0F, 11.0F, 5.0F, new CubeDeformation(0.13F)).texOffs(538, 1147)
						.addBox(-3.0F, -15.0F, -45.0F, 6.0F, 10.0F, 5.0F, new CubeDeformation(0.48F)).texOffs(218, 1163).addBox(-2.5F, -13.0F, -50.0F, 5.0F, 9.0F, 5.0F, new CubeDeformation(1.0F)).texOffs(720, 1163)
						.addBox(-2.5F, -12.0F, -55.0F, 5.0F, 8.0F, 5.0F, new CubeDeformation(0.35F)).texOffs(760, 1163).addBox(-2.5F, -11.0F, -60.0F, 5.0F, 8.0F, 5.0F, new CubeDeformation(0.21F)).texOffs(116, 1177)
						.addBox(-2.0F, -10.0F, -65.0F, 4.0F, 7.0F, 5.0F, new CubeDeformation(0.72F)).texOffs(352, 1177).addBox(-2.0F, -9.0F, -70.0F, 4.0F, 6.0F, 5.0F, new CubeDeformation(0.43F)).texOffs(588, 1177)
						.addBox(-1.5F, -7.0F, -75.0F, 3.0F, 5.0F, 5.0F, new CubeDeformation(0.18F)),
				PartPose.offsetAndRotation(0.0F, 1.0F, 0.0F, 0.0F, 0.0F, -0.4363F));
		osso(p, "cabeca", "cabeca_r4",
				CubeListBuilder.create().texOffs(236, 1090).addBox(-5.0F, -22.0F, -5.0F, 10.0F, 15.0F, 5.0F, new CubeDeformation(0.38F)).texOffs(356, 1090).addBox(-5.0F, -22.0F, -10.0F, 10.0F, 15.0F, 5.0F, new CubeDeformation(0.33F))
						.texOffs(476, 1090).addBox(-5.0F, -22.0F, -15.0F, 10.0F, 15.0F, 5.0F, new CubeDeformation(0.25F)).texOffs(596, 1090).addBox(-5.0F, -22.0F, -20.0F, 10.0F, 15.0F, 5.0F, new CubeDeformation(0.17F)).texOffs(248, 1110)
						.addBox(-4.0F, -21.0F, -25.0F, 8.0F, 14.0F, 5.0F, new CubeDeformation(0.94F)).texOffs(798, 1110).addBox(-4.5F, -20.0F, -30.0F, 9.0F, 13.0F, 5.0F, new CubeDeformation(0.02F)).texOffs(848, 1129)
						.addBox(-3.5F, -17.0F, -35.0F, 7.0F, 12.0F, 5.0F, new CubeDeformation(0.43F)).texOffs(150, 1147).addBox(-3.5F, -16.0F, -40.0F, 7.0F, 11.0F, 5.0F, new CubeDeformation(0.13F)).texOffs(560, 1147)
						.addBox(-3.0F, -15.0F, -45.0F, 6.0F, 10.0F, 5.0F, new CubeDeformation(0.48F)).texOffs(258, 1163).addBox(-2.5F, -13.0F, -50.0F, 5.0F, 9.0F, 5.0F, new CubeDeformation(1.0F)).texOffs(740, 1163)
						.addBox(-2.5F, -12.0F, -55.0F, 5.0F, 8.0F, 5.0F, new CubeDeformation(0.35F)).texOffs(780, 1163).addBox(-2.5F, -11.0F, -60.0F, 5.0F, 8.0F, 5.0F, new CubeDeformation(0.21F)).texOffs(152, 1177)
						.addBox(-2.0F, -10.0F, -65.0F, 4.0F, 7.0F, 5.0F, new CubeDeformation(0.72F)).texOffs(370, 1177).addBox(-2.0F, -9.0F, -70.0F, 4.0F, 6.0F, 5.0F, new CubeDeformation(0.43F)).texOffs(604, 1177)
						.addBox(-1.5F, -7.0F, -75.0F, 3.0F, 5.0F, 5.0F, new CubeDeformation(0.18F)),
				PartPose.offsetAndRotation(0.0F, 1.0F, 0.0F, 0.0F, 0.0F, 0.4363F));
		osso(p, "cabeca", "cabeca_r5",
				CubeListBuilder.create().texOffs(266, 1090).addBox(-5.0F, -23.0F, -5.0F, 10.0F, 15.0F, 5.0F, new CubeDeformation(0.4F)).texOffs(386, 1090).addBox(-5.0F, -23.0F, -10.0F, 10.0F, 15.0F, 5.0F, new CubeDeformation(0.56F))
						.texOffs(506, 1090).addBox(-5.0F, -23.0F, -15.0F, 10.0F, 15.0F, 5.0F, new CubeDeformation(0.74F)).texOffs(626, 1090).addBox(-5.0F, -23.0F, -20.0F, 10.0F, 15.0F, 5.0F, new CubeDeformation(0.84F)).texOffs(686, 1090)
						.addBox(-5.0F, -23.0F, -25.0F, 10.0F, 15.0F, 5.0F, new CubeDeformation(0.48F)).texOffs(168, 1110).addBox(-4.5F, -21.0F, -30.0F, 9.0F, 14.0F, 5.0F, new CubeDeformation(0.55F)).texOffs(854, 1110)
						.addBox(-4.5F, -19.0F, -35.0F, 9.0F, 13.0F, 5.0F, new CubeDeformation(0.12F)).texOffs(896, 1129).addBox(-3.5F, -17.0F, -40.0F, 7.0F, 12.0F, 5.0F, new CubeDeformation(0.91F)).texOffs(798, 1129)
						.addBox(-4.0F, -17.0F, -45.0F, 8.0F, 12.0F, 5.0F, new CubeDeformation(0.23F)).texOffs(604, 1147).addBox(-3.0F, -15.0F, -50.0F, 6.0F, 10.0F, 5.0F, new CubeDeformation(0.67F)).texOffs(298, 1163)
						.addBox(-2.5F, -13.0F, -55.0F, 5.0F, 9.0F, 5.0F, new CubeDeformation(0.97F)).texOffs(894, 1163).addBox(-2.0F, -12.0F, -60.0F, 4.0F, 8.0F, 5.0F, new CubeDeformation(0.85F)).texOffs(820, 1163)
						.addBox(-2.5F, -12.0F, -65.0F, 5.0F, 8.0F, 5.0F, new CubeDeformation(0.28F)).texOffs(250, 1177).addBox(-1.5F, -10.0F, -70.0F, 3.0F, 7.0F, 5.0F, new CubeDeformation(0.95F)).texOffs(456, 1177)
						.addBox(-1.5F, -8.0F, -75.0F, 3.0F, 6.0F, 5.0F, new CubeDeformation(0.26F)),
				PartPose.offsetAndRotation(0.0F, 1.0F, 0.0F, 0.0F, 0.0F, 0.8727F));
		osso(p, "cabeca", "cabeca_r6",
				CubeListBuilder.create().texOffs(392, 1068).addBox(-5.5F, -24.0F, -5.0F, 11.0F, 16.0F, 5.0F, new CubeDeformation(0.37F)).texOffs(484, 1068).addBox(-5.0F, -24.0F, -10.0F, 10.0F, 16.0F, 5.0F, new CubeDeformation(0.77F))
						.texOffs(798, 1044).addBox(-5.5F, -25.0F, -15.0F, 11.0F, 17.0F, 5.0F, new CubeDeformation(0.28F)).texOffs(862, 1044).addBox(-5.5F, -25.0F, -20.0F, 11.0F, 17.0F, 5.0F, new CubeDeformation(0.59F)).texOffs(732, 1044)
						.addBox(-6.0F, -25.0F, -25.0F, 12.0F, 17.0F, 5.0F, new CubeDeformation(0.08F)).texOffs(144, 1090).addBox(-5.5F, -23.0F, -30.0F, 11.0F, 15.0F, 5.0F, new CubeDeformation(0.17F)).texOffs(982, 1090)
						.addBox(-5.0F, -21.0F, -35.0F, 10.0F, 14.0F, 5.0F, new CubeDeformation(0.03F)).texOffs(910, 1110).addBox(-4.5F, -20.0F, -40.0F, 9.0F, 13.0F, 5.0F, new CubeDeformation(0.0F)).texOffs(0, 1129)
						.addBox(-4.0F, -19.0F, -45.0F, 8.0F, 13.0F, 5.0F, new CubeDeformation(0.29F)).texOffs(944, 1129).addBox(-3.5F, -17.0F, -50.0F, 7.0F, 12.0F, 5.0F, new CubeDeformation(0.69F)).texOffs(648, 1147)
						.addBox(-3.0F, -15.0F, -55.0F, 6.0F, 10.0F, 5.0F, new CubeDeformation(0.99F)).texOffs(714, 1147).addBox(-2.5F, -14.0F, -60.0F, 5.0F, 10.0F, 5.0F, new CubeDeformation(0.98F)).texOffs(692, 1147)
						.addBox(-3.0F, -14.0F, -65.0F, 6.0F, 10.0F, 5.0F, new CubeDeformation(0.32F)).texOffs(152, 1163).addBox(-3.0F, -13.0F, -70.0F, 6.0F, 9.0F, 5.0F, new CubeDeformation(0.05F)).texOffs(472, 1177)
						.addBox(-1.5F, -9.0F, -75.0F, 3.0F, 6.0F, 5.0F, new CubeDeformation(0.69F)),
				PartPose.offsetAndRotation(0.0F, 1.0F, 0.0F, 0.0F, 0.0F, 1.309F));
		osso(p, "cabeca", "dentes",
				CubeListBuilder.create().texOffs(1018, 383).addBox(-10.3517F, -0.8F, 24.3983F, 1.0F, 4.0F, 1.0F, new CubeDeformation(0.4F)).texOffs(1020, 987).addBox(-10.3517F, 3.2F, 24.3983F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.1F))
						.texOffs(1020, 1110).addBox(-10.4682F, -0.8F, 19.9146F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.4F)).texOffs(1014, 1129).addBox(-10.4682F, 2.2F, 19.9146F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.1F)).texOffs(1020, 1110)
						.addBox(-9.0579F, -0.8F, 14.4587F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.4F)).texOffs(1004, 1177).addBox(-9.0579F, 2.2F, 14.4587F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.1F)).texOffs(1020, 1110)
						.addBox(-7.357F, -0.8F, 10.4791F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.4F)).texOffs(1004, 1177).addBox(-7.357F, 2.2F, 10.4791F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.1F)).texOffs(1016, 581)
						.addBox(-6.0593F, -0.8F, 5.2048F, 2.0F, 5.0F, 2.0F, new CubeDeformation(0.25F)).texOffs(1018, 794).addBox(-5.5593F, 4.2F, 5.7048F, 1.0F, 4.0F, 1.0F, new CubeDeformation(0.35F)).texOffs(1014, 1147)
						.addBox(-5.5593F, 8.2F, 5.7048F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.15F)).texOffs(1020, 1110).addBox(-4.9651F, -0.8F, 0.9699F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.4F)).texOffs(1014, 1129)
						.addBox(-4.9651F, 2.2F, 0.9699F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.1F)).texOffs(1020, 1110).addBox(-3.7624F, -0.8F, -4.8139F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.4F)).texOffs(1014, 1129)
						.addBox(-3.7624F, 2.2F, -4.8139F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.1F)).texOffs(1018, 383).addBox(-2.0768F, -0.8F, -9.69F, 1.0F, 4.0F, 1.0F, new CubeDeformation(0.4F)).texOffs(1020, 987)
						.addBox(-2.0768F, 3.2F, -9.69F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.1F)).texOffs(1018, 383).addBox(-0.612F, -0.8F, -14.4109F, 1.0F, 4.0F, 1.0F, new CubeDeformation(0.4F)).texOffs(1020, 987)
						.addBox(-0.612F, 3.2F, -14.4109F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.1F)).texOffs(1016, 581).addBox(-0.5041F, -0.8F, -19.149F, 2.0F, 5.0F, 2.0F, new CubeDeformation(0.25F)).texOffs(1018, 794)
						.addBox(-0.0041F, 4.2F, -18.649F, 1.0F, 4.0F, 1.0F, new CubeDeformation(0.35F)).texOffs(1014, 1147).addBox(-0.0041F, 8.2F, -18.649F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.15F)).texOffs(1018, 383)
						.addBox(0.7855F, -0.8F, -23.4941F, 1.0F, 4.0F, 1.0F, new CubeDeformation(0.4F)).texOffs(1020, 987).addBox(0.7855F, 3.2F, -23.4941F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.1F)).texOffs(1020, 1110)
						.addBox(1.9772F, -0.8F, -28.8393F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.4F)).texOffs(1014, 1129).addBox(1.9772F, 2.2F, -28.8393F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.1F)),
				PartPose.offsetAndRotation(-14.0F, 1.0F, -40.0F, 0.0F, 0.0F, 0.0873F));
		osso(p, "cabeca", "dentes_2",
				CubeListBuilder.create().texOffs(1018, 383).addBox(9.3517F, -0.8F, 24.3983F, 1.0F, 4.0F, 1.0F, new CubeDeformation(0.4F)).texOffs(1020, 987).addBox(9.3517F, 3.2F, 24.3983F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.1F))
						.texOffs(1020, 1110).addBox(9.4682F, -0.8F, 19.9146F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.4F)).texOffs(1014, 1129).addBox(9.4682F, 2.2F, 19.9146F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.1F)).texOffs(1020, 1110)
						.addBox(8.0579F, -0.8F, 14.4587F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.4F)).texOffs(1004, 1177).addBox(8.0579F, 2.2F, 14.4587F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.1F)).texOffs(1020, 1110)
						.addBox(6.357F, -0.8F, 10.4791F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.4F)).texOffs(1004, 1177).addBox(6.357F, 2.2F, 10.4791F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.1F)).texOffs(1016, 581)
						.addBox(4.0593F, -0.8F, 5.2048F, 2.0F, 5.0F, 2.0F, new CubeDeformation(0.25F)).texOffs(1018, 794).addBox(4.5593F, 4.2F, 5.7048F, 1.0F, 4.0F, 1.0F, new CubeDeformation(0.35F)).texOffs(1014, 1147)
						.addBox(4.5593F, 8.2F, 5.7048F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.15F)).texOffs(1020, 1110).addBox(3.9651F, -0.8F, 0.9699F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.4F)).texOffs(1014, 1129)
						.addBox(3.9651F, 2.2F, 0.9699F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.1F)).texOffs(1020, 1110).addBox(2.7624F, -0.8F, -4.8139F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.4F)).texOffs(1014, 1129)
						.addBox(2.7624F, 2.2F, -4.8139F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.1F)).texOffs(1018, 383).addBox(1.0768F, -0.8F, -9.69F, 1.0F, 4.0F, 1.0F, new CubeDeformation(0.4F)).texOffs(1020, 987)
						.addBox(1.0768F, 3.2F, -9.69F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.1F)).texOffs(1018, 383).addBox(-0.388F, -0.8F, -14.4109F, 1.0F, 4.0F, 1.0F, new CubeDeformation(0.4F)).texOffs(1020, 987)
						.addBox(-0.388F, 3.2F, -14.4109F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.1F)).texOffs(1016, 581).addBox(-1.4959F, -0.8F, -19.149F, 2.0F, 5.0F, 2.0F, new CubeDeformation(0.25F)).texOffs(1018, 794)
						.addBox(-0.9959F, 4.2F, -18.649F, 1.0F, 4.0F, 1.0F, new CubeDeformation(0.35F)).texOffs(1014, 1147).addBox(-0.9959F, 8.2F, -18.649F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.15F)).texOffs(1018, 383)
						.addBox(-1.7855F, -0.8F, -23.4941F, 1.0F, 4.0F, 1.0F, new CubeDeformation(0.4F)).texOffs(1020, 987).addBox(-1.7855F, 3.2F, -23.4941F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.1F)).texOffs(1020, 1110)
						.addBox(-2.9772F, -0.8F, -28.8393F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.4F)).texOffs(1014, 1129).addBox(-2.9772F, 2.2F, -28.8393F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.1F)),
				PartPose.offsetAndRotation(14.0F, 1.0F, -40.0F, 0.0F, 0.0F, -0.0873F));
		osso(p, "cabeca", "sobrancelha",
				CubeListBuilder.create().texOffs(158, 1068).addBox(-2.0F, -1.6F, -9.0F, 5.0F, 3.0F, 18.0F, new CubeDeformation(0.2F)).texOffs(244, 1129).addBox(-2.0F, -3.6F, -5.0F, 4.0F, 3.0F, 14.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-22.4F, -11.0F, -27.0F, 0.1571F, 0.0F, -0.2443F));
		osso(p, "cabeca", "palpebra", CubeListBuilder.create().texOffs(842, 1147).addBox(-2.0F, -1.0F, -6.0F, 4.0F, 2.0F, 12.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-22.4F, -1.0F, -27.0F, -0.1396F, 0.0F, 0.0F));
		osso(p, "cabeca", "sobrancelha_2",
				CubeListBuilder.create().texOffs(204, 1068).addBox(-2.0F, -1.6F, -9.0F, 5.0F, 3.0F, 18.0F, new CubeDeformation(0.2F)).texOffs(280, 1129).addBox(-1.0F, -3.6F, -5.0F, 4.0F, 3.0F, 14.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(22.4F, -11.0F, -27.0F, 0.1571F, 0.0F, 0.2443F));
		osso(p, "cabeca", "palpebra_2", CubeListBuilder.create().texOffs(874, 1147).addBox(-2.0F, -1.0F, -6.0F, 4.0F, 2.0F, 12.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(22.4F, -1.0F, -27.0F, -0.1396F, 0.0F, 0.0F));
		osso(p, "cabeca", "papo", CubeListBuilder.create().texOffs(570, 694).addBox(-4.5F, -15.0F, -16.0F, 9.0F, 32.0F, 18.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 5.0F, 0.0F, 0.192F, 0.0F, 0.0F));
		osso(p, "papo", "papo_r1", CubeListBuilder.create().texOffs(624, 694).addBox(-4.0F, -16.0F, -16.0F, 8.0F, 32.0F, 18.0F, new CubeDeformation(0.77F)), PartPose.offsetAndRotation(0.0F, 1.0F, 0.0F, 0.0F, 0.0F, 0.5236F));
		osso(p, "papo", "papo_r2", CubeListBuilder.create().texOffs(188, 640).addBox(-4.5F, -18.0F, -16.0F, 9.0F, 36.0F, 18.0F, new CubeDeformation(0.73F)), PartPose.offsetAndRotation(0.0F, 1.0F, 0.0F, 0.0F, 0.0F, 1.0472F));
		osso(p, "papo", "papo_r3", CubeListBuilder.create().texOffs(182, 581).addBox(-5.5F, -20.0F, -16.0F, 11.0F, 40.0F, 18.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 1.0F, 0.0F, 0.0F, 0.0F, 1.5708F));
		osso(p, "papo", "papo_r4", CubeListBuilder.create().texOffs(242, 640).addBox(-4.5F, -18.0F, -16.0F, 9.0F, 36.0F, 18.0F, new CubeDeformation(0.73F)), PartPose.offsetAndRotation(0.0F, 1.0F, 0.0F, 0.0F, 0.0F, 2.0944F));
		osso(p, "papo", "papo_r5", CubeListBuilder.create().texOffs(676, 694).addBox(-4.0F, -16.0F, -16.0F, 8.0F, 32.0F, 18.0F, new CubeDeformation(0.77F)), PartPose.offsetAndRotation(0.0F, 1.0F, 0.0F, 0.0F, 0.0F, 2.618F));
		osso(p, "cabeca", "mandibula",
				CubeListBuilder.create().texOffs(428, 1110).addBox(-6.5F, 6.0F, -2.0F, 13.0F, 13.0F, 5.0F, new CubeDeformation(0.85F)).texOffs(596, 1189).addBox(-21.0F, -0.8F, -2.0F, 42.0F, 3.0F, 5.0F, new CubeDeformation(0.0F)).texOffs(608, 1110)
						.addBox(-6.0F, 5.0F, -7.0F, 12.0F, 13.0F, 5.0F, new CubeDeformation(0.83F)).texOffs(690, 1189).addBox(-21.0F, -0.8F, -7.0F, 42.0F, 3.0F, 5.0F, new CubeDeformation(0.0F)).texOffs(316, 1129)
						.addBox(-6.0F, 5.0F, -12.0F, 12.0F, 12.0F, 5.0F, new CubeDeformation(0.38F)).texOffs(204, 1189).addBox(-22.0F, -0.8F, -12.0F, 44.0F, 3.0F, 5.0F, new CubeDeformation(0.0F)).texOffs(350, 1129)
						.addBox(-6.0F, 4.0F, -17.0F, 12.0F, 12.0F, 5.0F, new CubeDeformation(0.07F)).texOffs(302, 1189).addBox(-22.0F, -0.8F, -17.0F, 44.0F, 3.0F, 5.0F, new CubeDeformation(0.0F)).texOffs(96, 1147)
						.addBox(-5.0F, 4.0F, -22.0F, 10.0F, 11.0F, 5.0F, new CubeDeformation(0.5F)).texOffs(400, 1189).addBox(-22.0F, -0.8F, -22.0F, 44.0F, 3.0F, 5.0F, new CubeDeformation(0.0F)).texOffs(0, 1147)
						.addBox(-5.5F, 4.0F, -27.0F, 11.0F, 11.0F, 5.0F, new CubeDeformation(0.06F)).texOffs(784, 1189).addBox(-20.0F, -0.8F, -27.0F, 40.0F, 3.0F, 5.0F, new CubeDeformation(0.0F)).texOffs(442, 1147)
						.addBox(-4.0F, 3.0F, -32.0F, 8.0F, 10.0F, 5.0F, new CubeDeformation(0.94F)).texOffs(0, 1197).addBox(-18.0F, -0.8F, -32.0F, 36.0F, 3.0F, 5.0F, new CubeDeformation(0.0F)).texOffs(962, 1147)
						.addBox(-4.0F, 3.0F, -37.0F, 8.0F, 9.0F, 5.0F, new CubeDeformation(0.5F)).texOffs(246, 1197).addBox(-17.0F, -0.8F, -37.0F, 34.0F, 3.0F, 5.0F, new CubeDeformation(0.0F)).texOffs(462, 1163)
						.addBox(-4.0F, 3.0F, -42.0F, 8.0F, 8.0F, 5.0F, new CubeDeformation(0.06F)).texOffs(324, 1197).addBox(-16.0F, -0.8F, -42.0F, 32.0F, 3.0F, 5.0F, new CubeDeformation(0.0F)).texOffs(72, 1177)
						.addBox(-3.0F, 2.0F, -47.0F, 6.0F, 7.0F, 5.0F, new CubeDeformation(0.94F)).texOffs(472, 1197).addBox(-15.0F, -0.8F, -47.0F, 30.0F, 3.0F, 5.0F, new CubeDeformation(0.0F)).texOffs(94, 1177)
						.addBox(-3.0F, 2.0F, -52.0F, 6.0F, 7.0F, 5.0F, new CubeDeformation(0.5F)).texOffs(960, 1189).addBox(-13.0F, -0.8F, -52.0F, 26.0F, 3.0F, 5.0F, new CubeDeformation(0.0F)).texOffs(958, 1163)
						.addBox(-3.5F, 2.0F, -57.0F, 7.0F, 7.0F, 5.0F, new CubeDeformation(0.07F)).texOffs(736, 1197).addBox(-12.0F, -0.8F, -57.0F, 24.0F, 3.0F, 5.0F, new CubeDeformation(0.0F)).texOffs(266, 1177)
						.addBox(-3.0F, 2.0F, -62.0F, 6.0F, 6.0F, 5.0F, new CubeDeformation(0.2F)).texOffs(794, 1197).addBox(-12.0F, -0.8F, -62.0F, 24.0F, 3.0F, 5.0F, new CubeDeformation(0.0F)).texOffs(332, 1177)
						.addBox(-2.5F, 1.0F, -67.0F, 5.0F, 6.0F, 5.0F, new CubeDeformation(0.5F)).texOffs(910, 1197).addBox(-11.0F, -0.8F, -67.0F, 22.0F, 3.0F, 5.0F, new CubeDeformation(0.0F)).texOffs(650, 1177)
						.addBox(-2.0F, 1.0F, -72.0F, 4.0F, 4.0F, 5.0F, new CubeDeformation(0.36F)).texOffs(0, 1205).addBox(-7.0F, -0.8F, -72.0F, 14.0F, 3.0F, 5.0F, new CubeDeformation(0.0F)).texOffs(1014, 794)
						.addBox(2.7F, -4.2F, -69.5F, 1.0F, 4.0F, 1.0F, new CubeDeformation(0.4F)).texOffs(1018, 1129).addBox(2.7F, -7.2F, -69.5F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.1F)).texOffs(1014, 794)
						.addBox(0.62F, -4.2F, -69.5F, 1.0F, 4.0F, 1.0F, new CubeDeformation(0.4F)).texOffs(1018, 1129).addBox(0.62F, -7.2F, -69.5F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.1F)).texOffs(1016, 1110)
						.addBox(-1.62F, -3.2F, -69.5F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.4F)).texOffs(996, 1177).addBox(-1.62F, -6.2F, -69.5F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.1F)).texOffs(1016, 1110)
						.addBox(-3.7F, -3.2F, -69.5F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.4F)).texOffs(1000, 1177).addBox(-3.7F, -5.2F, -69.5F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.1F)).texOffs(722, 794)
						.addBox(-6.0F, -2.4F, -45.0F, 12.0F, 3.0F, 40.0F, new CubeDeformation(0.0F)).texOffs(516, 1177).addBox(-4.0F, -1.8F, -53.0F, 8.0F, 2.0F, 8.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(0.0F, 3.0F, -3.0F, 0.384F, 0.0F, 0.0F));
		osso(p, "mandibula", "mandibula_r1",
				CubeListBuilder.create().texOffs(846, 1068).addBox(-7.0F, 7.0F, -5.0F, 14.0F, 15.0F, 5.0F, new CubeDeformation(0.64F)).texOffs(922, 1068).addBox(-7.0F, 7.0F, -10.0F, 14.0F, 15.0F, 5.0F, new CubeDeformation(0.87F)).texOffs(678, 1068)
						.addBox(-8.0F, 8.0F, -15.0F, 16.0F, 15.0F, 5.0F, new CubeDeformation(0.08F)).texOffs(762, 1068).addBox(-8.0F, 8.0F, -20.0F, 16.0F, 15.0F, 5.0F, new CubeDeformation(0.08F)).texOffs(0, 1090)
						.addBox(-7.0F, 7.0F, -25.0F, 14.0F, 15.0F, 5.0F, new CubeDeformation(0.54F)).texOffs(842, 1090).addBox(-7.0F, 7.0F, -30.0F, 14.0F, 14.0F, 5.0F, new CubeDeformation(0.03F)).texOffs(536, 1110)
						.addBox(-6.5F, 6.0F, -35.0F, 13.0F, 13.0F, 5.0F, new CubeDeformation(0.25F)).texOffs(452, 1129).addBox(-6.0F, 6.0F, -40.0F, 12.0F, 12.0F, 5.0F, new CubeDeformation(0.22F)).texOffs(648, 1129)
						.addBox(-5.5F, 5.0F, -45.0F, 11.0F, 12.0F, 5.0F, new CubeDeformation(0.33F)).texOffs(330, 1147).addBox(-4.5F, 5.0F, -50.0F, 9.0F, 10.0F, 5.0F, new CubeDeformation(0.89F)).texOffs(386, 1147)
						.addBox(-4.5F, 4.0F, -55.0F, 9.0F, 10.0F, 5.0F, new CubeDeformation(0.57F)).texOffs(26, 1163).addBox(-4.0F, 4.0F, -60.0F, 8.0F, 9.0F, 5.0F, new CubeDeformation(0.77F)).texOffs(906, 1147)
						.addBox(-4.5F, 4.0F, -65.0F, 9.0F, 9.0F, 5.0F, new CubeDeformation(0.05F)).texOffs(636, 1163).addBox(-3.0F, 3.0F, -70.0F, 6.0F, 8.0F, 5.0F, new CubeDeformation(0.98F)).texOffs(388, 1177)
						.addBox(-2.0F, 2.0F, -75.0F, 4.0F, 6.0F, 5.0F, new CubeDeformation(0.88F)),
				PartPose.offsetAndRotation(0.0F, -1.0F, 3.0F, 0.0F, 0.0F, -1.2566F));
		osso(p, "mandibula", "mandibula_r2",
				CubeListBuilder.create().texOffs(766, 1090).addBox(-7.0F, 7.0F, -5.0F, 14.0F, 14.0F, 5.0F, new CubeDeformation(0.48F)).texOffs(464, 1110).addBox(-6.5F, 7.0F, -10.0F, 13.0F, 13.0F, 5.0F, new CubeDeformation(0.84F)).texOffs(642, 1110)
						.addBox(-6.0F, 6.0F, -15.0F, 12.0F, 13.0F, 5.0F, new CubeDeformation(0.81F)).texOffs(520, 1129).addBox(-5.5F, 6.0F, -20.0F, 11.0F, 12.0F, 5.0F, new CubeDeformation(0.77F)).texOffs(384, 1129)
						.addBox(-6.0F, 6.0F, -25.0F, 12.0F, 12.0F, 5.0F, new CubeDeformation(0.19F)).texOffs(584, 1129).addBox(-5.5F, 5.0F, -30.0F, 11.0F, 12.0F, 5.0F, new CubeDeformation(0.51F)).texOffs(32, 1147)
						.addBox(-5.5F, 5.0F, -35.0F, 11.0F, 11.0F, 5.0F, new CubeDeformation(0.23F)).texOffs(274, 1147).addBox(-4.5F, 4.0F, -40.0F, 9.0F, 10.0F, 5.0F, new CubeDeformation(0.84F)).texOffs(988, 1147)
						.addBox(-4.0F, 4.0F, -45.0F, 8.0F, 9.0F, 5.0F, new CubeDeformation(0.45F)).texOffs(488, 1163).addBox(-4.0F, 4.0F, -50.0F, 8.0F, 8.0F, 5.0F, new CubeDeformation(0.24F)).texOffs(540, 1163)
						.addBox(-3.5F, 3.0F, -55.0F, 7.0F, 8.0F, 5.0F, new CubeDeformation(0.62F)).texOffs(588, 1163).addBox(-3.5F, 3.0F, -60.0F, 7.0F, 8.0F, 5.0F, new CubeDeformation(0.11F)).texOffs(982, 1163)
						.addBox(-3.5F, 3.0F, -65.0F, 7.0F, 7.0F, 5.0F, new CubeDeformation(0.24F)).texOffs(288, 1177).addBox(-3.0F, 3.0F, -70.0F, 6.0F, 6.0F, 5.0F, new CubeDeformation(0.44F)).texOffs(548, 1177)
						.addBox(-2.5F, 2.0F, -75.0F, 5.0F, 5.0F, 5.0F, new CubeDeformation(0.05F)),
				PartPose.offsetAndRotation(0.0F, -1.0F, 3.0F, 0.0F, 0.0F, -0.6283F));
		osso(p, "mandibula", "mandibula_r3",
				CubeListBuilder.create().texOffs(804, 1090).addBox(-7.0F, 7.0F, -5.0F, 14.0F, 14.0F, 5.0F, new CubeDeformation(0.48F)).texOffs(500, 1110).addBox(-6.5F, 7.0F, -10.0F, 13.0F, 13.0F, 5.0F, new CubeDeformation(0.84F)).texOffs(676, 1110)
						.addBox(-6.0F, 6.0F, -15.0F, 12.0F, 13.0F, 5.0F, new CubeDeformation(0.81F)).texOffs(552, 1129).addBox(-5.5F, 6.0F, -20.0F, 11.0F, 12.0F, 5.0F, new CubeDeformation(0.77F)).texOffs(418, 1129)
						.addBox(-6.0F, 6.0F, -25.0F, 12.0F, 12.0F, 5.0F, new CubeDeformation(0.19F)).texOffs(616, 1129).addBox(-5.5F, 5.0F, -30.0F, 11.0F, 12.0F, 5.0F, new CubeDeformation(0.51F)).texOffs(64, 1147)
						.addBox(-5.5F, 5.0F, -35.0F, 11.0F, 11.0F, 5.0F, new CubeDeformation(0.23F)).texOffs(302, 1147).addBox(-4.5F, 4.0F, -40.0F, 9.0F, 10.0F, 5.0F, new CubeDeformation(0.84F)).texOffs(0, 1163)
						.addBox(-4.0F, 4.0F, -45.0F, 8.0F, 9.0F, 5.0F, new CubeDeformation(0.45F)).texOffs(514, 1163).addBox(-4.0F, 4.0F, -50.0F, 8.0F, 8.0F, 5.0F, new CubeDeformation(0.24F)).texOffs(564, 1163)
						.addBox(-3.5F, 3.0F, -55.0F, 7.0F, 8.0F, 5.0F, new CubeDeformation(0.62F)).texOffs(612, 1163).addBox(-3.5F, 3.0F, -60.0F, 7.0F, 8.0F, 5.0F, new CubeDeformation(0.11F)).texOffs(0, 1177)
						.addBox(-3.5F, 3.0F, -65.0F, 7.0F, 7.0F, 5.0F, new CubeDeformation(0.24F)).texOffs(310, 1177).addBox(-3.0F, 3.0F, -70.0F, 6.0F, 6.0F, 5.0F, new CubeDeformation(0.44F)).texOffs(568, 1177)
						.addBox(-2.5F, 2.0F, -75.0F, 5.0F, 5.0F, 5.0F, new CubeDeformation(0.05F)),
				PartPose.offsetAndRotation(0.0F, -1.0F, 3.0F, 0.0F, 0.0F, 0.6283F));
		osso(p, "mandibula", "mandibula_r4",
				CubeListBuilder.create().texOffs(884, 1068).addBox(-7.0F, 7.0F, -5.0F, 14.0F, 15.0F, 5.0F, new CubeDeformation(0.64F)).texOffs(960, 1068).addBox(-7.0F, 7.0F, -10.0F, 14.0F, 15.0F, 5.0F, new CubeDeformation(0.87F)).texOffs(720, 1068)
						.addBox(-8.0F, 8.0F, -15.0F, 16.0F, 15.0F, 5.0F, new CubeDeformation(0.08F)).texOffs(804, 1068).addBox(-8.0F, 8.0F, -20.0F, 16.0F, 15.0F, 5.0F, new CubeDeformation(0.08F)).texOffs(38, 1090)
						.addBox(-7.0F, 7.0F, -25.0F, 14.0F, 15.0F, 5.0F, new CubeDeformation(0.54F)).texOffs(880, 1090).addBox(-7.0F, 7.0F, -30.0F, 14.0F, 14.0F, 5.0F, new CubeDeformation(0.03F)).texOffs(572, 1110)
						.addBox(-6.5F, 6.0F, -35.0F, 13.0F, 13.0F, 5.0F, new CubeDeformation(0.25F)).texOffs(486, 1129).addBox(-6.0F, 6.0F, -40.0F, 12.0F, 12.0F, 5.0F, new CubeDeformation(0.22F)).texOffs(680, 1129)
						.addBox(-5.5F, 5.0F, -45.0F, 11.0F, 12.0F, 5.0F, new CubeDeformation(0.33F)).texOffs(358, 1147).addBox(-4.5F, 5.0F, -50.0F, 9.0F, 10.0F, 5.0F, new CubeDeformation(0.89F)).texOffs(414, 1147)
						.addBox(-4.5F, 4.0F, -55.0F, 9.0F, 10.0F, 5.0F, new CubeDeformation(0.57F)).texOffs(52, 1163).addBox(-4.0F, 4.0F, -60.0F, 8.0F, 9.0F, 5.0F, new CubeDeformation(0.77F)).texOffs(934, 1147)
						.addBox(-4.5F, 4.0F, -65.0F, 9.0F, 9.0F, 5.0F, new CubeDeformation(0.05F)).texOffs(658, 1163).addBox(-3.0F, 3.0F, -70.0F, 6.0F, 8.0F, 5.0F, new CubeDeformation(0.98F)).texOffs(406, 1177)
						.addBox(-2.0F, 2.0F, -75.0F, 4.0F, 6.0F, 5.0F, new CubeDeformation(0.88F)),
				PartPose.offsetAndRotation(0.0F, -1.0F, 3.0F, 0.0F, 0.0F, 1.2566F));
		osso(p, "mandibula", "dentes_3",
				CubeListBuilder.create().texOffs(1016, 1110).addBox(-8.3421F, -1.2F, 21.9983F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.4F)).texOffs(1000, 1177).addBox(-8.3421F, -3.2F, 21.9983F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.1F))
						.texOffs(1014, 794).addBox(-8.4504F, -2.2F, 17.5146F, 1.0F, 4.0F, 1.0F, new CubeDeformation(0.4F)).texOffs(1018, 1129).addBox(-8.4504F, -5.2F, 17.5146F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.1F)).texOffs(1014, 794)
						.addBox(-7.1388F, -2.2F, 12.0587F, 1.0F, 4.0F, 1.0F, new CubeDeformation(0.4F)).texOffs(1018, 1129).addBox(-7.1388F, -5.2F, 12.0587F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.1F)).texOffs(1016, 1110)
						.addBox(-5.557F, -1.2F, 8.0791F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.4F)).texOffs(1000, 1177).addBox(-5.557F, -3.2F, 8.0791F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.1F)).texOffs(1014, 794)
						.addBox(-3.8852F, -2.2F, 3.3048F, 1.0F, 4.0F, 1.0F, new CubeDeformation(0.4F)).texOffs(1018, 1129).addBox(-3.8852F, -5.2F, 3.3048F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.1F)).texOffs(1016, 1110)
						.addBox(-3.3325F, -1.2F, -1.4301F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.4F)).texOffs(1000, 1177).addBox(-3.3325F, -3.2F, -1.4301F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.1F)).texOffs(1016, 746)
						.addBox(-2.714F, -2.2F, -7.7139F, 2.0F, 4.0F, 2.0F, new CubeDeformation(0.25F)).texOffs(1020, 839).addBox(-2.214F, -6.2F, -7.2139F, 1.0F, 4.0F, 1.0F, new CubeDeformation(0.35F)).texOffs(1018, 1147)
						.addBox(-2.214F, -9.2F, -7.2139F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.15F)).texOffs(1016, 1110).addBox(-0.6464F, -1.2F, -12.09F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.4F)).texOffs(1000, 1177)
						.addBox(-0.6464F, -3.2F, -12.09F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.1F)).texOffs(1016, 1110).addBox(0.7159F, -1.2F, -16.8109F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.4F)).texOffs(1000, 1177)
						.addBox(0.7159F, -3.2F, -16.8109F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.1F)).texOffs(1014, 794).addBox(1.2811F, -2.2F, -21.049F, 1.0F, 4.0F, 1.0F, new CubeDeformation(0.4F)).texOffs(1018, 1129)
						.addBox(1.2811F, -5.2F, -21.049F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.1F)).texOffs(1016, 746).addBox(1.5155F, -2.2F, -26.3941F, 2.0F, 4.0F, 2.0F, new CubeDeformation(0.25F)).texOffs(1020, 839)
						.addBox(2.0155F, -6.2F, -25.8941F, 1.0F, 4.0F, 1.0F, new CubeDeformation(0.35F)).texOffs(1018, 1147).addBox(2.0155F, -9.2F, -25.8941F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.15F)).texOffs(1016, 1110)
						.addBox(3.1238F, -1.2F, -31.2393F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.4F)).texOffs(996, 1177).addBox(3.1238F, -4.2F, -31.2393F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.1F)),
				PartPose.offsetAndRotation(-14.0F, -2.0F, -37.0F, 0.0F, 0.0F, -0.0873F));
		osso(p, "mandibula", "dentes_4",
				CubeListBuilder.create().texOffs(1016, 1110).addBox(7.3421F, -1.2F, 21.9983F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.4F)).texOffs(1000, 1177).addBox(7.3421F, -3.2F, 21.9983F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.1F))
						.texOffs(1014, 794).addBox(7.4504F, -2.2F, 17.5146F, 1.0F, 4.0F, 1.0F, new CubeDeformation(0.4F)).texOffs(1018, 1129).addBox(7.4504F, -5.2F, 17.5146F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.1F)).texOffs(1014, 794)
						.addBox(6.1388F, -2.2F, 12.0587F, 1.0F, 4.0F, 1.0F, new CubeDeformation(0.4F)).texOffs(1018, 1129).addBox(6.1388F, -5.2F, 12.0587F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.1F)).texOffs(1016, 1110)
						.addBox(4.557F, -1.2F, 8.0791F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.4F)).texOffs(1000, 1177).addBox(4.557F, -3.2F, 8.0791F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.1F)).texOffs(1014, 794)
						.addBox(2.8852F, -2.2F, 3.3048F, 1.0F, 4.0F, 1.0F, new CubeDeformation(0.4F)).texOffs(1018, 1129).addBox(2.8852F, -5.2F, 3.3048F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.1F)).texOffs(1016, 1110)
						.addBox(2.3325F, -1.2F, -1.4301F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.4F)).texOffs(1000, 1177).addBox(2.3325F, -3.2F, -1.4301F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.1F)).texOffs(1016, 746)
						.addBox(0.714F, -2.2F, -7.7139F, 2.0F, 4.0F, 2.0F, new CubeDeformation(0.25F)).texOffs(1020, 839).addBox(1.214F, -6.2F, -7.2139F, 1.0F, 4.0F, 1.0F, new CubeDeformation(0.35F)).texOffs(1018, 1147)
						.addBox(1.214F, -9.2F, -7.2139F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.15F)).texOffs(1016, 1110).addBox(-0.3536F, -1.2F, -12.09F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.4F)).texOffs(1000, 1177)
						.addBox(-0.3536F, -3.2F, -12.09F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.1F)).texOffs(1016, 1110).addBox(-1.7159F, -1.2F, -16.8109F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.4F)).texOffs(1000, 1177)
						.addBox(-1.7159F, -3.2F, -16.8109F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.1F)).texOffs(1014, 794).addBox(-2.2811F, -2.2F, -21.049F, 1.0F, 4.0F, 1.0F, new CubeDeformation(0.4F)).texOffs(1018, 1129)
						.addBox(-2.2811F, -5.2F, -21.049F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.1F)).texOffs(1016, 746).addBox(-3.5155F, -2.2F, -26.3941F, 2.0F, 4.0F, 2.0F, new CubeDeformation(0.25F)).texOffs(1020, 839)
						.addBox(-3.0155F, -6.2F, -25.8941F, 1.0F, 4.0F, 1.0F, new CubeDeformation(0.35F)).texOffs(1018, 1147).addBox(-3.0155F, -9.2F, -25.8941F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.15F)).texOffs(1016, 1110)
						.addBox(-4.1238F, -1.2F, -31.2393F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.4F)).texOffs(996, 1177).addBox(-4.1238F, -4.2F, -31.2393F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.1F)),
				PartPose.offsetAndRotation(14.0F, -2.0F, -37.0F, 0.0F, 0.0F, 0.0873F));
		osso(p, "leviatan", "corpo1", CubeListBuilder.create().texOffs(768, 694).addBox(-5.0F, -20.0F, 0.0F, 10.0F, 40.0F, 10.0F, new CubeDeformation(0.77F)).texOffs(638, 640)
				.addBox(-5.5F, -22.0F, 10.0F, 11.0F, 44.0F, 10.0F, new CubeDeformation(0.54F)).texOffs(464, 581).addBox(-6.0F, -24.0F, 20.0F, 12.0F, 48.0F, 10.0F, new CubeDeformation(0.99F)), PartPose.offset(0.0F, 0.0F, 0.0F));
		osso(p, "corpo1", "corpo1_r1", CubeListBuilder.create().texOffs(118, 694).addBox(-5.5F, -21.0F, 0.0F, 11.0F, 42.0F, 10.0F, new CubeDeformation(0.33F)).texOffs(634, 581)
				.addBox(-6.5F, -23.0F, 10.0F, 13.0F, 46.0F, 10.0F, new CubeDeformation(0.18F)).texOffs(918, 517).addBox(-6.5F, -25.0F, 20.0F, 13.0F, 50.0F, 10.0F, new CubeDeformation(0.73F)),
				PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.5236F));
		osso(p, "corpo1", "corpo1_r2", CubeListBuilder.create().texOffs(554, 640).addBox(-5.5F, -22.0F, 0.0F, 11.0F, 44.0F, 10.0F, new CubeDeformation(0.61F)).texOffs(376, 581)
				.addBox(-6.0F, -24.0F, 10.0F, 12.0F, 48.0F, 10.0F, new CubeDeformation(0.64F)).texOffs(0, 517).addBox(-7.0F, -27.0F, 20.0F, 14.0F, 54.0F, 10.0F, new CubeDeformation(0.45F)),
				PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 1.0472F));
		osso(p, "corpo1", "corpo1_r3", CubeListBuilder.create().texOffs(726, 581).addBox(-6.0F, -23.0F, 0.0F, 12.0F, 46.0F, 10.0F, new CubeDeformation(0.33F)).texOffs(872, 517)
				.addBox(-6.5F, -25.0F, 10.0F, 13.0F, 50.0F, 10.0F, new CubeDeformation(0.48F)).texOffs(200, 451).addBox(-7.5F, -28.0F, 20.0F, 15.0F, 56.0F, 10.0F, new CubeDeformation(0.45F)),
				PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 1.5708F));
		osso(p, "corpo1", "corpo1_r4", CubeListBuilder.create().texOffs(596, 640).addBox(-5.5F, -22.0F, 0.0F, 11.0F, 44.0F, 10.0F, new CubeDeformation(0.61F)).texOffs(420, 581)
				.addBox(-6.0F, -24.0F, 10.0F, 12.0F, 48.0F, 10.0F, new CubeDeformation(0.64F)).texOffs(48, 517).addBox(-7.0F, -27.0F, 20.0F, 14.0F, 54.0F, 10.0F, new CubeDeformation(0.45F)),
				PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 2.0944F));
		osso(p, "corpo1", "corpo1_r5", CubeListBuilder.create().texOffs(160, 694).addBox(-5.5F, -21.0F, 0.0F, 11.0F, 42.0F, 10.0F, new CubeDeformation(0.33F)).texOffs(680, 581)
				.addBox(-6.5F, -23.0F, 10.0F, 13.0F, 46.0F, 10.0F, new CubeDeformation(0.18F)).texOffs(964, 517).addBox(-6.5F, -25.0F, 20.0F, 13.0F, 50.0F, 10.0F, new CubeDeformation(0.73F)),
				PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 2.618F));
		osso(p, "corpo1", "corpo2", CubeListBuilder.create().texOffs(450, 451).addBox(-6.5F, -26.0F, -3.0F, 13.0F, 52.0F, 13.0F, new CubeDeformation(0.98F)).texOffs(894, 451)
				.addBox(-7.0F, -27.0F, 10.0F, 14.0F, 54.0F, 10.0F, new CubeDeformation(0.52F)).texOffs(942, 451).addBox(-7.0F, -27.0F, 20.0F, 14.0F, 54.0F, 10.0F, new CubeDeformation(0.85F)), PartPose.offset(0.0F, 0.0F, 30.0F));
		osso(p, "corpo2", "corpo2_r1", CubeListBuilder.create().texOffs(564, 383).addBox(-7.0F, -27.0F, -3.0F, 14.0F, 54.0F, 13.0F, new CubeDeformation(0.81F)).texOffs(0, 451)
				.addBox(-7.5F, -28.0F, 10.0F, 15.0F, 56.0F, 10.0F, new CubeDeformation(0.38F)).texOffs(100, 451).addBox(-7.5F, -28.0F, 20.0F, 15.0F, 56.0F, 10.0F, new CubeDeformation(0.73F)),
				PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.5236F));
		osso(p, "corpo2", "corpo2_r2", CubeListBuilder.create().texOffs(56, 312).addBox(-7.5F, -29.0F, -3.0F, 15.0F, 58.0F, 13.0F, new CubeDeformation(0.74F)).texOffs(534, 312)
				.addBox(-8.0F, -30.0F, 10.0F, 16.0F, 60.0F, 10.0F, new CubeDeformation(0.36F)).texOffs(638, 312).addBox(-8.0F, -30.0F, 20.0F, 16.0F, 60.0F, 10.0F, new CubeDeformation(0.75F)),
				PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 1.0472F));
		osso(p, "corpo2", "corpo2_r3", CubeListBuilder.create().texOffs(56, 239).addBox(-7.5F, -30.0F, -3.0F, 15.0F, 60.0F, 13.0F, new CubeDeformation(0.87F)).texOffs(382, 239)
				.addBox(-8.5F, -31.0F, 10.0F, 17.0F, 62.0F, 10.0F, new CubeDeformation(0.53F)).texOffs(748, 239).addBox(-8.0F, -31.0F, 20.0F, 16.0F, 62.0F, 10.0F, new CubeDeformation(0.93F)),
				PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 1.5708F));
		osso(p, "corpo2", "corpo2_r4", CubeListBuilder.create().texOffs(112, 312).addBox(-7.5F, -29.0F, -3.0F, 15.0F, 58.0F, 13.0F, new CubeDeformation(0.74F)).texOffs(586, 312)
				.addBox(-8.0F, -30.0F, 10.0F, 16.0F, 60.0F, 10.0F, new CubeDeformation(0.36F)).texOffs(690, 312).addBox(-8.0F, -30.0F, 20.0F, 16.0F, 60.0F, 10.0F, new CubeDeformation(0.75F)),
				PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 2.0944F));
		osso(p, "corpo2", "corpo2_r5", CubeListBuilder.create().texOffs(618, 383).addBox(-7.0F, -27.0F, -3.0F, 14.0F, 54.0F, 13.0F, new CubeDeformation(0.81F)).texOffs(50, 451)
				.addBox(-7.5F, -28.0F, 10.0F, 15.0F, 56.0F, 10.0F, new CubeDeformation(0.38F)).texOffs(150, 451).addBox(-7.5F, -28.0F, 20.0F, 15.0F, 56.0F, 10.0F, new CubeDeformation(0.73F)),
				PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 2.618F));
		osso(p, "corpo2", "nadadeira_frente_esq1",
				CubeListBuilder.create().texOffs(0, 383).addBox(-8.0F, -0.5F, -9.0F, 8.0F, 1.0F, 67.0F, new CubeDeformation(0.0F)).texOffs(338, 746).addBox(-8.0F, -3.5F, -7.0F, 8.0F, 7.0F, 40.0F, new CubeDeformation(0.0F)).texOffs(486, 881)
						.addBox(-8.0F, -6.5F, -5.0F, 8.0F, 13.0F, 24.0F, new CubeDeformation(0.0F)).texOffs(672, 383).addBox(-16.0F, -0.5F, -8.0F, 8.0F, 1.0F, 65.0F, new CubeDeformation(0.0F)).texOffs(0, 794)
						.addBox(-16.0F, -3.5F, -6.0F, 8.0F, 7.0F, 38.0F, new CubeDeformation(0.0F)).texOffs(906, 881).addBox(-16.0F, -6.0F, -4.0F, 8.0F, 12.0F, 23.0F, new CubeDeformation(0.0F)).texOffs(96, 517)
						.addBox(-24.0F, -0.5F, -6.0F, 8.0F, 1.0F, 62.0F, new CubeDeformation(0.0F)).texOffs(826, 794).addBox(-24.0F, -3.0F, -4.0F, 8.0F, 6.0F, 37.0F, new CubeDeformation(0.0F)).texOffs(134, 920)
						.addBox(-24.0F, -6.0F, -2.0F, 8.0F, 12.0F, 22.0F, new CubeDeformation(0.0F)).texOffs(492, 517).addBox(-32.0F, -0.5F, -4.0F, 8.0F, 1.0F, 59.0F, new CubeDeformation(0.0F)).texOffs(300, 839)
						.addBox(-32.0F, -3.0F, -1.0F, 8.0F, 6.0F, 35.0F, new CubeDeformation(0.0F)).texOffs(78, 955).addBox(-32.0F, -5.5F, 0.0F, 8.0F, 11.0F, 21.0F, new CubeDeformation(0.0F)).texOffs(0, 581)
						.addBox(-40.0F, -0.5F, -2.0F, 8.0F, 1.0F, 58.0F, new CubeDeformation(0.0F)).texOffs(0, 881).addBox(-40.0F, -3.0F, 2.0F, 8.0F, 6.0F, 33.0F, new CubeDeformation(0.0F)).texOffs(800, 955)
						.addBox(-40.0F, -5.0F, 3.0F, 8.0F, 10.0F, 20.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-24.0F, 13.0F, 6.0F, 0.0F, 0.1396F, -0.2094F));
	}

	private static void parte1(Map<String, PartDefinition> p) {
		osso(p, "nadadeira_frente_esq1", "nadadeira_frente_esq2",
				CubeListBuilder.create().texOffs(508, 581).addBox(-8.0F, -0.5F, -8.2455F, 8.0F, 1.0F, 55.0F, new CubeDeformation(0.0F)).texOffs(610, 881).addBox(-8.0F, -2.5F, -4.2455F, 8.0F, 5.0F, 31.0F, new CubeDeformation(0.0F)).texOffs(250, 987)
						.addBox(-8.0F, -5.0F, -3.2455F, 8.0F, 10.0F, 19.0F, new CubeDeformation(0.0F)).texOffs(770, 581).addBox(-16.0F, -0.5F, -5.2455F, 8.0F, 1.0F, 54.0F, new CubeDeformation(0.0F)).texOffs(830, 881)
						.addBox(-16.0F, -2.5F, -1.2455F, 8.0F, 5.0F, 30.0F, new CubeDeformation(0.0F)).texOffs(126, 1017).addBox(-16.0F, -4.5F, 0.7545F, 8.0F, 9.0F, 18.0F, new CubeDeformation(0.0F)).texOffs(894, 581)
						.addBox(-24.0F, -0.5F, -2.2455F, 8.0F, 1.0F, 53.0F, new CubeDeformation(0.0F)).texOffs(60, 920).addBox(-24.0F, -2.5F, 2.7545F, 8.0F, 5.0F, 29.0F, new CubeDeformation(0.0F)).texOffs(314, 1017)
						.addBox(-24.0F, -4.5F, 4.7545F, 8.0F, 9.0F, 17.0F, new CubeDeformation(0.0F)).texOffs(0, 694).addBox(-32.0F, -0.5F, 1.7545F, 8.0F, 1.0F, 51.0F, new CubeDeformation(0.0F)).texOffs(352, 955)
						.addBox(-32.0F, -2.0F, 6.7545F, 8.0F, 4.0F, 27.0F, new CubeDeformation(0.0F)).texOffs(48, 1044).addBox(-32.0F, -4.0F, 8.7545F, 8.0F, 8.0F, 16.0F, new CubeDeformation(0.0F)).texOffs(202, 694)
						.addBox(-40.0F, -0.5F, 5.7545F, 8.0F, 1.0F, 50.0F, new CubeDeformation(0.0F)).texOffs(732, 955).addBox(-40.0F, -2.0F, 11.7545F, 8.0F, 4.0F, 26.0F, new CubeDeformation(0.0F)).texOffs(532, 1044)
						.addBox(-40.0F, -3.5F, 12.7545F, 8.0F, 7.0F, 15.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-40.0F, 0.0F, 9.2455F, 0.0F, 0.0F, -0.1047F));
		osso(p, "nadadeira_frente_esq2", "nadadeira_frente_esq3",
				CubeListBuilder.create().texOffs(808, 694).addBox(-8.0F, -0.5F, -8.3668F, 8.0F, 1.0F, 48.0F, new CubeDeformation(0.0F)).texOffs(184, 987).addBox(-8.0F, -2.0F, -3.3668F, 8.0F, 4.0F, 25.0F, new CubeDeformation(0.0F)).texOffs(250, 1068)
						.addBox(-8.0F, -3.5F, -1.3668F, 8.0F, 7.0F, 14.0F, new CubeDeformation(0.0F)).texOffs(230, 746).addBox(-16.0F, -0.5F, -3.3668F, 8.0F, 1.0F, 46.0F, new CubeDeformation(0.0F)).texOffs(0, 1017)
						.addBox(-16.0F, -1.5F, 1.6332F, 8.0F, 3.0F, 24.0F, new CubeDeformation(0.0F)).texOffs(592, 1068).addBox(-16.0F, -3.0F, 3.6332F, 8.0F, 6.0F, 14.0F, new CubeDeformation(0.0F)).texOffs(648, 746)
						.addBox(-24.0F, -0.5F, 1.6332F, 8.0F, 1.0F, 45.0F, new CubeDeformation(0.0F)).texOffs(556, 1017).addBox(-24.0F, -1.5F, 7.6332F, 8.0F, 3.0F, 22.0F, new CubeDeformation(0.0F)).texOffs(346, 1110)
						.addBox(-24.0F, -2.5F, 8.6332F, 8.0F, 5.0F, 13.0F, new CubeDeformation(0.0F)).texOffs(210, 794).addBox(-32.0F, -0.5F, 6.6332F, 8.0F, 1.0F, 43.0F, new CubeDeformation(0.0F)).texOffs(946, 1017)
						.addBox(-32.0F, -1.5F, 12.6332F, 8.0F, 3.0F, 21.0F, new CubeDeformation(0.0F)).texOffs(166, 1129).addBox(-32.0F, -2.5F, 14.6332F, 8.0F, 5.0F, 12.0F, new CubeDeformation(0.0F)).texOffs(204, 839)
						.addBox(-40.0F, -0.5F, 11.6332F, 8.0F, 1.0F, 40.0F, new CubeDeformation(0.0F)).texOffs(104, 1068).addBox(-40.0F, -1.0F, 18.6332F, 8.0F, 2.0F, 19.0F, new CubeDeformation(0.0F)).texOffs(806, 1147)
						.addBox(-40.0F, -2.0F, 20.6332F, 8.0F, 4.0F, 10.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-40.0F, 0.0F, 19.1213F, 0.0F, 0.0F, -0.1047F));
		osso(p, "nadadeira_frente_esq3", "nadadeira_frente_esq4",
				CubeListBuilder.create().texOffs(398, 881).addBox(-8.0F, -0.5F, -8.6751F, 8.0F, 1.0F, 36.0F, new CubeDeformation(0.0F)).texOffs(716, 1090).addBox(-8.0F, -1.0F, -1.6751F, 8.0F, 2.0F, 17.0F, new CubeDeformation(0.0F)).texOffs(0, 955)
						.addBox(-16.0F, -0.5F, -2.6751F, 8.0F, 1.0F, 31.0F, new CubeDeformation(0.0F)).texOffs(120, 1129).addBox(-16.0F, -1.0F, 4.3249F, 8.0F, 2.0F, 15.0F, new CubeDeformation(0.0F)).texOffs(248, 1017)
						.addBox(-24.0F, -0.5F, 3.3249F, 8.0F, 1.0F, 25.0F, new CubeDeformation(0.0F)).texOffs(968, 1129).addBox(-32.0F, -0.5F, 10.3249F, 8.0F, 1.0F, 15.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-40.0F, 0.0F, 26.3083F, 0.0F, 0.0F, -0.1047F));
		osso(p, "corpo2", "nadadeira_frente_dir1", CubeListBuilder.create().texOffs(0, 383).mirror().addBox(0.0F, -0.5F, -9.0F, 8.0F, 1.0F, 67.0F, new CubeDeformation(0.0F)).mirror(false).texOffs(338, 746).mirror()
				.addBox(0.0F, -3.5F, -7.0F, 8.0F, 7.0F, 40.0F, new CubeDeformation(0.0F)).mirror(false).texOffs(486, 881).mirror().addBox(0.0F, -6.5F, -5.0F, 8.0F, 13.0F, 24.0F, new CubeDeformation(0.0F)).mirror(false).texOffs(672, 383).mirror()
				.addBox(8.0F, -0.5F, -8.0F, 8.0F, 1.0F, 65.0F, new CubeDeformation(0.0F)).mirror(false).texOffs(0, 794).mirror().addBox(8.0F, -3.5F, -6.0F, 8.0F, 7.0F, 38.0F, new CubeDeformation(0.0F)).mirror(false).texOffs(906, 881).mirror()
				.addBox(8.0F, -6.0F, -4.0F, 8.0F, 12.0F, 23.0F, new CubeDeformation(0.0F)).mirror(false).texOffs(96, 517).mirror().addBox(16.0F, -0.5F, -6.0F, 8.0F, 1.0F, 62.0F, new CubeDeformation(0.0F)).mirror(false).texOffs(826, 794).mirror()
				.addBox(16.0F, -3.0F, -4.0F, 8.0F, 6.0F, 37.0F, new CubeDeformation(0.0F)).mirror(false).texOffs(134, 920).mirror().addBox(16.0F, -6.0F, -2.0F, 8.0F, 12.0F, 22.0F, new CubeDeformation(0.0F)).mirror(false).texOffs(492, 517).mirror()
				.addBox(24.0F, -0.5F, -4.0F, 8.0F, 1.0F, 59.0F, new CubeDeformation(0.0F)).mirror(false).texOffs(300, 839).mirror().addBox(24.0F, -3.0F, -1.0F, 8.0F, 6.0F, 35.0F, new CubeDeformation(0.0F)).mirror(false).texOffs(78, 955).mirror()
				.addBox(24.0F, -5.5F, 0.0F, 8.0F, 11.0F, 21.0F, new CubeDeformation(0.0F)).mirror(false).texOffs(0, 581).mirror().addBox(32.0F, -0.5F, -2.0F, 8.0F, 1.0F, 58.0F, new CubeDeformation(0.0F)).mirror(false).texOffs(0, 881).mirror()
				.addBox(32.0F, -3.0F, 2.0F, 8.0F, 6.0F, 33.0F, new CubeDeformation(0.0F)).mirror(false).texOffs(800, 955).mirror().addBox(32.0F, -5.0F, 3.0F, 8.0F, 10.0F, 20.0F, new CubeDeformation(0.0F)).mirror(false),
				PartPose.offsetAndRotation(24.0F, 13.0F, 6.0F, 0.0F, -0.1396F, 0.2094F));
		osso(p, "nadadeira_frente_dir1", "nadadeira_frente_dir2",
				CubeListBuilder.create().texOffs(508, 581).mirror().addBox(0.0F, -0.5F, -8.2455F, 8.0F, 1.0F, 55.0F, new CubeDeformation(0.0F)).mirror(false).texOffs(610, 881).mirror()
						.addBox(0.0F, -2.5F, -4.2455F, 8.0F, 5.0F, 31.0F, new CubeDeformation(0.0F)).mirror(false).texOffs(250, 987).mirror().addBox(0.0F, -5.0F, -3.2455F, 8.0F, 10.0F, 19.0F, new CubeDeformation(0.0F)).mirror(false).texOffs(770, 581)
						.mirror().addBox(8.0F, -0.5F, -5.2455F, 8.0F, 1.0F, 54.0F, new CubeDeformation(0.0F)).mirror(false).texOffs(830, 881).mirror().addBox(8.0F, -2.5F, -1.2455F, 8.0F, 5.0F, 30.0F, new CubeDeformation(0.0F)).mirror(false)
						.texOffs(126, 1017).mirror().addBox(8.0F, -4.5F, 0.7545F, 8.0F, 9.0F, 18.0F, new CubeDeformation(0.0F)).mirror(false).texOffs(894, 581).mirror().addBox(16.0F, -0.5F, -2.2455F, 8.0F, 1.0F, 53.0F, new CubeDeformation(0.0F))
						.mirror(false).texOffs(60, 920).mirror().addBox(16.0F, -2.5F, 2.7545F, 8.0F, 5.0F, 29.0F, new CubeDeformation(0.0F)).mirror(false).texOffs(314, 1017).mirror()
						.addBox(16.0F, -4.5F, 4.7545F, 8.0F, 9.0F, 17.0F, new CubeDeformation(0.0F)).mirror(false).texOffs(0, 694).mirror().addBox(24.0F, -0.5F, 1.7545F, 8.0F, 1.0F, 51.0F, new CubeDeformation(0.0F)).mirror(false).texOffs(352, 955)
						.mirror().addBox(24.0F, -2.0F, 6.7545F, 8.0F, 4.0F, 27.0F, new CubeDeformation(0.0F)).mirror(false).texOffs(48, 1044).mirror().addBox(24.0F, -4.0F, 8.7545F, 8.0F, 8.0F, 16.0F, new CubeDeformation(0.0F)).mirror(false)
						.texOffs(202, 694).mirror().addBox(32.0F, -0.5F, 5.7545F, 8.0F, 1.0F, 50.0F, new CubeDeformation(0.0F)).mirror(false).texOffs(732, 955).mirror().addBox(32.0F, -2.0F, 11.7545F, 8.0F, 4.0F, 26.0F, new CubeDeformation(0.0F))
						.mirror(false).texOffs(532, 1044).mirror().addBox(32.0F, -3.5F, 12.7545F, 8.0F, 7.0F, 15.0F, new CubeDeformation(0.0F)).mirror(false),
				PartPose.offsetAndRotation(40.0F, 0.0F, 9.2455F, 0.0F, 0.0F, 0.1047F));
		osso(p, "nadadeira_frente_dir2", "nadadeira_frente_dir3",
				CubeListBuilder.create().texOffs(808, 694).mirror().addBox(0.0F, -0.5F, -8.3668F, 8.0F, 1.0F, 48.0F, new CubeDeformation(0.0F)).mirror(false).texOffs(184, 987).mirror()
						.addBox(0.0F, -2.0F, -3.3668F, 8.0F, 4.0F, 25.0F, new CubeDeformation(0.0F)).mirror(false).texOffs(250, 1068).mirror().addBox(0.0F, -3.5F, -1.3668F, 8.0F, 7.0F, 14.0F, new CubeDeformation(0.0F)).mirror(false).texOffs(230, 746)
						.mirror().addBox(8.0F, -0.5F, -3.3668F, 8.0F, 1.0F, 46.0F, new CubeDeformation(0.0F)).mirror(false).texOffs(0, 1017).mirror().addBox(8.0F, -1.5F, 1.6332F, 8.0F, 3.0F, 24.0F, new CubeDeformation(0.0F)).mirror(false)
						.texOffs(592, 1068).mirror().addBox(8.0F, -3.0F, 3.6332F, 8.0F, 6.0F, 14.0F, new CubeDeformation(0.0F)).mirror(false).texOffs(648, 746).mirror().addBox(16.0F, -0.5F, 1.6332F, 8.0F, 1.0F, 45.0F, new CubeDeformation(0.0F))
						.mirror(false).texOffs(556, 1017).mirror().addBox(16.0F, -1.5F, 7.6332F, 8.0F, 3.0F, 22.0F, new CubeDeformation(0.0F)).mirror(false).texOffs(346, 1110).mirror()
						.addBox(16.0F, -2.5F, 8.6332F, 8.0F, 5.0F, 13.0F, new CubeDeformation(0.0F)).mirror(false).texOffs(210, 794).mirror().addBox(24.0F, -0.5F, 6.6332F, 8.0F, 1.0F, 43.0F, new CubeDeformation(0.0F)).mirror(false).texOffs(946, 1017)
						.mirror().addBox(24.0F, -1.5F, 12.6332F, 8.0F, 3.0F, 21.0F, new CubeDeformation(0.0F)).mirror(false).texOffs(166, 1129).mirror().addBox(24.0F, -2.5F, 14.6332F, 8.0F, 5.0F, 12.0F, new CubeDeformation(0.0F)).mirror(false)
						.texOffs(204, 839).mirror().addBox(32.0F, -0.5F, 11.6332F, 8.0F, 1.0F, 40.0F, new CubeDeformation(0.0F)).mirror(false).texOffs(104, 1068).mirror().addBox(32.0F, -1.0F, 18.6332F, 8.0F, 2.0F, 19.0F, new CubeDeformation(0.0F))
						.mirror(false).texOffs(806, 1147).mirror().addBox(32.0F, -2.0F, 20.6332F, 8.0F, 4.0F, 10.0F, new CubeDeformation(0.0F)).mirror(false),
				PartPose.offsetAndRotation(40.0F, 0.0F, 19.1213F, 0.0F, 0.0F, 0.1047F));
		osso(p, "nadadeira_frente_dir3", "nadadeira_frente_dir4",
				CubeListBuilder.create().texOffs(398, 881).mirror().addBox(0.0F, -0.5F, -8.6751F, 8.0F, 1.0F, 36.0F, new CubeDeformation(0.0F)).mirror(false).texOffs(716, 1090).mirror()
						.addBox(0.0F, -1.0F, -1.6751F, 8.0F, 2.0F, 17.0F, new CubeDeformation(0.0F)).mirror(false).texOffs(0, 955).mirror().addBox(8.0F, -0.5F, -2.6751F, 8.0F, 1.0F, 31.0F, new CubeDeformation(0.0F)).mirror(false).texOffs(120, 1129)
						.mirror().addBox(8.0F, -1.0F, 4.3249F, 8.0F, 2.0F, 15.0F, new CubeDeformation(0.0F)).mirror(false).texOffs(248, 1017).mirror().addBox(16.0F, -0.5F, 3.3249F, 8.0F, 1.0F, 25.0F, new CubeDeformation(0.0F)).mirror(false)
						.texOffs(968, 1129).mirror().addBox(24.0F, -0.5F, 10.3249F, 8.0F, 1.0F, 15.0F, new CubeDeformation(0.0F)).mirror(false),
				PartPose.offsetAndRotation(40.0F, 0.0F, 26.3083F, 0.0F, 0.0F, 0.1047F));
		osso(p, "corpo2", "corpo3",
				CubeListBuilder.create().texOffs(792, 312).addBox(-7.5F, -28.0F, -3.0F, 15.0F, 56.0F, 13.0F, new CubeDeformation(0.5F)).texOffs(150, 383).addBox(-8.0F, -29.0F, 10.0F, 16.0F, 58.0F, 10.0F, new CubeDeformation(0.32F)).texOffs(482, 312)
						.addBox(-8.0F, -30.0F, 20.0F, 16.0F, 60.0F, 10.0F, new CubeDeformation(0.21F)).texOffs(626, 517).addBox(-0.5F, -33.7537F, -6.0F, 1.0F, 8.0F, 52.0F, new CubeDeformation(0.0F)).texOffs(0, 920)
						.addBox(-1.5F, -33.7537F, -1.0F, 3.0F, 8.0F, 27.0F, new CubeDeformation(0.0F)).texOffs(96, 1044).addBox(-2.5F, -33.7537F, 0.0F, 5.0F, 8.0F, 16.0F, new CubeDeformation(0.0F)).texOffs(680, 640)
						.addBox(-0.5F, -41.7537F, -2.0F, 1.0F, 8.0F, 45.0F, new CubeDeformation(0.0F)).texOffs(422, 955).addBox(-1.0F, -41.7537F, 4.0F, 2.0F, 8.0F, 23.0F, new CubeDeformation(0.0F)).texOffs(294, 1068)
						.addBox(-2.0F, -41.7537F, 6.0F, 4.0F, 8.0F, 13.0F, new CubeDeformation(0.0F)).texOffs(92, 794).addBox(-0.5F, -49.7537F, 4.0F, 1.0F, 8.0F, 37.0F, new CubeDeformation(0.0F)).texOffs(364, 1017)
						.addBox(-1.0F, -49.7537F, 11.0F, 2.0F, 8.0F, 18.0F, new CubeDeformation(0.0F)).texOffs(742, 1110).addBox(-2.0F, -49.7537F, 13.0F, 4.0F, 8.0F, 10.0F, new CubeDeformation(0.0F)).texOffs(740, 839)
						.addBox(-0.5F, -57.7537F, 10.0F, 1.0F, 8.0F, 32.0F, new CubeDeformation(0.0F)).texOffs(424, 1068).addBox(-1.0F, -57.7537F, 19.0F, 2.0F, 8.0F, 13.0F, new CubeDeformation(0.0F)).texOffs(688, 881)
						.addBox(-0.5F, -65.7537F, 18.0F, 1.0F, 8.0F, 28.0F, new CubeDeformation(0.0F)).texOffs(50, 1129).addBox(-1.0F, -65.7537F, 26.0F, 2.0F, 8.0F, 10.0F, new CubeDeformation(0.0F)).texOffs(248, 920)
						.addBox(-0.5F, -73.7537F, 26.0F, 1.0F, 8.0F, 26.0F, new CubeDeformation(0.0F)).texOffs(788, 1147).addBox(-1.0F, -73.7537F, 35.0F, 2.0F, 8.0F, 7.0F, new CubeDeformation(0.0F)).texOffs(302, 920)
						.addBox(-0.5F, -81.7537F, 34.0F, 1.0F, 8.0F, 26.0F, new CubeDeformation(0.0F)).texOffs(334, 1163).addBox(-1.0F, -81.7537F, 43.0F, 2.0F, 8.0F, 6.0F, new CubeDeformation(0.0F)).texOffs(954, 955)
						.addBox(-0.5F, -89.7537F, 42.0F, 1.0F, 8.0F, 22.0F, new CubeDeformation(0.0F)),
				PartPose.offset(0.0F, 0.0F, 30.0F));
		osso(p, "corpo3", "corpo3_r1", CubeListBuilder.create().texOffs(800, 239).addBox(-8.0F, -29.0F, -3.0F, 16.0F, 58.0F, 13.0F, new CubeDeformation(0.4F)).texOffs(378, 312)
				.addBox(-8.0F, -30.0F, 10.0F, 16.0F, 60.0F, 10.0F, new CubeDeformation(0.26F)).texOffs(274, 239).addBox(-8.5F, -31.0F, 20.0F, 17.0F, 62.0F, 10.0F, new CubeDeformation(0.19F)),
				PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.5236F));
		osso(p, "corpo3", "corpo3_r2", CubeListBuilder.create().texOffs(180, 164).addBox(-8.5F, -31.0F, -3.0F, 17.0F, 62.0F, 13.0F, new CubeDeformation(0.49F)).texOffs(682, 164)
				.addBox(-8.5F, -32.0F, 10.0F, 17.0F, 64.0F, 10.0F, new CubeDeformation(0.44F)).texOffs(766, 85).addBox(-9.0F, -33.0F, 20.0F, 18.0F, 66.0F, 10.0F, new CubeDeformation(0.47F)),
				PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 1.0472F));
		osso(p, "corpo3", "corpo3_r3", CubeListBuilder.create().texOffs(478, 85).addBox(-8.5F, -32.0F, -3.0F, 17.0F, 64.0F, 13.0F, new CubeDeformation(0.72F)).texOffs(932, 85)
				.addBox(-8.5F, -33.0F, 10.0F, 17.0F, 66.0F, 10.0F, new CubeDeformation(0.73F)).texOffs(236, 85).addBox(-9.0F, -34.0F, 20.0F, 18.0F, 68.0F, 10.0F, new CubeDeformation(0.81F)),
				PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 1.5708F));
		osso(p, "corpo3", "corpo3_r4", CubeListBuilder.create().texOffs(240, 164).addBox(-8.5F, -31.0F, -3.0F, 17.0F, 62.0F, 13.0F, new CubeDeformation(0.49F)).texOffs(736, 164)
				.addBox(-8.5F, -32.0F, 10.0F, 17.0F, 64.0F, 10.0F, new CubeDeformation(0.44F)).texOffs(822, 85).addBox(-9.0F, -33.0F, 20.0F, 18.0F, 66.0F, 10.0F, new CubeDeformation(0.47F)),
				PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 2.0944F));
		osso(p, "corpo3", "corpo3_r5", CubeListBuilder.create().texOffs(858, 239).addBox(-8.0F, -29.0F, -3.0F, 16.0F, 58.0F, 13.0F, new CubeDeformation(0.4F)).texOffs(430, 312)
				.addBox(-8.0F, -30.0F, 10.0F, 16.0F, 60.0F, 10.0F, new CubeDeformation(0.26F)).texOffs(328, 239).addBox(-8.5F, -31.0F, 20.0F, 17.0F, 62.0F, 10.0F, new CubeDeformation(0.19F)),
				PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 2.618F));
		osso(p, "corpo3", "corpo4", CubeListBuilder.create().texOffs(120, 164).addBox(-8.5F, -31.0F, -3.0F, 17.0F, 62.0F, 13.0F, new CubeDeformation(0.03F)).texOffs(644, 239)
				.addBox(-8.0F, -31.0F, 10.0F, 16.0F, 62.0F, 10.0F, new CubeDeformation(0.67F)).texOffs(696, 239).addBox(-8.0F, -31.0F, 20.0F, 16.0F, 62.0F, 10.0F, new CubeDeformation(0.98F)), PartPose.offset(0.0F, 0.0F, 30.0F));
		osso(p, "corpo4", "corpo4_r1", CubeListBuilder.create().texOffs(354, 85).addBox(-9.0F, -32.0F, -3.0F, 18.0F, 64.0F, 13.0F, new CubeDeformation(0.05F)).texOffs(574, 164)
				.addBox(-8.5F, -32.0F, 10.0F, 17.0F, 64.0F, 10.0F, new CubeDeformation(0.71F)).texOffs(654, 85).addBox(-9.0F, -33.0F, 20.0F, 18.0F, 66.0F, 10.0F, new CubeDeformation(0.04F)),
				PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.5236F));
		osso(p, "corpo4", "corpo4_r2", CubeListBuilder.create().texOffs(490, 0).addBox(-9.0F, -34.0F, -3.0F, 18.0F, 68.0F, 13.0F, new CubeDeformation(0.42F)).texOffs(734, 0)
				.addBox(-9.5F, -35.0F, 10.0F, 19.0F, 70.0F, 10.0F, new CubeDeformation(0.15F)).texOffs(850, 0).addBox(-9.5F, -35.0F, 20.0F, 19.0F, 70.0F, 10.0F, new CubeDeformation(0.52F)),
				PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 1.0472F));
		osso(p, "corpo4", "corpo4_r3", CubeListBuilder.create().texOffs(192, 0).addBox(-9.0F, -35.0F, -3.0F, 18.0F, 70.0F, 13.0F, new CubeDeformation(0.82F)).texOffs(312, 0)
				.addBox(-9.5F, -36.0F, 10.0F, 19.0F, 72.0F, 10.0F, new CubeDeformation(0.59F)).texOffs(370, 0).addBox(-9.5F, -36.0F, 20.0F, 19.0F, 72.0F, 10.0F, new CubeDeformation(0.98F)),
				PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 1.5708F));
		osso(p, "corpo4", "corpo4_r4", CubeListBuilder.create().texOffs(552, 0).addBox(-9.0F, -34.0F, -3.0F, 18.0F, 68.0F, 13.0F, new CubeDeformation(0.42F)).texOffs(792, 0)
				.addBox(-9.5F, -35.0F, 10.0F, 19.0F, 70.0F, 10.0F, new CubeDeformation(0.15F)).texOffs(908, 0).addBox(-9.5F, -35.0F, 20.0F, 19.0F, 70.0F, 10.0F, new CubeDeformation(0.52F)),
				PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 2.0944F));
		osso(p, "corpo4", "corpo4_r5", CubeListBuilder.create().texOffs(416, 85).addBox(-9.0F, -32.0F, -3.0F, 18.0F, 64.0F, 13.0F, new CubeDeformation(0.05F)).texOffs(628, 164)
				.addBox(-8.5F, -32.0F, 10.0F, 17.0F, 64.0F, 10.0F, new CubeDeformation(0.71F)).texOffs(710, 85).addBox(-9.0F, -33.0F, 20.0F, 18.0F, 66.0F, 10.0F, new CubeDeformation(0.04F)),
				PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 2.618F));
		osso(p, "corpo4", "corpo5", CubeListBuilder.create().texOffs(300, 164).addBox(-8.0F, -31.0F, -3.0F, 16.0F, 62.0F, 13.0F, new CubeDeformation(0.91F)).texOffs(220, 239)
				.addBox(-8.5F, -31.0F, 10.0F, 17.0F, 62.0F, 10.0F, new CubeDeformation(0.53F)).texOffs(742, 312).addBox(-7.5F, -30.0F, 20.0F, 15.0F, 60.0F, 10.0F, new CubeDeformation(0.94F)), PartPose.offset(0.0F, 0.0F, 30.0F));
		osso(p, "corpo5", "corpo5_r1", CubeListBuilder.create().texOffs(538, 85).addBox(-8.0F, -32.0F, -3.0F, 16.0F, 64.0F, 13.0F, new CubeDeformation(0.96F)).texOffs(466, 164)
				.addBox(-8.5F, -32.0F, 10.0F, 17.0F, 64.0F, 10.0F, new CubeDeformation(0.57F)).texOffs(540, 239).addBox(-8.0F, -31.0F, 20.0F, 16.0F, 62.0F, 10.0F, new CubeDeformation(0.96F)),
				PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.5236F));
		osso(p, "corpo5", "corpo5_r2", CubeListBuilder.create().texOffs(64, 0).addBox(-9.5F, -35.0F, -3.0F, 19.0F, 70.0F, 13.0F, new CubeDeformation(0.43F)).texOffs(614, 0).addBox(-10.0F, -35.0F, 10.0F, 20.0F, 70.0F, 10.0F, new CubeDeformation(0.0F))
				.texOffs(124, 85).addBox(-9.0F, -34.0F, 20.0F, 18.0F, 68.0F, 10.0F, new CubeDeformation(0.33F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 1.0472F));
		osso(p, "corpo5", "corpo5_r3", CubeListBuilder.create().texOffs(0, 0).addBox(-9.5F, -36.0F, -3.0F, 19.0F, 72.0F, 13.0F, new CubeDeformation(0.89F)).texOffs(254, 0).addBox(-9.5F, -36.0F, 10.0F, 19.0F, 72.0F, 10.0F, new CubeDeformation(0.44F))
				.texOffs(966, 0).addBox(-9.0F, -35.0F, 20.0F, 18.0F, 70.0F, 10.0F, new CubeDeformation(0.73F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 1.5708F));
		osso(p, "corpo5", "corpo5_r4", CubeListBuilder.create().texOffs(128, 0).addBox(-9.5F, -35.0F, -3.0F, 19.0F, 70.0F, 13.0F, new CubeDeformation(0.43F)).texOffs(674, 0)
				.addBox(-10.0F, -35.0F, 10.0F, 20.0F, 70.0F, 10.0F, new CubeDeformation(0.0F)).texOffs(180, 85).addBox(-9.0F, -34.0F, 20.0F, 18.0F, 68.0F, 10.0F, new CubeDeformation(0.33F)),
				PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 2.0944F));
		osso(p, "corpo5", "corpo5_r5", CubeListBuilder.create().texOffs(596, 85).addBox(-8.0F, -32.0F, -3.0F, 16.0F, 64.0F, 13.0F, new CubeDeformation(0.96F)).texOffs(520, 164)
				.addBox(-8.5F, -32.0F, 10.0F, 17.0F, 64.0F, 10.0F, new CubeDeformation(0.57F)).texOffs(592, 239).addBox(-8.0F, -31.0F, 20.0F, 16.0F, 62.0F, 10.0F, new CubeDeformation(0.96F)),
				PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 2.618F));
		osso(p, "corpo5", "corpo6",
				CubeListBuilder.create().texOffs(842, 164).addBox(-8.0F, -30.0F, -3.0F, 16.0F, 60.0F, 13.0F, new CubeDeformation(0.21F)).texOffs(956, 312).addBox(-8.0F, -29.0F, 10.0F, 16.0F, 58.0F, 10.0F, new CubeDeformation(0.4F)).texOffs(968, 383)
						.addBox(-7.5F, -28.0F, 20.0F, 15.0F, 56.0F, 10.0F, new CubeDeformation(0.61F)).texOffs(616, 955).addBox(-0.5F, -33.4956F, 0.0F, 1.0F, 8.0F, 23.0F, new CubeDeformation(0.0F)).texOffs(1002, 1044)
						.addBox(-1.0F, -33.4956F, 5.0F, 2.0F, 8.0F, 9.0F, new CubeDeformation(0.0F)).texOffs(840, 1163).addBox(-2.0F, -33.4956F, 6.0F, 4.0F, 8.0F, 5.0F, new CubeDeformation(0.0F)).texOffs(852, 1017)
						.addBox(-0.5F, -41.4956F, 4.0F, 1.0F, 8.0F, 17.0F, new CubeDeformation(0.0F)).texOffs(318, 1163).addBox(-1.0F, -41.4956F, 11.0F, 2.0F, 8.0F, 6.0F, new CubeDeformation(0.0F)).texOffs(446, 1044)
						.addBox(-0.5F, -49.4956F, 10.0F, 1.0F, 8.0F, 15.0F, new CubeDeformation(0.0F)).texOffs(514, 1068).addBox(-0.5F, -57.4956F, 17.0F, 1.0F, 8.0F, 13.0F, new CubeDeformation(0.0F)),
				PartPose.offset(0.0F, 0.0F, 30.0F));
		osso(p, "corpo6", "corpo6_r1", CubeListBuilder.create().texOffs(0, 164).addBox(-8.5F, -31.0F, -3.0F, 17.0F, 62.0F, 13.0F, new CubeDeformation(0.19F)).texOffs(274, 312)
				.addBox(-8.0F, -30.0F, 10.0F, 16.0F, 60.0F, 10.0F, new CubeDeformation(0.35F)).texOffs(302, 383).addBox(-7.5F, -29.0F, 20.0F, 15.0F, 58.0F, 10.0F, new CubeDeformation(0.53F)),
				PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.5236F));
		osso(p, "corpo6", "corpo6_r2", CubeListBuilder.create().texOffs(0, 85).addBox(-9.0F, -33.0F, -3.0F, 18.0F, 66.0F, 13.0F, new CubeDeformation(0.49F)).texOffs(358, 164)
				.addBox(-8.5F, -32.0F, 10.0F, 17.0F, 64.0F, 10.0F, new CubeDeformation(0.57F)).texOffs(436, 239).addBox(-8.0F, -31.0F, 20.0F, 16.0F, 62.0F, 10.0F, new CubeDeformation(0.67F)),
				PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 1.0472F));
		osso(p, "corpo6", "corpo6_r3", CubeListBuilder.create().texOffs(428, 0).addBox(-9.0F, -34.0F, -3.0F, 18.0F, 68.0F, 13.0F, new CubeDeformation(0.85F)).texOffs(878, 85)
				.addBox(-8.5F, -33.0F, 10.0F, 17.0F, 66.0F, 10.0F, new CubeDeformation(0.88F)).texOffs(790, 164).addBox(-8.0F, -32.0F, 20.0F, 16.0F, 64.0F, 10.0F, new CubeDeformation(0.93F)),
				PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 1.5708F));
		osso(p, "corpo6", "corpo6_r4", CubeListBuilder.create().texOffs(62, 85).addBox(-9.0F, -33.0F, -3.0F, 18.0F, 66.0F, 13.0F, new CubeDeformation(0.49F)).texOffs(412, 164)
				.addBox(-8.5F, -32.0F, 10.0F, 17.0F, 64.0F, 10.0F, new CubeDeformation(0.57F)).texOffs(488, 239).addBox(-8.0F, -31.0F, 20.0F, 16.0F, 62.0F, 10.0F, new CubeDeformation(0.67F)),
				PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 2.0944F));
		osso(p, "corpo6", "corpo6_r5", CubeListBuilder.create().texOffs(60, 164).addBox(-8.5F, -31.0F, -3.0F, 17.0F, 62.0F, 13.0F, new CubeDeformation(0.19F)).texOffs(326, 312)
				.addBox(-8.0F, -30.0F, 10.0F, 16.0F, 60.0F, 10.0F, new CubeDeformation(0.35F)).texOffs(352, 383).addBox(-7.5F, -29.0F, 20.0F, 15.0F, 58.0F, 10.0F, new CubeDeformation(0.53F)),
				PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 2.618F));
		osso(p, "corpo6", "corpo7", CubeListBuilder.create().texOffs(510, 383).addBox(-7.0F, -27.0F, -3.0F, 14.0F, 54.0F, 13.0F, new CubeDeformation(0.9F)).texOffs(602, 451)
				.addBox(-7.5F, -27.0F, 10.0F, 15.0F, 54.0F, 10.0F, new CubeDeformation(0.35F)).texOffs(652, 451).addBox(-7.5F, -27.0F, 20.0F, 15.0F, 54.0F, 10.0F, new CubeDeformation(0.04F)), PartPose.offset(0.0F, 0.0F, 30.0F));
		osso(p, "corpo7", "corpo7_r1", CubeListBuilder.create().texOffs(848, 312).addBox(-7.0F, -28.0F, -3.0F, 14.0F, 56.0F, 13.0F, new CubeDeformation(0.79F)).texOffs(868, 383)
				.addBox(-7.5F, -28.0F, 10.0F, 15.0F, 56.0F, 10.0F, new CubeDeformation(0.22F)).texOffs(798, 451).addBox(-7.0F, -27.0F, 20.0F, 14.0F, 54.0F, 10.0F, new CubeDeformation(0.9F)),
				PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.5236F));
		osso(p, "corpo7", "corpo7_r2", CubeListBuilder.create().texOffs(956, 164).addBox(-7.5F, -30.0F, -3.0F, 15.0F, 60.0F, 13.0F, new CubeDeformation(0.86F)).texOffs(972, 239)
				.addBox(-8.0F, -30.0F, 10.0F, 16.0F, 60.0F, 10.0F, new CubeDeformation(0.24F)).texOffs(202, 383).addBox(-7.5F, -29.0F, 20.0F, 15.0F, 58.0F, 10.0F, new CubeDeformation(0.88F)),
				PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 1.0472F));
		osso(p, "corpo7", "corpo7_r3", CubeListBuilder.create().texOffs(292, 85).addBox(-9.0F, -32.0F, -3.0F, 18.0F, 64.0F, 13.0F, new CubeDeformation(0.08F)).texOffs(112, 239)
				.addBox(-8.5F, -31.0F, 10.0F, 17.0F, 62.0F, 10.0F, new CubeDeformation(0.42F)).texOffs(166, 239).addBox(-8.5F, -31.0F, 20.0F, 17.0F, 62.0F, 10.0F, new CubeDeformation(0.05F)),
				PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 1.5708F));
		osso(p, "corpo7", "corpo7_r4", CubeListBuilder.create().texOffs(0, 239).addBox(-7.5F, -30.0F, -3.0F, 15.0F, 60.0F, 13.0F, new CubeDeformation(0.86F)).texOffs(222, 312)
				.addBox(-8.0F, -30.0F, 10.0F, 16.0F, 60.0F, 10.0F, new CubeDeformation(0.24F)).texOffs(252, 383).addBox(-7.5F, -29.0F, 20.0F, 15.0F, 58.0F, 10.0F, new CubeDeformation(0.88F)),
				PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 2.0944F));
		osso(p, "corpo7", "corpo7_r5", CubeListBuilder.create().texOffs(902, 312).addBox(-7.0F, -28.0F, -3.0F, 14.0F, 56.0F, 13.0F, new CubeDeformation(0.79F)).texOffs(918, 383)
				.addBox(-7.5F, -28.0F, 10.0F, 15.0F, 56.0F, 10.0F, new CubeDeformation(0.22F)).texOffs(846, 451).addBox(-7.0F, -27.0F, 20.0F, 14.0F, 54.0F, 10.0F, new CubeDeformation(0.9F)),
				PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 2.618F));
		osso(p, "corpo7", "corpo8", CubeListBuilder.create().texOffs(398, 451).addBox(-6.5F, -26.0F, -3.0F, 13.0F, 52.0F, 13.0F, new CubeDeformation(0.92F)).texOffs(340, 517)
				.addBox(-7.0F, -26.0F, 10.0F, 14.0F, 52.0F, 10.0F, new CubeDeformation(0.29F)).texOffs(732, 517).addBox(-7.0F, -25.0F, 20.0F, 14.0F, 50.0F, 10.0F, new CubeDeformation(0.2F)), PartPose.offset(0.0F, 0.0F, 30.0F));
		osso(p, "corpo8", "corpo8_r1", CubeListBuilder.create().texOffs(402, 383).addBox(-7.0F, -27.0F, -3.0F, 14.0F, 54.0F, 13.0F, new CubeDeformation(0.76F)).texOffs(502, 451)
				.addBox(-7.5F, -27.0F, 10.0F, 15.0F, 54.0F, 10.0F, new CubeDeformation(0.11F)).texOffs(780, 517).addBox(-6.5F, -25.0F, 20.0F, 13.0F, 50.0F, 10.0F, new CubeDeformation(0.95F)),
				PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.5236F));
		osso(p, "corpo8", "corpo8_r2", CubeListBuilder.create().texOffs(916, 239).addBox(-7.5F, -29.0F, -3.0F, 15.0F, 58.0F, 13.0F, new CubeDeformation(0.73F)).texOffs(250, 451)
				.addBox(-7.0F, -28.0F, 10.0F, 14.0F, 56.0F, 10.0F, new CubeDeformation(0.99F)).texOffs(702, 451).addBox(-7.0F, -27.0F, 20.0F, 14.0F, 54.0F, 10.0F, new CubeDeformation(0.66F)),
				PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 1.0472F));
	}

	private static void parte2(Map<String, PartDefinition> p) {
		osso(p, "corpo8", "corpo8_r3", CubeListBuilder.create().texOffs(900, 164).addBox(-7.5F, -30.0F, -3.0F, 15.0F, 60.0F, 13.0F, new CubeDeformation(0.89F)).texOffs(168, 312)
				.addBox(-8.5F, -30.0F, 10.0F, 17.0F, 60.0F, 10.0F, new CubeDeformation(0.08F)).texOffs(818, 383).addBox(-7.5F, -28.0F, 20.0F, 15.0F, 56.0F, 10.0F, new CubeDeformation(0.66F)),
				PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 1.5708F));
		osso(p, "corpo8", "corpo8_r4", CubeListBuilder.create().texOffs(0, 312).addBox(-7.5F, -29.0F, -3.0F, 15.0F, 58.0F, 13.0F, new CubeDeformation(0.73F)).texOffs(298, 451)
				.addBox(-7.0F, -28.0F, 10.0F, 14.0F, 56.0F, 10.0F, new CubeDeformation(0.99F)).texOffs(750, 451).addBox(-7.0F, -27.0F, 20.0F, 14.0F, 54.0F, 10.0F, new CubeDeformation(0.66F)),
				PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 2.0944F));
		osso(p, "corpo8", "corpo8_r5", CubeListBuilder.create().texOffs(456, 383).addBox(-7.0F, -27.0F, -3.0F, 14.0F, 54.0F, 13.0F, new CubeDeformation(0.76F)).texOffs(552, 451)
				.addBox(-7.5F, -27.0F, 10.0F, 15.0F, 54.0F, 10.0F, new CubeDeformation(0.11F)).texOffs(826, 517).addBox(-6.5F, -25.0F, 20.0F, 13.0F, 50.0F, 10.0F, new CubeDeformation(0.95F)),
				PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 2.618F));
		osso(p, "corpo8", "nadadeira_tras_esq1",
				CubeListBuilder.create().texOffs(456, 694).addBox(-8.0F, -0.5F, -9.0F, 8.0F, 1.0F, 49.0F, new CubeDeformation(0.0F)).texOffs(548, 920).addBox(-8.0F, -2.5F, -7.0F, 8.0F, 5.0F, 28.0F, new CubeDeformation(0.0F)).texOffs(616, 1017)
						.addBox(-8.0F, -4.5F, -5.0F, 8.0F, 9.0F, 16.0F, new CubeDeformation(0.0F)).texOffs(122, 746).addBox(-16.0F, -0.5F, -8.0F, 8.0F, 1.0F, 46.0F, new CubeDeformation(0.0F)).texOffs(664, 955)
						.addBox(-16.0F, -2.0F, -5.0F, 8.0F, 4.0F, 26.0F, new CubeDeformation(0.0F)).texOffs(0, 1044).addBox(-16.0F, -4.0F, -4.0F, 8.0F, 8.0F, 16.0F, new CubeDeformation(0.0F)).texOffs(912, 746)
						.addBox(-24.0F, -0.5F, -6.0F, 8.0F, 1.0F, 44.0F, new CubeDeformation(0.0F)).texOffs(118, 987).addBox(-24.0F, -2.0F, -3.0F, 8.0F, 4.0F, 25.0F, new CubeDeformation(0.0F)).texOffs(578, 1044)
						.addBox(-24.0F, -4.0F, -1.0F, 8.0F, 8.0F, 14.0F, new CubeDeformation(0.0F)).texOffs(916, 794).addBox(-32.0F, -0.5F, -3.0F, 8.0F, 1.0F, 41.0F, new CubeDeformation(0.0F)).texOffs(64, 1017)
						.addBox(-32.0F, -2.0F, 0.0F, 8.0F, 4.0F, 23.0F, new CubeDeformation(0.0F)).texOffs(636, 1068).addBox(-32.0F, -3.5F, 2.0F, 8.0F, 7.0F, 13.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-22.0F, 10.0F, 8.0F, 0.0F, 0.1745F, -0.2793F));
		osso(p, "nadadeira_tras_esq1", "nadadeira_tras_esq2",
				CubeListBuilder.create().texOffs(108, 839).addBox(-8.0F, -0.5F, -8.1984F, 8.0F, 1.0F, 40.0F, new CubeDeformation(0.0F)).texOffs(888, 1017).addBox(-8.0F, -1.5F, -4.1984F, 8.0F, 3.0F, 21.0F, new CubeDeformation(0.0F)).texOffs(388, 1110)
						.addBox(-8.0F, -3.0F, -2.1984F, 8.0F, 6.0F, 12.0F, new CubeDeformation(0.0F)).texOffs(580, 839).addBox(-16.0F, -0.5F, -5.1984F, 8.0F, 1.0F, 39.0F, new CubeDeformation(0.0F)).texOffs(478, 1044)
						.addBox(-16.0F, -1.5F, 0.8016F, 8.0F, 3.0F, 19.0F, new CubeDeformation(0.0F)).texOffs(206, 1129).addBox(-16.0F, -3.0F, 1.8016F, 8.0F, 6.0F, 11.0F, new CubeDeformation(0.0F)).texOffs(158, 881)
						.addBox(-24.0F, -0.5F, -0.1984F, 8.0F, 1.0F, 37.0F, new CubeDeformation(0.0F)).texOffs(542, 1068).addBox(-24.0F, -1.5F, 5.8016F, 8.0F, 3.0F, 17.0F, new CubeDeformation(0.0F)).texOffs(238, 1147)
						.addBox(-24.0F, -2.5F, 6.8016F, 8.0F, 5.0F, 10.0F, new CubeDeformation(0.0F)).texOffs(310, 881).addBox(-32.0F, -0.5F, 4.8016F, 8.0F, 1.0F, 36.0F, new CubeDeformation(0.0F)).texOffs(298, 1110)
						.addBox(-32.0F, -1.0F, 10.8016F, 8.0F, 2.0F, 16.0F, new CubeDeformation(0.0F)).texOffs(428, 1163).addBox(-32.0F, -2.0F, 12.8016F, 8.0F, 4.0F, 9.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-32.0F, 0.0F, 8.1984F, 0.0F, 0.0F, -0.1047F));
		osso(p, "nadadeira_tras_esq2", "nadadeira_tras_esq3",
				CubeListBuilder.create().texOffs(746, 881).addBox(-8.0F, -0.5F, -8.6045F, 8.0F, 1.0F, 34.0F, new CubeDeformation(0.0F)).texOffs(74, 1129).addBox(-8.0F, -1.0F, -1.6045F, 8.0F, 2.0F, 15.0F, new CubeDeformation(0.0F)).texOffs(926, 1163)
						.addBox(-8.0F, -2.0F, -0.6045F, 8.0F, 4.0F, 8.0F, new CubeDeformation(0.0F)).texOffs(894, 920).addBox(-16.0F, -0.5F, -2.6045F, 8.0F, 1.0F, 31.0F, new CubeDeformation(0.0F)).texOffs(196, 1147)
						.addBox(-16.0F, -1.0F, 4.3955F, 8.0F, 2.0F, 13.0F, new CubeDeformation(0.0F)).texOffs(564, 987).addBox(-24.0F, -0.5F, 3.3955F, 8.0F, 1.0F, 27.0F, new CubeDeformation(0.0F)).texOffs(390, 1163)
						.addBox(-24.0F, -1.0F, 11.3955F, 8.0F, 2.0F, 11.0F, new CubeDeformation(0.0F)).texOffs(48, 1068).addBox(-32.0F, -0.5F, 10.3955F, 8.0F, 1.0F, 20.0F, new CubeDeformation(0.0F)).texOffs(620, 1177)
						.addBox(-32.0F, -1.0F, 18.3955F, 8.0F, 2.0F, 7.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-32.0F, 0.0F, 18.4061F, 0.0F, 0.0F, -0.1047F));
		osso(p, "nadadeira_tras_esq3", "nadadeira_tras_esq4", CubeListBuilder.create().texOffs(350, 1163).addBox(-8.0F, -0.5F, -8.4055F, 8.0F, 1.0F, 12.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-32.0F, 0.0F, 25.8009F, 0.0F, 0.0F, -0.1047F));
		osso(p, "corpo8", "nadadeira_tras_dir1",
				CubeListBuilder.create().texOffs(456, 694).mirror().addBox(0.0F, -0.5F, -9.0F, 8.0F, 1.0F, 49.0F, new CubeDeformation(0.0F)).mirror(false).texOffs(548, 920).mirror()
						.addBox(0.0F, -2.5F, -7.0F, 8.0F, 5.0F, 28.0F, new CubeDeformation(0.0F)).mirror(false).texOffs(616, 1017).mirror().addBox(0.0F, -4.5F, -5.0F, 8.0F, 9.0F, 16.0F, new CubeDeformation(0.0F)).mirror(false).texOffs(122, 746)
						.mirror().addBox(8.0F, -0.5F, -8.0F, 8.0F, 1.0F, 46.0F, new CubeDeformation(0.0F)).mirror(false).texOffs(664, 955).mirror().addBox(8.0F, -2.0F, -5.0F, 8.0F, 4.0F, 26.0F, new CubeDeformation(0.0F)).mirror(false)
						.texOffs(0, 1044).mirror().addBox(8.0F, -4.0F, -4.0F, 8.0F, 8.0F, 16.0F, new CubeDeformation(0.0F)).mirror(false).texOffs(912, 746).mirror().addBox(16.0F, -0.5F, -6.0F, 8.0F, 1.0F, 44.0F, new CubeDeformation(0.0F))
						.mirror(false).texOffs(118, 987).mirror().addBox(16.0F, -2.0F, -3.0F, 8.0F, 4.0F, 25.0F, new CubeDeformation(0.0F)).mirror(false).texOffs(578, 1044).mirror()
						.addBox(16.0F, -4.0F, -1.0F, 8.0F, 8.0F, 14.0F, new CubeDeformation(0.0F)).mirror(false).texOffs(916, 794).mirror().addBox(24.0F, -0.5F, -3.0F, 8.0F, 1.0F, 41.0F, new CubeDeformation(0.0F)).mirror(false).texOffs(64, 1017)
						.mirror().addBox(24.0F, -2.0F, 0.0F, 8.0F, 4.0F, 23.0F, new CubeDeformation(0.0F)).mirror(false).texOffs(636, 1068).mirror().addBox(24.0F, -3.5F, 2.0F, 8.0F, 7.0F, 13.0F, new CubeDeformation(0.0F)).mirror(false),
				PartPose.offsetAndRotation(22.0F, 10.0F, 8.0F, 0.0F, -0.1745F, 0.2793F));
		osso(p, "nadadeira_tras_dir1", "nadadeira_tras_dir2",
				CubeListBuilder.create().texOffs(108, 839).mirror().addBox(0.0F, -0.5F, -8.1984F, 8.0F, 1.0F, 40.0F, new CubeDeformation(0.0F)).mirror(false).texOffs(888, 1017).mirror()
						.addBox(0.0F, -1.5F, -4.1984F, 8.0F, 3.0F, 21.0F, new CubeDeformation(0.0F)).mirror(false).texOffs(388, 1110).mirror().addBox(0.0F, -3.0F, -2.1984F, 8.0F, 6.0F, 12.0F, new CubeDeformation(0.0F)).mirror(false).texOffs(580, 839)
						.mirror().addBox(8.0F, -0.5F, -5.1984F, 8.0F, 1.0F, 39.0F, new CubeDeformation(0.0F)).mirror(false).texOffs(478, 1044).mirror().addBox(8.0F, -1.5F, 0.8016F, 8.0F, 3.0F, 19.0F, new CubeDeformation(0.0F)).mirror(false)
						.texOffs(206, 1129).mirror().addBox(8.0F, -3.0F, 1.8016F, 8.0F, 6.0F, 11.0F, new CubeDeformation(0.0F)).mirror(false).texOffs(158, 881).mirror().addBox(16.0F, -0.5F, -0.1984F, 8.0F, 1.0F, 37.0F, new CubeDeformation(0.0F))
						.mirror(false).texOffs(542, 1068).mirror().addBox(16.0F, -1.5F, 5.8016F, 8.0F, 3.0F, 17.0F, new CubeDeformation(0.0F)).mirror(false).texOffs(238, 1147).mirror()
						.addBox(16.0F, -2.5F, 6.8016F, 8.0F, 5.0F, 10.0F, new CubeDeformation(0.0F)).mirror(false).texOffs(310, 881).mirror().addBox(24.0F, -0.5F, 4.8016F, 8.0F, 1.0F, 36.0F, new CubeDeformation(0.0F)).mirror(false).texOffs(298, 1110)
						.mirror().addBox(24.0F, -1.0F, 10.8016F, 8.0F, 2.0F, 16.0F, new CubeDeformation(0.0F)).mirror(false).texOffs(428, 1163).mirror().addBox(24.0F, -2.0F, 12.8016F, 8.0F, 4.0F, 9.0F, new CubeDeformation(0.0F)).mirror(false),
				PartPose.offsetAndRotation(32.0F, 0.0F, 8.1984F, 0.0F, 0.0F, 0.1047F));
		osso(p, "nadadeira_tras_dir2", "nadadeira_tras_dir3", CubeListBuilder.create().texOffs(746, 881).mirror().addBox(0.0F, -0.5F, -8.6045F, 8.0F, 1.0F, 34.0F, new CubeDeformation(0.0F)).mirror(false).texOffs(74, 1129).mirror()
				.addBox(0.0F, -1.0F, -1.6045F, 8.0F, 2.0F, 15.0F, new CubeDeformation(0.0F)).mirror(false).texOffs(926, 1163).mirror().addBox(0.0F, -2.0F, -0.6045F, 8.0F, 4.0F, 8.0F, new CubeDeformation(0.0F)).mirror(false).texOffs(894, 920).mirror()
				.addBox(8.0F, -0.5F, -2.6045F, 8.0F, 1.0F, 31.0F, new CubeDeformation(0.0F)).mirror(false).texOffs(196, 1147).mirror().addBox(8.0F, -1.0F, 4.3955F, 8.0F, 2.0F, 13.0F, new CubeDeformation(0.0F)).mirror(false).texOffs(564, 987).mirror()
				.addBox(16.0F, -0.5F, 3.3955F, 8.0F, 1.0F, 27.0F, new CubeDeformation(0.0F)).mirror(false).texOffs(390, 1163).mirror().addBox(16.0F, -1.0F, 11.3955F, 8.0F, 2.0F, 11.0F, new CubeDeformation(0.0F)).mirror(false).texOffs(48, 1068)
				.mirror().addBox(24.0F, -0.5F, 10.3955F, 8.0F, 1.0F, 20.0F, new CubeDeformation(0.0F)).mirror(false).texOffs(620, 1177).mirror().addBox(24.0F, -1.0F, 18.3955F, 8.0F, 2.0F, 7.0F, new CubeDeformation(0.0F)).mirror(false),
				PartPose.offsetAndRotation(32.0F, 0.0F, 18.4061F, 0.0F, 0.0F, 0.1047F));
		osso(p, "nadadeira_tras_dir3", "nadadeira_tras_dir4", CubeListBuilder.create().texOffs(350, 1163).mirror().addBox(0.0F, -0.5F, -8.4055F, 8.0F, 1.0F, 12.0F, new CubeDeformation(0.0F)).mirror(false),
				PartPose.offsetAndRotation(32.0F, 0.0F, 25.8009F, 0.0F, 0.0F, 0.1047F));
		osso(p, "corpo8", "corpo9",
				CubeListBuilder.create().texOffs(132, 581).addBox(-6.0F, -23.0F, -3.0F, 12.0F, 46.0F, 13.0F, new CubeDeformation(0.78F)).texOffs(296, 640).addBox(-6.0F, -22.0F, 10.0F, 12.0F, 44.0F, 10.0F, new CubeDeformation(0.19F)).texOffs(728, 694)
						.addBox(-5.0F, -20.0F, 20.0F, 10.0F, 40.0F, 10.0F, new CubeDeformation(0.59F)).texOffs(568, 955).addBox(-0.5F, -27.5047F, 0.0F, 1.0F, 8.0F, 23.0F, new CubeDeformation(0.0F)).texOffs(1002, 640)
						.addBox(-1.0F, -27.5047F, 6.0F, 2.0F, 8.0F, 9.0F, new CubeDeformation(0.0F)).texOffs(218, 1177).addBox(-2.0F, -27.5047F, 8.0F, 4.0F, 8.0F, 4.0F, new CubeDeformation(0.0F)).texOffs(518, 1017)
						.addBox(-0.5F, -35.5047F, 5.0F, 1.0F, 8.0F, 18.0F, new CubeDeformation(0.0F)).texOffs(816, 1017).addBox(-0.5F, -43.5047F, 13.0F, 1.0F, 8.0F, 17.0F, new CubeDeformation(0.0F)),
				PartPose.offset(0.0F, 0.0F, 30.0F));
		osso(p, "corpo9", "corpo9_r1", CubeListBuilder.create().texOffs(388, 517).addBox(-6.5F, -24.0F, -3.0F, 13.0F, 48.0F, 13.0F, new CubeDeformation(0.44F)).texOffs(428, 640)
				.addBox(-5.5F, -22.0F, 10.0F, 11.0F, 44.0F, 10.0F, new CubeDeformation(0.76F)).texOffs(914, 640).addBox(-6.0F, -21.0F, 20.0F, 12.0F, 42.0F, 10.0F, new CubeDeformation(0.05F)),
				PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.5236F));
		osso(p, "corpo9", "corpo9_r2", CubeListBuilder.create().texOffs(236, 517).addBox(-6.5F, -25.0F, -3.0F, 13.0F, 50.0F, 13.0F, new CubeDeformation(0.95F)).texOffs(240, 581)
				.addBox(-6.5F, -24.0F, 10.0F, 13.0F, 48.0F, 10.0F, new CubeDeformation(0.03F)).texOffs(340, 640).addBox(-6.0F, -22.0F, 20.0F, 12.0F, 44.0F, 10.0F, new CubeDeformation(0.09F)),
				PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 1.0472F));
		osso(p, "corpo9", "corpo9_r3", CubeListBuilder.create().texOffs(346, 451).addBox(-6.5F, -26.0F, -3.0F, 13.0F, 52.0F, 13.0F, new CubeDeformation(0.82F)).texOffs(332, 581)
				.addBox(-6.0F, -24.0F, 10.0F, 12.0F, 48.0F, 10.0F, new CubeDeformation(0.75F)).texOffs(512, 640).addBox(-5.5F, -22.0F, 20.0F, 11.0F, 44.0F, 10.0F, new CubeDeformation(0.67F)),
				PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 1.5708F));
		osso(p, "corpo9", "corpo9_r4", CubeListBuilder.create().texOffs(288, 517).addBox(-6.5F, -25.0F, -3.0F, 13.0F, 50.0F, 13.0F, new CubeDeformation(0.95F)).texOffs(286, 581)
				.addBox(-6.5F, -24.0F, 10.0F, 13.0F, 48.0F, 10.0F, new CubeDeformation(0.03F)).texOffs(384, 640).addBox(-6.0F, -22.0F, 20.0F, 12.0F, 44.0F, 10.0F, new CubeDeformation(0.09F)),
				PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 2.0944F));
		osso(p, "corpo9", "corpo9_r5", CubeListBuilder.create().texOffs(440, 517).addBox(-6.5F, -24.0F, -3.0F, 13.0F, 48.0F, 13.0F, new CubeDeformation(0.44F)).texOffs(470, 640)
				.addBox(-5.5F, -22.0F, 10.0F, 11.0F, 44.0F, 10.0F, new CubeDeformation(0.76F)).texOffs(958, 640).addBox(-6.0F, -21.0F, 20.0F, 12.0F, 42.0F, 10.0F, new CubeDeformation(0.05F)),
				PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 2.618F));
		osso(p, "corpo9", "corpo10", CubeListBuilder.create().texOffs(318, 694).addBox(-5.0F, -19.0F, -3.0F, 10.0F, 38.0F, 13.0F, new CubeDeformation(0.12F)).texOffs(614, 794)
				.addBox(-4.0F, -17.0F, 10.0F, 8.0F, 34.0F, 10.0F, new CubeDeformation(0.93F)).texOffs(500, 794).addBox(-4.5F, -17.0F, 20.0F, 9.0F, 34.0F, 10.0F, new CubeDeformation(0.18F)), PartPose.offset(0.0F, 0.0F, 30.0F));
		osso(p, "corpo10", "corpo10_r1", CubeListBuilder.create().texOffs(364, 694).addBox(-5.0F, -19.0F, -3.0F, 10.0F, 38.0F, 13.0F, new CubeDeformation(0.49F)).texOffs(754, 746)
				.addBox(-5.0F, -18.0F, 10.0F, 10.0F, 36.0F, 10.0F, new CubeDeformation(0.23F)).texOffs(538, 794).addBox(-4.5F, -17.0F, 20.0F, 9.0F, 34.0F, 10.0F, new CubeDeformation(0.43F)),
				PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.5236F));
		osso(p, "corpo10", "corpo10_r2", CubeListBuilder.create().texOffs(772, 640).addBox(-5.5F, -20.0F, -3.0F, 11.0F, 40.0F, 13.0F, new CubeDeformation(0.3F)).texOffs(986, 85)
				.addBox(-4.5F, -18.0F, 10.0F, 9.0F, 36.0F, 10.0F, new CubeDeformation(0.86F)).texOffs(650, 794).addBox(-4.0F, -17.0F, 20.0F, 8.0F, 34.0F, 10.0F, new CubeDeformation(0.96F)),
				PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 1.0472F));
		osso(p, "corpo10", "corpo10_r3", CubeListBuilder.create().texOffs(868, 640).addBox(-5.0F, -20.0F, -3.0F, 10.0F, 40.0F, 13.0F, new CubeDeformation(0.75F)).texOffs(82, 746)
				.addBox(-5.0F, -19.0F, 10.0F, 10.0F, 38.0F, 10.0F, new CubeDeformation(0.21F)).texOffs(834, 746).addBox(-5.0F, -18.0F, 20.0F, 10.0F, 36.0F, 10.0F, new CubeDeformation(0.24F)),
				PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 1.5708F));
		osso(p, "corpo10", "corpo10_r4", CubeListBuilder.create().texOffs(820, 640).addBox(-5.5F, -20.0F, -3.0F, 11.0F, 40.0F, 13.0F, new CubeDeformation(0.3F)).texOffs(874, 746)
				.addBox(-4.5F, -18.0F, 10.0F, 9.0F, 36.0F, 10.0F, new CubeDeformation(0.86F)).texOffs(686, 794).addBox(-4.0F, -17.0F, 20.0F, 8.0F, 34.0F, 10.0F, new CubeDeformation(0.96F)),
				PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 2.0944F));
		osso(p, "corpo10", "corpo10_r5", CubeListBuilder.create().texOffs(410, 694).addBox(-5.0F, -19.0F, -3.0F, 10.0F, 38.0F, 13.0F, new CubeDeformation(0.49F)).texOffs(794, 746)
				.addBox(-5.0F, -18.0F, 10.0F, 10.0F, 36.0F, 10.0F, new CubeDeformation(0.23F)).texOffs(576, 794).addBox(-4.5F, -17.0F, 20.0F, 9.0F, 34.0F, 10.0F, new CubeDeformation(0.43F)),
				PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 2.618F));
		osso(p, "corpo10", "corpo11", CubeListBuilder.create().texOffs(168, 794).addBox(-4.0F, -16.0F, -3.0F, 8.0F, 32.0F, 13.0F, new CubeDeformation(0.97F)).texOffs(0, 839).addBox(-4.0F, -16.0F, 10.0F, 8.0F, 32.0F, 10.0F, new CubeDeformation(0.4F))
				.texOffs(806, 839).addBox(-4.0F, -15.0F, 20.0F, 8.0F, 30.0F, 10.0F, new CubeDeformation(0.29F)), PartPose.offset(0.0F, 0.0F, 30.0F));
		osso(p, "corpo11", "corpo11_r1", CubeListBuilder.create().texOffs(434, 746).addBox(-4.5F, -17.0F, -3.0F, 9.0F, 34.0F, 13.0F, new CubeDeformation(0.2F)).texOffs(36, 839)
				.addBox(-4.0F, -16.0F, 10.0F, 8.0F, 32.0F, 10.0F, new CubeDeformation(0.6F)).texOffs(842, 839).addBox(-4.0F, -15.0F, 20.0F, 8.0F, 30.0F, 10.0F, new CubeDeformation(0.43F)),
				PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.5236F));
		osso(p, "corpo11", "corpo11_r2", CubeListBuilder.create().texOffs(522, 746).addBox(-4.0F, -17.0F, -3.0F, 8.0F, 34.0F, 13.0F, new CubeDeformation(0.7F)).texOffs(386, 794)
				.addBox(-4.5F, -17.0F, 10.0F, 9.0F, 34.0F, 10.0F, new CubeDeformation(0.03F)).texOffs(990, 451).addBox(-3.5F, -15.0F, 20.0F, 7.0F, 30.0F, 10.0F, new CubeDeformation(0.74F)),
				PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 1.0472F));
		osso(p, "corpo11", "corpo11_r3", CubeListBuilder.create().texOffs(564, 746).addBox(-4.0F, -17.0F, -3.0F, 8.0F, 34.0F, 13.0F, new CubeDeformation(0.96F)).texOffs(424, 794)
				.addBox(-4.5F, -17.0F, 10.0F, 9.0F, 34.0F, 10.0F, new CubeDeformation(0.26F)).texOffs(914, 839).addBox(-3.5F, -15.0F, 20.0F, 7.0F, 30.0F, 10.0F, new CubeDeformation(0.89F)),
				PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 1.5708F));
		osso(p, "corpo11", "corpo11_r4", CubeListBuilder.create().texOffs(606, 746).addBox(-4.0F, -17.0F, -3.0F, 8.0F, 34.0F, 13.0F, new CubeDeformation(0.7F)).texOffs(462, 794)
				.addBox(-4.5F, -17.0F, 10.0F, 9.0F, 34.0F, 10.0F, new CubeDeformation(0.03F)).texOffs(948, 839).addBox(-3.5F, -15.0F, 20.0F, 7.0F, 30.0F, 10.0F, new CubeDeformation(0.74F)),
				PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 2.0944F));
		osso(p, "corpo11", "corpo11_r5", CubeListBuilder.create().texOffs(478, 746).addBox(-4.5F, -17.0F, -3.0F, 9.0F, 34.0F, 13.0F, new CubeDeformation(0.2F)).texOffs(72, 839)
				.addBox(-4.0F, -16.0F, 10.0F, 8.0F, 32.0F, 10.0F, new CubeDeformation(0.6F)).texOffs(878, 839).addBox(-4.0F, -15.0F, 20.0F, 8.0F, 30.0F, 10.0F, new CubeDeformation(0.43F)),
				PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 2.618F));
		osso(p, "corpo11", "corpo12",
				CubeListBuilder.create().texOffs(982, 839).addBox(-3.0F, -13.0F, -3.0F, 6.0F, 26.0F, 13.0F, new CubeDeformation(0.9F)).texOffs(356, 920).addBox(-3.0F, -12.0F, 10.0F, 6.0F, 24.0F, 10.0F, new CubeDeformation(0.48F)).texOffs(192, 955)
						.addBox(-3.0F, -11.0F, 20.0F, 6.0F, 22.0F, 10.0F, new CubeDeformation(0.29F)).texOffs(520, 955).addBox(-0.5F, -19.0843F, 0.0F, 1.0F, 8.0F, 23.0F, new CubeDeformation(0.0F)).texOffs(770, 1147)
						.addBox(-1.0F, -19.0843F, 9.0F, 2.0F, 8.0F, 7.0F, new CubeDeformation(0.0F)).texOffs(488, 1177).addBox(-2.0F, -19.0843F, 10.0F, 4.0F, 8.0F, 3.0F, new CubeDeformation(0.0F)).texOffs(178, 1017)
						.addBox(-0.5F, -27.0843F, 8.0F, 1.0F, 8.0F, 19.0F, new CubeDeformation(0.0F)).texOffs(274, 1110).addBox(-0.5F, -35.0843F, 19.0F, 1.0F, 8.0F, 11.0F, new CubeDeformation(0.0F)),
				PartPose.offset(0.0F, 0.0F, 30.0F));
		osso(p, "corpo12", "corpo12_r1", CubeListBuilder.create().texOffs(82, 881).addBox(-3.0F, -13.0F, -3.0F, 6.0F, 26.0F, 13.0F, new CubeDeformation(0.96F)).texOffs(388, 920)
				.addBox(-3.0F, -12.0F, 10.0F, 6.0F, 24.0F, 10.0F, new CubeDeformation(0.46F)).texOffs(224, 955).addBox(-3.0F, -11.0F, 20.0F, 6.0F, 22.0F, 10.0F, new CubeDeformation(0.2F)),
				PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.5236F));
		osso(p, "corpo12", "corpo12_r2", CubeListBuilder.create().texOffs(454, 839).addBox(-4.0F, -14.0F, -3.0F, 8.0F, 28.0F, 13.0F, new CubeDeformation(0.11F)).texOffs(420, 920)
				.addBox(-3.0F, -12.0F, 10.0F, 6.0F, 24.0F, 10.0F, new CubeDeformation(0.44F)).texOffs(256, 955).addBox(-3.0F, -11.0F, 20.0F, 6.0F, 22.0F, 10.0F, new CubeDeformation(0.05F)),
				PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 1.0472F));
		osso(p, "corpo12", "corpo12_r3", CubeListBuilder.create().texOffs(496, 839).addBox(-4.0F, -14.0F, -3.0F, 8.0F, 28.0F, 13.0F, new CubeDeformation(0.18F)).texOffs(452, 920)
				.addBox(-3.0F, -12.0F, 10.0F, 6.0F, 24.0F, 10.0F, new CubeDeformation(0.43F)).texOffs(90, 987).addBox(-2.0F, -10.0F, 20.0F, 4.0F, 20.0F, 10.0F, new CubeDeformation(0.97F)),
				PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 1.5708F));
		osso(p, "corpo12", "corpo12_r4", CubeListBuilder.create().texOffs(538, 839).addBox(-4.0F, -14.0F, -3.0F, 8.0F, 28.0F, 13.0F, new CubeDeformation(0.11F)).texOffs(484, 920)
				.addBox(-3.0F, -12.0F, 10.0F, 6.0F, 24.0F, 10.0F, new CubeDeformation(0.44F)).texOffs(288, 955).addBox(-3.0F, -11.0F, 20.0F, 6.0F, 22.0F, 10.0F, new CubeDeformation(0.05F)),
				PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 2.0944F));
		osso(p, "corpo12", "corpo12_r5", CubeListBuilder.create().texOffs(120, 881).addBox(-3.0F, -13.0F, -3.0F, 6.0F, 26.0F, 13.0F, new CubeDeformation(0.96F)).texOffs(516, 920)
				.addBox(-3.0F, -12.0F, 10.0F, 6.0F, 24.0F, 10.0F, new CubeDeformation(0.46F)).texOffs(320, 955).addBox(-3.0F, -11.0F, 20.0F, 6.0F, 22.0F, 10.0F, new CubeDeformation(0.2F)),
				PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 2.618F));
		osso(p, "corpo12", "corpo13", CubeListBuilder.create().texOffs(678, 920).addBox(-2.5F, -10.0F, -3.0F, 5.0F, 20.0F, 13.0F, new CubeDeformation(0.59F)).texOffs(0, 987).addBox(-2.5F, -10.0F, 10.0F, 5.0F, 20.0F, 10.0F, new CubeDeformation(0.39F))
				.texOffs(892, 987).addBox(-2.0F, -9.0F, 20.0F, 4.0F, 18.0F, 10.0F, new CubeDeformation(0.72F)), PartPose.offset(0.0F, 0.0F, 30.0F));
		osso(p, "corpo13", "corpo13_r1", CubeListBuilder.create().texOffs(714, 920).addBox(-2.5F, -10.0F, -3.0F, 5.0F, 20.0F, 13.0F, new CubeDeformation(0.46F)).texOffs(30, 987)
				.addBox(-2.5F, -10.0F, 10.0F, 5.0F, 20.0F, 10.0F, new CubeDeformation(0.25F)).texOffs(920, 987).addBox(-2.0F, -9.0F, 20.0F, 4.0F, 18.0F, 10.0F, new CubeDeformation(0.56F)),
				PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.5236F));
		osso(p, "corpo13", "corpo13_r2", CubeListBuilder.create().texOffs(750, 920).addBox(-2.5F, -10.0F, -3.0F, 5.0F, 20.0F, 13.0F, new CubeDeformation(0.22F)).texOffs(808, 987)
				.addBox(-2.0F, -9.0F, 10.0F, 4.0F, 18.0F, 10.0F, new CubeDeformation(0.99F)).texOffs(718, 987).addBox(-2.5F, -9.0F, 20.0F, 5.0F, 18.0F, 10.0F, new CubeDeformation(0.25F)),
				PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 1.0472F));
		osso(p, "corpo13", "corpo13_r3", CubeListBuilder.create().texOffs(786, 920).addBox(-2.5F, -10.0F, -3.0F, 5.0F, 20.0F, 13.0F, new CubeDeformation(0.11F)).texOffs(836, 987)
				.addBox(-2.0F, -9.0F, 10.0F, 4.0F, 18.0F, 10.0F, new CubeDeformation(0.87F)).texOffs(748, 987).addBox(-2.5F, -9.0F, 20.0F, 5.0F, 18.0F, 10.0F, new CubeDeformation(0.11F)),
				PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 1.5708F));
		osso(p, "corpo13", "corpo13_r4", CubeListBuilder.create().texOffs(822, 920).addBox(-2.5F, -10.0F, -3.0F, 5.0F, 20.0F, 13.0F, new CubeDeformation(0.22F)).texOffs(864, 987)
				.addBox(-2.0F, -9.0F, 10.0F, 4.0F, 18.0F, 10.0F, new CubeDeformation(0.99F)).texOffs(778, 987).addBox(-2.5F, -9.0F, 20.0F, 5.0F, 18.0F, 10.0F, new CubeDeformation(0.25F)),
				PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 2.0944F));
	}

	private static void parte3(Map<String, PartDefinition> p) {
		osso(p, "corpo13", "corpo13_r5", CubeListBuilder.create().texOffs(858, 920).addBox(-2.5F, -10.0F, -3.0F, 5.0F, 20.0F, 13.0F, new CubeDeformation(0.46F)).texOffs(60, 987)
				.addBox(-2.5F, -10.0F, 10.0F, 5.0F, 20.0F, 10.0F, new CubeDeformation(0.25F)).texOffs(948, 987).addBox(-2.0F, -9.0F, 20.0F, 4.0F, 18.0F, 10.0F, new CubeDeformation(0.56F)),
				PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 2.618F));
		osso(p, "corpo13", "corpo14", CubeListBuilder.create().texOffs(532, 987).addBox(-1.5F, -8.0F, -3.0F, 3.0F, 16.0F, 13.0F, new CubeDeformation(0.73F)).texOffs(324, 1044)
				.addBox(-1.5F, -7.0F, 10.0F, 3.0F, 14.0F, 10.0F, new CubeDeformation(0.75F)).texOffs(296, 1044).addBox(-2.0F, -7.0F, 20.0F, 4.0F, 14.0F, 10.0F, new CubeDeformation(0.1F)), PartPose.offset(0.0F, 0.0F, 30.0F));
		osso(p, "corpo14", "corpo14_r1", CubeListBuilder.create().texOffs(396, 987).addBox(-2.0F, -8.0F, -3.0F, 4.0F, 16.0F, 13.0F, new CubeDeformation(0.52F)).texOffs(350, 1044)
				.addBox(-1.5F, -7.0F, 10.0F, 3.0F, 14.0F, 10.0F, new CubeDeformation(0.49F)).texOffs(0, 1068).addBox(-1.0F, -6.0F, 20.0F, 2.0F, 12.0F, 10.0F, new CubeDeformation(0.81F)),
				PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.5236F));
		osso(p, "corpo14", "corpo14_r2", CubeListBuilder.create().texOffs(430, 987).addBox(-2.0F, -8.0F, -3.0F, 4.0F, 16.0F, 13.0F, new CubeDeformation(0.15F)).texOffs(240, 1044)
				.addBox(-2.0F, -7.0F, 10.0F, 4.0F, 14.0F, 10.0F, new CubeDeformation(0.05F)).texOffs(924, 1044).addBox(-1.5F, -6.0F, 20.0F, 3.0F, 12.0F, 10.0F, new CubeDeformation(0.32F)),
				PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 1.0472F));
		osso(p, "corpo14", "corpo14_r3", CubeListBuilder.create().texOffs(218, 1017).addBox(-1.0F, -7.0F, -3.0F, 2.0F, 14.0F, 13.0F, new CubeDeformation(0.98F)).texOffs(1000, 955)
				.addBox(-1.0F, -6.0F, 10.0F, 2.0F, 12.0F, 10.0F, new CubeDeformation(0.85F)).texOffs(950, 1044).addBox(-1.5F, -6.0F, 20.0F, 3.0F, 12.0F, 10.0F, new CubeDeformation(0.11F)),
				PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 1.5708F));
		osso(p, "corpo14", "corpo14_r4", CubeListBuilder.create().texOffs(464, 987).addBox(-2.0F, -8.0F, -3.0F, 4.0F, 16.0F, 13.0F, new CubeDeformation(0.15F)).texOffs(268, 1044)
				.addBox(-2.0F, -7.0F, 10.0F, 4.0F, 14.0F, 10.0F, new CubeDeformation(0.05F)).texOffs(976, 1044).addBox(-1.5F, -6.0F, 20.0F, 3.0F, 12.0F, 10.0F, new CubeDeformation(0.32F)),
				PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 2.0944F));
		osso(p, "corpo14", "corpo14_r5", CubeListBuilder.create().texOffs(498, 987).addBox(-2.0F, -8.0F, -3.0F, 4.0F, 16.0F, 13.0F, new CubeDeformation(0.52F)).texOffs(376, 1044)
				.addBox(-1.5F, -7.0F, 10.0F, 3.0F, 14.0F, 10.0F, new CubeDeformation(0.49F)).texOffs(24, 1068).addBox(-1.0F, -6.0F, 20.0F, 2.0F, 12.0F, 10.0F, new CubeDeformation(0.81F)),
				PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 2.618F));
		osso(p, "corpo14", "cauda", CubeListBuilder.create(), PartPose.offset(0.0F, 0.0F, 28.0F));
		osso(p, "cauda", "cauda_cima",
				CubeListBuilder.create().texOffs(0, 640).addBox(-0.5F, -8.0F, -14.0F, 1.0F, 8.0F, 46.0F, new CubeDeformation(0.0F)).texOffs(620, 920).addBox(-2.0F, -8.0F, -11.0F, 4.0F, 8.0F, 25.0F, new CubeDeformation(0.0F)).texOffs(402, 1044)
						.addBox(-3.5F, -8.0F, -10.0F, 7.0F, 8.0F, 15.0F, new CubeDeformation(0.0F)).texOffs(920, 694).addBox(-0.5F, -16.0F, -12.0F, 1.0F, 8.0F, 41.0F, new CubeDeformation(0.0F)).texOffs(856, 955)
						.addBox(-2.0F, -16.0F, -8.0F, 4.0F, 8.0F, 22.0F, new CubeDeformation(0.0F)).texOffs(76, 1090).addBox(-3.0F, -16.0F, -6.0F, 6.0F, 8.0F, 12.0F, new CubeDeformation(0.0F)).texOffs(312, 794)
						.addBox(-0.5F, -24.0F, -9.0F, 1.0F, 8.0F, 36.0F, new CubeDeformation(0.0F)).texOffs(976, 987).addBox(-1.5F, -24.0F, -4.0F, 3.0F, 8.0F, 19.0F, new CubeDeformation(0.0F)).texOffs(710, 1110)
						.addBox(-3.0F, -24.0F, -2.0F, 6.0F, 8.0F, 10.0F, new CubeDeformation(0.0F)).texOffs(674, 839).addBox(-0.5F, -32.0F, -5.0F, 1.0F, 8.0F, 32.0F, new CubeDeformation(0.0F)).texOffs(664, 1017)
						.addBox(-1.5F, -32.0F, 0.0F, 3.0F, 8.0F, 17.0F, new CubeDeformation(0.0F)).texOffs(712, 1129).addBox(-3.0F, -32.0F, 2.0F, 6.0F, 8.0F, 9.0F, new CubeDeformation(0.0F)).texOffs(550, 881)
						.addBox(-0.5F, -40.0F, -1.0F, 1.0F, 8.0F, 29.0F, new CubeDeformation(0.0F)).texOffs(664, 1044).addBox(-1.5F, -40.0F, 5.0F, 3.0F, 8.0F, 14.0F, new CubeDeformation(0.0F)).texOffs(468, 1147)
						.addBox(-2.5F, -40.0F, 7.0F, 5.0F, 8.0F, 7.0F, new CubeDeformation(0.0F)).texOffs(194, 920).addBox(-0.5F, -48.0F, 4.0F, 1.0F, 8.0F, 26.0F, new CubeDeformation(0.0F)).texOffs(0, 1110)
						.addBox(-1.5F, -48.0F, 10.0F, 3.0F, 8.0F, 11.0F, new CubeDeformation(0.0F)).texOffs(680, 1163).addBox(-2.5F, -48.0F, 12.0F, 5.0F, 8.0F, 5.0F, new CubeDeformation(0.0F)).texOffs(972, 920)
						.addBox(-0.5F, -56.0F, 9.0F, 1.0F, 8.0F, 24.0F, new CubeDeformation(0.0F)).texOffs(26, 1129).addBox(-1.0F, -56.0F, 15.0F, 2.0F, 8.0F, 10.0F, new CubeDeformation(0.0F)).texOffs(170, 1177)
						.addBox(-2.0F, -56.0F, 17.0F, 4.0F, 8.0F, 4.0F, new CubeDeformation(0.0F)).texOffs(908, 955).addBox(-0.5F, -64.0F, 14.0F, 1.0F, 8.0F, 22.0F, new CubeDeformation(0.0F)).texOffs(734, 1147)
						.addBox(-1.0F, -64.0F, 21.0F, 2.0F, 8.0F, 7.0F, new CubeDeformation(0.0F)).texOffs(186, 1177).addBox(-2.0F, -64.0F, 22.0F, 4.0F, 8.0F, 4.0F, new CubeDeformation(0.0F)).texOffs(634, 987)
						.addBox(-0.5F, -72.0F, 20.0F, 1.0F, 8.0F, 20.0F, new CubeDeformation(0.0F)).texOffs(1008, 312).addBox(-1.0F, -72.0F, 26.0F, 2.0F, 8.0F, 6.0F, new CubeDeformation(0.0F)).texOffs(1012, 164)
						.addBox(-2.0F, -72.0F, 28.0F, 4.0F, 8.0F, 2.0F, new CubeDeformation(0.0F)).texOffs(404, 1017).addBox(-0.5F, -80.0F, 26.0F, 1.0F, 8.0F, 18.0F, new CubeDeformation(0.0F)).texOffs(1010, 517)
						.addBox(-1.0F, -80.0F, 32.0F, 2.0F, 8.0F, 5.0F, new CubeDeformation(0.0F)).texOffs(744, 1017).addBox(-0.5F, -88.0F, 32.0F, 1.0F, 8.0F, 17.0F, new CubeDeformation(0.0F)).texOffs(138, 1044)
						.addBox(-0.5F, -96.0F, 38.0F, 1.0F, 8.0F, 16.0F, new CubeDeformation(0.0F)).texOffs(172, 1044).addBox(-0.5F, -104.0F, 44.0F, 1.0F, 8.0F, 16.0F, new CubeDeformation(0.0F)).texOffs(206, 1044)
						.addBox(-0.5F, -112.0F, 50.0F, 1.0F, 8.0F, 16.0F, new CubeDeformation(0.0F)).texOffs(894, 1044).addBox(-0.5F, -120.0F, 57.0F, 1.0F, 8.0F, 14.0F, new CubeDeformation(0.0F)),
				PartPose.offset(0.0F, 0.0F, 0.0F));
		osso(p, "cauda", "cauda_baixo",
				CubeListBuilder.create().texOffs(94, 640).addBox(-0.5F, 0.0F, -14.0F, 1.0F, 8.0F, 46.0F, new CubeDeformation(0.0F)).texOffs(136, 955).addBox(-2.0F, 0.0F, -10.0F, 4.0F, 8.0F, 24.0F, new CubeDeformation(0.0F)).texOffs(622, 1044)
						.addBox(-3.5F, 0.0F, -9.0F, 7.0F, 8.0F, 14.0F, new CubeDeformation(0.0F)).texOffs(0, 746).addBox(-0.5F, 8.0F, -11.0F, 1.0F, 8.0F, 40.0F, new CubeDeformation(0.0F)).texOffs(304, 987)
						.addBox(-1.5F, 8.0F, -6.0F, 3.0F, 8.0F, 21.0F, new CubeDeformation(0.0F)).texOffs(918, 1090).addBox(-3.0F, 8.0F, -4.0F, 6.0F, 8.0F, 11.0F, new CubeDeformation(0.0F)).texOffs(386, 839)
						.addBox(-0.5F, 16.0F, -6.0F, 1.0F, 8.0F, 33.0F, new CubeDeformation(0.0F)).texOffs(704, 1017).addBox(-1.5F, 16.0F, 0.0F, 3.0F, 8.0F, 17.0F, new CubeDeformation(0.0F)).texOffs(742, 1129)
						.addBox(-3.0F, 16.0F, 2.0F, 6.0F, 8.0F, 9.0F, new CubeDeformation(0.0F)).texOffs(248, 881).addBox(-0.5F, 24.0F, -1.0F, 1.0F, 8.0F, 30.0F, new CubeDeformation(0.0F)).texOffs(328, 1068)
						.addBox(-1.5F, 24.0F, 6.0F, 3.0F, 8.0F, 13.0F, new CubeDeformation(0.0F)).texOffs(492, 1147).addBox(-2.5F, 24.0F, 8.0F, 5.0F, 8.0F, 7.0F, new CubeDeformation(0.0F)).texOffs(968, 881)
						.addBox(-0.5F, 32.0F, 5.0F, 1.0F, 8.0F, 27.0F, new CubeDeformation(0.0F)).texOffs(938, 1110).addBox(-1.5F, 32.0F, 13.0F, 3.0F, 8.0F, 10.0F, new CubeDeformation(0.0F)).texOffs(700, 1163)
						.addBox(-2.5F, 32.0F, 14.0F, 5.0F, 8.0F, 5.0F, new CubeDeformation(0.0F)).texOffs(472, 955).addBox(-0.5F, 40.0F, 12.0F, 1.0F, 8.0F, 23.0F, new CubeDeformation(0.0F)).texOffs(752, 1147)
						.addBox(-1.0F, 40.0F, 20.0F, 2.0F, 8.0F, 7.0F, new CubeDeformation(0.0F)).texOffs(202, 1177).addBox(-2.0F, 40.0F, 21.0F, 4.0F, 8.0F, 4.0F, new CubeDeformation(0.0F)).texOffs(352, 987)
						.addBox(-0.5F, 48.0F, 19.0F, 1.0F, 8.0F, 21.0F, new CubeDeformation(0.0F)).texOffs(912, 1163).addBox(-1.0F, 48.0F, 27.0F, 2.0F, 8.0F, 5.0F, new CubeDeformation(0.0F)).texOffs(1012, 1090)
						.addBox(-2.0F, 48.0F, 29.0F, 4.0F, 8.0F, 2.0F, new CubeDeformation(0.0F)).texOffs(676, 987).addBox(-0.5F, 56.0F, 26.0F, 1.0F, 8.0F, 20.0F, new CubeDeformation(0.0F)).texOffs(442, 1017)
						.addBox(-0.5F, 64.0F, 34.0F, 1.0F, 8.0F, 18.0F, new CubeDeformation(0.0F)).texOffs(480, 1017).addBox(-0.5F, 72.0F, 42.0F, 1.0F, 8.0F, 18.0F, new CubeDeformation(0.0F)).texOffs(780, 1017)
						.addBox(-0.5F, 80.0F, 51.0F, 1.0F, 8.0F, 17.0F, new CubeDeformation(0.0F)).texOffs(998, 1068).addBox(-0.5F, 88.0F, 59.0F, 1.0F, 8.0F, 12.0F, new CubeDeformation(0.0F)),
				PartPose.offset(0.0F, 0.0F, 0.0F));
	}

	@Override
	public void setupAnim(T entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
	}

	@Override
	public void renderToBuffer(PoseStack poseStack, VertexConsumer vertexConsumer, int packedLight, int packedOverlay, int rgb) {
		leviatan.render(poseStack, vertexConsumer, packedLight, packedOverlay, rgb);
	}
}