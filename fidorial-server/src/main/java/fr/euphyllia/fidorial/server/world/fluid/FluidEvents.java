package fr.euphyllia.fidorial.server.world.fluid;

import fr.euphyllia.fidorial.server.FidorialServer;
import fr.euphyllia.fidorial.server.events.SimpleEventBus;
import fr.euphyllia.fidorial.server.events.fluid.FluidFlowEventImpl;
import fr.fidorial.event.Event;
import fr.fidorial.event.fluid.FluidFlowEvent;
import fr.fidorial.math.BlockPosition;
import fr.fidorial.world.BlockFace;
import fr.fidorial.world.World;
import fr.fidorial.world.fluid.FluidState;
import org.jspecify.annotations.Nullable;

/**
 * Posts the fluid events for the engine.
 *
 * <p>Water and lava flow on every fluid tick of every block they reach: an event is only built when
 * a listener would receive it, so that with no plugin listening each call costs one lookup in the
 * bus.</p>
 */
public final class FluidEvents {

    private FluidEvents() {
        throw new UnsupportedOperationException("FluidEvents cannot be instantiated.");
    }

    private static @Nullable SimpleEventBus listened(final Class<? extends Event> type) {
        if (!FidorialServer.isInitialized()) {
            return null;
        }
        return FidorialServer.getInstance().events() instanceof final SimpleEventBus bus && bus.hasListeners(type) ? bus : null;
    }

    /**
     * Fires a {@link FluidFlowEvent}.
     *
     * @param world     the world of the fluid
     * @param to        the block the fluid flows into, owned by the calling thread
     * @param direction the way it flows, down or sideways
     * @param fluid     the fluid about to be put into {@code to}
     * @return {@code true} if the fluid may flow, {@code false} if a listener cancelled the event
     */
    public static boolean flow(final World world, final BlockPosition to, final BlockFace direction, final FluidState fluid) {
        final SimpleEventBus bus = listened(FluidFlowEventImpl.class);
        return bus == null || !bus.post(new FluidFlowEventImpl(world, to, direction, fluid)).isCancelled();
    }
}
