import java.util.*;
public class locate_0_Or_1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a number ");
        int a = sc.nextInt(); 
        System.out.println("Enter a position where you want to Check whether its 0 or 1 ");
        int pos=sc.nextInt();
        int bitMask = 1<<pos;

        if ((bitMask & a) == 0) {
            System.out.println("the bit is zero");
        }else{
            System.out.println("the bit is one" );
        }

        sc.close();
    }
    
}