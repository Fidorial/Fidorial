package fr.euphyllia.fidorial.server.world.block.chest;

import fr.euphyllia.fidorial.server.FidorialServer;
import fr.euphyllia.fidorial.server.world.ServerWorld;
import fr.fidorial.math.BlockPosition;
import fr.fidorial.registry.TypedKey;
import fr.fidorial.registry.keys.BlockTypeKeys;
import fr.fidorial.registry.keys.SoundEventKeys;
import fr.fidorial.world.BlockFace;
import fr.fidorial.world.block.BlockData;
import fr.fidorial.world.block.BlockType;
import fr.fidorial.world.redstone.RedstoneWorld;
import fr.fidorial.world.redstone.SignalGetter;

/// The trapped chest: a chest of its own family, which gives a signal while players look into it, one per
/// player, up to fifteen, and powers the block under it through.
///
/// Source: [Trapped Chest](https://minecraft.wiki/w/Trapped_Chest).
public final class TrappedChestBlock extends ChestBlock {

    public static final TypedKey<BlockType> KEY = BlockTypeKeys.TRAPPED_CHEST;

    public static final TrappedChestBlock INSTANCE = new TrappedChestBlock();

    private static final int STRONGEST = 15;

    private TrappedChestBlock() {
        super(KEY, ChestFamily.TRAPPED, 0, false, SoundEventKeys.BLOCK_CHEST_OPEN, SoundEventKeys.BLOCK_CHEST_CLOSE);
    }

    @Override
    public boolean isSignalSource(final BlockData state) {
        return true;
    }

    @Override
    public int signal(final SignalGetter world, final BlockPosition position, final BlockData state, final BlockFace direction) {
        return FidorialServer.isInitialized()
                ? Math.min(FidorialServer.getInstance().players().blockViewers().count(world.world().key(), position), STRONGEST)
                : 0;
    }

    @Override
    public int directSignal(final SignalGetter world, final BlockPosition position, final BlockData state, final BlockFace direction) {
        return direction == BlockFace.UP ? signal(world, position, state, direction) : 0;
    }

    /// Tells the blocks around a trapped chest, and those around the block under it, that more or fewer players
    /// look into it, on the thread of the region owning it. Does nothing for any other block.
    ///
    /// @param world    the world of the block
    /// @param position where the block is
    public static void viewersChanged(final ServerWorld world, final BlockPosition position) {
        world.scheduler().execute(world.key(), position.chunk(), () -> {
            final RedstoneWorld redstone = FidorialServer.getInstance().worlds().redstone().world(world);
            final BlockData state = redstone.blockAt(position);
            if (state != null && state.key().equals(KEY)) {
                redstone.updateNeighbors(position, KEY);
                redstone.updateNeighbors(position.relative(BlockFace.DOWN), KEY);
            }
        });
    }
}
