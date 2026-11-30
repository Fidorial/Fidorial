package fr.euphyllia.fidorial.server.registry.keys.worldgen;

import fr.euphyllia.fidorial.server.registry.ServerRegistryKey;
import fr.euphyllia.fidorial.server.world.structure.pool.TemplatePool;
import fr.fidorial.annotation.MinecraftData;
import fr.fidorial.registry.TypedKey;
import java.util.List;
import java.util.stream.Stream;
import net.kyori.adventure.key.KeyPattern;

/**
 * Typed keys for entries in the {@code minecraft:worldgen/template_pool} registry.
 */
@MinecraftData
public final class TemplatePoolKeys {
    /**
     * Key for {@code minecraft:abandoned_camp/camp/bamboo_jungle}.
     */
    public static final TypedKey<TemplatePool> ABANDONED_CAMP_CAMP_BAMBOO_JUNGLE = create("abandoned_camp/camp/bamboo_jungle");

    /**
     * Key for {@code minecraft:abandoned_camp/camp/birch_forest}.
     */
    public static final TypedKey<TemplatePool> ABANDONED_CAMP_CAMP_BIRCH_FOREST = create("abandoned_camp/camp/birch_forest");

    /**
     * Key for {@code minecraft:abandoned_camp/camp/cherry_grove}.
     */
    public static final TypedKey<TemplatePool> ABANDONED_CAMP_CAMP_CHERRY_GROVE = create("abandoned_camp/camp/cherry_grove");

    /**
     * Key for {@code minecraft:abandoned_camp/camp/dappled_forest}.
     */
    public static final TypedKey<TemplatePool> ABANDONED_CAMP_CAMP_DAPPLED_FOREST = create("abandoned_camp/camp/dappled_forest");

    /**
     * Key for {@code minecraft:abandoned_camp/camp/flower_forest}.
     */
    public static final TypedKey<TemplatePool> ABANDONED_CAMP_CAMP_FLOWER_FOREST = create("abandoned_camp/camp/flower_forest");

    /**
     * Key for {@code minecraft:abandoned_camp/camp/forest}.
     */
    public static final TypedKey<TemplatePool> ABANDONED_CAMP_CAMP_FOREST = create("abandoned_camp/camp/forest");

    /**
     * Key for {@code minecraft:abandoned_camp/camp/meadow}.
     */
    public static final TypedKey<TemplatePool> ABANDONED_CAMP_CAMP_MEADOW = create("abandoned_camp/camp/meadow");

    /**
     * Key for {@code minecraft:abandoned_camp/camp/old_growth_birch_forest}.
     */
    public static final TypedKey<TemplatePool> ABANDONED_CAMP_CAMP_OLD_GROWTH_BIRCH_FOREST = create("abandoned_camp/camp/old_growth_birch_forest");

    /**
     * Key for {@code minecraft:abandoned_camp/camp/old_growth_pine_taiga}.
     */
    public static final TypedKey<TemplatePool> ABANDONED_CAMP_CAMP_OLD_GROWTH_PINE_TAIGA = create("abandoned_camp/camp/old_growth_pine_taiga");

    /**
     * Key for {@code minecraft:abandoned_camp/camp/old_growth_spruce_taiga}.
     */
    public static final TypedKey<TemplatePool> ABANDONED_CAMP_CAMP_OLD_GROWTH_SPRUCE_TAIGA = create("abandoned_camp/camp/old_growth_spruce_taiga");

    /**
     * Key for {@code minecraft:abandoned_camp/camp/pale_garden}.
     */
    public static final TypedKey<TemplatePool> ABANDONED_CAMP_CAMP_PALE_GARDEN = create("abandoned_camp/camp/pale_garden");

    /**
     * Key for {@code minecraft:abandoned_camp/camp/savanna}.
     */
    public static final TypedKey<TemplatePool> ABANDONED_CAMP_CAMP_SAVANNA = create("abandoned_camp/camp/savanna");

    /**
     * Key for {@code minecraft:abandoned_camp/camp/snowy_taiga}.
     */
    public static final TypedKey<TemplatePool> ABANDONED_CAMP_CAMP_SNOWY_TAIGA = create("abandoned_camp/camp/snowy_taiga");

    /**
     * Key for {@code minecraft:abandoned_camp/camp/sparse_jungle}.
     */
    public static final TypedKey<TemplatePool> ABANDONED_CAMP_CAMP_SPARSE_JUNGLE = create("abandoned_camp/camp/sparse_jungle");

    /**
     * Key for {@code minecraft:abandoned_camp/camp/swamp}.
     */
    public static final TypedKey<TemplatePool> ABANDONED_CAMP_CAMP_SWAMP = create("abandoned_camp/camp/swamp");

    /**
     * Key for {@code minecraft:abandoned_camp/camp/taiga}.
     */
    public static final TypedKey<TemplatePool> ABANDONED_CAMP_CAMP_TAIGA = create("abandoned_camp/camp/taiga");

    /**
     * Key for {@code minecraft:abandoned_camp/camp/windswept_forest}.
     */
    public static final TypedKey<TemplatePool> ABANDONED_CAMP_CAMP_WINDSWEPT_FOREST = create("abandoned_camp/camp/windswept_forest");

    /**
     * Key for {@code minecraft:abandoned_camp/camp/wooded_badlands}.
     */
    public static final TypedKey<TemplatePool> ABANDONED_CAMP_CAMP_WOODED_BADLANDS = create("abandoned_camp/camp/wooded_badlands");

    /**
     * Key for {@code minecraft:abandoned_camp/tent/bamboo_jungle}.
     */
    public static final TypedKey<TemplatePool> ABANDONED_CAMP_TENT_BAMBOO_JUNGLE = create("abandoned_camp/tent/bamboo_jungle");

    /**
     * Key for {@code minecraft:abandoned_camp/tent/birch_forest}.
     */
    public static final TypedKey<TemplatePool> ABANDONED_CAMP_TENT_BIRCH_FOREST = create("abandoned_camp/tent/birch_forest");

    /**
     * Key for {@code minecraft:abandoned_camp/tent/cherry_grove}.
     */
    public static final TypedKey<TemplatePool> ABANDONED_CAMP_TENT_CHERRY_GROVE = create("abandoned_camp/tent/cherry_grove");

    /**
     * Key for {@code minecraft:abandoned_camp/tent/dappled_forest}.
     */
    public static final TypedKey<TemplatePool> ABANDONED_CAMP_TENT_DAPPLED_FOREST = create("abandoned_camp/tent/dappled_forest");

    /**
     * Key for {@code minecraft:abandoned_camp/tent/flower_forest}.
     */
    public static final TypedKey<TemplatePool> ABANDONED_CAMP_TENT_FLOWER_FOREST = create("abandoned_camp/tent/flower_forest");

    /**
     * Key for {@code minecraft:abandoned_camp/tent/forest}.
     */
    public static final TypedKey<TemplatePool> ABANDONED_CAMP_TENT_FOREST = create("abandoned_camp/tent/forest");

    /**
     * Key for {@code minecraft:abandoned_camp/tent/meadow}.
     */
    public static final TypedKey<TemplatePool> ABANDONED_CAMP_TENT_MEADOW = create("abandoned_camp/tent/meadow");

    /**
     * Key for {@code minecraft:abandoned_camp/tent/old_growth_birch_forest}.
     */
    public static final TypedKey<TemplatePool> ABANDONED_CAMP_TENT_OLD_GROWTH_BIRCH_FOREST = create("abandoned_camp/tent/old_growth_birch_forest");

    /**
     * Key for {@code minecraft:abandoned_camp/tent/old_growth_pine_taiga}.
     */
    public static final TypedKey<TemplatePool> ABANDONED_CAMP_TENT_OLD_GROWTH_PINE_TAIGA = create("abandoned_camp/tent/old_growth_pine_taiga");

    /**
     * Key for {@code minecraft:abandoned_camp/tent/old_growth_spruce_taiga}.
     */
    public static final TypedKey<TemplatePool> ABANDONED_CAMP_TENT_OLD_GROWTH_SPRUCE_TAIGA = create("abandoned_camp/tent/old_growth_spruce_taiga");

    /**
     * Key for {@code minecraft:abandoned_camp/tent/pale_garden}.
     */
    public static final TypedKey<TemplatePool> ABANDONED_CAMP_TENT_PALE_GARDEN = create("abandoned_camp/tent/pale_garden");

    /**
     * Key for {@code minecraft:abandoned_camp/tent/savanna}.
     */
    public static final TypedKey<TemplatePool> ABANDONED_CAMP_TENT_SAVANNA = create("abandoned_camp/tent/savanna");

    /**
     * Key for {@code minecraft:abandoned_camp/tent/snowy_taiga}.
     */
    public static final TypedKey<TemplatePool> ABANDONED_CAMP_TENT_SNOWY_TAIGA = create("abandoned_camp/tent/snowy_taiga");

    /**
     * Key for {@code minecraft:abandoned_camp/tent/sparse_jungle}.
     */
    public static final TypedKey<TemplatePool> ABANDONED_CAMP_TENT_SPARSE_JUNGLE = create("abandoned_camp/tent/sparse_jungle");

    /**
     * Key for {@code minecraft:abandoned_camp/tent/swamp}.
     */
    public static final TypedKey<TemplatePool> ABANDONED_CAMP_TENT_SWAMP = create("abandoned_camp/tent/swamp");

