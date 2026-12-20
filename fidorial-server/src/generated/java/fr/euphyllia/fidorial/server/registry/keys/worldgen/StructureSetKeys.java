package fr.euphyllia.fidorial.server.registry.keys.worldgen;

import fr.euphyllia.fidorial.server.registry.ServerRegistryKey;
import fr.euphyllia.fidorial.server.world.structure.worldgen.StructureSet;
import fr.fidorial.annotation.MinecraftData;
import fr.fidorial.registry.TypedKey;
import java.util.List;
import java.util.stream.Stream;
import net.kyori.adventure.key.KeyPattern;

/// Typed keys for entries in the `minecraft:worldgen/structure_set` registry.
@MinecraftData
public final class StructureSetKeys {
    /// Key for `minecraft:abandoned_camp`.
    public static final TypedKey<StructureSet> ABANDONED_CAMP = create("abandoned_camp");

    /// Key for `minecraft:ancient_cities`.
    public static final TypedKey<StructureSet> ANCIENT_CITIES = create("ancient_cities");

    /// Key for `minecraft:buried_treasures`.
    public static final TypedKey<StructureSet> BURIED_TREASURES = create("buried_treasures");

    /// Key for `minecraft:desert_pyramids`.
    public static final TypedKey<StructureSet> DESERT_PYRAMIDS = create("desert_pyramids");

    /// Key for `minecraft:end_cities`.
    public static final TypedKey<StructureSet> END_CITIES = create("end_cities");

    /// Key for `minecraft:igloos`.
    public static final TypedKey<StructureSet> IGLOOS = create("igloos");

    /// Key for `minecraft:jungle_temples`.
    public static final TypedKey<StructureSet> JUNGLE_TEMPLES = create("jungle_temples");

    /// Key for `minecraft:mineshafts`.
    public static final TypedKey<StructureSet> MINESHAFTS = create("mineshafts");

    /// Key for `minecraft:nether_complexes`.
    public static final TypedKey<StructureSet> NETHER_COMPLEXES = create("nether_complexes");

    /// Key for `minecraft:nether_fossils`.
    public static final TypedKey<StructureSet> NETHER_FOSSILS = create("nether_fossils");

    /// Key for `minecraft:ocean_monuments`.
    public static final TypedKey<StructureSet> OCEAN_MONUMENTS = create("ocean_monuments");

    /// Key for `minecraft:ocean_ruins`.
    public static final TypedKey<StructureSet> OCEAN_RUINS = create("ocean_ruins");

    /// Key for `minecraft:pillager_outposts`.
    public static final TypedKey<StructureSet> PILLAGER_OUTPOSTS = create("pillager_outposts");

    /// Key for `minecraft:ruined_portals`.
    public static final TypedKey<StructureSet> RUINED_PORTALS = create("ruined_portals");

    /// Key for `minecraft:shipwrecks`.
    public static final TypedKey<StructureSet> SHIPWRECKS = create("shipwrecks");

    /// Key for `minecraft:strongholds`.
    public static final TypedKey<StructureSet> STRONGHOLDS = create("strongholds");

    /// Key for `minecraft:swamp_huts`.
    public static final TypedKey<StructureSet> SWAMP_HUTS = create("swamp_huts");

    /// Key for `minecraft:trail_ruins`.
    public static final TypedKey<StructureSet> TRAIL_RUINS = create("trail_ruins");

    /// Key for `minecraft:trial_chambers`.
    public static final TypedKey<StructureSet> TRIAL_CHAMBERS = create("trial_chambers");

    /// Key for `minecraft:villages`.
    public static final TypedKey<StructureSet> VILLAGES = create("villages");

    /// Key for `minecraft:woodland_mansions`.
    public static final TypedKey<StructureSet> WOODLAND_MANSIONS = create("woodland_mansions");

    private static final List<TypedKey<StructureSet>> VALUES = List.of(
        ABANDONED_CAMP,
        ANCIENT_CITIES,
        BURIED_TREASURES,
        DESERT_PYRAMIDS,
        END_CITIES,
        IGLOOS,
        JUNGLE_TEMPLES,
        MINESHAFTS,
        NETHER_COMPLEXES,
        NETHER_FOSSILS,
        OCEAN_MONUMENTS,
        OCEAN_RUINS,
        PILLAGER_OUTPOSTS,
        RUINED_PORTALS,
        SHIPWRECKS,
        STRONGHOLDS,
        SWAMP_HUTS,
        TRAIL_RUINS,
        TRIAL_CHAMBERS,
        VILLAGES,
        WOODLAND_MANSIONS
    );

    private StructureSetKeys() {
        throw new UnsupportedOperationException("StructureSetKeys cannot be instantiated.");
    }

    private static TypedKey<StructureSet> create(@KeyPattern final String value) {
        return TypedKey.withRegistry(ServerRegistryKey.STRUCTURE_SET, value);
    }

    /// Returns a stream containing all keys declared by this class.
    ///
    /// @return a stream of registry keys
    public static Stream<TypedKey<StructureSet>> values() {
        return VALUES.stream();
    }
}
