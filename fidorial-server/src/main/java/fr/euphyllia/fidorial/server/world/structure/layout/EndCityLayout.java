package fr.euphyllia.fidorial.server.world.structure.layout;

import fr.euphyllia.fidorial.server.registry.keys.LootTableKeys;
import fr.euphyllia.fidorial.server.world.generation.random.LegacyRandom;
import fr.euphyllia.fidorial.server.world.structure.math.Box;
import fr.euphyllia.fidorial.server.world.structure.math.Rotations;
import fr.euphyllia.fidorial.server.world.structure.place.StructurePiece;
import fr.euphyllia.fidorial.server.world.structure.processor.ProcessorList;
import fr.euphyllia.fidorial.server.world.structure.template.StructureTemplateImpl;
import fr.euphyllia.fidorial.server.world.structure.worldgen.TerrainView;
import fr.fidorial.world.structure.StructureRotation;
import net.kyori.adventure.key.Key;
import org.jspecify.annotations.Nullable;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/**
 * {@code minecraft:end_city}: a house of three floors with a tower on its roof, from which bridges lead to more
 * houses, towers, larger towers and, once, a ship.
 *
 * <p>The city grows by sections: a section adds its pieces, then may start more sections from them. A section whose
 * pieces would run into pieces of another section is dropped, and the city grows no deeper than {@link #MAX_DEPTH}
 * sections. Each piece hangs on the one before it: its corner is moved from the corner of that piece along the turned
 * offset given.</p>
 */
public final class EndCityLayout implements StructureLayout {

    /**
     * How many sections deep the city grows at most, counted from the first tower.
     */
    private static final int MAX_DEPTH = 8;
    /**
     * A city whose first floor would be lower is left out: the island is not there.
     */
    private static final int MIN_Y = 60;
    /**
     * How wide the templates of a bridge, a tower and a large tower are.
     */
    private static final int BRIDGE_WIDTH = 5;
    private static final int TOWER_WIDTH = 7;
    private static final int FAT_TOWER_WIDTH = 13;
    private static final Key BASE_FLOOR = Key.key("end_city/base_floor");
    private static final Key BASE_ROOF = Key.key("end_city/base_roof");
    private static final Key SECOND_FLOOR_1 = Key.key("end_city/second_floor_1");
    private static final Key SECOND_FLOOR_2 = Key.key("end_city/second_floor_2");
    private static final Key SECOND_ROOF = Key.key("end_city/second_roof");
    private static final Key THIRD_FLOOR_1 = Key.key("end_city/third_floor_1");
    private static final Key THIRD_FLOOR_2 = Key.key("end_city/third_floor_2");
    private static final Key THIRD_ROOF = Key.key("end_city/third_roof");
    private static final Key TOWER_BASE = Key.key("end_city/tower_base");
    private static final Key TOWER_PIECE = Key.key("end_city/tower_piece");
    private static final Key TOWER_TOP = Key.key("end_city/tower_top");
    private static final Key FAT_TOWER_BASE = Key.key("end_city/fat_tower_base");
    private static final Key FAT_TOWER_MIDDLE = Key.key("end_city/fat_tower_middle");
    private static final Key FAT_TOWER_TOP = Key.key("end_city/fat_tower_top");
    private static final Key BRIDGE_PIECE = Key.key("end_city/bridge_piece");
    private static final Key BRIDGE_STEEP_STAIRS = Key.key("end_city/bridge_steep_stairs");
    private static final Key BRIDGE_GENTLE_STAIRS = Key.key("end_city/bridge_gentle_stairs");
    private static final Key BRIDGE_END = Key.key("end_city/bridge_end");
    private static final Key SHIP = Key.key("end_city/ship");
    private static final TemplatePiece.MarkerHandler MARKERS =
            Markers.lootBelow(Map.of("Chest", LootTableKeys.CHESTS_END_CITY_TREASURE));

    @Override
    public @Nullable Plan plan(final LayoutContext context, final int chunkX, final int chunkZ) {
        final LegacyRandom random = context.random();
        final StructureRotation rotation = Layouts.rotation(random);
        final int x = (chunkX << 4) + 7;
        final int z = (chunkZ << 4) + 7;
        if (!context.mayStandAt(x, z)) {
            return null;
        }
        // the city stands on the lowest corner of a 5x5 area under its first floor
        final int dx = Rotations.x(rotation, 5, 5);
        final int dz = Rotations.z(rotation, 5, 5);
        final TerrainView terrain = context.terrain();
        final int y = Math.min(Math.min(terrain.worldSurface(x, z), terrain.worldSurface(x + dx, z)),
                Math.min(terrain.worldSurface(x, z + dz), terrain.worldSurface(x + dx, z + dz)));
        if (y < MIN_Y || !context.accepts(x, y, z)) {
            return null;
        }
        final City city = new City(context, random);
        final List<Part> parts = city.build(x, y, z, rotation);
        if (city.missing) {
            return null;
        }
        final List<StructurePiece> pieces = new ArrayList<>(parts.size());
        for (final Part part : parts) {
            pieces.add(new TemplatePiece(part.template, part.x, part.y, part.z, part.rotation, ProcessorList.EMPTY,
                    part.overwrite, MARKERS));
        }
        return new Plan(x, y, z, pieces);
    }

