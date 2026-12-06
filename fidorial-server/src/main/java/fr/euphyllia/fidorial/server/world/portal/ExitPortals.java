package fr.euphyllia.fidorial.server.world.portal;

import fr.euphyllia.fidorial.server.entity.ai.BlockView;
import fr.euphyllia.fidorial.server.world.ServerWorld;
import fr.euphyllia.fidorial.server.world.block.BlockSolidity;
import fr.euphyllia.fidorial.server.world.chunk.BlockState;
import fr.euphyllia.fidorial.server.world.chunk.ChunkColumn;
import fr.euphyllia.fidorial.server.world.chunk.Heightmap;
import fr.fidorial.math.BlockPosition;
import fr.fidorial.math.Position;
import fr.fidorial.world.BlockFace;
import fr.fidorial.world.block.BlockData;
import fr.fidorial.world.block.data.Orientable;
import org.jspecify.annotations.Nullable;

import java.util.ArrayList;
import java.util.List;

/**
 * Where a portal is built for a traveller who found none on the other side, as the {@code create} of
 * a {@link LinkedPortalExit} sets it.
 *
 * <p>The columns within {@code radius} blocks of the point it aims at are looked at from the point
 * outwards, in a spiral. In each, from the top of what blocks motion down, the first spot with room
 * for the frame, standing on solid blocks, wins when it is the closest; a spot with room for the
 * frame alone, without a block of room on each side of it, only when there is no other. Without any
 * such spot, the portal stands on a floor three blocks wide, with room cleared above it, no lower
 * than {@code lowest_floor}.</p>
 */
final class ExitPortals {

    /**
     * How far beyond the spots looked at the blocks looked at or changed reach, along X and Z: the
     * frame and the room around it.
     */
    static final int MARGIN = 4;

    /**
     * The edge of the world along X and Z: Fidorial has no world border yet, so no block lies
     * farther.
     */
    static final int BORDER = 29_999_984;

    private static final BlockFace[] SPIRAL = {BlockFace.EAST, BlockFace.SOUTH, BlockFace.WEST, BlockFace.NORTH};

    private ExitPortals() {
        throw new UnsupportedOperationException("ExitPortals cannot be instantiated.");
    }

    /**
     * Where a portal is about to be built, and what it changes.
     *
     * @param create    how portals are built
     * @param origin    the lowest portal block, at the western or northern end
     * @param axis      the axis the portal spreads along
     * @param direction the side the portal spreads towards from {@code origin}
     * @param floor     {@code true} when the portal stands on a floor built in the air
     */
    record Plan(LinkedPortalExit.Create create, BlockPosition origin, Orientable.Axis axis, BlockFace direction,
                boolean floor) {

        /**
         * {@return the portal blocks of the portal}
         */
        PortalRectangle portal() {
            return new PortalRectangle(origin, axis, create.width(), create.height());
        }

        /**
         * {@return every block the portal changes}: the floor and the room above it, the frame, then
         * the portal blocks
         *
         * @param portal the portal block filling it
         */
        List<Change> changes(final BlockData portal) {
            final List<Change> changes = new ArrayList<>();
            final int width = create.width();
            final int height = create.height();
            if (floor) {
                final BlockFace side = clockwise(direction);
                for (int across = -1; across < 2; across++) {
                    for (int along = 0; along < width; along++) {
                        for (int up = -1; up < height; up++) {
                            changes.add(new Change(offset(origin, direction, along, up, side, across),
                                    up < 0 ? create.floor() : create.room(), true));
                        }
                    }
                }
            }
            for (int along = -1; along <= width; along++) {
                for (int up = -1; up <= height; up++) {
                    if (along == -1 || along == width || up == -1 || up == height) {
                        changes.add(new Change(offset(origin, direction, along, up, direction, 0), create.frame(), true));
                    }
                }
            }
            for (int along = 0; along < width; along++) {
                for (int up = 0; up < height; up++) {
                    changes.add(new Change(offset(origin, direction, along, up, direction, 0), portal, false));
                }
            }
            return changes;
        }
    }

    /**
     * A block about to change.
     *
     * @param position where it is
     * @param block    what it turns into
     * @param update   {@code false} for a portal block, written without telling the redstone around
     */
    record Change(BlockPosition position, BlockData block, boolean update) {
    }

