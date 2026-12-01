package fr.euphyllia.fidorial.server.registry.keys;

import fr.euphyllia.fidorial.server.registry.ServerRegistryKey;
import fr.euphyllia.fidorial.server.registry.data.LootTable;
import fr.fidorial.annotation.MinecraftData;
import fr.fidorial.registry.TypedKey;
import java.util.List;
import java.util.stream.Stream;
import net.kyori.adventure.key.KeyPattern;

/**
 * Typed keys for entries in the {@code minecraft:loot_table} registry.
 */
@MinecraftData
public final class LootTableKeys {
    /**
     * Key for {@code minecraft:archaeology/desert_pyramid}.
     */
    public static final TypedKey<LootTable> ARCHAEOLOGY_DESERT_PYRAMID = create("archaeology/desert_pyramid");

    /**
     * Key for {@code minecraft:archaeology/desert_well}.
     */
    public static final TypedKey<LootTable> ARCHAEOLOGY_DESERT_WELL = create("archaeology/desert_well");

    /**
     * Key for {@code minecraft:archaeology/ocean_ruin_cold}.
     */
    public static final TypedKey<LootTable> ARCHAEOLOGY_OCEAN_RUIN_COLD = create("archaeology/ocean_ruin_cold");

    /**
     * Key for {@code minecraft:archaeology/ocean_ruin_warm}.
     */
    public static final TypedKey<LootTable> ARCHAEOLOGY_OCEAN_RUIN_WARM = create("archaeology/ocean_ruin_warm");

    /**
     * Key for {@code minecraft:archaeology/trail_ruins_common}.
     */
    public static final TypedKey<LootTable> ARCHAEOLOGY_TRAIL_RUINS_COMMON = create("archaeology/trail_ruins_common");

    /**
     * Key for {@code minecraft:archaeology/trail_ruins_rare}.
     */
    public static final TypedKey<LootTable> ARCHAEOLOGY_TRAIL_RUINS_RARE = create("archaeology/trail_ruins_rare");

    /**
     * Key for {@code minecraft:barrels/abandoned_camp_barrel}.
     */
    public static final TypedKey<LootTable> BARRELS_ABANDONED_CAMP_BARREL = create("barrels/abandoned_camp_barrel");

    /**
     * Key for {@code minecraft:blocks/acacia_button}.
     */
    public static final TypedKey<LootTable> BLOCKS_ACACIA_BUTTON = create("blocks/acacia_button");

    /**
     * Key for {@code minecraft:blocks/acacia_door}.
     */
    public static final TypedKey<LootTable> BLOCKS_ACACIA_DOOR = create("blocks/acacia_door");

    /**
     * Key for {@code minecraft:blocks/acacia_fence}.
     */
    public static final TypedKey<LootTable> BLOCKS_ACACIA_FENCE = create("blocks/acacia_fence");

    /**
     * Key for {@code minecraft:blocks/acacia_fence_gate}.
     */
    public static final TypedKey<LootTable> BLOCKS_ACACIA_FENCE_GATE = create("blocks/acacia_fence_gate");

    /**
     * Key for {@code minecraft:blocks/acacia_hanging_sign}.
     */
    public static final TypedKey<LootTable> BLOCKS_ACACIA_HANGING_SIGN = create("blocks/acacia_hanging_sign");

    /**
     * Key for {@code minecraft:blocks/acacia_leaves}.
     */
    public static final TypedKey<LootTable> BLOCKS_ACACIA_LEAVES = create("blocks/acacia_leaves");

    /**
     * Key for {@code minecraft:blocks/acacia_log}.
     */
    public static final TypedKey<LootTable> BLOCKS_ACACIA_LOG = create("blocks/acacia_log");

    /**
     * Key for {@code minecraft:blocks/acacia_planks}.
     */
    public static final TypedKey<LootTable> BLOCKS_ACACIA_PLANKS = create("blocks/acacia_planks");

    /**
     * Key for {@code minecraft:blocks/acacia_pressure_plate}.
     */
    public static final TypedKey<LootTable> BLOCKS_ACACIA_PRESSURE_PLATE = create("blocks/acacia_pressure_plate");

    /**
     * Key for {@code minecraft:blocks/acacia_sapling}.
     */
    public static final TypedKey<LootTable> BLOCKS_ACACIA_SAPLING = create("blocks/acacia_sapling");

    /**
     * Key for {@code minecraft:blocks/acacia_shelf}.
     */
    public static final TypedKey<LootTable> BLOCKS_ACACIA_SHELF = create("blocks/acacia_shelf");

    /**
     * Key for {@code minecraft:blocks/acacia_sign}.
     */
    public static final TypedKey<LootTable> BLOCKS_ACACIA_SIGN = create("blocks/acacia_sign");

    /**
     * Key for {@code minecraft:blocks/acacia_slab}.
     */
    public static final TypedKey<LootTable> BLOCKS_ACACIA_SLAB = create("blocks/acacia_slab");

    /**
     * Key for {@code minecraft:blocks/acacia_stairs}.
     */
    public static final TypedKey<LootTable> BLOCKS_ACACIA_STAIRS = create("blocks/acacia_stairs");

    /**
     * Key for {@code minecraft:blocks/acacia_trapdoor}.
     */
    public static final TypedKey<LootTable> BLOCKS_ACACIA_TRAPDOOR = create("blocks/acacia_trapdoor");

    /**
     * Key for {@code minecraft:blocks/acacia_wood}.
     */
    public static final TypedKey<LootTable> BLOCKS_ACACIA_WOOD = create("blocks/acacia_wood");

    /**
     * Key for {@code minecraft:blocks/activator_rail}.
     */
    public static final TypedKey<LootTable> BLOCKS_ACTIVATOR_RAIL = create("blocks/activator_rail");

    /**
     * Key for {@code minecraft:blocks/allium}.
     */
    public static final TypedKey<LootTable> BLOCKS_ALLIUM = create("blocks/allium");

    /**
     * Key for {@code minecraft:blocks/amethyst_block}.
     */
    public static final TypedKey<LootTable> BLOCKS_AMETHYST_BLOCK = create("blocks/amethyst_block");

    /**
     * Key for {@code minecraft:blocks/amethyst_cluster}.
     */
    public static final TypedKey<LootTable> BLOCKS_AMETHYST_CLUSTER = create("blocks/amethyst_cluster");

    /**
     * Key for {@code minecraft:blocks/ancient_debris}.
     */
    public static final TypedKey<LootTable> BLOCKS_ANCIENT_DEBRIS = create("blocks/ancient_debris");

    /**
     * Key for {@code minecraft:blocks/andesite}.
     */
    public static final TypedKey<LootTable> BLOCKS_ANDESITE = create("blocks/andesite");

    /**
     * Key for {@code minecraft:blocks/andesite_slab}.
     */
    public static final TypedKey<LootTable> BLOCKS_ANDESITE_SLAB = create("blocks/andesite_slab");

    /**
     * Key for {@code minecraft:blocks/andesite_stairs}.
     */
    public static final TypedKey<LootTable> BLOCKS_ANDESITE_STAIRS = create("blocks/andesite_stairs");

    /**
     * Key for {@code minecraft:blocks/andesite_wall}.
     */
    public static final TypedKey<LootTable> BLOCKS_ANDESITE_WALL = create("blocks/andesite_wall");

    /**
     * Key for {@code minecraft:blocks/anvil}.
     */
    public static final TypedKey<LootTable> BLOCKS_ANVIL = create("blocks/anvil");

    /**
     * Key for {@code minecraft:blocks/attached_melon_stem}.
     */
    public static final TypedKey<LootTable> BLOCKS_ATTACHED_MELON_STEM = create("blocks/attached_melon_stem");

    /**
     * Key for {@code minecraft:blocks/attached_pumpkin_stem}.
     */
    public static final TypedKey<LootTable> BLOCKS_ATTACHED_PUMPKIN_STEM = create("blocks/attached_pumpkin_stem");

    /**
     * Key for {@code minecraft:blocks/azalea}.
     */
    public static final TypedKey<LootTable> BLOCKS_AZALEA = create("blocks/azalea");

    /**
     * Key for {@code minecraft:blocks/azalea_leaves}.
     */
    public static final TypedKey<LootTable> BLOCKS_AZALEA_LEAVES = create("blocks/azalea_leaves");

    /**
     * Key for {@code minecraft:blocks/azure_bluet}.
     */
    public static final TypedKey<LootTable> BLOCKS_AZURE_BLUET = create("blocks/azure_bluet");

    /**
     * Key for {@code minecraft:blocks/bamboo}.
     */
    public static final TypedKey<LootTable> BLOCKS_BAMBOO = create("blocks/bamboo");

    /**
     * Key for {@code minecraft:blocks/bamboo_block}.
     */
    public static final TypedKey<LootTable> BLOCKS_BAMBOO_BLOCK = create("blocks/bamboo_block");

    /**
     * Key for {@code minecraft:blocks/bamboo_button}.
     */
    public static final TypedKey<LootTable> BLOCKS_BAMBOO_BUTTON = create("blocks/bamboo_button");

    /**
     * Key for {@code minecraft:blocks/bamboo_door}.
     */
    public static final TypedKey<LootTable> BLOCKS_BAMBOO_DOOR = create("blocks/bamboo_door");

    /**
     * Key for {@code minecraft:blocks/bamboo_fence}.
     */
    public static final TypedKey<LootTable> BLOCKS_BAMBOO_FENCE = create("blocks/bamboo_fence");

    /**
     * Key for {@code minecraft:blocks/bamboo_fence_gate}.
     */
    public static final TypedKey<LootTable> BLOCKS_BAMBOO_FENCE_GATE = create("blocks/bamboo_fence_gate");

    /**
     * Key for {@code minecraft:blocks/bamboo_hanging_sign}.
     */
    public static final TypedKey<LootTable> BLOCKS_BAMBOO_HANGING_SIGN = create("blocks/bamboo_hanging_sign");

    /**
     * Key for {@code minecraft:blocks/bamboo_mosaic}.
     */
    public static final TypedKey<LootTable> BLOCKS_BAMBOO_MOSAIC = create("blocks/bamboo_mosaic");

    /**
     * Key for {@code minecraft:blocks/bamboo_mosaic_slab}.
     */
    public static final TypedKey<LootTable> BLOCKS_BAMBOO_MOSAIC_SLAB = create("blocks/bamboo_mosaic_slab");

    /**
     * Key for {@code minecraft:blocks/bamboo_mosaic_stairs}.
     */
    public static final TypedKey<LootTable> BLOCKS_BAMBOO_MOSAIC_STAIRS = create("blocks/bamboo_mosaic_stairs");

    /**
     * Key for {@code minecraft:blocks/bamboo_planks}.
     */
    public static final TypedKey<LootTable> BLOCKS_BAMBOO_PLANKS = create("blocks/bamboo_planks");

    /**
     * Key for {@code minecraft:blocks/bamboo_pressure_plate}.
     */
    public static final TypedKey<LootTable> BLOCKS_BAMBOO_PRESSURE_PLATE = create("blocks/bamboo_pressure_plate");

    /**
     * Key for {@code minecraft:blocks/bamboo_sapling}.
     */
    public static final TypedKey<LootTable> BLOCKS_BAMBOO_SAPLING = create("blocks/bamboo_sapling");

    /**
     * Key for {@code minecraft:blocks/bamboo_shelf}.
     */
    public static final TypedKey<LootTable> BLOCKS_BAMBOO_SHELF = create("blocks/bamboo_shelf");

    /**
     * Key for {@code minecraft:blocks/bamboo_sign}.
     */
    public static final TypedKey<LootTable> BLOCKS_BAMBOO_SIGN = create("blocks/bamboo_sign");

    /**
     * Key for {@code minecraft:blocks/bamboo_slab}.
     */
    public static final TypedKey<LootTable> BLOCKS_BAMBOO_SLAB = create("blocks/bamboo_slab");

    /**
     * Key for {@code minecraft:blocks/bamboo_stairs}.
     */
    public static final TypedKey<LootTable> BLOCKS_BAMBOO_STAIRS = create("blocks/bamboo_stairs");

    /**
     * Key for {@code minecraft:blocks/bamboo_trapdoor}.
     */
    public static final TypedKey<LootTable> BLOCKS_BAMBOO_TRAPDOOR = create("blocks/bamboo_trapdoor");

    /**
     * Key for {@code minecraft:blocks/barrel}.
     */
    public static final TypedKey<LootTable> BLOCKS_BARREL = create("blocks/barrel");

    /**
     * Key for {@code minecraft:blocks/basalt}.
     */
    public static final TypedKey<LootTable> BLOCKS_BASALT = create("blocks/basalt");

    /**
     * Key for {@code minecraft:blocks/beacon}.
     */
    public static final TypedKey<LootTable> BLOCKS_BEACON = create("blocks/beacon");

    /**
     * Key for {@code minecraft:blocks/bee_nest}.
     */
    public static final TypedKey<LootTable> BLOCKS_BEE_NEST = create("blocks/bee_nest");

    /**
     * Key for {@code minecraft:blocks/beehive}.
     */
    public static final TypedKey<LootTable> BLOCKS_BEEHIVE = create("blocks/beehive");

    /**
     * Key for {@code minecraft:blocks/beetroots}.
     */
    public static final TypedKey<LootTable> BLOCKS_BEETROOTS = create("blocks/beetroots");

    /**
     * Key for {@code minecraft:blocks/bell}.
     */
    public static final TypedKey<LootTable> BLOCKS_BELL = create("blocks/bell");

    /**
     * Key for {@code minecraft:blocks/big_dripleaf}.
     */
    public static final TypedKey<LootTable> BLOCKS_BIG_DRIPLEAF = create("blocks/big_dripleaf");

    /**
     * Key for {@code minecraft:blocks/big_dripleaf_stem}.
     */
    public static final TypedKey<LootTable> BLOCKS_BIG_DRIPLEAF_STEM = create("blocks/big_dripleaf_stem");

    /**
     * Key for {@code minecraft:blocks/birch_button}.
     */
    public static final TypedKey<LootTable> BLOCKS_BIRCH_BUTTON = create("blocks/birch_button");

    /**
     * Key for {@code minecraft:blocks/birch_door}.
     */
    public static final TypedKey<LootTable> BLOCKS_BIRCH_DOOR = create("blocks/birch_door");

    /**
     * Key for {@code minecraft:blocks/birch_fence}.
     */
    public static final TypedKey<LootTable> BLOCKS_BIRCH_FENCE = create("blocks/birch_fence");

    /**
     * Key for {@code minecraft:blocks/birch_fence_gate}.
     */
    public static final TypedKey<LootTable> BLOCKS_BIRCH_FENCE_GATE = create("blocks/birch_fence_gate");

    /**
     * Key for {@code minecraft:blocks/birch_hanging_sign}.
     */
    public static final TypedKey<LootTable> BLOCKS_BIRCH_HANGING_SIGN = create("blocks/birch_hanging_sign");

    /**
     * Key for {@code minecraft:blocks/birch_leaves}.
     */
    public static final TypedKey<LootTable> BLOCKS_BIRCH_LEAVES = create("blocks/birch_leaves");

    /**
     * Key for {@code minecraft:blocks/birch_log}.
     */
    public static final TypedKey<LootTable> BLOCKS_BIRCH_LOG = create("blocks/birch_log");

    /**
     * Key for {@code minecraft:blocks/birch_planks}.
     */
    public static final TypedKey<LootTable> BLOCKS_BIRCH_PLANKS = create("blocks/birch_planks");

    /**
     * Key for {@code minecraft:blocks/birch_pressure_plate}.
     */
    public static final TypedKey<LootTable> BLOCKS_BIRCH_PRESSURE_PLATE = create("blocks/birch_pressure_plate");

    /**
     * Key for {@code minecraft:blocks/birch_sapling}.
     */
    public static final TypedKey<LootTable> BLOCKS_BIRCH_SAPLING = create("blocks/birch_sapling");

    /**
     * Key for {@code minecraft:blocks/birch_shelf}.
     */
    public static final TypedKey<LootTable> BLOCKS_BIRCH_SHELF = create("blocks/birch_shelf");

    /**
     * Key for {@code minecraft:blocks/birch_sign}.
     */
    public static final TypedKey<LootTable> BLOCKS_BIRCH_SIGN = create("blocks/birch_sign");

    /**
     * Key for {@code minecraft:blocks/birch_slab}.
     */
    public static final TypedKey<LootTable> BLOCKS_BIRCH_SLAB = create("blocks/birch_slab");

    /**
     * Key for {@code minecraft:blocks/birch_stairs}.
     */
    public static final TypedKey<LootTable> BLOCKS_BIRCH_STAIRS = create("blocks/birch_stairs");

    /**
     * Key for {@code minecraft:blocks/birch_trapdoor}.
     */
    public static final TypedKey<LootTable> BLOCKS_BIRCH_TRAPDOOR = create("blocks/birch_trapdoor");

    /**
     * Key for {@code minecraft:blocks/birch_wood}.
     */
    public static final TypedKey<LootTable> BLOCKS_BIRCH_WOOD = create("blocks/birch_wood");

    /**
     * Key for {@code minecraft:blocks/black_banner}.
     */
    public static final TypedKey<LootTable> BLOCKS_BLACK_BANNER = create("blocks/black_banner");

    /**
     * Key for {@code minecraft:blocks/black_bed}.
     */
    public static final TypedKey<LootTable> BLOCKS_BLACK_BED = create("blocks/black_bed");

    /**
     * Key for {@code minecraft:blocks/black_candle}.
     */
    public static final TypedKey<LootTable> BLOCKS_BLACK_CANDLE = create("blocks/black_candle");

    /**
     * Key for {@code minecraft:blocks/black_candle_cake}.
     */
    public static final TypedKey<LootTable> BLOCKS_BLACK_CANDLE_CAKE = create("blocks/black_candle_cake");

    /**
     * Key for {@code minecraft:blocks/black_carpet}.
     */
    public static final TypedKey<LootTable> BLOCKS_BLACK_CARPET = create("blocks/black_carpet");

    /**
     * Key for {@code minecraft:blocks/black_concrete}.
     */
    public static final TypedKey<LootTable> BLOCKS_BLACK_CONCRETE = create("blocks/black_concrete");

    /**
     * Key for {@code minecraft:blocks/black_concrete_powder}.
     */
    public static final TypedKey<LootTable> BLOCKS_BLACK_CONCRETE_POWDER = create("blocks/black_concrete_powder");

    /**
     * Key for {@code minecraft:blocks/black_concrete_slab}.
     */
    public static final TypedKey<LootTable> BLOCKS_BLACK_CONCRETE_SLAB = create("blocks/black_concrete_slab");

    /**
     * Key for {@code minecraft:blocks/black_concrete_stairs}.
     */
    public static final TypedKey<LootTable> BLOCKS_BLACK_CONCRETE_STAIRS = create("blocks/black_concrete_stairs");

    /**
     * Key for {@code minecraft:blocks/black_glazed_terracotta}.
     */
    public static final TypedKey<LootTable> BLOCKS_BLACK_GLAZED_TERRACOTTA = create("blocks/black_glazed_terracotta");

    /**
     * Key for {@code minecraft:blocks/black_shulker_box}.
     */
    public static final TypedKey<LootTable> BLOCKS_BLACK_SHULKER_BOX = create("blocks/black_shulker_box");

    /**
     * Key for {@code minecraft:blocks/black_stained_glass}.
     */
    public static final TypedKey<LootTable> BLOCKS_BLACK_STAINED_GLASS = create("blocks/black_stained_glass");

    /**
     * Key for {@code minecraft:blocks/black_stained_glass_pane}.
     */
    public static final TypedKey<LootTable> BLOCKS_BLACK_STAINED_GLASS_PANE = create("blocks/black_stained_glass_pane");

    /**
     * Key for {@code minecraft:blocks/black_terracotta}.
     */
    public static final TypedKey<LootTable> BLOCKS_BLACK_TERRACOTTA = create("blocks/black_terracotta");

    /**
     * Key for {@code minecraft:blocks/black_wool}.
     */
    public static final TypedKey<LootTable> BLOCKS_BLACK_WOOL = create("blocks/black_wool");

    /**
     * Key for {@code minecraft:blocks/black_wool_slab}.
     */
    public static final TypedKey<LootTable> BLOCKS_BLACK_WOOL_SLAB = create("blocks/black_wool_slab");

    /**
     * Key for {@code minecraft:blocks/black_wool_stairs}.
     */
    public static final TypedKey<LootTable> BLOCKS_BLACK_WOOL_STAIRS = create("blocks/black_wool_stairs");

    /**
     * Key for {@code minecraft:blocks/blackstone}.
     */
    public static final TypedKey<LootTable> BLOCKS_BLACKSTONE = create("blocks/blackstone");

    /**
     * Key for {@code minecraft:blocks/blackstone_slab}.
     */
    public static final TypedKey<LootTable> BLOCKS_BLACKSTONE_SLAB = create("blocks/blackstone_slab");

    /**
     * Key for {@code minecraft:blocks/blackstone_stairs}.
     */
    public static final TypedKey<LootTable> BLOCKS_BLACKSTONE_STAIRS = create("blocks/blackstone_stairs");

    /**
     * Key for {@code minecraft:blocks/blackstone_wall}.
     */
    public static final TypedKey<LootTable> BLOCKS_BLACKSTONE_WALL = create("blocks/blackstone_wall");

    /**
     * Key for {@code minecraft:blocks/blast_furnace}.
     */
    public static final TypedKey<LootTable> BLOCKS_BLAST_FURNACE = create("blocks/blast_furnace");

    /**
     * Key for {@code minecraft:blocks/blue_banner}.
     */
    public static final TypedKey<LootTable> BLOCKS_BLUE_BANNER = create("blocks/blue_banner");

    /**
     * Key for {@code minecraft:blocks/blue_bed}.
     */
    public static final TypedKey<LootTable> BLOCKS_BLUE_BED = create("blocks/blue_bed");

    /**
     * Key for {@code minecraft:blocks/blue_candle}.
     */
    public static final TypedKey<LootTable> BLOCKS_BLUE_CANDLE = create("blocks/blue_candle");

    /**
     * Key for {@code minecraft:blocks/blue_candle_cake}.
     */
    public static final TypedKey<LootTable> BLOCKS_BLUE_CANDLE_CAKE = create("blocks/blue_candle_cake");

    /**
     * Key for {@code minecraft:blocks/blue_carpet}.
     */
    public static final TypedKey<LootTable> BLOCKS_BLUE_CARPET = create("blocks/blue_carpet");

    /**
     * Key for {@code minecraft:blocks/blue_concrete}.
     */
    public static final TypedKey<LootTable> BLOCKS_BLUE_CONCRETE = create("blocks/blue_concrete");

    /**
     * Key for {@code minecraft:blocks/blue_concrete_powder}.
     */
    public static final TypedKey<LootTable> BLOCKS_BLUE_CONCRETE_POWDER = create("blocks/blue_concrete_powder");

    /**
     * Key for {@code minecraft:blocks/blue_concrete_slab}.
     */
    public static final TypedKey<LootTable> BLOCKS_BLUE_CONCRETE_SLAB = create("blocks/blue_concrete_slab");

    /**
     * Key for {@code minecraft:blocks/blue_concrete_stairs}.
     */
    public static final TypedKey<LootTable> BLOCKS_BLUE_CONCRETE_STAIRS = create("blocks/blue_concrete_stairs");

    /**
     * Key for {@code minecraft:blocks/blue_glazed_terracotta}.
     */
    public static final TypedKey<LootTable> BLOCKS_BLUE_GLAZED_TERRACOTTA = create("blocks/blue_glazed_terracotta");

    /**
     * Key for {@code minecraft:blocks/blue_ice}.
     */
    public static final TypedKey<LootTable> BLOCKS_BLUE_ICE = create("blocks/blue_ice");

    /**
     * Key for {@code minecraft:blocks/blue_orchid}.
     */
    public static final TypedKey<LootTable> BLOCKS_BLUE_ORCHID = create("blocks/blue_orchid");

    /**
     * Key for {@code minecraft:blocks/blue_shulker_box}.
     */
    public static final TypedKey<LootTable> BLOCKS_BLUE_SHULKER_BOX = create("blocks/blue_shulker_box");

    /**
     * Key for {@code minecraft:blocks/blue_stained_glass}.
     */
    public static final TypedKey<LootTable> BLOCKS_BLUE_STAINED_GLASS = create("blocks/blue_stained_glass");

    /**
     * Key for {@code minecraft:blocks/blue_stained_glass_pane}.
     */
    public static final TypedKey<LootTable> BLOCKS_BLUE_STAINED_GLASS_PANE = create("blocks/blue_stained_glass_pane");

    /**
     * Key for {@code minecraft:blocks/blue_terracotta}.
     */
    public static final TypedKey<LootTable> BLOCKS_BLUE_TERRACOTTA = create("blocks/blue_terracotta");

    /**
     * Key for {@code minecraft:blocks/blue_wool}.
     */
    public static final TypedKey<LootTable> BLOCKS_BLUE_WOOL = create("blocks/blue_wool");

    /**
     * Key for {@code minecraft:blocks/blue_wool_slab}.
     */
    public static final TypedKey<LootTable> BLOCKS_BLUE_WOOL_SLAB = create("blocks/blue_wool_slab");

    /**
     * Key for {@code minecraft:blocks/blue_wool_stairs}.
     */
    public static final TypedKey<LootTable> BLOCKS_BLUE_WOOL_STAIRS = create("blocks/blue_wool_stairs");

    /**
     * Key for {@code minecraft:blocks/bone_block}.
     */
    public static final TypedKey<LootTable> BLOCKS_BONE_BLOCK = create("blocks/bone_block");

    /**
     * Key for {@code minecraft:blocks/bookshelf}.
     */
    public static final TypedKey<LootTable> BLOCKS_BOOKSHELF = create("blocks/bookshelf");

    /**
     * Key for {@code minecraft:blocks/brain_coral}.
     */
    public static final TypedKey<LootTable> BLOCKS_BRAIN_CORAL = create("blocks/brain_coral");

    /**
     * Key for {@code minecraft:blocks/brain_coral_block}.
     */
    public static final TypedKey<LootTable> BLOCKS_BRAIN_CORAL_BLOCK = create("blocks/brain_coral_block");

    /**
     * Key for {@code minecraft:blocks/brain_coral_fan}.
     */
    public static final TypedKey<LootTable> BLOCKS_BRAIN_CORAL_FAN = create("blocks/brain_coral_fan");

    /**
     * Key for {@code minecraft:blocks/brewing_stand}.
     */
    public static final TypedKey<LootTable> BLOCKS_BREWING_STAND = create("blocks/brewing_stand");

    /**
     * Key for {@code minecraft:blocks/brick_slab}.
     */
    public static final TypedKey<LootTable> BLOCKS_BRICK_SLAB = create("blocks/brick_slab");

    /**
     * Key for {@code minecraft:blocks/brick_stairs}.
     */
    public static final TypedKey<LootTable> BLOCKS_BRICK_STAIRS = create("blocks/brick_stairs");

    /**
     * Key for {@code minecraft:blocks/brick_wall}.
     */
    public static final TypedKey<LootTable> BLOCKS_BRICK_WALL = create("blocks/brick_wall");

    /**
     * Key for {@code minecraft:blocks/bricks}.
     */
    public static final TypedKey<LootTable> BLOCKS_BRICKS = create("blocks/bricks");

    /**
     * Key for {@code minecraft:blocks/brittle_ice}.
     */
    public static final TypedKey<LootTable> BLOCKS_BRITTLE_ICE = create("blocks/brittle_ice");

    /**
     * Key for {@code minecraft:blocks/brown_banner}.
     */
    public static final TypedKey<LootTable> BLOCKS_BROWN_BANNER = create("blocks/brown_banner");

    /**
     * Key for {@code minecraft:blocks/brown_bed}.
     */
    public static final TypedKey<LootTable> BLOCKS_BROWN_BED = create("blocks/brown_bed");

    /**
     * Key for {@code minecraft:blocks/brown_candle}.
     */
    public static final TypedKey<LootTable> BLOCKS_BROWN_CANDLE = create("blocks/brown_candle");

    /**
     * Key for {@code minecraft:blocks/brown_candle_cake}.
     */
    public static final TypedKey<LootTable> BLOCKS_BROWN_CANDLE_CAKE = create("blocks/brown_candle_cake");

    /**
     * Key for {@code minecraft:blocks/brown_carpet}.
     */
    public static final TypedKey<LootTable> BLOCKS_BROWN_CARPET = create("blocks/brown_carpet");

    /**
     * Key for {@code minecraft:blocks/brown_concrete}.
     */
    public static final TypedKey<LootTable> BLOCKS_BROWN_CONCRETE = create("blocks/brown_concrete");

    /**
     * Key for {@code minecraft:blocks/brown_concrete_powder}.
     */
    public static final TypedKey<LootTable> BLOCKS_BROWN_CONCRETE_POWDER = create("blocks/brown_concrete_powder");

    /**
     * Key for {@code minecraft:blocks/brown_concrete_slab}.
     */
    public static final TypedKey<LootTable> BLOCKS_BROWN_CONCRETE_SLAB = create("blocks/brown_concrete_slab");

    /**
     * Key for {@code minecraft:blocks/brown_concrete_stairs}.
     */
    public static final TypedKey<LootTable> BLOCKS_BROWN_CONCRETE_STAIRS = create("blocks/brown_concrete_stairs");

    /**
     * Key for {@code minecraft:blocks/brown_glazed_terracotta}.
     */
    public static final TypedKey<LootTable> BLOCKS_BROWN_GLAZED_TERRACOTTA = create("blocks/brown_glazed_terracotta");

    /**
     * Key for {@code minecraft:blocks/brown_mushroom}.
     */
    public static final TypedKey<LootTable> BLOCKS_BROWN_MUSHROOM = create("blocks/brown_mushroom");

    /**
     * Key for {@code minecraft:blocks/brown_mushroom_block}.
     */
    public static final TypedKey<LootTable> BLOCKS_BROWN_MUSHROOM_BLOCK = create("blocks/brown_mushroom_block");

    /**
     * Key for {@code minecraft:blocks/brown_shulker_box}.
     */
    public static final TypedKey<LootTable> BLOCKS_BROWN_SHULKER_BOX = create("blocks/brown_shulker_box");

    /**
     * Key for {@code minecraft:blocks/brown_stained_glass}.
     */
    public static final TypedKey<LootTable> BLOCKS_BROWN_STAINED_GLASS = create("blocks/brown_stained_glass");

    /**
     * Key for {@code minecraft:blocks/brown_stained_glass_pane}.
     */
    public static final TypedKey<LootTable> BLOCKS_BROWN_STAINED_GLASS_PANE = create("blocks/brown_stained_glass_pane");

    /**
     * Key for {@code minecraft:blocks/brown_terracotta}.
     */
    public static final TypedKey<LootTable> BLOCKS_BROWN_TERRACOTTA = create("blocks/brown_terracotta");

    /**
     * Key for {@code minecraft:blocks/brown_wool}.
     */
    public static final TypedKey<LootTable> BLOCKS_BROWN_WOOL = create("blocks/brown_wool");

    /**
     * Key for {@code minecraft:blocks/brown_wool_slab}.
     */
    public static final TypedKey<LootTable> BLOCKS_BROWN_WOOL_SLAB = create("blocks/brown_wool_slab");

    /**
     * Key for {@code minecraft:blocks/brown_wool_stairs}.
     */
    public static final TypedKey<LootTable> BLOCKS_BROWN_WOOL_STAIRS = create("blocks/brown_wool_stairs");

    /**
     * Key for {@code minecraft:blocks/bubble_coral}.
     */
    public static final TypedKey<LootTable> BLOCKS_BUBBLE_CORAL = create("blocks/bubble_coral");

    /**
     * Key for {@code minecraft:blocks/bubble_coral_block}.
     */
    public static final TypedKey<LootTable> BLOCKS_BUBBLE_CORAL_BLOCK = create("blocks/bubble_coral_block");

    /**
     * Key for {@code minecraft:blocks/bubble_coral_fan}.
     */
    public static final TypedKey<LootTable> BLOCKS_BUBBLE_CORAL_FAN = create("blocks/bubble_coral_fan");

    /**
     * Key for {@code minecraft:blocks/budding_amethyst}.
     */
    public static final TypedKey<LootTable> BLOCKS_BUDDING_AMETHYST = create("blocks/budding_amethyst");

    /**
     * Key for {@code minecraft:blocks/bush}.
     */
    public static final TypedKey<LootTable> BLOCKS_BUSH = create("blocks/bush");

    /**
     * Key for {@code minecraft:blocks/cactus}.
     */
    public static final TypedKey<LootTable> BLOCKS_CACTUS = create("blocks/cactus");

    /**
     * Key for {@code minecraft:blocks/cactus_flower}.
     */
    public static final TypedKey<LootTable> BLOCKS_CACTUS_FLOWER = create("blocks/cactus_flower");

    /**
     * Key for {@code minecraft:blocks/cake}.
     */
    public static final TypedKey<LootTable> BLOCKS_CAKE = create("blocks/cake");

    /**
     * Key for {@code minecraft:blocks/calcite}.
     */
    public static final TypedKey<LootTable> BLOCKS_CALCITE = create("blocks/calcite");

    /**
     * Key for {@code minecraft:blocks/calcite_pillar}.
     */
    public static final TypedKey<LootTable> BLOCKS_CALCITE_PILLAR = create("blocks/calcite_pillar");

    /**
     * Key for {@code minecraft:blocks/calcite_slab}.
     */
    public static final TypedKey<LootTable> BLOCKS_CALCITE_SLAB = create("blocks/calcite_slab");

    /**
     * Key for {@code minecraft:blocks/calcite_stairs}.
     */
    public static final TypedKey<LootTable> BLOCKS_CALCITE_STAIRS = create("blocks/calcite_stairs");

    /**
     * Key for {@code minecraft:blocks/calcite_wall}.
     */
    public static final TypedKey<LootTable> BLOCKS_CALCITE_WALL = create("blocks/calcite_wall");

    /**
     * Key for {@code minecraft:blocks/calibrated_sculk_sensor}.
     */
    public static final TypedKey<LootTable> BLOCKS_CALIBRATED_SCULK_SENSOR = create("blocks/calibrated_sculk_sensor");

    /**
     * Key for {@code minecraft:blocks/campfire}.
     */
    public static final TypedKey<LootTable> BLOCKS_CAMPFIRE = create("blocks/campfire");

    /**
     * Key for {@code minecraft:blocks/candle}.
     */
    public static final TypedKey<LootTable> BLOCKS_CANDLE = create("blocks/candle");

    /**
     * Key for {@code minecraft:blocks/candle_cake}.
     */
    public static final TypedKey<LootTable> BLOCKS_CANDLE_CAKE = create("blocks/candle_cake");

    /**
     * Key for {@code minecraft:blocks/carrots}.
     */
    public static final TypedKey<LootTable> BLOCKS_CARROTS = create("blocks/carrots");

    /**
     * Key for {@code minecraft:blocks/cartography_table}.
     */
    public static final TypedKey<LootTable> BLOCKS_CARTOGRAPHY_TABLE = create("blocks/cartography_table");

    /**
     * Key for {@code minecraft:blocks/carved_pumpkin}.
     */
    public static final TypedKey<LootTable> BLOCKS_CARVED_PUMPKIN = create("blocks/carved_pumpkin");

    /**
     * Key for {@code minecraft:blocks/cauldron}.
     */
    public static final TypedKey<LootTable> BLOCKS_CAULDRON = create("blocks/cauldron");

    /**
     * Key for {@code minecraft:blocks/cave_vines}.
     */
    public static final TypedKey<LootTable> BLOCKS_CAVE_VINES = create("blocks/cave_vines");

    /**
     * Key for {@code minecraft:blocks/cave_vines_plant}.
     */
    public static final TypedKey<LootTable> BLOCKS_CAVE_VINES_PLANT = create("blocks/cave_vines_plant");

    /**
     * Key for {@code minecraft:blocks/cherry_button}.
     */
    public static final TypedKey<LootTable> BLOCKS_CHERRY_BUTTON = create("blocks/cherry_button");

    /**
     * Key for {@code minecraft:blocks/cherry_door}.
     */
    public static final TypedKey<LootTable> BLOCKS_CHERRY_DOOR = create("blocks/cherry_door");

    /**
     * Key for {@code minecraft:blocks/cherry_fence}.
     */
    public static final TypedKey<LootTable> BLOCKS_CHERRY_FENCE = create("blocks/cherry_fence");

    /**
     * Key for {@code minecraft:blocks/cherry_fence_gate}.
     */
    public static final TypedKey<LootTable> BLOCKS_CHERRY_FENCE_GATE = create("blocks/cherry_fence_gate");

    /**
     * Key for {@code minecraft:blocks/cherry_hanging_sign}.
     */
    public static final TypedKey<LootTable> BLOCKS_CHERRY_HANGING_SIGN = create("blocks/cherry_hanging_sign");

    /**
     * Key for {@code minecraft:blocks/cherry_leaves}.
     */
    public static final TypedKey<LootTable> BLOCKS_CHERRY_LEAVES = create("blocks/cherry_leaves");

    /**
     * Key for {@code minecraft:blocks/cherry_log}.
     */
    public static final TypedKey<LootTable> BLOCKS_CHERRY_LOG = create("blocks/cherry_log");

    /**
     * Key for {@code minecraft:blocks/cherry_planks}.
     */
    public static final TypedKey<LootTable> BLOCKS_CHERRY_PLANKS = create("blocks/cherry_planks");

    /**
     * Key for {@code minecraft:blocks/cherry_pressure_plate}.
     */
    public static final TypedKey<LootTable> BLOCKS_CHERRY_PRESSURE_PLATE = create("blocks/cherry_pressure_plate");

    /**
     * Key for {@code minecraft:blocks/cherry_sapling}.
     */
    public static final TypedKey<LootTable> BLOCKS_CHERRY_SAPLING = create("blocks/cherry_sapling");

    /**
     * Key for {@code minecraft:blocks/cherry_shelf}.
     */
    public static final TypedKey<LootTable> BLOCKS_CHERRY_SHELF = create("blocks/cherry_shelf");

    /**
     * Key for {@code minecraft:blocks/cherry_sign}.
     */
    public static final TypedKey<LootTable> BLOCKS_CHERRY_SIGN = create("blocks/cherry_sign");

    /**
     * Key for {@code minecraft:blocks/cherry_slab}.
     */
    public static final TypedKey<LootTable> BLOCKS_CHERRY_SLAB = create("blocks/cherry_slab");

    /**
     * Key for {@code minecraft:blocks/cherry_stairs}.
     */
    public static final TypedKey<LootTable> BLOCKS_CHERRY_STAIRS = create("blocks/cherry_stairs");

    /**
     * Key for {@code minecraft:blocks/cherry_trapdoor}.
     */
    public static final TypedKey<LootTable> BLOCKS_CHERRY_TRAPDOOR = create("blocks/cherry_trapdoor");

    /**
     * Key for {@code minecraft:blocks/cherry_wood}.
     */
    public static final TypedKey<LootTable> BLOCKS_CHERRY_WOOD = create("blocks/cherry_wood");

    /**
     * Key for {@code minecraft:blocks/chest}.
     */
    public static final TypedKey<LootTable> BLOCKS_CHEST = create("blocks/chest");

    /**
     * Key for {@code minecraft:blocks/chipped_anvil}.
     */
    public static final TypedKey<LootTable> BLOCKS_CHIPPED_ANVIL = create("blocks/chipped_anvil");

    /**
     * Key for {@code minecraft:blocks/chiseled_bookshelf}.
     */
    public static final TypedKey<LootTable> BLOCKS_CHISELED_BOOKSHELF = create("blocks/chiseled_bookshelf");

    /**
     * Key for {@code minecraft:blocks/chiseled_cinnabar}.
     */
    public static final TypedKey<LootTable> BLOCKS_CHISELED_CINNABAR = create("blocks/chiseled_cinnabar");

    /**
     * Key for {@code minecraft:blocks/chiseled_copper}.
     */
    public static final TypedKey<LootTable> BLOCKS_CHISELED_COPPER = create("blocks/chiseled_copper");

    /**
     * Key for {@code minecraft:blocks/chiseled_deepslate}.
     */
    public static final TypedKey<LootTable> BLOCKS_CHISELED_DEEPSLATE = create("blocks/chiseled_deepslate");

    /**
     * Key for {@code minecraft:blocks/chiseled_nether_bricks}.
     */
    public static final TypedKey<LootTable> BLOCKS_CHISELED_NETHER_BRICKS = create("blocks/chiseled_nether_bricks");

    /**
     * Key for {@code minecraft:blocks/chiseled_packed_ice}.
     */
    public static final TypedKey<LootTable> BLOCKS_CHISELED_PACKED_ICE = create("blocks/chiseled_packed_ice");

    /**
     * Key for {@code minecraft:blocks/chiseled_polished_blackstone}.
     */
    public static final TypedKey<LootTable> BLOCKS_CHISELED_POLISHED_BLACKSTONE = create("blocks/chiseled_polished_blackstone");

    /**
     * Key for {@code minecraft:blocks/chiseled_quartz_block}.
     */
    public static final TypedKey<LootTable> BLOCKS_CHISELED_QUARTZ_BLOCK = create("blocks/chiseled_quartz_block");

    /**
     * Key for {@code minecraft:blocks/chiseled_red_sandstone}.
     */
    public static final TypedKey<LootTable> BLOCKS_CHISELED_RED_SANDSTONE = create("blocks/chiseled_red_sandstone");

    /**
     * Key for {@code minecraft:blocks/chiseled_resin_bricks}.
     */
    public static final TypedKey<LootTable> BLOCKS_CHISELED_RESIN_BRICKS = create("blocks/chiseled_resin_bricks");

    /**
     * Key for {@code minecraft:blocks/chiseled_sandstone}.
     */
    public static final TypedKey<LootTable> BLOCKS_CHISELED_SANDSTONE = create("blocks/chiseled_sandstone");

    /**
     * Key for {@code minecraft:blocks/chiseled_soulshale}.
     */
    public static final TypedKey<LootTable> BLOCKS_CHISELED_SOULSHALE = create("blocks/chiseled_soulshale");

    /**
     * Key for {@code minecraft:blocks/chiseled_stone_bricks}.
     */
    public static final TypedKey<LootTable> BLOCKS_CHISELED_STONE_BRICKS = create("blocks/chiseled_stone_bricks");

    /**
     * Key for {@code minecraft:blocks/chiseled_sulfur}.
     */
    public static final TypedKey<LootTable> BLOCKS_CHISELED_SULFUR = create("blocks/chiseled_sulfur");

    /**
     * Key for {@code minecraft:blocks/chiseled_tuff}.
     */
    public static final TypedKey<LootTable> BLOCKS_CHISELED_TUFF = create("blocks/chiseled_tuff");

    /**
     * Key for {@code minecraft:blocks/chiseled_tuff_bricks}.
     */
    public static final TypedKey<LootTable> BLOCKS_CHISELED_TUFF_BRICKS = create("blocks/chiseled_tuff_bricks");

    /**
     * Key for {@code minecraft:blocks/chorus_flower}.
     */
    public static final TypedKey<LootTable> BLOCKS_CHORUS_FLOWER = create("blocks/chorus_flower");

    /**
     * Key for {@code minecraft:blocks/chorus_plant}.
     */
    public static final TypedKey<LootTable> BLOCKS_CHORUS_PLANT = create("blocks/chorus_plant");

    /**
     * Key for {@code minecraft:blocks/cinnabar}.
     */
    public static final TypedKey<LootTable> BLOCKS_CINNABAR = create("blocks/cinnabar");

    /**
     * Key for {@code minecraft:blocks/cinnabar_brick_slab}.
     */
    public static final TypedKey<LootTable> BLOCKS_CINNABAR_BRICK_SLAB = create("blocks/cinnabar_brick_slab");

    /**
     * Key for {@code minecraft:blocks/cinnabar_brick_stairs}.
     */
    public static final TypedKey<LootTable> BLOCKS_CINNABAR_BRICK_STAIRS = create("blocks/cinnabar_brick_stairs");

    /**
     * Key for {@code minecraft:blocks/cinnabar_brick_wall}.
     */
    public static final TypedKey<LootTable> BLOCKS_CINNABAR_BRICK_WALL = create("blocks/cinnabar_brick_wall");

    /**
     * Key for {@code minecraft:blocks/cinnabar_bricks}.
     */
    public static final TypedKey<LootTable> BLOCKS_CINNABAR_BRICKS = create("blocks/cinnabar_bricks");

    /**
     * Key for {@code minecraft:blocks/cinnabar_slab}.
     */
    public static final TypedKey<LootTable> BLOCKS_CINNABAR_SLAB = create("blocks/cinnabar_slab");

    /**
     * Key for {@code minecraft:blocks/cinnabar_stairs}.
     */
    public static final TypedKey<LootTable> BLOCKS_CINNABAR_STAIRS = create("blocks/cinnabar_stairs");

    /**
     * Key for {@code minecraft:blocks/cinnabar_wall}.
     */
    public static final TypedKey<LootTable> BLOCKS_CINNABAR_WALL = create("blocks/cinnabar_wall");

    /**
     * Key for {@code minecraft:blocks/clay}.
     */
    public static final TypedKey<LootTable> BLOCKS_CLAY = create("blocks/clay");

    /**
     * Key for {@code minecraft:blocks/closed_eyeblossom}.
     */
    public static final TypedKey<LootTable> BLOCKS_CLOSED_EYEBLOSSOM = create("blocks/closed_eyeblossom");

    /**
     * Key for {@code minecraft:blocks/coal_block}.
     */
    public static final TypedKey<LootTable> BLOCKS_COAL_BLOCK = create("blocks/coal_block");

    /**
     * Key for {@code minecraft:blocks/coal_ore}.
     */
    public static final TypedKey<LootTable> BLOCKS_COAL_ORE = create("blocks/coal_ore");

    /**
     * Key for {@code minecraft:blocks/coarse_dirt}.
     */
    public static final TypedKey<LootTable> BLOCKS_COARSE_DIRT = create("blocks/coarse_dirt");

    /**
     * Key for {@code minecraft:blocks/cobbled_deepslate}.
     */
    public static final TypedKey<LootTable> BLOCKS_COBBLED_DEEPSLATE = create("blocks/cobbled_deepslate");

    /**
     * Key for {@code minecraft:blocks/cobbled_deepslate_slab}.
     */
    public static final TypedKey<LootTable> BLOCKS_COBBLED_DEEPSLATE_SLAB = create("blocks/cobbled_deepslate_slab");

    /**
     * Key for {@code minecraft:blocks/cobbled_deepslate_stairs}.
     */
    public static final TypedKey<LootTable> BLOCKS_COBBLED_DEEPSLATE_STAIRS = create("blocks/cobbled_deepslate_stairs");

    /**
     * Key for {@code minecraft:blocks/cobbled_deepslate_wall}.
     */
    public static final TypedKey<LootTable> BLOCKS_COBBLED_DEEPSLATE_WALL = create("blocks/cobbled_deepslate_wall");

    /**
     * Key for {@code minecraft:blocks/cobblestone}.
     */
    public static final TypedKey<LootTable> BLOCKS_COBBLESTONE = create("blocks/cobblestone");

    /**
     * Key for {@code minecraft:blocks/cobblestone_slab}.
     */
    public static final TypedKey<LootTable> BLOCKS_COBBLESTONE_SLAB = create("blocks/cobblestone_slab");

    /**
     * Key for {@code minecraft:blocks/cobblestone_stairs}.
     */
    public static final TypedKey<LootTable> BLOCKS_COBBLESTONE_STAIRS = create("blocks/cobblestone_stairs");

    /**
     * Key for {@code minecraft:blocks/cobblestone_wall}.
     */
    public static final TypedKey<LootTable> BLOCKS_COBBLESTONE_WALL = create("blocks/cobblestone_wall");

    /**
     * Key for {@code minecraft:blocks/cobweb}.
     */
    public static final TypedKey<LootTable> BLOCKS_COBWEB = create("blocks/cobweb");

    /**
     * Key for {@code minecraft:blocks/cocoa}.
     */
    public static final TypedKey<LootTable> BLOCKS_COCOA = create("blocks/cocoa");

    /**
     * Key for {@code minecraft:blocks/comparator}.
     */
    public static final TypedKey<LootTable> BLOCKS_COMPARATOR = create("blocks/comparator");

    /**
     * Key for {@code minecraft:blocks/composter}.
     */
    public static final TypedKey<LootTable> BLOCKS_COMPOSTER = create("blocks/composter");

    /**
     * Key for {@code minecraft:blocks/conduit}.
     */
    public static final TypedKey<LootTable> BLOCKS_CONDUIT = create("blocks/conduit");

    /**
     * Key for {@code minecraft:blocks/copper_bars}.
     */
    public static final TypedKey<LootTable> BLOCKS_COPPER_BARS = create("blocks/copper_bars");

    /**
     * Key for {@code minecraft:blocks/copper_block}.
     */
    public static final TypedKey<LootTable> BLOCKS_COPPER_BLOCK = create("blocks/copper_block");

    /**
     * Key for {@code minecraft:blocks/copper_bulb}.
     */
    public static final TypedKey<LootTable> BLOCKS_COPPER_BULB = create("blocks/copper_bulb");

    /**
     * Key for {@code minecraft:blocks/copper_chain}.
     */
    public static final TypedKey<LootTable> BLOCKS_COPPER_CHAIN = create("blocks/copper_chain");

    /**
     * Key for {@code minecraft:blocks/copper_chest}.
     */
    public static final TypedKey<LootTable> BLOCKS_COPPER_CHEST = create("blocks/copper_chest");

    /**
     * Key for {@code minecraft:blocks/copper_door}.
     */
    public static final TypedKey<LootTable> BLOCKS_COPPER_DOOR = create("blocks/copper_door");

    /**
     * Key for {@code minecraft:blocks/copper_golem_statue}.
     */
    public static final TypedKey<LootTable> BLOCKS_COPPER_GOLEM_STATUE = create("blocks/copper_golem_statue");

    /**
     * Key for {@code minecraft:blocks/copper_grate}.
     */
    public static final TypedKey<LootTable> BLOCKS_COPPER_GRATE = create("blocks/copper_grate");

    /**
     * Key for {@code minecraft:blocks/copper_lantern}.
     */
    public static final TypedKey<LootTable> BLOCKS_COPPER_LANTERN = create("blocks/copper_lantern");

    /**
     * Key for {@code minecraft:blocks/copper_ore}.
     */
    public static final TypedKey<LootTable> BLOCKS_COPPER_ORE = create("blocks/copper_ore");

    /**
     * Key for {@code minecraft:blocks/copper_torch}.
     */
    public static final TypedKey<LootTable> BLOCKS_COPPER_TORCH = create("blocks/copper_torch");

    /**
     * Key for {@code minecraft:blocks/copper_trapdoor}.
     */
    public static final TypedKey<LootTable> BLOCKS_COPPER_TRAPDOOR = create("blocks/copper_trapdoor");

    /**
     * Key for {@code minecraft:blocks/cornflower}.
     */
    public static final TypedKey<LootTable> BLOCKS_CORNFLOWER = create("blocks/cornflower");

    /**
     * Key for {@code minecraft:blocks/cracked_deepslate_bricks}.
     */
    public static final TypedKey<LootTable> BLOCKS_CRACKED_DEEPSLATE_BRICKS = create("blocks/cracked_deepslate_bricks");

    /**
     * Key for {@code minecraft:blocks/cracked_deepslate_tiles}.
     */
    public static final TypedKey<LootTable> BLOCKS_CRACKED_DEEPSLATE_TILES = create("blocks/cracked_deepslate_tiles");

    /**
     * Key for {@code minecraft:blocks/cracked_nether_bricks}.
     */
    public static final TypedKey<LootTable> BLOCKS_CRACKED_NETHER_BRICKS = create("blocks/cracked_nether_bricks");

    /**
     * Key for {@code minecraft:blocks/cracked_polished_blackstone_bricks}.
     */
    public static final TypedKey<LootTable> BLOCKS_CRACKED_POLISHED_BLACKSTONE_BRICKS = create("blocks/cracked_polished_blackstone_bricks");

    /**
     * Key for {@code minecraft:blocks/cracked_stone_bricks}.
     */
    public static final TypedKey<LootTable> BLOCKS_CRACKED_STONE_BRICKS = create("blocks/cracked_stone_bricks");

    /**
     * Key for {@code minecraft:blocks/crafter}.
     */
    public static final TypedKey<LootTable> BLOCKS_CRAFTER = create("blocks/crafter");

    /**
     * Key for {@code minecraft:blocks/crafting_table}.
     */
    public static final TypedKey<LootTable> BLOCKS_CRAFTING_TABLE = create("blocks/crafting_table");

    /**
     * Key for {@code minecraft:blocks/creaking_heart}.
     */
    public static final TypedKey<LootTable> BLOCKS_CREAKING_HEART = create("blocks/creaking_heart");

    /**
     * Key for {@code minecraft:blocks/creeper_head}.
     */
    public static final TypedKey<LootTable> BLOCKS_CREEPER_HEAD = create("blocks/creeper_head");

    /**
     * Key for {@code minecraft:blocks/crimson_button}.
     */
    public static final TypedKey<LootTable> BLOCKS_CRIMSON_BUTTON = create("blocks/crimson_button");

    /**
     * Key for {@code minecraft:blocks/crimson_door}.
     */
    public static final TypedKey<LootTable> BLOCKS_CRIMSON_DOOR = create("blocks/crimson_door");

    /**
     * Key for {@code minecraft:blocks/crimson_fence}.
     */
    public static final TypedKey<LootTable> BLOCKS_CRIMSON_FENCE = create("blocks/crimson_fence");

    /**
     * Key for {@code minecraft:blocks/crimson_fence_gate}.
     */
    public static final TypedKey<LootTable> BLOCKS_CRIMSON_FENCE_GATE = create("blocks/crimson_fence_gate");

    /**
     * Key for {@code minecraft:blocks/crimson_fungus}.
     */
    public static final TypedKey<LootTable> BLOCKS_CRIMSON_FUNGUS = create("blocks/crimson_fungus");

    /**
     * Key for {@code minecraft:blocks/crimson_hanging_sign}.
     */
    public static final TypedKey<LootTable> BLOCKS_CRIMSON_HANGING_SIGN = create("blocks/crimson_hanging_sign");

    /**
     * Key for {@code minecraft:blocks/crimson_hyphae}.
     */
    public static final TypedKey<LootTable> BLOCKS_CRIMSON_HYPHAE = create("blocks/crimson_hyphae");

    /**
     * Key for {@code minecraft:blocks/crimson_nylium}.
     */
    public static final TypedKey<LootTable> BLOCKS_CRIMSON_NYLIUM = create("blocks/crimson_nylium");

    /**
     * Key for {@code minecraft:blocks/crimson_planks}.
     */
    public static final TypedKey<LootTable> BLOCKS_CRIMSON_PLANKS = create("blocks/crimson_planks");

    /**
     * Key for {@code minecraft:blocks/crimson_pressure_plate}.
     */
    public static final TypedKey<LootTable> BLOCKS_CRIMSON_PRESSURE_PLATE = create("blocks/crimson_pressure_plate");

    /**
     * Key for {@code minecraft:blocks/crimson_roots}.
     */
    public static final TypedKey<LootTable> BLOCKS_CRIMSON_ROOTS = create("blocks/crimson_roots");

    /**
     * Key for {@code minecraft:blocks/crimson_shelf}.
     */
    public static final TypedKey<LootTable> BLOCKS_CRIMSON_SHELF = create("blocks/crimson_shelf");

    /**
     * Key for {@code minecraft:blocks/crimson_sign}.
     */
    public static final TypedKey<LootTable> BLOCKS_CRIMSON_SIGN = create("blocks/crimson_sign");

    /**
     * Key for {@code minecraft:blocks/crimson_slab}.
     */
    public static final TypedKey<LootTable> BLOCKS_CRIMSON_SLAB = create("blocks/crimson_slab");

    /**
     * Key for {@code minecraft:blocks/crimson_stairs}.
     */
    public static final TypedKey<LootTable> BLOCKS_CRIMSON_STAIRS = create("blocks/crimson_stairs");

    /**
     * Key for {@code minecraft:blocks/crimson_stem}.
     */
    public static final TypedKey<LootTable> BLOCKS_CRIMSON_STEM = create("blocks/crimson_stem");

    /**
     * Key for {@code minecraft:blocks/crimson_trapdoor}.
     */
    public static final TypedKey<LootTable> BLOCKS_CRIMSON_TRAPDOOR = create("blocks/crimson_trapdoor");

    /**
     * Key for {@code minecraft:blocks/crying_obsidian}.
     */
    public static final TypedKey<LootTable> BLOCKS_CRYING_OBSIDIAN = create("blocks/crying_obsidian");

    /**
     * Key for {@code minecraft:blocks/cut_copper}.
     */
    public static final TypedKey<LootTable> BLOCKS_CUT_COPPER = create("blocks/cut_copper");

    /**
     * Key for {@code minecraft:blocks/cut_copper_slab}.
     */
    public static final TypedKey<LootTable> BLOCKS_CUT_COPPER_SLAB = create("blocks/cut_copper_slab");

    /**
     * Key for {@code minecraft:blocks/cut_copper_stairs}.
     */
    public static final TypedKey<LootTable> BLOCKS_CUT_COPPER_STAIRS = create("blocks/cut_copper_stairs");

    /**
     * Key for {@code minecraft:blocks/cut_red_sandstone}.
     */
    public static final TypedKey<LootTable> BLOCKS_CUT_RED_SANDSTONE = create("blocks/cut_red_sandstone");

    /**
     * Key for {@code minecraft:blocks/cut_red_sandstone_slab}.
     */
    public static final TypedKey<LootTable> BLOCKS_CUT_RED_SANDSTONE_SLAB = create("blocks/cut_red_sandstone_slab");

    /**
     * Key for {@code minecraft:blocks/cut_sandstone}.
     */
    public static final TypedKey<LootTable> BLOCKS_CUT_SANDSTONE = create("blocks/cut_sandstone");

    /**
     * Key for {@code minecraft:blocks/cut_sandstone_slab}.
     */
    public static final TypedKey<LootTable> BLOCKS_CUT_SANDSTONE_SLAB = create("blocks/cut_sandstone_slab");

    /**
     * Key for {@code minecraft:blocks/cyan_banner}.
     */
    public static final TypedKey<LootTable> BLOCKS_CYAN_BANNER = create("blocks/cyan_banner");

    /**
     * Key for {@code minecraft:blocks/cyan_bed}.
     */
    public static final TypedKey<LootTable> BLOCKS_CYAN_BED = create("blocks/cyan_bed");

    /**
     * Key for {@code minecraft:blocks/cyan_candle}.
     */
    public static final TypedKey<LootTable> BLOCKS_CYAN_CANDLE = create("blocks/cyan_candle");

    /**
     * Key for {@code minecraft:blocks/cyan_candle_cake}.
     */
    public static final TypedKey<LootTable> BLOCKS_CYAN_CANDLE_CAKE = create("blocks/cyan_candle_cake");

    /**
     * Key for {@code minecraft:blocks/cyan_carpet}.
     */
    public static final TypedKey<LootTable> BLOCKS_CYAN_CARPET = create("blocks/cyan_carpet");

    /**
     * Key for {@code minecraft:blocks/cyan_concrete}.
     */
    public static final TypedKey<LootTable> BLOCKS_CYAN_CONCRETE = create("blocks/cyan_concrete");

    /**
     * Key for {@code minecraft:blocks/cyan_concrete_powder}.
     */
    public static final TypedKey<LootTable> BLOCKS_CYAN_CONCRETE_POWDER = create("blocks/cyan_concrete_powder");

    /**
     * Key for {@code minecraft:blocks/cyan_concrete_slab}.
     */
    public static final TypedKey<LootTable> BLOCKS_CYAN_CONCRETE_SLAB = create("blocks/cyan_concrete_slab");

    /**
     * Key for {@code minecraft:blocks/cyan_concrete_stairs}.
     */
    public static final TypedKey<LootTable> BLOCKS_CYAN_CONCRETE_STAIRS = create("blocks/cyan_concrete_stairs");

    /**
     * Key for {@code minecraft:blocks/cyan_glazed_terracotta}.
     */
    public static final TypedKey<LootTable> BLOCKS_CYAN_GLAZED_TERRACOTTA = create("blocks/cyan_glazed_terracotta");

    /**
     * Key for {@code minecraft:blocks/cyan_shulker_box}.
     */
    public static final TypedKey<LootTable> BLOCKS_CYAN_SHULKER_BOX = create("blocks/cyan_shulker_box");

    /**
     * Key for {@code minecraft:blocks/cyan_stained_glass}.
     */
    public static final TypedKey<LootTable> BLOCKS_CYAN_STAINED_GLASS = create("blocks/cyan_stained_glass");

    /**
     * Key for {@code minecraft:blocks/cyan_stained_glass_pane}.
     */
    public static final TypedKey<LootTable> BLOCKS_CYAN_STAINED_GLASS_PANE = create("blocks/cyan_stained_glass_pane");

    /**
     * Key for {@code minecraft:blocks/cyan_terracotta}.
     */
    public static final TypedKey<LootTable> BLOCKS_CYAN_TERRACOTTA = create("blocks/cyan_terracotta");

    /**
     * Key for {@code minecraft:blocks/cyan_wool}.
     */
    public static final TypedKey<LootTable> BLOCKS_CYAN_WOOL = create("blocks/cyan_wool");

    /**
     * Key for {@code minecraft:blocks/cyan_wool_slab}.
     */
    public static final TypedKey<LootTable> BLOCKS_CYAN_WOOL_SLAB = create("blocks/cyan_wool_slab");

    /**
     * Key for {@code minecraft:blocks/cyan_wool_stairs}.
     */
    public static final TypedKey<LootTable> BLOCKS_CYAN_WOOL_STAIRS = create("blocks/cyan_wool_stairs");

    /**
     * Key for {@code minecraft:blocks/damaged_anvil}.
     */
    public static final TypedKey<LootTable> BLOCKS_DAMAGED_ANVIL = create("blocks/damaged_anvil");

    /**
     * Key for {@code minecraft:blocks/dandelion}.
     */
    public static final TypedKey<LootTable> BLOCKS_DANDELION = create("blocks/dandelion");

    /**
     * Key for {@code minecraft:blocks/dark_oak_button}.
     */
    public static final TypedKey<LootTable> BLOCKS_DARK_OAK_BUTTON = create("blocks/dark_oak_button");

    /**
     * Key for {@code minecraft:blocks/dark_oak_door}.
     */
    public static final TypedKey<LootTable> BLOCKS_DARK_OAK_DOOR = create("blocks/dark_oak_door");

    /**
     * Key for {@code minecraft:blocks/dark_oak_fence}.
     */
    public static final TypedKey<LootTable> BLOCKS_DARK_OAK_FENCE = create("blocks/dark_oak_fence");

    /**
     * Key for {@code minecraft:blocks/dark_oak_fence_gate}.
     */
    public static final TypedKey<LootTable> BLOCKS_DARK_OAK_FENCE_GATE = create("blocks/dark_oak_fence_gate");

    /**
     * Key for {@code minecraft:blocks/dark_oak_hanging_sign}.
     */
    public static final TypedKey<LootTable> BLOCKS_DARK_OAK_HANGING_SIGN = create("blocks/dark_oak_hanging_sign");

    /**
     * Key for {@code minecraft:blocks/dark_oak_leaves}.
     */
    public static final TypedKey<LootTable> BLOCKS_DARK_OAK_LEAVES = create("blocks/dark_oak_leaves");

    /**
     * Key for {@code minecraft:blocks/dark_oak_log}.
     */
    public static final TypedKey<LootTable> BLOCKS_DARK_OAK_LOG = create("blocks/dark_oak_log");

    /**
     * Key for {@code minecraft:blocks/dark_oak_planks}.
     */
    public static final TypedKey<LootTable> BLOCKS_DARK_OAK_PLANKS = create("blocks/dark_oak_planks");

    /**
     * Key for {@code minecraft:blocks/dark_oak_pressure_plate}.
     */
    public static final TypedKey<LootTable> BLOCKS_DARK_OAK_PRESSURE_PLATE = create("blocks/dark_oak_pressure_plate");

    /**
     * Key for {@code minecraft:blocks/dark_oak_sapling}.
     */
    public static final TypedKey<LootTable> BLOCKS_DARK_OAK_SAPLING = create("blocks/dark_oak_sapling");

    /**
     * Key for {@code minecraft:blocks/dark_oak_shelf}.
     */
    public static final TypedKey<LootTable> BLOCKS_DARK_OAK_SHELF = create("blocks/dark_oak_shelf");

    /**
     * Key for {@code minecraft:blocks/dark_oak_sign}.
     */
    public static final TypedKey<LootTable> BLOCKS_DARK_OAK_SIGN = create("blocks/dark_oak_sign");

    /**
     * Key for {@code minecraft:blocks/dark_oak_slab}.
     */
    public static final TypedKey<LootTable> BLOCKS_DARK_OAK_SLAB = create("blocks/dark_oak_slab");

    /**
     * Key for {@code minecraft:blocks/dark_oak_stairs}.
     */
    public static final TypedKey<LootTable> BLOCKS_DARK_OAK_STAIRS = create("blocks/dark_oak_stairs");

    /**
     * Key for {@code minecraft:blocks/dark_oak_trapdoor}.
     */
    public static final TypedKey<LootTable> BLOCKS_DARK_OAK_TRAPDOOR = create("blocks/dark_oak_trapdoor");

    /**
     * Key for {@code minecraft:blocks/dark_oak_wood}.
     */
    public static final TypedKey<LootTable> BLOCKS_DARK_OAK_WOOD = create("blocks/dark_oak_wood");

    /**
     * Key for {@code minecraft:blocks/dark_prismarine}.
     */
    public static final TypedKey<LootTable> BLOCKS_DARK_PRISMARINE = create("blocks/dark_prismarine");

    /**
     * Key for {@code minecraft:blocks/dark_prismarine_slab}.
     */
    public static final TypedKey<LootTable> BLOCKS_DARK_PRISMARINE_SLAB = create("blocks/dark_prismarine_slab");

    /**
     * Key for {@code minecraft:blocks/dark_prismarine_stairs}.
     */
    public static final TypedKey<LootTable> BLOCKS_DARK_PRISMARINE_STAIRS = create("blocks/dark_prismarine_stairs");

    /**
     * Key for {@code minecraft:blocks/daylight_detector}.
     */
    public static final TypedKey<LootTable> BLOCKS_DAYLIGHT_DETECTOR = create("blocks/daylight_detector");

    /**
     * Key for {@code minecraft:blocks/dead_brain_coral}.
     */
    public static final TypedKey<LootTable> BLOCKS_DEAD_BRAIN_CORAL = create("blocks/dead_brain_coral");

    /**
     * Key for {@code minecraft:blocks/dead_brain_coral_block}.
     */
    public static final TypedKey<LootTable> BLOCKS_DEAD_BRAIN_CORAL_BLOCK = create("blocks/dead_brain_coral_block");

    /**
     * Key for {@code minecraft:blocks/dead_brain_coral_fan}.
     */
    public static final TypedKey<LootTable> BLOCKS_DEAD_BRAIN_CORAL_FAN = create("blocks/dead_brain_coral_fan");

    /**
     * Key for {@code minecraft:blocks/dead_bubble_coral}.
     */
    public static final TypedKey<LootTable> BLOCKS_DEAD_BUBBLE_CORAL = create("blocks/dead_bubble_coral");

    /**
     * Key for {@code minecraft:blocks/dead_bubble_coral_block}.
     */
    public static final TypedKey<LootTable> BLOCKS_DEAD_BUBBLE_CORAL_BLOCK = create("blocks/dead_bubble_coral_block");

    /**
     * Key for {@code minecraft:blocks/dead_bubble_coral_fan}.
     */
    public static final TypedKey<LootTable> BLOCKS_DEAD_BUBBLE_CORAL_FAN = create("blocks/dead_bubble_coral_fan");

    /**
     * Key for {@code minecraft:blocks/dead_bush}.
     */
    public static final TypedKey<LootTable> BLOCKS_DEAD_BUSH = create("blocks/dead_bush");

    /**
     * Key for {@code minecraft:blocks/dead_fire_coral}.
     */
    public static final TypedKey<LootTable> BLOCKS_DEAD_FIRE_CORAL = create("blocks/dead_fire_coral");

    /**
     * Key for {@code minecraft:blocks/dead_fire_coral_block}.
     */
    public static final TypedKey<LootTable> BLOCKS_DEAD_FIRE_CORAL_BLOCK = create("blocks/dead_fire_coral_block");

    /**
     * Key for {@code minecraft:blocks/dead_fire_coral_fan}.
     */
    public static final TypedKey<LootTable> BLOCKS_DEAD_FIRE_CORAL_FAN = create("blocks/dead_fire_coral_fan");

    /**
     * Key for {@code minecraft:blocks/dead_horn_coral}.
     */
    public static final TypedKey<LootTable> BLOCKS_DEAD_HORN_CORAL = create("blocks/dead_horn_coral");

    /**
     * Key for {@code minecraft:blocks/dead_horn_coral_block}.
     */
    public static final TypedKey<LootTable> BLOCKS_DEAD_HORN_CORAL_BLOCK = create("blocks/dead_horn_coral_block");

    /**
     * Key for {@code minecraft:blocks/dead_horn_coral_fan}.
     */
    public static final TypedKey<LootTable> BLOCKS_DEAD_HORN_CORAL_FAN = create("blocks/dead_horn_coral_fan");

    /**
     * Key for {@code minecraft:blocks/dead_tube_coral}.
     */
    public static final TypedKey<LootTable> BLOCKS_DEAD_TUBE_CORAL = create("blocks/dead_tube_coral");

    /**
     * Key for {@code minecraft:blocks/dead_tube_coral_block}.
     */
    public static final TypedKey<LootTable> BLOCKS_DEAD_TUBE_CORAL_BLOCK = create("blocks/dead_tube_coral_block");

    /**
     * Key for {@code minecraft:blocks/dead_tube_coral_fan}.
     */
    public static final TypedKey<LootTable> BLOCKS_DEAD_TUBE_CORAL_FAN = create("blocks/dead_tube_coral_fan");

    /**
     * Key for {@code minecraft:blocks/decorated_pot}.
     */
    public static final TypedKey<LootTable> BLOCKS_DECORATED_POT = create("blocks/decorated_pot");

    /**
     * Key for {@code minecraft:blocks/deepslate}.
     */
    public static final TypedKey<LootTable> BLOCKS_DEEPSLATE = create("blocks/deepslate");

    /**
     * Key for {@code minecraft:blocks/deepslate_brick_slab}.
     */
    public static final TypedKey<LootTable> BLOCKS_DEEPSLATE_BRICK_SLAB = create("blocks/deepslate_brick_slab");

    /**
     * Key for {@code minecraft:blocks/deepslate_brick_stairs}.
     */
    public static final TypedKey<LootTable> BLOCKS_DEEPSLATE_BRICK_STAIRS = create("blocks/deepslate_brick_stairs");

    /**
     * Key for {@code minecraft:blocks/deepslate_brick_wall}.
     */
    public static final TypedKey<LootTable> BLOCKS_DEEPSLATE_BRICK_WALL = create("blocks/deepslate_brick_wall");

    /**
     * Key for {@code minecraft:blocks/deepslate_bricks}.
     */
    public static final TypedKey<LootTable> BLOCKS_DEEPSLATE_BRICKS = create("blocks/deepslate_bricks");

    /**
     * Key for {@code minecraft:blocks/deepslate_coal_ore}.
     */
    public static final TypedKey<LootTable> BLOCKS_DEEPSLATE_COAL_ORE = create("blocks/deepslate_coal_ore");

    /**
     * Key for {@code minecraft:blocks/deepslate_copper_ore}.
     */
    public static final TypedKey<LootTable> BLOCKS_DEEPSLATE_COPPER_ORE = create("blocks/deepslate_copper_ore");

    /**
     * Key for {@code minecraft:blocks/deepslate_diamond_ore}.
     */
    public static final TypedKey<LootTable> BLOCKS_DEEPSLATE_DIAMOND_ORE = create("blocks/deepslate_diamond_ore");

    /**
     * Key for {@code minecraft:blocks/deepslate_emerald_ore}.
     */
    public static final TypedKey<LootTable> BLOCKS_DEEPSLATE_EMERALD_ORE = create("blocks/deepslate_emerald_ore");

    /**
     * Key for {@code minecraft:blocks/deepslate_gold_ore}.
     */
    public static final TypedKey<LootTable> BLOCKS_DEEPSLATE_GOLD_ORE = create("blocks/deepslate_gold_ore");

    /**
     * Key for {@code minecraft:blocks/deepslate_iron_ore}.
     */
    public static final TypedKey<LootTable> BLOCKS_DEEPSLATE_IRON_ORE = create("blocks/deepslate_iron_ore");

    /**
     * Key for {@code minecraft:blocks/deepslate_lapis_ore}.
     */
    public static final TypedKey<LootTable> BLOCKS_DEEPSLATE_LAPIS_ORE = create("blocks/deepslate_lapis_ore");

    /**
     * Key for {@code minecraft:blocks/deepslate_redstone_ore}.
     */
    public static final TypedKey<LootTable> BLOCKS_DEEPSLATE_REDSTONE_ORE = create("blocks/deepslate_redstone_ore");

    /**
     * Key for {@code minecraft:blocks/deepslate_tile_slab}.
     */
    public static final TypedKey<LootTable> BLOCKS_DEEPSLATE_TILE_SLAB = create("blocks/deepslate_tile_slab");

    /**
     * Key for {@code minecraft:blocks/deepslate_tile_stairs}.
     */
    public static final TypedKey<LootTable> BLOCKS_DEEPSLATE_TILE_STAIRS = create("blocks/deepslate_tile_stairs");

    /**
     * Key for {@code minecraft:blocks/deepslate_tile_wall}.
     */
    public static final TypedKey<LootTable> BLOCKS_DEEPSLATE_TILE_WALL = create("blocks/deepslate_tile_wall");

    /**
     * Key for {@code minecraft:blocks/deepslate_tiles}.
     */
    public static final TypedKey<LootTable> BLOCKS_DEEPSLATE_TILES = create("blocks/deepslate_tiles");

    /**
     * Key for {@code minecraft:blocks/detector_rail}.
     */
    public static final TypedKey<LootTable> BLOCKS_DETECTOR_RAIL = create("blocks/detector_rail");

    /**
     * Key for {@code minecraft:blocks/diamond_block}.
     */
    public static final TypedKey<LootTable> BLOCKS_DIAMOND_BLOCK = create("blocks/diamond_block");

    /**
     * Key for {@code minecraft:blocks/diamond_ore}.
     */
    public static final TypedKey<LootTable> BLOCKS_DIAMOND_ORE = create("blocks/diamond_ore");

    /**
     * Key for {@code minecraft:blocks/diorite}.
     */
    public static final TypedKey<LootTable> BLOCKS_DIORITE = create("blocks/diorite");

    /**
     * Key for {@code minecraft:blocks/diorite_slab}.
     */
    public static final TypedKey<LootTable> BLOCKS_DIORITE_SLAB = create("blocks/diorite_slab");

    /**
     * Key for {@code minecraft:blocks/diorite_stairs}.
     */
    public static final TypedKey<LootTable> BLOCKS_DIORITE_STAIRS = create("blocks/diorite_stairs");

    /**
     * Key for {@code minecraft:blocks/diorite_wall}.
     */
    public static final TypedKey<LootTable> BLOCKS_DIORITE_WALL = create("blocks/diorite_wall");

    /**
     * Key for {@code minecraft:blocks/dirt}.
     */
    public static final TypedKey<LootTable> BLOCKS_DIRT = create("blocks/dirt");

    /**
     * Key for {@code minecraft:blocks/dirt_path}.
     */
    public static final TypedKey<LootTable> BLOCKS_DIRT_PATH = create("blocks/dirt_path");

    /**
     * Key for {@code minecraft:blocks/dispenser}.
     */
    public static final TypedKey<LootTable> BLOCKS_DISPENSER = create("blocks/dispenser");

    /**
     * Key for {@code minecraft:blocks/dragon_egg}.
     */
    public static final TypedKey<LootTable> BLOCKS_DRAGON_EGG = create("blocks/dragon_egg");

    /**
     * Key for {@code minecraft:blocks/dragon_head}.
     */
    public static final TypedKey<LootTable> BLOCKS_DRAGON_HEAD = create("blocks/dragon_head");

    /**
     * Key for {@code minecraft:blocks/dried_ghast}.
     */
    public static final TypedKey<LootTable> BLOCKS_DRIED_GHAST = create("blocks/dried_ghast");

    /**
     * Key for {@code minecraft:blocks/dried_kelp_block}.
     */
    public static final TypedKey<LootTable> BLOCKS_DRIED_KELP_BLOCK = create("blocks/dried_kelp_block");

    /**
     * Key for {@code minecraft:blocks/dripstone_block}.
     */
    public static final TypedKey<LootTable> BLOCKS_DRIPSTONE_BLOCK = create("blocks/dripstone_block");

    /**
     * Key for {@code minecraft:blocks/dropper}.
     */
    public static final TypedKey<LootTable> BLOCKS_DROPPER = create("blocks/dropper");

    /**
     * Key for {@code minecraft:blocks/emerald_block}.
     */
    public static final TypedKey<LootTable> BLOCKS_EMERALD_BLOCK = create("blocks/emerald_block");

    /**
     * Key for {@code minecraft:blocks/emerald_ore}.
     */
    public static final TypedKey<LootTable> BLOCKS_EMERALD_ORE = create("blocks/emerald_ore");

    /**
     * Key for {@code minecraft:blocks/enchanting_table}.
     */
    public static final TypedKey<LootTable> BLOCKS_ENCHANTING_TABLE = create("blocks/enchanting_table");

    /**
     * Key for {@code minecraft:blocks/end_rod}.
     */
    public static final TypedKey<LootTable> BLOCKS_END_ROD = create("blocks/end_rod");

    /**
     * Key for {@code minecraft:blocks/end_stone}.
     */
    public static final TypedKey<LootTable> BLOCKS_END_STONE = create("blocks/end_stone");

    /**
     * Key for {@code minecraft:blocks/end_stone_brick_slab}.
     */
    public static final TypedKey<LootTable> BLOCKS_END_STONE_BRICK_SLAB = create("blocks/end_stone_brick_slab");

    /**
     * Key for {@code minecraft:blocks/end_stone_brick_stairs}.
     */
    public static final TypedKey<LootTable> BLOCKS_END_STONE_BRICK_STAIRS = create("blocks/end_stone_brick_stairs");

    /**
     * Key for {@code minecraft:blocks/end_stone_brick_wall}.
     */
    public static final TypedKey<LootTable> BLOCKS_END_STONE_BRICK_WALL = create("blocks/end_stone_brick_wall");

    /**
     * Key for {@code minecraft:blocks/end_stone_bricks}.
     */
    public static final TypedKey<LootTable> BLOCKS_END_STONE_BRICKS = create("blocks/end_stone_bricks");

    /**
     * Key for {@code minecraft:blocks/ender_chest}.
     */
    public static final TypedKey<LootTable> BLOCKS_ENDER_CHEST = create("blocks/ender_chest");

    /**
     * Key for {@code minecraft:blocks/exposed_chiseled_copper}.
     */
    public static final TypedKey<LootTable> BLOCKS_EXPOSED_CHISELED_COPPER = create("blocks/exposed_chiseled_copper");

    /**
     * Key for {@code minecraft:blocks/exposed_copper}.
     */
    public static final TypedKey<LootTable> BLOCKS_EXPOSED_COPPER = create("blocks/exposed_copper");

    /**
     * Key for {@code minecraft:blocks/exposed_copper_bars}.
     */
    public static final TypedKey<LootTable> BLOCKS_EXPOSED_COPPER_BARS = create("blocks/exposed_copper_bars");

    /**
     * Key for {@code minecraft:blocks/exposed_copper_bulb}.
     */
    public static final TypedKey<LootTable> BLOCKS_EXPOSED_COPPER_BULB = create("blocks/exposed_copper_bulb");

    /**
     * Key for {@code minecraft:blocks/exposed_copper_chain}.
     */
    public static final TypedKey<LootTable> BLOCKS_EXPOSED_COPPER_CHAIN = create("blocks/exposed_copper_chain");

    /**
     * Key for {@code minecraft:blocks/exposed_copper_chest}.
     */
    public static final TypedKey<LootTable> BLOCKS_EXPOSED_COPPER_CHEST = create("blocks/exposed_copper_chest");

    /**
     * Key for {@code minecraft:blocks/exposed_copper_door}.
     */
    public static final TypedKey<LootTable> BLOCKS_EXPOSED_COPPER_DOOR = create("blocks/exposed_copper_door");

    /**
     * Key for {@code minecraft:blocks/exposed_copper_golem_statue}.
     */
    public static final TypedKey<LootTable> BLOCKS_EXPOSED_COPPER_GOLEM_STATUE = create("blocks/exposed_copper_golem_statue");

    /**
     * Key for {@code minecraft:blocks/exposed_copper_grate}.
     */
    public static final TypedKey<LootTable> BLOCKS_EXPOSED_COPPER_GRATE = create("blocks/exposed_copper_grate");

    /**
     * Key for {@code minecraft:blocks/exposed_copper_lantern}.
     */
    public static final TypedKey<LootTable> BLOCKS_EXPOSED_COPPER_LANTERN = create("blocks/exposed_copper_lantern");

    /**
     * Key for {@code minecraft:blocks/exposed_copper_trapdoor}.
     */
    public static final TypedKey<LootTable> BLOCKS_EXPOSED_COPPER_TRAPDOOR = create("blocks/exposed_copper_trapdoor");

    /**
     * Key for {@code minecraft:blocks/exposed_cut_copper}.
     */
    public static final TypedKey<LootTable> BLOCKS_EXPOSED_CUT_COPPER = create("blocks/exposed_cut_copper");

    /**
     * Key for {@code minecraft:blocks/exposed_cut_copper_slab}.
     */
    public static final TypedKey<LootTable> BLOCKS_EXPOSED_CUT_COPPER_SLAB = create("blocks/exposed_cut_copper_slab");

    /**
     * Key for {@code minecraft:blocks/exposed_cut_copper_stairs}.
     */
    public static final TypedKey<LootTable> BLOCKS_EXPOSED_CUT_COPPER_STAIRS = create("blocks/exposed_cut_copper_stairs");

    /**
     * Key for {@code minecraft:blocks/exposed_lightning_rod}.
     */
    public static final TypedKey<LootTable> BLOCKS_EXPOSED_LIGHTNING_ROD = create("blocks/exposed_lightning_rod");

    /**
     * Key for {@code minecraft:blocks/farmland}.
     */
    public static final TypedKey<LootTable> BLOCKS_FARMLAND = create("blocks/farmland");

    /**
     * Key for {@code minecraft:blocks/fern}.
     */
    public static final TypedKey<LootTable> BLOCKS_FERN = create("blocks/fern");

    /**
     * Key for {@code minecraft:blocks/fire}.
     */
    public static final TypedKey<LootTable> BLOCKS_FIRE = create("blocks/fire");

    /**
     * Key for {@code minecraft:blocks/fire_coral}.
     */
    public static final TypedKey<LootTable> BLOCKS_FIRE_CORAL = create("blocks/fire_coral");

    /**
     * Key for {@code minecraft:blocks/fire_coral_block}.
     */
    public static final TypedKey<LootTable> BLOCKS_FIRE_CORAL_BLOCK = create("blocks/fire_coral_block");

    /**
     * Key for {@code minecraft:blocks/fire_coral_fan}.
     */
    public static final TypedKey<LootTable> BLOCKS_FIRE_CORAL_FAN = create("blocks/fire_coral_fan");

    /**
     * Key for {@code minecraft:blocks/firefly_bush}.
     */
    public static final TypedKey<LootTable> BLOCKS_FIREFLY_BUSH = create("blocks/firefly_bush");

    /**
     * Key for {@code minecraft:blocks/fletching_table}.
     */
    public static final TypedKey<LootTable> BLOCKS_FLETCHING_TABLE = create("blocks/fletching_table");

    /**
     * Key for {@code minecraft:blocks/flower_pot}.
     */
    public static final TypedKey<LootTable> BLOCKS_FLOWER_POT = create("blocks/flower_pot");

    /**
     * Key for {@code minecraft:blocks/flowering_azalea}.
     */
    public static final TypedKey<LootTable> BLOCKS_FLOWERING_AZALEA = create("blocks/flowering_azalea");

    /**
     * Key for {@code minecraft:blocks/flowering_azalea_leaves}.
     */
    public static final TypedKey<LootTable> BLOCKS_FLOWERING_AZALEA_LEAVES = create("blocks/flowering_azalea_leaves");

    /**
     * Key for {@code minecraft:blocks/frogspawn}.
     */
    public static final TypedKey<LootTable> BLOCKS_FROGSPAWN = create("blocks/frogspawn");

    /**
     * Key for {@code minecraft:blocks/frosted_ice}.
     */
    public static final TypedKey<LootTable> BLOCKS_FROSTED_ICE = create("blocks/frosted_ice");

    /**
     * Key for {@code minecraft:blocks/furnace}.
     */
    public static final TypedKey<LootTable> BLOCKS_FURNACE = create("blocks/furnace");

    /**
     * Key for {@code minecraft:blocks/gilded_blackstone}.
     */
    public static final TypedKey<LootTable> BLOCKS_GILDED_BLACKSTONE = create("blocks/gilded_blackstone");

    /**
     * Key for {@code minecraft:blocks/glass}.
     */
    public static final TypedKey<LootTable> BLOCKS_GLASS = create("blocks/glass");

    /**
     * Key for {@code minecraft:blocks/glass_pane}.
     */
    public static final TypedKey<LootTable> BLOCKS_GLASS_PANE = create("blocks/glass_pane");

    /**
     * Key for {@code minecraft:blocks/glow_lichen}.
     */
    public static final TypedKey<LootTable> BLOCKS_GLOW_LICHEN = create("blocks/glow_lichen");

    /**
     * Key for {@code minecraft:blocks/glowstone}.
     */
    public static final TypedKey<LootTable> BLOCKS_GLOWSTONE = create("blocks/glowstone");

    /**
     * Key for {@code minecraft:blocks/gold_block}.
     */
    public static final TypedKey<LootTable> BLOCKS_GOLD_BLOCK = create("blocks/gold_block");

    /**
     * Key for {@code minecraft:blocks/gold_ore}.
     */
    public static final TypedKey<LootTable> BLOCKS_GOLD_ORE = create("blocks/gold_ore");

    /**
     * Key for {@code minecraft:blocks/golden_dandelion}.
     */
    public static final TypedKey<LootTable> BLOCKS_GOLDEN_DANDELION = create("blocks/golden_dandelion");

    /**
     * Key for {@code minecraft:blocks/granite}.
     */
    public static final TypedKey<LootTable> BLOCKS_GRANITE = create("blocks/granite");

    /**
     * Key for {@code minecraft:blocks/granite_slab}.
     */
    public static final TypedKey<LootTable> BLOCKS_GRANITE_SLAB = create("blocks/granite_slab");

    /**
     * Key for {@code minecraft:blocks/granite_stairs}.
     */
    public static final TypedKey<LootTable> BLOCKS_GRANITE_STAIRS = create("blocks/granite_stairs");

    /**
     * Key for {@code minecraft:blocks/granite_wall}.
     */
    public static final TypedKey<LootTable> BLOCKS_GRANITE_WALL = create("blocks/granite_wall");

    /**
     * Key for {@code minecraft:blocks/grass_block}.
     */
    public static final TypedKey<LootTable> BLOCKS_GRASS_BLOCK = create("blocks/grass_block");

    /**
     * Key for {@code minecraft:blocks/gravel}.
     */
    public static final TypedKey<LootTable> BLOCKS_GRAVEL = create("blocks/gravel");

    /**
     * Key for {@code minecraft:blocks/gray_banner}.
     */
    public static final TypedKey<LootTable> BLOCKS_GRAY_BANNER = create("blocks/gray_banner");

    /**
     * Key for {@code minecraft:blocks/gray_bed}.
     */
    public static final TypedKey<LootTable> BLOCKS_GRAY_BED = create("blocks/gray_bed");

    /**
     * Key for {@code minecraft:blocks/gray_candle}.
     */
    public static final TypedKey<LootTable> BLOCKS_GRAY_CANDLE = create("blocks/gray_candle");

    /**
     * Key for {@code minecraft:blocks/gray_candle_cake}.
     */
    public static final TypedKey<LootTable> BLOCKS_GRAY_CANDLE_CAKE = create("blocks/gray_candle_cake");

    /**
     * Key for {@code minecraft:blocks/gray_carpet}.
     */
    public static final TypedKey<LootTable> BLOCKS_GRAY_CARPET = create("blocks/gray_carpet");

    /**
     * Key for {@code minecraft:blocks/gray_concrete}.
     */
    public static final TypedKey<LootTable> BLOCKS_GRAY_CONCRETE = create("blocks/gray_concrete");

    /**
     * Key for {@code minecraft:blocks/gray_concrete_powder}.
     */
    public static final TypedKey<LootTable> BLOCKS_GRAY_CONCRETE_POWDER = create("blocks/gray_concrete_powder");

    /**
     * Key for {@code minecraft:blocks/gray_concrete_slab}.
     */
    public static final TypedKey<LootTable> BLOCKS_GRAY_CONCRETE_SLAB = create("blocks/gray_concrete_slab");

    /**
     * Key for {@code minecraft:blocks/gray_concrete_stairs}.
     */
    public static final TypedKey<LootTable> BLOCKS_GRAY_CONCRETE_STAIRS = create("blocks/gray_concrete_stairs");

    /**
     * Key for {@code minecraft:blocks/gray_glazed_terracotta}.
     */
    public static final TypedKey<LootTable> BLOCKS_GRAY_GLAZED_TERRACOTTA = create("blocks/gray_glazed_terracotta");

    /**
     * Key for {@code minecraft:blocks/gray_shulker_box}.
     */
    public static final TypedKey<LootTable> BLOCKS_GRAY_SHULKER_BOX = create("blocks/gray_shulker_box");

    /**
     * Key for {@code minecraft:blocks/gray_stained_glass}.
     */
    public static final TypedKey<LootTable> BLOCKS_GRAY_STAINED_GLASS = create("blocks/gray_stained_glass");

    /**
     * Key for {@code minecraft:blocks/gray_stained_glass_pane}.
     */
    public static final TypedKey<LootTable> BLOCKS_GRAY_STAINED_GLASS_PANE = create("blocks/gray_stained_glass_pane");

    /**
     * Key for {@code minecraft:blocks/gray_terracotta}.
     */
    public static final TypedKey<LootTable> BLOCKS_GRAY_TERRACOTTA = create("blocks/gray_terracotta");

    /**
     * Key for {@code minecraft:blocks/gray_wool}.
     */
    public static final TypedKey<LootTable> BLOCKS_GRAY_WOOL = create("blocks/gray_wool");

    /**
     * Key for {@code minecraft:blocks/gray_wool_slab}.
     */
    public static final TypedKey<LootTable> BLOCKS_GRAY_WOOL_SLAB = create("blocks/gray_wool_slab");

    /**
     * Key for {@code minecraft:blocks/gray_wool_stairs}.
     */
    public static final TypedKey<LootTable> BLOCKS_GRAY_WOOL_STAIRS = create("blocks/gray_wool_stairs");

    /**
     * Key for {@code minecraft:blocks/green_banner}.
     */
    public static final TypedKey<LootTable> BLOCKS_GREEN_BANNER = create("blocks/green_banner");

    /**
     * Key for {@code minecraft:blocks/green_bed}.
     */
    public static final TypedKey<LootTable> BLOCKS_GREEN_BED = create("blocks/green_bed");

    /**
     * Key for {@code minecraft:blocks/green_candle}.
     */
    public static final TypedKey<LootTable> BLOCKS_GREEN_CANDLE = create("blocks/green_candle");

    /**
     * Key for {@code minecraft:blocks/green_candle_cake}.
     */
    public static final TypedKey<LootTable> BLOCKS_GREEN_CANDLE_CAKE = create("blocks/green_candle_cake");

    /**
     * Key for {@code minecraft:blocks/green_carpet}.
     */
    public static final TypedKey<LootTable> BLOCKS_GREEN_CARPET = create("blocks/green_carpet");

    /**
     * Key for {@code minecraft:blocks/green_concrete}.
     */
    public static final TypedKey<LootTable> BLOCKS_GREEN_CONCRETE = create("blocks/green_concrete");

    /**
     * Key for {@code minecraft:blocks/green_concrete_powder}.
     */
    public static final TypedKey<LootTable> BLOCKS_GREEN_CONCRETE_POWDER = create("blocks/green_concrete_powder");

    /**
     * Key for {@code minecraft:blocks/green_concrete_slab}.
     */
    public static final TypedKey<LootTable> BLOCKS_GREEN_CONCRETE_SLAB = create("blocks/green_concrete_slab");

    /**
     * Key for {@code minecraft:blocks/green_concrete_stairs}.
     */
    public static final TypedKey<LootTable> BLOCKS_GREEN_CONCRETE_STAIRS = create("blocks/green_concrete_stairs");

    /**
     * Key for {@code minecraft:blocks/green_glazed_terracotta}.
     */
    public static final TypedKey<LootTable> BLOCKS_GREEN_GLAZED_TERRACOTTA = create("blocks/green_glazed_terracotta");

    /**
     * Key for {@code minecraft:blocks/green_shulker_box}.
     */
    public static final TypedKey<LootTable> BLOCKS_GREEN_SHULKER_BOX = create("blocks/green_shulker_box");

    /**
     * Key for {@code minecraft:blocks/green_stained_glass}.
     */
    public static final TypedKey<LootTable> BLOCKS_GREEN_STAINED_GLASS = create("blocks/green_stained_glass");

    /**
     * Key for {@code minecraft:blocks/green_stained_glass_pane}.
     */
    public static final TypedKey<LootTable> BLOCKS_GREEN_STAINED_GLASS_PANE = create("blocks/green_stained_glass_pane");

    /**
     * Key for {@code minecraft:blocks/green_terracotta}.
     */
    public static final TypedKey<LootTable> BLOCKS_GREEN_TERRACOTTA = create("blocks/green_terracotta");

    /**
     * Key for {@code minecraft:blocks/green_wool}.
     */
    public static final TypedKey<LootTable> BLOCKS_GREEN_WOOL = create("blocks/green_wool");

    /**
     * Key for {@code minecraft:blocks/green_wool_slab}.
     */
    public static final TypedKey<LootTable> BLOCKS_GREEN_WOOL_SLAB = create("blocks/green_wool_slab");

    /**
     * Key for {@code minecraft:blocks/green_wool_stairs}.
     */
    public static final TypedKey<LootTable> BLOCKS_GREEN_WOOL_STAIRS = create("blocks/green_wool_stairs");

    /**
     * Key for {@code minecraft:blocks/grindstone}.
     */
    public static final TypedKey<LootTable> BLOCKS_GRINDSTONE = create("blocks/grindstone");

    /**
     * Key for {@code minecraft:blocks/hanging_roots}.
     */
    public static final TypedKey<LootTable> BLOCKS_HANGING_ROOTS = create("blocks/hanging_roots");

    /**
     * Key for {@code minecraft:blocks/hay_block}.
     */
    public static final TypedKey<LootTable> BLOCKS_HAY_BLOCK = create("blocks/hay_block");

    /**
     * Key for {@code minecraft:blocks/heavy_core}.
     */
    public static final TypedKey<LootTable> BLOCKS_HEAVY_CORE = create("blocks/heavy_core");

    /**
     * Key for {@code minecraft:blocks/heavy_weighted_pressure_plate}.
     */
    public static final TypedKey<LootTable> BLOCKS_HEAVY_WEIGHTED_PRESSURE_PLATE = create("blocks/heavy_weighted_pressure_plate");

    /**
     * Key for {@code minecraft:blocks/honey_block}.
     */
    public static final TypedKey<LootTable> BLOCKS_HONEY_BLOCK = create("blocks/honey_block");

    /**
     * Key for {@code minecraft:blocks/honeycomb_block}.
     */
    public static final TypedKey<LootTable> BLOCKS_HONEYCOMB_BLOCK = create("blocks/honeycomb_block");

    /**
     * Key for {@code minecraft:blocks/hopper}.
     */
    public static final TypedKey<LootTable> BLOCKS_HOPPER = create("blocks/hopper");

    /**
     * Key for {@code minecraft:blocks/horn_coral}.
     */
    public static final TypedKey<LootTable> BLOCKS_HORN_CORAL = create("blocks/horn_coral");

    /**
     * Key for {@code minecraft:blocks/horn_coral_block}.
     */
    public static final TypedKey<LootTable> BLOCKS_HORN_CORAL_BLOCK = create("blocks/horn_coral_block");

    /**
     * Key for {@code minecraft:blocks/horn_coral_fan}.
     */
    public static final TypedKey<LootTable> BLOCKS_HORN_CORAL_FAN = create("blocks/horn_coral_fan");

    /**
     * Key for {@code minecraft:blocks/ice}.
     */
    public static final TypedKey<LootTable> BLOCKS_ICE = create("blocks/ice");

    /**
     * Key for {@code minecraft:blocks/ice_crystal}.
     */
    public static final TypedKey<LootTable> BLOCKS_ICE_CRYSTAL = create("blocks/ice_crystal");

    /**
     * Key for {@code minecraft:blocks/icicle}.
     */
    public static final TypedKey<LootTable> BLOCKS_ICICLE = create("blocks/icicle");

    /**
     * Key for {@code minecraft:blocks/infested_chiseled_stone_bricks}.
     */
    public static final TypedKey<LootTable> BLOCKS_INFESTED_CHISELED_STONE_BRICKS = create("blocks/infested_chiseled_stone_bricks");

    /**
     * Key for {@code minecraft:blocks/infested_cobblestone}.
     */
    public static final TypedKey<LootTable> BLOCKS_INFESTED_COBBLESTONE = create("blocks/infested_cobblestone");

    /**
     * Key for {@code minecraft:blocks/infested_cracked_stone_bricks}.
     */
    public static final TypedKey<LootTable> BLOCKS_INFESTED_CRACKED_STONE_BRICKS = create("blocks/infested_cracked_stone_bricks");

    /**
     * Key for {@code minecraft:blocks/infested_deepslate}.
     */
    public static final TypedKey<LootTable> BLOCKS_INFESTED_DEEPSLATE = create("blocks/infested_deepslate");

    /**
     * Key for {@code minecraft:blocks/infested_mossy_stone_bricks}.
     */
    public static final TypedKey<LootTable> BLOCKS_INFESTED_MOSSY_STONE_BRICKS = create("blocks/infested_mossy_stone_bricks");

    /**
     * Key for {@code minecraft:blocks/infested_stone}.
     */
    public static final TypedKey<LootTable> BLOCKS_INFESTED_STONE = create("blocks/infested_stone");

    /**
     * Key for {@code minecraft:blocks/infested_stone_bricks}.
     */
    public static final TypedKey<LootTable> BLOCKS_INFESTED_STONE_BRICKS = create("blocks/infested_stone_bricks");

    /**
     * Key for {@code minecraft:blocks/iron_bars}.
     */
    public static final TypedKey<LootTable> BLOCKS_IRON_BARS = create("blocks/iron_bars");

    /**
     * Key for {@code minecraft:blocks/iron_block}.
     */
    public static final TypedKey<LootTable> BLOCKS_IRON_BLOCK = create("blocks/iron_block");

    /**
     * Key for {@code minecraft:blocks/iron_chain}.
     */
    public static final TypedKey<LootTable> BLOCKS_IRON_CHAIN = create("blocks/iron_chain");

    /**
     * Key for {@code minecraft:blocks/iron_door}.
     */
    public static final TypedKey<LootTable> BLOCKS_IRON_DOOR = create("blocks/iron_door");

    /**
     * Key for {@code minecraft:blocks/iron_ore}.
     */
    public static final TypedKey<LootTable> BLOCKS_IRON_ORE = create("blocks/iron_ore");

    /**
     * Key for {@code minecraft:blocks/iron_trapdoor}.
     */
    public static final TypedKey<LootTable> BLOCKS_IRON_TRAPDOOR = create("blocks/iron_trapdoor");

    /**
     * Key for {@code minecraft:blocks/jack_o_lantern}.
     */
    public static final TypedKey<LootTable> BLOCKS_JACK_O_LANTERN = create("blocks/jack_o_lantern");

    /**
     * Key for {@code minecraft:blocks/jukebox}.
     */
    public static final TypedKey<LootTable> BLOCKS_JUKEBOX = create("blocks/jukebox");

    /**
     * Key for {@code minecraft:blocks/jungle_button}.
     */
    public static final TypedKey<LootTable> BLOCKS_JUNGLE_BUTTON = create("blocks/jungle_button");

    /**
     * Key for {@code minecraft:blocks/jungle_door}.
     */
    public static final TypedKey<LootTable> BLOCKS_JUNGLE_DOOR = create("blocks/jungle_door");

    /**
     * Key for {@code minecraft:blocks/jungle_fence}.
     */
    public static final TypedKey<LootTable> BLOCKS_JUNGLE_FENCE = create("blocks/jungle_fence");

    /**
     * Key for {@code minecraft:blocks/jungle_fence_gate}.
     */
    public static final TypedKey<LootTable> BLOCKS_JUNGLE_FENCE_GATE = create("blocks/jungle_fence_gate");

    /**
     * Key for {@code minecraft:blocks/jungle_hanging_sign}.
     */
    public static final TypedKey<LootTable> BLOCKS_JUNGLE_HANGING_SIGN = create("blocks/jungle_hanging_sign");

    /**
     * Key for {@code minecraft:blocks/jungle_leaves}.
     */
    public static final TypedKey<LootTable> BLOCKS_JUNGLE_LEAVES = create("blocks/jungle_leaves");

    /**
     * Key for {@code minecraft:blocks/jungle_log}.
     */
    public static final TypedKey<LootTable> BLOCKS_JUNGLE_LOG = create("blocks/jungle_log");

    /**
     * Key for {@code minecraft:blocks/jungle_planks}.
     */
    public static final TypedKey<LootTable> BLOCKS_JUNGLE_PLANKS = create("blocks/jungle_planks");

    /**
     * Key for {@code minecraft:blocks/jungle_pressure_plate}.
     */
    public static final TypedKey<LootTable> BLOCKS_JUNGLE_PRESSURE_PLATE = create("blocks/jungle_pressure_plate");

    /**
     * Key for {@code minecraft:blocks/jungle_sapling}.
     */
    public static final TypedKey<LootTable> BLOCKS_JUNGLE_SAPLING = create("blocks/jungle_sapling");

    /**
     * Key for {@code minecraft:blocks/jungle_shelf}.
     */
    public static final TypedKey<LootTable> BLOCKS_JUNGLE_SHELF = create("blocks/jungle_shelf");

    /**
     * Key for {@code minecraft:blocks/jungle_sign}.
     */
    public static final TypedKey<LootTable> BLOCKS_JUNGLE_SIGN = create("blocks/jungle_sign");

    /**
     * Key for {@code minecraft:blocks/jungle_slab}.
     */
    public static final TypedKey<LootTable> BLOCKS_JUNGLE_SLAB = create("blocks/jungle_slab");

    /**
     * Key for {@code minecraft:blocks/jungle_stairs}.
     */
    public static final TypedKey<LootTable> BLOCKS_JUNGLE_STAIRS = create("blocks/jungle_stairs");

    /**
     * Key for {@code minecraft:blocks/jungle_trapdoor}.
     */
    public static final TypedKey<LootTable> BLOCKS_JUNGLE_TRAPDOOR = create("blocks/jungle_trapdoor");

    /**
     * Key for {@code minecraft:blocks/jungle_wood}.
     */
    public static final TypedKey<LootTable> BLOCKS_JUNGLE_WOOD = create("blocks/jungle_wood");

    /**
     * Key for {@code minecraft:blocks/kelp}.
     */
    public static final TypedKey<LootTable> BLOCKS_KELP = create("blocks/kelp");

    /**
     * Key for {@code minecraft:blocks/kelp_plant}.
     */
    public static final TypedKey<LootTable> BLOCKS_KELP_PLANT = create("blocks/kelp_plant");

    /**
     * Key for {@code minecraft:blocks/ladder}.
     */
    public static final TypedKey<LootTable> BLOCKS_LADDER = create("blocks/ladder");

    /**
     * Key for {@code minecraft:blocks/lantern}.
     */
    public static final TypedKey<LootTable> BLOCKS_LANTERN = create("blocks/lantern");

    /**
     * Key for {@code minecraft:blocks/lapis_block}.
     */
    public static final TypedKey<LootTable> BLOCKS_LAPIS_BLOCK = create("blocks/lapis_block");

    /**
     * Key for {@code minecraft:blocks/lapis_ore}.
     */
    public static final TypedKey<LootTable> BLOCKS_LAPIS_ORE = create("blocks/lapis_ore");

    /**
     * Key for {@code minecraft:blocks/large_amethyst_bud}.
     */
    public static final TypedKey<LootTable> BLOCKS_LARGE_AMETHYST_BUD = create("blocks/large_amethyst_bud");

    /**
     * Key for {@code minecraft:blocks/large_fern}.
     */
    public static final TypedKey<LootTable> BLOCKS_LARGE_FERN = create("blocks/large_fern");

    /**
     * Key for {@code minecraft:blocks/lava_cauldron}.
     */
    public static final TypedKey<LootTable> BLOCKS_LAVA_CAULDRON = create("blocks/lava_cauldron");

    /**
     * Key for {@code minecraft:blocks/leaf_litter}.
     */
    public static final TypedKey<LootTable> BLOCKS_LEAF_LITTER = create("blocks/leaf_litter");

    /**
     * Key for {@code minecraft:blocks/lectern}.
     */
    public static final TypedKey<LootTable> BLOCKS_LECTERN = create("blocks/lectern");

    /**
     * Key for {@code minecraft:blocks/lever}.
     */
    public static final TypedKey<LootTable> BLOCKS_LEVER = create("blocks/lever");

    /**
     * Key for {@code minecraft:blocks/light_blue_banner}.
     */
    public static final TypedKey<LootTable> BLOCKS_LIGHT_BLUE_BANNER = create("blocks/light_blue_banner");

    /**
     * Key for {@code minecraft:blocks/light_blue_bed}.
     */
    public static final TypedKey<LootTable> BLOCKS_LIGHT_BLUE_BED = create("blocks/light_blue_bed");

    /**
     * Key for {@code minecraft:blocks/light_blue_candle}.
     */
    public static final TypedKey<LootTable> BLOCKS_LIGHT_BLUE_CANDLE = create("blocks/light_blue_candle");

    /**
     * Key for {@code minecraft:blocks/light_blue_candle_cake}.
     */
    public static final TypedKey<LootTable> BLOCKS_LIGHT_BLUE_CANDLE_CAKE = create("blocks/light_blue_candle_cake");

    /**
     * Key for {@code minecraft:blocks/light_blue_carpet}.
     */
    public static final TypedKey<LootTable> BLOCKS_LIGHT_BLUE_CARPET = create("blocks/light_blue_carpet");

    /**
     * Key for {@code minecraft:blocks/light_blue_concrete}.
     */
    public static final TypedKey<LootTable> BLOCKS_LIGHT_BLUE_CONCRETE = create("blocks/light_blue_concrete");

    /**
     * Key for {@code minecraft:blocks/light_blue_concrete_powder}.
     */
    public static final TypedKey<LootTable> BLOCKS_LIGHT_BLUE_CONCRETE_POWDER = create("blocks/light_blue_concrete_powder");

    /**
     * Key for {@code minecraft:blocks/light_blue_concrete_slab}.
     */
    public static final TypedKey<LootTable> BLOCKS_LIGHT_BLUE_CONCRETE_SLAB = create("blocks/light_blue_concrete_slab");

    /**
     * Key for {@code minecraft:blocks/light_blue_concrete_stairs}.
     */
    public static final TypedKey<LootTable> BLOCKS_LIGHT_BLUE_CONCRETE_STAIRS = create("blocks/light_blue_concrete_stairs");

    /**
     * Key for {@code minecraft:blocks/light_blue_glazed_terracotta}.
     */
    public static final TypedKey<LootTable> BLOCKS_LIGHT_BLUE_GLAZED_TERRACOTTA = create("blocks/light_blue_glazed_terracotta");

    /**
     * Key for {@code minecraft:blocks/light_blue_shulker_box}.
     */
    public static final TypedKey<LootTable> BLOCKS_LIGHT_BLUE_SHULKER_BOX = create("blocks/light_blue_shulker_box");

    /**
     * Key for {@code minecraft:blocks/light_blue_stained_glass}.
     */
    public static final TypedKey<LootTable> BLOCKS_LIGHT_BLUE_STAINED_GLASS = create("blocks/light_blue_stained_glass");

    /**
     * Key for {@code minecraft:blocks/light_blue_stained_glass_pane}.
     */
    public static final TypedKey<LootTable> BLOCKS_LIGHT_BLUE_STAINED_GLASS_PANE = create("blocks/light_blue_stained_glass_pane");

    /**
     * Key for {@code minecraft:blocks/light_blue_terracotta}.
     */
    public static final TypedKey<LootTable> BLOCKS_LIGHT_BLUE_TERRACOTTA = create("blocks/light_blue_terracotta");

    /**
     * Key for {@code minecraft:blocks/light_blue_wool}.
     */
    public static final TypedKey<LootTable> BLOCKS_LIGHT_BLUE_WOOL = create("blocks/light_blue_wool");

    /**
     * Key for {@code minecraft:blocks/light_blue_wool_slab}.
     */
    public static final TypedKey<LootTable> BLOCKS_LIGHT_BLUE_WOOL_SLAB = create("blocks/light_blue_wool_slab");

    /**
     * Key for {@code minecraft:blocks/light_blue_wool_stairs}.
     */
    public static final TypedKey<LootTable> BLOCKS_LIGHT_BLUE_WOOL_STAIRS = create("blocks/light_blue_wool_stairs");

    /**
     * Key for {@code minecraft:blocks/light_gray_banner}.
     */
    public static final TypedKey<LootTable> BLOCKS_LIGHT_GRAY_BANNER = create("blocks/light_gray_banner");

    /**
     * Key for {@code minecraft:blocks/light_gray_bed}.
     */
    public static final TypedKey<LootTable> BLOCKS_LIGHT_GRAY_BED = create("blocks/light_gray_bed");

    /**
     * Key for {@code minecraft:blocks/light_gray_candle}.
     */
    public static final TypedKey<LootTable> BLOCKS_LIGHT_GRAY_CANDLE = create("blocks/light_gray_candle");

    /**
     * Key for {@code minecraft:blocks/light_gray_candle_cake}.
     */
    public static final TypedKey<LootTable> BLOCKS_LIGHT_GRAY_CANDLE_CAKE = create("blocks/light_gray_candle_cake");

    /**
     * Key for {@code minecraft:blocks/light_gray_carpet}.
     */
    public static final TypedKey<LootTable> BLOCKS_LIGHT_GRAY_CARPET = create("blocks/light_gray_carpet");

    /**
     * Key for {@code minecraft:blocks/light_gray_concrete}.
     */
    public static final TypedKey<LootTable> BLOCKS_LIGHT_GRAY_CONCRETE = create("blocks/light_gray_concrete");

    /**
     * Key for {@code minecraft:blocks/light_gray_concrete_powder}.
     */
    public static final TypedKey<LootTable> BLOCKS_LIGHT_GRAY_CONCRETE_POWDER = create("blocks/light_gray_concrete_powder");

    /**
     * Key for {@code minecraft:blocks/light_gray_concrete_slab}.
     */
    public static final TypedKey<LootTable> BLOCKS_LIGHT_GRAY_CONCRETE_SLAB = create("blocks/light_gray_concrete_slab");

    /**
     * Key for {@code minecraft:blocks/light_gray_concrete_stairs}.
     */
    public static final TypedKey<LootTable> BLOCKS_LIGHT_GRAY_CONCRETE_STAIRS = create("blocks/light_gray_concrete_stairs");

    /**
     * Key for {@code minecraft:blocks/light_gray_glazed_terracotta}.
     */
    public static final TypedKey<LootTable> BLOCKS_LIGHT_GRAY_GLAZED_TERRACOTTA = create("blocks/light_gray_glazed_terracotta");

    /**
     * Key for {@code minecraft:blocks/light_gray_shulker_box}.
     */
    public static final TypedKey<LootTable> BLOCKS_LIGHT_GRAY_SHULKER_BOX = create("blocks/light_gray_shulker_box");

    /**
     * Key for {@code minecraft:blocks/light_gray_stained_glass}.
     */
    public static final TypedKey<LootTable> BLOCKS_LIGHT_GRAY_STAINED_GLASS = create("blocks/light_gray_stained_glass");

    /**
     * Key for {@code minecraft:blocks/light_gray_stained_glass_pane}.
     */
    public static final TypedKey<LootTable> BLOCKS_LIGHT_GRAY_STAINED_GLASS_PANE = create("blocks/light_gray_stained_glass_pane");

    /**
     * Key for {@code minecraft:blocks/light_gray_terracotta}.
     */
    public static final TypedKey<LootTable> BLOCKS_LIGHT_GRAY_TERRACOTTA = create("blocks/light_gray_terracotta");

    /**
     * Key for {@code minecraft:blocks/light_gray_wool}.
     */
    public static final TypedKey<LootTable> BLOCKS_LIGHT_GRAY_WOOL = create("blocks/light_gray_wool");

    /**
     * Key for {@code minecraft:blocks/light_gray_wool_slab}.
     */
    public static final TypedKey<LootTable> BLOCKS_LIGHT_GRAY_WOOL_SLAB = create("blocks/light_gray_wool_slab");

    /**
     * Key for {@code minecraft:blocks/light_gray_wool_stairs}.
     */
    public static final TypedKey<LootTable> BLOCKS_LIGHT_GRAY_WOOL_STAIRS = create("blocks/light_gray_wool_stairs");

    /**
     * Key for {@code minecraft:blocks/light_weighted_pressure_plate}.
     */
    public static final TypedKey<LootTable> BLOCKS_LIGHT_WEIGHTED_PRESSURE_PLATE = create("blocks/light_weighted_pressure_plate");

    /**
     * Key for {@code minecraft:blocks/lightning_rod}.
     */
    public static final TypedKey<LootTable> BLOCKS_LIGHTNING_ROD = create("blocks/lightning_rod");

    /**
     * Key for {@code minecraft:blocks/lilac}.
     */
    public static final TypedKey<LootTable> BLOCKS_LILAC = create("blocks/lilac");

    /**
     * Key for {@code minecraft:blocks/lily_of_the_valley}.
     */
    public static final TypedKey<LootTable> BLOCKS_LILY_OF_THE_VALLEY = create("blocks/lily_of_the_valley");

    /**
     * Key for {@code minecraft:blocks/lily_pad}.
     */
    public static final TypedKey<LootTable> BLOCKS_LILY_PAD = create("blocks/lily_pad");

    /**
     * Key for {@code minecraft:blocks/lime_banner}.
     */
    public static final TypedKey<LootTable> BLOCKS_LIME_BANNER = create("blocks/lime_banner");

    /**
     * Key for {@code minecraft:blocks/lime_bed}.
     */
    public static final TypedKey<LootTable> BLOCKS_LIME_BED = create("blocks/lime_bed");

    /**
     * Key for {@code minecraft:blocks/lime_candle}.
     */
    public static final TypedKey<LootTable> BLOCKS_LIME_CANDLE = create("blocks/lime_candle");

    /**
     * Key for {@code minecraft:blocks/lime_candle_cake}.
     */
    public static final TypedKey<LootTable> BLOCKS_LIME_CANDLE_CAKE = create("blocks/lime_candle_cake");

    /**
     * Key for {@code minecraft:blocks/lime_carpet}.
     */
    public static final TypedKey<LootTable> BLOCKS_LIME_CARPET = create("blocks/lime_carpet");

    /**
     * Key for {@code minecraft:blocks/lime_concrete}.
     */
    public static final TypedKey<LootTable> BLOCKS_LIME_CONCRETE = create("blocks/lime_concrete");

    /**
     * Key for {@code minecraft:blocks/lime_concrete_powder}.
     */
    public static final TypedKey<LootTable> BLOCKS_LIME_CONCRETE_POWDER = create("blocks/lime_concrete_powder");

    /**
     * Key for {@code minecraft:blocks/lime_concrete_slab}.
     */
    public static final TypedKey<LootTable> BLOCKS_LIME_CONCRETE_SLAB = create("blocks/lime_concrete_slab");

    /**
     * Key for {@code minecraft:blocks/lime_concrete_stairs}.
     */
    public static final TypedKey<LootTable> BLOCKS_LIME_CONCRETE_STAIRS = create("blocks/lime_concrete_stairs");

    /**
     * Key for {@code minecraft:blocks/lime_glazed_terracotta}.
     */
    public static final TypedKey<LootTable> BLOCKS_LIME_GLAZED_TERRACOTTA = create("blocks/lime_glazed_terracotta");

    /**
     * Key for {@code minecraft:blocks/lime_shulker_box}.
     */
    public static final TypedKey<LootTable> BLOCKS_LIME_SHULKER_BOX = create("blocks/lime_shulker_box");

    /**
     * Key for {@code minecraft:blocks/lime_stained_glass}.
     */
    public static final TypedKey<LootTable> BLOCKS_LIME_STAINED_GLASS = create("blocks/lime_stained_glass");

    /**
     * Key for {@code minecraft:blocks/lime_stained_glass_pane}.
     */
    public static final TypedKey<LootTable> BLOCKS_LIME_STAINED_GLASS_PANE = create("blocks/lime_stained_glass_pane");

    /**
     * Key for {@code minecraft:blocks/lime_terracotta}.
     */
    public static final TypedKey<LootTable> BLOCKS_LIME_TERRACOTTA = create("blocks/lime_terracotta");

    /**
     * Key for {@code minecraft:blocks/lime_wool}.
     */
    public static final TypedKey<LootTable> BLOCKS_LIME_WOOL = create("blocks/lime_wool");

    /**
     * Key for {@code minecraft:blocks/lime_wool_slab}.
     */
    public static final TypedKey<LootTable> BLOCKS_LIME_WOOL_SLAB = create("blocks/lime_wool_slab");

    /**
     * Key for {@code minecraft:blocks/lime_wool_stairs}.
     */
    public static final TypedKey<LootTable> BLOCKS_LIME_WOOL_STAIRS = create("blocks/lime_wool_stairs");

    /**
     * Key for {@code minecraft:blocks/lodestone}.
     */
    public static final TypedKey<LootTable> BLOCKS_LODESTONE = create("blocks/lodestone");

    /**
     * Key for {@code minecraft:blocks/loom}.
     */
    public static final TypedKey<LootTable> BLOCKS_LOOM = create("blocks/loom");

    /**
     * Key for {@code minecraft:blocks/magenta_banner}.
     */
    public static final TypedKey<LootTable> BLOCKS_MAGENTA_BANNER = create("blocks/magenta_banner");

    /**
     * Key for {@code minecraft:blocks/magenta_bed}.
     */
    public static final TypedKey<LootTable> BLOCKS_MAGENTA_BED = create("blocks/magenta_bed");

    /**
     * Key for {@code minecraft:blocks/magenta_candle}.
     */
    public static final TypedKey<LootTable> BLOCKS_MAGENTA_CANDLE = create("blocks/magenta_candle");

    /**
     * Key for {@code minecraft:blocks/magenta_candle_cake}.
     */
    public static final TypedKey<LootTable> BLOCKS_MAGENTA_CANDLE_CAKE = create("blocks/magenta_candle_cake");

    /**
     * Key for {@code minecraft:blocks/magenta_carpet}.
     */
    public static final TypedKey<LootTable> BLOCKS_MAGENTA_CARPET = create("blocks/magenta_carpet");

    /**
     * Key for {@code minecraft:blocks/magenta_concrete}.
     */
    public static final TypedKey<LootTable> BLOCKS_MAGENTA_CONCRETE = create("blocks/magenta_concrete");

    /**
     * Key for {@code minecraft:blocks/magenta_concrete_powder}.
     */
    public static final TypedKey<LootTable> BLOCKS_MAGENTA_CONCRETE_POWDER = create("blocks/magenta_concrete_powder");

    /**
     * Key for {@code minecraft:blocks/magenta_concrete_slab}.
     */
    public static final TypedKey<LootTable> BLOCKS_MAGENTA_CONCRETE_SLAB = create("blocks/magenta_concrete_slab");

    /**
     * Key for {@code minecraft:blocks/magenta_concrete_stairs}.
     */
    public static final TypedKey<LootTable> BLOCKS_MAGENTA_CONCRETE_STAIRS = create("blocks/magenta_concrete_stairs");

    /**
     * Key for {@code minecraft:blocks/magenta_glazed_terracotta}.
     */
    public static final TypedKey<LootTable> BLOCKS_MAGENTA_GLAZED_TERRACOTTA = create("blocks/magenta_glazed_terracotta");

    /**
     * Key for {@code minecraft:blocks/magenta_shulker_box}.
     */
    public static final TypedKey<LootTable> BLOCKS_MAGENTA_SHULKER_BOX = create("blocks/magenta_shulker_box");

    /**
     * Key for {@code minecraft:blocks/magenta_stained_glass}.
     */
    public static final TypedKey<LootTable> BLOCKS_MAGENTA_STAINED_GLASS = create("blocks/magenta_stained_glass");

    /**
     * Key for {@code minecraft:blocks/magenta_stained_glass_pane}.
     */
    public static final TypedKey<LootTable> BLOCKS_MAGENTA_STAINED_GLASS_PANE = create("blocks/magenta_stained_glass_pane");

    /**
     * Key for {@code minecraft:blocks/magenta_terracotta}.
     */
    public static final TypedKey<LootTable> BLOCKS_MAGENTA_TERRACOTTA = create("blocks/magenta_terracotta");

    /**
     * Key for {@code minecraft:blocks/magenta_wool}.
     */
    public static final TypedKey<LootTable> BLOCKS_MAGENTA_WOOL = create("blocks/magenta_wool");

    /**
     * Key for {@code minecraft:blocks/magenta_wool_slab}.
     */
    public static final TypedKey<LootTable> BLOCKS_MAGENTA_WOOL_SLAB = create("blocks/magenta_wool_slab");

    /**
     * Key for {@code minecraft:blocks/magenta_wool_stairs}.
     */
    public static final TypedKey<LootTable> BLOCKS_MAGENTA_WOOL_STAIRS = create("blocks/magenta_wool_stairs");

    /**
     * Key for {@code minecraft:blocks/magma_block}.
     */
    public static final TypedKey<LootTable> BLOCKS_MAGMA_BLOCK = create("blocks/magma_block");

    /**
     * Key for {@code minecraft:blocks/mangrove_button}.
     */
    public static final TypedKey<LootTable> BLOCKS_MANGROVE_BUTTON = create("blocks/mangrove_button");

    /**
     * Key for {@code minecraft:blocks/mangrove_door}.
     */
    public static final TypedKey<LootTable> BLOCKS_MANGROVE_DOOR = create("blocks/mangrove_door");

    /**
     * Key for {@code minecraft:blocks/mangrove_fence}.
     */
    public static final TypedKey<LootTable> BLOCKS_MANGROVE_FENCE = create("blocks/mangrove_fence");

    /**
     * Key for {@code minecraft:blocks/mangrove_fence_gate}.
     */
    public static final TypedKey<LootTable> BLOCKS_MANGROVE_FENCE_GATE = create("blocks/mangrove_fence_gate");

    /**
     * Key for {@code minecraft:blocks/mangrove_hanging_sign}.
     */
    public static final TypedKey<LootTable> BLOCKS_MANGROVE_HANGING_SIGN = create("blocks/mangrove_hanging_sign");

    /**
     * Key for {@code minecraft:blocks/mangrove_leaves}.
     */
    public static final TypedKey<LootTable> BLOCKS_MANGROVE_LEAVES = create("blocks/mangrove_leaves");

    /**
     * Key for {@code minecraft:blocks/mangrove_log}.
     */
    public static final TypedKey<LootTable> BLOCKS_MANGROVE_LOG = create("blocks/mangrove_log");

    /**
     * Key for {@code minecraft:blocks/mangrove_planks}.
     */
    public static final TypedKey<LootTable> BLOCKS_MANGROVE_PLANKS = create("blocks/mangrove_planks");

    /**
     * Key for {@code minecraft:blocks/mangrove_pressure_plate}.
     */
    public static final TypedKey<LootTable> BLOCKS_MANGROVE_PRESSURE_PLATE = create("blocks/mangrove_pressure_plate");

    /**
     * Key for {@code minecraft:blocks/mangrove_propagule}.
     */
    public static final TypedKey<LootTable> BLOCKS_MANGROVE_PROPAGULE = create("blocks/mangrove_propagule");

    /**
     * Key for {@code minecraft:blocks/mangrove_roots}.
     */
    public static final TypedKey<LootTable> BLOCKS_MANGROVE_ROOTS = create("blocks/mangrove_roots");

    /**
     * Key for {@code minecraft:blocks/mangrove_shelf}.
     */
    public static final TypedKey<LootTable> BLOCKS_MANGROVE_SHELF = create("blocks/mangrove_shelf");

    /**
     * Key for {@code minecraft:blocks/mangrove_sign}.
     */
    public static final TypedKey<LootTable> BLOCKS_MANGROVE_SIGN = create("blocks/mangrove_sign");

    /**
     * Key for {@code minecraft:blocks/mangrove_slab}.
     */
    public static final TypedKey<LootTable> BLOCKS_MANGROVE_SLAB = create("blocks/mangrove_slab");

    /**
     * Key for {@code minecraft:blocks/mangrove_stairs}.
     */
    public static final TypedKey<LootTable> BLOCKS_MANGROVE_STAIRS = create("blocks/mangrove_stairs");

    /**
     * Key for {@code minecraft:blocks/mangrove_trapdoor}.
     */
    public static final TypedKey<LootTable> BLOCKS_MANGROVE_TRAPDOOR = create("blocks/mangrove_trapdoor");

    /**
     * Key for {@code minecraft:blocks/mangrove_wood}.
     */
    public static final TypedKey<LootTable> BLOCKS_MANGROVE_WOOD = create("blocks/mangrove_wood");

    /**
     * Key for {@code minecraft:blocks/medium_amethyst_bud}.
     */
    public static final TypedKey<LootTable> BLOCKS_MEDIUM_AMETHYST_BUD = create("blocks/medium_amethyst_bud");

    /**
     * Key for {@code minecraft:blocks/melon}.
     */
    public static final TypedKey<LootTable> BLOCKS_MELON = create("blocks/melon");

    /**
     * Key for {@code minecraft:blocks/melon_stem}.
     */
    public static final TypedKey<LootTable> BLOCKS_MELON_STEM = create("blocks/melon_stem");

    /**
     * Key for {@code minecraft:blocks/moss_block}.
     */
    public static final TypedKey<LootTable> BLOCKS_MOSS_BLOCK = create("blocks/moss_block");

    /**
     * Key for {@code minecraft:blocks/moss_carpet}.
     */
    public static final TypedKey<LootTable> BLOCKS_MOSS_CARPET = create("blocks/moss_carpet");

    /**
     * Key for {@code minecraft:blocks/mossy_cobblestone}.
     */
    public static final TypedKey<LootTable> BLOCKS_MOSSY_COBBLESTONE = create("blocks/mossy_cobblestone");

    /**
     * Key for {@code minecraft:blocks/mossy_cobblestone_slab}.
     */
    public static final TypedKey<LootTable> BLOCKS_MOSSY_COBBLESTONE_SLAB = create("blocks/mossy_cobblestone_slab");

    /**
     * Key for {@code minecraft:blocks/mossy_cobblestone_stairs}.
     */
    public static final TypedKey<LootTable> BLOCKS_MOSSY_COBBLESTONE_STAIRS = create("blocks/mossy_cobblestone_stairs");

    /**
     * Key for {@code minecraft:blocks/mossy_cobblestone_wall}.
     */
    public static final TypedKey<LootTable> BLOCKS_MOSSY_COBBLESTONE_WALL = create("blocks/mossy_cobblestone_wall");

    /**
     * Key for {@code minecraft:blocks/mossy_stone_brick_slab}.
     */
    public static final TypedKey<LootTable> BLOCKS_MOSSY_STONE_BRICK_SLAB = create("blocks/mossy_stone_brick_slab");

    /**
     * Key for {@code minecraft:blocks/mossy_stone_brick_stairs}.
     */
    public static final TypedKey<LootTable> BLOCKS_MOSSY_STONE_BRICK_STAIRS = create("blocks/mossy_stone_brick_stairs");

    /**
     * Key for {@code minecraft:blocks/mossy_stone_brick_wall}.
     */
    public static final TypedKey<LootTable> BLOCKS_MOSSY_STONE_BRICK_WALL = create("blocks/mossy_stone_brick_wall");

    /**
     * Key for {@code minecraft:blocks/mossy_stone_bricks}.
     */
    public static final TypedKey<LootTable> BLOCKS_MOSSY_STONE_BRICKS = create("blocks/mossy_stone_bricks");

    /**
     * Key for {@code minecraft:blocks/mud}.
     */
    public static final TypedKey<LootTable> BLOCKS_MUD = create("blocks/mud");

    /**
     * Key for {@code minecraft:blocks/mud_brick_slab}.
     */
    public static final TypedKey<LootTable> BLOCKS_MUD_BRICK_SLAB = create("blocks/mud_brick_slab");

    /**
     * Key for {@code minecraft:blocks/mud_brick_stairs}.
     */
    public static final TypedKey<LootTable> BLOCKS_MUD_BRICK_STAIRS = create("blocks/mud_brick_stairs");

    /**
     * Key for {@code minecraft:blocks/mud_brick_wall}.
     */
    public static final TypedKey<LootTable> BLOCKS_MUD_BRICK_WALL = create("blocks/mud_brick_wall");

    /**
     * Key for {@code minecraft:blocks/mud_bricks}.
     */
    public static final TypedKey<LootTable> BLOCKS_MUD_BRICKS = create("blocks/mud_bricks");

    /**
     * Key for {@code minecraft:blocks/muddy_mangrove_roots}.
     */
    public static final TypedKey<LootTable> BLOCKS_MUDDY_MANGROVE_ROOTS = create("blocks/muddy_mangrove_roots");

    /**
     * Key for {@code minecraft:blocks/mushroom_stem}.
     */
    public static final TypedKey<LootTable> BLOCKS_MUSHROOM_STEM = create("blocks/mushroom_stem");

    /**
     * Key for {@code minecraft:blocks/mycelium}.
     */
    public static final TypedKey<LootTable> BLOCKS_MYCELIUM = create("blocks/mycelium");

    /**
     * Key for {@code minecraft:blocks/nether_brick_fence}.
     */
    public static final TypedKey<LootTable> BLOCKS_NETHER_BRICK_FENCE = create("blocks/nether_brick_fence");

    /**
     * Key for {@code minecraft:blocks/nether_brick_slab}.
     */
    public static final TypedKey<LootTable> BLOCKS_NETHER_BRICK_SLAB = create("blocks/nether_brick_slab");

    /**
     * Key for {@code minecraft:blocks/nether_brick_stairs}.
     */
    public static final TypedKey<LootTable> BLOCKS_NETHER_BRICK_STAIRS = create("blocks/nether_brick_stairs");

    /**
     * Key for {@code minecraft:blocks/nether_brick_wall}.
     */
    public static final TypedKey<LootTable> BLOCKS_NETHER_BRICK_WALL = create("blocks/nether_brick_wall");

    /**
     * Key for {@code minecraft:blocks/nether_bricks}.
     */
    public static final TypedKey<LootTable> BLOCKS_NETHER_BRICKS = create("blocks/nether_bricks");

    /**
     * Key for {@code minecraft:blocks/nether_gold_ore}.
     */
    public static final TypedKey<LootTable> BLOCKS_NETHER_GOLD_ORE = create("blocks/nether_gold_ore");

    /**
     * Key for {@code minecraft:blocks/nether_portal}.
     */
    public static final TypedKey<LootTable> BLOCKS_NETHER_PORTAL = create("blocks/nether_portal");

    /**
     * Key for {@code minecraft:blocks/nether_quartz_ore}.
     */
    public static final TypedKey<LootTable> BLOCKS_NETHER_QUARTZ_ORE = create("blocks/nether_quartz_ore");

    /**
     * Key for {@code minecraft:blocks/nether_sprouts}.
     */
    public static final TypedKey<LootTable> BLOCKS_NETHER_SPROUTS = create("blocks/nether_sprouts");

    /**
     * Key for {@code minecraft:blocks/nether_wart}.
     */
    public static final TypedKey<LootTable> BLOCKS_NETHER_WART = create("blocks/nether_wart");

    /**
     * Key for {@code minecraft:blocks/nether_wart_block}.
     */
    public static final TypedKey<LootTable> BLOCKS_NETHER_WART_BLOCK = create("blocks/nether_wart_block");

    /**
     * Key for {@code minecraft:blocks/netherite_block}.
     */
    public static final TypedKey<LootTable> BLOCKS_NETHERITE_BLOCK = create("blocks/netherite_block");

    /**
     * Key for {@code minecraft:blocks/netherrack}.
     */
    public static final TypedKey<LootTable> BLOCKS_NETHERRACK = create("blocks/netherrack");

    /**
     * Key for {@code minecraft:blocks/note_block}.
     */
    public static final TypedKey<LootTable> BLOCKS_NOTE_BLOCK = create("blocks/note_block");

    /**
     * Key for {@code minecraft:blocks/oak_button}.
     */
    public static final TypedKey<LootTable> BLOCKS_OAK_BUTTON = create("blocks/oak_button");

    /**
     * Key for {@code minecraft:blocks/oak_door}.
     */
    public static final TypedKey<LootTable> BLOCKS_OAK_DOOR = create("blocks/oak_door");

    /**
     * Key for {@code minecraft:blocks/oak_fence}.
     */
    public static final TypedKey<LootTable> BLOCKS_OAK_FENCE = create("blocks/oak_fence");

    /**
     * Key for {@code minecraft:blocks/oak_fence_gate}.
     */
    public static final TypedKey<LootTable> BLOCKS_OAK_FENCE_GATE = create("blocks/oak_fence_gate");

    /**
     * Key for {@code minecraft:blocks/oak_hanging_sign}.
     */
    public static final TypedKey<LootTable> BLOCKS_OAK_HANGING_SIGN = create("blocks/oak_hanging_sign");

    /**
     * Key for {@code minecraft:blocks/oak_leaves}.
     */
    public static final TypedKey<LootTable> BLOCKS_OAK_LEAVES = create("blocks/oak_leaves");

    /**
     * Key for {@code minecraft:blocks/oak_log}.
     */
    public static final TypedKey<LootTable> BLOCKS_OAK_LOG = create("blocks/oak_log");

    /**
     * Key for {@code minecraft:blocks/oak_planks}.
     */
    public static final TypedKey<LootTable> BLOCKS_OAK_PLANKS = create("blocks/oak_planks");

    /**
     * Key for {@code minecraft:blocks/oak_pressure_plate}.
     */
    public static final TypedKey<LootTable> BLOCKS_OAK_PRESSURE_PLATE = create("blocks/oak_pressure_plate");

    /**
     * Key for {@code minecraft:blocks/oak_sapling}.
     */
    public static final TypedKey<LootTable> BLOCKS_OAK_SAPLING = create("blocks/oak_sapling");

    /**
     * Key for {@code minecraft:blocks/oak_shelf}.
     */
    public static final TypedKey<LootTable> BLOCKS_OAK_SHELF = create("blocks/oak_shelf");

    /**
     * Key for {@code minecraft:blocks/oak_sign}.
     */
    public static final TypedKey<LootTable> BLOCKS_OAK_SIGN = create("blocks/oak_sign");

    /**
     * Key for {@code minecraft:blocks/oak_slab}.
     */
    public static final TypedKey<LootTable> BLOCKS_OAK_SLAB = create("blocks/oak_slab");

    /**
     * Key for {@code minecraft:blocks/oak_stairs}.
     */
    public static final TypedKey<LootTable> BLOCKS_OAK_STAIRS = create("blocks/oak_stairs");

    /**
     * Key for {@code minecraft:blocks/oak_trapdoor}.
     */
    public static final TypedKey<LootTable> BLOCKS_OAK_TRAPDOOR = create("blocks/oak_trapdoor");

    /**
     * Key for {@code minecraft:blocks/oak_wood}.
     */
    public static final TypedKey<LootTable> BLOCKS_OAK_WOOD = create("blocks/oak_wood");

    /**
     * Key for {@code minecraft:blocks/observer}.
     */
    public static final TypedKey<LootTable> BLOCKS_OBSERVER = create("blocks/observer");

    /**
     * Key for {@code minecraft:blocks/obsidian}.
     */
    public static final TypedKey<LootTable> BLOCKS_OBSIDIAN = create("blocks/obsidian");

    /**
     * Key for {@code minecraft:blocks/ochre_froglight}.
     */
    public static final TypedKey<LootTable> BLOCKS_OCHRE_FROGLIGHT = create("blocks/ochre_froglight");

    /**
     * Key for {@code minecraft:blocks/open_eyeblossom}.
     */
    public static final TypedKey<LootTable> BLOCKS_OPEN_EYEBLOSSOM = create("blocks/open_eyeblossom");

    /**
     * Key for {@code minecraft:blocks/orange_banner}.
     */
    public static final TypedKey<LootTable> BLOCKS_ORANGE_BANNER = create("blocks/orange_banner");

    /**
     * Key for {@code minecraft:blocks/orange_bed}.
     */
    public static final TypedKey<LootTable> BLOCKS_ORANGE_BED = create("blocks/orange_bed");

    /**
     * Key for {@code minecraft:blocks/orange_candle}.
     */
    public static final TypedKey<LootTable> BLOCKS_ORANGE_CANDLE = create("blocks/orange_candle");

    /**
     * Key for {@code minecraft:blocks/orange_candle_cake}.
     */
    public static final TypedKey<LootTable> BLOCKS_ORANGE_CANDLE_CAKE = create("blocks/orange_candle_cake");

    /**
     * Key for {@code minecraft:blocks/orange_carpet}.
     */
    public static final TypedKey<LootTable> BLOCKS_ORANGE_CARPET = create("blocks/orange_carpet");

    /**
     * Key for {@code minecraft:blocks/orange_concrete}.
     */
    public static final TypedKey<LootTable> BLOCKS_ORANGE_CONCRETE = create("blocks/orange_concrete");

    /**
     * Key for {@code minecraft:blocks/orange_concrete_powder}.
     */
    public static final TypedKey<LootTable> BLOCKS_ORANGE_CONCRETE_POWDER = create("blocks/orange_concrete_powder");

    /**
     * Key for {@code minecraft:blocks/orange_concrete_slab}.
     */
    public static final TypedKey<LootTable> BLOCKS_ORANGE_CONCRETE_SLAB = create("blocks/orange_concrete_slab");

    /**
     * Key for {@code minecraft:blocks/orange_concrete_stairs}.
     */
    public static final TypedKey<LootTable> BLOCKS_ORANGE_CONCRETE_STAIRS = create("blocks/orange_concrete_stairs");

    /**
     * Key for {@code minecraft:blocks/orange_glazed_terracotta}.
     */
    public static final TypedKey<LootTable> BLOCKS_ORANGE_GLAZED_TERRACOTTA = create("blocks/orange_glazed_terracotta");

    /**
     * Key for {@code minecraft:blocks/orange_poplar_leaves}.
     */
    public static final TypedKey<LootTable> BLOCKS_ORANGE_POPLAR_LEAVES = create("blocks/orange_poplar_leaves");

    /**
     * Key for {@code minecraft:blocks/orange_shulker_box}.
     */
    public static final TypedKey<LootTable> BLOCKS_ORANGE_SHULKER_BOX = create("blocks/orange_shulker_box");

    /**
     * Key for {@code minecraft:blocks/orange_stained_glass}.
     */
    public static final TypedKey<LootTable> BLOCKS_ORANGE_STAINED_GLASS = create("blocks/orange_stained_glass");

    /**
     * Key for {@code minecraft:blocks/orange_stained_glass_pane}.
     */
    public static final TypedKey<LootTable> BLOCKS_ORANGE_STAINED_GLASS_PANE = create("blocks/orange_stained_glass_pane");

    /**
     * Key for {@code minecraft:blocks/orange_terracotta}.
     */
    public static final TypedKey<LootTable> BLOCKS_ORANGE_TERRACOTTA = create("blocks/orange_terracotta");

    /**
     * Key for {@code minecraft:blocks/orange_tulip}.
     */
    public static final TypedKey<LootTable> BLOCKS_ORANGE_TULIP = create("blocks/orange_tulip");

    /**
     * Key for {@code minecraft:blocks/orange_wool}.
     */
    public static final TypedKey<LootTable> BLOCKS_ORANGE_WOOL = create("blocks/orange_wool");

    /**
     * Key for {@code minecraft:blocks/orange_wool_slab}.
     */
    public static final TypedKey<LootTable> BLOCKS_ORANGE_WOOL_SLAB = create("blocks/orange_wool_slab");

    /**
     * Key for {@code minecraft:blocks/orange_wool_stairs}.
     */
    public static final TypedKey<LootTable> BLOCKS_ORANGE_WOOL_STAIRS = create("blocks/orange_wool_stairs");

    /**
     * Key for {@code minecraft:blocks/oxeye_daisy}.
     */
    public static final TypedKey<LootTable> BLOCKS_OXEYE_DAISY = create("blocks/oxeye_daisy");

    /**
     * Key for {@code minecraft:blocks/oxidized_chiseled_copper}.
     */
    public static final TypedKey<LootTable> BLOCKS_OXIDIZED_CHISELED_COPPER = create("blocks/oxidized_chiseled_copper");

    /**
     * Key for {@code minecraft:blocks/oxidized_copper}.
     */
    public static final TypedKey<LootTable> BLOCKS_OXIDIZED_COPPER = create("blocks/oxidized_copper");

    /**
     * Key for {@code minecraft:blocks/oxidized_copper_bars}.
     */
    public static final TypedKey<LootTable> BLOCKS_OXIDIZED_COPPER_BARS = create("blocks/oxidized_copper_bars");

    /**
     * Key for {@code minecraft:blocks/oxidized_copper_bulb}.
     */
    public static final TypedKey<LootTable> BLOCKS_OXIDIZED_COPPER_BULB = create("blocks/oxidized_copper_bulb");

    /**
     * Key for {@code minecraft:blocks/oxidized_copper_chain}.
     */
    public static final TypedKey<LootTable> BLOCKS_OXIDIZED_COPPER_CHAIN = create("blocks/oxidized_copper_chain");

    /**
     * Key for {@code minecraft:blocks/oxidized_copper_chest}.
     */
    public static final TypedKey<LootTable> BLOCKS_OXIDIZED_COPPER_CHEST = create("blocks/oxidized_copper_chest");

    /**
     * Key for {@code minecraft:blocks/oxidized_copper_door}.
     */
    public static final TypedKey<LootTable> BLOCKS_OXIDIZED_COPPER_DOOR = create("blocks/oxidized_copper_door");

    /**
     * Key for {@code minecraft:blocks/oxidized_copper_golem_statue}.
     */
    public static final TypedKey<LootTable> BLOCKS_OXIDIZED_COPPER_GOLEM_STATUE = create("blocks/oxidized_copper_golem_statue");

    /**
     * Key for {@code minecraft:blocks/oxidized_copper_grate}.
     */
    public static final TypedKey<LootTable> BLOCKS_OXIDIZED_COPPER_GRATE = create("blocks/oxidized_copper_grate");

    /**
     * Key for {@code minecraft:blocks/oxidized_copper_lantern}.
     */
    public static final TypedKey<LootTable> BLOCKS_OXIDIZED_COPPER_LANTERN = create("blocks/oxidized_copper_lantern");

    /**
     * Key for {@code minecraft:blocks/oxidized_copper_trapdoor}.
     */
    public static final TypedKey<LootTable> BLOCKS_OXIDIZED_COPPER_TRAPDOOR = create("blocks/oxidized_copper_trapdoor");

    /**
     * Key for {@code minecraft:blocks/oxidized_cut_copper}.
     */
    public static final TypedKey<LootTable> BLOCKS_OXIDIZED_CUT_COPPER = create("blocks/oxidized_cut_copper");

    /**
     * Key for {@code minecraft:blocks/oxidized_cut_copper_slab}.
     */
    public static final TypedKey<LootTable> BLOCKS_OXIDIZED_CUT_COPPER_SLAB = create("blocks/oxidized_cut_copper_slab");

    /**
     * Key for {@code minecraft:blocks/oxidized_cut_copper_stairs}.
     */
    public static final TypedKey<LootTable> BLOCKS_OXIDIZED_CUT_COPPER_STAIRS = create("blocks/oxidized_cut_copper_stairs");

    /**
     * Key for {@code minecraft:blocks/oxidized_lightning_rod}.
     */
    public static final TypedKey<LootTable> BLOCKS_OXIDIZED_LIGHTNING_ROD = create("blocks/oxidized_lightning_rod");

    /**
     * Key for {@code minecraft:blocks/packed_ice}.
     */
    public static final TypedKey<LootTable> BLOCKS_PACKED_ICE = create("blocks/packed_ice");

    /**
     * Key for {@code minecraft:blocks/packed_ice_brick_slab}.
     */
    public static final TypedKey<LootTable> BLOCKS_PACKED_ICE_BRICK_SLAB = create("blocks/packed_ice_brick_slab");

    /**
     * Key for {@code minecraft:blocks/packed_ice_brick_stairs}.
     */
    public static final TypedKey<LootTable> BLOCKS_PACKED_ICE_BRICK_STAIRS = create("blocks/packed_ice_brick_stairs");

    /**
     * Key for {@code minecraft:blocks/packed_ice_brick_wall}.
     */
    public static final TypedKey<LootTable> BLOCKS_PACKED_ICE_BRICK_WALL = create("blocks/packed_ice_brick_wall");

    /**
     * Key for {@code minecraft:blocks/packed_ice_bricks}.
     */
    public static final TypedKey<LootTable> BLOCKS_PACKED_ICE_BRICKS = create("blocks/packed_ice_bricks");

    /**
     * Key for {@code minecraft:blocks/packed_mud}.
     */
    public static final TypedKey<LootTable> BLOCKS_PACKED_MUD = create("blocks/packed_mud");

    /**
     * Key for {@code minecraft:blocks/pale_hanging_moss}.
     */
    public static final TypedKey<LootTable> BLOCKS_PALE_HANGING_MOSS = create("blocks/pale_hanging_moss");

    /**
     * Key for {@code minecraft:blocks/pale_moss_block}.
     */
    public static final TypedKey<LootTable> BLOCKS_PALE_MOSS_BLOCK = create("blocks/pale_moss_block");

    /**
     * Key for {@code minecraft:blocks/pale_moss_carpet}.
     */
    public static final TypedKey<LootTable> BLOCKS_PALE_MOSS_CARPET = create("blocks/pale_moss_carpet");

    /**
     * Key for {@code minecraft:blocks/pale_oak_button}.
     */
    public static final TypedKey<LootTable> BLOCKS_PALE_OAK_BUTTON = create("blocks/pale_oak_button");

    /**
     * Key for {@code minecraft:blocks/pale_oak_door}.
     */
    public static final TypedKey<LootTable> BLOCKS_PALE_OAK_DOOR = create("blocks/pale_oak_door");

    /**
     * Key for {@code minecraft:blocks/pale_oak_fence}.
     */
    public static final TypedKey<LootTable> BLOCKS_PALE_OAK_FENCE = create("blocks/pale_oak_fence");

    /**
     * Key for {@code minecraft:blocks/pale_oak_fence_gate}.
     */
    public static final TypedKey<LootTable> BLOCKS_PALE_OAK_FENCE_GATE = create("blocks/pale_oak_fence_gate");

    /**
     * Key for {@code minecraft:blocks/pale_oak_hanging_sign}.
     */
    public static final TypedKey<LootTable> BLOCKS_PALE_OAK_HANGING_SIGN = create("blocks/pale_oak_hanging_sign");

    /**
     * Key for {@code minecraft:blocks/pale_oak_leaves}.
     */
    public static final TypedKey<LootTable> BLOCKS_PALE_OAK_LEAVES = create("blocks/pale_oak_leaves");

    /**
     * Key for {@code minecraft:blocks/pale_oak_log}.
     */
    public static final TypedKey<LootTable> BLOCKS_PALE_OAK_LOG = create("blocks/pale_oak_log");

    /**
     * Key for {@code minecraft:blocks/pale_oak_planks}.
     */
    public static final TypedKey<LootTable> BLOCKS_PALE_OAK_PLANKS = create("blocks/pale_oak_planks");

    /**
     * Key for {@code minecraft:blocks/pale_oak_pressure_plate}.
     */
    public static final TypedKey<LootTable> BLOCKS_PALE_OAK_PRESSURE_PLATE = create("blocks/pale_oak_pressure_plate");

    /**
     * Key for {@code minecraft:blocks/pale_oak_sapling}.
     */
    public static final TypedKey<LootTable> BLOCKS_PALE_OAK_SAPLING = create("blocks/pale_oak_sapling");

    /**
     * Key for {@code minecraft:blocks/pale_oak_shelf}.
     */
    public static final TypedKey<LootTable> BLOCKS_PALE_OAK_SHELF = create("blocks/pale_oak_shelf");

    /**
     * Key for {@code minecraft:blocks/pale_oak_sign}.
     */
    public static final TypedKey<LootTable> BLOCKS_PALE_OAK_SIGN = create("blocks/pale_oak_sign");

    /**
     * Key for {@code minecraft:blocks/pale_oak_slab}.
     */
    public static final TypedKey<LootTable> BLOCKS_PALE_OAK_SLAB = create("blocks/pale_oak_slab");

    /**
     * Key for {@code minecraft:blocks/pale_oak_stairs}.
     */
    public static final TypedKey<LootTable> BLOCKS_PALE_OAK_STAIRS = create("blocks/pale_oak_stairs");

    /**
     * Key for {@code minecraft:blocks/pale_oak_trapdoor}.
     */
    public static final TypedKey<LootTable> BLOCKS_PALE_OAK_TRAPDOOR = create("blocks/pale_oak_trapdoor");

    /**
     * Key for {@code minecraft:blocks/pale_oak_wood}.
     */
    public static final TypedKey<LootTable> BLOCKS_PALE_OAK_WOOD = create("blocks/pale_oak_wood");

    /**
     * Key for {@code minecraft:blocks/pearlescent_froglight}.
     */
    public static final TypedKey<LootTable> BLOCKS_PEARLESCENT_FROGLIGHT = create("blocks/pearlescent_froglight");

    /**
     * Key for {@code minecraft:blocks/peony}.
     */
    public static final TypedKey<LootTable> BLOCKS_PEONY = create("blocks/peony");

    /**
     * Key for {@code minecraft:blocks/petrified_oak_slab}.
     */
    public static final TypedKey<LootTable> BLOCKS_PETRIFIED_OAK_SLAB = create("blocks/petrified_oak_slab");

    /**
     * Key for {@code minecraft:blocks/piglin_head}.
     */
    public static final TypedKey<LootTable> BLOCKS_PIGLIN_HEAD = create("blocks/piglin_head");

    /**
     * Key for {@code minecraft:blocks/pink_banner}.
     */
    public static final TypedKey<LootTable> BLOCKS_PINK_BANNER = create("blocks/pink_banner");

    /**
     * Key for {@code minecraft:blocks/pink_bed}.
     */
    public static final TypedKey<LootTable> BLOCKS_PINK_BED = create("blocks/pink_bed");

    /**
     * Key for {@code minecraft:blocks/pink_candle}.
     */
    public static final TypedKey<LootTable> BLOCKS_PINK_CANDLE = create("blocks/pink_candle");

    /**
     * Key for {@code minecraft:blocks/pink_candle_cake}.
     */
    public static final TypedKey<LootTable> BLOCKS_PINK_CANDLE_CAKE = create("blocks/pink_candle_cake");

    /**
     * Key for {@code minecraft:blocks/pink_carpet}.
     */
    public static final TypedKey<LootTable> BLOCKS_PINK_CARPET = create("blocks/pink_carpet");

    /**
     * Key for {@code minecraft:blocks/pink_concrete}.
     */
    public static final TypedKey<LootTable> BLOCKS_PINK_CONCRETE = create("blocks/pink_concrete");

    /**
     * Key for {@code minecraft:blocks/pink_concrete_powder}.
     */
    public static final TypedKey<LootTable> BLOCKS_PINK_CONCRETE_POWDER = create("blocks/pink_concrete_powder");

    /**
     * Key for {@code minecraft:blocks/pink_concrete_slab}.
     */
    public static final TypedKey<LootTable> BLOCKS_PINK_CONCRETE_SLAB = create("blocks/pink_concrete_slab");

    /**
     * Key for {@code minecraft:blocks/pink_concrete_stairs}.
     */
    public static final TypedKey<LootTable> BLOCKS_PINK_CONCRETE_STAIRS = create("blocks/pink_concrete_stairs");

    /**
     * Key for {@code minecraft:blocks/pink_glazed_terracotta}.
     */
    public static final TypedKey<LootTable> BLOCKS_PINK_GLAZED_TERRACOTTA = create("blocks/pink_glazed_terracotta");

    /**
     * Key for {@code minecraft:blocks/pink_petals}.
     */
    public static final TypedKey<LootTable> BLOCKS_PINK_PETALS = create("blocks/pink_petals");

    /**
     * Key for {@code minecraft:blocks/pink_shulker_box}.
     */
    public static final TypedKey<LootTable> BLOCKS_PINK_SHULKER_BOX = create("blocks/pink_shulker_box");

    /**
     * Key for {@code minecraft:blocks/pink_stained_glass}.
     */
    public static final TypedKey<LootTable> BLOCKS_PINK_STAINED_GLASS = create("blocks/pink_stained_glass");

    /**
     * Key for {@code minecraft:blocks/pink_stained_glass_pane}.
     */
    public static final TypedKey<LootTable> BLOCKS_PINK_STAINED_GLASS_PANE = create("blocks/pink_stained_glass_pane");

    /**
     * Key for {@code minecraft:blocks/pink_terracotta}.
     */
    public static final TypedKey<LootTable> BLOCKS_PINK_TERRACOTTA = create("blocks/pink_terracotta");

    /**
     * Key for {@code minecraft:blocks/pink_tulip}.
     */
    public static final TypedKey<LootTable> BLOCKS_PINK_TULIP = create("blocks/pink_tulip");

    /**
     * Key for {@code minecraft:blocks/pink_wool}.
     */
    public static final TypedKey<LootTable> BLOCKS_PINK_WOOL = create("blocks/pink_wool");

    /**
     * Key for {@code minecraft:blocks/pink_wool_slab}.
     */
    public static final TypedKey<LootTable> BLOCKS_PINK_WOOL_SLAB = create("blocks/pink_wool_slab");

    /**
     * Key for {@code minecraft:blocks/pink_wool_stairs}.
     */
    public static final TypedKey<LootTable> BLOCKS_PINK_WOOL_STAIRS = create("blocks/pink_wool_stairs");

    /**
     * Key for {@code minecraft:blocks/piston}.
     */
    public static final TypedKey<LootTable> BLOCKS_PISTON = create("blocks/piston");

    /**
     * Key for {@code minecraft:blocks/pitcher_crop}.
     */
    public static final TypedKey<LootTable> BLOCKS_PITCHER_CROP = create("blocks/pitcher_crop");

    /**
     * Key for {@code minecraft:blocks/pitcher_plant}.
     */
    public static final TypedKey<LootTable> BLOCKS_PITCHER_PLANT = create("blocks/pitcher_plant");

    /**
     * Key for {@code minecraft:blocks/player_head}.
     */
    public static final TypedKey<LootTable> BLOCKS_PLAYER_HEAD = create("blocks/player_head");

    /**
     * Key for {@code minecraft:blocks/podzol}.
     */
    public static final TypedKey<LootTable> BLOCKS_PODZOL = create("blocks/podzol");

    /**
     * Key for {@code minecraft:blocks/pointed_dripstone}.
     */
    public static final TypedKey<LootTable> BLOCKS_POINTED_DRIPSTONE = create("blocks/pointed_dripstone");

    /**
     * Key for {@code minecraft:blocks/polished_andesite}.
     */
    public static final TypedKey<LootTable> BLOCKS_POLISHED_ANDESITE = create("blocks/polished_andesite");

    /**
     * Key for {@code minecraft:blocks/polished_andesite_slab}.
     */
    public static final TypedKey<LootTable> BLOCKS_POLISHED_ANDESITE_SLAB = create("blocks/polished_andesite_slab");

    /**
     * Key for {@code minecraft:blocks/polished_andesite_stairs}.
     */
    public static final TypedKey<LootTable> BLOCKS_POLISHED_ANDESITE_STAIRS = create("blocks/polished_andesite_stairs");

    /**
     * Key for {@code minecraft:blocks/polished_basalt}.
     */
    public static final TypedKey<LootTable> BLOCKS_POLISHED_BASALT = create("blocks/polished_basalt");

    /**
     * Key for {@code minecraft:blocks/polished_blackstone}.
     */
    public static final TypedKey<LootTable> BLOCKS_POLISHED_BLACKSTONE = create("blocks/polished_blackstone");

    /**
     * Key for {@code minecraft:blocks/polished_blackstone_brick_slab}.
     */
    public static final TypedKey<LootTable> BLOCKS_POLISHED_BLACKSTONE_BRICK_SLAB = create("blocks/polished_blackstone_brick_slab");

    /**
     * Key for {@code minecraft:blocks/polished_blackstone_brick_stairs}.
     */
    public static final TypedKey<LootTable> BLOCKS_POLISHED_BLACKSTONE_BRICK_STAIRS = create("blocks/polished_blackstone_brick_stairs");

    /**
     * Key for {@code minecraft:blocks/polished_blackstone_brick_wall}.
     */
    public static final TypedKey<LootTable> BLOCKS_POLISHED_BLACKSTONE_BRICK_WALL = create("blocks/polished_blackstone_brick_wall");

    /**
     * Key for {@code minecraft:blocks/polished_blackstone_bricks}.
     */
    public static final TypedKey<LootTable> BLOCKS_POLISHED_BLACKSTONE_BRICKS = create("blocks/polished_blackstone_bricks");

    /**
     * Key for {@code minecraft:blocks/polished_blackstone_button}.
     */
    public static final TypedKey<LootTable> BLOCKS_POLISHED_BLACKSTONE_BUTTON = create("blocks/polished_blackstone_button");

    /**
     * Key for {@code minecraft:blocks/polished_blackstone_pressure_plate}.
     */
    public static final TypedKey<LootTable> BLOCKS_POLISHED_BLACKSTONE_PRESSURE_PLATE = create("blocks/polished_blackstone_pressure_plate");

    /**
     * Key for {@code minecraft:blocks/polished_blackstone_slab}.
     */
    public static final TypedKey<LootTable> BLOCKS_POLISHED_BLACKSTONE_SLAB = create("blocks/polished_blackstone_slab");

    /**
     * Key for {@code minecraft:blocks/polished_blackstone_stairs}.
     */
    public static final TypedKey<LootTable> BLOCKS_POLISHED_BLACKSTONE_STAIRS = create("blocks/polished_blackstone_stairs");

    /**
     * Key for {@code minecraft:blocks/polished_blackstone_wall}.
     */
    public static final TypedKey<LootTable> BLOCKS_POLISHED_BLACKSTONE_WALL = create("blocks/polished_blackstone_wall");

    /**
     * Key for {@code minecraft:blocks/polished_calcite}.
     */
    public static final TypedKey<LootTable> BLOCKS_POLISHED_CALCITE = create("blocks/polished_calcite");

    /**
     * Key for {@code minecraft:blocks/polished_calcite_brick_slab}.
     */
    public static final TypedKey<LootTable> BLOCKS_POLISHED_CALCITE_BRICK_SLAB = create("blocks/polished_calcite_brick_slab");

    /**
     * Key for {@code minecraft:blocks/polished_calcite_brick_stairs}.
     */
    public static final TypedKey<LootTable> BLOCKS_POLISHED_CALCITE_BRICK_STAIRS = create("blocks/polished_calcite_brick_stairs");

    /**
     * Key for {@code minecraft:blocks/polished_calcite_brick_wall}.
     */
    public static final TypedKey<LootTable> BLOCKS_POLISHED_CALCITE_BRICK_WALL = create("blocks/polished_calcite_brick_wall");

    /**
     * Key for {@code minecraft:blocks/polished_calcite_bricks}.
     */
    public static final TypedKey<LootTable> BLOCKS_POLISHED_CALCITE_BRICKS = create("blocks/polished_calcite_bricks");

    /**
     * Key for {@code minecraft:blocks/polished_calcite_slab}.
     */
    public static final TypedKey<LootTable> BLOCKS_POLISHED_CALCITE_SLAB = create("blocks/polished_calcite_slab");

    /**
     * Key for {@code minecraft:blocks/polished_calcite_stairs}.
     */
    public static final TypedKey<LootTable> BLOCKS_POLISHED_CALCITE_STAIRS = create("blocks/polished_calcite_stairs");

    /**
     * Key for {@code minecraft:blocks/polished_calcite_wall}.
     */
    public static final TypedKey<LootTable> BLOCKS_POLISHED_CALCITE_WALL = create("blocks/polished_calcite_wall");

    /**
     * Key for {@code minecraft:blocks/polished_cinnabar}.
     */
    public static final TypedKey<LootTable> BLOCKS_POLISHED_CINNABAR = create("blocks/polished_cinnabar");

    /**
     * Key for {@code minecraft:blocks/polished_cinnabar_slab}.
     */
    public static final TypedKey<LootTable> BLOCKS_POLISHED_CINNABAR_SLAB = create("blocks/polished_cinnabar_slab");

    /**
     * Key for {@code minecraft:blocks/polished_cinnabar_stairs}.
     */
    public static final TypedKey<LootTable> BLOCKS_POLISHED_CINNABAR_STAIRS = create("blocks/polished_cinnabar_stairs");

    /**
     * Key for {@code minecraft:blocks/polished_cinnabar_wall}.
     */
    public static final TypedKey<LootTable> BLOCKS_POLISHED_CINNABAR_WALL = create("blocks/polished_cinnabar_wall");

    /**
     * Key for {@code minecraft:blocks/polished_deepslate}.
     */
    public static final TypedKey<LootTable> BLOCKS_POLISHED_DEEPSLATE = create("blocks/polished_deepslate");

    /**
     * Key for {@code minecraft:blocks/polished_deepslate_slab}.
     */
    public static final TypedKey<LootTable> BLOCKS_POLISHED_DEEPSLATE_SLAB = create("blocks/polished_deepslate_slab");

    /**
     * Key for {@code minecraft:blocks/polished_deepslate_stairs}.
     */
    public static final TypedKey<LootTable> BLOCKS_POLISHED_DEEPSLATE_STAIRS = create("blocks/polished_deepslate_stairs");

    /**
     * Key for {@code minecraft:blocks/polished_deepslate_wall}.
     */
    public static final TypedKey<LootTable> BLOCKS_POLISHED_DEEPSLATE_WALL = create("blocks/polished_deepslate_wall");

    /**
     * Key for {@code minecraft:blocks/polished_diorite}.
     */
    public static final TypedKey<LootTable> BLOCKS_POLISHED_DIORITE = create("blocks/polished_diorite");

    /**
     * Key for {@code minecraft:blocks/polished_diorite_slab}.
     */
    public static final TypedKey<LootTable> BLOCKS_POLISHED_DIORITE_SLAB = create("blocks/polished_diorite_slab");

    /**
     * Key for {@code minecraft:blocks/polished_diorite_stairs}.
     */
    public static final TypedKey<LootTable> BLOCKS_POLISHED_DIORITE_STAIRS = create("blocks/polished_diorite_stairs");

    /**
     * Key for {@code minecraft:blocks/polished_granite}.
     */
    public static final TypedKey<LootTable> BLOCKS_POLISHED_GRANITE = create("blocks/polished_granite");

    /**
     * Key for {@code minecraft:blocks/polished_granite_slab}.
     */
    public static final TypedKey<LootTable> BLOCKS_POLISHED_GRANITE_SLAB = create("blocks/polished_granite_slab");

    /**
     * Key for {@code minecraft:blocks/polished_granite_stairs}.
     */
    public static final TypedKey<LootTable> BLOCKS_POLISHED_GRANITE_STAIRS = create("blocks/polished_granite_stairs");

    /**
     * Key for {@code minecraft:blocks/polished_sulfur}.
     */
    public static final TypedKey<LootTable> BLOCKS_POLISHED_SULFUR = create("blocks/polished_sulfur");

    /**
     * Key for {@code minecraft:blocks/polished_sulfur_slab}.
     */
    public static final TypedKey<LootTable> BLOCKS_POLISHED_SULFUR_SLAB = create("blocks/polished_sulfur_slab");

    /**
     * Key for {@code minecraft:blocks/polished_sulfur_stairs}.
     */
    public static final TypedKey<LootTable> BLOCKS_POLISHED_SULFUR_STAIRS = create("blocks/polished_sulfur_stairs");

    /**
     * Key for {@code minecraft:blocks/polished_sulfur_wall}.
     */
    public static final TypedKey<LootTable> BLOCKS_POLISHED_SULFUR_WALL = create("blocks/polished_sulfur_wall");

    /**
     * Key for {@code minecraft:blocks/polished_tuff}.
     */
    public static final TypedKey<LootTable> BLOCKS_POLISHED_TUFF = create("blocks/polished_tuff");

    /**
     * Key for {@code minecraft:blocks/polished_tuff_slab}.
     */
    public static final TypedKey<LootTable> BLOCKS_POLISHED_TUFF_SLAB = create("blocks/polished_tuff_slab");

    /**
     * Key for {@code minecraft:blocks/polished_tuff_stairs}.
     */
    public static final TypedKey<LootTable> BLOCKS_POLISHED_TUFF_STAIRS = create("blocks/polished_tuff_stairs");

    /**
     * Key for {@code minecraft:blocks/polished_tuff_wall}.
     */
    public static final TypedKey<LootTable> BLOCKS_POLISHED_TUFF_WALL = create("blocks/polished_tuff_wall");

    /**
     * Key for {@code minecraft:blocks/poplar_button}.
     */
    public static final TypedKey<LootTable> BLOCKS_POPLAR_BUTTON = create("blocks/poplar_button");

    /**
     * Key for {@code minecraft:blocks/poplar_door}.
     */
    public static final TypedKey<LootTable> BLOCKS_POPLAR_DOOR = create("blocks/poplar_door");

    /**
     * Key for {@code minecraft:blocks/poplar_fence}.
     */
    public static final TypedKey<LootTable> BLOCKS_POPLAR_FENCE = create("blocks/poplar_fence");

    /**
     * Key for {@code minecraft:blocks/poplar_fence_gate}.
     */
    public static final TypedKey<LootTable> BLOCKS_POPLAR_FENCE_GATE = create("blocks/poplar_fence_gate");

    /**
     * Key for {@code minecraft:blocks/poplar_hanging_sign}.
     */
    public static final TypedKey<LootTable> BLOCKS_POPLAR_HANGING_SIGN = create("blocks/poplar_hanging_sign");

    /**
     * Key for {@code minecraft:blocks/poplar_log}.
     */
    public static final TypedKey<LootTable> BLOCKS_POPLAR_LOG = create("blocks/poplar_log");

    /**
     * Key for {@code minecraft:blocks/poplar_planks}.
     */
    public static final TypedKey<LootTable> BLOCKS_POPLAR_PLANKS = create("blocks/poplar_planks");

    /**
     * Key for {@code minecraft:blocks/poplar_pressure_plate}.
     */
    public static final TypedKey<LootTable> BLOCKS_POPLAR_PRESSURE_PLATE = create("blocks/poplar_pressure_plate");

    /**
     * Key for {@code minecraft:blocks/poplar_sapling}.
     */
    public static final TypedKey<LootTable> BLOCKS_POPLAR_SAPLING = create("blocks/poplar_sapling");

    /**
     * Key for {@code minecraft:blocks/poplar_shelf}.
     */
    public static final TypedKey<LootTable> BLOCKS_POPLAR_SHELF = create("blocks/poplar_shelf");

    /**
     * Key for {@code minecraft:blocks/poplar_sign}.
     */
    public static final TypedKey<LootTable> BLOCKS_POPLAR_SIGN = create("blocks/poplar_sign");

    /**
     * Key for {@code minecraft:blocks/poplar_slab}.
     */
    public static final TypedKey<LootTable> BLOCKS_POPLAR_SLAB = create("blocks/poplar_slab");

    /**
     * Key for {@code minecraft:blocks/poplar_stairs}.
     */
    public static final TypedKey<LootTable> BLOCKS_POPLAR_STAIRS = create("blocks/poplar_stairs");

    /**
     * Key for {@code minecraft:blocks/poplar_trapdoor}.
     */
    public static final TypedKey<LootTable> BLOCKS_POPLAR_TRAPDOOR = create("blocks/poplar_trapdoor");

    /**
     * Key for {@code minecraft:blocks/poplar_wood}.
     */
    public static final TypedKey<LootTable> BLOCKS_POPLAR_WOOD = create("blocks/poplar_wood");

    /**
     * Key for {@code minecraft:blocks/poppy}.
     */
    public static final TypedKey<LootTable> BLOCKS_POPPY = create("blocks/poppy");

    /**
     * Key for {@code minecraft:blocks/potatoes}.
     */
    public static final TypedKey<LootTable> BLOCKS_POTATOES = create("blocks/potatoes");

    /**
     * Key for {@code minecraft:blocks/potent_sulfur}.
     */
    public static final TypedKey<LootTable> BLOCKS_POTENT_SULFUR = create("blocks/potent_sulfur");

    /**
     * Key for {@code minecraft:blocks/potted_acacia_sapling}.
     */
    public static final TypedKey<LootTable> BLOCKS_POTTED_ACACIA_SAPLING = create("blocks/potted_acacia_sapling");

    /**
     * Key for {@code minecraft:blocks/potted_allium}.
     */
    public static final TypedKey<LootTable> BLOCKS_POTTED_ALLIUM = create("blocks/potted_allium");

    /**
     * Key for {@code minecraft:blocks/potted_azalea_bush}.
     */
    public static final TypedKey<LootTable> BLOCKS_POTTED_AZALEA_BUSH = create("blocks/potted_azalea_bush");

    /**
     * Key for {@code minecraft:blocks/potted_azure_bluet}.
     */
    public static final TypedKey<LootTable> BLOCKS_POTTED_AZURE_BLUET = create("blocks/potted_azure_bluet");

    /**
     * Key for {@code minecraft:blocks/potted_bamboo}.
     */
    public static final TypedKey<LootTable> BLOCKS_POTTED_BAMBOO = create("blocks/potted_bamboo");

    /**
     * Key for {@code minecraft:blocks/potted_birch_sapling}.
     */
    public static final TypedKey<LootTable> BLOCKS_POTTED_BIRCH_SAPLING = create("blocks/potted_birch_sapling");

    /**
     * Key for {@code minecraft:blocks/potted_blue_orchid}.
     */
    public static final TypedKey<LootTable> BLOCKS_POTTED_BLUE_ORCHID = create("blocks/potted_blue_orchid");

    /**
     * Key for {@code minecraft:blocks/potted_brown_mushroom}.
     */
    public static final TypedKey<LootTable> BLOCKS_POTTED_BROWN_MUSHROOM = create("blocks/potted_brown_mushroom");

    /**
     * Key for {@code minecraft:blocks/potted_cactus}.
     */
    public static final TypedKey<LootTable> BLOCKS_POTTED_CACTUS = create("blocks/potted_cactus");

    /**
     * Key for {@code minecraft:blocks/potted_cherry_sapling}.
     */
    public static final TypedKey<LootTable> BLOCKS_POTTED_CHERRY_SAPLING = create("blocks/potted_cherry_sapling");

    /**
     * Key for {@code minecraft:blocks/potted_closed_eyeblossom}.
     */
    public static final TypedKey<LootTable> BLOCKS_POTTED_CLOSED_EYEBLOSSOM = create("blocks/potted_closed_eyeblossom");

    /**
     * Key for {@code minecraft:blocks/potted_cornflower}.
     */
    public static final TypedKey<LootTable> BLOCKS_POTTED_CORNFLOWER = create("blocks/potted_cornflower");

    /**
     * Key for {@code minecraft:blocks/potted_crimson_fungus}.
     */
    public static final TypedKey<LootTable> BLOCKS_POTTED_CRIMSON_FUNGUS = create("blocks/potted_crimson_fungus");

    /**
     * Key for {@code minecraft:blocks/potted_crimson_roots}.
     */
    public static final TypedKey<LootTable> BLOCKS_POTTED_CRIMSON_ROOTS = create("blocks/potted_crimson_roots");

    /**
     * Key for {@code minecraft:blocks/potted_dandelion}.
     */
    public static final TypedKey<LootTable> BLOCKS_POTTED_DANDELION = create("blocks/potted_dandelion");

    /**
     * Key for {@code minecraft:blocks/potted_dark_oak_sapling}.
     */
    public static final TypedKey<LootTable> BLOCKS_POTTED_DARK_OAK_SAPLING = create("blocks/potted_dark_oak_sapling");

    /**
     * Key for {@code minecraft:blocks/potted_dead_bush}.
     */
    public static final TypedKey<LootTable> BLOCKS_POTTED_DEAD_BUSH = create("blocks/potted_dead_bush");

    /**
     * Key for {@code minecraft:blocks/potted_fern}.
     */
    public static final TypedKey<LootTable> BLOCKS_POTTED_FERN = create("blocks/potted_fern");

    /**
     * Key for {@code minecraft:blocks/potted_flowering_azalea_bush}.
     */
    public static final TypedKey<LootTable> BLOCKS_POTTED_FLOWERING_AZALEA_BUSH = create("blocks/potted_flowering_azalea_bush");

    /**
     * Key for {@code minecraft:blocks/potted_golden_dandelion}.
     */
    public static final TypedKey<LootTable> BLOCKS_POTTED_GOLDEN_DANDELION = create("blocks/potted_golden_dandelion");

    /**
     * Key for {@code minecraft:blocks/potted_jungle_sapling}.
     */
    public static final TypedKey<LootTable> BLOCKS_POTTED_JUNGLE_SAPLING = create("blocks/potted_jungle_sapling");

    /**
     * Key for {@code minecraft:blocks/potted_lily_of_the_valley}.
     */
    public static final TypedKey<LootTable> BLOCKS_POTTED_LILY_OF_THE_VALLEY = create("blocks/potted_lily_of_the_valley");

    /**
     * Key for {@code minecraft:blocks/potted_mangrove_propagule}.
     */
    public static final TypedKey<LootTable> BLOCKS_POTTED_MANGROVE_PROPAGULE = create("blocks/potted_mangrove_propagule");

    /**
     * Key for {@code minecraft:blocks/potted_oak_sapling}.
     */
    public static final TypedKey<LootTable> BLOCKS_POTTED_OAK_SAPLING = create("blocks/potted_oak_sapling");

    /**
     * Key for {@code minecraft:blocks/potted_open_eyeblossom}.
     */
    public static final TypedKey<LootTable> BLOCKS_POTTED_OPEN_EYEBLOSSOM = create("blocks/potted_open_eyeblossom");

    /**
     * Key for {@code minecraft:blocks/potted_orange_tulip}.
     */
    public static final TypedKey<LootTable> BLOCKS_POTTED_ORANGE_TULIP = create("blocks/potted_orange_tulip");

    /**
     * Key for {@code minecraft:blocks/potted_oxeye_daisy}.
     */
    public static final TypedKey<LootTable> BLOCKS_POTTED_OXEYE_DAISY = create("blocks/potted_oxeye_daisy");

    /**
     * Key for {@code minecraft:blocks/potted_pale_oak_sapling}.
     */
    public static final TypedKey<LootTable> BLOCKS_POTTED_PALE_OAK_SAPLING = create("blocks/potted_pale_oak_sapling");

    /**
     * Key for {@code minecraft:blocks/potted_pink_tulip}.
     */
    public static final TypedKey<LootTable> BLOCKS_POTTED_PINK_TULIP = create("blocks/potted_pink_tulip");

    /**
     * Key for {@code minecraft:blocks/potted_poplar_sapling}.
     */
    public static final TypedKey<LootTable> BLOCKS_POTTED_POPLAR_SAPLING = create("blocks/potted_poplar_sapling");

    /**
     * Key for {@code minecraft:blocks/potted_poppy}.
     */
    public static final TypedKey<LootTable> BLOCKS_POTTED_POPPY = create("blocks/potted_poppy");

    /**
     * Key for {@code minecraft:blocks/potted_red_mushroom}.
     */
    public static final TypedKey<LootTable> BLOCKS_POTTED_RED_MUSHROOM = create("blocks/potted_red_mushroom");

    /**
     * Key for {@code minecraft:blocks/potted_red_tulip}.
     */
    public static final TypedKey<LootTable> BLOCKS_POTTED_RED_TULIP = create("blocks/potted_red_tulip");

    /**
     * Key for {@code minecraft:blocks/potted_spruce_sapling}.
     */
    public static final TypedKey<LootTable> BLOCKS_POTTED_SPRUCE_SAPLING = create("blocks/potted_spruce_sapling");

    /**
     * Key for {@code minecraft:blocks/potted_torchflower}.
     */
    public static final TypedKey<LootTable> BLOCKS_POTTED_TORCHFLOWER = create("blocks/potted_torchflower");

    /**
     * Key for {@code minecraft:blocks/potted_warped_fungus}.
     */
    public static final TypedKey<LootTable> BLOCKS_POTTED_WARPED_FUNGUS = create("blocks/potted_warped_fungus");

    /**
     * Key for {@code minecraft:blocks/potted_warped_roots}.
     */
    public static final TypedKey<LootTable> BLOCKS_POTTED_WARPED_ROOTS = create("blocks/potted_warped_roots");

    /**
     * Key for {@code minecraft:blocks/potted_white_tulip}.
     */
    public static final TypedKey<LootTable> BLOCKS_POTTED_WHITE_TULIP = create("blocks/potted_white_tulip");

    /**
     * Key for {@code minecraft:blocks/potted_wither_rose}.
     */
    public static final TypedKey<LootTable> BLOCKS_POTTED_WITHER_ROSE = create("blocks/potted_wither_rose");

    /**
     * Key for {@code minecraft:blocks/powder_snow}.
     */
    public static final TypedKey<LootTable> BLOCKS_POWDER_SNOW = create("blocks/powder_snow");

    /**
     * Key for {@code minecraft:blocks/powder_snow_cauldron}.
     */
    public static final TypedKey<LootTable> BLOCKS_POWDER_SNOW_CAULDRON = create("blocks/powder_snow_cauldron");

    /**
     * Key for {@code minecraft:blocks/powered_rail}.
     */
    public static final TypedKey<LootTable> BLOCKS_POWERED_RAIL = create("blocks/powered_rail");

    /**
     * Key for {@code minecraft:blocks/prismarine}.
     */
    public static final TypedKey<LootTable> BLOCKS_PRISMARINE = create("blocks/prismarine");

    /**
     * Key for {@code minecraft:blocks/prismarine_brick_slab}.
     */
    public static final TypedKey<LootTable> BLOCKS_PRISMARINE_BRICK_SLAB = create("blocks/prismarine_brick_slab");

    /**
     * Key for {@code minecraft:blocks/prismarine_brick_stairs}.
     */
    public static final TypedKey<LootTable> BLOCKS_PRISMARINE_BRICK_STAIRS = create("blocks/prismarine_brick_stairs");

    /**
     * Key for {@code minecraft:blocks/prismarine_bricks}.
     */
    public static final TypedKey<LootTable> BLOCKS_PRISMARINE_BRICKS = create("blocks/prismarine_bricks");

    /**
     * Key for {@code minecraft:blocks/prismarine_slab}.
     */
    public static final TypedKey<LootTable> BLOCKS_PRISMARINE_SLAB = create("blocks/prismarine_slab");

    /**
     * Key for {@code minecraft:blocks/prismarine_stairs}.
     */
    public static final TypedKey<LootTable> BLOCKS_PRISMARINE_STAIRS = create("blocks/prismarine_stairs");

    /**
     * Key for {@code minecraft:blocks/prismarine_wall}.
     */
    public static final TypedKey<LootTable> BLOCKS_PRISMARINE_WALL = create("blocks/prismarine_wall");

    /**
     * Key for {@code minecraft:blocks/pumpkin}.
     */
    public static final TypedKey<LootTable> BLOCKS_PUMPKIN = create("blocks/pumpkin");

    /**
     * Key for {@code minecraft:blocks/pumpkin_stem}.
     */
    public static final TypedKey<LootTable> BLOCKS_PUMPKIN_STEM = create("blocks/pumpkin_stem");

    /**
     * Key for {@code minecraft:blocks/purple_banner}.
     */
    public static final TypedKey<LootTable> BLOCKS_PURPLE_BANNER = create("blocks/purple_banner");

    /**
     * Key for {@code minecraft:blocks/purple_bed}.
     */
    public static final TypedKey<LootTable> BLOCKS_PURPLE_BED = create("blocks/purple_bed");

    /**
     * Key for {@code minecraft:blocks/purple_candle}.
     */
    public static final TypedKey<LootTable> BLOCKS_PURPLE_CANDLE = create("blocks/purple_candle");

    /**
     * Key for {@code minecraft:blocks/purple_candle_cake}.
     */
    public static final TypedKey<LootTable> BLOCKS_PURPLE_CANDLE_CAKE = create("blocks/purple_candle_cake");

    /**
     * Key for {@code minecraft:blocks/purple_carpet}.
     */
    public static final TypedKey<LootTable> BLOCKS_PURPLE_CARPET = create("blocks/purple_carpet");

    /**
     * Key for {@code minecraft:blocks/purple_concrete}.
     */
    public static final TypedKey<LootTable> BLOCKS_PURPLE_CONCRETE = create("blocks/purple_concrete");

    /**
     * Key for {@code minecraft:blocks/purple_concrete_powder}.
     */
    public static final TypedKey<LootTable> BLOCKS_PURPLE_CONCRETE_POWDER = create("blocks/purple_concrete_powder");

    /**
     * Key for {@code minecraft:blocks/purple_concrete_slab}.
     */
    public static final TypedKey<LootTable> BLOCKS_PURPLE_CONCRETE_SLAB = create("blocks/purple_concrete_slab");

    /**
     * Key for {@code minecraft:blocks/purple_concrete_stairs}.
     */
    public static final TypedKey<LootTable> BLOCKS_PURPLE_CONCRETE_STAIRS = create("blocks/purple_concrete_stairs");

    /**
     * Key for {@code minecraft:blocks/purple_glazed_terracotta}.
     */
    public static final TypedKey<LootTable> BLOCKS_PURPLE_GLAZED_TERRACOTTA = create("blocks/purple_glazed_terracotta");

    /**
     * Key for {@code minecraft:blocks/purple_shulker_box}.
     */
    public static final TypedKey<LootTable> BLOCKS_PURPLE_SHULKER_BOX = create("blocks/purple_shulker_box");

    /**
     * Key for {@code minecraft:blocks/purple_stained_glass}.
     */
    public static final TypedKey<LootTable> BLOCKS_PURPLE_STAINED_GLASS = create("blocks/purple_stained_glass");

    /**
     * Key for {@code minecraft:blocks/purple_stained_glass_pane}.
     */
    public static final TypedKey<LootTable> BLOCKS_PURPLE_STAINED_GLASS_PANE = create("blocks/purple_stained_glass_pane");

    /**
     * Key for {@code minecraft:blocks/purple_terracotta}.
     */
    public static final TypedKey<LootTable> BLOCKS_PURPLE_TERRACOTTA = create("blocks/purple_terracotta");

    /**
     * Key for {@code minecraft:blocks/purple_wool}.
     */
    public static final TypedKey<LootTable> BLOCKS_PURPLE_WOOL = create("blocks/purple_wool");

    /**
     * Key for {@code minecraft:blocks/purple_wool_slab}.
     */
    public static final TypedKey<LootTable> BLOCKS_PURPLE_WOOL_SLAB = create("blocks/purple_wool_slab");

    /**
     * Key for {@code minecraft:blocks/purple_wool_stairs}.
     */
    public static final TypedKey<LootTable> BLOCKS_PURPLE_WOOL_STAIRS = create("blocks/purple_wool_stairs");

    /**
     * Key for {@code minecraft:blocks/purpur_block}.
     */
    public static final TypedKey<LootTable> BLOCKS_PURPUR_BLOCK = create("blocks/purpur_block");

    /**
     * Key for {@code minecraft:blocks/purpur_pillar}.
     */
    public static final TypedKey<LootTable> BLOCKS_PURPUR_PILLAR = create("blocks/purpur_pillar");

    /**
     * Key for {@code minecraft:blocks/purpur_slab}.
     */
    public static final TypedKey<LootTable> BLOCKS_PURPUR_SLAB = create("blocks/purpur_slab");

    /**
     * Key for {@code minecraft:blocks/purpur_stairs}.
     */
    public static final TypedKey<LootTable> BLOCKS_PURPUR_STAIRS = create("blocks/purpur_stairs");

    /**
     * Key for {@code minecraft:blocks/quartz_block}.
     */
    public static final TypedKey<LootTable> BLOCKS_QUARTZ_BLOCK = create("blocks/quartz_block");

    /**
     * Key for {@code minecraft:blocks/quartz_bricks}.
     */
    public static final TypedKey<LootTable> BLOCKS_QUARTZ_BRICKS = create("blocks/quartz_bricks");

    /**
     * Key for {@code minecraft:blocks/quartz_pillar}.
     */
    public static final TypedKey<LootTable> BLOCKS_QUARTZ_PILLAR = create("blocks/quartz_pillar");

    /**
     * Key for {@code minecraft:blocks/quartz_slab}.
     */
    public static final TypedKey<LootTable> BLOCKS_QUARTZ_SLAB = create("blocks/quartz_slab");

    /**
     * Key for {@code minecraft:blocks/quartz_stairs}.
     */
    public static final TypedKey<LootTable> BLOCKS_QUARTZ_STAIRS = create("blocks/quartz_stairs");

    /**
     * Key for {@code minecraft:blocks/rail}.
     */
    public static final TypedKey<LootTable> BLOCKS_RAIL = create("blocks/rail");

    /**
     * Key for {@code minecraft:blocks/raw_copper_block}.
     */
    public static final TypedKey<LootTable> BLOCKS_RAW_COPPER_BLOCK = create("blocks/raw_copper_block");

    /**
     * Key for {@code minecraft:blocks/raw_gold_block}.
     */
    public static final TypedKey<LootTable> BLOCKS_RAW_GOLD_BLOCK = create("blocks/raw_gold_block");

    /**
     * Key for {@code minecraft:blocks/raw_iron_block}.
     */
    public static final TypedKey<LootTable> BLOCKS_RAW_IRON_BLOCK = create("blocks/raw_iron_block");

    /**
     * Key for {@code minecraft:blocks/red_banner}.
     */
    public static final TypedKey<LootTable> BLOCKS_RED_BANNER = create("blocks/red_banner");

    /**
     * Key for {@code minecraft:blocks/red_bed}.
     */
    public static final TypedKey<LootTable> BLOCKS_RED_BED = create("blocks/red_bed");

    /**
     * Key for {@code minecraft:blocks/red_candle}.
     */
    public static final TypedKey<LootTable> BLOCKS_RED_CANDLE = create("blocks/red_candle");

    /**
     * Key for {@code minecraft:blocks/red_candle_cake}.
     */
    public static final TypedKey<LootTable> BLOCKS_RED_CANDLE_CAKE = create("blocks/red_candle_cake");

    /**
     * Key for {@code minecraft:blocks/red_carpet}.
     */
    public static final TypedKey<LootTable> BLOCKS_RED_CARPET = create("blocks/red_carpet");

    /**
     * Key for {@code minecraft:blocks/red_concrete}.
     */
    public static final TypedKey<LootTable> BLOCKS_RED_CONCRETE = create("blocks/red_concrete");

    /**
     * Key for {@code minecraft:blocks/red_concrete_powder}.
     */
    public static final TypedKey<LootTable> BLOCKS_RED_CONCRETE_POWDER = create("blocks/red_concrete_powder");

    /**
     * Key for {@code minecraft:blocks/red_concrete_slab}.
     */
    public static final TypedKey<LootTable> BLOCKS_RED_CONCRETE_SLAB = create("blocks/red_concrete_slab");

    /**
     * Key for {@code minecraft:blocks/red_concrete_stairs}.
     */
    public static final TypedKey<LootTable> BLOCKS_RED_CONCRETE_STAIRS = create("blocks/red_concrete_stairs");

    /**
     * Key for {@code minecraft:blocks/red_glazed_terracotta}.
     */
    public static final TypedKey<LootTable> BLOCKS_RED_GLAZED_TERRACOTTA = create("blocks/red_glazed_terracotta");

    /**
     * Key for {@code minecraft:blocks/red_mushroom}.
     */
    public static final TypedKey<LootTable> BLOCKS_RED_MUSHROOM = create("blocks/red_mushroom");

    /**
     * Key for {@code minecraft:blocks/red_mushroom_block}.
     */
    public static final TypedKey<LootTable> BLOCKS_RED_MUSHROOM_BLOCK = create("blocks/red_mushroom_block");

    /**
     * Key for {@code minecraft:blocks/red_nether_brick_slab}.
     */
    public static final TypedKey<LootTable> BLOCKS_RED_NETHER_BRICK_SLAB = create("blocks/red_nether_brick_slab");

    /**
     * Key for {@code minecraft:blocks/red_nether_brick_stairs}.
     */
    public static final TypedKey<LootTable> BLOCKS_RED_NETHER_BRICK_STAIRS = create("blocks/red_nether_brick_stairs");

    /**
     * Key for {@code minecraft:blocks/red_nether_brick_wall}.
     */
    public static final TypedKey<LootTable> BLOCKS_RED_NETHER_BRICK_WALL = create("blocks/red_nether_brick_wall");

    /**
     * Key for {@code minecraft:blocks/red_nether_bricks}.
     */
    public static final TypedKey<LootTable> BLOCKS_RED_NETHER_BRICKS = create("blocks/red_nether_bricks");

    /**
     * Key for {@code minecraft:blocks/red_poplar_leaves}.
     */
    public static final TypedKey<LootTable> BLOCKS_RED_POPLAR_LEAVES = create("blocks/red_poplar_leaves");

    /**
     * Key for {@code minecraft:blocks/red_sand}.
     */
    public static final TypedKey<LootTable> BLOCKS_RED_SAND = create("blocks/red_sand");

    /**
     * Key for {@code minecraft:blocks/red_sandstone}.
     */
    public static final TypedKey<LootTable> BLOCKS_RED_SANDSTONE = create("blocks/red_sandstone");

    /**
     * Key for {@code minecraft:blocks/red_sandstone_slab}.
     */
    public static final TypedKey<LootTable> BLOCKS_RED_SANDSTONE_SLAB = create("blocks/red_sandstone_slab");

    /**
     * Key for {@code minecraft:blocks/red_sandstone_stairs}.
     */
    public static final TypedKey<LootTable> BLOCKS_RED_SANDSTONE_STAIRS = create("blocks/red_sandstone_stairs");

    /**
     * Key for {@code minecraft:blocks/red_sandstone_wall}.
     */
    public static final TypedKey<LootTable> BLOCKS_RED_SANDSTONE_WALL = create("blocks/red_sandstone_wall");

    /**
     * Key for {@code minecraft:blocks/red_shrub}.
     */
    public static final TypedKey<LootTable> BLOCKS_RED_SHRUB = create("blocks/red_shrub");

    /**
     * Key for {@code minecraft:blocks/red_shulker_box}.
     */
    public static final TypedKey<LootTable> BLOCKS_RED_SHULKER_BOX = create("blocks/red_shulker_box");

    /**
     * Key for {@code minecraft:blocks/red_stained_glass}.
     */
    public static final TypedKey<LootTable> BLOCKS_RED_STAINED_GLASS = create("blocks/red_stained_glass");

    /**
     * Key for {@code minecraft:blocks/red_stained_glass_pane}.
     */
    public static final TypedKey<LootTable> BLOCKS_RED_STAINED_GLASS_PANE = create("blocks/red_stained_glass_pane");

    /**
     * Key for {@code minecraft:blocks/red_terracotta}.
     */
    public static final TypedKey<LootTable> BLOCKS_RED_TERRACOTTA = create("blocks/red_terracotta");

    /**
     * Key for {@code minecraft:blocks/red_tulip}.
     */
    public static final TypedKey<LootTable> BLOCKS_RED_TULIP = create("blocks/red_tulip");

    /**
     * Key for {@code minecraft:blocks/red_wool}.
     */
    public static final TypedKey<LootTable> BLOCKS_RED_WOOL = create("blocks/red_wool");

    /**
     * Key for {@code minecraft:blocks/red_wool_slab}.
     */
    public static final TypedKey<LootTable> BLOCKS_RED_WOOL_SLAB = create("blocks/red_wool_slab");

    /**
     * Key for {@code minecraft:blocks/red_wool_stairs}.
     */
    public static final TypedKey<LootTable> BLOCKS_RED_WOOL_STAIRS = create("blocks/red_wool_stairs");

    /**
     * Key for {@code minecraft:blocks/redstone_block}.
     */
    public static final TypedKey<LootTable> BLOCKS_REDSTONE_BLOCK = create("blocks/redstone_block");

    /**
     * Key for {@code minecraft:blocks/redstone_lamp}.
     */
    public static final TypedKey<LootTable> BLOCKS_REDSTONE_LAMP = create("blocks/redstone_lamp");

    /**
     * Key for {@code minecraft:blocks/redstone_ore}.
     */
    public static final TypedKey<LootTable> BLOCKS_REDSTONE_ORE = create("blocks/redstone_ore");

    /**
     * Key for {@code minecraft:blocks/redstone_torch}.
     */
    public static final TypedKey<LootTable> BLOCKS_REDSTONE_TORCH = create("blocks/redstone_torch");

    /**
     * Key for {@code minecraft:blocks/redstone_wire}.
     */
    public static final TypedKey<LootTable> BLOCKS_REDSTONE_WIRE = create("blocks/redstone_wire");

    /**
     * Key for {@code minecraft:blocks/reinforced_deepslate}.
     */
    public static final TypedKey<LootTable> BLOCKS_REINFORCED_DEEPSLATE = create("blocks/reinforced_deepslate");

    /**
     * Key for {@code minecraft:blocks/repeater}.
     */
    public static final TypedKey<LootTable> BLOCKS_REPEATER = create("blocks/repeater");

    /**
     * Key for {@code minecraft:blocks/resin_block}.
     */
    public static final TypedKey<LootTable> BLOCKS_RESIN_BLOCK = create("blocks/resin_block");

    /**
     * Key for {@code minecraft:blocks/resin_brick_slab}.
     */
    public static final TypedKey<LootTable> BLOCKS_RESIN_BRICK_SLAB = create("blocks/resin_brick_slab");

    /**
     * Key for {@code minecraft:blocks/resin_brick_stairs}.
     */
    public static final TypedKey<LootTable> BLOCKS_RESIN_BRICK_STAIRS = create("blocks/resin_brick_stairs");

    /**
     * Key for {@code minecraft:blocks/resin_brick_wall}.
     */
    public static final TypedKey<LootTable> BLOCKS_RESIN_BRICK_WALL = create("blocks/resin_brick_wall");

    /**
     * Key for {@code minecraft:blocks/resin_bricks}.
     */
    public static final TypedKey<LootTable> BLOCKS_RESIN_BRICKS = create("blocks/resin_bricks");

    /**
     * Key for {@code minecraft:blocks/resin_clump}.
     */
    public static final TypedKey<LootTable> BLOCKS_RESIN_CLUMP = create("blocks/resin_clump");

    /**
     * Key for {@code minecraft:blocks/respawn_anchor}.
     */
    public static final TypedKey<LootTable> BLOCKS_RESPAWN_ANCHOR = create("blocks/respawn_anchor");

    /**
     * Key for {@code minecraft:blocks/rooted_dirt}.
     */
    public static final TypedKey<LootTable> BLOCKS_ROOTED_DIRT = create("blocks/rooted_dirt");

    /**
     * Key for {@code minecraft:blocks/rose_bush}.
     */
    public static final TypedKey<LootTable> BLOCKS_ROSE_BUSH = create("blocks/rose_bush");

    /**
     * Key for {@code minecraft:blocks/sand}.
     */
    public static final TypedKey<LootTable> BLOCKS_SAND = create("blocks/sand");

    /**
     * Key for {@code minecraft:blocks/sandstone}.
     */
    public static final TypedKey<LootTable> BLOCKS_SANDSTONE = create("blocks/sandstone");

    /**
     * Key for {@code minecraft:blocks/sandstone_slab}.
     */
    public static final TypedKey<LootTable> BLOCKS_SANDSTONE_SLAB = create("blocks/sandstone_slab");

    /**
     * Key for {@code minecraft:blocks/sandstone_stairs}.
     */
    public static final TypedKey<LootTable> BLOCKS_SANDSTONE_STAIRS = create("blocks/sandstone_stairs");

    /**
     * Key for {@code minecraft:blocks/sandstone_wall}.
     */
    public static final TypedKey<LootTable> BLOCKS_SANDSTONE_WALL = create("blocks/sandstone_wall");

    /**
     * Key for {@code minecraft:blocks/scaffolding}.
     */
    public static final TypedKey<LootTable> BLOCKS_SCAFFOLDING = create("blocks/scaffolding");

    /**
     * Key for {@code minecraft:blocks/sculk}.
     */
    public static final TypedKey<LootTable> BLOCKS_SCULK = create("blocks/sculk");

    /**
     * Key for {@code minecraft:blocks/sculk_catalyst}.
     */
    public static final TypedKey<LootTable> BLOCKS_SCULK_CATALYST = create("blocks/sculk_catalyst");

    /**
     * Key for {@code minecraft:blocks/sculk_sensor}.
     */
    public static final TypedKey<LootTable> BLOCKS_SCULK_SENSOR = create("blocks/sculk_sensor");

    /**
     * Key for {@code minecraft:blocks/sculk_shrieker}.
     */
    public static final TypedKey<LootTable> BLOCKS_SCULK_SHRIEKER = create("blocks/sculk_shrieker");

    /**
     * Key for {@code minecraft:blocks/sculk_vein}.
     */
    public static final TypedKey<LootTable> BLOCKS_SCULK_VEIN = create("blocks/sculk_vein");

    /**
     * Key for {@code minecraft:blocks/sea_lantern}.
     */
    public static final TypedKey<LootTable> BLOCKS_SEA_LANTERN = create("blocks/sea_lantern");

    /**
     * Key for {@code minecraft:blocks/sea_pickle}.
     */
    public static final TypedKey<LootTable> BLOCKS_SEA_PICKLE = create("blocks/sea_pickle");

    /**
     * Key for {@code minecraft:blocks/seagrass}.
     */
    public static final TypedKey<LootTable> BLOCKS_SEAGRASS = create("blocks/seagrass");

    /**
     * Key for {@code minecraft:blocks/shelf_mushroom}.
     */
    public static final TypedKey<LootTable> BLOCKS_SHELF_MUSHROOM = create("blocks/shelf_mushroom");

    /**
     * Key for {@code minecraft:blocks/short_dry_grass}.
     */
    public static final TypedKey<LootTable> BLOCKS_SHORT_DRY_GRASS = create("blocks/short_dry_grass");

    /**
     * Key for {@code minecraft:blocks/short_grass}.
     */
    public static final TypedKey<LootTable> BLOCKS_SHORT_GRASS = create("blocks/short_grass");

    /**
     * Key for {@code minecraft:blocks/shroomlight}.
     */
    public static final TypedKey<LootTable> BLOCKS_SHROOMLIGHT = create("blocks/shroomlight");

    /**
     * Key for {@code minecraft:blocks/shulker_box}.
     */
    public static final TypedKey<LootTable> BLOCKS_SHULKER_BOX = create("blocks/shulker_box");

    /**
     * Key for {@code minecraft:blocks/skeleton_skull}.
     */
    public static final TypedKey<LootTable> BLOCKS_SKELETON_SKULL = create("blocks/skeleton_skull");

    /**
     * Key for {@code minecraft:blocks/slime_block}.
     */
    public static final TypedKey<LootTable> BLOCKS_SLIME_BLOCK = create("blocks/slime_block");

    /**
     * Key for {@code minecraft:blocks/small_amethyst_bud}.
     */
    public static final TypedKey<LootTable> BLOCKS_SMALL_AMETHYST_BUD = create("blocks/small_amethyst_bud");

    /**
     * Key for {@code minecraft:blocks/small_dripleaf}.
     */
    public static final TypedKey<LootTable> BLOCKS_SMALL_DRIPLEAF = create("blocks/small_dripleaf");

    /**
     * Key for {@code minecraft:blocks/smithing_table}.
     */
    public static final TypedKey<LootTable> BLOCKS_SMITHING_TABLE = create("blocks/smithing_table");

    /**
     * Key for {@code minecraft:blocks/smoker}.
     */
    public static final TypedKey<LootTable> BLOCKS_SMOKER = create("blocks/smoker");

    /**
     * Key for {@code minecraft:blocks/smooth_basalt}.
     */
    public static final TypedKey<LootTable> BLOCKS_SMOOTH_BASALT = create("blocks/smooth_basalt");

    /**
     * Key for {@code minecraft:blocks/smooth_quartz}.
     */
    public static final TypedKey<LootTable> BLOCKS_SMOOTH_QUARTZ = create("blocks/smooth_quartz");

    /**
     * Key for {@code minecraft:blocks/smooth_quartz_slab}.
     */
    public static final TypedKey<LootTable> BLOCKS_SMOOTH_QUARTZ_SLAB = create("blocks/smooth_quartz_slab");

    /**
     * Key for {@code minecraft:blocks/smooth_quartz_stairs}.
     */
    public static final TypedKey<LootTable> BLOCKS_SMOOTH_QUARTZ_STAIRS = create("blocks/smooth_quartz_stairs");

    /**
     * Key for {@code minecraft:blocks/smooth_red_sandstone}.
     */
    public static final TypedKey<LootTable> BLOCKS_SMOOTH_RED_SANDSTONE = create("blocks/smooth_red_sandstone");

    /**
     * Key for {@code minecraft:blocks/smooth_red_sandstone_slab}.
     */
    public static final TypedKey<LootTable> BLOCKS_SMOOTH_RED_SANDSTONE_SLAB = create("blocks/smooth_red_sandstone_slab");

    /**
     * Key for {@code minecraft:blocks/smooth_red_sandstone_stairs}.
     */
    public static final TypedKey<LootTable> BLOCKS_SMOOTH_RED_SANDSTONE_STAIRS = create("blocks/smooth_red_sandstone_stairs");

    /**
     * Key for {@code minecraft:blocks/smooth_sandstone}.
     */
    public static final TypedKey<LootTable> BLOCKS_SMOOTH_SANDSTONE = create("blocks/smooth_sandstone");

    /**
     * Key for {@code minecraft:blocks/smooth_sandstone_slab}.
     */
    public static final TypedKey<LootTable> BLOCKS_SMOOTH_SANDSTONE_SLAB = create("blocks/smooth_sandstone_slab");

    /**
     * Key for {@code minecraft:blocks/smooth_sandstone_stairs}.
     */
    public static final TypedKey<LootTable> BLOCKS_SMOOTH_SANDSTONE_STAIRS = create("blocks/smooth_sandstone_stairs");

    /**
     * Key for {@code minecraft:blocks/smooth_stone}.
     */
    public static final TypedKey<LootTable> BLOCKS_SMOOTH_STONE = create("blocks/smooth_stone");

    /**
     * Key for {@code minecraft:blocks/smooth_stone_slab}.
     */
    public static final TypedKey<LootTable> BLOCKS_SMOOTH_STONE_SLAB = create("blocks/smooth_stone_slab");

    /**
     * Key for {@code minecraft:blocks/sniffer_egg}.
     */
    public static final TypedKey<LootTable> BLOCKS_SNIFFER_EGG = create("blocks/sniffer_egg");

    /**
     * Key for {@code minecraft:blocks/snow}.
     */
    public static final TypedKey<LootTable> BLOCKS_SNOW = create("blocks/snow");

    /**
     * Key for {@code minecraft:blocks/snow_block}.
     */
    public static final TypedKey<LootTable> BLOCKS_SNOW_BLOCK = create("blocks/snow_block");

    /**
     * Key for {@code minecraft:blocks/snow_brick_slab}.
     */
    public static final TypedKey<LootTable> BLOCKS_SNOW_BRICK_SLAB = create("blocks/snow_brick_slab");

    /**
     * Key for {@code minecraft:blocks/snow_brick_stairs}.
     */
    public static final TypedKey<LootTable> BLOCKS_SNOW_BRICK_STAIRS = create("blocks/snow_brick_stairs");

    /**
     * Key for {@code minecraft:blocks/snow_brick_wall}.
     */
    public static final TypedKey<LootTable> BLOCKS_SNOW_BRICK_WALL = create("blocks/snow_brick_wall");

    /**
     * Key for {@code minecraft:blocks/snow_bricks}.
     */
    public static final TypedKey<LootTable> BLOCKS_SNOW_BRICKS = create("blocks/snow_bricks");

    /**
     * Key for {@code minecraft:blocks/soul_campfire}.
     */
    public static final TypedKey<LootTable> BLOCKS_SOUL_CAMPFIRE = create("blocks/soul_campfire");

    /**
     * Key for {@code minecraft:blocks/soul_fire}.
     */
    public static final TypedKey<LootTable> BLOCKS_SOUL_FIRE = create("blocks/soul_fire");

    /**
     * Key for {@code minecraft:blocks/soul_lantern}.
     */
    public static final TypedKey<LootTable> BLOCKS_SOUL_LANTERN = create("blocks/soul_lantern");

    /**
     * Key for {@code minecraft:blocks/soul_sand}.
     */
    public static final TypedKey<LootTable> BLOCKS_SOUL_SAND = create("blocks/soul_sand");

    /**
     * Key for {@code minecraft:blocks/soul_soil}.
     */
    public static final TypedKey<LootTable> BLOCKS_SOUL_SOIL = create("blocks/soul_soil");

    /**
     * Key for {@code minecraft:blocks/soul_torch}.
     */
    public static final TypedKey<LootTable> BLOCKS_SOUL_TORCH = create("blocks/soul_torch");

    /**
     * Key for {@code minecraft:blocks/spawner}.
     */
    public static final TypedKey<LootTable> BLOCKS_SPAWNER = create("blocks/spawner");

    /**
     * Key for {@code minecraft:blocks/sponge}.
     */
    public static final TypedKey<LootTable> BLOCKS_SPONGE = create("blocks/sponge");

    /**
     * Key for {@code minecraft:blocks/spore_blossom}.
     */
    public static final TypedKey<LootTable> BLOCKS_SPORE_BLOSSOM = create("blocks/spore_blossom");

    /**
     * Key for {@code minecraft:blocks/spruce_button}.
     */
    public static final TypedKey<LootTable> BLOCKS_SPRUCE_BUTTON = create("blocks/spruce_button");

    /**
     * Key for {@code minecraft:blocks/spruce_door}.
     */
    public static final TypedKey<LootTable> BLOCKS_SPRUCE_DOOR = create("blocks/spruce_door");

    /**
     * Key for {@code minecraft:blocks/spruce_fence}.
     */
    public static final TypedKey<LootTable> BLOCKS_SPRUCE_FENCE = create("blocks/spruce_fence");

    /**
     * Key for {@code minecraft:blocks/spruce_fence_gate}.
     */
    public static final TypedKey<LootTable> BLOCKS_SPRUCE_FENCE_GATE = create("blocks/spruce_fence_gate");

    /**
     * Key for {@code minecraft:blocks/spruce_hanging_sign}.
     */
    public static final TypedKey<LootTable> BLOCKS_SPRUCE_HANGING_SIGN = create("blocks/spruce_hanging_sign");

    /**
     * Key for {@code minecraft:blocks/spruce_leaves}.
     */
    public static final TypedKey<LootTable> BLOCKS_SPRUCE_LEAVES = create("blocks/spruce_leaves");

    /**
     * Key for {@code minecraft:blocks/spruce_log}.
     */
    public static final TypedKey<LootTable> BLOCKS_SPRUCE_LOG = create("blocks/spruce_log");

    /**
     * Key for {@code minecraft:blocks/spruce_planks}.
     */
    public static final TypedKey<LootTable> BLOCKS_SPRUCE_PLANKS = create("blocks/spruce_planks");

    /**
     * Key for {@code minecraft:blocks/spruce_pressure_plate}.
     */
    public static final TypedKey<LootTable> BLOCKS_SPRUCE_PRESSURE_PLATE = create("blocks/spruce_pressure_plate");

    /**
     * Key for {@code minecraft:blocks/spruce_sapling}.
     */
    public static final TypedKey<LootTable> BLOCKS_SPRUCE_SAPLING = create("blocks/spruce_sapling");

    /**
     * Key for {@code minecraft:blocks/spruce_shelf}.
     */
    public static final TypedKey<LootTable> BLOCKS_SPRUCE_SHELF = create("blocks/spruce_shelf");

    /**
     * Key for {@code minecraft:blocks/spruce_sign}.
     */
    public static final TypedKey<LootTable> BLOCKS_SPRUCE_SIGN = create("blocks/spruce_sign");

    /**
     * Key for {@code minecraft:blocks/spruce_slab}.
     */
    public static final TypedKey<LootTable> BLOCKS_SPRUCE_SLAB = create("blocks/spruce_slab");

    /**
     * Key for {@code minecraft:blocks/spruce_stairs}.
     */
    public static final TypedKey<LootTable> BLOCKS_SPRUCE_STAIRS = create("blocks/spruce_stairs");

    /**
     * Key for {@code minecraft:blocks/spruce_trapdoor}.
     */
    public static final TypedKey<LootTable> BLOCKS_SPRUCE_TRAPDOOR = create("blocks/spruce_trapdoor");

    /**
     * Key for {@code minecraft:blocks/spruce_wood}.
     */
    public static final TypedKey<LootTable> BLOCKS_SPRUCE_WOOD = create("blocks/spruce_wood");

    /**
     * Key for {@code minecraft:blocks/sticky_piston}.
     */
    public static final TypedKey<LootTable> BLOCKS_STICKY_PISTON = create("blocks/sticky_piston");

    /**
     * Key for {@code minecraft:blocks/stone}.
     */
    public static final TypedKey<LootTable> BLOCKS_STONE = create("blocks/stone");

    /**
     * Key for {@code minecraft:blocks/stone_brick_slab}.
     */
    public static final TypedKey<LootTable> BLOCKS_STONE_BRICK_SLAB = create("blocks/stone_brick_slab");

    /**
     * Key for {@code minecraft:blocks/stone_brick_stairs}.
     */
    public static final TypedKey<LootTable> BLOCKS_STONE_BRICK_STAIRS = create("blocks/stone_brick_stairs");

    /**
     * Key for {@code minecraft:blocks/stone_brick_wall}.
     */
    public static final TypedKey<LootTable> BLOCKS_STONE_BRICK_WALL = create("blocks/stone_brick_wall");

    /**
     * Key for {@code minecraft:blocks/stone_bricks}.
     */
    public static final TypedKey<LootTable> BLOCKS_STONE_BRICKS = create("blocks/stone_bricks");

    /**
     * Key for {@code minecraft:blocks/stone_button}.
     */
    public static final TypedKey<LootTable> BLOCKS_STONE_BUTTON = create("blocks/stone_button");

    /**
     * Key for {@code minecraft:blocks/stone_pressure_plate}.
     */
    public static final TypedKey<LootTable> BLOCKS_STONE_PRESSURE_PLATE = create("blocks/stone_pressure_plate");

    /**
     * Key for {@code minecraft:blocks/stone_slab}.
     */
    public static final TypedKey<LootTable> BLOCKS_STONE_SLAB = create("blocks/stone_slab");

    /**
     * Key for {@code minecraft:blocks/stone_stairs}.
     */
    public static final TypedKey<LootTable> BLOCKS_STONE_STAIRS = create("blocks/stone_stairs");

    /**
     * Key for {@code minecraft:blocks/stonecutter}.
     */
    public static final TypedKey<LootTable> BLOCKS_STONECUTTER = create("blocks/stonecutter");

    /**
     * Key for {@code minecraft:blocks/straw_bed}.
     */
    public static final TypedKey<LootTable> BLOCKS_STRAW_BED = create("blocks/straw_bed");

    /**
     * Key for {@code minecraft:blocks/stripped_acacia_log}.
     */
    public static final TypedKey<LootTable> BLOCKS_STRIPPED_ACACIA_LOG = create("blocks/stripped_acacia_log");

    /**
     * Key for {@code minecraft:blocks/stripped_acacia_wood}.
     */
    public static final TypedKey<LootTable> BLOCKS_STRIPPED_ACACIA_WOOD = create("blocks/stripped_acacia_wood");

    /**
     * Key for {@code minecraft:blocks/stripped_bamboo_block}.
     */
    public static final TypedKey<LootTable> BLOCKS_STRIPPED_BAMBOO_BLOCK = create("blocks/stripped_bamboo_block");

    /**
     * Key for {@code minecraft:blocks/stripped_birch_log}.
     */
    public static final TypedKey<LootTable> BLOCKS_STRIPPED_BIRCH_LOG = create("blocks/stripped_birch_log");

    /**
     * Key for {@code minecraft:blocks/stripped_birch_wood}.
     */
    public static final TypedKey<LootTable> BLOCKS_STRIPPED_BIRCH_WOOD = create("blocks/stripped_birch_wood");

    /**
     * Key for {@code minecraft:blocks/stripped_cherry_log}.
     */
    public static final TypedKey<LootTable> BLOCKS_STRIPPED_CHERRY_LOG = create("blocks/stripped_cherry_log");

    /**
     * Key for {@code minecraft:blocks/stripped_cherry_wood}.
     */
    public static final TypedKey<LootTable> BLOCKS_STRIPPED_CHERRY_WOOD = create("blocks/stripped_cherry_wood");

    /**
     * Key for {@code minecraft:blocks/stripped_crimson_hyphae}.
     */
    public static final TypedKey<LootTable> BLOCKS_STRIPPED_CRIMSON_HYPHAE = create("blocks/stripped_crimson_hyphae");

    /**
     * Key for {@code minecraft:blocks/stripped_crimson_stem}.
     */
    public static final TypedKey<LootTable> BLOCKS_STRIPPED_CRIMSON_STEM = create("blocks/stripped_crimson_stem");

    /**
     * Key for {@code minecraft:blocks/stripped_dark_oak_log}.
     */
    public static final TypedKey<LootTable> BLOCKS_STRIPPED_DARK_OAK_LOG = create("blocks/stripped_dark_oak_log");

    /**
     * Key for {@code minecraft:blocks/stripped_dark_oak_wood}.
     */
    public static final TypedKey<LootTable> BLOCKS_STRIPPED_DARK_OAK_WOOD = create("blocks/stripped_dark_oak_wood");

    /**
     * Key for {@code minecraft:blocks/stripped_jungle_log}.
     */
    public static final TypedKey<LootTable> BLOCKS_STRIPPED_JUNGLE_LOG = create("blocks/stripped_jungle_log");

    /**
     * Key for {@code minecraft:blocks/stripped_jungle_wood}.
     */
    public static final TypedKey<LootTable> BLOCKS_STRIPPED_JUNGLE_WOOD = create("blocks/stripped_jungle_wood");

    /**
     * Key for {@code minecraft:blocks/stripped_mangrove_log}.
     */
    public static final TypedKey<LootTable> BLOCKS_STRIPPED_MANGROVE_LOG = create("blocks/stripped_mangrove_log");

    /**
     * Key for {@code minecraft:blocks/stripped_mangrove_wood}.
     */
    public static final TypedKey<LootTable> BLOCKS_STRIPPED_MANGROVE_WOOD = create("blocks/stripped_mangrove_wood");

    /**
     * Key for {@code minecraft:blocks/stripped_oak_log}.
     */
    public static final TypedKey<LootTable> BLOCKS_STRIPPED_OAK_LOG = create("blocks/stripped_oak_log");

    /**
     * Key for {@code minecraft:blocks/stripped_oak_wood}.
     */
    public static final TypedKey<LootTable> BLOCKS_STRIPPED_OAK_WOOD = create("blocks/stripped_oak_wood");

    /**
     * Key for {@code minecraft:blocks/stripped_pale_oak_log}.
     */
    public static final TypedKey<LootTable> BLOCKS_STRIPPED_PALE_OAK_LOG = create("blocks/stripped_pale_oak_log");

    /**
     * Key for {@code minecraft:blocks/stripped_pale_oak_wood}.
     */
    public static final TypedKey<LootTable> BLOCKS_STRIPPED_PALE_OAK_WOOD = create("blocks/stripped_pale_oak_wood");

    /**
     * Key for {@code minecraft:blocks/stripped_poplar_log}.
     */
    public static final TypedKey<LootTable> BLOCKS_STRIPPED_POPLAR_LOG = create("blocks/stripped_poplar_log");

    /**
     * Key for {@code minecraft:blocks/stripped_poplar_wood}.
     */
    public static final TypedKey<LootTable> BLOCKS_STRIPPED_POPLAR_WOOD = create("blocks/stripped_poplar_wood");

    /**
     * Key for {@code minecraft:blocks/stripped_spruce_log}.
     */
    public static final TypedKey<LootTable> BLOCKS_STRIPPED_SPRUCE_LOG = create("blocks/stripped_spruce_log");

    /**
     * Key for {@code minecraft:blocks/stripped_spruce_wood}.
     */
    public static final TypedKey<LootTable> BLOCKS_STRIPPED_SPRUCE_WOOD = create("blocks/stripped_spruce_wood");

    /**
     * Key for {@code minecraft:blocks/stripped_warped_hyphae}.
     */
    public static final TypedKey<LootTable> BLOCKS_STRIPPED_WARPED_HYPHAE = create("blocks/stripped_warped_hyphae");

    /**
     * Key for {@code minecraft:blocks/stripped_warped_stem}.
     */
    public static final TypedKey<LootTable> BLOCKS_STRIPPED_WARPED_STEM = create("blocks/stripped_warped_stem");

    /**
     * Key for {@code minecraft:blocks/sugar_cane}.
     */
    public static final TypedKey<LootTable> BLOCKS_SUGAR_CANE = create("blocks/sugar_cane");

    /**
     * Key for {@code minecraft:blocks/sulfur}.
     */
    public static final TypedKey<LootTable> BLOCKS_SULFUR = create("blocks/sulfur");

    /**
     * Key for {@code minecraft:blocks/sulfur_brick_slab}.
     */
    public static final TypedKey<LootTable> BLOCKS_SULFUR_BRICK_SLAB = create("blocks/sulfur_brick_slab");

    /**
     * Key for {@code minecraft:blocks/sulfur_brick_stairs}.
     */
    public static final TypedKey<LootTable> BLOCKS_SULFUR_BRICK_STAIRS = create("blocks/sulfur_brick_stairs");

    /**
     * Key for {@code minecraft:blocks/sulfur_brick_wall}.
     */
    public static final TypedKey<LootTable> BLOCKS_SULFUR_BRICK_WALL = create("blocks/sulfur_brick_wall");

    /**
     * Key for {@code minecraft:blocks/sulfur_bricks}.
     */
    public static final TypedKey<LootTable> BLOCKS_SULFUR_BRICKS = create("blocks/sulfur_bricks");

    /**
     * Key for {@code minecraft:blocks/sulfur_slab}.
     */
    public static final TypedKey<LootTable> BLOCKS_SULFUR_SLAB = create("blocks/sulfur_slab");

    /**
     * Key for {@code minecraft:blocks/sulfur_spike}.
     */
    public static final TypedKey<LootTable> BLOCKS_SULFUR_SPIKE = create("blocks/sulfur_spike");

    /**
     * Key for {@code minecraft:blocks/sulfur_stairs}.
     */
    public static final TypedKey<LootTable> BLOCKS_SULFUR_STAIRS = create("blocks/sulfur_stairs");

    /**
     * Key for {@code minecraft:blocks/sulfur_wall}.
     */
    public static final TypedKey<LootTable> BLOCKS_SULFUR_WALL = create("blocks/sulfur_wall");

    /**
     * Key for {@code minecraft:blocks/sunflower}.
     */
    public static final TypedKey<LootTable> BLOCKS_SUNFLOWER = create("blocks/sunflower");

    /**
     * Key for {@code minecraft:blocks/suspicious_gravel}.
     */
    public static final TypedKey<LootTable> BLOCKS_SUSPICIOUS_GRAVEL = create("blocks/suspicious_gravel");

    /**
     * Key for {@code minecraft:blocks/suspicious_sand}.
     */
    public static final TypedKey<LootTable> BLOCKS_SUSPICIOUS_SAND = create("blocks/suspicious_sand");

    /**
     * Key for {@code minecraft:blocks/sweet_berry_bush}.
     */
    public static final TypedKey<LootTable> BLOCKS_SWEET_BERRY_BUSH = create("blocks/sweet_berry_bush");

    /**
     * Key for {@code minecraft:blocks/tall_dry_grass}.
     */
    public static final TypedKey<LootTable> BLOCKS_TALL_DRY_GRASS = create("blocks/tall_dry_grass");

    /**
     * Key for {@code minecraft:blocks/tall_grass}.
     */
    public static final TypedKey<LootTable> BLOCKS_TALL_GRASS = create("blocks/tall_grass");

    /**
     * Key for {@code minecraft:blocks/tall_seagrass}.
     */
    public static final TypedKey<LootTable> BLOCKS_TALL_SEAGRASS = create("blocks/tall_seagrass");

    /**
     * Key for {@code minecraft:blocks/target}.
     */
    public static final TypedKey<LootTable> BLOCKS_TARGET = create("blocks/target");

    /**
     * Key for {@code minecraft:blocks/terracotta}.
     */
    public static final TypedKey<LootTable> BLOCKS_TERRACOTTA = create("blocks/terracotta");

    /**
     * Key for {@code minecraft:blocks/tinted_glass}.
     */
    public static final TypedKey<LootTable> BLOCKS_TINTED_GLASS = create("blocks/tinted_glass");

    /**
     * Key for {@code minecraft:blocks/tnt}.
     */
    public static final TypedKey<LootTable> BLOCKS_TNT = create("blocks/tnt");

    /**
     * Key for {@code minecraft:blocks/torch}.
     */
    public static final TypedKey<LootTable> BLOCKS_TORCH = create("blocks/torch");

    /**
     * Key for {@code minecraft:blocks/torchflower}.
     */
    public static final TypedKey<LootTable> BLOCKS_TORCHFLOWER = create("blocks/torchflower");

    /**
     * Key for {@code minecraft:blocks/torchflower_crop}.
     */
    public static final TypedKey<LootTable> BLOCKS_TORCHFLOWER_CROP = create("blocks/torchflower_crop");

    /**
     * Key for {@code minecraft:blocks/trapped_chest}.
     */
    public static final TypedKey<LootTable> BLOCKS_TRAPPED_CHEST = create("blocks/trapped_chest");

    /**
     * Key for {@code minecraft:blocks/trial_spawner}.
     */
    public static final TypedKey<LootTable> BLOCKS_TRIAL_SPAWNER = create("blocks/trial_spawner");

    /**
     * Key for {@code minecraft:blocks/tripwire}.
     */
    public static final TypedKey<LootTable> BLOCKS_TRIPWIRE = create("blocks/tripwire");

    /**
     * Key for {@code minecraft:blocks/tripwire_hook}.
     */
    public static final TypedKey<LootTable> BLOCKS_TRIPWIRE_HOOK = create("blocks/tripwire_hook");

    /**
     * Key for {@code minecraft:blocks/tube_coral}.
     */
    public static final TypedKey<LootTable> BLOCKS_TUBE_CORAL = create("blocks/tube_coral");

    /**
     * Key for {@code minecraft:blocks/tube_coral_block}.
     */
    public static final TypedKey<LootTable> BLOCKS_TUBE_CORAL_BLOCK = create("blocks/tube_coral_block");

    /**
     * Key for {@code minecraft:blocks/tube_coral_fan}.
     */
    public static final TypedKey<LootTable> BLOCKS_TUBE_CORAL_FAN = create("blocks/tube_coral_fan");

    /**
     * Key for {@code minecraft:blocks/tuff}.
     */
    public static final TypedKey<LootTable> BLOCKS_TUFF = create("blocks/tuff");

    /**
     * Key for {@code minecraft:blocks/tuff_brick_slab}.
     */
    public static final TypedKey<LootTable> BLOCKS_TUFF_BRICK_SLAB = create("blocks/tuff_brick_slab");

    /**
     * Key for {@code minecraft:blocks/tuff_brick_stairs}.
     */
    public static final TypedKey<LootTable> BLOCKS_TUFF_BRICK_STAIRS = create("blocks/tuff_brick_stairs");

    /**
     * Key for {@code minecraft:blocks/tuff_brick_wall}.
     */
    public static final TypedKey<LootTable> BLOCKS_TUFF_BRICK_WALL = create("blocks/tuff_brick_wall");

    /**
     * Key for {@code minecraft:blocks/tuff_bricks}.
     */
    public static final TypedKey<LootTable> BLOCKS_TUFF_BRICKS = create("blocks/tuff_bricks");

    /**
     * Key for {@code minecraft:blocks/tuff_slab}.
     */
    public static final TypedKey<LootTable> BLOCKS_TUFF_SLAB = create("blocks/tuff_slab");

    /**
     * Key for {@code minecraft:blocks/tuff_stairs}.
     */
    public static final TypedKey<LootTable> BLOCKS_TUFF_STAIRS = create("blocks/tuff_stairs");

    /**
     * Key for {@code minecraft:blocks/tuff_wall}.
     */
    public static final TypedKey<LootTable> BLOCKS_TUFF_WALL = create("blocks/tuff_wall");

    /**
     * Key for {@code minecraft:blocks/turtle_egg}.
     */
    public static final TypedKey<LootTable> BLOCKS_TURTLE_EGG = create("blocks/turtle_egg");

    /**
     * Key for {@code minecraft:blocks/twisting_vines}.
     */
    public static final TypedKey<LootTable> BLOCKS_TWISTING_VINES = create("blocks/twisting_vines");

    /**
     * Key for {@code minecraft:blocks/twisting_vines_plant}.
     */
    public static final TypedKey<LootTable> BLOCKS_TWISTING_VINES_PLANT = create("blocks/twisting_vines_plant");

    /**
     * Key for {@code minecraft:blocks/vault}.
     */
    public static final TypedKey<LootTable> BLOCKS_VAULT = create("blocks/vault");

    /**
     * Key for {@code minecraft:blocks/verdant_froglight}.
     */
    public static final TypedKey<LootTable> BLOCKS_VERDANT_FROGLIGHT = create("blocks/verdant_froglight");

    /**
     * Key for {@code minecraft:blocks/vine}.
     */
    public static final TypedKey<LootTable> BLOCKS_VINE = create("blocks/vine");

    /**
     * Key for {@code minecraft:blocks/warped_button}.
     */
    public static final TypedKey<LootTable> BLOCKS_WARPED_BUTTON = create("blocks/warped_button");

    /**
     * Key for {@code minecraft:blocks/warped_door}.
     */
    public static final TypedKey<LootTable> BLOCKS_WARPED_DOOR = create("blocks/warped_door");

    /**
     * Key for {@code minecraft:blocks/warped_fence}.
     */
    public static final TypedKey<LootTable> BLOCKS_WARPED_FENCE = create("blocks/warped_fence");

    /**
     * Key for {@code minecraft:blocks/warped_fence_gate}.
     */
    public static final TypedKey<LootTable> BLOCKS_WARPED_FENCE_GATE = create("blocks/warped_fence_gate");

    /**
     * Key for {@code minecraft:blocks/warped_fungus}.
     */
    public static final TypedKey<LootTable> BLOCKS_WARPED_FUNGUS = create("blocks/warped_fungus");

    /**
     * Key for {@code minecraft:blocks/warped_hanging_sign}.
     */
    public static final TypedKey<LootTable> BLOCKS_WARPED_HANGING_SIGN = create("blocks/warped_hanging_sign");

    /**
     * Key for {@code minecraft:blocks/warped_hyphae}.
     */
    public static final TypedKey<LootTable> BLOCKS_WARPED_HYPHAE = create("blocks/warped_hyphae");

    /**
     * Key for {@code minecraft:blocks/warped_nylium}.
     */
    public static final TypedKey<LootTable> BLOCKS_WARPED_NYLIUM = create("blocks/warped_nylium");

    /**
     * Key for {@code minecraft:blocks/warped_planks}.
     */
    public static final TypedKey<LootTable> BLOCKS_WARPED_PLANKS = create("blocks/warped_planks");

    /**
     * Key for {@code minecraft:blocks/warped_pressure_plate}.
     */
    public static final TypedKey<LootTable> BLOCKS_WARPED_PRESSURE_PLATE = create("blocks/warped_pressure_plate");

    /**
     * Key for {@code minecraft:blocks/warped_roots}.
     */
    public static final TypedKey<LootTable> BLOCKS_WARPED_ROOTS = create("blocks/warped_roots");

    /**
     * Key for {@code minecraft:blocks/warped_shelf}.
     */
    public static final TypedKey<LootTable> BLOCKS_WARPED_SHELF = create("blocks/warped_shelf");

    /**
     * Key for {@code minecraft:blocks/warped_sign}.
     */
    public static final TypedKey<LootTable> BLOCKS_WARPED_SIGN = create("blocks/warped_sign");

    /**
     * Key for {@code minecraft:blocks/warped_slab}.
     */
    public static final TypedKey<LootTable> BLOCKS_WARPED_SLAB = create("blocks/warped_slab");

    /**
     * Key for {@code minecraft:blocks/warped_stairs}.
     */
    public static final TypedKey<LootTable> BLOCKS_WARPED_STAIRS = create("blocks/warped_stairs");

    /**
     * Key for {@code minecraft:blocks/warped_stem}.
     */
    public static final TypedKey<LootTable> BLOCKS_WARPED_STEM = create("blocks/warped_stem");

    /**
     * Key for {@code minecraft:blocks/warped_trapdoor}.
     */
    public static final TypedKey<LootTable> BLOCKS_WARPED_TRAPDOOR = create("blocks/warped_trapdoor");

    /**
     * Key for {@code minecraft:blocks/warped_wart_block}.
     */
    public static final TypedKey<LootTable> BLOCKS_WARPED_WART_BLOCK = create("blocks/warped_wart_block");

    /**
     * Key for {@code minecraft:blocks/water_cauldron}.
     */
    public static final TypedKey<LootTable> BLOCKS_WATER_CAULDRON = create("blocks/water_cauldron");

    /**
     * Key for {@code minecraft:blocks/waxed_chiseled_copper}.
     */
    public static final TypedKey<LootTable> BLOCKS_WAXED_CHISELED_COPPER = create("blocks/waxed_chiseled_copper");

    /**
     * Key for {@code minecraft:blocks/waxed_copper_bars}.
     */
    public static final TypedKey<LootTable> BLOCKS_WAXED_COPPER_BARS = create("blocks/waxed_copper_bars");

    /**
     * Key for {@code minecraft:blocks/waxed_copper_block}.
     */
    public static final TypedKey<LootTable> BLOCKS_WAXED_COPPER_BLOCK = create("blocks/waxed_copper_block");

    /**
     * Key for {@code minecraft:blocks/waxed_copper_bulb}.
     */
    public static final TypedKey<LootTable> BLOCKS_WAXED_COPPER_BULB = create("blocks/waxed_copper_bulb");

    /**
     * Key for {@code minecraft:blocks/waxed_copper_chain}.
     */
    public static final TypedKey<LootTable> BLOCKS_WAXED_COPPER_CHAIN = create("blocks/waxed_copper_chain");

    /**
     * Key for {@code minecraft:blocks/waxed_copper_chest}.
     */
    public static final TypedKey<LootTable> BLOCKS_WAXED_COPPER_CHEST = create("blocks/waxed_copper_chest");

    /**
     * Key for {@code minecraft:blocks/waxed_copper_door}.
     */
    public static final TypedKey<LootTable> BLOCKS_WAXED_COPPER_DOOR = create("blocks/waxed_copper_door");

    /**
     * Key for {@code minecraft:blocks/waxed_copper_golem_statue}.
     */
    public static final TypedKey<LootTable> BLOCKS_WAXED_COPPER_GOLEM_STATUE = create("blocks/waxed_copper_golem_statue");

    /**
     * Key for {@code minecraft:blocks/waxed_copper_grate}.
     */
    public static final TypedKey<LootTable> BLOCKS_WAXED_COPPER_GRATE = create("blocks/waxed_copper_grate");

    /**
     * Key for {@code minecraft:blocks/waxed_copper_lantern}.
     */
    public static final TypedKey<LootTable> BLOCKS_WAXED_COPPER_LANTERN = create("blocks/waxed_copper_lantern");

    /**
     * Key for {@code minecraft:blocks/waxed_copper_trapdoor}.
     */
    public static final TypedKey<LootTable> BLOCKS_WAXED_COPPER_TRAPDOOR = create("blocks/waxed_copper_trapdoor");

    /**
     * Key for {@code minecraft:blocks/waxed_cut_copper}.
     */
    public static final TypedKey<LootTable> BLOCKS_WAXED_CUT_COPPER = create("blocks/waxed_cut_copper");

    /**
     * Key for {@code minecraft:blocks/waxed_cut_copper_slab}.
     */
    public static final TypedKey<LootTable> BLOCKS_WAXED_CUT_COPPER_SLAB = create("blocks/waxed_cut_copper_slab");

    /**
     * Key for {@code minecraft:blocks/waxed_cut_copper_stairs}.
     */
    public static final TypedKey<LootTable> BLOCKS_WAXED_CUT_COPPER_STAIRS = create("blocks/waxed_cut_copper_stairs");

    /**
     * Key for {@code minecraft:blocks/waxed_exposed_chiseled_copper}.
     */
    public static final TypedKey<LootTable> BLOCKS_WAXED_EXPOSED_CHISELED_COPPER = create("blocks/waxed_exposed_chiseled_copper");

    /**
     * Key for {@code minecraft:blocks/waxed_exposed_copper}.
     */
    public static final TypedKey<LootTable> BLOCKS_WAXED_EXPOSED_COPPER = create("blocks/waxed_exposed_copper");

    /**
     * Key for {@code minecraft:blocks/waxed_exposed_copper_bars}.
     */
    public static final TypedKey<LootTable> BLOCKS_WAXED_EXPOSED_COPPER_BARS = create("blocks/waxed_exposed_copper_bars");

    /**
     * Key for {@code minecraft:blocks/waxed_exposed_copper_bulb}.
     */
    public static final TypedKey<LootTable> BLOCKS_WAXED_EXPOSED_COPPER_BULB = create("blocks/waxed_exposed_copper_bulb");

    /**
     * Key for {@code minecraft:blocks/waxed_exposed_copper_chain}.
     */
    public static final TypedKey<LootTable> BLOCKS_WAXED_EXPOSED_COPPER_CHAIN = create("blocks/waxed_exposed_copper_chain");

    /**
     * Key for {@code minecraft:blocks/waxed_exposed_copper_chest}.
     */
    public static final TypedKey<LootTable> BLOCKS_WAXED_EXPOSED_COPPER_CHEST = create("blocks/waxed_exposed_copper_chest");

    /**
     * Key for {@code minecraft:blocks/waxed_exposed_copper_door}.
     */
    public static final TypedKey<LootTable> BLOCKS_WAXED_EXPOSED_COPPER_DOOR = create("blocks/waxed_exposed_copper_door");

    /**
     * Key for {@code minecraft:blocks/waxed_exposed_copper_golem_statue}.
     */
    public static final TypedKey<LootTable> BLOCKS_WAXED_EXPOSED_COPPER_GOLEM_STATUE = create("blocks/waxed_exposed_copper_golem_statue");

    /**
     * Key for {@code minecraft:blocks/waxed_exposed_copper_grate}.
     */
    public static final TypedKey<LootTable> BLOCKS_WAXED_EXPOSED_COPPER_GRATE = create("blocks/waxed_exposed_copper_grate");

    /**
     * Key for {@code minecraft:blocks/waxed_exposed_copper_lantern}.
     */
    public static final TypedKey<LootTable> BLOCKS_WAXED_EXPOSED_COPPER_LANTERN = create("blocks/waxed_exposed_copper_lantern");

    /**
     * Key for {@code minecraft:blocks/waxed_exposed_copper_trapdoor}.
     */
    public static final TypedKey<LootTable> BLOCKS_WAXED_EXPOSED_COPPER_TRAPDOOR = create("blocks/waxed_exposed_copper_trapdoor");

    /**
     * Key for {@code minecraft:blocks/waxed_exposed_cut_copper}.
     */
    public static final TypedKey<LootTable> BLOCKS_WAXED_EXPOSED_CUT_COPPER = create("blocks/waxed_exposed_cut_copper");

    /**
     * Key for {@code minecraft:blocks/waxed_exposed_cut_copper_slab}.
     */
    public static final TypedKey<LootTable> BLOCKS_WAXED_EXPOSED_CUT_COPPER_SLAB = create("blocks/waxed_exposed_cut_copper_slab");

    /**
     * Key for {@code minecraft:blocks/waxed_exposed_cut_copper_stairs}.
     */
    public static final TypedKey<LootTable> BLOCKS_WAXED_EXPOSED_CUT_COPPER_STAIRS = create("blocks/waxed_exposed_cut_copper_stairs");

    /**
     * Key for {@code minecraft:blocks/waxed_exposed_lightning_rod}.
     */
    public static final TypedKey<LootTable> BLOCKS_WAXED_EXPOSED_LIGHTNING_ROD = create("blocks/waxed_exposed_lightning_rod");

    /**
     * Key for {@code minecraft:blocks/waxed_lightning_rod}.
     */
    public static final TypedKey<LootTable> BLOCKS_WAXED_LIGHTNING_ROD = create("blocks/waxed_lightning_rod");

    /**
     * Key for {@code minecraft:blocks/waxed_oxidized_chiseled_copper}.
     */
    public static final TypedKey<LootTable> BLOCKS_WAXED_OXIDIZED_CHISELED_COPPER = create("blocks/waxed_oxidized_chiseled_copper");

    /**
     * Key for {@code minecraft:blocks/waxed_oxidized_copper}.
     */
    public static final TypedKey<LootTable> BLOCKS_WAXED_OXIDIZED_COPPER = create("blocks/waxed_oxidized_copper");

    /**
     * Key for {@code minecraft:blocks/waxed_oxidized_copper_bars}.
     */
    public static final TypedKey<LootTable> BLOCKS_WAXED_OXIDIZED_COPPER_BARS = create("blocks/waxed_oxidized_copper_bars");

    /**
     * Key for {@code minecraft:blocks/waxed_oxidized_copper_bulb}.
     */
    public static final TypedKey<LootTable> BLOCKS_WAXED_OXIDIZED_COPPER_BULB = create("blocks/waxed_oxidized_copper_bulb");

    /**
     * Key for {@code minecraft:blocks/waxed_oxidized_copper_chain}.
     */
    public static final TypedKey<LootTable> BLOCKS_WAXED_OXIDIZED_COPPER_CHAIN = create("blocks/waxed_oxidized_copper_chain");

    /**
     * Key for {@code minecraft:blocks/waxed_oxidized_copper_chest}.
     */
    public static final TypedKey<LootTable> BLOCKS_WAXED_OXIDIZED_COPPER_CHEST = create("blocks/waxed_oxidized_copper_chest");

    /**
     * Key for {@code minecraft:blocks/waxed_oxidized_copper_door}.
     */
    public static final TypedKey<LootTable> BLOCKS_WAXED_OXIDIZED_COPPER_DOOR = create("blocks/waxed_oxidized_copper_door");

    /**
     * Key for {@code minecraft:blocks/waxed_oxidized_copper_golem_statue}.
     */
    public static final TypedKey<LootTable> BLOCKS_WAXED_OXIDIZED_COPPER_GOLEM_STATUE = create("blocks/waxed_oxidized_copper_golem_statue");

    /**
     * Key for {@code minecraft:blocks/waxed_oxidized_copper_grate}.
     */
    public static final TypedKey<LootTable> BLOCKS_WAXED_OXIDIZED_COPPER_GRATE = create("blocks/waxed_oxidized_copper_grate");

    /**
     * Key for {@code minecraft:blocks/waxed_oxidized_copper_lantern}.
     */
    public static final TypedKey<LootTable> BLOCKS_WAXED_OXIDIZED_COPPER_LANTERN = create("blocks/waxed_oxidized_copper_lantern");

    /**
     * Key for {@code minecraft:blocks/waxed_oxidized_copper_trapdoor}.
     */
    public static final TypedKey<LootTable> BLOCKS_WAXED_OXIDIZED_COPPER_TRAPDOOR = create("blocks/waxed_oxidized_copper_trapdoor");

    /**
     * Key for {@code minecraft:blocks/waxed_oxidized_cut_copper}.
     */
    public static final TypedKey<LootTable> BLOCKS_WAXED_OXIDIZED_CUT_COPPER = create("blocks/waxed_oxidized_cut_copper");

    /**
     * Key for {@code minecraft:blocks/waxed_oxidized_cut_copper_slab}.
     */
    public static final TypedKey<LootTable> BLOCKS_WAXED_OXIDIZED_CUT_COPPER_SLAB = create("blocks/waxed_oxidized_cut_copper_slab");

    /**
     * Key for {@code minecraft:blocks/waxed_oxidized_cut_copper_stairs}.
     */
    public static final TypedKey<LootTable> BLOCKS_WAXED_OXIDIZED_CUT_COPPER_STAIRS = create("blocks/waxed_oxidized_cut_copper_stairs");

    /**
     * Key for {@code minecraft:blocks/waxed_oxidized_lightning_rod}.
     */
    public static final TypedKey<LootTable> BLOCKS_WAXED_OXIDIZED_LIGHTNING_ROD = create("blocks/waxed_oxidized_lightning_rod");

    /**
     * Key for {@code minecraft:blocks/waxed_weathered_chiseled_copper}.
     */
    public static final TypedKey<LootTable> BLOCKS_WAXED_WEATHERED_CHISELED_COPPER = create("blocks/waxed_weathered_chiseled_copper");

    /**
     * Key for {@code minecraft:blocks/waxed_weathered_copper}.
     */
    public static final TypedKey<LootTable> BLOCKS_WAXED_WEATHERED_COPPER = create("blocks/waxed_weathered_copper");

    /**
     * Key for {@code minecraft:blocks/waxed_weathered_copper_bars}.
     */
    public static final TypedKey<LootTable> BLOCKS_WAXED_WEATHERED_COPPER_BARS = create("blocks/waxed_weathered_copper_bars");

    /**
     * Key for {@code minecraft:blocks/waxed_weathered_copper_bulb}.
     */
    public static final TypedKey<LootTable> BLOCKS_WAXED_WEATHERED_COPPER_BULB = create("blocks/waxed_weathered_copper_bulb");

    /**
     * Key for {@code minecraft:blocks/waxed_weathered_copper_chain}.
     */
    public static final TypedKey<LootTable> BLOCKS_WAXED_WEATHERED_COPPER_CHAIN = create("blocks/waxed_weathered_copper_chain");

    /**
     * Key for {@code minecraft:blocks/waxed_weathered_copper_chest}.
     */
    public static final TypedKey<LootTable> BLOCKS_WAXED_WEATHERED_COPPER_CHEST = create("blocks/waxed_weathered_copper_chest");

    /**
     * Key for {@code minecraft:blocks/waxed_weathered_copper_door}.
     */
    public static final TypedKey<LootTable> BLOCKS_WAXED_WEATHERED_COPPER_DOOR = create("blocks/waxed_weathered_copper_door");

    /**
     * Key for {@code minecraft:blocks/waxed_weathered_copper_golem_statue}.
     */
    public static final TypedKey<LootTable> BLOCKS_WAXED_WEATHERED_COPPER_GOLEM_STATUE = create("blocks/waxed_weathered_copper_golem_statue");

    /**
     * Key for {@code minecraft:blocks/waxed_weathered_copper_grate}.
     */
    public static final TypedKey<LootTable> BLOCKS_WAXED_WEATHERED_COPPER_GRATE = create("blocks/waxed_weathered_copper_grate");

    /**
     * Key for {@code minecraft:blocks/waxed_weathered_copper_lantern}.
     */
    public static final TypedKey<LootTable> BLOCKS_WAXED_WEATHERED_COPPER_LANTERN = create("blocks/waxed_weathered_copper_lantern");

    /**
     * Key for {@code minecraft:blocks/waxed_weathered_copper_trapdoor}.
     */
    public static final TypedKey<LootTable> BLOCKS_WAXED_WEATHERED_COPPER_TRAPDOOR = create("blocks/waxed_weathered_copper_trapdoor");

    /**
     * Key for {@code minecraft:blocks/waxed_weathered_cut_copper}.
     */
    public static final TypedKey<LootTable> BLOCKS_WAXED_WEATHERED_CUT_COPPER = create("blocks/waxed_weathered_cut_copper");

    /**
     * Key for {@code minecraft:blocks/waxed_weathered_cut_copper_slab}.
     */
    public static final TypedKey<LootTable> BLOCKS_WAXED_WEATHERED_CUT_COPPER_SLAB = create("blocks/waxed_weathered_cut_copper_slab");

    /**
     * Key for {@code minecraft:blocks/waxed_weathered_cut_copper_stairs}.
     */
    public static final TypedKey<LootTable> BLOCKS_WAXED_WEATHERED_CUT_COPPER_STAIRS = create("blocks/waxed_weathered_cut_copper_stairs");

    /**
     * Key for {@code minecraft:blocks/waxed_weathered_lightning_rod}.
     */
    public static final TypedKey<LootTable> BLOCKS_WAXED_WEATHERED_LIGHTNING_ROD = create("blocks/waxed_weathered_lightning_rod");

    /**
     * Key for {@code minecraft:blocks/weathered_chiseled_copper}.
     */
    public static final TypedKey<LootTable> BLOCKS_WEATHERED_CHISELED_COPPER = create("blocks/weathered_chiseled_copper");

    /**
     * Key for {@code minecraft:blocks/weathered_copper}.
     */
    public static final TypedKey<LootTable> BLOCKS_WEATHERED_COPPER = create("blocks/weathered_copper");

    /**
     * Key for {@code minecraft:blocks/weathered_copper_bars}.
     */
    public static final TypedKey<LootTable> BLOCKS_WEATHERED_COPPER_BARS = create("blocks/weathered_copper_bars");

    /**
     * Key for {@code minecraft:blocks/weathered_copper_bulb}.
     */
    public static final TypedKey<LootTable> BLOCKS_WEATHERED_COPPER_BULB = create("blocks/weathered_copper_bulb");

    /**
     * Key for {@code minecraft:blocks/weathered_copper_chain}.
     */
    public static final TypedKey<LootTable> BLOCKS_WEATHERED_COPPER_CHAIN = create("blocks/weathered_copper_chain");

    /**
     * Key for {@code minecraft:blocks/weathered_copper_chest}.
     */
    public static final TypedKey<LootTable> BLOCKS_WEATHERED_COPPER_CHEST = create("blocks/weathered_copper_chest");

    /**
     * Key for {@code minecraft:blocks/weathered_copper_door}.
     */
    public static final TypedKey<LootTable> BLOCKS_WEATHERED_COPPER_DOOR = create("blocks/weathered_copper_door");

    /**
     * Key for {@code minecraft:blocks/weathered_copper_golem_statue}.
     */
    public static final TypedKey<LootTable> BLOCKS_WEATHERED_COPPER_GOLEM_STATUE = create("blocks/weathered_copper_golem_statue");

    /**
     * Key for {@code minecraft:blocks/weathered_copper_grate}.
     */
    public static final TypedKey<LootTable> BLOCKS_WEATHERED_COPPER_GRATE = create("blocks/weathered_copper_grate");

    /**
     * Key for {@code minecraft:blocks/weathered_copper_lantern}.
     */
    public static final TypedKey<LootTable> BLOCKS_WEATHERED_COPPER_LANTERN = create("blocks/weathered_copper_lantern");

    /**
     * Key for {@code minecraft:blocks/weathered_copper_trapdoor}.
     */
    public static final TypedKey<LootTable> BLOCKS_WEATHERED_COPPER_TRAPDOOR = create("blocks/weathered_copper_trapdoor");

    /**
     * Key for {@code minecraft:blocks/weathered_cut_copper}.
     */
    public static final TypedKey<LootTable> BLOCKS_WEATHERED_CUT_COPPER = create("blocks/weathered_cut_copper");

    /**
     * Key for {@code minecraft:blocks/weathered_cut_copper_slab}.
     */
    public static final TypedKey<LootTable> BLOCKS_WEATHERED_CUT_COPPER_SLAB = create("blocks/weathered_cut_copper_slab");

    /**
     * Key for {@code minecraft:blocks/weathered_cut_copper_stairs}.
     */
    public static final TypedKey<LootTable> BLOCKS_WEATHERED_CUT_COPPER_STAIRS = create("blocks/weathered_cut_copper_stairs");

    /**
     * Key for {@code minecraft:blocks/weathered_lightning_rod}.
     */
    public static final TypedKey<LootTable> BLOCKS_WEATHERED_LIGHTNING_ROD = create("blocks/weathered_lightning_rod");

    /**
     * Key for {@code minecraft:blocks/weeping_vines}.
     */
    public static final TypedKey<LootTable> BLOCKS_WEEPING_VINES = create("blocks/weeping_vines");

    /**
     * Key for {@code minecraft:blocks/weeping_vines_plant}.
     */
    public static final TypedKey<LootTable> BLOCKS_WEEPING_VINES_PLANT = create("blocks/weeping_vines_plant");

    /**
     * Key for {@code minecraft:blocks/wet_sponge}.
     */
    public static final TypedKey<LootTable> BLOCKS_WET_SPONGE = create("blocks/wet_sponge");

    /**
     * Key for {@code minecraft:blocks/wheat}.
     */
    public static final TypedKey<LootTable> BLOCKS_WHEAT = create("blocks/wheat");

    /**
     * Key for {@code minecraft:blocks/white_banner}.
     */
    public static final TypedKey<LootTable> BLOCKS_WHITE_BANNER = create("blocks/white_banner");

    /**
     * Key for {@code minecraft:blocks/white_bed}.
     */
    public static final TypedKey<LootTable> BLOCKS_WHITE_BED = create("blocks/white_bed");

    /**
     * Key for {@code minecraft:blocks/white_candle}.
     */
    public static final TypedKey<LootTable> BLOCKS_WHITE_CANDLE = create("blocks/white_candle");

    /**
     * Key for {@code minecraft:blocks/white_candle_cake}.
     */
    public static final TypedKey<LootTable> BLOCKS_WHITE_CANDLE_CAKE = create("blocks/white_candle_cake");

    /**
     * Key for {@code minecraft:blocks/white_carpet}.
     */
    public static final TypedKey<LootTable> BLOCKS_WHITE_CARPET = create("blocks/white_carpet");

    /**
     * Key for {@code minecraft:blocks/white_concrete}.
     */
    public static final TypedKey<LootTable> BLOCKS_WHITE_CONCRETE = create("blocks/white_concrete");

    /**
     * Key for {@code minecraft:blocks/white_concrete_powder}.
     */
    public static final TypedKey<LootTable> BLOCKS_WHITE_CONCRETE_POWDER = create("blocks/white_concrete_powder");

    /**
     * Key for {@code minecraft:blocks/white_concrete_slab}.
     */
    public static final TypedKey<LootTable> BLOCKS_WHITE_CONCRETE_SLAB = create("blocks/white_concrete_slab");

    /**
     * Key for {@code minecraft:blocks/white_concrete_stairs}.
     */
    public static final TypedKey<LootTable> BLOCKS_WHITE_CONCRETE_STAIRS = create("blocks/white_concrete_stairs");

    /**
     * Key for {@code minecraft:blocks/white_glazed_terracotta}.
     */
    public static final TypedKey<LootTable> BLOCKS_WHITE_GLAZED_TERRACOTTA = create("blocks/white_glazed_terracotta");

    /**
     * Key for {@code minecraft:blocks/white_shulker_box}.
     */
    public static final TypedKey<LootTable> BLOCKS_WHITE_SHULKER_BOX = create("blocks/white_shulker_box");

    /**
     * Key for {@code minecraft:blocks/white_stained_glass}.
     */
    public static final TypedKey<LootTable> BLOCKS_WHITE_STAINED_GLASS = create("blocks/white_stained_glass");

    /**
     * Key for {@code minecraft:blocks/white_stained_glass_pane}.
     */
    public static final TypedKey<LootTable> BLOCKS_WHITE_STAINED_GLASS_PANE = create("blocks/white_stained_glass_pane");

    /**
     * Key for {@code minecraft:blocks/white_terracotta}.
     */
    public static final TypedKey<LootTable> BLOCKS_WHITE_TERRACOTTA = create("blocks/white_terracotta");

    /**
     * Key for {@code minecraft:blocks/white_tulip}.
     */
    public static final TypedKey<LootTable> BLOCKS_WHITE_TULIP = create("blocks/white_tulip");

    /**
     * Key for {@code minecraft:blocks/white_wool}.
     */
    public static final TypedKey<LootTable> BLOCKS_WHITE_WOOL = create("blocks/white_wool");

    /**
     * Key for {@code minecraft:blocks/white_wool_slab}.
     */
    public static final TypedKey<LootTable> BLOCKS_WHITE_WOOL_SLAB = create("blocks/white_wool_slab");

    /**
     * Key for {@code minecraft:blocks/white_wool_stairs}.
     */
    public static final TypedKey<LootTable> BLOCKS_WHITE_WOOL_STAIRS = create("blocks/white_wool_stairs");

    /**
     * Key for {@code minecraft:blocks/wildflowers}.
     */
    public static final TypedKey<LootTable> BLOCKS_WILDFLOWERS = create("blocks/wildflowers");

    /**
     * Key for {@code minecraft:blocks/wither_rose}.
     */
    public static final TypedKey<LootTable> BLOCKS_WITHER_ROSE = create("blocks/wither_rose");

    /**
     * Key for {@code minecraft:blocks/wither_skeleton_skull}.
     */
    public static final TypedKey<LootTable> BLOCKS_WITHER_SKELETON_SKULL = create("blocks/wither_skeleton_skull");

    /**
     * Key for {@code minecraft:blocks/yellow_banner}.
     */
    public static final TypedKey<LootTable> BLOCKS_YELLOW_BANNER = create("blocks/yellow_banner");

    /**
     * Key for {@code minecraft:blocks/yellow_bed}.
     */
    public static final TypedKey<LootTable> BLOCKS_YELLOW_BED = create("blocks/yellow_bed");

    /**
     * Key for {@code minecraft:blocks/yellow_candle}.
     */
    public static final TypedKey<LootTable> BLOCKS_YELLOW_CANDLE = create("blocks/yellow_candle");

    /**
     * Key for {@code minecraft:blocks/yellow_candle_cake}.
     */
    public static final TypedKey<LootTable> BLOCKS_YELLOW_CANDLE_CAKE = create("blocks/yellow_candle_cake");

    /**
     * Key for {@code minecraft:blocks/yellow_carpet}.
     */
    public static final TypedKey<LootTable> BLOCKS_YELLOW_CARPET = create("blocks/yellow_carpet");

    /**
     * Key for {@code minecraft:blocks/yellow_concrete}.
     */
    public static final TypedKey<LootTable> BLOCKS_YELLOW_CONCRETE = create("blocks/yellow_concrete");

    /**
     * Key for {@code minecraft:blocks/yellow_concrete_powder}.
     */
    public static final TypedKey<LootTable> BLOCKS_YELLOW_CONCRETE_POWDER = create("blocks/yellow_concrete_powder");

    /**
     * Key for {@code minecraft:blocks/yellow_concrete_slab}.
     */
    public static final TypedKey<LootTable> BLOCKS_YELLOW_CONCRETE_SLAB = create("blocks/yellow_concrete_slab");

    /**
     * Key for {@code minecraft:blocks/yellow_concrete_stairs}.
     */
    public static final TypedKey<LootTable> BLOCKS_YELLOW_CONCRETE_STAIRS = create("blocks/yellow_concrete_stairs");

    /**
     * Key for {@code minecraft:blocks/yellow_glazed_terracotta}.
     */
    public static final TypedKey<LootTable> BLOCKS_YELLOW_GLAZED_TERRACOTTA = create("blocks/yellow_glazed_terracotta");

    /**
     * Key for {@code minecraft:blocks/yellow_poplar_leaves}.
     */
    public static final TypedKey<LootTable> BLOCKS_YELLOW_POPLAR_LEAVES = create("blocks/yellow_poplar_leaves");

    /**
     * Key for {@code minecraft:blocks/yellow_shulker_box}.
     */
    public static final TypedKey<LootTable> BLOCKS_YELLOW_SHULKER_BOX = create("blocks/yellow_shulker_box");

    /**
     * Key for {@code minecraft:blocks/yellow_stained_glass}.
     */
    public static final TypedKey<LootTable> BLOCKS_YELLOW_STAINED_GLASS = create("blocks/yellow_stained_glass");

    /**
     * Key for {@code minecraft:blocks/yellow_stained_glass_pane}.
     */
    public static final TypedKey<LootTable> BLOCKS_YELLOW_STAINED_GLASS_PANE = create("blocks/yellow_stained_glass_pane");

    /**
     * Key for {@code minecraft:blocks/yellow_terracotta}.
     */
    public static final TypedKey<LootTable> BLOCKS_YELLOW_TERRACOTTA = create("blocks/yellow_terracotta");

    /**
     * Key for {@code minecraft:blocks/yellow_wool}.
     */
    public static final TypedKey<LootTable> BLOCKS_YELLOW_WOOL = create("blocks/yellow_wool");

    /**
     * Key for {@code minecraft:blocks/yellow_wool_slab}.
     */
    public static final TypedKey<LootTable> BLOCKS_YELLOW_WOOL_SLAB = create("blocks/yellow_wool_slab");

    /**
     * Key for {@code minecraft:blocks/yellow_wool_stairs}.
     */
    public static final TypedKey<LootTable> BLOCKS_YELLOW_WOOL_STAIRS = create("blocks/yellow_wool_stairs");

    /**
     * Key for {@code minecraft:blocks/zombie_head}.
     */
    public static final TypedKey<LootTable> BLOCKS_ZOMBIE_HEAD = create("blocks/zombie_head");

    /**
     * Key for {@code minecraft:brush/armadillo}.
     */
    public static final TypedKey<LootTable> BRUSH_ARMADILLO = create("brush/armadillo");

    /**
     * Key for {@code minecraft:carve/pumpkin}.
     */
    public static final TypedKey<LootTable> CARVE_PUMPKIN = create("carve/pumpkin");

    /**
     * Key for {@code minecraft:charged_creeper/creeper}.
     */
    public static final TypedKey<LootTable> CHARGED_CREEPER_CREEPER = create("charged_creeper/creeper");

    /**
     * Key for {@code minecraft:charged_creeper/piglin}.
     */
    public static final TypedKey<LootTable> CHARGED_CREEPER_PIGLIN = create("charged_creeper/piglin");

    /**
     * Key for {@code minecraft:charged_creeper/root}.
     */
    public static final TypedKey<LootTable> CHARGED_CREEPER_ROOT = create("charged_creeper/root");

    /**
     * Key for {@code minecraft:charged_creeper/skeleton}.
     */
    public static final TypedKey<LootTable> CHARGED_CREEPER_SKELETON = create("charged_creeper/skeleton");

    /**
     * Key for {@code minecraft:charged_creeper/wither_skeleton}.
     */
    public static final TypedKey<LootTable> CHARGED_CREEPER_WITHER_SKELETON = create("charged_creeper/wither_skeleton");

    /**
     * Key for {@code minecraft:charged_creeper/zombie}.
     */
    public static final TypedKey<LootTable> CHARGED_CREEPER_ZOMBIE = create("charged_creeper/zombie");

    /**
     * Key for {@code minecraft:chests/abandoned_camp_common_chest}.
     */
    public static final TypedKey<LootTable> CHESTS_ABANDONED_CAMP_COMMON_CHEST = create("chests/abandoned_camp_common_chest");

    /**
     * Key for {@code minecraft:chests/abandoned_camp_secret_chest}.
     */
    public static final TypedKey<LootTable> CHESTS_ABANDONED_CAMP_SECRET_CHEST = create("chests/abandoned_camp_secret_chest");

    /**
     * Key for {@code minecraft:chests/abandoned_mineshaft}.
     */
    public static final TypedKey<LootTable> CHESTS_ABANDONED_MINESHAFT = create("chests/abandoned_mineshaft");

    /**
     * Key for {@code minecraft:chests/ancient_city}.
     */
    public static final TypedKey<LootTable> CHESTS_ANCIENT_CITY = create("chests/ancient_city");

    /**
     * Key for {@code minecraft:chests/ancient_city_ice_box}.
     */
    public static final TypedKey<LootTable> CHESTS_ANCIENT_CITY_ICE_BOX = create("chests/ancient_city_ice_box");

    /**
     * Key for {@code minecraft:chests/bastion_bridge}.
     */
    public static final TypedKey<LootTable> CHESTS_BASTION_BRIDGE = create("chests/bastion_bridge");

    /**
     * Key for {@code minecraft:chests/bastion_hoglin_stable}.
     */
    public static final TypedKey<LootTable> CHESTS_BASTION_HOGLIN_STABLE = create("chests/bastion_hoglin_stable");

    /**
     * Key for {@code minecraft:chests/bastion_other}.
     */
    public static final TypedKey<LootTable> CHESTS_BASTION_OTHER = create("chests/bastion_other");

    /**
     * Key for {@code minecraft:chests/bastion_treasure}.
     */
    public static final TypedKey<LootTable> CHESTS_BASTION_TREASURE = create("chests/bastion_treasure");

    /**
     * Key for {@code minecraft:chests/buried_treasure}.
     */
    public static final TypedKey<LootTable> CHESTS_BURIED_TREASURE = create("chests/buried_treasure");

    /**
     * Key for {@code minecraft:chests/desert_pyramid}.
     */
    public static final TypedKey<LootTable> CHESTS_DESERT_PYRAMID = create("chests/desert_pyramid");

    /**
     * Key for {@code minecraft:chests/end_city_treasure}.
     */
    public static final TypedKey<LootTable> CHESTS_END_CITY_TREASURE = create("chests/end_city_treasure");

    /**
     * Key for {@code minecraft:chests/igloo_chest}.
     */
    public static final TypedKey<LootTable> CHESTS_IGLOO_CHEST = create("chests/igloo_chest");

    /**
     * Key for {@code minecraft:chests/jungle_temple}.
     */
    public static final TypedKey<LootTable> CHESTS_JUNGLE_TEMPLE = create("chests/jungle_temple");

    /**
     * Key for {@code minecraft:chests/jungle_temple_dispenser}.
     */
    public static final TypedKey<LootTable> CHESTS_JUNGLE_TEMPLE_DISPENSER = create("chests/jungle_temple_dispenser");

    /**
     * Key for {@code minecraft:chests/nether_bridge}.
     */
    public static final TypedKey<LootTable> CHESTS_NETHER_BRIDGE = create("chests/nether_bridge");

    /**
     * Key for {@code minecraft:chests/pillager_outpost}.
     */
    public static final TypedKey<LootTable> CHESTS_PILLAGER_OUTPOST = create("chests/pillager_outpost");

    /**
     * Key for {@code minecraft:chests/ruined_portal}.
     */
    public static final TypedKey<LootTable> CHESTS_RUINED_PORTAL = create("chests/ruined_portal");

    /**
     * Key for {@code minecraft:chests/shipwreck_map}.
     */
    public static final TypedKey<LootTable> CHESTS_SHIPWRECK_MAP = create("chests/shipwreck_map");

    /**
     * Key for {@code minecraft:chests/shipwreck_supply}.
     */
    public static final TypedKey<LootTable> CHESTS_SHIPWRECK_SUPPLY = create("chests/shipwreck_supply");

    /**
     * Key for {@code minecraft:chests/shipwreck_treasure}.
     */
    public static final TypedKey<LootTable> CHESTS_SHIPWRECK_TREASURE = create("chests/shipwreck_treasure");

    /**
     * Key for {@code minecraft:chests/simple_dungeon}.
     */
    public static final TypedKey<LootTable> CHESTS_SIMPLE_DUNGEON = create("chests/simple_dungeon");

    /**
     * Key for {@code minecraft:chests/spawn_bonus_chest}.
     */
    public static final TypedKey<LootTable> CHESTS_SPAWN_BONUS_CHEST = create("chests/spawn_bonus_chest");

    /**
     * Key for {@code minecraft:chests/stronghold_corridor}.
     */
    public static final TypedKey<LootTable> CHESTS_STRONGHOLD_CORRIDOR = create("chests/stronghold_corridor");

    /**
     * Key for {@code minecraft:chests/stronghold_crossing}.
     */
    public static final TypedKey<LootTable> CHESTS_STRONGHOLD_CROSSING = create("chests/stronghold_crossing");

    /**
     * Key for {@code minecraft:chests/stronghold_library}.
     */
    public static final TypedKey<LootTable> CHESTS_STRONGHOLD_LIBRARY = create("chests/stronghold_library");

    /**
     * Key for {@code minecraft:chests/trial_chambers/corridor}.
     */
    public static final TypedKey<LootTable> CHESTS_TRIAL_CHAMBERS_CORRIDOR = create("chests/trial_chambers/corridor");

    /**
     * Key for {@code minecraft:chests/trial_chambers/entrance}.
     */
    public static final TypedKey<LootTable> CHESTS_TRIAL_CHAMBERS_ENTRANCE = create("chests/trial_chambers/entrance");

    /**
     * Key for {@code minecraft:chests/trial_chambers/intersection}.
     */
    public static final TypedKey<LootTable> CHESTS_TRIAL_CHAMBERS_INTERSECTION = create("chests/trial_chambers/intersection");

    /**
     * Key for {@code minecraft:chests/trial_chambers/intersection_barrel}.
     */
    public static final TypedKey<LootTable> CHESTS_TRIAL_CHAMBERS_INTERSECTION_BARREL = create("chests/trial_chambers/intersection_barrel");

    /**
     * Key for {@code minecraft:chests/trial_chambers/reward}.
     */
    public static final TypedKey<LootTable> CHESTS_TRIAL_CHAMBERS_REWARD = create("chests/trial_chambers/reward");

    /**
     * Key for {@code minecraft:chests/trial_chambers/reward_common}.
     */
    public static final TypedKey<LootTable> CHESTS_TRIAL_CHAMBERS_REWARD_COMMON = create("chests/trial_chambers/reward_common");

    /**
     * Key for {@code minecraft:chests/trial_chambers/reward_ominous}.
     */
    public static final TypedKey<LootTable> CHESTS_TRIAL_CHAMBERS_REWARD_OMINOUS = create("chests/trial_chambers/reward_ominous");

    /**
     * Key for {@code minecraft:chests/trial_chambers/reward_ominous_common}.
     */
    public static final TypedKey<LootTable> CHESTS_TRIAL_CHAMBERS_REWARD_OMINOUS_COMMON = create("chests/trial_chambers/reward_ominous_common");

    /**
     * Key for {@code minecraft:chests/trial_chambers/reward_ominous_rare}.
     */
    public static final TypedKey<LootTable> CHESTS_TRIAL_CHAMBERS_REWARD_OMINOUS_RARE = create("chests/trial_chambers/reward_ominous_rare");

    /**
     * Key for {@code minecraft:chests/trial_chambers/reward_ominous_unique}.
     */
    public static final TypedKey<LootTable> CHESTS_TRIAL_CHAMBERS_REWARD_OMINOUS_UNIQUE = create("chests/trial_chambers/reward_ominous_unique");

    /**
     * Key for {@code minecraft:chests/trial_chambers/reward_rare}.
     */
    public static final TypedKey<LootTable> CHESTS_TRIAL_CHAMBERS_REWARD_RARE = create("chests/trial_chambers/reward_rare");

    /**
     * Key for {@code minecraft:chests/trial_chambers/reward_unique}.
     */
    public static final TypedKey<LootTable> CHESTS_TRIAL_CHAMBERS_REWARD_UNIQUE = create("chests/trial_chambers/reward_unique");

    /**
     * Key for {@code minecraft:chests/trial_chambers/supply}.
     */
    public static final TypedKey<LootTable> CHESTS_TRIAL_CHAMBERS_SUPPLY = create("chests/trial_chambers/supply");

    /**
     * Key for {@code minecraft:chests/underwater_ruin_big}.
     */
    public static final TypedKey<LootTable> CHESTS_UNDERWATER_RUIN_BIG = create("chests/underwater_ruin_big");

    /**
     * Key for {@code minecraft:chests/underwater_ruin_small}.
     */
    public static final TypedKey<LootTable> CHESTS_UNDERWATER_RUIN_SMALL = create("chests/underwater_ruin_small");

    /**
     * Key for {@code minecraft:chests/village/village_armorer}.
     */
    public static final TypedKey<LootTable> CHESTS_VILLAGE_VILLAGE_ARMORER = create("chests/village/village_armorer");

    /**
     * Key for {@code minecraft:chests/village/village_butcher}.
     */
    public static final TypedKey<LootTable> CHESTS_VILLAGE_VILLAGE_BUTCHER = create("chests/village/village_butcher");

    /**
     * Key for {@code minecraft:chests/village/village_cartographer}.
     */
    public static final TypedKey<LootTable> CHESTS_VILLAGE_VILLAGE_CARTOGRAPHER = create("chests/village/village_cartographer");

    /**
     * Key for {@code minecraft:chests/village/village_desert_house}.
     */
    public static final TypedKey<LootTable> CHESTS_VILLAGE_VILLAGE_DESERT_HOUSE = create("chests/village/village_desert_house");

    /**
     * Key for {@code minecraft:chests/village/village_fisher}.
     */
    public static final TypedKey<LootTable> CHESTS_VILLAGE_VILLAGE_FISHER = create("chests/village/village_fisher");

    /**
     * Key for {@code minecraft:chests/village/village_fletcher}.
     */
    public static final TypedKey<LootTable> CHESTS_VILLAGE_VILLAGE_FLETCHER = create("chests/village/village_fletcher");

    /**
     * Key for {@code minecraft:chests/village/village_mason}.
     */
    public static final TypedKey<LootTable> CHESTS_VILLAGE_VILLAGE_MASON = create("chests/village/village_mason");

    /**
     * Key for {@code minecraft:chests/village/village_plains_house}.
     */
    public static final TypedKey<LootTable> CHESTS_VILLAGE_VILLAGE_PLAINS_HOUSE = create("chests/village/village_plains_house");

    /**
     * Key for {@code minecraft:chests/village/village_savanna_house}.
     */
    public static final TypedKey<LootTable> CHESTS_VILLAGE_VILLAGE_SAVANNA_HOUSE = create("chests/village/village_savanna_house");

    /**
     * Key for {@code minecraft:chests/village/village_shepherd}.
     */
    public static final TypedKey<LootTable> CHESTS_VILLAGE_VILLAGE_SHEPHERD = create("chests/village/village_shepherd");

    /**
     * Key for {@code minecraft:chests/village/village_snowy_house}.
     */
    public static final TypedKey<LootTable> CHESTS_VILLAGE_VILLAGE_SNOWY_HOUSE = create("chests/village/village_snowy_house");

    /**
     * Key for {@code minecraft:chests/village/village_taiga_house}.
     */
    public static final TypedKey<LootTable> CHESTS_VILLAGE_VILLAGE_TAIGA_HOUSE = create("chests/village/village_taiga_house");

    /**
     * Key for {@code minecraft:chests/village/village_tannery}.
     */
    public static final TypedKey<LootTable> CHESTS_VILLAGE_VILLAGE_TANNERY = create("chests/village/village_tannery");

    /**
     * Key for {@code minecraft:chests/village/village_temple}.
     */
    public static final TypedKey<LootTable> CHESTS_VILLAGE_VILLAGE_TEMPLE = create("chests/village/village_temple");

    /**
     * Key for {@code minecraft:chests/village/village_toolsmith}.
     */
    public static final TypedKey<LootTable> CHESTS_VILLAGE_VILLAGE_TOOLSMITH = create("chests/village/village_toolsmith");

    /**
     * Key for {@code minecraft:chests/village/village_weaponsmith}.
     */
    public static final TypedKey<LootTable> CHESTS_VILLAGE_VILLAGE_WEAPONSMITH = create("chests/village/village_weaponsmith");

    /**
     * Key for {@code minecraft:chests/woodland_mansion}.
     */
    public static final TypedKey<LootTable> CHESTS_WOODLAND_MANSION = create("chests/woodland_mansion");

    /**
     * Key for {@code minecraft:dispensers/trial_chambers/chamber}.
     */
    public static final TypedKey<LootTable> DISPENSERS_TRIAL_CHAMBERS_CHAMBER = create("dispensers/trial_chambers/chamber");

    /**
     * Key for {@code minecraft:dispensers/trial_chambers/corridor}.
     */
    public static final TypedKey<LootTable> DISPENSERS_TRIAL_CHAMBERS_CORRIDOR = create("dispensers/trial_chambers/corridor");

    /**
     * Key for {@code minecraft:dispensers/trial_chambers/water}.
     */
    public static final TypedKey<LootTable> DISPENSERS_TRIAL_CHAMBERS_WATER = create("dispensers/trial_chambers/water");

    /**
     * Key for {@code minecraft:entities/allay}.
     */
    public static final TypedKey<LootTable> ENTITIES_ALLAY = create("entities/allay");

    /**
     * Key for {@code minecraft:entities/armadillo}.
     */
    public static final TypedKey<LootTable> ENTITIES_ARMADILLO = create("entities/armadillo");

    /**
     * Key for {@code minecraft:entities/armor_stand}.
     */
    public static final TypedKey<LootTable> ENTITIES_ARMOR_STAND = create("entities/armor_stand");

    /**
     * Key for {@code minecraft:entities/axolotl}.
     */
    public static final TypedKey<LootTable> ENTITIES_AXOLOTL = create("entities/axolotl");

    /**
     * Key for {@code minecraft:entities/bat}.
     */
    public static final TypedKey<LootTable> ENTITIES_BAT = create("entities/bat");

    /**
     * Key for {@code minecraft:entities/bee}.
     */
    public static final TypedKey<LootTable> ENTITIES_BEE = create("entities/bee");

    /**
     * Key for {@code minecraft:entities/blaze}.
     */
    public static final TypedKey<LootTable> ENTITIES_BLAZE = create("entities/blaze");

    /**
     * Key for {@code minecraft:entities/bogged}.
     */
    public static final TypedKey<LootTable> ENTITIES_BOGGED = create("entities/bogged");

    /**
     * Key for {@code minecraft:entities/breeze}.
     */
    public static final TypedKey<LootTable> ENTITIES_BREEZE = create("entities/breeze");

    /**
     * Key for {@code minecraft:entities/camel}.
     */
    public static final TypedKey<LootTable> ENTITIES_CAMEL = create("entities/camel");

    /**
     * Key for {@code minecraft:entities/camel_husk}.
     */
    public static final TypedKey<LootTable> ENTITIES_CAMEL_HUSK = create("entities/camel_husk");

    /**
     * Key for {@code minecraft:entities/cat}.
     */
    public static final TypedKey<LootTable> ENTITIES_CAT = create("entities/cat");

    /**
     * Key for {@code minecraft:entities/cave_spider}.
     */
    public static final TypedKey<LootTable> ENTITIES_CAVE_SPIDER = create("entities/cave_spider");

    /**
     * Key for {@code minecraft:entities/chicken}.
     */
    public static final TypedKey<LootTable> ENTITIES_CHICKEN = create("entities/chicken");

    /**
     * Key for {@code minecraft:entities/cod}.
     */
    public static final TypedKey<LootTable> ENTITIES_COD = create("entities/cod");

    /**
     * Key for {@code minecraft:entities/copper_golem}.
     */
    public static final TypedKey<LootTable> ENTITIES_COPPER_GOLEM = create("entities/copper_golem");

    /**
     * Key for {@code minecraft:entities/cow}.
     */
    public static final TypedKey<LootTable> ENTITIES_COW = create("entities/cow");

    /**
     * Key for {@code minecraft:entities/creaking}.
     */
    public static final TypedKey<LootTable> ENTITIES_CREAKING = create("entities/creaking");

    /**
     * Key for {@code minecraft:entities/creeper}.
     */
    public static final TypedKey<LootTable> ENTITIES_CREEPER = create("entities/creeper");

    /**
     * Key for {@code minecraft:entities/dolphin}.
     */
    public static final TypedKey<LootTable> ENTITIES_DOLPHIN = create("entities/dolphin");

    /**
     * Key for {@code minecraft:entities/donkey}.
     */
    public static final TypedKey<LootTable> ENTITIES_DONKEY = create("entities/donkey");

    /**
     * Key for {@code minecraft:entities/drowned}.
     */
    public static final TypedKey<LootTable> ENTITIES_DROWNED = create("entities/drowned");

    /**
     * Key for {@code minecraft:entities/elder_guardian}.
     */
    public static final TypedKey<LootTable> ENTITIES_ELDER_GUARDIAN = create("entities/elder_guardian");

    /**
     * Key for {@code minecraft:entities/ender_dragon}.
     */
    public static final TypedKey<LootTable> ENTITIES_ENDER_DRAGON = create("entities/ender_dragon");

    /**
     * Key for {@code minecraft:entities/enderman}.
     */
    public static final TypedKey<LootTable> ENTITIES_ENDERMAN = create("entities/enderman");

    /**
     * Key for {@code minecraft:entities/endermite}.
     */
    public static final TypedKey<LootTable> ENTITIES_ENDERMITE = create("entities/endermite");

    /**
     * Key for {@code minecraft:entities/evoker}.
     */
    public static final TypedKey<LootTable> ENTITIES_EVOKER = create("entities/evoker");

    /**
     * Key for {@code minecraft:entities/fox}.
     */
    public static final TypedKey<LootTable> ENTITIES_FOX = create("entities/fox");

    /**
     * Key for {@code minecraft:entities/frog}.
     */
    public static final TypedKey<LootTable> ENTITIES_FROG = create("entities/frog");

    /**
     * Key for {@code minecraft:entities/frostbite}.
     */
    public static final TypedKey<LootTable> ENTITIES_FROSTBITE = create("entities/frostbite");

    /**
     * Key for {@code minecraft:entities/ghast}.
     */
    public static final TypedKey<LootTable> ENTITIES_GHAST = create("entities/ghast");

    /**
     * Key for {@code minecraft:entities/giant}.
     */
    public static final TypedKey<LootTable> ENTITIES_GIANT = create("entities/giant");

    /**
     * Key for {@code minecraft:entities/glow_squid}.
     */
    public static final TypedKey<LootTable> ENTITIES_GLOW_SQUID = create("entities/glow_squid");

    /**
     * Key for {@code minecraft:entities/goat}.
     */
    public static final TypedKey<LootTable> ENTITIES_GOAT = create("entities/goat");

    /**
     * Key for {@code minecraft:entities/guardian}.
     */
    public static final TypedKey<LootTable> ENTITIES_GUARDIAN = create("entities/guardian");

    /**
     * Key for {@code minecraft:entities/happy_ghast}.
     */
    public static final TypedKey<LootTable> ENTITIES_HAPPY_GHAST = create("entities/happy_ghast");

    /**
     * Key for {@code minecraft:entities/hoglin}.
     */
    public static final TypedKey<LootTable> ENTITIES_HOGLIN = create("entities/hoglin");

    /**
     * Key for {@code minecraft:entities/horse}.
     */
    public static final TypedKey<LootTable> ENTITIES_HORSE = create("entities/horse");

    /**
     * Key for {@code minecraft:entities/husk}.
     */
    public static final TypedKey<LootTable> ENTITIES_HUSK = create("entities/husk");

    /**
     * Key for {@code minecraft:entities/illusioner}.
     */
    public static final TypedKey<LootTable> ENTITIES_ILLUSIONER = create("entities/illusioner");

    /**
     * Key for {@code minecraft:entities/iron_golem}.
     */
    public static final TypedKey<LootTable> ENTITIES_IRON_GOLEM = create("entities/iron_golem");

    /**
     * Key for {@code minecraft:entities/llama}.
     */
    public static final TypedKey<LootTable> ENTITIES_LLAMA = create("entities/llama");

    /**
     * Key for {@code minecraft:entities/magma_cube}.
     */
    public static final TypedKey<LootTable> ENTITIES_MAGMA_CUBE = create("entities/magma_cube");

    /**
     * Key for {@code minecraft:entities/mannequin}.
     */
    public static final TypedKey<LootTable> ENTITIES_MANNEQUIN = create("entities/mannequin");

    /**
     * Key for {@code minecraft:entities/mooshroom}.
     */
    public static final TypedKey<LootTable> ENTITIES_MOOSHROOM = create("entities/mooshroom");

    /**
     * Key for {@code minecraft:entities/mule}.
     */
    public static final TypedKey<LootTable> ENTITIES_MULE = create("entities/mule");

    /**
     * Key for {@code minecraft:entities/nautilus}.
     */
    public static final TypedKey<LootTable> ENTITIES_NAUTILUS = create("entities/nautilus");

    /**
     * Key for {@code minecraft:entities/ocelot}.
     */
    public static final TypedKey<LootTable> ENTITIES_OCELOT = create("entities/ocelot");

    /**
     * Key for {@code minecraft:entities/panda}.
     */
    public static final TypedKey<LootTable> ENTITIES_PANDA = create("entities/panda");

    /**
     * Key for {@code minecraft:entities/parched}.
     */
    public static final TypedKey<LootTable> ENTITIES_PARCHED = create("entities/parched");

    /**
     * Key for {@code minecraft:entities/parrot}.
     */
    public static final TypedKey<LootTable> ENTITIES_PARROT = create("entities/parrot");

    /**
     * Key for {@code minecraft:entities/phantom}.
     */
    public static final TypedKey<LootTable> ENTITIES_PHANTOM = create("entities/phantom");

    /**
     * Key for {@code minecraft:entities/pig}.
     */
    public static final TypedKey<LootTable> ENTITIES_PIG = create("entities/pig");

    /**
     * Key for {@code minecraft:entities/piglin}.
     */
    public static final TypedKey<LootTable> ENTITIES_PIGLIN = create("entities/piglin");

    /**
     * Key for {@code minecraft:entities/piglin_brute}.
     */
    public static final TypedKey<LootTable> ENTITIES_PIGLIN_BRUTE = create("entities/piglin_brute");

    /**
     * Key for {@code minecraft:entities/pillager}.
     */
    public static final TypedKey<LootTable> ENTITIES_PILLAGER = create("entities/pillager");

    /**
     * Key for {@code minecraft:entities/player}.
     */
    public static final TypedKey<LootTable> ENTITIES_PLAYER = create("entities/player");

    /**
     * Key for {@code minecraft:entities/polar_bear}.
     */
    public static final TypedKey<LootTable> ENTITIES_POLAR_BEAR = create("entities/polar_bear");

    /**
     * Key for {@code minecraft:entities/pufferfish}.
     */
    public static final TypedKey<LootTable> ENTITIES_PUFFERFISH = create("entities/pufferfish");

    /**
     * Key for {@code minecraft:entities/rabbit}.
     */
    public static final TypedKey<LootTable> ENTITIES_RABBIT = create("entities/rabbit");

    /**
     * Key for {@code minecraft:entities/ravager}.
     */
    public static final TypedKey<LootTable> ENTITIES_RAVAGER = create("entities/ravager");

    /**
     * Key for {@code minecraft:entities/salmon}.
     */
    public static final TypedKey<LootTable> ENTITIES_SALMON = create("entities/salmon");

    /**
     * Key for {@code minecraft:entities/sheep}.
     */
    public static final TypedKey<LootTable> ENTITIES_SHEEP = create("entities/sheep");

    /**
     * Key for {@code minecraft:entities/sheep/black}.
     */
    public static final TypedKey<LootTable> ENTITIES_SHEEP_BLACK = create("entities/sheep/black");

    /**
     * Key for {@code minecraft:entities/sheep/blue}.
     */
    public static final TypedKey<LootTable> ENTITIES_SHEEP_BLUE = create("entities/sheep/blue");

    /**
     * Key for {@code minecraft:entities/sheep/brown}.
     */
    public static final TypedKey<LootTable> ENTITIES_SHEEP_BROWN = create("entities/sheep/brown");

    /**
     * Key for {@code minecraft:entities/sheep/cyan}.
     */
    public static final TypedKey<LootTable> ENTITIES_SHEEP_CYAN = create("entities/sheep/cyan");

    /**
     * Key for {@code minecraft:entities/sheep/gray}.
     */
    public static final TypedKey<LootTable> ENTITIES_SHEEP_GRAY = create("entities/sheep/gray");

    /**
     * Key for {@code minecraft:entities/sheep/green}.
     */
    public static final TypedKey<LootTable> ENTITIES_SHEEP_GREEN = create("entities/sheep/green");

    /**
     * Key for {@code minecraft:entities/sheep/light_blue}.
     */
    public static final TypedKey<LootTable> ENTITIES_SHEEP_LIGHT_BLUE = create("entities/sheep/light_blue");

    /**
     * Key for {@code minecraft:entities/sheep/light_gray}.
     */
    public static final TypedKey<LootTable> ENTITIES_SHEEP_LIGHT_GRAY = create("entities/sheep/light_gray");

    /**
     * Key for {@code minecraft:entities/sheep/lime}.
     */
    public static final TypedKey<LootTable> ENTITIES_SHEEP_LIME = create("entities/sheep/lime");

    /**
     * Key for {@code minecraft:entities/sheep/magenta}.
     */
    public static final TypedKey<LootTable> ENTITIES_SHEEP_MAGENTA = create("entities/sheep/magenta");

    /**
     * Key for {@code minecraft:entities/sheep/orange}.
     */
    public static final TypedKey<LootTable> ENTITIES_SHEEP_ORANGE = create("entities/sheep/orange");

    /**
     * Key for {@code minecraft:entities/sheep/pink}.
     */
    public static final TypedKey<LootTable> ENTITIES_SHEEP_PINK = create("entities/sheep/pink");

    /**
     * Key for {@code minecraft:entities/sheep/purple}.
     */
    public static final TypedKey<LootTable> ENTITIES_SHEEP_PURPLE = create("entities/sheep/purple");

    /**
     * Key for {@code minecraft:entities/sheep/red}.
     */
    public static final TypedKey<LootTable> ENTITIES_SHEEP_RED = create("entities/sheep/red");

    /**
     * Key for {@code minecraft:entities/sheep/white}.
     */
    public static final TypedKey<LootTable> ENTITIES_SHEEP_WHITE = create("entities/sheep/white");

    /**
     * Key for {@code minecraft:entities/sheep/yellow}.
     */
    public static final TypedKey<LootTable> ENTITIES_SHEEP_YELLOW = create("entities/sheep/yellow");

    /**
     * Key for {@code minecraft:entities/shulker}.
     */
    public static final TypedKey<LootTable> ENTITIES_SHULKER = create("entities/shulker");

    /**
     * Key for {@code minecraft:entities/silverfish}.
     */
    public static final TypedKey<LootTable> ENTITIES_SILVERFISH = create("entities/silverfish");

    /**
     * Key for {@code minecraft:entities/skeleton}.
     */
    public static final TypedKey<LootTable> ENTITIES_SKELETON = create("entities/skeleton");

    /**
     * Key for {@code minecraft:entities/skeleton_horse}.
     */
    public static final TypedKey<LootTable> ENTITIES_SKELETON_HORSE = create("entities/skeleton_horse");

    /**
     * Key for {@code minecraft:entities/slime}.
     */
    public static final TypedKey<LootTable> ENTITIES_SLIME = create("entities/slime");

    /**
     * Key for {@code minecraft:entities/sniffer}.
     */
    public static final TypedKey<LootTable> ENTITIES_SNIFFER = create("entities/sniffer");

    /**
     * Key for {@code minecraft:entities/snow_golem}.
     */
    public static final TypedKey<LootTable> ENTITIES_SNOW_GOLEM = create("entities/snow_golem");

    /**
     * Key for {@code minecraft:entities/spider}.
     */
    public static final TypedKey<LootTable> ENTITIES_SPIDER = create("entities/spider");

    /**
     * Key for {@code minecraft:entities/squid}.
     */
    public static final TypedKey<LootTable> ENTITIES_SQUID = create("entities/squid");

    /**
     * Key for {@code minecraft:entities/stray}.
     */
    public static final TypedKey<LootTable> ENTITIES_STRAY = create("entities/stray");

    /**
     * Key for {@code minecraft:entities/strider}.
     */
    public static final TypedKey<LootTable> ENTITIES_STRIDER = create("entities/strider");

    /**
     * Key for {@code minecraft:entities/sulfur_cube}.
     */
    public static final TypedKey<LootTable> ENTITIES_SULFUR_CUBE = create("entities/sulfur_cube");

    /**
     * Key for {@code minecraft:entities/tadpole}.
     */
    public static final TypedKey<LootTable> ENTITIES_TADPOLE = create("entities/tadpole");

    /**
     * Key for {@code minecraft:entities/trader_llama}.
     */
    public static final TypedKey<LootTable> ENTITIES_TRADER_LLAMA = create("entities/trader_llama");

    /**
     * Key for {@code minecraft:entities/tropical_fish}.
     */
    public static final TypedKey<LootTable> ENTITIES_TROPICAL_FISH = create("entities/tropical_fish");

    /**
     * Key for {@code minecraft:entities/turtle}.
     */
    public static final TypedKey<LootTable> ENTITIES_TURTLE = create("entities/turtle");

    /**
     * Key for {@code minecraft:entities/vex}.
     */
    public static final TypedKey<LootTable> ENTITIES_VEX = create("entities/vex");

    /**
     * Key for {@code minecraft:entities/villager}.
     */
    public static final TypedKey<LootTable> ENTITIES_VILLAGER = create("entities/villager");

    /**
     * Key for {@code minecraft:entities/vindicator}.
     */
    public static final TypedKey<LootTable> ENTITIES_VINDICATOR = create("entities/vindicator");

    /**
     * Key for {@code minecraft:entities/wandering_trader}.
     */
    public static final TypedKey<LootTable> ENTITIES_WANDERING_TRADER = create("entities/wandering_trader");

    /**
     * Key for {@code minecraft:entities/warden}.
     */
    public static final TypedKey<LootTable> ENTITIES_WARDEN = create("entities/warden");

    /**
     * Key for {@code minecraft:entities/witch}.
     */
    public static final TypedKey<LootTable> ENTITIES_WITCH = create("entities/witch");

    /**
     * Key for {@code minecraft:entities/wither}.
     */
    public static final TypedKey<LootTable> ENTITIES_WITHER = create("entities/wither");

    /**
     * Key for {@code minecraft:entities/wither_skeleton}.
     */
    public static final TypedKey<LootTable> ENTITIES_WITHER_SKELETON = create("entities/wither_skeleton");

    /**
     * Key for {@code minecraft:entities/wolf}.
     */
    public static final TypedKey<LootTable> ENTITIES_WOLF = create("entities/wolf");

    /**
     * Key for {@code minecraft:entities/zoglin}.
     */
    public static final TypedKey<LootTable> ENTITIES_ZOGLIN = create("entities/zoglin");

    /**
     * Key for {@code minecraft:entities/zombie}.
     */
    public static final TypedKey<LootTable> ENTITIES_ZOMBIE = create("entities/zombie");

    /**
     * Key for {@code minecraft:entities/zombie_horse}.
     */
    public static final TypedKey<LootTable> ENTITIES_ZOMBIE_HORSE = create("entities/zombie_horse");

    /**
     * Key for {@code minecraft:entities/zombie_nautilus}.
     */
    public static final TypedKey<LootTable> ENTITIES_ZOMBIE_NAUTILUS = create("entities/zombie_nautilus");

    /**
     * Key for {@code minecraft:entities/zombie_villager}.
     */
    public static final TypedKey<LootTable> ENTITIES_ZOMBIE_VILLAGER = create("entities/zombie_villager");

    /**
     * Key for {@code minecraft:entities/zombified_piglin}.
     */
    public static final TypedKey<LootTable> ENTITIES_ZOMBIFIED_PIGLIN = create("entities/zombified_piglin");

    /**
     * Key for {@code minecraft:equipment/trial_chamber}.
     */
    public static final TypedKey<LootTable> EQUIPMENT_TRIAL_CHAMBER = create("equipment/trial_chamber");

    /**
     * Key for {@code minecraft:equipment/trial_chamber_melee}.
     */
    public static final TypedKey<LootTable> EQUIPMENT_TRIAL_CHAMBER_MELEE = create("equipment/trial_chamber_melee");

    /**
     * Key for {@code minecraft:equipment/trial_chamber_ranged}.
     */
    public static final TypedKey<LootTable> EQUIPMENT_TRIAL_CHAMBER_RANGED = create("equipment/trial_chamber_ranged");

    /**
     * Key for {@code minecraft:gameplay/armadillo_shed}.
     */
    public static final TypedKey<LootTable> GAMEPLAY_ARMADILLO_SHED = create("gameplay/armadillo_shed");

    /**
     * Key for {@code minecraft:gameplay/cat_morning_gift}.
     */
    public static final TypedKey<LootTable> GAMEPLAY_CAT_MORNING_GIFT = create("gameplay/cat_morning_gift");

    /**
     * Key for {@code minecraft:gameplay/chicken_lay}.
     */
    public static final TypedKey<LootTable> GAMEPLAY_CHICKEN_LAY = create("gameplay/chicken_lay");

    /**
     * Key for {@code minecraft:gameplay/fishing}.
     */
    public static final TypedKey<LootTable> GAMEPLAY_FISHING = create("gameplay/fishing");

    /**
     * Key for {@code minecraft:gameplay/fishing/fish}.
     */
    public static final TypedKey<LootTable> GAMEPLAY_FISHING_FISH = create("gameplay/fishing/fish");

    /**
     * Key for {@code minecraft:gameplay/fishing/junk}.
     */
    public static final TypedKey<LootTable> GAMEPLAY_FISHING_JUNK = create("gameplay/fishing/junk");

    /**
     * Key for {@code minecraft:gameplay/fishing/treasure}.
     */
    public static final TypedKey<LootTable> GAMEPLAY_FISHING_TREASURE = create("gameplay/fishing/treasure");

    /**
     * Key for {@code minecraft:gameplay/hero_of_the_village/armorer_gift}.
     */
    public static final TypedKey<LootTable> GAMEPLAY_HERO_OF_THE_VILLAGE_ARMORER_GIFT = create("gameplay/hero_of_the_village/armorer_gift");

    /**
     * Key for {@code minecraft:gameplay/hero_of_the_village/baby_gift}.
     */
    public static final TypedKey<LootTable> GAMEPLAY_HERO_OF_THE_VILLAGE_BABY_GIFT = create("gameplay/hero_of_the_village/baby_gift");

    /**
     * Key for {@code minecraft:gameplay/hero_of_the_village/butcher_gift}.
     */
    public static final TypedKey<LootTable> GAMEPLAY_HERO_OF_THE_VILLAGE_BUTCHER_GIFT = create("gameplay/hero_of_the_village/butcher_gift");

    /**
     * Key for {@code minecraft:gameplay/hero_of_the_village/cartographer_gift}.
     */
    public static final TypedKey<LootTable> GAMEPLAY_HERO_OF_THE_VILLAGE_CARTOGRAPHER_GIFT = create("gameplay/hero_of_the_village/cartographer_gift");

    /**
     * Key for {@code minecraft:gameplay/hero_of_the_village/cleric_gift}.
     */
    public static final TypedKey<LootTable> GAMEPLAY_HERO_OF_THE_VILLAGE_CLERIC_GIFT = create("gameplay/hero_of_the_village/cleric_gift");

    /**
     * Key for {@code minecraft:gameplay/hero_of_the_village/farmer_gift}.
     */
    public static final TypedKey<LootTable> GAMEPLAY_HERO_OF_THE_VILLAGE_FARMER_GIFT = create("gameplay/hero_of_the_village/farmer_gift");

    /**
     * Key for {@code minecraft:gameplay/hero_of_the_village/fisherman_gift}.
     */
    public static final TypedKey<LootTable> GAMEPLAY_HERO_OF_THE_VILLAGE_FISHERMAN_GIFT = create("gameplay/hero_of_the_village/fisherman_gift");

    /**
     * Key for {@code minecraft:gameplay/hero_of_the_village/fletcher_gift}.
     */
    public static final TypedKey<LootTable> GAMEPLAY_HERO_OF_THE_VILLAGE_FLETCHER_GIFT = create("gameplay/hero_of_the_village/fletcher_gift");

    /**
     * Key for {@code minecraft:gameplay/hero_of_the_village/leatherworker_gift}.
     */
    public static final TypedKey<LootTable> GAMEPLAY_HERO_OF_THE_VILLAGE_LEATHERWORKER_GIFT = create("gameplay/hero_of_the_village/leatherworker_gift");

    /**
     * Key for {@code minecraft:gameplay/hero_of_the_village/librarian_gift}.
     */
    public static final TypedKey<LootTable> GAMEPLAY_HERO_OF_THE_VILLAGE_LIBRARIAN_GIFT = create("gameplay/hero_of_the_village/librarian_gift");

    /**
     * Key for {@code minecraft:gameplay/hero_of_the_village/mason_gift}.
     */
    public static final TypedKey<LootTable> GAMEPLAY_HERO_OF_THE_VILLAGE_MASON_GIFT = create("gameplay/hero_of_the_village/mason_gift");

    /**
     * Key for {@code minecraft:gameplay/hero_of_the_village/shepherd_gift}.
     */
    public static final TypedKey<LootTable> GAMEPLAY_HERO_OF_THE_VILLAGE_SHEPHERD_GIFT = create("gameplay/hero_of_the_village/shepherd_gift");

    /**
     * Key for {@code minecraft:gameplay/hero_of_the_village/toolsmith_gift}.
     */
    public static final TypedKey<LootTable> GAMEPLAY_HERO_OF_THE_VILLAGE_TOOLSMITH_GIFT = create("gameplay/hero_of_the_village/toolsmith_gift");

    /**
     * Key for {@code minecraft:gameplay/hero_of_the_village/unemployed_gift}.
     */
    public static final TypedKey<LootTable> GAMEPLAY_HERO_OF_THE_VILLAGE_UNEMPLOYED_GIFT = create("gameplay/hero_of_the_village/unemployed_gift");

    /**
     * Key for {@code minecraft:gameplay/hero_of_the_village/weaponsmith_gift}.
     */
    public static final TypedKey<LootTable> GAMEPLAY_HERO_OF_THE_VILLAGE_WEAPONSMITH_GIFT = create("gameplay/hero_of_the_village/weaponsmith_gift");

    /**
     * Key for {@code minecraft:gameplay/panda_sneeze}.
     */
    public static final TypedKey<LootTable> GAMEPLAY_PANDA_SNEEZE = create("gameplay/panda_sneeze");

    /**
     * Key for {@code minecraft:gameplay/piglin_bartering}.
     */
    public static final TypedKey<LootTable> GAMEPLAY_PIGLIN_BARTERING = create("gameplay/piglin_bartering");

    /**
     * Key for {@code minecraft:gameplay/sniffer_digging}.
     */
    public static final TypedKey<LootTable> GAMEPLAY_SNIFFER_DIGGING = create("gameplay/sniffer_digging");

    /**
     * Key for {@code minecraft:gameplay/turtle_grow}.
     */
    public static final TypedKey<LootTable> GAMEPLAY_TURTLE_GROW = create("gameplay/turtle_grow");

    /**
     * Key for {@code minecraft:harvest/beehive}.
     */
    public static final TypedKey<LootTable> HARVEST_BEEHIVE = create("harvest/beehive");

    /**
     * Key for {@code minecraft:harvest/cave_vine}.
     */
    public static final TypedKey<LootTable> HARVEST_CAVE_VINE = create("harvest/cave_vine");

    /**
     * Key for {@code minecraft:harvest/sweet_berry_bush}.
     */
    public static final TypedKey<LootTable> HARVEST_SWEET_BERRY_BUSH = create("harvest/sweet_berry_bush");

    /**
     * Key for {@code minecraft:pots/trial_chambers/corridor}.
     */
    public static final TypedKey<LootTable> POTS_TRIAL_CHAMBERS_CORRIDOR = create("pots/trial_chambers/corridor");

    /**
     * Key for {@code minecraft:shearing/bogged}.
     */
    public static final TypedKey<LootTable> SHEARING_BOGGED = create("shearing/bogged");

    /**
     * Key for {@code minecraft:shearing/mooshroom}.
     */
    public static final TypedKey<LootTable> SHEARING_MOOSHROOM = create("shearing/mooshroom");

    /**
     * Key for {@code minecraft:shearing/mooshroom/brown}.
     */
    public static final TypedKey<LootTable> SHEARING_MOOSHROOM_BROWN = create("shearing/mooshroom/brown");

    /**
     * Key for {@code minecraft:shearing/mooshroom/red}.
     */
    public static final TypedKey<LootTable> SHEARING_MOOSHROOM_RED = create("shearing/mooshroom/red");

    /**
     * Key for {@code minecraft:shearing/sheep}.
     */
    public static final TypedKey<LootTable> SHEARING_SHEEP = create("shearing/sheep");

    /**
     * Key for {@code minecraft:shearing/sheep/black}.
     */
    public static final TypedKey<LootTable> SHEARING_SHEEP_BLACK = create("shearing/sheep/black");

    /**
     * Key for {@code minecraft:shearing/sheep/blue}.
     */
    public static final TypedKey<LootTable> SHEARING_SHEEP_BLUE = create("shearing/sheep/blue");

    /**
     * Key for {@code minecraft:shearing/sheep/brown}.
     */
    public static final TypedKey<LootTable> SHEARING_SHEEP_BROWN = create("shearing/sheep/brown");

    /**
     * Key for {@code minecraft:shearing/sheep/cyan}.
     */
    public static final TypedKey<LootTable> SHEARING_SHEEP_CYAN = create("shearing/sheep/cyan");

    /**
     * Key for {@code minecraft:shearing/sheep/gray}.
     */
    public static final TypedKey<LootTable> SHEARING_SHEEP_GRAY = create("shearing/sheep/gray");

    /**
     * Key for {@code minecraft:shearing/sheep/green}.
     */
    public static final TypedKey<LootTable> SHEARING_SHEEP_GREEN = create("shearing/sheep/green");

    /**
     * Key for {@code minecraft:shearing/sheep/light_blue}.
     */
    public static final TypedKey<LootTable> SHEARING_SHEEP_LIGHT_BLUE = create("shearing/sheep/light_blue");

    /**
     * Key for {@code minecraft:shearing/sheep/light_gray}.
     */
    public static final TypedKey<LootTable> SHEARING_SHEEP_LIGHT_GRAY = create("shearing/sheep/light_gray");

    /**
     * Key for {@code minecraft:shearing/sheep/lime}.
     */
    public static final TypedKey<LootTable> SHEARING_SHEEP_LIME = create("shearing/sheep/lime");

    /**
     * Key for {@code minecraft:shearing/sheep/magenta}.
     */
    public static final TypedKey<LootTable> SHEARING_SHEEP_MAGENTA = create("shearing/sheep/magenta");

    /**
     * Key for {@code minecraft:shearing/sheep/orange}.
     */
    public static final TypedKey<LootTable> SHEARING_SHEEP_ORANGE = create("shearing/sheep/orange");

    /**
     * Key for {@code minecraft:shearing/sheep/pink}.
     */
    public static final TypedKey<LootTable> SHEARING_SHEEP_PINK = create("shearing/sheep/pink");

    /**
     * Key for {@code minecraft:shearing/sheep/purple}.
     */
    public static final TypedKey<LootTable> SHEARING_SHEEP_PURPLE = create("shearing/sheep/purple");

    /**
     * Key for {@code minecraft:shearing/sheep/red}.
     */
    public static final TypedKey<LootTable> SHEARING_SHEEP_RED = create("shearing/sheep/red");

    /**
     * Key for {@code minecraft:shearing/sheep/white}.
     */
    public static final TypedKey<LootTable> SHEARING_SHEEP_WHITE = create("shearing/sheep/white");

    /**
     * Key for {@code minecraft:shearing/sheep/yellow}.
     */
    public static final TypedKey<LootTable> SHEARING_SHEEP_YELLOW = create("shearing/sheep/yellow");

    /**
     * Key for {@code minecraft:shearing/snow_golem}.
     */
    public static final TypedKey<LootTable> SHEARING_SNOW_GOLEM = create("shearing/snow_golem");

    /**
     * Key for {@code minecraft:spawners/ominous/trial_chamber/consumables}.
     */
    public static final TypedKey<LootTable> SPAWNERS_OMINOUS_TRIAL_CHAMBER_CONSUMABLES = create("spawners/ominous/trial_chamber/consumables");

    /**
     * Key for {@code minecraft:spawners/ominous/trial_chamber/key}.
     */
    public static final TypedKey<LootTable> SPAWNERS_OMINOUS_TRIAL_CHAMBER_KEY = create("spawners/ominous/trial_chamber/key");

    /**
     * Key for {@code minecraft:spawners/trial_chamber/consumables}.
     */
    public static final TypedKey<LootTable> SPAWNERS_TRIAL_CHAMBER_CONSUMABLES = create("spawners/trial_chamber/consumables");

    /**
     * Key for {@code minecraft:spawners/trial_chamber/items_to_drop_when_ominous}.
     */
    public static final TypedKey<LootTable> SPAWNERS_TRIAL_CHAMBER_ITEMS_TO_DROP_WHEN_OMINOUS = create("spawners/trial_chamber/items_to_drop_when_ominous");

    /**
     * Key for {@code minecraft:spawners/trial_chamber/key}.
     */
    public static final TypedKey<LootTable> SPAWNERS_TRIAL_CHAMBER_KEY = create("spawners/trial_chamber/key");

    /**
     * Key for {@code minecraft:till/rooted_dirt}.
     */
    public static final TypedKey<LootTable> TILL_ROOTED_DIRT = create("till/rooted_dirt");

    private static final List<TypedKey<LootTable>> VALUES = List.of(
        ARCHAEOLOGY_DESERT_PYRAMID,
        ARCHAEOLOGY_DESERT_WELL,
        ARCHAEOLOGY_OCEAN_RUIN_COLD,
        ARCHAEOLOGY_OCEAN_RUIN_WARM,
        ARCHAEOLOGY_TRAIL_RUINS_COMMON,
        ARCHAEOLOGY_TRAIL_RUINS_RARE,
        BARRELS_ABANDONED_CAMP_BARREL,
        BLOCKS_ACACIA_BUTTON,
        BLOCKS_ACACIA_DOOR,
        BLOCKS_ACACIA_FENCE,
        BLOCKS_ACACIA_FENCE_GATE,
        BLOCKS_ACACIA_HANGING_SIGN,
        BLOCKS_ACACIA_LEAVES,
        BLOCKS_ACACIA_LOG,
        BLOCKS_ACACIA_PLANKS,
        BLOCKS_ACACIA_PRESSURE_PLATE,
        BLOCKS_ACACIA_SAPLING,
        BLOCKS_ACACIA_SHELF,
        BLOCKS_ACACIA_SIGN,
        BLOCKS_ACACIA_SLAB,
        BLOCKS_ACACIA_STAIRS,
        BLOCKS_ACACIA_TRAPDOOR,
        BLOCKS_ACACIA_WOOD,
        BLOCKS_ACTIVATOR_RAIL,
        BLOCKS_ALLIUM,
        BLOCKS_AMETHYST_BLOCK,
        BLOCKS_AMETHYST_CLUSTER,
        BLOCKS_ANCIENT_DEBRIS,
        BLOCKS_ANDESITE,
        BLOCKS_ANDESITE_SLAB,
        BLOCKS_ANDESITE_STAIRS,
        BLOCKS_ANDESITE_WALL,
        BLOCKS_ANVIL,
        BLOCKS_ATTACHED_MELON_STEM,
        BLOCKS_ATTACHED_PUMPKIN_STEM,
        BLOCKS_AZALEA,
        BLOCKS_AZALEA_LEAVES,
        BLOCKS_AZURE_BLUET,
        BLOCKS_BAMBOO,
        BLOCKS_BAMBOO_BLOCK,
        BLOCKS_BAMBOO_BUTTON,
        BLOCKS_BAMBOO_DOOR,
        BLOCKS_BAMBOO_FENCE,
        BLOCKS_BAMBOO_FENCE_GATE,
        BLOCKS_BAMBOO_HANGING_SIGN,
        BLOCKS_BAMBOO_MOSAIC,
        BLOCKS_BAMBOO_MOSAIC_SLAB,
        BLOCKS_BAMBOO_MOSAIC_STAIRS,
        BLOCKS_BAMBOO_PLANKS,
        BLOCKS_BAMBOO_PRESSURE_PLATE,
        BLOCKS_BAMBOO_SAPLING,
        BLOCKS_BAMBOO_SHELF,
        BLOCKS_BAMBOO_SIGN,
        BLOCKS_BAMBOO_SLAB,
        BLOCKS_BAMBOO_STAIRS,
        BLOCKS_BAMBOO_TRAPDOOR,
        BLOCKS_BARREL,
        BLOCKS_BASALT,
        BLOCKS_BEACON,
        BLOCKS_BEE_NEST,
        BLOCKS_BEEHIVE,
        BLOCKS_BEETROOTS,
        BLOCKS_BELL,
        BLOCKS_BIG_DRIPLEAF,
        BLOCKS_BIG_DRIPLEAF_STEM,
        BLOCKS_BIRCH_BUTTON,
        BLOCKS_BIRCH_DOOR,
        BLOCKS_BIRCH_FENCE,
        BLOCKS_BIRCH_FENCE_GATE,
        BLOCKS_BIRCH_HANGING_SIGN,
        BLOCKS_BIRCH_LEAVES,
        BLOCKS_BIRCH_LOG,
        BLOCKS_BIRCH_PLANKS,
        BLOCKS_BIRCH_PRESSURE_PLATE,
        BLOCKS_BIRCH_SAPLING,
        BLOCKS_BIRCH_SHELF,
        BLOCKS_BIRCH_SIGN,
        BLOCKS_BIRCH_SLAB,
        BLOCKS_BIRCH_STAIRS,
        BLOCKS_BIRCH_TRAPDOOR,
        BLOCKS_BIRCH_WOOD,
        BLOCKS_BLACK_BANNER,
        BLOCKS_BLACK_BED,
        BLOCKS_BLACK_CANDLE,
        BLOCKS_BLACK_CANDLE_CAKE,
        BLOCKS_BLACK_CARPET,
        BLOCKS_BLACK_CONCRETE,
        BLOCKS_BLACK_CONCRETE_POWDER,
        BLOCKS_BLACK_CONCRETE_SLAB,
        BLOCKS_BLACK_CONCRETE_STAIRS,
        BLOCKS_BLACK_GLAZED_TERRACOTTA,
        BLOCKS_BLACK_SHULKER_BOX,
        BLOCKS_BLACK_STAINED_GLASS,
        BLOCKS_BLACK_STAINED_GLASS_PANE,
        BLOCKS_BLACK_TERRACOTTA,
        BLOCKS_BLACK_WOOL,
        BLOCKS_BLACK_WOOL_SLAB,
        BLOCKS_BLACK_WOOL_STAIRS,
        BLOCKS_BLACKSTONE,
        BLOCKS_BLACKSTONE_SLAB,
        BLOCKS_BLACKSTONE_STAIRS,
        BLOCKS_BLACKSTONE_WALL,
        BLOCKS_BLAST_FURNACE,
        BLOCKS_BLUE_BANNER,
        BLOCKS_BLUE_BED,
        BLOCKS_BLUE_CANDLE,
        BLOCKS_BLUE_CANDLE_CAKE,
        BLOCKS_BLUE_CARPET,
        BLOCKS_BLUE_CONCRETE,
        BLOCKS_BLUE_CONCRETE_POWDER,
        BLOCKS_BLUE_CONCRETE_SLAB,
        BLOCKS_BLUE_CONCRETE_STAIRS,
        BLOCKS_BLUE_GLAZED_TERRACOTTA,
        BLOCKS_BLUE_ICE,
        BLOCKS_BLUE_ORCHID,
        BLOCKS_BLUE_SHULKER_BOX,
        BLOCKS_BLUE_STAINED_GLASS,
        BLOCKS_BLUE_STAINED_GLASS_PANE,
        BLOCKS_BLUE_TERRACOTTA,
        BLOCKS_BLUE_WOOL,
        BLOCKS_BLUE_WOOL_SLAB,
        BLOCKS_BLUE_WOOL_STAIRS,
        BLOCKS_BONE_BLOCK,
        BLOCKS_BOOKSHELF,
        BLOCKS_BRAIN_CORAL,
        BLOCKS_BRAIN_CORAL_BLOCK,
        BLOCKS_BRAIN_CORAL_FAN,
        BLOCKS_BREWING_STAND,
        BLOCKS_BRICK_SLAB,
        BLOCKS_BRICK_STAIRS,
        BLOCKS_BRICK_WALL,
        BLOCKS_BRICKS,
        BLOCKS_BRITTLE_ICE,
        BLOCKS_BROWN_BANNER,
        BLOCKS_BROWN_BED,
        BLOCKS_BROWN_CANDLE,
        BLOCKS_BROWN_CANDLE_CAKE,
        BLOCKS_BROWN_CARPET,
        BLOCKS_BROWN_CONCRETE,
        BLOCKS_BROWN_CONCRETE_POWDER,
        BLOCKS_BROWN_CONCRETE_SLAB,
        BLOCKS_BROWN_CONCRETE_STAIRS,
        BLOCKS_BROWN_GLAZED_TERRACOTTA,
        BLOCKS_BROWN_MUSHROOM,
        BLOCKS_BROWN_MUSHROOM_BLOCK,
        BLOCKS_BROWN_SHULKER_BOX,
        BLOCKS_BROWN_STAINED_GLASS,
        BLOCKS_BROWN_STAINED_GLASS_PANE,
        BLOCKS_BROWN_TERRACOTTA,
        BLOCKS_BROWN_WOOL,
        BLOCKS_BROWN_WOOL_SLAB,
        BLOCKS_BROWN_WOOL_STAIRS,
        BLOCKS_BUBBLE_CORAL,
        BLOCKS_BUBBLE_CORAL_BLOCK,
        BLOCKS_BUBBLE_CORAL_FAN,
        BLOCKS_BUDDING_AMETHYST,
        BLOCKS_BUSH,
        BLOCKS_CACTUS,
        BLOCKS_CACTUS_FLOWER,
        BLOCKS_CAKE,
        BLOCKS_CALCITE,
        BLOCKS_CALCITE_PILLAR,
        BLOCKS_CALCITE_SLAB,
        BLOCKS_CALCITE_STAIRS,
        BLOCKS_CALCITE_WALL,
        BLOCKS_CALIBRATED_SCULK_SENSOR,
        BLOCKS_CAMPFIRE,
        BLOCKS_CANDLE,
        BLOCKS_CANDLE_CAKE,
        BLOCKS_CARROTS,
        BLOCKS_CARTOGRAPHY_TABLE,
        BLOCKS_CARVED_PUMPKIN,
        BLOCKS_CAULDRON,
        BLOCKS_CAVE_VINES,
        BLOCKS_CAVE_VINES_PLANT,
        BLOCKS_CHERRY_BUTTON,
        BLOCKS_CHERRY_DOOR,
        BLOCKS_CHERRY_FENCE,
        BLOCKS_CHERRY_FENCE_GATE,
        BLOCKS_CHERRY_HANGING_SIGN,
        BLOCKS_CHERRY_LEAVES,
        BLOCKS_CHERRY_LOG,
        BLOCKS_CHERRY_PLANKS,
        BLOCKS_CHERRY_PRESSURE_PLATE,
        BLOCKS_CHERRY_SAPLING,
        BLOCKS_CHERRY_SHELF,
        BLOCKS_CHERRY_SIGN,
        BLOCKS_CHERRY_SLAB,
        BLOCKS_CHERRY_STAIRS,
        BLOCKS_CHERRY_TRAPDOOR,
        BLOCKS_CHERRY_WOOD,
        BLOCKS_CHEST,
        BLOCKS_CHIPPED_ANVIL,
        BLOCKS_CHISELED_BOOKSHELF,
        BLOCKS_CHISELED_CINNABAR,
        BLOCKS_CHISELED_COPPER,
        BLOCKS_CHISELED_DEEPSLATE,
        BLOCKS_CHISELED_NETHER_BRICKS,
        BLOCKS_CHISELED_PACKED_ICE,
        BLOCKS_CHISELED_POLISHED_BLACKSTONE,
        BLOCKS_CHISELED_QUARTZ_BLOCK,
        BLOCKS_CHISELED_RED_SANDSTONE,
        BLOCKS_CHISELED_RESIN_BRICKS,
        BLOCKS_CHISELED_SANDSTONE,
        BLOCKS_CHISELED_SOULSHALE,
        BLOCKS_CHISELED_STONE_BRICKS,
        BLOCKS_CHISELED_SULFUR,
        BLOCKS_CHISELED_TUFF,
        BLOCKS_CHISELED_TUFF_BRICKS,
        BLOCKS_CHORUS_FLOWER,
        BLOCKS_CHORUS_PLANT,
        BLOCKS_CINNABAR,
        BLOCKS_CINNABAR_BRICK_SLAB,
        BLOCKS_CINNABAR_BRICK_STAIRS,
        BLOCKS_CINNABAR_BRICK_WALL,
        BLOCKS_CINNABAR_BRICKS,
        BLOCKS_CINNABAR_SLAB,
        BLOCKS_CINNABAR_STAIRS,
        BLOCKS_CINNABAR_WALL,
        BLOCKS_CLAY,
        BLOCKS_CLOSED_EYEBLOSSOM,
        BLOCKS_COAL_BLOCK,
        BLOCKS_COAL_ORE,
        BLOCKS_COARSE_DIRT,
        BLOCKS_COBBLED_DEEPSLATE,
        BLOCKS_COBBLED_DEEPSLATE_SLAB,
        BLOCKS_COBBLED_DEEPSLATE_STAIRS,
        BLOCKS_COBBLED_DEEPSLATE_WALL,
        BLOCKS_COBBLESTONE,
        BLOCKS_COBBLESTONE_SLAB,
        BLOCKS_COBBLESTONE_STAIRS,
        BLOCKS_COBBLESTONE_WALL,
        BLOCKS_COBWEB,
        BLOCKS_COCOA,
        BLOCKS_COMPARATOR,
        BLOCKS_COMPOSTER,
        BLOCKS_CONDUIT,
        BLOCKS_COPPER_BARS,
        BLOCKS_COPPER_BLOCK,
        BLOCKS_COPPER_BULB,
        BLOCKS_COPPER_CHAIN,
        BLOCKS_COPPER_CHEST,
        BLOCKS_COPPER_DOOR,
        BLOCKS_COPPER_GOLEM_STATUE,
        BLOCKS_COPPER_GRATE,
        BLOCKS_COPPER_LANTERN,
        BLOCKS_COPPER_ORE,
        BLOCKS_COPPER_TORCH,
        BLOCKS_COPPER_TRAPDOOR,
        BLOCKS_CORNFLOWER,
        BLOCKS_CRACKED_DEEPSLATE_BRICKS,
        BLOCKS_CRACKED_DEEPSLATE_TILES,
        BLOCKS_CRACKED_NETHER_BRICKS,
        BLOCKS_CRACKED_POLISHED_BLACKSTONE_BRICKS,
        BLOCKS_CRACKED_STONE_BRICKS,
        BLOCKS_CRAFTER,
        BLOCKS_CRAFTING_TABLE,
        BLOCKS_CREAKING_HEART,
        BLOCKS_CREEPER_HEAD,
        BLOCKS_CRIMSON_BUTTON,
        BLOCKS_CRIMSON_DOOR,
        BLOCKS_CRIMSON_FENCE,
        BLOCKS_CRIMSON_FENCE_GATE,
        BLOCKS_CRIMSON_FUNGUS,
        BLOCKS_CRIMSON_HANGING_SIGN,
        BLOCKS_CRIMSON_HYPHAE,
        BLOCKS_CRIMSON_NYLIUM,
        BLOCKS_CRIMSON_PLANKS,
        BLOCKS_CRIMSON_PRESSURE_PLATE,
        BLOCKS_CRIMSON_ROOTS,
        BLOCKS_CRIMSON_SHELF,
        BLOCKS_CRIMSON_SIGN,
        BLOCKS_CRIMSON_SLAB,
        BLOCKS_CRIMSON_STAIRS,
        BLOCKS_CRIMSON_STEM,
        BLOCKS_CRIMSON_TRAPDOOR,
        BLOCKS_CRYING_OBSIDIAN,
        BLOCKS_CUT_COPPER,
        BLOCKS_CUT_COPPER_SLAB,
        BLOCKS_CUT_COPPER_STAIRS,
        BLOCKS_CUT_RED_SANDSTONE,
        BLOCKS_CUT_RED_SANDSTONE_SLAB,
        BLOCKS_CUT_SANDSTONE,
        BLOCKS_CUT_SANDSTONE_SLAB,
        BLOCKS_CYAN_BANNER,
        BLOCKS_CYAN_BED,
        BLOCKS_CYAN_CANDLE,
        BLOCKS_CYAN_CANDLE_CAKE,
        BLOCKS_CYAN_CARPET,
        BLOCKS_CYAN_CONCRETE,
        BLOCKS_CYAN_CONCRETE_POWDER,
        BLOCKS_CYAN_CONCRETE_SLAB,
        BLOCKS_CYAN_CONCRETE_STAIRS,
        BLOCKS_CYAN_GLAZED_TERRACOTTA,
        BLOCKS_CYAN_SHULKER_BOX,
        BLOCKS_CYAN_STAINED_GLASS,
        BLOCKS_CYAN_STAINED_GLASS_PANE,
        BLOCKS_CYAN_TERRACOTTA,
        BLOCKS_CYAN_WOOL,
        BLOCKS_CYAN_WOOL_SLAB,
        BLOCKS_CYAN_WOOL_STAIRS,
        BLOCKS_DAMAGED_ANVIL,
        BLOCKS_DANDELION,
        BLOCKS_DARK_OAK_BUTTON,
        BLOCKS_DARK_OAK_DOOR,
        BLOCKS_DARK_OAK_FENCE,
        BLOCKS_DARK_OAK_FENCE_GATE,
        BLOCKS_DARK_OAK_HANGING_SIGN,
        BLOCKS_DARK_OAK_LEAVES,
        BLOCKS_DARK_OAK_LOG,
        BLOCKS_DARK_OAK_PLANKS,
        BLOCKS_DARK_OAK_PRESSURE_PLATE,
        BLOCKS_DARK_OAK_SAPLING,
        BLOCKS_DARK_OAK_SHELF,
        BLOCKS_DARK_OAK_SIGN,
        BLOCKS_DARK_OAK_SLAB,
        BLOCKS_DARK_OAK_STAIRS,
        BLOCKS_DARK_OAK_TRAPDOOR,
        BLOCKS_DARK_OAK_WOOD,
        BLOCKS_DARK_PRISMARINE,
        BLOCKS_DARK_PRISMARINE_SLAB,
        BLOCKS_DARK_PRISMARINE_STAIRS,
        BLOCKS_DAYLIGHT_DETECTOR,
        BLOCKS_DEAD_BRAIN_CORAL,
        BLOCKS_DEAD_BRAIN_CORAL_BLOCK,
        BLOCKS_DEAD_BRAIN_CORAL_FAN,
        BLOCKS_DEAD_BUBBLE_CORAL,
        BLOCKS_DEAD_BUBBLE_CORAL_BLOCK,
        BLOCKS_DEAD_BUBBLE_CORAL_FAN,
        BLOCKS_DEAD_BUSH,
        BLOCKS_DEAD_FIRE_CORAL,
        BLOCKS_DEAD_FIRE_CORAL_BLOCK,
        BLOCKS_DEAD_FIRE_CORAL_FAN,
        BLOCKS_DEAD_HORN_CORAL,
        BLOCKS_DEAD_HORN_CORAL_BLOCK,
        BLOCKS_DEAD_HORN_CORAL_FAN,
        BLOCKS_DEAD_TUBE_CORAL,
        BLOCKS_DEAD_TUBE_CORAL_BLOCK,
        BLOCKS_DEAD_TUBE_CORAL_FAN,
        BLOCKS_DECORATED_POT,
        BLOCKS_DEEPSLATE,
        BLOCKS_DEEPSLATE_BRICK_SLAB,
        BLOCKS_DEEPSLATE_BRICK_STAIRS,
        BLOCKS_DEEPSLATE_BRICK_WALL,
        BLOCKS_DEEPSLATE_BRICKS,
        BLOCKS_DEEPSLATE_COAL_ORE,
        BLOCKS_DEEPSLATE_COPPER_ORE,
        BLOCKS_DEEPSLATE_DIAMOND_ORE,
        BLOCKS_DEEPSLATE_EMERALD_ORE,
        BLOCKS_DEEPSLATE_GOLD_ORE,
        BLOCKS_DEEPSLATE_IRON_ORE,
        BLOCKS_DEEPSLATE_LAPIS_ORE,
        BLOCKS_DEEPSLATE_REDSTONE_ORE,
        BLOCKS_DEEPSLATE_TILE_SLAB,
        BLOCKS_DEEPSLATE_TILE_STAIRS,
        BLOCKS_DEEPSLATE_TILE_WALL,
        BLOCKS_DEEPSLATE_TILES,
        BLOCKS_DETECTOR_RAIL,
        BLOCKS_DIAMOND_BLOCK,
        BLOCKS_DIAMOND_ORE,
        BLOCKS_DIORITE,
        BLOCKS_DIORITE_SLAB,
        BLOCKS_DIORITE_STAIRS,
        BLOCKS_DIORITE_WALL,
        BLOCKS_DIRT,
        BLOCKS_DIRT_PATH,
        BLOCKS_DISPENSER,
        BLOCKS_DRAGON_EGG,
        BLOCKS_DRAGON_HEAD,
        BLOCKS_DRIED_GHAST,
        BLOCKS_DRIED_KELP_BLOCK,
        BLOCKS_DRIPSTONE_BLOCK,
        BLOCKS_DROPPER,
        BLOCKS_EMERALD_BLOCK,
        BLOCKS_EMERALD_ORE,
        BLOCKS_ENCHANTING_TABLE,
        BLOCKS_END_ROD,
        BLOCKS_END_STONE,
        BLOCKS_END_STONE_BRICK_SLAB,
        BLOCKS_END_STONE_BRICK_STAIRS,
        BLOCKS_END_STONE_BRICK_WALL,
        BLOCKS_END_STONE_BRICKS,
        BLOCKS_ENDER_CHEST,
        BLOCKS_EXPOSED_CHISELED_COPPER,
        BLOCKS_EXPOSED_COPPER,
        BLOCKS_EXPOSED_COPPER_BARS,
        BLOCKS_EXPOSED_COPPER_BULB,
        BLOCKS_EXPOSED_COPPER_CHAIN,
        BLOCKS_EXPOSED_COPPER_CHEST,
        BLOCKS_EXPOSED_COPPER_DOOR,
        BLOCKS_EXPOSED_COPPER_GOLEM_STATUE,
        BLOCKS_EXPOSED_COPPER_GRATE,
        BLOCKS_EXPOSED_COPPER_LANTERN,
        BLOCKS_EXPOSED_COPPER_TRAPDOOR,
        BLOCKS_EXPOSED_CUT_COPPER,
        BLOCKS_EXPOSED_CUT_COPPER_SLAB,
        BLOCKS_EXPOSED_CUT_COPPER_STAIRS,
        BLOCKS_EXPOSED_LIGHTNING_ROD,
        BLOCKS_FARMLAND,
        BLOCKS_FERN,
        BLOCKS_FIRE,
        BLOCKS_FIRE_CORAL,
        BLOCKS_FIRE_CORAL_BLOCK,
        BLOCKS_FIRE_CORAL_FAN,
        BLOCKS_FIREFLY_BUSH,
        BLOCKS_FLETCHING_TABLE,
        BLOCKS_FLOWER_POT,
        BLOCKS_FLOWERING_AZALEA,
        BLOCKS_FLOWERING_AZALEA_LEAVES,
        BLOCKS_FROGSPAWN,
        BLOCKS_FROSTED_ICE,
        BLOCKS_FURNACE,
        BLOCKS_GILDED_BLACKSTONE,
        BLOCKS_GLASS,
        BLOCKS_GLASS_PANE,
        BLOCKS_GLOW_LICHEN,
        BLOCKS_GLOWSTONE,
        BLOCKS_GOLD_BLOCK,
        BLOCKS_GOLD_ORE,
        BLOCKS_GOLDEN_DANDELION,
        BLOCKS_GRANITE,
        BLOCKS_GRANITE_SLAB,
        BLOCKS_GRANITE_STAIRS,
        BLOCKS_GRANITE_WALL,
        BLOCKS_GRASS_BLOCK,
        BLOCKS_GRAVEL,
        BLOCKS_GRAY_BANNER,
        BLOCKS_GRAY_BED,
        BLOCKS_GRAY_CANDLE,
        BLOCKS_GRAY_CANDLE_CAKE,
        BLOCKS_GRAY_CARPET,
        BLOCKS_GRAY_CONCRETE,
        BLOCKS_GRAY_CONCRETE_POWDER,
        BLOCKS_GRAY_CONCRETE_SLAB,
        BLOCKS_GRAY_CONCRETE_STAIRS,
        BLOCKS_GRAY_GLAZED_TERRACOTTA,
        BLOCKS_GRAY_SHULKER_BOX,
        BLOCKS_GRAY_STAINED_GLASS,
        BLOCKS_GRAY_STAINED_GLASS_PANE,
        BLOCKS_GRAY_TERRACOTTA,
        BLOCKS_GRAY_WOOL,
        BLOCKS_GRAY_WOOL_SLAB,
        BLOCKS_GRAY_WOOL_STAIRS,
        BLOCKS_GREEN_BANNER,
        BLOCKS_GREEN_BED,
        BLOCKS_GREEN_CANDLE,
        BLOCKS_GREEN_CANDLE_CAKE,
        BLOCKS_GREEN_CARPET,
        BLOCKS_GREEN_CONCRETE,
        BLOCKS_GREEN_CONCRETE_POWDER,
        BLOCKS_GREEN_CONCRETE_SLAB,
        BLOCKS_GREEN_CONCRETE_STAIRS,
        BLOCKS_GREEN_GLAZED_TERRACOTTA,
        BLOCKS_GREEN_SHULKER_BOX,
        BLOCKS_GREEN_STAINED_GLASS,
        BLOCKS_GREEN_STAINED_GLASS_PANE,
        BLOCKS_GREEN_TERRACOTTA,
        BLOCKS_GREEN_WOOL,
        BLOCKS_GREEN_WOOL_SLAB,
        BLOCKS_GREEN_WOOL_STAIRS,
        BLOCKS_GRINDSTONE,
        BLOCKS_HANGING_ROOTS,
        BLOCKS_HAY_BLOCK,
        BLOCKS_HEAVY_CORE,
        BLOCKS_HEAVY_WEIGHTED_PRESSURE_PLATE,
        BLOCKS_HONEY_BLOCK,
        BLOCKS_HONEYCOMB_BLOCK,
        BLOCKS_HOPPER,
        BLOCKS_HORN_CORAL,
        BLOCKS_HORN_CORAL_BLOCK,
        BLOCKS_HORN_CORAL_FAN,
        BLOCKS_ICE,
        BLOCKS_ICE_CRYSTAL,
        BLOCKS_ICICLE,
        BLOCKS_INFESTED_CHISELED_STONE_BRICKS,
        BLOCKS_INFESTED_COBBLESTONE,
        BLOCKS_INFESTED_CRACKED_STONE_BRICKS,
        BLOCKS_INFESTED_DEEPSLATE,
        BLOCKS_INFESTED_MOSSY_STONE_BRICKS,
        BLOCKS_INFESTED_STONE,
        BLOCKS_INFESTED_STONE_BRICKS,
        BLOCKS_IRON_BARS,
        BLOCKS_IRON_BLOCK,
        BLOCKS_IRON_CHAIN,
        BLOCKS_IRON_DOOR,
        BLOCKS_IRON_ORE,
        BLOCKS_IRON_TRAPDOOR,
        BLOCKS_JACK_O_LANTERN,
        BLOCKS_JUKEBOX,
        BLOCKS_JUNGLE_BUTTON,
        BLOCKS_JUNGLE_DOOR,
        BLOCKS_JUNGLE_FENCE,
        BLOCKS_JUNGLE_FENCE_GATE,
        BLOCKS_JUNGLE_HANGING_SIGN,
        BLOCKS_JUNGLE_LEAVES,
        BLOCKS_JUNGLE_LOG,
        BLOCKS_JUNGLE_PLANKS,
        BLOCKS_JUNGLE_PRESSURE_PLATE,
        BLOCKS_JUNGLE_SAPLING,
        BLOCKS_JUNGLE_SHELF,
        BLOCKS_JUNGLE_SIGN,
        BLOCKS_JUNGLE_SLAB,
        BLOCKS_JUNGLE_STAIRS,
        BLOCKS_JUNGLE_TRAPDOOR,
        BLOCKS_JUNGLE_WOOD,
        BLOCKS_KELP,
        BLOCKS_KELP_PLANT,
        BLOCKS_LADDER,
        BLOCKS_LANTERN,
        BLOCKS_LAPIS_BLOCK,
        BLOCKS_LAPIS_ORE,
        BLOCKS_LARGE_AMETHYST_BUD,
        BLOCKS_LARGE_FERN,
        BLOCKS_LAVA_CAULDRON,
        BLOCKS_LEAF_LITTER,
        BLOCKS_LECTERN,
        BLOCKS_LEVER,
        BLOCKS_LIGHT_BLUE_BANNER,
        BLOCKS_LIGHT_BLUE_BED,
        BLOCKS_LIGHT_BLUE_CANDLE,
        BLOCKS_LIGHT_BLUE_CANDLE_CAKE,
        BLOCKS_LIGHT_BLUE_CARPET,
        BLOCKS_LIGHT_BLUE_CONCRETE,
        BLOCKS_LIGHT_BLUE_CONCRETE_POWDER,
        BLOCKS_LIGHT_BLUE_CONCRETE_SLAB,
        BLOCKS_LIGHT_BLUE_CONCRETE_STAIRS,
        BLOCKS_LIGHT_BLUE_GLAZED_TERRACOTTA,
        BLOCKS_LIGHT_BLUE_SHULKER_BOX,
        BLOCKS_LIGHT_BLUE_STAINED_GLASS,
        BLOCKS_LIGHT_BLUE_STAINED_GLASS_PANE,
        BLOCKS_LIGHT_BLUE_TERRACOTTA,
        BLOCKS_LIGHT_BLUE_WOOL,
        BLOCKS_LIGHT_BLUE_WOOL_SLAB,
        BLOCKS_LIGHT_BLUE_WOOL_STAIRS,
        BLOCKS_LIGHT_GRAY_BANNER,
        BLOCKS_LIGHT_GRAY_BED,
        BLOCKS_LIGHT_GRAY_CANDLE,
        BLOCKS_LIGHT_GRAY_CANDLE_CAKE,
        BLOCKS_LIGHT_GRAY_CARPET,
        BLOCKS_LIGHT_GRAY_CONCRETE,
        BLOCKS_LIGHT_GRAY_CONCRETE_POWDER,
        BLOCKS_LIGHT_GRAY_CONCRETE_SLAB,
        BLOCKS_LIGHT_GRAY_CONCRETE_STAIRS,
        BLOCKS_LIGHT_GRAY_GLAZED_TERRACOTTA,
        BLOCKS_LIGHT_GRAY_SHULKER_BOX,
        BLOCKS_LIGHT_GRAY_STAINED_GLASS,
        BLOCKS_LIGHT_GRAY_STAINED_GLASS_PANE,
        BLOCKS_LIGHT_GRAY_TERRACOTTA,
        BLOCKS_LIGHT_GRAY_WOOL,
        BLOCKS_LIGHT_GRAY_WOOL_SLAB,
        BLOCKS_LIGHT_GRAY_WOOL_STAIRS,
        BLOCKS_LIGHT_WEIGHTED_PRESSURE_PLATE,
        BLOCKS_LIGHTNING_ROD,
        BLOCKS_LILAC,
        BLOCKS_LILY_OF_THE_VALLEY,
        BLOCKS_LILY_PAD,
        BLOCKS_LIME_BANNER,
        BLOCKS_LIME_BED,
        BLOCKS_LIME_CANDLE,
        BLOCKS_LIME_CANDLE_CAKE,
        BLOCKS_LIME_CARPET,
        BLOCKS_LIME_CONCRETE,
        BLOCKS_LIME_CONCRETE_POWDER,
        BLOCKS_LIME_CONCRETE_SLAB,
        BLOCKS_LIME_CONCRETE_STAIRS,
        BLOCKS_LIME_GLAZED_TERRACOTTA,
        BLOCKS_LIME_SHULKER_BOX,
        BLOCKS_LIME_STAINED_GLASS,
        BLOCKS_LIME_STAINED_GLASS_PANE,
        BLOCKS_LIME_TERRACOTTA,
        BLOCKS_LIME_WOOL,
        BLOCKS_LIME_WOOL_SLAB,
        BLOCKS_LIME_WOOL_STAIRS,
        BLOCKS_LODESTONE,
        BLOCKS_LOOM,
        BLOCKS_MAGENTA_BANNER,
        BLOCKS_MAGENTA_BED,
        BLOCKS_MAGENTA_CANDLE,
        BLOCKS_MAGENTA_CANDLE_CAKE,
        BLOCKS_MAGENTA_CARPET,
        BLOCKS_MAGENTA_CONCRETE,
        BLOCKS_MAGENTA_CONCRETE_POWDER,
        BLOCKS_MAGENTA_CONCRETE_SLAB,
        BLOCKS_MAGENTA_CONCRETE_STAIRS,
        BLOCKS_MAGENTA_GLAZED_TERRACOTTA,
        BLOCKS_MAGENTA_SHULKER_BOX,
        BLOCKS_MAGENTA_STAINED_GLASS,
        BLOCKS_MAGENTA_STAINED_GLASS_PANE,
        BLOCKS_MAGENTA_TERRACOTTA,
        BLOCKS_MAGENTA_WOOL,
        BLOCKS_MAGENTA_WOOL_SLAB,
        BLOCKS_MAGENTA_WOOL_STAIRS,
        BLOCKS_MAGMA_BLOCK,
        BLOCKS_MANGROVE_BUTTON,
        BLOCKS_MANGROVE_DOOR,
        BLOCKS_MANGROVE_FENCE,
        BLOCKS_MANGROVE_FENCE_GATE,
        BLOCKS_MANGROVE_HANGING_SIGN,
        BLOCKS_MANGROVE_LEAVES,
        BLOCKS_MANGROVE_LOG,
        BLOCKS_MANGROVE_PLANKS,
        BLOCKS_MANGROVE_PRESSURE_PLATE,
        BLOCKS_MANGROVE_PROPAGULE,
        BLOCKS_MANGROVE_ROOTS,
        BLOCKS_MANGROVE_SHELF,
        BLOCKS_MANGROVE_SIGN,
        BLOCKS_MANGROVE_SLAB,
        BLOCKS_MANGROVE_STAIRS,
        BLOCKS_MANGROVE_TRAPDOOR,
        BLOCKS_MANGROVE_WOOD,
        BLOCKS_MEDIUM_AMETHYST_BUD,
        BLOCKS_MELON,
        BLOCKS_MELON_STEM,
        BLOCKS_MOSS_BLOCK,
        BLOCKS_MOSS_CARPET,
        BLOCKS_MOSSY_COBBLESTONE,
        BLOCKS_MOSSY_COBBLESTONE_SLAB,
        BLOCKS_MOSSY_COBBLESTONE_STAIRS,
        BLOCKS_MOSSY_COBBLESTONE_WALL,
        BLOCKS_MOSSY_STONE_BRICK_SLAB,
        BLOCKS_MOSSY_STONE_BRICK_STAIRS,
        BLOCKS_MOSSY_STONE_BRICK_WALL,
        BLOCKS_MOSSY_STONE_BRICKS,
        BLOCKS_MUD,
        BLOCKS_MUD_BRICK_SLAB,
        BLOCKS_MUD_BRICK_STAIRS,
        BLOCKS_MUD_BRICK_WALL,
        BLOCKS_MUD_BRICKS,
        BLOCKS_MUDDY_MANGROVE_ROOTS,
        BLOCKS_MUSHROOM_STEM,
        BLOCKS_MYCELIUM,
        BLOCKS_NETHER_BRICK_FENCE,
        BLOCKS_NETHER_BRICK_SLAB,
        BLOCKS_NETHER_BRICK_STAIRS,
        BLOCKS_NETHER_BRICK_WALL,
        BLOCKS_NETHER_BRICKS,
        BLOCKS_NETHER_GOLD_ORE,
        BLOCKS_NETHER_PORTAL,
        BLOCKS_NETHER_QUARTZ_ORE,
        BLOCKS_NETHER_SPROUTS,
        BLOCKS_NETHER_WART,
        BLOCKS_NETHER_WART_BLOCK,
        BLOCKS_NETHERITE_BLOCK,
        BLOCKS_NETHERRACK,
        BLOCKS_NOTE_BLOCK,
        BLOCKS_OAK_BUTTON,
        BLOCKS_OAK_DOOR,
        BLOCKS_OAK_FENCE,
        BLOCKS_OAK_FENCE_GATE,
        BLOCKS_OAK_HANGING_SIGN,
        BLOCKS_OAK_LEAVES,
        BLOCKS_OAK_LOG,
        BLOCKS_OAK_PLANKS,
        BLOCKS_OAK_PRESSURE_PLATE,
        BLOCKS_OAK_SAPLING,
        BLOCKS_OAK_SHELF,
        BLOCKS_OAK_SIGN,
        BLOCKS_OAK_SLAB,
        BLOCKS_OAK_STAIRS,
        BLOCKS_OAK_TRAPDOOR,
        BLOCKS_OAK_WOOD,
        BLOCKS_OBSERVER,
        BLOCKS_OBSIDIAN,
        BLOCKS_OCHRE_FROGLIGHT,
        BLOCKS_OPEN_EYEBLOSSOM,
        BLOCKS_ORANGE_BANNER,
        BLOCKS_ORANGE_BED,
        BLOCKS_ORANGE_CANDLE,
        BLOCKS_ORANGE_CANDLE_CAKE,
        BLOCKS_ORANGE_CARPET,
        BLOCKS_ORANGE_CONCRETE,
        BLOCKS_ORANGE_CONCRETE_POWDER,
        BLOCKS_ORANGE_CONCRETE_SLAB,
        BLOCKS_ORANGE_CONCRETE_STAIRS,
        BLOCKS_ORANGE_GLAZED_TERRACOTTA,
        BLOCKS_ORANGE_POPLAR_LEAVES,
        BLOCKS_ORANGE_SHULKER_BOX,
        BLOCKS_ORANGE_STAINED_GLASS,
        BLOCKS_ORANGE_STAINED_GLASS_PANE,
        BLOCKS_ORANGE_TERRACOTTA,
        BLOCKS_ORANGE_TULIP,
        BLOCKS_ORANGE_WOOL,
        BLOCKS_ORANGE_WOOL_SLAB,
        BLOCKS_ORANGE_WOOL_STAIRS,
        BLOCKS_OXEYE_DAISY,
        BLOCKS_OXIDIZED_CHISELED_COPPER,
        BLOCKS_OXIDIZED_COPPER,
        BLOCKS_OXIDIZED_COPPER_BARS,
        BLOCKS_OXIDIZED_COPPER_BULB,
        BLOCKS_OXIDIZED_COPPER_CHAIN,
        BLOCKS_OXIDIZED_COPPER_CHEST,
        BLOCKS_OXIDIZED_COPPER_DOOR,
        BLOCKS_OXIDIZED_COPPER_GOLEM_STATUE,
        BLOCKS_OXIDIZED_COPPER_GRATE,
        BLOCKS_OXIDIZED_COPPER_LANTERN,
        BLOCKS_OXIDIZED_COPPER_TRAPDOOR,
        BLOCKS_OXIDIZED_CUT_COPPER,
        BLOCKS_OXIDIZED_CUT_COPPER_SLAB,
        BLOCKS_OXIDIZED_CUT_COPPER_STAIRS,
        BLOCKS_OXIDIZED_LIGHTNING_ROD,
        BLOCKS_PACKED_ICE,
        BLOCKS_PACKED_ICE_BRICK_SLAB,
        BLOCKS_PACKED_ICE_BRICK_STAIRS,
        BLOCKS_PACKED_ICE_BRICK_WALL,
        BLOCKS_PACKED_ICE_BRICKS,
        BLOCKS_PACKED_MUD,
        BLOCKS_PALE_HANGING_MOSS,
        BLOCKS_PALE_MOSS_BLOCK,
        BLOCKS_PALE_MOSS_CARPET,
        BLOCKS_PALE_OAK_BUTTON,
        BLOCKS_PALE_OAK_DOOR,
        BLOCKS_PALE_OAK_FENCE,
        BLOCKS_PALE_OAK_FENCE_GATE,
        BLOCKS_PALE_OAK_HANGING_SIGN,
        BLOCKS_PALE_OAK_LEAVES,
        BLOCKS_PALE_OAK_LOG,
        BLOCKS_PALE_OAK_PLANKS,
        BLOCKS_PALE_OAK_PRESSURE_PLATE,
        BLOCKS_PALE_OAK_SAPLING,
        BLOCKS_PALE_OAK_SHELF,
        BLOCKS_PALE_OAK_SIGN,
        BLOCKS_PALE_OAK_SLAB,
        BLOCKS_PALE_OAK_STAIRS,
        BLOCKS_PALE_OAK_TRAPDOOR,
        BLOCKS_PALE_OAK_WOOD,
        BLOCKS_PEARLESCENT_FROGLIGHT,
        BLOCKS_PEONY,
        BLOCKS_PETRIFIED_OAK_SLAB,
        BLOCKS_PIGLIN_HEAD,
        BLOCKS_PINK_BANNER,
        BLOCKS_PINK_BED,
        BLOCKS_PINK_CANDLE,
        BLOCKS_PINK_CANDLE_CAKE,
        BLOCKS_PINK_CARPET,
        BLOCKS_PINK_CONCRETE,
        BLOCKS_PINK_CONCRETE_POWDER,
        BLOCKS_PINK_CONCRETE_SLAB,
        BLOCKS_PINK_CONCRETE_STAIRS,
        BLOCKS_PINK_GLAZED_TERRACOTTA,
        BLOCKS_PINK_PETALS,
        BLOCKS_PINK_SHULKER_BOX,
        BLOCKS_PINK_STAINED_GLASS,
        BLOCKS_PINK_STAINED_GLASS_PANE,
        BLOCKS_PINK_TERRACOTTA,
        BLOCKS_PINK_TULIP,
        BLOCKS_PINK_WOOL,
        BLOCKS_PINK_WOOL_SLAB,
        BLOCKS_PINK_WOOL_STAIRS,
        BLOCKS_PISTON,
        BLOCKS_PITCHER_CROP,
        BLOCKS_PITCHER_PLANT,
        BLOCKS_PLAYER_HEAD,
        BLOCKS_PODZOL,
        BLOCKS_POINTED_DRIPSTONE,
        BLOCKS_POLISHED_ANDESITE,
        BLOCKS_POLISHED_ANDESITE_SLAB,
        BLOCKS_POLISHED_ANDESITE_STAIRS,
        BLOCKS_POLISHED_BASALT,
        BLOCKS_POLISHED_BLACKSTONE,
        BLOCKS_POLISHED_BLACKSTONE_BRICK_SLAB,
        BLOCKS_POLISHED_BLACKSTONE_BRICK_STAIRS,
        BLOCKS_POLISHED_BLACKSTONE_BRICK_WALL,
        BLOCKS_POLISHED_BLACKSTONE_BRICKS,
        BLOCKS_POLISHED_BLACKSTONE_BUTTON,
        BLOCKS_POLISHED_BLACKSTONE_PRESSURE_PLATE,
        BLOCKS_POLISHED_BLACKSTONE_SLAB,
        BLOCKS_POLISHED_BLACKSTONE_STAIRS,
        BLOCKS_POLISHED_BLACKSTONE_WALL,
        BLOCKS_POLISHED_CALCITE,
        BLOCKS_POLISHED_CALCITE_BRICK_SLAB,
        BLOCKS_POLISHED_CALCITE_BRICK_STAIRS,
        BLOCKS_POLISHED_CALCITE_BRICK_WALL,
        BLOCKS_POLISHED_CALCITE_BRICKS,
        BLOCKS_POLISHED_CALCITE_SLAB,
        BLOCKS_POLISHED_CALCITE_STAIRS,
        BLOCKS_POLISHED_CALCITE_WALL,
        BLOCKS_POLISHED_CINNABAR,
        BLOCKS_POLISHED_CINNABAR_SLAB,
        BLOCKS_POLISHED_CINNABAR_STAIRS,
        BLOCKS_POLISHED_CINNABAR_WALL,
        BLOCKS_POLISHED_DEEPSLATE,
        BLOCKS_POLISHED_DEEPSLATE_SLAB,
        BLOCKS_POLISHED_DEEPSLATE_STAIRS,
        BLOCKS_POLISHED_DEEPSLATE_WALL,
        BLOCKS_POLISHED_DIORITE,
        BLOCKS_POLISHED_DIORITE_SLAB,
        BLOCKS_POLISHED_DIORITE_STAIRS,
        BLOCKS_POLISHED_GRANITE,
        BLOCKS_POLISHED_GRANITE_SLAB,
        BLOCKS_POLISHED_GRANITE_STAIRS,
        BLOCKS_POLISHED_SULFUR,
        BLOCKS_POLISHED_SULFUR_SLAB,
        BLOCKS_POLISHED_SULFUR_STAIRS,
        BLOCKS_POLISHED_SULFUR_WALL,
        BLOCKS_POLISHED_TUFF,
        BLOCKS_POLISHED_TUFF_SLAB,
        BLOCKS_POLISHED_TUFF_STAIRS,
        BLOCKS_POLISHED_TUFF_WALL,
        BLOCKS_POPLAR_BUTTON,
        BLOCKS_POPLAR_DOOR,
        BLOCKS_POPLAR_FENCE,
        BLOCKS_POPLAR_FENCE_GATE,
        BLOCKS_POPLAR_HANGING_SIGN,
        BLOCKS_POPLAR_LOG,
        BLOCKS_POPLAR_PLANKS,
        BLOCKS_POPLAR_PRESSURE_PLATE,
        BLOCKS_POPLAR_SAPLING,
        BLOCKS_POPLAR_SHELF,
        BLOCKS_POPLAR_SIGN,
        BLOCKS_POPLAR_SLAB,
        BLOCKS_POPLAR_STAIRS,
        BLOCKS_POPLAR_TRAPDOOR,
        BLOCKS_POPLAR_WOOD,
        BLOCKS_POPPY,
        BLOCKS_POTATOES,
        BLOCKS_POTENT_SULFUR,
        BLOCKS_POTTED_ACACIA_SAPLING,
        BLOCKS_POTTED_ALLIUM,
        BLOCKS_POTTED_AZALEA_BUSH,
        BLOCKS_POTTED_AZURE_BLUET,
        BLOCKS_POTTED_BAMBOO,
        BLOCKS_POTTED_BIRCH_SAPLING,
        BLOCKS_POTTED_BLUE_ORCHID,
        BLOCKS_POTTED_BROWN_MUSHROOM,
        BLOCKS_POTTED_CACTUS,
        BLOCKS_POTTED_CHERRY_SAPLING,
        BLOCKS_POTTED_CLOSED_EYEBLOSSOM,
        BLOCKS_POTTED_CORNFLOWER,
        BLOCKS_POTTED_CRIMSON_FUNGUS,
        BLOCKS_POTTED_CRIMSON_ROOTS,
        BLOCKS_POTTED_DANDELION,
        BLOCKS_POTTED_DARK_OAK_SAPLING,
        BLOCKS_POTTED_DEAD_BUSH,
        BLOCKS_POTTED_FERN,
        BLOCKS_POTTED_FLOWERING_AZALEA_BUSH,
        BLOCKS_POTTED_GOLDEN_DANDELION,
        BLOCKS_POTTED_JUNGLE_SAPLING,
        BLOCKS_POTTED_LILY_OF_THE_VALLEY,
        BLOCKS_POTTED_MANGROVE_PROPAGULE,
        BLOCKS_POTTED_OAK_SAPLING,
        BLOCKS_POTTED_OPEN_EYEBLOSSOM,
        BLOCKS_POTTED_ORANGE_TULIP,
        BLOCKS_POTTED_OXEYE_DAISY,
        BLOCKS_POTTED_PALE_OAK_SAPLING,
        BLOCKS_POTTED_PINK_TULIP,
        BLOCKS_POTTED_POPLAR_SAPLING,
        BLOCKS_POTTED_POPPY,
        BLOCKS_POTTED_RED_MUSHROOM,
        BLOCKS_POTTED_RED_TULIP,
        BLOCKS_POTTED_SPRUCE_SAPLING,
        BLOCKS_POTTED_TORCHFLOWER,
        BLOCKS_POTTED_WARPED_FUNGUS,
        BLOCKS_POTTED_WARPED_ROOTS,
        BLOCKS_POTTED_WHITE_TULIP,
        BLOCKS_POTTED_WITHER_ROSE,
        BLOCKS_POWDER_SNOW,
        BLOCKS_POWDER_SNOW_CAULDRON,
        BLOCKS_POWERED_RAIL,
        BLOCKS_PRISMARINE,
        BLOCKS_PRISMARINE_BRICK_SLAB,
        BLOCKS_PRISMARINE_BRICK_STAIRS,
        BLOCKS_PRISMARINE_BRICKS,
        BLOCKS_PRISMARINE_SLAB,
        BLOCKS_PRISMARINE_STAIRS,
        BLOCKS_PRISMARINE_WALL,
        BLOCKS_PUMPKIN,
        BLOCKS_PUMPKIN_STEM,
        BLOCKS_PURPLE_BANNER,
        BLOCKS_PURPLE_BED,
        BLOCKS_PURPLE_CANDLE,
        BLOCKS_PURPLE_CANDLE_CAKE,
        BLOCKS_PURPLE_CARPET,
        BLOCKS_PURPLE_CONCRETE,
        BLOCKS_PURPLE_CONCRETE_POWDER,
        BLOCKS_PURPLE_CONCRETE_SLAB,
        BLOCKS_PURPLE_CONCRETE_STAIRS,
        BLOCKS_PURPLE_GLAZED_TERRACOTTA,
        BLOCKS_PURPLE_SHULKER_BOX,
        BLOCKS_PURPLE_STAINED_GLASS,
        BLOCKS_PURPLE_STAINED_GLASS_PANE,
        BLOCKS_PURPLE_TERRACOTTA,
        BLOCKS_PURPLE_WOOL,
        BLOCKS_PURPLE_WOOL_SLAB,
        BLOCKS_PURPLE_WOOL_STAIRS,
        BLOCKS_PURPUR_BLOCK,
        BLOCKS_PURPUR_PILLAR,
        BLOCKS_PURPUR_SLAB,
        BLOCKS_PURPUR_STAIRS,
        BLOCKS_QUARTZ_BLOCK,
        BLOCKS_QUARTZ_BRICKS,
        BLOCKS_QUARTZ_PILLAR,
        BLOCKS_QUARTZ_SLAB,
        BLOCKS_QUARTZ_STAIRS,
        BLOCKS_RAIL,
        BLOCKS_RAW_COPPER_BLOCK,
        BLOCKS_RAW_GOLD_BLOCK,
        BLOCKS_RAW_IRON_BLOCK,
        BLOCKS_RED_BANNER,
        BLOCKS_RED_BED,
        BLOCKS_RED_CANDLE,
        BLOCKS_RED_CANDLE_CAKE,
        BLOCKS_RED_CARPET,
        BLOCKS_RED_CONCRETE,
        BLOCKS_RED_CONCRETE_POWDER,
        BLOCKS_RED_CONCRETE_SLAB,
        BLOCKS_RED_CONCRETE_STAIRS,
        BLOCKS_RED_GLAZED_TERRACOTTA,
        BLOCKS_RED_MUSHROOM,
        BLOCKS_RED_MUSHROOM_BLOCK,
        BLOCKS_RED_NETHER_BRICK_SLAB,
        BLOCKS_RED_NETHER_BRICK_STAIRS,
        BLOCKS_RED_NETHER_BRICK_WALL,
        BLOCKS_RED_NETHER_BRICKS,
        BLOCKS_RED_POPLAR_LEAVES,
        BLOCKS_RED_SAND,
        BLOCKS_RED_SANDSTONE,
        BLOCKS_RED_SANDSTONE_SLAB,
        BLOCKS_RED_SANDSTONE_STAIRS,
        BLOCKS_RED_SANDSTONE_WALL,
        BLOCKS_RED_SHRUB,
        BLOCKS_RED_SHULKER_BOX,
        BLOCKS_RED_STAINED_GLASS,
        BLOCKS_RED_STAINED_GLASS_PANE,
        BLOCKS_RED_TERRACOTTA,
        BLOCKS_RED_TULIP,
        BLOCKS_RED_WOOL,
        BLOCKS_RED_WOOL_SLAB,
        BLOCKS_RED_WOOL_STAIRS,
        BLOCKS_REDSTONE_BLOCK,
        BLOCKS_REDSTONE_LAMP,
        BLOCKS_REDSTONE_ORE,
        BLOCKS_REDSTONE_TORCH,
        BLOCKS_REDSTONE_WIRE,
        BLOCKS_REINFORCED_DEEPSLATE,
        BLOCKS_REPEATER,
        BLOCKS_RESIN_BLOCK,
        BLOCKS_RESIN_BRICK_SLAB,
        BLOCKS_RESIN_BRICK_STAIRS,
        BLOCKS_RESIN_BRICK_WALL,
        BLOCKS_RESIN_BRICKS,
        BLOCKS_RESIN_CLUMP,
        BLOCKS_RESPAWN_ANCHOR,
        BLOCKS_ROOTED_DIRT,
        BLOCKS_ROSE_BUSH,
        BLOCKS_SAND,
        BLOCKS_SANDSTONE,
        BLOCKS_SANDSTONE_SLAB,
        BLOCKS_SANDSTONE_STAIRS,
        BLOCKS_SANDSTONE_WALL,
        BLOCKS_SCAFFOLDING,
        BLOCKS_SCULK,
        BLOCKS_SCULK_CATALYST,
        BLOCKS_SCULK_SENSOR,
        BLOCKS_SCULK_SHRIEKER,
        BLOCKS_SCULK_VEIN,
        BLOCKS_SEA_LANTERN,
        BLOCKS_SEA_PICKLE,
        BLOCKS_SEAGRASS,
        BLOCKS_SHELF_MUSHROOM,
        BLOCKS_SHORT_DRY_GRASS,
        BLOCKS_SHORT_GRASS,
        BLOCKS_SHROOMLIGHT,
        BLOCKS_SHULKER_BOX,
        BLOCKS_SKELETON_SKULL,
        BLOCKS_SLIME_BLOCK,
        BLOCKS_SMALL_AMETHYST_BUD,
        BLOCKS_SMALL_DRIPLEAF,
        BLOCKS_SMITHING_TABLE,
        BLOCKS_SMOKER,
        BLOCKS_SMOOTH_BASALT,
        BLOCKS_SMOOTH_QUARTZ,
        BLOCKS_SMOOTH_QUARTZ_SLAB,
        BLOCKS_SMOOTH_QUARTZ_STAIRS,
        BLOCKS_SMOOTH_RED_SANDSTONE,
        BLOCKS_SMOOTH_RED_SANDSTONE_SLAB,
        BLOCKS_SMOOTH_RED_SANDSTONE_STAIRS,
        BLOCKS_SMOOTH_SANDSTONE,
        BLOCKS_SMOOTH_SANDSTONE_SLAB,
        BLOCKS_SMOOTH_SANDSTONE_STAIRS,
        BLOCKS_SMOOTH_STONE,
        BLOCKS_SMOOTH_STONE_SLAB,
        BLOCKS_SNIFFER_EGG,
        BLOCKS_SNOW,
        BLOCKS_SNOW_BLOCK,
        BLOCKS_SNOW_BRICK_SLAB,
        BLOCKS_SNOW_BRICK_STAIRS,
        BLOCKS_SNOW_BRICK_WALL,
        BLOCKS_SNOW_BRICKS,
        BLOCKS_SOUL_CAMPFIRE,
        BLOCKS_SOUL_FIRE,
        BLOCKS_SOUL_LANTERN,
        BLOCKS_SOUL_SAND,
        BLOCKS_SOUL_SOIL,
        BLOCKS_SOUL_TORCH,
        BLOCKS_SPAWNER,
        BLOCKS_SPONGE,
        BLOCKS_SPORE_BLOSSOM,
        BLOCKS_SPRUCE_BUTTON,
        BLOCKS_SPRUCE_DOOR,
        BLOCKS_SPRUCE_FENCE,
        BLOCKS_SPRUCE_FENCE_GATE,
        BLOCKS_SPRUCE_HANGING_SIGN,
        BLOCKS_SPRUCE_LEAVES,
        BLOCKS_SPRUCE_LOG,
        BLOCKS_SPRUCE_PLANKS,
        BLOCKS_SPRUCE_PRESSURE_PLATE,
        BLOCKS_SPRUCE_SAPLING,
        BLOCKS_SPRUCE_SHELF,
        BLOCKS_SPRUCE_SIGN,
        BLOCKS_SPRUCE_SLAB,
        BLOCKS_SPRUCE_STAIRS,
        BLOCKS_SPRUCE_TRAPDOOR,
        BLOCKS_SPRUCE_WOOD,
        BLOCKS_STICKY_PISTON,
        BLOCKS_STONE,
        BLOCKS_STONE_BRICK_SLAB,
        BLOCKS_STONE_BRICK_STAIRS,
        BLOCKS_STONE_BRICK_WALL,
        BLOCKS_STONE_BRICKS,
        BLOCKS_STONE_BUTTON,
        BLOCKS_STONE_PRESSURE_PLATE,
        BLOCKS_STONE_SLAB,
        BLOCKS_STONE_STAIRS,
        BLOCKS_STONECUTTER,
        BLOCKS_STRAW_BED,
        BLOCKS_STRIPPED_ACACIA_LOG,
        BLOCKS_STRIPPED_ACACIA_WOOD,
        BLOCKS_STRIPPED_BAMBOO_BLOCK,
        BLOCKS_STRIPPED_BIRCH_LOG,
        BLOCKS_STRIPPED_BIRCH_WOOD,
        BLOCKS_STRIPPED_CHERRY_LOG,
        BLOCKS_STRIPPED_CHERRY_WOOD,
        BLOCKS_STRIPPED_CRIMSON_HYPHAE,
        BLOCKS_STRIPPED_CRIMSON_STEM,
        BLOCKS_STRIPPED_DARK_OAK_LOG,
        BLOCKS_STRIPPED_DARK_OAK_WOOD,
        BLOCKS_STRIPPED_JUNGLE_LOG,
        BLOCKS_STRIPPED_JUNGLE_WOOD,
        BLOCKS_STRIPPED_MANGROVE_LOG,
        BLOCKS_STRIPPED_MANGROVE_WOOD,
        BLOCKS_STRIPPED_OAK_LOG,
        BLOCKS_STRIPPED_OAK_WOOD,
        BLOCKS_STRIPPED_PALE_OAK_LOG,
        BLOCKS_STRIPPED_PALE_OAK_WOOD,
        BLOCKS_STRIPPED_POPLAR_LOG,
        BLOCKS_STRIPPED_POPLAR_WOOD,
        BLOCKS_STRIPPED_SPRUCE_LOG,
        BLOCKS_STRIPPED_SPRUCE_WOOD,
        BLOCKS_STRIPPED_WARPED_HYPHAE,
        BLOCKS_STRIPPED_WARPED_STEM,
        BLOCKS_SUGAR_CANE,
        BLOCKS_SULFUR,
        BLOCKS_SULFUR_BRICK_SLAB,
        BLOCKS_SULFUR_BRICK_STAIRS,
        BLOCKS_SULFUR_BRICK_WALL,
        BLOCKS_SULFUR_BRICKS,
        BLOCKS_SULFUR_SLAB,
        BLOCKS_SULFUR_SPIKE,
        BLOCKS_SULFUR_STAIRS,
        BLOCKS_SULFUR_WALL,
        BLOCKS_SUNFLOWER,
        BLOCKS_SUSPICIOUS_GRAVEL,
        BLOCKS_SUSPICIOUS_SAND,
        BLOCKS_SWEET_BERRY_BUSH,
        BLOCKS_TALL_DRY_GRASS,
        BLOCKS_TALL_GRASS,
        BLOCKS_TALL_SEAGRASS,
        BLOCKS_TARGET,
        BLOCKS_TERRACOTTA,
        BLOCKS_TINTED_GLASS,
        BLOCKS_TNT,
        BLOCKS_TORCH,
        BLOCKS_TORCHFLOWER,
        BLOCKS_TORCHFLOWER_CROP,
        BLOCKS_TRAPPED_CHEST,
        BLOCKS_TRIAL_SPAWNER,
        BLOCKS_TRIPWIRE,
        BLOCKS_TRIPWIRE_HOOK,
        BLOCKS_TUBE_CORAL,
        BLOCKS_TUBE_CORAL_BLOCK,
        BLOCKS_TUBE_CORAL_FAN,
        BLOCKS_TUFF,
        BLOCKS_TUFF_BRICK_SLAB,
        BLOCKS_TUFF_BRICK_STAIRS,
        BLOCKS_TUFF_BRICK_WALL,
        BLOCKS_TUFF_BRICKS,
        BLOCKS_TUFF_SLAB,
        BLOCKS_TUFF_STAIRS,
        BLOCKS_TUFF_WALL,
        BLOCKS_TURTLE_EGG,
        BLOCKS_TWISTING_VINES,
        BLOCKS_TWISTING_VINES_PLANT,
        BLOCKS_VAULT,
        BLOCKS_VERDANT_FROGLIGHT,
        BLOCKS_VINE,
        BLOCKS_WARPED_BUTTON,
        BLOCKS_WARPED_DOOR,
        BLOCKS_WARPED_FENCE,
        BLOCKS_WARPED_FENCE_GATE,
        BLOCKS_WARPED_FUNGUS,
        BLOCKS_WARPED_HANGING_SIGN,
        BLOCKS_WARPED_HYPHAE,
        BLOCKS_WARPED_NYLIUM,
        BLOCKS_WARPED_PLANKS,
        BLOCKS_WARPED_PRESSURE_PLATE,
        BLOCKS_WARPED_ROOTS,
        BLOCKS_WARPED_SHELF,
        BLOCKS_WARPED_SIGN,
        BLOCKS_WARPED_SLAB,
        BLOCKS_WARPED_STAIRS,
        BLOCKS_WARPED_STEM,
        BLOCKS_WARPED_TRAPDOOR,
        BLOCKS_WARPED_WART_BLOCK,
        BLOCKS_WATER_CAULDRON,
        BLOCKS_WAXED_CHISELED_COPPER,
        BLOCKS_WAXED_COPPER_BARS,
        BLOCKS_WAXED_COPPER_BLOCK,
        BLOCKS_WAXED_COPPER_BULB,
        BLOCKS_WAXED_COPPER_CHAIN,
        BLOCKS_WAXED_COPPER_CHEST,
        BLOCKS_WAXED_COPPER_DOOR,
        BLOCKS_WAXED_COPPER_GOLEM_STATUE,
        BLOCKS_WAXED_COPPER_GRATE,
        BLOCKS_WAXED_COPPER_LANTERN,
        BLOCKS_WAXED_COPPER_TRAPDOOR,
        BLOCKS_WAXED_CUT_COPPER,
        BLOCKS_WAXED_CUT_COPPER_SLAB,
        BLOCKS_WAXED_CUT_COPPER_STAIRS,
        BLOCKS_WAXED_EXPOSED_CHISELED_COPPER,
        BLOCKS_WAXED_EXPOSED_COPPER,
        BLOCKS_WAXED_EXPOSED_COPPER_BARS,
        BLOCKS_WAXED_EXPOSED_COPPER_BULB,
        BLOCKS_WAXED_EXPOSED_COPPER_CHAIN,
        BLOCKS_WAXED_EXPOSED_COPPER_CHEST,
        BLOCKS_WAXED_EXPOSED_COPPER_DOOR,
        BLOCKS_WAXED_EXPOSED_COPPER_GOLEM_STATUE,
        BLOCKS_WAXED_EXPOSED_COPPER_GRATE,
        BLOCKS_WAXED_EXPOSED_COPPER_LANTERN,
        BLOCKS_WAXED_EXPOSED_COPPER_TRAPDOOR,
        BLOCKS_WAXED_EXPOSED_CUT_COPPER,
        BLOCKS_WAXED_EXPOSED_CUT_COPPER_SLAB,
        BLOCKS_WAXED_EXPOSED_CUT_COPPER_STAIRS,
        BLOCKS_WAXED_EXPOSED_LIGHTNING_ROD,
        BLOCKS_WAXED_LIGHTNING_ROD,
        BLOCKS_WAXED_OXIDIZED_CHISELED_COPPER,
        BLOCKS_WAXED_OXIDIZED_COPPER,
        BLOCKS_WAXED_OXIDIZED_COPPER_BARS,
        BLOCKS_WAXED_OXIDIZED_COPPER_BULB,
        BLOCKS_WAXED_OXIDIZED_COPPER_CHAIN,
        BLOCKS_WAXED_OXIDIZED_COPPER_CHEST,
        BLOCKS_WAXED_OXIDIZED_COPPER_DOOR,
        BLOCKS_WAXED_OXIDIZED_COPPER_GOLEM_STATUE,
        BLOCKS_WAXED_OXIDIZED_COPPER_GRATE,
        BLOCKS_WAXED_OXIDIZED_COPPER_LANTERN,
        BLOCKS_WAXED_OXIDIZED_COPPER_TRAPDOOR,
        BLOCKS_WAXED_OXIDIZED_CUT_COPPER,
        BLOCKS_WAXED_OXIDIZED_CUT_COPPER_SLAB,
        BLOCKS_WAXED_OXIDIZED_CUT_COPPER_STAIRS,
        BLOCKS_WAXED_OXIDIZED_LIGHTNING_ROD,
        BLOCKS_WAXED_WEATHERED_CHISELED_COPPER,
        BLOCKS_WAXED_WEATHERED_COPPER,
        BLOCKS_WAXED_WEATHERED_COPPER_BARS,
        BLOCKS_WAXED_WEATHERED_COPPER_BULB,
        BLOCKS_WAXED_WEATHERED_COPPER_CHAIN,
        BLOCKS_WAXED_WEATHERED_COPPER_CHEST,
        BLOCKS_WAXED_WEATHERED_COPPER_DOOR,
        BLOCKS_WAXED_WEATHERED_COPPER_GOLEM_STATUE,
        BLOCKS_WAXED_WEATHERED_COPPER_GRATE,
        BLOCKS_WAXED_WEATHERED_COPPER_LANTERN,
        BLOCKS_WAXED_WEATHERED_COPPER_TRAPDOOR,
        BLOCKS_WAXED_WEATHERED_CUT_COPPER,
        BLOCKS_WAXED_WEATHERED_CUT_COPPER_SLAB,
        BLOCKS_WAXED_WEATHERED_CUT_COPPER_STAIRS,
        BLOCKS_WAXED_WEATHERED_LIGHTNING_ROD,
        BLOCKS_WEATHERED_CHISELED_COPPER,
        BLOCKS_WEATHERED_COPPER,
        BLOCKS_WEATHERED_COPPER_BARS,
        BLOCKS_WEATHERED_COPPER_BULB,
        BLOCKS_WEATHERED_COPPER_CHAIN,
        BLOCKS_WEATHERED_COPPER_CHEST,
        BLOCKS_WEATHERED_COPPER_DOOR,
        BLOCKS_WEATHERED_COPPER_GOLEM_STATUE,
        BLOCKS_WEATHERED_COPPER_GRATE,
        BLOCKS_WEATHERED_COPPER_LANTERN,
        BLOCKS_WEATHERED_COPPER_TRAPDOOR,
        BLOCKS_WEATHERED_CUT_COPPER,
        BLOCKS_WEATHERED_CUT_COPPER_SLAB,
        BLOCKS_WEATHERED_CUT_COPPER_STAIRS,
        BLOCKS_WEATHERED_LIGHTNING_ROD,
        BLOCKS_WEEPING_VINES,
        BLOCKS_WEEPING_VINES_PLANT,
        BLOCKS_WET_SPONGE,
        BLOCKS_WHEAT,
        BLOCKS_WHITE_BANNER,
        BLOCKS_WHITE_BED,
        BLOCKS_WHITE_CANDLE,
        BLOCKS_WHITE_CANDLE_CAKE,
        BLOCKS_WHITE_CARPET,
        BLOCKS_WHITE_CONCRETE,
        BLOCKS_WHITE_CONCRETE_POWDER,
        BLOCKS_WHITE_CONCRETE_SLAB,
        BLOCKS_WHITE_CONCRETE_STAIRS,
        BLOCKS_WHITE_GLAZED_TERRACOTTA,
        BLOCKS_WHITE_SHULKER_BOX,
        BLOCKS_WHITE_STAINED_GLASS,
        BLOCKS_WHITE_STAINED_GLASS_PANE,
        BLOCKS_WHITE_TERRACOTTA,
        BLOCKS_WHITE_TULIP,
        BLOCKS_WHITE_WOOL,
        BLOCKS_WHITE_WOOL_SLAB,
        BLOCKS_WHITE_WOOL_STAIRS,
        BLOCKS_WILDFLOWERS,
        BLOCKS_WITHER_ROSE,
        BLOCKS_WITHER_SKELETON_SKULL,
        BLOCKS_YELLOW_BANNER,
        BLOCKS_YELLOW_BED,
        BLOCKS_YELLOW_CANDLE,
        BLOCKS_YELLOW_CANDLE_CAKE,
        BLOCKS_YELLOW_CARPET,
        BLOCKS_YELLOW_CONCRETE,
        BLOCKS_YELLOW_CONCRETE_POWDER,
        BLOCKS_YELLOW_CONCRETE_SLAB,
        BLOCKS_YELLOW_CONCRETE_STAIRS,
        BLOCKS_YELLOW_GLAZED_TERRACOTTA,
        BLOCKS_YELLOW_POPLAR_LEAVES,
        BLOCKS_YELLOW_SHULKER_BOX,
        BLOCKS_YELLOW_STAINED_GLASS,
        BLOCKS_YELLOW_STAINED_GLASS_PANE,
        BLOCKS_YELLOW_TERRACOTTA,
        BLOCKS_YELLOW_WOOL,
        BLOCKS_YELLOW_WOOL_SLAB,
        BLOCKS_YELLOW_WOOL_STAIRS,
        BLOCKS_ZOMBIE_HEAD,
        BRUSH_ARMADILLO,
        CARVE_PUMPKIN,
        CHARGED_CREEPER_CREEPER,
        CHARGED_CREEPER_PIGLIN,
        CHARGED_CREEPER_ROOT,
        CHARGED_CREEPER_SKELETON,
        CHARGED_CREEPER_WITHER_SKELETON,
        CHARGED_CREEPER_ZOMBIE,
        CHESTS_ABANDONED_CAMP_COMMON_CHEST,
        CHESTS_ABANDONED_CAMP_SECRET_CHEST,
        CHESTS_ABANDONED_MINESHAFT,
        CHESTS_ANCIENT_CITY,
        CHESTS_ANCIENT_CITY_ICE_BOX,
        CHESTS_BASTION_BRIDGE,
        CHESTS_BASTION_HOGLIN_STABLE,
        CHESTS_BASTION_OTHER,
        CHESTS_BASTION_TREASURE,
        CHESTS_BURIED_TREASURE,
        CHESTS_DESERT_PYRAMID,
        CHESTS_END_CITY_TREASURE,
        CHESTS_IGLOO_CHEST,
        CHESTS_JUNGLE_TEMPLE,
        CHESTS_JUNGLE_TEMPLE_DISPENSER,
        CHESTS_NETHER_BRIDGE,
        CHESTS_PILLAGER_OUTPOST,
        CHESTS_RUINED_PORTAL,
        CHESTS_SHIPWRECK_MAP,
        CHESTS_SHIPWRECK_SUPPLY,
        CHESTS_SHIPWRECK_TREASURE,
        CHESTS_SIMPLE_DUNGEON,
        CHESTS_SPAWN_BONUS_CHEST,
        CHESTS_STRONGHOLD_CORRIDOR,
        CHESTS_STRONGHOLD_CROSSING,
        CHESTS_STRONGHOLD_LIBRARY,
        CHESTS_TRIAL_CHAMBERS_CORRIDOR,
        CHESTS_TRIAL_CHAMBERS_ENTRANCE,
        CHESTS_TRIAL_CHAMBERS_INTERSECTION,
        CHESTS_TRIAL_CHAMBERS_INTERSECTION_BARREL,
        CHESTS_TRIAL_CHAMBERS_REWARD,
        CHESTS_TRIAL_CHAMBERS_REWARD_COMMON,
        CHESTS_TRIAL_CHAMBERS_REWARD_OMINOUS,
        CHESTS_TRIAL_CHAMBERS_REWARD_OMINOUS_COMMON,
        CHESTS_TRIAL_CHAMBERS_REWARD_OMINOUS_RARE,
        CHESTS_TRIAL_CHAMBERS_REWARD_OMINOUS_UNIQUE,
        CHESTS_TRIAL_CHAMBERS_REWARD_RARE,
        CHESTS_TRIAL_CHAMBERS_REWARD_UNIQUE,
        CHESTS_TRIAL_CHAMBERS_SUPPLY,
        CHESTS_UNDERWATER_RUIN_BIG,
        CHESTS_UNDERWATER_RUIN_SMALL,
        CHESTS_VILLAGE_VILLAGE_ARMORER,
        CHESTS_VILLAGE_VILLAGE_BUTCHER,
        CHESTS_VILLAGE_VILLAGE_CARTOGRAPHER,
        CHESTS_VILLAGE_VILLAGE_DESERT_HOUSE,
        CHESTS_VILLAGE_VILLAGE_FISHER,
        CHESTS_VILLAGE_VILLAGE_FLETCHER,
        CHESTS_VILLAGE_VILLAGE_MASON,
        CHESTS_VILLAGE_VILLAGE_PLAINS_HOUSE,
        CHESTS_VILLAGE_VILLAGE_SAVANNA_HOUSE,
        CHESTS_VILLAGE_VILLAGE_SHEPHERD,
        CHESTS_VILLAGE_VILLAGE_SNOWY_HOUSE,
        CHESTS_VILLAGE_VILLAGE_TAIGA_HOUSE,
        CHESTS_VILLAGE_VILLAGE_TANNERY,
        CHESTS_VILLAGE_VILLAGE_TEMPLE,
        CHESTS_VILLAGE_VILLAGE_TOOLSMITH,
        CHESTS_VILLAGE_VILLAGE_WEAPONSMITH,
        CHESTS_WOODLAND_MANSION,
        DISPENSERS_TRIAL_CHAMBERS_CHAMBER,
        DISPENSERS_TRIAL_CHAMBERS_CORRIDOR,
        DISPENSERS_TRIAL_CHAMBERS_WATER,
        ENTITIES_ALLAY,
        ENTITIES_ARMADILLO,
        ENTITIES_ARMOR_STAND,
        ENTITIES_AXOLOTL,
        ENTITIES_BAT,
        ENTITIES_BEE,
        ENTITIES_BLAZE,
        ENTITIES_BOGGED,
        ENTITIES_BREEZE,
        ENTITIES_CAMEL,
        ENTITIES_CAMEL_HUSK,
        ENTITIES_CAT,
        ENTITIES_CAVE_SPIDER,
        ENTITIES_CHICKEN,
        ENTITIES_COD,
        ENTITIES_COPPER_GOLEM,
        ENTITIES_COW,
        ENTITIES_CREAKING,
        ENTITIES_CREEPER,
        ENTITIES_DOLPHIN,
        ENTITIES_DONKEY,
        ENTITIES_DROWNED,
        ENTITIES_ELDER_GUARDIAN,
        ENTITIES_ENDER_DRAGON,
        ENTITIES_ENDERMAN,
        ENTITIES_ENDERMITE,
        ENTITIES_EVOKER,
        ENTITIES_FOX,
        ENTITIES_FROG,
        ENTITIES_FROSTBITE,
        ENTITIES_GHAST,
        ENTITIES_GIANT,
        ENTITIES_GLOW_SQUID,
        ENTITIES_GOAT,
        ENTITIES_GUARDIAN,
        ENTITIES_HAPPY_GHAST,
        ENTITIES_HOGLIN,
        ENTITIES_HORSE,
        ENTITIES_HUSK,
        ENTITIES_ILLUSIONER,
        ENTITIES_IRON_GOLEM,
        ENTITIES_LLAMA,
        ENTITIES_MAGMA_CUBE,
        ENTITIES_MANNEQUIN,
        ENTITIES_MOOSHROOM,
        ENTITIES_MULE,
        ENTITIES_NAUTILUS,
        ENTITIES_OCELOT,
        ENTITIES_PANDA,
        ENTITIES_PARCHED,
        ENTITIES_PARROT,
        ENTITIES_PHANTOM,
        ENTITIES_PIG,
        ENTITIES_PIGLIN,
        ENTITIES_PIGLIN_BRUTE,
        ENTITIES_PILLAGER,
        ENTITIES_PLAYER,
        ENTITIES_POLAR_BEAR,
        ENTITIES_PUFFERFISH,
        ENTITIES_RABBIT,
        ENTITIES_RAVAGER,
        ENTITIES_SALMON,
        ENTITIES_SHEEP,
        ENTITIES_SHEEP_BLACK,
        ENTITIES_SHEEP_BLUE,
        ENTITIES_SHEEP_BROWN,
        ENTITIES_SHEEP_CYAN,
        ENTITIES_SHEEP_GRAY,
        ENTITIES_SHEEP_GREEN,
        ENTITIES_SHEEP_LIGHT_BLUE,
        ENTITIES_SHEEP_LIGHT_GRAY,
        ENTITIES_SHEEP_LIME,
        ENTITIES_SHEEP_MAGENTA,
        ENTITIES_SHEEP_ORANGE,
        ENTITIES_SHEEP_PINK,
        ENTITIES_SHEEP_PURPLE,
        ENTITIES_SHEEP_RED,
        ENTITIES_SHEEP_WHITE,
        ENTITIES_SHEEP_YELLOW,
        ENTITIES_SHULKER,
        ENTITIES_SILVERFISH,
        ENTITIES_SKELETON,
        ENTITIES_SKELETON_HORSE,
        ENTITIES_SLIME,
        ENTITIES_SNIFFER,
        ENTITIES_SNOW_GOLEM,
        ENTITIES_SPIDER,
        ENTITIES_SQUID,
        ENTITIES_STRAY,
        ENTITIES_STRIDER,
        ENTITIES_SULFUR_CUBE,
        ENTITIES_TADPOLE,
        ENTITIES_TRADER_LLAMA,
        ENTITIES_TROPICAL_FISH,
        ENTITIES_TURTLE,
        ENTITIES_VEX,
        ENTITIES_VILLAGER,
        ENTITIES_VINDICATOR,
        ENTITIES_WANDERING_TRADER,
        ENTITIES_WARDEN,
        ENTITIES_WITCH,
        ENTITIES_WITHER,
        ENTITIES_WITHER_SKELETON,
        ENTITIES_WOLF,
        ENTITIES_ZOGLIN,
        ENTITIES_ZOMBIE,
        ENTITIES_ZOMBIE_HORSE,
        ENTITIES_ZOMBIE_NAUTILUS,
        ENTITIES_ZOMBIE_VILLAGER,
        ENTITIES_ZOMBIFIED_PIGLIN,
        EQUIPMENT_TRIAL_CHAMBER,
        EQUIPMENT_TRIAL_CHAMBER_MELEE,
        EQUIPMENT_TRIAL_CHAMBER_RANGED,
        GAMEPLAY_ARMADILLO_SHED,
        GAMEPLAY_CAT_MORNING_GIFT,
        GAMEPLAY_CHICKEN_LAY,
        GAMEPLAY_FISHING,
        GAMEPLAY_FISHING_FISH,
        GAMEPLAY_FISHING_JUNK,
        GAMEPLAY_FISHING_TREASURE,
        GAMEPLAY_HERO_OF_THE_VILLAGE_ARMORER_GIFT,
        GAMEPLAY_HERO_OF_THE_VILLAGE_BABY_GIFT,
        GAMEPLAY_HERO_OF_THE_VILLAGE_BUTCHER_GIFT,
        GAMEPLAY_HERO_OF_THE_VILLAGE_CARTOGRAPHER_GIFT,
        GAMEPLAY_HERO_OF_THE_VILLAGE_CLERIC_GIFT,
        GAMEPLAY_HERO_OF_THE_VILLAGE_FARMER_GIFT,
        GAMEPLAY_HERO_OF_THE_VILLAGE_FISHERMAN_GIFT,
        GAMEPLAY_HERO_OF_THE_VILLAGE_FLETCHER_GIFT,
        GAMEPLAY_HERO_OF_THE_VILLAGE_LEATHERWORKER_GIFT,
        GAMEPLAY_HERO_OF_THE_VILLAGE_LIBRARIAN_GIFT,
        GAMEPLAY_HERO_OF_THE_VILLAGE_MASON_GIFT,
        GAMEPLAY_HERO_OF_THE_VILLAGE_SHEPHERD_GIFT,
        GAMEPLAY_HERO_OF_THE_VILLAGE_TOOLSMITH_GIFT,
        GAMEPLAY_HERO_OF_THE_VILLAGE_UNEMPLOYED_GIFT,
        GAMEPLAY_HERO_OF_THE_VILLAGE_WEAPONSMITH_GIFT,
        GAMEPLAY_PANDA_SNEEZE,
        GAMEPLAY_PIGLIN_BARTERING,
        GAMEPLAY_SNIFFER_DIGGING,
        GAMEPLAY_TURTLE_GROW,
        HARVEST_BEEHIVE,
        HARVEST_CAVE_VINE,
        HARVEST_SWEET_BERRY_BUSH,
        POTS_TRIAL_CHAMBERS_CORRIDOR,
        SHEARING_BOGGED,
        SHEARING_MOOSHROOM,
        SHEARING_MOOSHROOM_BROWN,
        SHEARING_MOOSHROOM_RED,
        SHEARING_SHEEP,
        SHEARING_SHEEP_BLACK,
        SHEARING_SHEEP_BLUE,
        SHEARING_SHEEP_BROWN,
        SHEARING_SHEEP_CYAN,
        SHEARING_SHEEP_GRAY,
        SHEARING_SHEEP_GREEN,
        SHEARING_SHEEP_LIGHT_BLUE,
        SHEARING_SHEEP_LIGHT_GRAY,
        SHEARING_SHEEP_LIME,
        SHEARING_SHEEP_MAGENTA,
        SHEARING_SHEEP_ORANGE,
        SHEARING_SHEEP_PINK,
        SHEARING_SHEEP_PURPLE,
        SHEARING_SHEEP_RED,
        SHEARING_SHEEP_WHITE,
        SHEARING_SHEEP_YELLOW,
        SHEARING_SNOW_GOLEM,
        SPAWNERS_OMINOUS_TRIAL_CHAMBER_CONSUMABLES,
        SPAWNERS_OMINOUS_TRIAL_CHAMBER_KEY,
        SPAWNERS_TRIAL_CHAMBER_CONSUMABLES,
        SPAWNERS_TRIAL_CHAMBER_ITEMS_TO_DROP_WHEN_OMINOUS,
        SPAWNERS_TRIAL_CHAMBER_KEY,
        TILL_ROOTED_DIRT
    );

    private LootTableKeys() {
        throw new UnsupportedOperationException("LootTableKeys cannot be instantiated.");
    }

    private static TypedKey<LootTable> create(@KeyPattern final String value) {
        return TypedKey.withRegistry(ServerRegistryKey.LOOT_TABLE, value);
    }

    /**
     * Returns a stream containing all keys declared by this class.
     *
     * @return a stream of registry keys
     */
    public static Stream<TypedKey<LootTable>> values() {
        return VALUES.stream();
    }
}
