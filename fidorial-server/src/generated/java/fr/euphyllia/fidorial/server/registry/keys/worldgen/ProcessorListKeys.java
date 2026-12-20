package fr.euphyllia.fidorial.server.registry.keys.worldgen;

import fr.euphyllia.fidorial.server.registry.ServerRegistryKey;
import fr.euphyllia.fidorial.server.world.structure.processor.ProcessorList;
import fr.fidorial.annotation.MinecraftData;
import fr.fidorial.registry.TypedKey;
import java.util.List;
import java.util.stream.Stream;
import net.kyori.adventure.key.KeyPattern;

/// Typed keys for entries in the `minecraft:worldgen/processor_list` registry.
@MinecraftData
public final class ProcessorListKeys {
    /// Key for `minecraft:ancient_city_generic_degradation`.
    public static final TypedKey<ProcessorList> ANCIENT_CITY_GENERIC_DEGRADATION = create("ancient_city_generic_degradation");

    /// Key for `minecraft:ancient_city_start_degradation`.
    public static final TypedKey<ProcessorList> ANCIENT_CITY_START_DEGRADATION = create("ancient_city_start_degradation");

    /// Key for `minecraft:ancient_city_walls_degradation`.
    public static final TypedKey<ProcessorList> ANCIENT_CITY_WALLS_DEGRADATION = create("ancient_city_walls_degradation");

    /// Key for `minecraft:bastion_generic_degradation`.
    public static final TypedKey<ProcessorList> BASTION_GENERIC_DEGRADATION = create("bastion_generic_degradation");

    /// Key for `minecraft:bottom_rampart`.
    public static final TypedKey<ProcessorList> BOTTOM_RAMPART = create("bottom_rampart");

    /// Key for `minecraft:bridge`.
    public static final TypedKey<ProcessorList> BRIDGE = create("bridge");

    /// Key for `minecraft:empty`.
    public static final TypedKey<ProcessorList> EMPTY = create("empty");

    /// Key for `minecraft:entrance_replacement`.
    public static final TypedKey<ProcessorList> ENTRANCE_REPLACEMENT = create("entrance_replacement");

    /// Key for `minecraft:farm_desert`.
    public static final TypedKey<ProcessorList> FARM_DESERT = create("farm_desert");

    /// Key for `minecraft:farm_plains`.
    public static final TypedKey<ProcessorList> FARM_PLAINS = create("farm_plains");

    /// Key for `minecraft:farm_savanna`.
    public static final TypedKey<ProcessorList> FARM_SAVANNA = create("farm_savanna");

    /// Key for `minecraft:farm_snowy`.
    public static final TypedKey<ProcessorList> FARM_SNOWY = create("farm_snowy");

    /// Key for `minecraft:farm_taiga`.
    public static final TypedKey<ProcessorList> FARM_TAIGA = create("farm_taiga");

    /// Key for `minecraft:fossil_coal`.
    public static final TypedKey<ProcessorList> FOSSIL_COAL = create("fossil_coal");

    /// Key for `minecraft:fossil_diamonds`.
    public static final TypedKey<ProcessorList> FOSSIL_DIAMONDS = create("fossil_diamonds");

    /// Key for `minecraft:fossil_rot`.
    public static final TypedKey<ProcessorList> FOSSIL_ROT = create("fossil_rot");

    /// Key for `minecraft:high_rampart`.
    public static final TypedKey<ProcessorList> HIGH_RAMPART = create("high_rampart");

    /// Key for `minecraft:high_wall`.
    public static final TypedKey<ProcessorList> HIGH_WALL = create("high_wall");

    /// Key for `minecraft:housing`.
    public static final TypedKey<ProcessorList> HOUSING = create("housing");

    /// Key for `minecraft:mossify_10_percent`.
    public static final TypedKey<ProcessorList> MOSSIFY_10_PERCENT = create("mossify_10_percent");

    /// Key for `minecraft:mossify_20_percent`.
    public static final TypedKey<ProcessorList> MOSSIFY_20_PERCENT = create("mossify_20_percent");

    /// Key for `minecraft:mossify_70_percent`.
    public static final TypedKey<ProcessorList> MOSSIFY_70_PERCENT = create("mossify_70_percent");

    /// Key for `minecraft:outpost_rot`.
    public static final TypedKey<ProcessorList> OUTPOST_ROT = create("outpost_rot");

    /// Key for `minecraft:rampart_degradation`.
    public static final TypedKey<ProcessorList> RAMPART_DEGRADATION = create("rampart_degradation");

    /// Key for `minecraft:roof`.
    public static final TypedKey<ProcessorList> ROOF = create("roof");

    /// Key for `minecraft:side_wall_degradation`.
    public static final TypedKey<ProcessorList> SIDE_WALL_DEGRADATION = create("side_wall_degradation");

