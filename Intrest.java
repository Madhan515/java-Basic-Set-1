
import java.util.Scanner;



public class Intrest {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);


        System.out.println("Enter principle:");
        int p = sc.nextInt();

        System.out.println("Enter rate:");
        int r = sc.nextInt();

        System.out.println("Enter time:");
        int t = sc.nextInt();

        double si = p * r * t / 100;
        double total = si - p;

        System.out.println("Simple Intrest:" + si);
        System.out.println("Total Amount:" + total); 
    }
}
