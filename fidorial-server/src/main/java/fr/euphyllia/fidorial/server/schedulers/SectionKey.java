package fr.euphyllia.fidorial.server.schedulers;

import fr.fidorial.world.ChunkPos;
import net.kyori.adventure.key.Key;

/// A section of a world, one of the squares of chunks its regions are made of: what is kept by section is only
/// touched by the thread ticking it.
///
/// @param world the key of the world
/// @param x     the coordinate of the section on the x axis
/// @param z     the coordinate of the section on the z axis
public record SectionKey(Key world, int x, int z) {

    /// {@return the section a chunk is in}
    public static SectionKey of(final Key world, final ChunkPos chunk) {
        return new SectionKey(world, ThreadedRegionRegionizer.chunkToSection(chunk.x()),
                ThreadedRegionRegionizer.chunkToSection(chunk.z()));
    }
}
