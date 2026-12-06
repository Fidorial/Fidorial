package fr.euphyllia.fidorial.server.world.portal;

import fr.fidorial.math.BlockPosition;
import fr.fidorial.world.World;
import fr.fidorial.world.portal.PortalFrame;
import fr.fidorial.world.portal.PortalType;

import java.util.List;

/**
 * A frame of the {@link PatternShape}: the pattern laid in a world.
 *
 * @param type       the type of the portal
 * @param world      the world of the frame
 * @param frame      the blocks the frame is made of, row by row of the pattern
 * @param interior   the blocks the portal fills, row by row of the pattern
 * @param isOpen     whether every block the portal fills was one of its portal blocks
 * @param isComplete whether every block of the frame had what the pattern asks for it to open
 * @param turn       how many quarters the pattern was turned clockwise
 */
record PatternPortal(PortalType type, World world, List<BlockPosition> frame, List<BlockPosition> interior,
                     boolean isOpen,
                     boolean isComplete, int turn) implements PortalFrame {
}
