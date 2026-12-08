import java.util.Scanner;

public class ödev3 {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.print("x i giriniz= ");
        double x = input.nextDouble();

        if(x<=0){
            x = 1;
        }

        else if(x<=2){
            x=x;
        }

        else if(x<=4){
            x=3;
        }

        else{
            x=4-x;
        }

        System.out.print("x= " +x);

    }
}