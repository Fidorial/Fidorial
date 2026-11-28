package fr.euphyllia.fidorial.server.world.structure.template;

/**
 * A structure block in {@code DATA} mode left in a template: its metadata tells the structure what to put there,
 * a loot table on the chest below for example.
 *
 * @param x        the position in the template
 * @param y        the position in the template
 * @param z        the position in the template
 * @param metadata the text typed in the structure block
 */
public record DataMarker(int x, int y, int z, String metadata) {
}
