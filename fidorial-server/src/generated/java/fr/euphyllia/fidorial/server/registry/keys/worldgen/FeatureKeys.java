package fr.euphyllia.fidorial.server.registry.keys.worldgen;

import fr.euphyllia.fidorial.server.registry.ServerRegistryKey;
import fr.euphyllia.fidorial.server.world.generation.feature.Feature;
import fr.fidorial.annotation.MinecraftData;
import fr.fidorial.registry.TypedKey;
import java.util.List;
import java.util.stream.Stream;
import net.kyori.adventure.key.KeyPattern;

/**
 * Typed keys for entries in the {@code minecraft:worldgen/feature} registry.
 */
@MinecraftData
public final class FeatureKeys {
    /**
     * Key for {@code minecraft:acacia}.
     */
    public static final TypedKey<Feature> ACACIA = create("acacia");

    /**
     * Key for {@code minecraft:amethyst_geode}.
     */
    public static final TypedKey<Feature> AMETHYST_GEODE = create("amethyst_geode");

    /**
     * Key for {@code minecraft:azalea_tree}.
     */
    public static final TypedKey<Feature> AZALEA_TREE = create("azalea_tree");

    /**
     * Key for {@code minecraft:bamboo_no_podzol}.
     */
    public static final TypedKey<Feature> BAMBOO_NO_PODZOL = create("bamboo_no_podzol");

    /**
     * Key for {@code minecraft:bamboo_some_podzol}.
     */
    public static final TypedKey<Feature> BAMBOO_SOME_PODZOL = create("bamboo_some_podzol");

    /**
     * Key for {@code minecraft:bamboo_vegetation}.
     */
    public static final TypedKey<Feature> BAMBOO_VEGETATION = create("bamboo_vegetation");

    /**
     * Key for {@code minecraft:basalt_blobs}.
     */
    public static final TypedKey<Feature> BASALT_BLOBS = create("basalt_blobs");

    /**
     * Key for {@code minecraft:basalt_pillar}.
     */
    public static final TypedKey<Feature> BASALT_PILLAR = create("basalt_pillar");

    /**
     * Key for {@code minecraft:berry_bush}.
     */
    public static final TypedKey<Feature> BERRY_BUSH = create("berry_bush");

    /**
     * Key for {@code minecraft:birch}.
     */
    public static final TypedKey<Feature> BIRCH = create("birch");

    /**
     * Key for {@code minecraft:birch_bees_0002}.
     */
    public static final TypedKey<Feature> BIRCH_BEES_0002 = create("birch_bees_0002");

    /**
     * Key for {@code minecraft:birch_bees_0002_leaf_litter}.
     */
    public static final TypedKey<Feature> BIRCH_BEES_0002_LEAF_LITTER = create("birch_bees_0002_leaf_litter");

    /**
     * Key for {@code minecraft:birch_bees_002}.
     */
    public static final TypedKey<Feature> BIRCH_BEES_002 = create("birch_bees_002");

    /**
     * Key for {@code minecraft:birch_bees_005}.
     */
    public static final TypedKey<Feature> BIRCH_BEES_005 = create("birch_bees_005");

    /**
     * Key for {@code minecraft:birch_leaf_litter}.
     */
    public static final TypedKey<Feature> BIRCH_LEAF_LITTER = create("birch_leaf_litter");

    /**
     * Key for {@code minecraft:birch_tall}.
     */
    public static final TypedKey<Feature> BIRCH_TALL = create("birch_tall");

    /**
     * Key for {@code minecraft:blackstone_blobs}.
     */
    public static final TypedKey<Feature> BLACKSTONE_BLOBS = create("blackstone_blobs");

    /**
     * Key for {@code minecraft:blue_ice}.
     */
    public static final TypedKey<Feature> BLUE_ICE = create("blue_ice");

    /**
     * Key for {@code minecraft:bonus_chest}.
     */
    public static final TypedKey<Feature> BONUS_CHEST = create("bonus_chest");

    /**
     * Key for {@code minecraft:brown_mushroom}.
     */
    public static final TypedKey<Feature> BROWN_MUSHROOM = create("brown_mushroom");

    /**
     * Key for {@code minecraft:bush}.
     */
    public static final TypedKey<Feature> BUSH = create("bush");

    /**
     * Key for {@code minecraft:cactus}.
     */
    public static final TypedKey<Feature> CACTUS = create("cactus");

    /**
     * Key for {@code minecraft:cave_vine}.
     */
    public static final TypedKey<Feature> CAVE_VINE = create("cave_vine");

    /**
     * Key for {@code minecraft:cave_vine_in_moss}.
     */
    public static final TypedKey<Feature> CAVE_VINE_IN_MOSS = create("cave_vine_in_moss");

    /**
     * Key for {@code minecraft:cherry}.
     */
    public static final TypedKey<Feature> CHERRY = create("cherry");

    /**
     * Key for {@code minecraft:cherry_bees_005}.
     */
    public static final TypedKey<Feature> CHERRY_BEES_005 = create("cherry_bees_005");

    /**
     * Key for {@code minecraft:chorus_plant}.
     */
    public static final TypedKey<Feature> CHORUS_PLANT = create("chorus_plant");

    /**
     * Key for {@code minecraft:clay_pool_with_dripleaves}.
     */
    public static final TypedKey<Feature> CLAY_POOL_WITH_DRIPLEAVES = create("clay_pool_with_dripleaves");

    /**
     * Key for {@code minecraft:clay_with_dripleaves}.
     */
    public static final TypedKey<Feature> CLAY_WITH_DRIPLEAVES = create("clay_with_dripleaves");

    /**
     * Key for {@code minecraft:coral/block_decoration}.
     */
    public static final TypedKey<Feature> CORAL_BLOCK_DECORATION = create("coral/block_decoration");

    /**
     * Key for {@code minecraft:coral/brain_block}.
     */
    public static final TypedKey<Feature> CORAL_BRAIN_BLOCK = create("coral/brain_block");

    /**
     * Key for {@code minecraft:coral/bubble_block}.
     */
    public static final TypedKey<Feature> CORAL_BUBBLE_BLOCK = create("coral/bubble_block");

    /**
     * Key for {@code minecraft:coral/fire_block}.
     */
    public static final TypedKey<Feature> CORAL_FIRE_BLOCK = create("coral/fire_block");

    /**
     * Key for {@code minecraft:coral/horn_block}.
     */
    public static final TypedKey<Feature> CORAL_HORN_BLOCK = create("coral/horn_block");

    /**
     * Key for {@code minecraft:coral/tube_block}.
     */
    public static final TypedKey<Feature> CORAL_TUBE_BLOCK = create("coral/tube_block");

    /**
     * Key for {@code minecraft:crimson_forest_vegetation}.
     */
    public static final TypedKey<Feature> CRIMSON_FOREST_VEGETATION = create("crimson_forest_vegetation");

    /**
     * Key for {@code minecraft:crimson_fungus}.
     */
    public static final TypedKey<Feature> CRIMSON_FUNGUS = create("crimson_fungus");

