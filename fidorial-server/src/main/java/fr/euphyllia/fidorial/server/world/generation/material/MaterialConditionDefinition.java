package fr.euphyllia.fidorial.server.world.generation.material;

import com.mojang.datafixers.util.Either;
import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import fr.euphyllia.fidorial.server.codecs.CommonCodecs;
import fr.euphyllia.fidorial.server.codecs.DispatchCodecs;
import fr.euphyllia.fidorial.server.codecs.RecordCodec;
import fr.euphyllia.fidorial.server.codecs.ReferenceCodecs;
import fr.euphyllia.fidorial.server.registry.ServerRegistryKey;
import fr.euphyllia.fidorial.server.registry.keys.worldgen.MaterialConditionTypeKeys;
import fr.euphyllia.fidorial.server.world.generation.noise.NoiseDefinition;
import fr.euphyllia.fidorial.server.world.generation.value.HeightAnchor;
import fr.fidorial.registry.KeySet;
import fr.fidorial.registry.RegistryKey;
import fr.fidorial.registry.TypedKey;
import fr.fidorial.world.biome.BiomeDefinition;
import net.kyori.adventure.key.Key;

import java.util.List;
import java.util.Locale;

/**
 * A condition of the material rules as the data writes it: a named one, or one written in place.
 */
public sealed interface MaterialConditionDefinition {

    Codec<MaterialConditionDefinition> CODEC = Codec.lazyInitialized(() -> {
        final Codec<MaterialConditionDefinition> typed = DispatchCodecs.byType(ServerRegistryKey.MATERIAL_CONDITION_TYPE, List.of(
                DispatchCodecs.Typed.of(MaterialConditionTypeKeys.BIOME, Biome.class, Biome.CODEC),
                DispatchCodecs.Typed.of(MaterialConditionTypeKeys.NOISE_THRESHOLD, NoiseThreshold.class, NoiseThreshold.CODEC),
                DispatchCodecs.Typed.of(MaterialConditionTypeKeys.VERTICAL_GRADIENT, VerticalGradient.class, VerticalGradient.CODEC),
                DispatchCodecs.Typed.of(MaterialConditionTypeKeys.Y_ABOVE, YAbove.class, YAbove.CODEC),
                DispatchCodecs.Typed.of(MaterialConditionTypeKeys.WATER, Water.class, Water.CODEC),
                DispatchCodecs.Typed.of(MaterialConditionTypeKeys.TEMPERATURE, Temperature.class, MapCodec.unit(Temperature::new)),
                DispatchCodecs.Typed.of(MaterialConditionTypeKeys.STEEP, Steep.class, MapCodec.unit(Steep::new)),
                DispatchCodecs.Typed.of(MaterialConditionTypeKeys.NOT, Not.class, Not.CODEC),
                DispatchCodecs.Typed.of(MaterialConditionTypeKeys.HOLE, Hole.class, MapCodec.unit(Hole::new)),
                DispatchCodecs.Typed.of(MaterialConditionTypeKeys.ABOVE_PRELIMINARY_SURFACE, AbovePreliminarySurface.class,
                        MapCodec.unit(AbovePreliminarySurface::new)),
                DispatchCodecs.Typed.of(MaterialConditionTypeKeys.STONE_DEPTH, StoneDepth.class, StoneDepth.CODEC)));
        return Codec.either(ReferenceCodecs.key(ServerRegistryKey.MATERIAL_CONDITION), typed).xmap(
                either -> either.map(Named::new, condition -> condition),
                condition -> condition instanceof Named(final TypedKey<MaterialConditionDefinition> id) ? Either.left(id) : Either.right(condition));
    });

    record Named(TypedKey<MaterialConditionDefinition> id) implements MaterialConditionDefinition {
    }

    record Biome(KeySet<BiomeDefinition> biomeIs) implements MaterialConditionDefinition {
        static final MapCodec<Biome> CODEC = RecordCodec.builder(Biome.class)
                .required("biome_is", Biome::biomeIs, ReferenceCodecs.keySet(RegistryKey.BIOME))
                .buildMap();
    }

