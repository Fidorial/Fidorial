package fr.euphyllia.fidorial.server.world.block.redstone;

import fr.euphyllia.fidorial.server.world.block.BlockEffects;
import fr.fidorial.math.BlockPosition;
import fr.fidorial.registry.TypedKey;
import fr.fidorial.registry.keys.SoundEventKeys;
import fr.fidorial.world.BlockFace;
import fr.fidorial.world.block.BlockData;
import fr.fidorial.world.block.BlockProperties;
import fr.fidorial.world.block.BlockType;
import fr.fidorial.world.redstone.RedstoneWorld;
import fr.fidorial.world.redstone.SignalGetter;

/// A copper bulb, of any oxidation, waxed or not: each new signal lights it up or puts it out, at once. A
/// comparator reads whether it is lit.
///
/// Sources: [Redstone components](https://minecraft.wiki/w/Redstone_components),
/// [Redstone Comparator](https://minecraft.wiki/w/Redstone_Comparator).
public final class CopperBulbBlock extends PoweredBlock {

    CopperBulbBlock(final TypedKey<BlockType> key) {
        super(key);
    }

    @Override
    public void onPlace(final RedstoneWorld world, final BlockPosition position, final BlockData state, final BlockData previous) {
        // a bulb scraped, waxed or oxidized keeps its state: only one put down looks at its signal
        if (!(BuiltinRedstone.behaviour(previous) instanceof CopperBulbBlock)) {
            neighborChanged(world, position, state, key());
        }
    }

    @Override
    void switched(final RedstoneWorld world, final BlockPosition position, final BlockData state, final boolean powered) {
        BlockData switched = state.with(BlockProperties.POWERED, powered);
        if (powered) {
            final boolean lit = !state.get(BlockProperties.LIT);
            switched = switched.with(BlockProperties.LIT, lit);
            BlockEffects.sound(world.world(), position,
                    lit ? SoundEventKeys.BLOCK_COPPER_BULB_TURN_ON : SoundEventKeys.BLOCK_COPPER_BULB_TURN_OFF, 1.0f, 1.0f);
        }
        world.setBlock(position, switched, RedstoneWorld.Update.SHAPES);
    }

    @Override
    public boolean hasAnalogOutput(final BlockData state) {
        return true;
    }

    @Override
    public int analogOutput(final SignalGetter world, final BlockPosition position, final BlockData state, final BlockFace direction) {
        return state.get(BlockProperties.LIT) ? FULL_SIGNAL : 0;
    }
}
