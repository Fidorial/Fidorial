package fr.fidorial.recipe;

import fr.fidorial.registry.TagKey;
import fr.fidorial.registry.TypedKey;
import fr.fidorial.registry.data.Item;

/// Answers whether an item belongs to an item tag, such as `minecraft:planks`.
///
/// The server hands one to every [match][CraftingRecipe#match], so that recipes can
/// accept [tags][Ingredient#tag(TagKey)] without knowing where tags are stored.
///
/// @since 0.1.0
@FunctionalInterface
public interface ItemTagLookup {

    /// A lookup for which every tag is empty.
    ///
    /// @since 0.1.0
    ItemTagLookup EMPTY = (tag, item) -> false;

    /// @param tag  the tag, e.g. `minecraft:planks`, without the leading `#`
    /// @param item the item identifier
    /// @return `true` when `item` is a member of `tag`
    /// @since 0.1.0
    boolean isTagged(TagKey<Item> tag, TypedKey<Item> item);
}
