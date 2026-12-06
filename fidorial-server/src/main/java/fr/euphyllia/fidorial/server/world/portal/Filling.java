package fr.euphyllia.fidorial.server.world.portal;

import fr.euphyllia.fidorial.server.codecs.BlockStateCodecs;
import fr.euphyllia.fidorial.server.world.chunk.BlockState;
import fr.fidorial.registry.TypedKey;
import fr.fidorial.registry.data.Item;
import fr.fidorial.world.block.BlockData;
import org.jspecify.annotations.Nullable;

import java.util.Map;
import java.util.function.Predicate;

/**
 * What completes the blocks of a frame one at a time: {@link fr.fidorial.world.portal.PortalType.Builder#filling}.
 *
 * <p>An item of {@code items} used on one of the {@code blocks} that does not have the
 * {@code properties} yet gives them to it, and is used up unless the player is in creative mode;
 * the entities standing where the block grows are lifted onto it. The frame around opens once it is
 * complete.</p>
 *
 * @param items      the items completing a block
 * @param blocks     the blocks they complete
 * @param properties what a completed block has
 * @param effect     the effect of a block completed, {@code null} for none
 */
record Filling(Predicate<TypedKey<Item>> items, Predicate<BlockState> blocks, Map<String, String> properties,
               @Nullable LevelEffect effect) {

    Filling {
        properties = Map.copyOf(properties);
    }

    /**
     * {@return {@code true} if a block has every property a completed block has}
     */
    boolean isFilled(final BlockData block) {
        return BlockStateCodecs.holds(block, properties);
    }

    /**
     * {@return a block once completed}
     */
    BlockData filled(final BlockData block) {
        return BlockStateCodecs.withNames(block, properties);
    }
}
