package Day11Task;

import java.util.Scanner;

public class VowelsConsonant {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter a character:");
        char ch = sc.next().toLowerCase().charAt(0);

        if(ch == 'a' && ch == 'z'){
            if(ch == 'a' || ch == 'e' || ch == 'i' || ch == 'o' || ch == 'u'){
                System.out.println("Vowels");
            }else{
                System.out.println("Consonant");
            }
        }else{
                System.out.println("Invalid Values");
            }
        
    }
}
