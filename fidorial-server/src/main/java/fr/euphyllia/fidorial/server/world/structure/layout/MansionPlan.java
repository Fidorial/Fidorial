package fr.euphyllia.fidorial.server.world.structure.layout;

import fr.euphyllia.fidorial.server.world.generation.random.LegacyRandom;
import fr.euphyllia.fidorial.server.world.structure.math.Direction;
import org.jspecify.annotations.Nullable;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Deque;
import java.util.List;

/**
 * The floor plan of a woodland mansion, on a grid of {@link #SIZE} by {@link #SIZE} cells of 8 blocks: which cells
 * are corridors or rooms on each floor, how the cells group into rooms and where their doors are.
 *
 * <p>The entrance hall takes the 2x2 cells from {@link #HALL}, its front door looking east at the porch. The first
 * two floors share the ground plan; a smaller top floor is reached by a stairs room of the second floor.</p>
 */
final class MansionPlan {

    static final int SIZE = 11;
    /**
     * The north-west cell of the entrance hall.
     */
    static final Cell HALL = new Cell(7, 4);

    // the house keeps to these cells: the north and south rows stay garden, the east columns are the porch yard
    private static final int MIN_X = 0;
    private static final int MAX_X = 8;
    private static final int MIN_Z = 2;
    private static final int MAX_Z = 8;

    /**
     * How long the corridors leaving the north and the south of the hall grow at least.
     */
    private static final int WING_LENGTH = 5;
    /**
     * How long the corridor behind the hall grows at least.
     */
    private static final int BACK_LENGTH = 2;
    /**
     * How much longer than its least length a corridor may grow, at random; also the most a branch grows.
     */
    private static final int EXTRA_LENGTH = 3;
    /**
     * The chance for a corridor to start a side branch, at each of its steps past the first.
     */
    private static final float BRANCH_CHANCE = 0.25F;
    /**
     * The chance for a corridor to try a turn before going on straight.
     */
    private static final float TURN_CHANCE = 0.35F;
    /**
     * The chance for a free room cell to start a 2x2 room.
     */
    private static final float TWO_BY_TWO_CHANCE = 0.3F;
    /**
     * The chance for a free room cell to start a 2x2 or else a 1x2 room; it is a 1x1 room otherwise.
     */
    private static final float ONE_BY_TWO_CHANCE = 0.75F;
    /**
     * How long the corridors of the top floor grow at least, on the first and the second side of the stairs.
     */
    private static final int TOP_LENGTH = 3;
    private static final int TOP_BACK_LENGTH = 2;
    /**
     * A top floor of fewer cells is left out.
     */
    private static final int MIN_TOP_CELLS = 4;

    enum Kind {
        OUTSIDE,
        CORRIDOR,
        ROOM,
        /**
         * The entrance hall on the first two floors, the top of the stairs on the top floor.
         */
        HALL;

        boolean house() {
            return this != OUTSIDE;
        }
    }

    enum Shape {
        ONE_BY_ONE,
        ONE_BY_TWO,
        TWO_BY_TWO,
        /**
         * The top of the stairs, on the top floor: its cells are built by the stairs room below.
         */
        LANDING
    }

    /**
     * A cell of the grid.
     */
    record Cell(int x, int z) {

        Cell relative(final Direction side) {
            return new Cell(x + side.stepX(), z + side.stepZ());
        }

        boolean inGrid() {
            return x >= 0 && z >= 0 && x < SIZE && z < SIZE;
        }

        boolean inHouseArea() {
            return x >= MIN_X && x <= MAX_X && z >= MIN_Z && z <= MAX_Z;
        }

        boolean isHall() {
            return x >= HALL.x && x <= HALL.x + 1 && z >= HALL.z && z <= HALL.z + 1;
        }
    }

    /**
     * A door of a room, on side {@code facing} of {@code cell}.
     *
     * @param front for a 1x2 room, whether the door is at its end rather than on its long side
     */
    record Door(Cell cell, Direction facing, boolean front) {
    }

    /**
     * A room. Its first cell is the door cell when it has a door.
     *
     * @param door   {@code null} for a secret room, which no corridor reaches
     * @param stairs whether it climbs to the top floor
     */
    record Room(Shape shape, List<Cell> cells, @Nullable Door door, boolean stairs) {

