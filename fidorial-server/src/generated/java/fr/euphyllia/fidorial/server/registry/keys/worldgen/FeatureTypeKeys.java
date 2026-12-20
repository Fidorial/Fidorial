package fr.euphyllia.fidorial.server.registry.keys.worldgen;

import fr.euphyllia.fidorial.server.registry.ServerRegistryKey;
import fr.euphyllia.fidorial.server.registry.data.worldgen.FeatureType;
import fr.fidorial.annotation.MinecraftData;
import fr.fidorial.registry.TypedKey;
import java.util.List;
import java.util.stream.Stream;
import net.kyori.adventure.key.KeyPattern;

/// Typed keys for entries in the `minecraft:worldgen/feature_type` registry.
@MinecraftData
public final class FeatureTypeKeys {
    /// Key for `minecraft:bamboo`.
    public static final TypedKey<FeatureType> BAMBOO = create("bamboo");

    /// Key for `minecraft:block_blob`.
    public static final TypedKey<FeatureType> BLOCK_BLOB = create("block_blob");

    /// Key for `minecraft:block_column`.
    public static final TypedKey<FeatureType> BLOCK_COLUMN = create("block_column");

    /// Key for `minecraft:block_pile`.
    public static final TypedKey<FeatureType> BLOCK_PILE = create("block_pile");

    /// Key for `minecraft:blue_ice`.
    public static final TypedKey<FeatureType> BLUE_ICE = create("blue_ice");

    /// Key for `minecraft:bonus_chest`.
    public static final TypedKey<FeatureType> BONUS_CHEST = create("bonus_chest");

    /// Key for `minecraft:chorus_plant`.
    public static final TypedKey<FeatureType> CHORUS_PLANT = create("chorus_plant");

    /// Key for `minecraft:coral_claw`.
    public static final TypedKey<FeatureType> CORAL_CLAW = create("coral_claw");

    /// Key for `minecraft:coral_tree`.
    public static final TypedKey<FeatureType> CORAL_TREE = create("coral_tree");

    /// Key for `minecraft:crevasse`.
    public static final TypedKey<FeatureType> CREVASSE = create("crevasse");

    /// Key for `minecraft:delta_feature`.
    public static final TypedKey<FeatureType> DELTA_FEATURE = create("delta_feature");

    /// Key for `minecraft:disk`.
    public static final TypedKey<FeatureType> DISK = create("disk");

    /// Key for `minecraft:end_gateway`.
    public static final TypedKey<FeatureType> END_GATEWAY = create("end_gateway");

    /// Key for `minecraft:end_island`.
    public static final TypedKey<FeatureType> END_ISLAND = create("end_island");

    /// Key for `minecraft:end_platform`.
    public static final TypedKey<FeatureType> END_PLATFORM = create("end_platform");

    /// Key for `minecraft:end_podium`.
    public static final TypedKey<FeatureType> END_PODIUM = create("end_podium");

    /// Key for `minecraft:end_spike`.
    public static final TypedKey<FeatureType> END_SPIKE = create("end_spike");

    /// Key for `minecraft:fallen_tree`.
    public static final TypedKey<FeatureType> FALLEN_TREE = create("fallen_tree");

    /// Key for `minecraft:fill_layer`.
    public static final TypedKey<FeatureType> FILL_LAYER = create("fill_layer");

    /// Key for `minecraft:fossil`.
    public static final TypedKey<FeatureType> FOSSIL = create("fossil");

    /// Key for `minecraft:freeze_top_layer`.
    public static final TypedKey<FeatureType> FREEZE_TOP_LAYER = create("freeze_top_layer");

    /// Key for `minecraft:geode`.
    public static final TypedKey<FeatureType> GEODE = create("geode");

    /// Key for `minecraft:huge_brown_mushroom`.
    public static final TypedKey<FeatureType> HUGE_BROWN_MUSHROOM = create("huge_brown_mushroom");

