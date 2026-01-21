package Lab_3;

/**
 * Image interface
 */
public interface Image {
    /**
     * Returns the color of a pixel at the specified coordinates.
     * @param x The X coordinate.
     * @param y The Y coordinate.
     * @return A string containing color information.
     */
    String getPixelColor(int x, int y);
}