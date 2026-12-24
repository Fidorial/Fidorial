package fr.euphyllia.fidorial.server.world.block.redstone;

import fr.euphyllia.fidorial.server.world.ServerWorld;
import fr.euphyllia.fidorial.server.world.block.BlockEffects;
import fr.euphyllia.fidorial.server.world.redstone.RedstoneEvents;
import fr.fidorial.entity.player.Player;
import fr.fidorial.math.BlockPosition;
import fr.fidorial.registry.keys.BlockTypeKeys;
import fr.fidorial.registry.keys.SoundEventKeys;
import fr.fidorial.scheduler.TickPriority;
import fr.fidorial.world.BlockFace;
import fr.fidorial.world.World;
import fr.fidorial.world.block.BlockData;
import fr.fidorial.world.block.data.type.Comparator;
import fr.fidorial.world.redstone.RedstoneWorld;
import fr.fidorial.world.redstone.SignalGetter;
import net.kyori.adventure.nbt.CompoundBinaryTag;

/// The comparator: it gives in front the signal it receives from behind, set against the strongest of its
/// two sides, two game ticks later.
///
/// Comparing, it lets the signal through unless a side is stronger; subtracting, it takes the strongest
/// side away from it. A player using it switches between both. Behind it, it reads how full a container is,
/// or the level of a cauldron, rather than a signal, directly or through one conductor; a conductor powered
/// to fifteen hides what is behind it.
///
/// The signal it gives is kept in its block entity: it follows its inputs with a delay.
///
/// Sources: [Redstone Comparator](https://minecraft.wiki/w/Redstone_Comparator), and the
/// priority table of [Tick](https://minecraft.wiki/w/Tick).
public final class ComparatorBlock extends DiodeBlock {

    public static final ComparatorBlock INSTANCE = new ComparatorBlock();

    /// The game ticks a signal takes to go through.
    private static final int DELAY = 2;

    /// Where the block entity keeps the signal the comparator gives.
    private static final String OUTPUT = "output_signal";

    private ComparatorBlock() {
        super(BlockTypeKeys.COMPARATOR);
    }

    /// Switches between comparing and subtracting.
    @Override
    public boolean use(final Player player, final BlockPosition position, final BlockData data) {
        if (!mayBuild(player) || !(data instanceof final Comparator comparator)) {
            return false;
        }
        final boolean subtract = comparator.getMode() == Comparator.Mode.COMPARE;
        final Comparator switched = comparator.withMode(subtract ? Comparator.Mode.SUBTRACT : Comparator.Mode.COMPARE);
        final RedstoneWorld world = redstone(player.world());
        if (world.setBlock(position, switched, RedstoneWorld.Update.SHAPES)) {
            // the client of the player already played it
            BlockEffects.sound(player.world(), position, SoundEventKeys.BLOCK_COMPARATOR_CLICK, 0.4f, subtract ? 1.1f : 1.0f, player);
            checkInputs(world, position, switched);
        }
        return true;
    }

    @Override
    int output(final SignalGetter world, final BlockPosition position, final BlockData state) {
        return ((Comparator) state).isPowered() ? storedOutput(world.world(), position) : 0;
    }

    @Override
    boolean outputChanged(final BlockData state, final BlockData previous) {
        return ((Comparator) state).isPowered() != ((Comparator) previous).isPowered();
    }

    private static int storedOutput(final World world, final BlockPosition position) {
        final CompoundBinaryTag data = world instanceof final ServerWorld serverWorld ? serverWorld.blockEntityData(position) : null;
        return data == null ? 0 : data.getInt(OUTPUT);
    }

    private static void storeOutput(final World world, final BlockPosition position, final int output) {
        if (world instanceof final ServerWorld serverWorld) {
            final CompoundBinaryTag data = serverWorld.blockEntityData(position);
            if (data != null) {
                serverWorld.setBlockEntityData(position, data.putInt(OUTPUT, output));
            }
        }
    }

    /// {@return the signal the comparator should give for what it receives now}
    private static int expectedOutput(final RedstoneWorld world, final BlockPosition position, final Comparator comparator) {
        final int rear = rearInput(world, position, comparator.getFacing());
        if (rear == 0) {
            return 0;
        }
        final BlockFace side = comparator.getFacing().clockwise();
        final int sides = Math.max(world.controlInputSignal(position.relative(side), side, false),
                world.controlInputSignal(position.relative(side.opposite()), side.opposite(), false));
        if (comparator.getMode() == Comparator.Mode.SUBTRACT) {
            return Math.max(rear - sides, 0);
        }
        return sides > rear ? 0 : rear;
    }

    private static int rearInput(final RedstoneWorld world, final BlockPosition position, final BlockFace facing) {
        final BlockPosition behind = position.relative(facing);
        if (world.hasAnalogOutput(behind)) {
            return world.analogOutput(behind, facing);
        }
        final int signal = world.signal(behind, facing);
        final BlockPosition further = behind.relative(facing);
        if (signal < FULL_SIGNAL && world.isConductor(behind) && world.hasAnalogOutput(further)) {
            return world.analogOutput(further, facing);
        }
        return signal;
    }

    @Override
    void checkInputs(final RedstoneWorld world, final BlockPosition position, final BlockData state) {
        if (!(state instanceof final Comparator comparator)
                || world.hasScheduledTick(position, key()) || world.willTickThisTick(position, key())) {
            return;
        }
        final int expected = expectedOutput(world, position, comparator);
        if (expected != storedOutput(world.world(), position) || comparator.isPowered() != expected > 0) {
            world.scheduleTick(position, key(), DELAY,
                    feedsDiode(world, position, comparator) ? TickPriority.HIGH : TickPriority.NORMAL);
        }
    }

    @Override
    public void tick(final RedstoneWorld world, final BlockPosition position, final BlockData state) {
        if (!(state instanceof final Comparator comparator)) {
            return;
        }
        final int current = output(world, position, comparator);
        final int expected = expectedOutput(world, position, comparator);
        if (current == expected && comparator.isPowered() == expected > 0) {
            storeOutput(world.world(), position, expected);
            return;
        }
        if (!RedstoneEvents.output(world.world(), position, comparator, current, expected)) {
            return;
        }
        storeOutput(world.world(), position, expected);
        if (!world.setBlock(position, comparator.withPowered(expected > 0), RedstoneWorld.Update.SHAPES)) {
            // still on, at another level
            tellFront(world, position, comparator.getFacing().opposite());
        }
    }
}
