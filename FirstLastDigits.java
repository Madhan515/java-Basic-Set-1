package Day11Task;

import java.util.Scanner;

public class FirstLastDigits {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter a number:");
        int n = Math.abs(sc.nextInt());

        int last = n % 100;
        int first = n;

        while(first >= 10){
            first = first % 10;
        }

        System.out.println("First Digits:" + first);
        System.out.println("Last Digits:" + last);

        sc.close();
    }
}
