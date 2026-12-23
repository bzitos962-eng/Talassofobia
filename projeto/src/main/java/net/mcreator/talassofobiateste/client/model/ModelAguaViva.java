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

// Gerado de agua_viva.bbmodel por exportar_java.py
public class ModelAguaViva<T extends Entity> extends EntityModel<T> {
	public static final ModelLayerLocation LAYER_LOCATION = new ModelLayerLocation(ResourceLocation.fromNamespaceAndPath("talassofobia_teste", "model_agua_viva"), "main");
	public final ModelPart agua_viva;

	public ModelAguaViva(ModelPart root) {
		this.agua_viva = root.getChild("agua_viva");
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
		return LayerDefinition.create(meshdefinition, 1024, 256);
	}

	private static void osso(Map<String, PartDefinition> p, String pai, String nome, CubeListBuilder cubos, PartPose pose) {
		p.put(nome, p.get(pai).addOrReplaceChild(nome, cubos, pose));
	}

	private static void parte0(Map<String, PartDefinition> p) {
		osso(p, "", "agua_viva", CubeListBuilder.create(), PartPose.offset(0.0F, -8.0F, 0.0F));
		osso(p, "agua_viva", "orgaos",
				CubeListBuilder.create().texOffs(0, 0).addBox(-6.0F, -22.0F, -14.0F, 12.0F, 6.0F, 28.0F, new CubeDeformation(0.1F)).texOffs(320, 0).addBox(-5.5F, -16.0F, -13.0F, 11.0F, 6.0F, 26.0F, new CubeDeformation(0.1F)).texOffs(664, 0)
						.addBox(-4.5F, -10.0F, -11.0F, 9.0F, 6.0F, 22.0F, new CubeDeformation(0.1F)).texOffs(912, 0).addBox(-4.0F, -4.0F, -10.0F, 8.0F, 6.0F, 20.0F, new CubeDeformation(0.1F)).texOffs(112, 34)
						.addBox(-4.0F, 2.0F, -10.0F, 8.0F, 6.0F, 20.0F, new CubeDeformation(0.1F)),
				PartPose.offset(0.0F, 0.0F, 0.0F));
		osso(p, "orgaos", "orgaos_r1",
				CubeListBuilder.create().texOffs(80, 0).addBox(-6.0F, -22.0F, -14.0F, 12.0F, 6.0F, 28.0F, new CubeDeformation(0.1F)).texOffs(394, 0).addBox(-5.5F, -16.0F, -13.0F, 11.0F, 6.0F, 26.0F, new CubeDeformation(0.1F)).texOffs(726, 0)
						.addBox(-4.5F, -10.0F, -11.0F, 9.0F, 6.0F, 22.0F, new CubeDeformation(0.1F)).texOffs(968, 0).addBox(-4.0F, -4.0F, -10.0F, 8.0F, 6.0F, 20.0F, new CubeDeformation(0.1F)).texOffs(168, 34)
						.addBox(-4.0F, 2.0F, -10.0F, 8.0F, 6.0F, 20.0F, new CubeDeformation(0.1F)),
				PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, -0.7854F, 0.0F));
		osso(p, "orgaos", "orgaos_r2",
				CubeListBuilder.create().texOffs(160, 0).addBox(-6.0F, -22.0F, -14.0F, 12.0F, 6.0F, 28.0F, new CubeDeformation(0.1F)).texOffs(468, 0).addBox(-5.5F, -16.0F, -13.0F, 11.0F, 6.0F, 26.0F, new CubeDeformation(0.1F)).texOffs(788, 0)
						.addBox(-4.5F, -10.0F, -11.0F, 9.0F, 6.0F, 22.0F, new CubeDeformation(0.1F)).texOffs(0, 34).addBox(-4.0F, -4.0F, -10.0F, 8.0F, 6.0F, 20.0F, new CubeDeformation(0.1F)).texOffs(224, 34)
						.addBox(-4.0F, 2.0F, -10.0F, 8.0F, 6.0F, 20.0F, new CubeDeformation(0.1F)),
				PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, -1.5708F, 0.0F));
		osso(p, "orgaos", "orgaos_r3",
				CubeListBuilder.create().texOffs(240, 0).addBox(-6.0F, -22.0F, -14.0F, 12.0F, 6.0F, 28.0F, new CubeDeformation(0.1F)).texOffs(542, 0).addBox(-5.5F, -16.0F, -13.0F, 11.0F, 6.0F, 26.0F, new CubeDeformation(0.1F)).texOffs(850, 0)
						.addBox(-4.5F, -10.0F, -11.0F, 9.0F, 6.0F, 22.0F, new CubeDeformation(0.1F)).texOffs(56, 34).addBox(-4.0F, -4.0F, -10.0F, 8.0F, 6.0F, 20.0F, new CubeDeformation(0.1F)).texOffs(280, 34)
						.addBox(-4.0F, 2.0F, -10.0F, 8.0F, 6.0F, 20.0F, new CubeDeformation(0.1F)),
				PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, -2.3562F, 0.0F));
		osso(p, "orgaos", "orgao_1", CubeListBuilder.create().texOffs(778, 60).addBox(-4.5F, -20.0F, 8.5F, 9.0F, 6.0F, 9.0F, new CubeDeformation(0.2F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, -0.3927F, 0.0F));
		osso(p, "orgao_1", "orgao_1_r1", CubeListBuilder.create().texOffs(522, 78).addBox(-5.5F, -3.0F, -4.0F, 11.0F, 6.0F, 8.0F, new CubeDeformation(0.2F)), PartPose.offsetAndRotation(0.0F, -14.0F, 18.0F, -0.3142F, 0.0F, 0.0F));
		osso(p, "orgao_1", "orgao_1_r2", CubeListBuilder.create().texOffs(420, 117).addBox(-5.0F, -2.5F, -3.5F, 10.0F, 5.0F, 7.0F, new CubeDeformation(0.2F)), PartPose.offsetAndRotation(0.0F, -10.0F, 23.0F, -0.5585F, 0.0F, 0.0F));
		osso(p, "orgaos", "orgao_2", CubeListBuilder.create().texOffs(814, 60).addBox(-4.5F, -20.0F, 8.5F, 9.0F, 6.0F, 9.0F, new CubeDeformation(0.2F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, -1.1781F, 0.0F));
		osso(p, "orgao_2", "orgao_2_r1", CubeListBuilder.create().texOffs(560, 78).addBox(-5.5F, -3.0F, -4.0F, 11.0F, 6.0F, 8.0F, new CubeDeformation(0.2F)), PartPose.offsetAndRotation(0.0F, -14.0F, 18.0F, -0.3142F, 0.0F, 0.0F));
		osso(p, "orgao_2", "orgao_2_r2", CubeListBuilder.create().texOffs(454, 117).addBox(-5.0F, -2.5F, -3.5F, 10.0F, 5.0F, 7.0F, new CubeDeformation(0.2F)), PartPose.offsetAndRotation(0.0F, -10.0F, 23.0F, -0.5585F, 0.0F, 0.0F));
		osso(p, "orgaos", "orgao_3", CubeListBuilder.create().texOffs(778, 60).addBox(-4.5F, -20.0F, 8.5F, 9.0F, 6.0F, 9.0F, new CubeDeformation(0.2F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, -1.9635F, 0.0F));
		osso(p, "orgao_3", "orgao_3_r1", CubeListBuilder.create().texOffs(522, 78).addBox(-5.5F, -3.0F, -4.0F, 11.0F, 6.0F, 8.0F, new CubeDeformation(0.2F)), PartPose.offsetAndRotation(0.0F, -14.0F, 18.0F, -0.3142F, 0.0F, 0.0F));
		osso(p, "orgao_3", "orgao_3_r2", CubeListBuilder.create().texOffs(420, 117).addBox(-5.0F, -2.5F, -3.5F, 10.0F, 5.0F, 7.0F, new CubeDeformation(0.2F)), PartPose.offsetAndRotation(0.0F, -10.0F, 23.0F, -0.5585F, 0.0F, 0.0F));
		osso(p, "orgaos", "orgao_4", CubeListBuilder.create().texOffs(814, 60).addBox(-4.5F, -20.0F, 8.5F, 9.0F, 6.0F, 9.0F, new CubeDeformation(0.2F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, -2.7489F, 0.0F));
		osso(p, "orgao_4", "orgao_4_r1", CubeListBuilder.create().texOffs(560, 78).addBox(-5.5F, -3.0F, -4.0F, 11.0F, 6.0F, 8.0F, new CubeDeformation(0.2F)), PartPose.offsetAndRotation(0.0F, -14.0F, 18.0F, -0.3142F, 0.0F, 0.0F));
		osso(p, "orgao_4", "orgao_4_r2", CubeListBuilder.create().texOffs(454, 117).addBox(-5.0F, -2.5F, -3.5F, 10.0F, 5.0F, 7.0F, new CubeDeformation(0.2F)), PartPose.offsetAndRotation(0.0F, -10.0F, 23.0F, -0.5585F, 0.0F, 0.0F));
		osso(p, "orgaos", "orgao_5", CubeListBuilder.create().texOffs(778, 60).addBox(-4.5F, -20.0F, 8.5F, 9.0F, 6.0F, 9.0F, new CubeDeformation(0.2F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, -3.5343F, 0.0F));
		osso(p, "orgao_5", "orgao_5_r1", CubeListBuilder.create().texOffs(522, 78).addBox(-5.5F, -3.0F, -4.0F, 11.0F, 6.0F, 8.0F, new CubeDeformation(0.2F)), PartPose.offsetAndRotation(0.0F, -14.0F, 18.0F, -0.3142F, 0.0F, 0.0F));
		osso(p, "orgao_5", "orgao_5_r2", CubeListBuilder.create().texOffs(420, 117).addBox(-5.0F, -2.5F, -3.5F, 10.0F, 5.0F, 7.0F, new CubeDeformation(0.2F)), PartPose.offsetAndRotation(0.0F, -10.0F, 23.0F, -0.5585F, 0.0F, 0.0F));
		osso(p, "orgaos", "orgao_6", CubeListBuilder.create().texOffs(814, 60).addBox(-4.5F, -20.0F, 8.5F, 9.0F, 6.0F, 9.0F, new CubeDeformation(0.2F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, -4.3197F, 0.0F));
		osso(p, "orgao_6", "orgao_6_r1", CubeListBuilder.create().texOffs(560, 78).addBox(-5.5F, -3.0F, -4.0F, 11.0F, 6.0F, 8.0F, new CubeDeformation(0.2F)), PartPose.offsetAndRotation(0.0F, -14.0F, 18.0F, -0.3142F, 0.0F, 0.0F));
		osso(p, "orgao_6", "orgao_6_r2", CubeListBuilder.create().texOffs(454, 117).addBox(-5.0F, -2.5F, -3.5F, 10.0F, 5.0F, 7.0F, new CubeDeformation(0.2F)), PartPose.offsetAndRotation(0.0F, -10.0F, 23.0F, -0.5585F, 0.0F, 0.0F));
		osso(p, "orgaos", "orgao_7", CubeListBuilder.create().texOffs(778, 60).addBox(-4.5F, -20.0F, 8.5F, 9.0F, 6.0F, 9.0F, new CubeDeformation(0.2F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, -5.1051F, 0.0F));
		osso(p, "orgao_7", "orgao_7_r1", CubeListBuilder.create().texOffs(522, 78).addBox(-5.5F, -3.0F, -4.0F, 11.0F, 6.0F, 8.0F, new CubeDeformation(0.2F)), PartPose.offsetAndRotation(0.0F, -14.0F, 18.0F, -0.3142F, 0.0F, 0.0F));
		osso(p, "orgao_7", "orgao_7_r2", CubeListBuilder.create().texOffs(420, 117).addBox(-5.0F, -2.5F, -3.5F, 10.0F, 5.0F, 7.0F, new CubeDeformation(0.2F)), PartPose.offsetAndRotation(0.0F, -10.0F, 23.0F, -0.5585F, 0.0F, 0.0F));
		osso(p, "orgaos", "orgao_8", CubeListBuilder.create().texOffs(814, 60).addBox(-4.5F, -20.0F, 8.5F, 9.0F, 6.0F, 9.0F, new CubeDeformation(0.2F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, -5.8905F, 0.0F));
		osso(p, "orgao_8", "orgao_8_r1", CubeListBuilder.create().texOffs(560, 78).addBox(-5.5F, -3.0F, -4.0F, 11.0F, 6.0F, 8.0F, new CubeDeformation(0.2F)), PartPose.offsetAndRotation(0.0F, -14.0F, 18.0F, -0.3142F, 0.0F, 0.0F));
		osso(p, "orgao_8", "orgao_8_r2", CubeListBuilder.create().texOffs(454, 117).addBox(-5.0F, -2.5F, -3.5F, 10.0F, 5.0F, 7.0F, new CubeDeformation(0.2F)), PartPose.offsetAndRotation(0.0F, -10.0F, 23.0F, -0.5585F, 0.0F, 0.0F));
		osso(p, "agua_viva", "bracos", CubeListBuilder.create(), PartPose.offset(0.0F, 0.0F, 0.0F));
		osso(p, "bracos", "braco1", CubeListBuilder.create(), PartPose.offset(0.0F, 0.0F, 0.0F));
		osso(p, "braco1", "braco1_1", CubeListBuilder.create().texOffs(336, 34).addBox(-2.5F, 0.0F, -2.5F, 5.0F, 17.0F, 5.0F, new CubeDeformation(0.0F)).texOffs(416, 34).addBox(-12.0F, 0.0F, -0.5F, 24.0F, 17.0F, 1.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(0.0F, 10.0F, 8.0F, 0.2269F, 0.0F, 0.0F));
		osso(p, "braco1_1", "braco1_1_r1", CubeListBuilder.create().texOffs(466, 34).addBox(-12.0F, 0.0F, -0.5F, 24.0F, 17.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, -1.0472F, 0.0F));
		osso(p, "braco1_1", "braco1_1_r2", CubeListBuilder.create().texOffs(516, 34).addBox(-12.0F, 0.0F, -0.5F, 24.0F, 17.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, -2.0944F, 0.0F));
		osso(p, "braco1_1", "braco1_2", CubeListBuilder.create().texOffs(372, 34).addBox(-2.0F, 0.0F, -2.0F, 4.0F, 17.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 17.0F, 0.0F, -0.0998F, 0.0F, 0.0263F));
		osso(p, "braco1_2", "braco1_2_r1", CubeListBuilder.create().texOffs(566, 34).addBox(-11.0F, 0.0F, -0.5F, 22.0F, 17.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, -0.1396F, 0.0F));
		osso(p, "braco1_2", "braco1_2_r2", CubeListBuilder.create().texOffs(612, 34).addBox(-11.0F, 0.0F, -0.5F, 22.0F, 17.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, -1.1868F, 0.0F));
		osso(p, "braco1_2", "braco1_2_r3", CubeListBuilder.create().texOffs(658, 34).addBox(-11.0F, 0.0F, -0.5F, 22.0F, 17.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, -2.234F, 0.0F));
		osso(p, "braco1_2", "braco1_3", CubeListBuilder.create().texOffs(356, 34).addBox(-2.0F, 0.0F, -2.0F, 4.0F, 17.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 17.0F, 0.0F, -0.035F, 0.0F, 0.024F));
		osso(p, "braco1_3", "braco1_3_r1", CubeListBuilder.create().texOffs(704, 34).addBox(-10.0F, 0.0F, -0.5F, 20.0F, 17.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, -0.2793F, 0.0F));
	}

	private static void parte1(Map<String, PartDefinition> p) {
		osso(p, "braco1_3", "braco1_3_r2", CubeListBuilder.create().texOffs(746, 34).addBox(-10.0F, 0.0F, -0.5F, 20.0F, 17.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, -1.3265F, 0.0F));
		osso(p, "braco1_3", "braco1_3_r3", CubeListBuilder.create().texOffs(788, 34).addBox(-10.0F, 0.0F, -0.5F, 20.0F, 17.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, -2.3736F, 0.0F));
		osso(p, "braco1_3", "braco1_4", CubeListBuilder.create().texOffs(388, 34).addBox(-1.5F, 0.0F, -1.5F, 3.0F, 17.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 17.0F, 0.0F, -0.0468F, 0.0F, 0.0285F));
		osso(p, "braco1_4", "braco1_4_r1", CubeListBuilder.create().texOffs(830, 34).addBox(-9.0F, 0.0F, -0.5F, 18.0F, 17.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, -0.4189F, 0.0F));
		osso(p, "braco1_4", "braco1_4_r2", CubeListBuilder.create().texOffs(868, 34).addBox(-9.0F, 0.0F, -0.5F, 18.0F, 17.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, -1.4661F, 0.0F));
		osso(p, "braco1_4", "braco1_4_r3", CubeListBuilder.create().texOffs(906, 34).addBox(-9.0F, 0.0F, -0.5F, 18.0F, 17.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, -2.5133F, 0.0F));
		osso(p, "braco1_4", "braco1_5", CubeListBuilder.create().texOffs(408, 34).addBox(-1.0F, 0.0F, -1.0F, 2.0F, 17.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 17.0F, 0.0F, -0.061F, 0.0F, -0.0226F));
		osso(p, "braco1_5", "braco1_5_r1", CubeListBuilder.create().texOffs(944, 34).addBox(-8.0F, 0.0F, -0.5F, 16.0F, 17.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, -0.5585F, 0.0F));
		osso(p, "braco1_5", "braco1_5_r2", CubeListBuilder.create().texOffs(978, 34).addBox(-8.0F, 0.0F, -0.5F, 16.0F, 17.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, -1.6057F, 0.0F));
		osso(p, "braco1_5", "braco1_5_r3", CubeListBuilder.create().texOffs(0, 60).addBox(-8.0F, 0.0F, -0.5F, 16.0F, 17.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, -2.6529F, 0.0F));
		osso(p, "braco1_5", "braco1_6", CubeListBuilder.create().texOffs(400, 34).addBox(-1.0F, 0.0F, -1.0F, 2.0F, 17.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 17.0F, 0.0F, -0.1109F, 0.0F, -0.0065F));
		osso(p, "braco1_6", "braco1_6_r1", CubeListBuilder.create().texOffs(34, 60).addBox(-7.0F, 0.0F, -0.5F, 14.0F, 17.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, -0.6981F, 0.0F));
		osso(p, "braco1_6", "braco1_6_r2", CubeListBuilder.create().texOffs(64, 60).addBox(-7.0F, 0.0F, -0.5F, 14.0F, 17.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, -1.7453F, 0.0F));
		osso(p, "braco1_6", "braco1_6_r3", CubeListBuilder.create().texOffs(94, 60).addBox(-7.0F, 0.0F, -0.5F, 14.0F, 17.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, -2.7925F, 0.0F));
		osso(p, "braco1_6", "braco1_7", CubeListBuilder.create().texOffs(1012, 34).addBox(-0.5F, 0.0F, -0.5F, 1.0F, 17.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 17.0F, 0.0F, -0.0853F, 0.0F, 0.0628F));
		osso(p, "braco1_7", "braco1_7_r1", CubeListBuilder.create().texOffs(124, 60).addBox(-6.0F, 0.0F, -0.5F, 12.0F, 17.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, -0.8378F, 0.0F));
		osso(p, "braco1_7", "braco1_7_r2", CubeListBuilder.create().texOffs(150, 60).addBox(-6.0F, 0.0F, -0.5F, 12.0F, 17.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, -1.885F, 0.0F));
		osso(p, "braco1_7", "braco1_7_r3", CubeListBuilder.create().texOffs(176, 60).addBox(-6.0F, 0.0F, -0.5F, 12.0F, 17.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, -2.9322F, 0.0F));
		osso(p, "bracos", "braco2", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, -1.0472F, 0.0F));
		osso(p, "braco2", "braco2_1", CubeListBuilder.create().texOffs(336, 34).addBox(-2.5F, 0.0F, -2.5F, 5.0F, 17.0F, 5.0F, new CubeDeformation(0.0F)).texOffs(416, 34).addBox(-12.0F, 0.0F, -0.5F, 24.0F, 17.0F, 1.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(0.0F, 10.0F, 8.0F, 0.2269F, 0.0F, 0.0F));
		osso(p, "braco2_1", "braco2_1_r1", CubeListBuilder.create().texOffs(466, 34).addBox(-12.0F, 0.0F, -0.5F, 24.0F, 17.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, -1.0472F, 0.0F));
		osso(p, "braco2_1", "braco2_1_r2", CubeListBuilder.create().texOffs(516, 34).addBox(-12.0F, 0.0F, -0.5F, 24.0F, 17.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, -2.0944F, 0.0F));
		osso(p, "braco2_1", "braco2_2", CubeListBuilder.create().texOffs(372, 34).addBox(-2.0F, 0.0F, -2.0F, 4.0F, 17.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 17.0F, 0.0F, -0.1094F, 0.0F, 0.0578F));
		osso(p, "braco2_2", "braco2_2_r1", CubeListBuilder.create().texOffs(566, 34).addBox(-11.0F, 0.0F, -0.5F, 22.0F, 17.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, -0.1396F, 0.0F));
		osso(p, "braco2_2", "braco2_2_r2", CubeListBuilder.create().texOffs(612, 34).addBox(-11.0F, 0.0F, -0.5F, 22.0F, 17.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, -1.1868F, 0.0F));
		osso(p, "braco2_2", "braco2_2_r3", CubeListBuilder.create().texOffs(658, 34).addBox(-11.0F, 0.0F, -0.5F, 22.0F, 17.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, -2.234F, 0.0F));
		osso(p, "braco2_2", "braco2_3", CubeListBuilder.create().texOffs(356, 34).addBox(-2.0F, 0.0F, -2.0F, 4.0F, 17.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 17.0F, 0.0F, -0.02F, 0.0F, 0.0092F));
		osso(p, "braco2_3", "braco2_3_r1", CubeListBuilder.create().texOffs(704, 34).addBox(-10.0F, 0.0F, -0.5F, 20.0F, 17.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, -0.2793F, 0.0F));
		osso(p, "braco2_3", "braco2_3_r2", CubeListBuilder.create().texOffs(746, 34).addBox(-10.0F, 0.0F, -0.5F, 20.0F, 17.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, -1.3265F, 0.0F));
		osso(p, "braco2_3", "braco2_3_r3", CubeListBuilder.create().texOffs(788, 34).addBox(-10.0F, 0.0F, -0.5F, 20.0F, 17.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, -2.3736F, 0.0F));
		osso(p, "braco2_3", "braco2_4", CubeListBuilder.create().texOffs(388, 34).addBox(-1.5F, 0.0F, -1.5F, 3.0F, 17.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 17.0F, 0.0F, -0.0939F, 0.0F, 0.0199F));
		osso(p, "braco2_4", "braco2_4_r1", CubeListBuilder.create().texOffs(830, 34).addBox(-9.0F, 0.0F, -0.5F, 18.0F, 17.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, -0.4189F, 0.0F));
		osso(p, "braco2_4", "braco2_4_r2", CubeListBuilder.create().texOffs(868, 34).addBox(-9.0F, 0.0F, -0.5F, 18.0F, 17.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, -1.4661F, 0.0F));
		osso(p, "braco2_4", "braco2_4_r3", CubeListBuilder.create().texOffs(906, 34).addBox(-9.0F, 0.0F, -0.5F, 18.0F, 17.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, -2.5133F, 0.0F));
		osso(p, "braco2_4", "braco2_5", CubeListBuilder.create().texOffs(408, 34).addBox(-1.0F, 0.0F, -1.0F, 2.0F, 17.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 17.0F, 0.0F, -0.0208F, 0.0F, 0.0463F));
		osso(p, "braco2_5", "braco2_5_r1", CubeListBuilder.create().texOffs(944, 34).addBox(-8.0F, 0.0F, -0.5F, 16.0F, 17.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, -0.5585F, 0.0F));
		osso(p, "braco2_5", "braco2_5_r2", CubeListBuilder.create().texOffs(978, 34).addBox(-8.0F, 0.0F, -0.5F, 16.0F, 17.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, -1.6057F, 0.0F));
		osso(p, "braco2_5", "braco2_5_r3", CubeListBuilder.create().texOffs(0, 60).addBox(-8.0F, 0.0F, -0.5F, 16.0F, 17.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, -2.6529F, 0.0F));
		osso(p, "braco2_5", "braco2_6", CubeListBuilder.create().texOffs(400, 34).addBox(-1.0F, 0.0F, -1.0F, 2.0F, 17.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 17.0F, 0.0F, -0.029F, 0.0F, -0.0648F));
		osso(p, "braco2_6", "braco2_6_r1", CubeListBuilder.create().texOffs(34, 60).addBox(-7.0F, 0.0F, -0.5F, 14.0F, 17.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, -0.6981F, 0.0F));
	}

	private static void parte2(Map<String, PartDefinition> p) {
		osso(p, "braco2_6", "braco2_6_r2", CubeListBuilder.create().texOffs(64, 60).addBox(-7.0F, 0.0F, -0.5F, 14.0F, 17.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, -1.7453F, 0.0F));
		osso(p, "braco2_6", "braco2_6_r3", CubeListBuilder.create().texOffs(94, 60).addBox(-7.0F, 0.0F, -0.5F, 14.0F, 17.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, -2.7925F, 0.0F));
		osso(p, "braco2_6", "braco2_7", CubeListBuilder.create().texOffs(1012, 34).addBox(-0.5F, 0.0F, -0.5F, 1.0F, 17.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 17.0F, 0.0F, -0.0549F, 0.0F, 0.021F));
		osso(p, "braco2_7", "braco2_7_r1", CubeListBuilder.create().texOffs(124, 60).addBox(-6.0F, 0.0F, -0.5F, 12.0F, 17.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, -0.8378F, 0.0F));
		osso(p, "braco2_7", "braco2_7_r2", CubeListBuilder.create().texOffs(150, 60).addBox(-6.0F, 0.0F, -0.5F, 12.0F, 17.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, -1.885F, 0.0F));
		osso(p, "braco2_7", "braco2_7_r3", CubeListBuilder.create().texOffs(176, 60).addBox(-6.0F, 0.0F, -0.5F, 12.0F, 17.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, -2.9322F, 0.0F));
		osso(p, "bracos", "braco3", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, -2.0944F, 0.0F));
		osso(p, "braco3", "braco3_1", CubeListBuilder.create().texOffs(336, 34).addBox(-2.5F, 0.0F, -2.5F, 5.0F, 17.0F, 5.0F, new CubeDeformation(0.0F)).texOffs(416, 34).addBox(-12.0F, 0.0F, -0.5F, 24.0F, 17.0F, 1.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(0.0F, 10.0F, 8.0F, 0.2269F, 0.0F, 0.0F));
		osso(p, "braco3_1", "braco3_1_r1", CubeListBuilder.create().texOffs(466, 34).addBox(-12.0F, 0.0F, -0.5F, 24.0F, 17.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, -1.0472F, 0.0F));
		osso(p, "braco3_1", "braco3_1_r2", CubeListBuilder.create().texOffs(516, 34).addBox(-12.0F, 0.0F, -0.5F, 24.0F, 17.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, -2.0944F, 0.0F));
		osso(p, "braco3_1", "braco3_2", CubeListBuilder.create().texOffs(372, 34).addBox(-2.0F, 0.0F, -2.0F, 4.0F, 17.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 17.0F, 0.0F, -0.0114F, 0.0F, 0.0311F));
		osso(p, "braco3_2", "braco3_2_r1", CubeListBuilder.create().texOffs(566, 34).addBox(-11.0F, 0.0F, -0.5F, 22.0F, 17.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, -0.1396F, 0.0F));
		osso(p, "braco3_2", "braco3_2_r2", CubeListBuilder.create().texOffs(612, 34).addBox(-11.0F, 0.0F, -0.5F, 22.0F, 17.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, -1.1868F, 0.0F));
		osso(p, "braco3_2", "braco3_2_r3", CubeListBuilder.create().texOffs(658, 34).addBox(-11.0F, 0.0F, -0.5F, 22.0F, 17.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, -2.234F, 0.0F));
		osso(p, "braco3_2", "braco3_3", CubeListBuilder.create().texOffs(356, 34).addBox(-2.0F, 0.0F, -2.0F, 4.0F, 17.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 17.0F, 0.0F, -0.0588F, 0.0F, 0.0069F));
		osso(p, "braco3_3", "braco3_3_r1", CubeListBuilder.create().texOffs(704, 34).addBox(-10.0F, 0.0F, -0.5F, 20.0F, 17.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, -0.2793F, 0.0F));
		osso(p, "braco3_3", "braco3_3_r2", CubeListBuilder.create().texOffs(746, 34).addBox(-10.0F, 0.0F, -0.5F, 20.0F, 17.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, -1.3265F, 0.0F));
		osso(p, "braco3_3", "braco3_3_r3", CubeListBuilder.create().texOffs(788, 34).addBox(-10.0F, 0.0F, -0.5F, 20.0F, 17.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, -2.3736F, 0.0F));
		osso(p, "braco3_3", "braco3_4", CubeListBuilder.create().texOffs(388, 34).addBox(-1.5F, 0.0F, -1.5F, 3.0F, 17.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 17.0F, 0.0F, -0.0979F, 0.0F, -0.0424F));
		osso(p, "braco3_4", "braco3_4_r1", CubeListBuilder.create().texOffs(830, 34).addBox(-9.0F, 0.0F, -0.5F, 18.0F, 17.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, -0.4189F, 0.0F));
		osso(p, "braco3_4", "braco3_4_r2", CubeListBuilder.create().texOffs(868, 34).addBox(-9.0F, 0.0F, -0.5F, 18.0F, 17.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, -1.4661F, 0.0F));
		osso(p, "braco3_4", "braco3_4_r3", CubeListBuilder.create().texOffs(906, 34).addBox(-9.0F, 0.0F, -0.5F, 18.0F, 17.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, -2.5133F, 0.0F));
		osso(p, "braco3_4", "braco3_5", CubeListBuilder.create().texOffs(408, 34).addBox(-1.0F, 0.0F, -1.0F, 2.0F, 17.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 17.0F, 0.0F, -0.1017F, 0.0F, 0.0064F));
		osso(p, "braco3_5", "braco3_5_r1", CubeListBuilder.create().texOffs(944, 34).addBox(-8.0F, 0.0F, -0.5F, 16.0F, 17.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, -0.5585F, 0.0F));
		osso(p, "braco3_5", "braco3_5_r2", CubeListBuilder.create().texOffs(978, 34).addBox(-8.0F, 0.0F, -0.5F, 16.0F, 17.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, -1.6057F, 0.0F));
		osso(p, "braco3_5", "braco3_5_r3", CubeListBuilder.create().texOffs(0, 60).addBox(-8.0F, 0.0F, -0.5F, 16.0F, 17.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, -2.6529F, 0.0F));
		osso(p, "braco3_5", "braco3_6", CubeListBuilder.create().texOffs(400, 34).addBox(-1.0F, 0.0F, -1.0F, 2.0F, 17.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 17.0F, 0.0F, -0.0646F, 0.0F, -0.0229F));
		osso(p, "braco3_6", "braco3_6_r1", CubeListBuilder.create().texOffs(34, 60).addBox(-7.0F, 0.0F, -0.5F, 14.0F, 17.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, -0.6981F, 0.0F));
		osso(p, "braco3_6", "braco3_6_r2", CubeListBuilder.create().texOffs(64, 60).addBox(-7.0F, 0.0F, -0.5F, 14.0F, 17.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, -1.7453F, 0.0F));
		osso(p, "braco3_6", "braco3_6_r3", CubeListBuilder.create().texOffs(94, 60).addBox(-7.0F, 0.0F, -0.5F, 14.0F, 17.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, -2.7925F, 0.0F));
		osso(p, "braco3_6", "braco3_7", CubeListBuilder.create().texOffs(1012, 34).addBox(-0.5F, 0.0F, -0.5F, 1.0F, 17.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 17.0F, 0.0F, -0.0368F, 0.0F, -0.0482F));
		osso(p, "braco3_7", "braco3_7_r1", CubeListBuilder.create().texOffs(124, 60).addBox(-6.0F, 0.0F, -0.5F, 12.0F, 17.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, -0.8378F, 0.0F));
		osso(p, "braco3_7", "braco3_7_r2", CubeListBuilder.create().texOffs(150, 60).addBox(-6.0F, 0.0F, -0.5F, 12.0F, 17.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, -1.885F, 0.0F));
		osso(p, "braco3_7", "braco3_7_r3", CubeListBuilder.create().texOffs(176, 60).addBox(-6.0F, 0.0F, -0.5F, 12.0F, 17.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, -2.9322F, 0.0F));
		osso(p, "bracos", "braco4", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, -3.1416F, 0.0F));
		osso(p, "braco4", "braco4_1", CubeListBuilder.create().texOffs(336, 34).addBox(-2.5F, 0.0F, -2.5F, 5.0F, 17.0F, 5.0F, new CubeDeformation(0.0F)).texOffs(416, 34).addBox(-12.0F, 0.0F, -0.5F, 24.0F, 17.0F, 1.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(0.0F, 10.0F, 8.0F, 0.2269F, 0.0F, 0.0F));
		osso(p, "braco4_1", "braco4_1_r1", CubeListBuilder.create().texOffs(466, 34).addBox(-12.0F, 0.0F, -0.5F, 24.0F, 17.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, -1.0472F, 0.0F));
		osso(p, "braco4_1", "braco4_1_r2", CubeListBuilder.create().texOffs(516, 34).addBox(-12.0F, 0.0F, -0.5F, 24.0F, 17.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, -2.0944F, 0.0F));
		osso(p, "braco4_1", "braco4_2", CubeListBuilder.create().texOffs(372, 34).addBox(-2.0F, 0.0F, -2.0F, 4.0F, 17.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 17.0F, 0.0F, -0.0958F, 0.0F, 0.0206F));
		osso(p, "braco4_2", "braco4_2_r1", CubeListBuilder.create().texOffs(566, 34).addBox(-11.0F, 0.0F, -0.5F, 22.0F, 17.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, -0.1396F, 0.0F));
	}

	private static void parte3(Map<String, PartDefinition> p) {
		osso(p, "braco4_2", "braco4_2_r2", CubeListBuilder.create().texOffs(612, 34).addBox(-11.0F, 0.0F, -0.5F, 22.0F, 17.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, -1.1868F, 0.0F));
		osso(p, "braco4_2", "braco4_2_r3", CubeListBuilder.create().texOffs(658, 34).addBox(-11.0F, 0.0F, -0.5F, 22.0F, 17.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, -2.234F, 0.0F));
		osso(p, "braco4_2", "braco4_3", CubeListBuilder.create().texOffs(356, 34).addBox(-2.0F, 0.0F, -2.0F, 4.0F, 17.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 17.0F, 0.0F, -0.1106F, 0.0F, 0.023F));
		osso(p, "braco4_3", "braco4_3_r1", CubeListBuilder.create().texOffs(704, 34).addBox(-10.0F, 0.0F, -0.5F, 20.0F, 17.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, -0.2793F, 0.0F));
		osso(p, "braco4_3", "braco4_3_r2", CubeListBuilder.create().texOffs(746, 34).addBox(-10.0F, 0.0F, -0.5F, 20.0F, 17.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, -1.3265F, 0.0F));
		osso(p, "braco4_3", "braco4_3_r3", CubeListBuilder.create().texOffs(788, 34).addBox(-10.0F, 0.0F, -0.5F, 20.0F, 17.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, -2.3736F, 0.0F));
		osso(p, "braco4_3", "braco4_4", CubeListBuilder.create().texOffs(388, 34).addBox(-1.5F, 0.0F, -1.5F, 3.0F, 17.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 17.0F, 0.0F, -0.1006F, 0.0F, -0.0027F));
		osso(p, "braco4_4", "braco4_4_r1", CubeListBuilder.create().texOffs(830, 34).addBox(-9.0F, 0.0F, -0.5F, 18.0F, 17.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, -0.4189F, 0.0F));
		osso(p, "braco4_4", "braco4_4_r2", CubeListBuilder.create().texOffs(868, 34).addBox(-9.0F, 0.0F, -0.5F, 18.0F, 17.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, -1.4661F, 0.0F));
		osso(p, "braco4_4", "braco4_4_r3", CubeListBuilder.create().texOffs(906, 34).addBox(-9.0F, 0.0F, -0.5F, 18.0F, 17.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, -2.5133F, 0.0F));
		osso(p, "braco4_4", "braco4_5", CubeListBuilder.create().texOffs(408, 34).addBox(-1.0F, 0.0F, -1.0F, 2.0F, 17.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 17.0F, 0.0F, -0.0333F, 0.0F, -0.018F));
		osso(p, "braco4_5", "braco4_5_r1", CubeListBuilder.create().texOffs(944, 34).addBox(-8.0F, 0.0F, -0.5F, 16.0F, 17.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, -0.5585F, 0.0F));
		osso(p, "braco4_5", "braco4_5_r2", CubeListBuilder.create().texOffs(978, 34).addBox(-8.0F, 0.0F, -0.5F, 16.0F, 17.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, -1.6057F, 0.0F));
		osso(p, "braco4_5", "braco4_5_r3", CubeListBuilder.create().texOffs(0, 60).addBox(-8.0F, 0.0F, -0.5F, 16.0F, 17.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, -2.6529F, 0.0F));
		osso(p, "braco4_5", "braco4_6", CubeListBuilder.create().texOffs(400, 34).addBox(-1.0F, 0.0F, -1.0F, 2.0F, 17.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 17.0F, 0.0F, -0.0246F, 0.0F, 0.0183F));
		osso(p, "braco4_6", "braco4_6_r1", CubeListBuilder.create().texOffs(34, 60).addBox(-7.0F, 0.0F, -0.5F, 14.0F, 17.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, -0.6981F, 0.0F));
		osso(p, "braco4_6", "braco4_6_r2", CubeListBuilder.create().texOffs(64, 60).addBox(-7.0F, 0.0F, -0.5F, 14.0F, 17.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, -1.7453F, 0.0F));
		osso(p, "braco4_6", "braco4_6_r3", CubeListBuilder.create().texOffs(94, 60).addBox(-7.0F, 0.0F, -0.5F, 14.0F, 17.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, -2.7925F, 0.0F));
		osso(p, "braco4_6", "braco4_7", CubeListBuilder.create().texOffs(1012, 34).addBox(-0.5F, 0.0F, -0.5F, 1.0F, 17.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 17.0F, 0.0F, -0.069F, 0.0F, 0.0338F));
		osso(p, "braco4_7", "braco4_7_r1", CubeListBuilder.create().texOffs(124, 60).addBox(-6.0F, 0.0F, -0.5F, 12.0F, 17.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, -0.8378F, 0.0F));
		osso(p, "braco4_7", "braco4_7_r2", CubeListBuilder.create().texOffs(150, 60).addBox(-6.0F, 0.0F, -0.5F, 12.0F, 17.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, -1.885F, 0.0F));
		osso(p, "braco4_7", "braco4_7_r3", CubeListBuilder.create().texOffs(176, 60).addBox(-6.0F, 0.0F, -0.5F, 12.0F, 17.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, -2.9322F, 0.0F));
		osso(p, "bracos", "braco5", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, -4.1888F, 0.0F));
		osso(p, "braco5", "braco5_1", CubeListBuilder.create().texOffs(336, 34).addBox(-2.5F, 0.0F, -2.5F, 5.0F, 17.0F, 5.0F, new CubeDeformation(0.0F)).texOffs(416, 34).addBox(-12.0F, 0.0F, -0.5F, 24.0F, 17.0F, 1.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(0.0F, 10.0F, 8.0F, 0.2269F, 0.0F, 0.0F));
		osso(p, "braco5_1", "braco5_1_r1", CubeListBuilder.create().texOffs(466, 34).addBox(-12.0F, 0.0F, -0.5F, 24.0F, 17.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, -1.0472F, 0.0F));
		osso(p, "braco5_1", "braco5_1_r2", CubeListBuilder.create().texOffs(516, 34).addBox(-12.0F, 0.0F, -0.5F, 24.0F, 17.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, -2.0944F, 0.0F));
		osso(p, "braco5_1", "braco5_2", CubeListBuilder.create().texOffs(372, 34).addBox(-2.0F, 0.0F, -2.0F, 4.0F, 17.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 17.0F, 0.0F, -0.0342F, 0.0F, -0.0628F));
		osso(p, "braco5_2", "braco5_2_r1", CubeListBuilder.create().texOffs(566, 34).addBox(-11.0F, 0.0F, -0.5F, 22.0F, 17.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, -0.1396F, 0.0F));
		osso(p, "braco5_2", "braco5_2_r2", CubeListBuilder.create().texOffs(612, 34).addBox(-11.0F, 0.0F, -0.5F, 22.0F, 17.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, -1.1868F, 0.0F));
		osso(p, "braco5_2", "braco5_2_r3", CubeListBuilder.create().texOffs(658, 34).addBox(-11.0F, 0.0F, -0.5F, 22.0F, 17.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, -2.234F, 0.0F));
		osso(p, "braco5_2", "braco5_3", CubeListBuilder.create().texOffs(356, 34).addBox(-2.0F, 0.0F, -2.0F, 4.0F, 17.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 17.0F, 0.0F, -0.0517F, 0.0F, -0.0635F));
		osso(p, "braco5_3", "braco5_3_r1", CubeListBuilder.create().texOffs(704, 34).addBox(-10.0F, 0.0F, -0.5F, 20.0F, 17.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, -0.2793F, 0.0F));
		osso(p, "braco5_3", "braco5_3_r2", CubeListBuilder.create().texOffs(746, 34).addBox(-10.0F, 0.0F, -0.5F, 20.0F, 17.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, -1.3265F, 0.0F));
		osso(p, "braco5_3", "braco5_3_r3", CubeListBuilder.create().texOffs(788, 34).addBox(-10.0F, 0.0F, -0.5F, 20.0F, 17.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, -2.3736F, 0.0F));
		osso(p, "braco5_3", "braco5_4", CubeListBuilder.create().texOffs(388, 34).addBox(-1.5F, 0.0F, -1.5F, 3.0F, 17.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 17.0F, 0.0F, -0.0854F, 0.0F, 0.0304F));
		osso(p, "braco5_4", "braco5_4_r1", CubeListBuilder.create().texOffs(830, 34).addBox(-9.0F, 0.0F, -0.5F, 18.0F, 17.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, -0.4189F, 0.0F));
		osso(p, "braco5_4", "braco5_4_r2", CubeListBuilder.create().texOffs(868, 34).addBox(-9.0F, 0.0F, -0.5F, 18.0F, 17.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, -1.4661F, 0.0F));
		osso(p, "braco5_4", "braco5_4_r3", CubeListBuilder.create().texOffs(906, 34).addBox(-9.0F, 0.0F, -0.5F, 18.0F, 17.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, -2.5133F, 0.0F));
		osso(p, "braco5_4", "braco5_5", CubeListBuilder.create().texOffs(408, 34).addBox(-1.0F, 0.0F, -1.0F, 2.0F, 17.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 17.0F, 0.0F, -0.0851F, 0.0F, -0.047F));
		osso(p, "braco5_5", "braco5_5_r1", CubeListBuilder.create().texOffs(944, 34).addBox(-8.0F, 0.0F, -0.5F, 16.0F, 17.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, -0.5585F, 0.0F));
	}

	private static void parte4(Map<String, PartDefinition> p) {
		osso(p, "braco5_5", "braco5_5_r2", CubeListBuilder.create().texOffs(978, 34).addBox(-8.0F, 0.0F, -0.5F, 16.0F, 17.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, -1.6057F, 0.0F));
		osso(p, "braco5_5", "braco5_5_r3", CubeListBuilder.create().texOffs(0, 60).addBox(-8.0F, 0.0F, -0.5F, 16.0F, 17.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, -2.6529F, 0.0F));
		osso(p, "braco5_5", "braco5_6", CubeListBuilder.create().texOffs(400, 34).addBox(-1.0F, 0.0F, -1.0F, 2.0F, 17.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 17.0F, 0.0F, -0.0121F, 0.0F, 0.0593F));
		osso(p, "braco5_6", "braco5_6_r1", CubeListBuilder.create().texOffs(34, 60).addBox(-7.0F, 0.0F, -0.5F, 14.0F, 17.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, -0.6981F, 0.0F));
		osso(p, "braco5_6", "braco5_6_r2", CubeListBuilder.create().texOffs(64, 60).addBox(-7.0F, 0.0F, -0.5F, 14.0F, 17.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, -1.7453F, 0.0F));
		osso(p, "braco5_6", "braco5_6_r3", CubeListBuilder.create().texOffs(94, 60).addBox(-7.0F, 0.0F, -0.5F, 14.0F, 17.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, -2.7925F, 0.0F));
		osso(p, "braco5_6", "braco5_7", CubeListBuilder.create().texOffs(1012, 34).addBox(-0.5F, 0.0F, -0.5F, 1.0F, 17.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 17.0F, 0.0F, -0.0249F, 0.0F, -0.0476F));
		osso(p, "braco5_7", "braco5_7_r1", CubeListBuilder.create().texOffs(124, 60).addBox(-6.0F, 0.0F, -0.5F, 12.0F, 17.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, -0.8378F, 0.0F));
		osso(p, "braco5_7", "braco5_7_r2", CubeListBuilder.create().texOffs(150, 60).addBox(-6.0F, 0.0F, -0.5F, 12.0F, 17.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, -1.885F, 0.0F));
		osso(p, "braco5_7", "braco5_7_r3", CubeListBuilder.create().texOffs(176, 60).addBox(-6.0F, 0.0F, -0.5F, 12.0F, 17.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, -2.9322F, 0.0F));
		osso(p, "bracos", "braco6", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, -5.236F, 0.0F));
		osso(p, "braco6", "braco6_1", CubeListBuilder.create().texOffs(336, 34).addBox(-2.5F, 0.0F, -2.5F, 5.0F, 17.0F, 5.0F, new CubeDeformation(0.0F)).texOffs(416, 34).addBox(-12.0F, 0.0F, -0.5F, 24.0F, 17.0F, 1.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(0.0F, 10.0F, 8.0F, 0.2269F, 0.0F, 0.0F));
		osso(p, "braco6_1", "braco6_1_r1", CubeListBuilder.create().texOffs(466, 34).addBox(-12.0F, 0.0F, -0.5F, 24.0F, 17.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, -1.0472F, 0.0F));
		osso(p, "braco6_1", "braco6_1_r2", CubeListBuilder.create().texOffs(516, 34).addBox(-12.0F, 0.0F, -0.5F, 24.0F, 17.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, -2.0944F, 0.0F));
		osso(p, "braco6_1", "braco6_2", CubeListBuilder.create().texOffs(372, 34).addBox(-2.0F, 0.0F, -2.0F, 4.0F, 17.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 17.0F, 0.0F, -0.0988F, 0.0F, 0.0627F));
		osso(p, "braco6_2", "braco6_2_r1", CubeListBuilder.create().texOffs(566, 34).addBox(-11.0F, 0.0F, -0.5F, 22.0F, 17.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, -0.1396F, 0.0F));
		osso(p, "braco6_2", "braco6_2_r2", CubeListBuilder.create().texOffs(612, 34).addBox(-11.0F, 0.0F, -0.5F, 22.0F, 17.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, -1.1868F, 0.0F));
		osso(p, "braco6_2", "braco6_2_r3", CubeListBuilder.create().texOffs(658, 34).addBox(-11.0F, 0.0F, -0.5F, 22.0F, 17.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, -2.234F, 0.0F));
		osso(p, "braco6_2", "braco6_3", CubeListBuilder.create().texOffs(356, 34).addBox(-2.0F, 0.0F, -2.0F, 4.0F, 17.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 17.0F, 0.0F, -0.0156F, 0.0F, -0.0462F));
		osso(p, "braco6_3", "braco6_3_r1", CubeListBuilder.create().texOffs(704, 34).addBox(-10.0F, 0.0F, -0.5F, 20.0F, 17.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, -0.2793F, 0.0F));
		osso(p, "braco6_3", "braco6_3_r2", CubeListBuilder.create().texOffs(746, 34).addBox(-10.0F, 0.0F, -0.5F, 20.0F, 17.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, -1.3265F, 0.0F));
		osso(p, "braco6_3", "braco6_3_r3", CubeListBuilder.create().texOffs(788, 34).addBox(-10.0F, 0.0F, -0.5F, 20.0F, 17.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, -2.3736F, 0.0F));
		osso(p, "braco6_3", "braco6_4", CubeListBuilder.create().texOffs(388, 34).addBox(-1.5F, 0.0F, -1.5F, 3.0F, 17.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 17.0F, 0.0F, -0.0883F, 0.0F, 0.0104F));
		osso(p, "braco6_4", "braco6_4_r1", CubeListBuilder.create().texOffs(830, 34).addBox(-9.0F, 0.0F, -0.5F, 18.0F, 17.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, -0.4189F, 0.0F));
		osso(p, "braco6_4", "braco6_4_r2", CubeListBuilder.create().texOffs(868, 34).addBox(-9.0F, 0.0F, -0.5F, 18.0F, 17.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, -1.4661F, 0.0F));
		osso(p, "braco6_4", "braco6_4_r3", CubeListBuilder.create().texOffs(906, 34).addBox(-9.0F, 0.0F, -0.5F, 18.0F, 17.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, -2.5133F, 0.0F));
		osso(p, "braco6_4", "braco6_5", CubeListBuilder.create().texOffs(408, 34).addBox(-1.0F, 0.0F, -1.0F, 2.0F, 17.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 17.0F, 0.0F, -0.0821F, 0.0F, -0.0631F));
		osso(p, "braco6_5", "braco6_5_r1", CubeListBuilder.create().texOffs(944, 34).addBox(-8.0F, 0.0F, -0.5F, 16.0F, 17.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, -0.5585F, 0.0F));
		osso(p, "braco6_5", "braco6_5_r2", CubeListBuilder.create().texOffs(978, 34).addBox(-8.0F, 0.0F, -0.5F, 16.0F, 17.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, -1.6057F, 0.0F));
		osso(p, "braco6_5", "braco6_5_r3", CubeListBuilder.create().texOffs(0, 60).addBox(-8.0F, 0.0F, -0.5F, 16.0F, 17.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, -2.6529F, 0.0F));
		osso(p, "braco6_5", "braco6_6", CubeListBuilder.create().texOffs(400, 34).addBox(-1.0F, 0.0F, -1.0F, 2.0F, 17.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 17.0F, 0.0F, -0.0179F, 0.0F, 0.038F));
		osso(p, "braco6_6", "braco6_6_r1", CubeListBuilder.create().texOffs(34, 60).addBox(-7.0F, 0.0F, -0.5F, 14.0F, 17.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, -0.6981F, 0.0F));
		osso(p, "braco6_6", "braco6_6_r2", CubeListBuilder.create().texOffs(64, 60).addBox(-7.0F, 0.0F, -0.5F, 14.0F, 17.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, -1.7453F, 0.0F));
		osso(p, "braco6_6", "braco6_6_r3", CubeListBuilder.create().texOffs(94, 60).addBox(-7.0F, 0.0F, -0.5F, 14.0F, 17.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, -2.7925F, 0.0F));
		osso(p, "braco6_6", "braco6_7", CubeListBuilder.create().texOffs(1012, 34).addBox(-0.5F, 0.0F, -0.5F, 1.0F, 17.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 17.0F, 0.0F, -0.0597F, 0.0F, 0.01F));
		osso(p, "braco6_7", "braco6_7_r1", CubeListBuilder.create().texOffs(124, 60).addBox(-6.0F, 0.0F, -0.5F, 12.0F, 17.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, -0.8378F, 0.0F));
		osso(p, "braco6_7", "braco6_7_r2", CubeListBuilder.create().texOffs(150, 60).addBox(-6.0F, 0.0F, -0.5F, 12.0F, 17.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, -1.885F, 0.0F));
		osso(p, "braco6_7", "braco6_7_r3", CubeListBuilder.create().texOffs(176, 60).addBox(-6.0F, 0.0F, -0.5F, 12.0F, 17.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, -2.9322F, 0.0F));
		osso(p, "agua_viva", "sino", CubeListBuilder.create(), PartPose.offset(0.0F, 0.0F, 0.0F));
		osso(p, "sino", "tent1", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, -0.0524F, 0.0F));
	}

	private static void parte5(Map<String, PartDefinition> p) {
		osso(p, "tent1", "tent1_1", CubeListBuilder.create().texOffs(656, 0).addBox(-1.0F, 0.0F, -1.0F, 2.0F, 30.0F, 2.0F, new CubeDeformation(0.45F)), PartPose.offsetAndRotation(0.0F, 3.1408F, 47.7958F, 0.0018F, 0.0F, 0.0594F));
		osso(p, "tent1_1", "tent1_2", CubeListBuilder.create().texOffs(648, 0).addBox(-1.0F, 0.0F, -1.0F, 2.0F, 30.0F, 2.0F, new CubeDeformation(0.22F)), PartPose.offsetAndRotation(0.0F, 30.0F, 0.0F, -0.0185F, 0.0F, -0.025F));
		osso(p, "tent1_2", "tent1_3", CubeListBuilder.create().texOffs(640, 0).addBox(-1.0F, 0.0F, -1.0F, 2.0F, 30.0F, 2.0F, new CubeDeformation(-0.01F)), PartPose.offsetAndRotation(0.0F, 30.0F, 0.0F, -0.0059F, 0.0F, 0.0666F));
		osso(p, "tent1_3", "tent1_4", CubeListBuilder.create().texOffs(632, 0).addBox(-1.0F, 0.0F, -1.0F, 2.0F, 30.0F, 2.0F, new CubeDeformation(-0.24F)), PartPose.offsetAndRotation(0.0F, 30.0F, 0.0F, -0.0581F, 0.0F, -0.0141F));
		osso(p, "tent1_4", "tent1_5", CubeListBuilder.create().texOffs(624, 0).addBox(-1.0F, 0.0F, -1.0F, 2.0F, 30.0F, 2.0F, new CubeDeformation(-0.47F)), PartPose.offsetAndRotation(0.0F, 30.0F, 0.0F, -0.0507F, 0.0F, 0.0761F));
		osso(p, "tent1_5", "tent1_6", CubeListBuilder.create().texOffs(616, 0).addBox(-1.0F, 0.0F, -1.0F, 2.0F, 30.0F, 2.0F, new CubeDeformation(-0.7F)), PartPose.offsetAndRotation(0.0F, 30.0F, 0.0F, 0.0512F, 0.0F, -0.0319F));
		osso(p, "sino", "tent2", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, -0.3142F, 0.0F));
		osso(p, "tent2", "tent2_1", CubeListBuilder.create().texOffs(656, 0).addBox(-1.0F, 0.0F, -1.0F, 2.0F, 30.0F, 2.0F, new CubeDeformation(0.45F)), PartPose.offsetAndRotation(0.0F, 3.1408F, 47.7958F, 0.0629F, 0.0F, 0.0842F));
		osso(p, "tent2_1", "tent2_2", CubeListBuilder.create().texOffs(648, 0).addBox(-1.0F, 0.0F, -1.0F, 2.0F, 30.0F, 2.0F, new CubeDeformation(0.22F)), PartPose.offsetAndRotation(0.0F, 30.0F, 0.0F, 0.02F, 0.0F, -0.0825F));
		osso(p, "tent2_2", "tent2_3", CubeListBuilder.create().texOffs(640, 0).addBox(-1.0F, 0.0F, -1.0F, 2.0F, 30.0F, 2.0F, new CubeDeformation(-0.01F)), PartPose.offsetAndRotation(0.0F, 30.0F, 0.0F, 0.0107F, 0.0F, -0.0855F));
		osso(p, "tent2_3", "tent2_4", CubeListBuilder.create().texOffs(632, 0).addBox(-1.0F, 0.0F, -1.0F, 2.0F, 30.0F, 2.0F, new CubeDeformation(-0.24F)), PartPose.offsetAndRotation(0.0F, 30.0F, 0.0F, -0.0554F, 0.0F, -0.0307F));
		osso(p, "tent2_4", "tent2_5", CubeListBuilder.create().texOffs(624, 0).addBox(-1.0F, 0.0F, -1.0F, 2.0F, 30.0F, 2.0F, new CubeDeformation(-0.47F)), PartPose.offsetAndRotation(0.0F, 30.0F, 0.0F, 0.0639F, 0.0F, -0.0577F));
		osso(p, "sino", "tent3", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, -0.576F, 0.0F));
		osso(p, "tent3", "tent3_1", CubeListBuilder.create().texOffs(656, 0).addBox(-1.0F, 0.0F, -1.0F, 2.0F, 30.0F, 2.0F, new CubeDeformation(0.45F)), PartPose.offsetAndRotation(0.0F, 3.1408F, 47.7958F, 0.0045F, 0.0F, 0.0693F));
		osso(p, "tent3_1", "tent3_2", CubeListBuilder.create().texOffs(648, 0).addBox(-1.0F, 0.0F, -1.0F, 2.0F, 30.0F, 2.0F, new CubeDeformation(0.22F)), PartPose.offsetAndRotation(0.0F, 30.0F, 0.0F, -0.0761F, 0.0F, -0.0393F));
		osso(p, "tent3_2", "tent3_3", CubeListBuilder.create().texOffs(640, 0).addBox(-1.0F, 0.0F, -1.0F, 2.0F, 30.0F, 2.0F, new CubeDeformation(-0.01F)), PartPose.offsetAndRotation(0.0F, 30.0F, 0.0F, 0.0561F, 0.0F, -0.0252F));
		osso(p, "tent3_3", "tent3_4", CubeListBuilder.create().texOffs(632, 0).addBox(-1.0F, 0.0F, -1.0F, 2.0F, 30.0F, 2.0F, new CubeDeformation(-0.24F)), PartPose.offsetAndRotation(0.0F, 30.0F, 0.0F, 0.0128F, 0.0F, 0.0163F));
		osso(p, "sino", "tent4", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, -0.8378F, 0.0F));
		osso(p, "tent4", "tent4_1", CubeListBuilder.create().texOffs(656, 0).addBox(-1.0F, 0.0F, -1.0F, 2.0F, 30.0F, 2.0F, new CubeDeformation(0.45F)), PartPose.offsetAndRotation(0.0F, 3.1408F, 47.7958F, 0.0178F, 0.0F, 0.0661F));
		osso(p, "tent4_1", "tent4_2", CubeListBuilder.create().texOffs(648, 0).addBox(-1.0F, 0.0F, -1.0F, 2.0F, 30.0F, 2.0F, new CubeDeformation(0.22F)), PartPose.offsetAndRotation(0.0F, 30.0F, 0.0F, 0.0435F, 0.0F, 0.0232F));
		osso(p, "tent4_2", "tent4_3", CubeListBuilder.create().texOffs(640, 0).addBox(-1.0F, 0.0F, -1.0F, 2.0F, 30.0F, 2.0F, new CubeDeformation(-0.01F)), PartPose.offsetAndRotation(0.0F, 30.0F, 0.0F, -0.0695F, 0.0F, -0.0501F));
		osso(p, "tent4_3", "tent4_4", CubeListBuilder.create().texOffs(632, 0).addBox(-1.0F, 0.0F, -1.0F, 2.0F, 30.0F, 2.0F, new CubeDeformation(-0.24F)), PartPose.offsetAndRotation(0.0F, 30.0F, 0.0F, 0.0091F, 0.0F, -0.0683F));
		osso(p, "tent4_4", "tent4_5", CubeListBuilder.create().texOffs(624, 0).addBox(-1.0F, 0.0F, -1.0F, 2.0F, 30.0F, 2.0F, new CubeDeformation(-0.47F)), PartPose.offsetAndRotation(0.0F, 30.0F, 0.0F, 0.0085F, 0.0F, -0.0562F));
		osso(p, "tent4_5", "tent4_6", CubeListBuilder.create().texOffs(616, 0).addBox(-1.0F, 0.0F, -1.0F, 2.0F, 30.0F, 2.0F, new CubeDeformation(-0.7F)), PartPose.offsetAndRotation(0.0F, 30.0F, 0.0F, -0.071F, 0.0F, -0.0455F));
		osso(p, "sino", "tent5", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, -1.0996F, 0.0F));
		osso(p, "tent5", "tent5_1", CubeListBuilder.create().texOffs(656, 0).addBox(-1.0F, 0.0F, -1.0F, 2.0F, 30.0F, 2.0F, new CubeDeformation(0.45F)), PartPose.offsetAndRotation(0.0F, 3.1408F, 47.7958F, 0.0167F, 0.0F, -0.0041F));
		osso(p, "tent5_1", "tent5_2", CubeListBuilder.create().texOffs(648, 0).addBox(-1.0F, 0.0F, -1.0F, 2.0F, 30.0F, 2.0F, new CubeDeformation(0.22F)), PartPose.offsetAndRotation(0.0F, 30.0F, 0.0F, 0.0198F, 0.0F, 0.0611F));
		osso(p, "tent5_2", "tent5_3", CubeListBuilder.create().texOffs(640, 0).addBox(-1.0F, 0.0F, -1.0F, 2.0F, 30.0F, 2.0F, new CubeDeformation(-0.01F)), PartPose.offsetAndRotation(0.0F, 30.0F, 0.0F, -0.0386F, 0.0F, 0.04F));
		osso(p, "tent5_3", "tent5_4", CubeListBuilder.create().texOffs(632, 0).addBox(-1.0F, 0.0F, -1.0F, 2.0F, 30.0F, 2.0F, new CubeDeformation(-0.24F)), PartPose.offsetAndRotation(0.0F, 30.0F, 0.0F, -0.0186F, 0.0F, 0.0181F));
		osso(p, "tent5_4", "tent5_5", CubeListBuilder.create().texOffs(624, 0).addBox(-1.0F, 0.0F, -1.0F, 2.0F, 30.0F, 2.0F, new CubeDeformation(-0.47F)), PartPose.offsetAndRotation(0.0F, 30.0F, 0.0F, 0.0257F, 0.0F, 0.0184F));
		osso(p, "sino", "tent6", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, -1.3614F, 0.0F));
		osso(p, "tent6", "tent6_1", CubeListBuilder.create().texOffs(656, 0).addBox(-1.0F, 0.0F, -1.0F, 2.0F, 30.0F, 2.0F, new CubeDeformation(0.45F)), PartPose.offsetAndRotation(0.0F, 3.1408F, 47.7958F, 0.0252F, 0.0F, 0.0386F));
		osso(p, "tent6_1", "tent6_2", CubeListBuilder.create().texOffs(648, 0).addBox(-1.0F, 0.0F, -1.0F, 2.0F, 30.0F, 2.0F, new CubeDeformation(0.22F)), PartPose.offsetAndRotation(0.0F, 30.0F, 0.0F, 0.011F, 0.0F, 0.0321F));
		osso(p, "tent6_2", "tent6_3", CubeListBuilder.create().texOffs(640, 0).addBox(-1.0F, 0.0F, -1.0F, 2.0F, 30.0F, 2.0F, new CubeDeformation(-0.01F)), PartPose.offsetAndRotation(0.0F, 30.0F, 0.0F, 0.0567F, 0.0F, -0.0169F));
		osso(p, "tent6_3", "tent6_4", CubeListBuilder.create().texOffs(632, 0).addBox(-1.0F, 0.0F, -1.0F, 2.0F, 30.0F, 2.0F, new CubeDeformation(-0.24F)), PartPose.offsetAndRotation(0.0F, 30.0F, 0.0F, 0.0597F, 0.0F, -0.0512F));
		osso(p, "tent6_4", "tent6_5", CubeListBuilder.create().texOffs(624, 0).addBox(-1.0F, 0.0F, -1.0F, 2.0F, 30.0F, 2.0F, new CubeDeformation(-0.47F)), PartPose.offsetAndRotation(0.0F, 30.0F, 0.0F, -0.0753F, 0.0F, 0.0797F));
		osso(p, "tent6_5", "tent6_6", CubeListBuilder.create().texOffs(616, 0).addBox(-1.0F, 0.0F, -1.0F, 2.0F, 30.0F, 2.0F, new CubeDeformation(-0.7F)), PartPose.offsetAndRotation(0.0F, 30.0F, 0.0F, 0.0533F, 0.0F, 0.045F));
		osso(p, "sino", "tent7", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, -1.6232F, 0.0F));
		osso(p, "tent7", "tent7_1", CubeListBuilder.create().texOffs(656, 0).addBox(-1.0F, 0.0F, -1.0F, 2.0F, 30.0F, 2.0F, new CubeDeformation(0.45F)), PartPose.offsetAndRotation(0.0F, 3.1408F, 47.7958F, 0.0016F, 0.0F, 0.0072F));
		osso(p, "tent7_1", "tent7_2", CubeListBuilder.create().texOffs(648, 0).addBox(-1.0F, 0.0F, -1.0F, 2.0F, 30.0F, 2.0F, new CubeDeformation(0.22F)), PartPose.offsetAndRotation(0.0F, 30.0F, 0.0F, 0.0325F, 0.0F, 0.029F));
	}

	private static void parte6(Map<String, PartDefinition> p) {
		osso(p, "tent7_2", "tent7_3", CubeListBuilder.create().texOffs(640, 0).addBox(-1.0F, 0.0F, -1.0F, 2.0F, 30.0F, 2.0F, new CubeDeformation(-0.01F)), PartPose.offsetAndRotation(0.0F, 30.0F, 0.0F, 0.0233F, 0.0F, -0.0285F));
		osso(p, "tent7_3", "tent7_4", CubeListBuilder.create().texOffs(632, 0).addBox(-1.0F, 0.0F, -1.0F, 2.0F, 30.0F, 2.0F, new CubeDeformation(-0.24F)), PartPose.offsetAndRotation(0.0F, 30.0F, 0.0F, 0.0098F, 0.0F, -0.0365F));
		osso(p, "sino", "tent8", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, -1.885F, 0.0F));
		osso(p, "tent8", "tent8_1", CubeListBuilder.create().texOffs(656, 0).addBox(-1.0F, 0.0F, -1.0F, 2.0F, 30.0F, 2.0F, new CubeDeformation(0.45F)), PartPose.offsetAndRotation(0.0F, 3.1408F, 47.7958F, 0.0381F, 0.0F, -0.081F));
		osso(p, "tent8_1", "tent8_2", CubeListBuilder.create().texOffs(648, 0).addBox(-1.0F, 0.0F, -1.0F, 2.0F, 30.0F, 2.0F, new CubeDeformation(0.22F)), PartPose.offsetAndRotation(0.0F, 30.0F, 0.0F, 0.0081F, 0.0F, 0.0486F));
		osso(p, "tent8_2", "tent8_3", CubeListBuilder.create().texOffs(640, 0).addBox(-1.0F, 0.0F, -1.0F, 2.0F, 30.0F, 2.0F, new CubeDeformation(-0.01F)), PartPose.offsetAndRotation(0.0F, 30.0F, 0.0F, 0.0564F, 0.0F, -0.0385F));
		osso(p, "tent8_3", "tent8_4", CubeListBuilder.create().texOffs(632, 0).addBox(-1.0F, 0.0F, -1.0F, 2.0F, 30.0F, 2.0F, new CubeDeformation(-0.24F)), PartPose.offsetAndRotation(0.0F, 30.0F, 0.0F, -0.0114F, 0.0F, -0.078F));
		osso(p, "tent8_4", "tent8_5", CubeListBuilder.create().texOffs(624, 0).addBox(-1.0F, 0.0F, -1.0F, 2.0F, 30.0F, 2.0F, new CubeDeformation(-0.47F)), PartPose.offsetAndRotation(0.0F, 30.0F, 0.0F, -0.0505F, 0.0F, -0.0243F));
		osso(p, "sino", "tent9", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, -2.1468F, 0.0F));
		osso(p, "tent9", "tent9_1", CubeListBuilder.create().texOffs(656, 0).addBox(-1.0F, 0.0F, -1.0F, 2.0F, 30.0F, 2.0F, new CubeDeformation(0.45F)), PartPose.offsetAndRotation(0.0F, 3.1408F, 47.7958F, 0.0065F, 0.0F, -0.0818F));
		osso(p, "tent9_1", "tent9_2", CubeListBuilder.create().texOffs(648, 0).addBox(-1.0F, 0.0F, -1.0F, 2.0F, 30.0F, 2.0F, new CubeDeformation(0.22F)), PartPose.offsetAndRotation(0.0F, 30.0F, 0.0F, -0.0603F, 0.0F, 0.0804F));
		osso(p, "tent9_2", "tent9_3", CubeListBuilder.create().texOffs(640, 0).addBox(-1.0F, 0.0F, -1.0F, 2.0F, 30.0F, 2.0F, new CubeDeformation(-0.01F)), PartPose.offsetAndRotation(0.0F, 30.0F, 0.0F, 0.0582F, 0.0F, -0.0207F));
		osso(p, "tent9_3", "tent9_4", CubeListBuilder.create().texOffs(632, 0).addBox(-1.0F, 0.0F, -1.0F, 2.0F, 30.0F, 2.0F, new CubeDeformation(-0.24F)), PartPose.offsetAndRotation(0.0F, 30.0F, 0.0F, -0.004F, 0.0F, -0.0373F));
		osso(p, "tent9_4", "tent9_5", CubeListBuilder.create().texOffs(624, 0).addBox(-1.0F, 0.0F, -1.0F, 2.0F, 30.0F, 2.0F, new CubeDeformation(-0.47F)), PartPose.offsetAndRotation(0.0F, 30.0F, 0.0F, 0.0035F, 0.0F, 0.0824F));
		osso(p, "tent9_5", "tent9_6", CubeListBuilder.create().texOffs(616, 0).addBox(-1.0F, 0.0F, -1.0F, 2.0F, 30.0F, 2.0F, new CubeDeformation(-0.7F)), PartPose.offsetAndRotation(0.0F, 30.0F, 0.0F, 0.0104F, 0.0F, 0.0871F));
		osso(p, "sino", "tent10", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, -2.4086F, 0.0F));
		osso(p, "tent10", "tent10_1", CubeListBuilder.create().texOffs(656, 0).addBox(-1.0F, 0.0F, -1.0F, 2.0F, 30.0F, 2.0F, new CubeDeformation(0.45F)), PartPose.offsetAndRotation(0.0F, 3.1408F, 47.7958F, 0.0685F, 0.0F, -0.0835F));
		osso(p, "tent10_1", "tent10_2", CubeListBuilder.create().texOffs(648, 0).addBox(-1.0F, 0.0F, -1.0F, 2.0F, 30.0F, 2.0F, new CubeDeformation(0.22F)), PartPose.offsetAndRotation(0.0F, 30.0F, 0.0F, -0.0261F, 0.0F, 0.0511F));
		osso(p, "tent10_2", "tent10_3", CubeListBuilder.create().texOffs(640, 0).addBox(-1.0F, 0.0F, -1.0F, 2.0F, 30.0F, 2.0F, new CubeDeformation(-0.01F)), PartPose.offsetAndRotation(0.0F, 30.0F, 0.0F, -0.0058F, 0.0F, 0.0359F));
		osso(p, "tent10_3", "tent10_4", CubeListBuilder.create().texOffs(632, 0).addBox(-1.0F, 0.0F, -1.0F, 2.0F, 30.0F, 2.0F, new CubeDeformation(-0.24F)), PartPose.offsetAndRotation(0.0F, 30.0F, 0.0F, 0.032F, 0.0F, 0.012F));
		osso(p, "tent10_4", "tent10_5", CubeListBuilder.create().texOffs(624, 0).addBox(-1.0F, 0.0F, -1.0F, 2.0F, 30.0F, 2.0F, new CubeDeformation(-0.47F)), PartPose.offsetAndRotation(0.0F, 30.0F, 0.0F, -0.0313F, 0.0F, -0.0218F));
		osso(p, "tent10_5", "tent10_6", CubeListBuilder.create().texOffs(616, 0).addBox(-1.0F, 0.0F, -1.0F, 2.0F, 30.0F, 2.0F, new CubeDeformation(-0.7F)), PartPose.offsetAndRotation(0.0F, 30.0F, 0.0F, 0.0459F, 0.0F, 0.0032F));
		osso(p, "sino", "tent11", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, -2.6704F, 0.0F));
		osso(p, "tent11", "tent11_1", CubeListBuilder.create().texOffs(656, 0).addBox(-1.0F, 0.0F, -1.0F, 2.0F, 30.0F, 2.0F, new CubeDeformation(0.45F)), PartPose.offsetAndRotation(0.0F, 3.1408F, 47.7958F, 0.0079F, 0.0F, -0.035F));
		osso(p, "tent11_1", "tent11_2", CubeListBuilder.create().texOffs(648, 0).addBox(-1.0F, 0.0F, -1.0F, 2.0F, 30.0F, 2.0F, new CubeDeformation(0.22F)), PartPose.offsetAndRotation(0.0F, 30.0F, 0.0F, -0.0766F, 0.0F, -0.0738F));
		osso(p, "tent11_2", "tent11_3", CubeListBuilder.create().texOffs(640, 0).addBox(-1.0F, 0.0F, -1.0F, 2.0F, 30.0F, 2.0F, new CubeDeformation(-0.01F)), PartPose.offsetAndRotation(0.0F, 30.0F, 0.0F, -0.0422F, 0.0F, 0.0763F));
		osso(p, "sino", "tent12", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, -2.9322F, 0.0F));
		osso(p, "tent12", "tent12_1", CubeListBuilder.create().texOffs(656, 0).addBox(-1.0F, 0.0F, -1.0F, 2.0F, 30.0F, 2.0F, new CubeDeformation(0.45F)), PartPose.offsetAndRotation(0.0F, 3.1408F, 47.7958F, 0.0135F, 0.0F, -0.0803F));
		osso(p, "tent12_1", "tent12_2", CubeListBuilder.create().texOffs(648, 0).addBox(-1.0F, 0.0F, -1.0F, 2.0F, 30.0F, 2.0F, new CubeDeformation(0.22F)), PartPose.offsetAndRotation(0.0F, 30.0F, 0.0F, -0.0464F, 0.0F, 0.0107F));
		osso(p, "tent12_2", "tent12_3", CubeListBuilder.create().texOffs(640, 0).addBox(-1.0F, 0.0F, -1.0F, 2.0F, 30.0F, 2.0F, new CubeDeformation(-0.01F)), PartPose.offsetAndRotation(0.0F, 30.0F, 0.0F, -0.0679F, 0.0F, -0.0107F));
		osso(p, "tent12_3", "tent12_4", CubeListBuilder.create().texOffs(632, 0).addBox(-1.0F, 0.0F, -1.0F, 2.0F, 30.0F, 2.0F, new CubeDeformation(-0.24F)), PartPose.offsetAndRotation(0.0F, 30.0F, 0.0F, -0.0604F, 0.0F, 0.0219F));
		osso(p, "tent12_4", "tent12_5", CubeListBuilder.create().texOffs(624, 0).addBox(-1.0F, 0.0F, -1.0F, 2.0F, 30.0F, 2.0F, new CubeDeformation(-0.47F)), PartPose.offsetAndRotation(0.0F, 30.0F, 0.0F, -0.0822F, 0.0F, -0.0413F));
		osso(p, "tent12_5", "tent12_6", CubeListBuilder.create().texOffs(616, 0).addBox(-1.0F, 0.0F, -1.0F, 2.0F, 30.0F, 2.0F, new CubeDeformation(-0.7F)), PartPose.offsetAndRotation(0.0F, 30.0F, 0.0F, 0.0372F, 0.0F, -0.008F));
		osso(p, "sino", "tent13", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, -3.194F, 0.0F));
		osso(p, "tent13", "tent13_1", CubeListBuilder.create().texOffs(656, 0).addBox(-1.0F, 0.0F, -1.0F, 2.0F, 30.0F, 2.0F, new CubeDeformation(0.45F)), PartPose.offsetAndRotation(0.0F, 3.1408F, 47.7958F, 0.0602F, 0.0F, 0.0212F));
		osso(p, "tent13_1", "tent13_2", CubeListBuilder.create().texOffs(648, 0).addBox(-1.0F, 0.0F, -1.0F, 2.0F, 30.0F, 2.0F, new CubeDeformation(0.22F)), PartPose.offsetAndRotation(0.0F, 30.0F, 0.0F, 0.0284F, 0.0F, 0.078F));
		osso(p, "tent13_2", "tent13_3", CubeListBuilder.create().texOffs(640, 0).addBox(-1.0F, 0.0F, -1.0F, 2.0F, 30.0F, 2.0F, new CubeDeformation(-0.01F)), PartPose.offsetAndRotation(0.0F, 30.0F, 0.0F, -0.0493F, 0.0F, 0.0027F));
		osso(p, "tent13_3", "tent13_4", CubeListBuilder.create().texOffs(632, 0).addBox(-1.0F, 0.0F, -1.0F, 2.0F, 30.0F, 2.0F, new CubeDeformation(-0.24F)), PartPose.offsetAndRotation(0.0F, 30.0F, 0.0F, -0.0627F, 0.0F, -0.0662F));
		osso(p, "tent13_4", "tent13_5", CubeListBuilder.create().texOffs(624, 0).addBox(-1.0F, 0.0F, -1.0F, 2.0F, 30.0F, 2.0F, new CubeDeformation(-0.47F)), PartPose.offsetAndRotation(0.0F, 30.0F, 0.0F, -0.0025F, 0.0F, 0.026F));
		osso(p, "tent13_5", "tent13_6", CubeListBuilder.create().texOffs(616, 0).addBox(-1.0F, 0.0F, -1.0F, 2.0F, 30.0F, 2.0F, new CubeDeformation(-0.7F)), PartPose.offsetAndRotation(0.0F, 30.0F, 0.0F, -0.0793F, 0.0F, -0.0679F));
	}

	private static void parte7(Map<String, PartDefinition> p) {
		osso(p, "sino", "tent14", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, -3.4558F, 0.0F));
		osso(p, "tent14", "tent14_1", CubeListBuilder.create().texOffs(656, 0).addBox(-1.0F, 0.0F, -1.0F, 2.0F, 30.0F, 2.0F, new CubeDeformation(0.45F)), PartPose.offsetAndRotation(0.0F, 3.1408F, 47.7958F, 0.0939F, 0.0F, 0.023F));
		osso(p, "tent14_1", "tent14_2", CubeListBuilder.create().texOffs(648, 0).addBox(-1.0F, 0.0F, -1.0F, 2.0F, 30.0F, 2.0F, new CubeDeformation(0.22F)), PartPose.offsetAndRotation(0.0F, 30.0F, 0.0F, -0.029F, 0.0F, 0.0245F));
		osso(p, "tent14_2", "tent14_3", CubeListBuilder.create().texOffs(640, 0).addBox(-1.0F, 0.0F, -1.0F, 2.0F, 30.0F, 2.0F, new CubeDeformation(-0.01F)), PartPose.offsetAndRotation(0.0F, 30.0F, 0.0F, 0.0237F, 0.0F, -0.0684F));
		osso(p, "tent14_3", "tent14_4", CubeListBuilder.create().texOffs(632, 0).addBox(-1.0F, 0.0F, -1.0F, 2.0F, 30.0F, 2.0F, new CubeDeformation(-0.24F)), PartPose.offsetAndRotation(0.0F, 30.0F, 0.0F, -0.0716F, 0.0F, 0.0097F));
		osso(p, "tent14_4", "tent14_5", CubeListBuilder.create().texOffs(624, 0).addBox(-1.0F, 0.0F, -1.0F, 2.0F, 30.0F, 2.0F, new CubeDeformation(-0.47F)), PartPose.offsetAndRotation(0.0F, 30.0F, 0.0F, -0.0202F, 0.0F, 0.0719F));
		osso(p, "sino", "tent15", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, -3.7176F, 0.0F));
		osso(p, "tent15", "tent15_1", CubeListBuilder.create().texOffs(656, 0).addBox(-1.0F, 0.0F, -1.0F, 2.0F, 30.0F, 2.0F, new CubeDeformation(0.45F)), PartPose.offsetAndRotation(0.0F, 3.1408F, 47.7958F, 0.081F, 0.0F, -0.0826F));
		osso(p, "tent15_1", "tent15_2", CubeListBuilder.create().texOffs(648, 0).addBox(-1.0F, 0.0F, -1.0F, 2.0F, 30.0F, 2.0F, new CubeDeformation(0.22F)), PartPose.offsetAndRotation(0.0F, 30.0F, 0.0F, -0.0784F, 0.0F, 0.0507F));
		osso(p, "tent15_2", "tent15_3", CubeListBuilder.create().texOffs(640, 0).addBox(-1.0F, 0.0F, -1.0F, 2.0F, 30.0F, 2.0F, new CubeDeformation(-0.01F)), PartPose.offsetAndRotation(0.0F, 30.0F, 0.0F, -0.0428F, 0.0F, -0.0156F));
		osso(p, "tent15_3", "tent15_4", CubeListBuilder.create().texOffs(632, 0).addBox(-1.0F, 0.0F, -1.0F, 2.0F, 30.0F, 2.0F, new CubeDeformation(-0.24F)), PartPose.offsetAndRotation(0.0F, 30.0F, 0.0F, -0.0439F, 0.0F, -0.0418F));
		osso(p, "sino", "tent16", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, -3.9794F, 0.0F));
		osso(p, "tent16", "tent16_1", CubeListBuilder.create().texOffs(656, 0).addBox(-1.0F, 0.0F, -1.0F, 2.0F, 30.0F, 2.0F, new CubeDeformation(0.45F)), PartPose.offsetAndRotation(0.0F, 3.1408F, 47.7958F, 0.075F, 0.0F, 0.0426F));
		osso(p, "tent16_1", "tent16_2", CubeListBuilder.create().texOffs(648, 0).addBox(-1.0F, 0.0F, -1.0F, 2.0F, 30.0F, 2.0F, new CubeDeformation(0.22F)), PartPose.offsetAndRotation(0.0F, 30.0F, 0.0F, -0.0777F, 0.0F, -0.0059F));
		osso(p, "tent16_2", "tent16_3", CubeListBuilder.create().texOffs(640, 0).addBox(-1.0F, 0.0F, -1.0F, 2.0F, 30.0F, 2.0F, new CubeDeformation(-0.01F)), PartPose.offsetAndRotation(0.0F, 30.0F, 0.0F, -0.0745F, 0.0F, -0.0304F));
		osso(p, "tent16_3", "tent16_4", CubeListBuilder.create().texOffs(632, 0).addBox(-1.0F, 0.0F, -1.0F, 2.0F, 30.0F, 2.0F, new CubeDeformation(-0.24F)), PartPose.offsetAndRotation(0.0F, 30.0F, 0.0F, 0.0026F, 0.0F, -0.0507F));
		osso(p, "tent16_4", "tent16_5", CubeListBuilder.create().texOffs(624, 0).addBox(-1.0F, 0.0F, -1.0F, 2.0F, 30.0F, 2.0F, new CubeDeformation(-0.47F)), PartPose.offsetAndRotation(0.0F, 30.0F, 0.0F, -0.0853F, 0.0F, 0.0075F));
		osso(p, "tent16_5", "tent16_6", CubeListBuilder.create().texOffs(616, 0).addBox(-1.0F, 0.0F, -1.0F, 2.0F, 30.0F, 2.0F, new CubeDeformation(-0.7F)), PartPose.offsetAndRotation(0.0F, 30.0F, 0.0F, -0.0034F, 0.0F, -0.0693F));
		osso(p, "sino", "tent17", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, -4.2412F, 0.0F));
		osso(p, "tent17", "tent17_1", CubeListBuilder.create().texOffs(656, 0).addBox(-1.0F, 0.0F, -1.0F, 2.0F, 30.0F, 2.0F, new CubeDeformation(0.45F)), PartPose.offsetAndRotation(0.0F, 3.1408F, 47.7958F, 0.0132F, 0.0F, 0.0732F));
		osso(p, "tent17_1", "tent17_2", CubeListBuilder.create().texOffs(648, 0).addBox(-1.0F, 0.0F, -1.0F, 2.0F, 30.0F, 2.0F, new CubeDeformation(0.22F)), PartPose.offsetAndRotation(0.0F, 30.0F, 0.0F, 0.0506F, 0.0F, 0.0461F));
		osso(p, "tent17_2", "tent17_3", CubeListBuilder.create().texOffs(640, 0).addBox(-1.0F, 0.0F, -1.0F, 2.0F, 30.0F, 2.0F, new CubeDeformation(-0.01F)), PartPose.offsetAndRotation(0.0F, 30.0F, 0.0F, 0.0533F, 0.0F, 0.014F));
		osso(p, "tent17_3", "tent17_4", CubeListBuilder.create().texOffs(632, 0).addBox(-1.0F, 0.0F, -1.0F, 2.0F, 30.0F, 2.0F, new CubeDeformation(-0.24F)), PartPose.offsetAndRotation(0.0F, 30.0F, 0.0F, 0.0557F, 0.0F, -0.0094F));
		osso(p, "tent17_4", "tent17_5", CubeListBuilder.create().texOffs(624, 0).addBox(-1.0F, 0.0F, -1.0F, 2.0F, 30.0F, 2.0F, new CubeDeformation(-0.47F)), PartPose.offsetAndRotation(0.0F, 30.0F, 0.0F, -0.0394F, 0.0F, 0.04F));
		osso(p, "sino", "tent18", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, -4.5029F, 0.0F));
		osso(p, "tent18", "tent18_1", CubeListBuilder.create().texOffs(656, 0).addBox(-1.0F, 0.0F, -1.0F, 2.0F, 30.0F, 2.0F, new CubeDeformation(0.45F)), PartPose.offsetAndRotation(0.0F, 3.1408F, 47.7958F, 0.0027F, 0.0F, 0.0615F));
		osso(p, "tent18_1", "tent18_2", CubeListBuilder.create().texOffs(648, 0).addBox(-1.0F, 0.0F, -1.0F, 2.0F, 30.0F, 2.0F, new CubeDeformation(0.22F)), PartPose.offsetAndRotation(0.0F, 30.0F, 0.0F, -0.0617F, 0.0F, -0.0797F));
		osso(p, "tent18_2", "tent18_3", CubeListBuilder.create().texOffs(640, 0).addBox(-1.0F, 0.0F, -1.0F, 2.0F, 30.0F, 2.0F, new CubeDeformation(-0.01F)), PartPose.offsetAndRotation(0.0F, 30.0F, 0.0F, -0.0552F, 0.0F, -0.0595F));
		osso(p, "tent18_3", "tent18_4", CubeListBuilder.create().texOffs(632, 0).addBox(-1.0F, 0.0F, -1.0F, 2.0F, 30.0F, 2.0F, new CubeDeformation(-0.24F)), PartPose.offsetAndRotation(0.0F, 30.0F, 0.0F, -0.0363F, 0.0F, -0.028F));
		osso(p, "tent18_4", "tent18_5", CubeListBuilder.create().texOffs(624, 0).addBox(-1.0F, 0.0F, -1.0F, 2.0F, 30.0F, 2.0F, new CubeDeformation(-0.47F)), PartPose.offsetAndRotation(0.0F, 30.0F, 0.0F, -0.0784F, 0.0F, -0.0327F));
		osso(p, "tent18_5", "tent18_6", CubeListBuilder.create().texOffs(616, 0).addBox(-1.0F, 0.0F, -1.0F, 2.0F, 30.0F, 2.0F, new CubeDeformation(-0.7F)), PartPose.offsetAndRotation(0.0F, 30.0F, 0.0F, -0.0836F, 0.0F, -0.0649F));
		osso(p, "sino", "tent19", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, -4.7647F, 0.0F));
		osso(p, "tent19", "tent19_1", CubeListBuilder.create().texOffs(656, 0).addBox(-1.0F, 0.0F, -1.0F, 2.0F, 30.0F, 2.0F, new CubeDeformation(0.45F)), PartPose.offsetAndRotation(0.0F, 3.1408F, 47.7958F, 0.0988F, 0.0F, -0.0847F));
		osso(p, "tent19_1", "tent19_2", CubeListBuilder.create().texOffs(648, 0).addBox(-1.0F, 0.0F, -1.0F, 2.0F, 30.0F, 2.0F, new CubeDeformation(0.22F)), PartPose.offsetAndRotation(0.0F, 30.0F, 0.0F, 0.0F, 0.0F, 0.0325F));
		osso(p, "tent19_2", "tent19_3", CubeListBuilder.create().texOffs(640, 0).addBox(-1.0F, 0.0F, -1.0F, 2.0F, 30.0F, 2.0F, new CubeDeformation(-0.01F)), PartPose.offsetAndRotation(0.0F, 30.0F, 0.0F, 0.0015F, 0.0F, -0.0338F));
		osso(p, "tent19_3", "tent19_4", CubeListBuilder.create().texOffs(632, 0).addBox(-1.0F, 0.0F, -1.0F, 2.0F, 30.0F, 2.0F, new CubeDeformation(-0.24F)), PartPose.offsetAndRotation(0.0F, 30.0F, 0.0F, 0.0268F, 0.0F, -0.0855F));
		osso(p, "sino", "tent20", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, -5.0265F, 0.0F));
		osso(p, "tent20", "tent20_1", CubeListBuilder.create().texOffs(656, 0).addBox(-1.0F, 0.0F, -1.0F, 2.0F, 30.0F, 2.0F, new CubeDeformation(0.45F)), PartPose.offsetAndRotation(0.0F, 3.1408F, 47.7958F, 0.064F, 0.0F, -0.0583F));
		osso(p, "tent20_1", "tent20_2", CubeListBuilder.create().texOffs(648, 0).addBox(-1.0F, 0.0F, -1.0F, 2.0F, 30.0F, 2.0F, new CubeDeformation(0.22F)), PartPose.offsetAndRotation(0.0F, 30.0F, 0.0F, 0.0558F, 0.0F, -0.0488F));
		osso(p, "tent20_2", "tent20_3", CubeListBuilder.create().texOffs(640, 0).addBox(-1.0F, 0.0F, -1.0F, 2.0F, 30.0F, 2.0F, new CubeDeformation(-0.01F)), PartPose.offsetAndRotation(0.0F, 30.0F, 0.0F, -0.0856F, 0.0F, -0.0521F));
	}

	private static void parte8(Map<String, PartDefinition> p) {
		osso(p, "tent20_3", "tent20_4", CubeListBuilder.create().texOffs(632, 0).addBox(-1.0F, 0.0F, -1.0F, 2.0F, 30.0F, 2.0F, new CubeDeformation(-0.24F)), PartPose.offsetAndRotation(0.0F, 30.0F, 0.0F, -0.0266F, 0.0F, 0.0377F));
		osso(p, "tent20_4", "tent20_5", CubeListBuilder.create().texOffs(624, 0).addBox(-1.0F, 0.0F, -1.0F, 2.0F, 30.0F, 2.0F, new CubeDeformation(-0.47F)), PartPose.offsetAndRotation(0.0F, 30.0F, 0.0F, -0.0121F, 0.0F, -0.0829F));
		osso(p, "sino", "tent21", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, -5.2883F, 0.0F));
		osso(p, "tent21", "tent21_1", CubeListBuilder.create().texOffs(656, 0).addBox(-1.0F, 0.0F, -1.0F, 2.0F, 30.0F, 2.0F, new CubeDeformation(0.45F)), PartPose.offsetAndRotation(0.0F, 3.1408F, 47.7958F, 0.0746F, 0.0F, -0.0861F));
		osso(p, "tent21_1", "tent21_2", CubeListBuilder.create().texOffs(648, 0).addBox(-1.0F, 0.0F, -1.0F, 2.0F, 30.0F, 2.0F, new CubeDeformation(0.22F)), PartPose.offsetAndRotation(0.0F, 30.0F, 0.0F, -0.0622F, 0.0F, -0.0235F));
		osso(p, "tent21_2", "tent21_3", CubeListBuilder.create().texOffs(640, 0).addBox(-1.0F, 0.0F, -1.0F, 2.0F, 30.0F, 2.0F, new CubeDeformation(-0.01F)), PartPose.offsetAndRotation(0.0F, 30.0F, 0.0F, 0.0184F, 0.0F, -0.0436F));
		osso(p, "tent21_3", "tent21_4", CubeListBuilder.create().texOffs(632, 0).addBox(-1.0F, 0.0F, -1.0F, 2.0F, 30.0F, 2.0F, new CubeDeformation(-0.24F)), PartPose.offsetAndRotation(0.0F, 30.0F, 0.0F, -0.0338F, 0.0F, 0.0276F));
		osso(p, "tent21_4", "tent21_5", CubeListBuilder.create().texOffs(624, 0).addBox(-1.0F, 0.0F, -1.0F, 2.0F, 30.0F, 2.0F, new CubeDeformation(-0.47F)), PartPose.offsetAndRotation(0.0F, 30.0F, 0.0F, -0.0375F, 0.0F, 0.0459F));
		osso(p, "tent21_5", "tent21_6", CubeListBuilder.create().texOffs(616, 0).addBox(-1.0F, 0.0F, -1.0F, 2.0F, 30.0F, 2.0F, new CubeDeformation(-0.7F)), PartPose.offsetAndRotation(0.0F, 30.0F, 0.0F, 0.0056F, 0.0F, -0.0827F));
		osso(p, "sino", "tent22", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, -5.5501F, 0.0F));
		osso(p, "tent22", "tent22_1", CubeListBuilder.create().texOffs(656, 0).addBox(-1.0F, 0.0F, -1.0F, 2.0F, 30.0F, 2.0F, new CubeDeformation(0.45F)), PartPose.offsetAndRotation(0.0F, 3.1408F, 47.7958F, 0.0711F, 0.0F, 0.0622F));
		osso(p, "tent22_1", "tent22_2", CubeListBuilder.create().texOffs(648, 0).addBox(-1.0F, 0.0F, -1.0F, 2.0F, 30.0F, 2.0F, new CubeDeformation(0.22F)), PartPose.offsetAndRotation(0.0F, 30.0F, 0.0F, 0.0353F, 0.0F, 0.0288F));
		osso(p, "tent22_2", "tent22_3", CubeListBuilder.create().texOffs(640, 0).addBox(-1.0F, 0.0F, -1.0F, 2.0F, 30.0F, 2.0F, new CubeDeformation(-0.01F)), PartPose.offsetAndRotation(0.0F, 30.0F, 0.0F, -0.0594F, 0.0F, -0.0472F));
		osso(p, "tent22_3", "tent22_4", CubeListBuilder.create().texOffs(632, 0).addBox(-1.0F, 0.0F, -1.0F, 2.0F, 30.0F, 2.0F, new CubeDeformation(-0.24F)), PartPose.offsetAndRotation(0.0F, 30.0F, 0.0F, -0.0745F, 0.0F, 0.0189F));
		osso(p, "tent22_4", "tent22_5", CubeListBuilder.create().texOffs(624, 0).addBox(-1.0F, 0.0F, -1.0F, 2.0F, 30.0F, 2.0F, new CubeDeformation(-0.47F)), PartPose.offsetAndRotation(0.0F, 30.0F, 0.0F, 0.0606F, 0.0F, 0.0178F));
		osso(p, "tent22_5", "tent22_6", CubeListBuilder.create().texOffs(616, 0).addBox(-1.0F, 0.0F, -1.0F, 2.0F, 30.0F, 2.0F, new CubeDeformation(-0.7F)), PartPose.offsetAndRotation(0.0F, 30.0F, 0.0F, -0.0612F, 0.0F, -0.0303F));
		osso(p, "sino", "tent23", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, -5.8119F, 0.0F));
		osso(p, "tent23", "tent23_1", CubeListBuilder.create().texOffs(656, 0).addBox(-1.0F, 0.0F, -1.0F, 2.0F, 30.0F, 2.0F, new CubeDeformation(0.45F)), PartPose.offsetAndRotation(0.0F, 3.1408F, 47.7958F, 0.0792F, 0.0F, -0.0366F));
		osso(p, "tent23_1", "tent23_2", CubeListBuilder.create().texOffs(648, 0).addBox(-1.0F, 0.0F, -1.0F, 2.0F, 30.0F, 2.0F, new CubeDeformation(0.22F)), PartPose.offsetAndRotation(0.0F, 30.0F, 0.0F, 0.0002F, 0.0F, -0.0609F));
		osso(p, "tent23_2", "tent23_3", CubeListBuilder.create().texOffs(640, 0).addBox(-1.0F, 0.0F, -1.0F, 2.0F, 30.0F, 2.0F, new CubeDeformation(-0.01F)), PartPose.offsetAndRotation(0.0F, 30.0F, 0.0F, -0.0308F, 0.0F, 0.0726F));
		osso(p, "sino", "tent24", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, -6.0737F, 0.0F));
		osso(p, "tent24", "tent24_1", CubeListBuilder.create().texOffs(656, 0).addBox(-1.0F, 0.0F, -1.0F, 2.0F, 30.0F, 2.0F, new CubeDeformation(0.45F)), PartPose.offsetAndRotation(0.0F, 3.1408F, 47.7958F, 0.0727F, 0.0F, -0.0235F));
		osso(p, "tent24_1", "tent24_2", CubeListBuilder.create().texOffs(648, 0).addBox(-1.0F, 0.0F, -1.0F, 2.0F, 30.0F, 2.0F, new CubeDeformation(0.22F)), PartPose.offsetAndRotation(0.0F, 30.0F, 0.0F, -0.0268F, 0.0F, -0.0165F));
		osso(p, "tent24_2", "tent24_3", CubeListBuilder.create().texOffs(640, 0).addBox(-1.0F, 0.0F, -1.0F, 2.0F, 30.0F, 2.0F, new CubeDeformation(-0.01F)), PartPose.offsetAndRotation(0.0F, 30.0F, 0.0F, 0.0153F, 0.0F, 0.0012F));
		osso(p, "tent24_3", "tent24_4", CubeListBuilder.create().texOffs(632, 0).addBox(-1.0F, 0.0F, -1.0F, 2.0F, 30.0F, 2.0F, new CubeDeformation(-0.24F)), PartPose.offsetAndRotation(0.0F, 30.0F, 0.0F, 0.0607F, 0.0F, -0.0475F));
		osso(p, "tent24_4", "tent24_5", CubeListBuilder.create().texOffs(624, 0).addBox(-1.0F, 0.0F, -1.0F, 2.0F, 30.0F, 2.0F, new CubeDeformation(-0.47F)), PartPose.offsetAndRotation(0.0F, 30.0F, 0.0F, 0.0544F, 0.0F, 0.0632F));
		osso(p, "tent24_5", "tent24_6", CubeListBuilder.create().texOffs(616, 0).addBox(-1.0F, 0.0F, -1.0F, 2.0F, 30.0F, 2.0F, new CubeDeformation(-0.7F)), PartPose.offsetAndRotation(0.0F, 30.0F, 0.0F, -0.0786F, 0.0F, -0.0719F));
		osso(p, "sino", "sub_1", CubeListBuilder.create(), PartPose.offset(0.0F, 1.0F, 0.0F));
		osso(p, "sub_1", "sub_1_r1", CubeListBuilder.create().texOffs(202, 60).addBox(-4.5F, -0.5F, 0.0F, 9.0F, 1.0F, 15.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -31.68F, 0.0F, -0.1058F, 0.0F, 0.0F));
		osso(p, "sub_1", "sub_1_r2", CubeListBuilder.create().texOffs(850, 60).addBox(-8.0F, -0.5F, 0.0F, 16.0F, 1.0F, 13.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -30.1295F, 14.5966F, -0.365F, 0.0F, 0.0F));
		osso(p, "sub_1", "sub_1_r3", CubeListBuilder.create().texOffs(598, 78).addBox(-10.0F, -0.5F, 0.0F, 20.0F, 1.0F, 12.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -25.6297F, 26.3724F, -0.6611F, 0.0F, 0.0F));
		osso(p, "sub_1", "sub_1_r4", CubeListBuilder.create().texOffs(924, 92).addBox(-12.0F, -0.5F, 0.0F, 24.0F, 1.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -18.621F, 35.3826F, -0.9995F, 0.0F, 0.0F));
		osso(p, "sub_1", "sub_1_r5", CubeListBuilder.create().texOffs(488, 117).addBox(-12.5F, -0.5F, 0.0F, 25.0F, 1.0F, 10.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -9.7897F, 41.0599F, -1.3752F, 0.0F, 0.0F));
		osso(p, "sino", "sub_2", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, 1.0F, 0.0F, 0.0F, -0.5236F, 0.0F));
		osso(p, "sub_2", "sub_2_r1", CubeListBuilder.create().texOffs(250, 60).addBox(-4.5F, -0.5F, 0.0F, 9.0F, 1.0F, 15.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -31.68F, 0.0F, -0.1058F, 0.0F, 0.0F));
		osso(p, "sub_2", "sub_2_r2", CubeListBuilder.create().texOffs(908, 60).addBox(-8.0F, -0.5F, 0.0F, 16.0F, 1.0F, 13.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -30.1295F, 14.5966F, -0.365F, 0.0F, 0.0F));
		osso(p, "sub_2", "sub_2_r3", CubeListBuilder.create().texOffs(662, 78).addBox(-10.0F, -0.5F, 0.0F, 20.0F, 1.0F, 12.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -25.6297F, 26.3724F, -0.6611F, 0.0F, 0.0F));
		osso(p, "sub_2", "sub_2_r4", CubeListBuilder.create().texOffs(0, 105).addBox(-12.0F, -0.5F, 0.0F, 24.0F, 1.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -18.621F, 35.3826F, -0.9995F, 0.0F, 0.0F));
		osso(p, "sub_2", "sub_2_r5", CubeListBuilder.create().texOffs(558, 117).addBox(-12.5F, -0.5F, 0.0F, 25.0F, 1.0F, 10.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -9.7897F, 41.0599F, -1.3752F, 0.0F, 0.0F));
		osso(p, "sino", "sub_3", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, 1.0F, 0.0F, 0.0F, -1.0472F, 0.0F));
	}

	private static void parte9(Map<String, PartDefinition> p) {
		osso(p, "sub_3", "sub_3_r1", CubeListBuilder.create().texOffs(298, 60).addBox(-4.5F, -0.5F, 0.0F, 9.0F, 1.0F, 15.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -31.68F, 0.0F, -0.1058F, 0.0F, 0.0F));
		osso(p, "sub_3", "sub_3_r2", CubeListBuilder.create().texOffs(966, 60).addBox(-8.0F, -0.5F, 0.0F, 16.0F, 1.0F, 13.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -30.1295F, 14.5966F, -0.365F, 0.0F, 0.0F));
		osso(p, "sub_3", "sub_3_r3", CubeListBuilder.create().texOffs(726, 78).addBox(-10.0F, -0.5F, 0.0F, 20.0F, 1.0F, 12.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -25.6297F, 26.3724F, -0.6611F, 0.0F, 0.0F));
		osso(p, "sub_3", "sub_3_r4", CubeListBuilder.create().texOffs(70, 105).addBox(-12.0F, -0.5F, 0.0F, 24.0F, 1.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -18.621F, 35.3826F, -0.9995F, 0.0F, 0.0F));
		osso(p, "sub_3", "sub_3_r5", CubeListBuilder.create().texOffs(628, 117).addBox(-12.5F, -0.5F, 0.0F, 25.0F, 1.0F, 10.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -9.7897F, 41.0599F, -1.3752F, 0.0F, 0.0F));
		osso(p, "sino", "sub_4", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, 1.0F, 0.0F, 0.0F, -1.5708F, 0.0F));
		osso(p, "sub_4", "sub_4_r1", CubeListBuilder.create().texOffs(346, 60).addBox(-4.5F, -0.5F, 0.0F, 9.0F, 1.0F, 15.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -31.68F, 0.0F, -0.1058F, 0.0F, 0.0F));
		osso(p, "sub_4", "sub_4_r2", CubeListBuilder.create().texOffs(0, 78).addBox(-8.0F, -0.5F, 0.0F, 16.0F, 1.0F, 13.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -30.1295F, 14.5966F, -0.365F, 0.0F, 0.0F));
		osso(p, "sub_4", "sub_4_r3", CubeListBuilder.create().texOffs(790, 78).addBox(-10.0F, -0.5F, 0.0F, 20.0F, 1.0F, 12.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -25.6297F, 26.3724F, -0.6611F, 0.0F, 0.0F));
		osso(p, "sub_4", "sub_4_r4", CubeListBuilder.create().texOffs(140, 105).addBox(-12.0F, -0.5F, 0.0F, 24.0F, 1.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -18.621F, 35.3826F, -0.9995F, 0.0F, 0.0F));
		osso(p, "sub_4", "sub_4_r5", CubeListBuilder.create().texOffs(698, 117).addBox(-12.5F, -0.5F, 0.0F, 25.0F, 1.0F, 10.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -9.7897F, 41.0599F, -1.3752F, 0.0F, 0.0F));
		osso(p, "sino", "sub_5", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, 1.0F, 0.0F, 0.0F, -2.0944F, 0.0F));
		osso(p, "sub_5", "sub_5_r1", CubeListBuilder.create().texOffs(394, 60).addBox(-4.5F, -0.5F, 0.0F, 9.0F, 1.0F, 15.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -31.68F, 0.0F, -0.1058F, 0.0F, 0.0F));
		osso(p, "sub_5", "sub_5_r2", CubeListBuilder.create().texOffs(58, 78).addBox(-8.0F, -0.5F, 0.0F, 16.0F, 1.0F, 13.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -30.1295F, 14.5966F, -0.365F, 0.0F, 0.0F));
		osso(p, "sub_5", "sub_5_r3", CubeListBuilder.create().texOffs(854, 78).addBox(-10.0F, -0.5F, 0.0F, 20.0F, 1.0F, 12.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -25.6297F, 26.3724F, -0.6611F, 0.0F, 0.0F));
		osso(p, "sub_5", "sub_5_r4", CubeListBuilder.create().texOffs(210, 105).addBox(-12.0F, -0.5F, 0.0F, 24.0F, 1.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -18.621F, 35.3826F, -0.9995F, 0.0F, 0.0F));
		osso(p, "sub_5", "sub_5_r5", CubeListBuilder.create().texOffs(768, 117).addBox(-12.5F, -0.5F, 0.0F, 25.0F, 1.0F, 10.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -9.7897F, 41.0599F, -1.3752F, 0.0F, 0.0F));
		osso(p, "sino", "sub_6", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, 1.0F, 0.0F, 0.0F, -2.618F, 0.0F));
		osso(p, "sub_6", "sub_6_r1", CubeListBuilder.create().texOffs(442, 60).addBox(-4.5F, -0.5F, 0.0F, 9.0F, 1.0F, 15.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -31.68F, 0.0F, -0.1058F, 0.0F, 0.0F));
		osso(p, "sub_6", "sub_6_r2", CubeListBuilder.create().texOffs(116, 78).addBox(-8.0F, -0.5F, 0.0F, 16.0F, 1.0F, 13.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -30.1295F, 14.5966F, -0.365F, 0.0F, 0.0F));
		osso(p, "sub_6", "sub_6_r3", CubeListBuilder.create().texOffs(918, 78).addBox(-10.0F, -0.5F, 0.0F, 20.0F, 1.0F, 12.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -25.6297F, 26.3724F, -0.6611F, 0.0F, 0.0F));
		osso(p, "sub_6", "sub_6_r4", CubeListBuilder.create().texOffs(280, 105).addBox(-12.0F, -0.5F, 0.0F, 24.0F, 1.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -18.621F, 35.3826F, -0.9995F, 0.0F, 0.0F));
		osso(p, "sub_6", "sub_6_r5", CubeListBuilder.create().texOffs(838, 117).addBox(-12.5F, -0.5F, 0.0F, 25.0F, 1.0F, 10.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -9.7897F, 41.0599F, -1.3752F, 0.0F, 0.0F));
		osso(p, "sino", "sub_7", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, 1.0F, 0.0F, 0.0F, -3.1416F, 0.0F));
		osso(p, "sub_7", "sub_7_r1", CubeListBuilder.create().texOffs(490, 60).addBox(-4.5F, -0.5F, 0.0F, 9.0F, 1.0F, 15.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -31.68F, 0.0F, -0.1058F, 0.0F, 0.0F));
		osso(p, "sub_7", "sub_7_r2", CubeListBuilder.create().texOffs(174, 78).addBox(-8.0F, -0.5F, 0.0F, 16.0F, 1.0F, 13.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -30.1295F, 14.5966F, -0.365F, 0.0F, 0.0F));
		osso(p, "sub_7", "sub_7_r3", CubeListBuilder.create().texOffs(0, 92).addBox(-10.0F, -0.5F, 0.0F, 20.0F, 1.0F, 12.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -25.6297F, 26.3724F, -0.6611F, 0.0F, 0.0F));
		osso(p, "sub_7", "sub_7_r4", CubeListBuilder.create().texOffs(350, 105).addBox(-12.0F, -0.5F, 0.0F, 24.0F, 1.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -18.621F, 35.3826F, -0.9995F, 0.0F, 0.0F));
		osso(p, "sub_7", "sub_7_r5", CubeListBuilder.create().texOffs(908, 117).addBox(-12.5F, -0.5F, 0.0F, 25.0F, 1.0F, 10.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -9.7897F, 41.0599F, -1.3752F, 0.0F, 0.0F));
		osso(p, "sino", "sub_8", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, 1.0F, 0.0F, 0.0F, -3.6652F, 0.0F));
		osso(p, "sub_8", "sub_8_r1", CubeListBuilder.create().texOffs(538, 60).addBox(-4.5F, -0.5F, 0.0F, 9.0F, 1.0F, 15.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -31.68F, 0.0F, -0.1058F, 0.0F, 0.0F));
		osso(p, "sub_8", "sub_8_r2", CubeListBuilder.create().texOffs(232, 78).addBox(-8.0F, -0.5F, 0.0F, 16.0F, 1.0F, 13.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -30.1295F, 14.5966F, -0.365F, 0.0F, 0.0F));
		osso(p, "sub_8", "sub_8_r3", CubeListBuilder.create().texOffs(64, 92).addBox(-10.0F, -0.5F, 0.0F, 20.0F, 1.0F, 12.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -25.6297F, 26.3724F, -0.6611F, 0.0F, 0.0F));
		osso(p, "sub_8", "sub_8_r4", CubeListBuilder.create().texOffs(420, 105).addBox(-12.0F, -0.5F, 0.0F, 24.0F, 1.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -18.621F, 35.3826F, -0.9995F, 0.0F, 0.0F));
		osso(p, "sub_8", "sub_8_r5", CubeListBuilder.create().texOffs(0, 129).addBox(-12.5F, -0.5F, 0.0F, 25.0F, 1.0F, 10.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -9.7897F, 41.0599F, -1.3752F, 0.0F, 0.0F));
		osso(p, "sino", "sub_9", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, 1.0F, 0.0F, 0.0F, -4.1888F, 0.0F));
		osso(p, "sub_9", "sub_9_r1", CubeListBuilder.create().texOffs(586, 60).addBox(-4.5F, -0.5F, 0.0F, 9.0F, 1.0F, 15.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -31.68F, 0.0F, -0.1058F, 0.0F, 0.0F));
		osso(p, "sub_9", "sub_9_r2", CubeListBuilder.create().texOffs(290, 78).addBox(-8.0F, -0.5F, 0.0F, 16.0F, 1.0F, 13.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -30.1295F, 14.5966F, -0.365F, 0.0F, 0.0F));
		osso(p, "sub_9", "sub_9_r3", CubeListBuilder.create().texOffs(128, 92).addBox(-10.0F, -0.5F, 0.0F, 20.0F, 1.0F, 12.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -25.6297F, 26.3724F, -0.6611F, 0.0F, 0.0F));
		osso(p, "sub_9", "sub_9_r4", CubeListBuilder.create().texOffs(490, 105).addBox(-12.0F, -0.5F, 0.0F, 24.0F, 1.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -18.621F, 35.3826F, -0.9995F, 0.0F, 0.0F));
	}

	private static void parte10(Map<String, PartDefinition> p) {
		osso(p, "sub_9", "sub_9_r5", CubeListBuilder.create().texOffs(70, 129).addBox(-12.5F, -0.5F, 0.0F, 25.0F, 1.0F, 10.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -9.7897F, 41.0599F, -1.3752F, 0.0F, 0.0F));
		osso(p, "sino", "sub_10", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, 1.0F, 0.0F, 0.0F, -4.7124F, 0.0F));
		osso(p, "sub_10", "sub_10_r1", CubeListBuilder.create().texOffs(634, 60).addBox(-4.5F, -0.5F, 0.0F, 9.0F, 1.0F, 15.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -31.68F, 0.0F, -0.1058F, 0.0F, 0.0F));
		osso(p, "sub_10", "sub_10_r2", CubeListBuilder.create().texOffs(348, 78).addBox(-8.0F, -0.5F, 0.0F, 16.0F, 1.0F, 13.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -30.1295F, 14.5966F, -0.365F, 0.0F, 0.0F));
		osso(p, "sub_10", "sub_10_r3", CubeListBuilder.create().texOffs(192, 92).addBox(-10.0F, -0.5F, 0.0F, 20.0F, 1.0F, 12.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -25.6297F, 26.3724F, -0.6611F, 0.0F, 0.0F));
		osso(p, "sub_10", "sub_10_r4", CubeListBuilder.create().texOffs(560, 105).addBox(-12.0F, -0.5F, 0.0F, 24.0F, 1.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -18.621F, 35.3826F, -0.9995F, 0.0F, 0.0F));
		osso(p, "sub_10", "sub_10_r5", CubeListBuilder.create().texOffs(140, 129).addBox(-12.5F, -0.5F, 0.0F, 25.0F, 1.0F, 10.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -9.7897F, 41.0599F, -1.3752F, 0.0F, 0.0F));
		osso(p, "sino", "sub_11", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, 1.0F, 0.0F, 0.0F, -5.236F, 0.0F));
		osso(p, "sub_11", "sub_11_r1", CubeListBuilder.create().texOffs(682, 60).addBox(-4.5F, -0.5F, 0.0F, 9.0F, 1.0F, 15.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -31.68F, 0.0F, -0.1058F, 0.0F, 0.0F));
		osso(p, "sub_11", "sub_11_r2", CubeListBuilder.create().texOffs(406, 78).addBox(-8.0F, -0.5F, 0.0F, 16.0F, 1.0F, 13.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -30.1295F, 14.5966F, -0.365F, 0.0F, 0.0F));
		osso(p, "sub_11", "sub_11_r3", CubeListBuilder.create().texOffs(256, 92).addBox(-10.0F, -0.5F, 0.0F, 20.0F, 1.0F, 12.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -25.6297F, 26.3724F, -0.6611F, 0.0F, 0.0F));
		osso(p, "sub_11", "sub_11_r4", CubeListBuilder.create().texOffs(630, 105).addBox(-12.0F, -0.5F, 0.0F, 24.0F, 1.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -18.621F, 35.3826F, -0.9995F, 0.0F, 0.0F));
		osso(p, "sub_11", "sub_11_r5", CubeListBuilder.create().texOffs(210, 129).addBox(-12.5F, -0.5F, 0.0F, 25.0F, 1.0F, 10.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -9.7897F, 41.0599F, -1.3752F, 0.0F, 0.0F));
		osso(p, "sino", "sub_12", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, 1.0F, 0.0F, 0.0F, -5.7596F, 0.0F));
		osso(p, "sub_12", "sub_12_r1", CubeListBuilder.create().texOffs(730, 60).addBox(-4.5F, -0.5F, 0.0F, 9.0F, 1.0F, 15.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -31.68F, 0.0F, -0.1058F, 0.0F, 0.0F));
		osso(p, "sub_12", "sub_12_r2", CubeListBuilder.create().texOffs(464, 78).addBox(-8.0F, -0.5F, 0.0F, 16.0F, 1.0F, 13.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -30.1295F, 14.5966F, -0.365F, 0.0F, 0.0F));
		osso(p, "sub_12", "sub_12_r3", CubeListBuilder.create().texOffs(320, 92).addBox(-10.0F, -0.5F, 0.0F, 20.0F, 1.0F, 12.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -25.6297F, 26.3724F, -0.6611F, 0.0F, 0.0F));
		osso(p, "sub_12", "sub_12_r4", CubeListBuilder.create().texOffs(700, 105).addBox(-12.0F, -0.5F, 0.0F, 24.0F, 1.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -18.621F, 35.3826F, -0.9995F, 0.0F, 0.0F));
		osso(p, "sub_12", "sub_12_r5", CubeListBuilder.create().texOffs(280, 129).addBox(-12.5F, -0.5F, 0.0F, 25.0F, 1.0F, 10.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -9.7897F, 41.0599F, -1.3752F, 0.0F, 0.0F));
		osso(p, "sino", "aba1_giro", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, -0.0977F, 0.0F));
		osso(p, "aba1_giro", "aba1", CubeListBuilder.create().texOffs(994, 92).addBox(-5.5F, 0.0F, -0.5F, 11.0F, 10.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 4.1408F, 49.7958F, -0.2094F, 0.0F, 0.0F));
		osso(p, "sino", "aba2_giro", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, -0.2941F, 0.0F));
		osso(p, "aba2_giro", "aba2", CubeListBuilder.create().texOffs(994, 92).addBox(-5.5F, 0.0F, -0.5F, 11.0F, 10.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 4.1408F, 49.7958F, -0.2094F, 0.0F, 0.0F));
		osso(p, "sino", "aba3_giro", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, -0.4904F, 0.0F));
		osso(p, "aba3_giro", "aba3", CubeListBuilder.create().texOffs(994, 92).addBox(-5.5F, 0.0F, -0.5F, 11.0F, 10.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 4.1408F, 49.7958F, -0.2094F, 0.0F, 0.0F));
		osso(p, "sino", "aba4_giro", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, -0.6868F, 0.0F));
		osso(p, "aba4_giro", "aba4", CubeListBuilder.create().texOffs(994, 92).addBox(-5.5F, 0.0F, -0.5F, 11.0F, 10.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 4.1408F, 49.7958F, -0.2094F, 0.0F, 0.0F));
		osso(p, "sino", "aba5_giro", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, -0.8831F, 0.0F));
		osso(p, "aba5_giro", "aba5", CubeListBuilder.create().texOffs(994, 92).addBox(-5.5F, 0.0F, -0.5F, 11.0F, 10.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 4.1408F, 49.7958F, -0.2094F, 0.0F, 0.0F));
		osso(p, "sino", "aba6_giro", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, -1.0795F, 0.0F));
		osso(p, "aba6_giro", "aba6", CubeListBuilder.create().texOffs(994, 92).addBox(-5.5F, 0.0F, -0.5F, 11.0F, 10.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 4.1408F, 49.7958F, -0.2094F, 0.0F, 0.0F));
		osso(p, "sino", "aba7_giro", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, -1.2758F, 0.0F));
		osso(p, "aba7_giro", "aba7", CubeListBuilder.create().texOffs(994, 92).addBox(-5.5F, 0.0F, -0.5F, 11.0F, 10.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 4.1408F, 49.7958F, -0.2094F, 0.0F, 0.0F));
		osso(p, "sino", "aba8_giro", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, -1.4722F, 0.0F));
		osso(p, "aba8_giro", "aba8", CubeListBuilder.create().texOffs(994, 92).addBox(-5.5F, 0.0F, -0.5F, 11.0F, 10.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 4.1408F, 49.7958F, -0.2094F, 0.0F, 0.0F));
		osso(p, "sino", "aba9_giro", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, -1.6685F, 0.0F));
		osso(p, "aba9_giro", "aba9", CubeListBuilder.create().texOffs(994, 92).addBox(-5.5F, 0.0F, -0.5F, 11.0F, 10.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 4.1408F, 49.7958F, -0.2094F, 0.0F, 0.0F));
		osso(p, "sino", "aba10_giro", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, -1.8649F, 0.0F));
		osso(p, "aba10_giro", "aba10", CubeListBuilder.create().texOffs(994, 92).addBox(-5.5F, 0.0F, -0.5F, 11.0F, 10.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 4.1408F, 49.7958F, -0.2094F, 0.0F, 0.0F));
		osso(p, "sino", "aba11_giro", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, -2.0612F, 0.0F));
	}

	private static void parte11(Map<String, PartDefinition> p) {
		osso(p, "aba11_giro", "aba11", CubeListBuilder.create().texOffs(994, 92).addBox(-5.5F, 0.0F, -0.5F, 11.0F, 10.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 4.1408F, 49.7958F, -0.2094F, 0.0F, 0.0F));
		osso(p, "sino", "aba12_giro", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, -2.2576F, 0.0F));
		osso(p, "aba12_giro", "aba12", CubeListBuilder.create().texOffs(994, 92).addBox(-5.5F, 0.0F, -0.5F, 11.0F, 10.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 4.1408F, 49.7958F, -0.2094F, 0.0F, 0.0F));
		osso(p, "sino", "aba13_giro", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, -2.4539F, 0.0F));
		osso(p, "aba13_giro", "aba13", CubeListBuilder.create().texOffs(994, 92).addBox(-5.5F, 0.0F, -0.5F, 11.0F, 10.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 4.1408F, 49.7958F, -0.2094F, 0.0F, 0.0F));
		osso(p, "sino", "aba14_giro", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, -2.6503F, 0.0F));
		osso(p, "aba14_giro", "aba14", CubeListBuilder.create().texOffs(994, 92).addBox(-5.5F, 0.0F, -0.5F, 11.0F, 10.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 4.1408F, 49.7958F, -0.2094F, 0.0F, 0.0F));
		osso(p, "sino", "aba15_giro", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, -2.8466F, 0.0F));
		osso(p, "aba15_giro", "aba15", CubeListBuilder.create().texOffs(994, 92).addBox(-5.5F, 0.0F, -0.5F, 11.0F, 10.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 4.1408F, 49.7958F, -0.2094F, 0.0F, 0.0F));
		osso(p, "sino", "aba16_giro", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, -3.043F, 0.0F));
		osso(p, "aba16_giro", "aba16", CubeListBuilder.create().texOffs(994, 92).addBox(-5.5F, 0.0F, -0.5F, 11.0F, 10.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 4.1408F, 49.7958F, -0.2094F, 0.0F, 0.0F));
		osso(p, "sino", "aba17_giro", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, -3.2393F, 0.0F));
		osso(p, "aba17_giro", "aba17", CubeListBuilder.create().texOffs(994, 92).addBox(-5.5F, 0.0F, -0.5F, 11.0F, 10.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 4.1408F, 49.7958F, -0.2094F, 0.0F, 0.0F));
		osso(p, "sino", "aba18_giro", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, -3.4357F, 0.0F));
		osso(p, "aba18_giro", "aba18", CubeListBuilder.create().texOffs(994, 92).addBox(-5.5F, 0.0F, -0.5F, 11.0F, 10.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 4.1408F, 49.7958F, -0.2094F, 0.0F, 0.0F));
		osso(p, "sino", "aba19_giro", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, -3.632F, 0.0F));
		osso(p, "aba19_giro", "aba19", CubeListBuilder.create().texOffs(994, 92).addBox(-5.5F, 0.0F, -0.5F, 11.0F, 10.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 4.1408F, 49.7958F, -0.2094F, 0.0F, 0.0F));
		osso(p, "sino", "aba20_giro", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, -3.8284F, 0.0F));
		osso(p, "aba20_giro", "aba20", CubeListBuilder.create().texOffs(994, 92).addBox(-5.5F, 0.0F, -0.5F, 11.0F, 10.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 4.1408F, 49.7958F, -0.2094F, 0.0F, 0.0F));
		osso(p, "sino", "aba21_giro", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, -4.0247F, 0.0F));
		osso(p, "aba21_giro", "aba21", CubeListBuilder.create().texOffs(994, 92).addBox(-5.5F, 0.0F, -0.5F, 11.0F, 10.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 4.1408F, 49.7958F, -0.2094F, 0.0F, 0.0F));
		osso(p, "sino", "aba22_giro", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, -4.2211F, 0.0F));
		osso(p, "aba22_giro", "aba22", CubeListBuilder.create().texOffs(994, 92).addBox(-5.5F, 0.0F, -0.5F, 11.0F, 10.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 4.1408F, 49.7958F, -0.2094F, 0.0F, 0.0F));
		osso(p, "sino", "aba23_giro", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, -4.4174F, 0.0F));
		osso(p, "aba23_giro", "aba23", CubeListBuilder.create().texOffs(994, 92).addBox(-5.5F, 0.0F, -0.5F, 11.0F, 10.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 4.1408F, 49.7958F, -0.2094F, 0.0F, 0.0F));
		osso(p, "sino", "aba24_giro", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, -4.6138F, 0.0F));
		osso(p, "aba24_giro", "aba24", CubeListBuilder.create().texOffs(994, 92).addBox(-5.5F, 0.0F, -0.5F, 11.0F, 10.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 4.1408F, 49.7958F, -0.2094F, 0.0F, 0.0F));
		osso(p, "sino", "aba25_giro", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, -4.8101F, 0.0F));
		osso(p, "aba25_giro", "aba25", CubeListBuilder.create().texOffs(994, 92).addBox(-5.5F, 0.0F, -0.5F, 11.0F, 10.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 4.1408F, 49.7958F, -0.2094F, 0.0F, 0.0F));
		osso(p, "sino", "aba26_giro", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, -5.0065F, 0.0F));
		osso(p, "aba26_giro", "aba26", CubeListBuilder.create().texOffs(994, 92).addBox(-5.5F, 0.0F, -0.5F, 11.0F, 10.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 4.1408F, 49.7958F, -0.2094F, 0.0F, 0.0F));
		osso(p, "sino", "aba27_giro", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, -5.2028F, 0.0F));
		osso(p, "aba27_giro", "aba27", CubeListBuilder.create().texOffs(994, 92).addBox(-5.5F, 0.0F, -0.5F, 11.0F, 10.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 4.1408F, 49.7958F, -0.2094F, 0.0F, 0.0F));
		osso(p, "sino", "aba28_giro", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, -5.3992F, 0.0F));
		osso(p, "aba28_giro", "aba28", CubeListBuilder.create().texOffs(994, 92).addBox(-5.5F, 0.0F, -0.5F, 11.0F, 10.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 4.1408F, 49.7958F, -0.2094F, 0.0F, 0.0F));
		osso(p, "sino", "aba29_giro", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, -5.5955F, 0.0F));
		osso(p, "aba29_giro", "aba29", CubeListBuilder.create().texOffs(994, 92).addBox(-5.5F, 0.0F, -0.5F, 11.0F, 10.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 4.1408F, 49.7958F, -0.2094F, 0.0F, 0.0F));
		osso(p, "sino", "aba30_giro", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, -5.7919F, 0.0F));
		osso(p, "aba30_giro", "aba30", CubeListBuilder.create().texOffs(994, 92).addBox(-5.5F, 0.0F, -0.5F, 11.0F, 10.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 4.1408F, 49.7958F, -0.2094F, 0.0F, 0.0F));
		osso(p, "sino", "aba31_giro", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, -5.9882F, 0.0F));
	}

	private static void parte12(Map<String, PartDefinition> p) {
		osso(p, "aba31_giro", "aba31", CubeListBuilder.create().texOffs(994, 92).addBox(-5.5F, 0.0F, -0.5F, 11.0F, 10.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 4.1408F, 49.7958F, -0.2094F, 0.0F, 0.0F));
		osso(p, "sino", "aba32_giro", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, -6.1846F, 0.0F));
		osso(p, "aba32_giro", "aba32", CubeListBuilder.create().texOffs(994, 92).addBox(-5.5F, 0.0F, -0.5F, 11.0F, 10.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 4.1408F, 49.7958F, -0.2094F, 0.0F, 0.0F));
		osso(p, "sino", "sino_1", CubeListBuilder.create(), PartPose.offset(0.0F, 0.0F, 0.0F));
		osso(p, "sino_1", "sino_1_r1", CubeListBuilder.create().texOffs(982, 78).addBox(-3.0F, -0.5F, 0.0F, 6.0F, 1.0F, 12.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -44.0F, 0.0F, -0.0808F, 0.0F, 0.0F));
		osso(p, "sino_1", "sino_1_r2", CubeListBuilder.create().texOffs(770, 105).addBox(-5.0F, -0.5F, 0.0F, 10.0F, 1.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -43.0504F, 11.7206F, -0.2733F, 0.0F, 0.0F));
		osso(p, "sino_1", "sino_1_r3", CubeListBuilder.create().texOffs(972, 151).addBox(-7.0F, -0.5F, 0.0F, 14.0F, 1.0F, 10.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -40.2427F, 21.736F, -0.4778F, 0.0F, 0.0F));
		osso(p, "sino_1", "sino_1_r4", CubeListBuilder.create().texOffs(970, 129).addBox(-8.5F, -0.5F, 0.0F, 17.0F, 1.0F, 10.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -35.698F, 30.5128F, -0.6901F, 0.0F, 0.0F));
		osso(p, "sino_1", "sino_1_r5", CubeListBuilder.create().texOffs(360, 162).addBox(-9.5F, -0.5F, 0.0F, 19.0F, 1.0F, 10.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -29.6126F, 37.8847F, -0.9066F, 0.0F, 0.0F));
		osso(p, "sino_1", "sino_1_r6", CubeListBuilder.create().texOffs(372, 151).addBox(-10.0F, -0.5F, 0.0F, 20.0F, 1.0F, 10.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -22.2489F, 43.6493F, -1.1247F, 0.0F, 0.0F));
		osso(p, "sino_1", "sino_1_r7", CubeListBuilder.create().texOffs(350, 129).addBox(-10.5F, -0.5F, 0.0F, 21.0F, 1.0F, 10.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -13.925F, 47.6307F, -1.3428F, 0.0F, 0.0F));
		osso(p, "sino_1", "sino_1_r8", CubeListBuilder.create().texOffs(412, 129).addBox(-10.5F, -0.5F, 0.0F, 21.0F, 1.0F, 10.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -5.0F, 49.702F, -1.5605F, 0.0F, 0.0F));
		osso(p, "sino", "sino_2", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, -0.3927F, 0.0F));
		osso(p, "sino_2", "sino_2_r1", CubeListBuilder.create().texOffs(384, 92).addBox(-3.0F, -0.5F, 0.0F, 6.0F, 1.0F, 12.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -44.0F, 0.0F, -0.0808F, 0.0F, 0.0F));
		osso(p, "sino_2", "sino_2_r2", CubeListBuilder.create().texOffs(812, 105).addBox(-5.0F, -0.5F, 0.0F, 10.0F, 1.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -43.0504F, 11.7206F, -0.2733F, 0.0F, 0.0F));
		osso(p, "sino_2", "sino_2_r3", CubeListBuilder.create().texOffs(108, 184).addBox(-7.0F, -0.5F, 0.0F, 14.0F, 1.0F, 10.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -40.2427F, 21.736F, -0.4778F, 0.0F, 0.0F));
		osso(p, "sino_2", "sino_2_r4", CubeListBuilder.create().texOffs(290, 173).addBox(-8.5F, -0.5F, 0.0F, 17.0F, 1.0F, 10.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -35.698F, 30.5128F, -0.6901F, 0.0F, 0.0F));
		osso(p, "sino_2", "sino_2_r5", CubeListBuilder.create().texOffs(418, 162).addBox(-9.5F, -0.5F, 0.0F, 19.0F, 1.0F, 10.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -29.6126F, 37.8847F, -0.9066F, 0.0F, 0.0F));
		osso(p, "sino_2", "sino_2_r6", CubeListBuilder.create().texOffs(432, 151).addBox(-10.0F, -0.5F, 0.0F, 20.0F, 1.0F, 10.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -22.2489F, 43.6493F, -1.1247F, 0.0F, 0.0F));
		osso(p, "sino_2", "sino_2_r7", CubeListBuilder.create().texOffs(474, 129).addBox(-10.5F, -0.5F, 0.0F, 21.0F, 1.0F, 10.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -13.925F, 47.6307F, -1.3428F, 0.0F, 0.0F));
		osso(p, "sino_2", "sino_2_r8", CubeListBuilder.create().texOffs(536, 129).addBox(-10.5F, -0.5F, 0.0F, 21.0F, 1.0F, 10.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -5.0F, 49.702F, -1.5605F, 0.0F, 0.0F));
		osso(p, "sino", "sino_3", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, -0.7854F, 0.0F));
		osso(p, "sino_3", "sino_3_r1", CubeListBuilder.create().texOffs(420, 92).addBox(-3.0F, -0.5F, 0.0F, 6.0F, 1.0F, 12.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -44.0F, 0.0F, -0.0808F, 0.0F, 0.0F));
		osso(p, "sino_3", "sino_3_r2", CubeListBuilder.create().texOffs(854, 105).addBox(-5.0F, -0.5F, 0.0F, 10.0F, 1.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -43.0504F, 11.7206F, -0.2733F, 0.0F, 0.0F));
		osso(p, "sino_3", "sino_3_r3", CubeListBuilder.create().texOffs(156, 184).addBox(-7.0F, -0.5F, 0.0F, 14.0F, 1.0F, 10.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -40.2427F, 21.736F, -0.4778F, 0.0F, 0.0F));
		osso(p, "sino_3", "sino_3_r4", CubeListBuilder.create().texOffs(344, 173).addBox(-8.5F, -0.5F, 0.0F, 17.0F, 1.0F, 10.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -35.698F, 30.5128F, -0.6901F, 0.0F, 0.0F));
		osso(p, "sino_3", "sino_3_r5", CubeListBuilder.create().texOffs(476, 162).addBox(-9.5F, -0.5F, 0.0F, 19.0F, 1.0F, 10.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -29.6126F, 37.8847F, -0.9066F, 0.0F, 0.0F));
		osso(p, "sino_3", "sino_3_r6", CubeListBuilder.create().texOffs(492, 151).addBox(-10.0F, -0.5F, 0.0F, 20.0F, 1.0F, 10.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -22.2489F, 43.6493F, -1.1247F, 0.0F, 0.0F));
		osso(p, "sino_3", "sino_3_r7", CubeListBuilder.create().texOffs(598, 129).addBox(-10.5F, -0.5F, 0.0F, 21.0F, 1.0F, 10.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -13.925F, 47.6307F, -1.3428F, 0.0F, 0.0F));
		osso(p, "sino_3", "sino_3_r8", CubeListBuilder.create().texOffs(660, 129).addBox(-10.5F, -0.5F, 0.0F, 21.0F, 1.0F, 10.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -5.0F, 49.702F, -1.5605F, 0.0F, 0.0F));
		osso(p, "sino", "sino_4", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, -1.1781F, 0.0F));
		osso(p, "sino_4", "sino_4_r1", CubeListBuilder.create().texOffs(456, 92).addBox(-3.0F, -0.5F, 0.0F, 6.0F, 1.0F, 12.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -44.0F, 0.0F, -0.0808F, 0.0F, 0.0F));
		osso(p, "sino_4", "sino_4_r2", CubeListBuilder.create().texOffs(896, 105).addBox(-5.0F, -0.5F, 0.0F, 10.0F, 1.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -43.0504F, 11.7206F, -0.2733F, 0.0F, 0.0F));
		osso(p, "sino_4", "sino_4_r3", CubeListBuilder.create().texOffs(204, 184).addBox(-7.0F, -0.5F, 0.0F, 14.0F, 1.0F, 10.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -40.2427F, 21.736F, -0.4778F, 0.0F, 0.0F));
		osso(p, "sino_4", "sino_4_r4", CubeListBuilder.create().texOffs(398, 173).addBox(-8.5F, -0.5F, 0.0F, 17.0F, 1.0F, 10.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -35.698F, 30.5128F, -0.6901F, 0.0F, 0.0F));
		osso(p, "sino_4", "sino_4_r5", CubeListBuilder.create().texOffs(534, 162).addBox(-9.5F, -0.5F, 0.0F, 19.0F, 1.0F, 10.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -29.6126F, 37.8847F, -0.9066F, 0.0F, 0.0F));
		osso(p, "sino_4", "sino_4_r6", CubeListBuilder.create().texOffs(552, 151).addBox(-10.0F, -0.5F, 0.0F, 20.0F, 1.0F, 10.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -22.2489F, 43.6493F, -1.1247F, 0.0F, 0.0F));
		osso(p, "sino_4", "sino_4_r7", CubeListBuilder.create().texOffs(722, 129).addBox(-10.5F, -0.5F, 0.0F, 21.0F, 1.0F, 10.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -13.925F, 47.6307F, -1.3428F, 0.0F, 0.0F));
		osso(p, "sino_4", "sino_4_r8", CubeListBuilder.create().texOffs(784, 129).addBox(-10.5F, -0.5F, 0.0F, 21.0F, 1.0F, 10.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -5.0F, 49.702F, -1.5605F, 0.0F, 0.0F));
		osso(p, "sino", "sino_5", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, -1.5708F, 0.0F));
	}

	private static void parte13(Map<String, PartDefinition> p) {
		osso(p, "sino_5", "sino_5_r1", CubeListBuilder.create().texOffs(492, 92).addBox(-3.0F, -0.5F, 0.0F, 6.0F, 1.0F, 12.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -44.0F, 0.0F, -0.0808F, 0.0F, 0.0F));
		osso(p, "sino_5", "sino_5_r2", CubeListBuilder.create().texOffs(938, 105).addBox(-5.0F, -0.5F, 0.0F, 10.0F, 1.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -43.0504F, 11.7206F, -0.2733F, 0.0F, 0.0F));
		osso(p, "sino_5", "sino_5_r3", CubeListBuilder.create().texOffs(252, 184).addBox(-7.0F, -0.5F, 0.0F, 14.0F, 1.0F, 10.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -40.2427F, 21.736F, -0.4778F, 0.0F, 0.0F));
		osso(p, "sino_5", "sino_5_r4", CubeListBuilder.create().texOffs(452, 173).addBox(-8.5F, -0.5F, 0.0F, 17.0F, 1.0F, 10.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -35.698F, 30.5128F, -0.6901F, 0.0F, 0.0F));
		osso(p, "sino_5", "sino_5_r5", CubeListBuilder.create().texOffs(592, 162).addBox(-9.5F, -0.5F, 0.0F, 19.0F, 1.0F, 10.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -29.6126F, 37.8847F, -0.9066F, 0.0F, 0.0F));
		osso(p, "sino_5", "sino_5_r6", CubeListBuilder.create().texOffs(612, 151).addBox(-10.0F, -0.5F, 0.0F, 20.0F, 1.0F, 10.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -22.2489F, 43.6493F, -1.1247F, 0.0F, 0.0F));
		osso(p, "sino_5", "sino_5_r7", CubeListBuilder.create().texOffs(846, 129).addBox(-10.5F, -0.5F, 0.0F, 21.0F, 1.0F, 10.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -13.925F, 47.6307F, -1.3428F, 0.0F, 0.0F));
		osso(p, "sino_5", "sino_5_r8", CubeListBuilder.create().texOffs(908, 129).addBox(-10.5F, -0.5F, 0.0F, 21.0F, 1.0F, 10.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -5.0F, 49.702F, -1.5605F, 0.0F, 0.0F));
		osso(p, "sino", "sino_6", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, -1.9635F, 0.0F));
		osso(p, "sino_6", "sino_6_r1", CubeListBuilder.create().texOffs(528, 92).addBox(-3.0F, -0.5F, 0.0F, 6.0F, 1.0F, 12.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -44.0F, 0.0F, -0.0808F, 0.0F, 0.0F));
		osso(p, "sino_6", "sino_6_r2", CubeListBuilder.create().texOffs(980, 105).addBox(-5.0F, -0.5F, 0.0F, 10.0F, 1.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -43.0504F, 11.7206F, -0.2733F, 0.0F, 0.0F));
		osso(p, "sino_6", "sino_6_r3", CubeListBuilder.create().texOffs(300, 184).addBox(-7.0F, -0.5F, 0.0F, 14.0F, 1.0F, 10.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -40.2427F, 21.736F, -0.4778F, 0.0F, 0.0F));
		osso(p, "sino_6", "sino_6_r4", CubeListBuilder.create().texOffs(506, 173).addBox(-8.5F, -0.5F, 0.0F, 17.0F, 1.0F, 10.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -35.698F, 30.5128F, -0.6901F, 0.0F, 0.0F));
		osso(p, "sino_6", "sino_6_r5", CubeListBuilder.create().texOffs(650, 162).addBox(-9.5F, -0.5F, 0.0F, 19.0F, 1.0F, 10.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -29.6126F, 37.8847F, -0.9066F, 0.0F, 0.0F));
		osso(p, "sino_6", "sino_6_r6", CubeListBuilder.create().texOffs(672, 151).addBox(-10.0F, -0.5F, 0.0F, 20.0F, 1.0F, 10.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -22.2489F, 43.6493F, -1.1247F, 0.0F, 0.0F));
		osso(p, "sino_6", "sino_6_r7", CubeListBuilder.create().texOffs(0, 140).addBox(-10.5F, -0.5F, 0.0F, 21.0F, 1.0F, 10.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -13.925F, 47.6307F, -1.3428F, 0.0F, 0.0F));
		osso(p, "sino_6", "sino_6_r8", CubeListBuilder.create().texOffs(62, 140).addBox(-10.5F, -0.5F, 0.0F, 21.0F, 1.0F, 10.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -5.0F, 49.702F, -1.5605F, 0.0F, 0.0F));
		osso(p, "sino", "sino_7", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, -2.3562F, 0.0F));
		osso(p, "sino_7", "sino_7_r1", CubeListBuilder.create().texOffs(564, 92).addBox(-3.0F, -0.5F, 0.0F, 6.0F, 1.0F, 12.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -44.0F, 0.0F, -0.0808F, 0.0F, 0.0F));
		osso(p, "sino_7", "sino_7_r2", CubeListBuilder.create().texOffs(0, 117).addBox(-5.0F, -0.5F, 0.0F, 10.0F, 1.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -43.0504F, 11.7206F, -0.2733F, 0.0F, 0.0F));
		osso(p, "sino_7", "sino_7_r3", CubeListBuilder.create().texOffs(348, 184).addBox(-7.0F, -0.5F, 0.0F, 14.0F, 1.0F, 10.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -40.2427F, 21.736F, -0.4778F, 0.0F, 0.0F));
		osso(p, "sino_7", "sino_7_r4", CubeListBuilder.create().texOffs(560, 173).addBox(-8.5F, -0.5F, 0.0F, 17.0F, 1.0F, 10.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -35.698F, 30.5128F, -0.6901F, 0.0F, 0.0F));
		osso(p, "sino_7", "sino_7_r5", CubeListBuilder.create().texOffs(708, 162).addBox(-9.5F, -0.5F, 0.0F, 19.0F, 1.0F, 10.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -29.6126F, 37.8847F, -0.9066F, 0.0F, 0.0F));
		osso(p, "sino_7", "sino_7_r6", CubeListBuilder.create().texOffs(732, 151).addBox(-10.0F, -0.5F, 0.0F, 20.0F, 1.0F, 10.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -22.2489F, 43.6493F, -1.1247F, 0.0F, 0.0F));
		osso(p, "sino_7", "sino_7_r7", CubeListBuilder.create().texOffs(124, 140).addBox(-10.5F, -0.5F, 0.0F, 21.0F, 1.0F, 10.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -13.925F, 47.6307F, -1.3428F, 0.0F, 0.0F));
		osso(p, "sino_7", "sino_7_r8", CubeListBuilder.create().texOffs(186, 140).addBox(-10.5F, -0.5F, 0.0F, 21.0F, 1.0F, 10.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -5.0F, 49.702F, -1.5605F, 0.0F, 0.0F));
		osso(p, "sino", "sino_8", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, -2.7489F, 0.0F));
		osso(p, "sino_8", "sino_8_r1", CubeListBuilder.create().texOffs(600, 92).addBox(-3.0F, -0.5F, 0.0F, 6.0F, 1.0F, 12.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -44.0F, 0.0F, -0.0808F, 0.0F, 0.0F));
		osso(p, "sino_8", "sino_8_r2", CubeListBuilder.create().texOffs(42, 117).addBox(-5.0F, -0.5F, 0.0F, 10.0F, 1.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -43.0504F, 11.7206F, -0.2733F, 0.0F, 0.0F));
		osso(p, "sino_8", "sino_8_r3", CubeListBuilder.create().texOffs(396, 184).addBox(-7.0F, -0.5F, 0.0F, 14.0F, 1.0F, 10.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -40.2427F, 21.736F, -0.4778F, 0.0F, 0.0F));
		osso(p, "sino_8", "sino_8_r4", CubeListBuilder.create().texOffs(614, 173).addBox(-8.5F, -0.5F, 0.0F, 17.0F, 1.0F, 10.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -35.698F, 30.5128F, -0.6901F, 0.0F, 0.0F));
		osso(p, "sino_8", "sino_8_r5", CubeListBuilder.create().texOffs(766, 162).addBox(-9.5F, -0.5F, 0.0F, 19.0F, 1.0F, 10.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -29.6126F, 37.8847F, -0.9066F, 0.0F, 0.0F));
		osso(p, "sino_8", "sino_8_r6", CubeListBuilder.create().texOffs(792, 151).addBox(-10.0F, -0.5F, 0.0F, 20.0F, 1.0F, 10.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -22.2489F, 43.6493F, -1.1247F, 0.0F, 0.0F));
		osso(p, "sino_8", "sino_8_r7", CubeListBuilder.create().texOffs(248, 140).addBox(-10.5F, -0.5F, 0.0F, 21.0F, 1.0F, 10.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -13.925F, 47.6307F, -1.3428F, 0.0F, 0.0F));
		osso(p, "sino_8", "sino_8_r8", CubeListBuilder.create().texOffs(310, 140).addBox(-10.5F, -0.5F, 0.0F, 21.0F, 1.0F, 10.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -5.0F, 49.702F, -1.5605F, 0.0F, 0.0F));
		osso(p, "sino", "sino_9", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, -3.1416F, 0.0F));
		osso(p, "sino_9", "sino_9_r1", CubeListBuilder.create().texOffs(636, 92).addBox(-3.0F, -0.5F, 0.0F, 6.0F, 1.0F, 12.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -44.0F, 0.0F, -0.0808F, 0.0F, 0.0F));
		osso(p, "sino_9", "sino_9_r2", CubeListBuilder.create().texOffs(84, 117).addBox(-5.0F, -0.5F, 0.0F, 10.0F, 1.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -43.0504F, 11.7206F, -0.2733F, 0.0F, 0.0F));
		osso(p, "sino_9", "sino_9_r3", CubeListBuilder.create().texOffs(444, 184).addBox(-7.0F, -0.5F, 0.0F, 14.0F, 1.0F, 10.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -40.2427F, 21.736F, -0.4778F, 0.0F, 0.0F));
		osso(p, "sino_9", "sino_9_r4", CubeListBuilder.create().texOffs(668, 173).addBox(-8.5F, -0.5F, 0.0F, 17.0F, 1.0F, 10.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -35.698F, 30.5128F, -0.6901F, 0.0F, 0.0F));
	}

	private static void parte14(Map<String, PartDefinition> p) {
		osso(p, "sino_9", "sino_9_r5", CubeListBuilder.create().texOffs(824, 162).addBox(-9.5F, -0.5F, 0.0F, 19.0F, 1.0F, 10.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -29.6126F, 37.8847F, -0.9066F, 0.0F, 0.0F));
		osso(p, "sino_9", "sino_9_r6", CubeListBuilder.create().texOffs(852, 151).addBox(-10.0F, -0.5F, 0.0F, 20.0F, 1.0F, 10.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -22.2489F, 43.6493F, -1.1247F, 0.0F, 0.0F));
		osso(p, "sino_9", "sino_9_r7", CubeListBuilder.create().texOffs(372, 140).addBox(-10.5F, -0.5F, 0.0F, 21.0F, 1.0F, 10.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -13.925F, 47.6307F, -1.3428F, 0.0F, 0.0F));
		osso(p, "sino_9", "sino_9_r8", CubeListBuilder.create().texOffs(434, 140).addBox(-10.5F, -0.5F, 0.0F, 21.0F, 1.0F, 10.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -5.0F, 49.702F, -1.5605F, 0.0F, 0.0F));
		osso(p, "sino", "sino_10", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, -3.5343F, 0.0F));
		osso(p, "sino_10", "sino_10_r1", CubeListBuilder.create().texOffs(672, 92).addBox(-3.0F, -0.5F, 0.0F, 6.0F, 1.0F, 12.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -44.0F, 0.0F, -0.0808F, 0.0F, 0.0F));
		osso(p, "sino_10", "sino_10_r2", CubeListBuilder.create().texOffs(126, 117).addBox(-5.0F, -0.5F, 0.0F, 10.0F, 1.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -43.0504F, 11.7206F, -0.2733F, 0.0F, 0.0F));
		osso(p, "sino_10", "sino_10_r3", CubeListBuilder.create().texOffs(492, 184).addBox(-7.0F, -0.5F, 0.0F, 14.0F, 1.0F, 10.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -40.2427F, 21.736F, -0.4778F, 0.0F, 0.0F));
		osso(p, "sino_10", "sino_10_r4", CubeListBuilder.create().texOffs(722, 173).addBox(-8.5F, -0.5F, 0.0F, 17.0F, 1.0F, 10.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -35.698F, 30.5128F, -0.6901F, 0.0F, 0.0F));
		osso(p, "sino_10", "sino_10_r5", CubeListBuilder.create().texOffs(882, 162).addBox(-9.5F, -0.5F, 0.0F, 19.0F, 1.0F, 10.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -29.6126F, 37.8847F, -0.9066F, 0.0F, 0.0F));
		osso(p, "sino_10", "sino_10_r6", CubeListBuilder.create().texOffs(912, 151).addBox(-10.0F, -0.5F, 0.0F, 20.0F, 1.0F, 10.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -22.2489F, 43.6493F, -1.1247F, 0.0F, 0.0F));
		osso(p, "sino_10", "sino_10_r7", CubeListBuilder.create().texOffs(496, 140).addBox(-10.5F, -0.5F, 0.0F, 21.0F, 1.0F, 10.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -13.925F, 47.6307F, -1.3428F, 0.0F, 0.0F));
		osso(p, "sino_10", "sino_10_r8", CubeListBuilder.create().texOffs(558, 140).addBox(-10.5F, -0.5F, 0.0F, 21.0F, 1.0F, 10.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -5.0F, 49.702F, -1.5605F, 0.0F, 0.0F));
		osso(p, "sino", "sino_11", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, -3.927F, 0.0F));
		osso(p, "sino_11", "sino_11_r1", CubeListBuilder.create().texOffs(708, 92).addBox(-3.0F, -0.5F, 0.0F, 6.0F, 1.0F, 12.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -44.0F, 0.0F, -0.0808F, 0.0F, 0.0F));
		osso(p, "sino_11", "sino_11_r2", CubeListBuilder.create().texOffs(168, 117).addBox(-5.0F, -0.5F, 0.0F, 10.0F, 1.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -43.0504F, 11.7206F, -0.2733F, 0.0F, 0.0F));
		osso(p, "sino_11", "sino_11_r3", CubeListBuilder.create().texOffs(540, 184).addBox(-7.0F, -0.5F, 0.0F, 14.0F, 1.0F, 10.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -40.2427F, 21.736F, -0.4778F, 0.0F, 0.0F));
		osso(p, "sino_11", "sino_11_r4", CubeListBuilder.create().texOffs(776, 173).addBox(-8.5F, -0.5F, 0.0F, 17.0F, 1.0F, 10.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -35.698F, 30.5128F, -0.6901F, 0.0F, 0.0F));
		osso(p, "sino_11", "sino_11_r5", CubeListBuilder.create().texOffs(940, 162).addBox(-9.5F, -0.5F, 0.0F, 19.0F, 1.0F, 10.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -29.6126F, 37.8847F, -0.9066F, 0.0F, 0.0F));
		osso(p, "sino_11", "sino_11_r6", CubeListBuilder.create().texOffs(0, 162).addBox(-10.0F, -0.5F, 0.0F, 20.0F, 1.0F, 10.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -22.2489F, 43.6493F, -1.1247F, 0.0F, 0.0F));
		osso(p, "sino_11", "sino_11_r7", CubeListBuilder.create().texOffs(620, 140).addBox(-10.5F, -0.5F, 0.0F, 21.0F, 1.0F, 10.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -13.925F, 47.6307F, -1.3428F, 0.0F, 0.0F));
		osso(p, "sino_11", "sino_11_r8", CubeListBuilder.create().texOffs(682, 140).addBox(-10.5F, -0.5F, 0.0F, 21.0F, 1.0F, 10.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -5.0F, 49.702F, -1.5605F, 0.0F, 0.0F));
		osso(p, "sino", "sino_12", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, -4.3197F, 0.0F));
		osso(p, "sino_12", "sino_12_r1", CubeListBuilder.create().texOffs(744, 92).addBox(-3.0F, -0.5F, 0.0F, 6.0F, 1.0F, 12.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -44.0F, 0.0F, -0.0808F, 0.0F, 0.0F));
		osso(p, "sino_12", "sino_12_r2", CubeListBuilder.create().texOffs(210, 117).addBox(-5.0F, -0.5F, 0.0F, 10.0F, 1.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -43.0504F, 11.7206F, -0.2733F, 0.0F, 0.0F));
		osso(p, "sino_12", "sino_12_r3", CubeListBuilder.create().texOffs(588, 184).addBox(-7.0F, -0.5F, 0.0F, 14.0F, 1.0F, 10.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -40.2427F, 21.736F, -0.4778F, 0.0F, 0.0F));
		osso(p, "sino_12", "sino_12_r4", CubeListBuilder.create().texOffs(830, 173).addBox(-8.5F, -0.5F, 0.0F, 17.0F, 1.0F, 10.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -35.698F, 30.5128F, -0.6901F, 0.0F, 0.0F));
		osso(p, "sino_12", "sino_12_r5", CubeListBuilder.create().texOffs(0, 173).addBox(-9.5F, -0.5F, 0.0F, 19.0F, 1.0F, 10.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -29.6126F, 37.8847F, -0.9066F, 0.0F, 0.0F));
		osso(p, "sino_12", "sino_12_r6", CubeListBuilder.create().texOffs(60, 162).addBox(-10.0F, -0.5F, 0.0F, 20.0F, 1.0F, 10.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -22.2489F, 43.6493F, -1.1247F, 0.0F, 0.0F));
		osso(p, "sino_12", "sino_12_r7", CubeListBuilder.create().texOffs(744, 140).addBox(-10.5F, -0.5F, 0.0F, 21.0F, 1.0F, 10.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -13.925F, 47.6307F, -1.3428F, 0.0F, 0.0F));
		osso(p, "sino_12", "sino_12_r8", CubeListBuilder.create().texOffs(806, 140).addBox(-10.5F, -0.5F, 0.0F, 21.0F, 1.0F, 10.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -5.0F, 49.702F, -1.5605F, 0.0F, 0.0F));
		osso(p, "sino", "sino_13", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, -4.7124F, 0.0F));
		osso(p, "sino_13", "sino_13_r1", CubeListBuilder.create().texOffs(780, 92).addBox(-3.0F, -0.5F, 0.0F, 6.0F, 1.0F, 12.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -44.0F, 0.0F, -0.0808F, 0.0F, 0.0F));
		osso(p, "sino_13", "sino_13_r2", CubeListBuilder.create().texOffs(252, 117).addBox(-5.0F, -0.5F, 0.0F, 10.0F, 1.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -43.0504F, 11.7206F, -0.2733F, 0.0F, 0.0F));
		osso(p, "sino_13", "sino_13_r3", CubeListBuilder.create().texOffs(636, 184).addBox(-7.0F, -0.5F, 0.0F, 14.0F, 1.0F, 10.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -40.2427F, 21.736F, -0.4778F, 0.0F, 0.0F));
		osso(p, "sino_13", "sino_13_r4", CubeListBuilder.create().texOffs(884, 173).addBox(-8.5F, -0.5F, 0.0F, 17.0F, 1.0F, 10.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -35.698F, 30.5128F, -0.6901F, 0.0F, 0.0F));
		osso(p, "sino_13", "sino_13_r5", CubeListBuilder.create().texOffs(58, 173).addBox(-9.5F, -0.5F, 0.0F, 19.0F, 1.0F, 10.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -29.6126F, 37.8847F, -0.9066F, 0.0F, 0.0F));
		osso(p, "sino_13", "sino_13_r6", CubeListBuilder.create().texOffs(120, 162).addBox(-10.0F, -0.5F, 0.0F, 20.0F, 1.0F, 10.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -22.2489F, 43.6493F, -1.1247F, 0.0F, 0.0F));
		osso(p, "sino_13", "sino_13_r7", CubeListBuilder.create().texOffs(868, 140).addBox(-10.5F, -0.5F, 0.0F, 21.0F, 1.0F, 10.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -13.925F, 47.6307F, -1.3428F, 0.0F, 0.0F));
		osso(p, "sino_13", "sino_13_r8", CubeListBuilder.create().texOffs(930, 140).addBox(-10.5F, -0.5F, 0.0F, 21.0F, 1.0F, 10.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -5.0F, 49.702F, -1.5605F, 0.0F, 0.0F));
	}

	private static void parte15(Map<String, PartDefinition> p) {
		osso(p, "sino", "sino_14", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, -5.1051F, 0.0F));
		osso(p, "sino_14", "sino_14_r1", CubeListBuilder.create().texOffs(816, 92).addBox(-3.0F, -0.5F, 0.0F, 6.0F, 1.0F, 12.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -44.0F, 0.0F, -0.0808F, 0.0F, 0.0F));
		osso(p, "sino_14", "sino_14_r2", CubeListBuilder.create().texOffs(294, 117).addBox(-5.0F, -0.5F, 0.0F, 10.0F, 1.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -43.0504F, 11.7206F, -0.2733F, 0.0F, 0.0F));
		osso(p, "sino_14", "sino_14_r3", CubeListBuilder.create().texOffs(684, 184).addBox(-7.0F, -0.5F, 0.0F, 14.0F, 1.0F, 10.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -40.2427F, 21.736F, -0.4778F, 0.0F, 0.0F));
		osso(p, "sino_14", "sino_14_r4", CubeListBuilder.create().texOffs(938, 173).addBox(-8.5F, -0.5F, 0.0F, 17.0F, 1.0F, 10.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -35.698F, 30.5128F, -0.6901F, 0.0F, 0.0F));
		osso(p, "sino_14", "sino_14_r5", CubeListBuilder.create().texOffs(116, 173).addBox(-9.5F, -0.5F, 0.0F, 19.0F, 1.0F, 10.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -29.6126F, 37.8847F, -0.9066F, 0.0F, 0.0F));
		osso(p, "sino_14", "sino_14_r6", CubeListBuilder.create().texOffs(180, 162).addBox(-10.0F, -0.5F, 0.0F, 20.0F, 1.0F, 10.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -22.2489F, 43.6493F, -1.1247F, 0.0F, 0.0F));
		osso(p, "sino_14", "sino_14_r7", CubeListBuilder.create().texOffs(0, 151).addBox(-10.5F, -0.5F, 0.0F, 21.0F, 1.0F, 10.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -13.925F, 47.6307F, -1.3428F, 0.0F, 0.0F));
		osso(p, "sino_14", "sino_14_r8", CubeListBuilder.create().texOffs(62, 151).addBox(-10.5F, -0.5F, 0.0F, 21.0F, 1.0F, 10.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -5.0F, 49.702F, -1.5605F, 0.0F, 0.0F));
		osso(p, "sino", "sino_15", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, -5.4978F, 0.0F));
		osso(p, "sino_15", "sino_15_r1", CubeListBuilder.create().texOffs(852, 92).addBox(-3.0F, -0.5F, 0.0F, 6.0F, 1.0F, 12.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -44.0F, 0.0F, -0.0808F, 0.0F, 0.0F));
		osso(p, "sino_15", "sino_15_r2", CubeListBuilder.create().texOffs(336, 117).addBox(-5.0F, -0.5F, 0.0F, 10.0F, 1.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -43.0504F, 11.7206F, -0.2733F, 0.0F, 0.0F));
		osso(p, "sino_15", "sino_15_r3", CubeListBuilder.create().texOffs(732, 184).addBox(-7.0F, -0.5F, 0.0F, 14.0F, 1.0F, 10.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -40.2427F, 21.736F, -0.4778F, 0.0F, 0.0F));
		osso(p, "sino_15", "sino_15_r4", CubeListBuilder.create().texOffs(0, 184).addBox(-8.5F, -0.5F, 0.0F, 17.0F, 1.0F, 10.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -35.698F, 30.5128F, -0.6901F, 0.0F, 0.0F));
		osso(p, "sino_15", "sino_15_r5", CubeListBuilder.create().texOffs(174, 173).addBox(-9.5F, -0.5F, 0.0F, 19.0F, 1.0F, 10.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -29.6126F, 37.8847F, -0.9066F, 0.0F, 0.0F));
		osso(p, "sino_15", "sino_15_r6", CubeListBuilder.create().texOffs(240, 162).addBox(-10.0F, -0.5F, 0.0F, 20.0F, 1.0F, 10.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -22.2489F, 43.6493F, -1.1247F, 0.0F, 0.0F));
		osso(p, "sino_15", "sino_15_r7", CubeListBuilder.create().texOffs(124, 151).addBox(-10.5F, -0.5F, 0.0F, 21.0F, 1.0F, 10.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -13.925F, 47.6307F, -1.3428F, 0.0F, 0.0F));
		osso(p, "sino_15", "sino_15_r8", CubeListBuilder.create().texOffs(186, 151).addBox(-10.5F, -0.5F, 0.0F, 21.0F, 1.0F, 10.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -5.0F, 49.702F, -1.5605F, 0.0F, 0.0F));
		osso(p, "sino", "sino_16", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, -5.8905F, 0.0F));
		osso(p, "sino_16", "sino_16_r1", CubeListBuilder.create().texOffs(888, 92).addBox(-3.0F, -0.5F, 0.0F, 6.0F, 1.0F, 12.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -44.0F, 0.0F, -0.0808F, 0.0F, 0.0F));
		osso(p, "sino_16", "sino_16_r2", CubeListBuilder.create().texOffs(378, 117).addBox(-5.0F, -0.5F, 0.0F, 10.0F, 1.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -43.0504F, 11.7206F, -0.2733F, 0.0F, 0.0F));
		osso(p, "sino_16", "sino_16_r3", CubeListBuilder.create().texOffs(780, 184).addBox(-7.0F, -0.5F, 0.0F, 14.0F, 1.0F, 10.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -40.2427F, 21.736F, -0.4778F, 0.0F, 0.0F));
		osso(p, "sino_16", "sino_16_r4", CubeListBuilder.create().texOffs(54, 184).addBox(-8.5F, -0.5F, 0.0F, 17.0F, 1.0F, 10.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -35.698F, 30.5128F, -0.6901F, 0.0F, 0.0F));
		osso(p, "sino_16", "sino_16_r5", CubeListBuilder.create().texOffs(232, 173).addBox(-9.5F, -0.5F, 0.0F, 19.0F, 1.0F, 10.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -29.6126F, 37.8847F, -0.9066F, 0.0F, 0.0F));
		osso(p, "sino_16", "sino_16_r6", CubeListBuilder.create().texOffs(300, 162).addBox(-10.0F, -0.5F, 0.0F, 20.0F, 1.0F, 10.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -22.2489F, 43.6493F, -1.1247F, 0.0F, 0.0F));
		osso(p, "sino_16", "sino_16_r7", CubeListBuilder.create().texOffs(248, 151).addBox(-10.5F, -0.5F, 0.0F, 21.0F, 1.0F, 10.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -13.925F, 47.6307F, -1.3428F, 0.0F, 0.0F));
		osso(p, "sino_16", "sino_16_r8", CubeListBuilder.create().texOffs(310, 151).addBox(-10.5F, -0.5F, 0.0F, 21.0F, 1.0F, 10.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -5.0F, 49.702F, -1.5605F, 0.0F, 0.0F));
	}

	@Override
	public void setupAnim(T entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
	}

	@Override
	public void renderToBuffer(PoseStack poseStack, VertexConsumer vertexConsumer, int packedLight, int packedOverlay, int rgb) {
		agua_viva.render(poseStack, vertexConsumer, packedLight, packedOverlay, rgb);
	}
}