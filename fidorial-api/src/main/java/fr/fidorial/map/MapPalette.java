package fr.fidorial.map;

import net.kyori.adventure.util.RGBLike;

/// Map pixels and their colors.
///
/// A map pixel is one byte: a [MapColor] id times four, plus a [MapShade]. Pixels
/// `0`-`3` are transparent; the client draws the 244 pixels `4`-`247` each in a
/// different color.
///
/// @see MapManager#palette()
/// @since 0.1.0
public interface MapPalette {

    /// The transparent pixel. A canvas starts filled with it.
    byte TRANSPARENT = 0;

    /// Packs a color and a shade into a pixel.
    ///
    /// @param color the color
    /// @param shade the shade
    /// @return the pixel, [#TRANSPARENT] when the color is [MapColor#NONE]
    /// @since 0.1.0
    byte pixel(MapColor color, MapShade shade);

    /// Packs a color in its [normal][MapShade#NORMAL] shade into a pixel.
    ///
    /// @param color the color
    /// @return the pixel, [#TRANSPARENT] when the color is [MapColor#NONE]
    /// @since 0.1.0
    byte pixel(MapColor color);

    /// {@return the base color of a pixel, [MapColor#NONE] when it is transparent}
    ///
    /// @param pixel the pixel
    /// @since 0.1.0
    MapColor color(byte pixel);

    /// {@return the shade of a pixel}
    ///
    /// @param pixel the pixel
    /// @since 0.1.0
    MapShade shade(byte pixel);

    /// {@return whether the client draws a pixel transparent}
    ///
    /// @param pixel the pixel
    /// @since 0.1.0
    boolean isTransparent(byte pixel);

    /// Returns the color the client draws a pixel with.
    ///
    /// @param pixel the pixel
    /// @return the color as `0xAARRGGBB`: opaque, or `0` when the pixel is transparent
    /// @since 0.1.0
    int argb(byte pixel);

    /// Finds the pixel whose color is the closest to a color, as the eye perceives it.
    ///
    /// @param rgb a color as `0xRRGGBB`; an alpha channel is ignored
    /// @return the closest opaque pixel
    /// @since 0.1.0
    byte closest(int rgb);

    /// Finds the pixel whose color is the closest to a color, as the eye perceives it.
    ///
    /// @param color the color; an alpha channel is ignored
    /// @return the closest opaque pixel
    /// @since 0.1.0
    byte closest(RGBLike color);
}
