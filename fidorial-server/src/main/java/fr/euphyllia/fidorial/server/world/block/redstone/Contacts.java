package fr.euphyllia.fidorial.server.world.block.redstone;

import fr.euphyllia.fidorial.server.combat.Hitboxes;
import fr.euphyllia.fidorial.server.entity.AbstractEntity;
import fr.euphyllia.fidorial.server.entity.physics.BlockCollider;
import fr.euphyllia.fidorial.server.entity.player.ServerPlayer;
import fr.euphyllia.fidorial.server.world.ServerWorld;
import fr.euphyllia.fidorial.server.world.chunk.BlockState;
import fr.euphyllia.fidorial.server.world.chunk.ChunkColumn;
import fr.fidorial.entity.GameMode;
import fr.fidorial.math.BlockPosition;
import fr.fidorial.math.Position;
import fr.fidorial.world.redstone.RedstoneBehaviour;
import fr.fidorial.world.redstone.RedstoneWorld;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Predicate;

/// Which entities are in the space of the blocks that react to them.
public final class Contacts {

    private Contacts() {
        throw new UnsupportedOperationException("Contacts cannot be instantiated.");
    }

    /// Lets the blocks an entity is in react to it, once it moved. Spectators touch nothing.
    ///
    /// @param world  the world of the entity
    /// @param entity the entity, owned by the calling thread
    public static void touch(final ServerWorld world, final AbstractEntity entity) {
        if (!canTouch(entity)) {
            return;
        }
        final BlockCollider.Box box = Hitboxes.box(entity, 0.0);
        final int toX = (int) Math.floor(box.maxX());
        final int toY = Math.min((int) Math.floor(box.maxY()), world.minY() + world.height() - 1);
        final int toZ = (int) Math.floor(box.maxZ());
        for (int x = (int) Math.floor(box.minX()); x <= toX; x++) {
            for (int z = (int) Math.floor(box.minZ()); z <= toZ; z++) {
                final ChunkColumn column = world.loadedColumn(x >> 4, z >> 4);
                if (column == null) {
                    continue;
                }
                for (int y = Math.max((int) Math.floor(box.minY()), world.minY()); y <= toY; y++) {
                    final BlockState state = column.getBlock(x & 15, y, z & 15);
                    if (state.isAir()) {
                        continue;
                    }
                    final RedstoneBehaviour behaviour = BuiltinRedstone.behaviour(state.data());
                    if (behaviour instanceof final TouchedBlock touched && !entity.isRemoved()) {
                        final BlockPosition position = Position.block(x, y, z);
                        if (world.scheduler().isOwnedByCurrentThread(world.key(), position.chunk())) {
                            touched.touched(RedstoneBlock.redstone(world), position, state.data(), entity);
                        }
                    }
                }
            }
        }
    }

    private static boolean canTouch(final AbstractEntity entity) {
        return !entity.isRemoved()
                && !(entity instanceof final ServerPlayer player
                && (player.gameMode() == GameMode.SPECTATOR || player.isDead() || player.isAwaitingRespawn()));
    }

    /// {@return {@code true} if the hitbox of an entity reaches into a part of a block}
    static boolean touches(final AbstractEntity entity, final BlockPosition position, final Zone zone) {
        return canTouch(entity) && Hitboxes.overlap(Hitboxes.box(entity, 0.0), zone.at(position));
    }

    /// {@return the entities reaching into a part of a block, owned by the calling thread}
    ///
    /// @param counted which entities count
    static List<AbstractEntity> entities(final RedstoneWorld world, final BlockPosition position, final Zone zone,
                                         final Predicate<AbstractEntity> counted) {
        final List<AbstractEntity> found = new ArrayList<>();
        if (world.world() instanceof final ServerWorld serverWorld) {
            serverWorld.entityManager().forEachInChunkRange(position.chunkX(), position.chunkZ(), 1, entity -> {
                if (counted.test(entity) && touches(entity, position, zone) && entity.isOwnedByCurrentThread()) {
                    found.add(entity);
                }
            });
        }
        return found;
    }

    /// A part of a block, from `0` to `1` along each axis.
    record Zone(double minX, double minY, double minZ, double maxX, double maxY, double maxZ) {

        BlockCollider.Box at(final BlockPosition position) {
            return new BlockCollider.Box(position.blockX() + minX, position.blockY() + minY, position.blockZ() + minZ,
                    position.blockX() + maxX, position.blockY() + maxY, position.blockZ() + maxZ);
        }
    }
}
