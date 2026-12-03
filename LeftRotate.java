package Day11Task;

import java.util.Arrays;
import java.util.Scanner;

public class LeftRotate {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter array size:");
        int size = sc.nextInt();

        int[] arr = new int[size];

        System.out.println("Enter array element:");

        for(int i = 0; i < size; i++){
            arr[i] = sc.nextInt();
        }

        if(size > 1){
            int temp = arr[0];

            for(int i = 0; i < size - 1; i++){
                arr[i] = arr[i + 1]; 
            }

            arr[size -1 ] = temp;
        }

        System.out.println("Array after left rotation:");

        System.out.println(Arrays.toString(arr));

        sc.close();
    }
}