    /**
     * A placed template; {@code overwrite} tells whether its air replaces what is there.
     */
    private static final class Part {

        private final StructureTemplateImpl template;
        private final int x;
        private final int y;
        private final int z;
        private final StructureRotation rotation;
        private final boolean overwrite;
        private final Box box;
        /**
         * The section that added it: pieces of one section may overlap, not those of two.
         */
        private int section;

        Part(final StructureTemplateImpl template, final int x, final int y, final int z,
             final StructureRotation rotation, final boolean overwrite) {
            this.template = template;
            this.x = x;
            this.y = y;
            this.z = z;
            this.rotation = rotation;
            this.overwrite = overwrite;
            this.box = TemplatePiece.templateBox(template, x, y, z, rotation);
        }
    }

    private enum Section {
        HOUSE,
        TOWER,
        BRIDGE,
        FAT_TOWER
    }

    private static final class City {

        private final LayoutContext context;
        private final LegacyRandom random;
        private boolean ship;
        private boolean missing;

        City(final LayoutContext context, final LegacyRandom random) {
            this.context = context;
            this.random = random;
        }

        List<Part> build(final int x, final int y, final int z, final StructureRotation rotation) {
            final List<Part> parts = new ArrayList<>();
            final StructureTemplateImpl floor = template(BASE_FLOOR);
            if (floor == null) {
                return parts;
            }
            Part base = add(parts, new Part(floor, x, y, z, rotation, true));
            base = add(parts, next(base, -1, 0, -1, SECOND_FLOOR_1, rotation, false));
            base = add(parts, next(base, -1, 4, -1, THIRD_FLOOR_1, rotation, false));
            base = add(parts, next(base, -1, 8, -1, THIRD_ROOF, rotation, true));
            grow(Section.TOWER, 1, base, null, parts);
            return parts;
        }

        private @Nullable StructureTemplateImpl template(final Key name) {
            final StructureTemplateImpl template = context.template(name);
            missing |= template == null;
            return template;
        }

        /**
         * {@return a piece hanging on {@code parent}, its corner moved by the offset turned as the parent is}
         */
        private @Nullable Part next(final @Nullable Part parent, final int ox, final int oy, final int oz,
                                    final Key name, final StructureRotation rotation, final boolean overwrite) {
            final StructureTemplateImpl template = template(name);
            if (parent == null || template == null) {
                return null;
            }
            return new Part(template, parent.x + Rotations.x(parent.rotation, ox, oz), parent.y + oy,
                    parent.z + Rotations.z(parent.rotation, ox, oz), rotation, overwrite);
        }

        private static @Nullable Part add(final List<Part> parts, final @Nullable Part part) {
            if (part != null) {
                parts.add(part);
            }
            return part;
        }

        /**
         * Grows a section from a piece and keeps its pieces if they do not run into those of another section.
         *
         * @param offset where the section hangs on {@code parent}, for the sections that take one
         * @return whether the section was kept
         */
        private boolean grow(final Section section, final int depth, final @Nullable Part parent,
                             final int @Nullable [] offset, final List<Part> parts) {
            if (depth > MAX_DEPTH || parent == null) {
                return false;
            }
            final List<Part> added = new ArrayList<>();
            final boolean grown = switch (section) {
                case HOUSE -> house(depth, parent, offset, added);
                case TOWER -> tower(depth, parent, added);
                case BRIDGE -> bridge(depth, parent, added);
                case FAT_TOWER -> fatTower(depth, parent, added);
            };
            if (!grown || missing) {
                return false;
            }
            final int id = random.nextInt();
            for (final Part part : added) {
                part.section = id;
                // the first piece met decides, as a piece may lean on its parent's section
                for (final Part other : parts) {
                    if (other.box.intersects(part.box)) {
                        if (other.section != parent.section) {
                            return false;
                        }
                        break;
                    }
                }
            }
            parts.addAll(added);
            return true;
        }

        private boolean house(final int depth, final Part parent, final int @Nullable [] offset,
                              final List<Part> parts) {
            if (offset == null) {
                return false;
            }
            final StructureRotation rotation = parent.rotation;
            Part base = add(parts, next(parent, offset[0], offset[1], offset[2], BASE_FLOOR, rotation, true));
            switch (random.nextInt(3)) {
                case 0 -> add(parts, next(base, -1, 4, -1, BASE_ROOF, rotation, true));
                case 1 -> {
                    base = add(parts, next(base, -1, 0, -1, SECOND_FLOOR_2, rotation, false));
                    base = add(parts, next(base, -1, 8, -1, SECOND_ROOF, rotation, false));
                    grow(Section.TOWER, depth + 1, base, null, parts);
                }
                default -> {
                    base = add(parts, next(base, -1, 0, -1, SECOND_FLOOR_2, rotation, false));
                    base = add(parts, next(base, -1, 4, -1, THIRD_FLOOR_2, rotation, false));
                    base = add(parts, next(base, -1, 8, -1, THIRD_ROOF, rotation, true));
                    grow(Section.TOWER, depth + 1, base, null, parts);
                }
            }
            return true;
        }

