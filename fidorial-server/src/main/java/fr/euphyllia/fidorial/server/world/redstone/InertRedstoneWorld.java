package fr.euphyllia.fidorial.server.world.redstone;

import fr.euphyllia.fidorial.server.network.protocol.packet.clientbound.play.ClientboundLevelEventPacket;
import fr.euphyllia.fidorial.server.schedulers.ThreadedRegionRegionizer;
import fr.euphyllia.fidorial.server.util.threading.ThreadContexts;
import fr.euphyllia.fidorial.server.world.BlockEditService;
import fr.euphyllia.fidorial.server.world.BlockStateRegistry;
import fr.euphyllia.fidorial.server.world.ServerWorld;
import fr.euphyllia.fidorial.server.world.block.BlockSupport;
import fr.euphyllia.fidorial.server.world.chunk.BlockState;
import fr.euphyllia.fidorial.server.world.chunk.ChunkColumn;
import fr.euphyllia.fidorial.server.world.farming.Harvests;
import fr.euphyllia.fidorial.server.world.fluid.FluidEngine;
import fr.euphyllia.fidorial.server.world.fluid.FluidType;
import fr.fidorial.math.BlockPosition;
import fr.fidorial.registry.TypedKey;
import fr.fidorial.registry.keys.BlockTypeKeys;
import fr.fidorial.world.BlockFace;
import fr.fidorial.world.World;
import fr.fidorial.world.block.BlockData;
import fr.fidorial.world.block.BlockType;
import fr.fidorial.world.block.data.Waterlogged;
import fr.fidorial.world.redstone.RedstoneBehaviour;
import fr.fidorial.world.redstone.RedstoneWorld;
import fr.fidorial.world.redstone.SupportType;
import fr.fidorial.world.redstone.TickPriority;
import net.kyori.adventure.text.logger.slf4j.ComponentLogger;
import org.jspecify.annotations.Nullable;

import java.util.ArrayDeque;
import java.util.Map;
import java.util.Objects;
import java.util.Queue;

/**
 * A world without redstone signals, as {@link InertRedstoneEngine} gives it.
 *
 * <p>Every signal is {@code 0}. What remains is telling the six neighbours of a changed block, so that
 * fluids, chests and the like follow it. The reactions a change causes wait in a queue until the
 * one under way is done, and those of a block another region owns are handed over to it.</p>
 */
final class InertRedstoneWorld implements RedstoneWorld {

    private static final ComponentLogger LOGGER = ComponentLogger.logger(InertRedstoneWorld.class);

    /**
     * How many reactions one change may cause before the rest is dropped, so that blocks endlessly
     * answering each other never hang a region.
     */
    private static final int MAX_REACTIONS = 200_000;

    /**
     * The reactions waiting on the current thread, unset while no change is under way.
     */
    private static final ThreadLocal<@Nullable Queue<Runnable>> WAITING = new ThreadLocal<>();

    private final ServerWorld world;
    private final ThreadedRegionRegionizer regionizer;
    private final BlockStateRegistry blockStates;
    private final FidorialRedstoneRegistry registry;
    private final BlockEditService blockEdits;
    private final BlockData air;
    private final BlockData water;

    InertRedstoneWorld(
            final ServerWorld world,
            final ThreadedRegionRegionizer regionizer,
            final BlockStateRegistry blockStates,
            final FidorialRedstoneRegistry registry,
            final BlockEditService blockEdits
    ) {
        this.world = world;
        this.regionizer = regionizer;
        this.blockStates = blockStates;
        this.registry = registry;
        this.blockEdits = blockEdits;
        this.air = Objects.requireNonNull(blockStates.resolve(BlockState.withoutProperties(BlockTypeKeys.AIR)));
        this.water = Objects.requireNonNull(
                blockStates.resolve(BlockState.withProperties(BlockTypeKeys.WATER, Map.of("level", "0"))));
    }

    @Override
    public World world() {
        return world;
    }

