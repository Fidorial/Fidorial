package fr.euphyllia.fidorial.server.world.structure.layout;

import fr.euphyllia.fidorial.server.world.generation.random.LegacyRandom;
import fr.euphyllia.fidorial.server.world.structure.math.Box;
import fr.euphyllia.fidorial.server.world.structure.math.Direction;
import fr.euphyllia.fidorial.server.world.structure.place.StructurePiece;
import fr.euphyllia.fidorial.server.world.structure.worldgen.TerrainView;
import fr.fidorial.registry.TypedKey;
import fr.fidorial.registry.keys.BlockTypeKeys;
import fr.fidorial.world.block.BlockType;
import net.kyori.adventure.key.Key;
import org.jspecify.annotations.Nullable;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Set;

/**
 * {@code minecraft:mineshaft}: abandoned tunnels branching out of a room dug in the ground, under the sea level or, in
 * the badlands, up to the surface. Corridors lead out of the room, with crossings and stairs between them, until a
 * piece is eight pieces away from the room or 80 blocks from its corner.
 *
 * <p>The pieces are laid out from the start chunk alone, then dug chunk by chunk around what the terrain left there:
 * see {@link MineshaftPieces}.</p>
 */
public final class MineshaftLayout implements StructureLayout {

    /**
     * The height the room is laid out at, before the whole mineshaft is moved.
     */
    private static final int LAYOUT_Y = 50;
    /**
     * How many pieces may lead from the room to a piece, and how far its exit may be from the corner of the room.
     */
    private static final int MAX_DEPTH = 8;
    private static final int MAX_DISTANCE = 80;
    /**
     * How far under the sea level the top of a mineshaft stays at most.
     */
    private static final int SEA_MARGIN = 10;
    private static final Key BLOCKING_BIOMES = Key.key("mineshaft_blocking");

    private final Kind kind;

    public MineshaftLayout(final Kind kind) {
        this.kind = kind;
    }

    @Override
    public @Nullable Plan plan(final LayoutContext context, final int chunkX, final int chunkZ) {
        final Laid laid = lay(context, chunkX, chunkZ);
        if (laid == null) {
            return null;
        }
        final MineshaftPieces.Blocks blocks = MineshaftPieces.Blocks.resolve(context.validator(), kind,
                context.registry().biomeTag(BLOCKING_BIOMES));
        if (blocks == null) {
            return null;
        }
        final List<StructurePiece> placed = new ArrayList<>();
        final List<MineshaftPieces.Post> posts = new ArrayList<>();
        Box bounds = laid.pieces().getFirst().box();
        for (final MineshaftPieces.Shaft shaft : laid.pieces()) {
            final PieceFrame frame = new PieceFrame(shaft.box(), shaft.facing());
            placed.add(new DecorationPiece(shaft.box(), (target, terrain) -> shaft.dig(
                    new PieceCanvas(frame, target, terrain, blocks::isWood), blocks)));
            if (shaft instanceof final MineshaftPieces.Corridor corridor) {
                posts.addAll(corridor.posts());
            }
            bounds = bounds.union(shaft.box());
        }
        final List<MineshaftPieces.Post> allPosts = List.copyOf(posts);
        placed.add(new DecorationPiece(bounds,
                (target, terrain) -> MineshaftPieces.joinPosts(allPosts, target, blocks)));
        return new Plan(chunkX << 4, laid.y(), chunkZ << 4, placed);
    }

    /**
     * {@return the pieces of the mineshaft starting in a chunk, {@code null} if its biome does not have it}
     */
    @Nullable Laid lay(final LayoutContext context, final int chunkX, final int chunkZ) {
        final LegacyRandom random = context.random();
        // the first draw decided the frequency of the structure set: it is drawn again so that the next ones follow
        random.nextDouble();
        final GrownPieces<MineshaftPieces.Shaft> pieces = new GrownPieces<>();
        final MineshaftPieces.Room room = MineshaftPieces.Room.drawn(random, (chunkX << 4) + 2, LAYOUT_Y,
                (chunkZ << 4) + 2);
        pieces.add(room);
        new Growth(pieces, random, room.box()).fromRoom(room);
        final TerrainView terrain = context.terrain();
        final int dy = kind == Kind.MESA ? toSurface(pieces, terrain, random)
                : pieces.sinkBelowSeaLevel(terrain.seaLevel(), terrain.minY(), random, SEA_MARGIN);
        final int y = LAYOUT_Y + dy;
        if (!context.accepts((chunkX << 4) + 8, y, chunkZ << 4)) {
            return null;
        }
        return new Laid(y, pieces.pieces());
    }

