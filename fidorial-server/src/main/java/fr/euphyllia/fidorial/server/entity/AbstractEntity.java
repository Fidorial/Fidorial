package fr.euphyllia.fidorial.server.entity;

import com.google.common.base.Preconditions;
import fr.euphyllia.fidorial.server.FidorialServer;
import fr.euphyllia.fidorial.server.combat.Hitboxes;
import fr.euphyllia.fidorial.server.entity.physics.BlockCollider;
import fr.euphyllia.fidorial.server.network.connection.ClientConnection;
import fr.euphyllia.fidorial.server.network.protocol.packet.ClientboundPacket;
import fr.euphyllia.fidorial.server.network.protocol.packet.clientbound.play.ClientboundAddEntityPacket;
import fr.euphyllia.fidorial.server.network.protocol.packet.clientbound.play.ClientboundEntityPositionSyncPacket;
import fr.euphyllia.fidorial.server.network.protocol.packet.clientbound.play.ClientboundSetEntityMotionPacket;
import fr.euphyllia.fidorial.server.network.protocol.packet.util.LocationPositionData;
import fr.euphyllia.fidorial.server.network.protocol.packet.util.PositionData;
import fr.euphyllia.fidorial.server.schedulers.RepeatingTask;
import fr.euphyllia.fidorial.server.util.threading.ThreadContexts;
import fr.euphyllia.fidorial.server.world.ServerWorld;
import fr.euphyllia.fidorial.server.world.portal.PortalProgress;
import fr.fidorial.entity.Entity;
import fr.fidorial.entity.EntityType;
import fr.fidorial.entity.TeleportCause;
import fr.fidorial.entity.mob.Mob;
import fr.fidorial.event.player.PlayerTeleportEvent;
import fr.fidorial.math.Location;
import fr.fidorial.scheduler.ScheduledTask;
import fr.fidorial.world.ChunkPos;
import fr.fidorial.world.World;
import net.kyori.adventure.nbt.CompoundBinaryTag;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.event.HoverEvent;
import net.kyori.adventure.text.logger.slf4j.ComponentLogger;
import org.jspecify.annotations.Nullable;

import java.util.Optional;
import java.util.Queue;
import java.util.UUID;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.function.Consumer;
import java.util.function.Supplier;
import java.util.function.UnaryOperator;

public abstract class AbstractEntity implements Entity {

    public static final ComponentLogger LOGGER = ComponentLogger.logger(AbstractEntity.class);

    private final int entityId;
    private final EntityType type;
    private final AtomicBoolean removed = new AtomicBoolean(false);
    private UUID uuid;
    private volatile Location location;
    private volatile int portalCooldown;
    /// What the data this entity was read from holds that the server does not manage, to be saved again as it is.
    private volatile CompoundBinaryTag unmanagedData = CompoundBinaryTag.empty();
    /// What the built-in portal engine keeps of this entity going through a portal, `null`
    /// while it stands in none; only touched by the thread owning the entity.
    private @Nullable PortalProgress portalProgress;

    private final EntityTaskQueue tasks = new EntityTaskQueue(this);
    /// The repeating tasks of this entity: added by any thread, run by the thread owning the entity.
    private final Queue<RepeatingTask> repeatingTasks = new ConcurrentLinkedQueue<>();
    /// The tick of its region the repeating tasks of this entity last counted; only touched by the
    /// thread owning the entity.
    private long repeatingTasksTick = Long.MIN_VALUE;

    protected AbstractEntity(final int entityId, final UUID uuid, final EntityType type, final Location location) {
        this.entityId = entityId;
        this.uuid = uuid;
        this.type = type;
        this.location = location;
    }

    @Override
    public final int entityId() {
        return entityId;
    }

    @Override
    public UUID uuid() {
        return uuid;
    }

    @Override
    public Component displayName() {
        return Component.translatable("entity." + type.key().key().asString().replace(':', '.'));
    }

    public final void restoreUuid(final UUID uuid) {
        this.uuid = uuid;
    }

    @Override
    public final EntityType type() {
        return type;
    }

