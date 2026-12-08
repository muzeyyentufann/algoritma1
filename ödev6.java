import java.util.Scanner;

public class ödev6 {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.print("b sayısını giriniz= ");
        double b = input.nextDouble();

        double a = 1;

        while (a < 100) {

            if (a * a * a - a * a == b) {
                System.out.print(a);
            }
            a++;
        }
    }
}