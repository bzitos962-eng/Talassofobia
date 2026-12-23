package net.mcreator.talassofobiateste.mecanica;

import java.util.List;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.mojang.math.Axis;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Font;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.renderer.LightTexture;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.Sheets;
import net.minecraft.client.renderer.entity.EntityRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.client.resources.model.ModelResourceLocation;
import net.minecraft.core.component.DataComponents;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.FormattedText;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.FormattedCharSequence;
import net.minecraft.util.Mth;
import net.minecraft.world.inventory.InventoryMenu;
import net.minecraft.world.item.ItemDisplayContext;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.component.CustomData;
import net.minecraft.world.phys.EntityHitResult;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.ClientTickEvent;
import net.neoforged.neoforge.client.event.EntityRenderersEvent;
import net.neoforged.neoforge.client.event.ModelEvent;

/** Desenha o barco e, em cada nicho do armario, a prova guardada ou a sombra da que falta, com o nome na plaquinha. */
public class BarcoDesenho extends EntityRenderer<Barco> {
	private static final ModelLayerLocation CAMADA = new ModelLayerLocation(Barco.ID, "main");
	private static final ResourceLocation TEXTURA = ResourceLocation.fromNamespaceAndPath("talassofobia_teste", "textures/entities/barco.png");
	private static final ModelResourceLocation RADINHO = radinho("radinho"), RADINHO_LIGADO = radinho("radinho_ligado");
	private final ModelPart barco;

	public BarcoDesenho(EntityRendererProvider.Context c) {
		super(c);
		barco = c.bakeLayer(CAMADA);
	}

	private static ModelResourceLocation radinho(String n) {
		return ModelResourceLocation.standalone(ResourceLocation.fromNamespaceAndPath("talassofobia_mundo", "block/" + n));
	}

	@EventBusSubscriber(value = Dist.CLIENT, bus = EventBusSubscriber.Bus.MOD)
	public static class Registro {
		@SubscribeEvent
		public static void modelos(ModelEvent.RegisterAdditional event) {
			event.register(RADINHO);
			event.register(RADINHO_LIGADO);
		}

		@SubscribeEvent
		public static void camada(EntityRenderersEvent.RegisterLayerDefinitions event) {
			event.registerLayerDefinition(CAMADA, ModelBarco::createBodyLayer);
		}

		@SubscribeEvent
		public static void desenho(EntityRenderersEvent.RegisterRenderers event) {
			event.registerEntityRenderer(Barco.TIPO, BarcoDesenho::new);
		}
	}

	@EventBusSubscriber(Dist.CLIENT)
	public static class Legenda {
		@SubscribeEvent
		public static void olhando(ClientTickEvent.Post event) {
			Minecraft mc = Minecraft.getInstance();
			if (mc.player != null && mc.player.tickCount > 300 && mc.hitResult instanceof EntityHitResult h && h.getEntity() instanceof Barco b) {
				int i = Barco.nicho(h.getLocation().subtract(b.position()));
				if (i >= 0)
					mc.player.displayClientMessage(b.legenda(mc.player, i), true);
			}
		}
	}

	/** pinta tudo de uma cor so, meio transparente: vira a sombra do objeto */
	private record Sombra(VertexConsumer b, int forca) implements VertexConsumer {
		public VertexConsumer addVertex(float x, float y, float z) {
			b.addVertex(x, y, z).setColor(70, 150, 170, forca);
			return this;
		}

		public VertexConsumer setColor(int r, int g, int bl, int a) {
			return this;
		}

		public VertexConsumer setUv(float u, float v) {
			b.setUv(u, v);
			return this;
		}

		public VertexConsumer setUv1(int u, int v) {
			b.setUv1(u, v);
			return this;
		}

		public VertexConsumer setUv2(int u, int v) {
			b.setUv2(u, v);
			return this;
		}

		public VertexConsumer setNormal(float x, float y, float z) {
			b.setNormal(x, y, z);
			return this;
		}
	}

	@Override
	public void render(Barco e, float yaw, float parte, PoseStack p, MultiBufferSource b, int luz) {
		if (e.escondido())
			return;
		p.pushPose();
		if (!e.viajando())
			Chegada.Tela.mover(p, e.getPosition(parte));                             // na cena de chegada ele aparece vindo do mar
		desenhar(e, parte, p, b, luz);
		p.popPose();
	}

