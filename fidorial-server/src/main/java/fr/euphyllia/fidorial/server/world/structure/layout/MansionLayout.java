package fr.euphyllia.fidorial.server.world.structure.layout;

import fr.euphyllia.fidorial.server.registry.keys.LootTableKeys;
import fr.euphyllia.fidorial.server.world.chunk.BlockState;
import fr.euphyllia.fidorial.server.world.generation.random.LegacyRandom;
import fr.euphyllia.fidorial.server.world.structure.BlockValidator;
import fr.euphyllia.fidorial.server.world.structure.StructureBlocks;
import fr.euphyllia.fidorial.server.world.structure.gen.TerrainClassifier;
import fr.euphyllia.fidorial.server.world.structure.layout.MansionPlan.Cell;
import fr.euphyllia.fidorial.server.world.structure.layout.MansionPlan.Door;
import fr.euphyllia.fidorial.server.world.structure.layout.MansionPlan.Floor;
import fr.euphyllia.fidorial.server.world.structure.layout.MansionPlan.Kind;
import fr.euphyllia.fidorial.server.world.structure.layout.MansionPlan.Room;
import fr.euphyllia.fidorial.server.world.structure.math.Box;
import fr.euphyllia.fidorial.server.world.structure.math.Direction;
import fr.euphyllia.fidorial.server.world.structure.math.Rotations;
import fr.euphyllia.fidorial.server.world.structure.place.StructurePiece;
import fr.euphyllia.fidorial.server.world.structure.processor.ProcessorList;
import fr.euphyllia.fidorial.server.world.structure.template.StructureTemplateImpl;
import fr.euphyllia.fidorial.server.world.structure.worldgen.TerrainView;
import fr.fidorial.registry.keys.BlockTypeKeys;
import fr.fidorial.world.structure.StructureRotation;
import net.kyori.adventure.key.Key;
import org.jspecify.annotations.Nullable;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;

/**
 * {@code minecraft:woodland_mansion}: a house drawn by {@link MansionPlan} and built from the {@code woodland_mansion}
 * templates of the data packs.
 *
 * <p>Each cell of the plan is {@link #CELL} blocks wide: 7 blocks of room, then the line its walls stand on. The cell
 * east of the hall's north-west one has its room corner at the start of the structure. The floors start 0, 8 and 19
 * blocks up; the first one is 8 blocks high, the others 11.</p>
 */
public final class MansionLayout implements StructureLayout {

