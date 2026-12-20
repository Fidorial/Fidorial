package fr.fidorial.registry;

import fr.fidorial.Server;
import fr.fidorial.entity.effect.MobEffectInstance;
import fr.fidorial.entity.effect.MobEffectRegistry;
import fr.fidorial.entity.mob.MobRegistry;
import fr.fidorial.item.ItemRegistry;
import fr.fidorial.item.enchantment.Enchantments;
import fr.fidorial.permission.PermissionRegistry;
import fr.fidorial.recipe.RecipeRegistry;
import fr.fidorial.world.farming.FarmingBehaviour;
import fr.fidorial.world.farming.FarmingRegistry;
import fr.fidorial.world.generation.GeneratedChunk;
import fr.fidorial.world.generation.WorldGenerator;
import fr.fidorial.world.portal.PortalRegistry;
import fr.fidorial.world.portal.PortalType;
import fr.fidorial.world.redstone.RedstoneBehaviour;
import fr.fidorial.world.redstone.RedstoneRegistry;
import org.jetbrains.annotations.Contract;

/// The server-wide registries: every [data registry][#registry(RegistryKey)], with the
/// vanilla entries and those plugins add, and the content defined in code (mobs, effects, items,
/// recipes, permissions, redstone and farming behaviours).
///
/// @see Server#registries()
/// @since 0.1.0
public interface GameRegistries {

    /// Gets a registry.
    ///
    /// Every [RegistryKey] has one, populated with the vanilla entries from the start.
    ///
    /// @param key the key of the registry
    /// @param <T> the type of the values
    /// @return the registry
    /// @throws IllegalArgumentException if the server has no such registry
    /// @since 0.1.0
    @Contract(pure = true)
    <T> Registry<T> registry(RegistryKey<T> key);

    /// Gets a registry plugins can add entries to, such as [RegistryKey#BIOME],
    /// [RegistryKey#DIMENSION_TYPE], [RegistryKey#CHAT_TYPE], [RegistryKey#DIALOG]
    /// or [RegistryKey#ENCHANTMENT].
    ///
    /// Biomes registered there may be referenced by [`generators`][WorldGenerator] through
    /// [GeneratedChunk#setBiome(int, int, int, TypedKey)], and dimension types returned by
    /// [WorldGenerator#dimensionType()].
    ///
    /// @param key the key of the registry
    /// @param <T> the type of the values
    /// @return the registry
    /// @throws IllegalArgumentException if the registry is not writable
    /// @since 0.1.0
    @Contract(pure = true)
    <T> WritableRegistry<T> writable(RegistryKey<T> key);

    /// Gets the server-wide mob registry.
    ///
    /// Where plugins [attach behaviours][MobRegistry#attach] to
    /// the built-in mobs, and [register][MobRegistry#register]
    /// mobs of their own.
    ///
    /// @return the mob registry
    /// @since 0.1.0
    @Contract(pure = true)
    MobRegistry mobs();

    /// Gets the server-wide effect registry.
    ///
    /// Where plugins create the [effects][MobEffectInstance] they
    /// apply, [give behaviour][MobEffectRegistry#attach] to vanilla effects and
    /// [add][MobEffectRegistry#register] effects of their own.
    ///
    /// @return the effect registry
    /// @since 0.1.0
    @Contract(pure = true)
    MobEffectRegistry effects();

    /// Gets the enchantment behaviours and helpers.
    ///
    /// The enchantments themselves live in the [RegistryKey#ENCHANTMENT] registry. This is
    /// where plugins [define][Enchantments#define] enchantments and
    /// [give behaviour][Enchantments#attach] to them, vanilla ones included.
    ///
    /// @return the enchantments
    /// @since 0.1.0
    @Contract(pure = true)
    Enchantments enchantments();

    /// Gets the server-wide item registry.
    ///
    /// Where plugins [register][ItemRegistry#register] items of their own,
    /// rendered client-side as the vanilla item they name.
    ///
    /// @return the item registry
    /// @since 0.1.0
    @Contract(pure = true)
    ItemRegistry items();

    /// Gets the server-wide recipe registry.
    ///
    /// Holds the vanilla crafting recipes, and where plugins
    /// [register][RecipeRegistry#register] recipes of their own, including recipes
    /// that take several items from one grid slot.
    ///
    /// @return the recipe registry
    /// @since 0.1.0
    @Contract(pure = true)
    RecipeRegistry recipes();

    /// Gets the server-wide redstone registry.
    ///
    /// Where each block type taking part in redstone gets its
    /// [behaviour][RedstoneBehaviour], and where plugins
    /// [attach][RedstoneRegistry#attach] one to the blocks they add, or to vanilla ones.
    ///
    /// @return the redstone registry
    /// @since 0.1.0
    @Contract(pure = true)
    RedstoneRegistry redstone();

    /// Gets the server-wide farming registry.
    ///
    /// Where each block type taking part in farming gets its
    /// [behaviour][FarmingBehaviour], where plugins
    /// [attach][FarmingRegistry#attach] one to the plants they add, or to the built-in
    /// ones, and where they declare their seeds, fertilizers, hoes and tillable soils.
    ///
    /// @return the farming registry
    /// @since 0.1.0
    @Contract(pure = true)
    FarmingRegistry farming();

    /// Gets the server-wide portal registry.
    ///
    /// Where the [kinds of portals][PortalType] in effect are: those the data packs
    /// define, and those plugins [register][PortalRegistry#register].
    ///
    /// @return the portal registry
    /// @since 0.1.0
    @Contract(pure = true)
    PortalRegistry portals();

    /// Gets the server-wide permission registry.
    ///
    /// @return the permission registry
    /// @since 0.1.0
    @Contract(pure = true)
    PermissionRegistry permissions();
}
