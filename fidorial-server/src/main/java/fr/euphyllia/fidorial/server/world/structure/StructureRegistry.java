package fr.euphyllia.fidorial.server.world.structure;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import fr.euphyllia.fidorial.server.datapack.DatapackContents;
import fr.euphyllia.fidorial.server.datapack.TagFile;
import fr.euphyllia.fidorial.server.world.chunk.BlockState;
import fr.euphyllia.fidorial.server.world.chunk.Heightmap;
import fr.euphyllia.fidorial.server.world.structure.layout.LayoutParser;
import fr.euphyllia.fidorial.server.world.structure.layout.StructureLayout;
import fr.euphyllia.fidorial.server.world.structure.layout.TemplateStructure;
import fr.euphyllia.fidorial.server.world.structure.pool.PoolElement;
import fr.euphyllia.fidorial.server.world.structure.pool.ProcessorRef;
import fr.euphyllia.fidorial.server.world.structure.pool.Projection;
import fr.euphyllia.fidorial.server.world.structure.pool.TemplatePool;
import fr.euphyllia.fidorial.server.world.structure.pool.TemplateSource;
import fr.euphyllia.fidorial.server.world.structure.processor.BlockReplacementTable;
import fr.euphyllia.fidorial.server.world.structure.processor.ProcessorList;
import fr.euphyllia.fidorial.server.world.structure.processor.ProcessorParser;
import fr.euphyllia.fidorial.server.world.structure.template.StructureTemplateImpl;
import fr.euphyllia.fidorial.server.world.structure.template.TemplateParser;
import fr.euphyllia.fidorial.server.world.structure.worldgen.HeightProvider;
import fr.euphyllia.fidorial.server.world.structure.worldgen.JigsawStructure;
import fr.euphyllia.fidorial.server.world.structure.worldgen.PoolAliasBinding;
import fr.euphyllia.fidorial.server.world.structure.worldgen.StructureDefinition;
import fr.euphyllia.fidorial.server.world.structure.worldgen.StructurePlacement;
import fr.euphyllia.fidorial.server.world.structure.worldgen.StructureSet;
import fr.euphyllia.fidorial.server.world.structure.worldgen.TerrainAdaptation;
import fr.fidorial.registry.RegistryKey;
import fr.fidorial.registry.TagKey;
import fr.fidorial.registry.TypedKey;
import fr.fidorial.world.biome.BiomeDefinition;
import fr.fidorial.world.block.BlockType;
import net.kyori.adventure.key.Key;
import net.kyori.adventure.text.logger.slf4j.ComponentLogger;
import org.jspecify.annotations.Nullable;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.Set;
import java.util.TreeSet;
import java.util.concurrent.ConcurrentHashMap;
import java.util.function.Predicate;

public final class StructureRegistry implements TemplateSource {

    private static final ComponentLogger LOGGER = ComponentLogger.logger(StructureRegistry.class);

    /**
     * The structure type built from jigsaw pools, the other ones are {@linkplain LayoutParser laid out}.
     */
    private static final Key JIGSAW_STRUCTURE = Key.key("jigsaw");
    private static final Key SINGLE_POOL_ELEMENT = Key.key("single_pool_element");
    private static final Key LEGACY_SINGLE_POOL_ELEMENT = Key.key("legacy_single_pool_element");
    private static final Key LIST_POOL_ELEMENT = Key.key("list_pool_element");
    private static final Key FEATURE_POOL_ELEMENT = Key.key("feature_pool_element");
    private static final Key EMPTY_POOL_ELEMENT = Key.key("empty_pool_element");
    private static final Key DIRECT_ALIAS = Key.key("direct");
    private static final Key RANDOM_ALIAS = Key.key("random");
    private static final Key RANDOM_GROUP_ALIAS = Key.key("random_group");
    private static final Key RANDOM_SPREAD = Key.key("random_spread");
    private static final Key CONCENTRIC_RINGS = Key.key("concentric_rings");

    private final DatapackContents contents;
    private final BlockValidator validator;
    private final DataProblems problems;
    private final Map<Key, Set<Key>> biomeTags = new ConcurrentHashMap<>();
    private final Map<Key, Set<Key>> blockTags = new ConcurrentHashMap<>();
    private final Map<Key, Optional<StructureTemplateImpl>> templates = new ConcurrentHashMap<>();
    private final Map<Key, ProcessorList> processorLists = new LinkedHashMap<>();
    private final Map<Key, BlockReplacementTable> replacementTables = new LinkedHashMap<>();
    private final Set<Key> missingReplacementTables = ConcurrentHashMap.newKeySet();
    private final Map<Key, TemplatePool> pools = new LinkedHashMap<>();
    private final Map<Key, StructureDefinition> structures = new LinkedHashMap<>();
    private final List<StructureSet> sets = new ArrayList<>();
    private final Map<Key, StructureSet> setsById = new LinkedHashMap<>();
    private final ProcessorParser processorParser;

