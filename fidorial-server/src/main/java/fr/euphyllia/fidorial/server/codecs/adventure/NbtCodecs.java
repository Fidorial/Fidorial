package fr.euphyllia.fidorial.server.codecs.adventure;

import com.mojang.datafixers.util.Pair;
import com.mojang.serialization.Codec;
import com.mojang.serialization.DataResult;
import com.mojang.serialization.DynamicOps;
import io.papermc.adventurex.nbt.dfu.BinaryTagOps;
import net.kyori.adventure.nbt.BinaryTag;
import net.kyori.adventure.nbt.CompoundBinaryTag;
import net.kyori.adventure.nbt.TagStringIO;
import net.kyori.adventure.nbt.api.BinaryTagHolder;

import java.io.IOException;

public final class NbtCodecs {

    public static final Codec<CompoundBinaryTag> COMPOUND_BINARY_TAG_CODEC = new Codec<>() {
        @Override
        public <T> DataResult<Pair<CompoundBinaryTag, T>> decode(final DynamicOps<T> ops, final T input) {
            final BinaryTag tag;
            try {
                tag = ops.convertTo(BinaryTagOps.binaryTagOps(), input);
            } catch (final Exception e) {
                return DataResult.error(() -> "Failed to convert to a binary tag: " + e.getMessage());
            }
            if (!(tag instanceof final CompoundBinaryTag compound)) {
                return DataResult.error(() -> "Expected a compound tag, got: " + tag);
            }
            return DataResult.success(Pair.of(compound, input));
        }

        @Override
        public <T> DataResult<T> encode(final CompoundBinaryTag input, final DynamicOps<T> ops, final T prefix) {
            try {
                return DataResult.success(BinaryTagOps.binaryTagOps().convertTo(ops, input));
            } catch (final Exception e) {
                return DataResult.error(() -> "Failed to encode compound tag: " + e.getMessage());
            }
        }
    };

    private static final net.kyori.adventure.util.Codec<CompoundBinaryTag, String, IOException, IOException> SNBT_BRIDGE_CODEC =
            new net.kyori.adventure.util.Codec<>() {
                @Override
                public CompoundBinaryTag decode(final String encoded) throws IOException {
                    return TagStringIO.tagStringIO().asCompound(encoded);
                }

                @Override
                public String encode(final CompoundBinaryTag decoded) throws IOException {
                    return TagStringIO.tagStringIO().asString(decoded);
                }
            };

    public static final Codec<BinaryTagHolder> COMPOUND_BINARY_TAG_HOLDER_CODEC =
            COMPOUND_BINARY_TAG_CODEC.flatComapMap(
                    tag -> {
                        try {
                            return BinaryTagHolder.encode(tag, SNBT_BRIDGE_CODEC);
                        } catch (final IOException e) {
                            // structurally should never actually fail.
                            throw new IllegalStateException(e);
                        }
                    },
                    holder -> {
                        try {
                            return DataResult.success(holder.get(SNBT_BRIDGE_CODEC));
                        } catch (final IOException e) {
                            return DataResult.error(() -> "Invalid SNBT payload: " + e.getMessage());
                        }
                    }
            );

    public static final Codec<BinaryTag> BINARY_TAG_CODEC = new Codec<>() {
        @Override
        public <T> DataResult<Pair<BinaryTag, T>> decode(final DynamicOps<T> ops, final T input) {
            try {
                return DataResult.success(Pair.of(ops.convertTo(BinaryTagOps.binaryTagOps(), input), input));
            } catch (final Exception e) {
                return DataResult.error(() -> "Failed to convert to a binary tag: " + e.getMessage());
            }
        }

        @Override
        public <T> DataResult<T> encode(final BinaryTag input, final DynamicOps<T> ops, final T prefix) {
            try {
                return DataResult.success(BinaryTagOps.binaryTagOps().convertTo(ops, input));
            } catch (final Exception e) {
                return DataResult.error(() -> "Failed to encode tag: " + e.getMessage());
            }
        }
    };

    /**
     * {@return {@code tag} as an Adventure binary tag holder, in SNBT}
     *
     * @param tag the binary tag
     */
    public static BinaryTagHolder toHolder(final BinaryTag tag) {
        try {
            return BinaryTagHolder.binaryTagHolder(TagStringIO.tagStringIO().asString(tag));
        } catch (final IOException e) {
            // structurally should never actually fail.
            throw new IllegalStateException(e);
        }
    }

    /**
     * {@return the binary tag an Adventure binary tag holder holds}
     *
     * @param holder the binary tag holder, in SNBT
     * @throws IllegalArgumentException if the holder is not valid SNBT
     */
    public static BinaryTag fromHolder(final BinaryTagHolder holder) {
        try {
            return TagStringIO.tagStringIO().asTag(holder.string());
        } catch (final IOException e) {
            throw new IllegalArgumentException("Invalid SNBT payload: " + e.getMessage(), e);
        }
    }
}
