package se.frejaware.Blocks;

import net.minecraft.core.Holder;
import net.minecraft.core.Registry;
import net.minecraft.core.particles.ColorParticleOption;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.references.BlockItemId;
import net.minecraft.resources.ResourceKey;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.util.ColorRGBA;
import net.minecraft.util.valueproviders.UniformInt;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.item.*;
import net.minecraft.world.level.block.*;
import net.minecraft.world.level.block.sounds.AmbientLeavesBlockSoundPlayer;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.properties.BlockSetType;
import net.minecraft.world.level.block.state.properties.NoteBlockInstrument;
import net.minecraft.world.level.material.MapColor;
import net.minecraft.world.level.material.PushReaction;
import net.minecraft.world.phys.AABB;
import se.frejaware.Blocks.Custom.*;
import se.frejaware.Blocks.Custom.Aquamarine.FAquamarineBlock;
import se.frejaware.Blocks.Custom.Aquamarine.FAquamarineClusterBlock;
import se.frejaware.Blocks.Custom.Aquamarine.FBuddingAquamarineBlock;
import se.frejaware.Blocks.Custom.Golem.FGolemHeadItem;
import se.frejaware.Blocks.Custom.Golem.FSkullBlock;
import se.frejaware.Blocks.Custom.Golem.FWallSkullBlock;
import se.frejaware.Blocks.Custom.IceAndSnow.FHalfTransparentBlockSlabBlock;
import se.frejaware.Blocks.Custom.IceAndSnow.FHalfTransparentBlockStairBlock;
import se.frejaware.Blocks.Custom.IceAndSnow.FIceSlabBlock;
import se.frejaware.Blocks.Custom.IceAndSnow.FIceStairBlock;
import se.frejaware.Blocks.Custom.IronBell.FIronBellBlock;
import se.frejaware.Blocks.Custom.Plants.*;
import se.frejaware.Shared.FMobEffects;
import se.frejaware.Shared.FParticles;
import se.frejaware.WorldGen.Features.FTrees;

import java.util.function.Function;

public class FBlocks {
	// ----------------------
	// BLOCKS
	// ----------------------

	// MOLLY
	public static final Block IRON_BELL = register(FBlockItemIds.IRON_BELL, FIronBellBlock::new, BlockBehaviour.Properties.of()
			.mapColor(MapColor.RAW_IRON).forceSolidOn().strength(5.0F)
			.sound(SoundType.ANVIL).pushReaction(PushReaction.POPPED)
	);
	public static final Block CHERRY_JUKEBOX = register(FBlockItemIds.CHERRY_JUKEBOX, FJukeboxBlock::new, BlockBehaviour.Properties.of()
			.mapColor(MapColor.COLOR_PINK).instrument(NoteBlockInstrument.BASS)
			.strength(2.0F, 6.0F).sound(SoundType.WOOD).ignitedByLava()
	);

	public static final Block PEACH_SEASHELL = register(FBlockItemIds.PEACH_SEASHELL, FSeashellBlock::new, BlockBehaviour.Properties.of()
			.mapColor(MapColor.CLAY).sound(SoundType.BASALT)
			.pushReaction(PushReaction.POPPED).instabreak()
	);
	public static final Block PEARL_SEASHELL = register(FBlockItemIds.PEARL_SEASHELL, FSeashellBlock::new, BlockBehaviour.Properties.of()
			.mapColor(MapColor.CLAY).sound(SoundType.BASALT)
			.pushReaction(PushReaction.POPPED).instabreak()
	);
	public static final Block ORCHID_SEASHELL = register(FBlockItemIds.ORCHID_SEASHELL, FSeashellBlock::new, BlockBehaviour.Properties.of()
			.mapColor(MapColor.CLAY).sound(SoundType.BASALT)
			.pushReaction(PushReaction.POPPED).instabreak()
	);

	// VANILLA BLOCK VARIANTS
	public static final Block SNOW_STAIRS = registerStair(FBlockItemIds.SNOW_STAIRS, Blocks.SNOW_BLOCK);
	public static final Block SNOW_SLAB = registerSlab(FBlockItemIds.SNOW_SLAB, Blocks.SNOW_BLOCK);
	public static final Block ICE_STAIRS = register(FBlockItemIds.ICE_STAIRS, p -> new FIceStairBlock(Blocks.ICE.defaultBlockState(), p),
			BlockBehaviour.Properties.ofFullCopy(Blocks.ICE));
	public static final Block ICE_SLAB = register(FBlockItemIds.ICE_SLAB, FIceSlabBlock::new, BlockBehaviour.Properties.ofFullCopy(Blocks.ICE));
	public static final Block PACKED_ICE_STAIRS = registerStair(FBlockItemIds.PACKED_ICE_STAIRS, Blocks.PACKED_ICE);
	public static final Block PACKED_ICE_SLAB = registerSlab(FBlockItemIds.PACKED_ICE_SLAB, Blocks.PACKED_ICE);
	public static final Block BLUE_ICE_STAIRS = register(FBlockItemIds.BLUE_ICE_STAIRS, p -> new FHalfTransparentBlockStairBlock(Blocks.BLUE_ICE.defaultBlockState(), p),
			BlockBehaviour.Properties.ofFullCopy(Blocks.BLUE_ICE));
	public static final Block BLUE_ICE_SLAB = register(FBlockItemIds.BLUE_ICE_SLAB, FHalfTransparentBlockSlabBlock::new, BlockBehaviour.Properties.ofFullCopy(Blocks.BLUE_ICE));

	public static final Block COARSE_SAND = register(FBlockItemIds.COARSE_SAND, p -> new SandBlock(new ColorRGBA(14406560), p), BlockBehaviour.Properties.of()
			.mapColor(MapColor.SAND).instrument(NoteBlockInstrument.SNARE)
			.strength(0.5F).sound(SoundType.SAND));
	public static final Block YELLOW_SAND = register(FBlockItemIds.YELLOW_SAND, p -> new SandBlock(new ColorRGBA(13746559), p), BlockBehaviour.Properties.of()
			.mapColor(MapColor.COLOR_YELLOW).instrument(NoteBlockInstrument.SNARE)
			.strength(0.5F).sound(SoundType.SAND));
	public static final Block GRAY_SAND = register(FBlockItemIds.GRAY_SAND, p -> new SandBlock(new ColorRGBA(11842214), p), BlockBehaviour.Properties.of()
			.mapColor(MapColor.CLAY).instrument(NoteBlockInstrument.SNARE)
			.strength(0.5F).sound(SoundType.SAND));
	public static final Block PINK_SAND = register(FBlockItemIds.PINK_SAND, p -> new SandBlock(new ColorRGBA(11704473), p), BlockBehaviour.Properties.of()
			.mapColor(MapColor.COLOR_PINK).instrument(NoteBlockInstrument.SNARE)
			.strength(0.5F).sound(SoundType.SAND));

	// ARCTIC
	public static final Block AQUAMARINE_BLOCK = register(FBlockItemIds.AQUAMARINE_BLOCK, FAquamarineBlock::new, BlockBehaviour.Properties.of()
			.mapColor(MapColor.COLOR_LIGHT_BLUE).strength(1.5F)
			.sound(SoundType.AMETHYST).requiresCorrectToolForDrops());
	public static final Block BUDDING_AQUAMARINE = register(FBlockItemIds.BUDDING_AQUAMARINE, FBuddingAquamarineBlock::new, BlockBehaviour.Properties.of()
			.mapColor(MapColor.COLOR_LIGHT_BLUE).randomTicks().strength(1.5F)
			.sound(SoundType.AMETHYST).requiresCorrectToolForDrops().pushReaction(PushReaction.POPPED));
	public static final Block AQUAMARINE_CLUSTER = register(FBlockItemIds.AQUAMARINE_CLUSTER, p -> new FAquamarineClusterBlock(7.0F, 10.0F, p),
			BlockBehaviour.Properties.of()
					.mapColor(MapColor.COLOR_LIGHT_BLUE).forceSolidOn()
					.noOcclusion().sound(SoundType.AMETHYST_CLUSTER).strength(1.5F)
					.lightLevel(state -> 5).pushReaction(PushReaction.POPPED));
	public static final Block LARGE_AQUAMARINE_BUD = register(FBlockItemIds.LARGE_AQUAMARINE_BUD, p -> new FAquamarineClusterBlock(5.0F, 10.0F, p),
			BlockBehaviour.Properties.ofFullCopy(AQUAMARINE_CLUSTER).sound(SoundType.LARGE_AMETHYST_BUD).lightLevel(state -> 4));
	public static final Block MEDIUM_AQUAMARINE_BUD = register(FBlockItemIds.MEDIUM_AQUAMARINE_BUD, p -> new FAquamarineClusterBlock(4.0F, 10.0F, p),
			BlockBehaviour.Properties.ofFullCopy(AQUAMARINE_CLUSTER).sound(SoundType.MEDIUM_AMETHYST_BUD).lightLevel(state -> 2));
	public static final Block SMALL_AQUAMARINE_BUD = register(FBlockItemIds.SMALL_AQUAMARINE_BUD, p -> new FAquamarineClusterBlock(3.0F, 8.0F, p),
			BlockBehaviour.Properties.ofFullCopy(AQUAMARINE_CLUSTER).sound(SoundType.SMALL_AMETHYST_BUD).lightLevel(state -> 1));

