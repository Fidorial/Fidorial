package fr.euphyllia.fidorial.server.world.tick;

import fr.euphyllia.fidorial.server.schedulers.RegionWideTickHandler;
import fr.euphyllia.fidorial.server.schedulers.SectionKey;
import fr.euphyllia.fidorial.server.schedulers.ThreadedRegionRegionizer;
import fr.euphyllia.fidorial.server.world.ServerWorld;
import fr.euphyllia.fidorial.server.world.ServerWorldManager;
import fr.euphyllia.fidorial.server.world.chunk.ChunkColumn;
import fr.euphyllia.fidorial.server.world.fluid.FluidType;
import fr.fidorial.math.BlockPosition;
import fr.fidorial.registry.TypedKey;
import fr.fidorial.scheduler.TickPriority;
import fr.fidorial.world.ChunkPos;
import fr.fidorial.world.block.BlockType;
import net.kyori.adventure.key.Key;
import net.kyori.adventure.text.logger.slf4j.ComponentLogger;
import org.jspecify.annotations.Nullable;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;
import java.util.function.BiConsumer;
import java.util.function.Function;

/// The ticks blocks and fluids schedule, in every world, kept by section.
///
/// On every game tick of a region, the block ticks due in all its sections run, then the fluid ticks
/// due: by [TickPriority], then in the order they were scheduled, whatever section they are in. The ticks of
/// a chunk are saved with it, leave with it and are scheduled again once it is loaded: [#pendingIn] gives them to
/// the threads saving chunks, [#takeOut] to the one unloading it, [#resume] takes back those a chunk was read or
/// generated with. A tick is thus in one place at a time, and never runs twice.
///
/// The blocks to look at again once a chunk nearby is loaded, as they depend on it or as it missed what they
/// did, are kept and saved along with the ticks. That happens on the first game tick the chunk is loaded, before
/// any tick runs.
public final class ScheduledTickEngine implements RegionWideTickHandler {

    /// The most ticks of one kind run in one game tick of a section.
    private static final int MAX_TICKS_PER_TICK = 65536;

    private static final ComponentLogger LOGGER = ComponentLogger.logger(ScheduledTickEngine.class);

    private final ServerWorldManager worlds;
    private final ThreadedRegionRegionizer regionizer;
    private final Map<SectionKey, RegionTicks> regions = new ConcurrentHashMap<>();
    /// How many ticks were scheduled so far, which orders those due together.
    private final AtomicLong scheduled = new AtomicLong();
    private volatile Runner<TypedKey<BlockType>> blockRunner = (_, _, _) -> true;
    private volatile Runner<FluidType> fluidRunner = (_, _, _) -> true;
    private volatile BiConsumer<ServerWorld, WaitingBlock> waitingRunner = (_, _) -> {};

    public ScheduledTickEngine(final ServerWorldManager worlds, final ThreadedRegionRegionizer regionizer) {
        this.worlds = worlds;
        this.regionizer = regionizer;
    }

    /// Sets what a due block tick runs: the behaviours of the block.
    ///
    /// @param runner called on the thread owning the block
    public void setBlockRunner(final Runner<TypedKey<BlockType>> runner) {
        this.blockRunner = runner;
    }

    /// Sets what a due fluid tick runs: the simulation of the fluid.
    ///
    /// @param runner called on the thread owning the block
    public void setFluidRunner(final Runner<FluidType> runner) {
        this.fluidRunner = runner;
    }

    /// Sets what a block that waited for a chunk does once it is loaded.
    ///
    /// @param runner called on the thread owning the block
    public void setWaitingRunner(final BiConsumer<ServerWorld, WaitingBlock> runner) {
        this.waitingRunner = runner;
    }

