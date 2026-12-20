package fr.euphyllia.fidorial.server.world.structure;

import com.google.common.base.Preconditions;
import fr.euphyllia.fidorial.server.FidorialServer;
import fr.euphyllia.fidorial.server.command.brigadier.argument.location.AngleArgument;
import fr.euphyllia.fidorial.server.datapack.DatapackContents;
import fr.euphyllia.fidorial.server.entity.AbstractEntity;
import fr.euphyllia.fidorial.server.entity.player.ServerPlayer;
import fr.euphyllia.fidorial.server.network.protocol.packet.clientbound.play.ClientboundLevelChunkWithLightPacket;
import fr.euphyllia.fidorial.server.world.ChunkGenerator;
import fr.euphyllia.fidorial.server.world.ServerWorld;
import fr.euphyllia.fidorial.server.world.block.blockentity.BlockEntity;
import fr.euphyllia.fidorial.server.world.chunk.BlockState;
import fr.euphyllia.fidorial.server.world.chunk.ChunkColumn;
import fr.euphyllia.fidorial.server.world.entity.AnvilEntitySerializer;
import fr.euphyllia.fidorial.server.world.generation.random.LegacyRandom;
import fr.euphyllia.fidorial.server.world.generation.random.Seeds;
import fr.euphyllia.fidorial.server.world.generation.value.HeightAnchor;
import fr.euphyllia.fidorial.server.world.generation.value.HeightSource;
import fr.euphyllia.fidorial.server.world.structure.gen.ColumnTarget;
import fr.euphyllia.fidorial.server.world.structure.gen.StructureChunkGenerator;
import fr.euphyllia.fidorial.server.world.structure.jigsaw.JigsawAssembler;
import fr.euphyllia.fidorial.server.world.structure.jigsaw.StructureStart;
import fr.euphyllia.fidorial.server.world.structure.math.Box;
import fr.euphyllia.fidorial.server.world.structure.math.Rotations;
import fr.euphyllia.fidorial.server.world.structure.place.StructurePiece;
import fr.euphyllia.fidorial.server.world.structure.pool.TemplatePool;
import fr.euphyllia.fidorial.server.world.structure.processor.ProcessorList;
import fr.euphyllia.fidorial.server.world.structure.processor.Processors;
import fr.euphyllia.fidorial.server.world.structure.template.StructureTemplateImpl;
import fr.euphyllia.fidorial.server.world.structure.template.TemplateEntity;
import fr.euphyllia.fidorial.server.world.structure.template.TemplateParser;
import fr.euphyllia.fidorial.server.world.structure.template.TemplateWriter;
import fr.euphyllia.fidorial.server.world.structure.worldgen.JigsawStructure;
import fr.euphyllia.fidorial.server.world.structure.worldgen.StructureDefinition;
import fr.euphyllia.fidorial.server.world.structure.worldgen.TerrainAdaptation;
import fr.fidorial.math.BlockPosition;
import fr.fidorial.math.Location;
import fr.fidorial.math.Position;
import fr.fidorial.registry.TypedKey;
import fr.fidorial.registry.keys.BlockTypeKeys;
import fr.fidorial.world.ChunkPos;
import fr.fidorial.world.World;
import fr.fidorial.world.structure.Datapack;
import fr.fidorial.world.structure.StructureManager;
import fr.fidorial.world.structure.StructurePlacement;
import fr.fidorial.world.structure.StructureRotation;
import fr.fidorial.world.structure.StructureTemplate;
import net.kyori.adventure.key.Key;
import net.kyori.adventure.nbt.BinaryTagIO;
import net.kyori.adventure.nbt.CompoundBinaryTag;
import net.kyori.adventure.nbt.DoubleBinaryTag;
import net.kyori.adventure.nbt.FloatBinaryTag;
import net.kyori.adventure.nbt.ListBinaryTag;
import net.kyori.adventure.text.logger.slf4j.ComponentLogger;
import org.jspecify.annotations.Nullable;

