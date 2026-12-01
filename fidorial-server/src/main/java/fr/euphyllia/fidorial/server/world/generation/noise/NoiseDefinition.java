package fr.euphyllia.fidorial.server.world.generation.noise;

import com.google.gson.JsonElement;
import com.mojang.datafixers.util.Either;
import com.mojang.serialization.Codec;
import fr.euphyllia.fidorial.server.codecs.CommonCodecs;
import fr.euphyllia.fidorial.server.codecs.RecordCodec;
import fr.euphyllia.fidorial.server.world.generation.random.BitRandom;
import fr.euphyllia.fidorial.server.world.generation.random.PositionalRandom;
import fr.euphyllia.fidorial.server.world.generation.value.Values;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/**
 * The parameters of a named noise, as a data pack writes them: the first octave, how many octaves, their
 * relative weights, and how the result is scaled.
 *
 * <p>A noise built from these parameters is made of two copies of the same octaves, the second read at a
 * slightly higher frequency so that the lattices of the two never line up. The sum is scaled so that its spread
 * is about the same whatever the octaves: a third of the total weight, at one standard deviation.</p>
 *
 * @param baseAmplitude the weight of the first octave, before the others halve it one after the other
 * @param baseOctave    the first octave; octave {@code n} is read at frequency {@code 2^n}
 * @param octaveCount   how many octaves follow the first one, it included
 * @param scaling       how the octaves are scaled before they are summed
 * @param modifiers     an extra weight for each octave, all ones when empty; zero leaves an octave out
 */