    @Override
    public void tickRegion(final Key world, final List<SectionKey> sections, final long currentTick) {
        if (!ThreadedRegionRegionizer.isGameTick()) {
            return; // frozen: ticks wait, and so does their clock
        }
        final List<RegionTicks> owned = new ArrayList<>(sections.size());
        for (final SectionKey section : sections) {
            final RegionTicks ticks = regions.get(section);
            if (ticks != null) {
                owned.add(ticks);
            }
        }
        if (owned.isEmpty()) {
            return;
        }
        final ServerWorld serverWorld = worlds.world(world);
        if (serverWorld == null) {
            for (final RegionTicks ticks : owned) {
                ticks.clear();
                regions.remove(ticks.key, ticks);
            }
            return;
        }
        // every clock first: a tick of one section may schedule another in any of them
        owned.forEach(ticks -> ticks.time.incrementAndGet());
        lookAgain(serverWorld, owned);
        run(serverWorld, owned, ticks -> ticks.blocks, blockRunner);
        run(serverWorld, owned, ticks -> ticks.fluids, fluidRunner);
        for (final RegionTicks ticks : owned) {
            if (ticks.isEmpty()) {
                ticks.releaseTicket();
                regions.remove(ticks.key, ticks);
            }
        }
    }

    /// Looks again at the blocks whose wait is over, in the order they started to wait.
    private void lookAgain(final ServerWorld world, final List<RegionTicks> sections) {
        final List<WaitingBlocks.Wait> ready = new ArrayList<>();
        for (final RegionTicks section : sections) {
            ready.addAll(section.waiting.takeReady(chunk -> world.isChunkLoaded(chunk.x(), chunk.z())));
        }
        ready.sort(WaitingBlocks.Wait.ORDER);
        for (final WaitingBlocks.Wait wait : ready) {
            // it no longer waits: told a second time, once loaded again, an observer would fire for nothing
            final ChunkPos own = wait.block().position().chunk();
            world.markDirty(own.x(), own.z());
            try {
                waitingRunner.accept(world, wait.block());
            } catch (final RuntimeException exception) {
                LOGGER.error("The block at {} in {} failed to catch up", wait.block().position(), world.key(), exception);
            }
        }
    }

    /// Runs the ticks of one kind due in some sections, all together.
    private static <T> void run(final ServerWorld world, final List<RegionTicks> sections,
                                final Function<RegionTicks, TickQueue<T>> kind, final Runner<T> runner) {
        final List<Due<T>> due = new ArrayList<>();
        for (final RegionTicks section : sections) {
            final TickQueue<T> queue = kind.apply(section);
            final long now = section.time.get();
            for (final TickQueue.Scheduled<T> tick : queue.takeDue(now, MAX_TICKS_PER_TICK)) {
                due.add(new Due<>(queue, tick, now - tick.trigger()));
            }
        }
        if (due.isEmpty()) {
            return;
        }
        if (sections.size() > 1) {
            due.sort(Due.ORDER);
        }
        try {
            for (final Due<T> next : due) {
                final TickQueue.Scheduled<T> tick = next.tick();
                if (!next.queue().running(tick)) {
                    continue;
                }
                boolean ran = true;
                try {
                    ran = runner.run(world, tick.position(), tick.type());
                } catch (final RuntimeException exception) {
                    LOGGER.error("The tick of {} failed at {} in {}", tick.type(), tick.position(), world.key(), exception);
                } finally {
                    if (!ran) {
                        next.queue().postpone(tick, tick.trigger() + next.late() + 1);
                    }
                    next.queue().ran(tick);
                }
            }
        } finally {
            sections.forEach(section -> kind.apply(section).ranAll());
        }
    }

    /// Schedules a block tick, on the thread owning the block.
    public void scheduleBlockTick(final ServerWorld world, final BlockPosition position, final TypedKey<BlockType> block,
                                  final int delay, final TickPriority priority) {
        schedule(world, position, delay, ticks -> ticks.scheduleBlock(position, block, delay, priority));
    }

    /// Schedules a fluid tick, on the thread owning the block.
    public void scheduleFluidTick(final ServerWorld world, final BlockPosition position, final FluidType fluid, final int delay) {
        schedule(world, position, delay, ticks -> ticks.scheduleFluid(position, fluid, delay));
    }

