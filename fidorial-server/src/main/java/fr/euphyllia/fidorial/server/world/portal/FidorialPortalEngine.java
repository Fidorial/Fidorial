package fr.euphyllia.fidorial.server.world.portal;

import com.google.common.base.Preconditions;
import fr.euphyllia.fidorial.server.FidorialServer;
import fr.euphyllia.fidorial.server.entity.AbstractEntity;
import fr.euphyllia.fidorial.server.entity.ai.BlockView;
import fr.euphyllia.fidorial.server.entity.player.ServerPlayer;
import fr.euphyllia.fidorial.server.network.protocol.packet.clientbound.play.ClientboundGameEventPacket;
import fr.euphyllia.fidorial.server.network.protocol.packet.clientbound.play.ClientboundLevelEventPacket;
import fr.euphyllia.fidorial.server.network.protocol.packet.clientbound.play.ClientboundSoundPacket;
import fr.euphyllia.fidorial.server.network.protocol.packet.util.PositionData;
import fr.euphyllia.fidorial.server.schedulers.ThreadedRegionRegionizer;
import fr.euphyllia.fidorial.server.world.BlockEditService;
import fr.euphyllia.fidorial.server.world.ServerWorld;
import fr.euphyllia.fidorial.server.world.block.CollisionShape;
import fr.euphyllia.fidorial.server.world.chunk.BlockState;
import fr.euphyllia.fidorial.server.world.chunk.ChunkColumn;
import fr.euphyllia.fidorial.server.world.chunk.ChunkSection;
import fr.euphyllia.fidorial.server.world.farming.Harvests;
import fr.fidorial.entity.Entity;
import fr.fidorial.entity.TeleportCause;
import fr.fidorial.entity.player.Player;
import fr.fidorial.event.portal.EntityPortalReadyEvent;
import fr.fidorial.item.ItemStack;
import fr.fidorial.math.BlockPosition;
import fr.fidorial.math.Location;
import fr.fidorial.math.Position;
import fr.fidorial.registry.TypedKey;
import fr.fidorial.registry.data.GameEvent;
import fr.fidorial.registry.keys.GameEventKeys;
import fr.fidorial.sound.SoundEventDefinition;
import fr.fidorial.world.BlockFace;
import fr.fidorial.world.ChunkPos;
import fr.fidorial.world.World;
import fr.fidorial.world.block.BlockData;
import fr.fidorial.world.portal.PortalEngine;
import fr.fidorial.world.portal.PortalExit;
import fr.fidorial.world.portal.PortalFrame;
import fr.fidorial.world.portal.PortalType;
import net.kyori.adventure.sound.Sound;
import net.kyori.adventure.text.logger.slf4j.ComponentLogger;
import org.jspecify.annotations.Nullable;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Optional;
import java.util.Set;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.Executor;
import java.util.function.Supplier;

/**
 * The built-in {@link PortalEngine}: what every portal shares, whatever its {@link PortalType}, the
 * types in effect being those of the {@link FidorialPortalRegistry}.
 *
 * <p>An entity going through a portal never blocks a region. Once it waited long enough, the type of
 * the portal works out its exit: the chunks it needs are loaded without blocking, what it builds is
 * built on the thread of the region owning it, and the entity is then handed over, on its own thread,
 * through {@link Entity#teleport(Location)}.</p>
 */
public final class FidorialPortalEngine implements PortalEngine {

    private static final ComponentLogger LOGGER = ComponentLogger.logger(FidorialPortalEngine.class);

    /**
     * How fast the time an entity spent in a portal counts down once it stepped out, per game tick.
     */
    private static final int PORTAL_TIME_DECAY = 4;

    /**
     * How many game ticks the building of an exit waits at most for the chunks around it to fall into
     * the region of the thread building it.
     */
    private static final int MAX_BUILD_ATTEMPTS = 40;

    /**
     * How much the box of an entity is shrunk before looking at the blocks it stands in: an entity
     * touching the side of a block does not stand in it.
     */
    private static final double INSIDE_MARGIN = 1.0E-5;

    /**
     * How far from one of its portal blocks the others of a portal are looked for, for a type that
     * tells nothing of its shape.
     */
    private static final int JOIN_LIMIT = 64;

    /**
     * Set while the portal blocks of a portal closing are being removed: their removal does not look
     * at the portal again.
     */
    private static final ThreadLocal<boolean[]> BREAKING = ThreadLocal.withInitial(() -> new boolean[1]);

    private final ThreadedRegionRegionizer regionizer;
    private final BlockEditService blockEdits;
    private final Executor io;
    private final FidorialPortalRegistry registry;

