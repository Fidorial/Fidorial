package fr.euphyllia.fidorial.server.tests.redstone;

import fr.fidorial.math.BlockPosition;
import fr.fidorial.registry.TypedKey;
import fr.fidorial.scheduler.TickPriority;
import fr.fidorial.testing.ScenarioTestHelper;
import fr.fidorial.testing.annotation.ScenarioTest;
import fr.fidorial.world.BlockFace;
import fr.fidorial.world.block.BlockData;
import fr.fidorial.world.block.BlockType;
import fr.fidorial.world.redstone.RedstoneBehaviour;
import fr.fidorial.world.redstone.RedstoneWorld;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Consumer;

import static fr.euphyllia.fidorial.server.tests.BlockTestSupport.server;

/// The order updates spread in and ticks run in, against what the wiki tells of it, seen by blocks that note
/// what they are told.
///
/// Sources: [Block update](https://minecraft.wiki/w/Block_update), [Tick](https://minecraft.wiki/w/Tick).
@SuppressWarnings("unused")
public final class RedstoneUpdateTests {

    private RedstoneUpdateTests() {
    }

    /// Gives a block of no use to redstone something to do, in the world of a test alone.
    private static void attach(final Circuit circuit, final String block, final RedstoneBehaviour behaviour) {
        server().registries().redstone().attachVanilla(Circuit.key(block), behaviour);
    }

    /// Has a block do something each time a neighbour of it changes.
    private static void onUpdate(final Circuit circuit, final String block, final Consumer<BlockPosition> action) {
        attach(circuit, block, new RedstoneBehaviour() {
            @Override
            public void neighborChanged(final RedstoneWorld world, final BlockPosition position, final BlockData state,
                                        final TypedKey<BlockType> source) {
                if (world.world() == circuit.world()) {
                    action.accept(position);
                }
            }
        });
    }

    /// Has a block do something each time it ticks.
    private static void onTick(final Circuit circuit, final String block, final Consumer<BlockPosition> action) {
        attach(circuit, block, new RedstoneBehaviour() {
            @Override
            public void tick(final RedstoneWorld world, final BlockPosition position, final BlockData state) {
                if (world.world() == circuit.world()) {
                    action.accept(position);
                }
            }
        });
    }

    /// Notes the updates blocks receive, by the name given to where they are.
    private static final class Witness implements RedstoneBehaviour {

        private final Circuit circuit;
        private final List<String> told = new ArrayList<>();
        private final List<String> shaped = new ArrayList<>();
        private final BlockPosition origin;

        Witness(final Circuit circuit) {
            this.circuit = circuit;
            this.origin = circuit.pos(0, 0, 0);
        }

        private String name(final BlockPosition position) {
            return (position.blockX() - origin.blockX()) + " " + (position.blockY() - origin.blockY()) + " "
                    + (position.blockZ() - origin.blockZ());
        }

        @Override
        public void neighborChanged(final RedstoneWorld world, final BlockPosition position, final BlockData state,
                                    final TypedKey<BlockType> source) {
            if (world.world() == circuit.world()) {
                told.add(name(position));
            }
        }

        @Override
        public BlockData updateShape(final RedstoneWorld world, final BlockPosition position, final BlockData state,
                                     final BlockFace direction, final BlockData neighbor) {
            if (world.world() == circuit.world()) {
                shaped.add(name(position));
            }
            return state;
        }
    }

