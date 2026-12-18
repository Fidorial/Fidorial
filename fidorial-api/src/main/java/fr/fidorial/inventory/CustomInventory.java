package fr.fidorial.inventory;

import fr.fidorial.Server;
import fr.fidorial.entity.player.Player;
import fr.fidorial.event.player.PlayerClickInventoryEvent;
import net.kyori.adventure.text.Component;
import org.jetbrains.annotations.Unmodifiable;

import java.util.Collection;

/**
 * An inventory of rows of nine slots made by a plugin through
 * {@link Server#createInventory(int, Component)}, which belongs to no block nor entity, such as a
 * menu or storage the plugin keeps itself.
 *
 * <p>{@link Player#openInventory(Container)} shows it in a window titled with its
 * {@linkplain #title() title}, to as many players as wanted at once: each sees the moves of the
 * others. Listeners tell its windows apart from the others by the
 * {@linkplain PlayerClickInventoryEvent#inventory() inventory} of the events, the very instance
 * that was opened. The server keeps nothing of it: a plugin saves what it holds where it likes.</p>
 *
 * <p>Its slots may be read and written from any thread, each call on its own; the server holds
 * them still while a player clicks in it.</p>
 *
 * @since 0.1.0
 */
public interface CustomInventory extends Container {

    /**
     * The slots of a row.
     *
     * @since 0.1.0
     */
    int ROW_SIZE = 9;

    /**
     * The most rows an inventory may have.
     *
     * @since 0.1.0
     */
    int MAX_ROWS = 6;

    /**
     * {@return how many rows of {@value #ROW_SIZE} slots it has, from {@code 1} to
     * {@value #MAX_ROWS}}
     *
     * @since 0.1.0
     */
    int rows();

    /**
     * {@return the title of its windows, unless they are opened with another one}
     *
     * @since 0.1.0
     */
    Component title();

    /**
     * {@return the players who have it open, at the time of the call}
     *
     * @since 0.1.0
     */
    @Unmodifiable
    Collection<? extends Player> viewers();
}
