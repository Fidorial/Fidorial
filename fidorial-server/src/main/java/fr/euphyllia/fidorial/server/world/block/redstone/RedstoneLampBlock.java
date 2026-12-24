package fr.euphyllia.fidorial.server.world.block.redstone;

import fr.euphyllia.fidorial.server.world.redstone.RedstoneEvents;
import fr.fidorial.math.BlockPosition;
import fr.fidorial.registry.TypedKey;
import fr.fidorial.registry.keys.BlockTypeKeys;
import fr.fidorial.world.block.BlockData;
import fr.fidorial.world.block.BlockPlaceContext;
import fr.fidorial.world.block.BlockProperties;
import fr.fidorial.world.block.BlockType;
import fr.fidorial.world.redstone.RedstoneWorld;

/// The redstone lamp: it lights up at once when powered, and goes out four game ticks after it no longer is.
///
/// Source: [Redstone Lamp](https://minecraft.wiki/w/Redstone_Lamp).
public final class RedstoneLampBlock extends RedstoneBlock {

    public static final RedstoneLampBlock INSTANCE = new RedstoneLampBlock();

    private static final int OFF_DELAY = 4;

    private RedstoneLampBlock() {
        super(BlockTypeKeys.REDSTONE_LAMP);
    }

    @Override
    public BlockData placementState(final BlockPlaceContext context) {
        final boolean powered = redstone(context).hasNeighborSignal(context.pos());
        return type().defaultData().with(BlockProperties.LIT, powered);
    }

    @Override
    public void onPlace(final RedstoneWorld world, final BlockPosition position, final BlockData state, final BlockData previous) {
        if (isPutDown(state, previous)) {
            neighborChanged(world, position, state, key());
        }
    }

    @Override
    public void neighborChanged(final RedstoneWorld world, final BlockPosition position, final BlockData state,
                                final TypedKey<BlockType> source) {
        final boolean lit = state.get(BlockProperties.LIT);
        if (lit == world.hasNeighborSignal(position)) {
            return;
        }
        if (lit) {
            world.scheduleTick(position, key(), OFF_DELAY);
        } else {
            light(world, position, state, true);
        }
    }

    @Override
    public void tick(final RedstoneWorld world, final BlockPosition position, final BlockData state) {
        if (state.get(BlockProperties.LIT) && !world.hasNeighborSignal(position)) {
            light(world, position, state, false);
        }
    }

    private static void light(final RedstoneWorld world, final BlockPosition position, final BlockData state, final boolean lit) {
        if (RedstoneEvents.input(world.world(), position, state, lit)) {
            world.setBlock(position, state.with(BlockProperties.LIT, lit), RedstoneWorld.Update.SHAPES);
        }
    }
}
