package fr.euphyllia.fidorial.server.network.protocol.catalog;

import fr.fidorial.annotation.MinecraftData;
import it.unimi.dsi.fastutil.objects.Object2IntMap;
import it.unimi.dsi.fastutil.objects.Object2IntOpenHashMap;
import net.kyori.adventure.key.Key;

/// Network IDs for the `handshake/serverbound` state/direction.
///
/// Generated from Mojang's packets report; do not edit.
@MinecraftData
public interface HandshakeServerboundPacketIds {
    /// Returned by [#id(Key)] when the identifier is unknown.
    int UNKNOWN = -1;

    /// `minecraft:intention`
    int INTENTION_ID = 0;

    /// Identifier to protocol ID lookup table.
    Object2IntMap<Key> BY_IDENTIFIER = new Object2IntOpenHashMap<>(
        new Key[] {
            Key.key("intention")
        },
        new int[] {
            INTENTION_ID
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