    private static final int CELL = 8;
    private static final int[] FLOOR_Y = {0, 8, 19};
    /**
     * Where the roof slopes begin over the first two floors and over the top floor; the flat roof is 3 blocks above.
     */
    private static final int LOWER_ROOF_Y = 16;
    private static final int TOP_ROOF_Y = 27;
    /**
     * A mansion whose ground floor would be lower is left out.
     */
    private static final int MIN_FLOOR_Y = 60;
    /**
     * How deep the cobblestone under the ground floor goes at most to meet the terrain.
     */
    private static final int FOUNDATION_DEPTH = 64;
    private static final String CHEST_MARKER = "Chest";
    private static final Key ENTRANCE = Key.key("woodland_mansion/entrance");
    private static final Key WALL_FLAT = Key.key("woodland_mansion/wall_flat");
    private static final Key WALL_WINDOW = Key.key("woodland_mansion/wall_window");
    private static final Key WALL_CORNER = Key.key("woodland_mansion/wall_corner");
    private static final Key ROOF = Key.key("woodland_mansion/roof");
    private static final Key ROOF_FRONT = Key.key("woodland_mansion/roof_front");
    private static final Key ROOF_CORNER = Key.key("woodland_mansion/roof_corner");
    private static final Key ROOF_INNER_CORNER = Key.key("woodland_mansion/roof_inner_corner");
    private static final Key SMALL_WALL = Key.key("woodland_mansion/small_wall");
    private static final Key SMALL_WALL_CORNER = Key.key("woodland_mansion/small_wall_corner");
    private static final Key CORRIDOR_FLOOR = Key.key("woodland_mansion/corridor_floor");
    private static final Key CARPET_NORTH = Key.key("woodland_mansion/carpet_north");
    private static final Key CARPET_EAST = Key.key("woodland_mansion/carpet_east");
    private static final Key CARPET_SOUTH_1 = Key.key("woodland_mansion/carpet_south_1");
    private static final Key CARPET_SOUTH_2 = Key.key("woodland_mansion/carpet_south_2");
    private static final Key CARPET_WEST_1 = Key.key("woodland_mansion/carpet_west_1");
    private static final Key CARPET_WEST_2 = Key.key("woodland_mansion/carpet_west_2");
    private static final Key INDOORS_WALL_1 = Key.key("woodland_mansion/indoors_wall_1");
    private static final Key INDOORS_WALL_2 = Key.key("woodland_mansion/indoors_wall_2");
    private static final Key INDOORS_DOOR_1 = Key.key("woodland_mansion/indoors_door_1");
    private static final Key INDOORS_DOOR_2 = Key.key("woodland_mansion/indoors_door_2");
    private static final Key STAIRS_1X2_C = Key.key("woodland_mansion/1x2_c_stairs");
    private static final Key STAIRS_1X2_D = Key.key("woodland_mansion/1x2_d_stairs");
    /**
     * The rooms, each drawn in several numbered templates: {@code 1x1_a} stands for {@code 1x1_a1}, {@code 1x1_a2}...
     */
    private static final Key ROOM_1X1_A = Key.key("woodland_mansion/1x1_a");
    private static final Key ROOM_1X1_B = Key.key("woodland_mansion/1x1_b");
    private static final Key SECRET_1X1 = Key.key("woodland_mansion/1x1_as");
    private static final Key ROOM_1X2_A = Key.key("woodland_mansion/1x2_a");
    private static final Key ROOM_1X2_B = Key.key("woodland_mansion/1x2_b");
    private static final Key ROOM_1X2_C = Key.key("woodland_mansion/1x2_c");
    private static final Key ROOM_1X2_D = Key.key("woodland_mansion/1x2_d");
    private static final Key SECRET_1X2 = Key.key("woodland_mansion/1x2_s");
    private static final Key SECRET_1X2_UPPER = Key.key("woodland_mansion/1x2_se");
    private static final Key ROOM_2X2_A = Key.key("woodland_mansion/2x2_a");
    private static final Key ROOM_2X2_B = Key.key("woodland_mansion/2x2_b");
    private static final Key SECRET_2X2 = Key.key("woodland_mansion/2x2_s");

    @Override
    public @Nullable Plan plan(final LayoutContext context, final int chunkX, final int chunkZ) {
        final LegacyRandom random = context.random();
        final StructureRotation rotation = Layouts.rotation(random);
        final int startX = (chunkX << 4) + 7;
        final int startZ = (chunkZ << 4) + 7;
        if (!context.mayStandAt(startX, startZ)) {
            return null;
        }
        // the ground floor stands at the lowest of the corners of the hall
        final TerrainView terrain = context.terrain();
        int floorY = Integer.MAX_VALUE;
        for (final int[] corner : new int[][]{{0, 0}, {-5, 0}, {0, 5}, {-5, 5}}) {
            floorY = Math.min(floorY, terrain.worldSurface(startX + Rotations.x(rotation, corner[0], corner[1]),
                    startZ + Rotations.z(rotation, corner[0], corner[1])));
        }
        if (floorY < MIN_FLOOR_Y || !context.accepts(startX, floorY, startZ)) {
            return null;
        }
        final MansionPlan plan = MansionPlan.generate(random);
        final Builder builder = new Builder(context, random, rotation, startX, floorY, startZ);
        if (!builder.build(plan)) {
            return null;
        }
        return new Plan(startX, floorY, startZ, builder.pieces());
    }

    /**
     * {@return a handler turning the {@code ChestNorth}... markers into chests of the mansion loot, facing that way
     * once the piece is turned}
     */
    private static TemplatePiece.MarkerHandler chests(final BlockValidator validator, final StructureRotation turned) {
        return (marker, x, y, z, target, random) -> {
            if (!marker.metadata().startsWith(CHEST_MARKER) || !target.contains(x, y, z)) {
                return;
            }
            final String name = marker.metadata().substring(CHEST_MARKER.length()).toLowerCase(Locale.ROOT);
            final Direction facing = Direction.byName(name);
            final Direction turnedFacing = (facing == null || !facing.isHorizontal() ? Direction.NORTH : facing)
                    .rotate(turned);
            final BlockState chest = StructureBlocks.resolve(validator, BlockTypeKeys.CHEST,
                    Map.of("facing", turnedFacing.serializedName()));
            if (chest != null) {
                target.set(x, y, z, chest, Markers.lootData(LootTableKeys.CHESTS_WOODLAND_MANSION, random));
            }
        };
    }

