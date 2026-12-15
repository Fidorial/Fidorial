package fr.euphyllia.fidorial.server.world.border;

import com.google.common.base.Preconditions;
import fr.euphyllia.fidorial.server.VersionConstants;
import fr.euphyllia.fidorial.server.entity.player.ServerPlayer;
import fr.euphyllia.fidorial.server.network.protocol.packet.ClientboundPacket;
import fr.euphyllia.fidorial.server.network.protocol.packet.clientbound.play.ClientboundInitializeBorderPacket;
import fr.euphyllia.fidorial.server.network.protocol.packet.clientbound.play.ClientboundSetBorderCenterPacket;
import fr.euphyllia.fidorial.server.network.protocol.packet.clientbound.play.ClientboundSetBorderLerpSizePacket;
import fr.euphyllia.fidorial.server.network.protocol.packet.clientbound.play.ClientboundSetBorderSizePacket;
import fr.euphyllia.fidorial.server.network.protocol.packet.clientbound.play.ClientboundSetBorderWarningDelayPacket;
import fr.euphyllia.fidorial.server.network.protocol.packet.clientbound.play.ClientboundSetBorderWarningDistancePacket;
import fr.fidorial.world.border.WorldBorder;
import net.kyori.adventure.key.Key;
import net.kyori.adventure.nbt.BinaryTagIO;
import net.kyori.adventure.nbt.CompoundBinaryTag;
import org.jspecify.annotations.Nullable;

import java.io.IOException;
import java.nio.file.AtomicMoveNotSupportedException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.function.LongSupplier;
import java.util.function.Supplier;

/**
 * A world border: the one of a world, which goes to every player of the world shown no other, or one
 * a plugin made to show players in its place, which goes to the players it is shown to.
 *
 * <p>The size changes over the game ticks given by a clock: the age of the world for the border of a
 * world, the age of the overworld for the others. It is worked out from the tick the change started
 * at, so the border needs no ticking. Saved the way vanilla saves it since 1.21.9, in
 * {@code data/minecraft/world_border.dat} of its dimension.</p>
 */
public final class ServerWorldBorder implements WorldBorder {

    public static final String FILE_NAME = "world_border.dat";
    /**
     * The farthest a teleport through a portal may take an entity, sent with the border.
     */
    public static final int ABSOLUTE_MAX_SIZE = (int) MAX_CENTER;

    private static final String TAG_DATA = "data";
    private static final String TAG_DATA_VERSION = "DataVersion";
    private static final String TAG_CENTER_X = "center_x";
    private static final String TAG_CENTER_Z = "center_z";
    private static final String TAG_SIZE = "size";
    private static final String TAG_LERP_TIME = "lerp_time";
    private static final String TAG_LERP_TARGET = "lerp_target";
    private static final String TAG_DAMAGE_PER_BLOCK = "damage_per_block";
    private static final String TAG_SAFE_ZONE = "safe_zone";
    private static final String TAG_WARNING_BLOCKS = "warning_blocks";
    private static final String TAG_WARNING_TIME = "warning_time";

    private final @Nullable Key world;
    private final LongSupplier clock;
    /**
     * The players of the world shown no other border, for the border of a world; {@code null} for
     * a border made for players, which goes to {@link #shownTo}.
     */
    private final @Nullable Supplier<? extends Iterable<ServerPlayer>> worldViewers;
    private final Set<ServerPlayer> shownTo = ConcurrentHashMap.newKeySet();

    private double centerX;
    private double centerZ;
    private double fromSize = MAX_SIZE;
    private double toSize = MAX_SIZE;
    private long lerpStart;
    private long lerpTicks;
    private double damagePerBlock = DEFAULT_DAMAGE_PER_BLOCK;
    private double safeZone = DEFAULT_SAFE_ZONE;
    private int warningDistance = DEFAULT_WARNING_DISTANCE;
    private int warningTime = DEFAULT_WARNING_TIME;

