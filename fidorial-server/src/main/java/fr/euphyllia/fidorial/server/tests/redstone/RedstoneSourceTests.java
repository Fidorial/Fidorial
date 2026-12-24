package fr.euphyllia.fidorial.server.tests.redstone;

import fr.euphyllia.fidorial.server.entity.EntityTypes;
import fr.euphyllia.fidorial.server.entity.item.ServerItemEntity;
import fr.euphyllia.fidorial.server.entity.mob.AbstractMovingMob;
import fr.euphyllia.fidorial.server.entity.projectile.ArrowEntity;
import fr.fidorial.item.ItemStack;
import fr.fidorial.registry.keys.ItemKeys;
import fr.fidorial.testing.ScenarioTestHelper;
import fr.fidorial.testing.annotation.ScenarioTest;
import fr.fidorial.world.BlockFace;

import static fr.euphyllia.fidorial.server.tests.BlockTestSupport.server;

/// What gives a signal, against what the wiki tells of it: torches, levers, buttons, pressure plates,
/// observers, targets and the like, when each turns on and off, and what it powers.
///
/// Source: [Redstone components](https://minecraft.wiki/w/Redstone_components) and the page of each block.
@SuppressWarnings("unused")
public final class RedstoneSourceTests {

    private RedstoneSourceTests() {
    }

    /// A torch turns off two game ticks after the block it stands on got power, and back on two game ticks after it lost
    /// it.
    @ScenarioTest(timeoutTicks = 60)
    public static void aTorchInvertsTheBlockItStandsOn(final ScenarioTestHelper helper) {
        final Circuit circuit = new Circuit(helper);
        circuit.at(0, () -> {
                    circuit.set(0, 0, 0, "stone").place(0, 1, 0, "redstone_torch", BlockFace.UP, 0f, 90f).set(1, 0, 0, "stone").dust(1, 1, 0);
                    circuit.set(-1, 0, 0, "lever[face=wall,facing=west]");
                    circuit.expect(0, 1, 0, "redstone_torch[lit=true]").expectPower(1, 1, 0, 15);
                    circuit.use(-1, 0, 0);
                }).at(1, () -> circuit.expect(0, 1, 0, "redstone_torch[lit=true]")).at(2, () -> {
                    circuit.expect(0, 1, 0, "redstone_torch[lit=false]").expectPower(1, 1, 0, 0);
                    circuit.use(-1, 0, 0);
                }).at(3, () -> circuit.expect(0, 1, 0, "redstone_torch[lit=false]"))
                .at(4, () -> circuit.expect(0, 1, 0, "redstone_torch[lit=true]").expectPower(1, 1, 0, 15)).run();
    }

    /// On a wall as on the floor, a torch powers through the block above it, and never the block that holds it.
    @ScenarioTest(timeoutTicks = 40)
    public static void aTorchPowersTheBlockAboveIt(final ScenarioTestHelper helper) {
        final Circuit circuit = new Circuit(helper);
        circuit.at(0, () -> {
            circuit.set(0, 0, 0, "stone").place(1, 0, 0, "redstone_torch", BlockFace.EAST, 0f, 0f);
            circuit.expect(1, 0, 0, "redstone_wall_torch[facing=east,lit=true]");
            circuit.set(1, 1, 0, "stone").set(2, 0, 0, "stone").dust(2, 1, 0);
            circuit.set(0, 1, 0, "stone").set(-1, 0, 0, "redstone_lamp");
            circuit.expectPower(2, 1, 0, 15).expect(-1, 0, 0, "redstone_lamp[lit=false]");
        }).run();
    }

    /// A torch that turns off more than eight times in sixty game ticks burns out, and lights up again later.
    @ScenarioTest(timeoutTicks = 300)
    public static void aTorchBurnsOut(final ScenarioTestHelper helper) {
        final Circuit circuit = new Circuit(helper);
        turnOffAndOn(circuit, 9, false);
        circuit.at(100, () -> {
            // an update does not wake it up before its time
            circuit.expect(0, 1, 0, "redstone_torch[lit=false]");
        }).at(50 + 160, () -> circuit.expect(0, 1, 0, "redstone_torch[lit=true]")).run();
    }

