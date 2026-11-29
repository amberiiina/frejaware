package se.frejaware.WorldGen.Biomes;

import net.fabricmc.fabric.api.biome.v1.BiomeModifications;
import net.fabricmc.fabric.api.biome.v1.BiomeSelectors;
import net.minecraft.world.level.biome.Biomes;
import net.minecraft.world.level.levelgen.GenerationStep;
import se.frejaware.WorldGen.Features.FPlacedFeatures;

public class FBiomeModifications {
	public static void init() {
		BiomeModifications.addFeature(BiomeSelectors.includeByKey(Biomes.SMALL_END_ISLANDS, Biomes.END_MIDLANDS, Biomes.END_HIGHLANDS, Biomes.END_BARRENS),
				GenerationStep.Decoration.UNDERGROUND_ORES, FPlacedFeatures.ROSE_QUARTZ_ORE_VEIN);

		BiomeModifications.addFeature(BiomeSelectors.includeByKey(Biomes.CHERRY_GROVE), GenerationStep.Decoration.VEGETAL_DECORATION, FPlacedFeatures.PEAR_TREE_CHERRY);

		BiomeModifications.addFeature(BiomeSelectors.includeByKey(Biomes.DESERT), GenerationStep.Decoration.VEGETAL_DECORATION, FPlacedFeatures.DESERT_CACTUS_FLOWERS);
		BiomeModifications.addFeature(BiomeSelectors.includeByKey(Biomes.DESERT), GenerationStep.Decoration.VEGETAL_DECORATION, FPlacedFeatures.DESERT_ROCKS);
		BiomeModifications.addFeature(BiomeSelectors.includeByKey(Biomes.DESERT), GenerationStep.Decoration.VEGETAL_DECORATION, FPlacedFeatures.DESERT_SUCCULENTS);
		BiomeModifications.addFeature(BiomeSelectors.includeByKey(Biomes.DESERT), GenerationStep.Decoration.VEGETAL_DECORATION, FPlacedFeatures.DESERT_COARSE_SAND_PATCH);
		BiomeModifications.addFeature(BiomeSelectors.includeByKey(Biomes.DESERT), GenerationStep.Decoration.VEGETAL_DECORATION, FPlacedFeatures.DESERT_YELLOW_SAND_PATCH);
		BiomeModifications.addFeature(BiomeSelectors.includeByKey(Biomes.DESERT), GenerationStep.Decoration.VEGETAL_DECORATION, FPlacedFeatures.DESERT_GRAY_SAND_PATCH);
		BiomeModifications.addFeature(BiomeSelectors.includeByKey(Biomes.DESERT), GenerationStep.Decoration.VEGETAL_DECORATION, FPlacedFeatures.DESERT_PINK_SAND_PATCH);

		BiomeModifications.addFeature(BiomeSelectors.includeByKey(Biomes.BEACH), GenerationStep.Decoration.VEGETAL_DECORATION, FPlacedFeatures.BEACH_SEASHELLS);
	}
}