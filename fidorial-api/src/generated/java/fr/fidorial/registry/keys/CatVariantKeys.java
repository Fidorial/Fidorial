package fr.fidorial.registry.keys;

import fr.fidorial.annotation.MinecraftData;
import fr.fidorial.entity.variant.CatVariantDefinition;
import fr.fidorial.registry.RegistryKey;
import fr.fidorial.registry.TypedKey;
import java.util.List;
import java.util.stream.Stream;
import net.kyori.adventure.key.KeyPattern;

/**
 * Typed keys for entries in the {@code minecraft:cat_variant} registry.
 */
@MinecraftData
public final class CatVariantKeys {
    /**
     * Key for {@code minecraft:all_black}.
     */
    public static final TypedKey<CatVariantDefinition> ALL_BLACK = create("all_black");

    /**
     * Key for {@code minecraft:black}.
     */
    public static final TypedKey<CatVariantDefinition> BLACK = create("black");

    /**
     * Key for {@code minecraft:british_shorthair}.
     */
    public static final TypedKey<CatVariantDefinition> BRITISH_SHORTHAIR = create("british_shorthair");

    /**
     * Key for {@code minecraft:calico}.
     */
    public static final TypedKey<CatVariantDefinition> CALICO = create("calico");

    /**
     * Key for {@code minecraft:jellie}.
     */
    public static final TypedKey<CatVariantDefinition> JELLIE = create("jellie");

    /**
     * Key for {@code minecraft:persian}.
     */
    public static final TypedKey<CatVariantDefinition> PERSIAN = create("persian");

    /**
     * Key for {@code minecraft:ragdoll}.
     */
    public static final TypedKey<CatVariantDefinition> RAGDOLL = create("ragdoll");

    /**
     * Key for {@code minecraft:red}.
     */
    public static final TypedKey<CatVariantDefinition> RED = create("red");

    /**
     * Key for {@code minecraft:siamese}.
     */
    public static final TypedKey<CatVariantDefinition> SIAMESE = create("siamese");

    /**
     * Key for {@code minecraft:tabby}.
     */
    public static final TypedKey<CatVariantDefinition> TABBY = create("tabby");

    /**
     * Key for {@code minecraft:white}.
     */
    public static final TypedKey<CatVariantDefinition> WHITE = create("white");

    private static final List<TypedKey<CatVariantDefinition>> VALUES = List.of(
        ALL_BLACK,
        BLACK,
        BRITISH_SHORTHAIR,
        CALICO,
        JELLIE,
        PERSIAN,
        RAGDOLL,
        RED,
        SIAMESE,
        TABBY,
        WHITE
    );

    private CatVariantKeys() {
        throw new UnsupportedOperationException("CatVariantKeys cannot be instantiated.");
    }

    private static TypedKey<CatVariantDefinition> create(@KeyPattern final String value) {
        return TypedKey.withRegistry(RegistryKey.CAT_VARIANT, value);
    }

    /**
     * Returns a stream containing all keys declared by this class.
     *
     * @return a stream of registry keys
     */
    public static Stream<TypedKey<CatVariantDefinition>> values() {
        return VALUES.stream();
    }
}
