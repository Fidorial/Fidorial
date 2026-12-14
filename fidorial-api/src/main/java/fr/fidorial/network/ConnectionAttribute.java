package fr.fidorial.network;

import com.google.common.base.Preconditions;
import net.kyori.adventure.key.Key;
import net.kyori.adventure.key.Keyed;

/**
 * The name and type of a value plugins attach to a {@link Connection}.
 *
 * <p>Two attributes with the same key and type designate the same value. Namespace the key with the
 * identifier of your plugin, so that attributes of different plugins never collide.</p>
 *
 * <pre>{@code
 * static final ConnectionAttribute<Session> SESSION =
 *         ConnectionAttribute.of(Key.key("myplugin", "session"), Session.class);
 * }</pre>
 *
 * @param key  the key of the attribute
 * @param type the type of its values
 * @param <T>  the type of its values
 * @since 0.1.0
 */
public record ConnectionAttribute<T>(Key key, Class<T> type) implements Keyed {

    /**
     * Checks the arguments.
     *
     * @throws IllegalArgumentException if {@code key} or {@code type} is null
     */
    public ConnectionAttribute {
        Preconditions.checkArgument(key != null, "The key of a connection attribute must not be null");
        Preconditions.checkArgument(type != null, "The type of a connection attribute must not be null");
    }

    /**
     * Creates an attribute.
     *
     * @param key  the key of the attribute
     * @param type the type of its values
     * @param <T>  the type of its values
     * @return the attribute
     * @throws IllegalArgumentException if {@code key} or {@code type} is null
     * @since 0.1.0
     */
    public static <T> ConnectionAttribute<T> of(final Key key, final Class<T> type) {
        return new ConnectionAttribute<>(key, type);
    }
}
