/*
 * Derived from Alternate Current, https://github.com/SpaceWalkerRS/alternate-current
 * Copyright (c) 2022 Space Walker, MIT License: see META-INF/licenses/alternate-current.txt
 */

package fr.euphyllia.fidorial.server.world.block.redstone.alternatecurrent;

import fr.euphyllia.fidorial.server.world.ServerWorld;
import fr.euphyllia.fidorial.server.world.block.redstone.BuiltinRedstone;
import fr.euphyllia.fidorial.server.world.redstone.RedstoneEvents;
import fr.euphyllia.fidorial.server.world.redstone.ServerRedstoneWorld;
import fr.euphyllia.fidorial.server.world.redstone.UpdateChain;
import fr.fidorial.event.redstone.RedstoneDustPowerEvent;
import fr.fidorial.math.BlockPosition;
import fr.fidorial.registry.keys.BlockTypeKeys;
import fr.fidorial.world.BlockFace;
import fr.fidorial.world.block.BlockData;
import fr.fidorial.world.block.data.type.RedstoneWire;
import fr.fidorial.world.redstone.RedstoneBehaviour;
import fr.fidorial.world.redstone.RedstoneWorld;
import org.jspecify.annotations.Nullable;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.function.Consumer;

/// Gives redstone dust the power it should carry, a whole network of wires at once, and tells the blocks around it.
///
/// A wire carries the strongest of what powers it from outside, a lever or a strongly powered block beside it, and of
/// the power of the wires feeding it less one. When something changes around it and it should carry another power:
///
/// 1. *search*: the wires that were fed from there, and that nothing else feeds as much, are found one after the other;
/// 2. *depower*: all of them are left with what they receive from outside, or from the wires that keep their power;
/// 3. *power*: from there the power spreads again, the most powered wire first. Each is set in the world, then the blocks
///    around it are told, before the next one.
///
/// A block told may change something else at once, the network included. That is worked out along with what is still
/// waiting, by the same handler.
///
/// A wire near a chunk that is not loaded may be fed from there: it keeps the power it has, unless it is given more,
/// until that chunk is loaded.
///
/// Source: the "Behavior" of [Redstone Dust](https://minecraft.wiki/w/Redstone_Dust), for how wires feed each other.
public final class WireHandler {

    private static final int MAX_POWER = RedstoneDustPowerEvent.MAX_POWER;

    /// The handler giving wires their power on each thread. A network lies in a single region, which a single thread
    /// ticks: two of them never share a handler.
    private static final ThreadLocal<@Nullable WireHandler> AT_WORK = new ThreadLocal<>();

    private final RedstoneWorld world;
    private final UpdateOrder order;

    /// The wires looked at so far.
    private final Map<BlockPosition, WireNode> wires = new HashMap<>();
    /// The blocks around them told so far.
    private final Map<BlockPosition, Node> neighbors = new HashMap<>();
    /// The wires whose power is being worked out, in the order they were found.
    private final List<WireNode> search = new ArrayList<>();
    /// The wires to give their power, and the blocks to tell.
    private final UpdateQueue updates = new UpdateQueue();

    /// Goes up with each change around a wire: what was known of what is around the others may not hold any more.
    private int age;
    private boolean updating;

    private WireHandler(final RedstoneWorld world) {
        this.world = world;
        this.order = world.world() instanceof final ServerWorld served
                ? served.configuration().blocks().redstoneDust().updateOrder()
                : UpdateOrder.HORIZONTAL_FIRST_OUTWARD;
    }

    /// {@return the handler already at work in a world on this thread, a new one if there is none}
    private static WireHandler in(final RedstoneWorld world) {
        final WireHandler atWork = AT_WORK.get();
        return atWork != null && atWork.world.world() == world.world() ? atWork : new WireHandler(world);
    }

    /// To call whenever something changed around a wire.
    public static void onWireUpdated(final RedstoneWorld world, final BlockPosition position) {
        in(world).updated(position);
    }

    /// To call once a wire was placed.
    public static void onWireAdded(final RedstoneWorld world, final BlockPosition position) {
        in(world).added(position);
    }

    /// To call once a wire is gone.
    ///
    /// @param state what it was
    public static void onWireRemoved(final RedstoneWorld world, final BlockPosition position, final RedstoneWire state) {
        in(world).removed(position, state);
    }

    private void updated(final BlockPosition position) {
        age++;
        final WireNode wire = wireAt(position);
        if (wire == null || (wire.searched ? receivesTheSame(wire) : !needsUpdate(wire))) {
            return;
        }
        searchAgain();
        findRoots(wire);
        update();
    }