import java.io.IOException;
import java.io.UncheckedIOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.Set;
import java.util.TreeSet;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.function.BooleanSupplier;

public final class StructureService implements StructureManager {

    private static final ComponentLogger LOGGER = ComponentLogger.logger(StructureService.class);

    /// Leaves the blocks of the world where the template holds air.
    private static final AnvilEntitySerializer ENTITIES = new AnvilEntitySerializer();

    private static final ProcessorList IGNORE_AIR = new ProcessorList(List.of(Processors.ignore(Set.of(BlockTypeKeys.AIR))));

    private final Path folder;
    private final BlockValidator validator;
    private final Map<Key, StructureChunkGenerator> generators = new ConcurrentHashMap<>();
    private final ExecutorService worker = Executors.newFixedThreadPool(2, runnable -> {
        final Thread thread = new Thread(runnable, "fidorial-structures");
        thread.setDaemon(true);
        return thread;
    });
    private volatile StructureRegistry registry;

    public StructureService(final Path folder, final BlockValidator validator) {
        this.folder = folder;
        this.validator = validator;
        this.registry = StructureRegistry.empty(validator);
    }

    public Path folder() {
        return folder;
    }

    /**
     * @param contents the data packs of {@link #folder()}, read by the registry module
     */
    public void load(final DatapackContents contents) {
        final long start = System.nanoTime();
        final StructureRegistry loaded = StructureRegistry.build(contents, validator);
        this.registry = loaded;
        for (final StructureChunkGenerator generator : generators.values()) {
            generator.reload(loaded);
        }
        LOGGER.info("[datapacks] {} pack(s) in {}: {} template(s), {} structure(s), {} structure set(s) generated ({} ms)",
                contents.packs().size(), folder, contents.templates().size(), loaded.structures().size(),
                loaded.structureSets().size(), (System.nanoTime() - start) / 1_000_000L);
    }

    public StructureRegistry registry() {
        return registry;
    }

    public ChunkGenerator wrap(final Key world, final ChunkGenerator base, final long seed, final BooleanSupplier generationEnabled) {
        if (base instanceof final StructureChunkGenerator already) {
            return already;
        }
        final StructureChunkGenerator generator = new StructureChunkGenerator(world, base, seed, registry, generationEnabled);
        generators.put(world, generator);
        return generator;
    }

    public void forget(final Key world) {
        generators.remove(world);
    }

    public @Nullable StructureChunkGenerator generator(final World world) {
        return world instanceof final ServerWorld serverWorld
                && serverWorld.generator instanceof final StructureChunkGenerator generator ? generator : null;
    }

    @Override
    public List<Datapack> datapacks() {
        return registry.contents().packs();
    }

    @Override
    public Set<Key> templates() {
        return registry.templateKeys();
    }

    @Override
    public Optional<StructureTemplate> template(final Key key) {
        return Optional.ofNullable(registry.template(key));
    }

    @Override
    public CompletableFuture<StructureTemplate> load(final Key key, final Path file) {
        Preconditions.checkArgument(key != null, "The key of a template must not be null");
        Preconditions.checkArgument(file != null, "The file of a template must not be null");
        return CompletableFuture.supplyAsync(() -> {
            final Set<String> unknown = new TreeSet<>();
            final StructureTemplateImpl template;
            try {
                template = TemplateParser.parse(key, Files.readAllBytes(file), unknown);
            } catch (final IOException failure) {
                throw new UncheckedIOException("Could not read the template " + key.asString() + " from " + file, failure);
            }
            if (!unknown.isEmpty()) {
                LOGGER.warn("The template {} read from {} holds blocks this server does not know, left out: {}",
                        key.asString(), file, unknown);
            }
            return template;
        }, worker);
    }

    @Override
    public Set<Key> structures() {
        return registry.structures().keySet();
    }

    @Override
    public CompletableFuture<@Nullable Void> reload() {
        return CompletableFuture.runAsync(() -> load(FidorialServer.getInstance().registries().datapacks()), worker);
    }

    public void shutdown() {
        worker.shutdownNow();
    }

