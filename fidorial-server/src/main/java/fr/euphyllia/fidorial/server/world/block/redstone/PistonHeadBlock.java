package fr.euphyllia.fidorial.server.world.block.redstone;

import fr.fidorial.math.BlockPosition;
import fr.fidorial.registry.keys.BlockTypeKeys;
import fr.fidorial.world.BlockFace;
import fr.fidorial.world.block.BlockData;
import fr.fidorial.world.block.BlockPlaceContext;
import fr.fidorial.world.block.data.type.Piston;
import fr.fidorial.world.block.data.type.PistonHead;
import fr.fidorial.world.redstone.RedstoneWorld;
import org.jspecify.annotations.Nullable;

/// The head of an extended piston: it goes with the base behind it, and the base with it.
///
/// Source: [Piston](https://minecraft.wiki/w/Piston).
public final class PistonHeadBlock extends RedstoneBlock {

    public static final PistonHeadBlock INSTANCE = new PistonHeadBlock();

    private PistonHeadBlock() {
        super(BlockTypeKeys.PISTON_HEAD);
    }

    /// Nobody puts one down by hand.
    @Override
    public @Nullable BlockData placementState(final BlockPlaceContext context) {
        return null;
    }

    @Override
    public BlockData updateShape(final RedstoneWorld world, final BlockPosition position, final BlockData state,
                                 final BlockFace direction, final BlockData neighbor) {
        final BlockFace facing = ((PistonHead) state).getFacing();
        return direction == facing.opposite() && !isBase(neighbor, facing) ? air() : state;
    }

    private static boolean isBase(final BlockData state, final BlockFace facing) {
        return state.key().equals(BlockTypeKeys.MOVING_PISTON)
                || state instanceof final Piston piston && piston.isExtended() && piston.getFacing() == facing;
    }
}
