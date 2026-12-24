package fr.euphyllia.fidorial.server.schedulers;

import ca.spottedleaf.common.time.TickData;
import ca.spottedleaf.common.time.TickTime;
import ca.spottedleaf.common.util.TimeUtil;
import ca.spottedleaf.concurrentutil.collection.MultiThreadedQueue;
import ca.spottedleaf.concurrentutil.executor.queue.PrioritisedTaskQueue;
import ca.spottedleaf.concurrentutil.list.COWArrayList;
import ca.spottedleaf.concurrentutil.map.concurrent.longs.ConcurrentChainedLong2ReferenceHashTable;
import ca.spottedleaf.concurrentutil.numa.OSNuma;
import ca.spottedleaf.concurrentutil.scheduler.SchedulableTick;
import ca.spottedleaf.concurrentutil.scheduler.StealingScheduledThreadPool;
import ca.spottedleaf.concurrentutil.util.Priority;
import com.google.common.base.Preconditions;
import fr.euphyllia.fidorial.server.network.connection.OutboundFlusher;
import fr.euphyllia.fidorial.server.schedulers.tick.TickChange;
import fr.euphyllia.fidorial.server.schedulers.tick.TickSettings;
import fr.euphyllia.fidorial.server.schedulers.tick.TickState;
import fr.fidorial.scheduler.RegionObserver;
import fr.fidorial.scheduler.RegionTickHandler;
import fr.fidorial.scheduler.RegionTps;
import fr.fidorial.scheduler.RegionizedScheduler;
import fr.fidorial.scheduler.ScheduledTask;
import fr.fidorial.scheduler.TickRegion;
import fr.fidorial.world.ChunkPos;
import it.unimi.dsi.fastutil.ints.Int2IntMap;
import it.unimi.dsi.fastutil.ints.Int2IntOpenHashMap;
import it.unimi.dsi.fastutil.longs.Long2ReferenceOpenHashMap;
import net.kyori.adventure.key.Key;
import net.kyori.adventure.text.logger.slf4j.ComponentLogger;
import org.jspecify.annotations.Nullable;

import java.lang.management.ManagementFactory;
import java.lang.management.ThreadMXBean;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Optional;
import java.util.PriorityQueue;
import java.util.Set;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.locks.ReentrantLock;
import java.util.function.BooleanSupplier;
import java.util.function.Consumer;

/// Ticks the worlds on a pool of threads, in regions that follow what is loaded.
///
/// A world is cut into sections, squares of `1 << sectionShift` chunks. A section is
/// _occupied_ while it holds a loaded chunk, a ticket, or work waiting, and for a while after;
/// every section within [#createRadius] sections of an occupied one exists as well, empty: the
/// margin of what is loaded. Sections no farther from one another than [#MERGE_RADIUS] belong
/// to one region, ticked by a single thread at a time and on a single clock. Two regions therefore
/// always lie apart by a band where nothing is loaded, which nothing crosses within a game tick: what
/// interacts is ticked on one thread, in one order, as in vanilla.
///
/// Regions merge as soon as neither of them is running, or otherwise when the one running ends
/// its tick; they split when a region ends its tick with enough of its sections gone. A region never
/// takes in a section while it runs: the sections it would take form a region of their own, which
/// does not run either until it is merged into it.
///
/// The game keeps what it stores by section, its scheduled ticks or its block events: sections
/// never move, only the region running them changes. A region runs the [tick handlers][RegionTickHandler] for each of its active sections, phase by phase: every section's scheduled ticks,
/// then every section's block events, and so on.
public final class ThreadedRegionRegionizer implements RegionizedScheduler {

    /// Default section shift: sections of `1 << 5` = 32×32 chunks.
    public static final int DEFAULT_SECTION_SHIFT = 5;

    /// Largest accepted section shift: sections of `1 << 10` = 1024×1024 chunks.
    public static final int MAX_SECTION_SHIFT = 10;

    /// Sections are `1 << sectionShift` chunks wide. Set once from `threading.region-section-shift`
    /// when the regionizer is built, before any region thread or ticket exists.
    private static volatile int sectionShift = DEFAULT_SECTION_SHIFT;

    /// How far apart, in sections, two sections of the same region may lie at most: sections next to
    /// each other always belong to the same region.
    static final int MERGE_RADIUS = 1;

    /// The least margin, in chunks, a region keeps around what is loaded in it: farther than what
    /// happens at the edge of what is loaded reaches within a game tick.
    private static final int MARGIN_CHUNKS = 8;

    /// A region drops the sections nothing needs any longer once they make up at least one in this
    /// many of its sections, and then looks whether it splits.
    private static final int DEAD_SECTION_SHARE = 6;

    private static final ComponentLogger LOGGER = ComponentLogger.logger(ThreadedRegionRegionizer.class);

    private static final long TICK_INTERVAL_NS = TimeUnit.MILLISECONDS.toNanos(50L);

    private static final long TPS_WINDOW_NS = TimeUnit.SECONDS.toNanos(5L);

    /// How many game ticks a section stays active, its tick handlers running, once nothing needs it.
    private static final int MAX_EMPTY_TICKS = 20 * 60;

    private static final int MAX_IMMEDIATE_PER_TICK = 4096;

    private static final long STEAL_THRESHOLD_NS = TimeUnit.MILLISECONDS.toNanos(5L);

    private static final long TASK_TIME_SLICE_NS = TimeUnit.MILLISECONDS.toNanos(15L);

    private static final ThreadMXBean THREADS = ManagementFactory.getThreadMXBean();
    private static final boolean CPU_TIME_SUPPORTED = cpuTimeSupported();

    private final StealingScheduledThreadPool scheduler;
    /// How many sections around an occupied section exist with it, its margin: at least
    /// [#MARGIN_CHUNKS] chunks.
    private final int createRadius;
    private final ConcurrentMap<Key, WorldRegions> worlds = new ConcurrentHashMap<>();
    private final COWArrayList<RegionTickHandler> tickHandlers = new COWArrayList<>(RegionTickHandler.class);
    private final COWArrayList<RegionTickProfiler> tickProfilers = new COWArrayList<>(RegionTickProfiler.class);
    private final COWArrayList<RegionObserver> observers = new COWArrayList<>(RegionObserver.class);
    private final AtomicLong regionIds = new AtomicLong();

    private volatile boolean shutdown;

    private final Object tickChangeLock = new Object();
    /// The settings a new region starts from: every change made so far, but the steps.
    private volatile TickSettings tickDefaults = TickSettings.DEFAULT;
    /// Every tick change made, in order: each region applies those it has not yet at its next tick.
    /// Only touched holding [#tickChangeLock].
    private final List<TickChange> tickChanges = new ArrayList<>();
    private volatile int tickChangeCount;

