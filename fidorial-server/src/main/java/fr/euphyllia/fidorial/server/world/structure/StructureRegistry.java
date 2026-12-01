package fr.euphyllia.fidorial.server.world.structure;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import fr.euphyllia.fidorial.server.datapack.DatapackContents;
import fr.euphyllia.fidorial.server.datapack.TagFile;
import fr.euphyllia.fidorial.server.registry.ServerRegistryKey;
import fr.euphyllia.fidorial.server.registry.data.worldgen.PoolAliasBindingType;
import fr.euphyllia.fidorial.server.registry.data.worldgen.StructurePlacementType;
import fr.euphyllia.fidorial.server.registry.data.worldgen.StructurePoolElementType;
import fr.euphyllia.fidorial.server.registry.data.worldgen.StructureType;
import fr.euphyllia.fidorial.server.registry.keys.worldgen.PoolAliasBindingTypeKeys;
import fr.euphyllia.fidorial.server.registry.keys.worldgen.ProcessorListKeys;
import fr.euphyllia.fidorial.server.registry.keys.worldgen.StructurePlacementTypeKeys;
import fr.euphyllia.fidorial.server.registry.keys.worldgen.StructurePoolElementTypeKeys;
import fr.euphyllia.fidorial.server.registry.keys.worldgen.StructureTypeKeys;
import fr.euphyllia.fidorial.server.registry.keys.worldgen.TemplatePoolKeys;
import fr.euphyllia.fidorial.server.world.chunk.BlockState;
import fr.euphyllia.fidorial.server.world.chunk.Heightmap;
import fr.euphyllia.fidorial.server.world.generation.feature.PlacedFeature;
import fr.euphyllia.fidorial.server.world.generation.value.HeightAnchor;
import fr.euphyllia.fidorial.server.world.generation.value.HeightSource;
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


    private final DatapackContents contents;
    private final BlockValidator validator;
    private final DataProblems problems;
    private final Map<Key, Set<Key>> biomeTags = new ConcurrentHashMap<>();
    private final Map<Key, Set<Key>> blockTags = new ConcurrentHashMap<>();
    private final Map<Key, Optional<StructureTemplateImpl>> templates = new ConcurrentHashMap<>();
    private final Map<TypedKey<ProcessorList>, ProcessorList> processorLists = new LinkedHashMap<>();
    private final Map<Key, BlockReplacementTable> replacementTables = new LinkedHashMap<>();
    private final Set<Key> missingReplacementTables = ConcurrentHashMap.newKeySet();
    private final Map<TypedKey<TemplatePool>, TemplatePool> pools = new LinkedHashMap<>();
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

        processorLists.put(ProcessorListKeys.EMPTY, ProcessorList.EMPTY);
        for (final Map.Entry<Key, JsonElement> entry : contents.processorLists().entrySet()) {
            processorLists.put(TypedKey.withRegistry(ServerRegistryKey.PROCESSOR_LIST, entry.getKey()),
                    processorParser.parseList(entry.getValue(), entry.getKey().asString()));
        }

        pools.put(TemplatePoolKeys.EMPTY, new TemplatePool(TemplatePoolKeys.EMPTY, TemplatePoolKeys.EMPTY, List.of()));
        for (final Map.Entry<Key, JsonElement> entry : contents.templatePools().entrySet()) {
            try {
                final TypedKey<TemplatePool> id = TypedKey.withRegistry(ServerRegistryKey.TEMPLATE_POOL, entry.getKey());
                pools.put(id, parsePool(id, entry.getValue().getAsJsonObject()));
            } catch (final RuntimeException invalid) {
                problems.warn("Template pool " + entry.getKey().asString() + " is invalid: " + invalid.getMessage());
            }
        }

        final Set<String> unsupported = new TreeSet<>();
        for (final Map.Entry<Key, JsonElement> entry : contents.structures().entrySet()) {
            try {
                final JsonObject object = entry.getValue().getAsJsonObject();
                final TypedKey<StructureType> type = Keys.require(ServerRegistryKey.STRUCTURE_TYPE,
                        string(object, "type", ""));
                if (type.equals(StructureTypeKeys.JIGSAW)) {
                    structures.put(entry.getKey(), parseStructure(entry.getKey(), object));
                    continue;
                }
                final StructureLayout layout = LayoutParser.parse(type, object);
                if (layout == null) {
                    unsupported.add(entry.getKey().asString() + " (" + type.key().asString() + ")");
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
            for (final TypedKey<StructureType> type : LayoutParser.TYPES) {
                generated.add(type.key().asString());
            }
            LOGGER.warn("[datapacks] Structure types without a layout in Fidorial ({} and {} are generated); skipped: {}",
                    StructureTypeKeys.JIGSAW.key().asString(), String.join(", ", generated), String.join(", ", unsupported));
        }

        final List<Map.Entry<Key, JsonElement>> setEntries = new ArrayList<>(contents.structureSets().entrySet());
        setEntries.sort(Comparator.comparing(entry -> entry.getKey().asString()));
        for (final Map.Entry<Key, JsonElement> entry : setEntries) {
            try {
                final StructureSet set = parseSet(entry.getKey(), entry.getValue().getAsJsonObject());
                setsById.put(set.id(), set);
                if (set.placement() instanceof StructurePlacement.Unsupported(final TypedKey<StructurePlacementType> type)) {
                    problems.warn("Structure set " + set.id().asString() + " uses an unsupported placement ("
                            + type.key().asString() + "), it is not generated");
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

    private TemplatePool parsePool(final TypedKey<TemplatePool> id, final JsonObject object) {
        final TypedKey<TemplatePool> fallback = poolOrEmpty(object, "fallback");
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

    private @Nullable PoolElement parseElement(final JsonObject object, final TypedKey<TemplatePool> pool, final @Nullable Projection forced) {
        final TypedKey<StructurePoolElementType> type = Keys.require(ServerRegistryKey.STRUCTURE_POOL_ELEMENT,
                string(object, "element_type", ""));
        final Projection projection = forced != null ? forced : Projection.byName(string(object, "projection", "rigid"));
        if (object.has("corner_constraint")) {
            problems.warn("Pool " + pool.key().asString() + " has an element with a corner_constraint: density functions are"
                    + " not evaluated, it is placed without the check");
        }
        if (type.equals(StructurePoolElementTypeKeys.SINGLE_POOL_ELEMENT) || type.equals(StructurePoolElementTypeKeys.LEGACY_SINGLE_POOL_ELEMENT)) {
            final Key location = Keys.parse(string(object, "location", ""));
            if (location == null) {
                problems.warn("An element of pool " + pool.key().asString() + " has no valid location");
                return null;
            }
            return new PoolElement.Single(location, processorRef(object.get("processors"), pool), projection,
                    type.equals(StructurePoolElementTypeKeys.LEGACY_SINGLE_POOL_ELEMENT));
        }
        if (type.equals(StructurePoolElementTypeKeys.LIST_POOL_ELEMENT)) {
            final List<PoolElement> children = new ArrayList<>();
            for (final JsonElement child : object.getAsJsonArray("elements")) {
                final PoolElement parsed = parseElement(child.getAsJsonObject(), pool, projection);
                if (parsed != null) {
                    children.add(parsed);
                }
            }
            return new PoolElement.ListOf(children, projection);
        }
        if (type.equals(StructurePoolElementTypeKeys.FEATURE_POOL_ELEMENT)) {
            final TypedKey<PlacedFeature> feature = Keys.parse(ServerRegistryKey.PLACED_FEATURE, string(object, "feature", ""));
            if (feature == null) {
                problems.warn("A feature element of pool " + pool.key().asString() + " has no valid feature");
                return null;
            }
            return new PoolElement.Feature(feature, projection);
        }
        if (type.equals(StructurePoolElementTypeKeys.EMPTY_POOL_ELEMENT)) {
            return PoolElement.Empty.INSTANCE;
        }
        problems.warn("Pool element type " + type.key().asString() + " (pool " + pool.key().asString() + ") is not supported");
        return null;
    }

    private ProcessorRef processorRef(final @Nullable JsonElement element, final TypedKey<TemplatePool> pool) {
        if (element == null || element.isJsonNull()) {
            return ProcessorRef.EMPTY;
        }
        if (element.isJsonPrimitive()) {
            final TypedKey<ProcessorList> id = Keys.parse(ServerRegistryKey.PROCESSOR_LIST, element.getAsString());
            return id == null ? ProcessorRef.EMPTY : new ProcessorRef(id, null);
        }
        return new ProcessorRef(null, processorParser.parseList(element, "pool " + pool.key().asString()));
    }

    private JigsawStructure parseStructure(final Key id, final JsonObject object) {
        final Set<TypedKey<BiomeDefinition>> biomes = biomeSet(object.get("biomes"));
        final TypedKey<TemplatePool> startPool = Keys.require(ServerRegistryKey.TEMPLATE_POOL, string(object, "start_pool", ""));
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
                object.has("start_height") ? HeightSource.parse(object.get("start_height")) : new HeightSource.Constant(new HeightAnchor.Absolute(0)),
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
        final TypedKey<PoolAliasBindingType> type = Keys.require(ServerRegistryKey.POOL_ALIAS_BINDING,
                string(object, "type", ""));
        if (type.equals(PoolAliasBindingTypeKeys.DIRECT)) {
            return new PoolAliasBinding.Direct(poolOrEmpty(object, "alias"), poolOrEmpty(object, "target"));
        }
        if (type.equals(PoolAliasBindingTypeKeys.RANDOM)) {
            final List<TypedKey<TemplatePool>> targets = new ArrayList<>();
            final List<Integer> weights = new ArrayList<>();
            for (final JsonElement target : object.getAsJsonArray("targets")) {
                targets.add(poolOrEmpty(target.getAsJsonObject(), "data"));
                weights.add(target.getAsJsonObject().get("weight").getAsInt());
            }
            return new PoolAliasBinding.RandomTarget(poolOrEmpty(object, "alias"), targets, weights);
        }
        if (type.equals(PoolAliasBindingTypeKeys.RANDOM_GROUP)) {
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
        final TypedKey<StructurePlacementType> type = Keys.require(ServerRegistryKey.STRUCTURE_PLACEMENT,
                string(placement, "type", ""));
        final StructurePlacement parsed;
        if (type.equals(StructurePlacementTypeKeys.RANDOM_SPREAD)) {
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
        } else if (type.equals(StructurePlacementTypeKeys.CONCENTRIC_RINGS)) {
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
            return biomeTag(TagKey.withRegistry(RegistryKey.BIOME, tag));
        }
        final Key key = Keys.parse(raw);
        return key == null ? Set.of() : Set.of(TypedKey.withRegistry(RegistryKey.BIOME, key));
    }

    public Set<TypedKey<BiomeDefinition>> biomeTag(final TagKey<BiomeDefinition> tag) {
        final Set<TypedKey<BiomeDefinition>> members = new HashSet<>();
        final Set<Key> resolved = resolveTag(contents.tags("worldgen/biome"), biomeTags, tag.key(), new HashSet<>(), "biome");
        for (final Key member : resolved) {
            members.add(TypedKey.withRegistry(RegistryKey.BIOME, member));
        }
        return members;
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
        final TypedKey<ProcessorList> id = ref.id();
        if (id == null) {
            return ProcessorList.EMPTY;
        }
        final ProcessorList list = processorLists.get(id);
        if (list == null) {
            problems.warn("Processor list " + id.key().asString() + " is not provided by any datapack; no processor is applied");
            return ProcessorList.EMPTY;
        }
        return list;
    }

    @Override
    public @Nullable TemplatePool pool(final TypedKey<TemplatePool> key) {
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

    private static TypedKey<TemplatePool> poolOrEmpty(final JsonObject object, final String member) {
        return Keys.parseOr(ServerRegistryKey.TEMPLATE_POOL, string(object, member, ""), TemplatePoolKeys.EMPTY);
    }

    private static String string(final JsonObject object, final String member, final String fallback) {
        final JsonElement element = object.get(member);
        return element == null || element.isJsonNull() ? fallback : element.getAsString();
    }

    public boolean isEmpty() {
        return contents.packs().isEmpty();
    }
}
