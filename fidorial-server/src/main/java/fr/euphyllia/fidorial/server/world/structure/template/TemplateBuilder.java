package fr.euphyllia.fidorial.server.world.structure.template;

import fr.euphyllia.fidorial.server.world.chunk.BlockState;
import fr.euphyllia.fidorial.server.world.structure.BlockValidator;
import fr.euphyllia.fidorial.server.world.structure.StructureBlocks;
import fr.fidorial.registry.TypedKey;
import fr.fidorial.world.block.BlockType;
import net.kyori.adventure.key.Key;
import net.kyori.adventure.nbt.CompoundBinaryTag;
import org.jspecify.annotations.Nullable;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.function.Supplier;

/**
 * Draws a template in code, for the structure types whose buildings no data pack provides: a desert pyramid, a
 * jungle temple, a swamp hut. The template is then placed as any other, turned with its blocks.
 *
 * <p>The builder works in the coordinates of the building, which may be negative, between the bounds it is given.
 * Blocks are given by their key with the properties they differ from their default by; a cell never set is left
 * out of the template, so the terrain stays there, while air set on purpose clears it. A later block replaces an
 * earlier one.</p>
 */
public final class TemplateBuilder {

    private final Key key;
    private final BlockValidator validator;
    private final int minX;
    private final int minY;
    private final int minZ;
    private final int sizeX;
    private final int sizeY;
    private final int sizeZ;
    private final @Nullable BlockState[] blocks;
    private final @Nullable CompoundBinaryTag[] data;
    private final Map<Block, BlockState> resolved = new HashMap<>();

    /**
     * @param key       the name of the template, for the logs
     * @param validator resolves the blocks
     */
    public TemplateBuilder(final Key key, final BlockValidator validator, final int minX, final int minY,
                           final int minZ, final int maxX, final int maxY, final int maxZ) {
        this.key = key;
        this.validator = validator;
        this.minX = minX;
        this.minY = minY;
        this.minZ = minZ;
        this.sizeX = maxX - minX + 1;
        this.sizeY = maxY - minY + 1;
        this.sizeZ = maxZ - minZ + 1;
        this.blocks = new BlockState[sizeX * sizeY * sizeZ];
        this.data = new CompoundBinaryTag[blocks.length];
    }

    /**
     * {@return the lowest x of the building}: its cell becomes the corner of the template
     */
    public int minX() {
        return minX;
    }

    public int minY() {
        return minY;
    }

    public int minZ() {
        return minZ;
    }

    public void set(final int x, final int y, final int z, final TypedKey<BlockType> block) {
        set(x, y, z, block, Map.of(), null);
    }

    public void set(final int x, final int y, final int z, final TypedKey<BlockType> block,
                    final Map<String, String> properties) {
        set(x, y, z, block, properties, null);
    }

    /**
     * Sets a block with its block entity, a chest with its loot table for example.
     */
    public void set(final int x, final int y, final int z, final TypedKey<BlockType> block,
                    final Map<String, String> properties, final @Nullable CompoundBinaryTag nbt) {
        final int index = index(x, y, z);
        blocks[index] = state(block, properties);
        data[index] = nbt;
    }

    /**
     * Fills a box, its corners given in any order.
     */
    public void fill(final int x1, final int y1, final int z1, final int x2, final int y2, final int z2,
                     final TypedKey<BlockType> block) {
        fill(x1, y1, z1, x2, y2, z2, block, Map.of());
    }

    public void fill(final int x1, final int y1, final int z1, final int x2, final int y2, final int z2,
                     final TypedKey<BlockType> block, final Map<String, String> properties) {
        final BlockState state = state(block, properties);
        for (int y = Math.min(y1, y2); y <= Math.max(y1, y2); y++) {
            for (int x = Math.min(x1, x2); x <= Math.max(x1, x2); x++) {
                for (int z = Math.min(z1, z2); z <= Math.max(z1, z2); z++) {
                    final int index = index(x, y, z);
                    blocks[index] = state;
                    data[index] = null;
                }
            }
        }
    }

