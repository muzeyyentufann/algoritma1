import java.util.Scanner;

public class ödev2 {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

            System.out.print("a sayısını giriniz= ");
            double a = input.nextDouble();

            if (a != 0) {
                System.out.print("b sayısını giriniz= ");
                double b = input.nextDouble();

                System.out.print("c sayısını giriniz= ");
                double c = input.nextDouble();

                double x = (c - b) / a;

                System.out.print("x= " + x);

            }

        }
    }

