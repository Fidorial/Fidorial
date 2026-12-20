package fr.euphyllia.fidorial.server.world.structure.template;

import fr.euphyllia.fidorial.server.VersionConstants;
import fr.euphyllia.fidorial.server.codecs.BlockStateCodecs;
import fr.euphyllia.fidorial.server.world.block.BlockSupport;
import fr.euphyllia.fidorial.server.world.chunk.BlockState;
import net.kyori.adventure.nbt.BinaryTag;
import net.kyori.adventure.nbt.CompoundBinaryTag;
import net.kyori.adventure.nbt.DoubleBinaryTag;
import net.kyori.adventure.nbt.IntBinaryTag;
import net.kyori.adventure.nbt.ListBinaryTag;
import org.jspecify.annotations.Nullable;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/// Writes templates as structure blocks save them, for [TemplateParser] to read them back.
public final class TemplateWriter {

    private static final CompoundBinaryTag STRUCTURE_VOID = CompoundBinaryTag.builder().putString("id", "minecraft:structure_void").build();
    private static final Comparator<Block> ORDER = Comparator.comparingInt(Block::y).thenComparingInt(Block::x).thenComparingInt(Block::z);

    private TemplateWriter() {
    }

    /// A block copied from a world into a template.
    ///
    /// @param x     the X of the block, from the lowest corner of the template
    /// @param y     the Y of the block
    /// @param z     the Z of the block
    /// @param state the block
    /// @param nbt   its block entity, with the id of its type, or `null`
    public record Block(int x, int y, int z, BlockState state, @Nullable CompoundBinaryTag nbt) {
    }

    /// {@return a template as its file holds it}
    public static CompoundBinaryTag write(final StructureTemplateImpl template) {
        final List<@Nullable BlockState[]> palettes = new ArrayList<>(template.paletteCount());
        for (int index = 0; index < template.paletteCount(); index++) {
            palettes.add(template.palette(index));
        }
        final ListBinaryTag.Builder<BinaryTag> blocks = ListBinaryTag.builder();
        for (int i = 0; i < template.blockCount(); i++) {
            blocks.add(block(template.x(i), template.y(i), template.z(i), template.stateIndex(i), template.nbt(i)));
        }
        return root(template.sizeX(), template.sizeY(), template.sizeZ(), palettes, blocks.build(), template.entities());
    }

    /// {@return the blocks and entities copied from a world, as the file of their template holds them}: the
    /// full blocks first, then the others, then those with a block entity, each from the bottom up
    public static CompoundBinaryTag write(final int sizeX, final int sizeY, final int sizeZ, final List<Block> copied,
                                          final List<TemplateEntity> entities) {
        final List<Block> full = new ArrayList<>();
        final List<Block> others = new ArrayList<>();
        final List<Block> withData = new ArrayList<>();
        for (final Block block : copied) {
            if (block.nbt() != null) {
                withData.add(block);
            } else if (BlockSupport.isCollisionShapeFullBlock(block.state().data())) {
                full.add(block);
            } else {
                others.add(block);
            }
        }
        full.sort(ORDER);
        others.sort(ORDER);
        withData.sort(ORDER);
        final Map<BlockState, Integer> palette = new LinkedHashMap<>();
        final ListBinaryTag.Builder<BinaryTag> blocks = ListBinaryTag.builder();
        for (final List<Block> part : List.of(full, others, withData)) {
            for (final Block block : part) {
                final int state = palette.computeIfAbsent(block.state(), _ -> palette.size());
                blocks.add(block(block.x(), block.y(), block.z(), state, block.nbt()));
            }
        }
        final List<@Nullable BlockState[]> palettes = Collections.singletonList(palette.keySet().toArray(BlockState[]::new));
        return root(sizeX, sizeY, sizeZ, palettes, blocks.build(), entities);
    }

    private static CompoundBinaryTag root(final int sizeX, final int sizeY, final int sizeZ, final List<@Nullable BlockState[]> palettes,
                                          final ListBinaryTag blocks, final List<TemplateEntity> entities) {
        final CompoundBinaryTag.Builder root = CompoundBinaryTag.builder().put("blocks", blocks);
        if (palettes.size() == 1) {
            root.put("palette", palette(palettes.getFirst()));
        } else {
            final ListBinaryTag.Builder<BinaryTag> all = ListBinaryTag.builder();
            for (final @Nullable BlockState[] palette : palettes) {
                all.add((BinaryTag) palette(palette));
            }
            root.put("palettes", all.build());
        }
        final ListBinaryTag.Builder<BinaryTag> saved = ListBinaryTag.builder();
        for (final TemplateEntity entity : entities) {
            saved.add(CompoundBinaryTag.builder()
                    .put("pos", ListBinaryTag.builder().add(DoubleBinaryTag.doubleBinaryTag(entity.x()))
                            .add(DoubleBinaryTag.doubleBinaryTag(entity.y())).add(DoubleBinaryTag.doubleBinaryTag(entity.z())).build())
                    .put("blockPos", ints(entity.blockX(), entity.blockY(), entity.blockZ()))
                    .put("nbt", entity.nbt())
                    .build());
        }
        return root.put("entities", saved.build())
                .put("size", ints(sizeX, sizeY, sizeZ))
                .putInt("DataVersion", VersionConstants.DATA_VERSION)
                .build();
    }

    /// {@return a palette}, the blocks this server does not know written as structure voids
    private static ListBinaryTag palette(final @Nullable BlockState[] states) {
        final ListBinaryTag.Builder<BinaryTag> palette = ListBinaryTag.builder();
        for (final BlockState state : states) {
            palette.add(state == null ? STRUCTURE_VOID : BlockStateCodecs.toTemplateNbt(state.data()));
        }
        return palette.build();
    }

    private static CompoundBinaryTag block(final int x, final int y, final int z, final int state, final @Nullable CompoundBinaryTag nbt) {
        final CompoundBinaryTag.Builder block = CompoundBinaryTag.builder().put("pos", ints(x, y, z)).putInt("state", state);
        if (nbt != null) {
            block.put("nbt", nbt);
        }
        return block.build();
    }

    private static ListBinaryTag ints(final int x, final int y, final int z) {
        return ListBinaryTag.builder().add(IntBinaryTag.intBinaryTag(x)).add(IntBinaryTag.intBinaryTag(y))
                .add(IntBinaryTag.intBinaryTag(z)).build();
    }
}
