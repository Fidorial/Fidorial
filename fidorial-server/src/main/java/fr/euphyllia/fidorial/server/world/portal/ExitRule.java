package fr.euphyllia.fidorial.server.world.portal;

import fr.euphyllia.fidorial.server.entity.AbstractEntity;
import fr.euphyllia.fidorial.server.world.ServerWorld;
import fr.fidorial.math.BlockPosition;
import fr.fidorial.world.portal.PortalExit;

import java.util.Optional;
import java.util.concurrent.CompletableFuture;

/**
 * Where a traveller comes out: the exit of a type, or of one of its links.
 */
sealed interface ExitRule permits LinkedPortalExit, FixedPointExit, SpawnExit {

    /**
     * Works out the exit of a traveller, building what it needs.
     *
     * @param request who travels, from where to where
     * @return a future completed with the exit, empty when there is none
     */
    CompletableFuture<Optional<PortalExit>> exit(Request request);

    /**
     * Who travels, from where to where.
     *
     * @param type   the type of the portal
     * @param engine the engine building and handing over
     * @param entity the traveller, read on its thread
     * @param from   the world of the portal it goes in through
     * @param entry  the portal block it goes in through
     * @param to     the world it goes to
     * @param create whether what the exit needs may be built
     */
    record Request(BuiltPortalType type, FidorialPortalEngine engine, AbstractEntity entity, ServerWorld from,
                   BlockPosition entry, ServerWorld to, boolean create) {
    }
}