    /**
     * Key for {@code minecraft:abandoned_camp/tent/taiga}.
     */
    public static final TypedKey<TemplatePool> ABANDONED_CAMP_TENT_TAIGA = create("abandoned_camp/tent/taiga");

    /**
     * Key for {@code minecraft:abandoned_camp/tent/windswept_forest}.
     */
    public static final TypedKey<TemplatePool> ABANDONED_CAMP_TENT_WINDSWEPT_FOREST = create("abandoned_camp/tent/windswept_forest");

    /**
     * Key for {@code minecraft:abandoned_camp/tent/wooded_badlands}.
     */
    public static final TypedKey<TemplatePool> ABANDONED_CAMP_TENT_WOODED_BADLANDS = create("abandoned_camp/tent/wooded_badlands");

    /**
     * Key for {@code minecraft:abandoned_camp/trees/acacia}.
     */
    public static final TypedKey<TemplatePool> ABANDONED_CAMP_TREES_ACACIA = create("abandoned_camp/trees/acacia");

    /**
     * Key for {@code minecraft:abandoned_camp/trees/bamboo}.
     */
    public static final TypedKey<TemplatePool> ABANDONED_CAMP_TREES_BAMBOO = create("abandoned_camp/trees/bamboo");

    /**
     * Key for {@code minecraft:abandoned_camp/trees/birch}.
     */
    public static final TypedKey<TemplatePool> ABANDONED_CAMP_TREES_BIRCH = create("abandoned_camp/trees/birch");

    /**
     * Key for {@code minecraft:abandoned_camp/trees/birch_bees}.
     */
    public static final TypedKey<TemplatePool> ABANDONED_CAMP_TREES_BIRCH_BEES = create("abandoned_camp/trees/birch_bees");

    /**
     * Key for {@code minecraft:abandoned_camp/trees/cherry}.
     */
    public static final TypedKey<TemplatePool> ABANDONED_CAMP_TREES_CHERRY = create("abandoned_camp/trees/cherry");

    /**
     * Key for {@code minecraft:abandoned_camp/trees/cherry_bees}.
     */
    public static final TypedKey<TemplatePool> ABANDONED_CAMP_TREES_CHERRY_BEES = create("abandoned_camp/trees/cherry_bees");

    /**
     * Key for {@code minecraft:abandoned_camp/trees/fancy_oak}.
     */
    public static final TypedKey<TemplatePool> ABANDONED_CAMP_TREES_FANCY_OAK = create("abandoned_camp/trees/fancy_oak");

    /**
     * Key for {@code minecraft:abandoned_camp/trees/fancy_oak_bees}.
     */
    public static final TypedKey<TemplatePool> ABANDONED_CAMP_TREES_FANCY_OAK_BEES = create("abandoned_camp/trees/fancy_oak_bees");

    /**
     * Key for {@code minecraft:abandoned_camp/trees/jungle}.
     */
    public static final TypedKey<TemplatePool> ABANDONED_CAMP_TREES_JUNGLE = create("abandoned_camp/trees/jungle");

    /**
     * Key for {@code minecraft:abandoned_camp/trees/mega_jungle}.
     */
    public static final TypedKey<TemplatePool> ABANDONED_CAMP_TREES_MEGA_JUNGLE = create("abandoned_camp/trees/mega_jungle");

    /**
     * Key for {@code minecraft:abandoned_camp/trees/mega_pine}.
     */
    public static final TypedKey<TemplatePool> ABANDONED_CAMP_TREES_MEGA_PINE = create("abandoned_camp/trees/mega_pine");

    /**
     * Key for {@code minecraft:abandoned_camp/trees/oak}.
     */
    public static final TypedKey<TemplatePool> ABANDONED_CAMP_TREES_OAK = create("abandoned_camp/trees/oak");

    /**
     * Key for {@code minecraft:abandoned_camp/trees/orange_poplar}.
     */
    public static final TypedKey<TemplatePool> ABANDONED_CAMP_TREES_ORANGE_POPLAR = create("abandoned_camp/trees/orange_poplar");

    /**
     * Key for {@code minecraft:abandoned_camp/trees/pale_oak}.
     */
    public static final TypedKey<TemplatePool> ABANDONED_CAMP_TREES_PALE_OAK = create("abandoned_camp/trees/pale_oak");

    /**
     * Key for {@code minecraft:abandoned_camp/trees/pine}.
     */
    public static final TypedKey<TemplatePool> ABANDONED_CAMP_TREES_PINE = create("abandoned_camp/trees/pine");

    /**
     * Key for {@code minecraft:abandoned_camp/trees/red_poplar}.
     */
    public static final TypedKey<TemplatePool> ABANDONED_CAMP_TREES_RED_POPLAR = create("abandoned_camp/trees/red_poplar");

    /**
     * Key for {@code minecraft:abandoned_camp/trees/spruce}.
     */
    public static final TypedKey<TemplatePool> ABANDONED_CAMP_TREES_SPRUCE = create("abandoned_camp/trees/spruce");

    /**
     * Key for {@code minecraft:abandoned_camp/trees/spruce_on_snow}.
     */
    public static final TypedKey<TemplatePool> ABANDONED_CAMP_TREES_SPRUCE_ON_SNOW = create("abandoned_camp/trees/spruce_on_snow");

    /**
     * Key for {@code minecraft:abandoned_camp/trees/super_birch_bees}.
     */
    public static final TypedKey<TemplatePool> ABANDONED_CAMP_TREES_SUPER_BIRCH_BEES = create("abandoned_camp/trees/super_birch_bees");

    /**
     * Key for {@code minecraft:abandoned_camp/trees/thick_spruce}.
     */
    public static final TypedKey<TemplatePool> ABANDONED_CAMP_TREES_THICK_SPRUCE = create("abandoned_camp/trees/thick_spruce");

    /**
     * Key for {@code minecraft:abandoned_camp/trees/yellow_poplar}.
     */
    public static final TypedKey<TemplatePool> ABANDONED_CAMP_TREES_YELLOW_POPLAR = create("abandoned_camp/trees/yellow_poplar");

    /**
     * Key for {@code minecraft:ancient_city/city/entrance}.
     */
    public static final TypedKey<TemplatePool> ANCIENT_CITY_CITY_ENTRANCE = create("ancient_city/city/entrance");

    /**
     * Key for {@code minecraft:ancient_city/city_center}.
     */
    public static final TypedKey<TemplatePool> ANCIENT_CITY_CITY_CENTER = create("ancient_city/city_center");

    /**
     * Key for {@code minecraft:ancient_city/city_center/walls}.
     */
    public static final TypedKey<TemplatePool> ANCIENT_CITY_CITY_CENTER_WALLS = create("ancient_city/city_center/walls");

    /**
     * Key for {@code minecraft:ancient_city/sculk}.
     */
    public static final TypedKey<TemplatePool> ANCIENT_CITY_SCULK = create("ancient_city/sculk");

    /**
     * Key for {@code minecraft:ancient_city/structures}.
     */
    public static final TypedKey<TemplatePool> ANCIENT_CITY_STRUCTURES = create("ancient_city/structures");

    /**
     * Key for {@code minecraft:ancient_city/walls}.
     */
    public static final TypedKey<TemplatePool> ANCIENT_CITY_WALLS = create("ancient_city/walls");

    /**
     * Key for {@code minecraft:ancient_city/walls/no_corners}.
     */
    public static final TypedKey<TemplatePool> ANCIENT_CITY_WALLS_NO_CORNERS = create("ancient_city/walls/no_corners");

    /**
     * Key for {@code minecraft:bastion/blocks/gold}.
     */
    public static final TypedKey<TemplatePool> BASTION_BLOCKS_GOLD = create("bastion/blocks/gold");

    /**
     * Key for {@code minecraft:bastion/bridge/bridge_pieces}.
     */
    public static final TypedKey<TemplatePool> BASTION_BRIDGE_BRIDGE_PIECES = create("bastion/bridge/bridge_pieces");

    /**
     * Key for {@code minecraft:bastion/bridge/connectors}.
     */
    public static final TypedKey<TemplatePool> BASTION_BRIDGE_CONNECTORS = create("bastion/bridge/connectors");

    /**
     * Key for {@code minecraft:bastion/bridge/legs}.
     */
    public static final TypedKey<TemplatePool> BASTION_BRIDGE_LEGS = create("bastion/bridge/legs");

    /**
     * Key for {@code minecraft:bastion/bridge/rampart_plates}.
     */
    public static final TypedKey<TemplatePool> BASTION_BRIDGE_RAMPART_PLATES = create("bastion/bridge/rampart_plates");

    /**
     * Key for {@code minecraft:bastion/bridge/ramparts}.
     */
    public static final TypedKey<TemplatePool> BASTION_BRIDGE_RAMPARTS = create("bastion/bridge/ramparts");

    /**
     * Key for {@code minecraft:bastion/bridge/starting_pieces}.
     */
    public static final TypedKey<TemplatePool> BASTION_BRIDGE_STARTING_PIECES = create("bastion/bridge/starting_pieces");

    /**
     * Key for {@code minecraft:bastion/bridge/walls}.
     */
    public static final TypedKey<TemplatePool> BASTION_BRIDGE_WALLS = create("bastion/bridge/walls");

    /**
     * Key for {@code minecraft:bastion/hoglin_stable/connectors}.
     */
    public static final TypedKey<TemplatePool> BASTION_HOGLIN_STABLE_CONNECTORS = create("bastion/hoglin_stable/connectors");

