package fr.euphyllia.fidorial.server.world.portal;

import fr.euphyllia.fidorial.server.world.ServerWorld;
import fr.euphyllia.fidorial.server.world.chunk.BlockState;
import fr.fidorial.math.BlockPosition;
import fr.fidorial.math.Location;
import fr.fidorial.math.Position;
import fr.fidorial.world.World;
import fr.fidorial.world.block.BlockData;
import fr.fidorial.world.block.data.Orientable;
import fr.fidorial.world.portal.PortalExit;
import net.kyori.adventure.text.logger.slf4j.ComponentLogger;
import org.jspecify.annotations.Nullable;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.CompletionException;
import java.util.function.Predicate;

/**
 * Out of a portal of the same type near the point matching the one the traveller leaves, the
 * coordinates scaled by the worlds; one is built when none stands there:
 * {@link fr.fidorial.world.portal.PortalType.Builder.Exit#linkedPortal}. Only for a portal of the
 * {@link FrameShape}.
 *
 * <p>The portal blocks of the type are recorded as points of interest named {@code poi} in the
 * region files of each world, so that one is found without loading the chunks around. They are
 * looked for within {@code searchRadius} blocks of the point, along X and Z, in a world of scale 1;
 * a world whose coordinates are scaled up looks as much less far. Without {@code create}, nothing is
 * ever built.</p>
 *
 * @param poi          the name of the points of interest of the portal blocks
 * @param searchRadius how far around the point a portal is looked for, in a world of scale 1
 * @param create       how a portal is built, {@code null} to build none
 */
record LinkedPortalExit(String poi, int searchRadius, @Nullable Create create) implements ExitRule {

    private static final ComponentLogger LOGGER = ComponentLogger.logger(LinkedPortalExit.class);

    /**
     * How a portal is built: see {@link ExitPortals}.
     *
     * @param frame       the block of the frame
     * @param floor       the block of the floor built in the air
     * @param room        the block filling the room cleared above the floor
     * @param replaceable the blocks a portal may take the place of
     * @param width       how wide the portal is
     * @param height      how high the portal is
     * @param radius      how far around the point a spot is looked for, along X and Z
     * @param lowestFloor the lowest a floor built in the air stands
     * @param headroom    how far below the top of the world a floor built in the air stands at least
     */
    record Create(BlockData frame, BlockData floor, BlockData room, Predicate<BlockState> replaceable, int width,
                  int height,
                  int radius, int lowestFloor, int headroom) {
    }

    /**
     * A portal a traveller comes out of.
     *
     * @param portal the rectangle its portal blocks fill
     * @param frame  the same, as plugins see it
     */
    private record Exit(PortalRectangle portal, FramePortal frame) {
    }

    @Override
    public CompletableFuture<Optional<PortalExit>> exit(final Request request) {
        final BuiltPortalType type = request.type();
        final FrameShape shape = (FrameShape) type.shape();
        final ServerWorld from = request.from();
        final ServerWorld to = request.to();

        // where the traveller stands in the portal it goes in through
        final BlockState entryState = FidorialPortalEngine.blockAt(from, request.entry());
        final PortalRectangle entryPortal;
        final Orientable.Axis entryAxis;
        if (entryState != null && type.isPortal(entryState)) {
            entryAxis = shape.axisOf(entryState);
            entryPortal = PortalRectangle.around(request.entry(), entryAxis,
                    block -> entryState.equals(FidorialPortalEngine.blockAt(from, block)), shape.reach());
        } else {
            entryAxis = Orientable.Axis.X;
            entryPortal = null;
        }
        final double width = request.entity().hitboxWidth();
        final double height = request.entity().hitboxHeight();
        final PortalCrossing crossing = PortalCrossing.of(entryPortal, request.entity().location(), width, height);
        final BlockPosition target = scale(request.entity().location(), from, to);
        final int radius = Math.max(0, (int) (searchRadius / to.dimensionType().coordinateScale()));
        final Create building = request.create() ? create : null;

        return closestPortal(request, type, shape, to, target, radius)
                .thenCompose(found -> found.isPresent() || building == null
                        ? CompletableFuture.completedFuture(found)
                        : build(request, shape, to, target, entryAxis, building))
                // on the thread owning the exit: the point is nudged out of what stands there
                .thenApply(found -> found.map(exit -> {
                    final double[] point = PortalCrossing.nudgeOut(to, crossing.exitPoint(exit.portal(), width, height), width, height);
                    final float turn = crossing.turn(exit.portal().axis());
                    return new ExitPoint(exit.frame(),
                            origin -> Location.of(to, point[0], point[1], point[2], origin.yaw() + turn, origin.pitch()));
                }));
    }

    /**
     * {@return a point scaled from one world to another}, kept within the world
     */
    static BlockPosition scale(final Position position, final World from, final World to) {
        final double factor = from.dimensionType().coordinateScale() / to.dimensionType().coordinateScale();
        final double maxCoordinate = ExitPortals.BORDER - 1.0E-5;
        final double x = Math.clamp(position.x() * factor, -ExitPortals.BORDER, maxCoordinate);
        final double z = Math.clamp(position.z() * factor, -ExitPortals.BORDER, maxCoordinate);
        return Position.block((int) Math.floor(x), (int) Math.floor(position.y()), (int) Math.floor(z));
    }

