package fr.euphyllia.fidorial.server.registry.keys.worldgen;

import fr.euphyllia.fidorial.server.registry.ServerRegistryKey;
import fr.euphyllia.fidorial.server.registry.data.worldgen.FoliagePlacerType;
import fr.fidorial.annotation.MinecraftData;
import fr.fidorial.registry.TypedKey;
import java.util.List;
import java.util.stream.Stream;
import net.kyori.adventure.key.KeyPattern;

/**
 * Typed keys for entries in the {@code minecraft:worldgen/foliage_placer_type} registry.
 */
@MinecraftData
public final class FoliagePlacerTypeKeys {
    /**
     * Key for {@code minecraft:acacia_foliage_placer}.
     */
    public static final TypedKey<FoliagePlacerType> ACACIA_FOLIAGE_PLACER = create("acacia_foliage_placer");

    /**
     * Key for {@code minecraft:blob_foliage_placer}.
     */
    public static final TypedKey<FoliagePlacerType> BLOB_FOLIAGE_PLACER = create("blob_foliage_placer");

    /**
     * Key for {@code minecraft:bush_foliage_placer}.
     */
    public static final TypedKey<FoliagePlacerType> BUSH_FOLIAGE_PLACER = create("bush_foliage_placer");

    /**
     * Key for {@code minecraft:cherry_foliage_placer}.
     */
    public static final TypedKey<FoliagePlacerType> CHERRY_FOLIAGE_PLACER = create("cherry_foliage_placer");

    /**
     * Key for {@code minecraft:dark_oak_foliage_placer}.
     */
    public static final TypedKey<FoliagePlacerType> DARK_OAK_FOLIAGE_PLACER = create("dark_oak_foliage_placer");

    /**
     * Key for {@code minecraft:fancy_foliage_placer}.
     */
    public static final TypedKey<FoliagePlacerType> FANCY_FOLIAGE_PLACER = create("fancy_foliage_placer");

    /**
     * Key for {@code minecraft:jungle_foliage_placer}.
     */
    public static final TypedKey<FoliagePlacerType> JUNGLE_FOLIAGE_PLACER = create("jungle_foliage_placer");

    /**
     * Key for {@code minecraft:mega_pine_foliage_placer}.
     */
    public static final TypedKey<FoliagePlacerType> MEGA_PINE_FOLIAGE_PLACER = create("mega_pine_foliage_placer");

    /**
     * Key for {@code minecraft:pine_foliage_placer}.
     */
    public static final TypedKey<FoliagePlacerType> PINE_FOLIAGE_PLACER = create("pine_foliage_placer");

    /**
     * Key for {@code minecraft:poplar_foliage_placer}.
     */
    public static final TypedKey<FoliagePlacerType> POPLAR_FOLIAGE_PLACER = create("poplar_foliage_placer");

    /**
     * Key for {@code minecraft:random_spread_foliage_placer}.
     */
    public static final TypedKey<FoliagePlacerType> RANDOM_SPREAD_FOLIAGE_PLACER = create("random_spread_foliage_placer");

    /**
     * Key for {@code minecraft:spruce_foliage_placer}.
     */
    public static final TypedKey<FoliagePlacerType> SPRUCE_FOLIAGE_PLACER = create("spruce_foliage_placer");

    private static final List<TypedKey<FoliagePlacerType>> VALUES = List.of(
        ACACIA_FOLIAGE_PLACER,
        BLOB_FOLIAGE_PLACER,
        BUSH_FOLIAGE_PLACER,
        CHERRY_FOLIAGE_PLACER,
        DARK_OAK_FOLIAGE_PLACER,
        FANCY_FOLIAGE_PLACER,
        JUNGLE_FOLIAGE_PLACER,
        MEGA_PINE_FOLIAGE_PLACER,
        PINE_FOLIAGE_PLACER,
        POPLAR_FOLIAGE_PLACER,
        RANDOM_SPREAD_FOLIAGE_PLACER,
        SPRUCE_FOLIAGE_PLACER
    );

    private FoliagePlacerTypeKeys() {
        throw new UnsupportedOperationException("FoliagePlacerTypeKeys cannot be instantiated.");
    }

    private static TypedKey<FoliagePlacerType> create(@KeyPattern final String value) {
        return TypedKey.withRegistry(ServerRegistryKey.FOLIAGE_PLACER_TYPE, value);
    }

    /**
     * Returns a stream containing all keys declared by this class.
     *
     * @return a stream of registry keys
     */
    public static Stream<TypedKey<FoliagePlacerType>> values() {
        return VALUES.stream();
    }
}
