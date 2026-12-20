package fr.euphyllia.fidorial.server.registry.data;

import fr.fidorial.annotation.MinecraftData;
import it.unimi.dsi.fastutil.objects.Object2IntMap;
import it.unimi.dsi.fastutil.objects.Object2IntOpenHashMap;
import net.kyori.adventure.key.Key;

/// Network IDs for entries in the `minecraft:entity_type` registry.
///
/// Generated from Mojang's registry report; do not edit.
@MinecraftData
public interface EntityTypeIds {
    /// Returned by [#id(Key)] when the identifier is unknown.
    int UNKNOWN = -1;

    /// `minecraft:acacia_boat`
    int ACACIA_BOAT_ENTITY_ID = 0;

    /// `minecraft:acacia_chest_boat`
    int ACACIA_CHEST_BOAT_ENTITY_ID = 1;

    /// `minecraft:allay`
    int ALLAY_ENTITY_ID = 2;

    /// `minecraft:area_effect_cloud`
    int AREA_EFFECT_CLOUD_ENTITY_ID = 3;

    /// `minecraft:armadillo`
    int ARMADILLO_ENTITY_ID = 4;

    /// `minecraft:armor_stand`
    int ARMOR_STAND_ENTITY_ID = 5;

    /// `minecraft:arrow`
    int ARROW_ENTITY_ID = 6;

    /// `minecraft:axolotl`
    int AXOLOTL_ENTITY_ID = 7;

    /// `minecraft:bamboo_chest_raft`
    int BAMBOO_CHEST_RAFT_ENTITY_ID = 8;

    /// `minecraft:bamboo_raft`
    int BAMBOO_RAFT_ENTITY_ID = 9;

    /// `minecraft:bat`
    int BAT_ENTITY_ID = 10;

    /// `minecraft:bee`
    int BEE_ENTITY_ID = 11;

    /// `minecraft:birch_boat`
    int BIRCH_BOAT_ENTITY_ID = 12;

    /// `minecraft:birch_chest_boat`
    int BIRCH_CHEST_BOAT_ENTITY_ID = 13;

    /// `minecraft:blaze`
    int BLAZE_ENTITY_ID = 14;

    /// `minecraft:block_display`
    int BLOCK_DISPLAY_ENTITY_ID = 15;

    /// `minecraft:bogged`
    int BOGGED_ENTITY_ID = 16;

    /// `minecraft:breeze`
    int BREEZE_ENTITY_ID = 17;

    /// `minecraft:breeze_wind_charge`
    int BREEZE_WIND_CHARGE_ENTITY_ID = 18;

    /// `minecraft:camel`
    int CAMEL_ENTITY_ID = 19;

    /// `minecraft:camel_husk`
    int CAMEL_HUSK_ENTITY_ID = 20;

    /// `minecraft:cat`
    int CAT_ENTITY_ID = 21;

    /// `minecraft:cave_spider`
    int CAVE_SPIDER_ENTITY_ID = 22;

    /// `minecraft:cherry_boat`
    int CHERRY_BOAT_ENTITY_ID = 23;

    /// `minecraft:cherry_chest_boat`
    int CHERRY_CHEST_BOAT_ENTITY_ID = 24;

    /// `minecraft:chest_minecart`
    int CHEST_MINECART_ENTITY_ID = 25;

    /// `minecraft:chicken`
    int CHICKEN_ENTITY_ID = 26;

    /// `minecraft:cod`
    int COD_ENTITY_ID = 27;

    /// `minecraft:command_block_minecart`
    int COMMAND_BLOCK_MINECART_ENTITY_ID = 29;

    /// `minecraft:copper_golem`
    int COPPER_GOLEM_ENTITY_ID = 28;

    /// `minecraft:cow`
    int COW_ENTITY_ID = 30;

    /// `minecraft:creaking`
    int CREAKING_ENTITY_ID = 31;

    /// `minecraft:creeper`
    int CREEPER_ENTITY_ID = 32;

