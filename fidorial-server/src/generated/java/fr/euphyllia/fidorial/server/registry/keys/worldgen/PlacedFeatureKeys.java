package fr.euphyllia.fidorial.server.registry.keys.worldgen;

import fr.euphyllia.fidorial.server.registry.ServerRegistryKey;
import fr.euphyllia.fidorial.server.world.generation.feature.PlacedFeature;
import fr.fidorial.annotation.MinecraftData;
import fr.fidorial.registry.TypedKey;
import java.util.List;
import java.util.stream.Stream;
import net.kyori.adventure.key.KeyPattern;

/**
 * Typed keys for entries in the {@code minecraft:worldgen/placed_feature} registry.
 */
@MinecraftData
public final class PlacedFeatureKeys {
    /**
     * Key for {@code minecraft:acacia}.
     */
    public static final TypedKey<PlacedFeature> ACACIA = create("acacia");

    /**
     * Key for {@code minecraft:acacia_checked}.
     */
    public static final TypedKey<PlacedFeature> ACACIA_CHECKED = create("acacia_checked");

    /**
     * Key for {@code minecraft:amethyst_geode}.
     */
    public static final TypedKey<PlacedFeature> AMETHYST_GEODE = create("amethyst_geode");

    /**
     * Key for {@code minecraft:bamboo}.
     */
    public static final TypedKey<PlacedFeature> BAMBOO = create("bamboo");

    /**
     * Key for {@code minecraft:bamboo_in_structure}.
     */
    public static final TypedKey<PlacedFeature> BAMBOO_IN_STRUCTURE = create("bamboo_in_structure");

    /**
     * Key for {@code minecraft:bamboo_light}.
     */
    public static final TypedKey<PlacedFeature> BAMBOO_LIGHT = create("bamboo_light");

    /**
     * Key for {@code minecraft:bamboo_vegetation}.
     */
    public static final TypedKey<PlacedFeature> BAMBOO_VEGETATION = create("bamboo_vegetation");

    /**
     * Key for {@code minecraft:basalt_blobs}.
     */
    public static final TypedKey<PlacedFeature> BASALT_BLOBS = create("basalt_blobs");

    /**
     * Key for {@code minecraft:basalt_pillar}.
     */
    public static final TypedKey<PlacedFeature> BASALT_PILLAR = create("basalt_pillar");

    /**
     * Key for {@code minecraft:birch_bees_0002}.
     */
    public static final TypedKey<PlacedFeature> BIRCH_BEES_0002 = create("birch_bees_0002");

    /**
     * Key for {@code minecraft:birch_bees_0002_leaf_litter}.
     */
    public static final TypedKey<PlacedFeature> BIRCH_BEES_0002_LEAF_LITTER = create("birch_bees_0002_leaf_litter");

    /**
     * Key for {@code minecraft:birch_bees_002}.
     */
    public static final TypedKey<PlacedFeature> BIRCH_BEES_002 = create("birch_bees_002");

    /**
     * Key for {@code minecraft:birch_checked}.
     */
    public static final TypedKey<PlacedFeature> BIRCH_CHECKED = create("birch_checked");

    /**
     * Key for {@code minecraft:birch_leaf_litter}.
     */
    public static final TypedKey<PlacedFeature> BIRCH_LEAF_LITTER = create("birch_leaf_litter");

    /**
     * Key for {@code minecraft:birch_tall}.
     */
    public static final TypedKey<PlacedFeature> BIRCH_TALL = create("birch_tall");

    /**
     * Key for {@code minecraft:blackstone_blobs}.
     */
    public static final TypedKey<PlacedFeature> BLACKSTONE_BLOBS = create("blackstone_blobs");

    /**
     * Key for {@code minecraft:blue_ice}.
     */
    public static final TypedKey<PlacedFeature> BLUE_ICE = create("blue_ice");

    /**
     * Key for {@code minecraft:brown_mushroom_dappled_forest}.
     */
    public static final TypedKey<PlacedFeature> BROWN_MUSHROOM_DAPPLED_FOREST = create("brown_mushroom_dappled_forest");

    /**
     * Key for {@code minecraft:brown_mushroom_nether}.
     */
    public static final TypedKey<PlacedFeature> BROWN_MUSHROOM_NETHER = create("brown_mushroom_nether");

    /**
     * Key for {@code minecraft:brown_mushroom_normal}.
     */
    public static final TypedKey<PlacedFeature> BROWN_MUSHROOM_NORMAL = create("brown_mushroom_normal");

    /**
     * Key for {@code minecraft:brown_mushroom_old_growth}.
     */
    public static final TypedKey<PlacedFeature> BROWN_MUSHROOM_OLD_GROWTH = create("brown_mushroom_old_growth");

    /**
     * Key for {@code minecraft:brown_mushroom_swamp}.
     */
    public static final TypedKey<PlacedFeature> BROWN_MUSHROOM_SWAMP = create("brown_mushroom_swamp");

    /**
     * Key for {@code minecraft:brown_mushroom_taiga}.
     */
    public static final TypedKey<PlacedFeature> BROWN_MUSHROOM_TAIGA = create("brown_mushroom_taiga");

    /**
     * Key for {@code minecraft:cave_vines}.
     */
    public static final TypedKey<PlacedFeature> CAVE_VINES = create("cave_vines");

    /**
     * Key for {@code minecraft:cherry_bees_005}.
     */
    public static final TypedKey<PlacedFeature> CHERRY_BEES_005 = create("cherry_bees_005");

    /**
     * Key for {@code minecraft:cherry_checked}.
     */
    public static final TypedKey<PlacedFeature> CHERRY_CHECKED = create("cherry_checked");

    /**
     * Key for {@code minecraft:chorus_plant}.
     */
    public static final TypedKey<PlacedFeature> CHORUS_PLANT = create("chorus_plant");

    /**
     * Key for {@code minecraft:classic_vines_cave_feature}.
     */
    public static final TypedKey<PlacedFeature> CLASSIC_VINES_CAVE_FEATURE = create("classic_vines_cave_feature");

    /**
     * Key for {@code minecraft:crimson_forest_vegetation}.
     */
    public static final TypedKey<PlacedFeature> CRIMSON_FOREST_VEGETATION = create("crimson_forest_vegetation");

    /**
     * Key for {@code minecraft:crimson_fungi}.
     */
    public static final TypedKey<PlacedFeature> CRIMSON_FUNGI = create("crimson_fungi");

    /**
     * Key for {@code minecraft:dark_forest_vegetation}.
     */
    public static final TypedKey<PlacedFeature> DARK_FOREST_VEGETATION = create("dark_forest_vegetation");

    /**
     * Key for {@code minecraft:dark_oak_checked}.
     */
    public static final TypedKey<PlacedFeature> DARK_OAK_CHECKED = create("dark_oak_checked");

    /**
     * Key for {@code minecraft:dark_oak_leaf_litter}.
     */
    public static final TypedKey<PlacedFeature> DARK_OAK_LEAF_LITTER = create("dark_oak_leaf_litter");

    /**
     * Key for {@code minecraft:delta}.
     */
    public static final TypedKey<PlacedFeature> DELTA = create("delta");

    /**
     * Key for {@code minecraft:desert_well}.
     */
    public static final TypedKey<PlacedFeature> DESERT_WELL = create("desert_well");

    /**
     * Key for {@code minecraft:disk_clay}.
     */
    public static final TypedKey<PlacedFeature> DISK_CLAY = create("disk_clay");

    /**
     * Key for {@code minecraft:disk_grass}.
     */
    public static final TypedKey<PlacedFeature> DISK_GRASS = create("disk_grass");

    /**
     * Key for {@code minecraft:disk_gravel}.
     */
    public static final TypedKey<PlacedFeature> DISK_GRAVEL = create("disk_gravel");

    /**
     * Key for {@code minecraft:disk_sand}.
     */
    public static final TypedKey<PlacedFeature> DISK_SAND = create("disk_sand");

    /**
     * Key for {@code minecraft:dripstone_cluster}.
     */
    public static final TypedKey<PlacedFeature> DRIPSTONE_CLUSTER = create("dripstone_cluster");

    /**
     * Key for {@code minecraft:end_gateway_return}.
     */
    public static final TypedKey<PlacedFeature> END_GATEWAY_RETURN = create("end_gateway_return");

    /**
     * Key for {@code minecraft:end_island_decorated}.
     */
    public static final TypedKey<PlacedFeature> END_ISLAND_DECORATED = create("end_island_decorated");

    /**
     * Key for {@code minecraft:end_platform}.
     */
    public static final TypedKey<PlacedFeature> END_PLATFORM = create("end_platform");

    /**
     * Key for {@code minecraft:end_spike}.
     */
    public static final TypedKey<PlacedFeature> END_SPIKE = create("end_spike");

