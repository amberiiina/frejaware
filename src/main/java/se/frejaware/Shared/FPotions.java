package se.frejaware.Shared;

import net.minecraft.core.Holder;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.item.alchemy.Potion;
import se.frejaware.F;

public class FPotions {

	public static final ResourceKey<Potion> FROST_RESISTANCE_POTION_ID = create("frost_resistance");
	public static final ResourceKey<Potion> FROST_RESISTANCE_POTION_LONG_ID = create("long_frost_resistance");
	public static final ResourceKey<Potion> FROST_RESISTANCE_POTION_STRONG_ID = create("strong_frost_resistance");

	public static final Holder<Potion> FROST_RESISTANCE_POTION = Registry.registerForHolder(BuiltInRegistries.POTION, FROST_RESISTANCE_POTION_ID,
			new Potion("frost_resistance", new MobEffectInstance(FMobEffects.FROST_RESISTANCE, 1800, 0)));
	public static final Holder<Potion> FROST_RESISTANCE_POTION_LONG = Registry.registerForHolder(BuiltInRegistries.POTION, FROST_RESISTANCE_POTION_LONG_ID,
			new Potion("frost_resistance", new MobEffectInstance(FMobEffects.FROST_RESISTANCE, 3600, 0)));
	public static final Holder<Potion> FROST_RESISTANCE_POTION_STRONG = Registry.registerForHolder(BuiltInRegistries.POTION, FROST_RESISTANCE_POTION_STRONG_ID,
			new Potion("frost_resistance", new MobEffectInstance(FMobEffects.FROST_RESISTANCE, 900, 1)));

	private static ResourceKey<Potion> create(String name) {
		return ResourceKey.create(Registries.POTION, F.id(name));
	}

	public static void init() {}
}