package fr.euphyllia.fidorial.server.world.light;

import fr.fidorial.world.light.LightType;
import org.jspecify.annotations.Nullable;

import java.util.Arrays;

public class ChunkLightData {
    public static final int SECTION_BYTES = 2048;
    public static final byte[] FULL_LIGHT = fullLight();

    private final int minY;
    private final int height;
    private final int minSectionY;
    private final int sectionCount;

    private final byte[] @Nullable [] blockLight;
    private final byte[] @Nullable [] skyLight;

    private final int[] heightmap;
    private int skyFullFromY = Integer.MAX_VALUE;

    /**
     * The sections whose light changed since the last light update sent for this chunk: light
     * workers mark them, {@link LightBroadcaster} takes them, so that a light update carries only
     * those sections, as in vanilla, instead of the whole column.
     */
    private final SectionMask blockChanges;
    private final SectionMask skyChanges;

    public ChunkLightData(final int minY, final int height) {
        this.minY = minY;
        this.height = height;
        this.minSectionY = minY >> 4;
        this.sectionCount = height >> 4;
        this.blockLight = new byte[sectionCount][];
        this.skyLight = new byte[sectionCount][];
        this.heightmap = new int[256];
        Arrays.fill(this.heightmap, minY + height);
        this.blockChanges = new SectionMask(sectionCount);
        this.skyChanges = new SectionMask(sectionCount);
    }

    public int minY() {
        return minY;
    }

    private static int nibbleIndex(final int localX, final int localY, final int localZ) {
        return (localY << 8) | (localZ << 4) | localX;
    }

    private byte[] @Nullable [] layer(final LightType type) {
        return type == LightType.BLOCK ? blockLight : skyLight;
    }

    private SectionMask changes(final LightType type) {
        return type == LightType.BLOCK ? blockChanges : skyChanges;
    }

    private int sectionIndexForY(final int worldY) {
        return (worldY >> 4) - minSectionY;
    }

    public int topOpaqueY(final int localX, final int localZ) {
        return heightmap[(localZ & 15) << 4 | (localX & 15)];
    }

    public void setTopOpaqueY(final int localX, final int localZ, final int y) {
        final int index = (localZ & 15) << 4 | (localX & 15);
        final int previous = heightmap[index];
        if (previous == y) {
            return;
        }
        heightmap[index] = y;
        // the sky light the client sees changes between the old top and the new one
        skyChanges.markRange(
                sectionIndexForY(Math.min(previous, y) + 1), sectionIndexForY(Math.max(previous, y)));
    }

    /**
     * Gives the lowest and the highest tops of the opaque blocks among the columns of this chunk.
     *
     * @return the tops
     */
    public ColumnTops columnTops() {
        int lowest = Integer.MAX_VALUE;
        int highest = Integer.MIN_VALUE;
        for (final int top : heightmap) {
            lowest = Math.min(lowest, top);
            highest = Math.max(highest, top);
        }
        return new ColumnTops(lowest, highest);
    }

    public int get(final LightType type, final int localX, final int worldY, final int localZ) {
        if (type == LightType.SKY) {
            final int top = topOpaqueY(localX & 15, localZ & 15);
            if (worldY > top) {
                return 15;
            }
        }
        final int section = sectionIndexForY(worldY);
        if (section < 0 || section >= sectionCount) {
            return 0;
        }
        final byte[] @Nullable [] layerType = layer(type);
        final byte[] data = layerType[section];
        if (data == null) {
            return 0;
        }
        final int index = nibbleIndex(localX & 15, worldY & 15, localZ & 15);
        final int b = data[index >> 1] & 0xFF;
        return (index & 1) == 0 ? (b & 0x0F) : (b >> 4);
    }

    public void set(final LightType type, final int localX, final int worldY, final int localZ, final int level) {
        final int section = sectionIndexForY(worldY);
        if (section < 0 || section >= sectionCount) {
            return;
        }
        final byte[] @Nullable [] layerType = layer(type);
        byte[] data = layerType[section];
        if (data == null) {
            if (level == 0) {
                return;
            }
            data = new byte[SECTION_BYTES];
            layerType[section] = data;
        }

        final int index = nibbleIndex(localX & 15, worldY & 15, localZ & 15);
        final int byteIndex = index >> 1;
        final int current = data[byteIndex] & 0xFF;
        final int clamped = level & 0x0F;
        final int updated = (index & 1) == 0
                ? (current & 0xF0) | clamped
                : (current & 0x0F) | (clamped << 4);
        if (updated == current) {
            return;
        }
        data[byteIndex] = (byte) updated;
        changes(type).mark(section);
    }

