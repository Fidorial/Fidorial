package fr.euphyllia.fidorial.server.world.portal;

import fr.euphyllia.fidorial.server.codecs.BlockStateCodecs;
import fr.euphyllia.fidorial.server.entity.ai.BlockView;
import fr.euphyllia.fidorial.server.world.ServerWorld;
import fr.euphyllia.fidorial.server.world.chunk.BlockState;
import fr.fidorial.math.BlockPosition;
import fr.fidorial.world.BlockFace;
import fr.fidorial.world.block.BlockData;
import fr.fidorial.world.portal.PortalFrame;
import org.jspecify.annotations.Nullable;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.function.Predicate;

/**
 * Frames as a fixed grid of blocks, each character of its rows standing for what its {@code key}
 * tells: {@link fr.fidorial.world.portal.PortalType.Builder#pattern}.
 *
 * <p>A space stands for any block. A character whose cell is a portal cell is a block the portal
 * fills, whatever it holds before; any other names the blocks it may be, with the properties they
 * must have to belong to the frame, and those they must have for the frame to be complete.</p>
 *
 * <p>Laid flat, the rows run from north to south and their characters from west to east; upright,
 * the rows run from the top down and their characters from west to east, or, turned a quarter, from
 * north to south. With {@code rotate}, the pattern is also tried turned by every quarter around the
 * vertical axis. A turned pattern turns the directions and the axes the properties of its key
 * name.</p>
 *
 * @param rows            the rows of the pattern
 * @param key             what each character stands for
 * @param vertical        whether the pattern stands upright rather than flat
 * @param rotate          whether every quarter turn is tried
 * @param portal          the portal block put in the cells of the portal
 * @param portalBlocks    the portal blocks of the type
 * @param closesWithFrame whether the portal closes once its frame no longer stands
 */
