package fr.euphyllia.fidorial.server.world;

import fr.euphyllia.fidorial.server.FidorialServer;
import fr.euphyllia.fidorial.server.configuration.WorldConfiguration;
import fr.euphyllia.fidorial.server.configuration.WorldConfigurationContainer;
import fr.euphyllia.fidorial.server.entity.AbstractEntity;
import fr.euphyllia.fidorial.server.entity.player.ServerPlayer;
import fr.euphyllia.fidorial.server.registry.keys.worldgen.ChunkGeneratorTypeKeys;
import fr.euphyllia.fidorial.server.schedulers.LightUpdateDispatcher;
import fr.euphyllia.fidorial.server.schedulers.ThreadedRegionRegionizer;
import fr.euphyllia.fidorial.server.util.annotations.NeedsToBeRevisited;
import fr.euphyllia.fidorial.server.world.anvil.RegionCompression;
import fr.euphyllia.fidorial.server.world.border.ServerWorldBorder;
import fr.euphyllia.fidorial.server.world.chunk.AnvilChunkSerializer;
import fr.euphyllia.fidorial.server.world.chunk.BlockState;
import fr.euphyllia.fidorial.server.world.entity.AnvilEntitySerializer;
import fr.euphyllia.fidorial.server.world.gamerule.GameRuleOverrides;
import fr.euphyllia.fidorial.server.world.generation.NoiseWorldGenerator;
import fr.euphyllia.fidorial.server.world.portal.PortalPois;
import fr.euphyllia.fidorial.server.world.storage.ChunkStorage;
import fr.euphyllia.fidorial.server.world.storage.Dimension;
import fr.euphyllia.fidorial.server.world.storage.EntityRegionStorage;
import fr.euphyllia.fidorial.server.world.storage.LevelData;
import fr.euphyllia.fidorial.server.world.storage.PoiRegionStorage;
import fr.euphyllia.fidorial.server.world.storage.RegionRecompressor;
import fr.euphyllia.fidorial.server.world.storage.WorldPathsImpl;
import fr.euphyllia.fidorial.server.world.storage.datafixers.WorldFileFixer;
import fr.euphyllia.fidorial.server.world.structure.StructureService;
import fr.euphyllia.fidorial.server.world.tick.ScheduledTickEngine;
import fr.euphyllia.fidorial.server.world.time.WorldTimeEngine;
import fr.euphyllia.fidorial.server.world.weather.WeatherState;
import fr.euphyllia.fidorial.server.world.weather.WorldWeather;
import fr.fidorial.registry.keys.BiomeKeys;
import fr.fidorial.registry.keys.BlockTypeKeys;
import fr.fidorial.world.dimension.types.VanillaDimensionTypes;
import fr.fidorial.world.entity.EntitySpawnBridge;
import fr.fidorial.world.generation.WorldGenerator;
import it.unimi.dsi.fastutil.objects.Object2IntOpenHashMap;
import net.kyori.adventure.key.Key;
import net.kyori.adventure.text.logger.slf4j.ComponentLogger;
import org.jspecify.annotations.Nullable;

import java.io.IOException;
import java.nio.file.Path;
import java.security.SecureRandom;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.IntSupplier;
import java.util.function.Supplier;

public final class ServerWorldManager implements AutoCloseable {

    private static final ComponentLogger LOGGER = ComponentLogger.logger(ServerWorldManager.class);

    private static final SecureRandom SECURE_RANDOM = new SecureRandom();
    // saves and lets go of the worlds unloaded, away from the regions whose stop it waits for
    private static final ExecutorService UNLOADS =
            Executors.newThreadPerTaskExecutor(Thread.ofVirtual().name("fidorial-world-unload-", 0).factory());