    /// `minecraft:cushion`
    int CUSHION_ENTITY_ID = 33;

    /// `minecraft:dark_oak_boat`
    int DARK_OAK_BOAT_ENTITY_ID = 34;

    /// `minecraft:dark_oak_chest_boat`
    int DARK_OAK_CHEST_BOAT_ENTITY_ID = 35;

    /// `minecraft:dolphin`
    int DOLPHIN_ENTITY_ID = 36;

    /// `minecraft:donkey`
    int DONKEY_ENTITY_ID = 37;

    /// `minecraft:dragon_fireball`
    int DRAGON_FIREBALL_ENTITY_ID = 38;

    /// `minecraft:drowned`
    int DROWNED_ENTITY_ID = 39;

    /// `minecraft:egg`
    int EGG_ENTITY_ID = 40;

    /// `minecraft:elder_guardian`
    int ELDER_GUARDIAN_ENTITY_ID = 41;

    /// `minecraft:end_crystal`
    int END_CRYSTAL_ENTITY_ID = 46;

    /// `minecraft:ender_dragon`
    int ENDER_DRAGON_ENTITY_ID = 44;

    /// `minecraft:ender_pearl`
    int ENDER_PEARL_ENTITY_ID = 45;

    /// `minecraft:enderman`
    int ENDERMAN_ENTITY_ID = 42;

    /// `minecraft:endermite`
    int ENDERMITE_ENTITY_ID = 43;

    /// `minecraft:evoker`
    int EVOKER_ENTITY_ID = 47;

    /// `minecraft:evoker_fangs`
    int EVOKER_FANGS_ENTITY_ID = 48;

    /// `minecraft:experience_bottle`
    int EXPERIENCE_BOTTLE_ENTITY_ID = 49;

    /// `minecraft:experience_orb`
    int EXPERIENCE_ORB_ENTITY_ID = 50;

    /// `minecraft:eye_of_ender`
    int EYE_OF_ENDER_ENTITY_ID = 51;

    /// `minecraft:falling_block`
    int FALLING_BLOCK_ENTITY_ID = 52;

    /// `minecraft:fireball`
    int FIREBALL_ENTITY_ID = 53;

    /// `minecraft:firework_rocket`
    int FIREWORK_ROCKET_ENTITY_ID = 54;

    /// `minecraft:fishing_bobber`
    int FISHING_BOBBER_ENTITY_ID = 162;

    /// `minecraft:fox`
    int FOX_ENTITY_ID = 55;

    /// `minecraft:frog`
    int FROG_ENTITY_ID = 56;

    /// `minecraft:frostbite`
    int FROSTBITE_ENTITY_ID = 57;

    /// `minecraft:furnace_minecart`
    int FURNACE_MINECART_ENTITY_ID = 58;

    /// `minecraft:ghast`
    int GHAST_ENTITY_ID = 59;

    /// `minecraft:giant`
    int GIANT_ENTITY_ID = 61;

    /// `minecraft:glow_item_frame`
    int GLOW_ITEM_FRAME_ENTITY_ID = 62;

    /// `minecraft:glow_squid`
    int GLOW_SQUID_ENTITY_ID = 63;

    /// `minecraft:goat`
    int GOAT_ENTITY_ID = 64;

    /// `minecraft:guardian`
    int GUARDIAN_ENTITY_ID = 65;

    /// `minecraft:happy_ghast`
    int HAPPY_GHAST_ENTITY_ID = 60;

    /// `minecraft:hoglin`
    int HOGLIN_ENTITY_ID = 66;

    /// `minecraft:hopper_minecart`
    int HOPPER_MINECART_ENTITY_ID = 67;

    /// `minecraft:horse`
    int HORSE_ENTITY_ID = 68;

    /// `minecraft:husk`
    int HUSK_ENTITY_ID = 69;

    /// `minecraft:ice_ball`
    int ICE_BALL_ENTITY_ID = 70;