	// BLOM
	public static final Block WHITE_ORCHID = registerFlower(FBlockItemIds.WHITE_ORCHID, MobEffects.SATURATION, 2.0F);
	public static final Block YELLOW_TULIP = registerFlower(FBlockItemIds.YELLOW_TULIP, MobEffects.WEAKNESS, 7.0F);
	public static final Block WHITE_HIBISCUS = registerFlower(FBlockItemIds.WHITE_HIBISCUS, MobEffects.NAUSEA, 7.0F);
	public static final Block YELLOW_HIBISCUS = registerFlower(FBlockItemIds.YELLOW_HIBISCUS, MobEffects.NAUSEA, 7.0F);

	public static final Block WHITE_CROCUS = registerFlower(FBlockItemIds.WHITE_CROCUS, MobEffects.REGENERATION, 7.0F);
	public static final Block LILAC_CROCUS = registerFlower(FBlockItemIds.LILAC_CROCUS, MobEffects.REGENERATION, 7.0F);
	public static final Block PURPLE_CROCUS = registerFlower(FBlockItemIds.PURPLE_CROCUS, MobEffects.REGENERATION, 7.0F);
	public static final Block LILY_OF_THE_GLADE = registerFlower(FBlockItemIds.LILY_OF_THE_GLADE, MobEffects.POISON, 11.0F);

	public static final Block FROSTBLOOM = registerFlower(FBlockItemIds.FROSTBLOOM, FMobEffects.FROST_RESISTANCE, 11.0F);
	public static final Block SNOWBELL = registerFlower(FBlockItemIds.SNOWBELL, MobEffects.POISON, 11.0F);

	public static final Block WHITE_ALLIUM = registerFlower(FBlockItemIds.WHITE_ALLIUM, MobEffects.FIRE_RESISTANCE, 3.0F);
	public static final Block PINK_CARNATION = registerFlower(FBlockItemIds.PINK_CARNATION, MobEffects.REGENERATION, 3.0F);
	public static final Block WHITE_CARNATION = registerFlower(FBlockItemIds.WHITE_CARNATION, MobEffects.REGENERATION, 3.0F);
	public static final Block CORAL_CARNATION = registerFlower(FBlockItemIds.CORAL_CARNATION, MobEffects.REGENERATION, 3.0F);
	public static final Block VIOLET_CARNATION = registerFlower(FBlockItemIds.VIOLET_CARNATION, MobEffects.REGENERATION, 3.0F);
	public static final Block YELLOW_CARNATION = registerFlower(FBlockItemIds.YELLOW_CARNATION, MobEffects.REGENERATION, 3.0F);

	public static final Block PINK_CORNFLOWER = registerFlower(FBlockItemIds.PINK_CORNFLOWER, MobEffects.JUMP_BOOST, 5.0F);
	public static final Block WHITE_CORNFLOWER = registerFlower(FBlockItemIds.WHITE_CORNFLOWER, MobEffects.JUMP_BOOST, 5.0F);
	public static final Block REGENERATION_ROSE = registerFlower(FBlockItemIds.REGENERATION_ROSE, MobEffects.REGENERATION, 10.0F);

	public static final Block WHITE_CACTUS_FLOWER = registerCactusFlower(FBlockItemIds.WHITE_CACTUS_FLOWER);
	public static final Block YELLOW_CACTUS_FLOWER = registerCactusFlower(FBlockItemIds.YELLOW_CACTUS_FLOWER);

	public static final Block BLUE_SUCCULENT = register(FBlockItemIds.BLUE_SUCCULENT, CactusFlowerBlock::new, bush().mapColor(MapColor.COLOR_BLUE));
	public static final Block RED_SUCCULENT = register(FBlockItemIds.RED_SUCCULENT, CactusFlowerBlock::new, bush().mapColor(MapColor.COLOR_RED));
	public static final Block GREEN_SUCCULENT = register(FBlockItemIds.GREEN_SUCCULENT, CactusFlowerBlock::new, bush().mapColor(MapColor.COLOR_GREEN));
	public static final Block TEAL_SUCCULENT = register(FBlockItemIds.TEAL_SUCCULENT, CactusFlowerBlock::new, bush().mapColor(MapColor.COLOR_CYAN));
	public static final Block PURPLE_SUCCULENT = register(FBlockItemIds.PURPLE_SUCCULENT, CactusFlowerBlock::new, bush().mapColor(MapColor.COLOR_PURPLE));
	public static final Block BROWN_SUCCULENT = register(FBlockItemIds.BROWN_SUCCULENT, CactusFlowerBlock::new, bush().mapColor(MapColor.COLOR_BROWN));
	public static final Block YELLOW_SUCCULENT = register(FBlockItemIds.YELLOW_SUCCULENT, CactusFlowerBlock::new, bush().mapColor(MapColor.COLOR_YELLOW));

	public static final Block ROUND_BUSH = register(FBlockItemIds.ROUND_BUSH, BushBlock::new, bush());
	public static final Block SMALL_FERN = register(FBlockItemIds.SMALL_FERN, FSmallFernBlock::new, grass());
	public static final Block MEDIUM_GRASS = register(FBlockItemIds.MEDIUM_GRASS, DoublePlantBlock::new, grass());
	public static final Block DRY_CACTUS = register(FBlockItemIds.DRY_CACTUS, CactusBlock::new, BlockBehaviour.Properties.of()
			.mapColor(MapColor.PLANT).randomTicks().strength(0.4F)
			.sound(SoundType.WOOL).pushReaction(PushReaction.POPPED)
	);

	public static final Block WHITE_PETALS = register(FBlockItemIds.WHITE_PETALS, p -> new FlowerBedBlock(p, 3), petals());
	public static final Block PURPLE_PETALS = register(FBlockItemIds.PURPLE_PETALS, p -> new FlowerBedBlock(p, 3), petals());
	public static final Block LIGHT_BLUE_PETALS = register(FBlockItemIds.LIGHT_BLUE_PETALS, p -> new FlowerBedBlock(p, 3), petals());
	public static final Block PASTEL_GREEN_PETALS = register(FBlockItemIds.PASTEL_GREEN_PETALS, p -> new FlowerBedBlock(p, 3), petals());

	public static final Block POTTED_WHITE_ORCHID = registerNoItem(FBlockIds.POTTED_WHITE_ORCHID, p -> new FlowerPotBlock(WHITE_ORCHID, p), Blocks.flowerPotProperties());
	public static final Block POTTED_YELLOW_TULIP = registerNoItem(FBlockIds.POTTED_YELLOW_TULIP, p -> new FlowerPotBlock(YELLOW_TULIP, p), Blocks.flowerPotProperties());
	public static final Block POTTED_WHITE_HIBISCUS = registerNoItem(FBlockIds.POTTED_WHITE_HIBISCUS, p -> new FlowerPotBlock(WHITE_HIBISCUS, p), Blocks.flowerPotProperties());
	public static final Block POTTED_YELLOW_HIBISCUS = registerNoItem(FBlockIds.POTTED_YELLOW_HIBISCUS, p -> new FlowerPotBlock(YELLOW_HIBISCUS, p), Blocks.flowerPotProperties());
	public static final Block POTTED_WHITE_CROCUS = registerNoItem(FBlockIds.POTTED_WHITE_CROCUS, p -> new FlowerPotBlock(WHITE_CROCUS, p), Blocks.flowerPotProperties());
	public static final Block POTTED_LILAC_CROCUS = registerNoItem(FBlockIds.POTTED_LILAC_CROCUS, p -> new FlowerPotBlock(LILAC_CROCUS, p), Blocks.flowerPotProperties());
	public static final Block POTTED_PURPLE_CROCUS = registerNoItem(FBlockIds.POTTED_PURPLE_CROCUS, p -> new FlowerPotBlock(PURPLE_CROCUS, p), Blocks.flowerPotProperties());
	public static final Block POTTED_LILY_OF_THE_GLADE = registerNoItem(FBlockIds.POTTED_LILY_OF_THE_GLADE, p -> new FlowerPotBlock(LILY_OF_THE_GLADE, p), Blocks.flowerPotProperties());
	public static final Block POTTED_FROSTBLOOM = registerNoItem(FBlockIds.POTTED_FROSTBLOOM, p -> new FlowerPotBlock(FROSTBLOOM, p), Blocks.flowerPotProperties());
	public static final Block POTTED_SNOWBELL = registerNoItem(FBlockIds.POTTED_SNOWBELL, p -> new FlowerPotBlock(SNOWBELL, p), Blocks.flowerPotProperties());
	public static final Block POTTED_WHITE_ALLIUM = registerNoItem(FBlockIds.POTTED_WHITE_ALLIUM, p -> new FlowerPotBlock(WHITE_ALLIUM, p), Blocks.flowerPotProperties());
	public static final Block POTTED_PINK_CARNATION = registerNoItem(FBlockIds.POTTED_PINK_CARNATION, p -> new FlowerPotBlock(PINK_CARNATION, p), Blocks.flowerPotProperties());
	public static final Block POTTED_WHITE_CARNATION = registerNoItem(FBlockIds.POTTED_WHITE_CARNATION, p -> new FlowerPotBlock(WHITE_CARNATION, p), Blocks.flowerPotProperties());
	public static final Block POTTED_CORAL_CARNATION = registerNoItem(FBlockIds.POTTED_CORAL_CARNATION, p -> new FlowerPotBlock(CORAL_CARNATION, p), Blocks.flowerPotProperties());
	public static final Block POTTED_VIOLET_CARNATION = registerNoItem(FBlockIds.POTTED_VIOLET_CARNATION, p -> new FlowerPotBlock(VIOLET_CARNATION, p), Blocks.flowerPotProperties());
	public static final Block POTTED_YELLOW_CARNATION = registerNoItem(FBlockIds.POTTED_YELLOW_CARNATION, p -> new FlowerPotBlock(YELLOW_CARNATION, p), Blocks.flowerPotProperties());
	public static final Block POTTED_PINK_CORNFLOWER = registerNoItem(FBlockIds.POTTED_PINK_CORNFLOWER, p -> new FlowerPotBlock(PINK_CORNFLOWER, p), Blocks.flowerPotProperties());
	public static final Block POTTED_WHITE_CORNFLOWER = registerNoItem(FBlockIds.POTTED_WHITE_CORNFLOWER, p -> new FlowerPotBlock(WHITE_CORNFLOWER, p), Blocks.flowerPotProperties());
	public static final Block POTTED_REGENERATION_ROSE = registerNoItem(FBlockIds.POTTED_REGENERATION_ROSE, p -> new FlowerPotBlock(REGENERATION_ROSE, p), Blocks.flowerPotProperties());

