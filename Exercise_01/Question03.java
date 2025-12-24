import java.util.*;
//Write a function which takes in 2 numbers and returns the greater of those two.

public class Question03 {

    public static void calculateGreaterNumber(int a, int b){
        if(a > b){
            System.out.println("The grater number is: "+a);
        }else if(b > a){
            System.out.println("The grater number is: "+b);
        }else{
            System.out.println("Both numbers are equal!!");
        }
        return;
    }
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        
        System.out.println("Enter the first number: ");
        int a = sc.nextInt();
        System.out.println("Enter the second number: ");
        int b = sc.nextInt();

        calculateGreaterNumber(a, b);        
        sc.close();
    }
}