    private ServerWorldBorder(final @Nullable Key world, final LongSupplier clock,
                              final @Nullable Supplier<? extends Iterable<ServerPlayer>> worldViewers) {
        this.world = world;
        this.clock = Preconditions.checkNotNull(clock, "The clock of a world border must not be null");
        this.worldViewers = worldViewers;
    }

    /**
     * Creates the border of a world.
     *
     * @param world   the key of the world
     * @param clock   the game time of the world
     * @param viewers the players of the world who are shown no other border
     */
    public static ServerWorldBorder ofWorld(final Key world, final LongSupplier clock,
                                            final Supplier<? extends Iterable<ServerPlayer>> viewers) {
        Preconditions.checkNotNull(world, "The world of a world border must not be null");
        Preconditions.checkNotNull(viewers, "The viewers of the border of %s must not be null", world);
        return new ServerWorldBorder(world, clock, viewers);
    }

    /**
     * Creates a border shown to no one yet, for plugins to show players.
     *
     * @param clock the game time its size changes with
     */
    public static ServerWorldBorder detached(final LongSupplier clock) {
        return new ServerWorldBorder(null, clock, null);
    }

    /**
     * {@return the key of the world this border belongs to}, empty for a border made for players
     */
    public @Nullable Key world() {
        return world;
    }

    public boolean isWorldBorder() {
        return worldViewers != null;
    }

    /**
     * Shows this border to a player; called when the player is given it. Sends nothing.
     */
    public void addViewer(final ServerPlayer player) {
        Preconditions.checkState(!isWorldBorder(), "The border of %s goes to its players on its own", world);
        shownTo.add(player);
    }

    public void removeViewer(final ServerPlayer player) {
        shownTo.remove(player);
    }

    @Override
    public synchronized double centerX() {
        return centerX;
    }

    @Override
    public synchronized double centerZ() {
        return centerZ;
    }

    @Override
    public void setCenter(final double x, final double z) {
        checkCenter(x, "X");
        checkCenter(z, "Z");
        synchronized (this) {
            if (centerX == x && centerZ == z) {
                return;
            }
            centerX = x;
            centerZ = z;
        }
        broadcast(new ClientboundSetBorderCenterPacket(x, z));
    }

    @Override
    public synchronized double size() {
        return sizeAt(clock.getAsLong());
    }

    private double sizeAt(final long now) {
        final long elapsed = now - lerpStart;
        if (lerpTicks <= 0 || elapsed >= lerpTicks) {
            return toSize;
        }
        if (elapsed <= 0) {
            return fromSize;
        }
        return fromSize + (toSize - fromSize) * ((double) elapsed / lerpTicks);
    }

    /**
     * Reads the edges once, under the lock, so that a border changing size meanwhile gives one answer.
     */
    @Override
    public synchronized boolean contains(final double x, final double z) {
        final double half = sizeAt(clock.getAsLong()) / 2.0;
        return x >= edge(centerX - half) && x < edge(centerX + half)
                && z >= edge(centerZ - half) && z < edge(centerZ + half);
    }

    @Override
    public synchronized double distanceToEdge(final double x, final double z) {
        final double half = sizeAt(clock.getAsLong()) / 2.0;
        final double toX = Math.min(x - edge(centerX - half), edge(centerX + half) - x);
        final double toZ = Math.min(z - edge(centerZ - half), edge(centerZ + half) - z);
        return Math.min(toX, toZ);
    }

    private static double edge(final double coordinate) {
        return Math.clamp(coordinate, -MAX_CENTER, MAX_CENTER);
    }

    @Override
    public synchronized double targetSize() {
        return toSize;
    }

    @Override
    public synchronized long remainingTransitionTicks() {
        return remainingAt(clock.getAsLong());
    }

    private long remainingAt(final long now) {
        if (lerpTicks <= 0) {
            return 0L;
        }
        return Math.max(0L, lerpStart + lerpTicks - Math.max(now, lerpStart));
    }

    @Override
    public void setSize(final double size) {
        checkSize(size);
        synchronized (this) {
            fromSize = size;
            toSize = size;
            lerpTicks = 0L;
        }
        broadcast(new ClientboundSetBorderSizePacket(size));
    }

