package se.frejaware.client.Datagen.Trims;

import se.frejaware.F;

import java.util.List;
import java.util.Set;

public class FTrimConfig {
	public record TrimMat(String name, int color, String ingredientItem, Set<String> darkerOnArmor) {
		public boolean hasDarker() {
			return !darkerOnArmor.isEmpty();
		}
	}

	public static final List<TrimMat> MATERIALS = List.of(
			new TrimMat("rose_quartz", 0xD3639B, F.MOD_ID + ":rose_quarts_shard", Set.of()),
			new TrimMat("aquamarine", 0x4D80C4, F.MOD_ID + ":aquamarine_shard", Set.of())
	);

	public static final List<VanillaArmor> ARMORS = List.of(
			new VanillaArmor("leather", "leather"),
			new VanillaArmor("chainmail", "chainmail"),
			new VanillaArmor("iron", "iron"),
			new VanillaArmor("golden", "gold"),
			new VanillaArmor("diamond", "diamond"),
			new VanillaArmor("netherite", "netherite"),
			new VanillaArmor("copper", "copper"),
			new VanillaArmor("turtle", "turtle")
	);

	public record VanillaArmor(String itemPrefix, String equipmentId) {}

	public static final List<String> SLOTS = List.of("helmet", "chestplate", "leggings", "boots");

	private FTrimConfig() {}
}