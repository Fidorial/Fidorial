package fr.euphyllia.fidorial.server.world;

import ca.spottedleaf.concurrentutil.collection.iterator.BaseLongIterator;
import ca.spottedleaf.concurrentutil.collection.iterator.BaseObjectIterator;
import ca.spottedleaf.concurrentutil.list.COWArrayList;
import ca.spottedleaf.concurrentutil.map.concurrent.longs.ConcurrentChainedLong2ReferenceHashTable;
import com.google.common.base.Preconditions;
import fr.euphyllia.fidorial.server.FidorialServer;
import fr.euphyllia.fidorial.server.configuration.WorldConfiguration;
import fr.euphyllia.fidorial.server.entity.AbstractEntity;
import fr.euphyllia.fidorial.server.entity.EntityManager;
import fr.euphyllia.fidorial.server.entity.mob.AbstractMob;
import fr.euphyllia.fidorial.server.entity.player.ServerPlayer;
import fr.euphyllia.fidorial.server.network.protocol.packet.ClientboundPacket;
import fr.euphyllia.fidorial.server.network.protocol.packet.clientbound.play.ClientboundLevelChunkWithLightPacket;
import fr.euphyllia.fidorial.server.schedulers.LightUpdateDispatcher;
import fr.euphyllia.fidorial.server.schedulers.ThreadedRegionRegionizer;
import fr.euphyllia.fidorial.server.util.ConcurrentLongSet;
import fr.euphyllia.fidorial.server.util.threading.ThreadContexts;
import fr.euphyllia.fidorial.server.world.block.BarrelBlock;
import fr.euphyllia.fidorial.server.world.block.blockentity.BlockEntity;
import fr.euphyllia.fidorial.server.world.block.chest.ChestBlocks;
import fr.euphyllia.fidorial.server.world.block.dispenser.DispenserBlock;
import fr.euphyllia.fidorial.server.world.block.hopper.HopperBlock;
import fr.euphyllia.fidorial.server.world.border.ServerWorldBorder;
import fr.euphyllia.fidorial.server.world.chunk.BlockState;
import fr.euphyllia.fidorial.server.world.chunk.ChunkColumn;
import fr.euphyllia.fidorial.server.world.chunk.ChunkSection;
import fr.euphyllia.fidorial.server.world.entity.AnvilEntitySerializer;
import fr.euphyllia.fidorial.server.world.entity.AnvilEntitySerializer.ChunkEntities;
import fr.euphyllia.fidorial.server.world.gamerule.GameRuleOverrides;
import fr.euphyllia.fidorial.server.world.gamerule.GameRuleValues;
import fr.euphyllia.fidorial.server.world.generation.NoiseChunkGenerator;
import fr.euphyllia.fidorial.server.world.generation.SpawnSearch;
import fr.euphyllia.fidorial.server.world.light.ChunkLightData;
import fr.euphyllia.fidorial.server.world.light.FloodFillLightEngine;
import fr.euphyllia.fidorial.server.world.light.LightAccess;
import fr.euphyllia.fidorial.server.world.light.LightEngine;
import fr.euphyllia.fidorial.server.world.light.WorldLightManager;
import fr.euphyllia.fidorial.server.world.portal.PortalIndex;
import fr.euphyllia.fidorial.server.world.portal.PortalPois;
import fr.euphyllia.fidorial.server.world.storage.ChunkStorage;
import fr.euphyllia.fidorial.server.world.storage.Dimension;
import fr.euphyllia.fidorial.server.world.storage.EntityRegionStorage;
import fr.euphyllia.fidorial.server.world.storage.PoiRegionStorage;
import fr.euphyllia.fidorial.server.world.tick.ChunkTicks;
import fr.euphyllia.fidorial.server.world.tick.ScheduledTickEngine;
import fr.euphyllia.fidorial.server.world.tick.WorldScheduledTicks;
import fr.euphyllia.fidorial.server.world.time.WorldClocks;
import fr.euphyllia.fidorial.server.world.time.WorldTimeEngine;
import fr.euphyllia.fidorial.server.world.weather.WeatherState;
import fr.euphyllia.fidorial.server.world.weather.WorldWeather;
import fr.fidorial.entity.Entity;
import fr.fidorial.entity.ItemEntity;
import fr.fidorial.gamerule.WorldGameRules;
import fr.fidorial.inventory.BarrelInventory;
import fr.fidorial.inventory.ChestInventory;
import fr.fidorial.inventory.DispenserInventory;
import fr.fidorial.inventory.HopperInventory;
import fr.fidorial.item.ItemStack;
import fr.fidorial.math.BlockPosition;
import fr.fidorial.math.Location;
import fr.fidorial.math.Position;
import fr.fidorial.registry.TypedKey;
import fr.fidorial.registry.data.BlockEntityType;
import fr.fidorial.registry.keys.BlockTypeKeys;
import fr.fidorial.scheduler.RegionizedScheduler;
import fr.fidorial.world.Chunk;
import fr.fidorial.world.ChunkPos;
import fr.fidorial.world.World;
import fr.fidorial.world.WorldPaths;
import fr.fidorial.world.biome.BiomeDefinition;
import fr.fidorial.world.block.BlockBehaviour;
import fr.fidorial.world.block.BlockData;
import fr.fidorial.world.block.BlockType;
import fr.fidorial.world.dimension.DimensionTypeDefinition;
import fr.fidorial.world.entity.EntitySpawnBridge;
import it.unimi.dsi.fastutil.HashCommon;
import it.unimi.dsi.fastutil.longs.Long2IntOpenHashMap;
import it.unimi.dsi.fastutil.longs.LongIterator;
import it.unimi.dsi.fastutil.longs.LongOpenHashSet;
import it.unimi.dsi.fastutil.longs.LongSet;
import net.kyori.adventure.audience.Audience;
import net.kyori.adventure.key.Key;
import net.kyori.adventure.nbt.CompoundBinaryTag;
import net.kyori.adventure.text.logger.slf4j.ComponentLogger;
import org.jspecify.annotations.Nullable;

import java.io.IOException;
import java.io.UncheckedIOException;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;
import java.util.function.Consumer;
import java.util.function.IntSupplier;
import java.util.function.LongPredicate;
import java.util.function.Supplier;
import java.util.stream.Stream;

public final class ServerWorld implements World {

    private static final ComponentLogger LOGGER = ComponentLogger.logger(ServerWorld.class);

    private final Dimension dimension;
    private final long seed;
    private final ChunkStorage storage;
    private final EntityRegionStorage entityStorage;
    private final AnvilEntitySerializer entitySerializer;
    public final ChunkGenerator generator;
    private volatile @Nullable Location naturalSpawn;
    private final BlockStateRegistry blockStates;
    private final EntityManager entities = new EntityManager();
    private final WorldTimeEngine dayNightCycle;
    private final DimensionTypeDefinition dimensionType;
    private final int minY;
    private final int height;
    private final WorldLightManager lightManager;
    private volatile @Nullable LightUpdateDispatcher lightDispatcher;
    private volatile @Nullable ChunkLoadListener chunkLoadListener;
    private volatile @Nullable ChunkUnloadListener chunkUnloadListener;
    private volatile @Nullable BlockEntityListener blockEntityListener;
    private volatile @Nullable WorldScheduledTicks ticks;
    private final FloodFillLightEngine fallbackEngine;
    private final ThreadedRegionRegionizer scheduler;
    private final ForcedChunks forcedChunks;
    private final GameRuleOverrides gameRuleValues;
    private final WorldWeather weather;
    private final PortalIndex portalIndex;
    private final ServerWorldBorder border;
    private volatile WorldConfiguration configuration;
    private final WorldPaths paths;
    // how far past the chunks a player sees the generator keeps what it prepared: two chunks of decorations, and
    // two more for the player to walk on
    private static final int GENERATION_MARGIN = 4;

    // chunks are saved away from the threads that change, light or load them. A save goes through its world one chunk
    // at a time
    private static final ExecutorService SAVES =
            Executors.newThreadPerTaskExecutor(Thread.ofVirtual().name("fidorial-chunk-save-", 0).factory());

    // never the thread of a save: whoever wants a chunk just unloaded again waits for it to be written. Few at a time,
    // to leave the regions the time to tick
    private static final ExecutorService WRITES = Executors.newFixedThreadPool(
            Math.max(1, Runtime.getRuntime().availableProcessors() / 4),
            Thread.ofPlatform().daemon().name("fidorial-chunk-write-", 1).factory());

    // a chunk is better saved with light a little off than not at all
    private static final long LIGHT_PATIENCE_SECONDS = 5L;

    // a region that stops, as its world is unloaded, never answers
    private static final long UNLOAD_PATIENCE_SECONDS = 30L;

