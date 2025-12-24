import java.util.*;
//Write a function that takes in age as input and returns if that person is eligible to vote or not. A person of age > 18 is eligible to vote.

public class Question05 {

    public static void checkVotingEligibility(int age){
        if(age >=18){
            System.out.println("You are eligible to vote!!");
        }else if(age <0){
            System.out.println("Age cannot be negative!! Please enter a valid age.");
        }else{
            System.out.println("You are not eligible to vote yet.");
        }
        return;
    }
    public static void main(String args[]){
        Scanner sc = new Scanner (System.in);
        
        System.out.println("Enter your age: ");
        int age = sc.nextInt();
        checkVotingEligibility(age);
        
        sc.close();
    }
}
