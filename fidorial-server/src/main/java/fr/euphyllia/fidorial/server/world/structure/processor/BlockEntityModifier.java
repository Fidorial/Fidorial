package fr.euphyllia.fidorial.server.world.structure.processor;

import com.mojang.serialization.Codec;
import com.mojang.serialization.DataResult;
import com.mojang.serialization.MapCodec;
import fr.euphyllia.fidorial.server.codecs.DispatchCodecs;
import fr.euphyllia.fidorial.server.codecs.RecordCodec;
import fr.euphyllia.fidorial.server.codecs.ReferenceCodecs;
import fr.euphyllia.fidorial.server.codecs.adventure.NbtCodecs;
import fr.euphyllia.fidorial.server.registry.ServerRegistryKey;
import fr.euphyllia.fidorial.server.registry.data.LootTable;
import fr.euphyllia.fidorial.server.registry.keys.worldgen.RuleBlockEntityModifierTypeKeys;
import fr.euphyllia.fidorial.server.world.generation.random.LegacyRandom;
import fr.fidorial.registry.TypedKey;
import net.kyori.adventure.nbt.CompoundBinaryTag;
import net.kyori.adventure.nbt.TagStringIO;
import org.jspecify.annotations.Nullable;

import java.io.IOException;
import java.util.List;

public interface BlockEntityModifier {

    BlockEntityModifier PASSTHROUGH = (_, nbt) -> nbt;
    BlockEntityModifier CLEAR = (_, _) -> CompoundBinaryTag.empty();

    @Nullable CompoundBinaryTag apply(LegacyRandom random, @Nullable CompoundBinaryTag nbt);

    /**
     * A change to the block entity of a replaced block, as the data describes it.
     */
    sealed interface Definition {

        Codec<Definition> CODEC = Codec.lazyInitialized(() -> DispatchCodecs.byType(ServerRegistryKey.RULE_BLOCK_ENTITY_MODIFIER, List.of(
                DispatchCodecs.Typed.of(RuleBlockEntityModifierTypeKeys.CLEAR, Clear.class, MapCodec.unit(Clear::new)),
                DispatchCodecs.Typed.of(RuleBlockEntityModifierTypeKeys.PASSTHROUGH, Passthrough.class, MapCodec.unit(Passthrough::new)),
                DispatchCodecs.Typed.of(RuleBlockEntityModifierTypeKeys.APPEND_STATIC, AppendStatic.class, AppendStatic.CODEC),
                DispatchCodecs.Typed.of(RuleBlockEntityModifierTypeKeys.APPEND_LOOT, AppendLoot.class, AppendLoot.CODEC))));

        BlockEntityModifier compile();

        record Clear() implements Definition {
            @Override
            public BlockEntityModifier compile() {
                return CLEAR;
            }
        }

        record Passthrough() implements Definition {
            @Override
            public BlockEntityModifier compile() {
                return PASSTHROUGH;
            }
        }

        record AppendStatic(CompoundBinaryTag data) implements Definition {
            /**
             * A compound written as an object or as a string of its text form.
             */
            private static final Codec<CompoundBinaryTag> COMPOUND = Codec.withAlternative(NbtCodecs.COMPOUND_BINARY_TAG_CODEC,
                    Codec.STRING.comapFlatMap(AppendStatic::parse, AppendStatic::write));

            static final MapCodec<AppendStatic> CODEC = RecordCodec.builder(AppendStatic.class)
                    .required("data", AppendStatic::data, COMPOUND)
                    .buildMap();

            private static DataResult<CompoundBinaryTag> parse(final String text) {
                try {
                    return DataResult.success(TagStringIO.tagStringIO().asCompound(text));
                } catch (final IOException invalid) {
                    return DataResult.error(() -> "Invalid compound " + text + ": " + invalid.getMessage());
                }
            }

            private static String write(final CompoundBinaryTag tag) {
                try {
                    return TagStringIO.tagStringIO().asString(tag);
                } catch (final IOException failure) {
                    throw new IllegalStateException(failure);
                }
            }

            @Override
            public BlockEntityModifier compile() {
                return (_, nbt) -> {
                    final CompoundBinaryTag.Builder builder = CompoundBinaryTag.builder();
                    if (nbt != null) {
                        builder.put(nbt);
                    }
                    builder.put(data);
                    return builder.build();
                };
            }
        }

        record AppendLoot(TypedKey<LootTable> lootTable) implements Definition {
            static final MapCodec<AppendLoot> CODEC = RecordCodec.builder(AppendLoot.class)
                    .required("loot_table", AppendLoot::lootTable, ReferenceCodecs.key(ServerRegistryKey.LOOT_TABLE))
                    .buildMap();

            @Override
            public BlockEntityModifier compile() {
                return (random, nbt) -> {
                    final CompoundBinaryTag.Builder builder = CompoundBinaryTag.builder();
                    if (nbt != null) {
                        builder.put(nbt);
                    }
                    builder.putString("LootTable", lootTable.key().asString());
                    builder.putLong("LootTableSeed", random.nextLong());
                    return builder.build();
                };
            }
        }
    }
}
