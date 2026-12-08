import java.util.Scanner;

public class örnek1 {
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);

        System.out.print("Kenar uzunluğunu giriniz (a) :");
        double a = input.nextDouble();

        System.out.print("Yüksekliği giriniz (h) :");
        double h = input.nextDouble();

        double alan = a*h/2;

        System.out.print("alan =" + alan);
    }
}
