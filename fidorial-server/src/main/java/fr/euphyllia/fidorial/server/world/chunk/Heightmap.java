package fr.euphyllia.fidorial.server.world.chunk;

import fr.euphyllia.fidorial.server.codecs.CommonCodecs;
import fr.euphyllia.fidorial.server.codecs.networking.CommonNetworkCodecs.PrimitiveCodecs;
import fr.euphyllia.fidorial.server.codecs.uniform.UniformCodec;
import fr.fidorial.registry.keys.BlockTypeTagKeys;

import java.util.Arrays;
import java.util.List;
import java.util.Locale;
import java.util.function.Predicate;

/// The constants are declared in protocol order.
// https://minecraft.wiki/w/Heightmap
public enum Heightmap {
    WORLD_SURFACE_WG(false, true, state -> !state.isAir()),
    WORLD_SURFACE(true, false, state -> !state.isAir()),
    OCEAN_FLOOR_WG(false, true, state -> state.isTagged(BlockTypeTagKeys.BLOCKS_MOTION_IN_HEIGHTMAP)),
    OCEAN_FLOOR(false, false, state -> state.isTagged(BlockTypeTagKeys.BLOCKS_MOTION_IN_HEIGHTMAP)),
    MOTION_BLOCKING(true, false, state -> state.isFluid() || state.isTagged(BlockTypeTagKeys.BLOCKS_MOTION_IN_HEIGHTMAP)),
    MOTION_BLOCKING_NO_LEAVES(true, false, state -> state.isFluid() || state.isTagged(BlockTypeTagKeys.BLOCKS_MOTION_IN_HEIGHTMAP_NO_LEAVES));

    public static final UniformCodec<Heightmap> CODEC = UniformCodec.of(
            CommonCodecs.byId(values(), Heightmap::name, "heightmap"), PrimitiveCodecs.enumByOrdinal(Heightmap.class));

    public static final List<Heightmap> SENT_TO_CLIENTS = Arrays.stream(values()).filter(Heightmap::sentToClients).toList();

    private final boolean sentToClients;
    private final boolean generationOnly;
    private final Predicate<BlockState> occupies;

    Heightmap(final boolean sentToClients, final boolean generationOnly, final Predicate<BlockState> occupies) {
        this.sentToClients = sentToClients;
        this.generationOnly = generationOnly;
        this.occupies = occupies;
    }

    public boolean sentToClients() {
        return sentToClients;
    }

    /// Whether this heightmap is dropped once the chunk is fully generated.
    public boolean generationOnly() {
        return generationOnly;
    }

    /// Whether a block counts as the top of its column.
    public Predicate<BlockState> occupies() {
        return occupies;
    }

    public boolean ignoresFluids() {
        return this == OCEAN_FLOOR_WG || this == OCEAN_FLOOR;
    }

    public static Heightmap byName(final String name) {
        return valueOf(name.strip().toUpperCase(Locale.ROOT));
    }

    public static Heightmap byName(final String name, final Heightmap fallback) {
        try {
            return byName(name);
        } catch (final IllegalArgumentException _) {
            return fallback;
        }
    }
}
