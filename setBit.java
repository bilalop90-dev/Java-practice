import java.util.Scanner;

public class setBit {
    public static void main(String[] args) {
        int a = 6; 
        Scanner set = new Scanner(System.in);
        System.out.println("Enter the position");
        int pos =  set.nextInt();
        int bitMask = 1<<pos;
        int updatedNum = bitMask | a;
        System.out.println("After Manipulating Bits "+updatedNum);
        set.close();
    }
}
