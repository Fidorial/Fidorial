package fr.euphyllia.fidorial.server.network.protocol.catalog;

import fr.fidorial.annotation.MinecraftData;
import it.unimi.dsi.fastutil.objects.Object2IntMap;
import it.unimi.dsi.fastutil.objects.Object2IntOpenHashMap;
import net.kyori.adventure.key.Key;

/// Network IDs for the `configuration/clientbound` state/direction.
///
/// Generated from Mojang's packets report; do not edit.
@MinecraftData
public interface ConfigurationClientboundPacketIds {
    /// Returned by [#id(Key)] when the identifier is unknown.
    int UNKNOWN = -1;

    /// `minecraft:clear_dialog`
    int CLEAR_DIALOG_ID = 18;

    /// `minecraft:code_of_conduct`
    int CODE_OF_CONDUCT_ID = 20;

    /// `minecraft:commands`
    int COMMANDS_ID = 21;

    /// `minecraft:cookie_request`
    int COOKIE_REQUEST_ID = 0;

    /// `minecraft:custom_payload`
    int CUSTOM_PAYLOAD_ID = 1;

    /// `minecraft:custom_report_details`
    int CUSTOM_REPORT_DETAILS_ID = 16;

    /// `minecraft:disconnect`
    int DISCONNECT_ID = 2;

    /// `minecraft:finish_configuration`
    int FINISH_CONFIGURATION_ID = 3;

    /// `minecraft:keep_alive`
    int KEEP_ALIVE_ID = 4;

    /// `minecraft:ping`
    int PING_ID = 5;

    /// `minecraft:post_effects`
    int POST_EFFECTS_ID = 10;

    /// `minecraft:registry_data`
    int REGISTRY_DATA_ID = 7;

    /// `minecraft:reset_chat`
    int RESET_CHAT_ID = 6;

    /// `minecraft:resource_pack_pop`
    int RESOURCE_PACK_POP_ID = 8;

    /// `minecraft:resource_pack_push`
    int RESOURCE_PACK_PUSH_ID = 9;

    /// `minecraft:select_known_packs`
    int SELECT_KNOWN_PACKS_ID = 15;

    /// `minecraft:server_links`
    int SERVER_LINKS_ID = 17;

    /// `minecraft:show_dialog`
    int SHOW_DIALOG_ID = 19;

    /// `minecraft:store_cookie`
    int STORE_COOKIE_ID = 11;

    /// `minecraft:transfer`
    int TRANSFER_ID = 12;

    /// `minecraft:update_enabled_features`
    int UPDATE_ENABLED_FEATURES_ID = 13;

    /// `minecraft:update_tags`
    int UPDATE_TAGS_ID = 14;

    /// Identifier to protocol ID lookup table.
    Object2IntMap<Key> BY_IDENTIFIER = new Object2IntOpenHashMap<>(
        new Key[] {
            Key.key("clear_dialog"),
            Key.key("code_of_conduct"),
            Key.key("commands"),
            Key.key("cookie_request"),
            Key.key("custom_payload"),
            Key.key("custom_report_details"),
            Key.key("disconnect"),
            Key.key("finish_configuration"),
            Key.key("keep_alive"),
            Key.key("ping"),
            Key.key("post_effects"),
            Key.key("registry_data"),
            Key.key("reset_chat"),
            Key.key("resource_pack_pop"),
            Key.key("resource_pack_push"),
            Key.key("select_known_packs"),
            Key.key("server_links"),
            Key.key("show_dialog"),
            Key.key("store_cookie"),
            Key.key("transfer"),
            Key.key("update_enabled_features"),
            Key.key("update_tags")
        },
        new int[] {
            CLEAR_DIALOG_ID,
            CODE_OF_CONDUCT_ID,
            COMMANDS_ID,
            COOKIE_REQUEST_ID,
            CUSTOM_PAYLOAD_ID,
            CUSTOM_REPORT_DETAILS_ID,
            DISCONNECT_ID,
            FINISH_CONFIGURATION_ID,
            KEEP_ALIVE_ID,
            PING_ID,
            POST_EFFECTS_ID,
            REGISTRY_DATA_ID,
            RESET_CHAT_ID,
            RESOURCE_PACK_POP_ID,
            RESOURCE_PACK_PUSH_ID,
            SELECT_KNOWN_PACKS_ID,
            SERVER_LINKS_ID,
            SHOW_DIALOG_ID,
            STORE_COOKIE_ID,
            TRANSFER_ID,
            UPDATE_ENABLED_FEATURES_ID,
            UPDATE_TAGS_ID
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