    private final WorldPathsImpl paths;
    private final LevelData levelData;
    private final ChunkStorage storage;
    private final EntityRegionStorage entityStorage;
    private final PoiRegionStorage poiStorage;
    private final AnvilEntitySerializer entitySerializer;
    private final ThreadedRegionRegionizer scheduler;
    private final Map<Key, ServerWorld> worlds = new ConcurrentHashMap<>();
    private volatile @Nullable LightUpdateDispatcher lightDispatcher;
    private volatile ServerWorld.@Nullable ChunkLoadListener chunkLoadListener;
    private volatile ServerWorld.@Nullable ChunkUnloadListener chunkUnloadListener;
    private volatile Supplier<PortalPois> portalPois = () -> PortalPois.NONE;
    private volatile ServerWorld.@Nullable BlockEntityListener blockEntityListener;
    private volatile @Nullable ScheduledTickEngine ticks;
    private volatile Consumer<Key> unloadListener = _ -> {};
    private final BlockStateRegistry blockStates;
    private volatile @Nullable ChunkGenerator defaultGenerator;
    private volatile @Nullable AsyncChunkLoader chunkLoader;
    private volatile @Nullable IntSupplier entityIdSupplier;
    private volatile @Nullable EntitySpawnBridge entityBridge;
    private volatile @Nullable StructureService structures;
    private volatile @Nullable Key preferredDefaultKey;
    private volatile @Nullable Key defaultWorldKey;
    private final WorldConfigurationContainer configurations;

    private ServerWorldManager(
            final WorldPathsImpl paths,
            final LevelData levelData,
            final ChunkStorage storage,
            final EntityRegionStorage entityStorage,
            final PoiRegionStorage poiStorage,
            final AnvilEntitySerializer entitySerializer,
            final BlockStateRegistry blockStates,
            final ThreadedRegionRegionizer scheduler,
            final WorldConfigurationContainer configurations
    ) {
        this.paths = paths;
        this.levelData = levelData;
        this.storage = storage;
        this.entityStorage = entityStorage;
        this.poiStorage = poiStorage;
        this.entitySerializer = entitySerializer;
        this.blockStates = blockStates;
        this.scheduler = scheduler;
        this.configurations = configurations;
    }

    public static ServerWorldManager openOrCreate(final Path worldRoot, final BlockStateRegistry blockStates, final ThreadedRegionRegionizer scheduler, final List<Key> initialPacks, final WorldConfigurationContainer configurations) throws IOException {
        return openOrCreate(worldRoot, blockStates, scheduler, null, initialPacks, configurations);
    }

    public static ServerWorldManager openOrCreate(final Path worldRoot, final BlockStateRegistry blockStates, final ThreadedRegionRegionizer scheduler,
                                                  final @Nullable Long newWorldSeed, final List<Key> initialPacks, final WorldConfigurationContainer configurations) throws IOException {
        final WorldPathsImpl paths = new WorldPathsImpl(worldRoot, WorldPathsImpl.Layout.MODERN);
        WorldFileFixer.run(paths);

        final LevelData levelData;
        if (paths.levelDat().toFile().isFile()) {
            levelData = LevelData.read(paths.dataDir(), paths.levelDat());
            LOGGER.info("World loaded: {} (DataVersion {})", levelData.levelName, levelData.dataVersion);
        } else {
            levelData = new LevelData();
            levelData.seed = newWorldSeed != null ? newWorldSeed : SECURE_RANDOM.nextLong();
            levelData.applyInitialPacks(initialPacks);
            levelData.write(paths.dataDir(), paths.levelDat());
            LOGGER.info("New world created in {}", worldRoot);
        }

        final Function<Key, RegionCompression> compression =
                dimension -> configurations.resolve(dimension).storage().regionCompression();

        final AnvilChunkSerializer serializer = new AnvilChunkSerializer();
        final ChunkStorage storage = new ChunkStorage(paths, serializer, BlockState.defaultOf(BlockTypeKeys.AIR), BiomeKeys.PLAINS, compression);

        final EntityRegionStorage entityStorage = new EntityRegionStorage(paths, compression);
        final PoiRegionStorage poiStorage = new PoiRegionStorage(paths, compression);
        final AnvilEntitySerializer entitySerializer = new AnvilEntitySerializer();

        return new ServerWorldManager(paths, levelData, storage, entityStorage, poiStorage, entitySerializer, blockStates,
                scheduler, configurations);
    }

