package fr.euphyllia.fidorial.server.world.block.redstone;

import fr.euphyllia.fidorial.server.world.chunk.BlockState;
import fr.fidorial.registry.TagKey;
import fr.fidorial.registry.TypedKey;
import fr.fidorial.registry.keys.BlockTypeKeys;
import fr.fidorial.registry.keys.BlockTypeTagKeys;
import fr.fidorial.world.block.BlockData;
import fr.fidorial.world.block.BlockType;
import fr.fidorial.world.block.property.NoteInstrument;
import org.jspecify.annotations.Nullable;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

/// The instrument a note block plays: the one of the block under it, or the voice of the mob head above it.
///
/// Source: [Note Block](https://minecraft.wiki/w/Note_Block), which names the instruments and some of
/// the blocks behind each. Which of them each other block gives was read out of the game: a note block was put by
/// hand on every block of the game, whose client shows the instrument before the server answers. A few
/// families came out of it: what a pickaxe breaks is a bass drum, what an axe breaks a bass, but for the blocks below,
/// which have an instrument of their own or are but a harp.
final class NoteInstruments {

    private static final Map<TypedKey<BlockType>, NoteInstrument> HEADS = Map.of(
            BlockTypeKeys.ZOMBIE_HEAD, NoteInstrument.ZOMBIE,
            BlockTypeKeys.SKELETON_SKULL, NoteInstrument.SKELETON,
            BlockTypeKeys.CREEPER_HEAD, NoteInstrument.CREEPER,
            BlockTypeKeys.DRAGON_HEAD, NoteInstrument.DRAGON,
            BlockTypeKeys.WITHER_SKELETON_SKULL, NoteInstrument.WITHER_SKELETON,
            BlockTypeKeys.PIGLIN_HEAD, NoteInstrument.PIGLIN,
            BlockTypeKeys.PLAYER_HEAD, NoteInstrument.CUSTOM_HEAD);

    /// The blocks whose instrument is not that of their family.
    private static final Map<TypedKey<BlockType>, NoteInstrument> OWN = own();

    /// The kinds of blocks that are a harp, whatever breaks them.
    private static final List<TagKey<BlockType>> HARP_KINDS = List.of(
            BlockTypeTagKeys.ANVIL, BlockTypeTagKeys.BARS, BlockTypeTagKeys.BUTTONS, BlockTypeTagKeys.CAULDRONS,
            BlockTypeTagKeys.CHAINS, BlockTypeTagKeys.COPPER_CHESTS, BlockTypeTagKeys.COPPER_GOLEM_STATUES,
            BlockTypeTagKeys.LANTERNS, BlockTypeTagKeys.LIGHTNING_RODS, BlockTypeTagKeys.RAILS, BlockTypeTagKeys.SHULKER_BOXES);

    /// The end of the names of the other blocks of copper that are a harp.
    private static final List<String> COPPER_HARPS = List.of("copper_door", "copper_trapdoor", "copper_grate", "copper_bulb");

    private NoteInstruments() {
        throw new UnsupportedOperationException("NoteInstruments cannot be instantiated.");
    }

    /// {@return the instrument of a note block}
    ///
    /// @param above the block above it, `null` if it is not known
    /// @param below the block under it, `null` if it is not known
    static NoteInstrument between(final @Nullable BlockData above, final @Nullable BlockData below) {
        final NoteInstrument head = above == null ? null : HEADS.get(above.key());
        if (head != null) {
            return head;
        }
        return below == null ? NoteInstrument.HARP : of(below);
    }

    /// {@return {@code true} for the voice of a head, which has no pitch and which a block above does not muffle}
    static boolean isHead(final NoteInstrument instrument) {
        return HEADS.containsValue(instrument);
    }

    private static NoteInstrument of(final BlockData below) {
        final NoteInstrument own = OWN.get(below.key());
        if (own != null) {
            return own;
        }
        final BlockState state = BlockState.of(below);
        final String name = below.key().key().value();
        if (state.isTagged(BlockTypeTagKeys.WOOL) || state.isTagged(BlockTypeTagKeys.WOOL_SLABS)
                || state.isTagged(BlockTypeTagKeys.WOOL_STAIRS)) {
            return NoteInstrument.GUITAR;
        }
        if (state.isTagged(BlockTypeTagKeys.SAND) || state.isTagged(BlockTypeTagKeys.CONCRETE_POWDERS)) {
            return NoteInstrument.SNARE;
        }
        if (name.endsWith("glass") || name.endsWith("glass_pane")) {
            return NoteInstrument.HAT;
        }
        if (name.contains("packed_ice")) {
            return NoteInstrument.CHIME;
        }
        if (isPlainCopper(name)) {
            return trumpet(name);
        }
        if (name.startsWith("infested_") || COPPER_HARPS.stream().anyMatch(name::endsWith)
                || HARP_KINDS.stream().anyMatch(state::isTagged)) {
            return NoteInstrument.HARP;
        }
        if (state.isTagged(BlockTypeTagKeys.MINEABLE_AXE)) {
            return NoteInstrument.BASS;
        }
        return state.isTagged(BlockTypeTagKeys.MINEABLE_PICKAXE) ? NoteInstrument.BASEDRUM : NoteInstrument.HARP;
    }