    @SuppressWarnings("StaticAssignmentInConstructor") // set once from the config, before any region exists
    public ThreadedRegionRegionizer(final int workerThreads, final int sectionShift) {
        if (sectionShift < 0 || sectionShift > MAX_SECTION_SHIFT) {
            throw new IllegalArgumentException("Region section shift must be between 0 and " + MAX_SECTION_SHIFT
                    + ", got " + sectionShift);
        }
        ThreadedRegionRegionizer.sectionShift = sectionShift;
        final int size = 1 << sectionShift;
        this.createRadius = Math.max(1, (MARGIN_CHUNKS + size - 1) >> sectionShift);

        final AtomicInteger id = new AtomicInteger();
        this.scheduler = new StealingScheduledThreadPool(
                r -> new RegionTickThread(r, "fidorial-region-worker-" + id.incrementAndGet()),
                OSNuma.getNativeInstance());
        this.scheduler.setThreadAllocation(
                allocateThreads(workerThreads), STEAL_THRESHOLD_NS, TASK_TIME_SLICE_NS);

        LOGGER.info("Region pool started with {} workers, sections of {}x{} chunks (section shift {}), "
                + "a margin of {} sections around what is loaded", workerThreads, size, size, sectionShift, createRadius);
    }

    /// {@return the section shift: a section is {@code 1 << sectionShift()} chunks wide}
    public static int sectionShift() {
        return sectionShift;
    }

    /// {@return the width of a section, in chunks}
    public static int sectionSize() {
        return 1 << sectionShift;
    }

    /// {@return the section coordinate of a chunk coordinate}
    ///
    /// @param chunkCoord a chunk X or Z coordinate
    public static int chunkToSection(final int chunkCoord) {
        return chunkCoord >> sectionShift;
    }

    /// {@return how many sections around an occupied section belong to its region with it}: its
    /// margin, at least 8 chunks wide
    public int marginSections() {
        return createRadius;
    }

    private static long sectionKey(final int sectionX, final int sectionZ) {
        return ChunkPos.chunkKey(sectionX, sectionZ);
    }

    private static long sectionKeyOf(final ChunkPos chunk) {
        final int shift = sectionShift;
        return sectionKey(chunk.x() >> shift, chunk.z() >> shift);
    }

    private static Int2IntMap allocateThreads(final int workerThreads) {
        final int threads = Math.max(1, workerThreads);
        final int nodes = Math.max(1, OSNuma.getNativeInstance().getTotalNumaNodes());
        final Int2IntMap allocation = new Int2IntOpenHashMap(nodes);
        for (int i = 0; i < threads; i++) {
            allocation.mergeInt(i % nodes, 1, Integer::sum);
        }
        return allocation;
    }

    private WorldRegions world(final Key world) {
        return worlds.computeIfAbsent(world, WorldRegions::new);
    }

    @Override
    public boolean execute(final Key worldName, final ChunkPos pos, final Runnable task) {
        return enqueue(worldName, pos, task, 0L);
    }

    /// Runs the task right away if the current thread owns the chunk, and schedules it otherwise.
    public boolean runOrExecute(final Key worldName, final ChunkPos pos, final Runnable task) {
        if (isOwnedByCurrentThread(worldName, pos)) {
            task.run();
            return true;
        }
        return execute(worldName, pos, task);
    }

    @Override
    public boolean executeDelayed(final Key worldName, final ChunkPos pos, final Runnable task, final long delayTicks) {
        return enqueue(worldName, pos, task, Math.max(0L, delayTicks));
    }

    /// {@inheritDoc}
    ///
    /// Run a first time after its delay, the task is queued back a period after each run, counted
    /// from the tick it was due, until it is cancelled.
    @Override
    public Optional<ScheduledTask> executeRepeating(final Key worldName, final ChunkPos pos, final Consumer<ScheduledTask> task,
                                                    final long delayTicks, final long periodTicks) {
        final RepeatingTask repeating = new RepeatingTask(task, () -> {
        }, delayTicks, periodTicks);
        return enqueue(worldName, pos, repeating, repeating.delayTicks()) ? Optional.of(repeating) : Optional.empty();
    }

    @Override
    public boolean isOwnedByCurrentThread(final Key worldName, final ChunkPos pos) {
        return RegionTickThread.owns(worldName, pos);
    }

    private boolean enqueue(final Key worldName, final ChunkPos pos, final Runnable task, final long delayTicks) {
        if (shutdown) {
            return false;
        }
        final WorldRegions world = world(worldName);
        final long key = sectionKeyOf(pos);
        final Section known = world.sections.get(key);
        if (known != null && known.offer(task, delayTicks)) {
            notifyTasks(known, delayTicks);
            return true;
        }
        final Section section;
        world.lock.lock();
        try {
            if (shutdown || world.forgotten) {
                return false;
            }
            // nothing occupies it, or it was dropped: it becomes occupied for a while, so that a
            // region runs what it is given
            section = world.occupy(key);
            if (!section.offer(task, delayTicks)) {
                throw new IllegalStateException("Section " + section + " was dropped while occupied");
            }
        } finally {
            world.lock.unlock();
        }
        notifyTasks(section, delayTicks);
        return true;
    }

    private void notifyTasks(final Section section, final long delayTicks) {
        if (delayTicks > 0L) {
            return; // waits for a tick of its region anyway
        }
        final Region region = section.region;
        if (region != null) {
            region.hasTasksHint = true;
            scheduler.notifyTasks(region);
        }
    }

    /// Notes a chunk the world just loaded: the region around keeps it, with its margin.
    public void addChunk(final Key worldName, final int chunkX, final int chunkZ) {
        addPresence(worldName, new ChunkPos(chunkX, chunkZ), false);
    }

    /// Notes a chunk the world just unloaded.
    public void removeChunk(final Key worldName, final int chunkX, final int chunkZ) {
        removePresence(worldName, new ChunkPos(chunkX, chunkZ), false);
    }

    /// Keeps the section of a chunk active, its tick handlers running: a player, a mob, or work
    /// waiting there.
    public void addTicket(final Key worldName, final ChunkPos pos) {
        addPresence(worldName, pos, true);
    }

    public void removeTicket(final Key worldName, final ChunkPos pos) {
        removePresence(worldName, pos, true);
    }

    public void moveTicket(final Key worldName, final ChunkPos from, final ChunkPos to) {
        if (sectionKeyOf(from) == sectionKeyOf(to)) {
            return;
        }
        addTicket(worldName, to);
        removeTicket(worldName, from);
    }

