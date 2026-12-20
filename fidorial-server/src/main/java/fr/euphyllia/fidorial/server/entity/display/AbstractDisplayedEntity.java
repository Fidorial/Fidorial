package fr.euphyllia.fidorial.server.entity.display;

import fr.euphyllia.fidorial.server.entity.AbstractEntity;
import fr.euphyllia.fidorial.server.network.connection.ClientConnection;
import fr.euphyllia.fidorial.server.network.protocol.packet.clientbound.play.ClientboundSetEntityMetadataPacket;
import fr.euphyllia.fidorial.server.world.ServerWorld;
import fr.fidorial.entity.EntityType;
import fr.fidorial.math.Location;
import fr.fidorial.world.ChunkPos;
import net.kyori.adventure.sound.Sound;

import java.util.UUID;

/**
 * An entity that only shows something to players: it never ticks, only its metadata changes.
 */
public abstract class AbstractDisplayedEntity extends AbstractEntity {

    protected AbstractDisplayedEntity(final int entityId, final UUID uuid, final EntityType type, final Location location) {
        super(entityId, uuid, type, location);
    }

    protected abstract ClientboundSetEntityMetadataPacket metadata();

    @Override
    public Sound.Source soundSource() {
        return Sound.Source.NEUTRAL;
    }

    @Override
    public void sendSpawnPackets(final ClientConnection connection) {
        super.sendSpawnPackets(connection);
        connection.send(metadata());
    }

    /** Tells the players seeing this entity, and the chunk that it has to be saved again. */
    protected final void changed() {
        if (isRemoved()) {
            return;
        }
        sendToTrackers(metadata());
        if (world() instanceof final ServerWorld world) {
            world.markEntitiesDirty(chunk().x(), chunk().z());
        }
    }

    @Override
    protected void onRemoved() {
        if (!(world() instanceof final ServerWorld world)) {
            return;
        }
        final ChunkPos chunk = chunk();
        server().workers().regionizer().runOrExecute(world.key(), chunk, () -> {
            world.discardEntity(this);
            server().entities().tracker().untrack(this);
        });
    }
}