        Room {
            cells = List.copyOf(cells);
        }
    }

    /**
     * One floor.
     *
     * @param grid  the kind of each cell, by {@code [x][z]}
     * @param rooms the rooms of the floor
     * @param owner the room of each cell, {@code null} for none
     */
    record Floor(Kind[][] grid, List<Room> rooms, @Nullable Room[][] owner) {

        Kind kind(final Cell cell) {
            return cell.inGrid() ? grid[cell.x()][cell.z()] : Kind.OUTSIDE;
        }

        Kind kind(final int x, final int z) {
            return kind(new Cell(x, z));
        }

        @Nullable Room room(final Cell cell) {
            return cell.inGrid() ? owner[cell.x()][cell.z()] : null;
        }
    }

    private final List<Floor> floors;

    private MansionPlan(final List<Floor> floors) {
        this.floors = List.copyOf(floors);
    }

    /**
     * {@return the floors from the ground up: two, or three with a top floor}
     */
    List<Floor> floors() {
        return floors;
    }

    /**
     * {@return whether a cell is a hall cell that opens on the corridor on one side}: the east column of the hall
     * does, to the north and to the south
     */
    static boolean hallOpensTo(final Cell cell, final Direction side) {
        if (!cell.isHall() || cell.x() != HALL.x() + 1) {
            return false;
        }
        return cell.z() == HALL.z() ? side == Direction.NORTH : side == Direction.SOUTH;
    }

    static MansionPlan generate(final LegacyRandom random) {
        final Kind[][] ground = emptyGrid();
        for (int x = HALL.x(); x <= HALL.x() + 1; x++) {
            for (int z = HALL.z(); z <= HALL.z() + 1; z++) {
                ground[x][z] = Kind.HALL;
            }
        }
        // the hall opens on two corridors along its east column, and rooms close its other sides
        final Cell northEast = new Cell(HALL.x() + 1, HALL.z());
        final Cell southEast = new Cell(HALL.x() + 1, HALL.z() + 1);
        set(ground, northEast.relative(Direction.NORTH), Kind.CORRIDOR);
        set(ground, northEast.relative(Direction.NORTH).relative(Direction.NORTH), Kind.CORRIDOR);
        set(ground, southEast.relative(Direction.SOUTH), Kind.CORRIDOR);
        set(ground, southEast.relative(Direction.SOUTH).relative(Direction.SOUTH), Kind.CORRIDOR);
        set(ground, HALL.relative(Direction.NORTH), Kind.ROOM);
        set(ground, HALL.relative(Direction.WEST), Kind.ROOM);
        set(ground, HALL.relative(Direction.SOUTH).relative(Direction.WEST), Kind.ROOM);
        set(ground, HALL.relative(Direction.SOUTH).relative(Direction.SOUTH), Kind.ROOM);

        final boolean[][] houseArea = new boolean[SIZE][SIZE];
        for (int x = 0; x < SIZE; x++) {
            for (int z = 0; z < SIZE; z++) {
                houseArea[x][z] = new Cell(x, z).inHouseArea();
            }
        }
        growCorridor(ground, houseArea, random, new Cell(HALL.x(), HALL.z() - 2), Direction.WEST,
                WING_LENGTH + random.nextInt(EXTRA_LENGTH));
        growCorridor(ground, houseArea, random, new Cell(HALL.x(), HALL.z() + 3), Direction.WEST,
                WING_LENGTH + random.nextInt(EXTRA_LENGTH));
        growCorridor(ground, houseArea, random, new Cell(HALL.x() - 2, HALL.z()), Direction.WEST,
                BACK_LENGTH + random.nextInt(EXTRA_LENGTH));
        surroundWithRooms(ground);
        tidy(ground);

        final List<Floor> floors = new ArrayList<>(3);
        floors.add(furnish(ground, random));
        final Floor second = furnish(ground, random);
        floors.add(second);
        final Room stairs = pickStairs(second, random);
        if (stairs != null) {
            final Floor top = topFloor(ground, stairs, random);
            if (top != null) {
                floors.set(1, withStairs(second, stairs));
                floors.add(top);
            }
        }
        return new MansionPlan(floors);
    }

