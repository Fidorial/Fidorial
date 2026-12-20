/// Maps: the 128×128 pictures drawn on `filled_map` items.
///
/// - [MapManager], from [Server#maps()], creates and finds
///   [`maps`][MapView], saved with the world in the vanilla format, and makes
///   canvases, images, fonts and layers;
/// - a [MapCanvas] holds pixels; draw shapes, [images][MapImage] and text ([MapFont]) on it;
/// - [`layers`][MapLayer] paint over a map without changing what it stores,
///   once for everyone or once per viewer;
/// - [`icons`][MapDecoration] are kept as [markers][MapMarkers] or painted by layers;
/// - a map can [hang][MapFrame] in an item frame that only one player sees;
/// - a pixel is a [MapColor] in a [MapShade], see
///   [MapPalette].
///
/// @since 0.1.0
package fr.fidorial.map;

import fr.fidorial.Server;
