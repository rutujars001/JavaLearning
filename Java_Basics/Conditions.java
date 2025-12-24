import java.util.*;

public class Conditions {
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);

        //If, else statement: 

        System.out.println("Enter the age: ");
        int age = sc.nextInt();
        if(age>18){
            System.out.println("You are an Adult");
        }else {
            System.out.println("You are not an Adult");
        }
        //else if statement: 

        System.out.println("Enter the A: ");
        int a = sc.nextInt();
        System.out.println("Enter the B: ");
        int b = sc.nextInt();


        if(a==b){
            System.out.println("A and B are equal.");
        }else{
            if(a>b){
                System.out.println("A is greater than B.");
            }else{
                System.out.println("A is less than B.");
            }
        }
        // the above code is not clean to make it clean and more understandable we can use else if as shown below

        if(a==b){
            System.out.println("A and B are equal.");
        }else if(a>b){
            System.out.println("A is greater than B.");
        }else{
            System.out.println("A is less than B.");
        }

        //Switch
        System.out.println("Enter your choice");
        int button = sc.nextInt();
        switch(button){
            case 1: System.out.println("Hello");
            break;
            case 2: System.out.println("Namaste");
            break;
            case 3: System.out.println("Bonjure");
            break;
            default: System.out.println("Invalid Choice");
        }
        sc.close();
    }
    
}
