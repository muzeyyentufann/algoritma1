import java.util.Scanner;

public class örnek9 {
    public static void main(){

        Scanner input = new Scanner(System.in);

        System.out.print("Birinci kenarı giriniz= ");
        double a = input.nextDouble();

        System.out.print("İkinci kenarı giriniz= ");
        double b = input.nextDouble();

        System.out.print("Üçüncü kenarı giriniz= ");
        double c = input.nextDouble();

        double u = (a+b+c)/2;
        double alan = Math.sqrt(u*(u-a)*(u-b)*(u-c));

         System.out.print("Alan= " + alan );

    }
}
