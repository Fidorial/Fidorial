package fr.euphyllia.fidorial.server.tests;

import fr.euphyllia.fidorial.server.entity.player.ServerPlayer;
import fr.euphyllia.fidorial.server.network.protocol.packet.clientbound.play.ClientboundLevelChunkWithLightPacket;
import fr.fidorial.entity.GameMode;
import fr.fidorial.entity.ItemEntity;
import fr.fidorial.item.ItemStack;
import fr.fidorial.math.BlockPosition;
import fr.fidorial.math.Location;
import fr.fidorial.math.Position;
import fr.fidorial.registry.TypedKey;
import fr.fidorial.registry.keys.BiomeKeys;
import fr.fidorial.registry.keys.BlockTypeKeys;
import fr.fidorial.registry.keys.ItemKeys;
import fr.fidorial.testing.ScenarioTestHelper;
import fr.fidorial.testing.annotation.ScenarioTest;
import fr.fidorial.world.ChunkPos;
import fr.fidorial.world.World;
import fr.fidorial.world.biome.BiomeDefinition;
import fr.fidorial.world.block.BlockData;

import java.util.concurrent.CompletableFuture;
import java.util.concurrent.atomic.AtomicReference;

import static fr.euphyllia.fidorial.server.tests.BlockTestSupport.Y;
import static fr.euphyllia.fidorial.server.tests.BlockTestSupport.at;
import static fr.euphyllia.fidorial.server.tests.BlockTestSupport.defaults;
import static fr.euphyllia.fidorial.server.tests.BlockTestSupport.load;
import static fr.euphyllia.fidorial.server.tests.BlockTestSupport.set;

/**
 * A chunk generated again: back to what its generator gives it, its entities but players gone, and
 * sent again to the players who see it.
 */
@SuppressWarnings("unused")
public final class ChunkRegenerationTests {

    private static final ChunkPos CHUNK = new ChunkPos(0, 0);
    private static final BlockPosition BUILT = Position.block(2, Y, 2);
    private static final BlockPosition DUG = Position.block(2, Y - 1, 2);
    private static final BlockPosition CHEST = Position.block(5, Y, 5);
    /**
     * Just outside the chunk: it is not to change.
     */
    private static final BlockPosition NEXT_DOOR = Position.block(16, Y, 2);

    private ChunkRegenerationTests() {
    }

    @ScenarioTest(timeoutTicks = 200)
    public static void aChunkGoesBackToWhatItsGeneratorMade(final ScenarioTestHelper helper) {
        final World world = helper.world();
        load(world, BUILT);
        load(world, NEXT_DOOR);
        final BlockData builtBefore = at(world, BUILT);
        final BlockData dugBefore = at(world, DUG);
        final BlockData chestBefore = at(world, CHEST);
        final TypedKey<BiomeDefinition> biomeBefore = world.biomeAt(BUILT).orElseThrow();
        final TypedKey<BiomeDefinition> desert = biomeBefore.equals(BiomeKeys.DESERT) ? BiomeKeys.SNOWY_PLAINS : BiomeKeys.DESERT;
        final ServerPlayer player = (ServerPlayer) helper.summonPlayer("regeneration_witness",
                Location.of(world, 8.5, Y, 8.5, 0f, 0f), GameMode.CREATIVE);
        final AtomicReference<ItemEntity> dropped = new AtomicReference<>();
        final AtomicReference<CompletableFuture<?>> step = new AtomicReference<>();
        helper.sequence()
                .execute(() -> {
                    set(world, BUILT, defaults(BlockTypeKeys.STONE));
                    set(world, DUG, defaults(BlockTypeKeys.AIR));
                    set(world, CHEST, defaults(BlockTypeKeys.CHEST));
                    set(world, NEXT_DOOR, defaults(BlockTypeKeys.GOLD_BLOCK));
                    world.chestAt(CHEST).orElseThrow().set(0, ItemStack.of(ItemKeys.DIAMOND, 3));
                    dropped.set(world.dropItem(Location.of(world, 6.5, Y + 1, 6.5, 0f, 0f), ItemStack.of(ItemKeys.STICK, 1)));
                    step.set(world.setBiome(BUILT, desert));
                })
                .waitUntil(() -> step.get().isDone(), "Expected the biome to be set")
                .execute(() -> step.set(world.regenerateChunk(CHUNK)))
                .waitUntil(() -> step.get().isDone(), "Expected the chunk to be generated again")
                .execute(() -> {
                    step.get().join();
                    helper.assertTrue(at(world, BUILT).equals(builtBefore), "A block built should be gone, not " + at(world, BUILT).asString());
                    helper.assertTrue(at(world, DUG).equals(dugBefore), "A block dug should be back, not " + at(world, DUG).asString());
                    helper.assertTrue(at(world, CHEST).equals(chestBefore) && world.chestAt(CHEST).isEmpty(),
                            "The chest should be gone, with its block entity, not " + at(world, CHEST).asString());
                    helper.assertTrue(world.biomeAt(BUILT).orElseThrow().equals(biomeBefore), "The biome should be back");
                    helper.assertTrue(dropped.get().isRemoved(), "An item lying in the chunk should be removed");
                    helper.assertFalse(player.isRemoved(), "A player in the chunk should stay");
                    helper.assertBlockAt(NEXT_DOOR, BlockTypeKeys.GOLD_BLOCK);
                })
                // nothing spilled out of the chest
                .waitUntil(() -> world.entities().stream().noneMatch(entity -> entity instanceof final ItemEntity item
                                && item.item().id().equals(ItemKeys.DIAMOND)),
                        "The contents of a chest should not spill")
                .build();
    }

    @ScenarioTest(timeoutTicks = 100)
    public static void playersSeeingAChunkAreSentItAgain(final ScenarioTestHelper helper) {
        final World world = helper.world();
        final ServerPlayer player = (ServerPlayer) helper.summonPlayer("regeneration_watcher",
                Location.of(world, 8.5, Y, 8.5, 0f, 0f), GameMode.CREATIVE);
        helper.sequence()
                .execute(() -> {
                    player.connection().mockRecord();
                    world.regenerateChunk(CHUNK);
                })
                .waitUntil(() -> player.connection().mockRecorded().stream()
                                .anyMatch(packet -> packet instanceof final ClientboundLevelChunkWithLightPacket chunk
                                        && chunk.chunkX() == CHUNK.x() && chunk.chunkZ() == CHUNK.z()),
                        "A player who sees a chunk should be sent it again")
                .build();
    }
}