    public ServerWorld registerDimension(final Dimension dim, final ChunkGenerator generator) {
        return registerDimension(dim, generator, levelData.seed);
    }

    public ServerWorld registerDimension(final Dimension dim, final ChunkGenerator generator, final long seed) {
        if (!worlds.containsKey(dim.id())) {
            final WorldConfiguration.Storage storageConfig = configurations.loadWorld(dim.id(), paths.configFile(dim)).storage();
            RegionRecompressor.convertIfChanged(paths, dim, storage, entityStorage,
                    storageConfig.regionCompression(), storageConfig.convertExistingChunks());
        }
        final ServerWorld world = worlds.computeIfAbsent(dim.id(), _ -> newWorld(dim, generator, seed));
        restoreForcedChunks(world);
        restoreGameRuleOverrides(world);
        reassignDefaultWorld();
        return world;
    }

    private ServerWorld newWorld(final Dimension dim, final ChunkGenerator generator, final long seed) {
        final WorldConfiguration configuration = configurations.loadWorld(dim.id(), paths.configFile(dim));
        final StructureService structureService = structures;
        final ChunkGenerator effective = structureService == null
                ? generator
                : structureService.wrap(dim.id(), generator, seed, configuration.gameplay()::generateStructures);
        levelData.generators.put(dim.id(), new LevelData.DimensionGenerator(dim, effective.describeForSave()));
        final boolean overworld = Dimension.OVERWORLD.id().equals(dim.id());
        final ServerWorld world = new ServerWorld(dim, seed, storage, entityStorage, poiStorage, this::portalPois, entitySerializer,
                effective, blockStates,
                scheduler, levelData.gameRules, overworld ? levelData.weather : new WeatherState(), configuration,
                paths.forDimension(dim));
        if (chunkLoader != null) {
            world.setChunkLoader(chunkLoader);
        }
        if (entityIdSupplier != null && entityBridge != null) {
            world.setEntityBridge(entityIdSupplier, entityBridge);
        }
        if (lightDispatcher != null) {
            world.setLightDispatcher(lightDispatcher);
        }
        if (chunkLoadListener != null) {
            world.setChunkLoadListener(chunkLoadListener);
        }
        if (chunkUnloadListener != null) {
            world.setChunkUnloadListener(chunkUnloadListener);
        }
        if (blockEntityListener != null) {
            world.setBlockEntityListener(blockEntityListener);
        }
        if (ticks != null) {
            world.setTicks(ticks);
        }
        restoreTime(world);
        restoreWeather(world);
        restoreBorder(world);
        return world;
    }

    public WorldConfigurationContainer configurations() {
        return configurations;
    }

    /// Sets the key of the world preferred as the server's default.
    ///
    /// This preference is remembered even while the world it names is unloaded, so that
    /// reloading it later automatically restores it as the active default. Pass `null`
    /// to clear the preference.
    ///
    /// @param key the preferred default world's key, or `null` to clear it
    /// @since 0.1.0
    public void setDefaultWorld(final @Nullable Key key) {
        this.preferredDefaultKey = key;
        reassignDefaultWorld();
    }

    /// {@return the configured default world key set via {@link #setDefaultWorld}, or {@linkplain Optional#empty()}
    /// if none is set, independent of whether that world is currently loaded}
    public Optional<Key> defaultWorldKey() {
        return Optional.ofNullable(preferredDefaultKey);
    }

    /// {@return the currently active default world, or {@link Optional#empty()} if no world is loaded}
    ///
    /// @since 0.1.0
    public Optional<ServerWorld> defaultWorld() {
        final Key key = defaultWorldKey;
        return key == null ? Optional.empty() : Optional.ofNullable(world(key));
    }

    private Path forcedChunksFile(final ServerWorld world) {
        return paths.dimensionDataDir(world.dimension()).resolve(Key.MINECRAFT_NAMESPACE).resolve(ForcedChunks.FILE_NAME);
    }