	public static final Block POTTED_BLUE_SUCCULENT = registerNoItem(FBlockIds.POTTED_BLUE_SUCCULENT, p -> new FlowerPotBlock(BLUE_SUCCULENT, p), Blocks.flowerPotProperties());
	public static final Block POTTED_RED_SUCCULENT = registerNoItem(FBlockIds.POTTED_RED_SUCCULENT, p -> new FlowerPotBlock(RED_SUCCULENT, p), Blocks.flowerPotProperties());
	public static final Block POTTED_GREEN_SUCCULENT = registerNoItem(FBlockIds.POTTED_GREEN_SUCCULENT, p -> new FlowerPotBlock(GREEN_SUCCULENT, p), Blocks.flowerPotProperties());
	public static final Block POTTED_TEAL_SUCCULENT = registerNoItem(FBlockIds.POTTED_TEAL_SUCCULENT, p -> new FlowerPotBlock(TEAL_SUCCULENT, p), Blocks.flowerPotProperties());
	public static final Block POTTED_PURPLE_SUCCULENT = registerNoItem(FBlockIds.POTTED_PURPLE_SUCCULENT, p -> new FlowerPotBlock(PURPLE_SUCCULENT, p), Blocks.flowerPotProperties());
	public static final Block POTTED_BROWN_SUCCULENT = registerNoItem(FBlockIds.POTTED_BROWN_SUCCULENT, p -> new FlowerPotBlock(BROWN_SUCCULENT, p), Blocks.flowerPotProperties());
	public static final Block POTTED_YELLOW_SUCCULENT = registerNoItem(FBlockIds.POTTED_YELLOW_SUCCULENT, p -> new FlowerPotBlock(YELLOW_SUCCULENT, p), Blocks.flowerPotProperties());

	public static final Block POTTED_SMALL_FERN = registerNoItem(FBlockIds.POTTED_SMALL_FERN, p -> new FlowerPotBlock(SMALL_FERN, p), Blocks.flowerPotProperties());
	public static final Block POTTED_DRY_CACTUS = registerNoItem(FBlockIds.POTTED_DRY_CACTUS, p -> new FlowerPotBlock(DRY_CACTUS, p), Blocks.flowerPotProperties());

	// FOOD
	public static final Block PINEAPPLE = registerCrop(FBlockItemIds.PINEAPPLE_CROP, FPineappleBlock::new, BlockBehaviour.Properties.of()
			.mapColor(state -> state.getValue(CropBlock.AGE) >= 2 ? MapColor.COLOR_YELLOW : MapColor.PLANT)
			.noCollision().randomTicks().instabreak()
			.sound(SoundType.CROP).pushReaction(PushReaction.POPPED)
	);
	public static final Block BLUEBERRY_BUSH = registerNoItem(FBlockItemIds.BLUEBERRY_CROP.block(), FBlueberryBushBlock::new, BlockBehaviour.Properties.of()
			.mapColor(MapColor.PLANT).randomTicks().noCollision()
			.sound(SoundType.SWEET_BERRY_BUSH).pushReaction(PushReaction.POPPED)
	);
	public static final Block BLACKBERRY_BUSH = registerNoItem(FBlockItemIds.BLACKBERRY_CROP.block(), FBlackberryBushBlock::new, BlockBehaviour.Properties.of()
			.mapColor(MapColor.PLANT).randomTicks().noCollision()
			.sound(SoundType.SWEET_BERRY_BUSH).pushReaction(PushReaction.POPPED)
	);
	public static final Block PINKBERRY_BUSH = registerNoItem(FBlockItemIds.PINKBERRY_CROP.block(), FPinkberryBushBlock::new, BlockBehaviour.Properties.of()
			.mapColor(MapColor.PLANT).randomTicks().noCollision()
			.sound(SoundType.SWEET_BERRY_BUSH).pushReaction(PushReaction.POPPED)
	);
	public static final Block BLOWBERRY_BUSH = registerNoItem(FBlockItemIds.BLOWBERRY_CROP.block(), FBlowberryBushBlock::new, BlockBehaviour.Properties.of()
			.mapColor(MapColor.PLANT).randomTicks().noCollision()
			.sound(SoundType.SWEET_BERRY_BUSH).pushReaction(PushReaction.POPPED)
	);