    /**
     * Key for {@code minecraft:crimson_fungus_planted}.
     */
    public static final TypedKey<Feature> CRIMSON_FUNGUS_PLANTED = create("crimson_fungus_planted");

    /**
     * Key for {@code minecraft:crimson_roots}.
     */
    public static final TypedKey<Feature> CRIMSON_ROOTS = create("crimson_roots");

    /**
     * Key for {@code minecraft:dark_forest_vegetation}.
     */
    public static final TypedKey<Feature> DARK_FOREST_VEGETATION = create("dark_forest_vegetation");

    /**
     * Key for {@code minecraft:dark_oak}.
     */
    public static final TypedKey<Feature> DARK_OAK = create("dark_oak");

    /**
     * Key for {@code minecraft:dark_oak_leaf_litter}.
     */
    public static final TypedKey<Feature> DARK_OAK_LEAF_LITTER = create("dark_oak_leaf_litter");

    /**
     * Key for {@code minecraft:dead_bush}.
     */
    public static final TypedKey<Feature> DEAD_BUSH = create("dead_bush");

    /**
     * Key for {@code minecraft:delta}.
     */
    public static final TypedKey<Feature> DELTA = create("delta");

    /**
     * Key for {@code minecraft:desert_well}.
     */
    public static final TypedKey<Feature> DESERT_WELL = create("desert_well");

    /**
     * Key for {@code minecraft:disk_clay}.
     */
    public static final TypedKey<Feature> DISK_CLAY = create("disk_clay");

    /**
     * Key for {@code minecraft:disk_grass}.
     */
    public static final TypedKey<Feature> DISK_GRASS = create("disk_grass");

    /**
     * Key for {@code minecraft:disk_gravel}.
     */
    public static final TypedKey<Feature> DISK_GRAVEL = create("disk_gravel");

    /**
     * Key for {@code minecraft:disk_sand}.
     */
    public static final TypedKey<Feature> DISK_SAND = create("disk_sand");

    /**
     * Key for {@code minecraft:dripleaf}.
     */
    public static final TypedKey<Feature> DRIPLEAF = create("dripleaf");

    /**
     * Key for {@code minecraft:dripstone_cluster}.
     */
    public static final TypedKey<Feature> DRIPSTONE_CLUSTER = create("dripstone_cluster");

    /**
     * Key for {@code minecraft:dry_grass}.
     */
    public static final TypedKey<Feature> DRY_GRASS = create("dry_grass");

    /**
     * Key for {@code minecraft:end_gateway_delayed}.
     */
    public static final TypedKey<Feature> END_GATEWAY_DELAYED = create("end_gateway_delayed");

    /**
     * Key for {@code minecraft:end_gateway_return}.
     */
    public static final TypedKey<Feature> END_GATEWAY_RETURN = create("end_gateway_return");

    /**
     * Key for {@code minecraft:end_island}.
     */
    public static final TypedKey<Feature> END_ISLAND = create("end_island");

    /**
     * Key for {@code minecraft:end_platform}.
     */
    public static final TypedKey<Feature> END_PLATFORM = create("end_platform");

    /**
     * Key for {@code minecraft:end_podium_active}.
     */
    public static final TypedKey<Feature> END_PODIUM_ACTIVE = create("end_podium_active");

    /**
     * Key for {@code minecraft:end_podium_inactive}.
     */
    public static final TypedKey<Feature> END_PODIUM_INACTIVE = create("end_podium_inactive");

    /**
     * Key for {@code minecraft:end_spike}.
     */
    public static final TypedKey<Feature> END_SPIKE = create("end_spike");

    /**
     * Key for {@code minecraft:fallen_birch_tree}.
     */
    public static final TypedKey<Feature> FALLEN_BIRCH_TREE = create("fallen_birch_tree");

    /**
     * Key for {@code minecraft:fallen_jungle_tree}.
     */
    public static final TypedKey<Feature> FALLEN_JUNGLE_TREE = create("fallen_jungle_tree");

    /**
     * Key for {@code minecraft:fallen_oak_tree}.
     */
    public static final TypedKey<Feature> FALLEN_OAK_TREE = create("fallen_oak_tree");

    /**
     * Key for {@code minecraft:fallen_poplar_tree}.
     */
    public static final TypedKey<Feature> FALLEN_POPLAR_TREE = create("fallen_poplar_tree");

    /**
     * Key for {@code minecraft:fallen_spruce_tree}.
     */
    public static final TypedKey<Feature> FALLEN_SPRUCE_TREE = create("fallen_spruce_tree");

    /**
     * Key for {@code minecraft:fallen_super_birch_tree}.
     */
    public static final TypedKey<Feature> FALLEN_SUPER_BIRCH_TREE = create("fallen_super_birch_tree");

    /**
     * Key for {@code minecraft:fancy_oak}.
     */
    public static final TypedKey<Feature> FANCY_OAK = create("fancy_oak");

    /**
     * Key for {@code minecraft:fancy_oak_bees}.
     */
    public static final TypedKey<Feature> FANCY_OAK_BEES = create("fancy_oak_bees");

    /**
     * Key for {@code minecraft:fancy_oak_bees_0002_leaf_litter}.
     */
    public static final TypedKey<Feature> FANCY_OAK_BEES_0002_LEAF_LITTER = create("fancy_oak_bees_0002_leaf_litter");

    /**
     * Key for {@code minecraft:fancy_oak_bees_002}.
     */
    public static final TypedKey<Feature> FANCY_OAK_BEES_002 = create("fancy_oak_bees_002");

    /**
     * Key for {@code minecraft:fancy_oak_bees_005}.
     */
    public static final TypedKey<Feature> FANCY_OAK_BEES_005 = create("fancy_oak_bees_005");

    /**
     * Key for {@code minecraft:fancy_oak_leaf_litter}.
     */
    public static final TypedKey<Feature> FANCY_OAK_LEAF_LITTER = create("fancy_oak_leaf_litter");

    /**
     * Key for {@code minecraft:firefly_bush}.
     */
    public static final TypedKey<Feature> FIREFLY_BUSH = create("firefly_bush");

    /**
     * Key for {@code minecraft:flower_cherry}.
     */
    public static final TypedKey<Feature> FLOWER_CHERRY = create("flower_cherry");

    /**
     * Key for {@code minecraft:flower_default}.
     */
    public static final TypedKey<Feature> FLOWER_DEFAULT = create("flower_default");

    /**
     * Key for {@code minecraft:flower_flower_forest}.
     */
    public static final TypedKey<Feature> FLOWER_FLOWER_FOREST = create("flower_flower_forest");

    /**
     * Key for {@code minecraft:flower_meadow}.
     */
    public static final TypedKey<Feature> FLOWER_MEADOW = create("flower_meadow");

    /**
     * Key for {@code minecraft:flower_pale_garden}.
     */
    public static final TypedKey<Feature> FLOWER_PALE_GARDEN = create("flower_pale_garden");

    /**
     * Key for {@code minecraft:flower_plain}.
     */
    public static final TypedKey<Feature> FLOWER_PLAIN = create("flower_plain");

