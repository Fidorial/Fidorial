package fr.euphyllia.fidorial.server.network.protocol.catalog;

import fr.fidorial.annotation.MinecraftData;
import net.kyori.adventure.key.Key;

/**
 * Packet identifiers for the {@code play/serverbound} state/direction.
 *
 * <p>Generated from Mojang's packets report; do not edit.</p>
 */
@MinecraftData
public final class PlayServerboundPackets {
    /**
     * {@code minecraft:accept_teleportation}
     */
    public static final Key ACCEPT_TELEPORTATION = Key.key("accept_teleportation");

    /**
     * {@code minecraft:attack}
     */
    public static final Key ATTACK = Key.key("attack");

    /**
     * {@code minecraft:block_entity_tag_query}
     */
    public static final Key BLOCK_ENTITY_TAG_QUERY = Key.key("block_entity_tag_query");

    /**
     * {@code minecraft:bundle_item_selected}
     */
    public static final Key BUNDLE_ITEM_SELECTED = Key.key("bundle_item_selected");

    /**
     * {@code minecraft:change_difficulty}
     */
    public static final Key CHANGE_DIFFICULTY = Key.key("change_difficulty");

    /**
     * {@code minecraft:change_game_mode}
     */
    public static final Key CHANGE_GAME_MODE = Key.key("change_game_mode");

    /**
     * {@code minecraft:chat}
     */
    public static final Key CHAT = Key.key("chat");

    /**
     * {@code minecraft:chat_ack}
     */
    public static final Key CHAT_ACK = Key.key("chat_ack");

    /**
     * {@code minecraft:chat_command}
     */
    public static final Key CHAT_COMMAND = Key.key("chat_command");

    /**
     * {@code minecraft:chat_command_signed}
     */
    public static final Key CHAT_COMMAND_SIGNED = Key.key("chat_command_signed");

    /**
     * {@code minecraft:chat_session_update}
     */
    public static final Key CHAT_SESSION_UPDATE = Key.key("chat_session_update");

    /**
     * {@code minecraft:chunk_batch_received}
     */
    public static final Key CHUNK_BATCH_RECEIVED = Key.key("chunk_batch_received");

    /**
     * {@code minecraft:client_command}
     */
    public static final Key CLIENT_COMMAND = Key.key("client_command");

    /**
     * {@code minecraft:client_information}
     */
    public static final Key CLIENT_INFORMATION = Key.key("client_information");

    /**
     * {@code minecraft:client_tick_end}
     */
    public static final Key CLIENT_TICK_END = Key.key("client_tick_end");

    /**
     * {@code minecraft:command_suggestion}
     */
    public static final Key COMMAND_SUGGESTION = Key.key("command_suggestion");

    /**
     * {@code minecraft:configuration_acknowledged}
     */
    public static final Key CONFIGURATION_ACKNOWLEDGED = Key.key("configuration_acknowledged");

    /**
     * {@code minecraft:container_button_click}
     */
    public static final Key CONTAINER_BUTTON_CLICK = Key.key("container_button_click");

    /**
     * {@code minecraft:container_click}
     */
    public static final Key CONTAINER_CLICK = Key.key("container_click");

    /**
     * {@code minecraft:container_close}
     */
    public static final Key CONTAINER_CLOSE = Key.key("container_close");

    /**
     * {@code minecraft:container_slot_state_changed}
     */
    public static final Key CONTAINER_SLOT_STATE_CHANGED = Key.key("container_slot_state_changed");

    /**
     * {@code minecraft:cookie_response}
     */
    public static final Key COOKIE_RESPONSE = Key.key("cookie_response");

    /**
     * {@code minecraft:custom_click_action}
     */
    public static final Key CUSTOM_CLICK_ACTION = Key.key("custom_click_action");

    /**
     * {@code minecraft:custom_payload}
     */
    public static final Key CUSTOM_PAYLOAD = Key.key("custom_payload");

    /**
     * {@code minecraft:debug_subscription_request}
     */
    public static final Key DEBUG_SUBSCRIPTION_REQUEST = Key.key("debug_subscription_request");

    /**
     * {@code minecraft:edit_book}
     */
    public static final Key EDIT_BOOK = Key.key("edit_book");

    /**
     * {@code minecraft:entity_tag_query}
     */
    public static final Key ENTITY_TAG_QUERY = Key.key("entity_tag_query");

    /**
     * {@code minecraft:interact}
     */
    public static final Key INTERACT = Key.key("interact");

    /**
     * {@code minecraft:jigsaw_generate}
     */
    public static final Key JIGSAW_GENERATE = Key.key("jigsaw_generate");

    /**
     * {@code minecraft:keep_alive}
     */
    public static final Key KEEP_ALIVE = Key.key("keep_alive");

    /**
     * {@code minecraft:lock_difficulty}
     */
    public static final Key LOCK_DIFFICULTY = Key.key("lock_difficulty");

    /**
     * {@code minecraft:move_player_pos}
     */
    public static final Key MOVE_PLAYER_POS = Key.key("move_player_pos");

    /**
     * {@code minecraft:move_player_pos_rot}
     */
    public static final Key MOVE_PLAYER_POS_ROT = Key.key("move_player_pos_rot");

