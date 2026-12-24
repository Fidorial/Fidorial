package fr.euphyllia.fidorial.server.world;

import fr.euphyllia.fidorial.server.configuration.ServerConfiguration;
import fr.euphyllia.fidorial.server.configuration.WorldConfigurationContainer;
import fr.euphyllia.fidorial.server.debug.DebugModule;
import fr.euphyllia.fidorial.server.entity.EntityModule;
import fr.euphyllia.fidorial.server.entity.EntityTickHandler;
import fr.euphyllia.fidorial.server.entity.player.PlayerList;
import fr.euphyllia.fidorial.server.entity.player.PlayerModule;
import fr.euphyllia.fidorial.server.entity.player.ServerPlayer;
import fr.euphyllia.fidorial.server.lifecycle.Quietly;
import fr.euphyllia.fidorial.server.lifecycle.ServerModule;
import fr.euphyllia.fidorial.server.lifecycle.ServiceRegistrar;
import fr.euphyllia.fidorial.server.network.protocol.packet.clientbound.play.ClientboundBlockUpdatePacket;
import fr.euphyllia.fidorial.server.registry.RegistryModule;
import fr.euphyllia.fidorial.server.registry.ServerRegistry;
import fr.euphyllia.fidorial.server.registry.keys.worldgen.ChunkGeneratorTypeKeys;
import fr.euphyllia.fidorial.server.schedulers.DayNightThread;
import fr.euphyllia.fidorial.server.schedulers.LightUpdateDispatcher;
import fr.euphyllia.fidorial.server.schedulers.ThreadedRegionRegionizer;
import fr.euphyllia.fidorial.server.schedulers.WorkerModule;
import fr.euphyllia.fidorial.server.schedulers.tick.ServerTickRates;
import fr.euphyllia.fidorial.server.world.block.blockentity.TickingBlockEntities;
import fr.euphyllia.fidorial.server.world.block.chest.TrappedChestBlock;
import fr.euphyllia.fidorial.server.world.block.hopper.Hoppers;
import fr.euphyllia.fidorial.server.world.block.redstone.DaylightDetectorBlock;
import fr.euphyllia.fidorial.server.world.block.redstone.MovingBlock;
import fr.euphyllia.fidorial.server.world.block.redstone.TorchBurnouts;
import fr.euphyllia.fidorial.server.world.border.ServerWorldBorder;
import fr.euphyllia.fidorial.server.world.chunk.BlockState;
import fr.euphyllia.fidorial.server.world.farming.FidorialFarmingEngine;
import fr.euphyllia.fidorial.server.world.fluid.FluidEngine;
import fr.euphyllia.fidorial.server.world.gamerule.FidorialGameRules;
import fr.euphyllia.fidorial.server.world.generation.NoiseChunkGenerator;
import fr.euphyllia.fidorial.server.world.generation.NoiseTerrainService;
import fr.euphyllia.fidorial.server.world.generation.block.BlockLookup;
import fr.euphyllia.fidorial.server.world.generation.climate.EndBiomes;
import fr.euphyllia.fidorial.server.world.generation.data.WorldgenData;
import fr.euphyllia.fidorial.server.world.light.LightBroadcaster;
import fr.euphyllia.fidorial.server.world.portal.FidorialPortalEngine;
import fr.euphyllia.fidorial.server.world.redstone.FidorialRedstoneEngine;
import fr.euphyllia.fidorial.server.world.storage.Dimension;
import fr.euphyllia.fidorial.server.world.storage.LevelData;
import fr.euphyllia.fidorial.server.world.structure.StructureService;
import fr.euphyllia.fidorial.server.world.structure.gen.RegistryBlockValidator;
import fr.euphyllia.fidorial.server.world.tick.ScheduledTickEngine;
import fr.euphyllia.fidorial.server.world.weather.WeatherEngine;
import fr.fidorial.event.EventBus;
import fr.fidorial.gamerule.GameRuleDefinition;
import fr.fidorial.gamerule.GameRules;
import fr.fidorial.math.BlockPosition;
import fr.fidorial.registry.RegistryKey;
import fr.fidorial.registry.TypedKey;
import fr.fidorial.registry.data.GameRule;
import fr.fidorial.registry.keys.BlockEntityTypeKeys;
import fr.fidorial.registry.keys.GameRuleKeys;
import fr.fidorial.service.ServiceRegistry;
import fr.fidorial.world.World;
import fr.fidorial.world.WorldManager;
import fr.fidorial.world.WorldSpec;
import fr.fidorial.world.biome.BiomeDefinition;
import fr.fidorial.world.block.BlockData;
import fr.fidorial.world.block.BlockType;
import fr.fidorial.world.dimension.DimensionTypeDefinition;
import fr.fidorial.world.dimension.types.VanillaDimensionTypes;
import fr.fidorial.world.farming.FarmingBehaviour;
import fr.fidorial.world.farming.FarmingEngine;
import fr.fidorial.world.farming.FarmingWorld;
import fr.fidorial.world.fluid.FluidManager;
import fr.fidorial.world.generation.NoiseTerrains;
import fr.fidorial.world.portal.PortalEngine;
import fr.fidorial.world.redstone.RedstoneBehaviour;
import fr.fidorial.world.redstone.RedstoneEngine;
import fr.fidorial.world.redstone.RedstoneWorld;
import fr.fidorial.world.structure.StructureManager;
import fr.fidorial.world.weather.WeatherManager;
import net.kyori.adventure.key.Key;
import net.kyori.adventure.text.logger.slf4j.ComponentLogger;
import org.jspecify.annotations.Nullable;

