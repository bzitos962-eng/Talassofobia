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

// Gerado de arpao.bbmodel por exportar_java.py
public class ModelArpao<T extends Entity> extends EntityModel<T> {
	public static final ModelLayerLocation LAYER_LOCATION = new ModelLayerLocation(ResourceLocation.fromNamespaceAndPath("talassofobia_mundo", "model_arpao"), "main");
	public final ModelPart arpao;

	public ModelArpao(ModelPart root) {
		this.arpao = root.getChild("arpao");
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
		osso(p, "", "arpao", CubeListBuilder.create().texOffs(0, 0).addBox(-0.5F, -0.5F, -8.0F, 1.0F, 1.0F, 22.0F, new CubeDeformation(0.0F)).texOffs(34, 23).addBox(-1.0F, -1.0F, 11.0F, 2.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)).texOffs(40, 23).addBox(-1.0F, -1.0F, -8.0F, 2.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)).texOffs(46, 0).addBox(-0.5F, -3.0F, -15.0F, 1.0F, 6.0F, 7.0F, new CubeDeformation(-0.3F)).texOffs(0, 23).addBox(-3.0F, -0.5F, -15.0F, 6.0F, 1.0F, 7.0F, new CubeDeformation(-0.3F)).texOffs(26, 23).addBox(-0.5F, -2.0F, 14.0F, 1.0F, 4.0F, 3.0F, new CubeDeformation(-0.2F)), PartPose.offset(0.0F, 20.0F, 0.0F));
	}

	@Override
	public void setupAnim(T entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
	}

	@Override
	public void renderToBuffer(PoseStack poseStack, VertexConsumer vertexConsumer, int packedLight, int packedOverlay, int rgb) {
		arpao.render(poseStack, vertexConsumer, packedLight, packedOverlay, rgb);
	}
}