    /**
     * Grows a corridor from a cell, turning and branching at random, never running alongside another corridor so
     * that rooms fit between them.
     *
     * @param allowed the cells the corridor may take, by {@code [x][z]}
     */
    private static void growCorridor(final Kind[][] grid, final boolean[][] allowed, final LegacyRandom random,
                                     final Cell start, final Direction heading, final int length) {
        if (!canDig(grid, allowed, start, heading)) {
            return;
        }
        Cell cell = start;
        Direction direction = heading;
        set(grid, cell, Kind.CORRIDOR);
        for (int step = 1; step < length; step++) {
            if (step > 1 && random.nextFloat() < BRANCH_CHANCE) {
                final Direction side = random.nextBoolean() ? direction.clockwise() : direction.clockwise().opposite();
                growCorridor(grid, allowed, random, cell.relative(side), side, 1 + random.nextInt(EXTRA_LENGTH));
            }
            final List<Direction> choices = new ArrayList<>(4);
            choices.add(direction);
            if (random.nextFloat() < TURN_CHANCE) {
                choices.addFirst(random.nextBoolean() ? direction.clockwise() : direction.clockwise().opposite());
            }
            choices.add(direction.clockwise());
            choices.add(direction.clockwise().opposite());
            Direction next = null;
            for (final Direction choice : choices) {
                if (canDig(grid, allowed, cell.relative(choice), choice)) {
                    next = choice;
                    break;
                }
            }
            if (next == null) {
                return;
            }
            direction = next;
            cell = cell.relative(direction);
            set(grid, cell, Kind.CORRIDOR);
        }
    }

    /**
     * {@return whether a corridor may enter a cell going {@code direction}}: the cell is free, and no corridor is on
     * its sides nor ahead of it, corners included
     */
    private static boolean canDig(final Kind[][] grid, final boolean[][] allowed, final Cell cell,
                                  final Direction direction) {
        if (!cell.inGrid() || !allowed[cell.x()][cell.z()] || kind(grid, cell) != Kind.OUTSIDE) {
            return false;
        }
        final Direction left = direction.clockwise().opposite();
        final Direction right = direction.clockwise();
        final Cell ahead = cell.relative(direction);
        for (final Cell near : List.of(cell.relative(left), cell.relative(right), ahead, ahead.relative(left),
                ahead.relative(right))) {
            if (kind(grid, near) == Kind.CORRIDOR) {
                return false;
            }
        }
        return true;
    }

    /**
     * Makes rooms of the free cells of the house area next to a corridor, corners included.
     */
    private static void surroundWithRooms(final Kind[][] grid) {
        final List<Cell> rooms = new ArrayList<>();
        for (int x = MIN_X; x <= MAX_X; x++) {
            for (int z = MIN_Z; z <= MAX_Z; z++) {
                if (grid[x][z] == Kind.OUTSIDE && nearCorridor(grid, x, z)) {
                    rooms.add(new Cell(x, z));
                }
            }
        }
        for (final Cell cell : rooms) {
            set(grid, cell, Kind.ROOM);
        }
    }

    private static boolean nearCorridor(final Kind[][] grid, final int x, final int z) {
        for (int dx = -1; dx <= 1; dx++) {
            for (int dz = -1; dz <= 1; dz++) {
                if (kind(grid, new Cell(x + dx, z + dz)) == Kind.CORRIDOR) {
                    return true;
                }
            }
        }
        return false;
    }

    /**
     * Fills the holes of the footprint and the cells where two parts of it only touch by a corner, so that the outer
     * walls go around one plain shape.
     */
    private static void tidy(final Kind[][] grid) {
        boolean changed = true;
        while (changed) {
            changed = false;
            final boolean[][] outside = reachableFromEdge(grid);
            for (int x = MIN_X; x <= MAX_X; x++) {
                for (int z = MIN_Z; z <= MAX_Z; z++) {
                    if (!grid[x][z].house() && !outside[x][z]) {
                        grid[x][z] = Kind.ROOM;
                        changed = true;
                    }
                }
            }
            for (int x = 0; x < SIZE - 1; x++) {
                for (int z = 0; z < SIZE - 1; z++) {
                    final Cell pinch = cornerPinch(grid, x, z);
                    if (pinch != null && pinch.inHouseArea()) {
                        set(grid, pinch, Kind.ROOM);
                        changed = true;
                    }
                }
            }
        }
    }

