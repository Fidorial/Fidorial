package fr.euphyllia.fidorial.server.world.storage.datafixers.minecraft.V26_4_1.chunk;

import ca.spottedleaf.converter.DataConverter;
import ca.spottedleaf.converter.types.MapType;
import org.jspecify.annotations.Nullable;

public final class V5138 extends DataConverter<MapType, MapType> {

    public static final int TO_VERSION = 5138;

    private static final String HEIGHTMAPS = "Heightmaps";
    private static final String[] CLEARED = {
            "WORLD_SURFACE", "OCEAN_FLOOR", "MOTION_BLOCKING", "MOTION_BLOCKING_NO_LEAVES"
    };

    public V5138() {
        super(TO_VERSION);
    }

    @Override
    public @Nullable MapType convert(final @Nullable MapType chunk, final long sourceVersion, final long toVersion) {
        if (chunk == null) {
            return null;
        }
        final MapType heightmaps = chunk.getMap(HEIGHTMAPS, null);
        if (heightmaps == null) {
            return chunk;
        }
        for (final String heightmap : CLEARED) {
            heightmaps.remove(heightmap);
        }
        chunk.setMap(HEIGHTMAPS, heightmaps);
        return chunk;
    }
}
