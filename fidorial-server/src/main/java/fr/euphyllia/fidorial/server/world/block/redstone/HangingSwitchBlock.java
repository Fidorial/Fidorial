package fr.euphyllia.fidorial.server.world.block.redstone;

import fr.euphyllia.fidorial.server.world.block.BlockEffects;
import fr.fidorial.math.BlockPosition;
import fr.fidorial.registry.TypedKey;
import fr.fidorial.world.BlockFace;
import fr.fidorial.world.block.BlockData;
import fr.fidorial.world.block.BlockPlaceContext;
import fr.fidorial.world.block.BlockType;
import fr.fidorial.world.block.data.FaceAttachable.AttachedFace;
import fr.fidorial.world.block.data.type.Switch;
import fr.fidorial.world.redstone.RedstoneWorld;
import fr.fidorial.world.redstone.SignalGetter;
import fr.fidorial.world.redstone.SupportType;
import org.jspecify.annotations.Nullable;

import java.util.List;

/// What levers and buttons share: they hang on a full face, floor, wall or ceiling, and while on they power
/// what is around them, and the block they hang on through.
abstract class HangingSwitchBlock extends SignalBlock {

    HangingSwitchBlock(final TypedKey<BlockType> key) {
        super(key);
    }

    /// Hangs the block on the face clicked, or else on the first block around that holds it.
    @Override
    public @Nullable BlockData placementState(final BlockPlaceContext context) {
        final BlockFace side = holder(redstone(context), context.pos(), context.clickedFace().opposite(), List.of(BlockFace.values()));
        if (side == null || !(type().defaultData() instanceof final Switch block)) {
            return null;
        }
        return switch (side) {
            case DOWN -> block.withAttachedFace(AttachedFace.FLOOR).withFacing(context.horizontalFacing());
            case UP -> block.withAttachedFace(AttachedFace.CEILING).withFacing(context.horizontalFacing());
            default -> block.withAttachedFace(AttachedFace.WALL).withFacing(side.opposite());
        };
    }

    @Override
    public final int signal(final SignalGetter world, final BlockPosition position, final BlockData state, final BlockFace direction) {
        return ((Switch) state).isPowered() ? FULL_SIGNAL : 0;
    }

    @Override
    public final int directSignal(final SignalGetter world, final BlockPosition position, final BlockData state, final BlockFace direction) {
        final Switch block = (Switch) state;
        return block.isPowered() && direction == block.getSupportSide().opposite() ? FULL_SIGNAL : 0;
    }

    /// Turns the block on or off, unless a listener refuses it, and tells those it powers.
    ///
    /// @return `false` if it stays as it is
    final boolean turn(final RedstoneWorld world, final BlockPosition position, final Switch state, final boolean on) {
        if (!turn(world, position, state, on, state.getSupportSide())) {
            return false;
        }
        BlockEffects.activated(world.world(), position, on);
        return true;
    }

    @Override
    public final void onRemoved(final RedstoneWorld world, final BlockPosition position, final BlockData state) {
        if (((Switch) state).isPowered()) {
            tellThrough(world, position, ((Switch) state).getSupportSide());
        }
    }

    @Override
    public final BlockData updateShape(final RedstoneWorld world, final BlockPosition position, final BlockData state,
                                       final BlockFace direction, final BlockData neighbor) {
        return whileHeld(world, position, state, direction, ((Switch) state).getSupportSide(), SupportType.FULL);
    }
}
