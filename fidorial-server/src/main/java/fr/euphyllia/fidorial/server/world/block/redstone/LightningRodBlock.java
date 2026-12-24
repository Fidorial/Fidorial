package fr.euphyllia.fidorial.server.world.block.redstone;

import fr.euphyllia.fidorial.server.world.block.SimpleBlock;
import fr.fidorial.math.BlockPosition;
import fr.fidorial.registry.TypedKey;
import fr.fidorial.world.BlockFace;
import fr.fidorial.world.block.BlockData;
import fr.fidorial.world.block.BlockPlaceContext;
import fr.fidorial.world.block.BlockType;
import fr.fidorial.world.block.data.Directional;
import fr.fidorial.world.block.data.Powerable;
import fr.fidorial.world.redstone.RedstoneWorld;
import fr.fidorial.world.redstone.SignalGetter;

/// The lightning rod: struck, it gives a full signal for eight game ticks, powering the block it stands on
/// through.
///
/// No lightning strikes this server yet: whatever brings it calls [#strike].
///
/// Source: [Redstone components](https://minecraft.wiki/w/Redstone_components).
public final class LightningRodBlock extends SignalBlock {

    private static final int STRUCK_TICKS = 8;

    LightningRodBlock(final TypedKey<BlockType> key) {
        super(key);
    }

    @Override
    public BlockData placementState(final BlockPlaceContext context) {
        final BlockData rod = SimpleBlock.placementState(type(), context);
        return rod instanceof final Directional directional ? directional.withFacing(context.clickedFace()) : rod;
    }

    /// {@return the side of the rod the block it stands on is on}
    private static BlockFace holderSide(final BlockData state) {
        return facing(state).opposite();
    }

    @Override
    public int signal(final SignalGetter world, final BlockPosition position, final BlockData state, final BlockFace direction) {
        return ((Powerable) state).isPowered() ? FULL_SIGNAL : 0;
    }

    @Override
    public int directSignal(final SignalGetter world, final BlockPosition position, final BlockData state, final BlockFace direction) {
        return direction == holderSide(state).opposite() ? signal(world, position, state, direction) : 0;
    }

    /// Lets a rod struck by lightning give its signal.
    ///
    /// @param world    the redstone of the world of the rod
    /// @param position where the rod is
    /// @param state    the state of the rod
    public void strike(final RedstoneWorld world, final BlockPosition position, final BlockData state) {
        if (turn(world, position, state, true)) {
            world.scheduleTick(position, key(), STRUCK_TICKS);
        }
    }

    @Override
    public void tick(final RedstoneWorld world, final BlockPosition position, final BlockData state) {
        turn(world, position, state, false);
    }

    private boolean turn(final RedstoneWorld world, final BlockPosition position, final BlockData state, final boolean on) {
        final Powerable rod = (Powerable) state;
        return rod.isPowered() != on && turn(world, position, rod, on, holderSide(state));
    }

    @Override
    public void onPlace(final RedstoneWorld world, final BlockPosition position, final BlockData state, final BlockData previous) {
        if (isPutDown(state, previous) && ((Powerable) state).isPowered() && !world.hasScheduledTick(position, key())) {
            world.scheduleTick(position, key(), STRUCK_TICKS);
        }
    }

    @Override
    public void onRemoved(final RedstoneWorld world, final BlockPosition position, final BlockData state) {
        if (((Powerable) state).isPowered()) {
            tellThrough(world, position, holderSide(state));
        }
    }
}