    /// `minecraft:illusioner`
    int ILLUSIONER_ENTITY_ID = 71;

    /// `minecraft:interaction`
    int INTERACTION_ENTITY_ID = 72;

    /// `minecraft:iron_golem`
    int IRON_GOLEM_ENTITY_ID = 73;

    /// `minecraft:item`
    int ITEM_ENTITY_ID = 74;

    /// `minecraft:item_display`
    int ITEM_DISPLAY_ENTITY_ID = 75;

    /// `minecraft:item_frame`
    int ITEM_FRAME_ENTITY_ID = 76;

    /// `minecraft:jungle_boat`
    int JUNGLE_BOAT_ENTITY_ID = 77;

    /// `minecraft:jungle_chest_boat`
    int JUNGLE_CHEST_BOAT_ENTITY_ID = 78;

    /// `minecraft:leash_knot`
    int LEASH_KNOT_ENTITY_ID = 79;

    /// `minecraft:lightning_bolt`
    int LIGHTNING_BOLT_ENTITY_ID = 80;

    /// `minecraft:lingering_potion`
    int LINGERING_POTION_ENTITY_ID = 111;

    /// `minecraft:llama`
    int LLAMA_ENTITY_ID = 81;

    /// `minecraft:llama_spit`
    int LLAMA_SPIT_ENTITY_ID = 82;

    /// `minecraft:magma_cube`
    int MAGMA_CUBE_ENTITY_ID = 83;

    /// `minecraft:mangrove_boat`
    int MANGROVE_BOAT_ENTITY_ID = 84;

    /// `minecraft:mangrove_chest_boat`
    int MANGROVE_CHEST_BOAT_ENTITY_ID = 85;

    /// `minecraft:mannequin`
    int MANNEQUIN_ENTITY_ID = 86;

    /// `minecraft:marker`
    int MARKER_ENTITY_ID = 87;

    /// `minecraft:minecart`
    int MINECART_ENTITY_ID = 88;

    /// `minecraft:mooshroom`
    int MOOSHROOM_ENTITY_ID = 89;

    /// `minecraft:mule`
    int MULE_ENTITY_ID = 90;

    /// `minecraft:nautilus`
    int NAUTILUS_ENTITY_ID = 91;

    /// `minecraft:oak_boat`
    int OAK_BOAT_ENTITY_ID = 92;

    /// `minecraft:oak_chest_boat`
    int OAK_CHEST_BOAT_ENTITY_ID = 93;

    /// `minecraft:ocelot`
    int OCELOT_ENTITY_ID = 94;

    /// `minecraft:ominous_item_spawner`
    int OMINOUS_ITEM_SPAWNER_ENTITY_ID = 95;

    /// `minecraft:painting`
    int PAINTING_ENTITY_ID = 96;

    /// `minecraft:pale_oak_boat`
    int PALE_OAK_BOAT_ENTITY_ID = 97;

    /// `minecraft:pale_oak_chest_boat`
    int PALE_OAK_CHEST_BOAT_ENTITY_ID = 98;

    /// `minecraft:panda`
    int PANDA_ENTITY_ID = 99;

    /// `minecraft:parched`
    int PARCHED_ENTITY_ID = 100;

    /// `minecraft:parrot`
    int PARROT_ENTITY_ID = 101;

    /// `minecraft:phantom`
    int PHANTOM_ENTITY_ID = 102;

    /// `minecraft:pig`
    int PIG_ENTITY_ID = 103;

    /// `minecraft:piglin`
    int PIGLIN_ENTITY_ID = 104;

    /// `minecraft:piglin_brute`
    int PIGLIN_BRUTE_ENTITY_ID = 105;

    /// `minecraft:pillager`
    int PILLAGER_ENTITY_ID = 106;

    /// `minecraft:player`
    int PLAYER_ENTITY_ID = 161;

    /// `minecraft:polar_bear`
    int POLAR_BEAR_ENTITY_ID = 107;