    /// Eight times are not enough to burn a torch out.
    @ScenarioTest(timeoutTicks = 100)
    public static void aSlowClockDoesNotBurnATorchOut(final ScenarioTestHelper helper) {
        final Circuit circuit = new Circuit(helper);
        turnOffAndOn(circuit, 8, true);
        circuit.run();
    }

    /// Turns a torch off, then back on, every six game ticks.
    ///
    /// @param backOn whether it is back on the last time as the others
    private static void turnOffAndOn(final Circuit circuit, final int times, final boolean backOn) {
        circuit.at(0, () -> circuit.set(0, 0, 0, "stone").place(0, 1, 0, "redstone_torch", BlockFace.UP, 0f, 90f)
                .set(-1, 0, 0, "lever[face=wall,facing=west]"));
        for (int time = 0; time < times; time++) {
            final int start = 6 * time;
            final boolean lit = backOn || time < times - 1;
            circuit.at(start, () -> circuit.use(-1, 0, 0));
            circuit.at(start + 2, () -> circuit.expect(0, 1, 0, "redstone_torch[lit=false]").use(-1, 0, 0));
            circuit.at(start + 4, () -> circuit.expect(0, 1, 0, "redstone_torch[lit=" + lit + "]"));
        }
    }

    /// A lever powers what is around it, and through the block it hangs on.
    @ScenarioTest(timeoutTicks = 40)
    public static void aLeverPowersThroughItsBlock(final ScenarioTestHelper helper) {
        final Circuit circuit = new Circuit(helper);
        circuit.at(0, () -> {
            circuit.set(0, 1, 0, "stone").place(1, 1, 0, "lever", BlockFace.EAST, 0f, 0f);
            circuit.expect(1, 1, 0, "lever[face=wall,facing=east,powered=false]");
            circuit.dust(0, 2, 0).set(0, 1, 1, "redstone_lamp").set(1, 2, 0, "redstone_lamp");
            circuit.check(circuit.use(1, 1, 0), "The lever ignored the player");
            circuit.expect(1, 1, 0, "lever[powered=true]").expectPower(0, 2, 0, 15).expect(0, 1, 1, "redstone_lamp[lit=true]")
                    .expect(1, 2, 0, "redstone_lamp[lit=true]");
            circuit.use(1, 1, 0);
            circuit.expect(1, 1, 0, "lever[powered=false]").expectPower(0, 2, 0, 0);
        }).at(4, () -> circuit.expect(0, 1, 1, "redstone_lamp[lit=false]").expect(1, 2, 0, "redstone_lamp[lit=false]")).run();
    }

    /// What powers a block through stops when it is broken, or when that block is.
    @ScenarioTest(timeoutTicks = 40)
    public static void aBrokenLeverPowersNothing(final ScenarioTestHelper helper) {
        final Circuit circuit = new Circuit(helper);
        circuit.at(0, () -> {
            circuit.set(0, 0, 0, "stone").set(0, 1, 0, "lever[face=floor]").dust(1, 0, 0);
            circuit.use(0, 1, 0);
            circuit.expectPower(1, 0, 0, 15).set(0, 1, 0, "air").expectPower(1, 0, 0, 0);
            circuit.set(0, 1, 0, "lever[face=floor]").use(0, 1, 0);
            circuit.expectPower(1, 0, 0, 15).set(0, 0, 0, "air").expect(0, 1, 0, "air").expectPower(1, 0, 0, 0);
        }).run();
    }