    private void added(final BlockPosition position) {
        age++;
        final WireNode wire = wireAt(position);
        if (wire != null) {
            searchAgain();
            searchRoot(wire, null);
            update();
        }
    }

    private void removed(final BlockPosition position, final RedstoneWire state) {
        age++;
        final WireNode known = wires.remove(position);
        if (known != null) {
            known.searched = false;
            updates.remove(known);
        }
        searchAgain();
        final WireNode wire = new WireNode(position);
        wire.currentPower = state.getPower();
        wire.removed = true;
        searchRoot(wire, null);
        update();
    }

    /// {@return the wire at a position, `null` if there is none}
    private @Nullable WireNode wireAt(final BlockPosition position) {
        if (!(world.blockAt(position) instanceof final RedstoneWire state)) {
            return null;
        }
        final WireNode wire = wires.computeIfAbsent(position, WireNode::new);
        if (!wire.searched) {
            wire.currentPower = state.getPower();
            wire.virtualPower = wire.currentPower;
        }
        return wire;
    }

    /// {@return the wires a wire is connected to}: those beside it, and those one block higher or lower beside it unless a
    /// conductor above the lower one cuts them off. Power always climbs that step, but only comes down it from a wire
    /// lying on a conductor.
    private List<WireConnection> connections(final WireNode wire) {
        refresh(wire);
        return wire.connections;
    }

    /// Looks for what is around a wire, unless it is already known.
    private void refresh(final WireNode wire) {
        if (wire.age == age) {
            return;
        }
        wire.age = age;
        wire.externalPower = WireNode.NONE;
        final boolean covered = world.isConductor(wire.position.relative(BlockFace.UP));
        final boolean onConductor = world.isConductor(wire.position.relative(BlockFace.DOWN));
        final List<WireConnection> connections = new ArrayList<>(BlockFace.HORIZONTAL.size());
        for (final BlockFace side : BlockFace.HORIZONTAL) {
            final BlockPosition beside = wire.position.relative(side);
            final WireNode level = wireAt(beside);
            if (level != null) {
                connections.add(new WireConnection(level, side, true, true));
                continue;
            }
            final boolean wall = world.isConductor(beside);
            final WireNode below = wall ? null : wireAt(beside.relative(BlockFace.DOWN));
            if (below != null) {
                connections.add(new WireConnection(below, side, onConductor, true));
            }
            final WireNode above = covered ? null : wireAt(beside.relative(BlockFace.UP));
            if (above != null) {
                connections.add(new WireConnection(above, side, true, wall));
            }
        }
        wire.connections = connections;
    }

    /// Goes through the wires a wire gives power to, in order.
    private void forEachFed(final WireNode wire, final Consumer<WireConnection> action) {
        final List<WireConnection> connections = connections(wire);
        for (final BlockFace side : order.around(wire.flow).sides()) {
            for (final WireConnection connection : connections) {
                if (connection.side() == side && connection.offers()) {
                    action.accept(connection);
                }
            }
        }
    }

    /// {@return the power a wire receives from anything but wires}
    private int externalPower(final WireNode wire) {
        refresh(wire);
        if (wire.externalPower == WireNode.NONE) {
            int power = 0;
            for (final BlockFace face : ServerRedstoneWorld.NEIGHBOR_ORDER) {
                power = Math.max(power, world.signalToDust(wire.position.relative(face), face));
                if (power == MAX_POWER) {
                    break;
                }
            }
            if (power < wire.currentPower && world.waitsForSurroundings(wire.position)) {
                power = wire.currentPower;
            }
            wire.externalPower = power;
        }
        return wire.externalPower;
    }

    /// {@return whether a wire should carry another power than it does}
    private boolean needsUpdate(final WireNode wire) {
        int power = externalPower(wire);
        for (final WireConnection connection : connections(wire)) {
            if (connection.accepts() && !connection.wire().searched) {
                power = Math.max(power, connection.wire().currentPower - 1);
            }
        }
        return power != wire.currentPower;
    }

    /// {@return whether a wire receives just as much power as it carries without the wires being searched}
    private boolean keepsItsPower(final WireNode wire) {
        if (wire.currentPower == 0) {
            return true;
        }
        for (final WireConnection connection : connections(wire)) {
            if (connection.accepts() && !connection.wire().searched && connection.wire().currentPower > wire.currentPower) {
                return true;
            }
        }
        return externalPower(wire) == wire.currentPower;
    }

