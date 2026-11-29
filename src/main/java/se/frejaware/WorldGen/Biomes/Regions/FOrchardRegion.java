package se.frejaware.WorldGen.Biomes.Regions;

import com.mojang.datafixers.util.Pair;
import net.minecraft.core.Registry;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.biome.Climate;
import se.frejaware.F;
import se.frejaware.WorldGen.Biomes.FBiomes;
import terrablender.api.ParameterUtils;
import terrablender.api.Region;
import terrablender.api.RegionType;
import terrablender.api.VanillaParameterOverlayBuilder;

import java.util.function.Consumer;

public class FOrchardRegion extends Region {
	public FOrchardRegion() {
		super(
				F.id("orchard"),
				RegionType.OVERWORLD,
				1
		);
	}

	@Override
	public void addBiomes(
			Registry<Biome> registry,
			Consumer<Pair<Climate.ParameterPoint, ResourceKey<Biome>>> mapper
	) {
		VanillaParameterOverlayBuilder builder = new VanillaParameterOverlayBuilder();

		new ParameterUtils.ParameterPointListBuilder()
				.temperature(ParameterUtils.Temperature.span(
						ParameterUtils.Temperature.WARM,
						ParameterUtils.Temperature.HOT
				))
				.humidity(ParameterUtils.Humidity.span(
						ParameterUtils.Humidity.WET,
						ParameterUtils.Humidity.HUMID
				))
				.continentalness(ParameterUtils.Continentalness.MID_INLAND)
				.erosion(ParameterUtils.Erosion.span(
						ParameterUtils.Erosion.EROSION_4,
						ParameterUtils.Erosion.EROSION_5
				))
				.depth(ParameterUtils.Depth.SURFACE)
				.weirdness(ParameterUtils.Weirdness.span(
						ParameterUtils.Weirdness.MID_SLICE_NORMAL_DESCENDING,
						ParameterUtils.Weirdness.MID_SLICE_VARIANT_ASCENDING
				))
				.build()
				.forEach(point -> builder.add(
						point,
						FBiomes.ORCHARD
				));
		builder.build().forEach(mapper);
	}
}