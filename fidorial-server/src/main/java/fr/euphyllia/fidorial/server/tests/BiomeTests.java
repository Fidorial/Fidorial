package fr.euphyllia.fidorial.server.tests;

import fr.euphyllia.fidorial.server.FidorialServer;
import fr.euphyllia.fidorial.server.entity.player.ServerPlayer;
import fr.euphyllia.fidorial.server.network.protocol.packet.clientbound.play.ClientboundChunksBiomesPacket;
import fr.fidorial.command.CommandSource;
import fr.fidorial.entity.GameMode;
import fr.fidorial.math.Location;
import fr.fidorial.math.Position;
import fr.fidorial.registry.RegistryKey;
import fr.fidorial.registry.TypedKey;
import fr.fidorial.registry.keys.BiomeKeys;
import fr.fidorial.testing.ScenarioTestHelper;
import fr.fidorial.testing.annotation.ScenarioTest;
import fr.fidorial.world.ChunkPos;
import fr.fidorial.world.World;
import fr.fidorial.world.biome.BiomeDefinition;
import net.kyori.adventure.key.Key;

import java.util.concurrent.CompletableFuture;
import java.util.concurrent.atomic.AtomicReference;

import static fr.euphyllia.fidorial.server.tests.BlockDropTests.Y;

/**
 * The biomes of a world changed while it runs: block by block, by box, by whole chunk, sent to the
 * players who see them, and through {@code /fillbiome}.
 */
@SuppressWarnings("unused")
public final class BiomeTests {

    private BiomeTests() {
    }

    private static TypedKey<BiomeDefinition> biomeAt(final World world, final int x, final int y, final int z) {
        return world.biomeAt(Position.block(x, y, z)).orElseThrow();
    }

    /**
     * {@return a biome other than the one at the origin of the test world}
     */
    private static TypedKey<BiomeDefinition> otherThanAtOrigin(final World world, final TypedKey<BiomeDefinition> wanted) {
        return biomeAt(world, 0, Y, 0).equals(wanted) ? BiomeKeys.SNOWY_PLAINS : wanted;
    }

    @ScenarioTest(timeoutTicks = 100)
    public static void aBlockTakesABiomeOfItsOwn(final ScenarioTestHelper helper) {
        final World world = helper.world();
        final TypedKey<BiomeDefinition> before = biomeAt(world, 0, Y, 0);
        final TypedKey<BiomeDefinition> desert = otherThanAtOrigin(world, BiomeKeys.DESERT);
        final AtomicReference<CompletableFuture<Boolean>> change = new AtomicReference<>();
        helper.sequence()
                .execute(() -> change.set(world.setBiome(Position.block(1, Y + 1, 2), desert)))
                .waitUntil(() -> change.get().isDone(), "Expected the biome to be set")
                .execute(() -> {
                    helper.assertTrue(change.get().join(), "Setting a new biome should change the block");
                    helper.assertTrue(biomeAt(world, 1, Y + 1, 2).equals(desert), "The block should take the biome");
                    helper.assertTrue(biomeAt(world, 0, Y + 1, 2).equals(before) && biomeAt(world, 1, Y, 2).equals(before)
                                    && biomeAt(world, 1, Y + 1, 3).equals(before),
                            "The blocks next to it should keep their biome");
                    change.set(world.setBiome(Position.block(1, Y + 1, 2), desert));
                })
                .waitUntil(() -> change.get().isDone(), "Expected the biome to be set again")
                .execute(() -> helper.assertFalse(change.get().join(),
                        "Setting the biome a block already has should change nothing"))
                .build();
    }