    private StructureRegistry(final DatapackContents contents, final BlockValidator validator, final DataProblems problems) {
        this.contents = contents;
        this.validator = validator;
        this.problems = problems;
        this.processorParser = new ProcessorParser(validator, this::blockTag, this::blockReplacement, problems);
    }

    public static StructureRegistry empty(final BlockValidator validator) {
        return build(DatapackContents.empty(), validator);
    }

    public static StructureRegistry build(final DatapackContents contents, final BlockValidator validator) {
        final StructureRegistry registry = new StructureRegistry(contents, validator, new DataProblems());
        registry.parseAll();
        return registry;
    }

    private void parseAll() {
        for (final Map.Entry<Key, JsonElement> entry : contents.blockReplacements().entrySet()) {
            try {
                replacementTables.put(entry.getKey(), BlockReplacementTable.parse(entry.getValue(), this::blockMatcher));
            } catch (final RuntimeException invalid) {
                problems.warn("Block replacement table " + entry.getKey().asString() + " is invalid: " + invalid.getMessage());
            }
        }

        processorLists.put(Keys.EMPTY, ProcessorList.EMPTY);
        for (final Map.Entry<Key, JsonElement> entry : contents.processorLists().entrySet()) {
            processorLists.put(entry.getKey(), processorParser.parseList(entry.getValue(), entry.getKey().asString()));
        }

        pools.put(Keys.EMPTY, new TemplatePool(Keys.EMPTY, Keys.EMPTY, List.of()));
        for (final Map.Entry<Key, JsonElement> entry : contents.templatePools().entrySet()) {
            try {
                pools.put(entry.getKey(), parsePool(entry.getKey(), entry.getValue().getAsJsonObject()));
            } catch (final RuntimeException invalid) {
                problems.warn("Template pool " + entry.getKey().asString() + " is invalid: " + invalid.getMessage());
            }
        }

        final Set<String> unsupported = new TreeSet<>();
        for (final Map.Entry<Key, JsonElement> entry : contents.structures().entrySet()) {
            try {
                final JsonObject object = entry.getValue().getAsJsonObject();
                final Key type = Keys.type(string(object, "type", ""), null);
                if (type.equals(JIGSAW_STRUCTURE)) {
                    structures.put(entry.getKey(), parseStructure(entry.getKey(), object));
                    continue;
                }
                final StructureLayout layout = LayoutParser.parse(type, object);
                if (layout == null) {
                    unsupported.add(entry.getKey().asString() + " (" + type.asString() + ")");
                    continue;
                }
                structures.put(entry.getKey(), new TemplateStructure(entry.getKey(), biomeSet(object.get("biomes")),
                        TerrainAdaptation.byName(string(object, "terrain_adaptation", "none")), layout));
            } catch (final RuntimeException invalid) {
                problems.warn("Structure " + entry.getKey().asString() + " is invalid: " + invalid.getMessage());
            }
        }
        if (!unsupported.isEmpty()) {
            final Set<String> generated = new TreeSet<>();
            for (final Key type : LayoutParser.TYPES) {
                generated.add(type.asString());
            }
            LOGGER.warn("[datapacks] Structure types without a layout in Fidorial ({} and {} are generated); skipped: {}",
                    JIGSAW_STRUCTURE.asString(), String.join(", ", generated), String.join(", ", unsupported));
        }

        final List<Map.Entry<Key, JsonElement>> setEntries = new ArrayList<>(contents.structureSets().entrySet());
        setEntries.sort(Comparator.comparing(entry -> entry.getKey().asString()));
        for (final Map.Entry<Key, JsonElement> entry : setEntries) {
            try {
                final StructureSet set = parseSet(entry.getKey(), entry.getValue().getAsJsonObject());
                setsById.put(set.id(), set);
                if (set.placement() instanceof final StructurePlacement.Unsupported placement) {
                    problems.warn("Structure set " + set.id().asString() + " uses an unsupported placement ("
                            + placement.type().asString() + "), it is not generated");
                    continue;
                }
                final List<StructureSet.Entry> usable = new ArrayList<>();
                for (final StructureSet.Entry structure : set.structures()) {
                    if (structures.containsKey(structure.structure())) {
                        usable.add(structure);
                    }
                }
                if (!usable.isEmpty()) {
                    sets.add(new StructureSet(set.id(), usable, set.placement()));
                }
            } catch (final RuntimeException invalid) {
                problems.warn("Structure set " + entry.getKey().asString() + " is invalid: " + invalid.getMessage());
            }
        }
    }

