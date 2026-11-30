package fr.euphyllia.fidorial.server.util.threading;

import fr.euphyllia.fidorial.server.entity.AbstractEntity;
import fr.fidorial.math.BlockPosition;
import fr.fidorial.world.ChunkPos;
import fr.fidorial.world.World;

/// Hands work over to the thread owning a block or an entity.
///
/// Regions are a fixed grid ticking in parallel: a player and the block they click may belong to two
/// threads. Each piece of the game is only ever changed by its owner, so work touching both is split
/// into steps, each run on the thread owning what it changes, handed over with these methods:
///
/// - [#toBlock] for what changes a block, run on the thread of the region holding it;
/// - [#toEntity] for what changes an entity, a player's inventory for one, run on the thread owning it.
///
/// Both run the step at once when the current thread already owns its target, and queue it on the
/// owning thread otherwise. The caller cannot tell which happened, so **a handover is always the last
/// thing a step does**: nothing after it may depend on the next step having run or not. Run at once
/// near no border, queued near one, the steps then happen in the same order either way.
public final class Handoff {

    private Handoff() {
        throw new UnsupportedOperationException("Handoff cannot be instantiated.");
    }

    /// Runs a step on the thread owning a block: at once when it is the current thread, queued on it
    /// otherwise.
    ///
    /// @param world    the world of the block
    /// @param position the block
    /// @param step     what to do there
    /// @return `false` if the step could not be queued, the server stopping: it will not run
    public static boolean toBlock(final World world, final BlockPosition position, final Runnable step) {
        final ChunkPos chunk = position.chunk();
        if (world.scheduler().isOwnedByCurrentThread(world.key(), chunk)) {
            step.run();
            return true;
        }
        return world.scheduler().execute(world.key(), chunk, step);
    }

    /// Runs a step on the thread owning an entity: at once when it is the current thread, queued
    /// behind the other tasks of the entity otherwise, following it if it moves meanwhile.
    ///
    /// @param entity the entity
    /// @param step   what to do with it
    /// @param ifGone run instead, on whatever thread, when the entity is removed before the step
    ///               could run, so that what the step was to hand it is not lost
    public static void toEntity(final AbstractEntity entity, final Runnable step, final Runnable ifGone) {
        if (entity.isOwnedByCurrentThread()) {
            step.run();
        } else if (!entity.execute(step, ifGone)) {
            ifGone.run();
        }
    }
}
