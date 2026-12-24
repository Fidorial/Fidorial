package fr.euphyllia.fidorial.server.world.chunk;

import fr.euphyllia.fidorial.server.VersionConstants;
import fr.euphyllia.fidorial.server.codecs.BlockStateCodecs;
import fr.euphyllia.fidorial.server.world.block.blockentity.BlockEntity;
import fr.euphyllia.fidorial.server.world.fluid.FluidType;
import fr.euphyllia.fidorial.server.world.light.ChunkLightData;
import fr.euphyllia.fidorial.server.world.storage.datafixers.minecraft.V26_4.chunk.V5119;
import fr.euphyllia.fidorial.server.world.storage.datafixers.util.nbt.NbtMapType;
import fr.euphyllia.fidorial.server.world.tick.ChunkTicks;
import fr.euphyllia.fidorial.server.world.tick.PendingTick;
import fr.euphyllia.fidorial.server.world.tick.WaitingBlock;
import fr.fidorial.math.BlockPosition;
import fr.fidorial.math.Position;
import fr.fidorial.registry.RegistryKey;
import fr.fidorial.registry.TypedKey;
import fr.fidorial.registry.keys.BlockTypeKeys;
import fr.fidorial.scheduler.TickPriority;
import fr.fidorial.world.ChunkPos;
import fr.fidorial.world.biome.BiomeDefinition;
import fr.fidorial.world.block.BlockData;
import fr.fidorial.world.light.LightType;
import net.kyori.adventure.key.Key;
import net.kyori.adventure.nbt.BinaryTag;
import net.kyori.adventure.nbt.CompoundBinaryTag;
import net.kyori.adventure.nbt.ListBinaryTag;
import net.kyori.adventure.nbt.StringBinaryTag;
import org.jspecify.annotations.Nullable;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.function.BiFunction;
import java.util.function.Function;

public class AnvilChunkSerializer {

    private static final TickPriority[] PRIORITIES = TickPriority.values();

    /// The priorities are saved from `-3`, the most urgent, to `3`: normal is `0`.
    private static final int NORMAL_PRIORITY = TickPriority.NORMAL.ordinal();

    /// The blocks waiting for a chunk nearby, a tag of this server alone: where each of them is, which chunk it waits
    /// for, and what that chunk missed.
    private static final String WAITING_BLOCKS = "fidorial_waiting_blocks";
    private static final Map<String, WaitingBlock.Missed> MISSED = Map.of(
            "nothing", WaitingBlock.Missed.NOTHING, "content", WaitingBlock.Missed.CONTENT, "change", WaitingBlock.Missed.CHANGE);

    private final int dataVersion;

    public AnvilChunkSerializer() {
        this(VersionConstants.DATA_VERSION);
    }

    public AnvilChunkSerializer(final int dataVersion) {
        this.dataVersion = dataVersion;
    }

    /// Writes a chunk.
    ///
    /// @param chunk     the chunk
    /// @param scheduled the ticks scheduled for its blocks and fluids, saved after those it was read
    ///                  with and that are not scheduled yet
    /// @return its data
    public CompoundBinaryTag toNbt(final ChunkColumn chunk, final ChunkTicks scheduled) {
        final CompoundBinaryTag.Builder root = CompoundBinaryTag.builder();
        root.putInt("DataVersion", dataVersion);
        root.putInt("xPos", chunk.chunkX());
        root.putInt("zPos", chunk.chunkZ());
        root.putInt("yPos", chunk.minSectionY());
        root.putString("status", chunk.status().asString());
        root.putLong("LastUpdate", chunk.lastUpdate());
        root.putLong("InhabitedTime", chunk.inhabitedTime());
        root.putBoolean("isLightOn", chunk.lightPopulated());

        final ChunkLightData light = chunk.lightData();
        final int minSectionY = chunk.minSectionY();

        final ListBinaryTag.Builder<BinaryTag> sections = ListBinaryTag.builder();
        for (final ChunkSection section : chunk.sections()) {
            final int lightIndex = section.sectionY() - minSectionY;
            final byte[] blockLight = light.sectionArray(LightType.BLOCK, lightIndex);
            final byte[] skyLight = light.sectionArray(LightType.SKY, lightIndex);
            sections.add(sectionToNbt(section, blockLight, skyLight));
        }
        root.put("sections", sections.build());

        root.putIntArray("LightHeightmap", light.heightmapSnapshot());

        final boolean full = chunk.status().equals(ChunkColumn.FULL_STATUS);
        final CompoundBinaryTag.Builder heightmaps = CompoundBinaryTag.builder();
        for (final Heightmap type : Heightmap.values()) {
            if (full && type.generationOnly()) {
                continue;
            }
            heightmaps.putLongArray(type.name(), chunk.heightmap(type));
        }
        root.put("Heightmaps", heightmaps.build());

        root.put("block_entities", blockEntitiesToNbt(chunk));
        final ChunkTicks ticks = chunk.pendingTicks().and(scheduled);
        root.put("block_ticks", ticksToNbt(ticks.blocks(), block -> block.key().asString()));
        root.put("fluid_ticks", ticksToNbt(ticks.fluids(), fluid -> fluid.fluidKey().key().asString()));
        if (!ticks.waiting().isEmpty()) {
            root.put(WAITING_BLOCKS, waitingToNbt(ticks.waiting()));
        }
        return root.build();
    }

