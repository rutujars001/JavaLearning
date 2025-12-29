//Write a program to print Fibonacci series of n terms where n is input by user :
// 0 1 1 2 3 5 8 13 21 ..... 
// In the Fibonacci series, a number is the sum of the previous 2 numbers that came before it.
// (BONUS)
import java.util.*;

public class Question10 {

    public static void fibonacci(int n){
        int a = 0;
        int b = 1;
        System.out.print(a +" "+ b+" ");
        for (int i = 2; i < n; i++){
            int c = a + b;
            System.out.print(c + " ");
            a = b;
            b = c;
        }
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        System.out.println("Enter a number: ");
        int n = sc.nextInt();

        fibonacci(n);


        
        sc.close();
    }
}
