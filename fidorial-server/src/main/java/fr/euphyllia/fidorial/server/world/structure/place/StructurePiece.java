package fr.euphyllia.fidorial.server.world.structure.place;

import fr.euphyllia.fidorial.server.world.structure.math.Box;

/**
 * A piece of a structure start: a jigsaw piece or a template laid out by a structure type.
 */
public interface StructurePiece {

    /**
     * {@return the blocks this piece may write, used to find the chunks it reaches}
     */
    Box box();
}