    @Override
    public CompletableFuture<Integer> placeTemplate(final World world, final Position origin, final Key key,
                                                    final StructureRotation rotation) {
        final StructureTemplateImpl template = registry.template(key);
        if (template == null) {
            return CompletableFuture.failedFuture(new IllegalArgumentException("Unknown template " + key.asString()));
        }
        return placeTemplate(world, origin, template, StructurePlacement.DEFAULT.withRotation(rotation));
    }

    @Override
    public CompletableFuture<Integer> placeTemplate(final World world, final Position origin, final StructureTemplate template,
                                                    final StructurePlacement placement) {
        Preconditions.checkArgument(world != null, "The world of a template must not be null");
        Preconditions.checkArgument(origin != null, "The origin of a template must not be null");
        Preconditions.checkArgument(placement != null, "The placement of a template must not be null");
        Preconditions.checkArgument(template instanceof StructureTemplateImpl, "The template %s does not come from this server", template);
        final StructureTemplateImpl placed = (StructureTemplateImpl) template;
        final StructureChunkGenerator generator = generator(world);
        if (generator == null) {
            return CompletableFuture.failedFuture(new IllegalArgumentException("The world " + world.key().asString()
                    + " places no structure"));
        }
        final StructureRotation rotation = placement.rotation();
        final Box box = Rotations.box(origin.blockX(), origin.blockY(), origin.blockZ(),
                placed.sizeX(), placed.sizeY(), placed.sizeZ(), rotation);
        final ProcessorList processors = placement.ignoreAir() ? IGNORE_AIR : ProcessorList.EMPTY;
        final StructureGenerator structures = generator.structures();
        final ServerWorld serverWorld = (ServerWorld) world;
        final CompletableFuture<Integer> blocks = forEachChunk(serverWorld, box, target -> structures.placer().placeTemplate(
                placed, origin.blockX(), origin.blockY(), origin.blockZ(), rotation, processors, target, true));
        if (!placement.entities() || placed.entities().isEmpty()) {
            return blocks;
        }
        return blocks.thenCompose(written -> placeEntities(serverWorld, placed, origin, rotation).thenApply(_ -> written));
    }

    @Override
    public CompletableFuture<StructureTemplate> copy(final Key key, final World world, final BlockPosition from,
                                                     final BlockPosition to, final boolean entities) {
        Preconditions.checkArgument(key != null, "The key of a template must not be null");
        Preconditions.checkArgument(world instanceof ServerWorld, "The world %s does not come from this server", world);
        Preconditions.checkArgument(from != null && to != null, "The corners of a template must not be null");
        final ServerWorld serverWorld = (ServerWorld) world;
        final Box box = Box.of(from.blockX(), from.blockY(), from.blockZ(), to.blockX(), to.blockY(), to.blockZ());
        final List<CompletableFuture<CopiedChunk>> chunks = new ArrayList<>();
        for (int chunkX = box.minX() >> 4; chunkX <= box.maxX() >> 4; chunkX++) {
            for (int chunkZ = box.minZ() >> 4; chunkZ <= box.maxZ() >> 4; chunkZ++) {
                chunks.add(onChunk(serverWorld, chunkX, chunkZ, column -> copy(serverWorld, column, box, entities)));
            }
        }
        return CompletableFuture.allOf(chunks.toArray(new CompletableFuture[0])).thenApplyAsync(_ -> {
            final List<TemplateWriter.Block> blocks = new ArrayList<>();
            final List<TemplateEntity> copiedEntities = new ArrayList<>();
            for (final CompletableFuture<CopiedChunk> chunk : chunks) {
                blocks.addAll(chunk.join().blocks());
                copiedEntities.addAll(chunk.join().entities());
            }
            final CompoundBinaryTag root = TemplateWriter.write(box.maxX() - box.minX() + 1, box.maxY() - box.minY() + 1,
                    box.maxZ() - box.minZ() + 1, blocks, copiedEntities);
            try {
                return TemplateParser.parse(key, root, new TreeSet<>());
            } catch (final IOException failure) {
                throw new UncheckedIOException("Could not copy the template " + key.asString(), failure);
            }
        }, worker);
    }