    /// `minecraft:poplar_boat`
    int POPLAR_BOAT_ENTITY_ID = 108;

    /// `minecraft:poplar_chest_boat`
    int POPLAR_CHEST_BOAT_ENTITY_ID = 109;

    /// `minecraft:pufferfish`
    int PUFFERFISH_ENTITY_ID = 112;

    /// `minecraft:rabbit`
    int RABBIT_ENTITY_ID = 113;

    /// `minecraft:ravager`
    int RAVAGER_ENTITY_ID = 114;

    /// `minecraft:salmon`
    int SALMON_ENTITY_ID = 115;

    /// `minecraft:sheep`
    int SHEEP_ENTITY_ID = 116;

    /// `minecraft:shulker`
    int SHULKER_ENTITY_ID = 117;

    /// `minecraft:shulker_bullet`
    int SHULKER_BULLET_ENTITY_ID = 118;

    /// `minecraft:silverfish`
    int SILVERFISH_ENTITY_ID = 119;

    /// `minecraft:skeleton`
    int SKELETON_ENTITY_ID = 120;

    /// `minecraft:skeleton_horse`
    int SKELETON_HORSE_ENTITY_ID = 121;

    /// `minecraft:slime`
    int SLIME_ENTITY_ID = 122;

    /// `minecraft:small_fireball`
    int SMALL_FIREBALL_ENTITY_ID = 123;

    /// `minecraft:sniffer`
    int SNIFFER_ENTITY_ID = 124;

    /// `minecraft:snow_golem`
    int SNOW_GOLEM_ENTITY_ID = 126;

    /// `minecraft:snowball`
    int SNOWBALL_ENTITY_ID = 125;

    /// `minecraft:spawner_minecart`
    int SPAWNER_MINECART_ENTITY_ID = 127;

    /// `minecraft:spectral_arrow`
    int SPECTRAL_ARROW_ENTITY_ID = 128;

    /// `minecraft:spider`
    int SPIDER_ENTITY_ID = 129;

    /// `minecraft:splash_potion`
    int SPLASH_POTION_ENTITY_ID = 110;

    /// `minecraft:spruce_boat`
    int SPRUCE_BOAT_ENTITY_ID = 130;

    /// `minecraft:spruce_chest_boat`
    int SPRUCE_CHEST_BOAT_ENTITY_ID = 131;

    /// `minecraft:squid`
    int SQUID_ENTITY_ID = 132;

    /// `minecraft:stray`
    int STRAY_ENTITY_ID = 133;

    /// `minecraft:strider`
    int STRIDER_ENTITY_ID = 134;

    /// `minecraft:sulfur_cube`
    int SULFUR_CUBE_ENTITY_ID = 135;

    /// `minecraft:tadpole`
    int TADPOLE_ENTITY_ID = 136;

    /// `minecraft:text_display`
    int TEXT_DISPLAY_ENTITY_ID = 137;

    /// `minecraft:tnt`
    int TNT_ENTITY_ID = 138;

    /// `minecraft:tnt_minecart`
    int TNT_MINECART_ENTITY_ID = 139;

    /// `minecraft:trader_llama`
    int TRADER_LLAMA_ENTITY_ID = 140;

    /// `minecraft:trident`
    int TRIDENT_ENTITY_ID = 141;

    /// `minecraft:tropical_fish`
    int TROPICAL_FISH_ENTITY_ID = 142;

    /// `minecraft:turtle`
    int TURTLE_ENTITY_ID = 143;

    /// `minecraft:vex`
    int VEX_ENTITY_ID = 144;

    /// `minecraft:villager`
    int VILLAGER_ENTITY_ID = 145;

    /// `minecraft:vindicator`
    int VINDICATOR_ENTITY_ID = 146;

    /// `minecraft:wandering_trader`
    int WANDERING_TRADER_ENTITY_ID = 147;

    /// `minecraft:warden`
    int WARDEN_ENTITY_ID = 148;

