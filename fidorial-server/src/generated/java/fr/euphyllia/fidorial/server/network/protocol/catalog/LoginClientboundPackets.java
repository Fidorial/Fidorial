package fr.euphyllia.fidorial.server.network.protocol.catalog;

import fr.fidorial.annotation.MinecraftData;
import net.kyori.adventure.key.Key;

/// Packet identifiers for the `login/clientbound` state/direction.
///
/// Generated from Mojang's packets report; do not edit.
@MinecraftData
public final class LoginClientboundPackets {
    /// `minecraft:apply_options`
    public static final Key APPLY_OPTIONS = Key.key("apply_options");

    /// `minecraft:cookie_request`
    public static final Key COOKIE_REQUEST = Key.key("cookie_request");

    /// `minecraft:custom_query`
    public static final Key CUSTOM_QUERY = Key.key("custom_query");

    /// `minecraft:key`
    public static final Key KEY = Key.key("key");

    /// `minecraft:login_disconnect`
    public static final Key LOGIN_DISCONNECT = Key.key("login_disconnect");

    /// `minecraft:login_finished`
    public static final Key LOGIN_FINISHED = Key.key("login_finished");

    /// `minecraft:setup_compression`
    public static final Key SETUP_COMPRESSION = Key.key("setup_compression");

    private LoginClientboundPackets() {
    }
}
