package fr.euphyllia.fidorial.server.entity.player;

import java.util.HashSet;
import java.util.Set;
import java.util.UUID;

/// The places of the server. A player holds one from its login to the close of its connection, whether
/// it plays or is still in its configuration: were only those playing counted, all those logging in at
/// once would find room.
public final class PlayerSlots {

    /// What comes of asking for a place.
    public enum Result {
        /// The place is held until it is [released][PlayerSlots#release(UUID)].
        HELD,
        /// Another session of the same player holds its place.
        ALREADY_HELD,
        /// Others hold every place.
        FULL
    }

    private final int limit;
    private final Set<UUID> held = new HashSet<>();

    /// @param limit how many players may hold a place at once
    public PlayerSlots(final int limit) {
        this.limit = limit;
    }

    /// Takes a place for a connection that has just logged in, atomically: of two connections asking for
    /// that of the same player, or for the last one left, the first one wins.
    ///
    /// @param uuid        the UUID of the authenticated profile
    /// @param beyondLimit `true` to find a place even in a full server, which counts as any other
    /// @return what came of it
    public synchronized Result take(final UUID uuid, final boolean beyondLimit) {
        if (held.contains(uuid)) {
            return Result.ALREADY_HELD;
        }
        if (!beyondLimit && held.size() >= limit) {
            return Result.FULL;
        }
        held.add(uuid);
        return Result.HELD;
    }

    /// {@return whether others hold every place}: a player holding one is not told the server is full, but
    /// that it is already connected
    ///
    /// @param uuid the UUID of the player asking
    public synchronized boolean isFullFor(final UUID uuid) {
        return held.size() >= limit && !held.contains(uuid);
    }

    /// Releases the place of a player, once its connection closed.
    ///
    /// @param uuid the UUID the place was taken for
    public synchronized void release(final UUID uuid) {
        held.remove(uuid);
    }
}
