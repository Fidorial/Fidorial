package fr.euphyllia.fidorial.server.entity.ai;

import fr.euphyllia.fidorial.server.FidorialServer;
import fr.euphyllia.fidorial.server.world.ServerChunk;
import fr.euphyllia.fidorial.server.world.ServerWorld;
import fr.euphyllia.fidorial.server.world.block.BlockCollision;
import fr.euphyllia.fidorial.server.world.block.CollisionShape;
import fr.euphyllia.fidorial.server.world.chunk.BlockState;
import fr.euphyllia.fidorial.server.world.chunk.ChunkColumn;
import fr.euphyllia.fidorial.server.world.fluid.FluidBlockCodec;
import fr.euphyllia.fidorial.server.world.fluid.FluidStateImpl;
import fr.euphyllia.fidorial.server.world.fluid.FluidType;
import fr.fidorial.math.BlockPosition;
import fr.fidorial.registry.RegistryKey;
import fr.fidorial.registry.TagKey;
import fr.fidorial.registry.TypedKey;
import fr.fidorial.registry.keys.BlockTypeKeys;
import fr.fidorial.registry.keys.BlockTypeTagKeys;
import fr.fidorial.world.Chunk;
import fr.fidorial.world.biome.BiomeDefinition;
import fr.fidorial.world.block.BlockData;
import fr.fidorial.world.block.BlockType;
import org.jspecify.annotations.Nullable;

import java.util.Optional;

public class BlockView {

    private static final double MAX_SIGHT = 128.0;

    private BlockView() {
    }

    public static @Nullable BlockState blockAt(final ServerWorld world, final int x, final int y, final int z) {
        if (y < world.minY() || y >= world.minY() + world.height()) {
            return BlockState.defaultOf(BlockTypeKeys.AIR);
        }
        final ChunkColumn column = world.loadedColumn(x >> 4, z >> 4);
        return column == null ? null : column.getBlock(x & 15, y, z & 15);
    }

    /// {@return the state at a position}: air over and under the world, `null` when its chunk is not loaded
    public static @Nullable BlockData dataAt(final ServerWorld world, final BlockPosition position) {
        final BlockState state = blockAt(world, position.blockX(), position.blockY(), position.blockZ());
        return state == null ? null : state.data();
    }

    public static boolean isPassable(final ServerWorld world, final int x, final int y, final int z) {
        final BlockState state = blockAt(world, x, y, z);
        return state != null && isPassable(state);
    }

    /// {@return {@code true} if a mob can be in a block: one with nothing to bump into, such as air,
    /// water, grass, a flower or a rail}
    ///
    /// Lava and powder snow are left out, though nothing stops a mob in them: a mob does not go
    /// there of its own accord.
    public static boolean isPassable(final BlockState state) {
        if (state.isAir()) {
            return true;
        }
        if (state.isLava() || isPowderSnow(state)) {
            return false;
        }

        return BlockCollision.shape(state).isEmpty();
    }

    /// {@return the height the water of a block reaches, {@link Double#NaN} if it holds none}
    ///
    /// A source fills 8/9 of its block, flowing water 1/9 less per level, falling water 8/9 too,
    /// and water under water fills the whole block.
    public static double waterSurface(final ServerWorld world, final int x, final int y, final int z) {
        return surface(world, x, y, z, FluidType.WATER);
    }

    /// {@return {@code true} if a point is under the surface of the water of its block}
    public static boolean isInWater(final ServerWorld world, final double x, final double y, final double z) {
        final double surface = waterSurface(world, (int) Math.floor(x), (int) Math.floor(y), (int) Math.floor(z));
        return !Double.isNaN(surface) && y < surface;
    }

    /// {@return the height the lava of a block reaches, {@link Double#NaN} if it holds none}, as
    /// [#waterSurface] for water
    public static double lavaSurface(final ServerWorld world, final int x, final int y, final int z) {
        return surface(world, x, y, z, FluidType.LAVA);
    }

