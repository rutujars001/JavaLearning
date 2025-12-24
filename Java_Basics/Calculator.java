import java.util.*;

public class Calculator {
        public static void main(String args[]){
                Scanner sc = new Scanner(System.in);
                System.out.println("Enter the First Number: ");
                int a = sc.nextInt();
                System.out.println("Enter the Second Number: ");
                int b = sc.nextInt();
                System.out.println("1: Addition\n2: Subtraction\n3: Multiplication\n4: Divison\n5: Modulo");
                System.out.println("Enter your choice");
                int ch = sc.nextInt();
                switch (ch) {
                case 1: int sum = a+b;
                        System.out.println("The Addition of Two numbers is: "+sum);
                        break;
                case 2: int sub = a-b;
                        System.out.println("The Subtraction of Two numbers is: "+sub);
                        break;
                case 3: int mul = a*b;
                        System.out.println("The Multiplication of Two numbers is: "+mul);
                        break;
                case 4: int div = a/b;
                        System.out.println("The Division of Two numbers is: "+div);
                        break;
                case 5: int mod = a%b;
                        System.out.println("The Modulo of Two numbers is: "+mod);
                        break;
                default: System.out.println("Invalid choice");
                }

                System.out.println("Enter the number of month between 1-12: ");
                int month = sc.nextInt();
                switch (month) {
                case 1: System.out.println("January");
                        break;
                case 2: System.out.println("February");
                        break;
                case 3: System.out.println("March");
                        break;
                case 4: System.out.println("April");
                        break;
                case 5: System.out.println("May");
                        break;
                case 6: System.out.println("June");
                        break;
                case 7: System.out.println("July");
                        break;
                case 8: System.out.println("August");
                        break;
                case 9: System.out.println("Saptember");
                        break;
                case 10: System.out.println("October");
                        break;
                case 11: System.out.println("November");
                        break;
                case 12: System.out.println("December");
                        break;
                default: System.out.println("Ivalid month number entered!!");
                }
                sc.close();
        }
}