    /// {@return whether nothing changed for a wire being searched, compared with what was found around it}
    private boolean receivesTheSame(final WireNode wire) {
        final List<WireConnection> connections = wire.connections;
        final int externalPower = wire.externalPower;
        return externalPower != WireNode.NONE && connections(wire).equals(connections) && externalPower(wire) == externalPower;
    }

    /// Looks for the wires whose power changes at and around a position: a source often feeds several of them at once.
    private void findRoots(final WireNode wire) {
        if (!wire.searched) {
            searchRoot(wire, null);
        }
        followShape(wire);
        final UpdateOrder.Neighbors around = order.around(wire.flow);
        for (final BlockFace face : around.direct()) {
            final BlockPosition beside = wire.position.relative(face);
            if (!givesPower(beside)) {
                continue;
            }
            for (final BlockFace side : around.sides()) {
                final WireNode other = wireAt(beside.relative(side));
                if (other != null && !other.searched && needsUpdate(other)) {
                    searchRoot(other, side);
                    followShape(other);
                }
            }
        }
    }

    /// Has a wire point to what changed beside it first: the blocks it powers go by its shape, and look at their signal
    /// only when they are told.
    private void followShape(final WireNode wire) {
        world.neighborShapeChanged(wire.position, wire.flow);
    }

    private boolean givesPower(final BlockPosition position) {
        final BlockData state = world.blockAt(position);
        if (state == null || state instanceof RedstoneWire) {
            return false;
        }
        final RedstoneBehaviour behaviour = BuiltinRedstone.behaviour(state);
        return behaviour != null && behaviour.isSignalSource(state) || world.isConductor(position);
    }

    /// Starts the search from a wire.
    ///
    /// @param side the side its power flows to, if its connections do not tell
    private void searchRoot(final WireNode wire, final @Nullable BlockFace side) {
        final BlockFace flow = connectionsFlow(wire);
        wire.root = true;
        search(wire, flow != null ? flow : side != null ? side : BlockFace.WEST);
    }

    private void search(final WireNode wire, final BlockFace flow) {
        wire.searched = true;
        wire.flow = flow;
        search.add(wire);
    }

    /// Has the wires still waiting for their power searched again: what gives it to them may have changed.
    private void searchAgain() {
        final List<WireNode> waiting = List.copyOf(new LinkedHashSet<>(search));
        search.clear();
        for (final WireNode wire : waiting) {
            if (wire.searched) {
                wire.searched = false;
                if (wire.removed || wireAt(wire.position) == wire) {
                    searchRoot(wire, wire.flow);
                } else {
                    updates.remove(wire);
                }
            }
        }
    }

    /// Searches again the wires nothing gave any power in the end, not even none: the one they were waiting for was cut
    /// from them meanwhile.
    ///
    /// @return `false` if there is none
    private boolean searchLeftOut() {
        if (search.stream().noneMatch(wire -> wire.searched)) {
            return false;
        }
        searchAgain();
        searchNetwork();
        depowerNetwork();
        return true;
    }

    private void update() {
        searchNetwork();
        depowerNetwork();
        if (!updating) {
            powerNetwork();
        }
    }

    /// Finds the wires that lose what feeds them.
    private void searchNetwork() {
        for (int index = 0; index < search.size(); index++) {
            forEachFed(search.get(index), connection -> {
                final WireNode fed = connection.wire();
                if (!fed.searched && !keepsItsPower(fed)) {
                    fed.root = false;
                    search(fed, connection.side());
                }
            });
        }
    }

    /// Leaves the wires found with what they receive from outside, then has the power spread from there.
    private void depowerNetwork() {
        final List<WireNode> found = List.copyOf(search);
        for (final WireNode wire : found) {
            wire.flowIn = 0;
            wire.virtualPower = WireNode.NONE;
            if (!wire.removed) {
                wire.virtualPower = externalPower(wire);
                if (wire.virtualPower < MAX_POWER - 1) {
                    for (final WireConnection connection : connections(wire)) {
                        if (connection.accepts() && !connection.wire().searched) {
                            wire.offerPower(Math.max(0, connection.wire().currentPower - 1), connection.side().opposite());
                        }
                    }
                }
            }
            if (!wire.root && wire.virtualPower == 0) {
                wire.virtualPower = WireNode.NONE; // so that it takes whatever a wire gives it, even nothing
            }
        }
        for (final WireNode wire : found) {
            if (wire.root || wire.virtualPower != WireNode.NONE) {
                queueWire(wire);
            }
        }
    }