    /**
     * Key for {@code minecraft:bastion/hoglin_stable/large_stables/inner}.
     */
    public static final TypedKey<TemplatePool> BASTION_HOGLIN_STABLE_LARGE_STABLES_INNER = create("bastion/hoglin_stable/large_stables/inner");

    /**
     * Key for {@code minecraft:bastion/hoglin_stable/large_stables/outer}.
     */
    public static final TypedKey<TemplatePool> BASTION_HOGLIN_STABLE_LARGE_STABLES_OUTER = create("bastion/hoglin_stable/large_stables/outer");

    /**
     * Key for {@code minecraft:bastion/hoglin_stable/mirrored_starting_pieces}.
     */
    public static final TypedKey<TemplatePool> BASTION_HOGLIN_STABLE_MIRRORED_STARTING_PIECES = create("bastion/hoglin_stable/mirrored_starting_pieces");

    /**
     * Key for {@code minecraft:bastion/hoglin_stable/posts}.
     */
    public static final TypedKey<TemplatePool> BASTION_HOGLIN_STABLE_POSTS = create("bastion/hoglin_stable/posts");

    /**
     * Key for {@code minecraft:bastion/hoglin_stable/rampart_plates}.
     */
    public static final TypedKey<TemplatePool> BASTION_HOGLIN_STABLE_RAMPART_PLATES = create("bastion/hoglin_stable/rampart_plates");

    /**
     * Key for {@code minecraft:bastion/hoglin_stable/ramparts}.
     */
    public static final TypedKey<TemplatePool> BASTION_HOGLIN_STABLE_RAMPARTS = create("bastion/hoglin_stable/ramparts");

    /**
     * Key for {@code minecraft:bastion/hoglin_stable/small_stables/inner}.
     */
    public static final TypedKey<TemplatePool> BASTION_HOGLIN_STABLE_SMALL_STABLES_INNER = create("bastion/hoglin_stable/small_stables/inner");

    /**
     * Key for {@code minecraft:bastion/hoglin_stable/small_stables/outer}.
     */
    public static final TypedKey<TemplatePool> BASTION_HOGLIN_STABLE_SMALL_STABLES_OUTER = create("bastion/hoglin_stable/small_stables/outer");

    /**
     * Key for {@code minecraft:bastion/hoglin_stable/stairs}.
     */
    public static final TypedKey<TemplatePool> BASTION_HOGLIN_STABLE_STAIRS = create("bastion/hoglin_stable/stairs");

    /**
     * Key for {@code minecraft:bastion/hoglin_stable/starting_pieces}.
     */
    public static final TypedKey<TemplatePool> BASTION_HOGLIN_STABLE_STARTING_PIECES = create("bastion/hoglin_stable/starting_pieces");

    /**
     * Key for {@code minecraft:bastion/hoglin_stable/wall_bases}.
     */
    public static final TypedKey<TemplatePool> BASTION_HOGLIN_STABLE_WALL_BASES = create("bastion/hoglin_stable/wall_bases");

    /**
     * Key for {@code minecraft:bastion/hoglin_stable/walls}.
     */
    public static final TypedKey<TemplatePool> BASTION_HOGLIN_STABLE_WALLS = create("bastion/hoglin_stable/walls");

    /**
     * Key for {@code minecraft:bastion/mobs/hoglin}.
     */
    public static final TypedKey<TemplatePool> BASTION_MOBS_HOGLIN = create("bastion/mobs/hoglin");

    /**
     * Key for {@code minecraft:bastion/mobs/piglin}.
     */
    public static final TypedKey<TemplatePool> BASTION_MOBS_PIGLIN = create("bastion/mobs/piglin");

    /**
     * Key for {@code minecraft:bastion/mobs/piglin_melee}.
     */
    public static final TypedKey<TemplatePool> BASTION_MOBS_PIGLIN_MELEE = create("bastion/mobs/piglin_melee");

    /**
     * Key for {@code minecraft:bastion/starts}.
     */
    public static final TypedKey<TemplatePool> BASTION_STARTS = create("bastion/starts");

    /**
     * Key for {@code minecraft:bastion/treasure/bases}.
     */
    public static final TypedKey<TemplatePool> BASTION_TREASURE_BASES = create("bastion/treasure/bases");

    /**
     * Key for {@code minecraft:bastion/treasure/bases/centers}.
     */
    public static final TypedKey<TemplatePool> BASTION_TREASURE_BASES_CENTERS = create("bastion/treasure/bases/centers");

    /**
     * Key for {@code minecraft:bastion/treasure/brains}.
     */
    public static final TypedKey<TemplatePool> BASTION_TREASURE_BRAINS = create("bastion/treasure/brains");

    /**
     * Key for {@code minecraft:bastion/treasure/connectors}.
     */
    public static final TypedKey<TemplatePool> BASTION_TREASURE_CONNECTORS = create("bastion/treasure/connectors");

    /**
     * Key for {@code minecraft:bastion/treasure/corners/bottom}.
     */
    public static final TypedKey<TemplatePool> BASTION_TREASURE_CORNERS_BOTTOM = create("bastion/treasure/corners/bottom");

    /**
     * Key for {@code minecraft:bastion/treasure/corners/edges}.
     */
    public static final TypedKey<TemplatePool> BASTION_TREASURE_CORNERS_EDGES = create("bastion/treasure/corners/edges");

    /**
     * Key for {@code minecraft:bastion/treasure/corners/middle}.
     */
    public static final TypedKey<TemplatePool> BASTION_TREASURE_CORNERS_MIDDLE = create("bastion/treasure/corners/middle");

    /**
     * Key for {@code minecraft:bastion/treasure/corners/top}.
     */
    public static final TypedKey<TemplatePool> BASTION_TREASURE_CORNERS_TOP = create("bastion/treasure/corners/top");

    /**
     * Key for {@code minecraft:bastion/treasure/entrances}.
     */
    public static final TypedKey<TemplatePool> BASTION_TREASURE_ENTRANCES = create("bastion/treasure/entrances");

    /**
     * Key for {@code minecraft:bastion/treasure/extensions/houses}.
     */
    public static final TypedKey<TemplatePool> BASTION_TREASURE_EXTENSIONS_HOUSES = create("bastion/treasure/extensions/houses");

    /**
     * Key for {@code minecraft:bastion/treasure/extensions/large_pool}.
     */
    public static final TypedKey<TemplatePool> BASTION_TREASURE_EXTENSIONS_LARGE_POOL = create("bastion/treasure/extensions/large_pool");

    /**
     * Key for {@code minecraft:bastion/treasure/extensions/small_pool}.
     */
    public static final TypedKey<TemplatePool> BASTION_TREASURE_EXTENSIONS_SMALL_POOL = create("bastion/treasure/extensions/small_pool");

    /**
     * Key for {@code minecraft:bastion/treasure/ramparts}.
     */
    public static final TypedKey<TemplatePool> BASTION_TREASURE_RAMPARTS = create("bastion/treasure/ramparts");

    /**
     * Key for {@code minecraft:bastion/treasure/roofs}.
     */
    public static final TypedKey<TemplatePool> BASTION_TREASURE_ROOFS = create("bastion/treasure/roofs");

    /**
     * Key for {@code minecraft:bastion/treasure/stairs}.
     */
    public static final TypedKey<TemplatePool> BASTION_TREASURE_STAIRS = create("bastion/treasure/stairs");

    /**
     * Key for {@code minecraft:bastion/treasure/walls}.
     */
    public static final TypedKey<TemplatePool> BASTION_TREASURE_WALLS = create("bastion/treasure/walls");

    /**
     * Key for {@code minecraft:bastion/treasure/walls/bottom}.
     */
    public static final TypedKey<TemplatePool> BASTION_TREASURE_WALLS_BOTTOM = create("bastion/treasure/walls/bottom");

    /**
     * Key for {@code minecraft:bastion/treasure/walls/mid}.
     */
    public static final TypedKey<TemplatePool> BASTION_TREASURE_WALLS_MID = create("bastion/treasure/walls/mid");

    /**
     * Key for {@code minecraft:bastion/treasure/walls/outer}.
     */
    public static final TypedKey<TemplatePool> BASTION_TREASURE_WALLS_OUTER = create("bastion/treasure/walls/outer");

    /**
     * Key for {@code minecraft:bastion/treasure/walls/top}.
     */
    public static final TypedKey<TemplatePool> BASTION_TREASURE_WALLS_TOP = create("bastion/treasure/walls/top");

    /**
     * Key for {@code minecraft:bastion/units/center_pieces}.
     */
    public static final TypedKey<TemplatePool> BASTION_UNITS_CENTER_PIECES = create("bastion/units/center_pieces");

    /**
     * Key for {@code minecraft:bastion/units/edge_wall_units}.
     */
    public static final TypedKey<TemplatePool> BASTION_UNITS_EDGE_WALL_UNITS = create("bastion/units/edge_wall_units");

    /**
     * Key for {@code minecraft:bastion/units/edges}.
     */
    public static final TypedKey<TemplatePool> BASTION_UNITS_EDGES = create("bastion/units/edges");

    /**
     * Key for {@code minecraft:bastion/units/fillers/stage_0}.
     */
    public static final TypedKey<TemplatePool> BASTION_UNITS_FILLERS_STAGE_0 = create("bastion/units/fillers/stage_0");

