
import java.util.Scanner;

public class MissingNumber {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter a array size:");
        int n = sc.nextInt();

        int sum = 0;

        int[] arr = new int[n];

        System.out.println("Enter a array elements:");

        for(int i = 0;i < n; i++){
            arr[i] = sc.nextInt();
            sum += arr[i];
        }

        int missing = (n + 1) * (n + 2) / 2 - sum;


        System.out.println("Missing number:" + missing);
    }
}
