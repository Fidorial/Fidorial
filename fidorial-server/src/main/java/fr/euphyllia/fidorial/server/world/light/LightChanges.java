package fr.euphyllia.fidorial.server.world.light;

/**
 * The sections of a chunk whose light changed since the last light update sent for it, counted
 * from the bottom of the world. A light update carries only those: the client keeps the light it
 * has for the others.
 */
public final class LightChanges {

    private final long[] sky;
    private final long[] block;

    LightChanges(final long[] sky, final long[] block) {
        this.sky = sky;
        this.block = block;
    }

    public boolean skyChanged(final int section) {
        return isSet(sky, section);
    }

    public boolean blockChanged(final int section) {
        return isSet(block, section);
    }

    /**
     * Tells whether nothing is to be sent.
     *
     * @param hasSkylight whether the dimension has sky light: without it, sky light is never sent
     * @return whether no section changed
     */
    public boolean isEmpty(final boolean hasSkylight) {
        return (!hasSkylight || isEmpty(sky)) && isEmpty(block);
    }

    private static boolean isSet(final long[] words, final int section) {
        final int word = section >> 6;
        return section >= 0 && word < words.length && (words[word] & (1L << (section & 63))) != 0L;
    }

    private static boolean isEmpty(final long[] words) {
        for (final long word : words) {
            if (word != 0L) {
                return false;
            }
        }
        return true;
    }
}
