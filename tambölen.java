import java.util.Scanner;

public class tambölen {
    public static void main(String[] args){

        Scanner input = new Scanner(System.in);

        System.out.print("Sayı giriniz= ");
        double N = input.nextDouble();

        int sayac = 1;

        while(N>=sayac){
            if(N%sayac==0){
                System.out.print(sayac + ",");

            }
            sayac++;
        }
    }
}