    private static <T> ListBinaryTag ticksToNbt(final List<PendingTick<T>> ticks, final Function<T, String> id) {
        if (ticks.isEmpty()) {
            return ListBinaryTag.empty();
        }
        final ListBinaryTag.Builder<BinaryTag> list = ListBinaryTag.builder();
        for (final PendingTick<T> tick : ticks) {
            list.add(CompoundBinaryTag.builder()
                    .putString("i", id.apply(tick.type()))
                    .putInt("x", tick.position().blockX())
                    .putInt("y", tick.position().blockY())
                    .putInt("z", tick.position().blockZ())
                    .putInt("t", tick.delay())
                    .putInt("p", tick.priority().ordinal() - NORMAL_PRIORITY)
                    .build());
        }
        return list.build();
    }

    private static ChunkTicks ticksFromNbt(final CompoundBinaryTag root, final int chunkX, final int chunkZ) {
        return new ChunkTicks(
                ticksFromNbt(root.getList("block_ticks"), chunkX, chunkZ, key -> TypedKey.withRegistry(RegistryKey.BLOCK, key)),
                ticksFromNbt(root.getList("fluid_ticks"), chunkX, chunkZ,
                        key -> FluidType.byFluidKey(TypedKey.withRegistry(RegistryKey.FLUID, key))),
                waitingFromNbt(root.getList(WAITING_BLOCKS), chunkX, chunkZ));
    }

    private static ListBinaryTag waitingToNbt(final List<WaitingBlock> blocks) {
        final ListBinaryTag.Builder<BinaryTag> list = ListBinaryTag.builder();
        for (final WaitingBlock block : blocks) {
            list.add(CompoundBinaryTag.builder()
                    .putInt("x", block.position().blockX())
                    .putInt("y", block.position().blockY())
                    .putInt("z", block.position().blockZ())
                    .putInt("chunk_x", block.chunk().x())
                    .putInt("chunk_z", block.chunk().z())
                    .putString("missed", block.missed().name().toLowerCase(Locale.ROOT))
                    .build());
        }
        return list.build();
    }

    /// Reads the blocks waiting for a chunk, leaving out those of another chunk, and those that tell nothing known.
    private static List<WaitingBlock> waitingFromNbt(final ListBinaryTag list, final int chunkX, final int chunkZ) {
        return readInChunk(list, chunkX, chunkZ, (compound, position) -> {
            final WaitingBlock.Missed missed = MISSED.get(compound.getString("missed"));
            return missed == null ? null
                    : new WaitingBlock(position, new ChunkPos(compound.getInt("chunk_x"), compound.getInt("chunk_z")), missed);
        });
    }

    /// Reads ticks, leaving out those of another chunk, those of unknown priority, and those whose
    /// id cannot be read or names nothing ticking.
    private static <T> List<PendingTick<T>> ticksFromNbt(final ListBinaryTag list, final int chunkX, final int chunkZ,
                                                         final Function<Key, @Nullable T> type) {
        return readInChunk(list, chunkX, chunkZ, (compound, position) -> {
            final String id = compound.getString("i");
            final int priority = compound.getInt("p") + NORMAL_PRIORITY;
            if (id.isEmpty() || !Key.parseable(id) || priority < 0 || priority >= PRIORITIES.length) {
                return null;
            }
            final T ticked = type.apply(Key.key(id));
            return ticked == null ? null : new PendingTick<>(position, ticked, compound.getInt("t"), PRIORITIES[priority]);
        });
    }