    /// What a chunk gives to a template copied from its world.
    private record CopiedChunk(List<TemplateWriter.Block> blocks, List<TemplateEntity> entities) {
    }

    /// Copies the part of a box a chunk holds, on the thread owning the chunk.
    private static CopiedChunk copy(final ServerWorld world, final ChunkColumn column, final Box box, final boolean entities) {
        final int fromX = Math.max(box.minX(), column.chunkX() << 4);
        final int toX = Math.min(box.maxX(), (column.chunkX() << 4) + 15);
        final int fromZ = Math.max(box.minZ(), column.chunkZ() << 4);
        final int toZ = Math.min(box.maxZ(), (column.chunkZ() << 4) + 15);
        final List<TemplateWriter.Block> blocks = new ArrayList<>();
        for (int y = box.minY(); y <= box.maxY(); y++) {
            for (int x = fromX; x <= toX; x++) {
                for (int z = fromZ; z <= toZ; z++) {
                    final BlockState state = column.getBlock(x & 15, y, z & 15);
                    if (state.name().equals(BlockTypeKeys.STRUCTURE_VOID)) {
                        continue;
                    }
                    final BlockEntity blockEntity = column.blockEntity(x & 15, y, z & 15);
                    final CompoundBinaryTag nbt = blockEntity == null ? null : (blockEntity.data() == null
                            ? CompoundBinaryTag.empty() : blockEntity.data()).putString("id", blockEntity.type().key().asString());
                    blocks.add(new TemplateWriter.Block(x - box.minX(), y - box.minY(), z - box.minZ(), state, nbt));
                }
            }
        }
        if (!entities) {
            return new CopiedChunk(blocks, List.of());
        }
        final List<TemplateEntity> copied = new ArrayList<>();
        for (final AbstractEntity entity : world.entityManager().inChunk(new ChunkPos(column.chunkX(), column.chunkZ()))) {
            final Location at = entity.location();
            final double x = at.x() - box.minX();
            final double y = at.y() - box.minY();
            final double z = at.z() - box.minZ();
            if (!AnvilEntitySerializer.isPersistable(entity) || x < 0.0 || y < 0.0 || z < 0.0
                    || x >= box.maxX() - box.minX() + 1 || y >= box.maxY() - box.minY() + 1 || z >= box.maxZ() - box.minZ() + 1) {
                continue;
            }
            copied.add(new TemplateEntity(x, y, z, (int) Math.floor(x), (int) Math.floor(y), (int) Math.floor(z), ENTITIES.toNbt(entity)));
        }
        return new CopiedChunk(blocks, copied);
    }

    @Override
    public CompletableFuture<@Nullable Void> write(final StructureTemplate template, final Path file) {
        Preconditions.checkArgument(template instanceof StructureTemplateImpl, "The template %s does not come from this server", template);
        Preconditions.checkArgument(file != null, "The file of a template must not be null");
        final StructureTemplateImpl written = (StructureTemplateImpl) template;
        return CompletableFuture.runAsync(() -> {
            try {
                final Path folder = file.toAbsolutePath().getParent();
                if (folder != null) {
                    Files.createDirectories(folder);
                }
                BinaryTagIO.writer().write(TemplateWriter.write(written), file, BinaryTagIO.Compression.GZIP);
            } catch (final IOException failure) {
                throw new UncheckedIOException("Could not write the template " + written.key().asString() + " to " + file, failure);
            }
        }, worker);
    }