    /**
     * Key for {@code minecraft:bastion/units/large_ramparts}.
     */
    public static final TypedKey<TemplatePool> BASTION_UNITS_LARGE_RAMPARTS = create("bastion/units/large_ramparts");

    /**
     * Key for {@code minecraft:bastion/units/pathways}.
     */
    public static final TypedKey<TemplatePool> BASTION_UNITS_PATHWAYS = create("bastion/units/pathways");

    /**
     * Key for {@code minecraft:bastion/units/rampart_plates}.
     */
    public static final TypedKey<TemplatePool> BASTION_UNITS_RAMPART_PLATES = create("bastion/units/rampart_plates");

    /**
     * Key for {@code minecraft:bastion/units/ramparts}.
     */
    public static final TypedKey<TemplatePool> BASTION_UNITS_RAMPARTS = create("bastion/units/ramparts");

    /**
     * Key for {@code minecraft:bastion/units/stages/rot/stage_1}.
     */
    public static final TypedKey<TemplatePool> BASTION_UNITS_STAGES_ROT_STAGE_1 = create("bastion/units/stages/rot/stage_1");

    /**
     * Key for {@code minecraft:bastion/units/stages/stage_0}.
     */
    public static final TypedKey<TemplatePool> BASTION_UNITS_STAGES_STAGE_0 = create("bastion/units/stages/stage_0");

    /**
     * Key for {@code minecraft:bastion/units/stages/stage_1}.
     */
    public static final TypedKey<TemplatePool> BASTION_UNITS_STAGES_STAGE_1 = create("bastion/units/stages/stage_1");

    /**
     * Key for {@code minecraft:bastion/units/stages/stage_2}.
     */
    public static final TypedKey<TemplatePool> BASTION_UNITS_STAGES_STAGE_2 = create("bastion/units/stages/stage_2");

    /**
     * Key for {@code minecraft:bastion/units/stages/stage_3}.
     */
    public static final TypedKey<TemplatePool> BASTION_UNITS_STAGES_STAGE_3 = create("bastion/units/stages/stage_3");

    /**
     * Key for {@code minecraft:bastion/units/wall_units}.
     */
    public static final TypedKey<TemplatePool> BASTION_UNITS_WALL_UNITS = create("bastion/units/wall_units");

    /**
     * Key for {@code minecraft:bastion/units/walls/wall_bases}.
     */
    public static final TypedKey<TemplatePool> BASTION_UNITS_WALLS_WALL_BASES = create("bastion/units/walls/wall_bases");

    /**
     * Key for {@code minecraft:empty}.
     */
    public static final TypedKey<TemplatePool> EMPTY = create("empty");

    /**
     * Key for {@code minecraft:pillager_outpost/base_plates}.
     */
    public static final TypedKey<TemplatePool> PILLAGER_OUTPOST_BASE_PLATES = create("pillager_outpost/base_plates");

    /**
     * Key for {@code minecraft:pillager_outpost/feature_plates}.
     */
    public static final TypedKey<TemplatePool> PILLAGER_OUTPOST_FEATURE_PLATES = create("pillager_outpost/feature_plates");

    /**
     * Key for {@code minecraft:pillager_outpost/features}.
     */
    public static final TypedKey<TemplatePool> PILLAGER_OUTPOST_FEATURES = create("pillager_outpost/features");

    /**
     * Key for {@code minecraft:pillager_outpost/towers}.
     */
    public static final TypedKey<TemplatePool> PILLAGER_OUTPOST_TOWERS = create("pillager_outpost/towers");

    /**
     * Key for {@code minecraft:trail_ruins/buildings}.
     */
    public static final TypedKey<TemplatePool> TRAIL_RUINS_BUILDINGS = create("trail_ruins/buildings");

    /**
     * Key for {@code minecraft:trail_ruins/buildings/grouped}.
     */
    public static final TypedKey<TemplatePool> TRAIL_RUINS_BUILDINGS_GROUPED = create("trail_ruins/buildings/grouped");

    /**
     * Key for {@code minecraft:trail_ruins/decor}.
     */
    public static final TypedKey<TemplatePool> TRAIL_RUINS_DECOR = create("trail_ruins/decor");

    /**
     * Key for {@code minecraft:trail_ruins/roads}.
     */
    public static final TypedKey<TemplatePool> TRAIL_RUINS_ROADS = create("trail_ruins/roads");

    /**
     * Key for {@code minecraft:trail_ruins/tower}.
     */
    public static final TypedKey<TemplatePool> TRAIL_RUINS_TOWER = create("trail_ruins/tower");

    /**
     * Key for {@code minecraft:trail_ruins/tower/additions}.
     */
    public static final TypedKey<TemplatePool> TRAIL_RUINS_TOWER_ADDITIONS = create("trail_ruins/tower/additions");

    /**
     * Key for {@code minecraft:trail_ruins/tower/tower_top}.
     */
    public static final TypedKey<TemplatePool> TRAIL_RUINS_TOWER_TOWER_TOP = create("trail_ruins/tower/tower_top");

    /**
     * Key for {@code minecraft:trial_chambers/atrium}.
     */
    public static final TypedKey<TemplatePool> TRIAL_CHAMBERS_ATRIUM = create("trial_chambers/atrium");

    /**
     * Key for {@code minecraft:trial_chambers/chamber/addon}.
     */
    public static final TypedKey<TemplatePool> TRIAL_CHAMBERS_CHAMBER_ADDON = create("trial_chambers/chamber/addon");

    /**
     * Key for {@code minecraft:trial_chambers/chamber/assembly}.
     */
    public static final TypedKey<TemplatePool> TRIAL_CHAMBERS_CHAMBER_ASSEMBLY = create("trial_chambers/chamber/assembly");

    /**
     * Key for {@code minecraft:trial_chambers/chamber/end}.
     */
    public static final TypedKey<TemplatePool> TRIAL_CHAMBERS_CHAMBER_END = create("trial_chambers/chamber/end");

    /**
     * Key for {@code minecraft:trial_chambers/chamber/entrance_cap}.
     */
    public static final TypedKey<TemplatePool> TRIAL_CHAMBERS_CHAMBER_ENTRANCE_CAP = create("trial_chambers/chamber/entrance_cap");

    /**
     * Key for {@code minecraft:trial_chambers/chamber/eruption}.
     */
    public static final TypedKey<TemplatePool> TRIAL_CHAMBERS_CHAMBER_ERUPTION = create("trial_chambers/chamber/eruption");

    /**
     * Key for {@code minecraft:trial_chambers/chamber/pedestal}.
     */
    public static final TypedKey<TemplatePool> TRIAL_CHAMBERS_CHAMBER_PEDESTAL = create("trial_chambers/chamber/pedestal");

    /**
     * Key for {@code minecraft:trial_chambers/chamber/slanted}.
     */
    public static final TypedKey<TemplatePool> TRIAL_CHAMBERS_CHAMBER_SLANTED = create("trial_chambers/chamber/slanted");

    /**
     * Key for {@code minecraft:trial_chambers/chambers/end}.
     */
    public static final TypedKey<TemplatePool> TRIAL_CHAMBERS_CHAMBERS_END = create("trial_chambers/chambers/end");

    /**
     * Key for {@code minecraft:trial_chambers/chests/contents/supply}.
     */
    public static final TypedKey<TemplatePool> TRIAL_CHAMBERS_CHESTS_CONTENTS_SUPPLY = create("trial_chambers/chests/contents/supply");

    /**
     * Key for {@code minecraft:trial_chambers/chests/supply}.
     */
    public static final TypedKey<TemplatePool> TRIAL_CHAMBERS_CHESTS_SUPPLY = create("trial_chambers/chests/supply");

    /**
     * Key for {@code minecraft:trial_chambers/corridor}.
     */
    public static final TypedKey<TemplatePool> TRIAL_CHAMBERS_CORRIDOR = create("trial_chambers/corridor");

    /**
     * Key for {@code minecraft:trial_chambers/corridor/slices}.
     */
    public static final TypedKey<TemplatePool> TRIAL_CHAMBERS_CORRIDOR_SLICES = create("trial_chambers/corridor/slices");

    /**
     * Key for {@code minecraft:trial_chambers/corridors/addon/lower}.
     */
    public static final TypedKey<TemplatePool> TRIAL_CHAMBERS_CORRIDORS_ADDON_LOWER = create("trial_chambers/corridors/addon/lower");

    /**
     * Key for {@code minecraft:trial_chambers/corridors/addon/middle}.
     */
    public static final TypedKey<TemplatePool> TRIAL_CHAMBERS_CORRIDORS_ADDON_MIDDLE = create("trial_chambers/corridors/addon/middle");

    /**
     * Key for {@code minecraft:trial_chambers/corridors/addon/middle_upper}.
     */
    public static final TypedKey<TemplatePool> TRIAL_CHAMBERS_CORRIDORS_ADDON_MIDDLE_UPPER = create("trial_chambers/corridors/addon/middle_upper");

    /**
     * Key for {@code minecraft:trial_chambers/decor}.
     */
    public static final TypedKey<TemplatePool> TRIAL_CHAMBERS_DECOR = create("trial_chambers/decor");

    /**
     * Key for {@code minecraft:trial_chambers/decor/bed}.
     */
    public static final TypedKey<TemplatePool> TRIAL_CHAMBERS_DECOR_BED = create("trial_chambers/decor/bed");

