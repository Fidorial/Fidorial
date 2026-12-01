package fr.euphyllia.fidorial.server.world.structure.processor;

import com.google.gson.JsonElement;
import fr.euphyllia.fidorial.server.world.chunk.BlockState;
import fr.euphyllia.fidorial.server.world.chunk.Heightmap;
import fr.euphyllia.fidorial.server.world.generation.value.IntSource;
import fr.euphyllia.fidorial.server.world.generation.value.Values;
import fr.euphyllia.fidorial.server.world.structure.BlockValidator;
import fr.euphyllia.fidorial.server.world.structure.DataProblems;
import fr.fidorial.registry.KeySet;
import fr.fidorial.registry.RegistryKey;
import fr.fidorial.registry.TagKey;
import fr.fidorial.registry.TypedKey;
import fr.fidorial.world.block.BlockData;
import fr.fidorial.world.block.BlockType;
import fr.fidorial.world.dimension.IntProvider;
import net.kyori.adventure.key.Key;
import org.jspecify.annotations.Nullable;

import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.function.Function;

public final class ProcessorParser {

    private final BlockValidator validator;
    /**
     * Salts of the per-block randomness of the processors backed by a replacement table.
     */
    private static final long BLOCK_AGE_SALT = 0x3D9F2A6C8E1B4705L;
    private static final long BLACKSTONE_SALT = 0x6A1E5C2D9B3F7084L;

    private final Function<Key, Set<Key>> blockTags;
    private final Function<Key, @Nullable BlockReplacementTable> replacementTables;
    private final DataProblems problems;

    /**
     * @param replacementTables the tables of {@code worldgen/block_replacement} by key, {@code null} for a missing one
     */
    public ProcessorParser(final BlockValidator validator, final Function<Key, Set<Key>> blockTags,
                           final Function<Key, @Nullable BlockReplacementTable> replacementTables, final DataProblems problems) {
        this.validator = validator;
        this.blockTags = blockTags;
        this.replacementTables = replacementTables;
        this.problems = problems;
    }

    public ProcessorList parseList(final JsonElement element, final String origin) {
        final List<ProcessorDefinition> definitions;
        try {
            definitions = Values.decode(ProcessorDefinition.LIST_CODEC, element);
        } catch (final IllegalArgumentException invalid) {
            problems.warn("Processor list " + origin + " is invalid, it is ignored: " + invalid.getMessage());
            return ProcessorList.EMPTY;
        }
        return new ProcessorList(definitions.stream().map(this::compile).toList());
    }

    private StructureProcessor compile(final ProcessorDefinition definition) {
        return switch (definition) {
            case ProcessorDefinition.Nop(), ProcessorDefinition.JigsawReplacement() -> Processors.NOP;
            case ProcessorDefinition.BlockIgnore(final List<BlockData> blocks) -> {
                final Set<TypedKey<BlockType>> names = new HashSet<>();
                for (final BlockData block : blocks) {
                    names.add(BlockState.of(block).name());
                }
                yield Processors.ignore(names);
            }
            case ProcessorDefinition.BlockRot(final @Nullable KeySet<BlockType> rottable, final float integrity) ->
                    Processors.blockRot(integrity, rottable == null ? null : members(rottable));
            case ProcessorDefinition.Gravity(final Heightmap heightmap, final int offset) -> Processors.gravity(heightmap, offset);
            case ProcessorDefinition.ProtectedBlocks(final KeySet<BlockType> value) -> Processors.protectedBlocks(members(value));
            case ProcessorDefinition.Rule(final List<ProcessorDefinition.Replacement> rules) -> Processors.rule(rules.stream()
                    .map(rule -> new Processors.Rule(
                            RuleTest.of(rule.inputPredicate(), this::members),
                            RuleTest.of(rule.locationPredicate(), this::members),
                            rule.positionPredicate().compile(),
                            BlockState.of(rule.outputState()),
                            rule.blockEntityModifier().compile()))
                    .toList());
            case ProcessorDefinition.Capped(final ProcessorDefinition delegate, final IntProvider limit) ->
                    Processors.capped(compile(delegate), IntSource.of(limit));
            case ProcessorDefinition.LavaSubmergedBlock() -> Processors.lavaSubmerged(validator);
            case ProcessorDefinition.BlockAge(final float mossiness) -> replacement(BlockReplacementTable.BLOCK_AGE, mossiness, BLOCK_AGE_SALT);
            case ProcessorDefinition.BlackstoneReplace() -> replacement(BlockReplacementTable.BLACKSTONE, 0.0F, BLACKSTONE_SALT);
        };
    }

    private Set<TypedKey<BlockType>> members(final KeySet<BlockType> blocks) {
        return blocks.tag().map(this::members).orElseGet(blocks::keys);
    }

    private Set<TypedKey<BlockType>> members(final TagKey<BlockType> tag) {
        final Set<TypedKey<BlockType>> members = new HashSet<>();
        for (final Key member : blockTags.apply(tag.key())) {
            members.add(TypedKey.withRegistry(RegistryKey.BLOCK, member));
        }
        return members;
    }

    /**
     * {@return a processor replacing blocks by a table of the data packs, one that changes nothing if it is missing}
     */
    private StructureProcessor replacement(final Key table, final float mossiness, final long salt) {
        final BlockReplacementTable replacements = replacementTables.apply(table);
        return replacements == null ? Processors.NOP : replacements.processor(validator, mossiness, salt);
    }
}