    /**
     * Key for {@code minecraft:flower_swamp}.
     */
    public static final TypedKey<Feature> FLOWER_SWAMP = create("flower_swamp");

    /**
     * Key for {@code minecraft:forest_flowers}.
     */
    public static final TypedKey<Feature> FOREST_FLOWERS = create("forest_flowers");

    /**
     * Key for {@code minecraft:forest_rock}.
     */
    public static final TypedKey<Feature> FOREST_ROCK = create("forest_rock");

    /**
     * Key for {@code minecraft:fossil_coal}.
     */
    public static final TypedKey<Feature> FOSSIL_COAL = create("fossil_coal");

    /**
     * Key for {@code minecraft:fossil_diamonds}.
     */
    public static final TypedKey<Feature> FOSSIL_DIAMONDS = create("fossil_diamonds");

    /**
     * Key for {@code minecraft:freeze_top_layer}.
     */
    public static final TypedKey<Feature> FREEZE_TOP_LAYER = create("freeze_top_layer");

    /**
     * Key for {@code minecraft:glow_lichen}.
     */
    public static final TypedKey<Feature> GLOW_LICHEN = create("glow_lichen");

    /**
     * Key for {@code minecraft:glowstone_extra}.
     */
    public static final TypedKey<Feature> GLOWSTONE_EXTRA = create("glowstone_extra");

    /**
     * Key for {@code minecraft:grass}.
     */
    public static final TypedKey<Feature> GRASS = create("grass");

    /**
     * Key for {@code minecraft:grass_jungle}.
     */
    public static final TypedKey<Feature> GRASS_JUNGLE = create("grass_jungle");

    /**
     * Key for {@code minecraft:huge_brown_mushroom}.
     */
    public static final TypedKey<Feature> HUGE_BROWN_MUSHROOM = create("huge_brown_mushroom");

    /**
     * Key for {@code minecraft:huge_red_mushroom}.
     */
    public static final TypedKey<Feature> HUGE_RED_MUSHROOM = create("huge_red_mushroom");

    /**
     * Key for {@code minecraft:ice_cave_ore_andesite}.
     */
    public static final TypedKey<Feature> ICE_CAVE_ORE_ANDESITE = create("ice_cave_ore_andesite");

    /**
     * Key for {@code minecraft:ice_cave_ore_coal}.
     */
    public static final TypedKey<Feature> ICE_CAVE_ORE_COAL = create("ice_cave_ore_coal");

    /**
     * Key for {@code minecraft:ice_cave_ore_coal_buried}.
     */
    public static final TypedKey<Feature> ICE_CAVE_ORE_COAL_BURIED = create("ice_cave_ore_coal_buried");

    /**
     * Key for {@code minecraft:ice_cave_ore_copper_small}.
     */
    public static final TypedKey<Feature> ICE_CAVE_ORE_COPPER_SMALL = create("ice_cave_ore_copper_small");

    /**
     * Key for {@code minecraft:ice_cave_ore_diamond_buried}.
     */
    public static final TypedKey<Feature> ICE_CAVE_ORE_DIAMOND_BURIED = create("ice_cave_ore_diamond_buried");

    /**
     * Key for {@code minecraft:ice_cave_ore_diamond_large}.
     */
    public static final TypedKey<Feature> ICE_CAVE_ORE_DIAMOND_LARGE = create("ice_cave_ore_diamond_large");

    /**
     * Key for {@code minecraft:ice_cave_ore_diamond_medium}.
     */
    public static final TypedKey<Feature> ICE_CAVE_ORE_DIAMOND_MEDIUM = create("ice_cave_ore_diamond_medium");

    /**
     * Key for {@code minecraft:ice_cave_ore_diamond_small}.
     */
    public static final TypedKey<Feature> ICE_CAVE_ORE_DIAMOND_SMALL = create("ice_cave_ore_diamond_small");

    /**
     * Key for {@code minecraft:ice_cave_ore_diorite}.
     */
    public static final TypedKey<Feature> ICE_CAVE_ORE_DIORITE = create("ice_cave_ore_diorite");

    /**
     * Key for {@code minecraft:ice_cave_ore_gold_buried}.
     */
    public static final TypedKey<Feature> ICE_CAVE_ORE_GOLD_BURIED = create("ice_cave_ore_gold_buried");

    /**
     * Key for {@code minecraft:ice_cave_ore_gravel}.
     */
    public static final TypedKey<Feature> ICE_CAVE_ORE_GRAVEL = create("ice_cave_ore_gravel");

    /**
     * Key for {@code minecraft:ice_cave_ore_iron}.
     */
    public static final TypedKey<Feature> ICE_CAVE_ORE_IRON = create("ice_cave_ore_iron");

    /**
     * Key for {@code minecraft:ice_cave_ore_iron_small}.
     */
    public static final TypedKey<Feature> ICE_CAVE_ORE_IRON_SMALL = create("ice_cave_ore_iron_small");

    /**
     * Key for {@code minecraft:ice_cave_ore_lapis}.
     */
    public static final TypedKey<Feature> ICE_CAVE_ORE_LAPIS = create("ice_cave_ore_lapis");

    /**
     * Key for {@code minecraft:ice_cave_ore_lapis_buried}.
     */
    public static final TypedKey<Feature> ICE_CAVE_ORE_LAPIS_BURIED = create("ice_cave_ore_lapis_buried");

    /**
     * Key for {@code minecraft:ice_cave_ore_redstone}.
     */
    public static final TypedKey<Feature> ICE_CAVE_ORE_REDSTONE = create("ice_cave_ore_redstone");

    /**
     * Key for {@code minecraft:ice_crevasse}.
     */
    public static final TypedKey<Feature> ICE_CREVASSE = create("ice_crevasse");

    /**
     * Key for {@code minecraft:ice_crystal}.
     */
    public static final TypedKey<Feature> ICE_CRYSTAL = create("ice_crystal");

    /**
     * Key for {@code minecraft:ice_patch}.
     */
    public static final TypedKey<Feature> ICE_PATCH = create("ice_patch");

    /**
     * Key for {@code minecraft:ice_spike}.
     */
    public static final TypedKey<Feature> ICE_SPIKE = create("ice_spike");

    /**
     * Key for {@code minecraft:iceberg_blue}.
     */
    public static final TypedKey<Feature> ICEBERG_BLUE = create("iceberg_blue");

    /**
     * Key for {@code minecraft:iceberg_packed}.
     */
    public static final TypedKey<Feature> ICEBERG_PACKED = create("iceberg_packed");

    /**
     * Key for {@code minecraft:icicle_cluster}.
     */
    public static final TypedKey<Feature> ICICLE_CLUSTER = create("icicle_cluster");

    /**
     * Key for {@code minecraft:jungle_bush}.
     */
    public static final TypedKey<Feature> JUNGLE_BUSH = create("jungle_bush");

    /**
     * Key for {@code minecraft:jungle_tree}.
     */
    public static final TypedKey<Feature> JUNGLE_TREE = create("jungle_tree");

    /**
     * Key for {@code minecraft:jungle_tree_no_vine}.
     */
    public static final TypedKey<Feature> JUNGLE_TREE_NO_VINE = create("jungle_tree_no_vine");

