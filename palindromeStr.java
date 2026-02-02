//Checking Whether A String is Palindrome Or Not
public class palindromeStr {
    static boolean PalindromeCheck(String str,int left, int right){
        if (str.charAt(right)!= str.charAt(left)){
            return false;
        } else if(left >= right ){
            return true;
        }

        return PalindromeCheck(str, left+1, right-1);
    }
    public static void main(String[] args) {
        String myStr = "AMDAM";
        String ErrorHandle = myStr.toLowerCase();
        System.out.println(PalindromeCheck(ErrorHandle, 0, myStr.length()-1));
    }
}
