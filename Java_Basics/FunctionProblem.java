import java.util.*;

public class FunctionProblem {

    public static void checkPrime(int n){
        boolean isPrime = true;
        if(n<1){
            isPrime = false;
        }else if (n == 1){
            isPrime = false;
        }else{
            for (int i=2; i<n; i++){
                if(n%i == 0){
                    isPrime = false;
                }
            }
        }
        if (isPrime){
            System.out.println("the number you have entered is Prime!!");
        }else{
            System.out.println("The number you have entered is not Prime!!");
        }

    }

    public static void checkEven(int n){
        if(n%2 == 0){
            System.out.println("The number you have entered is Even!!");
        }else {
            System.out.println("The number you have entered is Odd!!");
        }
        return;
    }

    public static void tableOfNumber(int n){
        System.out.println("The table of " + n + " is: ");
        for (int i=1; i<=10; i++){
            System.out.println(n + " X " + i + " = " + (n*i));
        }
        return;
    }
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);

        // HW 1.Check whether a number is prime or not:
        // System.out.println("Enter a number to check whether it is prime or not: ");
        // int n = sc.nextInt();
        // checkPrime(n);

        // HW 2. Check whether the given number is even or not
        // System.out.println("Enter a number to check whether it is even or not: ");
        // int n = sc.nextInt();
        // checkEven(n);

        // HW 3. Write the table of a given number
        System.out.println("Enter a number to write the table of: ");
        int n = sc.nextInt();
        tableOfNumber(n);
        









        sc.close();
    }
}
