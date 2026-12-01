package fr.euphyllia.fidorial.server.registry.keys.worldgen;

import fr.euphyllia.fidorial.server.registry.ServerRegistryKey;
import fr.euphyllia.fidorial.server.registry.data.worldgen.ChunkGeneratorType;
import fr.fidorial.annotation.MinecraftData;
import fr.fidorial.registry.TypedKey;
import java.util.List;
import java.util.stream.Stream;
import net.kyori.adventure.key.KeyPattern;

/**
 * Typed keys for entries in the {@code minecraft:worldgen/chunk_generator} registry.
 */
@MinecraftData
public final class ChunkGeneratorTypeKeys {
    /**
     * Key for {@code minecraft:debug}.
     */
    public static final TypedKey<ChunkGeneratorType> DEBUG = create("debug");

    /**
     * Key for {@code minecraft:flat}.
     */
    public static final TypedKey<ChunkGeneratorType> FLAT = create("flat");

    /**
     * Key for {@code minecraft:noise}.
     */
    public static final TypedKey<ChunkGeneratorType> NOISE = create("noise");

    private static final List<TypedKey<ChunkGeneratorType>> VALUES = List.of(
        DEBUG,
        FLAT,
        NOISE
    );

    private ChunkGeneratorTypeKeys() {
        throw new UnsupportedOperationException("ChunkGeneratorTypeKeys cannot be instantiated.");
    }

    private static TypedKey<ChunkGeneratorType> create(@KeyPattern final String value) {
        return TypedKey.withRegistry(ServerRegistryKey.CHUNK_GENERATOR, value);
    }

    /**
     * Returns a stream containing all keys declared by this class.
     *
     * @return a stream of registry keys
     */
    public static Stream<TypedKey<ChunkGeneratorType>> values() {
        return VALUES.stream();
    }
}
