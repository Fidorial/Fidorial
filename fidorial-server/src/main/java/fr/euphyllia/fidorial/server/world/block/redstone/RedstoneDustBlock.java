package fr.euphyllia.fidorial.server.world.block.redstone;

import fr.euphyllia.fidorial.server.world.block.redstone.alternatecurrent.WireHandler;
import fr.fidorial.entity.player.Player;
import fr.fidorial.math.BlockPosition;
import fr.fidorial.registry.TypedKey;
import fr.fidorial.registry.keys.BlockTypeKeys;
import fr.fidorial.world.BlockFace;
import fr.fidorial.world.block.BlockData;
import fr.fidorial.world.block.BlockPlaceContext;
import fr.fidorial.world.block.BlockType;
import fr.fidorial.world.block.data.type.RedstoneWire;
import fr.fidorial.world.block.data.type.RedstoneWire.Connection;
import fr.fidorial.world.redstone.RedstoneBehaviour;
import fr.fidorial.world.redstone.RedstoneWorld;
import fr.fidorial.world.redstone.SignalGetter;
import fr.fidorial.world.redstone.SupportType;
import org.jspecify.annotations.Nullable;

/// Redstone dust: it carries a signal that loses one per block, as [WireHandler] works out.
///
/// It points to the dust, the power components, the repeaters and the comparators around it. With one
/// of them, it runs in a line from it to the other side; with none, it is a cross, which a player using it
/// turns into a dot and back. It gives its power to the block it lies on and to those it points at: a
/// conductor is only weakly powered by it. It goes when the block under it does.
///
/// Source: [Redstone Dust](https://minecraft.wiki/w/Redstone_Dust).
public final class RedstoneDustBlock extends SignalBlock {

    public static final RedstoneDustBlock INSTANCE = new RedstoneDustBlock();

    private RedstoneDustBlock() {
        super(BlockTypeKeys.REDSTONE_WIRE);
    }

    @Override
    public @Nullable BlockData placementState(final BlockPlaceContext context) {
        final RedstoneWorld world = redstone(context);
        if (!canLieAt(world, context.pos()) || !(type().defaultData() instanceof final RedstoneWire wire)) {
            return null;
        }
        return shaped(world, context.pos(), pointingEverywhere(wire, Connection.SIDE));
    }

    /// {@return {@code true} if dust can lie at a position}: on a block whose top is full, or on a hopper
    private static boolean canLieAt(final SignalGetter world, final BlockPosition position) {
        final BlockPosition below = position.relative(BlockFace.DOWN);
        final BlockData support = world.blockAt(below);
        return support != null && (support.key().equals(BlockTypeKeys.HOPPER)
                || world.isFaceSturdy(below, BlockFace.UP, SupportType.FULL));
    }

    /// Turns a cross into a dot, and a dot into a cross. Dust that points at something keeps its shape.
    @Override
    public boolean use(final Player player, final BlockPosition position, final BlockData data) {
        if (!mayBuild(player) || !(data instanceof final RedstoneWire wire)) {
            return false;
        }
        final RedstoneWorld world = redstone(player.world());
        for (final BlockFace side : BlockFace.HORIZONTAL) {
            if (connection(world, position, side).isConnected()) {
                return false;
            }
        }
        final RedstoneWire turned = pointingEverywhere(wire, isDot(wire) ? Connection.SIDE : Connection.NONE);
        if (world.setBlock(position, turned, RedstoneWorld.Update.SHAPES)) {
            tellAll(world, position);
        }
        return true;
    }

    @Override
    public boolean powersWeakly(final BlockData state) {
        return true;
    }

    /// Dust connects to dust by its own rules, whatever the height.
    @Override
    public boolean connectsToWire(final SignalGetter world, final BlockPosition position, final BlockData state,
                                  final @Nullable BlockFace direction) {
        return true;
    }

    /// The power of the dust, for the block under it and those it points at.
    @Override
    public int signal(final SignalGetter world, final BlockPosition position, final BlockData state, final BlockFace direction) {
        if (!(state instanceof final RedstoneWire wire) || direction == BlockFace.DOWN) {
            return 0; // nothing for the block above
        }
        return direction == BlockFace.UP || wire.getConnection(direction.opposite()).isConnected() ? wire.getPower() : 0;
    }

    @Override
    public int directSignal(final SignalGetter world, final BlockPosition position, final BlockData state, final BlockFace direction) {
        return signal(world, position, state, direction);
    }

    @Override
    public void onPlace(final RedstoneWorld world, final BlockPosition position, final BlockData state, final BlockData previous) {
        if (isPutDown(state, previous)) {
            turnDustAround(world, position);
            WireHandler.onWireAdded(world, position);
        }
    }

    @Override
    public void onRemoved(final RedstoneWorld world, final BlockPosition position, final BlockData state) {
        if (state instanceof final RedstoneWire wire) {
            turnDustAround(world, position);
            WireHandler.onWireRemoved(world, position, wire);
        }
    }

    @Override
    public void neighborChanged(final RedstoneWorld world, final BlockPosition position, final BlockData state,
                                final TypedKey<BlockType> source) {
        WireHandler.onWireUpdated(world, position);
    }

