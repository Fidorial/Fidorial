package fr.euphyllia.fidorial.server.world.block.redstone;

import fr.fidorial.registry.TypedKey;
import fr.fidorial.sound.SoundEventDefinition;
import fr.fidorial.world.BlockFace;
import fr.fidorial.world.block.BlockData;
import fr.fidorial.world.block.BlockPlaceContext;
import fr.fidorial.world.block.BlockProperties;
import fr.fidorial.world.block.BlockType;
import fr.fidorial.world.block.data.Bisected;
import fr.fidorial.world.block.data.Directional;

/// A trapdoor, opening from the top or from the bottom of its block. Only redstone opens an iron one.
///
/// Source: [Redstone components](https://minecraft.wiki/w/Redstone_components).
public final class TrapdoorBlock extends OpeningBlock {

    TrapdoorBlock(final TypedKey<BlockType> key, final BlockMaterial material) {
        super(key, material);
    }

    @Override
    TypedKey<SoundEventDefinition> sound(final boolean open) {
        return material.trapdoor(open);
    }

    /// Hinges the trapdoor on the side clicked, in the half clicked; on the floor or the ceiling, its hinge is
    /// away from the player.
    @Override
    public BlockData placementState(final BlockPlaceContext context) {
        final BlockFace clicked = context.clickedFace();
        final boolean powered = redstone(context).hasNeighborSignal(context.pos());
        final BlockData trapdoor = type().defaultData();
        final BlockData facing = trapdoor instanceof final Directional directional
                ? directional.withFacing(clicked.isHorizontal() ? clicked : context.horizontalFacing().opposite())
                : trapdoor;
        return following(facing, powered)
                .with(BlockProperties.HALF, context.upperHalf() ? Bisected.Half.TOP : Bisected.Half.BOTTOM)
                .with(BlockProperties.WATERLOGGED, context.intoWater());
    }
}
