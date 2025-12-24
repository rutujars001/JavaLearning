import java.util.*;

public class Question07 {
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        int choice;
        int positiveCount = 0;
        int negativeCount = 0;
        int zeroCount = 0;
        do{
            System.out.println("Choose an option: \n1. Enter a Number, \n2. Get the count of Positive Negative and zeros.");
            choice = sc.nextInt();
            if(choice ==1 || choice == 2){
                switch(choice){
                case 1:
                    System.out.println("Enter a number: ");
                    int number = sc.nextInt();
                    if(number == 0){
                        zeroCount++;
                    }else if(number > 0){
                        positiveCount++;
                    }else{
                        negativeCount++;
                    }
                    break;
                case 2:
                    System.out.println("Positive numbers count: "+positiveCount);
                    System.out.println("Negative numbers count: "+ negativeCount);
                    System.out.println("Zero count: "+ zeroCount);
                    break;
                }
            }else{
                System.out.println("Invalid choice!! Please try again");
            }
        }while(choice!=2);
        
        sc.close();
    }
}
