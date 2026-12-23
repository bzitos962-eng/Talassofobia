package net.mcreator.talassofobiateste.mixin;

import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import net.minecraft.client.model.HierarchicalModel;
import net.minecraft.client.model.geom.ModelPart;

/** O jogo procura cada osso animado no modelo inteiro, a cada quadro. Com centenas de cubos isso pesa muito: aqui ele guarda o que ja achou. So nos bichos do mod. */
@Mixin(HierarchicalModel.class)
public abstract class OssosMemorizadosMixin {
	@Unique
	private Map<String, Optional<ModelPart>> talassofobia$ossos;

	@Inject(method = "getAnyDescendantWithName", at = @At("HEAD"), cancellable = true)
	private void talassofobia$usarGuardado(String nome, CallbackInfoReturnable<Optional<ModelPart>> c) {
		Optional<ModelPart> osso = talassofobia$ossos == null ? null : talassofobia$ossos.get(nome);
		if (osso != null)
			c.setReturnValue(osso);
	}

	@Inject(method = "getAnyDescendantWithName", at = @At("RETURN"))
	private void talassofobia$guardar(String nome, CallbackInfoReturnable<Optional<ModelPart>> c) {
		if (!getClass().getName().startsWith("net.mcreator.talassofobiateste."))
			return;
		if (talassofobia$ossos == null)
			talassofobia$ossos = new HashMap<>();
		talassofobia$ossos.putIfAbsent(nome, c.getReturnValue());
	}
}