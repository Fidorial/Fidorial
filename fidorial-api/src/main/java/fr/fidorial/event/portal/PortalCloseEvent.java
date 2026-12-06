package fr.fidorial.event.portal;

import fr.fidorial.event.Cancellable;
import fr.fidorial.math.BlockPosition;
import fr.fidorial.world.portal.PortalEngine;
import org.jspecify.annotations.Nullable;

import java.util.List;

/**
 * Fired when a portal is about to close, before any of its blocks is removed: its frame no longer
 * stands, or a plugin {@linkplain PortalEngine#close closes} it.
 *
 * <p>Cancelling it keeps the portal blocks; a frame that no longer stands is looked at again the next
 * time a block next to them changes.</p>
 *
 * @since 0.1.0
 */
public interface PortalCloseEvent extends PortalEvent, Cancellable {

    /**
     * {@return where the portal blocks about to be removed are}
     *
     * <p>The list cannot be modified.</p>
     *
     * @since 0.1.0
     */
    List<BlockPosition> blocks();

    /**
     * {@return the block whose change closes the portal}, {@code null} when a plugin closes it
     *
     * @since 0.1.0
     */
    @Nullable BlockPosition cause();
}
