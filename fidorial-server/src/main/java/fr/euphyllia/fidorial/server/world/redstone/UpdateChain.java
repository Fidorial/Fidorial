package fr.euphyllia.fidorial.server.world.redstone;

import net.kyori.adventure.key.Key;
import net.kyori.adventure.text.logger.slf4j.ComponentLogger;
import org.jspecify.annotations.Nullable;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.List;

/// The reactions one change to a block causes, run one at a time, depth first.
///
/// A reaction that causes others, a lamp told to light up telling its own neighbours, runs to its
/// end first; what it caused then runs, in the order it was caused, before what was already waiting.
/// When `A` tells `B` then `C`, and `B` tells `D`, the order is
/// `B`, `D`, `C`. Nothing is ever nested, so that no circuit, however long,
/// overflows the stack.
///
/// Source: the "Chaining order" of [Block
/// update](https://minecraft.wiki/w/Block_update).
final class UpdateChain {

    private static final ComponentLogger LOGGER = ComponentLogger.logger(UpdateChain.class);

    /// How many reactions one change may cause before the rest is dropped, so that blocks endlessly
    /// answering each other never hang a region.
    private static final int MAX_REACTIONS = 1_000_000;

    /// The chain running on the current thread, unset while no change is under way.
    private static final ThreadLocal<@Nullable UpdateChain> RUNNING = new ThreadLocal<>();

    /// What is left to run, the next one first.
    private final Deque<Runnable> waiting = new ArrayDeque<>();

    /// What the reaction under way caused so far, in order.
    private final List<Runnable> caused = new ArrayList<>();

    private UpdateChain() {
    }

    /// Runs a reaction and all it causes, or, while another one is under way on this thread, queues it
    /// behind what that one already caused.
    ///
    /// @param world    the world the reaction happens in, for the logs
    /// @param reaction what to run
    static void run(final Key world, final Runnable reaction) {
        final UpdateChain running = RUNNING.get();
        if (running != null) {
            running.caused.add(reaction);
            return;
        }
        final UpdateChain chain = new UpdateChain();
        RUNNING.set(chain);
        try {
            chain.runAll(world, reaction);
        } finally {
            RUNNING.remove();
        }
    }

    private void runAll(final Key world, final Runnable first) {
        int count = 0;
        for (Runnable next = first; next != null; next = waiting.poll()) {
            if (++count > MAX_REACTIONS) {
                LOGGER.warn("Dropped the {} block reactions left in {}: one change caused more than {}",
                        waiting.size() + 1, world, MAX_REACTIONS);
                return;
            }
            try {
                next.run();
            } catch (final RuntimeException failure) {
                LOGGER.error("A block failed to follow a change around it in {}", world, failure);
            }
            for (int index = caused.size() - 1; index >= 0; index--) {
                waiting.push(caused.get(index));
            }
            caused.clear();
        }
    }
}