    private TemplatePool parsePool(final Key id, final JsonObject object) {
        final Key fallback = Keys.parseOr(string(object, "fallback", ""), Keys.EMPTY);
        final List<PoolElement> expanded = new ArrayList<>();
        final JsonArray elements = object.has("elements") ? object.getAsJsonArray("elements") : new JsonArray();
        for (final JsonElement element : elements) {
            final JsonObject weighted = element.getAsJsonObject();
            final int weight = Math.clamp(weighted.has("weight") ? weighted.get("weight").getAsInt() : 1, 1, 150);
            final PoolElement parsed = parseElement(weighted.getAsJsonObject("element"), id, null);
            if (parsed == null) {
                continue;
            }
            for (int i = 0; i < weight; i++) {
                expanded.add(parsed);
            }
        }
        return new TemplatePool(id, fallback, expanded);
    }

    private @Nullable PoolElement parseElement(final JsonObject object, final Key pool, final @Nullable Projection forced) {
        final Key type = Keys.type(string(object, "element_type", ""), SINGLE_POOL_ELEMENT);
        final Projection projection = forced != null ? forced : Projection.byName(string(object, "projection", "rigid"));
        if (object.has("corner_constraint")) {
            problems.warn("Pool " + pool.asString() + " has an element with a corner_constraint: density functions are"
                    + " not evaluated, it is placed without the check");
        }
        if (type.equals(SINGLE_POOL_ELEMENT) || type.equals(LEGACY_SINGLE_POOL_ELEMENT)) {
            final Key location = Keys.parse(string(object, "location", ""));
            if (location == null) {
                problems.warn("An element of pool " + pool.asString() + " has no valid location");
                return null;
            }
            return new PoolElement.Single(location, processorRef(object.get("processors"), pool), projection,
                    type.equals(LEGACY_SINGLE_POOL_ELEMENT));
        }
        if (type.equals(LIST_POOL_ELEMENT)) {
            final List<PoolElement> children = new ArrayList<>();
            for (final JsonElement child : object.getAsJsonArray("elements")) {
                final PoolElement parsed = parseElement(child.getAsJsonObject(), pool, projection);
                if (parsed != null) {
                    children.add(parsed);
                }
            }
            return new PoolElement.ListOf(children, projection);
        }
        if (type.equals(FEATURE_POOL_ELEMENT)) {
            return new PoolElement.Feature(Keys.parseOr(string(object, "feature", ""), Keys.EMPTY), projection);
        }
        if (type.equals(EMPTY_POOL_ELEMENT)) {
            return PoolElement.Empty.INSTANCE;
        }
        problems.warn("Pool element type " + type.asString() + " (pool " + pool.asString() + ") is not supported");
        return null;
    }

    private ProcessorRef processorRef(final @Nullable JsonElement element, final Key pool) {
        if (element == null || element.isJsonNull()) {
            return ProcessorRef.EMPTY;
        }
        if (element.isJsonPrimitive()) {
            final Key id = Keys.parse(element.getAsString());
            return id == null ? ProcessorRef.EMPTY : new ProcessorRef(id, null);
        }
        return new ProcessorRef(null, processorParser.parseList(element, "pool " + pool.asString()));
    }

