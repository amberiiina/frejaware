package se.frejaware.Blocks;

import net.fabricmc.fabric.api.object.builder.v1.block.entity.FabricBlockEntityTypeBuilder;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.entity.BlockEntityTypes;
import se.frejaware.Blocks.Custom.IronBell.FIronBellBlockEntity;
import se.frejaware.F;

public class FBlockEntityTypes {
	public static final BlockEntityType<FIronBellBlockEntity> IRON_BELL = register("iron_bell", FIronBellBlockEntity::new, FBlocks.IRON_BELL);

	private static <T extends BlockEntity> BlockEntityType<T> register(String name, FabricBlockEntityTypeBuilder.Factory<? extends T> entityFactory, Block... blocks) {
		return Registry.register(BuiltInRegistries.BLOCK_ENTITY_TYPE, F.id(name), FabricBlockEntityTypeBuilder.<T>create(entityFactory, blocks).build());
	}

	public static void init() {
		BlockEntityTypes.BELL.addValidBlock(FBlocks.IRON_BELL);
		BlockEntityTypes.JUKEBOX.addValidBlock(FBlocks.CHERRY_JUKEBOX);

		BlockEntityTypes.SHELF.addValidBlock(FBlocks.BLUE_SPRUCE_SHELF);
		BlockEntityTypes.SIGN.addValidBlock(FBlocks.BLUE_SPRUCE_SIGN);
		BlockEntityTypes.SIGN.addValidBlock(FBlocks.BLUE_SPRUCE_WALL_SIGN);
		BlockEntityTypes.HANGING_SIGN.addValidBlock(FBlocks.BLUE_SPRUCE_HANGING_SIGN);
		BlockEntityTypes.HANGING_SIGN.addValidBlock(FBlocks.BLUE_SPRUCE_WALL_HANGING_SIGN);

		BlockEntityTypes.SHELF.addValidBlock(FBlocks.JACARANDA_SHELF);
		BlockEntityTypes.SIGN.addValidBlock(FBlocks.JACARANDA_SIGN);
		BlockEntityTypes.SIGN.addValidBlock(FBlocks.JACARANDA_WALL_SIGN);
		BlockEntityTypes.HANGING_SIGN.addValidBlock(FBlocks.JACARANDA_HANGING_SIGN);
		BlockEntityTypes.HANGING_SIGN.addValidBlock(FBlocks.JACARANDA_WALL_HANGING_SIGN);

		BlockEntityTypes.SHELF.addValidBlock(FBlocks.PEAR_SHELF);
		BlockEntityTypes.SIGN.addValidBlock(FBlocks.PEAR_SIGN);
		BlockEntityTypes.SIGN.addValidBlock(FBlocks.PEAR_WALL_SIGN);
		BlockEntityTypes.HANGING_SIGN.addValidBlock(FBlocks.PEAR_HANGING_SIGN);
		BlockEntityTypes.HANGING_SIGN.addValidBlock(FBlocks.PEAR_WALL_HANGING_SIGN);
	}
}