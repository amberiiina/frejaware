package se.frejaware.client.Datagen;

import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricDynamicRegistryProvider;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.Registries;

import java.util.concurrent.CompletableFuture;

public class  DynamicRegistryProvider extends FabricDynamicRegistryProvider {
	public DynamicRegistryProvider(FabricPackOutput output, CompletableFuture<HolderLookup.Provider> registriesFuture) {
		super(output, registriesFuture);
	}

	@Override
	protected void configure(HolderLookup.Provider registries, Entries entries) {
		try {
			entries.addAll(registries.lookupOrThrow(Registries.TRIM_MATERIAL));

			entries.addAll(registries.lookupOrThrow(Registries.FEATURE));
			entries.addAll(registries.lookupOrThrow(Registries.PLACED_FEATURE));
			entries.addAll(registries.lookupOrThrow(Registries.BIOME));

			entries.addAll(registries.lookupOrThrow(Registries.STRUCTURE));
			entries.addAll(registries.lookupOrThrow(Registries.STRUCTURE_SET));
			entries.addAll(registries.lookupOrThrow(Registries.TEMPLATE_POOL));

			entries.addAll(registries.lookupOrThrow(Registries.PAINTING_VARIANT));

			entries.addAll(registries.lookupOrThrow(Registries.BLOCK_STATE_PROVIDER));

			entries.addAll(registries.lookupOrThrow(Registries.ENCHANTMENT));
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	@Override
	public String getName() {
		return "DynamicRegistryProvider";
	}
}