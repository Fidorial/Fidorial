package fr.euphyllia.fidorial.server.world.generation.value;

import com.mojang.datafixers.util.Either;
import com.mojang.serialization.Codec;
import fr.euphyllia.fidorial.server.codecs.DispatchCodecs;
import fr.euphyllia.fidorial.server.world.generation.data.HeightContext;
import fr.fidorial.world.dimension.DimensionTypeDefinition;

import java.util.List;
import java.util.function.IntFunction;
import java.util.function.ToIntFunction;

/**
 * A height of the data: absolute, or relative to the bottom, the top or the sea level of the dimension.
 */
public sealed interface HeightAnchor {

    Codec<HeightAnchor> CODEC = Codec.lazyInitialized(() -> DispatchCodecs.singleKey(List.of(
            DispatchCodecs.SingleKey.of("absolute", Absolute.class, Absolute.CODEC),
            DispatchCodecs.SingleKey.of("above_bottom", AboveBottom.class, AboveBottom.CODEC),
            DispatchCodecs.SingleKey.of("below_top", BelowTop.class, BelowTop.CODEC),
            DispatchCodecs.SingleKey.of("relative_to_sea_level", RelativeToSeaLevel.class, RelativeToSeaLevel.CODEC))));

    Codec<HeightAnchor> COORDINATE_CODEC = Codec.either(Codec.INT, CODEC).xmap(
            either -> either.map(Absolute::new, anchor -> anchor),
            anchor -> anchor instanceof Absolute(final int y) ? Either.left(y) : Either.right(anchor));

    int resolve(HeightContext heights);

    record Absolute(int y) implements HeightAnchor {
        static final Codec<Absolute> CODEC = anchorCodec(Absolute::new, Absolute::y);

        @Override
        public int resolve(final HeightContext heights) {
            return y;
        }
    }

    record AboveBottom(int offset) implements HeightAnchor {
        static final Codec<AboveBottom> CODEC = anchorCodec(AboveBottom::new, AboveBottom::offset);

        @Override
        public int resolve(final HeightContext heights) {
            return heights.minY() + offset;
        }
    }

    record BelowTop(int offset) implements HeightAnchor {
        static final Codec<BelowTop> CODEC = anchorCodec(BelowTop::new, BelowTop::offset);

        @Override
        public int resolve(final HeightContext heights) {
            return heights.maxY() - offset;
        }
    }

    record RelativeToSeaLevel(int offset) implements HeightAnchor {
        static final Codec<RelativeToSeaLevel> CODEC = anchorCodec(RelativeToSeaLevel::new, RelativeToSeaLevel::offset);

        @Override
        public int resolve(final HeightContext heights) {
            return heights.seaLevel() + offset;
        }
    }

    private static <A extends HeightAnchor> Codec<A> anchorCodec(final IntFunction<A> anchor, final ToIntFunction<A> offset) {
        return Codec.intRange(DimensionTypeDefinition.LOWEST_Y, DimensionTypeDefinition.HIGHEST_Y)
                .xmap(anchor::apply, offset::applyAsInt);
    }
}
