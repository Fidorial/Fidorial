package fr.euphyllia.fidorial.server.entity.mob;

import fr.euphyllia.fidorial.server.combat.CombatAttributes;
import fr.fidorial.attribute.AttributeModifier;
import net.kyori.adventure.key.Key;
import net.kyori.adventure.nbt.BinaryTag;
import net.kyori.adventure.nbt.CompoundBinaryTag;
import net.kyori.adventure.nbt.ListBinaryTag;
import org.jspecify.annotations.Nullable;

import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;

/**
 * An attribute of a mob as vanilla keeps it: a base value and the modifiers added to it, each with
 * its identifier, so that a mob saved here reads the same in vanilla and the other way round.
 *
 * <p>The value is vanilla's: the base plus the {@link Operation#ADD_VALUE added values}, plus that
 * sum times each {@link Operation#ADD_MULTIPLIED_BASE share of the base}, the whole multiplied by
 * one plus each {@link Operation#ADD_MULTIPLIED_TOTAL share of the total}.</p>
 */
public final class MobAttribute {

    private final Key id;
    private volatile double base;
    private volatile Map<Key, Modifier> modifiers = Map.of();

    /**
     * @param id   the identifier of the attribute, {@code minecraft:max_health} for instance
     * @param base its value without any modifier
     */
    public MobAttribute(final Key id, final double base) {
        this.id = id;
        this.base = base;
    }

    public Key id() {
        return id;
    }

    public double base() {
        return base;
    }

    public void setBase(final double base) {
        this.base = base;
    }

    /**
     * Adds a modifier, in place of the one with the same identifier if there is one.
     */
    public void put(final Key modifierId, final double amount, final Operation operation) {
        final Map<Key, Modifier> changed = new LinkedHashMap<>(modifiers);
        changed.put(modifierId, new Modifier(amount, operation));
        modifiers = Collections.unmodifiableMap(changed);
    }

    public void remove(final Key modifierId) {
        final Map<Key, Modifier> current = modifiers;
        if (!current.containsKey(modifierId)) {
            return;
        }
        final Map<Key, Modifier> changed = new LinkedHashMap<>(current);
        changed.remove(modifierId);
        modifiers = Collections.unmodifiableMap(changed);
    }

    /**
     * {@return the amount of a modifier, {@code 0} if the attribute does not have it}
     */
    public double amount(final Key modifierId) {
        final Modifier modifier = modifiers.get(modifierId);
        return modifier == null ? 0.0 : modifier.amount();
    }

    public boolean has(final Key modifierId) {
        return modifiers.containsKey(modifierId);
    }

    /**
     * {@return the value of the attribute, its modifiers applied}
     */
    public double value() {
        return CombatAttributes.apply(base, modifiers.values(), modifier -> modifier.operation().operation,
                Modifier::amount);
    }

    /**
     * Writes attributes as vanilla's {@code attributes} list.
     */
    public static void save(final CompoundBinaryTag.Builder tag, final MobAttribute... attributes) {
        final ListBinaryTag.Builder<BinaryTag> list = ListBinaryTag.builder();
        for (final MobAttribute attribute : attributes) {
            final CompoundBinaryTag.Builder entry = CompoundBinaryTag.builder();
            entry.putString("id", attribute.id.asString());
            entry.putDouble("base", attribute.base);
            final Map<Key, Modifier> modifiers = attribute.modifiers;
            if (!modifiers.isEmpty()) {
                final ListBinaryTag.Builder<BinaryTag> saved = ListBinaryTag.builder();
                modifiers.forEach((modifierId, modifier) -> saved.add(CompoundBinaryTag.builder()
                        .putString("id", modifierId.asString())
                        .putDouble("amount", modifier.amount())
                        .putString("operation", modifier.operation().savedName)
                        .build()));
                entry.put("modifiers", saved.build());
            }
            list.add(entry.build());
        }
        tag.put("attributes", list.build());
    }

    /**
     * Reads back, from vanilla's {@code attributes} list, those of the given attributes that were
     * saved; the others are left as they are.
     */
    public static void load(final CompoundBinaryTag tag, final MobAttribute... attributes) {
        for (final BinaryTag element : tag.getList("attributes")) {
            if (!(element instanceof final CompoundBinaryTag entry)) {
                continue;
            }
            final Key id = parse(entry.getString("id"));
            if (id == null) {
                continue;
            }
            for (final MobAttribute attribute : attributes) {
                if (attribute.id.equals(id)) {
                    attribute.read(entry);
                }
            }
        }
    }

    @SuppressWarnings("PatternValidation")
    private static @Nullable Key parse(final String raw) {
        return !raw.isEmpty() && Key.parseable(raw) ? Key.key(raw) : null;
    }

    @SuppressWarnings("NonAtomicVolatileUpdate") // only written by the owning region thread
    private void read(final CompoundBinaryTag entry) {
        base = entry.getDouble("base", base);
        final Map<Key, Modifier> read = new LinkedHashMap<>();
        for (final BinaryTag element : entry.getList("modifiers")) {
            if (!(element instanceof final CompoundBinaryTag saved)) {
                continue;
            }
            final Operation operation = Operation.bySavedName(saved.getString("operation"));
            final Key modifierId = parse(saved.getString("id"));
            if (operation != null && modifierId != null) {
                read.put(modifierId, new Modifier(saved.getDouble("amount"), operation));
            }
        }
        modifiers = Collections.unmodifiableMap(read);
    }

    /**
     * How a modifier changes the value of an attribute.
     */
    public enum Operation {
        ADD_VALUE("add_value", AttributeModifier.Operation.ADD_VALUE),
        ADD_MULTIPLIED_BASE("add_multiplied_base", AttributeModifier.Operation.ADD_MULTIPLIED_BASE),
        ADD_MULTIPLIED_TOTAL("add_multiplied_total", AttributeModifier.Operation.ADD_MULTIPLIED_TOTAL);

        private final String savedName;
        private final AttributeModifier.Operation operation;

        Operation(final String savedName, final AttributeModifier.Operation operation) {
            this.savedName = savedName;
            this.operation = operation;
        }

        /**
         * {@return the operation saved under a name, {@code null} for none}
         */
        public static @Nullable Operation bySavedName(final String name) {
            for (final Operation operation : values()) {
                if (operation.savedName.equals(name)) {
                    return operation;
                }
            }
            return null;
        }
    }

    private record Modifier(double amount, Operation operation) {
    }
}