    // taking a chunk out of the world costs its region some of its time: there are only that many a tick in each square
    // of this size, where many go at once as a player leaves
    private static final int UNLOADS_PER_TICK = 32;
    private static final int UNLOAD_SQUARE_SHIFT = 5;

    private final ConcurrentChainedLong2ReferenceHashTable<@Nullable ChunkColumn> loaded =
            ConcurrentChainedLong2ReferenceHashTable.createWithExpected(1024);

    private final ConcurrentChainedLong2ReferenceHashTable<CompletableFuture<@Nullable ChunkColumn>> loading =
            new ConcurrentChainedLong2ReferenceHashTable<>();

    // set once a chunk changed, removed before it is read to be written: what changes meanwhile is written next time
    private final ConcurrentLongSet dirty = new ConcurrentLongSet(1024);
    private final ConcurrentLongSet entitiesDirty = new ConcurrentLongSet();
    private final ConcurrentLongSet entitiesLoaded = new ConcurrentLongSet(1024);
    // the entities of the loaded chunks that cannot be read: their data, saved again as it is
    private final ConcurrentChainedLong2ReferenceHashTable<List<CompoundBinaryTag>> unreadEntities =
            new ConcurrentChainedLong2ReferenceHashTable<>();

    // the chunks the last attempt to write failed for
    private final ConcurrentLongSet unwritten = new ConcurrentLongSet();

    // one thread at a time writes a chunk, so that an older state of it never goes over a newer one
    private final Object[] writeLocks = Stream.generate(Object::new).limit(64).toArray();
    // the chunks taken out of this world that are not written yet, each completed once it is
    private final Set<CompletableFuture<@Nullable ChunkColumn>> leaving = ConcurrentHashMap.newKeySet();
    private final Object savesLock = new Object();
    private CompletableFuture<@Nullable Void> lastSave = CompletableFuture.completedFuture(null); // guarded by savesLock

    private final COWArrayList<ChunkViewSource> viewers = new COWArrayList<>(ChunkViewSource.class);
    private volatile @Nullable AsyncChunkLoader chunkLoader;
    private volatile @Nullable IntSupplier entityIdSupplier;
    private volatile @Nullable EntitySpawnBridge entityBridge;
    private volatile @Nullable Iterable<? extends Audience> adventure$audiences;
    private volatile boolean unloading;
    private static final int SEA_LEVEL = 63;

    public ServerWorld(
            final Dimension dimension,
            final long seed,
            final ChunkStorage storage,
            final EntityRegionStorage entityStorage,
            final PoiRegionStorage poiStorage,
            final Supplier<PortalPois> portalPois,
            final AnvilEntitySerializer entitySerializer,
            final ChunkGenerator generator,
            final BlockStateRegistry blockStates,
            final ThreadedRegionRegionizer scheduler,
            final GameRuleValues baseGameRules,
            final WeatherState weatherState,
            final WorldConfiguration configuration,
            final WorldPaths paths
    ) {
        this.dimension = dimension;
        this.seed = seed;
        this.storage = storage;
        this.entityStorage = entityStorage;
        this.entitySerializer = entitySerializer;
        this.generator = generator;
        this.blockStates = blockStates;
        this.dayNightCycle = new WorldTimeEngine(WorldClocks.forDimension(dimension));
        this.dimensionType = generator.dimensionType();
        this.configuration = configuration;
        this.paths = paths;
        this.minY = dimensionType.minY();
        this.height = dimensionType.height();
        this.lightManager = new WorldLightManager(new WorldLightAccess());
        this.fallbackEngine = new FloodFillLightEngine(minY, height);
        this.scheduler = scheduler;
        this.forcedChunks = new ForcedChunks(dimension.id(), scheduler);
        this.gameRuleValues = new GameRuleOverrides(dimension.id(), baseGameRules);
        this.weather = new WorldWeather(dimension.id(), weatherState, dimensionType.hasSkylight());
        this.portalIndex = new PortalIndex(dimension, poiStorage, portalPois);
        this.border = ServerWorldBorder.ofWorld(dimension.id(), dayNightCycle::worldAge, this::borderViewers);
    }

    public void setEntityBridge(final IntSupplier entityIdSupplier, final EntitySpawnBridge entityBridge) {
        this.entityIdSupplier = entityIdSupplier;
        this.entityBridge = entityBridge;
    }

    public Dimension dimension() {
        return dimension;
    }

    /// {@return the seed this world was created with}; the one of the save for its vanilla dimensions,
    /// the one given at creation for the other worlds
    public long seed() {
        return seed;
    }

    public EntityManager entityManager() {
        return entities;
    }

    @Override
    public WorldTimeEngine dayNightCycle() {
        return dayNightCycle;
    }

    @Override
    public Key key() {
        return dimension.id();
    }

    @Override
    public int minY() {
        return minY;
    }

    @Override
    public int height() {
        return height;
    }

    /// {@return the height of the surface of the sea}; the same in every world for now, the one the
    /// client is told when it joins
    public int seaLevel() {
        return SEA_LEVEL;
    }

    @Override
    public DimensionTypeDefinition dimensionType() {
        return dimensionType;
    }

    @Override
    public WorldPaths paths() {
        return paths;
    }

    public void setChunkLoader(final AsyncChunkLoader loader) {
        this.chunkLoader = loader;
    }

    @Override
    public ServerWorldBorder worldBorder() {
        return border;
    }

    /// {@return the players of this world who see its border}: all of them but those a plugin showed
    /// another one
    private List<ServerPlayer> borderViewers() {
        final List<ServerPlayer> viewers = new ArrayList<>();
        for (final Audience audience : audiences()) {
            if (audience instanceof final ServerPlayer player && player.personalWorldBorder() == null) {
                viewers.add(player);
            }
        }
        return viewers;
    }

    @Override
    public RegionizedScheduler scheduler() {
        return scheduler;
    }

    @Override
    public CompletableFuture<Chunk> chunkAsync(final int chunkX, final int chunkZ) {
        final ChunkColumn cached = loaded.get(ChunkPos.chunkKey(chunkX, chunkZ));
        if (cached != null) {
            return CompletableFuture.completedFuture(wrap(cached));
        }
        final AsyncChunkLoader loader = this.chunkLoader;
        if (loader == null) {
            try {
                return CompletableFuture.completedFuture(wrap(getChunk(chunkX, chunkZ)));
            } catch (final IOException e) {
                return CompletableFuture.failedFuture(e);
            }
        }
        return loader.loadAsync(this, chunkX, chunkZ).thenApply(this::wrap);
    }

    @Override
    public Optional<Chunk> chunkIfLoaded(final int chunkX, final int chunkZ) {
        final ChunkColumn cached = loaded.get(ChunkPos.chunkKey(chunkX, chunkZ));
        return Optional.ofNullable(cached).map(this::wrap);
    }

    @Override
    public Optional<TypedKey<BlockType>> blockKeyAt(final BlockPosition pos) {
        try {
            final BlockState state = getBlock(pos.blockX(), pos.blockY(), pos.blockZ());
            if (state.isAir()) {
                return Optional.empty();
            }
            return Optional.of(state.name());
        } catch (final IOException e) {
            throw new UncheckedIOException("Unable to read block at " + pos, e);
        }
    }

    private ServerChunk wrap(final ChunkColumn column) {
        return new ServerChunk(this, column, blockStates);
    }

    @Override
    public int blockStateId(final BlockPosition pos) {
        try {
            return blockStates.networkId(getBlock(pos.blockX(), pos.blockY(), pos.blockZ()));
        } catch (final IOException e) {
            throw new UncheckedIOException("Failed to read block " + pos, e);
        }
    }

    @Override
    public CompletableFuture<Boolean> setBlockStateId(final BlockPosition pos, final int stateId) {
        final CompletableFuture<Boolean> future = new CompletableFuture<>();
        final boolean scheduled = this.scheduler().execute(dimension.id(), pos.chunk(), () -> {
            try {
                future.complete(setBlock(pos.blockX(), pos.blockY(), pos.blockZ(), blockStates.byId(stateId)));
            } catch (final IOException e) {
                future.completeExceptionally(new UncheckedIOException("Failed to write block " + pos, e));
            }
        });
        if (!scheduled) future.complete(false);
        return future;
    }

    @Override
    public int blockLight(final BlockPosition pos) {
        return blockLightAt(pos.blockX(), pos.blockY(), pos.blockZ());
    }

    @Override
    public int skyLight(final BlockPosition pos) {
        return skyLightAt(pos.blockX(), pos.blockY(), pos.blockZ());
    }

    @Override
    public int lightLevel(final BlockPosition pos) {
        return lightLevelAt(pos.blockX(), pos.blockY(), pos.blockZ());
    }

