package fr.euphyllia.fidorial.server.world.structure.processor;

import fr.euphyllia.fidorial.server.world.chunk.BlockState;
import fr.euphyllia.fidorial.server.world.chunk.Heightmap;
import fr.euphyllia.fidorial.server.world.generation.random.LegacyRandom;
import fr.euphyllia.fidorial.server.world.generation.random.Seeds;
import fr.euphyllia.fidorial.server.world.generation.value.IntSource;
import fr.euphyllia.fidorial.server.world.structure.BlockValidator;
import fr.euphyllia.fidorial.server.world.structure.StateParser;
import fr.fidorial.registry.TagKey;
import fr.fidorial.registry.TypedKey;
import fr.fidorial.registry.keys.BlockTypeKeys;
import fr.fidorial.registry.keys.BlockTypeTagKeys;
import fr.fidorial.world.block.BlockType;
import net.kyori.adventure.nbt.CompoundBinaryTag;
import org.jspecify.annotations.Nullable;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Set;

public final class Processors {

    /**
     * The blocks that do not fill their cell, which lava covers when a structure puts them in it.
     */
    private static final List<TagKey<BlockType>> PARTIAL_BLOCKS = List.of(BlockTypeTagKeys.SLABS,
            BlockTypeTagKeys.STAIRS, BlockTypeTagKeys.WALLS, BlockTypeTagKeys.FENCES, BlockTypeTagKeys.BARS,
            BlockTypeTagKeys.DOORS, BlockTypeTagKeys.TRAPDOORS);
    private static final Set<TypedKey<BlockType>> GLASS_PANES = Set.of(BlockTypeKeys.GLASS_PANE,
            BlockTypeKeys.WHITE_STAINED_GLASS_PANE, BlockTypeKeys.ORANGE_STAINED_GLASS_PANE,
            BlockTypeKeys.MAGENTA_STAINED_GLASS_PANE, BlockTypeKeys.LIGHT_BLUE_STAINED_GLASS_PANE,
            BlockTypeKeys.YELLOW_STAINED_GLASS_PANE, BlockTypeKeys.LIME_STAINED_GLASS_PANE,
            BlockTypeKeys.PINK_STAINED_GLASS_PANE, BlockTypeKeys.GRAY_STAINED_GLASS_PANE,
            BlockTypeKeys.LIGHT_GRAY_STAINED_GLASS_PANE, BlockTypeKeys.CYAN_STAINED_GLASS_PANE,
            BlockTypeKeys.PURPLE_STAINED_GLASS_PANE, BlockTypeKeys.BLUE_STAINED_GLASS_PANE,
            BlockTypeKeys.BROWN_STAINED_GLASS_PANE, BlockTypeKeys.GREEN_STAINED_GLASS_PANE,
            BlockTypeKeys.RED_STAINED_GLASS_PANE, BlockTypeKeys.BLACK_STAINED_GLASS_PANE);

    public static final StructureProcessor NOP = (context, lx, ly, lz, current) -> current;
    public static final StructureProcessor IGNORE_STRUCTURE_BLOCK = ignore(Set.of(BlockTypeKeys.STRUCTURE_BLOCK));
    public static final StructureProcessor IGNORE_STRUCTURE_AND_AIR = ignore(Set.of(BlockTypeKeys.STRUCTURE_BLOCK, BlockTypeKeys.AIR));
    public static final StructureProcessor TERRAIN_MATCHING = gravity(Heightmap.WORLD_SURFACE_WG, -1);

    private Processors() {
    }

    public static StructureProcessor ignore(final Set<TypedKey<BlockType>> blocks) {
        return (context, lx, ly, lz, current) -> blocks.contains(current.state().name()) ? null : current;
    }

    public static StructureProcessor jigsawReplacement(final BlockValidator validator) {
        final BlockState air = validator.resolve(BlockTypeKeys.AIR, Map.of());
        return (context, lx, ly, lz, current) -> {
            if (!current.state().name().equals(BlockTypeKeys.JIGSAW)) {
                return current;
            }
            final CompoundBinaryTag nbt = current.nbt();
            final StateParser.Parsed parsed = nbt == null ? null : StateParser.parseString(nbt.getString("final_state", ""));
            if (parsed != null && parsed.name().equals(BlockTypeKeys.STRUCTURE_VOID)) {
                return null;
            }
            BlockState state = StateParser.resolve(parsed, validator);
            if (state == null) {
                state = air;
            }
            return state == null ? null : new PlacedBlock(current.x(), current.y(), current.z(), state, null);
        };
    }

