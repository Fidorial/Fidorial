package fr.euphyllia.fidorial.server.world.structure;

import fr.euphyllia.fidorial.server.world.generation.random.LegacyRandom;
import fr.euphyllia.fidorial.server.world.structure.jigsaw.JigsawAssembler;
import fr.euphyllia.fidorial.server.world.structure.jigsaw.StructureStart;
import fr.euphyllia.fidorial.server.world.structure.layout.LayoutContext;
import fr.euphyllia.fidorial.server.world.structure.layout.StructureLayout;
import fr.euphyllia.fidorial.server.world.structure.layout.TemplateStructure;
import fr.euphyllia.fidorial.server.world.structure.place.BlockTarget;
import fr.euphyllia.fidorial.server.world.structure.place.PiecePlacer;
import fr.euphyllia.fidorial.server.world.structure.place.StructurePiece;
import fr.euphyllia.fidorial.server.world.structure.worldgen.JigsawStructure;
import fr.euphyllia.fidorial.server.world.structure.worldgen.StructureDefinition;
import fr.euphyllia.fidorial.server.world.structure.worldgen.StructurePlacement;
import fr.euphyllia.fidorial.server.world.structure.worldgen.StructureSet;
import fr.euphyllia.fidorial.server.world.structure.worldgen.TerrainView;
import fr.fidorial.world.ChunkPos;
import net.kyori.adventure.key.Key;
import net.kyori.adventure.text.logger.slf4j.ComponentLogger;
import org.jspecify.annotations.Nullable;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

public final class StructureGenerator {

    public static final int REACH = 8;

    private static final ComponentLogger LOGGER = ComponentLogger.logger(StructureGenerator.class);

    private final StructureRegistry registry;
    private final TerrainView terrain;
    private final JigsawAssembler assembler;
    private final PiecePlacer placer;
    private final FutureCache<StartKey, StructureStart> starts = new FutureCache<>(4096);
    private final Map<Key, Rings> rings = new ConcurrentHashMap<>();

    private record StartKey(int set, int chunkX, int chunkZ) {
    }

    /**
     * The start chunks of a set placed on concentric rings, worked out once per world.
     */
    private record Rings(long[] chunks, Set<Long> lookup) {
    }

    /**
     * A structure that may start in a chunk: its position is known, its pieces are laid out already for the template
     * structures and on demand for the jigsaw ones.
     *
     * @param stub  where a jigsaw structure begins, {@code null} for the other types
     * @param start the laid out structure, {@code null} for a jigsaw structure
     */
    public record Candidate(StructureDefinition structure, int x, int y, int z,
                            JigsawAssembler.@Nullable Stub stub, @Nullable StructureStart start) {
    }

    public StructureGenerator(final StructureRegistry registry, final TerrainView terrain) {
        this.registry = registry;
        this.terrain = terrain;
        this.assembler = new JigsawAssembler(registry, terrain);
        this.placer = new PiecePlacer(registry, terrain);
    }

    public StructureRegistry registry() {
        return registry;
    }

    public TerrainView terrain() {
        return terrain;
    }

    public JigsawAssembler assembler() {
        return assembler;
    }

    public PiecePlacer placer() {
        return placer;
    }

    /**
     * Forgets the structure starts no chunk asked for since a time; a start is assembled again, the same, if a
     * chunk it reaches is generated later.
     *
     * @param unusedSince a {@link System#nanoTime()} value
     */
    public void expire(final long unusedSince) {
        starts.expire(unusedSince);
    }

    public boolean hasWork() {
        return !registry.structureSets().isEmpty();
    }

    public int placeInChunk(final BlockTarget target, final int chunkX, final int chunkZ) {
        final int minX = chunkX << 4;
        final int minZ = chunkZ << 4;
        int placed = 0;
        final List<StructureSet> sets = registry.structureSets();
        for (int setIndex = 0; setIndex < sets.size(); setIndex++) {
            final StructureSet set = sets.get(setIndex);
            for (final long candidate : startChunksNear(set, chunkX, chunkZ, REACH)) {
                final StructureStart start = startAt(setIndex, set, keyX(candidate), keyZ(candidate));
                final StructureDefinition structure = start.structure();
                if (structure == null || start.isEmpty() || start.bounds() == null
                        || !start.bounds().intersectsXZ(minX, minZ, minX + 15, minZ + 15)) {
                    continue;
                }
                for (final StructurePiece piece : start.pieces()) {
                    if (piece.box().intersectsXZ(minX, minZ, minX + 15, minZ + 15)) {
                        try {
                            placer.place(piece, structure, target);
                            placed++;
                        } catch (final RuntimeException failure) {
                            registry.problems().warn("A piece of " + structure.id().asString()
                                    + " could not be placed: " + failure);
                        }
                    }
                }
            }
        }
        return placed;
    }

