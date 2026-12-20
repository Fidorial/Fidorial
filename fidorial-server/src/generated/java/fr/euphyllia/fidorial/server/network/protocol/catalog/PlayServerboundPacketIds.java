package fr.euphyllia.fidorial.server.network.protocol.catalog;

import fr.fidorial.annotation.MinecraftData;
import it.unimi.dsi.fastutil.objects.Object2IntMap;
import it.unimi.dsi.fastutil.objects.Object2IntOpenHashMap;
import net.kyori.adventure.key.Key;

/// Network IDs for the `play/serverbound` state/direction.
///
/// Generated from Mojang's packets report; do not edit.
@MinecraftData
public interface PlayServerboundPacketIds {
    /// Returned by [#id(Key)] when the identifier is unknown.
    int UNKNOWN = -1;

    /// `minecraft:accept_teleportation`
    int ACCEPT_TELEPORTATION_ID = 0;

    /// `minecraft:attack`
    int ATTACK_ID = 1;

    /// `minecraft:block_entity_tag_query`
    int BLOCK_ENTITY_TAG_QUERY_ID = 2;

    /// `minecraft:bundle_item_selected`
    int BUNDLE_ITEM_SELECTED_ID = 3;

    /// `minecraft:change_difficulty`
    int CHANGE_DIFFICULTY_ID = 4;

    /// `minecraft:change_game_mode`
    int CHANGE_GAME_MODE_ID = 5;

    /// `minecraft:chat`
    int CHAT_ID = 9;

    /// `minecraft:chat_ack`
    int CHAT_ACK_ID = 6;

    /// `minecraft:chat_command`
    int CHAT_COMMAND_ID = 7;

    /// `minecraft:chat_command_signed`
    int CHAT_COMMAND_SIGNED_ID = 8;

    /// `minecraft:chat_session_update`
    int CHAT_SESSION_UPDATE_ID = 10;

    /// `minecraft:chunk_batch_received`
    int CHUNK_BATCH_RECEIVED_ID = 11;

    /// `minecraft:client_command`
    int CLIENT_COMMAND_ID = 12;

    /// `minecraft:client_information`
    int CLIENT_INFORMATION_ID = 14;

    /// `minecraft:client_tick_end`
    int CLIENT_TICK_END_ID = 13;

    /// `minecraft:command_suggestion`
    int COMMAND_SUGGESTION_ID = 15;

    /// `minecraft:configuration_acknowledged`
    int CONFIGURATION_ACKNOWLEDGED_ID = 16;

    /// `minecraft:container_button_click`
    int CONTAINER_BUTTON_CLICK_ID = 17;

    /// `minecraft:container_click`
    int CONTAINER_CLICK_ID = 18;

    /// `minecraft:container_close`
    int CONTAINER_CLOSE_ID = 19;

    /// `minecraft:container_slot_state_changed`
    int CONTAINER_SLOT_STATE_CHANGED_ID = 20;

    /// `minecraft:cookie_response`
    int COOKIE_RESPONSE_ID = 21;

    /// `minecraft:custom_click_action`
    int CUSTOM_CLICK_ACTION_ID = 68;

    /// `minecraft:custom_payload`
    int CUSTOM_PAYLOAD_ID = 22;

    /// `minecraft:debug_subscription_request`
    int DEBUG_SUBSCRIPTION_REQUEST_ID = 23;

    /// `minecraft:edit_book`
    int EDIT_BOOK_ID = 24;

    /// `minecraft:entity_tag_query`
    int ENTITY_TAG_QUERY_ID = 25;

    /// `minecraft:interact`
    int INTERACT_ID = 26;

    /// `minecraft:jigsaw_generate`
    int JIGSAW_GENERATE_ID = 27;

    /// `minecraft:keep_alive`
    int KEEP_ALIVE_ID = 28;

    /// `minecraft:lock_difficulty`
    int LOCK_DIFFICULTY_ID = 29;

    /// `minecraft:move_player_pos`
    int MOVE_PLAYER_POS_ID = 30;

    /// `minecraft:move_player_pos_rot`
    int MOVE_PLAYER_POS_ROT_ID = 31;

    /// `minecraft:move_player_rot`
    int MOVE_PLAYER_ROT_ID = 32;

    /// `minecraft:move_player_status_only`
    int MOVE_PLAYER_STATUS_ONLY_ID = 33;

    /// `minecraft:move_vehicle`
    int MOVE_VEHICLE_ID = 34;

    /// `minecraft:paddle_boat`
    int PADDLE_BOAT_ID = 35;

