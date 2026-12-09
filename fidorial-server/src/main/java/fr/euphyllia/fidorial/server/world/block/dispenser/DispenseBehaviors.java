package fr.euphyllia.fidorial.server.world.block.dispenser;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import fr.euphyllia.fidorial.server.FidorialServer;
import fr.fidorial.item.ItemStack;
import fr.fidorial.item.data.DataComponentTypes;
import fr.fidorial.registry.RegistryKey;
import fr.fidorial.registry.TypedKey;
import fr.fidorial.registry.data.DispenseBehavior;
import fr.fidorial.registry.data.Item;
import fr.fidorial.registry.keys.DispenseBehaviorKeys;
import net.kyori.adventure.key.Key;
import net.kyori.adventure.text.logger.slf4j.ComponentLogger;
import org.jspecify.annotations.Nullable;

import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.Reader;
import java.io.UncheckedIOException;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;

/**
 * What a dispenser does with an item: the {@code minecraft:dispense_behavior} the item names, read
 * from the {@code minecraft:dispense_behavior} registry as a list of {@linkplain DispenseAction
 * actions} tried in order.
 *
 * <p>A stack names a behaviour with its {@code minecraft:dispense_behavior} component; failing
 * that, its item names the one the {@code item_dispense.json} dataset written by the
 * {@code generateItemDispense} task gives it. A dropper ignores both and follows the
 * {@code minecraft:dropper} behaviour.</p>
 *
 * <p>The actions of an entry are read once, then again whenever its definition in the registry is
 * replaced.</p>
 */
public final class DispenseBehaviors {

    public static final String RESOURCE = "/fidorial-data/item_dispense.json";

    private static final ComponentLogger LOGGER = ComponentLogger.logger(DispenseBehaviors.class);

    private static final ItemBehaviours NO_DATASET = new ItemBehaviours(DispenseBehaviorKeys.DEFAULT, Map.of());

    private static volatile ItemBehaviours items = NO_DATASET;

    /**
     * The actions read out of each entry, with the definition they were read from.
     */
    private static final Map<Key, Parsed> PARSED = new ConcurrentHashMap<>();

    private DispenseBehaviors() {
        throw new UnsupportedOperationException("DispenseBehaviors cannot be instantiated.");
    }

    /**
     * Reads the bundled dataset. Without it, every item follows the {@code minecraft:default}
     * behaviour.
     */
    public static void bootstrap() {
        try (final InputStream input = DispenseBehaviors.class.getResourceAsStream(RESOURCE)) {
            if (input == null) {
                LOGGER.warn("Missing resource {}: dispensers will drop every item. "
                        + "Run ':fidorial-server:generateItemDispense'.", RESOURCE);
                return;
            }
            items = load(new InputStreamReader(input, StandardCharsets.UTF_8));
        } catch (final IOException exception) {
            throw new UncheckedIOException("Failed to load " + RESOURCE, exception);
        }
    }

    static ItemBehaviours load(final Reader reader) {
        final JsonObject root = JsonParser.parseReader(reader).getAsJsonObject();
        final JsonElement declared = root.get("default");
        final TypedKey<DispenseBehavior> common = declared != null && declared.isJsonPrimitive()
                ? behaviour(declared.getAsString())
                : DispenseBehaviorKeys.DEFAULT;
        final Map<TypedKey<Item>, @Nullable TypedKey<DispenseBehavior>> loaded = new HashMap<>();
        if (root.get("items") instanceof final JsonObject entries) {
            for (final Map.Entry<String, JsonElement> entry : entries.entrySet()) {
                try {
                    loaded.put(TypedKey.withRegistry(RegistryKey.ITEM, entry.getKey()),
                            entry.getValue().isJsonNull() ? null : behaviour(entry.getValue().getAsString()));
                } catch (final RuntimeException exception) {
                    LOGGER.warn("Skipping the dispense behaviour of {}: {}", entry.getKey(), exception.getMessage());
                }
            }
        }
        LOGGER.debug("Read the dispense behaviour of {} items, the others following {}", loaded.size(), common);
        return new ItemBehaviours(common, loaded);
    }

