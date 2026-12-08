import java.util.Scanner;

public class ödev9 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("1. sayıyı giriniz: ");
        double a = input.nextDouble();

        System.out.print("2. sayıyı giriniz: ");
        double b = input.nextDouble();

        System.out.print("3. sayıyı giriniz: ");
        double c = input.nextDouble();

        double enBuyuk, ortanca, enKucuk;

        if (a >= b && a >= c) {
            enBuyuk = a;
            if (b >= c) {
                ortanca = b;
                enKucuk = c;
            } else {
                ortanca = c;
                enKucuk = b;
            }
        } else if (b >= a && b >= c) {
            enBuyuk = b;
            if (a >= c) {
                ortanca = a;
                enKucuk = c;
            } else {
                ortanca = c;
                enKucuk = a;
            }
        } else {
            enBuyuk = c;
            if (a >= b) {
                ortanca = a;
                enKucuk = b;
            } else {
                ortanca = b;
                enKucuk = a;
            }
        }

        System.out.println("Büyükten küçüğe sıralama: " + enBuyuk + " >= " + ortanca + " >= " + enKucuk);

    }
}