    /// `minecraft:pick_item_from_block`
    int PICK_ITEM_FROM_BLOCK_ID = 36;

    /// `minecraft:pick_item_from_entity`
    int PICK_ITEM_FROM_ENTITY_ID = 37;

    /// `minecraft:ping_request`
    int PING_REQUEST_ID = 38;

    /// `minecraft:place_recipe`
    int PLACE_RECIPE_ID = 39;

    /// `minecraft:player_abilities`
    int PLAYER_ABILITIES_ID = 40;

    /// `minecraft:player_action`
    int PLAYER_ACTION_ID = 41;

    /// `minecraft:player_command`
    int PLAYER_COMMAND_ID = 42;

    /// `minecraft:player_input`
    int PLAYER_INPUT_ID = 43;

    /// `minecraft:player_loaded`
    int PLAYER_LOADED_ID = 44;

    /// `minecraft:pong`
    int PONG_ID = 45;

    /// `minecraft:punch`
    int PUNCH_ID = 46;

    /// `minecraft:recipe_book_change_settings`
    int RECIPE_BOOK_CHANGE_SETTINGS_ID = 47;

    /// `minecraft:recipe_book_seen_recipe`
    int RECIPE_BOOK_SEEN_RECIPE_ID = 48;

    /// `minecraft:rename_item`
    int RENAME_ITEM_ID = 49;

    /// `minecraft:resource_pack`
    int RESOURCE_PACK_ID = 50;

    /// `minecraft:seen_advancements`
    int SEEN_ADVANCEMENTS_ID = 51;

    /// `minecraft:select_trade`
    int SELECT_TRADE_ID = 52;

    /// `minecraft:set_beacon`
    int SET_BEACON_ID = 53;

    /// `minecraft:set_carried_item`
    int SET_CARRIED_ITEM_ID = 54;

    /// `minecraft:set_command_block`
    int SET_COMMAND_BLOCK_ID = 55;

    /// `minecraft:set_command_minecart`
    int SET_COMMAND_MINECART_ID = 56;

    /// `minecraft:set_creative_mode_slot`
    int SET_CREATIVE_MODE_SLOT_ID = 57;

    /// `minecraft:set_game_rule`
    int SET_GAME_RULE_ID = 58;

    /// `minecraft:set_jigsaw_block`
    int SET_JIGSAW_BLOCK_ID = 59;

    /// `minecraft:set_structure_block`
    int SET_STRUCTURE_BLOCK_ID = 60;

    /// `minecraft:set_test_block`
    int SET_TEST_BLOCK_ID = 61;

    /// `minecraft:sign_update`
    int SIGN_UPDATE_ID = 62;

    /// `minecraft:spectator_action`
    int SPECTATOR_ACTION_ID = 63;

    /// `minecraft:teleport_to_entity`
    int TELEPORT_TO_ENTITY_ID = 64;

    /// `minecraft:test_instance_block_action`
    int TEST_INSTANCE_BLOCK_ACTION_ID = 65;

    /// `minecraft:use_item`
    int USE_ITEM_ID = 67;

    /// `minecraft:use_item_on`
    int USE_ITEM_ON_ID = 66;

