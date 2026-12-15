package fr.euphyllia.fidorial.server.world.portal;

import com.mojang.serialization.Codec;
import com.mojang.serialization.DataResult;
import fr.euphyllia.fidorial.server.VersionConstants;
import fr.euphyllia.fidorial.server.codecs.RecordCodec;
import fr.euphyllia.fidorial.server.world.chunk.ChunkColumn;
import fr.euphyllia.fidorial.server.world.chunk.ChunkSection;
import fr.euphyllia.fidorial.server.world.storage.Dimension;
import fr.euphyllia.fidorial.server.world.storage.PoiRegionStorage;
import fr.fidorial.math.BlockPosition;
import fr.fidorial.math.Position;
import fr.fidorial.world.ChunkPos;
import io.netty.handler.codec.EncoderException;
import io.papermc.adventurex.nbt.dfu.BinaryTagOps;
import it.unimi.dsi.fastutil.ints.IntOpenHashSet;
import it.unimi.dsi.fastutil.ints.IntSet;
import it.unimi.dsi.fastutil.longs.Long2ObjectMap;
import it.unimi.dsi.fastutil.longs.Long2ObjectOpenHashMap;
import it.unimi.dsi.fastutil.longs.LongPredicate;
import net.kyori.adventure.nbt.BinaryTag;
import net.kyori.adventure.nbt.BinaryTagTypes;
import net.kyori.adventure.nbt.CompoundBinaryTag;
import net.kyori.adventure.nbt.ListBinaryTag;
import net.kyori.adventure.text.logger.slf4j.ComponentLogger;
import org.jspecify.annotations.Nullable;

import java.io.IOException;
import java.util.ArrayList;
import java.util.BitSet;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.TreeMap;
import java.util.concurrent.ConcurrentHashMap;
import java.util.function.Supplier;
import java.util.stream.IntStream;

/**
 * Where the portal blocks of a world are, so that a traveller finds the closest one without loading
 * every chunk around: the points of interest the {@linkplain PortalPois types in effect} record them
 * as, kept in the region files of the {@code poi} directory of the dimension, one compound per chunk
 * whose {@code Sections} hold the {@code Records} of each section of 16 blocks.
 *
 * <p>Every portal block appearing or disappearing is recorded as it happens, on the thread changing
 * it, without touching the disk: what a chunk holds on disk is read when its portals are looked for
 * or when it is saved, then the changes are laid over it. The records of points of interest no type
 * keeps are written back as they were read; the sections whose portals changed are saved as not
 * checked against their blocks, so that whatever else reads those files works them out again.</p>
 *
 * <p>A chunk loaded with portal blocks in it has them recorded, in case they came from somewhere
 * else than this server. A record whose block is gone is only dropped once a traveller looked at
 * it.</p>
 */
public final class PortalIndex {

    private static final ComponentLogger LOGGER = ComponentLogger.logger(PortalIndex.class);

    private static final String DATA_VERSION = "DataVersion";
    private static final String SECTIONS = "Sections";
    private static final String VALID = "Valid";
    private static final String RECORDS = "Records";

    private final Dimension dimension;
    private final PoiRegionStorage storage;
    private final Supplier<PortalPois> pois;
    private final Map<Long, Column> columns = new ConcurrentHashMap<>();

    /**
     * @param dimension the dimension of the world
     * @param storage   the region files of the points of interest
     * @param pois      the points of interest the types in effect record
     */
    public PortalIndex(final Dimension dimension, final PoiRegionStorage storage, final Supplier<PortalPois> pois) {
        this.dimension = dimension;
        this.storage = storage;
        this.pois = pois;
    }

    /**
     * {@return the points of interest the types in effect record}
     */
    public PortalPois pois() {
        return pois.get();
    }

    /**
     * Records a portal block appearing or disappearing. Never touches the disk: callable from a region
     * thread.
     *
     * @param poi the name the block is now recorded under, {@code null} when it is no longer recorded
     */
    public void blockChanged(final int x, final int y, final int z, final @Nullable String poi) {
        final long packed = pack(x, y, z);
        while (!column(x >> 4, z >> 4).change(packed, poi)) {
            Thread.onSpinWait(); // forgotten meanwhile: the next column takes the change
        }
    }

