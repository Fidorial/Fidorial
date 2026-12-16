package fr.fidorial.world;

import fr.fidorial.entity.Entity;
import fr.fidorial.entity.ExperienceOrb;
import fr.fidorial.entity.Interaction;
import fr.fidorial.entity.ItemDisplay;
import fr.fidorial.entity.ItemEntity;
import fr.fidorial.entity.player.Player;
import fr.fidorial.gamerule.WorldGameRules;
import fr.fidorial.inventory.BarrelInventory;
import fr.fidorial.inventory.ChestInventory;
import fr.fidorial.inventory.DispenserInventory;
import fr.fidorial.inventory.HopperInventory;
import fr.fidorial.item.ItemStack;
import fr.fidorial.math.BlockPosition;
import fr.fidorial.math.Location;
import fr.fidorial.math.Position;
import fr.fidorial.registry.RegistryKey;
import fr.fidorial.registry.TypedKey;
import fr.fidorial.scheduler.RegionizedScheduler;
import fr.fidorial.world.biome.BiomeDefinition;
import fr.fidorial.world.block.BlockRegistry;
import fr.fidorial.world.block.BlockType;
import fr.fidorial.world.border.WorldBorder;
import fr.fidorial.world.dimension.DimensionTypeDefinition;
import fr.fidorial.world.tick.ScheduledTicks;
import fr.fidorial.world.time.DayNightCycle;
import fr.fidorial.world.weather.WeatherManager;
import net.kyori.adventure.audience.ForwardingAudience;
import net.kyori.adventure.key.Keyed;

import java.io.UncheckedIOException;
import java.util.Collection;
import java.util.Optional;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.CompletableFuture;

/**
 * A loaded world, identified by its {@linkplain #key() key}.
 *
 * <p>As a {@link ForwardingAudience}, a world forwards anything sent to it to the players it
 * currently holds. Block reads may be issued from any thread; block writes are queued on the
 * region thread owning the position and complete asynchronously.</p>
 *
 * @see WorldManager#all()
 * @since 0.1.0
 */
public interface World extends Keyed, ForwardingAudience {

    /**
     * {@return the lowest block Y coordinate of this world, inclusive}
     *
     * @since 0.1.0
     */
    int minY();

    /**
     * {@return the number of block layers of this world, starting at {@link #minY()}}
     *
     * @since 0.1.0
     */
    int height();

    /**
     * {@return this world's dimension type}
     *
     * @since 0.1.0
     */
    DimensionTypeDefinition dimensionType();

    /**
     * {@return the paths on disk where this world is stored}
     *
     * @since 0.1.0
     */
    WorldPaths paths();

    /**
     * {@return the clock driving the time of day of this world}
     *
     * @since 0.1.0
     */
    DayNightCycle dayNightCycle();

    /**
     * The game rules in effect in this world: the base values held by the overworld, except for the
     * rules this world overrides.
     *
     * @return the game rules of this world
     * @since 0.1.0
     */
    WorldGameRules gameRules();

    /**
     * The weather of this world. Every world has its own weather; it only changes on its own in
     * worlds whose dimension type has a skylight, while the {@code advance_weather} game rule allows it.
     *
     * @return the weather of this world
     * @since 0.1.0
     */
    WeatherManager weather();

    /**
     * The border of this world, saved with it. Players outside of it take damage and cannot place
     * or break blocks there; it is shown to every player of this world but those a plugin gave
     * {@linkplain Player#setWorldBorder(WorldBorder) a border of their own}.
     *
     * @return the border of this world
     * @since 0.1.0
     */
    WorldBorder worldBorder();

    /**
     * {@return the scheduler responsible for running tasks against positions in this world}
     *
     * @since 0.1.0
     */
    RegionizedScheduler scheduler();

    /**
     * {@return the ticks blocks and fluids scheduled in this world}, saved with their chunks
     *
     * @since 0.1.0
     */
    ScheduledTicks ticks();

    /**
     * Gets a chunk, loading or generating it when needed.
     *
     * @param chunkX the chunk X coordinate
     * @param chunkZ the chunk Z coordinate
     * @return a future completing with the chunk, or exceptionally if it could not be read
     * @since 0.1.0
     */
    CompletableFuture<Chunk> chunkAsync(int chunkX, int chunkZ);

    /**
     * Gets a chunk, loading or generating it when needed.
     *
     * @param pos the chunk position
     * @return a future completing with the chunk, or exceptionally if it could not be read
     * @since 0.1.0
     */
    default CompletableFuture<Chunk> chunkAsync(final ChunkPos pos) {
        return chunkAsync(pos.x(), pos.z());
    }

