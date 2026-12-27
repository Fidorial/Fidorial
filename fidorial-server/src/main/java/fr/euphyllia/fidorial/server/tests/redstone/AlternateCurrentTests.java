package fr.euphyllia.fidorial.server.tests.redstone;

import com.mojang.serialization.JavaOps;
import fr.euphyllia.fidorial.server.codecs.configuration.ConfigurationCodecs;
import fr.euphyllia.fidorial.server.configuration.WorldConfiguration;
import fr.euphyllia.fidorial.server.world.ServerWorld;
import fr.euphyllia.fidorial.server.world.block.redstone.alternatecurrent.UpdateOrder;
import fr.fidorial.event.Subscription;
import fr.fidorial.event.redstone.RedstoneDustPowerEvent;
import fr.fidorial.event.redstone.RedstoneUpdateEvent;
import fr.fidorial.math.BlockPosition;
import fr.fidorial.registry.keys.BlockTypeKeys;
import fr.fidorial.testing.ScenarioTestHelper;
import fr.fidorial.testing.annotation.ScenarioTest;
import fr.fidorial.world.BlockFace;
import fr.fidorial.world.block.data.type.RedstoneWire;
import fr.fidorial.world.redstone.RedstoneWorld;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.stream.Collectors;

import static fr.euphyllia.fidorial.server.tests.BlockTestSupport.server;

/// How the power of dust spreads, the way Alternate Current has it: the order the blocks around are told in, how
/// little is done, and what becomes of a network that changes in the middle of all that.
public final class AlternateCurrentTests {

    /// What a wire tells, in order, by the way to each block: Front, Back, Right, Left, Down and Up as its power flows.
    /// What is behind it is left out: the wire that feeds it, then the source.
    private static final Map<UpdateOrder, String> TOLD = Map.of(
            UpdateOrder.HORIZONTAL_FIRST_OUTWARD, "F R L D U FR BL FL BR FD BU FU BD RD LU RU LD FF RR LL DD UU",
            UpdateOrder.HORIZONTAL_FIRST_INWARD, "FF RR LL DD UU FR BL FL BR FD BU FU BD RD LU RU LD F R L D U",
            UpdateOrder.VERTICAL_FIRST_OUTWARD, "D U F R L FD BU BD FU RD LU LD RU FR BL FL BR DD UU FF RR LL",
            UpdateOrder.VERTICAL_FIRST_INWARD, "DD UU FF RR LL FD BU BD FU RD LU LD RU FR BL FL BR D U F R L");

    /// How far from the origin the random networks go.
    private static final int NETWORK = 3;

    private AlternateCurrentTests() {
    }

    private static void setOrder(final ServerWorld world, final UpdateOrder order) {
        final WorldConfiguration configuration = world.configuration();
        world.setConfiguration(new WorldConfiguration(configuration.gameplay(), configuration.storage(), configuration.mobs(),
                new WorldConfiguration.Blocks(configuration.blocks().barrel(), configuration.blocks().hopper(),
                        new WorldConfiguration.RedstoneDust(order))));
    }

    /// {@return the way from a wire to a block, as written in [#TOLD]}
    private static String way(final BlockPosition wire, final BlockPosition block, final BlockFace flow) {
        final List<BlockFace> faces = List.of(flow, flow.opposite(), flow.clockwise(), flow.clockwise().opposite(), BlockFace.DOWN, BlockFace.UP);
        final StringBuilder way = new StringBuilder();
        for (int index = 0; index < faces.size(); index++) {
            final BlockFace face = faces.get(index);
            final int steps = (block.blockX() - wire.blockX()) * face.dx() + (block.blockY() - wire.blockY()) * face.dy()
                    + (block.blockZ() - wire.blockZ()) * face.dz();
            way.append(String.valueOf("FBRLDU".charAt(index)).repeat(Math.max(0, steps)));
        }
        return way.toString();
    }

