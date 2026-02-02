// To reverse a string using recursion
public class ReverseStrRecursion {
    static String ReverseString(String str,int last){
        if (last < 0) {
            return "";
        }
        return str.charAt(last)+ ReverseString(str, last-1);
    }
    public static void main(String[] args) {
        String mystr = "olleH";
        System.out.println(ReverseString(mystr,mystr.length()-1));
    }
}