    /// A stone button stays in for twenty game ticks, a wooden one for thirty.
    @ScenarioTest(timeoutTicks = 60)
    public static void aButtonPopsBackOut(final ScenarioTestHelper helper) {
        final Circuit circuit = new Circuit(helper);
        circuit.at(0, () -> {
            circuit.set(0, 0, 0, "stone_button[face=floor]").set(2, 0, 0, "oak_button[face=floor]")
                    .set(4, 0, 0, "polished_blackstone_button[face=floor]").dust(0, 0, 1);
            circuit.use(0, 0, 0);
            circuit.use(2, 0, 0);
            circuit.use(4, 0, 0);
            circuit.expectPower(0, 0, 1, 15);
        }).during(1, 32, tick -> {
            circuit.expect(0, 0, 0, "stone_button[powered=" + (tick < 20) + "]").expectPower(0, 0, 1, tick < 20 ? 15 : 0);
            circuit.expect(2, 0, 0, "oak_button[powered=" + (tick < 30) + "]");
            circuit.expect(4, 0, 0, "polished_blackstone_button[powered=" + (tick < 20) + "]");
        }).run();
    }

    /// An arrow presses a wooden button and holds it in for as long as it is stuck there, but does nothing to a stone one.
    @ScenarioTest(timeoutTicks = 200)
    public static void anArrowHoldsAWoodenButton(final ScenarioTestHelper helper) {
        final Circuit circuit = new Circuit(helper);
        final ArrowEntity[] arrows = new ArrowEntity[2];
        circuit.at(0, () -> {
            circuit.fill(5, 0, 0, 5, 1, 2, "stone").set(4, 1, 0, "oak_button[face=wall,facing=west]")
                    .set(4, 1, 2, "stone_button[face=wall,facing=west]");
            arrows[0] = circuit.arrow(1.5, 1.5, 0.5, 1.0, 0.0, 0.0);
            arrows[1] = circuit.arrow(1.5, 1.5, 2.5, 1.0, 0.0, 0.0);
        }).at(20, () -> {
            circuit.check(arrows[0].isStuck() && arrows[1].isStuck(), "The arrows are not stuck in the wall");
            circuit.expect(4, 1, 0, "oak_button[powered=true]").expect(4, 1, 2, "stone_button[powered=false]");
        }).at(80, () -> {
            circuit.expect(4, 1, 0, "oak_button[powered=true]");
            server().entities().despawn(arrows[0]);
        }).at(112, () -> circuit.expect(4, 1, 0, "oak_button[powered=false]")).run();
    }

    /// A wooden plate feels items and mobs, a stone one only mobs; both power through the block under them, and turn off
    /// within twenty game ticks once nothing is left on them.
    @ScenarioTest(timeoutTicks = 100)
    public static void aPlateFeelsWhatIsOnIt(final ScenarioTestHelper helper) {
        final Circuit circuit = new Circuit(helper);
        final ServerItemEntity[] items = new ServerItemEntity[1];
        final AbstractMovingMob[] pigs = new AbstractMovingMob[1];
        circuit.at(0, () -> {
            circuit.fill(0, 0, 0, 4, 0, 0, "stone").set(0, 1, 0, "oak_pressure_plate").set(2, 1, 0, "stone_pressure_plate")
                    .set(4, 1, 0, "stone_pressure_plate").dust(0, 0, 1).dust(4, 0, 1);
            items[0] = circuit.item(0, 1.1, 0, ItemKeys.STONE);
            circuit.item(2, 1.1, 0, ItemKeys.STONE);
            pigs[0] = circuit.mob(4, 1.1, 0, EntityTypes.PIG);
        }).at(4, () -> {
            circuit.expect(0, 1, 0, "oak_pressure_plate[powered=true]").expectPower(0, 0, 1, 15);
            circuit.expect(2, 1, 0, "stone_pressure_plate[powered=false]");
            circuit.expect(4, 1, 0, "stone_pressure_plate[powered=true]").expectPower(4, 0, 1, 15);
        }).at(50, () -> {
            circuit.expect(0, 1, 0, "oak_pressure_plate[powered=true]").expect(4, 1, 0, "stone_pressure_plate[powered=true]");
            server().entities().despawn(items[0]);
            server().entities().despawn(pigs[0]);
        }).at(70, () -> {
            circuit.expect(0, 1, 0, "oak_pressure_plate[powered=false]").expectPower(0, 0, 1, 0);
            circuit.expect(4, 1, 0, "stone_pressure_plate[powered=false]").expectPower(4, 0, 1, 0);
        }).run();
    }

