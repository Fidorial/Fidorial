package fr.euphyllia.fidorial.server.world.block.redstone;

import fr.euphyllia.fidorial.server.world.redstone.RedstoneEvents;
import fr.fidorial.math.BlockPosition;
import fr.fidorial.registry.keys.BlockTypeKeys;
import fr.fidorial.world.BlockFace;
import fr.fidorial.world.block.BlockData;
import fr.fidorial.world.block.BlockPlaceContext;
import fr.fidorial.world.block.data.Directional;
import fr.fidorial.world.block.data.Powerable;
import fr.fidorial.world.redstone.RedstoneWorld;
import fr.fidorial.world.redstone.SignalGetter;
import org.jspecify.annotations.Nullable;

/// The observer: it watches the block in front of its face, and two game ticks after that block changed
/// shape, gives a full signal behind it for two game ticks, powering that block through.
///
/// Its face, the side its `facing` points to, looks away from the player who placed it.
///
/// Sources: [Observer](https://minecraft.wiki/w/Observer), and its entry in
/// [Block update](https://minecraft.wiki/w/Block_update).
public final class ObserverBlock extends SignalBlock {

    public static final ObserverBlock INSTANCE = new ObserverBlock();

    private static final int DELAY = 2;
    private static final int PULSE = 2;

    private ObserverBlock() {
        super(BlockTypeKeys.OBSERVER);
    }

    @Override
    public @Nullable BlockData placementState(final BlockPlaceContext context) {
        return type().defaultData() instanceof final Directional observer ? observer.withFacing(context.lookingDirection()) : null;
    }

    private static boolean isPowered(final BlockData state) {
        return ((Powerable) state).isPowered();
    }

    /// Dust only connects to the output of an observer.
    @Override
    public boolean connectsToWire(final SignalGetter world, final BlockPosition position, final BlockData state,
                                  final @Nullable BlockFace direction) {
        return direction != null && facing(state) == direction;
    }

    @Override
    public int signal(final SignalGetter world, final BlockPosition position, final BlockData state, final BlockFace direction) {
        return isPowered(state) && facing(state) == direction ? FULL_SIGNAL : 0;
    }

    @Override
    public int directSignal(final SignalGetter world, final BlockPosition position, final BlockData state, final BlockFace direction) {
        return signal(world, position, state, direction);
    }

    @Override
    public BlockData updateShape(final RedstoneWorld world, final BlockPosition position, final BlockData state,
                                 final BlockFace direction, final BlockData neighbor) {
        if (direction == facing(state) && !isPowered(state) && !world.hasScheduledTick(position, key())) {
            world.scheduleTick(position, key(), DELAY);
        }
        return state;
    }

    @Override
    public void tick(final RedstoneWorld world, final BlockPosition position, final BlockData state) {
        final boolean on = !isPowered(state);
        if (!RedstoneEvents.output(world.world(), position, state, on)) {
            if (!on) {
                world.scheduleTick(position, key(), PULSE);
            }
            return;
        }
        if (on) {
            world.scheduleTick(position, key(), PULSE);
        }
        world.setBlock(position, ((Powerable) state).withPowered(on), RedstoneWorld.Update.SHAPES);
        tellFront(world, position, facing(state).opposite());
    }

    /// An observer put down while it gives a signal, as a piston does with one it caught pulsing, stops at
    /// once.
    @Override
    public void onPlace(final RedstoneWorld world, final BlockPosition position, final BlockData state, final BlockData previous) {
        if (!isPutDown(state, previous) || !isPowered(state) || world.hasScheduledTick(position, key())) {
            return;
        }
        world.setBlock(position, ((Powerable) state).withPowered(false), RedstoneWorld.Update.QUIET);
        tellFront(world, position, facing(state).opposite());
    }

    @Override
    public void onRemoved(final RedstoneWorld world, final BlockPosition position, final BlockData state) {
        if (isPowered(state)) {
            tellFront(world, position, facing(state).opposite());
        }
    }
}
