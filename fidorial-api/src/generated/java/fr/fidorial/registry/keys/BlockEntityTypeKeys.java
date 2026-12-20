package fr.fidorial.registry.keys;

import fr.fidorial.annotation.MinecraftData;
import fr.fidorial.registry.RegistryKey;
import fr.fidorial.registry.TypedKey;
import fr.fidorial.registry.data.BlockEntityType;
import java.util.List;
import java.util.stream.Stream;
import net.kyori.adventure.key.KeyPattern;

/// Typed keys for entries in the `minecraft:block_entity_type` registry.
@MinecraftData
public final class BlockEntityTypeKeys {
    /// Key for `minecraft:banner`.
    public static final TypedKey<BlockEntityType> BANNER = create("banner");

    /// Key for `minecraft:barrel`.
    public static final TypedKey<BlockEntityType> BARREL = create("barrel");

    /// Key for `minecraft:beacon`.
    public static final TypedKey<BlockEntityType> BEACON = create("beacon");

    /// Key for `minecraft:beehive`.
    public static final TypedKey<BlockEntityType> BEEHIVE = create("beehive");

    /// Key for `minecraft:bell`.
    public static final TypedKey<BlockEntityType> BELL = create("bell");

    /// Key for `minecraft:blast_furnace`.
    public static final TypedKey<BlockEntityType> BLAST_FURNACE = create("blast_furnace");

    /// Key for `minecraft:brewing_stand`.
    public static final TypedKey<BlockEntityType> BREWING_STAND = create("brewing_stand");

    /// Key for `minecraft:brushable_block`.
    public static final TypedKey<BlockEntityType> BRUSHABLE_BLOCK = create("brushable_block");

    /// Key for `minecraft:calibrated_sculk_sensor`.
    public static final TypedKey<BlockEntityType> CALIBRATED_SCULK_SENSOR = create("calibrated_sculk_sensor");

    /// Key for `minecraft:campfire`.
    public static final TypedKey<BlockEntityType> CAMPFIRE = create("campfire");

    /// Key for `minecraft:chest`.
    public static final TypedKey<BlockEntityType> CHEST = create("chest");

    /// Key for `minecraft:chiseled_bookshelf`.
    public static final TypedKey<BlockEntityType> CHISELED_BOOKSHELF = create("chiseled_bookshelf");

    /// Key for `minecraft:command_block`.
    public static final TypedKey<BlockEntityType> COMMAND_BLOCK = create("command_block");

    /// Key for `minecraft:comparator`.
    public static final TypedKey<BlockEntityType> COMPARATOR = create("comparator");

    /// Key for `minecraft:conduit`.
    public static final TypedKey<BlockEntityType> CONDUIT = create("conduit");

    /// Key for `minecraft:copper_golem_statue`.
    public static final TypedKey<BlockEntityType> COPPER_GOLEM_STATUE = create("copper_golem_statue");

    /// Key for `minecraft:crafter`.
    public static final TypedKey<BlockEntityType> CRAFTER = create("crafter");

    /// Key for `minecraft:creaking_heart`.
    public static final TypedKey<BlockEntityType> CREAKING_HEART = create("creaking_heart");

    /// Key for `minecraft:daylight_detector`.
    public static final TypedKey<BlockEntityType> DAYLIGHT_DETECTOR = create("daylight_detector");

    /// Key for `minecraft:decorated_pot`.
    public static final TypedKey<BlockEntityType> DECORATED_POT = create("decorated_pot");

    /// Key for `minecraft:dispenser`.
    public static final TypedKey<BlockEntityType> DISPENSER = create("dispenser");

    /// Key for `minecraft:dropper`.
    public static final TypedKey<BlockEntityType> DROPPER = create("dropper");

    /// Key for `minecraft:enchanting_table`.
    public static final TypedKey<BlockEntityType> ENCHANTING_TABLE = create("enchanting_table");

    /// Key for `minecraft:end_gateway`.
    public static final TypedKey<BlockEntityType> END_GATEWAY = create("end_gateway");

    /// Key for `minecraft:end_portal`.
    public static final TypedKey<BlockEntityType> END_PORTAL = create("end_portal");

    /// Key for `minecraft:ender_chest`.
    public static final TypedKey<BlockEntityType> ENDER_CHEST = create("ender_chest");

    /// Key for `minecraft:furnace`.
    public static final TypedKey<BlockEntityType> FURNACE = create("furnace");

    /// Key for `minecraft:hanging_sign`.
    public static final TypedKey<BlockEntityType> HANGING_SIGN = create("hanging_sign");

    /// Key for `minecraft:hopper`.
    public static final TypedKey<BlockEntityType> HOPPER = create("hopper");

