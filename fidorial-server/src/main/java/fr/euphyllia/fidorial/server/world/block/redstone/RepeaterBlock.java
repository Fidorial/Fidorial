package fr.euphyllia.fidorial.server.world.block.redstone;

import fr.euphyllia.fidorial.server.world.redstone.RedstoneEvents;
import fr.fidorial.entity.player.Player;
import fr.fidorial.math.BlockPosition;
import fr.fidorial.registry.keys.BlockTypeKeys;
import fr.fidorial.scheduler.TickPriority;
import fr.fidorial.world.BlockFace;
import fr.fidorial.world.block.BlockData;
import fr.fidorial.world.block.BlockPlaceContext;
import fr.fidorial.world.block.data.type.Repeater;
import fr.fidorial.world.redstone.RedstoneWorld;
import fr.fidorial.world.redstone.SignalGetter;
import org.jspecify.annotations.Nullable;

/// The repeater: it gives a full signal in front once it received any from behind for its delay, of two to
/// eight game ticks, which a player using it changes.
///
/// It switches on a scheduled tick, one at a time. Turning on, it looks at its input: when the signal is
/// already gone, it stays on for its delay before looking again, and so stretches a pulse shorter than
/// itself. A powered repeater or comparator pointing at its side locks it: it then keeps its state,
/// whatever it receives.
///
/// Sources: [Redstone Repeater](https://minecraft.wiki/w/Redstone_Repeater), and the priority
/// table of [Tick](https://minecraft.wiki/w/Tick).
public final class RepeaterBlock extends DiodeBlock {

    public static final RepeaterBlock INSTANCE = new RepeaterBlock();

    /// The game ticks in one step of the `delay` property.
    private static final int TICKS_PER_DELAY = 2;

    private RepeaterBlock() {
        super(BlockTypeKeys.REPEATER);
    }

    @Override
    public @Nullable BlockData placementState(final BlockPlaceContext context) {
        return super.placementState(context) instanceof final Repeater repeater
                ? repeater.withLocked(isLocked(redstone(context), context.pos(), repeater))
                : null;
    }

    /// Goes to the next delay, from the longest back to the shortest.
    @Override
    public boolean use(final Player player, final BlockPosition position, final BlockData data) {
        if (!mayBuild(player) || !(data instanceof final Repeater repeater)) {
            return false;
        }
        final int next = repeater.getDelay() == repeater.getMaximumDelay() ? repeater.getMinimumDelay() : repeater.getDelay() + 1;
        redstone(player.world()).setBlock(position, repeater.withDelay(next), RedstoneWorld.Update.SHAPES);
        return true;
    }

    /// Dust connects to the input and to the output of a repeater, not to its sides.
    @Override
    public boolean connectsToWire(final SignalGetter world, final BlockPosition position, final BlockData state,
                                  final @Nullable BlockFace direction) {
        return direction != null && state instanceof final Repeater repeater
                && (repeater.getFacing() == direction || repeater.getFacing() == direction.opposite());
    }

    @Override
    int output(final SignalGetter world, final BlockPosition position, final BlockData state) {
        return ((Repeater) state).isPowered() ? FULL_SIGNAL : 0;
    }

    @Override
    boolean outputChanged(final BlockData state, final BlockData previous) {
        return ((Repeater) state).isPowered() != ((Repeater) previous).isPowered();
    }

    private static boolean hasInput(final RedstoneWorld world, final BlockPosition position, final Repeater repeater) {
        return world.hasSignal(position.relative(repeater.getFacing()), repeater.getFacing());
    }

    /// {@return {@code true} if a powered repeater or comparator points at a side of the repeater}
    private static boolean isLocked(final SignalGetter world, final BlockPosition position, final Repeater repeater) {
        final BlockFace side = repeater.getFacing().clockwise();
        return world.controlInputSignal(position.relative(side), side, true) > 0
                || world.controlInputSignal(position.relative(side.opposite()), side.opposite(), true) > 0;
    }

    @Override
    void checkInputs(final RedstoneWorld world, final BlockPosition position, final BlockData state) {
        if (!(state instanceof final Repeater repeater) || hasInput(world, position, repeater) == repeater.isPowered()
                || isLocked(world, position, repeater) || isAboutToSwitch(world, position)) {
            return;
        }
        final TickPriority priority;
        if (feedsDiode(world, position, repeater)) {
            priority = TickPriority.EXTREMELY_HIGH;
        } else {
            priority = repeater.isPowered() ? TickPriority.VERY_HIGH : TickPriority.HIGH;
        }
        world.scheduleTick(position, key(), repeater.getDelay() * TICKS_PER_DELAY, priority);
    }

    private boolean isAboutToSwitch(final RedstoneWorld world, final BlockPosition position) {
        return world.hasScheduledTick(position, key()) || world.willTickThisTick(position, key());
    }

    @Override
    public void tick(final RedstoneWorld world, final BlockPosition position, final BlockData state) {
        if (!(state instanceof final Repeater repeater) || isLocked(world, position, repeater)) {
            return;
        }
        final boolean input = hasInput(world, position, repeater);
        if (repeater.isPowered() == input && input) {
            return; // the signal came back in time
        }
        if (repeater.isPowered()) {
            turn(world, position, repeater, false);
        } else if (turn(world, position, repeater, true) && !input) {
            // a pulse shorter than the delay: on for the delay, then off unless a signal came since
            world.scheduleTick(position, key(), repeater.getDelay() * TICKS_PER_DELAY, TickPriority.VERY_HIGH);
        }
    }

    private static boolean turn(final RedstoneWorld world, final BlockPosition position, final Repeater repeater, final boolean on) {
        return RedstoneEvents.output(world.world(), position, repeater, on)
                && world.setBlock(position, repeater.withPowered(on), RedstoneWorld.Update.SHAPES);
    }

    /// Shows whether the repeater is locked as the blocks on its sides change.
    @Override
    public BlockData updateShape(final RedstoneWorld world, final BlockPosition position, final BlockData state,
                                 final BlockFace direction, final BlockData neighbor) {
        if (state instanceof final Repeater repeater && direction.isHorizontal()
                && direction != repeater.getFacing() && direction != repeater.getFacing().opposite()) {
            return world.waitsForSurroundings(position) ? state : repeater.withLocked(isLocked(world, position, repeater));
        }
        return super.updateShape(world, position, state, direction, neighbor);
    }

    @Override
    public void surroundingsLoaded(final RedstoneWorld world, final BlockPosition position, final BlockData state) {
        if (state instanceof final Repeater repeater) {
            world.setBlock(position, repeater.withLocked(isLocked(world, position, repeater)), RedstoneWorld.Update.SHAPES);
        }
        super.surroundingsLoaded(world, position, state);
    }
}
