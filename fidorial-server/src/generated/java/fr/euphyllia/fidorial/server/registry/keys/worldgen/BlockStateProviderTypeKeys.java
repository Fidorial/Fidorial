package fr.euphyllia.fidorial.server.registry.keys.worldgen;

import fr.euphyllia.fidorial.server.registry.ServerRegistryKey;
import fr.euphyllia.fidorial.server.registry.data.worldgen.BlockStateProviderType;
import fr.fidorial.annotation.MinecraftData;
import fr.fidorial.registry.TypedKey;
import java.util.List;
import java.util.stream.Stream;
import net.kyori.adventure.key.KeyPattern;

/**
 * Typed keys for entries in the {@code minecraft:worldgen/block_state_provider_type} registry.
 */
@MinecraftData
public final class BlockStateProviderTypeKeys {
    /**
     * Key for {@code minecraft:copy_properties}.
     */
    public static final TypedKey<BlockStateProviderType> COPY_PROPERTIES = create("copy_properties");

    /**
     * Key for {@code minecraft:dual_noise}.
     */
    public static final TypedKey<BlockStateProviderType> DUAL_NOISE = create("dual_noise");

    /**
     * Key for {@code minecraft:noise}.
     */
    public static final TypedKey<BlockStateProviderType> NOISE = create("noise");

    /**
     * Key for {@code minecraft:noise_threshold}.
     */
    public static final TypedKey<BlockStateProviderType> NOISE_THRESHOLD = create("noise_threshold");

    /**
     * Key for {@code minecraft:random_block}.
     */
    public static final TypedKey<BlockStateProviderType> RANDOM_BLOCK = create("random_block");

    /**
     * Key for {@code minecraft:randomized_int}.
     */
    public static final TypedKey<BlockStateProviderType> RANDOMIZED_INT = create("randomized_int");

    /**
     * Key for {@code minecraft:rotated}.
     */
    public static final TypedKey<BlockStateProviderType> ROTATED = create("rotated");

    /**
     * Key for {@code minecraft:rule_based}.
     */
    public static final TypedKey<BlockStateProviderType> RULE_BASED = create("rule_based");

    /**
     * Key for {@code minecraft:simple}.
     */
    public static final TypedKey<BlockStateProviderType> SIMPLE = create("simple");

    /**
     * Key for {@code minecraft:weighted}.
     */
    public static final TypedKey<BlockStateProviderType> WEIGHTED = create("weighted");

    private static final List<TypedKey<BlockStateProviderType>> VALUES = List.of(
        COPY_PROPERTIES,
        DUAL_NOISE,
        NOISE,
        NOISE_THRESHOLD,
        RANDOM_BLOCK,
        RANDOMIZED_INT,
        ROTATED,
        RULE_BASED,
        SIMPLE,
        WEIGHTED
    );

    private BlockStateProviderTypeKeys() {
        throw new UnsupportedOperationException("BlockStateProviderTypeKeys cannot be instantiated.");
    }

    private static TypedKey<BlockStateProviderType> create(@KeyPattern final String value) {
        return TypedKey.withRegistry(ServerRegistryKey.BLOCK_STATE_PROVIDER_TYPE, value);
    }

    /**
     * Returns a stream containing all keys declared by this class.
     *
     * @return a stream of registry keys
     */
    public static Stream<TypedKey<BlockStateProviderType>> values() {
        return VALUES.stream();
    }
}
