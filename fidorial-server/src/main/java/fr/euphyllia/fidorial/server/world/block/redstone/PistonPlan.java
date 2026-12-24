package fr.euphyllia.fidorial.server.world.block.redstone;

import fr.euphyllia.fidorial.server.world.ServerWorld;
import fr.euphyllia.fidorial.server.world.redstone.ServerRedstoneWorld;
import fr.fidorial.math.BlockPosition;
import fr.fidorial.registry.keys.BlockTypeKeys;
import fr.fidorial.world.BlockFace;
import fr.fidorial.world.block.BlockData;
import fr.fidorial.world.redstone.RedstoneWorld;
import org.jspecify.annotations.Nullable;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

/// What a piston is about to move and break, worked out before anything changes.
///
/// Every block in the way of one that moves has to move too, or to break. Slime and honey blocks carry
/// along what touches them, on all six sides, and so on from one to the next. The piston moves nothing at all
/// when more than twelve blocks would move, or when one of them would run into a block that never moves, the
/// piston itself, or the limits of the world. Nor does it while a chunk that is not loaded lies in the way, or
/// against a slime or honey block that moves: it [waits][RedstoneWorld#waitsFor] for it, rather than
/// tearing apart what may hold together.
///
/// Sources: [Piston](https://minecraft.wiki/w/Piston), [Slime
/// Block](https://minecraft.wiki/w/Slime_Block), [Honey Block](https://minecraft.wiki/w/Honey_Block).
final class PistonPlan {

    /// How many blocks a piston moves at most.
    static final int MOST_MOVED = 12;

    private final RedstoneWorld world;
    private final BlockPosition piston;
    /// Where the head about to go back in is, `null` when it comes out.
    private final @Nullable BlockPosition head;
    private final BlockFace direction;
    private final Set<BlockPosition> moved = new LinkedHashSet<>();
    private final Set<BlockPosition> broken = new LinkedHashSet<>();
    private final Deque<BlockPosition> toFollow = new ArrayDeque<>();
    /// Whether what moves reaches a chunk that is not loaded.
    private boolean cutOff;

    private PistonPlan(final RedstoneWorld world, final BlockPosition piston, final @Nullable BlockPosition head,
                       final BlockFace direction) {
        this.world = world;
        this.piston = piston;
        this.head = head;
        this.direction = direction;
    }

    /// {@return what a piston pushes as it extends, {@code null} if something keeps it from extending}
    ///
    /// @param piston where the base of the piston is
    /// @param facing the side its head comes out of
    static @Nullable PistonPlan push(final RedstoneWorld world, final BlockPosition piston, final BlockFace facing) {
        final PistonPlan plan = new PistonPlan(world, piston, null, facing);
        return plan.makeWay(piston.relative(facing)) && plan.spread() ? plan : null;
    }

    /// {@return what a sticky piston pulls as it retracts, {@code null} if it pulls nothing}
    ///
    /// @param piston where the base of the piston is
    /// @param facing the side its head is on
    static @Nullable PistonPlan pull(final RedstoneWorld world, final BlockPosition piston, final BlockFace facing) {
        final PistonPlan plan = new PistonPlan(world, piston, piston.relative(facing), facing.opposite());
        return plan.follow(piston.relative(facing, 2)) ? plan : null;
    }

    /// {@return {@code true} if a sticky piston cannot retract yet: what it pulls reaches a chunk that is not
    /// loaded}
    ///
    /// @param piston where the base of the piston is
    /// @param facing the side its head is on
    static boolean pullsUnknown(final RedstoneWorld world, final BlockPosition piston, final BlockFace facing) {
        final PistonPlan plan = new PistonPlan(world, piston, piston.relative(facing), facing.opposite());
        return !plan.follow(piston.relative(facing, 2)) && plan.cutOff;
    }

    private boolean follow(final BlockPosition first) {
        final BlockData state = world.blockAt(first);
        if (state == null) {
            cutOff = world.waitsFor(piston, first);
        }
        if (state == null || PushReaction.of(state) != PushReaction.MOVES) {
            return false;
        }
        move(first);
        return spread();
    }

