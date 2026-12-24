package fr.euphyllia.fidorial.server.tests.redstone;

import fr.fidorial.item.ItemStack;
import fr.fidorial.registry.keys.ItemKeys;
import fr.fidorial.testing.ScenarioTestHelper;
import fr.fidorial.testing.annotation.ScenarioTest;

import java.util.ArrayList;
import java.util.List;

/// Whole circuits of the kind players build, as the wiki describes them: clocks, memories, and pistons at
/// work.
///
/// Source: [Redstone circuits](https://minecraft.wiki/w/Redstone_circuits).
@SuppressWarnings("unused")
public final class RedstoneCircuitTests {

    private RedstoneCircuitTests() {
    }

    /// {@return the game ticks a signal turned on at}, out of what was seen each game tick
    private static List<Integer> risingEdges(final List<Boolean> seen) {
        final List<Integer> edges = new ArrayList<>();
        for (int tick = 1; tick < seen.size(); tick++) {
            if (seen.get(tick) && !seen.get(tick - 1)) {
                edges.add(tick);
            }
        }
        return edges;
    }

    private static void checkPeriod(final Circuit circuit, final List<Boolean> seen, final int period, final int atLeast) {
        final List<Integer> edges = risingEdges(seen);
        circuit.check(edges.size() >= atLeast, "Turned on " + edges.size() + " times only");
        for (int index = 2; index < edges.size(); index++) {
            final int elapsed = edges.get(index) - edges.get(index - 1);
            circuit.check(elapsed == period, "Turned on after " + elapsed + " game ticks instead of " + period + ", at " + edges);
        }
    }

    /// Two repeaters in a loop pass a pulse around for ever.
    @ScenarioTest(timeoutTicks = 200)
    public static void aLoopOfRepeatersTurnsForEver(final ScenarioTestHelper helper) {
        final Circuit circuit = new Circuit(helper);
        final List<Boolean> seen = new ArrayList<>();
        circuit.at(0, () -> {
                    circuit.set(1, 0, 0, "repeater[facing=west,delay=4]").set(1, 0, 2, "repeater[facing=east,delay=4]");
                    circuit.dust(0, 0, 0).dust(0, 0, 1).dust(0, 0, 2).dust(2, 0, 0).dust(2, 0, 1).dust(2, 0, 2);
                    circuit.set(-1, 0, 0, "redstone_block");
                }).at(4, () -> circuit.set(-1, 0, 0, "air"))
                .during(20, 120, tick -> seen.add(circuit.power(0, 0, 0) > 0))
                .at(121, () -> checkPeriod(circuit, seen, 16, 5)).run();
    }

    /// A torch that turns itself off through a repeater, then back on, is a clock.
    @ScenarioTest(timeoutTicks = 200)
    public static void aTorchTurningItselfOffIsAClock(final ScenarioTestHelper helper) {
        final Circuit circuit = new Circuit(helper);
        final List<Boolean> seen = new ArrayList<>();
        circuit.at(0, () -> {
                    circuit.set(0, 0, 0, "stone").set(1, 0, 0, "stone").dust(1, 1, 0).dust(2, 0, 0).set(2, 0, 1, "repeater[facing=north,delay=4]")
                            .dust(2, 0, 2).dust(1, 0, 2).dust(0, 0, 2).dust(0, 0, 1);
                    circuit.set(0, 1, 0, "redstone_torch");
                }).during(20, 150, tick -> seen.add(circuit.is(0, 1, 0, "redstone_torch[lit=true]")))
                .at(151, () -> checkPeriod(circuit, seen, 20, 5)).run();
    }

    /// A comparator subtracting its own output from its input makes a clock.
    @ScenarioTest(timeoutTicks = 100)
    public static void aComparatorFeedingBackIsAClock(final ScenarioTestHelper helper) {
        final Circuit circuit = new Circuit(helper);
        final List<Boolean> seen = new ArrayList<>();
        circuit.at(0, () -> {
                    circuit.set(1, 0, 0, "comparator[facing=west,mode=subtract]").dust(2, 0, 0).dust(2, 0, 1).dust(1, 0, 1);
                    circuit.set(0, 0, 0, "redstone_block");
                }).during(10, 60, tick -> seen.add(circuit.power(2, 0, 0) == 15))
                .at(61, () -> checkPeriod(circuit, seen, 4, 8)).run();
    }

    /// Two observers watching each other never stop.
    @ScenarioTest(timeoutTicks = 100)
    public static void twoObserversWatchingEachOtherAreAClock(final ScenarioTestHelper helper) {
        final Circuit circuit = new Circuit(helper);
        final List<Boolean> seen = new ArrayList<>();
        circuit.at(0, () -> circuit.set(1, 0, 0, "observer[facing=west]").set(0, 0, 0, "observer[facing=east]"))
                .during(10, 60, tick -> seen.add(circuit.is(0, 0, 0, "observer[powered=true]")))
                .at(61, () -> checkPeriod(circuit, seen, 4, 8)).run();
    }

