package fr.euphyllia.fidorial.server.world.block.redstone;

import fr.euphyllia.fidorial.server.world.block.BlockEffects;
import fr.euphyllia.fidorial.server.world.redstone.RedstoneEvents;
import fr.fidorial.math.BlockPosition;
import fr.fidorial.registry.TypedKey;
import fr.fidorial.registry.keys.BlockTypeKeys;
import fr.fidorial.registry.keys.SoundEventKeys;
import fr.fidorial.sound.SoundEventDefinition;
import fr.fidorial.world.BlockFace;
import fr.fidorial.world.block.BlockData;
import fr.fidorial.world.block.BlockPlaceContext;
import fr.fidorial.world.block.BlockProperties;
import fr.fidorial.world.block.data.Directional;
import fr.fidorial.world.redstone.RedstoneWorld;
import fr.fidorial.world.redstone.SignalGetter;
import fr.fidorial.world.redstone.SupportType;
import org.jetbrains.annotations.Contract;
import org.jspecify.annotations.Nullable;

import java.util.ArrayList;
import java.util.List;

/// The tripwire hook: two of them facing each other, with one to forty strings between them and nothing else,
/// make a line. Both give a full signal while anything pulls one of the strings, and power the block they
/// hang on through.
///
/// Sources: [Tripwire Hook](https://minecraft.wiki/w/Tripwire_Hook),
/// [String](https://minecraft.wiki/w/String).
public final class TripwireHookBlock extends SignalBlock {

    public static final TripwireHookBlock INSTANCE = new TripwireHookBlock();

    /// How many blocks away the other hook is at most: one more than there are strings.
    static final int LONGEST_LINE = 41;

    /// How long a string breaking pulls its hooks, in game ticks.
    private static final int BREAK_PULSE = 10;

    private TripwireHookBlock() {
        super(BlockTypeKeys.TRIPWIRE_HOOK);
    }

    @Contract("null -> false")
    static boolean isHook(final @Nullable BlockData state) {
        return state != null && state.key().equals(BlockTypeKeys.TRIPWIRE_HOOK);
    }

    /// Hangs the hook on the wall clicked, or on any wall that holds it.
    @Override
    public @Nullable BlockData placementState(final BlockPlaceContext context) {
        final BlockFace wall = holder(redstone(context), context.pos(), context.clickedFace().opposite(), BlockFace.HORIZONTAL);
        return wall != null && type().defaultData() instanceof final Directional hook ? hook.withFacing(wall.opposite()) : null;
    }

    @Override
    public int signal(final SignalGetter world, final BlockPosition position, final BlockData state, final BlockFace direction) {
        return state.get(BlockProperties.POWERED) ? FULL_SIGNAL : 0;
    }

    @Override
    public int directSignal(final SignalGetter world, final BlockPosition position, final BlockData state, final BlockFace direction) {
        return direction == facing(state) ? signal(world, position, state, direction) : 0;
    }

    @Override
    public void onPlace(final RedstoneWorld world, final BlockPosition position, final BlockData state, final BlockData previous) {
        if (isPutDown(state, previous)) {
            lineChanged(world, position, state, false);
        }
    }

    /// Lets go of the line, and tells the other end.
    @Override
    public void onRemoved(final RedstoneWorld world, final BlockPosition position, final BlockData state) {
        if (state.get(BlockProperties.POWERED)) {
            tellThrough(world, position, facing(state).opposite());
        }
        final Line line = follow(world, position, facing(state));
        if (line != null && line.other() != null) {
            final BlockData other = world.blockAt(line.other());
            if (other != null) {
                lineChanged(world, line.other(), other, false);
            }
        }
    }

    @Override
    public void tick(final RedstoneWorld world, final BlockPosition position, final BlockData state) {
        lineChanged(world, position, state, false);
    }

    @Override
    public void surroundingsLoaded(final RedstoneWorld world, final BlockPosition position, final BlockData state) {
        lineChanged(world, position, state, false);
    }