import java.io.IOException;
import java.util.Collection;
import java.util.Optional;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;

/// The worlds and everything that runs on them: weather, day/night cycle, light, fluids, redstone,
/// farming, portals, block edits, structures, game rules and boss bars.
///
/// This is the server's implementation of the [WorldManager] API.
public final class WorldModule implements ServerModule, WorldManager {

    private static final ComponentLogger LOGGER = ComponentLogger.logger(WorldModule.class);

    private final ServiceRegistry services;
    private final RegistryModule registries;
    private final PlayerList online;
    private final ServerWorldManager manager;
    private final StructureService structures;
    private final NoiseTerrainService noiseTerrains;
    private final WeatherEngine weather;
    private final FluidEngine fluids;
    private final ScheduledTickEngine ticks;
    private final FidorialGameRules gameRules;
    private final DayNightThread dayNight;
    private final ServerTickRates tickRates;
    private final BossBarRegistry bossBars;
    private final ChunkNetworkSerializer chunkSerializer;
    private final LightBroadcaster lightBroadcaster;
    private final LightUpdateDispatcher light;
    private final BlockEditService blockEdits;
    private final ThreadedRegionRegionizer regionizer;
    private final FidorialRedstoneEngine redstone;
    private final EntityTickHandler entityTicks;
    private final FidorialFarmingEngine farming;
    private final FidorialPortalEngine portals;
    private final TickingBlockEntities tickingBlockEntities;
    private final AtomicBoolean unloadingChunks = new AtomicBoolean(false);
    private final long generationCacheNanos;

