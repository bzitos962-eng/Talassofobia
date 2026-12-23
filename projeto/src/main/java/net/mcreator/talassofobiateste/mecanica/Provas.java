package net.mcreator.talassofobiateste.mecanica;

import java.util.List;

import net.minecraft.ChatFormatting;
import net.minecraft.core.component.DataComponents;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MutableComponent;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.component.CustomData;

/** O que cada nicho do armario pede. Todo bicho: foto e radar. O Leviata tambem o som. O ultimo nicho e do mergulhador: a placa 017. */
public class Provas {
	public static final List<String> LISTA = List.of("leviata", "lula_gigante", "tubarao", "lula", "enguia", "agua_viva", "pescador", "mergulhador");
	public static final int TOTAL = LISTA.stream().mapToInt(b -> partes(b).size()).sum();

	public static List<String> partes(String bicho) {
		return switch (bicho) {
			case "leviata" -> List.of("foto", "radar", "som");
			case "mergulhador" -> List.of("placa");
			default -> List.of("foto", "radar");
		};
	}

	public static MutableComponent nome(String bicho) {
		return Fotografia.t("nome." + bicho).withStyle(ChatFormatting.GOLD);
	}

	/** "foto, radar e som", so com as partes dadas */
	public static MutableComponent lista(List<String> partes) {
		MutableComponent c = Component.empty();
		for (int i = 0; i < partes.size(); i++)
			c.append(i == 0 ? "" : ", ").append(Component.translatable("barco.talassofobia.parte." + partes.get(i)));
		return c;
	}

	/** para testar: da todas as provas de um bicho, como se ele tivesse sido fotografado e captado */
	static int dar(ServerPlayer j, String bicho) {
		if (!LISTA.contains(bicho))
			return 0;
		for (String parte : partes(bicho)) {
			ItemStack p = new ItemStack(switch (parte) {
				case "foto" -> Fotografia.FOTO;
				case "radar" -> Aparelhos.LEITURA;
				case "som" -> Aparelhos.FITA;
				default -> Aparelhos.PLACA;
			});
			if (parte.equals("foto") || parte.equals("radar")) {
				CompoundTag d = new CompoundTag();
				d.putString("bicho", bicho);
				p.set(DataComponents.CUSTOM_DATA, CustomData.of(d));
			}
			j.getInventory().placeItemBackInInventory(p);
			conseguir(j, bicho, parte);
		}
		return 1;
	}

	/** o jogador conseguiu uma parte da prova; com todas, o bicho esta registrado e pode ser contado ao capitao */
	static void conseguir(ServerPlayer j, String bicho, String parte) {
		var d = Eventos.dados(j.server);
		if (!Eventos.nomes().contains(bicho) || d.estado.getInt(bicho) != 0)
			return;
		var tem = d.estado.getCompound("_partes");
		tem.putBoolean(bicho + "_" + parte, true);
		d.estado.put("_partes", tem);
		d.setDirty();
		List<String> faltam = partes(bicho).stream().filter(p -> !tem.getBoolean(bicho + "_" + p)).toList();
		if (faltam.isEmpty())
			Capitao.achar(j, bicho);
		else
			j.sendSystemMessage(Component.translatable("barco.talassofobia.ainda", nome(bicho), lista(faltam)));
	}
}