    /// {@return {@code true} for the building blocks of copper}: plain, cut and chiseled, waxed or not
    private static boolean isPlainCopper(final String name) {
        return name.endsWith("_copper") || name.endsWith("cut_copper_stairs") || name.endsWith("cut_copper_slab")
                || name.endsWith("copper_block") && !name.startsWith("raw_");
    }

    /// {@return the trumpet of a block of copper, duller as it oxidizes}
    private static NoteInstrument trumpet(final String name) {
        if (name.contains("exposed_")) {
            return NoteInstrument.TRUMPET_EXPOSED;
        }
        if (name.contains("weathered_")) {
            return NoteInstrument.TRUMPET_WEATHERED;
        }
        return name.contains("oxidized_") ? NoteInstrument.TRUMPET_OXIDIZED : NoteInstrument.TRUMPET;
    }

    private static Map<TypedKey<BlockType>, NoteInstrument> own() {
        final Map<TypedKey<BlockType>, NoteInstrument> own = new HashMap<>();
        own.put(BlockTypeKeys.CLAY, NoteInstrument.FLUTE);
        own.put(BlockTypeKeys.GOLD_BLOCK, NoteInstrument.BELL);
        own.put(BlockTypeKeys.BONE_BLOCK, NoteInstrument.XYLOPHONE);
        own.put(BlockTypeKeys.IRON_BLOCK, NoteInstrument.IRON_XYLOPHONE);
        own.put(BlockTypeKeys.SOUL_SAND, NoteInstrument.COW_BELL);
        own.put(BlockTypeKeys.PUMPKIN, NoteInstrument.DIDGERIDOO);
        own.put(BlockTypeKeys.EMERALD_BLOCK, NoteInstrument.BIT);
        own.put(BlockTypeKeys.HAY_BLOCK, NoteInstrument.BANJO);
        own.put(BlockTypeKeys.GLOWSTONE, NoteInstrument.PLING);
        putAll(own, NoteInstrument.CHIME, Set.of(BlockTypeKeys.BRITTLE_ICE, BlockTypeKeys.ICE_CRYSTAL, BlockTypeKeys.ICICLE));
        putAll(own, NoteInstrument.HAT, Set.of(BlockTypeKeys.BEACON, BlockTypeKeys.CONDUIT, BlockTypeKeys.SEA_LANTERN));
        putAll(own, NoteInstrument.SNARE, Set.of(BlockTypeKeys.GRAVEL, BlockTypeKeys.SUSPICIOUS_GRAVEL, BlockTypeKeys.HEAVY_CORE));
        putAll(own, NoteInstrument.BASEDRUM, Set.of(
                BlockTypeKeys.BEDROCK, BlockTypeKeys.CREAKING_HEART, BlockTypeKeys.END_PORTAL_FRAME, BlockTypeKeys.REINFORCED_DEEPSLATE,
                BlockTypeKeys.RESIN_BLOCK, BlockTypeKeys.TRIAL_SPAWNER, BlockTypeKeys.VAULT));
        putAll(own, NoteInstrument.HARP, Set.of(
                // broken with a pickaxe
                BlockTypeKeys.AMETHYST_BLOCK, BlockTypeKeys.BUDDING_AMETHYST, BlockTypeKeys.AMETHYST_CLUSTER,
                BlockTypeKeys.LARGE_AMETHYST_BUD, BlockTypeKeys.MEDIUM_AMETHYST_BUD, BlockTypeKeys.SMALL_AMETHYST_BUD,
                BlockTypeKeys.ANCIENT_DEBRIS, BlockTypeKeys.BELL, BlockTypeKeys.BLUE_ICE, BlockTypeKeys.BREWING_STAND,
                BlockTypeKeys.CHISELED_SOULSHALE, BlockTypeKeys.CRAFTER, BlockTypeKeys.DIAMOND_BLOCK, BlockTypeKeys.GRINDSTONE,
                BlockTypeKeys.HEAVY_WEIGHTED_PRESSURE_PLATE, BlockTypeKeys.HOPPER, BlockTypeKeys.ICE, BlockTypeKeys.IRON_DOOR,
                BlockTypeKeys.IRON_TRAPDOOR, BlockTypeKeys.LAPIS_BLOCK, BlockTypeKeys.LIGHT_WEIGHTED_PRESSURE_PLATE,
                BlockTypeKeys.LODESTONE, BlockTypeKeys.NETHERITE_BLOCK, BlockTypeKeys.PACKED_MUD, BlockTypeKeys.PISTON,
                BlockTypeKeys.PISTON_HEAD, BlockTypeKeys.REDSTONE_BLOCK, BlockTypeKeys.STICKY_PISTON,
                // broken with an axe
                BlockTypeKeys.BAMBOO, BlockTypeKeys.BIG_DRIPLEAF, BlockTypeKeys.BIG_DRIPLEAF_STEM, BlockTypeKeys.CARVED_PUMPKIN,
                BlockTypeKeys.CHORUS_FLOWER, BlockTypeKeys.CHORUS_PLANT, BlockTypeKeys.COCOA, BlockTypeKeys.GLOW_LICHEN,
                BlockTypeKeys.JACK_O_LANTERN, BlockTypeKeys.LADDER, BlockTypeKeys.MELON, BlockTypeKeys.VINE));
        return Map.copyOf(own);
    }

    private static void putAll(final Map<TypedKey<BlockType>, NoteInstrument> own, final NoteInstrument instrument,
                               final Set<TypedKey<BlockType>> blocks) {
        blocks.forEach(block -> own.put(block, instrument));
    }
}
