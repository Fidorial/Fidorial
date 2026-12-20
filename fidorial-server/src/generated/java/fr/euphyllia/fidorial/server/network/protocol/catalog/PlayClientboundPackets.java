package fr.euphyllia.fidorial.server.network.protocol.catalog;

import fr.fidorial.annotation.MinecraftData;
import net.kyori.adventure.key.Key;

/// Packet identifiers for the `play/clientbound` state/direction.
///
/// Generated from Mojang's packets report; do not edit.
@MinecraftData
public final class PlayClientboundPackets {
    /// `minecraft:add_entity`
    public static final Key ADD_ENTITY = Key.key("add_entity");

    /// `minecraft:add_entity_motion`
    public static final Key ADD_ENTITY_MOTION = Key.key("add_entity_motion");

    /// `minecraft:add_transient_block`
    public static final Key ADD_TRANSIENT_BLOCK = Key.key("add_transient_block");

    /// `minecraft:animate`
    public static final Key ANIMATE = Key.key("animate");

    /// `minecraft:award_stats`
    public static final Key AWARD_STATS = Key.key("award_stats");

    /// `minecraft:block_changed_ack`
    public static final Key BLOCK_CHANGED_ACK = Key.key("block_changed_ack");

    /// `minecraft:block_destruction`
    public static final Key BLOCK_DESTRUCTION = Key.key("block_destruction");

    /// `minecraft:block_entity_data`
    public static final Key BLOCK_ENTITY_DATA = Key.key("block_entity_data");

    /// `minecraft:block_event`
    public static final Key BLOCK_EVENT = Key.key("block_event");

    /// `minecraft:block_update`
    public static final Key BLOCK_UPDATE = Key.key("block_update");

    /// `minecraft:boss_event`
    public static final Key BOSS_EVENT = Key.key("boss_event");

    /// `minecraft:bundle_delimiter`
    public static final Key BUNDLE_DELIMITER = Key.key("bundle_delimiter");

    /// `minecraft:change_difficulty`
    public static final Key CHANGE_DIFFICULTY = Key.key("change_difficulty");

    /// `minecraft:chunk_batch_finished`
    public static final Key CHUNK_BATCH_FINISHED = Key.key("chunk_batch_finished");

    /// `minecraft:chunk_batch_start`
    public static final Key CHUNK_BATCH_START = Key.key("chunk_batch_start");

    /// `minecraft:chunks_biomes`
    public static final Key CHUNKS_BIOMES = Key.key("chunks_biomes");

    /// `minecraft:clear_dialog`
    public static final Key CLEAR_DIALOG = Key.key("clear_dialog");

    /// `minecraft:clear_titles`
    public static final Key CLEAR_TITLES = Key.key("clear_titles");

    /// `minecraft:command_suggestions`
    public static final Key COMMAND_SUGGESTIONS = Key.key("command_suggestions");

    /// `minecraft:commands`
    public static final Key COMMANDS = Key.key("commands");

    /// `minecraft:container_close`
    public static final Key CONTAINER_CLOSE = Key.key("container_close");

    /// `minecraft:container_set_content`
    public static final Key CONTAINER_SET_CONTENT = Key.key("container_set_content");

    /// `minecraft:container_set_data`
    public static final Key CONTAINER_SET_DATA = Key.key("container_set_data");

    /// `minecraft:container_set_slot`
    public static final Key CONTAINER_SET_SLOT = Key.key("container_set_slot");

    /// `minecraft:cookie_request`
    public static final Key COOKIE_REQUEST = Key.key("cookie_request");

    /// `minecraft:cooldown`
    public static final Key COOLDOWN = Key.key("cooldown");

    /// `minecraft:custom_chat_completions`
    public static final Key CUSTOM_CHAT_COMPLETIONS = Key.key("custom_chat_completions");

    /// `minecraft:custom_payload`
    public static final Key CUSTOM_PAYLOAD = Key.key("custom_payload");

    /// `minecraft:custom_report_details`
    public static final Key CUSTOM_REPORT_DETAILS = Key.key("custom_report_details");

    /// `minecraft:damage_event`
    public static final Key DAMAGE_EVENT = Key.key("damage_event");

    /// `minecraft:debug/block_value`
    public static final Key DEBUG_BLOCK_VALUE = Key.key("debug/block_value");

    /// `minecraft:debug/chunk_value`
    public static final Key DEBUG_CHUNK_VALUE = Key.key("debug/chunk_value");

    /// `minecraft:debug/entity_value`
    public static final Key DEBUG_ENTITY_VALUE = Key.key("debug/entity_value");

