package fr.euphyllia.fidorial.server.tests;

import fr.euphyllia.fidorial.server.VersionConstants;
import fr.euphyllia.fidorial.server.entity.AbstractEntity;
import fr.euphyllia.fidorial.server.entity.EntityTypes;
import fr.euphyllia.fidorial.server.entity.mob.MobFactories;
import fr.euphyllia.fidorial.server.world.ServerWorld;
import fr.euphyllia.fidorial.server.world.block.blockentity.BlockEntity;
import fr.euphyllia.fidorial.server.world.block.blockentity.BlockEntityTypes;
import fr.euphyllia.fidorial.server.world.entity.AnvilEntitySerializer;
import fr.fidorial.math.BlockPosition;
import fr.fidorial.math.Location;
import fr.fidorial.math.Position;
import fr.fidorial.registry.keys.BlockTypeKeys;
import fr.fidorial.testing.ScenarioTestHelper;
import fr.fidorial.testing.annotation.ScenarioTest;
import fr.fidorial.world.BlockFace;
import fr.fidorial.world.World;
import fr.fidorial.world.block.BlockData;
import fr.fidorial.world.block.Blocks;
import fr.fidorial.world.structure.StructureManager;
import fr.fidorial.world.structure.StructurePlacement;
import fr.fidorial.world.structure.StructureRotation;
import fr.fidorial.world.structure.StructureTemplate;
import net.kyori.adventure.key.Key;
import net.kyori.adventure.nbt.BinaryTagIO;
import net.kyori.adventure.nbt.CompoundBinaryTag;
import net.kyori.adventure.nbt.DoubleBinaryTag;
import net.kyori.adventure.nbt.FloatBinaryTag;
import net.kyori.adventure.nbt.IntBinaryTag;
import net.kyori.adventure.nbt.ListBinaryTag;
import org.jspecify.annotations.Nullable;

import java.io.IOException;
import java.io.UncheckedIOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import java.util.Objects;
import java.util.UUID;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.CompletionException;
import java.util.concurrent.atomic.AtomicReference;

import static fr.euphyllia.fidorial.server.tests.BlockTestSupport.Y;
import static fr.euphyllia.fidorial.server.tests.BlockTestSupport.load;
import static fr.euphyllia.fidorial.server.tests.BlockTestSupport.server;
import static fr.euphyllia.fidorial.server.tests.BlockTestSupport.set;
import static fr.fidorial.world.block.BlockProperties.HORIZONTAL_FACING;

/// Templates read from the files of a plugin and placed in a world.
@SuppressWarnings("unused")
public final class StructureFileTests {

    private static final Key KEY = Key.key("scenario_test", "hut");
    private static final UUID PIG_UUID = new UUID(1L, 2L);

    private StructureFileTests() {
    }

    @ScenarioTest(timeoutTicks = 100)
    public static void aTemplateIsReadFromAFile(final ScenarioTestHelper helper) {
        final World world = helper.world();
        final AtomicReference<CompletableFuture<StructureTemplate>> loading = new AtomicReference<>();
        final AtomicReference<CompletableFuture<Integer>> placing = new AtomicReference<>();
        helper.sequence()
                .execute(() -> {
                    load(world, Position.block(0, Y, 0));
                    set(world, Position.block(1, Y, 0), Blocks.data(BlockTypeKeys.DIRT));
                    loading.set(structures().load(KEY, hut()));
                })
                .waitUntil(() -> loading.get().isDone(), "The template should be read")
                .execute(() -> {
                    final StructureTemplate template = loading.get().join();
                    helper.assertTrue(template.key().equals(KEY) && template.sizeX() == 3 && template.sizeY() == 2
                                    && template.sizeZ() == 1 && template.blockCount() == 4 && template.entityCount() == 1,
                            "The template should hold its four blocks and its pig, not be " + template);
                    placing.set(structures().placeTemplate(world, Position.block(0, Y, 0), template, StructurePlacement.DEFAULT));
                })
                .waitUntil(() -> placing.get().isDone(), "The template should be placed")
                .execute(() -> {
                    helper.assertTrue(placing.get().join() == 4, "Every block of the template should be written");
                    helper.assertTrue(is(world, Position.block(0, Y, 0), Blocks.data(BlockTypeKeys.STONE)), "The stone should be placed");
                    helper.assertTrue(is(world, Position.block(1, Y, 0), Blocks.data(BlockTypeKeys.AIR)),
                            "The air of the template should clear the dirt");
                    helper.assertTrue(is(world, Position.block(0, Y + 1, 0), stairs(BlockFace.EAST)), "The stairs should face east");
                    final BlockEntity chest = blockEntity(world, Position.block(2, Y, 0));
                    helper.assertTrue(chest != null && chest.data() != null && chest.data().getList("Items").size() == 1,
                            "The chest should keep the diamond it holds, not be " + chest);
                })
                .build();
    }

