package fr.euphyllia.fidorial.server.world.structure.processor;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import fr.euphyllia.fidorial.server.world.chunk.BlockState;
import fr.euphyllia.fidorial.server.world.chunk.Heightmap;
import fr.euphyllia.fidorial.server.world.structure.BlockValidator;
import fr.euphyllia.fidorial.server.world.structure.DataProblems;
import fr.euphyllia.fidorial.server.world.structure.JsonNbt;
import fr.euphyllia.fidorial.server.world.structure.Keys;
import fr.euphyllia.fidorial.server.world.structure.StateParser;
import fr.euphyllia.fidorial.server.world.structure.worldgen.IntProvider;
import fr.fidorial.registry.RegistryKey;
import fr.fidorial.registry.TypedKey;
import fr.fidorial.world.block.BlockType;
import net.kyori.adventure.key.Key;
import org.jspecify.annotations.Nullable;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.function.Function;

public final class ProcessorParser {

    /**
     * The processor types.
     */
    private static final Key NOP = Key.key("nop");
    private static final Key JIGSAW_REPLACEMENT = Key.key("jigsaw_replacement");
    private static final Key BLOCK_IGNORE = Key.key("block_ignore");
    private static final Key BLOCK_ROT = Key.key("block_rot");
    private static final Key GRAVITY = Key.key("gravity");
    private static final Key PROTECTED_BLOCKS = Key.key("protected_blocks");
    private static final Key RULE = Key.key("rule");
    private static final Key CAPPED = Key.key("capped");
    private static final Key LAVA_SUBMERGED_BLOCK = Key.key("lava_submerged_block");
    private static final Key BLOCK_AGE = Key.key("block_age");
    private static final Key BLACKSTONE_REPLACE = Key.key("blackstone_replace");
    /**
     * The rule tests, on the block and on its position.
     */
    private static final Key ALWAYS_TRUE = Key.key("always_true");
    private static final Key BLOCK_MATCH = Key.key("block_match");
    private static final Key RANDOM_BLOCK_MATCH = Key.key("random_block_match");
    private static final Key BLOCKSTATE_MATCH = Key.key("blockstate_match");
    private static final Key RANDOM_BLOCKSTATE_MATCH = Key.key("random_blockstate_match");
    private static final Key TAG_MATCH = Key.key("tag_match");
    private static final Key LINEAR_POS = Key.key("linear_pos");
    private static final Key AXIS_ALIGNED_LINEAR_POS = Key.key("axis_aligned_linear_pos");
    /**
     * The block entity modifiers.
     */
    private static final Key PASSTHROUGH = Key.key("passthrough");
    private static final Key CLEAR = Key.key("clear");
    private static final Key APPEND_STATIC = Key.key("append_static");
    private static final Key APPEND_LOOT = Key.key("append_loot");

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
        final JsonArray array;
        if (element.isJsonArray()) {
            array = element.getAsJsonArray();
        } else if (element.isJsonObject() && element.getAsJsonObject().has("processors")) {
            array = element.getAsJsonObject().getAsJsonArray("processors");
        } else {
            problems.warn("Processor list " + origin + " is not a list of processors");
            return ProcessorList.EMPTY;
        }
        final List<StructureProcessor> processors = new ArrayList<>();
        for (final JsonElement entry : array) {
            if (entry.isJsonObject()) {
                processors.add(parse(entry.getAsJsonObject(), origin));
            }
        }
        return new ProcessorList(processors);
    }

    public StructureProcessor parse(final JsonObject object, final String origin) {
        try {
            final Key type = Keys.type(string(object, "processor_type", ""), NOP);
            if (type.equals(NOP) || type.equals(JIGSAW_REPLACEMENT)) {
                return Processors.NOP;
            }
            if (type.equals(BLOCK_IGNORE)) {
                return Processors.ignore(blockNames(object.getAsJsonArray("blocks")));
            }
            if (type.equals(BLOCK_ROT)) {
                return Processors.blockRot(
                        object.has("integrity") ? object.get("integrity").getAsFloat() : 1.0F,
                        object.has("rottable_blocks") ? holderSet(object.get("rottable_blocks")) : null);
            }
            if (type.equals(GRAVITY)) {
                return Processors.gravity(
                        Heightmap.byName(string(object, "heightmap", "WORLD_SURFACE_WG"), Heightmap.WORLD_SURFACE_WG),
                        object.has("offset") ? object.get("offset").getAsInt() : 0);
            }
            if (type.equals(PROTECTED_BLOCKS)) {
                return Processors.protectedBlocks(holderSet(object.get("value")));
            }
            if (type.equals(RULE)) {
                return Processors.rule(rules(object.getAsJsonArray("rules"), origin));
            }
            if (type.equals(CAPPED)) {
                return Processors.capped(
                        parse(object.getAsJsonObject("delegate"), origin),
                        IntProvider.parse(object.get("limit")));
            }
            if (type.equals(LAVA_SUBMERGED_BLOCK)) {
                return Processors.lavaSubmerged(validator);
            }
            if (type.equals(BLOCK_AGE)) {
                return replacement(BlockReplacementTable.BLOCK_AGE,
                        object.has("mossiness") ? object.get("mossiness").getAsFloat() : 0.0F, BLOCK_AGE_SALT);
            }
            if (type.equals(BLACKSTONE_REPLACE)) {
                return replacement(BlockReplacementTable.BLACKSTONE, 0.0F, BLACKSTONE_SALT);
            }
            problems.warn("Processor type " + type.asString() + " (in " + origin + ") is not supported, it is ignored");
            return Processors.NOP;
        } catch (final RuntimeException invalid) {
            problems.warn("Processor " + string(object, "processor_type", "") + " in " + origin + " is invalid: "
                    + invalid.getMessage());
            return Processors.NOP;
        }
    }

    private List<Processors.Rule> rules(final @Nullable JsonArray array, final String origin) {
        final List<Processors.Rule> rules = new ArrayList<>();
        if (array == null) {
            return rules;
        }
        for (final JsonElement element : array) {
            final JsonObject rule = element.getAsJsonObject();
            final BlockState output = StateParser.parseJson(rule.get("output_state"));
            if (output == null) {
                problems.warn("A rule of " + origin + " has an unknown output_state, the rule is skipped");
                continue;
            }
            rules.add(new Processors.Rule(
                    ruleTest(rule.getAsJsonObject("input_predicate"), origin),
                    ruleTest(rule.getAsJsonObject("location_predicate"), origin),
                    posRuleTest(rule.has("position_predicate") ? rule.getAsJsonObject("position_predicate") : null),
                    output,
                    modifier(rule.has("block_entity_modifier") ? rule.getAsJsonObject("block_entity_modifier") : null)));
        }
        return rules;
    }

    private RuleTest ruleTest(final @Nullable JsonObject object, final String origin) {
        if (object == null) {
            return RuleTest.ALWAYS_TRUE;
        }
        final Key type = Keys.type(string(object, "predicate_type", ""), ALWAYS_TRUE);
        if (type.equals(ALWAYS_TRUE)) {
            return RuleTest.ALWAYS_TRUE;
        }
        if (type.equals(BLOCK_MATCH)) {
            return RuleTest.block(block(string(object, "block", "")));
        }
        if (type.equals(RANDOM_BLOCK_MATCH)) {
            return RuleTest.randomBlock(block(string(object, "block", "")), object.get("probability").getAsFloat());
        }
        if (type.equals(BLOCKSTATE_MATCH) || type.equals(RANDOM_BLOCKSTATE_MATCH)) {
            final BlockState state = StateParser.parseJson(object.get("block_state"));
            if (state == null) {
                return (s, r) -> false;
            }
            return type.equals(RANDOM_BLOCKSTATE_MATCH)
                    ? RuleTest.randomBlockState(state, object.get("probability").getAsFloat())
                    : RuleTest.blockState(state);
        }
        if (type.equals(TAG_MATCH)) {
            return RuleTest.tag(tag(string(object, "tag", "")));
        }
        problems.warn("Rule test " + type.asString() + " (in " + origin + ") is not supported, it never matches");
        return (s, r) -> false;
    }

    private static PosRuleTest posRuleTest(final @Nullable JsonObject object) {
        if (object == null) {
            return PosRuleTest.ALWAYS_TRUE;
        }
        final Key type = Keys.type(string(object, "predicate_type", ""), ALWAYS_TRUE);
        final float minChance = object.has("min_chance") ? object.get("min_chance").getAsFloat() : 0.0F;
        final float maxChance = object.has("max_chance") ? object.get("max_chance").getAsFloat() : 0.0F;
        final int minDist = object.has("min_dist") ? object.get("min_dist").getAsInt() : 0;
        final int maxDist = object.has("max_dist") ? object.get("max_dist").getAsInt() : 0;
        if (type.equals(LINEAR_POS)) {
            return PosRuleTest.linear(minChance, maxChance, minDist, maxDist);
        }
        if (type.equals(AXIS_ALIGNED_LINEAR_POS)) {
            return PosRuleTest.axisAligned(string(object, "axis", "y").charAt(0), minChance, maxChance, minDist, maxDist);
        }
        return PosRuleTest.ALWAYS_TRUE;
    }

    private BlockEntityModifier modifier(final @Nullable JsonObject object) {
        if (object == null) {
            return BlockEntityModifier.PASSTHROUGH;
        }
        final Key type = Keys.type(string(object, "type", ""), PASSTHROUGH);
        if (type.equals(CLEAR)) {
            return BlockEntityModifier.CLEAR;
        }
        if (type.equals(APPEND_STATIC)) {
            return BlockEntityModifier.appendStatic(JsonNbt.compound(object.get("data")));
        }
        if (type.equals(APPEND_LOOT)) {
            return BlockEntityModifier.appendLoot(Keys.parseOr(string(object, "loot_table", ""), Keys.EMPTY));
        }
        return BlockEntityModifier.PASSTHROUGH;
    }

    private Set<TypedKey<BlockType>> blockNames(final @Nullable JsonArray array) {
        final Set<TypedKey<BlockType>> names = new HashSet<>();
        if (array == null) {
            return names;
        }
        for (final JsonElement element : array) {
            final BlockState state = StateParser.parseJson(element);
            if (state != null) {
                names.add(state.name());
            }
        }
        return names;
    }

    private Set<TypedKey<BlockType>> holderSet(final JsonElement element) {
        if (element.isJsonArray()) {
            final Set<TypedKey<BlockType>> names = new HashSet<>();
            for (final JsonElement child : element.getAsJsonArray()) {
                names.addAll(holderSet(child));
            }
            return names;
        }
        final String raw = element.getAsString();
        if (raw.startsWith("#")) {
            return tag(raw.substring(1));
        }
        final Key key = Keys.parse(raw);
        return key == null ? Set.of() : Set.of(TypedKey.withRegistry(RegistryKey.BLOCK, key));
    }

    private Set<TypedKey<BlockType>> tag(final String raw) {
        final Key key = Keys.parse(raw.startsWith("#") ? raw.substring(1) : raw);
        if (key == null) {
            return Set.of();
        }
        final Set<TypedKey<BlockType>> members = new HashSet<>();
        for (final Key member : blockTags.apply(key)) {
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

    private static TypedKey<BlockType> block(final String raw) {
        final Key key = Keys.parse(raw);
        return key == null ? Keys.AIR : TypedKey.withRegistry(RegistryKey.BLOCK, key);
    }

    private static String string(final JsonObject object, final String member, final String fallback) {
        final JsonElement element = object.get(member);
        return element == null || element.isJsonNull() ? fallback : element.getAsString();
    }

    public static Map<String, String> noProperties() {
        return Map.of();
    }
}
