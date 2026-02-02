import java.util.Scanner;
public class GCD {
    public static int HCF(int n,int m){
    while (m != 0) {
        int temp = m;
        m = n % m;
        n = temp;
    }
    return n;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the first Number ");
        int num1= sc.nextInt();
        System.out.println("Enter the Second Number "); 
        int num2 = sc.nextInt();
        System.out.println(HCF(num1, num2));;
        sc.close();
    }
}
