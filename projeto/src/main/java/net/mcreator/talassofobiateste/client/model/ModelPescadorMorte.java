package net.mcreator.talassofobiateste.client.model;

import net.minecraft.world.entity.Entity;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.client.model.geom.builders.PartDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.CubeDeformation;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.model.EntityModel;

import java.util.Map;
import java.util.HashMap;

import com.mojang.blaze3d.vertex.VertexConsumer;
import com.mojang.blaze3d.vertex.PoseStack;

// Gerado de pescador_morte.bbmodel por exportar_java.py
public class ModelPescadorMorte<T extends Entity> extends EntityModel<T> {
	public static final ModelLayerLocation LAYER_LOCATION = new ModelLayerLocation(ResourceLocation.fromNamespaceAndPath("talassofobia_teste", "model_pescador_morte"), "main");
	public final ModelPart pescador;

	public ModelPescadorMorte(ModelPart root) {
		this.pescador = root.getChild("pescador");
	}

	public static LayerDefinition createBodyLayer() {
		MeshDefinition meshdefinition = new MeshDefinition();
		Map<String, PartDefinition> p = new HashMap<>();
		p.put("", meshdefinition.getRoot());
		parte0(p);
		parte1(p);
		parte2(p);
		parte3(p);
		parte4(p);
		parte5(p);
		parte6(p);
		parte7(p);
		parte8(p);
		parte9(p);
		parte10(p);
		parte11(p);
		parte12(p);
		parte13(p);
		parte14(p);
		parte15(p);
		parte16(p);
		parte17(p);
		parte18(p);
		parte19(p);
		parte20(p);
		parte21(p);
		parte22(p);
		return LayerDefinition.create(meshdefinition, 1024, 256);
	}

	private static void osso(Map<String, PartDefinition> p, String pai, String nome, CubeListBuilder cubos, PartPose pose) {
		p.put(nome, p.get(pai).addOrReplaceChild(nome, cubos, pose));
	}

