package fr.euphyllia.fidorial.server.world.structure.layout;

import fr.euphyllia.fidorial.server.world.chunk.BlockState;
import fr.euphyllia.fidorial.server.world.generation.random.LegacyRandom;
import fr.euphyllia.fidorial.server.world.structure.BlockValidator;
import fr.euphyllia.fidorial.server.world.structure.StructureBlocks;
import fr.euphyllia.fidorial.server.world.structure.math.Box;
import fr.euphyllia.fidorial.server.world.structure.processor.ProcessorList;
import fr.euphyllia.fidorial.server.world.structure.template.StructureTemplateImpl;
import fr.euphyllia.fidorial.server.world.structure.template.TemplateBuilder;
import fr.euphyllia.fidorial.server.world.structure.worldgen.TerrainView;
import fr.fidorial.registry.keys.BlockTypeKeys;
import fr.fidorial.world.structure.StructureRotation;
import net.kyori.adventure.key.Key;
import org.jspecify.annotations.Nullable;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/**
 * {@code minecraft:swamp_hut}: a spruce hut on four oak legs, standing at the average height of the ground or of the
 * water under it, the legs reaching down to the ground.
 *
 * <p>The hut is drawn with its porch to the south: x across it, z from the back wall to the porch.</p>
 */
public final class SwampHutLayout implements StructureLayout {

    private static final Key KEY = Key.key("fidorial", "swamp_hut");
    private static final int WIDTH = 7;
    private static final int DEPTH = 9;
    /**
     * The legs, which are also the corner posts of the walls.
     */
    private static final int[][] LEGS = {{1, 1}, {5, 1}, {1, 6}, {5, 6}};

    @Override
    public @Nullable Plan plan(final LayoutContext context, final int chunkX, final int chunkZ) {
        final LegacyRandom random = context.random();
        final StructureRotation rotation = Layouts.rotation(random);
        final int x = chunkX << 4;
        final int z = chunkZ << 4;
        if (!context.mayStandAt(x + Buildings.MIDDLE, z + Buildings.MIDDLE)) {
            return null;
        }
        final TerrainView terrain = context.terrain();
        // unlike the other buildings, the hut may stand over water: its legs reach down to the ground
        if (!Buildings.inBiome(context, chunkX, chunkZ)) {
            return null;
        }
        final Box footprint = Buildings.footprint(chunkX, chunkZ, WIDTH, DEPTH, rotation);
        final int floorY = Buildings.averageSurface(terrain, footprint);
        final BlockState log = StructureBlocks.resolve(context.validator(), BlockTypeKeys.OAK_LOG, Map.of());
        if (log == null) {
            return null;
        }

        final TemplateBuilder hut = draw(context.validator());
        final StructureTemplateImpl template = hut.build();
        final int[] origin = Layouts.originForMin(template, rotation, footprint.minX(), footprint.minZ());
        final int originY = floorY + hut.minY();
        final List<int[]> legs = new ArrayList<>(LEGS.length);
        for (final int[] leg : LEGS) {
            legs.add(new int[]{leg[0], -1, leg[1]});
        }
        final TemplatePiece piece = new TemplatePiece(template, origin[0], originY, origin[1], rotation,
                ProcessorList.EMPTY, true, null);
        return new Plan(x, floorY, z, List.of(piece.withDecorator(piece.box(),
                Buildings.columnsDown(hut, rotation, origin[0], originY, origin[1], legs, log))));
    }

    /**
     * {@return the hut, its legs standing at y 0}
     */
    static TemplateBuilder draw(final BlockValidator validator) {
        final TemplateBuilder hut = new TemplateBuilder(KEY, validator, 0, 0, 0, WIDTH - 1, 4, DEPTH - 1);
        // the floor, with the porch and its step, then the walls and the roof
        hut.fill(1, 1, 1, 5, 1, 7, BlockTypeKeys.SPRUCE_PLANKS);
        hut.fill(2, 1, 8, 4, 1, 8, BlockTypeKeys.SPRUCE_PLANKS);
        hut.walls(1, 2, 1, 5, 3, 6, BlockTypeKeys.SPRUCE_PLANKS);
        hut.fill(1, 4, 1, 5, 4, 6, BlockTypeKeys.SPRUCE_PLANKS);
        for (final int[] leg : LEGS) {
            hut.fill(leg[0], 0, leg[1], leg[0], 3, leg[1], BlockTypeKeys.OAK_LOG);
        }

        // the door, the windows and what is inside
        hut.fill(4, 2, 6, 4, 3, 6, BlockTypeKeys.AIR);
        hut.set(1, 3, 4, BlockTypeKeys.AIR);
        hut.set(5, 3, 3, BlockTypeKeys.AIR);
        hut.set(5, 3, 4, BlockTypeKeys.AIR);
        hut.set(3, 3, 1, BlockTypeKeys.OAK_FENCE, Map.of("east", "true", "west", "true"));
        hut.set(2, 3, 6, BlockTypeKeys.OAK_FENCE, Map.of("east", "true", "west", "true"));
        hut.set(1, 3, 3, BlockTypeKeys.POTTED_RED_MUSHROOM);
        hut.set(3, 2, 2, BlockTypeKeys.CRAFTING_TABLE);
        hut.set(4, 2, 2, BlockTypeKeys.CAULDRON);
        hut.set(1, 2, 7, BlockTypeKeys.OAK_FENCE, Map.of("north", "true"));
        hut.set(5, 2, 7, BlockTypeKeys.OAK_FENCE, Map.of("north", "true"));

        // the eaves, sloping down from the roof on every side
        hut.fill(1, 4, 0, 5, 4, 0, BlockTypeKeys.SPRUCE_STAIRS, Map.of("facing", "south"));
        hut.fill(1, 4, 7, 5, 4, 7, BlockTypeKeys.SPRUCE_STAIRS, Map.of("facing", "north"));
        hut.fill(0, 4, 1, 0, 4, 6, BlockTypeKeys.SPRUCE_STAIRS, Map.of("facing", "east"));
        hut.fill(6, 4, 1, 6, 4, 6, BlockTypeKeys.SPRUCE_STAIRS, Map.of("facing", "west"));
        hut.set(0, 4, 0, BlockTypeKeys.SPRUCE_STAIRS, Map.of("facing", "south", "shape", "outer_left"));
        hut.set(6, 4, 0, BlockTypeKeys.SPRUCE_STAIRS, Map.of("facing", "south", "shape", "outer_right"));
        hut.set(0, 4, 7, BlockTypeKeys.SPRUCE_STAIRS, Map.of("facing", "north", "shape", "outer_right"));
        hut.set(6, 4, 7, BlockTypeKeys.SPRUCE_STAIRS, Map.of("facing", "north", "shape", "outer_left"));
        return hut;
    }
}