	// BLUE SPRUCE WOOD
	public static final Block BLUE_SPRUCE_LOG = register(
			FBlockItemIds.BLUE_SPRUCE_LOG,
			RotatedPillarBlock::new,
			Blocks.logProperties(
					MapColor.PLANT,
					MapColor.COLOR_BROWN,
					SoundType.CHERRY_WOOD
			)
	);
	public static final Block STRIPPED_BLUE_SPRUCE_LOG = register(
			FBlockItemIds.STRIPPED_BLUE_SPRUCE_LOG,
			RotatedPillarBlock::new,
			Blocks.logProperties(
					MapColor.PLANT,
					MapColor.PLANT,
					SoundType.CHERRY_WOOD
			)
	);
	public static final Block BLUE_SPRUCE_WOOD = register(
			FBlockItemIds.BLUE_SPRUCE_WOOD,
			RotatedPillarBlock::new,
			BlockBehaviour.Properties.of()
					.mapColor(MapColor.COLOR_BROWN)
					.instrument(NoteBlockInstrument.BASS)
					.strength(2.0F)
					.sound(SoundType.CHERRY_WOOD)
					.ignitedByLava()
	);
	public static final Block STRIPPED_BLUE_SPRUCE_WOOD = register(
			FBlockItemIds.STRIPPED_BLUE_SPRUCE_WOOD,
			RotatedPillarBlock::new,
			BlockBehaviour.Properties.of()
					.mapColor(MapColor.PLANT)
					.instrument(NoteBlockInstrument.BASS)
					.strength(2.0F)
					.sound(SoundType.CHERRY_WOOD)
					.ignitedByLava()
	);
	public static final Block BLUE_SPRUCE_LEAVES = register(
			FBlockItemIds.BLUE_SPRUCE_LEAVES,
			p -> new UntintedParticleLeavesBlock(
					0.1F,
					FParticles.SNOWFLAKE,
					AmbientLeavesBlockSoundPlayer.noAmbientSound(), p
			),
			BlockBehaviour.Properties.of()
					.mapColor(MapColor.COLOR_LIGHT_BLUE)
					.strength(0.2F)
					.randomTicks()
					.sound(SoundType.CHERRY_LEAVES)
					.noOcclusion()
					.isValidSpawn(Blocks::ocelotOrParrot)
					.isSuffocating(Blocks::never)
					.ignitedByLava()
					.pushReaction(PushReaction.POPPED)
					.isRedstoneConductor(Blocks::never)
	);
	public static final Block BLUE_SPRUCE_SAPLING = register(
			FBlockItemIds.BLUE_SPRUCE_SAPLING,
			p -> new FBlueSpruceSaplingBlock(FTrees.BLUE_SPRUCE_GROWER, p),
			BlockBehaviour.Properties.of()
					.mapColor(MapColor.COLOR_LIGHT_BLUE)
					.noCollision()
					.randomTicks()
					.instabreak()
					.sound(SoundType.CHERRY_SAPLING)
					.pushReaction(PushReaction.POPPED)
	);
	public static final Block POTTED_BLUE_SPRUCE_SAPLING = registerNoItem(
			FBlockIds.POTTED_BLUE_SPRUCE_SAPLING,
			p -> new FlowerPotBlock(BLUE_SPRUCE_SAPLING, p),
			Blocks.flowerPotProperties()
	);
	public static final Block BLUE_SPRUCE_PLANKS = register(
			FBlockItemIds.BLUE_SPRUCE_PLANKS,
			Block::new,
			BlockBehaviour.Properties.of()
					.mapColor(MapColor.COLOR_LIGHT_BLUE)
					.instrument(NoteBlockInstrument.BASS)
					.strength(2.0F, 3.0F)
					.sound(SoundType.CHERRY_WOOD)
					.ignitedByLava()
	);
	public static final Block BLUE_SPRUCE_STAIRS = registerStair(
			FBlockItemIds.BLUE_SPRUCE_STAIRS,
			BLUE_SPRUCE_PLANKS
	);
	public static final Block BLUE_SPRUCE_SLAB = registerSlab(
			FBlockItemIds.BLUE_SPRUCE_SLAB,
			BLUE_SPRUCE_PLANKS
	);
	public static final Block BLUE_SPRUCE_FENCE = register(
			FBlockItemIds.BLUE_SPRUCE_FENCE,
			FenceBlock::new,
			BlockBehaviour.Properties.of()
					.mapColor(BLUE_SPRUCE_PLANKS.defaultMapColor())
					.instrument(NoteBlockInstrument.BASS)
					.strength(2.0F, 3.0F)
					.ignitedByLava()
					.sound(SoundType.CHERRY_WOOD)
	);
	public static final Block BLUE_SPRUCE_FENCE_GATE = register(
			FBlockItemIds.BLUE_SPRUCE_FENCE_GATE,
			p -> new FenceGateBlock(FTrees.BLUE_SPRUCE_WOOD, p),
			BlockBehaviour.Properties.of()
					.mapColor(BLUE_SPRUCE_PLANKS.defaultMapColor())
					.forceSolidOn()
					.instrument(NoteBlockInstrument.BASS)
					.strength(2.0F, 3.0F)
					.ignitedByLava()
	);
	public static final Block BLUE_SPRUCE_DOOR = register(
			FBlockItemIds.BLUE_SPRUCE_DOOR,
			p -> new DoorBlock(FTrees.BLUE_SPRUCE_SET, p),
			BlockBehaviour.Properties.of()
					.mapColor(BLUE_SPRUCE_PLANKS.defaultMapColor())
					.instrument(NoteBlockInstrument.BASS)
					.strength(3.0F)
					.noOcclusion()
					.ignitedByLava()
					.pushReaction(PushReaction.POPPED)
	);
	public static final Block BLUE_SPRUCE_TRAPDOOR = register(
			FBlockItemIds.BLUE_SPRUCE_TRAPDOOR,
			p -> new TrapDoorBlock(FTrees.BLUE_SPRUCE_SET, p),
			BlockBehaviour.Properties.of()
					.mapColor(BLUE_SPRUCE_PLANKS.defaultMapColor())
					.instrument(NoteBlockInstrument.BASS)
					.strength(3.0F)
					.noOcclusion()
					.isValidSpawn(Blocks::never)
					.ignitedByLava()
	);
	public static final Block BLUE_SPRUCE_BUTTON = register(
			FBlockItemIds.BLUE_SPRUCE_BUTTON,
			p -> new ButtonBlock(FTrees.BLUE_SPRUCE_SET, 30, p),
			Blocks.buttonProperties()
	);
	public static final Block BLUE_SPRUCE_PRESSURE_PLATE = register(
			FBlockItemIds.BLUE_SPRUCE_PRESSURE_PLATE,
			p -> new PressurePlateBlock(FTrees.BLUE_SPRUCE_SET, p),
			BlockBehaviour.Properties.of()
					.mapColor(BLUE_SPRUCE_PLANKS.defaultMapColor())
					.forceSolidOn()
					.instrument(NoteBlockInstrument.BASS)
					.noCollision()
					.strength(0.5F)
					.ignitedByLava()
					.pushReaction(PushReaction.POPPED)
	);
	public static final Block BLUE_SPRUCE_SIGN = registerNoItem(
			FBlockItemIds.BLUE_SPRUCE_SIGN.block(),
			p -> new StandingSignBlock(FTrees.BLUE_SPRUCE_WOOD, p),
			BlockBehaviour.Properties.of()
					.mapColor(BLUE_SPRUCE_PLANKS.defaultMapColor())
					.forceSolidOn()
					.instrument(NoteBlockInstrument.BASS)
					.noCollision()
					.strength(1.0F)
					.ignitedByLava()
	);
	public static final Block BLUE_SPRUCE_WALL_SIGN = registerNoItem(
			FBlockIds.BLUE_SPRUCE_WALL_SIGN,
			p -> new WallSignBlock(FTrees.BLUE_SPRUCE_WOOD, p),
			wallVariant(BLUE_SPRUCE_SIGN, true)
					.mapColor(BLUE_SPRUCE_PLANKS.defaultMapColor())
					.forceSolidOn()
					.instrument(NoteBlockInstrument.BASS)
					.noCollision()
					.strength(1.0F)
					.ignitedByLava()
	);
	public static final Block BLUE_SPRUCE_HANGING_SIGN = registerNoItem(
			FBlockItemIds.BLUE_SPRUCE_HANGING_SIGN.block(),
			p -> new CeilingHangingSignBlock(FTrees.BLUE_SPRUCE_WOOD, p),
			BlockBehaviour.Properties.of()
					.mapColor(BLUE_SPRUCE_PLANKS.defaultMapColor())
					.forceSolidOn()
					.instrument(NoteBlockInstrument.BASS)
					.noCollision()
					.strength(1.0F)
					.ignitedByLava()
	);
	public static final Block BLUE_SPRUCE_WALL_HANGING_SIGN = registerNoItem(
			FBlockIds.BLUE_SPRUCE_WALL_HANGING_SIGN,
			p -> new WallHangingSignBlock(FTrees.BLUE_SPRUCE_WOOD, p),
			wallVariant(BLUE_SPRUCE_HANGING_SIGN, true)
					.mapColor(BLUE_SPRUCE_PLANKS.defaultMapColor())
					.forceSolidOn()
					.instrument(NoteBlockInstrument.BASS)
					.noCollision()
					.strength(1.0F)
					.ignitedByLava()
	);
	public static final Block BLUE_SPRUCE_SHELF = register(
			FBlockItemIds.BLUE_SPRUCE_SHELF,
			ShelfBlock::new,
			BlockBehaviour.Properties.of()
					.mapColor(BLUE_SPRUCE_PLANKS.defaultMapColor())
					.instrument(NoteBlockInstrument.BASS)
					.sound(SoundType.SHELF)
					.ignitedByLava()
					.strength(2.0F, 3.0F)
	);

	// ORANGE
	public static final Block ORANGE_LEAVES = register(
			FBlockItemIds.ORANGE_LEAVES,
			p -> new UntintedParticleLeavesBlock(0.01F,
					ColorParticleOption.create(ParticleTypes.TINTED_LEAVES, -9399763),
					AmbientLeavesBlockSoundPlayer.noAmbientSound(), p
			),
			BlockBehaviour.Properties.of()
					.mapColor(MapColor.COLOR_ORANGE)
					.strength(0.2F)
					.randomTicks()
					.sound(SoundType.AZALEA_LEAVES)
					.noOcclusion()
					.isValidSpawn(Blocks::ocelotOrParrot)
					.isSuffocating(Blocks::never)
					.ignitedByLava()
					.pushReaction(PushReaction.POPPED)
					.isRedstoneConductor(Blocks::never)
	);
	public static final Block ORANGE_SAPLING = register(
			FBlockItemIds.ORANGE_SAPLING,
			FOrangeSaplingBlock::new,
			BlockBehaviour.Properties.of()
					.mapColor(MapColor.PLANT)
					.instabreak()
					.sound(SoundType.FLOWERING_AZALEA)
					.noOcclusion()
					.pushReaction(PushReaction.POPPED)
	);
	public static final Block POTTED_ORANGE_SAPLING = registerNoItem(
			FBlockIds.POTTED_ORANGE_SAPLING,
			p -> new FlowerPotBlock(ORANGE_SAPLING, p),
			Blocks.flowerPotProperties()
	);

