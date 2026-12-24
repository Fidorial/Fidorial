package fr.euphyllia.fidorial.server.tests.redstone;

import fr.euphyllia.fidorial.server.entity.item.ServerItemEntity;
import fr.euphyllia.fidorial.server.world.block.redstone.BuiltinRedstone;
import fr.fidorial.item.ItemStack;
import fr.fidorial.registry.keys.ItemKeys;
import fr.fidorial.testing.ScenarioTestHelper;
import fr.fidorial.testing.annotation.ScenarioTest;
import fr.fidorial.world.BlockFace;

import static fr.euphyllia.fidorial.server.tests.BlockTestSupport.server;

/// Tripwire hooks and the string between them, against what the wiki tells of them.
///
/// Sources: [Tripwire Hook](https://minecraft.wiki/w/Tripwire_Hook), [String](https://minecraft.wiki/w/String).
@SuppressWarnings("unused")
public final class TripwireTests {

    private TripwireTests() {
    }

    /// Hangs a hook on a block at each end of a line of string along X, in between `from` and `to`.
    private static void line(final Circuit circuit, final int from, final int to, final int y, final int z) {
        circuit.set(from - 1, y, z, "stone").set(to + 1, y, z, "stone");
        circuit.place(from, y, z, "tripwire_hook", BlockFace.EAST, 0f, 0f).place(to, y, z, "tripwire_hook", BlockFace.WEST, 0f, 0f);
        for (int x = from + 1; x < to; x++) {
            circuit.place(x, y, z, "tripwire", BlockFace.UP, 0f, 0f);
        }
    }

    /// What crosses the string turns both hooks on, and powers the blocks they hang on through.
    @ScenarioTest(timeoutTicks = 100)
    public static void whatCrossesTheStringPullsTheHooks(final ScenarioTestHelper helper) {
        final Circuit circuit = new Circuit(helper);
        final ServerItemEntity[] items = new ServerItemEntity[1];
        circuit.at(0, () -> {
            line(circuit, -3, 5, 0, 0);
            circuit.expect(-3, 0, 0, "tripwire_hook[facing=east,attached=true,powered=false]")
                    .expect(5, 0, 0, "tripwire_hook[facing=west,attached=true,powered=false]")
                    .expect(0, 0, 0, "tripwire[attached=true,powered=false,east=true,west=true,north=false]");
            circuit.dust(-4, 1, 0).dust(6, 1, 0);
            items[0] = circuit.item(1, 0.05, 0, ItemKeys.STONE);
        }).at(3, () -> {
            circuit.expect(1, 0, 0, "tripwire[powered=true]").expect(0, 0, 0, "tripwire[powered=false]");
            circuit.expect(-3, 0, 0, "tripwire_hook[powered=true]").expect(5, 0, 0, "tripwire_hook[powered=true]");
            circuit.expectPower(-4, 1, 0, 15).expectPower(6, 1, 0, 15);
        }).at(40, () -> {
            circuit.expect(5, 0, 0, "tripwire_hook[powered=true]");
            server().entities().despawn(items[0]);
        }).at(51, () -> {
            circuit.expect(1, 0, 0, "tripwire[powered=false]").expect(-3, 0, 0, "tripwire_hook[attached=true,powered=false]")
                    .expectPower(-4, 1, 0, 0).expectPower(6, 1, 0, 0);
        }).run();
    }

