import java.util.*;

public class Loops {
    public static void main(String args[]){
        Scanner sc = new Scanner (System.in);
        // For loop 
        for(int counter = 0; counter <=10; counter++){
            System.out.println(counter);
        }

        // While loop
        int i = 0;
        while(i<11){
            System.out.println(i);
            i = i+1;
        }

        // Do while loop
        int j = 0;
        do{
            System.out.println(j);
            j++;
        } while(j<=10);
        
        sc.close();
    }
}