    @ScenarioTest(timeoutTicks = 100)
    public static void ignoredAirLeavesTheWorldAsItIs(final ScenarioTestHelper helper) {
        final World world = helper.world();
        final AtomicReference<CompletableFuture<Integer>> placing = new AtomicReference<>();
        helper.sequence()
                .execute(() -> {
                    load(world, Position.block(0, Y, 0));
                    set(world, Position.block(1, Y, 0), Blocks.data(BlockTypeKeys.DIRT));
                    placing.set(structures().load(KEY, hut()).thenCompose(template -> structures().placeTemplate(world,
                            Position.block(0, Y, 0), template, StructurePlacement.DEFAULT.withIgnoreAir(true))));
                })
                .waitUntil(() -> placing.get().isDone(), "The template should be placed")
                .execute(() -> {
                    helper.assertTrue(placing.get().join() == 3, "Every block but the air should be written");
                    helper.assertTrue(is(world, Position.block(1, Y, 0), Blocks.data(BlockTypeKeys.DIRT)),
                            "The dirt should stay where the template holds air");
                })
                .build();
    }

    @ScenarioTest(timeoutTicks = 100)
    public static void aTurnedTemplateTurnsItsBlocks(final ScenarioTestHelper helper) {
        final World world = helper.world();
        final AtomicReference<CompletableFuture<Integer>> placing = new AtomicReference<>();
        helper.sequence()
                .execute(() -> {
                    load(world, Position.block(0, Y, 0));
                    placing.set(structures().load(KEY, hut()).thenCompose(template -> structures().placeTemplate(world,
                            Position.block(0, Y, 0), template, StructurePlacement.DEFAULT.withRotation(StructureRotation.CLOCKWISE_90))));
                })
                .waitUntil(() -> placing.get().isDone(), "The template should be placed")
                .execute(() -> {
                    helper.assertTrue(is(world, Position.block(0, Y, 0), Blocks.data(BlockTypeKeys.STONE)), "The stone should stay at the origin");
                    helper.assertTrue(blockEntity(world, Position.block(0, Y, 2)) != null,
                            "The chest should turn from east of the origin to south of it");
                    helper.assertTrue(is(world, Position.block(0, Y + 1, 0), stairs(BlockFace.SOUTH)),
                            "The stairs should turn from east to south");
                })
                .build();
    }

