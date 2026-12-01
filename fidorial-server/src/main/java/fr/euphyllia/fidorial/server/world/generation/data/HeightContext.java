package fr.euphyllia.fidorial.server.world.generation.data;

/**
 * The vertical extent heights are resolved against: data packs give heights relative to the bottom, the top or
 * the sea level, and they mean different blocks in different dimensions.
 *
 * @param minY     the lowest block of the dimension
 * @param height   how many blocks the dimension is high
 * @param seaLevel the sea level of the generator
 */
public record HeightContext(int minY, int height, int seaLevel) {

    /**
     * {@return the highest block of the dimension}
     */
    public int maxY() {
        return minY + height - 1;
    }
}
