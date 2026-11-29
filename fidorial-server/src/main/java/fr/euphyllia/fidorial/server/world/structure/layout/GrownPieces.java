package fr.euphyllia.fidorial.server.world.structure.layout;

import fr.euphyllia.fidorial.server.world.generation.random.LegacyRandom;
import fr.euphyllia.fidorial.server.world.structure.math.Box;

import java.util.ArrayList;
import java.util.List;

/**
 * The pieces of a structure grown in code from a first one, such as a mineshaft: each piece adds the next ones at its
 * exits, and a piece only goes where it meets none of those already there. The pieces are kept in the order they were
 * added, which is the order they are drawn in.
 *
 * @param <P> the pieces
 */
final class GrownPieces<P extends GrownPieces.Piece<P>> {

    private final List<P> pieces = new ArrayList<>();

    /**
     * {@return whether a box meets none of the pieces}
     */
    boolean fits(final Box box) {
        for (final P piece : pieces) {
            if (piece.box().intersects(box)) {
                return false;
            }
        }
        return true;
    }

    void add(final P piece) {
        pieces.add(piece);
    }

    List<P> pieces() {
        return List.copyOf(pieces);
    }

    /**
     * {@return the box around all the pieces}
     */
    Box bounds() {
        Box bounds = pieces.getFirst().box();
        for (final P piece : pieces) {
            bounds = bounds.union(piece.box());
        }
        return bounds;
    }

    /**
     * Moves every piece up, or down for a negative {@code dy}.
     */
    void moveUp(final int dy) {
        pieces.replaceAll(piece -> piece.moved(dy));
    }

    /**
     * Sinks the pieces under the sea level: the top of the structure goes at random from the height that puts its
     * bottom two blocks above the bottom of the world, up to {@code margin} blocks below the sea level; at that lowest
     * height when the structure is too tall to choose.
     *
     * @return how far the pieces moved up, negative when they went down
     */
    int sinkBelowSeaLevel(final int seaLevel, final int minY, final LegacyRandom random, final int margin) {
        final int highest = seaLevel - margin;
        final Box bounds = bounds();
        int top = bounds.ySpan() + minY + 1;
        if (top < highest) {
            top += random.nextInt(highest - top);
        }
        final int dy = top - bounds.maxY();
        moveUp(dy);
        return dy;
    }

    /**
     * A piece of a grown structure.
     *
     * @param <P> the pieces of the structure
     */
    interface Piece<P> {

        Box box();

        /**
         * {@return the piece moved up by {@code dy} blocks, down for a negative one}
         */
        P moved(int dy);
    }
}
