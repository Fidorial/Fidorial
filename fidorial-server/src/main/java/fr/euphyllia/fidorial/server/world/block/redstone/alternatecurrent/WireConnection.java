/*
 * Derived from Alternate Current, https://github.com/SpaceWalkerRS/alternate-current
 * Copyright (c) 2022 Space Walker, MIT License: see META-INF/licenses/alternate-current.txt
 */

package fr.euphyllia.fidorial.server.world.block.redstone.alternatecurrent;

import fr.fidorial.world.BlockFace;

/// Another wire that a wire exchanges power with.
///
/// @param wire    the other wire
/// @param side    the side it is on, on the same level or one block higher or lower
/// @param offers  whether this wire gives it power
/// @param accepts whether it gives this wire power
record WireConnection(WireNode wire, BlockFace side, boolean offers, boolean accepts) {
}
