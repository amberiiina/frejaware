package se.frejaware.client.Datagen.Items;

import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricTagsProvider;
import net.fabricmc.fabric.api.tag.convention.v2.ConventionalItemTags;
import net.minecraft.core.HolderLookup;
import net.minecraft.references.ItemIds;
import net.minecraft.tags.BlockItemTags;
import net.minecraft.tags.ItemTags;
import se.frejaware.Blocks.FBlockItemIds;
import se.frejaware.Items.FItemIds;
import se.frejaware.Tags.FItemTags;

import java.util.concurrent.CompletableFuture;

public class ItemTagProvider extends FabricTagsProvider.ItemTagsProvider {
	public ItemTagProvider(FabricPackOutput output, CompletableFuture<HolderLookup.Provider> registryLookupFuture) {
		super(output, registryLookupFuture);
	}

	@Override
	protected void addTags(HolderLookup.Provider registries) {
		// MOLLY
		builder(ItemTags.DECORATED_POT_INGREDIENTS)
				.add(FItemIds.BUTTERFLY_POTTERY_SHERD);
		builder(ItemTags.DECORATED_POT_SHERDS)
				.add(FItemIds.BUTTERFLY_POTTERY_SHERD);

		builder(ItemTags.CREEPER_DROP_MUSIC_DISCS)
				.add(FItemIds.MUSIC_DISC_RYM)
				.add(FItemIds.MUSIC_DISC_GFF);

		// VANILLA BLOCK VARIANTS
		builder(ItemTags.SAND)
				.add(FBlockItemIds.COARSE_SAND)
				.add(FBlockItemIds.YELLOW_SAND)
				.add(FBlockItemIds.GRAY_SAND)
				.add(FBlockItemIds.PINK_SAND);
		builder(ItemTags.SMELTS_TO_GLASS)
				.add(FBlockItemIds.COARSE_SAND);

		// BLOM
		builder(FItemTags.POT_FLOWERS)
				.add(FBlockItemIds.WHITE_ORCHID)
				.add(FBlockItemIds.YELLOW_TULIP)
				.add(FBlockItemIds.WHITE_HIBISCUS)
				.add(FBlockItemIds.YELLOW_HIBISCUS)

				.add(FBlockItemIds.WHITE_CROCUS)
				.add(FBlockItemIds.LILAC_CROCUS)
				.add(FBlockItemIds.PURPLE_CROCUS)
				.add(FBlockItemIds.LILY_OF_THE_GLADE)

				.add(FBlockItemIds.FROSTBLOOM)
				.add(FBlockItemIds.SNOWBELL)

				.add(FBlockItemIds.WHITE_ALLIUM)
				.add(FBlockItemIds.PINK_CARNATION)
				.add(FBlockItemIds.WHITE_CARNATION)
				.add(FBlockItemIds.CORAL_CARNATION)
				.add(FBlockItemIds.VIOLET_CARNATION)
				.add(FBlockItemIds.YELLOW_CARNATION)
				.add(FBlockItemIds.PINK_CORNFLOWER)
				.add(FBlockItemIds.WHITE_CORNFLOWER)
				.add(FBlockItemIds.REGENERATION_ROSE);
		builder(FItemTags.NON_POT_FLOWERS)
				.add(FBlockItemIds.WHITE_CACTUS_FLOWER)
				.add(FBlockItemIds.YELLOW_CACTUS_FLOWER);
		builder(FItemTags.CROCUSES)
				.add(FBlockItemIds.WHITE_CROCUS)
				.add(FBlockItemIds.LILAC_CROCUS)
				.add(FBlockItemIds.PURPLE_CROCUS);

		builder(ConventionalItemTags.FLOWERS)
				.addTag(FItemTags.POT_FLOWERS)
				.addTag(FItemTags.NON_POT_FLOWERS);
		builder(ConventionalItemTags.SMALL_FLOWERS)
				.addTag(FItemTags.POT_FLOWERS);
		builder(ItemTags.BEE_FOOD)
				.addTag(FItemTags.POT_FLOWERS);

		// ARCTIC
		builder(ItemTags.SULFUR_CUBE_ARCHETYPE_SLOW_BOUNCY)
				.add(FBlockItemIds.AQUAMARINE_BLOCK);
		builder(ItemTags.TRIM_MATERIALS)
				.add(FItemIds.AQUAMARINE_SHARD);

		// FOOD
		builder(ItemTags.CHICKEN_FOOD)
				.add(FBlockItemIds.PINEAPPLE_CROP);
		builder(ItemTags.PARROT_FOOD)
				.add(FBlockItemIds.PINEAPPLE_CROP);
		builder(ItemTags.VILLAGER_PLANTABLE_SEEDS)
				.add(FBlockItemIds.PINEAPPLE_CROP);
		builder(ItemTags.VILLAGER_PICKS_UP)
				.add(FItemIds.PINEAPPLE);

		builder(ConventionalItemTags.FOODS)
				.add(FBlockItemIds.BLUEBERRY_CROP)
				.add(FBlockItemIds.BLACKBERRY_CROP)
				.add(FBlockItemIds.PINKBERRY_CROP)
				.add(FBlockItemIds.BLOWBERRY_CROP)
				.add(FItemIds.BERRY_JUICE_BOTTLE)
				.add(FItemIds.JAM)
				.add(FItemIds.JAM_BLEND)

				.add(FItemIds.PEAR)
				.add(FItemIds.GOLDEN_PEAR)
				.add(FItemIds.ENCHANTED_GOLDEN_PEAR)
				.add(FItemIds.CHERRY)
				.add(FItemIds.ORANGE)
				.add(FItemIds.BANANA)
				.add(FItemIds.SAFFRON)
				.add(FItemIds.SAFFRON_MILK_BOTTLE)
				.add(FItemIds.PINEAPPLE)
				.add(FItemIds.MARMALADE)

				.add(FItemIds.MILK_BOTTLE)
				.add(FItemIds.MILKSHAKE_BOTTLE)
				.add(FItemIds.ICE_CREAM)

				.add(FItemIds.COCOA_BUTTER)
				.add(FItemIds.CHOCOLATE)
				.add(FItemIds.CHOCOLATE_BAR)
				.add(FItemIds.CHOCOLATE_DIPPED_PEAR)
				.add(FItemIds.CHOCOLATE_BOTTLE)
				.add(FItemIds.CHOCOLATE_ICE_CREAM)

				.add(FItemIds.FRUIT_SALAD)
				.add(FItemIds.PANCAKE)
				.add(FItemIds.SWEDISH_PANCAKE)
				.add(FItemIds.TOAST)
				.add(FItemIds.MARMALADE_TOAST)
				.add(FItemIds.JAM_TOAST)
				.add(FItemIds.HAM_SANDWICH)

				.add(FItemIds.SMOKED_HAM);

		builder(ConventionalItemTags.BERRY_FOODS)
				.add(FBlockItemIds.BLUEBERRY_CROP)
				.add(FBlockItemIds.BLACKBERRY_CROP)
				.add(FBlockItemIds.PINKBERRY_CROP)
				.add(FBlockItemIds.BLOWBERRY_CROP);
		builder(ConventionalItemTags.BREAD_FOODS)
				.add(FItemIds.TOAST)
				.add(FItemIds.MARMALADE_TOAST)
				.add(FItemIds.JAM_TOAST)
				.add(FItemIds.HAM_SANDWICH);
		builder(ConventionalItemTags.CANDY_FOODS)
				.add(FItemIds.MILKSHAKE_BOTTLE)
				.add(FItemIds.COCOA_BUTTER)
				.add(FItemIds.CHOCOLATE)
				.add(FItemIds.CHOCOLATE_BAR)
				.add(FItemIds.ICE_CREAM)
				.add(FItemIds.CHOCOLATE_ICE_CREAM);
		builder(ConventionalItemTags.COOKED_MEAT_FOODS)
				.add(FItemIds.SMOKED_HAM)
				.add(FItemIds.HAM_SANDWICH);
		builder(ConventionalItemTags.FRUIT_FOODS)
				.add(FItemIds.PEAR)
				.add(FItemIds.GOLDEN_PEAR)
				.add(FItemIds.ENCHANTED_GOLDEN_PEAR)
				.add(FItemIds.CHERRY)
				.add(FItemIds.ORANGE)
				.add(FItemIds.BANANA)
				.add(FItemIds.PINEAPPLE)
				.add(FItemIds.FRUIT_SALAD);
		builder(ConventionalItemTags.GOLDEN_FOODS)
				.add(FItemIds.GOLDEN_PEAR)
				.add(FItemIds.ENCHANTED_GOLDEN_PEAR)
				.add(FItemIds.SAFFRON_MILK_BOTTLE);

		builder(FItemTags.FRUIT_SALAD_INGREDIENTS)
				.add(ItemIds.APPLE)
				.add(ItemIds.MELON_SLICE)
				.add(FItemIds.PEAR)
				.add(FItemIds.CHERRY)
				.add(FItemIds.ORANGE)
				.add(FItemIds.BANANA)
				.add(FItemIds.PINEAPPLE);

		builder(ItemTags.CAMEL_FOOD)
				.add(FBlockItemIds.DRY_CACTUS);
		builder(ItemTags.HORSE_FOOD)
				.add(FItemIds.PEAR)
				.add(FItemIds.GOLDEN_PEAR)
				.add(FItemIds.ENCHANTED_GOLDEN_PEAR)
				.add(FItemIds.ORANGE)
				.add(FItemIds.BANANA);
		builder(ItemTags.HORSE_TEMPT_ITEMS)
				.add(FItemIds.GOLDEN_PEAR)
				.add(FItemIds.ENCHANTED_GOLDEN_PEAR);
		builder(ItemTags.PIGLIN_LOVED)
				.add(FItemIds.GOLDEN_PEAR)
				.add(FItemIds.ENCHANTED_GOLDEN_PEAR);

		// BLUE SPRUCE
		builder(ItemTags.LOGS)
				.add(FBlockItemIds.BLUE_SPRUCE_LOG)
				.add(FBlockItemIds.STRIPPED_BLUE_SPRUCE_LOG)
				.add(FBlockItemIds.BLUE_SPRUCE_WOOD)
				.add(FBlockItemIds.STRIPPED_BLUE_SPRUCE_WOOD);
		builder(FItemTags.BLUE_SPRUCE_LOGS)
				.add(FBlockItemIds.BLUE_SPRUCE_LOG)
				.add(FBlockItemIds.STRIPPED_BLUE_SPRUCE_LOG)
				.add(FBlockItemIds.BLUE_SPRUCE_WOOD)
				.add(FBlockItemIds.STRIPPED_BLUE_SPRUCE_WOOD);
		builder(ItemTags.PLANKS)
				.add(FBlockItemIds.BLUE_SPRUCE_PLANKS);
		builder(ItemTags.LEAVES)
				.add(FBlockItemIds.BLUE_SPRUCE_LEAVES);
		builder(ItemTags.SAPLINGS)
				.add(FBlockItemIds.BLUE_SPRUCE_SAPLING);
		builder(BlockItemTags.STAIRS)
				.add(FBlockItemIds.BLUE_SPRUCE_STAIRS);
		builder(BlockItemTags.SLABS)
				.add(FBlockItemIds.BLUE_SPRUCE_SLAB);
		builder(BlockItemTags.FENCES)
				.add(FBlockItemIds.BLUE_SPRUCE_FENCE);
		builder(ItemTags.FENCE_GATES)
				.add(FBlockItemIds.BLUE_SPRUCE_FENCE_GATE);
		builder(ItemTags.WOODEN_DOORS)
				.add(FBlockItemIds.BLUE_SPRUCE_DOOR);
		builder(ItemTags.WOODEN_TRAPDOORS)
				.add(FBlockItemIds.BLUE_SPRUCE_TRAPDOOR);
		builder(ItemTags.WOODEN_BUTTONS)
				.add(FBlockItemIds.BLUE_SPRUCE_BUTTON);
		builder(ItemTags.WOODEN_PRESSURE_PLATES)
				.add(FBlockItemIds.BLUE_SPRUCE_PRESSURE_PLATE);
		builder(ItemTags.SIGNS)
				.add(FBlockItemIds.BLUE_SPRUCE_SIGN);
		builder(ItemTags.HANGING_SIGNS)
				.add(FBlockItemIds.BLUE_SPRUCE_HANGING_SIGN);
		builder(ItemTags.BOATS)
				.add(FItemIds.BLUE_SPRUCE_BOAT);
		builder(ItemTags.CHEST_BOATS)
				.add(FItemIds.BLUE_SPRUCE_CHEST_BOAT);

		// ORANGE
		builder(ItemTags.LEAVES)
				.add(FBlockItemIds.ORANGE_LEAVES);
		builder(ItemTags.SAPLINGS)
				.add(FBlockItemIds.ORANGE_SAPLING);

		// JACARANDA
		builder(ItemTags.LOGS)
				.add(FBlockItemIds.JACARANDA_LOG)
				.add(FBlockItemIds.STRIPPED_JACARANDA_LOG)
				.add(FBlockItemIds.JACARANDA_WOOD)
				.add(FBlockItemIds.STRIPPED_JACARANDA_WOOD);
		builder(FItemTags.JACARANDA_LOGS)
				.add(FBlockItemIds.JACARANDA_LOG)
				.add(FBlockItemIds.STRIPPED_JACARANDA_LOG)
				.add(FBlockItemIds.JACARANDA_WOOD)
				.add(FBlockItemIds.STRIPPED_JACARANDA_WOOD);
		builder(ItemTags.PLANKS)
				.add(FBlockItemIds.JACARANDA_PLANKS);
		builder(ItemTags.LEAVES)
				.add(FBlockItemIds.JACARANDA_LEAVES);
		builder(ItemTags.SAPLINGS)
				.add(FBlockItemIds.JACARANDA_SAPLING);
		builder(BlockItemTags.STAIRS)
				.add(FBlockItemIds.JACARANDA_STAIRS);
		builder(BlockItemTags.SLABS)
				.add(FBlockItemIds.JACARANDA_SLAB);
		builder(BlockItemTags.FENCES)
				.add(FBlockItemIds.JACARANDA_FENCE);
		builder(ItemTags.FENCE_GATES)
				.add(FBlockItemIds.JACARANDA_FENCE_GATE);
		builder(ItemTags.WOODEN_DOORS)
				.add(FBlockItemIds.JACARANDA_DOOR);
		builder(ItemTags.WOODEN_TRAPDOORS)
				.add(FBlockItemIds.JACARANDA_TRAPDOOR);
		builder(ItemTags.WOODEN_BUTTONS)
				.add(FBlockItemIds.JACARANDA_BUTTON);
		builder(ItemTags.WOODEN_PRESSURE_PLATES)
				.add(FBlockItemIds.JACARANDA_PRESSURE_PLATE);
		builder(ItemTags.SIGNS)
				.add(FBlockItemIds.JACARANDA_SIGN);
		builder(ItemTags.HANGING_SIGNS)
				.add(FBlockItemIds.JACARANDA_HANGING_SIGN);
		builder(ItemTags.BOATS)
				.add(FItemIds.JACARANDA_BOAT);
		builder(ItemTags.CHEST_BOATS)
				.add(FItemIds.JACARANDA_CHEST_BOAT);

		// PEAR
		builder(ItemTags.LOGS)
				.add(FBlockItemIds.PEAR_LOG)
				.add(FBlockItemIds.STRIPPED_PEAR_LOG)
				.add(FBlockItemIds.PEAR_WOOD)
				.add(FBlockItemIds.STRIPPED_PEAR_WOOD);
		builder(FItemTags.PEAR_LOGS)
				.add(FBlockItemIds.PEAR_LOG)
				.add(FBlockItemIds.STRIPPED_PEAR_LOG)
				.add(FBlockItemIds.PEAR_WOOD)
				.add(FBlockItemIds.STRIPPED_PEAR_WOOD);
		builder(ItemTags.PLANKS)
				.add(FBlockItemIds.PEAR_PLANKS);
		builder(ItemTags.LEAVES)
				.add(FBlockItemIds.PEAR_LEAVES);
		builder(ItemTags.SAPLINGS)
				.add(FBlockItemIds.PEAR_SAPLING);
		builder(BlockItemTags.STAIRS)
				.add(FBlockItemIds.PEAR_STAIRS);
		builder(BlockItemTags.SLABS)
				.add(FBlockItemIds.PEAR_SLAB);
		builder(BlockItemTags.FENCES)
				.add(FBlockItemIds.PEAR_FENCE);
		builder(ItemTags.FENCE_GATES)
				.add(FBlockItemIds.PEAR_FENCE_GATE);
		builder(ItemTags.WOODEN_DOORS)
				.add(FBlockItemIds.PEAR_DOOR);
		builder(ItemTags.WOODEN_TRAPDOORS)
				.add(FBlockItemIds.PEAR_TRAPDOOR);
		builder(ItemTags.WOODEN_BUTTONS)
				.add(FBlockItemIds.PEAR_BUTTON);
		builder(ItemTags.WOODEN_PRESSURE_PLATES)
				.add(FBlockItemIds.PEAR_PRESSURE_PLATE);
		builder(ItemTags.SIGNS)
				.add(FBlockItemIds.PEAR_SIGN);
		builder(ItemTags.HANGING_SIGNS)
				.add(FBlockItemIds.PEAR_HANGING_SIGN);
		builder(ItemTags.BOATS)
				.add(FItemIds.PEAR_BOAT);
		builder(ItemTags.CHEST_BOATS)
				.add(FItemIds.PEAR_CHEST_BOAT);
		
		// OTHER
		builder(FItemTags.REPAIRS_FUR)
				.add(FItemIds.FUR);
		builder(FItemTags.REPAIRS_TRANSIUM)
				.add(FItemIds.TRANSIUM);
		builder(FItemTags.REPAIRS_ROSE_QUARTZ)
				.add(FItemIds.ROSE_QUARTZ_SHARD);

		builder(ItemTags.TRIM_MATERIALS)
				.add(FItemIds.ROSE_QUARTZ_SHARD);

		builder(ItemTags.BEACON_PAYMENT_ITEMS)
				.add(FItemIds.ROSE_QUARTZ)
				.add(FItemIds.TRANSIUM);

		builder(ItemTags.CLUSTER_MAX_HARVESTABLES)
				.add(FItemIds.ROSE_QUARTZ_PICKAXE)
				.add(FItemIds.TRANSIUM_PICKAXE);

		builder(ItemTags.PICKAXES)
				.add(FItemIds.ROSE_QUARTZ_PICKAXE)
				.add(FItemIds.TRANSIUM_PICKAXE);
		builder(ItemTags.SHOVELS)
				.add(FItemIds.ROSE_QUARTZ_SHOVEL)
				.add(FItemIds.TRANSIUM_SHOVEL);
		builder(ItemTags.AXES)
				.add(FItemIds.ROSE_QUARTZ_AXE)
				.add(FItemIds.TRANSIUM_AXE);
		builder(ItemTags.HOES)
				.add(FItemIds.ROSE_QUARTZ_HOE)
				.add(FItemIds.TRANSIUM_HOE);
		builder(ItemTags.SWORDS)
				.add(FItemIds.ROSE_QUARTZ_SWORD)
				.add(FItemIds.TRANSIUM_SWORD);
		builder(ItemTags.SPEARS)
				.add(FItemIds.ROSE_QUARTZ_SPEAR)
				.add(FItemIds.TRANSIUM_SPEAR);

		builder(ItemTags.HEAD_ARMOR)
				.add(FItemIds.FUR_HELMET)
				.add(FItemIds.TRANSIUM_HELMET)
				.add(FItemIds.ROSE_QUARTZ_HELMET);
		builder(ItemTags.CHEST_ARMOR)
				.add(FItemIds.FUR_CHESTPLATE)
				.add(FItemIds.FUR_PADDED_CHAINMAIL_CHESTPLATE)
				.add(FItemIds.TRANSIUM_CHESTPLATE)
				.add(FItemIds.ROSE_QUARTZ_CHESTPLATE);
		builder(ItemTags.LEG_ARMOR)
				.add(FItemIds.FUR_LEGGINGS)
				.add(FItemIds.FUR_PADDED_CHAINMAIL_LEGGINGS)
				.add(FItemIds.TRANSIUM_LEGGINGS)
				.add(FItemIds.ROSE_QUARTZ_LEGGINGS);
		builder(ItemTags.FOOT_ARMOR)
				.add(FItemIds.FUR_BOOTS)
				.add(FItemIds.FUR_PADDED_CHAINMAIL_BOOTS)
				.add(FItemIds.TRANSIUM_BOOTS)
				.add(FItemIds.ROSE_QUARTZ_BOOTS);

		builder(ItemTags.TRIMMABLE_ARMOR)
				.add(FItemIds.FUR_HELMET).add(FItemIds.FUR_CHESTPLATE).add(FItemIds.FUR_LEGGINGS).add(FItemIds.FUR_BOOTS)
				.add(FItemIds.FUR_PADDED_CHAINMAIL_HELMET).add(FItemIds.FUR_PADDED_CHAINMAIL_CHESTPLATE).add(FItemIds.FUR_PADDED_CHAINMAIL_LEGGINGS).add(FItemIds.FUR_PADDED_CHAINMAIL_BOOTS)
				.add(FItemIds.TRANSIUM_HELMET).add(FItemIds.TRANSIUM_CHESTPLATE).add(FItemIds.TRANSIUM_LEGGINGS).add(FItemIds.TRANSIUM_BOOTS)
				.add(FItemIds.ROSE_QUARTZ_HELMET).add(FItemIds.ROSE_QUARTZ_CHESTPLATE).add(FItemIds.ROSE_QUARTZ_LEGGINGS).add(FItemIds.ROSE_QUARTZ_BOOTS);

		builder(ConventionalItemTags.SHIELD_TOOLS)
				.add(FItemIds.ROSE_QUARTZ_SHIELD);
		builder(ItemTags.DURABILITY_ENCHANTABLE)
				.add(FItemIds.ROSE_QUARTZ_SHIELD);
	}

	@Override
	public String getName() {
		return "ItemTagProvider";
	}
}