    /// Two torches holding each other off remember which input came last.
    @ScenarioTest(timeoutTicks = 100)
    public static void aLatchRemembers(final ScenarioTestHelper helper) {
        final Circuit circuit = new Circuit(helper);
        circuit.at(0, () -> {
            // each torch powers the dust that leads to the block of the other
            circuit.set(0, 0, 0, "stone").set(3, 0, 3, "stone");
            circuit.set(1, 0, 0, "redstone_wall_torch[facing=east]").dust(2, 0, 0).dust(3, 0, 0).dust(3, 0, 1).dust(3, 0, 2);
            circuit.set(2, 0, 3, "redstone_wall_torch[facing=west]").dust(1, 0, 3).dust(0, 0, 3).dust(0, 0, 2).dust(0, 0, 1);
            circuit.set(-1, 0, 0, "stone_button[face=wall,facing=west]").set(4, 0, 3, "stone_button[face=wall,facing=east]");
        }).at(10, () -> circuit.use(-1, 0, 0)).at(50, () -> {
            circuit.expect(1, 0, 0, "redstone_wall_torch[lit=false]").expect(2, 0, 3, "redstone_wall_torch[lit=true]");
            circuit.use(4, 0, 3);
        }).at(90, () -> circuit.expect(1, 0, 0, "redstone_wall_torch[lit=true]").expect(2, 0, 3, "redstone_wall_torch[lit=false]")).run();
    }

    /// A sticky piston on short pulses pushes its block, then takes it back: it divides a clock by two.
    @ScenarioTest(timeoutTicks = 100)
    public static void aStickyPistonIsAFlipFlop(final ScenarioTestHelper helper) {
        final Circuit circuit = new Circuit(helper);
        circuit.at(0, () -> {
                    // an observer gives the short pulses
                    circuit.set(0, 0, 0, "sticky_piston[facing=east]").set(1, 0, 0, "redstone_block").set(-1, 0, 0, "observer[facing=west]")
                            .set(2, 0, 1, "redstone_lamp");
                }).at(10, () -> circuit.set(-2, 0, 0, "stone"))
                .at(18, () -> circuit.expect(2, 0, 0, "redstone_block").expect(2, 0, 1, "redstone_lamp[lit=true]")
                        .expect(0, 0, 0, "sticky_piston[extended=false]").set(-2, 0, 0, "dirt"))
                .at(30, () -> circuit.expect(1, 0, 0, "redstone_block").expect(2, 0, 1, "redstone_lamp[lit=false]").set(-2, 0, 0, "stone"))
                .at(42, () -> circuit.expect(2, 0, 0, "redstone_block").expect(2, 0, 1, "redstone_lamp[lit=true]")).run();
    }

    /// Two hoppers passing items back and forth, read by comparators.
    @ScenarioTest(timeoutTicks = 200)
    public static void hoppersMeasuredByComparators(final ScenarioTestHelper helper) {
        final Circuit circuit = new Circuit(helper);
        final int[] most = new int[1];
        final int[] least = {15};
        circuit.at(0, () -> {
            circuit.set(0, 0, 0, "hopper[facing=east]").set(1, 0, 0, "hopper[facing=west]").set(0, 0, 1, "comparator[facing=north]").dust(0, 0, 2);
            circuit.world().hopperAt(circuit.pos(0, 0, 0)).orElseThrow().set(0, ItemStack.of(ItemKeys.STONE, 1));
        }).during(10, 100, tick -> {
            most[0] = Math.max(most[0], circuit.power(0, 0, 2));
            least[0] = Math.min(least[0], circuit.power(0, 0, 2));
        }).at(101, () -> circuit.check(most[0] == 1 && least[0] == 0, "The comparator read from " + least[0] + " to " + most[0])).run();
    }

    /// Two pistons, two slime blocks and two observers move on their own for ever: one half pushes the other, which
    /// pulls it along in turn.
    @ScenarioTest(timeoutTicks = 300)
    public static void aFlyingMachineFlies(final ScenarioTestHelper helper) {
        final Circuit circuit = new Circuit(helper);
        circuit.at(0, () -> {
            // the way ahead is loaded, whatever the size of the sections
            circuit.fill(-9, 9, 4, 9, 9, 6, "air");
            circuit.set(-9, 5, 4, "piston[facing=east]").set(-9, 5, 5, "slime_block").set(-9, 6, 5, "observer[facing=south]");
            circuit.set(-8, 5, 4, "slime_block").set(-8, 5, 5, "sticky_piston[facing=west]").set(-8, 6, 4, "observer[facing=north]");
        }).at(20, () -> {
            circuit.expect(-9, 5, 4, "piston[extended=false]");
            circuit.set(-9, 6, 6, "stone").set(-9, 6, 6, "air");
        }).at(125, () -> {
            // one block every ten game ticks
            int rear = -9;
            while (rear < 9 && !circuit.is(rear, 5, 5, "slime_block")) {
                rear++;
            }
            circuit.check(rear >= 0 && rear <= 2, "The machine only got to " + rear);
            for (int x = -9; x < rear; x++) {
                for (int y = 5; y <= 6; y++) {
                    circuit.expect(x, y, 4, "air").expect(x, y, 5, "air");
                }
            }
        }).run();
    }
}
