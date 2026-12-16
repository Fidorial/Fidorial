/**
 * Events fired by water and lava as they flow from one block to the next.
 *
 * <p>Fluids flow far more often than most events are posted: every event of this package is posted
 * on the thread of the region owning the block it is about, and only built while a listener is
 * subscribed to it.</p>
 *
 * @since 0.1.0
 */
package fr.fidorial.event.fluid;
