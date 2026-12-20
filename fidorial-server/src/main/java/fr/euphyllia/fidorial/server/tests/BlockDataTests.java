package fr.euphyllia.fidorial.server.tests;

import fr.fidorial.registry.keys.BlockTypeKeys;
import fr.fidorial.testing.ScenarioTestHelper;
import fr.fidorial.testing.annotation.ScenarioTest;
import fr.fidorial.world.BlockFace;
import fr.fidorial.world.block.BlockData;
import fr.fidorial.world.block.Blocks;

import static fr.fidorial.world.block.BlockProperties.HORIZONTAL_FACING;
import static fr.fidorial.world.block.BlockProperties.LEVEL_0_15;
import static fr.fidorial.world.block.BlockProperties.LIT;

/// Block states put together from the values of their properties.
@SuppressWarnings("unused")
public final class BlockDataTests {

    private BlockDataTests() {
    }

    @ScenarioTest(timeoutTicks = 5)
    public static void aStateIsBuiltFromTheValuesItTakes(final ScenarioTestHelper helper) {
        final BlockData furnace = Blocks.data(BlockTypeKeys.FURNACE, LIT.is(true), HORIZONTAL_FACING.is(BlockFace.EAST));
        helper.assertTrue(furnace == Blocks.data("minecraft:furnace[lit=true,facing=east]"),
                "The furnace should take the values given, not be " + furnace);
        helper.assertTrue(Blocks.data(BlockTypeKeys.FURNACE) == Blocks.data("minecraft:furnace"),
                "A block given no value should be in its default state");
    }

    @ScenarioTest(timeoutTicks = 5)
    public static void aStateRefusesWhatItsBlockLacks(final ScenarioTestHelper helper) {
        helper.assertTrue(throwsOn(() -> Blocks.data(BlockTypeKeys.STONE, LIT.is(true))),
                "A stone should refuse to be lit");
        helper.assertTrue(throwsOn(() -> LEVEL_0_15.is(16)), "A level should refuse a value it does not take");
    }

    private static boolean throwsOn(final Runnable building) {
        try {
            building.run();
            return false;
        } catch (final IllegalArgumentException expected) {
            return true;
        }
    }
}
