package fr.euphyllia.fidorial.server.network.protocol.catalog;

import fr.fidorial.annotation.MinecraftData;
import net.kyori.adventure.key.Key;

/// Packet identifiers for the `configuration/serverbound` state/direction.
///
/// Generated from Mojang's packets report; do not edit.
@MinecraftData
public final class ConfigurationServerboundPackets {
    /// `minecraft:accept_code_of_conduct`
    public static final Key ACCEPT_CODE_OF_CONDUCT = Key.key("accept_code_of_conduct");

    /// `minecraft:client_information`
    public static final Key CLIENT_INFORMATION = Key.key("client_information");

    /// `minecraft:cookie_response`
    public static final Key COOKIE_RESPONSE = Key.key("cookie_response");

    /// `minecraft:custom_click_action`
    public static final Key CUSTOM_CLICK_ACTION = Key.key("custom_click_action");

    /// `minecraft:custom_payload`
    public static final Key CUSTOM_PAYLOAD = Key.key("custom_payload");

    /// `minecraft:finish_configuration`
    public static final Key FINISH_CONFIGURATION = Key.key("finish_configuration");

    /// `minecraft:keep_alive`
    public static final Key KEEP_ALIVE = Key.key("keep_alive");

    /// `minecraft:pong`
    public static final Key PONG = Key.key("pong");

    /// `minecraft:resource_pack`
    public static final Key RESOURCE_PACK = Key.key("resource_pack");

    /// `minecraft:select_known_packs`
    public static final Key SELECT_KNOWN_PACKS = Key.key("select_known_packs");

    private ConfigurationServerboundPackets() {
    }
}
