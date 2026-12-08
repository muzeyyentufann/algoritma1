import java.util.Scanner;

public class örnek8 {
    public static void main(String[] args){

        Scanner input = new Scanner(System.in);

        System.out.print("Yarıçapı giriniz (r) = ");
        double r = input.nextDouble();

        System.out.print("Açıyı giriniz (d) = ");
        double d = input.nextDouble();

        double alan = (d*3.14*r*r)/360;

        System.out.println("Alan= " + alan);



    }

}
