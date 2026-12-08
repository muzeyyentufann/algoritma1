import java.util.Scanner;

public class vücutkitle {
    public static void main (String[] args){

        Scanner input = new Scanner(System.in);

        System.out.print("Kilonuzu giriniz= ");
        double k = input.nextDouble();

        System.out.print("boyunuzu giriniz (1,65 gibi)= ");
        double b = input.nextDouble();

        double vki = k/(b*b);

        if( vki<18.5){
            System.out.print("zayıf");
        }
        else if ( vki<25){
            System.out.print("Normal");
        }
        else if(vki<30){
            System.out.print("Kilolu");
        }
        else{
            System.out.print("obez");
        }
    }
}
