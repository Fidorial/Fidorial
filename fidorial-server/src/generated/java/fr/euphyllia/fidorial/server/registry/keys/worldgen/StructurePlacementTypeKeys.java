package fr.euphyllia.fidorial.server.registry.keys.worldgen;

import fr.euphyllia.fidorial.server.registry.ServerRegistryKey;
import fr.euphyllia.fidorial.server.registry.data.worldgen.StructurePlacementType;
import fr.fidorial.annotation.MinecraftData;
import fr.fidorial.registry.TypedKey;
import java.util.List;
import java.util.stream.Stream;
import net.kyori.adventure.key.KeyPattern;

/**
 * Typed keys for entries in the {@code minecraft:worldgen/structure_placement} registry.
 */
@MinecraftData
public final class StructurePlacementTypeKeys {
    /**
     * Key for {@code minecraft:concentric_rings}.
     */
    public static final TypedKey<StructurePlacementType> CONCENTRIC_RINGS = create("concentric_rings");

    /**
     * Key for {@code minecraft:dimension_origin}.
     */
    public static final TypedKey<StructurePlacementType> DIMENSION_ORIGIN = create("dimension_origin");

    /**
     * Key for {@code minecraft:random_spread}.
     */
    public static final TypedKey<StructurePlacementType> RANDOM_SPREAD = create("random_spread");

    private static final List<TypedKey<StructurePlacementType>> VALUES = List.of(
        CONCENTRIC_RINGS,
        DIMENSION_ORIGIN,
        RANDOM_SPREAD
    );

    private StructurePlacementTypeKeys() {
        throw new UnsupportedOperationException("StructurePlacementTypeKeys cannot be instantiated.");
    }

    private static TypedKey<StructurePlacementType> create(@KeyPattern final String value) {
        return TypedKey.withRegistry(ServerRegistryKey.STRUCTURE_PLACEMENT, value);
    }

    /**
     * Returns a stream containing all keys declared by this class.
     *
     * @return a stream of registry keys
     */
    public static Stream<TypedKey<StructurePlacementType>> values() {
        return VALUES.stream();
    }
}