    /**
     * Key for {@code minecraft:fallen_birch_tree}.
     */
    public static final TypedKey<PlacedFeature> FALLEN_BIRCH_TREE = create("fallen_birch_tree");

    /**
     * Key for {@code minecraft:fallen_jungle_tree}.
     */
    public static final TypedKey<PlacedFeature> FALLEN_JUNGLE_TREE = create("fallen_jungle_tree");

    /**
     * Key for {@code minecraft:fallen_oak_tree}.
     */
    public static final TypedKey<PlacedFeature> FALLEN_OAK_TREE = create("fallen_oak_tree");

    /**
     * Key for {@code minecraft:fallen_poplar_tree}.
     */
    public static final TypedKey<PlacedFeature> FALLEN_POPLAR_TREE = create("fallen_poplar_tree");

    /**
     * Key for {@code minecraft:fallen_spruce_tree}.
     */
    public static final TypedKey<PlacedFeature> FALLEN_SPRUCE_TREE = create("fallen_spruce_tree");

    /**
     * Key for {@code minecraft:fallen_super_birch_tree}.
     */
    public static final TypedKey<PlacedFeature> FALLEN_SUPER_BIRCH_TREE = create("fallen_super_birch_tree");

    /**
     * Key for {@code minecraft:fancy_oak_bees}.
     */
    public static final TypedKey<PlacedFeature> FANCY_OAK_BEES = create("fancy_oak_bees");

    /**
     * Key for {@code minecraft:fancy_oak_bees_0002_leaf_litter}.
     */
    public static final TypedKey<PlacedFeature> FANCY_OAK_BEES_0002_LEAF_LITTER = create("fancy_oak_bees_0002_leaf_litter");

    /**
     * Key for {@code minecraft:fancy_oak_bees_002}.
     */
    public static final TypedKey<PlacedFeature> FANCY_OAK_BEES_002 = create("fancy_oak_bees_002");

    /**
     * Key for {@code minecraft:fancy_oak_checked}.
     */
    public static final TypedKey<PlacedFeature> FANCY_OAK_CHECKED = create("fancy_oak_checked");

    /**
     * Key for {@code minecraft:fancy_oak_leaf_litter}.
     */
    public static final TypedKey<PlacedFeature> FANCY_OAK_LEAF_LITTER = create("fancy_oak_leaf_litter");

    /**
     * Key for {@code minecraft:flower_cherry}.
     */
    public static final TypedKey<PlacedFeature> FLOWER_CHERRY = create("flower_cherry");

    /**
     * Key for {@code minecraft:flower_default}.
     */
    public static final TypedKey<PlacedFeature> FLOWER_DEFAULT = create("flower_default");

    /**
     * Key for {@code minecraft:flower_flower_forest}.
     */
    public static final TypedKey<PlacedFeature> FLOWER_FLOWER_FOREST = create("flower_flower_forest");

    /**
     * Key for {@code minecraft:flower_forest_flowers}.
     */
    public static final TypedKey<PlacedFeature> FLOWER_FOREST_FLOWERS = create("flower_forest_flowers");

    /**
     * Key for {@code minecraft:flower_meadow}.
     */
    public static final TypedKey<PlacedFeature> FLOWER_MEADOW = create("flower_meadow");

    /**
     * Key for {@code minecraft:flower_pale_garden}.
     */
    public static final TypedKey<PlacedFeature> FLOWER_PALE_GARDEN = create("flower_pale_garden");

    /**
     * Key for {@code minecraft:flower_plain}.
     */
    public static final TypedKey<PlacedFeature> FLOWER_PLAIN = create("flower_plain");

    /**
     * Key for {@code minecraft:flower_plains}.
     */
    public static final TypedKey<PlacedFeature> FLOWER_PLAINS = create("flower_plains");

    /**
     * Key for {@code minecraft:flower_swamp}.
     */
    public static final TypedKey<PlacedFeature> FLOWER_SWAMP = create("flower_swamp");

    /**
     * Key for {@code minecraft:flower_warm}.
     */
    public static final TypedKey<PlacedFeature> FLOWER_WARM = create("flower_warm");

    /**
     * Key for {@code minecraft:forest_flowers}.
     */
    public static final TypedKey<PlacedFeature> FOREST_FLOWERS = create("forest_flowers");

    /**
     * Key for {@code minecraft:forest_rock}.
     */
    public static final TypedKey<PlacedFeature> FOREST_ROCK = create("forest_rock");

    /**
     * Key for {@code minecraft:fossil_lower}.
     */
    public static final TypedKey<PlacedFeature> FOSSIL_LOWER = create("fossil_lower");

    /**
     * Key for {@code minecraft:fossil_upper}.
     */
    public static final TypedKey<PlacedFeature> FOSSIL_UPPER = create("fossil_upper");

    /**
     * Key for {@code minecraft:freeze_top_layer}.
     */
    public static final TypedKey<PlacedFeature> FREEZE_TOP_LAYER = create("freeze_top_layer");

    /**
     * Key for {@code minecraft:glow_lichen}.
     */
    public static final TypedKey<PlacedFeature> GLOW_LICHEN = create("glow_lichen");

    /**
     * Key for {@code minecraft:glowstone}.
     */
    public static final TypedKey<PlacedFeature> GLOWSTONE = create("glowstone");

    /**
     * Key for {@code minecraft:glowstone_extra}.
     */
    public static final TypedKey<PlacedFeature> GLOWSTONE_EXTRA = create("glowstone_extra");

    /**
     * Key for {@code minecraft:grass_bonemeal}.
     */
    public static final TypedKey<PlacedFeature> GRASS_BONEMEAL = create("grass_bonemeal");

    /**
     * Key for {@code minecraft:ice_cave_ore_andesite_lower}.
     */
    public static final TypedKey<PlacedFeature> ICE_CAVE_ORE_ANDESITE_LOWER = create("ice_cave_ore_andesite_lower");

    /**
     * Key for {@code minecraft:ice_cave_ore_andesite_upper}.
     */
    public static final TypedKey<PlacedFeature> ICE_CAVE_ORE_ANDESITE_UPPER = create("ice_cave_ore_andesite_upper");

    /**
     * Key for {@code minecraft:ice_cave_ore_coal_lower}.
     */
    public static final TypedKey<PlacedFeature> ICE_CAVE_ORE_COAL_LOWER = create("ice_cave_ore_coal_lower");

    /**
     * Key for {@code minecraft:ice_cave_ore_coal_upper}.
     */
    public static final TypedKey<PlacedFeature> ICE_CAVE_ORE_COAL_UPPER = create("ice_cave_ore_coal_upper");

    /**
     * Key for {@code minecraft:ice_cave_ore_copper}.
     */
    public static final TypedKey<PlacedFeature> ICE_CAVE_ORE_COPPER = create("ice_cave_ore_copper");

    /**
     * Key for {@code minecraft:ice_cave_ore_diamond}.
     */
    public static final TypedKey<PlacedFeature> ICE_CAVE_ORE_DIAMOND = create("ice_cave_ore_diamond");

    /**
     * Key for {@code minecraft:ice_cave_ore_diamond_buried}.
     */
    public static final TypedKey<PlacedFeature> ICE_CAVE_ORE_DIAMOND_BURIED = create("ice_cave_ore_diamond_buried");

    /**
     * Key for {@code minecraft:ice_cave_ore_diamond_large}.
     */
    public static final TypedKey<PlacedFeature> ICE_CAVE_ORE_DIAMOND_LARGE = create("ice_cave_ore_diamond_large");

    /**
     * Key for {@code minecraft:ice_cave_ore_diamond_medium}.
     */
    public static final TypedKey<PlacedFeature> ICE_CAVE_ORE_DIAMOND_MEDIUM = create("ice_cave_ore_diamond_medium");

    /**
     * Key for {@code minecraft:ice_cave_ore_diorite_lower}.
     */
    public static final TypedKey<PlacedFeature> ICE_CAVE_ORE_DIORITE_LOWER = create("ice_cave_ore_diorite_lower");

    /**
     * Key for {@code minecraft:ice_cave_ore_diorite_upper}.
     */
    public static final TypedKey<PlacedFeature> ICE_CAVE_ORE_DIORITE_UPPER = create("ice_cave_ore_diorite_upper");

    /**
     * Key for {@code minecraft:ice_cave_ore_gold}.
     */
    public static final TypedKey<PlacedFeature> ICE_CAVE_ORE_GOLD = create("ice_cave_ore_gold");

    /**
     * Key for {@code minecraft:ice_cave_ore_gold_lower}.
     */
    public static final TypedKey<PlacedFeature> ICE_CAVE_ORE_GOLD_LOWER = create("ice_cave_ore_gold_lower");

    /**
     * Key for {@code minecraft:ice_cave_ore_gravel}.
     */
    public static final TypedKey<PlacedFeature> ICE_CAVE_ORE_GRAVEL = create("ice_cave_ore_gravel");

