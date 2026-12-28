package fr.euphyllia.fidorial.server.codecs.api.world;

import com.google.gson.JsonElement;
import com.google.gson.JsonParser;
import com.mojang.serialization.Codec;
import com.mojang.serialization.JsonOps;
import fr.euphyllia.fidorial.server.codecs.CommonCodecs;
import fr.euphyllia.fidorial.server.codecs.RecordCodec;
import fr.fidorial.registry.TypedKey;
import fr.fidorial.world.biome.BiomeDefinition;
import fr.fidorial.world.biome.BiomeEffects;
import fr.fidorial.world.biome.GrassColorModifier;
import fr.fidorial.world.biome.TemperatureModifier;
import fr.fidorial.world.environment.EnvironmentAttributes;
import io.papermc.adventurex.nbt.dfu.BinaryTagOps;
import net.kyori.adventure.key.Key;
import net.kyori.adventure.nbt.BinaryTag;
import net.kyori.adventure.nbt.CompoundBinaryTag;

public final class BiomeCodecs {

    public static final Codec<TemperatureModifier> TEMPERATURE_MODIFIER =
            CommonCodecs.byId(TemperatureModifier.values(), TemperatureModifier::id, "temperature modifier");

    public static final Codec<GrassColorModifier> GRASS_COLOR_MODIFIER =
            CommonCodecs.byId(GrassColorModifier.values(), GrassColorModifier::id, "grass color modifier");

    public static final Codec<Key> PARTICLE_OPTIONS = CommonCodecs.KEY_CODEC.fieldOf("type").codec();

    public static final Codec<BiomeEffects> EFFECTS = RecordCodec.builder()
            .required("water_color", BiomeEffects::waterColor, CommonCodecs.RGB_COLOR)
            .nullable("foliage_color", BiomeEffects::foliageColor, CommonCodecs.RGB_COLOR)
            .nullable("grass_color", BiomeEffects::grassColor, CommonCodecs.RGB_COLOR)
            .nullable("dry_foliage_color", BiomeEffects::dryFoliageColor, CommonCodecs.RGB_COLOR)
            .optional("grass_color_modifier", BiomeEffects::grassColorModifier, GRASS_COLOR_MODIFIER, GrassColorModifier.NONE)
            .build(BiomeEffects::new);

    private BiomeCodecs() {
        throw new UnsupportedOperationException("BiomeCodecs cannot be instantiated.");
    }

    public static Codec<BiomeDefinition> codec(final TypedKey<BiomeDefinition> key) {
        return RecordCodec.builder()
                .<BiomeDefinition, TypedKey<BiomeDefinition>>given(key)
                .required("has_precipitation", BiomeDefinition::hasPrecipitation, Codec.BOOL)
                .required("temperature", BiomeDefinition::temperature, Codec.FLOAT)
                .optional("temperature_modifier", BiomeDefinition::temperatureModifier, TEMPERATURE_MODIFIER, TemperatureModifier.NONE)
                .required("downfall", BiomeDefinition::downfall, Codec.FLOAT)
                .required("effects", BiomeDefinition::effects, EFFECTS)
                .optional("attributes", BiomeDefinition::attributes, EnvironmentAttributeCodecs.ATTRIBUTES, EnvironmentAttributes.EMPTY)
                .build(BiomeDefinition::new);
    }

    public static CompoundBinaryTag encodeNbt(final BiomeDefinition biome) {
        final BinaryTag tag = codec(biome.key())
                .encodeStart(BinaryTagOps.binaryTagOps(), biome)
                .getOrThrow(message -> new IllegalStateException(
                        "Failed to encode biome " + biome.key() + ": " + message));

        if (!(tag instanceof final CompoundBinaryTag compound)) {
            throw new IllegalStateException("Biome " + biome.key() + " did not encode to a compound tag");
        }

        return compound;
    }

    public static BiomeDefinition fromJson(final TypedKey<BiomeDefinition> key, final String json) {
        final JsonElement element;
        try {
            element = JsonParser.parseString(json);
        } catch (final RuntimeException exception) {
            throw new IllegalArgumentException("Biome " + key + " is not valid JSON", exception);
        }

        return codec(key)
                .parse(JsonOps.INSTANCE, element)
                .getOrThrow(message -> new IllegalArgumentException(
                        "Failed to read biome " + key + ": " + message));
    }
}
