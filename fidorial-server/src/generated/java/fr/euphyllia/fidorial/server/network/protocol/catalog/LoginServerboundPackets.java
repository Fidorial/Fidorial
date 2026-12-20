package fr.euphyllia.fidorial.server.network.protocol.catalog;

import fr.fidorial.annotation.MinecraftData;
import net.kyori.adventure.key.Key;

/// Packet identifiers for the `login/serverbound` state/direction.
///
/// Generated from Mojang's packets report; do not edit.
@MinecraftData
public final class LoginServerboundPackets {
    /// `minecraft:cookie_response`
    public static final Key COOKIE_RESPONSE = Key.key("cookie_response");

    /// `minecraft:custom_query_answer`
    public static final Key CUSTOM_QUERY_ANSWER = Key.key("custom_query_answer");

    /// `minecraft:hello`
    public static final Key HELLO = Key.key("hello");

    /// `minecraft:key`
    public static final Key KEY = Key.key("key");

    /// `minecraft:login_acknowledged`
    public static final Key LOGIN_ACKNOWLEDGED = Key.key("login_acknowledged");

    /// `minecraft:options_applied`
    public static final Key OPTIONS_APPLIED = Key.key("options_applied");

    private LoginServerboundPackets() {
    }
}