    public WorldModule(
            final ServerConfiguration config, final EventBus events, final ServiceRegistry services,
            final RegistryModule registries, final WorkerModule scheduler, final PlayerModule players,
            final EntityModule entities, final DebugModule debug) throws IOException {
        this.services = services;
        this.registries = registries;
        this.generationCacheNanos = TimeUnit.SECONDS.toNanos(config.general().generationCacheSeconds());
        this.online = players.connections();

        this.manager = ServerWorldManager.openOrCreate(
                config.worlds().path(), registries.blockStates(), scheduler.regionizer(), config.worlds().levelSeed(),
                config.worlds().initialEnabledPacks(), WorldConfigurationContainer.load(ServerConfiguration.DIRECTORY));
        this.structures = new StructureService(
                config.worlds().path().resolve("datapacks"), new RegistryBlockValidator(registries.blocks()));
        this.noiseTerrains = newNoiseTerrains(registries, manager, structures);
        this.weather = new WeatherEngine(manager);
        this.fluids = new FluidEngine(scheduler.regionizer(), world -> redstone().world(world));
        this.ticks = new ScheduledTickEngine(manager, scheduler.regionizer());
        this.gameRules = new FidorialGameRules(manager.levelData(), events);
        this.dayNight = new DayNightThread(manager, registries.registry(RegistryKey.WORLD_CLOCK));
        this.tickRates = new ServerTickRates(scheduler.regionizer(), dayNight, weather);
        this.bossBars = new BossBarRegistry(manager.levelData(), online::players);
        this.chunkSerializer = new ChunkNetworkSerializer(
                registries.blockStates(), registries.registry(RegistryKey.BIOME),
                registries.registry(RegistryKey.BLOCK_ENTITY_TYPE)
        );
        this.lightBroadcaster = new LightBroadcaster(chunkSerializer, manager::world);
        this.light = new LightUpdateDispatcher(
                config.threading().lightWorkers(), lightBroadcaster, manager::world);
        this.blockEdits = new BlockEditService(
                registries.blockStates(),
                (world, pos, stateId) -> world.sendToChunkViewers(
                        pos.chunk().key(), new ClientboundBlockUpdatePacket(pos, stateId)),
                light::queueBlockChange);
        this.regionizer = scheduler.regionizer();
        this.redstone = new FidorialRedstoneEngine(
                regionizer, registries.blockStates(), registries.redstone(), blockEdits);
        this.entityTicks = entities.tickHandler(manager);
        this.tickingBlockEntities = new TickingBlockEntities(manager, regionizer);
        tickingBlockEntities.register(BlockEntityTypeKeys.PISTON, MovingBlock.INSTANCE);
        tickingBlockEntities.register(BlockEntityTypeKeys.HOPPER, Hoppers.INSTANCE);
        tickingBlockEntities.register(BlockEntityTypeKeys.DAYLIGHT_DETECTOR, DaylightDetectorBlock.INSTANCE);
        this.farming = new FidorialFarmingEngine(
                manager, regionizer, registries.blockStates(), registries.farming(), blockEdits,
                registries.serverRegistries(), online::players);
        this.portals = new FidorialPortalEngine(regionizer, blockEdits, scheduler.chunkWorker()::execute, registries.portals());

        // Wiring that cannot go through constructors (circular references). Done before plugins
        // load, so that a world created by a plugin is complete.
        manager.setStructureService(structures);
        manager.setChunkLoader(scheduler.chunkWorker());
        manager.setLightDispatcher(light);
        manager.setPortalPois(registries.portals()::pois);
        manager.setChunkLoadListener((world, column) -> {
            ticks.resume(world, column);
            tickingBlockEntities.resume(world, column);
        });
        manager.setChunkUnloadListener(redstone::chunkUnloading);
        manager.setBlockEntityListener(tickingBlockEntities::placed);
        manager.setTicks(ticks);
        manager.setUnloadListener(this::forget);
        ticks.setBlockRunner(this::runBlockTick);
        ticks.setFluidRunner((world, position, fluid) -> {
            fluids.tick(world, position, fluid);
            return true;
        });
        ticks.setWaitingRunner((world, block) -> redstone.world(world).lookAgain(block));
        manager.setEntityBridge(entities.ids()::allocate, entities.spawnBridge());
        manager.setDefaultWorld(config.worlds().defaultWorld());
        manager.setDefaultGenerator(new ServiceBackedChunkGenerator(services, overworldGenerator()));
        fluids.setDebugEvents(debug.gameEvents());
        blockEdits.setDebugEvents(debug.gameEvents());
        blockEdits.setRedstoneNotifier(this::redstoneBlockChanged);
        blockEdits.setChangeListener(this::blockChanged);
        players.blockViewers().setListener((world, position, _, _) -> {
            final ServerWorld viewed = manager.world(world);
            if (viewed != null) {
                TrappedChestBlock.viewersChanged(viewed, position);
            }
        });
        gameRules.addListener(this::syncGameRule);
    }