    /**
     * Key for {@code minecraft:kelp}.
     */
    public static final TypedKey<Feature> KELP = create("kelp");

    /**
     * Key for {@code minecraft:lake_lava}.
     */
    public static final TypedKey<Feature> LAKE_LAVA = create("lake_lava");

    /**
     * Key for {@code minecraft:large_basalt_columns}.
     */
    public static final TypedKey<Feature> LARGE_BASALT_COLUMNS = create("large_basalt_columns");

    /**
     * Key for {@code minecraft:large_dripstone}.
     */
    public static final TypedKey<Feature> LARGE_DRIPSTONE = create("large_dripstone");

    /**
     * Key for {@code minecraft:large_fern}.
     */
    public static final TypedKey<Feature> LARGE_FERN = create("large_fern");

    /**
     * Key for {@code minecraft:large_icicle}.
     */
    public static final TypedKey<Feature> LARGE_ICICLE = create("large_icicle");

    /**
     * Key for {@code minecraft:leaf_litter}.
     */
    public static final TypedKey<Feature> LEAF_LITTER = create("leaf_litter");

    /**
     * Key for {@code minecraft:lush_caves_clay}.
     */
    public static final TypedKey<Feature> LUSH_CAVES_CLAY = create("lush_caves_clay");

    /**
     * Key for {@code minecraft:mangrove}.
     */
    public static final TypedKey<Feature> MANGROVE = create("mangrove");

    /**
     * Key for {@code minecraft:mangrove_vegetation}.
     */
    public static final TypedKey<Feature> MANGROVE_VEGETATION = create("mangrove_vegetation");

    /**
     * Key for {@code minecraft:meadow_trees}.
     */
    public static final TypedKey<Feature> MEADOW_TREES = create("meadow_trees");

    /**
     * Key for {@code minecraft:mega_jungle_tree}.
     */
    public static final TypedKey<Feature> MEGA_JUNGLE_TREE = create("mega_jungle_tree");

    /**
     * Key for {@code minecraft:mega_pine}.
     */
    public static final TypedKey<Feature> MEGA_PINE = create("mega_pine");

    /**
     * Key for {@code minecraft:mega_spruce}.
     */
    public static final TypedKey<Feature> MEGA_SPRUCE = create("mega_spruce");

    /**
     * Key for {@code minecraft:melon}.
     */
    public static final TypedKey<Feature> MELON = create("melon");

    /**
     * Key for {@code minecraft:monster_room}.
     */
    public static final TypedKey<Feature> MONSTER_ROOM = create("monster_room");

    /**
     * Key for {@code minecraft:moss_patch}.
     */
    public static final TypedKey<Feature> MOSS_PATCH = create("moss_patch");

    /**
     * Key for {@code minecraft:moss_patch_bonemeal}.
     */
    public static final TypedKey<Feature> MOSS_PATCH_BONEMEAL = create("moss_patch_bonemeal");

    /**
     * Key for {@code minecraft:moss_patch_ceiling}.
     */
    public static final TypedKey<Feature> MOSS_PATCH_CEILING = create("moss_patch_ceiling");

    /**
     * Key for {@code minecraft:moss_vegetation}.
     */
    public static final TypedKey<Feature> MOSS_VEGETATION = create("moss_vegetation");

    /**
     * Key for {@code minecraft:mushroom_island_vegetation}.
     */
    public static final TypedKey<Feature> MUSHROOM_ISLAND_VEGETATION = create("mushroom_island_vegetation");

    /**
     * Key for {@code minecraft:nether_sprouts}.
     */
    public static final TypedKey<Feature> NETHER_SPROUTS = create("nether_sprouts");

    /**
     * Key for {@code minecraft:nylium_bonemeal}.
     */
    public static final TypedKey<Feature> NYLIUM_BONEMEAL = create("nylium_bonemeal");

    /**
     * Key for {@code minecraft:oak}.
     */
    public static final TypedKey<Feature> OAK = create("oak");

    /**
     * Key for {@code minecraft:oak_bees_0002_leaf_litter}.
     */
    public static final TypedKey<Feature> OAK_BEES_0002_LEAF_LITTER = create("oak_bees_0002_leaf_litter");

    /**
     * Key for {@code minecraft:oak_bees_002}.
     */
    public static final TypedKey<Feature> OAK_BEES_002 = create("oak_bees_002");

    /**
     * Key for {@code minecraft:oak_bees_005}.
     */
    public static final TypedKey<Feature> OAK_BEES_005 = create("oak_bees_005");

    /**
     * Key for {@code minecraft:oak_leaf_litter}.
     */
    public static final TypedKey<Feature> OAK_LEAF_LITTER = create("oak_leaf_litter");

    /**
     * Key for {@code minecraft:orange_poplar}.
     */
    public static final TypedKey<Feature> ORANGE_POPLAR = create("orange_poplar");

    /**
     * Key for {@code minecraft:orange_poplar_leaf_litter}.
     */
    public static final TypedKey<Feature> ORANGE_POPLAR_LEAF_LITTER = create("orange_poplar_leaf_litter");

    /**
     * Key for {@code minecraft:ore_ancient_debris_large}.
     */
    public static final TypedKey<Feature> ORE_ANCIENT_DEBRIS_LARGE = create("ore_ancient_debris_large");

    /**
     * Key for {@code minecraft:ore_ancient_debris_small}.
     */
    public static final TypedKey<Feature> ORE_ANCIENT_DEBRIS_SMALL = create("ore_ancient_debris_small");

    /**
     * Key for {@code minecraft:ore_andesite}.
     */
    public static final TypedKey<Feature> ORE_ANDESITE = create("ore_andesite");

    /**
     * Key for {@code minecraft:ore_blackstone}.
     */
    public static final TypedKey<Feature> ORE_BLACKSTONE = create("ore_blackstone");

    /**
     * Key for {@code minecraft:ore_clay}.
     */
    public static final TypedKey<Feature> ORE_CLAY = create("ore_clay");

    /**
     * Key for {@code minecraft:ore_coal}.
     */
    public static final TypedKey<Feature> ORE_COAL = create("ore_coal");

    /**
     * Key for {@code minecraft:ore_coal_buried}.
     */
    public static final TypedKey<Feature> ORE_COAL_BURIED = create("ore_coal_buried");

    /**
     * Key for {@code minecraft:ore_copper_large}.
     */
    public static final TypedKey<Feature> ORE_COPPER_LARGE = create("ore_copper_large");

    /**
     * Key for {@code minecraft:ore_copper_small}.
     */
    public static final TypedKey<Feature> ORE_COPPER_SMALL = create("ore_copper_small");

    /**
     * Key for {@code minecraft:ore_diamond_buried}.
     */
    public static final TypedKey<Feature> ORE_DIAMOND_BURIED = create("ore_diamond_buried");

    /**
     * Key for {@code minecraft:ore_diamond_large}.
     */
    public static final TypedKey<Feature> ORE_DIAMOND_LARGE = create("ore_diamond_large");

