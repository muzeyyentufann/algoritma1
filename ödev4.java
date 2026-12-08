import java.util.Scanner;

public class ödev4 {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.print("x i giriniz= ");
        double x = input.nextDouble();

        double y = x*x-5*x+3;

        if(y<0){
            y=-1;
        }
        else if (y==0){
            y=0;
        }
        else{
            y=1;
        }

        System.out.print("fonksiyonun işareti= "+ y);
    }
}