package fr.euphyllia.fidorial.server.world.portal;

import fr.euphyllia.fidorial.server.codecs.BlockStateCodecs;
import fr.euphyllia.fidorial.server.entity.ai.BlockView;
import fr.euphyllia.fidorial.server.world.ServerWorld;
import fr.euphyllia.fidorial.server.world.chunk.BlockState;
import fr.fidorial.math.BlockPosition;
import fr.fidorial.world.BlockFace;
import fr.fidorial.world.block.BlockData;
import fr.fidorial.world.block.data.Orientable;
import fr.fidorial.world.portal.PortalFrame;
import org.jspecify.annotations.Nullable;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.function.Predicate;

/**
 * Frames as upright rectangles of any size within bounds, standing along X or along Z, edged on their
 * four sides by frame blocks, their corners left free: {@link fr.fidorial.world.portal.PortalType.Builder#frame}.
 *
 * <p>The inside of a frame holds only {@code replaceable} blocks or portal blocks of its type; it
 * opens when it holds no portal block, filled with the portal block of the way it stands. With
 * {@code closesWithFrame}, the portal closes once a block of its frame breaks.</p>
 *
 * @param frame           the blocks that may edge a frame
 * @param replaceable     the blocks the inside may hold besides portal blocks
 * @param portalBlocks    the portal blocks of the type
 * @param minWidth        the narrowest the inside may be
 * @param maxWidth        the widest the inside may be
 * @param minHeight       the lowest the inside may be
 * @param maxHeight       the highest the inside may be
 * @param fill            the portal blocks put inside
 * @param closesWithFrame whether the portal closes once its frame no longer stands
 */
