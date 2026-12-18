package fr.euphyllia.fidorial.server.network.protocol.packet.clientbound.common;

import fr.euphyllia.fidorial.server.codecs.api.dialog.DialogCodecs;
import fr.euphyllia.fidorial.server.codecs.networking.CommonNetworkCodecs.PrimitiveCodecs;
import fr.euphyllia.fidorial.server.codecs.networking.NetworkEncoder;
import fr.euphyllia.fidorial.server.codecs.networking.RegistryNetworkCodecs;
import fr.euphyllia.fidorial.server.network.protocol.packet.ClientboundPacket;
import fr.euphyllia.fidorial.server.network.serialization.CodecAwarePacketBuffer;
import fr.fidorial.dialog.Dialog;
import fr.fidorial.dialog.DialogDefinition;
import fr.fidorial.dialog.DialogReference;
import fr.fidorial.registry.RegistryKey;
import net.kyori.adventure.key.Key;

import java.util.Objects;

/**
 * Opens a dialog on the client.
 *
 * @param dialog the dialog to open; a reference is sent as its network ID in the dialog registry
 * @param name   the packet identifier for the current connection phase
 * @see <a href="https://minecraft.wiki/w/Java_Edition_protocol/Packets#Show_Dialog">Show Dialog</a>
 */
public record ClientboundShowDialogPacket(Dialog dialog,
                                          Key name) implements ClientboundPacket<ClientboundShowDialogPacket> {

    public static final NetworkEncoder<CodecAwarePacketBuffer, ClientboundShowDialogPacket> CODEC = RegistryNetworkCodecs
            .referenceEncoder(RegistryKey.DIALOG, PrimitiveCodecs.NBT.comap(DialogCodecs::toNbt))
            .comap(packet -> DialogCodecs.toReference(packet.dialog()));

    public ClientboundShowDialogPacket {
        Objects.requireNonNull(name, "name");
        Objects.requireNonNull(dialog, "dialog");
    }

    /**
     * Creates a packet carrying a full dialog definition.
     *
     * @param name   the packet identifier for the current connection phase
     * @param dialog the dialog to open
     * @return the packet
     */
    public static ClientboundShowDialogPacket inline(final Key name, final DialogDefinition dialog) {
        return new ClientboundShowDialogPacket(dialog, name);
    }

    /**
     * Creates a packet pointing at a registered dialog.
     *
     * @param name      the packet identifier for the current connection phase
     * @param reference the dialog to open
     * @return the packet
     */
    public static ClientboundShowDialogPacket reference(final Key name, final DialogReference reference) {
        return new ClientboundShowDialogPacket(reference, name);
    }

    @Override
    public NetworkEncoder<CodecAwarePacketBuffer, ClientboundShowDialogPacket> codec() {
        return CODEC;
    }
}