    private void restoreForcedChunks(final ServerWorld world) {
        try {
            final int restored = world.forcedChunks().restore(forcedChunksFile(world));
            if (restored > 0) {
                LOGGER.info("{} force-loaded chunk(s) restored in {}", restored, world.key());
                world.loadForcedChunks();
            }
        } catch (final IOException e) {
            LOGGER.error("Unable to read the force-loaded chunks of {}", world.key(), e);
        }
    }

    private void saveForcedChunks(final ServerWorld world) throws IOException {
        world.forcedChunks().saveIfDirty(forcedChunksFile(world));
    }

    private Path gameRuleOverridesFile(final ServerWorld world) {
        return paths.dimensionDataDir(world.dimension()).resolve("fidorial").resolve(GameRuleOverrides.FILE_NAME);
    }

    private void restoreGameRuleOverrides(final ServerWorld world) {
        try {
            final int restored = world.gameRuleValues().restore(gameRuleOverridesFile(world));
            if (restored > 0) {
                LOGGER.info("{} game rule override(s) restored in {}", restored, world.key());
            }
        } catch (final IOException e) {
            LOGGER.error("Unable to read the game rule overrides of {}", world.key(), e);
        }
    }

    private void saveGameRuleOverrides(final ServerWorld world) throws IOException {
        world.gameRuleValues().saveIfDirty(gameRuleOverridesFile(world));
    }

    private static boolean weatherInLevelData(final ServerWorld world) {
        return Dimension.OVERWORLD.id().equals(world.key());
    }

    private Path weatherFile(final ServerWorld world) {
        return paths.dimensionDataDir(world.dimension()).resolve("fidorial").resolve(WorldWeather.FILE_NAME);
    }

    private void restoreWeather(final ServerWorld world) {
        if (weatherInLevelData(world)) {
            return;
        }
        try {
            if (world.weather().restore(weatherFile(world))) {
                LOGGER.debug("Weather of {} restored: {}", world.key(), world.weather().weather());
            }
        } catch (final IOException e) {
            LOGGER.error("Unable to read the weather of {}", world.key(), e);
        }
    }

    private void saveWeather(final ServerWorld world) throws IOException {
        if (!weatherInLevelData(world)) {
            world.weather().save(weatherFile(world));
        }
    }

    private Path borderFile(final ServerWorld world) {
        return paths.dimensionDataDir(world.dimension()).resolve("minecraft").resolve(ServerWorldBorder.FILE_NAME);
    }

    private void restoreBorder(final ServerWorld world) {
        try {
            if (world.worldBorder().restore(borderFile(world))) {
                LOGGER.debug("Border of {} restored: {}", world.key(), world.worldBorder());
            }
        } catch (final IOException | RuntimeException e) {
            LOGGER.error("Unable to read the world border of {}", world.key(), e);
        }
    }

    private void saveBorder(final ServerWorld world) throws IOException {
        world.worldBorder().save(borderFile(world));
    }

    private void restoreTime(final ServerWorld world) {
        final LevelData.WorldTime saved = levelData.worldTime(world.dimension().id());
        if (saved == null) {
            return;
        }
        world.dayNightCycle().restore(saved.worldAge(), saved.dayTime(), saved.doDaylightCycle());
        LOGGER.debug(
                "Cycle de {} restaure a {} ticks",
                world.dimension().id(),
                world.dayNightCycle().timeOfDay());
    }

    private void captureTimes() {
        for (final ServerWorld world : worlds.values()) {
            final WorldTimeEngine cycle = world.dayNightCycle();
            levelData.setWorldTime(
                    world.dimension().id(), cycle.worldAge(), cycle.time(), cycle.doDaylightCycle());
        }
    }

    public void setEntityBridge(final IntSupplier idSupplier, final EntitySpawnBridge bridge) {
        this.entityIdSupplier = idSupplier;
        this.entityBridge = bridge;
        for (final ServerWorld world : worlds.values()) {
            world.setEntityBridge(idSupplier, bridge);
        }
    }

    public void setChunkLoader(final AsyncChunkLoader loader) {
        this.chunkLoader = loader;
        for (final ServerWorld world : worlds.values()) {
            world.setChunkLoader(loader);
        }
    }