    /**
     * Records the portal blocks of a chunk that was just loaded, those it may have brought from
     * elsewhere. A chunk whose palettes hold no recorded block costs a single check.
     */
    public void chunkLoaded(final ChunkColumn chunk) {
        final PortalPois current = pois.get();
        if (current.isEmpty()) {
            return;
        }
        final int[] candidates = chunk.sectionsThatMayContain(current.any(), 0);
        if (candidates.length == 0) {
            return;
        }
        final ChunkSection[] sections = chunk.sections();
        final int baseX = chunk.chunkX() << 4;
        final int baseZ = chunk.chunkZ() << 4;
        for (final int index : candidates) {
            final ChunkSection section = sections[index];
            if (section == null) {
                continue;
            }
            final BitSet found = section.matchingBlocks(current.any());
            final int baseY = section.sectionY() << 4;
            for (int block = found.nextSetBit(0); block >= 0; block = found.nextSetBit(block + 1)) {
                final int x = baseX + (block & 15);
                final int y = baseY + (block >> 8);
                final int z = baseZ + ((block >> 4) & 15);
                final String poi = current.of(section.blocks().get(block));
                if (poi == null) {
                    continue;
                }
                final long packed = pack(x, y, z);
                while (!column(chunk.chunkX(), chunk.chunkZ()).assertPresent(packed, poi)) {
                    Thread.onSpinWait();
                }
            }
        }
    }

    /**
     * Forgets the portal blocks of a loaded chunk about to be replaced whole: those of the chunk put
     * in its place are recorded with {@link #chunkLoaded}. Never touches the disk: callable from a
     * region thread.
     */
    public void chunkReplaced(final ChunkColumn chunk) {
        final PortalPois current = pois.get();
        if (current.isEmpty()) {
            return;
        }
        final ChunkSection[] sections = chunk.sections();
        final int baseX = chunk.chunkX() << 4;
        final int baseZ = chunk.chunkZ() << 4;
        for (final int index : chunk.sectionsThatMayContain(current.any(), 0)) {
            final ChunkSection section = sections[index];
            if (section == null) {
                continue;
            }
            final BitSet found = section.matchingBlocks(current.any());
            final int baseY = section.sectionY() << 4;
            for (int block = found.nextSetBit(0); block >= 0; block = found.nextSetBit(block + 1)) {
                if (current.of(section.blocks().get(block)) != null) {
                    blockChanged(baseX + (block & 15), baseY + (block >> 8), baseZ + ((block >> 4) & 15), null);
                }
            }
        }
    }

    /**
     * Gets where the recorded portal blocks of a name around a point are: within {@code radius} blocks
     * of it along X and along Z, at any height. Reads what is not known yet from the disk: not to be
     * called from a region thread.
     *
     * @param around the point
     * @param radius how far, along X and along Z
     * @param poi    the name the blocks are recorded under
     * @return the portal blocks recorded, in no particular order
     * @throws IOException if a region file could not be read
     */
    public List<BlockPosition> portalsAround(final BlockPosition around, final int radius, final String poi) throws IOException {
        final int centerChunkX = around.blockX() >> 4;
        final int centerChunkZ = around.blockZ() >> 4;
        final int chunks = Math.floorDiv(radius, 16) + 1;
        final List<BlockPosition> found = new ArrayList<>();
        for (int chunkX = centerChunkX - chunks; chunkX <= centerChunkX + chunks; chunkX++) {
            for (int chunkZ = centerChunkZ - chunks; chunkZ <= centerChunkZ + chunks; chunkZ++) {
                for (final long packed : column(chunkX, chunkZ).portals(this, poi)) {
                    final int x = unpackX(packed);
                    final int z = unpackZ(packed);
                    if (Math.abs(x - around.blockX()) <= radius && Math.abs(z - around.blockZ()) <= radius) {
                        found.add(Position.block(x, unpackY(packed), z));
                    }
                }
            }
        }
        return found;
    }