    /**
     * Gets a chunk only if it is already loaded, without triggering any load.
     *
     * @param chunkX the chunk X coordinate
     * @param chunkZ the chunk Z coordinate
     * @return the chunk, or empty if it is not loaded
     * @since 0.1.0
     */
    Optional<Chunk> chunkIfLoaded(int chunkX, int chunkZ);

    /**
     * Gets a chunk only if it is already loaded, without triggering any load.
     *
     * @param pos the chunk position
     * @return the chunk, or empty if it is not loaded
     * @since 0.1.0
     */
    default Optional<Chunk> chunkIfLoaded(final ChunkPos pos) {
        return chunkIfLoaded(pos.x(), pos.z());
    }

    /**
     * Checks whether a chunk is currently loaded.
     *
     * @param chunkX the chunk X coordinate
     * @param chunkZ the chunk Z coordinate
     * @return {@code true} if the chunk is loaded
     * @since 0.1.0
     */
    default boolean isChunkLoaded(final int chunkX, final int chunkZ) {
        return chunkIfLoaded(chunkX, chunkZ).isPresent();
    }

    /**
     * Unloads a chunk, saving it first.
     *
     * <p>The request is refused when the chunk is not loaded, is force-loaded, or is still viewed
     * by a player.</p>
     *
     * @param chunkX the chunk X coordinate
     * @param chunkZ the chunk Z coordinate
     * @return a future completing with {@code true} once the chunk is unloaded, or {@code false} if
     * the request was refused
     * @since 0.1.0
     */
    CompletableFuture<Boolean> unloadChunkAsync(int chunkX, int chunkZ);

    /**
     * Unloads a chunk, saving it first.
     *
     * @param pos the chunk position
     * @return a future completing with {@code true} once the chunk is unloaded, or {@code false} if
     * the request was refused
     * @see #unloadChunkAsync(int, int)
     * @since 0.1.0
     */
    default CompletableFuture<Boolean> unloadChunkAsync(final ChunkPos pos) {
        return unloadChunkAsync(pos.x(), pos.z());
    }

    /**
     * Generates a chunk again: its blocks, its block entities and its biomes become those the
     * generator of this world gives it, as when it was first generated. The entities in it, but
     * players, are removed, and the players who see it are sent it again.
     *
     * <p>The chunk is loaded when needed, generated off the region threads, then replaced on the
     * region thread owning it. The containers in it lose their contents without spilling them.
     * Callable from any thread.</p>
     *
     * @param pos the chunk position
     * @return a future completing once the chunk is replaced, or exceptionally if it could not be
     * read or generated
     * @since 0.1.0
     */
    CompletableFuture<Void> regenerateChunk(ChunkPos pos);

    /**
     * Whether a chunk is force-loaded.
     *
     * @param chunkX the chunk X coordinate
     * @param chunkZ the chunk Z coordinate
     * @return {@code true} if the chunk is force-loaded
     * @since 0.1.0
     */
    boolean isChunkForceLoaded(int chunkX, int chunkZ);

    /**
     * Whether a chunk is force-loaded.
     *
     * @param pos the chunk position
     * @return {@code true} if the chunk is force-loaded
     * @see #isChunkForceLoaded(int, int)
     * @since 0.1.0
     */
    default boolean isChunkForceLoaded(final ChunkPos pos) {
        return isChunkForceLoaded(pos.x(), pos.z());
    }

    /**
     * Sets the force-loaded state of a chunk. A force-loaded chunk is loaded right away and stays
     * loaded, across restarts, until it is released.
     *
     * @param chunkX the chunk X coordinate
     * @param chunkZ the chunk Z coordinate
     * @param forced {@code true} to force-load the chunk, {@code false} to release it
     * @return {@code true} if the force-loaded state changed
     * @since 0.1.0
     */
    boolean setChunkForceLoaded(int chunkX, int chunkZ, boolean forced);

    /**
     * {@return an immutable snapshot of the force-loaded chunks of this world}
     *
     * @since 0.1.0
     */
    Set<ChunkPos> forceLoadedChunks();

    /**
     * Gets the type of the block at a position.
     *
     * @param pos the block position
     * @return the block key, or empty for any kind of air
     * @since 0.1.0
     */
    Optional<TypedKey<BlockType>> blockKeyAt(BlockPosition pos);