    /**
     * Turns a plan into pieces, first in the frame of the plan (x east, z south from the start), then in the world.
     */
    private static final class Builder {

        private final LayoutContext context;
        private final LegacyRandom random;
        private final StructureRotation rotation;
        private final int startX;
        private final int startY;
        private final int startZ;
        private final List<StructurePiece> pieces = new ArrayList<>();
        private final Map<Key, List<StructureTemplateImpl>> variants = new HashMap<>();
        private @Nullable Box footprint;
        private boolean missing;

        Builder(final LayoutContext context, final LegacyRandom random, final StructureRotation rotation,
                final int startX, final int startY, final int startZ) {
            this.context = context;
            this.random = random;
            this.rotation = rotation;
            this.startX = startX;
            this.startY = startY;
            this.startZ = startZ;
        }

        List<StructurePiece> pieces() {
            return pieces;
        }

        /**
         * {@return whether every template the plan needs was found}
         */
        boolean build(final MansionPlan plan) {
            final List<Floor> floors = plan.floors();
            final Floor ground = floors.getFirst();
            final Floor top = floors.size() > 2 ? floors.get(2) : null;

            place(ENTRANCE, -9, 0, 0, StructureRotation.NONE);
            roof(ground, top, LOWER_ROOF_Y);
            if (top != null) {
                roof(top, null, TOP_ROOF_Y);
            }
            outerWalls(ground, FLOOR_Y[0], WALL_FLAT, true);
            outerWalls(ground, FLOOR_Y[1], WALL_WINDOW, true);
            if (top != null) {
                outerWalls(top, FLOOR_Y[2], WALL_WINDOW, false);
            }
            for (int index = 0; index < floors.size(); index++) {
                corridors(floors.get(index), index);
                rooms(floors.get(index), index);
            }
            foundation();
            return !missing;
        }

        private static int cellX(final Cell cell) {
            return (cell.x() - MansionPlan.HALL.x() - 1) * CELL;
        }

        private static int cellZ(final Cell cell) {
            return (cell.z() - MansionPlan.HALL.z()) * CELL;
        }

        private @Nullable StructureTemplateImpl template(final Key name) {
            final StructureTemplateImpl template = context.template(name);
            missing |= template == null;
            return template;
        }

        /**
         * {@return one of the numbered templates of a room the data packs provide, {@code 1x1_a1}, {@code 1x1_a2}...
         * for {@code 1x1_a}; the first one, reported as missing, if none does}
         */
        private @Nullable StructureTemplateImpl variant(final Key room) {
            final List<StructureTemplateImpl> found = variants.computeIfAbsent(room, key -> {
                final List<StructureTemplateImpl> list = new ArrayList<>();
                for (int i = 1; ; i++) {
                    final StructureTemplateImpl template = context.registry().templateIfProvided(numbered(key, i));
                    if (template == null) {
                        break;
                    }
                    list.add(template);
                }
                return list;
            });
            if (found.isEmpty()) {
                return template(numbered(room, 1));
            }
            return found.get(random.nextInt(found.size()));
        }

        private static Key numbered(final Key room, final int number) {
            return Key.key(room.namespace(), room.value() + number);
        }

        private void place(final Key name, final int x, final int y, final int z, final StructureRotation local) {
            final StructureTemplateImpl template = template(name);
            if (template != null) {
                add(template, x, y, z, local, false);
            }
        }

        /**
         * Adds a template placed at {@code x, y, z} of the frame of the plan, turned by {@code local} in it.
         *
         * @param chests whether its {@code Chest*} markers become chests of the mansion loot
         */
        private void add(final StructureTemplateImpl template, final int x, final int y, final int z,
                         final StructureRotation local, final boolean chests) {
            final StructureRotation turned = local.then(rotation);
            final int worldX = startX + Rotations.x(rotation, x, z);
            final int worldZ = startZ + Rotations.z(rotation, x, z);
            final TemplatePiece piece = new TemplatePiece(template, worldX, startY + y, worldZ, turned,
                    ProcessorList.EMPTY, true, chests ? chests(context.validator(), turned) : null);
            pieces.add(piece);
            if (y == 0) {
                footprint = footprint == null ? piece.box() : footprint.union(piece.box());
            }
        }