    /// Brings the entities of a template into a world, each on the thread owning the chunk it lands in, with a
    /// new UUID; those the server cannot create are left out.
    private static CompletableFuture<@Nullable Void> placeEntities(final ServerWorld world, final StructureTemplateImpl template,
                                                                   final Position origin, final StructureRotation rotation) {
        final Map<ChunkPos, List<CompoundBinaryTag>> byChunk = new HashMap<>();
        for (final TemplateEntity entity : template.entities()) {
            final double x = origin.blockX() + Rotations.x(rotation, entity.x(), entity.z());
            final double y = origin.blockY() + entity.y();
            final double z = origin.blockZ() + Rotations.z(rotation, entity.x(), entity.z());
            final ListBinaryTag facing = entity.nbt().getList("Rotation");
            final CompoundBinaryTag nbt = entity.nbt().remove("UUID")
                    .put("Pos", ListBinaryTag.builder().add(DoubleBinaryTag.doubleBinaryTag(x)).add(DoubleBinaryTag.doubleBinaryTag(y))
                            .add(DoubleBinaryTag.doubleBinaryTag(z)).build())
                    .put("Rotation", ListBinaryTag.builder()
                            .add(FloatBinaryTag.floatBinaryTag(AngleArgument.wrapDegrees(facing.getFloat(0) + rotation.quarterTurns() * 90.0f)))
                            .add(FloatBinaryTag.floatBinaryTag(facing.getFloat(1))).build());
            byChunk.computeIfAbsent(new ChunkPos((int) Math.floor(x) >> 4, (int) Math.floor(z) >> 4), _ -> new ArrayList<>()).add(nbt);
        }
        final FidorialServer server = FidorialServer.getInstance();
        final List<CompletableFuture<@Nullable Void>> pending = new ArrayList<>();
        for (final Map.Entry<ChunkPos, List<CompoundBinaryTag>> chunk : byChunk.entrySet()) {
            pending.add(onChunk(world, chunk.getKey().x(), chunk.getKey().z(), _ -> {
                for (final CompoundBinaryTag nbt : chunk.getValue()) {
                    final AbstractEntity entity = ENTITIES.fromNbt(nbt, world, server.entities().ids()::allocate);
                    if (entity != null) {
                        server.entities().spawn(entity);
                    }
                }
                return null;
            }));
        }
        return CompletableFuture.allOf(pending.toArray(new CompletableFuture[0]));
    }

    @Override
    public CompletableFuture<Integer> placeStructure(final World world, final Position position, final Key key) {
        final StructureChunkGenerator generator = generator(world);
        final StructureDefinition structure = registry.structure(key);
        if (generator == null || structure == null) {
            return CompletableFuture.failedFuture(new IllegalArgumentException("Unknown structure " + key.asString()));
        }
        final StructureGenerator structures = generator.structures();
        return CompletableFuture
                .supplyAsync(() -> structures.generate(structure, position.chunkX(), position.chunkZ()), worker)
                .thenCompose(start -> placeStart((ServerWorld) world, structures, start));
    }

    public CompletableFuture<Integer> placeJigsaw(final World world, final Position position, final TypedKey<TemplatePool> pool,
                                                  final Key target, final int maxDepth) {
        final StructureChunkGenerator generator = generator(world);
        if (generator == null || registry.pool(pool) == null) {
            return CompletableFuture.failedFuture(new IllegalArgumentException("Unknown pool " + pool.key().asString()));
        }
        final StructureGenerator structures = generator.structures();
        final JigsawStructure synthetic = new JigsawStructure(pool.key(), Set.of(), pool, target, Math.clamp(maxDepth, 0, 20),
                new HeightSource.Constant(new HeightAnchor.Absolute(position.blockY())), null, 128, 128, false,
                TerrainAdaptation.NONE, true, 0, 0, List.of());
        return CompletableFuture.supplyAsync(() -> {
            final LegacyRandom random = new LegacyRandom(structures.terrain().seed()
                    ^ Seeds.ofPosition(position.blockX(), position.blockY(), position.blockZ()));
            final JigsawAssembler.Stub stub = structures.assembler().stub(synthetic, pool, target,
                    position.blockX(), position.blockY(), position.blockZ(), random, false);
            return stub == null ? StructureStart.EMPTY : structures.assembler().assemble(stub);
        }, worker).thenCompose(start -> placeStart((ServerWorld) world, structures, start));
    }

