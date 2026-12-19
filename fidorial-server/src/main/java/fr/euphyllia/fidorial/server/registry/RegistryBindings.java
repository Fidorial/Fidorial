package fr.euphyllia.fidorial.server.registry;

import com.mojang.serialization.Codec;
import fr.euphyllia.fidorial.server.codecs.adventure.ChatTypeCodecs;
import fr.euphyllia.fidorial.server.codecs.api.dialog.DialogCodecs;
import fr.euphyllia.fidorial.server.codecs.api.entity.VariantCodecs;
import fr.euphyllia.fidorial.server.codecs.api.world.BiomeCodecs;
import fr.euphyllia.fidorial.server.codecs.api.world.DimensionTypeCodecs;
import fr.euphyllia.fidorial.server.entity.EntityTypes;
import fr.euphyllia.fidorial.server.item.enchantment.EnchantmentBinding;
import fr.euphyllia.fidorial.server.registry.data.RegistryValues;
import fr.fidorial.item.data.DataComponentTypes;
import fr.fidorial.registry.RegistryKey;
import fr.fidorial.registry.TypedKey;
import fr.fidorial.sound.SoundEvents;
import fr.fidorial.world.block.Blocks;
import net.kyori.adventure.key.Key;

import java.util.Map;
import java.util.function.Function;

/**
 * The registries whose values are API types: the data registries plugins can add to, and the
 * entity types. Every other registry gets the generated {@link RegistryValues}.
 */
final class RegistryBindings {

    private static final Map<Key, RegistryBinding<?>> BOUND = Map.ofEntries(
            bind(RegistryKey.BIOME, data(BiomeCodecs::codec)),
            bind(RegistryKey.DIMENSION_TYPE, data(DimensionTypeCodecs::codec)),
            bind(RegistryKey.CHAT_TYPE, data(ChatTypeCodecs::codec)),
            bind(RegistryKey.DIALOG, data(DialogCodecs.DEFINITION_CODEC)),
            bind(RegistryKey.ENCHANTMENT, EnchantmentBinding.create()),
            bind(RegistryKey.ENTITY_TYPE, new RegistryBinding.Fixed<>(EntityTypes::get)),
            bind(RegistryKey.BLOCK, new RegistryBinding.Fixed<>(Blocks::type)),
            bind(RegistryKey.DATA_COMPONENT_TYPE, new RegistryBinding.Fixed<>(DataComponentTypes::byKey)),
            bind(RegistryKey.SOUND_EVENT, new RegistryBinding.Fixed<>(SoundEvents::of)),
            bind(RegistryKey.WOLF_VARIANT, data(VariantCodecs.WOLF_VARIANT)),
            bind(RegistryKey.WOLF_SOUND_VARIANT, data(VariantCodecs.WOLF_SOUND_VARIANT)),
            bind(RegistryKey.PIG_VARIANT, data(VariantCodecs.PIG_VARIANT)),
            bind(RegistryKey.PIG_SOUND_VARIANT, data(VariantCodecs.PIG_SOUND_VARIANT)),
            bind(RegistryKey.COW_VARIANT, data(VariantCodecs.COW_VARIANT)),
            bind(RegistryKey.COW_SOUND_VARIANT, data(VariantCodecs.COW_SOUND_VARIANT)),
            bind(RegistryKey.CHICKEN_VARIANT, data(VariantCodecs.CHICKEN_VARIANT)),
            bind(RegistryKey.CHICKEN_SOUND_VARIANT, data(VariantCodecs.CHICKEN_SOUND_VARIANT)),
            bind(RegistryKey.ZOMBIE_NAUTILUS_VARIANT, data(VariantCodecs.ZOMBIE_NAUTILUS_VARIANT)),
            bind(RegistryKey.FROG_VARIANT, data(VariantCodecs.FROG_VARIANT)),
            bind(RegistryKey.CAT_VARIANT, data(VariantCodecs.CAT_VARIANT)),
            bind(RegistryKey.CAT_SOUND_VARIANT, data(VariantCodecs.CAT_SOUND_VARIANT)),
            bind(RegistryKey.PAINTING_VARIANT, data(VariantCodecs.PAINTING_VARIANT)));

    private RegistryBindings() {
        throw new UnsupportedOperationException("RegistryBindings cannot be instantiated.");
    }

    private static <T> Map.Entry<Key, RegistryBinding<?>> bind(final RegistryKey<T> registry, final RegistryBinding<T> binding) {
        return Map.entry(registry.key(), binding);
    }

    private static <T> RegistryBinding<T> data(final Function<TypedKey<T>, Codec<T>> codec) {
        return RegistryBinding.Data.of(RegistryCodec.of(codec));
    }

    private static <T> RegistryBinding<T> data(final Codec<T> codec) {
        return data(_ -> codec);
    }

    /**
     * @throws IllegalStateException if the registry has neither a binding nor generated values
     */
    @SuppressWarnings("unchecked")
    static <T> RegistryBinding<T> binding(final RegistryKey<T> registry) {
        final RegistryBinding<?> bound = BOUND.get(registry.key());
        if (bound != null) {
            return (RegistryBinding<T>) bound;
        }
        final Function<Key, T> factory = RegistryValues.factory(registry);
        if (factory == null) {
            throw new IllegalStateException("The registry " + registry.key().asString() + " has no values: add it to "
                    + "SupportedRegistries and regenerate, or bind it in RegistryBindings");
        }
        return new RegistryBinding.Fixed<T>(key -> factory.apply(key.key()));
    }
}
