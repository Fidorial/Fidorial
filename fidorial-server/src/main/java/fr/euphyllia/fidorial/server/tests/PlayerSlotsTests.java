package fr.euphyllia.fidorial.server.tests;

import fr.euphyllia.fidorial.server.entity.player.PlayerSlots;
import fr.fidorial.testing.ScenarioTestHelper;
import fr.fidorial.testing.annotation.ScenarioTest;

import java.util.UUID;
import java.util.stream.IntStream;

/// The places players hold on the server.
@SuppressWarnings("unused")
public final class PlayerSlotsTests {

    private PlayerSlotsTests() {
    }

    @ScenarioTest
    public static void aPlaceIsHeldUntilItIsReleased(final ScenarioTestHelper helper) {
        final PlayerSlots slots = new PlayerSlots(1);
        final UUID first = UUID.randomUUID();
        final UUID second = UUID.randomUUID();
        final UUID staff = UUID.randomUUID();

        helper.assertFalse(slots.isFullFor(first), "An empty server should have room");
        helper.assertTrue(slots.take(first, false) == PlayerSlots.Result.HELD, "The first player should find a place");
        helper.assertTrue(slots.isFullFor(second), "The only place being held, the server should be full");
        helper.assertFalse(slots.isFullFor(first), "A player holding a place should not be told the server is full");
        helper.assertTrue(slots.take(first, true) == PlayerSlots.Result.ALREADY_HELD, "A player should hold a single place");
        helper.assertTrue(slots.take(second, false) == PlayerSlots.Result.FULL, "A full server should refuse one more player");
        helper.assertTrue(slots.take(staff, true) == PlayerSlots.Result.HELD, "A player allowed beyond the limit should find a place");

        slots.release(first);
        helper.assertTrue(slots.take(second, false) == PlayerSlots.Result.FULL,
                "A player allowed beyond the limit should count as any other");
        slots.release(staff);
        helper.assertTrue(slots.take(second, false) == PlayerSlots.Result.HELD, "Once everyone left, a player should find a place");
    }

    /// Players logging in at the same time, as when a server restarts, do not go past the limit together.
    @ScenarioTest
    public static void playersLoggingInTogetherDoNotGoPastTheLimit(final ScenarioTestHelper helper) {
        final PlayerSlots slots = new PlayerSlots(20);
        final long held = IntStream.range(0, 2_000).parallel()
                .filter(_ -> slots.take(UUID.randomUUID(), false) == PlayerSlots.Result.HELD)
                .count();
        helper.assertTrue(held == 20, "Twenty places should be given, not " + held);
    }
}
