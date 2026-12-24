package fr.euphyllia.fidorial.server.world.block.redstone;

import fr.euphyllia.fidorial.server.world.chunk.BlockState;
import fr.fidorial.math.BlockPosition;
import fr.fidorial.registry.TypedKey;
import fr.fidorial.registry.keys.BlockTypeTagKeys;
import fr.fidorial.sound.SoundEventDefinition;
import fr.fidorial.world.BlockFace;
import fr.fidorial.world.block.BlockData;
import fr.fidorial.world.block.BlockPlaceContext;
import fr.fidorial.world.block.BlockType;
import fr.fidorial.world.block.data.Bisected;
import fr.fidorial.world.block.data.type.Door;
import fr.fidorial.world.redstone.RedstoneWorld;
import fr.fidorial.world.redstone.SignalGetter;
import fr.fidorial.world.redstone.SupportType;
import org.jspecify.annotations.Nullable;

/// A door: two halves, one above the other, opening and shutting together. A signal reaching either half
/// opens the whole door. Only redstone opens an iron one.
///
/// Source: [Redstone components](https://minecraft.wiki/w/Redstone_components).
public final class DoorBlock extends OpeningBlock {

    DoorBlock(final TypedKey<BlockType> key, final BlockMaterial material) {
        super(key, material);
    }

    @Override
    TypedKey<SoundEventDefinition> sound(final boolean open) {
        return material.door(open);
    }

    /// Places the lower half, on a full block and with room for the other half: that one follows once this
    /// one is in place.
    @Override
    public @Nullable BlockData placementState(final BlockPlaceContext context) {
        final RedstoneWorld world = redstone(context);
        final BlockPosition position = context.pos();
        if (!isHeld(world, position, BlockFace.DOWN, SupportType.FULL) || !hasRoomAbove(world, position)
                || !(type().defaultData() instanceof final Door door)) {
            return null;
        }
        final BlockFace facing = context.horizontalFacing();
        final boolean powered = world.hasNeighborSignal(position) || world.hasNeighborSignal(position.relative(BlockFace.UP));
        return following(door.withHalf(Bisected.Half.LOWER).withFacing(facing).withHinge(hinge(world, position, facing, context)), powered);
    }

    private static boolean hasRoomAbove(final SignalGetter world, final BlockPosition position) {
        final BlockPosition above = position.relative(BlockFace.UP);
        final BlockData state = world.blockAt(above);
        return above.blockY() < world.world().minY() + world.world().height()
                && state != null && (state.isAir() || BlockState.of(state).isTagged(BlockTypeTagKeys.REPLACEABLE));
    }

    /// {@return the side to hinge a door on}: away from a door beside it, to make a double door; else against
    /// the only wall beside it; else on the side of the block clicked
    private static Door.Hinge hinge(final SignalGetter world, final BlockPosition position, final BlockFace facing,
                                    final BlockPlaceContext context) {
        final BlockFace right = facing.clockwise();
        final BlockPosition onLeft = position.relative(right.opposite());
        final BlockPosition onRight = position.relative(right);
        final boolean doorOnLeft = isLowerHalf(world.blockAt(onLeft));
        final boolean doorOnRight = isLowerHalf(world.blockAt(onRight));
        if (doorOnLeft != doorOnRight) {
            return doorOnLeft ? Door.Hinge.RIGHT : Door.Hinge.LEFT;
        }
        final boolean wallOnLeft = world.isConductor(onLeft);
        final boolean wallOnRight = world.isConductor(onRight);
        if (wallOnLeft != wallOnRight) {
            return wallOnLeft ? Door.Hinge.LEFT : Door.Hinge.RIGHT;
        }
        final double towardsRight = (context.cursorX() - 0.5) * right.dx() + (context.cursorZ() - 0.5) * right.dz();
        return towardsRight > 0.0 ? Door.Hinge.RIGHT : Door.Hinge.LEFT;
    }

    private static boolean isLowerHalf(final @Nullable BlockData state) {
        return state instanceof final Door door && door.getHalf() == Bisected.Half.LOWER;
    }

    private static BlockFace otherHalfSide(final Door door) {
        return door.getHalf() == Bisected.Half.LOWER ? BlockFace.UP : BlockFace.DOWN;
    }

    @Override
    boolean isReached(final RedstoneWorld world, final BlockPosition position, final BlockData state) {
        return super.isReached(world, position, state)
                || state instanceof final Door door && world.hasNeighborSignal(position.relative(otherHalfSide(door)));
    }

    /// Puts the upper half on a lower one just put down.
    @Override
    public void onPlace(final RedstoneWorld world, final BlockPosition position, final BlockData state, final BlockData previous) {
        if (isPutDown(state, previous) && state instanceof final Door door && door.getHalf() == Bisected.Half.LOWER
                && hasRoomAbove(world, position)) {
            world.setBlock(position.relative(BlockFace.UP), door.withHalf(Bisected.Half.UPPER), RedstoneWorld.Update.NEIGHBORS);
        }
    }

    /// Follows the other half, and goes with it; the lower half also goes with the block under it.
    @Override
    public BlockData updateShape(final RedstoneWorld world, final BlockPosition position, final BlockData state,
                                 final BlockFace direction, final BlockData neighbor) {
        if (!(state instanceof final Door door)) {
            return state;
        }
        if (direction == otherHalfSide(door)) {
            // of another type for a moment, when a copper door is replaced by one of another oxidation
            return neighbor instanceof final Door other && other.getHalf() != door.getHalf()
                    ? other.withHalf(door.getHalf())
                    : air();
        }
        return whileHeld(world, position, state, direction, BlockFace.DOWN, SupportType.FULL);
    }
}
