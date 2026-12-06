package fr.fidorial.event.portal;

/**
 * Fired when an entity that stood in a portal stepped out of it without travelling: on the first tick
 * it stands in no portal block. The time it spent in the portal then counts down, four game ticks per
 * tick.
 *
 * @since 0.1.0
 */
public interface EntityPortalLeaveEvent extends EntityPortalEvent {

    /**
     * {@return how many game ticks the entity spent in the portal}
     *
     * @since 0.1.0
     */
    int portalTime();
}
