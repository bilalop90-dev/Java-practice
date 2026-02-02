import java.util.*;
public class clearBit {
    public static void main(String[] args) {
        int n = 10; 
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the position");
        int pos = sc.nextInt();
        int bitMask = 1<<pos;
        int notBitmask = ~bitMask;
        int clearedBit = notBitmask & n;
        System.out.println("Cleared Bit : "+ clearedBit);

        sc.close();



    }
}
