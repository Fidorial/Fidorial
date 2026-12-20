package fr.euphyllia.fidorial.server.network.protocol.catalog;

import fr.fidorial.annotation.MinecraftData;
import net.kyori.adventure.key.Key;

/// Packet identifiers for the `status/clientbound` state/direction.
///
/// Generated from Mojang's packets report; do not edit.
@MinecraftData
public final class StatusClientboundPackets {
    /// `minecraft:pong_response`
    public static final Key PONG_RESPONSE = Key.key("pong_response");

    /// `minecraft:status_response`
    public static final Key STATUS_RESPONSE = Key.key("status_response");

    private StatusClientboundPackets() {
    }
}
