package fr.euphyllia.fidorial.server.chat;

import fr.euphyllia.fidorial.server.codecs.networking.CommonNetworkCodecs.PrimitiveCodecs;
import fr.euphyllia.fidorial.server.codecs.networking.NetworkEncoder;
import fr.euphyllia.fidorial.server.network.serialization.PacketBuffer;

import java.security.PublicKey;
import java.time.Instant;
import java.util.UUID;

/**
 * A player's established signed chat session
 */
public record SignedChatSession(UUID sessionId, Instant expiresAt, byte[] publicKeyBytes, byte[] signatureBytes, PublicKey publicKey) {

    public static final NetworkEncoder<PacketBuffer, SignedChatSession> CODEC = NetworkEncoder
            .field(PrimitiveCodecs.UUID, SignedChatSession::sessionId)
            .then(PrimitiveCodecs.LONG.comap(Instant::toEpochMilli), SignedChatSession::expiresAt)
            .then(PrimitiveCodecs.BYTE_ARRAY, SignedChatSession::publicKeyBytes)
            .then(PrimitiveCodecs.BYTE_ARRAY, SignedChatSession::signatureBytes);

    public boolean hasExpired() {
        return Instant.now().isAfter(expiresAt);
    }
}
