package fr.euphyllia.fidorial.server.events.player;

import com.google.common.base.Preconditions;
import fr.fidorial.entity.player.Player;
import fr.fidorial.event.player.PlayerCloseInventoryEvent;
import fr.fidorial.inventory.Container;
import fr.fidorial.math.BlockPosition;
import fr.fidorial.registry.TypedKey;
import fr.fidorial.registry.data.MenuType;
import net.kyori.adventure.text.Component;
import org.jspecify.annotations.Nullable;

public final class PlayerCloseInventoryEventImpl extends AbstractPlayerWindowEvent implements PlayerCloseInventoryEvent {

    private final Reason reason;

    public PlayerCloseInventoryEventImpl(final Player player, final TypedKey<MenuType> menuType, final Component title,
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
