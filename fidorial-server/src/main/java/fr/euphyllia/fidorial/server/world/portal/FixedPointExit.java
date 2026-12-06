package fr.euphyllia.fidorial.server.world.portal;

import fr.euphyllia.fidorial.server.entity.player.ServerPlayer;
import fr.euphyllia.fidorial.server.world.ServerWorld;
import fr.fidorial.math.Location;
import fr.fidorial.world.portal.PortalExit;
import net.kyori.adventure.text.logger.slf4j.ComponentLogger;
import org.jspecify.annotations.Nullable;

import java.util.Optional;
import java.util.concurrent.CompletableFuture;

/**
 * At a set point of the world gone to, looking a set way, on a platform built for the traveller:
 * {@link fr.fidorial.world.portal.PortalType.Builder.Exit#fixedPoint}.
 *
 * <p>A player comes out at the point of the players, any other entity at the other one; each keeps
 * the way it looks up or down. The {@code platform}, when there is one, is built before, whenever
 * building is allowed; the blocks in its way break with their drops. The traveller comes out whether
 * it could be built or not.</p>
 *
 * @param x        where any entity but a player comes out
 * @param y        where any entity but a player comes out
 * @param z        where any entity but a player comes out
 * @param playerX  where a player comes out
 * @param playerY  where a player comes out
 * @param playerZ  where a player comes out
 * @param yaw      the way the traveller looks once out
 * @param platform the platform built, {@code null} for none
 */
record FixedPointExit(double x, double y, double z, double playerX, double playerY, double playerZ, float yaw,
                      @Nullable Platform platform) implements ExitRule {

    private static final ComponentLogger LOGGER = ComponentLogger.logger(FixedPointExit.class);

    @Override
    public CompletableFuture<Optional<PortalExit>> exit(final Request request) {
        final ServerWorld to = request.to();
        final boolean player = request.entity() instanceof ServerPlayer;
        final double outX = player ? playerX : x;
        final double outY = player ? playerY : y;
        final double outZ = player ? playerZ : z;
        final CompletableFuture<Boolean> ground = platform != null && request.create()
                ? request.engine().buildPlatform(to, request.type(), platform, request.entity())
                : to.chunkAsync(((int) Math.floor(outX)) >> 4, ((int) Math.floor(outZ)) >> 4).thenApply(_ -> true);
        return ground
                .exceptionally(failure -> {
                    LOGGER.error("Could not get the exit at {}, {}, {} in {} ready for {}", outX, outY, outZ, to.key(),
                            request.entity(), failure);
                    return false;
                })
                .thenApply(_ -> Optional.of(new ExitPoint(null,
                        origin -> Location.of(to, outX, outY, outZ, yaw, origin.pitch()))));
    }
}
