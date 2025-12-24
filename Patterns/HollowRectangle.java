import java.util.*;

public class HollowRectangle {
        public static void main(String args[]){
        Scanner sc = new Scanner (System.in);
        
        System.out.println("Enter the Length of the Rectanle: ");
        int n =  sc.nextInt();
        System.out.println("Enter the Breadth of the Rectangle: ");
        int m = sc.nextInt();
        for (int i=1; i<=n; i++){
            for (int j=1; j<=m; j++){
                if (i==1 || i==n || j==1 || j==m){
                    System.out.print("*");
                }else {
                    System.out.print(" ");
                }
            }
            System.out.println();
        }
        sc.close();
}
}