    /**
     * Key for {@code minecraft:ice_cave_ore_iron_middle}.
     */
    public static final TypedKey<PlacedFeature> ICE_CAVE_ORE_IRON_MIDDLE = create("ice_cave_ore_iron_middle");

    /**
     * Key for {@code minecraft:ice_cave_ore_iron_small}.
     */
    public static final TypedKey<PlacedFeature> ICE_CAVE_ORE_IRON_SMALL = create("ice_cave_ore_iron_small");

    /**
     * Key for {@code minecraft:ice_cave_ore_iron_upper}.
     */
    public static final TypedKey<PlacedFeature> ICE_CAVE_ORE_IRON_UPPER = create("ice_cave_ore_iron_upper");

    /**
     * Key for {@code minecraft:ice_cave_ore_lapis}.
     */
    public static final TypedKey<PlacedFeature> ICE_CAVE_ORE_LAPIS = create("ice_cave_ore_lapis");

    /**
     * Key for {@code minecraft:ice_cave_ore_lapis_buried}.
     */
    public static final TypedKey<PlacedFeature> ICE_CAVE_ORE_LAPIS_BURIED = create("ice_cave_ore_lapis_buried");

    /**
     * Key for {@code minecraft:ice_cave_ore_redstone}.
     */
    public static final TypedKey<PlacedFeature> ICE_CAVE_ORE_REDSTONE = create("ice_cave_ore_redstone");

    /**
     * Key for {@code minecraft:ice_cave_ore_redstone_lower}.
     */
    public static final TypedKey<PlacedFeature> ICE_CAVE_ORE_REDSTONE_LOWER = create("ice_cave_ore_redstone_lower");

    /**
     * Key for {@code minecraft:ice_crevasse}.
     */
    public static final TypedKey<PlacedFeature> ICE_CREVASSE = create("ice_crevasse");

    /**
     * Key for {@code minecraft:ice_crystals}.
     */
    public static final TypedKey<PlacedFeature> ICE_CRYSTALS = create("ice_crystals");

    /**
     * Key for {@code minecraft:ice_patch}.
     */
    public static final TypedKey<PlacedFeature> ICE_PATCH = create("ice_patch");

    /**
     * Key for {@code minecraft:ice_spike}.
     */
    public static final TypedKey<PlacedFeature> ICE_SPIKE = create("ice_spike");

    /**
     * Key for {@code minecraft:iceberg_blue}.
     */
    public static final TypedKey<PlacedFeature> ICEBERG_BLUE = create("iceberg_blue");

    /**
     * Key for {@code minecraft:iceberg_packed}.
     */
    public static final TypedKey<PlacedFeature> ICEBERG_PACKED = create("iceberg_packed");

    /**
     * Key for {@code minecraft:icicle_cluster}.
     */
    public static final TypedKey<PlacedFeature> ICICLE_CLUSTER = create("icicle_cluster");

    /**
     * Key for {@code minecraft:jungle_bush}.
     */
    public static final TypedKey<PlacedFeature> JUNGLE_BUSH = create("jungle_bush");

    /**
     * Key for {@code minecraft:jungle_tree}.
     */
    public static final TypedKey<PlacedFeature> JUNGLE_TREE = create("jungle_tree");

    /**
     * Key for {@code minecraft:kelp_cold}.
     */
    public static final TypedKey<PlacedFeature> KELP_COLD = create("kelp_cold");

    /**
     * Key for {@code minecraft:kelp_warm}.
     */
    public static final TypedKey<PlacedFeature> KELP_WARM = create("kelp_warm");

    /**
     * Key for {@code minecraft:lake_lava_surface}.
     */
    public static final TypedKey<PlacedFeature> LAKE_LAVA_SURFACE = create("lake_lava_surface");

    /**
     * Key for {@code minecraft:lake_lava_underground}.
     */
    public static final TypedKey<PlacedFeature> LAKE_LAVA_UNDERGROUND = create("lake_lava_underground");

    /**
     * Key for {@code minecraft:large_basalt_columns}.
     */
    public static final TypedKey<PlacedFeature> LARGE_BASALT_COLUMNS = create("large_basalt_columns");

    /**
     * Key for {@code minecraft:large_dripstone}.
     */
    public static final TypedKey<PlacedFeature> LARGE_DRIPSTONE = create("large_dripstone");

    /**
     * Key for {@code minecraft:large_icicle}.
     */
    public static final TypedKey<PlacedFeature> LARGE_ICICLE = create("large_icicle");

    /**
     * Key for {@code minecraft:lush_caves_ceiling_vegetation}.
     */
    public static final TypedKey<PlacedFeature> LUSH_CAVES_CEILING_VEGETATION = create("lush_caves_ceiling_vegetation");

    /**
     * Key for {@code minecraft:lush_caves_clay}.
     */
    public static final TypedKey<PlacedFeature> LUSH_CAVES_CLAY = create("lush_caves_clay");

    /**
     * Key for {@code minecraft:lush_caves_vegetation}.
     */
    public static final TypedKey<PlacedFeature> LUSH_CAVES_VEGETATION = create("lush_caves_vegetation");

    /**
     * Key for {@code minecraft:mangrove_checked}.
     */
    public static final TypedKey<PlacedFeature> MANGROVE_CHECKED = create("mangrove_checked");

    /**
     * Key for {@code minecraft:mega_jungle_tree_checked}.
     */
    public static final TypedKey<PlacedFeature> MEGA_JUNGLE_TREE_CHECKED = create("mega_jungle_tree_checked");

    /**
     * Key for {@code minecraft:mega_pine_checked}.
     */
    public static final TypedKey<PlacedFeature> MEGA_PINE_CHECKED = create("mega_pine_checked");

    /**
     * Key for {@code minecraft:mega_spruce_checked}.
     */
    public static final TypedKey<PlacedFeature> MEGA_SPRUCE_CHECKED = create("mega_spruce_checked");

    /**
     * Key for {@code minecraft:monster_room}.
     */
    public static final TypedKey<PlacedFeature> MONSTER_ROOM = create("monster_room");

    /**
     * Key for {@code minecraft:monster_room_deep}.
     */
    public static final TypedKey<PlacedFeature> MONSTER_ROOM_DEEP = create("monster_room_deep");

    /**
     * Key for {@code minecraft:mushroom_island_vegetation}.
     */
    public static final TypedKey<PlacedFeature> MUSHROOM_ISLAND_VEGETATION = create("mushroom_island_vegetation");

    /**
     * Key for {@code minecraft:nether_sprouts}.
     */
    public static final TypedKey<PlacedFeature> NETHER_SPROUTS = create("nether_sprouts");

    /**
     * Key for {@code minecraft:oak}.
     */
    public static final TypedKey<PlacedFeature> OAK = create("oak");

    /**
     * Key for {@code minecraft:oak_bees_0002_leaf_litter}.
     */
    public static final TypedKey<PlacedFeature> OAK_BEES_0002_LEAF_LITTER = create("oak_bees_0002_leaf_litter");

    /**
     * Key for {@code minecraft:oak_bees_002}.
     */
    public static final TypedKey<PlacedFeature> OAK_BEES_002 = create("oak_bees_002");

    /**
     * Key for {@code minecraft:oak_checked}.
     */
    public static final TypedKey<PlacedFeature> OAK_CHECKED = create("oak_checked");

    /**
     * Key for {@code minecraft:oak_leaf_litter}.
     */
    public static final TypedKey<PlacedFeature> OAK_LEAF_LITTER = create("oak_leaf_litter");

    /**
     * Key for {@code minecraft:orange_poplar}.
     */
    public static final TypedKey<PlacedFeature> ORANGE_POPLAR = create("orange_poplar");

    /**
     * Key for {@code minecraft:orange_poplar_leaf_litter}.
     */
    public static final TypedKey<PlacedFeature> ORANGE_POPLAR_LEAF_LITTER = create("orange_poplar_leaf_litter");

    /**
     * Key for {@code minecraft:ore_ancient_debris_large}.
     */
    public static final TypedKey<PlacedFeature> ORE_ANCIENT_DEBRIS_LARGE = create("ore_ancient_debris_large");

    /**
     * Key for {@code minecraft:ore_andesite_lower}.
     */
    public static final TypedKey<PlacedFeature> ORE_ANDESITE_LOWER = create("ore_andesite_lower");

    /**
     * Key for {@code minecraft:ore_andesite_upper}.
     */
    public static final TypedKey<PlacedFeature> ORE_ANDESITE_UPPER = create("ore_andesite_upper");

    /**
     * Key for {@code minecraft:ore_blackstone}.
     */
    public static final TypedKey<PlacedFeature> ORE_BLACKSTONE = create("ore_blackstone");

    /**
     * Key for {@code minecraft:ore_clay}.
     */
    public static final TypedKey<PlacedFeature> ORE_CLAY = create("ore_clay");

