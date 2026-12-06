package fr.euphyllia.fidorial.server.world.portal;

import fr.euphyllia.fidorial.server.FidorialServer;
import fr.euphyllia.fidorial.server.events.SimpleEventBus;
import fr.euphyllia.fidorial.server.events.portal.EntityPortalEnterEventImpl;
import fr.euphyllia.fidorial.server.events.portal.EntityPortalExitEventImpl;
import fr.euphyllia.fidorial.server.events.portal.EntityPortalLeaveEventImpl;
import fr.euphyllia.fidorial.server.events.portal.EntityPortalReadyEventImpl;
import fr.euphyllia.fidorial.server.events.portal.EntityPortalTeleportEventImpl;
import fr.euphyllia.fidorial.server.events.portal.PlayerCreditsEventImpl;
import fr.euphyllia.fidorial.server.events.portal.PortalCloseEventImpl;
import fr.euphyllia.fidorial.server.events.portal.PortalExitCreateEventImpl;
import fr.euphyllia.fidorial.server.events.portal.PortalFrameFillEventImpl;
import fr.euphyllia.fidorial.server.events.portal.PortalOpenEventImpl;
import fr.fidorial.entity.Entity;
import fr.fidorial.entity.player.Player;
import fr.fidorial.event.Event;
import fr.fidorial.event.portal.EntityPortalReadyEvent;
import fr.fidorial.event.portal.PlayerCreditsEvent;
import fr.fidorial.event.portal.PortalCloseEvent;
import fr.fidorial.event.portal.PortalExitCreateEvent;
import fr.fidorial.event.portal.PortalFrameFillEvent;
import fr.fidorial.event.portal.PortalOpenEvent;
import fr.fidorial.math.BlockPosition;
import fr.fidorial.math.Location;
import fr.fidorial.world.World;
import fr.fidorial.world.portal.PortalFrame;
import fr.fidorial.world.portal.PortalType;
import org.jspecify.annotations.Nullable;

import java.util.List;

/**
 * Posts the {@linkplain fr.fidorial.event.portal portal events} for the built-in engine.
 *
 * <p>Every entity standing in a portal asks on every tick, so an event is only built when a listener
 * would receive it: with no plugin listening, each call costs one lookup in the bus.</p>
 */
public final class PortalEvents {

    private PortalEvents() {
        throw new UnsupportedOperationException("PortalEvents cannot be instantiated.");
    }

    private static @Nullable SimpleEventBus listened(final Class<? extends Event> type) {
        if (!FidorialServer.isInitialized()) {
            return null;
        }
        return FidorialServer.getInstance().events() instanceof final SimpleEventBus bus && bus.hasListeners(type) ? bus : null;
    }

    /**
     * Fires a {@link PortalOpenEvent}.
     *
     * @return {@code true} if the frame may open, {@code false} if a listener cancelled it
     */
    public static boolean open(final PortalFrame frame, final List<BlockPosition> blocks, final @Nullable Entity opener) {
        final SimpleEventBus bus = listened(PortalOpenEventImpl.class);
        return bus == null || !bus.post(new PortalOpenEventImpl(frame, blocks, opener)).isCancelled();
    }

    /**
     * Fires a {@link PortalCloseEvent}.
     *
     * @return {@code true} if the portal may close, {@code false} if a listener cancelled it
     */
    public static boolean close(final World world, final PortalType type, final List<BlockPosition> blocks,
                                final @Nullable BlockPosition cause) {
        final SimpleEventBus bus = listened(PortalCloseEventImpl.class);
        return bus == null || !bus.post(new PortalCloseEventImpl(world, type, blocks, cause)).isCancelled();
    }

    /**
     * Fires a {@link PortalFrameFillEvent}.
     *
     * @return {@code true} if the block may be completed, {@code false} if a listener cancelled it
     */
    public static boolean fillFrame(final World world, final PortalType type, final BlockPosition position,
                                    final @Nullable Entity entity) {
        final SimpleEventBus bus = listened(PortalFrameFillEventImpl.class);
        return bus == null || !bus.post(new PortalFrameFillEventImpl(world, type, position, entity)).isCancelled();
    }