    /**
     * A laid out mineshaft.
     *
     * @param y      the height of the room as it was laid out, once moved with the rest
     * @param pieces the pieces, in the order they are dug
     */
    record Laid(int y, List<MineshaftPieces.Shaft> pieces) {
    }

    /**
     * Moves the pieces so that their middle is at random between the sea level and the surface above it, or at the
     * sea level where the surface is lower.
     *
     * @return how far the pieces moved up
     */
    private static int toSurface(final GrownPieces<MineshaftPieces.Shaft> pieces, final TerrainView terrain,
                                 final LegacyRandom random) {
        final Box bounds = pieces.bounds();
        final int middleX = bounds.minX() + (bounds.maxX() - bounds.minX() + 1) / 2;
        final int middleY = bounds.minY() + (bounds.maxY() - bounds.minY() + 1) / 2;
        final int middleZ = bounds.minZ() + (bounds.maxZ() - bounds.minZ() + 1) / 2;
        final int surface = terrain.noiseSurface(middleX, middleZ);
        final int seaLevel = terrain.seaLevel();
        final int height = surface <= seaLevel ? seaLevel : random.nextIntBetweenInclusive(seaLevel, surface);
        final int dy = height - middleY;
        pieces.moveUp(dy);
        return dy;
    }

    /**
     * The wood a mineshaft is built of.
     */
    @SuppressWarnings("ImmutableEnumChecker") // typed keys are immutable records
    public enum Kind {
        NORMAL(BlockTypeKeys.OAK_PLANKS, BlockTypeKeys.OAK_LOG, BlockTypeKeys.OAK_FENCE),
        MESA(BlockTypeKeys.DARK_OAK_PLANKS, BlockTypeKeys.DARK_OAK_LOG, BlockTypeKeys.DARK_OAK_FENCE);

        private final TypedKey<BlockType> planks;
        private final TypedKey<BlockType> log;
        private final TypedKey<BlockType> fence;

        Kind(final TypedKey<BlockType> planks, final TypedKey<BlockType> log, final TypedKey<BlockType> fence) {
            this.planks = planks;
            this.log = log;
            this.fence = fence;
        }

        /**
         * {@return the kind named by {@code mineshaft_type}, the normal one for a name it does not know}
         */
        public static Kind byName(final String name) {
            return "mesa".equals(name.strip().toLowerCase(Locale.ROOT)) ? MESA : NORMAL;
        }

        TypedKey<BlockType> planks() {
            return planks;
        }

        TypedKey<BlockType> log() {
            return log;
        }

        TypedKey<BlockType> fence() {
            return fence;
        }
    }

    /**
     * Grows the pieces from the room: each piece tries the next ones at its exits as soon as it is added, so a branch
     * is grown to its end before the next one starts.
     */
    private static final class Growth {

        private static final Set<Direction> ALONG_Z = Set.of(Direction.NORTH, Direction.SOUTH);

        private final GrownPieces<MineshaftPieces.Shaft> pieces;
        private final LegacyRandom random;
        private final Box room;

        Growth(final GrownPieces<MineshaftPieces.Shaft> pieces, final LegacyRandom random, final Box room) {
            this.pieces = pieces;
            this.random = random;
            this.room = room;
        }

        /**
         * Grows the pieces from a piece just added.
         */
        void from(final MineshaftPieces.Shaft shaft) {
            switch (shaft) {
                case final MineshaftPieces.Room start -> fromRoom(start);
                case final MineshaftPieces.Corridor corridor -> fromCorridor(corridor);
                case final MineshaftPieces.Crossing crossing -> fromCrossing(crossing);
                case final MineshaftPieces.Stairs stairs -> fromStairs(stairs);
            }
        }