    /// Reads a list of what is noted for the blocks of a chunk, leaving out the blocks of another one.
    ///
    /// @param reader reads what is noted for a block, `null` to leave it out
    private static <T> List<T> readInChunk(final ListBinaryTag list, final int chunkX, final int chunkZ,
                                           final BiFunction<CompoundBinaryTag, BlockPosition, @Nullable T> reader) {
        final List<T> noted = new ArrayList<>();
        for (final BinaryTag tag : list) {
            if (!(tag instanceof final CompoundBinaryTag compound)) {
                continue;
            }
            final BlockPosition position = Position.block(compound.getInt("x"), compound.getInt("y"), compound.getInt("z"));
            final T read = position.chunkX() == chunkX && position.chunkZ() == chunkZ ? reader.apply(compound, position) : null;
            if (read != null) {
                noted.add(read);
            }
        }
        return noted;
    }

    /// Keys owned by the Anvil container itself; they are stripped from the
    /// payload kept in memory because the protocol sends the block entity data
    /// without its X, Y and Z values.
    private static final Set<String> BLOCK_ENTITY_CONTAINER_KEYS = Set.of("id", "x", "y", "z", "keepPacked");

    private ListBinaryTag blockEntitiesToNbt(final ChunkColumn chunk) {
        final ListBinaryTag.Builder<BinaryTag> list = ListBinaryTag.builder();

        for (final BlockEntity blockEntity : chunk.blockEntities()) {
            final CompoundBinaryTag.Builder compound = CompoundBinaryTag.builder();

            final CompoundBinaryTag data = blockEntity.data();
            if (data != null) {
                for (final Map.Entry<String, ? extends BinaryTag> entry : data) {
                    if (!BLOCK_ENTITY_CONTAINER_KEYS.contains(entry.getKey())) {
                        compound.put(entry.getKey(), entry.getValue());
                    }
                }
            }

            compound.putString("id", blockEntity.type().key().asString());
            compound.putInt("x", (chunk.chunkX() << 4) + blockEntity.localX());
            compound.putInt("y", blockEntity.y());
            compound.putInt("z", (chunk.chunkZ() << 4) + blockEntity.localZ());
            compound.putBoolean("keepPacked", false);

            list.add(compound.build());
        }

        return list.build();
    }

    private void blockEntitiesFromNbt(final CompoundBinaryTag root, final ChunkColumn chunk) {
        for (final BinaryTag tag : root.getList("block_entities")) {
            if (!(tag instanceof final CompoundBinaryTag compound) || !compound.contains("id")) {
                continue;
            }

            final int localX = compound.getInt("x") & 15;
            final int localZ = compound.getInt("z") & 15;
            final int y = compound.getInt("y");

            final CompoundBinaryTag.Builder data = CompoundBinaryTag.builder();
            for (final Map.Entry<String, ? extends BinaryTag> entry : compound) {
                if (!BLOCK_ENTITY_CONTAINER_KEYS.contains(entry.getKey())) {
                    data.put(entry.getKey(), entry.getValue());
                }
            }
            final CompoundBinaryTag built = data.build();

            chunk.putBlockEntity(new BlockEntity(localX,
                    y,
                    localZ,
                    TypedKey.withRegistry(RegistryKey.BLOCK_ENTITY_TYPE, compound.getString("id")),
                    built.keySet().isEmpty() ? null : built));
        }
    }

    private CompoundBinaryTag sectionToNbt(final ChunkSection section, final byte @Nullable [] blockLight, final byte @Nullable [] skyLight) {
        final CompoundBinaryTag.Builder c = CompoundBinaryTag.builder();
        c.putByte("Y", (byte) section.sectionY());

        if (blockLight != null && !ChunkLightData.isAllZero(blockLight)) {
            c.putByteArray("BlockLight", blockLight);
        }
        if (skyLight != null && !ChunkLightData.isAllZero(skyLight)) {
            c.putByteArray("SkyLight", skyLight);
        }

        // block_states
        final CompoundBinaryTag.Builder blockStates = CompoundBinaryTag.builder();
        final ListBinaryTag.Builder<BinaryTag> blockPalette = ListBinaryTag.builder();
        for (final BlockState state : section.blocks().palette()) {
            blockPalette.add(BlockStateCodecs.toNbt(state.data()));
        }
        blockStates.put("palette", blockPalette.build());
        final long[] blockData = section.blocks().packedData();
        if (blockData != null) {
            blockStates.putLongArray("data", blockData);
        }
        c.put("block_states", blockStates.build());

        // biomes
        final CompoundBinaryTag.Builder biomes = CompoundBinaryTag.builder();
        final ListBinaryTag.Builder<BinaryTag> biomePalette = ListBinaryTag.builder();
        for (final TypedKey<BiomeDefinition> biome : section.biomes().palette()) {
            biomePalette.add(StringBinaryTag.stringBinaryTag(biome.key().asString()));
        }
        biomes.put("palette", biomePalette.build());
        final long[] biomeData = section.biomes().packedData();
        if (biomeData != null) {
            biomes.putLongArray("data", biomeData);
        }
        c.put("biomes", biomes.build());

        return c.build();
    }

