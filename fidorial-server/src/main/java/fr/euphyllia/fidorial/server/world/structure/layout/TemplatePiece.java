package fr.euphyllia.fidorial.server.world.structure.layout;

import fr.euphyllia.fidorial.server.world.generation.random.LegacyRandom;
import fr.euphyllia.fidorial.server.world.structure.math.Box;
import fr.euphyllia.fidorial.server.world.structure.math.Rotations;
import fr.euphyllia.fidorial.server.world.structure.place.BlockTarget;
import fr.euphyllia.fidorial.server.world.structure.place.StructurePiece;
import fr.euphyllia.fidorial.server.world.structure.processor.ProcessorList;
import fr.euphyllia.fidorial.server.world.structure.template.DataMarker;
import fr.euphyllia.fidorial.server.world.structure.template.StructureTemplateImpl;
import fr.euphyllia.fidorial.server.world.structure.worldgen.TerrainView;
import fr.fidorial.world.structure.StructureRotation;
import org.jspecify.annotations.Nullable;

/**
 * One template placed by a structure type.
 *
 * @param template   the template
 * @param x          where its corner goes, it turns around that corner
 * @param y          where its corner goes
 * @param z          where its corner goes
 * @param rotation   how it is turned
 * @param processors applied to its blocks, after the structure blocks (and the air unless {@code placeAir}) are left out
 * @param placeAir   whether the air of the template replaces the terrain
 * @param box        every block the piece may write, the template and what {@code decorator} adds around it
 * @param markers    what to do with the data markers of the template, {@code null} to leave them out
 * @param decorator  run after the template is placed, {@code null} for none
 */
public record TemplatePiece(
        StructureTemplateImpl template,
        int x,
        int y,
        int z,
        StructureRotation rotation,
        ProcessorList processors,
        boolean placeAir,
        Box box,
        @Nullable MarkerHandler markers,
        @Nullable Decorator decorator
) implements StructurePiece {

    public TemplatePiece(final StructureTemplateImpl template, final int x, final int y, final int z,
                         final StructureRotation rotation, final ProcessorList processors, final boolean placeAir,
                         final @Nullable MarkerHandler markers) {
        this(template, x, y, z, rotation, processors, placeAir, templateBox(template, x, y, z, rotation), markers, null);
    }

    public static Box templateBox(final StructureTemplateImpl template, final int x, final int y, final int z,
                                  final StructureRotation rotation) {
        return Rotations.box(x, y, z, template.sizeX(), template.sizeY(), template.sizeZ(), rotation);
    }

    /**
     * {@return the blocks of the template alone}
     */
    public Box templateBox() {
        return templateBox(template, x, y, z, rotation);
    }

    public TemplatePiece withBox(final Box newBox) {
        return new TemplatePiece(template, x, y, z, rotation, processors, placeAir, newBox, markers, decorator);
    }

    public TemplatePiece withDecorator(final Box newBox, final Decorator newDecorator) {
        return new TemplatePiece(template, x, y, z, rotation, processors, placeAir, newBox, markers, newDecorator);
    }

    /**
     * Handles a data marker once the template is in place.
     */
    @FunctionalInterface
    public interface MarkerHandler {

        /**
         * @param marker the marker, as in the template
         * @param x      where it ended up
         * @param y      where it ended up
         * @param z      where it ended up
         * @param target the chunk being written, writes outside of it are dropped
         * @param random seeded from the world seed and the position of the marker
         */
        void handle(DataMarker marker, int x, int y, int z, BlockTarget target, LegacyRandom random);
    }

    /**
     * Adds blocks around a placed template, once per chunk the piece reaches. Its choices must only depend on the
     * position they are about, so that the chunks agree where they meet.
     */
    @FunctionalInterface
    public interface Decorator {

        void decorate(BlockTarget target, TerrainView terrain);
    }
}
