import java.util.Scanner;

public class SmallestNumber {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter a number:");
        int a = sc.nextInt();
        int b = sc.nextInt();
        int c = sc.nextInt();

        if(a <= b && b <= c){
            System.out.println("Smallest:" + a);
        }else if(b <= c && b <= c){
            System.out.println("Smallest:" + b);
        }else{
            System.out.println("Smallest:" + c);
        }
    }
}