    private static NoiseTerrainService newNoiseTerrains(final RegistryModule registries, final ServerWorldManager manager,
                                                        final StructureService structures) {
        final ServerRegistry<BlockType> blocks = registries.registry(RegistryKey.BLOCK);
        final ServerRegistry<BiomeDefinition> biomes = registries.registry(RegistryKey.BIOME);
        final ServerRegistry<DimensionTypeDefinition> dimensionTypes = registries.registry(RegistryKey.DIMENSION_TYPE);
        final NoiseChunkGenerator.Environment environment = new NoiseChunkGenerator.Environment(
                WorldgenData.bundled(), new BlockLookup(blocks::isTagged),
                id -> biomes.data(TypedKey.withRegistry(RegistryKey.BIOME, id)),
                key -> structures.registry().templateIfProvided(key));
        return new NoiseTerrainService(environment, key -> {
            final TypedKey<DimensionTypeDefinition> typeKey = TypedKey.withRegistry(RegistryKey.DIMENSION_TYPE, key);
            return dimensionTypes.contains(typeKey) ? dimensionTypes.get(typeKey) : VanillaDimensionTypes.OVERWORLD;
        }, () -> manager.levelData().seed);
    }

    /// {@return the generator of the overworld when no plugin provides one: the noise settings saved with the world,
    /// the default ones for a new world, or the flat cobblestone of a world saved flat}
    private ChunkGenerator overworldGenerator() {
        final Key overworld = Dimension.OVERWORLD.id();
        if (ChunkGeneratorTypeKeys.FLAT.equals(manager.levelData().savedGeneratorType(overworld))) {
            return FlatChunkGenerator.cobblestone(VanillaDimensionTypes.OVERWORLD);
        }
        return noiseGenerator(overworld, NoiseTerrainService.OVERWORLD, NoiseTerrainService.OVERWORLD);
    }

    /// {@return the generator of a dimension made from noise}: the noise settings and biome preset saved for it when
    /// this server knows them, the given ones otherwise
    ///
    /// @param defaultSettings the noise settings of a new save
    /// @param defaultPreset   the biome preset of a new save
    private ChunkGenerator noiseGenerator(final Key dimension, final Key defaultSettings, final Key defaultPreset) {
        final LevelData saved = manager.levelData();
        Key settings = defaultSettings;
        Key preset = defaultPreset;
        final Key savedSettings = saved.savedNoiseSettings(dimension);
        final Key savedPreset = saved.savedBiomePreset(dimension);
        if (ChunkGeneratorTypeKeys.NOISE.equals(saved.savedGeneratorType(dimension)) && savedSettings != null && savedPreset != null
                && noiseTerrains.knows(savedSettings, savedPreset)) {
            settings = savedSettings;
            preset = savedPreset;
        }
        return noiseTerrains.newGenerator(settings, preset, saved.seed);
    }

    @Override
    public void registerServices(final ServiceRegistrar services) {
        services.provide(NoiseTerrains.class, noiseTerrains);
        services.provide(FluidManager.class, fluids);
        services.provide(WeatherManager.class, weather);
        services.provide(GameRules.class, gameRules); // Todo : Currently, plugins cannot implement their own system.
        services.provide(BlockEditService.class, blockEdits); // Todo : Currently, plugins cannot implement their own system.
        services.provide(BossBarRegistry.class, bossBars); // Todo : Currently, plugins cannot implement their own system.
        services.provide(StructureManager.class, structures);
        services.provide(RedstoneEngine.class, redstone);
        services.provide(FarmingEngine.class, farming);
        services.provide(PortalEngine.class, portals);
    }

    @Override
    public void start() {
        structures.load(registries.datapacks());
        final ServerWorld overworld = manager.overworld();
        // vanilla freezes debug worlds on load
        if (overworld.generator.describeForSave() instanceof ChunkGeneratorConfig.Debug) {
            tickRates.setFrozen(true);
        }
        overworld.spawnLocation();
        manager.theNether(noiseGenerator(Dimension.THE_NETHER.id(), NoiseTerrainService.NETHER, NoiseTerrainService.NETHER));
        manager.theEnd(noiseGenerator(Dimension.THE_END.id(), NoiseTerrainService.END, EndBiomes.PRESET));
        weather.start();
        dayNight.start();
        bossBars.loadFromLevelData();
        // the order of a game tick: block ticks, then fluid ticks
        regionizer.registerTickHandler(ticks);
        // then the block events: pistons start moving
        regionizer.registerTickHandler(redstone);
        // then the entities, which step on pressure plates
        regionizer.registerTickHandler(entityTicks);
        // then the block entities ticking on every game tick, such as hoppers and what pistons move
        regionizer.registerTickHandler(tickingBlockEntities);
        regionizer.registerTickHandler(TorchBurnouts.INSTANCE);
        // once every block settled for this game tick: plants grow on a world at rest
        regionizer.registerTickHandler(this::tickFarming);
    }

