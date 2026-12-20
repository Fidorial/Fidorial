package fr.euphyllia.fidorial.server.registry.data;

import fr.fidorial.annotation.MinecraftData;
import it.unimi.dsi.fastutil.objects.Object2IntMap;
import it.unimi.dsi.fastutil.objects.Object2IntOpenHashMap;
import net.kyori.adventure.key.Key;

/// Network IDs for entries in the `minecraft:command_argument_type` registry.
///
/// Generated from Mojang's registry report; do not edit.
@MinecraftData
public interface ArgumentTypeIds {
    /// Returned by [#id(Key)] when the identifier is unknown.
    int UNKNOWN = -1;

    /// `minecraft:angle`
    int ANGLE_ARGUMENT_ID = 0;

    /// `minecraft:block_pos`
    int BLOCK_POS_ARGUMENT_ID = 1;

    /// `minecraft:block_predicate`
    int BLOCK_PREDICATE_ARGUMENT_ID = 2;

    /// `minecraft:block_state`
    int BLOCK_STATE_ARGUMENT_ID = 3;

    /// `minecraft:bool`
    int BOOL_ARGUMENT_ID = 4;

    /// `minecraft:column_pos`
    int COLUMN_POS_ARGUMENT_ID = 5;

    /// `minecraft:component`
    int COMPONENT_ARGUMENT_ID = 6;

    /// `minecraft:context_float_provider`
    int CONTEXT_FLOAT_PROVIDER_ARGUMENT_ID = 7;

    /// `minecraft:context_int_provider`
    int CONTEXT_INT_PROVIDER_ARGUMENT_ID = 8;

    /// `minecraft:dialog`
    int DIALOG_ARGUMENT_ID = 9;

    /// `minecraft:dimension`
    int DIMENSION_ARGUMENT_ID = 10;

    /// `minecraft:double`
    int DOUBLE_ARGUMENT_ID = 11;

    /// `minecraft:entity`
    int ENTITY_ARGUMENT_ID = 12;

    /// `minecraft:entity_anchor`
    int ENTITY_ANCHOR_ARGUMENT_ID = 13;

    /// `minecraft:feature`
    int FEATURE_ARGUMENT_ID = 14;

    /// `minecraft:float`
    int FLOAT_ARGUMENT_ID = 15;

    /// `minecraft:float_range`
    int FLOAT_RANGE_ARGUMENT_ID = 16;

    /// `minecraft:function`
    int FUNCTION_ARGUMENT_ID = 17;

    /// `minecraft:game_profile`
    int GAME_PROFILE_ARGUMENT_ID = 18;

    /// `minecraft:gamemode`
    int GAMEMODE_ARGUMENT_ID = 19;

    /// `minecraft:greedy_string`
    int GREEDY_STRING_ARGUMENT_ID = 20;

    /// `minecraft:heightmap`
    int HEIGHTMAP_ARGUMENT_ID = 21;

    /// `minecraft:hex_color`
    int HEX_COLOR_ARGUMENT_ID = 22;

    /// `minecraft:int_range`
    int INT_RANGE_ARGUMENT_ID = 23;

    /// `minecraft:integer`
    int INTEGER_ARGUMENT_ID = 24;

    /// `minecraft:item_predicate`
    int ITEM_PREDICATE_ARGUMENT_ID = 25;

    /// `minecraft:item_slot`
    int ITEM_SLOT_ARGUMENT_ID = 26;

    /// `minecraft:item_slots`
    int ITEM_SLOTS_ARGUMENT_ID = 27;

    /// `minecraft:item_stack`
    int ITEM_STACK_ARGUMENT_ID = 28;

    /// `minecraft:long`
    int LONG_ARGUMENT_ID = 29;

    /// `minecraft:loot_modifier`
    int LOOT_MODIFIER_ARGUMENT_ID = 30;

    /// `minecraft:loot_predicate`
    int LOOT_PREDICATE_ARGUMENT_ID = 31;

    /// `minecraft:loot_table`
    int LOOT_TABLE_ARGUMENT_ID = 32;

    /// `minecraft:message`
    int MESSAGE_ARGUMENT_ID = 33;

    /// `minecraft:nbt_compound_tag`
    int NBT_COMPOUND_TAG_ARGUMENT_ID = 34;