    @Override
    public CompletableFuture<Optional<BlockPosition>> locate(final World world, final Position origin, final Key structure,
                                                             final int radiusCells) {
        final StructureChunkGenerator generator = generator(world);
        if (generator == null) {
            return CompletableFuture.completedFuture(Optional.empty());
        }
        final StructureGenerator structures = generator.structures();
        return CompletableFuture.supplyAsync(() -> {
            final StructureGenerator.Located located = structures.locate(structure, origin.blockX(), origin.blockZ(), radiusCells);
            return Optional.ofNullable(located).map(found -> Position.block(found.x(), found.y(), found.z()));
        }, worker);
    }

    private CompletableFuture<Integer> placeStart(final ServerWorld world, final StructureGenerator structures,
                                                  final StructureStart start) {
        if (start.isEmpty() || start.bounds() == null) {
            return CompletableFuture.completedFuture(0);
        }
        return forEachChunk(world, start.bounds(), target -> {
            int written = 0;
            for (final StructurePiece piece : start.pieces()) {
                final int before = target.written();
                structures.placer().place(piece, start.structure(), target);
                written += target.written() - before;
            }
            return written;
        }).thenApply(_ -> start.pieces().size());
    }

    private interface ChunkWork {
        int run(ColumnTarget target);
    }

    private interface ChunkTask<T extends @Nullable Object> {
        T run(ChunkColumn column);
    }

    private CompletableFuture<Integer> forEachChunk(final ServerWorld world, final Box box, final ChunkWork work) {
        final AtomicInteger total = new AtomicInteger();
        final List<CompletableFuture<@Nullable Void>> pending = new ArrayList<>();
        for (int chunkX = box.minX() >> 4; chunkX <= box.maxX() >> 4; chunkX++) {
            for (int chunkZ = box.minZ() >> 4; chunkZ <= box.maxZ() >> 4; chunkZ++) {
                final int cx = chunkX;
                final int cz = chunkZ;
                pending.add(onChunk(world, cx, cz, column -> {
                    final int written = work.run(new ColumnTarget(column));
                    if (written > 0) {
                        total.addAndGet(written);
                        world.markDirty(cx, cz);
                        world.relightChunk(cx, cz);
                        resend(world, column);
                    }
                    return null;
                }));
            }
        }
        return CompletableFuture.allOf(pending.toArray(new CompletableFuture[0])).thenApply(_ -> total.get());
    }

    /// Runs a task on a chunk, on the thread owning it, loading the chunk when needed.
    private static <T extends @Nullable Object> CompletableFuture<T> onChunk(final ServerWorld world, final int chunkX,
                                                                             final int chunkZ, final ChunkTask<T> task) {
        final CompletableFuture<T> future = new CompletableFuture<>();
        final boolean scheduled = world.scheduler().execute(world.key(), new ChunkPos(chunkX, chunkZ), () -> {
            try {
                future.complete(task.run(world.getChunk(chunkX, chunkZ)));
            } catch (final IOException failure) {
                future.completeExceptionally(new UncheckedIOException(failure));
            } catch (final RuntimeException failure) {
                future.completeExceptionally(failure);
            }
        });
        if (!scheduled) {
            future.completeExceptionally(new IllegalStateException("Could not reach the chunk " + chunkX + ", " + chunkZ
                    + " of " + world.key().asString()));
        }
        return future;
    }

    private static void resend(final ServerWorld world, final ChunkColumn column) {
        final FidorialServer server = FidorialServer.getInstance();
        final ClientboundLevelChunkWithLightPacket packet = new ClientboundLevelChunkWithLightPacket(
                server.worlds().chunkSerializer(), column, world.generator.dimensionType().hasSkylight());
        final int range = server.config().general().viewDistance() + 1;
        for (final ServerPlayer player : server.players().online()) {
            if (player.isRemoved() || !player.world().equals(world)) {
                continue;
            }
            final ChunkPos chunk = player.chunk();
            if (Math.abs(chunk.x() - column.chunkX()) <= range && Math.abs(chunk.z() - column.chunkZ()) <= range) {
                player.connection().send(packet);
            }
        }
    }
}
