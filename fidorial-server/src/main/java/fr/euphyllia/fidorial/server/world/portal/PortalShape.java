package fr.euphyllia.fidorial.server.world.portal;

import fr.euphyllia.fidorial.server.world.ServerWorld;
import fr.euphyllia.fidorial.server.world.chunk.BlockState;
import fr.fidorial.math.BlockPosition;
import fr.fidorial.world.BlockFace;
import fr.fidorial.world.block.BlockData;
import fr.fidorial.world.portal.PortalFrame;
import org.jspecify.annotations.Nullable;

import java.util.List;

/**
 * How the frames of a type put together with the builder are built. Every method only looks at
 * loaded blocks, from any thread.
 */
sealed interface PortalShape permits FrameShape, PatternShape {

    /**
     * {@return a frame holding a block, open or not}, {@code null} when the blocks make none
     *
     * @param type     the type the frame belongs to
     * @param position a block of the frame or of its inside
     */
    @Nullable PortalFrame find(BuiltPortalType type, ServerWorld world, BlockPosition position);

    /**
     * {@return a frame that may open holding a block of its inside}: complete, and not open yet;
     * {@code null} when there is none
     */
    @Nullable PortalFrame findOpenable(BuiltPortalType type, ServerWorld world, BlockPosition position);

    /**
     * {@return the frame as the blocks make it now, where a frame of this shape was found}, {@code null}
     * when the blocks no longer make it
     */
    @Nullable PortalFrame again(BuiltPortalType type, ServerWorld world, PortalFrame frame);

    /**
     * {@return {@code true} if a block inside an opening frame gives way to the portal without
     * breaking}: nothing drops, and the blocks around are not told
     */
    boolean replacesQuietly(BlockState inside);

    /**
     * {@return the sides through which the portal blocks of one portal join}, from one of them
     */
    List<BlockFace> joinSides(BlockState portal);

    /**
     * {@return the portal block put at a block of an opening frame}
     */
    BlockData portalBlock(PortalFrame frame, BlockPosition position);

    /**
     * {@return {@code true} if a block may be part of a frame}
     */
    boolean isFrameBlock(BlockState state);

    /**
     * {@return {@code true} if a portal block must close since a block of its frame, or on one of its
     * sides, changed}: its frame no longer stands
     *
     * @param portal  where the portal block is
     * @param state   the portal block
     * @param side    the side of it the changed block is on, {@code null} when it is not next to it
     * @param changed where the changed block is
     */
    boolean closes(BuiltPortalType type, ServerWorld world, BlockPosition portal, BlockState state, @Nullable BlockFace side,
                   BlockPosition changed);

    /**
     * {@return the portal blocks a frame block that changed may hold up without being next to them}:
     * those to look at again, beside the ones on its sides
     *
     * @param frame where the frame block is
     */
    List<BlockPosition> portalsHeldBy(BuiltPortalType type, ServerWorld world, BlockPosition frame);

    /**
     * {@return how far, along any direction, the portal blocks of one frame may spread from one of
     * them}
     */
    int reach();
}
