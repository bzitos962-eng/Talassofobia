package net.mcreator.talassofobiateste.client.renderer;

import net.minecraft.resources.ResourceLocation;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.HierarchicalModel;

import net.mcreator.talassofobiateste.entity.TubaraoEntity;
import net.mcreator.talassofobiateste.client.model.animations.TubaraoV3MorteAnimation;
import net.mcreator.talassofobiateste.client.model.ModelTubaraoV3Morte;

import com.mojang.blaze3d.vertex.PoseStack;

public class TubaraoRenderer extends MobRenderer<TubaraoEntity, ModelTubaraoV3Morte<TubaraoEntity>> {
	private final ResourceLocation entityTexture = ResourceLocation.parse("talassofobia_teste:textures/entities/tubarao_v3.png");

	public TubaraoRenderer(EntityRendererProvider.Context context) {
		super(context, new AnimatedModel(context.bakeLayer(ModelTubaraoV3Morte.LAYER_LOCATION)), 0f);
	}

	@Override
	protected void scale(TubaraoEntity entity, PoseStack poseStack, float f) {
		poseStack.scale(3.4f, 3.4f, 3.4f);
	}

	@Override
	public ResourceLocation getTextureLocation(TubaraoEntity entity) {
		return entityTexture;
	}

	private static final class AnimatedModel extends ModelTubaraoV3Morte<TubaraoEntity> {
		private final ModelPart root;
		private final HierarchicalModel animator = new HierarchicalModel<TubaraoEntity>() {
			@Override
			public ModelPart root() {
				return root;
			}

			@Override
			public void setupAnim(TubaraoEntity entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
				this.root().getAllParts().forEach(ModelPart::resetPose);
				this.animate(entity.animationState0, TubaraoV3MorteAnimation.nado, ageInTicks, 1f);
				this.animate(entity.animationState1, TubaraoV3MorteAnimation.morte, ageInTicks, 1f);
			}
		};

		public AnimatedModel(ModelPart root) {
			super(root);
			this.root = root;
		}

		@Override
		public void setupAnim(TubaraoEntity entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
			animator.setupAnim(entity, limbSwing, limbSwingAmount, ageInTicks, netHeadYaw, headPitch);
			super.setupAnim(entity, limbSwing, limbSwingAmount, ageInTicks, netHeadYaw, headPitch);
		}
	}
}