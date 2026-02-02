import java.util.Scanner;

public class sumOfDigits {
    public static int Sum (int n)
    {
        int total = 0;
        while (n>0) {
            total += n%10;
            n = n/10;
        }
        return total;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.err.println("Enter the Number");
        int num = sc.nextInt();
        System.out.println("The Summation of Digits " + Sum(num));

        sc.close();
    }
}
