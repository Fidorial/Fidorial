package fr.euphyllia.fidorial.testplugin.listener;

import fr.fidorial.event.EventBus;
import fr.fidorial.event.EventHandler;
import fr.fidorial.event.EventPriority;
import fr.fidorial.event.Listener;
import fr.fidorial.event.block.BlockBreakEvent;
import fr.fidorial.event.chat.ChatEvent;
import fr.fidorial.event.player.PlayerQuitEvent;
import net.kyori.adventure.text.logger.slf4j.ComponentLogger;

/// Several handlers in one class, registered at once with
/// [EventBus#register(Listener)].
public final class TestListener implements Listener {

    private final ComponentLogger logger;

    public TestListener(final ComponentLogger logger) {
        this.logger = logger;
    }

    @EventHandler
    public void onQuit(final PlayerQuitEvent event) {
        logger.info("[TestPlugin][listener] PlayerQuitEvent: {}", event.player().name());
    }

    @EventHandler(priority = EventPriority.HIGH, ignoreCancelled = true)
    public void onBreak(final BlockBreakEvent event) {
        logger.info("[TestPlugin][listener] BlockBreakEvent: {} at {}", event.player().name(), event.position());
    }

    @EventHandler(priority = EventPriority.MONITOR)
    public void onChat(final ChatEvent event) {
        logger.info("[TestPlugin][listener] ChatEvent from {}, cancelled = {}",
                event.player().name(), event.isCancelled());
    }
}
