package fr.euphyllia.fidorial.server.network.protocol.catalog;

import fr.fidorial.annotation.MinecraftData;
import net.kyori.adventure.key.Key;

/// Packet identifiers for the `configuration/clientbound` state/direction.
///
/// Generated from Mojang's packets report; do not edit.
@MinecraftData
public final class ConfigurationClientboundPackets {
    /// `minecraft:clear_dialog`
    public static final Key CLEAR_DIALOG = Key.key("clear_dialog");

    /// `minecraft:code_of_conduct`
    public static final Key CODE_OF_CONDUCT = Key.key("code_of_conduct");

    /// `minecraft:commands`
    public static final Key COMMANDS = Key.key("commands");

    /// `minecraft:cookie_request`
    public static final Key COOKIE_REQUEST = Key.key("cookie_request");

    /// `minecraft:custom_payload`
    public static final Key CUSTOM_PAYLOAD = Key.key("custom_payload");

    /// `minecraft:custom_report_details`
    public static final Key CUSTOM_REPORT_DETAILS = Key.key("custom_report_details");

    /// `minecraft:disconnect`
    public static final Key DISCONNECT = Key.key("disconnect");

    /// `minecraft:finish_configuration`
    public static final Key FINISH_CONFIGURATION = Key.key("finish_configuration");

    /// `minecraft:keep_alive`
    public static final Key KEEP_ALIVE = Key.key("keep_alive");

    /// `minecraft:ping`
    public static final Key PING = Key.key("ping");

    /// `minecraft:post_effects`
    public static final Key POST_EFFECTS = Key.key("post_effects");

    /// `minecraft:registry_data`
    public static final Key REGISTRY_DATA = Key.key("registry_data");

    /// `minecraft:reset_chat`
    public static final Key RESET_CHAT = Key.key("reset_chat");

    /// `minecraft:resource_pack_pop`
    public static final Key RESOURCE_PACK_POP = Key.key("resource_pack_pop");

    /// `minecraft:resource_pack_push`
    public static final Key RESOURCE_PACK_PUSH = Key.key("resource_pack_push");

    /// `minecraft:select_known_packs`
    public static final Key SELECT_KNOWN_PACKS = Key.key("select_known_packs");

    /// `minecraft:server_links`
    public static final Key SERVER_LINKS = Key.key("server_links");

    /// `minecraft:show_dialog`
    public static final Key SHOW_DIALOG = Key.key("show_dialog");

    /// `minecraft:store_cookie`
    public static final Key STORE_COOKIE = Key.key("store_cookie");

    /// `minecraft:transfer`
    public static final Key TRANSFER = Key.key("transfer");

    /// `minecraft:update_enabled_features`
    public static final Key UPDATE_ENABLED_FEATURES = Key.key("update_enabled_features");

    /// `minecraft:update_tags`
    public static final Key UPDATE_TAGS = Key.key("update_tags");

    private ConfigurationClientboundPackets() {
    }
}
