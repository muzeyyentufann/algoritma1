import java.util.Scanner;

public class ödev5 {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.print("x sayısını giriniz= ");
        double x = input.nextDouble();

        if( x%1==0){
            System.out.print("Tamsayı");
        }
        else{
            System.out.print("Tamsayı değil");
        }
    }
}
