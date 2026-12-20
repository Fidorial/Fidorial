package fr.euphyllia.fidorial.server.registry.keys.worldgen;

import fr.euphyllia.fidorial.server.registry.ServerRegistryKey;
import fr.euphyllia.fidorial.server.registry.data.worldgen.StructureType;
import fr.fidorial.annotation.MinecraftData;
import fr.fidorial.registry.TypedKey;
import java.util.List;
import java.util.stream.Stream;
import net.kyori.adventure.key.KeyPattern;

/// Typed keys for entries in the `minecraft:worldgen/structure_type` registry.
@MinecraftData
public final class StructureTypeKeys {
    /// Key for `minecraft:buried_treasure`.
    public static final TypedKey<StructureType> BURIED_TREASURE = create("buried_treasure");

    /// Key for `minecraft:desert_pyramid`.
    public static final TypedKey<StructureType> DESERT_PYRAMID = create("desert_pyramid");

    /// Key for `minecraft:end_city`.
    public static final TypedKey<StructureType> END_CITY = create("end_city");

    /// Key for `minecraft:fortress`.
    public static final TypedKey<StructureType> FORTRESS = create("fortress");

    /// Key for `minecraft:igloo`.
    public static final TypedKey<StructureType> IGLOO = create("igloo");

    /// Key for `minecraft:jigsaw`.
    public static final TypedKey<StructureType> JIGSAW = create("jigsaw");

    /// Key for `minecraft:jungle_temple`.
    public static final TypedKey<StructureType> JUNGLE_TEMPLE = create("jungle_temple");

    /// Key for `minecraft:mineshaft`.
    public static final TypedKey<StructureType> MINESHAFT = create("mineshaft");

    /// Key for `minecraft:nether_fossil`.
    public static final TypedKey<StructureType> NETHER_FOSSIL = create("nether_fossil");

    /// Key for `minecraft:ocean_monument`.
    public static final TypedKey<StructureType> OCEAN_MONUMENT = create("ocean_monument");

    /// Key for `minecraft:ocean_ruin`.
    public static final TypedKey<StructureType> OCEAN_RUIN = create("ocean_ruin");

    /// Key for `minecraft:ruined_portal`.
    public static final TypedKey<StructureType> RUINED_PORTAL = create("ruined_portal");

    /// Key for `minecraft:shipwreck`.
    public static final TypedKey<StructureType> SHIPWRECK = create("shipwreck");

    /// Key for `minecraft:stronghold`.
    public static final TypedKey<StructureType> STRONGHOLD = create("stronghold");

    /// Key for `minecraft:swamp_hut`.
    public static final TypedKey<StructureType> SWAMP_HUT = create("swamp_hut");

    /// Key for `minecraft:woodland_mansion`.
    public static final TypedKey<StructureType> WOODLAND_MANSION = create("woodland_mansion");

    private static final List<TypedKey<StructureType>> VALUES = List.of(
        BURIED_TREASURE,
        DESERT_PYRAMID,
        END_CITY,
        FORTRESS,
        IGLOO,
        JIGSAW,
        JUNGLE_TEMPLE,
        MINESHAFT,
        NETHER_FOSSIL,
        OCEAN_MONUMENT,
        OCEAN_RUIN,
        RUINED_PORTAL,
        SHIPWRECK,
        STRONGHOLD,
        SWAMP_HUT,
        WOODLAND_MANSION
    );

    private StructureTypeKeys() {
        throw new UnsupportedOperationException("StructureTypeKeys cannot be instantiated.");
    }

    private static TypedKey<StructureType> create(@KeyPattern final String value) {
        return TypedKey.withRegistry(ServerRegistryKey.STRUCTURE_TYPE, value);
    }

    /// Returns a stream containing all keys declared by this class.
    ///
    /// @return a stream of registry keys
    public static Stream<TypedKey<StructureType>> values() {
        return VALUES.stream();
    }
}
