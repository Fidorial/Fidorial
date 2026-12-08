package fr.euphyllia.fidorial.server.tests.lighting;

import fr.euphyllia.fidorial.server.world.chunk.BlockState;
import fr.euphyllia.fidorial.server.world.light.BlockLightProperties;
import fr.fidorial.registry.TypedKey;
import fr.fidorial.registry.keys.BlockTypeKeys;
import fr.fidorial.testing.ScenarioTestHelper;
import fr.fidorial.testing.annotation.ScenarioTest;
import fr.fidorial.world.block.BlockType;

import java.util.HashMap;
import java.util.Map;

import static fr.euphyllia.fidorial.server.tests.lighting.LightScene.STONE;

/// Light that depends on the state of a block, as vanilla gives it per state (`block_light.json`): a lit furnace
/// emits and an unlit one does not, a candle emits more per candle, a double slab stops all light where a bottom
/// slab lets it through, and a waterlogged block stops one level.
@SuppressWarnings("unused")
public final class BlockStateLightTests {

    private BlockStateLightTests() {
    }

    private static BlockState state(final TypedKey<BlockType> block, final String... properties) {
        final Map<String, String> values = new HashMap<>();
        for (int i = 0; i < properties.length; i += 2) {
            values.put(properties[i], properties[i + 1]);
        }
        final BlockState state = BlockState.parseLeniently(block, values);
        if (state == null) {
            throw new IllegalStateException("No state " + values + " for " + block);
        }
        return state;
    }

    private static void expect(final ScenarioTestHelper helper, final int actual, final int expected, final String what) {
        helper.assertTrue(actual == expected, what + " is " + actual + ", expected " + expected);
    }

    @ScenarioTest(timeoutTicks = 20)
    public static void emissionFollowsTheState(final ScenarioTestHelper helper) {
        expect(helper, BlockLightProperties.emission(state(BlockTypeKeys.FURNACE, "lit", "true")), 13, "Emission of a lit furnace");
        expect(helper, BlockLightProperties.emission(state(BlockTypeKeys.FURNACE, "lit", "false")), 0, "Emission of an unlit furnace");
        expect(helper, BlockLightProperties.emission(state(BlockTypeKeys.CANDLE, "candles", "1", "lit", "true")), 3, "Emission of one lit candle");
        expect(helper, BlockLightProperties.emission(state(BlockTypeKeys.CANDLE, "candles", "4", "lit", "true")), 12, "Emission of four lit candles");
        expect(helper, BlockLightProperties.emission(state(BlockTypeKeys.CANDLE, "candles", "4", "lit", "false")), 0, "Emission of four unlit candles");
        expect(helper, BlockLightProperties.emission(state(BlockTypeKeys.LIGHT, "level", "9")), 9, "Emission of a light block of level 9");
        expect(helper, BlockLightProperties.emission(state(BlockTypeKeys.RESPAWN_ANCHOR, "charges", "0")), 0, "Emission of an empty respawn anchor");
        expect(helper, BlockLightProperties.emission(state(BlockTypeKeys.RESPAWN_ANCHOR, "charges", "4")), 15, "Emission of a full respawn anchor");
        expect(helper, BlockLightProperties.emission(state(BlockTypeKeys.SEA_PICKLE, "pickles", "4", "waterlogged", "true")), 15, "Emission of four sea pickles in water");
        expect(helper, BlockLightProperties.emission(state(BlockTypeKeys.SEA_PICKLE, "pickles", "4", "waterlogged", "false")), 0, "Emission of four sea pickles out of water");
        // a block with a behaviour of its own
        expect(helper, BlockLightProperties.emission(state(BlockTypeKeys.REDSTONE_LAMP, "lit", "true")), 15, "Emission of a lit redstone lamp");
    }

    @ScenarioTest(timeoutTicks = 20)
    public static void opacityFollowsTheState(final ScenarioTestHelper helper) {
        expect(helper, BlockLightProperties.opacity(state(BlockTypeKeys.OAK_SLAB, "type", "bottom", "waterlogged", "false")), 0, "Opacity of a bottom slab");
        expect(helper, BlockLightProperties.opacity(state(BlockTypeKeys.OAK_SLAB, "type", "bottom", "waterlogged", "true")), 1, "Opacity of a waterlogged bottom slab");
        expect(helper, BlockLightProperties.opacity(state(BlockTypeKeys.OAK_SLAB, "type", "double")), 15, "Opacity of a double slab");
        expect(helper, BlockLightProperties.opacity(state(BlockTypeKeys.SNOW, "layers", "8")), 15, "Opacity of eight layers of snow");
        expect(helper, BlockLightProperties.opacity(state(BlockTypeKeys.SNOW, "layers", "1")), 0, "Opacity of one layer of snow");
        // a block with a behaviour of its own
        expect(helper, BlockLightProperties.opacity(state(BlockTypeKeys.ENDER_CHEST, "waterlogged", "true")), 1, "Opacity of a waterlogged ender chest");
        expect(helper, BlockLightProperties.opacity(state(BlockTypeKeys.ENDER_CHEST, "waterlogged", "false")), 0, "Opacity of an ender chest");
    }

    @ScenarioTest(timeoutTicks = 20)
    public static void aLitFurnaceLightsItsSurroundings(final ScenarioTestHelper helper) {
        final int y = -28;
        final LightScene scene = new LightScene(-32, 64, true, 1, 1);
        scene.fill(0, -32, 0, scene.width() - 1, -29, scene.depth() - 1, STONE)
                .set(8, y, 8, state(BlockTypeKeys.FURNACE, "lit", "true"))
                .set(9, y, 8, state(BlockTypeKeys.OAK_SLAB, "type", "double"))
                .set(8, y, 9, state(BlockTypeKeys.OAK_SLAB, "type", "bottom", "waterlogged", "false"))
                .set(4, y, 4, state(BlockTypeKeys.FURNACE, "lit", "false"))
                .light();

        expect(helper, scene.block(8, y, 8), 13, "Block light at the lit furnace");
        expect(helper, scene.block(7, y, 8), 12, "Block light next to the lit furnace");
        expect(helper, scene.block(9, y, 8), 0, "Block light inside the double slab");
        expect(helper, scene.block(8, y, 9), 12, "Block light inside the bottom slab");

        scene.edit(8, y, 8, state(BlockTypeKeys.FURNACE, "lit", "false"));
        expect(helper, scene.block(7, y, 8), 0, "Block light next to the furnace once it goes out");
    }
}