        /**
         * Adds a template so that its turned box starts at {@code minX, minZ} of the frame of the plan.
         */
        private void addAt(final @Nullable StructureTemplateImpl template, final int minX, final int y, final int minZ,
                           final StructureRotation local, final boolean chests) {
            if (template == null) {
                return;
            }
            final int[] origin = Layouts.originForMin(template, local, minX, minZ);
            add(template, origin[0], y, origin[1], local, chests);
        }

        private static StructureRotation turn(final Direction from, final Direction to) {
            final int quarterTurns = Direction.HORIZONTAL.indexOf(to) - Direction.HORIZONTAL.indexOf(from);
            return StructureRotation.ofQuarterTurns(quarterTurns);
        }

        /**
         * Walks around a floor with the house on its right, a wall on each side of a cell that faces outside and a
         * corner post where the walk turns outward. Pieces placed later win, so walls meeting at an inner corner end
         * on the wall walked last.
         *
         * @param skipHall whether the sides of the hall are left to the entrance, which has its own front
         */
        private void outerWalls(final Floor floor, final int y, final Key wall, final boolean skipHall) {
            final StructureTemplateImpl flat = template(wall);
            final StructureTemplateImpl corner = template(WALL_CORNER);
            // the walk starts on the north side of the first cell found that has one outside
            Cell start = null;
            for (int x = 0; x < MansionPlan.SIZE && start == null; x++) {
                for (int z = 0; z < MansionPlan.SIZE && start == null; z++) {
                    if (floor.kind(x, z).house() && !floor.kind(x, z - 1).house()) {
                        start = new Cell(x, z);
                    }
                }
            }
            if (start == null || flat == null || corner == null) {
                return;
            }
            Cell cell = start;
            Direction side = Direction.NORTH;
            int guard = MansionPlan.SIZE * MansionPlan.SIZE * 4;
            do {
                if (!(skipHall && floor.kind(cell) == Kind.HALL)) {
                    wallPiece(flat, cell, side, y);
                }
                final Direction walk = side.clockwise();
                final Cell ahead = cell.relative(walk);
                if (!floor.kind(ahead).house()) {
                    cornerPost(corner, cell, side, walk, y);
                    side = walk;
                } else if (floor.kind(ahead.relative(side)).house()) {
                    cell = ahead.relative(side);
                    side = walk.opposite();
                } else {
                    cell = ahead;
                }
            } while ((!cell.equals(start) || side != Direction.NORTH) && --guard > 0);
        }

        /**
         * Places a wall template along a side of a cell: its x towards the outside, its 8 blocks along the room and
         * the line ahead in the walk.
         */
        private void wallPiece(final StructureTemplateImpl template, final Cell cell, final Direction side,
                               final int y) {
            final int ox = cellX(cell);
            final int oz = cellZ(cell);
            final int[] origin = switch (side) {
                case EAST -> new int[]{ox + 7, oz};
                case SOUTH -> new int[]{ox + 6, oz + 7};
                case WEST -> new int[]{ox - 1, oz + 6};
                default -> new int[]{ox, oz - 1};
            };
            add(template, origin[0], y, origin[1], turn(Direction.EAST, side), false);
        }

        /**
         * Places the post of an outer corner of a cell, on the lines of its two outer sides and the blocks outside.
         */
        private void cornerPost(final StructureTemplateImpl template, final Cell cell, final Direction a,
                                final Direction b, final int y) {
            final int minX = lineAndOutside(cellX(cell), a.stepX() != 0 ? a : b);
            final int minZ = lineAndOutside(cellZ(cell), a.stepZ() != 0 ? a : b);
            // the post is the 2x2 column at x 7-8 of the template
            add(template, minX - 7, y, minZ, StructureRotation.NONE, false);
        }

        /**
         * {@return the lower of the two coordinates of a cell's wall line on side {@code side} and of the block
         * outside it}
         */
        private static int lineAndOutside(final int origin, final Direction side) {
            return side.stepX() + side.stepZ() > 0 ? origin + 7 : origin - 2;
        }

