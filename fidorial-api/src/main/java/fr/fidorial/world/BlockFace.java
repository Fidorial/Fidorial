package fr.fidorial.world;

import java.util.List;

/// One of the six sides of a block, in protocol order.
///
/// @since 0.1.0
public enum BlockFace {
    /// Towards negative Y.
    DOWN(0, -1, 0),
    /// Towards positive Y.
    UP(0, 1, 0),
    /// Towards negative Z.
    NORTH(0, 0, -1),
    /// Towards positive Z.
    SOUTH(0, 0, 1),
    /// Towards negative X.
    WEST(-1, 0, 0),
    /// Towards positive X.
    EAST(1, 0, 0);

    /// The four horizontal sides, clockwise from [#NORTH], seen from above.
    ///
    /// @since 0.1.0
    public static final List<BlockFace> HORIZONTAL = List.of(NORTH, EAST, SOUTH, WEST);

    private static final BlockFace[] BY_ID = values();

    private final int dx;
    private final int dy;
    private final int dz;

    BlockFace(final int dx, final int dy, final int dz) {
        this.dx = dx;
        this.dy = dy;
        this.dz = dz;
    }

    /// {@return the face with the given protocol identifier, or [#UP] when it is out of range}
    ///
    /// @param id the protocol identifier, `0` to `5`
    /// @since 0.1.0
    public static BlockFace byId(final int id) {
        return (id >= 0 && id < BY_ID.length) ? BY_ID[id] : UP;
    }

    /// {@return the horizontal side someone looks to}
    ///
    /// @param yaw where they look, in degrees, as in a location: `0` faces south, `90` west
    /// @since 0.1.0
    public static BlockFace fromYaw(final float yaw) {
        return switch (Math.floorMod(Math.round(yaw / 90f), 4)) {
            case 0 -> SOUTH;
            case 1 -> WEST;
            case 2 -> NORTH;
            default -> EAST;
        };
    }

    /// {@return the face pointing the other way}
    ///
    /// @since 0.1.0
    public BlockFace opposite() {
        return switch (this) {
            case DOWN -> UP;
            case UP -> DOWN;
            case NORTH -> SOUTH;
            case SOUTH -> NORTH;
            case WEST -> EAST;
            case EAST -> WEST;
        };
    }

    /// {@return the side a quarter turn clockwise from this one, seen from above}: [#UP] and [#DOWN] stay as
    /// they are
    ///
    /// @since 0.1.0
    public BlockFace clockwise() {
        return switch (this) {
            case NORTH -> EAST;
            case EAST -> SOUTH;
            case SOUTH -> WEST;
            case WEST -> NORTH;
            case UP, DOWN -> this;
        };
    }

    /// {@return `true` for any side but [#UP] and [#DOWN]}
    ///
    /// @since 0.1.0
    public boolean isHorizontal() {
        return dy == 0;
    }

    /// {@return the step this face makes on the X axis, `-1`, `0` or `1`}
    ///
    /// @since 0.1.0
    public int dx() {
        return dx;
    }

    /// {@return the step this face makes on the Y axis, `-1`, `0` or `1`}
    ///
    /// @since 0.1.0
    public int dy() {
        return dy;
    }

    /// {@return the step this face makes on the Z axis, `-1`, `0` or `1`}
    ///
    /// @since 0.1.0
    public int dz() {
        return dz;
    }
}
