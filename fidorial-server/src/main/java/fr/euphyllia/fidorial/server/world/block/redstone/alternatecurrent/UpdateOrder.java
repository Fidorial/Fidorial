/*
 * Derived from Alternate Current, https://github.com/SpaceWalkerRS/alternate-current
 * Copyright (c) 2022 Space Walker, MIT License: see META-INF/licenses/alternate-current.txt
 */

package fr.euphyllia.fidorial.server.world.block.redstone.alternatecurrent;

import fr.fidorial.math.BlockPosition;
import fr.fidorial.math.Position;
import fr.fidorial.world.BlockFace;
import org.jspecify.annotations.Nullable;

import java.util.ArrayList;
import java.util.Collections;
import java.util.EnumMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.stream.Collectors;
import java.util.stream.Stream;

/// The order a wire tells the blocks around it that its power changed in.
///
/// It goes by where the power flows to rather than by the points of the compass: a circuit behaves the same
/// wherever it is built, and whichever way it is turned. The blocks go in pairs, one on each side of the wire: the
/// front one then the back one, right then left, down then up. There are three groups of them: the 6 that touch the
/// wire, the 12 a step further to a side, and the 6 two blocks straight ahead.
public enum UpdateOrder {

    /// The nearest first, those beside the wire before those above and below. The order of the original by default.
    HORIZONTAL_FIRST_OUTWARD(true, true),
    /// The furthest first, those beside the wire before those above and below.
    HORIZONTAL_FIRST_INWARD(true, false),
    /// The nearest first, those below and above the wire before those beside it.
    VERTICAL_FIRST_OUTWARD(false, true),
    /// The furthest first, those below and above the wire before those beside it.
    VERTICAL_FIRST_INWARD(false, false);

    private final Map<BlockFace, Neighbors> byFlow = new EnumMap<>(BlockFace.class);

    UpdateOrder(final boolean horizontalFirst, final boolean outward) {
        for (final BlockFace flow : BlockFace.HORIZONTAL) {
            byFlow.put(flow, Neighbors.of(flow, horizontalFirst, outward));
        }
    }

    /// {@return the name of the order in the configuration, as the original has it}
    public String configName() {
        return name().toLowerCase(Locale.ROOT);
    }

    /// {@return the names of every order, as written in the configuration}
    public static String names() {
        return Stream.of(values()).map(UpdateOrder::configName).collect(Collectors.joining(", "));
    }

    /// {@return the order with that name, as written in the configuration, `null` for an unknown name}: case and
    /// surrounding spaces do not matter
    public static @Nullable UpdateOrder byName(final String name) {
        final String normalized = name.strip().toLowerCase(Locale.ROOT);
        for (final UpdateOrder order : values()) {
            if (order.configName().equals(normalized)) {
                return order;
            }
        }
        return null;
    }

    /// {@return the blocks around a wire, in order}
    ///
    /// @param flow the horizontal side its power flows to
    Neighbors around(final BlockFace flow) {
        return byFlow.get(flow);
    }

    /// The blocks around a wire whose power flows to a given side, in order.
    ///
    /// @param sides  the four horizontal sides
    /// @param direct all six sides
    /// @param all    the way to the 24 blocks up to two away
    record Neighbors(List<BlockFace> sides, List<BlockFace> direct, List<BlockPosition> all) {

        private static Neighbors of(final BlockFace flow, final boolean horizontalFirst, final boolean outward) {
            final BlockFace right = flow.clockwise();
            final List<BlockFace> sides = List.of(flow, flow.opposite(), right, right.opposite());
            final List<BlockFace> direct = new ArrayList<>(sides);
            direct.addAll(horizontalFirst ? sides.size() : 0, List.of(BlockFace.DOWN, BlockFace.UP));

            final BlockPosition wire = Position.block(0, 0, 0);
            final List<BlockPosition> touching = new ArrayList<>();
            final List<BlockPosition> ahead = new ArrayList<>();
            for (final BlockFace face : direct) {
                touching.add(wire.relative(face));
                ahead.add(wire.relative(face, 2));
            }
            final List<BlockPosition> diagonal = new ArrayList<>();
            for (int first = 0; first < direct.size(); first += 2) {
                for (int second = first + 2; second < direct.size(); second += 2) {
                    diagonal.add(touching.get(first).relative(direct.get(second)));
                    diagonal.add(touching.get(first + 1).relative(direct.get(second + 1)));
                    diagonal.add(touching.get(first).relative(direct.get(second + 1)));
                    diagonal.add(touching.get(first + 1).relative(direct.get(second)));
                }
            }
            final List<List<BlockPosition>> groups = new ArrayList<>(List.of(touching, diagonal, ahead));
            if (!outward) {
                Collections.reverse(groups);
            }
            return new Neighbors(sides, List.copyOf(direct), groups.stream().flatMap(List::stream).toList());
        }
    }
}