record FrameShape(Predicate<BlockState> frame, Predicate<BlockState> replaceable, Predicate<BlockState> portalBlocks,
                  int minWidth, int maxWidth, int minHeight, int maxHeight, Fill fill,
                  boolean closesWithFrame) implements PortalShape {

    /**
     * The portal blocks a frame opens with, one for each way it may stand.
     *
     * @param alongX the portal block of a frame standing along X
     * @param alongZ the portal block of a frame standing along Z
     * @param tellsZ what a portal block standing along Z has that one standing along X has not: the
     *               values its properties differ in, by name, when both are of one block
     */
    record Fill(BlockData alongX, BlockData alongZ, Map<String, String> tellsZ) {

        Fill {
            tellsZ = Map.copyOf(tellsZ);
        }

        static Fill of(final BlockData alongX, final BlockData alongZ) {
            final Map<String, String> tellsZ = new HashMap<>();
            if (alongX.key().equals(alongZ.key())) {
                final Map<String, String> x = BlockStateCodecs.names(alongX);
                BlockStateCodecs.names(alongZ).forEach((name, value) -> {
                    if (!value.equals(x.get(name))) {
                        tellsZ.put(name, value);
                    }
                });
            }
            return new Fill(alongX, alongZ, tellsZ);
        }

        /**
         * {@return {@code true} if the portal block is the same whatever way the frame stands}
         */
        boolean isOneWay() {
            return alongX.equals(alongZ);
        }

        /**
         * {@return the portal block of a frame standing along an axis}
         */
        BlockData along(final Orientable.Axis axis) {
            return axis == Orientable.Axis.Z ? alongZ : alongX;
        }

        /**
         * {@return the axis a portal block stands along}, {@link Orientable.Axis#X} when it tells none
         */
        Orientable.Axis axisOf(final BlockData block) {
            if (isOneWay()) {
                return Orientable.Axis.X;
            }
            if (!alongX.key().equals(alongZ.key())) {
                return block.key().equals(alongZ.key()) ? Orientable.Axis.Z : Orientable.Axis.X;
            }
            return block.key().equals(alongZ.key()) && BlockStateCodecs.holds(block, tellsZ) ? Orientable.Axis.Z : Orientable.Axis.X;
        }
    }

    @Override
    public @Nullable PortalFrame find(final BuiltPortalType type, final ServerWorld world, final BlockPosition position) {
        final FramePortal along = findAny(type, world, position, Orientable.Axis.X);
        if (along.isValid()) {
            return along;
        }
        final FramePortal across = findAny(type, world, position, Orientable.Axis.Z);
        return across.isValid() ? across : null;
    }

    @Override
    public @Nullable PortalFrame findOpenable(final BuiltPortalType type, final ServerWorld world, final BlockPosition position) {
        final FramePortal along = findAny(type, world, position, Orientable.Axis.X);
        if (along.isValid() && along.portalBlockCount() == 0) {
            return along;
        }
        final FramePortal across = findAny(type, world, position, Orientable.Axis.Z);
        return across.isValid() && across.portalBlockCount() == 0 ? across : null;
    }

    @Override
    public @Nullable PortalFrame again(final BuiltPortalType type, final ServerWorld world, final PortalFrame frame) {
        if (!(frame instanceof final FramePortal rectangle)) {
            return null;
        }
        final FramePortal current = findAny(type, world, rectangle.minCorner(), rectangle.axis());
        return current.isValid() && current.minCorner().equals(rectangle.minCorner()) && current.width() == rectangle.width()
                && current.height() == rectangle.height() ? current : null;
    }

    /**
     * Every block an empty frame may hold gives way quietly: it takes no room.
     */
    @Override
    public boolean replacesQuietly(final BlockState inside) {
        return replaceable.test(inside);
    }

    /**
     * The portal blocks of one frame join along its axis, and up and down; along every side when
     * they tell no axis.
     */
    @Override
    public List<BlockFace> joinSides(final BlockState portal) {
        if (fill.isOneWay()) {
            return List.of(BlockFace.values());
        }
        return axisOf(portal) == Orientable.Axis.Z
                ? List.of(BlockFace.NORTH, BlockFace.SOUTH, BlockFace.UP, BlockFace.DOWN)
                : List.of(BlockFace.EAST, BlockFace.WEST, BlockFace.UP, BlockFace.DOWN);
    }

    @Override
    public BlockData portalBlock(final PortalFrame frame, final BlockPosition position) {
        return frame instanceof final FramePortal rectangle ? fill.along(rectangle.axis()) : fill.alongX();
    }

    @Override
    public boolean isFrameBlock(final BlockState state) {
        return frame.test(state);
    }

    /**
     * A change across the portal never closes it; any other one closes it once its frame no longer
     * stands. A portal is left open when a block its frame is made of is not loaded: nothing can be
     * told of the frame then.
     */
    @Override
    public boolean closes(final BuiltPortalType type, final ServerWorld world, final BlockPosition portal, final BlockState state,
                          final @Nullable BlockFace side, final BlockPosition changed) {
        if (!closesWithFrame) {
            return false;
        }
        final Orientable.Axis axis = axisOf(state);
        final boolean acrossPortal = side != null && (axis == Orientable.Axis.X
                ? side == BlockFace.NORTH || side == BlockFace.SOUTH
                : side == BlockFace.EAST || side == BlockFace.WEST);
        if (acrossPortal) {
            return false;
        }
        final BlockState neighbor = BlockView.blockAt(world, changed.blockX(), changed.blockY(), changed.blockZ());
        if (neighbor == null || portalBlocks.test(neighbor)) {
            return false;
        }
        final FramePortal frame = findAnyLoaded(type, world, portal, axis);
        return frame != null && !frame.isOpen();
    }

    /**
     * Every block edging a frame lies next to its inside: the blocks on its sides are enough.
     */
    @Override
    public List<BlockPosition> portalsHeldBy(final BuiltPortalType type, final ServerWorld world, final BlockPosition frame) {
        return List.of();
    }

    @Override
    public int reach() {
        return Math.max(maxWidth, maxHeight);
    }

    /**
     * {@return the axis a portal block spreads along}, {@link Orientable.Axis#X} when it tells none
     */
    Orientable.Axis axisOf(final BlockData block) {
        return fill.axisOf(block);
    }

    Orientable.Axis axisOf(final BlockState state) {
        return axisOf(state.data());
    }

    /**
     * Works out the frame holding a block along an axis, whatever its inside holds.
     *
     * @return the frame, {@linkplain FramePortal#isValid() invalid} when the blocks make none
     */
    FramePortal findAny(final BuiltPortalType type, final ServerWorld world, final BlockPosition position, final Orientable.Axis axis) {
        return find(type, world, new Reader(world), position, axis);
    }

    /**
     * Works out the frame holding a block along an axis, as long as every block looked at is
     * loaded.
     *
     * @return the frame, {@code null} when a block it looked at is not loaded
     */
    @Nullable FramePortal findAnyLoaded(final BuiltPortalType type, final ServerWorld world, final BlockPosition position,
                                        final Orientable.Axis axis) {
        final Reader reader = new Reader(world);
        final FramePortal frame = find(type, world, reader, position, axis);
        return reader.missed ? null : frame;
    }

    private FramePortal find(final BuiltPortalType type, final ServerWorld world, final Reader reader, final BlockPosition position,
                             final Orientable.Axis axis) {
        // the inside is measured from its first block of the bottom row, towards this side
        final BlockFace towards = axis == Orientable.Axis.X ? BlockFace.WEST : BlockFace.SOUTH;
        final BlockPosition first = firstOfBottomRow(world.minY(), reader, towards, position);
        if (first == null) {
            return new FramePortal(type, world, this, axis, position, 0, 0, 0);
        }
        final int width = width(reader, first, towards);
        if (width == 0) {
            return new FramePortal(type, world, this, axis, first, 0, 0, 0);
        }
        final int[] portals = new int[1];
        final int height = height(reader, first, towards, width, portals);
        final BlockPosition minCorner = towards == BlockFace.WEST ? first.offset(-(width - 1), 0, 0) : first;
        return new FramePortal(type, world, this, axis, minCorner, width, height, portals[0]);
    }

    /**
     * {@return {@code true} if a block takes no room in a frame}: a replaceable block, or a portal
     * block of the type
     */
    private boolean isEmpty(final @Nullable BlockState state) {
        return state != null && (replaceable.test(state) || portalBlocks.test(state));
    }

    private boolean isFrame(final @Nullable BlockState state) {
        return state != null && frame.test(state);
    }

    /**
     * The first block of the bottom row: down through what takes no room, then back along the row
     * until the frame.
     */
    private @Nullable BlockPosition firstOfBottomRow(final int minY, final Reader reader, final BlockFace towards,
                                                     final BlockPosition position) {
        final int lowest = Math.max(minY, position.blockY() - maxHeight);
        int y = position.blockY();
        while (y > lowest && isEmpty(reader.at(position.blockX(), y - 1, position.blockZ()))) {
            y--;
        }
        final BlockPosition bottom = position.withY(y);
        final BlockFace back = towards.opposite();
        final int edge = distanceToEdge(reader, bottom, back) - 1;
        return edge < 0 ? null : bottom.offset(back.dx() * edge, 0, back.dz() * edge);
    }

    /**
     * {@return how wide the bottom row is, {@code 0} when it is too narrow or too wide}
     */
    private int width(final Reader reader, final BlockPosition first, final BlockFace towards) {
        final int width = distanceToEdge(reader, first, towards);
        return width >= minWidth && width <= maxWidth ? width : 0;
    }

    /**
     * {@return how far along a direction the frame closing a row is, every block on the way taking
     * no room and standing on the frame; {@code 0} when there is no such frame}
     */
    private int distanceToEdge(final Reader reader, final BlockPosition from, final BlockFace direction) {
        for (int i = 0; i <= maxWidth; i++) {
            final int x = from.blockX() + direction.dx() * i;
            final int z = from.blockZ() + direction.dz() * i;
            final BlockState state = reader.at(x, from.blockY(), z);
            if (!isEmpty(state)) {
                if (isFrame(state)) {
                    return i;
                }
                break;
            }
            if (!isFrame(reader.at(x, from.blockY() - 1, z))) {
                break;
            }
        }
        return 0;
    }

    /**
     * {@return how high the inside is, {@code 0} when it is too low, too high, or not closed on top}
     *
     * @param portals receives how many portal blocks the rows hold
     */
    private int height(final Reader reader, final BlockPosition first, final BlockFace towards, final int width,
                       final int[] portals) {
        final int height = distanceToTop(reader, first, towards, width, portals);
        return height >= minHeight && height <= maxHeight && hasTopEdge(reader, first, towards, width, height) ? height : 0;
    }

    private int distanceToTop(final Reader reader, final BlockPosition first, final BlockFace towards, final int width,
                              final int[] portals) {
        for (int up = 0; up < maxHeight; up++) {
            final int y = first.blockY() + up;
            if (!isFrame(reader.at(first.blockX() - towards.dx(), y, first.blockZ() - towards.dz()))
                    || !isFrame(reader.at(first.blockX() + towards.dx() * width, y, first.blockZ() + towards.dz() * width))) {
                return up;
            }
            for (int along = 0; along < width; along++) {
                final BlockState state = reader.at(first.blockX() + towards.dx() * along, y, first.blockZ() + towards.dz() * along);
                if (!isEmpty(state)) {
                    return up;
                }
                if (portalBlocks.test(state)) {
                    portals[0]++;
                }
            }
        }
        return maxHeight;
    }

    private boolean hasTopEdge(final Reader reader, final BlockPosition first, final BlockFace towards, final int width,
                               final int height) {
        final int y = first.blockY() + height;
        for (int along = 0; along < width; along++) {
            if (!isFrame(reader.at(first.blockX() + towards.dx() * along, y, first.blockZ() + towards.dz() * along))) {
                return false;
            }
        }
        return true;
    }

    /**
     * Reads the loaded blocks of a world, and remembers whether it was asked for one that is not.
     */
    private static final class Reader {

        private final ServerWorld world;
        private boolean missed;

        private Reader(final ServerWorld world) {
            this.world = world;
        }

        @Nullable BlockState at(final int x, final int y, final int z) {
            final BlockState state = BlockView.blockAt(world, x, y, z);
            if (state == null) {
                missed = true;
            }
            return state;
        }
    }
}
