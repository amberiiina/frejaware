package se.frejaware.client.Datagen.Trims;

import com.google.gson.JsonObject;
import com.google.gson.JsonParser;

import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.UncheckedIOException;
import java.net.JarURLConnection;
import java.net.URISyntaxException;
import java.net.URL;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Enumeration;
import java.util.Set;
import java.util.TreeSet;
import java.util.jar.JarEntry;
import java.util.jar.JarFile;
import java.util.stream.Stream;

final class FVanillaJson {
	private static final String ATLAS_DIR = "assets/minecraft/atlases/";

	private FVanillaJson() {}

	static JsonObject readOrNull(String path) {
		try (InputStream in = FVanillaJson.class.getClassLoader().getResourceAsStream(path)) {
			if (in == null) {
				return null;
			}
			return JsonParser.parseReader(new InputStreamReader(in, StandardCharsets.UTF_8)).getAsJsonObject();
		} catch (IOException e) {
			throw new UncheckedIOException(e);
		}
	}

	static JsonObject read(String path) {
		JsonObject o = readOrNull(path);
		if (o == null) {
			throw new IllegalStateException("Vanilla resource missing from classpath: " + path);
		}
		return o;
	}

	static Set<String> listAtlasNames() {
		Set<String> names = new TreeSet<>(Set.of("armor_trims", "items", "blocks", "equipment"));
		try {
			Enumeration<URL> roots = FVanillaJson.class.getClassLoader().getResources(ATLAS_DIR.substring(0, ATLAS_DIR.length() - 1));
			while (roots.hasMoreElements()) {
				URL url = roots.nextElement();
				if ("file".equals(url.getProtocol())) {
					try (Stream<Path> files = Files.list(Path.of(url.toURI()))) {
						files.map(p -> p.getFileName().toString())
								.filter(n -> n.endsWith(".json"))
								.forEach(n -> names.add(n.substring(0, n.length() - ".json".length())));
					}
				} else if ("jar".equals(url.getProtocol())) {
					JarURLConnection conn = (JarURLConnection) url.openConnection();
					conn.setUseCaches(false);
					try (JarFile jar = conn.getJarFile()) {
						jar.stream().map(JarEntry::getName)
								.filter(n -> n.startsWith(ATLAS_DIR) && n.endsWith(".json") && n.indexOf('/', ATLAS_DIR.length()) < 0)
								.forEach(n -> names.add(n.substring(ATLAS_DIR.length(), n.length() - ".json".length())));
					}
				}
			}
		} catch (IOException e) {
			throw new UncheckedIOException(e);
		} catch (URISyntaxException ignored) {}
		return names;
	}
}