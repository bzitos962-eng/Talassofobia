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

// Gerado de tanques_oxigenio.bbmodel por exportar_java.py
public class ModelTanquesOxigenio<T extends Entity> extends EntityModel<T> {
	public static final ModelLayerLocation LAYER_LOCATION = new ModelLayerLocation(ResourceLocation.fromNamespaceAndPath("talassofobia_mundo", "model_tanquesoxigenio"), "main");
	public final ModelPart Body;

	public ModelTanquesOxigenio(ModelPart root) {
		this.Body = root.getChild("Body");
	}

	public static LayerDefinition createBodyLayer() {
		MeshDefinition meshdefinition = new MeshDefinition();
		Map<String, PartDefinition> p = new HashMap<>();
		p.put("", meshdefinition.getRoot());
		parte0(p);
		return LayerDefinition.create(meshdefinition, 64, 64);
	}

	private static void osso(Map<String, PartDefinition> p, String pai, String nome, CubeListBuilder cubos, PartPose pose) {
		p.put(nome, p.get(pai).addOrReplaceChild(nome, cubos, pose));
	}

	private static void parte0(Map<String, PartDefinition> p) {
		osso(p, "", "Body", CubeListBuilder.create().texOffs(0, 0).addBox(-4.0F, 0.0F, -2.0F, 8.0F, 12.0F, 4.0F, new CubeDeformation(0.45F)).texOffs(0, 30).addBox(-3.0F, 2.0F, 2.0F, 6.0F, 9.0F, 1.0F, new CubeDeformation(0.2F)).texOffs(12, 16).addBox(-4.3F, 2.0F, 4.2F, 4.0F, 10.0F, 2.0F, new CubeDeformation(-0.08F)).texOffs(24, 0).addBox(-3.3F, 2.0F, 3.2F, 2.0F, 10.0F, 4.0F, new CubeDeformation(-0.08F)).texOffs(36, 30).addBox(-3.3F, 1.0F, 4.2F, 2.0F, 1.0F, 2.0F, new CubeDeformation(0.3F)).texOffs(60, 16).addBox(-2.8F, -1.0F, 4.7F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)).texOffs(44, 30).addBox(-3.3F, -1.0F, 4.2F, 2.0F, 1.0F, 2.0F, new CubeDeformation(-0.15F)).texOffs(36, 16).addBox(0.3F, 2.0F, 4.2F, 4.0F, 10.0F, 2.0F, new CubeDeformation(-0.08F)).texOffs(48, 0).addBox(1.3F, 2.0F, 3.2F, 2.0F, 10.0F, 4.0F, new CubeDeformation(-0.08F)).texOffs(52, 30).addBox(1.3F, 1.0F, 4.2F, 2.0F, 1.0F, 2.0F, new CubeDeformation(0.3F)).texOffs(60, 30).addBox(1.8F, -1.0F, 4.7F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)).texOffs(0, 40).addBox(1.3F, -1.0F, 4.2F, 2.0F, 1.0F, 2.0F, new CubeDeformation(-0.15F)).texOffs(14, 40).addBox(-2.0F, 0.0F, 4.7F, 4.0F, 1.0F, 1.0F, new CubeDeformation(-0.12F)).texOffs(28, 30).addBox(-2.0F, 0.0F, 2.0F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.1F)).texOffs(14, 30).addBox(-3.0F, -1.0F, -3.0F, 1.0F, 1.0F, 6.0F, new CubeDeformation(-0.1F)).texOffs(60, 0).addBox(-3.0F, -1.0F, -3.6F, 1.0F, 6.0F, 1.0F, new CubeDeformation(-0.1F)).texOffs(8, 40).addBox(-3.5F, 5.0F, -4.0F, 2.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 0.0F, 0.0F));
		osso(p, "Body", "Body_r1", CubeListBuilder.create().texOffs(24, 16).addBox(-2.0F, -10.0F, -1.0F, 4.0F, 10.0F, 2.0F, new CubeDeformation(-0.1F)).texOffs(36, 0).addBox(-1.0F, -10.0F, -2.0F, 2.0F, 10.0F, 4.0F, new CubeDeformation(-0.1F)), PartPose.offsetAndRotation(-2.3F, 12.0F, 5.2F, 0.0F, -0.7854F, 0.0F));
		osso(p, "Body", "Body_r2", CubeListBuilder.create().texOffs(48, 16).addBox(-2.0F, -10.0F, -1.0F, 4.0F, 10.0F, 2.0F, new CubeDeformation(-0.1F)).texOffs(0, 16).addBox(-1.0F, -10.0F, -2.0F, 2.0F, 10.0F, 4.0F, new CubeDeformation(-0.1F)), PartPose.offsetAndRotation(2.3F, 12.0F, 5.2F, 0.0F, -0.7854F, 0.0F));
	}

	@Override
	public void setupAnim(T entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
	}

	@Override
	public void renderToBuffer(PoseStack poseStack, VertexConsumer vertexConsumer, int packedLight, int packedOverlay, int rgb) {
		Body.render(poseStack, vertexConsumer, packedLight, packedOverlay, rgb);
	}
}
