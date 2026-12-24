package fr.euphyllia.fidorial.server.world.block.redstone;

import fr.euphyllia.fidorial.server.world.redstone.RedstoneEvents;
import fr.euphyllia.fidorial.server.world.redstone.ServerRedstoneWorld;
import fr.fidorial.event.redstone.RedstoneDustPowerEvent;
import fr.fidorial.math.BlockPosition;
import fr.fidorial.registry.keys.BlockTypeKeys;
import fr.fidorial.world.BlockFace;
import fr.fidorial.world.block.data.type.RedstoneWire;
import fr.fidorial.world.redstone.RedstoneWorld;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Deque;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

/// Works out the power of redstone dust, a whole stretch of it at once.
///
/// Dust carries the strongest of what powers it from outside, a lever or a strongly powered block beside
/// it, and of the power of the dust feeding it less one. A change to one dust is thus felt fifteen blocks
/// away at most. When the power of a dust no longer matches what is around it, every dust within that
/// reach is looked at, each is given its final power straight away, the most powered first, and only then
/// are the blocks around told, each once. A line going out does not fade step by step, and what listens to
/// it never sees a power in between.
///
/// Dust feeds the dust beside it, and the dust one block higher or lower beside it unless a conductor
/// above the lower one cuts them off. Power always climbs that step, but only comes down it from dust that
/// lies on a conductor.
///
/// Dust near a chunk that is not loaded may be fed from there: it keeps the power it has, unless it is
/// given more, until that chunk is loaded.
///
/// Source: the "Behavior" of [Redstone Dust](https://minecraft.wiki/w/Redstone_Dust), and how
/// far its updates reach in [Redstone
/// mechanics](https://minecraft.wiki/w/Redstone_mechanics).
final class DustNetwork {

    /// How many dust away a change may still be felt.
    private static final int REACH = RedstoneDustPowerEvent.MAX_POWER;

    private final RedstoneWorld world;

    /// The dust within reach of the change, the nearest first.
    private final Map<BlockPosition, Dust> reached = new LinkedHashMap<>();

    private DustNetwork(final RedstoneWorld world) {
        this.world = world;
    }

    /// Gives the dust at a position, and all the dust its power reaches, the power it should carry. Does
    /// nothing when it already carries it.
    static void settle(final RedstoneWorld world, final BlockPosition position) {
        if (!(world.blockAt(position) instanceof final RedstoneWire wire) || isSettled(world, position, wire)) {
            return;
        }
        final DustNetwork network = new DustNetwork(world);
        network.reach(position, wire);
        network.spread();
        network.apply();
    }

    private static boolean isSettled(final RedstoneWorld world, final BlockPosition position, final RedstoneWire wire) {
        int power = powerFromOutside(world, position);
        for (final Link link : links(world, position)) {
            if (link.feedsBack()) {
                power = Math.max(power, link.wire().getPower() - 1);
            }
        }
        return power == wire.getPower();
    }

    /// {@return the strongest signal a dust receives from anything but dust}
    private static int powerFromOutside(final RedstoneWorld world, final BlockPosition position) {
        int strongest = 0;
        for (final BlockFace face : ServerRedstoneWorld.NEIGHBOR_ORDER) {
            strongest = Math.max(strongest, world.signalToDust(position.relative(face), face));
            if (strongest == RedstoneDustPowerEvent.MAX_POWER) {
                break;
            }
        }
        return strongest;
    }

    /// {@return the dust a dust exchanges power with, and which way it goes}
    static Collection<Link> links(final RedstoneWorld world, final BlockPosition position) {
        final List<Link> links = new ArrayList<>(4);
        final boolean covered = world.isConductor(position.relative(BlockFace.UP));
        final boolean onConductor = world.isConductor(position.relative(BlockFace.DOWN));
        for (final BlockFace side : BlockFace.HORIZONTAL) {
            final BlockPosition beside = position.relative(side);
            if (world.blockAt(beside) instanceof final RedstoneWire wire) {
                links.add(new Link(beside, wire, true, true));
                continue;
            }
            final boolean wall = world.isConductor(beside);
            final BlockPosition above = beside.relative(BlockFace.UP);
            if (!covered && world.blockAt(above) instanceof final RedstoneWire wire) {
                // it only comes back down from dust on a conductor, which the block beside then is
                links.add(new Link(above, wire, true, wall));
            }
            final BlockPosition below = beside.relative(BlockFace.DOWN);
            if (!wall && world.blockAt(below) instanceof final RedstoneWire wire) {
                links.add(new Link(below, wire, onConductor, true));
            }
        }
        return links;
    }

