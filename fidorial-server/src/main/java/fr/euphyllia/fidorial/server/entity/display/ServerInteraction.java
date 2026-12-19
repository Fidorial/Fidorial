package fr.euphyllia.fidorial.server.entity.display;

import com.google.common.base.Preconditions;
import fr.euphyllia.fidorial.server.entity.EntityTypes;
import fr.euphyllia.fidorial.server.network.protocol.packet.clientbound.play.ClientboundSetEntityMetadataPacket;
import fr.euphyllia.fidorial.server.network.protocol.packet.clientbound.play.ClientboundSetEntityMetadataPacket.Entry;
import fr.fidorial.entity.Interaction;
import fr.fidorial.math.Location;

import java.util.UUID;

public final class ServerInteraction extends AbstractDisplayedEntity implements Interaction {

    private static final int METADATA_WIDTH = 8;
    private static final int METADATA_HEIGHT = 9;

    private volatile float width;
    private volatile float height;

    public ServerInteraction(final int entityId, final UUID uuid, final Location location,
                             final float width, final float height) {
        super(entityId, uuid, EntityTypes.INTERACTION, location);
        checkSize(width, height);
        this.width = width;
        this.height = height;
    }

    @Override
    public float width() {
        return width;
    }

    @Override
    public float height() {
        return height;
    }

    @Override
    public void setSize(final float width, final float height) {
        checkSize(width, height);
        this.width = width;
        this.height = height;
        changed();
    }

    @Override
    public double hitboxWidth() {
        return width;
    }

    @Override
    public double hitboxHeight() {
        return height;
    }

    @Override
    protected ClientboundSetEntityMetadataPacket metadata() {
        return ClientboundSetEntityMetadataPacket.of(entityId(),
                Entry.ofFloat(METADATA_WIDTH, width),
                Entry.ofFloat(METADATA_HEIGHT, height));
    }

    private static void checkSize(final float width, final float height) {
        Preconditions.checkArgument(width >= 0 && height >= 0,
                "The size of an interaction must not be negative, got %s x %s", width, height);
    }
}
