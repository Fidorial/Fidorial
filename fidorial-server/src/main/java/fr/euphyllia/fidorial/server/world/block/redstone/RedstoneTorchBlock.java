package fr.euphyllia.fidorial.server.world.block.redstone;

import fr.euphyllia.fidorial.server.world.block.BlockEffects;
import fr.euphyllia.fidorial.server.world.redstone.RedstoneEvents;
import fr.fidorial.math.BlockPosition;
import fr.fidorial.registry.TypedKey;
import fr.fidorial.registry.keys.BlockTypeKeys;
import fr.fidorial.registry.keys.ParticleTypeKeys;
import fr.fidorial.registry.keys.SoundEventKeys;
import fr.fidorial.world.BlockFace;
import fr.fidorial.world.block.BlockData;
import fr.fidorial.world.block.BlockPlaceContext;
import fr.fidorial.world.block.BlockProperties;
import fr.fidorial.world.block.BlockType;
import fr.fidorial.world.block.data.Directional;
import fr.fidorial.world.redstone.RedstoneWorld;
import fr.fidorial.world.redstone.SignalGetter;
import fr.fidorial.world.redstone.SupportType;
import org.jspecify.annotations.Nullable;

import java.util.List;

/// The redstone torch, on the floor or on a wall: on while the block it hangs on is not powered, off while
/// it is, two game ticks later.
///
/// It powers everything around it but the block it hangs on, and powers the block above it through.
/// Turned off more than eight times within sixty game ticks, it burns out: it stays off, and only tries to
/// light again eight seconds later.
///
/// Source: [Redstone Torch](https://minecraft.wiki/w/Redstone_Torch).
public final class RedstoneTorchBlock extends SignalBlock {

    public static final RedstoneTorchBlock STANDING = new RedstoneTorchBlock(BlockTypeKeys.REDSTONE_TORCH);
    public static final RedstoneTorchBlock WALL = new RedstoneTorchBlock(BlockTypeKeys.REDSTONE_WALL_TORCH);

    public static final List<RedstoneTorchBlock> ALL = List.of(STANDING, WALL);

    private static final int SWITCH_DELAY = 2;
    private static final int RETRY_DELAY = 160;

    private RedstoneTorchBlock(final TypedKey<BlockType> key) {
        super(key);
    }

    /// Hangs the torch on the wall clicked, or else stands it on the block below, or else hangs it on any
    /// wall that holds it.
    @Override
    public @Nullable BlockData placementState(final BlockPlaceContext context) {
        final RedstoneWorld world = redstone(context);
        final BlockPosition position = context.pos();
        final BlockFace clicked = context.clickedFace().opposite();
        final BlockFace wall = holder(world, position, clicked, BlockFace.HORIZONTAL);
        final BlockData placed;
        if (wall != clicked && isHeld(world, position, BlockFace.DOWN, SupportType.CENTER)) {
            placed = STANDING.type().defaultData();
        } else if (wall != null && WALL.type().defaultData() instanceof final Directional torch) {
            placed = torch.withFacing(wall.opposite());
        } else {
            return null;
        }
        return placed.with(BlockProperties.LIT, !isHolderPowered(world, position, placed));
    }

    /// {@return the side of the torch the block it hangs on is on}
    private static BlockFace holderSide(final BlockData state) {
        return state instanceof final Directional wall ? wall.getFacing().opposite() : BlockFace.DOWN;
    }

    private static boolean isHolderPowered(final SignalGetter world, final BlockPosition position, final BlockData state) {
        final BlockFace side = holderSide(state);
        return world.hasSignal(position.relative(side), side);
    }

    private static boolean isLit(final BlockData state) {
        return state.get(BlockProperties.LIT);
    }

    @Override
    public int signal(final SignalGetter world, final BlockPosition position, final BlockData state, final BlockFace direction) {
        return isLit(state) && direction != holderSide(state).opposite() ? FULL_SIGNAL : 0;
    }

    @Override
    public int directSignal(final SignalGetter world, final BlockPosition position, final BlockData state, final BlockFace direction) {
        return direction == BlockFace.DOWN ? signal(world, position, state, direction) : 0;
    }

    @Override
    public void onPlace(final RedstoneWorld world, final BlockPosition position, final BlockData state, final BlockData previous) {
        if (isPutDown(state, previous)) {
            neighborChanged(world, position, state, key());
        }
        tellAround(world, position);
    }

    @Override
    public void onRemoved(final RedstoneWorld world, final BlockPosition position, final BlockData state) {
        tellAround(world, position);
    }

    /// Tells the blocks up to two away that the torch changed.
    private void tellAround(final RedstoneWorld world, final BlockPosition position) {
        for (final BlockFace face : BlockFace.values()) {
            world.updateNeighbors(position.relative(face), key());
        }
    }

    @Override
    public void neighborChanged(final RedstoneWorld world, final BlockPosition position, final BlockData state,
                                final TypedKey<BlockType> source) {
        if (isLit(state) == isHolderPowered(world, position, state)
                && !world.hasScheduledTick(position, key()) && !world.willTickThisTick(position, key())) {
            world.scheduleTick(position, key(), SWITCH_DELAY);
        }
    }

    @Override
    public void tick(final RedstoneWorld world, final BlockPosition position, final BlockData state) {
        final boolean lit = isLit(state);
        if (lit != isHolderPowered(world, position, state)) {
            return; // it is back as it was, or stays off
        }
        if (!lit && !TorchBurnouts.INSTANCE.mayLight(world.world(), position)) {
            return; // burnt out
        }
        if (!RedstoneEvents.output(world.world(), position, state, !lit)
                || !world.setBlock(position, state.with(BlockProperties.LIT, !lit), RedstoneWorld.Update.NEIGHBORS)) {
            return;
        }
        if (lit && TorchBurnouts.INSTANCE.burnsOut(world.world(), position)) {
            BlockEffects.sound(world.world(), position, SoundEventKeys.BLOCK_REDSTONE_TORCH_BURNOUT, 0.4f, 1.0f);
            BlockEffects.particles(world.world(), position, ParticleTypeKeys.SMOKE, 0.7, 0.1f, 5);
            world.scheduleTick(position, key(), RETRY_DELAY);
        }
    }

    @Override
    public BlockData updateShape(final RedstoneWorld world, final BlockPosition position, final BlockData state,
                                 final BlockFace direction, final BlockData neighbor) {
        final BlockFace side = holderSide(state);
        return whileHeld(world, position, state, direction, side, side == BlockFace.DOWN ? SupportType.CENTER : SupportType.FULL);
    }
}
