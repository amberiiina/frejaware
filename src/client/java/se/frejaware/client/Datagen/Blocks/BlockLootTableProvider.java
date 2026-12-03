package se.frejaware.client.Datagen.Blocks;

import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricBlockLootSubProvider;
import net.minecraft.advancements.predicates.ItemPredicate;
import net.minecraft.advancements.predicates.StatePropertiesPredicate;
import net.minecraft.core.HolderLookup;
import net.minecraft.tags.ItemTags;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.enchantment.Enchantments;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.CropBlock;
import net.minecraft.world.level.storage.loot.LootPool;
import net.minecraft.world.level.storage.loot.LootTable;
import net.minecraft.world.level.storage.loot.entries.LootItem;
import net.minecraft.world.level.storage.loot.functions.ApplyBonusCount;
import net.minecraft.world.level.storage.loot.functions.SetItemCountFunction;
import net.minecraft.world.level.storage.loot.predicates.BonusLevelTableCondition;
import net.minecraft.world.level.storage.loot.predicates.LootItemCondition;
import net.minecraft.world.level.storage.loot.predicates.MatchBlock;
import net.minecraft.world.level.storage.loot.predicates.MatchTool;
import net.minecraft.world.level.storage.loot.providers.number.ints.ContextIntProviders;
import se.frejaware.Blocks.FBlocks;
import se.frejaware.Items.FItems;

import java.util.concurrent.CompletableFuture;

public class BlockLootTableProvider extends FabricBlockLootSubProvider {
	public BlockLootTableProvider(FabricPackOutput packOutput, CompletableFuture<HolderLookup.Provider> registryLookup) {
		super(packOutput, registryLookup);
	}