    @Override
    public void setSize(final double size, final long ticks) {
        if (ticks <= 0) {
            setSize(size);
            return;
        }
        checkSize(size);
        final double from;
        synchronized (this) {
            final long now = clock.getAsLong();
            from = sizeAt(now);
            fromSize = from;
            toSize = size;
            lerpStart = now;
            lerpTicks = ticks;
        }
        broadcast(new ClientboundSetBorderLerpSizePacket(from, size, ticks));
    }

    @Override
    public synchronized double damagePerBlock() {
        return damagePerBlock;
    }

    @Override
    public void setDamagePerBlock(final double damage) {
        Preconditions.checkArgument(Double.isFinite(damage) && damage >= 0.0,
                "The damage per block of a world border must be finite and not negative, not %s", damage);
        synchronized (this) {
            damagePerBlock = damage;
        }
    }

    @Override
    public synchronized double safeZone() {
        return safeZone;
    }

    @Override
    public void setSafeZone(final double blocks) {
        Preconditions.checkArgument(Double.isFinite(blocks) && blocks >= 0.0,
                "The safe zone of a world border must be finite and not negative, not %s", blocks);
        synchronized (this) {
            safeZone = blocks;
        }
    }

    @Override
    public synchronized int warningDistance() {
        return warningDistance;
    }

    @Override
    public void setWarningDistance(final int blocks) {
        Preconditions.checkArgument(blocks >= 0, "The warning distance of a world border must not be negative, not %s", blocks);
        synchronized (this) {
            if (warningDistance == blocks) {
                return;
            }
            warningDistance = blocks;
        }
        broadcast(new ClientboundSetBorderWarningDistancePacket(blocks));
    }

    @Override
    public synchronized int warningTime() {
        return warningTime;
    }

    @Override
    public void setWarningTime(final int ticks) {
        Preconditions.checkArgument(ticks >= 0, "The warning time of a world border must not be negative, not %s", ticks);
        synchronized (this) {
            if (warningTime == ticks) {
                return;
            }
            warningTime = ticks;
        }
        broadcast(new ClientboundSetBorderWarningDelayPacket(ticks));
    }

    /**
     * {@return the packet giving a client the whole of this border, as it is now}
     */
    public synchronized ClientboundInitializeBorderPacket initializePacket() {
        final long now = clock.getAsLong();
        final long remaining = remainingAt(now);
        return new ClientboundInitializeBorderPacket(
                centerX, centerZ, sizeAt(now), remaining > 0 ? toSize : sizeAt(now), remaining,
                ABSOLUTE_MAX_SIZE, warningDistance, warningTime);
    }

    private void broadcast(final ClientboundPacket<?> packet) {
        final Supplier<? extends Iterable<ServerPlayer>> viewers = worldViewers;
        final Iterable<ServerPlayer> targets = viewers != null ? viewers.get() : shownTo;
        for (final ServerPlayer player : targets) {
            if (!player.isRemoved()) {
                player.connection().send(packet);
            }
        }
    }

    private static void checkCenter(final double coordinate, final String axis) {
        Preconditions.checkArgument(Double.isFinite(coordinate) && Math.abs(coordinate) <= MAX_CENTER,
                "The %s coordinate of the centre of a world border must be between -%s and %s, not %s",
                axis, MAX_CENTER, MAX_CENTER, coordinate);
    }

    private static void checkSize(final double size) {
        Preconditions.checkArgument(!Double.isNaN(size) && size >= MIN_SIZE && size <= MAX_SIZE,
                "The size of a world border must be between %s and %s, not %s", MIN_SIZE, MAX_SIZE, size);
    }

    /**
     * Reads the border saved in a file, keeping the defaults for what it lacks.
     *
     * @return {@code false} when there is no such file
     */
    public boolean restore(final Path file) throws IOException {
        if (!Files.isRegularFile(file)) {
            return false;
        }
        final CompoundBinaryTag root = BinaryTagIO.reader().readNamed(file, BinaryTagIO.Compression.GZIP).getValue();
        load(root.getCompound(TAG_DATA));
        return true;
    }