    /// `minecraft:debug/event`
    public static final Key DEBUG_EVENT = Key.key("debug/event");

    /// `minecraft:debug_sample`
    public static final Key DEBUG_SAMPLE = Key.key("debug_sample");

    /// `minecraft:delete_chat`
    public static final Key DELETE_CHAT = Key.key("delete_chat");

    /// `minecraft:disconnect`
    public static final Key DISCONNECT = Key.key("disconnect");

    /// `minecraft:disguised_chat`
    public static final Key DISGUISED_CHAT = Key.key("disguised_chat");

    /// `minecraft:entity_event`
    public static final Key ENTITY_EVENT = Key.key("entity_event");

    /// `minecraft:entity_position_sync`
    public static final Key ENTITY_POSITION_SYNC = Key.key("entity_position_sync");

    /// `minecraft:explode`
    public static final Key EXPLODE = Key.key("explode");

    /// `minecraft:forget_level_chunk`
    public static final Key FORGET_LEVEL_CHUNK = Key.key("forget_level_chunk");

    /// `minecraft:game_event`
    public static final Key GAME_EVENT = Key.key("game_event");

    /// `minecraft:game_rule_values`
    public static final Key GAME_RULE_VALUES = Key.key("game_rule_values");

    /// `minecraft:game_test_highlight_pos`
    public static final Key GAME_TEST_HIGHLIGHT_POS = Key.key("game_test_highlight_pos");

    /// `minecraft:hurt_animation`
    public static final Key HURT_ANIMATION = Key.key("hurt_animation");

    /// `minecraft:initialize_border`
    public static final Key INITIALIZE_BORDER = Key.key("initialize_border");

    /// `minecraft:keep_alive`
    public static final Key KEEP_ALIVE = Key.key("keep_alive");

    /// `minecraft:level_chunk_with_light`
    public static final Key LEVEL_CHUNK_WITH_LIGHT = Key.key("level_chunk_with_light");

    /// `minecraft:level_event`
    public static final Key LEVEL_EVENT = Key.key("level_event");

    /// `minecraft:level_particles`
    public static final Key LEVEL_PARTICLES = Key.key("level_particles");

    /// `minecraft:light_update`
    public static final Key LIGHT_UPDATE = Key.key("light_update");

    /// `minecraft:login`
    public static final Key LOGIN = Key.key("login");

    /// `minecraft:low_disk_space_warning`
    public static final Key LOW_DISK_SPACE_WARNING = Key.key("low_disk_space_warning");

    /// `minecraft:map_item_data`
    public static final Key MAP_ITEM_DATA = Key.key("map_item_data");

    /// `minecraft:merchant_offers`
    public static final Key MERCHANT_OFFERS = Key.key("merchant_offers");

    /// `minecraft:mount_screen_open`
    public static final Key MOUNT_SCREEN_OPEN = Key.key("mount_screen_open");

    /// `minecraft:move_entity_pos`
    public static final Key MOVE_ENTITY_POS = Key.key("move_entity_pos");

    /// `minecraft:move_entity_pos_rot`
    public static final Key MOVE_ENTITY_POS_ROT = Key.key("move_entity_pos_rot");

    /// `minecraft:move_entity_rot`
    public static final Key MOVE_ENTITY_ROT = Key.key("move_entity_rot");

    /// `minecraft:move_minecart_along_track`
    public static final Key MOVE_MINECART_ALONG_TRACK = Key.key("move_minecart_along_track");

    /// `minecraft:move_vehicle`
    public static final Key MOVE_VEHICLE = Key.key("move_vehicle");

    /// `minecraft:open_book`
    public static final Key OPEN_BOOK = Key.key("open_book");

    /// `minecraft:open_screen`
    public static final Key OPEN_SCREEN = Key.key("open_screen");

    /// `minecraft:open_sign_editor`
    public static final Key OPEN_SIGN_EDITOR = Key.key("open_sign_editor");

    /// `minecraft:ping`
    public static final Key PING = Key.key("ping");

    /// `minecraft:place_ghost_recipe`
    public static final Key PLACE_GHOST_RECIPE = Key.key("place_ghost_recipe");

    /// `minecraft:player_abilities`
    public static final Key PLAYER_ABILITIES = Key.key("player_abilities");

    /// `minecraft:player_chat`
    public static final Key PLAYER_CHAT = Key.key("player_chat");

    /// `minecraft:player_combat_end`
    public static final Key PLAYER_COMBAT_END = Key.key("player_combat_end");

    /// `minecraft:player_combat_enter`
    public static final Key PLAYER_COMBAT_ENTER = Key.key("player_combat_enter");

