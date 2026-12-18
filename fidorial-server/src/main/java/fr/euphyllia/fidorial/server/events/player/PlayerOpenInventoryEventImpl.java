package fr.euphyllia.fidorial.server.events.player;

import fr.fidorial.entity.player.Player;
import fr.fidorial.event.player.PlayerOpenInventoryEvent;
import fr.fidorial.inventory.Container;
import fr.fidorial.math.BlockPosition;
import fr.fidorial.registry.TypedKey;
import fr.fidorial.registry.data.MenuType;
import net.kyori.adventure.text.Component;
import org.jspecify.annotations.Nullable;

public final class PlayerOpenInventoryEventImpl extends AbstractPlayerWindowEvent implements PlayerOpenInventoryEvent {

    private boolean cancelled;

    public PlayerOpenInventoryEventImpl(final Player player, final TypedKey<MenuType> menuType, final Component title,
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
