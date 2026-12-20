package fr.euphyllia.fidorial.server.network.protocol.catalog;

import fr.fidorial.annotation.MinecraftData;
import net.kyori.adventure.key.Key;

/// Packet identifiers for the `status/serverbound` state/direction.
///
/// Generated from Mojang's packets report; do not edit.
@MinecraftData
public final class StatusServerboundPackets {
    /// `minecraft:ping_request`
    public static final Key PING_REQUEST = Key.key("ping_request");

    /// `minecraft:status_request`
    public static final Key STATUS_REQUEST = Key.key("status_request");

    private StatusServerboundPackets() {
    }
}
