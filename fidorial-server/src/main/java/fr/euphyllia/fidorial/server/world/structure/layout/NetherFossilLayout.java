package fr.euphyllia.fidorial.server.world.structure.layout;

import fr.euphyllia.fidorial.server.world.chunk.BlockState;
import fr.euphyllia.fidorial.server.world.generation.random.LegacyRandom;
import fr.euphyllia.fidorial.server.world.structure.gen.TerrainClassifier;
import fr.euphyllia.fidorial.server.world.structure.processor.ProcessorList;
import fr.euphyllia.fidorial.server.world.structure.template.StructureTemplateImpl;
import fr.euphyllia.fidorial.server.world.structure.worldgen.HeightProvider;
import fr.euphyllia.fidorial.server.world.structure.worldgen.TerrainView;
import fr.fidorial.registry.keys.BlockTypeKeys;
import fr.fidorial.world.structure.StructureRotation;
import net.kyori.adventure.key.Key;
import org.jspecify.annotations.Nullable;

import java.util.List;

/**
 * {@code minecraft:nether_fossil}: a skeleton on the first floor found going down from a random height, above the
 * lava sea.
 *
 * @param height where the search for a floor begins
 */
public record NetherFossilLayout(HeightProvider height) implements StructureLayout {

    private static final int FOSSILS = 14;

    @Override
    public @Nullable Plan plan(final LayoutContext context, final int chunkX, final int chunkZ) {
        final LegacyRandom random = context.random();
        final TerrainView terrain = context.terrain();
        final int x = (chunkX << 4) + random.nextInt(16);
        final int z = (chunkZ << 4) + random.nextInt(16);
        final int seaLevel = terrain.seaLevel();
        int y = height.sample(random, terrain.minY(), terrain.generationHeight());
        if (!context.mayStandAt(x, z)) {
            return null;
        }
        final TerrainView.Column column = terrain.column(x, z);
        boolean found = false;
        while (y > seaLevel) {
            final BlockState state = column.get(y);
            y--;
            final BlockState below = column.get(y);
            if (state.isAir() && (below.name().equals(BlockTypeKeys.SOUL_SAND) || TerrainClassifier.isGround(below))) {
                found = true;
                break;
            }
        }
        if (!found || y <= seaLevel || !context.accepts(x, y, z)) {
            return null;
        }
        final StructureRotation rotation = Layouts.rotation(random);
        final StructureTemplateImpl template = Layouts.load(context,
                Key.key("nether_fossils/fossil_" + (random.nextInt(FOSSILS) + 1)));
        if (template == null) {
            return null;
        }
        return new Plan(x, y, z, List.of(new TemplatePiece(template, x, y, z, rotation, ProcessorList.EMPTY, false, null)));
    }
}