    /// Keeps the section of a chunk active for a while, its tick handlers running, for what is to tick there: as
    /// long as it is, when told again on each of its ticks. Unlike a [ticket][#addTicket], there is
    /// nothing to give back. Does nothing for a section no region holds.
    public void keepActive(final Key worldName, final ChunkPos pos) {
        keepActive(worldName, chunkToSection(pos.x()), chunkToSection(pos.z()));
    }

    /// Keeps a section active for a while, as [#keepActive(Key, ChunkPos)] does.
    ///
    /// @param sectionX the X coordinate of the section
    /// @param sectionZ the Z coordinate of the section
    public void keepActive(final Key worldName, final int sectionX, final int sectionZ) {
        final WorldRegions world = worlds.get(worldName);
        final Section section = world == null ? null : world.sections.get(sectionKey(sectionX, sectionZ));
        if (section != null) {
            section.needed = true;
        }
    }

    private void addPresence(final Key worldName, final ChunkPos pos, final boolean ticket) {
        if (shutdown) {
            return;
        }
        final WorldRegions world = world(worldName);
        final long key = sectionKeyOf(pos);
        Section section = world.sections.get(key);
        // an occupied section stays so while something is in it: only the first one needs the lock
        if (section == null || !incrementIfPositive(section.presence)) {
            world.lock.lock();
            try {
                if (world.forgotten) {
                    return;
                }
                section = world.occupy(key);
                section.presence.incrementAndGet();
            } finally {
                world.lock.unlock();
            }
        }
        if (ticket) {
            section.tickets.incrementAndGet();
            section.idleTicks = 0;
        }
    }

    private void removePresence(final Key worldName, final ChunkPos pos, final boolean ticket) {
        final WorldRegions world = worlds.get(worldName);
        final Section section = world == null ? null : world.sections.get(sectionKeyOf(pos));
        if (section == null) {
            if (!shutdown && world != null) {
                LOGGER.debug("Nothing to remove from the section of {} in {}", pos, worldName);
            }
            return;
        }
        if (ticket) {
            decrementIfPositive(section.tickets);
        }
        // left occupied: the section is let go once idle long enough, at the end of a tick of its region
        decrementIfPositive(section.presence);
    }

    private static boolean incrementIfPositive(final AtomicInteger counter) {
        int current = counter.get();
        while (current > 0) {
            final int witness = counter.compareAndExchange(current, current + 1);
            if (witness == current) {
                return true;
            }
            current = witness;
        }
        return false;
    }

    private static void decrementIfPositive(final AtomicInteger counter) {
        counter.updateAndGet(count -> Math.max(0, count - 1));
    }

    /// Stops the regions of a world the server unloaded, and forgets its sections: what waits there
    /// goes with the world. A region running ends its run first.
    ///
    /// @return when no region of the world runs any longer: completed on the thread of the last one,
    ///         which never sees it complete if it waits for it
    public CompletableFuture<@Nullable Void> forgetWorld(final Key worldKey) {
        final WorldRegions world = worlds.remove(worldKey);
        if (world == null) {
            return CompletableFuture.completedFuture(null);
        }
        world.lock.lock();
        try {
            world.forgotten = true;
            for (final Region region : List.copyOf(world.regions)) {
                if (region.state != RegionState.TICKING) {
                    world.kill(region);
                }
            }
            world.stopIfForgotten();
        } finally {
            world.lock.unlock();
        }
        return world.stopped;
    }

    /// {@return whether the current thread is ticking a region whose tick runs game logic}
    ///
    /// `true` outside region threads.
    public static boolean isGameTick() {
        if (!(Thread.currentThread() instanceof final RegionTickThread self)) {
            return true;
        }
        final Region region = self.currentRegion;
        return region == null || region.gameTick;
    }

    public TickSettings tickDefaults() {
        return tickDefaults;
    }

    /// Applies a tick change to every region, each on its own thread at its next tick, and to the
    /// regions started after it. Changes are serialised so every region sees them in the same order.
    public void changeTicking(final TickChange change) {
        synchronized (tickChangeLock) {
            tickDefaults = change.applyTo(tickDefaults);
            tickChanges.add(change);
            tickChangeCount = tickChanges.size();
        }
    }

    public void registerTickHandler(final RegionTickHandler handler) {
        tickHandlers.add(handler);
    }

    private static boolean cpuTimeSupported() {
        try {
            if (!THREADS.isThreadCpuTimeSupported()) return false;
            if (!THREADS.isThreadCpuTimeEnabled()) THREADS.setThreadCpuTimeEnabled(true);
            return THREADS.isThreadCpuTimeEnabled();
        } catch (final UnsupportedOperationException | SecurityException e) {
            LOGGER.warn("Per-thread CPU time is unavailable, falling back to tick occupancy", e);
            return false;
        }
    }

    private static long currentThreadCpuNanos() {
        if (!CPU_TIME_SUPPORTED) return -1L;
        final long cpu = THREADS.getCurrentThreadCpuTime();
        return cpu < 0 ? -1L : cpu;
    }

    private @Nullable Region regionAt(final Key worldName, final ChunkPos pos) {
        final WorldRegions world = worlds.get(worldName);
        if (world == null) {
            return null;
        }
        final Section section = world.sections.get(sectionKeyOf(pos));
        return section == null ? null : section.region;
    }

    /// Snapshot of the region that owns the given chunk, or `null` when
    /// no region is active there (or when it has not ticked enough yet).
    public @Nullable RegionTpsSnapshot snapshotAt(final Key worldName, final ChunkPos pos) {
        final Region region = regionAt(worldName, pos);
        return region == null ? null : region.snapshot();
    }

    /// {@return whether a chunk lies in the region of a section}: the region a tick profiler was
    /// told about by that section, out of all those it holds
    public boolean inRegionOf(final Key worldName, final ChunkPos chunk, final int sectionX, final int sectionZ) {
        final WorldRegions world = worlds.get(worldName);
        if (world == null) {
            return false;
        }
        final Section section = world.sections.get(sectionKey(sectionX, sectionZ));
        return section != null && section.region != null && section.region == regionAt(worldName, chunk);
    }

    @Override
    public Optional<RegionTps> tpsAt(final Key worldName, final ChunkPos pos) {
        Preconditions.checkArgument(worldName != null, "The world must not be null");
        Preconditions.checkArgument(pos != null, "The chunk must not be null");
        return Optional.ofNullable(snapshotAt(worldName, pos));
    }

    @Override
    public List<RegionTpsSnapshot> tpsSnapshots() {
        final List<RegionTpsSnapshot> out = new ArrayList<>();
        for (final WorldRegions world : worlds.values()) {
            for (final Region region : world.regions) {
                final RegionTpsSnapshot snapshot = region.snapshot();
                if (snapshot != null) out.add(snapshot);
            }
        }
        out.sort(Comparator.comparingDouble(RegionTpsSnapshot::tps));
        return out;
    }

