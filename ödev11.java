public class ödev11 {
    public static void main(String[] args) {
        System.out.println("Denklem Sisteminin Tam Sayı Çözümleri:");

        for (int x = -100; x <= 100; x++) {
            for (int y = -100; y <= 100; y++) {
                int denklem1 = 2 * x * x + x * y;
                int denklem2 = y * y + 2 * x * y;

                if (denklem1 == 5 && denklem2 == 15) {
                    System.out.println("x = " + x + ", y = " + y);
                }
            }
        }
    }
}