    @Override
    public Collection<? extends Entity> entities() {
        return entities.all();
    }

    @Override
    public Optional<? extends Entity> entity(final UUID uuid) {
        return Optional.ofNullable(entities.byUuid(uuid));
    }

    @Override
    public Optional<? extends Entity> entity(final int entityId) {
        return Optional.ofNullable(entities.byId(entityId));
    }

    @Override
    public ItemEntity dropItem(final Location location, final ItemStack item) {
        if (item.isEmpty()) {
            throw new IllegalArgumentException("Cannot drop an empty stack");
        }
        if (location.world() != this) {
            throw new IllegalArgumentException("The location " + location + " is not in the world " + key());
        }
        final ChunkPos chunk = location.chunk();
        if (!isChunkLoaded(chunk.x(), chunk.z())) {
            throw new IllegalArgumentException("Cannot drop an item into the unloaded chunk " + chunk + " of " + key());
        }
        return FidorialServer.getInstance().entities().dropNaturally(this, location.x(), location.y(), location.z(), item);
    }

    @Override
    public void dropExperience(final Location location, final int amount) {
        if (location.world() != this) {
            throw new IllegalArgumentException("The location " + location + " is not in the world " + key());
        }
        final ChunkPos chunk = location.chunk();
        if (!isChunkLoaded(chunk.x(), chunk.z())) {
            throw new IllegalArgumentException("Cannot drop experience into the unloaded chunk " + chunk + " of " + key());
        }
        FidorialServer.getInstance().entities().awardExperience(this, location.x(), location.y(), location.z(), amount);
    }

    /// {@return whether the server unloads this world}: nothing is to come into it any longer
    public boolean isUnloading() {
        return unloading;
    }

    /// Marks this world as unloading, so that nothing comes into it any longer.
    public void markUnloading() {
        unloading = true;
    }

    public void addEntity(final AbstractEntity entity) {
        ThreadContexts.checkOwnedByCurrentThread(entity, "addEntity");
        entities.add(entity);
        scheduler.keepActive(key(), entity.chunk());
        markEntitiesDirty(entity.chunk().x(), entity.chunk().z());
        if (entity instanceof ServerPlayer) {
            invalidateAudiences();
        }
    }

    public void removeEntity(final AbstractEntity entity) {
        ThreadContexts.checkOwnedByCurrentThread(entity, "removeEntity");
        entities.remove(entity);
        markEntitiesDirty(entity.chunk().x(), entity.chunk().z());
        if (entity instanceof ServerPlayer) {
            invalidateAudiences();
        }
    }

    public void entityMoved(final AbstractEntity entity, final ChunkPos from, final ChunkPos to) {
        ThreadContexts.checkOwnedByCurrentThread(this, from, "entityMoved");
        entities.moved(entity, from, to);
        if (!from.equals(to)) {
            markEntitiesDirty(from.x(), from.z());
            markEntitiesDirty(to.x(), to.z());
            scheduler.keepActive(key(), to);
            if (entity instanceof AbstractMob) {
                scheduler.moveTicket(key(), from, to);
            }
        }
    }

    public ChunkColumn getChunk(final int chunkX, final int chunkZ) throws IOException {
        final long k = ChunkPos.chunkKey(chunkX, chunkZ);
        final ChunkColumn cached = loaded.get(k);
        if (cached != null) {
            return cached;
        }

        final CompletableFuture<@Nullable ChunkColumn> pending = new CompletableFuture<>();
        final CompletableFuture<@Nullable ChunkColumn> existing = loading.putIfAbsent(k, pending);
        if (existing != null) {
            final ChunkColumn column = existing.join();
            return column != null ? column : getChunk(chunkX, chunkZ); // failed, retry
        }

        try {
            // a previous loader may have published it between the get and the putIfAbsent
            final ChunkColumn raced = loaded.get(k);
            final ChunkColumn column = raced != null ? raced : load(chunkX, chunkZ, k);
            pending.complete(column);
            return column;
        } finally {
            loading.remove(k);
            pending.complete(null);
        }
    }

    private ChunkColumn load(final int chunkX, final int chunkZ, final long key) throws IOException {
        final ChunkColumn fromDisk = readFromDisk(chunkX, chunkZ);
        final ChunkColumn column;
        if (fromDisk != null) {
            column = fromDisk;
        } else {
            column = generator.generate(chunkX, chunkZ);
            dirty.add(key);
        }
        // read first: when this fails, the chunk stays unloaded
        putIn(column, readEntitiesFromDisk(chunkX, chunkZ));
        return column;
    }

    /// Puts a chunk in this world, with its entities, while whoever asks for it waits in [#loading].
    ///
    /// @param savedEntities the data of its entities, `null` if it has none
    private void putIn(final ChunkColumn column, final @Nullable CompoundBinaryTag savedEntities) {
        final ChunkPos chunk = new ChunkPos(column.chunkX(), column.chunkZ());
        // the region around takes the chunk in before anything can find it loaded, and unload it
        scheduler.addChunk(key(), chunk.x(), chunk.z());
        loaded.put(chunk.key(), column);
        portalIndex.chunkLoaded(column);
        loadEntities(chunk.x(), chunk.z(), savedEntities);
        if (!entities.inChunk(chunk).isEmpty()) {
            // what stayed there meanwhile, such as lit TNT, goes on with those just read
            scheduler.keepActive(key(), chunk);
        }
        ensureLight(column, chunk.x(), chunk.z());
        final ChunkLoadListener listener = chunkLoadListener;
        if (listener != null) {
            listener.chunkLoaded(this, column);
        }
    }

    /// Reads a chunk from its region file. Like vanilla since 26.4-rc-1, a chunk that cannot be read, whatever the
    /// failure but an [Error], is reported and generated again, and the new one is saved over it. Its data is
    /// copied first ([ChunkStorage#backupUnreadable]): if that copy fails, nothing is overwritten and the
    /// failure is thrown, the chunk staying unloaded.
    ///
    /// @return the chunk, or `null` if it is to be generated
    private @Nullable ChunkColumn readFromDisk(final int chunkX, final int chunkZ) throws IOException {
        try {
            return storage.load(dimension, chunkX, chunkZ, dimensionType.minY(), dimensionType.height());
        } catch (final IOException | RuntimeException failure) {
            final Path copy;
            try {
                copy = storage.backupUnreadable(dimension, chunkX, chunkZ);
            } catch (final IOException | RuntimeException backupFailure) {
                failure.addSuppressed(backupFailure);
                throw failure;
            }
            if (copy != null) {
                LOGGER.error("Failed to load chunk {},{} in {}: generating it again, its data was copied to {}",
                        chunkX, chunkZ, key(), copy, failure);
            } else {
                LOGGER.error("Failed to load chunk {},{} in {}: generating it again", chunkX, chunkZ, key(), failure);
            }
            return null;
        }
    }

    /// Reads the data of the entities of a chunk from its region file. What cannot be read is copied like a chunk
    /// ([#readFromDisk]), as the entities to come in the chunk are saved over it.
    ///
    /// @return the data, or `null` if there is none that can be read
    private @Nullable CompoundBinaryTag readEntitiesFromDisk(final int chunkX, final int chunkZ) throws IOException {
        try {
            return entityStorage.load(dimension, chunkX, chunkZ);
        } catch (final IOException | RuntimeException failure) {
            final Path copy;
            try {
                copy = entityStorage.backupUnreadable(dimension, chunkX, chunkZ);
            } catch (final IOException | RuntimeException backupFailure) {
                failure.addSuppressed(backupFailure);
                throw failure;
            }
            if (copy != null) {
                LOGGER.error("Failed to load the entities of chunk {},{} in {}: it is loaded without them, their data was copied to {}",
                        chunkX, chunkZ, key(), copy, failure);
            } else {
                LOGGER.error("Failed to load the entities of chunk {},{} in {}: it is loaded without them", chunkX, chunkZ, key(), failure);
            }
            return null;
        }
    }

    public ForcedChunks forcedChunks() {
        return forcedChunks;
    }

    public GameRuleOverrides gameRuleValues() {
        return gameRuleValues;
    }

    /// {@return where the portal blocks of this world are}
    public PortalIndex portalIndex() {
        return portalIndex;
    }

    /// Writes the portal blocks that changed since the last save, and forgets those of the chunks no
    /// longer loaded.
    public void savePortals() {
        portalIndex.save(loaded::containsKey);
    }

    @Override
    public WorldWeather weather() {
        return weather;
    }

    @Override
    public WorldGameRules gameRules() {
        return FidorialServer.getInstance().worlds().gameRules().world(this);
    }

    @Override
    public boolean isChunkForceLoaded(final int chunkX, final int chunkZ) {
        return forcedChunks.contains(chunkX, chunkZ);
    }

