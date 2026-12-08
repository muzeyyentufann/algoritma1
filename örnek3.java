import java.util.Scanner;

public class örnek3 {
    public static void main(String[] args){

        Scanner input = new Scanner(System.in);

        System.out.print("a kenarını giriniz=");
        double a = input.nextDouble();

        System.out.print("b kenarını giriniz=");
        double b = input.nextDouble();

        System.out.print("açıyı giriniz=");
        double d = input.nextDouble();

        double alan = (a*b*Math.sin(Math.toRadians(d)));

        System.out.print("alan= " + alan);



    }

}