    /**
     * {@return an empty cell of the 2x2 square at {@code x, z} when two house cells of it only touch by a corner,
     * the one of the house area if there is one, {@code null} when the square is fine}
     */
    private static @Nullable Cell cornerPinch(final Kind[][] grid, final int x, final int z) {
        final boolean northWest = grid[x][z].house();
        final boolean northEast = grid[x + 1][z].house();
        final boolean southWest = grid[x][z + 1].house();
        final boolean southEast = grid[x + 1][z + 1].house();
        final Cell first;
        final Cell second;
        if (northWest && southEast && !northEast && !southWest) {
            first = new Cell(x + 1, z);
            second = new Cell(x, z + 1);
        } else if (northEast && southWest && !northWest && !southEast) {
            first = new Cell(x, z);
            second = new Cell(x + 1, z + 1);
        } else {
            return null;
        }
        return first.inHouseArea() ? first : second;
    }

    /**
     * {@return the empty cells the edge of the grid reaches without crossing the house, by {@code [x][z]}}: the empty
     * cells it does not reach are holes in the house
     */
    private static boolean[][] reachableFromEdge(final Kind[][] grid) {
        final boolean[][] reached = new boolean[SIZE][SIZE];
        final Deque<Cell> queue = new ArrayDeque<>();
        for (int x = 0; x < SIZE; x++) {
            for (int z = 0; z < SIZE; z++) {
                if ((x == 0 || z == 0 || x == SIZE - 1 || z == SIZE - 1) && !grid[x][z].house()) {
                    reached[x][z] = true;
                    queue.add(new Cell(x, z));
                }
            }
        }
        for (Cell cell = queue.poll(); cell != null; cell = queue.poll()) {
            for (final Direction side : Direction.HORIZONTAL) {
                final Cell next = cell.relative(side);
                if (next.inGrid() && !reached[next.x()][next.z()] && !kind(grid, next).house()) {
                    reached[next.x()][next.z()] = true;
                    queue.add(next);
                }
            }
        }
        return reached;
    }

    /**
     * {@return a floor of the plan, its room cells grouped into rooms with their doors}
     */
    private static Floor furnish(final Kind[][] plan, final LegacyRandom random) {
        final Kind[][] grid = copy(plan);
        final @Nullable Room[][] owner = new Room[SIZE][SIZE];
        final List<Room> rooms = new ArrayList<>();
        final List<Cell> cells = new ArrayList<>();
        for (int x = 0; x < SIZE; x++) {
            for (int z = 0; z < SIZE; z++) {
                if (grid[x][z] == Kind.ROOM) {
                    cells.add(new Cell(x, z));
                }
            }
        }
        shuffle(cells, random);
        for (final Cell cell : cells) {
            if (owner[cell.x()][cell.z()] != null) {
                continue;
            }
            final float roll = random.nextFloat();
            List<Cell> group = null;
            if (roll < TWO_BY_TWO_CHANCE) {
                group = twoByTwo(grid, owner, cell, random);
            }
            if (group == null && roll < ONE_BY_TWO_CHANCE) {
                group = oneByTwo(grid, owner, cell, random);
            }
            if (group == null) {
                group = List.of(cell);
            }
            for (final Room room : withDoors(grid, group, random)) {
                rooms.add(room);
                for (final Cell member : room.cells()) {
                    owner[member.x()][member.z()] = room;
                }
            }
        }
        return new Floor(grid, rooms, owner);
    }

    private static @Nullable List<Cell> twoByTwo(final Kind[][] grid, final @Nullable Room[][] owner, final Cell cell,
                                                 final LegacyRandom random) {
        final List<List<Cell>> options = new ArrayList<>();
        for (int dx = -1; dx <= 0; dx++) {
            for (int dz = -1; dz <= 0; dz++) {
                final List<Cell> square = new ArrayList<>(4);
                boolean free = true;
                for (int i = 0; i <= 1; i++) {
                    for (int j = 0; j <= 1; j++) {
                        final Cell member = new Cell(cell.x() + dx + i, cell.z() + dz + j);
                        free &= freeRoomCell(grid, owner, member);
                        square.add(member);
                    }
                }
                if (free) {
                    options.add(square);
                }
            }
        }
        return options.isEmpty() ? null : options.get(random.nextInt(options.size()));
    }

