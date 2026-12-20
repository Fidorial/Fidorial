package fr.euphyllia.fidorial.server.events.inventory;

import com.google.common.base.Preconditions;
import fr.fidorial.entity.player.Player;
import fr.fidorial.event.inventory.InventoryWindowEvent;
import fr.fidorial.inventory.Container;
import fr.fidorial.math.BlockPosition;
import fr.fidorial.registry.TypedKey;
import fr.fidorial.registry.data.MenuType;
import net.kyori.adventure.text.Component;
import org.jspecify.annotations.Nullable;

import java.util.Optional;

/// What every event of the server about a window opened on top of a player's inventory holds: the
/// window as the client draws it, besides what it shows.
abstract class AbstractInventoryWindowEvent extends AbstractInventoryEvent implements InventoryWindowEvent {

    private final TypedKey<MenuType> menuType;
    private final Component title;
    private final @Nullable BlockPosition blockPosition;

    AbstractInventoryWindowEvent(final Player player, final TypedKey<MenuType> menuType, final Component title,
                                 final @Nullable BlockPosition blockPosition, final Container inventory) {
        super(player, inventory);
        Preconditions.checkArgument(menuType != null, "The menu type must not be null");
        Preconditions.checkArgument(title != null, "The title must not be null");
        this.menuType = menuType;
        this.title = title;
        this.blockPosition = blockPosition;
    }

    @Override
    public final TypedKey<MenuType> menuType() {
        return menuType;
    }

    @Override
    public final Component title() {
        return title;
    }

    @Override
    public final Optional<BlockPosition> blockPosition() {
        return Optional.ofNullable(blockPosition);
    }
}