    @Override
    public final World world() {
        return location.world();
    }

    @Override
    public final Location location() {
        return location;
    }

    public void setLocation(final Location location) {
        this.location = location;
    }

    public final CompoundBinaryTag unmanagedData() {
        return unmanagedData;
    }

    public final void setUnmanagedData(final CompoundBinaryTag unmanagedData) {
        this.unmanagedData = unmanagedData;
    }

    /// Moves this entity within its world, and tells the world when it changed chunk.
    ///
    /// @param world the world of this entity
    /// @param to    where it goes
    protected final void moveWithin(final ServerWorld world, final Location to) {
        final ChunkPos fromChunk = location().chunk();
        setLocation(to);
        final ChunkPos toChunk = to.chunk();
        if (!fromChunk.equals(toChunk)) {
            world.entityMoved(this, fromChunk, toChunk);
        }
    }

    /// Pushes this entity as far as the blocks around let it go, as a block that a piston moves does. The
    /// players see it move at its next tick.
    ///
    /// @param dx how far along X
    /// @param dy how far along Y
    /// @param dz how far along Z
    public void shove(final double dx, final double dy, final double dz) {
        if (!isRemoved() && world() instanceof final ServerWorld world) {
            moveUntilBlocked(world, dx, dy, dz, false);
        }
    }

    /// Moves this entity as far as the blocks around let it go.
    ///
    /// @param world    the world of this entity
    /// @param dx       how far along X
    /// @param dy       how far along Y
    /// @param dz       how far along Z
    /// @param onGround whether it stands on a block
    /// @return how far it went
    protected final BlockCollider.Movement moveUntilBlocked(final ServerWorld world, final double dx, final double dy, final double dz,
                                                            final boolean onGround) {
        final BlockCollider.Movement moved = BlockCollider.move(world, BlockCollider.Shapes.DEFAULT,
                Hitboxes.box(this, 0.0), dx, dy, dz, 0.0, onGround);
        if (moved.x() != 0.0 || moved.y() != 0.0 || moved.z() != 0.0) {
            moveWithin(world, location.with(location.x() + moved.x(), location.y() + moved.y(), location.z() + moved.z()));
        }
        return moved;
    }

    @Override
    public final boolean isRemoved() {
        return removed.get();
    }

    @Override
    public FidorialServer server() {
        return FidorialServer.getInstance();
    }

    @Override
    public final void remove() {
        if (removed.compareAndSet(false, true)) {
            onRemoved();
            tasks.retireAll();
            retireRepeatingTasks();
        }
    }

    protected void onRemoved() {
    }

    protected void onLeftWorld(final ServerWorld from, final ChunkPos chunk) {
    }

    protected void onEnteredWorld(final ServerWorld to, final ChunkPos chunk) {
    }

    public void tick(final long currentTick) {
    }

    public final void sendToTrackers(final ClientboundPacket<?> packet) {
        server().entities().tracker().sendToViewers(this, packet);
    }

    /// Tells the players that see this entity where it is.
    ///
    /// @param onGround whether it stands on a block
    protected final void sendPosition(final boolean onGround) {
        final Location at = location();
        sendToTrackers(new ClientboundEntityPositionSyncPacket(
                entityId(),
                new PositionData.LinearPositionPath(LocationPositionData.vec3(at)),
                LocationPositionData.floatRotation(at),
                0.0f,
                onGround));
    }

    /// Tells the players that see this entity how fast it goes: their client moves it from there.
    protected final void sendMotion() {
        sendToTrackers(new ClientboundSetEntityMotionPacket(entityId(),
                new PositionData.VelocityVec3D(velocityX(), velocityY(), velocityZ())));
    }

    public void sendSpawnPackets(final ClientConnection connection) {
        connection.send(ClientboundAddEntityPacket.of(this));
    }

    @Override
    public final boolean equals(final @Nullable Object o) {
        return o instanceof final AbstractEntity other && other.entityId == entityId;
    }

    @Override
    public final int hashCode() {
        return Integer.hashCode(entityId);
    }

