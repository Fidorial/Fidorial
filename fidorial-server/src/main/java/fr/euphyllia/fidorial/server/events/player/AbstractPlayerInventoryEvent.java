package fr.euphyllia.fidorial.server.events.player;

import com.google.common.base.Preconditions;
import fr.fidorial.entity.player.Player;
import fr.fidorial.event.player.PlayerInventoryEvent;
import fr.fidorial.inventory.Container;

/**
 * What every event of the server about the window a player has open holds: the player, and what
 * the window shows above their inventory.
 */
abstract class AbstractPlayerInventoryEvent implements PlayerInventoryEvent {

    private final Player player;
    private final Container inventory;

    AbstractPlayerInventoryEvent(final Player player, final Container inventory) {
        Preconditions.checkArgument(player != null, "The player of the window must not be null");
        Preconditions.checkArgument(inventory != null, "The inventory shown must not be null");
        this.player = player;
        this.inventory = inventory;
    }

    @Override
    public final Player player() {
        return player;
    }

    @Override
    public final Container inventory() {
        return inventory;
    }
}
