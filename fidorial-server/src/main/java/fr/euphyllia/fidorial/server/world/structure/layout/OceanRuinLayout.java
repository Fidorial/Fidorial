package fr.euphyllia.fidorial.server.world.structure.layout;

import fr.euphyllia.fidorial.server.world.chunk.BlockState;
import fr.euphyllia.fidorial.server.world.generation.random.LegacyRandom;
import fr.euphyllia.fidorial.server.world.structure.StructureBlocks;
import fr.euphyllia.fidorial.server.world.structure.math.Box;
import fr.euphyllia.fidorial.server.world.structure.place.StructurePiece;
import fr.euphyllia.fidorial.server.world.structure.processor.BlockEntityModifier;
import fr.euphyllia.fidorial.server.world.structure.processor.PosRuleTest;
import fr.euphyllia.fidorial.server.world.structure.processor.ProcessorList;
import fr.euphyllia.fidorial.server.world.structure.processor.Processors;
import fr.euphyllia.fidorial.server.world.structure.processor.RuleTest;
import fr.euphyllia.fidorial.server.world.structure.processor.StructureProcessor;
import fr.euphyllia.fidorial.server.world.structure.template.StructureTemplateImpl;
import fr.euphyllia.fidorial.server.world.structure.worldgen.IntProvider;
import fr.euphyllia.fidorial.server.world.structure.worldgen.TerrainView;
import fr.fidorial.registry.keys.BlockTypeKeys;
import fr.fidorial.world.structure.StructureRotation;
import net.kyori.adventure.key.Key;
import org.jspecify.annotations.Nullable;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/**
 * {@code minecraft:ocean_ruin}: a ruin on the sea floor, sometimes a large one surrounded by a cluster of small ones.
 *
 * <p>A cold ruin is the same building drawn three times, in stone bricks, mossy and cracked stone bricks, each copy
 * keeping fewer blocks than the one before so that the materials end up mixed.</p>
 *
 * @param warm               whether it is a sandstone ruin of the warm oceans
 * @param largeProbability   the chance for the ruin to be a large one
 * @param clusterProbability the chance for a large ruin to have small ruins around it
 */
public record OceanRuinLayout(boolean warm, float largeProbability, float clusterProbability) implements StructureLayout {

    private static final String FOLDER = "underwater_ruin/";
    private static final List<Integer> LARGE_COLD = List.of(1, 2, 3, 8);
    private static final int ARCHAEOLOGY_LIMIT = 5;
    private static final Key BIG_LOOT = Key.key("chests/underwater_ruin_big");
    private static final Key SMALL_LOOT = Key.key("chests/underwater_ruin_small");
    private static final Key WARM_ARCHAEOLOGY = Key.key("archaeology/ocean_ruin_warm");
    private static final Key COLD_ARCHAEOLOGY = Key.key("archaeology/ocean_ruin_cold");

    @Override
    public @Nullable Plan plan(final LayoutContext context, final int chunkX, final int chunkZ) {
        final LegacyRandom random = context.random();
        final StructureRotation rotation = Layouts.rotation(random);
        final boolean large = random.nextFloat() <= largeProbability;
        final List<StructurePiece> pieces = new ArrayList<>();
        final Box main = addRuin(context, random, chunkX << 4, chunkZ << 4, rotation, large, large ? 0.9F : 0.8F, true, pieces);
        if (main == null) {
            return null;
        }
        final int centerX = main.centerX();
        final int centerZ = main.centerZ();
        if (!context.accepts(centerX, main.minY(), centerZ)) {
            return null;
        }
        if (large && random.nextFloat() <= clusterProbability) {
            addCluster(context, random, main, pieces);
        }
        return new Plan(centerX, main.minY(), centerZ, pieces);
    }

    private void addCluster(final LayoutContext context, final LegacyRandom random, final Box main,
                            final List<StructurePiece> pieces) {
        final List<int[]> spots = new ArrayList<>(8);
        for (int dx = -1; dx <= 1; dx++) {
            for (int dz = -1; dz <= 1; dz++) {
                if (dx != 0 || dz != 0) {
                    spots.add(new int[]{main.minX() + dx * 16 + 1 + random.nextInt(7),
                            main.minZ() + dz * 16 + 1 + random.nextInt(7)});
                }
            }
        }
        final List<Box> taken = new ArrayList<>();
        taken.add(main);
        final int count = random.nextIntBetweenInclusive(4, 8);
        for (int i = 0; i < count && !spots.isEmpty(); i++) {
            final int[] spot = spots.remove(random.nextInt(spots.size()));
            final StructureRotation rotation = Layouts.rotation(random);
            final List<StructurePiece> ruin = new ArrayList<>();
            final Box box = addRuin(context, random, spot[0], spot[1], rotation, false, 0.8F, false, ruin);
            if (box == null || overlaps(box, taken)) {
                continue;
            }
            taken.add(box);
            pieces.addAll(ruin);
        }
    }