    /**
     * {@return the chunks within {@code reach} of a chunk where a structure of the set may start}
     */
    private List<Long> startChunksNear(final StructureSet set, final int chunkX, final int chunkZ, final int reach) {
        final List<Long> found = new ArrayList<>();
        switch (set.placement()) {
            case final StructurePlacement.RandomSpread spread -> {
                final int cellMinX = Math.floorDiv(chunkX - reach, spread.spacing());
                final int cellMaxX = Math.floorDiv(chunkX + reach, spread.spacing());
                final int cellMinZ = Math.floorDiv(chunkZ - reach, spread.spacing());
                final int cellMaxZ = Math.floorDiv(chunkZ + reach, spread.spacing());
                for (int cellX = cellMinX; cellX <= cellMaxX; cellX++) {
                    for (int cellZ = cellMinZ; cellZ <= cellMaxZ; cellZ++) {
                        final int[] candidate = spread.cellCandidate(terrain.seed(), cellX, cellZ);
                        if (Math.abs(candidate[0] - chunkX) > reach || Math.abs(candidate[1] - chunkZ) > reach) {
                            continue;
                        }
                        if (isStartChunk(spread, candidate[0], candidate[1], 0)) {
                            found.add(ChunkPos.chunkKey(candidate[0], candidate[1]));
                        }
                    }
                }
            }
            case final StructurePlacement.ConcentricRings ringPlacement -> {
                for (final long candidate : rings(set.id(), ringPlacement).chunks()) {
                    if (Math.abs(keyX(candidate) - chunkX) <= reach
                            && Math.abs(keyZ(candidate) - chunkZ) <= reach) {
                        found.add(candidate);
                    }
                }
            }
            case StructurePlacement.Unsupported _ -> {
                // never generated
            }
        }
        return found;
    }

    private Rings rings(final Key set, final StructurePlacement.ConcentricRings placement) {
        return rings.computeIfAbsent(set, _ -> {
            final long begin = System.nanoTime();
            final long[] chunks = placement.positions(terrain.seed(), terrain::sourceBiome);
            final Set<Long> lookup = new HashSet<>(chunks.length * 2);
            for (final long chunk : chunks) {
                lookup.add(chunk);
            }
            LOGGER.info("[datapacks] {} ring position(s) of {} worked out in {} ms", chunks.length, set.asString(),
                    (System.nanoTime() - begin) / 1_000_000L);
            return new Rings(chunks, lookup);
        });
    }

    /**
     * {@return whether a structure of the set may start in a chunk, the structure aside}
     */
    public boolean isStartChunk(final StructureSet set, final int chunkX, final int chunkZ) {
        return switch (set.placement()) {
            case final StructurePlacement.RandomSpread spread -> isStartChunk(spread, chunkX, chunkZ, 0);
            case final StructurePlacement.ConcentricRings ringPlacement ->
                    rings(set.id(), ringPlacement).lookup().contains(ChunkPos.chunkKey(chunkX, chunkZ));
            case StructurePlacement.Unsupported _ -> false;
        };
    }

    public boolean isStartChunk(final StructurePlacement.RandomSpread spread, final int chunkX, final int chunkZ, final int depth) {
        final int[] candidate = spread.potentialChunk(terrain.seed(), chunkX, chunkZ);
        if (candidate[0] != chunkX || candidate[1] != chunkZ) {
            return false;
        }
        if (!spread.passesFrequency(terrain.seed(), chunkX, chunkZ)) {
            return false;
        }
        if (spread.exclusionSet() != null && depth < 2) {
            final StructureSet other = registry.structureSet(spread.exclusionSet());
            if (other != null) {
                final int range = spread.exclusionChunks();
                switch (other.placement()) {
                    case final StructurePlacement.RandomSpread otherSpread -> {
                        for (int x = chunkX - range; x <= chunkX + range; x++) {
                            for (int z = chunkZ - range; z <= chunkZ + range; z++) {
                                if (isStartChunk(otherSpread, x, z, depth + 1)) {
                                    return false;
                                }
                            }
                        }
                    }
                    case final StructurePlacement.ConcentricRings otherRings -> {
                        for (final long ring : rings(other.id(), otherRings).chunks()) {
                            if (Math.abs(keyX(ring) - chunkX) <= range
                                    && Math.abs(keyZ(ring) - chunkZ) <= range) {
                                return false;
                            }
                        }
                    }
                    case StructurePlacement.Unsupported _ -> {
                        // nothing to keep away from
                    }
                }
            }
        }
        return true;
    }

