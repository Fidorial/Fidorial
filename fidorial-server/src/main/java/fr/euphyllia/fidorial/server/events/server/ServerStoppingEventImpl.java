package fr.euphyllia.fidorial.server.events.server;

import fr.fidorial.Server;
import fr.fidorial.event.server.ServerStoppingEvent;

public record ServerStoppingEventImpl(Server server) implements ServerStoppingEvent {
}
