package fr.euphyllia.fidorial.server.network.protocol.catalog;

import fr.fidorial.annotation.MinecraftData;
import net.kyori.adventure.key.Key;

/// Packet identifiers for the `play/serverbound` state/direction.
///
/// Generated from Mojang's packets report; do not edit.
@MinecraftData
public final class PlayServerboundPackets {
    /// `minecraft:accept_teleportation`
    public static final Key ACCEPT_TELEPORTATION = Key.key("accept_teleportation");

    /// `minecraft:attack`
    public static final Key ATTACK = Key.key("attack");

    /// `minecraft:block_entity_tag_query`
    public static final Key BLOCK_ENTITY_TAG_QUERY = Key.key("block_entity_tag_query");

    /// `minecraft:bundle_item_selected`
    public static final Key BUNDLE_ITEM_SELECTED = Key.key("bundle_item_selected");

    /// `minecraft:change_difficulty`
    public static final Key CHANGE_DIFFICULTY = Key.key("change_difficulty");

    /// `minecraft:change_game_mode`
    public static final Key CHANGE_GAME_MODE = Key.key("change_game_mode");

    /// `minecraft:chat`
    public static final Key CHAT = Key.key("chat");

    /// `minecraft:chat_ack`
    public static final Key CHAT_ACK = Key.key("chat_ack");

    /// `minecraft:chat_command`
    public static final Key CHAT_COMMAND = Key.key("chat_command");

    /// `minecraft:chat_command_signed`
    public static final Key CHAT_COMMAND_SIGNED = Key.key("chat_command_signed");

    /// `minecraft:chat_session_update`
    public static final Key CHAT_SESSION_UPDATE = Key.key("chat_session_update");

    /// `minecraft:chunk_batch_received`
    public static final Key CHUNK_BATCH_RECEIVED = Key.key("chunk_batch_received");

    /// `minecraft:client_command`
    public static final Key CLIENT_COMMAND = Key.key("client_command");

    /// `minecraft:client_information`
    public static final Key CLIENT_INFORMATION = Key.key("client_information");

    /// `minecraft:client_tick_end`
    public static final Key CLIENT_TICK_END = Key.key("client_tick_end");

    /// `minecraft:command_suggestion`
    public static final Key COMMAND_SUGGESTION = Key.key("command_suggestion");

    /// `minecraft:configuration_acknowledged`
    public static final Key CONFIGURATION_ACKNOWLEDGED = Key.key("configuration_acknowledged");

    /// `minecraft:container_button_click`
    public static final Key CONTAINER_BUTTON_CLICK = Key.key("container_button_click");

    /// `minecraft:container_click`
    public static final Key CONTAINER_CLICK = Key.key("container_click");

    /// `minecraft:container_close`
    public static final Key CONTAINER_CLOSE = Key.key("container_close");

    /// `minecraft:container_slot_state_changed`
    public static final Key CONTAINER_SLOT_STATE_CHANGED = Key.key("container_slot_state_changed");

    /// `minecraft:cookie_response`
    public static final Key COOKIE_RESPONSE = Key.key("cookie_response");

    /// `minecraft:custom_click_action`
    public static final Key CUSTOM_CLICK_ACTION = Key.key("custom_click_action");

    /// `minecraft:custom_payload`
    public static final Key CUSTOM_PAYLOAD = Key.key("custom_payload");

    /// `minecraft:debug_subscription_request`
    public static final Key DEBUG_SUBSCRIPTION_REQUEST = Key.key("debug_subscription_request");

    /// `minecraft:edit_book`
    public static final Key EDIT_BOOK = Key.key("edit_book");

    /// `minecraft:entity_tag_query`
    public static final Key ENTITY_TAG_QUERY = Key.key("entity_tag_query");

    /// `minecraft:interact`
    public static final Key INTERACT = Key.key("interact");

    /// `minecraft:jigsaw_generate`
    public static final Key JIGSAW_GENERATE = Key.key("jigsaw_generate");

    /// `minecraft:keep_alive`
    public static final Key KEEP_ALIVE = Key.key("keep_alive");

    /// `minecraft:lock_difficulty`
    public static final Key LOCK_DIFFICULTY = Key.key("lock_difficulty");

    /// `minecraft:move_player_pos`
    public static final Key MOVE_PLAYER_POS = Key.key("move_player_pos");

    /// `minecraft:move_player_pos_rot`
    public static final Key MOVE_PLAYER_POS_ROT = Key.key("move_player_pos_rot");

