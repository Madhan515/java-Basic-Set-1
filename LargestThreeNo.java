package Day11Task;

import java.util.Scanner;

public class LargestThreeNo {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter a number:");
        int a = sc.nextInt();
        int b = sc.nextInt();
        int c = sc.nextInt();

        if(a >= b && b >= c){
            System.out.println("Largest :" + a);
        }else if(b >= c && b >= a){
            System.out.println("Largest:" + b);
        }else{
            System.out.println("Largest:" + c);
        }
    }
}
