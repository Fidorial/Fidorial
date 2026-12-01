package fr.euphyllia.fidorial.server.registry.keys.worldgen;

import fr.euphyllia.fidorial.server.registry.ServerRegistryKey;
import fr.euphyllia.fidorial.server.registry.data.worldgen.TrunkPlacerType;
import fr.fidorial.annotation.MinecraftData;
import fr.fidorial.registry.TypedKey;
import java.util.List;
import java.util.stream.Stream;
import net.kyori.adventure.key.KeyPattern;

/**
 * Typed keys for entries in the {@code minecraft:worldgen/trunk_placer_type} registry.
 */
@MinecraftData
public final class TrunkPlacerTypeKeys {
    /**
     * Key for {@code minecraft:bending_trunk_placer}.
     */
    public static final TypedKey<TrunkPlacerType> BENDING_TRUNK_PLACER = create("bending_trunk_placer");

    /**
     * Key for {@code minecraft:cherry_trunk_placer}.
     */
    public static final TypedKey<TrunkPlacerType> CHERRY_TRUNK_PLACER = create("cherry_trunk_placer");

    /**
     * Key for {@code minecraft:dark_oak_trunk_placer}.
     */
    public static final TypedKey<TrunkPlacerType> DARK_OAK_TRUNK_PLACER = create("dark_oak_trunk_placer");

    /**
     * Key for {@code minecraft:fancy_trunk_placer}.
     */
    public static final TypedKey<TrunkPlacerType> FANCY_TRUNK_PLACER = create("fancy_trunk_placer");

    /**
     * Key for {@code minecraft:forking_trunk_placer}.
     */
    public static final TypedKey<TrunkPlacerType> FORKING_TRUNK_PLACER = create("forking_trunk_placer");

    /**
     * Key for {@code minecraft:giant_trunk_placer}.
     */
    public static final TypedKey<TrunkPlacerType> GIANT_TRUNK_PLACER = create("giant_trunk_placer");

    /**
     * Key for {@code minecraft:mega_jungle_trunk_placer}.
     */
    public static final TypedKey<TrunkPlacerType> MEGA_JUNGLE_TRUNK_PLACER = create("mega_jungle_trunk_placer");

    /**
     * Key for {@code minecraft:poplar_trunk_placer}.
     */
    public static final TypedKey<TrunkPlacerType> POPLAR_TRUNK_PLACER = create("poplar_trunk_placer");

    /**
     * Key for {@code minecraft:straight_trunk_placer}.
     */
    public static final TypedKey<TrunkPlacerType> STRAIGHT_TRUNK_PLACER = create("straight_trunk_placer");

    /**
     * Key for {@code minecraft:upwards_branching_trunk_placer}.
     */
    public static final TypedKey<TrunkPlacerType> UPWARDS_BRANCHING_TRUNK_PLACER = create("upwards_branching_trunk_placer");

    private static final List<TypedKey<TrunkPlacerType>> VALUES = List.of(
        BENDING_TRUNK_PLACER,
        CHERRY_TRUNK_PLACER,
        DARK_OAK_TRUNK_PLACER,
        FANCY_TRUNK_PLACER,
        FORKING_TRUNK_PLACER,
        GIANT_TRUNK_PLACER,
        MEGA_JUNGLE_TRUNK_PLACER,
        POPLAR_TRUNK_PLACER,
        STRAIGHT_TRUNK_PLACER,
        UPWARDS_BRANCHING_TRUNK_PLACER
    );

    private TrunkPlacerTypeKeys() {
        throw new UnsupportedOperationException("TrunkPlacerTypeKeys cannot be instantiated.");
    }

    private static TypedKey<TrunkPlacerType> create(@KeyPattern final String value) {
        return TypedKey.withRegistry(ServerRegistryKey.TRUNK_PLACER_TYPE, value);
    }

    /**
     * Returns a stream containing all keys declared by this class.
     *
     * @return a stream of registry keys
     */
    public static Stream<TypedKey<TrunkPlacerType>> values() {
        return VALUES.stream();
    }
}