        /**
         * Opens the room on each of its sides, at random places along it and at random heights above its floor.
         */
        void fromRoom(final MineshaftPieces.Room start) {
            final Box box = start.box();
            final int width = box.maxX() - box.minX() + 1;
            final int depth = box.maxZ() - box.minZ() + 1;
            final int heights = Math.max(1, box.ySpan() - 4);
            for (int offset = 0; offset < width; offset += 4) {
                offset += random.nextInt(width);
                if (offset + 3 > width) {
                    break;
                }
                final int y = box.minY() + random.nextInt(heights) + 1;
                final MineshaftPieces.Shaft next = add(box.minX() + offset, y, box.minZ() - 1, Direction.NORTH, 0);
                if (next != null) {
                    final Box exit = next.box();
                    start.entrances().add(new Box(exit.minX(), exit.minY(), box.minZ(), exit.maxX(), exit.maxY(),
                            box.minZ() + 1));
                }
            }
            for (int offset = 0; offset < width; offset += 4) {
                offset += random.nextInt(width);
                if (offset + 3 > width) {
                    break;
                }
                final int y = box.minY() + random.nextInt(heights) + 1;
                final MineshaftPieces.Shaft next = add(box.minX() + offset, y, box.maxZ() + 1, Direction.SOUTH, 0);
                if (next != null) {
                    final Box exit = next.box();
                    start.entrances().add(new Box(exit.minX(), exit.minY(), box.maxZ() - 1, exit.maxX(), exit.maxY(),
                            box.maxZ()));
                }
            }
            for (int offset = 0; offset < depth; offset += 4) {
                offset += random.nextInt(depth);
                if (offset + 3 > depth) {
                    break;
                }
                final int y = box.minY() + random.nextInt(heights) + 1;
                final MineshaftPieces.Shaft next = add(box.minX() - 1, y, box.minZ() + offset, Direction.WEST, 0);
                if (next != null) {
                    final Box exit = next.box();
                    start.entrances().add(new Box(box.minX(), exit.minY(), exit.minZ(), box.minX() + 1, exit.maxY(),
                            exit.maxZ()));
                }
            }
            for (int offset = 0; offset < depth; offset += 4) {
                offset += random.nextInt(depth);
                if (offset + 3 > depth) {
                    break;
                }
                final int y = box.minY() + random.nextInt(heights) + 1;
                final MineshaftPieces.Shaft next = add(box.maxX() + 1, y, box.minZ() + offset, Direction.EAST, 0);
                if (next != null) {
                    final Box exit = next.box();
                    start.entrances().add(new Box(box.maxX() - 1, exit.minY(), exit.minZ(), box.maxX(), exit.maxY(),
                            exit.maxZ()));
                }
            }
        }

        /**
         * Leads on from the end of a corridor, straight on one time in two or else to one side, a block lower, level
         * or higher. Then, short of the deepest pieces, opens side passages at random along it.
         */
        private void fromCorridor(final MineshaftPieces.Corridor corridor) {
            final Box box = corridor.box();
            final int depth = corridor.depth();
            final int turn = random.nextInt(4);
            final Direction facing = corridor.facing();
            final Direction way = turn <= 1 ? facing : turn == 2 ? left(facing) : right(facing);
            final int y = box.minY() - 1 + random.nextInt(3);
            switch (facing) {
                case NORTH -> add(way == Direction.EAST ? box.maxX() + 1 : way == Direction.WEST ? box.minX() - 1
                        : box.minX(), y, way == Direction.NORTH ? box.minZ() - 1 : box.minZ(), way, depth);
                case SOUTH -> add(way == Direction.EAST ? box.maxX() + 1 : way == Direction.WEST ? box.minX() - 1
                        : box.minX(), y, way == Direction.SOUTH ? box.maxZ() + 1 : box.maxZ() - 3, way, depth);
                case WEST -> add(way == Direction.WEST ? box.minX() - 1 : box.minX(), y,
                        way == Direction.NORTH ? box.minZ() - 1 : way == Direction.SOUTH ? box.maxZ() + 1
                                : box.minZ(), way, depth);
                default -> add(way == Direction.EAST ? box.maxX() + 1 : box.maxX() - 3, y,
                        way == Direction.NORTH ? box.minZ() - 1 : way == Direction.SOUTH ? box.maxZ() + 1
                                : box.minZ(), way, depth);
            }
            if (depth >= MAX_DEPTH) {
                return;
            }
            if (ALONG_Z.contains(facing)) {
                for (int z = box.minZ() + 3; z + 3 <= box.maxZ(); z += 5) {
                    final int side = random.nextInt(5);
                    if (side == 0) {
                        add(box.minX() - 1, box.minY(), z, Direction.WEST, depth + 1);
                    } else if (side == 1) {
                        add(box.maxX() + 1, box.minY(), z, Direction.EAST, depth + 1);
                    }
                }
            } else {
                for (int x = box.minX() + 3; x + 3 <= box.maxX(); x += 5) {
                    final int side = random.nextInt(5);
                    if (side == 0) {
                        add(x, box.minY(), box.minZ() - 1, Direction.NORTH, depth + 1);
                    } else if (side == 1) {
                        add(x, box.minY(), box.maxZ() + 1, Direction.SOUTH, depth + 1);
                    }
                }
            }
        }