    /**
     * @param regionizer the regions owning the blocks and the entities
     * @param blockEdits writes the blocks of the portals
     * @param io         runs what reads the recorded portals from the disk
     * @param registry   the types in effect
     */
    public FidorialPortalEngine(final ThreadedRegionRegionizer regionizer, final BlockEditService blockEdits, final Executor io,
                                final FidorialPortalRegistry registry) {
        this.regionizer = regionizer;
        this.blockEdits = blockEdits;
        this.io = io;
        this.registry = registry;
    }

    /**
     * {@return the engine of the server, whether or not a plugin provides another one}, {@code null}
     * before the server runs
     */
    static @Nullable FidorialPortalEngine builtIn() {
        return FidorialServer.isInitialized() ? FidorialServer.getInstance().worlds().builtInPortals() : null;
    }

    /**
     * {@return the engine in effect: the one a plugin provides, the server's otherwise}
     */
    static PortalEngine inEffect() {
        return FidorialServer.getInstance().worlds().portals();
    }

    @Override
    public Optional<PortalFrame> findFrame(final World world, final BlockPosition position) {
        for (final PortalType type : registry.types()) {
            final Optional<PortalFrame> frame = type.findFrame(world, position);
            if (frame.isPresent()) {
                return frame;
            }
        }
        return Optional.empty();
    }

    @Override
    public Optional<PortalFrame> portalAt(final World world, final BlockPosition position) {
        final BlockState state = blockAt(serverWorld(world), position);
        final PortalType type = state == null ? null : registry.typeOf(state);
        if (type == null) {
            return Optional.empty();
        }
        return type.findFrame(world, position).filter(frame -> frame.isOpen() && frame.contains(position));
    }

    @Override
    public boolean open(final PortalFrame frame, final @Nullable Entity opener) {
        Preconditions.checkArgument(frame != null, "The frame passed to PortalEngine.open() must not be null");
        final ServerWorld world = serverWorld(frame.world());
        final PortalType type = frame.type();
        final PortalFrame current = again(type, world, frame);
        if (current == null || !current.isComplete() || current.isOpen()) {
            return false;
        }
        final List<BlockPosition> blocks = current.interior();
        for (final BlockPosition block : blocks) {
            if (!owns(world, block)) {
                return false;
            }
        }
        if (!PortalEvents.open(current, blocks, opener)) {
            return false;
        }
        for (final BlockPosition block : blocks) {
            final BlockState state = blockAt(world, block);
            final BlockData portal = type.portalBlock(current, block);
            if (state == null || state.data().equals(portal)) {
                continue;
            }
            // a block giving way quietly updates nothing; one broken tells the blocks around
            final boolean quietly = type instanceof final BuiltPortalType data ? data.shape().replacesQuietly(state) : state.isAir();
            if (quietly) {
                blockEdits.set(world, block, BlockState.of(portal), false);
            } else {
                breakAndReplace(world, block, state, BlockState.of(portal));
            }
        }
        type.opened(current, opener);
        return true;
    }

    /**
     * {@return a frame as the blocks make it now}, {@code null} when they no longer make it
     */
    private static @Nullable PortalFrame again(final PortalType type, final ServerWorld world, final PortalFrame frame) {
        if (type instanceof final BuiltPortalType data) {
            return data.shape().again(data, world, frame);
        }
        final List<BlockPosition> anchors = frame.interior().isEmpty() ? frame.frame() : frame.interior();
        if (anchors.isEmpty()) {
            return null;
        }
        return type.findFrame(world, anchors.getFirst())
                .filter(found -> found.interior().equals(frame.interior()))
                .orElse(null);
    }

    @Override
    public boolean close(final World world, final BlockPosition position, final @Nullable BlockPosition cause) {
        Preconditions.checkArgument(position != null, "The position passed to PortalEngine.close() must not be null");
        final ServerWorld serverWorld = serverWorld(world);
        final BlockState state = blockAt(serverWorld, position);
        final PortalType type = state == null ? null : registry.typeOf(state);
        if (type == null || !owns(serverWorld, position)) {
            return false;
        }
        final List<BlockPosition> blocks = joinedPortalBlocks(serverWorld, position, state, type);
        if (!PortalEvents.close(serverWorld, type, blocks, cause)) {
            return false;
        }
        final boolean[] breaking = BREAKING.get();
        final boolean nested = breaking[0];
        breaking[0] = true;
        try {
            for (final BlockPosition block : blocks) {
                if (!owns(serverWorld, block)) {
                    // in another region, unlikely as a portal is small: that region looks at it again
                    handOver(serverWorld, block, () -> {
                        if (portalAt(serverWorld, block).isEmpty()) {
                            close(serverWorld, block, cause);
                        }
                    });
                    continue;
                }
                final BlockState current = blockAt(serverWorld, block);
                if (current == null || !type.isPortalBlock(current.data())
                        || !blockEdits.set(serverWorld, block, BlockState.of(type.closedBlock(current.data())), true)) {
                    continue;
                }
                serverWorld.sendToChunkViewers(block.chunkX(), block.chunkZ(),
                        new ClientboundLevelEventPacket(ClientboundLevelEventPacket.BLOCK_BREAK, block, current.data().networkId(), false));
                gameEvent(serverWorld, GameEventKeys.BLOCK_DESTROY, block);
            }
        } finally {
            breaking[0] = nested;
        }
        return true;
    }

