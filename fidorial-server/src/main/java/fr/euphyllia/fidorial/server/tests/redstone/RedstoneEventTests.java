package fr.euphyllia.fidorial.server.tests.redstone;

import fr.fidorial.event.EventBus;
import fr.fidorial.event.Subscription;
import fr.fidorial.event.redstone.PistonExtendEvent;
import fr.fidorial.event.redstone.PistonRetractEvent;
import fr.fidorial.event.redstone.RedstoneDustPowerEvent;
import fr.fidorial.event.redstone.RedstoneEvent;
import fr.fidorial.event.redstone.RedstoneInputEvent;
import fr.fidorial.event.redstone.RedstoneOutputEvent;
import fr.fidorial.event.redstone.RedstoneUpdateEvent;
import fr.fidorial.testing.ScenarioTestHelper;
import fr.fidorial.testing.annotation.ScenarioTest;
import fr.fidorial.world.BlockFace;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import java.util.function.Consumer;

import static fr.euphyllia.fidorial.server.tests.BlockTestSupport.server;

/// The events redstone fires, and what plugins change through them.
@SuppressWarnings("unused")
public final class RedstoneEventTests {

    private RedstoneEventTests() {
    }

    /// Listens to the events of one kind in the world of a test.
    private static <E extends RedstoneEvent> Subscription listen(final Circuit circuit, final Class<E> type, final Consumer<E> listener) {
        final EventBus events = server().events();
        return events.subscribe(type, event -> {
            if (event.world() == circuit.world()) {
                listener.accept(event);
            }
        });
    }

    /// A listener caps the power of a dust, and the dust it feeds follows.
    @ScenarioTest(timeoutTicks = 40)
    public static void aPluginCapsThePowerOfDust(final ScenarioTestHelper helper) {
        final Circuit circuit = new Circuit(helper);
        circuit.at(0, () -> {
            circuit.dustLine(0, 5, 0, 0);
            final List<RedstoneDustPowerEvent> seen = new ArrayList<>();
            final Subscription subscription = listen(circuit, RedstoneDustPowerEvent.class, event -> {
                seen.add(event);
                if (event.position().equals(circuit.pos(2, 0, 0)) && event.newPower() > 5) {
                    event.setNewPower(5);
                }
            });
            try {
                circuit.set(-1, 0, 0, "redstone_block");
                circuit.expectPower(0, 0, 0, 15).expectPower(1, 0, 0, 14).expectPower(2, 0, 0, 5).expectPower(3, 0, 0, 4).expectPower(5, 0, 0, 2);
                circuit.check(seen.size() == 6, "Six dust changed, " + seen.size() + " events were fired");
            } finally {
                subscription.unsubscribe();
            }
        }).run();
    }

    /// A lamp a listener keeps from its signal stays dark, a lever kept from switching stays off.
    @ScenarioTest(timeoutTicks = 40)
    public static void aPluginRefusesInputsAndOutputs(final ScenarioTestHelper helper) {
        final Circuit circuit = new Circuit(helper);
        circuit.at(0, () -> {
            circuit.set(0, 0, 0, "redstone_lamp").set(3, 0, 0, "lever[face=floor]").dust(4, 0, 0);
            final List<Boolean> inputs = new ArrayList<>();
            final List<Integer> outputs = new ArrayList<>();
            final Subscription input = listen(circuit, RedstoneInputEvent.class, event -> {
                inputs.add(event.powered());
                event.setCancelled(true);
            });
            final Subscription output = listen(circuit, RedstoneOutputEvent.class, event -> {
                outputs.add(event.newSignal());
                event.setCancelled(true);
            });
            try {
                circuit.set(1, 0, 0, "redstone_block").expect(0, 0, 0, "redstone_lamp[lit=false]");
                circuit.use(3, 0, 0);
                circuit.expect(3, 0, 0, "lever[powered=false]").expectPower(4, 0, 0, 0);
                circuit.check(inputs.equals(List.of(true)) && outputs.equals(List.of(15)), "Fired " + inputs + " and " + outputs);
            } finally {
                input.unsubscribe();
                output.unsubscribe();
            }
            circuit.use(3, 0, 0);
            circuit.expect(3, 0, 0, "lever[powered=true]").expectPower(4, 0, 0, 15);
        }).run();
    }

