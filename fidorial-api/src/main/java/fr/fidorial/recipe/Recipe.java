package fr.fidorial.recipe;

import net.kyori.adventure.key.Key;

/// A recipe of the [recipe registry][RecipeRegistry].
///
/// @since 0.1.0
public interface Recipe {

    /// @return the identifier of the recipe, e.g. `minecraft:crafting_table`
    /// @since 0.1.0
    Key key();
}