	// JACARANDA WOOD
	public static final Block JACARANDA_LOG = register(
			FBlockItemIds.JACARANDA_LOG,
			RotatedPillarBlock::new,
			Blocks.logProperties(
					MapColor.PLANT,
					MapColor.COLOR_BROWN,
					SoundType.CHERRY_WOOD
			)
	);
	public static final Block STRIPPED_JACARANDA_LOG = register(
			FBlockItemIds.STRIPPED_JACARANDA_LOG,
			RotatedPillarBlock::new,
			Blocks.logProperties(
					MapColor.PLANT,
					MapColor.PLANT,
					SoundType.CHERRY_WOOD
			)
	);
	public static final Block JACARANDA_WOOD = register(
			FBlockItemIds.JACARANDA_WOOD,
			RotatedPillarBlock::new,
			BlockBehaviour.Properties.of()
					.mapColor(MapColor.COLOR_BROWN)
					.instrument(NoteBlockInstrument.BASS)
					.strength(2.0F)
					.sound(SoundType.CHERRY_WOOD)
					.ignitedByLava()
	);
	public static final Block STRIPPED_JACARANDA_WOOD = register(
			FBlockItemIds.STRIPPED_JACARANDA_WOOD,
			RotatedPillarBlock::new,
			BlockBehaviour.Properties.of()
					.mapColor(MapColor.PLANT)
					.instrument(NoteBlockInstrument.BASS)
					.strength(2.0F)
					.sound(SoundType.CHERRY_WOOD)
					.ignitedByLava()
	);
	public static final Block JACARANDA_LEAVES = register(
			FBlockItemIds.JACARANDA_LEAVES,
			p -> new UntintedParticleLeavesBlock(
					0.1F,
					FParticles.JACARANDA_LEAVES,
					AmbientLeavesBlockSoundPlayer.noAmbientSound(), p
			),
			BlockBehaviour.Properties.of()
					.mapColor(MapColor.COLOR_PURPLE)
					.strength(0.2F)
					.randomTicks()
					.sound(SoundType.CHERRY_LEAVES)
					.noOcclusion()
					.isValidSpawn(Blocks::ocelotOrParrot)
					.isSuffocating(Blocks::never)
					.ignitedByLava()
					.pushReaction(PushReaction.POPPED)
					.isRedstoneConductor(Blocks::never)
	);
	public static final Block JACARANDA_SAPLING = register(
			FBlockItemIds.JACARANDA_SAPLING,
			p -> new SaplingBlock(FTrees.JACARANDA_GROWER, p),
			BlockBehaviour.Properties.of()
					.mapColor(MapColor.COLOR_PURPLE)
					.noCollision()
					.randomTicks()
					.instabreak()
					.sound(SoundType.CHERRY_SAPLING)
					.pushReaction(PushReaction.POPPED)
	);
	public static final Block POTTED_JACARANDA_SAPLING = registerNoItem(
			FBlockIds.POTTED_JACARANDA_SAPLING,
			p -> new FlowerPotBlock(JACARANDA_SAPLING, p),
			Blocks.flowerPotProperties()
	);
	public static final Block JACARANDA_PLANKS = register(
			FBlockItemIds.JACARANDA_PLANKS,
			Block::new,
			BlockBehaviour.Properties.of()
					.mapColor(MapColor.COLOR_PURPLE)
					.instrument(NoteBlockInstrument.BASS)
					.strength(2.0F, 3.0F)
					.sound(SoundType.CHERRY_WOOD)
					.ignitedByLava()
	);
	public static final Block JACARANDA_STAIRS = registerStair(
			FBlockItemIds.JACARANDA_STAIRS,
			JACARANDA_PLANKS
	);
	public static final Block JACARANDA_SLAB = registerSlab(
			FBlockItemIds.JACARANDA_SLAB,
			JACARANDA_PLANKS
	);
	public static final Block JACARANDA_FENCE = register(
			FBlockItemIds.JACARANDA_FENCE,
			FenceBlock::new,
			BlockBehaviour.Properties.of()
					.mapColor(JACARANDA_PLANKS.defaultMapColor())
					.instrument(NoteBlockInstrument.BASS)
					.strength(2.0F, 3.0F)
					.ignitedByLava()
					.sound(SoundType.CHERRY_WOOD)
	);
	public static final Block JACARANDA_FENCE_GATE = register(
			FBlockItemIds.JACARANDA_FENCE_GATE,
			p -> new FenceGateBlock(FTrees.JACARANDA_WOOD, p),
			BlockBehaviour.Properties.of()
					.mapColor(JACARANDA_PLANKS.defaultMapColor())
					.forceSolidOn()
					.instrument(NoteBlockInstrument.BASS)
					.strength(2.0F, 3.0F)
					.ignitedByLava()
	);
	public static final Block JACARANDA_DOOR = register(
			FBlockItemIds.JACARANDA_DOOR,
			p -> new DoorBlock(FTrees.JACARANDA_SET, p),
			BlockBehaviour.Properties.of()
					.mapColor(JACARANDA_PLANKS.defaultMapColor())
					.instrument(NoteBlockInstrument.BASS)
					.strength(3.0F)
					.noOcclusion()
					.ignitedByLava()
					.pushReaction(PushReaction.POPPED)
	);
	public static final Block JACARANDA_TRAPDOOR = register(
			FBlockItemIds.JACARANDA_TRAPDOOR,
			p -> new TrapDoorBlock(FTrees.JACARANDA_SET, p),
			BlockBehaviour.Properties.of()
					.mapColor(JACARANDA_PLANKS.defaultMapColor())
					.instrument(NoteBlockInstrument.BASS)
					.strength(3.0F)
					.noOcclusion()
					.isValidSpawn(Blocks::never)
					.ignitedByLava()
	);
	public static final Block JACARANDA_BUTTON = register(
			FBlockItemIds.JACARANDA_BUTTON,
			p -> new ButtonBlock(FTrees.JACARANDA_SET, 30, p),
			Blocks.buttonProperties()
	);
	public static final Block JACARANDA_PRESSURE_PLATE = register(
			FBlockItemIds.JACARANDA_PRESSURE_PLATE,
			p -> new PressurePlateBlock(FTrees.JACARANDA_SET, p),
			BlockBehaviour.Properties.of()
					.mapColor(JACARANDA_PLANKS.defaultMapColor())
					.forceSolidOn()
					.instrument(NoteBlockInstrument.BASS)
					.noCollision()
					.strength(0.5F)
					.ignitedByLava()
					.pushReaction(PushReaction.POPPED)
	);
	public static final Block JACARANDA_SIGN = registerNoItem(
			FBlockItemIds.JACARANDA_SIGN.block(),
			p -> new StandingSignBlock(FTrees.JACARANDA_WOOD, p),
			BlockBehaviour.Properties.of()
					.mapColor(JACARANDA_PLANKS.defaultMapColor())
					.forceSolidOn()
					.instrument(NoteBlockInstrument.BASS)
					.noCollision()
					.strength(1.0F)
					.ignitedByLava()
	);
	public static final Block JACARANDA_WALL_SIGN = registerNoItem(
			FBlockIds.JACARANDA_WALL_SIGN,
			p -> new WallSignBlock(FTrees.JACARANDA_WOOD, p),
			wallVariant(JACARANDA_SIGN, true)
					.mapColor(JACARANDA_PLANKS.defaultMapColor())
					.forceSolidOn()
					.instrument(NoteBlockInstrument.BASS)
					.noCollision()
					.strength(1.0F)
					.ignitedByLava()
	);
	public static final Block JACARANDA_HANGING_SIGN = registerNoItem(
			FBlockItemIds.JACARANDA_HANGING_SIGN.block(),
			p -> new CeilingHangingSignBlock(FTrees.JACARANDA_WOOD, p),
			BlockBehaviour.Properties.of()
					.mapColor(JACARANDA_PLANKS.defaultMapColor())
					.forceSolidOn()
					.instrument(NoteBlockInstrument.BASS)
					.noCollision()
					.strength(1.0F)
					.ignitedByLava()
	);
	public static final Block JACARANDA_WALL_HANGING_SIGN = registerNoItem(
			FBlockIds.JACARANDA_WALL_HANGING_SIGN,
			p -> new WallHangingSignBlock(FTrees.JACARANDA_WOOD, p),
			wallVariant(JACARANDA_HANGING_SIGN, true)
					.mapColor(JACARANDA_PLANKS.defaultMapColor())
					.forceSolidOn()
					.instrument(NoteBlockInstrument.BASS)
					.noCollision()
					.strength(1.0F)
					.ignitedByLava()
	);
	public static final Block JACARANDA_SHELF = register(
			FBlockItemIds.JACARANDA_SHELF,
			ShelfBlock::new,
			BlockBehaviour.Properties.of()
					.mapColor(JACARANDA_PLANKS.defaultMapColor())
					.instrument(NoteBlockInstrument.BASS)
					.sound(SoundType.SHELF)
					.ignitedByLava()
					.strength(2.0F, 3.0F)
	);

