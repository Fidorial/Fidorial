package fr.euphyllia.fidorial.server.world.block.redstone;

import fr.euphyllia.fidorial.server.world.block.BlockEffects;
import fr.euphyllia.fidorial.server.world.redstone.RedstoneEvents;
import fr.fidorial.math.BlockPosition;
import fr.fidorial.registry.TypedKey;
import fr.fidorial.registry.keys.BlockTypeKeys;
import fr.fidorial.registry.keys.GameEventKeys;
import fr.fidorial.registry.keys.SoundEventKeys;
import fr.fidorial.world.BlockFace;
import fr.fidorial.world.block.BlockData;
import fr.fidorial.world.block.BlockPlaceContext;
import fr.fidorial.world.block.BlockType;
import fr.fidorial.world.block.Blocks;
import fr.fidorial.world.block.data.type.Piston;
import fr.fidorial.world.block.data.type.PistonHead;
import fr.fidorial.world.redstone.RedstoneWorld;
import fr.fidorial.world.redstone.SignalGetter;
import org.jspecify.annotations.Nullable;

import java.util.List;

/// The piston: its head comes out when it is powered, pushing up to twelve blocks, and goes back in when it no
/// longer is, pulling the block in front of it along if the piston is sticky.
///
/// A signal reaching any of its sides but the one its head comes out of powers it, and so does one that
/// reaches the block above it, whatever is there: that is its quasi-connectivity, and an update is still
/// needed for the piston to notice. It moves on a [block event][RedstoneWorld#blockEvent], and
/// takes two game ticks to.
///
/// A piston that loses its power before its head is out takes it back at once; the blocks it was pushing go
/// on, so that a sticky piston leaves them there: that is what a pulse shorter than three game ticks
/// does. The next one takes back what it left.
///
/// Source: [Piston](https://minecraft.wiki/w/Piston).
public final class PistonBlock extends RedstoneBlock {

    public static final PistonBlock NORMAL = new PistonBlock(BlockTypeKeys.PISTON, false);
    public static final PistonBlock STICKY = new PistonBlock(BlockTypeKeys.STICKY_PISTON, true);

    /// What the block events of a piston say, as the client knows them: its head comes out, goes back in, or
    /// goes back in while it was still pushing something. The value going with them is the side the piston
    /// faces.
    private static final int EXTEND = 0;
    private static final int RETRACT = 1;
    private static final int TAKE_BACK = 2;

    private static final float VOLUME = 0.5f;

    private final boolean sticky;

    private PistonBlock(final TypedKey<BlockType> key, final boolean sticky) {
        super(key);
        this.sticky = sticky;
    }

    /// It faces who places it.
    @Override
    public @Nullable BlockData placementState(final BlockPlaceContext context) {
        return type().defaultData() instanceof final Piston piston ? piston.withFacing(context.lookingDirection().opposite()) : null;
    }

    @Override
    public void onPlace(final RedstoneWorld world, final BlockPosition position, final BlockData state, final BlockData previous) {
        if (isPutDown(state, previous)) {
            follow(world, position, (Piston) state);
        }
    }

    @Override
    public void neighborChanged(final RedstoneWorld world, final BlockPosition position, final BlockData state,
                                final TypedKey<BlockType> source) {
        follow(world, position, (Piston) state);
    }

    /// Gets the piston to move if it has to, once the scheduled ticks have run.
    private void follow(final RedstoneWorld world, final BlockPosition position, final Piston piston) {
        final BlockFace facing = piston.getFacing();
        final boolean powered = isPowered(world, position, facing);
        if (powered == piston.isExtended()) {
            return;
        }
        if (!powered) {
            world.blockEvent(position, key(), isPushing(world, position, facing) ? TAKE_BACK : RETRACT, facing.ordinal());
        } else if (PistonPlan.push(world, position, facing) != null) {
            world.blockEvent(position, key(), EXTEND, facing.ordinal());
        }
    }

    /// {@return {@code true} while the head of the piston is on its way out, pushing something}
    private static boolean isPushing(final RedstoneWorld world, final BlockPosition position, final BlockFace facing) {
        return MovingBlock.isComingOut(world, position.relative(facing), facing, MovingBlock.Kind.HEAD)
                && MovingBlock.isComingOut(world, position.relative(facing, 2), facing, MovingBlock.Kind.BLOCK);
    }