    /// Key for `minecraft:stable_degradation`.
    public static final TypedKey<ProcessorList> STABLE_DEGRADATION = create("stable_degradation");

    /// Key for `minecraft:street_plains`.
    public static final TypedKey<ProcessorList> STREET_PLAINS = create("street_plains");

    /// Key for `minecraft:street_savanna`.
    public static final TypedKey<ProcessorList> STREET_SAVANNA = create("street_savanna");

    /// Key for `minecraft:street_snowy_or_taiga`.
    public static final TypedKey<ProcessorList> STREET_SNOWY_OR_TAIGA = create("street_snowy_or_taiga");

    /// Key for `minecraft:trail_ruins_houses_archaeology`.
    public static final TypedKey<ProcessorList> TRAIL_RUINS_HOUSES_ARCHAEOLOGY = create("trail_ruins_houses_archaeology");

    /// Key for `minecraft:trail_ruins_roads_archaeology`.
    public static final TypedKey<ProcessorList> TRAIL_RUINS_ROADS_ARCHAEOLOGY = create("trail_ruins_roads_archaeology");

    /// Key for `minecraft:trail_ruins_tower_top_archaeology`.
    public static final TypedKey<ProcessorList> TRAIL_RUINS_TOWER_TOP_ARCHAEOLOGY = create("trail_ruins_tower_top_archaeology");

    /// Key for `minecraft:treasure_rooms`.
    public static final TypedKey<ProcessorList> TREASURE_ROOMS = create("treasure_rooms");

    /// Key for `minecraft:trial_chambers_copper_bulb_degradation`.
    public static final TypedKey<ProcessorList> TRIAL_CHAMBERS_COPPER_BULB_DEGRADATION = create("trial_chambers_copper_bulb_degradation");

    /// Key for `minecraft:zombie_desert`.
    public static final TypedKey<ProcessorList> ZOMBIE_DESERT = create("zombie_desert");

    /// Key for `minecraft:zombie_plains`.
    public static final TypedKey<ProcessorList> ZOMBIE_PLAINS = create("zombie_plains");

    /// Key for `minecraft:zombie_savanna`.
    public static final TypedKey<ProcessorList> ZOMBIE_SAVANNA = create("zombie_savanna");

    /// Key for `minecraft:zombie_snowy`.
    public static final TypedKey<ProcessorList> ZOMBIE_SNOWY = create("zombie_snowy");

    /// Key for `minecraft:zombie_taiga`.
    public static final TypedKey<ProcessorList> ZOMBIE_TAIGA = create("zombie_taiga");

    private static final List<TypedKey<ProcessorList>> VALUES = List.of(
        ANCIENT_CITY_GENERIC_DEGRADATION,
        ANCIENT_CITY_START_DEGRADATION,
        ANCIENT_CITY_WALLS_DEGRADATION,
        BASTION_GENERIC_DEGRADATION,
        BOTTOM_RAMPART,
        BRIDGE,
        EMPTY,
        ENTRANCE_REPLACEMENT,
        FARM_DESERT,
        FARM_PLAINS,
        FARM_SAVANNA,
        FARM_SNOWY,
        FARM_TAIGA,
        FOSSIL_COAL,
        FOSSIL_DIAMONDS,
        FOSSIL_ROT,
        HIGH_RAMPART,
        HIGH_WALL,
        HOUSING,
        MOSSIFY_10_PERCENT,
        MOSSIFY_20_PERCENT,
        MOSSIFY_70_PERCENT,
        OUTPOST_ROT,
        RAMPART_DEGRADATION,
        ROOF,
        SIDE_WALL_DEGRADATION,
        STABLE_DEGRADATION,
        STREET_PLAINS,
        STREET_SAVANNA,
        STREET_SNOWY_OR_TAIGA,
        TRAIL_RUINS_HOUSES_ARCHAEOLOGY,
        TRAIL_RUINS_ROADS_ARCHAEOLOGY,
        TRAIL_RUINS_TOWER_TOP_ARCHAEOLOGY,
        TREASURE_ROOMS,
        TRIAL_CHAMBERS_COPPER_BULB_DEGRADATION,
        ZOMBIE_DESERT,
        ZOMBIE_PLAINS,
        ZOMBIE_SAVANNA,
        ZOMBIE_SNOWY,
        ZOMBIE_TAIGA
    );

    private ProcessorListKeys() {
        throw new UnsupportedOperationException("ProcessorListKeys cannot be instantiated.");
    }

    private static TypedKey<ProcessorList> create(@KeyPattern final String value) {
        return TypedKey.withRegistry(ServerRegistryKey.PROCESSOR_LIST, value);
    }

    /// Returns a stream containing all keys declared by this class.
    ///
    /// @return a stream of registry keys
    public static Stream<TypedKey<ProcessorList>> values() {
        return VALUES.stream();
    }
}
