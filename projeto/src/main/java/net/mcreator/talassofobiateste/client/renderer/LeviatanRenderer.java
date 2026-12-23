package net.mcreator.talassofobiateste.client.renderer;

import net.minecraft.resources.ResourceLocation;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.HierarchicalModel;

import net.mcreator.talassofobiateste.entity.LeviatanEntity;
import net.mcreator.talassofobiateste.client.model.animations.LeviatanV6AnimadoAnimation;
import net.mcreator.talassofobiateste.client.model.ModelLeviatanV6Animado;

import com.mojang.blaze3d.vertex.PoseStack;

public class LeviatanRenderer extends MobRenderer<LeviatanEntity, ModelLeviatanV6Animado<LeviatanEntity>> {
	private final ResourceLocation entityTexture = ResourceLocation.parse("talassofobia_teste:textures/entities/leviatan_v6.png");

	public LeviatanRenderer(EntityRendererProvider.Context context) {
		super(context, new AnimatedModel(context.bakeLayer(ModelLeviatanV6Animado.LAYER_LOCATION)), 0f);
	}

	@Override
	protected void scale(LeviatanEntity entity, PoseStack poseStack, float f) {
		poseStack.scale(28.37f, 28.37f, 28.37f);
	}

	@Override
	public ResourceLocation getTextureLocation(LeviatanEntity entity) {
		return entityTexture;
	}

	private static final class AnimatedModel extends ModelLeviatanV6Animado<LeviatanEntity> {
		private final ModelPart root;
		private final HierarchicalModel animator = new HierarchicalModel<LeviatanEntity>() {
			@Override
			public ModelPart root() {
				return root;
			}

			@Override
			public void setupAnim(LeviatanEntity entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
				this.root().getAllParts().forEach(ModelPart::resetPose);
				this.animate(entity.animationState0, LeviatanV6AnimadoAnimation.nado, ageInTicks, 0.45f);
				this.animate(entity.animationState1, LeviatanV6AnimadoAnimation.salto, ageInTicks, 0.5f);
			}
		};

		public AnimatedModel(ModelPart root) {
			super(root);
			this.root = root;
		}

		@Override
		public void setupAnim(LeviatanEntity entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
			animator.setupAnim(entity, limbSwing, limbSwingAmount, ageInTicks, netHeadYaw, headPitch);
			super.setupAnim(entity, limbSwing, limbSwingAmount, ageInTicks, netHeadYaw, headPitch);
		}
	}
}