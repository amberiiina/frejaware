package se.frejaware.WorldGen.Features.Custom;

import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import se.frejaware.F;

public class FFeatureTypes {
	public static void register() {
		Registry.register(BuiltInRegistries.FEATURE_TYPE, F.id("rose_quartz_ore_vein"), FRoseQuartzOreFeature.CODEC);
		Registry.register(BuiltInRegistries.FEATURE_TYPE, F.id("template_mushroom"), FTemplateMushroomFeature.CODEC);
	}
}