    /**
     * Works out where a portal goes. Only loaded blocks are looked at: the chunks within
     * {@code radius} and {@value #MARGIN} blocks of the point must be loaded.
     *
     * @param world  the world
     * @param around the point the traveller aims at
     * @param axis   the axis the portal spreads along
     * @param create how portals are built
     * @return where it goes, {@code null} when the world has no room for it at all
     */
    static @Nullable Plan plan(final ServerWorld world, final BlockPosition around, final Orientable.Axis axis,
                               final LinkedPortalExit.Create create) {
        final BlockFace direction = axis == Orientable.Axis.X ? BlockFace.EAST : BlockFace.SOUTH;
        final int minY = world.minY();
        final int maxY = Math.min(world.minY() + world.height() - 1, world.minY() + world.dimensionType().logicalHeight() - 1);
        final int height = create.height();

        final Spot best = new Spot(around);
        final Spot cramped = new Spot(around);
        spiral(around.blockX(), around.blockZ(), create.radius(), (x, z) -> {
            final ChunkColumn column = world.loadedColumn(x >> 4, z >> 4);
            if (column == null || !isWithinBorder(x, z) || !isWithinBorder(x + direction.dx(), z + direction.dz())) {
                return;
            }
            final int top = Math.min(maxY, column.height(Heightmap.MOTION_BLOCKING, x & 15, z & 15));
            for (int y = top; y >= minY; y--) {
                if (!canReplace(world, create, x, y, z)) {
                    continue;
                }
                final int roomTop = y;
                while (y > minY && canReplace(world, create, x, y - 1, z)) {
                    y--;
                }
                if (y + height + 1 > maxY) {
                    continue;
                }
                final int depth = roomTop - y;
                if (depth > 0 && depth < height) {
                    continue;
                }
                final BlockPosition spot = Position.block(x, y, z);
                if (!canHostFrame(world, create, spot, direction, 0)) {
                    continue;
                }
                final double distance = distanceSquared(around, spot);
                if (canHostFrame(world, create, spot, direction, -1) && canHostFrame(world, create, spot, direction, 1)) {
                    best.offer(spot, distance);
                }
                if (!best.found()) {
                    cramped.offer(spot, distance);
                }
            }
        });

        if (best.found()) {
            return new Plan(create, best.position(), axis, direction, false);
        }
        if (cramped.found()) {
            return new Plan(create, cramped.position(), axis, direction, false);
        }
        final int lowest = Math.max(minY + 1, create.lowestFloor());
        final int highest = maxY - create.headroom();
        if (highest < lowest) {
            return null;
        }
        final int x = clampToBorder(around.blockX() - direction.dx());
        final int z = clampToBorder(around.blockZ() - direction.dz());
        return new Plan(create, Position.block(x, Math.clamp(around.blockY(), lowest, highest), z), axis, direction, true);
    }

    /**
     * {@return {@code true} if a point lies within the world}
     */
    static boolean isWithinBorder(final int x, final int z) {
        return x >= -BORDER && x < BORDER && z >= -BORDER && z < BORDER;
    }

    private static int clampToBorder(final int coordinate) {
        return Math.clamp(coordinate, -BORDER, BORDER - 1);
    }

    /**
     * {@return {@code true} if a portal may take the place of a block}: one of the {@code replaceable}
     * blocks of the exit, holding no fluid
     */
    private static boolean canReplace(final ServerWorld world, final LinkedPortalExit.Create create, final int x, final int y,
                                      final int z) {
        final BlockState state = BlockView.blockAt(world, x, y, z);
        return state != null && create.replaceable().test(state) && !state.isFluid();
    }

    /**
     * {@return {@code true} if a frame fits at a spot}: two blocks wider and higher than the portal, on
     * solid ground, shifted sideways by {@code offset}
     */
    private static boolean canHostFrame(final ServerWorld world, final LinkedPortalExit.Create create, final BlockPosition spot,
                                        final BlockFace direction, final int offset) {
        final BlockFace side = clockwise(direction);
        for (int along = -1; along <= create.width(); along++) {
            for (int up = -1; up <= create.height(); up++) {
                final BlockPosition at = offset(spot, direction, along, up, side, offset);
                if (up < 0) {
                    final BlockState ground = BlockView.blockAt(world, at.blockX(), at.blockY(), at.blockZ());
                    if (ground == null || !BlockSolidity.isSolid(ground)) {
                        return false;
                    }
                } else if (!canReplace(world, create, at.blockX(), at.blockY(), at.blockZ())) {
                    return false;
                }
            }
        }
        return true;
    }

    private static BlockPosition offset(final BlockPosition origin, final BlockFace direction, final int along, final int up,
                                        final BlockFace side, final int across) {
        return origin.offset(direction.dx() * along + side.dx() * across, up, direction.dz() * along + side.dz() * across);
    }

    /**
     * {@return the side a quarter turn clockwise from a horizontal side, seen from above}
     */
    static BlockFace clockwise(final BlockFace face) {
        return switch (face) {
            case NORTH -> BlockFace.EAST;
            case EAST -> BlockFace.SOUTH;
            case SOUTH -> BlockFace.WEST;
            case WEST -> BlockFace.NORTH;
            default -> throw new IllegalArgumentException("Not a horizontal side: " + face);
        };
    }

    private static double distanceSquared(final BlockPosition from, final BlockPosition to) {
        final double dx = to.blockX() - from.blockX();
        final double dy = to.blockY() - from.blockY();
        final double dz = to.blockZ() - from.blockZ();
        return dx * dx + dy * dy + dz * dz;
    }

    /**
     * Visits the columns of a square around a point, the point first, then in a spiral going east,
     * south, west and north, one more column on every second side.
     */
    static void spiral(final int centerX, final int centerZ, final int radius, final ColumnVisitor visitor) {
        int x = centerX;
        int z = centerZ;
        visitor.visit(x, z);
        final int legs = 4 * radius;
        for (int leg = 0; leg <= legs; leg++) {
            final BlockFace towards = SPIRAL[leg % SPIRAL.length];
            // the last side stops one column short: the square is complete
            final int steps = leg / 2 + 1 - (leg == legs ? 1 : 0);
            for (int step = 0; step < steps; step++) {
                x += towards.dx();
                z += towards.dz();
                visitor.visit(x, z);
            }
        }
    }

    /**
     * Visits a column.
     */
    @FunctionalInterface
    interface ColumnVisitor {
        void visit(int x, int z);
    }

    /**
     * The closest spot found so far, the first found of those equally close.
     */
    private static final class Spot {

        private final BlockPosition around;
        private @Nullable BlockPosition position;
        private double distance = -1.0;

        private Spot(final BlockPosition around) {
            this.around = around;
        }

        void offer(final BlockPosition spot, final double spotDistance) {
            if (distance < 0.0 || spotDistance < distance) {
                position = spot;
                distance = spotDistance;
            }
        }

        boolean found() {
            return position != null;
        }

        BlockPosition position() {
            return position != null ? position : around;
        }
    }
}
