package fr.euphyllia.fidorial.server.events.block;

import com.google.common.base.Preconditions;
import fr.fidorial.event.block.BlockDispenseEvent;
import fr.fidorial.inventory.DispenserInventory;
import fr.fidorial.item.ItemStack;
import fr.fidorial.math.BlockPosition;
import fr.fidorial.world.World;

public final class BlockDispenseEventImpl implements BlockDispenseEvent {

    private final DispenserInventory dispenser;
    private final int slot;
    private final ItemStack item;
    private boolean cancelled;

    /**
     * @param dispenser the dispenser or the dropper about to act
     * @param slot      the slot the item is taken from
     * @param item      the stack of that slot
     */
    public BlockDispenseEventImpl(final DispenserInventory dispenser, final int slot, final ItemStack item) {
        Preconditions.checkArgument(dispenser != null, "The block of a dispense event must not be null");
        Preconditions.checkArgument(slot >= 0 && slot < dispenser.size(),
                "The block at %s dispenses out of one of its %s slots, not out of slot %s",
                dispenser.position(), dispenser.size(), slot);
        Preconditions.checkArgument(item != null && !item.isEmpty(), "The block at %s dispenses an item, not none",
                dispenser.position());
        this.dispenser = dispenser;
        this.slot = slot;
        this.item = item;
    }

    @Override
    public World world() {
        return dispenser.world();
    }

    @Override
    public BlockPosition position() {
        return dispenser.position();
    }

    @Override
    public DispenserInventory dispenser() {
        return dispenser;
    }

    @Override
    public int slot() {
        return slot;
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