    /// A light weighted plate gives one level per entity on it, a heavy one a level for every ten started, and both look
    /// again every ten game ticks.
    @ScenarioTest(timeoutTicks = 100)
    public static void weightedPlatesCount(final ScenarioTestHelper helper) {
        final Circuit circuit = new Circuit(helper);
        circuit.at(0, () -> {
            circuit.set(0, 0, 0, "light_weighted_pressure_plate").set(3, 0, 0, "heavy_weighted_pressure_plate");
            // different items, which do not merge
            circuit.item(0, 0.1, 0, ItemKeys.STONE);
            circuit.item(0, 0.1, 0, ItemKeys.DIRT);
            circuit.item(0, 0.1, 0, ItemKeys.APPLE);
            circuit.item(3, 0.1, 0, ItemKeys.STONE);
        }).at(12, () -> {
            circuit.expect(0, 0, 0, "light_weighted_pressure_plate[power=3]").expect(3, 0, 0, "heavy_weighted_pressure_plate[power=1]");
            for (int count = 0; count < 10; count++) {
                // no longer merging: each is as full as it gets
                circuit.item(3, 0.1, 0, ItemKeys.ENDER_PEARL).setItem(ItemStack.of(ItemKeys.ENDER_PEARL, 16));
            }
        }).at(24, () -> circuit.expect(3, 0, 0, "heavy_weighted_pressure_plate[power=2]")).run();
    }

    /// An observer gives a pulse of two game ticks behind it, two game ticks after what is in front of it changed.
    @ScenarioTest(timeoutTicks = 60)
    public static void anObserverPulses(final ScenarioTestHelper helper) {
        final Circuit circuit = new Circuit(helper);
        circuit.at(0, () -> {
                    circuit.set(0, 0, 0, "observer[facing=west]").dust(1, 0, 0).set(0, 0, 1, "redstone_lamp").set(0, 1, 0, "redstone_lamp");
                }).at(10, () -> circuit.expect(0, 0, 0, "observer[powered=false]").set(-1, 0, 0, "stone"))
                .during(11, 20, tick -> {
                    final boolean on = tick == 12 || tick == 13;
                    circuit.expect(0, 0, 0, "observer[powered=" + on + "]").expectPower(1, 0, 0, on ? 15 : 0);
                    circuit.expect(0, 0, 1, "redstone_lamp[lit=false]").expect(0, 1, 0, "redstone_lamp[lit=false]");
                }).run();
    }

    /// An observer sees a repeater switch, a door open, and another observer; it powers through the block behind it.
    @ScenarioTest(timeoutTicks = 60)
    public static void observersWatchAndChain(final ScenarioTestHelper helper) {
        final Circuit circuit = new Circuit(helper);
        circuit.at(0, () -> {
            circuit.set(0, 0, 0, "oak_trapdoor").set(1, 0, 0, "observer[facing=west]").set(2, 0, 0, "observer[facing=west]")
                    .set(3, 0, 0, "stone").dust(4, 0, 0);
        }).at(10, () -> circuit.check(circuit.use(0, 0, 0), "The trapdoor ignored the player")).during(11, 22, tick -> {
            circuit.expect(1, 0, 0, "observer[powered=" + (tick == 12 || tick == 13) + "]");
            // it sees the first one turn on, then off
            final boolean second = tick == 14 || tick == 15;
            circuit.expect(2, 0, 0, "observer[powered=" + second + "]").expectPower(4, 0, 0, second ? 15 : 0);
        }).run();
    }

    /// Placed by a player, the face of an observer looks where they do.
    @ScenarioTest(timeoutTicks = 40)
    public static void anObserverLooksAway(final ScenarioTestHelper helper) {
        final Circuit circuit = new Circuit(helper);
        circuit.at(0, () -> {
            circuit.place(0, 0, 0, "observer", BlockFace.UP, 180f, 0f).expect(0, 0, 0, "observer[facing=north]");
            circuit.place(1, 0, 0, "observer", BlockFace.UP, 0f, 90f).expect(1, 0, 0, "observer[facing=down]");
            circuit.place(2, 0, 0, "observer", BlockFace.UP, -90f, 0f).expect(2, 0, 0, "observer[facing=east]");
        }).run();
    }