    /// `minecraft:nbt_path`
    int NBT_PATH_ARGUMENT_ID = 35;

    /// `minecraft:nbt_tag`
    int NBT_TAG_ARGUMENT_ID = 36;

    /// `minecraft:objective`
    int OBJECTIVE_ARGUMENT_ID = 37;

    /// `minecraft:objective_criteria`
    int OBJECTIVE_CRITERIA_ARGUMENT_ID = 38;

    /// `minecraft:operation`
    int OPERATION_ARGUMENT_ID = 39;

    /// `minecraft:particle`
    int PARTICLE_ARGUMENT_ID = 40;

    /// `minecraft:pattern`
    int PATTERN_ARGUMENT_ID = 41;

    /// `minecraft:quoted_string`
    int QUOTED_STRING_ARGUMENT_ID = 42;

    /// `minecraft:resource`
    int RESOURCE_ARGUMENT_ID = 43;

    /// `minecraft:resource_location`
    int RESOURCE_LOCATION_ARGUMENT_ID = 44;

    /// `minecraft:resource_or_tag`
    int RESOURCE_OR_TAG_ARGUMENT_ID = 45;

    /// `minecraft:resource_selector`
    int RESOURCE_SELECTOR_ARGUMENT_ID = 46;

    /// `minecraft:rotation`
    int ROTATION_ARGUMENT_ID = 47;

    /// `minecraft:score_holder`
    int SCORE_HOLDER_ARGUMENT_ID = 48;

    /// `minecraft:scoreboard_slot`
    int SCOREBOARD_SLOT_ARGUMENT_ID = 49;

    /// `minecraft:slot_source`
    int SLOT_SOURCE_ARGUMENT_ID = 50;

    /// `minecraft:style`
    int STYLE_ARGUMENT_ID = 51;

    /// `minecraft:swing_animation`
    int SWING_ANIMATION_ARGUMENT_ID = 52;

    /// `minecraft:swizzle`
    int SWIZZLE_ARGUMENT_ID = 53;

    /// `minecraft:team`
    int TEAM_ARGUMENT_ID = 54;

    /// `minecraft:team_color`
    int TEAM_COLOR_ARGUMENT_ID = 55;

    /// `minecraft:template_mirror`
    int TEMPLATE_MIRROR_ARGUMENT_ID = 56;

    /// `minecraft:template_rotation`
    int TEMPLATE_ROTATION_ARGUMENT_ID = 57;

    /// `minecraft:time`
    int TIME_ARGUMENT_ID = 58;

    /// `minecraft:uuid`
    int UUID_ARGUMENT_ID = 59;

    /// `minecraft:vec2`
    int VEC2_ARGUMENT_ID = 60;

    /// `minecraft:vec3`
    int VEC3_ARGUMENT_ID = 61;

    /// `minecraft:word`
    int WORD_ARGUMENT_ID = 62;