        /**
         * Puts the roof on the cells of a floor that nothing stands on: a flat roof over each cell, its sloped edges
         * and corners, and short walls where the top floor rises from the edge of the floor below.
         *
         * @param above the floor standing on part of this one, {@code null} for none
         * @param y     where the slopes begin, the flat roof is 3 blocks above
         */
        private void roof(final Floor floor, final @Nullable Floor above, final int y) {
            final StructureTemplateImpl flat = template(ROOF);
            final StructureTemplateImpl front = template(ROOF_FRONT);
            final StructureTemplateImpl outer = template(ROOF_CORNER);
            final StructureTemplateImpl inner = template(ROOF_INNER_CORNER);
            if (flat == null || front == null || outer == null || inner == null) {
                return;
            }
            for (int x = 0; x < MansionPlan.SIZE; x++) {
                for (int z = 0; z < MansionPlan.SIZE; z++) {
                    final Cell cell = new Cell(x, z);
                    if (!roofed(floor, above, cell)) {
                        continue;
                    }
                    final int ox = cellX(cell);
                    final int oz = cellZ(cell);
                    add(flat, ox, y + 3, oz, StructureRotation.NONE, false);
                    for (final Direction side : Direction.HORIZONTAL) {
                        if (floor.kind(cell.relative(side)).house()) {
                            continue;
                        }
                        final int[] origin = switch (side) {
                            case EAST -> new int[]{ox + 6, oz};
                            case SOUTH -> new int[]{ox + 6, oz + 6};
                            case WEST -> new int[]{ox, oz + 7};
                            default -> new int[]{ox - 1, oz};
                        };
                        add(front, origin[0], y, origin[1], turn(Direction.EAST, side), false);
                        final Direction next = side.clockwise();
                        if (!floor.kind(cell.relative(next)).house()) {
                            corner(outer, ox, oz, side, next, y, false);
                        }
                    }
                }
            }
            // inner corners, seen from the outside cell they wrap
            for (int x = -1; x <= MansionPlan.SIZE; x++) {
                for (int z = -1; z <= MansionPlan.SIZE; z++) {
                    final Cell cell = new Cell(x, z);
                    if (floor.kind(cell).house()) {
                        continue;
                    }
                    for (final Direction a : Direction.HORIZONTAL) {
                        final Direction b = a.clockwise();
                        if (roofed(floor, above, cell.relative(a)) && roofed(floor, above, cell.relative(b))
                                && floor.kind(cell.relative(a).relative(b)).house()) {
                            corner(inner, cellX(cell), cellZ(cell), a.opposite(), b.opposite(), y, true);
                        }
                    }
                }
            }
            if (above != null) {
                shortWalls(floor, above, y);
            }
        }

        private static boolean roofed(final Floor floor, final @Nullable Floor above, final Cell cell) {
            return floor.kind(cell).house() && (above == null || !above.kind(cell).house());
        }

        /**
         * Places a 4x4 roof corner at a corner of a cell: one block inside each wall line, two beyond it.
         *
         * @param a      the first side of the corner, as seen from the cell whose origin is given
         * @param b      the second side, clockwise from {@code a} or not
         * @param inward whether {@code a} and {@code b} point into the cell, for an inner corner seen from outside
         */
        private void corner(final StructureTemplateImpl template, final int ox, final int oz, final Direction a,
                            final Direction b, final int y, final boolean inward) {
            final int minX = roofSpan(ox, a.stepX() != 0 ? a : b, inward);
            final int minZ = roofSpan(oz, a.stepZ() != 0 ? a : b, inward);
            // the outer corner slopes down to its +x and +z, the inner one to its +x and -z
            final Direction first = b == a.clockwise() ? a : b;
            final Direction second = first == a ? b : a;
            addAt(template, minX, y, minZ, turn(Direction.EAST, inward ? second : first), false);
        }

        /**
         * {@return the lowest coordinate of a 4 blocks span across a wall line: 1 inside, the line, 2 outside}
         *
         * @param inward whether {@code side} points from the outside to the house rather than the other way
         */
        private static int roofSpan(final int origin, final Direction side, final boolean inward) {
            final boolean positive = side.stepX() + side.stepZ() > 0;
            if (!inward) {
                return positive ? origin + 6 : origin - 3;
            }
            // seen from the outside cell, the direction points from the house into it: one block on the house side
            // of the line, two in the cell
            return positive ? origin - 2 : origin + 5;
        }

