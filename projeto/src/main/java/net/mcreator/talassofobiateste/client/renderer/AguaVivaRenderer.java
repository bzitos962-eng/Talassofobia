package net.mcreator.talassofobiateste.client.renderer;

import net.minecraft.resources.ResourceLocation;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.HierarchicalModel;

import net.mcreator.talassofobiateste.entity.AguaVivaEntity;
import net.mcreator.talassofobiateste.client.model.animations.AguaVivaAnimation;
import net.mcreator.talassofobiateste.client.model.ModelAguaViva;

import com.mojang.blaze3d.vertex.PoseStack;

public class AguaVivaRenderer extends MobRenderer<AguaVivaEntity, ModelAguaViva<AguaVivaEntity>> {
	private final ResourceLocation entityTexture = ResourceLocation.parse("talassofobia_teste:textures/entities/agua_viva.png");

	public AguaVivaRenderer(EntityRendererProvider.Context context) {
		super(context, new AnimatedModel(context.bakeLayer(ModelAguaViva.LAYER_LOCATION)), 0f);
	}

	@Override
	protected void scale(AguaVivaEntity entity, PoseStack poseStack, float f) {
		poseStack.scale(3.2f, 3.2f, 3.2f);
	}

	@Override
	public ResourceLocation getTextureLocation(AguaVivaEntity entity) {
		return entityTexture;
	}

	private static final class AnimatedModel extends ModelAguaViva<AguaVivaEntity> {
		private final ModelPart root;
		private final HierarchicalModel animator = new HierarchicalModel<AguaVivaEntity>() {
			@Override
			public ModelPart root() {
				return root;
			}

			@Override
			public void setupAnim(AguaVivaEntity entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
				this.root().getAllParts().forEach(ModelPart::resetPose);
				this.animate(entity.animationState0, AguaVivaAnimation.nado, ageInTicks, 1f);
			}
		};

		public AnimatedModel(ModelPart root) {
			super(root);
			this.root = root;
		}

		@Override
		public void setupAnim(AguaVivaEntity entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
			animator.setupAnim(entity, limbSwing, limbSwingAmount, ageInTicks, netHeadYaw, headPitch);
			super.setupAnim(entity, limbSwing, limbSwingAmount, ageInTicks, netHeadYaw, headPitch);
		}
	}
}