package fr.euphyllia.fidorial.server.events.server;

import fr.fidorial.Server;
import fr.fidorial.event.server.ServerStartedEvent;

public record ServerStartedEventImpl(Server server) implements ServerStartedEvent {
}