    private JigsawStructure parseStructure(final Key id, final JsonObject object) {
        final Set<TypedKey<BiomeDefinition>> biomes = biomeSet(object.get("biomes"));
        final Key startPool = Keys.parse(string(object, "start_pool", ""));
        if (startPool == null) {
            throw new IllegalArgumentException("missing start_pool");
        }
        final JsonElement maxDistance = object.get("max_distance_from_center");
        int horizontal = 80;
        int vertical = 80;
        if (maxDistance != null && maxDistance.isJsonPrimitive()) {
            horizontal = maxDistance.getAsInt();
            vertical = horizontal;
        } else if (maxDistance != null && maxDistance.isJsonObject()) {
            horizontal = maxDistance.getAsJsonObject().get("horizontal").getAsInt();
            vertical = maxDistance.getAsJsonObject().has("vertical")
                    ? maxDistance.getAsJsonObject().get("vertical").getAsInt() : horizontal;
        }
        int paddingBottom = 0;
        int paddingTop = 0;
        final JsonElement padding = object.get("dimension_padding");
        if (padding != null && padding.isJsonPrimitive()) {
            paddingBottom = paddingTop = padding.getAsInt();
        } else if (padding != null && padding.isJsonObject()) {
            paddingBottom = padding.getAsJsonObject().has("bottom") ? padding.getAsJsonObject().get("bottom").getAsInt() : 0;
            paddingTop = padding.getAsJsonObject().has("top") ? padding.getAsJsonObject().get("top").getAsInt() : 0;
        }
        final List<PoolAliasBinding> aliases = new ArrayList<>();
        if (object.has("pool_aliases")) {
            for (final JsonElement binding : object.getAsJsonArray("pool_aliases")) {
                final PoolAliasBinding parsed = aliasBinding(binding.getAsJsonObject());
                if (parsed != null) {
                    aliases.add(parsed);
                }
            }
        }
        return new JigsawStructure(
                id,
                biomes,
                startPool,
                Keys.parse(string(object, "start_jigsaw_name", "")),
                Math.clamp(object.has("size") ? object.get("size").getAsInt() : 1, 0, 20),
                object.has("start_height") ? HeightProvider.parse(object.get("start_height")) : (random, minY, height) -> 0,
                object.has("project_start_to_heightmap")
                        ? Heightmap.byName(object.get("project_start_to_heightmap").getAsString(), Heightmap.WORLD_SURFACE_WG)
                        : null,
                horizontal,
                vertical,
                object.has("use_expansion_hack") && object.get("use_expansion_hack").getAsBoolean(),
                TerrainAdaptation.byName(string(object, "terrain_adaptation", "none")),
                !"ignore_waterlogging".equals(string(object, "liquid_settings", "apply_waterlogging")),
                paddingBottom,
                paddingTop,
                aliases);
    }

    private @Nullable PoolAliasBinding aliasBinding(final JsonObject object) {
        final Key type = Keys.type(string(object, "type", ""), DIRECT_ALIAS);
        if (type.equals(DIRECT_ALIAS)) {
            return new PoolAliasBinding.Direct(
                    Keys.parseOr(string(object, "alias", ""), Keys.EMPTY),
                    Keys.parseOr(string(object, "target", ""), Keys.EMPTY));
        }
        if (type.equals(RANDOM_ALIAS)) {
            final List<Key> targets = new ArrayList<>();
            final List<Integer> weights = new ArrayList<>();
            for (final JsonElement target : object.getAsJsonArray("targets")) {
                targets.add(Keys.parseOr(string(target.getAsJsonObject(), "data", ""), Keys.EMPTY));
                weights.add(target.getAsJsonObject().get("weight").getAsInt());
            }
            return new PoolAliasBinding.RandomTarget(Keys.parseOr(string(object, "alias", ""), Keys.EMPTY), targets, weights);
        }
        if (type.equals(RANDOM_GROUP_ALIAS)) {
            final List<List<PoolAliasBinding>> groups = new ArrayList<>();
            final List<Integer> weights = new ArrayList<>();
            for (final JsonElement group : object.getAsJsonArray("groups")) {
                final List<PoolAliasBinding> bindings = new ArrayList<>();
                for (final JsonElement binding : group.getAsJsonObject().getAsJsonArray("data")) {
                    final PoolAliasBinding parsed = aliasBinding(binding.getAsJsonObject());
                    if (parsed != null) {
                        bindings.add(parsed);
                    }
                }
                groups.add(bindings);
                weights.add(group.getAsJsonObject().get("weight").getAsInt());
            }
            return new PoolAliasBinding.RandomGroup(groups, weights);
        }
        return null;
    }