    /// Gathers the dust within reach of the change, with what powers each from outside. The dust just out
    /// of reach counts as what powers it from outside: the change cannot be felt there.
    private void reach(final BlockPosition start, final RedstoneWire wire) {
        final Deque<Dust> toLookAt = new ArrayDeque<>();
        final Dust first = new Dust(start, wire, 0);
        reached.put(start, first);
        toLookAt.add(first);
        for (Dust dust = toLookAt.poll(); dust != null; dust = toLookAt.poll()) {
            dust.candidate = powerFromOutside(world, dust.position);
            if (world.waitsForSurroundings(dust.position)) {
                dust.candidate = Math.max(dust.candidate, dust.wire.getPower());
            }
            for (final Link link : links(world, dust.position)) {
                Dust other = reached.get(link.position());
                if (other == null) {
                    if (dust.distance == REACH) {
                        if (link.feedsBack()) {
                            dust.candidate = Math.max(dust.candidate, link.wire().getPower() - 1);
                        }
                        continue;
                    }
                    other = new Dust(link.position(), link.wire(), dust.distance + 1);
                    reached.put(link.position(), other);
                    toLookAt.add(other);
                }
                if (link.feeds()) {
                    dust.fed.add(other);
                }
            }
        }
    }

    /// Lets the power flow, the most powered dust first: once its turn comes, nothing can give a dust more,
    /// unless a listener of the [RedstoneDustPowerEvent] raises another one.
    private void spread() {
        final List<Deque<Dust>> byPower = new ArrayList<>(REACH + 1);
        for (int power = 0; power <= REACH; power++) {
            byPower.add(new ArrayDeque<>());
        }
        for (final Dust dust : reached.values()) {
            byPower.get(dust.candidate).add(dust);
        }
        int power = REACH;
        while (power >= 0) {
            final Dust dust = byPower.get(power).poll();
            if (dust == null) {
                power--;
                continue;
            }
            if (dust.candidate != power || dust.settled == power) {
                continue; // it was given more power since
            }
            dust.settled = power;
            dust.power = RedstoneEvents.dustPower(world.world(), dust.position, dust.wire, dust.wire.getPower(), power);
            final int passedOn = dust.power - 1;
            for (final Dust fed : dust.fed) {
                if (passedOn > fed.candidate) {
                    fed.candidate = passedOn;
                    byPower.get(passedOn).add(fed);
                    power = Math.max(power, passedOn);
                }
            }
        }
    }

    /// Writes the powers that changed, then tells the blocks up to two away from each dust that changed,
    /// the nearest to the change first, each only once.
    private void apply() {
        final Set<BlockPosition> around = new LinkedHashSet<>();
        for (final Dust dust : reached.values()) {
            if (dust.power == dust.wire.getPower()
                    || !world.setBlock(dust.position, dust.wire.withPower(dust.power), RedstoneWorld.Update.SHAPES)) {
                continue;
            }
            for (final BlockFace face : ServerRedstoneWorld.NEIGHBOR_ORDER) {
                around.add(dust.position.relative(face));
            }
            for (final BlockFace face : ServerRedstoneWorld.NEIGHBOR_ORDER) {
                final BlockPosition beside = dust.position.relative(face);
                for (final BlockFace further : ServerRedstoneWorld.NEIGHBOR_ORDER) {
                    around.add(beside.relative(further));
                }
            }
        }
        for (final BlockPosition position : around) {
            // the dust looked at already carries the right power
            if (!reached.containsKey(position)) {
                world.neighborChanged(position, BlockTypeKeys.REDSTONE_WIRE);
            }
        }
    }

    /// Another dust a dust exchanges power with.
    ///
    /// @param position  where the other dust is
    /// @param wire      its state
    /// @param feeds     whether this dust gives it power
    /// @param feedsBack whether it gives this dust power
    record Link(BlockPosition position, RedstoneWire wire, boolean feeds, boolean feedsBack) {
    }

    /// A dust within reach of the change.
    private static final class Dust {

        private final BlockPosition position;
        private final RedstoneWire wire;
        private final int distance;
        private final List<Dust> fed = new ArrayList<>(4);
        /// The most power found for it so far.
        private int candidate;
        /// The candidate its power was last worked out from, `-1` until then.
        private int settled = -1;
        private int power;

        Dust(final BlockPosition position, final RedstoneWire wire, final int distance) {
            this.position = position;
            this.wire = wire;
            this.distance = distance;
        }
    }
}
