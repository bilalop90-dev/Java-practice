import java.util.*;
public class factorial {
    public static int Factorial(int n){
        int sum= 1;
        while (n>=1){
            sum *= n--;
        }
        System.out.println("The sum of factorials is "+sum);
        return -1;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a number to calculate Factorial ");
        int n = sc.nextInt();
        Factorial(n);

        sc.close();
    }
}
