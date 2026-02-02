import java.util.Scanner;

public class factorialRecusion {
    public static int Factorial(int n){ 
        if (n == 0){
            return 1;
        }

        return n * Factorial(n-1);

    }

    public static void main(String[] args) {
        Scanner sc = new Scanner (System.in);
        System.out.println("Enter the number to Find Factorial! ");
        int num = sc.nextInt();
        System.err.println("Factorial of "+ num +" is : "+Factorial(num));;
        sc.close();
    }
}
