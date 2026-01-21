package Lab_3;

/**
 * Main
 * @see Image
 * @see ImageProxy
 */
public class Main {
    public static void main(String[] args) {

        int x1 = 10, x2 = 100;
        int y1 = 20, y2 = 200;

        Image securedImage = new ImageProxy("image.png", x1, x2, y1, y2);

        System.out.println("Параметри доступу: x(" + x1 + "-" + x2 + "), y(" + y1 + "-" + y2 + ")");

        System.out.println("\nДоступ до точок у межах дозволеної області (50, 50):");
        System.out.println(securedImage.getPixelColor(50, 50));

        System.out.println("\nСпроба доступу до точок за межами дозволеної області (5, 5):");
        System.out.println(securedImage.getPixelColor(5, 5));

        System.out.println("\nКомбіноване використання доступу та обробки зображення.:");
        int[] testX = {15, 99, 100, 5};
        int[] testY = {30, 30, 30, 30};

        for (int i = 0; i < testX.length; i++) {
            System.out.println("Запит (" + testX[i] + ", " + testY[i] + ") -> "
                    + securedImage.getPixelColor(testX[i], testY[i]));
        }
    }
}