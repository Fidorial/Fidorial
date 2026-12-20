package fr.fidorial.registrygen.generate;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import org.jspecify.annotations.Nullable;

import java.io.IOException;
import java.io.Reader;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.TreeMap;

/// Writes how much light every block state emits and how much light it stops, for the light engine.
///
/// Built from PrismarineJS's `minecraft-data` `lightProperties.json`, which gives both for
/// every state: a lit furnace, a candle per candle count, a waterlogged stair, a double slab. Data versions
/// without that file only give them for the default state of each block, in `blocks.json`
/// (`emitLight` and `filterLight`): every state of a block then shares them.
///
/// The output maps each block, under `"blocks"`, to its `"emission"` and its
/// `"opacity"`, from `0` to `15`: one value when every state shares it, otherwise one
/// value per state, in network order.
///
/// @since 0.1.0
public final class BlockLightDatasetGenerator {

    private static final String NAMESPACE = "minecraft:";
    private static final int MAX_LEVEL = 15;

    /// @param prismarineLight  Prismarine's `lightProperties.json`, or `null` when the data
    ///                         version has none
    /// @param prismarineBlocks Prismarine's `blocks.json`
    /// @param outputFile       the dataset to write, replaced when it exists
    /// @return how many blocks were written
    /// @throws IOException if an input cannot be read, disagrees with the blocks, or the dataset cannot
    ///                     be written
    public int generate(final @Nullable Path prismarineLight, final Path prismarineBlocks, final Path outputFile) throws IOException {
        Objects.requireNonNull(prismarineBlocks, "The Prismarine blocks passed to BlockLightDatasetGenerator.generate() must not be null");
        Objects.requireNonNull(outputFile, "The output file passed to BlockLightDatasetGenerator.generate() must not be null");

        final Map<String, JsonObject> perState = new HashMap<>();
        if (prismarineLight != null) {
            for (final JsonElement element : parse(prismarineLight).getAsJsonArray()) {
                final JsonObject entry = element.getAsJsonObject();
                perState.put(entry.get("name").getAsString(), entry);
            }
        }

        final Map<String, String> lightByBlock = new TreeMap<>();
        for (final JsonElement element : parse(prismarineBlocks).getAsJsonArray()) {
            final JsonObject block = element.getAsJsonObject();
            final String name = block.get("name").getAsString();
            final int minStateId = block.get("minStateId").getAsInt();
            final int stateCount = block.get("maxStateId").getAsInt() - minStateId + 1;

            final String emission;
            final String opacity;
            if (prismarineLight == null) {
                emission = levels(name, "emitLight", block.get("emitLight"), 1, prismarineBlocks);
                opacity = levels(name, "filterLight", block.get("filterLight"), 1, prismarineBlocks);
            } else {
                final JsonObject entry = perState.get(name);
                if (entry == null) {
                    throw new IOException("No light for " + name + " in " + prismarineLight);
                }
                if (entry.get("minStateId").getAsInt() != minStateId) {
                    throw new IOException("The states of " + name + " start at " + entry.get("minStateId")
                            + " in " + prismarineLight + " but at " + minStateId + " in " + prismarineBlocks);
                }
                emission = levels(name, "emitLight", entry.get("emitLight"), stateCount, prismarineLight);
                opacity = levels(name, "filterLight", entry.get("filterLight"), stateCount, prismarineLight);
            }
            lightByBlock.put(NAMESPACE + name, "{\"emission\": " + emission + ", \"opacity\": " + opacity + "}");
        }
        if (lightByBlock.isEmpty()) {
            throw new IOException("No block in " + prismarineBlocks);
        }

        final StringBuilder json = new StringBuilder("{\n  \"blocks\": {\n");
        boolean first = true;
        for (final Map.Entry<String, String> entry : lightByBlock.entrySet()) {
            if (!first) {
                json.append(",\n");
            }
            first = false;
            json.append("    \"").append(entry.getKey()).append("\": ").append(entry.getValue());
        }
        json.append("\n  }\n}\n");
        write(outputFile, json.toString());
        return lightByBlock.size();
    }

    /// {@return the levels of a block as written in the dataset: one number when every state shares it,
    /// otherwise one number per state}
    ///
    /// @param stateCount how many states the levels must cover when they are given per state
    private static String levels(final String block, final String field, final @Nullable JsonElement value,
                                 final int stateCount, final Path source) throws IOException {
        if (value == null || value.isJsonNull()) {
            throw new IOException("No " + field + " for " + block + " in " + source);
        }
        if (!value.isJsonArray()) {
            return Integer.toString(level(block, field, value, source));
        }
        final JsonArray array = value.getAsJsonArray();
        if (array.size() != stateCount) {
            throw new IOException(block + " has " + stateCount + " states but " + array.size() + " " + field
                    + " levels in " + source);
        }
        final List<Integer> levels = new ArrayList<>(array.size());
        for (final JsonElement element : array) {
            levels.add(level(block, field, element, source));
        }
        return levels.stream().distinct().count() == 1 ? levels.getFirst().toString() : levels.toString().replace(" ", "");
    }

    private static int level(final String block, final String field, final JsonElement value, final Path source) throws IOException {
        final int level = value.getAsInt();
        if (level < 0 || level > MAX_LEVEL) {
            throw new IOException("The " + field + " of " + block + " is " + level + " in " + source + ", out of 0-15");
        }
        return level;
    }

    private static JsonElement parse(final Path file) throws IOException {
        try (final Reader reader = Files.newBufferedReader(file, StandardCharsets.UTF_8)) {
            return JsonParser.parseReader(reader);
        }
    }

    private static void write(final Path output, final String content) throws IOException {
        final Path parent = output.toAbsolutePath().getParent();
        if (parent != null) {
            Files.createDirectories(parent);
        }
        Files.writeString(output, content, StandardCharsets.UTF_8);
    }
}
