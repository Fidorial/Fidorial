package fr.euphyllia.fidorial.server.world.portal;

import fr.fidorial.math.BlockPosition;
import fr.fidorial.world.block.data.Orientable;

import java.util.function.Predicate;

/**
 * An upright rectangle of blocks: a portal as a traveller sees it, so that it comes out of the other
 * portal at the same place, relative to its size, as it went in.
 *
 * @param minCorner the lowest block, at the western or northern end
 * @param axis      the horizontal axis the rectangle spreads along
 * @param width     how many blocks it spreads along its axis
 * @param height    how many blocks high it is
 */
record PortalRectangle(BlockPosition minCorner, Orientable.Axis axis, int width, int height) {

    /**
     * {@return the largest rectangle of blocks passing a test that holds a block}, no farther than
     * {@code limit} blocks from it along any direction; the first found of those equally large
     *
     * @param center the block, which must pass the test
     * @param axis   the horizontal axis the rectangle spreads along
     * @param test   whether a block belongs to the rectangle
     * @param limit  how far from the block the rectangle is looked for, along each direction
     */
    static PortalRectangle around(final BlockPosition center, final Orientable.Axis axis, final Predicate<BlockPosition> test,
                                  final int limit) {
        final int stepX = axis == Orientable.Axis.X ? 1 : 0;
        final int stepZ = axis == Orientable.Axis.Z ? 1 : 0;
        final int left = run(center, -stepX, 0, -stepZ, test, limit);
        final int right = run(center, stepX, 0, stepZ, test, limit);
        final int columns = left + 1 + right;
        // how far each column reaches down and up from the row of the center, without a gap
        final int[] down = new int[columns];
        final int[] up = new int[columns];
        int maxDown = 0;
        int maxUp = 0;
        for (int column = 0; column < columns; column++) {
            final BlockPosition base = center.offset((column - left) * stepX, 0, (column - left) * stepZ);
            down[column] = run(base, 0, -1, 0, test, limit);
            up[column] = run(base, 0, 1, 0, test, limit);
            maxDown = Math.max(maxDown, down[column]);
            maxUp = Math.max(maxUp, up[column]);
        }
        int bestArea = 0;
        int bestFirst = left;
        int bestWidth = 1;
        int bestBottom = 0;
        int bestHeight = 1;
        for (int bottom = 0; bottom <= maxDown; bottom++) {
            for (int top = 0; top <= maxUp; top++) {
                if (down[left] < bottom || up[left] < top) {
                    continue;
                }
                // the columns around the one of the center reaching from the bottom row to the top one
                int first = left;
                while (first > 0 && down[first - 1] >= bottom && up[first - 1] >= top) {
                    first--;
                }
                int last = left;
                while (last < columns - 1 && down[last + 1] >= bottom && up[last + 1] >= top) {
                    last++;
                }
                final int width = last - first + 1;
                final int height = bottom + top + 1;
                if (width * height > bestArea) {
                    bestArea = width * height;
                    bestFirst = first;
                    bestWidth = width;
                    bestBottom = bottom;
                    bestHeight = height;
                }
            }
        }
        final BlockPosition minCorner = center.offset((bestFirst - left) * stepX, -bestBottom, (bestFirst - left) * stepZ);
        return new PortalRectangle(minCorner, axis, bestWidth, bestHeight);
    }

    /**
     * {@return how many blocks in a row pass the test past a block along a direction, at most
     * {@code limit}}
     */
    private static int run(final BlockPosition from, final int dx, final int dy, final int dz, final Predicate<BlockPosition> test,
                           final int limit) {
        int count = 0;
        while (count < limit && test.test(from.offset(dx * (count + 1), dy * (count + 1), dz * (count + 1)))) {
            count++;
        }
        return count;
    }
}
