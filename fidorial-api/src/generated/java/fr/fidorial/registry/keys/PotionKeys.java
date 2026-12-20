package fr.fidorial.registry.keys;

import fr.fidorial.annotation.MinecraftData;
import fr.fidorial.registry.RegistryKey;
import fr.fidorial.registry.TypedKey;
import fr.fidorial.registry.data.Potion;
import java.util.List;
import java.util.stream.Stream;
import net.kyori.adventure.key.KeyPattern;

/// Typed keys for entries in the `minecraft:potion` registry.
@MinecraftData
public final class PotionKeys {
    /// Key for `minecraft:awkward`.
    public static final TypedKey<Potion> AWKWARD = create("awkward");

    /// Key for `minecraft:fire_resistance`.
    public static final TypedKey<Potion> FIRE_RESISTANCE = create("fire_resistance");

    /// Key for `minecraft:freezing`.
    public static final TypedKey<Potion> FREEZING = create("freezing");

    /// Key for `minecraft:harming`.
    public static final TypedKey<Potion> HARMING = create("harming");

    /// Key for `minecraft:healing`.
    public static final TypedKey<Potion> HEALING = create("healing");

    /// Key for `minecraft:infested`.
    public static final TypedKey<Potion> INFESTED = create("infested");

    /// Key for `minecraft:invisibility`.
    public static final TypedKey<Potion> INVISIBILITY = create("invisibility");

    /// Key for `minecraft:leaping`.
    public static final TypedKey<Potion> LEAPING = create("leaping");

    /// Key for `minecraft:long_fire_resistance`.
    public static final TypedKey<Potion> LONG_FIRE_RESISTANCE = create("long_fire_resistance");

    /// Key for `minecraft:long_freezing`.
    public static final TypedKey<Potion> LONG_FREEZING = create("long_freezing");

    /// Key for `minecraft:long_invisibility`.
    public static final TypedKey<Potion> LONG_INVISIBILITY = create("long_invisibility");

    /// Key for `minecraft:long_leaping`.
    public static final TypedKey<Potion> LONG_LEAPING = create("long_leaping");

    /// Key for `minecraft:long_night_vision`.
    public static final TypedKey<Potion> LONG_NIGHT_VISION = create("long_night_vision");

    /// Key for `minecraft:long_poison`.
    public static final TypedKey<Potion> LONG_POISON = create("long_poison");

    /// Key for `minecraft:long_regeneration`.
    public static final TypedKey<Potion> LONG_REGENERATION = create("long_regeneration");

    /// Key for `minecraft:long_slow_falling`.
    public static final TypedKey<Potion> LONG_SLOW_FALLING = create("long_slow_falling");

    /// Key for `minecraft:long_slowness`.
    public static final TypedKey<Potion> LONG_SLOWNESS = create("long_slowness");

    /// Key for `minecraft:long_strength`.
    public static final TypedKey<Potion> LONG_STRENGTH = create("long_strength");

    /// Key for `minecraft:long_swiftness`.
    public static final TypedKey<Potion> LONG_SWIFTNESS = create("long_swiftness");

    /// Key for `minecraft:long_turtle_master`.
    public static final TypedKey<Potion> LONG_TURTLE_MASTER = create("long_turtle_master");

    /// Key for `minecraft:long_water_breathing`.
    public static final TypedKey<Potion> LONG_WATER_BREATHING = create("long_water_breathing");

    /// Key for `minecraft:long_weakness`.
    public static final TypedKey<Potion> LONG_WEAKNESS = create("long_weakness");

    /// Key for `minecraft:luck`.
    public static final TypedKey<Potion> LUCK = create("luck");

    /// Key for `minecraft:mundane`.
    public static final TypedKey<Potion> MUNDANE = create("mundane");

    /// Key for `minecraft:night_vision`.
    public static final TypedKey<Potion> NIGHT_VISION = create("night_vision");

    /// Key for `minecraft:oozing`.
    public static final TypedKey<Potion> OOZING = create("oozing");

    /// Key for `minecraft:poison`.
    public static final TypedKey<Potion> POISON = create("poison");

    /// Key for `minecraft:regeneration`.
    public static final TypedKey<Potion> REGENERATION = create("regeneration");

    /// Key for `minecraft:slow_falling`.
    public static final TypedKey<Potion> SLOW_FALLING = create("slow_falling");

