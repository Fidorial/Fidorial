package fr.euphyllia.fidorial.server.world.block.redstone;

import fr.euphyllia.fidorial.server.entity.AbstractEntity;
import fr.fidorial.math.BlockPosition;
import fr.fidorial.world.block.BlockData;
import fr.fidorial.world.redstone.RedstoneWorld;

/// A block that reacts to the projectiles hitting it. [ProjectileHits] tells it of them.
interface HitBlock {

    /// Called when a projectile hits the block, on the thread owning both.
    ///
    /// @param world      the redstone of the world of the block
    /// @param position   where the block is
    /// @param state      the state of the block
    /// @param projectile the projectile
    /// @param x          where it hits along the x axis
    /// @param y          where it hits along the y axis
    /// @param z          where it hits along the z axis
    void hit(RedstoneWorld world, BlockPosition position, BlockData state, AbstractEntity projectile, double x, double y, double z);
}