        private boolean tower(final int depth, final Part parent, final List<Part> parts) {
            final StructureRotation rotation = parent.rotation;
            final int ox = 3 + random.nextInt(2);
            final int oz = 3 + random.nextInt(2);
            Part base = add(parts, next(parent, ox, -3, oz, TOWER_BASE, rotation, true));
            base = add(parts, next(base, 0, 7, 0, TOWER_PIECE, rotation, true));
            Part landing = random.nextInt(3) == 0 ? base : null;
            final int height = 1 + random.nextInt(3);
            for (int i = 0; i < height; i++) {
                base = add(parts, next(base, 0, 4, 0, TOWER_PIECE, rotation, true));
                if (i < height - 1 && random.nextBoolean()) {
                    landing = base;
                }
            }
            if (landing != null) {
                bridges(depth, landing, TOWER_WIDTH, parts);
                add(parts, next(base, -1, 4, -1, TOWER_TOP, rotation, true));
                return true;
            }
            if (depth != MAX_DEPTH - 1) {
                return grow(Section.FAT_TOWER, depth + 1, base, null, parts);
            }
            add(parts, next(base, -1, 4, -1, TOWER_TOP, rotation, true));
            return true;
        }

        private boolean fatTower(final int depth, final Part parent, final List<Part> parts) {
            final StructureRotation rotation = parent.rotation;
            Part base = add(parts, next(parent, -3, 4, -3, FAT_TOWER_BASE, rotation, true));
            base = add(parts, next(base, 0, 4, 0, FAT_TOWER_MIDDLE, rotation, true));
            for (int i = 0; i < 2 && random.nextInt(3) != 0; i++) {
                base = add(parts, next(base, 0, 8, 0, FAT_TOWER_MIDDLE, rotation, true));
                if (base != null) {
                    bridges(depth, base, FAT_TOWER_WIDTH, parts);
                }
            }
            add(parts, next(base, -2, 8, -2, FAT_TOWER_TOP, rotation, true));
            return true;
        }

        /**
         * Starts bridges from some of the four faces of a square tower piece, each in the middle of its face and one
         * block below it.
         */
        private void bridges(final int depth, final Part floor, final int width, final List<Part> parts) {
            final int middle = (width - BRIDGE_WIDTH) / 2;
            final int last = width - 1;
            final int[][] offsets = {{middle, 0}, {last, middle}, {last - middle, last}, {0, last - middle}};
            for (int face = 0; face < 4; face++) {
                if (random.nextBoolean()) {
                    final StructureRotation turned = floor.rotation.then(StructureRotation.ofQuarterTurns(face));
                    final Part end = add(parts, next(floor, offsets[face][0], -1, offsets[face][1], BRIDGE_END,
                            turned, true));
                    grow(Section.BRIDGE, depth + 1, end, null, parts);
                }
            }
        }

        /**
         * A bridge going away from its start: straight pieces and stairs up, then a house or, once per city, a ship
         * floating off its end.
         */
        private boolean bridge(final int depth, final Part parent, final List<Part> parts) {
            final StructureRotation rotation = parent.rotation;
            Part base = add(parts, next(parent, 0, 0, -4, BRIDGE_PIECE, rotation, true));
            int rise = 0;
            final int length = random.nextInt(4) + 1;
            for (int i = 0; i < length; i++) {
                if (random.nextBoolean()) {
                    base = add(parts, next(base, 0, rise, -4, BRIDGE_PIECE, rotation, true));
                    rise = 0;
                } else {
                    base = random.nextBoolean()
                            ? add(parts, next(base, 0, rise, -4, BRIDGE_STEEP_STAIRS, rotation, true))
                            : add(parts, next(base, 0, rise, -8, BRIDGE_GENTLE_STAIRS, rotation, true));
                    rise = 4;
                }
            }
            if (base == null) {
                return false;
            }
            if (!ship && random.nextInt(10 - depth) == 0) {
                add(parts, next(base, -8 + random.nextInt(8), rise, -70 + random.nextInt(10), SHIP, rotation, true));
                ship = true;
            } else if (!grow(Section.HOUSE, depth + 1, base, new int[]{-3, rise + 1, -11}, parts)) {
                return false;
            }
            add(parts, next(base, 4, rise, 0, BRIDGE_END, rotation.then(StructureRotation.CLOCKWISE_180), true));
            return true;
        }
    }
}
