package fr.euphyllia.fidorial.auth;

import org.jspecify.annotations.Nullable;

import java.util.List;
import java.util.UUID;

public record GameProfile(UUID uuid, String name, List<Property> properties, UUID sessionId) {

    public record Property(
            String name, String value, @Nullable String signature) {
            }
}
