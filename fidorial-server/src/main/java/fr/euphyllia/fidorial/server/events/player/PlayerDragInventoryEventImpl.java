package fr.euphyllia.fidorial.server.events.player;

import com.google.common.base.Preconditions;
import fr.fidorial.entity.player.Player;
import fr.fidorial.event.player.PlayerDragInventoryEvent;
import fr.fidorial.inventory.Container;
import fr.fidorial.inventory.DragType;
import fr.fidorial.item.ItemStack;

import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;

public final class PlayerDragInventoryEventImpl extends AbstractPlayerInventoryEvent implements PlayerDragInventoryEvent {

    private final DragType type;
    private final Map<Integer, ItemStack> newItems;
    private final Set<Integer> inventorySlots;
    private final ItemStack oldCursor;
    private final ItemStack cursor;
    private boolean cancelled;

    /**
     * @param newItems what each slot covered is about to hold, by slot of the window, in the order
     *                 of the drag
     */
    public PlayerDragInventoryEventImpl(final Player player, final Container inventory, final DragType type,
                                        final Map<Integer, ItemStack> newItems, final Set<Integer> inventorySlots,
                                        final ItemStack oldCursor, final ItemStack cursor) {
        super(player, inventory);
        Preconditions.checkArgument(type != null, "The type of the drag must not be null");
        Preconditions.checkArgument(newItems != null && !newItems.isEmpty(), "A drag covers slots");
        Preconditions.checkArgument(oldCursor != null && cursor != null, "The cursors must not be null, but empty");
        this.type = type;
        this.newItems = Collections.unmodifiableMap(new LinkedHashMap<>(newItems));
        this.inventorySlots = Set.copyOf(inventorySlots);
        this.oldCursor = oldCursor;
        this.cursor = cursor;
    }

    @Override
    public DragType type() {
        return type;
    }

    @Override
    public Map<Integer, ItemStack> newItems() {
        return newItems;
    }

    @Override
    public Set<Integer> inventorySlots() {
        return inventorySlots;
    }

    @Override
    public ItemStack oldCursor() {
        return oldCursor;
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
