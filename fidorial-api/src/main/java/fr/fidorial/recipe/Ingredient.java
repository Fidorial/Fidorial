package fr.fidorial.recipe;

import fr.fidorial.item.ItemStack;
import fr.fidorial.registry.TagKey;
import fr.fidorial.registry.TypedKey;
import fr.fidorial.registry.data.Item;
import org.jetbrains.annotations.ApiStatus;

import java.util.Arrays;
import java.util.Collection;
import java.util.function.Predicate;

/// What one grid slot of a recipe accepts, and how many of it the craft takes from that slot.
///
/// Vanilla always takes one item per slot. Here the [count][#count()] can be raised:
/// `Ingredient.of(DIAMOND).withCount(16)` only matches a slot holding at least sixteen
/// diamonds, and crafting takes sixteen of them.
///
/// Instances are immutable and safe to share between threads.
///
/// @since 0.1.0
@ApiStatus.NonExtendable
public interface Ingredient {

    /// @param items the items accepted, any of them will do
    /// @return an ingredient taking one of any of `items`
    /// @throws IllegalArgumentException if `items` is empty
    /// @since 0.1.0
    static Ingredient of(final TypedKey<Item>... items) {
        return of(Arrays.asList(items));
    }

    /// @param items the items accepted, any of them will do
    /// @return an ingredient taking one of any of `items`
    /// @throws IllegalArgumentException if `items` is empty
    /// @since 0.1.0
    static Ingredient of(final Collection<TypedKey<Item>> items) {
        return RecipeFactory.factory().items(items);
    }

    /// @param tag an item tag, e.g. `minecraft:planks`, without the leading `#`
    /// @return an ingredient taking one of any item of the tag
    /// @since 0.1.0
    static Ingredient tag(final TagKey<Item> tag) {
        return RecipeFactory.factory().tag(tag);
    }

    /// Accepts only stacks of the same item carrying the same components, which is how a plugin
    /// recognises its own custom items. The count of `stack` becomes the count of the
    /// ingredient: `Ingredient.exact(ruby.withCount(4))` takes four rubies.
    ///
    /// @param stack the stack to compare against
    /// @return an ingredient taking `stack.count()` items similar to `stack`
    /// @throws IllegalArgumentException if `stack` is empty
    /// @since 0.1.0
    static Ingredient exact(final ItemStack stack) {
        return RecipeFactory.factory().exact(stack);
    }

    /// Accepts whatever `predicate` accepts. The predicate sees the whole stack but must not
    /// look at its count: the [count][#count()] of the ingredient takes care of that.
    ///
    /// @param predicate tells whether a stack is accepted, never called with an empty stack
    /// @return an ingredient taking one item accepted by `predicate`
    /// @since 0.1.0
    static Ingredient matching(final Predicate<ItemStack> predicate) {
        return RecipeFactory.factory().matching(predicate);
    }

    /// @return how many items one craft takes from the slot, at least `1`
    /// @since 0.1.0
    int count();

    /// @param newCount how many items one craft takes from the slot
    /// @return an ingredient accepting the same items, in that quantity
    /// @throws IllegalArgumentException if `newCount` is lower than `1`
    /// @since 0.1.0
    Ingredient withCount(int newCount);

    /// Whether the item of `stack` is accepted, regardless of how many there are.
    ///
    /// @param stack the stack to test
    /// @param tags  resolves [tag][#tag(TagKey)] ingredients
    /// @return `true` when `stack` is not empty and its item is accepted
    /// @since 0.1.0
    boolean test(ItemStack stack, ItemTagLookup tags);

    /// Whether `stack` can feed one craft: its item is [accepted][#test] and there
    /// are at least [#count()] of it.
    ///
    /// @param stack the stack to test
    /// @param tags  resolves [tag][#tag(TagKey)] ingredients
    /// @return `true` when one craft can take its share from `stack`
    /// @since 0.1.0
    boolean accepts(ItemStack stack, ItemTagLookup tags);
}
