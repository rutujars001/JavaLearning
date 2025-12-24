import java.util.*;

public class Functions {

    //1. Print the given name Using Function
    public static void printName(String name){
        System.out.println("The name you have entered is: " + name);
        return;
    }

    //2. Function to add the two numbers and return the sum
    public static int calculateSum(int a, int b){
        int sum = a + b;
        return sum;
    }

    //3. Function to calculate the factorial of a number
    public static int calculateFactorial(int n){
        if (n < 0){
            System.out.println("Invalid input Factorial is not defined for negative numvers.");
        }
        int factorial = 1;
        for (int i = n; i>=1; i--){
            factorial = factorial*i;
        }
        return factorial;
    }
    
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        
        //1. Print the given name Using Function

        // System.out.println("Enter the Name: ");
        // String name = sc.next();
        // printName(name);
        // sc.close();

        //2. Function to add the two numbers and return the sum

        // System.out.println("Enter the first number: ");
        // int a = sc.nextInt();
        // System.out.println("Enter the second number: ");
        // int b = sc.nextInt();

        // int sum = calculateSum(a, b);
        // System.out.println("The sum of two numbers is: " + sum);
        
        //3. Function to calculate the factorial of a number

        // System.out.println("Enter a number to calculate the factorial of: ");
        // int n = sc.nextInt();
        // int factorial = calculateFactorial(n);
        // System.out.println("The factorial of "+ n + " is: "+ factorial);
        
        sc.close();

    }
}
