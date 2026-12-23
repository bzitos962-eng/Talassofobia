package net.mcreator.talassofobiateste.client.renderer;

import net.minecraft.resources.ResourceLocation;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.HierarchicalModel;

import net.mcreator.talassofobiateste.entity.EnguiaEntity;
import net.mcreator.talassofobiateste.client.model.animations.EnguiaMorteAnimation;
import net.mcreator.talassofobiateste.client.model.ModelEnguiaMorte;

import com.mojang.blaze3d.vertex.PoseStack;

public class EnguiaRenderer extends MobRenderer<EnguiaEntity, ModelEnguiaMorte<EnguiaEntity>> {
	private final ResourceLocation entityTexture = ResourceLocation.parse("talassofobia_teste:textures/entities/enguia.png");

	public EnguiaRenderer(EntityRendererProvider.Context context) {
		super(context, new AnimatedModel(context.bakeLayer(ModelEnguiaMorte.LAYER_LOCATION)), 0f);
	}

	@Override
	protected void scale(EnguiaEntity entity, PoseStack poseStack, float f) {
		poseStack.scale(3.8f, 3.8f, 3.8f);
	}

	@Override
	public ResourceLocation getTextureLocation(EnguiaEntity entity) {
		return entityTexture;
	}

	private static final class AnimatedModel extends ModelEnguiaMorte<EnguiaEntity> {
		private final ModelPart root;
		private final HierarchicalModel animator = new HierarchicalModel<EnguiaEntity>() {
			@Override
			public ModelPart root() {
				return root;
			}

			@Override
			public void setupAnim(EnguiaEntity entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
				this.root().getAllParts().forEach(ModelPart::resetPose);
				this.animate(entity.animationState0, EnguiaMorteAnimation.nado, ageInTicks, 1f);
				this.animate(entity.animationState1, EnguiaMorteAnimation.morte, ageInTicks, 1f);
			}
		};

		public AnimatedModel(ModelPart root) {
			super(root);
			this.root = root;
		}

		@Override
		public void setupAnim(EnguiaEntity entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
			animator.setupAnim(entity, limbSwing, limbSwingAmount, ageInTicks, netHeadYaw, headPitch);
			super.setupAnim(entity, limbSwing, limbSwingAmount, ageInTicks, netHeadYaw, headPitch);
		}
	}
}