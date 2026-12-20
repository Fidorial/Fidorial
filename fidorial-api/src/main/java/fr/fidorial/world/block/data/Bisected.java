package fr.fidorial.world.block.data;

import fr.fidorial.world.block.BlockData;
import fr.fidorial.world.block.BlockProperties.Names;
import fr.fidorial.world.block.BlockTrait;

/// A block state carrying the `half` property: which half of a two-part block this state is.
///
/// Block states are immutable: `with...` methods return another state and leave this one
/// untouched.
///
/// @since 0.1.0
@BlockTrait(values = @BlockTrait.Values(property = Names.HALF, allowed = {"top", "bottom", "upper", "lower"}))
public interface Bisected extends BlockData {

    /// {@return the half this state represents}
    ///
    /// @since 0.1.0
    default Half getHalf() {
        return get(type().choice(Names.HALF, Half.class));
    }

    /// {@return the same block with another `half` value}
    ///
    /// @param half the half to represent; must be one of the values the block accepts
    /// @since 0.1.0
    default Bisected withHalf(final Half half) {
        return (Bisected) with(type().choice(Names.HALF, Half.class), half);
    }

    /// The halves a two-part block may consist of.
    ///
    /// Slabs, stairs and trapdoors use `TOP` and `BOTTOM`; doors and tall plants use
    /// `UPPER` and `LOWER`.
    ///
    /// @since 0.1.0
    enum Half {
        /// Stored as `top`.
        TOP("top"),
        /// Stored as `bottom`.
        BOTTOM("bottom"),
        /// Stored as `upper`.
        UPPER("upper"),
        /// Stored as `lower`.
        LOWER("lower");

        private final String value;

        Half(final String value) {
            this.value = value;
        }

        /// {@return the value of this enum stored as the given string}
        ///
        /// @param value the value as stored in the block state
        /// @throws IllegalArgumentException if the value is unknown
        /// @since 0.1.0
        public static Half fromValue(final String value) {
            for (final Half half : values()) {
                if (half.value.equals(value)) {
                    return half;
                }
            }
            throw new IllegalArgumentException("Unknown half: " + value);
        }

        /// {@return the value as stored in the block state}
        ///
        /// @since 0.1.0
        public String value() {
            return value;
        }
    }
}
