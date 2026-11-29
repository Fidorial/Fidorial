package fr.euphyllia.fidorial.server.world.structure.layout;

import fr.euphyllia.fidorial.server.world.chunk.BlockState;
import fr.euphyllia.fidorial.server.world.generation.random.LegacyRandom;
import fr.euphyllia.fidorial.server.world.generation.random.Seeds;
import fr.euphyllia.fidorial.server.world.structure.Keys;
import fr.euphyllia.fidorial.server.world.structure.math.Box;
import fr.euphyllia.fidorial.server.world.structure.math.Direction;
import fr.euphyllia.fidorial.server.world.structure.place.BlockTarget;
import fr.euphyllia.fidorial.server.world.structure.worldgen.TerrainView;
import net.kyori.adventure.nbt.CompoundBinaryTag;
import org.jspecify.annotations.Nullable;

import java.util.function.Predicate;

/**
 * One piece of a structure grown in code, drawn into one chunk in the {@linkplain PieceFrame frame} of the piece.
 *
 * <p>What falls outside the chunk is dropped, and reads as air: each chunk the piece reaches draws its own part of
 * it. The chunks agree where they meet because what is left to chance is drawn for the position it is about, see
 * {@link #random}.</p>
 */
final class PieceCanvas {

    private final PieceFrame frame;
    private final Box box;
    private final BlockTarget target;
    private final TerrainView terrain;
    private final Predicate<BlockState> kept;
    private final BlockState air;

    /**
     * @param kept the blocks the piece does not replace, such as those of the pieces drawn before it
     */
    PieceCanvas(final PieceFrame frame, final BlockTarget target, final TerrainView terrain,
                final Predicate<BlockState> kept) {
        this.frame = frame;
        this.box = frame.box();
        this.target = target;
        this.terrain = terrain;
        this.kept = kept;
        this.air = BlockState.defaultOf(Keys.AIR);
    }

    TerrainView terrain() {
        return terrain;
    }

    int worldX(final int x, final int z) {
        return frame.worldX(x, z);
    }

    int worldY(final int y) {
        return frame.worldY(y);
    }

    int worldZ(final int x, final int z) {
        return frame.worldZ(x, z);
    }

    /**
     * {@return a way named in the frame of the piece, as it is in the world}
     */
    Direction side(final Direction side) {
        return frame.side(side);
    }

    boolean alongX() {
        return frame.alongX();
    }

    /**
     * {@return whether a block of the piece is in the chunk}
     */
    boolean inChunk(final int x, final int y, final int z) {
        return target.contains(worldX(x, z), worldY(y), worldZ(x, z));
    }

    /**
     * {@return the blocks of the box of the piece, grown by {@code margin} on every side, that are in the chunk, in
     * the world; {@code null} if there are none}
     */
    @Nullable Box chunkPart(final int margin) {
        final int minX = Math.max(box.minX() - margin, target.minX());
        final int minY = Math.max(box.minY() - margin, target.minY());
        final int minZ = Math.max(box.minZ() - margin, target.minZ());
        final int maxX = Math.min(box.maxX() + margin, target.maxX());
        final int maxY = Math.min(box.maxY() + margin, target.maxY());
        final int maxZ = Math.min(box.maxZ() + margin, target.maxZ());
        return minX > maxX || minY > maxY || minZ > maxZ ? null : new Box(minX, minY, minZ, maxX, maxY, maxZ);
    }

    /**
     * {@return a block of the world, {@code null} outside the chunk}
     */
    @Nullable BlockState world(final int x, final int y, final int z) {
        return target.contains(x, y, z) ? target.get(x, y, z) : null;
    }

    /**
     * {@return a block of the world, air outside the chunk}
     */
    BlockState worldOrAir(final int x, final int y, final int z) {
        return target.contains(x, y, z) ? target.get(x, y, z) : air;
    }

    /**
     * Sets a block of the world whatever was there, unless it falls outside the chunk.
     */
    void overwriteWorld(final int x, final int y, final int z, final BlockState state) {
        if (target.contains(x, y, z)) {
            target.set(x, y, z, state, null);
        }
    }

