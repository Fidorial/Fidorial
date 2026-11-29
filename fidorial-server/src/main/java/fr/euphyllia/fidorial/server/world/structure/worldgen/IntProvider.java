package fr.euphyllia.fidorial.server.world.structure.worldgen;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import fr.euphyllia.fidorial.server.world.generation.random.LegacyRandom;
import fr.euphyllia.fidorial.server.world.structure.Keys;
import net.kyori.adventure.key.Key;

import java.util.ArrayList;
import java.util.List;

public interface IntProvider {

    int sample(LegacyRandom random);

    int maxValue();

    static IntProvider constant(final int value) {
        return new IntProvider() {
            @Override
            public int sample(final LegacyRandom random) {
                return value;
            }

            @Override
            public int maxValue() {
                return value;
            }
        };
    }

    static IntProvider parse(final JsonElement element) {
        if (element.isJsonPrimitive()) {
            return constant(element.getAsInt());
        }
        final JsonObject object = element.getAsJsonObject();
        final Key type = object.has("type")
                ? Keys.type(object.get("type").getAsString(), null) : ProviderTypes.CONSTANT;
        if (type.equals(ProviderTypes.UNIFORM)) {
            final JsonObject values = object.has("value") ? object.getAsJsonObject("value") : object;
            final int min = values.get("min_inclusive").getAsInt();
            final int max = values.get("max_inclusive").getAsInt();
            return new IntProvider() {
                @Override
                public int sample(final LegacyRandom random) {
                    return random.nextIntBetweenInclusive(min, max);
                }

                @Override
                public int maxValue() {
                    return max;
                }
            };
        }
        if (type.equals(ProviderTypes.BIASED_TO_BOTTOM)) {
            final JsonObject values = object.has("value") ? object.getAsJsonObject("value") : object;
            final int min = values.get("min_inclusive").getAsInt();
            final int max = values.get("max_inclusive").getAsInt();
            return new IntProvider() {
                @Override
                public int sample(final LegacyRandom random) {
                    return min + random.nextInt(random.nextInt(max - min + 1) + 1);
                }

                @Override
                public int maxValue() {
                    return max;
                }
            };
        }
        if (type.equals(ProviderTypes.CLAMPED) || type.equals(ProviderTypes.CLAMPED_NORMAL)) {
            final IntProvider source = object.has("source") ? parse(object.get("source")) : constant(
                    (object.get("min_inclusive").getAsInt() + object.get("max_inclusive").getAsInt()) / 2);
            final int min = object.get("min_inclusive").getAsInt();
            final int max = object.get("max_inclusive").getAsInt();
            return new IntProvider() {
                @Override
                public int sample(final LegacyRandom random) {
                    return Math.clamp(source.sample(random), min, max);
                }

                @Override
                public int maxValue() {
                    return Math.min(max, source.maxValue());
                }
            };
        }
        if (type.equals(ProviderTypes.WEIGHTED_LIST)) {
            final JsonArray distribution = object.getAsJsonArray("distribution");
            final List<IntProvider> providers = new ArrayList<>();
            final List<Integer> weights = new ArrayList<>();
            int total = 0;
            int max = Integer.MIN_VALUE;
            for (final JsonElement entry : distribution) {
                final JsonObject weighted = entry.getAsJsonObject();
                final IntProvider data = parse(weighted.get("data"));
                final int weight = weighted.get("weight").getAsInt();
                providers.add(data);
                weights.add(weight);
                total += weight;
                max = Math.max(max, data.maxValue());
            }
            final int totalWeight = total;
            final int maxValue = max;
            return new IntProvider() {
                @Override
                public int sample(final LegacyRandom random) {
                    if (totalWeight <= 0) {
                        return 0;
                    }
                    int roll = random.nextInt(totalWeight);
                    for (int i = 0; i < providers.size(); i++) {
                        roll -= weights.get(i);
                        if (roll < 0) {
                            return providers.get(i).sample(random);
                        }
                    }
                    return providers.getLast().sample(random);
                }

                @Override
                public int maxValue() {
                    return maxValue;
                }
            };
        }
        return constant(object.has("value") ? object.get("value").getAsInt() : 0);
    }
}
