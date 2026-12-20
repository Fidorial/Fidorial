package fr.euphyllia.fidorial.server.world.structure.template;

import fr.euphyllia.fidorial.server.codecs.BlockStateCodecs;
import fr.euphyllia.fidorial.server.registry.ServerRegistryKey;
import fr.euphyllia.fidorial.server.registry.keys.worldgen.TemplatePoolKeys;
import fr.euphyllia.fidorial.server.world.chunk.BlockState;
import fr.euphyllia.fidorial.server.world.structure.Keys;
import fr.euphyllia.fidorial.server.world.structure.math.Direction;
import fr.euphyllia.fidorial.server.world.structure.pool.TemplatePool;
import fr.fidorial.registry.TypedKey;
import fr.fidorial.registry.keys.BlockTypeKeys;
import fr.fidorial.world.block.BlockData;
import fr.fidorial.world.block.BlockProperties;
import fr.fidorial.world.block.property.Orientation;
import net.kyori.adventure.key.Key;
import net.kyori.adventure.nbt.BinaryTag;
import net.kyori.adventure.nbt.BinaryTagIO;
import net.kyori.adventure.nbt.CompoundBinaryTag;
import net.kyori.adventure.nbt.ListBinaryTag;
import org.jspecify.annotations.Nullable;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import java.util.TreeSet;

public final class TemplateParser {

    private TemplateParser() {
    }

    public static StructureTemplateImpl parse(final Key key, final byte[] data, final Set<String> unknownBlocks) throws IOException {
        final boolean gzip = data.length > 2 && (data[0] & 0xFF) == 0x1F && (data[1] & 0xFF) == 0x8B;
        final CompoundBinaryTag root = BinaryTagIO.unlimitedReader().read(
                new ByteArrayInputStream(data),
                gzip ? BinaryTagIO.Compression.GZIP : BinaryTagIO.Compression.NONE);
        return parse(key, root, unknownBlocks);
    }

    public static StructureTemplateImpl parse(final Key key, final CompoundBinaryTag root, final Set<String> unknownBlocks)
            throws IOException {
        final ListBinaryTag size = root.getList("size");
        if (size.size() < 3) {
            throw new IOException("Template " + key.asString() + " has no valid 'size'");
        }
        final int sizeX = size.getInt(0);
        final int sizeY = size.getInt(1);
        final int sizeZ = size.getInt(2);

        final List<ListBinaryTag> rawPalettes = new ArrayList<>();
        if (root.contains("palettes")) {
            for (final BinaryTag tag : root.getList("palettes")) {
                if (tag instanceof final ListBinaryTag list) {
                    rawPalettes.add(list);
                }
            }
        }
        if (rawPalettes.isEmpty()) {
            rawPalettes.add(root.getList("palette"));
        }

        final Set<String> missing = new TreeSet<>();
        final BlockState[][] palettes = new BlockState[rawPalettes.size()][];
        for (int p = 0; p < rawPalettes.size(); p++) {
            final ListBinaryTag raw = rawPalettes.get(p);
            final BlockState[] palette = new BlockState[raw.size()];
            for (int i = 0; i < raw.size(); i++) {
                if (!(raw.get(i) instanceof final CompoundBinaryTag entry)) {
                    continue;
                }
                final BlockData data = BlockStateCodecs.fromTemplateNbt(entry);
                if (data == null) {
                    missing.add(BlockStateCodecs.templateBlockId(entry));
                    continue;
                }
                if (!data.key().equals(BlockTypeKeys.STRUCTURE_VOID)) {
                    palette[i] = BlockState.of(data);
                }
            }
            palettes[p] = palette;
        }
        unknownBlocks.addAll(missing);

        final ListBinaryTag blocks = root.getList("blocks");
        final int count = blocks.size();
        final int[] xs = new int[count];
        final int[] ys = new int[count];
        final int[] zs = new int[count];
        final int[] states = new int[count];
        final @Nullable CompoundBinaryTag[] nbt = new CompoundBinaryTag[count];
        final List<JigsawInfo> jigsaws = new ArrayList<>();
        final List<DataMarker> markers = new ArrayList<>();
        final BlockState[] primary = palettes[0];

        int kept = 0;
        for (final BinaryTag tag : blocks) {
            if (!(tag instanceof final CompoundBinaryTag block)) {
                continue;
            }
            final int stateIndex = block.getInt("state");
            if (stateIndex < 0 || stateIndex >= primary.length) {
                continue;
            }
            boolean placeable = false;
            for (final BlockState[] palette : palettes) {
                if (stateIndex < palette.length && palette[stateIndex] != null) {
                    placeable = true;
                    break;
                }
            }
            if (!placeable) {
                continue;
            }
            final ListBinaryTag pos = block.getList("pos");
            if (pos.size() < 3) {
                continue;
            }
            xs[kept] = pos.getInt(0);
            ys[kept] = pos.getInt(1);
            zs[kept] = pos.getInt(2);
            states[kept] = stateIndex;
            final CompoundBinaryTag data = block.contains("nbt") ? block.getCompound("nbt") : null;
            nbt[kept] = data;

            final BlockState state = primary[stateIndex];
            if (state != null && state.name().equals(BlockTypeKeys.JIGSAW)) {
                final JigsawInfo jigsaw = readJigsaw(xs[kept], ys[kept], zs[kept], state, data);
                if (jigsaw != null) {
                    jigsaws.add(jigsaw);
                }
            } else if (state != null && state.name().equals(BlockTypeKeys.STRUCTURE_BLOCK) && data != null
                    && "DATA".equalsIgnoreCase(data.getString("mode", ""))) {
                markers.add(new DataMarker(xs[kept], ys[kept], zs[kept], data.getString("metadata", "")));
            }
            kept++;
        }

        return new StructureTemplateImpl(
                key, sizeX, sizeY, sizeZ, palettes,
                trim(xs, kept), trim(ys, kept), trim(zs, kept), trim(states, kept),
                java.util.Arrays.copyOf(nbt, kept), jigsaws, markers, entities(root));
    }

