package Day11Task;

import java.util.Scanner;

public class SumofEvenIndex {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter a array size:");
        int size = sc.nextInt();

        int[] arr = new int[size];
        int sum = 0;

        System.out.println("Enter array elements:");

        for(int i = 1; i < size; i++){
            arr[i] = sc.nextInt();
        }

        for(int i = 0; i < size; i += 1){
            sum = sum + arr[i];
        }

        System.out.println("Sum of Index elements:" + sum);

    }
}
