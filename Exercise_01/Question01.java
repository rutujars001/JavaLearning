//Enter 3 numbers from the user & make a function to print their average.

import java.util.*;

public class Question01{

    public static int calculateAverage(int a, int b, int c){
        int average = (a+b+c)/3;
        return average;
    }
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        
        System.out.println("Enter the first number: ");
        int a = sc.nextInt();
        System.out.println("Enter the second number: ");
        int b = sc.nextInt();
        System.out.println("Enter the third number: ");
        int c = sc.nextInt();

        int avg = calculateAverage(a, b, c);
        System.out.println("The average of the three numbers is: "+avg);
        
        sc.close();
    }
}