    /**
     * {@code minecraft:move_player_rot}
     */
    public static final Key MOVE_PLAYER_ROT = Key.key("move_player_rot");

    /**
     * {@code minecraft:move_player_status_only}
     */
    public static final Key MOVE_PLAYER_STATUS_ONLY = Key.key("move_player_status_only");

    /**
     * {@code minecraft:move_vehicle}
     */
    public static final Key MOVE_VEHICLE = Key.key("move_vehicle");

    /**
     * {@code minecraft:paddle_boat}
     */
    public static final Key PADDLE_BOAT = Key.key("paddle_boat");

    /**
     * {@code minecraft:pick_item_from_block}
     */
    public static final Key PICK_ITEM_FROM_BLOCK = Key.key("pick_item_from_block");

    /**
     * {@code minecraft:pick_item_from_entity}
     */
    public static final Key PICK_ITEM_FROM_ENTITY = Key.key("pick_item_from_entity");

    /**
     * {@code minecraft:ping_request}
     */
    public static final Key PING_REQUEST = Key.key("ping_request");

    /**
     * {@code minecraft:place_recipe}
     */
    public static final Key PLACE_RECIPE = Key.key("place_recipe");

    /**
     * {@code minecraft:player_abilities}
     */
    public static final Key PLAYER_ABILITIES = Key.key("player_abilities");

    /**
     * {@code minecraft:player_action}
     */
    public static final Key PLAYER_ACTION = Key.key("player_action");

    /**
     * {@code minecraft:player_command}
     */
    public static final Key PLAYER_COMMAND = Key.key("player_command");

    /**
     * {@code minecraft:player_input}
     */
    public static final Key PLAYER_INPUT = Key.key("player_input");

    /**
     * {@code minecraft:player_loaded}
     */
    public static final Key PLAYER_LOADED = Key.key("player_loaded");

    /**
     * {@code minecraft:pong}
     */
    public static final Key PONG = Key.key("pong");

    /**
     * {@code minecraft:punch}
     */
    public static final Key PUNCH = Key.key("punch");

    /**
     * {@code minecraft:recipe_book_change_settings}
     */
    public static final Key RECIPE_BOOK_CHANGE_SETTINGS = Key.key("recipe_book_change_settings");

    /**
     * {@code minecraft:recipe_book_seen_recipe}
     */
    public static final Key RECIPE_BOOK_SEEN_RECIPE = Key.key("recipe_book_seen_recipe");

    /**
     * {@code minecraft:rename_item}
     */
    public static final Key RENAME_ITEM = Key.key("rename_item");

    /**
     * {@code minecraft:resource_pack}
     */
    public static final Key RESOURCE_PACK = Key.key("resource_pack");

    /**
     * {@code minecraft:seen_advancements}
     */
    public static final Key SEEN_ADVANCEMENTS = Key.key("seen_advancements");

    /**
     * {@code minecraft:select_trade}
     */
    public static final Key SELECT_TRADE = Key.key("select_trade");

    /**
     * {@code minecraft:set_beacon}
     */
    public static final Key SET_BEACON = Key.key("set_beacon");

    /**
     * {@code minecraft:set_carried_item}
     */
    public static final Key SET_CARRIED_ITEM = Key.key("set_carried_item");

    /**
     * {@code minecraft:set_command_block}
     */
    public static final Key SET_COMMAND_BLOCK = Key.key("set_command_block");

    /**
     * {@code minecraft:set_command_minecart}
     */
    public static final Key SET_COMMAND_MINECART = Key.key("set_command_minecart");

    /**
     * {@code minecraft:set_creative_mode_slot}
     */
    public static final Key SET_CREATIVE_MODE_SLOT = Key.key("set_creative_mode_slot");

    /**
     * {@code minecraft:set_game_rule}
     */
    public static final Key SET_GAME_RULE = Key.key("set_game_rule");

    /**
     * {@code minecraft:set_jigsaw_block}
     */
    public static final Key SET_JIGSAW_BLOCK = Key.key("set_jigsaw_block");

    /**
     * {@code minecraft:set_structure_block}
     */
    public static final Key SET_STRUCTURE_BLOCK = Key.key("set_structure_block");

    /**
     * {@code minecraft:set_test_block}
     */
    public static final Key SET_TEST_BLOCK = Key.key("set_test_block");

    /**
     * {@code minecraft:sign_update}
     */
    public static final Key SIGN_UPDATE = Key.key("sign_update");

    /**
     * {@code minecraft:spectator_action}
     */
    public static final Key SPECTATOR_ACTION = Key.key("spectator_action");

    /**
     * {@code minecraft:teleport_to_entity}
     */
    public static final Key TELEPORT_TO_ENTITY = Key.key("teleport_to_entity");

    /**
     * {@code minecraft:test_instance_block_action}
     */
    public static final Key TEST_INSTANCE_BLOCK_ACTION = Key.key("test_instance_block_action");

    /**
     * {@code minecraft:use_item}
     */
    public static final Key USE_ITEM = Key.key("use_item");

    /**
     * {@code minecraft:use_item_on}
     */
    public static final Key USE_ITEM_ON = Key.key("use_item_on");

    private PlayServerboundPackets() {
    }
}
