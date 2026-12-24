package fr.euphyllia.fidorial.server.world.block.redstone;

import fr.fidorial.math.BlockPosition;
import fr.fidorial.registry.TypedKey;
import fr.fidorial.registry.keys.BlockTypeKeys;
import fr.fidorial.world.BlockFace;
import fr.fidorial.world.block.BlockData;
import fr.fidorial.world.block.BlockProperties;
import fr.fidorial.world.block.BlockType;
import fr.fidorial.world.redstone.RedstoneBehaviour;
import fr.fidorial.world.redstone.SignalGetter;

import java.util.HashMap;
import java.util.Map;
import java.util.function.ToIntFunction;

/// A block that takes no part in redstone but for the level a comparator reads out of its state: the slices
/// left of a cake, the water of a cauldron, the charge of a respawn anchor.
///
/// Source: the blocks other than containers of
/// [Redstone Comparator](https://minecraft.wiki/w/Redstone_Comparator).
///
/// @param level the level read out of a state
record MeasuredBlock(ToIntFunction<BlockData> level) implements RedstoneBehaviour {

    private static final int CAKE_SLICES = 7;
    private static final int PER_SLICE = 2;
    private static final int FULL_CAULDRON = 3;
    private static final int[] BY_CHARGES = {0, 3, 7, 11, 15};
    private static final int EYE = 15;

    /// {@return the blocks read by their state alone}, each with its behaviour
    static Map<TypedKey<BlockType>, MeasuredBlock> all(final Iterable<BlockType> types) {
        final Map<TypedKey<BlockType>, MeasuredBlock> measured = new HashMap<>();
        measured.put(BlockTypeKeys.CAKE, of(state -> PER_SLICE * (CAKE_SLICES - state.get(BlockProperties.BITES))));
        measured.put(BlockTypeKeys.CAULDRON, of(_ -> 0));
        measured.put(BlockTypeKeys.WATER_CAULDRON, of(state -> state.get(BlockProperties.LEVEL_1_3)));
        measured.put(BlockTypeKeys.POWDER_SNOW_CAULDRON, of(state -> state.get(BlockProperties.LEVEL_1_3)));
        measured.put(BlockTypeKeys.LAVA_CAULDRON, of(_ -> FULL_CAULDRON));
        measured.put(BlockTypeKeys.COMPOSTER, of(state -> state.get(BlockProperties.LEVEL_0_8)));
        measured.put(BlockTypeKeys.BEEHIVE, of(state -> state.get(BlockProperties.HONEY_LEVEL)));
        measured.put(BlockTypeKeys.BEE_NEST, of(state -> state.get(BlockProperties.HONEY_LEVEL)));
        measured.put(BlockTypeKeys.RESPAWN_ANCHOR, of(state -> BY_CHARGES[state.get(BlockProperties.CHARGES)]));
        measured.put(BlockTypeKeys.END_PORTAL_FRAME, of(state -> state.get(BlockProperties.EYE) ? EYE : 0));
        for (final BlockType type : types) {
            final String name = type.key().key().value();
            if (name.endsWith("candle_cake")) {
                // a candle only stands on a whole cake
                measured.put(type.key(), of(_ -> PER_SLICE * CAKE_SLICES));
            } else if (name.endsWith("copper_golem_statue")) {
                measured.put(type.key(), of(state -> state.get(BlockProperties.COPPER_GOLEM_POSE).ordinal() + 1));
            }
        }
        return measured;
    }

    private static MeasuredBlock of(final ToIntFunction<BlockData> level) {
        return new MeasuredBlock(level);
    }

    @Override
    public boolean hasAnalogOutput(final BlockData state) {
        return true;
    }

    @Override
    public int analogOutput(final SignalGetter world, final BlockPosition position, final BlockData state, final BlockFace direction) {
        return level.applyAsInt(state);
    }
}
