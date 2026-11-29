package fr.euphyllia.fidorial.server.world.structure.layout;

import fr.euphyllia.fidorial.server.world.structure.math.Box;
import fr.euphyllia.fidorial.server.world.structure.place.StructurePiece;

/**
 * A piece without a template: blocks a structure type adds once its templates are placed, such as the foundation
 * under a mansion. It is placed in the order of the pieces, so it goes last to see the others.
 *
 * @param box       the blocks it may write
 * @param decorator what it writes, once per chunk it reaches
 */
public record DecorationPiece(Box box, TemplatePiece.Decorator decorator) implements StructurePiece {
}