    /**
     * Writes the chunks whose portals changed since they were last saved, then forgets the chunks
     * nothing changed in and that are no longer loaded: they are read again when needed.
     *
     * @param loaded whether a chunk, by its {@link ChunkPos#chunkKey key}, is loaded
     */
    public void save(final LongPredicate loaded) {
        for (final Column column : columns.values()) {
            try {
                column.saveIfChanged(this);
            } catch (final IOException | RuntimeException exception) {
                LOGGER.error("Failed to save the portals of chunk {},{} in {}", column.chunkX, column.chunkZ, dimension.id(), exception);
            }
        }
        for (final Map.Entry<Long, Column> entry : columns.entrySet()) {
            // retired first, under its own lock: a change reaching it meanwhile goes to the next column
            if (entry.getValue().retireIfUnused(loaded.test(entry.getKey()))) {
                columns.remove(entry.getKey(), entry.getValue());
            }
        }
    }

    private Column column(final int chunkX, final int chunkZ) {
        return columns.computeIfAbsent(ChunkPos.chunkKey(chunkX, chunkZ), _ -> new Column(chunkX, chunkZ));
    }

    private @Nullable CompoundBinaryTag read(final int chunkX, final int chunkZ) throws IOException {
        return storage.load(dimension, chunkX, chunkZ);
    }

    private void write(final int chunkX, final int chunkZ, final CompoundBinaryTag tag) throws IOException {
        storage.save(dimension, chunkX, chunkZ, tag);
    }

    static long pack(final int x, final int y, final int z) {
        return ((long) x & 0x3FFFFFFL) << 38 | ((long) z & 0x3FFFFFFL) << 12 | ((long) y & 0xFFFL);
    }

    static int unpackX(final long packed) {
        return (int) (packed >> 38);
    }

    static int unpackY(final long packed) {
        return (int) (packed << 52 >> 52);
    }

    static int unpackZ(final long packed) {
        return (int) (packed << 26 >> 38);
    }

    /**
     * One record of a section: where the block lies, the name it is recorded under, and the tickets it
     * has left, none for a portal block.
     *
     * @param pos         where the block lies
     * @param type        the name it is recorded under
     * @param freeTickets the tickets it has left
     */
    private record PoiRecord(BlockPosition pos, String type, int freeTickets) {

        /**
         * A position as an array of three integers.
         */
        private static final Codec<BlockPosition> POSITION = Codec.INT_STREAM.comapFlatMap(
                stream -> {
                    final int[] axes = stream.toArray();
                    return axes.length == 3
                            ? DataResult.success(Position.block(axes[0], axes[1], axes[2]))
                            : DataResult.error(() -> "A position holds 3 coordinates, got " + axes.length);
                },
                position -> IntStream.of(position.blockX(), position.blockY(), position.blockZ()));

        static final Codec<PoiRecord> CODEC = RecordCodec.builder(PoiRecord.class)
                .writeDefaults()
                .required("pos", PoiRecord::pos, POSITION)
                .required("type", PoiRecord::type, Codec.STRING)
                .field("free_tickets", PoiRecord::freeTickets, Codec.INT, 0)
                .build();

        /**
         * {@return a record read from a section}, {@code null} when it is malformed
         */
        static @Nullable PoiRecord read(final BinaryTag tag) {
            return CODEC.parse(BinaryTagOps.binaryTagOps(), tag).result().orElse(null);
        }

        /**
         * {@return the record written for a section}
         */
        CompoundBinaryTag write() {
            final BinaryTag tag = CODEC.encodeStart(BinaryTagOps.binaryTagOps(), this).getOrThrow(EncoderException::new);
            if (!(tag instanceof final CompoundBinaryTag compound)) {
                throw new EncoderException("A point of interest was written as a " + tag.type() + " instead of a compound");
            }
            return compound;
        }

        long packed() {
            return pack(pos.blockX(), pos.blockY(), pos.blockZ());
        }
    }