        /**
         * Places short walls under the edge of the top floor where it rises from the outer wall of the floor below,
         * up to where the top floor walls begin.
         */
        private void shortWalls(final Floor floor, final Floor above, final int y) {
            final StructureTemplateImpl wall = template(SMALL_WALL);
            final StructureTemplateImpl post = template(SMALL_WALL_CORNER);
            if (wall == null || post == null) {
                return;
            }
            for (int x = 0; x < MansionPlan.SIZE; x++) {
                for (int z = 0; z < MansionPlan.SIZE; z++) {
                    final Cell cell = new Cell(x, z);
                    if (!above.kind(cell).house()) {
                        continue;
                    }
                    for (final Direction side : Direction.HORIZONTAL) {
                        if (floor.kind(cell.relative(side)).house()) {
                            continue;
                        }
                        wallPiece(wall, cell, side, y);
                        final Direction next = side.clockwise();
                        if (!floor.kind(cell.relative(next)).house()) {
                            final int minX = lineAndOutside(cellX(cell), side.stepX() != 0 ? side : next);
                            final int minZ = lineAndOutside(cellZ(cell), side.stepZ() != 0 ? side : next);
                            add(post, minX, y, minZ, StructureRotation.NONE, false);
                        }
                    }
                }
            }
        }

        private void corridors(final Floor floor, final int index) {
            final StructureTemplateImpl ground = template(CORRIDOR_FLOOR);
            final StructureTemplateImpl north = template(CARPET_NORTH);
            final StructureTemplateImpl east = template(CARPET_EAST);
            final StructureTemplateImpl south = template(index == 0 ? CARPET_SOUTH_1 : CARPET_SOUTH_2);
            final StructureTemplateImpl west = template(index == 0 ? CARPET_WEST_1 : CARPET_WEST_2);
            if (ground == null || north == null || east == null || south == null || west == null) {
                return;
            }
            final int y = FLOOR_Y[index];
            for (int x = 0; x < MansionPlan.SIZE; x++) {
                for (int z = 0; z < MansionPlan.SIZE; z++) {
                    final Cell cell = new Cell(x, z);
                    if (floor.kind(cell) != Kind.CORRIDOR) {
                        continue;
                    }
                    final int ox = cellX(cell);
                    final int oz = cellZ(cell);
                    add(ground, ox, y, oz, StructureRotation.NONE, false);
                    if (opens(floor, index, cell, Direction.NORTH)) {
                        add(north, ox + 1, y + 1, oz, StructureRotation.NONE, false);
                    }
                    if (opens(floor, index, cell, Direction.EAST)) {
                        add(east, ox + 5, y + 1, oz + 1, StructureRotation.NONE, false);
                    }
                    // the south and west carpets also frame the opening, on the line between the cells
                    if (opens(floor, index, cell, Direction.SOUTH)) {
                        add(south, ox - 1, y, oz + 5, StructureRotation.NONE, false);
                    }
                    if (opens(floor, index, cell, Direction.WEST)) {
                        add(west, ox - 1, y, oz - 1, StructureRotation.NONE, false);
                    }
                }
            }
        }

        /**
         * {@return whether a corridor runs on into the cell on one side}: another corridor, or the hall where it
         * opens
         */
        private static boolean opens(final Floor floor, final int index, final Cell cell, final Direction side) {
            final Cell next = cell.relative(side);
            return floor.kind(next) == Kind.CORRIDOR || (index < 2 && MansionPlan.hallOpensTo(next, side.opposite()));
        }

        private void rooms(final Floor floor, final int index) {
            final Key wall = index == 0 ? INDOORS_WALL_1 : INDOORS_WALL_2;
            final Key door = index == 0 ? INDOORS_DOOR_1 : INDOORS_DOOR_2;
            final int y = FLOOR_Y[index];
            for (final Room room : floor.rooms()) {
                final Door entry = room.door();
                for (final Cell cell : room.cells()) {
                    for (final Direction side : Direction.HORIZONTAL) {
                        // walls towards the corridors, and towards the other rooms on two sides only so that each
                        // wall between rooms is placed once
                        final Cell next = cell.relative(side);
                        final Kind kind = floor.kind(next);
                        final boolean towardsCorridor = kind == Kind.CORRIDOR;
                        final boolean towardsOtherRoom = kind.house() && floor.room(next) != room
                                && (side == Direction.WEST || side == Direction.SOUTH);
                        if (!towardsCorridor && !towardsOtherRoom) {
                            continue;
                        }
                        final boolean isDoor = entry != null && entry.cell().equals(cell) && entry.facing() == side;
                        indoorWall(isDoor ? door : wall, cell, side, y);
                    }
                }
                roomTemplate(room, index, y);
            }
        }