    /// `minecraft:wind_charge`
    int WIND_CHARGE_ENTITY_ID = 149;

    /// `minecraft:witch`
    int WITCH_ENTITY_ID = 150;

    /// `minecraft:wither`
    int WITHER_ENTITY_ID = 151;

    /// `minecraft:wither_skeleton`
    int WITHER_SKELETON_ENTITY_ID = 152;

    /// `minecraft:wither_skull`
    int WITHER_SKULL_ENTITY_ID = 153;

    /// `minecraft:wolf`
    int WOLF_ENTITY_ID = 154;

    /// `minecraft:zoglin`
    int ZOGLIN_ENTITY_ID = 155;

    /// `minecraft:zombie`
    int ZOMBIE_ENTITY_ID = 156;

    /// `minecraft:zombie_horse`
    int ZOMBIE_HORSE_ENTITY_ID = 157;

    /// `minecraft:zombie_nautilus`
    int ZOMBIE_NAUTILUS_ENTITY_ID = 158;

    /// `minecraft:zombie_villager`
    int ZOMBIE_VILLAGER_ENTITY_ID = 159;

    /// `minecraft:zombified_piglin`
    int ZOMBIFIED_PIGLIN_ENTITY_ID = 160;

    /// Identifier to protocol ID lookup table.
    Object2IntMap<Key> BY_IDENTIFIER = new Object2IntOpenHashMap<>(
        new Key[] {
            Key.key("acacia_boat"),
            Key.key("acacia_chest_boat"),
            Key.key("allay"),
            Key.key("area_effect_cloud"),
            Key.key("armadillo"),
            Key.key("armor_stand"),
            Key.key("arrow"),
            Key.key("axolotl"),
            Key.key("bamboo_chest_raft"),
            Key.key("bamboo_raft"),
            Key.key("bat"),
            Key.key("bee"),
            Key.key("birch_boat"),
            Key.key("birch_chest_boat"),
            Key.key("blaze"),
            Key.key("block_display"),
            Key.key("bogged"),
            Key.key("breeze"),
            Key.key("breeze_wind_charge"),
            Key.key("camel"),
            Key.key("camel_husk"),
            Key.key("cat"),
            Key.key("cave_spider"),
            Key.key("cherry_boat"),
            Key.key("cherry_chest_boat"),
            Key.key("chest_minecart"),
            Key.key("chicken"),
            Key.key("cod"),
            Key.key("command_block_minecart"),
            Key.key("copper_golem"),
            Key.key("cow"),
            Key.key("creaking"),
            Key.key("creeper"),
            Key.key("cushion"),
            Key.key("dark_oak_boat"),
            Key.key("dark_oak_chest_boat"),
            Key.key("dolphin"),
            Key.key("donkey"),
            Key.key("dragon_fireball"),
            Key.key("drowned"),
            Key.key("egg"),
            Key.key("elder_guardian"),
            Key.key("end_crystal"),
            Key.key("ender_dragon"),
            Key.key("ender_pearl"),
            Key.key("enderman"),
            Key.key("endermite"),
            Key.key("evoker"),
            Key.key("evoker_fangs"),
            Key.key("experience_bottle"),
            Key.key("experience_orb"),
            Key.key("eye_of_ender"),
            Key.key("falling_block"),
            Key.key("fireball"),
            Key.key("firework_rocket"),
            Key.key("fishing_bobber"),
            Key.key("fox"),
            Key.key("frog"),
            Key.key("frostbite"),
            Key.key("furnace_minecart"),
            Key.key("ghast"),
            Key.key("giant"),
            Key.key("glow_item_frame"),
            Key.key("glow_squid"),
            Key.key("goat"),
            Key.key("guardian"),
            Key.key("happy_ghast"),
            Key.key("hoglin"),
            Key.key("hopper_minecart"),
            Key.key("horse"),
            Key.key("husk"),
            Key.key("ice_ball"),
            Key.key("illusioner"),
            Key.key("interaction"),
            Key.key("iron_golem"),
            Key.key("item"),
            Key.key("item_display"),
            Key.key("item_frame"),
            Key.key("jungle_boat"),
            Key.key("jungle_chest_boat"),
            Key.key("leash_knot"),
            Key.key("lightning_bolt"),
            Key.key("lingering_potion"),
            Key.key("llama"),
            Key.key("llama_spit"),
            Key.key("magma_cube"),
            Key.key("mangrove_boat"),
            Key.key("mangrove_chest_boat"),
            Key.key("mannequin"),
            Key.key("marker"),
            Key.key("minecart"),
            Key.key("mooshroom"),
            Key.key("mule"),
            Key.key("nautilus"),
            Key.key("oak_boat"),
            Key.key("oak_chest_boat"),
            Key.key("ocelot"),
            Key.key("ominous_item_spawner"),
            Key.key("painting"),
            Key.key("pale_oak_boat"),
            Key.key("pale_oak_chest_boat"),
            Key.key("panda"),
            Key.key("parched"),
            Key.key("parrot"),
            Key.key("phantom"),
            Key.key("pig"),
            Key.key("piglin"),
            Key.key("piglin_brute"),
            Key.key("pillager"),
            Key.key("player"),
            Key.key("polar_bear"),
            Key.key("poplar_boat"),
            Key.key("poplar_chest_boat"),
            Key.key("pufferfish"),
            Key.key("rabbit"),
            Key.key("ravager"),
            Key.key("salmon"),
            Key.key("sheep"),
            Key.key("shulker"),
            Key.key("shulker_bullet"),
            Key.key("silverfish"),
            Key.key("skeleton"),
            Key.key("skeleton_horse"),
            Key.key("slime"),
            Key.key("small_fireball"),
            Key.key("sniffer"),
            Key.key("snow_golem"),
            Key.key("snowball"),
            Key.key("spawner_minecart"),
            Key.key("spectral_arrow"),
            Key.key("spider"),
            Key.key("splash_potion"),
            Key.key("spruce_boat"),
            Key.key("spruce_chest_boat"),
            Key.key("squid"),
            Key.key("stray"),
            Key.key("strider"),
            Key.key("sulfur_cube"),
            Key.key("tadpole"),
            Key.key("text_display"),
            Key.key("tnt"),
            Key.key("tnt_minecart"),
            Key.key("trader_llama"),
            Key.key("trident"),
            Key.key("tropical_fish"),
            Key.key("turtle"),
            Key.key("vex"),
            Key.key("villager"),
            Key.key("vindicator"),
            Key.key("wandering_trader"),
            Key.key("warden"),
            Key.key("wind_charge"),
            Key.key("witch"),
            Key.key("wither"),
            Key.key("wither_skeleton"),
            Key.key("wither_skull"),
            Key.key("wolf"),
            Key.key("zoglin"),
            Key.key("zombie"),
            Key.key("zombie_horse"),
            Key.key("zombie_nautilus"),
            Key.key("zombie_villager"),
            Key.key("zombified_piglin")
        },
        new int[] {
            ACACIA_BOAT_ENTITY_ID,
            ACACIA_CHEST_BOAT_ENTITY_ID,
            ALLAY_ENTITY_ID,
            AREA_EFFECT_CLOUD_ENTITY_ID,
            ARMADILLO_ENTITY_ID,
            ARMOR_STAND_ENTITY_ID,
            ARROW_ENTITY_ID,
            AXOLOTL_ENTITY_ID,
            BAMBOO_CHEST_RAFT_ENTITY_ID,
            BAMBOO_RAFT_ENTITY_ID,
            BAT_ENTITY_ID,
            BEE_ENTITY_ID,
            BIRCH_BOAT_ENTITY_ID,
            BIRCH_CHEST_BOAT_ENTITY_ID,
            BLAZE_ENTITY_ID,
            BLOCK_DISPLAY_ENTITY_ID,
            BOGGED_ENTITY_ID,
            BREEZE_ENTITY_ID,
            BREEZE_WIND_CHARGE_ENTITY_ID,
            CAMEL_ENTITY_ID,
            CAMEL_HUSK_ENTITY_ID,
            CAT_ENTITY_ID,
            CAVE_SPIDER_ENTITY_ID,
            CHERRY_BOAT_ENTITY_ID,
            CHERRY_CHEST_BOAT_ENTITY_ID,
            CHEST_MINECART_ENTITY_ID,
            CHICKEN_ENTITY_ID,
            COD_ENTITY_ID,
            COMMAND_BLOCK_MINECART_ENTITY_ID,
            COPPER_GOLEM_ENTITY_ID,
            COW_ENTITY_ID,
            CREAKING_ENTITY_ID,
            CREEPER_ENTITY_ID,
            CUSHION_ENTITY_ID,
            DARK_OAK_BOAT_ENTITY_ID,
            DARK_OAK_CHEST_BOAT_ENTITY_ID,
            DOLPHIN_ENTITY_ID,
            DONKEY_ENTITY_ID,
            DRAGON_FIREBALL_ENTITY_ID,
            DROWNED_ENTITY_ID,
            EGG_ENTITY_ID,
            ELDER_GUARDIAN_ENTITY_ID,
            END_CRYSTAL_ENTITY_ID,
            ENDER_DRAGON_ENTITY_ID,
            ENDER_PEARL_ENTITY_ID,
            ENDERMAN_ENTITY_ID,
            ENDERMITE_ENTITY_ID,
            EVOKER_ENTITY_ID,
            EVOKER_FANGS_ENTITY_ID,
            EXPERIENCE_BOTTLE_ENTITY_ID,
            EXPERIENCE_ORB_ENTITY_ID,
            EYE_OF_ENDER_ENTITY_ID,
            FALLING_BLOCK_ENTITY_ID,
            FIREBALL_ENTITY_ID,
            FIREWORK_ROCKET_ENTITY_ID,
            FISHING_BOBBER_ENTITY_ID,
            FOX_ENTITY_ID,
            FROG_ENTITY_ID,
            FROSTBITE_ENTITY_ID,
            FURNACE_MINECART_ENTITY_ID,
            GHAST_ENTITY_ID,
            GIANT_ENTITY_ID,
            GLOW_ITEM_FRAME_ENTITY_ID,
            GLOW_SQUID_ENTITY_ID,
            GOAT_ENTITY_ID,
            GUARDIAN_ENTITY_ID,
            HAPPY_GHAST_ENTITY_ID,
            HOGLIN_ENTITY_ID,
            HOPPER_MINECART_ENTITY_ID,
            HORSE_ENTITY_ID,
            HUSK_ENTITY_ID,
            ICE_BALL_ENTITY_ID,
            ILLUSIONER_ENTITY_ID,
            INTERACTION_ENTITY_ID,
            IRON_GOLEM_ENTITY_ID,
            ITEM_ENTITY_ID,
            ITEM_DISPLAY_ENTITY_ID,
            ITEM_FRAME_ENTITY_ID,
            JUNGLE_BOAT_ENTITY_ID,
            JUNGLE_CHEST_BOAT_ENTITY_ID,
            LEASH_KNOT_ENTITY_ID,
            LIGHTNING_BOLT_ENTITY_ID,
            LINGERING_POTION_ENTITY_ID,
            LLAMA_ENTITY_ID,
            LLAMA_SPIT_ENTITY_ID,
            MAGMA_CUBE_ENTITY_ID,
            MANGROVE_BOAT_ENTITY_ID,
            MANGROVE_CHEST_BOAT_ENTITY_ID,
            MANNEQUIN_ENTITY_ID,
            MARKER_ENTITY_ID,
            MINECART_ENTITY_ID,
            MOOSHROOM_ENTITY_ID,
            MULE_ENTITY_ID,
            NAUTILUS_ENTITY_ID,
            OAK_BOAT_ENTITY_ID,
            OAK_CHEST_BOAT_ENTITY_ID,
            OCELOT_ENTITY_ID,
            OMINOUS_ITEM_SPAWNER_ENTITY_ID,
            PAINTING_ENTITY_ID,
            PALE_OAK_BOAT_ENTITY_ID,
            PALE_OAK_CHEST_BOAT_ENTITY_ID,
            PANDA_ENTITY_ID,
            PARCHED_ENTITY_ID,
            PARROT_ENTITY_ID,
            PHANTOM_ENTITY_ID,
            PIG_ENTITY_ID,
            PIGLIN_ENTITY_ID,
            PIGLIN_BRUTE_ENTITY_ID,
            PILLAGER_ENTITY_ID,
            PLAYER_ENTITY_ID,
            POLAR_BEAR_ENTITY_ID,
            POPLAR_BOAT_ENTITY_ID,
            POPLAR_CHEST_BOAT_ENTITY_ID,
            PUFFERFISH_ENTITY_ID,
            RABBIT_ENTITY_ID,
            RAVAGER_ENTITY_ID,
            SALMON_ENTITY_ID,
            SHEEP_ENTITY_ID,
            SHULKER_ENTITY_ID,
            SHULKER_BULLET_ENTITY_ID,
            SILVERFISH_ENTITY_ID,
            SKELETON_ENTITY_ID,
            SKELETON_HORSE_ENTITY_ID,
            SLIME_ENTITY_ID,
            SMALL_FIREBALL_ENTITY_ID,
            SNIFFER_ENTITY_ID,
            SNOW_GOLEM_ENTITY_ID,
            SNOWBALL_ENTITY_ID,
            SPAWNER_MINECART_ENTITY_ID,
            SPECTRAL_ARROW_ENTITY_ID,
            SPIDER_ENTITY_ID,
            SPLASH_POTION_ENTITY_ID,
            SPRUCE_BOAT_ENTITY_ID,
            SPRUCE_CHEST_BOAT_ENTITY_ID,
            SQUID_ENTITY_ID,
            STRAY_ENTITY_ID,
            STRIDER_ENTITY_ID,
            SULFUR_CUBE_ENTITY_ID,
            TADPOLE_ENTITY_ID,
            TEXT_DISPLAY_ENTITY_ID,
            TNT_ENTITY_ID,
            TNT_MINECART_ENTITY_ID,
            TRADER_LLAMA_ENTITY_ID,
            TRIDENT_ENTITY_ID,
            TROPICAL_FISH_ENTITY_ID,
            TURTLE_ENTITY_ID,
            VEX_ENTITY_ID,
            VILLAGER_ENTITY_ID,
            VINDICATOR_ENTITY_ID,
            WANDERING_TRADER_ENTITY_ID,
            WARDEN_ENTITY_ID,
            WIND_CHARGE_ENTITY_ID,
            WITCH_ENTITY_ID,
            WITHER_ENTITY_ID,
            WITHER_SKELETON_ENTITY_ID,
            WITHER_SKULL_ENTITY_ID,
            WOLF_ENTITY_ID,
            ZOGLIN_ENTITY_ID,
            ZOMBIE_ENTITY_ID,
            ZOMBIE_HORSE_ENTITY_ID,
            ZOMBIE_NAUTILUS_ENTITY_ID,
            ZOMBIE_VILLAGER_ENTITY_ID,
            ZOMBIFIED_PIGLIN_ENTITY_ID
        }
    );

    /// Resolves the protocol ID for a namespaced identifier.
    ///
    /// @param identifier namespaced identifier, e.g. `Key.key("minecraft", "chest")`
    /// @return the protocol ID, or [#UNKNOWN] when the identifier is unknown
    static int id(final Key identifier) {
        return BY_IDENTIFIER.getOrDefault(identifier, UNKNOWN);
    }
}
