package fr.euphyllia.fidorial.server.network.protocol.catalog;

import fr.fidorial.annotation.MinecraftData;
import net.kyori.adventure.key.Key;

/**
 * Packet identifiers for the {@code configuration/clientbound} state/direction.
 *
 * <p>Generated from Mojang's packets report; do not edit.</p>
 */
@MinecraftData
public final class ConfigurationClientboundPackets {
    /**
     * {@code minecraft:clear_dialog}
     */
    public static final Key CLEAR_DIALOG = Key.key("clear_dialog");

    /**
     * {@code minecraft:code_of_conduct}
     */
    public static final Key CODE_OF_CONDUCT = Key.key("code_of_conduct");

    /**
     * {@code minecraft:commands}
     */
    public static final Key COMMANDS = Key.key("commands");

    /**
     * {@code minecraft:cookie_request}
     */
    public static final Key COOKIE_REQUEST = Key.key("cookie_request");

    /**
     * {@code minecraft:custom_payload}
     */
    public static final Key CUSTOM_PAYLOAD = Key.key("custom_payload");

    /**
     * {@code minecraft:custom_report_details}
     */
    public static final Key CUSTOM_REPORT_DETAILS = Key.key("custom_report_details");

    /**
     * {@code minecraft:disconnect}
     */
    public static final Key DISCONNECT = Key.key("disconnect");

    /**
     * {@code minecraft:finish_configuration}
     */
    public static final Key FINISH_CONFIGURATION = Key.key("finish_configuration");

    /**
     * {@code minecraft:keep_alive}
     */
    public static final Key KEEP_ALIVE = Key.key("keep_alive");

    /**
     * {@code minecraft:ping}
     */
    public static final Key PING = Key.key("ping");

    /**
     * {@code minecraft:post_effects}
     */
    public static final Key POST_EFFECTS = Key.key("post_effects");

    /**
     * {@code minecraft:registry_data}
     */
    public static final Key REGISTRY_DATA = Key.key("registry_data");

    /**
     * {@code minecraft:reset_chat}
     */
    public static final Key RESET_CHAT = Key.key("reset_chat");

    /**
     * {@code minecraft:resource_pack_pop}
     */
    public static final Key RESOURCE_PACK_POP = Key.key("resource_pack_pop");

    /**
     * {@code minecraft:resource_pack_push}
     */
    public static final Key RESOURCE_PACK_PUSH = Key.key("resource_pack_push");

    /**
     * {@code minecraft:select_known_packs}
     */
    public static final Key SELECT_KNOWN_PACKS = Key.key("select_known_packs");

    /**
     * {@code minecraft:server_links}
     */
    public static final Key SERVER_LINKS = Key.key("server_links");

    /**
     * {@code minecraft:show_dialog}
     */
    public static final Key SHOW_DIALOG = Key.key("show_dialog");

    /**
     * {@code minecraft:store_cookie}
     */
    public static final Key STORE_COOKIE = Key.key("store_cookie");

    /**
     * {@code minecraft:transfer}
     */
    public static final Key TRANSFER = Key.key("transfer");

    /**
     * {@code minecraft:update_enabled_features}
     */
    public static final Key UPDATE_ENABLED_FEATURES = Key.key("update_enabled_features");

    /**
     * {@code minecraft:update_tags}
     */
    public static final Key UPDATE_TAGS = Key.key("update_tags");

    private ConfigurationClientboundPackets() {
    }
}