    /**
     * Key for {@code minecraft:ore_diamond_medium}.
     */
    public static final TypedKey<Feature> ORE_DIAMOND_MEDIUM = create("ore_diamond_medium");

    /**
     * Key for {@code minecraft:ore_diamond_small}.
     */
    public static final TypedKey<Feature> ORE_DIAMOND_SMALL = create("ore_diamond_small");

    /**
     * Key for {@code minecraft:ore_diorite}.
     */
    public static final TypedKey<Feature> ORE_DIORITE = create("ore_diorite");

    /**
     * Key for {@code minecraft:ore_dirt}.
     */
    public static final TypedKey<Feature> ORE_DIRT = create("ore_dirt");

    /**
     * Key for {@code minecraft:ore_emerald}.
     */
    public static final TypedKey<Feature> ORE_EMERALD = create("ore_emerald");

    /**
     * Key for {@code minecraft:ore_gold}.
     */
    public static final TypedKey<Feature> ORE_GOLD = create("ore_gold");

    /**
     * Key for {@code minecraft:ore_gold_buried}.
     */
    public static final TypedKey<Feature> ORE_GOLD_BURIED = create("ore_gold_buried");

    /**
     * Key for {@code minecraft:ore_granite}.
     */
    public static final TypedKey<Feature> ORE_GRANITE = create("ore_granite");

    /**
     * Key for {@code minecraft:ore_gravel}.
     */
    public static final TypedKey<Feature> ORE_GRAVEL = create("ore_gravel");

    /**
     * Key for {@code minecraft:ore_gravel_nether}.
     */
    public static final TypedKey<Feature> ORE_GRAVEL_NETHER = create("ore_gravel_nether");

    /**
     * Key for {@code minecraft:ore_infested}.
     */
    public static final TypedKey<Feature> ORE_INFESTED = create("ore_infested");

    /**
     * Key for {@code minecraft:ore_iron}.
     */
    public static final TypedKey<Feature> ORE_IRON = create("ore_iron");

    /**
     * Key for {@code minecraft:ore_iron_small}.
     */
    public static final TypedKey<Feature> ORE_IRON_SMALL = create("ore_iron_small");

    /**
     * Key for {@code minecraft:ore_lapis}.
     */
    public static final TypedKey<Feature> ORE_LAPIS = create("ore_lapis");

    /**
     * Key for {@code minecraft:ore_lapis_buried}.
     */
    public static final TypedKey<Feature> ORE_LAPIS_BURIED = create("ore_lapis_buried");

    /**
     * Key for {@code minecraft:ore_magma}.
     */
    public static final TypedKey<Feature> ORE_MAGMA = create("ore_magma");

    /**
     * Key for {@code minecraft:ore_nether_gold}.
     */
    public static final TypedKey<Feature> ORE_NETHER_GOLD = create("ore_nether_gold");

    /**
     * Key for {@code minecraft:ore_quartz}.
     */
    public static final TypedKey<Feature> ORE_QUARTZ = create("ore_quartz");

    /**
     * Key for {@code minecraft:ore_redstone}.
     */
    public static final TypedKey<Feature> ORE_REDSTONE = create("ore_redstone");

    /**
     * Key for {@code minecraft:ore_soul_sand}.
     */
    public static final TypedKey<Feature> ORE_SOUL_SAND = create("ore_soul_sand");

    /**
     * Key for {@code minecraft:ore_tuff}.
     */
    public static final TypedKey<Feature> ORE_TUFF = create("ore_tuff");

    /**
     * Key for {@code minecraft:pale_forest_flower}.
     */
    public static final TypedKey<Feature> PALE_FOREST_FLOWER = create("pale_forest_flower");

    /**
     * Key for {@code minecraft:pale_garden_vegetation}.
     */
    public static final TypedKey<Feature> PALE_GARDEN_VEGETATION = create("pale_garden_vegetation");

    /**
     * Key for {@code minecraft:pale_moss_patch}.
     */
    public static final TypedKey<Feature> PALE_MOSS_PATCH = create("pale_moss_patch");

    /**
     * Key for {@code minecraft:pale_moss_patch_bonemeal}.
     */
    public static final TypedKey<Feature> PALE_MOSS_PATCH_BONEMEAL = create("pale_moss_patch_bonemeal");

    /**
     * Key for {@code minecraft:pale_moss_vegetation}.
     */
    public static final TypedKey<Feature> PALE_MOSS_VEGETATION = create("pale_moss_vegetation");

    /**
     * Key for {@code minecraft:pale_oak}.
     */
    public static final TypedKey<Feature> PALE_OAK = create("pale_oak");

    /**
     * Key for {@code minecraft:pale_oak_bonemeal}.
     */
    public static final TypedKey<Feature> PALE_OAK_BONEMEAL = create("pale_oak_bonemeal");

    /**
     * Key for {@code minecraft:pale_oak_creaking}.
     */
    public static final TypedKey<Feature> PALE_OAK_CREAKING = create("pale_oak_creaking");

    /**
     * Key for {@code minecraft:patch_fire}.
     */
    public static final TypedKey<Feature> PATCH_FIRE = create("patch_fire");

    /**
     * Key for {@code minecraft:patch_soul_fire}.
     */
    public static final TypedKey<Feature> PATCH_SOUL_FIRE = create("patch_soul_fire");

    /**
     * Key for {@code minecraft:pile_hay}.
     */
    public static final TypedKey<Feature> PILE_HAY = create("pile_hay");

    /**
     * Key for {@code minecraft:pile_ice}.
     */
    public static final TypedKey<Feature> PILE_ICE = create("pile_ice");

    /**
     * Key for {@code minecraft:pile_melon}.
     */
    public static final TypedKey<Feature> PILE_MELON = create("pile_melon");

    /**
     * Key for {@code minecraft:pile_pumpkin}.
     */
    public static final TypedKey<Feature> PILE_PUMPKIN = create("pile_pumpkin");

    /**
     * Key for {@code minecraft:pile_snow}.
     */
    public static final TypedKey<Feature> PILE_SNOW = create("pile_snow");

    /**
     * Key for {@code minecraft:pine}.
     */
    public static final TypedKey<Feature> PINE = create("pine");

    /**
     * Key for {@code minecraft:pointed_dripstone}.
     */
    public static final TypedKey<Feature> POINTED_DRIPSTONE = create("pointed_dripstone");

    /**
     * Key for {@code minecraft:pumpkin}.
     */
    public static final TypedKey<Feature> PUMPKIN = create("pumpkin");

    /**
     * Key for {@code minecraft:red_mushroom}.
     */
    public static final TypedKey<Feature> RED_MUSHROOM = create("red_mushroom");

    /**
     * Key for {@code minecraft:red_poplar}.
     */
    public static final TypedKey<Feature> RED_POPLAR = create("red_poplar");

    /**
     * Key for {@code minecraft:red_poplar_leaf_litter}.
     */
    public static final TypedKey<Feature> RED_POPLAR_LEAF_LITTER = create("red_poplar_leaf_litter");

    /**
     * Key for {@code minecraft:red_shrub}.
     */
    public static final TypedKey<Feature> RED_SHRUB = create("red_shrub");

