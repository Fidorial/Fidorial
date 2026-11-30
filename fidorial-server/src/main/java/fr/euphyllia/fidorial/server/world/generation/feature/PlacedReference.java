package fr.euphyllia.fidorial.server.world.generation.feature;

import com.mojang.datafixers.util.Either;
import com.mojang.serialization.Codec;
import fr.euphyllia.fidorial.server.codecs.RecordCodec;
import fr.euphyllia.fidorial.server.codecs.ReferenceCodecs;
import fr.euphyllia.fidorial.server.registry.ServerRegistryKey;
import fr.fidorial.registry.TypedKey;

import java.util.List;

/**
 * A placed feature named in the data, or written in place.
 */
public sealed interface PlacedReference {

    static Codec<Inline> inlineCodec(final Codec<FeatureReference> feature) {
        return RecordCodec.builder(Inline.class)
                .required("feature", Inline::feature, feature)
                .required("placement", Inline::placement, Placement.Definition.CODEC.listOf())
                .build();
    }

    static Codec<PlacedReference> codec(final Codec<FeatureReference> feature) {
        return Codec.either(ReferenceCodecs.key(ServerRegistryKey.PLACED_FEATURE), inlineCodec(feature)).xmap(
                either -> either.map(Named::new, placed -> placed),
                reference -> switch (reference) {
                    case Named(final TypedKey<PlacedFeature> id) -> Either.left(id);
                    case final Inline placed -> Either.right(placed);
                });
    }

    record Named(TypedKey<PlacedFeature> id) implements PlacedReference {
    }

    record Inline(FeatureReference feature, List<Placement.Definition> placement) implements PlacedReference {
    }
}
