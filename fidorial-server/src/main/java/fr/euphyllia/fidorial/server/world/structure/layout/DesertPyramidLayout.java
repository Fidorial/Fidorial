package fr.euphyllia.fidorial.server.world.structure.layout;

import fr.euphyllia.fidorial.server.world.chunk.BlockState;
import fr.euphyllia.fidorial.server.world.generation.random.LegacyRandom;
import fr.euphyllia.fidorial.server.world.structure.BlockValidator;
import fr.euphyllia.fidorial.server.world.structure.StructureBlocks;
import fr.euphyllia.fidorial.server.world.structure.math.Box;
import fr.euphyllia.fidorial.server.world.structure.math.Direction;
import fr.euphyllia.fidorial.server.world.structure.processor.ProcessorList;
import fr.euphyllia.fidorial.server.world.structure.template.StructureTemplateImpl;
import fr.euphyllia.fidorial.server.world.structure.template.TemplateBuilder;
import fr.euphyllia.fidorial.server.world.structure.worldgen.TerrainView;
import fr.fidorial.registry.TypedKey;
import fr.fidorial.registry.keys.BlockTypeKeys;
import fr.fidorial.world.block.BlockType;
import fr.fidorial.world.structure.StructureRotation;
import net.kyori.adventure.key.Key;
import org.jspecify.annotations.Nullable;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/**
 * {@code minecraft:desert_pyramid}: a sandstone pyramid sunk up to two blocks below the lowest ground under it. Under
 * the middle of its hall, a shaft drops to a room of four chests whose floor hides TNT; under its east side, buried
 * stairs lead to a cellar of sand, some of it suspicious.
 *
 * <p>The pyramid is drawn with its entrance between its two towers to the south: x across it, z from the back to
 * the front, y 0 the floor of the hall.</p>
 */
public final class DesertPyramidLayout implements StructureLayout {

    private static final Key KEY = Key.key("fidorial", "desert_pyramid");
    private static final int SIZE = 21;
    private static final int LAST = SIZE - 1;
    /**
     * How deep the pyramid sinks at most below the lowest ground under it.
     */
    private static final int MAX_SINK = 2;
    private static final Key CHEST_LOOT = Key.key("chests/desert_pyramid");
    private static final Key SAND_LOOT = Key.key("archaeology/desert_pyramid");
    /**
     * The chance for each block of the hall floor over the cellar to be sand rather than sandstone.
     */
    private static final float FLOOR_SAND_CHANCE = 2.0F / 3.0F;
    /**
     * How many blocks of the sand of the cellar are suspicious, at least and at most.
     */
    private static final int MIN_SUSPICIOUS = 6;
    private static final int MAX_SUSPICIOUS = 8;
    /**
     * The middle of the room of the chests, and of the shaft above it.
     */
    private static final int CHAMBER = 10;
    /**
     * The middle of the cellar.
     */
    private static final int CELLAR_X = 16;
    private static final int CELLAR_Z = 7;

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
        if (!Buildings.aboveSeaLevel(terrain, chunkX, chunkZ, SIZE, SIZE)
                || !Buildings.inBiome(context, chunkX, chunkZ)) {
            return null;
        }
        final Box footprint = Buildings.footprint(chunkX, chunkZ, SIZE, SIZE, rotation);
        final int floorY = Buildings.lowestSurface(terrain, footprint) - random.nextInt(MAX_SINK + 1);
        final BlockState sandstone = StructureBlocks.resolve(context.validator(), BlockTypeKeys.SANDSTONE, Map.of());
        if (sandstone == null) {
            return null;
        }

