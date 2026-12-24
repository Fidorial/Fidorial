package fr.euphyllia.fidorial.server.schedulers;

import fr.fidorial.scheduler.RegionTickHandler;
import net.kyori.adventure.key.Key;

import java.util.List;

/// A [RegionTickHandler] run once per tick of a region for all of its sections, for what must not depend
/// on where sections meet: the scheduled ticks and the block events, whose order spans the whole region.
public interface RegionWideTickHandler extends RegionTickHandler {

    /// Ticks the active sections of a region, on its thread.
    ///
    /// @param world       the world of the region
    /// @param sections    its active sections
    /// @param currentTick the tick of the region
    void tickRegion(Key world, List<SectionKey> sections, long currentTick);

    @Override
    default void tick(final Key world, final int sectionX, final int sectionZ, final long currentTick) {
        tickRegion(world, List.of(new SectionKey(world, sectionX, sectionZ)), currentTick);
    }
}
