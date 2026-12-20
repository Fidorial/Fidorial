/// Crafting recipes: the vanilla ones the server ships with, and the ones plugins add.
///
/// Recipes live in the [recipe registry][GameRegistries#recipes()].
/// A plugin builds a [ShapedRecipe], a
/// [ShapelessRecipe] or a [TransmuteRecipe], or
/// implements [CraftingRecipe] itself for logic none of those cover.
///
/// Unlike vanilla, where every grid slot takes exactly one item, an
/// [Ingredient] can ask for several of the same item in one slot:
///
/// ```java
/// server.registries().recipes().register(
///         ShapedRecipe.builder(Key.key("myplugin", "compressed_pickaxe"))
///                 .pattern("DDD", " S ", " S ")
///                 .define('D', Ingredient.of(ItemKeys.DIAMOND_BLOCK).withCount(16))
///                 .define('S', Ingredient.of(ItemKeys.STICK))
///                 .result(ItemStack.of(ItemKeys.DIAMOND_PICKAXE))
///                 .build(),
///         plugin);
/// ```
///
/// @since 0.1.0
package fr.fidorial.recipe;

import fr.fidorial.registry.GameRegistries;
