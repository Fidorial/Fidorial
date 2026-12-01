package fr.euphyllia.fidorial.server.world.structure.worldgen;

import fr.euphyllia.fidorial.server.registry.data.worldgen.StructurePlacementType;
import fr.euphyllia.fidorial.server.world.generation.random.LegacyRandom;
import fr.fidorial.registry.TypedKey;
import fr.fidorial.world.ChunkPos;
import fr.fidorial.world.biome.BiomeDefinition;
import net.kyori.adventure.key.Key;
import org.jspecify.annotations.Nullable;

import java.util.Set;

public sealed interface StructurePlacement {

    /**
     * Structures in a grid of cells of {@code spacing} chunks, one candidate chunk in each.
     *
     * @param frequency          the share of the candidates kept, picked as {@code frequencyReduction} says
     * @param frequencyReduction how the candidates kept are picked
     */
    record RandomSpread(
            int spacing,
            int separation,
            boolean triangular,
            int salt,
            float frequency,
            FrequencyReduction frequencyReduction,
            @Nullable Key exclusionSet,
            int exclusionChunks
    ) implements StructurePlacement {

        public int[] potentialChunk(final long seed, final int chunkX, final int chunkZ) {
            final int cellX = Math.floorDiv(chunkX, spacing);
            final int cellZ = Math.floorDiv(chunkZ, spacing);
            return cellCandidate(seed, cellX, cellZ);
        }

        public int[] cellCandidate(final long seed, final int cellX, final int cellZ) {
            final LegacyRandom random = new LegacyRandom(0L);
            random.setLargeFeatureWithSalt(seed, cellX, cellZ, salt);
            final int range = Math.max(1, spacing - separation);
            final int offsetX = triangular ? (random.nextInt(range) + random.nextInt(range)) / 2 : random.nextInt(range);
            final int offsetZ = triangular ? (random.nextInt(range) + random.nextInt(range)) / 2 : random.nextInt(range);
            return new int[]{cellX * spacing + offsetX, cellZ * spacing + offsetZ};
        }

        public boolean passesFrequency(final long seed, final int chunkX, final int chunkZ) {
            if (frequency >= 1.0F) {
                return true;
            }
            final LegacyRandom random = new LegacyRandom(0L);
            return switch (frequencyReduction) {
                case DEFAULT -> {
                    random.setLargeFeatureWithSalt(seed, salt, chunkX, chunkZ);
                    yield random.nextFloat() < frequency;
                }
                case LEGACY_TYPE_1 -> {
                    // one draw per region of 16 by 16 chunks, its first output skipped
                    final int regionX = chunkX >> 4;
                    final int regionZ = chunkZ >> 4;
                    random.setSeed((long) (regionX ^ (regionZ << 4)) ^ seed);
                    random.nextInt();
                    yield random.nextInt((int) (1.0F / frequency)) == 0;
                }
                case LEGACY_TYPE_2 -> {
                    random.setLargeFeatureWithSalt(seed, chunkX, chunkZ, FrequencyReduction.LEGACY_SALT);
                    yield random.nextFloat() < frequency;
                }
                case LEGACY_TYPE_3 -> {
                    random.setLargeFeatureSeed(seed, chunkX, chunkZ);
                    yield random.nextDouble() < frequency;
                }
            };
        }
    }

    /**
     * How a set whose {@code frequency} is below 1 keeps some of its candidate chunks, its
     * {@code frequency_reduction_method}. The legacy ones keep the chunks older versions of the game kept: those of
     * the pillager outposts, of the buried treasures and of the mineshafts.
     */
    enum FrequencyReduction {
        DEFAULT,
        LEGACY_TYPE_1,
        LEGACY_TYPE_2,
        LEGACY_TYPE_3;

        /**
         * The salt {@link #LEGACY_TYPE_2} seeds its draws with, whatever the salt of the set.
         */
        static final int LEGACY_SALT = 10387320;

        /**
         * {@return the method of a name, without its namespace; {@link #DEFAULT} for an unknown one}
         */
        public static FrequencyReduction byName(final String name) {
            for (final FrequencyReduction method : values()) {
                if (method.name().equalsIgnoreCase(name)) {
                    return method;
                }
            }
            return DEFAULT;
        }
    }

