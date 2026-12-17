package fr.euphyllia.fidorial.server.world.fluid;

import fr.euphyllia.fidorial.server.FidorialServer;
import fr.euphyllia.fidorial.server.events.SimpleEventBus;
import fr.euphyllia.fidorial.server.events.fluid.FluidFlowEventImpl;
import fr.euphyllia.fidorial.server.events.fluid.FluidHardenEventImpl;
import fr.fidorial.event.Event;
import fr.fidorial.event.fluid.FluidFlowEvent;
import fr.fidorial.event.fluid.FluidHardenEvent;
import fr.fidorial.math.BlockPosition;
import fr.fidorial.world.BlockFace;
import fr.fidorial.world.World;
import fr.fidorial.world.block.BlockData;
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

    /**
     * Fires a {@link FluidHardenEvent}.
     *
     * @param world    the world of the fluid
     * @param position the block of fluid hardening, owned by the calling thread
     * @param fluid    the fluid hardening, as it stands in the block
     * @param block    the block it hardens into
     * @return the block the fluid should harden into, {@code block} unless a listener changed it, or
     * {@code null} if a listener cancelled the event
     */
    public static @Nullable BlockData harden(final World world, final BlockPosition position, final FluidState fluid,
                                             final BlockData block) {
        final SimpleEventBus bus = listened(FluidHardenEventImpl.class);
        if (bus == null) {
            return block;
        }
        final FluidHardenEvent event = bus.post(new FluidHardenEventImpl(world, position, fluid, block));
        return event.isCancelled() ? null : event.block();
    }
}
