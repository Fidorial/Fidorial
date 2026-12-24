package fr.euphyllia.fidorial.server.world.tick;

import fr.fidorial.math.BlockPosition;
import fr.fidorial.world.ChunkPos;

/// A block to look at again once a chunk nearby is loaded.
///
/// @param position where the block is
/// @param chunk    the chunk
/// @param missed   what the blocks of that chunk are to be told of then
public record WaitingBlock(BlockPosition position, ChunkPos chunk, Missed missed) {

    /// What a block did while a chunk nearby was not loaded, from the least to the most it makes the blocks of
    /// that chunk do.
    public enum Missed {

        /// Nothing: the block waits, as something there may power it.
        NOTHING,

        /// What it holds changed, for the comparators that read it.
        CONTENT,

        /// It changed.
        CHANGE
    }
}