    /**
     * {@return a block of the piece, air outside the chunk}
     */
    BlockState get(final int x, final int y, final int z) {
        final int wx = worldX(x, z);
        final int wy = worldY(y);
        final int wz = worldZ(x, z);
        return target.contains(wx, wy, wz) ? target.get(wx, wy, wz) : air;
    }

    /**
     * Sets a block of the piece, unless it falls outside the chunk or on a block the piece does not replace.
     */
    void set(final int x, final int y, final int z, final @Nullable BlockState state) {
        set(x, y, z, state, null);
    }

    void set(final int x, final int y, final int z, final @Nullable BlockState state,
             final @Nullable CompoundBinaryTag nbt) {
        if (state != null && inChunk(x, y, z) && !kept.test(get(x, y, z))) {
            overwrite(x, y, z, state, nbt);
        }
    }

    /**
     * Sets a block of the piece whatever was there, unless it falls outside the chunk.
     */
    void overwrite(final int x, final int y, final int z, final @Nullable BlockState state,
                   final @Nullable CompoundBinaryTag nbt) {
        final int wx = worldX(x, z);
        final int wy = worldY(y);
        final int wz = worldZ(x, z);
        if (state != null && target.contains(wx, wy, wz)) {
            target.set(wx, wy, wz, state, nbt);
        }
    }

    /**
     * Fills a box of the piece, corners included.
     */
    void fill(final int x1, final int y1, final int z1, final int x2, final int y2, final int z2,
              final @Nullable BlockState state) {
        for (int y = y1; y <= y2; y++) {
            for (int x = x1; x <= x2; x++) {
                for (int z = z1; z <= z2; z++) {
                    set(x, y, z, state);
                }
            }
        }
    }

    /**
     * Fills each block of a box of the piece with a chance.
     *
     * @param salt         tells this filling apart from the other draws made at the same blocks
     * @param interiorOnly whether the blocks left out of the {@linkplain #interior interior} stay as they are
     */
    void fillSome(final float chance, final int x1, final int y1, final int z1, final int x2, final int y2,
                  final int z2, final @Nullable BlockState state, final boolean interiorOnly, final long salt) {
        for (int y = y1; y <= y2; y++) {
            for (int x = x1; x <= x2; x++) {
                for (int z = z1; z <= z2; z++) {
                    if (inChunk(x, y, z) && random(x, y, z, salt).nextFloat() <= chance
                            && (!interiorOnly || interior(x, y, z))) {
                        set(x, y, z, state);
                    }
                }
            }
        }
    }

    /**
     * Fills the upper half of the ellipsoid that fits a box of the piece, the bottom of the box being its middle.
     */
    void fillUpperHalfSphere(final int x1, final int y1, final int z1, final int x2, final int y2, final int z2,
                             final @Nullable BlockState state) {
        final float width = x2 - x1 + 1;
        final float height = y2 - y1 + 1;
        final float depth = z2 - z1 + 1;
        final float middleX = x1 + width / 2.0F;
        final float middleZ = z1 + depth / 2.0F;
        for (int y = y1; y <= y2; y++) {
            final float dy = (float) (y - y1) / height;
            for (int x = x1; x <= x2; x++) {
                final float dx = (x - middleX) / (width * 0.5F);
                for (int z = z1; z <= z2; z++) {
                    final float dz = (z - middleZ) / (depth * 0.5F);
                    if (dx * dx + dy * dy + dz * dz <= 1.05F) {
                        set(x, y, z, state);
                    }
                }
            }
        }
    }

    /**
     * {@return whether a block of the piece is underground}: the block above it is in the chunk and below the floor
     * of the oceans, the highest block that is neither air nor a fluid
     */
    boolean interior(final int x, final int y, final int z) {
        if (!inChunk(x, y + 1, z)) {
            return false;
        }
        return worldY(y + 1) < terrain.oceanFloor(worldX(x, z), worldZ(x, z));
    }

    /**
     * {@return the draws left to chance at a block of the piece}: seeded from the world seed and the position of the
     * block in the world, so every chunk draws the same
     *
     * @param salt tells apart the draws made at the same block for different things
     */
    LegacyRandom random(final int x, final int y, final int z, final long salt) {
        final long position = Seeds.ofPosition(worldX(x, z), worldY(y), worldZ(x, z));
        return new LegacyRandom(Seeds.mix(terrain.seed() ^ position ^ salt));
    }
}