    /// Key for `minecraft:slowness`.
    public static final TypedKey<Potion> SLOWNESS = create("slowness");

    /// Key for `minecraft:strength`.
    public static final TypedKey<Potion> STRENGTH = create("strength");

    /// Key for `minecraft:strong_harming`.
    public static final TypedKey<Potion> STRONG_HARMING = create("strong_harming");

    /// Key for `minecraft:strong_healing`.
    public static final TypedKey<Potion> STRONG_HEALING = create("strong_healing");

    /// Key for `minecraft:strong_leaping`.
    public static final TypedKey<Potion> STRONG_LEAPING = create("strong_leaping");

    /// Key for `minecraft:strong_poison`.
    public static final TypedKey<Potion> STRONG_POISON = create("strong_poison");

    /// Key for `minecraft:strong_regeneration`.
    public static final TypedKey<Potion> STRONG_REGENERATION = create("strong_regeneration");

    /// Key for `minecraft:strong_slowness`.
    public static final TypedKey<Potion> STRONG_SLOWNESS = create("strong_slowness");

    /// Key for `minecraft:strong_strength`.
    public static final TypedKey<Potion> STRONG_STRENGTH = create("strong_strength");

    /// Key for `minecraft:strong_swiftness`.
    public static final TypedKey<Potion> STRONG_SWIFTNESS = create("strong_swiftness");

    /// Key for `minecraft:strong_turtle_master`.
    public static final TypedKey<Potion> STRONG_TURTLE_MASTER = create("strong_turtle_master");

    /// Key for `minecraft:swiftness`.
    public static final TypedKey<Potion> SWIFTNESS = create("swiftness");

    /// Key for `minecraft:thick`.
    public static final TypedKey<Potion> THICK = create("thick");

    /// Key for `minecraft:turtle_master`.
    public static final TypedKey<Potion> TURTLE_MASTER = create("turtle_master");

    /// Key for `minecraft:water`.
    public static final TypedKey<Potion> WATER = create("water");

    /// Key for `minecraft:water_breathing`.
    public static final TypedKey<Potion> WATER_BREATHING = create("water_breathing");

    /// Key for `minecraft:weakness`.
    public static final TypedKey<Potion> WEAKNESS = create("weakness");

    /// Key for `minecraft:weaving`.
    public static final TypedKey<Potion> WEAVING = create("weaving");

    /// Key for `minecraft:wind_charged`.
    public static final TypedKey<Potion> WIND_CHARGED = create("wind_charged");

    private static final List<TypedKey<Potion>> VALUES = List.of(
        AWKWARD,
        FIRE_RESISTANCE,
        FREEZING,
        HARMING,
        HEALING,
        INFESTED,
        INVISIBILITY,
        LEAPING,
        LONG_FIRE_RESISTANCE,
        LONG_FREEZING,
        LONG_INVISIBILITY,
        LONG_LEAPING,
        LONG_NIGHT_VISION,
        LONG_POISON,
        LONG_REGENERATION,
        LONG_SLOW_FALLING,
        LONG_SLOWNESS,
        LONG_STRENGTH,
        LONG_SWIFTNESS,
        LONG_TURTLE_MASTER,
        LONG_WATER_BREATHING,
        LONG_WEAKNESS,
        LUCK,
        MUNDANE,
        NIGHT_VISION,
        OOZING,
        POISON,
        REGENERATION,
        SLOW_FALLING,
        SLOWNESS,
        STRENGTH,
        STRONG_HARMING,
        STRONG_HEALING,
        STRONG_LEAPING,
        STRONG_POISON,
        STRONG_REGENERATION,
        STRONG_SLOWNESS,
        STRONG_STRENGTH,
        STRONG_SWIFTNESS,
        STRONG_TURTLE_MASTER,
        SWIFTNESS,
        THICK,
        TURTLE_MASTER,
        WATER,
        WATER_BREATHING,
        WEAKNESS,
        WEAVING,
        WIND_CHARGED
    );

    private PotionKeys() {
        throw new UnsupportedOperationException("PotionKeys cannot be instantiated.");
    }

    private static TypedKey<Potion> create(@KeyPattern final String value) {
        return TypedKey.withRegistry(RegistryKey.POTION, value);
    }

    /// Returns a stream containing all keys declared by this class.
    ///
    /// @return a stream of registry keys
    public static Stream<TypedKey<Potion>> values() {
        return VALUES.stream();
    }
}
