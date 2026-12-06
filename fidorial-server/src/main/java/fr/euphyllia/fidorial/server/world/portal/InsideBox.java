package fr.euphyllia.fidorial.server.world.portal;

import fr.euphyllia.fidorial.server.codecs.BlockStateCodecs;
import fr.fidorial.world.block.BlockData;

import java.util.Map;

/**
 * The part of a portal block an entity must touch to stand in the portal, for the blocks whose
 * properties match {@code when}. Measured in blocks from the lowest corner of the block.
 *
 * @param when the properties the block must have, by name; empty for any block
 */
record InsideBox(Map<String, String> when, double minX, double minY, double minZ, double maxX, double maxY,
                 double maxZ) {

    InsideBox {
        when = Map.copyOf(when);
    }

    /**
     * {@return {@code true} if the box is the one of a block}
     */
    boolean appliesTo(final BlockData block) {
        return BlockStateCodecs.holds(block, when);
    }

    /**
     * {@return {@code true} if another box, measured the same way, overlaps this one}
     */
    boolean touches(final double otherMinX, final double otherMinY, final double otherMinZ,
                    final double otherMaxX, final double otherMaxY, final double otherMaxZ) {
        return otherMinX < maxX && otherMaxX > minX
                && otherMinY < maxY && otherMaxY > minY
                && otherMinZ < maxZ && otherMaxZ > minZ;
    }
}
