package fr.euphyllia.fidorial.server.events.connection;

import fr.fidorial.event.connection.ConnectionCloseEvent;
import fr.fidorial.network.Connection;

public record ConnectionCloseEventImpl(Connection connection) implements ConnectionCloseEvent {
}
