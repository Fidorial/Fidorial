package fr.fidorial.world.block.property;

import fr.fidorial.annotation.MinecraftData;

/// How a shelf joins the shelves beside it.
///
/// @since 0.1.0
@MinecraftData
public enum ShelfConnection {
    UNCONNECTED,
    RIGHT,
    CENTER,
    LEFT
}