	private static void parte0(Map<String, PartDefinition> p) {
		osso(p, "", "pescador", CubeListBuilder.create(), PartPose.offset(0.0F, -12.0F, 8.0F));
		osso(p, "pescador", "cabeca", CubeListBuilder.create().texOffs(0, 0).addBox(-25.0F, -30.0F, 0.0F, 50.0F, 60.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 0.0F, -12.0F));
		osso(p, "cabeca", "cabeca_r1", CubeListBuilder.create().texOffs(448, 140).addBox(-5.5F, 0.0F, -4.0F, 11.0F, 1.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-24.0297F, 2.7443F, -2.5F, 2.9777F, 0.0F, 1.4714F));
		osso(p, "cabeca", "cabeca_r2", CubeListBuilder.create().texOffs(486, 140).addBox(-5.5F, 0.0F, -4.0F, 11.0F, 1.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-23.7521F, -5.8671F, -2.5F, 3.0118F, 0.0F, 1.735F));
		osso(p, "cabeca", "cabeca_r3", CubeListBuilder.create().texOffs(752, 140).addBox(-5.0F, 0.0F, -4.0F, 10.0F, 1.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-21.2585F, -13.9791F, -2.5F, 3.0058F, 0.0F, 2.0066F));
		osso(p, "cabeca", "cabeca_r4", CubeListBuilder.create().texOffs(788, 140).addBox(-5.0F, 0.0F, -4.0F, 10.0F, 1.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-16.7816F, -20.8348F, -2.5F, 2.9694F, 0.0F, 2.2982F));
		osso(p, "cabeca", "cabeca_r5", CubeListBuilder.create().texOffs(968, 140).addBox(-4.5F, 0.0F, -4.0F, 9.0F, 1.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-10.739F, -25.7946F, -2.5F, 2.9221F, 0.0F, 2.6177F));
		osso(p, "cabeca", "cabeca_r6", CubeListBuilder.create().texOffs(0, 150).addBox(-4.5F, 0.0F, -4.0F, 9.0F, 1.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-3.6946F, -28.3959F, -2.5F, 2.8889F, 0.0F, 2.9633F));
		osso(p, "cabeca", "cabeca_r7", CubeListBuilder.create().texOffs(34, 150).addBox(-4.5F, 0.0F, -4.0F, 9.0F, 1.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(3.6946F, -28.3959F, -2.5F, 2.8889F, 0.0F, -2.9633F));
		osso(p, "cabeca", "cabeca_r8", CubeListBuilder.create().texOffs(68, 150).addBox(-4.5F, 0.0F, -4.0F, 9.0F, 1.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(10.739F, -25.7946F, -2.5F, 2.9221F, 0.0F, -2.6177F));
		osso(p, "cabeca", "cabeca_r9", CubeListBuilder.create().texOffs(824, 140).addBox(-5.0F, 0.0F, -4.0F, 10.0F, 1.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(16.7816F, -20.8348F, -2.5F, 2.9694F, 0.0F, -2.2982F));
		osso(p, "cabeca", "cabeca_r10", CubeListBuilder.create().texOffs(860, 140).addBox(-5.0F, 0.0F, -4.0F, 10.0F, 1.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(21.2585F, -13.9791F, -2.5F, 3.0058F, 0.0F, -2.0066F));
		osso(p, "cabeca", "cabeca_r11", CubeListBuilder.create().texOffs(524, 140).addBox(-5.5F, 0.0F, -4.0F, 11.0F, 1.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(23.7521F, -5.8671F, -2.5F, 3.0118F, 0.0F, -1.735F));
		osso(p, "cabeca", "cabeca_r12", CubeListBuilder.create().texOffs(562, 140).addBox(-5.5F, 0.0F, -4.0F, 11.0F, 1.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(24.0297F, 2.7443F, -2.5F, 2.9777F, 0.0F, -1.4714F));
		osso(p, "cabeca", "cabeca_r13", CubeListBuilder.create().texOffs(962, 159).addBox(-5.5F, 0.0F, -3.5F, 11.0F, 1.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-22.6972F, 0.8F, -9.0F, 2.8347F, 0.0F, 1.4622F));
		osso(p, "cabeca", "cabeca_r14", CubeListBuilder.create().texOffs(252, 168).addBox(-5.0F, 0.0F, -3.5F, 10.0F, 1.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-22.435F, -6.638F, -9.0F, 2.9102F, 0.0F, 1.7501F));
		osso(p, "cabeca", "cabeca_r15", CubeListBuilder.create().texOffs(320, 168).addBox(-4.5F, 0.0F, -3.5F, 9.0F, 1.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-20.0796F, -13.6446F, -9.0F, 2.9042F, 0.0F, 2.0418F));
		osso(p, "cabeca", "cabeca_r16", CubeListBuilder.create().texOffs(352, 168).addBox(-4.5F, 0.0F, -3.5F, 9.0F, 1.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-15.851F, -19.5661F, -9.0F, 2.8388F, 0.0F, 2.3428F));
		osso(p, "cabeca", "cabeca_r17", CubeListBuilder.create().texOffs(384, 168).addBox(-4.5F, 0.0F, -3.5F, 9.0F, 1.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-10.1435F, -23.8501F, -9.0F, 2.7582F, 0.0F, 2.6555F));
		osso(p, "cabeca", "cabeca_r18", CubeListBuilder.create().texOffs(306, 150).addBox(-4.0F, 0.0F, -4.0F, 8.0F, 1.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-3.4897F, -26.097F, -9.0F, 2.7058F, 0.0F, 2.9783F));
		osso(p, "cabeca", "cabeca_r19", CubeListBuilder.create().texOffs(338, 150).addBox(-4.0F, 0.0F, -4.0F, 8.0F, 1.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(3.4897F, -26.097F, -9.0F, 2.7058F, 0.0F, -2.9783F));
		osso(p, "cabeca", "cabeca_r20", CubeListBuilder.create().texOffs(416, 168).addBox(-4.5F, 0.0F, -3.5F, 9.0F, 1.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(10.1435F, -23.8501F, -9.0F, 2.7582F, 0.0F, -2.6555F));
		osso(p, "cabeca", "cabeca_r21", CubeListBuilder.create().texOffs(448, 168).addBox(-4.5F, 0.0F, -3.5F, 9.0F, 1.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(15.851F, -19.5661F, -9.0F, 2.8388F, 0.0F, -2.3428F));
		osso(p, "cabeca", "cabeca_r22", CubeListBuilder.create().texOffs(480, 168).addBox(-4.5F, 0.0F, -3.5F, 9.0F, 1.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(20.0796F, -13.6446F, -9.0F, 2.9042F, 0.0F, -2.0418F));
		osso(p, "cabeca", "cabeca_r23", CubeListBuilder.create().texOffs(286, 168).addBox(-5.0F, 0.0F, -3.5F, 10.0F, 1.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(22.435F, -6.638F, -9.0F, 2.9102F, 0.0F, -1.7501F));
		osso(p, "cabeca", "cabeca_r24", CubeListBuilder.create().texOffs(0, 168).addBox(-5.5F, 0.0F, -3.5F, 11.0F, 1.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(22.6972F, 0.8F, -9.0F, 2.8347F, 0.0F, -1.4622F));
		osso(p, "cabeca", "cabeca_r25", CubeListBuilder.create().texOffs(228, 130).addBox(-4.5F, 0.0F, -4.5F, 9.0F, 1.0F, 9.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-19.6332F, -1.5966F, -15.0F, 2.4731F, 0.0F, 1.446F));
		osso(p, "cabeca", "cabeca_r26", CubeListBuilder.create().texOffs(102, 150).addBox(-4.5F, 0.0F, -4.0F, 9.0F, 1.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-19.4063F, -7.1885F, -15.0F, 2.5169F, 0.0F, 1.7764F));
		osso(p, "cabeca", "cabeca_r27", CubeListBuilder.create().texOffs(370, 150).addBox(-4.0F, 0.0F, -4.0F, 8.0F, 1.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-17.3689F, -12.456F, -15.0F, 2.5034F, 0.0F, 2.1008F));
		osso(p, "cabeca", "cabeca_r28", CubeListBuilder.create().texOffs(372, 130).addBox(-4.0F, 0.0F, -4.5F, 8.0F, 1.0F, 9.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-13.7111F, -16.9078F, -15.0F, 2.4541F, 0.0F, 2.4128F));
		osso(p, "cabeca", "cabeca_r29", CubeListBuilder.create().texOffs(406, 130).addBox(-4.0F, 0.0F, -4.5F, 8.0F, 1.0F, 9.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-8.7742F, -20.1285F, -15.0F, 2.4027F, 0.0F, 2.7111F));
		osso(p, "cabeca", "cabeca_r30", CubeListBuilder.create().texOffs(440, 130).addBox(-4.0F, 0.0F, -4.5F, 8.0F, 1.0F, 9.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-3.0186F, -21.8176F, -15.0F, 2.3724F, 0.0F, 2.9993F));
		osso(p, "cabeca", "cabeca_r31", CubeListBuilder.create().texOffs(474, 130).addBox(-4.0F, 0.0F, -4.5F, 8.0F, 1.0F, 9.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(3.0186F, -21.8176F, -15.0F, 2.3724F, 0.0F, -2.9993F));
		osso(p, "cabeca", "cabeca_r32", CubeListBuilder.create().texOffs(508, 130).addBox(-4.0F, 0.0F, -4.5F, 8.0F, 1.0F, 9.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(8.7742F, -20.1285F, -15.0F, 2.4027F, 0.0F, -2.7111F));
		osso(p, "cabeca", "cabeca_r33", CubeListBuilder.create().texOffs(542, 130).addBox(-4.0F, 0.0F, -4.5F, 8.0F, 1.0F, 9.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(13.7111F, -16.9078F, -15.0F, 2.4541F, 0.0F, -2.4128F));
		osso(p, "cabeca", "cabeca_r34", CubeListBuilder.create().texOffs(402, 150).addBox(-4.0F, 0.0F, -4.0F, 8.0F, 1.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(17.3689F, -12.456F, -15.0F, 2.5034F, 0.0F, -2.1008F));
		osso(p, "cabeca", "cabeca_r35", CubeListBuilder.create().texOffs(136, 150).addBox(-4.5F, 0.0F, -4.0F, 9.0F, 1.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(19.4063F, -7.1885F, -15.0F, 2.5169F, 0.0F, -1.7764F));
		osso(p, "cabeca", "cabeca_r36", CubeListBuilder.create().texOffs(264, 130).addBox(-4.5F, 0.0F, -4.5F, 9.0F, 1.0F, 9.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(19.6332F, -1.5966F, -15.0F, 2.4731F, 0.0F, -1.446F));
		osso(p, "cabeca", "cabeca_r37", CubeListBuilder.create().texOffs(434, 150).addBox(-3.5F, 0.0F, -4.0F, 7.0F, 1.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-14.9212F, -3.772F, -20.5F, 2.338F, 0.0F, 1.4221F));
		osso(p, "cabeca", "cabeca_r38", CubeListBuilder.create().texOffs(464, 150).addBox(-3.5F, 0.0F, -4.0F, 7.0F, 1.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-14.7488F, -7.3311F, -20.5F, 2.3887F, 0.0F, 1.8148F));
	}

	private static void parte1(Map<String, PartDefinition> p) {
		osso(p, "cabeca", "cabeca_r39", CubeListBuilder.create().texOffs(494, 150).addBox(-3.5F, 0.0F, -4.0F, 7.0F, 1.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-13.2004F, -10.6838F, -20.5F, 2.4146F, 0.0F, 2.1813F));
		osso(p, "cabeca", "cabeca_r40", CubeListBuilder.create().texOffs(524, 150).addBox(-3.5F, 0.0F, -4.0F, 7.0F, 1.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-10.4205F, -13.5172F, -20.5F, 2.4148F, 0.0F, 2.4996F));
		osso(p, "cabeca", "cabeca_r41", CubeListBuilder.create().texOffs(554, 150).addBox(-3.5F, 0.0F, -4.0F, 7.0F, 1.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-6.6684F, -15.5671F, -20.5F, 2.403F, 0.0F, 2.7745F));
		osso(p, "cabeca", "cabeca_r42", CubeListBuilder.create().texOffs(734, 150).addBox(-3.0F, 0.0F, -4.0F, 6.0F, 1.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.2941F, -16.6422F, -20.5F, 2.3935F, 0.0F, 3.0222F));
		osso(p, "cabeca", "cabeca_r43", CubeListBuilder.create().texOffs(762, 150).addBox(-3.0F, 0.0F, -4.0F, 6.0F, 1.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.2941F, -16.6422F, -20.5F, 2.3935F, 0.0F, -3.0222F));
		osso(p, "cabeca", "cabeca_r44", CubeListBuilder.create().texOffs(584, 150).addBox(-3.5F, 0.0F, -4.0F, 7.0F, 1.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(6.6684F, -15.5671F, -20.5F, 2.403F, 0.0F, -2.7745F));
		osso(p, "cabeca", "cabeca_r45", CubeListBuilder.create().texOffs(614, 150).addBox(-3.5F, 0.0F, -4.0F, 7.0F, 1.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(10.4205F, -13.5172F, -20.5F, 2.4148F, 0.0F, -2.4996F));
		osso(p, "cabeca", "cabeca_r46", CubeListBuilder.create().texOffs(644, 150).addBox(-3.5F, 0.0F, -4.0F, 7.0F, 1.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(13.2004F, -10.6838F, -20.5F, 2.4146F, 0.0F, -2.1813F));
		osso(p, "cabeca", "cabeca_r47", CubeListBuilder.create().texOffs(674, 150).addBox(-3.5F, 0.0F, -4.0F, 7.0F, 1.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(14.7488F, -7.3311F, -20.5F, 2.3887F, 0.0F, -1.8148F));
		osso(p, "cabeca", "cabeca_r48", CubeListBuilder.create().texOffs(704, 150).addBox(-3.5F, 0.0F, -4.0F, 7.0F, 1.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(14.9212F, -3.772F, -20.5F, 2.338F, 0.0F, -1.4221F));
		osso(p, "cabeca", "cabeca_r49", CubeListBuilder.create().texOffs(532, 198).addBox(-2.0F, 0.0F, -3.0F, 4.0F, 1.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-10.6074F, -5.4362F, -24.5F, 2.2316F, 0.0F, 1.3938F));
		osso(p, "cabeca", "cabeca_r50", CubeListBuilder.create().texOffs(506, 205).addBox(-2.5F, 0.0F, -2.5F, 5.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-10.4848F, -7.5543F, -24.5F, 2.2895F, 0.0F, 1.8599F));
		osso(p, "cabeca", "cabeca_r51", CubeListBuilder.create().texOffs(526, 205).addBox(-2.5F, 0.0F, -2.5F, 5.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-9.3841F, -9.5495F, -24.5F, 2.3582F, 0.0F, 2.267F));
		osso(p, "cabeca", "cabeca_r52", CubeListBuilder.create().texOffs(308, 205).addBox(-3.0F, 0.0F, -2.5F, 6.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-7.4078F, -11.2357F, -24.5F, 2.4061F, 0.0F, 2.5824F));
		osso(p, "cabeca", "cabeca_r53", CubeListBuilder.create().texOffs(546, 205).addBox(-2.5F, 0.0F, -2.5F, 5.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-4.7405F, -12.4557F, -24.5F, 2.4286F, 0.0F, 2.8301F));
		osso(p, "cabeca", "cabeca_r54", CubeListBuilder.create().texOffs(566, 205).addBox(-2.5F, 0.0F, -2.5F, 5.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.6309F, -13.0955F, -24.5F, 2.436F, 0.0F, 3.0415F));
		osso(p, "cabeca", "cabeca_r55", CubeListBuilder.create().texOffs(586, 205).addBox(-2.5F, 0.0F, -2.5F, 5.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.6309F, -13.0955F, -24.5F, 2.436F, 0.0F, -3.0415F));
		osso(p, "cabeca", "cabeca_r56", CubeListBuilder.create().texOffs(606, 205).addBox(-2.5F, 0.0F, -2.5F, 5.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(4.7405F, -12.4557F, -24.5F, 2.4286F, 0.0F, -2.8301F));
		osso(p, "cabeca", "cabeca_r57", CubeListBuilder.create().texOffs(330, 205).addBox(-3.0F, 0.0F, -2.5F, 6.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(7.4078F, -11.2357F, -24.5F, 2.4061F, 0.0F, -2.5824F));
		osso(p, "cabeca", "cabeca_r58", CubeListBuilder.create().texOffs(626, 205).addBox(-2.5F, 0.0F, -2.5F, 5.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(9.3841F, -9.5495F, -24.5F, 2.3582F, 0.0F, -2.267F));
		osso(p, "cabeca", "cabeca_r59", CubeListBuilder.create().texOffs(646, 205).addBox(-2.5F, 0.0F, -2.5F, 5.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(10.4848F, -7.5543F, -24.5F, 2.2895F, 0.0F, -1.8599F));
		osso(p, "cabeca", "cabeca_r60", CubeListBuilder.create().texOffs(552, 198).addBox(-2.0F, 0.0F, -3.0F, 4.0F, 1.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(10.6074F, -5.4362F, -24.5F, 2.2316F, 0.0F, -1.3938F));
		osso(p, "cabeca", "cabeca_r61", CubeListBuilder.create().texOffs(374, 176).addBox(-1.5F, 0.0F, -3.5F, 3.0F, 1.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-5.8536F, -6.4393F, -27.0F, 1.9003F, 0.0F, 1.382F));
		osso(p, "cabeca", "cabeca_r62", CubeListBuilder.create().texOffs(0, 176).addBox(-2.0F, 0.0F, -3.5F, 4.0F, 1.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-5.786F, -7.5337F, -27.0F, 1.9159F, 0.0F, 1.8783F));
		osso(p, "cabeca", "cabeca_r63", CubeListBuilder.create().texOffs(48, 198).addBox(-2.5F, 0.0F, -3.0F, 5.0F, 1.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-5.1785F, -8.5647F, -27.0F, 1.9771F, 0.0F, 2.2995F));
		osso(p, "cabeca", "cabeca_r64", CubeListBuilder.create().texOffs(352, 205).addBox(-3.0F, 0.0F, -2.5F, 6.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-4.088F, -9.4359F, -27.0F, 2.0565F, 0.0F, 2.6115F));
		osso(p, "cabeca", "cabeca_r65", CubeListBuilder.create().texOffs(666, 205).addBox(-2.5F, 0.0F, -2.5F, 5.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.616F, -10.0663F, -27.0F, 2.1259F, 0.0F, 2.8488F));
		osso(p, "cabeca", "cabeca_r66", CubeListBuilder.create().texOffs(566, 223).addBox(-2.0F, 0.0F, -2.0F, 4.0F, 1.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.9F, -10.3969F, -27.0F, 2.1655F, 0.0F, 3.0478F));
		osso(p, "cabeca", "cabeca_r67", CubeListBuilder.create().texOffs(582, 223).addBox(-2.0F, 0.0F, -2.0F, 4.0F, 1.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.9F, -10.3969F, -27.0F, 2.1655F, 0.0F, -3.0478F));
		osso(p, "cabeca", "cabeca_r68", CubeListBuilder.create().texOffs(686, 205).addBox(-2.5F, 0.0F, -2.5F, 5.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.616F, -10.0663F, -27.0F, 2.1259F, 0.0F, -2.8488F));
		osso(p, "cabeca", "cabeca_r69", CubeListBuilder.create().texOffs(374, 205).addBox(-3.0F, 0.0F, -2.5F, 6.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(4.088F, -9.4359F, -27.0F, 2.0565F, 0.0F, -2.6115F));
		osso(p, "cabeca", "cabeca_r70", CubeListBuilder.create().texOffs(70, 198).addBox(-2.5F, 0.0F, -3.0F, 5.0F, 1.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(5.1785F, -8.5647F, -27.0F, 1.9771F, 0.0F, -2.2995F));
		osso(p, "cabeca", "cabeca_r71", CubeListBuilder.create().texOffs(22, 176).addBox(-2.0F, 0.0F, -3.5F, 4.0F, 1.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(5.786F, -7.5337F, -27.0F, 1.9159F, 0.0F, -1.8783F));
		osso(p, "cabeca", "cabeca_r72", CubeListBuilder.create().texOffs(394, 176).addBox(-1.5F, 0.0F, -3.5F, 3.0F, 1.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(5.8536F, -6.4393F, -27.0F, 1.9003F, 0.0F, -1.382F));
		osso(p, "cabeca", "cabeca_r73", CubeListBuilder.create().texOffs(604, 233).addBox(-1.0F, 0.0F, -1.0F, 2.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.7654F, -6.8477F, -28.3F, 2.2217F, 0.0F, 2.0796F));
		osso(p, "cabeca", "cabeca_r74", CubeListBuilder.create().texOffs(1014, 223).addBox(-1.0F, 0.0F, -1.5F, 2.0F, 1.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.4751F, -7.1283F, -28.3F, 1.943F, 0.0F, 2.5737F));
		osso(p, "cabeca", "cabeca_r75", CubeListBuilder.create().texOffs(192, 233).addBox(-1.0F, 0.0F, -1.5F, 2.0F, 1.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.9538F, -7.3654F, -28.3F, 1.8508F, 0.0F, 2.8195F));
		osso(p, "cabeca", "cabeca_r76", CubeListBuilder.create().texOffs(1012, 198).addBox(-1.0F, 0.0F, -2.0F, 2.0F, 1.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.2503F, -7.537F, -28.3F, 1.81F, 0.0F, 2.9716F));
		osso(p, "cabeca", "cabeca_r77", CubeListBuilder.create().texOffs(604, 228).addBox(-1.0F, 0.0F, -2.0F, 2.0F, 1.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.4301F, -7.627F, -28.3F, 1.7932F, 0.0F, 3.0881F));
		osso(p, "cabeca", "cabeca_r78", CubeListBuilder.create().texOffs(616, 228).addBox(-1.0F, 0.0F, -2.0F, 2.0F, 1.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.4301F, -7.627F, -28.3F, 1.7932F, 0.0F, -3.0881F));
	}

	private static void parte2(Map<String, PartDefinition> p) {
		osso(p, "cabeca", "cabeca_r79", CubeListBuilder.create().texOffs(628, 228).addBox(-1.0F, 0.0F, -2.0F, 2.0F, 1.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.2503F, -7.537F, -28.3F, 1.81F, 0.0F, -2.9716F));
		osso(p, "cabeca", "cabeca_r80", CubeListBuilder.create().texOffs(202, 233).addBox(-1.0F, 0.0F, -1.5F, 2.0F, 1.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.9538F, -7.3654F, -28.3F, 1.8508F, 0.0F, -2.8195F));
		osso(p, "cabeca", "cabeca_r81", CubeListBuilder.create().texOffs(212, 233).addBox(-1.0F, 0.0F, -1.5F, 2.0F, 1.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.4751F, -7.1283F, -28.3F, 1.943F, 0.0F, -2.5737F));
		osso(p, "cabeca", "cabeca_r82", CubeListBuilder.create().texOffs(612, 233).addBox(-1.0F, 0.0F, -1.0F, 2.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.7654F, -6.8477F, -28.3F, 2.2217F, 0.0F, -2.0796F));
		osso(p, "cabeca", "cabeca_r83", CubeListBuilder.create().texOffs(368, 140).addBox(-6.0F, 0.0F, -4.0F, 12.0F, 1.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-19.665F, 4.575F, -2.5F, 2.9841F, 0.0F, -0.5662F));
		osso(p, "cabeca", "cabeca_r84", CubeListBuilder.create().texOffs(600, 140).addBox(-5.5F, 0.0F, -4.0F, 11.0F, 1.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-11.799F, 0.575F, -2.5F, 2.9238F, 0.0F, -0.3644F));
		osso(p, "cabeca", "cabeca_r85", CubeListBuilder.create().texOffs(170, 150).addBox(-4.5F, 0.0F, -4.0F, 9.0F, 1.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-3.933F, -1.425F, -2.5F, 2.888F, 0.0F, -0.1265F));
		osso(p, "cabeca", "cabeca_r86", CubeListBuilder.create().texOffs(204, 150).addBox(-4.5F, 0.0F, -4.0F, 9.0F, 1.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(3.933F, -1.425F, -2.5F, 2.888F, 0.0F, 0.1265F));
		osso(p, "cabeca", "cabeca_r87", CubeListBuilder.create().texOffs(638, 140).addBox(-5.5F, 0.0F, -4.0F, 11.0F, 1.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(11.799F, 0.575F, -2.5F, 2.9238F, 0.0F, 0.3644F));
		osso(p, "cabeca", "cabeca_r88", CubeListBuilder.create().texOffs(408, 140).addBox(-6.0F, 0.0F, -4.0F, 12.0F, 1.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(19.665F, 4.575F, -2.5F, 2.9841F, 0.0F, 0.5662F));
		osso(p, "cabeca", "cabeca_r89", CubeListBuilder.create().texOffs(730, 159).addBox(-6.5F, 0.0F, -3.5F, 13.0F, 1.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-18.5745F, 2.0407F, -9.0F, 2.8318F, 0.0F, -0.5923F));
		osso(p, "cabeca", "cabeca_r90", CubeListBuilder.create().texOffs(676, 140).addBox(-5.5F, 0.0F, -4.0F, 11.0F, 1.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-11.1447F, -1.9593F, -9.0F, 2.7211F, 0.0F, -0.3838F));
		osso(p, "cabeca", "cabeca_r91", CubeListBuilder.create().texOffs(238, 150).addBox(-4.5F, 0.0F, -4.0F, 9.0F, 1.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-3.7149F, -3.9593F, -9.0F, 2.6576F, 0.0F, -0.1338F));
		osso(p, "cabeca", "cabeca_r92", CubeListBuilder.create().texOffs(272, 150).addBox(-4.5F, 0.0F, -4.0F, 9.0F, 1.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(3.7149F, -3.9593F, -9.0F, 2.6576F, 0.0F, 0.1338F));
		osso(p, "cabeca", "cabeca_r93", CubeListBuilder.create().texOffs(714, 140).addBox(-5.5F, 0.0F, -4.0F, 11.0F, 1.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(11.1447F, -1.9593F, -9.0F, 2.7211F, 0.0F, 0.3838F));
		osso(p, "cabeca", "cabeca_r94", CubeListBuilder.create().texOffs(770, 159).addBox(-6.5F, 0.0F, -3.5F, 13.0F, 1.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(18.5745F, 2.0407F, -9.0F, 2.8318F, 0.0F, 0.5923F));
		osso(p, "cabeca", "cabeca_r95", CubeListBuilder.create().texOffs(646, 159).addBox(-7.0F, 0.0F, -3.5F, 14.0F, 1.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-16.067F, -0.9273F, -15.0F, 3.1043F, 0.0F, -0.5881F));
		osso(p, "cabeca", "cabeca_r96", CubeListBuilder.create().texOffs(36, 168).addBox(-5.5F, 0.0F, -3.5F, 11.0F, 1.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-9.6402F, -4.3559F, -15.0F, 3.0348F, 0.0F, -0.3806F));
		osso(p, "cabeca", "cabeca_r97", CubeListBuilder.create().texOffs(512, 168).addBox(-4.5F, 0.0F, -3.5F, 9.0F, 1.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-3.2134F, -6.0702F, -15.0F, 2.9932F, 0.0F, -0.1326F));
		osso(p, "cabeca", "cabeca_r98", CubeListBuilder.create().texOffs(544, 168).addBox(-4.5F, 0.0F, -3.5F, 9.0F, 1.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(3.2134F, -6.0702F, -15.0F, 2.9932F, 0.0F, 0.1326F));
		osso(p, "cabeca", "cabeca_r99", CubeListBuilder.create().texOffs(72, 168).addBox(-5.5F, 0.0F, -3.5F, 11.0F, 1.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(9.6402F, -4.3559F, -15.0F, 3.0348F, 0.0F, 0.3806F));
		osso(p, "cabeca", "cabeca_r100", CubeListBuilder.create().texOffs(688, 159).addBox(-7.0F, 0.0F, -3.5F, 14.0F, 1.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(16.067F, -0.9273F, -15.0F, 3.1043F, 0.0F, 0.5881F));
		osso(p, "cabeca", "cabeca_r101", CubeListBuilder.create().texOffs(624, 184).addBox(-6.0F, 0.0F, -3.0F, 12.0F, 1.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-12.211F, -3.3214F, -20.5F, -3.1162F, 0.0F, -0.5016F));
		osso(p, "cabeca", "cabeca_r102", CubeListBuilder.create().texOffs(102, 191).addBox(-4.5F, 0.0F, -3.0F, 9.0F, 1.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-7.3266F, -5.4643F, -20.5F, -3.1121F, 0.0F, -0.3179F));
		osso(p, "cabeca", "cabeca_r103", CubeListBuilder.create().texOffs(366, 191).addBox(-3.5F, 0.0F, -3.0F, 7.0F, 1.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.4422F, -6.5357F, -20.5F, -3.1097F, 0.0F, -0.1092F));
		osso(p, "cabeca", "cabeca_r104", CubeListBuilder.create().texOffs(392, 191).addBox(-3.5F, 0.0F, -3.0F, 7.0F, 1.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.4422F, -6.5357F, -20.5F, -3.1097F, 0.0F, 0.1092F));
		osso(p, "cabeca", "cabeca_r105", CubeListBuilder.create().texOffs(132, 191).addBox(-4.5F, 0.0F, -3.0F, 9.0F, 1.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(7.3266F, -5.4643F, -20.5F, -3.1121F, 0.0F, 0.3179F));
		osso(p, "cabeca", "cabeca_r106", CubeListBuilder.create().texOffs(660, 184).addBox(-6.0F, 0.0F, -3.0F, 12.0F, 1.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(12.211F, -3.3214F, -20.5F, -3.1162F, 0.0F, 0.5016F));
		osso(p, "cabeca", "cabeca_r107", CubeListBuilder.create().texOffs(830, 217).addBox(-4.5F, 0.0F, -2.0F, 9.0F, 1.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-8.6807F, -4.996F, -24.5F, 3.0818F, 0.0F, -0.3456F));
		osso(p, "cabeca", "cabeca_r108", CubeListBuilder.create().texOffs(982, 217).addBox(-3.5F, 0.0F, -2.0F, 7.0F, 1.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-5.2084F, -5.996F, -24.5F, 3.1319F, 0.0F, -0.2127F));
		osso(p, "cabeca", "cabeca_r109", CubeListBuilder.create().texOffs(1004, 217).addBox(-3.0F, 0.0F, -2.0F, 6.0F, 1.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.7361F, -6.496F, -24.5F, -3.1246F, 0.0F, -0.0719F));
		osso(p, "cabeca", "cabeca_r110", CubeListBuilder.create().texOffs(110, 223).addBox(-3.0F, 0.0F, -2.0F, 6.0F, 1.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.7361F, -6.496F, -24.5F, -3.1246F, 0.0F, 0.0719F));
		osso(p, "cabeca", "cabeca_r111", CubeListBuilder.create().texOffs(0, 223).addBox(-3.5F, 0.0F, -2.0F, 7.0F, 1.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(5.2084F, -5.996F, -24.5F, 3.1319F, 0.0F, 0.2127F));
		osso(p, "cabeca", "cabeca_r112", CubeListBuilder.create().texOffs(856, 217).addBox(-4.5F, 0.0F, -2.0F, 9.0F, 1.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(8.6807F, -4.996F, -24.5F, 3.0818F, 0.0F, 0.3456F));
		osso(p, "cabeca", "cabeca_r113", CubeListBuilder.create().texOffs(712, 228).addBox(-4.5F, 0.0F, -1.5F, 9.0F, 1.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-4.7904F, -6.0675F, -27.0F, -3.1306F, 0.0F, -0.1843F));
		osso(p, "cabeca", "cabeca_r114", CubeListBuilder.create().texOffs(760, 228).addBox(-3.5F, 0.0F, -1.5F, 7.0F, 1.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.8742F, -6.3532F, -27.0F, -3.1287F, 0.0F, -0.1114F));
		osso(p, "cabeca", "cabeca_r115", CubeListBuilder.create().texOffs(800, 228).addBox(-2.5F, 0.0F, -1.5F, 5.0F, 1.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.9581F, -6.4961F, -27.0F, -3.1278F, 0.0F, -0.0373F));
		osso(p, "cabeca", "cabeca_r116", CubeListBuilder.create().texOffs(816, 228).addBox(-2.5F, 0.0F, -1.5F, 5.0F, 1.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.9581F, -6.4961F, -27.0F, -3.1278F, 0.0F, 0.0373F));
		osso(p, "cabeca", "cabeca_r117", CubeListBuilder.create().texOffs(780, 228).addBox(-3.5F, 0.0F, -1.5F, 7.0F, 1.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.8742F, -6.3532F, -27.0F, -3.1287F, 0.0F, 0.1114F));
		osso(p, "cabeca", "cabeca_r118", CubeListBuilder.create().texOffs(736, 228).addBox(-4.5F, 0.0F, -1.5F, 9.0F, 1.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(4.7904F, -6.0675F, -27.0F, -3.1306F, 0.0F, 0.1843F));
	}

	private static void parte3(Map<String, PartDefinition> p) {
		osso(p, "cabeca", "cabeca_r119", CubeListBuilder.create().texOffs(1010, 184).addBox(-1.5F, -1.2F, -0.5F, 3.0F, 6.0F, 1.0F, new CubeDeformation(0.0F)).texOffs(1014, 120).addBox(-0.5F, -1.2F, -2.0F, 1.0F, 6.0F, 4.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-21.9734F, 5.9005F, -6.4137F, -0.0351F, -1.8483F, 0.0581F));
		osso(p, "cabeca", "cabeca_r120", CubeListBuilder.create().texOffs(1010, 191).addBox(-1.5F, -1.2F, -0.5F, 3.0F, 5.0F, 1.0F, new CubeDeformation(0.0F)).texOffs(620, 159).addBox(-0.5F, -1.2F, -2.0F, 1.0F, 5.0F, 4.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-20.4516F, 3.0587F, -11.7603F, -0.0862F, -1.8483F, -0.1014F));
		osso(p, "cabeca", "cabeca_r121", CubeListBuilder.create().texOffs(352, 140).addBox(-1.5F, -1.2F, -0.5F, 3.0F, 9.0F, 1.0F, new CubeDeformation(0.0F)).texOffs(988, 0).addBox(-0.5F, -1.2F, -2.0F, 1.0F, 9.0F, 4.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-18.7029F, 1.6225F, -14.2884F, -0.1352F, -2.2044F, -0.0755F));
		osso(p, "cabeca", "cabeca_r122", CubeListBuilder.create().texOffs(158, 109).addBox(-1.5F, -1.2F, -0.5F, 3.0F, 10.0F, 1.0F, new CubeDeformation(0.0F)).texOffs(958, 0).addBox(-0.5F, -1.2F, -2.0F, 1.0F, 10.0F, 4.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-14.9104F, -1.1525F, -19.1004F, 0.0829F, -2.3405F, -0.0173F));
		osso(p, "cabeca", "cabeca_r123", CubeListBuilder.create().texOffs(630, 159).addBox(-1.5F, -1.2F, -0.5F, 3.0F, 8.0F, 1.0F, new CubeDeformation(0.0F)).texOffs(756, 86).addBox(-0.5F, -1.2F, -2.0F, 1.0F, 8.0F, 4.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-11.7056F, -3.1115F, -22.4052F, 0.0515F, -2.3405F, -0.0749F));
		osso(p, "cabeca", "cabeca_r124", CubeListBuilder.create().texOffs(158, 109).addBox(-1.5F, -1.2F, -0.5F, 3.0F, 10.0F, 1.0F, new CubeDeformation(0.0F)).texOffs(958, 0).addBox(-0.5F, -1.2F, -2.0F, 1.0F, 10.0F, 4.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-8.6377F, -4.7109F, -25.0622F, -0.0437F, -2.4504F, -0.0151F));
		osso(p, "cabeca", "cabeca_r125", CubeListBuilder.create().texOffs(158, 109).addBox(-1.5F, -1.2F, -0.5F, 3.0F, 10.0F, 1.0F, new CubeDeformation(0.0F)).texOffs(958, 0).addBox(-0.5F, -1.2F, -2.0F, 1.0F, 10.0F, 4.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-4.9269F, -5.7497F, -26.3381F, -0.1419F, -3.0107F, 0.0016F));
		osso(p, "cabeca", "cabeca_r126", CubeListBuilder.create().texOffs(158, 109).addBox(-1.5F, -1.2F, -0.5F, 3.0F, 10.0F, 1.0F, new CubeDeformation(0.0F)).texOffs(958, 0).addBox(-0.5F, -1.2F, -2.0F, 1.0F, 10.0F, 4.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(0.3789F, -6.2548F, -26.7F, -0.0801F, 3.1416F, 0.0449F));
		osso(p, "cabeca", "cabeca_r127", CubeListBuilder.create().texOffs(158, 109).addBox(-1.5F, -1.2F, -0.5F, 3.0F, 10.0F, 1.0F, new CubeDeformation(0.0F)).texOffs(958, 0).addBox(-0.5F, -1.2F, -2.0F, 1.0F, 10.0F, 4.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(5.082F, -5.7213F, -26.3177F, -0.1466F, 3.0107F, -0.0527F));
		osso(p, "cabeca", "cabeca_r128", CubeListBuilder.create().texOffs(1016, 0).addBox(-1.5F, -1.2F, -0.5F, 3.0F, 11.0F, 1.0F, new CubeDeformation(0.0F)).texOffs(922, 0).addBox(-0.5F, -1.2F, -2.0F, 1.0F, 11.0F, 4.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(9.4193F, -4.3197F, -24.4151F, 0.0269F, 2.4504F, -0.1228F));
		osso(p, "cabeca", "cabeca_r129", CubeListBuilder.create().texOffs(158, 109).addBox(-1.5F, -1.2F, -0.5F, 3.0F, 10.0F, 1.0F, new CubeDeformation(0.0F)).texOffs(958, 0).addBox(-0.5F, -1.2F, -2.0F, 1.0F, 10.0F, 4.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(12.4541F, -2.6539F, -21.6333F, -0.1101F, 2.3405F, 0.0352F));
		osso(p, "cabeca", "cabeca_r130", CubeListBuilder.create().texOffs(942, 0).addBox(-1.5F, -1.2F, -0.5F, 3.0F, 14.0F, 1.0F, new CubeDeformation(0.0F)).texOffs(120, 0).addBox(-0.5F, -1.2F, -2.0F, 1.0F, 14.0F, 4.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(15.312F, -0.907F, -18.6862F, 0.0759F, 2.3405F, 0.0594F));
		osso(p, "cabeca", "cabeca_r131", CubeListBuilder.create().texOffs(1010, 184).addBox(-1.5F, -1.2F, -0.5F, 3.0F, 6.0F, 1.0F, new CubeDeformation(0.0F)).texOffs(1014, 120).addBox(-0.5F, -1.2F, -2.0F, 1.0F, 6.0F, 4.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(18.4749F, 1.4449F, -14.5989F, -0.1554F, 2.2044F, 0.0537F));
		osso(p, "cabeca", "cabeca_r132", CubeListBuilder.create().texOffs(1012, 168).addBox(-1.5F, -1.2F, -0.5F, 3.0F, 7.0F, 1.0F, new CubeDeformation(0.0F)).texOffs(108, 109).addBox(-0.5F, -1.2F, -2.0F, 1.0F, 7.0F, 4.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(20.7667F, 3.6471F, -10.6532F, 0.0343F, 1.8483F, 0.0804F));
		osso(p, "cabeca", "cabeca_r133", CubeListBuilder.create().texOffs(1012, 168).addBox(-1.5F, -1.2F, -0.5F, 3.0F, 7.0F, 1.0F, new CubeDeformation(0.0F)).texOffs(108, 109).addBox(-0.5F, -1.2F, -2.0F, 1.0F, 7.0F, 4.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(21.8202F, 5.6145F, -6.9517F, -0.0053F, 1.8483F, 0.0881F));
		osso(p, "cabeca", "cabeca_r134", CubeListBuilder.create().texOffs(832, 228).addBox(-1.5F, 0.0F, -1.5F, 3.0F, 1.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-15.1597F, -16.7509F, -13.2233F, -1.6731F, -0.7781F, 1.5708F));
		osso(p, "cabeca", "cabeca_r135", CubeListBuilder.create().texOffs(844, 228).addBox(-1.5F, 0.0F, -1.5F, 3.0F, 1.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-15.1597F, -14.9818F, -12.5056F, -1.6731F, 0.0073F, 1.5708F));
		osso(p, "cabeca", "cabeca_r136", CubeListBuilder.create().texOffs(856, 228).addBox(-1.5F, 0.0F, -1.5F, 3.0F, 1.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-15.1597F, -13.2233F, -13.2491F, -1.6731F, 0.7927F, 1.5708F));
		osso(p, "cabeca", "cabeca_r137", CubeListBuilder.create().texOffs(868, 228).addBox(-1.5F, 0.0F, -1.5F, 3.0F, 1.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-15.1597F, -12.5056F, -15.0182F, 1.4685F, 1.5635F, -1.5708F));
		osso(p, "cabeca", "cabeca_r138", CubeListBuilder.create().texOffs(880, 228).addBox(-1.5F, 0.0F, -1.5F, 3.0F, 1.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-15.1597F, -13.2491F, -16.7767F, 1.4685F, 0.7781F, -1.5708F));
		osso(p, "cabeca", "cabeca_r139", CubeListBuilder.create().texOffs(892, 228).addBox(-1.5F, 0.0F, -1.5F, 3.0F, 1.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-15.1597F, -15.0182F, -17.4944F, 1.4685F, -0.0073F, -1.5708F));
		osso(p, "cabeca", "cabeca_r140", CubeListBuilder.create().texOffs(904, 228).addBox(-1.5F, 0.0F, -1.5F, 3.0F, 1.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-15.1597F, -16.7767F, -16.7509F, 1.4685F, -0.7927F, -1.5708F));
		osso(p, "cabeca", "cabeca_r141", CubeListBuilder.create().texOffs(916, 228).addBox(-1.5F, 0.0F, -1.5F, 3.0F, 1.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-15.1597F, -17.4944F, -14.9818F, -1.6731F, -1.5635F, 1.5708F));
		osso(p, "cabeca", "cabeca_r142", CubeListBuilder.create().texOffs(444, 233).addBox(-1.5F, 0.0F, -1.0F, 3.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-16.5597F, -16.3618F, -13.6181F, -2.3166F, -0.7781F, 1.5708F));
		osso(p, "cabeca", "cabeca_r143", CubeListBuilder.create().texOffs(454, 233).addBox(-1.5F, 0.0F, -1.0F, 3.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-16.5597F, -14.9858F, -13.0599F, -2.3166F, 0.0073F, 1.5708F));
		osso(p, "cabeca", "cabeca_r144", CubeListBuilder.create().texOffs(464, 233).addBox(-1.5F, 0.0F, -1.0F, 3.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-16.5597F, -13.6181F, -13.6382F, -2.3166F, 0.7927F, 1.5708F));
		osso(p, "cabeca", "cabeca_r145", CubeListBuilder.create().texOffs(474, 233).addBox(-1.5F, 0.0F, -1.0F, 3.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-16.5597F, -13.0599F, -15.0142F, 0.8249F, 1.5635F, -1.5708F));
		osso(p, "cabeca", "cabeca_r146", CubeListBuilder.create().texOffs(484, 233).addBox(-1.5F, 0.0F, -1.0F, 3.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-16.5597F, -13.6382F, -16.3819F, 0.8249F, 0.7781F, -1.5708F));
		osso(p, "cabeca", "cabeca_r147", CubeListBuilder.create().texOffs(494, 233).addBox(-1.5F, 0.0F, -1.0F, 3.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-16.5597F, -15.0142F, -16.9401F, 0.8249F, -0.0073F, -1.5708F));
		osso(p, "cabeca", "cabeca_r148", CubeListBuilder.create().texOffs(504, 233).addBox(-1.5F, 0.0F, -1.0F, 3.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-16.5597F, -16.3819F, -16.3618F, 0.8249F, -0.7927F, -1.5708F));
		osso(p, "cabeca", "cabeca_r149", CubeListBuilder.create().texOffs(514, 233).addBox(-1.5F, 0.0F, -1.0F, 3.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-16.5597F, -16.9401F, -14.9858F, -2.3166F, -1.5635F, 1.5708F));
		osso(p, "cabeca", "cabeca_r150", CubeListBuilder.create().texOffs(620, 233).addBox(-1.0F, 0.0F, -1.0F, 2.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-17.2597F, -15.5512F, -14.4407F, -2.8606F, -0.7781F, 1.5708F));
		osso(p, "cabeca", "cabeca_r151", CubeListBuilder.create().texOffs(628, 233).addBox(-1.0F, 0.0F, -1.0F, 2.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-17.2597F, -14.9943F, -14.2147F, -2.8606F, 0.0073F, 1.5708F));
		osso(p, "cabeca", "cabeca_r152", CubeListBuilder.create().texOffs(636, 233).addBox(-1.0F, 0.0F, -1.0F, 2.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-17.2597F, -14.4407F, -14.4488F, -2.8606F, 0.7927F, 1.5708F));
		osso(p, "cabeca", "cabeca_r153", CubeListBuilder.create().texOffs(644, 233).addBox(-1.0F, 0.0F, -1.0F, 2.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-17.2597F, -14.2147F, -15.0057F, 0.281F, 1.5635F, -1.5708F));
		osso(p, "cabeca", "cabeca_r154", CubeListBuilder.create().texOffs(652, 233).addBox(-1.0F, 0.0F, -1.0F, 2.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-17.2597F, -14.4488F, -15.5593F, 0.281F, 0.7781F, -1.5708F));
		osso(p, "cabeca", "cabeca_r155", CubeListBuilder.create().texOffs(660, 233).addBox(-1.0F, 0.0F, -1.0F, 2.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-17.2597F, -15.0057F, -15.7853F, 0.281F, -0.0073F, -1.5708F));
		osso(p, "cabeca", "cabeca_r156", CubeListBuilder.create().texOffs(668, 233).addBox(-1.0F, 0.0F, -1.0F, 2.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-17.2597F, -15.5593F, -15.5512F, 0.281F, -0.7927F, -1.5708F));
		osso(p, "cabeca", "cabeca_r157", CubeListBuilder.create().texOffs(676, 233).addBox(-1.0F, 0.0F, -1.0F, 2.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-17.2597F, -15.7853F, -14.9943F, -2.8606F, -1.5635F, 1.5708F));
		osso(p, "cabeca", "cabeca_r158", CubeListBuilder.create().texOffs(706, 205).addBox(-2.5F, 0.0F, -2.5F, 5.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-14.1097F, -18.0803F, -11.8743F, -2.015F, -0.7781F, 1.5708F));
	}

	private static void parte4(Map<String, PartDefinition> p) {
		osso(p, "cabeca", "cabeca_r159", CubeListBuilder.create().texOffs(726, 205).addBox(-2.5F, 0.0F, -2.5F, 5.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-14.1097F, -14.968F, -10.6117F, -2.015F, 0.0073F, 1.5708F));
		osso(p, "cabeca", "cabeca_r160", CubeListBuilder.create().texOffs(746, 205).addBox(-2.5F, 0.0F, -2.5F, 5.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-14.1097F, -11.8743F, -11.9197F, -2.015F, 0.7927F, 1.5708F));
		osso(p, "cabeca", "cabeca_r161", CubeListBuilder.create().texOffs(766, 205).addBox(-2.5F, 0.0F, -2.5F, 5.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-14.1097F, -10.6117F, -15.032F, 1.1266F, 1.5635F, -1.5708F));
		osso(p, "cabeca", "cabeca_r162", CubeListBuilder.create().texOffs(786, 205).addBox(-2.5F, 0.0F, -2.5F, 5.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-14.1097F, -11.9197F, -18.1257F, 1.1266F, 0.7781F, -1.5708F));
		osso(p, "cabeca", "cabeca_r163", CubeListBuilder.create().texOffs(806, 205).addBox(-2.5F, 0.0F, -2.5F, 5.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-14.1097F, -15.032F, -19.3883F, 1.1266F, -0.0073F, -1.5708F));
		osso(p, "cabeca", "cabeca_r164", CubeListBuilder.create().texOffs(826, 205).addBox(-2.5F, 0.0F, -2.5F, 5.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-14.1097F, -18.1257F, -18.0803F, 1.1266F, -0.7927F, -1.5708F));
		osso(p, "cabeca", "cabeca_r165", CubeListBuilder.create().texOffs(846, 205).addBox(-2.5F, 0.0F, -2.5F, 5.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-14.1097F, -19.3883F, -14.968F, -2.015F, -1.5635F, 1.5708F));
		osso(p, "cabeca", "cabeca_r166", CubeListBuilder.create().texOffs(252, 233).addBox(-2.0F, 0.0F, -1.0F, 4.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-16.0097F, -17.14F, -12.8285F, -2.7179F, -0.7781F, 1.5708F));
		osso(p, "cabeca", "cabeca_r167", CubeListBuilder.create().texOffs(264, 233).addBox(-2.0F, 0.0F, -1.0F, 4.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-16.0097F, -14.9777F, -11.9513F, -2.7179F, 0.0073F, 1.5708F));
		osso(p, "cabeca", "cabeca_r168", CubeListBuilder.create().texOffs(276, 233).addBox(-2.0F, 0.0F, -1.0F, 4.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-16.0097F, -12.8285F, -12.86F, -2.7179F, 0.7927F, 1.5708F));
		osso(p, "cabeca", "cabeca_r169", CubeListBuilder.create().texOffs(288, 233).addBox(-2.0F, 0.0F, -1.0F, 4.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-16.0097F, -11.9513F, -15.0223F, 0.4237F, 1.5635F, -1.5708F));
		osso(p, "cabeca", "cabeca_r170", CubeListBuilder.create().texOffs(300, 233).addBox(-2.0F, 0.0F, -1.0F, 4.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-16.0097F, -12.86F, -17.1715F, 0.4237F, 0.7781F, -1.5708F));
		osso(p, "cabeca", "cabeca_r171", CubeListBuilder.create().texOffs(312, 233).addBox(-2.0F, 0.0F, -1.0F, 4.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-16.0097F, -15.0223F, -18.0487F, 0.4237F, -0.0073F, -1.5708F));
		osso(p, "cabeca", "cabeca_r172", CubeListBuilder.create().texOffs(324, 233).addBox(-2.0F, 0.0F, -1.0F, 4.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-16.0097F, -17.1715F, -17.14F, 0.4237F, -0.7927F, -1.5708F));
		osso(p, "cabeca", "cabeca_r173", CubeListBuilder.create().texOffs(336, 233).addBox(-2.0F, 0.0F, -1.0F, 4.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-16.0097F, -18.0487F, -14.9777F, -2.7179F, -1.5635F, 1.5708F));
		osso(p, "cabeca", "cabeca_r174", CubeListBuilder.create().texOffs(928, 228).addBox(-1.5F, 0.0F, -1.5F, 3.0F, 1.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(15.1597F, -16.7509F, -13.2233F, -1.6731F, 0.7781F, -1.5708F));
		osso(p, "cabeca", "cabeca_r175", CubeListBuilder.create().texOffs(940, 228).addBox(-1.5F, 0.0F, -1.5F, 3.0F, 1.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(15.1597F, -14.9818F, -12.5056F, -1.6731F, -0.0073F, -1.5708F));
		osso(p, "cabeca", "cabeca_r176", CubeListBuilder.create().texOffs(952, 228).addBox(-1.5F, 0.0F, -1.5F, 3.0F, 1.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(15.1597F, -13.2233F, -13.2491F, -1.6731F, -0.7927F, -1.5708F));
		osso(p, "cabeca", "cabeca_r177", CubeListBuilder.create().texOffs(964, 228).addBox(-1.5F, 0.0F, -1.5F, 3.0F, 1.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(15.1597F, -12.5056F, -15.0182F, 1.4685F, -1.5635F, 1.5708F));
		osso(p, "cabeca", "cabeca_r178", CubeListBuilder.create().texOffs(976, 228).addBox(-1.5F, 0.0F, -1.5F, 3.0F, 1.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(15.1597F, -13.2491F, -16.7767F, 1.4685F, -0.7781F, 1.5708F));
		osso(p, "cabeca", "cabeca_r179", CubeListBuilder.create().texOffs(988, 228).addBox(-1.5F, 0.0F, -1.5F, 3.0F, 1.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(15.1597F, -15.0182F, -17.4944F, 1.4685F, 0.0073F, 1.5708F));
		osso(p, "cabeca", "cabeca_r180", CubeListBuilder.create().texOffs(1000, 228).addBox(-1.5F, 0.0F, -1.5F, 3.0F, 1.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(15.1597F, -16.7767F, -16.7509F, 1.4685F, 0.7927F, 1.5708F));
		osso(p, "cabeca", "cabeca_r181", CubeListBuilder.create().texOffs(1012, 228).addBox(-1.5F, 0.0F, -1.5F, 3.0F, 1.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(15.1597F, -17.4944F, -14.9818F, -1.6731F, 1.5635F, -1.5708F));
		osso(p, "cabeca", "cabeca_r182", CubeListBuilder.create().texOffs(524, 233).addBox(-1.5F, 0.0F, -1.0F, 3.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(16.5597F, -16.3618F, -13.6181F, -2.3166F, 0.7781F, -1.5708F));
		osso(p, "cabeca", "cabeca_r183", CubeListBuilder.create().texOffs(534, 233).addBox(-1.5F, 0.0F, -1.0F, 3.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(16.5597F, -14.9858F, -13.0599F, -2.3166F, -0.0073F, -1.5708F));
		osso(p, "cabeca", "cabeca_r184", CubeListBuilder.create().texOffs(544, 233).addBox(-1.5F, 0.0F, -1.0F, 3.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(16.5597F, -13.6181F, -13.6382F, -2.3166F, -0.7927F, -1.5708F));
		osso(p, "cabeca", "cabeca_r185", CubeListBuilder.create().texOffs(554, 233).addBox(-1.5F, 0.0F, -1.0F, 3.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(16.5597F, -13.0599F, -15.0142F, 0.8249F, -1.5635F, 1.5708F));
		osso(p, "cabeca", "cabeca_r186", CubeListBuilder.create().texOffs(564, 233).addBox(-1.5F, 0.0F, -1.0F, 3.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(16.5597F, -13.6382F, -16.3819F, 0.8249F, -0.7781F, 1.5708F));
		osso(p, "cabeca", "cabeca_r187", CubeListBuilder.create().texOffs(574, 233).addBox(-1.5F, 0.0F, -1.0F, 3.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(16.5597F, -15.0142F, -16.9401F, 0.8249F, 0.0073F, 1.5708F));
		osso(p, "cabeca", "cabeca_r188", CubeListBuilder.create().texOffs(584, 233).addBox(-1.5F, 0.0F, -1.0F, 3.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(16.5597F, -16.3819F, -16.3618F, 0.8249F, 0.7927F, 1.5708F));
		osso(p, "cabeca", "cabeca_r189", CubeListBuilder.create().texOffs(594, 233).addBox(-1.5F, 0.0F, -1.0F, 3.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(16.5597F, -16.9401F, -14.9858F, -2.3166F, 1.5635F, -1.5708F));
		osso(p, "cabeca", "cabeca_r190", CubeListBuilder.create().texOffs(684, 233).addBox(-1.0F, 0.0F, -1.0F, 2.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(17.2597F, -15.5512F, -14.4407F, -2.8606F, 0.7781F, -1.5708F));
		osso(p, "cabeca", "cabeca_r191", CubeListBuilder.create().texOffs(692, 233).addBox(-1.0F, 0.0F, -1.0F, 2.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(17.2597F, -14.9943F, -14.2147F, -2.8606F, -0.0073F, -1.5708F));
		osso(p, "cabeca", "cabeca_r192", CubeListBuilder.create().texOffs(700, 233).addBox(-1.0F, 0.0F, -1.0F, 2.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(17.2597F, -14.4407F, -14.4488F, -2.8606F, -0.7927F, -1.5708F));
		osso(p, "cabeca", "cabeca_r193", CubeListBuilder.create().texOffs(708, 233).addBox(-1.0F, 0.0F, -1.0F, 2.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(17.2597F, -14.2147F, -15.0057F, 0.281F, -1.5635F, 1.5708F));
		osso(p, "cabeca", "cabeca_r194", CubeListBuilder.create().texOffs(716, 233).addBox(-1.0F, 0.0F, -1.0F, 2.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(17.2597F, -14.4488F, -15.5593F, 0.281F, -0.7781F, 1.5708F));
		osso(p, "cabeca", "cabeca_r195", CubeListBuilder.create().texOffs(724, 233).addBox(-1.0F, 0.0F, -1.0F, 2.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(17.2597F, -15.0057F, -15.7853F, 0.281F, 0.0073F, 1.5708F));
		osso(p, "cabeca", "cabeca_r196", CubeListBuilder.create().texOffs(732, 233).addBox(-1.0F, 0.0F, -1.0F, 2.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(17.2597F, -15.5593F, -15.5512F, 0.281F, 0.7927F, 1.5708F));
		osso(p, "cabeca", "cabeca_r197", CubeListBuilder.create().texOffs(740, 233).addBox(-1.0F, 0.0F, -1.0F, 2.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(17.2597F, -15.7853F, -14.9943F, -2.8606F, 1.5635F, -1.5708F));
		osso(p, "cabeca", "cabeca_r198", CubeListBuilder.create().texOffs(866, 205).addBox(-2.5F, 0.0F, -2.5F, 5.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(14.1097F, -18.0803F, -11.8743F, -2.015F, 0.7781F, -1.5708F));
	}

	private static void parte5(Map<String, PartDefinition> p) {
		osso(p, "cabeca", "cabeca_r199", CubeListBuilder.create().texOffs(886, 205).addBox(-2.5F, 0.0F, -2.5F, 5.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(14.1097F, -14.968F, -10.6117F, -2.015F, -0.0073F, -1.5708F));
		osso(p, "cabeca", "cabeca_r200", CubeListBuilder.create().texOffs(906, 205).addBox(-2.5F, 0.0F, -2.5F, 5.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(14.1097F, -11.8743F, -11.9197F, -2.015F, -0.7927F, -1.5708F));
		osso(p, "cabeca", "cabeca_r201", CubeListBuilder.create().texOffs(926, 205).addBox(-2.5F, 0.0F, -2.5F, 5.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(14.1097F, -10.6117F, -15.032F, 1.1266F, -1.5635F, 1.5708F));
		osso(p, "cabeca", "cabeca_r202", CubeListBuilder.create().texOffs(946, 205).addBox(-2.5F, 0.0F, -2.5F, 5.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(14.1097F, -11.9197F, -18.1257F, 1.1266F, -0.7781F, 1.5708F));
		osso(p, "cabeca", "cabeca_r203", CubeListBuilder.create().texOffs(966, 205).addBox(-2.5F, 0.0F, -2.5F, 5.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(14.1097F, -15.032F, -19.3883F, 1.1266F, 0.0073F, 1.5708F));
		osso(p, "cabeca", "cabeca_r204", CubeListBuilder.create().texOffs(986, 205).addBox(-2.5F, 0.0F, -2.5F, 5.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(14.1097F, -18.1257F, -18.0803F, 1.1266F, 0.7927F, 1.5708F));
		osso(p, "cabeca", "cabeca_r205", CubeListBuilder.create().texOffs(0, 211).addBox(-2.5F, 0.0F, -2.5F, 5.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(14.1097F, -19.3883F, -14.968F, -2.015F, 1.5635F, -1.5708F));
		osso(p, "cabeca", "cabeca_r206", CubeListBuilder.create().texOffs(348, 233).addBox(-2.0F, 0.0F, -1.0F, 4.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(16.0097F, -17.14F, -12.8285F, -2.7179F, 0.7781F, -1.5708F));
		osso(p, "cabeca", "cabeca_r207", CubeListBuilder.create().texOffs(360, 233).addBox(-2.0F, 0.0F, -1.0F, 4.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(16.0097F, -14.9777F, -11.9513F, -2.7179F, -0.0073F, -1.5708F));
		osso(p, "cabeca", "cabeca_r208", CubeListBuilder.create().texOffs(372, 233).addBox(-2.0F, 0.0F, -1.0F, 4.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(16.0097F, -12.8285F, -12.86F, -2.7179F, -0.7927F, -1.5708F));
		osso(p, "cabeca", "cabeca_r209", CubeListBuilder.create().texOffs(384, 233).addBox(-2.0F, 0.0F, -1.0F, 4.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(16.0097F, -11.9513F, -15.0223F, 0.4237F, -1.5635F, 1.5708F));
		osso(p, "cabeca", "cabeca_r210", CubeListBuilder.create().texOffs(396, 233).addBox(-2.0F, 0.0F, -1.0F, 4.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(16.0097F, -12.86F, -17.1715F, 0.4237F, -0.7781F, 1.5708F));
		osso(p, "cabeca", "cabeca_r211", CubeListBuilder.create().texOffs(408, 233).addBox(-2.0F, 0.0F, -1.0F, 4.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(16.0097F, -15.0223F, -18.0487F, 0.4237F, 0.0073F, 1.5708F));
		osso(p, "cabeca", "cabeca_r212", CubeListBuilder.create().texOffs(420, 233).addBox(-2.0F, 0.0F, -1.0F, 4.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(16.0097F, -17.1715F, -17.14F, 0.4237F, 0.7927F, 1.5708F));
		osso(p, "cabeca", "cabeca_r213", CubeListBuilder.create().texOffs(432, 233).addBox(-2.0F, 0.0F, -1.0F, 4.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(16.0097F, -18.0487F, -14.9777F, -2.7179F, 1.5635F, -1.5708F));
		osso(p, "cabeca", "vara1", CubeListBuilder.create(), PartPose.offset(0.0F, -27.0F, -9.0F));
		osso(p, "vara1", "vara1_r1", CubeListBuilder.create().texOffs(994, 61).addBox(-1.5F, 0.0F, -5.5F, 3.0F, 1.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.609F, -4.5096F, -1.8715F, 1.9371F, 1.0082F, 0.341F));
		osso(p, "vara1", "vara1_r2", CubeListBuilder.create().texOffs(998, 86).addBox(-1.5F, 0.0F, -5.0F, 3.0F, 1.0F, 10.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -4.3193F, -2.774F, 1.7445F, 0.0F, 0.0F));
		osso(p, "vara1", "vara1_r3", CubeListBuilder.create().texOffs(994, 74).addBox(-1.5F, 0.0F, -5.5F, 3.0F, 1.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.609F, -4.5096F, -1.8715F, 1.9371F, -1.0082F, -0.341F));
		osso(p, "vara1", "vara1_r4", CubeListBuilder.create().texOffs(672, 86).addBox(-1.5F, 0.0F, -5.5F, 3.0F, 1.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.609F, -4.8904F, -0.0665F, -1.9932F, -1.0082F, -2.8006F));
		osso(p, "vara1", "vara1_r5", CubeListBuilder.create().texOffs(700, 86).addBox(-1.5F, 0.0F, -5.5F, 3.0F, 1.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -5.0807F, 0.836F, -1.8012F, 0.0F, -3.1416F));
		osso(p, "vara1", "vara1_r6", CubeListBuilder.create().texOffs(728, 86).addBox(-1.5F, 0.0F, -5.5F, 3.0F, 1.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.609F, -4.8904F, -0.0665F, -1.9932F, 1.0082F, 2.8006F));
		osso(p, "vara1", "vara1_r7", CubeListBuilder.create().texOffs(904, 130).addBox(-1.5F, 0.0F, -4.5F, 3.0F, 1.0F, 9.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.4206F, -12.6496F, -4.5231F, 2.3445F, 0.8765F, 0.6638F));
		osso(p, "vara1", "vara1_r8", CubeListBuilder.create().texOffs(928, 130).addBox(-1.5F, 0.0F, -4.5F, 3.0F, 1.0F, 9.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -12.2792F, -5.2452F, 2.0241F, 0.0F, 0.0F));
		osso(p, "vara1", "vara1_r9", CubeListBuilder.create().texOffs(952, 130).addBox(-1.5F, 0.0F, -4.5F, 3.0F, 1.0F, 9.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.4206F, -12.6496F, -4.5231F, 2.3445F, -0.8765F, -0.6638F));
		osso(p, "vara1", "vara1_r10", CubeListBuilder.create().texOffs(30, 109).addBox(-1.5F, 0.0F, -5.0F, 3.0F, 1.0F, 10.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.4206F, -13.3904F, -3.0789F, -2.3857F, -0.8765F, -2.4778F));
		osso(p, "vara1", "vara1_r11", CubeListBuilder.create().texOffs(56, 109).addBox(-1.5F, 0.0F, -5.0F, 3.0F, 1.0F, 10.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -13.7608F, -2.3568F, -2.0656F, 0.0F, -3.1416F));
		osso(p, "vara1", "vara1_r12", CubeListBuilder.create().texOffs(82, 109).addBox(-1.5F, 0.0F, -5.0F, 3.0F, 1.0F, 10.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.4206F, -13.3904F, -3.0789F, -2.3857F, 0.8765F, 2.4778F));
		osso(p, "vara1", "vara2", CubeListBuilder.create(), PartPose.offset(0.0F, -16.64F, -5.664F));
		osso(p, "vara2", "vara2_r1", CubeListBuilder.create().texOffs(784, 130).addBox(-1.5F, 0.0F, -4.5F, 3.0F, 1.0F, 9.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.293F, -1.7498F, -2.8546F, 2.6337F, 0.6768F, 0.8652F));
		osso(p, "vara2", "vara2_r2", CubeListBuilder.create().texOffs(1002, 140).addBox(-1.5F, 0.0F, -4.0F, 3.0F, 1.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -1.2438F, -3.3886F, 2.3133F, 0.0F, 0.0F));
		osso(p, "vara2", "vara2_r3", CubeListBuilder.create().texOffs(808, 130).addBox(-1.5F, 0.0F, -4.5F, 3.0F, 1.0F, 9.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.293F, -1.7498F, -2.8546F, 2.6337F, -0.6768F, -0.8652F));
		osso(p, "vara2", "vara2_r4", CubeListBuilder.create().texOffs(832, 130).addBox(-1.5F, 0.0F, -4.5F, 3.0F, 1.0F, 9.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.293F, -2.7617F, -1.7866F, -2.6733F, -0.6768F, -2.2764F));
		osso(p, "vara2", "vara2_r5", CubeListBuilder.create().texOffs(856, 130).addBox(-1.5F, 0.0F, -4.5F, 3.0F, 1.0F, 9.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -3.2677F, -1.2527F, -2.353F, 0.0F, -3.1416F));
		osso(p, "vara2", "vara2_r6", CubeListBuilder.create().texOffs(880, 130).addBox(-1.5F, 0.0F, -4.5F, 3.0F, 1.0F, 9.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.293F, -2.7617F, -1.7866F, -2.6733F, 0.6768F, 2.2764F));
		osso(p, "vara2", "vara2_r7", CubeListBuilder.create().texOffs(170, 159).addBox(-1.5F, 0.0F, -4.0F, 3.0F, 1.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.1687F, -6.0999F, -8.395F, 2.8665F, 0.4132F, 0.9873F));
		osso(p, "vara2", "vara2_r8", CubeListBuilder.create().texOffs(454, 176).addBox(-1.5F, 0.0F, -3.5F, 3.0F, 1.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -5.5097F, -8.7051F, 2.645F, 0.0F, 0.0F));
		osso(p, "vara2", "vara2_r9", CubeListBuilder.create().texOffs(192, 159).addBox(-1.5F, 0.0F, -4.0F, 3.0F, 1.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.1687F, -6.0999F, -8.395F, 2.8665F, -0.4132F, -0.9873F));
		osso(p, "vara2", "vara2_r10", CubeListBuilder.create().texOffs(214, 159).addBox(-1.5F, 0.0F, -4.0F, 3.0F, 1.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.1687F, -7.2801F, -7.775F, -2.9046F, -0.4132F, -2.1543F));
		osso(p, "vara2", "vara2_r11", CubeListBuilder.create().texOffs(236, 159).addBox(-1.5F, 0.0F, -4.0F, 3.0F, 1.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -7.8703F, -7.4649F, -2.6829F, 0.0F, -3.1416F));
	}

	private static void parte6(Map<String, PartDefinition> p) {
		osso(p, "vara2", "vara2_r12", CubeListBuilder.create().texOffs(258, 159).addBox(-1.5F, 0.0F, -4.0F, 3.0F, 1.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.1687F, -7.2801F, -7.775F, -2.9046F, 0.4132F, 2.1543F));
		osso(p, "vara2", "vara3", CubeListBuilder.create(), PartPose.offset(0.0F, -8.24F, -11.088F));
		osso(p, "vara3", "vara3_r1", CubeListBuilder.create().texOffs(460, 159).addBox(-1.0F, 0.0F, -4.0F, 2.0F, 1.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.0665F, 0.1458F, -3.0523F, 3.0282F, 0.1688F, 1.0329F));
		osso(p, "vara3", "vara3_r2", CubeListBuilder.create().texOffs(480, 159).addBox(-1.0F, 0.0F, -4.0F, 2.0F, 1.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.7417F, -3.1705F, 2.9369F, 0.0F, 0.0F));
		osso(p, "vara3", "vara3_r3", CubeListBuilder.create().texOffs(500, 159).addBox(-1.0F, 0.0F, -4.0F, 2.0F, 1.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.0665F, 0.1458F, -3.0523F, 3.0282F, -0.1688F, -1.0329F));
		osso(p, "vara3", "vara3_r4", CubeListBuilder.create().texOffs(286, 140).addBox(-1.0F, 0.0F, -4.5F, 2.0F, 1.0F, 9.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.0665F, -1.0459F, -2.8158F, -3.0644F, -0.1688F, -2.1087F));
		osso(p, "vara3", "vara3_r5", CubeListBuilder.create().texOffs(308, 140).addBox(-1.0F, 0.0F, -4.5F, 2.0F, 1.0F, 9.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -1.6418F, -2.6976F, -2.9727F, 0.0F, -3.1416F));
		osso(p, "vara3", "vara3_r6", CubeListBuilder.create().texOffs(330, 140).addBox(-1.0F, 0.0F, -4.5F, 2.0F, 1.0F, 9.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.0665F, -1.0459F, -2.8158F, -3.0644F, 0.1688F, 2.1087F));
		osso(p, "vara3", "vara3_r7", CubeListBuilder.create().texOffs(520, 159).addBox(-1.0F, 0.0F, -4.0F, 2.0F, 1.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.9607F, -0.1745F, -9.715F, -3.0976F, -0.0977F, 1.0399F));
		osso(p, "vara3", "vara3_r8", CubeListBuilder.create().texOffs(474, 176).addBox(-1.0F, 0.0F, -3.5F, 2.0F, 1.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.371F, -9.653F, -3.0379F, 0.0F, 0.0F));
		osso(p, "vara3", "vara3_r9", CubeListBuilder.create().texOffs(540, 159).addBox(-1.0F, 0.0F, -4.0F, 2.0F, 1.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.9607F, -0.1745F, -9.715F, -3.0976F, 0.0977F, -1.0399F));
		osso(p, "vara3", "vara3_r10", CubeListBuilder.create().texOffs(560, 159).addBox(-1.0F, 0.0F, -4.0F, 2.0F, 1.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.9607F, -1.2655F, -9.839F, 3.0637F, 0.0977F, -2.1017F));
		osso(p, "vara3", "vara3_r11", CubeListBuilder.create().texOffs(580, 159).addBox(-1.0F, 0.0F, -4.0F, 2.0F, 1.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -1.811F, -9.901F, 3.0042F, 0.0F, -3.1416F));
		osso(p, "vara3", "vara3_r12", CubeListBuilder.create().texOffs(600, 159).addBox(-1.0F, 0.0F, -4.0F, 2.0F, 1.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.9607F, -1.2655F, -9.839F, 3.0637F, -0.0977F, 2.1017F));
		osso(p, "vara3", "vara4", CubeListBuilder.create(), PartPose.offset(0.0F, -0.32F, -13.056F));
		osso(p, "vara4", "vara4_r1", CubeListBuilder.create().texOffs(280, 159).addBox(-1.0F, 0.0F, -4.0F, 2.0F, 1.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.8704F, 1.7083F, -2.5847F, -2.9528F, -0.3279F, 1.0087F));
		osso(p, "vara4", "vara4_r2", CubeListBuilder.create().texOffs(300, 159).addBox(-1.0F, 0.0F, -4.0F, 2.0F, 1.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 2.1689F, -2.3996F, -2.766F, 0.0F, 0.0F));
		osso(p, "vara4", "vara4_r3", CubeListBuilder.create().texOffs(320, 159).addBox(-1.0F, 0.0F, -4.0F, 2.0F, 1.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.8704F, 1.7083F, -2.5847F, -2.9528F, 0.3279F, -1.0087F));
		osso(p, "vara4", "vara4_r4", CubeListBuilder.create().texOffs(220, 140).addBox(-1.0F, 0.0F, -4.5F, 2.0F, 1.0F, 9.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.8704F, 0.787F, -2.9551F, 2.921F, 0.3279F, -2.1329F));
		osso(p, "vara4", "vara4_r5", CubeListBuilder.create().texOffs(242, 140).addBox(-1.0F, 0.0F, -4.5F, 2.0F, 1.0F, 9.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.3264F, -3.1402F, 2.7345F, 0.0F, -3.1416F));
		osso(p, "vara4", "vara4_r6", CubeListBuilder.create().texOffs(264, 140).addBox(-1.0F, 0.0F, -4.5F, 2.0F, 1.0F, 9.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.8704F, 0.787F, -2.9551F, 2.921F, -0.3279F, 2.1329F));
		osso(p, "vara4", "vara4_r7", CubeListBuilder.create().texOffs(340, 159).addBox(-1.0F, 0.0F, -4.0F, 2.0F, 1.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.775F, 5.2335F, -8.5975F, -2.7629F, -0.5765F, 0.926F));
		osso(p, "vara4", "vara4_r8", CubeListBuilder.create().texOffs(360, 159).addBox(-1.0F, 0.0F, -4.0F, 2.0F, 1.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 5.577F, -8.3181F, -2.4646F, 0.0F, 0.0F));
		osso(p, "vara4", "vara4_r9", CubeListBuilder.create().texOffs(380, 159).addBox(-1.0F, 0.0F, -4.0F, 2.0F, 1.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.775F, 5.2335F, -8.5975F, -2.7629F, 0.5765F, -0.926F));
		osso(p, "vara4", "vara4_r10", CubeListBuilder.create().texOffs(400, 159).addBox(-1.0F, 0.0F, -4.0F, 2.0F, 1.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.775F, 4.5465F, -9.1565F, 2.7336F, 0.5765F, -2.2156F));
		osso(p, "vara4", "vara4_r11", CubeListBuilder.create().texOffs(420, 159).addBox(-1.0F, 0.0F, -4.0F, 2.0F, 1.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 4.203F, -9.4359F, 2.4356F, 0.0F, -3.1416F));
		osso(p, "vara4", "vara4_r12", CubeListBuilder.create().texOffs(440, 159).addBox(-1.0F, 0.0F, -4.0F, 2.0F, 1.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.775F, 4.5465F, -9.1565F, 2.7336F, -0.5765F, 2.2156F));
		osso(p, "vara4", "vara5", CubeListBuilder.create(), PartPose.offset(0.0F, 7.12F, -11.568F));
		osso(p, "vara5", "vara5_r1", CubeListBuilder.create().texOffs(976, 130).addBox(-1.0F, 0.0F, -4.5F, 2.0F, 1.0F, 9.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.6922F, 3.0657F, -1.5062F, -2.5298F, -0.7812F, 0.7802F));
		osso(p, "vara5", "vara5_r2", CubeListBuilder.create().texOffs(998, 130).addBox(-1.0F, 0.0F, -4.5F, 2.0F, 1.0F, 9.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 3.2941F, -1.1843F, -2.1878F, 0.0F, 0.0F));
		osso(p, "vara5", "vara5_r3", CubeListBuilder.create().texOffs(0, 140).addBox(-1.0F, 0.0F, -4.5F, 2.0F, 1.0F, 9.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.6922F, 3.0657F, -1.5062F, -2.5298F, 0.7812F, -0.7802F));
		osso(p, "vara5", "vara5_r4", CubeListBuilder.create().texOffs(22, 140).addBox(-1.0F, 0.0F, -4.5F, 2.0F, 1.0F, 9.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.6922F, 2.609F, -2.15F, 2.5033F, 0.7812F, -2.3614F));
		osso(p, "vara5", "vara5_r5", CubeListBuilder.create().texOffs(44, 140).addBox(-1.0F, 0.0F, -4.5F, 2.0F, 1.0F, 9.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 2.3807F, -2.4719F, 2.1616F, 0.0F, -3.1416F));
		osso(p, "vara5", "vara5_r6", CubeListBuilder.create().texOffs(66, 140).addBox(-1.0F, 0.0F, -4.5F, 2.0F, 1.0F, 9.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.6922F, 2.609F, -2.15F, 2.5033F, -0.7812F, 2.3614F));
		osso(p, "vara5", "vara5_r7", CubeListBuilder.create().texOffs(88, 140).addBox(-1.0F, 0.0F, -4.5F, 2.0F, 1.0F, 9.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.6038F, 10.2503F, -5.0575F, -2.162F, -0.9596F, 0.5013F));
		osso(p, "vara5", "vara5_r8", CubeListBuilder.create().texOffs(110, 140).addBox(-1.0F, 0.0F, -4.5F, 2.0F, 1.0F, 9.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 10.3606F, -4.7299F, -1.8869F, 0.0F, 0.0F));
		osso(p, "vara5", "vara5_r9", CubeListBuilder.create().texOffs(132, 140).addBox(-1.0F, 0.0F, -4.5F, 2.0F, 1.0F, 9.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.6038F, 10.2503F, -5.0575F, -2.162F, 0.9596F, -0.5013F));
		osso(p, "vara5", "vara5_r10", CubeListBuilder.create().texOffs(154, 140).addBox(-1.0F, 0.0F, -4.5F, 2.0F, 1.0F, 9.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.6038F, 10.0297F, -5.7125F, 2.139F, 0.9596F, -2.6403F));
		osso(p, "vara5", "vara5_r11", CubeListBuilder.create().texOffs(176, 140).addBox(-1.0F, 0.0F, -4.5F, 2.0F, 1.0F, 9.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 9.9194F, -6.0401F, 1.8645F, 0.0F, -3.1416F));
		osso(p, "vara5", "vara5_r12", CubeListBuilder.create().texOffs(198, 140).addBox(-1.0F, 0.0F, -4.5F, 2.0F, 1.0F, 9.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.6038F, 10.0297F, -5.7125F, 2.139F, -0.9596F, 2.6403F));
	}

	private static void parte7(Map<String, PartDefinition> p) {
		osso(p, "vara5", "isca", CubeListBuilder.create(), PartPose.offset(0.0F, 14.08F, -6.624F));
		osso(p, "isca", "isca_r1", CubeListBuilder.create().texOffs(0, 233).addBox(-1.5F, 0.0F, -1.5F, 3.0F, 1.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.1922F, -0.1958F, 0.4938F, -0.3255F, -1.1781F, 0.0F));
		osso(p, "isca", "isca_r2", CubeListBuilder.create().texOffs(12, 233).addBox(-1.5F, 0.0F, -1.5F, 3.0F, 1.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.4938F, -0.1958F, 1.1922F, -0.3255F, -0.3927F, 0.0F));
		osso(p, "isca", "isca_r3", CubeListBuilder.create().texOffs(24, 233).addBox(-1.5F, 0.0F, -1.5F, 3.0F, 1.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.4938F, -0.1958F, 1.1922F, -0.3255F, 0.3927F, 0.0F));
		osso(p, "isca", "isca_r4", CubeListBuilder.create().texOffs(36, 233).addBox(-1.5F, 0.0F, -1.5F, 3.0F, 1.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.1922F, -0.1958F, 0.4938F, -0.3255F, 1.1781F, 0.0F));
		osso(p, "isca", "isca_r5", CubeListBuilder.create().texOffs(48, 233).addBox(-1.5F, 0.0F, -1.5F, 3.0F, 1.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.1922F, -0.1958F, -0.4938F, 2.8161F, 1.1781F, -3.1416F));
		osso(p, "isca", "isca_r6", CubeListBuilder.create().texOffs(60, 233).addBox(-1.5F, 0.0F, -1.5F, 3.0F, 1.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.4938F, -0.1958F, -1.1922F, 2.8161F, 0.3927F, -3.1416F));
		osso(p, "isca", "isca_r7", CubeListBuilder.create().texOffs(72, 233).addBox(-1.5F, 0.0F, -1.5F, 3.0F, 1.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.4938F, -0.1958F, -1.1922F, 2.8161F, -0.3927F, -3.1416F));
		osso(p, "isca", "isca_r8", CubeListBuilder.create().texOffs(84, 233).addBox(-1.5F, 0.0F, -1.5F, 3.0F, 1.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.1922F, -0.1958F, -0.4938F, 2.8161F, -1.1781F, -3.1416F));
		osso(p, "isca", "isca_r9", CubeListBuilder.create().texOffs(630, 223).addBox(-2.0F, 0.0F, -2.0F, 4.0F, 1.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-3.0916F, 1.2524F, 1.2806F, -0.8814F, -1.1781F, 0.0F));
		osso(p, "isca", "isca_r10", CubeListBuilder.create().texOffs(646, 223).addBox(-2.0F, 0.0F, -2.0F, 4.0F, 1.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.2806F, 1.2524F, 3.0916F, -0.8814F, -0.3927F, 0.0F));
		osso(p, "isca", "isca_r11", CubeListBuilder.create().texOffs(662, 223).addBox(-2.0F, 0.0F, -2.0F, 4.0F, 1.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.2806F, 1.2524F, 3.0916F, -0.8814F, 0.3927F, 0.0F));
		osso(p, "isca", "isca_r12", CubeListBuilder.create().texOffs(678, 223).addBox(-2.0F, 0.0F, -2.0F, 4.0F, 1.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(3.0916F, 1.2524F, 1.2806F, -0.8814F, 1.1781F, 0.0F));
		osso(p, "isca", "isca_r13", CubeListBuilder.create().texOffs(694, 223).addBox(-2.0F, 0.0F, -2.0F, 4.0F, 1.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(3.0916F, 1.2524F, -1.2806F, 2.2601F, 1.1781F, -3.1416F));
		osso(p, "isca", "isca_r14", CubeListBuilder.create().texOffs(710, 223).addBox(-2.0F, 0.0F, -2.0F, 4.0F, 1.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.2806F, 1.2524F, -3.0916F, 2.2601F, 0.3927F, -3.1416F));
		osso(p, "isca", "isca_r15", CubeListBuilder.create().texOffs(726, 223).addBox(-2.0F, 0.0F, -2.0F, 4.0F, 1.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.2806F, 1.2524F, -3.0916F, 2.2601F, -0.3927F, -3.1416F));
		osso(p, "isca", "isca_r16", CubeListBuilder.create().texOffs(742, 223).addBox(-2.0F, 0.0F, -2.0F, 4.0F, 1.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-3.0916F, 1.2524F, -1.2806F, 2.2601F, -1.1781F, -3.1416F));
		osso(p, "isca", "isca_r17", CubeListBuilder.create().texOffs(170, 223).addBox(-2.5F, 0.0F, -2.0F, 5.0F, 1.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-4.1625F, 3.7048F, 1.7242F, -1.3623F, -1.1781F, 0.0F));
		osso(p, "isca", "isca_r18", CubeListBuilder.create().texOffs(188, 223).addBox(-2.5F, 0.0F, -2.0F, 5.0F, 1.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.7242F, 3.7048F, 4.1625F, -1.3623F, -0.3927F, 0.0F));
		osso(p, "isca", "isca_r19", CubeListBuilder.create().texOffs(206, 223).addBox(-2.5F, 0.0F, -2.0F, 5.0F, 1.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.7242F, 3.7048F, 4.1625F, -1.3623F, 0.3927F, 0.0F));
		osso(p, "isca", "isca_r20", CubeListBuilder.create().texOffs(224, 223).addBox(-2.5F, 0.0F, -2.0F, 5.0F, 1.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(4.1625F, 3.7048F, 1.7242F, -1.3623F, 1.1781F, 0.0F));
		osso(p, "isca", "isca_r21", CubeListBuilder.create().texOffs(242, 223).addBox(-2.5F, 0.0F, -2.0F, 5.0F, 1.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(4.1625F, 3.7048F, -1.7242F, 1.7793F, 1.1781F, -3.1416F));
		osso(p, "isca", "isca_r22", CubeListBuilder.create().texOffs(260, 223).addBox(-2.5F, 0.0F, -2.0F, 5.0F, 1.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.7242F, 3.7048F, -4.1625F, 1.7793F, 0.3927F, -3.1416F));
		osso(p, "isca", "isca_r23", CubeListBuilder.create().texOffs(278, 223).addBox(-2.5F, 0.0F, -2.0F, 5.0F, 1.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.7242F, 3.7048F, -4.1625F, 1.7793F, -0.3927F, -3.1416F));
		osso(p, "isca", "isca_r24", CubeListBuilder.create().texOffs(296, 223).addBox(-2.5F, 0.0F, -2.0F, 5.0F, 1.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-4.1625F, 3.7048F, -1.7242F, 1.7793F, -1.1781F, -3.1416F));
		osso(p, "isca", "isca_r25", CubeListBuilder.create().texOffs(314, 223).addBox(-2.5F, 0.0F, -2.0F, 5.0F, 1.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-4.1181F, 6.5042F, 1.7058F, -1.8142F, -1.1781F, 0.0F));
		osso(p, "isca", "isca_r26", CubeListBuilder.create().texOffs(332, 223).addBox(-2.5F, 0.0F, -2.0F, 5.0F, 1.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.7058F, 6.5042F, 4.1181F, -1.8142F, -0.3927F, 0.0F));
		osso(p, "isca", "isca_r27", CubeListBuilder.create().texOffs(350, 223).addBox(-2.5F, 0.0F, -2.0F, 5.0F, 1.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.7058F, 6.5042F, 4.1181F, -1.8142F, 0.3927F, 0.0F));
		osso(p, "isca", "isca_r28", CubeListBuilder.create().texOffs(368, 223).addBox(-2.5F, 0.0F, -2.0F, 5.0F, 1.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(4.1181F, 6.5042F, 1.7058F, -1.8142F, 1.1781F, 0.0F));
		osso(p, "isca", "isca_r29", CubeListBuilder.create().texOffs(386, 223).addBox(-2.5F, 0.0F, -2.0F, 5.0F, 1.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(4.1181F, 6.5042F, -1.7058F, 1.3274F, 1.1781F, -3.1416F));
		osso(p, "isca", "isca_r30", CubeListBuilder.create().texOffs(404, 223).addBox(-2.5F, 0.0F, -2.0F, 5.0F, 1.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.7058F, 6.5042F, -4.1181F, 1.3274F, 0.3927F, -3.1416F));
		osso(p, "isca", "isca_r31", CubeListBuilder.create().texOffs(422, 223).addBox(-2.5F, 0.0F, -2.0F, 5.0F, 1.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.7058F, 6.5042F, -4.1181F, 1.3274F, -0.3927F, -3.1416F));
		osso(p, "isca", "isca_r32", CubeListBuilder.create().texOffs(440, 223).addBox(-2.5F, 0.0F, -2.0F, 5.0F, 1.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-4.1181F, 6.5042F, -1.7058F, 1.3274F, -1.1781F, -3.1416F));
		osso(p, "isca", "isca_r33", CubeListBuilder.create().texOffs(758, 223).addBox(-2.0F, 0.0F, -2.0F, 4.0F, 1.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.9703F, 8.9006F, 1.2303F, -2.2997F, -1.1781F, 0.0F));
		osso(p, "isca", "isca_r34", CubeListBuilder.create().texOffs(774, 223).addBox(-2.0F, 0.0F, -2.0F, 4.0F, 1.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.2303F, 8.9006F, 2.9703F, -2.2997F, -0.3927F, 0.0F));
		osso(p, "isca", "isca_r35", CubeListBuilder.create().texOffs(790, 223).addBox(-2.0F, 0.0F, -2.0F, 4.0F, 1.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.2303F, 8.9006F, 2.9703F, -2.2997F, 0.3927F, 0.0F));
		osso(p, "isca", "isca_r36", CubeListBuilder.create().texOffs(806, 223).addBox(-2.0F, 0.0F, -2.0F, 4.0F, 1.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.9703F, 8.9006F, 1.2303F, -2.2997F, 1.1781F, 0.0F));
		osso(p, "isca", "isca_r37", CubeListBuilder.create().texOffs(822, 223).addBox(-2.0F, 0.0F, -2.0F, 4.0F, 1.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.9703F, 8.9006F, -1.2303F, 0.8419F, 1.1781F, -3.1416F));
		osso(p, "isca", "isca_r38", CubeListBuilder.create().texOffs(838, 223).addBox(-2.0F, 0.0F, -2.0F, 4.0F, 1.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.2303F, 8.9006F, -2.9703F, 0.8419F, 0.3927F, -3.1416F));
		osso(p, "isca", "isca_r39", CubeListBuilder.create().texOffs(854, 223).addBox(-2.0F, 0.0F, -2.0F, 4.0F, 1.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.2303F, 8.9006F, -2.9703F, 0.8419F, -0.3927F, -3.1416F));
	}

	private static void parte8(Map<String, PartDefinition> p) {
		osso(p, "isca", "isca_r40", CubeListBuilder.create().texOffs(870, 223).addBox(-2.0F, 0.0F, -2.0F, 4.0F, 1.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.9703F, 8.9006F, -1.2303F, 0.8419F, -1.1781F, -3.1416F));
		osso(p, "isca", "isca_r41", CubeListBuilder.create().texOffs(96, 233).addBox(-1.5F, 0.0F, -1.5F, 3.0F, 1.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.0266F, 10.2518F, 0.4252F, -2.8617F, -1.1781F, 0.0F));
		osso(p, "isca", "isca_r42", CubeListBuilder.create().texOffs(108, 233).addBox(-1.5F, 0.0F, -1.5F, 3.0F, 1.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.4252F, 10.2518F, 1.0266F, -2.8617F, -0.3927F, 0.0F));
		osso(p, "isca", "isca_r43", CubeListBuilder.create().texOffs(120, 233).addBox(-1.5F, 0.0F, -1.5F, 3.0F, 1.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.4252F, 10.2518F, 1.0266F, -2.8617F, 0.3927F, 0.0F));
		osso(p, "isca", "isca_r44", CubeListBuilder.create().texOffs(132, 233).addBox(-1.5F, 0.0F, -1.5F, 3.0F, 1.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.0266F, 10.2518F, 0.4252F, -2.8617F, 1.1781F, 0.0F));
		osso(p, "isca", "isca_r45", CubeListBuilder.create().texOffs(144, 233).addBox(-1.5F, 0.0F, -1.5F, 3.0F, 1.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.0266F, 10.2518F, -0.4252F, 0.2799F, 1.1781F, -3.1416F));
		osso(p, "isca", "isca_r46", CubeListBuilder.create().texOffs(156, 233).addBox(-1.5F, 0.0F, -1.5F, 3.0F, 1.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.4252F, 10.2518F, -1.0266F, 0.2799F, 0.3927F, -3.1416F));
		osso(p, "isca", "isca_r47", CubeListBuilder.create().texOffs(168, 233).addBox(-1.5F, 0.0F, -1.5F, 3.0F, 1.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.4252F, 10.2518F, -1.0266F, 0.2799F, -0.3927F, -3.1416F));
		osso(p, "isca", "isca_r48", CubeListBuilder.create().texOffs(180, 233).addBox(-1.5F, 0.0F, -1.5F, 3.0F, 1.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.0266F, 10.2518F, -0.4252F, 0.2799F, -1.1781F, -3.1416F));
		osso(p, "isca", "fios", CubeListBuilder.create(), PartPose.offset(0.0F, 8.0F, 0.0F));
		osso(p, "fios", "fios_r1", CubeListBuilder.create().texOffs(128, 109).addBox(-2.0F, 0.0F, -0.5F, 4.0F, 10.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.6F, 0.0F, 0.0F, 0.2488F, 0.0F, 0.1361F));
		osso(p, "fios", "fios_r2", CubeListBuilder.create().texOffs(138, 109).addBox(-2.0F, 0.0F, -0.5F, 4.0F, 10.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.6211F, 0.0F, 2.0328F, 0.0307F, 0.8971F, -0.0184F));
		osso(p, "fios", "fios_r3", CubeListBuilder.create().texOffs(776, 86).addBox(-2.0F, 0.0F, -0.5F, 4.0F, 11.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.5786F, 0.0F, 2.5348F, -0.0667F, 1.7959F, -0.2271F));
		osso(p, "fios", "fios_r4", CubeListBuilder.create().texOffs(786, 86).addBox(-2.0F, 0.0F, -0.5F, 4.0F, 11.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.3425F, 0.0F, 1.1281F, 0.184F, 2.693F, 0.075F));
		osso(p, "fios", "fios_r5", CubeListBuilder.create().texOffs(148, 109).addBox(-2.0F, 0.0F, -0.5F, 4.0F, 10.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.3425F, 0.0F, -1.1281F, 0.1647F, 3.5901F, 0.1403F));
		osso(p, "fios", "fios_r6", CubeListBuilder.create().texOffs(796, 86).addBox(-2.0F, 0.0F, -0.5F, 4.0F, 11.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.5786F, 0.0F, -2.5348F, 0.2212F, 4.4872F, 0.115F));
		osso(p, "fios", "fios_r7", CubeListBuilder.create().texOffs(978, 0).addBox(-2.0F, 0.0F, -0.5F, 4.0F, 13.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.6211F, 0.0F, -2.0328F, -0.1774F, 5.3861F, 0.1755F));
		osso(p, "cabeca", "mandibula", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, 9.0F, 0.0F, 0.2269F, 0.0F, 0.0F));
		osso(p, "mandibula", "mandibula_r1", CubeListBuilder.create().texOffs(336, 61).addBox(-4.5F, 0.0F, -5.5F, 9.0F, 1.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-24.4758F, 2.1109F, -4.0F, 3.0583F, 0.0F, 1.4353F));
		osso(p, "mandibula", "mandibula_r2", CubeListBuilder.create().texOffs(576, 61).addBox(-4.0F, 0.0F, -5.5F, 8.0F, 1.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-22.8078F, 7.7377F, -4.0F, 3.0227F, 0.0F, 1.1117F));
		osso(p, "mandibula", "mandibula_r3", CubeListBuilder.create().texOffs(418, 74).addBox(-3.5F, 0.0F, -5.5F, 7.0F, 1.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-19.5855F, 12.3133F, -4.0F, 3.0136F, 0.0F, 0.8055F));
		osso(p, "mandibula", "mandibula_r4", CubeListBuilder.create().texOffs(454, 74).addBox(-3.5F, 0.0F, -5.5F, 7.0F, 1.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-15.0285F, 15.9115F, -4.0F, 3.021F, 0.0F, 0.538F));
		osso(p, "mandibula", "mandibula_r5", CubeListBuilder.create().texOffs(490, 74).addBox(-3.5F, 0.0F, -5.5F, 7.0F, 1.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-9.4473F, 18.4025F, -4.0F, 3.0326F, 0.0F, 0.3072F));
		osso(p, "mandibula", "mandibula_r6", CubeListBuilder.create().texOffs(526, 74).addBox(-3.5F, 0.0F, -5.5F, 7.0F, 1.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-3.2223F, 19.6774F, -4.0F, 3.0401F, 0.0F, 0.0998F));
		osso(p, "mandibula", "mandibula_r7", CubeListBuilder.create().texOffs(562, 74).addBox(-3.5F, 0.0F, -5.5F, 7.0F, 1.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(3.2223F, 19.6774F, -4.0F, 3.0401F, 0.0F, -0.0998F));
		osso(p, "mandibula", "mandibula_r8", CubeListBuilder.create().texOffs(598, 74).addBox(-3.5F, 0.0F, -5.5F, 7.0F, 1.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(9.4473F, 18.4025F, -4.0F, 3.0326F, 0.0F, -0.3072F));
		osso(p, "mandibula", "mandibula_r9", CubeListBuilder.create().texOffs(634, 74).addBox(-3.5F, 0.0F, -5.5F, 7.0F, 1.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(15.0285F, 15.9115F, -4.0F, 3.021F, 0.0F, -0.538F));
		osso(p, "mandibula", "mandibula_r10", CubeListBuilder.create().texOffs(670, 74).addBox(-3.5F, 0.0F, -5.5F, 7.0F, 1.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(19.5855F, 12.3133F, -4.0F, 3.0136F, 0.0F, -0.8055F));
		osso(p, "mandibula", "mandibula_r11", CubeListBuilder.create().texOffs(614, 61).addBox(-4.0F, 0.0F, -5.5F, 8.0F, 1.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(22.8078F, 7.7377F, -4.0F, 3.0227F, 0.0F, -1.1117F));
		osso(p, "mandibula", "mandibula_r12", CubeListBuilder.create().texOffs(376, 61).addBox(-4.5F, 0.0F, -5.5F, 9.0F, 1.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(24.4758F, 2.1109F, -4.0F, 3.0583F, 0.0F, -1.4353F));
		osso(p, "mandibula", "mandibula_r13", CubeListBuilder.create().texOffs(616, 98).addBox(-5.0F, 0.0F, -5.0F, 10.0F, 1.0F, 10.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-22.7064F, -0.2632F, -13.5F, 2.7905F, 0.0F, 1.4419F));
		osso(p, "mandibula", "mandibula_r14", CubeListBuilder.create().texOffs(416, 61).addBox(-4.5F, 0.0F, -5.5F, 9.0F, 1.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-21.159F, 5.2297F, -13.5F, 2.7283F, 0.0F, 1.1316F));
		osso(p, "mandibula", "mandibula_r15", CubeListBuilder.create().texOffs(652, 61).addBox(-4.0F, 0.0F, -5.5F, 8.0F, 1.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-18.1697F, 9.6963F, -13.5F, 2.6913F, 0.0F, 0.8309F));
		osso(p, "mandibula", "mandibula_r16", CubeListBuilder.create().texOffs(690, 61).addBox(-4.0F, 0.0F, -5.5F, 8.0F, 1.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-13.9421F, 13.2088F, -13.5F, 2.6754F, 0.0F, 0.5607F));
		osso(p, "mandibula", "mandibula_r17", CubeListBuilder.create().texOffs(706, 74).addBox(-3.5F, 0.0F, -5.5F, 7.0F, 1.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-8.7644F, 15.6405F, -13.5F, 2.6709F, 0.0F, 0.3221F));
		osso(p, "mandibula", "mandibula_r18", CubeListBuilder.create().texOffs(742, 74).addBox(-3.5F, 0.0F, -5.5F, 7.0F, 1.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.9894F, 16.8851F, -13.5F, 2.6704F, 0.0F, 0.1049F));
		osso(p, "mandibula", "mandibula_r19", CubeListBuilder.create().texOffs(778, 74).addBox(-3.5F, 0.0F, -5.5F, 7.0F, 1.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.9894F, 16.8851F, -13.5F, 2.6704F, 0.0F, -0.1049F));
		osso(p, "mandibula", "mandibula_r20", CubeListBuilder.create().texOffs(814, 74).addBox(-3.5F, 0.0F, -5.5F, 7.0F, 1.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(8.7644F, 15.6405F, -13.5F, 2.6709F, 0.0F, -0.3221F));
		osso(p, "mandibula", "mandibula_r21", CubeListBuilder.create().texOffs(728, 61).addBox(-4.0F, 0.0F, -5.5F, 8.0F, 1.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(13.9421F, 13.2088F, -13.5F, 2.6754F, 0.0F, -0.5607F));
		osso(p, "mandibula", "mandibula_r22", CubeListBuilder.create().texOffs(766, 61).addBox(-4.0F, 0.0F, -5.5F, 8.0F, 1.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(18.1697F, 9.6963F, -13.5F, 2.6913F, 0.0F, -0.8309F));
	}

	private static void parte9(Map<String, PartDefinition> p) {
		osso(p, "mandibula", "mandibula_r23", CubeListBuilder.create().texOffs(456, 61).addBox(-4.5F, 0.0F, -5.5F, 9.0F, 1.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(21.159F, 5.2297F, -13.5F, 2.7283F, 0.0F, -1.1316F));
		osso(p, "mandibula", "mandibula_r24", CubeListBuilder.create().texOffs(656, 98).addBox(-5.0F, 0.0F, -5.0F, 10.0F, 1.0F, 10.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(22.7064F, -0.2632F, -13.5F, 2.7905F, 0.0F, -1.4419F));
		osso(p, "mandibula", "mandibula_r25", CubeListBuilder.create().texOffs(776, 98).addBox(-4.5F, 0.0F, -5.0F, 9.0F, 1.0F, 10.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-18.4797F, -3.3076F, -21.75F, 2.4788F, 0.0F, 1.4479F));
		osso(p, "mandibula", "mandibula_r26", CubeListBuilder.create().texOffs(804, 61).addBox(-4.0F, 0.0F, -5.5F, 8.0F, 1.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-17.2203F, 1.3814F, -21.75F, 2.4333F, 0.0F, 1.1497F));
		osso(p, "mandibula", "mandibula_r27", CubeListBuilder.create().texOffs(850, 74).addBox(-3.5F, 0.0F, -5.5F, 7.0F, 1.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-14.7874F, 5.1944F, -21.75F, 2.4129F, 0.0F, 0.8546F));
		osso(p, "mandibula", "mandibula_r28", CubeListBuilder.create().texOffs(886, 74).addBox(-3.5F, 0.0F, -5.5F, 7.0F, 1.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-11.3468F, 8.1929F, -21.75F, 2.4109F, 0.0F, 0.5824F));
		osso(p, "mandibula", "mandibula_r29", CubeListBuilder.create().texOffs(72, 86).addBox(-3.0F, 0.0F, -5.5F, 6.0F, 1.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-7.1329F, 10.2687F, -21.75F, 2.4166F, 0.0F, 0.3368F));
		osso(p, "mandibula", "mandibula_r30", CubeListBuilder.create().texOffs(922, 74).addBox(-3.5F, 0.0F, -5.5F, 7.0F, 1.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.4329F, 11.3312F, -21.75F, 2.4215F, 0.0F, 0.11F));
		osso(p, "mandibula", "mandibula_r31", CubeListBuilder.create().texOffs(958, 74).addBox(-3.5F, 0.0F, -5.5F, 7.0F, 1.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.4329F, 11.3312F, -21.75F, 2.4215F, 0.0F, -0.11F));
		osso(p, "mandibula", "mandibula_r32", CubeListBuilder.create().texOffs(106, 86).addBox(-3.0F, 0.0F, -5.5F, 6.0F, 1.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(7.1329F, 10.2687F, -21.75F, 2.4166F, 0.0F, -0.3368F));
		osso(p, "mandibula", "mandibula_r33", CubeListBuilder.create().texOffs(0, 86).addBox(-3.5F, 0.0F, -5.5F, 7.0F, 1.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(11.3468F, 8.1929F, -21.75F, 2.4109F, 0.0F, -0.5824F));
		osso(p, "mandibula", "mandibula_r34", CubeListBuilder.create().texOffs(36, 86).addBox(-3.5F, 0.0F, -5.5F, 7.0F, 1.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(14.7874F, 5.1944F, -21.75F, 2.4129F, 0.0F, -0.8546F));
		osso(p, "mandibula", "mandibula_r35", CubeListBuilder.create().texOffs(842, 61).addBox(-4.0F, 0.0F, -5.5F, 8.0F, 1.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(17.2203F, 1.3814F, -21.75F, 2.4333F, 0.0F, -1.1497F));
		osso(p, "mandibula", "mandibula_r36", CubeListBuilder.create().texOffs(814, 98).addBox(-4.5F, 0.0F, -5.0F, 9.0F, 1.0F, 10.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(18.4797F, -3.3076F, -21.75F, 2.4788F, 0.0F, -1.4479F));
		osso(p, "mandibula", "mandibula_r37", CubeListBuilder.create().texOffs(576, 130).addBox(-3.5F, 0.0F, -4.5F, 7.0F, 1.0F, 9.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-12.5819F, -6.1742F, -28.0F, 2.2238F, 0.0F, 1.458F));
		osso(p, "mandibula", "mandibula_r38", CubeListBuilder.create().texOffs(640, 130).addBox(-3.0F, 0.0F, -4.5F, 6.0F, 1.0F, 9.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-11.7245F, -2.6909F, -28.0F, 2.1981F, 0.0F, 1.1813F));
		osso(p, "mandibula", "mandibula_r39", CubeListBuilder.create().texOffs(928, 98).addBox(-3.0F, 0.0F, -5.0F, 6.0F, 1.0F, 10.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-10.068F, 0.1415F, -28.0F, 2.1887F, 0.0F, 0.8975F));
		osso(p, "mandibula", "mandibula_r40", CubeListBuilder.create().texOffs(992, 98).addBox(-2.5F, 0.0F, -5.0F, 5.0F, 1.0F, 10.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-7.7255F, 2.369F, -28.0F, 2.192F, 0.0F, 0.6231F));
		osso(p, "mandibula", "mandibula_r41", CubeListBuilder.create().texOffs(996, 109).addBox(-2.5F, 0.0F, -4.5F, 5.0F, 1.0F, 9.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-4.8564F, 3.911F, -28.0F, 2.2004F, 0.0F, 0.3649F));
		osso(p, "mandibula", "mandibula_r42", CubeListBuilder.create().texOffs(700, 130).addBox(-2.5F, 0.0F, -4.5F, 5.0F, 1.0F, 9.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.6564F, 4.7003F, -28.0F, 2.2066F, 0.0F, 0.12F));
		osso(p, "mandibula", "mandibula_r43", CubeListBuilder.create().texOffs(728, 130).addBox(-2.5F, 0.0F, -4.5F, 5.0F, 1.0F, 9.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.6564F, 4.7003F, -28.0F, 2.2066F, 0.0F, -0.12F));
		osso(p, "mandibula", "mandibula_r44", CubeListBuilder.create().texOffs(756, 130).addBox(-2.5F, 0.0F, -4.5F, 5.0F, 1.0F, 9.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(4.8564F, 3.911F, -28.0F, 2.2004F, 0.0F, -0.3649F));
		osso(p, "mandibula", "mandibula_r45", CubeListBuilder.create().texOffs(0, 109).addBox(-2.5F, 0.0F, -5.0F, 5.0F, 1.0F, 10.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(7.7255F, 2.369F, -28.0F, 2.192F, 0.0F, -0.6231F));
		osso(p, "mandibula", "mandibula_r46", CubeListBuilder.create().texOffs(960, 98).addBox(-3.0F, 0.0F, -5.0F, 6.0F, 1.0F, 10.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(10.068F, 0.1415F, -28.0F, 2.1887F, 0.0F, -0.8975F));
		osso(p, "mandibula", "mandibula_r47", CubeListBuilder.create().texOffs(670, 130).addBox(-3.0F, 0.0F, -4.5F, 6.0F, 1.0F, 9.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(11.7245F, -2.6909F, -28.0F, 2.1981F, 0.0F, -1.1813F));
		osso(p, "mandibula", "mandibula_r48", CubeListBuilder.create().texOffs(608, 130).addBox(-3.5F, 0.0F, -4.5F, 7.0F, 1.0F, 9.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(12.5819F, -6.1742F, -28.0F, 2.2238F, 0.0F, -1.458F));
		osso(p, "mandibula", "mandibula_r49", CubeListBuilder.create().texOffs(916, 168).addBox(-2.5F, 0.0F, -3.5F, 5.0F, 1.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-6.8807F, -8.2408F, -31.95F, 2.0764F, 0.0F, 1.4764F));
		osso(p, "mandibula", "mandibula_r50", CubeListBuilder.create().texOffs(940, 168).addBox(-2.5F, 0.0F, -3.5F, 5.0F, 1.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-6.4118F, -5.9633F, -31.95F, 2.0659F, 0.0F, 1.2401F));
		osso(p, "mandibula", "mandibula_r51", CubeListBuilder.create().texOffs(44, 176).addBox(-2.0F, 0.0F, -3.5F, 4.0F, 1.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-5.506F, -4.1113F, -31.95F, 2.0664F, 0.0F, 0.9824F));
		osso(p, "mandibula", "mandibula_r52", CubeListBuilder.create().texOffs(66, 176).addBox(-2.0F, 0.0F, -3.5F, 4.0F, 1.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-4.2249F, -2.6549F, -31.95F, 2.0757F, 0.0F, 0.7098F));
		osso(p, "mandibula", "mandibula_r53", CubeListBuilder.create().texOffs(88, 176).addBox(-2.0F, 0.0F, -3.5F, 4.0F, 1.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.6559F, -1.6466F, -31.95F, 2.0886F, 0.0F, 0.4284F));
		osso(p, "mandibula", "mandibula_r54", CubeListBuilder.create().texOffs(414, 176).addBox(-1.5F, 0.0F, -3.5F, 3.0F, 1.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.9059F, -1.1306F, -31.95F, 2.0978F, 0.0F, 0.1431F));
		osso(p, "mandibula", "mandibula_r55", CubeListBuilder.create().texOffs(434, 176).addBox(-1.5F, 0.0F, -3.5F, 3.0F, 1.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.9059F, -1.1306F, -31.95F, 2.0978F, 0.0F, -0.1431F));
		osso(p, "mandibula", "mandibula_r56", CubeListBuilder.create().texOffs(110, 176).addBox(-2.0F, 0.0F, -3.5F, 4.0F, 1.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.6559F, -1.6466F, -31.95F, 2.0886F, 0.0F, -0.4284F));
		osso(p, "mandibula", "mandibula_r57", CubeListBuilder.create().texOffs(132, 176).addBox(-2.0F, 0.0F, -3.5F, 4.0F, 1.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(4.2249F, -2.6549F, -31.95F, 2.0757F, 0.0F, -0.7098F));
		osso(p, "mandibula", "mandibula_r58", CubeListBuilder.create().texOffs(154, 176).addBox(-2.0F, 0.0F, -3.5F, 4.0F, 1.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(5.506F, -4.1113F, -31.95F, 2.0664F, 0.0F, -0.9824F));
		osso(p, "mandibula", "mandibula_r59", CubeListBuilder.create().texOffs(964, 168).addBox(-2.5F, 0.0F, -3.5F, 5.0F, 1.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(6.4118F, -5.9633F, -31.95F, 2.0659F, 0.0F, -1.2401F));
		osso(p, "mandibula", "mandibula_r60", CubeListBuilder.create().texOffs(988, 168).addBox(-2.5F, 0.0F, -3.5F, 5.0F, 1.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(6.8807F, -8.2408F, -31.95F, 2.0764F, 0.0F, -1.4764F));
		osso(p, "mandibula", "mandibula_r61", CubeListBuilder.create().texOffs(378, 217).addBox(-1.5F, 0.0F, -2.5F, 3.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.5066F, -9.4519F, -33.9F, 1.8362F, 0.0F, 1.5128F));
		osso(p, "mandibula", "mandibula_r62", CubeListBuilder.create().texOffs(394, 217).addBox(-1.5F, 0.0F, -2.5F, 3.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.3357F, -8.0988F, -33.9F, 1.8384F, 0.0F, 1.3633F));
	}

	private static void parte10(Map<String, PartDefinition> p) {
		osso(p, "mandibula", "mandibula_r63", CubeListBuilder.create().texOffs(410, 217).addBox(-1.5F, 0.0F, -2.5F, 3.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.0057F, -6.9985F, -33.9F, 1.846F, 0.0F, 1.1825F));
		osso(p, "mandibula", "mandibula_r64", CubeListBuilder.create().texOffs(426, 217).addBox(-1.5F, 0.0F, -2.5F, 3.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.5391F, -6.1332F, -33.9F, 1.8563F, 0.0F, 0.9509F));
		osso(p, "mandibula", "mandibula_r65", CubeListBuilder.create().texOffs(442, 217).addBox(-1.5F, 0.0F, -2.5F, 3.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.9675F, -5.5342F, -33.9F, 1.8643F, 0.0F, 0.6402F));
		osso(p, "mandibula", "mandibula_r66", CubeListBuilder.create().texOffs(640, 228).addBox(-1.0F, 0.0F, -2.0F, 2.0F, 1.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.33F, -5.2276F, -33.9F, 1.8668F, 0.0F, 0.2309F));
		osso(p, "mandibula", "mandibula_r67", CubeListBuilder.create().texOffs(652, 228).addBox(-1.0F, 0.0F, -2.0F, 2.0F, 1.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.33F, -5.2276F, -33.9F, 1.8668F, 0.0F, -0.2309F));
		osso(p, "mandibula", "mandibula_r68", CubeListBuilder.create().texOffs(458, 217).addBox(-1.5F, 0.0F, -2.5F, 3.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.9675F, -5.5342F, -33.9F, 1.8643F, 0.0F, -0.6402F));
		osso(p, "mandibula", "mandibula_r69", CubeListBuilder.create().texOffs(474, 217).addBox(-1.5F, 0.0F, -2.5F, 3.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.5391F, -6.1332F, -33.9F, 1.8563F, 0.0F, -0.9509F));
		osso(p, "mandibula", "mandibula_r70", CubeListBuilder.create().texOffs(490, 217).addBox(-1.5F, 0.0F, -2.5F, 3.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.0057F, -6.9985F, -33.9F, 1.846F, 0.0F, -1.1825F));
		osso(p, "mandibula", "mandibula_r71", CubeListBuilder.create().texOffs(506, 217).addBox(-1.5F, 0.0F, -2.5F, 3.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.3357F, -8.0988F, -33.9F, 1.8384F, 0.0F, -1.3633F));
		osso(p, "mandibula", "mandibula_r72", CubeListBuilder.create().texOffs(522, 217).addBox(-1.5F, 0.0F, -2.5F, 3.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.5066F, -9.4519F, -33.9F, 1.8362F, 0.0F, -1.5128F));
		osso(p, "mandibula", "mandibula_r73", CubeListBuilder.create().texOffs(76, 61).addBox(-5.5F, 0.0F, -5.5F, 11.0F, 1.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-20.75F, 0.9444F, -4.0F, -2.942F, 0.0F, -2.7034F));
		osso(p, "mandibula", "mandibula_r74", CubeListBuilder.create().texOffs(252, 61).addBox(-5.0F, 0.0F, -5.5F, 10.0F, 1.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-12.45F, 4.0556F, -4.0F, -2.9436F, 0.0F, -2.8675F));
		osso(p, "mandibula", "mandibula_r75", CubeListBuilder.create().texOffs(496, 61).addBox(-4.5F, 0.0F, -5.5F, 9.0F, 1.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-4.15F, 5.6111F, -4.0F, -2.9441F, 0.0F, -3.0482F));
		osso(p, "mandibula", "mandibula_r76", CubeListBuilder.create().texOffs(536, 61).addBox(-4.5F, 0.0F, -5.5F, 9.0F, 1.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(4.15F, 5.6111F, -4.0F, -2.9441F, 0.0F, 3.0482F));
		osso(p, "mandibula", "mandibula_r77", CubeListBuilder.create().texOffs(294, 61).addBox(-5.0F, 0.0F, -5.5F, 10.0F, 1.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(12.45F, 4.0556F, -4.0F, -2.9436F, 0.0F, 2.8675F));
		osso(p, "mandibula", "mandibula_r78", CubeListBuilder.create().texOffs(120, 61).addBox(-5.5F, 0.0F, -5.5F, 11.0F, 1.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(20.75F, 0.9444F, -4.0F, -2.942F, 0.0F, 2.7034F));
		osso(p, "mandibula", "mandibula_r79", CubeListBuilder.create().texOffs(164, 61).addBox(-5.5F, 0.0F, -5.5F, 11.0F, 1.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-19.25F, -1.3556F, -13.5F, -2.7757F, 0.0F, -2.6739F));
		osso(p, "mandibula", "mandibula_r80", CubeListBuilder.create().texOffs(696, 98).addBox(-5.0F, 0.0F, -5.0F, 10.0F, 1.0F, 10.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-11.55F, 1.7556F, -13.5F, -2.8275F, 0.0F, -2.8474F));
		osso(p, "mandibula", "mandibula_r81", CubeListBuilder.create().texOffs(852, 98).addBox(-4.5F, 0.0F, -5.0F, 9.0F, 1.0F, 10.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-3.85F, 3.3111F, -13.5F, -2.8566F, 0.0F, -3.0409F));
		osso(p, "mandibula", "mandibula_r82", CubeListBuilder.create().texOffs(890, 98).addBox(-4.5F, 0.0F, -5.0F, 9.0F, 1.0F, 10.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(3.85F, 3.3111F, -13.5F, -2.8566F, 0.0F, 3.0409F));
		osso(p, "mandibula", "mandibula_r83", CubeListBuilder.create().texOffs(736, 98).addBox(-5.0F, 0.0F, -5.0F, 10.0F, 1.0F, 10.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(11.55F, 1.7556F, -13.5F, -2.8275F, 0.0F, 2.8474F));
		osso(p, "mandibula", "mandibula_r84", CubeListBuilder.create().texOffs(208, 61).addBox(-5.5F, 0.0F, -5.5F, 11.0F, 1.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(19.25F, -1.3556F, -13.5F, -2.7757F, 0.0F, 2.6739F));
		osso(p, "mandibula", "mandibula_r85", CubeListBuilder.create().texOffs(92, 98).addBox(-6.0F, 0.0F, -5.0F, 12.0F, 1.0F, 10.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-15.6667F, -3.9556F, -21.75F, -2.5847F, 0.0F, -2.5862F));
		osso(p, "mandibula", "mandibula_r86", CubeListBuilder.create().texOffs(938, 120).addBox(-5.0F, 0.0F, -4.5F, 10.0F, 1.0F, 9.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-9.4F, -0.8444F, -21.75F, -2.7145F, 0.0F, -2.7852F));
		osso(p, "mandibula", "mandibula_r87", CubeListBuilder.create().texOffs(300, 130).addBox(-4.5F, 0.0F, -4.5F, 9.0F, 1.0F, 9.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-3.1333F, 0.7111F, -21.75F, -2.7966F, 0.0F, -3.0181F));
		osso(p, "mandibula", "mandibula_r88", CubeListBuilder.create().texOffs(336, 130).addBox(-4.5F, 0.0F, -4.5F, 9.0F, 1.0F, 9.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(3.1333F, 0.7111F, -21.75F, -2.7966F, 0.0F, 3.0181F));
		osso(p, "mandibula", "mandibula_r89", CubeListBuilder.create().texOffs(976, 120).addBox(-5.0F, 0.0F, -4.5F, 10.0F, 1.0F, 9.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(9.4F, -0.8444F, -21.75F, -2.7145F, 0.0F, 2.7852F));
		osso(p, "mandibula", "mandibula_r90", CubeListBuilder.create().texOffs(136, 98).addBox(-6.0F, 0.0F, -5.0F, 12.0F, 1.0F, 10.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(15.6667F, -3.9556F, -21.75F, -2.5847F, 0.0F, 2.5862F));
		osso(p, "mandibula", "mandibula_r91", CubeListBuilder.create().texOffs(896, 140).addBox(-5.0F, 0.0F, -4.0F, 10.0F, 1.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-10.6667F, -6.3257F, -28.0F, -2.3506F, 0.0F, -2.4478F));
		osso(p, "mandibula", "mandibula_r92", CubeListBuilder.create().texOffs(576, 168).addBox(-4.0F, 0.0F, -3.5F, 8.0F, 1.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-6.4F, -3.4868F, -28.0F, -2.4878F, 0.0F, -2.6787F));
		osso(p, "mandibula", "mandibula_r93", CubeListBuilder.create().texOffs(636, 168).addBox(-3.5F, 0.0F, -3.5F, 7.0F, 1.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.1333F, -2.0674F, -28.0F, -2.5878F, 0.0F, -2.9768F));
		osso(p, "mandibula", "mandibula_r94", CubeListBuilder.create().texOffs(664, 168).addBox(-3.5F, 0.0F, -3.5F, 7.0F, 1.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.1333F, -2.0674F, -28.0F, -2.5878F, 0.0F, 2.9768F));
		osso(p, "mandibula", "mandibula_r95", CubeListBuilder.create().texOffs(606, 168).addBox(-4.0F, 0.0F, -3.5F, 8.0F, 1.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(6.4F, -3.4868F, -28.0F, -2.4878F, 0.0F, 2.6787F));
		osso(p, "mandibula", "mandibula_r96", CubeListBuilder.create().texOffs(932, 140).addBox(-5.0F, 0.0F, -4.0F, 10.0F, 1.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(10.6667F, -6.3257F, -28.0F, -2.3506F, 0.0F, 2.4478F));
		osso(p, "mandibula", "mandibula_r97", CubeListBuilder.create().texOffs(418, 191).addBox(-3.5F, 0.0F, -3.0F, 7.0F, 1.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-5.8333F, -8.2014F, -31.95F, -2.1641F, 0.0F, -2.3027F));
		osso(p, "mandibula", "mandibula_r98", CubeListBuilder.create().texOffs(92, 198).addBox(-2.5F, 0.0F, -3.0F, 5.0F, 1.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-3.5F, -6.1236F, -31.95F, -2.2493F, 0.0F, -2.5528F));
		osso(p, "mandibula", "mandibula_r99", CubeListBuilder.create().texOffs(1006, 205).addBox(-2.0F, 0.0F, -2.5F, 4.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.1667F, -5.0847F, -31.95F, -2.3082F, 0.0F, -2.9225F));
		osso(p, "mandibula", "mandibula_r100", CubeListBuilder.create().texOffs(880, 211).addBox(-2.0F, 0.0F, -2.5F, 4.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.1667F, -5.0847F, -31.95F, -2.3082F, 0.0F, 2.9225F));
		osso(p, "mandibula", "mandibula_r101", CubeListBuilder.create().texOffs(114, 198).addBox(-2.5F, 0.0F, -3.0F, 5.0F, 1.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(3.5F, -6.1236F, -31.95F, -2.2493F, 0.0F, 2.5528F));
		osso(p, "mandibula", "mandibula_r102", CubeListBuilder.create().texOffs(444, 191).addBox(-3.5F, 0.0F, -3.0F, 7.0F, 1.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(5.8333F, -8.2014F, -31.95F, -2.1641F, 0.0F, 2.3027F));
	}

	private static void parte11(Map<String, PartDefinition> p) {
		osso(p, "mandibula", "mandibula_r103", CubeListBuilder.create().texOffs(598, 223).addBox(-2.0F, 0.0F, -2.0F, 4.0F, 1.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.125F, -9.4285F, -33.9F, -1.8821F, 0.0F, -2.0743F));
		osso(p, "mandibula", "mandibula_r104", CubeListBuilder.create().texOffs(576, 228).addBox(-1.5F, 0.0F, -2.0F, 3.0F, 1.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.275F, -8.194F, -33.9F, -1.9638F, 0.0F, -2.3135F));
		osso(p, "mandibula", "mandibula_r105", CubeListBuilder.create().texOffs(222, 233).addBox(-1.0F, 0.0F, -1.5F, 2.0F, 1.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.425F, -7.5768F, -33.9F, -2.034F, 0.0F, -2.7933F));
		osso(p, "mandibula", "mandibula_r106", CubeListBuilder.create().texOffs(232, 233).addBox(-1.0F, 0.0F, -1.5F, 2.0F, 1.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.425F, -7.5768F, -33.9F, -2.034F, 0.0F, 2.7933F));
		osso(p, "mandibula", "mandibula_r107", CubeListBuilder.create().texOffs(590, 228).addBox(-1.5F, 0.0F, -2.0F, 3.0F, 1.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.275F, -8.194F, -33.9F, -1.9638F, 0.0F, 2.3135F));
		osso(p, "mandibula", "mandibula_r108", CubeListBuilder.create().texOffs(614, 223).addBox(-2.0F, 0.0F, -2.0F, 4.0F, 1.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.125F, -9.4285F, -33.9F, -1.8821F, 0.0F, 2.0743F));
		osso(p, "mandibula", "mandibula_r109",
				CubeListBuilder.create().texOffs(360, 140).addBox(-1.5F, -7.8F, -0.5F, 3.0F, 9.0F, 1.0F, new CubeDeformation(0.0F)).texOffs(998, 0).addBox(-0.5F, -7.8F, -2.0F, 1.0F, 9.0F, 4.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-22.8197F, -2.5029F, -10.7408F, -0.0728F, -1.8919F, 0.0905F));
		osso(p, "mandibula", "mandibula_r110",
				CubeListBuilder.create().texOffs(638, 159).addBox(-1.5F, -6.8F, -0.5F, 3.0F, 8.0F, 1.0F, new CubeDeformation(0.0F)).texOffs(766, 86).addBox(-0.5F, -6.8F, -2.0F, 1.0F, 8.0F, 4.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-21.555F, -3.599F, -14.535F, -0.0598F, -1.8919F, 0.0172F));
		osso(p, "mandibula", "mandibula_r111",
				CubeListBuilder.create().texOffs(360, 140).addBox(-1.5F, -7.8F, -0.5F, 3.0F, 9.0F, 1.0F, new CubeDeformation(0.0F)).texOffs(998, 0).addBox(-0.5F, -7.8F, -2.0F, 1.0F, 9.0F, 4.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-19.7836F, -4.8862F, -18.8255F, 0.1321F, -2.2113F, 0.1422F));
		osso(p, "mandibula", "mandibula_r112",
				CubeListBuilder.create().texOffs(360, 140).addBox(-1.5F, -7.8F, -0.5F, 3.0F, 9.0F, 1.0F, new CubeDeformation(0.0F)).texOffs(998, 0).addBox(-0.5F, -7.8F, -2.0F, 1.0F, 9.0F, 4.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-16.3469F, -6.4818F, -23.4282F, 0.1232F, -2.2113F, 0.0243F));
		osso(p, "mandibula", "mandibula_r113",
				CubeListBuilder.create().texOffs(166, 109).addBox(-1.5F, -8.8F, -0.5F, 3.0F, 10.0F, 1.0F, new CubeDeformation(0.0F)).texOffs(968, 0).addBox(-0.5F, -8.8F, -2.0F, 1.0F, 10.0F, 4.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-12.8557F, -7.7468F, -27.019F, -0.0155F, -2.4784F, -0.1117F));
		osso(p, "mandibula", "mandibula_r114",
				CubeListBuilder.create().texOffs(806, 86).addBox(-1.5F, -9.8F, -0.5F, 3.0F, 11.0F, 1.0F, new CubeDeformation(0.0F)).texOffs(932, 0).addBox(-0.5F, -9.8F, -2.0F, 1.0F, 11.0F, 4.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-9.4695F, -8.6992F, -29.6644F, 0.0782F, -2.4784F, -0.0319F));
		osso(p, "mandibula", "mandibula_r115",
				CubeListBuilder.create().texOffs(112, 0).addBox(-1.5F, -18.8F, -0.5F, 3.0F, 20.0F, 1.0F, new CubeDeformation(0.0F)).texOffs(102, 0).addBox(-0.5F, -18.8F, -2.0F, 1.0F, 20.0F, 4.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-5.447F, -9.5679F, -31.4654F, -0.0831F, -2.8257F, -0.157F));
		osso(p, "mandibula", "mandibula_r116",
				CubeListBuilder.create().texOffs(806, 86).addBox(-1.5F, -9.8F, -0.5F, 3.0F, 11.0F, 1.0F, new CubeDeformation(0.0F)).texOffs(932, 0).addBox(-0.5F, -9.8F, -2.0F, 1.0F, 11.0F, 4.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-1.3619F, -10.1987F, -32.6968F, 0.0867F, -2.878F, -0.0704F));
		osso(p, "mandibula", "mandibula_r117",
				CubeListBuilder.create().texOffs(166, 109).addBox(-1.5F, -8.8F, -0.5F, 3.0F, 10.0F, 1.0F, new CubeDeformation(0.0F)).texOffs(968, 0).addBox(-0.5F, -8.8F, -2.0F, 1.0F, 10.0F, 4.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(1.665F, -10.1659F, -32.6149F, -0.0561F, 2.878F, 0.0642F));
		osso(p, "mandibula", "mandibula_r118",
				CubeListBuilder.create().texOffs(638, 159).addBox(-1.5F, -6.8F, -0.5F, 3.0F, 8.0F, 1.0F, new CubeDeformation(0.0F)).texOffs(766, 86).addBox(-0.5F, -6.8F, -2.0F, 1.0F, 8.0F, 4.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(4.8031F, -9.6917F, -31.6759F, 0.0469F, 2.8257F, 0.0619F));
		osso(p, "mandibula", "mandibula_r119",
				CubeListBuilder.create().texOffs(950, 0).addBox(-1.5F, -12.8F, -0.5F, 3.0F, 14.0F, 1.0F, new CubeDeformation(0.0F)).texOffs(130, 0).addBox(-0.5F, -12.8F, -2.0F, 1.0F, 14.0F, 4.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(10.4794F, -8.4152F, -28.8754F, -0.1415F, 2.4784F, 0.0254F));
		osso(p, "mandibula", "mandibula_r120",
				CubeListBuilder.create().texOffs(1008, 0).addBox(-1.5F, -10.8F, -0.5F, 3.0F, 12.0F, 1.0F, new CubeDeformation(0.0F)).texOffs(140, 0).addBox(-0.5F, -10.8F, -2.0F, 1.0F, 12.0F, 4.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(14.0043F, -7.4238F, -26.1217F, 0.1155F, 2.4784F, 0.0716F));
		osso(p, "mandibula", "mandibula_r121",
				CubeListBuilder.create().texOffs(166, 109).addBox(-1.5F, -8.8F, -0.5F, 3.0F, 10.0F, 1.0F, new CubeDeformation(0.0F)).texOffs(968, 0).addBox(-0.5F, -8.8F, -2.0F, 1.0F, 10.0F, 4.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(16.3441F, -6.4831F, -23.4319F, 0.0281F, 2.2113F, -0.0821F));
		osso(p, "mandibula", "mandibula_r122",
				CubeListBuilder.create().texOffs(360, 140).addBox(-1.5F, -7.8F, -0.5F, 3.0F, 9.0F, 1.0F, new CubeDeformation(0.0F)).texOffs(998, 0).addBox(-0.5F, -7.8F, -2.0F, 1.0F, 9.0F, 4.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(18.6907F, -5.3936F, -20.2893F, 0.0737F, 2.2113F, 0.1157F));
		osso(p, "mandibula", "mandibula_r123",
				CubeListBuilder.create().texOffs(806, 86).addBox(-1.5F, -9.8F, -0.5F, 3.0F, 11.0F, 1.0F, new CubeDeformation(0.0F)).texOffs(932, 0).addBox(-0.5F, -9.8F, -2.0F, 1.0F, 11.0F, 4.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(21.1967F, -3.9095F, -15.6098F, 0.0676F, 1.8919F, 0.1455F));
		osso(p, "mandibula", "mandibula_r124",
				CubeListBuilder.create().texOffs(492, 176).addBox(-1.5F, -5.8F, -0.5F, 3.0F, 7.0F, 1.0F, new CubeDeformation(0.0F)).texOffs(118, 109).addBox(-0.5F, -5.8F, -2.0F, 1.0F, 7.0F, 4.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(22.4959F, -2.7836F, -11.7124F, -0.0415F, 1.8919F, 0.1019F));
		osso(p, "pescador", "corpo1", CubeListBuilder.create(), PartPose.offset(0.0F, 0.0F, -4.0F));
		osso(p, "corpo1", "corpo1_r1", CubeListBuilder.create().texOffs(702, 109).addBox(-6.0F, 0.0F, -4.5F, 12.0F, 1.0F, 9.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-9.6109F, -27.4586F, -6.0F, 0.0865F, 0.0F, -0.4558F));
		osso(p, "corpo1", "corpo1_r2", CubeListBuilder.create().texOffs(744, 109).addBox(-6.0F, 0.0F, -4.5F, 12.0F, 1.0F, 9.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-17.7586F, -21.0159F, -6.0F, 0.1137F, 0.0F, -0.8692F));
		osso(p, "corpo1", "corpo1_r3", CubeListBuilder.create().texOffs(174, 109).addBox(-6.5F, 0.0F, -4.5F, 13.0F, 1.0F, 9.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-23.2027F, -11.3737F, -6.0F, 0.1382F, 0.0F, -1.2341F));
		osso(p, "corpo1", "corpo1_r4", CubeListBuilder.create().texOffs(218, 109).addBox(-6.5F, 0.0F, -4.5F, 13.0F, 1.0F, 9.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-25.1144F, 0.0F, -6.0F, 0.1476F, 0.0F, -1.5708F));
		osso(p, "corpo1", "corpo1_r5", CubeListBuilder.create().texOffs(262, 109).addBox(-6.5F, 0.0F, -4.5F, 13.0F, 1.0F, 9.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-23.2027F, 11.3737F, -6.0F, 0.1382F, 0.0F, -1.9075F));
		osso(p, "corpo1", "corpo1_r6", CubeListBuilder.create().texOffs(786, 109).addBox(-6.0F, 0.0F, -4.5F, 12.0F, 1.0F, 9.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-17.7586F, 21.0159F, -6.0F, 0.1137F, 0.0F, -2.2724F));
		osso(p, "corpo1", "corpo1_r7", CubeListBuilder.create().texOffs(828, 109).addBox(-6.0F, 0.0F, -4.5F, 12.0F, 1.0F, 9.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-9.6109F, 27.4586F, -6.0F, 0.0865F, 0.0F, -2.6858F));
		osso(p, "corpo1", "corpo1_r8", CubeListBuilder.create().texOffs(378, 120).addBox(-5.5F, 0.0F, -4.5F, 11.0F, 1.0F, 9.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 29.7209F, -6.0F, 0.0742F, 0.0F, 3.1416F));
		osso(p, "corpo1", "corpo1_r9", CubeListBuilder.create().texOffs(870, 109).addBox(-6.0F, 0.0F, -4.5F, 12.0F, 1.0F, 9.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(9.6109F, 27.4586F, -6.0F, 0.0865F, 0.0F, 2.6858F));
		osso(p, "corpo1", "corpo1_r10", CubeListBuilder.create().texOffs(912, 109).addBox(-6.0F, 0.0F, -4.5F, 12.0F, 1.0F, 9.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(17.7586F, 21.0159F, -6.0F, 0.1137F, 0.0F, 2.2724F));
		osso(p, "corpo1", "corpo1_r11", CubeListBuilder.create().texOffs(306, 109).addBox(-6.5F, 0.0F, -4.5F, 13.0F, 1.0F, 9.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(23.2027F, 11.3737F, -6.0F, 0.1382F, 0.0F, 1.9075F));
		osso(p, "corpo1", "corpo1_r12", CubeListBuilder.create().texOffs(350, 109).addBox(-6.5F, 0.0F, -4.5F, 13.0F, 1.0F, 9.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(25.1144F, 0.0F, -6.0F, 0.1476F, 0.0F, 1.5708F));
		osso(p, "corpo1", "corpo1_r13", CubeListBuilder.create().texOffs(394, 109).addBox(-6.5F, 0.0F, -4.5F, 13.0F, 1.0F, 9.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(23.2027F, -11.3737F, -6.0F, 0.1382F, 0.0F, 1.2341F));
		osso(p, "corpo1", "corpo1_r14", CubeListBuilder.create().texOffs(954, 109).addBox(-6.0F, 0.0F, -4.5F, 12.0F, 1.0F, 9.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(17.7586F, -21.0159F, -6.0F, 0.1137F, 0.0F, 0.8692F));
		osso(p, "corpo1", "corpo1_r15", CubeListBuilder.create().texOffs(0, 120).addBox(-6.0F, 0.0F, -4.5F, 12.0F, 1.0F, 9.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(9.6109F, -27.4586F, -6.0F, 0.0865F, 0.0F, 0.4558F));
		osso(p, "corpo1", "corpo1_r16", CubeListBuilder.create().texOffs(418, 120).addBox(-5.5F, 0.0F, -4.5F, 11.0F, 1.0F, 9.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -29.7209F, -6.0F, 0.0742F, 0.0F, 0.0F));
		osso(p, "corpo1", "corpo1_r17", CubeListBuilder.create().texOffs(42, 120).addBox(-6.0F, 0.0F, -4.5F, 12.0F, 1.0F, 9.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-9.9411F, -27.8029F, 2.0F, 0.0268F, 0.0F, -0.4474F));
	}

	private static void parte12(Map<String, PartDefinition> p) {
		osso(p, "corpo1", "corpo1_r18", CubeListBuilder.create().texOffs(84, 120).addBox(-6.0F, 0.0F, -4.5F, 12.0F, 1.0F, 9.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-18.3688F, -21.2794F, 2.0F, 0.0446F, 0.0F, -0.8587F));
		osso(p, "corpo1", "corpo1_r19", CubeListBuilder.create().texOffs(438, 109).addBox(-6.5F, 0.0F, -4.5F, 13.0F, 1.0F, 9.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-24.0F, -11.5163F, 2.0F, 0.0607F, 0.0F, -1.2274F));
		osso(p, "corpo1", "corpo1_r20", CubeListBuilder.create().texOffs(482, 109).addBox(-6.5F, 0.0F, -4.5F, 13.0F, 1.0F, 9.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-25.9775F, 0.0F, 2.0F, 0.067F, 0.0F, -1.5708F));
		osso(p, "corpo1", "corpo1_r21", CubeListBuilder.create().texOffs(526, 109).addBox(-6.5F, 0.0F, -4.5F, 13.0F, 1.0F, 9.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-24.0F, 11.5163F, 2.0F, 0.0607F, 0.0F, -1.9142F));
		osso(p, "corpo1", "corpo1_r22", CubeListBuilder.create().texOffs(126, 120).addBox(-6.0F, 0.0F, -4.5F, 12.0F, 1.0F, 9.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-18.3688F, 21.2794F, 2.0F, 0.0446F, 0.0F, -2.2829F));
		osso(p, "corpo1", "corpo1_r23", CubeListBuilder.create().texOffs(168, 120).addBox(-6.0F, 0.0F, -4.5F, 12.0F, 1.0F, 9.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-9.9411F, 27.8029F, 2.0F, 0.0268F, 0.0F, -2.6942F));
		osso(p, "corpo1", "corpo1_r24", CubeListBuilder.create().texOffs(458, 120).addBox(-5.5F, 0.0F, -4.5F, 11.0F, 1.0F, 9.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 30.0936F, 2.0F, 0.0188F, 0.0F, 3.1416F));
		osso(p, "corpo1", "corpo1_r25", CubeListBuilder.create().texOffs(210, 120).addBox(-6.0F, 0.0F, -4.5F, 12.0F, 1.0F, 9.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(9.9411F, 27.8029F, 2.0F, 0.0268F, 0.0F, 2.6942F));
		osso(p, "corpo1", "corpo1_r26", CubeListBuilder.create().texOffs(252, 120).addBox(-6.0F, 0.0F, -4.5F, 12.0F, 1.0F, 9.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(18.3688F, 21.2794F, 2.0F, 0.0446F, 0.0F, 2.2829F));
		osso(p, "corpo1", "corpo1_r27", CubeListBuilder.create().texOffs(570, 109).addBox(-6.5F, 0.0F, -4.5F, 13.0F, 1.0F, 9.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(24.0F, 11.5163F, 2.0F, 0.0607F, 0.0F, 1.9142F));
		osso(p, "corpo1", "corpo1_r28", CubeListBuilder.create().texOffs(614, 109).addBox(-6.5F, 0.0F, -4.5F, 13.0F, 1.0F, 9.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(25.9775F, 0.0F, 2.0F, 0.067F, 0.0F, 1.5708F));
		osso(p, "corpo1", "corpo1_r29", CubeListBuilder.create().texOffs(658, 109).addBox(-6.5F, 0.0F, -4.5F, 13.0F, 1.0F, 9.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(24.0F, -11.5163F, 2.0F, 0.0607F, 0.0F, 1.2274F));
		osso(p, "corpo1", "corpo1_r30", CubeListBuilder.create().texOffs(294, 120).addBox(-6.0F, 0.0F, -4.5F, 12.0F, 1.0F, 9.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(18.3688F, -21.2794F, 2.0F, 0.0446F, 0.0F, 0.8587F));
		osso(p, "corpo1", "corpo1_r31", CubeListBuilder.create().texOffs(336, 120).addBox(-6.0F, 0.0F, -4.5F, 12.0F, 1.0F, 9.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(9.9411F, -27.8029F, 2.0F, 0.0268F, 0.0F, 0.4474F));
		osso(p, "corpo1", "corpo1_r32", CubeListBuilder.create().texOffs(498, 120).addBox(-5.5F, 0.0F, -4.5F, 11.0F, 1.0F, 9.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -30.0936F, 2.0F, 0.0188F, 0.0F, 0.0F));
		osso(p, "corpo1", "corpo1_r33", CubeListBuilder.create().texOffs(180, 98).addBox(-6.0F, 0.0F, -5.0F, 12.0F, 1.0F, 10.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-9.323F, -26.1323F, 10.0F, -0.4395F, 0.0F, -0.4483F));
		osso(p, "corpo1", "corpo1_r34", CubeListBuilder.create().texOffs(224, 98).addBox(-6.0F, 0.0F, -5.0F, 12.0F, 1.0F, 10.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-17.2267F, -20.0008F, 10.0F, -0.439F, 0.0F, -0.8598F));
		osso(p, "corpo1", "corpo1_r35", CubeListBuilder.create().texOffs(814, 86).addBox(-6.5F, 0.0F, -5.0F, 13.0F, 1.0F, 10.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-22.5078F, -10.8243F, 10.0F, -0.4396F, 0.0F, -1.2281F));
		osso(p, "corpo1", "corpo1_r36", CubeListBuilder.create().texOffs(860, 86).addBox(-6.5F, 0.0F, -5.0F, 13.0F, 1.0F, 10.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-24.3622F, 0.0F, 10.0F, -0.4401F, 0.0F, -1.5708F));
		osso(p, "corpo1", "corpo1_r37", CubeListBuilder.create().texOffs(906, 86).addBox(-6.5F, 0.0F, -5.0F, 13.0F, 1.0F, 10.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-22.5078F, 10.8243F, 10.0F, -0.4396F, 0.0F, -1.9135F));
		osso(p, "corpo1", "corpo1_r38", CubeListBuilder.create().texOffs(268, 98).addBox(-6.0F, 0.0F, -5.0F, 12.0F, 1.0F, 10.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-17.2267F, 20.0008F, 10.0F, -0.439F, 0.0F, -2.2818F));
		osso(p, "corpo1", "corpo1_r39", CubeListBuilder.create().texOffs(312, 98).addBox(-6.0F, 0.0F, -5.0F, 12.0F, 1.0F, 10.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-9.323F, 26.1323F, 10.0F, -0.4395F, 0.0F, -2.6933F));
		osso(p, "corpo1", "corpo1_r40", CubeListBuilder.create().texOffs(532, 98).addBox(-5.5F, 0.0F, -5.0F, 11.0F, 1.0F, 10.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 28.2854F, 10.0F, -0.4401F, 0.0F, 3.1416F));
		osso(p, "corpo1", "corpo1_r41", CubeListBuilder.create().texOffs(356, 98).addBox(-6.0F, 0.0F, -5.0F, 12.0F, 1.0F, 10.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(9.323F, 26.1323F, 10.0F, -0.4395F, 0.0F, 2.6933F));
		osso(p, "corpo1", "corpo1_r42", CubeListBuilder.create().texOffs(400, 98).addBox(-6.0F, 0.0F, -5.0F, 12.0F, 1.0F, 10.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(17.2267F, 20.0008F, 10.0F, -0.439F, 0.0F, 2.2818F));
		osso(p, "corpo1", "corpo1_r43", CubeListBuilder.create().texOffs(952, 86).addBox(-6.5F, 0.0F, -5.0F, 13.0F, 1.0F, 10.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(22.5078F, 10.8243F, 10.0F, -0.4396F, 0.0F, 1.9135F));
		osso(p, "corpo1", "corpo1_r44", CubeListBuilder.create().texOffs(0, 98).addBox(-6.5F, 0.0F, -5.0F, 13.0F, 1.0F, 10.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(24.3622F, 0.0F, 10.0F, -0.4401F, 0.0F, 1.5708F));
		osso(p, "corpo1", "corpo1_r45", CubeListBuilder.create().texOffs(46, 98).addBox(-6.5F, 0.0F, -5.0F, 13.0F, 1.0F, 10.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(22.5078F, -10.8243F, 10.0F, -0.4396F, 0.0F, 1.2281F));
		osso(p, "corpo1", "corpo1_r46", CubeListBuilder.create().texOffs(444, 98).addBox(-6.0F, 0.0F, -5.0F, 12.0F, 1.0F, 10.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(17.2267F, -20.0008F, 10.0F, -0.439F, 0.0F, 0.8598F));
		osso(p, "corpo1", "corpo1_r47", CubeListBuilder.create().texOffs(488, 98).addBox(-6.0F, 0.0F, -5.0F, 12.0F, 1.0F, 10.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(9.323F, -26.1323F, 10.0F, -0.4395F, 0.0F, 0.4483F));
		osso(p, "corpo1", "corpo1_r48", CubeListBuilder.create().texOffs(574, 98).addBox(-5.5F, 0.0F, -5.0F, 11.0F, 1.0F, 10.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -28.2854F, 10.0F, -0.4401F, 0.0F, 0.0F));
		osso(p, "corpo1", "corpo1_r49", CubeListBuilder.create().texOffs(0, 130).addBox(-5.0F, 0.0F, -4.5F, 10.0F, 1.0F, 9.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-8.0544F, -23.0696F, 18.0F, -0.343F, 0.0F, -0.4568F));
		osso(p, "corpo1", "corpo1_r50", CubeListBuilder.create().texOffs(538, 120).addBox(-5.5F, 0.0F, -4.5F, 11.0F, 1.0F, 9.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-14.8826F, -17.6567F, 18.0F, -0.3425F, 0.0F, -0.8704F));
		osso(p, "corpo1", "corpo1_r51", CubeListBuilder.create().texOffs(578, 120).addBox(-5.5F, 0.0F, -4.5F, 11.0F, 1.0F, 9.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-19.4451F, -9.5557F, 18.0F, -0.3432F, 0.0F, -1.2349F));
		osso(p, "corpo1", "corpo1_r52", CubeListBuilder.create().texOffs(618, 120).addBox(-5.5F, 0.0F, -4.5F, 11.0F, 1.0F, 9.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-21.0472F, 0.0F, 18.0F, -0.3437F, 0.0F, -1.5708F));
		osso(p, "corpo1", "corpo1_r53", CubeListBuilder.create().texOffs(658, 120).addBox(-5.5F, 0.0F, -4.5F, 11.0F, 1.0F, 9.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-19.4451F, 9.5557F, 18.0F, -0.3432F, 0.0F, -1.9067F));
		osso(p, "corpo1", "corpo1_r54", CubeListBuilder.create().texOffs(698, 120).addBox(-5.5F, 0.0F, -4.5F, 11.0F, 1.0F, 9.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-14.8826F, 17.6567F, 18.0F, -0.3425F, 0.0F, -2.2711F));
		osso(p, "corpo1", "corpo1_r55", CubeListBuilder.create().texOffs(38, 130).addBox(-5.0F, 0.0F, -4.5F, 10.0F, 1.0F, 9.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-8.0544F, 23.0696F, 18.0F, -0.343F, 0.0F, -2.6848F));
		osso(p, "corpo1", "corpo1_r56", CubeListBuilder.create().texOffs(76, 130).addBox(-5.0F, 0.0F, -4.5F, 10.0F, 1.0F, 9.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 24.9703F, 18.0F, -0.3437F, 0.0F, 3.1416F));
		osso(p, "corpo1", "corpo1_r57", CubeListBuilder.create().texOffs(114, 130).addBox(-5.0F, 0.0F, -4.5F, 10.0F, 1.0F, 9.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(8.0544F, 23.0696F, 18.0F, -0.343F, 0.0F, 2.6848F));
	}

	private static void parte13(Map<String, PartDefinition> p) {
		osso(p, "corpo1", "corpo1_r58", CubeListBuilder.create().texOffs(738, 120).addBox(-5.5F, 0.0F, -4.5F, 11.0F, 1.0F, 9.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(14.8826F, 17.6567F, 18.0F, -0.3425F, 0.0F, 2.2711F));
		osso(p, "corpo1", "corpo1_r59", CubeListBuilder.create().texOffs(778, 120).addBox(-5.5F, 0.0F, -4.5F, 11.0F, 1.0F, 9.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(19.4451F, 9.5557F, 18.0F, -0.3432F, 0.0F, 1.9067F));
		osso(p, "corpo1", "corpo1_r60", CubeListBuilder.create().texOffs(818, 120).addBox(-5.5F, 0.0F, -4.5F, 11.0F, 1.0F, 9.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(21.0472F, 0.0F, 18.0F, -0.3437F, 0.0F, 1.5708F));
		osso(p, "corpo1", "corpo1_r61", CubeListBuilder.create().texOffs(858, 120).addBox(-5.5F, 0.0F, -4.5F, 11.0F, 1.0F, 9.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(19.4451F, -9.5557F, 18.0F, -0.3432F, 0.0F, 1.2349F));
		osso(p, "corpo1", "corpo1_r62", CubeListBuilder.create().texOffs(898, 120).addBox(-5.5F, 0.0F, -4.5F, 11.0F, 1.0F, 9.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(14.8826F, -17.6567F, 18.0F, -0.3425F, 0.0F, 0.8704F));
		osso(p, "corpo1", "corpo1_r63", CubeListBuilder.create().texOffs(152, 130).addBox(-5.0F, 0.0F, -4.5F, 10.0F, 1.0F, 9.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(8.0544F, -23.0696F, 18.0F, -0.343F, 0.0F, 0.4568F));
		osso(p, "corpo1", "corpo1_r64", CubeListBuilder.create().texOffs(190, 130).addBox(-5.0F, 0.0F, -4.5F, 10.0F, 1.0F, 9.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -24.9703F, 18.0F, -0.3437F, 0.0F, 0.0F));
		osso(p, "corpo1", "corpo1_r65", CubeListBuilder.create().texOffs(192, 228).addBox(-2.0F, 0.0F, -2.0F, 4.0F, 1.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-19.4567F, -13.3833F, 17.927F, -1.4448F, 0.7854F, 2.1139F));
		osso(p, "corpo1", "corpo1_r66", CubeListBuilder.create().texOffs(208, 228).addBox(-2.0F, 0.0F, -2.0F, 4.0F, 1.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-19.1316F, -13.9217F, 17.927F, -1.4448F, -0.7854F, 2.1139F));
		osso(p, "corpo1", "corpo1_r67", CubeListBuilder.create().texOffs(54, 217).addBox(-2.0F, 0.0F, -2.5F, 4.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-19.1316F, -13.9217F, 17.2981F, 1.0449F, -0.7854F, -1.0277F));
		osso(p, "corpo1", "corpo1_r68", CubeListBuilder.create().texOffs(72, 217).addBox(-2.0F, 0.0F, -2.5F, 4.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-19.4567F, -13.3833F, 17.2981F, 1.0449F, 0.7854F, -1.0277F));
		osso(p, "corpo1", "corpo1_r69", CubeListBuilder.create().texOffs(224, 228).addBox(-2.0F, 0.0F, -2.0F, 4.0F, 1.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-20.0215F, -20.2348F, -3.33F, -1.5206F, 0.7854F, 2.2955F));
		osso(p, "corpo1", "corpo1_r70", CubeListBuilder.create().texOffs(240, 228).addBox(-2.0F, 0.0F, -2.0F, 4.0F, 1.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-19.5419F, -20.7765F, -3.33F, -1.5206F, -0.7854F, 2.2955F));
		osso(p, "corpo1", "corpo1_r71", CubeListBuilder.create().texOffs(256, 228).addBox(-2.0F, 0.0F, -2.0F, 4.0F, 1.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-19.5419F, -20.7765F, -4.0535F, 0.9896F, -0.7854F, -0.8461F));
		osso(p, "corpo1", "corpo1_r72", CubeListBuilder.create().texOffs(272, 228).addBox(-2.0F, 0.0F, -2.0F, 4.0F, 1.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-20.0215F, -20.2348F, -4.0535F, 0.9896F, 0.7854F, -0.8461F));
		osso(p, "corpo1", "corpo1_r73", CubeListBuilder.create().texOffs(288, 228).addBox(-2.0F, 0.0F, -2.0F, 4.0F, 1.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-22.8467F, -14.8383F, 10.2619F, -1.5354F, 0.7854F, 2.098F));
		osso(p, "corpo1", "corpo1_r74", CubeListBuilder.create().texOffs(304, 228).addBox(-2.0F, 0.0F, -2.0F, 4.0F, 1.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-22.4868F, -15.4565F, 10.2619F, -1.5354F, -0.7854F, 2.098F));
		osso(p, "corpo1", "corpo1_r75", CubeListBuilder.create().texOffs(320, 228).addBox(-2.0F, 0.0F, -2.0F, 4.0F, 1.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-22.4868F, -15.4565F, 9.5466F, 0.9794F, -0.7854F, -1.0436F));
		osso(p, "corpo1", "corpo1_r76", CubeListBuilder.create().texOffs(336, 228).addBox(-2.0F, 0.0F, -2.0F, 4.0F, 1.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-22.8467F, -14.8383F, 9.5466F, 0.9794F, 0.7854F, -1.0436F));
		osso(p, "corpo1", "corpo1_r77", CubeListBuilder.create().texOffs(90, 217).addBox(-2.0F, 0.0F, -2.5F, 4.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(17.7512F, -24.578F, 7.1911F, -1.4441F, 0.7854F, -2.4412F));
		osso(p, "corpo1", "corpo1_r78", CubeListBuilder.create().texOffs(108, 217).addBox(-2.0F, 0.0F, -2.5F, 4.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(18.2959F, -24.1189F, 7.1911F, -1.4441F, -0.7854F, -2.4412F));
		osso(p, "corpo1", "corpo1_r79", CubeListBuilder.create().texOffs(126, 217).addBox(-2.0F, 0.0F, -2.5F, 4.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(18.2959F, -24.1189F, 6.4788F, 1.0454F, -0.7854F, 0.7004F));
		osso(p, "corpo1", "corpo1_r80", CubeListBuilder.create().texOffs(144, 217).addBox(-2.0F, 0.0F, -2.5F, 4.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(17.7512F, -24.578F, 6.4788F, 1.0454F, 0.7854F, 0.7004F));
		osso(p, "corpo1", "corpo1_r81", CubeListBuilder.create().texOffs(500, 211).addBox(-2.5F, 0.0F, -2.5F, 5.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.9208F, -31.8093F, 0.5822F, -1.5237F, 0.7854F, -3.017F));
		osso(p, "corpo1", "corpo1_r82", CubeListBuilder.create().texOffs(520, 211).addBox(-2.5F, 0.0F, -2.5F, 5.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(3.9918F, -31.6753F, 0.5822F, -1.5237F, -0.7854F, -3.017F));
		osso(p, "corpo1", "corpo1_r83", CubeListBuilder.create().texOffs(180, 198).addBox(-2.5F, 0.0F, -3.0F, 5.0F, 1.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(3.9918F, -31.6753F, -0.4972F, 0.9874F, -0.7854F, 0.1246F));
		osso(p, "corpo1", "corpo1_r84", CubeListBuilder.create().texOffs(202, 198).addBox(-2.5F, 0.0F, -3.0F, 5.0F, 1.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.9208F, -31.8093F, -0.4972F, 0.9874F, 0.7854F, 0.1246F));
		osso(p, "corpo1", "corpo1_r85", CubeListBuilder.create().texOffs(540, 211).addBox(-2.5F, 0.0F, -2.5F, 5.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(25.1377F, -8.5614F, 11.9547F, -1.5558F, 0.7854F, -1.841F));
		osso(p, "corpo1", "corpo1_r86", CubeListBuilder.create().texOffs(560, 211).addBox(-2.5F, 0.0F, -2.5F, 5.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(25.4277F, -7.5144F, 11.9547F, -1.5558F, -0.7854F, -1.841F));
		osso(p, "corpo1", "corpo1_r87", CubeListBuilder.create().texOffs(224, 198).addBox(-2.5F, 0.0F, -3.0F, 5.0F, 1.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(25.4277F, -7.5144F, 10.8683F, 0.9654F, -0.7854F, 1.3006F));
		osso(p, "corpo1", "corpo1_r88", CubeListBuilder.create().texOffs(246, 198).addBox(-2.5F, 0.0F, -3.0F, 5.0F, 1.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(25.1377F, -8.5614F, 10.8683F, 0.9654F, 0.7854F, 1.3006F));
		osso(p, "corpo1", "corpo1_r89", CubeListBuilder.create().texOffs(352, 228).addBox(-2.0F, 0.0F, -2.0F, 4.0F, 1.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-16.378F, 16.5608F, 19.2441F, -1.5173F, 0.7854F, 0.8764F));
		osso(p, "corpo1", "corpo1_r90", CubeListBuilder.create().texOffs(368, 228).addBox(-2.0F, 0.0F, -2.0F, 4.0F, 1.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-16.8109F, 16.0409F, 19.2441F, -1.5173F, -0.7854F, 0.8764F));
		osso(p, "corpo1", "corpo1_r91", CubeListBuilder.create().texOffs(384, 228).addBox(-2.0F, 0.0F, -2.0F, 4.0F, 1.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-16.8109F, 16.0409F, 18.5676F, 0.9919F, -0.7854F, -2.2652F));
		osso(p, "corpo1", "corpo1_r92", CubeListBuilder.create().texOffs(400, 228).addBox(-2.0F, 0.0F, -2.0F, 4.0F, 1.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-16.378F, 16.5608F, 18.5676F, 0.9919F, 0.7854F, -2.2652F));
		osso(p, "corpo1", "corpo1_r93", CubeListBuilder.create().texOffs(416, 228).addBox(-2.0F, 0.0F, -2.0F, 4.0F, 1.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-22.7922F, 15.2693F, 9.7839F, -1.6131F, 0.7854F, 1.0568F));
		osso(p, "corpo1", "corpo1_r94", CubeListBuilder.create().texOffs(432, 228).addBox(-2.0F, 0.0F, -2.0F, 4.0F, 1.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-23.2148F, 14.5207F, 9.7839F, -1.6131F, -0.7854F, 1.0568F));
		osso(p, "corpo1", "corpo1_r95", CubeListBuilder.create().texOffs(448, 228).addBox(-2.0F, 0.0F, -2.0F, 4.0F, 1.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-23.2148F, 14.5207F, 8.9242F, 0.9277F, -0.7854F, -2.0848F));
		osso(p, "corpo1", "corpo1_r96", CubeListBuilder.create().texOffs(464, 228).addBox(-2.0F, 0.0F, -2.0F, 4.0F, 1.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-22.7922F, 15.2693F, 8.9242F, 0.9277F, 0.7854F, -2.0848F));
		osso(p, "corpo1", "corpo1_r97", CubeListBuilder.create().texOffs(580, 211).addBox(-2.5F, 0.0F, -2.5F, 5.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(22.9294F, 17.284F, 8.7467F, -1.5845F, 0.7854F, -0.9691F));
	}

	private static void parte14(Map<String, PartDefinition> p) {
		osso(p, "corpo1", "corpo1_r98", CubeListBuilder.create().texOffs(600, 211).addBox(-2.5F, 0.0F, -2.5F, 5.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(22.3169F, 18.176F, 8.7467F, -1.5845F, -0.7854F, -0.9691F));
		osso(p, "corpo1", "corpo1_r99", CubeListBuilder.create().texOffs(620, 211).addBox(-2.5F, 0.0F, -2.5F, 5.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(22.3169F, 18.176F, 7.6646F, 0.9462F, -0.7854F, 2.1725F));
		osso(p, "corpo1", "corpo1_r100", CubeListBuilder.create().texOffs(640, 211).addBox(-2.5F, 0.0F, -2.5F, 5.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(22.9294F, 17.284F, 7.6646F, 0.9462F, 0.7854F, 2.1725F));
		osso(p, "corpo1", "corpo1_r101", CubeListBuilder.create().texOffs(660, 211).addBox(-2.5F, 0.0F, -2.5F, 5.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(23.3987F, 17.0791F, 8.7879F, -1.4881F, 0.7854F, -0.9859F));
		osso(p, "corpo1", "corpo1_r102", CubeListBuilder.create().texOffs(680, 211).addBox(-2.5F, 0.0F, -2.5F, 5.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(22.8863F, 17.8529F, 8.7879F, -1.4881F, -0.7854F, -0.9859F));
		osso(p, "corpo1", "corpo1_r103", CubeListBuilder.create().texOffs(268, 198).addBox(-2.5F, 0.0F, -3.0F, 5.0F, 1.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(22.8863F, 17.8529F, 7.8598F, 1.0127F, -0.7854F, 2.1557F));
		osso(p, "corpo1", "corpo1_r104", CubeListBuilder.create().texOffs(290, 198).addBox(-2.5F, 0.0F, -3.0F, 5.0F, 1.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(23.3987F, 17.0791F, 7.8598F, 1.0127F, 0.7854F, 2.1557F));
		osso(p, "corpo1", "corpo1_r105", CubeListBuilder.create().texOffs(162, 217).addBox(-2.0F, 0.0F, -2.5F, 4.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-7.377F, -24.8524F, 18.4484F, -1.4947F, 0.7854F, 2.824F));
		osso(p, "corpo1", "corpo1_r106", CubeListBuilder.create().texOffs(180, 217).addBox(-2.0F, 0.0F, -2.5F, 4.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-6.6212F, -25.1009F, 18.4484F, -1.4947F, -0.7854F, 2.824F));
		osso(p, "corpo1", "corpo1_r107", CubeListBuilder.create().texOffs(198, 217).addBox(-2.0F, 0.0F, -2.5F, 4.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-6.6212F, -25.1009F, 17.6529F, 1.008F, -0.7854F, -0.3176F));
		osso(p, "corpo1", "corpo1_r108", CubeListBuilder.create().texOffs(216, 217).addBox(-2.0F, 0.0F, -2.5F, 4.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-7.377F, -24.8524F, 17.6529F, 1.008F, 0.7854F, -0.3176F));
		osso(p, "corpo1", "corpo1_r109", CubeListBuilder.create().texOffs(480, 228).addBox(-2.0F, 0.0F, -2.0F, 4.0F, 1.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(8.7892F, -25.383F, 15.5322F, -1.5433F, 0.7854F, -2.7419F));
		osso(p, "corpo1", "corpo1_r110", CubeListBuilder.create().texOffs(496, 228).addBox(-2.0F, 0.0F, -2.0F, 4.0F, 1.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(9.5065F, -25.08F, 15.5322F, -1.5433F, -0.7854F, -2.7419F));
		osso(p, "corpo1", "corpo1_r111", CubeListBuilder.create().texOffs(234, 217).addBox(-2.0F, 0.0F, -2.5F, 4.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(9.5065F, -25.08F, 14.7536F, 0.9739F, -0.7854F, 0.3997F));
		osso(p, "corpo1", "corpo1_r112", CubeListBuilder.create().texOffs(252, 217).addBox(-2.0F, 0.0F, -2.5F, 4.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(8.7892F, -25.383F, 14.7536F, 0.9739F, 0.7854F, 0.3997F));
		osso(p, "corpo1", "corpo1_r113", CubeListBuilder.create().texOffs(270, 217).addBox(-2.0F, 0.0F, -2.5F, 4.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-26.8523F, 0.081F, 10.2486F, -1.4275F, 0.7854F, 1.5786F));
		osso(p, "corpo1", "corpo1_r114", CubeListBuilder.create().texOffs(288, 217).addBox(-2.0F, 0.0F, -2.5F, 4.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-26.8473F, -0.5616F, 10.2486F, -1.4275F, -0.7854F, 1.5786F));
		osso(p, "corpo1", "corpo1_r115", CubeListBuilder.create().texOffs(306, 217).addBox(-2.0F, 0.0F, -2.5F, 4.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-26.8473F, -0.5616F, 9.606F, 1.0581F, -0.7854F, -1.563F));
		osso(p, "corpo1", "corpo1_r116", CubeListBuilder.create().texOffs(324, 217).addBox(-2.0F, 0.0F, -2.5F, 4.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-26.8523F, 0.081F, 9.606F, 1.0581F, 0.7854F, -1.563F));
		osso(p, "corpo1", "corpo1_r117", CubeListBuilder.create().texOffs(700, 211).addBox(-2.5F, 0.0F, -2.5F, 5.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(19.9409F, -17.6933F, 13.8406F, -1.5022F, 0.7854F, -2.2095F));
		osso(p, "corpo1", "corpo1_r118", CubeListBuilder.create().texOffs(720, 211).addBox(-2.5F, 0.0F, -2.5F, 5.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(20.4897F, -16.9542F, 13.8406F, -1.5022F, -0.7854F, -2.2095F));
		osso(p, "corpo1", "corpo1_r119", CubeListBuilder.create().texOffs(312, 198).addBox(-2.5F, 0.0F, -3.0F, 5.0F, 1.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(20.4897F, -16.9542F, 12.92F, 1.0026F, -0.7854F, 0.9321F));
		osso(p, "corpo1", "corpo1_r120", CubeListBuilder.create().texOffs(334, 198).addBox(-2.5F, 0.0F, -3.0F, 5.0F, 1.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(19.9409F, -17.6933F, 12.92F, 1.0026F, 0.7854F, 0.9321F));
		osso(p, "corpo1", "corpo1_r121", CubeListBuilder.create().texOffs(512, 228).addBox(-2.0F, 0.0F, -2.0F, 4.0F, 1.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(25.5233F, 9.9839F, -0.4098F, -1.5456F, 0.7854F, -1.2327F));
		osso(p, "corpo1", "corpo1_r122", CubeListBuilder.create().texOffs(528, 228).addBox(-2.0F, 0.0F, -2.0F, 4.0F, 1.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(25.2811F, 10.6726F, -0.4098F, -1.5456F, -0.7854F, -1.2327F));
		osso(p, "corpo1", "corpo1_r123", CubeListBuilder.create().texOffs(544, 228).addBox(-2.0F, 0.0F, -2.0F, 4.0F, 1.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(25.2811F, 10.6726F, -1.1398F, 0.9723F, -0.7854F, 1.9089F));
		osso(p, "corpo1", "corpo1_r124", CubeListBuilder.create().texOffs(560, 228).addBox(-2.0F, 0.0F, -2.0F, 4.0F, 1.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(25.5233F, 9.9839F, -1.1398F, 0.9723F, 0.7854F, 1.9089F));
		osso(p, "corpo1", "corpo1_r125", CubeListBuilder.create().texOffs(740, 211).addBox(-2.5F, 0.0F, -2.5F, 5.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(15.7007F, -22.2851F, 14.2376F, -1.5513F, 0.7854F, -2.4384F));
		osso(p, "corpo1", "corpo1_r126", CubeListBuilder.create().texOffs(760, 211).addBox(-2.5F, 0.0F, -2.5F, 5.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(16.4942F, -21.6124F, 14.2376F, -1.5513F, -0.7854F, -2.4384F));
		osso(p, "corpo1", "corpo1_r127", CubeListBuilder.create().texOffs(356, 198).addBox(-2.5F, 0.0F, -3.0F, 5.0F, 1.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(16.4942F, -21.6124F, 13.1973F, 0.9684F, -0.7854F, 0.7032F));
		osso(p, "corpo1", "corpo1_r128", CubeListBuilder.create().texOffs(378, 198).addBox(-2.5F, 0.0F, -3.0F, 5.0F, 1.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(15.7007F, -22.2851F, 13.1973F, 0.9684F, 0.7854F, 0.7032F));
		osso(p, "corpo1", "peitoral_esq", CubeListBuilder.create(), PartPose.offsetAndRotation(-25.0F, 8.0F, 6.0F, 0.0F, 0.384F, -0.2443F));
		osso(p, "peitoral_esq", "peitoral_esq_r1", CubeListBuilder.create().texOffs(176, 176).addBox(-2.0F, 0.0F, -3.5F, 4.0F, 1.0F, 7.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-1.85F, -0.5377F, -0.4153F, 1.412F, -0.9985F, -1.5708F));
		osso(p, "peitoral_esq", "peitoral_esq_r2", CubeListBuilder.create().texOffs(692, 168).addBox(-3.5F, 0.0F, -3.5F, 7.0F, 1.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.85F, -1.2546F, 2.9235F, 1.497F, -1.4993F, -1.5708F));
		osso(p, "peitoral_esq", "peitoral_esq_r3", CubeListBuilder.create().texOffs(810, 159).addBox(-6.0F, 0.0F, -3.5F, 12.0F, 1.0F, 7.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-1.85F, -0.7456F, 10.4357F, -1.5789F, -1.4342F, 1.5708F));
		osso(p, "peitoral_esq", "peitoral_esq_r4", CubeListBuilder.create().texOffs(848, 159).addBox(-6.0F, 0.0F, -3.5F, 12.0F, 1.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.85F, 0.6882F, 10.4357F, -1.5741F, 1.423F, 1.5708F));
		osso(p, "peitoral_esq", "peitoral_esq_r5", CubeListBuilder.create().texOffs(720, 168).addBox(-3.5F, 0.0F, -3.5F, 7.0F, 1.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.85F, 1.2546F, 2.9235F, 1.497F, 1.4993F, -1.5708F));
		osso(p, "peitoral_esq", "peitoral_esq_r6", CubeListBuilder.create().texOffs(198, 176).addBox(-2.0F, 0.0F, -3.5F, 4.0F, 1.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.85F, 0.5377F, -0.4153F, 1.412F, 0.9985F, -1.5708F));
		osso(p, "peitoral_esq", "peitoral_esq_r7", CubeListBuilder.create().texOffs(220, 176).addBox(-2.0F, 0.0F, -3.5F, 4.0F, 1.0F, 7.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-7.55F, -0.3916F, 1.0089F, 1.4369F, -1.0944F, -1.5708F));
		osso(p, "peitoral_esq", "peitoral_esq_r8", CubeListBuilder.create().texOffs(748, 168).addBox(-3.5F, 0.0F, -3.5F, 7.0F, 1.0F, 7.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-7.55F, -0.9136F, 4.0443F, 1.4996F, -1.5135F, -1.5708F));
	}

	private static void parte15(Map<String, PartDefinition> p) {
		osso(p, "peitoral_esq", "peitoral_esq_r9", CubeListBuilder.create().texOffs(108, 168).addBox(-5.5F, 0.0F, -3.5F, 11.0F, 1.0F, 7.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-7.55F, -0.543F, 10.874F, -1.6114F, -1.4612F, 1.5708F));
		osso(p, "peitoral_esq", "peitoral_esq_r10", CubeListBuilder.create().texOffs(144, 168).addBox(-5.5F, 0.0F, -3.5F, 11.0F, 1.0F, 7.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-7.55F, 0.5012F, 10.874F, -1.6089F, 1.4521F, 1.5708F));
		osso(p, "peitoral_esq", "peitoral_esq_r11", CubeListBuilder.create().texOffs(776, 168).addBox(-3.5F, 0.0F, -3.5F, 7.0F, 1.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-7.55F, 0.9136F, 4.0443F, 1.4996F, 1.5135F, -1.5708F));
		osso(p, "peitoral_esq", "peitoral_esq_r12", CubeListBuilder.create().texOffs(242, 176).addBox(-2.0F, 0.0F, -3.5F, 4.0F, 1.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-7.55F, 0.3916F, 1.0089F, 1.4369F, 1.0944F, -1.5708F));
		osso(p, "peitoral_esq", "peitoral_esq_r13", CubeListBuilder.create().texOffs(828, 198).addBox(-1.5F, 0.0F, -3.0F, 3.0F, 1.0F, 6.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-12.775F, -0.2418F, 2.2072F, 1.4605F, -1.1772F, -1.5708F));
		osso(p, "peitoral_esq", "peitoral_esq_r14", CubeListBuilder.create().texOffs(400, 198).addBox(-2.5F, 0.0F, -3.0F, 5.0F, 1.0F, 6.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-12.775F, -0.5642F, 4.5359F, 1.498F, -1.5247F, -1.5708F));
		osso(p, "peitoral_esq", "peitoral_esq_r15", CubeListBuilder.create().texOffs(976, 184).addBox(-5.5F, 0.0F, -3.0F, 11.0F, 1.0F, 6.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-12.775F, -0.3353F, 9.7755F, -1.6506F, -1.4824F, 1.5708F));
		osso(p, "peitoral_esq", "peitoral_esq_r16", CubeListBuilder.create().texOffs(0, 191).addBox(-5.5F, 0.0F, -3.0F, 11.0F, 1.0F, 6.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-12.775F, 0.3095F, 9.7755F, -1.6503F, 1.4751F, 1.5708F));
		osso(p, "peitoral_esq", "peitoral_esq_r17", CubeListBuilder.create().texOffs(422, 198).addBox(-2.5F, 0.0F, -3.0F, 5.0F, 1.0F, 6.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-12.775F, 0.5642F, 4.5359F, 1.498F, 1.5247F, -1.5708F));
		osso(p, "peitoral_esq", "peitoral_esq_r18", CubeListBuilder.create().texOffs(846, 198).addBox(-1.5F, 0.0F, -3.0F, 3.0F, 1.0F, 6.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-12.775F, 0.2418F, 2.2072F, 1.4605F, 1.1772F, -1.5708F));
		osso(p, "peitoral_esq", "peitoral_esq_r19", CubeListBuilder.create().texOffs(664, 228).addBox(-1.0F, 0.0F, -2.0F, 2.0F, 1.0F, 4.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-16.575F, -0.1067F, 2.9181F, 1.4819F, -1.2218F, -1.5708F));
		osso(p, "peitoral_esq", "peitoral_esq_r20", CubeListBuilder.create().texOffs(494, 223).addBox(-2.5F, 0.0F, -2.0F, 5.0F, 1.0F, 4.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-16.575F, -0.2489F, 4.0906F, 1.484F, -1.5304F, -1.5708F));
		osso(p, "peitoral_esq", "peitoral_esq_r21", CubeListBuilder.create().texOffs(710, 217).addBox(-5.5F, 0.0F, -2.0F, 11.0F, 1.0F, 4.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-16.575F, -0.1479F, 6.7287F, -1.7401F, -1.4933F, 1.5708F));
		osso(p, "peitoral_esq", "peitoral_esq_r22", CubeListBuilder.create().texOffs(740, 217).addBox(-5.5F, 0.0F, -2.0F, 11.0F, 1.0F, 4.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-16.575F, 0.1365F, 6.7287F, -1.7445F, 1.4869F, 1.5708F));
		osso(p, "peitoral_esq", "peitoral_esq_r23", CubeListBuilder.create().texOffs(512, 223).addBox(-2.5F, 0.0F, -2.0F, 5.0F, 1.0F, 4.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-16.575F, 0.2489F, 4.0906F, 1.484F, 1.5304F, -1.5708F));
		osso(p, "peitoral_esq", "peitoral_esq_r24", CubeListBuilder.create().texOffs(676, 228).addBox(-1.0F, 0.0F, -2.0F, 2.0F, 1.0F, 4.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-16.575F, 0.1067F, 2.9181F, 1.4819F, 1.2218F, -1.5708F));
		osso(p, "corpo1", "peitoral_dir", CubeListBuilder.create(), PartPose.offsetAndRotation(25.0F, 8.0F, 6.0F, 0.0F, -0.384F, 0.2443F));
		osso(p, "peitoral_dir", "peitoral_dir_r1", CubeListBuilder.create().texOffs(264, 176).addBox(-2.0F, 0.0F, -3.5F, 4.0F, 1.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.85F, -0.5377F, -0.4153F, 1.412F, 0.9985F, 1.5708F));
		osso(p, "peitoral_dir", "peitoral_dir_r2", CubeListBuilder.create().texOffs(804, 168).addBox(-3.5F, 0.0F, -3.5F, 7.0F, 1.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.85F, -1.2546F, 2.9235F, 1.497F, 1.4993F, 1.5708F));
		osso(p, "peitoral_dir", "peitoral_dir_r3", CubeListBuilder.create().texOffs(886, 159).addBox(-6.0F, 0.0F, -3.5F, 12.0F, 1.0F, 7.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(1.85F, -0.7456F, 10.4357F, -1.5789F, 1.4342F, -1.5708F));
		osso(p, "peitoral_dir", "peitoral_dir_r4", CubeListBuilder.create().texOffs(924, 159).addBox(-6.0F, 0.0F, -3.5F, 12.0F, 1.0F, 7.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(1.85F, 0.6882F, 10.4357F, -1.5741F, -1.423F, -1.5708F));
		osso(p, "peitoral_dir", "peitoral_dir_r5", CubeListBuilder.create().texOffs(832, 168).addBox(-3.5F, 0.0F, -3.5F, 7.0F, 1.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.85F, 1.2546F, 2.9235F, 1.497F, -1.4993F, 1.5708F));
		osso(p, "peitoral_dir", "peitoral_dir_r6", CubeListBuilder.create().texOffs(286, 176).addBox(-2.0F, 0.0F, -3.5F, 4.0F, 1.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.85F, 0.5377F, -0.4153F, 1.412F, -0.9985F, 1.5708F));
		osso(p, "peitoral_dir", "peitoral_dir_r7", CubeListBuilder.create().texOffs(308, 176).addBox(-2.0F, 0.0F, -3.5F, 4.0F, 1.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(7.55F, -0.3916F, 1.0089F, 1.4369F, 1.0944F, 1.5708F));
		osso(p, "peitoral_dir", "peitoral_dir_r8", CubeListBuilder.create().texOffs(860, 168).addBox(-3.5F, 0.0F, -3.5F, 7.0F, 1.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(7.55F, -0.9136F, 4.0443F, 1.4996F, 1.5135F, 1.5708F));
		osso(p, "peitoral_dir", "peitoral_dir_r9", CubeListBuilder.create().texOffs(180, 168).addBox(-5.5F, 0.0F, -3.5F, 11.0F, 1.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(7.55F, -0.543F, 10.874F, -1.6114F, 1.4612F, -1.5708F));
		osso(p, "peitoral_dir", "peitoral_dir_r10", CubeListBuilder.create().texOffs(216, 168).addBox(-5.5F, 0.0F, -3.5F, 11.0F, 1.0F, 7.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(7.55F, 0.5012F, 10.874F, -1.6089F, -1.4521F, -1.5708F));
		osso(p, "peitoral_dir", "peitoral_dir_r11", CubeListBuilder.create().texOffs(888, 168).addBox(-3.5F, 0.0F, -3.5F, 7.0F, 1.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(7.55F, 0.9136F, 4.0443F, 1.4996F, -1.5135F, 1.5708F));
		osso(p, "peitoral_dir", "peitoral_dir_r12", CubeListBuilder.create().texOffs(330, 176).addBox(-2.0F, 0.0F, -3.5F, 4.0F, 1.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(7.55F, 0.3916F, 1.0089F, 1.4369F, -1.0944F, 1.5708F));
		osso(p, "peitoral_dir", "peitoral_dir_r13", CubeListBuilder.create().texOffs(864, 198).addBox(-1.5F, 0.0F, -3.0F, 3.0F, 1.0F, 6.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(12.775F, -0.2418F, 2.2072F, 1.4605F, 1.1772F, 1.5708F));
		osso(p, "peitoral_dir", "peitoral_dir_r14", CubeListBuilder.create().texOffs(444, 198).addBox(-2.5F, 0.0F, -3.0F, 5.0F, 1.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(12.775F, -0.5642F, 4.5359F, 1.498F, 1.5247F, 1.5708F));
		osso(p, "peitoral_dir", "peitoral_dir_r15", CubeListBuilder.create().texOffs(34, 191).addBox(-5.5F, 0.0F, -3.0F, 11.0F, 1.0F, 6.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(12.775F, -0.3353F, 9.7755F, -1.6506F, 1.4824F, -1.5708F));
		osso(p, "peitoral_dir", "peitoral_dir_r16", CubeListBuilder.create().texOffs(68, 191).addBox(-5.5F, 0.0F, -3.0F, 11.0F, 1.0F, 6.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(12.775F, 0.3095F, 9.7755F, -1.6503F, -1.4751F, -1.5708F));
		osso(p, "peitoral_dir", "peitoral_dir_r17", CubeListBuilder.create().texOffs(466, 198).addBox(-2.5F, 0.0F, -3.0F, 5.0F, 1.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(12.775F, 0.5642F, 4.5359F, 1.498F, -1.5247F, 1.5708F));
		osso(p, "peitoral_dir", "peitoral_dir_r18", CubeListBuilder.create().texOffs(882, 198).addBox(-1.5F, 0.0F, -3.0F, 3.0F, 1.0F, 6.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(12.775F, 0.2418F, 2.2072F, 1.4605F, -1.1772F, 1.5708F));
		osso(p, "peitoral_dir", "peitoral_dir_r19", CubeListBuilder.create().texOffs(688, 228).addBox(-1.0F, 0.0F, -2.0F, 2.0F, 1.0F, 4.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(16.575F, -0.1067F, 2.9181F, 1.4819F, 1.2218F, 1.5708F));
		osso(p, "peitoral_dir", "peitoral_dir_r20", CubeListBuilder.create().texOffs(530, 223).addBox(-2.5F, 0.0F, -2.0F, 5.0F, 1.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(16.575F, -0.2489F, 4.0906F, 1.484F, 1.5304F, 1.5708F));
		osso(p, "peitoral_dir", "peitoral_dir_r21", CubeListBuilder.create().texOffs(770, 217).addBox(-5.5F, 0.0F, -2.0F, 11.0F, 1.0F, 4.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(16.575F, -0.1479F, 6.7287F, -1.7401F, 1.4933F, -1.5708F));
		osso(p, "peitoral_dir", "peitoral_dir_r22", CubeListBuilder.create().texOffs(800, 217).addBox(-5.5F, 0.0F, -2.0F, 11.0F, 1.0F, 4.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(16.575F, 0.1365F, 6.7287F, -1.7445F, -1.4869F, -1.5708F));
		osso(p, "peitoral_dir", "peitoral_dir_r23", CubeListBuilder.create().texOffs(548, 223).addBox(-2.5F, 0.0F, -2.0F, 5.0F, 1.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(16.575F, 0.2489F, 4.0906F, 1.484F, -1.5304F, 1.5708F));
	}

	private static void parte16(Map<String, PartDefinition> p) {
		osso(p, "peitoral_dir", "peitoral_dir_r24", CubeListBuilder.create().texOffs(700, 228).addBox(-1.0F, 0.0F, -2.0F, 2.0F, 1.0F, 4.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(16.575F, 0.1067F, 2.9181F, 1.4819F, -1.2218F, 1.5708F));
		osso(p, "corpo1", "macho", CubeListBuilder.create(), PartPose.offsetAndRotation(-9.0F, 27.0F, 6.0F, 0.0F, 0.0F, 0.2793F));
		osso(p, "macho", "macho_r1", CubeListBuilder.create().texOffs(440, 205).addBox(-3.0F, 0.0F, -2.5F, 6.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.1917F, 2.0F, 2.3721F, -1.2662F, -1.216F, 0.0F));
		osso(p, "macho", "macho_r2", CubeListBuilder.create().texOffs(732, 198).addBox(-2.0F, 0.0F, -3.0F, 4.0F, 1.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.5413F, 2.0F, 4.0831F, -0.9929F, -0.2884F, 0.0F));
		osso(p, "macho", "macho_r3", CubeListBuilder.create().texOffs(780, 211).addBox(-2.5F, 0.0F, -2.5F, 5.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.5167F, 2.0F, 3.4725F, -1.1046F, 0.8034F, 0.0F));
		osso(p, "macho", "macho_r4", CubeListBuilder.create().texOffs(462, 205).addBox(-3.0F, 0.0F, -2.5F, 6.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.4326F, 2.0F, 1.0F, -1.5708F, 1.5708F, 0.0F));
		osso(p, "macho", "macho_r5", CubeListBuilder.create().texOffs(800, 211).addBox(-2.5F, 0.0F, -2.5F, 5.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.5167F, 2.0F, -1.4725F, 1.382F, 0.8034F, -3.1416F));
		osso(p, "macho", "macho_r6", CubeListBuilder.create().texOffs(342, 217).addBox(-2.0F, 0.0F, -2.5F, 4.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.5413F, 2.0F, -2.0831F, 1.2733F, -0.2884F, -3.1416F));
		osso(p, "macho", "macho_r7", CubeListBuilder.create().texOffs(484, 205).addBox(-3.0F, 0.0F, -2.5F, 6.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.1917F, 2.0F, -0.3721F, 1.5378F, -1.216F, -3.1416F));
		osso(p, "macho", "macho_r8", CubeListBuilder.create().texOffs(24, 198).addBox(-3.0F, 0.0F, -3.0F, 6.0F, 1.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.1105F, 6.5F, 4.5713F, -1.5472F, -1.216F, 0.0F));
		osso(p, "macho", "macho_r9", CubeListBuilder.create().texOffs(752, 198).addBox(-2.0F, 0.0F, -3.0F, 4.0F, 1.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.5213F, 6.5F, 6.2189F, -1.2839F, -0.2884F, 0.0F));
		osso(p, "macho", "macho_r10", CubeListBuilder.create().texOffs(488, 198).addBox(-2.5F, 0.0F, -3.0F, 5.0F, 1.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.4605F, 6.5F, 5.6309F, -1.392F, 0.8034F, 0.0F));
		osso(p, "macho", "macho_r11", CubeListBuilder.create().texOffs(886, 191).addBox(-3.5F, 0.0F, -3.0F, 7.0F, 1.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.3425F, 6.5F, 3.25F, 0.0F, 1.5708F, -3.1416F));
		osso(p, "macho", "macho_r12", CubeListBuilder.create().texOffs(998, 159).addBox(-3.0F, 0.0F, -3.5F, 6.0F, 1.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.4605F, 6.5F, 0.8691F, 1.0964F, 0.8034F, -3.1416F));
		osso(p, "macho", "macho_r13", CubeListBuilder.create().texOffs(352, 176).addBox(-2.0F, 0.0F, -3.5F, 4.0F, 1.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.5213F, 6.5F, 0.2811F, 0.9849F, -0.2884F, -3.1416F));
		osso(p, "macho", "macho_r14", CubeListBuilder.create().texOffs(912, 191).addBox(-3.5F, 0.0F, -3.0F, 7.0F, 1.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.1105F, 6.5F, 1.9287F, 1.2577F, -1.216F, -3.1416F));
		osso(p, "macho", "macho_r15", CubeListBuilder.create().texOffs(820, 211).addBox(-2.5F, 0.0F, -2.5F, 5.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.2176F, 11.0F, 6.2623F, -1.7241F, -1.216F, 0.0F));
		osso(p, "macho", "macho_r16", CubeListBuilder.create().texOffs(570, 217).addBox(-1.5F, 0.0F, -2.5F, 3.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.3007F, 11.0F, 7.2128F, -1.4947F, -0.2884F, 0.0F));
		osso(p, "macho", "macho_r17", CubeListBuilder.create().texOffs(360, 217).addBox(-2.0F, 0.0F, -2.5F, 4.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.8426F, 11.0F, 6.8736F, -1.5877F, 0.8034F, 0.0F));
		osso(p, "macho", "macho_r18", CubeListBuilder.create().texOffs(840, 211).addBox(-2.5F, 0.0F, -2.5F, 5.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.3515F, 11.0F, 5.5F, 0.0F, 1.5708F, -3.1416F));
		osso(p, "macho", "macho_r19", CubeListBuilder.create().texOffs(510, 198).addBox(-2.5F, 0.0F, -3.0F, 5.0F, 1.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.8426F, 11.0F, 4.1264F, 0.9526F, 0.8034F, -3.1416F));
		osso(p, "macho", "macho_r20", CubeListBuilder.create().texOffs(772, 198).addBox(-2.0F, 0.0F, -3.0F, 4.0F, 1.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.3007F, 11.0F, 3.7872F, 0.8478F, -0.2884F, -3.1416F));
		osso(p, "macho", "macho_r21", CubeListBuilder.create().texOffs(860, 211).addBox(-2.5F, 0.0F, -2.5F, 5.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.2176F, 11.0F, 4.7377F, 1.1056F, -1.216F, -3.1416F));
		osso(p, "macho", "macho_r22", CubeListBuilder.create().texOffs(748, 233).addBox(-1.0F, 0.0F, -1.0F, 2.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.3653F, 13.5F, 6.9787F, -2.0205F, -1.216F, 0.0F));
		osso(p, "macho", "macho_r23", CubeListBuilder.create().texOffs(756, 233).addBox(-1.0F, 0.0F, -1.0F, 2.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.0902F, 13.5F, 7.2639F, -1.8867F, -0.2884F, 0.0F));
		osso(p, "macho", "macho_r24", CubeListBuilder.create().texOffs(764, 233).addBox(-1.0F, 0.0F, -1.0F, 2.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.2528F, 13.5F, 7.1621F, -1.9347F, 0.8034F, 0.0F));
		osso(p, "macho", "macho_r25", CubeListBuilder.create().texOffs(772, 233).addBox(-1.0F, 0.0F, -1.0F, 2.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.4054F, 13.5F, 6.75F, 0.0F, 1.5708F, -3.1416F));
		osso(p, "macho", "macho_r26", CubeListBuilder.create().texOffs(780, 233).addBox(-1.0F, 0.0F, -1.0F, 2.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.2528F, 13.5F, 6.3379F, 0.7492F, 0.8034F, -3.1416F));
		osso(p, "macho", "macho_r27", CubeListBuilder.create().texOffs(242, 233).addBox(-1.0F, 0.0F, -1.5F, 2.0F, 1.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.0902F, 13.5F, 6.2361F, 0.6611F, -0.2884F, -3.1416F));
		osso(p, "macho", "macho_r28", CubeListBuilder.create().texOffs(788, 233).addBox(-1.0F, 0.0F, -1.0F, 2.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.3653F, 13.5F, 6.5213F, 0.878F, -1.216F, -3.1416F));
		osso(p, "corpo1", "corpo2", CubeListBuilder.create(), PartPose.offset(0.0F, 0.0F, 22.0F));
		osso(p, "corpo2", "corpo2_r1", CubeListBuilder.create().texOffs(350, 0).addBox(-5.0F, 0.0F, -7.0F, 10.0F, 1.0F, 14.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-6.6078F, -19.2102F, 3.0F, -0.4406F, 0.0F, -0.4627F));
		osso(p, "corpo2", "corpo2_r2", CubeListBuilder.create().texOffs(398, 0).addBox(-5.0F, 0.0F, -7.0F, 10.0F, 1.0F, 14.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-12.2097F, -14.7029F, 3.0F, -0.4225F, 0.0F, -0.8778F));
		osso(p, "corpo2", "corpo2_r3", CubeListBuilder.create().texOffs(150, 0).addBox(-5.5F, 0.0F, -7.0F, 11.0F, 1.0F, 14.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-15.9527F, -7.9571F, 3.0F, -0.4079F, 0.0F, -1.2395F));
		osso(p, "corpo2", "corpo2_r4", CubeListBuilder.create().texOffs(446, 0).addBox(-5.0F, 0.0F, -7.0F, 10.0F, 1.0F, 14.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-17.2671F, 0.0F, 3.0F, -0.4026F, 0.0F, -1.5708F));
		osso(p, "corpo2", "corpo2_r5", CubeListBuilder.create().texOffs(200, 0).addBox(-5.5F, 0.0F, -7.0F, 11.0F, 1.0F, 14.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-15.9527F, 7.9571F, 3.0F, -0.4079F, 0.0F, -1.9021F));
		osso(p, "corpo2", "corpo2_r6", CubeListBuilder.create().texOffs(494, 0).addBox(-5.0F, 0.0F, -7.0F, 10.0F, 1.0F, 14.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-12.2097F, 14.7029F, 3.0F, -0.4225F, 0.0F, -2.2638F));
		osso(p, "corpo2", "corpo2_r7", CubeListBuilder.create().texOffs(542, 0).addBox(-5.0F, 0.0F, -7.0F, 10.0F, 1.0F, 14.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-6.6078F, 19.2102F, 3.0F, -0.4406F, 0.0F, -2.6789F));
		osso(p, "corpo2", "corpo2_r8", CubeListBuilder.create().texOffs(830, 0).addBox(-4.5F, 0.0F, -7.0F, 9.0F, 1.0F, 14.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 20.793F, 3.0F, -0.4494F, 0.0F, 3.1416F));
		osso(p, "corpo2", "corpo2_r9", CubeListBuilder.create().texOffs(590, 0).addBox(-5.0F, 0.0F, -7.0F, 10.0F, 1.0F, 14.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(6.6078F, 19.2102F, 3.0F, -0.4406F, 0.0F, 2.6789F));
	}

	private static void parte17(Map<String, PartDefinition> p) {
		osso(p, "corpo2", "corpo2_r10", CubeListBuilder.create().texOffs(638, 0).addBox(-5.0F, 0.0F, -7.0F, 10.0F, 1.0F, 14.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(12.2097F, 14.7029F, 3.0F, -0.4225F, 0.0F, 2.2638F));
		osso(p, "corpo2", "corpo2_r11", CubeListBuilder.create().texOffs(250, 0).addBox(-5.5F, 0.0F, -7.0F, 11.0F, 1.0F, 14.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(15.9527F, 7.9571F, 3.0F, -0.4079F, 0.0F, 1.9021F));
		osso(p, "corpo2", "corpo2_r12", CubeListBuilder.create().texOffs(686, 0).addBox(-5.0F, 0.0F, -7.0F, 10.0F, 1.0F, 14.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(17.2671F, 0.0F, 3.0F, -0.4026F, 0.0F, 1.5708F));
		osso(p, "corpo2", "corpo2_r13", CubeListBuilder.create().texOffs(300, 0).addBox(-5.5F, 0.0F, -7.0F, 11.0F, 1.0F, 14.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(15.9527F, -7.9571F, 3.0F, -0.4079F, 0.0F, 1.2395F));
		osso(p, "corpo2", "corpo2_r14", CubeListBuilder.create().texOffs(734, 0).addBox(-5.0F, 0.0F, -7.0F, 10.0F, 1.0F, 14.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(12.2097F, -14.7029F, 3.0F, -0.4225F, 0.0F, 0.8778F));
		osso(p, "corpo2", "corpo2_r15", CubeListBuilder.create().texOffs(782, 0).addBox(-5.0F, 0.0F, -7.0F, 10.0F, 1.0F, 14.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(6.6078F, -19.2102F, 3.0F, -0.4406F, 0.0F, 0.4627F));
		osso(p, "corpo2", "corpo2_r16", CubeListBuilder.create().texOffs(876, 0).addBox(-4.5F, 0.0F, -7.0F, 9.0F, 1.0F, 14.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -20.793F, 3.0F, -0.4494F, 0.0F, 0.0F));
		osso(p, "corpo2", "corpo2_r17", CubeListBuilder.create().texOffs(880, 61).addBox(-4.0F, 0.0F, -5.5F, 8.0F, 1.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-4.6916F, -13.9317F, 13.5F, -0.5481F, 0.0F, -0.4712F));
		osso(p, "corpo2", "corpo2_r18", CubeListBuilder.create().texOffs(918, 61).addBox(-4.0F, 0.0F, -5.5F, 8.0F, 1.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-8.669F, -10.6629F, 13.5F, -0.5244F, 0.0F, -0.8882F));
		osso(p, "corpo2", "corpo2_r19", CubeListBuilder.create().texOffs(956, 61).addBox(-4.0F, 0.0F, -5.5F, 8.0F, 1.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-11.3266F, -5.7707F, 13.5F, -0.5056F, 0.0F, -1.246F));
		osso(p, "corpo2", "corpo2_r20", CubeListBuilder.create().texOffs(0, 74).addBox(-4.0F, 0.0F, -5.5F, 8.0F, 1.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-12.2598F, 0.0F, 13.5F, -0.4989F, 0.0F, -1.5708F));
		osso(p, "corpo2", "corpo2_r21", CubeListBuilder.create().texOffs(38, 74).addBox(-4.0F, 0.0F, -5.5F, 8.0F, 1.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-11.3266F, 5.7707F, 13.5F, -0.5056F, 0.0F, -1.8956F));
		osso(p, "corpo2", "corpo2_r22", CubeListBuilder.create().texOffs(76, 74).addBox(-4.0F, 0.0F, -5.5F, 8.0F, 1.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-8.669F, 10.6629F, 13.5F, -0.5244F, 0.0F, -2.2534F));
		osso(p, "corpo2", "corpo2_r23", CubeListBuilder.create().texOffs(114, 74).addBox(-4.0F, 0.0F, -5.5F, 8.0F, 1.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-4.6916F, 13.9317F, 13.5F, -0.5481F, 0.0F, -2.6704F));
		osso(p, "corpo2", "corpo2_r24", CubeListBuilder.create().texOffs(0, 61).addBox(-3.5F, 0.0F, -6.0F, 7.0F, 1.0F, 12.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 15.0796F, 13.5F, -0.5598F, 0.0F, 3.1416F));
		osso(p, "corpo2", "corpo2_r25", CubeListBuilder.create().texOffs(152, 74).addBox(-4.0F, 0.0F, -5.5F, 8.0F, 1.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(4.6916F, 13.9317F, 13.5F, -0.5481F, 0.0F, 2.6704F));
		osso(p, "corpo2", "corpo2_r26", CubeListBuilder.create().texOffs(190, 74).addBox(-4.0F, 0.0F, -5.5F, 8.0F, 1.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(8.669F, 10.6629F, 13.5F, -0.5244F, 0.0F, 2.2534F));
		osso(p, "corpo2", "corpo2_r27", CubeListBuilder.create().texOffs(228, 74).addBox(-4.0F, 0.0F, -5.5F, 8.0F, 1.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(11.3266F, 5.7707F, 13.5F, -0.5056F, 0.0F, 1.8956F));
		osso(p, "corpo2", "corpo2_r28", CubeListBuilder.create().texOffs(266, 74).addBox(-4.0F, 0.0F, -5.5F, 8.0F, 1.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(12.2598F, 0.0F, 13.5F, -0.4989F, 0.0F, 1.5708F));
		osso(p, "corpo2", "corpo2_r29", CubeListBuilder.create().texOffs(304, 74).addBox(-4.0F, 0.0F, -5.5F, 8.0F, 1.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(11.3266F, -5.7707F, 13.5F, -0.5056F, 0.0F, 1.246F));
		osso(p, "corpo2", "corpo2_r30", CubeListBuilder.create().texOffs(342, 74).addBox(-4.0F, 0.0F, -5.5F, 8.0F, 1.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(8.669F, -10.6629F, 13.5F, -0.5244F, 0.0F, 0.8882F));
		osso(p, "corpo2", "corpo2_r31", CubeListBuilder.create().texOffs(380, 74).addBox(-4.0F, 0.0F, -5.5F, 8.0F, 1.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(4.6916F, -13.9317F, 13.5F, -0.5481F, 0.0F, 0.4712F));
		osso(p, "corpo2", "corpo2_r32", CubeListBuilder.create().texOffs(38, 61).addBox(-3.5F, 0.0F, -6.0F, 7.0F, 1.0F, 12.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -15.0796F, 13.5F, -0.5598F, 0.0F, 0.0F));
		osso(p, "corpo2", "corpo2_r33", CubeListBuilder.create().texOffs(180, 211).addBox(-2.5F, 0.0F, -2.5F, 5.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.5615F, -15.1F, 0.8704F, 1.3636F, 1.0596F, 0.0F));
		osso(p, "corpo2", "corpo2_r34", CubeListBuilder.create().texOffs(156, 205).addBox(-4.0F, 0.0F, -2.5F, 8.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.3102F, -15.1F, 4.8745F, 1.5014F, 1.5085F, 0.0F));
		osso(p, "corpo2", "corpo2_r35", CubeListBuilder.create().texOffs(900, 198).addBox(-7.0F, 0.0F, -2.5F, 14.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.7786F, -15.1F, 13.8837F, -1.5905F, 1.4517F, 3.1416F));
		osso(p, "corpo2", "corpo2_r36", CubeListBuilder.create().texOffs(938, 198).addBox(-7.0F, 0.0F, -2.5F, 14.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.7187F, -15.1F, 13.8837F, -1.5873F, -1.4419F, 3.1416F));
		osso(p, "corpo2", "corpo2_r37", CubeListBuilder.create().texOffs(182, 205).addBox(-4.0F, 0.0F, -2.5F, 8.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.3102F, -15.1F, 4.8745F, 1.5014F, -1.5085F, 0.0F));
		osso(p, "corpo2", "corpo2_r38", CubeListBuilder.create().texOffs(200, 211).addBox(-2.5F, 0.0F, -2.5F, 5.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.5615F, -15.1F, 0.8704F, 1.3636F, -1.0596F, 0.0F));
		osso(p, "corpo2", "corpo2_r39", CubeListBuilder.create().texOffs(220, 211).addBox(-2.5F, 0.0F, -2.5F, 5.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.4672F, -19.3F, 2.8089F, 1.3054F, 1.0789F, 0.0F));
		osso(p, "corpo2", "corpo2_r40", CubeListBuilder.create().texOffs(208, 205).addBox(-4.0F, 0.0F, -2.5F, 8.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.0901F, -19.3F, 6.2962F, 1.4947F, 1.5113F, 0.0F));
		osso(p, "corpo2", "corpo2_r41", CubeListBuilder.create().texOffs(976, 198).addBox(-6.5F, 0.0F, -2.5F, 13.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.6478F, -19.3F, 14.1427F, -1.5984F, 1.457F, 3.1416F));
		osso(p, "corpo2", "corpo2_r42", CubeListBuilder.create().texOffs(0, 205).addBox(-6.5F, 0.0F, -2.5F, 13.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.598F, -19.3F, 14.1427F, -1.5956F, -1.4476F, 3.1416F));
		osso(p, "corpo2", "corpo2_r43", CubeListBuilder.create().texOffs(234, 205).addBox(-4.0F, 0.0F, -2.5F, 8.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.0901F, -19.3F, 6.2962F, 1.4947F, -1.5113F, 0.0F));
		osso(p, "corpo2", "corpo2_r44", CubeListBuilder.create().texOffs(240, 211).addBox(-2.5F, 0.0F, -2.5F, 5.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.4672F, -19.3F, 2.8089F, 1.3054F, -1.0789F, 0.0F));
		osso(p, "corpo2", "corpo2_r45", CubeListBuilder.create().texOffs(260, 211).addBox(-2.5F, 0.0F, -2.5F, 5.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.367F, -23.5F, 5.1838F, 1.2749F, 1.0781F, 0.0F));
		osso(p, "corpo2", "corpo2_r46", CubeListBuilder.create().texOffs(260, 205).addBox(-3.5F, 0.0F, -2.5F, 7.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.8564F, -23.5F, 7.9184F, 1.4902F, 1.5112F, 0.0F));
		osso(p, "corpo2", "corpo2_r47", CubeListBuilder.create().texOffs(36, 205).addBox(-5.5F, 0.0F, -2.5F, 11.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.5089F, -23.5F, 14.0714F, -1.6127F, 1.4568F, 3.1416F));
		osso(p, "corpo2", "corpo2_r48", CubeListBuilder.create().texOffs(68, 205).addBox(-5.5F, 0.0F, -2.5F, 11.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.4698F, -23.5F, 14.0714F, -1.6107F, -1.4474F, 3.1416F));
		osso(p, "corpo2", "corpo2_r49", CubeListBuilder.create().texOffs(284, 205).addBox(-3.5F, 0.0F, -2.5F, 7.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.8564F, -23.5F, 7.9184F, 1.4902F, -1.5112F, 0.0F));
	}

	private static void parte18(Map<String, PartDefinition> p) {
		osso(p, "corpo2", "corpo2_r50", CubeListBuilder.create().texOffs(280, 211).addBox(-2.5F, 0.0F, -2.5F, 5.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.367F, -23.5F, 5.1838F, 1.2749F, -1.0781F, 0.0F));
		osso(p, "corpo2", "corpo2_r51", CubeListBuilder.create().texOffs(898, 211).addBox(-2.0F, 0.0F, -2.5F, 4.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.2577F, -27.7F, 7.7849F, 1.234F, 1.0355F, 0.0F));
		osso(p, "corpo2", "corpo2_r52", CubeListBuilder.create().texOffs(396, 205).addBox(-3.0F, 0.0F, -2.5F, 6.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.6014F, -27.7F, 9.5233F, 1.4828F, 1.505F, 0.0F));
		osso(p, "corpo2", "corpo2_r53", CubeListBuilder.create().texOffs(100, 205).addBox(-4.5F, 0.0F, -2.5F, 9.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.3574F, -27.7F, 13.4347F, -1.6377F, 1.4449F, 3.1416F));
		osso(p, "corpo2", "corpo2_r54", CubeListBuilder.create().texOffs(128, 205).addBox(-4.5F, 0.0F, -2.5F, 9.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.3299F, -27.7F, 13.4347F, -1.6371F, -1.4346F, 3.1416F));
		osso(p, "corpo2", "corpo2_r55", CubeListBuilder.create().texOffs(418, 205).addBox(-3.0F, 0.0F, -2.5F, 6.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.6014F, -27.7F, 9.5233F, 1.4828F, -1.505F, 0.0F));
		osso(p, "corpo2", "corpo2_r56", CubeListBuilder.create().texOffs(916, 211).addBox(-2.0F, 0.0F, -2.5F, 4.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.2577F, -27.7F, 7.7849F, 1.234F, -1.0355F, 0.0F));
		osso(p, "corpo2", "corpo2_r57", CubeListBuilder.create().texOffs(934, 211).addBox(-2.0F, 0.0F, -2.5F, 4.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.1226F, -31.9F, 10.5896F, 1.1612F, 0.9508F, 0.0F));
		osso(p, "corpo2", "corpo2_r58", CubeListBuilder.create().texOffs(300, 211).addBox(-2.5F, 0.0F, -2.5F, 5.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.2861F, -31.9F, 11.2766F, 1.4488F, 1.4916F, 0.0F));
		osso(p, "corpo2", "corpo2_r59", CubeListBuilder.create().texOffs(320, 211).addBox(-2.5F, 0.0F, -2.5F, 5.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.17F, -31.9F, 12.8222F, -1.6302F, 1.4197F, 3.1416F));
		osso(p, "corpo2", "corpo2_r60", CubeListBuilder.create().texOffs(340, 211).addBox(-2.5F, 0.0F, -2.5F, 5.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.1569F, -31.9F, 12.8222F, -1.6269F, -1.4073F, 3.1416F));
		osso(p, "corpo2", "corpo2_r61", CubeListBuilder.create().texOffs(360, 211).addBox(-2.5F, 0.0F, -2.5F, 5.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.2861F, -31.9F, 11.2766F, 1.4488F, -1.4916F, 0.0F));
		osso(p, "corpo2", "corpo2_r62", CubeListBuilder.create().texOffs(952, 211).addBox(-2.0F, 0.0F, -2.5F, 4.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.1226F, -31.9F, 10.5896F, 1.1612F, -0.9508F, 0.0F));
		osso(p, "corpo2", "corpo2_r63", CubeListBuilder.create().texOffs(918, 223).addBox(-2.0F, 0.0F, -2.0F, 4.0F, 1.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.5615F, 13.7F, 4.5941F, 1.3295F, -0.9916F, -3.1416F));
		osso(p, "corpo2", "corpo2_r64", CubeListBuilder.create().texOffs(22, 223).addBox(-3.5F, 0.0F, -2.0F, 7.0F, 1.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.3102F, 13.7F, 8.0281F, 1.4855F, -1.4982F, -3.1416F));
		osso(p, "corpo2", "corpo2_r65", CubeListBuilder.create().texOffs(586, 217).addBox(-6.0F, 0.0F, -2.0F, 12.0F, 1.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.7786F, 13.7F, 15.7546F, -1.5954F, -1.4322F, 0.0F));
		osso(p, "corpo2", "corpo2_r66", CubeListBuilder.create().texOffs(618, 217).addBox(-6.0F, 0.0F, -2.0F, 12.0F, 1.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.7187F, 13.7F, 15.7546F, -1.5914F, 1.4208F, 0.0F));
		osso(p, "corpo2", "corpo2_r67", CubeListBuilder.create().texOffs(44, 223).addBox(-3.5F, 0.0F, -2.0F, 7.0F, 1.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.3102F, 13.7F, 8.0281F, 1.4855F, 1.4982F, -3.1416F));
		osso(p, "corpo2", "corpo2_r68", CubeListBuilder.create().texOffs(934, 223).addBox(-2.0F, 0.0F, -2.0F, 4.0F, 1.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.5615F, 13.7F, 4.5941F, 1.3295F, 0.9916F, -3.1416F));
		osso(p, "corpo2", "corpo2_r69", CubeListBuilder.create().texOffs(950, 223).addBox(-2.0F, 0.0F, -2.0F, 4.0F, 1.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.4672F, 17.1F, 6.2341F, 1.2623F, -1.0131F, -3.1416F));
		osso(p, "corpo2", "corpo2_r70", CubeListBuilder.create().texOffs(66, 223).addBox(-3.5F, 0.0F, -2.0F, 7.0F, 1.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.0901F, 17.1F, 9.2297F, 1.4774F, -1.5016F, -3.1416F));
		osso(p, "corpo2", "corpo2_r71", CubeListBuilder.create().texOffs(650, 217).addBox(-5.5F, 0.0F, -2.0F, 11.0F, 1.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.6478F, 17.1F, 15.9697F, -1.6052F, -1.4385F, 0.0F));
		osso(p, "corpo2", "corpo2_r72", CubeListBuilder.create().texOffs(680, 217).addBox(-5.5F, 0.0F, -2.0F, 11.0F, 1.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.598F, 17.1F, 15.9697F, -1.6017F, 1.4276F, 0.0F));
		osso(p, "corpo2", "corpo2_r73", CubeListBuilder.create().texOffs(88, 223).addBox(-3.5F, 0.0F, -2.0F, 7.0F, 1.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.0901F, 17.1F, 9.2297F, 1.4774F, 1.5016F, -3.1416F));
		osso(p, "corpo2", "corpo2_r74", CubeListBuilder.create().texOffs(966, 223).addBox(-2.0F, 0.0F, -2.0F, 4.0F, 1.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.4672F, 17.1F, 6.2341F, 1.2623F, 1.0131F, -3.1416F));
		osso(p, "corpo2", "corpo2_r75", CubeListBuilder.create().texOffs(970, 211).addBox(-2.0F, 0.0F, -2.5F, 4.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.367F, 20.5F, 8.243F, 1.2283F, -1.0136F, -3.1416F));
		osso(p, "corpo2", "corpo2_r76", CubeListBuilder.create().texOffs(130, 223).addBox(-3.0F, 0.0F, -2.0F, 6.0F, 1.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.8564F, 20.5F, 10.5991F, 1.472F, -1.5017F, -3.1416F));
		osso(p, "corpo2", "corpo2_r77", CubeListBuilder.create().texOffs(882, 217).addBox(-4.5F, 0.0F, -2.0F, 9.0F, 1.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.5089F, 20.5F, 15.9002F, -1.6227F, -1.4386F, 0.0F));
		osso(p, "corpo2", "corpo2_r78", CubeListBuilder.create().texOffs(908, 217).addBox(-4.5F, 0.0F, -2.0F, 9.0F, 1.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.4698F, 20.5F, 15.9002F, -1.6202F, 1.4278F, 0.0F));
		osso(p, "corpo2", "corpo2_r79", CubeListBuilder.create().texOffs(150, 223).addBox(-3.0F, 0.0F, -2.0F, 6.0F, 1.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.8564F, 20.5F, 10.5991F, 1.472F, 1.5017F, -3.1416F));
		osso(p, "corpo2", "corpo2_r80", CubeListBuilder.create().texOffs(988, 211).addBox(-2.0F, 0.0F, -2.5F, 4.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.367F, 20.5F, 8.243F, 1.2283F, 1.0136F, -3.1416F));
		osso(p, "corpo2", "corpo2_r81", CubeListBuilder.create().texOffs(1006, 211).addBox(-2.0F, 0.0F, -2.5F, 4.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.2577F, 23.9F, 10.4427F, 1.1858F, -0.9713F, -3.1416F));
		osso(p, "corpo2", "corpo2_r82", CubeListBuilder.create().texOffs(458, 223).addBox(-2.5F, 0.0F, -2.0F, 5.0F, 1.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.6014F, 23.9F, 11.9511F, 1.4633F, -1.495F, -3.1416F));
		osso(p, "corpo2", "corpo2_r83", CubeListBuilder.create().texOffs(934, 217).addBox(-4.0F, 0.0F, -2.0F, 8.0F, 1.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.3574F, 23.9F, 15.345F, -1.6531F, -1.426F, 0.0F));
		osso(p, "corpo2", "corpo2_r84", CubeListBuilder.create().texOffs(958, 217).addBox(-4.0F, 0.0F, -2.0F, 8.0F, 1.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.3299F, 23.9F, 15.345F, -1.6524F, 1.4141F, 0.0F));
		osso(p, "corpo2", "corpo2_r85", CubeListBuilder.create().texOffs(476, 223).addBox(-2.5F, 0.0F, -2.0F, 5.0F, 1.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.6014F, 23.9F, 11.9511F, 1.4633F, 1.495F, -3.1416F));
		osso(p, "corpo2", "corpo2_r86", CubeListBuilder.create().texOffs(0, 217).addBox(-2.0F, 0.0F, -2.5F, 4.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.2577F, 23.9F, 10.4427F, 1.1858F, 0.9713F, -3.1416F));
		osso(p, "corpo2", "corpo2_r87", CubeListBuilder.create().texOffs(538, 217).addBox(-1.5F, 0.0F, -2.5F, 3.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.1226F, 27.3F, 12.8147F, 1.1158F, -0.8967F, -3.1416F));
		osso(p, "corpo2", "corpo2_r88", CubeListBuilder.create().texOffs(982, 223).addBox(-2.0F, 0.0F, -2.0F, 4.0F, 1.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.2861F, 27.3F, 13.4287F, 1.4231F, -1.4823F, -3.1416F));
		osso(p, "corpo2", "corpo2_r89", CubeListBuilder.create().texOffs(998, 223).addBox(-2.0F, 0.0F, -2.0F, 4.0F, 1.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.17F, 27.3F, 14.81F, -1.6439F, -1.402F, 0.0F));
	}

	private static void parte19(Map<String, PartDefinition> p) {
		osso(p, "corpo2", "corpo2_r90", CubeListBuilder.create().texOffs(0, 228).addBox(-2.0F, 0.0F, -2.0F, 4.0F, 1.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.1569F, 27.3F, 14.81F, -1.6399F, 1.3882F, 0.0F));
		osso(p, "corpo2", "corpo2_r91", CubeListBuilder.create().texOffs(16, 228).addBox(-2.0F, 0.0F, -2.0F, 4.0F, 1.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.2861F, 27.3F, 13.4287F, 1.4231F, 1.4823F, -3.1416F));
		osso(p, "corpo2", "corpo2_r92", CubeListBuilder.create().texOffs(554, 217).addBox(-1.5F, 0.0F, -2.5F, 3.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.1226F, 27.3F, 12.8147F, 1.1158F, 0.8967F, -3.1416F));
		osso(p, "corpo2", "corpo2_r93", CubeListBuilder.create().texOffs(380, 211).addBox(-2.5F, 0.0F, -2.5F, 5.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-20.1049F, -1.4466F, 5.2703F, -1.5237F, 0.7854F, 1.6508F));
		osso(p, "corpo2", "corpo2_r94", CubeListBuilder.create().texOffs(400, 211).addBox(-2.5F, 0.0F, -2.5F, 5.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-20.0313F, -2.3643F, 5.2703F, -1.5237F, -0.7854F, 1.6508F));
		osso(p, "corpo2", "corpo2_r95", CubeListBuilder.create().texOffs(420, 211).addBox(-2.5F, 0.0F, -2.5F, 5.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-20.0313F, -2.3643F, 4.3497F, 0.9874F, -0.7854F, -1.4908F));
		osso(p, "corpo2", "corpo2_r96", CubeListBuilder.create().texOffs(440, 211).addBox(-2.5F, 0.0F, -2.5F, 5.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-20.1049F, -1.4466F, 4.3497F, 0.9874F, 0.7854F, -1.4908F));
		osso(p, "corpo2", "corpo2_r97", CubeListBuilder.create().texOffs(460, 211).addBox(-2.5F, 0.0F, -2.5F, 5.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-14.4637F, -3.8284F, 12.8577F, -1.4604F, 0.7854F, 1.8125F));
		osso(p, "corpo2", "corpo2_r98", CubeListBuilder.create().texOffs(480, 211).addBox(-2.5F, 0.0F, -2.5F, 5.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-14.2667F, -4.6277F, 12.8577F, -1.4604F, -0.7854F, 1.8125F));
		osso(p, "corpo2", "corpo2_r99", CubeListBuilder.create().texOffs(136, 198).addBox(-2.5F, 0.0F, -3.0F, 5.0F, 1.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-14.2667F, -4.6277F, 12.0346F, 1.0331F, -0.7854F, -1.3291F));
		osso(p, "corpo2", "corpo2_r100", CubeListBuilder.create().texOffs(158, 198).addBox(-2.5F, 0.0F, -3.0F, 5.0F, 1.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-14.4637F, -3.8284F, 12.0346F, 1.0331F, 0.7854F, -1.3291F));
		osso(p, "corpo2", "corpo2_r101", CubeListBuilder.create().texOffs(652, 198).addBox(-2.0F, 0.0F, -3.0F, 4.0F, 1.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(8.2366F, -22.2369F, 5.3754F, -1.3991F, 0.7854F, -2.7136F));
		osso(p, "corpo2", "corpo2_r102", CubeListBuilder.create().texOffs(672, 198).addBox(-2.0F, 0.0F, -3.0F, 4.0F, 1.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(8.8471F, -21.9584F, 5.3754F, -1.3991F, -0.7854F, -2.7136F));
		osso(p, "corpo2", "corpo2_r103", CubeListBuilder.create().texOffs(692, 198).addBox(-2.0F, 0.0F, -3.0F, 4.0F, 1.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(8.8471F, -21.9584F, 4.7044F, 1.0805F, -0.7854F, 0.428F));
		osso(p, "corpo2", "corpo2_r104", CubeListBuilder.create().texOffs(712, 198).addBox(-2.0F, 0.0F, -3.0F, 4.0F, 1.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(8.2366F, -22.2369F, 4.7044F, 1.0805F, 0.7854F, 0.428F));
		osso(p, "corpo2", "corpo2_r105", CubeListBuilder.create().texOffs(32, 228).addBox(-2.0F, 0.0F, -2.0F, 4.0F, 1.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-11.2822F, 6.0345F, 15.8689F, -1.5309F, 0.7854F, 1.1838F));
		osso(p, "corpo2", "corpo2_r106", CubeListBuilder.create().texOffs(48, 228).addBox(-2.0F, 0.0F, -2.0F, 4.0F, 1.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-11.6099F, 5.2305F, 15.8689F, -1.5309F, -0.7854F, 1.1838F));
		osso(p, "corpo2", "corpo2_r107", CubeListBuilder.create().texOffs(18, 217).addBox(-2.0F, 0.0F, -2.5F, 4.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-11.6099F, 5.2305F, 15.0007F, 0.9825F, -0.7854F, -1.9578F));
		osso(p, "corpo2", "corpo2_r108", CubeListBuilder.create().texOffs(36, 217).addBox(-2.0F, 0.0F, -2.5F, 4.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-11.2822F, 6.0345F, 15.0007F, 0.9825F, 0.7854F, -1.9578F));
		osso(p, "corpo2", "corpo2_r109", CubeListBuilder.create().texOffs(64, 228).addBox(-2.0F, 0.0F, -2.0F, 4.0F, 1.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-16.7519F, 11.551F, 5.284F, -1.6337F, 0.7854F, 1.0654F));
		osso(p, "corpo2", "corpo2_r110", CubeListBuilder.create().texOffs(80, 228).addBox(-2.0F, 0.0F, -2.0F, 4.0F, 1.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-17.1758F, 10.785F, 5.284F, -1.6337F, -0.7854F, 1.0654F));
		osso(p, "corpo2", "corpo2_r111", CubeListBuilder.create().texOffs(96, 228).addBox(-2.0F, 0.0F, -2.0F, 4.0F, 1.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-17.1758F, 10.785F, 4.4085F, 0.9146F, -0.7854F, -2.0762F));
		osso(p, "corpo2", "corpo2_r112", CubeListBuilder.create().texOffs(112, 228).addBox(-2.0F, 0.0F, -2.0F, 4.0F, 1.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-16.7519F, 11.551F, 4.4085F, 0.9146F, 0.7854F, -2.0762F));
		osso(p, "corpo2", "corpo2_r113", CubeListBuilder.create().texOffs(128, 228).addBox(-2.0F, 0.0F, -2.0F, 4.0F, 1.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-14.0822F, -5.3429F, 11.7049F, -1.5549F, 0.7854F, 1.8994F));
		osso(p, "corpo2", "corpo2_r114", CubeListBuilder.create().texOffs(144, 228).addBox(-2.0F, 0.0F, -2.0F, 4.0F, 1.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-13.8284F, -6.087F, 11.7049F, -1.5549F, -0.7854F, 1.8994F));
		osso(p, "corpo2", "corpo2_r115", CubeListBuilder.create().texOffs(160, 228).addBox(-2.0F, 0.0F, -2.0F, 4.0F, 1.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-13.8284F, -6.087F, 10.9187F, 0.966F, -0.7854F, -1.2422F));
		osso(p, "corpo2", "corpo2_r116", CubeListBuilder.create().texOffs(176, 228).addBox(-2.0F, 0.0F, -2.0F, 4.0F, 1.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-14.0822F, -5.3429F, 10.9187F, 0.966F, 0.7854F, -1.2422F));
		osso(p, "corpo2", "corpo3", CubeListBuilder.create(), PartPose.offset(0.0F, 0.0F, 18.0F));
		osso(p, "corpo3", "corpo3_r1", CubeListBuilder.create().texOffs(480, 86).addBox(-2.5F, 0.0F, -5.5F, 5.0F, 1.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-3.3828F, -10.4589F, 2.0F, -0.2916F, 0.0F, -0.4877F));
		osso(p, "corpo3", "corpo3_r2", CubeListBuilder.create().texOffs(140, 86).addBox(-3.0F, 0.0F, -5.5F, 6.0F, 1.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-6.2507F, -8.0049F, 2.0F, -0.2888F, 0.0F, -0.9078F));
		osso(p, "corpo3", "corpo3_r3", CubeListBuilder.create().texOffs(174, 86).addBox(-3.0F, 0.0F, -5.5F, 6.0F, 1.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-8.1669F, -4.3322F, 2.0F, -0.2883F, 0.0F, -1.258F));
		osso(p, "corpo3", "corpo3_r4", CubeListBuilder.create().texOffs(208, 86).addBox(-3.0F, 0.0F, -5.5F, 6.0F, 1.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-8.8398F, 0.0F, 2.0F, -0.2885F, 0.0F, -1.5708F));
		osso(p, "corpo3", "corpo3_r5", CubeListBuilder.create().texOffs(242, 86).addBox(-3.0F, 0.0F, -5.5F, 6.0F, 1.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-8.1669F, 4.3322F, 2.0F, -0.2883F, 0.0F, -1.8836F));
		osso(p, "corpo3", "corpo3_r6", CubeListBuilder.create().texOffs(276, 86).addBox(-3.0F, 0.0F, -5.5F, 6.0F, 1.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-6.2507F, 8.0049F, 2.0F, -0.2888F, 0.0F, -2.2338F));
		osso(p, "corpo3", "corpo3_r7", CubeListBuilder.create().texOffs(512, 86).addBox(-2.5F, 0.0F, -5.5F, 5.0F, 1.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-3.3828F, 10.4589F, 2.0F, -0.2916F, 0.0F, -2.6539F));
		osso(p, "corpo3", "corpo3_r8", CubeListBuilder.create().texOffs(544, 86).addBox(-2.5F, 0.0F, -5.5F, 5.0F, 1.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 11.3206F, 2.0F, -0.2938F, 0.0F, 3.1416F));
		osso(p, "corpo3", "corpo3_r9", CubeListBuilder.create().texOffs(576, 86).addBox(-2.5F, 0.0F, -5.5F, 5.0F, 1.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(3.3828F, 10.4589F, 2.0F, -0.2916F, 0.0F, 2.6539F));
		osso(p, "corpo3", "corpo3_r10", CubeListBuilder.create().texOffs(310, 86).addBox(-3.0F, 0.0F, -5.5F, 6.0F, 1.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(6.2507F, 8.0049F, 2.0F, -0.2888F, 0.0F, 2.2338F));
		osso(p, "corpo3", "corpo3_r11", CubeListBuilder.create().texOffs(344, 86).addBox(-3.0F, 0.0F, -5.5F, 6.0F, 1.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(8.1669F, 4.3322F, 2.0F, -0.2883F, 0.0F, 1.8836F));
		osso(p, "corpo3", "corpo3_r12", CubeListBuilder.create().texOffs(378, 86).addBox(-3.0F, 0.0F, -5.5F, 6.0F, 1.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(8.8398F, 0.0F, 2.0F, -0.2885F, 0.0F, 1.5708F));
	}

	private static void parte20(Map<String, PartDefinition> p) {
		osso(p, "corpo3", "corpo3_r13", CubeListBuilder.create().texOffs(412, 86).addBox(-3.0F, 0.0F, -5.5F, 6.0F, 1.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(8.1669F, -4.3322F, 2.0F, -0.2883F, 0.0F, 1.258F));
		osso(p, "corpo3", "corpo3_r14", CubeListBuilder.create().texOffs(446, 86).addBox(-3.0F, 0.0F, -5.5F, 6.0F, 1.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(6.2507F, -8.0049F, 2.0F, -0.2888F, 0.0F, 0.9078F));
		osso(p, "corpo3", "corpo3_r15", CubeListBuilder.create().texOffs(608, 86).addBox(-2.5F, 0.0F, -5.5F, 5.0F, 1.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(3.3828F, -10.4589F, 2.0F, -0.2916F, 0.0F, 0.4877F));
		osso(p, "corpo3", "corpo3_r16", CubeListBuilder.create().texOffs(640, 86).addBox(-2.5F, 0.0F, -5.5F, 5.0F, 1.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -11.3206F, 2.0F, -0.2938F, 0.0F, 0.0F));
		osso(p, "corpo3", "corpo3_r17", CubeListBuilder.create().texOffs(26, 159).addBox(-2.0F, 0.0F, -4.0F, 4.0F, 1.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.3458F, -7.9286F, 10.5F, -0.3342F, 0.0F, -0.5255F));
		osso(p, "corpo3", "corpo3_r18", CubeListBuilder.create().texOffs(790, 150).addBox(-2.5F, 0.0F, -4.0F, 5.0F, 1.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-4.3345F, -6.0683F, 10.5F, -0.3327F, 0.0F, -0.9505F));
		osso(p, "corpo3", "corpo3_r19", CubeListBuilder.create().texOffs(816, 150).addBox(-2.5F, 0.0F, -4.0F, 5.0F, 1.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-5.6633F, -3.2841F, 10.5F, -0.3352F, 0.0F, -1.2831F));
		osso(p, "corpo3", "corpo3_r20", CubeListBuilder.create().texOffs(842, 150).addBox(-2.5F, 0.0F, -4.0F, 5.0F, 1.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-6.1299F, 0.0F, 10.5F, -0.3369F, 0.0F, -1.5708F));
		osso(p, "corpo3", "corpo3_r21", CubeListBuilder.create().texOffs(868, 150).addBox(-2.5F, 0.0F, -4.0F, 5.0F, 1.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-5.6633F, 3.2841F, 10.5F, -0.3352F, 0.0F, -1.8585F));
		osso(p, "corpo3", "corpo3_r22", CubeListBuilder.create().texOffs(894, 150).addBox(-2.5F, 0.0F, -4.0F, 5.0F, 1.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-4.3345F, 6.0683F, 10.5F, -0.3327F, 0.0F, -2.191F));
		osso(p, "corpo3", "corpo3_r23", CubeListBuilder.create().texOffs(50, 159).addBox(-2.0F, 0.0F, -4.0F, 4.0F, 1.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.3458F, 7.9286F, 10.5F, -0.3342F, 0.0F, -2.6161F));
		osso(p, "corpo3", "corpo3_r24", CubeListBuilder.create().texOffs(74, 159).addBox(-2.0F, 0.0F, -4.0F, 4.0F, 1.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 8.5819F, 10.5F, -0.3369F, 0.0F, 3.1416F));
		osso(p, "corpo3", "corpo3_r25", CubeListBuilder.create().texOffs(98, 159).addBox(-2.0F, 0.0F, -4.0F, 4.0F, 1.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.3458F, 7.9286F, 10.5F, -0.3342F, 0.0F, 2.6161F));
		osso(p, "corpo3", "corpo3_r26", CubeListBuilder.create().texOffs(920, 150).addBox(-2.5F, 0.0F, -4.0F, 5.0F, 1.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(4.3345F, 6.0683F, 10.5F, -0.3327F, 0.0F, 2.191F));
		osso(p, "corpo3", "corpo3_r27", CubeListBuilder.create().texOffs(946, 150).addBox(-2.5F, 0.0F, -4.0F, 5.0F, 1.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(5.6633F, 3.2841F, 10.5F, -0.3352F, 0.0F, 1.8585F));
		osso(p, "corpo3", "corpo3_r28", CubeListBuilder.create().texOffs(972, 150).addBox(-2.5F, 0.0F, -4.0F, 5.0F, 1.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(6.1299F, 0.0F, 10.5F, -0.3369F, 0.0F, 1.5708F));
		osso(p, "corpo3", "corpo3_r29", CubeListBuilder.create().texOffs(998, 150).addBox(-2.5F, 0.0F, -4.0F, 5.0F, 1.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(5.6633F, -3.2841F, 10.5F, -0.3352F, 0.0F, 1.2831F));
		osso(p, "corpo3", "corpo3_r30", CubeListBuilder.create().texOffs(0, 159).addBox(-2.5F, 0.0F, -4.0F, 5.0F, 1.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(4.3345F, -6.0683F, 10.5F, -0.3327F, 0.0F, 0.9505F));
		osso(p, "corpo3", "corpo3_r31", CubeListBuilder.create().texOffs(122, 159).addBox(-2.0F, 0.0F, -4.0F, 4.0F, 1.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.3458F, -7.9286F, 10.5F, -0.3342F, 0.0F, 0.5255F));
		osso(p, "corpo3", "corpo3_r32", CubeListBuilder.create().texOffs(146, 159).addBox(-2.0F, 0.0F, -4.0F, 4.0F, 1.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -8.5819F, 10.5F, -0.3369F, 0.0F, 0.0F));
		osso(p, "corpo3", "corpo3_r33", CubeListBuilder.create().texOffs(572, 198).addBox(-2.0F, 0.0F, -3.0F, 4.0F, 1.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.2198F, -4.4174F, 14.5F, -1.3626F, 0.0F, -0.5559F));
		osso(p, "corpo3", "corpo3_r34", CubeListBuilder.create().texOffs(20, 211).addBox(-2.5F, 0.0F, -2.5F, 5.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.2539F, -3.3809F, 14.5F, -1.3281F, 0.0F, -0.9828F));
		osso(p, "corpo3", "corpo3_r35", CubeListBuilder.create().texOffs(40, 211).addBox(-2.5F, 0.0F, -2.5F, 5.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.9449F, -1.8297F, 14.5F, -1.2985F, 0.0F, -1.3014F));
		osso(p, "corpo3", "corpo3_r36", CubeListBuilder.create().texOffs(886, 223).addBox(-2.0F, 0.0F, -2.0F, 4.0F, 1.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-3.1876F, 0.0F, 14.5F, -1.2873F, 0.0F, -1.5708F));
		osso(p, "corpo3", "corpo3_r37", CubeListBuilder.create().texOffs(60, 211).addBox(-2.5F, 0.0F, -2.5F, 5.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.9449F, 1.8297F, 14.5F, -1.2985F, 0.0F, -1.8402F));
		osso(p, "corpo3", "corpo3_r38", CubeListBuilder.create().texOffs(80, 211).addBox(-2.5F, 0.0F, -2.5F, 5.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.2539F, 3.3809F, 14.5F, -1.3281F, 0.0F, -2.1588F));
		osso(p, "corpo3", "corpo3_r39", CubeListBuilder.create().texOffs(592, 198).addBox(-2.0F, 0.0F, -3.0F, 4.0F, 1.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.2198F, 4.4174F, 14.5F, -1.3626F, 0.0F, -2.5856F));
		osso(p, "corpo3", "corpo3_r40", CubeListBuilder.create().texOffs(792, 198).addBox(-1.5F, 0.0F, -3.0F, 3.0F, 1.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 4.7813F, 14.5F, -1.379F, 0.0F, 3.1416F));
		osso(p, "corpo3", "corpo3_r41", CubeListBuilder.create().texOffs(612, 198).addBox(-2.0F, 0.0F, -3.0F, 4.0F, 1.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.2198F, 4.4174F, 14.5F, -1.3626F, 0.0F, 2.5856F));
		osso(p, "corpo3", "corpo3_r42", CubeListBuilder.create().texOffs(100, 211).addBox(-2.5F, 0.0F, -2.5F, 5.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.2539F, 3.3809F, 14.5F, -1.3281F, 0.0F, 2.1588F));
		osso(p, "corpo3", "corpo3_r43", CubeListBuilder.create().texOffs(120, 211).addBox(-2.5F, 0.0F, -2.5F, 5.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.9449F, 1.8297F, 14.5F, -1.2985F, 0.0F, 1.8402F));
		osso(p, "corpo3", "corpo3_r44", CubeListBuilder.create().texOffs(902, 223).addBox(-2.0F, 0.0F, -2.0F, 4.0F, 1.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(3.1876F, 0.0F, 14.5F, -1.2873F, 0.0F, 1.5708F));
		osso(p, "corpo3", "corpo3_r45", CubeListBuilder.create().texOffs(140, 211).addBox(-2.5F, 0.0F, -2.5F, 5.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.9449F, -1.8297F, 14.5F, -1.2985F, 0.0F, 1.3014F));
		osso(p, "corpo3", "corpo3_r46", CubeListBuilder.create().texOffs(160, 211).addBox(-2.5F, 0.0F, -2.5F, 5.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.2539F, -3.3809F, 14.5F, -1.3281F, 0.0F, 0.9828F));
		osso(p, "corpo3", "corpo3_r47", CubeListBuilder.create().texOffs(632, 198).addBox(-2.0F, 0.0F, -3.0F, 4.0F, 1.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.2198F, -4.4174F, 14.5F, -1.3626F, 0.0F, 0.5559F));
		osso(p, "corpo3", "corpo3_r48", CubeListBuilder.create().texOffs(810, 198).addBox(-1.5F, 0.0F, -3.0F, 3.0F, 1.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -4.7813F, 14.5F, -1.379F, 0.0F, 0.0F));
		osso(p, "corpo3", "cauda", CubeListBuilder.create(), PartPose.offset(0.0F, 0.0F, 13.0F));
		osso(p, "cauda", "cauda_r1", CubeListBuilder.create().texOffs(470, 191).addBox(-3.5F, 0.0F, -3.0F, 7.0F, 1.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.7337F, -1.8F, -2.9388F, 1.3359F, 1.1684F, 0.0F));
		osso(p, "cauda", "cauda_r2", CubeListBuilder.create().texOffs(312, 184).addBox(-7.0F, 0.0F, -3.0F, 14.0F, 1.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.7119F, -1.8F, 3.9559F, 1.4892F, 1.5235F, 0.0F));
		osso(p, "cauda", "cauda_r3", CubeListBuilder.create().texOffs(500, 176).addBox(-11.5F, 0.0F, -3.0F, 23.0F, 1.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.0174F, -1.8F, 19.469F, -1.597F, 1.4802F, 3.1416F));
	}

	private static void parte21(Map<String, PartDefinition> p) {
		osso(p, "cauda", "cauda_r4", CubeListBuilder.create().texOffs(558, 176).addBox(-11.5F, 0.0F, -3.0F, 23.0F, 1.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.9391F, -1.8F, 19.469F, -1.5933F, -1.4727F, 3.1416F));
		osso(p, "cauda", "cauda_r5", CubeListBuilder.create().texOffs(352, 184).addBox(-7.0F, 0.0F, -3.0F, 14.0F, 1.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.7119F, -1.8F, 3.9559F, 1.4892F, -1.5235F, 0.0F));
		osso(p, "cauda", "cauda_r6", CubeListBuilder.create().texOffs(496, 191).addBox(-3.5F, 0.0F, -3.0F, 7.0F, 1.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.7337F, -1.8F, -2.9388F, 1.3359F, -1.1684F, 0.0F));
		osso(p, "cauda", "cauda_r7", CubeListBuilder.create().texOffs(996, 176).addBox(-4.0F, 0.0F, -3.0F, 8.0F, 1.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.6079F, -6.4F, 0.0389F, 1.2765F, 1.1904F, 0.0F));
		osso(p, "cauda", "cauda_r8", CubeListBuilder.create().texOffs(472, 184).addBox(-6.5F, 0.0F, -3.0F, 13.0F, 1.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.4184F, -6.4F, 6.1205F, 1.4823F, 1.5264F, 0.0F));
		osso(p, "cauda", "cauda_r9", CubeListBuilder.create().texOffs(732, 176).addBox(-10.5F, 0.0F, -3.0F, 21.0F, 1.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.8429F, -6.4F, 19.8039F, -1.6071F, 1.4857F, 3.1416F));
		osso(p, "cauda", "cauda_r10", CubeListBuilder.create().texOffs(786, 176).addBox(-10.5F, 0.0F, -3.0F, 21.0F, 1.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.7781F, -6.4F, 19.8039F, -1.6039F, -1.4787F, 3.1416F));
		osso(p, "cauda", "cauda_r11", CubeListBuilder.create().texOffs(510, 184).addBox(-6.5F, 0.0F, -3.0F, 13.0F, 1.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.4184F, -6.4F, 6.1205F, 1.4823F, -1.5264F, 0.0F));
		osso(p, "cauda", "cauda_r12", CubeListBuilder.create().texOffs(282, 191).addBox(-4.0F, 0.0F, -3.0F, 8.0F, 1.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.6079F, -6.4F, 0.0389F, 1.2765F, -1.1904F, 0.0F));
		osso(p, "cauda", "cauda_r13", CubeListBuilder.create().texOffs(522, 191).addBox(-3.5F, 0.0F, -3.0F, 7.0F, 1.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.4744F, -11.0F, 3.6821F, 1.2507F, 1.2001F, 0.0F));
		osso(p, "cauda", "cauda_r14", CubeListBuilder.create().texOffs(696, 184).addBox(-6.0F, 0.0F, -3.0F, 12.0F, 1.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.1069F, -11.0F, 8.5635F, 1.4779F, 1.5276F, 0.0F));
		osso(p, "cauda", "cauda_r15", CubeListBuilder.create().texOffs(948, 176).addBox(-9.0F, 0.0F, -3.0F, 18.0F, 1.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.6578F, -11.0F, 19.5466F, -1.6238F, 1.4881F, 3.1416F));
		osso(p, "cauda", "cauda_r16", CubeListBuilder.create().texOffs(0, 184).addBox(-9.0F, 0.0F, -3.0F, 18.0F, 1.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.6072F, -11.0F, 19.5466F, -1.6216F, -1.4812F, 3.1416F));
		osso(p, "cauda", "cauda_r17", CubeListBuilder.create().texOffs(732, 184).addBox(-6.0F, 0.0F, -3.0F, 12.0F, 1.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.1069F, -11.0F, 8.5635F, 1.4779F, -1.5276F, 0.0F));
		osso(p, "cauda", "cauda_r18", CubeListBuilder.create().texOffs(548, 191).addBox(-3.5F, 0.0F, -3.0F, 7.0F, 1.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.4744F, -11.0F, 3.6821F, 1.2507F, -1.2001F, 0.0F));
		osso(p, "cauda", "cauda_r19", CubeListBuilder.create().texOffs(574, 191).addBox(-3.5F, 0.0F, -3.0F, 7.0F, 1.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.3286F, -15.6F, 7.665F, 1.2216F, 1.1889F, 0.0F));
		osso(p, "cauda", "cauda_r20", CubeListBuilder.create().texOffs(162, 191).addBox(-4.5F, 0.0F, -3.0F, 9.0F, 1.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.7668F, -15.6F, 10.9388F, 1.4713F, 1.5262F, 0.0F));
		osso(p, "cauda", "cauda_r21", CubeListBuilder.create().texOffs(144, 184).addBox(-7.5F, 0.0F, -3.0F, 15.0F, 1.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.4557F, -15.6F, 18.3047F, -1.6508F, 1.4853F, 3.1416F));
		osso(p, "cauda", "cauda_r22", CubeListBuilder.create().texOffs(186, 184).addBox(-7.5F, 0.0F, -3.0F, 15.0F, 1.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.4207F, -15.6F, 18.3047F, -1.65F, -1.4783F, 3.1416F));
		osso(p, "cauda", "cauda_r23", CubeListBuilder.create().texOffs(192, 191).addBox(-4.5F, 0.0F, -3.0F, 9.0F, 1.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.7668F, -15.6F, 10.9388F, 1.4713F, -1.5262F, 0.0F));
		osso(p, "cauda", "cauda_r24", CubeListBuilder.create().texOffs(600, 191).addBox(-3.5F, 0.0F, -3.0F, 7.0F, 1.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.3286F, -15.6F, 7.665F, 1.2216F, -1.1889F, 0.0F));
		osso(p, "cauda", "cauda_r25", CubeListBuilder.create().texOffs(938, 191).addBox(-3.0F, 0.0F, -3.0F, 6.0F, 1.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.1485F, -20.2F, 11.8857F, 1.1587F, 1.1361F, 0.0F));
		osso(p, "cauda", "cauda_r26", CubeListBuilder.create().texOffs(626, 191).addBox(-3.5F, 0.0F, -3.0F, 7.0F, 1.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.3465F, -20.2F, 13.1649F, 1.4424F, 1.5193F, 0.0F));
		osso(p, "cauda", "cauda_r27", CubeListBuilder.create().texOffs(840, 184).addBox(-5.5F, 0.0F, -3.0F, 11.0F, 1.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.2059F, -20.2F, 16.043F, -1.6899F, 1.4721F, 3.1416F));
		osso(p, "cauda", "cauda_r28", CubeListBuilder.create().texOffs(874, 184).addBox(-5.5F, 0.0F, -3.0F, 11.0F, 1.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.1901F, -20.2F, 16.043F, -1.6898F, -1.4639F, 3.1416F));
		osso(p, "cauda", "cauda_r29", CubeListBuilder.create().texOffs(652, 191).addBox(-3.5F, 0.0F, -3.0F, 7.0F, 1.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.3465F, -20.2F, 13.1649F, 1.4424F, -1.5193F, 0.0F));
		osso(p, "cauda", "cauda_r30", CubeListBuilder.create().texOffs(962, 191).addBox(-3.0F, 0.0F, -3.0F, 6.0F, 1.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.1485F, -20.2F, 11.8857F, 1.1587F, -1.1361F, 0.0F));
		osso(p, "cauda", "cauda_r31", CubeListBuilder.create().texOffs(678, 191).addBox(-3.5F, 0.0F, -3.0F, 7.0F, 1.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.7337F, 1.8F, -2.9388F, 1.3359F, -1.1684F, -3.1416F));
		osso(p, "cauda", "cauda_r32", CubeListBuilder.create().texOffs(392, 184).addBox(-7.0F, 0.0F, -3.0F, 14.0F, 1.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.7119F, 1.8F, 3.9559F, 1.4892F, -1.5235F, -3.1416F));
		osso(p, "cauda", "cauda_r33", CubeListBuilder.create().texOffs(616, 176).addBox(-11.5F, 0.0F, -3.0F, 23.0F, 1.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.0174F, 1.8F, 19.469F, -1.597F, -1.4802F, 0.0F));
		osso(p, "cauda", "cauda_r34", CubeListBuilder.create().texOffs(674, 176).addBox(-11.5F, 0.0F, -3.0F, 23.0F, 1.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.9391F, 1.8F, 19.469F, -1.5933F, 1.4727F, 0.0F));
		osso(p, "cauda", "cauda_r35", CubeListBuilder.create().texOffs(432, 184).addBox(-7.0F, 0.0F, -3.0F, 14.0F, 1.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.7119F, 1.8F, 3.9559F, 1.4892F, 1.5235F, -3.1416F));
		osso(p, "cauda", "cauda_r36", CubeListBuilder.create().texOffs(704, 191).addBox(-3.5F, 0.0F, -3.0F, 7.0F, 1.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.7337F, 1.8F, -2.9388F, 1.3359F, 1.1684F, -3.1416F));
		osso(p, "cauda", "cauda_r37", CubeListBuilder.create().texOffs(310, 191).addBox(-4.0F, 0.0F, -3.0F, 8.0F, 1.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.6079F, 6.4F, 0.0389F, 1.2765F, -1.1904F, -3.1416F));
		osso(p, "cauda", "cauda_r38", CubeListBuilder.create().texOffs(548, 184).addBox(-6.5F, 0.0F, -3.0F, 13.0F, 1.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.4184F, 6.4F, 6.1205F, 1.4823F, -1.5264F, -3.1416F));
		osso(p, "cauda", "cauda_r39", CubeListBuilder.create().texOffs(840, 176).addBox(-10.5F, 0.0F, -3.0F, 21.0F, 1.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.8429F, 6.4F, 19.8039F, -1.6071F, -1.4857F, 0.0F));
		osso(p, "cauda", "cauda_r40", CubeListBuilder.create().texOffs(894, 176).addBox(-10.5F, 0.0F, -3.0F, 21.0F, 1.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.7781F, 6.4F, 19.8039F, -1.6039F, 1.4787F, 0.0F));
		osso(p, "cauda", "cauda_r41", CubeListBuilder.create().texOffs(586, 184).addBox(-6.5F, 0.0F, -3.0F, 13.0F, 1.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.4184F, 6.4F, 6.1205F, 1.4823F, 1.5264F, -3.1416F));
		osso(p, "cauda", "cauda_r42", CubeListBuilder.create().texOffs(338, 191).addBox(-4.0F, 0.0F, -3.0F, 8.0F, 1.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.6079F, 6.4F, 0.0389F, 1.2765F, 1.1904F, -3.1416F));
		osso(p, "cauda", "cauda_r43", CubeListBuilder.create().texOffs(730, 191).addBox(-3.5F, 0.0F, -3.0F, 7.0F, 1.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.4744F, 11.0F, 3.6821F, 1.2507F, -1.2001F, -3.1416F));
	}

	private static void parte22(Map<String, PartDefinition> p) {
		osso(p, "cauda", "cauda_r44", CubeListBuilder.create().texOffs(768, 184).addBox(-6.0F, 0.0F, -3.0F, 12.0F, 1.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.1069F, 11.0F, 8.5635F, 1.4779F, -1.5276F, -3.1416F));
		osso(p, "cauda", "cauda_r45", CubeListBuilder.create().texOffs(48, 184).addBox(-9.0F, 0.0F, -3.0F, 18.0F, 1.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.6578F, 11.0F, 19.5466F, -1.6238F, -1.4881F, 0.0F));
		osso(p, "cauda", "cauda_r46", CubeListBuilder.create().texOffs(96, 184).addBox(-9.0F, 0.0F, -3.0F, 18.0F, 1.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.6072F, 11.0F, 19.5466F, -1.6216F, 1.4812F, 0.0F));
		osso(p, "cauda", "cauda_r47", CubeListBuilder.create().texOffs(804, 184).addBox(-6.0F, 0.0F, -3.0F, 12.0F, 1.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.1069F, 11.0F, 8.5635F, 1.4779F, 1.5276F, -3.1416F));
		osso(p, "cauda", "cauda_r48", CubeListBuilder.create().texOffs(756, 191).addBox(-3.5F, 0.0F, -3.0F, 7.0F, 1.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.4744F, 11.0F, 3.6821F, 1.2507F, 1.2001F, -3.1416F));
		osso(p, "cauda", "cauda_r49", CubeListBuilder.create().texOffs(782, 191).addBox(-3.5F, 0.0F, -3.0F, 7.0F, 1.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.3286F, 15.6F, 7.665F, 1.2216F, -1.1889F, -3.1416F));
		osso(p, "cauda", "cauda_r50", CubeListBuilder.create().texOffs(222, 191).addBox(-4.5F, 0.0F, -3.0F, 9.0F, 1.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.7668F, 15.6F, 10.9388F, 1.4713F, -1.5262F, -3.1416F));
		osso(p, "cauda", "cauda_r51", CubeListBuilder.create().texOffs(228, 184).addBox(-7.5F, 0.0F, -3.0F, 15.0F, 1.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.4557F, 15.6F, 18.3047F, -1.6508F, -1.4853F, 0.0F));
		osso(p, "cauda", "cauda_r52", CubeListBuilder.create().texOffs(270, 184).addBox(-7.5F, 0.0F, -3.0F, 15.0F, 1.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.4207F, 15.6F, 18.3047F, -1.65F, 1.4783F, 0.0F));
		osso(p, "cauda", "cauda_r53", CubeListBuilder.create().texOffs(252, 191).addBox(-4.5F, 0.0F, -3.0F, 9.0F, 1.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.7668F, 15.6F, 10.9388F, 1.4713F, 1.5262F, -3.1416F));
		osso(p, "cauda", "cauda_r54", CubeListBuilder.create().texOffs(808, 191).addBox(-3.5F, 0.0F, -3.0F, 7.0F, 1.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.3286F, 15.6F, 7.665F, 1.2216F, 1.1889F, -3.1416F));
		osso(p, "cauda", "cauda_r55", CubeListBuilder.create().texOffs(986, 191).addBox(-3.0F, 0.0F, -3.0F, 6.0F, 1.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.1485F, 20.2F, 11.8857F, 1.1587F, -1.1361F, -3.1416F));
		osso(p, "cauda", "cauda_r56", CubeListBuilder.create().texOffs(834, 191).addBox(-3.5F, 0.0F, -3.0F, 7.0F, 1.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.3465F, 20.2F, 13.1649F, 1.4424F, -1.5193F, -3.1416F));
		osso(p, "cauda", "cauda_r57", CubeListBuilder.create().texOffs(908, 184).addBox(-5.5F, 0.0F, -3.0F, 11.0F, 1.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.2059F, 20.2F, 16.043F, -1.6899F, -1.4721F, 0.0F));
		osso(p, "cauda", "cauda_r58", CubeListBuilder.create().texOffs(942, 184).addBox(-5.5F, 0.0F, -3.0F, 11.0F, 1.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.1901F, 20.2F, 16.043F, -1.6898F, 1.4639F, 0.0F));
		osso(p, "cauda", "cauda_r59", CubeListBuilder.create().texOffs(860, 191).addBox(-3.5F, 0.0F, -3.0F, 7.0F, 1.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.3465F, 20.2F, 13.1649F, 1.4424F, 1.5193F, -3.1416F));
		osso(p, "cauda", "cauda_r60", CubeListBuilder.create().texOffs(0, 198).addBox(-3.0F, 0.0F, -3.0F, 6.0F, 1.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.1485F, 20.2F, 11.8857F, 1.1587F, 1.1361F, -3.1416F));
	}

	@Override
	public void setupAnim(T entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
	}

	@Override
	public void renderToBuffer(PoseStack poseStack, VertexConsumer vertexConsumer, int packedLight, int packedOverlay, int rgb) {
		pescador.render(poseStack, vertexConsumer, packedLight, packedOverlay, rgb);
	}
}