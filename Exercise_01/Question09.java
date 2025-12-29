//Write a function that calculates the Greatest Common Divisor of 2 numbers. (BONUS)
import java.util.*;

public class Question09 {

    public static int greatestCommonDivisor(int num1, int num2){

        int gcd = 1;
        for (int i = 1; i <= num1 && i <= num2; i++){
            if(num1%i == 0 && num2 % i == 0){
                gcd = i;
            }
        }

        return gcd;

    }
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the first Number: ");
        int num1 = sc.nextInt();
        System.out.println("Enter the second Number: ");
        int num2 = sc.nextInt();

        System.out.println(greatestCommonDivisor(num1, num2));

        sc.close();
    }
}