    /**
     * Key for {@code minecraft:rooted_azalea_tree}.
     */
    public static final TypedKey<Feature> ROOTED_AZALEA_TREE = create("rooted_azalea_tree");

    /**
     * Key for {@code minecraft:rooted_sulfur_spring}.
     */
    public static final TypedKey<Feature> ROOTED_SULFUR_SPRING = create("rooted_sulfur_spring");

    /**
     * Key for {@code minecraft:sculk_patch_ancient_city}.
     */
    public static final TypedKey<Feature> SCULK_PATCH_ANCIENT_CITY = create("sculk_patch_ancient_city");

    /**
     * Key for {@code minecraft:sculk_patch_deep_dark}.
     */
    public static final TypedKey<Feature> SCULK_PATCH_DEEP_DARK = create("sculk_patch_deep_dark");

    /**
     * Key for {@code minecraft:sculk_vein}.
     */
    public static final TypedKey<Feature> SCULK_VEIN = create("sculk_vein");

    /**
     * Key for {@code minecraft:sea_pickle}.
     */
    public static final TypedKey<Feature> SEA_PICKLE = create("sea_pickle");

    /**
     * Key for {@code minecraft:seagrass_mid}.
     */
    public static final TypedKey<Feature> SEAGRASS_MID = create("seagrass_mid");

    /**
     * Key for {@code minecraft:seagrass_short}.
     */
    public static final TypedKey<Feature> SEAGRASS_SHORT = create("seagrass_short");

    /**
     * Key for {@code minecraft:seagrass_slightly_less_short}.
     */
    public static final TypedKey<Feature> SEAGRASS_SLIGHTLY_LESS_SHORT = create("seagrass_slightly_less_short");

    /**
     * Key for {@code minecraft:seagrass_tall}.
     */
    public static final TypedKey<Feature> SEAGRASS_TALL = create("seagrass_tall");

    /**
     * Key for {@code minecraft:small_basalt_columns}.
     */
    public static final TypedKey<Feature> SMALL_BASALT_COLUMNS = create("small_basalt_columns");

    /**
     * Key for {@code minecraft:snow_layer}.
     */
    public static final TypedKey<Feature> SNOW_LAYER = create("snow_layer");

    /**
     * Key for {@code minecraft:spore_blossom}.
     */
    public static final TypedKey<Feature> SPORE_BLOSSOM = create("spore_blossom");

    /**
     * Key for {@code minecraft:spring_lava_frozen}.
     */
    public static final TypedKey<Feature> SPRING_LAVA_FROZEN = create("spring_lava_frozen");

    /**
     * Key for {@code minecraft:spring_lava_nether}.
     */
    public static final TypedKey<Feature> SPRING_LAVA_NETHER = create("spring_lava_nether");

    /**
     * Key for {@code minecraft:spring_lava_overworld}.
     */
    public static final TypedKey<Feature> SPRING_LAVA_OVERWORLD = create("spring_lava_overworld");

    /**
     * Key for {@code minecraft:spring_nether_closed}.
     */
    public static final TypedKey<Feature> SPRING_NETHER_CLOSED = create("spring_nether_closed");

    /**
     * Key for {@code minecraft:spring_nether_open}.
     */
    public static final TypedKey<Feature> SPRING_NETHER_OPEN = create("spring_nether_open");

    /**
     * Key for {@code minecraft:spring_water}.
     */
    public static final TypedKey<Feature> SPRING_WATER = create("spring_water");

    /**
     * Key for {@code minecraft:spruce}.
     */
    public static final TypedKey<Feature> SPRUCE = create("spruce");

    /**
     * Key for {@code minecraft:sugar_cane}.
     */
    public static final TypedKey<Feature> SUGAR_CANE = create("sugar_cane");

    /**
     * Key for {@code minecraft:sulfur_pool}.
     */
    public static final TypedKey<Feature> SULFUR_POOL = create("sulfur_pool");

    /**
     * Key for {@code minecraft:sulfur_spike}.
     */
    public static final TypedKey<Feature> SULFUR_SPIKE = create("sulfur_spike");

    /**
     * Key for {@code minecraft:sulfur_spike_cluster}.
     */
    public static final TypedKey<Feature> SULFUR_SPIKE_CLUSTER = create("sulfur_spike_cluster");

    /**
     * Key for {@code minecraft:sulfur_spring}.
     */
    public static final TypedKey<Feature> SULFUR_SPRING = create("sulfur_spring");

    /**
     * Key for {@code minecraft:sunflower}.
     */
    public static final TypedKey<Feature> SUNFLOWER = create("sunflower");

    /**
     * Key for {@code minecraft:super_birch_bees}.
     */
    public static final TypedKey<Feature> SUPER_BIRCH_BEES = create("super_birch_bees");

    /**
     * Key for {@code minecraft:super_birch_bees_0002}.
     */
    public static final TypedKey<Feature> SUPER_BIRCH_BEES_0002 = create("super_birch_bees_0002");

    /**
     * Key for {@code minecraft:swamp_oak}.
     */
    public static final TypedKey<Feature> SWAMP_OAK = create("swamp_oak");

    /**
     * Key for {@code minecraft:taiga_grass}.
     */
    public static final TypedKey<Feature> TAIGA_GRASS = create("taiga_grass");

    /**
     * Key for {@code minecraft:tall_grass}.
     */
    public static final TypedKey<Feature> TALL_GRASS = create("tall_grass");

    /**
     * Key for {@code minecraft:tall_mangrove}.
     */
    public static final TypedKey<Feature> TALL_MANGROVE = create("tall_mangrove");

    /**
     * Key for {@code minecraft:trees_badlands}.
     */
    public static final TypedKey<Feature> TREES_BADLANDS = create("trees_badlands");

    /**
     * Key for {@code minecraft:trees_birch}.
     */
    public static final TypedKey<Feature> TREES_BIRCH = create("trees_birch");

    /**
     * Key for {@code minecraft:trees_birch_and_oak_leaf_litter}.
     */
    public static final TypedKey<Feature> TREES_BIRCH_AND_OAK_LEAF_LITTER = create("trees_birch_and_oak_leaf_litter");

    /**
     * Key for {@code minecraft:trees_dappled_forest}.
     */
    public static final TypedKey<Feature> TREES_DAPPLED_FOREST = create("trees_dappled_forest");

    /**
     * Key for {@code minecraft:trees_flower_forest}.
     */
    public static final TypedKey<Feature> TREES_FLOWER_FOREST = create("trees_flower_forest");

    /**
     * Key for {@code minecraft:trees_grove}.
     */
    public static final TypedKey<Feature> TREES_GROVE = create("trees_grove");

    /**
     * Key for {@code minecraft:trees_jungle}.
     */
    public static final TypedKey<Feature> TREES_JUNGLE = create("trees_jungle");

    /**
     * Key for {@code minecraft:trees_old_growth_pine_taiga}.
     */
    public static final TypedKey<Feature> TREES_OLD_GROWTH_PINE_TAIGA = create("trees_old_growth_pine_taiga");