    /**
     * {@return the portal blocks of one portal joined to a block}, no farther from it than its shape
     * reaches
     */
    private static List<BlockPosition> joinedPortalBlocks(final ServerWorld world, final BlockPosition start, final BlockState state,
                                                          final PortalType type) {
        final List<BlockFace> sides;
        final int reach;
        if (type instanceof final BuiltPortalType data) {
            sides = data.shape().joinSides(state);
            reach = data.shape().reach();
        } else {
            sides = List.of(BlockFace.values());
            reach = JOIN_LIMIT;
        }
        final List<BlockPosition> found = new ArrayList<>();
        final Set<BlockPosition> seen = new HashSet<>();
        final ArrayDeque<BlockPosition> queue = new ArrayDeque<>();
        queue.add(start);
        seen.add(start);
        while (!queue.isEmpty()) {
            final BlockPosition block = queue.poll();
            final BlockState current = blockAt(world, block);
            if (current == null || !(type instanceof BuiltPortalType ? current.equals(state) : type.isPortalBlock(current.data()))) {
                continue;
            }
            found.add(block);
            for (final BlockFace side : sides) {
                final BlockPosition next = block.relative(side);
                if (Math.abs(next.blockX() - start.blockX()) <= reach && Math.abs(next.blockY() - start.blockY()) <= reach
                        && Math.abs(next.blockZ() - start.blockZ()) <= reach && seen.add(next)) {
                    queue.add(next);
                }
            }
        }
        return found;
    }

    @Override
    public void blockChanged(final World world, final BlockPosition position, final BlockData previous, final BlockData current) {
        if (previous.equals(current) || BREAKING.get()[0]) {
            return;
        }
        for (final PortalType type : registry.types()) {
            type.blockChanged(world, position, previous, current);
        }
    }

    @Override
    public boolean useItem(final Player player, final int slot, final BlockPosition position, final BlockFace face) {
        if (player.inventory().get(slot).isEmpty()) {
            return false;
        }
        for (final PortalType type : registry.types()) {
            if (type.useItem(player, slot, position, face)) {
                return true;
            }
        }
        return false;
    }

    @Override
    public boolean rollCredits(final Player player, final BlockPosition portal) {
        Preconditions.checkArgument(portal != null, "The portal passed to PortalEngine.rollCredits() must not be null");
        if (!(player instanceof final ServerPlayer watching) || !(watching.world() instanceof final ServerWorld world)
                || watching.isWatchingCredits() || !watching.canUsePortal() || isTravelling(watching)) {
            return false;
        }
        final BlockState state = blockAt(world, portal);
        final PortalType type = state == null ? null : registry.typeOf(state);
        if (type == null || !PortalEvents.credits(world, type, watching, portal)) {
            return false;
        }
        watching.setSeenCredits(true);
        final PortalProgress progress = new PortalProgress(portal, type);
        progress.credits = true;
        watching.setPortalProgress(progress);
        watching.setWatchingCredits(true);
        watching.connection().send(new ClientboundGameEventPacket(ClientboundGameEventPacket.WIN_GAME, 0.0f));
        return true;
    }

    @Override
    public CompletableFuture<Boolean> closeCredits(final Player player) {
        if (!(player instanceof final ServerPlayer watching)) {
            return CompletableFuture.completedFuture(false);
        }
        final CompletableFuture<Boolean> result = new CompletableFuture<>();
        if (!watching.runOrExecute(() -> {
            final PortalProgress progress = watching.portalProgress();
            if (!watching.isWatchingCredits() || progress == null || !progress.credits) {
                result.complete(false);
                return;
            }
            watching.setWatchingCredits(false);
            progress.credits = false;
            if (!watching.canUsePortal()) {
                watching.setPortalProgress(null);
                result.complete(false);
                return;
            }
            watching.setPortalCooldown(cooldownOf(progress.type, watching));
            depart(watching, progress.entry, progress.type)
                    .whenComplete((travelled, failure) -> result.complete(failure == null && travelled));
        })) {
            result.complete(false);
        }
        return result;
    }