    /**
     * The portals of one chunk: what the disk holds once read, with the changes made since laid over
     * it. Every method holds the lock of the column.
     */
    private static final class Column {

        private final int chunkX;
        private final int chunkZ;
        /**
         * What the disk holds for the chunk, the other points of interest included; {@code null} when
         * it holds nothing or was not read yet.
         */
        private @Nullable CompoundBinaryTag stored;
        private boolean read;
        /**
         * The names whose records were taken from the disk into {@link #portals}: the others are
         * written back as they were read.
         */
        private Set<String> kept = Set.of();
        /**
         * Set once the column is forgotten: a change reaching it then goes to the column taking its
         * place.
         */
        private boolean retired;
        /**
         * The portal blocks of the chunk once {@link #read}, by the name they are recorded under.
         */
        private final Long2ObjectMap<String> portals = new Long2ObjectOpenHashMap<>();
        /**
         * What changed before the disk was read: the name a block is now recorded under, an empty name
         * for a block no longer recorded.
         */
        private final Long2ObjectMap<String> pending = new Long2ObjectOpenHashMap<>();
        /**
         * The blocks only known to be portal blocks, not to have changed: recorded once read, without
         * making the chunk to be saved when the disk already held them.
         */
        private final Long2ObjectMap<String> asserted = new Long2ObjectOpenHashMap<>();
        /**
         * The sections whose portals changed since the last save.
         */
        private final IntSet changedSections = new IntOpenHashSet();

        private Column(final int chunkX, final int chunkZ) {
            this.chunkX = chunkX;
            this.chunkZ = chunkZ;
        }

        /**
         * {@return {@code false} if the column was forgotten, and the change not recorded}
         */
        synchronized boolean change(final long packed, final @Nullable String poi) {
            if (retired) {
                return false;
            }
            asserted.remove(packed);
            if (!read) {
                pending.put(packed, poi == null ? "" : poi);
            } else {
                apply(packed, poi);
            }
            return true;
        }

        /**
         * {@return {@code false} if the column was forgotten, and the block not recorded}
         */
        synchronized boolean assertPresent(final long packed, final String poi) {
            if (retired) {
                return false;
            }
            if (read) {
                apply(packed, poi);
            } else if (!pending.containsKey(packed)) {
                asserted.put(packed, poi);
            }
            return true;
        }

        private void apply(final long packed, final @Nullable String poi) {
            final String previous = poi == null ? portals.remove(packed) : portals.put(packed, poi);
            if (!Objects.equals(poi, previous)) {
                changedSections.add(unpackY(packed) >> 4);
            }
        }

        /**
         * Forgets the column if nothing is left to save and its chunk is not loaded.
         *
         * @return {@code true} if it was forgotten
         */
        synchronized boolean retireIfUnused(final boolean chunkLoaded) {
            if (chunkLoaded || !isClean()) {
                return false;
            }
            retired = true;
            return true;
        }

        synchronized long[] portals(final PortalIndex index, final String poi) throws IOException {
            ensureRead(index);
            final List<Long> found = new ArrayList<>();
            for (final Long2ObjectMap.Entry<String> entry : portals.long2ObjectEntrySet()) {
                if (poi.equals(entry.getValue())) {
                    found.add(entry.getLongKey());
                }
            }
            final long[] packed = new long[found.size()];
            for (int i = 0; i < packed.length; i++) {
                packed[i] = found.get(i);
            }
            return packed;
        }

        synchronized boolean isClean() {
            return pending.isEmpty() && asserted.isEmpty() && changedSections.isEmpty();
        }

        synchronized void saveIfChanged(final PortalIndex index) throws IOException {
            if (isClean()) {
                return;
            }
            ensureRead(index);
            if (changedSections.isEmpty()) {
                return;
            }
            final CompoundBinaryTag tag = encode();
            index.write(chunkX, chunkZ, tag);
            stored = tag;
            changedSections.clear();
        }

