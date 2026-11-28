package fr.euphyllia.fidorial.server.world.structure.layout;

import fr.euphyllia.fidorial.server.world.generation.random.LegacyRandom;
import fr.euphyllia.fidorial.server.world.structure.math.Box;
import fr.euphyllia.fidorial.server.world.structure.processor.ProcessorList;
import fr.euphyllia.fidorial.server.world.structure.template.StructureTemplateImpl;
import fr.euphyllia.fidorial.server.world.structure.worldgen.TerrainView;
import fr.fidorial.world.structure.StructureRotation;
import org.jspecify.annotations.Nullable;

import java.util.List;
import java.util.Map;

/**
 * {@code minecraft:shipwreck}: one wreck, resting on the sea floor or, for {@code is_beached}, half sunk in a beach.
 *
 * @param beached whether the wreck lies on a beach, where only the wrecks of {@code ON_BEACHES} are found
 */
public record ShipwreckLayout(boolean beached) implements StructureLayout {

    private static final List<String> ON_BEACHES = List.of(
            "with_mast", "sideways_full", "sideways_fronthalf", "sideways_backhalf",
            "rightsideup_full", "rightsideup_fronthalf", "rightsideup_backhalf",
            "with_mast_degraded", "rightsideup_full_degraded", "rightsideup_fronthalf_degraded",
            "rightsideup_backhalf_degraded");
    private static final List<String> OFFSHORE_ONLY = List.of(
            "upsidedown_full", "upsidedown_fronthalf", "upsidedown_backhalf",
            "sideways_full_degraded", "sideways_fronthalf_degraded", "sideways_backhalf_degraded",
            "upsidedown_full_degraded", "upsidedown_fronthalf_degraded", "upsidedown_backhalf_degraded");
    private static final TemplatePiece.MarkerHandler MARKERS = Markers.lootBelow(Map.of(
            "map_chest", Markers.loot("chests/shipwreck_map"),
            "supply_chest", Markers.loot("chests/shipwreck_supply"),
            "treasure_chest", Markers.loot("chests/shipwreck_treasure")));

    @Override
    public @Nullable Plan plan(final LayoutContext context, final int chunkX, final int chunkZ) {
        final LegacyRandom random = context.random();
        final StructureRotation rotation = Layouts.rotation(random);
        final int index = random.nextInt(beached ? ON_BEACHES.size() : ON_BEACHES.size() + OFFSHORE_ONLY.size());
        final String name = index < ON_BEACHES.size() ? ON_BEACHES.get(index) : OFFSHORE_ONLY.get(index - ON_BEACHES.size());
        final StructureTemplateImpl template = Layouts.load(context, Layouts.template("shipwreck/" + name));
        if (template == null) {
            return null;
        }
        final int[] origin = Layouts.originForMin(template, rotation, chunkX << 4, chunkZ << 4);
        final Box footprint = TemplatePiece.templateBox(template, origin[0], 0, origin[1], rotation);
        if (!context.mayStandAt(footprint.centerX(), footprint.centerZ())) {
            return null;
        }

        final TerrainView terrain = context.terrain();
        long sum = 0;
        int lowest = Integer.MAX_VALUE;
        for (int x = footprint.minX(); x <= footprint.maxX(); x++) {
            for (int z = footprint.minZ(); z <= footprint.maxZ(); z++) {
                final int height = beached ? terrain.worldSurface(x, z) : terrain.oceanFloor(x, z);
                sum += height;
                lowest = Math.min(lowest, height);
            }
        }
        final int area = (footprint.maxX() - footprint.minX() + 1) * (footprint.maxZ() - footprint.minZ() + 1);
        final int y = beached
                ? lowest - template.sizeY() / 2 - random.nextInt(3)
                : (int) (sum / area);
        final int centerX = footprint.centerX();
        final int centerZ = footprint.centerZ();
        if (!context.accepts(centerX, y, centerZ)) {
            return null;
        }
        final TemplatePiece piece = new TemplatePiece(template, origin[0], y, origin[1], rotation,
                ProcessorList.EMPTY, false, MARKERS);
        return new Plan(centerX, y, centerZ, List.of(piece));
    }
}
