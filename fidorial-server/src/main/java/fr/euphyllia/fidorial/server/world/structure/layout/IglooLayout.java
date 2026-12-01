package fr.euphyllia.fidorial.server.world.structure.layout;

import fr.euphyllia.fidorial.server.registry.keys.LootTableKeys;
import fr.euphyllia.fidorial.server.world.chunk.BlockState;
import fr.euphyllia.fidorial.server.world.generation.random.LegacyRandom;
import fr.euphyllia.fidorial.server.world.structure.StructureBlocks;
import fr.euphyllia.fidorial.server.world.structure.place.StructurePiece;
import fr.euphyllia.fidorial.server.world.structure.processor.ProcessorList;
import fr.euphyllia.fidorial.server.world.structure.template.StructureTemplateImpl;
import fr.fidorial.registry.keys.BlockTypeKeys;
import fr.fidorial.world.structure.StructureRotation;
import net.kyori.adventure.key.Key;
import org.jspecify.annotations.Nullable;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/**
 * {@code minecraft:igloo}: the igloo on the surface and, one time in two, a ladder shaft down to a basement.
 *
 * <p>The three templates share one vertical axis, the column of the trapdoor of the igloo, of the ladder of the shaft
 * and of the ladder of the basement, so they turn together around it.</p>
 */
public final class IglooLayout implements StructureLayout {

    private static final Key IGLOO = Key.key("igloo/top");
    private static final Key SHAFT = Key.key("igloo/middle");
    private static final Key BASEMENT = Key.key("igloo/bottom");
    private static final int[] IGLOO_AXIS = {3, 5};
    private static final int[] SHAFT_AXIS = {1, 1};
    private static final int[] BASEMENT_AXIS = {3, 7};
    private static final int SHAFT_HEIGHT = 3;
    private static final TemplatePiece.MarkerHandler MARKERS =
            Markers.lootBelow(Map.of("chest", LootTableKeys.CHESTS_IGLOO_CHEST));

    @Override
    public @Nullable Plan plan(final LayoutContext context, final int chunkX, final int chunkZ) {
        final StructureTemplateImpl igloo = Layouts.load(context, IGLOO);
        if (igloo == null) {
            return null;
        }
        final LegacyRandom random = context.random();
        final StructureRotation rotation = Layouts.rotation(random);
        final int axisX = (chunkX << 4) + IGLOO_AXIS[0];
        final int axisZ = (chunkZ << 4) + IGLOO_AXIS[1];
        if (!context.mayStandAt(axisX, axisZ)) {
            return null;
        }
        final int floorY = context.terrain().worldSurface(axisX, axisZ) - 1;
        if (!context.accepts(axisX, floorY, axisZ)) {
            return null;
        }

        final List<StructurePiece> pieces = new ArrayList<>();
        final boolean basement = random.nextDouble() < 0.5;
        if (basement) {
            final StructureTemplateImpl shaft = Layouts.load(context, SHAFT);
            final StructureTemplateImpl lab = Layouts.load(context, BASEMENT);
            if (shaft != null && lab != null) {
                final int segments = random.nextInt(8) + 3;
                final int[] shaftOrigin = Layouts.originAroundAxis(rotation, axisX, axisZ, SHAFT_AXIS[0], SHAFT_AXIS[1]);
                for (int i = 0; i < segments; i++) {
                    pieces.add(new TemplatePiece(shaft, shaftOrigin[0], floorY - SHAFT_HEIGHT * (i + 1), shaftOrigin[1],
                            rotation, ProcessorList.EMPTY, true, null));
                }
                final int[] labOrigin = Layouts.originAroundAxis(rotation, axisX, axisZ, BASEMENT_AXIS[0], BASEMENT_AXIS[1]);
                final int labTop = floorY - SHAFT_HEIGHT * segments - 1;
                pieces.add(new TemplatePiece(lab, labOrigin[0], labTop - (lab.sizeY() - 1), labOrigin[1],
                        rotation, ProcessorList.EMPTY, true, MARKERS));
            }
        }

        final int[] origin = Layouts.originAroundAxis(rotation, axisX, axisZ, IGLOO_AXIS[0], IGLOO_AXIS[1]);
        TemplatePiece top = new TemplatePiece(igloo, origin[0], floorY, origin[1], rotation, ProcessorList.EMPTY, true, null);
        if (pieces.isEmpty()) {
            final BlockState snow = StructureBlocks.resolve(context.validator(), BlockTypeKeys.SNOW_BLOCK, Map.of());
            if (snow != null) {
                top = top.withDecorator(top.box(), (target, terrain) -> {
                    // without a basement, the trapdoor of the floor would open on the ground
                    if (target.contains(axisX, floorY - 1, axisZ)) {
                        final BlockState below = target.get(axisX, floorY - 1, axisZ);
                        if (!below.isAir() && !below.name().equals(BlockTypeKeys.LADDER)) {
                            target.set(axisX, floorY, axisZ, snow, null);
                        }
                    }
                });
            }
        }
        pieces.add(top);
        return new Plan(axisX, floorY, axisZ, pieces);
    }
}
