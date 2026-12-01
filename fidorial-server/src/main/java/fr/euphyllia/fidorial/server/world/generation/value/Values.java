package fr.euphyllia.fidorial.server.world.generation.value;

import com.google.gson.JsonElement;
import com.mojang.serialization.Codec;
import com.mojang.serialization.JsonOps;
import fr.euphyllia.fidorial.server.world.generation.random.BitRandom;

/**
 * Small helpers shared by the value sources.
 */
public final class Values {

    private Values() {
    }

    /**
     * {@return a value of the data, read with a codec}
     */
    public static <T> T decode(final Codec<T> codec, final JsonElement element) {
        return codec.parse(JsonOps.INSTANCE, element).getOrThrow(IllegalArgumentException::new);
    }

    /**
     * {@return the index of a weighted entry}: one draw below the total weight, then the entries are walked until
     * their cumulated weight passes it
     */
    public static int pickWeighted(final BitRandom random, final int[] weights, final int totalWeight) {
        if (totalWeight <= 0) {
            throw new IllegalStateException("A weighted list needs a positive total weight");
        }
        int selection = random.nextInt(totalWeight);
        for (int i = 0; i < weights.length; i++) {
            selection -= weights[i];
            if (selection < 0) {
                return i;
            }
        }
        return weights.length - 1;
    }
}
