package fr.euphyllia.fidorial.server.world.block.redstone;

import fr.fidorial.math.BlockPosition;
import fr.fidorial.registry.TypedKey;
import fr.fidorial.world.BlockFace;
import fr.fidorial.world.block.BlockData;
import fr.fidorial.world.block.BlockPlaceContext;
import fr.fidorial.world.block.BlockType;
import fr.fidorial.world.block.data.Directional;
import fr.fidorial.world.block.data.type.Comparator;
import fr.fidorial.world.block.data.type.Repeater;
import fr.fidorial.world.redstone.RedstoneWorld;
import fr.fidorial.world.redstone.SignalGetter;
import fr.fidorial.world.redstone.SupportType;
import org.jspecify.annotations.Nullable;

/// What the repeater and the comparator share: they lie on a block, take a signal from behind and give one
/// in front, powering that block through.
///
/// Their `facing` points to their input, towards the player who placed them.
abstract class DiodeBlock extends SignalBlock {

    DiodeBlock(final TypedKey<BlockType> key) {
        super(key);
    }

    /// {@return the signal the block gives in front of it}
    abstract int output(SignalGetter world, BlockPosition position, BlockData state);

    /// Looks at the inputs, and schedules a tick when what the block gives no longer matches them.
    abstract void checkInputs(RedstoneWorld world, BlockPosition position, BlockData state);

    @Override
    public @Nullable BlockData placementState(final BlockPlaceContext context) {
        return isHeld(redstone(context), context.pos(), BlockFace.DOWN, SupportType.RIGID)
                ? super.placementState(context)
                : null;
    }

    @Override
    public final int signal(final SignalGetter world, final BlockPosition position, final BlockData state, final BlockFace direction) {
        return state instanceof final Directional diode && diode.getFacing() == direction ? output(world, position, state) : 0;
    }

    @Override
    public final int directSignal(final SignalGetter world, final BlockPosition position, final BlockData state, final BlockFace direction) {
        return signal(world, position, state, direction);
    }

    /// Tells the block in front when the output may have changed, and looks at the inputs of a block just
    /// placed.
    @Override
    public void onPlace(final RedstoneWorld world, final BlockPosition position, final BlockData state, final BlockData previous) {
        final boolean placed = isPutDown(state, previous);
        if (state instanceof final Directional diode && (placed ? output(world, position, state) > 0 : outputChanged(state, previous))) {
            tellFront(world, position, diode.getFacing().opposite());
        }
        if (placed) {
            checkInputs(world, position, state);
        }
    }

    /// {@return {@code true} if turning from one state into the other changed what the block gives}
    abstract boolean outputChanged(BlockData state, BlockData previous);

    @Override
    public void onRemoved(final RedstoneWorld world, final BlockPosition position, final BlockData state) {
        if (state instanceof final Directional diode) {
            tellFront(world, position, diode.getFacing().opposite());
        }
    }

    @Override
    public final void neighborChanged(final RedstoneWorld world, final BlockPosition position, final BlockData state,
                                      final TypedKey<BlockType> source) {
        checkInputs(world, position, state);
    }

    @Override
    public BlockData updateShape(final RedstoneWorld world, final BlockPosition position, final BlockData state,
                                 final BlockFace direction, final BlockData neighbor) {
        return whileHeld(world, position, state, direction, BlockFace.DOWN, SupportType.RIGID);
    }

    /// {@return {@code true} if the block gives its signal to another repeater or comparator, whether from
    /// behind or from a side}: one facing it, output against output, does not count
    static boolean feedsDiode(final SignalGetter world, final BlockPosition position, final Directional diode) {
        final BlockData front = world.blockAt(position.relative(diode.getFacing().opposite()));
        return (front instanceof Repeater || front instanceof Comparator)
                && ((Directional) front).getFacing() != diode.getFacing().opposite();
    }
}
