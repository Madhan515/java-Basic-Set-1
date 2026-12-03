package Day11Task;

public class SecondLargest {
    public static void main(String[] args){
        
        int[] arr = {12,34,56,78,43,23};

        int max = -2147483648;
        int second = -2147483648;


        for(int n : arr){
            if( n > max){
                second = max;
                max = n;
            }else if(n > second && n < max){
                second = n;
            }
        }

        System.out.println("Second Largest:" + second);
    }
}
