package fr.euphyllia.fidorial.server.registry.keys.worldgen;

import fr.euphyllia.fidorial.server.registry.ServerRegistryKey;
import fr.euphyllia.fidorial.server.registry.data.worldgen.FeatureSizeType;
import fr.fidorial.annotation.MinecraftData;
import fr.fidorial.registry.TypedKey;
import java.util.List;
import java.util.stream.Stream;
import net.kyori.adventure.key.KeyPattern;

/**
 * Typed keys for entries in the {@code minecraft:worldgen/feature_size_type} registry.
 */
@MinecraftData
public final class FeatureSizeTypeKeys {
    /**
     * Key for {@code minecraft:three_layers_feature_size}.
     */
    public static final TypedKey<FeatureSizeType> THREE_LAYERS_FEATURE_SIZE = create("three_layers_feature_size");

    /**
     * Key for {@code minecraft:two_layers_feature_size}.
     */
    public static final TypedKey<FeatureSizeType> TWO_LAYERS_FEATURE_SIZE = create("two_layers_feature_size");

    private static final List<TypedKey<FeatureSizeType>> VALUES = List.of(
        THREE_LAYERS_FEATURE_SIZE,
        TWO_LAYERS_FEATURE_SIZE
    );

    private FeatureSizeTypeKeys() {
        throw new UnsupportedOperationException("FeatureSizeTypeKeys cannot be instantiated.");
    }

    private static TypedKey<FeatureSizeType> create(@KeyPattern final String value) {
        return TypedKey.withRegistry(ServerRegistryKey.FEATURE_SIZE_TYPE, value);
    }

    /**
     * Returns a stream containing all keys declared by this class.
     *
     * @return a stream of registry keys
     */
    public static Stream<TypedKey<FeatureSizeType>> values() {
        return VALUES.stream();
    }
}
