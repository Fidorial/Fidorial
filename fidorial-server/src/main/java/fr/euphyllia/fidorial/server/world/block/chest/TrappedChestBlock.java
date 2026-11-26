package fr.euphyllia.fidorial.server.world.block.chest;

import fr.fidorial.registry.TypedKey;
import fr.fidorial.registry.keys.BlockTypeKeys;
import fr.fidorial.registry.keys.SoundEventKeys;
import fr.fidorial.world.block.BlockType;

/**
 * The trapped chest: a chest of its own family, which powers nothing without redstone.
 */
public final class TrappedChestBlock extends ChestBlock {

    public static final TypedKey<BlockType> KEY = BlockTypeKeys.TRAPPED_CHEST;

    public static final TrappedChestBlock INSTANCE = new TrappedChestBlock();

    private TrappedChestBlock() {
        super(KEY, ChestFamily.TRAPPED, 0, false, SoundEventKeys.BLOCK_CHEST_OPEN, SoundEventKeys.BLOCK_CHEST_CLOSE);
    }
}
