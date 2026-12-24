package fr.euphyllia.fidorial.server.world.block.redstone;

import fr.euphyllia.fidorial.server.world.redstone.RedstoneEvents;
import fr.fidorial.math.BlockPosition;
import fr.fidorial.registry.TypedKey;
import fr.fidorial.world.block.BlockData;
import fr.fidorial.world.block.BlockProperties;
import fr.fidorial.world.block.BlockType;
import fr.fidorial.world.redstone.RedstoneWorld;

/// What the blocks whose state tells whether they get a signal share: they do something of it at once, as it
/// comes and as it goes.
abstract class PoweredBlock extends RedstoneBlock {

    PoweredBlock(final TypedKey<BlockType> key) {
        super(key);
    }

    /// {@return {@code true} if a signal reaches the block}
    boolean isReached(final RedstoneWorld world, final BlockPosition position, final BlockData state) {
        return world.hasNeighborSignal(position);
    }

    /// Called as the signal of the block came or went, unless a listener refused it: the block takes note of it.
    ///
    /// @param powered whether the block gets a signal now
    abstract void switched(RedstoneWorld world, BlockPosition position, BlockData state, boolean powered);

    @Override
    public final void neighborChanged(final RedstoneWorld world, final BlockPosition position, final BlockData state,
                                      final TypedKey<BlockType> source) {
        final boolean powered = isReached(world, position, state);
        if (powered != state.get(BlockProperties.POWERED) && RedstoneEvents.input(world.world(), position, state, powered)) {
            switched(world, position, state, powered);
        }
    }
}
