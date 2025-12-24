import java.util.*;

public class LoopsProblem {
    public static void main(String args[]){
        Scanner sc =  new Scanner(System.in);
        
        //Print the sum of first n natural numbers:

        System.out.println("Enter the natural number: ");
        int n =  sc.nextInt();
        int sum = 0;
        for (int i=1; i<=n; i++){
            sum = sum+i;
        }
        System.out.println("The sum of first "+n+" natural numbers is: "+sum );

        // table of n

        System.out.println("Enter the number you want the table of: ");
        int a = sc.nextInt();
        System.out.println("Table of"+n+": ");
        for(int i=1; i<=10; i++){
            System.out.println(a+"X"+i+"="+(a*i));
        }

        // Print even numbers till n

        System.out.println("Enter the number untill which you want to find the even numbers: ");
        int num = sc.nextInt();
        for(int i=0; i<=num; i++){
            if(i%2==0){
                System.out.print(i+" ");
            }
        }

        // Make a menu driven program. The user can enter 2 numbers, either 1 or 0. 
        // If the user enters 1 then keep taking input from the user for a student’s marks(out of 100). 
        // If they enter 0 then stop.
        // If he/ she scores :
        // Marks >=90 -> print “This is Good”
        // 89 >= Marks >= 60 -> print “This is also Good”
        // 59 >= Marks >= 0 -> print “This is Good as well”
        //     Because marks don’t matter but our effort does.

        System.out.println("Choose the option: \n1: Add Marks \n0: Stop");
        int ch;
        do{
            System.out.println("Choose the option: \n1: Add Marks \n0: Stop");
            ch = sc.nextInt();
            switch (ch) {
                
                case 1: System.out.println("Enter the Marks of the student upto 100.");
                        int marks = sc.nextInt();
                        if (marks <= 100 && marks >=0){
                            if (marks >= 90){
                                System.out.println("This is soooo goooodddd!!!");
                            } else if(89 >= marks && marks >= 60){
                                System.out.println("This is also good!");
                            } else{
                                System.out.println("This is good as well. Because marks don’t matter but our effort does. ");
                            }
                        }else{
                            System.out.println("You have entered wrong marks!!!");
                        }
                        break;
                case 0: System.out.println("Exit");
                        break;
                        
                default: System.out.println("You have made a invalid choice.");
                
            }
        }while(ch>0);

        // check weather the number is prime or not

        System.out.print("Enter the number to check wether it is a prime or not: ");
        int prime = sc.nextInt();
        boolean isPrime = true;
        if (prime == 1){
            System.out.println("The number is not prime nor composite.");
        } else{
            for (int i=2; i<prime; i++){
                if(prime%i==0){
                    isPrime =  false;
                }
            }
            if (isPrime) {
                System.out.println("The number is Prime!!");
            } else {
                System.out.println("The number is not prime!!");
            }
        }
        
        sc.close();
    }
}
