package fr.fidorial.event.map;

import fr.fidorial.event.Cancellable;
import fr.fidorial.event.player.PlayerEvent;
import fr.fidorial.map.MapManager;
import fr.fidorial.map.MapScale;
import fr.fidorial.world.World;

/// Fired when a player uses an empty map, before the new map is created.
///
/// Cancelling keeps the empty map. The area of the new map can be changed; by default it is the
/// [grid cell][MapManager#alignedCenter(int, MapScale)] of the player at
/// [MapScale#ONE_TO_ONE].
/// Listeners run on the region thread of the player.
///
/// @since 0.1.0
public interface MapCreateEvent extends PlayerEvent, Cancellable {

    /// {@return the world the map will show}
    ///
    /// @since 0.1.0
    World world();

    /// {@return the X coordinate of the center of the map}
    ///
    /// @since 0.1.0
    int centerX();

    /// {@return the Z coordinate of the center of the map}
    ///
    /// @since 0.1.0
    int centerZ();

    /// Moves the map.
    ///
    /// @param x the X coordinate of the center
    /// @param z the Z coordinate of the center
    /// @since 0.1.0
    void center(int x, int z);

    /// {@return how many blocks a pixel of the map will cover}
    ///
    /// @since 0.1.0
    MapScale scale();

    /// Changes the scale. The center is kept: realign it with
    /// [fr.fidorial.map.MapManager#alignedCenter(int, MapScale)] to keep maps of that scale
    /// tiling the world.
    ///
    /// @param scale the scale
    /// @since 0.1.0
    void scale(MapScale scale);
}
