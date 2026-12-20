package fr.fidorial.registry.keys;

import fr.fidorial.annotation.MinecraftData;
import fr.fidorial.entity.variant.PaintingVariantDefinition;
import fr.fidorial.registry.RegistryKey;
import fr.fidorial.registry.TypedKey;
import java.util.List;
import java.util.stream.Stream;
import net.kyori.adventure.key.KeyPattern;

/// Typed keys for entries in the `minecraft:painting_variant` registry.
@MinecraftData
public final class PaintingVariantKeys {
    /// Key for `minecraft:alban`.
    public static final TypedKey<PaintingVariantDefinition> ALBAN = create("alban");

    /// Key for `minecraft:aztec`.
    public static final TypedKey<PaintingVariantDefinition> AZTEC = create("aztec");

    /// Key for `minecraft:aztec2`.
    public static final TypedKey<PaintingVariantDefinition> AZTEC2 = create("aztec2");

    /// Key for `minecraft:backyard`.
    public static final TypedKey<PaintingVariantDefinition> BACKYARD = create("backyard");

    /// Key for `minecraft:baroque`.
    public static final TypedKey<PaintingVariantDefinition> BAROQUE = create("baroque");

    /// Key for `minecraft:bomb`.
    public static final TypedKey<PaintingVariantDefinition> BOMB = create("bomb");

    /// Key for `minecraft:bouquet`.
    public static final TypedKey<PaintingVariantDefinition> BOUQUET = create("bouquet");

    /// Key for `minecraft:burning_skull`.
    public static final TypedKey<PaintingVariantDefinition> BURNING_SKULL = create("burning_skull");

    /// Key for `minecraft:bust`.
    public static final TypedKey<PaintingVariantDefinition> BUST = create("bust");

    /// Key for `minecraft:cavebird`.
    public static final TypedKey<PaintingVariantDefinition> CAVEBIRD = create("cavebird");

    /// Key for `minecraft:changing`.
    public static final TypedKey<PaintingVariantDefinition> CHANGING = create("changing");

    /// Key for `minecraft:cotan`.
    public static final TypedKey<PaintingVariantDefinition> COTAN = create("cotan");

    /// Key for `minecraft:courbet`.
    public static final TypedKey<PaintingVariantDefinition> COURBET = create("courbet");

    /// Key for `minecraft:creebet`.
    public static final TypedKey<PaintingVariantDefinition> CREEBET = create("creebet");

    /// Key for `minecraft:dennis`.
    public static final TypedKey<PaintingVariantDefinition> DENNIS = create("dennis");

    /// Key for `minecraft:donkey_kong`.
    public static final TypedKey<PaintingVariantDefinition> DONKEY_KONG = create("donkey_kong");

    /// Key for `minecraft:earth`.
    public static final TypedKey<PaintingVariantDefinition> EARTH = create("earth");

    /// Key for `minecraft:endboss`.
    public static final TypedKey<PaintingVariantDefinition> ENDBOSS = create("endboss");

    /// Key for `minecraft:fern`.
    public static final TypedKey<PaintingVariantDefinition> FERN = create("fern");

    /// Key for `minecraft:fighters`.
    public static final TypedKey<PaintingVariantDefinition> FIGHTERS = create("fighters");

    /// Key for `minecraft:finding`.
    public static final TypedKey<PaintingVariantDefinition> FINDING = create("finding");

    /// Key for `minecraft:fire`.
    public static final TypedKey<PaintingVariantDefinition> FIRE = create("fire");

    /// Key for `minecraft:graham`.
    public static final TypedKey<PaintingVariantDefinition> GRAHAM = create("graham");

    /// Key for `minecraft:humble`.
    public static final TypedKey<PaintingVariantDefinition> HUMBLE = create("humble");

    /// Key for `minecraft:kebab`.
    public static final TypedKey<PaintingVariantDefinition> KEBAB = create("kebab");

    /// Key for `minecraft:lowmist`.
    public static final TypedKey<PaintingVariantDefinition> LOWMIST = create("lowmist");

    /// Key for `minecraft:match`.
    public static final TypedKey<PaintingVariantDefinition> MATCH = create("match");

    /// Key for `minecraft:meditative`.
    public static final TypedKey<PaintingVariantDefinition> MEDITATIVE = create("meditative");

    /// Key for `minecraft:orb`.
    public static final TypedKey<PaintingVariantDefinition> ORB = create("orb");

    /// Key for `minecraft:owlemons`.
    public static final TypedKey<PaintingVariantDefinition> OWLEMONS = create("owlemons");

