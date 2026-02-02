import java.util.Scanner;

public class fibonacciRecursion {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the number ");
        int num = sc.nextInt();
        System.out.println(FibonacciGen(num));;
        sc.close();
    } 
    static int FibonacciGen(int n){
        if (n==0 || n==1) {
            return n;
        }
        return FibonacciGen(n-1) + FibonacciGen(n-2);
    }
}