    private static @Nullable List<Cell> oneByTwo(final Kind[][] grid, final @Nullable Room[][] owner, final Cell cell,
                                                 final LegacyRandom random) {
        final List<Cell> options = new ArrayList<>(4);
        for (final Direction side : Direction.HORIZONTAL) {
            if (freeRoomCell(grid, owner, cell.relative(side))) {
                options.add(cell.relative(side));
            }
        }
        return options.isEmpty() ? null : List.of(cell, options.get(random.nextInt(options.size())));
    }

    private static boolean freeRoomCell(final Kind[][] grid, final @Nullable Room[][] owner, final Cell cell) {
        return kind(grid, cell) == Kind.ROOM && owner[cell.x()][cell.z()] == null;
    }

    /**
     * {@return the rooms a group of cells becomes}: one room with a door on a corridor, a secret room when no corridor
     * reaches it, or smaller rooms when none of its doors suits the way its templates turn
     */
    private static List<Room> withDoors(final Kind[][] grid, final List<Cell> cells, final LegacyRandom random) {
        final Shape shape = switch (cells.size()) {
            case 1 -> Shape.ONE_BY_ONE;
            case 2 -> Shape.ONE_BY_TWO;
            default -> Shape.TWO_BY_TWO;
        };
        boolean reachable = false;
        final List<Door> doors = new ArrayList<>();
        for (final Cell cell : cells) {
            for (final Direction side : Direction.HORIZONTAL) {
                if (kind(grid, cell.relative(side)) == Kind.CORRIDOR) {
                    reachable = true;
                    final Door door = fit(shape, cells, new Door(cell, side, false));
                    if (door != null) {
                        doors.add(door);
                    }
                }
            }
        }
        if (!reachable) {
            return List.of(new Room(shape, cells, null, false));
        }
        if (!doors.isEmpty()) {
            final Door door = doors.get(random.nextInt(doors.size()));
            return List.of(new Room(shape, doorCellFirst(cells, door), door, false));
        }
        final List<Room> split = new ArrayList<>();
        if (shape == Shape.TWO_BY_TWO) {
            // two rooms of 1x2, side by side along a random axis
            final boolean alongX = random.nextBoolean();
            final Cell corner = minCorner(cells);
            final List<Cell> first = new ArrayList<>(2);
            final List<Cell> second = new ArrayList<>(2);
            for (final Cell cell : cells) {
                final boolean firstHalf = alongX ? cell.z() == corner.z() : cell.x() == corner.x();
                (firstHalf ? first : second).add(cell);
            }
            split.addAll(withDoors(grid, first, random));
            split.addAll(withDoors(grid, second, random));
        } else {
            for (final Cell cell : cells) {
                split.addAll(withDoors(grid, List.of(cell), random));
            }
        }
        return split;
    }

    /**
     * {@return the door as the templates can have it, or {@code null}}: the templates turn but are never mirrored,
     * so a door on a long side must be on the cell the room grows clockwise from
     */
    private static @Nullable Door fit(final Shape shape, final List<Cell> cells, final Door door) {
        final Cell cell = door.cell();
        final Direction growth = door.facing().clockwise();
        return switch (shape) {
            case ONE_BY_ONE -> door;
            case ONE_BY_TWO -> {
                final Cell other = cells.get(0).equals(cell) ? cells.get(1) : cells.get(0);
                if (other.equals(cell.relative(door.facing().opposite()))) {
                    yield new Door(cell, door.facing(), true);
                }
                yield other.equals(cell.relative(growth)) ? door : null;
            }
            case TWO_BY_TWO -> {
                final boolean grows = cells.contains(cell.relative(growth));
                yield grows && cells.contains(cell.relative(door.facing().opposite())) ? door : null;
            }
            case LANDING -> null;
        };
    }