        private void indoorWall(final Key name, final Cell cell, final Direction side, final int y) {
            final int ox = cellX(cell);
            final int oz = cellZ(cell);
            switch (side) {
                case WEST -> place(name, ox - 1, y, oz, StructureRotation.NONE);
                case EAST -> place(name, ox + 7, y, oz, StructureRotation.NONE);
                case SOUTH -> place(name, ox + 6, y, oz + 7, StructureRotation.CLOCKWISE_90);
                default -> place(name, ox + 6, y, oz - 1, StructureRotation.CLOCKWISE_90);
            }
        }

        /**
         * Places the template of a room. The templates have their door looking east, or south at the end of a 1x2
         * room; a secret room is turned by its shape alone.
         */
        private void roomTemplate(final Room room, final int index, final int y) {
            final boolean ground = index == 0;
            final Cell min = MansionPlan.minCorner(room.cells());
            final int minX = cellX(min);
            final int minZ = cellZ(min);
            final Door door = room.door();
            switch (room.shape()) {
                case LANDING -> {
                    // built by the stairs room of the floor below
                }
                case ONE_BY_ONE -> {
                    if (door == null) {
                        addAt(variant(SECRET_1X1), minX, y, minZ, StructureRotation.NONE, true);
                    } else {
                        addAt(variant(ground ? ROOM_1X1_A : ROOM_1X1_B), minX, y, minZ,
                                turn(Direction.EAST, door.facing()), true);
                    }
                }
                case ONE_BY_TWO -> {
                    if (door == null) {
                        final boolean alongX = room.cells().get(0).z() == room.cells().get(1).z();
                        addAt(variant(ground ? SECRET_1X2 : SECRET_1X2_UPPER), minX, y, minZ,
                                alongX ? StructureRotation.CLOCKWISE_90 : StructureRotation.NONE, true);
                    } else if (door.front()) {
                        final StructureTemplateImpl template = room.stairs()
                                ? template(STAIRS_1X2_D)
                                : variant(ground ? ROOM_1X2_B : ROOM_1X2_D);
                        addAt(template, minX, y, minZ, turn(Direction.SOUTH, door.facing()), true);
                    } else {
                        final StructureTemplateImpl template = room.stairs()
                                ? template(STAIRS_1X2_C)
                                : variant(ground ? ROOM_1X2_A : ROOM_1X2_C);
                        addAt(template, minX, y, minZ, turn(Direction.EAST, door.facing()), true);
                    }
                }
                case TWO_BY_TWO -> {
                    if (door == null) {
                        addAt(variant(SECRET_2X2), minX, y, minZ, StructureRotation.NONE, true);
                    } else {
                        addAt(variant(ground ? ROOM_2X2_A : ROOM_2X2_B), minX, y, minZ,
                                turn(Direction.EAST, door.facing()), true);
                    }
                }
            }
        }

        /**
         * Fills with cobblestone the air and water below the ground floor, down to the terrain.
         */
        private void foundation() {
            final Box box = footprint;
            final BlockState cobblestone = StructureBlocks.resolve(context.validator(), BlockTypeKeys.COBBLESTONE,
                    Map.of());
            if (box == null || cobblestone == null) {
                return;
            }
            final int floorY = startY;
            final Box reach = new Box(box.minX(), floorY - FOUNDATION_DEPTH, box.minZ(), box.maxX(), floorY,
                    box.maxZ());
            pieces.add(new DecorationPiece(reach, (target, terrain) -> {
                final int minX = Math.max(reach.minX(), target.minX());
                final int maxX = Math.min(reach.maxX(), target.maxX());
                final int minZ = Math.max(reach.minZ(), target.minZ());
                final int maxZ = Math.min(reach.maxZ(), target.maxZ());
                for (int x = minX; x <= maxX; x++) {
                    for (int z = minZ; z <= maxZ; z++) {
                        if (target.get(x, floorY, z).isAir()) {
                            continue;
                        }
                        for (int y = floorY - 1; y > floorY - FOUNDATION_DEPTH && target.contains(x, y, z); y--) {
                            if (TerrainClassifier.isGround(target.get(x, y, z))) {
                                break;
                            }
                            target.set(x, y, z, cobblestone, null);
                        }
                    }
                }
            }));
        }
    }
}