    @ScenarioTest(timeoutTicks = 100)
    public static void entitiesComeWithTheTemplate(final ScenarioTestHelper helper) {
        final World world = helper.world();
        final AtomicReference<CompletableFuture<Integer>> placing = new AtomicReference<>();
        helper.sequence()
                .execute(() -> {
                    load(world, Position.block(0, Y, 0));
                    placing.set(structures().load(KEY, hut()).thenCompose(template -> structures()
                            .placeTemplate(world, Position.block(0, Y, 0), template, StructurePlacement.DEFAULT)
                            .thenCompose(_ -> structures().placeTemplate(world, Position.block(0, Y, 0), template,
                                    StructurePlacement.DEFAULT.withRotation(StructureRotation.CLOCKWISE_90)))));
                })
                .waitUntil(() -> placing.get().isDone(), "The template should be placed twice")
                .execute(() -> {
                    final List<AbstractEntity> pigs = pigs(world);
                    helper.assertTrue(pigs.size() == 2 && !pigs.getFirst().uuid().equals(pigs.getLast().uuid())
                                    && pigs.stream().noneMatch(pig -> pig.uuid().equals(PIG_UUID)),
                            "Each placement should bring a pig of its own, not " + pigs);
                    helper.assertTrue(pigs.stream().anyMatch(pig -> near(pig.location(), 2.5, Y + 1, 0.5, 0.0f)),
                            "A pig should stand on the chest, facing south as saved");
                    helper.assertTrue(pigs.stream().anyMatch(pig -> near(pig.location(), 0.5, Y + 1, 2.5, 90.0f)),
                            "The pig of the turned template should turn with it, onto the turned chest");
                })
                .build();
    }

    @ScenarioTest(timeoutTicks = 100)
    public static void entitiesMayStayInTheTemplate(final ScenarioTestHelper helper) {
        final World world = helper.world();
        final AtomicReference<CompletableFuture<Integer>> placing = new AtomicReference<>();
        helper.sequence()
                .execute(() -> {
                    load(world, Position.block(0, Y, 0));
                    placing.set(structures().load(KEY, hut()).thenCompose(template -> structures().placeTemplate(world,
                            Position.block(0, Y, 0), template, StructurePlacement.DEFAULT.withEntities(false))));
                })
                .waitUntil(() -> placing.get().isDone(), "The template should be placed")
                .execute(() -> helper.assertTrue(pigs(world).isEmpty(), "No pig should come without its entities"))
                .build();
    }

    @ScenarioTest(timeoutTicks = 200)
    public static void aCopiedPartComesBackWhereItIsPlaced(final ScenarioTestHelper helper) {
        final World world = helper.world();
        final AtomicReference<CompletableFuture<StructureTemplate>> copying = new AtomicReference<>();
        final AtomicReference<CompletableFuture<@Nullable Void>> writing = new AtomicReference<>();
        final AtomicReference<CompletableFuture<Integer>> placing = new AtomicReference<>();
        final Path file = Path.of(System.getProperty("java.io.tmpdir"), "fidorial-" + UUID.randomUUID(), "hut.nbt");
        helper.sequence()
                .execute(() -> {
                    build(world);
                    copying.set(structures().copy(KEY, world, Position.block(2, Y + 1, 0), Position.block(0, Y, 0), true));
                })
                .waitUntil(() -> copying.get().isDone(), "The part should be copied")
                .execute(() -> {
                    final StructureTemplate template = copying.get().join();
                    helper.assertTrue(template.sizeX() == 3 && template.sizeY() == 2 && template.sizeZ() == 1
                                    && template.blockCount() == 5 && template.entityCount() == 1,
                            "The copy should hold every block but the structure void, and the pig, not be " + template);
                    writing.set(structures().write(template, file));
                })
                .waitUntil(() -> writing.get().isDone(), "The template should be written")
                .execute(() -> {
                    writing.get().join();
                    final CompoundBinaryTag root = read(file);
                    helper.assertTrue(root.getInt("DataVersion") == VersionConstants.DATA_VERSION
                                    && root.getList("palette").stream().allMatch(entry -> ((CompoundBinaryTag) entry).keySet().contains("id")),
                            "The file should be written as a structure block of this version writes it, not as " + root);
                    placing.set(structures().load(KEY, file).thenCompose(template -> structures().placeTemplate(world,
                            Position.block(0, Y, 8), template, StructurePlacement.DEFAULT)));
                })
                .waitUntil(() -> placing.get().isDone(), "The copy should be placed")
                .execute(() -> {
                    placing.get().join();
                    helper.assertTrue(is(world, Position.block(0, Y, 8), Blocks.data(BlockTypeKeys.STONE)), "The stone should come back");
                    helper.assertTrue(is(world, Position.block(0, Y + 1, 8), stairs(BlockFace.EAST)), "The stairs should come back facing east");
                    final BlockEntity chest = blockEntity(world, Position.block(2, Y, 8));
                    helper.assertTrue(chest != null && chest.data() != null && chest.data().getList("Items").size() == 1,
                            "The chest should come back with its diamond, not be " + chest);
                    helper.assertTrue(pigs(world).stream().anyMatch(pig -> pig.location().z() >= 8.0 && pig.location().z() < 9.0),
                            "The pig should come back on the chest");
                })
                .build();
    }

