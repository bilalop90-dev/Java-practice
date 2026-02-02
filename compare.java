import java.util.Scanner;

public class compare {
    public static int num (int a , int b){
        if (a<b) {
            System.out.println("B is greater " + b);
        }else{
            System.out.println("A is greater "+ a);
        }
        return 0;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter number A");
        int a = sc.nextInt();
        System.out.println("Enter number B");
        int b = sc.nextInt();
        num(a,b);
        sc.close();
    }
}