    public @Nullable String describeOwningThread(final Key worldName, final ChunkPos pos) {
        final Region region = regionAt(worldName, pos);
        if (region == null) {
            return null;
        }
        final Thread owner = region.tickingThread;
        return owner == null
                ? "region " + region + " is idle (no thread currently ticking it)"
                : "[thread=" + owner.getName() + ",class=" + owner.getClass().getName() + "]";
    }

    public void addTickProfiler(final RegionTickProfiler profiler) {
        tickProfilers.add(profiler);
    }

    public void removeTickProfiler(final RegionTickProfiler profiler) {
        tickProfilers.remove(profiler);
    }

    @Override
    public int regionSectionShift() {
        return sectionShift;
    }

    @Override
    public List<TickRegion> regions() {
        final List<TickRegion> out = new ArrayList<>();
        for (final WorldRegions world : worlds.values()) {
            out.addAll(world.regions);
        }
        return out;
    }

    @Override
    public void addObserver(final RegionObserver observer) {
        Preconditions.checkArgument(observer != null, "The observer must not be null");
        observers.add(observer);
    }

    @Override
    public void removeObserver(final RegionObserver observer) {
        Preconditions.checkArgument(observer != null, "The observer must not be null");
        observers.remove(observer);
    }

    private static void tell(final RegionObserver[] observers, final Consumer<RegionObserver> event) {
        for (final RegionObserver observer : observers) {
            try {
                event.accept(observer);
            } catch (final Throwable ex) {
                LOGGER.error("Error in the region observer {}", observer.getClass().getName(), ex);
            }
        }
    }

    public void shutdown() {
        shutdown = true;
        scheduler.halt();
        if (!scheduler.join(TimeUnit.SECONDS.toMillis(5L))) {
            LOGGER.warn("Region workers did not stop within 5s");
        }
        worlds.clear();
        LOGGER.info("Region workers stopped");
    }

    /// The tick performance of a region over the last few seconds.
    ///
    /// @param sectionX    the section the region is reported by, one of those it holds
    /// @param sectionZ    the section the region is reported by, one of those it holds
    /// @param msptAvg     the average time per tick, in milliseconds, counting the tasks the region
    ///                    ran between two ticks
    /// @param tickMsptAvg the average time of the ticks alone, in milliseconds: what is left of
    ///                    `msptAvg` is the time of the tasks run between them
    public record RegionTpsSnapshot(
            Key world,
            int sectionX,
            int sectionZ,
            double tps,
            double msptAvg,
            double tickMsptAvg,
            double cpuPercent,
            int queuedTasks,
            int tickets)
            implements RegionTps {

        @Override
        public int originChunkX() {
            return sectionX << sectionShift;
        }

        @Override
        public int originChunkZ() {
            return sectionZ << sectionShift;
        }
    }

    private record DelayedTask(Runnable task, long delayTicks, long sequence) {
    }

    private record ScheduledDelayedTask(Runnable task, long executeAtTick, long sequence) {
        static final Comparator<ScheduledDelayedTask> ORDER = Comparator
                .comparingLong(ScheduledDelayedTask::executeAtTick)
                .thenComparingLong(ScheduledDelayedTask::sequence);
    }

    private enum RegionState {
        /// May start running.
        READY,
        /// Running, its tick or its tasks: it takes in no section.
        TICKING,
        /// Waits to be merged into a region running: does not run meanwhile.
        TRANSIENT,
        /// Merged into another region, or split: no longer used.
        DEAD
    }

    /// The sections and regions of one world. What changes which region a section belongs to, or
    /// the state of a region, only happens holding [#lock].
    private final class WorldRegions {

        final Key key;
        final ReentrantLock lock = new ReentrantLock();
        final ConcurrentChainedLong2ReferenceHashTable<Section> sections = new ConcurrentChainedLong2ReferenceHashTable<>();
        final Set<Region> regions = ConcurrentHashMap.newKeySet();
        /// Whether the server unloaded this world: its regions stop, and no other starts. Only
        /// touched holding [#lock].
        boolean forgotten;

        /// Completed once this world is forgotten and its last region stopped.
        final CompletableFuture<@Nullable Void> stopped = new CompletableFuture<>();

        WorldRegions(final Key key) {
            this.key = key;
        }

        /// {@return the section of a key, occupied}: created when missing, with its margin, and put in
        /// a region. Holding [#lock].
        Section occupy(final long key) {
            final List<Section> fresh = new ArrayList<>();
            final Section section = sectionAt(key, fresh);
            if (!section.occupied) {
                markOccupied(section, fresh);
            }
            assignRegions(fresh);
            return section;
        }

        private Section sectionAt(final long key, final List<Section> fresh) {
            Section section = sections.get(key);
            if (section == null) {
                section = new Section((int) (key >> 32), (int) key);
                sections.put(key, section);
                fresh.add(section);
            }
            return section;
        }

        private void markOccupied(final Section section, final List<Section> fresh) {
            section.occupied = true;
            final int radius = createRadius;
            for (int dx = -radius; dx <= radius; dx++) {
                for (int dz = -radius; dz <= radius; dz++) {
                    if ((dx | dz) != 0) {
                        sectionAt(sectionKey(section.sectionX + dx, section.sectionZ + dz), fresh).occupiedNeighbours++;
                    }
                }
            }
        }

        private void markVacant(final Section section) {
            section.occupied = false;
            final int radius = createRadius;
            for (int dx = -radius; dx <= radius; dx++) {
                for (int dz = -radius; dz <= radius; dz++) {
                    if ((dx | dz) != 0) {
                        final Section neighbour = sections.get(sectionKey(section.sectionX + dx, section.sectionZ + dz));
                        if (neighbour != null) {
                            neighbour.occupiedNeighbours--;
                        }
                    }
                }
            }
        }

        /// Puts sections just created in a region: the one of the sections around them, merging the
        /// regions they bring together; a region of their own otherwise.
        private void assignRegions(final List<Section> fresh) {
            if (fresh.isEmpty()) {
                return;
            }
            final Set<Region> nearby = new LinkedHashSet<>();
            for (final Section section : fresh) {
                for (int dx = -MERGE_RADIUS; dx <= MERGE_RADIUS; dx++) {
                    for (int dz = -MERGE_RADIUS; dz <= MERGE_RADIUS; dz++) {
                        final Section neighbour = sections.get(sectionKey(section.sectionX + dx, section.sectionZ + dz));
                        if (neighbour != null && neighbour.region != null) {
                            nearby.add(neighbour.region);
                        }
                    }
                }
            }
            // into a region not running, the largest, which moves the fewest sections
            Region target = null;
            for (final Region region : nearby) {
                if (region.state != RegionState.TICKING
                        && (target == null || region.members.size() > target.members.size())) {
                    target = region;
                }
            }
            final boolean created = target == null;
            if (target == null) {
                target = newRegion(null);
            }
            for (final Section section : fresh) {
                target.addMember(section);
            }
            for (final Region region : nearby) {
                if (region == target) {
                    continue;
                }
                if (region.state == RegionState.TICKING) {
                    // taken in once it ends its tick
                    target.mergeIntoLater.add(region);
                    region.expectingMergeFrom.add(target);
                } else {
                    mergeInto(region, target);
                }
            }
            if (!target.mergeIntoLater.isEmpty()) {
                target.state = RegionState.TRANSIENT;
            }
            target.refreshSnapshot();
            if (created) {
                schedule(target);
            } else {
                target.hasTasksHint = true;
                scheduler.notifyTasks(target);
            }
        }