        /**
         * Leads on from a crossing in the three ways other than back, then, from the upper floor of a crossing of two
         * floors, in each of the four ways one time in two.
         */
        private void fromCrossing(final MineshaftPieces.Crossing crossing) {
            final Box box = crossing.box();
            final int depth = crossing.depth();
            switch (crossing.direction()) {
                case SOUTH -> {
                    add(box.minX() + 1, box.minY(), box.maxZ() + 1, Direction.SOUTH, depth);
                    add(box.minX() - 1, box.minY(), box.minZ() + 1, Direction.WEST, depth);
                    add(box.maxX() + 1, box.minY(), box.minZ() + 1, Direction.EAST, depth);
                }
                case WEST -> {
                    add(box.minX() + 1, box.minY(), box.minZ() - 1, Direction.NORTH, depth);
                    add(box.minX() + 1, box.minY(), box.maxZ() + 1, Direction.SOUTH, depth);
                    add(box.minX() - 1, box.minY(), box.minZ() + 1, Direction.WEST, depth);
                }
                case EAST -> {
                    add(box.minX() + 1, box.minY(), box.minZ() - 1, Direction.NORTH, depth);
                    add(box.minX() + 1, box.minY(), box.maxZ() + 1, Direction.SOUTH, depth);
                    add(box.maxX() + 1, box.minY(), box.minZ() + 1, Direction.EAST, depth);
                }
                default -> {
                    add(box.minX() + 1, box.minY(), box.minZ() - 1, Direction.NORTH, depth);
                    add(box.minX() - 1, box.minY(), box.minZ() + 1, Direction.WEST, depth);
                    add(box.maxX() + 1, box.minY(), box.minZ() + 1, Direction.EAST, depth);
                }
            }
            if (!crossing.twoFloors()) {
                return;
            }
            final int upper = box.minY() + 4;
            if (random.nextBoolean()) {
                add(box.minX() + 1, upper, box.minZ() - 1, Direction.NORTH, depth);
            }
            if (random.nextBoolean()) {
                add(box.minX() - 1, upper, box.minZ() + 1, Direction.WEST, depth);
            }
            if (random.nextBoolean()) {
                add(box.maxX() + 1, upper, box.minZ() + 1, Direction.EAST, depth);
            }
            if (random.nextBoolean()) {
                add(box.minX() + 1, upper, box.maxZ() + 1, Direction.SOUTH, depth);
            }
        }

        /**
         * Leads on straight from the bottom of stairs.
         */
        private void fromStairs(final MineshaftPieces.Stairs stairs) {
            final Box box = stairs.box();
            switch (stairs.facing()) {
                case SOUTH -> add(box.minX(), box.minY(), box.maxZ() + 1, Direction.SOUTH, stairs.depth());
                case WEST -> add(box.minX() - 1, box.minY(), box.minZ(), Direction.WEST, stairs.depth());
                case EAST -> add(box.maxX() + 1, box.minY(), box.minZ(), Direction.EAST, stairs.depth());
                default -> add(box.minX(), box.minY(), box.minZ() - 1, Direction.NORTH, stairs.depth());
            }
        }

