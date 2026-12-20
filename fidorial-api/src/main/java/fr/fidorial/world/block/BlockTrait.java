package fr.fidorial.world.block;

import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/// Declares which block types a trait interface of [fr.fidorial.world.block.data] applies to, from the
/// properties they declare.
///
/// A block type implements a trait when it declares every property of [#properties()], the values of each
/// property satisfy [#values()], and it also satisfies the `BlockTrait` of every trait the interface
/// extends. For instance `Stairs extends Directional, Bisected, Waterlogged` only asks for `shape`: the
/// `facing`, `half` and `waterlogged` requirements come from its parents.
///
/// Detection never looks at the block key, so a new block sharing the properties of a trait gets it for free.
/// The traits of the API are indexed at compile time by an annotation processor, so a new trait is one annotated
/// public interface extending [BlockData], with no list to update. Plugins compile without that processor:
/// their own traits are added to their blocks with [BlockType.Builder#trait(Class)].
///
/// @since 0.1.0
@Documented
@Retention(RetentionPolicy.RUNTIME)
@Target(ElementType.TYPE)
public @interface BlockTrait {

    /// {@return the names of the properties a block type must declare; empty when only the parent traits matter}
    ///
    /// @since 0.1.0
    String[] properties() default {};

    /// {@return restrictions on the values of the declared properties}
    ///
    /// @since 0.1.0
    Values[] values() default {};

    /// Restricts the values a property may declare.
    ///
    /// @since 0.1.0
    @Documented
    @Retention(RetentionPolicy.RUNTIME)
    @Target({})
    @interface Values {

        /// {@return the name of the restricted property, which is then required}
        ///
        /// @since 0.1.0
        String property();

        /// {@return the accepted values}
        ///
        /// @since 0.1.0
        String[] allowed();

        /// {@return `true` if the property must declare exactly the [accepted values][#allowed()],
        /// `false` if it may declare any of them}
        ///
        /// @since 0.1.0
        boolean exactly() default false;
    }
}
