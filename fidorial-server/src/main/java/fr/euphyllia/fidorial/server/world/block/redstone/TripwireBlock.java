package fr.euphyllia.fidorial.server.world.block.redstone;

import fr.euphyllia.fidorial.server.entity.AbstractEntity;
import fr.euphyllia.fidorial.server.world.ServerWorld;
import fr.euphyllia.fidorial.server.world.block.BlockEffects;
import fr.fidorial.math.BlockPosition;
import fr.fidorial.registry.keys.BlockTypeKeys;
import fr.fidorial.world.BlockFace;
import fr.fidorial.world.block.BlockData;
import fr.fidorial.world.block.BlockGetter;
import fr.fidorial.world.block.BlockPlaceContext;
import fr.fidorial.world.block.BlockProperties;
import fr.fidorial.world.block.BlockProperty;
import fr.fidorial.world.redstone.RedstoneWorld;
import fr.fidorial.world.redstone.SupportType;
import org.jetbrains.annotations.Contract;
import org.jspecify.annotations.Nullable;

/// A string on the ground or in the air: what crosses it pulls it, for as long as it stays, and so turns the
/// hooks at both ends of its line on. It gives no signal itself.
///
/// Sources: [String](https://minecraft.wiki/w/String),
/// [Redstone components](https://minecraft.wiki/w/Redstone_components).
public final class TripwireBlock extends RedstoneBlock implements TouchedBlock {

    public static final TripwireBlock INSTANCE = new TripwireBlock();

    private static final int INTERVAL = 10;

    /// How high what crosses the string touches it: low on the ground, half a block in the air.
    private static final Contacts.Zone ON_GROUND = new Contacts.Zone(0.0, 0.0, 0.0, 1.0, 0.125, 1.0);
    private static final Contacts.Zone IN_AIR = new Contacts.Zone(0.0, 0.0, 0.0, 1.0, 0.5, 1.0);

    private TripwireBlock() {
        super(BlockTypeKeys.TRIPWIRE);
    }

    @Override
    public BlockData placementState(final BlockPlaceContext context) {
        BlockData placed = type().defaultData();
        for (final BlockFace side : BlockFace.HORIZONTAL) {
            placed = placed.with(connection(side), connects(context.world(), context.pos(), side));
        }
        return placed;
    }

    private static BlockProperty.Flag connection(final BlockFace side) {
        return switch (side) {
            case NORTH -> BlockProperties.NORTH;
            case EAST -> BlockProperties.EAST;
            case SOUTH -> BlockProperties.SOUTH;
            default -> BlockProperties.WEST;
        };
    }

    @Contract("null -> false")
    static boolean isString(final @Nullable BlockData state) {
        return state != null && state.key().equals(BlockTypeKeys.TRIPWIRE);
    }

    /// {@return {@code true} if the string is tied to what is on a side: more string, or a hook turned towards
    /// it}
    private static boolean connects(final BlockGetter world, final BlockPosition position, final BlockFace side) {
        final BlockData neighbor = world.blockAt(position.relative(side));
        return isString(neighbor) || TripwireHookBlock.isHook(neighbor) && facing(neighbor) == side.opposite();
    }

    @Override
    public BlockData updateShape(final RedstoneWorld world, final BlockPosition position, final BlockData state,
                                 final BlockFace direction, final BlockData neighbor) {
        return direction.isHorizontal() ? state.with(connection(direction), connects(world, position, direction)) : state;
    }

    static boolean isPulled(final BlockData state) {
        return state.get(BlockProperties.POWERED) && !state.get(BlockProperties.DISARMED);
    }

    private static Contacts.Zone zone(final RedstoneWorld world, final BlockPosition position) {
        return isHeld(world, position, BlockFace.DOWN, SupportType.FULL) ? ON_GROUND : IN_AIR;
    }

    @Override
    public void touched(final RedstoneWorld world, final BlockPosition position, final BlockData state, final AbstractEntity entity) {
        if (!state.get(BlockProperties.POWERED) && Contacts.touches(entity, position, zone(world, position))) {
            pull(world, position, state, true);
        }
    }

    @Override
    public void tick(final RedstoneWorld world, final BlockPosition position, final BlockData state) {
        if (!state.get(BlockProperties.POWERED)) {
            return;
        }
        if (Contacts.entities(world, position, zone(world, position), _ -> true).isEmpty()) {
            pull(world, position, state, false);
        } else {
            world.scheduleTick(position, key(), INTERVAL);
        }
    }

    private void pull(final RedstoneWorld world, final BlockPosition position, final BlockData state, final boolean pulled) {
        if (world.setBlock(position, state.with(BlockProperties.POWERED, pulled), RedstoneWorld.Update.NEIGHBORS)) {
            BlockEffects.activated(world.world(), position, pulled);
            tellHooks(world, position, false);
            if (pulled) {
                world.scheduleTick(position, key(), INTERVAL);
            }
        }
    }

    @Override
    public void onPlace(final RedstoneWorld world, final BlockPosition position, final BlockData state, final BlockData previous) {
        if (isPutDown(state, previous)) {
            tellHooks(world, position, false);
        }
    }

    /// A string that breaks pulls its hooks one last time, unless shears cut it.
    @Override
    public void onRemoved(final RedstoneWorld world, final BlockPosition position, final BlockData state) {
        tellHooks(world, position, !state.get(BlockProperties.DISARMED));
    }

    /// Tells the hooks the string leads to, along both axes, that their line changed.
    ///
    /// @param broken whether the string just broke
    private static void tellHooks(final RedstoneWorld world, final BlockPosition position, final boolean broken) {
        for (final BlockFace side : BlockFace.HORIZONTAL) {
            for (int distance = 1; distance <= TripwireHookBlock.LONGEST_LINE; distance++) {
                final BlockPosition reached = position.relative(side, distance);
                final BlockData state = world.blockAt(reached);
                if (TripwireHookBlock.isHook(state) && facing(state) == side.opposite()) {
                    TripwireHookBlock.INSTANCE.lineChanged(world, reached, state, broken);
                }
                if (!isString(state)) {
                    break;
                }
            }
        }
    }

    /// Disarms a string about to be cut with shears: its hooks do not feel it break.
    ///
    /// @param world    the world of the string
    /// @param position where the string may be
    public static void disarm(final ServerWorld world, final BlockPosition position) {
        final RedstoneWorld redstone = redstone(world);
        final BlockData state = redstone.blockAt(position);
        if (isString(state)) {
            redstone.setBlock(position, state.with(BlockProperties.DISARMED, true), RedstoneWorld.Update.QUIET);
        }
    }
}
