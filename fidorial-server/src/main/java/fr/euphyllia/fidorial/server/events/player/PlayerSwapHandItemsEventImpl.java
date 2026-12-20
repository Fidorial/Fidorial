package fr.euphyllia.fidorial.server.events.player;

import fr.fidorial.entity.player.Player;
import fr.fidorial.event.player.PlayerSwapHandItemsEvent;
import fr.fidorial.item.ItemStack;

public final class PlayerSwapHandItemsEventImpl implements PlayerSwapHandItemsEvent {

    private final Player player;

    private final ItemStack mainHand;

    private final ItemStack offHand;

    private boolean cancelled;

    public PlayerSwapHandItemsEventImpl(final Player player, final ItemStack mainHand, final ItemStack offHand) {
        this.player = player;
        this.mainHand = mainHand;
        this.offHand = offHand;
    }

    @Override
    public Player player() {
        return player;
    }

    @Override
    public ItemStack mainHand() {
        return mainHand;
    }

    @Override
    public ItemStack offHand() {
        return offHand;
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