        private void ensureRead(final PortalIndex index) throws IOException {
            if (read) {
                return;
            }
            kept = index.pois().names();
            stored = index.read(chunkX, chunkZ);
            if (stored != null) {
                decode(stored);
            }
            read = true;
            for (final Long2ObjectMap.Entry<String> change : pending.long2ObjectEntrySet()) {
                apply(change.getLongKey(), change.getValue().isEmpty() ? null : change.getValue());
            }
            pending.clear();
            for (final Long2ObjectMap.Entry<String> present : asserted.long2ObjectEntrySet()) {
                apply(present.getLongKey(), present.getValue());
            }
            asserted.clear();
        }

        private void decode(final CompoundBinaryTag chunk) {
            final CompoundBinaryTag sections = chunk.getCompound(SECTIONS);
            for (final String key : sections.keySet()) {
                final ListBinaryTag records = sections.getCompound(key).getList(RECORDS, BinaryTagTypes.COMPOUND);
                for (final BinaryTag entry : records) {
                    final PoiRecord record = PoiRecord.read(entry);
                    if (record != null && kept.contains(record.type())) {
                        portals.put(record.packed(), record.type());
                    }
                }
            }
        }

        /**
         * Writes the chunk back: every section as it was read, its portals replaced by those known
         * now, the sections whose portals changed marked as not checked against their blocks.
         */
        private CompoundBinaryTag encode() {
            final Map<Integer, List<CompoundBinaryTag>> bySection = new TreeMap<>();
            for (final Long2ObjectMap.Entry<String> entry : portals.long2ObjectEntrySet()) {
                final long packed = entry.getLongKey();
                final int y = unpackY(packed);
                bySection.computeIfAbsent(y >> 4, _ -> new ArrayList<>())
                        .add(new PoiRecord(Position.block(unpackX(packed), y, unpackZ(packed)), entry.getValue(), 0).write());
            }
            final CompoundBinaryTag previous = stored == null ? CompoundBinaryTag.empty() : stored.getCompound(SECTIONS);
            final CompoundBinaryTag.Builder sections = CompoundBinaryTag.builder();
            final IntSet written = new IntOpenHashSet();
            for (final String key : previous.keySet()) {
                final int sectionY;
                try {
                    sectionY = Integer.parseInt(key);
                } catch (final NumberFormatException exception) {
                    continue;
                }
                written.add(sectionY);
                sections.put(key, encodeSection(previous.getCompound(key), sectionY, bySection.get(sectionY)));
            }
            for (final Map.Entry<Integer, List<CompoundBinaryTag>> section : bySection.entrySet()) {
                if (written.add(section.getKey())) {
                    sections.put(Integer.toString(section.getKey()),
                            encodeSection(CompoundBinaryTag.empty(), section.getKey(), section.getValue()));
                }
            }
            final CompoundBinaryTag base = stored == null ? CompoundBinaryTag.empty() : stored;
            return base.putInt(DATA_VERSION, VersionConstants.DATA_VERSION).put(SECTIONS, sections.build());
        }

        private CompoundBinaryTag encodeSection(final CompoundBinaryTag section, final int sectionY,
                                                final @Nullable List<CompoundBinaryTag> sectionPortals) {
            final ListBinaryTag.Builder<CompoundBinaryTag> records = ListBinaryTag.builder(BinaryTagTypes.COMPOUND);
            for (final BinaryTag entry : section.getList(RECORDS, BinaryTagTypes.COMPOUND)) {
                // what no type keeps is written back as it was read, unless a portal block now lies there
                final PoiRecord record = PoiRecord.read(entry);
                if (entry instanceof final CompoundBinaryTag compound
                        && (record == null || !kept.contains(record.type()) && !portals.containsKey(record.packed()))) {
                    records.add(compound);
                }
            }
            if (sectionPortals != null) {
                for (final CompoundBinaryTag record : sectionPortals) {
                    records.add(record);
                }
            }
            final boolean valid = !changedSections.contains(sectionY) && section.getBoolean(VALID, false);
            return section.putBoolean(VALID, valid).put(RECORDS, records.build());
        }
    }
}