    /// A block a listener keeps from an update does not react to it.
    @ScenarioTest(timeoutTicks = 40)
    public static void aPluginRefusesUpdates(final ScenarioTestHelper helper) {
        final Circuit circuit = new Circuit(helper);
        circuit.at(0, () -> {
            circuit.set(0, 0, 0, "redstone_lamp");
            final Subscription subscription = listen(circuit, RedstoneUpdateEvent.class,
                    event -> event.setCancelled(event.source().equals(Circuit.key("redstone_block"))));
            try {
                circuit.set(1, 0, 0, "redstone_block").expect(0, 0, 0, "redstone_lamp[lit=false]");
            } finally {
                subscription.unsubscribe();
            }
            circuit.set(0, 0, 1, "stone").expect(0, 0, 0, "redstone_lamp[lit=true]");
        }).run();
    }

    /// The events of a piston tell what it moves and breaks, and keep it still when cancelled.
    @ScenarioTest(timeoutTicks = 60)
    public static void aPluginHoldsAPiston(final ScenarioTestHelper helper) {
        final Circuit circuit = new Circuit(helper);
        final List<Subscription> subscriptions = new ArrayList<>();
        final List<String> seen = new ArrayList<>();
        final boolean[] hold = {true};
        circuit.at(0, () -> {
            subscriptions.add(listen(circuit, PistonExtendEvent.class, event -> {
                circuit.check(event.direction() == BlockFace.EAST && event.movement() == BlockFace.EAST && event.sticky(), "Wrong side");
                circuit.check(Set.copyOf(event.movedBlocks()).equals(Set.of(circuit.pos(1, 0, 0), circuit.pos(2, 0, 0))), "Moved " + event.movedBlocks());
                circuit.check(event.brokenBlocks().equals(List.of(circuit.pos(3, 0, 0))), "Broken " + event.brokenBlocks());
                seen.add("extend");
                event.setCancelled(hold[0]);
            }));
            subscriptions.add(listen(circuit, PistonRetractEvent.class, event -> {
                circuit.check(event.movement() == BlockFace.WEST, "Wrong side");
                circuit.check(event.movedBlocks().equals(List.of(circuit.pos(2, 0, 0))), "Moved " + event.movedBlocks());
                seen.add("retract");
                event.setCancelled(hold[0]);
            }));
            circuit.set(0, 0, 0, "sticky_piston[facing=east]").set(1, 0, 0, "stone").set(2, 0, 0, "dirt").set(3, 0, 0, "torch")
                    .set(-1, 0, 0, "redstone_block");
        }).at(4, () -> {
            circuit.expect(0, 0, 0, "sticky_piston[extended=false]").expect(3, 0, 0, "torch").check(seen.equals(List.of("extend")), "Fired " + seen);
            hold[0] = false;
            circuit.set(0, 0, 1, "stone");
        }).at(8, () -> {
            circuit.expect(1, 0, 0, "piston_head").expect(3, 0, 0, "dirt").check(seen.equals(List.of("extend", "extend")), "Fired " + seen);
            hold[0] = true;
            circuit.set(-1, 0, 0, "air");
        }).at(12, () -> {
            circuit.expect(0, 0, 0, "sticky_piston[extended=true]").expect(1, 0, 0, "piston_head");
            hold[0] = false;
            circuit.set(0, 0, 1, "air");
        }).at(16, () -> {
            circuit.expect(0, 0, 0, "sticky_piston[extended=false]").expect(1, 0, 0, "stone").expect(2, 0, 0, "air");
            subscriptions.forEach(Subscription::unsubscribe);
        }).run();
    }
}