    @Override
    public Set<ChunkPos> forceLoadedChunks() {
        final LongSet keys = forcedChunks.snapshot();
        final List<ChunkPos> positions = new ArrayList<>(keys.size());
        final LongIterator it = keys.iterator();
        while (it.hasNext()) {
            final long key = it.nextLong();
            positions.add(new ChunkPos((int) (key >> 32), (int) key));
        }
        return Set.copyOf(positions);
    }

    @Override
    public boolean setChunkForceLoaded(final int chunkX, final int chunkZ, final boolean forced) {
        if (!forced) {
            return forcedChunks.remove(chunkX, chunkZ);
        }
        if (!forcedChunks.add(chunkX, chunkZ)) {
            return false;
        }
        loadForcedChunk(chunkX, chunkZ);
        return true;
    }

    public void loadForcedChunks() {
        forcedChunks.forEach(key -> loadForcedChunk((int) (key >> 32), (int) key));
    }

    private void loadForcedChunk(final int chunkX, final int chunkZ) {
        chunkAsync(chunkX, chunkZ).whenComplete((_, failure) -> {
            if (failure != null) {
                LOGGER.warn("Unable to load the force-loaded chunk {},{} in {}", chunkX, chunkZ, key(), failure);
            }
        });
    }

    public void relightChunk(final int chunkX, final int chunkZ) {
        final ChunkColumn column = loadedColumn(chunkX, chunkZ);
        if (column == null) {
            return;
        }
        column.setLightPopulated(false);
        ensureLight(column, chunkX, chunkZ);
    }

    private void ensureLight(final ChunkColumn column, final int chunkX, final int chunkZ) {
        if (column.lightPopulated()) {
            return;
        }

        final LightUpdateDispatcher dispatcher = lightDispatcher;
        if (dispatcher != null) {
            dispatcher.queueChunkLoad(dimension.id(), chunkX, chunkZ);
        } else {
            lightManager.lightChunkIfNeeded(column, chunkX, chunkZ, fallbackEngine);
        }
    }

    private void loadEntities(final int chunkX, final int chunkZ, final @Nullable CompoundBinaryTag saved) {
        final IntSupplier idSupplier = this.entityIdSupplier;
        if (idSupplier == null) {
            return;
        }
        final ChunkEntities restored = saved == null ? null : entitySerializer.fromChunkNbt(saved, this, idSupplier);
        final long k = ChunkPos.chunkKey(chunkX, chunkZ);
        // only once they are all read: from now on, the entities of the chunk are saved over those of its region file
        if (!entitiesLoaded.add(k) || restored == null) {
            return;
        }
        if (!restored.unread().isEmpty()) {
            unreadEntities.put(k, restored.unread());
        }
        final EntitySpawnBridge bridge = this.entityBridge;
        for (final AbstractEntity entity : restored.read()) {
            entities.add(entity);

            if (bridge != null) {
                bridge.onEntityAppear(entity);
            }
        }
    }

    private CompoundBinaryTag entitiesToNbt(final ChunkPos chunk, final List<AbstractEntity> inChunk) {
        return entitySerializer.toChunkNbt(chunk.x(), chunk.z(), inChunk, unreadEntities.getOrDefault(chunk.key(), List.of()));
    }

    /// Writes the entities of a chunk, unless it has none and never had. Called holding the [lock][#writeLock]
    /// of the chunk.
    private void writeEntities(final ChunkPos chunk, final CompoundBinaryTag saved) throws IOException {
        if (!saved.getList("Entities").isEmpty() || entityStorage.hasChunk(dimension, chunk.x(), chunk.z())) {
            entityStorage.save(dimension, chunk.x(), chunk.z(), saved);
        }
    }

    private List<AbstractEntity> persistableEntities(final ChunkPos chunk) {
        final List<AbstractEntity> result = new ArrayList<>();
        for (final AbstractEntity entity : entities.inChunk(chunk)) {
            if (AnvilEntitySerializer.isPersistable(entity)) {
                result.add(entity);
            }
        }
        return result;
    }

    /// Takes the entities of a chunk out of this world with it, on the thread owning them.
    ///
    /// @return their data, `null` if they were never read
    private @Nullable CompoundBinaryTag takeOutEntities(final ChunkPos chunk) {
        if (!entitiesLoaded.contains(chunk.key())) {
            return null;
        }
        final List<AbstractEntity> inChunk = persistableEntities(chunk);
        // before anything goes: when one cannot be written, the chunk stays with all of them
        final CompoundBinaryTag saved = entitiesToNbt(chunk, inChunk);
        entitiesLoaded.remove(chunk.key());
        unreadEntities.remove(chunk.key());
        entitiesDirty.remove(chunk.key());

        final EntitySpawnBridge bridge = this.entityBridge;
        for (final AbstractEntity entity : inChunk) {
            entities.remove(entity);

            if (bridge != null) {
                try {
                    bridge.onEntityDisappear(entity);
                } catch (final RuntimeException e) {
                    LOGGER.error("Failed to let go of {}, unloaded with chunk {},{} of {}", entity, chunk.x(), chunk.z(), key(), e);
                }
            }
        }
        return saved;
    }

    private ChunkTicks pendingTicks(final int chunkX, final int chunkZ) {
        final WorldScheduledTicks scheduled = ticks;
        return scheduled == null ? ChunkTicks.NONE : scheduled.ticks().pendingIn(this, chunkX, chunkZ);
    }

    /// Takes the ticks of a chunk out of this world with it, on the thread owning it.
    private ChunkTicks takeOutTicks(final ChunkColumn column, final ChunkPos chunk) {
        final WorldScheduledTicks scheduled = ticks;
        final ChunkTicks read = column.takePendingTicks();
        return scheduled == null ? read : read.and(scheduled.ticks().takeOut(this, chunk));
    }

    /// {@return the lock held to write a chunk or its entities}: never taken by the thread owning the chunk
    private Object writeLock(final long chunkKey) {
        return writeLocks[(int) HashCommon.mix(chunkKey) & writeLocks.length - 1];
    }

    public void markDirty(final int chunkX, final int chunkZ) {
        dirty.add(ChunkPos.chunkKey(chunkX, chunkZ));
    }

    public boolean setBlock(final int x, final int y, final int z, final BlockState state) throws IOException {
        ThreadContexts.checkOwnedByCurrentThread(this, Position.block(x, y, z), "setBlock");
        final ChunkColumn column = getChunk(x >> 4, z >> 4);
        if (y < column.minY() || y >= column.minY() + column.height()) {
            return false;
        }
        final BlockState previous = column.getBlock(x & 15, y, z & 15);
        final BlockPosition pos = Position.block(x, y, z);
        final boolean replaced = !previous.name().equals(state.name());
        final boolean removed = replaced && !previous.isAir();
        final boolean keeps = removed && keepsBlockEntity(column, pos, previous, state);
        if (removed && !keeps) {
            beforeRemoved(pos, previous);
        }
        if (replaced && column.blockEntity(x & 15, y, z & 15) != null) {
            synchronized (BlockEntityLocks.of(this, pos)) {
                final BlockEntity blockEntity = column.blockEntity(x & 15, y, z & 15);
                column.setBlock(x & 15, y, z & 15, state, keeps && blockEntity != null ? blockEntity.dataOrEmpty() : null);
            }
        } else {
            column.setBlock(x & 15, y, z & 15, state, null);
        }
        markDirty(x >> 4, z >> 4);
        final PortalPois pois = portalIndex.pois();
        if (!pois.isEmpty()) {
            final String poi = pois.of(state);
            if (!Objects.equals(pois.of(previous), poi)) {
                portalIndex.blockChanged(x, y, z, poi);
            }
        }
        final TypedKey<BlockEntityType> placed = state.blockEntityType();
        final BlockEntityListener listener = blockEntityListener;
        if (placed != null && listener != null && !previous.name().equals(state.name())) {
            listener.blockEntityPlaced(this, Position.block(x, y, z), placed);
        }
        return true;
    }

    /// {@return {@code true} if the behaviour of the block being replaced hands its block entity over
    /// to its replacement, {@code false} when the block entity goes with it}
    private boolean keepsBlockEntity(final ChunkColumn column, final BlockPosition pos,
                                     final BlockState previous, final BlockState state) {
        final TypedKey<BlockEntityType> type = state.blockEntityType();
        final BlockEntity blockEntity = column.blockEntity(pos.blockX() & 15, pos.blockY(), pos.blockZ() & 15);
        if (type == null || blockEntity == null || !blockEntity.type().equals(type)) {
            return false;
        }
        final BlockData data = previous.data();
        final BlockData replacement = state.data();
        final BlockBehaviour behaviour = blockStates.registry().behaviour(previous.name()).orElse(null);
        if (behaviour == null) {
            return false;
        }
        try {
            return behaviour.keepsBlockEntity(data, replacement);
        } catch (final RuntimeException exception) {
            LOGGER.error("The behaviour of {} failed while it was replaced at {}", previous.name(), pos, exception);
            return false;
        }
    }