    public byte @Nullable [] sectionArray(final LightType type, final int sectionIndex) {
        if (sectionIndex < 0 || sectionIndex >= sectionCount) {
            return null;
        }
        final byte[] @Nullable [] layerType = layer(type);
        return layerType[sectionIndex];
    }

    public void setSectionArray(final LightType type, final int sectionIndex, final byte @Nullable [] data) {
        if (sectionIndex < 0 || sectionIndex >= sectionCount) {
            return;
        }
        final byte[] @Nullable [] layerType = layer(type);
        if (data == null) {
            layerType[sectionIndex] = null;
        } else if (data.length == SECTION_BYTES) {
            layerType[sectionIndex] = data;
        } else {
            return;
        }
        changes(type).mark(sectionIndex);
    }

    public int skyFullFromY() {
        return skyFullFromY;
    }

    public void setSkyFullFromY(final int worldY) {
        this.skyFullFromY = worldY;
    }

    public int[] heightmapSnapshot() {
        return heightmap.clone();
    }

    public void restoreHeightmap(final int[] values) {
        if (values.length == heightmap.length) {
            System.arraycopy(values, 0, heightmap, 0, heightmap.length);
            skyChanges.markAll();
        }
    }

    /**
     * Gives the sky light the client is to see in a section: full above the top of each column,
     * stored below it.
     *
     * @param sectionIndex the section, counted from the bottom of the world
     * @param tops         {@link #columnTops()}, worked out once for all the sections of a packet
     * @return the light of the section, or {@code null} if it is dark
     */
    public byte @Nullable [] materializeSkySection(final int sectionIndex, final ColumnTops tops) {
        if (sectionIndex < 0 || sectionIndex >= sectionCount) return null;
        final byte[] stored = skyLight[sectionIndex];
        final int sectionBottomY = (minSectionY + sectionIndex) << 4;

        if (sectionBottomY > tops.highest()) {
            return FULL_LIGHT; // whole section above every column
        }
        if (sectionBottomY + 15 <= tops.lowest()) {
            return stored == null || isAllZero(stored) ? null : stored; // nothing above any column's top in this section
        }

        // the stored light below the tops, then full light above them: some column has its top
        // under this section's last layer, so the section is never dark here
        final byte[] out = stored != null ? stored.clone() : new byte[SECTION_BYTES];
        for (int lz = 0; lz < 16; lz++) {
            for (int lx = 0; lx < 16; lx++) {
                final int top = topOpaqueY(lx, lz);
                for (int ly = Math.max(0, top - sectionBottomY + 1); ly < 16; ly++) {
                    final int idx = nibbleIndex(lx, ly, lz);
                    out[idx >> 1] |= (byte) ((idx & 1) == 0 ? 0x0F : 0xF0);
                }
            }
        }
        return out;
    }

    public void clear() {
        for (int i = 0; i < sectionCount; i++) {
            blockLight[i] = null;
            skyLight[i] = null;
        }
        Arrays.fill(heightmap, minY + height);
        skyFullFromY = Integer.MAX_VALUE;
        blockChanges.markAll();
        skyChanges.markAll();
    }

    /**
     * Takes the sections whose light changed since the last call.
     *
     * @return the sections that changed
     */
    public LightChanges takeChanges() {
        return new LightChanges(skyChanges.take(), blockChanges.take());
    }

    private static byte[] fullLight() {
        final byte[] full = new byte[ChunkLightData.SECTION_BYTES];
        Arrays.fill(full, (byte) 0xFF);
        return full;
    }

    public static boolean isAllZero(final byte[] a) {
        for (final byte b : a) if (b != 0) return false;
        return true;
    }

    /**
     * The lowest and the highest tops of the opaque blocks among the columns of a chunk.
     *
     * @param lowest  the lowest top
     * @param highest the highest top
     */
    public record ColumnTops(int lowest, int highest) {
    }
}
