package fr.euphyllia.fidorial.server.world.structure.template;

import net.kyori.adventure.nbt.CompoundBinaryTag;

/// An entity saved with a template, where it stands in the template.
///
/// @param x      the X of the entity, from the lowest corner of the template
/// @param y      the Y of the entity
/// @param z      the Z of the entity
/// @param blockX the X of the block the entity stands in
/// @param blockY the Y of that block
/// @param blockZ the Z of that block
/// @param nbt    the entity, as a chunk stores it
public record TemplateEntity(double x, double y, double z, int blockX, int blockY, int blockZ, CompoundBinaryTag nbt) {
}
