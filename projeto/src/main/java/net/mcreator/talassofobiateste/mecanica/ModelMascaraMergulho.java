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

// Gerado de mascara_mergulho.bbmodel por exportar_java.py
public class ModelMascaraMergulho<T extends Entity> extends EntityModel<T> {
	public static final ModelLayerLocation LAYER_LOCATION = new ModelLayerLocation(ResourceLocation.fromNamespaceAndPath("talassofobia_mundo", "model_mascaramergulho"), "main");
	public final ModelPart Head;

	public ModelMascaraMergulho(ModelPart root) {
		this.Head = root.getChild("Head");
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
		osso(p, "", "Head", CubeListBuilder.create().texOffs(6, 16).addBox(-4.0F, -7.0F, -6.0F, 8.0F, 5.0F, 1.0F, new CubeDeformation(-0.1F)).texOffs(0, 23).addBox(-5.0F, -8.0F, -6.0F, 10.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)).texOffs(24, 23).addBox(-5.0F, -2.0F, -6.0F, 10.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)).texOffs(54, 0).addBox(-5.0F, -7.0F, -6.0F, 1.0F, 5.0F, 2.0F, new CubeDeformation(0.0F)).texOffs(0, 16).addBox(4.0F, -7.0F, -6.0F, 1.0F, 5.0F, 2.0F, new CubeDeformation(0.0F)).texOffs(36, 0).addBox(-4.0F, -8.0F, -5.0F, 8.0F, 7.0F, 1.0F, new CubeDeformation(0.15F)).texOffs(38, 16).addBox(-1.0F, -4.0F, -7.0F, 2.0F, 3.0F, 2.0F, new CubeDeformation(0.1F)).texOffs(0, 0).addBox(-4.0F, -8.0F, -4.0F, 8.0F, 8.0F, 8.0F, new CubeDeformation(0.55F)).texOffs(46, 16).addBox(-5.0F, -6.0F, -3.0F, 1.0F, 3.0F, 2.0F, new CubeDeformation(0.1F)).texOffs(52, 16).addBox(4.0F, -6.0F, -3.0F, 1.0F, 3.0F, 2.0F, new CubeDeformation(0.1F)).texOffs(24, 16).addBox(-2.0F, -1.0F, -7.0F, 4.0F, 2.0F, 3.0F, new CubeDeformation(-0.1F)).texOffs(48, 23).addBox(-6.0F, 0.0F, -6.0F, 5.0F, 1.0F, 1.0F, new CubeDeformation(0.15F)), PartPose.offset(0.0F, 0.0F, 0.0F));
		osso(p, "Head", "Head_r1", CubeListBuilder.create().texOffs(32, 0).addBox(-0.5F, -12.0F, -0.5F, 1.0F, 13.0F, 1.0F, new CubeDeformation(0.2F)), PartPose.offsetAndRotation(-5.5F, 0.0F, -5.5F, 0.2443F, 0.0F, 0.0F));
	}

	@Override
	public void setupAnim(T entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
	}

	@Override
	public void renderToBuffer(PoseStack poseStack, VertexConsumer vertexConsumer, int packedLight, int packedOverlay, int rgb) {
		Head.render(poseStack, vertexConsumer, packedLight, packedOverlay, rgb);
	}
}