    /// The neighbours of a block that changed are told west, east, down, up, north, then south; their shapes follow
    /// west, east, north, south, down, then up.
    @ScenarioTest(timeoutTicks = 40)
    public static void neighboursAreToldInOrder(final ScenarioTestHelper helper) {
        final Circuit circuit = new Circuit(helper);
        circuit.at(0, () -> {
            final Witness witness = new Witness(circuit);
            attach(circuit, "sponge", witness);
            for (final BlockFace face : BlockFace.values()) {
                circuit.set(4 + face.dx(), 2 + face.dy(), 4 + face.dz(), "sponge");
            }
            witness.told.clear();
            witness.shaped.clear();
            circuit.set(4, 2, 4, "stone");
            circuit.check(witness.told.equals(List.of("3 2 4", "5 2 4", "4 1 4", "4 3 4", "4 2 3", "4 2 5")), "Told: " + witness.told);
            circuit.check(witness.shaped.equals(List.of("3 2 4", "5 2 4", "4 2 3", "4 2 5", "4 1 4", "4 3 4")), "Shaped: " + witness.shaped);
        }).run();
    }

    /// Updates chain depth first: what a block causes runs before the neighbours still waiting are told.
    @ScenarioTest(timeoutTicks = 40)
    public static void updatesChainDepthFirst(final ScenarioTestHelper helper) {
        final Circuit circuit = new Circuit(helper);
        circuit.at(0, () -> {
            final Witness witness = new Witness(circuit);
            attach(circuit, "wet_sponge", witness);
            // told first, to the west of the change, a lamp turns into something else to tell of it
            onUpdate(circuit, "lapis_block", position -> circuit.redstone().updateNeighbors(position, Circuit.key("lapis_block")));
            circuit.set(3, 0, 4, "lapis_block").set(2, 0, 4, "wet_sponge").set(3, 0, 5, "wet_sponge");
            circuit.set(5, 0, 4, "wet_sponge").set(4, 1, 4, "wet_sponge");
            witness.told.clear();
            circuit.set(4, 0, 4, "stone");
            circuit.check(witness.told.equals(List.of("2 0 4", "3 0 5", "5 0 4", "4 1 4")), "Told: " + witness.told);
        }).run();
    }

    /// The ticks due in a game tick run by priority, then in the order they were scheduled.
    @ScenarioTest(timeoutTicks = 40)
    public static void ticksRunByPriority(final ScenarioTestHelper helper) {
        final Circuit circuit = new Circuit(helper);
        final List<Integer> ran = new ArrayList<>();
        circuit.at(0, () -> {
                    onTick(circuit, "gold_block", position -> ran.add(position.blockX()));
                    circuit.fill(1, 0, 0, 6, 0, 0, "gold_block");
                    final TypedKey<BlockType> block = Circuit.key("gold_block");
                    circuit.redstone().scheduleTick(circuit.pos(1, 0, 0), block, 3, TickPriority.NORMAL);
                    circuit.redstone().scheduleTick(circuit.pos(2, 0, 0), block, 3, TickPriority.HIGH);
                    circuit.redstone().scheduleTick(circuit.pos(3, 0, 0), block, 3, TickPriority.EXTREMELY_HIGH);
                    circuit.redstone().scheduleTick(circuit.pos(4, 0, 0), block, 3, TickPriority.VERY_HIGH);
                    circuit.redstone().scheduleTick(circuit.pos(5, 0, 0), block, 3, TickPriority.HIGH);
                }).at(1, () -> circuit.redstone().scheduleTick(circuit.pos(6, 0, 0), Circuit.key("gold_block"), 2, TickPriority.HIGH))
                .at(2, () -> circuit.check(ran.isEmpty(), "Ran too soon: " + ran))
                .at(3, () -> circuit.check(ran.equals(List.of(3, 4, 2, 5, 6, 1)), "Ran " + ran)).run();
    }

