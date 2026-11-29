package fr.euphyllia.fidorial.server.world.structure.worldgen;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import fr.euphyllia.fidorial.server.world.generation.random.LegacyRandom;
import fr.euphyllia.fidorial.server.world.structure.Keys;
import net.kyori.adventure.key.Key;

public interface HeightProvider {

    int sample(LegacyRandom random, int minY, int height);

    static int anchor(final JsonElement element, final int minY, final int height) {
        if (element.isJsonPrimitive()) {
            return element.getAsInt();
        }
        final JsonObject object = element.getAsJsonObject();
        if (object.has("absolute")) {
            return object.get("absolute").getAsInt();
        }
        if (object.has("above_bottom")) {
            return minY + object.get("above_bottom").getAsInt();
        }
        if (object.has("below_top")) {
            return minY + height - 1 - object.get("below_top").getAsInt();
        }
        return 0;
    }

    static HeightProvider parse(final JsonElement element) {
        if (element.isJsonPrimitive()) {
            final int value = element.getAsInt();
            return (random, minY, height) -> value;
        }
        final JsonObject object = element.getAsJsonObject();
        if (!object.has("type")) {
            return (random, minY, height) -> anchor(object, minY, height);
        }
        final Key type = Keys.type(object.get("type").getAsString(), null);
        if (type.equals(ProviderTypes.UNIFORM)) {
            return (random, minY, height) -> {
                final int min = anchor(object.get("min_inclusive"), minY, height);
                final int max = anchor(object.get("max_inclusive"), minY, height);
                return min > max ? min : random.nextIntBetweenInclusive(min, max);
            };
        }
        if (type.equals(ProviderTypes.BIASED_TO_BOTTOM)) {
            return (random, minY, height) -> {
                final int min = anchor(object.get("min_inclusive"), minY, height);
                final int max = anchor(object.get("max_inclusive"), minY, height);
                final int inner = object.has("inner") ? object.get("inner").getAsInt() : 1;
                if (max - min - inner + 1 <= 0) {
                    return min;
                }
                final int k = random.nextInt(max - min - inner + 1);
                return random.nextInt(k + inner) + min;
            };
        }
        if (type.equals(ProviderTypes.VERY_BIASED_TO_BOTTOM)) {
            return (random, minY, height) -> {
                final int min = anchor(object.get("min_inclusive"), minY, height);
                final int max = anchor(object.get("max_inclusive"), minY, height);
                final int inner = object.has("inner") ? object.get("inner").getAsInt() : 1;
                if (max - min - inner + 1 <= 0) {
                    return min;
                }
                final int k = random.nextIntBetweenInclusive(min + inner, max);
                final int l = random.nextIntBetweenInclusive(min, k - 1);
                return random.nextIntBetweenInclusive(min, l - 1 + inner);
            };
        }
        if (type.equals(ProviderTypes.TRAPEZOID)) {
            return (random, minY, height) -> {
                final int min = anchor(object.get("min_inclusive"), minY, height);
                final int max = anchor(object.get("max_inclusive"), minY, height);
                final int plateau = object.has("plateau") ? object.get("plateau").getAsInt() : 0;
                final int span = max - min;
                if (plateau >= span) {
                    return random.nextIntBetweenInclusive(min, max);
                }
                final int side = (span - plateau) / 2;
                return min + random.nextIntBetweenInclusive(0, span - side) + random.nextIntBetweenInclusive(0, side);
            };
        }
        return (random, minY, height) -> anchor(object.has("value") ? object.get("value") : object, minY, height);
    }
}
