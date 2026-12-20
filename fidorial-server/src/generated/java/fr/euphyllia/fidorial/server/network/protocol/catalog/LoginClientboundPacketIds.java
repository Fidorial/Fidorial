package fr.euphyllia.fidorial.server.network.protocol.catalog;

import fr.fidorial.annotation.MinecraftData;
import it.unimi.dsi.fastutil.objects.Object2IntMap;
import it.unimi.dsi.fastutil.objects.Object2IntOpenHashMap;
import net.kyori.adventure.key.Key;

/// Network IDs for the `login/clientbound` state/direction.
///
/// Generated from Mojang's packets report; do not edit.
@MinecraftData
public interface LoginClientboundPacketIds {
    /// Returned by [#id(Key)] when the identifier is unknown.
    int UNKNOWN = -1;

    /// `minecraft:apply_options`
    int APPLY_OPTIONS_ID = 6;

    /// `minecraft:cookie_request`
    int COOKIE_REQUEST_ID = 5;

    /// `minecraft:custom_query`
    int CUSTOM_QUERY_ID = 4;

    /// `minecraft:key`
    int KEY_ID = 1;

    /// `minecraft:login_disconnect`
    int LOGIN_DISCONNECT_ID = 0;

    /// `minecraft:login_finished`
    int LOGIN_FINISHED_ID = 2;

    /// `minecraft:setup_compression`
    int SETUP_COMPRESSION_ID = 3;

    /// Identifier to protocol ID lookup table.
    Object2IntMap<Key> BY_IDENTIFIER = new Object2IntOpenHashMap<>(
        new Key[] {
            Key.key("apply_options"),
            Key.key("cookie_request"),
            Key.key("custom_query"),
            Key.key("key"),
            Key.key("login_disconnect"),
            Key.key("login_finished"),
            Key.key("setup_compression")
        },
        new int[] {
            APPLY_OPTIONS_ID,
            COOKIE_REQUEST_ID,
            CUSTOM_QUERY_ID,
            KEY_ID,
            LOGIN_DISCONNECT_ID,
            LOGIN_FINISHED_ID,
            SETUP_COMPRESSION_ID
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