    public void setLightDispatcher(final LightUpdateDispatcher dispatcher) {
        this.lightDispatcher = dispatcher;
        for (final ServerWorld world : worlds.values()) {
            world.setLightDispatcher(dispatcher);
        }
    }

    /// Sets where the worlds read which portal blocks they record, and under which name.
    ///
    /// @param pois the points of interest the portal types in effect record
    public void setPortalPois(final Supplier<PortalPois> pois) {
        this.portalPois = pois;
    }

    private PortalPois portalPois() {
        return portalPois.get();
    }

    public void setChunkLoadListener(final ServerWorld.ChunkLoadListener listener) {
        this.chunkLoadListener = listener;
        for (final ServerWorld world : worlds.values()) {
            world.setChunkLoadListener(listener);
        }
    }

    public void setChunkUnloadListener(final ServerWorld.ChunkUnloadListener listener) {
        this.chunkUnloadListener = listener;
        for (final ServerWorld world : worlds.values()) {
            world.setChunkUnloadListener(listener);
        }
    }

    public void setBlockEntityListener(final ServerWorld.BlockEntityListener listener) {
        this.blockEntityListener = listener;
        for (final ServerWorld world : worlds.values()) {
            world.setBlockEntityListener(listener);
        }
    }

    /// Sets the scheduled ticks of every world.
    ///
    /// @param worldTicks the scheduled ticks
    public void setTicks(final ScheduledTickEngine worldTicks) {
        this.ticks = worldTicks;
        for (final ServerWorld world : worlds.values()) {
            world.setTicks(worldTicks);
        }
    }

    /// Sets what is told of each world unloaded, by its key, to forget it: once its regions stopped and
    /// it is saved, and before another world can be loaded under that key.
    ///
    /// @param listener called with the key of the world, by a thread owning no region
    public void setUnloadListener(final Consumer<Key> listener) {
        this.unloadListener = listener;
    }

    public void setStructureService(final StructureService structures) {
        this.structures = structures;
    }

    public void setDefaultGenerator(final ChunkGenerator generator) {
        this.defaultGenerator = generator;
    }

    public ServerWorld overworld() {
        final ChunkGenerator chunkGenerator = defaultGenerator;
        final ChunkGenerator generator;
        if (ChunkGeneratorTypeKeys.DEBUG.equals(levelData.savedGeneratorType(Dimension.OVERWORLD.id()))) {
            generator = new DebugChunkGenerator(VanillaDimensionTypes.OVERWORLD, blockStates);
        } else {
            generator = chunkGenerator != null ? chunkGenerator : FlatChunkGenerator.cobblestone(VanillaDimensionTypes.OVERWORLD);
        }
        return registerDimension(Dimension.OVERWORLD, generator);
    }

    /// Registers the nether of this save, generated from the same seed as the overworld.
    ///
    /// @param generator what generates its chunks
    public ServerWorld theNether(final ChunkGenerator generator) {
        return registerDimension(Dimension.THE_NETHER, generator);
    }

    /// Registers the End of this save, generated from the same seed as the overworld.
    ///
    /// @param generator what generates its chunks
    public ServerWorld theEnd(final ChunkGenerator generator) {
        return registerDimension(Dimension.THE_END, generator);
    }

    private @Nullable ServerWorld mostPopulatedWorld() {
        if (worlds.isEmpty()) {
            return null;
        }

        final Object2IntOpenHashMap<Key> population = new Object2IntOpenHashMap<>();
        for (final ServerPlayer player : FidorialServer.getInstance().players().online()) {
            population.addTo(player.world().key(), 1);
        }

        ServerWorld best = null;
        int bestCount = -1;
        for (final ServerWorld world : worlds.values()) {
            final int count = population.getInt(world.key());
            if (best == null || count > bestCount || (count == bestCount && world.key().compareTo(best.key()) < 0)) {
                best = world;
                bestCount = count;
            }
        }
        return best;
    }

    public Collection<ServerWorld> worlds() {
        return Collections.unmodifiableCollection(worlds.values());
    }

