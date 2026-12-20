package fr.euphyllia.fidorial.server.events.player;

import fr.fidorial.entity.player.Player;
import fr.fidorial.event.player.PlayerItemHeldEvent;

public final class PlayerItemHeldEventImpl implements PlayerItemHeldEvent {

    private final Player player;

    private final int previousSlot;

    private final int newSlot;

    private boolean cancelled;

    public PlayerItemHeldEventImpl(final Player player, final int previousSlot, final int newSlot) {
        this.player = player;
        this.previousSlot = previousSlot;
        this.newSlot = newSlot;
    }

    @Override
    public Player player() {
        return player;
    }

    @Override
    public int previousSlot() {
        return previousSlot;
    }

    @Override
    public int newSlot() {
        return newSlot;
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
