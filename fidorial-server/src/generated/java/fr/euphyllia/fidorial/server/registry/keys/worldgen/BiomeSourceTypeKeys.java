package fr.euphyllia.fidorial.server.registry.keys.worldgen;

import fr.euphyllia.fidorial.server.registry.ServerRegistryKey;
import fr.euphyllia.fidorial.server.registry.data.worldgen.BiomeSourceType;
import fr.fidorial.annotation.MinecraftData;
import fr.fidorial.registry.TypedKey;
import java.util.List;
import java.util.stream.Stream;
import net.kyori.adventure.key.KeyPattern;

/**
 * Typed keys for entries in the {@code minecraft:worldgen/biome_source} registry.
 */
@MinecraftData
public final class BiomeSourceTypeKeys {
    /**
     * Key for {@code minecraft:checkerboard}.
     */
    public static final TypedKey<BiomeSourceType> CHECKERBOARD = create("checkerboard");

    /**
     * Key for {@code minecraft:fixed}.
     */
    public static final TypedKey<BiomeSourceType> FIXED = create("fixed");

    /**
     * Key for {@code minecraft:multi_noise}.
     */
    public static final TypedKey<BiomeSourceType> MULTI_NOISE = create("multi_noise");

    /**
     * Key for {@code minecraft:the_end}.
     */
    public static final TypedKey<BiomeSourceType> THE_END = create("the_end");

    private static final List<TypedKey<BiomeSourceType>> VALUES = List.of(
        CHECKERBOARD,
        FIXED,
        MULTI_NOISE,
        THE_END
    );

    private BiomeSourceTypeKeys() {
        throw new UnsupportedOperationException("BiomeSourceTypeKeys cannot be instantiated.");
    }

    private static TypedKey<BiomeSourceType> create(@KeyPattern final String value) {
        return TypedKey.withRegistry(ServerRegistryKey.BIOME_SOURCE, value);
    }

    /**
     * Returns a stream containing all keys declared by this class.
     *
     * @return a stream of registry keys
     */
    public static Stream<TypedKey<BiomeSourceType>> values() {
        return VALUES.stream();
    }
}
