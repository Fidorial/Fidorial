package fr.fidorial.event.block;

import fr.fidorial.event.Cancellable;
import fr.fidorial.event.player.PlayerEvent;
import fr.fidorial.math.BlockPosition;
import fr.fidorial.world.World;
import fr.fidorial.world.block.BlockData;
import fr.fidorial.world.block.Blocks;
import org.jspecify.annotations.Nullable;

/// Fired when a player places a block, before the block is written to the world.
///
/// Cancelling the event leaves the world untouched and resyncs the position to the client.
///
/// @since 0.1.0
public interface BlockPlaceEvent extends PlayerEvent, Cancellable {

    /// {@return the world the block belongs to, that is the world of the player}
    ///
    /// @since 0.1.0
    World world();

    /// {@return the position of the block}
    ///
    /// @since 0.1.0
    BlockPosition position();

    /// {@return the network identifier of the block state about to be placed}
    ///
    /// @see #blockData()
    /// @since 0.1.0
    int stateId();

    /// Resolves the block state about to be placed.
    ///
    /// @return the block state, or `null` if [#stateId()] is unknown to the
    /// [block registry][Blocks#registry()]
    /// @since 0.1.0
    @Nullable BlockData blockData();
}
