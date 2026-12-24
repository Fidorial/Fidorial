package fr.euphyllia.fidorial.server.world.block.redstone;

import fr.euphyllia.fidorial.server.world.chunk.BlockState;
import fr.fidorial.entity.player.Player;
import fr.fidorial.math.BlockPosition;
import fr.fidorial.registry.TypedKey;
import fr.fidorial.registry.keys.BlockTypeTagKeys;
import fr.fidorial.sound.SoundEventDefinition;
import fr.fidorial.world.BlockFace;
import fr.fidorial.world.block.BlockData;
import fr.fidorial.world.block.BlockGetter;
import fr.fidorial.world.block.BlockPlaceContext;
import fr.fidorial.world.block.BlockProperties;
import fr.fidorial.world.block.BlockType;
import fr.fidorial.world.block.data.Directional;
import fr.fidorial.world.redstone.RedstoneWorld;
import org.jspecify.annotations.Nullable;

/// A fence gate. Opened by hand, it swings away from the player. Between two walls, it sits a little lower.
///
/// Source: [Redstone components](https://minecraft.wiki/w/Redstone_components).
public final class FenceGateBlock extends OpeningBlock {

    FenceGateBlock(final TypedKey<BlockType> key, final BlockMaterial material) {
        super(key, material);
    }

    @Override
    TypedKey<SoundEventDefinition> sound(final boolean open) {
        return material.fenceGate(open);
    }

    @Override
    public @Nullable BlockData placementState(final BlockPlaceContext context) {
        if (!(type().defaultData() instanceof final Directional gate)) {
            return null;
        }
        final RedstoneWorld world = redstone(context);
        final boolean powered = world.hasNeighborSignal(context.pos());
        final BlockFace facing = context.horizontalFacing();
        return following(gate.withFacing(facing), powered)
                .with(BlockProperties.IN_WALL, isBetweenWalls(world, context.pos(), facing));
    }

    private static boolean isBetweenWalls(final BlockGetter world, final BlockPosition position, final BlockFace facing) {
        final BlockFace side = facing.clockwise();
        return isWall(world.blockAt(position.relative(side))) || isWall(world.blockAt(position.relative(side.opposite())));
    }

    private static boolean isWall(final @Nullable BlockData state) {
        return state != null && BlockState.of(state).isTagged(BlockTypeTagKeys.WALLS);
    }

    @Override
    BlockData turnedBy(final Player player, final BlockData state, final boolean open) {
        final BlockFace away = BlockFace.fromYaw(player.location().yaw());
        return open && facing(state) == away.opposite() ? ((Directional) state).withFacing(away) : state;
    }

    @Override
    public BlockData updateShape(final RedstoneWorld world, final BlockPosition position, final BlockData state,
                                 final BlockFace direction, final BlockData neighbor) {
        return state instanceof final Directional gate && direction.isHorizontal()
                && direction != gate.getFacing() && direction != gate.getFacing().opposite()
                ? state.with(BlockProperties.IN_WALL, isBetweenWalls(world, position, gate.getFacing()))
                : state;
    }
}
