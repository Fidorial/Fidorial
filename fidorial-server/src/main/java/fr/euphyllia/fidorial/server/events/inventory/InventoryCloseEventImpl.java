package fr.euphyllia.fidorial.server.events.inventory;

import com.google.common.base.Preconditions;
import fr.fidorial.entity.player.Player;
import fr.fidorial.event.inventory.InventoryCloseEvent;
import fr.fidorial.inventory.Container;
import fr.fidorial.math.BlockPosition;
import fr.fidorial.registry.TypedKey;
import fr.fidorial.registry.data.MenuType;
import net.kyori.adventure.text.Component;
import org.jspecify.annotations.Nullable;

public final class InventoryCloseEventImpl extends AbstractInventoryWindowEvent implements InventoryCloseEvent {

    private final Reason reason;

    public InventoryCloseEventImpl(final Player player, final TypedKey<MenuType> menuType, final Component title,
                                   final @Nullable BlockPosition blockPosition, final Container inventory,
                                   final Reason reason) {
        super(player, menuType, title, blockPosition, inventory);
        Preconditions.checkArgument(reason != null, "The reason the window closed must not be null");
        this.reason = reason;
    }

    @Override
    public Reason reason() {
        return reason;
    }
}
