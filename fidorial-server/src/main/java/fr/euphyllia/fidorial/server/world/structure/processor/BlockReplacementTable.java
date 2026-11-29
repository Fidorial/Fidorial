package fr.euphyllia.fidorial.server.world.structure.processor;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import fr.euphyllia.fidorial.server.world.chunk.BlockState;
import fr.euphyllia.fidorial.server.world.generation.random.LegacyRandom;
import fr.euphyllia.fidorial.server.world.generation.random.Seeds;
import fr.euphyllia.fidorial.server.world.structure.BlockValidator;
import fr.euphyllia.fidorial.server.world.structure.Keys;
import fr.euphyllia.fidorial.server.world.structure.StructureBlocks;
import fr.fidorial.registry.RegistryKey;
import fr.fidorial.registry.TypedKey;
import fr.fidorial.world.block.BlockProperty;
import fr.fidorial.world.block.BlockType;
import net.kyori.adventure.key.Key;
import org.jspecify.annotations.Nullable;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.function.Predicate;

/**
 * A table of block replacements, read from {@code data/<namespace>/worldgen/block_replacement/<path>.json}: what
 * the processors that wear a ruin or rebuild it in another material put in place of its blocks.
 *
 * <pre>{@code
 * {
 *   "replacements": [
 *     {
 *       "input": ["minecraft:stone_bricks", "#minecraft:stairs"],
 *       "probability": 0.5,
 *       "output": ["minecraft:cracked_stone_bricks", {"block": "minecraft:stone_brick_stairs", "random_properties": ["facing"]}],
 *       "mossy_output": ["minecraft:mossy_stone_bricks"]
 *     }
 *   ]
 * }
 * }</pre>
 *
 * <p>The first replacement whose {@code input} (blocks, or tags with {@code #}) matches a block applies to it. The
 * block is replaced with the chance {@code probability} (1 by default), by an {@code output} picked at random; with the
 * mossiness of the processor, by a {@code mossy_output} instead when there are some. An empty list leaves the block as
 * it is. The new block keeps the properties of the old one that it has too, and takes a random value for those listed
 * in {@code random_properties}.</p>
 *
 * <p>Fidorial ships {@link #BLACKSTONE} and {@link #BLOCK_AGE} in its bundled data pack; a data pack overrides them by
 * providing the same files.</p>
 *
 * @param replacements in the order they are tried
 */
public record BlockReplacementTable(List<Replacement> replacements) {

    /**
     * Stone builds rebuilt in blackstone, used by {@code minecraft:blackstone_replace}.
     */
    public static final Key BLACKSTONE = Key.key("fidorial", "blackstone");
    /**
     * Stone bricks cracked or covered with moss, used by {@code minecraft:block_age}.
     */
    public static final Key BLOCK_AGE = Key.key("fidorial", "block_age");

    public BlockReplacementTable {
        replacements = List.copyOf(replacements);
    }

    /**
     * @param input        the blocks it applies to
     * @param probability  the chance a matching block is replaced
     * @param output       what a block may become
     * @param mossyOutput  what a block may become with the mossiness of the processor, {@code null} to always use
     *                     {@code output}
     */
    public record Replacement(Predicate<BlockState> input, float probability, List<Output> output,
                              @Nullable List<Output> mossyOutput) {
    }

    /**
     * @param block            the new block
     * @param randomProperties the properties drawn at random rather than kept
     */
    public record Output(TypedKey<BlockType> block, List<String> randomProperties) {
    }

    /**
     * Reads a table.
     *
     * @param matcher what a block or {@code #tag} of an {@code input} matches
     * @throws RuntimeException if the table is malformed
     */
    public static BlockReplacementTable parse(final JsonElement json, final Function<String, Predicate<BlockState>> matcher) {
        final List<Replacement> replacements = new ArrayList<>();
        for (final JsonElement element : json.getAsJsonObject().getAsJsonArray("replacements")) {
            final JsonObject object = element.getAsJsonObject();
            Predicate<BlockState> input = _ -> false;
            for (final JsonElement raw : list(object.get("input"))) {
                input = input.or(matcher.apply(raw.getAsString()));
            }
            replacements.add(new Replacement(
                    input,
                    object.has("probability") ? object.get("probability").getAsFloat() : 1.0F,
                    outputs(object.get("output")),
                    object.has("mossy_output") ? outputs(object.get("mossy_output")) : null));
        }
        return new BlockReplacementTable(replacements);
    }

    private static List<Output> outputs(final @Nullable JsonElement json) {
        final List<Output> outputs = new ArrayList<>();
        for (final JsonElement element : list(json)) {
            if (element.isJsonPrimitive()) {
                outputs.add(new Output(block(element.getAsString()), List.of()));
                continue;
            }
            final JsonObject object = element.getAsJsonObject();
            final List<String> random = new ArrayList<>();
            for (final JsonElement name : list(object.get("random_properties"))) {
                random.add(name.getAsString());
            }
            outputs.add(new Output(block(object.get("block").getAsString()), random));
        }
        return outputs;
    }

    private static List<JsonElement> list(final @Nullable JsonElement json) {
        if (json == null || json.isJsonNull()) {
            return List.of();
        }
        if (json.isJsonArray()) {
            final List<JsonElement> elements = new ArrayList<>();
            json.getAsJsonArray().forEach(elements::add);
            return elements;
        }
        return List.of(json);
    }

    private static TypedKey<BlockType> block(final String raw) {
        final Key key = Keys.parse(raw);
        if (key == null) {
            throw new IllegalArgumentException("'" + raw + "' is not a block");
        }
        return TypedKey.withRegistry(RegistryKey.BLOCK, key);
    }

    /**
     * {@return a processor replacing the blocks of a piece by this table}
     *
     * @param mossiness the chance for a replaced block to take a {@code mossy_output}
     * @param salt      mixed into the per-block randomness, so that two processors draw differently
     */
    public StructureProcessor processor(final BlockValidator validator, final float mossiness, final long salt) {
        return (context, lx, ly, lz, current) -> {
            final BlockState state = current.state();
            for (final Replacement replacement : replacements) {
                if (!replacement.input().test(state)) {
                    continue;
                }
                final LegacyRandom random = new LegacyRandom(Seeds.ofPosition(current.x(), current.y(), current.z()) ^ salt);
                if (random.nextFloat() >= replacement.probability()) {
                    return current;
                }
                final List<Output> mossy = replacement.mossyOutput();
                final List<Output> choices = mossy != null && random.nextFloat() < mossiness ? mossy : replacement.output();
                if (choices.isEmpty()) {
                    return current;
                }
                final BlockState replaced = build(validator, choices.get(random.nextInt(choices.size())), state, random);
                return replaced == null ? current : current.withState(replaced);
            }
            return current;
        };
    }

    private static @Nullable BlockState build(final BlockValidator validator, final Output output, final BlockState old,
                                              final LegacyRandom random) {
        final Map<String, String> properties = StructureBlocks.properties(old);
        if (!output.randomProperties().isEmpty()) {
            final BlockState plain = validator.resolve(output.block(), Map.of());
            if (plain == null) {
                return null;
            }
            for (final String name : output.randomProperties()) {
                final BlockProperty<?> property = plain.type().property(name);
                if (property != null) {
                    properties.put(name, randomValue(property, random));
                }
            }
        }
        return StructureBlocks.resolve(validator, output.block(), properties);
    }

    private static <T> String randomValue(final BlockProperty<T> property, final LegacyRandom random) {
        final List<T> values = property.values();
        return property.nameOf(values.get(random.nextInt(values.size())));
    }
}
