package fr.fidorial.event.player;

import fr.fidorial.math.BlockPosition;
import fr.fidorial.registry.TypedKey;
import fr.fidorial.registry.data.MenuType;
import net.kyori.adventure.text.Component;

import java.util.Optional;

/**
 * An event about a window opened on top of the player's inventory, the window as the client draws
 * it.
 *
 * @since 0.1.0
 */
public interface PlayerWindowEvent extends PlayerInventoryEvent {

    /**
     * {@return the kind of window the client draws, one of {@code MenuTypeKeys}}
     *
     * @since 0.1.0
     */
    TypedKey<MenuType> menuType();

    /**
     * {@return the title shown at the top of the window}
     *
     * @since 0.1.0
     */
    Component title();

    /**
     * {@return the block the window is opened on, empty when it belongs to no block}
     *
     * @since 0.1.0
     */
    Optional<BlockPosition> blockPosition();
}
