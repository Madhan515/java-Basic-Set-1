


public class SumAllDigits {
    public static void main(String[] args) {
    
        int n = 4826;
        int sum = 0;

        while(n > 0){
            sum += n % 10;
            n = n / 10;
        }

        System.out.println(sum);
    }
}
