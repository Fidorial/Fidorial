package fr.euphyllia.fidorial.server.tests.redstone;

import fr.fidorial.entity.ItemEntity;
import fr.fidorial.registry.keys.ItemKeys;
import fr.fidorial.testing.ScenarioTestHelper;
import fr.fidorial.testing.annotation.ScenarioTest;
import fr.fidorial.world.BlockFace;

/// Redstone dust against what the wiki tells of it: how far its power goes, up and down steps too,
/// what it points at, and which blocks it powers.
///
/// Source: [Redstone Dust](https://minecraft.wiki/w/Redstone_Dust).
@SuppressWarnings("unused")
public final class RedstoneDustTests {

    private RedstoneDustTests() {
    }

    /// Dust loses one level of power per block, and all of it once the source is gone, within the same
    /// game tick.
    @ScenarioTest(timeoutTicks = 40)
    public static void powerFadesByOnePerBlock(final ScenarioTestHelper helper) {
        final Circuit circuit = new Circuit(helper);
        circuit.at(0, () -> {
            circuit.dustLine(-8, 9, 0, 0);
            circuit.set(-9, 0, 0, "redstone_block");
            for (int step = 0; step < 18; step++) {
                circuit.expectPower(-8 + step, 0, 0, Math.max(0, 15 - step));
            }
        }).at(1, () -> {
            circuit.set(-9, 0, 0, "air");
            for (int x = -8; x <= 9; x++) {
                circuit.expectPower(x, 0, 0, 0);
            }
        }).run();
    }

    /// The strongest of two sources feeds the dust between them, and the other one takes over once it is gone.
    @ScenarioTest(timeoutTicks = 40)
    public static void theStrongestSourceWins(final ScenarioTestHelper helper) {
        final Circuit circuit = new Circuit(helper);
        circuit.at(0, () -> {
            circuit.dustLine(-5, 5, 0, 0);
            circuit.set(-6, 0, 0, "redstone_block").set(6, 0, 0, "redstone_block");
            circuit.expectPower(-5, 0, 0, 15).expectPower(0, 0, 0, 10).expectPower(5, 0, 0, 15);
            circuit.set(6, 0, 0, "air");
            circuit.expectPower(-5, 0, 0, 15).expectPower(0, 0, 0, 10).expectPower(5, 0, 0, 5);
        }).run();
    }

    /// Power goes up and down steps of one block, and dust is drawn up the side of the block it climbs.
    @ScenarioTest(timeoutTicks = 40)
    public static void dustClimbsAndComesDownSteps(final ScenarioTestHelper helper) {
        final Circuit circuit = new Circuit(helper);
        circuit.at(0, () -> {
            circuit.set(1, 0, 0, "stone").fill(2, 0, 0, 2, 1, 0, "stone").set(3, 0, 0, "stone");
            circuit.dust(0, 0, 0).dust(1, 1, 0).dust(2, 2, 0).dust(3, 1, 0).dust(4, 0, 0);
            circuit.expect(0, 0, 0, "redstone_wire[east=up,west=side,north=none,south=none]");
            circuit.expect(1, 1, 0, "redstone_wire[east=up,west=side]");
            circuit.expect(2, 2, 0, "redstone_wire[east=side,west=side]");
            circuit.set(-1, 0, 0, "redstone_block");
            circuit.expectPower(0, 0, 0, 15).expectPower(1, 1, 0, 14).expectPower(2, 2, 0, 13)
                    .expectPower(3, 1, 0, 12).expectPower(4, 0, 0, 11);
            circuit.set(-1, 0, 0, "air").set(5, 0, 0, "redstone_block");
            circuit.expectPower(4, 0, 0, 15).expectPower(2, 2, 0, 13).expectPower(0, 0, 0, 11);
        }).run();
    }

    /// A solid block over the lower dust cuts it from the upper one; glass does not.
    @ScenarioTest(timeoutTicks = 40)
    public static void aSolidBlockAboveCutsAStep(final ScenarioTestHelper helper) {
        final Circuit circuit = new Circuit(helper);
        circuit.at(0, () -> {
            circuit.set(1, 0, 0, "stone").dust(0, 0, 0).dust(1, 1, 0).set(2, 1, 0, "redstone_block");
            circuit.expectPower(1, 1, 0, 15).expectPower(0, 0, 0, 14).expect(0, 0, 0, "redstone_wire[east=up]");
            circuit.set(0, 1, 0, "glass");
            circuit.expectPower(0, 0, 0, 14).expect(0, 0, 0, "redstone_wire[east=up]");
            circuit.set(0, 1, 0, "stone");
            circuit.expectPower(0, 0, 0, 0).expect(0, 0, 0, "redstone_wire[east=side,north=side]");
            circuit.set(0, 1, 0, "air");
            circuit.expectPower(0, 0, 0, 14).expect(0, 0, 0, "redstone_wire[east=up,north=none]");
        }).run();
    }

