package fr.fidorial.event.portal;

import fr.fidorial.entity.Entity;
import fr.fidorial.event.Cancellable;
import fr.fidorial.math.BlockPosition;
import org.jspecify.annotations.Nullable;

/// Fired when a block of a frame is about to be completed, before it changed: an item the type of the
/// portal fills its frames with used on it.
///
/// Cancelling it leaves the block as it is, and the item in the hand of the player. When the block
/// completes its frame, a [PortalOpenEvent] follows.
///
/// @since 0.1.0
public interface PortalFrameFillEvent extends PortalEvent, Cancellable {

    /// {@return where the block is}
    ///
    /// @since 0.1.0
    BlockPosition position();

    /// {@return the entity completing it}, `null` when none does
    ///
    /// @since 0.1.0
    @Nullable Entity entity();
}
