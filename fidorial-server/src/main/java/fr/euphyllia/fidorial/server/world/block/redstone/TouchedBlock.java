package fr.euphyllia.fidorial.server.world.block.redstone;

import fr.euphyllia.fidorial.server.entity.AbstractEntity;
import fr.fidorial.math.BlockPosition;
import fr.fidorial.world.block.BlockData;
import fr.fidorial.world.redstone.RedstoneWorld;

/// A block that reacts to the entities in its space: a pressure plate, a tripwire, a wooden button an arrow
/// hits. [Contacts] tells it of them.
interface TouchedBlock {

    /// Called on every game tick for each entity whose hitbox reaches into the space of the block, on the
    /// thread owning both.
    ///
    /// @param world    the redstone of the world of the block
    /// @param position where the block is
    /// @param state    the state of the block
    /// @param entity   the entity
    void touched(RedstoneWorld world, BlockPosition position, BlockData state, AbstractEntity entity);
}