    /**
     * Key for {@code minecraft:trial_chambers/decor/chamber}.
     */
    public static final TypedKey<TemplatePool> TRIAL_CHAMBERS_DECOR_CHAMBER = create("trial_chambers/decor/chamber");

    /**
     * Key for {@code minecraft:trial_chambers/decor/disposal}.
     */
    public static final TypedKey<TemplatePool> TRIAL_CHAMBERS_DECOR_DISPOSAL = create("trial_chambers/decor/disposal");

    /**
     * Key for {@code minecraft:trial_chambers/dispensers/chamber}.
     */
    public static final TypedKey<TemplatePool> TRIAL_CHAMBERS_DISPENSERS_CHAMBER = create("trial_chambers/dispensers/chamber");

    /**
     * Key for {@code minecraft:trial_chambers/entrance}.
     */
    public static final TypedKey<TemplatePool> TRIAL_CHAMBERS_ENTRANCE = create("trial_chambers/entrance");

    /**
     * Key for {@code minecraft:trial_chambers/hallway}.
     */
    public static final TypedKey<TemplatePool> TRIAL_CHAMBERS_HALLWAY = create("trial_chambers/hallway");

    /**
     * Key for {@code minecraft:trial_chambers/hallway/fallback}.
     */
    public static final TypedKey<TemplatePool> TRIAL_CHAMBERS_HALLWAY_FALLBACK = create("trial_chambers/hallway/fallback");

    /**
     * Key for {@code minecraft:trial_chambers/reward/all}.
     */
    public static final TypedKey<TemplatePool> TRIAL_CHAMBERS_REWARD_ALL = create("trial_chambers/reward/all");

    /**
     * Key for {@code minecraft:trial_chambers/reward/contents/default}.
     */
    public static final TypedKey<TemplatePool> TRIAL_CHAMBERS_REWARD_CONTENTS_DEFAULT = create("trial_chambers/reward/contents/default");

    /**
     * Key for {@code minecraft:trial_chambers/reward/ominous_vault}.
     */
    public static final TypedKey<TemplatePool> TRIAL_CHAMBERS_REWARD_OMINOUS_VAULT = create("trial_chambers/reward/ominous_vault");

    /**
     * Key for {@code minecraft:trial_chambers/spawner/all}.
     */
    public static final TypedKey<TemplatePool> TRIAL_CHAMBERS_SPAWNER_ALL = create("trial_chambers/spawner/all");

    /**
     * Key for {@code minecraft:trial_chambers/spawner/breeze}.
     */
    public static final TypedKey<TemplatePool> TRIAL_CHAMBERS_SPAWNER_BREEZE = create("trial_chambers/spawner/breeze");

    /**
     * Key for {@code minecraft:trial_chambers/spawner/contents/breeze}.
     */
    public static final TypedKey<TemplatePool> TRIAL_CHAMBERS_SPAWNER_CONTENTS_BREEZE = create("trial_chambers/spawner/contents/breeze");

    /**
     * Key for {@code minecraft:trial_chambers/spawner/melee}.
     */
    public static final TypedKey<TemplatePool> TRIAL_CHAMBERS_SPAWNER_MELEE = create("trial_chambers/spawner/melee");

    /**
     * Key for {@code minecraft:trial_chambers/spawner/melee/husk}.
     */
    public static final TypedKey<TemplatePool> TRIAL_CHAMBERS_SPAWNER_MELEE_HUSK = create("trial_chambers/spawner/melee/husk");

    /**
     * Key for {@code minecraft:trial_chambers/spawner/melee/spider}.
     */
    public static final TypedKey<TemplatePool> TRIAL_CHAMBERS_SPAWNER_MELEE_SPIDER = create("trial_chambers/spawner/melee/spider");

    /**
     * Key for {@code minecraft:trial_chambers/spawner/melee/zombie}.
     */
    public static final TypedKey<TemplatePool> TRIAL_CHAMBERS_SPAWNER_MELEE_ZOMBIE = create("trial_chambers/spawner/melee/zombie");

    /**
     * Key for {@code minecraft:trial_chambers/spawner/ranged}.
     */
    public static final TypedKey<TemplatePool> TRIAL_CHAMBERS_SPAWNER_RANGED = create("trial_chambers/spawner/ranged");

    /**
     * Key for {@code minecraft:trial_chambers/spawner/ranged/poison_skeleton}.
     */
    public static final TypedKey<TemplatePool> TRIAL_CHAMBERS_SPAWNER_RANGED_POISON_SKELETON = create("trial_chambers/spawner/ranged/poison_skeleton");

    /**
     * Key for {@code minecraft:trial_chambers/spawner/ranged/skeleton}.
     */
    public static final TypedKey<TemplatePool> TRIAL_CHAMBERS_SPAWNER_RANGED_SKELETON = create("trial_chambers/spawner/ranged/skeleton");

    /**
     * Key for {@code minecraft:trial_chambers/spawner/ranged/stray}.
     */
    public static final TypedKey<TemplatePool> TRIAL_CHAMBERS_SPAWNER_RANGED_STRAY = create("trial_chambers/spawner/ranged/stray");

    /**
     * Key for {@code minecraft:trial_chambers/spawner/slow_ranged}.
     */
    public static final TypedKey<TemplatePool> TRIAL_CHAMBERS_SPAWNER_SLOW_RANGED = create("trial_chambers/spawner/slow_ranged");

    /**
     * Key for {@code minecraft:trial_chambers/spawner/slow_ranged/poison_skeleton}.
     */
    public static final TypedKey<TemplatePool> TRIAL_CHAMBERS_SPAWNER_SLOW_RANGED_POISON_SKELETON = create("trial_chambers/spawner/slow_ranged/poison_skeleton");

    /**
     * Key for {@code minecraft:trial_chambers/spawner/slow_ranged/skeleton}.
     */
    public static final TypedKey<TemplatePool> TRIAL_CHAMBERS_SPAWNER_SLOW_RANGED_SKELETON = create("trial_chambers/spawner/slow_ranged/skeleton");

    /**
     * Key for {@code minecraft:trial_chambers/spawner/slow_ranged/stray}.
     */
    public static final TypedKey<TemplatePool> TRIAL_CHAMBERS_SPAWNER_SLOW_RANGED_STRAY = create("trial_chambers/spawner/slow_ranged/stray");

    /**
     * Key for {@code minecraft:trial_chambers/spawner/small_melee}.
     */
    public static final TypedKey<TemplatePool> TRIAL_CHAMBERS_SPAWNER_SMALL_MELEE = create("trial_chambers/spawner/small_melee");

    /**
     * Key for {@code minecraft:trial_chambers/spawner/small_melee/baby_zombie}.
     */
    public static final TypedKey<TemplatePool> TRIAL_CHAMBERS_SPAWNER_SMALL_MELEE_BABY_ZOMBIE = create("trial_chambers/spawner/small_melee/baby_zombie");

    /**
     * Key for {@code minecraft:trial_chambers/spawner/small_melee/cave_spider}.
     */
    public static final TypedKey<TemplatePool> TRIAL_CHAMBERS_SPAWNER_SMALL_MELEE_CAVE_SPIDER = create("trial_chambers/spawner/small_melee/cave_spider");

    /**
     * Key for {@code minecraft:trial_chambers/spawner/small_melee/silverfish}.
     */
    public static final TypedKey<TemplatePool> TRIAL_CHAMBERS_SPAWNER_SMALL_MELEE_SILVERFISH = create("trial_chambers/spawner/small_melee/silverfish");

    /**
     * Key for {@code minecraft:trial_chambers/spawner/small_melee/slime}.
     */
    public static final TypedKey<TemplatePool> TRIAL_CHAMBERS_SPAWNER_SMALL_MELEE_SLIME = create("trial_chambers/spawner/small_melee/slime");

    /**
     * Key for {@code minecraft:village/common/animals}.
     */
    public static final TypedKey<TemplatePool> VILLAGE_COMMON_ANIMALS = create("village/common/animals");

    /**
     * Key for {@code minecraft:village/common/butcher_animals}.
     */
    public static final TypedKey<TemplatePool> VILLAGE_COMMON_BUTCHER_ANIMALS = create("village/common/butcher_animals");

    /**
     * Key for {@code minecraft:village/common/cats}.
     */
    public static final TypedKey<TemplatePool> VILLAGE_COMMON_CATS = create("village/common/cats");

    /**
     * Key for {@code minecraft:village/common/iron_golem}.
     */
    public static final TypedKey<TemplatePool> VILLAGE_COMMON_IRON_GOLEM = create("village/common/iron_golem");

    /**
     * Key for {@code minecraft:village/common/sheep}.
     */
    public static final TypedKey<TemplatePool> VILLAGE_COMMON_SHEEP = create("village/common/sheep");

    /**
     * Key for {@code minecraft:village/common/well_bottoms}.
     */
    public static final TypedKey<TemplatePool> VILLAGE_COMMON_WELL_BOTTOMS = create("village/common/well_bottoms");

    /**
     * Key for {@code minecraft:village/desert/camel}.
     */
    public static final TypedKey<TemplatePool> VILLAGE_DESERT_CAMEL = create("village/desert/camel");

    /**
     * Key for {@code minecraft:village/desert/decor}.
     */
    public static final TypedKey<TemplatePool> VILLAGE_DESERT_DECOR = create("village/desert/decor");

    /**
     * Key for {@code minecraft:village/desert/houses}.
     */
    public static final TypedKey<TemplatePool> VILLAGE_DESERT_HOUSES = create("village/desert/houses");