    private static double surface(final ServerWorld world, final int x, final int y, final int z, final FluidType type) {
        final FluidStateImpl fluid = FluidBlockCodec.fromBlock(blockAt(world, x, y, z));
        if (fluid.type() != type) {
            return Double.NaN;
        }
        if (FluidBlockCodec.fromBlock(blockAt(world, x, y + 1, z)).type() == type) {
            return y + 1.0;
        }
        return y + fluid.ownHeight();
    }

    public static boolean isPowderSnow(final BlockState state) {
        return isTagged(BlockTypeTagKeys.PATHFINDING_POWDER_SNOW, state);
    }

    public static boolean isTagged(final TagKey<BlockType> tag, final BlockState state) {
        return FidorialServer.getInstance().registries().registry(RegistryKey.BLOCK).isTagged(state.name(), tag);
    }

    /// {@return {@code true} if a mob can stand on a block: one with something to bump into, however
    /// low, or powder snow}
    public static boolean isSolidGround(final ServerWorld world, final int x, final int y, final int z) {
        final BlockState state = blockAt(world, x, y, z);
        return state != null && isSolidGround(state);
    }

    public static boolean isSolidGround(final BlockState state) {
        return !state.isAir() && (!BlockCollision.shape(state).isEmpty() || isPowderSnow(state));
    }

    public static @Nullable TypedKey<BiomeDefinition> biomeAt(final ServerWorld world, final int x, final int y, final int z) {
        final Optional<Chunk> optionalChunk = world.chunkIfLoaded(x >> 4, z >> 4);
        if (optionalChunk.isEmpty()) return null;
        final Chunk chunk = optionalChunk.get();
        return chunk instanceof final ServerChunk serverChunk
                ? serverChunk.column().getBiome(x & 15, y, z & 15)
                : null;
    }

    /// {@return {@code true} if no solid block stands between two points}; nothing is
    /// seen from further than {@value #MAX\_SIGHT} blocks
    public static boolean hasLineOfSight(
            final ServerWorld world,
            final double fromX,
            final double fromY,
            final double fromZ,
            final double toX,
            final double toY,
            final double toZ
    ) {
        final double dx = toX - fromX;
        final double dy = toY - fromY;
        final double dz = toZ - fromZ;
        final double distance = Math.sqrt(dx * dx + dy * dy + dz * dz);
        if (distance < 1.0E-6 || distance > MAX_SIGHT) {
            return distance <= MAX_SIGHT;
        }
        final int steps = (int) Math.ceil(distance * 2.0);
        final double stepX = dx / steps;
        final double stepY = dy / steps;
        final double stepZ = dz / steps;
        double x = fromX;
        double y = fromY;
        double z = fromZ;
        int lastBx = Integer.MIN_VALUE;
        int lastBy = Integer.MIN_VALUE;
        int lastBz = Integer.MIN_VALUE;

        for (int i = 0; i < steps; i++) {
            x += stepX;
            y += stepY;
            z += stepZ;
            final int bx = (int) Math.floor(x);
            final int by = (int) Math.floor(y);
            final int bz = (int) Math.floor(z);
            if (bx == lastBx && by == lastBy && bz == lastBz) {
                continue;
            }
            lastBx = bx;
            lastBy = by;
            lastBz = bz;
            final BlockState state = blockAt(world, bx, by, bz);
            if (state != null && !isPassable(state)) {
                return false;
            }
        }
        return true;
    }

