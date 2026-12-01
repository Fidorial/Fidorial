package fr.euphyllia.fidorial.server.world.generation.feature;

import com.mojang.datafixers.util.Either;
import com.mojang.serialization.Codec;
import fr.euphyllia.fidorial.server.codecs.CommonCodecs;
import fr.euphyllia.fidorial.server.codecs.ReferenceCodecs;
import fr.euphyllia.fidorial.server.registry.ServerRegistryKey;
import fr.fidorial.registry.TagKey;

import java.util.List;

/**
 * Placed features given by a tag, or listed, at least one.
 */
public sealed interface PlacedSet {

    static Codec<PlacedSet> codec(final Codec<PlacedReference> placed) {
        final Codec<List<PlacedReference>> listed = Codec.withAlternative(placed.listOf(), placed.xmap(List::of, List::getFirst))
                .validate(CommonCodecs.check(entries -> !entries.isEmpty(), _ -> "Expected at least one placed feature"));
        return Codec.either(ReferenceCodecs.tag(ServerRegistryKey.PLACED_FEATURE), listed).xmap(
                either -> either.map(Tagged::new, Listed::new),
                set -> switch (set) {
                    case Tagged(final TagKey<PlacedFeature> tag) -> Either.left(tag);
                    case Listed(final List<PlacedReference> entries) -> Either.right(entries);
                });
    }

    record Tagged(TagKey<PlacedFeature> tag) implements PlacedSet {
    }

    record Listed(List<PlacedReference> entries) implements PlacedSet {
    }
}