    /**
     * Key for {@code minecraft:village/desert/streets}.
     */
    public static final TypedKey<TemplatePool> VILLAGE_DESERT_STREETS = create("village/desert/streets");

    /**
     * Key for {@code minecraft:village/desert/terminators}.
     */
    public static final TypedKey<TemplatePool> VILLAGE_DESERT_TERMINATORS = create("village/desert/terminators");

    /**
     * Key for {@code minecraft:village/desert/town_centers}.
     */
    public static final TypedKey<TemplatePool> VILLAGE_DESERT_TOWN_CENTERS = create("village/desert/town_centers");

    /**
     * Key for {@code minecraft:village/desert/villagers}.
     */
    public static final TypedKey<TemplatePool> VILLAGE_DESERT_VILLAGERS = create("village/desert/villagers");

    /**
     * Key for {@code minecraft:village/desert/zombie/decor}.
     */
    public static final TypedKey<TemplatePool> VILLAGE_DESERT_ZOMBIE_DECOR = create("village/desert/zombie/decor");

    /**
     * Key for {@code minecraft:village/desert/zombie/houses}.
     */
    public static final TypedKey<TemplatePool> VILLAGE_DESERT_ZOMBIE_HOUSES = create("village/desert/zombie/houses");

    /**
     * Key for {@code minecraft:village/desert/zombie/streets}.
     */
    public static final TypedKey<TemplatePool> VILLAGE_DESERT_ZOMBIE_STREETS = create("village/desert/zombie/streets");

    /**
     * Key for {@code minecraft:village/desert/zombie/terminators}.
     */
    public static final TypedKey<TemplatePool> VILLAGE_DESERT_ZOMBIE_TERMINATORS = create("village/desert/zombie/terminators");

    /**
     * Key for {@code minecraft:village/desert/zombie/villagers}.
     */
    public static final TypedKey<TemplatePool> VILLAGE_DESERT_ZOMBIE_VILLAGERS = create("village/desert/zombie/villagers");

    /**
     * Key for {@code minecraft:village/plains/decor}.
     */
    public static final TypedKey<TemplatePool> VILLAGE_PLAINS_DECOR = create("village/plains/decor");

    /**
     * Key for {@code minecraft:village/plains/houses}.
     */
    public static final TypedKey<TemplatePool> VILLAGE_PLAINS_HOUSES = create("village/plains/houses");

    /**
     * Key for {@code minecraft:village/plains/streets}.
     */
    public static final TypedKey<TemplatePool> VILLAGE_PLAINS_STREETS = create("village/plains/streets");

    /**
     * Key for {@code minecraft:village/plains/terminators}.
     */
    public static final TypedKey<TemplatePool> VILLAGE_PLAINS_TERMINATORS = create("village/plains/terminators");

    /**
     * Key for {@code minecraft:village/plains/town_centers}.
     */
    public static final TypedKey<TemplatePool> VILLAGE_PLAINS_TOWN_CENTERS = create("village/plains/town_centers");

    /**
     * Key for {@code minecraft:village/plains/trees}.
     */
    public static final TypedKey<TemplatePool> VILLAGE_PLAINS_TREES = create("village/plains/trees");

    /**
     * Key for {@code minecraft:village/plains/villagers}.
     */
    public static final TypedKey<TemplatePool> VILLAGE_PLAINS_VILLAGERS = create("village/plains/villagers");

    /**
     * Key for {@code minecraft:village/plains/zombie/decor}.
     */
    public static final TypedKey<TemplatePool> VILLAGE_PLAINS_ZOMBIE_DECOR = create("village/plains/zombie/decor");

    /**
     * Key for {@code minecraft:village/plains/zombie/houses}.
     */
    public static final TypedKey<TemplatePool> VILLAGE_PLAINS_ZOMBIE_HOUSES = create("village/plains/zombie/houses");

    /**
     * Key for {@code minecraft:village/plains/zombie/streets}.
     */
    public static final TypedKey<TemplatePool> VILLAGE_PLAINS_ZOMBIE_STREETS = create("village/plains/zombie/streets");

    /**
     * Key for {@code minecraft:village/plains/zombie/villagers}.
     */
    public static final TypedKey<TemplatePool> VILLAGE_PLAINS_ZOMBIE_VILLAGERS = create("village/plains/zombie/villagers");

    /**
     * Key for {@code minecraft:village/savanna/decor}.
     */
    public static final TypedKey<TemplatePool> VILLAGE_SAVANNA_DECOR = create("village/savanna/decor");

    /**
     * Key for {@code minecraft:village/savanna/houses}.
     */
    public static final TypedKey<TemplatePool> VILLAGE_SAVANNA_HOUSES = create("village/savanna/houses");

    /**
     * Key for {@code minecraft:village/savanna/streets}.
     */
    public static final TypedKey<TemplatePool> VILLAGE_SAVANNA_STREETS = create("village/savanna/streets");

    /**
     * Key for {@code minecraft:village/savanna/terminators}.
     */
    public static final TypedKey<TemplatePool> VILLAGE_SAVANNA_TERMINATORS = create("village/savanna/terminators");

    /**
     * Key for {@code minecraft:village/savanna/town_centers}.
     */
    public static final TypedKey<TemplatePool> VILLAGE_SAVANNA_TOWN_CENTERS = create("village/savanna/town_centers");

    /**
     * Key for {@code minecraft:village/savanna/trees}.
     */
    public static final TypedKey<TemplatePool> VILLAGE_SAVANNA_TREES = create("village/savanna/trees");

    /**
     * Key for {@code minecraft:village/savanna/villagers}.
     */
    public static final TypedKey<TemplatePool> VILLAGE_SAVANNA_VILLAGERS = create("village/savanna/villagers");

    /**
     * Key for {@code minecraft:village/savanna/zombie/decor}.
     */
    public static final TypedKey<TemplatePool> VILLAGE_SAVANNA_ZOMBIE_DECOR = create("village/savanna/zombie/decor");

    /**
     * Key for {@code minecraft:village/savanna/zombie/houses}.
     */
    public static final TypedKey<TemplatePool> VILLAGE_SAVANNA_ZOMBIE_HOUSES = create("village/savanna/zombie/houses");

    /**
     * Key for {@code minecraft:village/savanna/zombie/streets}.
     */
    public static final TypedKey<TemplatePool> VILLAGE_SAVANNA_ZOMBIE_STREETS = create("village/savanna/zombie/streets");

    /**
     * Key for {@code minecraft:village/savanna/zombie/terminators}.
     */
    public static final TypedKey<TemplatePool> VILLAGE_SAVANNA_ZOMBIE_TERMINATORS = create("village/savanna/zombie/terminators");

    /**
     * Key for {@code minecraft:village/savanna/zombie/villagers}.
     */
    public static final TypedKey<TemplatePool> VILLAGE_SAVANNA_ZOMBIE_VILLAGERS = create("village/savanna/zombie/villagers");

    /**
     * Key for {@code minecraft:village/snowy/decor}.
     */
    public static final TypedKey<TemplatePool> VILLAGE_SNOWY_DECOR = create("village/snowy/decor");

    /**
     * Key for {@code minecraft:village/snowy/houses}.
     */
    public static final TypedKey<TemplatePool> VILLAGE_SNOWY_HOUSES = create("village/snowy/houses");

    /**
     * Key for {@code minecraft:village/snowy/streets}.
     */
    public static final TypedKey<TemplatePool> VILLAGE_SNOWY_STREETS = create("village/snowy/streets");

    /**
     * Key for {@code minecraft:village/snowy/terminators}.
     */
    public static final TypedKey<TemplatePool> VILLAGE_SNOWY_TERMINATORS = create("village/snowy/terminators");

    /**
     * Key for {@code minecraft:village/snowy/town_centers}.
     */
    public static final TypedKey<TemplatePool> VILLAGE_SNOWY_TOWN_CENTERS = create("village/snowy/town_centers");

    /**
     * Key for {@code minecraft:village/snowy/trees}.
     */
    public static final TypedKey<TemplatePool> VILLAGE_SNOWY_TREES = create("village/snowy/trees");

    /**
     * Key for {@code minecraft:village/snowy/villagers}.
     */
    public static final TypedKey<TemplatePool> VILLAGE_SNOWY_VILLAGERS = create("village/snowy/villagers");

    /**
     * Key for {@code minecraft:village/snowy/zombie/decor}.
     */
    public static final TypedKey<TemplatePool> VILLAGE_SNOWY_ZOMBIE_DECOR = create("village/snowy/zombie/decor");

    /**
     * Key for {@code minecraft:village/snowy/zombie/houses}.
     */
    public static final TypedKey<TemplatePool> VILLAGE_SNOWY_ZOMBIE_HOUSES = create("village/snowy/zombie/houses");

    /**
     * Key for {@code minecraft:village/snowy/zombie/streets}.
     */
    public static final TypedKey<TemplatePool> VILLAGE_SNOWY_ZOMBIE_STREETS = create("village/snowy/zombie/streets");

    /**
     * Key for {@code minecraft:village/snowy/zombie/villagers}.
     */
    public static final TypedKey<TemplatePool> VILLAGE_SNOWY_ZOMBIE_VILLAGERS = create("village/snowy/zombie/villagers");

    /**
     * Key for {@code minecraft:village/taiga/decor}.
     */
    public static final TypedKey<TemplatePool> VILLAGE_TAIGA_DECOR = create("village/taiga/decor");

