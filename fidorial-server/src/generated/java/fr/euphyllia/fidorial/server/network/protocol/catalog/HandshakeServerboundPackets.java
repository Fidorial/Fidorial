package fr.euphyllia.fidorial.server.network.protocol.catalog;

import fr.fidorial.annotation.MinecraftData;
import net.kyori.adventure.key.Key;

/// Packet identifiers for the `handshake/serverbound` state/direction.
///
/// Generated from Mojang's packets report; do not edit.
@MinecraftData
public final class HandshakeServerboundPackets {
    /// `minecraft:intention`
    public static final Key INTENTION = Key.key("intention");

    private HandshakeServerboundPackets() {
    }
}
