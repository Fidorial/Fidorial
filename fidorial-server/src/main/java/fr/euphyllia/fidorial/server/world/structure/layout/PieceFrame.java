package fr.euphyllia.fidorial.server.world.structure.layout;

import fr.euphyllia.fidorial.server.world.structure.math.Box;
import fr.euphyllia.fidorial.server.world.structure.math.Direction;
import org.jspecify.annotations.Nullable;

/**
 * The frame a piece of a structure grown in code is drawn in. A piece that faces a way is drawn as if it faced north:
 * x across it toward the east, z along it toward the north, y up from the bottom of its box; the frame turns it, and
 * mirrors it when it faces south or west. A piece facing no way is drawn from the lowest corner of its box, unturned.
 *
 * @param box    the blocks of the piece, in the world
 * @param facing the way the piece leads, {@code null} for none
 */
record PieceFrame(Box box, @Nullable Direction facing) {

    int worldX(final int x, final int z) {
        if (facing == null) {
            return box.minX() + x;
        }
        return switch (facing) {
            case WEST -> box.maxX() - z;
            case EAST -> box.minX() + z;
            default -> box.minX() + x;
        };
    }

    int worldY(final int y) {
        return box.minY() + y;
    }

    int worldZ(final int x, final int z) {
        if (facing == null) {
            return box.minZ() + z;
        }
        return switch (facing) {
            case NORTH -> box.maxZ() - z;
            case SOUTH -> box.minZ() + z;
            default -> box.minZ() + x;
        };
    }

    /**
     * {@return a way named in the frame of the piece, as it is in the world}: north is along the piece, east across
     */
    Direction side(final Direction side) {
        if (facing == null || !facing.isHorizontal() || !side.isHorizontal()) {
            return side;
        }
        final Direction across = facing == Direction.NORTH || facing == Direction.SOUTH
                ? Direction.EAST : Direction.SOUTH;
        return switch (side) {
            case NORTH -> facing;
            case SOUTH -> facing.opposite();
            case EAST -> across;
            default -> across.opposite();
        };
    }

    /**
     * {@return whether the piece runs along x in the world, its north being the east or the west}
     */
    boolean alongX() {
        return facing == Direction.WEST || facing == Direction.EAST;
    }
}
