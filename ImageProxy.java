package Lab_3;

/**
 * ImageProxy class
 */
public class ImageProxy implements Image {
    private RealImage realImage;
    private String filename;

    private int x1, x2, y1, y2;

    /**
     * Proxy constructor.
     * @param filename The name of the image file.
     * @param x1 Minimum X coordinate (exclusive).
     * @param x2 Maximum X coordinate (exclusive).
     * @param y1 Minimum Y coordinate (exclusive).
     * @param y2 Maximum Y coordinate (exclusive).
     */
    public ImageProxy(String filename, int x1, int x2, int y1, int y2) {
        this.filename = filename;
        this.x1 = x1;
        this.x2 = x2;
        this.y1 = y1;
        this.y2 = y2;
    }

    @Override
    public String getPixelColor(int x, int y) {
        if (x > x1 && x < x2 && y > y1 && y < y2) {
            if (realImage == null) {
                realImage = new RealImage(filename);
            }
            return realImage.getPixelColor(x, y);
        } else {
            return "Доступ надано (" + x + "," + y + ")";
        }
    }
}