    private static List<Cell> doorCellFirst(final List<Cell> cells, final Door door) {
        final List<Cell> ordered = new ArrayList<>(cells.size());
        ordered.add(door.cell());
        for (final Cell cell : cells) {
            if (!cell.equals(door.cell())) {
                ordered.add(cell);
            }
        }
        return ordered;
    }

    static Cell minCorner(final List<Cell> cells) {
        int minX = Integer.MAX_VALUE;
        int minZ = Integer.MAX_VALUE;
        for (final Cell cell : cells) {
            minX = Math.min(minX, cell.x());
            minZ = Math.min(minZ, cell.z());
        }
        return new Cell(minX, minZ);
    }

    /**
     * {@return a 1x2 room of the second floor that can climb to a top floor}: where the stairs come out must be a
     * corridor or a room, not the hall
     */
    private static @Nullable Room pickStairs(final Floor floor, final LegacyRandom random) {
        final List<Room> candidates = new ArrayList<>();
        for (final Room room : floor.rooms()) {
            if (room.shape() == Shape.ONE_BY_TWO && room.door() != null) {
                final Kind exit = floor.kind(stairsExit(room));
                if (exit.house() && exit != Kind.HALL) {
                    candidates.add(room);
                }
            }
        }
        return candidates.isEmpty() ? null : candidates.get(random.nextInt(candidates.size()));
    }

    /**
     * {@return the cell the stairs of a 1x2 room come out to on the floor above}: past its door cell, away from its
     * other cell
     */
    static Cell stairsExit(final Room room) {
        final Cell door = room.cells().get(0);
        final Cell other = room.cells().get(1);
        return new Cell(2 * door.x() - other.x(), 2 * door.z() - other.z());
    }

    private static Floor withStairs(final Floor floor, final Room stairs) {
        final Room climbing = new Room(stairs.shape(), stairs.cells(), stairs.door(), true);
        final List<Room> rooms = new ArrayList<>(floor.rooms());
        rooms.set(rooms.indexOf(stairs), climbing);
        final @Nullable Room[][] owner = new Room[SIZE][];
        for (int x = 0; x < SIZE; x++) {
            owner[x] = floor.owner()[x].clone();
        }
        for (final Cell cell : stairs.cells()) {
            owner[cell.x()][cell.z()] = climbing;
        }
        return new Floor(floor.grid(), rooms, owner);
    }

    /**
     * {@return the top floor around the stairs, {@code null} if it would be too small}
     */
    private static @Nullable Floor topFloor(final Kind[][] ground, final Room stairs, final LegacyRandom random) {
        final Cell door = stairs.cells().getFirst();
        final Cell exit = stairsExit(stairs);
        Direction out = Direction.NORTH;
        for (final Direction side : Direction.HORIZONTAL) {
            if (door.relative(side).equals(exit)) {
                out = side;
            }
        }
        // nothing behind the stairs, a row of rooms past the corridor they open on, one or two on the sides
        int minX = Math.min(Math.min(door.x(), exit.x()), stairs.cells().get(1).x());
        int minZ = Math.min(Math.min(door.z(), exit.z()), stairs.cells().get(1).z());
        int maxX = Math.max(Math.max(door.x(), exit.x()), stairs.cells().get(1).x());
        int maxZ = Math.max(Math.max(door.z(), exit.z()), stairs.cells().get(1).z());
        for (final Direction side : Direction.HORIZONTAL) {
            final int margin = side == out.opposite() ? 0 : side == out ? 1 : 1 + random.nextInt(2);
            switch (side) {
                case WEST -> minX = Math.max(MIN_X, minX - margin);
                case NORTH -> minZ = Math.max(MIN_Z, minZ - margin);
                case EAST -> maxX = Math.min(MAX_X, maxX + margin);
                default -> maxZ = Math.min(MAX_Z, maxZ + margin);
            }
        }

        final Kind[][] grid = emptyGrid();
        final boolean[][] allowed = new boolean[SIZE][SIZE];
        for (int x = minX; x <= maxX; x++) {
            for (int z = minZ; z <= maxZ; z++) {
                // the top floor stands on the floors below, never on the hall whose ceiling is open to the roof
                allowed[x][z] = ground[x][z].house() && ground[x][z] != Kind.HALL;
            }
        }
        for (final Cell cell : stairs.cells()) {
            set(grid, cell, Kind.HALL);
        }
        // the corridor leaves the stairs and runs both ways, so that the rooms of the floor have doors
        set(grid, exit, Kind.CORRIDOR);
        final Direction turn = random.nextBoolean() ? out.clockwise() : out.clockwise().opposite();
        growCorridor(grid, allowed, random, exit.relative(turn), turn, TOP_LENGTH + random.nextInt(EXTRA_LENGTH));
        growCorridor(grid, allowed, random, exit.relative(turn.opposite()), turn.opposite(),
                TOP_BACK_LENGTH + random.nextInt(EXTRA_LENGTH));
        int cells = 0;
        for (int x = 0; x < SIZE; x++) {
            for (int z = 0; z < SIZE; z++) {
                if (grid[x][z] == Kind.OUTSIDE && allowed[x][z]) {
                    grid[x][z] = Kind.ROOM;
                }
            }
        }
        tidyTop(grid, ground);
        for (int x = 0; x < SIZE; x++) {
            for (int z = 0; z < SIZE; z++) {
                cells += grid[x][z].house() ? 1 : 0;
            }
        }
        if (cells < MIN_TOP_CELLS) {
            return null;
        }
        final Floor furnished = furnish(grid, random);
        final Room landing = new Room(Shape.LANDING, stairs.cells(), new Door(door, out, false), false);
        final List<Room> rooms = new ArrayList<>(furnished.rooms());
        rooms.add(landing);
        for (final Cell cell : stairs.cells()) {
            furnished.owner()[cell.x()][cell.z()] = landing;
        }
        return new Floor(furnished.grid(), rooms, furnished.owner());
    }

