package fr.euphyllia.fidorial.server.codecs.api.world;

import com.mojang.datafixers.util.Either;
import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import fr.euphyllia.fidorial.server.codecs.DispatchCodecs;
import fr.euphyllia.fidorial.server.codecs.RecordCodec;
import fr.euphyllia.fidorial.server.registry.ServerRegistryKey;
import fr.euphyllia.fidorial.server.registry.keys.worldgen.IntProviderTypeKeys;
import fr.fidorial.world.dimension.IntProvider;

import java.util.List;

public final class IntProviderCodecs {

    public static final MapCodec<IntProvider.Uniform> UNIFORM = RecordCodec.builder()
            .required("min_inclusive", IntProvider.Uniform::minInclusive, Codec.INT)
            .required("max_inclusive", IntProvider.Uniform::maxInclusive, Codec.INT)
            .buildMap(IntProvider.Uniform::new);

    public static final Codec<IntProvider> INT_PROVIDER =
            Codec.recursive("fidorial:int_provider", IntProviderCodecs::createCodec);

    private IntProviderCodecs() {
        throw new UnsupportedOperationException("IntProviderCodecs cannot be instantiated.");
    }

    private static Codec<IntProvider> createCodec(final Codec<IntProvider> self) {
        final MapCodec<IntProvider.Constant> constantCodec = RecordCodec.builder()
                .required("value", IntProvider.Constant::value, Codec.INT)
                .buildMap(IntProvider.Constant::new);

        final MapCodec<IntProvider.BiasedToBottom> biasedCodec = RecordCodec.builder()
                .required("min_inclusive", IntProvider.BiasedToBottom::minInclusive, Codec.INT)
                .required("max_inclusive", IntProvider.BiasedToBottom::maxInclusive, Codec.INT)
                .buildMap(IntProvider.BiasedToBottom::new);

        final MapCodec<IntProvider.VeryBiasedToBottom> veryBiasedCodec = RecordCodec.builder()
                .required("min_inclusive", IntProvider.VeryBiasedToBottom::minInclusive, Codec.INT)
                .required("max_inclusive", IntProvider.VeryBiasedToBottom::maxInclusive, Codec.INT)
                .buildMap(IntProvider.VeryBiasedToBottom::new);

        final MapCodec<IntProvider.Trapezoid> trapezoidCodec = RecordCodec.builder()
                .required("min", IntProvider.Trapezoid::min, Codec.INT)
                .required("max", IntProvider.Trapezoid::max, Codec.INT)
                .required("plateau", IntProvider.Trapezoid::plateau, Codec.INT)
                .buildMap(IntProvider.Trapezoid::new);

        final MapCodec<IntProvider.Clamped> clampedCodec = RecordCodec.builder()
                .required("min_inclusive", IntProvider.Clamped::minInclusive, Codec.INT)
                .required("max_inclusive", IntProvider.Clamped::maxInclusive, Codec.INT)
                .required("source", IntProvider.Clamped::source, self)
                .buildMap(IntProvider.Clamped::new);

        final MapCodec<IntProvider.ClampedNormal> clampedNormalCodec = RecordCodec.builder()
                .required("mean", IntProvider.ClampedNormal::mean, Codec.FLOAT)
                .required("deviation", IntProvider.ClampedNormal::deviation, Codec.FLOAT)
                .required("min_inclusive", IntProvider.ClampedNormal::minInclusive, Codec.INT)
                .required("max_inclusive", IntProvider.ClampedNormal::maxInclusive, Codec.INT)
                .buildMap(IntProvider.ClampedNormal::new);

        final Codec<IntProvider.WeightedList.Entry> entryCodec = RecordCodec.builder()
                .required("data", IntProvider.WeightedList.Entry::data, self)
                .required("weight", IntProvider.WeightedList.Entry::weight, Codec.INT)
                .build(IntProvider.WeightedList.Entry::new);

        final MapCodec<IntProvider.WeightedList> weightedListCodec = RecordCodec.builder()
                .required("distribution", IntProvider.WeightedList::distribution, entryCodec.listOf())
                .buildMap(IntProvider.WeightedList::new);

        final Codec<IntProvider> dispatch = DispatchCodecs.byType(ServerRegistryKey.INT_PROVIDER_TYPE, List.of(
                DispatchCodecs.Typed.of(IntProviderTypeKeys.CONSTANT, IntProvider.Constant.class, constantCodec),
                DispatchCodecs.Typed.of(IntProviderTypeKeys.UNIFORM, IntProvider.Uniform.class, UNIFORM),
                DispatchCodecs.Typed.of(IntProviderTypeKeys.BIASED_TO_BOTTOM, IntProvider.BiasedToBottom.class, biasedCodec),
                DispatchCodecs.Typed.of(IntProviderTypeKeys.VERY_BIASED_TO_BOTTOM, IntProvider.VeryBiasedToBottom.class, veryBiasedCodec),
                DispatchCodecs.Typed.of(IntProviderTypeKeys.TRAPEZOID, IntProvider.Trapezoid.class, trapezoidCodec),
                DispatchCodecs.Typed.of(IntProviderTypeKeys.CLAMPED, IntProvider.Clamped.class, clampedCodec),
                DispatchCodecs.Typed.of(IntProviderTypeKeys.CLAMPED_NORMAL, IntProvider.ClampedNormal.class, clampedNormalCodec),
                DispatchCodecs.Typed.of(IntProviderTypeKeys.WEIGHTED_LIST, IntProvider.WeightedList.class, weightedListCodec)));

        return Codec.either(Codec.INT, dispatch).xmap(
                either -> either.map(IntProvider.Constant::new, provider -> provider),
                provider -> provider instanceof IntProvider.Constant(final int value)
                        ? Either.left(value)
                        : Either.right(provider));
    }
}
