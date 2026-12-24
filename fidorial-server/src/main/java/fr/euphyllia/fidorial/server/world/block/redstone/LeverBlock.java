package fr.euphyllia.fidorial.server.world.block.redstone;

import fr.euphyllia.fidorial.server.world.block.BlockEffects;
import fr.fidorial.entity.player.Player;
import fr.fidorial.math.BlockPosition;
import fr.fidorial.registry.keys.BlockTypeKeys;
import fr.fidorial.registry.keys.SoundEventKeys;
import fr.fidorial.world.block.BlockData;
import fr.fidorial.world.block.data.type.Switch;

/// The lever: a player using it turns it on, then off, at once.
///
/// Source: [Redstone components](https://minecraft.wiki/w/Redstone_components).
public final class LeverBlock extends HangingSwitchBlock {

    public static final LeverBlock INSTANCE = new LeverBlock();

    private LeverBlock() {
        super(BlockTypeKeys.LEVER);
    }

    @Override
    public boolean use(final Player player, final BlockPosition position, final BlockData data) {
        if (!(data instanceof final Switch lever)) {
            return false;
        }
        final boolean on = !lever.isPowered();
        if (turn(redstone(player.world()), position, lever, on)) {
            BlockEffects.sound(player.world(), position, SoundEventKeys.BLOCK_LEVER_CLICK, 0.4f, on ? 1.0f : 0.8f);
        }
        return true;
    }
}