    /// Two hooks need string between them, forty at most, and nothing else.
    @ScenarioTest(timeoutTicks = 60)
    public static void howLongALineMayBe(final ScenarioTestHelper helper) {
        final Circuit circuit = new Circuit(helper);
        circuit.at(0, () -> {
            line(circuit, -20, 21, 0, 0);
            circuit.expect(-20, 0, 0, "tripwire_hook[attached=true]").expect(21, 0, 0, "tripwire_hook[attached=true]");
            line(circuit, -20, 22, 0, 2);
            circuit.expect(-20, 0, 2, "tripwire_hook[attached=false]").expect(22, 0, 2, "tripwire_hook[attached=false]");
            line(circuit, 0, 1, 0, 4);
            circuit.expect(0, 0, 4, "tripwire_hook[attached=false]").expect(1, 0, 4, "tripwire_hook[attached=false]");
            // a block in the way undoes the line, until the string is back
            circuit.set(0, 0, 0, "stone").expect(-20, 0, 0, "tripwire_hook[attached=false]").expect(21, 0, 0, "tripwire_hook[attached=false]");
            circuit.expect(1, 0, 0, "tripwire[attached=false,west=false]");
        }).at(20, () -> {
            circuit.place(0, 0, 0, "tripwire", BlockFace.UP, 0f, 0f);
            circuit.expect(-20, 0, 0, "tripwire_hook[attached=true]").expect(21, 0, 0, "tripwire_hook[attached=true]");
        }).run();
    }

    /// Broken by hand, a string gives a last pulse; cut with shears, none.
    @ScenarioTest(timeoutTicks = 60)
    public static void shearsCutWithoutPulling(final ScenarioTestHelper helper) {
        final Circuit circuit = new Circuit(helper);
        circuit.at(0, () -> {
            line(circuit, 0, 4, 0, 0);
            line(circuit, 0, 4, 0, 3);
            BuiltinRedstone.beforeBreak(circuit.world(), circuit.pos(2, 0, 0), circuit.state(2, 0, 0), ItemStack.EMPTY, true);
            circuit.set(2, 0, 0, "air");
            circuit.expect(0, 0, 0, "tripwire_hook[powered=true,attached=false]").expect(4, 0, 0, "tripwire_hook[powered=true,attached=false]");
            BuiltinRedstone.beforeBreak(circuit.world(), circuit.pos(2, 0, 3), circuit.state(2, 0, 3), ItemStack.of(ItemKeys.SHEARS), true);
            circuit.set(2, 0, 3, "air");
            circuit.expect(0, 0, 3, "tripwire_hook[powered=false,attached=false]").expect(4, 0, 3, "tripwire_hook[powered=false,attached=false]");
        }).at(12, () -> circuit.expect(0, 0, 0, "tripwire_hook[powered=false]").expect(4, 0, 0, "tripwire_hook[powered=false]")).run();
    }

    /// A hook goes with the block it hangs on, and lets go of the other end.
    @ScenarioTest(timeoutTicks = 60)
    public static void aHookGoesWithItsWall(final ScenarioTestHelper helper) {
        final Circuit circuit = new Circuit(helper);
        circuit.at(0, () -> {
            line(circuit, 0, 4, 0, 0);
            circuit.set(-1, 0, 0, "air").expect(0, 0, 0, "air").expect(4, 0, 0, "tripwire_hook[attached=false,powered=false]")
                    .expect(2, 0, 0, "tripwire[attached=false]");
        }).run();
    }

    /// In the air, string is touched up to half a block high; on the ground, only at its foot.
    @ScenarioTest(timeoutTicks = 60)
    public static void howHighTheStringIsTouched(final ScenarioTestHelper helper) {
        final Circuit circuit = new Circuit(helper);
        circuit.at(0, () -> {
                    // a slab under the pig holds it a little above the string on the ground
                    circuit.place(0, 0, 0, "tripwire", BlockFace.UP, 0f, 0f).place(0, 2, 3, "tripwire", BlockFace.UP, 0f, 0f);
                    final ServerItemEntity high = circuit.item(0, 0.3, 0, ItemKeys.STONE);
                    final ServerItemEntity low = circuit.item(0, 2.55, 3, ItemKeys.STONE);
                    high.setVelocity(0.0, 0.04, 0.0);
                    low.setVelocity(0.0, 0.04, 0.0);
                }).at(1, () -> circuit.expect(0, 0, 0, "tripwire[powered=false]").expect(0, 2, 3, "tripwire[powered=false]"))
                .at(12, () -> circuit.expect(0, 0, 0, "tripwire[powered=true]").check(circuit.entities(ServerItemEntity.class).size() == 2, "An item is gone"))
                .run();
    }
}
