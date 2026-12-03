
import java.util.Scanner;


public class Atm{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        int pin = 1234;
        int attempts = 3;
        while (attempts > 0) { 
            System.out.println("Enter ATM pin:");
            int input = sc.nextInt();

            if(input == pin){
                System.out.println("Access Granded:");
                break;
            }else{
                attempts -- ;

                if(attempts > 0) {
                    System.out.println("Wormg pin! remaining attempts:" + attempts);
                }else{
                    System.out.println("Account temporarily Locked!");
                }
            }
        }
        
    }
}