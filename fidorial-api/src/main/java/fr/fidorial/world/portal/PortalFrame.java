package fr.fidorial.world.portal;

import fr.fidorial.math.BlockPosition;
import fr.fidorial.math.Position;
import fr.fidorial.world.World;

import java.util.List;

/**
 * The frame of a portal: the blocks making it, and those its portal fills once it opens.
 *
 * <p>A frame is what the blocks were when it was found: it does not follow the world afterwards.</p>
 *
 * @see PortalType#findFrame
 * @since 0.1.0
 */
public interface PortalFrame {

    /**
     * {@return the type of the portal}
     *
     * @since 0.1.0
     */
    PortalType type();

    /**
     * {@return the world of the frame}
     *
     * @since 0.1.0
     */
    World world();

    /**
     * {@return where the blocks making the frame are}
     *
     * <p>The list cannot be modified.</p>
     *
     * @since 0.1.0
     */
    List<BlockPosition> frame();

    /**
     * {@return where the blocks the portal fills are}
     *
     * <p>The list cannot be modified.</p>
     *
     * @since 0.1.0
     */
    List<BlockPosition> interior();

    /**
     * {@return {@code true} if every block the portal fills was one of its portal blocks}
     *
     * @since 0.1.0
     */
    boolean isOpen();

    /**
     * {@return {@code true} if the frame may open}: everything its type asks of the blocks making it
     * is in place
     *
     * @since 0.1.0
     */
    boolean isComplete();

    /**
     * {@return {@code true} if a block is one the portal fills}
     *
     * @param position the block, in the {@linkplain #world() world of the frame}
     * @since 0.1.0
     */
    default boolean contains(final Position position) {
        final BlockPosition block = Position.block(position.blockX(), position.blockY(), position.blockZ());
        return interior().contains(block);
    }
}
