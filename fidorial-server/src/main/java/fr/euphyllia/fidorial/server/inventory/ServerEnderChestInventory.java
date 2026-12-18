package fr.euphyllia.fidorial.server.inventory;

import fr.fidorial.inventory.EnderChestInventory;

/**
 * The slots of a player's ender chest, which a plugin may open for another player.
 */
public final class ServerEnderChestInventory extends SharedContainer implements EnderChestInventory {

    private boolean retired;

    /**
     * Creates an empty ender chest.
     */
    public ServerEnderChestInventory() {
        super(SIZE);
    }

    /**
     * {@return a detached copy of {@code source}, slot for slot}
     *
     * @param source the ender chest to copy
     */
    public static ServerEnderChestInventory copyOf(final EnderChestInventory source) {
        final ServerEnderChestInventory copy = new ServerEnderChestInventory();
        final int slots = Math.min(SIZE, source.size());
        for (int slot = 0; slot < slots; slot++) {
            copy.set(slot, source.get(slot));
        }
        return copy;
    }

    /**
     * Retires the ender chest of a player leaving, before it is saved: the windows other players
     * have open on it close, and a click in them no longer changes it, so that what is saved is
     * what it holds.
     */
    public void retire() {
        synchronized (lock()) {
            retired = true;
        }
    }

    /**
     * {@return whether its player left, its windows closing}
     */
    boolean retired() {
        synchronized (lock()) {
            return retired;
        }
    }
}
