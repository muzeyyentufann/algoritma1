import java.util.Scanner;

public class ödev8 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("x i giriniz= ");
        double x = input.nextDouble();

        double kare = x*x;
        double kup = x*x*x;
        double kok = Math.sqrt(x);

        System.out.println("x^2= " + kare );
        System.out.println("x^3= " + kup );
        System.out.println("x^1/2= " + kok );
    }
}
