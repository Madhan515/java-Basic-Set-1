package Day11Task;

import java.util.Scanner;

public class Selling {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter a cost price:");
        int price = sc.nextInt();

        System.out.println("Enter profit Percentage:");
        int profit = sc.nextInt();

        double costprice = price + ( price * profit / 100);

        System.out.println("Selling price:" + costprice);
    }
}
