package fr.fidorial.event.portal;

import fr.fidorial.entity.Entity;
import fr.fidorial.event.Cancellable;
import fr.fidorial.world.World;
import fr.fidorial.world.portal.PortalEngine;
import fr.fidorial.world.portal.PortalType;

/// Fired when an entity waited long enough in a portal, or a plugin sends it
/// [through one][PortalEngine#travel], before its exit is worked out. Its
/// [portal cooldown][Entity#portalCooldown()] is already set.
///
/// Changing [the destination][#setDestination(World)] sends the entity to another world,
/// where the [exit][PortalType#exit] of the portal is worked out all the same. Cancelling it
/// keeps the entity where it is: standing in the portal starts its cooldown over, so it only travels
/// once it stepped out and waited it out.
///
/// @since 0.1.0
public interface EntityPortalReadyEvent extends EntityPortalEvent, Cancellable {

    /// {@return the world the entity is about to travel to}
    ///
    /// @since 0.1.0
    World destination();

    /// Sends the entity to another world.
    ///
    /// @param destination a loaded world
    /// @since 0.1.0
    void setDestination(World destination);

    /// {@return `true` if the type of the portal may build what the exit needs}: a portal when
    /// none stands near the point the entity aims at, a platform under the point it comes out at
    ///
    /// @since 0.1.0
    boolean canCreateExit();

    /// Allows or forbids building what the exit needs. Without it, the entity only comes out of what
    /// already stands, and does not travel when nothing does.
    ///
    /// @param canCreateExit `true` to allow it
    /// @since 0.1.0
    void setCanCreateExit(boolean canCreateExit);
}
