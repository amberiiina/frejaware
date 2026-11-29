package se.frejaware.client.Datagen.Trims;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonPrimitive;
import net.minecraft.data.CachedOutput;
import net.minecraft.data.DataProvider;
import net.minecraft.data.PackOutput;
import net.minecraft.resources.Identifier;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import se.frejaware.F;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CompletableFuture;

public class FTrimItemProvider implements DataProvider {
	private static final Logger LOGGER = LoggerFactory.getLogger("FTrimItemProvider");
	private static final String TEMPLATE_MATERIAL = "quartz";

	private final PackOutput output;

	public FTrimItemProvider(PackOutput output) {
		this.output = output;
	}

	@Override
	public CompletableFuture<?> run(CachedOutput cache) {
		PackOutput.PathProvider items = output.createPathProvider(PackOutput.Target.RESOURCE_PACK, "items");
		PackOutput.PathProvider models = output.createPathProvider(PackOutput.Target.RESOURCE_PACK, "models");
		List<CompletableFuture<?>> jobs = new ArrayList<>();

		for (FTrimConfig.VanillaArmor armor : FTrimConfig.ARMORS) {
			for (String slot : FTrimConfig.SLOTS) {
				String piece = armor.itemPrefix() + "_" + slot;

				JsonObject definition = FVanillaJson.readOrNull("assets/minecraft/items/" + piece + ".json");
				if (definition == null) {
					continue; // piece doesn't exist in this version (e.g. turtle_chestplate)
				}
				JsonObject templateModel = FVanillaJson.readOrNull("assets/minecraft/models/item/" + piece + "_" + TEMPLATE_MATERIAL + "_trim.json");
				JsonObject select = definition.getAsJsonObject("model");
				if (templateModel == null || select == null || !select.has("cases")) {
					LOGGER.warn("Skipping {}: unexpected vanilla layout (no trim select / template model)", piece);
					continue;
				}

				JsonArray cases = select.getAsJsonArray("cases");
				JsonObject templateCase = findCase(cases, "minecraft:" + TEMPLATE_MATERIAL);
				if (templateCase == null || !templateCase.has("model") || !templateCase.getAsJsonObject("model").has("model")) {
					LOGGER.warn("Skipping {}: could not find a usable '{}' case to clone", piece, TEMPLATE_MATERIAL);
					continue;
				}

				for (FTrimConfig.TrimMat mat : FTrimConfig.MATERIALS) {
					String when = F.MOD_ID + ":" + mat.name();
					removeCase(cases, when); // idempotent if a previous generated copy is on the classpath

					String paletteSuffix = mat.darkerOnArmor().contains(armor.equipmentId())
							? mat.name() + "_darker"
							: mat.name();
					String modelPath = "item/" + piece + "_" + mat.name() + "_trim";

					JsonObject newCase = templateCase.deepCopy();
					newCase.add("when", new JsonPrimitive(when));
					newCase.getAsJsonObject("model").addProperty("model", F.MOD_ID + ":" + modelPath);
					cases.add(newCase);

					JsonObject newModel = templateModel.deepCopy();
					JsonObject textures = newModel.getAsJsonObject("textures");
					for (Map.Entry<String, JsonElement> tex : new ArrayList<>(textures.entrySet())) {
						String value = tex.getValue().getAsString();
						if (value.endsWith("_trim_" + TEMPLATE_MATERIAL)) {
							textures.addProperty(tex.getKey(), value.substring(0, value.length() - TEMPLATE_MATERIAL.length()) + paletteSuffix);
						}
					}
					jobs.add(DataProvider.saveStable(cache, newModel, models.json(Identifier.fromNamespaceAndPath(F.MOD_ID, modelPath))));
				}
				jobs.add(DataProvider.saveStable(cache, definition, items.json(Identifier.withDefaultNamespace(piece))));
			}
		}
		return CompletableFuture.allOf(jobs.toArray(CompletableFuture[]::new));
	}

	private static boolean matchesWhen(JsonObject c, String id) {
		if (!c.has("when")) {
			return false;
		}
		JsonElement when = c.get("when");
		if (when.isJsonArray()) {
			for (JsonElement e : when.getAsJsonArray()) {
				if (e.getAsString().equals(id)) {
					return true;
				}
			}
			return false;
		}
		return when.getAsString().equals(id);
	}

	private static JsonObject findCase(JsonArray cases, String id) {
		for (JsonElement e : cases) {
			if (matchesWhen(e.getAsJsonObject(), id)) {
				return e.getAsJsonObject();
			}
		}
		return null;
	}

	private static void removeCase(JsonArray cases, String id) {
		for (int i = cases.size() - 1; i >= 0; i--) {
			if (matchesWhen(cases.get(i).getAsJsonObject(), id)) {
				cases.remove(i);
			}
		}
	}

	@Override
	public String getName() {
		return "FTrimItemProvider";
	}
}