	// PEAR WOOD
	public static final Block PEAR_LOG = register(
			FBlockItemIds.PEAR_LOG,
			RotatedPillarBlock::new,
			Blocks.logProperties(
					MapColor.PLANT,
					MapColor.COLOR_BROWN,
					SoundType.CHERRY_WOOD
			)
	);
	public static final Block STRIPPED_PEAR_LOG = register(
			FBlockItemIds.STRIPPED_PEAR_LOG,
			RotatedPillarBlock::new,
			Blocks.logProperties(
					MapColor.PLANT,
					MapColor.PLANT,
					SoundType.CHERRY_WOOD
			)
	);
	public static final Block PEAR_WOOD = register(
			FBlockItemIds.PEAR_WOOD,
			RotatedPillarBlock::new,
			BlockBehaviour.Properties.of()
					.mapColor(MapColor.COLOR_BROWN)
					.instrument(NoteBlockInstrument.BASS)
					.strength(2.0F)
					.sound(SoundType.CHERRY_WOOD)
					.ignitedByLava()
	);
	public static final Block STRIPPED_PEAR_WOOD = register(
			FBlockItemIds.STRIPPED_PEAR_WOOD,
			RotatedPillarBlock::new,
			BlockBehaviour.Properties.of()
					.mapColor(MapColor.PLANT)
					.instrument(NoteBlockInstrument.BASS)
					.strength(2.0F)
					.sound(SoundType.CHERRY_WOOD)
					.ignitedByLava()
	);
	public static final Block PEAR_LEAVES = register(
			FBlockItemIds.PEAR_LEAVES,
			p -> new UntintedParticleLeavesBlock(
					0.1F,
					FParticles.PEAR_LEAVES,
					AmbientLeavesBlockSoundPlayer.noAmbientSound(), p
			),
			BlockBehaviour.Properties.of()
					.mapColor(MapColor.QUARTZ)
					.strength(0.2F)
					.randomTicks()
					.sound(SoundType.CHERRY_LEAVES)
					.noOcclusion()
					.isValidSpawn(Blocks::ocelotOrParrot)
					.isSuffocating(Blocks::never)
					.ignitedByLava()
					.pushReaction(PushReaction.POPPED)
					.isRedstoneConductor(Blocks::never)
	);
	public static final Block PEAR_SAPLING = register(
			FBlockItemIds.PEAR_SAPLING,
			p -> new SaplingBlock(FTrees.PEAR_GROWER, p),
			BlockBehaviour.Properties.of()
					.mapColor(MapColor.QUARTZ)
					.noCollision()
					.randomTicks()
					.instabreak()
					.sound(SoundType.CHERRY_SAPLING)
					.pushReaction(PushReaction.POPPED)
	);
	public static final Block POTTED_PEAR_SAPLING = registerNoItem(
			FBlockIds.POTTED_PEAR_SAPLING,
			p -> new FlowerPotBlock(PEAR_SAPLING, p),
			Blocks.flowerPotProperties()
	);
	public static final Block PEAR_PLANKS = register(
			FBlockItemIds.PEAR_PLANKS,
			Block::new,
			BlockBehaviour.Properties.of()
					.mapColor(MapColor.PLANT)
					.instrument(NoteBlockInstrument.BASS)
					.strength(2.0F, 3.0F)
					.sound(SoundType.CHERRY_WOOD)
					.ignitedByLava()
	);
	public static final Block PEAR_STAIRS = registerStair(
			FBlockItemIds.PEAR_STAIRS,
			PEAR_PLANKS
	);
	public static final Block PEAR_SLAB = registerSlab(
			FBlockItemIds.PEAR_SLAB,
			PEAR_PLANKS
	);
	public static final Block PEAR_FENCE = register(
			FBlockItemIds.PEAR_FENCE,
			FenceBlock::new,
			BlockBehaviour.Properties.of()
					.mapColor(PEAR_PLANKS.defaultMapColor())
					.instrument(NoteBlockInstrument.BASS)
					.strength(2.0F, 3.0F)
					.ignitedByLava()
					.sound(SoundType.CHERRY_WOOD)
	);
	public static final Block PEAR_FENCE_GATE = register(
			FBlockItemIds.PEAR_FENCE_GATE,
			p -> new FenceGateBlock(FTrees.PEAR_WOOD, p),
			BlockBehaviour.Properties.of()
					.mapColor(PEAR_PLANKS.defaultMapColor())
					.forceSolidOn()
					.instrument(NoteBlockInstrument.BASS)
					.strength(2.0F, 3.0F)
					.ignitedByLava()
	);
	public static final Block PEAR_DOOR = register(
			FBlockItemIds.PEAR_DOOR,
			p -> new DoorBlock(FTrees.PEAR_SET, p),
			BlockBehaviour.Properties.of()
					.mapColor(PEAR_PLANKS.defaultMapColor())
					.instrument(NoteBlockInstrument.BASS)
					.strength(3.0F)
					.noOcclusion()
					.ignitedByLava()
					.pushReaction(PushReaction.POPPED)
	);
	public static final Block PEAR_TRAPDOOR = register(
			FBlockItemIds.PEAR_TRAPDOOR,
			p -> new TrapDoorBlock(FTrees.PEAR_SET, p),
			BlockBehaviour.Properties.of()
					.mapColor(PEAR_PLANKS.defaultMapColor())
					.instrument(NoteBlockInstrument.BASS)
					.strength(3.0F)
					.noOcclusion()
					.isValidSpawn(Blocks::never)
					.ignitedByLava()
	);
	public static final Block PEAR_BUTTON = register(
			FBlockItemIds.PEAR_BUTTON,
			p -> new ButtonBlock(FTrees.PEAR_SET, 30, p),
			Blocks.buttonProperties()
	);
	public static final Block PEAR_PRESSURE_PLATE = register(
			FBlockItemIds.PEAR_PRESSURE_PLATE,
			p -> new PressurePlateBlock(FTrees.PEAR_SET, p),
			BlockBehaviour.Properties.of()
					.mapColor(PEAR_PLANKS.defaultMapColor())
					.forceSolidOn()
					.instrument(NoteBlockInstrument.BASS)
					.noCollision()
					.strength(0.5F)
					.ignitedByLava()
					.pushReaction(PushReaction.POPPED)
	);
	public static final Block PEAR_SIGN = registerNoItem(
			FBlockItemIds.PEAR_SIGN.block(),
			p -> new StandingSignBlock(FTrees.PEAR_WOOD, p),
			BlockBehaviour.Properties.of()
					.mapColor(PEAR_PLANKS.defaultMapColor())
					.forceSolidOn()
					.instrument(NoteBlockInstrument.BASS)
					.noCollision()
					.strength(1.0F)
					.ignitedByLava()
	);
	public static final Block PEAR_WALL_SIGN = registerNoItem(
			FBlockIds.PEAR_WALL_SIGN,
			p -> new WallSignBlock(FTrees.PEAR_WOOD, p),
			wallVariant(PEAR_SIGN, true)
					.mapColor(PEAR_PLANKS.defaultMapColor())
					.forceSolidOn()
					.instrument(NoteBlockInstrument.BASS)
					.noCollision()
					.strength(1.0F)
					.ignitedByLava()
	);
	public static final Block PEAR_HANGING_SIGN = registerNoItem(
			FBlockItemIds.PEAR_HANGING_SIGN.block(),
			p -> new CeilingHangingSignBlock(FTrees.PEAR_WOOD, p),
			BlockBehaviour.Properties.of()
					.mapColor(PEAR_PLANKS.defaultMapColor())
					.forceSolidOn()
					.instrument(NoteBlockInstrument.BASS)
					.noCollision()
					.strength(1.0F)
					.ignitedByLava()
	);
	public static final Block PEAR_WALL_HANGING_SIGN = registerNoItem(
			FBlockIds.PEAR_WALL_HANGING_SIGN,
			p -> new WallHangingSignBlock(FTrees.PEAR_WOOD, p),
			wallVariant(PEAR_HANGING_SIGN, true)
					.mapColor(PEAR_PLANKS.defaultMapColor())
					.forceSolidOn()
					.instrument(NoteBlockInstrument.BASS)
					.noCollision()
					.strength(1.0F)
					.ignitedByLava()
	);
	public static final Block PEAR_SHELF = register(
			FBlockItemIds.PEAR_SHELF,
			ShelfBlock::new,
			BlockBehaviour.Properties.of()
					.mapColor(PEAR_PLANKS.defaultMapColor())
					.instrument(NoteBlockInstrument.BASS)
					.sound(SoundType.SHELF)
					.ignitedByLava()
					.strength(2.0F, 3.0F)
	);

	// TRANSIUM
	public static final Block TRANSIUM_BLOCK = register(
			FBlockItemIds.TRANSIUM_BLOCK,
			Block::new,
			BlockBehaviour.Properties.of()
					.mapColor(MapColor.COLOR_PINK)
					.instrument(NoteBlockInstrument.BELL)
					.requiresCorrectToolForDrops()
					.strength(5.0F, 6.0F)
					.sound(SoundType.AMETHYST)
	);

	// ROSE QUARTZ
	public static final BlockSetType ROSE_QUARTZ_SET_TYPE = new BlockSetType(
			"rose_quartz",
			true,
			true,
			true,
			BlockSetType.PressurePlateSensitivity.EVERYTHING,
			SoundType.AMETHYST,
			SoundEvents.IRON_DOOR_CLOSE,
			SoundEvents.IRON_DOOR_OPEN,
			SoundEvents.IRON_TRAPDOOR_CLOSE,
			SoundEvents.IRON_TRAPDOOR_OPEN,
			SoundEvents.METAL_PRESSURE_PLATE_CLICK_OFF,
			SoundEvents.METAL_PRESSURE_PLATE_CLICK_ON,
			SoundEvents.STONE_BUTTON_CLICK_OFF,
			SoundEvents.STONE_BUTTON_CLICK_ON
	);