    /// Surrounds a wire with a type of block, up to two away.
    private static void surround(final Circuit circuit, final int x, final int y, final int z, final String block) {
        for (final BlockFace face : BlockFace.values()) {
            circuit.set(x + face.dx(), y + face.dy(), z + face.dz(), block);
            for (final BlockFace further : BlockFace.values()) {
                if (further != face.opposite()) {
                    circuit.set(x + face.dx() + further.dx(), y + face.dy() + further.dy(), z + face.dz() + further.dz(), block);
                }
            }
        }
    }

    /// {@return the last blocks told, by the way to them from the wire that told them}
    private static String lastTold(final Circuit circuit, final List<BlockPosition> told, final int count, final BlockPosition wire, final BlockFace flow) {
        circuit.check(told.size() >= count, "Only " + told.size() + " blocks were told");
        return told.subList(told.size() - count, told.size()).stream().map(block -> way(wire, block, flow)).collect(Collectors.joining(" "));
    }

    /// The blocks around a wire are told in an order that follows its power: the same whichever way the circuit is turned,
    /// and wherever it is.
    @ScenarioTest(timeoutTicks = 60)
    public static void theOrderFollowsThePower(final ScenarioTestHelper helper) {
        final Circuit circuit = new Circuit(helper);
        circuit.at(0, () -> {
            final List<BlockPosition> told = new ArrayList<>();
            circuit.onUpdate("dried_kelp_block", told::add);
            int place = 0;
            for (final UpdateOrder order : UpdateOrder.values()) {
                setOrder(circuit.world(), order);
                for (final BlockFace flow : BlockFace.HORIZONTAL) {
                    final int x = place % 4 * 9 - 13;
                    final int z = place / 4 * 9 - 14;
                    place++;
                    surround(circuit, x, 5, z, "dried_kelp_block");
                    circuit.set(x - flow.dx(), 5, z - flow.dz(), "air").dust(x, 5, z).dust(x - flow.dx(), 5, z - flow.dz());
                    // the wire that feeds it tells the blocks around first
                    circuit.set(x - 2 * flow.dx(), 5, z - 2 * flow.dz(), "redstone_block").expectPower(x, 5, z, 14);
                    final String last = lastTold(circuit, told, 22, circuit.pos(x, 5, z), flow);
                    circuit.check(last.equals(TOLD.get(order)), order + " towards " + flow + ": told " + last);
                }
            }
        }).run();
    }

    /// In a corner fed by two wires as much, the power goes on as from the one clockwise from the other, whichever way the
    /// circuit is turned.
    @ScenarioTest(timeoutTicks = 60)
    public static void aCornerFedFromTwoSides(final ScenarioTestHelper helper) {
        final Circuit circuit = new Circuit(helper);
        circuit.at(0, () -> {
            final List<BlockPosition> told = new ArrayList<>();
            circuit.onUpdate("hay_block", told::add);
            for (final BlockFace first : BlockFace.HORIZONTAL) {
                final BlockFace flow = first.clockwise();
                final int x = first.dx() * 9;
                final int z = first.dz() * 9;
                surround(circuit, x, 5, z, "hay_block");
                circuit.set(x - first.dx(), 5, z - first.dz(), "air").set(x - flow.dx(), 5, z - flow.dz(), "air");
                circuit.dust(x, 5, z).dust(x - first.dx(), 5, z - first.dz()).dust(x - flow.dx(), 5, z - flow.dz());
                circuit.set(x - first.dx() - flow.dx(), 5, z - first.dz() - flow.dz(), "redstone_block").expectPower(x, 5, z, 14);
                final String last = lastTold(circuit, told, 21, circuit.pos(x, 5, z), flow);
                circuit.check(last.equals("F L D U FR BL FL FD BU FU BD RD LU RU LD FF BB RR LL DD UU"), "Towards " + flow + ": told " + last);
            }
        }).run();
    }

