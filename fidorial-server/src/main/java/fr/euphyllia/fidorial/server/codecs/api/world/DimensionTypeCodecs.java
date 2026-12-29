package fr.euphyllia.fidorial.server.codecs.api.world;

import com.google.gson.JsonElement;
import com.google.gson.JsonParser;
import com.mojang.datafixers.util.Either;
import com.mojang.serialization.Codec;
import com.mojang.serialization.JsonOps;
import fr.euphyllia.fidorial.server.codecs.CommonCodecs;
import fr.euphyllia.fidorial.server.codecs.RecordCodec;
import fr.euphyllia.fidorial.server.codecs.ReferenceCodecs;
import fr.fidorial.registry.RegistryKey;
import fr.fidorial.registry.TagKey;
import fr.fidorial.registry.TypedKey;
import fr.fidorial.registry.data.Timeline;
import fr.fidorial.world.dimension.CardinalLight;
import fr.fidorial.world.dimension.DimensionTypeDefinition;
import fr.fidorial.world.dimension.Skybox;
import fr.fidorial.world.dimension.TimelineReference;
import fr.fidorial.world.environment.EnvironmentAttributes;
import io.papermc.adventurex.nbt.dfu.BinaryTagOps;
import net.kyori.adventure.nbt.BinaryTag;
import net.kyori.adventure.nbt.CompoundBinaryTag;

import java.util.List;

public final class DimensionTypeCodecs {

    public static final Codec<Skybox> SKYBOX = CommonCodecs.byId(Skybox.values(), Skybox::id, "skybox");

    public static final Codec<CardinalLight> CARDINAL_LIGHT =
            CommonCodecs.byId(CardinalLight.values(), CardinalLight::id, "cardinal light");

    private static final Codec<Double> COORDINATE_SCALE = Codec.DOUBLE.validate(CommonCodecs.check(
            scale -> scale >= 0.00001D && scale <= 30_000_000.0D,
            scale -> "coordinate_scale out of range: " + scale
    ));

    private static final Codec<TimelineReference> SINGLE_TIMELINE = Codec.either(
            ReferenceCodecs.tag(RegistryKey.TIMELINE), ReferenceCodecs.key(RegistryKey.TIMELINE)
    ).xmap(
            either -> either.map(TimelineReference::tag, TimelineReference::id),
            timeline -> switch (timeline) {
                case TimelineReference.Id(final TypedKey<Timeline> key) -> Either.right(key);
                case TimelineReference.Tag(final TagKey<Timeline> key) -> Either.left(key);
            });

    private static final Codec<List<TimelineReference>> TIMELINES = Codec.either(
            SINGLE_TIMELINE.listOf(), SINGLE_TIMELINE
    ).xmap(
            either -> either.map(list -> list, List::of),
            list -> list.size() == 1 ? Either.right(list.getFirst()) : Either.left(list));

    private DimensionTypeCodecs() {
        throw new UnsupportedOperationException("DimensionTypeCodecs cannot be instantiated.");
    }

    public static Codec<DimensionTypeDefinition> codec(final TypedKey<DimensionTypeDefinition> key) {
        return RecordCodec.builder()
                .<DimensionTypeDefinition, TypedKey<DimensionTypeDefinition>>given(key)
                .required("coordinate_scale", DimensionTypeDefinition::coordinateScale, COORDINATE_SCALE)
                .required("has_skylight", DimensionTypeDefinition::hasSkylight, Codec.BOOL)
                .required("has_ceiling", DimensionTypeDefinition::hasCeiling, Codec.BOOL)
                .required("has_ender_dragon_fight", DimensionTypeDefinition::hasEnderDragonFight, Codec.BOOL)
                .required("ambient_light", DimensionTypeDefinition::ambientLight, Codec.FLOAT)
                .optional("has_fixed_time", DimensionTypeDefinition::hasFixedTime, Codec.BOOL, false)
                .required("monster_spawn_block_light_limit", DimensionTypeDefinition::monsterSpawnBlockLightLimit, Codec.intRange(0, 15))
                .required("monster_spawn_light_level", DimensionTypeDefinition::monsterSpawnLightLevel, IntProviderCodecs.INT_PROVIDER)
                .required("logical_height", DimensionTypeDefinition::logicalHeight, Codec.INT)
                .required("min_y", DimensionTypeDefinition::minY, Codec.INT)
                .required("height", DimensionTypeDefinition::height, Codec.INT)
                .required("infiniburn", DimensionTypeDefinition::infiniburn, ReferenceCodecs.tag(RegistryKey.BLOCK))
                .optional("skybox", DimensionTypeDefinition::skybox, SKYBOX, Skybox.OVERWORLD)
                .optional("cardinal_light", DimensionTypeDefinition::cardinalLight, CARDINAL_LIGHT, CardinalLight.DEFAULT)
                .optional("attributes", DimensionTypeDefinition::attributes, EnvironmentAttributeCodecs.ATTRIBUTES, EnvironmentAttributes.EMPTY)
                .nullable("default_clock", DimensionTypeDefinition::defaultClock, ReferenceCodecs.key(RegistryKey.WORLD_CLOCK))
                .optional("timelines", DimensionTypeDefinition::timelines, TIMELINES, List.of())
                .build(DimensionTypeDefinition.class);
    }

    public static CompoundBinaryTag encodeNbt(final DimensionTypeDefinition dimensionType) {
        final BinaryTag tag = codec(dimensionType.key())
                .encodeStart(BinaryTagOps.binaryTagOps(), dimensionType)
                .getOrThrow(message -> new IllegalStateException(
                        "Failed to encode dimension type " + dimensionType.key() + ": " + message));

        if (!(tag instanceof final CompoundBinaryTag compound)) {
            throw new IllegalStateException(
                    "Dimension type " + dimensionType.key() + " did not encode to a compound tag");
        }

        return compound;
    }

    public static DimensionTypeDefinition fromJson(final TypedKey<DimensionTypeDefinition> key, final String json) {
        final JsonElement element;
        try {
            element = JsonParser.parseString(json);
        } catch (final RuntimeException exception) {
            throw new IllegalArgumentException("Dimension type " + key + " is not valid JSON", exception);
        }

        return codec(key)
                .parse(JsonOps.INSTANCE, element)
                .getOrThrow(message -> new IllegalArgumentException(
                        "Failed to read dimension type " + key + ": " + message));
    }
}