    /// Identifier to protocol ID lookup table.
    Object2IntMap<Key> BY_IDENTIFIER = new Object2IntOpenHashMap<>(
        new Key[] {
            Key.key("angle"),
            Key.key("block_pos"),
            Key.key("block_predicate"),
            Key.key("block_state"),
            Key.key("bool"),
            Key.key("column_pos"),
            Key.key("component"),
            Key.key("context_float_provider"),
            Key.key("context_int_provider"),
            Key.key("dialog"),
            Key.key("dimension"),
            Key.key("double"),
            Key.key("entity"),
            Key.key("entity_anchor"),
            Key.key("feature"),
            Key.key("float"),
            Key.key("float_range"),
            Key.key("function"),
            Key.key("game_profile"),
            Key.key("gamemode"),
            Key.key("greedy_string"),
            Key.key("heightmap"),
            Key.key("hex_color"),
            Key.key("int_range"),
            Key.key("integer"),
            Key.key("item_predicate"),
            Key.key("item_slot"),
            Key.key("item_slots"),
            Key.key("item_stack"),
            Key.key("long"),
            Key.key("loot_modifier"),
            Key.key("loot_predicate"),
            Key.key("loot_table"),
            Key.key("message"),
            Key.key("nbt_compound_tag"),
            Key.key("nbt_path"),
            Key.key("nbt_tag"),
            Key.key("objective"),
            Key.key("objective_criteria"),
            Key.key("operation"),
            Key.key("particle"),
            Key.key("pattern"),
            Key.key("quoted_string"),
            Key.key("resource"),
            Key.key("resource_location"),
            Key.key("resource_or_tag"),
            Key.key("resource_selector"),
            Key.key("rotation"),
            Key.key("score_holder"),
            Key.key("scoreboard_slot"),
            Key.key("slot_source"),
            Key.key("style"),
            Key.key("swing_animation"),
            Key.key("swizzle"),
            Key.key("team"),
            Key.key("team_color"),
            Key.key("template_mirror"),
            Key.key("template_rotation"),
            Key.key("time"),
            Key.key("uuid"),
            Key.key("vec2"),
            Key.key("vec3"),
            Key.key("word")
        },
        new int[] {
            ANGLE_ARGUMENT_ID,
            BLOCK_POS_ARGUMENT_ID,
            BLOCK_PREDICATE_ARGUMENT_ID,
            BLOCK_STATE_ARGUMENT_ID,
            BOOL_ARGUMENT_ID,
            COLUMN_POS_ARGUMENT_ID,
            COMPONENT_ARGUMENT_ID,
            CONTEXT_FLOAT_PROVIDER_ARGUMENT_ID,
            CONTEXT_INT_PROVIDER_ARGUMENT_ID,
            DIALOG_ARGUMENT_ID,
            DIMENSION_ARGUMENT_ID,
            DOUBLE_ARGUMENT_ID,
            ENTITY_ARGUMENT_ID,
            ENTITY_ANCHOR_ARGUMENT_ID,
            FEATURE_ARGUMENT_ID,
            FLOAT_ARGUMENT_ID,
            FLOAT_RANGE_ARGUMENT_ID,
            FUNCTION_ARGUMENT_ID,
            GAME_PROFILE_ARGUMENT_ID,
            GAMEMODE_ARGUMENT_ID,
            GREEDY_STRING_ARGUMENT_ID,
            HEIGHTMAP_ARGUMENT_ID,
            HEX_COLOR_ARGUMENT_ID,
            INT_RANGE_ARGUMENT_ID,
            INTEGER_ARGUMENT_ID,
            ITEM_PREDICATE_ARGUMENT_ID,
            ITEM_SLOT_ARGUMENT_ID,
            ITEM_SLOTS_ARGUMENT_ID,
            ITEM_STACK_ARGUMENT_ID,
            LONG_ARGUMENT_ID,
            LOOT_MODIFIER_ARGUMENT_ID,
            LOOT_PREDICATE_ARGUMENT_ID,
            LOOT_TABLE_ARGUMENT_ID,
            MESSAGE_ARGUMENT_ID,
            NBT_COMPOUND_TAG_ARGUMENT_ID,
            NBT_PATH_ARGUMENT_ID,
            NBT_TAG_ARGUMENT_ID,
            OBJECTIVE_ARGUMENT_ID,
            OBJECTIVE_CRITERIA_ARGUMENT_ID,
            OPERATION_ARGUMENT_ID,
            PARTICLE_ARGUMENT_ID,
            PATTERN_ARGUMENT_ID,
            QUOTED_STRING_ARGUMENT_ID,
            RESOURCE_ARGUMENT_ID,
            RESOURCE_LOCATION_ARGUMENT_ID,
            RESOURCE_OR_TAG_ARGUMENT_ID,
            RESOURCE_SELECTOR_ARGUMENT_ID,
            ROTATION_ARGUMENT_ID,
            SCORE_HOLDER_ARGUMENT_ID,
            SCOREBOARD_SLOT_ARGUMENT_ID,
            SLOT_SOURCE_ARGUMENT_ID,
            STYLE_ARGUMENT_ID,
            SWING_ANIMATION_ARGUMENT_ID,
            SWIZZLE_ARGUMENT_ID,
            TEAM_ARGUMENT_ID,
            TEAM_COLOR_ARGUMENT_ID,
            TEMPLATE_MIRROR_ARGUMENT_ID,
            TEMPLATE_ROTATION_ARGUMENT_ID,
            TIME_ARGUMENT_ID,
            UUID_ARGUMENT_ID,
            VEC2_ARGUMENT_ID,
            VEC3_ARGUMENT_ID,
            WORD_ARGUMENT_ID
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