        /// {@return a new region}, with the clock and the settings of the region it splits from, if
        /// any. Holding [#lock].
        private Region newRegion(final @Nullable Region splitFrom) {
            final Region region = new Region(this, regionIds.incrementAndGet());
            if (splitFrom == null) {
                synchronized (tickChangeLock) {
                    region.tickState = new TickState(tickDefaults);
                    region.appliedChanges = tickChanges.size();
                }
            } else {
                region.tickState = splitFrom.tickState.copy();
                region.appliedChanges = splitFrom.appliedChanges;
                region.currentTick = splitFrom.currentTick;
            }
            regions.add(region);
            return region;
        }

        private void schedule(final Region region) {
            tell(observers.getArray(), observer -> observer.created(region));
            region.startSchedule(System.nanoTime());
            region.hasTasksHint = true;
            scheduler.schedule(region);
            LOGGER.debug("Region created: {}", region);
        }

        /// Merges a region not running into another one, which is not running either, or is ending
        /// its tick on the current thread. Holding [#lock].
        private void mergeInto(final Region from, final Region into) {
            // one clock: the later one, so that it never goes back; what waits for a tick still
            // waits as many
            final long tick = Math.max(from.currentTick, into.currentTick);
            from.shiftDelayed(tick - from.currentTick);
            into.shiftDelayed(tick - into.currentTick);
            into.currentTick = tick;

            for (final Section section : from.members) {
                into.addMember(section);
            }
            from.members.clear();
            for (final Region later : from.mergeIntoLater) {
                later.expectingMergeFrom.remove(from);
                if (later != into) {
                    into.mergeIntoLater.add(later);
                    later.expectingMergeFrom.add(into);
                }
            }
            from.mergeIntoLater.clear();
            if (!into.mergeIntoLater.isEmpty()) {
                into.state = RegionState.TRANSIENT;
            }
            into.refreshSnapshot();
            into.hasTasksHint = true;
            tell(observers.getArray(), observer -> observer.merged(from, into));
            kill(from);
            LOGGER.debug("Region {} merged into {}", from, into);
        }

        private void kill(final Region region) {
            region.state = RegionState.DEAD;
            region.refreshSnapshot();
            regions.remove(region);
            scheduler.cancel(region);
            tell(observers.getArray(), observer -> observer.removed(region));
            stopIfForgotten();
        }

        /// Tells that the world stopped, once forgotten with no region left. Holding [#lock].
        void stopIfForgotten() {
            if (forgotten && regions.isEmpty() && stopped.complete(null)) {
                LOGGER.debug("Regions of {} stopped", key.asString());
            }
        }

        /// Starts running a region, for its tick or its tasks.
        ///
        /// @return `false` if it is not to run: merged, or waiting to be
        boolean tryMarkTicking(final Region region) {
            lock.lock();
            try {
                if (forgotten || region.state != RegionState.READY) {
                    return false;
                }
                region.state = RegionState.TICKING;
                return true;
            } finally {
                lock.unlock();
            }
        }

        /// Ends the run of a region: takes in the regions waiting for it, then, at the end of a
        /// tick, lets go of the sections nothing needs any longer and splits what lies apart.
        ///
        /// @param endOfTick whether a tick ends, rather than tasks
        /// @return `false` if the region is no longer used: split, or its world unloaded
        boolean markNotTicking(final Region region, final boolean endOfTick) {
            lock.lock();
            try {
                if (forgotten) {
                    kill(region);
                    return false;
                }
                for (final Region from : List.copyOf(region.expectingMergeFrom)) {
                    mergeInto(from, region);
                }
                if (!region.mergeIntoLater.isEmpty()) {
                    // took in a region waiting for another one still running: waits for it too
                    region.state = RegionState.TRANSIENT;
                    return true;
                }
                region.state = RegionState.READY;
                if (endOfTick) {
                    vacateIdle(region);
                    dropDeadSections(region);
                }
                return region.state != RegionState.DEAD;
            } finally {
                lock.unlock();
            }
        }

        /// Lets go of the sections of a region that hold nothing, and have been idle long enough.
        private void vacateIdle(final Region region) {
            for (final Section section : region.members) {
                if (section.occupied && section.presence.get() == 0 && section.idleTicks >= MAX_EMPTY_TICKS
                        && !section.hasWork()) {
                    markVacant(section);
                }
            }
        }

        private void dropDeadSections(final Region region) {
            final List<Section> dead = new ArrayList<>();
            for (final Section section : region.members) {
                if (section.isDead()) {
                    dead.add(section);
                }
            }
            final int total = region.members.size();
            if (dead.isEmpty() || (dead.size() < total && dead.size() * DEAD_SECTION_SHARE < total)) {
                return;
            }
            boolean dropped = false;
            for (final Section section : dead) {
                if (!section.drop()) {
                    continue; // given work since: kept until it is done
                }
                sections.remove(section.key, section);
                region.members.remove(section);
                section.region = null;
                dropped = true;
            }
            if (region.members.isEmpty()) {
                kill(region);
                LOGGER.debug("Region removed: {}", region);
                return;
            }
            region.refreshSnapshot();
            if (dropped) {
                split(region);
            }
        }

