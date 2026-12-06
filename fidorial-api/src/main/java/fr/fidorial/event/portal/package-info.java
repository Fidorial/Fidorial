/**
 * Events fired by portals: a frame filled or opening, a portal closing, an exit built for a
 * traveller, the credits rolling, and an entity stepping into a portal, waiting in it, travelling
 * through it and coming out on the other side.
 *
 * <p>Every event carries the {@link PortalType} of its portal, so that a
 * listener tells the kinds of portals apart.</p>
 *
 * @since 0.1.0
 */
package fr.fidorial.event.portal;

import fr.fidorial.world.portal.PortalType;