    /**
     * Gets the block state at a position, loading the chunk when needed.
     *
     * @param pos the block position
     * @return the network identifier of the block state
     * @throws UncheckedIOException if the chunk could not be read
     * @see BlockRegistry#fromNetworkId(int)
     * @since 0.1.0
     */
    int blockStateId(BlockPosition pos);

    /**
     * Replaces the block state at a position, on the region thread owning it.
     *
     * @param position the block position
     * @param stateId  the network identifier of the new block state
     * @return a future completing with {@code true} if the block changed, {@code false} if it
     * already held that state or the write could not be scheduled
     * @since 0.1.0
     */
    CompletableFuture<Boolean> setBlockStateId(BlockPosition position, int stateId);

    /**
     * Gets the biome of the block at a position, loading its chunk when needed. Every block has a
     * biome of its own.
     *
     * @param position the position
     * @return the biome, empty above or below this world
     * @throws UncheckedIOException if the chunk could not be read
     * @since 0.1.0
     */
    Optional<TypedKey<BiomeDefinition>> biomeAt(Position position);

    /**
     * Sets the biome of the block at a position, on the region thread owning it. The players who
     * see its chunk are sent its new biomes.
     *
     * @param position the position
     * @param biome    the biome, registered in the {@linkplain RegistryKey#BIOME biome registry}
     * @return a future completing with {@code true} if the biome changed, {@code false} if the block
     * already had it or lies above or below this world, or exceptionally if its chunk could not be
     * read
     * @throws IllegalArgumentException if {@code biome} is not registered
     * @since 0.1.0
     */
    default CompletableFuture<Boolean> setBiome(final Position position, final TypedKey<BiomeDefinition> biome) {
        return fillBiome(position, position, biome).thenApply(changed -> changed > 0);
    }

    /**
     * Sets the biome of every block of the box between two corners, the box being cut to the height
     * of this world.
     *
     * <p>Each chunk is read off the region threads first, then changed on the region thread owning
     * it; the players who see a chunk are sent its new biomes. Callable from any thread.</p>
     *
     * @param from  a corner of the box
     * @param to    the opposite corner
     * @param biome the biome, registered in the {@linkplain RegistryKey#BIOME biome registry}
     * @return a future completing with the number of blocks whose biome changed, or exceptionally if
     * a chunk could not be read
     * @throws IllegalArgumentException if {@code biome} is not registered
     * @since 0.1.0
     */
    CompletableFuture<Integer> fillBiome(Position from, Position to, TypedKey<BiomeDefinition> biome);

    /**
     * Sets the biome of a whole chunk, from the bottom of this world to its top.
     *
     * @param chunk the chunk position
     * @param biome the biome, registered in the {@linkplain RegistryKey#BIOME biome registry}
     * @return a future completing with the number of blocks whose biome changed, or exceptionally if
     * the chunk could not be read
     * @throws IllegalArgumentException if {@code biome} is not registered
     * @see #fillBiome(Position, Position, TypedKey)
     * @since 0.1.0
     */
    default CompletableFuture<Integer> fillBiome(final ChunkPos chunk, final TypedKey<BiomeDefinition> biome) {
        final int x = chunk.x() << 4;
        final int z = chunk.z() << 4;
        return fillBiome(Position.block(x, minY(), z), Position.block(x + 15, minY() + height() - 1, z + 15), biome);
    }

    /**
     * Gets the chest at a position: a chest, a trapped chest or a copper chest.
     *
     * <p>The inventory reads and writes the block entity of the chest; to see the large chest it may
     * be half of, as players do, use {@link ChestInventory#doubleChest()}. Use it on the thread of
     * the region owning the position.</p>
     *
     * @param position the block position
     * @return the slots of the chest, empty when there is no chest there or its chunk is not loaded
     * @since 0.1.0
     */
    Optional<ChestInventory> chestAt(BlockPosition position);

    /**
     * Gets the barrel at a position.
     *
     * <p>The inventory reads and writes the block entity of the barrel, and shows the rows the
     * configuration of this world gives barrels. Use it on the thread of the region owning the
     * position.</p>
     *
     * @param position the block position
     * @return the slots of the barrel, empty when there is no barrel there or its chunk is not loaded
     * @since 0.1.0
     */
    Optional<BarrelInventory> barrelAt(BlockPosition position);

    /**
     * Gets the hopper at a position.
     *
     * <p>The inventory reads and writes the block entity of the hopper. Use it on the thread of the
     * region owning the position.</p>
     *
     * @param position the block position
     * @return the slots of the hopper, empty when there is no hopper there or its chunk is not loaded
     * @since 0.1.0
     */
    Optional<HopperInventory> hopperAt(BlockPosition position);