    public StructureStart startAt(final int setIndex, final StructureSet set, final int chunkX, final int chunkZ) {
        return starts.get(new StartKey(setIndex, chunkX, chunkZ), key -> {
            final Candidate candidate = select(set, chunkX, chunkZ);
            return candidate == null ? StructureStart.EMPTY : build(candidate, chunkX, chunkZ);
        });
    }

    /**
     * {@return the pieces of a candidate, assembling them for a jigsaw structure}
     */
    public StructureStart build(final Candidate candidate, final int chunkX, final int chunkZ) {
        if (candidate.start() != null) {
            return candidate.start();
        }
        final JigsawAssembler.Stub stub = candidate.stub();
        if (stub == null) {
            return StructureStart.EMPTY;
        }
        final long begin = System.nanoTime();
        final StructureStart start = assembler.assemble(stub);
        final long millis = (System.nanoTime() - begin) / 1_000_000L;
        if (millis > 500) {
            LOGGER.info("[datapacks] {} at chunk {}, {} assembled in {} ms ({} pieces)",
                    stub.structure().id().asString(), chunkX, chunkZ, millis, start.pieces().size());
        }
        return start;
    }

    /**
     * {@return a structure of the set that may start in a chunk}: one of them drawn by weight, the next one tried
     * when it does not fit there
     */
    public @Nullable Candidate select(final StructureSet set, final int chunkX, final int chunkZ) {
        final List<StructureSet.Entry> entries = set.structures();
        if (entries.size() == 1) {
            final StructureDefinition structure = registry.structure(entries.getFirst().structure());
            return structure == null ? null : candidate(structure, chunkX, chunkZ, true);
        }
        final List<StructureSet.Entry> remaining = new ArrayList<>(entries);
        final LegacyRandom random = new LegacyRandom(0L);
        random.setLargeFeatureSeed(terrain.seed(), chunkX, chunkZ);
        int total = 0;
        for (final StructureSet.Entry entry : remaining) {
            total += entry.weight();
        }
        while (!remaining.isEmpty() && total > 0) {
            int roll = random.nextInt(total);
            int index = 0;
            for (final StructureSet.Entry entry : remaining) {
                roll -= entry.weight();
                if (roll < 0) {
                    break;
                }
                index++;
            }
            index = Math.min(index, remaining.size() - 1);
            final StructureSet.Entry chosen = remaining.get(index);
            final StructureDefinition structure = registry.structure(chosen.structure());
            if (structure != null) {
                final Candidate candidate = candidate(structure, chunkX, chunkZ, true);
                if (candidate != null) {
                    return candidate;
                }
            }
            remaining.remove(index);
            total -= chosen.weight();
        }
        return null;
    }

    /**
     * {@return the structure starting in a chunk, or {@code null} if it does not fit there}
     *
     * @param checkBiome whether the biomes of the structure are enforced
     */
    public @Nullable Candidate candidate(final StructureDefinition structure, final int chunkX, final int chunkZ,
                                         final boolean checkBiome) {
        switch (structure) {
            case final JigsawStructure jigsaw -> {
                final JigsawAssembler.Stub stub = assembler.stub(jigsaw, chunkX, chunkZ, checkBiome);
                return stub == null ? null
                        : new Candidate(jigsaw, stub.centerX(), stub.centerY(), stub.centerZ(), stub, null);
            }
            case final TemplateStructure template -> {
                final LegacyRandom random = new LegacyRandom(0L);
                random.setLargeFeatureSeed(terrain.seed(), chunkX, chunkZ);
                final StructureLayout.Plan plan;
                try {
                    plan = template.layout().plan(new LayoutContext(registry, terrain, template, random, checkBiome),
                            chunkX, chunkZ);
                } catch (final RuntimeException failure) {
                    registry.problems().warn("Structure " + template.id().asString() + " could not be laid out: " + failure);
                    return null;
                }
                if (plan == null || plan.pieces().isEmpty()) {
                    return null;
                }
                return new Candidate(template, plan.x(), plan.y(), plan.z(), null, StructureStart.of(template, plan.pieces()));
            }
            default -> {
                return null;
            }
        }
    }

    /**
     * {@return the structure built at a chunk whatever its biome, {@link StructureStart#EMPTY} if it does not fit}
     */
    public StructureStart generate(final StructureDefinition structure, final int chunkX, final int chunkZ) {
        final Candidate candidate = candidate(structure, chunkX, chunkZ, false);
        return candidate == null ? StructureStart.EMPTY : build(candidate, chunkX, chunkZ);
    }

