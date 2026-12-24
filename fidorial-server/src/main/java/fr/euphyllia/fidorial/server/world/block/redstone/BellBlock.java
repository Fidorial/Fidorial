package fr.euphyllia.fidorial.server.world.block.redstone;

import fr.euphyllia.fidorial.server.world.block.BlockEffects;
import fr.euphyllia.fidorial.server.world.block.SimpleBlock;
import fr.fidorial.entity.player.Player;
import fr.fidorial.math.BlockPosition;
import fr.fidorial.math.Location;
import fr.fidorial.registry.keys.BlockTypeKeys;
import fr.fidorial.registry.keys.GameEventKeys;
import fr.fidorial.registry.keys.SoundEventKeys;
import fr.fidorial.world.BlockFace;
import fr.fidorial.world.block.BlockData;
import fr.fidorial.world.block.BlockPlaceContext;
import fr.fidorial.world.block.BlockProperties;
import fr.fidorial.world.block.data.Directional;
import fr.fidorial.world.block.property.BellMount;
import fr.fidorial.world.redstone.RedstoneWorld;
import fr.fidorial.world.redstone.SupportType;
import org.jspecify.annotations.Nullable;

/// The bell: it rings once for each signal, or when a player uses it.
///
/// Sources: [Redstone components](https://minecraft.wiki/w/Redstone_components), and its ringing in
/// [Block actions](https://minecraft.wiki/w/Java_Edition_protocol/Block_actions).
public final class BellBlock extends PoweredBlock {

    public static final BellBlock INSTANCE = new BellBlock();

    /// The block event of a bell ringing; its data is the side it was hit on.
    private static final int RING = 1;

    private BellBlock() {
        super(BlockTypeKeys.BELL);
    }

    /// Stands the bell on the floor, hangs it from the ceiling, or between two walls.
    @Override
    public @Nullable BlockData placementState(final BlockPlaceContext context) {
        if (!(SimpleBlock.placementState(type(), context) instanceof final Directional bell)) {
            return null;
        }
        final RedstoneWorld world = redstone(context);
        final BlockFace held = context.clickedFace().opposite();
        if (held.isHorizontal() && isHeld(world, context.pos(), held, SupportType.FULL)) {
            final boolean both = isHeld(world, context.pos(), held.opposite(), SupportType.FULL);
            return bell.withFacing(held).with(BlockProperties.ATTACHMENT, both ? BellMount.DOUBLE_WALL : BellMount.SINGLE_WALL);
        }
        final BlockData standing = bell.withFacing(context.horizontalFacing());
        if (held != BlockFace.UP && isHeld(world, context.pos(), BlockFace.DOWN, SupportType.FULL)) {
            return standing.with(BlockProperties.ATTACHMENT, BellMount.FLOOR);
        }
        return isHeld(world, context.pos(), BlockFace.UP, SupportType.CENTER)
                ? standing.with(BlockProperties.ATTACHMENT, BellMount.CEILING)
                : null;
    }

    @Override
    public boolean use(final Player player, final BlockPosition position, final BlockData data) {
        ring(redstone(player.world()), position, sideFacing(player.location(), position));
        return true;
    }

    /// {@return the side of a block a player stands on}
    private static BlockFace sideFacing(final Location player, final BlockPosition position) {
        final double dx = player.x() - (position.blockX() + 0.5);
        final double dz = player.z() - (position.blockZ() + 0.5);
        if (Math.abs(dx) > Math.abs(dz)) {
            return dx > 0.0 ? BlockFace.EAST : BlockFace.WEST;
        }
        return dz > 0.0 ? BlockFace.SOUTH : BlockFace.NORTH;
    }

    private void ring(final RedstoneWorld world, final BlockPosition position, final BlockFace side) {
        world.blockEvent(position, key(), RING, side.ordinal());
    }

    @Override
    public boolean triggerEvent(final RedstoneWorld world, final BlockPosition position, final BlockData state,
                                final int type, final int data) {
        if (type != RING) {
            return false;
        }
        BlockEffects.sound(world.world(), position, SoundEventKeys.BLOCK_BELL_USE, 2.0f, 1.0f);
        BlockEffects.gameEvent(world.world(), GameEventKeys.BLOCK_CHANGE, position);
        return true;
    }

    @Override
    void switched(final RedstoneWorld world, final BlockPosition position, final BlockData state, final boolean powered) {
        if (powered) {
            ring(world, position, state instanceof final Directional bell ? bell.getFacing() : BlockFace.NORTH);
        }
        world.setBlock(position, state.with(BlockProperties.POWERED, powered), RedstoneWorld.Update.SHAPES);
    }
}
