package fr.fidorial.registry.keys;

import fr.fidorial.annotation.MinecraftData;
import fr.fidorial.registry.RegistryKey;
import fr.fidorial.registry.TypedKey;
import fr.fidorial.registry.data.MobEffect;
import java.util.List;
import java.util.stream.Stream;
import net.kyori.adventure.key.KeyPattern;

/// Typed keys for entries in the `minecraft:mob_effect` registry.
@MinecraftData
public final class MobEffectKeys {
    /// Key for `minecraft:absorption`.
    public static final TypedKey<MobEffect> ABSORPTION = create("absorption");

    /// Key for `minecraft:bad_omen`.
    public static final TypedKey<MobEffect> BAD_OMEN = create("bad_omen");

    /// Key for `minecraft:blindness`.
    public static final TypedKey<MobEffect> BLINDNESS = create("blindness");

    /// Key for `minecraft:breath_of_the_nautilus`.
    public static final TypedKey<MobEffect> BREATH_OF_THE_NAUTILUS = create("breath_of_the_nautilus");

    /// Key for `minecraft:conduit_power`.
    public static final TypedKey<MobEffect> CONDUIT_POWER = create("conduit_power");

    /// Key for `minecraft:darkness`.
    public static final TypedKey<MobEffect> DARKNESS = create("darkness");

    /// Key for `minecraft:dolphins_grace`.
    public static final TypedKey<MobEffect> DOLPHINS_GRACE = create("dolphins_grace");

    /// Key for `minecraft:fire_resistance`.
    public static final TypedKey<MobEffect> FIRE_RESISTANCE = create("fire_resistance");

    /// Key for `minecraft:freezing`.
    public static final TypedKey<MobEffect> FREEZING = create("freezing");

    /// Key for `minecraft:glowing`.
    public static final TypedKey<MobEffect> GLOWING = create("glowing");

    /// Key for `minecraft:haste`.
    public static final TypedKey<MobEffect> HASTE = create("haste");

    /// Key for `minecraft:health_boost`.
    public static final TypedKey<MobEffect> HEALTH_BOOST = create("health_boost");

    /// Key for `minecraft:hero_of_the_village`.
    public static final TypedKey<MobEffect> HERO_OF_THE_VILLAGE = create("hero_of_the_village");

    /// Key for `minecraft:hunger`.
    public static final TypedKey<MobEffect> HUNGER = create("hunger");

    /// Key for `minecraft:infested`.
    public static final TypedKey<MobEffect> INFESTED = create("infested");

    /// Key for `minecraft:instant_damage`.
    public static final TypedKey<MobEffect> INSTANT_DAMAGE = create("instant_damage");

    /// Key for `minecraft:instant_health`.
    public static final TypedKey<MobEffect> INSTANT_HEALTH = create("instant_health");

    /// Key for `minecraft:invisibility`.
    public static final TypedKey<MobEffect> INVISIBILITY = create("invisibility");

    /// Key for `minecraft:jump_boost`.
    public static final TypedKey<MobEffect> JUMP_BOOST = create("jump_boost");

    /// Key for `minecraft:levitation`.
    public static final TypedKey<MobEffect> LEVITATION = create("levitation");

    /// Key for `minecraft:luck`.
    public static final TypedKey<MobEffect> LUCK = create("luck");

    /// Key for `minecraft:mining_fatigue`.
    public static final TypedKey<MobEffect> MINING_FATIGUE = create("mining_fatigue");

    /// Key for `minecraft:nausea`.
    public static final TypedKey<MobEffect> NAUSEA = create("nausea");

    /// Key for `minecraft:night_vision`.
    public static final TypedKey<MobEffect> NIGHT_VISION = create("night_vision");

    /// Key for `minecraft:oozing`.
    public static final TypedKey<MobEffect> OOZING = create("oozing");

    /// Key for `minecraft:poison`.
    public static final TypedKey<MobEffect> POISON = create("poison");

    /// Key for `minecraft:raid_omen`.
    public static final TypedKey<MobEffect> RAID_OMEN = create("raid_omen");

    /// Key for `minecraft:regeneration`.
    public static final TypedKey<MobEffect> REGENERATION = create("regeneration");

    /// Key for `minecraft:resistance`.
    public static final TypedKey<MobEffect> RESISTANCE = create("resistance");

    /// Key for `minecraft:saturation`.
    public static final TypedKey<MobEffect> SATURATION = create("saturation");

    /// Key for `minecraft:slow_falling`.
    public static final TypedKey<MobEffect> SLOW_FALLING = create("slow_falling");

    /// Key for `minecraft:slowness`.
    public static final TypedKey<MobEffect> SLOWNESS = create("slowness");

    /// Key for `minecraft:speed`.
    public static final TypedKey<MobEffect> SPEED = create("speed");

    /// Key for `minecraft:strength`.
    public static final TypedKey<MobEffect> STRENGTH = create("strength");

    /// Key for `minecraft:trial_omen`.
    public static final TypedKey<MobEffect> TRIAL_OMEN = create("trial_omen");

    /// Key for `minecraft:unluck`.
    public static final TypedKey<MobEffect> UNLUCK = create("unluck");

    /// Key for `minecraft:water_breathing`.
    public static final TypedKey<MobEffect> WATER_BREATHING = create("water_breathing");

    /// Key for `minecraft:weakness`.
    public static final TypedKey<MobEffect> WEAKNESS = create("weakness");

    /// Key for `minecraft:weaving`.
    public static final TypedKey<MobEffect> WEAVING = create("weaving");

    /// Key for `minecraft:wind_charged`.
    public static final TypedKey<MobEffect> WIND_CHARGED = create("wind_charged");

    /// Key for `minecraft:wither`.
    public static final TypedKey<MobEffect> WITHER = create("wither");

    private static final List<TypedKey<MobEffect>> VALUES = List.of(
        ABSORPTION,
        BAD_OMEN,
        BLINDNESS,
        BREATH_OF_THE_NAUTILUS,
        CONDUIT_POWER,
        DARKNESS,
        DOLPHINS_GRACE,
        FIRE_RESISTANCE,
        FREEZING,
        GLOWING,
        HASTE,
        HEALTH_BOOST,
        HERO_OF_THE_VILLAGE,
        HUNGER,
        INFESTED,
        INSTANT_DAMAGE,
        INSTANT_HEALTH,
        INVISIBILITY,
        JUMP_BOOST,
        LEVITATION,
        LUCK,
        MINING_FATIGUE,
        NAUSEA,
        NIGHT_VISION,
        OOZING,
        POISON,
        RAID_OMEN,
        REGENERATION,
        RESISTANCE,
        SATURATION,
        SLOW_FALLING,
        SLOWNESS,
        SPEED,
        STRENGTH,
        TRIAL_OMEN,
        UNLUCK,
        WATER_BREATHING,
        WEAKNESS,
        WEAVING,
        WIND_CHARGED,
        WITHER
    );

    private MobEffectKeys() {
        throw new UnsupportedOperationException("MobEffectKeys cannot be instantiated.");
    }

    private static TypedKey<MobEffect> create(@KeyPattern final String value) {
        return TypedKey.withRegistry(RegistryKey.MOB_EFFECT, value);
    }

    /// Returns a stream containing all keys declared by this class.
    ///
    /// @return a stream of registry keys
    public static Stream<TypedKey<MobEffect>> values() {
        return VALUES.stream();
    }
}
