package net.mcreator.talassofobiateste.client.renderer;

import net.minecraft.resources.ResourceLocation;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.HierarchicalModel;

import net.mcreator.talassofobiateste.entity.CaranguejoEntity;
import net.mcreator.talassofobiateste.client.model.animations.CaranguejoMorteAnimation;
import net.mcreator.talassofobiateste.client.model.ModelCaranguejoMorte;

import com.mojang.blaze3d.vertex.PoseStack;

public class CaranguejoRenderer extends MobRenderer<CaranguejoEntity, ModelCaranguejoMorte<CaranguejoEntity>> {
	private final ResourceLocation entityTexture = ResourceLocation.parse("talassofobia_teste:textures/entities/caranguejo.png");

	public CaranguejoRenderer(EntityRendererProvider.Context context) {
		super(context, new AnimatedModel(context.bakeLayer(ModelCaranguejoMorte.LAYER_LOCATION)), 0f);
	}

	@Override
	protected void scale(CaranguejoEntity entity, PoseStack poseStack, float f) {
		poseStack.scale(3.6f, 3.6f, 3.6f);
	}

	@Override
	public ResourceLocation getTextureLocation(CaranguejoEntity entity) {
		return entityTexture;
	}

	private static final class AnimatedModel extends ModelCaranguejoMorte<CaranguejoEntity> {
		private final ModelPart root;
		private final HierarchicalModel animator = new HierarchicalModel<CaranguejoEntity>() {
			@Override
			public ModelPart root() {
				return root;
			}

			@Override
			public void setupAnim(CaranguejoEntity entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
				this.root().getAllParts().forEach(ModelPart::resetPose);
				this.animate(entity.animationState0, CaranguejoMorteAnimation.andar, ageInTicks, 1f);
				this.animate(entity.animationState1, CaranguejoMorteAnimation.morte, ageInTicks, 1f);
			}
		};

		public AnimatedModel(ModelPart root) {
			super(root);
			this.root = root;
		}

		@Override
		public void setupAnim(CaranguejoEntity entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
			animator.setupAnim(entity, limbSwing, limbSwingAmount, ageInTicks, netHeadYaw, headPitch);
			super.setupAnim(entity, limbSwing, limbSwingAmount, ageInTicks, netHeadYaw, headPitch);
		}
	}
}