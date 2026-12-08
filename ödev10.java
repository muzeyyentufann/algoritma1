
public class ödev10 {
    public static void main(String[] args) {

        int i = 1;
        while(i<100){

            int onlar = i/10;
            int birler = i%10;

            int toplam = onlar + birler;

            if(toplam%2!=0) {
                System.out.print(i + ", ");
            }
                i++;




        }

    }
}