import java.util.*;
public class reverseString {
    public static void main(String[] reverseArgs) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter Your Name : ");
        StringBuilder name = new StringBuilder(sc.nextLine());
        StringBuilder tmp = new StringBuilder("");

        for(int i = name.length()-1; i >= 0 ; i--)
        {
            // tmp += name.charAt(i); without StringBuilder this can be done like this
            tmp.append(name.charAt(i)); // using StringBuilder
        }
        System.out.println("Reversed Name " + tmp);

        sc.close();
    }
}