	@Override
	public void generate() {
		try {
			// MOLLY
			dropSelf(FBlocks.IRON_BELL);
			dropSelf(FBlocks.CHERRY_JUKEBOX);
			dropSelf(FBlocks.PEACH_SEASHELL);
			dropSelf(FBlocks.PEARL_SEASHELL);
			dropSelf(FBlocks.ORCHID_SEASHELL);

			// VANILLA BLOCK VARIANTS
			dropSelf(FBlocks.SNOW_STAIRS);
			add(FBlocks.SNOW_SLAB, this::createSlabItemTable);
			dropSelf(FBlocks.ICE_STAIRS);
			add(FBlocks.ICE_SLAB, this::createSlabItemTable);
			dropSelf(FBlocks.PACKED_ICE_STAIRS);
			add(FBlocks.PACKED_ICE_SLAB, this::createSlabItemTable);
			dropSelf(FBlocks.BLUE_ICE_STAIRS);
			add(FBlocks.BLUE_ICE_SLAB, this::createSlabItemTable);
			dropSelf(FBlocks.COARSE_SAND);
			dropSelf(FBlocks.YELLOW_SAND);
			dropSelf(FBlocks.GRAY_SAND);
			dropSelf(FBlocks.PINK_SAND);

			// ARCTIC
			dropSelf(FBlocks.AQUAMARINE_BLOCK);
			add(FBlocks.BUDDING_AQUAMARINE, noDrop());
			add(FBlocks.AQUAMARINE_CLUSTER, block -> createSilkTouchDispatchTable(block, LootItem.lootTableItem(FItems.AQUAMARINE_SHARD)
					.apply(SetItemCountFunction.setCount(ContextIntProviders.exactly(4)))
					.apply(ApplyBonusCount.addOreBonusCount(enchantments.getOrThrow(Enchantments.FORTUNE)))
					.when(MatchTool.toolMatches(ItemPredicate.Builder.item().of(items, ItemTags.CLUSTER_MAX_HARVESTABLES)))
					.otherwise(applyExplosionDecay(block, LootItem.lootTableItem(FItems.AQUAMARINE_SHARD).apply(SetItemCountFunction.setCount(ContextIntProviders.exactly(2)))))
			));
			dropWhenSilkTouch(FBlocks.LARGE_AQUAMARINE_BUD);
			dropWhenSilkTouch(FBlocks.MEDIUM_AQUAMARINE_BUD);
			dropWhenSilkTouch(FBlocks.SMALL_AQUAMARINE_BUD);

			// BLOM
			dropSelf(FBlocks.WHITE_ORCHID);
			dropSelf(FBlocks.YELLOW_TULIP);
			dropSelf(FBlocks.WHITE_HIBISCUS);
			dropSelf(FBlocks.YELLOW_HIBISCUS);

			dropSelf(FBlocks.WHITE_CROCUS);
			dropSelf(FBlocks.LILAC_CROCUS);
			dropSelf(FBlocks.PURPLE_CROCUS);
			dropSelf(FBlocks.LILY_OF_THE_GLADE);

			dropSelf(FBlocks.FROSTBLOOM);
			dropSelf(FBlocks.SNOWBELL);

			dropSelf(FBlocks.WHITE_CACTUS_FLOWER);
			dropSelf(FBlocks.YELLOW_CACTUS_FLOWER);
			dropSelf(FBlocks.WHITE_ALLIUM);
			dropSelf(FBlocks.PINK_CARNATION);
			dropSelf(FBlocks.WHITE_CARNATION);
			dropSelf(FBlocks.CORAL_CARNATION);
			dropSelf(FBlocks.VIOLET_CARNATION);
			dropSelf(FBlocks.YELLOW_CARNATION);
			dropSelf(FBlocks.PINK_CORNFLOWER);
			dropSelf(FBlocks.WHITE_CORNFLOWER);
			dropSelf(FBlocks.REGENERATION_ROSE);

			dropSelf(FBlocks.RED_SUCCULENT);
			dropSelf(FBlocks.BLUE_SUCCULENT);
			dropSelf(FBlocks.GREEN_SUCCULENT);
			dropSelf(FBlocks.TEAL_SUCCULENT);
			dropSelf(FBlocks.PURPLE_SUCCULENT);
			dropSelf(FBlocks.BROWN_SUCCULENT);
			dropSelf(FBlocks.YELLOW_SUCCULENT);

			add(FBlocks.WHITE_PETALS, createSegmentedBlockDrops(FBlocks.WHITE_PETALS));
			add(FBlocks.PURPLE_PETALS, createSegmentedBlockDrops(FBlocks.PURPLE_PETALS));
			add(FBlocks.LIGHT_BLUE_PETALS, createSegmentedBlockDrops(FBlocks.LIGHT_BLUE_PETALS));
			add(FBlocks.PASTEL_GREEN_PETALS, createSegmentedBlockDrops(FBlocks.PASTEL_GREEN_PETALS));

			add(FBlocks.ROUND_BUSH, this::createShearsOrSilkTouchOnlyDrop);
			add(FBlocks.SMALL_FERN, this::createGrassDrops);
			add(FBlocks.MEDIUM_GRASS, block -> createDoublePlantWithSeedDrops(block, Blocks.SHORT_GRASS));
			dropSelf(FBlocks.DRY_CACTUS);

			// FOOD
			add(Blocks.CHERRY_LEAVES, block -> createCherryLeavesDrops(block, Blocks.CHERRY_SAPLING, NORMAL_LEAVES_SAPLING_CHANCES));
			LootItemCondition.Builder isPineappleMaxAge = MatchBlock.blockMatches(blocks, FBlocks.PINEAPPLE, StatePropertiesPredicate.Builder.properties().hasProperty(CropBlock.AGE, 7));
			add(FBlocks.PINEAPPLE, createCropDrops(FBlocks.PINEAPPLE, FItems.PINEAPPLE, FItems.PINEAPPLE_SEEDS, isPineappleMaxAge));

			// BLUE SPRUCE
			dropSelf(FBlocks.BLUE_SPRUCE_LOG);
			dropSelf(FBlocks.STRIPPED_BLUE_SPRUCE_LOG);
			dropSelf(FBlocks.BLUE_SPRUCE_WOOD);
			dropSelf(FBlocks.STRIPPED_BLUE_SPRUCE_WOOD);

			add(FBlocks.BLUE_SPRUCE_LEAVES, block -> createLeavesDrops(block, FBlocks.BLUE_SPRUCE_SAPLING, NORMAL_LEAVES_SAPLING_CHANCES));
			dropSelf(FBlocks.BLUE_SPRUCE_SAPLING);
			dropPottedContents(FBlocks.POTTED_BLUE_SPRUCE_SAPLING);

			dropSelf(FBlocks.BLUE_SPRUCE_PLANKS);
			dropSelf(FBlocks.BLUE_SPRUCE_STAIRS);
			add(FBlocks.BLUE_SPRUCE_SLAB, this::createSlabItemTable);
			dropSelf(FBlocks.BLUE_SPRUCE_FENCE);
			dropSelf(FBlocks.BLUE_SPRUCE_FENCE_GATE);
			add(FBlocks.BLUE_SPRUCE_DOOR, this::createDoorTable);
			dropSelf(FBlocks.BLUE_SPRUCE_TRAPDOOR);
			dropSelf(FBlocks.BLUE_SPRUCE_BUTTON);
			dropSelf(FBlocks.BLUE_SPRUCE_PRESSURE_PLATE);
			dropSelf(FBlocks.BLUE_SPRUCE_SIGN);
			dropOther(FBlocks.BLUE_SPRUCE_WALL_SIGN, FBlocks.BLUE_SPRUCE_SIGN);
			dropSelf(FBlocks.BLUE_SPRUCE_HANGING_SIGN);
			dropOther(FBlocks.BLUE_SPRUCE_WALL_HANGING_SIGN, FBlocks.BLUE_SPRUCE_HANGING_SIGN);
			dropSelf(FBlocks.BLUE_SPRUCE_SHELF);

			// ORANGE
			add(FBlocks.ORANGE_LEAVES, block -> createOrangeLeavesDrops(
					block, FBlocks.ORANGE_SAPLING, NORMAL_LEAVES_SAPLING_CHANCES
			));
			dropSelf(FBlocks.ORANGE_SAPLING);

			// JACARANDA
			dropSelf(FBlocks.JACARANDA_LOG);
			dropSelf(FBlocks.STRIPPED_JACARANDA_LOG);
			dropSelf(FBlocks.JACARANDA_WOOD);
			dropSelf(FBlocks.STRIPPED_JACARANDA_WOOD);

			add(
					FBlocks.JACARANDA_LEAVES,
					block -> createLeavesDrops(
							block,
							FBlocks.JACARANDA_SAPLING,
							NORMAL_LEAVES_SAPLING_CHANCES
					)
			);
			dropSelf(FBlocks.JACARANDA_SAPLING);
			dropPottedContents(FBlocks.POTTED_JACARANDA_SAPLING);

			dropSelf(FBlocks.JACARANDA_PLANKS);
			dropSelf(FBlocks.JACARANDA_STAIRS);
			add(FBlocks.JACARANDA_SLAB, this::createSlabItemTable);
			dropSelf(FBlocks.JACARANDA_FENCE);
			dropSelf(FBlocks.JACARANDA_FENCE_GATE);
			add(FBlocks.JACARANDA_DOOR, this::createDoorTable);
			dropSelf(FBlocks.JACARANDA_TRAPDOOR);
			dropSelf(FBlocks.JACARANDA_BUTTON);
			dropSelf(FBlocks.JACARANDA_PRESSURE_PLATE);
			dropSelf(FBlocks.JACARANDA_SIGN);
			dropOther(FBlocks.JACARANDA_WALL_SIGN, FBlocks.JACARANDA_SIGN);
			dropSelf(FBlocks.JACARANDA_HANGING_SIGN);
			dropOther(FBlocks.JACARANDA_WALL_HANGING_SIGN, FBlocks.JACARANDA_HANGING_SIGN);
			dropSelf(FBlocks.JACARANDA_SHELF);

			// PEAR
			dropSelf(FBlocks.PEAR_LOG);
			dropSelf(FBlocks.STRIPPED_PEAR_LOG);
			dropSelf(FBlocks.PEAR_WOOD);
			dropSelf(FBlocks.STRIPPED_PEAR_WOOD);

			add(
					FBlocks.PEAR_LEAVES,
					block -> createPearLeavesDrops(
							block,
							FBlocks.PEAR_SAPLING,
							NORMAL_LEAVES_SAPLING_CHANCES
					)
			);
			dropSelf(FBlocks.PEAR_SAPLING);
			dropPottedContents(FBlocks.POTTED_PEAR_SAPLING);

			dropSelf(FBlocks.PEAR_PLANKS);
			dropSelf(FBlocks.PEAR_STAIRS);
			add(FBlocks.PEAR_SLAB, this::createSlabItemTable);
			dropSelf(FBlocks.PEAR_FENCE);
			dropSelf(FBlocks.PEAR_FENCE_GATE);
			add(FBlocks.PEAR_DOOR, this::createDoorTable);
			dropSelf(FBlocks.PEAR_TRAPDOOR);
			dropSelf(FBlocks.PEAR_BUTTON);
			dropSelf(FBlocks.PEAR_PRESSURE_PLATE);
			dropSelf(FBlocks.PEAR_SIGN);
			dropOther(FBlocks.PEAR_WALL_SIGN, FBlocks.PEAR_SIGN);
			dropSelf(FBlocks.PEAR_HANGING_SIGN);
			dropOther(FBlocks.PEAR_WALL_HANGING_SIGN, FBlocks.PEAR_HANGING_SIGN);
			dropSelf(FBlocks.PEAR_SHELF);

			// TRANSIUM
			dropSelf(FBlocks.TRANSIUM_BLOCK);

			// ROSE QUARTZ
			add(FBlocks.ROSE_QUARTZ_ORE,
					createOreDrop(
							FBlocks.ROSE_QUARTZ_ORE,
							FItems.ROSE_QUARTZ_SHARD
					)
			);
			dropSelf(FBlocks.ROSE_QUARTZ_BLOCK);

			dropSelf(FBlocks.ROSE_QUARTZ_BRICKS);
			dropSelf(FBlocks.ROSE_QUARTZ_BRICK_STAIRS);
			dropSelf(FBlocks.ROSE_QUARTZ_BRICK_SLAB);
			dropSelf(FBlocks.ROSE_QUARTZ_BRICK_WALL);
			dropSelf(FBlocks.CHISELED_ROSE_QUARTZ_BRICKS);

			add(FBlocks.ROSE_QUARTZ_DOOR, this::createDoorTable);
			dropSelf(FBlocks.ROSE_QUARTZ_TRAPDOOR);
			dropSelf(FBlocks.ROSE_QUARTZ_LADDER);
			dropSelf(FBlocks.ROSE_QUARTZ_BARS);
			dropSelf(FBlocks.ROSE_QUARTZ_CHAIN);
			dropSelf(FBlocks.ROSE_QUARTZ_LANTERN);
			dropSelf(FBlocks.ROSE_QUARTZ_PRESSURE_PLATE);
			dropSelf(FBlocks.ROSE_QUARTZ_BUTTON);

			// GOLEM HEADS
			dropSelf(FBlocks.GOLEM_HEAD_COAL);
			dropSelf(FBlocks.GOLEM_HEAD_DIAMOND);
			dropSelf(FBlocks.GOLEM_HEAD_EMERALD);
			dropSelf(FBlocks.GOLEM_HEAD_GOLD);
			dropSelf(FBlocks.GOLEM_HEAD_IRON);
			dropSelf(FBlocks.GOLEM_HEAD_LAPIS);
			dropSelf(FBlocks.GOLEM_HEAD_AMETHYST);
			dropSelf(FBlocks.GOLEM_HEAD_NETHERITE);
			dropSelf(FBlocks.GOLEM_HEAD_REDSTONE);
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	public LootTable.Builder createPearLeavesDrops(
			final Block original, final Block sapling, final float... saplingChances) {
		return createLeavesDrops(original, sapling, saplingChances)
				.withPool(
						LootPool.lootPool()
								.setRolls(ContextIntProviders.exactly(1))
								.when(doesNotHaveShearsOrSilkTouch())
								.add(
										applyExplosionCondition(original, LootItem.lootTableItem(FItems.PEAR))
												.when(
														BonusLevelTableCondition.bonusLevelFlatChance(enchantments.getOrThrow(Enchantments.FORTUNE), 0.05F, 0.055555557F, 0.0625F, 0.08333334F, 0.025F)
												)
								)
				);
	}
	public LootTable.Builder createCherryLeavesDrops(
			final Block original, final Block sapling, final float... saplingChances) {
		return createLeavesDrops(original, sapling, saplingChances)
				.withPool(
						LootPool.lootPool()
								.setRolls(ContextIntProviders.exactly(1))
								.when(doesNotHaveShearsOrSilkTouch())
								.add(
										applyExplosionCondition(original, LootItem.lootTableItem(FItems.CHERRY))
												.when(
														BonusLevelTableCondition.bonusLevelFlatChance(enchantments.getOrThrow(Enchantments.FORTUNE), 0.05F, 0.055555557F, 0.0625F, 0.08333334F, 0.025F)
												)
								)
				);
	}
	public LootTable.Builder createOrangeLeavesDrops(
			final Block original, final Block sapling, final float... saplingChances) {
		return createLeavesDrops(original, sapling, saplingChances).withPool(LootPool.lootPool()
				.setRolls(ContextIntProviders.exactly(1))
				.when(doesNotHaveShearsOrSilkTouch())
				.add(applyExplosionCondition(original, LootItem.lootTableItem(FItems.ORANGE))
						.when(BonusLevelTableCondition.bonusLevelFlatChance(
								enchantments.getOrThrow(Enchantments.FORTUNE),
								0.05F, 0.055555557F, 0.0625F, 0.08333334F, 0.025F
						))
				)
		);
	}
	public LootTable.Builder createDoubleDrop(final Block block, final Item drop1, final Item drop2) {
		return this.applyExplosionDecay(
				block,
				LootTable.lootTable()
						.withPool(LootPool.lootPool()
								.add(LootItem.lootTableItem(drop1))
						)
						.withPool(LootPool.lootPool()
								.add(LootItem.lootTableItem(drop2))
						)
		);
	}

	@Override
	public String getName() {
		return "BlockLootTableProvider";
	}
}