    public ServerWorld createWorld(final Key key, final long seed, final @Nullable WorldGenerator generator, final boolean silent) {
        final ChunkGenerator chunkGenerator;
        if (generator instanceof final NoiseWorldGenerator noise) {
            chunkGenerator = noise.forSeed(seed);
        } else if (generator != null) {
            chunkGenerator = new PluginBackedChunkGenerator(generator, FlatChunkGenerator.cobblestone(generator.dimensionType()));
        } else {
            chunkGenerator = FlatChunkGenerator.cobblestone(VanillaDimensionTypes.OVERWORLD);
        }

        final Dimension dim = Dimension.datapack(key, chunkGenerator.dimensionType().key());

        final boolean existed = worlds.containsKey(dim.id());
        final ServerWorld world = registerDimension(dim, chunkGenerator, seed);
        if (!existed && !silent) {
            LOGGER.info(
                    "World '{}' created (seed={}, generator={})",
                    key,
                    seed,
                    generator == null ? "flat" : generator instanceof final NoiseWorldGenerator noise
                            ? noise.describe() : generator.getClass().getName());
        }
        // resend worlds
        FidorialServer.getInstance().players().online().forEach(ServerPlayer::enterConfigurationPhase);
        return world;
    }

    // FIXME: a teleport already on its way when the world starts unloading may still arrive in it, or be dropped with its regions
    /// Unloads a world. Its regions stop first, so that nothing changes it while it is saved: what it
    /// holds is then saved as it is, and let go of.
    ///
    /// @return whether the world was unloaded, once it is: `false` at once, without anything
    ///         done, when there is no such world, it is the last one, or players are in it
    @NeedsToBeRevisited("Is prone to a race")
    public CompletableFuture<Boolean> unloadWorld(final Key key, final boolean save) {
        final ServerWorld world = world(key);
        if (world == null) {
            return CompletableFuture.completedFuture(false);
        }

        if (worlds.size() <= 1) {
            LOGGER.warn("Refusal to unload {}: it is the last loaded world.", key);
            return CompletableFuture.completedFuture(false);
        }

        final boolean hasPlayers = FidorialServer.getInstance().players().online().stream().anyMatch(player -> player.world().equals(world));
        if (hasPlayers) {
            LOGGER.warn("Refusal to unload {}: players are still present there.", key);
            return CompletableFuture.completedFuture(false);
        }

        LOGGER.debug("Unloading world '{}' (save={})", key, save);
        world.markUnloading();
        world.forcedChunks().releaseTickets();
        // its chunks go with it, without being unloaded one by one: its regions stop with it
        return FidorialServer.getInstance().workers().regionizer().forgetWorld(key)
                // even unsaved, nothing of it may still be written once it is unloaded
                .thenComposeAsync(_ -> save ? saveWorld(world) : world.whenWritten(), UNLOADS)
                .handleAsync((_, failure) -> {
                    if (failure != null) {
                        LOGGER.error("Saving world {} before unloading it failed", key, failure);
                    }
                    forget(world);
                    return true;
                }, UNLOADS);
    }

    /// Lets go of a world whose regions stopped: no thread owns its entities any longer.
    private void forget(final ServerWorld world) {
        final Key key = world.key();
        for (final AbstractEntity entity : world.entityManager().all()) {
            entity.remove();
            FidorialServer.getInstance().entities().tracker().untrack(entity);
        }
        // before the key is free: a world loaded again under it has ticks of its own
        final ScheduledTickEngine worldTicks = ticks;
        if (worldTicks != null) {
            worldTicks.forget(key);
        }
        unloadListener.accept(key);
        worlds.remove(key);
        configurations.unloadWorld(key);
        reassignDefaultWorld();

        final StructureService structureService = structures;
        if (structureService != null) {
            structureService.forget(key);
        }
        LOGGER.debug("Removed world '{}' from manager", key);
        FidorialServer.getInstance().players().online().forEach(ServerPlayer::enterConfigurationPhase);
    }