    private void beforeRemoved(final BlockPosition pos, final BlockState previous) {
        final BlockData data = previous.data();
        final BlockBehaviour behaviour = blockStates.registry().behaviour(previous.name()).orElse(null);
        if (behaviour == null) {
            return;
        }
        try {
            behaviour.onRemove(this, pos, data);
        } catch (final RuntimeException exception) {
            LOGGER.error("The behaviour of {} failed while it was removed at {}", previous.name(), pos, exception);
        }
    }

    @Override
    public Optional<TypedKey<BiomeDefinition>> biomeAt(final Position position) {
        try {
            return Optional.ofNullable(getBiome(position.blockX(), position.blockY(), position.blockZ()));
        } catch (final IOException e) {
            throw new UncheckedIOException("Unable to read the biome at " + position, e);
        }
    }

    @Override
    public CompletableFuture<Integer> fillBiome(final Position from, final Position to, final TypedKey<BiomeDefinition> biome) {
        return BiomeFill.fill(this, from, to, biome, null);
    }

    @Override
    public Optional<ChestInventory> chestAt(final BlockPosition position) {
        return ChestBlocks.inventoryAt(this, position);
    }

    @Override
    public Optional<BarrelInventory> barrelAt(final BlockPosition position) {
        return BarrelBlock.inventoryAt(this, position);
    }

    @Override
    public Optional<HopperInventory> hopperAt(final BlockPosition position) {
        return HopperBlock.inventoryAt(this, position);
    }

    @Override
    public Optional<DispenserInventory> dispenserAt(final BlockPosition position) {
        return DispenserBlock.inventoryAt(this, position);
    }

    /// {@return the data of the block entity at {@code pos}, in its saved NBT form; empty when it
    /// has none yet; {@code null} when the block has no block entity or its chunk is not loaded}
    public @Nullable CompoundBinaryTag blockEntityData(final BlockPosition pos) {
        final ChunkColumn column = loadedColumn(pos.blockX() >> 4, pos.blockZ() >> 4);
        if (column == null) {
            return null;
        }
        final BlockEntity blockEntity = column.blockEntity(pos.blockX() & 15, pos.blockY(), pos.blockZ() & 15);
        return blockEntity == null ? null : blockEntity.dataOrEmpty();
    }

    /// Removes the block entity at `pos` and leaves the block as it is, for a block about to be
    /// removed whose block entity must go first, such as a container whose slots were just taken out.
    /// Called on the thread owning the block.
    ///
    /// @return `true` if there was one
    public boolean removeBlockEntity(final BlockPosition pos) {
        ThreadContexts.checkOwnedByCurrentThread(this, pos, "removeBlockEntity");
        final ChunkColumn column = loadedColumn(pos.blockX() >> 4, pos.blockZ() >> 4);
        if (column == null || column.removeBlockEntity(pos.blockX() & 15, pos.blockY(), pos.blockZ() & 15) == null) {
            return false;
        }
        markDirty(pos.blockX() >> 4, pos.blockZ() >> 4);
        return true;
    }

    /// Replaces the data of the block entity at `pos` and saves its chunk with the next save.
    ///
    /// @return `false` when the block has no block entity or its chunk is not loaded
    public boolean setBlockEntityData(final BlockPosition pos, final CompoundBinaryTag data) {
        final ChunkColumn column = loadedColumn(pos.blockX() >> 4, pos.blockZ() >> 4);
        if (column == null) {
            return false;
        }
        final BlockEntity blockEntity = column.blockEntity(pos.blockX() & 15, pos.blockY(), pos.blockZ() & 15);
        if (blockEntity == null) {
            return false;
        }
        column.putBlockEntity(blockEntity.withData(data));
        markDirty(pos.blockX() >> 4, pos.blockZ() >> 4);
        return true;
    }

    public BlockState getBlock(final int x, final int y, final int z) throws IOException {
        final ChunkColumn column = getChunk(x >> 4, z >> 4);
        if (y < column.minY() || y >= column.minY() + column.height()) {
            return BlockState.defaultOf(BlockTypeKeys.AIR);
        }
        return column.getBlock(x & 15, y, z & 15);
    }

    public boolean setBiome(final int x, final int y, final int z, final TypedKey<BiomeDefinition> biome) throws IOException {
        ThreadContexts.checkOwnedByCurrentThread(this, Position.block(x, y, z), "setBiome");
        final ChunkColumn column = getChunk(x >> 4, z >> 4);
        if (y < column.minY() || y >= column.minY() + column.height()) {
            return false;
        }
        if (!column.setBiome(x & 15, y, z & 15, biome)) {
            return false;
        }
        markDirty(x >> 4, z >> 4);
        return true;
    }

    public @Nullable TypedKey<BiomeDefinition> getBiome(final int x, final int y, final int z) throws IOException {
        final ChunkColumn column = getChunk(x >> 4, z >> 4);
        if (y < column.minY() || y >= column.minY() + column.height()) {
            return null;
        }
        return column.getBiome(x & 15, y, z & 15);
    }

    /// Saves the chunks that changed since they were last saved, and the entities of those where they
    /// changed, once their light is flushed. While a save is under way nothing else starts: what it misses
    /// is still marked, and goes with the next one.
    ///
    /// @return when they are saved, or failed to be
    public CompletableFuture<@Nullable Void> saveDirty() {
        synchronized (savesLock) {
            if (lastSave.isDone()) {
                final LongSet changed = dirty.snapshot();
                lastSave = lightSettled(changed).thenRunAsync(() -> write(changed), SAVES).exceptionally(failure -> {
                    LOGGER.error("Failed to save {}", key(), failure);
                    return null;
                });
            }
            return lastSave;
        }
    }

    /// Saves every chunk loaded, and the entities of those where they changed, once their light is
    /// flushed and the chunks just unloaded are written.
    ///
    /// @return when they are saved, or failed to be
    public CompletableFuture<@Nullable Void> saveAll() {
        return whenWritten().thenCompose(_ -> {
            final LongSet keys = loadedKeys();
            return lightSettled(keys).thenRunAsync(() -> {
                dirty.addAll(keys);
                write(keys);
            }, SAVES);
        });
    }

    /// {@return when the save under way and the writing of the chunks just unloaded are over}
    public CompletableFuture<@Nullable Void> whenWritten() {
        final List<CompletableFuture<?>> pending = new ArrayList<>(leaving);
        pending.add(lastSave());
        return CompletableFuture.allOf(pending.toArray(CompletableFuture<?>[]::new));
    }

    private CompletableFuture<@Nullable Void> lastSave() {
        synchronized (savesLock) {
            return lastSave;
        }
    }

    private LongSet loadedKeys() {
        final LongSet keys = new LongOpenHashSet(loaded.size());
        final BaseLongIterator iterator = loaded.keyIterator();
        while (iterator.hasNext()) {
            keys.add(iterator.nextLong());
        }
        return keys;
    }

    /// Writes the chunks that are marked as changed among some, then the entities of any chunk where they changed. Each
    /// chunk is written on its own: one that cannot be (e.g. too large for a region file) is logged and written again at
    /// the next save, so it never aborts the save of the others.
    private void write(final LongSet chunkKeys) {
        unwritten.clear(); // still marked as changed, they are tried again
        final LongIterator it = chunkKeys.iterator();
        while (it.hasNext()) {
            final long k = it.nextLong();
            try {
                writeIfDirty(k);
            } catch (final IOException | RuntimeException e) {
                final ChunkPos at = ChunkPos.fromKey(k);
                LOGGER.error("Failed to save chunk {},{} of {}", at.x(), at.z(), key(), e);
            }
        }
        saveLoadedEntities();
    }

    private void writeIfDirty(final long k) throws IOException {
        synchronized (writeLock(k)) {
            // before the chunk is read: a change made from now on marks it again
            if (!dirty.remove(k)) {
                return;
            }
            final ChunkColumn column = loaded.get(k);
            if (column == null) {
                if (isOnItsWay(k)) {
                    dirty.add(k);
                }
                return;
            }
            try {
                storage.save(dimension, column, pendingTicks(column.chunkX(), column.chunkZ()));
            } catch (final Throwable failure) {
                dirty.add(k);
                unwritten.add(k);
                throw failure;
            }
            if (loaded.get(k) != column) {
                // it was taken out meanwhile: its ticks went with it, maybe before they were read here
                dirty.add(k);
            }
        }
    }

