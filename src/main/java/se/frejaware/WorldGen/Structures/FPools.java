package se.frejaware.WorldGen.Structures;

import com.mojang.datafixers.util.Pair;
import net.minecraft.core.Holder;
import net.minecraft.core.HolderGetter;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.worldgen.BootstrapContext;
import net.minecraft.data.worldgen.Pools;
import net.minecraft.data.worldgen.ProcessorLists;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.level.levelgen.structure.pools.StructurePoolElement;
import net.minecraft.world.level.levelgen.structure.pools.StructureTemplatePool;
import net.minecraft.world.level.levelgen.structure.templatesystem.StructureProcessorList;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Function;

public class FPools {
	public static void bootstrap(BootstrapContext<StructureTemplatePool> context) {
		// ----------------------
		// PEAR
		// ----------------------

		register(context, FStructureKeys.PEAR_ARCH_POOL, "pear/arch");
		register(context, FStructureKeys.PEAR_BENCH_POOL, "pear/bench");
		register(context, FStructureKeys.PEAR_BERRY_FARM_POOL, "pear/berry_farm");
		register(context, FStructureKeys.PEAR_STONE_POOL, "pear/stone_sulfur");

		// ----------------------
		// JACARANDA
		// ----------------------

		register(context, FStructureKeys.JACARANDA_AMETHYST_POOL, "jacaranda/amethyst");
		register(context, FStructureKeys.JACARANDA_ARCH_POOL, "jacaranda/arch");
		register(context, FStructureKeys.JACARANDA_FLOWER_BOX_POOL, "jacaranda/flower_box_1", "jacaranda/flower_box_2", "jacaranda/flower_box_3", "jacaranda/flower_box_4");
		register(context, FStructureKeys.JACARANDA_POT_POOL, "jacaranda/pot_copper", "jacaranda/pot_stone");
		register(context, FStructureKeys.JACARANDA_STONE_POOL, "jacaranda/stone_andesite", "jacaranda/stone_diorite");
		register(context, FStructureKeys.JACARANDA_WELL_POOL, "jacaranda/well");

		// ----------------------
		// ORCHARD
		// ----------------------

		register(context, FStructureKeys.ORCHARD_ARCH_POOL, "orchard/arch", "orchard/arch_lantern", "orchard/arch_lantern_low");
		register(context, FStructureKeys.ORCHARD_BIG_POT_POOL, "orchard/big_pot_orange", "orchard/big_pot_pear");
		register(context, FStructureKeys.ORCHARD_FARM_POOL, "orchard/farm", "orchard/farm_pineapple");
		register(context, FStructureKeys.ORCHARD_GARDEN_SHED_POOL, "orchard/garden_shed/top");
		register(context, FStructureKeys.ORCHARD_GREENHOUSE_POOL, "orchard/greenhouse", "orchard/greenhouse_abandoned");
		register(context, FStructureKeys.ORCHARD_LOG_PILE_POOL, "orchard/log_pile");
		register(context, FStructureKeys.ORCHARD_PERGOLA_POOL, "orchard/pergola");
		register(context, FStructureKeys.ORCHARD_POT_POOL, "orchard/pot_orange", "orchard/pot_pear");
		register(context, FStructureKeys.ORCHARD_WALL_RUIN_POOL, "orchard/wall_ruin");

		// ----------------------
		// ARCTIC
		// ----------------------

		register(context, FStructureKeys.ARCTIC_FLOWER_FARM_POOL, "arctic/flower_farm");
		register(context, FStructureKeys.ARCTIC_HOT_SPRING_POOL, "arctic/hot_spring/top");
		register(context, FStructureKeys.ARCTIC_LAMP_POOL,
				"arctic/lamp_ice_candle", "arctic/lamp_ice_lantern", "arctic/lamp_ice_soul_lantern", "arctic/lamp_snow_candle", "arctic/lamp_snow_lantern", "arctic/lamp_snow_soul_lantern");
		register(context, FStructureKeys.ARCTIC_SNOWCASTLE_POOL, "arctic/snowcastle");
		register(context, FStructureKeys.ARCTIC_SNOWMAN_POOL, "arctic/snowman");
		register(context, FStructureKeys.ARCTIC_WELL_POOL, "arctic/well");

		// ----------------------
		// FALLEN TREES
		// ----------------------

		register(context, FStructureKeys.BLUE_SPRUCE_FALLEN_POOL, "fallen_trees/blue_spruce", "fallen_trees/blue_spruce_long");
		register(context, FStructureKeys.JACARANDA_FALLEN_POOL, "fallen_trees/jacaranda", "fallen_trees/jacaranda_long");
		register(context, FStructureKeys.OAK_FALLEN_POOL, "fallen_trees/oak", "fallen_trees/oak_long");
		register(context, FStructureKeys.PEAR_FALLEN_POOL, "fallen_trees/pear", "fallen_trees/pear_long");

		// ----------------------
		// DESERT
		// ----------------------

		register(context, FStructureKeys.DESERT_ARCH_POOL, "desert/arch");
		register(context, FStructureKeys.DESERT_DEAD_TREE_POOL, "desert/dead_tree");
		register(context, FStructureKeys.DESERT_DRY_POND_POOL, "desert/dry_pond/top");
		register(context, FStructureKeys.DESERT_FOSSIL_POOL, "desert/fossil");
		register(context, FStructureKeys.DESERT_FOUNTAIN_POOL, "desert/fountain/root");
		register(context, FStructureKeys.DESERT_LAMP_POOL, "desert/lamp", "desert/lamp_red");
		register(context, FStructureKeys.DESERT_MINI_PYRAMID_POOL, "desert/mini_pyramid/top");
		register(context, FStructureKeys.DESERT_MUD_PYRAMID_POOL, "desert/mud_pyramid/top");
		register(context, FStructureKeys.DESERT_OASIS_POOL, "desert/oasis/top");
		register(context, FStructureKeys.DESERT_PALM_POOL, "desert/palm");
		register(context, FStructureKeys.DESERT_SANDCASTLE_POOL, "desert/sandcastle");
		register(context, FStructureKeys.DESERT_SHRINE_POOL, "desert/shrine");
		register(context, FStructureKeys.DESERT_STONE_POOL, "desert/stone_granite", "desert/stone_red_sandstone");

		// ----------------------
		// BEACH
		// ----------------------

		register(context, FStructureKeys.BEACH_SANDCASTLE_POOL, "beach/sandcastle");
	}

	private static void register(BootstrapContext<StructureTemplatePool> context, ResourceKey<StructureTemplatePool> key, String... paths) {
		List<Pair<Function<StructureTemplatePool.Projection, ? extends StructurePoolElement>, Integer>> elements = new ArrayList<>();
		for (String path : paths) {
			elements.add(Pair.of(StructurePoolElement.single("frejaware:" + path, context.lookup(Registries.PROCESSOR_LIST).getOrThrow(ProcessorLists.EMPTY)), 1));
		}
		context.register(key, new StructureTemplatePool(context.lookup(Registries.TEMPLATE_POOL).getOrThrow(Pools.EMPTY), elements, StructureTemplatePool.Projection.RIGID));
	}
}