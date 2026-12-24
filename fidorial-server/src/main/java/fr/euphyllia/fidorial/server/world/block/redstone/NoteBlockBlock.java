package fr.euphyllia.fidorial.server.world.block.redstone;

import fr.euphyllia.fidorial.server.world.block.BlockEffects;
import fr.fidorial.entity.player.Player;
import fr.fidorial.math.BlockPosition;
import fr.fidorial.registry.RegistryKey;
import fr.fidorial.registry.TypedKey;
import fr.fidorial.registry.keys.BlockTypeKeys;
import fr.fidorial.registry.keys.GameEventKeys;
import fr.fidorial.sound.SoundEventDefinition;
import fr.fidorial.world.BlockFace;
import fr.fidorial.world.block.BlockData;
import fr.fidorial.world.block.BlockGetter;
import fr.fidorial.world.block.BlockPlaceContext;
import fr.fidorial.world.block.BlockProperties;
import fr.fidorial.world.block.data.type.NoteBlock;
import fr.fidorial.world.block.property.NoteInstrument;
import fr.fidorial.world.redstone.RedstoneWorld;
import net.kyori.adventure.sound.Sound;

import java.util.Locale;

/// The note block: it plays its note each time it gets a signal, or when a player uses it, which first raises
/// its pitch by a semitone.
///
/// It needs air above it, or a mob head, whose mob it then imitates whatever its pitch. The block under it
/// gives its instrument, as [NoteInstruments] tells.
///
/// Sources: [Note Block](https://minecraft.wiki/w/Note_Block), and what the client plays of it in
/// [Block actions](https://minecraft.wiki/w/Java_Edition_protocol/Block_actions).
public final class NoteBlockBlock extends PoweredBlock {

    public static final NoteBlockBlock INSTANCE = new NoteBlockBlock();

    private static final int NOTES = 25;
    private static final int SEMITONES_PER_OCTAVE = 12;
    private static final float VOLUME = 3.0f;

    private NoteBlockBlock() {
        super(BlockTypeKeys.NOTE_BLOCK);
    }

    @Override
    public BlockData placementState(final BlockPlaceContext context) {
        return withInstrument(context.world(), context.pos(), type().defaultData());
    }

    /// Raises the pitch by a semitone, from the highest back to the lowest, and plays it.
    @Override
    public boolean use(final Player player, final BlockPosition position, final BlockData data) {
        if (!(data instanceof final NoteBlock block)) {
            return false;
        }
        final RedstoneWorld world = redstone(player.world());
        final boolean tuned = mayBuild(player)
                && world.setBlock(position, block.withNote((block.getNote() + 1) % NOTES), RedstoneWorld.Update.NEIGHBORS);
        play(world, position);
        return tuned;
    }

    @Override
    void switched(final RedstoneWorld world, final BlockPosition position, final BlockData state, final boolean powered) {
        if (powered) {
            play(world, position);
        }
        world.setBlock(position, state.with(BlockProperties.POWERED, powered), RedstoneWorld.Update.NEIGHBORS);
    }

    /// Plays the note later in the game tick, unless something muffles it.
    private void play(final RedstoneWorld world, final BlockPosition position) {
        if (world.blockAt(position) instanceof final NoteBlock block && isHeard(world, position, block)) {
            world.blockEvent(position, key(), 0, 0);
            BlockEffects.gameEvent(world.world(), GameEventKeys.NOTE_BLOCK_PLAY, position);
        }
    }

    private static boolean isHeard(final BlockGetter world, final BlockPosition position, final NoteBlock block) {
        final NoteInstrument instrument = block.getInstrument();
        if (NoteInstruments.isHead(instrument)) {
            // the head of a player only has the voice it was given, which the server does not keep yet
            return instrument != NoteInstrument.CUSTOM_HEAD;
        }
        final BlockData above = world.blockAt(position.relative(BlockFace.UP));
        return above == null || above.isAir();
    }

    @Override
    public boolean triggerEvent(final RedstoneWorld world, final BlockPosition position, final BlockData state,
                                final int type, final int data) {
        if (!(state instanceof final NoteBlock block) || !isHeard(world, position, block)) {
            return false;
        }
        final NoteInstrument instrument = block.getInstrument();
        final float pitch = NoteInstruments.isHead(instrument)
                ? 1.0f
                : (float) Math.pow(2.0, (block.getNote() - SEMITONES_PER_OCTAVE) / (double) SEMITONES_PER_OCTAVE);
        BlockEffects.sound(world.world(), position, sound(instrument), Sound.Source.RECORD, VOLUME, pitch, null);
        return true;
    }

    private static TypedKey<SoundEventDefinition> sound(final NoteInstrument instrument) {
        final String name = switch (instrument) {
            case DRAGON -> "imitate.ender_dragon";
            case ZOMBIE, SKELETON, CREEPER, WITHER_SKELETON, PIGLIN -> "imitate." + instrument.name().toLowerCase(Locale.ROOT);
            default -> instrument.name().toLowerCase(Locale.ROOT);
        };
        return TypedKey.withRegistry(RegistryKey.SOUND_EVENT, "minecraft:block.note_block." + name);
    }

    @Override
    public BlockData updateShape(final RedstoneWorld world, final BlockPosition position, final BlockData state,
                                 final BlockFace direction, final BlockData neighbor) {
        return direction.isHorizontal() ? state : withInstrument(world, position, state);
    }

    private static BlockData withInstrument(final BlockGetter world, final BlockPosition position, final BlockData state) {
        if (!(state instanceof final NoteBlock block)) {
            return state;
        }
        return block.withInstrument(NoteInstruments.between(
                world.blockAt(position.relative(BlockFace.UP)), world.blockAt(position.relative(BlockFace.DOWN))));
    }
}
