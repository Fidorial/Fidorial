package fr.fidorial.event.portal;

import fr.fidorial.entity.Entity;
import fr.fidorial.event.Cancellable;
import fr.fidorial.math.BlockPosition;
import fr.fidorial.world.portal.PortalFrame;
import org.jspecify.annotations.Nullable;

import java.util.List;

/**
 * Fired when what an entity needs to come out of a portal is about to be built, before any block
 * changed: a portal when none stands near the point it aims at, a platform under the point it comes
 * out at. {@link #world()} is the world the entity goes to. Only fired when a block has to change.
 *
 * <p>Cancelling it leaves every block as it is. An entity that needed a portal does not travel; one
 * that only needed a platform comes out all the same.</p>
 *
 * @since 0.1.0
 */
public interface PortalExitCreateEvent extends PortalEvent, Cancellable {

    /**
     * {@return the portal about to be built}, {@code null} when only a platform is
     *
     * @since 0.1.0
     */
    @Nullable PortalFrame portal();

    /**
     * {@return where the blocks about to change are}: the platform and the room above it, then the
     * frame and the portal blocks of a portal
     *
     * <p>The list cannot be modified.</p>
     *
     * @since 0.1.0
     */
    List<BlockPosition> blocks();

    /**
     * {@return the entity it is built for}, {@code null} for none
     *
     * @since 0.1.0
     */
    @Nullable Entity entity();
}
