package fr.fidorial.registrygen.generate;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonElement;
import com.google.gson.JsonNull;
import com.google.gson.JsonObject;

import java.io.IOException;
import java.io.Writer;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Comparator;
import java.util.Map;
import java.util.Objects;
import java.util.TreeMap;
import java.util.function.Function;
import java.util.stream.Collectors;

/// Writes the dataset a dispenser reads to know what to do with an item: the default
/// `minecraft:dispense_behavior` component of every item, the key of an entry of the
/// `minecraft:dispense_behavior` registry.
///
/// The output is a JSON object with two members: `default`, the behaviour most items have,
/// and `items`, which maps every other item to its own behaviour, or to `null` when its
/// report gives it none. One item per line, sorted by identifier.
///
/// @since 0.1.0
public final class ItemDispenseDatasetGenerator {

    public static final String DISPENSE_BEHAVIOR = "minecraft:dispense_behavior";

    private static final String NAMESPACE = "minecraft:";
    private static final Gson GSON = new GsonBuilder().disableHtmlEscaping().create();

    /// @param itemComponentsReport Mojang's item components report: the per-item directory
    ///                             (`reports/minecraft/components/item`) or a single file
    /// @param outputFile           the dataset to write, replaced when it exists
    /// @return how many items were written apart from those having the default behaviour
    /// @throws IOException if the report cannot be read, names a behaviour inline rather than by key,
    ///                     or the dataset cannot be written
    public int generate(final Path itemComponentsReport, final Path outputFile) throws IOException {
        Objects.requireNonNull(itemComponentsReport, "The item components report passed to ItemDispenseDatasetGenerator.generate() must not be null");
        Objects.requireNonNull(outputFile, "The output file passed to ItemDispenseDatasetGenerator.generate() must not be null");

        final Map<String, String> behaviours = new TreeMap<>();
        for (final Map.Entry<String, JsonObject> item : new ItemComponentsReportParser().parseComponents(itemComponentsReport).entrySet()) {
            behaviours.put(NAMESPACE + item.getKey(), behaviour(item.getKey(), item.getValue().get(DISPENSE_BEHAVIOR)));
        }
        if (behaviours.isEmpty()) {
            throw new IOException("No item in " + itemComponentsReport);
        }
        final String common = mostCommon(behaviours);

        final Map<String, String> others = new TreeMap<>();
        behaviours.forEach((item, behaviour) -> {
            if (!Objects.equals(behaviour, common)) {
                others.put(item, behaviour);
            }
        });

        final Path parent = outputFile.toAbsolutePath().getParent();
        if (parent != null) {
            Files.createDirectories(parent);
        }
        try (final Writer writer = Files.newBufferedWriter(outputFile, StandardCharsets.UTF_8)) {
            writer.write("{\n  \"default\": ");
            writer.write(GSON.toJson(common));
            writer.write(",\n  \"items\": {\n");
            int written = 0;
            for (final Map.Entry<String, String> entry : others.entrySet()) {
                writer.write("    ");
                writer.write(GSON.toJson(entry.getKey()));
                writer.write(": ");
                writer.write(entry.getValue() == null ? GSON.toJson(JsonNull.INSTANCE) : GSON.toJson(entry.getValue()));
                writer.write(++written < others.size() ? ",\n" : "\n");
            }
            writer.write("  }\n}\n");
        }
        return others.size();
    }

    /// {@return the key of the behaviour of an item, `null` when it has none}
    private static String behaviour(final String item, final JsonElement component) throws IOException {
        if (component == null || component.isJsonNull()) {
            return null;
        }
        if (!component.isJsonPrimitive() || !component.getAsJsonPrimitive().isString()) {
            throw new IOException("The dispense behaviour of " + item + " is not the key of a registry entry: " + component);
        }
        return component.getAsString();
    }

    /// {@return the behaviour the most items have, the first by key on a tie}
    private static String mostCommon(final Map<String, String> behaviours) throws IOException {
        return behaviours.values().stream()
                .filter(Objects::nonNull)
                .collect(Collectors.groupingBy(Function.identity(), TreeMap::new, Collectors.counting()))
                .entrySet().stream()
                .max(Map.Entry.<String, Long>comparingByValue().thenComparing(Map.Entry.comparingByKey(Comparator.reverseOrder())))
                .map(Map.Entry::getKey)
                .orElseThrow(() -> new IOException("No item has a dispense behaviour"));
    }
}