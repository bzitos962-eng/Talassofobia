package net.mcreator.talassofobiateste.mecanica;

import net.minecraft.world.entity.Entity;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.client.model.EntityModel;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeDeformation;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import java.util.HashMap;
import java.util.Map;

// Gerado de peixe.bbmodel por exportar_java.py
public class ModelPeixe<T extends Entity> extends EntityModel<T> {
	public static final ModelLayerLocation LAYER_LOCATION = new ModelLayerLocation(ResourceLocation.fromNamespaceAndPath("talassofobia_mundo", "model_peixe"), "main");
	public final ModelPart cardume;

	public ModelPeixe(ModelPart root) {
		this.cardume = root.getChild("cardume");
	}

	public static LayerDefinition createBodyLayer() {
		MeshDefinition meshdefinition = new MeshDefinition();
		Map<String, PartDefinition> p = new HashMap<>();
		p.put("", meshdefinition.getRoot());
		parte0(p);
		return LayerDefinition.create(meshdefinition, 1024, 64);
	}

	private static void osso(Map<String, PartDefinition> p, String pai, String nome, CubeListBuilder cubos, PartPose pose) {
		p.put(nome, p.get(pai).addOrReplaceChild(nome, cubos, pose));
	}

	private static void parte0(Map<String, PartDefinition> p) {
		osso(p, "", "cardume", CubeListBuilder.create(), PartPose.offset(0.0F, 19.0F, 0.0F));
		osso(p, "cardume", "peixe1", CubeListBuilder.create().texOffs(0, 0).addBox(-0.5F, -5.0F, -3.0F, 1.0F, 10.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 0.0F, 0.0F));
		osso(p, "peixe1", "peixe1_r1", CubeListBuilder.create().texOffs(336, 0).addBox(-1.5F, 0.0F, -1.5F, 3.0F, 1.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.2113F, -0.7626F, -6.8F, 0.3648F, 0.0F, -0.8772F));
		osso(p, "peixe1", "peixe1_r2", CubeListBuilder.create().texOffs(348, 0).addBox(-1.5F, 0.0F, -1.5F, 3.0F, 1.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.2113F, -0.7626F, -6.8F, 0.3648F, 0.0F, 0.8772F));
		osso(p, "peixe1", "peixe1_r3", CubeListBuilder.create().texOffs(360, 0).addBox(-1.5F, 0.0F, -1.5F, 3.0F, 1.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.4227F, 0.0F, -6.8F, 0.2434F, 0.0F, 1.5708F));
		osso(p, "peixe1", "peixe1_r4", CubeListBuilder.create().texOffs(372, 0).addBox(-1.5F, 0.0F, -1.5F, 3.0F, 1.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.2113F, 0.7626F, -6.8F, 0.3648F, 0.0F, 2.2644F));
		osso(p, "peixe1", "peixe1_r5", CubeListBuilder.create().texOffs(384, 0).addBox(-1.5F, 0.0F, -1.5F, 3.0F, 1.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.2113F, 0.7626F, -6.8F, 0.3648F, 0.0F, -2.2644F));
		osso(p, "peixe1", "peixe1_r6", CubeListBuilder.create().texOffs(396, 0).addBox(-1.5F, 0.0F, -1.5F, 3.0F, 1.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.4227F, 0.0F, -6.8F, 0.2434F, 0.0F, -1.5708F));
		osso(p, "peixe1", "peixe1_r7", CubeListBuilder.create().texOffs(208, 0).addBox(-1.5F, 0.0F, -2.5F, 3.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.4815F, -1.7376F, -3.8F, 0.2042F, 0.0F, -0.8772F));
		osso(p, "peixe1", "peixe1_r8", CubeListBuilder.create().texOffs(224, 0).addBox(-1.5F, 0.0F, -2.5F, 3.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.4815F, -1.7376F, -3.8F, 0.2042F, 0.0F, 0.8772F));
		osso(p, "peixe1", "peixe1_r9", CubeListBuilder.create().texOffs(136, 0).addBox(-2.0F, 0.0F, -2.5F, 4.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.9631F, 0.0F, -3.8F, 0.1339F, 0.0F, 1.5708F));
		osso(p, "peixe1", "peixe1_r10", CubeListBuilder.create().texOffs(240, 0).addBox(-1.5F, 0.0F, -2.5F, 3.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.4815F, 1.7376F, -3.8F, 0.2042F, 0.0F, 2.2644F));
		osso(p, "peixe1", "peixe1_r11", CubeListBuilder.create().texOffs(256, 0).addBox(-1.5F, 0.0F, -2.5F, 3.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.4815F, 1.7376F, -3.8F, 0.2042F, 0.0F, -2.2644F));
		osso(p, "peixe1", "peixe1_r12", CubeListBuilder.create().texOffs(154, 0).addBox(-2.0F, 0.0F, -2.5F, 4.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.9631F, 0.0F, -3.8F, 0.1339F, 0.0F, -1.5708F));
		osso(p, "peixe1", "peixe1_r13", CubeListBuilder.create().texOffs(272, 0).addBox(-1.5F, 0.0F, -2.5F, 3.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.5469F, -1.9734F, 0.0F, -0.0857F, 0.0F, -0.8772F));
		osso(p, "peixe1", "peixe1_r14", CubeListBuilder.create().texOffs(288, 0).addBox(-1.5F, 0.0F, -2.5F, 3.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.5469F, -1.9734F, 0.0F, -0.0857F, 0.0F, 0.8772F));
		osso(p, "peixe1", "peixe1_r15", CubeListBuilder.create().texOffs(172, 0).addBox(-2.0F, 0.0F, -2.5F, 4.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.0938F, 0.0F, 0.0F, -0.0558F, 0.0F, 1.5708F));
		osso(p, "peixe1", "peixe1_r16", CubeListBuilder.create().texOffs(304, 0).addBox(-1.5F, 0.0F, -2.5F, 3.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.5469F, 1.9734F, 0.0F, -0.0857F, 0.0F, 2.2644F));
		osso(p, "peixe1", "peixe1_r17", CubeListBuilder.create().texOffs(320, 0).addBox(-1.5F, 0.0F, -2.5F, 3.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.5469F, 1.9734F, 0.0F, -0.0857F, 0.0F, -2.2644F));
		osso(p, "peixe1", "peixe1_r18", CubeListBuilder.create().texOffs(190, 0).addBox(-2.0F, 0.0F, -2.5F, 4.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.0938F, 0.0F, 0.0F, -0.0558F, 0.0F, -1.5708F));
		osso(p, "peixe1", "rabo1", CubeListBuilder.create().texOffs(16, 0).addBox(-0.5F, -4.0F, 4.0F, 1.0F, 8.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 0.0F, 2.0F));
		osso(p, "rabo1", "rabo1_r1", CubeListBuilder.create().texOffs(28, 0).addBox(-1.5F, 0.0F, -3.0F, 3.0F, 1.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.3286F, -1.1859F, 2.5F, -0.1972F, 0.0F, -0.8772F));
		osso(p, "rabo1", "rabo1_r2", CubeListBuilder.create().texOffs(46, 0).addBox(-1.5F, 0.0F, -3.0F, 3.0F, 1.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.3286F, -1.1859F, 2.5F, -0.1972F, 0.0F, 0.8772F));
		osso(p, "rabo1", "rabo1_r3", CubeListBuilder.create().texOffs(64, 0).addBox(-1.5F, 0.0F, -3.0F, 3.0F, 1.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.6573F, 0.0F, 2.5F, -0.1292F, 0.0F, 1.5708F));
		osso(p, "rabo1", "rabo1_r4", CubeListBuilder.create().texOffs(82, 0).addBox(-1.5F, 0.0F, -3.0F, 3.0F, 1.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.3286F, 1.1859F, 2.5F, -0.1972F, 0.0F, 2.2644F));
		osso(p, "rabo1", "rabo1_r5", CubeListBuilder.create().texOffs(100, 0).addBox(-1.5F, 0.0F, -3.0F, 3.0F, 1.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.3286F, 1.1859F, 2.5F, -0.1972F, 0.0F, -2.2644F));
		osso(p, "rabo1", "rabo1_r6", CubeListBuilder.create().texOffs(118, 0).addBox(-1.5F, 0.0F, -3.0F, 3.0F, 1.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.6573F, 0.0F, 2.5F, -0.1292F, 0.0F, -1.5708F));
	}

	@Override
	public void setupAnim(T entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
	}

	@Override
	public void renderToBuffer(PoseStack poseStack, VertexConsumer vertexConsumer, int packedLight, int packedOverlay, int rgb) {
		cardume.render(poseStack, vertexConsumer, packedLight, packedOverlay, rgb);
	}
}