    /// Key for `minecraft:huge_fungus`.
    public static final TypedKey<FeatureType> HUGE_FUNGUS = create("huge_fungus");

    /// Key for `minecraft:huge_red_mushroom`.
    public static final TypedKey<FeatureType> HUGE_RED_MUSHROOM = create("huge_red_mushroom");

    /// Key for `minecraft:iceberg`.
    public static final TypedKey<FeatureType> ICEBERG = create("iceberg");

    /// Key for `minecraft:lake`.
    public static final TypedKey<FeatureType> LAKE = create("lake");

    /// Key for `minecraft:large_speleothem`.
    public static final TypedKey<FeatureType> LARGE_SPELEOTHEM = create("large_speleothem");

    /// Key for `minecraft:monster_room`.
    public static final TypedKey<FeatureType> MONSTER_ROOM = create("monster_room");

    /// Key for `minecraft:multiface_growth`.
    public static final TypedKey<FeatureType> MULTIFACE_GROWTH = create("multiface_growth");

    /// Key for `minecraft:netherrack_replace_blobs`.
    public static final TypedKey<FeatureType> NETHERRACK_REPLACE_BLOBS = create("netherrack_replace_blobs");

    /// Key for `minecraft:no_op`.
    public static final TypedKey<FeatureType> NO_OP = create("no_op");

    /// Key for `minecraft:ore`.
    public static final TypedKey<FeatureType> ORE = create("ore");

    /// Key for `minecraft:overlay`.
    public static final TypedKey<FeatureType> OVERLAY = create("overlay");

    /// Key for `minecraft:projected_random_patchy_square`.
    public static final TypedKey<FeatureType> PROJECTED_RANDOM_PATCHY_SQUARE = create("projected_random_patchy_square");

    /// Key for `minecraft:random_boolean_selector`.
    public static final TypedKey<FeatureType> RANDOM_BOOLEAN_SELECTOR = create("random_boolean_selector");

    /// Key for `minecraft:random_neighbor_spread`.
    public static final TypedKey<FeatureType> RANDOM_NEIGHBOR_SPREAD = create("random_neighbor_spread");

    /// Key for `minecraft:random_selector`.
    public static final TypedKey<FeatureType> RANDOM_SELECTOR = create("random_selector");

    /// Key for `minecraft:replace_single_block`.
    public static final TypedKey<FeatureType> REPLACE_SINGLE_BLOCK = create("replace_single_block");

    /// Key for `minecraft:root_system`.
    public static final TypedKey<FeatureType> ROOT_SYSTEM = create("root_system");

    /// Key for `minecraft:scattered_ore`.
    public static final TypedKey<FeatureType> SCATTERED_ORE = create("scattered_ore");

    /// Key for `minecraft:sculk_patch`.
    public static final TypedKey<FeatureType> SCULK_PATCH = create("sculk_patch");

    /// Key for `minecraft:sequence`.
    public static final TypedKey<FeatureType> SEQUENCE = create("sequence");

    /// Key for `minecraft:simple_block`.
    public static final TypedKey<FeatureType> SIMPLE_BLOCK = create("simple_block");

    /// Key for `minecraft:simple_random_selector`.
    public static final TypedKey<FeatureType> SIMPLE_RANDOM_SELECTOR = create("simple_random_selector");

    /// Key for `minecraft:single_block_pillar`.
    public static final TypedKey<FeatureType> SINGLE_BLOCK_PILLAR = create("single_block_pillar");

    /// Key for `minecraft:speleothem`.
    public static final TypedKey<FeatureType> SPELEOTHEM = create("speleothem");

    /// Key for `minecraft:speleothem_cluster`.
    public static final TypedKey<FeatureType> SPELEOTHEM_CLUSTER = create("speleothem_cluster");

    /// Key for `minecraft:spike`.
    public static final TypedKey<FeatureType> SPIKE = create("spike");

    /// Key for `minecraft:spring_feature`.
    public static final TypedKey<FeatureType> SPRING_FEATURE = create("spring_feature");

