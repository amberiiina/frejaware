package se.frejaware.client.Datagen.Trims;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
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

public class FTrimAtlasProvider implements DataProvider {
	private static final Logger LOGGER = LoggerFactory.getLogger("FTrimAtlasProvider");

	private final PackOutput output;

	public FTrimAtlasProvider(PackOutput output) {
		this.output = output;
	}

	@Override
	public CompletableFuture<?> run(CachedOutput cache) {
		PackOutput.PathProvider atlases = output.createPathProvider(PackOutput.Target.RESOURCE_PACK, "atlases");
		List<CompletableFuture<?>> jobs = new ArrayList<>();
		List<String> handled = new ArrayList<>();

		for (String atlas : FVanillaJson.listAtlasNames()) {
			JsonObject vanilla = FVanillaJson.readOrNull("assets/minecraft/atlases/" + atlas + ".json");
			if (vanilla == null || !vanilla.has("sources")) {
				continue;
			}

			JsonArray sources = new JsonArray();
			for (JsonElement el : vanilla.getAsJsonArray("sources")) {
				JsonObject src = el.getAsJsonObject();
				if (!isTrimPalettedSource(src)) {
					continue;
				}
				JsonObject copy = src.deepCopy();
				copy.add("permutations", ourPermutations(atlas, src.getAsJsonObject("permutations")));
				sources.add(copy);
			}
			if (sources.isEmpty()) {
				continue;
			}

			handled.add(atlas);
			JsonObject root = new JsonObject();
			root.add("sources", sources);
			jobs.add(DataProvider.saveStable(cache, root, atlases.json(Identifier.withDefaultNamespace(atlas))));
		}

		if (handled.isEmpty()) {
			throw new IllegalStateException(
					"No vanilla atlas with a trim paletted_permutations source was found. Atlases seen: " + FVanillaJson.listAtlasNames());
		}
		LOGGER.info("Patched trim atlases: {}", handled);
		return CompletableFuture.allOf(jobs.toArray(CompletableFuture[]::new));
	}

	private static boolean isTrimPalettedSource(JsonObject src) {
		return src.has("type")
				&& src.get("type").getAsString().endsWith("paletted_permutations")
				&& src.has("palette_key")
				&& src.get("palette_key").getAsString().contains("trim")
				&& src.has("permutations");
	}

	private static JsonObject ourPermutations(String atlas, JsonObject vanillaPermutations) {
		String dir = "trim";
		for (Map.Entry<String, JsonElement> e : vanillaPermutations.entrySet()) {
			String value = e.getValue().getAsString();
			String path = value.contains(":") ? value.substring(value.indexOf(':') + 1) : value;
			int slash = path.lastIndexOf('/');
			dir = slash >= 0 ? path.substring(0, slash) : "";
			break;
		}
		String prefix = dir.isEmpty() ? "" : dir + "/";

		JsonObject perms = new JsonObject();
		for (FTrimConfig.TrimMat mat : FTrimConfig.MATERIALS) {
			perms.addProperty(mat.name(), F.MOD_ID + ":" + prefix + mat.name());
			LOGGER.info("[{}] palette expected at assets/{}/textures/{}{}.png", atlas, F.MOD_ID, prefix, mat.name());
			if (mat.hasDarker()) {
				perms.addProperty(mat.name() + "_darker",
						F.MOD_ID + ":" + prefix + mat.name() + "_darker");
				LOGGER.info("[{}] palette expected at assets/{}/textures/{}{}_darker.png", atlas, F.MOD_ID, prefix, mat.name());
			}
		}
		return perms;
	}

	@Override
	public String getName() {
		return "FTrimAtlasProvider";
	}
}