    /// Identifier to protocol ID lookup table.
    Object2IntMap<Key> BY_IDENTIFIER = new Object2IntOpenHashMap<>(
        new Key[] {
            Key.key("accept_teleportation"),
            Key.key("attack"),
            Key.key("block_entity_tag_query"),
            Key.key("bundle_item_selected"),
            Key.key("change_difficulty"),
            Key.key("change_game_mode"),
            Key.key("chat"),
            Key.key("chat_ack"),
            Key.key("chat_command"),
            Key.key("chat_command_signed"),
            Key.key("chat_session_update"),
            Key.key("chunk_batch_received"),
            Key.key("client_command"),
            Key.key("client_information"),
            Key.key("client_tick_end"),
            Key.key("command_suggestion"),
            Key.key("configuration_acknowledged"),
            Key.key("container_button_click"),
            Key.key("container_click"),
            Key.key("container_close"),
            Key.key("container_slot_state_changed"),
            Key.key("cookie_response"),
            Key.key("custom_click_action"),
            Key.key("custom_payload"),
            Key.key("debug_subscription_request"),
            Key.key("edit_book"),
            Key.key("entity_tag_query"),
            Key.key("interact"),
            Key.key("jigsaw_generate"),
            Key.key("keep_alive"),
            Key.key("lock_difficulty"),
            Key.key("move_player_pos"),
            Key.key("move_player_pos_rot"),
            Key.key("move_player_rot"),
            Key.key("move_player_status_only"),
            Key.key("move_vehicle"),
            Key.key("paddle_boat"),
            Key.key("pick_item_from_block"),
            Key.key("pick_item_from_entity"),
            Key.key("ping_request"),
            Key.key("place_recipe"),
            Key.key("player_abilities"),
            Key.key("player_action"),
            Key.key("player_command"),
            Key.key("player_input"),
            Key.key("player_loaded"),
            Key.key("pong"),
            Key.key("punch"),
            Key.key("recipe_book_change_settings"),
            Key.key("recipe_book_seen_recipe"),
            Key.key("rename_item"),
            Key.key("resource_pack"),
            Key.key("seen_advancements"),
            Key.key("select_trade"),
            Key.key("set_beacon"),
            Key.key("set_carried_item"),
            Key.key("set_command_block"),
            Key.key("set_command_minecart"),
            Key.key("set_creative_mode_slot"),
            Key.key("set_game_rule"),
            Key.key("set_jigsaw_block"),
            Key.key("set_structure_block"),
            Key.key("set_test_block"),
            Key.key("sign_update"),
            Key.key("spectator_action"),
            Key.key("teleport_to_entity"),
            Key.key("test_instance_block_action"),
            Key.key("use_item"),
            Key.key("use_item_on")
        },
        new int[] {
            ACCEPT_TELEPORTATION_ID,
            ATTACK_ID,
            BLOCK_ENTITY_TAG_QUERY_ID,
            BUNDLE_ITEM_SELECTED_ID,
            CHANGE_DIFFICULTY_ID,
            CHANGE_GAME_MODE_ID,
            CHAT_ID,
            CHAT_ACK_ID,
            CHAT_COMMAND_ID,
            CHAT_COMMAND_SIGNED_ID,
            CHAT_SESSION_UPDATE_ID,
            CHUNK_BATCH_RECEIVED_ID,
            CLIENT_COMMAND_ID,
            CLIENT_INFORMATION_ID,
            CLIENT_TICK_END_ID,
            COMMAND_SUGGESTION_ID,
            CONFIGURATION_ACKNOWLEDGED_ID,
            CONTAINER_BUTTON_CLICK_ID,
            CONTAINER_CLICK_ID,
            CONTAINER_CLOSE_ID,
            CONTAINER_SLOT_STATE_CHANGED_ID,
            COOKIE_RESPONSE_ID,
            CUSTOM_CLICK_ACTION_ID,
            CUSTOM_PAYLOAD_ID,
            DEBUG_SUBSCRIPTION_REQUEST_ID,
            EDIT_BOOK_ID,
            ENTITY_TAG_QUERY_ID,
            INTERACT_ID,
            JIGSAW_GENERATE_ID,
            KEEP_ALIVE_ID,
            LOCK_DIFFICULTY_ID,
            MOVE_PLAYER_POS_ID,
            MOVE_PLAYER_POS_ROT_ID,
            MOVE_PLAYER_ROT_ID,
            MOVE_PLAYER_STATUS_ONLY_ID,
            MOVE_VEHICLE_ID,
            PADDLE_BOAT_ID,
            PICK_ITEM_FROM_BLOCK_ID,
            PICK_ITEM_FROM_ENTITY_ID,
            PING_REQUEST_ID,
            PLACE_RECIPE_ID,
            PLAYER_ABILITIES_ID,
            PLAYER_ACTION_ID,
            PLAYER_COMMAND_ID,
            PLAYER_INPUT_ID,
            PLAYER_LOADED_ID,
            PONG_ID,
            PUNCH_ID,
            RECIPE_BOOK_CHANGE_SETTINGS_ID,
            RECIPE_BOOK_SEEN_RECIPE_ID,
            RENAME_ITEM_ID,
            RESOURCE_PACK_ID,
            SEEN_ADVANCEMENTS_ID,
            SELECT_TRADE_ID,
            SET_BEACON_ID,
            SET_CARRIED_ITEM_ID,
            SET_COMMAND_BLOCK_ID,
            SET_COMMAND_MINECART_ID,
            SET_CREATIVE_MODE_SLOT_ID,
            SET_GAME_RULE_ID,
            SET_JIGSAW_BLOCK_ID,
            SET_STRUCTURE_BLOCK_ID,
            SET_TEST_BLOCK_ID,
            SIGN_UPDATE_ID,
            SPECTATOR_ACTION_ID,
            TELEPORT_TO_ENTITY_ID,
            TEST_INSTANCE_BLOCK_ACTION_ID,
            USE_ITEM_ID,
            USE_ITEM_ON_ID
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
