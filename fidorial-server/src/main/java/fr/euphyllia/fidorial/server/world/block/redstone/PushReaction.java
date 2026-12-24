package fr.euphyllia.fidorial.server.world.block.redstone;

import fr.euphyllia.fidorial.server.world.block.BlockCollision;
import fr.euphyllia.fidorial.server.world.block.BlockMining;
import fr.euphyllia.fidorial.server.world.chunk.BlockState;
import fr.fidorial.registry.TypedKey;
import fr.fidorial.registry.keys.BlockTypeKeys;
import fr.fidorial.world.block.BlockData;
import fr.fidorial.world.block.BlockType;
import fr.fidorial.world.block.data.type.Piston;

import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

/// What a piston does with a block in the way.
///
/// The page names most of the blocks that never move or that break. For the others, each kind of block was
/// put in front of a piston of the game: the client works out what a piston does on its own, and the two sides
/// have to agree. What came out of it is that a block holding data of its own never moves, so that it is never
/// lost, but for a few that break; that plants, and what nothing bumps into, break; and that the rest
/// moves.
///
/// Source: the limitations of [Piston](https://minecraft.wiki/w/Piston).
enum PushReaction {

    /// It moves, and slime and honey blocks carry it along.
    MOVES,

    /// It moves when something pushes it, but is neither pulled nor carried along.
    PUSHED_ONLY,

    /// It breaks, and gives what it gives when broken by hand.
    BREAKS,

    /// It never moves.
    STAYS;

    /// The blocks that never move, other than those holding data and those nothing breaks.
    private static final Set<TypedKey<BlockType>> IMMOVABLE = Set.of(
            BlockTypeKeys.ANVIL, BlockTypeKeys.CHIPPED_ANVIL, BlockTypeKeys.DAMAGED_ANVIL, BlockTypeKeys.CRYING_OBSIDIAN,
            BlockTypeKeys.GRINDSTONE, BlockTypeKeys.LODESTONE, BlockTypeKeys.OBSIDIAN, BlockTypeKeys.PISTON_HEAD,
            BlockTypeKeys.REINFORCED_DEEPSLATE, BlockTypeKeys.RESPAWN_ANCHOR);

    /// The blocks that break, other than those nothing bumps into.
    private static final Set<TypedKey<BlockType>> FRAGILE = Set.of(
            BlockTypeKeys.WATER, BlockTypeKeys.LAVA, BlockTypeKeys.BUBBLE_COLUMN, BlockTypeKeys.STRUCTURE_VOID,
            BlockTypeKeys.DRAGON_EGG, BlockTypeKeys.SCAFFOLDING, BlockTypeKeys.SUSPICIOUS_SAND, BlockTypeKeys.SUSPICIOUS_GRAVEL,
            BlockTypeKeys.REPEATER, BlockTypeKeys.COMPARATOR, BlockTypeKeys.BELL, BlockTypeKeys.DECORATED_POT,
            BlockTypeKeys.FLOWER_POT, BlockTypeKeys.CAKE, BlockTypeKeys.LADDER, BlockTypeKeys.COCOA, BlockTypeKeys.BAMBOO,
            BlockTypeKeys.CACTUS, BlockTypeKeys.CHORUS_PLANT, BlockTypeKeys.CHORUS_FLOWER, BlockTypeKeys.SEA_PICKLE,
            BlockTypeKeys.TURTLE_EGG, BlockTypeKeys.LILY_PAD, BlockTypeKeys.BIG_DRIPLEAF, BlockTypeKeys.AZALEA,
            BlockTypeKeys.FLOWERING_AZALEA, BlockTypeKeys.PITCHER_CROP, BlockTypeKeys.MELON, BlockTypeKeys.PUMPKIN,
            BlockTypeKeys.CARVED_PUMPKIN, BlockTypeKeys.JACK_O_LANTERN, BlockTypeKeys.POINTED_DRIPSTONE, BlockTypeKeys.ICICLE,
            BlockTypeKeys.SULFUR_SPIKE, BlockTypeKeys.BUDDING_AMETHYST, BlockTypeKeys.AMETHYST_CLUSTER, BlockTypeKeys.ICE_CRYSTAL,
            BlockTypeKeys.SHELF_MUSHROOM, BlockTypeKeys.LANTERN, BlockTypeKeys.SOUL_LANTERN);

    /// The end of the names of the blocks of a kind that breaks.
    private static final List<String> FRAGILE_KINDS = List.of(
            "_door", "_bed", "_head", "_skull", "candle", "_cake", "copper_lantern", "shulker_box", "_bud", "_leaves", "moss_block",
            "moss_carpet", "copper_golem_statue");

    /// The end of the names of the blocks of a kind that moves, although nothing bumps into them.
    private static final List<String> LIGHT_KINDS = List.of("rail", "powder_snow");

    private static final Map<TypedKey<BlockType>, PushReaction> REACTIONS = new ConcurrentHashMap<>();

    /// {@return what a piston does with a block}
    static PushReaction of(final BlockData state) {
        return state instanceof final Piston piston && piston.isExtended()
                ? STAYS
                : REACTIONS.computeIfAbsent(state.key(), PushReaction::ofType);
    }

    private static PushReaction ofType(final TypedKey<BlockType> block) {
        final BlockState state = BlockState.defaultOf(block);
        final String name = block.key().value();
        if (IMMOVABLE.contains(block)) {
            return STAYS;
        }
        if (FRAGILE.contains(block) || name.startsWith("potted_") || isOneOf(name, FRAGILE_KINDS)) {
            return BREAKS;
        }
        if (BlockMining.hardness(block) < 0.0f || state.blockEntityType() != null) {
            return STAYS;
        }
        if (name.endsWith("_glazed_terracotta")) {
            return PUSHED_ONLY;
        }
        final boolean light = isOneOf(name, LIGHT_KINDS) || name.startsWith("dead_") && name.contains("_coral");
        return BlockCollision.shape(state).isEmpty() && !light ? BREAKS : MOVES;
    }

    private static boolean isOneOf(final String name, final List<String> kinds) {
        return kinds.stream().anyMatch(name::endsWith);
    }

    /// {@return {@code true} if a block carries along what touches it}: a slime or honey block
    static boolean isSticky(final BlockData state) {
        return state.key().equals(BlockTypeKeys.SLIME_BLOCK) || state.key().equals(BlockTypeKeys.HONEY_BLOCK);
    }

    /// {@return {@code true} if a sticky block carries along a block touching it}: slime and honey slide along
    /// each other
    static boolean carries(final BlockData sticky, final BlockData beside) {
        return of(beside) == MOVES && (!isSticky(beside) || beside.key().equals(sticky.key()));
    }
}