    /**
     * Key for {@code minecraft:ore_coal_lower}.
     */
    public static final TypedKey<PlacedFeature> ORE_COAL_LOWER = create("ore_coal_lower");

    /**
     * Key for {@code minecraft:ore_coal_upper}.
     */
    public static final TypedKey<PlacedFeature> ORE_COAL_UPPER = create("ore_coal_upper");

    /**
     * Key for {@code minecraft:ore_copper}.
     */
    public static final TypedKey<PlacedFeature> ORE_COPPER = create("ore_copper");

    /**
     * Key for {@code minecraft:ore_copper_large}.
     */
    public static final TypedKey<PlacedFeature> ORE_COPPER_LARGE = create("ore_copper_large");

    /**
     * Key for {@code minecraft:ore_debris_small}.
     */
    public static final TypedKey<PlacedFeature> ORE_DEBRIS_SMALL = create("ore_debris_small");

    /**
     * Key for {@code minecraft:ore_diamond}.
     */
    public static final TypedKey<PlacedFeature> ORE_DIAMOND = create("ore_diamond");

    /**
     * Key for {@code minecraft:ore_diamond_buried}.
     */
    public static final TypedKey<PlacedFeature> ORE_DIAMOND_BURIED = create("ore_diamond_buried");

    /**
     * Key for {@code minecraft:ore_diamond_large}.
     */
    public static final TypedKey<PlacedFeature> ORE_DIAMOND_LARGE = create("ore_diamond_large");

    /**
     * Key for {@code minecraft:ore_diamond_medium}.
     */
    public static final TypedKey<PlacedFeature> ORE_DIAMOND_MEDIUM = create("ore_diamond_medium");

    /**
     * Key for {@code minecraft:ore_diorite_lower}.
     */
    public static final TypedKey<PlacedFeature> ORE_DIORITE_LOWER = create("ore_diorite_lower");

    /**
     * Key for {@code minecraft:ore_diorite_upper}.
     */
    public static final TypedKey<PlacedFeature> ORE_DIORITE_UPPER = create("ore_diorite_upper");

    /**
     * Key for {@code minecraft:ore_dirt}.
     */
    public static final TypedKey<PlacedFeature> ORE_DIRT = create("ore_dirt");

    /**
     * Key for {@code minecraft:ore_emerald}.
     */
    public static final TypedKey<PlacedFeature> ORE_EMERALD = create("ore_emerald");

    /**
     * Key for {@code minecraft:ore_gold}.
     */
    public static final TypedKey<PlacedFeature> ORE_GOLD = create("ore_gold");

    /**
     * Key for {@code minecraft:ore_gold_deltas}.
     */
    public static final TypedKey<PlacedFeature> ORE_GOLD_DELTAS = create("ore_gold_deltas");

    /**
     * Key for {@code minecraft:ore_gold_extra}.
     */
    public static final TypedKey<PlacedFeature> ORE_GOLD_EXTRA = create("ore_gold_extra");

    /**
     * Key for {@code minecraft:ore_gold_lower}.
     */
    public static final TypedKey<PlacedFeature> ORE_GOLD_LOWER = create("ore_gold_lower");

    /**
     * Key for {@code minecraft:ore_gold_nether}.
     */
    public static final TypedKey<PlacedFeature> ORE_GOLD_NETHER = create("ore_gold_nether");

    /**
     * Key for {@code minecraft:ore_granite_lower}.
     */
    public static final TypedKey<PlacedFeature> ORE_GRANITE_LOWER = create("ore_granite_lower");

    /**
     * Key for {@code minecraft:ore_granite_upper}.
     */
    public static final TypedKey<PlacedFeature> ORE_GRANITE_UPPER = create("ore_granite_upper");

    /**
     * Key for {@code minecraft:ore_gravel}.
     */
    public static final TypedKey<PlacedFeature> ORE_GRAVEL = create("ore_gravel");

    /**
     * Key for {@code minecraft:ore_gravel_nether}.
     */
    public static final TypedKey<PlacedFeature> ORE_GRAVEL_NETHER = create("ore_gravel_nether");

    /**
     * Key for {@code minecraft:ore_infested}.
     */
    public static final TypedKey<PlacedFeature> ORE_INFESTED = create("ore_infested");

    /**
     * Key for {@code minecraft:ore_iron_middle}.
     */
    public static final TypedKey<PlacedFeature> ORE_IRON_MIDDLE = create("ore_iron_middle");

    /**
     * Key for {@code minecraft:ore_iron_small}.
     */
    public static final TypedKey<PlacedFeature> ORE_IRON_SMALL = create("ore_iron_small");

    /**
     * Key for {@code minecraft:ore_iron_upper}.
     */
    public static final TypedKey<PlacedFeature> ORE_IRON_UPPER = create("ore_iron_upper");

    /**
     * Key for {@code minecraft:ore_lapis}.
     */
    public static final TypedKey<PlacedFeature> ORE_LAPIS = create("ore_lapis");

    /**
     * Key for {@code minecraft:ore_lapis_buried}.
     */
    public static final TypedKey<PlacedFeature> ORE_LAPIS_BURIED = create("ore_lapis_buried");

    /**
     * Key for {@code minecraft:ore_magma}.
     */
    public static final TypedKey<PlacedFeature> ORE_MAGMA = create("ore_magma");

    /**
     * Key for {@code minecraft:ore_quartz_deltas}.
     */
    public static final TypedKey<PlacedFeature> ORE_QUARTZ_DELTAS = create("ore_quartz_deltas");

    /**
     * Key for {@code minecraft:ore_quartz_nether}.
     */
    public static final TypedKey<PlacedFeature> ORE_QUARTZ_NETHER = create("ore_quartz_nether");

    /**
     * Key for {@code minecraft:ore_redstone}.
     */
    public static final TypedKey<PlacedFeature> ORE_REDSTONE = create("ore_redstone");

    /**
     * Key for {@code minecraft:ore_redstone_lower}.
     */
    public static final TypedKey<PlacedFeature> ORE_REDSTONE_LOWER = create("ore_redstone_lower");

    /**
     * Key for {@code minecraft:ore_soul_sand}.
     */
    public static final TypedKey<PlacedFeature> ORE_SOUL_SAND = create("ore_soul_sand");

    /**
     * Key for {@code minecraft:ore_tuff}.
     */
    public static final TypedKey<PlacedFeature> ORE_TUFF = create("ore_tuff");

    /**
     * Key for {@code minecraft:pale_garden_flowers}.
     */
    public static final TypedKey<PlacedFeature> PALE_GARDEN_FLOWERS = create("pale_garden_flowers");

    /**
     * Key for {@code minecraft:pale_garden_vegetation}.
     */
    public static final TypedKey<PlacedFeature> PALE_GARDEN_VEGETATION = create("pale_garden_vegetation");

    /**
     * Key for {@code minecraft:pale_moss_patch}.
     */
    public static final TypedKey<PlacedFeature> PALE_MOSS_PATCH = create("pale_moss_patch");

    /**
     * Key for {@code minecraft:pale_oak_checked}.
     */
    public static final TypedKey<PlacedFeature> PALE_OAK_CHECKED = create("pale_oak_checked");

    /**
     * Key for {@code minecraft:pale_oak_creaking_checked}.
     */
    public static final TypedKey<PlacedFeature> PALE_OAK_CREAKING_CHECKED = create("pale_oak_creaking_checked");

    /**
     * Key for {@code minecraft:patch_berry_bush}.
     */
    public static final TypedKey<PlacedFeature> PATCH_BERRY_BUSH = create("patch_berry_bush");

    /**
     * Key for {@code minecraft:patch_berry_common}.
     */
    public static final TypedKey<PlacedFeature> PATCH_BERRY_COMMON = create("patch_berry_common");

    /**
     * Key for {@code minecraft:patch_berry_rare}.
     */
    public static final TypedKey<PlacedFeature> PATCH_BERRY_RARE = create("patch_berry_rare");

    /**
     * Key for {@code minecraft:patch_bush}.
     */
    public static final TypedKey<PlacedFeature> PATCH_BUSH = create("patch_bush");

    /**
     * Key for {@code minecraft:patch_cactus}.
     */
    public static final TypedKey<PlacedFeature> PATCH_CACTUS = create("patch_cactus");

    /**
     * Key for {@code minecraft:patch_cactus_decorated}.
     */
    public static final TypedKey<PlacedFeature> PATCH_CACTUS_DECORATED = create("patch_cactus_decorated");

    /**
     * Key for {@code minecraft:patch_cactus_desert}.
     */
    public static final TypedKey<PlacedFeature> PATCH_CACTUS_DESERT = create("patch_cactus_desert");