    /// {@return whether a chunk that was not loaded is on its way in or out, or came in meanwhile}: what changed there is
    /// still to be written
    private boolean isOnItsWay(final long chunkKey) {
        return loading.containsKey(chunkKey) || loaded.containsKey(chunkKey);
    }

    public void markEntitiesDirty(final int chunkX, final int chunkZ) {
        entitiesDirty.add(ChunkPos.chunkKey(chunkX, chunkZ));
    }

    /// Writes the entities of the chunks where they changed. Like chunks, each is written on its own:
    /// one whose entities cannot be written is logged and written again at the next save, so it never
    /// aborts the save of the others.
    private void saveLoadedEntities() {
        final LongIterator it = entitiesDirty.snapshot().iterator();
        while (it.hasNext()) {
            final long k = it.nextLong();
            final ChunkPos chunk = ChunkPos.fromKey(k);
            synchronized (writeLock(k)) {
                // the mark goes first, as that of a chunk does
                if (!entitiesDirty.remove(k)) {
                    continue;
                }
                // they may not all be read yet, or some may be gone already
                if (!entitiesLoaded.contains(k) || loading.containsKey(k)) {
                    if (isOnItsWay(k)) {
                        entitiesDirty.add(k);
                    }
                    continue;
                }
                try {
                    writeEntities(chunk, entitiesToNbt(chunk, persistableEntities(chunk)));
                } catch (final IOException | RuntimeException e) {
                    entitiesDirty.add(k);
                    unwritten.add(k);
                    LOGGER.error("Failed to save the entities of chunk {},{} of {}", chunk.x(), chunk.z(), key(), e);
                }
            }
        }
    }

    public void addViewer(final ChunkViewSource viewer) {
        synchronized (viewers) {
            if (!viewers.contains(viewer)) {
                viewers.add(viewer);
            }
        }
    }

    public void removeViewer(final ChunkViewSource viewer) {
        viewers.remove(viewer);
    }

    /// Forgets what the generator of this world keeps for chunks no player is near and no generation asked for
    /// since a time: the terrain and the half-decorated chunks around the areas players went through.
    ///
    /// @param unusedSince a [System#nanoTime()] value
    public void expireGenerationCaches(final long unusedSince) {
        final LongSet viewed = viewedChunks();
        // the chunks a player sees, and those their decorations reach as the player walks on
        final LongSet near = new LongOpenHashSet(viewed.size() * 2);
        final LongIterator keys = viewed.iterator();
        while (keys.hasNext()) {
            final long key = keys.nextLong();
            final int chunkX = (int) (key >> 32);
            final int chunkZ = (int) key;
            for (int dx = -GENERATION_MARGIN; dx <= GENERATION_MARGIN; dx++) {
                for (int dz = -GENERATION_MARGIN; dz <= GENERATION_MARGIN; dz++) {
                    near.add(ChunkPos.chunkKey(chunkX + dx, chunkZ + dz));
                }
            }
        }
        generator.expireCaches(unusedSince, near::contains);
    }

    /// Unloads the chunks nobody sees that are not force-loaded, once the save under way is over, saving what changed
    /// there since. One that could not be saved stays until it is.
    ///
    /// @return how many are unloaded, once they are written: never to be waited for on a thread owning any
    public CompletableFuture<Integer> unloadUnusedChunks() {
        return lastSave().thenCompose(_ -> {
            final LongSet unused = unusedChunks();
            return lightSettled(unused).thenCompose(_ -> {
                final List<CompletableFuture<Boolean>> chunks = new ArrayList<>(unused.size());
                final Long2IntOpenHashMap inSquare = new Long2IntOpenHashMap();
                unused.forEach(k -> {
                    final ChunkPos chunk = ChunkPos.fromKey(k);
                    final int before = inSquare.addTo(ChunkPos.chunkKey(chunk.x() >> UNLOAD_SQUARE_SHIFT, chunk.z() >> UNLOAD_SQUARE_SHIFT), 1);
                    chunks.add(unload(chunk, this::isUsed, before / UNLOADS_PER_TICK));
                });
                return CompletableFuture.allOf(chunks.toArray(CompletableFuture<?>[]::new))
                        .completeOnTimeout(null, UNLOAD_PATIENCE_SECONDS, TimeUnit.SECONDS)
                        .thenApply(_ -> (int) chunks.stream().filter(unloaded -> unloaded.getNow(false)).count());
            });
        });
    }

    private LongSet viewedChunks() {
        final LongSet viewed = new LongOpenHashSet();
        for (final ChunkViewSource viewer : viewers.getArray()) {
            viewer.collectViewedChunks(viewed);
        }
        return viewed;
    }

    private LongSet unusedChunks() {
        final LongSet viewed = viewedChunks();
        final LongSet unused = loadedKeys();
        unused.removeIf(k -> viewed.contains(k) || forcedChunks.contains(k) || unwritten.contains(k));
        return unused;
    }

    /// {@return whether a chunk has to stay loaded}: it is force-loaded, or a player sees it
    private boolean isUsed(final long chunkKey) {
        return forcedChunks.contains(chunkKey) || isViewed(chunkKey);
    }

    /// Unloads a chunk, used or not.
    ///
    /// @return whether it is unloaded, once it is written
    public CompletableFuture<Boolean> unloadChunk(final int chunkX, final int chunkZ) {
        return unload(new ChunkPos(chunkX, chunkZ), _ -> false, 0);
    }

    /// Unloads a chunk without losing anything that happened to it. The thread owning it takes it out of this world,
    /// between two changes, so that nothing changes it any longer. Then what is not on disk yet is written on another
    /// thread, while whoever asks for the chunk again waits for it to be.
    ///
    /// @param stays      which chunks are to stay after all, asked on the thread owning the chunk
    /// @param delayTicks how many ticks later it goes, `0` for right away
    /// @return whether it is unloaded, once it is written
    private CompletableFuture<Boolean> unload(final ChunkPos chunk, final LongPredicate stays, final int delayTicks) {
        if (unloading) {
            return CompletableFuture.completedFuture(false); // it goes with this world, whose regions stop
        }
        final CompletableFuture<Boolean> unloaded = new CompletableFuture<>();
        final Runnable leave = () -> {
            Leaving taken = null;
            try {
                taken = takeOut(chunk, stays);
            } catch (final RuntimeException e) {
                LOGGER.error("Failed to unload chunk {},{} of {}: it stays loaded", chunk.x(), chunk.z(), key(), e);
            }
            if (taken == null) {
                unloaded.complete(false);
                return;
            }
            final Leaving column = taken;
            // the light still being worked out around it is its last change
            lightSettled(LongSet.of(chunk.key())).thenRunAsync(() -> unloaded.complete(writeOut(column)), WRITES);
        };
        if (!(delayTicks == 0 ? scheduler.runOrExecute(key(), chunk, leave) : scheduler.executeDelayed(key(), chunk, leave, delayTicks))) {
            unloaded.complete(false);
        }
        return unloaded;
    }

    /// Takes a chunk out of this world with its entities and its ticks, on the thread owning it.
    ///
    /// @return the chunk, to [write][#writeOut], or `null` if it is not loaded or has to stay
    private @Nullable Leaving takeOut(final ChunkPos chunk, final LongPredicate stays) {
        final long k = chunk.key();
        if (unloading || !loaded.containsKey(k) || stays.test(k)) {
            return null;
        }
        final ChunkUnloadListener listener = chunkUnloadListener;
        if (listener != null) {
            listener.chunkUnloading(this, chunk);
        }
        final CompletableFuture<@Nullable ChunkColumn> written = new CompletableFuture<>();
        if (loading.putIfAbsent(k, written) != null) {
            return null; // it has just been loaded
        }
        leaving.add(written);
        final ChunkColumn column = loaded.remove(k);
        Leaving taken = null;
        try {
            // asked again: whoever came to use it meanwhile found it, or waits for what comes of this
            if (column != null && !stays.test(k)) {
                // the only part that may fail comes first: the chunk stays as it is then
                final CompoundBinaryTag savedEntities = takeOutEntities(chunk);
                final ChunkTicks pending = takeOutTicks(column, chunk);
                if (!pending.isEmpty()) {
                    dirty.add(k); // saved again even if it did not change, for how long they still have to wait
                }
                taken = new Leaving(chunk, column, pending, savedEntities, written);
                scheduler.removeChunk(key(), chunk.x(), chunk.z());
                lightManager.forgetChunk(chunk.x(), chunk.z());
            }
            return taken;
        } finally {
            if (taken == null) {
                if (column != null) {
                    loaded.put(k, column);
                }
                arrived(k, written, column);
            }
        }
    }