        /// Splits a region into the parts of it lying apart, each a region of its own. Holding
        /// [#lock], at the end of a tick of the region.
        private void split(final Region region) {
            final int radius = Math.max(MERGE_RADIUS, createRadius);
            final Long2ReferenceOpenHashMap<Section> remaining = new Long2ReferenceOpenHashMap<>(region.members.size());
            for (final Section section : region.members) {
                remaining.put(section.key, section);
            }
            final List<List<Section>> parts = new ArrayList<>();
            while (!remaining.isEmpty()) {
                final Iterator<Section> first = remaining.values().iterator();
                final List<Section> part = new ArrayList<>();
                part.add(first.next());
                first.remove();
                for (int index = 0; index < part.size() && !remaining.isEmpty(); index++) {
                    final Section at = part.get(index);
                    for (int dx = -radius; dx <= radius; dx++) {
                        for (int dz = -radius; dz <= radius; dz++) {
                            final Section near = remaining.remove(sectionKey(at.sectionX + dx, at.sectionZ + dz));
                            if (near != null) {
                                part.add(near);
                            }
                        }
                    }
                }
                parts.add(part);
            }
            if (parts.size() == 1) {
                return;
            }
            final List<Region> split = new ArrayList<>(parts.size());
            for (final List<Section> part : parts) {
                final Region into = newRegion(region);
                for (final Section section : part) {
                    into.addMember(section);
                }
                into.refreshSnapshot();
                into.startSchedule(region.nextScheduledStart());
                into.hasTasksHint = true;
                scheduler.schedule(into);
                split.add(into);
            }
            region.members.clear();
            region.state = RegionState.DEAD;
            region.refreshSnapshot();
            regions.remove(region);
            tellSplit(region, List.copyOf(split));
            LOGGER.debug("Region {} split in {}", region, parts.size());
        }

        /// Tells the observers about a split. The parts are already scheduled, but none of them runs before
        /// [#lock] is released.
        private void tellSplit(final Region from, final List<Region> into) {
            final RegionObserver[] watching = observers.getArray();
            tell(watching, observer -> observer.split(from, into));
            for (final Region part : into) {
                tell(watching, observer -> observer.created(part));
            }
            tell(watching, observer -> observer.removed(from));
        }
    }

    /// A square of `1 << sectionShift` chunks: what the game stores its data by, and what
    /// regions are made of.
    private static final class Section {

        final int sectionX;
        final int sectionZ;
        final long key;

        /// The loaded chunks and the tickets in this section: while there is any, it is occupied.
        final AtomicInteger presence = new AtomicInteger();
        /// The tickets in this section: while there is any, it is active.
        final AtomicInteger tickets = new AtomicInteger();
        /// How many game ticks this section has had no ticket and no work: once
        /// [#MAX_EMPTY_TICKS], it is no longer active. Written by the thread running its region,
        /// and set back to zero by the threads giving it a ticket or work.
        volatile int idleTicks = MAX_EMPTY_TICKS;
        /// Set to have this section active, whatever thread asks for it, until the end of the tick its region
        /// runs then: it is no longer idle from there on.
        volatile boolean needed;

        /// Whether this section is occupied: it keeps its margin. Only touched holding the lock of its world.
        boolean occupied;
        /// How many occupied sections have this one in their margin. Only touched holding the lock
        /// of its world.
        int occupiedNeighbours;
        /// The region this section belongs to. Only written holding the lock of its world.
        volatile @Nullable Region region;
        /// Whether this section was dropped: work given to it goes to the section taking its place.
        /// Only written holding this section's monitor and the lock of its world.
        private boolean dropped;

        final PrioritisedTaskQueue immediate = new PrioritisedTaskQueue();
        final MultiThreadedQueue<DelayedTask> incomingDelayed = new MultiThreadedQueue<>();
        /// Only touched by the thread running the region of this section.
        final PriorityQueue<ScheduledDelayedTask> delayed = new PriorityQueue<>(ScheduledDelayedTask.ORDER);
        final AtomicInteger pendingDelayed = new AtomicInteger();
        final AtomicLong sequence = new AtomicLong();

        Section(final int sectionX, final int sectionZ) {
            this.sectionX = sectionX;
            this.sectionZ = sectionZ;
            this.key = sectionKey(sectionX, sectionZ);
        }

        /// Queues work on this section.
        ///
        /// @return `false` if this section was dropped: the work goes to the one taking its place
        synchronized boolean offer(final Runnable task, final long delayTicks) {
            if (dropped) {
                return false;
            }
            if (delayTicks <= 0L) {
                immediate.queueTask(task, Priority.NORMAL);
            } else {
                pendingDelayed.incrementAndGet();
                incomingDelayed.add(new DelayedTask(task, delayTicks, sequence.getAndIncrement()));
            }
            idleTicks = 0;
            return true;
        }

        /// Drops this section, unless it was given work since it was found dead.
        ///
        /// @return `true` if it was dropped
        synchronized boolean drop() {
            if (hasWork() || presence.get() > 0) {
                return false;
            }
            dropped = true;
            return true;
        }

        boolean hasWork() {
            return !immediate.hasNoScheduledTasks() || pendingDelayed.get() > 0 || !delayed.isEmpty();
        }

        /// {@return whether this section is no longer needed}: neither occupied nor in the margin of
        /// an occupied one
        boolean isDead() {
            return !occupied && occupiedNeighbours == 0;
        }

        /// {@return whether the tick handlers run for this section}: it has a ticket, work, or something
        /// to tick, or had any of them not long ago
        boolean isActive() {
            return needed || idleTicks < MAX_EMPTY_TICKS;
        }

        @Override
        public String toString() {
            return "Section[" + sectionX + "," + sectionZ + "]";
        }
    }

    /// A group of sections lying close together, run by a single thread at a time on one clock.
    final class Region extends SchedulableTick implements TickRegion {

        final WorldRegions world;
        final long regionId;

        /// Only written holding the lock of the world.
        volatile RegionState state = RegionState.READY;
        /// Only touched holding the lock of the world.
        final LinkedHashSet<Section> members = new LinkedHashSet<>();
        /// The sections of this region, for the thread running it. Only written holding the lock of
        /// the world, while this region does not run, or as it ends its run on that thread.
        private volatile Section[] owned = new Section[0];
        /// The regions running, which this one waits to be merged into. Only touched holding the
        /// lock of the world.
        final Set<Region> mergeIntoLater = new HashSet<>();
        /// The regions waiting for this one to end its run to be merged into it. Only touched holding
        /// the lock of the world.
        final Set<Region> expectingMergeFrom = new HashSet<>();

        volatile @Nullable Thread tickingThread;

        /// Whether a section of this region may have tasks waiting.
        volatile boolean hasTasksHint;

        private TickState tickState = new TickState(TickSettings.DEFAULT);
        private int appliedChanges;

        /// Whether the tick in progress runs game logic. Only read on this region's thread.
        boolean gameTick = true;

        private long currentTick;

        private final Object tpsLock = new Object();
        private final TickData tickData = new TickData(TPS_WINDOW_NS);
        /// The same ticks without the tasks run between them, to tell the two apart.
        private final TickData tickOnlyData = new TickData(TPS_WINDOW_NS);
        private long previousTickStart = TimeUtil.DEADLINE_NOT_SET;
        private long intermediateTimeNS;
        private long intermediateTimeCpuNS;

        Region(final WorldRegions world, final long regionId) {
            this.world = world;
            this.regionId = regionId;
        }

