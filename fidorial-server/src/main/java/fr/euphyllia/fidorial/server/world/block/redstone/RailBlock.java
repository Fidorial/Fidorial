package fr.euphyllia.fidorial.server.world.block.redstone;

import fr.euphyllia.fidorial.server.entity.AbstractEntity;
import fr.euphyllia.fidorial.server.entity.EntityTypes;
import fr.euphyllia.fidorial.server.world.redstone.RedstoneEvents;
import fr.fidorial.entity.EntityType;
import fr.fidorial.math.BlockPosition;
import fr.fidorial.registry.TypedKey;
import fr.fidorial.registry.keys.BlockTypeKeys;
import fr.fidorial.world.BlockFace;
import fr.fidorial.world.block.BlockData;
import fr.fidorial.world.block.BlockPlaceContext;
import fr.fidorial.world.block.BlockProperties;
import fr.fidorial.world.block.BlockProperty;
import fr.fidorial.world.block.BlockType;
import fr.fidorial.world.block.property.RailTrack;
import fr.fidorial.world.redstone.RedstoneWorld;
import fr.fidorial.world.redstone.SignalGetter;
import fr.fidorial.world.redstone.SupportType;
import org.jspecify.annotations.Nullable;

import java.util.ArrayList;
import java.util.EnumSet;
import java.util.List;
import java.util.Set;

/// The four rails: they join the rails around them as they are placed, up and down slopes included.
///
/// The plain rail curves; where three rails meet, a signal makes it curve the other way. The powered rail
/// and the activator rail are on when a signal reaches them, or reaches a rail of the same kind up to eight
/// rails away along the track. The detector rail is on while a minecart is on it.
///
/// Source: [Redstone components](https://minecraft.wiki/w/Redstone_components).
public final class RailBlock extends RedstoneBlock implements TouchedBlock {

    static final RailBlock PLAIN = new RailBlock(BlockTypeKeys.RAIL);
    static final RailBlock POWERED = new RailBlock(BlockTypeKeys.POWERED_RAIL);
    static final RailBlock ACTIVATOR = new RailBlock(BlockTypeKeys.ACTIVATOR_RAIL);
    static final RailBlock DETECTOR = new RailBlock(BlockTypeKeys.DETECTOR_RAIL);

    public static final List<RailBlock> ALL = List.of(PLAIN, POWERED, ACTIVATOR, DETECTOR);

    /// How many rails away along the track a signal reaches.
    private static final int REACH = 8;

    /// How often a detector rail looks whether the minecart left, in game ticks.
    private static final int INTERVAL = 20;

    private static final Contacts.Zone ON_TRACK = new Contacts.Zone(0.125, 0.0, 0.125, 0.875, 0.75, 0.875);

    private static final Set<EntityType> MINECARTS = Set.of(EntityTypes.MINECART, EntityTypes.CHEST_MINECART,
            EntityTypes.COMMAND_BLOCK_MINECART, EntityTypes.FURNACE_MINECART, EntityTypes.HOPPER_MINECART,
            EntityTypes.SPAWNER_MINECART, EntityTypes.TNT_MINECART);

    private RailBlock(final TypedKey<BlockType> key) {
        super(key);
    }

    private boolean curves() {
        return this == PLAIN;
    }

    private boolean carriesSignal() {
        return this == POWERED || this == ACTIVATOR;
    }

    private static @Nullable RailBlock of(final @Nullable BlockData state) {
        return state != null && BuiltinRedstone.behaviour(state) instanceof final RailBlock rail ? rail : null;
    }

    private BlockProperty<RailTrack> shape() {
        return curves() ? BlockProperties.RAIL_SHAPE : BlockProperties.STRAIGHT_RAIL_SHAPE;
    }

    private static RailTrack trackOf(final BlockData state) {
        final RailBlock rail = of(state);
        return rail == null ? RailTrack.NORTH_SOUTH : state.get(rail.shape());
    }

    // ---- the track

