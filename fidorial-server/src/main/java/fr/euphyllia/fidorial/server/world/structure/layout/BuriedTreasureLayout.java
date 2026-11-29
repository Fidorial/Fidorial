package fr.euphyllia.fidorial.server.world.structure.layout;

import fr.euphyllia.fidorial.server.world.chunk.BlockState;
import fr.euphyllia.fidorial.server.world.structure.StructureBlocks;
import fr.euphyllia.fidorial.server.world.structure.math.Box;
import fr.euphyllia.fidorial.server.world.structure.math.Direction;
import fr.euphyllia.fidorial.server.world.structure.place.BlockTarget;
import fr.euphyllia.fidorial.server.world.structure.worldgen.TerrainView;
import fr.fidorial.registry.TypedKey;
import fr.fidorial.registry.keys.BlockTypeKeys;
import fr.fidorial.world.block.BlockType;
import net.kyori.adventure.key.Key;
import net.kyori.adventure.nbt.CompoundBinaryTag;
import org.jspecify.annotations.Nullable;

import java.util.List;
import java.util.Map;
import java.util.Set;

/**
 * {@code minecraft:buried_treasure}: a chest buried in the sand of a beach, at block 9, 9 of its chunk, on the first
 * stone found going down from the ocean floor. The air and water around it are filled so that it stays buried.
 */
public final class BuriedTreasureLayout implements StructureLayout {

    private static final int OFFSET = 9;
    private static final Key LOOT = Key.key("chests/buried_treasure");
    /**
     * The blocks the chest rests on: the sandstone under the sand of beaches, or the stone under the sea floor.
     */
    private static final Set<TypedKey<BlockType>> RESTS_ON = Set.of(BlockTypeKeys.SANDSTONE, BlockTypeKeys.STONE,
            BlockTypeKeys.ANDESITE, BlockTypeKeys.GRANITE, BlockTypeKeys.DIORITE);

    @Override
    public @Nullable Plan plan(final LayoutContext context, final int chunkX, final int chunkZ) {
        final int x = (chunkX << 4) + OFFSET;
        final int z = (chunkZ << 4) + OFFSET;
        final int middleX = (chunkX << 4) + Buildings.MIDDLE;
        final int middleZ = (chunkZ << 4) + Buildings.MIDDLE;
        final TerrainView terrain = context.terrain();
        // the biome is read on the ocean floor at the middle of the chunk
        if (!context.mayStandAt(middleX, middleZ)
                || !context.accepts(middleX, terrain.oceanFloor(middleX, middleZ) - 1, middleZ)) {
            return null;
        }
        final TerrainView.Column column = terrain.column(x, z);
        int chestY = Integer.MIN_VALUE;
        for (int y = terrain.oceanFloor(x, z); y > terrain.minY(); y--) {
            if (RESTS_ON.contains(column.get(y - 1).name())) {
                chestY = y;
                break;
            }
        }
        if (chestY == Integer.MIN_VALUE) {
            return null;
        }
        final BlockState chest = StructureBlocks.resolve(context.validator(), BlockTypeKeys.CHEST, Map.of());
        final BlockState sand = StructureBlocks.resolve(context.validator(), BlockTypeKeys.SAND, Map.of());
        if (chest == null || sand == null) {
            return null;
        }
        final CompoundBinaryTag loot = Markers.lootData(LOOT, context.random());
        final int y = chestY;
        final Box box = new Box(x - 1, y - 1, z - 1, x + 1, y + 1, z + 1);
        return new Plan(x, y, z, List.of(new DecorationPiece(box, (target, view) -> {
            if (!target.contains(x, y, z)) {
                return;
            }
            final BlockState here = target.get(x, y, z);
            final BlockState base = target.get(x, y - 1, z);
            final BlockState cover = open(here) ? sand : here;
            for (final Direction side : Direction.values()) {
                final int sideX = x + side.stepX();
                final int sideY = y + side.stepY();
                final int sideZ = z + side.stepZ();
                if (!target.contains(sideX, sideY, sideZ) || !open(target.get(sideX, sideY, sideZ))) {
                    continue;
                }
                // over a hole the side gets the stone the chest rests on, which holds, rather than sand
                final boolean hanging = side != Direction.UP && below(target, sideX, sideY, sideZ);
                target.set(sideX, sideY, sideZ, hanging ? base : cover, null);
            }
            target.set(x, y, z, chest, loot);
        })));
    }

    private static boolean open(final BlockState state) {
        return state.isAir() || state.isFluid();
    }

    private static boolean below(final BlockTarget target, final int x, final int y, final int z) {
        return target.contains(x, y - 1, z) && open(target.get(x, y - 1, z));
    }
}