    /// Gives the wires their power, and tells the blocks around them, in order.
    private void powerNetwork() {
        final WireHandler outer = AT_WORK.get();
        AT_WORK.set(this);
        updating = true;
        try {
            UpdateChain.settle();
            do {
                for (Node next = updates.poll(); next != null; next = updates.poll()) {
                    if (next instanceof final WireNode wire) {
                        updateWire(wire);
                    } else {
                        world.neighborChanged(next.position, BlockTypeKeys.REDSTONE_WIRE);
                    }
                    UpdateChain.settle(); // what comes of it, before the next one
                }
            } while (searchLeftOut());
        } finally {
            updating = false;
            AT_WORK.set(outer);
        }
    }

    /// Queues a wire if its power changes. Otherwise it only passes on what it has.
    private void queueWire(final WireNode wire) {
        if (wire.removed || wire.virtualPower != wire.currentPower) {
            updates.offer(wire, Math.max(0, wire.virtualPower));
            return;
        }
        wire.searched = false;
        updates.remove(wire);
        findPowerFlow(wire);
        transmitPower(wire);
    }

    /// Sets the power of a wire in the world, and queues all that follows from it.
    private void updateWire(final WireNode wire) {
        final int priority = Math.max(0, wire.virtualPower);
        if (!wire.removed && world.blockAt(wire.position) instanceof final RedstoneWire state) {
            wire.currentPower = state.getPower();
            wire.virtualPower = RedstoneEvents.dustPower(world.world(), wire.position, state, wire.currentPower, priority);
        } else {
            wire.removed = true;
            wire.virtualPower = WireNode.NONE;
        }
        findPowerFlow(wire);
        transmitPower(wire);
        wire.searched = false; // not before: until it is set, the world does not tell its power
        if (wire.removed || setPower(wire)) {
            queueNeighbors(wire, priority);
            updateNeighborShapes(wire);
        }
    }

    /// @return `false` if the wire carried that power already
    private boolean setPower(final WireNode wire) {
        wire.currentPower = wire.virtualPower;
        return world.blockAt(wire.position) instanceof final RedstoneWire state
                && world.setBlock(wire.position, state.withPower(wire.currentPower), RedstoneWorld.Update.QUIET);
    }

    /// Finds where the power of a wire goes on to: from the wires that give it its power, else from those it is connected
    /// to, else it is where the search came from.
    private void findPowerFlow(final WireNode wire) {
        BlockFace flow = Flow.out(wire.flowIn);
        if (flow == null) {
            flow = connectionsFlow(wire);
        }
        if (flow != null) {
            wire.flow = flow;
        }
    }

    /// {@return the side the connections of a wire lead to, `null` when they do not tell}
    private @Nullable BlockFace connectionsFlow(final WireNode wire) {
        int sides = 0;
        for (final WireConnection connection : connections(wire)) {
            sides |= Flow.bit(connection.side());
        }
        return Flow.out(sides);
    }

    /// Offers its power, less one, to the wires a wire feeds, and queues those that take it.
    private void transmitPower(final WireNode wire) {
        final int power = Math.max(0, wire.virtualPower - 1);
        forEachFed(wire, connection -> {
            final WireNode fed = connection.wire();
            if (fed.offerPower(power, connection.side())) {
                if (!fed.searched) {
                    search(fed, connection.side());
                }
                queueWire(fed);
            }
        });
    }

    private void queueNeighbors(final WireNode wire, final int priority) {
        for (final BlockPosition way : order.around(wire.flow).all()) {
            final BlockPosition neighbor = wire.position.offset(way.blockX(), way.blockY(), way.blockZ());
            final BlockData state = world.blockAt(neighbor);
            // the wires know already, and a block that takes no part in redstone would do nothing of it
            if (state != null && !(state instanceof RedstoneWire) && BuiltinRedstone.behaviour(state) != null) {
                updates.offer(neighbors.computeIfAbsent(neighbor, Node::new), priority);
            }
        }
    }

    /// Lets the blocks that touch a wire follow its shape, an observer above all. The shape of a wire does not depend on
    /// the power of another.
    private void updateNeighborShapes(final WireNode wire) {
        for (final BlockFace face : ServerRedstoneWorld.SHAPE_ORDER) {
            final BlockPosition beside = wire.position.relative(face);
            final BlockData state = world.blockAt(beside);
            if (state != null && !state.isAir() && !(state instanceof RedstoneWire)) {
                world.neighborShapeChanged(beside, face.opposite());
            }
        }
    }
}