    /// {@return the two sides a rail opens on}
    private static Set<BlockFace> ends(final RailTrack track) {
        return switch (track) {
            case NORTH_SOUTH, ASCENDING_NORTH, ASCENDING_SOUTH -> EnumSet.of(BlockFace.NORTH, BlockFace.SOUTH);
            case EAST_WEST, ASCENDING_EAST, ASCENDING_WEST -> EnumSet.of(BlockFace.EAST, BlockFace.WEST);
            case SOUTH_EAST -> EnumSet.of(BlockFace.SOUTH, BlockFace.EAST);
            case SOUTH_WEST -> EnumSet.of(BlockFace.SOUTH, BlockFace.WEST);
            case NORTH_WEST -> EnumSet.of(BlockFace.NORTH, BlockFace.WEST);
            case NORTH_EAST -> EnumSet.of(BlockFace.NORTH, BlockFace.EAST);
        };
    }

    /// {@return the side a rail climbs towards, {@code null} for a flat one}
    private static @Nullable BlockFace slope(final RailTrack track) {
        return switch (track) {
            case ASCENDING_EAST -> BlockFace.EAST;
            case ASCENDING_WEST -> BlockFace.WEST;
            case ASCENDING_NORTH -> BlockFace.NORTH;
            case ASCENDING_SOUTH -> BlockFace.SOUTH;
            default -> null;
        };
    }

    /// {@return the rail next to another one on a side: beside it, one block higher or one block lower;
    /// {@code null} for none}
    private static @Nullable BlockPosition railOn(final RedstoneWorld world, final BlockPosition position, final BlockFace side) {
        final BlockPosition beside = position.relative(side);
        for (final BlockPosition candidate : List.of(beside, beside.relative(BlockFace.UP), beside.relative(BlockFace.DOWN))) {
            if (of(world.blockAt(candidate)) != null) {
                return candidate;
            }
        }
        return null;
    }

    /// {@return {@code true} if a rail opens on a side where another rail opens back on it}
    private static boolean isJoined(final RedstoneWorld world, final BlockPosition position, final RailTrack track, final BlockFace side) {
        if (!ends(track).contains(side)) {
            return false;
        }
        final BlockPosition other = railOn(world, position, side);
        final BlockData state = other == null ? null : world.blockAt(other);
        return state != null && ends(trackOf(state)).contains(side.opposite());
    }

    /// {@return {@code true} if the rail at a position joins the one on a side of it, or can turn to it: one of
    /// its ends leads nowhere}
    private static boolean accepts(final RedstoneWorld world, final BlockPosition position, final BlockFace side) {
        final BlockData state = world.blockAt(position);
        if (state == null) {
            return false;
        }
        final RailTrack track = trackOf(state);
        if (ends(track).contains(side)) {
            return true;
        }
        for (final BlockFace end : ends(track)) {
            if (!isJoined(world, position, track, end)) {
                return true;
            }
        }
        return false;
    }

    /// {@return the track of a rail, once it joined the rails around}
    ///
    /// @param axis    the track to keep when no rail is around
    /// @param powered whether a signal reaches the rail: where three rails meet, it then curves the other way
    private RailTrack joining(final RedstoneWorld world, final BlockPosition position, final RailTrack axis, final boolean powered) {
        final Set<BlockFace> open = EnumSet.noneOf(BlockFace.class);
        for (final BlockFace side : BlockFace.HORIZONTAL) {
            final BlockPosition other = railOn(world, position, side);
            if (other != null && accepts(world, other, side.opposite())) {
                open.add(side);
            }
        }
        if (open.isEmpty()) {
            return axis;
        }
        final boolean northSouth = open.contains(BlockFace.NORTH) || open.contains(BlockFace.SOUTH);
        final boolean eastWest = open.contains(BlockFace.EAST) || open.contains(BlockFace.WEST);
        if (northSouth && eastWest && curves() && open.size() < BlockFace.HORIZONTAL.size()) {
            return curve(open, powered);
        }
        final boolean alongX = northSouth && eastWest ? ends(axis).equals(ends(RailTrack.EAST_WEST)) : eastWest;
        return straight(world, position, alongX, open);
    }