    /**
     * Key for {@code minecraft:trees_old_growth_spruce_taiga}.
     */
    public static final TypedKey<Feature> TREES_OLD_GROWTH_SPRUCE_TAIGA = create("trees_old_growth_spruce_taiga");

    /**
     * Key for {@code minecraft:trees_plains}.
     */
    public static final TypedKey<Feature> TREES_PLAINS = create("trees_plains");

    /**
     * Key for {@code minecraft:trees_savanna}.
     */
    public static final TypedKey<Feature> TREES_SAVANNA = create("trees_savanna");

    /**
     * Key for {@code minecraft:trees_snowy}.
     */
    public static final TypedKey<Feature> TREES_SNOWY = create("trees_snowy");

    /**
     * Key for {@code minecraft:trees_sparse_jungle}.
     */
    public static final TypedKey<Feature> TREES_SPARSE_JUNGLE = create("trees_sparse_jungle");

    /**
     * Key for {@code minecraft:trees_taiga}.
     */
    public static final TypedKey<Feature> TREES_TAIGA = create("trees_taiga");

    /**
     * Key for {@code minecraft:trees_water}.
     */
    public static final TypedKey<Feature> TREES_WATER = create("trees_water");

    /**
     * Key for {@code minecraft:trees_windswept_hills}.
     */
    public static final TypedKey<Feature> TREES_WINDSWEPT_HILLS = create("trees_windswept_hills");

    /**
     * Key for {@code minecraft:twisting_vines}.
     */
    public static final TypedKey<Feature> TWISTING_VINES = create("twisting_vines");

    /**
     * Key for {@code minecraft:underwater_magma}.
     */
    public static final TypedKey<Feature> UNDERWATER_MAGMA = create("underwater_magma");

    /**
     * Key for {@code minecraft:vines}.
     */
    public static final TypedKey<Feature> VINES = create("vines");

    /**
     * Key for {@code minecraft:void_start_platform}.
     */
    public static final TypedKey<Feature> VOID_START_PLATFORM = create("void_start_platform");

    /**
     * Key for {@code minecraft:warm_ocean_vegetation}.
     */
    public static final TypedKey<Feature> WARM_OCEAN_VEGETATION = create("warm_ocean_vegetation");

    /**
     * Key for {@code minecraft:warped_forest_vegetation}.
     */
    public static final TypedKey<Feature> WARPED_FOREST_VEGETATION = create("warped_forest_vegetation");

    /**
     * Key for {@code minecraft:warped_fungus}.
     */
    public static final TypedKey<Feature> WARPED_FUNGUS = create("warped_fungus");

    /**
     * Key for {@code minecraft:warped_fungus_planted}.
     */
    public static final TypedKey<Feature> WARPED_FUNGUS_PLANTED = create("warped_fungus_planted");

    /**
     * Key for {@code minecraft:waterlily}.
     */
    public static final TypedKey<Feature> WATERLILY = create("waterlily");

    /**
     * Key for {@code minecraft:weeping_vines}.
     */
    public static final TypedKey<Feature> WEEPING_VINES = create("weeping_vines");

    /**
     * Key for {@code minecraft:wildflower}.
     */
    public static final TypedKey<Feature> WILDFLOWER = create("wildflower");

    /**
     * Key for {@code minecraft:yellow_poplar}.
     */
    public static final TypedKey<Feature> YELLOW_POPLAR = create("yellow_poplar");

    /**
     * Key for {@code minecraft:yellow_poplar_leaf_litter}.
     */
    public static final TypedKey<Feature> YELLOW_POPLAR_LEAF_LITTER = create("yellow_poplar_leaf_litter");