    /**
     * Key for {@code minecraft:patch_crimson_roots}.
     */
    public static final TypedKey<PlacedFeature> PATCH_CRIMSON_ROOTS = create("patch_crimson_roots");

    /**
     * Key for {@code minecraft:patch_dead_bush}.
     */
    public static final TypedKey<PlacedFeature> PATCH_DEAD_BUSH = create("patch_dead_bush");

    /**
     * Key for {@code minecraft:patch_dead_bush_2}.
     */
    public static final TypedKey<PlacedFeature> PATCH_DEAD_BUSH_2 = create("patch_dead_bush_2");

    /**
     * Key for {@code minecraft:patch_dead_bush_badlands}.
     */
    public static final TypedKey<PlacedFeature> PATCH_DEAD_BUSH_BADLANDS = create("patch_dead_bush_badlands");

    /**
     * Key for {@code minecraft:patch_dry_grass_badlands}.
     */
    public static final TypedKey<PlacedFeature> PATCH_DRY_GRASS_BADLANDS = create("patch_dry_grass_badlands");

    /**
     * Key for {@code minecraft:patch_dry_grass_desert}.
     */
    public static final TypedKey<PlacedFeature> PATCH_DRY_GRASS_DESERT = create("patch_dry_grass_desert");

    /**
     * Key for {@code minecraft:patch_fire}.
     */
    public static final TypedKey<PlacedFeature> PATCH_FIRE = create("patch_fire");

    /**
     * Key for {@code minecraft:patch_firefly_bush_near_water}.
     */
    public static final TypedKey<PlacedFeature> PATCH_FIREFLY_BUSH_NEAR_WATER = create("patch_firefly_bush_near_water");

    /**
     * Key for {@code minecraft:patch_firefly_bush_near_water_swamp}.
     */
    public static final TypedKey<PlacedFeature> PATCH_FIREFLY_BUSH_NEAR_WATER_SWAMP = create("patch_firefly_bush_near_water_swamp");

    /**
     * Key for {@code minecraft:patch_firefly_bush_swamp}.
     */
    public static final TypedKey<PlacedFeature> PATCH_FIREFLY_BUSH_SWAMP = create("patch_firefly_bush_swamp");

    /**
     * Key for {@code minecraft:patch_grass_badlands}.
     */
    public static final TypedKey<PlacedFeature> PATCH_GRASS_BADLANDS = create("patch_grass_badlands");

    /**
     * Key for {@code minecraft:patch_grass_forest}.
     */
    public static final TypedKey<PlacedFeature> PATCH_GRASS_FOREST = create("patch_grass_forest");

    /**
     * Key for {@code minecraft:patch_grass_jungle}.
     */
    public static final TypedKey<PlacedFeature> PATCH_GRASS_JUNGLE = create("patch_grass_jungle");

    /**
     * Key for {@code minecraft:patch_grass_meadow}.
     */
    public static final TypedKey<PlacedFeature> PATCH_GRASS_MEADOW = create("patch_grass_meadow");

    /**
     * Key for {@code minecraft:patch_grass_normal}.
     */
    public static final TypedKey<PlacedFeature> PATCH_GRASS_NORMAL = create("patch_grass_normal");

    /**
     * Key for {@code minecraft:patch_grass_plain}.
     */
    public static final TypedKey<PlacedFeature> PATCH_GRASS_PLAIN = create("patch_grass_plain");

    /**
     * Key for {@code minecraft:patch_grass_savanna}.
     */
    public static final TypedKey<PlacedFeature> PATCH_GRASS_SAVANNA = create("patch_grass_savanna");

    /**
     * Key for {@code minecraft:patch_grass_taiga}.
     */
    public static final TypedKey<PlacedFeature> PATCH_GRASS_TAIGA = create("patch_grass_taiga");

    /**
     * Key for {@code minecraft:patch_grass_taiga_2}.
     */
    public static final TypedKey<PlacedFeature> PATCH_GRASS_TAIGA_2 = create("patch_grass_taiga_2");

    /**
     * Key for {@code minecraft:patch_large_fern}.
     */
    public static final TypedKey<PlacedFeature> PATCH_LARGE_FERN = create("patch_large_fern");

    /**
     * Key for {@code minecraft:patch_leaf_litter}.
     */
    public static final TypedKey<PlacedFeature> PATCH_LEAF_LITTER = create("patch_leaf_litter");

    /**
     * Key for {@code minecraft:patch_melon}.
     */
    public static final TypedKey<PlacedFeature> PATCH_MELON = create("patch_melon");

    /**
     * Key for {@code minecraft:patch_melon_sparse}.
     */
    public static final TypedKey<PlacedFeature> PATCH_MELON_SPARSE = create("patch_melon_sparse");

    /**
     * Key for {@code minecraft:patch_pumpkin}.
     */
    public static final TypedKey<PlacedFeature> PATCH_PUMPKIN = create("patch_pumpkin");

    /**
     * Key for {@code minecraft:patch_red_shrub}.
     */
    public static final TypedKey<PlacedFeature> PATCH_RED_SHRUB = create("patch_red_shrub");

    /**
     * Key for {@code minecraft:patch_soul_fire}.
     */
    public static final TypedKey<PlacedFeature> PATCH_SOUL_FIRE = create("patch_soul_fire");

    /**
     * Key for {@code minecraft:patch_sugar_cane}.
     */
    public static final TypedKey<PlacedFeature> PATCH_SUGAR_CANE = create("patch_sugar_cane");

    /**
     * Key for {@code minecraft:patch_sugar_cane_badlands}.
     */
    public static final TypedKey<PlacedFeature> PATCH_SUGAR_CANE_BADLANDS = create("patch_sugar_cane_badlands");

    /**
     * Key for {@code minecraft:patch_sugar_cane_desert}.
     */
    public static final TypedKey<PlacedFeature> PATCH_SUGAR_CANE_DESERT = create("patch_sugar_cane_desert");

    /**
     * Key for {@code minecraft:patch_sugar_cane_swamp}.
     */
    public static final TypedKey<PlacedFeature> PATCH_SUGAR_CANE_SWAMP = create("patch_sugar_cane_swamp");

    /**
     * Key for {@code minecraft:patch_sunflower}.
     */
    public static final TypedKey<PlacedFeature> PATCH_SUNFLOWER = create("patch_sunflower");

    /**
     * Key for {@code minecraft:patch_taiga_grass}.
     */
    public static final TypedKey<PlacedFeature> PATCH_TAIGA_GRASS = create("patch_taiga_grass");

    /**
     * Key for {@code minecraft:patch_tall_grass}.
     */
    public static final TypedKey<PlacedFeature> PATCH_TALL_GRASS = create("patch_tall_grass");

    /**
     * Key for {@code minecraft:patch_tall_grass_2}.
     */
    public static final TypedKey<PlacedFeature> PATCH_TALL_GRASS_2 = create("patch_tall_grass_2");

    /**
     * Key for {@code minecraft:patch_waterlily}.
     */
    public static final TypedKey<PlacedFeature> PATCH_WATERLILY = create("patch_waterlily");

    /**
     * Key for {@code minecraft:pile_hay}.
     */
    public static final TypedKey<PlacedFeature> PILE_HAY = create("pile_hay");

    /**
     * Key for {@code minecraft:pile_ice}.
     */
    public static final TypedKey<PlacedFeature> PILE_ICE = create("pile_ice");

    /**
     * Key for {@code minecraft:pile_melon}.
     */
    public static final TypedKey<PlacedFeature> PILE_MELON = create("pile_melon");

    /**
     * Key for {@code minecraft:pile_pumpkin}.
     */
    public static final TypedKey<PlacedFeature> PILE_PUMPKIN = create("pile_pumpkin");

    /**
     * Key for {@code minecraft:pile_snow}.
     */
    public static final TypedKey<PlacedFeature> PILE_SNOW = create("pile_snow");

    /**
     * Key for {@code minecraft:pine}.
     */
    public static final TypedKey<PlacedFeature> PINE = create("pine");

    /**
     * Key for {@code minecraft:pine_checked}.
     */
    public static final TypedKey<PlacedFeature> PINE_CHECKED = create("pine_checked");

    /**
     * Key for {@code minecraft:pine_on_snow}.
     */
    public static final TypedKey<PlacedFeature> PINE_ON_SNOW = create("pine_on_snow");

    /**
     * Key for {@code minecraft:pointed_dripstone}.
     */
    public static final TypedKey<PlacedFeature> POINTED_DRIPSTONE = create("pointed_dripstone");

    /**
     * Key for {@code minecraft:red_mushroom_nether}.
     */
    public static final TypedKey<PlacedFeature> RED_MUSHROOM_NETHER = create("red_mushroom_nether");

    /**
     * Key for {@code minecraft:red_mushroom_normal}.
     */
    public static final TypedKey<PlacedFeature> RED_MUSHROOM_NORMAL = create("red_mushroom_normal");