    /// The delay of a repeater is the same wherever it stands, also where the regions of the server may split.
    @ScenarioTest(timeoutTicks = 60)
    public static void delaysHoldAcrossSections(final ScenarioTestHelper helper) {
        final Circuit circuit = new Circuit(helper);
        circuit.at(0, () -> {
            for (final int side : new int[]{6, -8}) {
                for (int step = -4; step < 4; step++) {
                    circuit.set(step, 0, side, "repeater[facing=west]").set(step, 0, side + 2, "repeater[facing=east]");
                    circuit.set(side < 0 ? -15 : 11, 0, step, "repeater[facing=north]").set(side < 0 ? -13 : 13, 0, step, "repeater[facing=south]");
                }
                circuit.set(-5, 0, side, "redstone_block").set(4, 0, side + 2, "redstone_block");
                circuit.set(side < 0 ? -15 : 11, 0, -5, "redstone_block").set(side < 0 ? -13 : 13, 0, 4, "redstone_block");
            }
        }).during(1, 17, tick -> {
            for (final int side : new int[]{6, -8}) {
                for (int step = 0; step < 8; step++) {
                    final String expected = "repeater[powered=" + (tick >= 2 * (step + 1)) + "]";
                    circuit.expect(step - 4, 0, side, expected).expect(3 - step, 0, side + 2, expected);
                    circuit.expect(side < 0 ? -15 : 11, 0, step - 4, expected).expect(side < 0 ? -13 : 13, 0, 3 - step, expected);
                }
            }
        }).run();
    }

    /// So do priorities.
    @ScenarioTest(timeoutTicks = 40)
    public static void prioritiesHoldAcrossSections(final ScenarioTestHelper helper) {
        final Circuit circuit = new Circuit(helper);
        final List<Integer> ran = new ArrayList<>();
        circuit.at(0, () -> {
            onTick(circuit, "diamond_block", position -> ran.add(position.blockX()));
            circuit.fill(-3, 0, 0, 2, 0, 0, "diamond_block");
            final TickPriority[] priorities = {TickPriority.NORMAL, TickPriority.HIGH, TickPriority.EXTREMELY_HIGH};
            for (int index = 0; index < 6; index++) {
                circuit.redstone().scheduleTick(circuit.pos(index - 3, 0, 0), Circuit.key("diamond_block"), 3, priorities[index % 3]);
            }
        }).at(3, () -> circuit.check(ran.equals(List.of(-1, 2, -2, 1, -3, 0)), "Ran " + ran)).run();
    }

    /// Dust tells what is up to two blocks away, once per change, however it is laid.
    @ScenarioTest(timeoutTicks = 40)
    public static void dustTellsUpToTwoBlocksAway(final ScenarioTestHelper helper) {
        final Circuit circuit = new Circuit(helper);
        circuit.at(0, () -> {
            final Witness witness = new Witness(circuit);
            attach(circuit, "iron_block", witness);
            circuit.dust(4, 0, 4);
            circuit.set(6, 0, 4, "iron_block").set(5, 0, 5, "iron_block").set(4, 2, 4, "iron_block").set(7, 0, 4, "iron_block");
            witness.told.clear();
            circuit.set(3, 0, 4, "redstone_block");
            circuit.check(witness.told.size() == 3 && witness.told.containsAll(List.of("6 0 4", "5 0 5", "4 2 4")), "Told: " + witness.told);
        }).run();
    }

    /// A long line lights up in one go: what listens to it sees no power in between.
    @ScenarioTest(timeoutTicks = 40)
    public static void aLineOfDustChangesAtOnce(final ScenarioTestHelper helper) {
        final Circuit circuit = new Circuit(helper);
        circuit.at(0, () -> {
            final List<Integer> seen = new ArrayList<>();
            onUpdate(circuit, "emerald_block", position -> seen.add(circuit.redstone().bestNeighborSignal(position)));
            circuit.dustLine(0, 9, 0, 0).set(10, 0, 0, "emerald_block").set(-1, 0, 0, "redstone_block");
            circuit.check(seen.stream().allMatch(power -> power == 0 || power == 6), "Seen as it lights up: " + seen);
            seen.clear();
            circuit.set(-1, 0, 0, "air");
            circuit.check(!seen.isEmpty() && seen.stream().allMatch(power -> power == 0), "Seen as it goes out: " + seen);
        }).run();
    }
}