record PatternShape(List<String> rows, Map<Character, Cell> key, boolean vertical, boolean rotate, BlockData portal,
                    Predicate<BlockState> portalBlocks, boolean closesWithFrame) implements PortalShape {

    /**
     * What a character of the pattern stands for.
     *
     * @param blocks     the blocks it may be, {@code null} for a cell of the portal
     * @param properties what a block must have to belong to the frame
     * @param complete   what a block must have for the frame to be complete
     */
    record Cell(@Nullable Predicate<BlockState> blocks, Map<String, String> properties, Map<String, String> complete) {

        Cell {
            properties = Map.copyOf(properties);
            complete = Map.copyOf(complete);
        }

        boolean isPortal() {
            return blocks == null;
        }
    }

    private static final BlockFace[] HORIZONTAL = {BlockFace.NORTH, BlockFace.EAST, BlockFace.SOUTH, BlockFace.WEST};

    PatternShape {
        rows = List.copyOf(rows);
        key = Map.copyOf(key);
    }

    @Override
    public @Nullable PortalFrame find(final BuiltPortalType type, final ServerWorld world, final BlockPosition position) {
        return search(type, world, position, false);
    }

    @Override
    public @Nullable PortalFrame findOpenable(final BuiltPortalType type, final ServerWorld world, final BlockPosition position) {
        return search(type, world, position, true);
    }

    @Override
    public @Nullable PortalFrame again(final BuiltPortalType type, final ServerWorld world, final PortalFrame frame) {
        if (!(frame instanceof final PatternPortal placed) || placed.interior().isEmpty()) {
            return null;
        }
        final BlockPosition first = placed.interior().getFirst();
        final Placement placement = new Placement(world);
        for (int row = 0; row < rows.size(); row++) {
            for (int column = 0; column < rows.get(row).length(); column++) {
                final PatternPortal found = placement.match(type, this, origin(first, placed.turn(), column, row), placed.turn());
                if (found != null && found.interior().equals(placed.interior())) {
                    return found;
                }
            }
        }
        return null;
    }

    /**
     * Only an empty block gives way quietly: anything else breaks, dropping what it drops.
     */
    @Override
    public boolean replacesQuietly(final BlockState inside) {
        return inside.isAir();
    }

    /**
     * The portal blocks of one pattern join along every side.
     */
    @Override
    public List<BlockFace> joinSides(final BlockState portal) {
        return List.of(BlockFace.values());
    }

    @Override
    public BlockData portalBlock(final PortalFrame frame, final BlockPosition position) {
        return frame instanceof final PatternPortal placed && placed.turn() != 0 ? turned(portal, placed.turn()) : portal;
    }

    @Override
    public boolean isFrameBlock(final BlockState state) {
        for (final Cell cell : key.values()) {
            if (cell.blocks() != null && cell.blocks().test(state)) {
                return true;
            }
        }
        return false;
    }

    @Override
    public boolean closes(final BuiltPortalType type, final ServerWorld world, final BlockPosition portal, final BlockState state,
                          final @Nullable BlockFace side, final BlockPosition changed) {
        if (!closesWithFrame) {
            return false;
        }
        final Placement placement = new Placement(world);
        for (final int turn : turns()) {
            for (int row = 0; row < rows.size(); row++) {
                for (int column = 0; column < rows.get(row).length(); column++) {
                    final PatternPortal found = placement.match(type, this, origin(portal, turn, column, row), turn);
                    if (found != null && found.interior().contains(portal) && found.isOpen()) {
                        return false;
                    }
                }
            }
        }
        // a portal is left open when a block its frame may be made of is not loaded
        return !placement.missed;
    }

    /**
     * The portal blocks within the size of the pattern, when the portal closes with its frame: a
     * block of the frame may lie away from every block of the portal.
     */
    @Override
    public List<BlockPosition> portalsHeldBy(final BuiltPortalType type, final ServerWorld world, final BlockPosition frame) {
        if (!closesWithFrame) {
            return List.of();
        }
        final int radius = reach() - 1;
        final List<BlockPosition> found = new ArrayList<>();
        for (int x = -radius; x <= radius; x++) {
            for (int y = -radius; y <= radius; y++) {
                for (int z = -radius; z <= radius; z++) {
                    final BlockState state = BlockView.blockAt(world, frame.blockX() + x, frame.blockY() + y, frame.blockZ() + z);
                    if (state != null && portalBlocks.test(state)) {
                        found.add(frame.offset(x, y, z));
                    }
                }
            }
        }
        return found;
    }

    @Override
    public int reach() {
        int width = 0;
        for (final String row : rows) {
            width = Math.max(width, row.length());
        }
        return Math.max(width, rows.size());
    }

    /**
     * {@return the first placement of the pattern holding a block}: one standing, or one that may
     * open, holding the block among its cells of the portal
     */
    private @Nullable PatternPortal search(final BuiltPortalType type, final ServerWorld world, final BlockPosition position,
                                           final boolean openable) {
        final Placement placement = new Placement(world);
        for (final int turn : turns()) {
            for (int row = 0; row < rows.size(); row++) {
                final String line = rows.get(row);
                for (int column = 0; column < line.length(); column++) {
                    final Cell cell = key.get(line.charAt(column));
                    if (openable && (cell == null || !cell.isPortal())) {
                        continue;
                    }
                    final PatternPortal found = placement.match(type, this, origin(position, turn, column, row), turn);
                    if (found != null && (!openable || found.isComplete() && !found.isOpen())) {
                        return found;
                    }
                }
            }
        }
        return null;
    }

    /**
     * {@return the quarter turns tried}: none for a flat pattern, a quarter more for an upright one,
     * every quarter with {@link #rotate}
     */
    private int[] turns() {
        if (rotate) {
            return new int[]{0, 1, 2, 3};
        }
        return vertical ? new int[]{0, 1} : new int[]{0};
    }

    /**
     * {@return where the first cell of the pattern lies}, for a cell of it to lie at a block
     */
    private BlockPosition origin(final BlockPosition at, final int turn, final int column, final int row) {
        final BlockFace columns = turn(BlockFace.EAST, turn);
        final BlockFace down = vertical ? BlockFace.DOWN : turn(BlockFace.SOUTH, turn);
        return at.offset(-columns.dx() * column - down.dx() * row, -columns.dy() * column - down.dy() * row,
                -columns.dz() * column - down.dz() * row);
    }

    /**
     * {@return where a cell of the pattern lies}
     */
    private BlockPosition cell(final BlockPosition origin, final int turn, final int column, final int row) {
        final BlockFace columns = turn(BlockFace.EAST, turn);
        final BlockFace down = vertical ? BlockFace.DOWN : turn(BlockFace.SOUTH, turn);
        return origin.offset(columns.dx() * column + down.dx() * row, columns.dy() * column + down.dy() * row,
                columns.dz() * column + down.dz() * row);
    }

    /**
     * {@return a horizontal side turned by quarters clockwise, seen from above}
     */
    private static BlockFace turn(final BlockFace face, final int quarters) {
        for (int i = 0; i < HORIZONTAL.length; i++) {
            if (HORIZONTAL[i] == face) {
                return HORIZONTAL[Math.floorMod(i + quarters, HORIZONTAL.length)];
            }
        }
        return face;
    }

    /**
     * {@return the name of a value of a property once the pattern turned}: a side turns, an axis
     * along X or Z swaps on every odd quarter, anything else stays
     */
    static String turned(final String value, final int quarters) {
        final String lower = value.toLowerCase(Locale.ROOT);
        for (int i = 0; i < HORIZONTAL.length; i++) {
            if (HORIZONTAL[i].name().toLowerCase(Locale.ROOT).equals(lower)) {
                return HORIZONTAL[Math.floorMod(i + quarters, HORIZONTAL.length)].name().toLowerCase(Locale.ROOT);
            }
        }
        if (quarters % 2 != 0 && ("x".equals(lower) || "z".equals(lower))) {
            return "x".equals(lower) ? "z" : "x";
        }
        return value;
    }

    private static Map<String, String> turned(final Map<String, String> properties, final int quarters) {
        if (quarters == 0 || properties.isEmpty()) {
            return properties;
        }
        final Map<String, String> turned = new HashMap<>(properties.size());
        properties.forEach((name, value) -> turned.put(name, turned(value, quarters)));
        return turned;
    }

    private static BlockData turned(final BlockData block, final int quarters) {
        return BlockStateCodecs.withNames(block, turned(BlockStateCodecs.names(block), quarters));
    }

    /**
     * Lays the pattern in a world, and remembers whether a block it looked at was not loaded.
     */
    private static final class Placement {

        private final ServerWorld world;
        private boolean missed;

        private Placement(final ServerWorld world) {
            this.world = world;
        }

        /**
         * {@return the frame the pattern makes laid from a corner}, {@code null} when the blocks do
         * not match it
         */
        @Nullable PatternPortal match(final BuiltPortalType type, final PatternShape shape, final BlockPosition origin,
                                      final int turn) {
            final List<BlockPosition> frame = new ArrayList<>();
            final List<BlockPosition> interior = new ArrayList<>();
            boolean open = true;
            boolean complete = true;
            for (int row = 0; row < shape.rows.size(); row++) {
                final String line = shape.rows.get(row);
                for (int column = 0; column < line.length(); column++) {
                    final Cell cell = shape.key.get(line.charAt(column));
                    if (cell == null) {
                        continue;
                    }
                    final BlockPosition at = shape.cell(origin, turn, column, row);
                    final BlockState state = BlockView.blockAt(world, at.blockX(), at.blockY(), at.blockZ());
                    if (state == null) {
                        missed = true;
                    }
                    if (cell.isPortal()) {
                        interior.add(at);
                        open &= state != null && shape.portalBlocks.test(state);
                        continue;
                    }
                    if (state == null || !cell.blocks().test(state) || !BlockStateCodecs.holds(state.data(), turned(cell.properties(), turn))) {
                        return null;
                    }
                    frame.add(at);
                    complete &= BlockStateCodecs.holds(state.data(), turned(cell.complete(), turn));
                }
            }
            return new PatternPortal(type, world, List.copyOf(frame), List.copyOf(interior), open, complete, turn);
        }
    }
}
