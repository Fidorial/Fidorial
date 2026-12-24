package fr.euphyllia.fidorial.server.tests.redstone;

import fr.fidorial.testing.ScenarioTestHelper;
import fr.fidorial.testing.annotation.ScenarioTest;
import fr.fidorial.world.BlockFace;

/// Rails against what the wiki tells of them: how they join, and how far a signal goes along them.
///
/// Source: [Redstone components](https://minecraft.wiki/w/Redstone_components).
@SuppressWarnings("unused")
public final class RailTests {

    private RailTests() {
    }

    private static Circuit rail(final Circuit circuit, final int x, final int y, final int z, final String type, final float yaw) {
        return circuit.place(x, y, z, type, BlockFace.UP, yaw, 60f);
    }

    /// Rails follow the player, then the rails around: straight, curved, and up a slope.
    @ScenarioTest(timeoutTicks = 40)
    public static void railsJoin(final ScenarioTestHelper helper) {
        final Circuit circuit = new Circuit(helper);
        circuit.at(0, () -> {
            rail(circuit, 3, 0, 3, "rail", 0f).expect(3, 0, 3, "rail[shape=north_south]");
            rail(circuit, 5, 0, 5, "rail", 90f).expect(5, 0, 5, "rail[shape=east_west]");
            // the first turns to the second, and curves for the third
            rail(circuit, 4, 0, 3, "rail", 90f).expect(3, 0, 3, "rail[shape=east_west]").expect(4, 0, 3, "rail[shape=east_west]");
            rail(circuit, 3, 0, 4, "rail", 0f).expect(3, 0, 3, "rail[shape=south_east]");
            // up a step
            circuit.set(1, 0, 8, "stone");
            rail(circuit, 0, 0, 8, "powered_rail", 90f);
            rail(circuit, 1, 1, 8, "powered_rail", 90f);
            circuit.expect(0, 0, 8, "powered_rail[shape=ascending_east]").expect(1, 1, 8, "powered_rail[shape=east_west]");
        }).run();
    }

    /// Where three rails meet, a signal makes the plain rail curve the other way.
    @ScenarioTest(timeoutTicks = 40)
    public static void aSignalSwitchesAJunction(final ScenarioTestHelper helper) {
        final Circuit circuit = new Circuit(helper);
        circuit.at(0, () -> {
            rail(circuit, 3, 0, 3, "rail", 0f);
            rail(circuit, 3, 0, 2, "rail", 0f);
            rail(circuit, 3, 0, 4, "rail", 0f);
            rail(circuit, 4, 0, 3, "rail", 90f);
            final String before = circuit.property(3, 0, 3, "shape");
            circuit.set(2, 0, 3, "redstone_block");
            final String powered = circuit.property(3, 0, 3, "shape");
            circuit.check(before.equals("south_east") && powered.equals("north_east"), "From " + before + " to " + powered);
            circuit.set(2, 0, 3, "air").expect(3, 0, 3, "rail[shape=south_east]");
        }).run();
    }

    /// A signal goes along eight more powered rails, and no further; the activator rail does the same.
    @ScenarioTest(timeoutTicks = 40)
    public static void aSignalGoesAlongEightRails(final ScenarioTestHelper helper) {
        final Circuit circuit = new Circuit(helper);
        circuit.at(0, () -> {
            int z = 0;
            for (final String type : new String[]{"powered_rail", "activator_rail"}) {
                for (int x = -6; x <= 6; x++) {
                    rail(circuit, x, 0, z, type, 90f).expect(x, 0, z, type + "[shape=east_west,powered=false]");
                }
                circuit.set(-7, 0, z, "redstone_block");
                for (int x = -6; x <= 6; x++) {
                    circuit.expect(x, 0, z, type + "[powered=" + (x <= 2) + "]");
                }
                circuit.set(-7, 0, z, "air");
                for (int x = -6; x <= 6; x++) {
                    circuit.expect(x, 0, z, type + "[powered=false]");
                }
                z += 3;
            }
        }).run();
    }

    /// A rail goes with the block under it, or the one it climbs on.
    @ScenarioTest(timeoutTicks = 40)
    public static void railsBreakWithoutSupport(final ScenarioTestHelper helper) {
        final Circuit circuit = new Circuit(helper);
        circuit.at(0, () -> {
            circuit.set(1, 0, 0, "stone").set(1, 0, 3, "stone");
            rail(circuit, 0, 0, 0, "rail", 90f);
            rail(circuit, 1, 1, 0, "rail", 90f);
            circuit.expect(0, 0, 0, "rail[shape=ascending_east]").set(1, 0, 0, "air").expect(1, 1, 0, "air").expect(0, 0, 0, "air");
            circuit.check(circuit.placement(2, 1, 0, "rail", BlockFace.UP, 0f, 60f) == null, "A rail lies in the air");
        }).run();
    }
}