	public static final Block ROSE_QUARTZ_ORE = register(
			FBlockItemIds.ROSE_QUARTZ_ORE,
			p -> new DropExperienceBlock(UniformInt.of(3, 7), p),
			BlockBehaviour.Properties.of()
					.mapColor(MapColor.SAND)
					.instrument(NoteBlockInstrument.BASEDRUM)
					.requiresCorrectToolForDrops()
					.strength(3.0F, 3.0F)
					.sound(SoundType.ANCIENT_DEBRIS)
	);
	public static final Block ROSE_QUARTZ_BLOCK = register(
			FBlockItemIds.ROSE_QUARTZ_BLOCK,
			Block::new,
			BlockBehaviour.Properties.of()
					.mapColor(MapColor.COLOR_PINK)
					.instrument(NoteBlockInstrument.BELL)
					.requiresCorrectToolForDrops()
					.strength(5.0F, 6.0F)
					.sound(SoundType.AMETHYST)
	);
	public static final Block ROSE_QUARTZ_BRICKS = register(
			FBlockItemIds.ROSE_QUARTZ_BRICKS,
			Block::new,
			BlockBehaviour.Properties.of()
					.mapColor(MapColor.COLOR_PINK)
					.instrument(NoteBlockInstrument.BELL)
					.requiresCorrectToolForDrops()
					.strength(1.5F, 6.0F)
					.sound(SoundType.AMETHYST)
	);
	public static final Block ROSE_QUARTZ_BRICK_STAIRS = registerStair(
			FBlockItemIds.ROSE_QUARTZ_BRICK_STAIRS, ROSE_QUARTZ_BRICKS);
	public static final Block ROSE_QUARTZ_BRICK_SLAB = registerSlab(
			FBlockItemIds.ROSE_QUARTZ_BRICK_SLAB, ROSE_QUARTZ_BRICKS);
	public static final Block ROSE_QUARTZ_BRICK_WALL = registerWall(
			FBlockItemIds.ROSE_QUARTZ_BRICK_WALL, ROSE_QUARTZ_BRICKS);
	public static final Block CHISELED_ROSE_QUARTZ_BRICKS = register(
			FBlockItemIds.CHISELED_ROSE_QUARTZ_BRICKS,
			Block::new,
			BlockBehaviour.Properties.of()
					.mapColor(MapColor.COLOR_PINK)
					.instrument(NoteBlockInstrument.BELL)
					.requiresCorrectToolForDrops()
					.strength(1.5F, 6.0f)
					.sound(SoundType.AMETHYST)
	);
	public static final Block ROSE_QUARTZ_DOOR = register(
			FBlockItemIds.ROSE_QUARTZ_DOOR,
			p -> new DoorBlock(ROSE_QUARTZ_SET_TYPE, p),
			BlockBehaviour.Properties.of()
					.mapColor(MapColor.COLOR_PINK)
					.requiresCorrectToolForDrops()
					.strength(5.0F)
					.sound(SoundType.AMETHYST)
					.noOcclusion()
					.pushReaction(PushReaction.POPPED)
	);
	public static final Block ROSE_QUARTZ_TRAPDOOR = register(
			FBlockItemIds.ROSE_QUARTZ_TRAPDOOR,
			p -> new TrapDoorBlock(ROSE_QUARTZ_SET_TYPE, p),
			BlockBehaviour.Properties.of()
					.mapColor(MapColor.COLOR_PINK)
					.requiresCorrectToolForDrops()
					.strength(5.0F)
					.sound(SoundType.AMETHYST)
					.noOcclusion()
					.isValidSpawn(Blocks::never)
	);
	public static final Block ROSE_QUARTZ_LADDER = register(
			FBlockItemIds.ROSE_QUARTZ_LADDER,
			LadderBlock::new,
			BlockBehaviour.Properties.of()
					.mapColor(MapColor.COLOR_PINK)
					.requiresCorrectToolForDrops()
					.strength(0.8F)
					.sound(SoundType.LADDER)
					.noOcclusion()
					.pushReaction(PushReaction.POPPED)
	);
	public static final Block ROSE_QUARTZ_BARS = register(
			FBlockItemIds.ROSE_QUARTZ_BARS,
			IronBarsBlock::new,
			BlockBehaviour.Properties.of()
					.mapColor(MapColor.COLOR_PINK)
					.requiresCorrectToolForDrops()
					.strength(5.0F)
					.sound(SoundType.AMETHYST)
					.noOcclusion()
	);
	public static final Block ROSE_QUARTZ_CHAIN = register(
			FBlockItemIds.ROSE_QUARTZ_CHAIN,
			ChainBlock::new,
			BlockBehaviour.Properties.of()
					.mapColor(MapColor.COLOR_PINK)
					.requiresCorrectToolForDrops()
					.strength(5.0F)
					.sound(SoundType.CHAIN)
					.forceSolidOn()
					.noOcclusion()
	);
	public static final Block ROSE_QUARTZ_LANTERN = register(
			FBlockItemIds.ROSE_QUARTZ_LANTERN,
			LanternBlock::new,
			BlockBehaviour.Properties.of()
					.mapColor(MapColor.COLOR_PINK)
					.requiresCorrectToolForDrops()
					.strength(3.5F)
					.sound(SoundType.LANTERN)
					.lightLevel(state -> 15)
					.forceSolidOn()
					.noOcclusion()
					.pushReaction(PushReaction.POPPED)
	);
	public static final Block ROSE_QUARTZ_PRESSURE_PLATE = register(
			FBlockItemIds.ROSE_QUARTZ_PRESSURE_PLATE,
			p -> new PressurePlateBlock(ROSE_QUARTZ_SET_TYPE, p),
			BlockBehaviour.Properties.of()
					.mapColor(MapColor.COLOR_PINK)
					.instrument(NoteBlockInstrument.BELL)
					.requiresCorrectToolForDrops()
					.strength(0.5F)
					.sound(SoundType.AMETHYST)
					.forceSolidOn()
					.noOcclusion()
					.pushReaction(PushReaction.POPPED)
	);
	public static final Block ROSE_QUARTZ_BUTTON = register(
			FBlockItemIds.ROSE_QUARTZ_BUTTON,
			p -> new ButtonBlock(ROSE_QUARTZ_SET_TYPE, 30, p),
			BlockBehaviour.Properties.of()
					.mapColor(MapColor.COLOR_PINK)
					.requiresCorrectToolForDrops()
					.strength(0.5F)
					.sound(SoundType.AMETHYST)
					.noCollision()
					.pushReaction(PushReaction.POPPED)
	);

	// GOLEM HEADS
	public static final Block GOLEM_HEAD_AMETHYST = registerNoItem(
			FBlockItemIds.GOLEM_HEAD_AMETHYST.block(),
			p -> new FSkullBlock(FSkullBlock.Types.AMETHYST, p),
			BlockBehaviour.Properties.of()
					.strength(1.0F)
					.pushReaction(PushReaction.POPPED)
					.noOcclusion()
					.requiresCorrectToolForDrops()
	);
	public static final Block GOLEM_WALL_HEAD_AMETHYST = registerNoItem(
			FBlockItemIds.GOLEM_WALL_HEAD_AMETHYST.block(),
			p -> new FWallSkullBlock(FSkullBlock.Types.AMETHYST, p),
			wallVariant(GOLEM_HEAD_AMETHYST, true)
					.strength(1.0F)
					.pushReaction(PushReaction.POPPED)
					.requiresCorrectToolForDrops()
	);
	public static final Block GOLEM_HEAD_COAL = registerNoItem(
			FBlockItemIds.GOLEM_HEAD_COAL.block(),
			p -> new FSkullBlock(FSkullBlock.Types.COAL, p),
			BlockBehaviour.Properties.of()
					.strength(1.0F)
					.pushReaction(PushReaction.POPPED)
					.noOcclusion()
					.requiresCorrectToolForDrops()
	);
	public static final Block GOLEM_WALL_HEAD_COAL = registerNoItem(
			FBlockItemIds.GOLEM_WALL_HEAD_COAL.block(),
			p -> new FWallSkullBlock(FSkullBlock.Types.COAL, p),
			wallVariant(GOLEM_HEAD_COAL, true)
					.strength(1.0F)
					.pushReaction(PushReaction.POPPED)
					.requiresCorrectToolForDrops()
	);
	public static final Block GOLEM_HEAD_DIAMOND = registerNoItem(
			FBlockItemIds.GOLEM_HEAD_DIAMOND.block(),
			p -> new FSkullBlock(FSkullBlock.Types.DIAMOND, p),
			BlockBehaviour.Properties.of()
					.strength(1.0F)
					.pushReaction(PushReaction.POPPED)
					.noOcclusion()
					.requiresCorrectToolForDrops()
	);
	public static final Block GOLEM_WALL_HEAD_DIAMOND = registerNoItem(
			FBlockItemIds.GOLEM_WALL_HEAD_DIAMOND.block(),
			p -> new FWallSkullBlock(FSkullBlock.Types.DIAMOND, p),
			wallVariant(GOLEM_HEAD_DIAMOND, true)
					.strength(1.0F)
					.pushReaction(PushReaction.POPPED)
					.requiresCorrectToolForDrops()
	);
	public static final Block GOLEM_HEAD_EMERALD = registerNoItem(
			FBlockItemIds.GOLEM_HEAD_EMERALD.block(),
			p -> new FSkullBlock(FSkullBlock.Types.EMERALD, p),
			BlockBehaviour.Properties.of()
					.instrument(NoteBlockInstrument.BIT)
					.strength(1.0F)
					.pushReaction(PushReaction.POPPED)
					.noOcclusion()
					.requiresCorrectToolForDrops()
	);
	public static final Block GOLEM_WALL_HEAD_EMERALD = registerNoItem(
			FBlockItemIds.GOLEM_WALL_HEAD_EMERALD.block(),
			p -> new FWallSkullBlock(FSkullBlock.Types.EMERALD, p),
			wallVariant(GOLEM_HEAD_EMERALD, true)
					.strength(1.0F)
					.pushReaction(PushReaction.POPPED)
					.requiresCorrectToolForDrops()
	);
	public static final Block GOLEM_HEAD_GOLD = registerNoItem(
			FBlockItemIds.GOLEM_HEAD_GOLD.block(),
			p -> new FSkullBlock(FSkullBlock.Types.GOLD, p),
			BlockBehaviour.Properties.of()
					.instrument(NoteBlockInstrument.BELL)
					.strength(1.0F)
					.pushReaction(PushReaction.POPPED)
					.noOcclusion()
					.requiresCorrectToolForDrops()
	);
	public static final Block GOLEM_WALL_HEAD_GOLD = registerNoItem(
			FBlockItemIds.GOLEM_WALL_HEAD_GOLD.block(),
			p -> new FWallSkullBlock(FSkullBlock.Types.GOLD, p),
			wallVariant(GOLEM_HEAD_GOLD, true)
					.strength(1.0F)
					.pushReaction(PushReaction.POPPED)
					.requiresCorrectToolForDrops()
	);
	public static final Block GOLEM_HEAD_IRON = registerNoItem(
			FBlockItemIds.GOLEM_HEAD_IRON.block(),
			(p) -> new FSkullBlock(FSkullBlock.Types.IRON, p),
			BlockBehaviour.Properties.of()
					.instrument(NoteBlockInstrument.IRON_XYLOPHONE)
					.strength(1.0F)
					.pushReaction(PushReaction.POPPED)
					.noOcclusion()
					.requiresCorrectToolForDrops()
	);
	public static final Block GOLEM_WALL_HEAD_IRON = registerNoItem(
			FBlockItemIds.GOLEM_WALL_HEAD_IRON.block(),
			(p) -> new FWallSkullBlock(FSkullBlock.Types.IRON, p),
			wallVariant(GOLEM_HEAD_IRON, true)
					.strength(1.0F)
					.pushReaction(PushReaction.POPPED)
					.requiresCorrectToolForDrops()
	);
	public static final Block GOLEM_HEAD_LAPIS = registerNoItem(
			FBlockItemIds.GOLEM_HEAD_LAPIS.block(),
			p -> new FSkullBlock(FSkullBlock.Types.LAPIS, p),
			BlockBehaviour.Properties.of()
					.strength(1.0F)
					.pushReaction(PushReaction.POPPED)
					.noOcclusion()
					.requiresCorrectToolForDrops()
	);
	public static final Block GOLEM_WALL_HEAD_LAPIS = registerNoItem(
			FBlockItemIds.GOLEM_WALL_HEAD_LAPIS.block(),
			p -> new FWallSkullBlock(FSkullBlock.Types.LAPIS, p),
			wallVariant(GOLEM_HEAD_LAPIS, true)
					.strength(1.0F)
					.pushReaction(PushReaction.POPPED)
					.requiresCorrectToolForDrops()
	);
	public static final Block GOLEM_HEAD_NETHERITE = registerNoItem(
			FBlockItemIds.GOLEM_HEAD_NETHERITE.block(),
			p -> new FSkullBlock(FSkullBlock.Types.NETHERITE, p),
			BlockBehaviour.Properties.of()
					.strength(1.0F)
					.pushReaction(PushReaction.POPPED)
					.noOcclusion()
					.requiresCorrectToolForDrops()
	);
	public static final Block GOLEM_WALL_HEAD_NETHERITE = registerNoItem(
			FBlockItemIds.GOLEM_WALL_HEAD_NETHERITE.block(),
			p -> new FWallSkullBlock(FSkullBlock.Types.NETHERITE, p),
			wallVariant(GOLEM_HEAD_NETHERITE, true)
					.strength(1.0F)
					.pushReaction(PushReaction.POPPED)
					.requiresCorrectToolForDrops()
	);
	public static final Block GOLEM_HEAD_REDSTONE = registerNoItem(
			FBlockItemIds.GOLEM_HEAD_REDSTONE.block(),
			p -> new FSkullBlock(FSkullBlock.Types.REDSTONE, p),
			BlockBehaviour.Properties.of()
					.strength(1.0F)
					.pushReaction(PushReaction.POPPED)
					.noOcclusion()
					.requiresCorrectToolForDrops()
	);
	public static final Block GOLEM_WALL_HEAD_REDSTONE = registerNoItem(
			FBlockItemIds.GOLEM_WALL_HEAD_REDSTONE.block(),
			p -> new FWallSkullBlock(FSkullBlock.Types.REDSTONE, p),
			wallVariant(GOLEM_HEAD_REDSTONE, true)
					.strength(1.0F)
					.pushReaction(PushReaction.POPPED)
					.requiresCorrectToolForDrops()
	);

