package fr.euphyllia.fidorial.server.world.structure.layout;

import fr.euphyllia.fidorial.server.world.chunk.BlockState;
import fr.euphyllia.fidorial.server.world.structure.math.Box;
import fr.euphyllia.fidorial.server.world.structure.math.Rotations;
import fr.euphyllia.fidorial.server.world.structure.place.BlockTarget;
import fr.euphyllia.fidorial.server.world.structure.template.TemplateBuilder;
import fr.euphyllia.fidorial.server.world.structure.worldgen.TerrainView;
import fr.fidorial.world.structure.StructureRotation;

import java.util.ArrayList;
import java.util.List;

/**
 * Helpers for the buildings drawn in code by a {@link TemplateBuilder}: the desert pyramid, the jungle temple and the
 * swamp hut. Each takes the corner of its start chunk, turned at random.
 */
final class Buildings {

    /**
     * The column of a chunk its biome is read at: its middle.
     */
    static final int MIDDLE = 8;

    private Buildings() {
    }

    /**
     * {@return the columns a building of {@code width} by {@code depth} takes from the corner of a chunk once turned}
     */
    static Box footprint(final int chunkX, final int chunkZ, final int width, final int depth,
                         final StructureRotation rotation) {
        final boolean sideways = (rotation.quarterTurns() & 1) == 1;
        final int minX = chunkX << 4;
        final int minZ = chunkZ << 4;
        return new Box(minX, 0, minZ, minX + (sideways ? depth : width) - 1, 0, minZ + (sideways ? width : depth) - 1);
    }

    /**
     * {@return whether the highest block at each corner of the area of a building is at the sea level or above}: the
     * area is taken unturned from the corner of the chunk, to one block past the building
     */
    static boolean aboveSeaLevel(final TerrainView terrain, final int chunkX, final int chunkZ, final int width,
                                 final int depth) {
        final int minX = chunkX << 4;
        final int minZ = chunkZ << 4;
        for (final int x : new int[]{minX, minX + width}) {
            for (final int z : new int[]{minZ, minZ + depth}) {
                if (terrain.worldSurface(x, z) - 1 < terrain.seaLevel()) {
                    return false;
                }
            }
        }
        return true;
    }

    /**
     * {@return whether the biome on the ground at the middle of a chunk is one of the structure}
     */
    static boolean inBiome(final LayoutContext context, final int chunkX, final int chunkZ) {
        final int x = (chunkX << 4) + MIDDLE;
        final int z = (chunkZ << 4) + MIDDLE;
        return context.accepts(x, context.terrain().worldSurface(x, z) - 1, z);
    }

    /**
     * {@return the average height of the first block above the ground, or the water, over a footprint}
     */
    static int averageSurface(final TerrainView terrain, final Box footprint) {
        long total = 0;
        for (int x = footprint.minX(); x <= footprint.maxX(); x++) {
            for (int z = footprint.minZ(); z <= footprint.maxZ(); z++) {
                total += terrain.worldSurface(x, z);
            }
        }
        final int width = footprint.maxX() - footprint.minX() + 1;
        final int depth = footprint.maxZ() - footprint.minZ() + 1;
        return (int) (total / ((long) width * depth));
    }

    /**
     * {@return the lowest height of the first block above the ground, or the water, over a footprint}
     */
    static int lowestSurface(final TerrainView terrain, final Box footprint) {
        int lowest = Integer.MAX_VALUE;
        for (int x = footprint.minX(); x <= footprint.maxX(); x++) {
            for (int z = footprint.minZ(); z <= footprint.maxZ(); z++) {
                lowest = Math.min(lowest, terrain.worldSurface(x, z));
            }
        }
        return lowest;
    }

    /**
     * {@return a decorator extending blocks down from cells of a building to the ground, as legs or foundations}
     *
     * @param building the building, to turn the cells as it is
     * @param originX  where the corner of the template went
     * @param originY  where the corner of the template went
     * @param originZ  where the corner of the template went
     * @param columns  the cells of the building to extend from, {@code x, y, z}, the first one filled included
     * @param block    what to fill with
     */
    static TemplatePiece.Decorator columnsDown(final TemplateBuilder building, final StructureRotation rotation,
                                               final int originX, final int originY, final int originZ,
                                               final List<int[]> columns, final BlockState block) {
        final List<int[]> world = new ArrayList<>(columns.size());
        for (final int[] cell : columns) {
            // the template turns around its own corner, the lowest cell of the building
            final int x = cell[0] - building.minX();
            final int z = cell[2] - building.minZ();
            world.add(new int[]{originX + Rotations.x(rotation, x, z), originY + cell[1] - building.minY(),
                    originZ + Rotations.z(rotation, x, z)});
        }
        return (target, terrain) -> {
            for (final int[] column : world) {
                fillDown(target, column[0], column[1], column[2], block);
            }
        };
    }

    private static void fillDown(final BlockTarget target, final int x, final int top, final int z,
                                 final BlockState block) {
        for (int y = top; target.contains(x, y, z) && !target.isGround(target.get(x, y, z)); y--) {
            target.set(x, y, z, block, null);
        }
    }
}
