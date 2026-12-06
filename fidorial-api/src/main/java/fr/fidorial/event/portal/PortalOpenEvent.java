package fr.fidorial.event.portal;

import fr.fidorial.entity.Entity;
import fr.fidorial.event.Cancellable;
import fr.fidorial.math.BlockPosition;
import fr.fidorial.world.portal.PortalEngine;
import fr.fidorial.world.portal.PortalFrame;
import org.jspecify.annotations.Nullable;

import java.util.List;

/**
 * Fired when a frame is about to open, before any block changed: an item or a block opening it, its
 * last block completed, or a plugin {@linkplain PortalEngine#open opening} it.
 *
 * <p>Cancelling it leaves every block as it is.</p>
 *
 * @since 0.1.0
 */
public interface PortalOpenEvent extends PortalEvent, Cancellable {

    /**
     * {@return the frame opening}
     *
     * @since 0.1.0
     */
    PortalFrame frame();

    /**
     * {@return where the blocks about to become portal blocks are}
     *
     * <p>The list cannot be modified.</p>
     *
     * @since 0.1.0
     */
    List<BlockPosition> blocks();

    /**
     * {@return the entity opening the frame}, {@code null} when none does
     *
     * @since 0.1.0
     */
    @Nullable Entity opener();
}