        final TemplateBuilder pyramid = draw(context.validator(), random);
        final StructureTemplateImpl template = pyramid.build();
        final int[] origin = Layouts.originForMin(template, rotation, footprint.minX(), footprint.minZ());
        final int originY = floorY + pyramid.minY();
        // sandstone fills any hole under the pyramid, but under the shaft that goes down to the chests
        final List<int[]> columns = new ArrayList<>();
        for (int cx = 0; cx < SIZE; cx++) {
            for (int cz = 0; cz < SIZE; cz++) {
                if (Math.abs(cx - CHAMBER) > 2 || Math.abs(cz - CHAMBER) > 2) {
                    columns.add(new int[]{cx, -5, cz});
                }
            }
        }
        final TemplatePiece piece = new TemplatePiece(template, origin[0], originY, origin[1], rotation,
                ProcessorList.EMPTY, true, null);
        return new Plan(x, floorY, z, List.of(piece.withDecorator(piece.box(),
                Buildings.columnsDown(pyramid, rotation, origin[0], originY, origin[1], columns, sandstone))));
    }

    /**
     * {@return the pyramid, the floor of its hall at y 0}
     */
    static TemplateBuilder draw(final BlockValidator validator, final LegacyRandom random) {
        final TemplateBuilder pyramid = new TemplateBuilder(KEY, validator, 0, -14, 0, LAST, 10, LAST);
        pyramid.fill(0, -4, 0, LAST, 0, LAST, BlockTypeKeys.SANDSTONE);
        // each step of the pyramid is a ring one block further in and one block higher than the one under it
        for (int step = 1; step <= 9; step++) {
            pyramid.fill(step, step, step, LAST - step, step, LAST - step, BlockTypeKeys.SANDSTONE);
            pyramid.fill(step + 1, step, step + 1, LAST - step - 1, step, LAST - step - 1, BlockTypeKeys.AIR);
        }
        hall(pyramid);
        vent(pyramid, false);
        vent(pyramid, true);
        tower(pyramid, false);
        tower(pyramid, true);
        entrance(pyramid);
        chests(pyramid, random);
        cellar(pyramid, random);
        return pyramid;
    }

    /**
     * Builds the hall: its rows of pillars, its ceiling open in the middle, the floor pattern above the shaft and the
     * wings along its sides that hold the stairs up from the towers.
     */
    private static void hall(final TemplateBuilder pyramid) {
        for (int z = 3; z <= 15; z += 2) {
            for (final int x : new int[]{4, 16}) {
                pyramid.set(x, 1, z, BlockTypeKeys.CUT_SANDSTONE);
                pyramid.set(x, 2, z, BlockTypeKeys.CHISELED_SANDSTONE);
            }
        }
        pyramid.fill(3, 3, 4, 4, 3, 15, BlockTypeKeys.SANDSTONE);
        pyramid.fill(16, 3, 4, 17, 3, 15, BlockTypeKeys.SANDSTONE);
        for (final int x : new int[]{8, 12}) {
            for (final int z : new int[]{8, 12}) {
                pyramid.fill(x, 1, z, x, 3, z, BlockTypeKeys.CUT_SANDSTONE);
            }
        }
        pyramid.fill(1, 1, 9, 2, 3, 15, BlockTypeKeys.SANDSTONE);
        pyramid.fill(17, 1, 9, 19, 3, 15, BlockTypeKeys.SANDSTONE);
        pyramid.fill(1, 3, 9, 4, 3, 15, BlockTypeKeys.SANDSTONE);
        pyramid.fill(16, 3, 9, 19, 3, 15, BlockTypeKeys.SANDSTONE);
        pyramid.fill(4, 4, 4, 16, 4, 16, BlockTypeKeys.SANDSTONE);
        pyramid.fill(1, 4, 9, 3, 4, 16, BlockTypeKeys.SANDSTONE);
        pyramid.fill(17, 4, 9, 19, 4, 16, BlockTypeKeys.SANDSTONE);
        pyramid.fill(CHAMBER - 1, 4, CHAMBER - 1, CHAMBER + 1, 4, CHAMBER + 1, BlockTypeKeys.AIR);
        star(pyramid, CHAMBER, 0, CHAMBER);
    }

    /**
     * Opens a vent in the steps of the west side of the pyramid, or of the east side mirrored, framed with cut
     * sandstone.
     */
    private static void vent(final TemplateBuilder pyramid, final boolean east) {
        final Mirror at = new Mirror(pyramid, east);
        at.fill(5, 5, 9, 5, 7, 9, BlockTypeKeys.CUT_SANDSTONE);
        at.fill(5, 5, 11, 5, 7, 11, BlockTypeKeys.CUT_SANDSTONE);
        at.set(5, 7, 10, BlockTypeKeys.CUT_SANDSTONE);
        at.fill(6, 7, 9, 6, 7, 11, BlockTypeKeys.SANDSTONE);
        at.set(5, 5, 10, BlockTypeKeys.AIR);
        at.set(6, 6, 10, BlockTypeKeys.AIR);
    }

    /**
     * Builds a tower of the front with the stairs inside it that climb out onto the steps of the pyramid.
     *
     * @param east whether it is the east tower, the west one mirrored
     */
    private static void tower(final TemplateBuilder pyramid, final boolean east) {
        final Mirror at = new Mirror(pyramid, east);
        // the shell, hollow, with its roof and the stairs around the top of the roof
        at.fill(0, 1, 16, 4, 8, LAST, BlockTypeKeys.SANDSTONE);
        at.fill(1, 1, 17, 3, 8, 19, BlockTypeKeys.AIR);
        at.fill(0, 9, 16, 4, 9, LAST, BlockTypeKeys.SANDSTONE);
        at.fill(1, 10, 17, 3, 10, 19, BlockTypeKeys.SANDSTONE);
        at.set(2, 10, 16, BlockTypeKeys.SANDSTONE_STAIRS, Map.of("facing", "south"));
        at.set(2, 10, LAST, BlockTypeKeys.SANDSTONE_STAIRS, Map.of("facing", "north"));
        at.set(0, 10, 18, BlockTypeKeys.SANDSTONE_STAIRS, at.facing(Direction.EAST));
        at.set(4, 10, 18, BlockTypeKeys.SANDSTONE_STAIRS, at.facing(Direction.WEST));

        // the two faces looking out are decorated, from the bottom up
        final TypedKey<BlockType> cut = BlockTypeKeys.CUT_SANDSTONE;
        final TypedKey<BlockType> orange = BlockTypeKeys.ORANGE_TERRACOTTA;
        final TypedKey<BlockType> chiseled = BlockTypeKeys.CHISELED_SANDSTONE;
        final List<List<TypedKey<BlockType>>> bands = List.of(
                List.of(cut, orange, cut), List.of(cut, orange, cut), List.of(orange, chiseled, orange),
                List.of(cut, orange, cut), List.of(orange, chiseled, orange), List.of(orange, orange, orange),
                List.of(cut, cut, cut));
        for (int band = 0; band < bands.size(); band++) {
            for (int i = 0; i < 3; i++) {
                at.set(0, 2 + band, 17 + i, bands.get(band).get(i));
                at.set(1 + i, 2 + band, LAST, bands.get(band).get(i));
            }
        }

        // the stairs: up from the floor, through the north wall and out onto the wing of the hall
        at.fill(1, 1, 17, 2, 1, 17, BlockTypeKeys.SANDSTONE);
        at.set(1, 1, 18, BlockTypeKeys.SANDSTONE);
        at.set(2, 1, 18, BlockTypeKeys.SANDSTONE_STAIRS, at.facing(Direction.WEST));
        at.fill(1, 2, 17, 2, 2, 17, BlockTypeKeys.SANDSTONE);
        at.set(1, 2, 18, BlockTypeKeys.SANDSTONE_SLAB);
        at.set(2, 3, 16, BlockTypeKeys.SANDSTONE_STAIRS, Map.of("facing", "north"));
        at.fill(2, 4, 16, 2, 6, 16, BlockTypeKeys.AIR);
        at.set(2, 4, 15, BlockTypeKeys.SANDSTONE_STAIRS, Map.of("facing", "north"));
        // the door to the corridor that joins both towers behind the entrance
        at.fill(4, 1, 18, 4, 2, 18, BlockTypeKeys.AIR);
    }

    /**
     * Builds the entrance between the towers: the gate with its door, the corridor behind it from one tower to the
     * other and the decorated front above the gate.
     */
    private static void entrance(final TemplateBuilder pyramid) {
        pyramid.fill(5, 1, 16, 15, 3, LAST, BlockTypeKeys.AIR);
        for (final int x : new int[]{8, 12}) {
            pyramid.fill(x, 1, 16, x, 3, 17, BlockTypeKeys.SANDSTONE);
            pyramid.fill(x, 1, 19, x, 3, LAST, BlockTypeKeys.SANDSTONE);
        }
        pyramid.fill(4, 1, 17, 8, 3, 17, BlockTypeKeys.SANDSTONE);
        pyramid.fill(12, 1, 17, 16, 3, 17, BlockTypeKeys.SANDSTONE);
        pyramid.fill(4, 1, 19, 8, 3, 19, BlockTypeKeys.SANDSTONE);
        pyramid.fill(12, 1, 19, 16, 3, 19, BlockTypeKeys.SANDSTONE);
        pyramid.fill(5, 3, 18, 8, 3, 18, BlockTypeKeys.SANDSTONE);
        pyramid.fill(12, 3, 18, 15, 3, 18, BlockTypeKeys.SANDSTONE);
        pyramid.fill(9, 1, 19, 9, 2, 19, BlockTypeKeys.CUT_SANDSTONE);
        pyramid.fill(11, 1, 19, 11, 2, 19, BlockTypeKeys.CUT_SANDSTONE);
        pyramid.fill(9, 3, 19, 11, 3, 19, BlockTypeKeys.CUT_SANDSTONE);
        pyramid.fill(8, 4, 17, 12, 4, 19, BlockTypeKeys.SANDSTONE);
        pyramid.fill(8, 4, LAST, 12, 4, LAST, BlockTypeKeys.CUT_SANDSTONE);
        pyramid.set(8, 5, LAST, BlockTypeKeys.CUT_SANDSTONE);
        pyramid.set(9, 5, LAST, BlockTypeKeys.ORANGE_TERRACOTTA);
        pyramid.set(10, 5, LAST, BlockTypeKeys.CHISELED_SANDSTONE);
        pyramid.set(11, 5, LAST, BlockTypeKeys.ORANGE_TERRACOTTA);
        pyramid.set(12, 5, LAST, BlockTypeKeys.CUT_SANDSTONE);
        pyramid.fill(9, 6, LAST, 11, 6, LAST, BlockTypeKeys.CUT_SANDSTONE);
    }

    /**
     * Digs the shaft under the middle of the hall down to the room of the chests, one in each wall, around a pressure
     * plate over the TNT.
     */
    private static void chests(final TemplateBuilder pyramid, final LegacyRandom random) {
        final int low = CHAMBER - 2;
        final int high = CHAMBER + 2;
        pyramid.fill(low, -14, low, high, -12, high, BlockTypeKeys.CUT_SANDSTONE);
        pyramid.fill(CHAMBER - 1, -13, CHAMBER - 1, CHAMBER + 1, -13, CHAMBER + 1, BlockTypeKeys.TNT);
        pyramid.walls(low, -11, low, high, -11, high, BlockTypeKeys.CUT_SANDSTONE);
        pyramid.walls(low, -10, low, high, -10, high, BlockTypeKeys.CHISELED_SANDSTONE);
        pyramid.walls(low, -9, low, high, -9, high, BlockTypeKeys.CUT_SANDSTONE);
        pyramid.walls(low, -8, low, high, -5, high, BlockTypeKeys.SANDSTONE);
        pyramid.fill(CHAMBER - 1, -11, CHAMBER - 1, CHAMBER + 1, -1, CHAMBER + 1, BlockTypeKeys.AIR);
        pyramid.set(CHAMBER, -11, CHAMBER, BlockTypeKeys.STONE_PRESSURE_PLATE);
        // each chest stands in a wall, looking in, with a block behind it and room above it
        for (final Direction side : Direction.HORIZONTAL) {
            final int x = CHAMBER + 2 * side.stepX();
            final int z = CHAMBER + 2 * side.stepZ();
            pyramid.set(x, -11, z, BlockTypeKeys.CHEST, Map.of("facing", side.opposite().serializedName()),
                    Markers.lootData(CHEST_LOOT, random));
            pyramid.set(x, -10, z, BlockTypeKeys.AIR);
            pyramid.set(x + side.stepX(), -11, z + side.stepZ(), BlockTypeKeys.CUT_SANDSTONE);
            pyramid.set(x + side.stepX(), -10, z + side.stepZ(), BlockTypeKeys.CHISELED_SANDSTONE);
        }
    }

    /**
     * Digs the cellar under the east of the hall: a room full of sand with a doorway in each wall, the buried stairs
     * down to it, and the suspicious sand hidden in it.
     */
    private static void cellar(final TemplateBuilder pyramid, final LegacyRandom random) {
        final int low = CELLAR_X - 3;
        final int high = CELLAR_X + 3;
        star(pyramid, CELLAR_X, -4, CELLAR_Z);
        pyramid.walls(low, -3, CELLAR_Z - 3, high, -3, CELLAR_Z + 3, BlockTypeKeys.CUT_SANDSTONE);
        pyramid.walls(low, -2, CELLAR_Z - 3, high, -2, CELLAR_Z + 3, BlockTypeKeys.CHISELED_SANDSTONE);
        pyramid.walls(low, -1, CELLAR_Z - 3, high, -1, CELLAR_Z + 3, BlockTypeKeys.CUT_SANDSTONE);
        pyramid.fill(low + 1, -3, CELLAR_Z - 2, high - 1, -1, CELLAR_Z + 2, BlockTypeKeys.SAND);
        // the doorways, filled with sand too, and the wall facing each of them but the north one, where the stairs
        // come down
        for (final Direction side : Direction.HORIZONTAL) {
            final int x = CELLAR_X + 3 * side.stepX();
            final int z = CELLAR_Z + 3 * side.stepZ();
            pyramid.fill(x, -3, z, x, -2, z, BlockTypeKeys.SAND);
            if (side != Direction.NORTH) {
                pyramid.set(x + side.stepX(), -3, z + side.stepZ(), BlockTypeKeys.CUT_SANDSTONE);
                pyramid.set(x + side.stepX(), -2, z + side.stepZ(), BlockTypeKeys.CHISELED_SANDSTONE);
            }
        }
        final List<int[]> buried = new ArrayList<>();
        for (int x = low; x <= high; x++) {
            for (int y = -3; y <= -1; y++) {
                for (int z = CELLAR_Z - 3; z <= CELLAR_Z + 3; z++) {
                    if (pyramid.is(x, y, z, BlockTypeKeys.SAND)) {
                        buried.add(new int[]{x, y, z});
                    }
                }
            }
        }

        // the stairs come down along the north wall to the north doorway, under sand
        pyramid.fill(low - 1, 0, CELLAR_Z - 4, CELLAR_X, 0, CELLAR_Z - 4, BlockTypeKeys.SAND);
        for (int step = 1; step <= 3; step++) {
            pyramid.set(low - 1 + step, -step, CELLAR_Z - 4, BlockTypeKeys.SANDSTONE_STAIRS, Map.of("facing", "west"));
            pyramid.set(low + step, -step, CELLAR_Z - 4, BlockTypeKeys.SAND);
        }
        for (final int x : new int[]{CELLAR_X - 1, CELLAR_X}) {
            pyramid.set(x, -1, CELLAR_Z - 4, random.nextBoolean() ? BlockTypeKeys.SAND : BlockTypeKeys.SANDSTONE);
        }

        // the floor of the hall over the cellar is partly sand
        for (int x = low + 1; x <= high - 1; x++) {
            for (int z = CELLAR_Z - 2; z <= CELLAR_Z + 2; z++) {
                if (random.nextFloat() < FLOOR_SAND_CHANCE) {
                    pyramid.set(x, 0, z, BlockTypeKeys.SAND);
                    buried.add(new int[]{x, 0, z});
                }
            }
        }
        random.shuffle(buried);
        final int suspicious = MIN_SUSPICIOUS + random.nextInt(MAX_SUSPICIOUS - MIN_SUSPICIOUS + 1);
        for (final int[] cell : buried.subList(0, Math.min(suspicious, buried.size()))) {
            pyramid.set(cell[0], cell[1], cell[2], BlockTypeKeys.SUSPICIOUS_SAND, Map.of(),
                    Markers.lootData(SAND_LOOT, random));
        }
    }

    /**
     * Lays the star of orange terracotta around a blue one in a floor.
     */
    private static void star(final TemplateBuilder pyramid, final int x, final int y, final int z) {
        pyramid.set(x, y, z, BlockTypeKeys.BLUE_TERRACOTTA);
        for (final int[] point : new int[][]{{0, -3}, {0, -2}, {-1, -1}, {1, -1}, {-3, 0}, {-2, 0}, {2, 0}, {3, 0},
                {-1, 1}, {1, 1}, {0, 2}, {0, 3}}) {
            pyramid.set(x + point[0], y, z + point[1], BlockTypeKeys.ORANGE_TERRACOTTA);
        }
    }

    /**
     * Draws the west tower as it is or the east one mirrored across the pyramid, its stairs looking the other way.
     */
    private record Mirror(TemplateBuilder pyramid, boolean east) {

        void set(final int x, final int y, final int z, final TypedKey<BlockType> block) {
            set(x, y, z, block, Map.of());
        }

        void set(final int x, final int y, final int z, final TypedKey<BlockType> block,
                 final Map<String, String> properties) {
            pyramid.set(east ? LAST - x : x, y, z, block, properties);
        }

        void fill(final int x1, final int y1, final int z1, final int x2, final int y2, final int z2,
                  final TypedKey<BlockType> block) {
            pyramid.fill(east ? LAST - x1 : x1, y1, z1, east ? LAST - x2 : x2, y2, z2, block);
        }

        /**
         * {@return the properties of stairs facing east or west as seen in the west tower}
         */
        Map<String, String> facing(final Direction facing) {
            return Map.of("facing", (east ? facing.opposite() : facing).serializedName());
        }
    }
}
