package se.frejaware.client.Datagen.Recipe;

import net.fabricmc.fabric.api.datagen.v1.provider.FabricBrewingProvider;
import net.minecraft.data.recipes.RecipeOutput;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.alchemy.Potions;
import se.frejaware.Blocks.FBlocks;
import se.frejaware.Shared.FPotions;

public class BrewingProvider extends FabricBrewingProvider {
	public BrewingProvider(RecipeOutput output) {
		super(output);
	}

	@Override
	protected void buildMixes() {
		buildStartMix(FBlocks.FROSTBLOOM.asItem(), FPotions.FROST_RESISTANCE_POTION);
		buildMix(FPotions.FROST_RESISTANCE_POTION, Items.REDSTONE, FPotions.FROST_RESISTANCE_POTION_LONG);
		buildMix(FPotions.FROST_RESISTANCE_POTION, Items.GLOWSTONE, FPotions.FROST_RESISTANCE_POTION_STRONG);

		buildStartMix(FBlocks.REGENERATION_ROSE.asItem(), Potions.REGENERATION);
	}
}