public record NoiseDefinition(double baseAmplitude, int baseOctave, int octaveCount, Scaling scaling,
                              double[] modifiers) {

    // the second copy is read this much faster
    private static final double SECOND_COPY_FACTOR = 1.0181268882175227;
    // one octave of gradient noise spreads its values this much, at one standard deviation
    private static final double OCTAVE_DEVIATION = 0.2702247831245211;
    private static final double TARGET_DEVIATION = 1.0 / 3.0;
    // what building one octave takes from a stream, skipped for the octaves left out of a sequential build
    private static final int OCTAVE_DRAWS = 262;

    /**
     * How the octave weights are worked out.
     */
    public enum Scaling {
        /**
         * The weights are left as given.
         */
        NONE,
        /**
         * The first weight is raised so that the weights, halving from one octave to the next, sum to the base
         * amplitude.
         */
        NORMALIZED,
        /**
         * Like {@link #NORMALIZED}, with the overall factor of earlier releases, for the noises that still need
         * it.
         */
        LEGACY
    }

    private record Octave(int index, double frequency, double amplitude) {
    }

    private static final Codec<Scaling> SCALING_CODEC = Codec.either(Codec.BOOL, CommonCodecs.byId(new Scaling[] {Scaling.LEGACY}, _ -> "legacy", "scaling"))
            .xmap(written -> written.map(normalized -> normalized ? Scaling.NORMALIZED : Scaling.NONE, legacy -> legacy),
                    scaling -> scaling == Scaling.LEGACY ? Either.right(scaling) : Either.left(scaling == Scaling.NORMALIZED));

    public static final Codec<NoiseDefinition> CODEC = RecordCodec.builder(NoiseDefinition.class)
            .keys(RecordCodec.KeyStyle.UNCHECKED)
            .field("base_amplitude", NoiseDefinition::baseAmplitude, Codec.doubleRange(1.0E-5, 1000000.0), 1.0)
            .required("base_octave", NoiseDefinition::baseOctave, Codec.intRange(-32, 32))
            .field("octave_count", NoiseDefinition::octaveCount, Codec.intRange(1, 32), 1)
            .field("normalize", NoiseDefinition::scaling, SCALING_CODEC, Scaling.NORMALIZED)
            .field("amplitude_modifiers", NoiseDefinition::modifiers, Codec.doubleRange(0.0, 1000000.0).listOf(0, 32).xmap(
                    list -> list.stream().mapToDouble(Double::doubleValue).toArray(),
                    array -> Arrays.stream(array).boxed().toList()), new double[0])
            .validate(definition -> definition.modifiers().length == 0 || definition.modifiers().length == definition.octaveCount(),
                    definition -> "amplitude_modifiers has " + definition.modifiers().length + " entries for "
                            + definition.octaveCount() + " octaves")
            .build();

    /**
     * How the sum of the octaves is scaled.
     *
     * @param totalWeight the sum of the absolute weights of the octaves
     * @param scale       the factor applied to every weight
     */
    private record Normalization(double totalWeight, double scale) {
    }

    /**
     * Reads the parameters of a noise.
     */
    public static NoiseDefinition parse(final JsonElement element) {
        return Values.decode(CODEC, element);
    }

    private double modifier(final int index) {
        return modifiers.length == 0 ? 1.0 : modifiers[index];
    }

    private List<Octave> octaves(final double amplitudeAtBase, final boolean raiseFirst) {
        double frequency = Math.pow(2.0, baseOctave);
        double amplitude = amplitudeAtBase;
        if (raiseFirst) {
            amplitude = amplitudeAtBase * (Math.pow(0.5, -(octaveCount - 1)) / (Math.pow(0.5, -octaveCount) - 1.0));
        }
        final List<Octave> octaves = new ArrayList<>(octaveCount);
        for (int i = 0; i < octaveCount; i++) {
            final double weight = modifier(i);
            if (weight != 0.0) {
                octaves.add(new Octave(baseOctave + i, frequency, amplitude * weight));
            }
            frequency *= 2.0;
            amplitude *= 0.5;
        }
        return octaves;
    }

    private static double totalWeight(final List<Octave> octaves) {
        double total = 0.0;
        for (final Octave octave : octaves) {
            total += Math.abs(octave.amplitude());
        }
        return total;
    }

    /**
     * {@return the factor that brings the spread of the sum of both copies to a third of the total weight}
     */
    private static double scaleFor(final double totalWeight, final List<Octave> octaves) {
        double variance = 0.0;
        for (final Octave octave : octaves) {
            final double deviation = OCTAVE_DEVIATION * Math.abs(octave.amplitude());
            variance += deviation * deviation;
        }
        final double deviation = Math.sqrt(variance);
        if (deviation == 0.0) {
            return 0.0;
        }
        return totalWeight * TARGET_DEVIATION / (deviation * Math.sqrt(2.0));
    }

    /**
     * {@return the overall factor of earlier releases, which only looked at how many octaves the noise spans}
     */
    private double legacyScale(final double amplitude) {
        int first = Integer.MAX_VALUE;
        int last = Integer.MIN_VALUE;
        for (int i = 0; i < octaveCount; i++) {
            if (modifier(i) != 0.0) {
                first = Math.min(first, i);
                last = Math.max(last, i);
            }
        }
        final double expectedDeviation = 0.1 * (1.0 + 1.0 / (last - first + 1));
        return amplitude * 0.5 * TARGET_DEVIATION / expectedDeviation;
    }

    private Normalization normalization(final List<Octave> octaves) {
        final double totalWeight = totalWeight(octaves);
        final double scale = scaleFor(totalWeight, octaves);
        if (scaling == Scaling.LEGACY && scale != 0.0) {
            final double legacy = legacyScale(baseAmplitude);
            return new Normalization(totalWeight * (legacy / scale), legacy);
        }
        return new Normalization(totalWeight, scale);
    }

    /**
     * Builds the noise.
     *
     * @param random the stream of the noise, usually named after it; two positional factories are split from it,
     *               one per copy, and each octave of a copy is named after its index
     */
    public OctaveStack create(final BitRandom random) {
        final PositionalRandom first = random.splitPositional();
        final PositionalRandom second = random.splitPositional();
        final List<Octave> octaves = octaves(baseAmplitude, scaling != Scaling.NONE);
        final Normalization normalization = normalization(octaves);

        final OctaveStack.Builder stack = OctaveStack.builder();
        for (final Octave octave : octaves) {
            final String name = "octave_" + octave.index();
            final float weight = (float) (normalization.scale() * octave.amplitude());
            stack.add(new PerlinOctave(first.named(name)), octave.frequency(), weight);
            stack.add(new PerlinOctave(second.named(name)), octave.frequency() * SECOND_COPY_FACTOR, weight);
        }
        // six times the expected spread: in practice the noise never leaves it
        return stack.bound((float) (normalization.totalWeight() * TARGET_DEVIATION * 6.0)).build();
    }

    /**
     * Builds the noise the way the climate noises of the nether still are: the octaves of both copies are drawn
     * one after the other from a single stream, and their weights halve from the widest octave without the first
     * one being raised.
     *
     * @throws IllegalArgumentException when an octave is finer than octave zero, which this build cannot draw
     */
    public OctaveStack createSequential(final BitRandom random) {
        final OctaveStack first = sequentialCopy(random);
        final OctaveStack second = sequentialCopy(random);
        final float weight = (float) (normalization(octaves(baseAmplitude, scaling != Scaling.NONE)).scale() * baseAmplitude);
        return OctaveStack.builder()
                .addStack(first, 1.0, weight)
                .addStack(second, SECOND_COPY_FACTOR, weight)
                .build();
    }

    /**
     * {@return one copy of a sequential build}: octave zero is drawn first, then the coarser ones down to the
     * first octave of the noise; an octave left out still uses up its draws
     */
    private OctaveStack sequentialCopy(final BitRandom random) {
        final int zero = -baseOctave;
        if (zero < octaveCount - 1) {
            throw new IllegalArgumentException("A noise built sequentially cannot have octaves finer than octave zero");
        }
        final PerlinOctave[] levels = new PerlinOctave[octaveCount];
        final PerlinOctave zeroOctave = new PerlinOctave(random);
        if (zero < octaveCount && modifier(zero) != 0.0) {
            levels[zero] = zeroOctave;
        }
        for (int index = zero - 1; index >= 0; index--) {
            if (index < octaveCount && modifier(index) != 0.0) {
                levels[index] = new PerlinOctave(random);
            } else {
                random.skip(OCTAVE_DRAWS);
            }
        }

        final OctaveStack.Builder stack = OctaveStack.builder();
        double frequency = Math.pow(2.0, baseOctave);
        double weight = Math.pow(2.0, octaveCount - 1) / (Math.pow(2.0, octaveCount) - 1.0);
        for (int index = 0; index < octaveCount; index++) {
            if (levels[index] != null) {
                stack.add(levels[index], frequency, (float) (weight * modifier(index)));
            }
            frequency *= 2.0;
            weight /= 2.0;
        }
        return stack.build();
    }
}