    @Override
    public String toString() {
        return type.key() + "#" + entityId;
    }

    @Override
    public CompletableFuture<Boolean> teleport(final Location location, final TeleportCause cause) {
        Preconditions.checkArgument(cause != null, "The cause of a teleport must not be null");
        return relocate(location);
    }

    /// Teleports this entity without telling anyone why, for the server moving it by itself, as a block
    /// growing under its feet lifts it: no [PlayerTeleportEvent] is fired for a player.
    ///
    /// @param location the destination position and orientation
    /// @return a future completing with `true` if the entity was moved, `false` otherwise
    public CompletableFuture<Boolean> relocate(final Location location) {
        if (isRemoved() || !(location.world() instanceof final ServerWorld target)) {
            return CompletableFuture.completedFuture(false);
        }

        final ChunkPos destChunk = location.chunk();
        final CompletableFuture<Boolean> result = new CompletableFuture<>();

        final boolean scheduled = execute(() -> {
            try {
                final Location previous = location();
                final ChunkPos fromChunk = previous.chunk();
                if (!(previous.world() instanceof final ServerWorld old)) {
                    result.complete(false);
                    return;
                }

                if (old == target) {
                    setLocation(location);
                    target.entityMoved(this, fromChunk, destChunk);
                    finishTeleport(location);
                    result.complete(true);
                    return;
                }

                if (target.isUnloading()) {
                    // its regions stop: the entity would never arrive
                    result.complete(false);
                    return;
                }

                old.removeEntity(this);
                onLeftWorld(old, fromChunk);

                final boolean arrivalScheduled = target.scheduler().execute(target.key(), destChunk, () -> {
                    try {
                        setLocation(location);
                        target.addEntity(this);
                        onEnteredWorld(target, destChunk);
                        finishTeleport(location);
                        result.complete(true);
                    } catch (final Exception exception) {
                        LOGGER.error("An error occurred while teleporting the entity : ", exception);
                        result.complete(false);
                    }
                });

                if (!arrivalScheduled) {
                    LOGGER.warn("{} was removed from {} but could not be scheduled to arrive in {}", this, old.key(), target.key());
                    result.complete(false);
                    return;
                }
                setLocation(location);
            } catch (final Exception exception) {
                LOGGER.error("An error occurred while teleporting the entity : ", exception);
                result.complete(false);
            }
        }, () -> result.complete(false));

        if (!scheduled) {
            result.complete(false);
        }

        return result;
    }

    private void finishTeleport(final Location location) {
        sendToTrackers(new ClientboundEntityPositionSyncPacket(
                entityId(),
                new PositionData.LinearPositionPath(LocationPositionData.vec3(location)),
                LocationPositionData.floatRotation(location),
                location.yaw(),
                false));
        server().entities().tracker().update(this, server().players().online());
    }

    @Override
    public final int portalCooldown() {
        return portalCooldown;
    }

    /// {@inheritDoc}
    ///
    /// `0` for an entity the server does not move, as long as its type does not override it.
    @Override
    public double velocityX() {
        return 0.0;
    }

    @Override
    public double velocityY() {
        return 0.0;
    }

    @Override
    public double velocityZ() {
        return 0.0;
    }

    /// {@inheritDoc}
    ///
    /// Ignored by an entity the server does not move, as long as its type does not override it.
    @Override
    public void setVelocity(final double x, final double y, final double z) {
        checkVelocity(x, y, z);
    }

    /// Checks a velocity given to this entity, and the thread giving it.
    ///
    /// @throws IllegalArgumentException if a component is not finite
    /// @throws IllegalStateException    if the calling thread does not own this entity
    protected final void checkVelocity(final double x, final double y, final double z) {
        Preconditions.checkArgument(Double.isFinite(x) && Double.isFinite(y) && Double.isFinite(z),
                "The velocity of an entity must be finite, got (%s, %s, %s)", x, y, z);
        ThreadContexts.checkEntityChange(this, "setting the velocity of an entity");
    }