    /// Re-resolves the currently active default world.
    ///
    /// Resolution order:
    ///
    ///   1. the [preferred default world][#setDefaultWorld], if currently loaded;
    ///   2. the overworld, if loaded;
    ///   3. otherwise, the loaded world with the most players currently in it.
    private void reassignDefaultWorld() {
        final Key preferred = preferredDefaultKey;
        final ServerWorld preferredWorld = preferred != null ? worlds.get(preferred) : null;
        final ServerWorld overworld = worlds.get(Dimension.OVERWORLD.id());
        final ServerWorld next = preferredWorld != null ? preferredWorld
                : overworld != null ? overworld
                : mostPopulatedWorld();

        final Key previous = defaultWorldKey;
        final Key resolved = next == null ? null : next.key();
        if (Objects.equals(previous, resolved)) {
            return;
        }
        defaultWorldKey = resolved;

        if (resolved == null) {
            LOGGER.warn("No default world is currently resolvable: no worlds are loaded.");
        } else if (previous == null) {
            LOGGER.info("Default world set to {}", resolved);
        } else {
            LOGGER.info("Default world changed from {} to {}", previous, resolved);
        }
    }

    public @Nullable ServerWorld dimension(final Dimension dim) {
        return worlds.get(dim.id());
    }

    public @Nullable ServerWorld world(final Key worldKey) {
        return worlds.get(worldKey);
    }

    public LevelData levelData() {
        return levelData;
    }

    public WorldPathsImpl paths() {
        return paths;
    }

    /// Saves every world, and waits for all of it to be written.
    public void saveAll() throws IOException {
        captureTimes();
        levelData.write(paths.dataDir(), paths.levelDat());
        final List<CompletableFuture<?>> saves = new ArrayList<>(worlds.size());
        for (final ServerWorld w : worlds.values()) {
            saves.add(saveFiles(w));
        }
        CompletableFuture.allOf(saves.toArray(CompletableFuture<?>[]::new)).join();
        LOGGER.info("World saved ({} dimension(s))", worlds.size());
    }

    /// Saves a world on its own, with its time in the level data.
    ///
    /// @return when its chunks and entities are saved, or failed to be
    private CompletableFuture<@Nullable Void> saveWorld(final ServerWorld world) {
        final WorldTimeEngine cycle = world.dayNightCycle();
        levelData.setWorldTime(world.dimension().id(), cycle.worldAge(), cycle.time(), cycle.doDaylightCycle());
        try {
            levelData.write(paths.dataDir(), paths.levelDat());
            return saveFiles(world);
        } catch (final IOException e) {
            return CompletableFuture.failedFuture(e);
        }
    }

    /// Saves what belongs to a world: its chunks and entities, its portals, forced chunks, rules,
    /// weather and border.
    ///
    /// @return when its chunks and entities are saved
    private CompletableFuture<@Nullable Void> saveFiles(final ServerWorld world) throws IOException {
        final CompletableFuture<@Nullable Void> chunks = world.saveAll();
        world.savePortals();
        saveForcedChunks(world);
        saveGameRuleOverrides(world);
        saveWeather(world);
        saveBorder(world);
        return chunks;
    }

    /// Forgets, in every world, what generation keeps for chunks no player is near and none asked for since a time.
    ///
    /// @param unusedSince a [System#nanoTime()] value
    public void expireGenerationCaches(final long unusedSince) {
        for (final ServerWorld w : worlds.values()) {
            w.expireGenerationCaches(unusedSince);
        }
    }

    public CompletableFuture<Integer> unloadUnusedChunks() {
        CompletableFuture<Integer> total = CompletableFuture.completedFuture(0);
        for (final ServerWorld w : worlds.values()) {
            total = total.thenCombine(w.unloadUnusedChunks(), Integer::sum);
        }
        return total;
    }

    public void saveDirty() throws IOException {
        for (final ServerWorld w : worlds.values()) {
            w.saveDirty();
            w.savePortals();
            saveForcedChunks(w);
            saveGameRuleOverrides(w);
            saveWeather(w);
            saveBorder(w);
        }
    }

    @Override
    public void close() throws IOException {
        saveAll();
        storage.close();
        entityStorage.close();
        poiStorage.close();
    }
}
