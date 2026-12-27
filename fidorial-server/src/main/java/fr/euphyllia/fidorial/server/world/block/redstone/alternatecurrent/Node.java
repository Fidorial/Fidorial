/*
 * Derived from Alternate Current, https://github.com/SpaceWalkerRS/alternate-current
 * Copyright (c) 2022 Space Walker, MIT License: see META-INF/licenses/alternate-current.txt
 */

package fr.euphyllia.fidorial.server.world.block.redstone.alternatecurrent;

import fr.fidorial.math.BlockPosition;
import org.jspecify.annotations.Nullable;

/// A block the [WireHandler] has something to do with: a wire to give its power, or a neighbour of one to tell.
class Node {

    /// The priority of a node that is not in the [UpdateQueue].
    static final int NOT_QUEUED = -1;

    final BlockPosition position;

    /// How early the [UpdateQueue] hands it out: the power of the wire it goes with.
    int priority = NOT_QUEUED;

    /// The nodes before and after it in the queue, among those of the same priority.
    @Nullable Node previous;
    @Nullable Node next;

    Node(final BlockPosition position) {
        this.position = position;
    }
}