    void load(final CompoundBinaryTag data) {
        synchronized (this) {
            centerX = clampedCenter(data.getDouble(TAG_CENTER_X, 0.0));
            centerZ = clampedCenter(data.getDouble(TAG_CENTER_Z, 0.0));
            final double size = clampedSize(data.getDouble(TAG_SIZE, MAX_SIZE));
            final long lerpTime = data.getLong(TAG_LERP_TIME, 0L);
            fromSize = size;
            if (lerpTime > 0L && data.get(TAG_LERP_TARGET) != null) {
                toSize = clampedSize(data.getDouble(TAG_LERP_TARGET, size));
                lerpStart = clock.getAsLong();
                lerpTicks = lerpTime;
            } else {
                toSize = size;
                lerpTicks = 0L;
            }
            damagePerBlock = nonNegative(data.getDouble(TAG_DAMAGE_PER_BLOCK, DEFAULT_DAMAGE_PER_BLOCK), DEFAULT_DAMAGE_PER_BLOCK);
            safeZone = nonNegative(data.getDouble(TAG_SAFE_ZONE, DEFAULT_SAFE_ZONE), DEFAULT_SAFE_ZONE);
            warningDistance = Math.max(0, data.getInt(TAG_WARNING_BLOCKS, DEFAULT_WARNING_DISTANCE));
            warningTime = Math.max(0, data.getInt(TAG_WARNING_TIME, DEFAULT_WARNING_TIME));
        }
    }

    CompoundBinaryTag saveData() {
        synchronized (this) {
            final long now = clock.getAsLong();
            return CompoundBinaryTag.builder()
                    .putDouble(TAG_CENTER_X, centerX)
                    .putDouble(TAG_CENTER_Z, centerZ)
                    .putDouble(TAG_SIZE, sizeAt(now))
                    .putLong(TAG_LERP_TIME, remainingAt(now))
                    .putDouble(TAG_LERP_TARGET, toSize)
                    .putDouble(TAG_DAMAGE_PER_BLOCK, damagePerBlock)
                    .putDouble(TAG_SAFE_ZONE, safeZone)
                    .putInt(TAG_WARNING_BLOCKS, warningDistance)
                    .putInt(TAG_WARNING_TIME, warningTime)
                    .build();
        }
    }

    public void save(final Path file) throws IOException {
        final CompoundBinaryTag root = CompoundBinaryTag.builder()
                .put(TAG_DATA, saveData())
                .putInt(TAG_DATA_VERSION, VersionConstants.DATA_VERSION)
                .build();
        final Path parent = file.getParent();
        Preconditions.checkArgument(parent != null, "%s has no parent directory", file);
        Files.createDirectories(parent);
        final Path tmp = file.resolveSibling(file.getFileName() + ".tmp");
        BinaryTagIO.writer().writeNamed(Map.entry("", root), tmp, BinaryTagIO.Compression.GZIP);
        try {
            Files.move(tmp, file, StandardCopyOption.REPLACE_EXISTING, StandardCopyOption.ATOMIC_MOVE);
        } catch (final AtomicMoveNotSupportedException e) {
            Files.move(tmp, file, StandardCopyOption.REPLACE_EXISTING);
        }
    }

    private static double clampedCenter(final double coordinate) {
        return Double.isFinite(coordinate) ? Math.clamp(coordinate, -MAX_CENTER, MAX_CENTER) : 0.0;
    }

    private static double clampedSize(final double size) {
        return Double.isNaN(size) ? MAX_SIZE : Math.clamp(size, MIN_SIZE, MAX_SIZE);
    }

    private static double nonNegative(final double value, final double fallback) {
        return Double.isFinite(value) && value >= 0.0 ? value : fallback;
    }

    @Override
    public String toString() {
        return "ServerWorldBorder{world=" + world + ", center=" + centerX() + "," + centerZ()
                + ", size=" + size() + ", target=" + targetSize() + '}';
    }
}
