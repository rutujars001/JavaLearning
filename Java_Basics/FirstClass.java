import java.util.*;

public class FirstClass {
    public static void main(String[] args) {

        System.out.print("Hello world");
        System.out.println("Welcome to Java Basics");
        System.out.print("Hello world\n");

        System.out.print("*\n* *\n* * *\n* * * *\n15");

        Scanner sc = new Scanner(System.in);
        int a = sc.nextInt();
        int b = sc.nextInt();

        int sum = a + b;
        System.out.println(sum);

        sc.close();
    }
}