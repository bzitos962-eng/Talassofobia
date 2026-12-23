package net.mcreator.talassofobiateste.client.renderer;

import net.minecraft.resources.ResourceLocation;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.HierarchicalModel;

import net.mcreator.talassofobiateste.entity.PescadorEntity;
import net.mcreator.talassofobiateste.client.model.animations.PescadorMorteAnimation;
import net.mcreator.talassofobiateste.client.model.ModelPescadorMorte;

import com.mojang.blaze3d.vertex.PoseStack;

public class PescadorRenderer extends MobRenderer<PescadorEntity, ModelPescadorMorte<PescadorEntity>> {
	private final ResourceLocation entityTexture = ResourceLocation.parse("talassofobia_teste:textures/entities/pescador.png");

	public PescadorRenderer(EntityRendererProvider.Context context) {
		super(context, new AnimatedModel(context.bakeLayer(ModelPescadorMorte.LAYER_LOCATION)), 0f);
	}

	@Override
	protected void scale(PescadorEntity entity, PoseStack poseStack, float f) {
		poseStack.scale(4.1f, 4.1f, 4.1f);
	}

	@Override
	public ResourceLocation getTextureLocation(PescadorEntity entity) {
		return entityTexture;
	}

	private static final class AnimatedModel extends ModelPescadorMorte<PescadorEntity> {
		private final ModelPart root;
		private final HierarchicalModel animator = new HierarchicalModel<PescadorEntity>() {
			@Override
			public ModelPart root() {
				return root;
			}

			@Override
			public void setupAnim(PescadorEntity entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
				this.root().getAllParts().forEach(ModelPart::resetPose);
				this.animate(entity.animationState0, PescadorMorteAnimation.nado, ageInTicks, 1f);
				this.animate(entity.animationState1, PescadorMorteAnimation.morte, ageInTicks, 1f);
			}
		};

		public AnimatedModel(ModelPart root) {
			super(root);
			this.root = root;
		}

		@Override
		public void setupAnim(PescadorEntity entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
			animator.setupAnim(entity, limbSwing, limbSwingAmount, ageInTicks, netHeadYaw, headPitch);
			super.setupAnim(entity, limbSwing, limbSwingAmount, ageInTicks, netHeadYaw, headPitch);
		}
	}
}