    @Override
    public BlockData updateShape(final RedstoneWorld world, final BlockPosition position, final BlockData state,
                                 final BlockFace direction, final BlockData neighbor) {
        if (!(state instanceof final RedstoneWire wire)) {
            return state;
        }
        if (direction == BlockFace.DOWN) {
            return canLieAt(world, position) ? state : air();
        }
        return world.waitsForSurroundings(position) ? state : shaped(world, position, wire);
    }

    /// Points again to what is around, chunk borders included, then carries the power that goes with it.
    @Override
    public void surroundingsLoaded(final RedstoneWorld world, final BlockPosition position, final BlockData state) {
        if (state instanceof final RedstoneWire wire
                && world.setBlock(position, shaped(world, position, wire), RedstoneWorld.Update.SHAPES)) {
            tellAll(world, position);
        }
        super.surroundingsLoaded(world, position, state);
    }

    /// The dust one block higher or lower beside this one connects to it, or no longer does.
    @Override
    public void updateIndirectNeighborShapes(final RedstoneWorld world, final BlockPosition position, final BlockData state) {
        turnDustOnSteps(world, position);
    }

    /// Lets the dust around point to this one, or no longer do, before anything is told what it powers: a block looks
    /// at its signal only then.
    private static void turnDustAround(final RedstoneWorld world, final BlockPosition position) {
        for (final BlockFace side : BlockFace.HORIZONTAL) {
            turnDust(world, position.relative(side), side.opposite());
        }
        turnDustOnSteps(world, position);
    }

    private static void turnDustOnSteps(final RedstoneWorld world, final BlockPosition position) {
        for (final BlockFace side : BlockFace.HORIZONTAL) {
            turnDust(world, position.relative(side).relative(BlockFace.DOWN), side.opposite());
            turnDust(world, position.relative(side).relative(BlockFace.UP), side.opposite());
        }
    }

    private static void turnDust(final RedstoneWorld world, final BlockPosition position, final BlockFace changed) {
        if (world.blockAt(position) instanceof RedstoneWire) {
            world.neighborShapeChanged(position, changed);
        }
    }

    /// Tells the neighbours of the dust, then the neighbours of each of them, that it no longer powers what
    /// it did.
    private void tellAll(final RedstoneWorld world, final BlockPosition position) {
        world.updateNeighbors(position, key());
        for (final BlockFace side : BlockFace.HORIZONTAL) {
            world.updateNeighbors(position.relative(side), key());
        }
        world.updateNeighbors(position.relative(BlockFace.DOWN), key());
        world.updateNeighbors(position.relative(BlockFace.UP), key());
    }

    /// {@return the dust, pointing to what is around it}
    private static RedstoneWire shaped(final RedstoneWorld world, final BlockPosition position, final RedstoneWire wire) {
        RedstoneWire shaped = wire;
        BlockFace only = null;
        int connected = 0;
        for (final BlockFace side : BlockFace.HORIZONTAL) {
            final Connection connection = connection(world, position, side);
            shaped = shaped.withConnection(side, connection);
            if (connection.isConnected()) {
                connected++;
                only = side;
            }
        }
        if (connected == 0) {
            return pointingEverywhere(wire, isDot(wire) ? Connection.NONE : Connection.SIDE);
        }
        return connected == 1 ? shaped.withConnection(only.opposite(), Connection.SIDE) : shaped;
    }

    /// {@return how the dust at a position connects on one side}: up the block beside it towards dust on
    /// top of it, along the ground towards what is beside it or towards dust one block lower
    private static Connection connection(final RedstoneWorld world, final BlockPosition position, final BlockFace side) {
        final BlockPosition beside = position.relative(side);
        final BlockData neighbor = world.blockAt(beside);
        if (neighbor == null) {
            return Connection.NONE;
        }
        if (neighbor instanceof RedstoneWire) {
            return Connection.SIDE;
        }
        if (!world.isConductor(position.relative(BlockFace.UP))
                && world.blockAt(beside.relative(BlockFace.UP)) instanceof RedstoneWire) {
            // drawn up the side of the block when that side is full, up to it otherwise
            return world.isFaceSturdy(beside, side.opposite(), SupportType.FULL) ? Connection.UP : Connection.SIDE;
        }
        final RedstoneBehaviour behaviour = BuiltinRedstone.behaviour(neighbor);
        if (behaviour != null && behaviour.connectsToWire(world, beside, neighbor, side)) {
            return Connection.SIDE;
        }
        return !world.isConductor(beside) && world.blockAt(beside.relative(BlockFace.DOWN)) instanceof RedstoneWire
                ? Connection.SIDE
                : Connection.NONE;
    }

    private static boolean isDot(final RedstoneWire wire) {
        for (final BlockFace side : BlockFace.HORIZONTAL) {
            if (wire.getConnection(side).isConnected()) {
                return false;
            }
        }
        return true;
    }

    private static RedstoneWire pointingEverywhere(final RedstoneWire wire, final Connection connection) {
        RedstoneWire shaped = wire;
        for (final BlockFace side : BlockFace.HORIZONTAL) {
            shaped = shaped.withConnection(side, connection);
        }
        return shaped;
    }
}
