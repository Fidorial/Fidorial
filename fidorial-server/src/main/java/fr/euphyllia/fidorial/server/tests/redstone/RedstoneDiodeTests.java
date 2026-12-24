package fr.euphyllia.fidorial.server.tests.redstone;

import fr.fidorial.item.ItemStack;
import fr.fidorial.registry.keys.ItemKeys;
import fr.fidorial.testing.ScenarioTestHelper;
import fr.fidorial.testing.annotation.ScenarioTest;
import fr.fidorial.world.BlockFace;

/// Repeaters and comparators against what the wiki tells of them: their delays, what locks a repeater,
/// what a comparator compares, subtracts and measures.
///
/// Sources: [Redstone Repeater](https://minecraft.wiki/w/Redstone_Repeater),
/// [Redstone Comparator](https://minecraft.wiki/w/Redstone_Comparator).
@SuppressWarnings("unused")
public final class RedstoneDiodeTests {

    private RedstoneDiodeTests() {
    }

    /// A repeater turns on and off two game ticks later per step of its delay.
    @ScenarioTest(timeoutTicks = 60)
    public static void aRepeaterWaitsForItsDelay(final ScenarioTestHelper helper) {
        final Circuit circuit = new Circuit(helper);
        circuit.at(0, () -> {
            for (int delay = 1; delay <= 4; delay++) {
                circuit.set(0, 0, 2 * delay, "repeater[facing=west,delay=" + delay + "]").set(-1, 0, 2 * delay, "redstone_block");
            }
        }).during(1, 9, tick -> {
            for (int delay = 1; delay <= 4; delay++) {
                circuit.expect(0, 0, 2 * delay, "repeater[powered=" + (tick >= 2 * delay) + "]");
            }
        }).at(10, () -> circuit.fill(-1, 0, 1, -1, 0, 8, "air")).during(11, 19, tick -> {
            for (int delay = 1; delay <= 4; delay++) {
                circuit.expect(0, 0, 2 * delay, "repeater[powered=" + (tick - 10 < 2 * delay) + "]");
            }
        }).run();
    }

    /// A repeater gives a full signal ahead of it and nothing on its other sides.
    @ScenarioTest(timeoutTicks = 40)
    public static void aRepeaterRefreshesTheSignalOneWay(final ScenarioTestHelper helper) {
        final Circuit circuit = new Circuit(helper);
        circuit.at(0, () -> {
            circuit.dustLine(-14, -1, 0, 0).set(0, 0, 0, "repeater[facing=west]").dust(1, 0, 0);
            circuit.set(0, 0, 1, "redstone_lamp").set(0, 0, -1, "redstone_lamp").set(0, 1, 0, "redstone_lamp");
            circuit.set(-15, 0, 0, "redstone_block").expectPower(-1, 0, 0, 2);
        }).at(2, () -> {
            circuit.expectPower(1, 0, 0, 15);
            circuit.expect(0, 0, 1, "redstone_lamp[lit=false]").expect(0, 0, -1, "redstone_lamp[lit=false]")
                    .expect(0, 1, 0, "redstone_lamp[lit=false]");
            circuit.set(-15, 0, 0, "air").set(2, 0, 0, "redstone_block");
        }).at(6, () -> circuit.expectPower(1, 0, 0, 15).expect(0, 0, 0, "repeater[powered=false]").expectPower(-1, 0, 0, 0)).run();
    }

    /// A pulse shorter than the delay of a repeater comes out as long as the delay.
    @ScenarioTest(timeoutTicks = 60)
    public static void aRepeaterStretchesShortPulses(final ScenarioTestHelper helper) {
        final Circuit circuit = new Circuit(helper);
        circuit.at(0, () -> circuit.set(0, 0, 0, "repeater[facing=west,delay=4]").set(-1, 0, 0, "redstone_block"))
                .at(1, () -> circuit.set(-1, 0, 0, "air"))
                .during(1, 20, tick -> circuit.expect(0, 0, 0, "repeater[powered=" + (tick >= 8 && tick < 16) + "]"))
                .run();
    }

    /// A powered repeater pointing at its side locks a repeater, on or off; it catches up once unlocked.
    @ScenarioTest(timeoutTicks = 60)
    public static void aRepeaterLocksAnother(final ScenarioTestHelper helper) {
        final Circuit circuit = new Circuit(helper);
        circuit.at(0, () -> {
            circuit.set(0, 0, 0, "repeater[facing=west]").set(0, 0, 1, "repeater[facing=south]");
            circuit.set(0, 0, 2, "redstone_block");
        }).at(2, () -> {
            circuit.expect(0, 0, 0, "repeater[locked=true,powered=false]");
            circuit.set(-1, 0, 0, "redstone_block");
        }).at(6, () -> {
            circuit.expect(0, 0, 0, "repeater[locked=true,powered=false]");
            circuit.set(0, 0, 2, "air");
        }).at(8, () -> circuit.expect(0, 0, 0, "repeater[locked=false,powered=false]")).at(10, () -> {
            circuit.expect(0, 0, 0, "repeater[locked=false,powered=true]");
            circuit.set(0, 0, 2, "redstone_block");
        }).at(12, () -> {
            circuit.expect(0, 0, 0, "repeater[locked=true,powered=true]");
            circuit.set(-1, 0, 0, "air");
        }).at(16, () -> circuit.expect(0, 0, 0, "repeater[locked=true,powered=true]")).run();
    }