    /// {@return the entities saved with a template}, those without data left out
    private static List<TemplateEntity> entities(final CompoundBinaryTag root) {
        final List<TemplateEntity> entities = new ArrayList<>();
        for (final BinaryTag tag : root.getList("entities")) {
            if (!(tag instanceof final CompoundBinaryTag entity) || !(entity.get("nbt") instanceof final CompoundBinaryTag nbt)) {
                continue;
            }
            final ListBinaryTag pos = entity.getList("pos");
            final ListBinaryTag blockPos = entity.getList("blockPos");
            entities.add(new TemplateEntity(pos.getDouble(0), pos.getDouble(1), pos.getDouble(2),
                    blockPos.getInt(0), blockPos.getInt(1), blockPos.getInt(2), nbt));
        }
        return entities;
    }

    private static int[] trim(final int[] values, final int length) {
        return values.length == length ? values : java.util.Arrays.copyOf(values, length);
    }

    private static @Nullable JigsawInfo readJigsaw(final int x, final int y, final int z, final BlockState state,
                                                   final @Nullable CompoundBinaryTag data) {
        final String orientation = BlockProperties.ORIENTATION.nameOf(state.getOrDefault(BlockProperties.ORIENTATION, Orientation.NORTH_UP));
        final int split = orientation.indexOf('_');
        if (split <= 0) {
            return null;
        }
        final Direction front = Direction.byName(orientation.substring(0, split));
        final Direction top = Direction.byName(orientation.substring(split + 1));
        if (front == null || top == null) {
            return null;
        }
        final CompoundBinaryTag nbt = data == null ? CompoundBinaryTag.empty() : data;
        final Key name = Keys.parseOr(nbt.getString("name", ""), Keys.EMPTY);
        final Key target = Keys.parseOr(nbt.getString("target", ""), Keys.EMPTY);
        final TypedKey<TemplatePool> pool = Keys.parseOr(ServerRegistryKey.TEMPLATE_POOL, nbt.getString("pool", ""), TemplatePoolKeys.EMPTY);
        final String joint = nbt.getString("joint", "");
        final boolean rollable = switch (joint) {
            case "rollable" -> true;
            case "aligned" -> false;
            default -> !front.isHorizontal();
        };
        return new JigsawInfo(x, y, z, front, top, name, target, pool, rollable,
                nbt.getInt("placement_priority", 0), nbt.getInt("selection_priority", 0));
    }
}
