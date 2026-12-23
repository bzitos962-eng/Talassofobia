package net.mcreator.talassofobiateste.client.renderer;

import net.minecraft.resources.ResourceLocation;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.HierarchicalModel;

import net.mcreator.talassofobiateste.entity.LulaGiganteEntity;
import net.mcreator.talassofobiateste.client.model.animations.LulaGiganteAnimation;
import net.mcreator.talassofobiateste.client.model.ModelLulaGigante;

import com.mojang.blaze3d.vertex.PoseStack;

public class LulaGiganteRenderer extends MobRenderer<LulaGiganteEntity, ModelLulaGigante<LulaGiganteEntity>> {
	private final ResourceLocation entityTexture = ResourceLocation.parse("talassofobia_teste:textures/entities/lula_gigante.png");

	public LulaGiganteRenderer(EntityRendererProvider.Context context) {
		super(context, new AnimatedModel(context.bakeLayer(ModelLulaGigante.LAYER_LOCATION)), 0f);
	}

	@Override
	protected void scale(LulaGiganteEntity entity, PoseStack poseStack, float f) {
		poseStack.scale(4.2f, 4.2f, 4.2f);
	}

	@Override
	public ResourceLocation getTextureLocation(LulaGiganteEntity entity) {
		return entityTexture;
	}

	private static final class AnimatedModel extends ModelLulaGigante<LulaGiganteEntity> {
		private final ModelPart root;
		private final HierarchicalModel animator = new HierarchicalModel<LulaGiganteEntity>() {
			@Override
			public ModelPart root() {
				return root;
			}

			@Override
			public void setupAnim(LulaGiganteEntity entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
				this.root().getAllParts().forEach(ModelPart::resetPose);
				this.animate(entity.animationState0, LulaGiganteAnimation.passar, ageInTicks, 1f);
			}
		};

		public AnimatedModel(ModelPart root) {
			super(root);
			this.root = root;
		}

		@Override
		public void setupAnim(LulaGiganteEntity entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
			animator.setupAnim(entity, limbSwing, limbSwingAmount, ageInTicks, netHeadYaw, headPitch);
			super.setupAnim(entity, limbSwing, limbSwingAmount, ageInTicks, netHeadYaw, headPitch);
		}
	}
}