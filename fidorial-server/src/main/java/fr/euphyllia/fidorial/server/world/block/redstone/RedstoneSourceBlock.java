package fr.euphyllia.fidorial.server.world.block.redstone;

import fr.fidorial.math.BlockPosition;
import fr.fidorial.registry.keys.BlockTypeKeys;
import fr.fidorial.world.BlockFace;
import fr.fidorial.world.block.BlockData;
import fr.fidorial.world.redstone.SignalGetter;

/// The block of redstone: always on, it powers what is next to it, but no block through.
///
/// Source: [Redstone components](https://minecraft.wiki/w/Redstone_components).
public final class RedstoneSourceBlock extends SignalBlock {

    public static final RedstoneSourceBlock INSTANCE = new RedstoneSourceBlock();

    private RedstoneSourceBlock() {
        super(BlockTypeKeys.REDSTONE_BLOCK);
    }

    @Override
    public int signal(final SignalGetter world, final BlockPosition position, final BlockData state, final BlockFace direction) {
        return FULL_SIGNAL;
    }
}