    /**
     * Keeps the top floor one plain shape: of two rooms touching by a corner alone, one is dropped, and the holes
     * that floors below can hold are filled.
     */
    private static void tidyTop(final Kind[][] grid, final Kind[][] ground) {
        boolean changed = true;
        while (changed) {
            changed = false;
            for (int x = 0; x < SIZE - 1; x++) {
                for (int z = 0; z < SIZE - 1; z++) {
                    if (cornerPinch(grid, x, z) != null) {
                        // the pinch is between two diagonal cells: drop whichever is a plain room
                        final boolean westToEast = grid[x][z].house();
                        changed |= westToEast
                                ? dropRoom(grid, x, z) || dropRoom(grid, x + 1, z + 1)
                                : dropRoom(grid, x + 1, z) || dropRoom(grid, x, z + 1);
                    }
                }
            }
            final boolean[][] outside = reachableFromEdge(grid);
            for (int x = 0; x < SIZE; x++) {
                for (int z = 0; z < SIZE; z++) {
                    if (!grid[x][z].house() && !outside[x][z] && ground[x][z].house() && ground[x][z] != Kind.HALL) {
                        grid[x][z] = Kind.ROOM;
                        changed = true;
                    }
                }
            }
        }
    }

    private static boolean dropRoom(final Kind[][] grid, final int x, final int z) {
        if (grid[x][z] != Kind.ROOM) {
            return false;
        }
        grid[x][z] = Kind.OUTSIDE;
        return true;
    }

    private static Kind kind(final Kind[][] grid, final Cell cell) {
        return cell.inGrid() ? grid[cell.x()][cell.z()] : Kind.OUTSIDE;
    }

    private static void set(final Kind[][] grid, final Cell cell, final Kind kind) {
        grid[cell.x()][cell.z()] = kind;
    }

    private static Kind[][] emptyGrid() {
        final Kind[][] grid = new Kind[SIZE][SIZE];
        for (final Kind[] column : grid) {
            Arrays.fill(column, Kind.OUTSIDE);
        }
        return grid;
    }

    private static Kind[][] copy(final Kind[][] grid) {
        final Kind[][] copy = new Kind[SIZE][];
        for (int x = 0; x < SIZE; x++) {
            copy[x] = grid[x].clone();
        }
        return copy;
    }

    private static <T> void shuffle(final List<T> values, final LegacyRandom random) {
        for (int i = values.size() - 1; i > 0; i--) {
            Collections.swap(values, i, random.nextInt(i + 1));
        }
    }
}
