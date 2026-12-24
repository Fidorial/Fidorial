package fr.euphyllia.fidorial.server.world.block.redstone;

import fr.euphyllia.fidorial.server.entity.AbstractEntity;
import fr.euphyllia.fidorial.server.world.ServerWorld;
import fr.fidorial.math.BlockPosition;
import fr.fidorial.registry.keys.BlockTypeKeys;
import fr.fidorial.world.block.BlockData;
import fr.fidorial.world.redstone.RedstoneWorld;

/// Tells the blocks projectiles hit of it.
public final class ProjectileHits {

    private ProjectileHits() {
        throw new UnsupportedOperationException("ProjectileHits cannot be instantiated.");
    }

    /// Lets a block react to a projectile hitting it.
    ///
    /// @param world      the world of the block
    /// @param position   where the block is
    /// @param projectile the projectile, owned by the calling thread
    /// @param burning    whether the projectile is on fire
    /// @param x          where it hits along the x axis
    /// @param y          where it hits along the y axis
    /// @param z          where it hits along the z axis
    public static void hit(final ServerWorld world, final BlockPosition position, final AbstractEntity projectile, final boolean burning,
                           final double x, final double y, final double z) {
        if (!world.scheduler().isOwnedByCurrentThread(world.key(), position.chunk())) {
            return;
        }
        final RedstoneWorld redstone = RedstoneBlock.redstone(world);
        final BlockData state = redstone.blockAt(position);
        if (state == null) {
            return;
        }
        if (burning && state.key().equals(BlockTypeKeys.TNT)) {
            TntBlock.burn(world, position);
        } else if (BuiltinRedstone.behaviour(state) instanceof final HitBlock block) {
            block.hit(redstone, position, state, projectile, x, y, z);
        }
    }
}
