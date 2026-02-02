import java.util.Scanner;

public class avg {
    public static int avgNum(int a, int b, int c){
        return (a+b+c)/3;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the first Number");
        int a = sc.nextInt();
        System.out.println("Enter the Second Number");
        int b = sc.nextInt();
        System.out.println("Enter the Three Number");
        int c = sc.nextInt();
        System.out.println("Average of Three Numbers are " + avgNum(a,b,c));
        sc.close();

    }
}