    @Override
    public void autoSave() throws IOException {
        if (!unloadingChunks.compareAndSet(false, true)) {
            LOGGER.debug("Skipping world auto-save, the previous chunk unload is still running");
            return;
        }
        try {
            manager.expireGenerationCaches(System.nanoTime() - generationCacheNanos);
            manager.saveDirty();
            manager.unloadUnusedChunks().whenComplete((count, failure) -> {
                if (failure != null) {
                    LOGGER.error("An error occurred while unloading chunks during the automatic save:", failure);
                } else if (count != null && count > 0) {
                    LOGGER.debug("{} unloaded chunks", count);
                }
                unloadingChunks.set(false);
            });
        } catch (final IOException | RuntimeException e) {
            unloadingChunks.set(false);
            throw e;
        }
    }

    @Override
    public void stop() {
        Quietly.run("bossbars", bossBars::close);
        Quietly.run("day/night cycle", dayNight::close);
        Quietly.run("light engine", light::shutdown);
        Quietly.run("light broadcast", lightBroadcaster::shutdown);
        Quietly.run("structures", structures::shutdown);
    }

    @Override
    public void close() {
        Quietly.run("weather", weather::close);
        Quietly.run("worlds", manager::close);
    }

    @Override
    public Collection<ServerWorld> all() {
        return manager.worlds();
    }

    @Override
    public World create(final WorldSpec spec) {
        return manager.createWorld(spec.key(), spec.seed(), spec.generator().orElse(null), false);
    }

    /// Creates a world without sending the players back to the configuration phase.
    public World createWorldSilent(final WorldSpec spec) {
        return manager.createWorld(spec.key(), spec.seed(), spec.generator().orElse(null), true);
    }

    @Override
    public CompletableFuture<Boolean> unload(final Key key, final boolean save) {
        return manager.unloadWorld(key, save);
    }

    @Override
    public Optional<Key> defaultWorld() {
        return manager.defaultWorldKey();
    }

    @Override
    public ServerWorldBorder createWorldBorder() {
        return ServerWorldBorder.detached(this::detachedBorderClock);
    }

    /// {@return the game time the borders made for players change their size with}: the one of the
    /// overworld, of the default world while there is no overworld
    private long detachedBorderClock() {
        ServerWorld clock = manager.dimension(Dimension.OVERWORLD);
        if (clock == null) {
            clock = manager.defaultWorld().orElse(null);
        }
        return clock == null ? 0L : clock.dayNightCycle().worldAge();
    }

    @Override
    public void defaultWorld(final @Nullable Key key) {
        manager.setDefaultWorld(key);
    }

    private void syncGameRule(final @Nullable ServerWorld world, final GameRuleDefinition rule) {
        final TypedKey<GameRule> key = rule.key();
        if (key.equals(GameRuleKeys.ADVANCE_TIME)) {
            if (world == null) {
                dayNight.resyncAll();
            } else {
                dayNight.resync(world);
            }
        } else if (key.equals(GameRuleKeys.REDUCED_DEBUG_INFO) || key.equals(GameRuleKeys.IMMEDIATE_RESPAWN)) {
            for (final ServerPlayer player : online.players()) {
                if (!player.connection().isInPlayState()
                        || !(player.world() instanceof final ServerWorld playerWorld)
                        || (world != null && !playerWorld.equals(world))) {
                    continue;
                }
                gameRules.syncTo(playerWorld, player.entityId(), player.connection()::send);
            }
        }
        LOGGER.debug("Game rule {} changed in {}", key, world == null ? "every world" : world.key());
    }

    public ServerWorldManager manager() {
        return manager;
    }

    @Override
    public StructureService structures() {
        return structures;
    }

    public WeatherEngine weather() {
        return weather;
    }

    public FluidEngine fluids() {
        return fluids;
    }

