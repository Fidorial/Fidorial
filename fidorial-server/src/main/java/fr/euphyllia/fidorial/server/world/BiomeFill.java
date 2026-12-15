package fr.euphyllia.fidorial.server.world;

import com.google.common.base.Preconditions;
import fr.euphyllia.fidorial.server.FidorialServer;
import fr.euphyllia.fidorial.server.network.protocol.packet.clientbound.play.ClientboundChunksBiomesPacket;
import fr.euphyllia.fidorial.server.world.chunk.ChunkColumn;
import fr.euphyllia.fidorial.server.world.chunk.ChunkSection;
import fr.euphyllia.fidorial.server.world.chunk.PalettedContainer;
import fr.fidorial.math.Position;
import fr.fidorial.registry.RegistryKey;
import fr.fidorial.registry.TypedKey;
import fr.fidorial.world.ChunkPos;
import fr.fidorial.world.biome.BiomeDefinition;
import org.jspecify.annotations.Nullable;

import java.io.IOException;
import java.io.UncheckedIOException;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CompletableFuture;

/**
 * Changes the biomes of a box of a world, for {@code /fillbiome} and for plugins.
 *
 * <p>Every block has its own biome: every block of the box changes, the box being cut to the height
 * of the world. Each chunk is read off the region threads first, then changed on the thread of the
 * region owning it, which sends its new biomes to the players who see it. A section the box covers
 * whole is given a single biome at once rather than block by block.</p>
 */
public final class BiomeFill {

    private BiomeFill() {
        throw new UnsupportedOperationException("BiomeFill cannot be instantiated.");
    }

    /**
     * Sets the biome of every block of the box between two corners.
     *
     * @param world  the world
     * @param from   a corner of the box, in any order with {@code to}
     * @param to     the opposite corner
     * @param biome  the biome to give the blocks
     * @param filter only the blocks of this biome change, {@code null} for every block
     * @return a future completing with the number of blocks that changed, or exceptionally when a
     * chunk could not be read
     * @throws IllegalArgumentException if a biome is not registered
     */
    public static CompletableFuture<Integer> fill(final ServerWorld world, final Position from, final Position to,
                                                  final TypedKey<BiomeDefinition> biome,
                                                  final @Nullable TypedKey<BiomeDefinition> filter) {
        Preconditions.checkArgument(isRegistered(biome), "The biome %s is not registered", biome);
        Preconditions.checkArgument(filter == null || isRegistered(filter), "The biome %s is not registered", filter);

        final int minX = Math.min(from.blockX(), to.blockX());
        final int maxX = Math.max(from.blockX(), to.blockX());
        final int minZ = Math.min(from.blockZ(), to.blockZ());
        final int maxZ = Math.max(from.blockZ(), to.blockZ());
        final int floor = world.minY();
        final int ceiling = floor + world.height() - 1;
        final int minY = Math.max(floor, Math.min(from.blockY(), to.blockY()));
        final int maxY = Math.min(ceiling, Math.max(from.blockY(), to.blockY()));
        if (minY > maxY) {
            return CompletableFuture.completedFuture(0);
        }
        final Box box = new Box(minX, minY, minZ, maxX, maxY, maxZ);

        final List<CompletableFuture<Integer>> chunks = new ArrayList<>();
        for (int chunkX = minX >> 4; chunkX <= maxX >> 4; chunkX++) {
            for (int chunkZ = minZ >> 4; chunkZ <= maxZ >> 4; chunkZ++) {
                final ChunkPos chunk = new ChunkPos(chunkX, chunkZ);
                chunks.add(world.chunkAsync(chunk).thenCompose(_ -> onRegion(world, chunk, box, biome, filter)));
            }
        }
        return CompletableFuture.allOf(chunks.toArray(CompletableFuture[]::new))
                .thenApply(_ -> chunks.stream().mapToInt(CompletableFuture::join).sum());
    }

    /**
     * {@return {@code true} if {@code biome} is a biome of the server}
     */
    public static boolean isRegistered(final TypedKey<BiomeDefinition> biome) {
        return FidorialServer.getInstance().registries().registry(RegistryKey.BIOME).contains(biome);
    }

