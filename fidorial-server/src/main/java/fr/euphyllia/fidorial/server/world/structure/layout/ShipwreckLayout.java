package fr.euphyllia.fidorial.server.world.structure.layout;

import fr.euphyllia.fidorial.server.registry.keys.LootTableKeys;
import fr.euphyllia.fidorial.server.world.generation.random.LegacyRandom;
import fr.euphyllia.fidorial.server.world.structure.math.Box;
import fr.euphyllia.fidorial.server.world.structure.processor.ProcessorList;
import fr.euphyllia.fidorial.server.world.structure.template.StructureTemplateImpl;
import fr.euphyllia.fidorial.server.world.structure.worldgen.TerrainView;
import fr.fidorial.world.structure.StructureRotation;
import net.kyori.adventure.key.Key;
import org.jspecify.annotations.Nullable;

import java.util.List;
import java.util.Map;

/**
 * {@code minecraft:shipwreck}: one wreck, resting on the sea floor or, for {@code is_beached}, half sunk in a beach.
 *
 * @param beached whether the wreck lies on a beach, where only the wrecks of {@code ON_BEACHES} are found
 */
public record ShipwreckLayout(boolean beached) implements StructureLayout {

    private static final List<Key> ON_BEACHES = List.of(
            Key.key("shipwreck/with_mast"), Key.key("shipwreck/sideways_full"), Key.key("shipwreck/sideways_fronthalf"),
            Key.key("shipwreck/sideways_backhalf"), Key.key("shipwreck/rightsideup_full"),
            Key.key("shipwreck/rightsideup_fronthalf"), Key.key("shipwreck/rightsideup_backhalf"),
            Key.key("shipwreck/with_mast_degraded"), Key.key("shipwreck/rightsideup_full_degraded"),
            Key.key("shipwreck/rightsideup_fronthalf_degraded"), Key.key("shipwreck/rightsideup_backhalf_degraded"));
    private static final List<Key> OFFSHORE_ONLY = List.of(
            Key.key("shipwreck/upsidedown_full"), Key.key("shipwreck/upsidedown_fronthalf"),
            Key.key("shipwreck/upsidedown_backhalf"), Key.key("shipwreck/sideways_full_degraded"),
            Key.key("shipwreck/sideways_fronthalf_degraded"), Key.key("shipwreck/sideways_backhalf_degraded"),
            Key.key("shipwreck/upsidedown_full_degraded"), Key.key("shipwreck/upsidedown_fronthalf_degraded"),
            Key.key("shipwreck/upsidedown_backhalf_degraded"));
    private static final TemplatePiece.MarkerHandler MARKERS = Markers.lootBelow(Map.of(
            "map_chest", LootTableKeys.CHESTS_SHIPWRECK_MAP,
            "supply_chest", LootTableKeys.CHESTS_SHIPWRECK_SUPPLY,
            "treasure_chest", LootTableKeys.CHESTS_SHIPWRECK_TREASURE));

    @Override
    public @Nullable Plan plan(final LayoutContext context, final int chunkX, final int chunkZ) {
        final LegacyRandom random = context.random();
        final StructureRotation rotation = Layouts.rotation(random);
        final int index = random.nextInt(beached ? ON_BEACHES.size() : ON_BEACHES.size() + OFFSHORE_ONLY.size());
        final Key name = index < ON_BEACHES.size() ? ON_BEACHES.get(index) : OFFSHORE_ONLY.get(index - ON_BEACHES.size());
        final StructureTemplateImpl template = Layouts.load(context, name);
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
