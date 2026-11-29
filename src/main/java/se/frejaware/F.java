package se.frejaware;

import net.fabricmc.api.ModInitializer;

import net.minecraft.resources.Identifier;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import se.frejaware.Blocks.FBlockEntityTypes;
import se.frejaware.Shared.*;
import se.frejaware.Blocks.Custom.Golem.FSkullBlockEntityTypes;
import se.frejaware.Blocks.FBlocks;
import se.frejaware.Entities.FEntityTypes;
import se.frejaware.Items.FItems;
import se.frejaware.Shared.FAttachments;
import se.frejaware.Shared.FColdLogic;
import se.frejaware.WorldGen.Biomes.FBiomeModifications;
import se.frejaware.WorldGen.Features.Custom.FFeatureTypes;
import se.frejaware.WorldGen.Structures.Custom.FStructureTypes;

public class F implements ModInitializer {
	public static final String MOD_ID = "frejaware";
	public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

	@Override
	public void onInitialize() {
		FBlocks.init();
		FBlockEntityTypes.init();
		FSkullBlockEntityTypes.register();

		FEntityTypes.init();

		FItems.init();

		FAttachments.init();
		FColdLogic.init();
		FDataComponents.init();
		FLootTables.init();
		FMobEffects.init();
		FParticles.init();
		FPotions.init();
		FSounds.init();

		FFeatureTypes.register();
		FBiomeModifications.init();

		FStructureTypes.init();

		FCreativeTabs.init();

		LOGGER.info("Frejaware Initialized");
	}

	public static Identifier id(String path) {
		return Identifier.fromNamespaceAndPath(MOD_ID, path);
	}
}