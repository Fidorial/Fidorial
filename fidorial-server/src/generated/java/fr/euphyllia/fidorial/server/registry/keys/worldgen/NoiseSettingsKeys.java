package fr.euphyllia.fidorial.server.registry.keys.worldgen;

import fr.euphyllia.fidorial.server.registry.ServerRegistryKey;
import fr.euphyllia.fidorial.server.world.generation.NoiseSettings;
import fr.fidorial.annotation.MinecraftData;
import fr.fidorial.registry.TypedKey;
import java.util.List;
import java.util.stream.Stream;
import net.kyori.adventure.key.KeyPattern;

/**
 * Typed keys for entries in the {@code minecraft:worldgen/noise_settings} registry.
 */
@MinecraftData
public final class NoiseSettingsKeys {
    /**
     * Key for {@code minecraft:amplified}.
     */
    public static final TypedKey<NoiseSettings> AMPLIFIED = create("amplified");

    /**
     * Key for {@code minecraft:caves}.
     */
    public static final TypedKey<NoiseSettings> CAVES = create("caves");

    /**
     * Key for {@code minecraft:end}.
     */
    public static final TypedKey<NoiseSettings> END = create("end");

    /**
     * Key for {@code minecraft:floating_islands}.
     */
    public static final TypedKey<NoiseSettings> FLOATING_ISLANDS = create("floating_islands");

    /**
     * Key for {@code minecraft:large_biomes}.
     */
    public static final TypedKey<NoiseSettings> LARGE_BIOMES = create("large_biomes");

    /**
     * Key for {@code minecraft:nether}.
     */
    public static final TypedKey<NoiseSettings> NETHER = create("nether");

    /**
     * Key for {@code minecraft:overworld}.
     */
    public static final TypedKey<NoiseSettings> OVERWORLD = create("overworld");

    private static final List<TypedKey<NoiseSettings>> VALUES = List.of(
        AMPLIFIED,
        CAVES,
        END,
        FLOATING_ISLANDS,
        LARGE_BIOMES,
        NETHER,
        OVERWORLD
    );

    private NoiseSettingsKeys() {
        throw new UnsupportedOperationException("NoiseSettingsKeys cannot be instantiated.");
    }

    private static TypedKey<NoiseSettings> create(@KeyPattern final String value) {
        return TypedKey.withRegistry(ServerRegistryKey.NOISE_SETTINGS, value);
    }

    /**
     * Returns a stream containing all keys declared by this class.
     *
     * @return a stream of registry keys
     */
    public static Stream<TypedKey<NoiseSettings>> values() {
        return VALUES.stream();
    }
}
