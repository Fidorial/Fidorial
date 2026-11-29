package fr.euphyllia.fidorial.server.network.protocol.catalog;

import fr.fidorial.annotation.MinecraftData;
import net.kyori.adventure.key.Key;

/**
 * Packet identifiers for the {@code handshake/serverbound} state/direction.
 *
 * <p>Generated from Mojang's packets report; do not edit.</p>
 */
@MinecraftData
public final class HandshakeServerboundPackets {
    /**
     * {@code minecraft:intention}
     */
    public static final Key INTENTION = Key.key("intention");

    private HandshakeServerboundPackets() {
    }
}
