package se.frejaware.Items;

import com.google.common.collect.Maps;
import net.minecraft.resources.ResourceKey;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.tags.BlockTags;
import net.minecraft.world.item.ToolMaterial;
import net.minecraft.world.item.equipment.ArmorMaterial;
import net.minecraft.world.item.equipment.ArmorType;
import net.minecraft.world.item.equipment.EquipmentAsset;
import net.minecraft.world.item.equipment.EquipmentAssets;
import se.frejaware.F;
import se.frejaware.Tags.FBlockTags;
import se.frejaware.Tags.FItemTags;

import java.util.Map;

public class FMaterials {
	// ----------------------
	// TOOLS
	// ----------------------

	// TRANSIUM
	public static final ToolMaterial TRANSIUM_TOOL_MATERIAL = new ToolMaterial(
			BlockTags.INCORRECT_FOR_DIAMOND_TOOL, 1561, 8.0F, 3.0F, 10, FItemTags.REPAIRS_TRANSIUM
	);

	// ROSE QUARTZ
	public static final ToolMaterial ROSE_QUARTZ_TOOL_MATERIAL = new ToolMaterial(
			FBlockTags.INCORRECT_FOR_ROSE_QUARTZ_TOOL, 1091, 12.0F, 5.0F, 25, FItemTags.REPAIRS_ROSE_QUARTZ
	);

	// ----------------------
	// ARMOR
	// ----------------------

	// FUR
	public static final ResourceKey<EquipmentAsset> FUR_ARMOR_MATERIAL_KEY = ResourceKey.create(EquipmentAssets.ROOT_ID, F.id("fur"));
	public static final ArmorMaterial FUR_ARMOR_MATERIAL = new ArmorMaterial(
			8, defense(1, 4, 3, 1, 4), 15,
			SoundEvents.ARMOR_EQUIP_LEATHER, 0.0F, 0.0F, FItemTags.REPAIRS_FUR, FUR_ARMOR_MATERIAL_KEY
	);

	// FUR PADDED CHAINMAIL
	public static final ResourceKey<EquipmentAsset> FUR_PADDED_CHAINMAIL_ARMOR_MATERIAL_KEY = ResourceKey.create(EquipmentAssets.ROOT_ID, F.id("fur_padded_chainmail"));
	public static final ArmorMaterial FUR_PADDED_CHAINMAIL_ARMOR_MATERIAL = new ArmorMaterial(
			20, defense(2, 6, 5, 1, 5), 12,
			SoundEvents.ARMOR_EQUIP_CHAIN, 0.0F, 0.0F, FItemTags.REPAIRS_FUR, FUR_PADDED_CHAINMAIL_ARMOR_MATERIAL_KEY
	);

	// TRANSIUM
	public static final ResourceKey<EquipmentAsset> TRANSIUM_ARMOR_MATERIAL_KEY = ResourceKey.create(EquipmentAssets.ROOT_ID, F.id("transium"));
	public static final ArmorMaterial TRANSIUM_ARMOR_MATERIAL = new ArmorMaterial(
			33, defense(3, 8, 6, 3, 11), 10,
			SoundEvents.ARMOR_EQUIP_DIAMOND, 2.0F, 0.0F, FItemTags.REPAIRS_TRANSIUM, TRANSIUM_ARMOR_MATERIAL_KEY
	);

	// ROSE QUARTZ
	public static final ResourceKey<EquipmentAsset> ROSE_QUARTZ_ARMOR_MATERIAL_KEY = ResourceKey.create(EquipmentAssets.ROOT_ID, F.id("rose_quartz"));
	public static final ArmorMaterial ROSE_QUARTZ_ARMOR_MATERIAL = new ArmorMaterial(
			33, defense(3, 8, 6, 3, 20), 25,
			SoundEvents.ARMOR_EQUIP_NETHERITE, 3.0F, 0.1F, FItemTags.REPAIRS_ROSE_QUARTZ, ROSE_QUARTZ_ARMOR_MATERIAL_KEY
	);

	static Map<ArmorType, Integer> defense(final int helm, final int chest, final int legs, final int boots, final int body) {
		return Maps.newEnumMap(Map.of(ArmorType.HELMET, helm, ArmorType.CHESTPLATE, chest, ArmorType.LEGGINGS, legs, ArmorType.BOOTS, boots, ArmorType.BODY, body));
	}
}