    /// Has a block looked at again once a chunk is loaded, on the thread owning it. The block is saved
    /// with its chunk meanwhile.
    ///
    /// @param world the world of the block
    /// @param block the block, and the chunk
    public void await(final ServerWorld world, final WaitingBlock block) {
        schedule(world, block.position(), 0, ticks -> ticks.await(block));
    }

    private void schedule(final ServerWorld world, final BlockPosition position, final int delay, final Scheduling scheduling) {
        final ChunkPos chunk = position.chunk();
        if (!regionizer.isOwnedByCurrentThread(world.key(), chunk)) {
            regionizer.execute(world.key(), chunk, () -> schedule(world, position, delay, scheduling));
            return;
        }
        if (scheduling.schedule(regions.computeIfAbsent(SectionKey.of(world.key(), chunk), RegionTicks::new))) {
            // like any change to a chunk, it is to be saved
            world.markDirty(chunk.x(), chunk.z());
        }
    }

    public boolean hasBlockTick(final ServerWorld world, final BlockPosition position, final TypedKey<BlockType> block) {
        final RegionTicks ticks = owned(world, position);
        return ticks != null && ticks.blocks.has(position, block);
    }

    public boolean willBlockTickThisTick(final ServerWorld world, final BlockPosition position, final TypedKey<BlockType> block) {
        final RegionTicks ticks = owned(world, position);
        return ticks != null && ticks.blocks.willRunThisTick(position, block);
    }

    public boolean hasFluidTick(final ServerWorld world, final BlockPosition position, final FluidType fluid) {
        final RegionTicks ticks = owned(world, position);
        return ticks != null && ticks.fluids.has(position, fluid);
    }

    private @Nullable RegionTicks owned(final ServerWorld world, final BlockPosition position) {
        final ChunkPos chunk = position.chunk();
        if (!regionizer.isOwnedByCurrentThread(world.key(), chunk)) {
            return null;
        }
        return regions.get(SectionKey.of(world.key(), chunk));
    }

    /// {@return the ticks pending for the blocks and fluids of a chunk}, to save with it. Safe to
    /// call from any thread.
    ///
    /// @param world  the world of the chunk
    /// @param chunkX the chunk coordinate on the x axis
    /// @param chunkZ the chunk coordinate on the z axis
    public ChunkTicks pendingIn(final ServerWorld world, final int chunkX, final int chunkZ) {
        final ChunkPos chunk = new ChunkPos(chunkX, chunkZ);
        final RegionTicks ticks = regions.get(SectionKey.of(world.key(), chunk));
        if (ticks == null) {
            return ChunkTicks.NONE;
        }
        final long now = ticks.time.get();
        return new ChunkTicks(ticks.blocks.pendingIn(chunk.key(), now), ticks.fluids.pendingIn(chunk.key(), now),
                ticks.waiting.in(chunk));
    }

    /// Takes away the ticks pending for the blocks and fluids of a chunk being unloaded, and its blocks that wait, on
    /// the thread owning it: they go with it.
    ///
    /// @param world the world of the chunk
    /// @param chunk the chunk
    /// @return what it had pending, to save with it
    public ChunkTicks takeOut(final ServerWorld world, final ChunkPos chunk) {
        final RegionTicks ticks = regions.get(SectionKey.of(world.key(), chunk));
        if (ticks == null) {
            return ChunkTicks.NONE;
        }
        final ChunkTicks pending = pendingIn(world, chunk.x(), chunk.z());
        ticks.blocks.forget(chunk);
        ticks.fluids.forget(chunk);
        ticks.waiting.forget(chunk);
        return pending;
    }

