package fr.euphyllia.fidorial.server.world.portal;

import fr.fidorial.math.BlockPosition;
import fr.fidorial.world.block.BlockData;

import java.util.ArrayList;
import java.util.List;

/**
 * A square of floor blocks with room above it, built for a traveller to stand on.
 *
 * @param floor  the block of the floor
 * @param room   the block filling the room above it
 * @param center the middle block of the floor
 * @param radius how far the square spreads from its middle, along X and Z
 * @param height how high the room above the floor is
 */
record Platform(BlockData floor, BlockData room, BlockPosition center, int radius, int height) {

    /**
     * A block of the platform.
     *
     * @param position where it is
     * @param block    what it is
     */
    record Part(BlockPosition position, BlockData block) {
    }

    /**
     * {@return every block of the platform}: column by column, the floor then the room up
     */
    List<Part> parts() {
        final List<Part> parts = new ArrayList<>((2 * radius + 1) * (2 * radius + 1) * (height + 1));
        for (int x = -radius; x <= radius; x++) {
            for (int z = -radius; z <= radius; z++) {
                for (int y = 0; y <= height; y++) {
                    parts.add(new Part(center.offset(x, y, z), y == 0 ? floor : room));
                }
            }
        }
        return parts;
    }

    /**
     * {@return how far the platform spreads from its middle, along X and Z}
     */
    int reach() {
        return radius;
    }
}