    /// `minecraft:player_combat_kill`
    public static final Key PLAYER_COMBAT_KILL = Key.key("player_combat_kill");

    /// `minecraft:player_info_remove`
    public static final Key PLAYER_INFO_REMOVE = Key.key("player_info_remove");

    /// `minecraft:player_info_update`
    public static final Key PLAYER_INFO_UPDATE = Key.key("player_info_update");

    /// `minecraft:player_look_at`
    public static final Key PLAYER_LOOK_AT = Key.key("player_look_at");

    /// `minecraft:player_position`
    public static final Key PLAYER_POSITION = Key.key("player_position");

    /// `minecraft:player_rotation`
    public static final Key PLAYER_ROTATION = Key.key("player_rotation");

    /// `minecraft:pong_response`
    public static final Key PONG_RESPONSE = Key.key("pong_response");

    /// `minecraft:post_effects`
    public static final Key POST_EFFECTS = Key.key("post_effects");

    /// `minecraft:projectile_power`
    public static final Key PROJECTILE_POWER = Key.key("projectile_power");

    /// `minecraft:recipe_book_add`
    public static final Key RECIPE_BOOK_ADD = Key.key("recipe_book_add");

    /// `minecraft:recipe_book_remove`
    public static final Key RECIPE_BOOK_REMOVE = Key.key("recipe_book_remove");

    /// `minecraft:recipe_book_settings`
    public static final Key RECIPE_BOOK_SETTINGS = Key.key("recipe_book_settings");

    /// `minecraft:remove_entities`
    public static final Key REMOVE_ENTITIES = Key.key("remove_entities");

    /// `minecraft:remove_mob_effect`
    public static final Key REMOVE_MOB_EFFECT = Key.key("remove_mob_effect");

    /// `minecraft:reset_score`
    public static final Key RESET_SCORE = Key.key("reset_score");

    /// `minecraft:resource_pack_pop`
    public static final Key RESOURCE_PACK_POP = Key.key("resource_pack_pop");

    /// `minecraft:resource_pack_push`
    public static final Key RESOURCE_PACK_PUSH = Key.key("resource_pack_push");

    /// `minecraft:respawn`
    public static final Key RESPAWN = Key.key("respawn");

    /// `minecraft:rotate_head`
    public static final Key ROTATE_HEAD = Key.key("rotate_head");

    /// `minecraft:section_blocks_update`
    public static final Key SECTION_BLOCKS_UPDATE = Key.key("section_blocks_update");

    /// `minecraft:select_advancements_tab`
    public static final Key SELECT_ADVANCEMENTS_TAB = Key.key("select_advancements_tab");

    /// `minecraft:server_data`
    public static final Key SERVER_DATA = Key.key("server_data");

    /// `minecraft:server_links`
    public static final Key SERVER_LINKS = Key.key("server_links");

    /// `minecraft:set_action_bar_text`
    public static final Key SET_ACTION_BAR_TEXT = Key.key("set_action_bar_text");

    /// `minecraft:set_border_center`
    public static final Key SET_BORDER_CENTER = Key.key("set_border_center");

    /// `minecraft:set_border_lerp_size`
    public static final Key SET_BORDER_LERP_SIZE = Key.key("set_border_lerp_size");

    /// `minecraft:set_border_size`
    public static final Key SET_BORDER_SIZE = Key.key("set_border_size");

    /// `minecraft:set_border_warning_delay`
    public static final Key SET_BORDER_WARNING_DELAY = Key.key("set_border_warning_delay");

    /// `minecraft:set_border_warning_distance`
    public static final Key SET_BORDER_WARNING_DISTANCE = Key.key("set_border_warning_distance");

    /// `minecraft:set_camera`
    public static final Key SET_CAMERA = Key.key("set_camera");

    /// `minecraft:set_chunk_cache_center`
    public static final Key SET_CHUNK_CACHE_CENTER = Key.key("set_chunk_cache_center");

    /// `minecraft:set_chunk_cache_radius`
    public static final Key SET_CHUNK_CACHE_RADIUS = Key.key("set_chunk_cache_radius");

    /// `minecraft:set_cursor_item`
    public static final Key SET_CURSOR_ITEM = Key.key("set_cursor_item");

    /// `minecraft:set_default_spawn_position`
    public static final Key SET_DEFAULT_SPAWN_POSITION = Key.key("set_default_spawn_position");

    /// `minecraft:set_display_objective`
    public static final Key SET_DISPLAY_OBJECTIVE = Key.key("set_display_objective");