    /**
     * Key for {@code minecraft:red_mushroom_old_growth}.
     */
    public static final TypedKey<PlacedFeature> RED_MUSHROOM_OLD_GROWTH = create("red_mushroom_old_growth");

    /**
     * Key for {@code minecraft:red_mushroom_swamp}.
     */
    public static final TypedKey<PlacedFeature> RED_MUSHROOM_SWAMP = create("red_mushroom_swamp");

    /**
     * Key for {@code minecraft:red_mushroom_taiga}.
     */
    public static final TypedKey<PlacedFeature> RED_MUSHROOM_TAIGA = create("red_mushroom_taiga");

    /**
     * Key for {@code minecraft:red_poplar}.
     */
    public static final TypedKey<PlacedFeature> RED_POPLAR = create("red_poplar");

    /**
     * Key for {@code minecraft:red_poplar_leaf_litter}.
     */
    public static final TypedKey<PlacedFeature> RED_POPLAR_LEAF_LITTER = create("red_poplar_leaf_litter");

    /**
     * Key for {@code minecraft:rooted_azalea_tree}.
     */
    public static final TypedKey<PlacedFeature> ROOTED_AZALEA_TREE = create("rooted_azalea_tree");

    /**
     * Key for {@code minecraft:rooted_sulfur_spring}.
     */
    public static final TypedKey<PlacedFeature> ROOTED_SULFUR_SPRING = create("rooted_sulfur_spring");

    /**
     * Key for {@code minecraft:sculk_patch_ancient_city}.
     */
    public static final TypedKey<PlacedFeature> SCULK_PATCH_ANCIENT_CITY = create("sculk_patch_ancient_city");

    /**
     * Key for {@code minecraft:sculk_patch_deep_dark}.
     */
    public static final TypedKey<PlacedFeature> SCULK_PATCH_DEEP_DARK = create("sculk_patch_deep_dark");

    /**
     * Key for {@code minecraft:sculk_vein}.
     */
    public static final TypedKey<PlacedFeature> SCULK_VEIN = create("sculk_vein");

    /**
     * Key for {@code minecraft:sea_pickle}.
     */
    public static final TypedKey<PlacedFeature> SEA_PICKLE = create("sea_pickle");

    /**
     * Key for {@code minecraft:seagrass_cold}.
     */
    public static final TypedKey<PlacedFeature> SEAGRASS_COLD = create("seagrass_cold");

    /**
     * Key for {@code minecraft:seagrass_deep}.
     */
    public static final TypedKey<PlacedFeature> SEAGRASS_DEEP = create("seagrass_deep");

    /**
     * Key for {@code minecraft:seagrass_deep_cold}.
     */
    public static final TypedKey<PlacedFeature> SEAGRASS_DEEP_COLD = create("seagrass_deep_cold");

    /**
     * Key for {@code minecraft:seagrass_deep_warm}.
     */
    public static final TypedKey<PlacedFeature> SEAGRASS_DEEP_WARM = create("seagrass_deep_warm");

    /**
     * Key for {@code minecraft:seagrass_normal}.
     */
    public static final TypedKey<PlacedFeature> SEAGRASS_NORMAL = create("seagrass_normal");

    /**
     * Key for {@code minecraft:seagrass_river}.
     */
    public static final TypedKey<PlacedFeature> SEAGRASS_RIVER = create("seagrass_river");

    /**
     * Key for {@code minecraft:seagrass_swamp}.
     */
    public static final TypedKey<PlacedFeature> SEAGRASS_SWAMP = create("seagrass_swamp");

    /**
     * Key for {@code minecraft:seagrass_warm}.
     */
    public static final TypedKey<PlacedFeature> SEAGRASS_WARM = create("seagrass_warm");

    /**
     * Key for {@code minecraft:small_basalt_columns}.
     */
    public static final TypedKey<PlacedFeature> SMALL_BASALT_COLUMNS = create("small_basalt_columns");

    /**
     * Key for {@code minecraft:snow_layers}.
     */
    public static final TypedKey<PlacedFeature> SNOW_LAYERS = create("snow_layers");

    /**
     * Key for {@code minecraft:spore_blossom}.
     */
    public static final TypedKey<PlacedFeature> SPORE_BLOSSOM = create("spore_blossom");

    /**
     * Key for {@code minecraft:spring_closed}.
     */
    public static final TypedKey<PlacedFeature> SPRING_CLOSED = create("spring_closed");

    /**
     * Key for {@code minecraft:spring_closed_double}.
     */
    public static final TypedKey<PlacedFeature> SPRING_CLOSED_DOUBLE = create("spring_closed_double");

    /**
     * Key for {@code minecraft:spring_delta}.
     */
    public static final TypedKey<PlacedFeature> SPRING_DELTA = create("spring_delta");

    /**
     * Key for {@code minecraft:spring_lava}.
     */
    public static final TypedKey<PlacedFeature> SPRING_LAVA = create("spring_lava");

    /**
     * Key for {@code minecraft:spring_lava_frozen}.
     */
    public static final TypedKey<PlacedFeature> SPRING_LAVA_FROZEN = create("spring_lava_frozen");

    /**
     * Key for {@code minecraft:spring_open}.
     */
    public static final TypedKey<PlacedFeature> SPRING_OPEN = create("spring_open");

    /**
     * Key for {@code minecraft:spring_water}.
     */
    public static final TypedKey<PlacedFeature> SPRING_WATER = create("spring_water");

    /**
     * Key for {@code minecraft:spruce}.
     */
    public static final TypedKey<PlacedFeature> SPRUCE = create("spruce");

    /**
     * Key for {@code minecraft:spruce_checked}.
     */
    public static final TypedKey<PlacedFeature> SPRUCE_CHECKED = create("spruce_checked");

    /**
     * Key for {@code minecraft:spruce_on_snow}.
     */
    public static final TypedKey<PlacedFeature> SPRUCE_ON_SNOW = create("spruce_on_snow");

    /**
     * Key for {@code minecraft:sulfur_pool}.
     */
    public static final TypedKey<PlacedFeature> SULFUR_POOL = create("sulfur_pool");

    /**
     * Key for {@code minecraft:sulfur_spike}.
     */
    public static final TypedKey<PlacedFeature> SULFUR_SPIKE = create("sulfur_spike");

    /**
     * Key for {@code minecraft:sulfur_spike_cluster}.
     */
    public static final TypedKey<PlacedFeature> SULFUR_SPIKE_CLUSTER = create("sulfur_spike_cluster");

    /**
     * Key for {@code minecraft:super_birch_bees}.
     */
    public static final TypedKey<PlacedFeature> SUPER_BIRCH_BEES = create("super_birch_bees");

    /**
     * Key for {@code minecraft:super_birch_bees_0002}.
     */
    public static final TypedKey<PlacedFeature> SUPER_BIRCH_BEES_0002 = create("super_birch_bees_0002");

    /**
     * Key for {@code minecraft:tall_mangrove_checked}.
     */
    public static final TypedKey<PlacedFeature> TALL_MANGROVE_CHECKED = create("tall_mangrove_checked");

    /**
     * Key for {@code minecraft:trees_badlands}.
     */
    public static final TypedKey<PlacedFeature> TREES_BADLANDS = create("trees_badlands");

    /**
     * Key for {@code minecraft:trees_birch}.
     */
    public static final TypedKey<PlacedFeature> TREES_BIRCH = create("trees_birch");

    /**
     * Key for {@code minecraft:trees_birch_and_oak_leaf_litter}.
     */
    public static final TypedKey<PlacedFeature> TREES_BIRCH_AND_OAK_LEAF_LITTER = create("trees_birch_and_oak_leaf_litter");

    /**
     * Key for {@code minecraft:trees_cherry}.
     */
    public static final TypedKey<PlacedFeature> TREES_CHERRY = create("trees_cherry");

    /**
     * Key for {@code minecraft:trees_dappled_forest}.
     */
    public static final TypedKey<PlacedFeature> TREES_DAPPLED_FOREST = create("trees_dappled_forest");

    /**
     * Key for {@code minecraft:trees_flower_forest}.
     */
    public static final TypedKey<PlacedFeature> TREES_FLOWER_FOREST = create("trees_flower_forest");

    /**
     * Key for {@code minecraft:trees_grove}.
     */
    public static final TypedKey<PlacedFeature> TREES_GROVE = create("trees_grove");

    /**
     * Key for {@code minecraft:trees_jungle}.
     */
    public static final TypedKey<PlacedFeature> TREES_JUNGLE = create("trees_jungle");

    /**
     * Key for {@code minecraft:trees_mangrove}.
     */
    public static final TypedKey<PlacedFeature> TREES_MANGROVE = create("trees_mangrove");

    /**
     * Key for {@code minecraft:trees_meadow}.
     */
    public static final TypedKey<PlacedFeature> TREES_MEADOW = create("trees_meadow");