    /// {@return a curve between two of the sides open}: to the south and the east first, to the north and the
    /// west first for a rail a signal reaches
    private static RailTrack curve(final Set<BlockFace> open, final boolean powered) {
        final boolean south = open.contains(BlockFace.SOUTH) && (!powered || !open.contains(BlockFace.NORTH));
        final boolean east = open.contains(BlockFace.EAST) && (!powered || !open.contains(BlockFace.WEST));
        if (south) {
            return east ? RailTrack.SOUTH_EAST : RailTrack.SOUTH_WEST;
        }
        return east ? RailTrack.NORTH_EAST : RailTrack.NORTH_WEST;
    }

    private static RailTrack straight(final RedstoneWorld world, final BlockPosition position, final boolean alongX,
                                      final Set<BlockFace> open) {
        for (final BlockFace side : alongX ? List.of(BlockFace.EAST, BlockFace.WEST) : List.of(BlockFace.NORTH, BlockFace.SOUTH)) {
            final BlockPosition other = open.contains(side) ? railOn(world, position, side) : null;
            if (other != null && other.blockY() > position.blockY()
                    && isHeld(world, position.relative(side).relative(BlockFace.UP), BlockFace.DOWN, SupportType.RIGID)) {
                return RailTrack.valueOf("ASCENDING_" + side.name());
            }
        }
        return alongX ? RailTrack.EAST_WEST : RailTrack.NORTH_SOUTH;
    }

    // ---- placement

    @Override
    public @Nullable BlockData placementState(final BlockPlaceContext context) {
        final RedstoneWorld world = redstone(context);
        if (!isHeld(world, context.pos(), BlockFace.DOWN, SupportType.RIGID) || super.placementState(context) == null) {
            return null;
        }
        final BlockFace facing = context.horizontalFacing();
        final RailTrack axis = facing == BlockFace.EAST || facing == BlockFace.WEST ? RailTrack.EAST_WEST : RailTrack.NORTH_SOUTH;
        return type().defaultData()
                .with(shape(), joining(world, context.pos(), axis, world.hasNeighborSignal(context.pos())))
                .with(BlockProperties.WATERLOGGED, context.intoWater());
    }

    /// Lets the rails around turn to a rail just placed, and look for a signal.
    @Override
    public void onPlace(final RedstoneWorld world, final BlockPosition position, final BlockData state, final BlockData previous) {
        if (of(previous) != null) {
            return;
        }
        for (final BlockFace side : BlockFace.HORIZONTAL) {
            final BlockPosition other = railOn(world, position, side);
            final BlockData neighbor = other == null ? null : world.blockAt(other);
            final RailBlock rail = of(neighbor);
            if (rail == null || !accepts(world, other, side.opposite())) {
                continue;
            }
            final RailTrack track = rail.joining(world, other, trackOf(neighbor), world.hasNeighborSignal(other));
            world.setBlock(other, neighbor.with(rail.shape(), track), RedstoneWorld.Update.SHAPES);
            world.neighborChanged(other, key());
        }
        neighborChanged(world, position, state, key());
    }

    @Override
    public void onRemoved(final RedstoneWorld world, final BlockPosition position, final BlockData state) {
        tellAlong(world, position, state);
    }

    /// Tells the blocks around the rail, under it, and above it when it climbs, that its signal changed.
    private void tellAlong(final RedstoneWorld world, final BlockPosition position, final BlockData state) {
        world.updateNeighbors(position, key());
        world.updateNeighbors(position.relative(BlockFace.DOWN), key());
        if (slope(state.get(shape())) != null) {
            world.updateNeighbors(position.relative(BlockFace.UP), key());
        }
    }

    @Override
    public BlockData updateShape(final RedstoneWorld world, final BlockPosition position, final BlockData state,
                                 final BlockFace direction, final BlockData neighbor) {
        final BlockFace slope = slope(state.get(shape()));
        final boolean fallen = direction == BlockFace.DOWN && !isHeld(world, position, BlockFace.DOWN, SupportType.RIGID)
                || slope != null && direction == slope && !isHeld(world, position.relative(slope).relative(BlockFace.UP), BlockFace.DOWN, SupportType.RIGID);
        return fallen ? air() : state;
    }

    // ---- signals