    /// `minecraft:set_entity_data`
    public static final Key SET_ENTITY_DATA = Key.key("set_entity_data");

    /// `minecraft:set_entity_link`
    public static final Key SET_ENTITY_LINK = Key.key("set_entity_link");

    /// `minecraft:set_entity_motion`
    public static final Key SET_ENTITY_MOTION = Key.key("set_entity_motion");

    /// `minecraft:set_equipment`
    public static final Key SET_EQUIPMENT = Key.key("set_equipment");

    /// `minecraft:set_experience`
    public static final Key SET_EXPERIENCE = Key.key("set_experience");

    /// `minecraft:set_health`
    public static final Key SET_HEALTH = Key.key("set_health");

    /// `minecraft:set_held_slot`
    public static final Key SET_HELD_SLOT = Key.key("set_held_slot");

    /// `minecraft:set_objective`
    public static final Key SET_OBJECTIVE = Key.key("set_objective");

    /// `minecraft:set_passengers`
    public static final Key SET_PASSENGERS = Key.key("set_passengers");

    /// `minecraft:set_player_inventory`
    public static final Key SET_PLAYER_INVENTORY = Key.key("set_player_inventory");

    /// `minecraft:set_player_team`
    public static final Key SET_PLAYER_TEAM = Key.key("set_player_team");

    /// `minecraft:set_score`
    public static final Key SET_SCORE = Key.key("set_score");

    /// `minecraft:set_simulation_distance`
    public static final Key SET_SIMULATION_DISTANCE = Key.key("set_simulation_distance");

    /// `minecraft:set_subtitle_text`
    public static final Key SET_SUBTITLE_TEXT = Key.key("set_subtitle_text");

    /// `minecraft:set_time`
    public static final Key SET_TIME = Key.key("set_time");

    /// `minecraft:set_title_text`
    public static final Key SET_TITLE_TEXT = Key.key("set_title_text");

    /// `minecraft:set_titles_animation`
    public static final Key SET_TITLES_ANIMATION = Key.key("set_titles_animation");

    /// `minecraft:show_dialog`
    public static final Key SHOW_DIALOG = Key.key("show_dialog");

    /// `minecraft:sound`
    public static final Key SOUND = Key.key("sound");

    /// `minecraft:sound_entity`
    public static final Key SOUND_ENTITY = Key.key("sound_entity");

    /// `minecraft:start_configuration`
    public static final Key START_CONFIGURATION = Key.key("start_configuration");

    /// `minecraft:stop_sound`
    public static final Key STOP_SOUND = Key.key("stop_sound");

    /// `minecraft:store_cookie`
    public static final Key STORE_COOKIE = Key.key("store_cookie");

    /// `minecraft:swing_animation`
    public static final Key SWING_ANIMATION = Key.key("swing_animation");

    /// `minecraft:system_chat`
    public static final Key SYSTEM_CHAT = Key.key("system_chat");

    /// `minecraft:tab_list`
    public static final Key TAB_LIST = Key.key("tab_list");

    /// `minecraft:tag_query`
    public static final Key TAG_QUERY = Key.key("tag_query");

    /// `minecraft:take_item_entity`
    public static final Key TAKE_ITEM_ENTITY = Key.key("take_item_entity");

    /// `minecraft:teleport_entity`
    public static final Key TELEPORT_ENTITY = Key.key("teleport_entity");

    /// `minecraft:test_instance_block_status`
    public static final Key TEST_INSTANCE_BLOCK_STATUS = Key.key("test_instance_block_status");

    /// `minecraft:ticking_state`
    public static final Key TICKING_STATE = Key.key("ticking_state");

    /// `minecraft:ticking_step`
    public static final Key TICKING_STEP = Key.key("ticking_step");

    /// `minecraft:transfer`
    public static final Key TRANSFER = Key.key("transfer");

    /// `minecraft:update_advancements`
    public static final Key UPDATE_ADVANCEMENTS = Key.key("update_advancements");

    /// `minecraft:update_attributes`
    public static final Key UPDATE_ATTRIBUTES = Key.key("update_attributes");

    /// `minecraft:update_mob_effect`
    public static final Key UPDATE_MOB_EFFECT = Key.key("update_mob_effect");

    /// `minecraft:update_recipes`
    public static final Key UPDATE_RECIPES = Key.key("update_recipes");

    /// `minecraft:update_tags`
    public static final Key UPDATE_TAGS = Key.key("update_tags");

    /// `minecraft:waypoint`
    public static final Key WAYPOINT = Key.key("waypoint");

    private PlayClientboundPackets() {
    }
}
