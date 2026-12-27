/*
 * Derived from Alternate Current, https://github.com/SpaceWalkerRS/alternate-current
 * Copyright (c) 2022 Space Walker, MIT License: see META-INF/licenses/alternate-current.txt
 */

package fr.euphyllia.fidorial.server.world.block.redstone.alternatecurrent;

import fr.fidorial.world.BlockFace;
import org.jspecify.annotations.Nullable;

/// Where power goes on to, given all the sides it flows to.
final class Flow {

    /// The outcome for each set of sides, `null` where nothing tells.
    private static final @Nullable BlockFace[] OUT = new BlockFace[1 << BlockFace.values().length];

    static {
        for (int sides = 0; sides < OUT.length; sides++) {
            OUT[sides] = resolve(sides);
        }
    }

    private Flow() {
    }

    /// {@return the bit a horizontal side counts as in a set of them}
    static int bit(final BlockFace side) {
        return 1 << side.ordinal();
    }

    /// {@return the side power goes on to, `null` when nothing tells}: opposite sides cancel each other out, and of
    /// two sides left, the one clockwise from the other wins
    ///
    /// @param sides the bits of the sides it flows to
    static @Nullable BlockFace out(final int sides) {
        return OUT[sides];
    }

    private static @Nullable BlockFace resolve(final int sides) {
        for (final BlockFace side : BlockFace.HORIZONTAL) {
            if (isLeft(sides, side) && !isLeft(sides, side.clockwise())) {
                return side;
            }
        }
        return null;
    }

    private static boolean isLeft(final int sides, final BlockFace side) {
        return (sides & bit(side)) != 0 && (sides & bit(side.opposite())) == 0;
    }
}