    public ChunkColumn fromNbt(final CompoundBinaryTag root, final int minY, final int height, final BlockState defaultBlock, final TypedKey<BiomeDefinition> defaultBiome) {
        final int chunkX = root.getInt("xPos");
        final int chunkZ = root.getInt("zPos");

        final ChunkColumn chunk = new ChunkColumn(chunkX, chunkZ, minY, height, defaultBlock, defaultBiome);
        chunk.setStatus(root.contains("status") ? Key.key(root.getString("status")) : ChunkColumn.FULL_STATUS);
        chunk.setInhabitedTime(root.getLong("InhabitedTime"));
        chunk.setLastUpdate(root.getLong("LastUpdate"));

        final ChunkLightData light = chunk.lightData();
        final int minSectionY = chunk.minSectionY();

        for (final BinaryTag tag : root.getList("sections")) {
            if (tag instanceof final CompoundBinaryTag sc) {
                final ChunkSection section = sectionFromNbt(sc, defaultBlock, defaultBiome);
                if (section != null) {
                    chunk.putSection(section);
                    final int lightIndex = section.sectionY() - minSectionY;
                    if (sc.contains("BlockLight")) {
                        light.setSectionArray(LightType.BLOCK, lightIndex, sc.getByteArray("BlockLight"));
                    }
                    if (sc.contains("SkyLight")) {
                        light.setSectionArray(LightType.SKY, lightIndex, sc.getByteArray("SkyLight"));
                    }
                }
            }
        }

        final boolean full = chunk.status().equals(ChunkColumn.FULL_STATUS);
        final CompoundBinaryTag stored = root.getCompound("Heightmaps");
        for (final Heightmap type : Heightmap.values()) {
            if (full && type.generationOnly()) continue; // full chunks have no generation heightmaps
            if (stored.contains(type.name())) {
                chunk.restoreHeightmap(type, stored.getLongArray(type.name()));
            }
        }

        blockEntitiesFromNbt(root, chunk);
        chunk.setPendingTicks(ticksFromNbt(root, chunkX, chunkZ));

        if (root.contains("LightHeightmap") && root.getBoolean("isLightOn")) {
            light.restoreHeightmap(root.getIntArray("LightHeightmap"));
        }
        chunk.setLightPopulated(root.contains("isLightOn") && root.getBoolean("isLightOn"));

        return chunk;
    }

    private @Nullable ChunkSection sectionFromNbt(final CompoundBinaryTag c, final BlockState defaultBlock, final TypedKey<BiomeDefinition> defaultBiome) {
        if (!c.contains("Y")) return null;
        final int sectionY = c.getByte("Y");

        // block_states
        final List<BlockState> blockPalette = new ArrayList<>();
        final CompoundBinaryTag bs = c.getCompound("block_states");
        for (final BinaryTag t : bs.getList("palette")) {
            if (t instanceof final CompoundBinaryTag entry) {
                blockPalette.add(blockStateFromNbt(entry));
            }
        }
        if (blockPalette.isEmpty()) blockPalette.add(defaultBlock);
        final PalettedContainer<BlockState> blocks =
                PalettedContainer.fromNbt(ChunkSection.BLOCK_COUNT, 4, blockPalette, bs.getLongArray("data"));

        // biomes
        final List<TypedKey<BiomeDefinition>> biomePalette = new ArrayList<>();
        final CompoundBinaryTag bio = !c.contains("biomes") && c.contains("noise_biomes")
                ? ((NbtMapType) V5119.expandNoiseBiomes(NbtMapType.of(c.getCompound("noise_biomes")))).toCompound()
                : c.getCompound("biomes");
        for (final BinaryTag t : bio.getList("palette")) {
            if (t instanceof final StringBinaryTag st) biomePalette.add(TypedKey.withRegistry(RegistryKey.BIOME, st.value()));
        }
        if (biomePalette.isEmpty()) biomePalette.add(defaultBiome);
        final PalettedContainer<TypedKey<BiomeDefinition>> biomes =
                PalettedContainer.fromNbt(ChunkSection.BIOME_COUNT, 1, biomePalette, bio.getLongArray("data"));

        return new ChunkSection(sectionY, blocks, biomes);
    }

    private BlockState blockStateFromNbt(final CompoundBinaryTag c) {
        final BlockData data = BlockStateCodecs.fromNbt(c);
        return data == null ? BlockState.defaultOf(BlockTypeKeys.AIR) : BlockState.of(data);
    }
}
