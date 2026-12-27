/*
 * Derived from Alternate Current, https://github.com/SpaceWalkerRS/alternate-current
 * Copyright (c) 2022 Space Walker, MIT License: see META-INF/licenses/alternate-current.txt
 */

package fr.euphyllia.fidorial.server.world.block.redstone.alternatecurrent;

import fr.fidorial.math.BlockPosition;
import fr.fidorial.world.BlockFace;

import java.util.List;

/// A wire, with what the [WireHandler] knows of it while its network changes.
final class WireNode extends Node {

    /// No power at all, less than a wire that receives `0`, so that it takes that too.
    static final int NONE = -1;

    /// The power it carries in the world.
    int currentPower;

    /// The power it should carry, as far as it is known.
    int virtualPower;

    /// The power it receives from anything but wires, [#NONE] until it is looked for.
    int externalPower = NONE;

    /// The wires it is connected to, none until they are looked for.
    List<WireConnection> connections = List.of();

    /// When the two above were last looked for.
    int age;

    /// The sides the power it receives from wires flows to, one [bit][Flow#bit] each.
    int flowIn;

    /// The side its power flows to.
    BlockFace flow = BlockFace.WEST;

    /// Whether its power is still to be worked out or given to it.
    boolean searched;

    /// Whether it is where a change was noticed, rather than fed by a wire that changes.
    boolean root;

    /// Whether it is no longer in the world: it gives nothing any more.
    boolean removed;

    WireNode(final BlockPosition position) {
        super(position);
    }

    /// Offers it the power of a wire beside it.
    ///
    /// @param side the side the power flows to
    /// @return whether that is more than it had
    boolean offerPower(final int power, final BlockFace side) {
        if (removed || power < virtualPower) {
            return false;
        }
        if (power == virtualPower) {
            flowIn |= Flow.bit(side);
            return false;
        }
        virtualPower = power;
        flowIn = Flow.bit(side);
        return true;
    }
}