    /**
     * Gets the dispenser or the dropper at a position.
     *
     * <p>The inventory reads and writes the block entity of the block. Use it on the thread of the
     * region owning the position.</p>
     *
     * @param position the block position
     * @return the slots of the dispenser or the dropper, empty when there is none there or its chunk
     *         is not loaded
     * @since 0.1.0
     */
    Optional<DispenserInventory> dispenserAt(BlockPosition position);

    /**
     * {@return the block light level at a position, between {@code 0} and {@code 15}}
     *
     * @param position the block position
     * @since 0.1.0
     */
    int blockLight(BlockPosition position);

    /**
     * {@return the sky light level at a position, between {@code 0} and {@code 15}}
     *
     * @param position the block position
     * @since 0.1.0
     */
    int skyLight(BlockPosition position);

    /**
     * {@return the effective light level at a position, the highest of block and sky light}
     *
     * @param position the block position
     * @since 0.1.0
     */
    int lightLevel(BlockPosition position);

    /**
     * {@return the entities currently in this world, players included}
     *
     * @since 0.1.0
     */
    Collection<? extends Entity> entities();

    /**
     * Looks up an entity of this world by identity.
     *
     * @param uuid the entity identity
     * @return the entity, or empty if this world holds no entity with that identity
     * @since 0.1.0
     */
    Optional<? extends Entity> entity(UUID uuid);

    /**
     * Looks up an entity of this world by network identifier.
     *
     * @param entityId the network identifier, as returned by {@link Entity#entityId()}
     * @return the entity, or empty if this world holds no entity with that identifier
     * @since 0.1.0
     */
    Optional<? extends Entity> entity(int entityId);

    /**
     * Drops a stack of items on the ground, the way a broken block spills its contents: at
     * {@code location}, with a small random push, picked up after
     * {@value ItemEntity#DEFAULT_PICKUP_DELAY} ticks.
     *
     * <p>Callable from any thread: off the region thread owning {@code location}, the item is
     * added to the world by that thread shortly after, and the returned entity is not in
     * {@link #entities()} until then.</p>
     *
     * @param location where to drop the stack, in this world, in a loaded chunk
     * @param item     the stack, not empty
     * @return the item entity
     * @throws IllegalArgumentException if {@code item} is empty, or {@code location} is in another
     *                                  world or in a chunk that is not loaded
     * @since 0.1.0
     */
    ItemEntity dropItem(Location location, ItemStack item);

    /**
     * Drops experience on the ground, the way a killed mob leaves it: split into orbs of vanilla's
     * values, the biggest first, each thrown a little way from {@code location}. An orb of the same
     * value already lying there may take the experience instead of a new one appearing.
     *
     * <p>Callable from any thread: off the region thread owning {@code location}, the orbs are
     * added to the world by that thread shortly after.</p>
     *
     * @param location where to drop the experience, in this world, in a loaded chunk
     * @param amount   how many experience points to drop; nothing happens when it is not positive
     * @throws IllegalArgumentException if {@code location} is in another world or in a chunk that
     *                                  is not loaded
     * @see ExperienceOrb
     * @since 0.1.0
     */
    void dropExperience(Location location, int amount);

    /**
     * Puts an item on show, see {@link ItemDisplay}.
     *
     * <p>Callable from any thread: off the region thread owning {@code location}, the entity is
     * added to the world by that thread shortly after.</p>
     *
     * @param location where, in this world, in a loaded chunk; its yaw and pitch turn the model
     * @param item     the stack to show
     * @return the new entity
     * @throws IllegalArgumentException if {@code location} is in another world or in a chunk that
     *                                  is not loaded
     * @since 0.1.0
     */
    ItemDisplay spawnItemDisplay(Location location, ItemStack item);

    /**
     * Puts a clickable box in the world, see {@link Interaction}.
     *
     * <p>Callable from any thread: off the region thread owning {@code location}, the entity is
     * added to the world by that thread shortly after.</p>
     *
     * @param location the middle of the bottom of the box, in this world, in a loaded chunk
     * @param width    the width of the box, in blocks
     * @param height   the height of the box, in blocks
     * @return the new entity
     * @throws IllegalArgumentException if a size is negative, or {@code location} is in another
     *                                  world or in a chunk that is not loaded
     * @since 0.1.0
     */
    Interaction spawnInteraction(Location location, float width, float height);
}