    record NoiseThreshold(TypedKey<NoiseDefinition> noise, double minThreshold, double maxThreshold, boolean is3d) implements MaterialConditionDefinition {
        static final MapCodec<NoiseThreshold> CODEC = RecordCodec.builder(NoiseThreshold.class)
                .keys(RecordCodec.KeyStyle.UNCHECKED)
                .required("noise", NoiseThreshold::noise, ReferenceCodecs.key(ServerRegistryKey.NOISE))
                .required("min_threshold", NoiseThreshold::minThreshold, Codec.DOUBLE)
                .required("max_threshold", NoiseThreshold::maxThreshold, Codec.DOUBLE)
                .field("is_3d", NoiseThreshold::is3d, Codec.BOOL, false)
                .buildMap();
    }

    record VerticalGradient(Key randomName, HeightAnchor trueAtAndBelow, HeightAnchor falseAtAndAbove) implements MaterialConditionDefinition {
        static final MapCodec<VerticalGradient> CODEC = RecordCodec.builder(VerticalGradient.class)
                .required("random_name", VerticalGradient::randomName, CommonCodecs.KEY_CODEC)
                .required("true_at_and_below", VerticalGradient::trueAtAndBelow, HeightAnchor.CODEC)
                .required("false_at_and_above", VerticalGradient::falseAtAndAbove, HeightAnchor.CODEC)
                .buildMap();
    }

    record YAbove(HeightAnchor anchor, int surfaceDepthMultiplier, boolean addStoneDepth) implements MaterialConditionDefinition {
        static final MapCodec<YAbove> CODEC = RecordCodec.builder(YAbove.class)
                .required("anchor", YAbove::anchor, HeightAnchor.CODEC)
                .required("surface_depth_multiplier", YAbove::surfaceDepthMultiplier, depthMultiplier())
                .required("add_stone_depth", YAbove::addStoneDepth, Codec.BOOL)
                .buildMap();
    }

    record Water(int offset, int surfaceDepthMultiplier, boolean addStoneDepth) implements MaterialConditionDefinition {
        static final MapCodec<Water> CODEC = RecordCodec.builder(Water.class)
                .required("offset", Water::offset, Codec.INT)
                .required("surface_depth_multiplier", Water::surfaceDepthMultiplier, depthMultiplier())
                .required("add_stone_depth", Water::addStoneDepth, Codec.BOOL)
                .buildMap();
    }

    record Temperature() implements MaterialConditionDefinition {
    }

    record Steep() implements MaterialConditionDefinition {
    }

    record Not(MaterialConditionDefinition invert) implements MaterialConditionDefinition {
        static final MapCodec<Not> CODEC = RecordCodec.builder(Not.class)
                .required("invert", Not::invert, MaterialConditionDefinition.CODEC)
                .buildMap();
    }

    record Hole() implements MaterialConditionDefinition {
    }

    record AbovePreliminarySurface() implements MaterialConditionDefinition {
    }

    record StoneDepth(int offset, boolean addSurfaceDepth, int secondaryDepthRange, SurfaceType surfaceType) implements MaterialConditionDefinition {
        static final MapCodec<StoneDepth> CODEC = RecordCodec.builder(StoneDepth.class)
                .required("offset", StoneDepth::offset, Codec.INT)
                .required("add_surface_depth", StoneDepth::addSurfaceDepth, Codec.BOOL)
                .required("secondary_depth_range", StoneDepth::secondaryDepthRange, Codec.INT)
                .required("surface_type", StoneDepth::surfaceType, SurfaceType.CODEC)
                .buildMap();

        public enum SurfaceType {
            FLOOR,
            CEILING;

            static final Codec<SurfaceType> CODEC = CommonCodecs.byId(values(), type -> type.name().toLowerCase(Locale.ROOT), "surface type");
        }
    }

    private static Codec<Integer> depthMultiplier() {
        return Codec.intRange(-20, 20);
    }
}
