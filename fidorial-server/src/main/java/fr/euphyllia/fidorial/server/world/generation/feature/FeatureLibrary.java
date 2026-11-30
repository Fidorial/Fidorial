package fr.euphyllia.fidorial.server.world.generation.feature;

import com.google.gson.JsonElement;
import fr.euphyllia.fidorial.server.world.chunk.BlockState;
import fr.euphyllia.fidorial.server.world.generation.feature.kind.FeatureKinds;
import fr.euphyllia.fidorial.server.world.generation.value.Values;
import fr.fidorial.registry.KeySet;
import fr.fidorial.registry.TagKey;
import fr.fidorial.registry.TypedKey;
import fr.fidorial.registry.data.BlockStateProvider;
import fr.fidorial.world.biome.BiomeDefinition;
import fr.fidorial.world.block.BlockData;
import fr.fidorial.world.block.BlockType;
import net.kyori.adventure.text.logger.slf4j.ComponentLogger;

import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

/**
 * Turns the features, placements, block tests and state sources of the data into objects, each named entry
 * once.
 *
 * <p>Thread-safe: the named entries are built under a lock, then shared.</p>
 */
public final class FeatureLibrary {

    private static final ComponentLogger LOGGER = ComponentLogger.logger(FeatureLibrary.class);

    private final DecorationContext context;
    private final Map<TypedKey<PlacedFeature>, PlacedFeature> placed = new ConcurrentHashMap<>();
    private final Map<TypedKey<Feature>, Feature> configured = new ConcurrentHashMap<>();
    private final Map<TypedKey<BlockStateProvider>, StateSource> namedSources = new ConcurrentHashMap<>();
    private final Set<String> reported = ConcurrentHashMap.newKeySet();

    FeatureLibrary(final DecorationContext context) {
        this.context = context;
    }

    public DecorationContext context() {
        return context;
    }

    /**
     * Warns once that a type is not known; what it stands for then does nothing.
     */
    public void unsupported(final String what, final String type) {
        if (reported.add(what + ' ' + type)) {
            LOGGER.warn("Unknown {} type {}: it is left out", what, type);
        }
    }

    /**
     * Warns once that a definition cannot be read; what it stands for then does nothing.
     */
    public void invalid(final String what, final String message) {
        if (reported.add(what + ' ' + message)) {
            LOGGER.warn("Invalid {}: it is left out: {}", what, message);
        }
    }

    /**
     * {@return a placed feature of the data, built once}
     */
    public PlacedFeature placed(final TypedKey<PlacedFeature> id) {
        final PlacedFeature known = placed.get(id);
        return known != null ? known : buildPlaced(id);
    }

    private synchronized PlacedFeature buildPlaced(final TypedKey<PlacedFeature> id) {
        final PlacedFeature known = placed.get(id);
        if (known != null) {
            return known;
        }
        PlacedFeature built;
        try {
            final PlacedReference.Inline definition = Values.decode(FeatureKinds.PLACED_DEFINITION, context.data().get(id));
            built = new PlacedFeature(id.key().asString(), feature(definition.feature()), compile(definition.placement()));
        } catch (final RuntimeException exception) {
            LOGGER.warn("The placed feature {} cannot be read: it is left out", id.key().asString(), exception);
            built = new PlacedFeature(id.key().asString(), Feature.NOTHING, List.of());
        }
        placed.put(id, built);
        return built;
    }

    private List<Placement> compile(final List<Placement.Definition> placements) {
        return placements.stream().map(definition -> definition.compile(this)).toList();
    }

    public Feature feature(final FeatureReference reference) {
        return switch (reference) {
            case FeatureReference.Named(final TypedKey<Feature> id) -> feature(id);
            case FeatureReference.Inline(final Feature.Definition definition) -> definition.compile(this);
        };
    }

    public List<PlacedFeature> placed(final PlacedSet set) {
        return switch (set) {
            case PlacedSet.Tagged(final TagKey<PlacedFeature> tag) ->
                    context.data().tag(tag).stream().map(this::placed).toList();
            case PlacedSet.Listed(final List<PlacedReference> entries) -> entries.stream().map(this::placed).toList();
        };
    }

    public PlacedFeature placed(final PlacedReference reference) {
        return switch (reference) {
            case PlacedReference.Named(final TypedKey<PlacedFeature> id) -> placed(id);
            case PlacedReference.Inline(final FeatureReference feature, final List<Placement.Definition> placement) ->
                    new PlacedFeature("", feature(feature), compile(placement));
        };
    }

    /**
     * {@return a configured feature named in the data, built once}
     */
    public synchronized Feature feature(final TypedKey<Feature> id) {
        final Feature known = configured.get(id);
        if (known != null) {
            return known;
        }
        Feature built;
        try {
            built = Values.decode(FeatureKinds.CODEC, context.data().get(id)).compile(this);
        } catch (final IllegalArgumentException failure) {
            invalid("feature " + id.key().asString(), String.valueOf(failure.getMessage()));
            built = Feature.NOTHING;
        }
        configured.put(id, built);
        return built;
    }

    private StateSource source(final JsonElement element) {
        try {
            return Values.decode(StateSource.Definition.CODEC, element).compile(this);
        } catch (final IllegalArgumentException failure) {
            invalid("state source", String.valueOf(failure.getMessage()));
            return (_, _, _, _, _) -> StateSource.NONE;
        }
    }

    public synchronized StateSource source(final TypedKey<BlockStateProvider> id) {
        final StateSource known = namedSources.get(id);
        if (known != null) {
            return known;
        }
        final StateSource built = source(context.data().get(id));
        namedSources.put(id, built);
        return built;
    }

    public char state(final BlockData state) {
        return context.states().palette().id(BlockState.of(state));
    }

    /**
     * {@return the number of the default state of a block}
     */
    public char state(final TypedKey<BlockType> block) {
        return context.states().palette().id(context.blocks().state(block));
    }

    public StateFlags.Membership blockSet(final KeySet<BlockType> blocks) {
        final Optional<TagKey<BlockType>> tag = blocks.tag();
        return tag.isPresent() ? context.states().membership(tag.get()) : context.states().membership(blocks.keys());
    }

    /**
     * {@return the default states of the blocks of a set, in the order it lists them}
     */
    public char[] blockList(final KeySet<BlockType> blocks) {
        final List<TypedKey<BlockType>> keys = context.data().keys(blocks);
        final char[] ids = new char[keys.size()];
        for (int i = 0; i < ids.length; i++) {
            ids[i] = context.states().palette().id(context.blocks().state(keys.get(i)));
        }
        return ids;
    }

    /**
     * {@return the biomes of a set: one biome, a list, or a tag}
     */
    public Set<TypedKey<BiomeDefinition>> biomes(final KeySet<BiomeDefinition> biomes) {
        return Set.copyOf(context.data().keys(biomes));
    }
}