    /// Writes what a chunk taken out of this world has that is not on disk yet. When that fails, it comes back as it was,
    /// so that nothing of it is lost.
    ///
    /// @return `false` if the chunk came back
    private boolean writeOut(final Leaving taken) {
        final ChunkPos chunk = taken.pos();
        final long k = chunk.key();
        boolean back = false;
        try {
            synchronized (writeLock(k)) {
                if (dirty.remove(k)) {
                    storage.save(dimension, taken.column(), taken.ticks());
                }
                final CompoundBinaryTag savedEntities = taken.entities();
                if (savedEntities != null) {
                    writeEntities(chunk, savedEntities);
                }
            }
        } catch (final Throwable failure) {
            if (unloading) {
                LOGGER.error("Failed to save chunk {},{} of {}, unloaded meanwhile: what changed there last is lost",
                        chunk.x(), chunk.z(), key(), failure);
            } else {
                LOGGER.error("Failed to save chunk {},{} of {} to unload it: it is loaded again", chunk.x(), chunk.z(), key(), failure);
                putBack(taken);
                back = true;
            }
        } finally {
            arrived(k, taken.written(), back ? taken.column() : null);
        }
        return !back;
    }

    private void putBack(final Leaving taken) {
        final long k = taken.pos().key();
        taken.column().setPendingTicks(taken.ticks());
        unwritten.add(k);
        putIn(taken.column(), taken.entities());
        dirty.add(k);
        entitiesDirty.add(k);
    }

    /// Lets those who wait for a chunk go on, now that it is written, or loaded after all.
    ///
    /// @param column the chunk, `null` if they are to load it
    private void arrived(final long chunkKey, final CompletableFuture<@Nullable ChunkColumn> pending, final @Nullable ChunkColumn column) {
        loading.remove(chunkKey);
        pending.complete(column);
        leaving.remove(pending);
    }

    /// A chunk taken out of its world.
    ///
    /// @param ticks    those scheduled for its blocks and fluids
    /// @param entities the data of its entities, `null` if they were never read
    /// @param written  completed once it is written
    private record Leaving(ChunkPos pos, ChunkColumn column, ChunkTicks ticks, @Nullable CompoundBinaryTag entities,
                           CompletableFuture<@Nullable ChunkColumn> written) {
    }

    private void invalidateAudiences() {
        adventure$audiences = null;
    }

    @Override
    public Iterable<? extends Audience> audiences() {
        Iterable<? extends Audience> audiences = adventure$audiences;
        if (audiences == null) {
            audiences = this.entities().stream()
                    .filter(ServerPlayer.class::isInstance)
                    .map(ServerPlayer.class::cast)
                    .toList();
            adventure$audiences = audiences;
        }
        return audiences;
    }

    @Override
    public CompletableFuture<Boolean> unloadChunkAsync(final int chunkX, final int chunkZ) {
        return unload(new ChunkPos(chunkX, chunkZ), this::isUsed, 0);
    }

    @Override
    public CompletableFuture<Void> regenerateChunk(final ChunkPos pos) {
        Preconditions.checkNotNull(pos, "The chunk to generate again in %s must not be null", key());
        return chunkAsync(pos)
                .thenCompose(_ -> generateAgain(pos))
                .thenCompose(fresh -> replaceOnRegion(pos, fresh));
    }

    /// Generates a chunk off the region threads, the loaded one staying as it is meanwhile.
    private CompletableFuture<ChunkColumn> generateAgain(final ChunkPos pos) {
        final CompletableFuture<ChunkColumn> generated = new CompletableFuture<>();
        final Runnable task = () -> {
            try {
                generated.complete(generator.generate(pos.x(), pos.z()));
            } catch (final Throwable failure) {
                generated.completeExceptionally(failure);
            }
        };
        final AsyncChunkLoader loader = chunkLoader;
        if (loader != null) {
            loader.execute(task);
        } else {
            task.run();
        }
        return generated;
    }

    private CompletableFuture<Void> replaceOnRegion(final ChunkPos pos, final ChunkColumn fresh) {
        final CompletableFuture<Void> replaced = new CompletableFuture<>();
        final boolean scheduled = scheduler().execute(key(), pos, () -> {
            try {
                replaceChunk(pos, fresh);
                replaced.complete(null);
            } catch (final IOException e) {
                replaced.completeExceptionally(new UncheckedIOException("Unable to read the chunk " + pos + " of " + key(), e));
            } catch (final RuntimeException e) {
                replaced.completeExceptionally(e);
            }
        });
        if (!scheduled) {
            replaced.completeExceptionally(new IllegalStateException(
                    "The chunk " + pos + " of " + key() + " could not be generated again on its region"));
        }
        return replaced;
    }

    /// Puts a chunk just generated in place of the loaded one, on the thread owning it: its sections,
    /// its block entities and the ticks its generation gave it. Nothing in the old chunk is told it is
    /// removed, so that no container spills; what still points at its blocks, such as a scheduled tick
    /// or a ticking block entity, finds another block there and is dropped.
    private void replaceChunk(final ChunkPos pos, final ChunkColumn fresh) throws IOException {
        ThreadContexts.checkOwnedByCurrentThread(this, pos, "regenerateChunk");
        final ChunkColumn column = getChunk(pos.x(), pos.z());

        for (final AbstractEntity entity : List.copyOf(entities.inChunk(pos))) {
            if (!(entity instanceof ServerPlayer)) {
                FidorialServer.getInstance().entities().despawn(entity);
            }
        }
        unreadEntities.remove(ChunkPos.chunkKey(pos));
        markEntitiesDirty(pos.x(), pos.z());

        portalIndex.chunkReplaced(column);
        for (final ChunkSection section : fresh.sections()) {
            if (section != null) {
                column.putSection(section);
            }
        }
        column.clearBlockEntities();
        for (final BlockEntity blockEntity : fresh.blockEntities()) {
            column.putBlockEntity(blockEntity);
        }
        column.setPendingTicks(fresh.takePendingTicks());
        column.setInhabitedTime(0L);
        portalIndex.chunkLoaded(column);
        markDirty(pos.x(), pos.z());

        relightChunk(pos.x(), pos.z());
        sendToChunkViewers(pos.x(), pos.z(), new ClientboundLevelChunkWithLightPacket(
                FidorialServer.getInstance().worlds().chunkSerializer(), column, generator.dimensionType().hasSkylight()));
        // its new ticks, moving blocks and ticking block entities start as in a chunk just loaded
        final ChunkLoadListener listener = chunkLoadListener;
        if (listener != null) {
            listener.chunkLoaded(this, column);
        }
    }

    public boolean isViewed(final long chunkKey) {
        for (final ChunkViewSource viewer : viewers.getArray()) {
            if (viewer.isViewing(chunkKey)) {
                return true;
            }
        }
        return false;
    }

    public void sendToChunkViewers(final long chunkKey, final ClientboundPacket<?> packet) {
        for (final ChunkViewSource viewer : viewers.getArray()) {
            if (viewer.isViewing(chunkKey)) {
                viewer.send(packet);
            }
        }
    }

    public void sendToChunkViewers(final int chunkX, final int chunkZ, final ClientboundPacket<?> packet) {
        sendToChunkViewers(ChunkPos.chunkKey(chunkX, chunkZ), packet);
    }

    public @Nullable ChunkColumn loadedColumn(final int chunkX, final int chunkZ) {
        return loaded.get(ChunkPos.chunkKey(chunkX, chunkZ));
    }

    public int loadedChunkCount() {
        return loaded.size();
    }

    public void forEachLoadedChunk(final Consumer<ChunkColumn> action) {
        final BaseObjectIterator<@Nullable ChunkColumn> columns = loaded.valueIterator();
        while (columns.hasNext()) {
            final ChunkColumn column = columns.next();
            if (column != null) {
                action.accept(column);
            }
        }
    }

    public WorldLightManager lightManager() {
        return lightManager;
    }

    public void setLightDispatcher(final LightUpdateDispatcher dispatcher) {
        this.lightDispatcher = dispatcher;
    }

    /// Sets who is told of the chunks loaded, read from disk or just generated: what a chunk holds
    /// mid-way, such as a block a piston was moving or a tick still due, moves on from there.
    ///
    /// @param listener listener told of every chunk of this world once loaded, on the thread that read or
    ///                 generated it
    public void setChunkLoadListener(final ChunkLoadListener listener) {
        this.chunkLoadListener = listener;
    }

    /// Told of a chunk that was just loaded, read from disk or generated.
    @FunctionalInterface
    public interface ChunkLoadListener {
        void chunkLoaded(ServerWorld world, ChunkColumn column);
    }

    public void setChunkUnloadListener(final ChunkUnloadListener listener) {
        this.chunkUnloadListener = listener;
    }

