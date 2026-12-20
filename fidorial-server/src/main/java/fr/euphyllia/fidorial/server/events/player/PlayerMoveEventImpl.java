package fr.euphyllia.fidorial.server.events.player;

import fr.fidorial.entity.player.Player;
import fr.fidorial.event.player.PlayerMoveEvent;
import fr.fidorial.math.Location;

public final class PlayerMoveEventImpl implements PlayerMoveEvent {

    private final Player player;

    private final Location from;

    private final Location to;

    private boolean cancelled;

    public PlayerMoveEventImpl(final Player player, final Location from, final Location to) {
        this.player = player;
        this.from = from;
        this.to = to;
    }

    @Override
    public Player player() {
        return player;
    }

    @Override
    public Location from() {
        return from;
    }

    @Override
    public Location to() {
        return to;
    }

    @Override
    public boolean isCancelled() {
        return cancelled;
    }

    @Override
    public void setCancelled(final boolean cancelled) {
        this.cancelled = cancelled;
    }
}