    @Override
    public @Nullable BlockData blockAt(final BlockPosition position) {
        final int y = position.blockY();
        if (y < world.minY() || y >= world.minY() + world.height()) {
            return air;
        }
        final ChunkColumn column = world.loadedColumn(position.chunkX(), position.chunkZ());
        if (column == null) {
            return null;
        }
        return blockStates.resolve(column.getBlock(position.blockX() & 15, y, position.blockZ() & 15));
    }

    @Override
    public int signal(final BlockPosition position, final BlockFace direction) {
        return 0;
    }

    @Override
    public int directSignal(final BlockPosition position, final BlockFace direction) {
        return 0;
    }

    @Override
    public int directSignalTo(final BlockPosition position) {
        return 0;
    }

    @Override
    public int bestNeighborSignal(final BlockPosition position) {
        return 0;
    }

    @Override
    public boolean hasNeighborSignal(final BlockPosition position) {
        return false;
    }

    @Override
    public int controlInputSignal(final BlockPosition position, final BlockFace direction, final boolean diodesOnly) {
        return 0;
    }

    @Override
    public boolean hasAnalogOutput(final BlockPosition position) {
        return false;
    }

    @Override
    public int analogOutput(final BlockPosition position, final BlockFace direction) {
        return 0;
    }

    @Override
    public void analogOutputChanged(final BlockPosition position) {
        // nothing reads analog outputs
    }

    @Override
    public boolean isConductor(final BlockPosition position) {
        return BlockSupport.isConductor(blockAt(position));
    }

    @Override
    public boolean isFaceSturdy(final BlockPosition position, final BlockFace face, final SupportType support) {
        return BlockSupport.isFaceSturdy(blockAt(position), face, support);
    }

    @Override
    public boolean setBlock(final BlockPosition position, final BlockData data, final Update update) {
        ThreadContexts.checkOwnedByCurrentThread(world, position, "setBlock");
        final BlockData previous = blockAt(position);
        if (previous == null || previous.equals(data)
                || !blockEdits.set(world, position, blockStates.toBlockState(data), false)) {
            return false;
        }
        react(() -> followUp(position, previous, data, update));
        return true;
    }

    @Override
    public boolean destroyBlock(final BlockPosition position) {
        final BlockData state = blockAt(position);
        if (state == null || state.isAir()) {
            return false;
        }
        Harvests.drop(world, position);
        final boolean flooded = state instanceof final Waterlogged block && block.isWaterlogged();
        if (!setBlock(position, flooded ? water : air, Update.NEIGHBORS)) {
            return false;
        }
        world.sendToChunkViewers(position.chunkX(), position.chunkZ(),
                new ClientboundLevelEventPacket(ClientboundLevelEventPacket.BLOCK_BREAK, position, state.networkId(), false));
        return true;
    }

    @Override
    public void blockChanged(final BlockPosition position, final BlockData previous, final BlockData current) {
        if (!previous.equals(current)) {
            onOwner(position, () -> followUp(position, previous, current, Update.NEIGHBORS));
        }
    }

    @Override
    public void updateNeighbors(final BlockPosition position, final TypedKey<BlockType> source) {
        for (final BlockFace face : BlockFace.values()) {
            neighborChanged(position.relative(face), source);
        }
    }

    @Override
    public void updateNeighborsExcept(final BlockPosition position, final TypedKey<BlockType> source, final BlockFace skipped) {
        for (final BlockFace face : BlockFace.values()) {
            if (face != skipped) {
                neighborChanged(position.relative(face), source);
            }
        }
    }

    @Override
    public void neighborChanged(final BlockPosition position, final TypedKey<BlockType> source) {
        onOwner(position, () -> {
            final BlockData state = blockAt(position);
            final RedstoneBehaviour behaviour = behaviourOf(state);
            if (state == null || behaviour == null || !RedstoneEvents.update(world, position, state, source)) {
                return;
            }
            behaviour.neighborChanged(this, position, state, source);
        });
    }