    /**
     * Looks for the closest portal around a point among those recorded: on a worker thread, as the
     * records may be read from the disk; then each in turn, the closest first, is looked at on the
     * thread of its region once its chunk is loaded, until one still stands.
     */
    private CompletableFuture<Optional<Exit>> closestPortal(final Request request, final BuiltPortalType type, final FrameShape shape,
                                                            final ServerWorld world, final BlockPosition around, final int radius) {
        return CompletableFuture.supplyAsync(() -> {
            try {
                return world.portalIndex().portalsAround(around, radius, poi);
            } catch (final IOException exception) {
                throw new CompletionException(exception);
            }
        }, request.engine().io()).thenCompose(candidates -> {
            final List<BlockPosition> sorted = new ArrayList<>(candidates.size());
            for (final BlockPosition candidate : candidates) {
                if (ExitPortals.isWithinBorder(candidate.blockX(), candidate.blockZ())) {
                    sorted.add(candidate);
                }
            }
            sorted.sort(Comparator.<BlockPosition>comparingDouble(candidate -> candidate.distanceSquared(around))
                    .thenComparingInt(BlockPosition::blockY));
            return firstStanding(type, shape, world, sorted, 0);
        });
    }

    private CompletableFuture<Optional<Exit>> firstStanding(final BuiltPortalType type, final FrameShape shape, final ServerWorld world,
                                                            final List<BlockPosition> candidates, final int index) {
        if (index >= candidates.size()) {
            return CompletableFuture.completedFuture(Optional.empty());
        }
        final BlockPosition candidate = candidates.get(index);
        return world.chunkAsync(candidate.chunkX(), candidate.chunkZ())
                .thenCompose(_ -> FidorialPortalEngine.onRegion(world, candidate.chunk(), () -> {
                    final BlockState state = FidorialPortalEngine.blockAt(world, candidate);
                    return state != null && type.isPortal(state) ? shape.axisOf(state) : null;
                }))
                .thenCompose(axis -> {
                    if (axis == null) {
                        // gone since it was recorded
                        world.portalIndex().blockChanged(candidate.blockX(), candidate.blockY(), candidate.blockZ(), null);
                        return firstStanding(type, shape, world, candidates, index + 1);
                    }
                    return loadAlong(world, candidate, axis, shape.reach())
                            .thenCompose(_ -> FidorialPortalEngine.onRegion(world, candidate.chunk(), () -> {
                                final BlockState state = FidorialPortalEngine.blockAt(world, candidate);
                                if (state == null || !type.isPortal(state)) {
                                    return Optional.<Exit>empty();
                                }
                                final PortalRectangle portal = PortalRectangle.around(candidate, shape.axisOf(state),
                                        block -> state.equals(FidorialPortalEngine.blockAt(world, block)), shape.reach());
                                return Optional.of(exitOf(type, world, shape, portal));
                            }))
                            .thenCompose(exit -> exit.isPresent()
                                    ? CompletableFuture.completedFuture(exit)
                                    : firstStanding(type, shape, world, candidates, index + 1));
                });
    }

    private static Exit exitOf(final BuiltPortalType type, final ServerWorld world, final FrameShape shape, final PortalRectangle portal) {
        return new Exit(portal, new FramePortal(type, world, shape, portal.axis(), portal.minCorner(), portal.width(),
                portal.height(), portal.width() * portal.height()));
    }

    /**
     * Loads the chunks a portal holding a block may spread through, along its axis.
     */
    private static CompletableFuture<Void> loadAlong(final ServerWorld world, final BlockPosition block, final Orientable.Axis axis,
                                                     final int reach) {
        final int stepX = axis == Orientable.Axis.X ? 1 : 0;
        final int stepZ = axis == Orientable.Axis.Z ? 1 : 0;
        final List<CompletableFuture<?>> loading = new ArrayList<>();
        for (int chunkX = (block.blockX() - reach * stepX) >> 4; chunkX <= (block.blockX() + reach * stepX) >> 4; chunkX++) {
            for (int chunkZ = (block.blockZ() - reach * stepZ) >> 4; chunkZ <= (block.blockZ() + reach * stepZ) >> 4; chunkZ++) {
                loading.add(world.chunkAsync(chunkX, chunkZ));
            }
        }
        return CompletableFuture.allOf(loading.toArray(CompletableFuture[]::new));
    }

    /**
     * Builds a portal around a point once the chunks around it are loaded, on the thread of their
     * region.
     */
    private CompletableFuture<Optional<Exit>> build(final Request request, final FrameShape shape, final ServerWorld world,
                                                    final BlockPosition around, final Orientable.Axis axis, final Create building) {
        return request.engine().buildAround(world, around, building.radius() + ExitPortals.MARGIN,
                () -> buildNow(request, shape, world, around, axis, building), Optional.empty());
    }

    /**
     * Builds the portal, on the thread owning every block it changes.
     */
    private Optional<Exit> buildNow(final Request request, final FrameShape shape, final ServerWorld world, final BlockPosition around,
                                    final Orientable.Axis axis, final Create building) {
        final ExitPortals.Plan plan = ExitPortals.plan(world, around, axis, building);
        if (plan == null) {
            LOGGER.error("Unable to create a portal around {} in {}, likely out of the world", around, world.key());
            return Optional.empty();
        }
        final Exit exit = exitOf(request.type(), world, shape, plan.portal());
        final List<ExitPortals.Change> changes = plan.changes(shape.portalBlock(exit.frame(), plan.origin()));
        final List<BlockPosition> blocks = new ArrayList<>(changes.size());
        for (final ExitPortals.Change change : changes) {
            blocks.add(change.position());
        }
        // the portal as it is about to be: not open yet
        final FramePortal closed = new FramePortal(request.type(), world, shape, axis, plan.origin(), building.width(),
                building.height(), 0);
        if (!PortalEvents.createExit(world, request.type(), closed, blocks, request.entity())) {
            return Optional.empty();
        }
        for (final ExitPortals.Change change : changes) {
            request.engine().setBlock(world, change.position(), change.block(), change.update());
        }
        return Optional.of(exit);
    }
}
