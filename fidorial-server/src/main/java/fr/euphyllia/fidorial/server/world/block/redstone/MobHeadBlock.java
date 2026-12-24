package fr.euphyllia.fidorial.server.world.block.redstone;

import fr.fidorial.math.BlockPosition;
import fr.fidorial.registry.TypedKey;
import fr.fidorial.registry.keys.BlockTypeKeys;
import fr.fidorial.world.block.BlockData;
import fr.fidorial.world.block.BlockProperties;
import fr.fidorial.world.block.BlockType;
import fr.fidorial.world.redstone.RedstoneWorld;

import java.util.List;

/// The head of a dragon or of a piglin: it moves for as long as it is powered, which the client shows.
///
/// Source: [Redstone components](https://minecraft.wiki/w/Redstone_components).
final class MobHeadBlock extends PoweredBlock {

    static final List<MobHeadBlock> ALL = List.of(
            new MobHeadBlock(BlockTypeKeys.DRAGON_HEAD), new MobHeadBlock(BlockTypeKeys.DRAGON_WALL_HEAD),
            new MobHeadBlock(BlockTypeKeys.PIGLIN_HEAD), new MobHeadBlock(BlockTypeKeys.PIGLIN_WALL_HEAD));

    private MobHeadBlock(final TypedKey<BlockType> key) {
        super(key);
    }

    @Override
    public void onPlace(final RedstoneWorld world, final BlockPosition position, final BlockData state, final BlockData previous) {
        if (isPutDown(state, previous)) {
            neighborChanged(world, position, state, key());
        }
    }

    @Override
    void switched(final RedstoneWorld world, final BlockPosition position, final BlockData state, final boolean powered) {
        world.setBlock(position, state.with(BlockProperties.POWERED, powered), RedstoneWorld.Update.SHAPES);
    }
}
