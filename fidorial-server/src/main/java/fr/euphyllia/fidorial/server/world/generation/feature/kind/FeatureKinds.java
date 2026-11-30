package fr.euphyllia.fidorial.server.world.generation.feature.kind;

import com.mojang.serialization.Codec;
import fr.euphyllia.fidorial.server.codecs.DispatchCodecs;
import fr.euphyllia.fidorial.server.registry.ServerRegistryKey;
import fr.euphyllia.fidorial.server.registry.data.worldgen.FeatureType;
import fr.euphyllia.fidorial.server.world.generation.feature.Feature;
import fr.euphyllia.fidorial.server.world.generation.feature.FeatureReference;
import fr.euphyllia.fidorial.server.world.generation.feature.PlacedReference;
import fr.euphyllia.fidorial.server.world.generation.feature.PlacedSet;

import java.util.ArrayList;
import java.util.List;

/**
 * Every kind of feature the decorations know, and the codecs that read them.
 */
public final class FeatureKinds {

    /**
     * Any feature written in place, by type.
     */
    public static final Codec<Feature.Definition> CODEC = Codec.lazyInitialized(() -> DispatchCodecs.byType(ServerRegistryKey.FEATURE_TYPE, types()));

    public static final Codec<FeatureReference> FEATURE = Codec.lazyInitialized(() -> FeatureReference.codec(CODEC));

    public static final Codec<PlacedReference> PLACED = Codec.lazyInitialized(() -> PlacedReference.codec(FEATURE));

    /**
     * A placed feature of the data: a feature and its placements.
     */
    public static final Codec<PlacedReference.Inline> PLACED_DEFINITION = Codec.lazyInitialized(() -> PlacedReference.inlineCodec(FEATURE));

    public static final Codec<PlacedSet> PLACED_SET = Codec.lazyInitialized(() -> PlacedSet.codec(PLACED));

    private FeatureKinds() {
    }

    private static List<DispatchCodecs.Typed<FeatureType, Feature.Definition>> types() {
        final List<DispatchCodecs.Typed<FeatureType, Feature.Definition>> types = new ArrayList<>();
        types.addAll(OreKinds.TYPES);
        types.addAll(WaterKinds.TYPES);
        types.addAll(SculkKinds.TYPES);
        types.addAll(CrevasseKinds.TYPES);
        types.addAll(SpeleothemKinds.TYPES);
        types.addAll(LogKinds.TYPES);
        types.addAll(CaveKinds.TYPES);
        types.addAll(EndKinds.TYPES);
        types.addAll(NetherKinds.TYPES);
        types.addAll(PlantKinds.TYPES);
        types.addAll(BasicKinds.TYPES);
        types.addAll(TerrainKinds.TYPES);
        types.addAll(TemplateKinds.TYPES);
        types.addAll(Trees.TYPES);
        return types;
    }
}