    @Override
    public CompletableFuture<Boolean> travel(final Entity entity, final BlockPosition position) {
        Preconditions.checkArgument(position != null, "The portal block passed to PortalEngine.travel() must not be null");
        if (!(entity instanceof final AbstractEntity traveller)) {
            return CompletableFuture.completedFuture(false);
        }
        final CompletableFuture<Boolean> result = new CompletableFuture<>();
        if (!traveller.runOrExecute(() -> {
            final BlockState state = traveller.world() instanceof final ServerWorld world ? blockAt(world, position) : null;
            final PortalType type = state == null ? null : registry.typeOf(state);
            if (type == null || !traveller.canUsePortal() || isTravelling(traveller)) {
                result.complete(false);
                return;
            }
            traveller.setPortalCooldown(cooldownOf(type, traveller));
            depart(traveller, position, type).whenComplete((travelled, failure) -> result.complete(failure == null && travelled));
        })) {
            result.complete(false);
        }
        return result;
    }

    @Override
    public void entityInside(final Entity entity, final BlockPosition position) {
        if (!(entity instanceof final AbstractEntity inside) || !(inside.world() instanceof final ServerWorld world)) {
            return;
        }
        final BlockState state = blockAt(world, position);
        final PortalType type = state == null ? null : registry.typeOf(state);
        if (type != null) {
            entityInside(inside, position, type);
        }
    }

    private void entityInside(final AbstractEntity inside, final BlockPosition position, final PortalType type) {
        if (!inside.canUsePortal()) {
            return;
        }
        // the credits roll first, whatever the cooldown
        if (inside instanceof final ServerPlayer player && !player.hasSeenCredits() && type.rollsCredits(player, player.world())
                && rollCredits(player, position)) {
            return;
        }
        if (inside.isOnPortalCooldown()) {
            // standing in a portal while waiting starts the wait over
            inside.setPortalCooldown(cooldownOf(type, inside));
            return;
        }
        PortalProgress progress = inside.portalProgress();
        if (progress != null && (progress.travelling || progress.credits || progress.insideThisTick)) {
            return;
        }
        if (progress != null && !progress.type.key().equals(type.key())) {
            // a portal of another type: the wait starts over
            if (progress.inside) {
                PortalEvents.leave(inside.world(), progress.type, inside, progress.entry, progress.portalTime);
            }
            inside.setPortalProgress(null);
            progress = null;
        }
        if ((progress == null || !progress.inside) && !PortalEvents.enter(inside.world(), type, inside, position)) {
            return;
        }
        if (progress == null) {
            progress = new PortalProgress(position, type);
            inside.setPortalProgress(progress);
        }
        progress.entry = position;
        progress.type = type;
        progress.insideThisTick = true;
        progress.inside = true;
    }

    @Override
    public void tick(final Entity entity) {
        if (!(entity instanceof final AbstractEntity ticking) || ticking.isRemoved()) {
            return;
        }
        final PortalProgress progress = ticking.portalProgress();
        final boolean away = progress != null && (progress.travelling || progress.credits);
        // the wait does not count down while the entity is on its way
        if (!away && ticking.portalCooldown() > 0) {
            ticking.setPortalCooldown(ticking.portalCooldown() - 1);
        }
        if (progress != null && !away) {
            tickProgress(ticking, progress);
        }
        if (ticking.canUsePortal() && !ticking.isRemoved()) {
            final Inside inside = portalBlockInside(ticking);
            if (inside != null) {
                entityInside(ticking, inside.position(), inside.type());
            }
        }
    }

    /**
     * Counts the time an entity spent in a portal, and sends it through once it waited long enough.
     */
    private void tickProgress(final AbstractEntity entity, final PortalProgress progress) {
        if (progress.insideThisTick) {
            progress.insideThisTick = false;
            if (entity.canUsePortal() && progress.portalTime++ >= progress.type.transitionTime(entity)) {
                entity.setPortalCooldown(cooldownOf(progress.type, entity));
                depart(entity, progress.entry, progress.type);
            }
            return;
        }
        if (progress.inside) {
            progress.inside = false;
            PortalEvents.leave(entity.world(), progress.type, entity, progress.entry, progress.portalTime);
        }
        progress.portalTime = Math.max(progress.portalTime - PORTAL_TIME_DECAY, 0);
        if (progress.portalTime <= 0) {
            entity.setPortalProgress(null);
        }
    }

    /**
     * A portal block an entity stands in.
     *
     * @param position where it is
     * @param type     the type it is a portal block of
     */
    private record Inside(BlockPosition position, PortalType type) {
    }

