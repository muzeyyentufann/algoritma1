import java.util.Scanner;

public class ödev7 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Kaç tane sayı gireceksiniz (n): ");
        int n = scanner.nextInt();

        int enb = -1;

        for (int i = 1; i <= n; i++) {
            System.out.print(i + ". sayıyı giriniz: ");
            int a = scanner.nextInt();

            if (a % 2 == 0 && a > enb) {
                enb = a;
            }
        }

        if (enb == -1) {
            System.out.println("Çift tamsayı yok");
        } else {
            System.out.println("En büyük çift tamsayı: " + enb);
        }

        scanner.close();
    }
}