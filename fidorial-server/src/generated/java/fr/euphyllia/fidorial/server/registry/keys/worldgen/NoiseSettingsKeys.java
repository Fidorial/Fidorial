package fr.euphyllia.fidorial.server.registry.keys.worldgen;

import fr.euphyllia.fidorial.server.registry.ServerRegistryKey;
import fr.euphyllia.fidorial.server.world.generation.NoiseSettings;
import fr.fidorial.annotation.MinecraftData;
import fr.fidorial.registry.TypedKey;
import java.util.List;
import java.util.stream.Stream;
import net.kyori.adventure.key.KeyPattern;

/// Typed keys for entries in the `minecraft:worldgen/noise_settings` registry.
@MinecraftData
public final class NoiseSettingsKeys {
    /// Key for `minecraft:amplified`.
    public static final TypedKey<NoiseSettings> AMPLIFIED = create("amplified");

    /// Key for `minecraft:caves`.
    public static final TypedKey<NoiseSettings> CAVES = create("caves");

    /// Key for `minecraft:end`.
    public static final TypedKey<NoiseSettings> END = create("end");

    /// Key for `minecraft:floating_islands`.
    public static final TypedKey<NoiseSettings> FLOATING_ISLANDS = create("floating_islands");

    /// Key for `minecraft:large_biomes`.
    public static final TypedKey<NoiseSettings> LARGE_BIOMES = create("large_biomes");

    /// Key for `minecraft:nether`.
    public static final TypedKey<NoiseSettings> NETHER = create("nether");

    /// Key for `minecraft:overworld`.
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

    /// Returns a stream containing all keys declared by this class.
    ///
    /// @return a stream of registry keys
    public static Stream<TypedKey<NoiseSettings>> values() {
        return VALUES.stream();
    }
}