	private void desenhar(Barco e, float parte, PoseStack p, MultiBufferSource b, int luz) {
		p.pushPose();
		p.scale(-1, -1, 1);
		p.translate(0, -1.5F, 0);
		barco.render(p, b.getBuffer(RenderType.entityCutoutNoCull(TEXTURA)), luz, OverlayTexture.NO_OVERLAY);
		p.popPose();
		if (entityRenderDispatcher.distanceToSqr(e) > 24 * 24)
			return;
		Minecraft mc = Minecraft.getInstance();
		p.pushPose();                                                          // radinho em cima do armario, virado para o jogador (modelo/gerar_radinho.py)
		p.translate(Barco.RADINHO_X / 16, Barco.RADINHO_Y / 16, Barco.RADINHO_Z / 16);
		p.mulPose(Axis.YP.rotationDegrees(90));
		p.scale(0.6F, 0.6F, 0.6F);
		p.translate(-0.5F, 0, -0.5F);
		mc.getBlockRenderer().getModelRenderer().renderModel(p.last(), b.getBuffer(Sheets.cutoutBlockSheet()), null, mc.getModelManager().getModel(e.falando() && e.tickCount % 10 < 8 ? RADINHO_LIGADO : RADINHO), 1, 1, 1, luz, OverlayTexture.NO_OVERLAY);
		p.popPose();
		Font f = getFont();
		float pulsa = 0.5F + 0.5F * Mth.sin((e.tickCount + parte) * 0.09F);
		int claro = Math.max(luz, LightTexture.pack(11, 0));
		for (int i = 0; i < Provas.LISTA.size(); i++) {
			String bicho = Provas.LISTA.get(i);
			float z = Barco.Z0 + Barco.LARGURA * (i % 4 + 0.5F), chao = i < 4 ? 28 : 12;
			if (bicho.equals("mergulhador"))
				coisa(p, b, e, new ItemStack(Aparelhos.PLACA), z, chao + 9.6F, 0.62F, e.tem(bicho, "placa"), pulsa, claro);
			else {
				boolean fita = bicho.equals("leviata");
				for (String prova : new String[]{"foto", "radar"}) {
					p.pushPose();
					p.translate(18.5F / 16, (chao + (fita ? 11.2F : 9.8F)) / 16, (z + (prova.equals("foto") ? -2.75F : 2.75F)) / 16);
					p.mulPose(Axis.YP.rotationDegrees(-90));
					p.scale(0.43F, 0.43F, 0.43F);
					if (e.tem(bicho, prova)) {
						ItemStack papel = new ItemStack(prova.equals("foto") ? Fotografia.FOTO : Aparelhos.LEITURA);
						CompoundTag d = prova.equals("foto") ? e.guardadas().getCompound(bicho + "_foto") : new CompoundTag();
						d.putString("bicho", bicho);
						papel.set(DataComponents.CUSTOM_DATA, CustomData.of(d));
						Minecraft.getInstance().getItemRenderer().renderStatic(papel, ItemDisplayContext.NONE, claro, OverlayTexture.NO_OVERLAY, p, b, e.level(), 0);
					} else
						CameraCliente.fantasma(p, b, (int) (60 + 60 * pulsa), Component.translatable("barco.talassofobia.parte." + prova));
					p.popPose();
				}
				if (fita)
					coisa(p, b, e, new ItemStack(Aparelhos.FITA), z, chao + 6.1F, 0.34F, e.tem(bicho, "som"), pulsa, claro);
			}
			texto(p, b, f, Component.literal(e.nome(bicho).getString()), z, chao + 2, 0.0098F, 66, e.faltam(bicho).isEmpty() ? 0x0C3A10 : 0x1C0E06, LightTexture.pack(12, 15));
		}
		texto(p, b, f, Component.translatable("barco.talassofobia.letreiro", e.quantas(), Provas.TOTAL), Barco.Z0 + 2 * Barco.LARGURA, 47, 0.026F, 200, 0xF0E2B8, LightTexture.FULL_BRIGHT);
	}

	/** objeto no nicho, ou a sombra dele enquanto falta */
	private static void coisa(PoseStack p, MultiBufferSource b, Barco e, ItemStack s, float z, float y, float tam, boolean tem, float pulsa, int luz) {
		p.pushPose();
		p.translate(17.5F / 16, y / 16, z / 16);
		p.mulPose(Axis.YP.rotationDegrees(-90));
		p.scale(tam, tam, tam);
		Minecraft.getInstance().getItemRenderer().renderStatic(s, ItemDisplayContext.NONE, tem ? luz : LightTexture.FULL_BRIGHT, OverlayTexture.NO_OVERLAY, p,
				tem ? b : tipo -> new Sombra(b.getBuffer(RenderType.entityTranslucent(InventoryMenu.BLOCK_ATLAS)), (int) (70 + 70 * pulsa)), e.level(), 0);
		p.popPose();
	}

	private static void texto(PoseStack p, MultiBufferSource b, Font f, FormattedText t, float z, float y, float tam, int largura, int cor, int luz) {
		List<FormattedCharSequence> linhas = f.split(t, largura);
		p.pushPose();
		p.translate((y > 44 ? 13.9F : 12.9F) / 16, y / 16, z / 16);
		p.mulPose(Axis.YP.rotationDegrees(-90));
		p.scale(tam, -tam, tam);
		for (int i = 0; i < linhas.size(); i++)
			f.drawInBatch(linhas.get(i), -f.width(linhas.get(i)) / 2F, (i - linhas.size() / 2F) * 9 + 0.5F, cor, false, p.last().pose(), b, Font.DisplayMode.POLYGON_OFFSET, 0, luz);
		p.popPose();
	}

	@Override
	public ResourceLocation getTextureLocation(Barco e) {
		return TEXTURA;
	}
}