    /// An arrow in the middle of a target makes it give a full signal for twenty game ticks, one near its edge a weak one.
    @ScenarioTest(timeoutTicks = 80)
    public static void aTargetTellsHowCloseTheArrowIs(final ScenarioTestHelper helper) {
        final Circuit circuit = new Circuit(helper);
        final int[] middle = new int[2];
        final int[] edge = new int[2];
        circuit.at(0, () -> {
            circuit.fill(5, 0, 0, 5, 0, 3, "stone").set(5, 1, 0, "target").set(5, 1, 3, "target");
            circuit.arrow(3.0, 1.52, 0.5, 1.0, 0.0, 0.0);
            circuit.arrow(3.0, 1.98, 3.03, 1.0, 0.0, 0.0);
        }).during(1, 60, tick -> {
            count(middle, Integer.parseInt(circuit.property(5, 1, 0, "power")));
            count(edge, Integer.parseInt(circuit.property(5, 1, 3, "power")));
        }).at(61, () -> {
            circuit.check(middle[0] >= 13 && middle[1] == 20, "In the middle: " + middle[0] + " for " + middle[1] + " game ticks");
            circuit.check(edge[0] >= 1 && edge[0] <= 4 && edge[1] == 20, "At the edge: " + edge[0] + " for " + edge[1] + " game ticks");
        }).run();
    }

    /// Notes the strongest signal seen, and for how many game ticks there was one.
    private static void count(final int[] seen, final int power) {
        seen[0] = Math.max(seen[0], power);
        seen[1] += power > 0 ? 1 : 0;
    }

    /// A trapped chest gives one level per player looking into it, and powers through the block under it; a plain chest
    /// nothing.
    @ScenarioTest(timeoutTicks = 60)
    public static void aTrappedChestTellsWhoLooksIn(final ScenarioTestHelper helper) {
        final Circuit circuit = new Circuit(helper);
        circuit.at(0, () -> {
            circuit.set(0, 0, 0, "stone").set(0, 1, 0, "trapped_chest").set(1, 0, 0, "redstone_lamp")
                    .set(0, 1, 1, "redstone_lamp");
            circuit.check(circuit.use(0, 1, 0), "The chest ignored the player");
        }).at(2, () -> {
            circuit.expect(1, 0, 0, "redstone_lamp[lit=true]").expect(0, 1, 1, "redstone_lamp[lit=true]");
            final int level = circuit.redstone().signal(circuit.pos(0, 1, 0), BlockFace.SOUTH);
            circuit.check(level == 1, "One player gives " + level);
            circuit.player().closeInventory();
        }).at(8, () -> circuit.expect(1, 0, 0, "redstone_lamp[lit=false]").expect(0, 1, 1, "redstone_lamp[lit=false]")).run();
    }

    /// Dust points at a lectern, a jukebox and the sculk sensors, and gets what the state of these blocks tells.
    @ScenarioTest(timeoutTicks = 40)
    public static void aFewBlocksEmitWhatTheirStateTells(final ScenarioTestHelper helper) {
        final Circuit circuit = new Circuit(helper);
        circuit.at(0, () -> {
            circuit.dust(0, 0, 0);
            for (final String block : new String[]{"lectern", "jukebox", "sculk_sensor", "calibrated_sculk_sensor"}) {
                circuit.set(1, 0, 0, block);
                circuit.expect(0, 0, 0, "redstone_wire[east=side,west=side,north=none,south=none]").expectPower(0, 0, 0, 0);
            }
            circuit.set(1, 0, 0, "lectern[powered=true]").expectPower(0, 0, 0, 15);
            circuit.set(1, 0, 0, "lectern[powered=false]").expectPower(0, 0, 0, 0);
            circuit.set(1, 0, 0, "sculk_sensor[power=7]").expectPower(0, 0, 0, 7);
            circuit.set(1, 0, 0, "calibrated_sculk_sensor[power=3]").expectPower(0, 0, 0, 3);
            circuit.set(1, 0, 0, "air").expectPower(0, 0, 0, 0);
        }).run();
    }
}