    /// A wire changes once however many times the source feeds its network, and tells no other wire.
    @ScenarioTest(timeoutTicks = 40)
    public static void eachWireChangesOnce(final ScenarioTestHelper helper) {
        final Circuit circuit = new Circuit(helper);
        circuit.at(0, () -> {
            int wires = 0;
            for (int x = -4; x <= 4; x++) {
                for (int z = -4; z <= 4; z++) {
                    if (x != 0 || z != 0) {
                        circuit.dust(x, 0, z);
                        wires++;
                    }
                }
            }
            circuit.set(0, 0, 0, "lever[face=floor]");
            final List<BlockPosition> changed = new ArrayList<>();
            final List<BlockPosition> told = new ArrayList<>();
            final Subscription changes = server().events().subscribe(RedstoneDustPowerEvent.class, event -> {
                if (event.world() == circuit.world()) {
                    changed.add(event.position());
                }
            });
            final Subscription updates = server().events().subscribe(RedstoneUpdateEvent.class, event -> {
                if (event.world() == circuit.world() && event.block() instanceof RedstoneWire && event.source().equals(BlockTypeKeys.REDSTONE_WIRE)) {
                    told.add(event.position());
                }
            });
            try {
                circuit.use(0, 0, 0);
                circuit.expectPower(1, 0, 0, 15).expectPower(4, 0, 4, 8);
                circuit.check(changed.size() == wires, changed.size() + " changes for " + wires + " wires, as they light up");
                changed.clear();
                circuit.use(0, 0, 0);
                circuit.expectPower(1, 0, 0, 0).expectPower(4, 0, 4, 0);
                circuit.check(changed.size() == wires, changed.size() + " changes for " + wires + " wires, as they go out");
                circuit.check(told.isEmpty(), "Wires told by others: " + told);
            } finally {
                changes.unsubscribe();
                updates.unsubscribe();
            }
        }).run();
    }

    /// A block told of a change puts the source back at once: the network ends up as if it had never gone.
    @ScenarioTest(timeoutTicks = 40)
    public static void aSourceThatComesBackMeanwhile(final ScenarioTestHelper helper) {
        final Circuit circuit = new Circuit(helper);
        circuit.at(0, () -> {
            circuit.dustLine(0, 12, 0, 0).set(-1, 0, 0, "redstone_block");
            final int[] told = new int[1];
            circuit.onUpdate("bone_block", _ -> {
                if (++told[0] == 1) {
                    circuit.set(-1, 0, 0, "redstone_block");
                }
            });
            circuit.set(5, 0, 1, "bone_block");
            told[0] = 0;
            circuit.set(-1, 0, 0, "air");
            circuit.check(told[0] > 0, "The block beside the line was told nothing");
            for (int x = 0; x <= 12; x++) {
                circuit.expectPower(x, 0, 0, 15 - x);
            }
        }).run();
    }

    /// A wire goes, and the step its power came down by is cut while the others change: the dust at the bottom does not
    /// wait forever for a power that no longer comes.
    @ScenarioTest(timeoutTicks = 40)
    public static void aStepThatIsCutMeanwhile(final ScenarioTestHelper helper) {
        final Circuit circuit = new Circuit(helper);
        circuit.at(0, () -> {
            circuit.set(1, 0, 0, "stone").set(2, 0, 0, "stone").set(3, 0, 0, "stone");
            circuit.dust(0, 0, 0).dust(1, 1, 0).dust(2, 1, 0).set(3, 1, 0, "daylight_detector[power=5]").set(1, 2, 0, "redstone_block");
            circuit.expectPower(1, 1, 0, 15).expectPower(0, 0, 0, 14).expectPower(2, 1, 0, 14);
            final boolean[] cut = new boolean[1];
            circuit.onUpdate("smooth_stone", _ -> {
                if (circuit.power(2, 1, 0) == 5 && !cut[0]) {
                    cut[0] = true;
                    circuit.set(1, 0, 0, "glass");
                }
            });
            circuit.set(2, 1, 1, "smooth_stone");
            circuit.set(1, 1, 0, "air");
            circuit.check(cut[0], "The step was not cut as the dust changed");
            circuit.expectPower(2, 1, 0, 5).expectPower(0, 0, 0, 0);
        }).run();
    }