    /// `minecraft:move_player_rot`
    public static final Key MOVE_PLAYER_ROT = Key.key("move_player_rot");

    /// `minecraft:move_player_status_only`
    public static final Key MOVE_PLAYER_STATUS_ONLY = Key.key("move_player_status_only");

    /// `minecraft:move_vehicle`
    public static final Key MOVE_VEHICLE = Key.key("move_vehicle");

    /// `minecraft:paddle_boat`
    public static final Key PADDLE_BOAT = Key.key("paddle_boat");

    /// `minecraft:pick_item_from_block`
    public static final Key PICK_ITEM_FROM_BLOCK = Key.key("pick_item_from_block");

    /// `minecraft:pick_item_from_entity`
    public static final Key PICK_ITEM_FROM_ENTITY = Key.key("pick_item_from_entity");

    /// `minecraft:ping_request`
    public static final Key PING_REQUEST = Key.key("ping_request");

    /// `minecraft:place_recipe`
    public static final Key PLACE_RECIPE = Key.key("place_recipe");

    /// `minecraft:player_abilities`
    public static final Key PLAYER_ABILITIES = Key.key("player_abilities");

    /// `minecraft:player_action`
    public static final Key PLAYER_ACTION = Key.key("player_action");

    /// `minecraft:player_command`
    public static final Key PLAYER_COMMAND = Key.key("player_command");

    /// `minecraft:player_input`
    public static final Key PLAYER_INPUT = Key.key("player_input");

    /// `minecraft:player_loaded`
    public static final Key PLAYER_LOADED = Key.key("player_loaded");

    /// `minecraft:pong`
    public static final Key PONG = Key.key("pong");

    /// `minecraft:punch`
    public static final Key PUNCH = Key.key("punch");

    /// `minecraft:recipe_book_change_settings`
    public static final Key RECIPE_BOOK_CHANGE_SETTINGS = Key.key("recipe_book_change_settings");

    /// `minecraft:recipe_book_seen_recipe`
    public static final Key RECIPE_BOOK_SEEN_RECIPE = Key.key("recipe_book_seen_recipe");

    /// `minecraft:rename_item`
    public static final Key RENAME_ITEM = Key.key("rename_item");

    /// `minecraft:resource_pack`
    public static final Key RESOURCE_PACK = Key.key("resource_pack");

    /// `minecraft:seen_advancements`
    public static final Key SEEN_ADVANCEMENTS = Key.key("seen_advancements");

    /// `minecraft:select_trade`
    public static final Key SELECT_TRADE = Key.key("select_trade");

    /// `minecraft:set_beacon`
    public static final Key SET_BEACON = Key.key("set_beacon");

    /// `minecraft:set_carried_item`
    public static final Key SET_CARRIED_ITEM = Key.key("set_carried_item");

    /// `minecraft:set_command_block`
    public static final Key SET_COMMAND_BLOCK = Key.key("set_command_block");

    /// `minecraft:set_command_minecart`
    public static final Key SET_COMMAND_MINECART = Key.key("set_command_minecart");

    /// `minecraft:set_creative_mode_slot`
    public static final Key SET_CREATIVE_MODE_SLOT = Key.key("set_creative_mode_slot");

    /// `minecraft:set_game_rule`
    public static final Key SET_GAME_RULE = Key.key("set_game_rule");

    /// `minecraft:set_jigsaw_block`
    public static final Key SET_JIGSAW_BLOCK = Key.key("set_jigsaw_block");

    /// `minecraft:set_structure_block`
    public static final Key SET_STRUCTURE_BLOCK = Key.key("set_structure_block");

    /// `minecraft:set_test_block`
    public static final Key SET_TEST_BLOCK = Key.key("set_test_block");

    /// `minecraft:sign_update`
    public static final Key SIGN_UPDATE = Key.key("sign_update");

    /// `minecraft:spectator_action`
    public static final Key SPECTATOR_ACTION = Key.key("spectator_action");

    /// `minecraft:teleport_to_entity`
    public static final Key TELEPORT_TO_ENTITY = Key.key("teleport_to_entity");

    /// `minecraft:test_instance_block_action`
    public static final Key TEST_INSTANCE_BLOCK_ACTION = Key.key("test_instance_block_action");

    /// `minecraft:use_item`
    public static final Key USE_ITEM = Key.key("use_item");

    /// `minecraft:use_item_on`
    public static final Key USE_ITEM_ON = Key.key("use_item_on");

    private PlayServerboundPackets() {
    }
}
