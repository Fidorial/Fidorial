package fr.euphyllia.fidorial.server.events.player;

import com.google.common.base.Preconditions;
import fr.fidorial.entity.player.Player;
import fr.fidorial.event.player.PlayerClickInventoryEvent;
import fr.fidorial.inventory.ClickType;
import fr.fidorial.inventory.Container;
import fr.fidorial.item.ItemStack;
import org.jspecify.annotations.Nullable;

import java.util.Optional;

public final class PlayerClickInventoryEventImpl extends AbstractPlayerInventoryEvent implements PlayerClickInventoryEvent {

    private final int rawSlot;
    private final @Nullable Container clickedInventory;
    private final int slot;
    private final ClickType click;
    private final int hotbarButton;
    private final ItemStack currentItem;
    private final ItemStack cursor;
    private boolean cancelled;

    /**
     * @param clickedInventory the inventory of the slot clicked, {@code null} when it belongs to none
     * @param slot             the slot in {@code clickedInventory}, {@code -1} when it is {@code null}
     */
    public PlayerClickInventoryEventImpl(final Player player, final Container inventory, final int rawSlot,
                                         final @Nullable Container clickedInventory, final int slot,
                                         final ClickType click, final int hotbarButton, final ItemStack currentItem,
                                         final ItemStack cursor) {
        super(player, inventory);
        Preconditions.checkArgument(click != null, "The click must not be null");
        Preconditions.checkArgument(currentItem != null && cursor != null, "The stacks must not be null, but empty");
        Preconditions.checkArgument((clickedInventory == null) == (slot == -1),
                "A slot clicked belongs to an inventory, or is -1 without one, not %s", slot);
        this.rawSlot = rawSlot;
        this.clickedInventory = clickedInventory;
        this.slot = slot;
        this.click = click;
        this.hotbarButton = hotbarButton;
        this.currentItem = currentItem;
        this.cursor = cursor;
    }

    @Override
    public int rawSlot() {
        return rawSlot;
    }

    @Override
    public Optional<Container> clickedInventory() {
        return Optional.ofNullable(clickedInventory);
    }

    @Override
    public int slot() {
        return slot;
    }

    @Override
    public ClickType click() {
        return click;
    }

    @Override
    public int hotbarButton() {
        return hotbarButton;
    }

    @Override
    public ItemStack currentItem() {
        return currentItem;
    }

    @Override
    public ItemStack cursor() {
        return cursor;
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
