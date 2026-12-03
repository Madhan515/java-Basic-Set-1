
import java.util.Scanner;

public class DigitProduct {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter a number:");
        int n = Math.abs(sc.nextInt());

        int product = 1;

        if( n == 0){
            product = 0;

            while (n > 0) { 
                product = product * (n % 10);
                n = n / 10;
            }
        }

        System.out.println("Products:" + product);

        sc.close();
    }
}