    @ScenarioTest(timeoutTicks = 100)
    public static void aCopyMayLeaveTheEntities(final ScenarioTestHelper helper) {
        final World world = helper.world();
        final AtomicReference<CompletableFuture<StructureTemplate>> copying = new AtomicReference<>();
        helper.sequence()
                .execute(() -> {
                    build(world);
                    copying.set(structures().copy(KEY, world, Position.block(0, Y, 0), Position.block(2, Y + 1, 0), false));
                })
                .waitUntil(() -> copying.get().isDone(), "The part should be copied")
                .execute(() -> helper.assertTrue(copying.get().join().entityCount() == 0, "The pig should stay out of the copy"))
                .build();
    }

    @ScenarioTest(timeoutTicks = 40)
    public static void aMissingFileIsNotRead(final ScenarioTestHelper helper) {
        final AtomicReference<CompletableFuture<StructureTemplate>> loading = new AtomicReference<>();
        helper.sequence()
                .execute(() -> loading.set(structures().load(KEY, Path.of("missing", "hut.nbt"))))
                .waitUntil(() -> loading.get().isDone(), "The read should end")
                .execute(() -> {
                    Throwable failure = null;
                    try {
                        loading.get().join();
                    } catch (final CompletionException expected) {
                        failure = expected.getCause();
                    }
                    helper.assertTrue(failure instanceof UncheckedIOException, "A missing file should fail the read, not give " + failure);
                })
                .build();
    }

    /// Builds the hut in a world: the stone, the stairs on it, a structure void beside them, the chest holding a
    /// diamond and a pig on it.
    private static void build(final World world) {
        load(world, Position.block(0, Y, 0));
        set(world, Position.block(0, Y, 0), Blocks.data(BlockTypeKeys.STONE));
        set(world, Position.block(0, Y + 1, 0), stairs(BlockFace.EAST));
        set(world, Position.block(1, Y + 1, 0), Blocks.data(BlockTypeKeys.STRUCTURE_VOID));
        set(world, Position.block(2, Y, 0), Blocks.data(BlockTypeKeys.CHEST));
        try {
            final CompoundBinaryTag diamond = CompoundBinaryTag.builder()
                    .putByte("Slot", (byte) 0).putString("id", "minecraft:diamond").putInt("count", 1).build();
            ((ServerWorld) world).getChunk(0, 0).putBlockEntity(new BlockEntity(2, Y, 0,
                    Objects.requireNonNull(BlockEntityTypes.typeIdentifier(BlockTypeKeys.CHEST)),
                    CompoundBinaryTag.builder().put("Items", ListBinaryTag.builder().add(diamond).build()).build()));
        } catch (final IOException failure) {
            throw new UncheckedIOException(failure);
        }
        server().entities().spawn(MobFactories.create(EntityTypes.PIG, server().entities().ids().allocate(),
                Location.of(world, 2.5, Y + 1, 0.5, 0.0f, 0.0f)));
    }

    private static CompoundBinaryTag read(final Path file) {
        try {
            return BinaryTagIO.reader().read(file, BinaryTagIO.Compression.GZIP);
        } catch (final IOException failure) {
            throw new UncheckedIOException(failure);
        }
    }

