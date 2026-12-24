package fr.euphyllia.fidorial.server.world.block;

import fr.euphyllia.fidorial.server.FidorialServer;
import fr.euphyllia.fidorial.server.network.protocol.packet.clientbound.play.ClientboundLevelEventPacket;
import fr.euphyllia.fidorial.server.network.protocol.packet.clientbound.play.ClientboundLevelParticlesPacket;
import fr.euphyllia.fidorial.server.network.protocol.packet.clientbound.play.ClientboundSoundPacket;
import fr.euphyllia.fidorial.server.network.protocol.packet.util.PositionData;
import fr.fidorial.entity.player.Player;
import fr.fidorial.math.BlockPosition;
import fr.fidorial.registry.TypedKey;
import fr.fidorial.registry.data.GameEvent;
import fr.fidorial.registry.data.ParticleType;
import fr.fidorial.registry.keys.GameEventKeys;
import fr.fidorial.sound.SoundEventDefinition;
import fr.fidorial.world.World;
import net.kyori.adventure.sound.Sound;
import org.jspecify.annotations.Nullable;

/// What players see and hear of a block acting: its sounds and its particles, from its middle.
public final class BlockEffects {

    private BlockEffects() {
        throw new UnsupportedOperationException("BlockEffects cannot be instantiated.");
    }

    /// Plays a sound to the players that can hear the block.
    ///
    /// @param world    the world of the block
    /// @param position where the block is
    /// @param sound    the sound
    /// @param source   the volume slider it follows
    /// @param volume   how loud it is
    /// @param pitch    how high it is, `1` for the sound as recorded
    /// @param except   the player whose client already played it, `null` for none
    public static void sound(final World world, final BlockPosition position, final TypedKey<SoundEventDefinition> sound,
                             final Sound.Source source, final float volume, final float pitch, final @Nullable Player except) {
        if (!FidorialServer.isInitialized()) {
            return;
        }
        final double x = position.blockX() + 0.5;
        final double y = position.blockY() + 0.5;
        final double z = position.blockZ() + 0.5;
        FidorialServer.getInstance().players().broadcastNear(world, x, y, z,
                new ClientboundSoundPacket(sound, source, new PositionData.Vec3D(x, y, z), volume, pitch), except);
    }

    /// Plays a sound of the [Sound.Source#BLOCK] source to the players that can hear the block.
    ///
    /// @param except the player whose client already played it, `null` for none
    public static void sound(final World world, final BlockPosition position, final TypedKey<SoundEventDefinition> sound,
                             final float volume, final float pitch, final @Nullable Player except) {
        sound(world, position, sound, Sound.Source.BLOCK, volume, pitch, except);
    }

    /// Plays a sound of the [Sound.Source#BLOCK] source to every player that can hear the block.
    public static void sound(final World world, final BlockPosition position, final TypedKey<SoundEventDefinition> sound,
                             final float volume, final float pitch) {
        sound(world, position, sound, volume, pitch, null);
    }

    /// Sends a level event, what the client shows and plays by itself, to the players that can see the block.
    ///
    /// @param world    the world of the block
    /// @param event    what happened
    /// @param position where the block is
    /// @param data     the value going with it
    public static void levelEvent(final World world, final int event, final BlockPosition position, final int data) {
        if (!FidorialServer.isInitialized()) {
            return;
        }
        FidorialServer.getInstance().players().broadcastNear(world,
                position.blockX() + 0.5, position.blockY() + 0.5, position.blockZ() + 0.5,
                new ClientboundLevelEventPacket(event, position, data, false), null);
    }

    /// Shows particles spread at random around a point of the block.
    ///
    /// @param world    the world of the block
    /// @param position where the block is
    /// @param particle the particles
    /// @param height   how high above the bottom of the block they show
    /// @param spread   how far from the point they show at most, on each axis
    /// @param count    how many show
    public static void particles(final World world, final BlockPosition position, final TypedKey<ParticleType> particle,
                                 final double height, final float spread, final int count) {
        if (!FidorialServer.isInitialized()) {
            return;
        }
        final double x = position.blockX() + 0.5;
        final double y = position.blockY() + height;
        final double z = position.blockZ() + 0.5;
        FidorialServer.getInstance().players().broadcastNear(world, x, y, z,
                new ClientboundLevelParticlesPacket(particle, x, y, z, spread, spread, spread, 0.0f, count), null);
    }

    /// Emits the game event of a block turning on or off.
    public static void activated(final World world, final BlockPosition position, final boolean on) {
        gameEvent(world, on ? GameEventKeys.BLOCK_ACTIVATE : GameEventKeys.BLOCK_DEACTIVATE, position);
    }

    /// Emits a game event from the block, for the debug renderers following them.
    public static void gameEvent(final World world, final TypedKey<GameEvent> event, final BlockPosition position) {
        if (FidorialServer.isInitialized()) {
            FidorialServer.getInstance().debug().gameEvents().emit(world, event, position);
        }
    }
}