    /// Dust on glass receives the power of the dust below it, but gives it none back.
    @ScenarioTest(timeoutTicks = 40)
    public static void powerDoesNotComeDownFromGlass(final ScenarioTestHelper helper) {
        final Circuit circuit = new Circuit(helper);
        circuit.at(0, () -> {
            circuit.set(1, 0, 0, "glass").dust(0, 0, 0).dust(1, 1, 0);
            circuit.set(-1, 0, 0, "redstone_block");
            circuit.expectPower(0, 0, 0, 15).expectPower(1, 1, 0, 14);
            circuit.set(-1, 0, 0, "air");
            circuit.expectPower(0, 0, 0, 0).expectPower(1, 1, 0, 0);
            circuit.set(2, 1, 0, "redstone_block");
            circuit.expectPower(1, 1, 0, 15).expectPower(0, 0, 0, 0);
        }).run();
    }

    /// Alone, dust is a cross; next to one other, a line; at a corner, it turns.
    @ScenarioTest(timeoutTicks = 40)
    public static void dustPointsToWhatIsAroundIt(final ScenarioTestHelper helper) {
        final Circuit circuit = new Circuit(helper);
        circuit.at(0, () -> {
            circuit.dust(0, 0, 0);
            circuit.expect(0, 0, 0, "redstone_wire[north=side,east=side,south=side,west=side]");
            circuit.dust(1, 0, 0);
            circuit.expect(0, 0, 0, "redstone_wire[north=none,east=side,south=none,west=side]");
            circuit.dust(0, 0, 1);
            circuit.expect(0, 0, 0, "redstone_wire[north=none,east=side,south=side,west=none]");
            circuit.set(0, 0, -1, "lever[face=floor]");
            circuit.expect(0, 0, 0, "redstone_wire[north=side,east=side,south=side,west=none]");
            circuit.set(-1, 0, 0, "redstone_lamp");
            circuit.expect(0, 0, 0, "redstone_wire[west=none]");
            circuit.set(0, 0, -1, "air").set(1, 0, 0, "air").set(0, 0, 1, "air");
            circuit.expect(0, 0, 0, "redstone_wire[north=side,east=side,south=side,west=side]");
        }).run();
    }

    /// Dust connects to the ends of a repeater but not to its sides, to a comparator all around, and to the back of
    /// an observer only.
    @ScenarioTest(timeoutTicks = 40)
    public static void dustConnectsToTheEndsOfComponents(final ScenarioTestHelper helper) {
        final Circuit circuit = new Circuit(helper);
        circuit.at(0, () -> {
            circuit.set(1, 0, 0, "repeater[facing=north]").dust(0, 0, 0).dust(0, 0, 1);
            circuit.expect(0, 0, 0, "redstone_wire[east=none]");
            circuit.set(1, 0, 0, "repeater[facing=east]");
            circuit.expect(0, 0, 0, "redstone_wire[east=side]");
            circuit.set(1, 0, 0, "comparator[facing=north]");
            circuit.expect(0, 0, 0, "redstone_wire[east=side]");
            circuit.set(1, 0, 0, "observer[facing=north]");
            circuit.expect(0, 0, 0, "redstone_wire[east=none]");
            circuit.set(1, 0, 0, "observer[facing=west]");
            circuit.expect(0, 0, 0, "redstone_wire[east=none]");
            circuit.set(1, 0, 0, "observer[facing=east]");
            circuit.expect(0, 0, 0, "redstone_wire[east=side]");
        }).run();
    }

    /// Using a cross makes it a dot, which powers nothing beside it, and back.
    @ScenarioTest(timeoutTicks = 40)
    public static void aDotPowersNothingBesideIt(final ScenarioTestHelper helper) {
        final Circuit circuit = new Circuit(helper);
        circuit.at(0, () -> {
            // powered from below, through the block it lies on
            circuit.set(0, 1, 0, "stone").set(1, 2, 0, "redstone_lamp").set(1, 1, 0, "redstone_lamp");
            circuit.dust(0, 2, 0).set(0, 0, 0, "redstone_torch");
        }).at(4, () -> {
            circuit.expectPower(0, 2, 0, 15).expect(1, 2, 0, "redstone_lamp[lit=true]");
            circuit.check(circuit.use(0, 2, 0), "The cross did not turn into a dot");
            circuit.expect(0, 2, 0, "redstone_wire[north=none,east=none,south=none,west=none]");
        }).at(8, () -> {
            circuit.expect(1, 2, 0, "redstone_lamp[lit=false]").expect(1, 1, 0, "redstone_lamp[lit=true]");
            circuit.check(circuit.use(0, 2, 0), "The dot did not turn into a cross");
            circuit.expect(1, 2, 0, "redstone_lamp[lit=true]");
        }).run();
    }