    private static List<AbstractEntity> pigs(final World world) {
        return ((ServerWorld) world).entityManager().all().stream().filter(entity -> entity.type() == EntityTypes.PIG).toList();
    }

    private static boolean near(final Location location, final double x, final double y, final double z, final float yaw) {
        return Math.abs(location.x() - x) < 1.0e-6 && Math.abs(location.y() - y) < 1.0e-6 && Math.abs(location.z() - z) < 1.0e-6
                && Math.abs(location.yaw() - yaw) < 1.0e-3f;
    }

    private static StructureManager structures() {
        return server().worlds().structures();
    }

    private static BlockData stairs(final BlockFace facing) {
        return Blocks.data(BlockTypeKeys.OAK_STAIRS, HORIZONTAL_FACING.is(facing));
    }

    private static boolean is(final World world, final BlockPosition position, final BlockData expected) {
        return world.blockStateId(position) == expected.networkId();
    }

    private static @Nullable BlockEntity blockEntity(final World world, final BlockPosition position) {
        try {
            return ((ServerWorld) world).getChunk(position.chunkX(), position.chunkZ())
                    .blockEntity(position.blockX() & 15, position.blockY(), position.blockZ() & 15);
        } catch (final IOException failure) {
            throw new UncheckedIOException(failure);
        }
    }

    /// Writes a template three blocks long and two high, as a structure block saves it: stone, air and a
    /// chest holding a diamond along X, stairs facing east on the stone, and a pig on the chest.
    private static Path hut() {
        final ListBinaryTag palette = ListBinaryTag.builder()
                .add(CompoundBinaryTag.builder().putString("id", "minecraft:stone").build())
                .add(CompoundBinaryTag.builder().putString("id", "minecraft:air").build())
                .add(CompoundBinaryTag.builder().putString("id", "minecraft:chest").build())
                .add(CompoundBinaryTag.builder().putString("id", "minecraft:oak_stairs")
                        .put("properties", CompoundBinaryTag.builder().putString("facing", "east").build()).build())
                .build();
        final CompoundBinaryTag diamond = CompoundBinaryTag.builder()
                .putByte("Slot", (byte) 0).putString("id", "minecraft:diamond").putInt("count", 1).build();
        final ListBinaryTag blocks = ListBinaryTag.builder()
                .add(block(0, 0, 0, 0, null))
                .add(block(1, 0, 0, 1, null))
                .add(block(2, 0, 0, 2, CompoundBinaryTag.builder().putString("id", "minecraft:chest")
                        .put("Items", ListBinaryTag.builder().add(diamond).build()).build()))
                .add(block(0, 1, 0, 3, null))
                .build();
        final CompoundBinaryTag root = CompoundBinaryTag.builder()
                .put("size", ints(3, 2, 1))
                .put("palette", palette)
                .put("blocks", blocks)
                .put("entities", ListBinaryTag.builder().add(CompoundBinaryTag.builder()
                        .put("pos", ListBinaryTag.builder().add(DoubleBinaryTag.doubleBinaryTag(2.5))
                                .add(DoubleBinaryTag.doubleBinaryTag(1.0)).add(DoubleBinaryTag.doubleBinaryTag(0.5)).build())
                        .put("blockPos", ints(2, 1, 0))
                        .put("nbt", CompoundBinaryTag.builder().putString("id", "minecraft:pig")
                                .putIntArray("UUID", AnvilEntitySerializer.uuidToInts(PIG_UUID))
                                .put("Rotation", ListBinaryTag.builder().add(FloatBinaryTag.floatBinaryTag(0.0f))
                                        .add(FloatBinaryTag.floatBinaryTag(0.0f)).build())
                                .build())
                        .build()).build())
                .build();
        try {
            final Path file = Files.createTempFile("hut", ".nbt");
            BinaryTagIO.writer().write(root, file, BinaryTagIO.Compression.GZIP);
            return file;
        } catch (final IOException failure) {
            throw new UncheckedIOException(failure);
        }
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