    public record Located(Key structure, int x, int y, int z, int chunkX, int chunkZ) {
    }

    public @Nullable Located locate(final Key structureId, final int originX, final int originZ, final int radiusCells) {
        Located best = null;
        long bestDistance = Long.MAX_VALUE;
        final int originChunkX = originX >> 4;
        final int originChunkZ = originZ >> 4;
        for (final StructureSet set : registry.structureSets()) {
            boolean listed = false;
            for (final StructureSet.Entry entry : set.structures()) {
                listed |= entry.structure().equals(structureId);
            }
            if (!listed) {
                continue;
            }
            final List<long[]> found = new ArrayList<>();
            switch (set.placement()) {
                case final StructurePlacement.RandomSpread spread -> {
                    final int centerCellX = Math.floorDiv(originChunkX, spread.spacing());
                    final int centerCellZ = Math.floorDiv(originChunkZ, spread.spacing());
                    // the first start found in a ring, x before z, wins even over a closer one later in the ring
                    rings:
                    for (int ring = 0; ring <= radiusCells; ring++) {
                        for (int dx = -ring; dx <= ring; dx++) {
                            for (int dz = -ring; dz <= ring; dz++) {
                                if (Math.max(Math.abs(dx), Math.abs(dz)) != ring) {
                                    continue;
                                }
                                final int[] chunk = spread.cellCandidate(terrain.seed(), centerCellX + dx, centerCellZ + dz);
                                if (isStartChunk(spread, chunk[0], chunk[1], 0)) {
                                    final long[] position = locateIn(set, structureId, chunk[0], chunk[1]);
                                    if (position != null) {
                                        found.add(position);
                                        break rings;
                                    }
                                }
                            }
                        }
                    }
                }
                case final StructurePlacement.ConcentricRings ringPlacement -> {
                    final long[] chunks = rings(set.id(), ringPlacement).chunks().clone();
                    final List<Long> byDistance = new ArrayList<>(chunks.length);
                    for (final long chunk : chunks) {
                        byDistance.add(chunk);
                    }
                    byDistance.sort((a, b) -> Long.compare(chunkDistance(a, originChunkX, originChunkZ),
                            chunkDistance(b, originChunkX, originChunkZ)));
                    for (final long chunk : byDistance) {
                        final long[] position = locateIn(set, structureId, keyX(chunk), keyZ(chunk));
                        if (position != null) {
                            found.add(position);
                            break;
                        }
                    }
                }
                case StructurePlacement.Unsupported _ -> {
                    // never generated
                }
            }
            for (final long[] position : found) {
                final long distX = position[0] - originX;
                final long distZ = position[2] - originZ;
                final long distance = distX * distX + distZ * distZ;
                if (distance < bestDistance) {
                    bestDistance = distance;
                    best = new Located(structureId, (int) position[0], (int) position[1], (int) position[2],
                            (int) position[3], (int) position[4]);
                }
            }
        }
        return best;
    }

    private static int keyX(final long chunk) {
        return (int) (chunk >> 32);
    }

    private static int keyZ(final long chunk) {
        return (int) chunk;
    }

    private static long chunkDistance(final long chunk, final int originChunkX, final int originChunkZ) {
        final long dx = (long) keyX(chunk) - originChunkX;
        final long dz = (long) keyZ(chunk) - originChunkZ;
        return dx * dx + dz * dz;
    }

    /**
     * {@return {x, y, z, chunkX, chunkZ} of the structure if the set starts it in a chunk, {@code null} otherwise}
     */
    private long @Nullable [] locateIn(final StructureSet set, final Key structureId, final int chunkX, final int chunkZ) {
        final Candidate candidate = select(set, chunkX, chunkZ);
        if (candidate == null || !candidate.structure().id().equals(structureId)) {
            return null;
        }
        return new long[]{candidate.x(), candidate.y(), candidate.z(), chunkX, chunkZ};
    }

    public List<StructureStart> startsOriginatingIn(final int chunkX, final int chunkZ) {
        final List<StructureStart> found = new ArrayList<>();
        final List<StructureSet> sets = registry.structureSets();
        for (int setIndex = 0; setIndex < sets.size(); setIndex++) {
            final StructureSet set = sets.get(setIndex);
            if (!isStartChunk(set, chunkX, chunkZ)) {
                continue;
            }
            final StructureStart start = startAt(setIndex, set, chunkX, chunkZ);
            if (!start.isEmpty() && start.bounds() != null) {
                found.add(start);
            }
        }
        return found;
    }
}