	// items
	static {
		registerGolemHeadItem(FBlockItemIds.GOLEM_HEAD_AMETHYST, GOLEM_HEAD_AMETHYST, GOLEM_WALL_HEAD_AMETHYST);
		registerGolemHeadItem(FBlockItemIds.GOLEM_HEAD_COAL, GOLEM_HEAD_COAL, GOLEM_WALL_HEAD_COAL);
		registerGolemHeadItem(FBlockItemIds.GOLEM_HEAD_DIAMOND, GOLEM_HEAD_DIAMOND, GOLEM_WALL_HEAD_DIAMOND);
		registerGolemHeadItem(FBlockItemIds.GOLEM_HEAD_EMERALD, GOLEM_HEAD_EMERALD, GOLEM_WALL_HEAD_EMERALD);
		registerGolemHeadItem(FBlockItemIds.GOLEM_HEAD_GOLD, GOLEM_HEAD_GOLD, GOLEM_WALL_HEAD_GOLD);
		registerGolemHeadItem(FBlockItemIds.GOLEM_HEAD_IRON, GOLEM_HEAD_IRON, GOLEM_WALL_HEAD_IRON);
		registerGolemHeadItem(FBlockItemIds.GOLEM_HEAD_LAPIS, GOLEM_HEAD_LAPIS, GOLEM_WALL_HEAD_LAPIS);
		registerGolemHeadItem(FBlockItemIds.GOLEM_HEAD_NETHERITE, GOLEM_HEAD_NETHERITE, GOLEM_WALL_HEAD_NETHERITE);
		registerGolemHeadItem(FBlockItemIds.GOLEM_HEAD_REDSTONE, GOLEM_HEAD_REDSTONE, GOLEM_WALL_HEAD_REDSTONE);
	}

	// ----------------------
	// FUNCTIONS
 	// ----------------------

	private static BlockBehaviour.Properties wallVariant(final Block standingBlock, final boolean copyName) {
		BlockBehaviour.Properties wallProperties = BlockBehaviour.Properties.of().overrideLootTable(standingBlock.getLootTable());
		if (copyName) {
			wallProperties = wallProperties.overrideDescription(standingBlock.getDescriptionId());
		}
		return wallProperties;
	}

	// block with item
	private static Block register(BlockItemId id, Function<BlockBehaviour.Properties, Block> blockFactory, BlockBehaviour.Properties properties) {
		Block block = registerNoItem(id.block(), blockFactory, properties);
		Item.Properties props = new Item.Properties().useBlockDescriptionPrefix().setId(id.item());
		if (id.block().identifier().getPath().contains("rose_quartz")) {
			props.rarity(Rarity.EPIC);
		}
		BlockItem blockItem = new BlockItem(block, props);
		Registry.register(BuiltInRegistries.ITEM, id.item(), blockItem);
		return block;
	}

	// block without item
	private static Block registerNoItem(ResourceKey<Block> id, Function<BlockBehaviour.Properties, Block> blockFactory, BlockBehaviour.Properties properties) {
		return Registry.register(BuiltInRegistries.BLOCK, id, blockFactory.apply(properties.setId(id)));
	}

	// register flower
	private static Block registerFlower(BlockItemId id, Holder<MobEffect> effect, float seconds) {
		return register(id, p -> new FlowerBlock(effect, seconds, p), flower());
	}

	// register flower pot
	private static Block registerFlowerPot(Block flower, ResourceKey<Block> pot) {
		return registerNoItem(pot, p -> new FlowerPotBlock(flower, p), Blocks.flowerPotProperties());
	}

	// register cactus flower
	private static Block registerCactusFlower(BlockItemId id) {
		return register(id, CactusFlowerBlock::new, BlockBehaviour.Properties.of().mapColor(MapColor.PLANT).noCollision().instabreak().ignitedByLava().sound(SoundType.CACTUS_FLOWER).pushReaction(PushReaction.POPPED));
	}

	// register crop
	private static Block registerCrop(final BlockItemId id, final Function<BlockBehaviour.Properties, Block> factory, final BlockBehaviour.Properties properties) {
		return registerNoItem(id.block(), factory, properties);
	}

	// register stair
	private static Block registerStair(final BlockItemId id, final Block base) {
		return register(id, p -> new StairBlock(base.defaultBlockState(), p), BlockBehaviour.Properties.ofFullCopy(base).isViewBlocking(NEAR_PLANE_INTERSECTS_OUTLINE));
	}

	// register slab
	private static Block registerSlab(final BlockItemId id, final Block base) {
		return register(id, SlabBlock::new, BlockBehaviour.Properties.ofFullCopy(base).isViewBlocking(NEAR_PLANE_INTERSECTS_OUTLINE));
	}

	// register wall
	private static Block registerWall(final BlockItemId id, final Block base) {
		return register(id, WallBlock::new, BlockBehaviour.Properties.ofFullCopy(base).forceSolidOn());
	}

	// register golem head item
	private static void registerGolemHeadItem(BlockItemId id, Block standingBlock, Block wallBlock) {
		Registry.register(BuiltInRegistries.ITEM, id.item(), new FGolemHeadItem(standingBlock, wallBlock, new Item.Properties().useBlockDescriptionPrefix().setId(id.item())));
	}

	// helpers
	private static final BlockBehaviour.StateArgumentPredicate<AABB> NEAR_PLANE_INTERSECTS_OUTLINE = (state, level, blockPos, nearPlaneBox) -> {
		for (AABB outlineBox : state.getOcclusionShape().toAabbs()) {
			if (outlineBox.move(blockPos).intersects(nearPlaneBox)) {
				return true;
			}
		}
		return false;
	};

	public static BlockBehaviour.Properties flower() {
		return BlockBehaviour.Properties.of()
				.mapColor(MapColor.PLANT).noCollision().instabreak().sound(SoundType.GRASS)
				.offsetType(BlockBehaviour.OffsetType.XZ).pushReaction(PushReaction.POPPED);
	}

	public static BlockBehaviour.Properties petals() {
		return BlockBehaviour.Properties.of()
				.mapColor(MapColor.PLANT).noCollision()
				.sound(SoundType.PINK_PETALS).pushReaction(PushReaction.POPPED);
	}

	public static BlockBehaviour.Properties bush() {
		return BlockBehaviour.Properties.of()
				.mapColor(MapColor.PLANT).replaceable().noCollision()
				.instabreak().sound(SoundType.GRASS)
				.ignitedByLava().pushReaction(PushReaction.POPPED);
	}

	public static BlockBehaviour.Properties grass() {
		return BlockBehaviour.Properties.of()
				.mapColor(MapColor.PLANT).replaceable().noCollision()
				.instabreak().sound(SoundType.GRASS).offsetType(BlockBehaviour.OffsetType.XZ)
				.ignitedByLava().pushReaction(PushReaction.POPPED);
	}

	public static void init() {}
}