    private static CompletableFuture<Integer> onRegion(final ServerWorld world, final ChunkPos chunk, final Box box,
                                                       final TypedKey<BiomeDefinition> biome,
                                                       final @Nullable TypedKey<BiomeDefinition> filter) {
        final CompletableFuture<Integer> changed = new CompletableFuture<>();
        final boolean scheduled = world.scheduler().execute(world.key(), chunk, () -> {
            try {
                changed.complete(fillChunk(world, chunk, box, biome, filter));
            } catch (final IOException e) {
                changed.completeExceptionally(new UncheckedIOException("Unable to read the chunk " + chunk + " of " + world.key(), e));
            } catch (final RuntimeException e) {
                changed.completeExceptionally(e);
            }
        });
        if (!scheduled) {
            changed.completeExceptionally(new IllegalStateException(
                    "The biomes of the chunk " + chunk + " of " + world.key() + " could not be changed on its region"));
        }
        return changed;
    }

    /**
     * Changes the blocks of the box in one chunk, on the thread owning it, and sends the chunk its new
     * biomes when one changed.
     */
    private static int fillChunk(final ServerWorld world, final ChunkPos chunk, final Box box,
                                 final TypedKey<BiomeDefinition> biome,
                                 final @Nullable TypedKey<BiomeDefinition> filter) throws IOException {
        final ChunkColumn column = world.getChunk(chunk.x(), chunk.z());
        final int originX = chunk.x() << 4;
        final int originZ = chunk.z() << 4;
        final int fromX = Math.max(box.minX(), originX) - originX;
        final int toX = Math.min(box.maxX(), originX + 15) - originX;
        final int fromZ = Math.max(box.minZ(), originZ) - originZ;
        final int toZ = Math.min(box.maxZ(), originZ + 15) - originZ;
        final boolean wholeColumns = fromX == 0 && toX == 15 && fromZ == 0 && toZ == 15;
        int changed = 0;
        for (int sectionY = box.minY() >> 4; sectionY <= box.maxY() >> 4; sectionY++) {
            final int index = sectionY - column.minSectionY();
            if (index < 0 || index >= column.sectionCount()) {
                continue;
            }
            final ChunkSection section = column.sections()[index];
            if (section == null) {
                continue;
            }
            final int fromY = Math.max(box.minY(), sectionY << 4) - (sectionY << 4);
            final int toY = Math.min(box.maxY(), (sectionY << 4) + 15) - (sectionY << 4);
            if (filter == null && wholeColumns && fromY == 0 && toY == 15) {
                changed += fillSection(column, section, biome);
                continue;
            }
            for (int y = fromY; y <= toY; y++) {
                for (int z = fromZ; z <= toZ; z++) {
                    for (int x = fromX; x <= toX; x++) {
                        final TypedKey<BiomeDefinition> current = section.getBiome(x, y, z);
                        if ((filter == null || filter.equals(current)) && !biome.equals(current)) {
                            section.setBiome(x, y, z, biome);
                            changed++;
                        }
                    }
                }
            }
        }
        if (changed > 0) {
            world.markDirty(chunk.x(), chunk.z());
            world.sendToChunkViewers(chunk.x(), chunk.z(), new ClientboundChunksBiomesPacket(
                    FidorialServer.getInstance().worlds().chunkSerializer(), List.of(column)));
        }
        return changed;
    }

    /**
     * Gives a whole section a single biome, its blocks staying as they are.
     *
     * @return the number of blocks whose biome changed
     */
    private static int fillSection(final ChunkColumn column, final ChunkSection section, final TypedKey<BiomeDefinition> biome) {
        final int changed = ChunkSection.BIOME_COUNT - section.biomes().count(biome::equals);
        if (changed > 0) {
            column.putSection(new ChunkSection(section.sectionY(), section.blocks(),
                    new PalettedContainer<>(ChunkSection.BIOME_COUNT, 1, biome)));
        }
        return changed;
    }

    private record Box(int minX, int minY, int minZ, int maxX, int maxY, int maxZ) {
    }
}
