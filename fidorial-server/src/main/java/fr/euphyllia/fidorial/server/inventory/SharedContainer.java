package fr.euphyllia.fidorial.server.inventory;

import fr.euphyllia.fidorial.server.world.BlockEntityLocks;
import fr.fidorial.item.ItemStack;
import org.jspecify.annotations.Nullable;

/**
 * A {@link SimpleContainer} players look into from their own threads, such as an inventory of a
 * plugin or an ender chest opened for another player.
 *
 * <p>Each call holds the lock the {@linkplain BlockEntityLocks#index(Object) container takes},
 * and so does a click in it, through {@link BlockEntityInventory#atomically}.</p>
 */
public class SharedContainer extends SimpleContainer {

    private final int lockIndex;
    private final Object lock;

    /**
     * Creates an empty container.
     *
     * @param size the number of slots
     */
    public SharedContainer(final int size) {
        super(size);
        this.lockIndex = BlockEntityLocks.index(this);
        this.lock = BlockEntityLocks.lock(lockIndex);
    }

    /**
     * {@return the index of the lock it takes, for {@link BlockEntityInventory#atomically}}
     */
    final int lockIndex() {
        return lockIndex;
    }

    /**
     * {@return the lock it takes}
     */
    protected final Object lock() {
        return lock;
    }

    @Override
    public ItemStack get(final int slot) {
        synchronized (lock) {
            return super.get(slot);
        }
    }

    @Override
    public void set(final int slot, final @Nullable ItemStack stack) {
        synchronized (lock) {
            super.set(slot, stack);
        }
    }

    @Override
    public void clear() {
        synchronized (lock) {
            super.clear();
        }
    }

    @Override
    public boolean isEmpty() {
        synchronized (lock) {
            return super.isEmpty();
        }
    }

    @Override
    public ItemStack[] contents() {
        synchronized (lock) {
            return super.contents();
        }
    }

    /**
     * Replaces every slot at once, as one step for the players looking into it.
     */
    @Override
    public void setContents(final @Nullable ItemStack[] contents) {
        synchronized (lock) {
            super.setContents(contents);
        }
    }
}