    /// {@return where the blocks that move are, before they do}
    List<BlockPosition> moved() {
        return List.copyOf(moved);
    }

    /// {@return where the blocks that break are}
    List<BlockPosition> broken() {
        return List.copyOf(broken);
    }

    private void move(final BlockPosition position) {
        if (moved.add(position)) {
            toFollow.add(position);
        }
    }

    /// Follows every block that moves: what is in its way, and what it carries along.
    ///
    /// @return `false` if one of them cannot move, or if there are too many
    private boolean spread() {
        while (!toFollow.isEmpty()) {
            if (moved.size() > MOST_MOVED) {
                return false;
            }
            final BlockPosition position = toFollow.poll();
            if (!makeWay(position.relative(direction))) {
                return false;
            }
            final BlockData state = world.blockAt(position);
            if (state != null && PushReaction.isSticky(state)) {
                carryAlong(position, state);
            }
            if (cutOff) {
                return false;
            }
        }
        return moved.size() <= MOST_MOVED;
    }

    /// Makes way for a block that moves, or for the head.
    ///
    /// @param position where it goes
    /// @return `false` if what is there does not let it in
    private boolean makeWay(final BlockPosition position) {
        if (moved.contains(position) || position.equals(head)) {
            return true;
        }
        final BlockData state = world.blockAt(position);
        if (state == null) {
            cutOff = world.waitsFor(piston, position);
            return false;
        }
        if (position.equals(piston) || !isInside(position)) {
            return false;
        }
        if (state.isAir() || isFluid(state)) {
            return true;
        }
        final PushReaction reaction = PushReaction.of(state);
        if (reaction == PushReaction.BREAKS) {
            broken.add(position);
        } else if (reaction != PushReaction.STAYS) {
            move(position);
        }
        return reaction != PushReaction.STAYS;
    }

    /// {@return {@code true} if a block is nothing but water or lava}, which gives way to what comes in
    private static boolean isFluid(final BlockData state) {
        return state.isFluid() || state.key().equals(BlockTypeKeys.BUBBLE_COLUMN);
    }

    private void carryAlong(final BlockPosition position, final BlockData sticky) {
        for (final BlockFace side : BlockFace.values()) {
            final BlockPosition beside = position.relative(side);
            final BlockData state = world.blockAt(beside);
            if (state == null) {
                cutOff |= world.waitsFor(piston, beside);
            } else if (!state.isAir() && !beside.equals(piston) && !beside.equals(head) && PushReaction.carries(sticky, state)) {
                move(beside);
            }
        }
    }

    private boolean isInside(final BlockPosition position) {
        return world.world() instanceof final ServerWorld serverWorld
                && position.blockY() >= serverWorld.minY() && position.blockY() < serverWorld.minY() + serverWorld.height()
                && serverWorld.worldBorder().contains(position);
    }

    /// Breaks what breaks, and sets off what moves. The players are only told of the former: their client works
    /// out the rest from the piston that moves.
    ///
    /// @param head where the head is about to come out, `null` when it goes back in
    void carryOut(final @Nullable BlockPosition head) {
        for (final BlockPosition position : broken) {
            if (world instanceof final ServerRedstoneWorld redstone) {
                redstone.destroyBlockFirst(position);
            } else {
                world.destroyBlock(position);
            }
        }
        final Map<BlockPosition, BlockData> states = new LinkedHashMap<>();
        for (final BlockPosition position : moved) {
            final BlockData state = world.blockAt(position);
            if (state != null) {
                states.put(position, state);
            }
        }
        // the farthest first, as the way clears
        final List<BlockPosition> order = new ArrayList<>(states.keySet()).reversed();
        for (final BlockPosition position : order) {
            MovingBlock.INSTANCE.setOff(world, position.relative(direction), states.get(position), direction, MovingBlock.Kind.BLOCK);
        }
        for (final BlockPosition position : order) {
            if (!states.containsKey(position.relative(direction.opposite())) && !position.equals(head)) {
                MovingBlock.setUnseen(world, position, RedstoneBlock.air(), RedstoneWorld.Update.NEIGHBORS);
            }
        }
    }
}