    /// Dust beside a repeater does not lock it.
    @ScenarioTest(timeoutTicks = 40)
    public static void dustDoesNotLockARepeater(final ScenarioTestHelper helper) {
        final Circuit circuit = new Circuit(helper);
        circuit.at(0, () -> {
            circuit.set(0, 0, 0, "repeater[facing=west]").dust(0, 0, 1).set(0, 0, 2, "redstone_block");
            circuit.expect(0, 0, 0, "repeater[locked=false]").set(-1, 0, 0, "redstone_block");
        }).at(2, () -> circuit.expect(0, 0, 0, "repeater[locked=false,powered=true]")).run();
    }

    /// Using a repeater goes to the next delay, from the longest back to the shortest.
    @ScenarioTest(timeoutTicks = 40)
    public static void usingARepeaterChangesItsDelay(final ScenarioTestHelper helper) {
        final Circuit circuit = new Circuit(helper);
        circuit.at(0, () -> {
            circuit.set(0, 0, 0, "repeater[facing=west]");
            for (final int delay : new int[]{2, 3, 4, 1}) {
                circuit.check(circuit.use(0, 0, 0), "The repeater ignored the player");
                circuit.expect(0, 0, 0, "repeater[delay=" + delay + "]");
            }
            circuit.check(!circuit.is(0, 0, 0, "repeater[delay=2]"), "The delay did not go back to the shortest");
        }).run();
    }

    /// Comparing, a comparator lets the signal behind it through unless one beside it is stronger; subtracting, it takes
    /// the strongest of those beside it away. Either way it takes two game ticks.
    @ScenarioTest(timeoutTicks = 60)
    public static void aComparatorComparesAndSubtracts(final ScenarioTestHelper helper) {
        final Circuit circuit = new Circuit(helper);
        circuit.at(0, () -> {
            // a line of dust fifteen long gives every signal
            circuit.dustLine(-15, -1, 0, 0).set(0, 0, 0, "comparator[facing=west]").dust(1, 0, 0);
            circuit.set(-10, 0, 1, "redstone_block").expectPower(-1, 0, 0, 6);
        }).at(1, () -> circuit.expectPower(1, 0, 0, 0)).at(2, () -> {
            circuit.expectPower(1, 0, 0, 6).expect(0, 0, 0, "comparator[powered=true]");
            circuit.dust(0, 0, 1).dust(0, 0, 2).dust(0, 0, 3).set(0, 0, 4, "redstone_block");
            circuit.expectPower(0, 0, 1, 13);
        }).at(4, () -> {
            circuit.expectPower(1, 0, 0, 0).expect(0, 0, 0, "comparator[powered=false]");
            circuit.check(circuit.use(0, 0, 0), "The comparator ignored the player");
            circuit.expect(0, 0, 0, "comparator[mode=subtract]");
        }).at(6, () -> {
            circuit.expectPower(1, 0, 0, 0);
            circuit.set(-1, 0, 0, "redstone_block");
        }).at(8, () -> {
            circuit.expectPower(1, 0, 0, 15 - 13);
            circuit.check(circuit.use(0, 0, 0), "The comparator ignored the player");
        }).at(10, () -> circuit.expectPower(1, 0, 0, 15)).run();
    }

    /// A signal as strong beside a comparator as behind it still lets that one through.
    @ScenarioTest(timeoutTicks = 40)
    public static void aComparatorLetsAnEqualSignalThrough(final ScenarioTestHelper helper) {
        final Circuit circuit = new Circuit(helper);
        circuit.at(0, () -> {
            circuit.set(0, 0, 0, "comparator[facing=west]").dust(1, 0, 0).set(-1, 0, 0, "redstone_block").set(0, 0, 1, "redstone_block");
        }).at(2, () -> circuit.expectPower(1, 0, 0, 15)).run();
    }

    /// Only dust, repeaters, comparators and redstone blocks count beside a comparator: not a lever, nor a block it powers.
    @ScenarioTest(timeoutTicks = 40)
    public static void whatCountsBesideAComparator(final ScenarioTestHelper helper) {
        final Circuit circuit = new Circuit(helper);
        circuit.at(0, () -> {
            circuit.set(0, 0, 0, "comparator[facing=west,mode=subtract]").set(-1, 0, 0, "redstone_block").dust(1, 0, 0);
            circuit.set(0, 0, 1, "lever[face=floor,facing=north]");
            circuit.check(circuit.use(0, 0, 1), "The lever ignored the player");
        }).at(2, () -> {
            circuit.expect(0, 0, 1, "lever[powered=true]").expectPower(1, 0, 0, 15);
            circuit.set(0, 0, 1, "stone").set(0, 0, 2, "redstone_torch");
        }).at(4, () -> {
            circuit.expectPower(1, 0, 0, 15);
            circuit.set(0, 0, 1, "redstone_block");
        }).at(6, () -> circuit.expectPower(1, 0, 0, 0)).run();
    }

