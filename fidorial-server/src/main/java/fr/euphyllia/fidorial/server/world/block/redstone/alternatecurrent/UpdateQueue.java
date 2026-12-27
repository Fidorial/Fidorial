/*
 * Derived from Alternate Current, https://github.com/SpaceWalkerRS/alternate-current
 * Copyright (c) 2022 Space Walker, MIT License: see META-INF/licenses/alternate-current.txt
 */

package fr.euphyllia.fidorial.server.world.block.redstone.alternatecurrent;

import fr.fidorial.event.redstone.RedstoneDustPowerEvent;
import org.jspecify.annotations.Nullable;

/// The wires to give their power and the blocks to tell of it: the highest priority first, and among equals the
/// first that came. A node is in it only once.
final class UpdateQueue {

    /// The first and the last node of each priority, those between them linked to each other.
    private final @Nullable Node[] first = new Node[RedstoneDustPowerEvent.MAX_POWER + 1];
    private final @Nullable Node[] last = new Node[RedstoneDustPowerEvent.MAX_POWER + 1];

    /// The highest priority there may be a node of.
    private int highest = Node.NOT_QUEUED;

    /// Adds a node, or moves it when it waits with another priority. One that waits with the same keeps its place.
    void offer(final Node node, final int priority) {
        if (node.priority == priority) {
            return;
        }
        remove(node);
        final Node previous = last[priority];
        if (previous == null) {
            first[priority] = node;
        } else {
            previous.next = node;
        }
        last[priority] = node;
        node.previous = previous;
        node.priority = priority;
        highest = Math.max(highest, priority);
    }

    /// Takes a node out, if it is there.
    void remove(final Node node) {
        if (node.priority == Node.NOT_QUEUED) {
            return;
        }
        final Node previous = node.previous;
        final Node next = node.next;
        if (previous == null) {
            first[node.priority] = next;
        } else {
            previous.next = next;
        }
        if (next == null) {
            last[node.priority] = previous;
        } else {
            next.previous = previous;
        }
        node.previous = null;
        node.next = null;
        node.priority = Node.NOT_QUEUED;
    }

    /// {@return the next node, taken out, `null` once there is none left}
    @Nullable Node poll() {
        while (highest != Node.NOT_QUEUED && first[highest] == null) {
            highest--;
        }
        if (highest == Node.NOT_QUEUED) {
            return null;
        }
        final Node node = first[highest];
        remove(node);
        return node;
    }
}
