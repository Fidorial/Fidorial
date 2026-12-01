package fr.euphyllia.fidorial.server.registry.keys.worldgen;

import fr.euphyllia.fidorial.server.registry.ServerRegistryKey;
import fr.euphyllia.fidorial.server.registry.data.worldgen.BlockPredicateType;
import fr.fidorial.annotation.MinecraftData;
import fr.fidorial.registry.TypedKey;
import java.util.List;
import java.util.stream.Stream;
import net.kyori.adventure.key.KeyPattern;

/**
 * Typed keys for entries in the {@code minecraft:block_predicate_type} registry.
 */
@MinecraftData
public final class BlockPredicateTypeKeys {
    /**
     * Key for {@code minecraft:all_of}.
     */
    public static final TypedKey<BlockPredicateType> ALL_OF = create("all_of");

    /**
     * Key for {@code minecraft:any_of}.
     */
    public static final TypedKey<BlockPredicateType> ANY_OF = create("any_of");

    /**
     * Key for {@code minecraft:below_heightmap}.
     */
    public static final TypedKey<BlockPredicateType> BELOW_HEIGHTMAP = create("below_heightmap");

    /**
     * Key for {@code minecraft:has_sturdy_face}.
     */
    public static final TypedKey<BlockPredicateType> HAS_STURDY_FACE = create("has_sturdy_face");

    /**
     * Key for {@code minecraft:height_range}.
     */
    public static final TypedKey<BlockPredicateType> HEIGHT_RANGE = create("height_range");

    /**
     * Key for {@code minecraft:inside_world_bounds}.
     */
    public static final TypedKey<BlockPredicateType> INSIDE_WORLD_BOUNDS = create("inside_world_bounds");

    /**
     * Key for {@code minecraft:matching_biomes}.
     */
    public static final TypedKey<BlockPredicateType> MATCHING_BIOMES = create("matching_biomes");

    /**
     * Key for {@code minecraft:matching_block_tag}.
     */
    public static final TypedKey<BlockPredicateType> MATCHING_BLOCK_TAG = create("matching_block_tag");

    /**
     * Key for {@code minecraft:matching_blocks}.
     */
    public static final TypedKey<BlockPredicateType> MATCHING_BLOCKS = create("matching_blocks");

    /**
     * Key for {@code minecraft:matching_fluids}.
     */
    public static final TypedKey<BlockPredicateType> MATCHING_FLUIDS = create("matching_fluids");

    /**
     * Key for {@code minecraft:not}.
     */
    public static final TypedKey<BlockPredicateType> NOT = create("not");

    /**
     * Key for {@code minecraft:replaceable}.
     */
    public static final TypedKey<BlockPredicateType> REPLACEABLE = create("replaceable");

    /**
     * Key for {@code minecraft:solid}.
     */
    public static final TypedKey<BlockPredicateType> SOLID = create("solid");

    /**
     * Key for {@code minecraft:true}.
     */
    public static final TypedKey<BlockPredicateType> TRUE = create("true");

    /**
     * Key for {@code minecraft:unobstructed}.
     */
    public static final TypedKey<BlockPredicateType> UNOBSTRUCTED = create("unobstructed");

    /**
     * Key for {@code minecraft:volume_match}.
     */
    public static final TypedKey<BlockPredicateType> VOLUME_MATCH = create("volume_match");

    /**
     * Key for {@code minecraft:would_survive}.
     */
    public static final TypedKey<BlockPredicateType> WOULD_SURVIVE = create("would_survive");

    private static final List<TypedKey<BlockPredicateType>> VALUES = List.of(
        ALL_OF,
        ANY_OF,
        BELOW_HEIGHTMAP,
        HAS_STURDY_FACE,
        HEIGHT_RANGE,
        INSIDE_WORLD_BOUNDS,
        MATCHING_BIOMES,
        MATCHING_BLOCK_TAG,
        MATCHING_BLOCKS,
        MATCHING_FLUIDS,
        NOT,
        REPLACEABLE,
        SOLID,
        TRUE,
        UNOBSTRUCTED,
        VOLUME_MATCH,
        WOULD_SURVIVE
    );

    private BlockPredicateTypeKeys() {
        throw new UnsupportedOperationException("BlockPredicateTypeKeys cannot be instantiated.");
    }

    private static TypedKey<BlockPredicateType> create(@KeyPattern final String value) {
        return TypedKey.withRegistry(ServerRegistryKey.BLOCK_PREDICATE_TYPE, value);
    }

    /**
     * Returns a stream containing all keys declared by this class.
     *
     * @return a stream of registry keys
     */
    public static Stream<TypedKey<BlockPredicateType>> values() {
        return VALUES.stream();
    }
}
