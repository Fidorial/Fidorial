package fr.euphyllia.fidorial.server.world.structure.gen;

import fr.euphyllia.fidorial.server.registry.data.BlockStateLightProperties;
import fr.euphyllia.fidorial.server.world.chunk.BlockState;
import fr.fidorial.registry.TagKey;
import fr.fidorial.registry.TypedKey;
import fr.fidorial.registry.keys.BlockTypeKeys;
import fr.fidorial.registry.keys.BlockTypeTagKeys;
import fr.fidorial.world.block.BlockType;

import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

public final class TerrainClassifier {

    public static final byte IGNORED = 0;
    public static final byte FLUID = 1;
    public static final byte GROUND = 2;

    /**
     * The fluids, what lives in them and the ice they freeze into, which count as water: a structure does not stand
     * on them. The corals count dead or alive.
     */
    private static final Set<TypedKey<BlockType>> FLUIDS = Set.of(BlockTypeKeys.WATER, BlockTypeKeys.LAVA,
            BlockTypeKeys.BUBBLE_COLUMN, BlockTypeKeys.KELP, BlockTypeKeys.KELP_PLANT, BlockTypeKeys.SEAGRASS,
            BlockTypeKeys.TALL_SEAGRASS, BlockTypeKeys.SEA_PICKLE, BlockTypeKeys.ICE, BlockTypeKeys.PACKED_ICE,
            BlockTypeKeys.BLUE_ICE, BlockTypeKeys.FROSTED_ICE, BlockTypeKeys.DEAD_TUBE_CORAL_BLOCK,
            BlockTypeKeys.DEAD_BRAIN_CORAL_BLOCK, BlockTypeKeys.DEAD_BUBBLE_CORAL_BLOCK,
            BlockTypeKeys.DEAD_FIRE_CORAL_BLOCK, BlockTypeKeys.DEAD_HORN_CORAL_BLOCK);
    private static final List<TagKey<BlockType>> FLUID_TAGS = List.of(BlockTypeTagKeys.CORAL_BLOCKS,
            BlockTypeTagKeys.CORALS, BlockTypeTagKeys.WALL_CORALS);
    /**
     * Blocks lower than a full block that are ground all the same.
     */
    private static final Set<TypedKey<BlockType>> SOFT_GROUND = Set.of(BlockTypeKeys.DIRT_PATH, BlockTypeKeys.FARMLAND,
            BlockTypeKeys.MUD, BlockTypeKeys.SOUL_SAND);
    /**
     * Blocks that grow on the ground rather than being part of it, with the logs of the trees.
     */
    private static final Set<TypedKey<BlockType>> PLANTS = Set.of(BlockTypeKeys.MUSHROOM_STEM,
            BlockTypeKeys.BROWN_MUSHROOM_BLOCK, BlockTypeKeys.RED_MUSHROOM_BLOCK, BlockTypeKeys.PUMPKIN,
            BlockTypeKeys.CARVED_PUMPKIN, BlockTypeKeys.JACK_O_LANTERN, BlockTypeKeys.MELON, BlockTypeKeys.BEE_NEST,
            BlockTypeKeys.MANGROVE_ROOTS, BlockTypeKeys.MUDDY_MANGROVE_ROOTS);

    private static final Map<BlockState, Byte> CACHE = new ConcurrentHashMap<>();

    private TerrainClassifier() {
    }

    public static byte classify(final BlockState state) {
        if (state.isAir()) {
            return IGNORED;
        }
        final Byte cached = CACHE.get(state);
        if (cached != null) {
            return cached;
        }
        final byte computed = compute(state);
        CACHE.put(state, computed);
        return computed;
    }

    public static boolean isGround(final BlockState state) {
        return classify(state) == GROUND;
    }

    private static byte compute(final BlockState state) {
        final TypedKey<BlockType> block = state.name();
        if (FLUIDS.contains(block) || isTagged(state, FLUID_TAGS)) {
            return FLUID;
        }
        if (SOFT_GROUND.contains(block)) {
            return GROUND;
        }
        if (PLANTS.contains(block) || state.isTagged(BlockTypeTagKeys.LOGS)) {
            return IGNORED;
        }
        if (BlockStateLightProperties.opacity(block) < 15) {
            return state.isWaterlogged() ? FLUID : IGNORED;
        }
        return GROUND;
    }

    private static boolean isTagged(final BlockState state, final List<TagKey<BlockType>> tags) {
        for (final TagKey<BlockType> tag : tags) {
            if (state.isTagged(tag)) {
                return true;
            }
        }
        return false;
    }
}