    /**
     * Fires a {@link PortalExitCreateEvent}.
     *
     * @return {@code true} if the exit may be built, {@code false} if a listener cancelled it
     */
    public static boolean createExit(final World world, final PortalType type, final @Nullable PortalFrame portal,
                                     final List<BlockPosition> blocks, final @Nullable Entity entity) {
        final SimpleEventBus bus = listened(PortalExitCreateEventImpl.class);
        return bus == null || !bus.post(new PortalExitCreateEventImpl(world, type, portal, blocks, entity)).isCancelled();
    }

    /**
     * Fires an {@link fr.fidorial.event.portal.EntityPortalEnterEvent}.
     *
     * @return {@code true} if the portal may count this tick, {@code false} if a listener cancelled it
     */
    public static boolean enter(final World world, final PortalType type, final Entity entity, final BlockPosition position) {
        final SimpleEventBus bus = listened(EntityPortalEnterEventImpl.class);
        return bus == null || !bus.post(new EntityPortalEnterEventImpl(world, entity, position, type)).isCancelled();
    }

    /**
     * Fires an {@link fr.fidorial.event.portal.EntityPortalLeaveEvent}.
     */
    public static void leave(final World world, final PortalType type, final Entity entity, final BlockPosition position,
                             final int portalTime) {
        final SimpleEventBus bus = listened(EntityPortalLeaveEventImpl.class);
        if (bus != null) {
            bus.post(new EntityPortalLeaveEventImpl(world, entity, position, type, portalTime));
        }
    }

    /**
     * Fires an {@link EntityPortalReadyEvent}.
     *
     * @return the event once posted, {@code null} when no listener would receive it
     */
    public static @Nullable EntityPortalReadyEvent ready(final World world, final PortalType type, final Entity entity,
                                                         final BlockPosition position, final World destination,
                                                         final boolean canCreateExit) {
        final SimpleEventBus bus = listened(EntityPortalReadyEventImpl.class);
        if (bus == null) {
            return null;
        }
        return bus.post(new EntityPortalReadyEventImpl(world, entity, position, type, destination, canCreateExit));
    }

    /**
     * Fires an {@link fr.fidorial.event.portal.EntityPortalTeleportEvent}.
     *
     * @return where the entity comes out, {@code null} if a listener cancelled it
     */
    public static @Nullable Location teleport(final World world, final PortalType type, final Entity entity,
                                              final BlockPosition position, final Location from, final Location to,
                                              final @Nullable PortalFrame exit) {
        final SimpleEventBus bus = listened(EntityPortalTeleportEventImpl.class);
        if (bus == null) {
            return to;
        }
        final EntityPortalTeleportEventImpl event = bus.post(
                new EntityPortalTeleportEventImpl(world, entity, position, type, from, to, exit));
        return event.isCancelled() ? null : event.to();
    }

    /**
     * Fires an {@link fr.fidorial.event.portal.EntityPortalExitEvent}.
     */
    public static void exit(final World world, final PortalType type, final Entity entity, final BlockPosition position,
                            final Location from, final Location to, final @Nullable PortalFrame exit) {
        final SimpleEventBus bus = listened(EntityPortalExitEventImpl.class);
        if (bus != null) {
            bus.post(new EntityPortalExitEventImpl(world, entity, position, type, from, to, exit));
        }
    }

    /**
     * Fires a {@link PlayerCreditsEvent}.
     *
     * @return {@code true} if the credits may roll, {@code false} if a listener cancelled them
     */
    public static boolean credits(final World world, final PortalType type, final Player player, final BlockPosition position) {
        final SimpleEventBus bus = listened(PlayerCreditsEventImpl.class);
        return bus == null || !bus.post(new PlayerCreditsEventImpl(world, player, position, type)).isCancelled();
    }
}