    /**
     * {@return the first portal block the box of an entity stands in}, {@code null} when it stands in
     * none: the part of the block its type tells. The palettes of the sections it stands in are
     * checked first, so that an entity far from any portal costs a few lookups
     */
    private @Nullable Inside portalBlockInside(final AbstractEntity entity) {
        if (!(entity.world() instanceof final ServerWorld world)) {
            return null;
        }
        final FidorialPortalRegistry.Snapshot types = registry.snapshot();
        if (types.types().isEmpty()) {
            return null;
        }
        final Location at = entity.location();
        final double half = entity.hitboxWidth() / 2.0;
        final double minX = at.x() - half + INSIDE_MARGIN;
        final double maxX = at.x() + half - INSIDE_MARGIN;
        final double minY = at.y() + INSIDE_MARGIN;
        final double maxY = at.y() + entity.hitboxHeight() - INSIDE_MARGIN;
        final double minZ = at.z() - half + INSIDE_MARGIN;
        final double maxZ = at.z() + half - INSIDE_MARGIN;
        final int fromX = floor(minX);
        final int toX = floor(maxX);
        final int fromY = Math.max(floor(minY), world.minY());
        final int toY = Math.min(floor(maxY), world.minY() + world.height() - 1);
        final int fromZ = floor(minZ);
        final int toZ = floor(maxZ);
        if (fromY > toY || !mayHoldPortal(world, types, fromX, fromY, fromZ, toX, toY, toZ)) {
            return null;
        }
        for (int x = fromX; x <= toX; x++) {
            for (int y = fromY; y <= toY; y++) {
                for (int z = fromZ; z <= toZ; z++) {
                    final BlockState state = BlockView.blockAt(world, x, y, z);
                    if (state == null) {
                        continue;
                    }
                    final PortalType type = types.typeOf(state);
                    if (type != null && type.touches(state.data(), minX - x, minY - y, minZ - z, maxX - x, maxY - y, maxZ - z)) {
                        return new Inside(Position.block(x, y, z), type);
                    }
                }
            }
        }
        return null;
    }

