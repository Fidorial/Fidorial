package fr.euphyllia.fidorial.server.world.structure.layout;

import fr.euphyllia.fidorial.server.world.structure.place.StructurePiece;
import org.jspecify.annotations.Nullable;

import java.util.List;

/**
 * How a structure type lays out its templates around a start chunk.
 */
public interface StructureLayout {

    /**
     * Lays out the structure starting in a chunk.
     *
     * @param context what the layout may read: the templates, the terrain, its random
     * @return the pieces and the position of the structure, or {@code null} if it does not start in this chunk
     */
    @Nullable Plan plan(LayoutContext context, int chunkX, int chunkZ);

    /**
     * A laid out structure.
     *
     * @param x      where it is, as told by {@code /locate}
     * @param y      where it is
     * @param z      where it is
     * @param pieces what to place
     */
    record Plan(int x, int y, int z, List<StructurePiece> pieces) {

        public Plan {
            pieces = List.copyOf(pieces);
        }
    }
}
