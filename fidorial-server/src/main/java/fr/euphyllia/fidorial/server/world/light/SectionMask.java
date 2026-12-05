package fr.euphyllia.fidorial.server.world.light;

import java.util.concurrent.atomic.AtomicLongArray;

/**
 * Sections of a chunk, one bit each, that light workers mark while another thread takes them.
 */
final class SectionMask {

    private final AtomicLongArray words;
    private final int sections;

    SectionMask(final int sections) {
        this.sections = sections;
        this.words = new AtomicLongArray(Math.max(1, (sections + 63) >> 6));
    }

    void mark(final int section) {
        final int word = section >> 6;
        final long bit = 1L << (section & 63);
        long current = words.get(word);
        while ((current & bit) == 0L) {
            final long witness = words.compareAndExchange(word, current, current | bit);
            if (witness == current) {
                return;
            }
            current = witness;
        }
    }

    /**
     * Marks the sections from {@code first} to {@code last} included, those outside the chunk left
     * out.
     */
    void markRange(final int first, final int last) {
        final int to = Math.min(sections - 1, last);
        for (int section = Math.max(0, first); section <= to; section++) {
            mark(section);
        }
    }

    void markAll() {
        markRange(0, sections - 1);
    }

    /**
     * Takes the marked sections, and unmarks them.
     *
     * @return one bit per marked section
     */
    long[] take() {
        final long[] taken = new long[words.length()];
        for (int i = 0; i < taken.length; i++) {
            taken[i] = words.getAndSet(i, 0L);
        }
        return taken;
    }
}