    @Override
    public void neighborShapeChanged(final BlockPosition position, final BlockFace direction) {
        onOwner(position, () -> followShape(position, direction));
    }

    @Override
    public void scheduleTick(final BlockPosition position, final TypedKey<BlockType> block, final int delay, final TickPriority priority) {
        world.ticks().scheduleBlockTick(position, block, delay, priority);
    }

    @Override
    public boolean hasScheduledTick(final BlockPosition position, final TypedKey<BlockType> block) {
        return world.ticks().hasBlockTick(position, block);
    }

    @Override
    public boolean willTickThisTick(final BlockPosition position, final TypedKey<BlockType> block) {
        return world.ticks().willBlockTickThisTick(position, block);
    }

    @Override
    public void blockEvent(final BlockPosition position, final TypedKey<BlockType> block, final int type, final int data) {
        // only redstone blocks use block events
    }

    private void followUp(final BlockPosition position, final BlockData previous, final BlockData current, final Update update) {
        final RedstoneBehaviour gone = behaviourOf(previous);
        if (gone != null && update == Update.NEIGHBORS && !previous.key().equals(current.key())) {
            gone.onRemoved(this, position, previous);
        }
        final RedstoneBehaviour placed = behaviourOf(current);
        if (placed != null && current.equals(blockAt(position))) {
            placed.onPlace(this, position, current, previous);
        }
        if (update == Update.NEIGHBORS) {
            updateNeighbors(position, previous.key());
        }
        if (update != Update.QUIET) {
            for (final BlockFace face : BlockFace.values()) {
                neighborShapeChanged(position.relative(face), face.opposite());
            }
        }
    }

    private void followShape(final BlockPosition position, final BlockFace direction) {
        final BlockData state = blockAt(position);
        final BlockData neighbor = blockAt(position.relative(direction));
        if (state == null || neighbor == null) {
            return;
        }
        if (FluidEngine.holdsOwnWater(blockStates.toBlockState(state))) {
            world.ticks().scheduleFluidTick(position, FluidType.WATER.fluidKey(), FluidEngine.tickDelay(world, FluidType.WATER));
        }
        final RedstoneBehaviour behaviour = behaviourOf(state);
        if (behaviour == null) {
            return;
        }
        final BlockData updated = behaviour.updateShape(this, position, state, direction, neighbor);
        if (updated.isAir()) {
            destroyBlock(position);
        } else {
            setBlock(position, updated, Update.SHAPES);
        }
    }

    private @Nullable RedstoneBehaviour behaviourOf(final @Nullable BlockData state) {
        return state == null ? null : registry.behaviourOrNull(state.key());
    }

    /**
     * Runs a reaction on the thread owning a block, or not at all when its chunk is not loaded.
     */
    private void onOwner(final BlockPosition position, final Runnable reaction) {
        if (world.loadedColumn(position.chunkX(), position.chunkZ()) == null) {
            return;
        }
        if (regionizer.isOwnedByCurrentThread(world.key(), position.chunk())) {
            react(reaction);
        } else {
            regionizer.execute(world.key(), position.chunk(), () -> react(reaction));
        }
    }

    /**
     * Runs a reaction and all it causes, or queues it behind the one under way on this thread.
     */
    private void react(final Runnable reaction) {
        final Queue<Runnable> underWay = WAITING.get();
        if (underWay != null) {
            underWay.add(reaction);
            return;
        }
        final Queue<Runnable> waiting = new ArrayDeque<>();
        waiting.add(reaction);
        WAITING.set(waiting);
        try {
            int count = 0;
            for (Runnable next = waiting.poll(); next != null; next = waiting.poll()) {
                if (++count > MAX_REACTIONS) {
                    LOGGER.warn("Dropped the {} block reactions left in {}: one change caused too many", waiting.size() + 1, world.key());
                    return;
                }
                try {
                    next.run();
                } catch (final RuntimeException failure) {
                    LOGGER.error("A block failed to follow a change around it in {}", world.key(), failure);
                }
            }
        } finally {
            WAITING.remove();
        }
    }
}