    /// Key for `minecraft:passage`.
    public static final TypedKey<PaintingVariantDefinition> PASSAGE = create("passage");

    /// Key for `minecraft:pigscene`.
    public static final TypedKey<PaintingVariantDefinition> PIGSCENE = create("pigscene");

    /// Key for `minecraft:plant`.
    public static final TypedKey<PaintingVariantDefinition> PLANT = create("plant");

    /// Key for `minecraft:pointer`.
    public static final TypedKey<PaintingVariantDefinition> POINTER = create("pointer");

    /// Key for `minecraft:pond`.
    public static final TypedKey<PaintingVariantDefinition> POND = create("pond");

    /// Key for `minecraft:pool`.
    public static final TypedKey<PaintingVariantDefinition> POOL = create("pool");

    /// Key for `minecraft:prairie_ride`.
    public static final TypedKey<PaintingVariantDefinition> PRAIRIE_RIDE = create("prairie_ride");

    /// Key for `minecraft:sea`.
    public static final TypedKey<PaintingVariantDefinition> SEA = create("sea");

    /// Key for `minecraft:skeleton`.
    public static final TypedKey<PaintingVariantDefinition> SKELETON = create("skeleton");

    /// Key for `minecraft:skull_and_roses`.
    public static final TypedKey<PaintingVariantDefinition> SKULL_AND_ROSES = create("skull_and_roses");

    /// Key for `minecraft:stage`.
    public static final TypedKey<PaintingVariantDefinition> STAGE = create("stage");

    /// Key for `minecraft:sunflowers`.
    public static final TypedKey<PaintingVariantDefinition> SUNFLOWERS = create("sunflowers");

    /// Key for `minecraft:sunset`.
    public static final TypedKey<PaintingVariantDefinition> SUNSET = create("sunset");

    /// Key for `minecraft:tides`.
    public static final TypedKey<PaintingVariantDefinition> TIDES = create("tides");

    /// Key for `minecraft:unpacked`.
    public static final TypedKey<PaintingVariantDefinition> UNPACKED = create("unpacked");

    /// Key for `minecraft:void`.
    public static final TypedKey<PaintingVariantDefinition> VOID = create("void");

    /// Key for `minecraft:wanderer`.
    public static final TypedKey<PaintingVariantDefinition> WANDERER = create("wanderer");

    /// Key for `minecraft:wasteland`.
    public static final TypedKey<PaintingVariantDefinition> WASTELAND = create("wasteland");

    /// Key for `minecraft:water`.
    public static final TypedKey<PaintingVariantDefinition> WATER = create("water");

    /// Key for `minecraft:wind`.
    public static final TypedKey<PaintingVariantDefinition> WIND = create("wind");

    /// Key for `minecraft:wither`.
    public static final TypedKey<PaintingVariantDefinition> WITHER = create("wither");

    private static final List<TypedKey<PaintingVariantDefinition>> VALUES = List.of(
        ALBAN,
        AZTEC,
        AZTEC2,
        BACKYARD,
        BAROQUE,
        BOMB,
        BOUQUET,
        BURNING_SKULL,
        BUST,
        CAVEBIRD,
        CHANGING,
        COTAN,
        COURBET,
        CREEBET,
        DENNIS,
        DONKEY_KONG,
        EARTH,
        ENDBOSS,
        FERN,
        FIGHTERS,
        FINDING,
        FIRE,
        GRAHAM,
        HUMBLE,
        KEBAB,
        LOWMIST,
        MATCH,
        MEDITATIVE,
        ORB,
        OWLEMONS,
        PASSAGE,
        PIGSCENE,
        PLANT,
        POINTER,
        POND,
        POOL,
        PRAIRIE_RIDE,
        SEA,
        SKELETON,
        SKULL_AND_ROSES,
        STAGE,
        SUNFLOWERS,
        SUNSET,
        TIDES,
        UNPACKED,
        VOID,
        WANDERER,
        WASTELAND,
        WATER,
        WIND,
        WITHER
    );

    private PaintingVariantKeys() {
        throw new UnsupportedOperationException("PaintingVariantKeys cannot be instantiated.");
    }

    private static TypedKey<PaintingVariantDefinition> create(@KeyPattern final String value) {
        return TypedKey.withRegistry(RegistryKey.PAINTING_VARIANT, value);
    }

    /// Returns a stream containing all keys declared by this class.
    ///
    /// @return a stream of registry keys
    public static Stream<TypedKey<PaintingVariantDefinition>> values() {
        return VALUES.stream();
    }
}
