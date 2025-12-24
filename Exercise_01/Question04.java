import java.util.*;
//Write a function that takes in the radius as input and returns the circumference of a circle.

public class Question04 {

    public static double calculateCircumference(int radius){
        double circumference = 2 * (3.14 * radius);
        return circumference;
    }
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the radius of the circle: ");
        int radius = sc.nextInt();
        System.err.println("The circumference of the circle is: " + calculateCircumference(radius));
        sc.close();

    }
}
