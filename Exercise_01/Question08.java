import java.util.*;
//Two numbers are entered by the user, x and n. Write a function to find the value of one number 
//raised to the power of another i.e. xn.


public class Question08 {

    public static int calculatePower(int x, int n){
        int result = 1;
        for(int i=1; i<=n; i++){
            result = result * x;
        }
        return result;
    }
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        System.out.println("Eter the number (x): ");
        int x = sc.nextInt();
        System.out.println(("Enter the power (n): "));
        int n = sc.nextInt();
        System.out.println("The value of " + x + " raised to the power of " + n + " is " + calculatePower(x, n));
        
        sc.close();
    }
}
