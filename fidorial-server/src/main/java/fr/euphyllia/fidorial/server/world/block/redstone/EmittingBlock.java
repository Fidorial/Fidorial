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

import java.util.Map;
import java.util.function.ToIntFunction;

/// A block that emits what its state tells, and does nothing more with redstone: a lectern whose page was just
/// turned, a sculk sensor that felt a vibration, a jukebox.
///
/// The server has no pages to turn, no discs to play and no vibrations yet: until then, only a plugin that
/// changes the state makes a lectern or a sensor emit, and a jukebox stays silent. Dust points at them all the
/// same.
///
/// Source: [Redstone components](https://minecraft.wiki/w/Redstone_components).
///
/// @param level the signal of a state
record EmittingBlock(ToIntFunction<BlockData> level) implements RedstoneBehaviour {

    /// The blocks that emit by their state alone, each with its behaviour.
    static final Map<TypedKey<BlockType>, EmittingBlock> ALL = Map.of(
            BlockTypeKeys.LECTERN, new EmittingBlock(state -> state.get(BlockProperties.POWERED) ? RedstoneBlock.FULL_SIGNAL : 0),
            BlockTypeKeys.SCULK_SENSOR, new EmittingBlock(state -> state.get(BlockProperties.POWER)),
            BlockTypeKeys.CALIBRATED_SCULK_SENSOR, new EmittingBlock(state -> state.get(BlockProperties.POWER)),
            BlockTypeKeys.JUKEBOX, new EmittingBlock(_ -> 0));

    @Override
    public boolean isSignalSource(final BlockData state) {
        return true;
    }

    @Override
    public int signal(final SignalGetter world, final BlockPosition position, final BlockData state, final BlockFace direction) {
        return level.applyAsInt(state);
    }
}
