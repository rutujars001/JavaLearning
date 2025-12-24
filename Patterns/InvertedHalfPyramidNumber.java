import java.util.*;

public class InvertedHalfPyramidNumber {
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the number of rows: ");
        int n = sc.nextInt();

        for(int i=n; i>=0; i--){
            for(int j=i; j>=n-i; j--){
                System.out.print(" ");
            }
            for(int j=1; j<=n-i; j++){
                System.out.print(n-i + " ");
            }
            System.out.println();
        }
        
        sc.close();
    }
}