    /**
     * Key for {@code minecraft:village/taiga/houses}.
     */
    public static final TypedKey<TemplatePool> VILLAGE_TAIGA_HOUSES = create("village/taiga/houses");

    /**
     * Key for {@code minecraft:village/taiga/streets}.
     */
    public static final TypedKey<TemplatePool> VILLAGE_TAIGA_STREETS = create("village/taiga/streets");

    /**
     * Key for {@code minecraft:village/taiga/terminators}.
     */
    public static final TypedKey<TemplatePool> VILLAGE_TAIGA_TERMINATORS = create("village/taiga/terminators");

    /**
     * Key for {@code minecraft:village/taiga/town_centers}.
     */
    public static final TypedKey<TemplatePool> VILLAGE_TAIGA_TOWN_CENTERS = create("village/taiga/town_centers");

    /**
     * Key for {@code minecraft:village/taiga/villagers}.
     */
    public static final TypedKey<TemplatePool> VILLAGE_TAIGA_VILLAGERS = create("village/taiga/villagers");

    /**
     * Key for {@code minecraft:village/taiga/zombie/decor}.
     */
    public static final TypedKey<TemplatePool> VILLAGE_TAIGA_ZOMBIE_DECOR = create("village/taiga/zombie/decor");

    /**
     * Key for {@code minecraft:village/taiga/zombie/houses}.
     */
    public static final TypedKey<TemplatePool> VILLAGE_TAIGA_ZOMBIE_HOUSES = create("village/taiga/zombie/houses");

    /**
     * Key for {@code minecraft:village/taiga/zombie/streets}.
     */
    public static final TypedKey<TemplatePool> VILLAGE_TAIGA_ZOMBIE_STREETS = create("village/taiga/zombie/streets");

    /**
     * Key for {@code minecraft:village/taiga/zombie/villagers}.
     */
    public static final TypedKey<TemplatePool> VILLAGE_TAIGA_ZOMBIE_VILLAGERS = create("village/taiga/zombie/villagers");

