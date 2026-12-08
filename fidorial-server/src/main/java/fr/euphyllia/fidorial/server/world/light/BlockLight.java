package fr.euphyllia.fidorial.server.world.light;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import fr.euphyllia.fidorial.server.registry.data.BlockStateIds;
import fr.euphyllia.fidorial.server.registry.data.BlockStateLightProperties;
import fr.fidorial.registry.RegistryKey;
import fr.fidorial.registry.TypedKey;
import fr.fidorial.world.block.BlockData;
import fr.fidorial.world.block.BlockRegistry;
import fr.fidorial.world.block.BlockType;
import net.kyori.adventure.text.logger.slf4j.ComponentLogger;

import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.Reader;
import java.io.UncheckedIOException;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;
import java.util.Map;

/**
 *
 * <p>A state the dataset does not know, such as one a plugin adds, or any state before
 * {@link #bootstrap} or without the dataset, gets the light of the default state of its block, from
 * {@link BlockStateLightProperties}.</p>
 */
public final class BlockLight {

    public static final String RESOURCE = "/fidorial-data/block_light.json";

    private static final ComponentLogger LOGGER = ComponentLogger.logger(BlockLight.class);

    /**
     * Not in the dataset.
     */
    private static final byte UNKNOWN = -1;

    private static volatile Levels levels = new Levels(new byte[0], new byte[0]);
    private static volatile boolean bootstrapped;

    private BlockLight() {
        throw new UnsupportedOperationException("BlockLight cannot be instantiated.");
    }

    /**
     * Reads the bundled dataset. Without it, every state gets the light of the default state of its
     * block.
     *
     * @param registry the block registry, with every vanilla block registered
     */
    public static void bootstrap(final BlockRegistry registry) {
        try (final InputStream input = BlockLight.class.getResourceAsStream(RESOURCE)) {
            if (input == null) {
                LOGGER.warn("Missing resource {}: every block state will get the light of its default state. "
                        + "Run ':fidorial-server:generateBlockLight'.", RESOURCE);
            } else {
                levels = load(new InputStreamReader(input, StandardCharsets.UTF_8), registry);
            }
        } catch (final IOException exception) {
            throw new UncheckedIOException("Failed to load " + RESOURCE, exception);
        }
        bootstrapped = true;
    }

    /**
     * {@return whether {@link #bootstrap} ran: until then, every state gets the light of the default
     * state of its block, which is not worth caching}
     */
    public static boolean bootstrapped() {
        return bootstrapped;
    }

    static Levels load(final Reader reader, final BlockRegistry registry) {
        final byte[] emission = new byte[BlockStateIds.STATE_COUNT];
        final byte[] opacity = new byte[BlockStateIds.STATE_COUNT];
        Arrays.fill(emission, UNKNOWN);
        Arrays.fill(opacity, UNKNOWN);

        final JsonObject blocks = JsonParser.parseReader(reader).getAsJsonObject().getAsJsonObject("blocks");
        int read = 0;
        for (final Map.Entry<String, JsonElement> entry : blocks.entrySet()) {
            final BlockType type = registry.type(TypedKey.withRegistry(RegistryKey.BLOCK, entry.getKey())).orElse(null);
            if (type == null) {
                continue;
            }
            final int[] ids = new int[type.stateCount()];
            int first = Integer.MAX_VALUE;
            for (int ordinal = 0; ordinal < ids.length; ordinal++) {
                ids[ordinal] = type.stateAt(ordinal).networkId();
                first = Math.min(first, ids[ordinal]);
            }
            final JsonObject light = entry.getValue().getAsJsonObject();
            final JsonElement emissions = light.get("emission");
            final JsonElement opacities = light.get("opacity");
            for (final int id : ids) {
                if (id < 0 || id >= emission.length) {
                    continue;
                }
                // the dataset lists the states in network order
                emission[id] = level(emissions, id - first);
                opacity[id] = level(opacities, id - first);
            }
            read++;
        }
        LOGGER.debug("Read the light of {} blocks", read);
        return new Levels(emission, opacity);
    }

    private static byte level(final JsonElement levels, final int ordinal) {
        if (!levels.isJsonArray()) {
            return levels.getAsByte();
        }
        return ordinal < levels.getAsJsonArray().size() ? levels.getAsJsonArray().get(ordinal).getAsByte() : UNKNOWN;
    }

    /**
     * {@return the light level a state emits, from {@code 0} to {@code 15}}
     */
    public static int emission(final BlockData data) {
        final int level = find(levels.emission(), data);
        return level != UNKNOWN ? level : BlockStateLightProperties.emission(data.key());
    }

    /**
     * {@return how much light a state stops, from {@code 0} (transparent) to {@code 15} (opaque)}
     */
    public static int opacity(final BlockData data) {
        final int level = find(levels.opacity(), data);
        return level != UNKNOWN ? level : BlockStateLightProperties.opacity(data.key());
    }

    private static int find(final byte[] levels, final BlockData data) {
        final int id = data.networkId();
        return id >= 0 && id < levels.length ? levels[id] : UNKNOWN;
    }

    record Levels(byte[] emission, byte[] opacity) {
    }
}
