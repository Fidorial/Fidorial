/// Portals: their kinds, their frames, and the engine that sends entities from one world to the
/// other.
///
/// Each kind of portal is a [PortalType]: which blocks it is made of,
/// how its [`frame`][PortalFrame] is built and opened, which world it leads
/// to and where an entity comes out there. The kinds in effect are those of the
/// [PortalRegistry]: the server registers its own, and plugins
/// register theirs.
///
/// # Building a type
///
/// A plugin puts a type together with the [PortalType.Builder] of
/// [PortalRegistry#builder], out of the pieces the server provides. Every
/// set of blocks or items is given as tags, or one block or item at a time. A type holds:
///
/// - its portal blocks, the block they leave behind once their portal closes, and the part of
///   them an entity must touch;
/// - its frame, either an upright [rectangle][PortalType.Builder#frame] of any size within bounds edged by frame blocks, or a fixed
///   [grid][PortalType.Builder#pattern] of blocks laid flat or
///   upright;
/// - its ignition, the items and blocks opening an empty frame, and its filling, the items
///   completing the blocks of a frame one at a time;
/// - its links: from which worlds the portal leads to which, when, and whether the credits roll
///   on the way;
/// - its exits: out of a portal found or built near the matching point, at a set point on a
///   platform built for the traveller, or where the traveller respawns;
/// - how long an entity waits, and the effects of an opening and of an arrival.
///
/// A plugin needing more implements [PortalType] itself.
///
/// The simulation itself is the [PortalEngine]
/// [service][ServiceRegistry]: a plugin can replace it, or wrap the
/// built-in one. A plugin that only wants to follow or bend what portals do listens to the events of
/// [fr.fidorial.event.portal]:
///
/// ```java
/// context.events().subscribe(EntityPortalReadyEvent.class, event -> {
///     if (event.entity() instanceof Player player && !player.hasPermission("myplugin.portals")) {
///         event.setCancelled(true);
///     }
/// });
/// ```
///
/// # Threading
///
/// Looking at frames is allowed from any thread, and only looks at loaded blocks. Opening and
/// closing a portal happen on the thread of the region owning its blocks; everything about an entity
/// happens on the thread owning the entity. The exit of a traveller is worked out on the thread of the
/// region owning it, in the other world, before the traveller is handed over to it.
///
/// @since 0.1.0
package fr.fidorial.world.portal;

import fr.fidorial.service.ServiceRegistry;