    @Override
    public final void setPortalCooldown(final int ticks) {
        Preconditions.checkArgument(ticks >= 0, "The portal cooldown of an entity must not be negative, got %s", ticks);
        ThreadContexts.checkEntityChange(this, "setting the portal cooldown of an entity");
        this.portalCooldown = ticks;
    }

    /// {@return what the built-in portal engine keeps of this entity going through a portal},
    /// `null` while it stands in none
    public final @Nullable PortalProgress portalProgress() {
        return portalProgress;
    }

    /// Keeps what the built-in portal engine follows of this entity going through a portal. Called by
    /// the thread owning the entity.
    ///
    /// @param progress the state, `null` once the entity is done with portals
    public final void setPortalProgress(final @Nullable PortalProgress progress) {
        this.portalProgress = progress;
    }

    /// {@return {@code true} if a portal may take this entity}: one that is still there; a living
    /// entity must be alive
    public boolean canUsePortal() {
        return !isRemoved();
    }

    /// {@return the width of the hitbox of this entity, in blocks}: that of its type, or that of the
    /// mob as it is now, a baby being smaller
    public double hitboxWidth() {
        return this instanceof final Mob mob ? mob.width() : type.width();
    }

    /// {@return the height of the hitbox of this entity, in blocks}: that of its type, or that of the
    /// mob as it is now, a baby being smaller
    public double hitboxHeight() {
        return this instanceof final Mob mob ? mob.height() : type.height();
    }

    @Override
    public HoverEvent<HoverEvent.ShowEntity> asHoverEvent(final UnaryOperator<HoverEvent.ShowEntity> op) {
        return HoverEvent.showEntity(op.apply(HoverEvent.ShowEntity.showEntity(type().key().key(), uuid(), displayName())));
    }

    @Override
    public boolean execute(final Runnable task, final Runnable retired) {
        return tasks.execute(task, retired);
    }

    /// Attempts to execute the task right away if on the correct thread, and schedules it otherwise.
    public final boolean runOrExecute(final Runnable task) {
        if (isOwnedByCurrentThread()) {
            task.run();
            return true;
        }
        return execute(task);
    }

    @Override
    public boolean executeDelayed(final Runnable task, final Runnable retired, final long delayTicks) {
        return tasks.executeDelayed(task, retired, delayTicks);
    }

    /// {@inheritDoc}
    ///
    /// The task counts the ticks of this entity down, on the region running the entity.
    @Override
    public Optional<ScheduledTask> executeRepeating(final Consumer<ScheduledTask> task, final Runnable retired,
                                                    final long delayTicks, final long periodTicks) {
        final RepeatingTask repeating = new RepeatingTask(task, retired, delayTicks, periodTicks);
        if (isRemoved()) {
            return Optional.empty();
        }
        repeatingTasks.add(repeating);
        if (isRemoved()) {
            retireRepeatingTasks(); // removed while the task was being added
        }
        return Optional.of(repeating);
    }

    /// Counts the ticks of the repeating tasks of this entity down, running those due: once per tick
    /// of the region running this entity.
    ///
    /// @param currentTick the tick of that region
    public final void tickRepeatingTasks(final long currentTick) {
        if (repeatingTasks.isEmpty() || repeatingTasksTick == currentTick) {
            return;
        }
        repeatingTasksTick = currentTick;
        repeatingTasks.removeIf(task -> !task.tick());
    }

    private void retireRepeatingTasks() {
        RepeatingTask next;
        while ((next = repeatingTasks.poll()) != null) {
            next.retire();
        }
    }

    @Override
    public boolean isOwnedByCurrentThread() {
        final Location at = location;
        return !isRemoved() && server().scheduler().isOwnedByCurrentThread(at.world().key(), at.chunk());
    }

    /// Runs the task on the thread owning this entity; completes with `fallback` if the entity is removed first.
    public final <T> CompletableFuture<T> supply(final Supplier<T> task, final T fallback) {
        final CompletableFuture<T> result = new CompletableFuture<>();
        if (!execute(() -> result.complete(task.get()), () -> result.complete(fallback))) {
            result.complete(fallback);
        }
        return result;
    }
}
