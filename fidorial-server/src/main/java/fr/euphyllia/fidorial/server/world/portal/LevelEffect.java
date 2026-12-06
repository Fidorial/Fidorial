package fr.euphyllia.fidorial.server.world.portal;

import fr.euphyllia.fidorial.server.FidorialServer;
import fr.euphyllia.fidorial.server.entity.player.ServerPlayer;
import fr.euphyllia.fidorial.server.network.protocol.packet.clientbound.play.ClientboundLevelEventPacket;
import fr.euphyllia.fidorial.server.world.ServerWorld;
import fr.fidorial.math.BlockPosition;
import fr.fidorial.math.Location;
import fr.fidorial.math.Position;
import fr.fidorial.world.World;
import org.jspecify.annotations.Nullable;

import java.util.function.Predicate;

/**
 * A level event a portal plays: the sound and the particles a client knows by their number.
 *
 * @param event    the number of the event
 * @param data     what the event is given along with it
 * @param everyone whether, in a world, every player hears it wherever they are; {@code null} for
 *                 only the players around
 */
record LevelEffect(int event, int data, @Nullable Predicate<World> everyone) {

    /**
     * How far from an event a player hears it where it is: farther away, a global event is heard this
     * far from them in its direction.
     */
    private static final double GLOBAL_DISTANCE = 32.0;

    /**
     * Plays the event at a block: to the players around it, or to every player when it is global.
     */
    void play(final ServerWorld world, final BlockPosition position) {
        if (!FidorialServer.isInitialized()) {
            return;
        }
        if (everyone == null || !everyone.test(world)) {
            FidorialServer.getInstance().players().broadcastNear(world,
                    position.blockX() + 0.5, position.blockY() + 0.5, position.blockZ() + 0.5,
                    new ClientboundLevelEventPacket(event, position, data, false), null);
            return;
        }
        final double x = position.blockX() + 0.5;
        final double y = position.blockY() + 0.5;
        final double z = position.blockZ() + 0.5;
        for (final ServerPlayer player : FidorialServer.getInstance().players().online()) {
            final Location at = player.location();
            final BlockPosition heard;
            if (player.world() != world) {
                heard = Position.block(floor(at.x()), floor(at.y()), floor(at.z()));
            } else {
                final double dx = x - at.x();
                final double dy = y - at.y();
                final double dz = z - at.z();
                final double distance = Math.sqrt(dx * dx + dy * dy + dz * dz);
                if (distance < GLOBAL_DISTANCE) {
                    heard = position;
                } else {
                    final double scale = GLOBAL_DISTANCE / distance;
                    heard = Position.block(floor(at.x() + dx * scale), floor(at.y() + dy * scale), floor(at.z() + dz * scale));
                }
            }
            player.connection().send(new ClientboundLevelEventPacket(event, heard, data, true));
        }
    }

    /**
     * Plays the event to one player alone, wherever they are.
     */
    void playTo(final ServerPlayer player) {
        player.connection().send(new ClientboundLevelEventPacket(event, Position.block(0, 0, 0), data, false));
    }

    private static int floor(final double value) {
        return (int) Math.floor(value);
    }
}
