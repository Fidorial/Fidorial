package fr.euphyllia.fidorial.server.events.inventory;

import fr.fidorial.entity.player.Player;
import fr.fidorial.event.inventory.InventoryOpenEvent;
import fr.fidorial.inventory.Container;
import fr.fidorial.math.BlockPosition;
import fr.fidorial.registry.TypedKey;
import fr.fidorial.registry.data.MenuType;
import net.kyori.adventure.text.Component;
import org.jspecify.annotations.Nullable;

public final class InventoryOpenEventImpl extends AbstractInventoryWindowEvent implements InventoryOpenEvent {

    private boolean cancelled;

    public InventoryOpenEventImpl(final Player player, final TypedKey<MenuType> menuType, final Component title,
                                  final @Nullable BlockPosition blockPosition, final Container inventory) {
        super(player, menuType, title, blockPosition, inventory);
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