    /// {@return the ticks scheduled in every world}
    public ScheduledTickEngine ticks() {
        return ticks;
    }

    @Override
    public FidorialGameRules gameRules() {
        return gameRules;
    }

    public ServerTickRates tickRates() {
        return tickRates;
    }

    public DayNightThread dayNight() {
        return dayNight;
    }

    public BossBarRegistry bossBars() {
        return services.find(BossBarRegistry.class).orElse(bossBars);
    }

    public ChunkNetworkSerializer chunkSerializer() {
        return chunkSerializer;
    }

    public LightUpdateDispatcher light() {
        return light;
    }

    public BlockEditService blockEdits() {
        return blockEdits;
    }

    /// {@return the block entities ticked on every game tick, such as hoppers}
    public TickingBlockEntities tickingBlockEntities() {
        return tickingBlockEntities;
    }

    /// {@return the redstone engine in effect: the one a plugin provides, the server's otherwise}
    public RedstoneEngine redstone() {
        return services.find(RedstoneEngine.class).orElse(redstone);
    }

    /// {@return the farming engine in effect: the one a plugin provides, the server's otherwise}
    public FarmingEngine farming() {
        return services.find(FarmingEngine.class).orElse(farming);
    }

    /// {@return the farming engine of the server, whether or not a plugin provides another one}
    public FidorialFarmingEngine builtinFarming() {
        return farming;
    }

    /// {@return the portal engine in effect: the one a plugin provides, the server's otherwise}
    public PortalEngine portals() {
        return services.find(PortalEngine.class).orElse(portals);
    }

    /// {@return the portal engine of the server, whether or not a plugin provides another one}
    public FidorialPortalEngine builtInPortals() {
        return portals;
    }

    private void tickFarming(final Key world, final int sectionX, final int sectionZ, final long currentTick) {
        if (!ThreadedRegionRegionizer.isGameTick()) {
            return; // frozen: plants wait
        }
        final FarmingEngine engine = farming();
        if (engine != farming) {
            farming.releaseRegion(world, sectionX, sectionZ);
        }
        engine.tick(world, sectionX, sectionZ, currentTick);
    }

    /// Forgets what the engines of the server keep of a world it unloaded.
    private void forget(final Key world) {
        redstone.forget(world);
        TorchBurnouts.INSTANCE.forget(world);
        farming.forget(world);
    }

    /// Runs a due block tick: the tick of the redstone behaviour of the block, in the redstone of
    /// the engine in effect, then that of its farming behaviour, if it has either.
    ///
    /// @return `false` if the block has to wait for a chunk nearby, the tick with it
    private boolean runBlockTick(final ServerWorld world, final BlockPosition pos, final TypedKey<BlockType> block) {
        final RedstoneWorld redstoneWorld = redstone().world(world);
        final BlockData state = redstoneWorld.blockAt(pos);
        if (state == null || !state.key().equals(block)) {
            return true; // unloaded, or replaced since: the tick is dropped
        }
        final RedstoneBehaviour behaviour = registries.redstone().behaviourOrNull(block);
        if (behaviour != null) {
            if (redstoneWorld.waitsForSurroundings(pos)) {
                return false;
            }
            behaviour.tick(redstoneWorld, pos, state);
        }
        final FarmingBehaviour plant = registries.farming().behaviourOrNull(block);
        if (plant != null) {
            final FarmingWorld farmingWorld = farming().world(world);
            final BlockData still = farmingWorld.blockAt(pos);
            if (still != null && still.key().equals(block)) {
                plant.tick(farmingWorld, pos, still);
            }
        }
        return true;
    }

    /// Tells the engines in effect that a block changed, once redstone followed up on it: the plants
    /// around stand or fall, then the portals around open or close.
    private void blockChanged(final ServerWorld world, final BlockPosition pos, final BlockState previous,
                              final BlockState current) {
        farming().world(world).blockChanged(pos, previous.data(), current.data());
        portals().blockChanged(world, pos, previous.data(), current.data());
    }

    private void redstoneBlockChanged(final ServerWorld world, final BlockPosition pos, final BlockState previous,
                                      final BlockState current) {
        redstone().world(world).blockChanged(pos, previous.data(), current.data());
    }
}