    public static StructureProcessor gravity(final Heightmap heightmap, final int offset) {
        return (context, lx, ly, lz, current) ->
                current.withY(context.height(heightmap, current.x(), current.z()) + offset + ly);
    }

    public static StructureProcessor blockRot(final float integrity, final @Nullable Set<TypedKey<BlockType>> rottable) {
        return (context, lx, ly, lz, current) -> {
            if (rottable != null && !rottable.contains(current.state().name())) {
                return current;
            }
            final LegacyRandom random = LegacyRandom.atPosition(current.x(), current.y(), current.z());
            return random.nextFloat() <= integrity ? current : null;
        };
    }

    public static StructureProcessor protectedBlocks(final Set<TypedKey<BlockType>> cannotReplace) {
        return (context, lx, ly, lz, current) ->
                cannotReplace.contains(context.existing(current.x(), current.y(), current.z()).name()) ? null : current;
    }

    public static StructureProcessor lavaSubmerged(final BlockValidator validator) {
        final BlockState lava = validator.resolve(BlockTypeKeys.LAVA, Map.of());
        return (context, lx, ly, lz, current) -> {
            final BlockState existing = context.existing(current.x(), current.y(), current.z());
            if (lava != null && existing.name().equals(BlockTypeKeys.LAVA) && !current.state().name().equals(BlockTypeKeys.LAVA)
                    && !isFullBlock(current.state())) {
                return new PlacedBlock(current.x(), current.y(), current.z(), lava, current.nbt());
            }
            return current;
        };
    }

    private static boolean isFullBlock(final BlockState state) {
        if (GLASS_PANES.contains(state.name())) {
            return false;
        }
        for (final TagKey<BlockType> tag : PARTIAL_BLOCKS) {
            if (state.isTagged(tag)) {
                return false;
            }
        }
        return true;
    }

    public record Rule(
            RuleTest input,
            RuleTest location,
            PosRuleTest position,
            BlockState output,
            BlockEntityModifier modifier
    ) {
    }

    public static StructureProcessor rule(final List<Rule> rules) {
        final List<Rule> copy = List.copyOf(rules);
        return (context, lx, ly, lz, current) -> {
            final LegacyRandom random = LegacyRandom.atPosition(current.x(), current.y(), current.z());
            final BlockState location = context.existing(current.x(), current.y(), current.z());
            for (final Rule rule : copy) {
                if (rule.input().test(current.state(), current.y(), random)
                        && rule.location().test(location, current.y(), random)
                        && rule.position().test(lx, ly, lz, current.x(), current.y(), current.z(),
                        context.pivotX(), context.pivotY(), context.pivotZ(), random)) {
                    return current.withState(rule.output(), rule.modifier().apply(random, current.nbt()));
                }
            }
            return current;
        };
    }

    public static StructureProcessor capped(final StructureProcessor delegate, final IntSource limit) {
        return new StructureProcessor() {
            @Override
            public PlacedBlock process(final ProcessContext context, final int lx, final int ly, final int lz, final PlacedBlock current) {
                return current;
            }

            @Override
            public boolean needsWholePiece() {
                return true;
            }

            @Override
            public void finish(final ProcessContext context, final List<int[]> originals, final List<PlacedBlock> processed) {
                if (limit.max() == 0 || processed.isEmpty()) {
                    return;
                }
                final LegacyRandom random = new LegacyRandom(context.worldSeed()
                        ^ Seeds.ofPosition(context.pivotX(), context.pivotY(), context.pivotZ()));
                final int count = Math.min(limit.sample(random), processed.size());
                if (count < 1) {
                    return;
                }
                final List<Integer> order = new ArrayList<>(processed.size());
                for (int i = 0; i < processed.size(); i++) {
                    order.add(i);
                }
                random.shuffle(order);
                int changed = 0;
                for (int n = 0; n < order.size() && changed < count; n++) {
                    final int index = order.get(n);
                    final int[] local = originals.get(index);
                    final PlacedBlock before = processed.get(index);
                    final PlacedBlock after = delegate.process(context, local[0], local[1], local[2], before);
                    if (after != null && !after.equals(before)) {
                        changed++;
                        processed.set(index, after);
                    }
                }
            }
        };
    }
}
