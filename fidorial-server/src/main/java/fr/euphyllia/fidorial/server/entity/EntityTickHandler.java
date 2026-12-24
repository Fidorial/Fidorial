package fr.euphyllia.fidorial.server.entity;

import fr.euphyllia.fidorial.server.FidorialServer;
import fr.euphyllia.fidorial.server.entity.mob.AbstractMovingMob;
import fr.euphyllia.fidorial.server.entity.player.ServerPlayer;
import fr.euphyllia.fidorial.server.schedulers.ThreadedRegionRegionizer;
import fr.euphyllia.fidorial.server.world.ServerWorld;
import fr.euphyllia.fidorial.server.world.ServerWorldManager;
import fr.euphyllia.fidorial.server.world.block.redstone.Contacts;
import fr.fidorial.scheduler.RegionTickHandler;
import fr.fidorial.world.portal.PortalEngine;
import net.kyori.adventure.key.Key;
import net.kyori.adventure.text.logger.slf4j.ComponentLogger;

import java.util.List;

public final class EntityTickHandler implements RegionTickHandler {

    private static final ComponentLogger LOGGER = ComponentLogger.logger(EntityTickHandler.class);

    private final ServerWorldManager worldManager;
    private final FidorialServer server;

    public EntityTickHandler(final ServerWorldManager worldManager, final FidorialServer fidorialServer) {
        this.worldManager = worldManager;
        this.server = fidorialServer;
    }

    @Override
    public void tick(final Key worldId, final int sectionX, final int sectionZ, final long currentTick) {
        // looked up every tick, not kept: a world unloaded then loaded again is another one under the same key
        final ServerWorld world = worldManager.world(worldId);
        if (world == null) {
            return;
        }
        final EntityTracker tracker = server.entities().tracker();
        final List<ServerPlayer> players = server.players().online();
        final boolean gameTick = ThreadedRegionRegionizer.isGameTick();
        final PortalEngine portals = server.worlds().portals();
        boolean occupied = false;

        for (final AbstractEntity entity : world.entityManager().inSection(sectionX, sectionZ)) {
            if (entity.isRemoved()) {
                continue;
            }
            occupied = occupied || world.isChunkLoaded(entity.chunk().x(), entity.chunk().z());
            // the tasks of plugins count the ticks of the region, frozen game or not
            entity.tickRepeatingTasks(currentTick);
            if (entity.isRemoved() || !gameTick && !(entity instanceof ServerPlayer)) {
                continue;
            }
            try {
                entity.tick(currentTick);
                if (gameTick) {
                    Contacts.touch(world, entity);
                }
                if (entity instanceof final AbstractMovingMob mob) {
                    server.debug().entities().tick(mob);
                }
            } catch (final Throwable t) {
                LOGGER.error("Error during tick of {}", entity, t);
            }
            try {
                // after the entity moved: the portal blocks it stands in now count from the next tick
                portals.tick(entity);
            } catch (final Throwable t) {
                LOGGER.error("Error during the portal tick of {}", entity, t);
            }
            if (!players.isEmpty() && EntityTracker.shouldUpdate(entity, currentTick)) {
                try {
                    tracker.update(entity, players);
                } catch (final Throwable t) {
                    LOGGER.error("Error while tracking {}", entity, t);
                }
            }
        }
        if (occupied) {
            // for as long as there is any: an item falls and lit TNT explodes where no player nor mob stands
            server.workers().regionizer().keepActive(worldId, sectionX, sectionZ);
        }
    }
}