    /**
     * Structures on rings around the world origin, as many as {@code count}: the first ring holds {@code spread}
     * of them, each next ring more, the rings {@code distance} chunks apart times six. Each position moves to a
     * preferred biome nearby when there is one.
     *
     * @param distance        the spacing of the rings, in chunks
     * @param spread          how many structures the first ring holds
     * @param count           how many structures there are in all
     * @param preferredBiomes where the positions are pulled to
     * @param salt            mixed into the world seed
     */
    record ConcentricRings(
            int distance,
            int spread,
            int count,
            Set<TypedKey<BiomeDefinition>> preferredBiomes,
            int salt
    ) implements StructurePlacement {

        private static final int BIOME_SEARCH_RADIUS = 112;
        private static final int BIOME_SEARCH_STEP = 8;

        public ConcentricRings {
            preferredBiomes = Set.copyOf(preferredBiomes);
        }

        /**
         * {@return the start chunks of the structures, packed as by {@link ChunkPos#chunkKey}}
         *
         * @param biomes the biome of a block as the generator would make it
         */
        public long[] positions(final long seed, final BiomeLookup biomes) {
            if (count <= 0 || spread <= 0) {
                return new long[0];
            }
            final long[] positions = new long[count];
            final LegacyRandom random = new LegacyRandom(seed ^ salt);
            double angle = random.nextDouble() * Math.PI * 2.0;
            int onRing = 0;
            int ring = 0;
            int perRing = spread;
            for (int i = 0; i < count; i++) {
                final double radius = 4.0 * distance + distance * ring * 6.0 + (random.nextDouble() - 0.5) * distance * 2.5;
                int chunkX = (int) Math.round(Math.cos(angle) * radius);
                int chunkZ = (int) Math.round(Math.sin(angle) * radius);
                final LegacyRandom search = new LegacyRandom(random.nextLong());
                final int[] snapped = preferredBiomes.isEmpty() ? null
                        : findBiome(biomes, (chunkX << 4) + 8, (chunkZ << 4) + 8, search);
                if (snapped != null) {
                    chunkX = snapped[0] >> 4;
                    chunkZ = snapped[1] >> 4;
                }
                positions[i] = ChunkPos.chunkKey(chunkX, chunkZ);
                angle += Math.PI * 2.0 / perRing;
                onRing++;
                if (onRing == perRing) {
                    ring++;
                    onRing = 0;
                    perRing += 2 * perRing / (ring + 1);
                    perRing = Math.max(1, Math.min(perRing, count - i - 1));
                    angle += random.nextDouble() * Math.PI * 2.0;
                }
            }
            return positions;
        }

        /**
         * {@return a block of a preferred biome around {@code x, z}, picked at random among those found, or {@code null}}
         */
        private int @Nullable [] findBiome(final BiomeLookup biomes, final int x, final int z, final LegacyRandom random) {
            int[] found = null;
            int seen = 0;
            for (int dx = -BIOME_SEARCH_RADIUS; dx <= BIOME_SEARCH_RADIUS; dx += BIOME_SEARCH_STEP) {
                for (int dz = -BIOME_SEARCH_RADIUS; dz <= BIOME_SEARCH_RADIUS; dz += BIOME_SEARCH_STEP) {
                    if (dx * dx + dz * dz > BIOME_SEARCH_RADIUS * BIOME_SEARCH_RADIUS) {
                        continue;
                    }
                    if (preferredBiomes.contains(biomes.biome(x + dx, 0, z + dz))) {
                        seen++;
                        if (random.nextInt(seen) == 0) {
                            found = new int[]{x + dx, z + dz};
                        }
                    }
                }
            }
            return found;
        }
    }

    @FunctionalInterface
    interface BiomeLookup {
        TypedKey<BiomeDefinition> biome(int x, int y, int z);
    }

    record Unsupported(TypedKey<StructurePlacementType> type) implements StructurePlacement {
    }
}