        /**
         * Adds a piece at an exit and grows from it, unless the piece leading there is too deep or the exit too far
         * from the room.
         *
         * @param depth how many pieces lead to the piece the exit is in
         * @return the piece, {@code null} if none fits
         */
        private MineshaftPieces.@Nullable Shaft add(final int x, final int y, final int z, final Direction way,
                                                    final int depth) {
            if (depth > MAX_DEPTH) {
                return null;
            }
            if (Math.abs(x - room.minX()) > MAX_DISTANCE || Math.abs(z - room.minZ()) > MAX_DISTANCE) {
                return null;
            }
            final MineshaftPieces.Shaft next = next(x, y, z, way, depth + 1);
            if (next != null) {
                pieces.add(next);
                from(next);
            }
            return next;
        }

        /**
         * {@return the piece drawn for an exit: a crossing one time in five, stairs one time in ten, a corridor
         * otherwise; {@code null} if it meets a piece already there}
         */
        private MineshaftPieces.@Nullable Shaft next(final int x, final int y, final int z, final Direction way,
                                                     final int depth) {
            final int roll = random.nextInt(100);
            if (roll >= 80) {
                final Box box = crossingBox(x, y, z, way);
                return box == null ? null : new MineshaftPieces.Crossing(box, way, depth);
            }
            if (roll >= 70) {
                final Box box = stairsBox(x, y, z, way);
                return box == null ? null : new MineshaftPieces.Stairs(box, way, depth);
            }
            final Box box = corridorBox(x, y, z, way);
            if (box == null) {
                return null;
            }
            final boolean rails = random.nextInt(3) == 0;
            final boolean spiders = !rails && random.nextInt(23) == 0;
            final int length = ALONG_Z.contains(way) ? box.maxZ() - box.minZ() + 1 : box.maxX() - box.minX() + 1;
            return new MineshaftPieces.Corridor(box, way, depth, rails, spiders, length / 5);
        }

        /**
         * {@return the longest corridor that fits at an exit, of two to four sections drawn at random and shortened a
         * section at a time to one; {@code null} if not even one fits}
         */
        private @Nullable Box corridorBox(final int x, final int y, final int z, final Direction way) {
            for (int sections = random.nextInt(3) + 2; sections > 0; sections--) {
                final int length = sections * 5;
                final Box box = ahead(x, y, z, way, 3, 3, length, 0);
                if (pieces.fits(box)) {
                    return box;
                }
            }
            return null;
        }

        /**
         * {@return a crossing of one floor, or of two one time in four, at an exit; {@code null} if it does not fit}
         */
        private @Nullable Box crossingBox(final int x, final int y, final int z, final Direction way) {
            final int height = random.nextInt(4) == 0 ? 7 : 3;
            final Box box = ahead(x, y, z, way, 5, height, 5, 1);
            return pieces.fits(box) ? box : null;
        }

        /**
         * {@return stairs going down five blocks from an exit, {@code null} if they do not fit}
         */
        private @Nullable Box stairsBox(final int x, final int y, final int z, final Direction way) {
            final Box box = ahead(x, y, z, way, 3, 8, 9, 0).moved(0, -5, 0);
            return pieces.fits(box) ? box : null;
        }

        /**
         * {@return the box of a piece entered at a block going a way}: {@code width} across the way, starting
         * {@code shift} blocks to its left (west or north), and {@code length} along it from the block
         */
        private static Box ahead(final int x, final int y, final int z, final Direction way, final int width,
                                 final int height, final int length, final int shift) {
            final int top = y + height - 1;
            return switch (way) {
                case SOUTH -> new Box(x - shift, y, z, x - shift + width - 1, top, z + length - 1);
                case WEST -> new Box(x - length + 1, y, z - shift, x, top, z - shift + width - 1);
                case EAST -> new Box(x, y, z - shift, x + length - 1, top, z - shift + width - 1);
                default -> new Box(x - shift, y, z - length + 1, x - shift + width - 1, top, z);
            };
        }

        private static Direction left(final Direction facing) {
            return switch (facing) {
                case NORTH, SOUTH -> Direction.WEST;
                default -> Direction.NORTH;
            };
        }

        private static Direction right(final Direction facing) {
            return switch (facing) {
                case NORTH, SOUTH -> Direction.EAST;
                default -> Direction.SOUTH;
            };
        }
    }
}