    /// Key for `minecraft:stepped_column_cluster`.
    public static final TypedKey<FeatureType> STEPPED_COLUMN_CLUSTER = create("stepped_column_cluster");

    /// Key for `minecraft:template`.
    public static final TypedKey<FeatureType> TEMPLATE = create("template");

    /// Key for `minecraft:tree`.
    public static final TypedKey<FeatureType> TREE = create("tree");

    /// Key for `minecraft:underwater_magma`.
    public static final TypedKey<FeatureType> UNDERWATER_MAGMA = create("underwater_magma");

    /// Key for `minecraft:vegetation_patch`.
    public static final TypedKey<FeatureType> VEGETATION_PATCH = create("vegetation_patch");

    /// Key for `minecraft:vines`.
    public static final TypedKey<FeatureType> VINES = create("vines");

    /// Key for `minecraft:void_start_platform`.
    public static final TypedKey<FeatureType> VOID_START_PLATFORM = create("void_start_platform");

    /// Key for `minecraft:waterlogged_vegetation_patch`.
    public static final TypedKey<FeatureType> WATERLOGGED_VEGETATION_PATCH = create("waterlogged_vegetation_patch");

    /// Key for `minecraft:weighted_random_selector`.
    public static final TypedKey<FeatureType> WEIGHTED_RANDOM_SELECTOR = create("weighted_random_selector");

    private static final List<TypedKey<FeatureType>> VALUES = List.of(
        BAMBOO,
        BLOCK_BLOB,
        BLOCK_COLUMN,
        BLOCK_PILE,
        BLUE_ICE,
        BONUS_CHEST,
        CHORUS_PLANT,
        CORAL_CLAW,
        CORAL_TREE,
        CREVASSE,
        DELTA_FEATURE,
        DISK,
        END_GATEWAY,
        END_ISLAND,
        END_PLATFORM,
        END_PODIUM,
        END_SPIKE,
        FALLEN_TREE,
        FILL_LAYER,
        FOSSIL,
        FREEZE_TOP_LAYER,
        GEODE,
        HUGE_BROWN_MUSHROOM,
        HUGE_FUNGUS,
        HUGE_RED_MUSHROOM,
        ICEBERG,
        LAKE,
        LARGE_SPELEOTHEM,
        MONSTER_ROOM,
        MULTIFACE_GROWTH,
        NETHERRACK_REPLACE_BLOBS,
        NO_OP,
        ORE,
        OVERLAY,
        PROJECTED_RANDOM_PATCHY_SQUARE,
        RANDOM_BOOLEAN_SELECTOR,
        RANDOM_NEIGHBOR_SPREAD,
        RANDOM_SELECTOR,
        REPLACE_SINGLE_BLOCK,
        ROOT_SYSTEM,
        SCATTERED_ORE,
        SCULK_PATCH,
        SEQUENCE,
        SIMPLE_BLOCK,
        SIMPLE_RANDOM_SELECTOR,
        SINGLE_BLOCK_PILLAR,
        SPELEOTHEM,
        SPELEOTHEM_CLUSTER,
        SPIKE,
        SPRING_FEATURE,
        STEPPED_COLUMN_CLUSTER,
        TEMPLATE,
        TREE,
        UNDERWATER_MAGMA,
        VEGETATION_PATCH,
        VINES,
        VOID_START_PLATFORM,
        WATERLOGGED_VEGETATION_PATCH,
        WEIGHTED_RANDOM_SELECTOR
    );

    private FeatureTypeKeys() {
        throw new UnsupportedOperationException("FeatureTypeKeys cannot be instantiated.");
    }

    private static TypedKey<FeatureType> create(@KeyPattern final String value) {
        return TypedKey.withRegistry(ServerRegistryKey.FEATURE_TYPE, value);
    }

    /// Returns a stream containing all keys declared by this class.
    ///
    /// @return a stream of registry keys
    public static Stream<TypedKey<FeatureType>> values() {
        return VALUES.stream();
    }
}
