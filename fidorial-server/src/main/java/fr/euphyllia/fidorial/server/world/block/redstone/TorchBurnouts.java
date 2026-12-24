package fr.euphyllia.fidorial.server.world.block.redstone;

import fr.euphyllia.fidorial.server.schedulers.SectionKey;
import fr.euphyllia.fidorial.server.schedulers.ThreadedRegionRegionizer;
import fr.fidorial.math.BlockPosition;
import fr.fidorial.scheduler.RegionTickHandler;
import fr.fidorial.world.World;
import net.kyori.adventure.key.Key;

import java.util.ArrayDeque;
import java.util.Deque;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

/// How many times each redstone torch turned off lately, which burns it out past a point.
///
/// Counted in the game ticks of the region of the torch, and kept by section: only the thread ticking a
/// section ever touches what is kept for it.
public final class TorchBurnouts implements RegionTickHandler {

    public static final TorchBurnouts INSTANCE = new TorchBurnouts();

    /// How long a torch turning off is remembered, in game ticks.
    private static final int MEMORY = 60;

    /// How many times a torch may turn off within that time: it burns out beyond, and is itself again below.
    private static final int MOST_TIMES = 8;

    private final Map<SectionKey, History> sections = new ConcurrentHashMap<>();

    private TorchBurnouts() {
    }

    /// Notes that a torch turned off.
    ///
    /// @return `true` if it did so once too often, and burns out
    boolean burnsOut(final World world, final BlockPosition position) {
        return sections.computeIfAbsent(SectionKey.of(world.key(), position.chunk()), _ -> new History()).turnedOff(position);
    }

    /// {@return {@code true} if a torch may light up again}: it is not burnt out, or has cooled down since
    boolean mayLight(final World world, final BlockPosition position) {
        final History history = sections.get(SectionKey.of(world.key(), position.chunk()));
        return history == null || history.mayLight(position);
    }

    /// Counts a game tick, and forgets what is too old.
    @Override
    public void tick(final Key world, final int sectionX, final int sectionZ, final long currentTick) {
        if (!ThreadedRegionRegionizer.isGameTick()) {
            return;
        }
        final SectionKey key = new SectionKey(world, sectionX, sectionZ);
        final History history = sections.get(key);
        if (history != null && history.advance()) {
            sections.remove(key, history);
        }
    }

    /// Forgets the torches of a world the server unloaded.
    ///
    /// @param world the key of the world
    public void forget(final Key world) {
        sections.keySet().removeIf(section -> section.world().equals(world));
    }

    private record TurnedOff(BlockPosition position, long time) {
    }

    /// The torches of one section that turned off lately, the oldest first.
    private static final class History {

        private final Deque<TurnedOff> events = new ArrayDeque<>();
        private final Map<BlockPosition, Integer> counts = new HashMap<>();
        private final Set<BlockPosition> burntOut = new HashSet<>();
        private long time;

        boolean turnedOff(final BlockPosition position) {
            events.addLast(new TurnedOff(position, time));
            return counts.merge(position, 1, Integer::sum) > MOST_TIMES && burntOut.add(position);
        }

        boolean mayLight(final BlockPosition position) {
            if (counts.getOrDefault(position, 0) < MOST_TIMES) {
                burntOut.remove(position);
            }
            return !burntOut.contains(position);
        }

        /// @return `true` once nothing is left to remember
        boolean advance() {
            time++;
            while (!events.isEmpty() && events.getFirst().time() <= time - MEMORY) {
                counts.computeIfPresent(events.removeFirst().position(), (_, count) -> count > 1 ? count - 1 : null);
            }
            return events.isEmpty();
        }
    }
}
