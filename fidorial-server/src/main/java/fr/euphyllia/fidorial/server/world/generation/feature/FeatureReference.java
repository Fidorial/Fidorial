package fr.euphyllia.fidorial.server.world.generation.feature;

import com.mojang.datafixers.util.Either;
import com.mojang.serialization.Codec;
import fr.euphyllia.fidorial.server.codecs.ReferenceCodecs;
import fr.euphyllia.fidorial.server.registry.ServerRegistryKey;
import fr.fidorial.registry.TypedKey;

/**
 * A feature named in the data, or written in place.
 */
public sealed interface FeatureReference {

    static Codec<FeatureReference> codec(final Codec<Feature.Definition> inline) {
        return Codec.either(ReferenceCodecs.key(ServerRegistryKey.FEATURE), inline).xmap(
                either -> either.map(Named::new, Inline::new),
                reference -> switch (reference) {
                    case Named(final TypedKey<Feature> id) -> Either.left(id);
                    case Inline(final Feature.Definition definition) -> Either.right(definition);
                });
    }

    record Named(TypedKey<Feature> id) implements FeatureReference {
    }

    record Inline(Feature.Definition definition) implements FeatureReference {
    }
}
