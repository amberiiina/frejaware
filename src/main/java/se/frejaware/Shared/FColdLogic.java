package se.frejaware.Shared;

import net.fabricmc.fabric.api.event.lifecycle.v1.ServerTickEvents;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Holder;
import net.minecraft.core.HolderSet;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.Registries;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.level.LightLayer;
import net.minecraft.world.level.levelgen.structure.Structure;
import se.frejaware.F;
import se.frejaware.Items.FItems;
import se.frejaware.WorldGen.Biomes.FBiomes;
import se.frejaware.WorldGen.Structures.FStructureKeys;

public class FColdLogic {
	private static final float RATE = 1.0f / (30 * 20); // 30 sec to full
	private static final float PER_PIECE = 0.2f;

	public static void init() {
		ServerTickEvents.END_SERVER_TICK.register(server -> {
			for (ServerPlayer p : server.getPlayerList().getPlayers()) tick(p);
		});
	}

	private static void tick(ServerPlayer player) {
		if (player.isSpectator() || player.isCreative() || !player.isAlive()) {
			player.setAttached(FAttachments.COLD, 0.0f);
			return;
		}
		ServerLevel level = player.level();
		BlockPos pos = player.blockPosition();
		Structure hot_spring = level.registryAccess().lookupOrThrow(Registries.STRUCTURE).getValueOrThrow(FStructureKeys.ARCTIC_HOT_SPRING);

		// calculate change
		float value = player.getAttachedOrElse(FAttachments.COLD, 0.0f);
		float mult = 1.0f;

		if (!level.getBiome(pos).is(FBiomes.ARCTIC)) mult -= 2.0f; // not in arctic => -2x
		if (isNight(level)) mult += 1.0f; // nighttime => +1x
		if (level.getBrightness(LightLayer.BLOCK, pos) >= 12) mult -= 0.25f; // block light at least 12 => -0.25x
		if (player.isInWater()) mult += 1.5f; // is in water => +1.5x
		if (level.isRainingAt(pos)) mult += 1.5f; // snowing => +1.5x
		if (player.hasEffect(FMobEffects.FROST_RESISTANCE)) mult -= player.getEffect(FMobEffects.FROST_RESISTANCE).getAmplifier() + 0.5f; // potion => -0.5x/-1.5x
		if (level.structureManager().getStructureAt(pos, hot_spring).isValid()) mult -= 1.0f; // near hot spring => -1x
		mult -= protectivePieces(player); // per piece => -0.2x
		if (protectivePieces(player) == PER_PIECE * 4) mult -= 0.5f; // if full set => -0.5x

		float change = RATE * mult;
		value = Math.clamp(value + change, 0.0f, 1.0f);
		player.setAttached(FAttachments.COLD, value);

		// freezing effect
		int required = player.getTicksRequiredToFreeze();
		boolean full = value >= 1.0f;

		float t = Math.max(0f, (value - 0.4f) / 0.6f);
		int frozen = full ? required : Math.min((int) (t * required), required - 1);
		player.setTicksFrozen(frozen);

		// damage
		if (full && player.tickCount % 40 == 0) {
			player.hurtServer(level, player.damageSources().freeze(), 1f);
		}
	}

	public static boolean isNight(ServerLevel level) {
		long timeOfDay = level.getOverworldClockTime() % 24000L;
		return timeOfDay >= 13000L && timeOfDay < 23000L;
	}

	private static float protectivePieces(ServerPlayer player) {
		float value = 0.0f;

		// swap for fur armor
		if (player.getItemBySlot(EquipmentSlot.HEAD).is(FItems.FUR_HELMET) || player.getItemBySlot(EquipmentSlot.HEAD).is(FItems.FUR_PADDED_CHAINMAIL_HELMET)) value += PER_PIECE;
		if (player.getItemBySlot(EquipmentSlot.HEAD).is(FItems.FUR_CHESTPLATE) || player.getItemBySlot(EquipmentSlot.CHEST).is(FItems.FUR_PADDED_CHAINMAIL_CHESTPLATE)) value += PER_PIECE;
		if (player.getItemBySlot(EquipmentSlot.HEAD).is(FItems.FUR_LEGGINGS) || player.getItemBySlot(EquipmentSlot.LEGS).is(FItems.FUR_PADDED_CHAINMAIL_LEGGINGS)) value += PER_PIECE;
		if (player.getItemBySlot(EquipmentSlot.HEAD).is(FItems.FUR_BOOTS) || player.getItemBySlot(EquipmentSlot.FEET).is(FItems.FUR_PADDED_CHAINMAIL_BOOTS)) value += PER_PIECE;

		return value;
	}
}