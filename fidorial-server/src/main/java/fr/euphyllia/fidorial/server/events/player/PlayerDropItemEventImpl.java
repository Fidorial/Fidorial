package fr.euphyllia.fidorial.server.events.player;

import fr.fidorial.entity.player.Player;
import fr.fidorial.event.player.PlayerDropItemEvent;
import fr.fidorial.item.ItemStack;

public final class PlayerDropItemEventImpl implements PlayerDropItemEvent {

    private final Player player;

    private final ItemStack item;

    private final boolean wholeStack;

    private boolean cancelled;

    public PlayerDropItemEventImpl(final Player player, final ItemStack item, final boolean wholeStack) {
        this.player = player;
        this.item = item;
        this.wholeStack = wholeStack;
    }

    @Override
    public Player player() {
        return player;
    }

    @Override
    public ItemStack item() {
        return item;
    }

    @Override
    public boolean wholeStack() {
        return wholeStack;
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
