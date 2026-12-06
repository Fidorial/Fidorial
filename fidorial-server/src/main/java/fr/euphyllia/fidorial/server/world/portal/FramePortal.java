package fr.euphyllia.fidorial.server.world.portal;

import fr.fidorial.math.BlockPosition;
import fr.fidorial.world.World;
import fr.fidorial.world.block.data.Orientable;
import fr.fidorial.world.portal.PortalFrame;
import fr.fidorial.world.portal.PortalType;

import java.util.ArrayList;
import java.util.List;

/**
 * A frame of the {@link FrameShape}: an upright rectangle, its inside {@code width} blocks along its
 * axis and {@code height} blocks high from {@code minCorner}.
 *
 * @param type             the type of the portal
 * @param world            the world of the frame
 * @param shape            the shape it was found by
 * @param axis             the horizontal axis it spreads along
 * @param minCorner        the lowest block of its inside, at its western or northern end
 * @param width            how wide its inside is, {@code 0} when the blocks make no frame
 * @param height           how high its inside is, {@code 0} when the blocks make no frame
 * @param portalBlockCount how many portal blocks its inside held
 */
record FramePortal(PortalType type, World world, FrameShape shape, Orientable.Axis axis, BlockPosition minCorner,
                   int width,
                   int height, int portalBlockCount) implements PortalFrame {

    /**
     * {@return {@code true} if the blocks make a frame}: an inside of a size the shape allows, edged
     * on its four sides
     */
    boolean isValid() {
        return width >= shape.minWidth() && width <= shape.maxWidth() && height >= shape.minHeight() && height <= shape.maxHeight();
    }

    @Override
    public boolean isOpen() {
        return isValid() && portalBlockCount == width * height;
    }

    @Override
    public boolean isComplete() {
        return isValid();
    }

    @Override
    public List<BlockPosition> interior() {
        final int stepX = axis == Orientable.Axis.X ? 1 : 0;
        final int stepZ = axis == Orientable.Axis.Z ? 1 : 0;
        final List<BlockPosition> blocks = new ArrayList<>(Math.max(0, width * height));
        for (int y = 0; y < height; y++) {
            for (int along = 0; along < width; along++) {
                blocks.add(minCorner.offset(along * stepX, y, along * stepZ));
            }
        }
        return List.copyOf(blocks);
    }

    @Override
    public List<BlockPosition> frame() {
        if (!isValid()) {
            return List.of();
        }
        final int stepX = axis == Orientable.Axis.X ? 1 : 0;
        final int stepZ = axis == Orientable.Axis.Z ? 1 : 0;
        final List<BlockPosition> blocks = new ArrayList<>(2 * (width + height));
        for (int along = 0; along < width; along++) {
            blocks.add(minCorner.offset(along * stepX, -1, along * stepZ));
            blocks.add(minCorner.offset(along * stepX, height, along * stepZ));
        }
        for (int y = 0; y < height; y++) {
            blocks.add(minCorner.offset(-stepX, y, -stepZ));
            blocks.add(minCorner.offset(width * stepX, y, width * stepZ));
        }
        return List.copyOf(blocks);
    }

    /**
     * {@return the rectangle its inside fills}
     */
    PortalRectangle rectangle() {
        return new PortalRectangle(minCorner, axis, width, height);
    }
}