    private static boolean mayHoldPortal(final ServerWorld world, final FidorialPortalRegistry.Snapshot types, final int fromX,
                                         final int fromY, final int fromZ, final int toX, final int toY, final int toZ) {
        for (int chunkX = fromX >> 4; chunkX <= toX >> 4; chunkX++) {
            for (int chunkZ = fromZ >> 4; chunkZ <= toZ >> 4; chunkZ++) {
                final ChunkColumn column = world.loadedColumn(chunkX, chunkZ);
                if (column == null) {
                    continue;
                }
                final ChunkSection[] sections = column.sections();
                for (int sectionY = fromY >> 4; sectionY <= toY >> 4; sectionY++) {
                    final int index = sectionY - column.minSectionY();
                    if (index >= 0 && index < sections.length && sections[index] != null
                            && sections[index].mayContain(types.anyPortal(), 0)) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    /**
     * Sends an entity through a portal: its type works out its exit, then it is handed over to it.
     * Called on the thread owning the entity, its cooldown already set.
     *
     * @return a future completed with {@code true} once the entity came out on the other side
     */
    private CompletableFuture<Boolean> depart(final AbstractEntity entity, final BlockPosition entry, final PortalType type) {
        final PortalProgress existing = entity.portalProgress();
        final PortalProgress progress = existing != null ? existing : new PortalProgress(entry, type);
        progress.entry = entry;
        progress.type = type;
        progress.travelling = true;
        progress.inside = false;
        progress.insideThisTick = false;
        progress.credits = false;
        progress.portalTime = 0;
        entity.setPortalProgress(progress);

        CompletableFuture<Boolean> travel;
        try {
            travel = plan(entity, entry, type);
        } catch (final RuntimeException exception) {
            travel = CompletableFuture.failedFuture(exception);
        }
        return travel.handle((travelled, failure) -> {
            if (failure != null) {
                LOGGER.error("{} could not go through the portal at {} in {}", entity, entry, entity.world().key(), failure);
            }
            // done with it, on the thread owning it, wherever it ended up
            entity.runOrExecute(() -> {
                if (entity.portalProgress() == progress) {
                    entity.setPortalProgress(null);
                }
            });
            return failure == null && Boolean.TRUE.equals(travelled);
        });
    }

    /**
     * Works out where an entity goes, on the thread owning it, once the listeners saw it, then asks
     * the type for its exit.
     */
    private CompletableFuture<Boolean> plan(final AbstractEntity entity, final BlockPosition entry, final PortalType type) {
        if (!(entity.world() instanceof final ServerWorld from)) {
            return CompletableFuture.completedFuture(false);
        }
        final World linked = type.destination(entity, from).orElse(null);
        if (linked == null) {
            return CompletableFuture.completedFuture(false);
        }
        World destination = linked;
        boolean createExit = true;
        final EntityPortalReadyEvent ready = PortalEvents.ready(from, type, entity, entry, linked, true);
        if (ready != null) {
            if (ready.isCancelled()) {
                return CompletableFuture.completedFuture(false);
            }
            destination = ready.destination();
            createExit = ready.canCreateExit();
        }
        if (!(destination instanceof final ServerWorld to)) {
            return CompletableFuture.completedFuture(false);
        }
        return type.exit(entity, from, entry, to, createExit)
                .thenCompose(exit -> exit.isEmpty()
                        ? CompletableFuture.completedFuture(false)
                        : arriveAt(entity, from, entry, type, exit.get()));
    }

    /**
     * Sends an entity to the point it comes out at, from its own thread, once the listeners saw it.
     */
    private CompletableFuture<Boolean> arriveAt(final AbstractEntity entity, final ServerWorld from, final BlockPosition entry,
                                                final PortalType type, final PortalExit exit) {
        final CompletableFuture<Boolean> result = new CompletableFuture<>();
        final boolean scheduled = entity.execute(() -> {
            if (!entity.canUsePortal() || entity.world() != from) {
                result.complete(false);
                return;
            }
            final Location origin = entity.location();
            final Location destination = PortalEvents.teleport(from, type, entity, entry, origin, exit.arrival(origin), exit.portal());
            if (destination == null) {
                result.complete(false);
                return;
            }
            entity.teleport(destination, TeleportCause.PORTAL).whenComplete((teleported, failure) -> {
                if (failure != null || !Boolean.TRUE.equals(teleported)) {
                    result.complete(false);
                    return;
                }
                // on the thread owning the entity where it came out: it is done travelling before
                // anyone hears of its arrival, so that a portal may take it again from then on
                final boolean arriving = entity.runOrExecute(() -> {
                    try {
                        final PortalProgress progress = entity.portalProgress();
                        if (progress != null && progress.travelling) {
                            entity.setPortalProgress(null);
                        }
                        type.arrived(entity, origin, destination);
                        PortalEvents.exit(from, type, entity, entry, origin, destination, exit.portal());
                    } finally {
                        result.complete(true);
                    }
                });
                if (!arriving) {
                    result.complete(true);
                }
            });
        }, () -> result.complete(false));
        if (!scheduled) {
            result.complete(false);
        }
        return result;
    }

    /**
     * {@return what reads the recorded portals from the disk}
     */
    Executor io() {
        return io;
    }

    /**
     * Writes a block.
     *
     * @param update whether the blocks around are told
     * @return {@code true} if the block changed
     */
    boolean setBlock(final ServerWorld world, final BlockPosition position, final BlockData block, final boolean update) {
        return blockEdits.set(world, position, BlockState.of(block), update);
    }

    /**
     * Keeps the region around a chunk ticking for a while.
     *
     * @param ticks how many game ticks
     */
    void holdTicket(final World world, final ChunkPos chunk, final long ticks) {
        regionizer.addTicket(world.key(), chunk);
        if (!regionizer.executeDelayed(world.key(), chunk, () -> regionizer.removeTicket(world.key(), chunk), ticks)) {
            regionizer.removeTicket(world.key(), chunk);
        }
    }

    /**
     * Builds a platform once the chunks around it are loaded, on the thread of their region: the
     * blocks in its way break with their drops, once the listeners let it.
     *
     * @return a future completed with {@code false} when a listener stopped it
     */
    CompletableFuture<Boolean> buildPlatform(final ServerWorld world, final PortalType type, final Platform platform,
                                             final @Nullable Entity entity) {
        return buildAround(world, platform.center(), platform.reach(), () -> buildPlatformNow(world, type, platform, entity), false);
    }

    private boolean buildPlatformNow(final ServerWorld world, final PortalType type, final Platform platform, final @Nullable Entity entity) {
        final List<Platform.Part> changes = new ArrayList<>();
        final List<BlockPosition> blocks = new ArrayList<>();
        for (final Platform.Part part : platform.parts()) {
            final BlockState current = blockAt(world, part.position());
            if (current != null && !current.data().key().equals(part.block().key())) {
                changes.add(part);
                blocks.add(part.position());
            }
        }
        if (changes.isEmpty()) {
            return true;
        }
        if (!PortalEvents.createExit(world, type, null, blocks, entity)) {
            return false;
        }
        for (final Platform.Part part : changes) {
            final BlockState current = blockAt(world, part.position());
            if (current == null) {
                continue;
            }
            if (current.isAir()) {
                blockEdits.set(world, part.position(), BlockState.of(part.block()), true);
            } else {
                breakAndReplace(world, part.position(), current, BlockState.of(part.block()));
            }
        }
        return true;
    }

    /**
     * Builds on the thread of the region of a point, once the chunks within a distance of it along X
     * and Z are loaded and held by that region.
     *
     * @param build     what builds, on that thread
     * @param otherwise what the result is completed with when it cannot run
     */
    <T> CompletableFuture<T> buildAround(final ServerWorld world, final BlockPosition around, final int reach, final Supplier<T> build,
                                         final T otherwise) {
        final List<ChunkPos> chunks = chunksAround(around, reach);
        final CompletableFuture<T> result = new CompletableFuture<>();
        loadAll(world, chunks).whenComplete((_, failure) -> {
            if (failure != null) {
                result.completeExceptionally(failure);
                return;
            }
            runWhenOwned(world, around, chunks, build, otherwise, 0, result);
        });
        return result;
    }

    /**
     * {@return the chunks within a distance of a block, along X and Z}
     */
    private static List<ChunkPos> chunksAround(final BlockPosition around, final int reach) {
        final List<ChunkPos> chunks = new ArrayList<>();
        for (int chunkX = (around.blockX() - reach) >> 4; chunkX <= (around.blockX() + reach) >> 4; chunkX++) {
            for (int chunkZ = (around.blockZ() - reach) >> 4; chunkZ <= (around.blockZ() + reach) >> 4; chunkZ++) {
                chunks.add(new ChunkPos(chunkX, chunkZ));
            }
        }
        return chunks;
    }

    private static CompletableFuture<Void> loadAll(final ServerWorld world, final List<ChunkPos> chunks) {
        final List<CompletableFuture<?>> loading = new ArrayList<>(chunks.size());
        for (final ChunkPos chunk : chunks) {
            loading.add(world.chunkAsync(chunk.x(), chunk.z()));
        }
        return CompletableFuture.allOf(loading.toArray(CompletableFuture[]::new));
    }

    /**
     * Builds on the thread of the region of a point, once that region holds every chunk around:
     * right after they were loaded, they may still belong to regions about to merge.
     */
    private <T> void runWhenOwned(final ServerWorld world, final BlockPosition around, final List<ChunkPos> chunks,
                                  final Supplier<T> build, final T otherwise, final int attempt, final CompletableFuture<T> result) {
        final Runnable run = () -> {
            try {
                for (final ChunkPos chunk : chunks) {
                    if (world.loadedColumn(chunk.x(), chunk.z()) == null || !world.scheduler().isOwnedByCurrentThread(world.key(), chunk)) {
                        if (attempt >= MAX_BUILD_ATTEMPTS) {
                            LOGGER.warn("Could not build around {} in {}: its chunks stayed in other regions", around, world.key());
                            result.complete(otherwise);
                        } else {
                            loadAll(world, chunks).whenComplete((_, _) ->
                                    runWhenOwned(world, around, chunks, build, otherwise, attempt + 1, result));
                        }
                        return;
                    }
                }
                result.complete(build.get());
            } catch (final RuntimeException exception) {
                result.completeExceptionally(exception);
            }
        };
        final boolean scheduled = attempt == 0
                ? world.scheduler().execute(world.key(), around.chunk(), run)
                : world.scheduler().executeDelayed(world.key(), around.chunk(), run, 1L);
        if (!scheduled) {
            result.complete(otherwise);
        }
    }

    /**
     * Lifts the entities standing where a block grows onto it: those in the part of its new shape the
     * old one did not cover go up to the top of that part.
     */
    void liftOnto(final ServerWorld world, final BlockPosition position, final BlockState before, final BlockState after) {
        final CollisionShape previous = shapeOf(before);
        final CollisionShape grown = shapeOf(after);
        final List<AbstractEntity> lifted = new ArrayList<>();
        final List<Double> tops = new ArrayList<>();
        world.entityManager().forEachInChunkRange(position.chunkX(), position.chunkZ(), 1, entity -> {
            if (entity.isRemoved()) {
                return;
            }
            final Location at = entity.location();
            final double half = entity.hitboxWidth() / 2.0;
            final double minX = at.x() - half - position.blockX();
            final double maxX = at.x() + half - position.blockX();
            final double minY = at.y() - position.blockY();
            final double maxY = at.y() + entity.hitboxHeight() - position.blockY();
            final double minZ = at.z() - half - position.blockZ();
            final double maxZ = at.z() + half - position.blockZ();
            double top = Double.NaN;
            for (int box = 0; box < grown.boxCount(); box++) {
                if (covered(previous, grown, box)) {
                    continue;
                }
                if (minX < grown.maxX(box) && maxX > grown.minX(box) && minY < grown.maxY(box) && maxY > grown.minY(box)
                        && minZ < grown.maxZ(box) && maxZ > grown.minZ(box)) {
                    top = Double.isNaN(top) ? grown.maxY(box) : Math.max(top, grown.maxY(box));
                }
            }
            if (!Double.isNaN(top)) {
                lifted.add(entity);
                tops.add(position.blockY() + top);
            }
        });
        for (int i = 0; i < lifted.size(); i++) {
            final AbstractEntity entity = lifted.get(i);
            final Location at = entity.location();
            entity.relocate(Location.of(world, at.x(), tops.get(i), at.z(), at.yaw(), at.pitch()));
        }
    }

    private static CollisionShape shapeOf(final BlockState state) {
        final CollisionShape shape = state.collisionShape();
        return shape == null ? CollisionShape.EMPTY : shape;
    }

    /**
     * {@return {@code true} if a box of a shape lies within one of another shape}
     */
    private static boolean covered(final CollisionShape by, final CollisionShape shape, final int box) {
        for (int other = 0; other < by.boxCount(); other++) {
            if (by.minX(other) <= shape.minX(box) && by.maxX(other) >= shape.maxX(box)
                    && by.minY(other) <= shape.minY(box) && by.maxY(other) >= shape.maxY(box)
                    && by.minZ(other) <= shape.minZ(box) && by.maxZ(other) >= shape.maxZ(box)) {
                return true;
            }
        }
        return false;
    }

    /**
     * Breaks a block and puts another in its place: what it drops is worked out while it still
     * stands, but only falls once the block was replaced, then players see it break and the game
     * event follows. A block that could not be replaced stays, and gives nothing.
     *
     * @param state       the block standing there
     * @param replacement the block taking its place
     */
    private void breakAndReplace(final ServerWorld world, final BlockPosition position, final BlockState state,
                                 final BlockState replacement) {
        final List<ItemStack> drops = Harvests.rollDrops(world, position);
        if (!blockEdits.set(world, position, replacement, true)) {
            return;
        }
        Harvests.dropAll(world, position, drops);
        world.sendToChunkViewers(position.chunkX(), position.chunkZ(),
                new ClientboundLevelEventPacket(ClientboundLevelEventPacket.BLOCK_BREAK, position, state.data().networkId(), false));
        gameEvent(world, GameEventKeys.BLOCK_DESTROY, position);
    }

    /**
     * {@return how many game ticks an entity waits before a portal takes it again}, never negative
     */
    private static int cooldownOf(final PortalType type, final Entity entity) {
        return Math.max(0, type.cooldown(entity));
    }

    /**
     * {@return {@code true} while an entity is on its way to the other side of a portal}
     */
    private static boolean isTravelling(final AbstractEntity entity) {
        final PortalProgress progress = entity.portalProgress();
        return progress != null && progress.travelling;
    }

    static @Nullable BlockState blockAt(final ServerWorld world, final BlockPosition position) {
        return BlockView.blockAt(world, position.blockX(), position.blockY(), position.blockZ());
    }

    private static ServerWorld serverWorld(final World world) {
        if (!(world instanceof final ServerWorld serverWorld)) {
            throw new IllegalArgumentException("The world " + world.key() + " is not a world of this server");
        }
        return serverWorld;
    }

    /**
     * {@return {@code true} if the calling thread owns a block}
     */
    boolean owns(final ServerWorld world, final BlockPosition position) {
        return regionizer.isOwnedByCurrentThread(world.key(), position.chunk());
    }

    /**
     * Hands a task over to the region owning a block, unless its chunk is not loaded: there is
     * nothing to look at there.
     */
    void handOver(final ServerWorld world, final BlockPosition position, final Runnable task) {
        if (world.loadedColumn(position.chunkX(), position.chunkZ()) != null) {
            regionizer.execute(world.key(), position.chunk(), task);
        }
    }

    /**
     * Runs a task on the thread of the region owning a chunk.
     *
     * @return a future completed with what the task returns, on that thread
     */
    static <T> CompletableFuture<T> onRegion(final ServerWorld world, final ChunkPos chunk, final Supplier<T> task) {
        final CompletableFuture<T> result = new CompletableFuture<>();
        final boolean scheduled = world.scheduler().execute(world.key(), chunk, () -> {
            try {
                result.complete(task.get());
            } catch (final RuntimeException exception) {
                result.completeExceptionally(exception);
            }
        });
        if (!scheduled) {
            result.completeExceptionally(new IllegalStateException("Could not run a task in the region of " + chunk + " in " + world.key()));
        }
        return result;
    }

    static void playSound(final ServerWorld world, final BlockPosition position, final TypedKey<SoundEventDefinition> sound, final float pitch,
                          final @Nullable Player except) {
        if (!FidorialServer.isInitialized()) {
            return;
        }
        final double x = position.blockX() + 0.5;
        final double y = position.blockY() + 0.5;
        final double z = position.blockZ() + 0.5;
        FidorialServer.getInstance().players().broadcastNear(world, x, y, z,
                new ClientboundSoundPacket(sound, Sound.Source.BLOCK, new PositionData.Vec3D(x, y, z), 1.0f, pitch), except);
    }

    static void gameEvent(final ServerWorld world, final TypedKey<GameEvent> event, final BlockPosition position) {
        if (FidorialServer.isInitialized()) {
            FidorialServer.getInstance().debug().gameEvents().emit(world, event, position);
        }
    }

    private static int floor(final double value) {
        return (int) Math.floor(value);
    }
}
