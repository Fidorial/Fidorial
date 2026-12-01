package fr.euphyllia.fidorial.server.registry.keys.worldgen;

import fr.euphyllia.fidorial.server.registry.ServerRegistryKey;
import fr.euphyllia.fidorial.server.registry.data.worldgen.RuleBlockEntityModifierType;
import fr.fidorial.annotation.MinecraftData;
import fr.fidorial.registry.TypedKey;
import java.util.List;
import java.util.stream.Stream;
import net.kyori.adventure.key.KeyPattern;

/**
 * Typed keys for entries in the {@code minecraft:rule_block_entity_modifier} registry.
 */
@MinecraftData
public final class RuleBlockEntityModifierTypeKeys {
    /**
     * Key for {@code minecraft:append_loot}.
     */
    public static final TypedKey<RuleBlockEntityModifierType> APPEND_LOOT = create("append_loot");

    /**
     * Key for {@code minecraft:append_static}.
     */
    public static final TypedKey<RuleBlockEntityModifierType> APPEND_STATIC = create("append_static");

    /**
     * Key for {@code minecraft:clear}.
     */
    public static final TypedKey<RuleBlockEntityModifierType> CLEAR = create("clear");

    /**
     * Key for {@code minecraft:passthrough}.
     */
    public static final TypedKey<RuleBlockEntityModifierType> PASSTHROUGH = create("passthrough");

    private static final List<TypedKey<RuleBlockEntityModifierType>> VALUES = List.of(
        APPEND_LOOT,
        APPEND_STATIC,
        CLEAR,
        PASSTHROUGH
    );

    private RuleBlockEntityModifierTypeKeys() {
        throw new UnsupportedOperationException("RuleBlockEntityModifierTypeKeys cannot be instantiated.");
    }

    private static TypedKey<RuleBlockEntityModifierType> create(@KeyPattern final String value) {
        return TypedKey.withRegistry(ServerRegistryKey.RULE_BLOCK_ENTITY_MODIFIER, value);
    }

    /**
     * Returns a stream containing all keys declared by this class.
     *
     * @return a stream of registry keys
     */
    public static Stream<TypedKey<RuleBlockEntityModifierType>> values() {
        return VALUES.stream();
    }
}