    /// Told of a chunk about to be unloaded, on the thread owning it: what is under way there and not in the chunk itself
    /// is to be noted in its [ticks][ScheduledTickEngine], saved with it.
    @FunctionalInterface
    public interface ChunkUnloadListener {
        void chunkUnloading(ServerWorld world, ChunkPos chunk);
    }

    /// Sets who is told of the block entities placed, such as the one of a hopper, which ticks.
    ///
    /// @param listener told of every block entity a placed block brings, on the thread placing it
    public void setBlockEntityListener(final BlockEntityListener listener) {
        this.blockEntityListener = listener;
    }

    /// Told of a block entity a placed block brings: a block of another type took the place of the
    /// previous one. The block entities of a chunk just loaded go to the [ChunkLoadListener].
    @FunctionalInterface
    public interface BlockEntityListener {
        void blockEntityPlaced(ServerWorld world, BlockPosition position, TypedKey<BlockEntityType> type);
    }

    /// Sets the scheduled ticks of every world, which this world schedules its ticks in and saves
    /// with its chunks.
    ///
    /// @param worldTicks the scheduled ticks of every world
    public void setTicks(final ScheduledTickEngine worldTicks) {
        this.ticks = new WorldScheduledTicks(this, worldTicks);
    }

    /// {@inheritDoc}
    ///
    /// @throws IllegalStateException if the ticks of the worlds are not set yet
    @Override
    public WorldScheduledTicks ticks() {
        final WorldScheduledTicks scheduled = ticks;
        if (scheduled == null) {
            throw new IllegalStateException("The scheduled ticks of " + key().asString() + " are not set up yet");
        }
        return scheduled;
    }

    /// {@return when the light of some chunks is worked out}, or it took too long
    private CompletableFuture<@Nullable Void> lightSettled(final LongSet chunkKeys) {
        final LightUpdateDispatcher dispatcher = lightDispatcher;
        return dispatcher == null
                ? CompletableFuture.completedFuture(null)
                : dispatcher.flush(dimension.id(), chunkKeys).copy().completeOnTimeout(null, LIGHT_PATIENCE_SECONDS, TimeUnit.SECONDS);
    }

    public LongSet checkBlockLight(final int x, final int y, final int z, final LightEngine engine) {
        final LongSet dirtyChunks = lightManager.checkBlock(x, y, z, engine);
        dirty.addAll(dirtyChunks);
        return dirtyChunks;
    }

    public LongSet relightChunks(final LongSet chunkKeys, final LightEngine engine) {
        final LongSet needsFullRelight = new LongOpenHashSet();
        final LongSet needsEdgeCheck = new LongOpenHashSet();

        final LongIterator keys = chunkKeys.iterator();
        while (keys.hasNext()) {
            final long key = keys.nextLong();
            final ChunkColumn column = loadedColumn((int) (key >> 32), (int) key);
            if (column == null) {
                continue;
            }
            (column.lightPopulated() ? needsEdgeCheck : needsFullRelight).add(key);
        }

        final LongSet changed = new LongOpenHashSet();

        if (!needsFullRelight.isEmpty()) {
            changed.addAll(lightManager.relightChunks(needsFullRelight, engine));
            final LongIterator relit = needsFullRelight.iterator();
            while (relit.hasNext()) {
                final long key = relit.nextLong();
                final ChunkColumn column = loadedColumn((int) (key >> 32), (int) key);
                if (column != null) {
                    column.setLightPopulated(true);
                }
            }
        }

        if (!needsEdgeCheck.isEmpty()) {
            changed.addAll(lightManager.checkChunkEdges(needsEdgeCheck, engine));
        }

        dirty.addAll(changed);
        return changed;
    }

    public WorldConfiguration configuration() {
        return configuration;
    }

    /// Changes the configuration of this world while it runs: what reads it next follows the new one,
    /// such as the next hopper to tick.
    ///
    /// @param configuration the configuration of this world from now on
    public void setConfiguration(final WorldConfiguration configuration) {
        Preconditions.checkArgument(configuration != null, "The world %s needs a configuration, not null", key().asString());
        this.configuration = configuration;
    }

    /// Gives where players join and respawn by default. The configured spawn is used, unless it was left to its
    /// default value on a world generated from noise: the spawn is then searched once, on dry ground near the origin.
    ///
    /// @return the spawn of this world
    public Location spawnLocation() {
        final WorldConfiguration.Gameplay.Spawn configured = configuration.gameplay().spawn();
        final NoiseChunkGenerator noise = generator.noise();
        if (noise == null || !configured.equals(WorldConfiguration.Gameplay.DEFAULTS.spawn())) {
            return configured.location(this);
        }
        Location known = naturalSpawn;
        if (known == null) {
            synchronized (this) {
                known = naturalSpawn;
                if (known == null) {
                    final int[] found = SpawnSearch.find(this, noise);
                    known = found == null
                            ? configured.location(this)
                            : Location.of(this, found[0] + 0.5, found[1], found[2] + 0.5, configured.yaw(), configured.pitch());
                    naturalSpawn = known;
                }
            }
        }
        return known;
    }

    public int blockLightAt(final int x, final int y, final int z) {
        return lightManager.blockLight(x, y, z);
    }

    public int skyLightAt(final int x, final int y, final int z) {
        return lightManager.skyLight(x, y, z);
    }

    public int lightLevelAt(final int x, final int y, final int z) {
        return lightManager.lightLevel(x, y, z);
    }

    @Override
    public int hashCode() {
        return this.dimension.id().hashCode();
    }

    @Override
    public boolean equals(final @Nullable Object o) {
        return o == this || (o instanceof final ServerWorld world
                && world.dimension.id().equals(this.dimension.id()));
    }

    private final class WorldLightAccess implements LightAccess {
        @Override
        public int minY() {
            return minY;
        }

        @Override
        public int height() {
            return height;
        }

        @Override
        public BlockState blockAt(final int x, final int y, final int z) {
            if (y < minY || y >= minY + height) {
                return BlockState.defaultOf(BlockTypeKeys.AIR);
            }
            final ChunkColumn column = loadedColumn(x >> 4, z >> 4);
            return column == null ? BlockState.defaultOf(BlockTypeKeys.AIR) : column.getBlock(x & 15, y, z & 15);
        }

        @Override
        public @Nullable ChunkLightData lightAt(final int chunkX, final int chunkZ) {
            final ChunkColumn column = loadedColumn(chunkX, chunkZ);
            return column == null ? null : column.lightData();
        }

        @Override
        public int topNonEmptySectionY(final int chunkX, final int chunkZ) {
            final ChunkColumn column = loadedColumn(chunkX, chunkZ);
            return column == null ? (minY >> 4) - 1 : column.topNonEmptySectionY();
        }

        @Override
        public @Nullable BlockColumnAccess columnAt(final int chunkX, final int chunkZ) {
            final ChunkColumn column = loadedColumn(chunkX, chunkZ);
            if (column == null) return null;
            return (localX, worldY, localZ) ->
                    (worldY < minY || worldY >= minY + height)
                            ? BlockState.defaultOf(BlockTypeKeys.AIR)
                            : column.getBlock(localX, worldY, localZ);
        }

        @Override
        public boolean isLightPopulated(final int chunkX, final int chunkZ) {
            final ChunkColumn column = loadedColumn(chunkX, chunkZ);
            if (column == null) return false;
            return column.lightPopulated();
        }

        @Override
        public boolean sectionHasEmissiveBlocks(final int chunkX, final int sectionY, final int chunkZ) {
            final ChunkColumn column = loadedColumn(chunkX, chunkZ);
            if (column == null) {
                return true;
            }
            final int idx = sectionY - column.minSectionY();
            if (idx < 0 || idx >= column.sectionCount()) {
                return false;
            }
            final ChunkSection section = column.sections()[idx];
            return section != null && !section.isEmpty() && section.containsEmissiveBlocks();
        }

        @Override
        public boolean hasSkylight() {
            return dimensionType.hasSkylight();
        }

        @Override
        public ColumnSnapshot snapshotAt(final int chunkX, final int chunkZ) {
            final ChunkColumn column = loadedColumn(chunkX, chunkZ);
            if (column == null) {
                return new ColumnSnapshot(null, null, (minY >> 4) - 1, false);
            }
            final BlockColumnAccess columnAccess = (localX, worldY, localZ) ->
                    (worldY < minY || worldY >= minY + height)
                            ? BlockState.defaultOf(BlockTypeKeys.AIR)
                            : column.getBlock(localX, worldY, localZ);
            return new ColumnSnapshot(column.lightData(), columnAccess, column.topNonEmptySectionY(), column.lightPopulated());
        }
    }
}