    /**
     * Key for {@code minecraft:trees_old_growth_pine_taiga}.
     */
    public static final TypedKey<PlacedFeature> TREES_OLD_GROWTH_PINE_TAIGA = create("trees_old_growth_pine_taiga");

    /**
     * Key for {@code minecraft:trees_old_growth_spruce_taiga}.
     */
    public static final TypedKey<PlacedFeature> TREES_OLD_GROWTH_SPRUCE_TAIGA = create("trees_old_growth_spruce_taiga");

    /**
     * Key for {@code minecraft:trees_plains}.
     */
    public static final TypedKey<PlacedFeature> TREES_PLAINS = create("trees_plains");

    /**
     * Key for {@code minecraft:trees_savanna}.
     */
    public static final TypedKey<PlacedFeature> TREES_SAVANNA = create("trees_savanna");

    /**
     * Key for {@code minecraft:trees_snowy}.
     */
    public static final TypedKey<PlacedFeature> TREES_SNOWY = create("trees_snowy");

    /**
     * Key for {@code minecraft:trees_sparse_jungle}.
     */
    public static final TypedKey<PlacedFeature> TREES_SPARSE_JUNGLE = create("trees_sparse_jungle");

    /**
     * Key for {@code minecraft:trees_swamp}.
     */
    public static final TypedKey<PlacedFeature> TREES_SWAMP = create("trees_swamp");

    /**
     * Key for {@code minecraft:trees_taiga}.
     */
    public static final TypedKey<PlacedFeature> TREES_TAIGA = create("trees_taiga");

    /**
     * Key for {@code minecraft:trees_water}.
     */
    public static final TypedKey<PlacedFeature> TREES_WATER = create("trees_water");

    /**
     * Key for {@code minecraft:trees_windswept_forest}.
     */
    public static final TypedKey<PlacedFeature> TREES_WINDSWEPT_FOREST = create("trees_windswept_forest");

    /**
     * Key for {@code minecraft:trees_windswept_hills}.
     */
    public static final TypedKey<PlacedFeature> TREES_WINDSWEPT_HILLS = create("trees_windswept_hills");

    /**
     * Key for {@code minecraft:trees_windswept_savanna}.
     */
    public static final TypedKey<PlacedFeature> TREES_WINDSWEPT_SAVANNA = create("trees_windswept_savanna");

    /**
     * Key for {@code minecraft:twisting_vines}.
     */
    public static final TypedKey<PlacedFeature> TWISTING_VINES = create("twisting_vines");

    /**
     * Key for {@code minecraft:underwater_magma}.
     */
    public static final TypedKey<PlacedFeature> UNDERWATER_MAGMA = create("underwater_magma");

    /**
     * Key for {@code minecraft:vines}.
     */
    public static final TypedKey<PlacedFeature> VINES = create("vines");

    /**
     * Key for {@code minecraft:void_start_platform}.
     */
    public static final TypedKey<PlacedFeature> VOID_START_PLATFORM = create("void_start_platform");

    /**
     * Key for {@code minecraft:warm_ocean_vegetation}.
     */
    public static final TypedKey<PlacedFeature> WARM_OCEAN_VEGETATION = create("warm_ocean_vegetation");

    /**
     * Key for {@code minecraft:warped_forest_vegetation}.
     */
    public static final TypedKey<PlacedFeature> WARPED_FOREST_VEGETATION = create("warped_forest_vegetation");

    /**
     * Key for {@code minecraft:warped_fungi}.
     */
    public static final TypedKey<PlacedFeature> WARPED_FUNGI = create("warped_fungi");

    /**
     * Key for {@code minecraft:weeping_vines}.
     */
    public static final TypedKey<PlacedFeature> WEEPING_VINES = create("weeping_vines");

    /**
     * Key for {@code minecraft:wildflowers_birch_forest}.
     */
    public static final TypedKey<PlacedFeature> WILDFLOWERS_BIRCH_FOREST = create("wildflowers_birch_forest");

    /**
     * Key for {@code minecraft:wildflowers_meadow}.
     */
    public static final TypedKey<PlacedFeature> WILDFLOWERS_MEADOW = create("wildflowers_meadow");

    /**
     * Key for {@code minecraft:yellow_poplar}.
     */
    public static final TypedKey<PlacedFeature> YELLOW_POPLAR = create("yellow_poplar");

    /**
     * Key for {@code minecraft:yellow_poplar_leaf_litter}.
     */
    public static final TypedKey<PlacedFeature> YELLOW_POPLAR_LEAF_LITTER = create("yellow_poplar_leaf_litter");

