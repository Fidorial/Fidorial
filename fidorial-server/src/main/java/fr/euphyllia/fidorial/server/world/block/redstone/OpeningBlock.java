package fr.euphyllia.fidorial.server.world.block.redstone;

import fr.euphyllia.fidorial.server.world.block.BlockEffects;
import fr.fidorial.entity.player.Player;
import fr.fidorial.math.BlockPosition;
import fr.fidorial.registry.TypedKey;
import fr.fidorial.registry.keys.GameEventKeys;
import fr.fidorial.sound.SoundEventDefinition;
import fr.fidorial.world.World;
import fr.fidorial.world.block.BlockData;
import fr.fidorial.world.block.BlockProperties;
import fr.fidorial.world.block.BlockType;
import fr.fidorial.world.redstone.RedstoneWorld;
import org.jspecify.annotations.Nullable;

import java.util.concurrent.ThreadLocalRandom;

/// What doors, trapdoors and fence gates share: they open as soon as they are powered, and shut once they no
/// longer are; most of them also open by hand.
abstract class OpeningBlock extends PoweredBlock {

    final BlockMaterial material;

    OpeningBlock(final TypedKey<BlockType> key, final BlockMaterial material) {
        super(key);
        this.material = material;
    }

    /// {@return what plays as the block opens or shuts}
    abstract TypedKey<SoundEventDefinition> sound(boolean open);

    /// {@return the block, open with a signal and shut without}
    static BlockData following(final BlockData state, final boolean powered) {
        return state.with(BlockProperties.POWERED, powered).with(BlockProperties.OPEN, powered);
    }

    @Override
    final void switched(final RedstoneWorld world, final BlockPosition position, final BlockData state, final boolean powered) {
        world.setBlock(position, following(state, powered), RedstoneWorld.Update.SHAPES);
        // opened by hand before the signal came, it only takes note of it
        if (powered != state.get(BlockProperties.OPEN)) {
            moved(world.world(), position, powered, null);
        }
    }

    /// Opens or shuts the block by hand, but an iron one. The other half of a door follows this one.
    @Override
    public final boolean use(final Player player, final BlockPosition position, final BlockData data) {
        if (!material.opensByHand()) {
            return false;
        }
        final boolean open = !data.get(BlockProperties.OPEN);
        if (redstone(player.world()).setBlock(position, turnedBy(player, data, open).with(BlockProperties.OPEN, open), RedstoneWorld.Update.SHAPES)) {
            moved(player.world(), position, open, player);
        }
        return true;
    }

    /// {@return the block, turned as a player opens or shuts it by hand}
    BlockData turnedBy(final Player player, final BlockData state, final boolean open) {
        return state;
    }

    /// Lets the players around hear the block open or shut.
    ///
    /// @param by the player who did it, whose client already played the sound, `null` for a signal
    private void moved(final World world, final BlockPosition position, final boolean open, final @Nullable Player by) {
        final float pitch = 0.9f + ThreadLocalRandom.current().nextFloat() * 0.1f;
        BlockEffects.sound(world, position, sound(open), 1.0f, pitch, by);
        BlockEffects.gameEvent(world, open ? GameEventKeys.BLOCK_OPEN : GameEventKeys.BLOCK_CLOSE, position);
    }
}