    /// A loop loses its source and gets another one on the other side while it changes: no dust goes by the power another one
    /// had before.
    @ScenarioTest(timeoutTicks = 40)
    public static void aLoopFedFromElsewhereMeanwhile(final ScenarioTestHelper helper) {
        final Circuit circuit = new Circuit(helper);
        circuit.at(0, () -> {
            circuit.set(0, 0, 1, "honeycomb_block").set(2, 0, 1, "stone");
            circuit.dust(0, 1, 1).dust(2, 1, 1).dust(1, 0, 1).dustLine(0, 2, 0, 0).dust(0, 0, 2).dust(1, 0, 2);
            circuit.set(2, 0, 2, "redstone_block");
            circuit.expectPower(1, 0, 2, 15).expectPower(1, 0, 1, 14).expectPower(0, 1, 1, 13).expectPower(1, 0, 0, 13).expectPower(2, 0, 0, 12);
            final boolean[] moved = new boolean[1];
            circuit.onUpdate("honeycomb_block", _ -> {
                if (circuit.power(1, 0, 1) == 10 && !moved[0]) {
                    moved[0] = true;
                    circuit.set(2, 0, 2, "air").set(1, 1, 0, "redstone_block");
                }
            });
            circuit.set(2, 0, 2, "daylight_detector[power=11]");
            circuit.check(moved[0], "The source did not move as the dust changed");
            circuit.expectPower(1, 0, 0, 15).expectPower(0, 0, 0, 14).expectPower(2, 0, 0, 14).expectPower(1, 0, 1, 14);
            circuit.expectPower(0, 1, 1, 13).expectPower(2, 1, 1, 13).expectPower(1, 0, 2, 13).expectPower(0, 0, 2, 12);
        }).run();
    }

    /// Dust turns to what is put beside it before its power goes, and once other dust beside it is gone: a trapdoor sees the
    /// shape that remains, as nothing would tell it of the turn alone.
    @ScenarioTest(timeoutTicks = 40)
    public static void dustTurnsBeforeItsPowerGoes(final ScenarioTestHelper helper) {
        final Circuit circuit = new Circuit(helper);
        circuit.at(0, () -> {
            for (final int z : new int[]{-10, 0, 10}) {
                circuit.set(0, 0, z - 1, "lever[face=floor]").dust(0, 0, z).set(0, 0, z + 1, "oak_trapdoor");
                circuit.expect(0, 0, z, "redstone_wire[north=side,south=side,east=none,west=none]");
            }
            // towards a source
            circuit.set(1, 0, -10, "redstone_block");
            circuit.expect(0, 0, -10, "redstone_wire[power=15,north=side,south=none,east=side,west=none]");
            circuit.expect(0, 0, -9, "oak_trapdoor[open=false,powered=false]");
            // towards other dust
            circuit.set(2, 0, 0, "redstone_block").dust(1, 0, 0);
            circuit.expect(0, 0, 0, "redstone_wire[power=14,north=side,south=none,east=side,west=none]");
            circuit.expect(0, 0, 1, "oak_trapdoor[open=false,powered=false]");
            // away from it
            circuit.dust(1, 0, 10).use(0, 0, 9);
            circuit.expectPower(0, 0, 10, 15).expect(0, 0, 11, "oak_trapdoor[open=false,powered=false]");
            circuit.set(1, 0, 10, "air");
            circuit.expect(0, 0, 11, "oak_trapdoor[open=true,powered=true]");
        }).run();
    }

