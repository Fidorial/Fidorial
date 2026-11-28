package fr.euphyllia.fidorial.server.world.structure.layout;

import fr.euphyllia.fidorial.server.world.generation.random.LegacyRandom;
import fr.euphyllia.fidorial.server.world.structure.math.Box;
import fr.euphyllia.fidorial.server.world.structure.math.Rotations;
import fr.euphyllia.fidorial.server.world.structure.template.StructureTemplateImpl;
import fr.fidorial.world.structure.StructureRotation;
import net.kyori.adventure.key.Key;
import org.jspecify.annotations.Nullable;

import java.util.List;

/**
 * Small helpers shared by the layouts.
 */
final class Layouts {

    private Layouts() {
    }

    static Key template(final String path) {
        return Key.key(path);
    }

    static StructureRotation rotation(final LegacyRandom random) {
        return StructureRotation.values()[random.nextInt(4)];
    }

    static <T> T pick(final LegacyRandom random, final List<T> values) {
        return values.get(random.nextInt(values.size()));
    }

    /**
     * {@return the corner to place a turned template at so that the lowest corner of its box is at {@code minX, minZ}}
     */
    static int[] originForMin(final StructureTemplateImpl template, final StructureRotation rotation,
                              final int minX, final int minZ) {
        final Box atZero = Rotations.box(0, 0, 0, template.sizeX(), template.sizeY(), template.sizeZ(), rotation);
        return new int[]{minX - atZero.minX(), minZ - atZero.minZ()};
    }

    /**
     * {@return the corner to place a turned template at so that its column {@code pivotX, pivotZ} lands on
     * {@code axisX, axisZ}}: pieces sharing an axis turn together
     */
    static int[] originAroundAxis(final StructureRotation rotation, final int axisX, final int axisZ,
                                  final int pivotX, final int pivotZ) {
        return new int[]{axisX - Rotations.x(rotation, pivotX, pivotZ), axisZ - Rotations.z(rotation, pivotX, pivotZ)};
    }

    /**
     * {@return the template, or {@code null} if one of the data packs is missing it}
     */
    static @Nullable StructureTemplateImpl load(final LayoutContext context, final Key key) {
        return context.template(key);
    }
}
