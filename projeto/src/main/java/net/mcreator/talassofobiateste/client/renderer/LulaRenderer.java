package net.mcreator.talassofobiateste.client.renderer;

import net.minecraft.resources.ResourceLocation;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.HierarchicalModel;

import net.mcreator.talassofobiateste.entity.LulaEntity;
import net.mcreator.talassofobiateste.client.model.animations.LulaV2MorteAnimation;
import net.mcreator.talassofobiateste.client.model.ModelLulaV2Morte;

import com.mojang.blaze3d.vertex.PoseStack;

public class LulaRenderer extends MobRenderer<LulaEntity, ModelLulaV2Morte<LulaEntity>> {
	private final ResourceLocation entityTexture = ResourceLocation.parse("talassofobia_teste:textures/entities/lula_v2.png");

	public LulaRenderer(EntityRendererProvider.Context context) {
		super(context, new AnimatedModel(context.bakeLayer(ModelLulaV2Morte.LAYER_LOCATION)), 0f);
	}

	@Override
	protected void scale(LulaEntity entity, PoseStack poseStack, float f) {
		poseStack.scale(2.6f, 2.6f, 2.6f);
	}

	@Override
	public ResourceLocation getTextureLocation(LulaEntity entity) {
		return entityTexture;
	}

	private static final class AnimatedModel extends ModelLulaV2Morte<LulaEntity> {
		private final ModelPart root;
		private final HierarchicalModel animator = new HierarchicalModel<LulaEntity>() {
			@Override
			public ModelPart root() {
				return root;
			}

			@Override
			public void setupAnim(LulaEntity entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
				this.root().getAllParts().forEach(ModelPart::resetPose);
				this.animate(entity.animationState0, LulaV2MorteAnimation.nado, ageInTicks, 1f);
				this.animate(entity.animationState1, LulaV2MorteAnimation.morte, ageInTicks, 1f);
			}
		};

		public AnimatedModel(ModelPart root) {
			super(root);
			this.root = root;
		}

		@Override
		public void setupAnim(LulaEntity entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
			animator.setupAnim(entity, limbSwing, limbSwingAmount, ageInTicks, netHeadYaw, headPitch);
			super.setupAnim(entity, limbSwing, limbSwingAmount, ageInTicks, netHeadYaw, headPitch);
		}
	}
}