    @Override
    public void neighborChanged(final RedstoneWorld world, final BlockPosition position, final BlockData state,
                                final TypedKey<BlockType> source) {
        if (carriesSignal()) {
            final boolean powered = isReached(world, position, state);
            if (powered != state.get(BlockProperties.POWERED) && RedstoneEvents.input(world.world(), position, state, powered)
                    && world.setBlock(position, state.with(BlockProperties.POWERED, powered), RedstoneWorld.Update.SHAPES)) {
                tellAlong(world, position, state);
            }
        } else if (curves() && isJunction(world, position)) {
            final RailTrack track = joining(world, position, state.get(shape()), world.hasNeighborSignal(position));
            world.setBlock(position, state.with(shape(), track), RedstoneWorld.Update.SHAPES);
        }
    }

    /// {@return {@code true} if exactly three rails meet at a rail}
    private static boolean isJunction(final RedstoneWorld world, final BlockPosition position) {
        int rails = 0;
        for (final BlockFace side : BlockFace.HORIZONTAL) {
            if (railOn(world, position, side) != null) {
                rails++;
            }
        }
        return rails == 3;
    }

    private boolean isReached(final RedstoneWorld world, final BlockPosition position, final BlockData state) {
        if (world.hasNeighborSignal(position)) {
            return true;
        }
        for (final BlockFace end : ends(state.get(shape()))) {
            if (isReachedFrom(world, position, state, end)) {
                return true;
            }
        }
        return false;
    }

    /// Follows the track out of one end of a rail, as far as a signal reaches along rails of this kind.
    ///
    /// @param rail the state of the rail, which it keeps while the track leads into a chunk that is not loaded
    /// @return `true` if a signal reaches one of them
    private boolean isReachedFrom(final RedstoneWorld world, final BlockPosition start, final BlockData rail, final BlockFace end) {
        BlockPosition position = start;
        BlockFace heading = end;
        for (int step = 0; step < REACH; step++) {
            final BlockPosition beside = position.relative(heading);
            if (world.blockAt(beside) == null && world.waitsFor(start, beside)) {
                return rail.get(BlockProperties.POWERED);
            }
            final BlockPosition next = railOn(world, position, heading);
            final BlockData state = next == null ? null : world.blockAt(next);
            if (state == null || !state.key().equals(key())) {
                return false;
            }
            final List<BlockFace> further = new ArrayList<>(ends(state.get(shape())));
            if (!further.remove(heading.opposite())) {
                return false; // it runs across, not along
            }
            if (world.hasNeighborSignal(next)) {
                return true;
            }
            position = next;
            heading = further.getFirst();
        }
        return false;
    }

    @Override
    public boolean isSignalSource(final BlockData state) {
        return this == DETECTOR;
    }

    @Override
    public int signal(final SignalGetter world, final BlockPosition position, final BlockData state, final BlockFace direction) {
        return this == DETECTOR && state.get(BlockProperties.POWERED) ? FULL_SIGNAL : 0;
    }

    @Override
    public int directSignal(final SignalGetter world, final BlockPosition position, final BlockData state, final BlockFace direction) {
        return direction == BlockFace.UP ? signal(world, position, state, direction) : 0;
    }

    @Override
    public void touched(final RedstoneWorld world, final BlockPosition position, final BlockData state, final AbstractEntity entity) {
        if (this == DETECTOR && !state.get(BlockProperties.POWERED) && isMinecart(entity) && Contacts.touches(entity, position, ON_TRACK)) {
            detect(world, position, state);
        }
    }

    @Override
    public void tick(final RedstoneWorld world, final BlockPosition position, final BlockData state) {
        if (this == DETECTOR && state.get(BlockProperties.POWERED)) {
            detect(world, position, state);
        }
    }

    private static boolean isMinecart(final AbstractEntity entity) {
        return MINECARTS.contains(entity.type());
    }

    private void detect(final RedstoneWorld world, final BlockPosition position, final BlockData state) {
        final boolean on = !Contacts.entities(world, position, ON_TRACK, RailBlock::isMinecart).isEmpty();
        if (on != state.get(BlockProperties.POWERED) && RedstoneEvents.output(world.world(), position, state, on)
                && world.setBlock(position, state.with(BlockProperties.POWERED, on), RedstoneWorld.Update.SHAPES)) {
            tellAlong(world, position, state);
        }
        if (on) {
            world.scheduleTick(position, key(), INTERVAL);
        }
    }
}
