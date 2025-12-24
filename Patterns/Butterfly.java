import java.util.*;

public class Butterfly {
    public static void main(String args[]){
        Scanner sc =  new Scanner (System.in);
        
        System.out.println("Enter the number of rows for the butterfly pattern: ");
        int n = sc.nextInt();

        // Upper half of the butterfly
        for (int i=1; i<=n; i++){
            // Left Wing
            for (int j=1; j<=i; j++){
                System.out.print("*");
            }
            for (int j=1; j<=2*(n-i); j++){
                System.out.print(" ");
            }
            // Right Wing
            for (int j=1; j<=i; j++){
                System.err.print("*");
            }
            System.out.println();
        }

        //Lower Half of the butterfly
        for (int i=n-1; i>=1; i--){
            // Left Wing
            for (int j=1; j<=i; j++){
                System.out.print("*");
            }
            for (int j=1; j<=2*(n-i); j++){
                System.out.print(" ");
            }
            // Right Wing
            for (int j=1; j<=i; j++){
                System.err.print("*");
            }
            System.out.println();
        }
        
        sc.close();
    }
}