    /// Random networks where a block told of a change makes another one at once: whatever happens in the middle of an
    /// update, every dust ends up with the power it is given.
    @ScenarioTest(timeoutTicks = 200)
    public static void networksThatChangeMeanwhile(final ScenarioTestHelper helper) {
        final Circuit circuit = new Circuit(helper);
        final Random random = new Random(26);
        final int[] left = new int[1];
        circuit.onUpdate("purpur_block", _ -> {
            if (left[0] > 0 && random.nextBoolean()) {
                left[0]--;
                change(circuit, random);
            }
        });
        circuit.during(0, 59, round -> {
            left[0] = 0;
            circuit.fill(-NETWORK, 0, -NETWORK, NETWORK, 3, NETWORK, "air");
            for (int count = 0; count < 160; count++) {
                change(circuit, random);
            }
            for (int turn = 0; turn < 25; turn++) {
                left[0] = 6;
                change(circuit, random);
                for (int x = -NETWORK; x <= NETWORK; x++) {
                    for (int z = -NETWORK; z <= NETWORK; z++) {
                        for (int y = 0; y <= 3; y++) {
                            if (circuit.is(x, y, z, "redstone_wire")) {
                                circuit.expectPower(x, y, z, received(circuit.redstone(), circuit.pos(x, y, z)));
                            }
                        }
                    }
                }
            }
        }).run();
    }

    /// Puts a block on top of what stands somewhere in a random network, or takes one away.
    private static void change(final Circuit circuit, final Random random) {
        final int x = random.nextInt(2 * NETWORK + 1) - NETWORK;
        final int z = random.nextInt(2 * NETWORK + 1) - NETWORK;
        int height = 0;
        while (!circuit.is(x, height, z, "air")) {
            height++;
        }
        final int pick = random.nextInt(20);
        if (height > 0 && (height > 2 || pick < 5)) {
            circuit.set(x, height - 1, z, "air");
        } else if (pick < 13) {
            if (circuit.placement(x, height, z, "redstone_wire", BlockFace.UP, 0f, 90f) != null) {
                circuit.dust(x, height, z);
            }
        } else {
            circuit.set(x, height, z, switch (pick) {
                case 13, 14 -> "redstone_block";
                case 15 -> "daylight_detector[power=" + (1 + random.nextInt(15)) + "]";
                case 16, 17 -> "purpur_block";
                case 18 -> "glass";
                default -> "stone";
            });
        }
    }

    /// {@return the power dust receives from what is around it}
    private static int received(final RedstoneWorld world, final BlockPosition dust) {
        int power = 0;
        for (final BlockFace face : BlockFace.values()) {
            power = Math.max(power, world.signalToDust(dust.relative(face), face));
        }
        for (final BlockFace side : BlockFace.HORIZONTAL) {
            final BlockPosition beside = dust.relative(side);
            final boolean wall = world.isConductor(beside);
            power = Math.max(power, powerOf(world, beside) - 1);
            if (wall && !world.isConductor(dust.relative(BlockFace.UP))) {
                power = Math.max(power, powerOf(world, beside.relative(BlockFace.UP)) - 1);
            } else if (!wall) {
                power = Math.max(power, powerOf(world, beside.relative(BlockFace.DOWN)) - 1);
            }
        }
        return power;
    }

    private static int powerOf(final RedstoneWorld world, final BlockPosition position) {
        return world.blockAt(position) instanceof final RedstoneWire wire ? wire.getPower() : 0;
    }

    /// The configuration of a world names the orders as the original does.
    @ScenarioTest(timeoutTicks = 20)
    public static void theConfigurationNamesTheOrders(final ScenarioTestHelper helper) {
        helper.sequence().execute(() -> {
            for (final UpdateOrder order : UpdateOrder.values()) {
                helper.assertTrue(ConfigurationCodecs.UPDATE_ORDER.parse(JavaOps.INSTANCE, order.configName()).getOrThrow() == order,
                        "Could not read " + order.configName());
            }
            helper.assertTrue(UpdateOrder.names().startsWith("horizontal_first_outward, horizontal_first_inward"), UpdateOrder.names());
            helper.assertTrue(ConfigurationCodecs.UPDATE_ORDER.parse(JavaOps.INSTANCE, "sideways").isError(), "An unknown order was read");
        }).build();
    }
}
