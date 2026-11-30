package fr.euphyllia.fidorial.server.world.structure.processor;

import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import fr.euphyllia.fidorial.server.codecs.CommonCodecs;
import fr.euphyllia.fidorial.server.codecs.DispatchCodecs;
import fr.euphyllia.fidorial.server.codecs.RecordCodec;
import fr.euphyllia.fidorial.server.registry.ServerRegistryKey;
import fr.euphyllia.fidorial.server.registry.keys.worldgen.PosRuleTestTypeKeys;
import fr.euphyllia.fidorial.server.world.generation.random.LegacyRandom;
import fr.fidorial.world.block.data.Orientable;

import java.util.List;
import java.util.Locale;

public interface PosRuleTest {

    PosRuleTest ALWAYS_TRUE = (_, _, _, _, _, _, _, _, _, _) -> true;

    boolean test(int lx, int ly, int lz, int wx, int wy, int wz, int px, int py, int pz, LegacyRandom random);

    /**
     * A position test, as the data describes it.
     */
    sealed interface Definition {

        Codec<Definition> CODEC = Codec.lazyInitialized(() -> DispatchCodecs.byType(ServerRegistryKey.POS_RULE_TEST, "predicate_type", List.of(
                DispatchCodecs.Typed.of(PosRuleTestTypeKeys.ALWAYS_TRUE, AlwaysTrue.class, MapCodec.unit(AlwaysTrue::new)),
                DispatchCodecs.Typed.of(PosRuleTestTypeKeys.LINEAR_POS, LinearPos.class, LinearPos.CODEC),
                DispatchCodecs.Typed.of(PosRuleTestTypeKeys.AXIS_ALIGNED_LINEAR_POS, AxisAlignedLinearPos.class, AxisAlignedLinearPos.CODEC))));

        PosRuleTest compile();

        record AlwaysTrue() implements Definition {
            @Override
            public PosRuleTest compile() {
                return ALWAYS_TRUE;
            }
        }

        record LinearPos(float minChance, float maxChance, int minDist, int maxDist) implements Definition {
            static final MapCodec<LinearPos> CODEC = RecordCodec.builder(LinearPos.class)
                    .field("min_chance", LinearPos::minChance, Codec.FLOAT, 0.0F)
                    .field("max_chance", LinearPos::maxChance, Codec.FLOAT, 0.0F)
                    .field("min_dist", LinearPos::minDist, Codec.INT, 0)
                    .field("max_dist", LinearPos::maxDist, Codec.INT, 0)
                    .buildMap();

            @Override
            public PosRuleTest compile() {
                return (_, _, _, wx, wy, wz, px, py, pz, random) -> {
                    final int distance = Math.abs(wx - px) + Math.abs(wy - py) + Math.abs(wz - pz);
                    return random.nextFloat() <= chance(minChance, maxChance, distance, minDist, maxDist);
                };
            }
        }

        record AxisAlignedLinearPos(float minChance, float maxChance, int minDist, int maxDist, Orientable.Axis axis) implements Definition {
            private static final Codec<Orientable.Axis> AXIS = CommonCodecs.byId(Orientable.Axis.values(),
                    axis -> axis.name().toLowerCase(Locale.ROOT), "axis");

            static final MapCodec<AxisAlignedLinearPos> CODEC = RecordCodec.builder(AxisAlignedLinearPos.class)
                    .field("min_chance", AxisAlignedLinearPos::minChance, Codec.FLOAT, 0.0F)
                    .field("max_chance", AxisAlignedLinearPos::maxChance, Codec.FLOAT, 0.0F)
                    .field("min_dist", AxisAlignedLinearPos::minDist, Codec.INT, 0)
                    .field("max_dist", AxisAlignedLinearPos::maxDist, Codec.INT, 0)
                    .field("axis", AxisAlignedLinearPos::axis, AXIS, Orientable.Axis.Y)
                    .buildMap();

            @Override
            public PosRuleTest compile() {
                return (_, _, _, wx, wy, wz, px, py, pz, random) -> {
                    final int distance = switch (axis) {
                        case X -> Math.abs(px - wx);
                        case Y -> Math.abs(py - wy);
                        case Z -> Math.abs(pz - wz);
                    };
                    return random.nextFloat() <= chance(minChance, maxChance, distance, minDist, maxDist);
                };
            }
        }
    }

    /**
     * {@return the chance at a distance}: the minimum up to the nearest distance, the maximum from the farthest one,
     * and a straight line between them
     */
    private static float chance(final float minChance, final float maxChance, final int distance, final int minDist, final int maxDist) {
        final float delta = (float) (distance - minDist) / (maxDist - minDist);
        if (delta < 0.0F) {
            return minChance;
        }
        return delta > 1.0F ? maxChance : minChance + delta * (maxChance - minChance);
    }
}
