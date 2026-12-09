package fr.euphyllia.fidorial.server.update;

import com.google.common.base.Preconditions;

import java.time.Instant;

/**
 * The outcome of a look at the builds published on GitHub.
 */
public sealed interface UpdateCheck {

    /**
     * {@return when the check ended}
     */
    Instant at();

    /**
     * GitHub answered.
     *
     * @param at      when the check ended
     * @param updates what the server can update to
     */
    record Succeeded(Instant at, AvailableUpdates updates) implements UpdateCheck {
        public Succeeded {
            Preconditions.checkArgument(at != null, "The end of a check must not be null");
            Preconditions.checkArgument(updates != null, "The updates found by a check must not be null, use AvailableUpdates.NONE");
        }
    }

    /**
     * GitHub could not be reached, or gave an answer that could not be read.
     *
     * @param at     when the check ended
     * @param reason why, in English
     */
    record Failed(Instant at, String reason) implements UpdateCheck {
        public Failed {
            Preconditions.checkArgument(at != null, "The end of a check must not be null");
            Preconditions.checkArgument(reason != null, "The reason a check failed must not be null");
        }
    }
}