    /// Schedules, on the thread of its region, the ticks a chunk was loaded with: those it was saved
    /// with, due as many game ticks after it was loaded as they were still due in when it was saved,
    /// or those its generation gave it.
    ///
    /// @param world  the world of the chunk
    /// @param column the chunk just loaded
    public void resume(final ServerWorld world, final ChunkColumn column) {
        if (column.pendingTicks().isEmpty()) {
            return;
        }
        regionizer.execute(world.key(), new ChunkPos(column.chunkX(), column.chunkZ()), () -> {
            final ChunkTicks read = column.takePendingTicks();
            for (final PendingTick<TypedKey<BlockType>> tick : read.blocks()) {
                scheduleBlockTick(world, tick.position(), tick.type(), tick.delay(), tick.priority());
            }
            for (final PendingTick<FluidType> tick : read.fluids()) {
                scheduleFluidTick(world, tick.position(), tick.type(), tick.delay());
            }
            for (final WaitingBlock block : read.waiting()) {
                await(world, block);
            }
        });
    }

    /// Forgets the ticks of a world the server unloaded, once it is saved. Its regions stopped, and the
    /// tickets the ticks held went with them: given back later, they would be those of others in the
    /// world loaded again under the same key.
    ///
    /// @param world the key of the world
    public void forget(final Key world) {
        regions.keySet().removeIf(region -> region.world().equals(world));
    }

    /// Runs a due tick.
    ///
    /// @param <T> a block type key, or a fluid
    @FunctionalInterface
    public interface Runner<T> {

        /// Runs a tick, unless it cannot yet.
        ///
        /// @return `false` to be asked again on the next game tick
        boolean run(ServerWorld world, BlockPosition position, T type);
    }

    @FunctionalInterface
    private interface Scheduling {
        boolean schedule(RegionTicks ticks);
    }

    /// A tick due.
    ///
    /// @param queue where it was waiting
    /// @param late  how many game ticks ago it was due
    private record Due<T>(TickQueue<T> queue, TickQueue.Scheduled<T> tick, long late) {

        /// The same order as within a queue, whose clocks differ from one section to the other.
        static final Comparator<Due<?>> ORDER = Comparator
                .<Due<?>>comparingLong(Due::late).reversed()
                .thenComparing(due -> due.tick().priority())
                .thenComparingLong(due -> due.tick().order());
    }

    /// The ticks of one section, only ever touched by the thread ticking it, but for what saving
    /// chunks reads.
    private final class RegionTicks {

        private final SectionKey key;
        private final TickQueue<TypedKey<BlockType>> blocks = new TickQueue<>();
        private final TickQueue<FluidType> fluids = new TickQueue<>();
        private final WaitingBlocks waiting = new WaitingBlocks();
        /// The game time of the section, read as well by the threads saving chunks.
        private final AtomicLong time = new AtomicLong();
        private @Nullable ChunkPos ticket;

        RegionTicks(final SectionKey key) {
            this.key = key;
        }

        boolean scheduleBlock(final BlockPosition position, final TypedKey<BlockType> block, final int delay,
                              final TickPriority priority) {
            return added(blocks.schedule(position, block, trigger(delay), priority, scheduled.getAndIncrement()), position);
        }

        boolean scheduleFluid(final BlockPosition position, final FluidType fluid, final int delay) {
            return added(fluids.schedule(position, fluid, trigger(delay), TickPriority.NORMAL, scheduled.getAndIncrement()), position);
        }

        boolean await(final WaitingBlock block) {
            return added(waiting.add(block, scheduled.getAndIncrement()), block.position());
        }

        /// {@return the game time a tick is due at}: as many game ticks after the last run, the
        /// current game time; one due right away while ticks run waits for the next run
        private long trigger(final int delay) {
            return time.get() + Math.max(0, delay);
        }

        private boolean added(final boolean added, final BlockPosition position) {
            if (added && ticket == null) {
                final ChunkPos chunk = position.chunk();
                ticket = chunk;
                regionizer.addTicket(key.world(), chunk);
            }
            return added;
        }

        boolean isEmpty() {
            return blocks.isEmpty() && fluids.isEmpty() && waiting.isEmpty();
        }

        void clear() {
            blocks.clear();
            fluids.clear();
            waiting.clear();
            releaseTicket();
        }

        void releaseTicket() {
            final ChunkPos held = ticket;
            if (held != null) {
                ticket = null;
                regionizer.removeTicket(key.world(), held);
            }
        }
    }
}