    private static final List<TypedKey<PlacedFeature>> VALUES = List.of(
        ACACIA,
        ACACIA_CHECKED,
        AMETHYST_GEODE,
        BAMBOO,
        BAMBOO_IN_STRUCTURE,
        BAMBOO_LIGHT,
        BAMBOO_VEGETATION,
        BASALT_BLOBS,
        BASALT_PILLAR,
        BIRCH_BEES_0002,
        BIRCH_BEES_0002_LEAF_LITTER,
        BIRCH_BEES_002,
        BIRCH_CHECKED,
        BIRCH_LEAF_LITTER,
        BIRCH_TALL,
        BLACKSTONE_BLOBS,
        BLUE_ICE,
        BROWN_MUSHROOM_DAPPLED_FOREST,
        BROWN_MUSHROOM_NETHER,
        BROWN_MUSHROOM_NORMAL,
        BROWN_MUSHROOM_OLD_GROWTH,
        BROWN_MUSHROOM_SWAMP,
        BROWN_MUSHROOM_TAIGA,
        CAVE_VINES,
        CHERRY_BEES_005,
        CHERRY_CHECKED,
        CHORUS_PLANT,
        CLASSIC_VINES_CAVE_FEATURE,
        CRIMSON_FOREST_VEGETATION,
        CRIMSON_FUNGI,
        DARK_FOREST_VEGETATION,
        DARK_OAK_CHECKED,
        DARK_OAK_LEAF_LITTER,
        DELTA,
        DESERT_WELL,
        DISK_CLAY,
        DISK_GRASS,
        DISK_GRAVEL,
        DISK_SAND,
        DRIPSTONE_CLUSTER,
        END_GATEWAY_RETURN,
        END_ISLAND_DECORATED,
        END_PLATFORM,
        END_SPIKE,
        FALLEN_BIRCH_TREE,
        FALLEN_JUNGLE_TREE,
        FALLEN_OAK_TREE,
        FALLEN_POPLAR_TREE,
        FALLEN_SPRUCE_TREE,
        FALLEN_SUPER_BIRCH_TREE,
        FANCY_OAK_BEES,
        FANCY_OAK_BEES_0002_LEAF_LITTER,
        FANCY_OAK_BEES_002,
        FANCY_OAK_CHECKED,
        FANCY_OAK_LEAF_LITTER,
        FLOWER_CHERRY,
        FLOWER_DEFAULT,
        FLOWER_FLOWER_FOREST,
        FLOWER_FOREST_FLOWERS,
        FLOWER_MEADOW,
        FLOWER_PALE_GARDEN,
        FLOWER_PLAIN,
        FLOWER_PLAINS,
        FLOWER_SWAMP,
        FLOWER_WARM,
        FOREST_FLOWERS,
        FOREST_ROCK,
        FOSSIL_LOWER,
        FOSSIL_UPPER,
        FREEZE_TOP_LAYER,
        GLOW_LICHEN,
        GLOWSTONE,
        GLOWSTONE_EXTRA,
        GRASS_BONEMEAL,
        ICE_CAVE_ORE_ANDESITE_LOWER,
        ICE_CAVE_ORE_ANDESITE_UPPER,
        ICE_CAVE_ORE_COAL_LOWER,
        ICE_CAVE_ORE_COAL_UPPER,
        ICE_CAVE_ORE_COPPER,
        ICE_CAVE_ORE_DIAMOND,
        ICE_CAVE_ORE_DIAMOND_BURIED,
        ICE_CAVE_ORE_DIAMOND_LARGE,
        ICE_CAVE_ORE_DIAMOND_MEDIUM,
        ICE_CAVE_ORE_DIORITE_LOWER,
        ICE_CAVE_ORE_DIORITE_UPPER,
        ICE_CAVE_ORE_GOLD,
        ICE_CAVE_ORE_GOLD_LOWER,
        ICE_CAVE_ORE_GRAVEL,
        ICE_CAVE_ORE_IRON_MIDDLE,
        ICE_CAVE_ORE_IRON_SMALL,
        ICE_CAVE_ORE_IRON_UPPER,
        ICE_CAVE_ORE_LAPIS,
        ICE_CAVE_ORE_LAPIS_BURIED,
        ICE_CAVE_ORE_REDSTONE,
        ICE_CAVE_ORE_REDSTONE_LOWER,
        ICE_CREVASSE,
        ICE_CRYSTALS,
        ICE_PATCH,
        ICE_SPIKE,
        ICEBERG_BLUE,
        ICEBERG_PACKED,
        ICICLE_CLUSTER,
        JUNGLE_BUSH,
        JUNGLE_TREE,
        KELP_COLD,
        KELP_WARM,
        LAKE_LAVA_SURFACE,
        LAKE_LAVA_UNDERGROUND,
        LARGE_BASALT_COLUMNS,
        LARGE_DRIPSTONE,
        LARGE_ICICLE,
        LUSH_CAVES_CEILING_VEGETATION,
        LUSH_CAVES_CLAY,
        LUSH_CAVES_VEGETATION,
        MANGROVE_CHECKED,
        MEGA_JUNGLE_TREE_CHECKED,
        MEGA_PINE_CHECKED,
        MEGA_SPRUCE_CHECKED,
        MONSTER_ROOM,
        MONSTER_ROOM_DEEP,
        MUSHROOM_ISLAND_VEGETATION,
        NETHER_SPROUTS,
        OAK,
        OAK_BEES_0002_LEAF_LITTER,
        OAK_BEES_002,
        OAK_CHECKED,
        OAK_LEAF_LITTER,
        ORANGE_POPLAR,
        ORANGE_POPLAR_LEAF_LITTER,
        ORE_ANCIENT_DEBRIS_LARGE,
        ORE_ANDESITE_LOWER,
        ORE_ANDESITE_UPPER,
        ORE_BLACKSTONE,
        ORE_CLAY,
        ORE_COAL_LOWER,
        ORE_COAL_UPPER,
        ORE_COPPER,
        ORE_COPPER_LARGE,
        ORE_DEBRIS_SMALL,
        ORE_DIAMOND,
        ORE_DIAMOND_BURIED,
        ORE_DIAMOND_LARGE,
        ORE_DIAMOND_MEDIUM,
        ORE_DIORITE_LOWER,
        ORE_DIORITE_UPPER,
        ORE_DIRT,
        ORE_EMERALD,
        ORE_GOLD,
        ORE_GOLD_DELTAS,
        ORE_GOLD_EXTRA,
        ORE_GOLD_LOWER,
        ORE_GOLD_NETHER,
        ORE_GRANITE_LOWER,
        ORE_GRANITE_UPPER,
        ORE_GRAVEL,
        ORE_GRAVEL_NETHER,
        ORE_INFESTED,
        ORE_IRON_MIDDLE,
        ORE_IRON_SMALL,
        ORE_IRON_UPPER,
        ORE_LAPIS,
        ORE_LAPIS_BURIED,
        ORE_MAGMA,
        ORE_QUARTZ_DELTAS,
        ORE_QUARTZ_NETHER,
        ORE_REDSTONE,
        ORE_REDSTONE_LOWER,
        ORE_SOUL_SAND,
        ORE_TUFF,
        PALE_GARDEN_FLOWERS,
        PALE_GARDEN_VEGETATION,
        PALE_MOSS_PATCH,
        PALE_OAK_CHECKED,
        PALE_OAK_CREAKING_CHECKED,
        PATCH_BERRY_BUSH,
        PATCH_BERRY_COMMON,
        PATCH_BERRY_RARE,
        PATCH_BUSH,
        PATCH_CACTUS,
        PATCH_CACTUS_DECORATED,
        PATCH_CACTUS_DESERT,
        PATCH_CRIMSON_ROOTS,
        PATCH_DEAD_BUSH,
        PATCH_DEAD_BUSH_2,
        PATCH_DEAD_BUSH_BADLANDS,
        PATCH_DRY_GRASS_BADLANDS,
        PATCH_DRY_GRASS_DESERT,
        PATCH_FIRE,
        PATCH_FIREFLY_BUSH_NEAR_WATER,
        PATCH_FIREFLY_BUSH_NEAR_WATER_SWAMP,
        PATCH_FIREFLY_BUSH_SWAMP,
        PATCH_GRASS_BADLANDS,
        PATCH_GRASS_FOREST,
        PATCH_GRASS_JUNGLE,
        PATCH_GRASS_MEADOW,
        PATCH_GRASS_NORMAL,
        PATCH_GRASS_PLAIN,
        PATCH_GRASS_SAVANNA,
        PATCH_GRASS_TAIGA,
        PATCH_GRASS_TAIGA_2,
        PATCH_LARGE_FERN,
        PATCH_LEAF_LITTER,
        PATCH_MELON,
        PATCH_MELON_SPARSE,
        PATCH_PUMPKIN,
        PATCH_RED_SHRUB,
        PATCH_SOUL_FIRE,
        PATCH_SUGAR_CANE,
        PATCH_SUGAR_CANE_BADLANDS,
        PATCH_SUGAR_CANE_DESERT,
        PATCH_SUGAR_CANE_SWAMP,
        PATCH_SUNFLOWER,
        PATCH_TAIGA_GRASS,
        PATCH_TALL_GRASS,
        PATCH_TALL_GRASS_2,
        PATCH_WATERLILY,
        PILE_HAY,
        PILE_ICE,
        PILE_MELON,
        PILE_PUMPKIN,
        PILE_SNOW,
        PINE,
        PINE_CHECKED,
        PINE_ON_SNOW,
        POINTED_DRIPSTONE,
        RED_MUSHROOM_NETHER,
        RED_MUSHROOM_NORMAL,
        RED_MUSHROOM_OLD_GROWTH,
        RED_MUSHROOM_SWAMP,
        RED_MUSHROOM_TAIGA,
        RED_POPLAR,
        RED_POPLAR_LEAF_LITTER,
        ROOTED_AZALEA_TREE,
        ROOTED_SULFUR_SPRING,
        SCULK_PATCH_ANCIENT_CITY,
        SCULK_PATCH_DEEP_DARK,
        SCULK_VEIN,
        SEA_PICKLE,
        SEAGRASS_COLD,
        SEAGRASS_DEEP,
        SEAGRASS_DEEP_COLD,
        SEAGRASS_DEEP_WARM,
        SEAGRASS_NORMAL,
        SEAGRASS_RIVER,
        SEAGRASS_SWAMP,
        SEAGRASS_WARM,
        SMALL_BASALT_COLUMNS,
        SNOW_LAYERS,
        SPORE_BLOSSOM,
        SPRING_CLOSED,
        SPRING_CLOSED_DOUBLE,
        SPRING_DELTA,
        SPRING_LAVA,
        SPRING_LAVA_FROZEN,
        SPRING_OPEN,
        SPRING_WATER,
        SPRUCE,
        SPRUCE_CHECKED,
        SPRUCE_ON_SNOW,
        SULFUR_POOL,
        SULFUR_SPIKE,
        SULFUR_SPIKE_CLUSTER,
        SUPER_BIRCH_BEES,
        SUPER_BIRCH_BEES_0002,
        TALL_MANGROVE_CHECKED,
        TREES_BADLANDS,
        TREES_BIRCH,
        TREES_BIRCH_AND_OAK_LEAF_LITTER,
        TREES_CHERRY,
        TREES_DAPPLED_FOREST,
        TREES_FLOWER_FOREST,
        TREES_GROVE,
        TREES_JUNGLE,
        TREES_MANGROVE,
        TREES_MEADOW,
        TREES_OLD_GROWTH_PINE_TAIGA,
        TREES_OLD_GROWTH_SPRUCE_TAIGA,
        TREES_PLAINS,
        TREES_SAVANNA,
        TREES_SNOWY,
        TREES_SPARSE_JUNGLE,
        TREES_SWAMP,
        TREES_TAIGA,
        TREES_WATER,
        TREES_WINDSWEPT_FOREST,
        TREES_WINDSWEPT_HILLS,
        TREES_WINDSWEPT_SAVANNA,
        TWISTING_VINES,
        UNDERWATER_MAGMA,
        VINES,
        VOID_START_PLATFORM,
        WARM_OCEAN_VEGETATION,
        WARPED_FOREST_VEGETATION,
        WARPED_FUNGI,
        WEEPING_VINES,
        WILDFLOWERS_BIRCH_FOREST,
        WILDFLOWERS_MEADOW,
        YELLOW_POPLAR,
        YELLOW_POPLAR_LEAF_LITTER
    );

    private PlacedFeatureKeys() {
        throw new UnsupportedOperationException("PlacedFeatureKeys cannot be instantiated.");
    }

    private static TypedKey<PlacedFeature> create(@KeyPattern final String value) {
        return TypedKey.withRegistry(ServerRegistryKey.PLACED_FEATURE, value);
    }

    /**
     * Returns a stream containing all keys declared by this class.
     *
     * @return a stream of registry keys
     */
    public static Stream<TypedKey<PlacedFeature>> values() {
        return VALUES.stream();
    }
}