    private static final List<TypedKey<TemplatePool>> VALUES = List.of(
        ABANDONED_CAMP_CAMP_BAMBOO_JUNGLE,
        ABANDONED_CAMP_CAMP_BIRCH_FOREST,
        ABANDONED_CAMP_CAMP_CHERRY_GROVE,
        ABANDONED_CAMP_CAMP_DAPPLED_FOREST,
        ABANDONED_CAMP_CAMP_FLOWER_FOREST,
        ABANDONED_CAMP_CAMP_FOREST,
        ABANDONED_CAMP_CAMP_MEADOW,
        ABANDONED_CAMP_CAMP_OLD_GROWTH_BIRCH_FOREST,
        ABANDONED_CAMP_CAMP_OLD_GROWTH_PINE_TAIGA,
        ABANDONED_CAMP_CAMP_OLD_GROWTH_SPRUCE_TAIGA,
        ABANDONED_CAMP_CAMP_PALE_GARDEN,
        ABANDONED_CAMP_CAMP_SAVANNA,
        ABANDONED_CAMP_CAMP_SNOWY_TAIGA,
        ABANDONED_CAMP_CAMP_SPARSE_JUNGLE,
        ABANDONED_CAMP_CAMP_SWAMP,
        ABANDONED_CAMP_CAMP_TAIGA,
        ABANDONED_CAMP_CAMP_WINDSWEPT_FOREST,
        ABANDONED_CAMP_CAMP_WOODED_BADLANDS,
        ABANDONED_CAMP_TENT_BAMBOO_JUNGLE,
        ABANDONED_CAMP_TENT_BIRCH_FOREST,
        ABANDONED_CAMP_TENT_CHERRY_GROVE,
        ABANDONED_CAMP_TENT_DAPPLED_FOREST,
        ABANDONED_CAMP_TENT_FLOWER_FOREST,
        ABANDONED_CAMP_TENT_FOREST,
        ABANDONED_CAMP_TENT_MEADOW,
        ABANDONED_CAMP_TENT_OLD_GROWTH_BIRCH_FOREST,
        ABANDONED_CAMP_TENT_OLD_GROWTH_PINE_TAIGA,
        ABANDONED_CAMP_TENT_OLD_GROWTH_SPRUCE_TAIGA,
        ABANDONED_CAMP_TENT_PALE_GARDEN,
        ABANDONED_CAMP_TENT_SAVANNA,
        ABANDONED_CAMP_TENT_SNOWY_TAIGA,
        ABANDONED_CAMP_TENT_SPARSE_JUNGLE,
        ABANDONED_CAMP_TENT_SWAMP,
        ABANDONED_CAMP_TENT_TAIGA,
        ABANDONED_CAMP_TENT_WINDSWEPT_FOREST,
        ABANDONED_CAMP_TENT_WOODED_BADLANDS,
        ABANDONED_CAMP_TREES_ACACIA,
        ABANDONED_CAMP_TREES_BAMBOO,
        ABANDONED_CAMP_TREES_BIRCH,
        ABANDONED_CAMP_TREES_BIRCH_BEES,
        ABANDONED_CAMP_TREES_CHERRY,
        ABANDONED_CAMP_TREES_CHERRY_BEES,
        ABANDONED_CAMP_TREES_FANCY_OAK,
        ABANDONED_CAMP_TREES_FANCY_OAK_BEES,
        ABANDONED_CAMP_TREES_JUNGLE,
        ABANDONED_CAMP_TREES_MEGA_JUNGLE,
        ABANDONED_CAMP_TREES_MEGA_PINE,
        ABANDONED_CAMP_TREES_OAK,
        ABANDONED_CAMP_TREES_ORANGE_POPLAR,
        ABANDONED_CAMP_TREES_PALE_OAK,
        ABANDONED_CAMP_TREES_PINE,
        ABANDONED_CAMP_TREES_RED_POPLAR,
        ABANDONED_CAMP_TREES_SPRUCE,
        ABANDONED_CAMP_TREES_SPRUCE_ON_SNOW,
        ABANDONED_CAMP_TREES_SUPER_BIRCH_BEES,
        ABANDONED_CAMP_TREES_THICK_SPRUCE,
        ABANDONED_CAMP_TREES_YELLOW_POPLAR,
        ANCIENT_CITY_CITY_ENTRANCE,
        ANCIENT_CITY_CITY_CENTER,
        ANCIENT_CITY_CITY_CENTER_WALLS,
        ANCIENT_CITY_SCULK,
        ANCIENT_CITY_STRUCTURES,
        ANCIENT_CITY_WALLS,
        ANCIENT_CITY_WALLS_NO_CORNERS,
        BASTION_BLOCKS_GOLD,
        BASTION_BRIDGE_BRIDGE_PIECES,
        BASTION_BRIDGE_CONNECTORS,
        BASTION_BRIDGE_LEGS,
        BASTION_BRIDGE_RAMPART_PLATES,
        BASTION_BRIDGE_RAMPARTS,
        BASTION_BRIDGE_STARTING_PIECES,
        BASTION_BRIDGE_WALLS,
        BASTION_HOGLIN_STABLE_CONNECTORS,
        BASTION_HOGLIN_STABLE_LARGE_STABLES_INNER,
        BASTION_HOGLIN_STABLE_LARGE_STABLES_OUTER,
        BASTION_HOGLIN_STABLE_MIRRORED_STARTING_PIECES,
        BASTION_HOGLIN_STABLE_POSTS,
        BASTION_HOGLIN_STABLE_RAMPART_PLATES,
        BASTION_HOGLIN_STABLE_RAMPARTS,
        BASTION_HOGLIN_STABLE_SMALL_STABLES_INNER,
        BASTION_HOGLIN_STABLE_SMALL_STABLES_OUTER,
        BASTION_HOGLIN_STABLE_STAIRS,
        BASTION_HOGLIN_STABLE_STARTING_PIECES,
        BASTION_HOGLIN_STABLE_WALL_BASES,
        BASTION_HOGLIN_STABLE_WALLS,
        BASTION_MOBS_HOGLIN,
        BASTION_MOBS_PIGLIN,
        BASTION_MOBS_PIGLIN_MELEE,
        BASTION_STARTS,
        BASTION_TREASURE_BASES,
        BASTION_TREASURE_BASES_CENTERS,
        BASTION_TREASURE_BRAINS,
        BASTION_TREASURE_CONNECTORS,
        BASTION_TREASURE_CORNERS_BOTTOM,
        BASTION_TREASURE_CORNERS_EDGES,
        BASTION_TREASURE_CORNERS_MIDDLE,
        BASTION_TREASURE_CORNERS_TOP,
        BASTION_TREASURE_ENTRANCES,
        BASTION_TREASURE_EXTENSIONS_HOUSES,
        BASTION_TREASURE_EXTENSIONS_LARGE_POOL,
        BASTION_TREASURE_EXTENSIONS_SMALL_POOL,
        BASTION_TREASURE_RAMPARTS,
        BASTION_TREASURE_ROOFS,
        BASTION_TREASURE_STAIRS,
        BASTION_TREASURE_WALLS,
        BASTION_TREASURE_WALLS_BOTTOM,
        BASTION_TREASURE_WALLS_MID,
        BASTION_TREASURE_WALLS_OUTER,
        BASTION_TREASURE_WALLS_TOP,
        BASTION_UNITS_CENTER_PIECES,
        BASTION_UNITS_EDGE_WALL_UNITS,
        BASTION_UNITS_EDGES,
        BASTION_UNITS_FILLERS_STAGE_0,
        BASTION_UNITS_LARGE_RAMPARTS,
        BASTION_UNITS_PATHWAYS,
        BASTION_UNITS_RAMPART_PLATES,
        BASTION_UNITS_RAMPARTS,
        BASTION_UNITS_STAGES_ROT_STAGE_1,
        BASTION_UNITS_STAGES_STAGE_0,
        BASTION_UNITS_STAGES_STAGE_1,
        BASTION_UNITS_STAGES_STAGE_2,
        BASTION_UNITS_STAGES_STAGE_3,
        BASTION_UNITS_WALL_UNITS,
        BASTION_UNITS_WALLS_WALL_BASES,
        EMPTY,
        PILLAGER_OUTPOST_BASE_PLATES,
        PILLAGER_OUTPOST_FEATURE_PLATES,
        PILLAGER_OUTPOST_FEATURES,
        PILLAGER_OUTPOST_TOWERS,
        TRAIL_RUINS_BUILDINGS,
        TRAIL_RUINS_BUILDINGS_GROUPED,
        TRAIL_RUINS_DECOR,
        TRAIL_RUINS_ROADS,
        TRAIL_RUINS_TOWER,
        TRAIL_RUINS_TOWER_ADDITIONS,
        TRAIL_RUINS_TOWER_TOWER_TOP,
        TRIAL_CHAMBERS_ATRIUM,
        TRIAL_CHAMBERS_CHAMBER_ADDON,
        TRIAL_CHAMBERS_CHAMBER_ASSEMBLY,
        TRIAL_CHAMBERS_CHAMBER_END,
        TRIAL_CHAMBERS_CHAMBER_ENTRANCE_CAP,
        TRIAL_CHAMBERS_CHAMBER_ERUPTION,
        TRIAL_CHAMBERS_CHAMBER_PEDESTAL,
        TRIAL_CHAMBERS_CHAMBER_SLANTED,
        TRIAL_CHAMBERS_CHAMBERS_END,
        TRIAL_CHAMBERS_CHESTS_CONTENTS_SUPPLY,
        TRIAL_CHAMBERS_CHESTS_SUPPLY,
        TRIAL_CHAMBERS_CORRIDOR,
        TRIAL_CHAMBERS_CORRIDOR_SLICES,
        TRIAL_CHAMBERS_CORRIDORS_ADDON_LOWER,
        TRIAL_CHAMBERS_CORRIDORS_ADDON_MIDDLE,
        TRIAL_CHAMBERS_CORRIDORS_ADDON_MIDDLE_UPPER,
        TRIAL_CHAMBERS_DECOR,
        TRIAL_CHAMBERS_DECOR_BED,
        TRIAL_CHAMBERS_DECOR_CHAMBER,
        TRIAL_CHAMBERS_DECOR_DISPOSAL,
        TRIAL_CHAMBERS_DISPENSERS_CHAMBER,
        TRIAL_CHAMBERS_ENTRANCE,
        TRIAL_CHAMBERS_HALLWAY,
        TRIAL_CHAMBERS_HALLWAY_FALLBACK,
        TRIAL_CHAMBERS_REWARD_ALL,
        TRIAL_CHAMBERS_REWARD_CONTENTS_DEFAULT,
        TRIAL_CHAMBERS_REWARD_OMINOUS_VAULT,
        TRIAL_CHAMBERS_SPAWNER_ALL,
        TRIAL_CHAMBERS_SPAWNER_BREEZE,
        TRIAL_CHAMBERS_SPAWNER_CONTENTS_BREEZE,
        TRIAL_CHAMBERS_SPAWNER_MELEE,
        TRIAL_CHAMBERS_SPAWNER_MELEE_HUSK,
        TRIAL_CHAMBERS_SPAWNER_MELEE_SPIDER,
        TRIAL_CHAMBERS_SPAWNER_MELEE_ZOMBIE,
        TRIAL_CHAMBERS_SPAWNER_RANGED,
        TRIAL_CHAMBERS_SPAWNER_RANGED_POISON_SKELETON,
        TRIAL_CHAMBERS_SPAWNER_RANGED_SKELETON,
        TRIAL_CHAMBERS_SPAWNER_RANGED_STRAY,
        TRIAL_CHAMBERS_SPAWNER_SLOW_RANGED,
        TRIAL_CHAMBERS_SPAWNER_SLOW_RANGED_POISON_SKELETON,
        TRIAL_CHAMBERS_SPAWNER_SLOW_RANGED_SKELETON,
        TRIAL_CHAMBERS_SPAWNER_SLOW_RANGED_STRAY,
        TRIAL_CHAMBERS_SPAWNER_SMALL_MELEE,
        TRIAL_CHAMBERS_SPAWNER_SMALL_MELEE_BABY_ZOMBIE,
        TRIAL_CHAMBERS_SPAWNER_SMALL_MELEE_CAVE_SPIDER,
        TRIAL_CHAMBERS_SPAWNER_SMALL_MELEE_SILVERFISH,
        TRIAL_CHAMBERS_SPAWNER_SMALL_MELEE_SLIME,
        VILLAGE_COMMON_ANIMALS,
        VILLAGE_COMMON_BUTCHER_ANIMALS,
        VILLAGE_COMMON_CATS,
        VILLAGE_COMMON_IRON_GOLEM,
        VILLAGE_COMMON_SHEEP,
        VILLAGE_COMMON_WELL_BOTTOMS,
        VILLAGE_DESERT_CAMEL,
        VILLAGE_DESERT_DECOR,
        VILLAGE_DESERT_HOUSES,
        VILLAGE_DESERT_STREETS,
        VILLAGE_DESERT_TERMINATORS,
        VILLAGE_DESERT_TOWN_CENTERS,
        VILLAGE_DESERT_VILLAGERS,
        VILLAGE_DESERT_ZOMBIE_DECOR,
        VILLAGE_DESERT_ZOMBIE_HOUSES,
        VILLAGE_DESERT_ZOMBIE_STREETS,
        VILLAGE_DESERT_ZOMBIE_TERMINATORS,
        VILLAGE_DESERT_ZOMBIE_VILLAGERS,
        VILLAGE_PLAINS_DECOR,
        VILLAGE_PLAINS_HOUSES,
        VILLAGE_PLAINS_STREETS,
        VILLAGE_PLAINS_TERMINATORS,
        VILLAGE_PLAINS_TOWN_CENTERS,
        VILLAGE_PLAINS_TREES,
        VILLAGE_PLAINS_VILLAGERS,
        VILLAGE_PLAINS_ZOMBIE_DECOR,
        VILLAGE_PLAINS_ZOMBIE_HOUSES,
        VILLAGE_PLAINS_ZOMBIE_STREETS,
        VILLAGE_PLAINS_ZOMBIE_VILLAGERS,
        VILLAGE_SAVANNA_DECOR,
        VILLAGE_SAVANNA_HOUSES,
        VILLAGE_SAVANNA_STREETS,
        VILLAGE_SAVANNA_TERMINATORS,
        VILLAGE_SAVANNA_TOWN_CENTERS,
        VILLAGE_SAVANNA_TREES,
        VILLAGE_SAVANNA_VILLAGERS,
        VILLAGE_SAVANNA_ZOMBIE_DECOR,
        VILLAGE_SAVANNA_ZOMBIE_HOUSES,
        VILLAGE_SAVANNA_ZOMBIE_STREETS,
        VILLAGE_SAVANNA_ZOMBIE_TERMINATORS,
        VILLAGE_SAVANNA_ZOMBIE_VILLAGERS,
        VILLAGE_SNOWY_DECOR,
        VILLAGE_SNOWY_HOUSES,
        VILLAGE_SNOWY_STREETS,
        VILLAGE_SNOWY_TERMINATORS,
        VILLAGE_SNOWY_TOWN_CENTERS,
        VILLAGE_SNOWY_TREES,
        VILLAGE_SNOWY_VILLAGERS,
        VILLAGE_SNOWY_ZOMBIE_DECOR,
        VILLAGE_SNOWY_ZOMBIE_HOUSES,
        VILLAGE_SNOWY_ZOMBIE_STREETS,
        VILLAGE_SNOWY_ZOMBIE_VILLAGERS,
        VILLAGE_TAIGA_DECOR,
        VILLAGE_TAIGA_HOUSES,
        VILLAGE_TAIGA_STREETS,
        VILLAGE_TAIGA_TERMINATORS,
        VILLAGE_TAIGA_TOWN_CENTERS,
        VILLAGE_TAIGA_VILLAGERS,
        VILLAGE_TAIGA_ZOMBIE_DECOR,
        VILLAGE_TAIGA_ZOMBIE_HOUSES,
        VILLAGE_TAIGA_ZOMBIE_STREETS,
        VILLAGE_TAIGA_ZOMBIE_VILLAGERS
    );

    private TemplatePoolKeys() {
        throw new UnsupportedOperationException("TemplatePoolKeys cannot be instantiated.");
    }

    private static TypedKey<TemplatePool> create(@KeyPattern final String value) {
        return TypedKey.withRegistry(ServerRegistryKey.TEMPLATE_POOL, value);
    }

    /**
     * Returns a stream containing all keys declared by this class.
     *
     * @return a stream of registry keys
     */
    public static Stream<TypedKey<TemplatePool>> values() {
        return VALUES.stream();
    }
}