        private void addMember(final Section section) {
            members.add(section);
            section.region = this;
        }

        private void refreshSnapshot() {
            owned = members.toArray(new Section[0]);
        }

        @Override
        public long id() {
            return regionId;
        }

        @Override
        public Key world() {
            return world.key;
        }

        @Override
        public long[] sections() {
            final Section[] sections = owned;
            final long[] keys = new long[sections.length];
            for (int i = 0; i < sections.length; i++) {
                keys[i] = sections[i].key;
            }
            return keys;
        }

        @Override
        public int loadedChunks() {
            int chunks = 0;
            for (final Section section : owned) {
                chunks += Math.max(0, section.presence.get() - section.tickets.get());
            }
            return chunks;
        }

        boolean covers(final Key worldName, final ChunkPos pos) {
            if (!world.key.equals(worldName)) {
                return false;
            }
            final Section section = world.sections.get(sectionKeyOf(pos));
            return section != null && section.region == this;
        }

        private void startSchedule(final long nanos) {
            setScheduledStart(nanos);
        }

        /// {@return when the tick after the one in progress starts}: the parts of a region split at
        /// the end of a tick go on from there
        private long nextScheduledStart() {
            final long start = getScheduledStart();
            return (start == TimeUtil.DEADLINE_NOT_SET ? System.nanoTime() : start) + tickState.nanosPerTick();
        }

        /// Shifts the deadlines of the delayed tasks of this region, its clock moving by as much.
        private void shiftDelayed(final long ticks) {
            if (ticks == 0L) {
                return;
            }
            for (final Section section : members) {
                if (section.delayed.isEmpty()) {
                    continue;
                }
                final List<ScheduledDelayedTask> waiting = new ArrayList<>(section.delayed);
                section.delayed.clear();
                for (final ScheduledDelayedTask task : waiting) {
                    section.delayed.add(new ScheduledDelayedTask(task.task(), task.executeAtTick() + ticks, task.sequence()));
                }
            }
        }

        @Override
        public boolean hasTasks() {
            return hasTasksHint && state == RegionState.READY;
        }

        @Override
        public boolean runTasks(final BooleanSupplier canContinue) {
            final long start = System.nanoTime();
            final long startCpu = currentThreadCpuNanos();
            // the pool never runs the tick and the tasks of a region at once
            final boolean alive = world.tryMarkTicking(this) ? runTasksMarked(canContinue, start) : state != RegionState.DEAD;
            final long endCpu = currentThreadCpuNanos();
            intermediateTimeNS += System.nanoTime() - start;
            if (startCpu >= 0 && endCpu >= 0) {
                intermediateTimeCpuNS += Math.max(0L, endCpu - startCpu);
            }
            return alive;
        }

        private boolean runTasksMarked(final BooleanSupplier canContinue, final long start) {
            final RegionObserver[] watching = observers.getArray();
            tell(watching, observer -> observer.tasksStarted(this, start));
            enter();
            try {
                drainTasks(canContinue, Integer.MAX_VALUE);
            } catch (final Throwable ex) {
                LOGGER.error("Error in the tasks of {}", this, ex);
            } finally {
                exit();
            }
            final long end = System.nanoTime();
            tell(watching, observer -> observer.tasksEnded(this, start, end));
            return world.markNotTicking(this, false);
        }

        @Override
        public boolean runTick() {
            final RegionTickProfiler[] profilers = tickProfilers.getArray();
            for (final RegionTickProfiler profiler : profilers) {
                profiler.heartbeat();
            }

            final long scheduledStart = getScheduledStart();
            final long tickStart = System.nanoTime();
            final long tickStartCpu = currentThreadCpuNanos();

            final boolean ticked = world.tryMarkTicking(this);
            final boolean alive = ticked ? tickMarked(tickStart) : state != RegionState.DEAD;
            if (!alive) {
                return false;
            }
            if (ticked) {
                final long taskNanos = intermediateTimeNS;
                final long durationNanos = recordTick(scheduledStart, tickStart, tickStartCpu);
                final Section[] sections = owned;
                if (sections.length > 0) {
                    final Section reported = sections[0];
                    for (final RegionTickProfiler profiler : profilers) {
                        try {
                            profiler.reportRegionTick(world.key, reported.sectionX, reported.sectionZ, durationNanos, taskNanos);
                        } catch (final Throwable ex) {
                            LOGGER.error("Error in a tick profiler of {}", this, ex);
                        }
                    }
                }
            }
            scheduleNextTick(scheduledStart);
            return true;
        }

        private boolean tickMarked(final long start) {
            final RegionObserver[] watching = observers.getArray();
            tell(watching, observer -> observer.tickStarted(this, start));
            enter();
            try {
                currentTick++;
                gameTick = tickState.beginTick();
                // after the tick begins, as the tasks used to carry them: a change takes effect on the next one
                applyTickChanges();
                final Section[] sections = owned;
                drainTasks(() -> true, MAX_IMMEDIATE_PER_TICK);
                for (final Section section : sections) {
                    drainDelayed(section);
                }
                runTickHandlers(sections);
                countIdleTicks(sections);
            } catch (final Throwable ex) {
                LOGGER.error("Error in the tick of {}", this, ex);
            } finally {
                exit();
            }
            // told first: this region may be gone once it no longer ticks
            final long end = System.nanoTime();
            tell(watching, observer -> observer.tickEnded(this, start, end));
            return world.markNotTicking(this, true);
        }

        private void applyTickChanges() {
            final int count = tickChangeCount;
            if (appliedChanges >= count) {
                return;
            }
            final List<TickChange> pending;
            synchronized (tickChangeLock) {
                pending = List.copyOf(tickChanges.subList(appliedChanges, count));
            }
            for (final TickChange change : pending) {
                tickState.apply(change);
            }
            appliedChanges = count;
        }

        private void enter() {
            final Thread self = Thread.currentThread();
            tickingThread = self;
            if (self instanceof final RegionTickThread tickThread) {
                tickThread.currentRegion = this;
            }
            OutboundFlusher.begin();
        }

        private void exit() {
            try {
                OutboundFlusher.end();
            } finally {
                if (Thread.currentThread() instanceof final RegionTickThread tickThread) {
                    tickThread.currentRegion = null;
                }
                tickingThread = null;
            }
        }

