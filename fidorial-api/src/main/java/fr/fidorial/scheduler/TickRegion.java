package fr.fidorial.scheduler;

import fr.fidorial.world.ChunkPos;
import net.kyori.adventure.key.Key;

/// A region of a world: sections lying close together, ticked by a single thread at a time.
///
/// Regions follow what is loaded: they are created, grow, merge and split as it comes and goes, which a
/// [RegionObserver] is told about. A region can be read from any thread, but it changes meanwhile: two
/// calls may not agree with each other.
///
/// @see RegionizedScheduler#regions()
/// @since 0.1.0
public interface TickRegion {

    /// Gets the identifier of this region, which no other region is given until the server stops.
    ///
    /// @return the identifier, at least `1`
    /// @since 0.1.0
    long id();

    /// Gets the key of the world this region is in.
    ///
    /// @return the world key
    /// @since 0.1.0
    Key world();

    /// Gets the sections this region holds: squares of chunks, whose size
    /// [RegionizedScheduler#regionSectionShift()] tells.
    ///
    /// @return the coordinates of each section, packed as [ChunkPos#chunkKey(int, int)] packs those of a
    /// chunk; empty once this region was merged into another one, or split
    /// @since 0.1.0
    long[] sections();

    /// Gets how many chunks are loaded in this region.
    ///
    /// @return the loaded chunk count
    /// @since 0.1.0
    int loadedChunks();
}