    private StructureSet parseSet(final Key id, final JsonObject object) {
        final List<StructureSet.Entry> entries = new ArrayList<>();
        if (object.has("structures")) {
            for (final JsonElement element : object.getAsJsonArray("structures")) {
                final JsonObject entry = element.getAsJsonObject();
                final Key structure = Keys.parse(string(entry, "structure", ""));
                if (structure != null) {
                    entries.add(new StructureSet.Entry(structure, Math.max(1, entry.has("weight") ? entry.get("weight").getAsInt() : 1)));
                }
            }
        } else if (object.has("structure")) {
            final Key structure = Keys.parse(string(object, "structure", ""));
            if (structure != null) {
                entries.add(new StructureSet.Entry(structure, 1));
            }
        }
        final JsonObject placement = object.getAsJsonObject("placement");
        final Key type = Keys.type(string(placement, "type", ""), null);
        final StructurePlacement parsed;
        if (type.equals(RANDOM_SPREAD)) {
            final int spacing = placement.get("spacing").getAsInt();
            final int separation = placement.get("separation").getAsInt();
            if (spacing <= separation) {
                throw new IllegalArgumentException("spacing must be greater than separation");
            }
            Key exclusionSet = null;
            int exclusionChunks = 0;
            if (placement.has("exclusion_zone")) {
                final JsonObject zone = placement.getAsJsonObject("exclusion_zone");
                exclusionSet = Keys.parse(string(zone, "other_set", ""));
                exclusionChunks = zone.get("chunk_count").getAsInt();
            }
            parsed = new StructurePlacement.RandomSpread(
                    spacing,
                    separation,
                    "triangular".equals(string(placement, "spread_type", "linear")),
                    placement.has("salt") ? placement.get("salt").getAsInt() : 0,
                    placement.has("frequency") ? placement.get("frequency").getAsFloat() : 1.0F,
                    StructurePlacement.FrequencyReduction.byName(string(placement, "frequency_reduction_method", "default")),
                    exclusionSet,
                    exclusionChunks);
        } else if (type.equals(CONCENTRIC_RINGS)) {
            parsed = new StructurePlacement.ConcentricRings(
                    placement.get("distance").getAsInt(),
                    placement.get("spread").getAsInt(),
                    placement.get("count").getAsInt(),
                    biomeSet(placement.get("preferred_biomes")),
                    placement.has("salt") ? placement.get("salt").getAsInt() : 0);
        } else {
            parsed = new StructurePlacement.Unsupported(type);
        }
        return new StructureSet(id, entries, parsed);
    }

    private Set<TypedKey<BiomeDefinition>> biomeSet(final @Nullable JsonElement element) {
        if (element == null || element.isJsonNull()) {
            return Set.of();
        }
        if (element.isJsonArray()) {
            final Set<TypedKey<BiomeDefinition>> result = new HashSet<>();
            for (final JsonElement child : element.getAsJsonArray()) {
                result.addAll(biomeSet(child));
            }
            return result;
        }
        final String raw = element.getAsString();
        if (raw.startsWith("#")) {
            final Key tag = Keys.parse(raw.substring(1));
            if (tag == null) {
                return Set.of();
            }
            final Set<TypedKey<BiomeDefinition>> members = new HashSet<>();
            for (final Key member : biomeTag(tag)) {
                members.add(TypedKey.withRegistry(RegistryKey.BIOME, member));
            }
            return members;
        }
        final Key key = Keys.parse(raw);
        return key == null ? Set.of() : Set.of(TypedKey.withRegistry(RegistryKey.BIOME, key));
    }

    public Set<Key> biomeTag(final Key tag) {
        return resolveTag(contents.tags("worldgen/biome"), biomeTags, tag, new HashSet<>(), "biome");
    }

    /**
     * {@return a table of {@code worldgen/block_replacement}, {@code null} after a warning when no data pack has it}
     */
    public @Nullable BlockReplacementTable blockReplacement(final Key key) {
        final BlockReplacementTable table = replacementTables.get(key);
        if (table == null && missingReplacementTables.add(key)) {
            problems.warn("The block replacement table " + key.asString() + " is not provided by any datapack;"
                    + " the blocks it would replace are kept");
        }
        return table;
    }

    /**
     * {@return what a block, or a {@code #tag} of blocks, matches}: the tag as the data packs define it, or as the
     * server knows it when no data pack does
     */
    public Predicate<BlockState> blockMatcher(final String raw) {
        if (raw.startsWith("#")) {
            final Key tag = Keys.parse(raw.substring(1));
            if (tag == null) {
                throw new IllegalArgumentException("'" + raw + "' is not a block tag");
            }
            if (!contents.tags("block").containsKey(tag)) {
                final TagKey<BlockType> builtIn = TagKey.withRegistry(RegistryKey.BLOCK, tag);
                return state -> state.isTagged(builtIn);
            }
            final Set<Key> members = blockTag(tag);
            return state -> members.contains(state.name().key());
        }
        final Key block = Keys.parse(raw);
        if (block == null) {
            throw new IllegalArgumentException("'" + raw + "' is not a block");
        }
        return state -> state.name().key().equals(block);
    }