        /// Runs the tasks waiting in the sections of this region, at most `max`, while
        /// `canContinue` allows.
        private void drainTasks(final BooleanSupplier canContinue, final int max) {
            // cleared first: a task queued meanwhile sets it again
            hasTasksHint = false;
            int ran = 0;
            boolean left = false;
            for (final Section section : owned) {
                while (true) {
                    if (ran >= max || !canContinue.getAsBoolean()) {
                        left = left || !section.immediate.hasNoScheduledTasks();
                        break;
                    }
                    final boolean executed;
                    try {
                        executed = section.immediate.executeTask();
                    } catch (final Throwable ex) {
                        LOGGER.error("Error in a task of {} in {}", section, this, ex);
                        ran++;
                        continue;
                    }
                    if (!executed) {
                        break;
                    }
                    ran++;
                }
            }
            if (left) {
                hasTasksHint = true;
            }
        }

        private void drainDelayed(final Section section) {
            DelayedTask incoming;
            while ((incoming = section.incomingDelayed.poll()) != null) {
                section.pendingDelayed.decrementAndGet();
                section.delayed.add(new ScheduledDelayedTask(
                        incoming.task(), currentTick + incoming.delayTicks(), incoming.sequence()));
            }

            ScheduledDelayedTask due;
            while ((due = section.delayed.peek()) != null && due.executeAtTick() <= currentTick) {
                section.delayed.poll();
                try {
                    due.task().run();
                } catch (final Throwable ex) {
                    LOGGER.error("Error in a task of {} in {}", section, this, ex);
                }
                if (due.task() instanceof final RepeatingTask repeating && !repeating.isCancelled()) {
                    // counted from the tick it was due, but never run twice in one tick to catch up
                    final long next = Math.max(due.executeAtTick() + repeating.periodTicks(), currentTick + 1);
                    section.delayed.add(new ScheduledDelayedTask(repeating, next, section.sequence.getAndIncrement()));
                }
            }
        }

        /// Runs each tick handler for every active section, one handler after the other: every
        /// section's scheduled ticks before any section's block events, as vanilla runs each of them
        /// for the whole world.
        private void runTickHandlers(final Section[] sections) {
            for (final RegionTickHandler handler : tickHandlers.getArray()) {
                if (handler instanceof final RegionWideTickHandler wide) {
                    runTickHandler(wide, sections);
                    continue;
                }
                for (final Section section : sections) {
                    if (!section.isActive()) {
                        continue;
                    }
                    try {
                        handler.tick(world.key, section.sectionX, section.sectionZ, currentTick);
                    } catch (final Throwable ex) {
                        LOGGER.error("Error in a tick handler of {} in {}", section, this, ex);
                    }
                }
            }
        }

        private void runTickHandler(final RegionWideTickHandler handler, final Section[] sections) {
            final List<SectionKey> active = new ArrayList<>(sections.length);
            for (final Section section : sections) {
                if (section.isActive()) {
                    active.add(new SectionKey(world.key, section.sectionX, section.sectionZ));
                }
            }
            if (active.isEmpty()) {
                return;
            }
            try {
                handler.tickRegion(world.key, active, currentTick);
            } catch (final Throwable ex) {
                LOGGER.error("Error in a tick handler of {}", this, ex);
            }
        }

        // counted on this thread only; a ticket or work given meanwhile sets it back to zero, or is
        // seen here the next tick, and keeps the section active either way
        @SuppressWarnings("NonAtomicVolatileUpdate")
        private void countIdleTicks(final Section[] sections) {
            for (final Section section : sections) {
                if (section.needed) {
                    section.needed = false;
                    section.idleTicks = 0;
                } else if (section.tickets.get() > 0 || section.hasWork()) {
                    section.idleTicks = 0;
                } else if (section.idleTicks < MAX_EMPTY_TICKS) {
                    section.idleTicks++;
                }
            }
        }

        private void scheduleNextTick(final long scheduledStart) {
            final long interval = tickState.nanosPerTick();
            final long target = scheduledStart + interval;
            final long floor = System.nanoTime() - interval;
            setScheduledStart(TimeUtil.getGreatestTime(target, floor));
        }

        private long recordTick(final long scheduledStart, final long tickStart, final long tickStartCpu) {
            final long tickEnd = System.nanoTime();
            final long tickEndCpu = currentThreadCpuNanos();
            final boolean cpuMeasured = CPU_TIME_SUPPORTED && tickStartCpu >= 0 && tickEndCpu >= 0;

            final TickTime time = new TickTime(
                    previousTickStart,
                    scheduledStart,
                    tickStart,
                    tickStartCpu,
                    tickEnd,
                    tickEndCpu,
                    intermediateTimeNS,
                    intermediateTimeCpuNS,
                    cpuMeasured);

            previousTickStart = tickStart;
            intermediateTimeNS = 0L;
            intermediateTimeCpuNS = 0L;

            final TickTime tickOnly = new TickTime(
                    time.previousTickStart(),
                    scheduledStart,
                    tickStart,
                    tickStartCpu,
                    tickEnd,
                    tickEndCpu,
                    0L,
                    0L,
                    cpuMeasured);

            synchronized (tpsLock) {
                tickData.addDataFrom(time);
                tickOnlyData.addDataFrom(tickOnly);
            }

            return tickEnd - tickStart;
        }

        @Nullable RegionTpsSnapshot snapshot() {
            final Section[] sections = owned;
            if (sections.length == 0) {
                return null;
            }
            final TickData.TickReportData report;
            final TickData.TickReportData tickOnlyReport;
            synchronized (tpsLock) {
                final long now = System.nanoTime();
                report = tickData.generateTickReport(null, now, TICK_INTERVAL_NS);
                tickOnlyReport = tickOnlyData.generateTickReport(null, now, TICK_INTERVAL_NS);
            }
            if (report == null || tickOnlyReport == null || report.collectedTicks() < 2) return null;

            final double tps = report.tpsData().segmentAll().average();
            final double msptAvg = report.timePerTickData().segmentAll().average() / 1_000_000.0;
            final double tickMsptAvg = tickOnlyReport.timePerTickData().segmentAll().average() / 1_000_000.0;

            int queued = 0;
            int tickets = 0;
            for (final Section section : sections) {
                final long waiting = section.immediate.getTotalTasksScheduled() - section.immediate.getTotalTasksExecuted();
                queued += (int) Math.min(Integer.MAX_VALUE, Math.max(0L, waiting) + section.pendingDelayed.get()
                        + section.delayed.size());
                tickets += section.tickets.get();
            }

            return new RegionTpsSnapshot(
                    world.key,
                    sections[0].sectionX,
                    sections[0].sectionZ,
                    Math.min(tps, 20.0),
                    msptAvg,
                    tickMsptAvg,
                    report.utilisation() * 100.0,
                    queued,
                    tickets);
        }

        @Override
        public String toString() {
            final Section[] sections = owned;
            return "Region[" + regionId + " in " + world.key.asString() + ", " + sections.length + " sections"
                    + (sections.length > 0 ? " from " + sections[0] : "") + ", " + state + "]";
        }
    }
}
