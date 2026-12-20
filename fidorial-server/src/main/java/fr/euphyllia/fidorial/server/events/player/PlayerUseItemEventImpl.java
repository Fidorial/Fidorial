package fr.euphyllia.fidorial.server.events.player;

import fr.fidorial.entity.player.Player;
import fr.fidorial.event.player.PlayerUseItemEvent;
import fr.fidorial.inventory.EquipmentSlotGroup;
import fr.fidorial.item.ItemStack;

public final class PlayerUseItemEventImpl implements PlayerUseItemEvent {

    private final Player player;

    private final EquipmentSlotGroup hand;

    private final ItemStack item;

    private boolean cancelled;

    public PlayerUseItemEventImpl(final Player player, final EquipmentSlotGroup hand, final ItemStack item) {
        this.player = player;
        this.hand = hand;
        this.item = item;
    }

    @Override
    public Player player() {
        return player;
    }

    @Override
    public EquipmentSlotGroup hand() {
        return hand;
    }

    @Override
    public ItemStack item() {
        return item;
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
