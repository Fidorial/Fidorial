package fr.euphyllia.fidorial.server.world.portal;

import fr.euphyllia.fidorial.server.entity.physics.BlockCollider;
import fr.euphyllia.fidorial.server.world.ServerWorld;
import fr.fidorial.math.BlockPosition;
import fr.fidorial.math.Location;
import fr.fidorial.world.block.data.Orientable;
import org.jspecify.annotations.Nullable;

/**
 * Where an entity stands in the portal it goes in through, so that it comes out of the other portal
 * at the same place: as far along it and as high up it, relative to the room the
 * portal leaves it, and as far in front of or behind its middle.
 *
 * @param entryAxis the axis of the portal it goes in through, {@link Orientable.Axis#X} when it stands
 *                  in no portal block
 * @param along     how far along the portal it stands, from {@code 0} at its western or northern end
 *                  to {@code 1} at the other
 * @param up        how high up the portal it stands, from {@code 0} at its bottom to {@code 1} with
 *                  its head under the top
 * @param across    how far in front of or behind the middle of the portal it stands, in blocks
 */
record PortalCrossing(Orientable.Axis entryAxis, double along, double up, double across) {

    /**
     * How large an entity may be and still be nudged out of the blocks it would come out in.
     */
    private static final double MAX_NUDGED_SIZE = 4.0;

    /**
     * How many steps of a sixteenth of a block an entity is nudged up at most, out of the blocks it
     * would come out in.
     */
    private static final int NUDGE_STEPS = 16;

    /**
     * Works out where an entity stands in a portal.
     *
     * @param entry  the portal it goes in through, {@code null} when it stands in no portal block
     * @param at     where the entity stands
     * @param width  the width of the entity
     * @param height the height of the entity
     */
    static PortalCrossing of(final @Nullable PortalRectangle entry, final Location at, final double width, final double height) {
        if (entry == null) {
            return new PortalCrossing(Orientable.Axis.X, 0.5, 0.0, 0.0);
        }
        final BlockPosition min = entry.minCorner();
        final boolean alongX = entry.axis() == Orientable.Axis.X;
        final double room = entry.width() - width;
        final double headroom = entry.height() - height;
        final double along;
        if (room > 0.0) {
            final double start = (alongX ? min.blockX() : min.blockZ()) + width / 2.0;
            along = Math.clamp(((alongX ? at.x() : at.z()) - start) / room, 0.0, 1.0);
        } else {
            along = 0.5;
        }
        final double up = headroom > 0.0 ? Math.clamp((at.y() - min.blockY()) / headroom, 0.0, 1.0) : 0.0;
        final double across = (alongX ? at.z() : at.x()) - ((alongX ? min.blockZ() : min.blockX()) + 0.5);
        return new PortalCrossing(entry.axis(), along, up, across);
    }

    /**
     * {@return the point at the feet of the entity as it comes out of a portal}, before it is nudged
     * out of the blocks there: {@code x}, {@code y}, {@code z}
     *
     * @param exit   the portal it comes out of
     * @param width  the width of the entity
     * @param height the height of the entity
     */
    double[] exitPoint(final PortalRectangle exit, final double width, final double height) {
        final BlockPosition min = exit.minCorner();
        final double alongExit = width / 2.0 + (exit.width() - width) * along;
        final double upExit = (exit.height() - height) * up;
        final double acrossExit = 0.5 + across;
        final boolean alongX = exit.axis() == Orientable.Axis.X;
        return new double[]{
                min.blockX() + (alongX ? alongExit : acrossExit),
                min.blockY() + upExit,
                min.blockZ() + (alongX ? acrossExit : alongExit)
        };
    }

    /**
     * {@return how many degrees the entity turns as it comes out of a portal}: a quarter turn when
     * the two portals stand across each other, none otherwise
     *
     * @param exitAxis the axis of the portal it comes out of
     */
    float turn(final Orientable.Axis exitAxis) {
        return entryAxis == exitAxis ? 0.0f : 90.0f;
    }

    /**
     * Nudges an entity up out of the blocks it would come out in, a sixteenth of a block at a time,
     * up to one block, looking for room right above the point.
     *
     * @return the point, nudged up when there was room above, as it was otherwise
     */
    static double[] nudgeOut(final ServerWorld world, final double[] point, final double width, final double height) {
        if (width > MAX_NUDGED_SIZE || height > MAX_NUDGED_SIZE) {
            return point;
        }
        for (int step = 0; step <= NUDGE_STEPS; step++) {
            final double y = point[1] + (double) step / NUDGE_STEPS;
            if (!BlockCollider.collides(world, BlockCollider.Shapes.DEFAULT,
                    BlockCollider.Box.at(point[0], y, point[2], width / 2.0, height))) {
                return new double[]{point[0], y, point[2]};
            }
        }
        return point;
    }
}