    /// Dust powers what it points at and what it lies on, not what it passes by.
    @ScenarioTest(timeoutTicks = 40)
    public static void dustPowersWhatItPointsAt(final ScenarioTestHelper helper) {
        final Circuit circuit = new Circuit(helper);
        circuit.at(0, () -> {
            circuit.fill(0, 0, 0, 2, 0, 0, "redstone_lamp").set(3, 1, 0, "redstone_lamp").set(1, 1, 1, "redstone_lamp")
                    .set(1, 0, 1, "redstone_lamp");
            circuit.dustLine(0, 2, 1, 0).set(1, 2, 0, "redstone_lamp");
            circuit.set(-1, 1, 0, "redstone_block");
            circuit.expect(0, 0, 0, "redstone_lamp[lit=true]").expect(2, 0, 0, "redstone_lamp[lit=true]");
            circuit.expect(3, 1, 0, "redstone_lamp[lit=true]");
            circuit.expect(1, 2, 0, "redstone_lamp[lit=false]").expect(1, 1, 1, "redstone_lamp[lit=false]");
            circuit.expect(1, 0, 1, "redstone_lamp[lit=true]"); // through the lamp the dust lies on
            circuit.fill(0, 0, 0, 2, 0, 0, "glass");
        }).at(4, () -> circuit.expect(1, 0, 1, "redstone_lamp[lit=false]").expect(3, 1, 0, "redstone_lamp[lit=true]")).run();
    }

    /// A block powered by dust works mechanisms and repeaters, but gives nothing to other dust.
    @ScenarioTest(timeoutTicks = 40)
    public static void aWeaklyPoweredBlockGivesDustNothing(final ScenarioTestHelper helper) {
        final Circuit circuit = new Circuit(helper);
        circuit.at(0, () -> {
            circuit.dust(0, 0, 0).set(1, 0, 0, "stone").dust(2, 0, 0);
            circuit.set(1, 0, 1, "redstone_lamp").set(1, 0, -1, "repeater[facing=south]");
            circuit.set(-1, 0, 0, "redstone_block");
            circuit.expectPower(0, 0, 0, 15).expectPower(2, 0, 0, 0).expect(1, 0, 1, "redstone_lamp[lit=true]");
        }).at(2, () -> circuit.expect(1, 0, -1, "repeater[powered=true]")).run();
    }

    /// A block powered by a repeater gives dust all around it a full power.
    @ScenarioTest(timeoutTicks = 40)
    public static void aStronglyPoweredBlockPowersDust(final ScenarioTestHelper helper) {
        final Circuit circuit = new Circuit(helper);
        circuit.at(0, () -> {
            circuit.set(0, 0, 0, "repeater[facing=west]").set(1, 0, 0, "stone").dust(2, 0, 0).dust(1, 1, 0).dust(1, 0, 1);
            circuit.set(-1, 0, 0, "redstone_block");
        }).at(2, () -> circuit.expectPower(2, 0, 0, 15).expectPower(1, 1, 0, 15).expectPower(1, 0, 1, 15)).run();
    }

    /// Dust goes with the block it lies on, and drops itself.
    @ScenarioTest(timeoutTicks = 40)
    public static void dustBreaksWithTheBlockUnderIt(final ScenarioTestHelper helper) {
        final Circuit circuit = new Circuit(helper);
        circuit.at(0, () -> {
            circuit.set(0, 0, 0, "stone").dust(0, 1, 0).dust(-1, 0, 0).set(1, 1, 0, "redstone_block");
            circuit.expectPower(-1, 0, 0, 14);
            circuit.set(0, 0, 0, "air");
            circuit.expect(0, 1, 0, "air").expectPower(-1, 0, 0, 0);
            circuit.check(circuit.entities(ItemEntity.class).stream().anyMatch(item -> item.item().id().equals(ItemKeys.REDSTONE)),
                    "The dust dropped nothing");
        }).run();
    }

    /// Dust cannot lie on a bottom slab, on a fence or in the air, but does on a hopper and a top slab.
    @ScenarioTest(timeoutTicks = 40)
    public static void whereDustCanLie(final ScenarioTestHelper helper) {
        final Circuit circuit = new Circuit(helper);
        circuit.at(0, () -> {
            for (final String support : new String[]{"stone_slab[type=bottom]", "oak_fence", "air", "oak_leaves"}) {
                circuit.set(0, 0, 0, support);
                circuit.check(circuit.placement(0, 1, 0, "redstone_wire", BlockFace.UP, 0f, 90f) == null,
                        "Dust lies on " + support);
            }
            for (final String support : new String[]{"stone_slab[type=top]", "hopper", "glass", "glowstone", "stone"}) {
                circuit.set(0, 0, 0, support).dust(0, 1, 0).expect(0, 1, 0, "redstone_wire");
            }
        }).run();
    }
}