    private static boolean overlaps(final Box box, final List<Box> taken) {
        for (final Box other : taken) {
            if (box.intersectsXZ(other.minX(), other.minZ(), other.maxX(), other.maxZ())) {
                return true;
            }
        }
        return false;
    }

    /**
     * Adds one ruin whose box starts at {@code minX, minZ}.
     *
     * @param main whether this is the ruin the structure starts from, given up early outside of its biomes
     * @return the box of the ruin, {@code null} if a template is missing or the main ruin is out of its biomes
     */
    private @Nullable Box addRuin(final LayoutContext context, final LegacyRandom random, final int minX, final int minZ,
                                  final StructureRotation rotation, final boolean large, final float integrity,
                                  final boolean main, final List<StructurePiece> pieces) {
        final List<Key> layers = new ArrayList<>(3);
        final List<Float> integrities = new ArrayList<>(3);
        if (warm) {
            final String warmRuin = large ? "big_warm_" + (random.nextInt(4) + 4) : "warm_" + (random.nextInt(8) + 1);
            layers.add(Key.key(FOLDER + warmRuin));
            integrities.add(integrity);
        } else {
            final int index = large ? Layouts.pick(random, LARGE_COLD) : random.nextInt(8) + 1;
            final String prefix = FOLDER + (large ? "big_" : "");
            layers.add(Key.key(prefix + "brick_" + index));
            layers.add(Key.key(prefix + "mossy_" + index));
            layers.add(Key.key(prefix + "cracked_" + index));
            integrities.add(integrity);
            integrities.add(0.7F);
            integrities.add(0.5F);
        }
        final List<StructureTemplateImpl> templates = new ArrayList<>(layers.size());
        for (final Key layer : layers) {
            final StructureTemplateImpl template = Layouts.load(context, layer);
            if (template == null) {
                return null;
            }
            templates.add(template);
        }

        final StructureTemplateImpl first = templates.getFirst();
        final int[] origin = Layouts.originForMin(first, rotation, minX, minZ);
        final Box footprint = TemplatePiece.templateBox(first, origin[0], 0, origin[1], rotation);
        if (main && !context.mayStandAt(footprint.centerX(), footprint.centerZ())) {
            return null;
        }
        final int y = floor(context.terrain(), footprint);
        final StructureProcessor archaeology = archaeology(context);
        final TemplatePiece.MarkerHandler markers = Markers.chestHere(context.validator(),
                large ? BIG_LOOT : SMALL_LOOT);
        Box box = null;
        for (int i = 0; i < templates.size(); i++) {
            final boolean last = i == templates.size() - 1;
            final List<StructureProcessor> processors = new ArrayList<>(2);
            processors.add(Processors.blockRot(integrities.get(i), null));
            if (last && archaeology != null) {
                processors.add(archaeology);
            }
            final TemplatePiece piece = new TemplatePiece(templates.get(i), origin[0], y, origin[1], rotation,
                    new ProcessorList(processors), false, last ? markers : null);
            pieces.add(piece);
            box = box == null ? piece.box() : box.union(piece.box());
        }
        return box;
    }

    /**
     * {@return a few sand or gravel blocks of the ruin made suspicious, with the archaeology loot of the ruins}
     */
    private @Nullable StructureProcessor archaeology(final LayoutContext context) {
        final BlockState suspicious = StructureBlocks.resolve(context.validator(),
                warm ? BlockTypeKeys.SUSPICIOUS_SAND : BlockTypeKeys.SUSPICIOUS_GRAVEL, Map.of());
        if (suspicious == null) {
            return null;
        }
        final Processors.Rule rule = new Processors.Rule(
                RuleTest.block(warm ? BlockTypeKeys.SAND : BlockTypeKeys.GRAVEL),
                RuleTest.ALWAYS_TRUE,
                PosRuleTest.ALWAYS_TRUE,
                suspicious,
                BlockEntityModifier.appendLoot(warm ? WARM_ARCHAEOLOGY : COLD_ARCHAEOLOGY));
        return Processors.capped(Processors.rule(List.of(rule)), IntProvider.constant(ARCHAEOLOGY_LIMIT));
    }

    /**
     * {@return the height to put a ruin at: the sea floor at its corner, or lower when most of it would overhang}
     */
    private static int floor(final TerrainView terrain, final Box footprint) {
        final int start = terrain.oceanFloor(footprint.minX(), footprint.minZ());
        final int ground = start - 1;
        int lowest = ground;
        int overhanging = 0;
        for (int x = footprint.minX(); x <= footprint.maxX(); x++) {
            for (int z = footprint.minZ(); z <= footprint.maxZ(); z++) {
                final int top = terrain.oceanFloor(x, z) - 1;
                lowest = Math.min(lowest, top);
                if (top < ground - 2) {
                    overhanging++;
                }
            }
        }
        final int width = footprint.maxX() - footprint.minX();
        return ground - lowest > 2 && overhanging > width - 2 ? lowest + 1 : start;
    }
}