    /// Key for `minecraft:jigsaw`.
    public static final TypedKey<BlockEntityType> JIGSAW = create("jigsaw");

    /// Key for `minecraft:jukebox`.
    public static final TypedKey<BlockEntityType> JUKEBOX = create("jukebox");

    /// Key for `minecraft:lectern`.
    public static final TypedKey<BlockEntityType> LECTERN = create("lectern");

    /// Key for `minecraft:mob_spawner`.
    public static final TypedKey<BlockEntityType> MOB_SPAWNER = create("mob_spawner");

    /// Key for `minecraft:piston`.
    public static final TypedKey<BlockEntityType> PISTON = create("piston");

    /// Key for `minecraft:potent_sulfur`.
    public static final TypedKey<BlockEntityType> POTENT_SULFUR = create("potent_sulfur");

    /// Key for `minecraft:sculk_catalyst`.
    public static final TypedKey<BlockEntityType> SCULK_CATALYST = create("sculk_catalyst");

    /// Key for `minecraft:sculk_sensor`.
    public static final TypedKey<BlockEntityType> SCULK_SENSOR = create("sculk_sensor");

    /// Key for `minecraft:sculk_shrieker`.
    public static final TypedKey<BlockEntityType> SCULK_SHRIEKER = create("sculk_shrieker");

    /// Key for `minecraft:shelf`.
    public static final TypedKey<BlockEntityType> SHELF = create("shelf");

    /// Key for `minecraft:shulker_box`.
    public static final TypedKey<BlockEntityType> SHULKER_BOX = create("shulker_box");

    /// Key for `minecraft:sign`.
    public static final TypedKey<BlockEntityType> SIGN = create("sign");

    /// Key for `minecraft:skull`.
    public static final TypedKey<BlockEntityType> SKULL = create("skull");

    /// Key for `minecraft:smoker`.
    public static final TypedKey<BlockEntityType> SMOKER = create("smoker");

    /// Key for `minecraft:structure_block`.
    public static final TypedKey<BlockEntityType> STRUCTURE_BLOCK = create("structure_block");

    /// Key for `minecraft:test_block`.
    public static final TypedKey<BlockEntityType> TEST_BLOCK = create("test_block");

    /// Key for `minecraft:test_instance_block`.
    public static final TypedKey<BlockEntityType> TEST_INSTANCE_BLOCK = create("test_instance_block");

    /// Key for `minecraft:trapped_chest`.
    public static final TypedKey<BlockEntityType> TRAPPED_CHEST = create("trapped_chest");

    /// Key for `minecraft:trial_spawner`.
    public static final TypedKey<BlockEntityType> TRIAL_SPAWNER = create("trial_spawner");

    /// Key for `minecraft:vault`.
    public static final TypedKey<BlockEntityType> VAULT = create("vault");

    private static final List<TypedKey<BlockEntityType>> VALUES = List.of(
        BANNER,
        BARREL,
        BEACON,
        BEEHIVE,
        BELL,
        BLAST_FURNACE,
        BREWING_STAND,
        BRUSHABLE_BLOCK,
        CALIBRATED_SCULK_SENSOR,
        CAMPFIRE,
        CHEST,
        CHISELED_BOOKSHELF,
        COMMAND_BLOCK,
        COMPARATOR,
        CONDUIT,
        COPPER_GOLEM_STATUE,
        CRAFTER,
        CREAKING_HEART,
        DAYLIGHT_DETECTOR,
        DECORATED_POT,
        DISPENSER,
        DROPPER,
        ENCHANTING_TABLE,
        END_GATEWAY,
        END_PORTAL,
        ENDER_CHEST,
        FURNACE,
        HANGING_SIGN,
        HOPPER,
        JIGSAW,
        JUKEBOX,
        LECTERN,
        MOB_SPAWNER,
        PISTON,
        POTENT_SULFUR,
        SCULK_CATALYST,
        SCULK_SENSOR,
        SCULK_SHRIEKER,
        SHELF,
        SHULKER_BOX,
        SIGN,
        SKULL,
        SMOKER,
        STRUCTURE_BLOCK,
        TEST_BLOCK,
        TEST_INSTANCE_BLOCK,
        TRAPPED_CHEST,
        TRIAL_SPAWNER,
        VAULT
    );

    private BlockEntityTypeKeys() {
        throw new UnsupportedOperationException("BlockEntityTypeKeys cannot be instantiated.");
    }

    private static TypedKey<BlockEntityType> create(@KeyPattern final String value) {
        return TypedKey.withRegistry(RegistryKey.BLOCK_ENTITY_TYPE, value);
    }

    /// Returns a stream containing all keys declared by this class.
    ///
    /// @return a stream of registry keys
    public static Stream<TypedKey<BlockEntityType>> values() {
        return VALUES.stream();
    }
}
