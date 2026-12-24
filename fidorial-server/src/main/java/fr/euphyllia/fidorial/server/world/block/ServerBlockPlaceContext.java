package fr.euphyllia.fidorial.server.world.block;

import fr.fidorial.math.BlockPosition;
import fr.fidorial.math.Location;
import fr.fidorial.world.BlockFace;
import fr.fidorial.world.block.BlockGetter;
import fr.fidorial.world.block.BlockPlaceContext;

/// Where and how a player is placing a block, as the server hands it to the behaviour of the block.
///
/// @param pos         the position the block is placed at
/// @param clickedFace the face of the neighbouring block the player clicked
/// @param placer      the location and orientation of the player
/// @param world       read access to the surrounding blocks
/// @param cursorX     where the block was clicked along the X axis, from `0` to `1`
/// @param cursorY     the height of the click on the clicked face, from `0` to `1`
/// @param cursorZ     where the block was clicked along the Z axis, from `0` to `1`
/// @param sneaking    whether the player sneaks
public record ServerBlockPlaceContext(BlockPosition pos, BlockFace clickedFace, Location placer, BlockGetter world,
                                      float cursorX, float cursorY, float cursorZ, boolean sneaking) implements BlockPlaceContext {

    /// Places a block as a click in the middle of a side does, at a given height.
    public ServerBlockPlaceContext(final BlockPosition pos, final BlockFace clickedFace, final Location placer,
                                   final BlockGetter world, final float cursorY, final boolean sneaking) {
        this(pos, clickedFace, placer, world, 0.5f, cursorY, 0.5f, sneaking);
    }
}
