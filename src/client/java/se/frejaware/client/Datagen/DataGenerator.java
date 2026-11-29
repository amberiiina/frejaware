package se.frejaware.client.Datagen;

import net.fabricmc.fabric.api.datagen.v1.DataGeneratorEntrypoint;
import net.fabricmc.fabric.api.datagen.v1.FabricDataGenerator;
import net.minecraft.core.RegistrySetBuilder;
import net.minecraft.core.registries.Registries;
import se.frejaware.Blocks.FBlockStateProviders;
import se.frejaware.Blocks.FPaintings;
import se.frejaware.Items.FEnchantments;
import se.frejaware.Items.FTrimMaterials;
import se.frejaware.WorldGen.Biomes.FBiomeBootstrap;
import se.frejaware.WorldGen.Features.FFeatures;
import se.frejaware.WorldGen.Features.FPlacedFeatures;
import se.frejaware.WorldGen.Structures.FPools;
import se.frejaware.WorldGen.Structures.FStructureSets;
import se.frejaware.WorldGen.Structures.FStructures;
import se.frejaware.client.Datagen.Blocks.BlockLootTableProvider;
import se.frejaware.client.Datagen.Blocks.BlockTagProvider;
import se.frejaware.client.Datagen.Trims.FTrimAtlasProvider;
import se.frejaware.client.Datagen.Trims.FTrimItemProvider;
import se.frejaware.client.Datagen.ModelsAndLang.LanguageProvider;
import se.frejaware.client.Datagen.ModelsAndLang.ModelProvider;
import se.frejaware.client.Datagen.Recipe.RecipeProvider;
import se.frejaware.client.Datagen.Entities.EntityLootTableProvider;
import se.frejaware.client.Datagen.Entities.EntityTypeTagProvider;
import se.frejaware.client.Datagen.Items.ItemTagProvider;
import se.frejaware.client.Datagen.Tags.BiomeTagsProvider;
import se.frejaware.client.Datagen.Tags.PaintingTagsProvider;

public class DataGenerator implements DataGeneratorEntrypoint {
	@Override
	public void onInitializeDataGenerator(FabricDataGenerator fabricDataGenerator) {
		try {
			FabricDataGenerator.Pack pack = fabricDataGenerator.createPack();

			pack.addProvider(BlockLootTableProvider::new);
			pack.addProvider(BlockTagProvider::new);

			pack.addProvider(EntityLootTableProvider::new);
			pack.addProvider(EntityTypeTagProvider::new);

			pack.addProvider(ItemTagProvider::new);

			pack.addProvider(LanguageProvider::new);
			pack.addProvider(ModelProvider::new);

			pack.addProvider(RecipeProvider::new);

			pack.addProvider(BiomeTagsProvider::new);
			pack.addProvider(PaintingTagsProvider::new);

			pack.addProvider((FabricDataGenerator.Pack.Factory<FTrimAtlasProvider>) FTrimAtlasProvider::new);
			pack.addProvider((FabricDataGenerator.Pack.Factory<FTrimItemProvider>) FTrimItemProvider::new);

			pack.addProvider(AdvancementProvider::new);
			pack.addProvider(DynamicRegistryProvider::new);
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	@Override
	public void buildRegistry(RegistrySetBuilder registryBuilder) {
		registryBuilder.add(Registries.TRIM_MATERIAL, FTrimMaterials::bootstrap);

		registryBuilder.add(Registries.FEATURE, FFeatures::configure);
		registryBuilder.add(Registries.PLACED_FEATURE, FPlacedFeatures::configure);
		registryBuilder.add(Registries.BIOME, FBiomeBootstrap::bootstrap);

		registryBuilder.add(Registries.STRUCTURE, FStructures::bootstrap);
		registryBuilder.add(Registries.STRUCTURE_SET, FStructureSets::bootstrap);
		registryBuilder.add(Registries.TEMPLATE_POOL, FPools::bootstrap);

		registryBuilder.add(Registries.PAINTING_VARIANT, FPaintings::bootstrap);

		registryBuilder.add(Registries.BLOCK_STATE_PROVIDER, FBlockStateProviders::bootstrap);

		registryBuilder.add(Registries.ENCHANTMENT, FEnchantments::bootstrap);
	}
}
