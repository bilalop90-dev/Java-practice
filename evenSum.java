import java.util.*;
public class evenSum {
    
    public static void main(String[] args) {
        
        System.out.println("Enter the Number for Summation");
        Scanner bd = new Scanner(System.in);
        int n = bd.nextInt();
        int sum = 0; 

    for(int i = 2; i <= n; i += 2) {
        sum += i;
    }

        System.out.println("The Summation is : " + sum);
        bd.close();
    }
}
