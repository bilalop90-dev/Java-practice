import java.util.*;
public class natural {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a number ");
        int natural = sc.nextInt();
        int sum = 0;

        for(int i = 0; i <= natural ;i++){
            sum += i;
        }
        System.out.println("Sum of Natural Numbers are "+ sum);
        sc.close();
    }
}