    @Override
    public BlockData updateShape(final RedstoneWorld world, final BlockPosition position, final BlockData state,
                                 final BlockFace direction, final BlockData neighbor) {
        return whileHeld(world, position, state, direction, facing(state).opposite(), SupportType.FULL);
    }

    /// Follows the line of a hook to its end, and matches both hooks and the strings between them with it. They
    /// stay as they are while the line leads into a chunk that is not loaded.
    ///
    /// @param broken whether a string of the line just broke, which gives one last pulse
    void lineChanged(final RedstoneWorld world, final BlockPosition position, final BlockData state, final boolean broken) {
        if (!isHook(state)) {
            return;
        }
        final Line line = follow(world, position, facing(state));
        if (line == null) {
            return;
        }
        final boolean attached = line.isComplete();
        for (final BlockPosition string : line.strings()) {
            final BlockData wire = world.blockAt(string);
            if (TripwireBlock.isString(wire)) {
                world.setBlock(string, wire.with(BlockProperties.ATTACHED, attached), RedstoneWorld.Update.SHAPES);
            }
        }
        final boolean pulse = broken && !attached && state.get(BlockProperties.ATTACHED);
        match(world, position, state, attached, attached && line.pulled() || pulse);
        if (pulse) {
            world.scheduleTick(position, key(), BREAK_PULSE);
        }
        final BlockData other = line.other() == null ? null : world.blockAt(line.other());
        if (attached && isHook(other)) {
            match(world, line.other(), other, true, line.pulled());
        }
    }

    private void match(final RedstoneWorld world, final BlockPosition position, final BlockData state, final boolean attached,
                       final boolean powered) {
        final boolean wasAttached = state.get(BlockProperties.ATTACHED);
        final boolean wasPowered = state.get(BlockProperties.POWERED);
        if (powered != wasPowered && !RedstoneEvents.output(world.world(), position, state, powered)) {
            return;
        }
        if (!world.setBlock(position, state.with(BlockProperties.ATTACHED, attached).with(BlockProperties.POWERED, powered),
                RedstoneWorld.Update.SHAPES)) {
            return;
        }
        if (powered != wasPowered) {
            tellThrough(world, position, facing(state).opposite());
        }
        final TypedKey<SoundEventDefinition> sound;
        if (powered != wasPowered) {
            sound = powered ? SoundEventKeys.BLOCK_TRIPWIRE_CLICK_ON : SoundEventKeys.BLOCK_TRIPWIRE_CLICK_OFF;
        } else if (attached != wasAttached) {
            sound = attached ? SoundEventKeys.BLOCK_TRIPWIRE_ATTACH : SoundEventKeys.BLOCK_TRIPWIRE_DETACH;
        } else {
            return;
        }
        BlockEffects.sound(world.world(), position, sound, 0.4f, 1.0f);
    }

    /// Follows the strings out of a hook.
    ///
    /// @return what they lead to, `null` when the hook has to wait for the chunk they lead into
    private static @Nullable Line follow(final RedstoneWorld world, final BlockPosition position, final BlockFace facing) {
        final List<BlockPosition> strings = new ArrayList<>();
        boolean pulled = false;
        for (int distance = 1; distance <= LONGEST_LINE; distance++) {
            final BlockPosition reached = position.relative(facing, distance);
            final BlockData state = world.blockAt(reached);
            if (TripwireBlock.isString(state)) {
                strings.add(reached);
                pulled |= TripwireBlock.isPulled(state);
                continue;
            }
            if (state == null && world.waitsFor(position, reached)) {
                return null;
            }
            final boolean hook = isHook(state) && facing(state) == facing.opposite();
            return new Line(strings, hook ? reached : null, pulled);
        }
        return new Line(strings, null, pulled);
    }

    /// What a hook leads to.
    ///
    /// @param strings the strings, the nearest first
    /// @param other   the hook at the other end, `null` when there is none
    /// @param pulled  whether something pulls one of the strings
    private record Line(List<BlockPosition> strings, @Nullable BlockPosition other, boolean pulled) {

        boolean isComplete() {
            return other != null && !strings.isEmpty();
        }
    }
}
