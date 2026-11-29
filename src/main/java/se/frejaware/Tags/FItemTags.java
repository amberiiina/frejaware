package se.frejaware.Tags;

import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;
import se.frejaware.F;

public class FItemTags {
	// MOLLY
	public static final TagKey<Item> REPAIRS_FUR = TagKey.create(BuiltInRegistries.ITEM.key(), F.id("repairs_fur"));

	// FOOD
	public static final TagKey<Item> FRUIT_SALAD_INGREDIENTS = TagKey.create(BuiltInRegistries.ITEM.key(), F.id("fruit_salad_ingredients"));
	public static final TagKey<Item> POT_FLOWERS = TagKey.create(BuiltInRegistries.ITEM.key(), F.id("pot_flowers"));
	public static final TagKey<Item> NON_POT_FLOWERS = TagKey.create(BuiltInRegistries.ITEM.key(), F.id("non_pot_flowers"));
	public static final TagKey<Item> CROCUSES = TagKey.create(BuiltInRegistries.ITEM.key(), F.id("crocuses"));

	// BLUE SPRUCE
	public static final TagKey<Item> BLUE_SPRUCE_LOGS = TagKey.create(BuiltInRegistries.ITEM.key(), F.id("blue_spruce_logs"));

	// JACARANDA
	public static final TagKey<Item> JACARANDA_LOGS = TagKey.create(BuiltInRegistries.ITEM.key(), F.id("jacaranda_logs"));

	// PEAR
	public static final TagKey<Item> PEAR_LOGS = TagKey.create(BuiltInRegistries.ITEM.key(), F.id("pear_logs"));

	// TRANSIUM
	public static final TagKey<Item> REPAIRS_TRANSIUM = TagKey.create(BuiltInRegistries.ITEM.key(), F.id("repairs_transium"));

	// ROSE QUARTZ
	public static final TagKey<Item> REPAIRS_ROSE_QUARTZ = TagKey.create(BuiltInRegistries.ITEM.key(), F.id("repairs_rose_quartz"));
}