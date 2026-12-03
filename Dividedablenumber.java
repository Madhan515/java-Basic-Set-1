package Day11Task;

import java.util.Scanner;

public class Dividedablenumber {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter N:");
        int n = sc.nextInt();

        for (int i = 1;  i <= n; i++){
            if(i % 2 == 0 && i % 5 ==0){
                System.out.println(i + "both number are divided into 2 and 5!");
            }else{
                System.out.println(i + "not divided into 2 and 5!");
            }
            
        }
    }
}
