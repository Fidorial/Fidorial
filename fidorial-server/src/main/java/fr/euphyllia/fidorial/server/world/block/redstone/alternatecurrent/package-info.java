/*
 * Derived from Alternate Current, https://github.com/SpaceWalkerRS/alternate-current
 * Copyright (c) 2022 Space Walker, MIT License: see META-INF/licenses/alternate-current.txt
 */

/// How redstone dust gets its power: the algorithm of
/// [Alternate Current](https://github.com/SpaceWalkerRS/alternate-current), by Space Walker, on the API of Fidorial.
///
/// Dust hands over to the [WireHandler] whatever happens to it. The names are those of the original, so that one can
/// be read next to the other.
///
/// # What it is good for
///
/// - Connected wires are one network, worked out as a whole: each wire is set in the world once, with its final power;
/// - a wire that changes tells the 24 blocks up to two away, each once, and never the other wires;
/// - it does so in an [order][UpdateOrder] that follows the power: a circuit behaves the same wherever it is built, and
///   whichever way it is turned.
///
/// # What differs from the original
///
/// One change to a network comes to the same updates, in the same order. Apart from that:
///
/// - regions tick side by side, so that there is a handler for each thread at work, and none kept for a world;
/// - what a block does once told runs to its end in the
///   [chain of updates][UpdateChain] before the next wire changes;
/// - only the wires that lose what feeds them are searched, and all of them lose their power before any gets some back:
///   when something gives power and takes some at once, no wire is left lit without a source;
/// - the wires beside a change point to it before the power goes, so that a block they turn away from is not left on;
/// - a wire near a chunk that is not loaded waits for it, as the rest of a circuit does;
/// - a listener of [RedstoneDustPowerEvent] has the last word on the power of a wire.
package fr.euphyllia.fidorial.server.world.block.redstone.alternatecurrent;

import fr.euphyllia.fidorial.server.world.redstone.UpdateChain;
import fr.fidorial.event.redstone.RedstoneDustPowerEvent;