    private static TypedKey<DispenseBehavior> behaviour(final String key) {
        return TypedKey.withRegistry(RegistryKey.DISPENSE_BEHAVIOR, Key.key(key));
    }

    /**
     * {@return the behaviour a dispenser follows for a stack, empty when it names none}: the one its
     * {@code minecraft:dispense_behavior} component names, the one of its item otherwise
     *
     * @param stack the stack
     */
    public static Optional<TypedKey<DispenseBehavior>> behaviourOf(final ItemStack stack) {
        if (stack.isEmpty() || stack.components().isRemoved(DataComponentTypes.DISPENSE_BEHAVIOR)) {
            return Optional.empty();
        }
        final Key patched = stack.get(DataComponentTypes.DISPENSE_BEHAVIOR);
        if (patched != null) {
            return Optional.of(TypedKey.withRegistry(RegistryKey.DISPENSE_BEHAVIOR, patched));
        }
        return Optional.ofNullable(items.of(stack.id()));
    }

    /**
     * {@return the actions a block tries, in order, to dispense a stack}: those of the
     * {@code minecraft:dropper} behaviour for a dropper, those of the behaviour of the stack for a
     * dispenser; none when the stack names no behaviour, or one the registry does not have
     */
    static List<DispenseAction> actions(final DispenserBlock block, final ItemStack stack) {
        if (block.isDropper()) {
            return actions(DispenseBehaviorKeys.DROPPER);
        }
        return behaviourOf(stack).map(DispenseBehaviors::actions).orElse(List.of());
    }

    /**
     * {@return the actions of an entry of the {@code minecraft:dispense_behavior} registry, none
     * when the registry does not have it}
     */
    static List<DispenseAction> actions(final TypedKey<DispenseBehavior> behaviour) {
        if (!FidorialServer.isInitialized()) {
            return List.of();
        }
        final JsonElement definition = FidorialServer.getInstance().registries()
                .registry(RegistryKey.DISPENSE_BEHAVIOR).data(behaviour);
        if (definition == null) {
            LOGGER.debug("No dispense behaviour {}: nothing is dispensed", behaviour);
            return List.of();
        }
        final Parsed cached = PARSED.get(behaviour.key());
        if (cached != null && cached.definition() == definition) {
            return cached.actions();
        }
        final Parsed parsed = new Parsed(definition, parse(behaviour, definition));
        PARSED.put(behaviour.key(), parsed);
        return parsed.actions();
    }

    /**
     * Reads the actions of a behaviour, leaving out those that cannot be read.
     */
    private static List<DispenseAction> parse(final TypedKey<DispenseBehavior> behaviour, final JsonElement definition) {
        if (!definition.isJsonArray()) {
            LOGGER.warn("The dispense behaviour {} is not a list of actions: {}", behaviour, definition);
            return List.of();
        }
        final List<DispenseAction> actions = new ArrayList<>();
        for (final JsonElement action : definition.getAsJsonArray()) {
            try {
                if (!action.isJsonObject()) {
                    throw new IllegalArgumentException("not an object");
                }
                actions.add(DispenseActions.parse(action.getAsJsonObject()));
            } catch (final RuntimeException exception) {
                LOGGER.warn("Skipping an action of the dispense behaviour {} that could not be read: {} ({})",
                        behaviour, action, exception.getMessage());
            }
        }
        return List.copyOf(actions);
    }

    /**
     * The behaviour of every item, from the dataset.
     *
     * @param common the behaviour of the items the dataset does not list
     * @param items  the behaviour of the other items, {@code null} for an item that has none
     */
    record ItemBehaviours(TypedKey<DispenseBehavior> common, Map<TypedKey<Item>, @Nullable TypedKey<DispenseBehavior>> items) {

        ItemBehaviours {
            // may map an item to null, which Map.copyOf refuses
            items = Collections.unmodifiableMap(new HashMap<>(items));
        }

        @Nullable TypedKey<DispenseBehavior> of(final TypedKey<Item> item) {
            return items.containsKey(item) ? items.get(item) : common;
        }
    }

    /**
     * The actions read out of a definition.
     */
    private record Parsed(JsonElement definition, List<DispenseAction> actions) {
    }
}
