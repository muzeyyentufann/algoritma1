
import java.util.Scanner;

public class ebobekok {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        int sayi1, sayi2;
        int ebob = 1;
        int ekok;

        System.out.print("Birinci sayiyi giriniz: ");
        sayi1 = input.nextInt();

        System.out.print("Ikinci sayiyi giriniz: ");
        sayi2 = input.nextInt();

        for (int i = 1; i <= sayi1 && i <= sayi2; i++) {
            if (sayi1 % i == 0 && sayi2 % i == 0) {
                ebob = i;
            }
        }

        ekok = (sayi1 * sayi2) / ebob;

        System.out.println("EBOB = " + ebob);
        System.out.println("EKOK = " + ekok);

    }
}
