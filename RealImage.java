package Lab_3;

/**
 * RealImage class
 */
public class RealImage implements Image {
    private String filename;

    /**
     * Constructor for RealImage.
     * @param filename The name of the image file.
     */
    public RealImage(String filename) {
        this.filename = filename;
    }

    /**
     * Simulates loading the image from disk.
     */

    @Override
    public String getPixelColor(int x, int y) {
        return "Колір (" + x + ", " + y + ")";
    }
}