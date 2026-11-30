package fr.euphyllia.fidorial.server.world.structure.layout;

import fr.euphyllia.fidorial.server.registry.keys.LootTableKeys;
import fr.euphyllia.fidorial.server.world.generation.random.LegacyRandom;
import fr.euphyllia.fidorial.server.world.structure.BlockValidator;
import fr.euphyllia.fidorial.server.world.structure.math.Box;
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

import java.util.List;
import java.util.Map;
import java.util.function.Supplier;

/**
 * {@code minecraft:jungle_temple}: a temple of cobblestone, most of it mossy, standing at the average height of the
 * ground. Under its hall, a corridor holds two arrow traps and a chest hidden behind a wall that three levers open.
 *
 * <p>The temple is drawn with its entrance to the south: x across it, z from the back wall to the entrance steps, y 0
 * the floor of the hall.</p>
 */
public final class JungleTempleLayout implements StructureLayout {

    private static final Key KEY = Key.key("fidorial", "jungle_temple");
    private static final int WIDTH = 12;
    private static final int DEPTH = 15;
    /**
     * The share of the stones that stay plain cobblestone, the others are mossy.
     */
    private static final float COBBLESTONE_CHANCE = 0.4F;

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
        if (!Buildings.aboveSeaLevel(terrain, chunkX, chunkZ, WIDTH, DEPTH)
                || !Buildings.inBiome(context, chunkX, chunkZ)) {
            return null;
        }
        final Box footprint = Buildings.footprint(chunkX, chunkZ, WIDTH, DEPTH, rotation);
        final int floorY = Buildings.averageSurface(terrain, footprint);
        final TemplateBuilder temple = draw(context.validator(), random);
        final StructureTemplateImpl template = temple.build();
        final int[] origin = Layouts.originForMin(template, rotation, footprint.minX(), footprint.minZ());
        return new Plan(x, floorY, z, List.of(new TemplatePiece(template, origin[0], floorY + temple.minY(),
                origin[1], rotation, ProcessorList.EMPTY, true, null)));
    }

    /**
     * {@return the temple, the floor of its hall at y 0}
     */
    static TemplateBuilder draw(final BlockValidator validator, final LegacyRandom random) {
        final TemplateBuilder temple = new TemplateBuilder(KEY, validator, 0, -4, 0, WIDTH - 1, 9, DEPTH - 1);
        final Supplier<TypedKey<BlockType>> stone = () -> random.nextFloat() < COBBLESTONE_CHANCE
                ? BlockTypeKeys.COBBLESTONE
                : BlockTypeKeys.MOSSY_COBBLESTONE;
        temple.fill(0, -4, 0, WIDTH - 1, 0, DEPTH - 1, stone);
        lowerFloor(temple, stone, random);
        hall(temple, stone);
        upperFloor(temple, stone);
        roof(temple, stone);
        return temple;
    }

    /**
     * Digs the floor under the hall: the stairs down from the hall, a corridor along the north wall and down the west
     * wall, the arrow traps at its end and the room of the hidden chest.
     */
    private static void lowerFloor(final TemplateBuilder temple, final Supplier<TypedKey<BlockType>> stone,
                                   final LegacyRandom random) {
        // each step of the stairs comes with the room to walk down above it
        for (int step = 0; step <= 3; step++) {
            temple.fill(5, -step, 5 - step, 6, -step, 7 - step, BlockTypeKeys.AIR);
            temple.fill(5, -step, 8 - step, 6, -step, 8 - step, BlockTypeKeys.COBBLESTONE_STAIRS,
                    Map.of("facing", "south"));
        }

        // the corridor, its pillars along the west wall and the beams across it, and the room at its end
        temple.fill(1, -3, 1, 10, -1, 2, BlockTypeKeys.AIR);
        temple.fill(1, -3, 3, 3, -1, 13, BlockTypeKeys.AIR);
        for (int z = 1; z <= 13; z += 2) {
            temple.fill(1, -3, z, 1, -2, z, stone);
        }
        for (int z = 2; z <= 12; z += 2) {
            temple.fill(1, -1, z, 3, -1, z, stone);
        }
        temple.fill(4, -3, 9, 8, -1, 13, BlockTypeKeys.AIR);
        temple.fill(4, -3, 9, 8, -3, 9, stone);
        temple.fill(5, -2, 9, 5, -1, 9, stone);
        temple.fill(7, -2, 9, 7, -1, 9, stone);
        temple.fill(2, -3, 13, 8, -3, 13, stone);
        temple.set(2, -3, 13, BlockTypeKeys.AIR);
        temple.fill(2, -2, 13, 5, -2, 13, stone);
        temple.fill(7, -2, 13, 8, -2, 13, stone);
        temple.set(6, -1, 13, stone.get());
        temple.set(9, -3, 11, BlockTypeKeys.AIR);
        temple.set(9, -3, 13, BlockTypeKeys.AIR);
        temple.set(9, -2, 9, BlockTypeKeys.AIR);
        temple.set(9, -2, 12, BlockTypeKeys.AIR);

        // the first trap: a tripwire across the corridor makes the dispenser at its end shoot along it
        temple.set(1, -3, 6, BlockTypeKeys.TRIPWIRE_HOOK, Map.of("attached", "true", "facing", "east"));
        temple.fill(2, -3, 6, 3, -3, 6, BlockTypeKeys.TRIPWIRE,
                Map.of("attached", "true", "east", "true", "west", "true"));
        temple.set(4, -3, 6, BlockTypeKeys.TRIPWIRE_HOOK, Map.of("attached", "true", "facing", "west"));
        temple.fill(5, -3, 7, 5, -3, 12, BlockTypeKeys.REDSTONE_WIRE, Map.of("north", "side", "south", "side"));
        temple.set(5, -3, 13, BlockTypeKeys.REDSTONE_WIRE, Map.of("north", "side", "west", "side"));
        temple.set(4, -3, 13, BlockTypeKeys.REDSTONE_WIRE, Map.of("east", "side", "west", "side"));
        temple.set(3, -2, 13, BlockTypeKeys.DISPENSER, Map.of("facing", "north"),
                Markers.lootData(LootTableKeys.CHESTS_JUNGLE_TEMPLE_DISPENSER, random));
        temple.set(3, -2, 12, BlockTypeKeys.VINE, Map.of("south", "true"));

        // the second trap: a tripwire along the room makes the dispenser in its east wall shoot across it, over the
        // chest the room keeps
        temple.set(7, -3, 9, BlockTypeKeys.TRIPWIRE_HOOK, Map.of("attached", "true", "facing", "south"));
        temple.fill(7, -3, 10, 7, -3, 12, BlockTypeKeys.TRIPWIRE,
                Map.of("attached", "true", "north", "true", "south", "true"));
        temple.set(7, -3, 13, BlockTypeKeys.TRIPWIRE_HOOK, Map.of("attached", "true", "facing", "north"));
        temple.set(8, -3, 8, BlockTypeKeys.REDSTONE_WIRE, Map.of("east", "side", "west", "side"));
        temple.set(9, -3, 8, BlockTypeKeys.REDSTONE_WIRE, Map.of("south", "side", "west", "side"));
        temple.set(9, -3, 9, BlockTypeKeys.REDSTONE_WIRE, Map.of("north", "side", "south", "up"));
        temple.set(9, -2, 10, BlockTypeKeys.REDSTONE_WIRE, Map.of("north", "side", "south", "side"));
        temple.set(9, -2, 11, BlockTypeKeys.DISPENSER, Map.of("facing", "west"),
                Markers.lootData(LootTableKeys.CHESTS_JUNGLE_TEMPLE_DISPENSER, random));
        temple.fill(8, -2, 11, 8, -1, 11, BlockTypeKeys.VINE, Map.of("east", "true"));
        temple.set(8, -3, 11, BlockTypeKeys.CHEST, Map.of("facing", "north"),
                Markers.lootData(LootTableKeys.CHESTS_JUNGLE_TEMPLE, random));

        // the hidden chest: the levers on the north wall of the corridor push the pistons that open its wall
        temple.fill(8, -1, 4, 10, -1, 4, BlockTypeKeys.AIR);
        temple.fill(8, -1, 5, 9, -1, 6, BlockTypeKeys.AIR);
        temple.fill(9, -2, 4, 9, -2, 5, BlockTypeKeys.AIR);
        temple.set(8, -2, 6, BlockTypeKeys.AIR);
        temple.fill(9, -3, 5, 9, -3, 6, BlockTypeKeys.AIR);
        temple.fill(8, -2, 2, 10, -2, 2, BlockTypeKeys.LEVER, Map.of("face", "wall", "facing", "north"));
        temple.fill(8, -2, 3, 10, -2, 3, BlockTypeKeys.CHISELED_STONE_BRICKS);
        temple.fill(8, -2, 4, 8, -2, 5, BlockTypeKeys.REDSTONE_WIRE, Map.of("north", "side", "south", "side"));
        temple.set(10, -2, 4, BlockTypeKeys.REPEATER, Map.of("facing", "north"));
        temple.set(10, -1, 5, BlockTypeKeys.REDSTONE_WIRE,
                Map.of("east", "side", "north", "side", "south", "side", "west", "side"));
        temple.set(9, -2, 6, BlockTypeKeys.STICKY_PISTON, Map.of("facing", "up"));
        temple.set(10, -2, 6, BlockTypeKeys.STICKY_PISTON, Map.of("facing", "west"));
        temple.set(10, -1, 6, BlockTypeKeys.STICKY_PISTON, Map.of("facing", "west"));
        temple.set(9, -3, 4, BlockTypeKeys.CHEST, Map.of("facing", "south"),
                Markers.lootData(LootTableKeys.CHESTS_JUNGLE_TEMPLE, random));
    }

    /**
     * Builds the hall on the floor: its walls with the door and a window, the parapet around the stairs down and the
     * floor of the upper storey above.
     */
    private static void hall(final TemplateBuilder temple, final Supplier<TypedKey<BlockType>> stone) {
        temple.fill(4, 0, 14, 7, 0, 14, BlockTypeKeys.COBBLESTONE_STAIRS, Map.of("facing", "north"));
        temple.fill(3, 1, 3, 8, 2, 11, BlockTypeKeys.AIR);
        temple.walls(2, 1, 2, 9, 2, 12, stone);
        temple.fill(5, 1, 12, 6, 2, 12, BlockTypeKeys.AIR);
        temple.fill(5, 2, 2, 6, 2, 2, BlockTypeKeys.AIR);
        temple.fill(4, 1, 4, 7, 2, 4, stone);
        temple.set(4, 1, 5, stone.get());
        temple.set(7, 1, 5, stone.get());
        temple.set(4, 1, 6, BlockTypeKeys.COBBLESTONE_STAIRS, Map.of("facing", "north"));
        temple.set(7, 1, 6, BlockTypeKeys.COBBLESTONE_STAIRS, Map.of("facing", "north"));
        temple.set(4, 2, 5, BlockTypeKeys.COBBLESTONE_STAIRS, Map.of("facing", "north"));
        temple.set(7, 2, 5, BlockTypeKeys.COBBLESTONE_STAIRS, Map.of("facing", "north"));

        temple.fill(1, 3, 1, 10, 3, 13, stone);
        temple.fill(4, 3, 5, 7, 3, 8, BlockTypeKeys.AIR);
        temple.set(4, 3, 4, BlockTypeKeys.COBBLESTONE_STAIRS, Map.of("facing", "north"));
        temple.set(7, 3, 4, BlockTypeKeys.COBBLESTONE_STAIRS, Map.of("facing", "north"));
    }

    /**
     * Builds the upper storey: its walls with their windows and buttresses, a bench and its ceiling.
     */
    private static void upperFloor(final TemplateBuilder temple, final Supplier<TypedKey<BlockType>> stone) {
        temple.fill(2, 4, 2, 9, 5, 12, BlockTypeKeys.AIR);
        temple.walls(1, 4, 1, 10, 5, 13, stone);
        temple.fill(5, 5, 1, 6, 5, 1, BlockTypeKeys.AIR);
        temple.fill(5, 5, 13, 6, 5, 13, BlockTypeKeys.AIR);
        for (final int z : new int[]{5, 9}) {
            temple.set(1, 5, z, BlockTypeKeys.AIR);
            temple.set(10, 5, z, BlockTypeKeys.AIR);
            temple.set(0, 6, z, stone.get());
            temple.set(11, 6, z, stone.get());
        }
        for (final int x : new int[]{2, 4, 7, 9}) {
            temple.fill(x, 4, 0, x, 5, 0, stone);
            temple.fill(x, 4, DEPTH - 1, x, 5, DEPTH - 1, stone);
        }
        for (int z = 2; z <= 12; z += 2) {
            temple.fill(0, 4, z, 0, 5, z, stone);
            temple.fill(WIDTH - 1, 4, z, WIDTH - 1, 5, z, stone);
        }
        temple.set(4, 4, 9, BlockTypeKeys.COBBLESTONE_STAIRS, Map.of("facing", "east"));
        temple.fill(5, 4, 9, 6, 4, 9, stone);
        temple.set(7, 4, 9, BlockTypeKeys.COBBLESTONE_STAIRS, Map.of("facing", "west"));

        temple.fill(1, 6, 1, 10, 6, 13, stone);
        temple.fill(4, 6, 5, 7, 6, 9, BlockTypeKeys.AIR);
        temple.fill(5, 6, DEPTH - 1, 6, 6, DEPTH - 1, stone);
    }

    /**
     * Builds the room on the roof, its own roof and the pillars at the corners.
     */
    private static void roof(final TemplateBuilder temple, final Supplier<TypedKey<BlockType>> stone) {
        temple.fill(3, 7, 3, 8, 7, 11, stone);
        temple.fill(5, 7, 6, 6, 7, 8, BlockTypeKeys.AIR);
        temple.fill(4, 8, 4, 7, 8, 10, stone);
        for (final int x : new int[]{2, 9}) {
            for (final int z : new int[]{2, 12}) {
                temple.fill(x, 7, z, x, 9, z, stone);
            }
        }
        for (final int x : new int[]{4, 7}) {
            for (final int z : new int[]{4, 10}) {
                temple.set(x, 9, z, stone.get());
            }
        }
        temple.fill(5, 9, 6, 6, 9, 6, BlockTypeKeys.COBBLESTONE_STAIRS, Map.of("facing", "south"));
        temple.fill(5, 9, 7, 6, 9, 7, stone);
        temple.fill(5, 9, 8, 6, 9, 8, BlockTypeKeys.COBBLESTONE_STAIRS, Map.of("facing", "north"));
    }
}
