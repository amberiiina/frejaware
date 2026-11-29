package se.frejaware.Shared;

import net.minecraft.core.Holder;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectCategory;
import se.frejaware.F;

public class FMobEffects {
	public static final Holder<MobEffect> FROST_RESISTANCE = create("frost_resistance", new MobEffect(MobEffectCategory.BENEFICIAL, 121081) {});

	private static Holder<MobEffect> create(final String name, final MobEffect mobEffect) {
		return Registry.registerForHolder(BuiltInRegistries.MOB_EFFECT, F.id(name), mobEffect);
	}

	public static void init() {}
}