    /**
     * Fills a box with a block picked for each cell, such as cobblestone some of which is mossy.
     */
    public void fill(final int x1, final int y1, final int z1, final int x2, final int y2, final int z2,
                     final Supplier<TypedKey<BlockType>> block) {
        for (int y = Math.min(y1, y2); y <= Math.max(y1, y2); y++) {
            for (int x = Math.min(x1, x2); x <= Math.max(x1, x2); x++) {
                for (int z = Math.min(z1, z2); z <= Math.max(z1, z2); z++) {
                    set(x, y, z, block.get());
                }
            }
        }
    }

    /**
     * Builds the four walls around a box, from its lowest to its highest layer, leaving its inside as it is.
     */
    public void walls(final int x1, final int y1, final int z1, final int x2, final int y2, final int z2,
                      final TypedKey<BlockType> block) {
        walls(x1, y1, z1, x2, y2, z2, () -> block);
    }

    /**
     * Builds the four walls around a box with a block picked for each cell.
     */
    public void walls(final int x1, final int y1, final int z1, final int x2, final int y2, final int z2,
                      final Supplier<TypedKey<BlockType>> block) {
        final int lowX = Math.min(x1, x2);
        final int highX = Math.max(x1, x2);
        final int lowZ = Math.min(z1, z2);
        final int highZ = Math.max(z1, z2);
        fill(lowX, y1, lowZ, highX, y2, lowZ, block);
        fill(lowX, y1, highZ, highX, y2, highZ, block);
        fill(lowX, y1, lowZ + 1, lowX, y2, highZ - 1, block);
        fill(highX, y1, lowZ + 1, highX, y2, highZ - 1, block);
    }

    /**
     * {@return whether a cell holds a block, whatever its properties}
     */
    public boolean is(final int x, final int y, final int z, final TypedKey<BlockType> block) {
        final BlockState state = blocks[index(x, y, z)];
        return state != null && state.name().equals(block);
    }

    public StructureTemplateImpl build() {
        final List<BlockState> palette = new ArrayList<>();
        final Map<BlockState, Integer> paletteIndex = new HashMap<>();
        int count = 0;
        for (final BlockState state : blocks) {
            count += state == null ? 0 : 1;
        }
        final int[] xs = new int[count];
        final int[] ys = new int[count];
        final int[] zs = new int[count];
        final int[] states = new int[count];
        final @Nullable CompoundBinaryTag[] nbt = new CompoundBinaryTag[count];
        int kept = 0;
        for (int index = 0; index < blocks.length; index++) {
            final BlockState state = blocks[index];
            if (state == null) {
                continue;
            }
            xs[kept] = index % sizeX;
            zs[kept] = (index / sizeX) % sizeZ;
            ys[kept] = index / (sizeX * sizeZ);
            states[kept] = paletteIndex.computeIfAbsent(state, added -> {
                palette.add(added);
                return palette.size() - 1;
            });
            nbt[kept] = data[index];
            kept++;
        }
        final @Nullable BlockState[][] palettes = {palette.toArray(BlockState[]::new)};
        return new StructureTemplateImpl(key, sizeX, sizeY, sizeZ, palettes, xs, ys, zs, states, nbt, List.of(),
                List.of(), List.of());
    }

    private int index(final int x, final int y, final int z) {
        final int dx = x - minX;
        final int dy = y - minY;
        final int dz = z - minZ;
        if (dx < 0 || dy < 0 || dz < 0 || dx >= sizeX || dy >= sizeY || dz >= sizeZ) {
            throw new IndexOutOfBoundsException("Block " + x + ", " + y + ", " + z + " is outside of "
                    + key.asString());
        }
        return (dy * sizeZ + dz) * sizeX + dx;
    }

    private BlockState state(final TypedKey<BlockType> block, final Map<String, String> properties) {
        return resolved.computeIfAbsent(new Block(block, properties), wanted -> {
            final BlockState state = StructureBlocks.resolve(validator, wanted.type(), wanted.properties());
            if (state == null) {
                throw new IllegalArgumentException("Unknown block " + wanted.type().key().asString() + " in "
                        + key.asString());
            }
            return state;
        });
    }

    /**
     * A block and the properties it is wanted with, as the builder caches what they resolve to.
     */
    private record Block(TypedKey<BlockType> type, Map<String, String> properties) {
    }
}
