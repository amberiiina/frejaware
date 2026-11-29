package se.frejaware.Shared;

import net.fabricmc.fabric.api.loot.v3.LootTableEvents;
import net.minecraft.core.Holder;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.entity.EntityTypes;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.enchantment.Enchantment;
import net.minecraft.world.item.enchantment.Enchantments;
import net.minecraft.world.level.storage.loot.BuiltInLootTables;
import net.minecraft.world.level.storage.loot.LootPool;
import net.minecraft.world.level.storage.loot.LootTable;
import net.minecraft.world.level.storage.loot.entries.EmptyLootItem;
import net.minecraft.world.level.storage.loot.entries.LootItem;
import net.minecraft.world.level.storage.loot.functions.EnchantedCountIncreaseFunction;
import net.minecraft.world.level.storage.loot.functions.SetItemCountFunction;
import net.minecraft.world.level.storage.loot.functions.SmeltItemFunction;
import net.minecraft.world.level.storage.loot.providers.number.floats.ContextFloatProviders;
import net.minecraft.world.level.storage.loot.providers.number.ints.ContextIntProviders;
import se.frejaware.Entities.FEntityTypes;
import se.frejaware.Items.FItems;

public class FLootTables {

	public static void init() {
		LootTableEvents.MODIFY.register((key, builder, lootTableSource, provider) -> {
			HolderLookup.RegistryLookup<Enchantment> enchantments = provider.lookupOrThrow(Registries.ENCHANTMENT);

			LootPool.Builder upgradePool = LootPool.lootPool()
					.setRolls(ContextIntProviders.exactly(1))
					.add(EmptyLootItem.emptyItem().setWeight(9))
					.add(LootItem.lootTableItem(FItems.ROSE_QUARTZ_UPGRADE_SMITHING_TEMPLATE).setWeight(1));
			LootPool.Builder shardPool = LootPool.lootPool()
					.setRolls(ContextIntProviders.exactly(1))
					.add(EmptyLootItem.emptyItem().setWeight(19))
					.add(LootItem.lootTableItem(FItems.ROSE_QUARTZ_SHARD).setWeight(1));
			LootPool.Builder discPool = LootPool.lootPool()
					.setRolls(ContextIntProviders.exactly(1))
					.add(EmptyLootItem.emptyItem().setWeight(8))
					.add(LootItem.lootTableItem(FItems.MUSIC_DISC_RYM).setWeight(1))
					.add(LootItem.lootTableItem(FItems.MUSIC_DISC_GFF).setWeight(1));
			LootPool.Builder furPool = LootPool.lootPool()
							.setRolls(ContextIntProviders.exactly(1))
							.add(LootItem.lootTableItem(FItems.FUR)
									.apply(SetItemCountFunction.setCount(ContextIntProviders.between(0, 2)))
									.apply(EnchantedCountIncreaseFunction.lootingMultiplier(enchantments, ContextFloatProviders.between(0.0F, 1.0F)))
							);

			if (key.equals(BuiltInLootTables.END_CITY_TREASURE)) {
				builder.pool(upgradePool.build());
				builder.pool(shardPool.build());
			} else if (key.equals(BuiltInLootTables.ANCIENT_CITY) || key.equals(BuiltInLootTables.SIMPLE_DUNGEON) || key.equals(BuiltInLootTables.WOODLAND_MANSION)) {
				builder.pool(discPool.build());
			} else if (key.equals(EntityTypes.POLAR_BEAR.getDefaultLootTable().orElseThrow()) ||
					key.equals(EntityTypes.WOLF.getDefaultLootTable().orElseThrow()) ||
					key.equals(EntityTypes.GOAT.getDefaultLootTable().orElseThrow()) ||
					key.equals(EntityTypes.FOX.getDefaultLootTable().orElseThrow())) {
				builder.pool(furPool.build());
			}
		});
	}
}