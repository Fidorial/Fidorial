package fr.euphyllia.fidorial.server.world.block.redstone;

import fr.euphyllia.fidorial.server.entity.AbstractEntity;
import fr.euphyllia.fidorial.server.entity.projectile.ArrowProjectileEntity;
import fr.euphyllia.fidorial.server.world.redstone.RedstoneEvents;
import fr.fidorial.math.BlockPosition;
import fr.fidorial.registry.keys.BlockTypeKeys;
import fr.fidorial.world.BlockFace;
import fr.fidorial.world.block.BlockData;
import fr.fidorial.world.block.BlockProperties;
import fr.fidorial.world.redstone.RedstoneWorld;
import fr.fidorial.world.redstone.SignalGetter;

/// The target: hit by a projectile, it gives a signal for twenty game ticks, eight for anything but an arrow
/// or a trident, the stronger the closer to the middle of its face. Dust always connects to it.
///
/// Source: [Redstone components](https://minecraft.wiki/w/Redstone_components).
public final class TargetBlock extends SignalBlock implements HitBlock {

    public static final TargetBlock INSTANCE = new TargetBlock();

    private static final int ARROW_TICKS = 20;
    private static final int OTHER_TICKS = 8;

    private TargetBlock() {
        super(BlockTypeKeys.TARGET);
    }

    @Override
    public int signal(final SignalGetter world, final BlockPosition position, final BlockData state, final BlockFace direction) {
        return state.get(BlockProperties.POWER);
    }

    @Override
    public void hit(final RedstoneWorld world, final BlockPosition position, final BlockData state, final AbstractEntity projectile,
                    final double x, final double y, final double z) {
        if (world.hasScheduledTick(position, key())) {
            return; // still shaking from the last hit
        }
        final int level = level(x - position.blockX() - 0.5, y - position.blockY() - 0.5, z - position.blockZ() - 0.5);
        if (switchTo(world, position, state, level)) {
            world.scheduleTick(position, key(), projectile instanceof ArrowProjectileEntity ? ARROW_TICKS : OTHER_TICKS);
        }
    }

    /// {@return the signal of a hit}: fifteen in the middle of the face, one at its edge
    ///
    /// @param dx how far from the middle of the block it landed along the x axis
    /// @param dy how far from the middle of the block it landed along the y axis
    /// @param dz how far from the middle of the block it landed along the z axis
    static int level(final double dx, final double dy, final double dz) {
        final double x = Math.abs(dx);
        final double y = Math.abs(dy);
        final double z = Math.abs(dz);
        // the axis the face hit is across is the farthest from the middle: what counts is the next one
        final double fromMiddle = Math.max(Math.min(x, y), Math.min(Math.max(x, y), z));
        return Math.clamp((int) Math.ceil(FULL_SIGNAL * (1.0 - 2.0 * fromMiddle)), 1, FULL_SIGNAL);
    }

    @Override
    public void tick(final RedstoneWorld world, final BlockPosition position, final BlockData state) {
        switchTo(world, position, state, 0);
    }

    private static boolean switchTo(final RedstoneWorld world, final BlockPosition position, final BlockData state, final int level) {
        return RedstoneEvents.output(world.world(), position, state, state.get(BlockProperties.POWER), level)
                && world.setBlock(position, state.with(BlockProperties.POWER, level), RedstoneWorld.Update.NEIGHBORS);
    }

    /// A target put down mid-signal, without the tick that would end it, stops at once.
    @Override
    public void onPlace(final RedstoneWorld world, final BlockPosition position, final BlockData state, final BlockData previous) {
        if (isPutDown(state, previous) && state.get(BlockProperties.POWER) > 0 && !world.hasScheduledTick(position, key())) {
            world.setBlock(position, state.with(BlockProperties.POWER, 0), RedstoneWorld.Update.NEIGHBORS);
        }
    }
}
