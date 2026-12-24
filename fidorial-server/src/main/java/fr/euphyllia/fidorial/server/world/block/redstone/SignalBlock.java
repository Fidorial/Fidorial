package fr.euphyllia.fidorial.server.world.block.redstone;

import fr.euphyllia.fidorial.server.world.redstone.RedstoneEvents;
import fr.fidorial.math.BlockPosition;
import fr.fidorial.registry.TypedKey;
import fr.fidorial.world.BlockFace;
import fr.fidorial.world.block.BlockData;
import fr.fidorial.world.block.BlockType;
import fr.fidorial.world.block.data.Powerable;
import fr.fidorial.world.redstone.RedstoneWorld;

/// What the blocks that give a signal share: how they turn on and off, and tell those they power of it.
abstract class SignalBlock extends RedstoneBlock {

    SignalBlock(final TypedKey<BlockType> key) {
        super(key);
    }

    @Override
    public final boolean isSignalSource(final BlockData state) {
        return true;
    }

    /// Turns the block on or off, unless a listener refuses it, and tells those it powers.
    ///
    /// @param through the side of the block it powers through
    /// @return `false` if it stays as it is
    final boolean turn(final RedstoneWorld world, final BlockPosition position, final Powerable state, final boolean on,
                       final BlockFace through) {
        if (!RedstoneEvents.output(world.world(), position, state, on)
                || !world.setBlock(position, state.withPowered(on), RedstoneWorld.Update.SHAPES)) {
            return false;
        }
        tellThrough(world, position, through);
        return true;
    }

    /// Tells the neighbours of the block that its signal changed, then those of the block it powers through:
    /// the one a lever hangs on, the one under a pressure plate.
    ///
    /// @param through the side of the block it powers through
    final void tellThrough(final RedstoneWorld world, final BlockPosition position, final BlockFace through) {
        world.updateNeighbors(position, key());
        world.updateNeighbors(position.relative(through), key());
    }

    /// Tells the block this one points at that its signal changed, then the other neighbours of that block: what
    /// a repeater, a comparator or an observer powers.
    ///
    /// @param front the side its signal comes out of
    final void tellFront(final RedstoneWorld world, final BlockPosition position, final BlockFace front) {
        final BlockPosition target = position.relative(front);
        world.neighborChanged(target, key());
        world.updateNeighborsExcept(target, key(), front.opposite());
    }
}
