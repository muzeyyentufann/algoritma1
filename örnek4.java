import java.util.Scanner;

public class örnek4 {
    public static void main(String[] args){

        Scanner input = new Scanner(System.in);

        System.out.print("a kenarını giriniz= ");
        double a = input.nextDouble();

        System.out.print("b kenarını giriniz= ");
        double b = input.nextDouble();

        double hipotenus = Math.sqrt(a*a+b*b);
         System.out.print("Hipotenus= " + hipotenus);
    }

}
