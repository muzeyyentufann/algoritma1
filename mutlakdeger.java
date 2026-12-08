import java.util.Scanner;

public class mutlakdeger {
    public static void main(String[] args){

        Scanner input = new Scanner(System.in);

         System.out.print("Sayı giriniz= ");
         int N = input.nextInt();
         int mutlak;

        if (N>=0){
            mutlak = N;

        }

        else{
            mutlak = (-1) * N;
        }
        System.out.print("mutlak= " + mutlak );
    }
}
