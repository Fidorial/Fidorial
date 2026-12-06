package fr.fidorial.storage.player;

import fr.fidorial.entity.GameMode;
import fr.fidorial.entity.player.PlayerAbilities;
import fr.fidorial.math.Location;
import fr.fidorial.service.ServiceRegistry;
import org.jspecify.annotations.Nullable;

import java.io.IOException;
import java.util.UUID;

/**
 * Persistence backend for the game mode, abilities, respawn point, last position, experience and credits
 * of players.
 *
 * <p>The server registers a default implementation as a {@linkplain ServiceRegistry
 * service}; plugins may replace it, for instance to store players in a database.</p>
 *
 * @since 0.1.0
 */
public interface PlayerDataStorage {

    /**
     * Loads the data of a player.
     *
     * @param uuid the player identity
     * @return the saved data, or default data if none was saved
     * @throws IOException if the data cannot be read
     * @since 0.1.0
     */
    PlayerData load(UUID uuid) throws IOException;

    /**
     * Saves the data of a player.
     *
     * @param uuid the player identity
     * @param data the data to save
     * @throws IOException if the data cannot be written
     * @since 0.1.0
     */
    void save(UUID uuid, PlayerData data) throws IOException;

    /**
     * Checks whether saved data exists for an identity, without loading it.
     *
     * @param uuid the player identity
     * @return {@code true} if data has been saved for that identity
     * @throws IOException if the check fails
     * @since 0.1.0
     */
    default boolean exists(final UUID uuid) throws IOException {
        return true;
    }

    /**
     * The persisted state of a player.
     *
     * @param gameMode        the mode the player left in
     * @param abilities       the player's movement abilities
     * @param respawnLocation the position the player respawns at, or {@code null} for the world spawn
     * @param lastLocation    the position the player was last at, or {@code null} if never saved
     * @param experience      the experience of the player
     * @param seenCredits     whether the player watched the credits
     * @since 0.1.0
     */
    record PlayerData(
            GameMode gameMode,
            PlayerAbilities abilities,
            @Nullable Location respawnLocation,
            @Nullable Location lastLocation,
            Experience experience,
            boolean seenCredits
    ) {
    }

    /**
     * The experience of a player.
     *
     * @param level    the experience level
     * @param progress how far towards the next level, from {@code 0} to {@code 1} excluded
     * @param total    every experience point gained since the player last lost their experience
     * @since 0.1.0
     */
    record Experience(int level, float progress, int total) {

        /**
         * No experience at all: what a new player has.
         *
         * @since 0.1.0
         */
        public static final Experience NONE = new Experience(0, 0f, 0);
    }
}