    @ScenarioTest(timeoutTicks = 100)
    public static void aBoxChangesEveryBlockOfIt(final ScenarioTestHelper helper) {
        final World world = helper.world();
        final TypedKey<BiomeDefinition> before = biomeAt(world, 0, Y, 0);
        final TypedKey<BiomeDefinition> jungle = otherThanAtOrigin(world, BiomeKeys.JUNGLE);
        final AtomicReference<CompletableFuture<Integer>> fill = new AtomicReference<>();
        helper.sequence()
                // corners in any order, across the border of two chunks
                .execute(() -> fill.set(world.fillBiome(Position.block(17, Y + 1, 5), Position.block(14, Y, 3), jungle)))
                .waitUntil(() -> fill.get().isDone(), "Expected the biomes to be filled")
                .execute(() -> {
                    helper.assertTrue(fill.get().join() == 4 * 2 * 3, "24 blocks should change, not " + fill.get().join());
                    helper.assertTrue(biomeAt(world, 14, Y, 3).equals(jungle) && biomeAt(world, 17, Y + 1, 5).equals(jungle),
                            "The corners of the box should take the biome");
                    helper.assertTrue(biomeAt(world, 13, Y, 3).equals(before) && biomeAt(world, 18, Y, 3).equals(before)
                                    && biomeAt(world, 14, Y + 2, 3).equals(before) && biomeAt(world, 14, Y, 6).equals(before),
                            "The blocks around the box should keep their biome");
                    rejects(helper, () -> world.fillBiome(Position.block(0, Y, 0), Position.block(1, Y, 1),
                            TypedKey.withRegistry(RegistryKey.BIOME, Key.key("fidorial_test", "no_such_biome"))));
                    fill.set(world.fillBiome(Position.block(0, world.minY() - 40, 0), Position.block(3, world.minY() - 20, 3), jungle));
                })
                .waitUntil(() -> fill.get().isDone(), "Expected the fill below the world to complete")
                .execute(() -> helper.assertTrue(fill.get().join() == 0, "Nothing below the world should change"))
                .build();
    }

    private static void rejects(final ScenarioTestHelper helper, final Runnable change) {
        try {
            change.run();
        } catch (final IllegalArgumentException expected) {
            return;
        }
        helper.fail("A biome that is not registered should be refused");
    }

    @ScenarioTest(timeoutTicks = 200)
    public static void aWholeChunkTakesABiome(final ScenarioTestHelper helper) {
        final World world = helper.world();
        final TypedKey<BiomeDefinition> badlands = otherThanAtOrigin(world, BiomeKeys.BADLANDS);
        final AtomicReference<CompletableFuture<Integer>> fill = new AtomicReference<>();
        helper.sequence()
                .execute(() -> fill.set(world.fillBiome(new ChunkPos(1, 0), badlands)))
                .waitUntil(() -> fill.get().isDone(), "Expected the chunk to be filled")
                .execute(() -> {
                    final int blocks = 16 * 16 * world.height();
                    helper.assertTrue(fill.get().join() == blocks,
                            "Every block of the chunk should change, " + blocks + ", not " + fill.get().join());
                    helper.assertTrue(biomeAt(world, 16, world.minY(), 0).equals(badlands)
                                    && biomeAt(world, 31, world.minY() + world.height() - 1, 15).equals(badlands),
                            "The chunk should take the biome from its bottom to its top");
                    helper.assertFalse(biomeAt(world, 15, Y, 0).equals(badlands) || biomeAt(world, 32, Y, 0).equals(badlands),
                            "The chunks around should keep their biome");
                })
                .build();
    }

    @ScenarioTest(timeoutTicks = 100)
    public static void playersSeeingAChunkAreSentItsBiomes(final ScenarioTestHelper helper) {
        final World world = helper.world();
        final ServerPlayer player = (ServerPlayer) helper.summonPlayer("biome_watcher",
                Location.of(world, 8.5, Y, 8.5, 0f, 0f), GameMode.CREATIVE);
        final TypedKey<BiomeDefinition> desert = otherThanAtOrigin(world, BiomeKeys.DESERT);
        helper.sequence()
                .execute(() -> {
                    player.connection().mockRecord();
                    world.fillBiome(new ChunkPos(0, 0), desert);
                })
                .waitUntil(() -> player.connection().mockRecorded().stream()
                                .anyMatch(packet -> packet instanceof final ClientboundChunksBiomesPacket biomes
                                        && biomes.chunks().stream().anyMatch(chunk -> chunk.chunkX() == 0 && chunk.chunkZ() == 0)),
                        "A player who sees a chunk should be sent its new biomes")
                .build();
    }

    @ScenarioTest(timeoutTicks = 200)
    public static void fillBiomeCommandChangesTheBlocks(final ScenarioTestHelper helper) {
        final FidorialServer server = FidorialServer.getInstance();
        final World world = helper.world();
        final TypedKey<BiomeDefinition> desert = otherThanAtOrigin(world, BiomeKeys.DESERT);
        final CommandSource source = CommandSource.of(server.console()).at(Location.of(world, 0.5, Y, 0.5, 0f, 0f));
        helper.sequence()
                .execute(() -> server.commands().dispatchAsyncResult(source,
                        "fillbiome 0 " + Y + " 0 3 " + Y + " 3 " + desert.key().asString()))
                .waitUntil(() -> biomeAt(world, 0, Y, 0).equals(desert) && biomeAt(world, 3, Y, 3).equals(desert),
                        "/fillbiome should change the biome of the blocks")
                .build();
    }
}