    private static final List<TypedKey<Feature>> VALUES = List.of(
        ACACIA,
        AMETHYST_GEODE,
        AZALEA_TREE,
        BAMBOO_NO_PODZOL,
        BAMBOO_SOME_PODZOL,
        BAMBOO_VEGETATION,
        BASALT_BLOBS,
        BASALT_PILLAR,
        BERRY_BUSH,
        BIRCH,
        BIRCH_BEES_0002,
        BIRCH_BEES_0002_LEAF_LITTER,
        BIRCH_BEES_002,
        BIRCH_BEES_005,
        BIRCH_LEAF_LITTER,
        BIRCH_TALL,
        BLACKSTONE_BLOBS,
        BLUE_ICE,
        BONUS_CHEST,
        BROWN_MUSHROOM,
        BUSH,
        CACTUS,
        CAVE_VINE,
        CAVE_VINE_IN_MOSS,
        CHERRY,
        CHERRY_BEES_005,
        CHORUS_PLANT,
        CLAY_POOL_WITH_DRIPLEAVES,
        CLAY_WITH_DRIPLEAVES,
        CORAL_BLOCK_DECORATION,
        CORAL_BRAIN_BLOCK,
        CORAL_BUBBLE_BLOCK,
        CORAL_FIRE_BLOCK,
        CORAL_HORN_BLOCK,
        CORAL_TUBE_BLOCK,
        CRIMSON_FOREST_VEGETATION,
        CRIMSON_FUNGUS,
        CRIMSON_FUNGUS_PLANTED,
        CRIMSON_ROOTS,
        DARK_FOREST_VEGETATION,
        DARK_OAK,
        DARK_OAK_LEAF_LITTER,
        DEAD_BUSH,
        DELTA,
        DESERT_WELL,
        DISK_CLAY,
        DISK_GRASS,
        DISK_GRAVEL,
        DISK_SAND,
        DRIPLEAF,
        DRIPSTONE_CLUSTER,
        DRY_GRASS,
        END_GATEWAY_DELAYED,
        END_GATEWAY_RETURN,
        END_ISLAND,
        END_PLATFORM,
        END_PODIUM_ACTIVE,
        END_PODIUM_INACTIVE,
        END_SPIKE,
        FALLEN_BIRCH_TREE,
        FALLEN_JUNGLE_TREE,
        FALLEN_OAK_TREE,
        FALLEN_POPLAR_TREE,
        FALLEN_SPRUCE_TREE,
        FALLEN_SUPER_BIRCH_TREE,
        FANCY_OAK,
        FANCY_OAK_BEES,
        FANCY_OAK_BEES_0002_LEAF_LITTER,
        FANCY_OAK_BEES_002,
        FANCY_OAK_BEES_005,
        FANCY_OAK_LEAF_LITTER,
        FIREFLY_BUSH,
        FLOWER_CHERRY,
        FLOWER_DEFAULT,
        FLOWER_FLOWER_FOREST,
        FLOWER_MEADOW,
        FLOWER_PALE_GARDEN,
        FLOWER_PLAIN,
        FLOWER_SWAMP,
        FOREST_FLOWERS,
        FOREST_ROCK,
        FOSSIL_COAL,
        FOSSIL_DIAMONDS,
        FREEZE_TOP_LAYER,
        GLOW_LICHEN,
        GLOWSTONE_EXTRA,
        GRASS,
        GRASS_JUNGLE,
        HUGE_BROWN_MUSHROOM,
        HUGE_RED_MUSHROOM,
        ICE_CAVE_ORE_ANDESITE,
        ICE_CAVE_ORE_COAL,
        ICE_CAVE_ORE_COAL_BURIED,
        ICE_CAVE_ORE_COPPER_SMALL,
        ICE_CAVE_ORE_DIAMOND_BURIED,
        ICE_CAVE_ORE_DIAMOND_LARGE,
        ICE_CAVE_ORE_DIAMOND_MEDIUM,
        ICE_CAVE_ORE_DIAMOND_SMALL,
        ICE_CAVE_ORE_DIORITE,
        ICE_CAVE_ORE_GOLD_BURIED,
        ICE_CAVE_ORE_GRAVEL,
        ICE_CAVE_ORE_IRON,
        ICE_CAVE_ORE_IRON_SMALL,
        ICE_CAVE_ORE_LAPIS,
        ICE_CAVE_ORE_LAPIS_BURIED,
        ICE_CAVE_ORE_REDSTONE,
        ICE_CREVASSE,
        ICE_CRYSTAL,
        ICE_PATCH,
        ICE_SPIKE,
        ICEBERG_BLUE,
        ICEBERG_PACKED,
        ICICLE_CLUSTER,
        JUNGLE_BUSH,
        JUNGLE_TREE,
        JUNGLE_TREE_NO_VINE,
        KELP,
        LAKE_LAVA,
        LARGE_BASALT_COLUMNS,
        LARGE_DRIPSTONE,
        LARGE_FERN,
        LARGE_ICICLE,
        LEAF_LITTER,
        LUSH_CAVES_CLAY,
        MANGROVE,
        MANGROVE_VEGETATION,
        MEADOW_TREES,
        MEGA_JUNGLE_TREE,
        MEGA_PINE,
        MEGA_SPRUCE,
        MELON,
        MONSTER_ROOM,
        MOSS_PATCH,
        MOSS_PATCH_BONEMEAL,
        MOSS_PATCH_CEILING,
        MOSS_VEGETATION,
        MUSHROOM_ISLAND_VEGETATION,
        NETHER_SPROUTS,
        NYLIUM_BONEMEAL,
        OAK,
        OAK_BEES_0002_LEAF_LITTER,
        OAK_BEES_002,
        OAK_BEES_005,
        OAK_LEAF_LITTER,
        ORANGE_POPLAR,
        ORANGE_POPLAR_LEAF_LITTER,
        ORE_ANCIENT_DEBRIS_LARGE,
        ORE_ANCIENT_DEBRIS_SMALL,
        ORE_ANDESITE,
        ORE_BLACKSTONE,
        ORE_CLAY,
        ORE_COAL,
        ORE_COAL_BURIED,
        ORE_COPPER_LARGE,
        ORE_COPPER_SMALL,
        ORE_DIAMOND_BURIED,
        ORE_DIAMOND_LARGE,
        ORE_DIAMOND_MEDIUM,
        ORE_DIAMOND_SMALL,
        ORE_DIORITE,
        ORE_DIRT,
        ORE_EMERALD,
        ORE_GOLD,
        ORE_GOLD_BURIED,
        ORE_GRANITE,
        ORE_GRAVEL,
        ORE_GRAVEL_NETHER,
        ORE_INFESTED,
        ORE_IRON,
        ORE_IRON_SMALL,
        ORE_LAPIS,
        ORE_LAPIS_BURIED,
        ORE_MAGMA,
        ORE_NETHER_GOLD,
        ORE_QUARTZ,
        ORE_REDSTONE,
        ORE_SOUL_SAND,
        ORE_TUFF,
        PALE_FOREST_FLOWER,
        PALE_GARDEN_VEGETATION,
        PALE_MOSS_PATCH,
        PALE_MOSS_PATCH_BONEMEAL,
        PALE_MOSS_VEGETATION,
        PALE_OAK,
        PALE_OAK_BONEMEAL,
        PALE_OAK_CREAKING,
        PATCH_FIRE,
        PATCH_SOUL_FIRE,
        PILE_HAY,
        PILE_ICE,
        PILE_MELON,
        PILE_PUMPKIN,
        PILE_SNOW,
        PINE,
        POINTED_DRIPSTONE,
        PUMPKIN,
        RED_MUSHROOM,
        RED_POPLAR,
        RED_POPLAR_LEAF_LITTER,
        RED_SHRUB,
        ROOTED_AZALEA_TREE,
        ROOTED_SULFUR_SPRING,
        SCULK_PATCH_ANCIENT_CITY,
        SCULK_PATCH_DEEP_DARK,
        SCULK_VEIN,
        SEA_PICKLE,
        SEAGRASS_MID,
        SEAGRASS_SHORT,
        SEAGRASS_SLIGHTLY_LESS_SHORT,
        SEAGRASS_TALL,
        SMALL_BASALT_COLUMNS,
        SNOW_LAYER,
        SPORE_BLOSSOM,
        SPRING_LAVA_FROZEN,
        SPRING_LAVA_NETHER,
        SPRING_LAVA_OVERWORLD,
        SPRING_NETHER_CLOSED,
        SPRING_NETHER_OPEN,
        SPRING_WATER,
        SPRUCE,
        SUGAR_CANE,
        SULFUR_POOL,
        SULFUR_SPIKE,
        SULFUR_SPIKE_CLUSTER,
        SULFUR_SPRING,
        SUNFLOWER,
        SUPER_BIRCH_BEES,
        SUPER_BIRCH_BEES_0002,
        SWAMP_OAK,
        TAIGA_GRASS,
        TALL_GRASS,
        TALL_MANGROVE,
        TREES_BADLANDS,
        TREES_BIRCH,
        TREES_BIRCH_AND_OAK_LEAF_LITTER,
        TREES_DAPPLED_FOREST,
        TREES_FLOWER_FOREST,
        TREES_GROVE,
        TREES_JUNGLE,
        TREES_OLD_GROWTH_PINE_TAIGA,
        TREES_OLD_GROWTH_SPRUCE_TAIGA,
        TREES_PLAINS,
        TREES_SAVANNA,
        TREES_SNOWY,
        TREES_SPARSE_JUNGLE,
        TREES_TAIGA,
        TREES_WATER,
        TREES_WINDSWEPT_HILLS,
        TWISTING_VINES,
        UNDERWATER_MAGMA,
        VINES,
        VOID_START_PLATFORM,
        WARM_OCEAN_VEGETATION,
        WARPED_FOREST_VEGETATION,
        WARPED_FUNGUS,
        WARPED_FUNGUS_PLANTED,
        WATERLILY,
        WEEPING_VINES,
        WILDFLOWER,
        YELLOW_POPLAR,
        YELLOW_POPLAR_LEAF_LITTER
    );

    private FeatureKeys() {
        throw new UnsupportedOperationException("FeatureKeys cannot be instantiated.");
    }

    private static TypedKey<Feature> create(@KeyPattern final String value) {
        return TypedKey.withRegistry(ServerRegistryKey.FEATURE, value);
    }

    /**
     * Returns a stream containing all keys declared by this class.
     *
     * @return a stream of registry keys
     */
    public static Stream<TypedKey<Feature>> values() {
        return VALUES.stream();
    }
}