    /// {@return {@code true} if a signal reaches the piston, but through its head, or the block above it}
    private static boolean isPowered(final SignalGetter world, final BlockPosition position, final BlockFace facing) {
        for (final BlockFace side : BlockFace.values()) {
            if (side != facing && world.signal(position.relative(side), side) > 0) {
                return true;
            }
        }
        final BlockPosition above = position.relative(BlockFace.UP);
        if (world.signal(above, BlockFace.UP) > 0) {
            return true;
        }
        for (final BlockFace side : BlockFace.values()) {
            if (side != BlockFace.DOWN && world.signal(above.relative(side), side) > 0) {
                return true;
            }
        }
        return false;
    }

    /// Moves the piston, if its power still tells it to.
    @Override
    public boolean triggerEvent(final RedstoneWorld world, final BlockPosition position, final BlockData state,
                                final int type, final int data) {
        final Piston piston = (Piston) state;
        final boolean extending = type == EXTEND;
        if (isPowered(world, position, piston.getFacing()) != extending || piston.isExtended() == extending
                || sticky && type == RETRACT && PistonPlan.pullsUnknown(world, position, piston.getFacing())) {
            return false;
        }
        return extending ? extend(world, position, piston) : retract(world, position, piston, type == RETRACT);
    }

    private boolean extend(final RedstoneWorld world, final BlockPosition position, final Piston piston) {
        final BlockFace facing = piston.getFacing();
        final PistonPlan plan = PistonPlan.push(world, position, facing);
        if (plan == null
                || !RedstoneEvents.pistonExtend(world.world(), position, piston, facing, sticky, plan.moved(), plan.broken())) {
            return false;
        }
        final BlockPosition front = position.relative(facing);
        plan.carryOut(front);
        MovingBlock.INSTANCE.setOff(world, front, head(facing), facing, MovingBlock.Kind.HEAD);
        MovingBlock.setUnseen(world, position, piston.withExtended(true), RedstoneWorld.Update.SHAPES);
        BlockEffects.sound(world.world(), position, SoundEventKeys.BLOCK_PISTON_EXTEND, VOLUME, 1.0f);
        BlockEffects.gameEvent(world.world(), GameEventKeys.BLOCK_ACTIVATE, position);
        return true;
    }

    /// Takes the head back in.
    ///
    /// @param pulls whether a sticky piston takes the block in front of its head with it
    private boolean retract(final RedstoneWorld world, final BlockPosition position, final Piston piston, final boolean pulls) {
        final BlockFace facing = piston.getFacing();
        final BlockPosition front = position.relative(facing);
        final boolean hasHead = isHead(world.blockAt(front), facing)
                || MovingBlock.isComingOut(world, front, facing, MovingBlock.Kind.HEAD);
        final PistonPlan plan = sticky && pulls && hasHead ? PistonPlan.pull(world, position, facing) : null;
        if (!RedstoneEvents.pistonRetract(world.world(), position, piston, facing, sticky,
                plan == null ? List.of() : plan.moved(), plan == null ? List.of() : plan.broken())) {
            return false;
        }
        if (plan != null) {
            plan.carryOut(null);
        } else if (hasHead) {
            MovingBlock.setUnseen(world, front, air(), RedstoneWorld.Update.NEIGHBORS);
        }
        MovingBlock.INSTANCE.setOff(world, position, piston.withExtended(false), facing.opposite(), MovingBlock.Kind.BASE);
        BlockEffects.sound(world.world(), position, SoundEventKeys.BLOCK_PISTON_CONTRACT, VOLUME, 1.0f);
        BlockEffects.gameEvent(world.world(), GameEventKeys.BLOCK_DEACTIVATE, position);
        return true;
    }

    private BlockData head(final BlockFace facing) {
        return ((PistonHead) Blocks.data(BlockTypeKeys.PISTON_HEAD)).withFacing(facing).withSticky(sticky).withShort(false);
    }

    /// {@return {@code true} if a block is the head of a piston facing a side}
    static boolean isHead(final @Nullable BlockData state, final BlockFace facing) {
        return state instanceof final PistonHead head && head.getFacing() == facing;
    }

    /// Breaks the base of a piston whose head was broken.
    @Override
    public BlockData updateShape(final RedstoneWorld world, final BlockPosition position, final BlockData state,
                                 final BlockFace direction, final BlockData neighbor) {
        final Piston piston = (Piston) state;
        return piston.isExtended() && direction == piston.getFacing()
                && !isHead(neighbor, direction) && !neighbor.key().equals(BlockTypeKeys.MOVING_PISTON) ? air() : state;
    }
}