    /// A comparator measures how full the container behind it is, straight or through a solid block, and follows it.
    @ScenarioTest(timeoutTicks = 60)
    public static void aComparatorMeasuresAContainer(final ScenarioTestHelper helper) {
        final Circuit circuit = new Circuit(helper);
        circuit.at(0, () -> {
            circuit.set(-1, 0, 0, "barrel").set(0, 0, 0, "comparator[facing=west]").dust(1, 0, 0);
            circuit.set(-1, 0, 1, "stone").set(-1, 0, 2, "stone").set(-1, 0, 3, "barrel");
            circuit.set(-1, 0, 4, "stone").set(-1, 0, 5, "comparator[facing=north]").dust(-1, 0, 6);
        }).at(2, () -> {
            circuit.expectPower(1, 0, 0, 0);
            circuit.world().barrelAt(circuit.pos(-1, 0, 0)).orElseThrow().set(0, ItemStack.of(ItemKeys.STONE, 1));
            circuit.world().barrelAt(circuit.pos(-1, 0, 3)).orElseThrow().set(5, ItemStack.of(ItemKeys.STONE, 64));
        }).at(4, () -> {
            // one item is enough for 1, then 14 levels share the slots
            circuit.expectPower(1, 0, 0, 1).expectPower(-1, 0, 6, 1);
            for (int slot = 0; slot < 27; slot++) {
                circuit.world().barrelAt(circuit.pos(-1, 0, 0)).orElseThrow().set(slot, ItemStack.of(ItemKeys.STONE, 64));
                if (slot < 14) {
                    circuit.world().barrelAt(circuit.pos(-1, 0, 3)).orElseThrow().set(slot, ItemStack.of(ItemKeys.ENDER_PEARL, 16));
                }
            }
        }).at(6, () -> circuit.expectPower(1, 0, 0, 15).expectPower(-1, 0, 6, 1 + 14 * 14 / 27)).run();
    }

    /// What a comparator reads out of the state of a block.
    @ScenarioTest(timeoutTicks = 60)
    public static void whatAComparatorReadsOutOfABlock(final ScenarioTestHelper helper) {
        final Circuit circuit = new Circuit(helper);
        final String[] blocks = {"cake", "cake[bites=6]", "water_cauldron[level=2]", "lava_cauldron", "composter[level=8]",
                "beehive[honey_level=5]", "respawn_anchor[charges=2]", "end_portal_frame[eye=true]", "copper_bulb[lit=true]", "cauldron"};
        final int[] levels = {14, 2, 2, 3, 8, 5, 7, 15, 15, 0};
        circuit.at(0, () -> {
            for (int index = 0; index < blocks.length; index++) {
                circuit.set(-1, 0, index, blocks[index]).set(0, 0, index, "comparator[facing=west]").set(1, 0, index, "stone");
            }
        }).at(2, () -> {
            for (int index = 0; index < blocks.length; index++) {
                final int level = circuit.redstone().signal(circuit.pos(0, 0, index), BlockFace.WEST);
                circuit.check(level == levels[index], blocks[index] + " reads " + level + " instead of " + levels[index]);
            }
        }).run();
    }

    /// A comparator beside a repeater locks it, once it gives a signal.
    @ScenarioTest(timeoutTicks = 40)
    public static void aComparatorLocksARepeater(final ScenarioTestHelper helper) {
        final Circuit circuit = new Circuit(helper);
        circuit.at(0, () -> {
            circuit.set(0, 0, 0, "repeater[facing=west]").set(0, 0, 1, "comparator[facing=south]").set(0, 0, 2, "redstone_block");
        }).at(2, () -> {
            circuit.expect(0, 0, 0, "repeater[locked=true]").set(-1, 0, 0, "redstone_block");
        }).at(6, () -> circuit.expect(0, 0, 0, "repeater[powered=false]")).run();
    }

    /// Repeaters and comparators go with the block they stand on.
    @ScenarioTest(timeoutTicks = 40)
    public static void diodesBreakWithTheBlockUnderThem(final ScenarioTestHelper helper) {
        final Circuit circuit = new Circuit(helper);
        circuit.at(0, () -> {
            circuit.set(0, 0, 0, "stone").set(0, 1, 0, "repeater").set(1, 0, 0, "stone").set(1, 1, 0, "comparator");
            circuit.set(0, 0, 0, "air").set(1, 0, 0, "stone_slab[type=bottom]");
            circuit.expect(0, 1, 0, "air").expect(1, 1, 0, "air");
        }).run();
    }
}