    public Set<Key> blockTag(final Key tag) {
        return resolveTag(contents.tags("block"), blockTags, tag, new HashSet<>(), "block");
    }

    private Set<Key> resolveTag(final Map<Key, List<TagFile>> files, final Map<Key, Set<Key>> cache, final Key tag,
                                final Set<Key> visiting, final String kind) {
        final Set<Key> cached = cache.get(tag);
        if (cached != null) {
            return cached;
        }
        final List<TagFile> definitions = files.get(tag);
        if (definitions == null) {
            problems.warn("The " + kind + " tag #" + tag.asString() + " is not defined by any datapack; it is treated as empty");
            cache.put(tag, Set.of());
            return Set.of();
        }
        if (!visiting.add(tag)) {
            problems.warn("The " + kind + " tag #" + tag.asString() + " references itself");
            return Set.of();
        }
        final Set<Key> result = new LinkedHashSet<>();
        for (final TagFile file : definitions) {
            if (file.replace()) {
                result.clear();
            }
            for (final TagFile.Entry entry : file.values()) {
                if (entry.isTag()) {
                    final Key nested = Keys.parse(entry.reference().substring(1));
                    if (nested != null && (entry.required() || files.containsKey(nested))) {
                        result.addAll(resolveTag(files, cache, nested, visiting, kind));
                    }
                } else {
                    final Key key = Keys.parse(entry.reference());
                    if (key != null) {
                        result.add(key);
                    }
                }
            }
        }
        visiting.remove(tag);
        final Set<Key> frozen = Collections.unmodifiableSet(result);
        cache.put(tag, frozen);
        return frozen;
    }

    @Override
    public @Nullable StructureTemplateImpl template(final Key key) {
        return templates.computeIfAbsent(key, this::loadTemplate).orElse(null);
    }

    /**
     * {@return a template of the data packs, or {@code null} without reporting anything when none provides it}
     */
    public @Nullable StructureTemplateImpl templateIfProvided(final Key key) {
        return contents.templates().containsKey(key) ? template(key) : null;
    }

    private Optional<StructureTemplateImpl> loadTemplate(final Key key) {
        final byte[] data = contents.templates().get(key);
        if (data == null) {
            problems.warn("Structure template " + key.asString() + " is not provided by any datapack");
            return Optional.empty();
        }
        try {
            final Set<String> unknown = new TreeSet<>();
            final StructureTemplateImpl template = TemplateParser.parse(key, data, unknown);
            if (!unknown.isEmpty()) {
                problems.warn("Template " + key.asString() + " uses blocks this server does not know, they are left out: "
                        + String.join(", ", unknown));
            }
            return Optional.of(template);
        } catch (final IOException | RuntimeException failure) {
            problems.warn("Template " + key.asString() + " could not be read: " + failure);
            return Optional.empty();
        }
    }

    @Override
    public ProcessorList processorList(final ProcessorRef ref) {
        if (ref.inline() != null) {
            return ref.inline();
        }
        final Key id = ref.id();
        if (id == null) {
            return ProcessorList.EMPTY;
        }
        final ProcessorList list = processorLists.get(id);
        if (list == null) {
            problems.warn("Processor list " + id.asString() + " is not provided by any datapack; no processor is applied");
            return ProcessorList.EMPTY;
        }
        return list;
    }

    @Override
    public @Nullable TemplatePool pool(final Key key) {
        return pools.get(key);
    }

    public @Nullable StructureDefinition structure(final Key key) {
        return structures.get(key);
    }

    /**
     * {@return the jigsaw structure with this key, {@code null} if there is none or it is of another type}
     */
    public @Nullable JigsawStructure jigsaw(final Key key) {
        return structures.get(key) instanceof final JigsawStructure jigsaw ? jigsaw : null;
    }

    public Map<Key, StructureDefinition> structures() {
        return Collections.unmodifiableMap(structures);
    }

    public List<StructureSet> structureSets() {
        return Collections.unmodifiableList(sets);
    }

    public @Nullable StructureSet structureSet(final Key id) {
        return setsById.get(id);
    }

    public Set<Key> templateKeys() {
        return contents.templates().keySet();
    }

    public DatapackContents contents() {
        return contents;
    }

    public BlockValidator validator() {
        return validator;
    }

    public DataProblems problems() {
        return problems;
    }

    private static String string(final JsonObject object, final String member, final String fallback) {
        final JsonElement element = object.get(member);
        return element == null || element.isJsonNull() ? fallback : element.getAsString();
    }

    public boolean isEmpty() {
        return contents.packs().isEmpty();
    }
}