    /// {@return {@code true} if the segment between two points goes through the shape entities bump
    /// into of a block}: a fluid, a plant or any block without such a shape lets it through, and so
    /// does a block of a chunk that is not loaded
    public static boolean hitsCollision(
            final ServerWorld world,
            final double fromX,
            final double fromY,
            final double fromZ,
            final double toX,
            final double toY,
            final double toZ
    ) {
        final double dx = toX - fromX;
        final double dy = toY - fromY;
        final double dz = toZ - fromZ;
        if (dx * dx + dy * dy + dz * dz < 1.0E-7) {
            return false;
        }
        // The cells are walked along a segment stretched a hair past both ends, so that a point on
        // the side of a block counts in both blocks.
        final double startX = fromX - 1.0E-7 * dx;
        final double startY = fromY - 1.0E-7 * dy;
        final double startZ = fromZ - 1.0E-7 * dz;
        final double walkX = dx * (1.0 + 2.0E-7);
        final double walkY = dy * (1.0 + 2.0E-7);
        final double walkZ = dz * (1.0 + 2.0E-7);
        int cellX = (int) Math.floor(startX);
        int cellY = (int) Math.floor(startY);
        int cellZ = (int) Math.floor(startZ);
        if (hitsCollisionIn(world, cellX, cellY, cellZ, fromX, fromY, fromZ, dx, dy, dz)) {
            return true;
        }
        final int signX = (int) Math.signum(walkX);
        final int signY = (int) Math.signum(walkY);
        final int signZ = (int) Math.signum(walkZ);
        final double deltaX = signX == 0 ? Double.MAX_VALUE : signX / walkX;
        final double deltaY = signY == 0 ? Double.MAX_VALUE : signY / walkY;
        final double deltaZ = signZ == 0 ? Double.MAX_VALUE : signZ / walkZ;
        double nextX = deltaX * (signX > 0 ? 1.0 - fraction(startX) : fraction(startX));
        double nextY = deltaY * (signY > 0 ? 1.0 - fraction(startY) : fraction(startY));
        double nextZ = deltaZ * (signZ > 0 ? 1.0 - fraction(startZ) : fraction(startZ));
        while (nextX <= 1.0 || nextY <= 1.0 || nextZ <= 1.0) {
            if (nextX < nextY && nextX < nextZ) {
                cellX += signX;
                nextX += deltaX;
            } else if (nextY < nextZ) {
                cellY += signY;
                nextY += deltaY;
            } else {
                cellZ += signZ;
                nextZ += deltaZ;
            }
            if (hitsCollisionIn(world, cellX, cellY, cellZ, fromX, fromY, fromZ, dx, dy, dz)) {
                return true;
            }
        }
        return false;
    }

    /// {@return {@code true} if the segment from {@code (fromX, fromY, fromZ)} along
    /// {@code (dx, dy, dz)} crosses a box of the collision shape of the block of a cell}
    private static boolean hitsCollisionIn(final ServerWorld world, final int cellX, final int cellY, final int cellZ,
                                           final double fromX, final double fromY, final double fromZ,
                                           final double dx, final double dy, final double dz) {
        final BlockState state = blockAt(world, cellX, cellY, cellZ);
        if (state == null) {
            return false;
        }
        final CollisionShape shape = BlockCollision.shape(state);
        final double[] from = {fromX, fromY, fromZ};
        final double[] along = {dx, dy, dz};
        for (int box = 0; box < shape.boxCount(); box++) {
            double enter = 0.0;
            double exit = 1.0;
            final double[] min = {cellX + shape.minX(box), cellY + shape.minY(box), cellZ + shape.minZ(box)};
            final double[] max = {cellX + shape.maxX(box), cellY + shape.maxY(box), cellZ + shape.maxZ(box)};
            for (int axis = 0; axis < 3 && enter <= exit; axis++) {
                if (Math.abs(along[axis]) < 1.0E-12) {
                    if (from[axis] < min[axis] || from[axis] > max[axis]) {
                        exit = -1.0;
                    }
                    continue;
                }
                final double first = (min[axis] - from[axis]) / along[axis];
                final double second = (max[axis] - from[axis]) / along[axis];
                enter = Math.max(enter, Math.min(first, second));
                exit = Math.min(exit, Math.max(first, second));
            }
            if (enter <= exit) {
                return true;
            }
        }
        return false;
    }

    private static double fraction(final double value) {
        return value - Math.floor(value);
    }
}
