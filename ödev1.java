import java.util.Scanner;

public class ödev1 {
    public static void main(String[] args){

        Scanner input = new Scanner(System.in);

        System.out.print("sistemin direncini giriniz= ");
        double R = input.nextDouble();

        System.out.print("iletkendeki akan akımı giriniz= ");
        double I = input.nextDouble();

        double V = I*R;

        System.out.print("V= " +V);
    }
}
